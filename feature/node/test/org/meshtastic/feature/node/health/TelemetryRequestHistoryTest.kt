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
package org.meshtastic.feature.node.health

import okio.ByteString.Companion.toByteString
import org.meshtastic.core.model.MeshLog
import org.meshtastic.proto.Data
import org.meshtastic.proto.FromRadio
import org.meshtastic.proto.LocalStats
import org.meshtastic.proto.MeshPacket
import org.meshtastic.proto.PortNum
import org.meshtastic.proto.Telemetry
import kotlin.test.Test
import kotlin.test.assertNotNull
import kotlin.test.assertNull

/** MT_SW: our own request for stats is logged as a telemetry packet and must not be read as a reading of zeros. */
class TelemetryRequestHistoryTest {

    private fun log(wantResponse: Boolean): MeshLog {
        val telemetry = Telemetry.Builder().also { it.local_stats = LocalStats.Builder().build() }.build()
        val data =
            Data.Builder()
                .also {
                    it.portnum = PortNum.TELEMETRY_APP
                    it.payload = Telemetry.ADAPTER.encode(telemetry).toByteString()
                    it.want_response = wantResponse
                }
                .build()
        val packet = MeshPacket.Builder().also { it.decoded = data }.build()
        return MeshLog(
            uuid = "1",
            message_type = "Packet",
            received_date = 1_000L,
            raw_message = "",
            fromRadio = FromRadio.Builder().also { it.packet = packet }.build(),
        )
    }

    @Test
    fun aRequestIsNotAReading() {
        assertNull(log(wantResponse = true).toHistoryEntry())
        assertNotNull(log(wantResponse = false).toHistoryEntry())
    }
}
