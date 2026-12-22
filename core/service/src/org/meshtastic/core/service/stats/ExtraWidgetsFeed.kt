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
package org.meshtastic.core.service.stats

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.sample
import org.meshtastic.core.common.util.Geodesy
import org.meshtastic.core.model.ContactKey
import org.meshtastic.core.model.DataPacket
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.fullRouteDiscovery
import org.meshtastic.core.model.util.getChannel
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.proto.PortNum
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private const val SAMPLE_MS = 5_000L
private const val MAX_MESSAGES = 6
private const val MAX_MAP_NODES = 30
private const val MAX_ROUTE_LOGS = 20
private const val SNR_SCALE = 4f
private const val SNR_UNKNOWN = -128
private const val HALF_TURN_DEGREES = 180.0

/** A conversation and its latest message. */
data class WidgetMessage(val title: String, val text: String, val timeMillis: Long, val unread: Int)

/** A node on a traced route; [snr] is that of the link which leads to it, when it was measured. */
data class WidgetHop(val name: String, val color: Int, val textColor: Int, val snr: Float? = null)

/** The latest traceroute heard: the way there and, when it came back, the way back. */
data class WidgetRoute(val towards: List<WidgetHop>, val back: List<WidgetHop>, val timeMillis: Long)

/** A node around ours: metres to the east and to the north of our position. */
data class WidgetMapNode(
    val name: String,
    val color: Int,
    val textColor: Int,
    val eastMeters: Double,
    val northMeters: Double,
)

data class ExtraWidgetsData(
    val messages: List<WidgetMessage> = emptyList(),
    val route: WidgetRoute? = null,
    val ourName: String = "",
    val nodes: List<WidgetMapNode> = emptyList(),
)

/** The content of the messages, traceroute and node map widgets, the same for every system. */
@SingleIn(AppScope::class)
@Inject
class ExtraWidgetsFeed(
    private val nodes: NodeRepository,
    private val packets: PacketRepository,
    private val meshLogs: MeshLogRepository,
    private val radioConfig: RadioConfigRepository,
) {
    @OptIn(FlowPreview::class)
    fun data(): Flow<ExtraWidgetsData> = combine(
        packets.getContacts(),
        packets.getUnreadCountTotal(),
        meshLogs.getLogsByPortNum(PortNum.TRACEROUTE_APP.value, MAX_ROUTE_LOGS),
        nodes.nodeDBbyNum,
        radioConfig.channelSetFlow,
    ) { contacts, _, routeLogs, nodeDb, channels ->
        val our = nodes.ourNodeInfo.value
        val unread = packets.getUnreadCounts()
        val messages =
            contacts.entries
                .sortedByDescending { it.value.time }
                .take(MAX_MESSAGES)
                .map { (key, packet) ->
                    WidgetMessage(
                        title = title(ContactKey(key), packet) { channels.getChannel(it)?.name },
                        text = packet.text ?: packet.alert ?: "",
                        timeMillis = packet.time,
                        unread = unread[key] ?: 0,
                    )
                }
        val route =
            routeLogs
                .sortedByDescending { it.received_date }
                .firstNotNullOfOrNull { log ->
                    val discovery = log.fromRadio.packet?.fullRouteDiscovery ?: return@firstNotNullOfOrNull null
                    WidgetRoute(
                        towards = hops(discovery.route, discovery.snr_towards, nodeDb),
                        back = hops(discovery.route_back, discovery.snr_back, nodeDb),
                        timeMillis = log.received_date,
                    )
                }
        ExtraWidgetsData(
            messages = messages,
            route = route,
            ourName = our?.user?.short_name.orEmpty(),
            nodes = mapNodes(our, nodeDb.values),
        )
    }
        // Every packet changes the node list; a widget does not need more than one update in a few seconds.
        .sample(SAMPLE_MS)
        .distinctUntilChanged()

    /** One reading of [data], for a widget that is drawn once. */
    suspend fun current(): ExtraWidgetsData = data().first()

    private fun title(key: ContactKey, packet: DataPacket, channelName: (Int) -> String?): String {
        if (key.addressString == NodeAddress.ID_BROADCAST) {
            return channelName(key.channel)?.takeIf { it.isNotBlank() } ?: "#${key.channel}"
        }
        val other = if (packet.from == NodeAddress.ID_LOCAL) packet.to else packet.from
        val node = nodes.getNode(other ?: key.addressString)
        return node.user.long_name.ifBlank { node.user.short_name }
    }

    private fun hops(route: List<Int>, snr: List<Int>, nodeDb: Map<Int, Node>): List<WidgetHop> =
        route.mapIndexed { index, num ->
            val node = nodeDb[num]
            val colors = node?.colors
            WidgetHop(
                name = node?.user?.short_name?.takeIf { it.isNotBlank() } ?: "?",
                color = colors?.second ?: 0,
                textColor = colors?.first ?: 0,
                snr = snr.getOrNull(index - 1)?.takeIf { it != SNR_UNKNOWN }?.let { it / SNR_SCALE },
            )
        }

    /** The nearest nodes with a position, placed around ours. */
    private fun mapNodes(our: Node?, all: Collection<Node>): List<WidgetMapNode> {
        val origin = our?.takeIf { it.validPosition != null } ?: return emptyList()
        return all
            .asSequence()
            .filter { it.num != origin.num && !it.isIgnored && it.validPosition != null }
            .map { node ->
                val meters =
                    Geodesy.distanceMeters(origin.latitude, origin.longitude, node.latitude, node.longitude)
                val angle =
                    Geodesy.bearingDegrees(origin.latitude, origin.longitude, node.latitude, node.longitude) *
                        PI / HALF_TURN_DEGREES
                val colors = node.colors
                meters to
                    WidgetMapNode(
                        name = node.user.short_name,
                        color = colors.second,
                        textColor = colors.first,
                        eastMeters = meters * sin(angle),
                        northMeters = meters * cos(angle),
                    )
            }
            .sortedBy { it.first }
            .take(MAX_MAP_NODES)
            .map { it.second }
            .toList()
    }
}
