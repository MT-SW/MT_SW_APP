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
@file:Suppress("MagicNumber")

package org.meshtastic.feature.map.planner

import kotlin.math.hypot

/** A place for the node: how far and which way from the searched centre, and the share of the area it reaches. */
data class SiteCandidate(
    val point: GeoPoint,
    val distanceM: Double,
    val bearingDeg: Double,
    val share: Double,
    /** How much more of the area it reaches than the searched centre does (negative: less). */
    val gain: Double = 0.0,
) {
    /** The position is user data and stays out of logs. */
    override fun toString(): String = "SiteCandidate"
}

/**
 * Looks for the place with the widest reach within a circle: a grid of positions, each with a coarse coverage
 * calculation over the bare terrain.
 */
object BestSite {
    private const val GRID_HALF = 3
    private const val RADIALS = 16
    private const val RINGS = 12
    private const val STEPS = 100
    private const val RESULTS = 3

    /** [template] carries the station and the radio; its centre is the middle of the searched circle. */
    fun find(
        template: CoverageInput,
        radiusM: Double,
        elevationAt: (lat: Double, lon: Double) -> Double,
        onProgress: (Float) -> Unit = {},
        results: Int = RESULTS,
    ): List<SiteCandidate> {
        val spacing = radiusM / GRID_HALF
        val offsets =
            (-GRID_HALF..GRID_HALF)
                .flatMap { x -> (-GRID_HALF..GRID_HALF).map { y -> x * spacing to y * spacing } }
                .filter { (x, y) -> hypot(x, y) <= radiusM + 1.0 }
        val all = offsets
            .mapIndexed { index, (east, north) ->
                val moved = Geodesy.destination(template.center, 90.0, east)
                val point = Geodesy.destination(moved, 0.0, north)
                val result =
                    Coverage.compute(
                        template.copy(
                            center = point,
                            groundAltM = elevationAt(point.lat, point.lon),
                            radials = RADIALS,
                            rangeSteps = RINGS,
                            stepM = template.maxRangeKm * 1000.0 / STEPS,
                        ),
                        elevationAt,
                    )
                onProgress((index + 1).toFloat() / offsets.size)
                SiteCandidate(
                    point = point,
                    distanceM = Geodesy.distanceM(template.center, point),
                    bearingDeg = Geodesy.bearingDeg(template.center, point),
                    share = reachedShare(result),
                )
            }
        val here = all.minByOrNull { it.distanceM }?.share ?: 0.0
        return all
            .map { it.copy(gain = it.share - here) }
            .sortedWith(compareByDescending<SiteCandidate> { it.share }.thenBy { it.distanceM })
            .take(results)
    }

    /** Far rings stand for more ground, so each reached sample counts by its distance. */
    private fun reachedShare(result: CoverageResult): Double {
        val all = result.ringsM.sum() * result.radials
        if (all <= 0.0) return 0.0
        val reached =
            result.marginDb.sumOf { radial ->
                radial.indices.sumOf { if (radial[it] >= 0f) result.ringsM[it] else 0.0 }
            }
        return reached / all
    }
}
