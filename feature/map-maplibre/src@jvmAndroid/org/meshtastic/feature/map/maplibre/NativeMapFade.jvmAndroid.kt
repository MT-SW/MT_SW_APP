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

internal actual val mapFadeStrategy: CompositingStrategy = CompositingStrategy.Auto

internal actual val mapFadeWaitsForScreen: Boolean = false

/** The map takes the transparency of the screen like anything else here. */
@Composable internal actual fun NativeMapFade(mapState: MapState, alpha: () -> Float) = Unit
