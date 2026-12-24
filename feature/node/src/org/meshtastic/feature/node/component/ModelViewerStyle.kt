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
package org.meshtastic.feature.node.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import org.meshtastic.core.ui.component.rememberWindowFadeMillis

private const val RGB_MASK = 0xFFFFFF
private const val HEX = 16
private const val HEX_DIGITS = 6
private const val CURVE = "cubic-bezier(0.37,0,0.63,1)"

/**
 * How the `model-viewer` element (iPhone, iPad and browser) looks and arrives: a web view and a page element take no
 * Compose modifier, so the theme's background and the fade of our window are given to them.
 */
internal class ModelViewerStyle(
    val background: Color,
    val backgroundCss: String,
    /** How long the view takes to fade in, with the window around it; 0 with the animations off. */
    val fadeMillis: Int,
    /** The element before its model has loaded. */
    val hiddenCss: String,
    /** The transition into the shown state; empty with the animations off. */
    val transitionCss: String,
)

@Composable
internal fun rememberModelViewerStyle(): ModelViewerStyle {
    val background = MaterialTheme.colorScheme.background
    val millis = rememberWindowFadeMillis()
    return ModelViewerStyle(
        background = background,
        backgroundCss = "#" + (background.toArgb() and RGB_MASK).toString(HEX).padStart(HEX_DIGITS, '0'),
        fadeMillis = millis,
        hiddenCss = if (millis > 0) "opacity:0" else "",
        transitionCss = if (millis > 0) "opacity ${millis}ms $CURVE" else "",
    )
}
