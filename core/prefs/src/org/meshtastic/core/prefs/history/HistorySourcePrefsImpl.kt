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
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.stringPrefsKey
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

    // There is one MQTT source: choosing another number of hours replaces it.
    override fun add(source: HistorySource) = change { list ->
        list.filterNot { it == source || (source.type == HistorySourceType.MQTT && it.type == source.type) } + source
    }

    override fun remove(source: HistorySource) {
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
        if (type == null || address.isBlank()) null else HistorySource(type, address)
    }

    private companion object {
        val KEY = stringPrefsKey("history_sources")
    }
}
