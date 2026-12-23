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
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.MapEvent
import org.maplibre.compose.map.MapState
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.rememberMotionScale
import org.meshtastic.core.ui.component.rememberScreenSettled
import kotlin.math.roundToInt
import kotlin.time.TimeSource

/** A map that never reports a frame (no network, no engine) is shown anyway after this long. */
private const val FIRST_FRAME_TIMEOUT_MS = 1_500L

/** After the first frame the tiles and the credit get this long to arrive, so they do not pop in during the fade. */
private const val TILES_GRACE_MS = 350L

/** The length of the dissolve at the normal screen animation speed. */
private const val FADE_MS = 400

/**
 * On the iPhone the waiting circle stays until the map is really drawn: fading to a map without its pictures showed a
 * dark screen. This is the longest it waits, and how long the map has to stay still to count as drawn.
 */
private const val IOS_DRAWN_TIMEOUT_MS = 2_500L
private const val IOS_STILL_MS = 150L

/** Shorter on the iPhone: the map is complete by then, and the person has already waited. */
private const val IOS_FADE_MS = 250

/** Not zero: a map that is not drawn at all would not start drawing. */
private const val HIDDEN_ALPHA = 0.01f

/**
 * On the iPhone, the part of the screen's entrance after which the map itself is built (about as long as the way onto
 * the map takes).
 */
private const val MAP_BUILT_AT = 0.3f

/**
 * False for a moment on the iPhone. Building the system's map holds the whole app up: done at once, the tap on the tab
 * seemed to do nothing. So first the screen comes in with a waiting circle and then the map is built under it.
 */
@Composable
internal fun rememberMapMayBeBuilt(): Boolean {
    if (!mapFadeWaitsForScreen) return true
    return rememberScreenSettled(MAP_BUILT_AT)
}

/**
 * The box of a map with everything on it, fading in by [mapReveal]. On the iPhone the map comes late and until then
 * nothing of the box can be seen, so there it lies on a ground in the app's colour with a waiting circle: never
 * an empty dark screen. The map clears both away as it appears.
 */
@Composable
internal fun MapStage(mapState: MapState, modifier: Modifier, content: @Composable BoxScope.() -> Unit) {
    if (!mapFadeWaitsForScreen) {
        Box(modifier.mapReveal(mapState), content = content)
        return
    }
    var waiting by remember(mapState) { mutableStateOf(true) }
    Box(modifier.background(MaterialTheme.colorScheme.surfaceContainer)) {
        if (waiting) ProgressSpinner(Modifier.align(Alignment.Center))
        Box(Modifier.fillMaxSize().mapReveal(mapState) { waiting = false }, content = content)
    }
}

/**
 * MT_SW: the map and whatever is put on the same box (buttons, credit) fade in together, evenly, once the map has been
 * drawn. Nothing is laid over them: it is their own transparency that changes. The pace follows the screen animation
 * speed. The map has to be drawn in a way that takes transparency, see [fadeableSurface].
 */
@Composable
internal fun Modifier.mapReveal(mapState: MapState, onShown: () -> Unit = {}): Modifier {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val shown = remember(mapState) { Animatable(HIDDEN_ALPHA) }
    val settled by rememberUpdatedState(rememberScreenSettled(MAP_BUILT_AT))
    NativeMapFade(mapState) { shown.value }
    LaunchedEffect(mapState) {
        val start = TimeSource.Monotonic.markNow()

        fun since() = start.elapsedNow().inWholeMilliseconds
        // Only the iPhone waits here; the time the map may take to draw is counted from when it is being built.
        if (mapFadeWaitsForScreen) {
            snapshotFlow { settled }.first { it }
            Logger.withTag("MapDrawn").i { "map stage: screen ready after ${since()} ms, building the map" }
        }
        var idle = false
        val drawn =
            withTimeoutOrNull(FIRST_FRAME_TIMEOUT_MS) {
                mapState.events.first { it is MapEvent.FrameRendered }
            }
        if (drawn != null) {
            idle =
                if (mapFadeWaitsForScreen) {
                    withTimeoutOrNull(IOS_DRAWN_TIMEOUT_MS) { mapState.awaitStill() } != null
                } else {
                    withTimeoutOrNull(TILES_GRACE_MS) { mapState.events.first { it is MapEvent.Idle } } != null
                }
        }
        Logger.withTag("MapDrawn").i {
            "map emerging after ${since()} ms: first frame ${drawn != null}, tiles ready $idle"
        }
        val fadeMs = if (mapFadeWaitsForScreen) IOS_FADE_MS else FADE_MS
        shown.animateTo(1f, tween((fadeMs * scale).roundToInt(), easing = LinearEasing))
        onShown()
        Logger.withTag("MapDrawn").i { "map stage: fully shown after ${since()} ms" }
    }
    return graphicsLayer {
        alpha = shown.value
        compositingStrategy = mapFadeStrategy
    }
}

/**
 * Returns when the map has nothing more to draw. The first "idle" can come before the pictures' source is even added,
 * so it counts only when no new frame follows it.
 */
private suspend fun MapState.awaitStill() {
    do {
        events.first { it is MapEvent.Idle }
    } while (withTimeoutOrNull(IOS_STILL_MS) { events.first { it is MapEvent.FrameRendered } } != null)
}
