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

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.MemoryNote
import kotlin.test.Test
import kotlin.test.assertEquals

class AssistantBackupTest {
    private class FakeHistory : AssistantHistoryStore {
        val chats = mutableMapOf<String, StoredChat>()

        override suspend fun list() = chats.values.toList()

        override suspend fun save(chat: StoredChat) {
            chats[chat.id] = chat
        }

        override suspend fun delete(id: String) {
            chats.remove(id)
        }
    }

    private class FakeMemory : AssistantMemory {
        override val notes = MutableStateFlow<List<MemoryNote>>(emptyList())

        override fun save(name: String, text: String) {
            notes.value = notes.value.filterNot { it.name == name } + MemoryNote(name, text, false)
        }

        override fun delete(name: String) = Unit

        override fun clearLearned() = Unit

        override fun promptText(maxChars: Int) = ""
    }

    @Test
    fun `conversations and notes come back and the others stay`() = runTest {
        val chat = StoredChat("1", "tytuł", 5L, listOf(StoredLine(fromUser = true, text = "cześć")))
        val fromHistory = FakeHistory().apply { save(chat) }
        val fromMemory = FakeMemory().apply { save("dom", "antena na dachu") }
        val toHistory = FakeHistory().apply { save(StoredChat("2", "inna", 1L, emptyList())) }
        val toMemory = FakeMemory()
        val from = AssistantBackup(fromHistory, fromMemory)
        val to = AssistantBackup(toHistory, toMemory)

        from.paths().forEach { to.stage(it, from.read(it)) }
        assertEquals(1, toHistory.chats.size)
        to.commit()

        assertEquals(chat, toHistory.chats["1"])
        assertEquals(2, toHistory.chats.size)
        assertEquals("antena na dachu", toMemory.notes.value.single().text)
    }
}
