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
@file:Suppress("TooManyFunctions")

package org.meshtastic.core.ui.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import org.meshtastic.core.model.UiOptions
import kotlin.math.roundToInt

/*
 * The one place for the pace and the curve of the movements inside a screen (between screens: PageTransitions.kt,
 * columns: DesktopThreeColumns.kt). The times here are the ones at the default slider position (×2); they follow the
 * sliders in Look, so "no animation" is really none. Parts that slide in take a little longer than switching the tabs.
 * Parts that open and close: ExpandMotion (MotionScale.kt).
 */

/** A part that appears, disappears or changes its size (card and window slider). */
const val MOTION_APPEAR_MS = 750

/** A state that changes in place: a colour, an icon, the fill of a bar (colour changes slider). */
const val MOTION_CHANGE_MS = 300

/**
 * How much longer than the rest the things that slide take (large windows, games, screens, parts coming from the side):
 * the eye follows their whole way, so at the same time they looked hurried.
 */
const val SLIDE_SLOWER = 1.3f

/** [baseMs] at the default position of the slider of [option], more or less with the slider; 0 with it off. */
@Composable
fun rememberMotionMillis(baseMs: Int = MOTION_CHANGE_MS, option: String = UiOptions.VALUE_MOTION_SCALE): Int =
    (baseMs * rememberMotionScale(option) / UiOptions.motionScale(option, UiOptions.MOTION_SCALE_DEFAULT)).roundToInt()

/** The spec for `animate*AsState` and the like: the common curve, or no movement at all. */
@Composable
fun <T> motionSpec(
    baseMs: Int = MOTION_CHANGE_MS,
    option: String = UiOptions.VALUE_MOTION_SCALE,
): FiniteAnimationSpec<T> {
    val ms = rememberMotionMillis(baseMs, option)
    return if (ms <= 0) snap() else tween(ms, easing = Decelerate)
}

/** Something laid over the content (a banner on the map, a veil): it only fades, nothing around it moves. */
@Composable
fun FadeMotion(visible: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val ms = rememberMotionMillis(MOTION_APPEAR_MS, UiOptions.POP_MOTION_SCALE)
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = if (ms <= 0) EnterTransition.None else fadeIn(tween(ms, easing = Decelerate)),
        exit = if (ms <= 0) ExitTransition.None else fadeOut(tween(ms, easing = Decelerate)),
    ) {
        content()
    }
}

/** MT_SW: how long a bar at the foot of the window takes to slide in or out (at the default speed). */
internal const val BAR_SLIDE_MS = 1100

/** MT_SW: a bar at the foot of a screen: it slides up from below and slides back down, never appearing at once. */
@Composable
fun BottomBarMotion(visible: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val ms = rememberMotionMillis(BAR_SLIDE_MS, UiOptions.POP_MOTION_SCALE)
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        // The default curve starts gently; the decelerating one rushed out of the edge.
        enter =
        if (ms <= 0) {
            EnterTransition.None
        } else {
            slideInVertically(tween(ms)) { it } + fadeIn(tween(ms))
        },
        exit =
        if (ms <= 0) {
            ExitTransition.None
        } else {
            slideOutVertically(tween(ms)) { it } + fadeOut(tween(ms))
        },
    ) {
        content()
    }
}

/** [FadeMotion] for a part that shows a [value]: while it fades out, it still shows the last one. */
@Composable
fun <T : Any> FadeMotion(value: T?, modifier: Modifier = Modifier, content: @Composable (T) -> Unit) {
    val last = remember { LastValue<T>() }
    if (value != null) last.value = value
    FadeMotion(visible = value != null, modifier = modifier) { last.value?.let { content(it) } }
}

/**
 * MT_SW: content of a popup that fades both ways. [popup] stays in the window until the fade out has ended, so a popup
 * closes smoothly too.
 */
@Composable
fun PopupMotion(
    visible: Boolean,
    popup: @Composable (@Composable () -> Unit) -> Unit,
    content: @Composable () -> Unit,
) {
    val state = remember { MutableTransitionState(false) }
    state.targetState = visible
    // Nothing shown: nothing else is read, a list holds many closed popups.
    if (!state.currentState && !state.targetState) return
    val ms = rememberMotionMillis(MOTION_CHANGE_MS, UiOptions.POP_MOTION_SCALE)
    popup {
        AnimatedVisibility(
            visibleState = state,
            enter = if (ms <= 0) EnterTransition.None else fadeIn(tween(ms, easing = Decelerate)),
            exit = if (ms <= 0) ExitTransition.None else fadeOut(tween(ms, easing = Decelerate)),
        ) {
            content()
        }
    }
}

/** An item of a row (a mark beside a name): the row makes room for it sideways while it fades in. */
@Composable
fun SideMotion(visible: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val ms = rememberMotionMillis((MOTION_APPEAR_MS * SLIDE_SLOWER).toInt(), UiOptions.POP_MOTION_SCALE)
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter =
        if (ms <= 0) {
            EnterTransition.None
        } else {
            expandHorizontally(tween(ms, easing = Decelerate)) + fadeIn(tween(ms, easing = Decelerate))
        },
        exit =
        if (ms <= 0) {
            ExitTransition.None
        } else {
            shrinkHorizontally(tween(ms, easing = Decelerate)) + fadeOut(tween(ms, easing = Decelerate))
        },
    ) {
        content()
    }
}

/**
 * One content gives way to another (waiting -> result): the old one fades out first and only then the new one fades in,
 * while the height moves to the new size. [contentKey] says what counts as another content.
 */
@Composable
fun <T> SwitchMotion(
    targetState: T,
    modifier: Modifier = Modifier,
    contentKey: (T) -> Any? = { it },
    baseMs: Int = MOTION_APPEAR_MS,
    content: @Composable (T) -> Unit,
) {
    val ms = rememberMotionMillis(baseMs, UiOptions.POP_MOTION_SCALE)
    AnimatedContent(
        targetState = targetState,
        modifier = modifier,
        contentKey = contentKey,
        transitionSpec = {
            if (ms <= 0) {
                EnterTransition.None togetherWith
                    ExitTransition.None using
                    SizeTransform(clip = false) { _, _ ->
                        snap()
                    }
            } else {
                val half = ms / 2
                fadeIn(tween(half, delayMillis = half, easing = Decelerate)) togetherWith
                    fadeOut(tween(half, easing = Decelerate)) using
                    SizeTransform(clip = false) { _, _ -> tween(ms, easing = Decelerate) }
            }
        },
        label = "switchMotion",
    ) {
        content(it)
    }
}

/**
 * The size follows the content gradually. It clips to the bounds, so not on things with a shadow - those take
 * [smoothHeight].
 */
@Composable
fun Modifier.motionSize(): Modifier {
    val ms = rememberMotionMillis(MOTION_APPEAR_MS, UiOptions.POP_MOTION_SCALE)
    return if (ms <= 0) this else animateContentSize(tween(ms, easing = Decelerate))
}
