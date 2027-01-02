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
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.rememberUiOptions
import kotlin.math.roundToInt

private const val POP_MS = 320
private const val POP_FROM_SCALE = 0.4f
private const val POP_RISE_DP = 14
private const val POP_PREPARE_FRAMES = 2
private const val REVEAL_MS = 700
private const val ROUTE_FADE_MS = 450
private const val CHART_STEPS = 8
private const val NUMBER_MS = 900
private const val VALUE_MS = 250
private const val VALUE_DIM = 0.35f
private const val COLOR_MS = 600
const val MESSAGE_ARRIVE_MS = 380
private const val ARRIVE_RISE_DP = 40
private const val ARRIVE_MAX_SCALE = 2f
private const val ARRIVE_GROW_FROM = 0.7f
private const val ARRIVE_SIDE_FACTOR = 3f
private const val ARRIVE_PREPARE_FRAMES = 2
internal const val ITEM_MS = 280
private const val ITEM_FADE_MS = 200

// The one curve: it leaves from a standstill, gathers pace slowly and settles the same way. Anything steeper at the
// beginning looked as if the thing jumped onto the screen and only then moved.
internal val Decelerate = CubicBezierEasing(0.37f, 0f, 0.63f, 1f)

/**
 * The scale of one kind of animation: the person's choice in Look, a slider for each kind ([option] is its key, such as
 * [UiOptions.POP_MOTION_SCALE]). 0 = no animation at all; every slider starts at ×2.
 */
@Composable
fun rememberMotionScale(option: String = UiOptions.PAGE_MOTION_SCALE): Float {
    val index = rememberUiOptions()[option]
    return UiOptions.motionScale(option, index)
}

/**
 * The element grows a little and fades in when it appears (a card, a window), again whenever [key] changes. With the
 * animations off it just appears.
 */
@Composable
fun Modifier.popIn(key: Any? = Unit): Modifier {
    val scale = rememberMotionScale(UiOptions.POP_MOTION_SCALE)
    if (scale <= 0f) return this
    val style = rememberUiOptions()[UiOptions.POP_MOTION_STYLE]
    val progress = remember(key) { Animatable(0f) }
    LaunchedEffect(key, scale) {
        // The first frame of something new is the slow one: let it be drawn at the start before time begins to run,
        // or the animation shows up already part of the way through.
        repeat(POP_PREPARE_FRAMES) { withFrameNanos {} }
        progress.animateTo(1f, tween((POP_MS * scale).roundToInt().coerceAtLeast(1), easing = Decelerate))
    }
    return graphicsLayer {
        val p = progress.value
        alpha = p.coerceIn(0f, 1f)
        if (style == UiOptions.POP_MOTION_GROW) {
            val s = POP_FROM_SCALE + (1f - POP_FROM_SCALE) * p
            scaleX = s
            scaleY = s
        }
        if (style != UiOptions.POP_MOTION_FADE) translationY = (1f - p) * POP_RISE_DP.dp.toPx()
    }
}

/** A value from 0 to 1 that rises once when the element appears (and again when [key] changes); 1 with no animation. */
@Composable
fun rememberReveal(option: String, key: Any? = Unit, baseMs: Int = ROUTE_FADE_MS): Float {
    val scale = rememberMotionScale(option)
    if (scale <= 0f) return 1f
    val progress = remember(key) { Animatable(0f) }
    LaunchedEffect(key, scale) {
        progress.animateTo(1f, tween((baseMs * scale).roundToInt().coerceAtLeast(1), easing = Decelerate))
    }
    return progress.value
}

/**
 * Draws [block] only as far as a chart has been drawn in. [style] is one of the CHART_MOTION_* values and [progress]
 * goes from 0 to 1. The fade style is not a clip, so it is left to the caller (it draws everything).
 */
