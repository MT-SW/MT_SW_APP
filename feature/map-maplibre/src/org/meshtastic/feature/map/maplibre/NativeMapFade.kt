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

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.CompositingStrategy
import org.maplibre.compose.map.MapState

/** How the transparency of the box with the map is put together, see the iPhone version. */
internal expect val mapFadeStrategy: CompositingStrategy

/** True where the map can only be faded once the screen has finished coming in. */
internal expect val mapFadeWaitsForScreen: Boolean

/** Gives a map drawn by a view of the system the same transparency as the rest; [alpha] is read every frame. */
@Composable internal expect fun NativeMapFade(mapState: MapState, alpha: () -> Float)
