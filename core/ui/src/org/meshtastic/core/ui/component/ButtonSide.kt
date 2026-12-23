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
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FabPosition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.rememberUiOptions

/** MT_SW: true when the person asked for the buttons on the left (for the left-handed). */
@Composable
fun buttonsOnLeft(): Boolean = rememberUiOptions()[UiOptions.BUTTON_SIDE] == UiOptions.BUTTON_SIDE_LEFT

/** The edge of a column the buttons stand at: the right one, or the left one for the left-handed. */
@Composable
fun buttonsAlignment(): Alignment.Horizontal = if (buttonsOnLeft()) Alignment.Start else Alignment.End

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