fun DrawScope.clipChartReveal(style: Int, progress: Float, block: DrawScope.() -> Unit) {
    val w = size.width
    val h = size.height
    when (style) {
        UiOptions.CHART_MOTION_RIGHT ->
            clipRect(left = w * (1f - progress), top = 0f, right = w, bottom = h) { block() }

        UiOptions.CHART_MOTION_CENTER -> {
            val half = w * progress / 2f
            clipRect(left = w / 2f - half, top = 0f, right = w / 2f + half, bottom = h) { block() }
        }

        UiOptions.CHART_MOTION_STEPS -> {
            val step = ((progress * CHART_STEPS).toInt() + 1).coerceAtMost(CHART_STEPS) / CHART_STEPS.toFloat()
            clipRect(left = 0f, top = 0f, right = w * step, bottom = h) { block() }
        }

        UiOptions.CHART_MOTION_BOTTOM ->
            clipRect(left = 0f, top = h * (1f - progress), right = w, bottom = h) { block() }

        UiOptions.CHART_MOTION_FADE -> block()

        else -> clipRect(left = 0f, top = 0f, right = w * progress, bottom = h) { block() }
    }
}

/** How far a chart has been drawn in (0 to 1) by the person's chart animation scale; 1 straight away when it is off. */
@Composable
fun rememberChartReveal(key: Any? = Unit, baseMs: Int = REVEAL_MS): Float =
    rememberReveal(UiOptions.CHART_MOTION_SCALE, key, baseMs)

/**
 * A chart draws itself as it appears, the way the person chose (from the left, newest first, from the middle, in steps,
 * from the bottom or fading in).
 */
@Composable
fun Modifier.revealFromStart(key: Any? = Unit): Modifier {
    val progress = rememberChartReveal(key)
    if (progress >= 1f) return this
    val style = rememberUiOptions()[UiOptions.CHART_MOTION_STYLE]
    return if (style == UiOptions.CHART_MOTION_FADE) {
        graphicsLayer { alpha = progress }
    } else {
        drawWithContent { clipChartReveal(style, progress) { this@drawWithContent.drawContent() } }
    }
}

/**
 * MT_SW: a reading that has just changed comes back from a short dimming. The first value is drawn at once (so is a row
 * scrolled into view), only the layer is redrawn, and a value changing faster than the fade simply stays a bit dim
 * instead of flickering.
 */
@Composable
fun Modifier.valueChange(value: Any?): Modifier {
    val ms = rememberMotionMillis(VALUE_MS, UiOptions.POP_MOTION_SCALE)
    val seen = remember { arrayOf(value) }
    val shown = remember(value) { Animatable(if (seen[0] == value) 1f else VALUE_DIM).also { seen[0] = value } }
    if (ms <= 0) return this
    LaunchedEffect(shown) { shown.animateTo(1f, tween(ms)) }
    return graphicsLayer {
        alpha = shown.value
        compositingStrategy = CompositingStrategy.ModulateAlpha
    }
}

/** A colour that changes smoothly to [target] (signal quality and the like); at once when the animations are off. */
@Composable
fun rememberAnimatedColor(target: Color): Color =
    animateColorAsState(target, motionSpec(COLOR_MS), label = "valueColor").value

/** A number that counts smoothly to [target] (battery level and the like); at once when the animations are off. */
@Composable
fun rememberAnimatedFloat(target: Float): Float =
    animateFloatAsState(target, motionSpec(NUMBER_MS), label = "valueNumber").value

/**
 * An expandable part (a section, a card's details) that opens and closes smoothly, by the card and window animation
 * scale; at once when that is off. The children are stacked in a column.
 */
@Composable
fun ExpandMotion(
    visible: Boolean,
    modifier: Modifier = Modifier,
    spacing: Dp = 0.dp,
    alignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable () -> Unit,
) {
    val ms = rememberMotionMillis(MOTION_APPEAR_MS, UiOptions.POP_MOTION_SCALE)
    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter =
        if (ms <= 0) {
            EnterTransition.None
        } else {
            expandVertically(tween(ms, easing = Decelerate)) + fadeIn(tween(ms, easing = Decelerate))
        },
        exit =
        if (ms <= 0) {
            ExitTransition.None
        } else {
            shrinkVertically(tween(ms, easing = Decelerate)) + fadeOut(tween(ms, easing = Decelerate))
        },
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(spacing), horizontalAlignment = alignment) { content() }
    }
}

