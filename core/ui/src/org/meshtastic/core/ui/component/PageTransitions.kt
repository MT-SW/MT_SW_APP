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
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.scene.Scene
import co.touchlab.kermit.Logger
import kotlinx.coroutines.delay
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

    /** True when the screen being left is the map and the one entered is not. */
    var leavesMap = false
        private set

    /** True when the screen being entered is the map and the one left is not. */
    var entersMap = false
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
        entersMap = isMap(newTop) && !isMap(oldTop)
        leavesMap = isMap(oldTop) && !isMap(newTop)
        root = newRoot
        top = newTop
        size = stack.size
    }

    private fun isMap(key: NavKey?): Boolean = key?.rumViewName()?.startsWith(MAP_ROUTE_PREFIX) == true
}

private const val MAP_ROUTE_PREFIX = "MapRoute"

/**
 * The new screen is built during this moment, still invisible. Without it the time ran while it was being built, and it
 * showed up already part of the way through the animation, which looked like a jerk.
 */
private const val START_DELAY_MS = 90
private const val ENTER_MS = 380
private const val EXIT_MS = 240
private const val TAB_ENTER_MS = 300
private const val TAB_EXIT_MS = 150
private const val FADE_ENTER_MS = 220
private const val FADE_EXIT_MS = 140
private const val MAP_FADE_MS = 240

/** Not zero: a map that is not drawn at all would not start drawing until the fade begins. */
private const val MAP_START_ALPHA = 0.01f
private const val SLIDE_IN_SHARE = 0.35f
private const val SLIDE_BACK_SHARE = 0.2f
private const val RISE_SHARE = 0.14f
private const val DEPTH_IN = 0.12f
private const val DEPTH_OUT = 0.06f
private const val SOFT_IN = 0.06f
private const val TAB_IN = 0.05f
private const val DISTANCE_MIN = 0.5f
private const val DISTANCE_MAX = 1f

// The same gentle start as the cards (MotionScale.kt): a screen comes in from nothing instead of jumping in at once.
private val EmphasizedDecelerate = CubicBezierEasing(0.3f, 0f, 0.2f, 1f)
private val EmphasizedAccelerate = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)

/** The timing and the distances of one transition, from the scale the person chose. */
private class PageSpecs(val scale: Float, tab: Boolean) {
    val distance = scale.coerceIn(DISTANCE_MIN, DISTANCE_MAX)
    private val enterMs = ms(if (tab) TAB_ENTER_MS else ENTER_MS)
    private val exitMs = ms(if (tab) TAB_EXIT_MS else EXIT_MS)
    val fadeIn = tween<Float>(enterMs, START_DELAY_MS, easing = EmphasizedDecelerate)
    val fadeOut = tween<Float>(exitMs, START_DELAY_MS, easing = FastOutLinearInEasing)
    val moveIn = tween<androidx.compose.ui.unit.IntOffset>(enterMs, START_DELAY_MS, easing = EmphasizedDecelerate)
    val moveOut = tween<androidx.compose.ui.unit.IntOffset>(exitMs, START_DELAY_MS, easing = EmphasizedAccelerate)
    val zoomIn = tween<Float>(enterMs, START_DELAY_MS, easing = EmphasizedDecelerate)
    val zoomOut = tween<Float>(exitMs, START_DELAY_MS, easing = EmphasizedAccelerate)

    fun ms(base: Int) = (base * scale).roundToInt().coerceAtLeast(1)
}

/** Only fading (the map, and the crossfade style): the theme's own fade at the normal speed, else scaled. */
private fun fadeTransition(style: Int, specs: PageSpecs, originalFade: FiniteAnimationSpec<Float>): ContentTransform =
    if (style == UiOptions.PAGE_MOTION_FADE && specs.scale == 1f) {
        ContentTransform(fadeIn(originalFade), fadeOut(originalFade))
    } else {
        ContentTransform(
            fadeIn(tween(specs.ms(FADE_ENTER_MS), START_DELAY_MS, easing = EmphasizedDecelerate)),
            fadeOut(tween(specs.ms(FADE_EXIT_MS), START_DELAY_MS, easing = FastOutLinearInEasing)),
        )
    }

/**
 * Onto the map and off it: only the screen on top changes its transparency, the one underneath stays solid (with both
 * fading the dark background showed through, which looked like a jerk). Going forward the new screen lies on top and
 * dissolves in; going back the old one lies on top and dissolves away. Onto the map it starts at once, off it after the
 * moment the next screen needs to be built.
 */
