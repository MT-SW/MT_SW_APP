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
import kotlin.math.roundToInt
import kotlin.time.Instant

/*
 * MT_SW: how fast packets come in. A radio reports counters that only grow since it was started, so the rate is the
 * difference of two readings divided by the time between them.
 */

/** One report of the counters. */
internal data class TrafficReading(
    val timeMillis: Long,
    val uptimeSeconds: Int?,
    val rx: Int,
    val tx: Int,
    val dupe: Int,
    val relay: Int,
    val bad: Int,
)

/** What happened between two readings. */
internal data class TrafficInterval(
    val startMillis: Long,
    val endMillis: Long,
    val rx: Int,
    val tx: Int,
    val dupe: Int,
    val relay: Int,
    val bad: Int,
) {
    val durationMillis: Long
        get() = endMillis - startMillis
}

/** The unit the rate is shown in; rates are kept per minute and multiplied by [minutes]. */
internal enum class TrafficUnit(val label: String, val format: String, val minutes: Int) {
    MINUTE("Na minutę", "%1$s/min", 1),
    HOUR("Na godzinę", "%1$s/godz.", 60),
    DAY("Na dobę", "%1$s/dobę", 24 * 60),
    ;

    companion object {
        fun of(index: Int): TrafficUnit = entries.getOrElse(index) { HOUR }
    }
}

/** A longer silence than this is a hole in the data: nothing is spread over it. The radio reports every 15 minutes. */
internal const val TRAFFIC_MAX_GAP_MILLIS = 60 * 60 * 1000L

/** Readings closer to each other than this are one and the same. */
private const val MIN_INTERVAL_MILLIS = 30_000L

private const val MILLIS_PER_SEC = 1000L
internal const val MILLIS_PER_TRAFFIC_MINUTE = 60_000L
private const val MILLIS_PER_TRAFFIC_HOUR = 60 * MILLIS_PER_TRAFFIC_MINUTE
private const val MILLIS_PER_TRAFFIC_DAY = 24 * MILLIS_PER_TRAFFIC_HOUR

/** The counters of a history entry, or null when it carries none (other kinds of telemetry). */
internal fun org.meshtastic.core.model.NodeMetricsHistoryEntry.toTrafficReading(): TrafficReading? {
    val received = packetsRx ?: return null
    return TrafficReading(
        timeMillis = timestamp,
        uptimeSeconds = uptimeSeconds?.takeIf { it > 0 },
        rx = received,
        tx = packetsTx ?: 0,
        dupe = rxDupe ?: 0,
        relay = txRelay ?: 0,
        bad = packetsRxBad ?: 0,
    )
}

/**
 * The intervals between readings. A restart of the radio (the counters or its running time go back) and a hole longer
 * than [TRAFFIC_MAX_GAP_MILLIS] give no interval. The radio's own running time measures the interval when it is there,
 * so reports that reach the phone late and all at once do not look like a burst of traffic.
 */
internal fun trafficIntervals(readings: List<TrafficReading>): List<TrafficInterval> {
    val result = mutableListOf<TrafficInterval>()
    var previous: TrafficReading? = null
    for (next in readings.sortedBy { it.timeMillis }) {
        val last = previous
        if (last == null) {
            previous = next
            continue
        }
        val elapsed = next.timeMillis - last.timeMillis
        val before = last.uptimeSeconds
        val after = next.uptimeSeconds
        val restarted = next.rx < last.rx || next.tx < last.tx || (before != null && after != null && after < before)
        val duration =
            if (before != null && after != null) (after - before) * MILLIS_PER_SEC else elapsed
        if (!restarted && duration < MIN_INTERVAL_MILLIS) continue
        previous = next
        if (restarted || elapsed > TRAFFIC_MAX_GAP_MILLIS || duration > TRAFFIC_MAX_GAP_MILLIS) continue
        result +=
            TrafficInterval(
                startMillis = next.timeMillis - duration,
                endMillis = next.timeMillis,
                rx = next.rx - last.rx,
                tx = next.tx - last.tx,
                dupe = (next.dupe - last.dupe).coerceAtLeast(0),
                relay = (next.relay - last.relay).coerceAtLeast(0),
                bad = (next.bad - last.bad).coerceAtLeast(0),
            )
    }
    return result
}

