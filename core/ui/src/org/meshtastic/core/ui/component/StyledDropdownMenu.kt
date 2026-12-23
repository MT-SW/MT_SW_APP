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
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuGroupShapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import org.meshtastic.core.model.UiOptions
import kotlin.math.max
import kotlin.math.roundToInt

private const val MENU_CORNER_DP = 20
private const val MENU_PADDING_DP = 8
private const val SCREEN_MARGIN_DP = 8
private const val MENU_MIN_HEIGHT_DP = 200
private const val OPEN_MILLIS = 380
private const val CLOSE_MILLIS = 260

/** A menu that does not take the width of its anchor (a context menu) starts from this part of its own width. */
private const val FREE_START_WIDTH = 0.7f

/** The list is fully opaque after the first third of the unrolling. */
private const val FADE_SPEED = 3f

/** Where the list is against its button, known only after the pop-up window has been placed. */
private data class MenuPlacement(
    val anchorWidth: Int,
    val anchorTop: Int,
    val anchorBottom: Int,
    val windowSize: IntSize,
    val above: Boolean,
    val fromRight: Boolean,
)

/** Below the button, above it when there is no room below, and never outside the screen. */
private class MenuPositionProvider(
    private val offset: DpOffset,
    private val density: Density,
    private val onPlaced: (MenuPlacement) -> Unit,
) : PopupPositionProvider {
    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val margin = with(density) { SCREEN_MARGIN_DP.dp.roundToPx() }
        val shiftX = with(density) { offset.x.roundToPx() }
        val shiftY = with(density) { offset.y.roundToPx() }
        val width = popupContentSize.width
        val height = popupContentSize.height

        val atLeft = anchorBounds.left + shiftX
        val atRight = anchorBounds.right - width - shiftX
        val leftFits = atLeft + width <= windowSize.width - margin
        val rightFits = atRight >= margin
        // A right-to-left screen starts from the right edge of the button.
        val fromRight =
            if (layoutDirection == LayoutDirection.Ltr) !leftFits && rightFits else rightFits || !leftFits
        val x = (if (fromRight) atRight else atLeft).coerceIn(0, max(0, windowSize.width - width))

        val below = anchorBounds.bottom + shiftY
        val over = anchorBounds.top - height - shiftY
        val above = below + height > windowSize.height - margin && over >= margin
        val y = (if (above) over else below).coerceIn(0, max(0, windowSize.height - height))

        onPlaced(
            MenuPlacement(
                anchorWidth = anchorBounds.width,
                anchorTop = anchorBounds.top,
                anchorBottom = anchorBounds.bottom,
                windowSize = windowSize,
                above = above,
                fromRight = fromRight,
            ),
        )
        return IntOffset(x, y)
    }
}

/** The part of the list that is already unrolled: it grows from the edge that touches the button. */
private class RevealShape(
    private val width: Int,
    private val height: Int,
    private val above: Boolean,
    private val fromRight: Boolean,
    private val corner: Float,
) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val left = if (fromRight) size.width - width else 0f
        val top = if (above) size.height - height else 0f
        return Outline.Rounded(RoundRect(left, top, left + width, top + height, CornerRadius(corner, corner)))
    }
}

/**
 * MT_SW: the one pop-up list of the app, used by every button that opens a list. It replaces the Material
 * `DropdownMenu` (the parameters the app uses) and `ExposedDropdownMenu`, in the look of our app.
 *
 * The list is as wide as its button and unrolls from under it. When the texts need more room, it also widens from the
 * width of the button to its own width. A long list scrolls, and it never leaves the screen.
 *
 * [matchAnchorWidth] is false for context menus (long press on a card or a message), whose anchor is not a button.
 * [framed] is false when the content draws its own surface.
 */
