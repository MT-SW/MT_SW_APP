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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.component.SLIDE_SLOWER
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.core.ui.component.rememberScreenSettled
import kotlin.math.roundToInt

/** A map that never reports a frame (no network, no engine) is shown anyway after this long. */
private const val FIRST_FRAME_TIMEOUT_MS = 1_500L

/** After the first frame the tiles and the credit get this long to arrive, so they do not pop in during the fade. */
private const val TILES_GRACE_MS = 350L

/** The length of the dissolve at the normal screen animation speed. */
private const val FADE_MS = 400

/** Not zero: a map that is not drawn at all would not start drawing. */
private const val HIDDEN_ALPHA = 0.01f

/**
 * MT_SW: the map and whatever is put on the same box (buttons, credit) fade in together, evenly, once the map has been
 * drawn. Nothing is laid over them: it is their own transparency that changes. The pace follows the screen animation
 * speed. The map has to be drawn in a way that takes transparency, see [fadeableSurface].
 */
@Composable
internal fun Modifier.mapReveal(mapState: MapState): Modifier {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val shown = remember(mapState) { Animatable(HIDDEN_ALPHA) }
    val settled by rememberUpdatedState(rememberScreenSettled(1f / SLIDE_SLOWER))
    NativeMapFade(mapState) { shown.value }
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
        if (mapFadeWaitsForScreen) snapshotFlow { settled }.first { it }
        shown.animateTo(1f, tween((FADE_MS * scale).roundToInt(), easing = LinearEasing))
    }
    return graphicsLayer {
        alpha = shown.value
        compositingStrategy = mapFadeStrategy
    }
}
