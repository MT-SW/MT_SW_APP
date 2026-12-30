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
package org.meshtastic.web.platform

import androidx.compose.runtime.Composable
import coil3.ImageLoader
import coil3.asImage
import coil3.compose.setSingletonImageLoaderFactory
import coil3.decode.DecodeResult
import coil3.decode.Decoder
import coil3.fetch.SourceFetchResult
import coil3.request.Options
import coil3.svg.SvgDecoder
import okio.use
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Image
import org.meshtastic.core.ui.image.CssInliningDecoderFactory

/**
 * A phone stores a portrait photo lying on its side with a note to turn it. Coil 3.7 in the browser reads the size
 * without the note and stretches the picture, so JPEG files are read here by Skia, which follows it.
 */
private class TurnedJpegDecoder(private val result: SourceFetchResult) : Decoder {
    override suspend fun decode(): DecodeResult {
        val bytes = result.source.source().use { it.readByteArray() }
        val image = Image.makeFromEncoded(bytes)
        val bitmap =
            try {
                Bitmap.makeFromImage(image).apply { setImmutable() }
            } finally {
                image.close()
            }
        return DecodeResult(image = bitmap.asImage(), isSampled = false)
    }

    object Factory : Decoder.Factory {
        override fun create(result: SourceFetchResult, options: Options, imageLoader: ImageLoader): Decoder? {
            // Every JPEG file starts with these two bytes.
            val start = result.source.source().peek()
            val jpeg = start.request(2) && start.readShort() == JPEG_MARK
            return if (jpeg) TurnedJpegDecoder(result) else null
        }
    }
}

private const val JPEG_MARK: Short = -40 // FF D8

/**
 * The picture loader of the web app: Coil's own, with our reading of photos first, and the same SVG reading as on
 * Desktop and iPhone, without which pictures styled with CSS classes come out black.
 */
@Composable
fun SetUpWebImages() {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components {
                add(TurnedJpegDecoder.Factory)
                add(CssInliningDecoderFactory(SvgDecoder.Factory(renderToBitmap = true)))
            }
            .build()
    }
}
