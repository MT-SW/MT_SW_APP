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
package org.meshtastic.feature.node.detail

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.repository.RemoteAdminKnownPrefs

/** Remembers confirmed devices in memory only, which is all the screen tests need. */
internal fun testRemoteAdminKnownPrefs(): RemoteAdminKnownPrefs = object : RemoteAdminKnownPrefs {
    private val state = MutableStateFlow<Set<Int>>(emptySet())
    override val known: StateFlow<Set<Int>> = state

    override fun markKnown(nodeNum: Int) {
        state.value = state.value + nodeNum
    }
}

internal fun routingNakPacket(requestId: Int, from: Int, error: Routing.Error): MeshPacket {
    val routing = Routing.Builder().also { wb -> wb.error_reason = error }.build()
    val data =
        Data.Builder()
            .also { wb ->
                wb.portnum = PortNum.ROUTING_APP
                wb.request_id = requestId
                wb.payload = routing.encode().toByteString()
            }
            .build()
    return MeshPacket.Builder()
        .also { wb ->
            wb.from = from
            wb.decoded = data
        }
        .build()
}
