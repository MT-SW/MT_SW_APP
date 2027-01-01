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

import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.isoDayNumber
import kotlinx.datetime.toLocalDateTime
import org.meshtastic.core.model.HeardHour
import kotlin.time.Instant

/*
 * MT_SW: who is around. Built from "node heard in this hour"; only hours in which the app heard anything at all count,
 * so a time without a connection does not look like everybody having left.
 */

private const val MILLIS_PER_PRESENCE_HOUR = 3_600_000L
private const val MILLIS_PER_PRESENCE_DAY = 24 * MILLIS_PER_PRESENCE_HOUR

/** From this many listened days on, habits are judged by days; before that by hours. */
private const val DAYS_TO_JUDGE_BY = 5

/** Fewer listened hours than this say nothing about habits. */
private const val MIN_LISTENED_HOURS = 6
private const val REGULAR_SHARE_DAYS = 0.7f
private const val REGULAR_SHARE_HOURS = 0.5f
private const val VISITOR_SHARE = 0.25f
private const val PARTS_OF_DAY = 4
private const val HOURS_OF_DAY = 24
private const val DAYS_OF_WEEK = 7
private const val LISTED_NODES = 5

/** The habits of one node. Stays and absences are average lengths in hours; null when there were none to measure. */
data class NodePresenceHabit(
    val nodeNum: Int,
    val daysHeard: Int,
    val hoursHeard: Int,
    /** 0 night, 1 morning, 2 afternoon, 3 evening: when it is heard most often. */
    val usualPart: Int,
    val stayHours: Float?,
    val awayHours: Float?,
)

/** Everything the "devices in the period" card shows. */
data class PresenceStats(
    val listenedHours: Int = 0,
    val listenedDays: Int = 0,
    val byDays: Boolean = false,
    val firstHourMillis: Long? = null,
    val heard: Int = 0,
    /** Null when the kept history does not reach back far enough to tell. */
    val arrived: Int? = null,
    val gone: Int? = null,
    val regularCount: Int = 0,
    val occasionalCount: Int = 0,
    val visitorCount: Int = 0,
    val regulars: List<NodePresenceHabit> = emptyList(),
    val visitors: List<NodePresenceHabit> = emptyList(),
    val averagePerDay: Float? = null,
    val busiestDay: String? = null,
    val busiestDayCount: Int = 0,
    val stayHours: Float? = null,
    val awayHours: Float? = null,
    /** Average number of devices heard in each hour of the day. */
    val byHour: List<Float?> = emptyList(),
    /** Average number of devices per day, Monday to Sunday; empty before a week of listening. */
    val byWeekday: List<Float?> = emptyList(),
) {
    val enough: Boolean
        get() = listenedHours >= MIN_LISTENED_HOURS
}

private fun systemTime(millis: Long): LocalDateTime =
    Instant.fromEpochMilliseconds(millis).toLocalDateTime(TimeZoneContext.System.currentTimeZone())

private class Runs {
    val stays = mutableListOf<Int>()
    val aways = mutableListOf<Int>()
}

/**
 * Lengths of the stays and absences of a node. A hole in the listening ends both, and an absence counts only when the
 * node was heard before and after it.
 */
private fun runsOf(listened: List<Long>, heard: Set<Long>): Runs {
    val runs = Runs()
    var stay = 0
    var away = 0
    var seen = false
    var previous: Long? = null
    for (hour in listened) {
        if (previous != null && hour != previous + 1) {
            if (stay > 0) runs.stays += stay
            stay = 0
            away = 0
            seen = false
        }
        previous = hour
        if (hour in heard) {
            if (seen && away > 0) runs.aways += away
            away = 0
            stay++
            seen = true
        } else {
            if (stay > 0) runs.stays += stay
            stay = 0
            away++
        }
    }
    if (stay > 0) runs.stays += stay
    return runs
}

private fun List<Int>.averageOrNull(): Float? = if (isEmpty()) null else average().toFloat()

/** How each device of the period shows up, from the hours it was heard in. */
private fun habitsOf(
    heardHours: Map<Int, List<Long>>,
    listened: List<Long>,
    times: Map<Long, LocalDateTime>,
    dayOfHour: Map<Long, String>,
): List<NodePresenceHabit> = heardHours.map { (num, hours) ->
    val heard = hours.toSet()
    val runs = runsOf(listened, heard)
    val parts = IntArray(PARTS_OF_DAY)
    heard.forEach { hour -> times[hour]?.let { parts[it.hour / (HOURS_OF_DAY / PARTS_OF_DAY)]++ } }
    NodePresenceHabit(
        nodeNum = num,
        daysHeard = heard.mapNotNull { dayOfHour[it] }.distinct().size,
        hoursHeard = heard.size,
        usualPart = parts.indices.maxBy { parts[it] },
        stayHours = runs.stays.averageOrNull(),
        awayHours = runs.aways.averageOrNull(),
    )
}

/**
 * The hours of the period that count. The hour [sinceHour] starts at is the first one: the hour already under way when
 * the period began would make "24 h" hold 25 hours. Likewise a period of several days touches one calendar date more
 * than its length, so the oldest, partial date is left out and "7 days" never counts 8.
 */
private fun listenedHoursOf(
    all: List<Long>,
    sinceHour: Long,
    periodDays: Long?,
    localTime: (Long) -> LocalDateTime,
): Map<Long, LocalDateTime> {
    val times = all.filter { it >= sinceHour }.associateWith { localTime(it * MILLIS_PER_PRESENCE_HOUR) }
    if (periodDays == null || periodDays < DAYS_TO_JUDGE_BY) return times
    val dates = times.values.map { it.date }.distinct()
    val kept = dates.takeLast(periodDays.toInt()).toSet()
    return times.filterValues { it.date in kept }
}

