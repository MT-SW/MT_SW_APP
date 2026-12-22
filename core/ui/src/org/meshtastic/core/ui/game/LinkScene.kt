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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.random.Random

// Linker is played on a map of the land: meadows with height lines, a river, woods and real mountain ridges.

internal val SenderColor = Color(0xFF1E8E3E)
internal val ReceiverColor = Color(0xFFC5221F)
private val Meadow = Color(0xFF6E8F4E)
private val MeadowLow = Color(0xFF4F7442)
private val Contour = Color(0x33FFFFFF)
private val River = Color(0xFF5FA8D3)
private val PineDark = Color(0xFF244A2C)
private val PineLight = Color(0xFF356B3C)
private val RockLight = Color(0xFF9A8F86)
private val RockDark = Color(0xFF5C534E)
private val Snow = Color(0xFFF4F7FA)

internal fun DrawScope.landscape(columns: Int, rows: Int) {
    val cell = size.width / columns
    drawRect(Brush.verticalGradient(listOf(Meadow, MeadowLow)))
    val random = Random(columns * 31 + rows)
    repeat(4) {
        val middle = Offset(random.nextFloat() * size.width, random.nextFloat() * size.height)
        for (i in 1..4) {
            val wide = cell * i * 1.1f
            drawOval(
                Contour,
                middle - Offset(wide / 2, wide * 0.32f),
                Size(wide, wide * 0.64f),
                style = Stroke(cell * 0.02f),
            )
        }
    }
    val river = Path()
    val start = size.height * (0.25f + random.nextFloat() * 0.5f)
    river.moveTo(0f, start)
    river.cubicTo(
        size.width * 0.3f,
        start - cell * 1.5f,
        size.width * 0.6f,
        start + cell * 1.8f,
        size.width,
        start + cell * 0.4f,
    )
    drawPath(river, River.copy(alpha = 0.55f), style = Stroke(cell * 0.28f, cap = StrokeCap.Round))
    drawPath(river, Color(0x66FFFFFF), style = Stroke(cell * 0.05f, cap = StrokeCap.Round))
    repeat(columns * rows / 4) {
        pine(Offset(random.nextFloat() * size.width, random.nextFloat() * size.height), cell * 0.2f)
    }
}

private fun DrawScope.pine(at: Offset, height: Float) {
    for (level in 0..1) {
        val top = at.y - height + level * height * 0.35f
        val half = height * (0.24f + 0.1f * level)
        val tree =
            Path().apply {
                moveTo(at.x, top)
                lineTo(at.x + half, top + height * 0.55f)
                lineTo(at.x - half, top + height * 0.55f)
                close()
            }
        drawPath(tree, if (level == 0) PineLight else PineDark)
    }
}

/**
 * A mountain filling its square and a little more, so neighbours join into a ridge: two uneven summits, a lit and a
 * shaded side, snow with a broken edge and pines at the foot. [seed] keeps each one its own shape.
 */
internal fun DrawScope.mountain(x: Int, y: Int, cell: Float, seed: Int) {
    val random = Random(seed)
    fun at(u: Float, v: Float) = Offset((x + u) * cell, (y + v) * cell)
    fun jitter(amount: Float) = (random.nextFloat() - 0.5f) * amount
    drawOval(Color(0x55000000), at(-0.12f, 0.78f), Size(cell * 1.3f, cell * 0.32f))
    val left = at(-0.18f, 0.95f)
    val side = at(0.14f + jitter(0.08f), 0.46f + jitter(0.12f))
    val dip = at(0.3f + jitter(0.06f), 0.52f + jitter(0.06f))
    val summit = at(0.56f + jitter(0.16f), -0.05f + jitter(0.18f))
    val shoulder = at(0.8f + jitter(0.06f), 0.42f + jitter(0.12f))
    val right = at(1.18f, 0.95f)
    val foot = at(0.6f, 0.95f)
    fun shape(points: List<Offset>) = Path().apply {
        moveTo(points[0].x, points[0].y)
        for (point in points.drop(1)) lineTo(point.x, point.y)
        close()
    }
    drawPath(shape(listOf(left, side, dip, summit, shoulder, right)), RockLight)
    // The shaded side: from the summit down its spine to the right foot.
    val spine = at(0.5f + jitter(0.12f), 0.45f)
    drawPath(shape(listOf(summit, shoulder, right, foot, spine)), RockDark)
    fun toward(a: Offset, b: Offset, part: Float) = a + (b - a) * part
    val snowLeft = toward(summit, dip, 0.55f)
    val snowRight = toward(summit, shoulder, 0.6f)
    drawPath(
        shape(
            listOf(
                summit,
                snowRight,
                toward(snowRight, spine, 0.5f) + Offset(0f, cell * 0.06f),
                spine - Offset(0f, cell * 0.14f),
                toward(spine, snowLeft, 0.5f) + Offset(0f, cell * 0.08f),
                snowLeft,
            ),
        ),
        Snow,
    )
    drawLine(Color(0x88000000), dip, at(0.38f, 0.9f), strokeWidth = cell * 0.025f)
    pine(at(0.05f + jitter(0.2f), 0.98f), cell * 0.24f)
    pine(at(0.9f + jitter(0.2f), 1.0f), cell * 0.3f)
}

