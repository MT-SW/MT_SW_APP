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

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

// Packet Catcher takes place at night above a town: a moon, stars, two rows of hills and lit houses.

private val SkyTop = Color(0xFF122052)
private val SkyMid = Color(0xFF51468F)
private val SkyGlow = Color(0xFFF08A5D)
private val SkyLow = Color(0xFFFFC27A)
private val Moon = Color(0xFFF4F1D0)
private val FarHill = Color(0xFF4A4E8C)
private val Rim = Color(0xFFFFB38A)
private val MidHill = Color(0xFF24486B)
private val Forest = Color(0xFF16344E)
private val NearHill = Color(0xFF0E2236)
private val Stone = Color(0xFFD9CDB8)
private val Copper = Color(0xFF5FBFA0)
private val Rock = Color(0xFF8D90B8)
private val House = Color(0xFF070B1C)
private val Window = Color(0xFFFFD36B)

private const val TURN = (2 * PI).toFloat()
private const val STARS = 70

private class Star(val x: Float, val y: Float, val size: Float, val phase: Float)

private class Building(val x: Float, val width: Float, val height: Float, val lit: List<Boolean>)

private val Stars =
    Random(7).let { r ->
        List(STARS) { Star(r.nextFloat(), r.nextFloat() * 0.75f, 0.6f + r.nextFloat(), r.nextFloat() * TURN) }
    }

private val Town =
    Random(11).let { r ->
        List(11) { i -> Building(i / 11f, 0.07f, 0.035f + r.nextFloat() * 0.05f, List(6) { r.nextInt(3) == 0 }) }
    }

private fun DrawScope.ridge(base: Float, height: Float, waves: Float, shift: Float, color: Color) {
    val path = Path()
    path.moveTo(0f, size.height)
    var x = 0f
    while (x <= 1.001f) {
        val y = base - height * (0.6f * sin(x * waves + shift) + 0.4f * sin(x * waves * 2.3f + shift * 2))
        path.lineTo(x * size.width, y * size.height)
        x += 0.04f
    }
    path.lineTo(size.width, size.height)
    path.close()
    drawPath(path, color)
}

internal fun DrawScope.nightSky(time: Float) {
    drawRect(Brush.verticalGradient(0f to SkyTop, 0.38f to SkyMid, 0.64f to SkyGlow, 0.76f to SkyLow))
    for (star in Stars) {
        val shine = 0.45f + 0.4f * sin(time * 1.7f + star.phase)
        drawCircle(
            Color.White.copy(alpha = shine),
            radius = size.width * 0.0028f * star.size * (1f - star.y),
            center = Offset(star.x * size.width, star.y * size.height),
        )
    }
    // A shooting star now and then.
    val fall = (time % 7f) / 0.8f
    if (fall < 1f) {
        val from = Offset(size.width * (0.9f - fall * 0.5f), size.height * (0.08f + fall * 0.18f))
        drawLine(
            Color.White.copy(alpha = 1f - fall),
            from,
            from + Offset(size.width * 0.09f, -size.height * 0.03f),
            strokeWidth = size.width * 0.005f,
        )
    }
    val moon = Offset(size.width * 0.8f, size.height * 0.16f)
    drawCircle(
        Brush.radialGradient(listOf(Moon.copy(alpha = 0.3f), Color.Transparent), moon, size.width * 0.22f),
        radius = size.width * 0.22f,
        center = moon,
    )
    drawCircle(Moon, radius = size.width * 0.07f, center = moon)
    for (
    (dx, dy, r) in
    listOf(Triple(-0.02f, -0.015f, 0.016f), Triple(0.025f, 0.01f, 0.011f), Triple(-0.005f, 0.035f, 0.008f))
    ) {
        drawCircle(Color(0xFFD9D5B0), size.width * r, moon + Offset(size.width * dx, size.width * dy))
    }
    holyCross(time)
    ridge(base = 0.83f, height = 0.035f, waves = 7f, shift = 2.4f, color = MidHill)
    for (i in 0..TREES) {
        val x = i / TREES.toFloat()
        val y = 0.83f - 0.035f * (0.6f * sin(x * 7f + 2.4f) + 0.4f * sin(x * 7f * 2.3f + 4.8f))
        pine(Offset(x * size.width, (y + 0.012f) * size.height), size.width * (0.05f + 0.018f * sin(i * 2.7f)))
    }
    ridge(base = 0.92f, height = 0.02f, waves = 9f, shift = 4f, color = NearHill)
    town(time)
}

