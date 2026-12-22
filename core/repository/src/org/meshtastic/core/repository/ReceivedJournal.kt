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
package org.meshtastic.core.repository

import kotlinx.coroutines.flow.StateFlow

/** One message as it came from the radio, kept for a day in case it got lost on its way to the conversation. */
data class ReceivedJournalEntry(
    val time: Long,
    /** The node id of the sender and the packet id: together they tell a repeated delivery. */
    val from: String,
    val packetId: Int,
    val senderName: String,
    val direct: Boolean,
    val contactKey: String,
    val text: String,
)

/**
 * MT_SW: the messages received in the last 24 hours, written the moment they arrive and apart from the message
 * database, like the notification history of a phone. It stays in the app's own memory: it is not a file a person can
 * take, and it is left out of the backups. The newest first.
 */
interface ReceivedJournal {
    val entries: StateFlow<List<ReceivedJournalEntry>>

    fun add(entry: ReceivedJournalEntry)

    fun clear()

    companion object {
        const val KEEP_MS = 24 * 60 * 60 * 1000L
        const val MAX_ENTRIES = 300
    }
}