/** A mast with a lamp on top: how a radio stands on the map. */
internal fun DrawScope.sendingRadio(at: Offset, cell: Float) {
    val dark = Color(0xFF1B2028)
    val top = at.y - cell * 0.16f
    drawLine(
        dark,
        Offset(at.x + cell * 0.12f, top),
        Offset(at.x + cell * 0.12f, at.y - cell * 0.46f),
        cell * 0.08f,
        StrokeCap.Round,
    )
    drawCircle(SenderColor, cell * 0.06f, Offset(at.x + cell * 0.12f, at.y - cell * 0.46f))
    val corner = CornerRadius(cell * 0.09f)
    drawRoundRect(SenderColor, Offset(at.x - cell * 0.23f, top), Size(cell * 0.46f, cell * 0.56f), corner)
    drawRoundRect(
        Color.White,
        Offset(at.x - cell * 0.23f, top),
        Size(cell * 0.46f, cell * 0.56f),
        corner,
        style = Stroke(cell * 0.035f),
    )
    drawRoundRect(
        dark,
        Offset(at.x - cell * 0.16f, top + cell * 0.07f),
        Size(cell * 0.32f, cell * 0.2f),
        CornerRadius(cell * 0.03f),
    )
    for (i in 0..2) {
        val tall = cell * (0.05f + 0.04f * i)
        drawRect(
            Color(0xFF7CF7B0),
            Offset(at.x - cell * 0.11f + i * cell * 0.09f, top + cell * 0.24f - tall),
            Size(cell * 0.05f, tall),
        )
    }
    for (i in -1..1) drawCircle(dark, cell * 0.035f, Offset(at.x + i * cell * 0.11f, top + cell * 0.4f))
}

internal fun DrawScope.receivingHouse(at: Offset, cell: Float) {
    val dark = Color(0xFF1B2028)
    val eaves = at.y - cell * 0.04f
    val mastX = at.x + cell * 0.2f
    drawLine(dark, Offset(mastX, eaves), Offset(mastX, at.y - cell * 0.46f), cell * 0.06f, StrokeCap.Round)
    for (step in 0..1) {
        val y = at.y - cell * (0.42f - 0.1f * step)
        drawLine(dark, Offset(mastX - cell * 0.09f, y), Offset(mastX + cell * 0.09f, y), cell * 0.04f, StrokeCap.Round)
    }
    drawRect(Color(0xFFF3E9D2), Offset(at.x - cell * 0.28f, eaves), Size(cell * 0.56f, cell * 0.4f))
    val roof =
        Path().apply {
            moveTo(at.x - cell * 0.38f, eaves)
            lineTo(at.x, at.y - cell * 0.32f)
            lineTo(at.x + cell * 0.38f, eaves)
            close()
        }
    drawPath(roof, ReceiverColor)
    drawPath(roof, Color.White, style = Stroke(cell * 0.03f))
    drawRect(Color(0xFF7A4A2B), Offset(at.x - cell * 0.06f, at.y + cell * 0.12f), Size(cell * 0.13f, cell * 0.24f))
    for (side in listOf(-0.21f, 0.11f)) {
        drawRect(Color(0xFFFFD36B), Offset(at.x + cell * side, at.y + cell * 0.08f), Size(cell * 0.1f, cell * 0.1f))
    }
}

internal fun DrawScope.mast(at: Offset, cell: Float, lamp: Color) {
    val top = at - Offset(0f, cell * 0.42f)
    val foot = at.y + cell * 0.34f
    val steel = Color(0xFF20262C)
    drawLine(steel, top, Offset(at.x - cell * 0.2f, foot), strokeWidth = cell * 0.07f, cap = StrokeCap.Round)
    drawLine(steel, top, Offset(at.x + cell * 0.2f, foot), strokeWidth = cell * 0.07f, cap = StrokeCap.Round)
    for (step in listOf(0.3f, 0.62f)) {
        val y = top.y + (foot - top.y) * step
        val half = cell * 0.2f * step
        drawLine(steel, Offset(at.x - half, y), Offset(at.x + half, y), strokeWidth = cell * 0.045f)
    }
    drawCircle(Color.White, radius = cell * 0.13f, center = top)
    drawCircle(lamp, radius = cell * 0.1f, center = top)
}