/** [ExpandMotion] for a part that shows a [value]: while it closes, it still shows the last one. */
@Composable
fun <T : Any> ExpandMotion(
    value: T?,
    modifier: Modifier = Modifier,
    spacing: Dp = 0.dp,
    alignment: Alignment.Horizontal = Alignment.Start,
    content: @Composable (T) -> Unit,
) {
    val last = remember { LastValue<T>() }
    if (value != null) last.value = value
    ExpandMotion(visible = value != null, modifier = modifier, spacing = spacing, alignment = alignment) {
        last.value?.let { content(it) }
    }
}

internal class LastValue<T> {
    var value: T? = null
}

/**
 * A message that has just arrived appears by the chat message style and scale ([UiOptions.MESSAGE_MOTION_STYLE],
 * [UiOptions.MESSAGE_MOTION_SCALE]); an older message, or one the list already showed, stays as it is. [isNew] is
 * decided by the caller, [fromLocal] says which side the message belongs to (the own ones are on the right).
 */
@Composable
fun Modifier.arriveIn(
    isNew: Boolean,
    fromLocal: Boolean,
    key: Any? = Unit,
    onRunning: (Boolean) -> Unit = {},
): Modifier {
    val scale = rememberMotionScale(UiOptions.MESSAGE_MOTION_SCALE)
    if (!isNew || scale <= 0f) return this
    val style = rememberUiOptions()[UiOptions.MESSAGE_MOTION_STYLE]
    val progress = remember(key) { Animatable(0f) }
    val running by rememberUpdatedState(onRunning)
    LaunchedEffect(key, scale) {
        running(true)
        try {
            // Building the bubble and the list takes the first frames; a clock started with them would skip that part
            // of the movement and the message would jump in.
            repeat(ARRIVE_PREPARE_FRAMES) { withFrameNanos {} }
            progress.animateTo(
                1f,
                tween((MESSAGE_ARRIVE_MS * scale).roundToInt().coerceAtLeast(1), easing = FastOutSlowInEasing),
            )
        } finally {
            running(false)
        }
    }
    val density = LocalDensity.current
    val distancePx = with(density) { (ARRIVE_RISE_DP * scale.coerceAtMost(ARRIVE_MAX_SCALE)).dp.toPx() }
    val side = if (fromLocal) 1f else -1f
    // The row grows from nothing, so the older ones are pushed up by the same steps: one movement, no jumps.
    return layout { measurable, constraints ->
        val placeable = measurable.measure(constraints)
        val height = (placeable.height * progress.value).roundToInt()
        layout(placeable.width, height) { placeable.place(0, 0) }
    }
        .graphicsLayer {
            val left = 1f - progress.value
            alpha = progress.value
            when (style) {
                UiOptions.MESSAGE_MOTION_RISE -> translationY = distancePx * left

                UiOptions.MESSAGE_MOTION_SIDE -> translationX = distancePx * ARRIVE_SIDE_FACTOR * left * side

                UiOptions.MESSAGE_MOTION_GROW -> {
                    val grow = ARRIVE_GROW_FROM + (1f - ARRIVE_GROW_FROM) * progress.value
                    scaleX = grow
                    scaleY = grow
                }
            }
        }
}

/**
 * A list row that slides to its new place when the list changes, and fades in and out; none with the animations off.
 * With [slides] off the row only fades and is always drawn where it belongs, for rows which must not move on their own.
 */
