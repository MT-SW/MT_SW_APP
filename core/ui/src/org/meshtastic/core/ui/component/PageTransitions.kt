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

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.scene.Scene
import co.touchlab.kermit.Logger
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.navigation.rumViewName
import kotlin.math.roundToInt

/** What the last change of the back stack was: a deeper screen, a step back or another tab. */
internal enum class NavMotionKind {
    PUSH,
    POP,
    TAB,
}

/**
 * Remembers what the last change of the back stack was, so the transition can look different for going deeper, going
 * back and switching tabs. The transition lambdas of the library only get the two scenes, not the keys, so this is
 * updated from the stack itself, before the library composes.
 */
internal class NavMotionTracker {
    var kind = NavMotionKind.PUSH
        private set

    /** True when the screen left or the screen entered is the map: it only fades, so panning stays smooth. */
    var touchesMap = false
        private set

    private var root: NavKey? = null
    private var top: NavKey? = null
    private var size = 0

    fun update(stack: List<NavKey>) {
        val newRoot = stack.firstOrNull()
        val newTop = stack.lastOrNull()
        if (newRoot == root && newTop == top && stack.size == size) return
        val oldTop = top
        kind =
            when {
                root != null && newRoot != root -> NavMotionKind.TAB
                stack.size < size -> NavMotionKind.POP
                else -> NavMotionKind.PUSH
            }
        touchesMap = isMap(newTop) || isMap(oldTop)
        root = newRoot
        top = newTop
        size = stack.size
    }

    private fun isMap(key: NavKey?): Boolean = key?.rumViewName()?.startsWith(MAP_ROUTE_PREFIX) == true
}

private const val MAP_ROUTE_PREFIX = "MapRoute"
private const val ENTER_MS = 320
private const val EXIT_MS = 200
private const val TAB_ENTER_MS = 240
private const val TAB_EXIT_MS = 150
private const val FADE_ENTER_MS = 220
private const val FADE_EXIT_MS = 140
private const val SLIDE_IN_SHARE = 0.22f
private const val SLIDE_BACK_SHARE = 0.12f
private const val RISE_SHARE = 0.08f
private const val DEPTH_IN = 0.08f
private const val DEPTH_OUT = 0.04f
private const val SOFT_IN = 0.04f
private const val TAB_IN = 0.03f
private const val DISTANCE_MIN = 0.5f
private const val DISTANCE_MAX = 1.5f

private val EmphasizedDecelerate = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
private val EmphasizedAccelerate = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)

/**
 * The transition between two screens for the chosen [style] ([UiOptions.PAGE_MOTION_STYLE]) and [scaleIndex] (an index
 * into [UiOptions.PAGE_MOTION_SCALES]: 0 = none, the durations and the distances grow with it). The map only fades.
 * [originalFade] is the theme's own crossfade, used for the original look at the normal speed.
 */
