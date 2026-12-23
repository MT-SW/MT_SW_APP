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
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.feature.map.maplibre.style.Basemap
import org.meshtastic.feature.map.maplibre.style.Basemaps
import kotlin.math.roundToInt

/** A map that never reports a frame (no network, no engine) is shown anyway after this long. */
private const val FIRST_FRAME_TIMEOUT_MS = 1_500L

/** After the first frame the tiles and the credit get this long to arrive, so they do not pop in during the fade. */
private const val TILES_GRACE_MS = 700L

/** The length of the dissolve at the normal screen animation speed; long enough to be seen as one, not as a jump. */
private const val FADE_MS = 600

/**
 * MT_SW: a map that is just appearing comes out of a plain cover in one even dissolve, together with whatever the cover
 * lies over (the buttons and the credit of the map screen). The pace follows the screen animation speed; an even (linear)
 * fade has no slow start and no sudden end. Put it above everything that should appear with the map.
 */
@Composable
internal fun MapReveal(mapState: MapState, basemap: Basemap) {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val cover = remember(mapState) { Animatable(1f) }
    var gone by remember(mapState) { mutableStateOf(false) }
    LaunchedEffect(mapState) {
        var idle = false
        val drawn =
            withTimeoutOrNull(FIRST_FRAME_TIMEOUT_MS) {
                mapState.events.first { it is MapEvent.FrameRendered }
            }
        if (drawn != null) {
            idle = withTimeoutOrNull(TILES_GRACE_MS) { mapState.events.first { it is MapEvent.Idle } } != null
        }
        Logger.withTag("MapDrawn").d { "map emerging: first frame ${drawn != null}, tiles ready $idle" }
        cover.animateTo(0f, tween((FADE_MS * scale).roundToInt(), easing = LinearEasing))
        gone = true
    }
    if (!gone) {
        Box(
            Modifier.fillMaxSize()
                .graphicsLayer { alpha = cover.value }
                .background(coverColor(basemap)),
        )
    }
}

/** The map screen before its stored choices are read: the plain cover, in the colour the theme's map will have. */
@Composable
internal fun MapNotReady(modifier: Modifier = Modifier) {
    val dark = MaterialTheme.colorScheme.background.luminance() < DARK_BELOW
    Box(modifier.fillMaxSize().background(if (dark) DARK_LAND else LIGHT_LAND))
}

private const val DARK_BELOW = 0.5f

/**
 * The cover has the colour of the land on the chosen map, not of the app theme: from the first moment the screen heads
 * towards what the map will look like, so a light map only brightens and never passes through a dark screen.
 */
private fun coverColor(basemap: Basemap): Color =
    if (basemap.id == Basemaps.Dark.id || basemap.id == Basemaps.OpenStreetMapDark.id) DARK_LAND else LIGHT_LAND

private val LIGHT_LAND = Color(0xFFF2EFE9)
private val DARK_LAND = Color(0xFF171717)
