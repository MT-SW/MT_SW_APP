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

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.rememberUiOptions

/**
 * Whether a window goes away with a movement before what it was closed with is done. Set by the app shell; without it
 * (previews, component tests) the answer of a window is passed on at once.
 */
@Suppress("CompositionLocalAllowlist")
val LocalSmoothClose = staticCompositionLocalOf { false }

/** How a window comes and goes: a question or a narrow window grows out of the middle, a large one slides up. */
enum class WindowKind {
    CENTER,
    BOTTOM,
}

private const val OPEN_MS = 850
private const val CLOSE_MS = 420

/** A window whose answer did not close it comes back after this long. */
private const val RETURN_AFTER_MS = 400L
private const val PREPARE_FRAMES = 2
private const val GROW_FROM = 0.2f

/** The window is fully opaque after this part of the way (1 / the number), the rest is growth alone. */
private const val FADE_SPEED = 1.6f
private const val RISE_DP = 14

class WindowMotion
internal constructor(
    private val scope: CoroutineScope,
    private val openMs: Int,
    private val closeMs: Int,
    private val style: Int,
    private val kind: WindowKind,
) {
    val progress = Animatable(if (openMs > 0) 0f else 1f)
    private var closing = false

    /**
     * The height of the screen in pixels, for a window smaller than the screen and lying in its middle: it slides in
     * from beyond the bottom edge. Left at 0 for a window that fills the screen, whose own height is the whole way.
     */
    var screenHeight = 0

    suspend fun open() {
        // The first frames of a new window are the slow ones; time starts to run after them.
        repeat(PREPARE_FRAMES) { withFrameNanos {} }
        progress.animateTo(1f, tween(openMs, easing = Decelerate))
    }

    /** Takes the window away and then does [action] (which normally removes it). */
    fun close(action: () -> Unit) {
        if (closeMs <= 0) {
            action()
            return
        }
        if (closing) return
        closing = true
        scope.launch {
            progress.animateTo(0f, tween(closeMs, easing = Decelerate))
            action()
            delay(RETURN_AFTER_MS)
            progress.animateTo(1f, tween(closeMs, easing = Decelerate))
            closing = false
        }
    }

    val modifier: Modifier = Modifier.graphicsLayer {
        val p = progress.value.coerceIn(0f, 1f)
        val left = 1f - p
        when {
            style == UiOptions.POP_MOTION_FADE -> alpha = p

            // Solid all the way: it starts just below the edge of the screen and simply slides out.
            kind == WindowKind.BOTTOM -> {
                // Half of the free space under the window and the window itself. Without the fallback a full-screen
                // window (the games) went only half the way: it vanished, or showed up, in the middle of the screen.
                val screen = if (screenHeight > 0) screenHeight.toFloat() else size.height
                translationY = (screen + size.height) / 2f * left
            }

            // It unfolds out of the middle from almost nothing, and folds back into it.
            else -> {
                alpha = (p * FADE_SPEED).coerceAtMost(1f)
                if (style == UiOptions.POP_MOTION_RISE) {
                    translationY = RISE_DP.dp.toPx() * left
                } else {
                    val grow = GROW_FROM + (1f - GROW_FROM) * p
                    scaleX = grow
                    scaleY = grow
                }
            }
        }
    }
}

/** The movement of one window, by the card and window slider and style in Look. */
@Composable
fun rememberWindowMotion(kind: WindowKind, baseCloseMs: Int = CLOSE_MS): WindowMotion {
    // A window that slides from the bottom takes longer than one growing out of the middle.
    val slower = if (kind == WindowKind.BOTTOM) SLIDE_SLOWER else 1f
    val openMs = rememberMotionMillis((OPEN_MS * slower).toInt(), UiOptions.POP_MOTION_SCALE)
    val closeMs = rememberMotionMillis((baseCloseMs * slower).toInt(), UiOptions.POP_MOTION_SCALE)
    val smoothClose = LocalSmoothClose.current
    val style = rememberUiOptions()[UiOptions.POP_MOTION_STYLE]
    val scope = rememberCoroutineScope()
    val motion =
        remember(scope, openMs, closeMs, smoothClose, style) {
            WindowMotion(scope, openMs, if (smoothClose) closeMs else 0, style, kind)
        }
    return motion
}

/**
 * How long a full-screen window that only fades takes to come: the time of our windows, by their slider in Look; 0 with
 * the animations off. For a native view, which takes no Compose modifier; Compose content uses [rememberWindowFade].
 */
@Composable fun rememberWindowFadeMillis(): Int = rememberMotionMillis(OPEN_MS, UiOptions.POP_MOTION_SCALE)

/**
 * The fade of a full-screen window as one, its background with everything on it, both ways. [close] takes the window
 * away and only then does what removes it. A native view inside reads [closing] and [closeMillis] and fades itself.
 */
@Stable
class WindowFade internal constructor(private val scope: CoroutineScope, val openMillis: Int, val closeMillis: Int) {
    private val alpha = Animatable(if (openMillis > 0) 0f else 1f)

    var closing by mutableStateOf(false)
        private set

    val modifier: Modifier = Modifier.graphicsLayer { this.alpha = this@WindowFade.alpha.value }

    internal suspend fun open() {
        repeat(PREPARE_FRAMES) { withFrameNanos {} }
        alpha.animateTo(1f, tween(openMillis, easing = Decelerate))
    }

    fun close(action: () -> Unit) {
        if (closeMillis <= 0) {
            action()
            return
        }
        if (closing) return
        closing = true
        scope.launch {
            alpha.animateTo(0f, tween(closeMillis, easing = Decelerate))
            action()
        }
    }
}

/** The fade of the full-screen window this content is in; null outside one. */
@Suppress("CompositionLocalAllowlist")
val LocalWindowFade = staticCompositionLocalOf<WindowFade?> { null }

/** The fade of one full-screen window, by the card and window slider in Look; it starts coming at once. */
@Composable
fun rememberWindowFade(): WindowFade {
    val openMs = rememberWindowFadeMillis()
    val smoothMs = rememberMotionMillis(CLOSE_MS, UiOptions.POP_MOTION_SCALE)
    // As our other windows: without the app shell (previews, component tests) the window closes at once.
    val closeMs = if (LocalSmoothClose.current) smoothMs else 0
    val scope = rememberCoroutineScope()
    val fade = remember(scope) { WindowFade(scope, openMs, closeMs) }
    LaunchedEffect(fade) { fade.open() }
    return fade
}
