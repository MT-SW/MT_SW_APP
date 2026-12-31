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
package org.meshtastic.core.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.withFrameNanos
import co.touchlab.kermit.Logger
import kotlin.time.TimeMark
import kotlin.time.TimeSource

/** What screens tell the log about themselves: only numbers, never anything about people. */
object ScreenFacts {
    /** How many entries the list of the screen holds. */
    var items: Int? = null

    /** When the heavy parts of the screen were let in. */
    internal var settledAt: TimeSource.Monotonic.ValueTimeMark? = null
}

/** Memory of the app and of its cleaning, in the words of the platform, or null where it cannot be read cheaply. */
internal expect fun memorySnapshot(): MemorySnapshot?

internal class MemorySnapshot(val usedMb: Long, val cleanings: Long?)

/** How long after a screen change the frames are timed. */
private const val WATCHED_NANOS = 2_500_000_000L

/** A frame that took longer than this is counted as slow, and a gap this long is a visible hang. */
private const val SLOW_MS = 32L
private const val STALL_MS = 250L

private const val NANOS_PER_MS = 1_000_000L

/**
 * One line in the log for a change of screen, written once the first moments of the new one have passed (or when it is
 * left before that). Frames are asked for only during those moments. [what] describes the change.
 */
@Composable
internal fun ScreenTransitionLog(key: Any?, what: () -> String) {
    val describe by rememberUpdatedState(what)
    LaunchedEffect(key) {
        val change = describe()
        val began = TimeSource.Monotonic.markNow()
        val before = memorySnapshot()
        var firstFrame = -1L
        var slow = 0
        var longest = 0L
        var complete = false
        var lastFrame: TimeMark? = null
        try {
            val start = withFrameNanos { it }
            firstFrame = began.elapsedNow().inWholeMilliseconds
            var previous = start
            lastFrame = TimeSource.Monotonic.markNow()
            while (previous - start < WATCHED_NANOS) {
                val now = withFrameNanos { it }
                val gap = (now - previous) / NANOS_PER_MS
                if (gap > SLOW_MS) slow++
                longest = maxOf(longest, gap)
                previous = now
                lastFrame = TimeSource.Monotonic.markNow()
            }
            complete = true
        } finally {
            val heavy = ScreenFacts.settledAt?.let { (it - began).inWholeMilliseconds }
            val after = memorySnapshot()
            // A screen left while nothing was being drawn: the gap has no next frame that would count it.
            val quiet = lastFrame?.takeIf { !complete }?.elapsedNow()?.inWholeMilliseconds ?: 0L
            val line = buildString {
                append(change)
                append(", first frame $firstFrame ms")
                heavy?.let { append(", heavy parts $it ms") }
                append(", slow frames $slow, longest $longest ms")
                ScreenFacts.items?.let { append(", items $it") }
                if (after != null) {
                    append(", memory ${after.usedMb} MB")
                    before?.let { append(" (${after.usedMb - it.usedMb} MB)") }
                    val was = before?.cleanings
                    if (was != null && after.cleanings != null) append(", cleanings ${after.cleanings - was}")
                }
                if (quiet >= STALL_MS) append(", no frame for the last $quiet ms")
                if (!complete) append(", left after ${began.elapsedNow().inWholeMilliseconds} ms")
            }
            val log = Logger.withTag("Transition")
            if (longest >= STALL_MS || quiet >= STALL_MS) log.w { line } else log.i { line }
        }
    }
}
