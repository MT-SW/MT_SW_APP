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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.meshtastic.core.model.UiOptions
import kotlin.math.abs

private const val SCROLL_TO_TOP_INDEX = 0

/** The position of the slider the times below are written for; see [rememberScrollGlideMillis]. */
const val SCROLL_GLIDE_MS = 1400

private const val GLIDE_BASE_MS = 1200
private const val GLIDE_PER_ROW_MS = 20
private const val GLIDE_MAX_MS = 3500

/** Sets off and stops equally gently; a sharper curve rushes through the middle of the way. */
private val GlideEasing = CubicBezierEasing(0.45f, 0f, 0.55f, 1f)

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
 * Scrolls to the [targetIndex] in one smooth movement over the whole way, a little longer for a farther destination.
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
        val wayMs = (GLIDE_BASE_MS + GLIDE_PER_ROW_MS * abs(difference)).coerceAtMost(GLIDE_MAX_MS)
        val durationMs = (wayMs * (glideMs / SCROLL_GLIDE_MS.toFloat())).toInt()
        Logger.d { "Scroll: smooth slide over $difference items, $durationMs ms" }
        scroll {
            var done = 0f
            animate(0f, 1f, animationSpec = tween(durationMs, easing = GlideEasing)) { progress, _ ->
                // Row heights are only known as they appear, so the rest of the way is measured again every frame and
                // this frame takes its share of it: a better estimate changes the speed a little and never jumps.
                if (done < 1f) scrollBy(remainingPx(clampedTarget) * ((progress - done) / (1f - done)))
                done = progress
            }
        }
        animateScrollToItem(index = clampedTarget)
    }
}

/** The estimated way to the top of the row [target], in pixels (forward is positive), from the rows now on screen. */
private fun LazyListState.remainingPx(target: Int): Float {
    val visible = layoutInfo.visibleItemsInfo
    if (visible.isEmpty()) return 0f
    val average = visible.sumOf { it.size } / visible.size.toFloat()
    return (target - firstVisibleItemIndex) * average - firstVisibleItemScrollOffset
}
