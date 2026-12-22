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

class NoAssistantMemory : AssistantMemory {
    override val notes: StateFlow<List<MemoryNote>> = MutableStateFlow(emptyList())

    override fun save(name: String, text: String) = Unit

    override fun delete(name: String) = Unit

    override fun clearLearned() = Unit

    override fun promptText(maxChars: Int): String = ""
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
