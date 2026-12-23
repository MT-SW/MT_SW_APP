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
@file:Suppress("LongMethod", "TooManyFunctions")

package org.meshtastic.feature.map.maplibre

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState

/** A map that never reports a frame (no network, no engine) is shown anyway after this long. */
private const val FIRST_FRAME_TIMEOUT_MS = 1_500L

/** After the first frame the tiles get this long to arrive, so they do not pop in; the fade does not wait longer. */
private const val TILES_GRACE_MS = 300L

/** Long enough to be seen as the map emerging, not as a jump. */
private const val FADE_MS = 900

/** The main map: the screen transition already dissolves into it, so its cover must be out of the way quickly. */
private const val QUICK_TILES_GRACE_MS = 100L
private const val QUICK_FADE_MS = 200

/**
 * MT_SW: a map that is just appearing emerges slowly from the background of the theme. The fade starts with the first
 * frame the engine draws, not when every tile has arrived: waiting for that left an empty (on a dark theme: black)
 * screen and then a sudden map. Put it right after the map, under the buttons.
 */
@Composable
internal fun MapReveal(mapState: MapState, quick: Boolean = false) {
    val cover = remember(mapState) { Animatable(1f) }
    var gone by remember(mapState) { mutableStateOf(false) }
    LaunchedEffect(mapState) {
        var idle = false
        val drawn =
            withTimeoutOrNull(FIRST_FRAME_TIMEOUT_MS) {
                mapState.events.first { it is MapEvent.FrameRendered }
            }
        if (drawn != null) {
            idle = withTimeoutOrNull(if (quick) QUICK_TILES_GRACE_MS else TILES_GRACE_MS) { mapState.events.first { it is MapEvent.Idle } } != null
        }
        Logger.withTag("MapDrawn").d { "map emerging: first frame ${drawn != null}, tiles ready $idle" }
        cover.animateTo(0f, tween(if (quick) QUICK_FADE_MS else FADE_MS, easing = LinearOutSlowInEasing))
        gone = true
    }
    if (!gone) {
        Box(
            Modifier.fillMaxSize()
                .graphicsLayer { alpha = cover.value }
                .background(MaterialTheme.colorScheme.background),
        )
    }
}
