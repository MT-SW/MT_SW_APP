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
package org.meshtastic.core.repository

import kotlinx.coroutines.flow.StateFlow

/** The best results of our games; for the puzzle it is the number of solved levels. */
interface GameScores {
    val best: StateFlow<Map<String, Int>>

    /** Keeps [score] when it beats what [game] had. */
    fun record(game: String, score: Int)

    /** Deletes the best result of [game] (the puzzle's solved levels with it). */
    fun reset(game: String)
}
