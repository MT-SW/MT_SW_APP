/*
 * Copyright (c) 2026 Meshtastic LLC
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package org.meshtastic.core.network.repository

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.meshtastic.core.common.crypto.ChannelCrypto
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.Channel
import org.meshtastic.core.network.mqtt.MqttRootTopic
import org.meshtastic.core.repository.BufferedMqttMessage
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.HistorySourcePrefs
import org.meshtastic.core.repository.HistorySourceType
import org.meshtastic.core.repository.MqttHistoryMonitor
import org.meshtastic.core.repository.MqttHistoryStore
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.mqtt.MqttLogLevel
import org.meshtastic.mqtt.QoS
import org.meshtastic.mqtt.packet.Subscription
import org.meshtastic.proto.Data
import org.meshtastic.proto.ModuleConfig
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.ServiceEnvelope
import org.meshtastic.sdk.ConnectionState
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.uuid.Uuid

private const val HOUR_MS = 60 * 60 * 1000L
private const val TO_EVERYBODY = -1

/**
 * A second, receive-only MQTT connection next to the radio's proxy, to the server set in the connected device. It never
 * publishes, and keeps only text messages sent to a whole channel that the device has the key of.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class MqttHistoryMonitorImpl(
    private val sourcePrefs: HistorySourcePrefs,
    private val store: MqttHistoryStore,
    private val radioConfigRepository: RadioConfigRepository,
    private val connectionStates: ConnectionStateProvider,
    private val mqttRepository: MQTTRepository,
) : MqttHistoryMonitor {
    private data class Setup(val hours: Int, val mqtt: ModuleConfig.MQTTConfig?, val keys: Map<String, ByteArrayKey>)

    /** A key compared by its bytes, so an unchanged configuration does not reconnect. */
    private data class ByteArrayKey(val bytes: List<Byte>)

    override fun start(scope: CoroutineScope) {
        // How long the radio was away, for the "fill in?" bar of a channel.
        scope.launch {
            connectionStates.connectionState.collectLatest { state ->
                while (state == ConnectionState.Connected) {
                    sourcePrefs.noteConnected()
                    delay(5.minutes)
                }
            }
        }
        scope.launch {
            combine(
                sourcePrefs.sources,
                radioConfigRepository.moduleConfigFlow,
                radioConfigRepository.channelSetFlow,
            ) { sources, module, channels ->
                val hours =
                    sources.firstOrNull { it.type == HistorySourceType.MQTT }?.address?.toIntOrNull()
                        ?: return@combine null
                val keys =
                    channels.settings
                        .associate { settings ->
                            val channel = Channel(settings, channels.lora_config ?: Channel.default.loraConfig)
                            channel.name to ByteArrayKey(channel.psk.toByteArray().toList())
                        }
                        .filterKeys(MqttRootTopic::isSubscribableChannelName)
                Setup(hours, module.mqtt, keys)
            }
                .distinctUntilChanged()
                // While the Sniffer listens, its traffic fills the buffer too and no second connection is opened.
                .combine(mqttRepository.sniffing) { setup, sniffing -> setup to sniffing }
                .collectLatest { (setup, sniffing) ->
                    when {
                        setup == null || setup.keys.isEmpty() -> Unit

                        sniffing -> {
                            Logger.i { "MQTT history: taking the Sniffer's traffic" }
                            mqttRepository.sniffed.collect { keep(it, setup) }
                        }

                        else -> listen(setup)
                    }
                }
        }
    }

    private suspend fun listen(setup: Setup) {
        val root = setup.mqtt?.root?.ifEmpty { "msh" } ?: "msh"
        if (MqttRootTopic.hasWildcard(root)) return
        val address = setup.mqtt?.address?.ifEmpty { "mqtt.meshtastic.org" } ?: "mqtt.meshtastic.org"
        val endpoint = resolveEndpoint(address, effectiveTlsEnabled(address, setup.mqtt?.tls_enabled == true))
        var wait = 5.seconds
        while (true) {
            val client =
                defaultMqttClientFactory(
                    MqttClientSetup(
                        ownerId = "MT_SW-history-${Uuid.random()}",
                        mqttConfig = setup.mqtt,
                        logLevel = MqttLogLevel.WARN,
                    ),
                )
            try {
                if (!client.opens(endpoint)) return
                safeCatching {
                    coroutineScope {
                        launch(start = CoroutineStart.UNDISPATCHED) {
                            client.messages.collect { keep(it.payload.toByteArray(), setup) }
                        }
                        withTimeout(15.seconds) { client.connect(endpoint) }
                        client.subscribe(
                            setup.keys.keys.map { Subscription("$root/2/e/$it/+", maxQos = QoS.AT_MOST_ONCE) },
                        )
                        Logger.i { "MQTT history: listening on ${setup.keys.size} channels" }
                        // The client reconnects and subscribes again by itself from here on.
                        awaitCancellation()
                    }
                }
                    .onFailure { Logger.w { "MQTT history: not connected (${it::class.simpleName})" } }
            } finally {
                withContext(kotlinx.coroutines.NonCancellable) { safeCatching { client.close() } }
            }
            delay(wait)
            wait = (wait * 2).coerceAtMost(5.minutes)
        }
    }

    /** Anything unreadable, private, or not a text to a channel is dropped. */
    @Suppress("ReturnCount")
    private fun keep(payload: ByteArray, setup: Setup) {
        safeCatching {
            val envelope = ServiceEnvelope.ADAPTER.decode(payload)
            val packet = envelope.packet ?: return
            if (packet.to != TO_EVERYBODY) return
            val key = setup.keys[envelope.channel_id] ?: return
            val data =
                packet.decoded
                    ?: packet.encrypted
                        ?.let {
                            ChannelCrypto.decrypt(key.bytes.toByteArray(), packet.id, packet.from, it.toByteArray())
                        }
                        ?.let { Data.ADAPTER.decode(it) }
                    ?: return
            if (data.portnum != PortNum.TEXT_MESSAGE_APP || data.emoji != 0) return
            val gateway = envelope.gateway_id.removePrefix("!").toLongOrNull(radix = 16)?.toInt()
            store.add(
                BufferedMqttMessage(
                    packetId = packet.id,
                    from = packet.from,
                    time = nowMillis,
                    channel = envelope.channel_id,
                    text = data.payload.utf8(),
                    gateways = listOfNotNull(gateway),
                ),
                setup.hours * HOUR_MS,
            )
        }
    }
}
