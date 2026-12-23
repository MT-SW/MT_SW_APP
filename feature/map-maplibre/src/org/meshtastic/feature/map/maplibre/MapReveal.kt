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
import kotlinx.coroutines.flow.dropWhile
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState

/** A map that never reports itself drawn (no network, no tiles) is shown anyway after this long. */
private const val REVEAL_TIMEOUT_MS = 2_500L

/**
 * MT_SW: covers a map that is just appearing with the background of the theme and fades it away once the tiles are on
 * screen. The engine's own surface starts white, which was a flash on every opening of a map. Put it right after the
 * map, under the buttons.
 */
@Composable
internal fun MapReveal(mapState: MapState) {
    val cover = remember(mapState) { Animatable(1f) }
    var gone by remember(mapState) { mutableStateOf(false) }
    val fade = MaterialTheme.motionScheme.slowEffectsSpec<Float>()
    LaunchedEffect(mapState) {
        val drawn =
            withTimeoutOrNull(REVEAL_TIMEOUT_MS) {
                // The same moment as "tiles drawn": an idle that follows a rendered frame.
                mapState.events.dropWhile { it !is MapEvent.FrameRendered }.filterIsInstance<MapEvent.Idle>().first()
            }
        Logger.withTag("MapDrawn").d { if (drawn != null) "map revealed" else "map revealed after waiting" }
        cover.animateTo(0f, fade)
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
