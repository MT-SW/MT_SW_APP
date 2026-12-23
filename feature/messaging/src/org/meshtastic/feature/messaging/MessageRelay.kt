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
package org.meshtastic.feature.messaging

import org.meshtastic.core.model.Message
import org.meshtastic.core.model.Node

private const val RELAY_NODE_SUFFIX_MASK = 0xFF

/**
 * relay_node on the wire is only the last byte of the relaying node's id — match candidates by that suffix and, if more
 * than one node shares it, prefer the one fewest hops away. Mirrors Packet.getRelayNode (core/database), reimplemented
 * here since this module doesn't depend on that one. Returns the short name, or null if unresolved.
 */
internal fun resolveRelayNode(message: Message, nodeMap: Map<Int, Node>, ourNode: Node?): Node? {
    val relayId = message.relayNode
    if (relayId == null || relayId == 0) return null
    val suffix = relayId and RELAY_NODE_SUFFIX_MASK
    return nodeMap.values
        .filter { it.num != ourNode?.num && it.lastHeard != 0 && (it.num and RELAY_NODE_SUFFIX_MASK) == suffix }
        .minByOrNull { it.hopsAway }
        ?.takeIf { it.user.short_name.isNotEmpty() }
}

/**
 * Same suffix-matching logic as [resolveRelayNode], applied to every id in [Message.relayNodes] instead of the single
 * legacy [Message.relayNode]. Returns every relay we could resolve; ids we couldn't match (unknown node) are silently
 * dropped from the list.
 */
internal fun resolveRelayNodes(message: Message, nodeMap: Map<Int, Node>, ourNode: Node?): List<Node> =
    message.relayNodes.mapNotNull { relayId ->
        val suffix = relayId and RELAY_NODE_SUFFIX_MASK
        nodeMap.values
            .filter { it.num != ourNode?.num && it.lastHeard != 0 && (it.num and RELAY_NODE_SUFFIX_MASK) == suffix }
            .minByOrNull { it.hopsAway }
    }
