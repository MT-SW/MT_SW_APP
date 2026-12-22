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
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random

// Packet Catcher takes place at night above a town: a moon, stars, two rows of hills and lit houses.

private val SkyTop = Color(0xFF060B22)
private val SkyLow = Color(0xFF2B2A63)
private val Moon = Color(0xFFF4F1D0)
private val FarHill = Color(0xFF1B2250)
private val NearHill = Color(0xFF0E1533)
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
    drawRect(Brush.verticalGradient(listOf(SkyTop, SkyLow)))
    for (star in Stars) {
        val shine = 0.45f + 0.4f * sin(time * 1.7f + star.phase)
        drawCircle(
            Color.White.copy(alpha = shine),
            radius = size.width * 0.0028f * star.size,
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
    ridge(base = 0.82f, height = 0.04f, waves = 6f, shift = 1f, color = FarHill)
    ridge(base = 0.92f, height = 0.02f, waves = 9f, shift = 4f, color = NearHill)
    town(time)
}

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
