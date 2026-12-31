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
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Instant

private const val MINUTE = 60_000L
private const val HOUR = 60 * MINUTE
private const val DAY = 24 * HOUR

/** Monday 2026-01-05 00:00 UTC. */
private const val MONDAY = 1_767_571_200_000L

class TrafficRatesTest {
    private fun reading(time: Long, rx: Int, uptime: Int? = null) =
        TrafficReading(time, uptime, rx = rx, tx = 0, dupe = 0, relay = 0, bad = 0)

    private fun utc(millis: Long) = Instant.fromEpochMilliseconds(millis).toLocalDateTime(TimeZone.UTC)

    @Test
    fun rateIsTheDifferenceOfTwoReadings() {
        val intervals = trafficIntervals(listOf(reading(0, 100), reading(15 * MINUTE, 130)))
        assertEquals(30, intervals.single().rx)
        assertEquals(2f, intervals.averagePerMinute())
    }

    @Test
    fun restartAndHoleGiveNoInterval() {
        val restart = listOf(reading(0, 500, uptime = 9000), reading(15 * MINUTE, 20, uptime = 300))
        assertTrue(trafficIntervals(restart).isEmpty())
        val hole = listOf(reading(0, 100), reading(5 * HOUR, 900), reading(5 * HOUR + 15 * MINUTE, 915))
        assertEquals(listOf(15), trafficIntervals(hole).map { it.rx })
    }

    @Test
    fun reportsDeliveredAtOnceAreMeasuredByTheRadiosRunningTime() {
        val late = listOf(reading(HOUR, 100, uptime = 1000), reading(HOUR + 1000, 130, uptime = 1900))
        val interval = trafficIntervals(late).single()
        assertEquals(15 * MINUTE, interval.durationMillis)
    }

    @Test
    fun emptyWindowIsUnknownNotZero() {
        val intervals = trafficIntervals(listOf(reading(0, 0), reading(30 * MINUTE, 60)))
        assertEquals(30, intervals.receivedBetween(0, 15 * MINUTE))
        assertNull(intervals.receivedBetween(HOUR, 2 * HOUR))
    }

    @Test
    fun weekendAndTimeOfDayAreFound() {
        var rx = 0
        val readings = mutableListOf<TrafficReading>()
        // A week of readings every 30 minutes: twice as much at weekends, and evenings busier than the rest.
        var time = MONDAY
        while (time <= MONDAY + 7 * DAY) {
            readings += reading(time, rx)
            val local = utc(time)
            val weekend = (time - MONDAY) / DAY >= 5
            rx += (if (local.hour >= 18) 60 else 30) * (if (weekend) 2 else 1)
            time += 30 * MINUTE
        }
        val result = trafficTendencies(trafficIntervals(readings), ::utc)
        assertEquals(100, result.weekendChange)
        assertEquals(3, result.byPartOfDay.indices.maxBy { result.byPartOfDay[it] ?: 0f })
        assertEquals(7, result.byWeekday.size)
        assertEquals(24, result.byHour.size)
    }

    @Test
    fun oneDayIsTooLittleForTendencies() {
        val readings = listOf(reading(MONDAY, 0), reading(MONDAY + 30 * MINUTE, 10))
        assertTrue(trafficTendencies(trafficIntervals(readings), ::utc).byHour.isEmpty())
    }
}