@Composable
fun LazyItemScope.motionItem(slides: Boolean = true): Modifier {
    val scale = rememberMotionScale(UiOptions.LIST_MOTION_SCALE)
    if (scale <= 0f) return Modifier.animateItem(fadeInSpec = null, placementSpec = null, fadeOutSpec = null)
    val style = rememberUiOptions()[UiOptions.LIST_MOTION_STYLE]
    val fadeMs = (ITEM_FADE_MS * scale).roundToInt().coerceAtLeast(1)
    val slideMs = (ITEM_MS * scale).roundToInt().coerceAtLeast(1)
    return Modifier.animateItem(
        fadeInSpec = if (slides && style == UiOptions.LIST_MOTION_SLIDE) null else tween(fadeMs),
        placementSpec =
        if (!slides || style == UiOptions.LIST_MOTION_FADE) null else tween(slideMs, easing = Decelerate),
        fadeOutSpec = if (slides && style == UiOptions.LIST_MOTION_SLIDE) null else tween(fadeMs),
    )
}

private const val SETTLE_HEIGHT_MS = 150

/**
 * Changes of height happen gradually, without cutting anything off: the Material `animateContentSize` clips to its
 * bounds, which took the shadows of messages and of the message box with it.
 */
@Composable
fun Modifier.smoothHeight(anchorBottom: Boolean = true, withArrival: Boolean = false): Modifier {
    val scale = rememberMotionScale(UiOptions.MESSAGE_MOTION_SCALE)
    if (scale <= 0f) return this
    val scope = rememberCoroutineScope()
    val holder = remember { HeightHolder() }
    return layout { measurable, constraints ->
        val placeable = measurable.measure(constraints)
        // The look-ahead pass asks where things end up; only the real pass may move the height, or the two pull it
        // apart and it can stay smaller than what is drawn.
        if (isLookingAhead) {
            return@layout layout(placeable.width, placeable.height) { placeable.place(0, 0) }
        }
        val height =
            holder.animation ?: Animatable(placeable.height, Int.VectorConverter).also { holder.animation = it }
        if (height.targetValue != placeable.height) {
            val base = if (withArrival) MESSAGE_ARRIVE_MS else SETTLE_HEIGHT_MS
            val millis = (base * scale).roundToInt().coerceAtLeast(1)
            scope.launch {
                if (withArrival) {
                    // The same start and curve as the arriving message, so both are one movement.
                    repeat(ARRIVE_PREPARE_FRAMES) { withFrameNanos {} }
                    height.animateTo(placeable.height, tween(millis, easing = FastOutSlowInEasing))
                } else {
                    height.animateTo(placeable.height, tween(millis))
                }
            }
        }
        // Held by the bottom edge: these things sit on what is below them (the list counts from the bottom), so a
        // top-aligned one would hop up first and slide back.
        layout(placeable.width, height.value) {
            placeable.place(0, if (anchorBottom) height.value - placeable.height else 0)
        }
    }
}

private class HeightHolder {
    var animation: Animatable<Int, AnimationVector1D>? = null
}

/**
 * Change between pages lying side by side (the saved radios): the new one comes from the side it lies on and the height
 * changes on the way, so what is below does not jump when the pages differ in size.
 */
@Composable
fun sidePagesTransition(fade: Boolean = true): AnimatedContentTransitionScope<Int>.() -> ContentTransform {
    val scale = rememberMotionScale()
    return {
        if (scale <= 0f) {
            (EnterTransition.None togetherWith ExitTransition.None) using SizeTransform(clip = false) { _, _ -> snap() }
        } else {
            val ms = (SIDE_PAGE_MS * scale).roundToInt().coerceAtLeast(1)
            val side = if (targetState > initialState) 1 else -1
            var enter =
                slideInHorizontally(tween(ms, easing = Decelerate)) { side * it / SIDE_PAGE_PART } +
                    scaleIn(tween(ms, easing = Decelerate), initialScale = SIDE_PAGE_SHRINK)
            var exit =
                slideOutHorizontally(tween(ms, easing = Decelerate)) { -side * it / SIDE_PAGE_PART } +
                    scaleOut(tween(ms, easing = Decelerate), targetScale = SIDE_PAGE_SHRINK)
            if (fade) {
                enter += fadeIn(tween(ms))
                exit += fadeOut(tween(ms / 2))
            }
            (enter togetherWith exit) using SizeTransform(clip = false) { _, _ -> tween(ms, easing = Decelerate) }
        }
    }
}

