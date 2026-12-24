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
@file:Suppress("MagicNumber")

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
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.HistoryHours
import org.meshtastic.core.repository.HistorySource
import org.meshtastic.core.repository.HistorySourcePrefs
import org.meshtastic.core.repository.HistorySourceType
import org.meshtastic.core.repository.MqttHistoryStore

/** One "TYPE|address" per line. They are the person's own choices, so they go into the settings backup. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class HistorySourcePrefsImpl(
    private val dataStore: UiDataStore,
    private val store: MqttHistoryStore,
    dispatchers: CoroutineDispatchers,
) : HistorySourcePrefs {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    override val sources: StateFlow<List<HistorySource>> =
        dataStore.data.map { decode(it[KEY]) }.stateIn(scope, SharingStarted.Eagerly, emptyList())

    override val gapSince: StateFlow<Long?> =
        dataStore.data.map { it[GAP]?.toLongOrNull() }.stateIn(scope, SharingStarted.Eagerly, null)

    override val fillHours: StateFlow<Int> =
        dataStore.data
            .map { it[FILL]?.toIntOrNull() ?: HistoryHours.FILL_DEFAULT }
            .stateIn(scope, SharingStarted.Eagerly, HistoryHours.FILL_DEFAULT)

    override val heard: StateFlow<Map<Int, List<Int>>> =
        dataStore.data.map { decodeHeard(it[HEARD]) }.stateIn(scope, SharingStarted.Eagerly, emptyMap())

    override fun rememberHeard(packetId: Int, gateways: List<Int>) {
        if (gateways.isEmpty()) return
        scope.launch {
            dataStore.edit { prefs ->
                val all = decodeHeard(prefs[HEARD]).toMutableMap()
                // Taken out and put back, so that the longest untouched ones are the first to be dropped.
                val known = all.remove(packetId).orEmpty()
                all[packetId] = (known + gateways).distinct()
                prefs[HEARD] =
                    all.entries.toList().takeLast(HEARD_LIMIT).joinToString("\n") { (id, numbers) ->
                        "$id|${numbers.joinToString(",")}"
                    }
            }
        }
    }

    private fun decodeHeard(text: String?): Map<Int, List<Int>> = text
        .orEmpty()
        .lines()
        .mapNotNull { line ->
            val id = line.substringBefore('|').toIntOrNull()
            val numbers = line.substringAfter('|', "").split(',').mapNotNull { it.toIntOrNull() }
            if (id == null || numbers.isEmpty()) null else id to numbers
        }
        .toMap()

    override fun setFillHours(hours: Int) {
        Logger.i { "Internet history: filling in set to $hours h" }
        scope.launch { dataStore.edit { it[FILL] = hours.toString() } }
    }

    override fun noteConnected() {
        scope.launch {
            dataStore.edit { prefs ->
                val now = nowMillis
                val last = prefs[LAST]?.toLongOrNull()
                if (last != null && now - last >= GAP_MS) {
                    Logger.i { "Internet history: radio back after ${(now - last) / 60_000} min, offering to fill in" }
                    prefs[GAP] = last.toString()
                }
                prefs[LAST] = now.toString()
            }
        }
    }

    override fun dismissGap() {
        scope.launch { dataStore.edit { it[GAP] = "" } }
    }

    // There is one MQTT source: choosing another number of hours replaces it.
    override fun add(source: HistorySource) = change { list ->
        Logger.i { "Internet history: source ${source.type} added" }
        list.filterNot { it == source || (source.type == HistorySourceType.MQTT && it.type == source.type) } + source
    }

    override fun remove(source: HistorySource) {
        Logger.i { "Internet history: source ${source.type} removed" }
        change { it - source }
        // Switching MQTT off also forgets what was kept. Done here, not by watching the list: at start it is empty
        // until it loads, and that must not wipe anything.
        if (source.type == HistorySourceType.MQTT) store.clear()
    }

    private fun change(transform: (List<HistorySource>) -> List<HistorySource>) {
        scope.launch {
            dataStore.edit { prefs ->
                prefs[KEY] = transform(decode(prefs[KEY])).joinToString("\n") { "${it.type.name}|${it.address}" }
            }
        }
    }

    private fun decode(text: String?): List<HistorySource> = text.orEmpty().lines().mapNotNull { line ->
        val type = HistorySourceType.entries.firstOrNull { it.name == line.substringBefore('|') }
        val address = line.substringAfter('|', "")
        when {
            type == null || address.isBlank() -> null

            // Longer times could be chosen earlier; a day is the most now.
            type == HistorySourceType.MQTT ->
                HistorySource(type, (address.toIntOrNull() ?: 1).coerceAtMost(HistoryHours.KEEP.last()).toString())

            else -> HistorySource(type, address)
        }
    }

    private companion object {
        val KEY = stringPrefsKey("history_sources")
        val LAST = stringPrefsKey("history_last_connected")
        val GAP = stringPrefsKey("history_gap_since")
        val FILL = stringPrefsKey("history_fill_hours")
        val HEARD = stringPrefsKey("history_heard_by")
        const val HEARD_LIMIT = 500
        const val GAP_MS = 2 * 60 * 60 * 1000L
    }
}
