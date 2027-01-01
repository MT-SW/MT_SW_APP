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

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.meshtastic.core.model.HeardHour
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.time.Instant

private const val OWN = 1
private const val REGULAR = 2
private const val VISITOR = 3
private const val EARLIER = 4
private const val HOUR_MILLIS = 3_600_000L

/** Hour number of 2026-01-05 00:00 UTC. */
private const val START = 1_767_571_200_000L / HOUR_MILLIS

class PresenceStatsTest {
    private fun utc(millis: Long) = Instant.fromEpochMilliseconds(millis).toLocalDateTime(TimeZone.UTC)

    /** Ten days of listening before the period and ten inside it, every hour. */
    private val rows: List<HeardHour> = buildList {
        for (hour in START until START + 20 * 24) {
            add(HeardHour(0, hour))
            if (hour < START + 10 * 24) add(HeardHour(EARLIER, hour)) else add(HeardHour(REGULAR, hour))
        }
        add(HeardHour(VISITOR, START + 12 * 24))
        add(HeardHour(OWN, START + 12 * 24))
    }

    private fun stats(since: Long) =
        presenceStats(rows, OWN, since * HOUR_MILLIS, (START + 20 * 24) * HOUR_MILLIS, ::utc)

    @Test
    fun regularsVisitorsNewAndGone() {
        val result = stats(START + 10 * 24)
        assertEquals(2, result.heard)
        assertEquals(1, result.regularCount)
        assertEquals(1, result.visitorCount)
        assertEquals(2, result.arrived)
        assertEquals(1, result.gone)
    }

    @Test
    fun periodNeverHoldsMoreHoursOrDaysThanItsLength() {
        val now = (START + 20 * 24) * HOUR_MILLIS - HOUR_MILLIS / 2
        val day = 24 * HOUR_MILLIS
        assertEquals(24, presenceStats(rows, OWN, now - day, now, ::utc).listenedHours)
        assertEquals(7, presenceStats(rows, OWN, now - 7 * day, now, ::utc).listenedDays)
    }

    @Test
    fun allHistoryHasNothingEarlierToCompareWith() {
        val result = stats(0)
        assertNull(result.arrived)
        assertNull(result.gone)
    }

    @Test
    fun hoursWithoutListeningAreNotAnAbsence() {
        val broken =
            listOf(0L, 1L, 10L, 11L).flatMap { listOf(HeardHour(0, START + it), HeardHour(REGULAR, START + it)) }
        val result = presenceStats(broken, OWN, 0, (START + 12) * HOUR_MILLIS, ::utc)
        assertNull(result.awayHours)
        assertEquals(2f, result.stayHours)
    }
}
