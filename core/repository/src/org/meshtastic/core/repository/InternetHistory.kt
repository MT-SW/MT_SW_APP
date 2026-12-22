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
import okio.ByteString.Companion.encodeUtf8
import org.meshtastic.core.model.DataPacket
import org.meshtastic.core.model.MessageStatus
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.TRANSPORT_INTERNET_HISTORY
import org.meshtastic.proto.PortNum

/** The kinds of public pages that give out past channel messages. */
enum class HistorySourceType { MESHVIEW, LORASTATS, MESHMAP, POTATOMESH }

/** One page to read from: its address, or for lorastats.pl the name of the area. */
data class HistorySource(val type: HistorySourceType, val address: String) {
    val label: String
        get() = if (type == HistorySourceType.LORASTATS) "lorastats.pl ($address)" else address
}

/** One public channel message as a page recorded it. */
data class HistoryMessage(
    val packetId: Int,
    val from: Int,
    val time: Long,
    val channel: String,
    val text: String,
    val source: HistorySource,
)

/** The pages the person added; the chat shows its download button only when there is at least one. */
interface HistorySourcePrefs {
    val sources: StateFlow<List<HistorySource>>

    fun add(source: HistorySource)

    fun remove(source: HistorySource)
}

/** MT_SW: reads past channel messages from a public page, only when the person asks for it. */
interface InternetHistory {
    /** The messages since [since], of one [channel] when given. Empty when the page could not be read. */
    suspend fun fetch(source: HistorySource, since: Long, channel: String? = null): List<HistoryMessage>
}

/**
 * Puts the messages the conversation does not have yet into it, at the times they were sent. They are marked as coming
 * from the internet, already read, and raise no notification. Returns how many were added.
 */
suspend fun PacketRepository.addFromInternet(messages: List<HistoryMessage>, channel: Int, myNodeNum: Int): Int {
    var added = 0
    for (message in messages.distinctBy { it.packetId }.sortedBy { it.time }) {
        if (findPacketsWithId(message.packetId).isNotEmpty()) continue
        val packet =
            DataPacket(
                to = NodeAddress.ID_BROADCAST,
                bytes = message.text.encodeUtf8(),
                dataType = PortNum.TEXT_MESSAGE_APP.value,
                from = NodeAddress.numToDefaultId(message.from),
                time = message.time,
                id = message.packetId,
                status = MessageStatus.RECEIVED,
                channel = channel,
                wantAck = false,
                transportMechanism = TRANSPORT_INTERNET_HISTORY,
            )
        insert(packet, myNodeNum, "$channel${NodeAddress.ID_BROADCAST}", message.time, read = true)
        added++
    }
    return added
}
