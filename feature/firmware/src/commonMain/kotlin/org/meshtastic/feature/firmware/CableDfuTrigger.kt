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
package org.meshtastic.feature.firmware

import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.network.transport.StreamFrameCodec
import org.meshtastic.feature.firmware.esp32usb.Esp32SerialPort
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.Data
import org.meshtastic.proto.FromRadio
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.ToRadio

private const val ANSWER_TIMEOUT_MS = 6_000L
private const val READ_SLICE_MS = 300L
private const val SEND_SETTLE_MS = 500L
private const val DRIVE_WAIT_MS = 5_000L
private const val CONFIG_REQUEST_ID = 1
private const val BYTE_BITS = 8

private fun framed(message: ToRadio): ByteArray {
    val payload = ToRadio.ADAPTER.encode(message)
    val header =
        byteArrayOf(
            StreamFrameCodec.START1,
            StreamFrameCodec.START2,
            (payload.size shr BYTE_BITS).toByte(),
            payload.size.toByte(),
        )
    return header + payload
}

/** Asks the node on [port] for its number, then tells it to restart into its update mode. */
private suspend fun Esp32SerialPort.sendEnterDfu(): Boolean {
    var nodeNum: Int? = null
    val codec =
        StreamFrameCodec(
            onPacketReceived = { bytes ->
                safeCatching { FromRadio.ADAPTER.decode(bytes) }.getOrNull()?.my_info?.let { nodeNum = it.my_node_num }
            },
            logTag = "CableDfu",
        )
    setControlLines(dtr = true, rts = false)
    write(StreamFrameCodec.WAKE_BYTES)
    write(framed(ToRadio.Builder().also { it.want_config_id = CONFIG_REQUEST_ID }.build()))
    withTimeoutOrNull(ANSWER_TIMEOUT_MS) {
        while (nodeNum == null) {
            read(READ_SLICE_MS).forEach { codec.processInputByte(it) }
        }
    }
    val target = nodeNum ?: return false
    val admin = AdminMessage.ADAPTER.encode(AdminMessage.Builder().also { it.enter_dfu_mode_request = true }.build())
    val data =
        Data.Builder()
            .also {
                it.portnum = PortNum.ADMIN_APP
                it.payload = admin.toByteString()
            }
            .build()
    val packet =
        MeshPacket.Builder()
            .also {
                it.to = target
                it.decoded = data
            }
            .build()
    write(framed(ToRadio.Builder().also { it.packet = packet }.build()))
    delay(SEND_SETTLE_MS)
    return true
}

/**
 * Restarts a node picked by its serial port, with no app connection, into its update mode: the same request a connected
 * node gets. It needs working mesh firmware on the node; otherwise the user presses RESET twice.
 */
internal suspend fun FirmwareUsbManager.restartIntoUpdateMode(portKey: String): Boolean {
    // Only the port that was picked: another attached device must never be restarted in its place.
    if (portKey !in serialPortKeys()) {
        Logger.w { "Cable DFU: the picked port is gone" }
        return false
    }
    val sent =
        safeCatching {
            val port = openEsp32Port(portKey) ?: return@safeCatching false
            try {
                port.sendEnterDfu()
            } finally {
                port.close()
            }
        }
            .onFailure { Logger.w(it) { "Cable DFU: could not talk to the picked port" } }
            .getOrDefault(false)
    Logger.i { "Cable DFU: restart request sent=$sent" }
    if (sent) delay(DRIVE_WAIT_MS)
    return sent
}
