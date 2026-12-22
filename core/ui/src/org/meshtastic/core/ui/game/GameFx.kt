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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private const val NANOS = 1_000_000_000f
private const val MAX_FRAME = 0.05f
private const val TURN = (2 * PI).toFloat()

/** The seconds a game has been on screen, ticking with every frame; [onFrame] gets the length of each one. */
@Composable
internal fun rememberGameClock(key: Any, onFrame: (Float) -> Unit = {}): State<Float> {
    val time = remember { mutableFloatStateOf(0f) }
    val frame by rememberUpdatedState(onFrame)
    LaunchedEffect(key) {
        var last = withFrameNanos { it }
        while (true) {
            val now = withFrameNanos { it }
            val seconds = ((now - last) / NANOS).coerceAtMost(MAX_FRAME)
            last = now
            frame(seconds)
            time.floatValue += seconds
        }
    }
    return time
}

private class Spark(var x: Float, var y: Float, val vx: Float, var vy: Float, val color: Color, var life: Float)

private class Ring(val x: Float, val y: Float, val color: Color, var life: Float = 1f)

private class Popup(val x: Float, var y: Float, val text: String, val color: Color, var life: Float = 1f)

/** Bursts, shock rings, flying points, a shake and a flash. Places are fractions of the board. */
internal class GameFx {
    private val sparks = mutableListOf<Spark>()
    private val rings = mutableListOf<Ring>()
    private val popups = mutableListOf<Popup>()
    private var shaking = 0f
    private var flashing = 0f
    private var flashColor = Color.Transparent

    fun burst(x: Float, y: Float, color: Color, count: Int = BURST) {
        repeat(count) {
            val angle = Random.nextFloat() * TURN
            val speed = MIN_SPEED + Random.nextFloat() * SPREAD
            sparks += Spark(x, y, cos(angle) * speed, sin(angle) * speed, color, 0.5f + Random.nextFloat() * 0.5f)
        }
        rings += Ring(x, y, color)
    }

    fun popup(x: Float, y: Float, text: String, color: Color) {
        popups += Popup(x, y, text, color)
    }

    fun hit(color: Color) {
        shaking = 1f
        flashing = 1f
        flashColor = color
    }

    fun step(seconds: Float) {
        sparks.forEach {
            it.x += it.vx * seconds
            it.y += it.vy * seconds
            it.vy += GRAVITY * seconds
            it.life -= seconds
        }
        sparks.removeAll { it.life <= 0f }
        rings.forEach { it.life -= seconds * 2 }
        rings.removeAll { it.life <= 0f }
        popups.forEach {
            it.y -= RISE * seconds
            it.life -= seconds
        }
        popups.removeAll { it.life <= 0f }
        shaking = (shaking - seconds * 3).coerceAtLeast(0f)
        flashing = (flashing - seconds * 2.5f).coerceAtLeast(0f)
    }

    /** How far the board is off its place right now. */
    fun shake(width: Float): Offset = if (shaking <= 0f) {
        Offset.Zero
    } else {
        Offset(Random.nextFloat() - 0.5f, Random.nextFloat() - 0.5f) * (width * SHAKE * shaking)
    }

    fun DrawScope.draw(measurer: TextMeasurer) {
        for (ring in rings) {
            drawCircle(
                ring.color.copy(alpha = ring.life * 0.8f),
                radius = size.width * (0.02f + (1f - ring.life) * 0.16f),
                center = Offset(ring.x * size.width, ring.y * size.height),
                style = Stroke(size.width * 0.012f * ring.life),
            )
        }
        for (spark in sparks) {
            val at = Offset(spark.x * size.width, spark.y * size.height)
            val alpha = spark.life.coerceIn(0f, 1f)
            drawCircle(spark.color.copy(alpha = alpha * 0.35f), radius = size.width * 0.02f * alpha, center = at)
            drawCircle(spark.color.copy(alpha = alpha), radius = size.width * 0.008f, center = at)
        }
        for (popup in popups) {
            val style = TextStyle(popup.color.copy(alpha = popup.life.coerceIn(0f, 1f)), 22.sp, FontWeight.ExtraBold)
            val text = measurer.measure(popup.text, style)
            val at = Offset(popup.x * size.width, popup.y * size.height)
            drawText(text, topLeft = at - Offset(text.size.width / 2f, text.size.height / 2f))
        }
        if (flashing > 0f) drawRect(flashColor.copy(alpha = flashing * 0.3f))
    }

    private companion object {
        const val BURST = 26
        const val MIN_SPEED = 0.08f
        const val SPREAD = 0.45f
        const val GRAVITY = 0.35f
        const val RISE = 0.12f
        const val SHAKE = 0.04f
    }
}

private const val STARS = 46
private val Stars = List(STARS) { Triple(Random(it).nextFloat(), Random(it + STARS).nextFloat(), it % 3 + 1) }

/** Twinkling points drifting down behind a board, so it is never still. */
internal fun DrawScope.backdrop(time: Float, color: Color) {
    for ((x, y, depth) in Stars) {
        val fall = (y + time * 0.012f * depth) % 1f
        val twinkle = 0.25f + 0.2f * sin(time * depth + x * TURN)
        drawCircle(
            color.copy(alpha = twinkle),
            radius = size.width * 0.0025f * depth,
            center = Offset(x * size.width, fall * size.height),
        )
    }
}

/** Rings leaving a radio, one after another. */
internal fun DrawScope.radioWaves(at: Offset, reach: Float, time: Float, color: Color) {
    for (i in 0 until 3) {
        val part = (time * 0.6f + i / 3f) % 1f
        val fading = color.copy(alpha = (1f - part) * 0.5f)
        drawCircle(fading, radius = reach * part, center = at, style = Stroke(reach * 0.03f))
    }
}
