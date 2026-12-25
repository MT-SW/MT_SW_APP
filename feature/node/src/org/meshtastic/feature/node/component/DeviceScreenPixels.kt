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

import org.meshtastic.core.model.ScreenColors
import org.meshtastic.proto.DisplayFrame
import org.meshtastic.sdk.DisplayImage

private const val PIXELS_PER_PAGE = 8
private const val PIXEL_ON = 0xFFE8F4FF.toInt()
private const val PIXEL_OFF = 0xFF05070A.toInt()
private const val RGBA_BYTES = 4
private const val BLUE_OFFSET = 2
private const val ALPHA_OFFSET = 3
private const val RED_SHIFT = 16
private const val GREEN_SHIFT = 8
private const val ALPHA_SHIFT = 24

/**
 * The frame as opaque `0xAARRGGBB` pixels, top row first; the one reading of a frame every platform draws from.
 * MONO_VLSB only: byte `(y / 8) * width + x`, bit `y % 8`; [colors] replace the default ink of a frame that references
 * no palette. Null for any other frame.
 */
internal fun DisplayImage.screenArgb(colors: ScreenColors? = null): IntArray? {
    if (
        format == DisplayFrame.Format.RGB565 || pixels.size < (height + PIXELS_PER_PAGE - 1) / PIXELS_PER_PAGE * width
    ) {
        return null
    }
    val panel = colors?.takeIf { paletteSignature == 0 }
    val on = panel?.on ?: PIXEL_ON
    val off = panel?.off ?: PIXEL_OFF
    return IntArray(width * height) { i ->
        val x = i % width
        val y = i / width
        val set = pixels[(y / PIXELS_PER_PAGE) * width + x].toInt() and (1 shl (y % PIXELS_PER_PAGE)) != 0
        if (set) on else off
    }
}

/** [screenArgb] as R, G, B, A bytes, the order textures and canvases take. */
internal fun DisplayImage.screenRgba(colors: ScreenColors? = null): ByteArray? {
    val argb = screenArgb(colors) ?: return null
    val rgba = ByteArray(argb.size * RGBA_BYTES)
    argb.forEachIndexed { i, pixel ->
        val at = i * RGBA_BYTES
        rgba[at] = (pixel ushr RED_SHIFT).toByte()
        rgba[at + 1] = (pixel ushr GREEN_SHIFT).toByte()
        rgba[at + BLUE_OFFSET] = pixel.toByte()
        rgba[at + ALPHA_OFFSET] = (pixel ushr ALPHA_SHIFT).toByte()
    }
    return rgba
}
