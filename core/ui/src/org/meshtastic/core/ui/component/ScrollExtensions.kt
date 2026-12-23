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

/** The most rows the eye follows on the way; from farther the list first steps closer. */
private const val GLIDE_ROWS = 8

/** How long the glide over [GLIDE_ROWS] takes at the default position of the slider. */
const val SCROLL_GLIDE_MS = 1400

/** The part of the time a glide takes however short it is; the rest grows with the way. */
private const val GLIDE_SHORTEST = 0.5f

/** [SCROLL_GLIDE_MS] as the slider of the list movements has it; 0 with the animations off. */
@Composable fun rememberScrollGlideMillis(): Int = rememberMotionMillis(SCROLL_GLIDE_MS, UiOptions.LIST_MOTION_SCALE)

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
 * Scrolls to the [targetIndex] at a calm pace, the same however long the list is.
 *
 * A far destination is first approached at once, up to [GLIDE_ROWS] rows from it, and only the rest is a movement: over
 * hundreds of rows any movement of a bearable length is a blur.
 *
 * @param coroutineScope Scope used to perform the scroll operations.
 * @param targetIndex Absolute index that should end up at the top of the viewport.
 * @param glideMs How long the longest glide takes, see [rememberScrollGlideMillis]; 0 goes there at once.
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
        if (abs(difference) > GLIDE_ROWS) {
            scrollToItem((clampedTarget - if (difference > 0) GLIDE_ROWS else -GLIDE_ROWS).coerceAtLeast(0))
        }
        val way = (abs(clampedTarget - firstVisibleItemIndex) / GLIDE_ROWS.toFloat()).coerceAtMost(1f)
        val durationMs = (glideMs * (GLIDE_SHORTEST + (1f - GLIDE_SHORTEST) * way)).toInt()
        Logger.d { "Scroll: glide over $difference items, $durationMs ms" }
        // Every frame the rest of the way is measured again from the real list (row heights are only known as they
        // appear), so the glide neither stops short nor changes speed.
        val start = remainingPx(clampedTarget)
        if (start != 0f) {
            scroll {
                animate(0f, 1f, animationSpec = tween(durationMs, easing = Decelerate)) { progress, _ ->
                    scrollBy(remainingPx(clampedTarget) - start * (1f - progress))
                }
            }
        }
        scrollToItem(clampedTarget)
    }
}

/** The estimated way to the top of the row [target], in pixels (forward is positive), from the rows now on screen. */
private fun LazyListState.remainingPx(target: Int): Float {
    val visible = layoutInfo.visibleItemsInfo
    if (visible.isEmpty()) return 0f
    val average = visible.sumOf { it.size } / visible.size.toFloat()
    return (target - firstVisibleItemIndex) * average - firstVisibleItemScrollOffset
}