/** Packets counted over [millis] of measured time. */
private class Bucket {
    var packets = 0.0
    var millis = 0L

    fun add(part: Double, duration: Long) {
        packets += part
        millis += duration
    }

    /** Packets per minute, or null when too little time was measured to say anything. */
    fun rate(minMillis: Long = MIN_BUCKET_MILLIS): Float? =
        if (millis < minMillis) null else (packets * MILLIS_PER_TRAFFIC_MINUTE / millis).toFloat()
}

private const val MIN_BUCKET_MILLIS = 15 * MILLIS_PER_TRAFFIC_MINUTE

/** Packets received between [fromMillis] and [toMillis]; null when nothing was measured there. */
internal fun List<TrafficInterval>.receivedBetween(fromMillis: Long, toMillis: Long): Int? {
    var sum = 0.0
    var any = false
    for (interval in this) {
        val overlap = minOf(interval.endMillis, toMillis) - maxOf(interval.startMillis, fromMillis)
        if (overlap <= 0 || interval.durationMillis <= 0) continue
        sum += interval.rx.toDouble() * overlap / interval.durationMillis
        any = true
    }
    return if (any) sum.roundToInt() else null
}

/** Average packets per minute over the measured time. */
internal fun List<TrafficInterval>.averagePerMinute(): Float? {
    val millis = sumOf { it.durationMillis }
    return if (millis <= 0) null else (sumOf { it.rx }.toDouble() * MILLIS_PER_TRAFFIC_MINUTE / millis).toFloat()
}

/**
 * The points of a rate chart (packets per minute of [value]): every interval on a short range, hourly averages on a
 * longer one.
 */
internal fun List<TrafficInterval>.ratePoints(value: (TrafficInterval) -> Int): List<MetricPoint> {
    if (isEmpty()) return emptyList()
    val hourly = last().endMillis - first().startMillis > 2 * MILLIS_PER_TRAFFIC_DAY
    val groups = if (hourly) groupBy { it.endMillis / MILLIS_PER_TRAFFIC_HOUR }.values else map { listOf(it) }
    return groups.map { group ->
        val millis = group.sumOf { it.durationMillis }.coerceAtLeast(1L)
        MetricPoint(
            group.last().endMillis,
            (group.sumOf { value(it) }.toDouble() * MILLIS_PER_TRAFFIC_MINUTE / millis).toFloat(),
        )
    }
}

/**
 * When the traffic is heavy. All rates are packets per minute; an empty list means there is not enough data yet.
 * Changes are in percent.
 */
internal data class TrafficTendencies(
    /** 24 values, one per hour of the day. */
    val byHour: List<Float?> = emptyList(),
    /** Night, morning, afternoon, evening. */
    val byPartOfDay: List<Float?> = emptyList(),
    /** Monday to Sunday. */
    val byWeekday: List<Float?> = emptyList(),
    /** Saturday and Sunday compared with the other days. */
    val weekendChange: Int? = null,
    /** The newer half of the measured period compared with the older one. */
    val trendChange: Int? = null,
)

private const val HOURS = 24
private const val PARTS = 4
private const val WEEK_DAYS = 7
private const val HOURS_PER_PART = HOURS / PARTS
private const val WEEKEND_FROM = 5
private const val DAYS_FOR_HOURS = 2
private const val DAYS_FOR_WEEK = 7
private const val PERCENT_BASE = 100

private fun systemLocalTime(millis: Long): LocalDateTime =
    Instant.fromEpochMilliseconds(millis).toLocalDateTime(TimeZoneContext.System.currentTimeZone())

private fun percentChange(now: Float?, before: Float?): Int? =
    if (now == null || before == null || before <= 0f) null else ((now - before) / before * PERCENT_BASE).roundToInt()

