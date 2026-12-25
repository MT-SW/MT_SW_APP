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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.FabPosition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.rememberUiOptions

/** MT_SW: true when the person asked for the buttons on the left (for the left-handed). */
@Composable fun buttonsOnLeft(): Boolean = rememberUiOptions()[UiOptions.BUTTON_SIDE] == UiOptions.BUTTON_SIDE_LEFT

/** The edge of a column the buttons stand at: the right one, or the left one for the left-handed. */
@Composable fun buttonsAlignment(): Alignment.Horizontal = if (buttonsOnLeft()) Alignment.Start else Alignment.End

/** The arrangement of a row of buttons at the chosen edge. */
@Composable
fun buttonsArrangement(space: Dp = 4.dp): Arrangement.Horizontal = Arrangement.spacedBy(space, buttonsAlignment())

/** The place of a floating button of a screen. */
@Composable fun fabPosition(): FabPosition = if (buttonsOnLeft()) FabPosition.Start else FabPosition.End

/** The bottom corner for a button floating over the content. */
@Composable fun fabCorner(): Alignment = if (buttonsOnLeft()) Alignment.BottomStart else Alignment.BottomEnd

/** Buttons at the chosen edge of the full width; the ones that do not fit go to the next line, never over the text. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ButtonRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    FlowRow(modifier = modifier.fillMaxWidth(), horizontalArrangement = buttonsArrangement()) { content() }
}

/**
 * A row of a description and its control (a switch, a button, an action icon, a close cross): the control stands after
 * the description, and before it for the left-handed. [gap] is the space between the two.
 */
@Composable
fun SidedRow(
    control: @Composable RowScope.() -> Unit,
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    gap: Dp = 0.dp,
    /** More space used only when the control stands first: a switch has no room around it, unlike an icon button. */
    leftGap: Dp = 0.dp,
    content: @Composable RowScope.() -> Unit,
) {
    val left = buttonsOnLeft()
    // With the control first, "space between" would push the description away to the far edge.
    val apart = left && leftGap == 0.dp && horizontalArrangement == Arrangement.SpaceBetween
    Row(
        modifier = modifier,
        horizontalArrangement =
        when {
            apart -> Arrangement.spacedBy(SIDED_GAP_DP.dp)
            left && horizontalArrangement == Arrangement.SpaceBetween -> Arrangement.Start
            else -> horizontalArrangement
        },
        verticalAlignment = verticalAlignment,
    ) {
        if (left) {
            control()
            if (gap + leftGap > 0.dp) Spacer(Modifier.width(gap + leftGap))
            content()
        } else {
            content()
            if (gap > 0.dp) Spacer(Modifier.width(gap))
            control()
        }
    }
}

/** The buttons at the end of a header. For the left-handed they stand in reverse order, the last one at the very edge. */
@Composable
fun SidedButtons(vararg buttons: @Composable () -> Unit) {
    val order = if (buttonsOnLeft()) buttons.reversed() else buttons.asList()
    order.forEach { it() }
}

/** The two side slots of a list row or a menu item. */
class RowSlots(val leading: (@Composable () -> Unit)?, val trailing: (@Composable () -> Unit)?)

/** A row's [control] stands at its end; for the left-handed it stands at the start, before the row's [icon]. */
@Composable
fun rowSlots(control: @Composable () -> Unit, icon: (@Composable () -> Unit)? = null): RowSlots =
    if (buttonsOnLeft()) {
        RowSlots(
            leading = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(SIDED_GAP_DP.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    control()
                    icon?.invoke()
                }
            },
            trailing = null,
        )
    } else {
        RowSlots(leading = icon, trailing = control)
    }

/**
 * Room kept free for what stands over a corner of a row (the close cross of a window): [inset] at its end, or at its
 * start for the left-handed. [other] is the padding of the opposite side.
 */
@Composable
fun Modifier.sideInset(inset: Dp, other: Dp = 0.dp): Modifier =
    if (buttonsOnLeft()) padding(start = inset, end = other) else padding(start = other, end = inset)

/** Room for the close cross over the title of a window when the cross stands at the left; nothing changes otherwise. */
@Composable
fun Modifier.crossRoom(inset: Dp = SHEET_CROSS_INSET_DP.dp): Modifier =
    if (buttonsOnLeft()) padding(start = inset) else this

/** The top corner of a window's close cross. */
@Composable fun crossCorner(): Alignment = if (buttonsOnLeft()) Alignment.TopStart else Alignment.TopEnd

private const val SIDED_GAP_DP = 12
