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
import androidx.compose.runtime.withFrameNanos
import co.touchlab.kermit.Logger

/** How long after a screen change the frames are timed. */
private const val WATCHED_NANOS = 2_500_000_000L

/** A gap between two frames this long is a visible hang. */
private const val STALL_MS = 250L

private const val NANOS_PER_MS = 1_000_000L

/**
 * Writes to the log when the screen hangs right after a screen change. Only the first moments of a screen are timed, so
 * no frames are asked for while it just stands. [screen] is the name of the route, never anything about people.
 */
@Composable
internal fun ScreenStallLog(screen: String) {
    LaunchedEffect(screen) {
        val start = withFrameNanos { it }
        var previous = start
        while (previous - start < WATCHED_NANOS) {
            val now = withFrameNanos { it }
            val gap = (now - previous) / NANOS_PER_MS
            if (gap >= STALL_MS) {
                Logger.withTag("Stall").w {
                    "screen $screen: no frame for $gap ms, ${(now - start) / NANOS_PER_MS} ms after the change"
                }
            }
            previous = now
        }
    }
}
