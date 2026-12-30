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
package org.meshtastic.feature.node.metrics

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import co.touchlab.kermit.Logger

/**
 * The circle of every dot on a chart. The chart library can place a dot at a position that is not a number; a plain
 * [CircleShape] then throws while drawing and takes the whole window down. Such a dot is left out instead.
 */
internal object ChartDotShape : Shape {
    private var reported = false

    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        if (size.width.isFinite() && size.height.isFinite()) {
            return CircleShape.createOutline(size, layoutDirection, density)
        }
        if (!reported) {
            reported = true
            Logger.w { "Metrics chart: a dot without a valid position was left out" }
        }
        return Outline.Rectangle(Rect.Zero)
    }
}
