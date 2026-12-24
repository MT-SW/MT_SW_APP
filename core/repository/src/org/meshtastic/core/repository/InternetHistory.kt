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
enum class HistorySourceType {
    MESHVIEW,
    LORASTATS,
    MESHMAP,
    POTATOMESH,
    MQTT,
}

/** One place to read from: its address, for lorastats.pl the name of the area, for MQTT the hours to keep. */
data class HistorySource(val type: HistorySourceType, val address: String) {
    val label: String
        get() =
            when (type) {
                HistorySourceType.LORASTATS -> "lorastats.pl ($address)"
                HistorySourceType.MQTT -> "MQTT ($address h)"
                else -> address
            }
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

/** The kinds of pages that say which gateways received a packet. */
val HistorySourceType.tellsGateways: Boolean
    get() = this == HistorySourceType.MESHVIEW || this == HistorySourceType.LORASTATS || this == HistorySourceType.MQTT

/** The pages the person added; the chat shows its download button only when there is at least one. */
interface HistorySourcePrefs {
    /** The gateways found so far for a message (packet id), so that the pages are not asked about it again. */
    val heard: StateFlow<Map<Int, List<Int>>>

    /** Adds what was just found to what is remembered about the message; nothing found is not remembered. */
    fun rememberHeard(packetId: Int, gateways: List<Int>)

    val sources: StateFlow<List<HistorySource>>

    fun add(source: HistorySource)

    fun remove(source: HistorySource)

    /** When the radio was last connected before a break of hours; null when there is nothing to offer. */
    val gapSince: StateFlow<Long?>

    /** Called while the radio is connected; a long silence before this call becomes [gapSince]. */
    fun noteConnected()

    fun dismissGap()

    /** How many hours back the filling in starts with, one of [HistoryHours.FILL]. */
    val fillHours: StateFlow<Int>

    fun setFillHours(hours: Int)
}

/** MT_SW: the hours the person chooses from, the same in the settings and in the channel. */
object HistoryHours {
    val FILL = listOf(1, 2, 3, 6, 12, 24, 48, 72, 168)
    val KEEP = listOf(1, 2, 3, 6, 12, 24)
    const val FILL_DEFAULT = 6
}

/** MT_SW: reads past channel messages from a public page, only when the person asks for it. */
interface InternetHistory {
    /** The messages since [since], of one [channel] when given. Empty when the page could not be read. */
    suspend fun fetch(source: HistorySource, since: Long, channel: String? = null): List<HistoryMessage>

    /**
     * The numbers of the gateways that received the packet and passed it to the page. Only MeshView and lorastats.pl
     * tell this; empty for the others, and when the page does not have the packet or could not be read.
     */
    suspend fun heardBy(source: HistorySource, packetId: Int): List<Int>
}

/**
 * Puts the messages the conversation does not have yet into it, at the times they were sent. They are marked as coming
 * from the internet, already read, and raise no notification. Returns the ones that were added.
 */
suspend fun PacketRepository.addFromInternet(
    messages: List<HistoryMessage>,
    channel: Int,
    myNodeNum: Int,
): List<HistoryMessage> {
    val added = mutableListOf<HistoryMessage>()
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
        added += message
    }
    return added
}
