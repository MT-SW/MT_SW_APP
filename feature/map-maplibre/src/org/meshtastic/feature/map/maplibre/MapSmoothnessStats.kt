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

package org.meshtastic.feature.map.maplibre

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.withFrameNanos
import co.touchlab.kermit.Logger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState
import org.maplibre.compose.map.RenderStats
import kotlin.time.Duration
import kotlin.time.TimeMark
import kotlin.time.TimeSource

/**
 * MT_SW: one line in the log after every move of the map, smooth or not: how many frames the screen and the map drew
 * while it moved, and how long the screen stood still at worst. The camera counter next to it writes only windows with
 * slow frames and counts camera changes, which missed stutter the user could see.
 */
@Composable
internal fun MapSmoothnessStats(mapState: MapState) {
    LaunchedEffect(mapState) {
        snapshotFlow { mapState.cameraMotion.inProgress }.collectLatest { moving -> if (moving) measureMove(mapState) }
    }
    MapSummaryStats(mapState)
}

/**
 * MT_SW: what slows the map down, summed up every few seconds and written only if the map drew anything: its frames
 * (also while nobody touches it), how late the main thread is, who uses the processor and what was rebuilt.
 */
@Composable
private fun MapSummaryStats(mapState: MapState) {
    LaunchedEffect(mapState) {
        Logger.i { "Mapa: układ graficzny ${withContext(Dispatchers.Default) { mapGraphicsInfo() }}" }
    }
    LaunchedEffect(mapState) {
        val frames = FrameTimes()
        var sourceErrors = 0
        var styleErrors = 0
        var latest = 0L
        var lateSum = 0L
        var lateCount = 0
        launch {
            mapState.events.collect { event ->
                when (event) {
                    is MapEvent.FrameRendered -> frames.add(event.stats)
                    is MapEvent.SourceDataFailed -> sourceErrors++
                    is MapEvent.StyleLoadFailed -> styleErrors++
                    is MapEvent.StyleLoaded -> Logger.i { "Mapa: styl wczytany" }
                    else -> Unit
                }
            }
        }
        // The main thread's delay: how much later than asked it wakes up.
        launch {
            while (true) {
                val mark = TimeSource.Monotonic.markNow()
                delay(PROBE_MS)
                val late = (mark.elapsedNow().inWholeMilliseconds - PROBE_MS).coerceAtLeast(0)
                latest = maxOf(latest, late)
                lateSum += late
                lateCount++
            }
        }
        var before = withContext(Dispatchers.Default) { mapProcessSample() }
        var mark = TimeSource.Monotonic.markNow()
        while (true) {
            delay(SUMMARY_MS)
            val now = withContext(Dispatchers.Default) { mapProcessSample() }
            val span = mark.elapsedNow().inWholeMilliseconds.coerceAtLeast(1)
            mark = TimeSource.Monotonic.markNow()
            val load = MapLoad.take()
            if (frames.count > 0) {
                val threads =
                    now.threadMillis
                        .map { (name, millis) -> name to millis - (before.threadMillis[name] ?: 0) }
                        .sortedByDescending { it.second }
                        .take(TOP_THREADS)
                        .joinToString { (name, millis) -> "$name ${millis * PERCENT / span}%" }
                val line =
                    "Mapa ($mapRendererUsed): przez $span ms ${frames.take()}; wątek główny spóźniony średnio " +
                        "${lateSum / lateCount.coerceAtLeast(1)} ms, najwięcej $latest ms; procesor " +
                        "${(now.cpuMillis - before.cpuMillis) * PERCENT / span}% (100% = 1 rdzeń; $threads); " +
                        "${now.memory}; $load; błędy źródeł $sourceErrors, stylu $styleErrors"
                Logger.i { line }
            }
            before = now
            sourceErrors = 0
            styleErrors = 0
            latest = 0
            lateSum = 0
            lateCount = 0
        }
    }
}

/** The map's own measurements of its frames, summed up. */
private class FrameTimes {
    var count = 0
        private set

    private var full = 0
    private var repaint = 0
    private var placement = 0
    private var encoding = Duration.ZERO
    private var rendering = Duration.ZERO
    private var longestRender = Duration.ZERO
    private var drawCalls = 0L
    private var longestGap = 0L
    private var last: TimeMark? = null

    fun add(stats: RenderStats) {
        count++
        if (stats.mode == RenderStats.Mode.Full) full++
        if (stats.needsRepaint) repaint++
        if (stats.placementChanged) placement++
        encoding += stats.encodingTime
        rendering += stats.renderingTime
        longestRender = maxOf(longestRender, stats.renderingTime)
        drawCalls += stats.drawCallCount
        last?.let { longestGap = maxOf(longestGap, it.elapsedNow().inWholeMilliseconds) }
        last = TimeSource.Monotonic.markNow()
    }

    /** The sums as a piece of a log line; reading them starts again. */
    fun take(): String {
        val frames = count.coerceAtLeast(1)
        val line =
            "klatki mapy $count (pełne $full, z prośbą o następną $repaint, przestawione napisy $placement), " +
                "przygotowanie średnio ${(encoding / frames).inWholeMilliseconds} ms, rysowanie średnio " +
                "${(rendering / frames).inWholeMilliseconds} ms, najdłużej ${longestRender.inWholeMilliseconds} ms, " +
                "największa przerwa $longestGap ms, poleceń rysowania na klatkę ${drawCalls / frames}"
        count = 0
        full = 0
        repaint = 0
        placement = 0
        encoding = Duration.ZERO
        rendering = Duration.ZERO
        longestRender = Duration.ZERO
        drawCalls = 0
        longestGap = 0
        last = null
        return line
    }
}

/** Counts until it is cancelled, which is when the camera stops, and then writes the line. */
private suspend fun measureMove(mapState: MapState) = coroutineScope {
    val times = FrameTimes()
    var screenFrames = 0
    var slow = 0
    var total = 0L
    var longest = 0L
    launch { mapState.events.filterIsInstance<MapEvent.FrameRendered>().collect { times.add(it.stats) } }
    try {
        var previous = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val gap = (now - previous) / NANOS_PER_MILLI
            previous = now
            screenFrames++
            total += gap
            if (gap > SLOW_SCREEN_FRAME_MS) slow++
            longest = maxOf(longest, gap)
        }
    } finally {
        if (total >= SHORTEST_MOVE_MS) {
            val mapFrames = times.count
            val details = times.take()
            Logger.i {
                "Mapa ($mapRendererUsed): ruch $total ms, klatki ekranu $screenFrames, wolne $slow, " +
                    "najdłuższa $longest ms, " +
                    "${mapFrames * MILLIS_PER_SECOND / total} klatek mapy na sekundę; $details"
            }
        }
    }
}

private const val NANOS_PER_MILLI = 1_000_000L
private const val MILLIS_PER_SECOND = 1_000L
private const val SLOW_SCREEN_FRAME_MS = 32
private const val SHORTEST_MOVE_MS = 200
private const val SUMMARY_MS = 10_000L
private const val PROBE_MS = 250L
private const val TOP_THREADS = 5
private const val PERCENT = 100
