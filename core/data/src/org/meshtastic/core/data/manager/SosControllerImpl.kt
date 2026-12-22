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
package org.meshtastic.core.data.manager

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.di.ServiceScope
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.MessageStatus
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.PhoneLocationProvider
import org.meshtastic.core.repository.SosAcks
import org.meshtastic.core.repository.SosConfig
import org.meshtastic.core.repository.SosController
import org.meshtastic.core.repository.SosMarker
import org.meshtastic.core.repository.SosPrefs
import org.meshtastic.core.repository.SosState
import org.meshtastic.core.repository.SosTargets
import org.meshtastic.core.repository.usecase.SendMessageOutcome
import org.meshtastic.core.repository.usecase.SendMessageUseCase
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.sos_default_message
import kotlin.math.roundToLong

/**
 * Sends the SOS message to every chosen channel and as a direct message to every chosen node, with the position when
 * wanted, and watches the delivery status until every send is confirmed, refused or too long has passed. A chosen node
 * is written to without any check: one that is marked as not monitored or not messageable is no exception, because an
 * alarm must not be held back by a setting. With repeating on it sends again at the chosen interval. It runs in the
 * service scope, so closing the SOS screen does not stop it; only [cancel] does.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class SosControllerImpl(
    private val sendMessage: SendMessageUseCase,
    private val packets: PacketRepository,
    private val nodes: NodeRepository,
    private val phone: PhoneLocationProvider,
    private val acks: SosAcks,
    private val prefs: SosPrefs,
    private val scope: ServiceScope,
) : SosController {
    private val mutableState = MutableStateFlow(SosState())
    override val state: StateFlow<SosState> = mutableState.asStateFlow()
    private var job: Job? = null

    override fun start(config: SosConfig) {
        if (job?.isActive == true) return
        // The answers shown are always those to the SOS sent last.
        acks.clear()
        Logger.w {
            "SOS: sending started, channels=${config.channels.size} nodes=${config.nodes.size} " +
                "repeat=${config.repeatMinutes} min"
        }
        job = scope.launch { run(config) }
    }

    override fun cancel() {
        job?.cancel()
        job = null
        mutableState.update { it.copy(running = false) }
    }

    private suspend fun run(config: SosConfig) {
        val repeating = config.repeatMinutes > 0
        val unlimited = repeating && config.repeatCount == SosConfig.UNLIMITED_REPEATS
        // With no limit the total stays 0 ("sends so far" only); the run ends by a confirmation or by cancel().
        val total =
            if (!repeating) {
                1
            } else if (unlimited) {
                0
            } else {
                config.repeatCount.coerceAtLeast(1)
            }
        // Nothing chosen at all (no channel and no node): there is nowhere to send, so nothing is sent.
        if (config.channels.isEmpty() && config.nodes.isEmpty()) {
            mutableState.value = SosState(refused = true)
            return
        }
        mutableState.value = SosState(running = true, total = total)
        var delivered = false
        var answered = false
        try {
            var attempt = 0
            @Suppress("LoopWithTooManyJumpStatements") // ends by a confirmation, an answer or when the sends run out
            while (unlimited || attempt < total) {
                attempt++
                val position = if (config.includePosition) currentPosition() else null
                mutableState.update {
                    it.copy(attempt = attempt, status = MessageStatus.QUEUED, withPosition = position != null)
                }
                // A node that already answered gets no more repeats; when only such nodes were chosen, the run is over.
                val keys = targetKeys(config, acks.entries.value.map { it.nodeNum }.toSet())
                if (keys.isEmpty()) {
                    answered = true
                    break
                }
                val queued = keys.mapNotNull { (key, own) ->
                    val text = textFor(own ?: config.message, position)
                    (sendMessage(text, key) as? SendMessageOutcome.Queued)?.packetId
                }
                if (queued.isEmpty()) {
                    mutableState.update { it.copy(running = false, refused = true) }
                    return
                }
                if (waitForDelivery(queued)) delivered = true
                if (delivered && config.stopWhenDelivered) break
                if (answeredNow()) {
                    answered = true
                    break
                }
                if (unlimited || attempt < total) {
                    answered = waitForAnswer(config.repeatMinutes * MILLIS_PER_MINUTE)
                    if (answered) break
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.e(e) { "SOS failed" }
        } finally {
            // Someone answering counts as the confirmation, so there is no "send again" offered.
            mutableState.update { it.copy(running = false, delivered = delivered || answered, answered = answered) }
        }
    }

    /**
     * The conversation key of every send: a broadcast on each chosen channel, a direct message to each chosen node. A
     * direct message goes on the shared key slot when both radios have a public key, else on the channel the node was
     * heard on, exactly as the chat does.
     */
    private fun targetKeys(config: SosConfig, answeredNodes: Set<Int>): List<Pair<String, String?>> {
        val db = nodes.nodeDBbyNum.value
        val ourPkc = nodes.ourNodeInfo.value?.hasPKC == true
        val channelKeys =
            config.channels.map {
                ContactKey.broadcast(it).value to config.targetMessages[SosTargets.channelKey(it)]
            }
        val nodeKeys =
            config.nodes
                .filter { it !in answeredNodes }
                .map { num ->
                    val node = db[num]
                    val slot = if (ourPkc && node?.hasPKC == true) NodeAddress.PKC_CHANNEL_INDEX else node?.channel ?: 0
                    NodeAddress.ByNum(num).toContactKey(slot).value to config.targetMessages[SosTargets.nodeKey(num)]
                }
        return channelKeys + nodeKeys
    }

    /** True when the option is on and a recipient has answered the SOS sent last. */
    private fun answeredNow(): Boolean = prefs.stopOnAnswer.value && acks.entries.value.isNotEmpty()

    /** Waits [millis] before the next send; true when a recipient answered meanwhile (the wait is cut short). */
    private suspend fun waitForAnswer(millis: Long): Boolean {
        var waited = 0L
        while (waited < millis) {
            if (answeredNow()) return true
            val step = minOf(POLL_MS, millis - waited)
            delay(step)
            waited += step
        }
        return answeredNow()
    }

    /** True when the radio confirmed every send within the waiting time. */
    @Suppress("ReturnCount")
    private suspend fun waitForDelivery(packetIds: List<Int>): Boolean {
        var waited = 0L
        while (waited < DELIVERY_WAIT_MS) {
            val statuses = packetIds.map { packets.getPacketByPacketId(it)?.status }
            val known = statuses.filterNotNull()
            // The least advanced send is the one worth showing; once all are confirmed, the last one.
            (known.firstOrNull { !it.isConfirmed() } ?: known.lastOrNull())?.let { shown ->
                mutableState.update { it.copy(status = shown) }
            }
            if (statuses.all { it?.isConfirmed() == true }) return true
            // Nothing more will happen when every send is either confirmed or failed.
            if (statuses.all { it == MessageStatus.ERROR || it?.isConfirmed() == true }) return false
            delay(POLL_MS)
            waited += POLL_MS
        }
        return false
    }

    private fun MessageStatus.isConfirmed(): Boolean =
        this == MessageStatus.DELIVERED || this == MessageStatus.SFPP_ROUTING || this == MessageStatus.SFPP_CONFIRMED

    /** The phone's fix when it comes quickly, otherwise the position our own node reports; null when neither. */
    @Suppress("ReturnCount")
    private suspend fun currentPosition(): Pair<Double, Double>? {
        val fix =
            withTimeoutOrNull(LOCATION_WAIT_MS) { phone.locationUpdates().first { !it.permissionGranted || it.hasFix } }
                ?.location
        if (fix != null) return fix.latitude to fix.longitude
        val node = nodes.ourNodeInfo.value ?: return null
        return if (node.validPosition != null) node.latitude to node.longitude else null
    }

    /** The text for one recipient: its own [text] when it has one (or the general one), else the default. */
    private suspend fun textFor(text: String, position: Pair<Double, Double>?): String {
        val message = text.ifBlank { getStringSuspend(Res.string.sos_default_message) }
        val body =
            if (position == null) {
                message
            } else {
                val lat = rounded(position.first)
                val lon = rounded(position.second)
                "$message $lat,$lon https://maps.google.com/?q=$lat,$lon"
            }
        // The alarm bell, written like the bell button of the chat does: a radio with the external notification module
        // sounds its alert on the bell character, and other apps show the bell. The hidden mark after the bell tells
        // another copy of this app that the message is a real SOS (see SosMarker).
        return "$ALERT_BELL ${SosMarker.TAG}$body $ALERT_BELL_CHAR"
    }

    private fun rounded(value: Double): Double = (value * COORDINATE_SCALE).roundToLong() / COORDINATE_SCALE

    private companion object {
        const val MILLIS_PER_MINUTE = 60_000L
        const val POLL_MS = 2_000L
        const val DELIVERY_WAIT_MS = 90_000L
        const val LOCATION_WAIT_MS = 4_000L
        const val COORDINATE_SCALE = 100_000.0
        const val ALERT_BELL = "🔔"
        const val ALERT_BELL_CHAR = '\u0007'
    }
}
