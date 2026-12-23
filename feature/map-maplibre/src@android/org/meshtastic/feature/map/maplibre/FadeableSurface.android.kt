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
@file:Suppress("LongMethod", "TooManyFunctions")

package org.meshtastic.feature.map.maplibre

import org.maplibre.compose.map.AndroidRenderMode
import org.maplibre.compose.map.MapUiOptions

/**
 * A SurfaceView sits behind the window: a screen fading over it shows a black hole. A TextureView fades like anything
 * else, at a small cost in drawing speed.
 */
internal actual fun MapUiOptions.Builder.fadeableSurface() {
    renderMode = AndroidRenderMode.Texture
}
