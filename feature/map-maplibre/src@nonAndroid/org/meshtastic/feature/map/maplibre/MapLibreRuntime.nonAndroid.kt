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
package org.meshtastic.feature.map.maplibre

import androidx.compose.runtime.Composable
import org.maplibre.compose.map.MapState
import org.maplibre.compose.map.RenderOptions

/** Every published desktop, iOS and web artifact carries its own engine, so there is nothing to probe for. */
internal actual fun isMapLibreRuntimeAvailable(): Boolean = true

private val renderOptions = RenderOptions { maximumFps = MAP_MAXIMUM_FPS }

@Composable internal actual fun rememberMapUsesProvenVulkan(): Boolean = false

@Composable internal actual fun rememberMapRenderOptions(primary: Boolean): RenderOptions = renderOptions

@Composable internal actual fun MapRendererTrial(mapState: MapState) = Unit

@Composable internal actual fun mapRendererGeneration(): Int = 0

internal actual val mapBuiltAfterScreen: Boolean = false
