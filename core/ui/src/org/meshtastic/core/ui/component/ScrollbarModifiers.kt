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

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.offset
import org.meshtastic.core.ui.util.isDesktopPlatform

/**
 * MT_SW: the room at the right edge that belongs to the scroll bar on the computer (nothing elsewhere). What floats
 * over a list keeps clear of it by this much.
 */
val scrollbarRoom: Dp
    get() = if (isDesktopPlatform) BAR_ROOM_DP.dp else 0.dp

/**
 * MT_SW: `verticalScroll` with our scroll bar on the computer. The bar is drawn by the modifier itself, so it works in
 * any window without wrapping the content in a `Box`. On phones and tablets it is a plain `verticalScroll`.
 */
@Composable
fun Modifier.verticalScrollWithBar(state: ScrollState, sideMargin: Dp = 0.dp): Modifier =
    desktopScrollbar(state, sideMargin).verticalScroll(state)

/** MT_SW: a `LazyColumn` with our scroll bar on the computer. Same parameters as `LazyColumn`. */
@Composable
fun ScrollbarLazyColumn(
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues = PaddingValues(0.dp),
    reverseLayout: Boolean = false,
    verticalArrangement: Arrangement.Vertical = if (!reverseLayout) Arrangement.Top else Arrangement.Bottom,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    userScrollEnabled: Boolean = true,
    flingBehavior: FlingBehavior = ScrollableDefaults.flingBehavior(),
    content: LazyListScope.() -> Unit,
) {
    LazyColumn(
        modifier =
        modifier.desktopScrollbar(state, reverseLayout, contentPadding.calculateRightPadding(LayoutDirection.Ltr)),
        state = state,
        contentPadding = contentPadding,
        reverseLayout = reverseLayout,
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        userScrollEnabled = userScrollEnabled,
        flingBehavior = flingBehavior,
        content = content,
    )
}

@Composable
private fun Modifier.desktopScrollbar(state: ScrollState, sideMargin: Dp): Modifier = if (isDesktopPlatform) {
    // `maxValue` is MAX_VALUE until the first layout, which is not "something to scroll".
    val color = MaterialTheme.colorScheme.onSurface
    barPlace(state, sideMargin, { state.maxValue in 1 until Int.MAX_VALUE }) { scrollStateBar(state, color) }
} else {
    this
}

/** MT_SW: our scroll bar for a lazy list or grid built by hand. Does nothing outside the computer. */
@Composable
fun Modifier.desktopScrollbar(state: LazyListState, reverseLayout: Boolean = false, sideMargin: Dp = 0.dp): Modifier =
    if (isDesktopPlatform) {
        val sizes = remember(state) { LazyItemSizeCache() }
        val color = MaterialTheme.colorScheme.onSurface
        barPlace(state, sideMargin, { state.canScrollForward || state.canScrollBackward }) {
            lazyListBar(state, color, reverseLayout, sizes)
        }
    } else {
        this
    }

/** MT_SW: our scroll bar for a lazy grid. Does nothing outside the computer. */
@Composable
fun Modifier.desktopScrollbar(state: LazyGridState): Modifier = if (isDesktopPlatform) {
    val color = MaterialTheme.colorScheme.onSurface
    barPlace(state, 0.dp, { state.canScrollForward || state.canScrollBackward }) { lazyGridBar(state, color) }
} else {
    this
}

/**
 * MT_SW: how far past the right edge of the content the bar may sit. A window with its own side margin sets this, so
 * the bar goes into that margin, close to the edge of the window and clear of the content.
 */
@Suppress("CompositionLocalAllowlist")
internal val LocalScrollbarOutset = compositionLocalOf { 0.dp }

/**
 * Puts the [bar] where it does not cover the content. Side margins that are already there (of the window,
 * [LocalScrollbarOutset], or of the content, [sideMargin]) count; only what is missing is added.
 */
@Composable
private fun Modifier.barPlace(
    key: Any,
    sideMargin: Dp,
    canScroll: () -> Boolean,
    bar: Modifier.() -> Modifier,
): Modifier {
    val windowMargin = LocalScrollbarOutset.current
    // The same everywhere: the bar stands BAR_EDGE_DP from the edge of the window and the content keeps BAR_ROOM_DP.
    val shift = windowMargin - BAR_EDGE_DP.dp
    val gutter = (BAR_ROOM_DP.dp - windowMargin - sideMargin).coerceAtLeast(0.dp)
    return reachOut(shift).bar().pullBack(shift).barGutter(key, gutter, canScroll)
}

/** Makes what follows wider by [by] to the right, without changing the size the parent sees. */
private fun Modifier.reachOut(by: Dp): Modifier = layout { measurable, constraints ->
    val extra = by.roundToPx()
    val placeable = measurable.measure(constraints.offset(horizontal = extra))
    layout(placeable.width - extra, placeable.height) { placeable.place(0, 0) }
}

/** Gives the content back the width it had before [reachOut]. */
private fun Modifier.pullBack(by: Dp): Modifier = layout { measurable, constraints ->
    val extra = by.roundToPx()
    val placeable = measurable.measure(constraints.offset(horizontal = -extra))
    layout(placeable.width + extra, placeable.height) { placeable.place(0, 0) }
}

/**
 * MT_SW: room of its own for the scroll bar, so it never covers text or switches. Once there is something to scroll,
 * the content is measured narrower and the same width is added back: a window that wraps its content gets wider, and
 * one already as wide as it may be gets narrower content. The room is kept for as long as the window lives, so content
 * whose height follows its width (a picture) cannot make the layout jump back and forth.
 */
@Composable
@Suppress("UnnecessaryLaunchedEffect")
private fun Modifier.barGutter(key: Any, width: Dp, canScroll: () -> Boolean): Modifier {
    var needed by remember(key) { mutableStateOf(false) }
    val scrollable by remember(key) { derivedStateOf(canScroll) }
    LaunchedEffect(key, scrollable) { if (scrollable) needed = true }
    return if (needed && width > 0.dp) {
        layout { measurable, constraints ->
            val gutter = width.roundToPx()
            val placeable = measurable.measure(constraints.offset(horizontal = -gutter))
            layout(constraints.constrainWidth(placeable.width + gutter), placeable.height) {
                placeable.placeRelative(0, 0)
            }
        }
    } else {
        this
    }
}

/** From the edge of the window to the strip of the bar (the visible groove is 3 dp further in: 10 dp). */
private const val BAR_EDGE_DP = 7

/** From the edge of the window to the content, which leaves 8 dp between the groove and the content. */
private const val BAR_ROOM_DP = 26
