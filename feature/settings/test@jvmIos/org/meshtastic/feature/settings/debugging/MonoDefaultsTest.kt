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
package org.meshtastic.feature.settings.debugging

import androidx.compose.ui.graphics.Color
import org.meshtastic.proto.DisplayPalette
import kotlin.test.Test
import kotlin.test.assertEquals

class MonoDefaultsTest {

    @Test
    fun `a frame's palette gives its colors`() {
        val (on, _) = monoDefaults(DisplayPalette.Builder().also { it.default_on_color = 0xF800 }.build())

        assertEquals(Color.Red, on)
    }

    @Test
    fun `without a palette the frame is white on black`() {
        assertEquals(Color.White to Color.Black, monoDefaults(null))
    }
}
