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
package org.meshtastic.core.prefs.history

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long
import kotlinx.serialization.json.put
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.BufferedMqttMessage
import org.meshtastic.core.repository.MqttHistoryStore

private const val MAX_MESSAGES = 1000

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class MqttHistoryStoreImpl(private val dataStore: UiDataStore, dispatchers: CoroutineDispatchers) : MqttHistoryStore {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    override val messages: StateFlow<List<BufferedMqttMessage>> =
        dataStore.data.map { decode(it[KEY]) }.stateIn(scope, SharingStarted.Eagerly, emptyList())

    override fun add(message: BufferedMqttMessage, keepMs: Long) {
        scope.launch {
            safeCatching {
                dataStore.edit { prefs ->
                    val kept = decode(prefs[KEY]).filter { it.time >= nowMillis - keepMs }
                    val old = kept.firstOrNull { it.packetId == message.packetId && it.from == message.from }
                    val merged =
                        old?.copy(gateways = (old.gateways + message.gateways).distinct()) ?: message
                    val others = if (old == null) kept else kept - old
                    prefs[KEY] = encode((others + merged).sortedBy { it.time }.takeLast(MAX_MESSAGES))
                }
            }
                // Never the text or the sender in the log.
                .onFailure { Logger.w { "MQTT history: not written (${it::class.simpleName})" } }
        }
    }

    override fun clear() {
        scope.launch { dataStore.edit { it[KEY] = "" } }
    }

    private fun encode(list: List<BufferedMqttMessage>): String = buildJsonArray {
        for (message in list) {
            add(
                buildJsonObject {
                    put("i", message.packetId)
                    put("f", message.from)
                    put("t", message.time)
                    put("c", message.channel)
                    put("x", message.text)
                    put("g", message.gateways.joinToString(","))
                },
            )
        }
    }
        .toString()

    private fun decode(text: String?): List<BufferedMqttMessage> {
        if (text.isNullOrBlank()) return emptyList()
        return safeCatching {
            Json.parseToJsonElement(text).jsonArray.map { element ->
                val o: JsonObject = element.jsonObject
                fun get(key: String): JsonPrimitive = o.getValue(key).jsonPrimitive
                BufferedMqttMessage(
                    packetId = get("i").int,
                    from = get("f").int,
                    time = get("t").long,
                    channel = get("c").content,
                    text = get("x").content,
                    gateways = get("g").content.split(',').mapNotNull { it.toIntOrNull() },
                )
            }
        }
            .getOrDefault(emptyList())
    }

    private companion object {
        val KEY = stringPrefsKey("history_mqtt_buffer")
    }
}