/**
 * The Świętokrzyskie Mountains: long, gentle ridges against the evening sky, with the abbey, the stone field
 * (gołoborze) and the red and white mast of Święty Krzyż.
 */
private fun DrawScope.holyCross(time: Float) {
    fun at(x: Float, y: Float) = Offset(x * size.width, y * size.height)
    val ridge =
        Path().apply {
            moveTo(0f, size.height * 0.7f)
            fun to(x1: Float, y1: Float, x2: Float, y2: Float, x: Float, y: Float) = cubicTo(
                x1 * size.width,
                y1 * size.height,
                x2 * size.width,
                y2 * size.height,
                x * size.width,
                y * size.height,
            )
            // Łysica on the left, a rounded top for its cross.
            to(0.07f, 0.7f, 0.12f, 0.625f, 0.2f, 0.625f)
            to(0.27f, 0.625f, 0.29f, 0.675f, 0.34f, 0.67f)
            // Łysa Góra: a broad, rounded summit, so it reads as a mountain.
            to(0.41f, 0.66f, 0.45f, 0.6f, 0.57f, 0.6f)
            to(0.7f, 0.6f, 0.8f, 0.69f, 0.92f, 0.69f)
            to(0.95f, 0.69f, 0.97f, 0.68f, 1f, 0.69f)
        }
    val body =
        Path().apply {
            addPath(ridge)
            lineTo(size.width, size.height)
            lineTo(0f, size.height)
            close()
        }
    drawPath(body, FarHill)
    drawPath(ridge, Rim, style = Stroke(size.width * 0.007f))
    summitCross()
    // Gołoborze: grey boulders spilling down the slope.
    val random = Random(5)
    repeat(BOULDERS) {
        val down = random.nextFloat()
        val spread = 0.02f + down * 0.07f
        val x = 0.75f + down * 0.09f + (random.nextFloat() - 0.5f) * spread
        drawCircle(Rock, size.width * (0.006f + random.nextFloat() * 0.008f), at(x, 0.65f + down * 0.08f))
    }
    // The red and white mast with its lamps: by far the tallest thing on the mountain.
    val part = 0.031f
    repeat(MAST_PARTS) { i ->
        val color = if (i % 2 == 0) Color(0xFFE5484D) else Color.White
        val y = SUMMIT - i * part
        drawLine(color, at(MAST_X, y), at(MAST_X, y - part), strokeWidth = size.width * (0.024f - i * 0.0022f))
    }
    val blink = 0.35f + 0.65f * sin(time * 3).coerceAtLeast(0f)
    drawCircle(Color(0xFFFF4D4D).copy(alpha = blink), size.width * 0.016f, at(MAST_X, SUMMIT - MAST_PARTS * part))
    // The abbey stands in front of the mast, smaller than the mountain under it.
    scale(ABBEY_SCALE, pivot = at(ABBEY_MIDDLE, SUMMIT + 0.012f)) { abbey() }
    // Trees right up to the walls, following the round of the summit.
    for (i in 0..SUMMIT_TREES) {
        val x = 0.45f + i * 0.24f / SUMMIT_TREES
        val away = (x - ABBEY_MIDDLE) / 0.2f
        val y = SUMMIT + 0.016f + 0.05f * away * away + 0.005f * sin(i * 1.9f)
        pine(at(x, y), size.width * (0.032f + 0.01f * sin(i * 2.3f)))
    }
}

/** The cross on the top of Łysica: dark wood with a lit edge, so it shows against the evening sky. */
private fun DrawScope.summitCross() {
    fun at(x: Float, y: Float) = Offset(x * size.width, y * size.height)
    val foot = at(LYSICA_X, LYSICA_TOP + 0.01f)
    val top = at(LYSICA_X, LYSICA_TOP - 0.075f)
    val left = at(LYSICA_X - 0.026f, LYSICA_TOP - 0.052f)
    val right = at(LYSICA_X + 0.026f, LYSICA_TOP - 0.052f)
    for ((color, width) in listOf(Rim to 0.017f, House to 0.01f)) {
        drawLine(color, foot, top, strokeWidth = size.width * width)
        drawLine(color, left, right, strokeWidth = size.width * width)
    }
    // Trees at its foot, as on the real summit.
    for (dx in listOf(-0.06f, -0.035f, 0.035f, 0.065f)) {
        pine(at(LYSICA_X + dx, LYSICA_TOP + 0.022f), size.width * 0.035f)
    }
}