internal fun trafficTendencies(
    intervals: List<TrafficInterval>,
    localTime: (Long) -> LocalDateTime = ::systemLocalTime,
): TrafficTendencies {
    if (intervals.isEmpty()) return TrafficTendencies()
    val hours = List(HOURS) { Bucket() }
    val parts = List(PARTS) { Bucket() }
    val weekdays = List(WEEK_DAYS) { Bucket() }
    val weekend = Bucket()
    val workdays = Bucket()
    val older = Bucket()
    val newer = Bucket()
    val days = mutableSetOf<String>()
    val middle = (intervals.minOf { it.startMillis } + intervals.maxOf { it.endMillis }) / 2
    for (interval in intervals) {
        var from = interval.startMillis
        // An interval is cut at full hours, so each hour gets only its own part.
        while (from < interval.endMillis) {
            val local = localTime(from)
            val intoHour =
                local.minute * MILLIS_PER_TRAFFIC_MINUTE + local.second * MILLIS_PER_SEC +
                    local.nanosecond / 1_000_000
            val to = minOf(interval.endMillis, from + MILLIS_PER_TRAFFIC_HOUR - intoHour)
            val duration = to - from
            val packets = interval.rx.toDouble() * duration / interval.durationMillis
            val weekday = local.dayOfWeek.isoDayNumber - 1
            hours[local.hour].add(packets, duration)
            parts[local.hour / HOURS_PER_PART].add(packets, duration)
            weekdays[weekday].add(packets, duration)
            (if (weekday >= WEEKEND_FROM) weekend else workdays).add(packets, duration)
            (if (from < middle) older else newer).add(packets, duration)
            days += local.date.toString()
            from = to
        }
    }
    val enoughDays = days.size >= DAYS_FOR_HOURS
    val enoughWeek = days.size >= DAYS_FOR_WEEK
    return TrafficTendencies(
        byHour = if (enoughDays) hours.map { it.rate() } else emptyList(),
        byPartOfDay = if (enoughDays) parts.map { it.rate() } else emptyList(),
        byWeekday = if (enoughWeek) weekdays.map { it.rate() } else emptyList(),
        weekendChange = if (enoughWeek) percentChange(weekend.rate(), workdays.rate()) else null,
        trendChange = if (enoughDays) percentChange(newer.rate(), older.rate()) else null,
    )
}

/** Everything the traffic cards show. */
internal data class TrafficStats(
    val latestPerMinute: Float? = null,
    val averagePerMinute: Float? = null,
    val lastHour: Int? = null,
    val today: Int? = null,
    val lastDay: Int? = null,
    val inRange: Int? = null,
    val firstReadingMillis: Long? = null,
    /** The newest reading: the counters since the radio was started. */
    val counters: TrafficReading? = null,
    val tendencies: TrafficTendencies = TrafficTendencies(),
)

private fun startOfDay(nowMillis: Long): Long {
    val local = systemLocalTime(nowMillis)
    val sinceMidnight =
        local.hour * MILLIS_PER_TRAFFIC_HOUR + local.minute * MILLIS_PER_TRAFFIC_MINUTE +
            local.second * MILLIS_PER_SEC
    return nowMillis - sinceMidnight
}

/** Numbers of [readings]; "in range", the average and the tendencies count only what ends after [sinceMillis]. */
internal fun trafficStats(readings: List<TrafficReading>, nowMillis: Long, sinceMillis: Long = 0L): TrafficStats {
    val all = trafficIntervals(readings)
    val inRange = all.filter { it.endMillis >= sinceMillis }
    val latest = all.lastOrNull()?.takeIf { nowMillis - it.endMillis <= TRAFFIC_MAX_GAP_MILLIS }
    return TrafficStats(
        latestPerMinute = latest?.let { listOf(it).averagePerMinute() },
        averagePerMinute = inRange.averagePerMinute(),
        lastHour = all.receivedBetween(nowMillis - MILLIS_PER_TRAFFIC_HOUR, nowMillis),
        today = all.receivedBetween(startOfDay(nowMillis), nowMillis),
        lastDay = all.receivedBetween(nowMillis - MILLIS_PER_TRAFFIC_DAY, nowMillis),
        inRange = if (inRange.isEmpty()) null else inRange.sumOf { it.rx },
        firstReadingMillis = inRange.firstOrNull()?.startMillis,
        counters = readings.maxByOrNull { it.timeMillis },
        tendencies = trafficTendencies(inRange),
    )
}