@Composable
fun DropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    offset: DpOffset = DpOffset(0.dp, 0.dp),
    matchAnchorWidth: Boolean = true,
    framed: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    val state = remember { MutableTransitionState(false) }
    state.targetState = expanded
    if (!state.currentState && !state.targetState) return

    // The menu opens in its own window, which would lose the in-app scale; its content gets it back.
    val appDensity = LocalDensity.current
    val placement = remember { mutableStateOf<MenuPlacement?>(null) }
    val position = remember(offset, appDensity) { MenuPositionProvider(offset, appDensity) { placement.value = it } }
    Popup(
        popupPositionProvider = position,
        onDismissRequest = onDismissRequest,
        properties = PopupProperties(focusable = true),
    ) {
        ProvideAppDensity(appDensity) {
            // A menu opened from a dialog must not inherit the dialog's place for the scroll bar.
            CompositionLocalProvider(LocalScrollbarOutset provides 0.dp) {
                val transition = rememberTransition(state, label = "menu")
                val progress by
                    transition.animateFloat(
                        transitionSpec = {
                            tween(if (targetState) OPEN_MILLIS else CLOSE_MILLIS, easing = FastOutSlowInEasing)
                        },
                        label = "unroll",
                    ) { open ->
                        if (open) 1f else 0f
                    }
                UnrollingSurface(modifier, placement.value, { progress }, matchAnchorWidth, framed, content)
            }
        }
    }
}

@Composable
private fun UnrollingSurface(
    modifier: Modifier,
    placement: MenuPlacement?,
    progress: () -> Float,
    matchAnchorWidth: Boolean,
    framed: Boolean,
    content: @Composable ColumnScope.() -> Unit,
) {
    val corner = if (framed) MENU_CORNER_DP.dp else 0.dp
    val shape = RoundedCornerShape(corner)
    Layout(
        modifier = modifier,
        content = {
            // The fill goes first so the look's own gradient and sheen are drawn over it, not hidden under it.
            Box(
                modifier =
                if (framed) {
                    Modifier.background(MaterialTheme.colorScheme.surface, shape)
                        .elementLook(UiOptions.GROUP_DIALOGS, shape)
                        .popupRim(shape)
                } else {
                    Modifier
                },
            )
            val scroll = rememberScrollState()
            Column(
                modifier =
                Modifier.width(IntrinsicSize.Max)
                    .verticalScrollWithBar(scroll)
                    .padding(vertical = if (framed) MENU_PADDING_DP.dp else 0.dp),
                content = content,
            )
        },
    ) { measurables, constraints ->
        val margin = SCREEN_MARGIN_DP.dp.roundToPx()
        var maxWidth = constraints.maxWidth
        var maxHeight = constraints.maxHeight
        if (placement != null) {
            maxWidth = minOf(maxWidth, placement.windowSize.width - 2 * margin).coerceAtLeast(0)
            val room =
                max(placement.windowSize.height - placement.anchorBottom, placement.anchorTop) - margin
            maxHeight =
                minOf(
                    maxHeight,
                    max(room, MENU_MIN_HEIGHT_DP.dp.roundToPx()),
                    placement.windowSize.height - 2 * margin,
                )
                    .coerceAtLeast(0)
        }
        val anchorWidth = placement?.anchorWidth ?: 0
        val minWidth = if (matchAnchorWidth) anchorWidth.coerceAtMost(maxWidth) else 0
        val list = measurables[1].measure(Constraints(minWidth, maxWidth, 0, maxHeight))

        val fraction = progress().coerceIn(0f, 1f)
        val startWidth =
            if (matchAnchorWidth) {
                anchorWidth.coerceIn(0, list.width)
            } else {
                (list.width * FREE_START_WIDTH).roundToInt()
            }
        val width = startWidth + ((list.width - startWidth) * fraction).roundToInt()
        val height = (list.height * fraction).roundToInt()
        val above = placement?.above == true
        val fromRight = placement?.fromRight == true
        val surface = measurables[0].measure(Constraints.fixed(width, height))

        layout(list.width, list.height) {
            surface.place(if (fromRight) list.width - width else 0, if (above) list.height - height else 0)
            list.placeWithLayer(0, 0) {
                alpha = (fraction * FADE_SPEED).coerceAtMost(1f)
                this.shape = RevealShape(width, height, above, fromRight, corner.toPx())
                clip = true
            }
        }
    }
}

/**
 * MT_SW: replaces the Material menu block `DropdownMenuGroup`, which draws its own rounded box. Here the block adds
 * nothing of its own: the items sit directly on the menu surface, with a small space between the blocks.
 */
@Composable
@Suppress("UNUSED_PARAMETER")
fun DropdownMenuGroup(
    shapes: MenuGroupShapes,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = modifier.padding(vertical = 2.dp)) { content() }
}