/** The abbey of Święty Krzyż: low wings with red roofs and one tall tower with a copper dome in the middle. */
private fun DrawScope.abbey() {
    fun at(x: Float, y: Float) = Offset(x * size.width, y * size.height)
    fun wide(x: Float, y: Float) = Size(x * size.width, y * size.height)
    drawRect(Stone, at(0.49f, SUMMIT - 0.033f), wide(0.16f, 0.045f))
    val roof =
        Path().apply {
            moveTo(0.482f * size.width, (SUMMIT - 0.033f) * size.height)
            lineTo(0.5f * size.width, (SUMMIT - 0.052f) * size.height)
            lineTo(0.64f * size.width, (SUMMIT - 0.052f) * size.height)
            lineTo(0.658f * size.width, (SUMMIT - 0.033f) * size.height)
            close()
        }
    drawPath(roof, Color(0xFF9C5A48))
    for (i in 0 until ABBEY_WINDOWS) {
        drawRect(Window, at(0.502f + i * 0.025f, SUMMIT - 0.022f), wide(0.009f, 0.012f))
    }
    // The tower.
    val middle = 0.57f
    drawRect(Stone, at(middle - 0.022f, SUMMIT - 0.105f), wide(0.044f, 0.117f))
    drawRect(Color(0xFFB8AB95), at(middle - 0.027f, SUMMIT - 0.108f), wide(0.054f, 0.007f))
    for (y in listOf(0.09f, 0.062f)) drawRect(Window, at(middle - 0.006f, SUMMIT - y), wide(0.012f, 0.016f))
    drawCircle(Copper, size.width * 0.027f, at(middle, SUMMIT - 0.115f))
    drawRect(Stone, at(middle - 0.009f, SUMMIT - 0.145f), wide(0.018f, 0.018f))
    drawCircle(Copper, size.width * 0.013f, at(middle, SUMMIT - 0.147f))
    drawLine(Copper, at(middle, SUMMIT - 0.15f), at(middle, SUMMIT - 0.175f), strokeWidth = size.width * 0.006f)
    drawLine(
        Copper,
        at(middle - 0.012f, SUMMIT - 0.167f),
        at(middle + 0.012f, SUMMIT - 0.167f),
        strokeWidth = size.width * 0.005f,
    )
}

private fun DrawScope.pine(foot: Offset, height: Float) {
    val tree =
        Path().apply {
            moveTo(foot.x - height * 0.32f, foot.y)
            lineTo(foot.x, foot.y - height)
            lineTo(foot.x + height * 0.32f, foot.y)
            close()
        }
    drawPath(tree, Forest)
}

private const val TREES = 34
private const val BOULDERS = 70
private const val MAST_PARTS = 9
private const val MAST_X = 0.625f
private const val ABBEY_MIDDLE = 0.57f
private const val ABBEY_SCALE = 0.78f
private const val SUMMIT = 0.6f
private const val LYSICA_X = 0.2f
private const val LYSICA_TOP = 0.625f
private const val SUMMIT_TREES = 14
private const val ABBEY_WINDOWS = 6

private fun DrawScope.town(time: Float) {
    for ((index, house) in Town.withIndex()) {
        val left = house.x * size.width
        val width = house.width * size.width
        val top = size.height * (1f - house.height)
        drawRect(House, Offset(left, top), Size(width, size.height - top))
        val roof =
            Path().apply {
                moveTo(left - width * 0.08f, top)
                lineTo(left + width / 2, top - width * 0.45f)
                lineTo(left + width * 1.08f, top)
                close()
            }
        drawPath(roof, House)
        house.lit.forEachIndexed { i, on ->
            if (on) {
                val flicker = 0.75f + 0.2f * sin(time * 0.9f + index * 3f + i)
                drawRect(
                    Window.copy(alpha = flicker),
                    Offset(left + width * (0.18f + 0.4f * (i % 2)), top + width * (0.15f + 0.32f * (i / 2))),
                    Size(width * 0.22f, width * 0.18f),
                )
            }
        }
    }
}