private fun mapTransition(back: Boolean, d: PageSpecs, delayMillis: Int = 0): ContentTransform {
    val fade = tween<Float>(d.ms(MAP_FADE_MS), delayMillis, easing = LinearEasing)
    return if (back) {
        ContentTransform(EnterTransition.None, fadeOut(fade))
    } else {
        // The old screen "fades" from full to full: it stays for as long as the map fades in.
        ContentTransform(fadeIn(fade, initialAlpha = MAP_START_ALPHA), fadeOut(fade, targetAlpha = 1f))
    }
}

/** Tabs are equals, so none of them comes from a side: a short rise and fade, shaped by the style. */
private fun tabTransition(style: Int, d: PageSpecs): ContentTransform = when (style) {
    UiOptions.PAGE_MOTION_RISE ->
        ContentTransform(
            slideInVertically(d.moveIn) { (it * RISE_SHARE * d.distance).toInt() } + fadeIn(d.fadeIn),
            fadeOut(d.fadeOut),
        )

    UiOptions.PAGE_MOTION_DEPTH ->
        ContentTransform(
            scaleIn(d.zoomIn, initialScale = 1f - DEPTH_IN * d.distance) + fadeIn(d.fadeIn),
            fadeOut(d.fadeOut),
        )

    else ->
        ContentTransform(
            scaleIn(d.zoomIn, initialScale = 1f - TAB_IN * d.distance) + fadeIn(d.fadeIn),
            fadeOut(d.fadeOut),
        )
}

/** How the content of a top tab comes in; [rise] and [shrink] are shares of its own size. */
internal class TabEnterMotion(
    val millis: Int,
    val delayMillis: Int,
    val easing: Easing,
    val rise: Float,
    val shrink: Float,
)

/** The numbers of [tabTransition] (and of the fade style) for content that is not a screen; null with no animations. */
internal fun tabEnterMotion(style: Int, scaleIndex: Int): TabEnterMotion? {
    val scale = UiOptions.motionScale(UiOptions.PAGE_MOTION_SCALE, scaleIndex)
    if (scale <= 0f) return null
    val d = PageSpecs(scale, tab = true)
    val base = if (style == UiOptions.PAGE_MOTION_FADE) FADE_ENTER_MS else TAB_ENTER_MS
    val rise = if (style == UiOptions.PAGE_MOTION_RISE) RISE_SHARE * d.distance else 0f
    val shrink =
        when (style) {
            UiOptions.PAGE_MOTION_FADE,
            UiOptions.PAGE_MOTION_RISE,
            -> 0f

            UiOptions.PAGE_MOTION_DEPTH -> DEPTH_IN * d.distance

            else -> TAB_IN * d.distance
        }
    return TabEnterMotion(d.ms(base), START_DELAY_MS, EmphasizedDecelerate, rise, shrink)
}

private fun slideTransition(back: Boolean, d: PageSpecs): ContentTransform = if (back) {
    ContentTransform(
        slideInHorizontally(d.moveIn) { -(it * SLIDE_BACK_SHARE * d.distance).toInt() } + fadeIn(d.fadeIn),
        slideOutHorizontally(d.moveOut) { (it * SLIDE_IN_SHARE * d.distance).toInt() } + fadeOut(d.fadeOut),
    )
} else {
    ContentTransform(
        slideInHorizontally(d.moveIn) { (it * SLIDE_IN_SHARE * d.distance).toInt() } + fadeIn(d.fadeIn),
        slideOutHorizontally(d.moveOut) { -(it * SLIDE_BACK_SHARE * d.distance).toInt() } + fadeOut(d.fadeOut),
    )
}

private fun depthTransition(back: Boolean, d: PageSpecs): ContentTransform = if (back) {
    ContentTransform(
        scaleIn(d.zoomIn, initialScale = 1f + DEPTH_OUT * d.distance) + fadeIn(d.fadeIn),
        scaleOut(d.zoomOut, targetScale = 1f - DEPTH_IN * d.distance) + fadeOut(d.fadeOut),
    )
} else {
    ContentTransform(
        scaleIn(d.zoomIn, initialScale = 1f - DEPTH_IN * d.distance) + fadeIn(d.fadeIn),
        scaleOut(d.zoomOut, targetScale = 1f + DEPTH_OUT * d.distance) + fadeOut(d.fadeOut),
    )
}

