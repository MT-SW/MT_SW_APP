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

import org.maplibre.compose.camera.CameraPosition
import org.maplibre.compose.map.MapState

/** The view each map opened with, for the Map tab to go back to when there is no node to frame. */
internal object ReturnView {
    private val home = mutableMapOf<MapState, CameraPosition>()

    fun setHome(state: MapState) {
        if (state !in home) home[state] = state.cameraPosition
    }

    fun home(state: MapState): CameraPosition? = home[state]

    fun forget(state: MapState) {
        home.remove(state)
    }
}
