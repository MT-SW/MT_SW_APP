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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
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
 * On the iPhone: how long after the first frame the cover waits for the tiles (they do not always report back, so it is
 * short), a moment more for the picture to reach the screen, and the length of the cover's fading away.
 */
private const val IOS_TILES_GRACE_MS = 600L
private const val IOS_ON_SCREEN_MS = 100L
private const val IOS_FADE_MS = 250

/**
 * A map kept from the last visit: the cover (without a circle) opens as soon as the screen has come in and the map has
 * drawn a frame. The part of the entrance to wait for, and the longest wait for that frame.
 */
private const val KEPT_SCREEN_STANDS_AT = 0.42f
private const val KEPT_FRAME_TIMEOUT_MS = 400L

/** Not zero: a map that is not drawn at all would not start drawing. */
private const val HIDDEN_ALPHA = 0.01f

/**
 * On the iPhone, the part of the screen's entrance after which the map itself is built (about as long as the way onto
 * the map takes).
 */
private const val MAP_BUILT_AT = 0.3f

/**
 * On Android the map is built as soon as the screen, which only fades in (under half the time of a sliding one), stands
 * in its own background: the pause of the start then falls on a still picture, and the map comes out of that
 * background.
 */
private const val MAP_BUILT_LATE_AT = 0.42f

/** The same where Vulkan has proved itself: the map is built a little before the screen has fully come in. */
private const val MAP_BUILT_VULKAN_AT = 0.34f

/**
 * On Android the map comes out of the background from its first frame on, slowly, with the tiles arriving during the
 * fade: waiting for them and then fading quickly showed an empty screen and then the map all at once.
 */
private const val LATE_TILES_GRACE_MS = 0L
private const val LATE_FADE_MS = 280

/**
 * False for a moment on the iPhone and on Android. Building the map holds the whole app up: on the iPhone, done at
 * once, the tap on the tab seemed to do nothing, so first the screen comes in with a waiting circle and then the map is
 * built under it. On Android (OpenGL) it paused and jerked the way onto the map, so there it is built as soon as the
 * screen stands.
 */
@Composable
internal fun rememberMapMayBeBuilt(): Boolean {
    if (mapUnderCover) return rememberScreenSettled(MAP_BUILT_AT)
    val vulkan = rememberMapUsesProvenVulkan()
    return !mapBuiltAfterScreen || rememberScreenSettled(if (vulkan) MAP_BUILT_VULKAN_AT else MAP_BUILT_LATE_AT)
}

/**
 * The box of a map with everything on it. Elsewhere than on the iPhone it fades in by [mapReveal].
 *
 * On the iPhone the map is a view of the system behind a hole in the app's drawing. The hole is fully open as soon as
 * the view exists, whatever transparency is set around it: fading the box showed the empty view, a dark screen. So
 * nothing is faded there. An opaque cover with a waiting circle is drawn on top and only it fades away, once the map
 * under it is drawn.
 */
@Composable
internal fun MapStage(mapState: MapState, modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    if (!mapUnderCover) {
        // MT_SW: where the map is built late, its place already has the background while the screen comes in, or the
        // screen left behind showed through until the map appeared. It is drawn before the fading, so it does not fade.
        val ground = if (mapBuiltAfterScreen) Modifier.background(MaterialTheme.colorScheme.background) else Modifier
        Box(modifier.then(ground).mapReveal(mapState), content = content)
        return
    }
    Box(modifier) {
        Box(Modifier.fillMaxSize(), content = content)
        MapCover(mapState)
    }
}

