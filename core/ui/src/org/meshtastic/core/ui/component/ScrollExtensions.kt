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

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollScope
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.meshtastic.core.model.UiOptions
import kotlin.math.abs
import kotlin.time.TimeMark
import kotlin.time.TimeSource

private const val SCROLL_TO_TOP_INDEX = 0

/** The position of the slider the times below are written for; see [rememberScrollGlideMillis]. */
const val SCROLL_GLIDE_MS = 1400

/**
 * One length for every glide, up or down, near or far (at the default position of the slider). A time that grew with
 * the way made the two directions and the lists of the app move differently.
 */
private const val GLIDE_MS = 4000

/** Sets off gently and brakes for longer than it gathers speed, so the stop at the top is plain to see. */
private val GlideEasing = CubicBezierEasing(0.35f, 0f, 0.15f, 1f)

/** [SCROLL_GLIDE_MS] as the slider of the scrolling in Look has it; 0 with it off. */
@Composable fun rememberScrollGlideMillis(): Int = rememberMotionMillis(SCROLL_GLIDE_MS, UiOptions.SCROLL_MOTION_SCALE)

/**
 * Executes the smart scroll-to-top policy.
 *
 * Policy:
 * - If the list already stands at its very top, do nothing.
 * - Otherwise, glide calmly back to the first item.
 */
fun LazyListState.smartScrollToTop(coroutineScope: CoroutineScope, glideMs: Int = SCROLL_GLIDE_MS) {
    smartScrollToIndex(coroutineScope = coroutineScope, targetIndex = SCROLL_TO_TOP_INDEX, glideMs = glideMs)
}

/**
 * Scrolls to the [targetIndex] in one smooth movement over the whole way, always taking the same time.
 *
 * There is no jump closer to the goal first: on a phone it looks like the list skipping.
 *
 * @param coroutineScope Scope used to perform the scroll operations.
 * @param targetIndex Absolute index that should end up at the top of the viewport.
 * @param glideMs The speed from [rememberScrollGlideMillis], [SCROLL_GLIDE_MS] being the default; 0 goes there at once.
 */
fun LazyListState.smartScrollToIndex(
    coroutineScope: CoroutineScope,
    targetIndex: Int,
    glideMs: Int = SCROLL_GLIDE_MS,
) {
    if (targetIndex < 0 || (firstVisibleItemIndex == targetIndex && firstVisibleItemScrollOffset == 0)) {
        return
    }
    coroutineScope.launch {
        val totalItems = layoutInfo.totalItemsCount
        if (totalItems == 0) {
            return@launch
        }
        val clampedTarget = targetIndex.coerceIn(0, totalItems - 1)
        if (glideMs <= 0) {
            scrollToItem(clampedTarget)
            return@launch
        }
        val difference = clampedTarget - firstVisibleItemIndex
        val durationMs = (GLIDE_MS * (glideMs / SCROLL_GLIDE_MS.toFloat())).toInt()
        Logger.d { "Scroll: smooth slide over $difference items, $durationMs ms" }
        val rows = RowSizes()
        scroll {
            var done = 0f
            animate(0f, 1f, animationSpec = tween(durationMs, easing = GlideEasing)) { progress, _ ->
                // Row heights are only known as they appear, so the rest of the way is measured again every frame and
                // this frame takes its share of it: a better estimate changes the speed a little and never jumps.
                if (done < 1f) scrollBy(remainingPx(clampedTarget, rows) * ((progress - done) / (1f - done)))
                done = progress
            }
        }
        animateScrollToItem(index = clampedTarget)
    }
}

/** How fast a [steerToIndex] under way is moving, so that a new target takes it over instead of stopping it. */
class ScrollMomentum {
    internal var velocity = 0f
    internal var movedAt: TimeMark? = null

    internal fun carried(): Float =
        if (movedAt?.let { it.elapsedNow().inWholeMilliseconds <= CARRY_MS } == true) velocity else 0f
}

/**
 * Like [smartScrollToIndex], but for a target that changes on the way (the next search result): the speed is kept in
 * [momentum] and bends towards the new target, so nothing stops or jerks. Cancel it and call again to change the
 * target.
 */
