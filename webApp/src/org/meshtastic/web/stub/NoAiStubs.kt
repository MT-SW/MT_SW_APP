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
package org.meshtastic.web.stub

import co.touchlab.kermit.Logger
import kotlinx.browser.localStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.serialization.json.Json
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.MemoryNote
import org.meshtastic.feature.messaging.translation.AssistantHistoryStore
import org.meshtastic.feature.messaging.translation.StoredChat
import org.meshtastic.feature.messaging.translation.safeAssistantMemoryName

/** The notes of the assistant, kept in this browser's storage; the same limits as the files elsewhere. */
class BrowserAssistantMemory : AssistantMemory {
    private val json = Json { ignoreUnknownKeys = true }
    private val state = MutableStateFlow(load())
    override val notes: StateFlow<List<MemoryNote>> = state

    override fun save(name: String, text: String) {
        val clean = safeAssistantMemoryName(name)
        if (clean.isEmpty()) return
        val byUser = clean == AssistantMemory.USER_NOTE
        val body = text.trim().take(if (byUser) USER_MAX else LEARNED_MAX)
        val others = state.value.filterNot { it.name == clean }
        val isNew = others.size == state.value.size
        if (body.isNotEmpty() && isNew && !byUser && state.value.count { !it.byUser } >= MAX_LEARNED) return
        keep(if (body.isEmpty()) others else (others + MemoryNote(clean, body, byUser)).sortedBy { it.name })
    }

    override fun delete(name: String) {
        val clean = safeAssistantMemoryName(name)
        keep(state.value.filterNot { it.name == clean })
    }

    override fun clearLearned() = keep(state.value.filter { it.byUser })

    override fun promptText(maxChars: Int): String {
        val out = StringBuilder()
        for (note in state.value.sortedByDescending { it.byUser }) {
            val line =
                if (note.byUser) {
                    "User's own instructions (always follow them): ${note.text}"
                } else {
                    "${note.name}: ${note.text}"
                }
            if (out.length + line.length + 1 > maxChars) break
            out.append(line).append('\n')
        }
        return out.toString().trim()
    }

    private fun load(): List<MemoryNote> = localStorage
        .getItem(NOTES_KEY)
        ?.let { saved -> runCatching { json.decodeFromString<Map<String, String>>(saved) }.getOrNull() }
        .orEmpty()
        .map { (name, text) -> MemoryNote(name, text, name == AssistantMemory.USER_NOTE) }
        .sortedBy { it.name }

    private fun keep(all: List<MemoryNote>) {
        val saved = runCatching {
            localStorage.setItem(NOTES_KEY, json.encodeToString(all.associate { it.name to it.text }))
        }
        if (saved.isFailure) Logger.w { "Assistant memory: the browser storage is full" }
        state.value = all
    }

    private companion object {
        const val NOTES_KEY = "mtsw_assistant_memory"
        const val USER_MAX = 1500
        const val LEARNED_MAX = 700
        const val MAX_LEARNED = 8
    }
}

/** Conversations with the assistant, kept in this browser's storage; never sent anywhere. */
class BrowserAssistantHistoryStore : AssistantHistoryStore {
    private val json = Json { ignoreUnknownKeys = true }
    private var chats: List<StoredChat> =
        localStorage
            .getItem(CHATS_KEY)
            ?.let { saved -> runCatching { json.decodeFromString<List<StoredChat>>(saved) }.getOrNull() }
            .orEmpty()

    override suspend fun list(): List<StoredChat> = chats

    override suspend fun save(chat: StoredChat) =
        keep((chats.filterNot { it.id == chat.id } + chat).sortedByDescending { it.updatedAt })

    override suspend fun delete(id: String) = keep(chats.filterNot { it.id == id })

    // The browser's storage is small; when it is full the oldest conversations are let go.
    private fun keep(all: List<StoredChat>) {
        var kept = all
        while (kept.isNotEmpty()) {
            val saved = runCatching { localStorage.setItem(CHATS_KEY, json.encodeToString(kept)) }
            if (saved.isSuccess) break
            Logger.w { "Assistant history: the browser storage is full, dropping the oldest conversation" }
            kept = kept.dropLast(1)
        }
        if (kept.isEmpty()) localStorage.removeItem(CHATS_KEY)
        chats = kept
    }

    private companion object {
        const val CHATS_KEY = "mtsw_assistant_chats"
    }
}
