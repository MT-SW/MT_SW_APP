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

import kotlinx.coroutines.yield
import org.meshtastic.core.model.MeshLog
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.proto.PortNum

private const val PAGE_SIZE = 1000

/**
 * MT_SW: every counter report of our own radio that the log still keeps (its retention setting decides how far back).
 * Read page by page and only the counters are kept, so weeks of telemetry do not sit in memory. Our own radio's logs
 * are stored under node number 0.
 */
internal suspend fun MeshLogRepository.ownTrafficHistory(sinceMillis: Long = 0L): List<TrafficReading> {
    val readings = mutableListOf<TrafficReading>()
    var last: MeshLog? = null
    do {
        val page =
            getLogsPage(
                nodeNum = MeshLog.NODE_NUM_LOCAL,
                portNum = PortNum.TELEMETRY_APP.value,
                beforeReceivedDate = last?.received_date,
                beforeUuid = last?.uuid,
                pageSize = PAGE_SIZE,
            )
        page.forEach { log ->
            runCatching { log.toHistoryEntry()?.toTrafficReading() }.getOrNull()?.let { readings += it }
        }
        last = page.lastOrNull()
        yield()
    } while (page.size == PAGE_SIZE && page.last().received_date >= sinceMillis)
    return readings
}