suspend fun LazyListState.steerToIndex(targetIndex: Int, momentum: ScrollMomentum, glideMs: Int, density: Float) {
    if (targetIndex < 0 || targetIndex >= layoutInfo.totalItemsCount) return
    if (glideMs <= 0) {
        scrollToItem(targetIndex)
        return
    }
    val pace = SCROLL_GLIDE_MS / glideMs.toFloat()
    val pull = STEER_PULL * pace
    val fastest = STEER_MAX_DP_PER_SECOND * density * pace
    val rows = RowSizes()
    scroll {
        var velocity = momentum.carried()
        var last = withFrameNanos { it }
        var moving = true
        while (moving) {
            val now = withFrameNanos { it }
            val seconds = ((now - last) / NANOS_PER_SECOND).coerceAtMost(LONGEST_FRAME_SECONDS)
            last = now
            val shown = layoutInfo.visibleItemsInfo.firstOrNull { it.index == targetIndex }
            val way = shown?.offset?.toFloat() ?: remainingPx(targetIndex, rows)
            moving = abs(way) >= ARRIVED_PX || abs(velocity) >= ARRIVED_SPEED
            if (moving) {
                // A critically damped spring: it gathers speed gently, brakes into the target and does not swing past.
                velocity += (pull * pull * way - 2 * pull * velocity) * seconds
                velocity = velocity.coerceIn(-fastest, fastest)
                val step = velocity * seconds
                val moved = scrollBy(step)
                momentum.velocity = velocity
                momentum.movedAt = TimeSource.Monotonic.markNow()
                // The end of the list: the target cannot come any higher.
                moving = abs(step) < 1f || moved != 0f
            }
        }
        momentum.velocity = 0f
    }
}

private const val STEER_PULL = 4.5f
private const val STEER_MAX_DP_PER_SECOND = 6000f
private const val CARRY_MS = 100
private const val ARRIVED_PX = 1f
private const val ARRIVED_SPEED = 20f
private const val NANOS_PER_SECOND = 1_000_000_000f
private const val LONGEST_FRAME_SECONDS = 0.033f

/**
 * The estimated way to the top of the row [target], in pixels (forward is positive), from the rows now on screen.
 *
 * A header that stays pinned (the node list has a tall one) is counted by its own height: taken into the average it
 * overstated the way, so the list hit the top early and the braking there was lost.
 *
 * The height of a row is the average of all the rows met on this way ([rows]). Taken only from the rows on screen it
 * changed every time a taller or shorter card came in, and the speed with it: the list jerked, most on a phone.
 */
private fun LazyListState.remainingPx(target: Int, rows: RowSizes): Float {
    val visible = layoutInfo.visibleItemsInfo
    visible.forEach { if (it.index != target) rows.add(it.index, it.size) }
    val average = rows.average() ?: return -firstVisibleItemScrollOffset.toFloat()
    val spacing = layoutInfo.mainAxisItemSpacing
    val row = average + spacing
    val away = target - firstVisibleItemIndex
    val pinned = visible.firstOrNull { it.index == target }
    val way = if (away < 0 && pinned != null) -(pinned.size + spacing + (-away - 1) * row) else away * row
    return way - firstVisibleItemScrollOffset
}

/** The heights of the rows met so far, each counted once. */
private class RowSizes {
    private val sizes = mutableMapOf<Int, Int>()
    private var total = 0L

    fun add(index: Int, size: Int) {
        total += size - (sizes.put(index, size) ?: 0)
    }

    fun average(): Float? = if (sizes.isEmpty()) null else total.toFloat() / sizes.size
}

/** The fastest a flick moves a list down at the default position of the slider, about the speed of the glide up. */
private const val FLING_MAX_DP_PER_SECOND = 2500

/**
 * The fling of the platform, but a flick towards the end of the list never starts faster than the glide back to the top
 * goes. The slider of the scrolling in Look scales both; with it off nothing is limited. A finger that is still on the
 * screen moves the list as far as it goes itself.
 */
@Composable
fun rememberCalmFlingBehavior(): FlingBehavior {
    val platform = ScrollableDefaults.flingBehavior()
    val glideMs = rememberScrollGlideMillis()
    val density = LocalDensity.current
    return remember(platform, glideMs, density) {
        if (glideMs <= 0) {
            platform
        } else {
            val limit = with(density) { FLING_MAX_DP_PER_SECOND.dp.toPx() } * SCROLL_GLIDE_MS / glideMs
            object : FlingBehavior {
                override suspend fun ScrollScope.performFling(initialVelocity: Float): Float =
                    with(platform) { performFling(initialVelocity.coerceAtMost(limit)) }
            }
        }
    }
}
