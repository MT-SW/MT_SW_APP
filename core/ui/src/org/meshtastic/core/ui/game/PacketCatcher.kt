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

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ColorScheme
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_best
import org.meshtastic.core.resources.game_halt
import org.meshtastic.core.resources.game_run
import org.meshtastic.core.resources.game_score
import org.meshtastic.core.resources.game_score_lives
import org.meshtastic.core.resources.tv_game_hint
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.util.LocalTvMode
import kotlin.math.abs
import kotlin.math.sin
import kotlin.random.Random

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
            val kind =
                if (roll < SOS_SHARE) {
                    Falling.SOS
                } else if (roll < NOISE_SHARE) {
                    Falling.NOISE
                } else {
                    Falling.MESSAGE
                }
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
        private const val START_SPEED = 0.18f
        private const val SPEED_PER_POINT = 0.006f
        private const val SPACING = 0.24f
        private const val SOS_SHARE = 0.08f
        private const val NOISE_SHARE = 0.34f
        private const val SOS_POINTS = 3
    }
}

/** How much of the field's width the antenna covers in a second while an arrow is held. */
private const val MOVE_SPEED = 1.3f

/** How far one tap of an arrow moves the antenna. */
private const val TAP_STEP = 0.06f

@Composable
@Suppress("LongMethod")
internal fun PacketCatcher(best: Int, onScore: (Int) -> Unit) {
    var field by remember { mutableStateOf(CatchField()) }
    val fx = remember(field) { GameFx() }
    var score by remember(field) { mutableIntStateOf(0) }
    var lives by remember(field) { mutableIntStateOf(CatchField.START_LIVES) }
    var shown by remember(field) { mutableFloatStateOf(field.antenna) }
    // Nothing falls until Start, and Stop holds everything where it is.
    var running by remember(field) { mutableStateOf(false) }
    val focus = remember { FocusRequester() }
    val tv = LocalTvMode.current
    var boardFocused by remember { mutableStateOf(false) }
    val measurer = rememberTextMeasurer()
    val colors = MaterialTheme.colorScheme
    var keyLeft by remember { mutableStateOf(false) }
    var keyRight by remember { mutableStateOf(false) }
    var buttonLeft by remember { mutableStateOf(false) }
    var buttonRight by remember { mutableStateOf(false) }
    val clock =
        rememberGameClock(field) { seconds ->
            val alive = field.lives > 0
            // Held arrows move the antenna steadily, from the keyboard, a remote or the buttons under the board.
            val push = (if (keyRight || buttonRight) 1 else 0) - (if (keyLeft || buttonLeft) 1 else 0)
            if (running && push != 0) field.move(field.antenna + push * MOVE_SPEED * seconds)
            if (running) field.step(seconds)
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
            if (running) fx.step(seconds)
            // The antenna glides to where the finger is instead of jumping there.
            shown += (field.antenna - shown) * (seconds * GLIDE).coerceAtMost(1f)
            score = field.score
            lives = field.lives.coerceAtLeast(0)
            if (alive && field.lives <= 0) onScore(field.score)
        }
    LaunchedEffect(field) { focus.requestFocus() }
    // The keys are taken by the whole game, so they keep working after a button under the board was pressed.
    Column(
        modifier =
        Modifier.focusRequester(focus)
            .onFocusChanged { boardFocused = it.isFocused }
            .onPreviewKeyEvent { event ->
                val down = event.type == KeyEventType.KeyDown
                if (tv) {
                    // A remote: OK starts and stops; while the game stands, the arrows leave the board for its
                    // buttons.
                    if (boardFocused && event.key.isRemoteOk()) {
                        if (down && lives > 0) running = !running
                        return@onPreviewKeyEvent true
                    }
                    if (!running || lives <= 0) return@onPreviewKeyEvent false
                }
                when (event.key) {
                    Key.DirectionLeft,
                    Key.A,
                    -> keyLeft = down

                    Key.DirectionRight,
                    Key.D,
                    -> keyRight = down

                    Key.Spacebar -> if (down) running = !running

                    else -> return@onPreviewKeyEvent false
                }
                true
            }
            .focusable()
            .pointerInput(focus) { detectTapGestures(onPress = { focus.requestFocus() }) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        val record = stringResource(Res.string.game_best, maxOf(best, score))
        GameStat(stringResource(Res.string.game_score_lives, score, lives) + "  ·  " + record)
        if (tv) Text(stringResource(Res.string.tv_game_hint), style = MaterialTheme.typography.bodySmall)
        Box(Modifier.weight(1f, fill = false), contentAlignment = Alignment.Center) {
            Canvas(
                Modifier.aspectRatio(FIELD_RATIO, matchHeightConstraintsFirst = true)
                    .fillMaxWidth()
                    .gameBoard()
                    .pointerInput(field) {
                        val follow = { at: Offset -> field.move(at.x / size.width) }
                        boardTouch(onDown = follow, onMove = follow)
                    },
            ) {
                val time = clock.value
                val shake = fx.shake(size.width)
                nightSky(time)
                translate(shake.x, shake.y) {
                    for (packet in field.packets) {
                        falling(packet, time, measurer, colors)
                    }
                    receiver(shown, time, colors)
                    with(fx) { draw(measurer) }
                }
            }
            FadeMotion(visible = lives <= 0) {
                GameOverCard(stringResource(Res.string.game_score, score), onAgain = { field = CatchField() })
            }
        }
        Row(
            modifier = Modifier.widthIn(max = GameButtonsWidth).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            // A short tap still moves a little; holding it moves on.
            val nudge = { way: Int -> if (running) field.move(field.antenna + way * TAP_STEP) }
            GameButton(onPress = { nudge(-1) }, onHold = { buttonLeft = it }) { Text("←", fontSize = 22.sp) }
            GameButton(onPress = { running = !running }, main = true, enabled = lives > 0) {
                Text(stringResource(if (running) Res.string.game_halt else Res.string.game_run))
            }
            GameButton(onPress = { nudge(1) }, onHold = { buttonRight = it }) { Text("→", fontSize = 22.sp) }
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
        Falling.MESSAGE -> rotate(sin(time * 3 + packet.x * PULSE) * 9f, at) { envelope(at, color) }

        Falling.NOISE -> stormCloud(at, time + packet.x * PULSE)

        Falling.SOS -> {
            drawCircle(color, radius = size.width * SOS_RADIUS * beat, center = at)
            drawCircle(Color.White, size.width * SOS_RADIUS * beat, at, style = Stroke(size.width * 0.008f))
            val label = measurer.measure("SOS", TextStyle(Color.White, 12.sp, FontWeight.Bold))
            drawText(label, topLeft = at - Offset(label.size.width / 2f, label.size.height / 2f))
        }
    }
}

/** A radio lying flat, as wide as it catches: what falls onto it is received. */
private fun DrawScope.receiver(x: Float, time: Float, colors: ColorScheme) {
    val width = CatchField.HALF_ANTENNA * 2 * size.width
    val height = width * 0.46f
    val top = CatchField.CATCH_Y * size.height
    val left = x * size.width - width / 2
    val middle = Offset(x * size.width, top)
    radioWaves(middle, width, time, colors.primary)
    glow(middle + Offset(0f, height / 2), width * 0.85f, colors.primary)
    // The antenna on its side.
    val stub = Offset(left + width * 0.9f, top)
    drawLine(Color(0xFF20242F), stub, stub - Offset(0f, height * 0.75f), width * 0.07f, StrokeCap.Round)
    drawCircle(Color(0xFFE5484D), width * 0.04f, stub - Offset(0f, height * 0.75f))
    val corner = CornerRadius(height * 0.24f)
    drawRoundRect(
        Brush.verticalGradient(listOf(Color(0xFFFFB347), Color(0xFFE0701B)), top, top + height),
        Offset(left, top),
        Size(width, height),
        corner,
    )
    drawRoundRect(Color(0xFFFFE3B8), Offset(left, top), Size(width, height), corner, style = Stroke(width * 0.025f))
    // The screen with the signal bars.
    val screen = Offset(left + width * 0.09f, top + height * 0.2f)
    drawRoundRect(Color(0xFF0E2A22), screen, Size(width * 0.55f, height * 0.6f), CornerRadius(height * 0.08f))
    val lit = (time * 5).toInt() % (BARS + 1)
    repeat(BARS) { i ->
        val tall = height * (0.14f + 0.09f * i)
        drawRect(
            if (i < lit) Color(0xFF7CF7B0) else Color(0xFF2F6B50),
            screen + Offset(width * (0.07f + 0.11f * i), height * 0.52f - tall),
            Size(width * 0.07f, tall),
        )
    }
    for (row in 0..1) {
        drawCircle(Color(0xFF3A2410), width * 0.045f, Offset(left + width * 0.8f, top + height * (0.33f + 0.34f * row)))
    }
}

private const val GLIDE = 18f
private const val TRAIL = 0.13f
private const val PULSE = 7f
private const val GLOW = 0.11f

private const val FIELD_RATIO = 0.7f
private const val SOS_RADIUS = 0.055f
private const val BARS = 4

/** A paper envelope with a seal in the colour of the theme. */
internal fun DrawScope.envelope(at: Offset, seal: Color) {
    val w = size.width * 0.12f
    val h = w * 0.68f
    val topLeft = at - Offset(w / 2, h / 2)
    val line = Color(0xFF8C93A8)
    drawRoundRect(Color(0xFFF7F4E8), topLeft, Size(w, h), CornerRadius(h * 0.12f))
    drawLine(line, topLeft, at + Offset(0f, h * 0.05f), strokeWidth = h * 0.06f)
    drawLine(line, topLeft + Offset(w, 0f), at + Offset(0f, h * 0.05f), strokeWidth = h * 0.06f)
    drawLine(line, topLeft + Offset(0f, h), at + Offset(-w * 0.14f, 0f), strokeWidth = h * 0.04f)
    drawLine(line, topLeft + Offset(w, h), at + Offset(w * 0.14f, 0f), strokeWidth = h * 0.04f)
    drawCircle(seal, radius = h * 0.17f, center = at + Offset(0f, h * 0.07f))
}

/** Noise on the air: a dark cloud that now and then strikes. */
internal fun DrawScope.stormCloud(at: Offset, time: Float) {
    val r = size.width * 0.038f
    val dark = Color(0xFF59607A)
    val light = Color(0xFF747C99)
    drawCircle(dark, r, at + Offset(-r * 0.9f, r * 0.15f))
    drawCircle(dark, r * 0.9f, at + Offset(r, r * 0.2f))
    drawCircle(light, r * 1.25f, at + Offset(0f, -r * 0.3f))
    if (sin(time * 6) > 0.2f) {
        val bolt =
            Path().apply {
                moveTo(at.x + r * 0.2f, at.y + r * 0.4f)
                lineTo(at.x - r * 0.45f, at.y + r * 1.6f)
                lineTo(at.x, at.y + r * 1.5f)
                lineTo(at.x - r * 0.3f, at.y + r * 2.6f)
                lineTo(at.x + r * 0.65f, at.y + r * 1.15f)
                lineTo(at.x + r * 0.15f, at.y + r * 1.2f)
                close()
            }
        drawPath(bolt, Color(0xFFFFE259))
    }
}
