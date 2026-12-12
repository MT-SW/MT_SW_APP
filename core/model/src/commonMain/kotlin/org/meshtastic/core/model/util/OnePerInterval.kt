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
package org.meshtastic.core.model.util

private const val SECONDS_IN_MINUTE = 60L

/**
 * MT_SW: the newest reading of every [minutes]-long stretch of time, in the order they came in; all of them for one
 * minute or less.
 */
fun <T> List<T>.onePerInterval(minutes: Int, timeSeconds: (T) -> Long): List<T> = if (minutes <= 1) {
    this
} else {
    groupBy { timeSeconds(it) / (minutes * SECONDS_IN_MINUTE) }.values.map { stretch -> stretch.maxBy(timeSeconds) }
}