/**
 * MT_SW: a fade that never cuts off what is drawn outside the element. An ordinary see-through layer is as big as the
 * element, so while it faded, our shadows and the white glow of the dark theme were left only in the rounded corners.
 */
@Composable
fun AnimatedVisibilityScope.SoftFade(
    inMs: Int,
    modifier: Modifier = Modifier,
    outMs: Int = inMs,
    content: @Composable () -> Unit,
) {
    val shown by
        transition.animateFloat(
            transitionSpec = { tween(if (targetState == EnterExitState.Visible) inMs else outMs) },
            label = "softFade",
        ) {
            if (it == EnterExitState.Visible) 1f else 0f
        }
    Box(
        modifier =
        modifier.graphicsLayer {
            alpha = shown
            compositingStrategy = CompositingStrategy.ModulateAlpha
        },
        propagateMinConstraints = true,
    ) {
        content()
    }
}

/**
 * MT_SW: shows [state] and, when it changes, fades to the new one while the room for it grows or shrinks, at the pace
 * of turning between cards. A change that leaves [contentKey] the same (a counter going up) is drawn at once, and so is
 * everything with the animations off.
 */
@Composable
fun <S> SwapMotion(
    state: S,
    modifier: Modifier = Modifier,
    contentAlignment: Alignment = Alignment.TopStart,
    contentKey: (S) -> Any? = { it },
    content: @Composable (S) -> Unit,
) {
    val scale = rememberMotionScale()
    val ms = (SIDE_PAGE_MS * scale).roundToInt().coerceAtLeast(0)
    AnimatedContent(
        targetState = state,
        modifier = modifier,
        transitionSpec = {
            (EnterTransition.None togetherWith ExitTransition.KeepUntilTransitionsFinished) using
                SizeTransform(clip = false) { _, _ -> if (ms == 0) snap() else tween(ms, easing = Decelerate) }
        },
        contentAlignment = contentAlignment,
        contentKey = contentKey,
        label = "swap",
    ) {
        SoftFade(inMs = ms, outMs = ms / 2) { content(it) }
    }
}

/** MT_SW: [ExpandMotion] for the cards: nothing outside the element is cut off while it opens or closes. */
@Composable
fun AppearMotion(visible: Boolean, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    val state = remember { MutableTransitionState(visible) }.apply { targetState = visible }
    AppearMotion(state = state, modifier = modifier, content = content)
}

/** [AppearMotion] driven by a state, so that a part can also open the first time it is drawn. */
@Composable
fun AppearMotion(
    state: MutableTransitionState<Boolean>,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val ms = rememberMotionMillis(MOTION_APPEAR_MS, UiOptions.POP_MOTION_SCALE).coerceAtLeast(0)
    AnimatedVisibility(
        visibleState = state,
        modifier = modifier,
        enter = if (ms == 0) EnterTransition.None else expandVertically(tween(ms, easing = Decelerate), clip = false),
        exit = if (ms == 0) ExitTransition.None else shrinkVertically(tween(ms, easing = Decelerate), clip = false),
    ) {
        SoftFade(ms) { content() }
    }
}

/** [AppearMotion] for a part that shows a [value]: while it closes, it still shows the last one. */
@Composable
fun <T : Any> AppearMotion(value: T?, modifier: Modifier = Modifier, content: @Composable (T) -> Unit) {
    val last = remember { LastValue<T>() }
    if (value != null) last.value = value
    AppearMotion(visible = value != null, modifier = modifier) { last.value?.let { content(it) } }
}

/** How long turning to the next card takes, by the animation scale; 0 with the animations off. */
@Composable fun rememberSidePageMillis(): Int = (SIDE_PAGE_MS * rememberMotionScale()).roundToInt().coerceAtLeast(0)

private const val SIDE_PAGE_MS = ITEM_MS * 2
private const val SIDE_PAGE_PART = 4
private const val SIDE_PAGE_SHRINK = 0.94f
