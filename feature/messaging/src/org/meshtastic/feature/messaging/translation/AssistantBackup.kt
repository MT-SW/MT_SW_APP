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
package org.meshtastic.feature.messaging.translation

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.SingleIn
import kotlinx.serialization.json.Json
import org.meshtastic.core.repository.AppDataFiles
import org.meshtastic.core.repository.AssistantMemory

private const val ROOT = "assistant/"
private const val CHATS = "assistant/chats/"
private const val MEMORY = "assistant/memory/"
private const val CHAT_SUFFIX = ".json"
private const val NOTE_SUFFIX = ".md"

/**
 * MT_SW: the assistant's conversations and memory as part of "Kopia danych aplikacji". They go through the stores of
 * the platform, so a backup made on one platform is read on every other.
 */
@SingleIn(AppScope::class)
@ContributesIntoSet(AppScope::class)
class AssistantBackup(private val history: AssistantHistoryStore, private val memory: AssistantMemory) : AppDataFiles {
    private val json = Json { ignoreUnknownKeys = true }
    private val stagedChats = mutableListOf<StoredChat>()
    private val stagedNotes = mutableMapOf<String, String>()

    override fun owns(path: String): Boolean = path.startsWith(ROOT)

    override suspend fun paths(): List<String> = history.list().map { CHATS + it.id + CHAT_SUFFIX } +
        memory.notes.value.map { MEMORY + it.name + NOTE_SUFFIX }

    override suspend fun read(path: String): ByteArray = if (path.startsWith(CHATS)) {
        val id = path.removePrefix(CHATS).removeSuffix(CHAT_SUFFIX)
        json.encodeToString(StoredChat.serializer(), history.list().first { it.id == id }).encodeToByteArray()
    } else {
        val name = path.removePrefix(MEMORY).removeSuffix(NOTE_SUFFIX)
        memory.notes.value.first { it.name == name }.text.encodeToByteArray()
    }

    override fun stage(path: String, bytes: ByteArray) {
        if (path.startsWith(CHATS)) {
            stagedChats += json.decodeFromString(StoredChat.serializer(), bytes.decodeToString())
        } else if (path.startsWith(MEMORY)) {
            stagedNotes[path.removePrefix(MEMORY).removeSuffix(NOTE_SUFFIX)] = bytes.decodeToString()
        }
    }

    override suspend fun commit() {
        stagedChats.forEach { history.save(it) }
        stagedNotes.forEach { (name, text) -> memory.save(name, text) }
        Logger.i { "Kopia danych: przywrócone rozmowy: ${stagedChats.size}, notatki asystenta: ${stagedNotes.size}" }
        discard()
    }

    override fun discard() {
        stagedChats.clear()
        stagedNotes.clear()
    }
}