@Composable
private fun MapCover(mapState: MapState) {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val cover = remember(mapState) { Animatable(1f) }
    var covered by remember(mapState) { mutableStateOf(true) }
    val kept = remember(mapState) { KeptMap.wasShown(mapState) }
    val settled by rememberUpdatedState(rememberScreenSettled(if (kept) KEPT_SCREEN_STANDS_AT else MAP_BUILT_AT))
    LaunchedEffect(mapState) {
        val start = TimeSource.Monotonic.markNow()

        fun since() = start.elapsedNow().inWholeMilliseconds
        snapshotFlow { settled }.first { it }
        if (kept) {
            val frame =
                withTimeoutOrNull(KEPT_FRAME_TIMEOUT_MS) {
                    mapState.events.first { it is MapEvent.FrameRendered }
                } != null
            Logger.withTag("MapDrawn").i { "map cover: kept map, frame $frame after ${since()} ms" }
        } else {
            Logger.withTag("MapDrawn").i { "map cover: screen ready after ${since()} ms, building the map" }
            val drawn =
                withTimeoutOrNull(FIRST_FRAME_TIMEOUT_MS) {
                    mapState.events.first { it is MapEvent.FrameRendered }
                } != null
            Logger.withTag("MapDrawn").i { "map cover: first frame $drawn after ${since()} ms" }
            // Watched beside the cover, so the log says when the tiles were complete even if that is after it has gone.
            val tiles = launch {
                mapState.events.first { it is MapEvent.Idle }
                Logger.withTag("MapDrawn").i { "map cover: tiles complete after ${since()} ms" }
            }
            val idle = withTimeoutOrNull(IOS_TILES_GRACE_MS) { tiles.join() } != null
            Logger.withTag("MapDrawn").i { "map cover: opening after ${since()} ms, tiles ready $idle" }
            delay(IOS_ON_SCREEN_MS)
        }
        cover.animateTo(0f, tween(((if (kept) FADE_MS else IOS_FADE_MS) * scale).roundToInt(), easing = LinearEasing))
        covered = false
        KeptMap.shown(mapState)
        Logger.withTag("MapDrawn").i { "map cover: gone after ${since()} ms" }
    }
    if (covered) {
        Box(
            modifier =
            Modifier.fillMaxSize()
                .graphicsLayer { alpha = cover.value }
                .background(
                    if (kept) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.surfaceContainer,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (!kept) ProgressSpinner()
        }
    }
}

/**
 * MT_SW: the map and whatever is put on the same box (buttons, credit) fade in together, evenly, once the map has been
 * drawn. Nothing is laid over them: it is their own transparency that changes. The pace follows the screen animation
 * speed. The map has to be drawn in a way that takes transparency, see [fadeableSurface]. Not for the iPhone, see
 * [MapStage].
 */
@Composable
internal fun Modifier.mapReveal(mapState: MapState): Modifier {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val shown = remember(mapState) { Animatable(HIDDEN_ALPHA) }
    val built by rememberUpdatedState(rememberMapMayBeBuilt())
    LaunchedEffect(mapState) {
        val start = TimeSource.Monotonic.markNow()

        fun since() = start.elapsedNow().inWholeMilliseconds
        // The wait for the first frame starts when there is a map to draw one.
        snapshotFlow { built }.first { it }
        val builtAt = since()
        var idle = false
        val drawn =
            withTimeoutOrNull(FIRST_FRAME_TIMEOUT_MS) {
                mapState.events.first { it is MapEvent.FrameRendered }
            }
        val drawnAt = since()
        if (drawn != null) {
            val grace = if (mapBuiltAfterScreen) LATE_TILES_GRACE_MS else TILES_GRACE_MS
            idle = withTimeoutOrNull(grace) { mapState.events.first { it is MapEvent.Idle } } != null
        }
        Logger.withTag("MapDrawn").d {
            "map emerging ($mapRendererUsed): built after $builtAt ms, " +
                "first frame ${drawn != null} after $drawnAt ms, tiles ready $idle after ${since()} ms"
        }
        val fadeMs = if (mapBuiltAfterScreen) LATE_FADE_MS else FADE_MS
        shown.animateTo(1f, tween((fadeMs * scale).roundToInt(), easing = LinearEasing))
    }
    return graphicsLayer { alpha = shown.value }
}
