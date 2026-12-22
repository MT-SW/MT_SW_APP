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
package org.meshtastic.core.ui.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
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

private val Stars = Random(7).let { r -> List(STARS) { Star(r.nextFloat(), r.nextFloat() * 0.75f, 0.6f + r.nextFloat(), r.nextFloat() * TURN) } }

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
    for ((dx, dy, r) in listOf(Triple(-0.02f, -0.015f, 0.016f), Triple(0.025f, 0.01f, 0.011f), Triple(-0.005f, 0.035f, 0.008f))) {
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
                x1 * size.width, y1 * size.height, x2 * size.width, y2 * size.height, x * size.width, y * size.height,
            )
            to(0.1f, 0.7f, 0.14f, 0.6f, 0.24f, 0.6f)
            to(0.34f, 0.6f, 0.38f, 0.69f, 0.46f, 0.68f)
            to(0.56f, 0.67f, 0.56f, 0.55f, 0.68f, 0.55f)
            to(0.82f, 0.55f, 0.86f, 0.68f, 1f, 0.65f)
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
    // Gołoborze: grey boulders spilling down the slope.
    val random = Random(5)
    repeat(BOULDERS) {
        val down = random.nextFloat()
        val spread = 0.02f + down * 0.07f
        val x = 0.8f + down * 0.05f + (random.nextFloat() - 0.5f) * spread
        drawCircle(Rock, size.width * (0.006f + random.nextFloat() * 0.008f), at(x, 0.605f + down * 0.11f))
    }
    // The red and white mast with its lamps.
    val part = 0.026f
    repeat(MAST_PARTS) { i ->
        val color = if (i % 2 == 0) Color(0xFFE5484D) else Color.White
        val y = 0.55f - i * part
        drawLine(color, at(0.74f, y), at(0.74f, y - part), strokeWidth = size.width * (0.022f - i * 0.002f))
    }
    val blink = 0.35f + 0.65f * sin(time * 3).coerceAtLeast(0f)
    drawCircle(Color(0xFFFF4D4D).copy(alpha = blink), size.width * 0.016f, at(0.74f, 0.55f - MAST_PARTS * part))
    // The abbey: a long light building and two towers with green copper cupolas.
    drawRect(Stone, at(0.52f, 0.535f), Size(size.width * 0.17f, size.height * 0.035f))
    drawRect(Color(0xFF9C5A48), at(0.52f, 0.522f), Size(size.width * 0.17f, size.height * 0.015f))
    for (x in listOf(0.53f, 0.645f)) {
        drawRect(Stone, at(x, 0.488f), Size(size.width * 0.038f, size.height * 0.082f))
        val middle = x + 0.019f
        drawCircle(Copper, size.width * 0.024f, at(middle, 0.486f))
        drawLine(Copper, at(middle, 0.486f), at(middle, 0.446f), strokeWidth = size.width * 0.007f)
        drawRect(SkyTop, at(middle - 0.006f, 0.502f), Size(size.width * 0.012f, size.height * 0.016f))
    }
    for (i in 0 until ABBEY_WINDOWS) {
        drawRect(Window, at(0.578f + i * 0.022f, 0.546f), Size(size.width * 0.009f, size.height * 0.012f))
    }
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
private const val MAST_PARTS = 8
private const val ABBEY_WINDOWS = 3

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
