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

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.animateScrollBy
import androidx.compose.foundation.lazy.LazyListState
import co.touchlab.kermit.Logger
import kotlin.math.abs
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

private const val SCROLL_TO_TOP_INDEX = 0
private const val FAST_SCROLL_THRESHOLD = 10
private const val FAR_SCROLL_BASE_MS = 700
private const val FAR_SCROLL_PER_ITEM_MS = 12
private const val FAR_SCROLL_MAX_MS = 2200

/**
 * Executes the smart scroll-to-top policy.
 *
 * Policy:
 * - If the first visible item is already at index 0, do nothing.
 * - Otherwise, smoothly animate the list back to the first item.
 */
fun LazyListState.smartScrollToTop(coroutineScope: CoroutineScope) {
    smartScrollToIndex(coroutineScope = coroutineScope, targetIndex = SCROLL_TO_TOP_INDEX)
}

/**
 * Scrolls to the [targetIndex] while applying the same fast-scroll optimisation used by [smartScrollToTop].
 *
 * If the destination is far away, the list slides there in one smooth movement of a fixed time and then animates the
 * final segment, so there is no sudden jump.
 *
 * @param coroutineScope Scope used to perform the scroll operations.
 * @param targetIndex Absolute index that should end up at the top of the viewport.
 */
fun LazyListState.smartScrollToIndex(coroutineScope: CoroutineScope, targetIndex: Int) {
    if (targetIndex < 0 || firstVisibleItemIndex == targetIndex) {
        return
    }
    coroutineScope.launch {
        val totalItems = layoutInfo.totalItemsCount
        if (totalItems == 0) {
            return@launch
        }
        val clampedTarget = targetIndex.coerceIn(0, totalItems - 1)
        val difference = clampedTarget - firstVisibleItemIndex
        if (abs(difference) > FAST_SCROLL_THRESHOLD) {
            // A far goal: one smooth slide, longer for a farther goal, across the estimated distance (no sudden jump), then the
            // short final segment lands exactly on the target.
            val visible = layoutInfo.visibleItemsInfo
            val average = if (visible.isEmpty()) 0 else visible.sumOf { it.size } / visible.size
            if (average > 0) {
                val distancePx = (difference.toLong() * average).toFloat()
                Logger.d { "Scroll: smooth slide over $difference items" }
                // The farther the goal, the longer the slide, so a long list does not fly by too fast.
                val durationMs =
                    (FAR_SCROLL_BASE_MS + FAR_SCROLL_PER_ITEM_MS * abs(difference)).coerceAtMost(FAR_SCROLL_MAX_MS)
                animateScrollBy(distancePx, tween(durationMs, easing = FastOutSlowInEasing))
            }
        }
        animateScrollToItem(index = clampedTarget)
    }
}
