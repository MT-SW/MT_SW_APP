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
package org.meshtastic.feature.map.maplibre.layers

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.unit.Density
import org.meshtastic.core.ui.util.LocalEmojiFontReady
import org.meshtastic.feature.map.maplibre.geojson.MapChipGlyph
import org.meshtastic.feature.map.maplibre.geojson.MapChipKey
import org.meshtastic.feature.map.maplibre.geojson.featureValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNotSame
import kotlin.test.assertSame

/**
 * Zooming changes which chips are on the map many times a second, so an image already drawn has to be reused (#8232).
 */
/** A point inside the chip body, past the shadow and clear of the label, at density 1. */
private const val BODY_X = 7
private const val BODY_Y = 14

@OptIn(ExperimentalTestApi::class)
class ChipImagesTest {

    private val stays = chip("STAY", background = 0xFF67EA94.toInt())
    private val leaves = chip("GONE", background = 0xFF0000FF.toInt())

    private fun chip(label: String, background: Int) =
        MapChipKey(label = label, background = background, foreground = 0xFF000000.toInt())

    @Test
    fun `a chip keeps its image while others come and go`() = runComposeUiTest {
        var chips by mutableStateOf(listOf(stays, leaves))
        var images = emptyMap<String, ImageBitmap>()
        setContent { images = rememberChipImages(chips) }
        waitForIdle()
        val first = images

        chips = listOf(stays)
        waitForIdle()
        assertEquals(setOf(stays.featureValue()), images.keys)
        assertSame(first.getValue(stays.featureValue()), images.getValue(stays.featureValue()))

        chips = listOf(leaves, stays)
        waitForIdle()
        assertSame(first.getValue(leaves.featureValue()), images.getValue(leaves.featureValue()))
    }

    @Test
    fun `chips are drawn again once the emoji font has loaded`() = runComposeUiTest {
        var ready by mutableStateOf(false)
        var images = emptyMap<String, ImageBitmap>()
        setContent {
            CompositionLocalProvider(LocalEmojiFontReady provides ready) { images = rememberChipImages(listOf(stays)) }
        }
        waitForIdle()
        val boxes = images.getValue(stays.featureValue())

        ready = true
        waitForIdle()
        assertNotSame(boxes, images.getValue(stays.featureValue()))
    }

    @Test
    fun `chips are sized in dp on a dense screen`() = runComposeUiTest {
        val icon = stays.copy(glyph = MapChipGlyph.SENSOR)
        var images = emptyMap<String, ImageBitmap>()
        setContent {
            CompositionLocalProvider(LocalDensity provides Density(2f)) {
                images = rememberChipImages(listOf(stays, icon))
            }
        }
        waitForIdle()

        // MT_SW: a smaller chip (44 by 20 dp), room for its shadow (4 dp) and, below it, the tail and the gap.
        fun size(chip: MapChipKey) = images.getValue(chip.featureValue()).let { it.width to it.height }
        assertEquals(104 to 84, size(stays))
        assertEquals(56 to 84, size(icon))
    }

    @Test
    fun `each chip is drawn in its own color`() = runComposeUiTest {
        var images = emptyMap<String, ImageBitmap>()
        setContent { images = rememberChipImages(listOf(stays, leaves)) }
        waitForIdle()

        // MT_SW: the chip has a glass fill and a shadow, so no pixel is exactly the node's color; what matters
        // is that each chip carries its own.
        fun body(chip: MapChipKey): Color = images.getValue(chip.featureValue()).toPixelMap()[BODY_X, BODY_Y]
        assertNotEquals(body(stays), body(leaves))
    }
}
