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
@file:Suppress("MagicNumber")

package org.meshtastic.core.ui.game

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.sin
import kotlin.random.Random

// Mesh Snake runs over a circuit board: copper tracks, solder points and parts; the food is a radio module.

private val Board = Color(0xFF0B3B2E)
private val BoardEdge = Color(0xFF06241C)
private val Track = Color(0xFF1C6B4B)
private val Copper = Color(0xFFC79A4B)
private val Part = Color(0xFF10151B)
private val ChipMetal = Color(0xFFB9C2CC)

private class Trace(val x: Int, val y: Int, val along: Int, val down: Int)

internal fun DrawScope.circuitBoard(columns: Int, rows: Int, time: Float) {
    val cell = size.width / columns
    drawRect(Brush.radialGradient(listOf(Board, BoardEdge), center = center, radius = size.height * 0.7f))
    val random = Random(5)
    val traces =
        List(26) {
            Trace(random.nextInt(columns), random.nextInt(rows), random.nextInt(-4, 5), random.nextInt(-4, 5))
        }
    traces.forEachIndexed { index, trace ->
        val from = Offset((trace.x + 0.5f) * cell, (trace.y + 0.5f) * cell)
        val corner = from + Offset(trace.along * cell, 0f)
        val to = corner + Offset(0f, trace.down * cell)
        drawLine(Track, from, corner, strokeWidth = cell * 0.09f, cap = StrokeCap.Round)
        drawLine(Track, corner, to, strokeWidth = cell * 0.09f, cap = StrokeCap.Round)
        for (end in listOf(from, to)) {
            drawCircle(Copper.copy(alpha = 0.7f), radius = cell * 0.13f, center = end)
            drawCircle(BoardEdge, radius = cell * 0.05f, center = end)
        }
        // Now and then a signal runs along a track.
        val run = (time * 0.35f + index * 0.37f) % 3f
        if (run < 1f) {
            drawCircle(Color(0xFF7CFFC4).copy(alpha = 0.6f), cell * 0.07f, from + (corner - from) * run)
        }
    }
    repeat(9) {
        val at = Offset(random.nextInt(columns) * cell, random.nextInt(rows) * cell)
        val wide = cell * (0.6f + random.nextFloat())
        drawRoundRect(Part.copy(alpha = 0.75f), at, Size(wide, cell * 0.5f), CornerRadius(cell * 0.08f))
        var leg = at.x + cell * 0.1f
        while (leg < at.x + wide - cell * 0.1f) {
            drawRect(Copper.copy(alpha = 0.6f), Offset(leg, at.y - cell * 0.12f), Size(cell * 0.08f, cell * 0.12f))
            drawRect(Copper.copy(alpha = 0.6f), Offset(leg, at.y + cell * 0.5f), Size(cell * 0.08f, cell * 0.12f))
            leg += cell * 0.22f
        }
    }
}

/** A radio module: a metal chip with legs and a lamp that blinks. */
internal fun DrawScope.radioModule(at: Offset, cell: Float, time: Float) {
    val side = cell * 0.62f
    val corner = at - Offset(side / 2, side / 2)
    for (i in 0 until 3) {
        val step = side * (0.18f + 0.32f * i)
        drawLine(Copper, corner + Offset(-cell * 0.13f, step), corner + Offset(side + cell * 0.13f, step), cell * 0.07f)
    }
    drawRoundRect(ChipMetal, corner, Size(side, side), CornerRadius(side * 0.18f))
    drawRoundRect(
        Part,
        corner + Offset(side * 0.14f, side * 0.14f),
        Size(side * 0.72f, side * 0.72f),
        CornerRadius(side * 0.1f),
    )
    drawCircle(Color(0xFFFF5B5B).copy(alpha = 0.55f + 0.45f * sin(time * 8)), side * 0.13f, at)
    drawCircle(
        Color(0xFFFFFFFF).copy(alpha = 0.5f),
        side * 0.6f,
        at,
        style = Stroke(cell * 0.03f),
        blendMode = androidx.compose.ui.graphics.BlendMode.Overlay,
    )
}
