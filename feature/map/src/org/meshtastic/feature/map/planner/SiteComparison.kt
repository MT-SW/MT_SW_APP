/*
 * Copyright (c) 2025-2026 Meshtastic LLC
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
package org.meshtastic.feature.map.planner

/** One node of the area seen from a suggested place, from the starting point, and in what the app really receives. */
data class NeighbourLink(
    val name: String,
    val distanceM: Double,
    /** Predicted margin from the suggested place (dB), null when the model cannot tell. */
    val atSiteDb: Float?,
    /** Predicted margin from the starting point of the search (dB). */
    val atStartDb: Float?,
    /** Signal of the last packet received from the node, when it is heard directly. */
    val heardSnrDb: Float?,
    val hopsAway: Int,
) {
    /** Names and places are user data and stay out of logs. */
    override fun toString(): String = "NeighbourLink"
}

data class SiteComparison(val number: Int, val links: List<NeighbourLink>)