private fun riseTransition(back: Boolean, d: PageSpecs): ContentTransform = if (back) {
    ContentTransform(
        fadeIn(d.fadeIn),
        slideOutVertically(d.moveOut) { (it * RISE_SHARE * d.distance).toInt() } + fadeOut(d.fadeOut),
    )
} else {
    ContentTransform(
        slideInVertically(d.moveIn) { (it * RISE_SHARE * d.distance).toInt() } + fadeIn(d.fadeIn),
        fadeOut(d.fadeOut),
    )
}

/** PAGE_MOTION_SOFT: the new screen grows a little while it fades in, the old one just fades out. */
private fun softTransition(d: PageSpecs): ContentTransform = ContentTransform(
    scaleIn(d.zoomIn, initialScale = 1f - SOFT_IN * d.distance) + fadeIn(d.fadeIn),
    fadeOut(d.fadeOut),
)

/**
 * The transition between two screens for the chosen [style] ([UiOptions.PAGE_MOTION_STYLE]) and [scaleIndex] (an index
 * into [UiOptions.PAGE_MOTION_SCALES]: 0 = none, the durations and the distances grow with it). The map only fades.
 * [originalFade] is the theme's own crossfade, used for the original look at the normal speed.
 */
@Suppress("LongParameterList")
internal fun pageTransition(
    kind: NavMotionKind,
    touchesMap: Boolean,
    style: Int,
    scaleIndex: Int,
    originalFade: FiniteAnimationSpec<Float>,
    entersMap: Boolean = false,
    leavesMap: Boolean = false,
): ContentTransform {
    val scale = UiOptions.motionScale(UiOptions.PAGE_MOTION_SCALE, scaleIndex)
    val tab = kind == NavMotionKind.TAB
    val back = kind == NavMotionKind.POP
    val specs = PageSpecs(scale, tab)
    return when {
        scale <= 0f -> ContentTransform(EnterTransition.None, ExitTransition.None)
        entersMap -> mapTransition(back, specs)
        leavesMap -> mapTransition(back, specs, START_DELAY_MS)
        style == UiOptions.PAGE_MOTION_FADE || touchesMap -> fadeTransition(style, specs, originalFade)
        tab -> tabTransition(style, specs)
        style == UiOptions.PAGE_MOTION_SLIDE -> slideTransition(back, specs)
        style == UiOptions.PAGE_MOTION_DEPTH -> depthTransition(back, specs)
        style == UiOptions.PAGE_MOTION_RISE -> riseTransition(back, specs)
        else -> softTransition(specs)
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
        "Screen transition: ${tracker.kind}, map=${tracker.touchesMap}, style=$style, scale=${UiOptions.motionScale(
            UiOptions.PAGE_MOTION_SCALE,
            scaleIndex,
        )}"
    }
    pageTransition(tracker.kind, tracker.touchesMap, style, scaleIndex, originalFade, tracker.entersMap, tracker.leavesMap)
}

/** The same for the predictive back gesture (Android 14+): always a step back. */
internal fun pagePredictiveTransitionSpec(
    tracker: NavMotionTracker,
    style: Int,
    scaleIndex: Int,
    originalFade: FiniteAnimationSpec<Float>,
): AnimatedContentTransitionScope<Scene<NavKey>>.(Int) -> ContentTransform = {
    pageTransition(
        NavMotionKind.POP,
        tracker.touchesMap,
        style,
        scaleIndex,
        originalFade,
        // Back undoes the last change: it leaves the map when that change was the way onto it.
        leavesMap = tracker.entersMap,
    )
}

/**
 * False while the screen is still sliding in, true once the transition has run its course (at once when the screen
 * animations are off). A heavy screen draws its cards and charts only after this, so the first frames of the slide have
 * all the power to themselves instead of competing with the content being built.
 */
@Composable
fun rememberScreenSettled(fraction: Float = 1f): Boolean {
    val scale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    var settled by remember { mutableStateOf(scale <= 0f) }
    LaunchedEffect(scale) {
        if (!settled) {
            val waitMs = (ENTER_MS * scale * fraction).roundToInt().toLong()
            delay(waitMs)
            settled = true
            Logger.d { "Screen settled after $waitMs ms, the heavy parts are drawn now" }
        }
    }
    return settled
}
