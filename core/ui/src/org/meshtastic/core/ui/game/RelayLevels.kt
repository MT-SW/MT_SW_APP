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
@file:Suppress("MaxLineLength")

package org.meshtastic.core.ui.game

import kotlin.math.floor
import kotlin.math.sqrt

/** How far one radio of the puzzle reaches, in squares. */
internal const val RELAY_REACH = 3.6

internal data class Square(val x: Int, val y: Int)

/** A board: `A` sends, `B` receives, `#` is a mountain. [relays] is how many may be placed. */
internal class Level(val name: String, val relays: Int, map: String) {
    private val rows = map.split('/')
    val columns = rows.first().length
    val lines = rows.size
    val from = find('A')
    val to = find('B')

    fun isMountain(square: Square): Boolean = rows[square.y][square.x] == '#'

    private fun find(mark: Char): Square {
        val y = rows.indexOfFirst { mark in it }
        return Square(rows[y].indexOf(mark), y)
    }

    /** Whether two radios hear each other: near enough and no mountain on the straight line between them. */
    fun hears(a: Square, b: Square): Boolean {
        val dx = (b.x - a.x).toDouble()
        val dy = (b.y - a.y).toDouble()
        val distance = sqrt(dx * dx + dy * dy)
        if (distance > RELAY_REACH) return false
        val steps = (distance * SAMPLES).toInt() + 1
        return (1 until steps).none { i ->
            val part = i.toDouble() / steps
            val at = Square(floor(a.x + HALF + dx * part).toInt(), floor(a.y + HALF + dy * part).toInt())
            at != a && at != b && isMountain(at)
        }
    }

    /** The radios the message reaches, starting at [from]. */
    fun reached(relays: Set<Square>): Set<Square> {
        val radios = relays + from + to
        val heard = mutableListOf(from)
        var next = 0
        while (next < heard.size) {
            val at = heard[next++]
            radios.filter { it !in heard && hears(at, it) }.forEach { heard += it }
        }
        return heard.toSet()
    }

    private companion object {
        const val SAMPLES = 8
        const val HALF = 0.5
    }
}

internal val RelayLevels =
    listOf(
        Level(
            "Łysica",
            3,
            "....B..../........./........./........./........./........./........./........./........./........./....A....",
        ),
        Level(
            "Święty Krzyż",
            3,
            "....B..../........./........./........./...###.../..#####../...###.../........./........./........./....A....",
        ),
        Level(
            "Radostowa",
            3,
            "........B/.#......./........./........./#######.#/.......#./........./........./#####...#/........./........A",
        ),
        Level(
            "Telegraf",
            3,
            "........B/........./........./........./........./#####..##/........./......#../........./........./.......A.",
        ),
        Level(
            "Miedzianka",
            4,
            "...B...../........./........./........./###..####/##..#####/##..#####/....#...#/#.#######/.....#.../......A..",
        ),
        Level(
            "Karczówka",
            4,
            "......B../........./##..#####/........./........./#####.#.#/.......#./........./####...##/........./......A..",
        ),
        Level(
            "Zelejowa",
            5,
            "..B....../........./########./........./........./......#../........./........./........./........./....A....",
        ),
        Level(
            "Chełmowa Góra",
            5,
            "........B/........./........./........./........./........./##.######/........./........./........./.......A.",
        ),
        Level(
            "Klonówka",
            5,
            ".....B.../........./.....####/..#######/..#######/....#####/........./.######../.########/...######/........./......A..",
        ),
        Level(
            "Bukowa Góra",
            5,
            "..B....../........./#######../........./...####../........./........./........./.....####/...######/........./..A......",
        ),
        Level(
            "Jeleniowska",
            6,
            ".B......./........./.######../........./###....../........./...#####./###....../######.../........./........./A........",
        ),
        Level(
            "Szczytniak",
            7,
            "......B../........./.....####/.#######./.########/........./........./.########/........./######.../........./....A....",
        ),
    )
