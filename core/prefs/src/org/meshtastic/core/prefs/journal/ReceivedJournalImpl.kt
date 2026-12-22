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
package org.meshtastic.core.prefs.journal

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
import kotlinx.serialization.json.boolean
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
import org.meshtastic.core.repository.ReceivedJournal
import org.meshtastic.core.repository.ReceivedJournalEntry

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class ReceivedJournalImpl(private val dataStore: UiDataStore, dispatchers: CoroutineDispatchers) : ReceivedJournal {
    private val scope = CoroutineScope(SupervisorJob() + dispatchers.default)

    override val entries: StateFlow<List<ReceivedJournalEntry>> =
        dataStore.data.map { recent(decode(it[KEY])) }.stateIn(scope, SharingStarted.Eagerly, emptyList())

    override fun add(entry: ReceivedJournalEntry) {
        scope.launch {
            safeCatching {
                dataStore.edit { prefs ->
                    val kept = recent(decode(prefs[KEY]))
                    val repeated = kept.any { it.from == entry.from && it.packetId == entry.packetId }
                    if (!repeated) prefs[KEY] = encode((listOf(entry) + kept).take(ReceivedJournal.MAX_ENTRIES))
                }
            }
                // Never the text or the sender in the log.
                .onFailure { Logger.w { "Received journal: not written (${it::class.simpleName})" } }
        }
    }

    override fun clear() {
        scope.launch { dataStore.edit { it[KEY] = "" } }
    }

    private fun recent(list: List<ReceivedJournalEntry>): List<ReceivedJournalEntry> {
        val oldest = nowMillis - ReceivedJournal.KEEP_MS
        return list.filter { it.time >= oldest }
    }

    private fun encode(list: List<ReceivedJournalEntry>): String = buildJsonArray {
        for (entry in list) {
            add(
                buildJsonObject {
                    put("t", entry.time)
                    put("f", entry.from)
                    put("i", entry.packetId)
                    put("n", entry.senderName)
                    put("d", entry.direct)
                    put("c", entry.contactKey)
                    put("x", entry.text)
                },
            )
        }
    }
        .toString()

    private fun decode(text: String?): List<ReceivedJournalEntry> {
        if (text.isNullOrBlank()) return emptyList()
        return safeCatching {
            Json.parseToJsonElement(text).jsonArray.map { element ->
                val o: JsonObject = element.jsonObject
                fun get(key: String): JsonPrimitive = o.getValue(key).jsonPrimitive
                ReceivedJournalEntry(
                    time = get("t").long,
                    from = get("f").content,
                    packetId = get("i").int,
                    senderName = get("n").content,
                    direct = get("d").boolean,
                    contactKey = get("c").content,
                    text = get("x").content,
                )
            }
        }
            .getOrDefault(emptyList())
    }

    private companion object {
        val KEY = stringPrefsKey("received_journal")
    }
}
