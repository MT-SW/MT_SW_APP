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

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.vector.VectorPainter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs
import kotlin.math.sin
import kotlin.random.Random
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_score
import org.meshtastic.core.resources.game_score_lives
import org.meshtastic.core.resources.ic_meshtastic

internal enum class Falling {
    MESSAGE,
    SOS,
    NOISE,
}

internal class Packet(val kind: Falling, val x: Float, var y: Float)

/** The rules of the catching game, in a field one wide and one high. */
internal class CatchField {
    var antenna = 0.5f
    var score = 0
    var lives = START_LIVES
    val packets = mutableListOf<Packet>()

    /** What was caught or lost in the last step, with whether it cost a life. */
    val events = mutableListOf<Pair<Packet, Boolean>>()
    private var sinceLast = 0f

    fun move(x: Float) {
        antenna = x.coerceIn(HALF_ANTENNA, 1f - HALF_ANTENNA)
    }

    fun step(seconds: Float) {
        if (lives <= 0) return
        val speed = START_SPEED + score * SPEED_PER_POINT
        sinceLast += seconds * speed
        if (sinceLast >= SPACING) {
            sinceLast = 0f
            val roll = Random.nextFloat()
            val kind = if (roll < SOS_SHARE) Falling.SOS else if (roll < NOISE_SHARE) Falling.NOISE else Falling.MESSAGE
            packets += Packet(kind, HALF_ANTENNA + Random.nextFloat() * (1f - 2 * HALF_ANTENNA), 0f)
        }
        val all = packets.iterator()
        while (all.hasNext()) {
            val packet = all.next()
            val before = packet.y
            packet.y += seconds * speed
            val caught = before < CATCH_Y && packet.y >= CATCH_Y && abs(packet.x - antenna) <= HALF_ANTENNA
            if (caught) {
                events += packet to (packet.kind == Falling.NOISE)
                when (packet.kind) {
                    Falling.MESSAGE -> score++
                    Falling.SOS -> score += SOS_POINTS
                    Falling.NOISE -> lives--
                }
                all.remove()
            } else if (packet.y > 1f) {
                // An SOS must not be let through.
                if (packet.kind == Falling.SOS) {
                    lives--
                    events += packet to true
                }
                all.remove()
            }
        }
    }

    companion object {
        const val START_LIVES = 3
        const val HALF_ANTENNA = 0.11f
        const val CATCH_Y = 0.88f
        private const val START_SPEED = 0.28f
        private const val SPEED_PER_POINT = 0.006f
        private const val SPACING = 0.24f
        private const val SOS_SHARE = 0.08f
        private const val NOISE_SHARE = 0.34f
        private const val SOS_POINTS = 3
    }
}

private const val KEY_STEP = 0.08f

@Composable
internal fun PacketCatcher(onScore: (Int) -> Unit) {
    var field by remember { mutableStateOf(CatchField()) }
    val fx = remember(field) { GameFx() }
    var score by remember(field) { mutableIntStateOf(0) }
    var lives by remember(field) { mutableIntStateOf(CatchField.START_LIVES) }
    var shown by remember(field) { mutableFloatStateOf(field.antenna) }
    val focus = remember { FocusRequester() }
    val measurer = rememberTextMeasurer()
    val logo = rememberVectorPainter(vectorResource(Res.drawable.ic_meshtastic))
    val colors = MaterialTheme.colorScheme
    val clock =
        rememberGameClock(field) { seconds ->
            val alive = field.lives > 0
            field.step(seconds)
            for ((packet, lost) in field.events) {
                val color =
                    when {
                        lost -> colors.error
                        packet.kind == Falling.SOS -> colors.tertiary
                        else -> colors.primary
                    }
                val y = packet.y.coerceAtMost(CatchField.CATCH_Y)
                fx.burst(packet.x, y, color)
                if (lost) {
                    fx.hit(colors.error)
                } else {
                    fx.popup(packet.x, y - 0.07f, if (packet.kind == Falling.SOS) "+3" else "+1", color)
                }
            }
            field.events.clear()
            fx.step(seconds)
            // The antenna glides to where the finger is instead of jumping there.
            shown += (field.antenna - shown) * (seconds * GLIDE).coerceAtMost(1f)
            score = field.score
            lives = field.lives.coerceAtLeast(0)
            if (alive && field.lives <= 0) onScore(field.score)
        }
    LaunchedEffect(field) { focus.requestFocus() }
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        GameStat(stringResource(Res.string.game_score_lives, score, lives))
        Box(Modifier.weight(1f, fill = false), contentAlignment = Alignment.Center) {
            Canvas(
                Modifier.aspectRatio(FIELD_RATIO, matchHeightConstraintsFirst = true)
                    .fillMaxWidth()
                    .gameBoard()
                    .focusRequester(focus)
                    .onKeyEvent { event ->
                        val step =
                            when (event.key) {
                                Key.DirectionLeft -> -KEY_STEP
                                Key.DirectionRight -> KEY_STEP
                                else -> return@onKeyEvent false
                            }
                        if (event.type == KeyEventType.KeyDown) field.move(field.antenna + step)
                        true
                    }
                    .focusable()
                    .pointerInput(field) { detectTapGestures { field.move(it.x / size.width) } }
                    .pointerInput(field) {
                        detectDragGestures { change, _ -> field.move(change.position.x / size.width) }
                    },
            ) {
                val time = clock.value
                val shake = fx.shake(size.width)
                backdrop(time, colors.onSurface)
                translate(shake.x, shake.y) {
                    for (packet in field.packets) {
                        falling(packet, time, measurer, colors)
                    }
                    antenna(shown, time, colors, logo)
                    with(fx) { draw(measurer) }
                }
            }
            if (lives <= 0) {
                GameOverCard(stringResource(Res.string.game_score, score), onAgain = { field = CatchField() })
            }
        }
    }
}

