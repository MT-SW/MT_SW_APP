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
package org.meshtastic.core.prefs.bridge

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.RadioBridgeConfig
import org.meshtastic.core.repository.RadioBridgePrefs
import org.meshtastic.core.repository.RadioSlotsPrefs

/**
 * The bridge settings, one entry per saved radio, in the settings store of the app (so they are part of the settings
 * backup and work the same on every platform).
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class RadioBridgePrefsImpl(private val dataStore: UiDataStore, dispatchers: CoroutineDispatchers) : RadioBridgePrefs {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    // Bluetooth sharing never comes back by itself after the app was closed: a saved "on" counts only for a device
    // it was turned on for in this run. The stored value is left alone and simply masked here, so nothing depends on
    // when the settings finish loading.
    private val bluetoothOnThisRun = MutableStateFlow(emptySet<Int>())
    private val maskLogged = mutableSetOf<Int>()

    override val configs: StateFlow<Map<Int, RadioBridgeConfig>> =
        combine(dataStore.data.map { decode(it[KEY_BRIDGES]) }, bluetoothOnThisRun) { stored, turnedOn ->
            stored.mapValues { (id, config) ->
                if (config.bluetooth && id !in turnedOn) {
                    if (maskLogged.add(id)) {
                        Logger.i {
                            "Radio bridge: saved Bluetooth sharing of device $id is off after the start of the app"
                        }
                    }
                    config.copy(bluetooth = false)
                } else {
                    config
                }
            }
        }
            .stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun setConfig(slotId: Int, config: RadioBridgeConfig) {
        bluetoothOnThisRun.update { if (config.bluetooth) it + slotId else it - slotId }
        scope.launch {
            dataStore.edit { prefs ->
                val all = decode(prefs[KEY_BRIDGES]) + (slotId to config)
                prefs[KEY_BRIDGES] = encode(all)
            }
        }
    }

    companion object {
        val KEY_BRIDGES = stringPrefsKey("radio-bridge-configs")

        internal fun encode(all: Map<Int, RadioBridgeConfig>): String = JsonObject(
            all.mapKeys { it.key.toString() }
                .mapValues { (_, c) ->
                    JsonObject(
                        mapOf(
                            "enabled" to JsonPrimitive(c.enabled),
                            "port" to JsonPrimitive(c.port),
                            "lan" to JsonPrimitive(c.lanAccess),
                            "readOnly" to JsonPrimitive(c.readOnly),
                            "blockAdmin" to JsonPrimitive(c.blockAdmin),
                            "blockMessages" to JsonPrimitive(c.blockMessages),
                            "maxClients" to JsonPrimitive(c.maxClients),
                            "configMaxAge" to JsonPrimitive(c.configMaxAgeMinutes),
                            "ble" to JsonPrimitive(c.bluetooth),
                            "bleName" to JsonPrimitive(c.bluetoothName),
                            "password" to JsonPrimitive(c.passwordHash),
                        ),
                    )
                },
        )
            .toString()

        /** A damaged text reads as no settings (the bridge stays off). */
        internal fun decode(text: String?): Map<Int, RadioBridgeConfig> {
            if (text.isNullOrBlank()) return emptyMap()
            return runCatching {
                Json.parseToJsonElement(text)
                    .jsonObject
                    .mapNotNull { (key, value) ->
                        val id =
                            key.toIntOrNull()?.takeIf { it in 1..RadioSlotsPrefs.MAX_SLOTS }
                                ?: return@mapNotNull null
                        val o = value.jsonObject
                        val defaults = RadioBridgeConfig()
                        id to
                            RadioBridgeConfig(
                                enabled = o["enabled"]?.jsonPrimitive?.boolean ?: defaults.enabled,
                                port = o["port"]?.jsonPrimitive?.int ?: defaults.port,
                                lanAccess = o["lan"]?.jsonPrimitive?.boolean ?: defaults.lanAccess,
                                readOnly = o["readOnly"]?.jsonPrimitive?.boolean ?: defaults.readOnly,
                                blockAdmin = o["blockAdmin"]?.jsonPrimitive?.boolean ?: defaults.blockAdmin,
                                blockMessages =
                                o["blockMessages"]?.jsonPrimitive?.boolean ?: defaults.blockMessages,
                                maxClients = o["maxClients"]?.jsonPrimitive?.int ?: defaults.maxClients,
                                configMaxAgeMinutes =
                                o["configMaxAge"]?.jsonPrimitive?.int ?: defaults.configMaxAgeMinutes,
                                bluetooth = o["ble"]?.jsonPrimitive?.boolean ?: defaults.bluetooth,
                                bluetoothName = o["bleName"]?.jsonPrimitive?.content ?: defaults.bluetoothName,
                                passwordHash = o["password"]?.jsonPrimitive?.content ?: defaults.passwordHash,
                            )
                    }
                    .toMap()
            }
                .getOrDefault(emptyMap())
        }
    }
}
