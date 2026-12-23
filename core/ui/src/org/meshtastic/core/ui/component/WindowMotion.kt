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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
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
val LocalSmoothClose = staticCompositionLocalOf { false }

/** How a window comes and goes: a question or a narrow window grows out of the middle, a large one slides up. */
enum class WindowKind {
    CENTER,
    BOTTOM,
}

private const val CLOSE_MS = 320

/** A window whose answer did not close it comes back after this long. */
private const val RETURN_AFTER_MS = 400L
private const val PREPARE_FRAMES = 2
private const val GROW_FROM = 0.85f
private const val SLIDE_SHARE = 0.25f
private const val RISE_DP = 24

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

    val modifier: Modifier =
        Modifier.graphicsLayer {
            val p = progress.value
            alpha = p.coerceIn(0f, 1f)
            val left = 1f - p
            when {
                style == UiOptions.POP_MOTION_FADE -> Unit

                kind == WindowKind.BOTTOM -> translationY = size.height * SLIDE_SHARE * left

                style == UiOptions.POP_MOTION_RISE -> translationY = RISE_DP.dp.toPx() * left

                else -> {
                    val grow = GROW_FROM + (1f - GROW_FROM) * p
                    scaleX = grow
                    scaleY = grow
                }
            }
        }
}

/** The movement of one window, by the card and window slider and style in Look. */
@Composable
fun rememberWindowMotion(kind: WindowKind, baseCloseMs: Int = CLOSE_MS): WindowMotion {
    val openMs = rememberMotionMillis(MOTION_APPEAR_MS, UiOptions.POP_MOTION_SCALE)
    val closeMs = rememberMotionMillis(baseCloseMs, UiOptions.POP_MOTION_SCALE)
    val smoothClose = LocalSmoothClose.current
    val style = rememberUiOptions()[UiOptions.POP_MOTION_STYLE]
    val scope = rememberCoroutineScope()
    val motion =
        remember(scope, openMs, closeMs, smoothClose, style) {
            WindowMotion(scope, openMs, if (smoothClose) closeMs else 0, style, kind)
        }
    LaunchedEffect(motion) { motion.open() }
    return motion
}