private fun DrawScope.falling(packet: Packet, time: Float, measurer: TextMeasurer, colors: ColorScheme) {
    val at = Offset(packet.x * size.width, packet.y * size.height)
    val color =
        when (packet.kind) {
            Falling.MESSAGE -> colors.primary
            Falling.SOS -> colors.error
            Falling.NOISE -> colors.outline
        }
    // The trail behind it.
    drawLine(
        Brush.verticalGradient(listOf(Color.Transparent, color.copy(alpha = 0.6f)), at.y - size.height * TRAIL, at.y),
        at - Offset(0f, size.height * TRAIL),
        at,
        strokeWidth = size.width * 0.035f,
        cap = StrokeCap.Round,
    )
    val beat = 1f + 0.12f * sin(time * PULSE + packet.x * PULSE)
    glow(at, size.width * GLOW * beat, color)
    when (packet.kind) {
        Falling.MESSAGE -> rotate(sin(time * 3 + packet.x * PULSE) * 9f, at) { envelope(at, color, colors.onPrimary) }
        Falling.NOISE -> rotate(time * 220f, at) { noise(at, color) }
        Falling.SOS -> {
            drawCircle(color, radius = size.width * SOS_RADIUS * beat, center = at)
            drawCircle(colors.onError, size.width * SOS_RADIUS * beat, at, style = Stroke(size.width * 0.008f))
            val label = measurer.measure("SOS", TextStyle(colors.onError, 12.sp, FontWeight.Bold))
            drawText(label, topLeft = at - Offset(label.size.width / 2f, label.size.height / 2f))
        }
    }
}

/** A glowing bar as wide as it catches, sending waves, with our logo under it. */
private fun DrawScope.antenna(x: Float, time: Float, colors: ColorScheme, logo: VectorPainter) {
    val width = CatchField.HALF_ANTENNA * 2 * size.width
    val height = size.height * BAR_HEIGHT
    val top = CatchField.CATCH_Y * size.height
    val centre = Offset(x * size.width, top)
    radioWaves(centre, width, time, colors.primary)
    glow(centre, width * 0.8f, colors.primary)
    drawRoundRect(
        Brush.horizontalGradient(
            listOf(colors.primary, colors.onSurface, colors.primary),
            centre.x - width / 2,
            centre.x + width / 2,
        ),
        topLeft = Offset(centre.x - width / 2, top),
        size = Size(width, height),
        cornerRadius = CornerRadius(height),
    )
    val logoSize = width * LOGO_PART
    translate(centre.x - logoSize / 2, top + height) {
        with(logo) { draw(Size(logoSize, logoSize), colorFilter = ColorFilter.tint(colors.onSurface)) }
    }
}

private const val GLIDE = 18f
private const val TRAIL = 0.13f
private const val PULSE = 7f
private const val GLOW = 0.11f

private const val FIELD_RATIO = 0.7f
private const val SOS_RADIUS = 0.055f
private const val BAR_HEIGHT = 0.018f
private const val LOGO_PART = 0.55f

private fun DrawScope.envelope(at: Offset, body: Color, line: Color) {
    val w = size.width * 0.11f
    val h = w * 0.68f
    val topLeft = at - Offset(w / 2, h / 2)
    drawRoundRect(body, topLeft, Size(w, h), CornerRadius(h * 0.15f))
    drawLine(line, topLeft, at, strokeWidth = h * 0.08f)
    drawLine(line, topLeft + Offset(w, 0f), at, strokeWidth = h * 0.08f)
}

private fun DrawScope.noise(at: Offset, color: Color) {
    val r = size.width * 0.045f
    var previous = at + Offset(-r, 0f)
    for (i in 1..ZIGZAGS) {
        val next = at + Offset(-r + 2 * r * i / ZIGZAGS, if (i % 2 == 0) r * 0.7f else -r * 0.7f)
        drawLine(color, previous, next, strokeWidth = r * 0.25f)
        previous = next
    }
}

private const val ZIGZAGS = 6
