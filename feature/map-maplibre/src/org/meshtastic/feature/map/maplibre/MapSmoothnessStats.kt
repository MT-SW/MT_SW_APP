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
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.launch
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState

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
}

/** Counts until it is cancelled, which is when the camera stops, and then writes the line. */
private suspend fun measureMove(mapState: MapState) = coroutineScope {
    var mapFrames = 0
    var screenFrames = 0
    var slow = 0
    var total = 0L
    var longest = 0L
    launch { mapState.events.filterIsInstance<MapEvent.FrameRendered>().collect { mapFrames++ } }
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
            Logger.i {
                "Mapa: ruch $total ms, klatki ekranu $screenFrames, wolne $slow, najdłuższa $longest ms, " +
                    "klatki mapy $mapFrames (${mapFrames * MILLIS_PER_SECOND / total} na sekundę)"
            }
        }
    }
}

private const val NANOS_PER_MILLI = 1_000_000L
private const val MILLIS_PER_SECOND = 1_000L
private const val SLOW_SCREEN_FRAME_MS = 32
private const val SHORTEST_MOVE_MS = 200