internal fun pageTransition(
    kind: NavMotionKind,
    touchesMap: Boolean,
    style: Int,
    scaleIndex: Int,
    originalFade: FiniteAnimationSpec<Float>,
): ContentTransform {
    val scale = UiOptions.PAGE_MOTION_SCALES[scaleIndex.coerceIn(0, UiOptions.PAGE_MOTION_SCALES.lastIndex)]
    if (scale <= 0f) return ContentTransform(EnterTransition.None, ExitTransition.None)
    val distance = scale.coerceIn(DISTANCE_MIN, DISTANCE_MAX)
    fun ms(base: Int) = (base * scale).roundToInt().coerceAtLeast(1)

    val plainFade = style == UiOptions.PAGE_MOTION_FADE || touchesMap
    if (plainFade) {
        return if (style == UiOptions.PAGE_MOTION_FADE && scale == 1f) {
            ContentTransform(fadeIn(originalFade), fadeOut(originalFade))
        } else {
            ContentTransform(
                fadeIn(tween(ms(FADE_ENTER_MS), easing = LinearOutSlowInEasing)),
                fadeOut(tween(ms(FADE_EXIT_MS), easing = FastOutLinearInEasing)),
            )
        }
    }

    val tab = kind == NavMotionKind.TAB
    val enterMs = ms(if (tab) TAB_ENTER_MS else ENTER_MS)
    val exitMs = ms(if (tab) TAB_EXIT_MS else EXIT_MS)
    val fadeInSpec = tween<Float>(enterMs, easing = LinearOutSlowInEasing)
    val fadeOutSpec = tween<Float>(exitMs, easing = FastOutLinearInEasing)
    val moveIn = tween<androidx.compose.ui.unit.IntOffset>(enterMs, easing = EmphasizedDecelerate)
    val moveOut = tween<androidx.compose.ui.unit.IntOffset>(exitMs, easing = EmphasizedAccelerate)
    val zoomIn = tween<Float>(enterMs, easing = EmphasizedDecelerate)
    val zoomOut = tween<Float>(exitMs, easing = EmphasizedAccelerate)
    val back = kind == NavMotionKind.POP

    return when {
        // Tabs are equals, so none of them comes from a side: a short rise and fade, shaped by the style.
        tab ->
            when (style) {
                UiOptions.PAGE_MOTION_RISE ->
                    ContentTransform(
                        slideInVertically(moveIn) { (it * RISE_SHARE * distance).toInt() } + fadeIn(fadeInSpec),
                        fadeOut(fadeOutSpec),
                    )
                UiOptions.PAGE_MOTION_DEPTH ->
                    ContentTransform(
                        scaleIn(zoomIn, initialScale = 1f - DEPTH_IN * distance) + fadeIn(fadeInSpec),
                        fadeOut(fadeOutSpec),
                    )
                else ->
                    ContentTransform(
                        scaleIn(zoomIn, initialScale = 1f - TAB_IN * distance) + fadeIn(fadeInSpec),
                        fadeOut(fadeOutSpec),
                    )
            }

        style == UiOptions.PAGE_MOTION_SLIDE ->
            if (back) {
                ContentTransform(
                    slideInHorizontally(moveIn) { -(it * SLIDE_BACK_SHARE * distance).toInt() } + fadeIn(fadeInSpec),
                    slideOutHorizontally(moveOut) { (it * SLIDE_IN_SHARE * distance).toInt() } + fadeOut(fadeOutSpec),
                )
            } else {
                ContentTransform(
                    slideInHorizontally(moveIn) { (it * SLIDE_IN_SHARE * distance).toInt() } + fadeIn(fadeInSpec),
                    slideOutHorizontally(moveOut) { -(it * SLIDE_BACK_SHARE * distance).toInt() } +
                        fadeOut(fadeOutSpec),
                )
            }

        style == UiOptions.PAGE_MOTION_DEPTH ->
            if (back) {
                ContentTransform(
                    scaleIn(zoomIn, initialScale = 1f + DEPTH_OUT * distance) + fadeIn(fadeInSpec),
                    scaleOut(zoomOut, targetScale = 1f - DEPTH_IN * distance) + fadeOut(fadeOutSpec),
                )
            } else {
                ContentTransform(
                    scaleIn(zoomIn, initialScale = 1f - DEPTH_IN * distance) + fadeIn(fadeInSpec),
                    scaleOut(zoomOut, targetScale = 1f + DEPTH_OUT * distance) + fadeOut(fadeOutSpec),
                )
            }

        style == UiOptions.PAGE_MOTION_RISE ->
            if (back) {
                ContentTransform(
                    fadeIn(fadeInSpec),
                    slideOutVertically(moveOut) { (it * RISE_SHARE * distance).toInt() } + fadeOut(fadeOutSpec),
                )
            } else {
                ContentTransform(
                    slideInVertically(moveIn) { (it * RISE_SHARE * distance).toInt() } + fadeIn(fadeInSpec),
                    fadeOut(fadeOutSpec),
                )
            }

        // PAGE_MOTION_SOFT: the new screen grows a little while it fades in, the old one just fades out.
        else ->
            ContentTransform(
                scaleIn(zoomIn, initialScale = 1f - SOFT_IN * distance) + fadeIn(fadeInSpec),
                fadeOut(fadeOutSpec),
            )
    }
}

/** The transition lambda for [androidx.navigation3.ui.NavDisplay], reading what changed from [tracker]. */
internal fun pageTransitionSpec(
    tracker: NavMotionTracker,
    style: Int,
    scaleIndex: Int,
    originalFade: FiniteAnimationSpec<Float>,
): AnimatedContentTransitionScope<Scene<NavKey>>.() -> ContentTransform = {
    Logger.d {
        "Screen transition: ${tracker.kind}, map=${tracker.touchesMap}, style=$style, scale=${
            UiOptions.PAGE_MOTION_SCALES[scaleIndex.coerceIn(0, UiOptions.PAGE_MOTION_SCALES.lastIndex)]
        }"
    }
    pageTransition(tracker.kind, tracker.touchesMap, style, scaleIndex, originalFade)
}

/** The same for the predictive back gesture (Android 14+): always a step back. */
internal fun pagePredictiveTransitionSpec(
    tracker: NavMotionTracker,
    style: Int,
    scaleIndex: Int,
    originalFade: FiniteAnimationSpec<Float>,
): AnimatedContentTransitionScope<Scene<NavKey>>.(Int) -> ContentTransform = {
    pageTransition(NavMotionKind.POP, tracker.touchesMap, style, scaleIndex, originalFade)
}
