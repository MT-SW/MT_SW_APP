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

/**
 * MT_SW: what the map was given to draw since the last summary in the log. Counts and times only, no names or places.
 * Written and read on the main thread, where the map's composition runs.
 */
internal object MapLoad {
    private var builds = 0
    private var features = 0
    private var millis = 0L

    fun sourceBuilt(count: Int, tookMillis: Long) {
        builds++
        features += count
        millis += tookMillis
    }

    /** The counts as a piece of a log line; reading them starts a new count. */
    fun take(): String = "przebudowy źródeł $builds (obiektów $features, $millis ms)"
        .also {
            builds = 0
            features = 0
            millis = 0
        }
}

/** The graphics chip and driver, or what is known of them. Slow, so it is asked for once and off the main thread. */
internal expect fun mapGraphicsInfo(): String

/** How busy the app's process is: processor time used so far (by thread) and memory. Read off the main thread. */
internal expect fun mapProcessSample(): ProcessSample

/** [cpuMillis] and [threadMillis] only grow; a summary takes the difference between two samples. */
internal data class ProcessSample(val cpuMillis: Long, val threadMillis: Map<String, Long>, val memory: String)
