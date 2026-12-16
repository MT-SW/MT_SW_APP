/*
 * Copyright (c) 2026 MT_SW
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
@file:Suppress("MatchingDeclarationName")

package org.meshtastic.core.database.dao

/** A stored message: the time it is sorted by and the time it shows. */
internal data class OrderedMessage(val uuid: Long, val sortTime: Long, val shownTime: Long)

// Saved this close to each other: they came in one go, so their order was down to chance.
private const val SAME_MOMENT_MS = 2_000L

/**
 * For one conversation, sorted by [OrderedMessage.sortTime]: within each run of messages saved at the same moment, the
 * sort times are handed out again in the order of the shown times. Returns the new sort time of each message to change.
 * Messages without a shown time stay where they are.
 */
internal fun repairedOrder(rows: List<OrderedMessage>): Map<Long, Long> {
    val changes = mutableMapOf<Long, Long>()
    var start = 0
    for (end in 1..rows.size) {
        if (end < rows.size && rows[end].sortTime - rows[end - 1].sortTime <= SAME_MOMENT_MS) continue
        val run = rows.subList(start, end).filter { it.shownTime > 0 }
        // Equal sort times get one millisecond apart, otherwise their order would stay undefined.
        var previous = Long.MIN_VALUE
        val times = run.map { row -> maxOf(row.sortTime, previous + 1).also { previous = it } }
        val sorted = run.sortedBy { it.shownTime }
        if (sorted != run) {
            sorted.forEachIndexed { i, row -> if (row.sortTime != times[i]) changes[row.uuid] = times[i] }
        }
        start = end
    }
    return changes
}
