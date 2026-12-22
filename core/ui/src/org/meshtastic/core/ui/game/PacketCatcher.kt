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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import kotlin.math.abs
import kotlin.random.Random
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_again
import org.meshtastic.core.resources.game_over
import org.meshtastic.core.resources.game_score_lives
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.ui.component.Button

private enum class Falling {
    MESSAGE,
    SOS,
    NOISE,
}

private class Packet(val kind: Falling, val x: Float, var y: Float)

/** The rules of the catching game, in a field one wide and one high. */
private class CatchField {
    var antenna = 0.5f
    var score = 0
    var lives = START_LIVES
    val packets = mutableListOf<Packet>()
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
                when (packet.kind) {
                    Falling.MESSAGE -> score++
                    Falling.SOS -> score += SOS_POINTS
                    Falling.NOISE -> lives--
                }
                all.remove()
            } else if (packet.y > 1f) {
                // An SOS must not be let through.
                if (packet.kind == Falling.SOS) lives--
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
private const val MAX_FRAME = 0.05f
private const val NANOS = 1_000_000_000f

@Composable
internal fun PacketCatcher(onScore: (Int) -> Unit) {
    var field by remember { mutableStateOf(CatchField()) }
    var frame by remember { mutableIntStateOf(0) }
    var antenna by remember { mutableFloatStateOf(field.antenna) }
    val focus = remember { FocusRequester() }
    val measurer = rememberTextMeasurer()
    val logo = rememberVectorPainter(vectorResource(Res.drawable.ic_meshtastic))
    val colors = MaterialTheme.colorScheme
    fun move(x: Float) {
        field.move(x)
        antenna = field.antenna
    }
    LaunchedEffect(field) {
        focus.requestFocus()
        var last = withFrameNanos { it }
        while (field.lives > 0) {
            val now = withFrameNanos { it }
            field.step(((now - last) / NANOS).coerceAtMost(MAX_FRAME))
            last = now
            frame++
        }
        onScore(field.score)
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        // Reading the frame counter here redraws the numbers together with the field.
        Text(stringResource(Res.string.game_score_lives, field.score + 0 * frame, field.lives.coerceAtLeast(0)))
        if (field.lives <= 0) {
            Text(stringResource(Res.string.game_over), style = MaterialTheme.typography.titleLarge)
            Button(onClick = { field = CatchField() }) { Text(stringResource(Res.string.game_again)) }
        }
        Canvas(
            Modifier.weight(1f, fill = false)
                .aspectRatio(FIELD_RATIO, matchHeightConstraintsFirst = true)
                .fillMaxWidth()
                .clipToBounds()
                .focusRequester(focus)
                .onKeyEvent { event ->
                    val step =
                        when (event.key) {
                            Key.DirectionLeft -> -KEY_STEP
                            Key.DirectionRight -> KEY_STEP
                            else -> return@onKeyEvent false
                        }
                    if (event.type == KeyEventType.KeyDown) move(field.antenna + step)
                    true
                }
                .focusable()
                .pointerInput(field) { detectTapGestures { move(it.x / size.width) } }
                .pointerInput(field) { detectDragGestures { change, _ -> move(change.position.x / size.width) } },
        ) {
            if (frame < 0) return@Canvas
            drawRect(colors.surfaceContainer)
            for (packet in field.packets) {
                val at = Offset(packet.x * size.width, packet.y * size.height)
                when (packet.kind) {
                    Falling.MESSAGE -> envelope(at, colors.primary, colors.onPrimary)
                    Falling.NOISE -> noise(at, colors.outline)
                    Falling.SOS -> {
                        drawCircle(colors.error, radius = size.width * SOS_RADIUS, center = at)
                        val label =
                            measurer.measure("SOS", TextStyle(colors.onError, 12.sp, FontWeight.Bold))
                        drawText(label, topLeft = at - Offset(label.size.width / 2f, label.size.height / 2f))
                    }
                }
            }
            // The antenna is our logo over a bar as wide as it catches.
            val width = CatchField.HALF_ANTENNA * 2 * size.width
            val left = antenna * size.width - width / 2
            val top = CatchField.CATCH_Y * size.height
            drawRoundRect(
                colors.primary,
                topLeft = Offset(left, top),
                size = Size(width, size.height * BAR_HEIGHT),
                cornerRadius = CornerRadius(size.height * BAR_HEIGHT),
            )
            val logoSize = width * LOGO_PART
            translate(antenna * size.width - logoSize / 2, top + size.height * BAR_HEIGHT) {
                with(logo) { draw(Size(logoSize, logoSize), colorFilter = ColorFilter.tint(colors.onSurface)) }
            }
        }
    }
}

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
