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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.Stroke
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_best
import org.meshtastic.core.resources.game_legend_receiver
import org.meshtastic.core.resources.game_legend_sender
import org.meshtastic.core.resources.game_link_clear
import org.meshtastic.core.resources.game_link_level
import org.meshtastic.core.resources.game_link_next
import org.meshtastic.core.resources.game_link_previous
import org.meshtastic.core.resources.game_link_relays
import org.meshtastic.core.resources.game_link_won
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.ButtonRow
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.SideMotion
import org.meshtastic.core.ui.component.popIn
import org.meshtastic.core.ui.util.LocalTvMode
import kotlin.math.sin
import kotlin.random.Random

/** Place relays so that the message gets from A to B past the mountains. [solved] levels open the next ones. */
@Composable
@Suppress("CyclomaticComplexMethod", "LambdaParameterInRestartableEffect", "LongMethod", "ParameterNaming")
internal fun RelayPuzzle(solved: Int, onSolved: (Int) -> Unit) {
    var number by remember { mutableIntStateOf(solved.coerceAtMost(RelayLevels.lastIndex)) }
    // Progress deleted: back to the first level.
    LaunchedEffect(solved) { if (solved == 0) number = 0 }
    val level = RelayLevels[number]
    var relays by remember(number) { mutableStateOf(emptySet<Square>()) }
    var cursor by remember(number) { mutableStateOf(Square(level.from.x, level.from.y - 1)) }
    val reached = level.reached(relays)
    val won = level.to in reached
    val focus = remember { FocusRequester() }
    val tv = LocalTvMode.current
    val measurer = rememberTextMeasurer()
    val logo = rememberVectorPainter(vectorResource(Res.drawable.ic_meshtastic))
    val colors = MaterialTheme.colorScheme
    val sender = stringResource(Res.string.game_legend_sender)
    val receiver = stringResource(Res.string.game_legend_receiver)

    val fx = remember(number) { GameFx() }

    fun toggle(square: Square) {
        cursor = square
        if (square == level.from || square == level.to || level.isMountain(square)) return
        relays =
            if (square in relays) {
                relays - square
            } else if (relays.size < level.relays) {
                fx.burst((square.x + 0.5f) / level.columns, (square.y + 0.5f) / level.lines, colors.primary, 14)
                relays + square
            } else {
                relays
            }
    }
    // The newest one, for the touch handler that lives as long as the level.
    val touch by rememberUpdatedState { square: Square -> toggle(square) }
    var sinceFirework by remember(number) { mutableFloatStateOf(0f) }
    val clock =
        rememberGameClock(number) { seconds ->
            fx.step(seconds)
            if (won) {
                sinceFirework += seconds
                if (sinceFirework > FIREWORK_EVERY) {
                    sinceFirework = 0f
                    val color = listOf(colors.primary, colors.tertiary, colors.error).random()
                    fx.burst(Random.nextFloat(), Random.nextFloat() * 0.7f, color)
                }
            }
        }
    LaunchedEffect(number) { focus.requestFocus() }
    LaunchedEffect(won) {
        if (won) {
            fx.burst((level.to.x + 0.5f) / level.columns, (level.to.y + 0.5f) / level.lines, colors.primary, 60)
            onSolved(number + 1)
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        val record = stringResource(Res.string.game_best, solved)
        GameStat(stringResource(Res.string.game_link_level, number + 1, level.name) + "  ·  " + record)
        Text(
            Box(modifier = Modifier.popIn(won)) {
                if (won) {
                    stringResource(Res.string.game_link_won)
                } else {
                    stringResource(Res.string.game_link_relays, level.relays - relays.size)
                },
            }
            style = MaterialTheme.typography.titleMedium,
        )
        Canvas(
            Modifier.weight(1f, fill = false)
                .aspectRatio(level.columns.toFloat() / level.lines, matchHeightConstraintsFirst = true)
                .gameBoard()
                .focusRequester(focus)
                .onKeyEvent { event ->
                    val (dx, dy) =
                        when (event.key) {
                            Key.DirectionUp -> 0 to -1

                            Key.DirectionDown -> 0 to 1

                            Key.DirectionLeft -> -1 to 0

                            Key.DirectionRight -> 1 to 0

                            Key.Enter,
                            Key.DirectionCenter,
                            Key.Spacebar,
                            -> 0 to 0

                            else -> return@onKeyEvent false
                        }
                    // A remote leaves the board past its edge, to reach the buttons around it.
                    val outside = cursor.x + dx !in 0 until level.columns || cursor.y + dy !in 0 until level.lines
                    if (tv && outside) return@onKeyEvent false
                    if (event.type == KeyEventType.KeyDown) {
                        if (dx == 0 && dy == 0) {
                            toggle(cursor)
                        } else {
                            cursor =
                                Square(
                                    (cursor.x + dx).coerceIn(0, level.columns - 1),
                                    (cursor.y + dy).coerceIn(0, level.lines - 1),
                                )
                        }
                    }
                    true
                }
                .focusable()
                .pointerInput(number) {
                    boardTouch(
                        onDown = {
                            val cell = size.width.toFloat() / level.columns
                            touch(
                                Square(
                                    (it.x / cell).toInt().coerceIn(0, level.columns - 1),
                                    (it.y / cell).toInt().coerceIn(0, level.lines - 1),
                                ),
                            )
                        },
                    )
                },
        ) {
            val cell = size.width / level.columns
            fun centre(s: Square) = Offset((s.x + 0.5f) * cell, (s.y + 0.5f) * cell)
            val time = clock.value
            landscape(level.columns, level.lines)
            // Row by row from the top, so a mountain in front covers the one behind.
            for (y in 0 until level.lines) {
                for (x in 0 until level.columns) {
                    if (level.isMountain(Square(x, y))) {
                        mountain(x, y, cell, seed = number * 997 + y * 31 + x)
                    } else {
                        drawCircle(Color(0x55FFFFFF), radius = cell * 0.04f, center = centre(Square(x, y)))
                    }
                }
            }
            // The range of the radio under the cursor, so the player sees what it would cover.
            drawCircle(
                Color.White.copy(alpha = 0.45f),
                radius = cell * RELAY_REACH.toFloat(),
                center = centre(cursor),
                style = Stroke(cell * 0.05f),
            )
            val radios = relays + level.from + level.to
            for (a in radios) {
                for (b in radios) {
                    if (level.hears(a, b) && a != b) {
                        val live = a in reached && b in reached
                        drawLine(
                            if (live) Color(0xFFFFD54A) else Color(0x99FFFFFF),
                            centre(a),
                            centre(b),
                            strokeWidth = cell * 0.09f,
                        )
                        // Packets travel along the links that carry the message.
                        if (live) {
                            val at = lerp(centre(a), centre(b), (time * 0.8f + (a.x + a.y) * 0.13f) % 1f)
                            glow(at, cell * 0.35f, Color.White)
                            drawCircle(Color.White, radius = cell * 0.09f, center = at)
                        }
                    }
                }
            }
            for (radio in radios) {
                if (radio in reached) {
                    radioWaves(centre(radio), cell * 1.3f, time, colors.primary)
                    glow(centre(radio), cell * 0.8f, colors.primary)
                }
                when (radio) {
                    level.from -> sendingRadio(centre(radio), cell)
                    level.to -> receivingHouse(centre(radio), cell)
                    else -> mast(centre(radio), cell, if (radio in reached) colors.primary else Color(0xFF8A9099))
                }
            }
            // Our logo stands for a relay, the letters for the two ends.
            for (relay in relays) {
                val at = centre(relay) + Offset(0f, cell * 0.22f)
                drawCircle(Color(0xEE20262C), radius = cell * 0.2f, center = at)
                translate(at.x - cell * 0.15f, at.y - cell * 0.15f) {
                    with(logo) { draw(Size(cell * 0.3f, cell * 0.3f), colorFilter = ColorFilter.tint(Color.White)) }
                }
            }
            for (
            (square, label, badge) in
            listOf(Triple(level.from, sender, SenderColor), Triple(level.to, receiver, ReceiverColor))
            ) {
                val below = centre(square) + Offset(0f, cell * 0.55f)
                val text = measurer.measure(label, TextStyle(Color.White, 10.sp, FontWeight.Bold))
                val half = Offset(text.size.width / 2f, text.size.height / 2f)
                val at = Offset(below.x, below.y.coerceAtMost(size.height - half.y))
                val pad = cell * 0.08f
                drawRoundRect(
                    badge,
                    topLeft = at - half - Offset(pad, 0f),
                    size = Size(text.size.width + pad * 2, text.size.height.toFloat()),
                    cornerRadius = CornerRadius(cell * 0.12f),
                )
                drawText(text, topLeft = at - half)
            }
            drawRect(
                colors.primary,
                topLeft = Offset(cursor.x * cell, cursor.y * cell),
                size = Size(cell, cell),
                style = Stroke(cell * 0.06f),
                alpha = 0.6f + 0.4f * sin(time * 5),
            )
            with(fx) { draw(measurer) }
        }
        ButtonRow {
            SideMotion(visible = number > 0) {
                if (number > 0) {
                    OutlinedButton(onClick = { number-- }) { Text(stringResource(Res.string.game_link_previous)) }
                }
            }
            OutlinedButton(onClick = { relays = emptySet() }) { Text(stringResource(Res.string.game_link_clear)) }
            if (number < RelayLevels.lastIndex) {
                Button(onClick = { number++ }, enabled = won || number < solved) {
                    Text(stringResource(Res.string.game_link_next))
                }
            }
        }
    }
}

private const val FIREWORK_EVERY = 0.45f
