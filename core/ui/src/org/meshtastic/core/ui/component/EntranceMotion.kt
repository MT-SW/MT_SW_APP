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

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.meshtastic.core.model.UiOptions
import kotlin.math.roundToInt

/**
 * A new row of a list: it grows open and fades in, so the rows below move apart to make room for it. Rows that were
 * already there are shown at once. The time follows the list animation scale; none with the animations off.
 */
@Composable
fun NewNodeEntrance(isNew: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val scale = rememberMotionScale(UiOptions.LIST_MOTION_SCALE)
    val animate = isNew && scale > 0f
    val ms = (ITEM_MS * scale).roundToInt().coerceAtLeast(1)
    // A row that is not new (or with the animations off) starts already shown, so it only appears at once.
    val state = remember { MutableTransitionState(!animate).apply { targetState = true } }
    AnimatedVisibility(
        visibleState = state,
        modifier = modifier,
        enter =
        if (animate) {
            expandVertically(tween(ms, easing = Decelerate)) + fadeIn(tween(ms, easing = Decelerate))
        } else {
            EnterTransition.None
        },
        exit = ExitTransition.None,
    ) {
        content()
    }
}

/**
 * A bar at the bottom of a screen (the message field) that slides up from the bottom edge when the screen opens, and
 * makes room for itself smoothly, so the content above it does not jump. The time follows the cards and windows scale.
 */
@Composable
fun BottomBarEntrance(content: @Composable () -> Unit) {
    val scale = rememberMotionScale(UiOptions.POP_MOTION_SCALE)
    val animate = scale > 0f
    val ms = (BOTTOM_BAR_MS * scale).roundToInt().coerceAtLeast(1)
    val state = remember { MutableTransitionState(!animate).apply { targetState = true } }
    AnimatedVisibility(
        visibleState = state,
        enter =
        if (animate) {
            expandVertically(tween(ms, easing = Decelerate), expandFrom = Alignment.Bottom) +
                slideInVertically(tween(ms, easing = Decelerate)) { it / 2 } +
                fadeIn(tween(ms, easing = Decelerate))
        } else {
            EnterTransition.None
        },
        exit = ExitTransition.None,
    ) {
        content()
    }
}

private const val BOTTOM_BAR_MS = 260
