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
package org.meshtastic.core.model

import org.meshtastic.proto.FavoriteIgnoredEntry
import org.meshtastic.proto.OnDemand
import org.meshtastic.proto.OnDemandType

/** MT_SW: one complete reading of the favorite and ignored nodes of a remote device. */
data class RemoteNodeLists(val entries: List<FavoriteIgnoredEntry>, val receivedAtMillis: Long) {
    val favorites: List<Int>
        get() = entries.filter { it.favorite }.map { it.node_id }

    val ignored: List<Int>
        get() = entries.filter { it.ignored }.map { it.node_id }
}

/**
 * The newest complete reading and, while a newer answer is still arriving, how many of its parts are here ([parts] of
 * [total]).
 */
data class RemoteNodeListsState(val lists: RemoteNodeLists? = null, val parts: Int = 0, val total: Int = 0)

/**
 * Puts the packets of RESPONSE_FAVORITE_IGNORED_NODES together. [logs] are the on-demand packets received from one
 * node, in any order. A part number that repeats or a different number of parts starts a new answer.
 */
fun remoteNodeListsFrom(logs: List<MeshLog>): RemoteNodeListsState {
    var complete: RemoteNodeLists? = null
    val parts = mutableMapOf<Int, List<FavoriteIgnoredEntry>>()
    var total = 0
    logs
        .sortedBy { it.received_date }
        .forEach { log ->
            val payload = log.fromRadio.packet?.decoded?.payload ?: return@forEach
            val message = runCatching { OnDemand.ADAPTER.decode(payload) }.getOrNull() ?: return@forEach
            val response = message.response ?: return@forEach
            if (response.response_type != OnDemandType.RESPONSE_FAVORITE_IGNORED_NODES) return@forEach
            val index = message.packet_index ?: 1
            val count = message.packet_total ?: 1
            if (count != total || index == 1) {
                parts.clear()
                total = count
            }
            parts[index] = response.favorite_ignored_list?.nodes.orEmpty()
            if (parts.size >= total) {
                val entries = parts.keys.sorted().flatMap { parts.getValue(it) }.distinctBy { it.node_id }
                complete = RemoteNodeLists(entries, log.received_date)
                parts.clear()
                total = 0
            }
        }
    return RemoteNodeListsState(complete, parts.size, total)
}
