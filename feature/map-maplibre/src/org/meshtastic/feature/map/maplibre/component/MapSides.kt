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
package org.meshtastic.feature.map.maplibre.component

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.meshtastic.core.ui.component.buttonsOnLeft

/** MT_SW: the corner of the map that [alignment] means; for the left-handed the two sides trade places. */
@Composable
internal fun mapCorner(alignment: Alignment): Alignment = if (!buttonsOnLeft()) {
    alignment
} else {
    when (alignment) {
        Alignment.TopStart -> Alignment.TopEnd
        Alignment.TopEnd -> Alignment.TopStart
        Alignment.CenterStart -> Alignment.CenterEnd
        Alignment.CenterEnd -> Alignment.CenterStart
        Alignment.BottomStart -> Alignment.BottomEnd
        Alignment.BottomEnd -> Alignment.BottomStart
        else -> alignment
    }
}

/** Padding that goes to the other side together with what [mapCorner] moves. */
@Composable
internal fun Modifier.mapPadding(start: Dp = 0.dp, end: Dp = 0.dp, top: Dp = 0.dp, bottom: Dp = 0.dp): Modifier =
    if (buttonsOnLeft()) {
        padding(start = end, end = start, top = top, bottom = bottom)
    } else {
        padding(start = start, end = end, top = top, bottom = bottom)
    }
