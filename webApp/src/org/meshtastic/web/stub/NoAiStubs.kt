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

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.MemoryNote
import org.meshtastic.feature.messaging.translation.AssistantHistoryStore
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.feature.messaging.translation.StoredChat

class NoAssistantMemory : AssistantMemory {
    override val notes: StateFlow<List<MemoryNote>> = MutableStateFlow(emptyList())

    override fun save(name: String, text: String) = Unit

    override fun delete(name: String) = Unit

    override fun clearLearned() = Unit

    override fun promptText(maxChars: Int): String = ""
}

/** Conversations with the assistant live as long as the page. */
class SessionAssistantHistoryStore : AssistantHistoryStore {
    private val chats = mutableMapOf<String, StoredChat>()

    override suspend fun list(): List<StoredChat> = chats.values.sortedByDescending { it.updatedAt }

    override suspend fun save(chat: StoredChat) {
        chats[chat.id] = chat
    }

    override suspend fun delete(id: String) {
        chats.remove(id)
    }
}

class NoDictationService : DictationService {
    override val available: StateFlow<Boolean> = MutableStateFlow(false)
    override val translatorAvailable: StateFlow<Boolean> = MutableStateFlow(false)

    override suspend fun transcribe(wav: ByteArray, translator: Boolean): String = ""
}
