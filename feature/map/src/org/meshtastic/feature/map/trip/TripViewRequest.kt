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
package org.meshtastic.feature.map.trip

import kotlinx.coroutines.flow.MutableStateFlow

/** MT_SW: asks the map to open a hike's stop (a tap on a drop on the map): the hike's id and the stop's id. */
object TripViewRequest {
    val stop = MutableStateFlow<Pair<String, String>?>(null)

    /** The place of the moment picked on a hike's charts, to mark on the map; null when nothing is marked. */
    val moment = MutableStateFlow<TripPlace?>(null)
}

/** A place to mark on the map. */
data class TripPlace(val latitude: Double, val longitude: Double) {
    override fun toString(): String = "TripPlace"
}
