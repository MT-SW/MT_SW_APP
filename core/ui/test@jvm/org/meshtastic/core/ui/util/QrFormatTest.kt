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
package org.meshtastic.core.ui.util

import java.io.ByteArrayInputStream
import javax.imageio.ImageIO
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class QrFormatTest {
    @Test
    fun pngIsAValidImageWithTheQrModules() {
        val image = assertNotNull(ImageIO.read(ByteArrayInputStream(encodeQrPng("https://meshtastic.org/e/#test"))))
        assertEquals(image.width, image.height)
        // The quiet zone is white and the top-left finder pattern is dark.
        assertEquals(0xFFFFFF, image.getRGB(2, 2) and 0xFFFFFF)
        assertEquals(0x000000, image.getRGB(4 * 16 + 2, 4 * 16 + 2) and 0xFFFFFF)
    }

    @Test
    fun svgHasAViewBoxAndPath() {
        val svg = encodeQrSvg("MT_SW").decodeToString()
        assertTrue(svg.startsWith("<?xml") && svg.contains("viewBox=") && svg.contains("<path"))
    }
}