/**
 * The statistics of the period that starts at [sinceMillis] (0 = all kept history). [ownNum] is our own node, which is
 * not counted as a device heard.
 */
internal fun presenceStats(
    rows: List<HeardHour>,
    ownNum: Int?,
    sinceMillis: Long,
    nowMillis: Long,
    localTime: (Long) -> LocalDateTime = ::systemTime,
): PresenceStats {
    val allListened = rows.map { it.hour }.distinct().sorted()
    val periodHour = (sinceMillis + MILLIS_PER_PRESENCE_HOUR - 1) / MILLIS_PER_PRESENCE_HOUR
    val periodDays = if (sinceMillis > 0) (nowMillis - sinceMillis) / MILLIS_PER_PRESENCE_DAY else null
    val times = listenedHoursOf(allListened, periodHour, periodDays, localTime)
    val listened = times.keys.toList()
    if (listened.isEmpty()) return PresenceStats()
    // Where the counted time really begins: the period's start, or later when a partial first date was left out.
    val sinceHour = if (periodDays != null && periodDays >= DAYS_TO_JUDGE_BY) listened.first() else periodHour
    val dayOfHour = times.mapValues { it.value.date.toString() }
    val listenedDays = dayOfHour.values.distinct()
    val byDays = listenedDays.size >= DAYS_TO_JUDGE_BY

    val others = rows.filter { it.nodeNum != 0 && it.nodeNum != ownNum }
    val inPeriod = others.filter { it.hour >= sinceHour }.groupBy({ it.nodeNum }, { it.hour })

    val habits = habitsOf(inPeriod, listened, times, dayOfHour)

    fun share(habit: NodePresenceHabit) =
        if (byDays) habit.daysHeard.toFloat() / listenedDays.size else habit.hoursHeard.toFloat() / listened.size
    val regularFrom = if (byDays) REGULAR_SHARE_DAYS else REGULAR_SHARE_HOURS
    val judged = listened.size >= MIN_LISTENED_HOURS
    val regulars = if (judged) habits.filter { share(it) >= regularFrom } else emptyList()
    val visitors = if (judged) habits.filter { share(it) <= VISITOR_SHARE } else emptyList()

    // New and gone need listening from before the period; "all history" has none.
    val hasEarlier = sinceMillis > 0 && allListened.count { it < sinceHour } >= MIN_LISTENED_HOURS
    val previousStart = periodHour - (nowMillis / MILLIS_PER_PRESENCE_HOUR - periodHour)
    val before = if (hasEarlier) others.filter { it.hour < sinceHour } else emptyList()
    val everBefore = before.map { it.nodeNum }.toSet()
    val justBefore = before.filter { it.hour >= previousStart }.map { it.nodeNum }.toSet()

    val perDay = mutableMapOf<String, MutableSet<Int>>()
    val perHour = mutableMapOf<Long, Int>()
    inPeriod.forEach { (num, hours) ->
        hours.forEach { hour ->
            dayOfHour[hour]?.let { perDay.getOrPut(it) { mutableSetOf() }.add(num) }
            perHour[hour] = (perHour[hour] ?: 0) + 1
        }
    }
    val countOfDay = listenedDays.associateWith { perDay[it]?.size ?: 0 }
    val busiest = countOfDay.maxByOrNull { it.value }
    val byHour =
        (0 until HOURS_OF_DAY).map { ofDay ->
            listened.filter { times[it]?.hour == ofDay }.map { perHour[it] ?: 0 }.averageOrNull()
        }
    val weekdayOfDay = times.values.associate { it.date.toString() to it.dayOfWeek.isoDayNumber - 1 }
    val byWeekday =
        if (listenedDays.size < DAYS_OF_WEEK) {
            emptyList()
        } else {
            (0 until DAYS_OF_WEEK).map { weekday ->
                countOfDay.filterKeys { weekdayOfDay[it] == weekday }.values.toList().averageOrNull()
            }
        }

    return PresenceStats(
        listenedHours = listened.size,
        listenedDays = listenedDays.size,
        byDays = byDays,
        firstHourMillis = listened.first() * MILLIS_PER_PRESENCE_HOUR,
        heard = habits.size,
        arrived = if (hasEarlier) habits.count { it.nodeNum !in everBefore } else null,
        gone = if (hasEarlier) justBefore.count { it !in inPeriod } else null,
        regularCount = regulars.size,
        occasionalCount = if (judged) habits.size - regulars.size - visitors.size else 0,
        visitorCount = visitors.size,
        regulars = regulars.sortedByDescending { it.hoursHeard }.take(LISTED_NODES),
        visitors = visitors.sortedByDescending { it.hoursHeard }.take(LISTED_NODES),
        averagePerDay = countOfDay.values.toList().averageOrNull(),
        busiestDay = busiest?.takeIf { it.value > 0 }?.key,
        busiestDayCount = busiest?.value ?: 0,
        stayHours = habits.mapNotNull { it.stayHours }.takeIf { it.isNotEmpty() }?.average()?.toFloat(),
        awayHours = habits.mapNotNull { it.awayHours }.takeIf { it.isNotEmpty() }?.average()?.toFloat(),
        byHour = byHour,
        byWeekday = byWeekday,
    )
}
