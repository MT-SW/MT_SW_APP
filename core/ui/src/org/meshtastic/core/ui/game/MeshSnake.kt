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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp as lerpColor
import androidx.compose.ui.graphics.vector.VectorPainter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.math.sin
import kotlin.random.Random
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_score
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.ui.component.OutlinedButton

private const val COLUMNS = 13
private const val ROWS = 17
private const val SLOWEST_MS = 260L
private const val FASTEST_MS = 110L
private const val SPEED_UP_MS = 5L

private data class Cell(val x: Int, val y: Int) {
    operator fun plus(other: Cell) = Cell(x + other.x, y + other.y)
}

private val Up = Cell(0, -1)
private val Down = Cell(0, 1)
private val Left = Cell(-1, 0)
private val Right = Cell(1, 0)

/** The chain of nodes: it grows by every node it reaches and breaks on a wall or on itself. */
private class Snake {
    var body = listOf(Cell(COLUMNS / 2, ROWS / 2))
        private set

    /** Where the parts were before the last step, to glide between the two. */
    var before = body
        private set

    var food = free()
        private set

    var over = false
        private set

    private var heading = Up
    private var next = Up

    val score: Int
        get() = body.size - 1

    fun turn(to: Cell) {
        // Straight back into itself is not a turn.
        if (body.size == 1 || to + heading != Cell(0, 0)) next = to
    }

    fun step() {
        if (over) return
        heading = next
        before = body
        val head = body.first() + heading
        val grows = head == food
        val rest = if (grows) body else body.dropLast(1)
        if (head.x !in 0 until COLUMNS || head.y !in 0 until ROWS || head in rest) {
            over = true
            before = body
            return
        }
        body = listOf(head) + rest
        if (grows) food = free()
    }

    private fun free(): Cell {
        val taken = body.toSet()
        val all = (0 until COLUMNS * ROWS).map { Cell(it % COLUMNS, it / COLUMNS) }.filterNot { it in taken }
        return if (all.isEmpty()) Cell(0, 0) else all[Random.nextInt(all.size)]
    }
}

@Composable
internal fun MeshSnake(onScore: (Int) -> Unit) {
    var snake by remember { mutableStateOf(Snake()) }
    val fx = remember(snake) { GameFx() }
    var score by remember(snake) { mutableIntStateOf(0) }
    var over by remember(snake) { mutableStateOf(false) }
    var since by remember(snake) { mutableFloatStateOf(0f) }
    var part by remember(snake) { mutableFloatStateOf(1f) }
    val focus = remember { FocusRequester() }
    val measurer = rememberTextMeasurer()
    val logo = rememberVectorPainter(vectorResource(Res.drawable.ic_meshtastic))
    val colors = MaterialTheme.colorScheme
    val clock =
        rememberGameClock(snake) { seconds ->
            fx.step(seconds)
            if (snake.over) return@rememberGameClock
            val wait = (SLOWEST_MS - snake.score * SPEED_UP_MS).coerceAtLeast(FASTEST_MS) / MILLIS
            since += seconds
            if (since >= wait) {
                since = 0f
                val food = snake.food
                val had = snake.score
                snake.step()
                if (snake.score > had) {
                    val x = (food.x + 0.5f) / COLUMNS
                    val y = (food.y + 0.5f) / ROWS
                    fx.burst(x, y, colors.tertiary)
                    fx.popup(x, y, "+1", colors.tertiary)
                }
                if (snake.over) {
                    val head = snake.body.first()
                    fx.burst((head.x + 0.5f) / COLUMNS, (head.y + 0.5f) / ROWS, colors.error)
                    fx.hit(colors.error)
                    onScore(snake.score)
                }
            }
            part = if (snake.over) 1f else (since / wait).coerceIn(0f, 1f)
            score = snake.score
            over = snake.over
        }
    LaunchedEffect(snake) { focus.requestFocus() }
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        GameStat(stringResource(Res.string.game_score, score))
        Box(Modifier.weight(1f, fill = false), contentAlignment = Alignment.Center) {
            Canvas(
                Modifier.aspectRatio(COLUMNS.toFloat() / ROWS, matchHeightConstraintsFirst = true)
                    .gameBoard()
                    .focusRequester(focus)
                    .onKeyEvent { event ->
                        val to =
                            when (event.key) {
                                Key.DirectionUp -> Up
                                Key.DirectionDown -> Down
                                Key.DirectionLeft -> Left
                                Key.DirectionRight -> Right
                                else -> return@onKeyEvent false
                            }
                        if (event.type == KeyEventType.KeyDown) snake.turn(to)
                        true
                    }
                    .focusable()
                    .pointerInput(snake) {
                        detectDragGestures { _, drag ->
                            if (abs(drag.x) > abs(drag.y)) {
                                snake.turn(if (drag.x > 0) Right else Left)
                            } else {
                                snake.turn(if (drag.y > 0) Down else Up)
                            }
                        }
                    },
            ) {
                val time = clock.value
                val shake = fx.shake(size.width)
                backdrop(time, colors.onSurface)
                translate(shake.x, shake.y) {
                    board(snake, part, time, colors, logo)
                    with(fx) { draw(measurer) }
                }
            }
            if (over) {
                GameOverCard(stringResource(Res.string.game_score, score), onAgain = { snake = Snake() })
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { snake.turn(Left) }) { Text("←") }
            OutlinedButton(onClick = { snake.turn(Up) }) { Text("↑") }
            OutlinedButton(onClick = { snake.turn(Down) }) { Text("↓") }
            OutlinedButton(onClick = { snake.turn(Right) }) { Text("→") }
        }
    }
}

private fun DrawScope.board(snake: Snake, part: Float, time: Float, colors: ColorScheme, logo: VectorPainter) {
    val cell = size.width / COLUMNS
    fun centre(c: Cell) = Offset((c.x + 0.5f) * cell, (c.y + 0.5f) * cell)
    for (i in 0 until COLUMNS * ROWS) {
        drawCircle(colors.outlineVariant, radius = cell * 0.04f, center = centre(Cell(i % COLUMNS, i / COLUMNS)))
    }
    val food = centre(snake.food)
    val beat = 1f + 0.15f * sin(time * 6)
    radioWaves(food, cell * 1.8f, time, colors.tertiary)
    glow(food, cell * 1.2f * beat, colors.tertiary)
    drawCircle(colors.tertiary, radius = cell * 0.38f * beat, center = food)
    drawCircle(colors.onTertiary, radius = cell * 0.16f, center = food)

    val points =
        snake.body.mapIndexed { i, to ->
            val from = snake.before.getOrElse(i) { to }
            lerp(centre(from), centre(to), part)
        }
    fun shade(i: Int) = lerpColor(colors.primary, colors.tertiary, i / points.size.toFloat())
    for (i in points.lastIndex downTo 1) {
        glow(points[i], cell * 0.75f, shade(i))
        drawLine(shade(i), points[i - 1], points[i], strokeWidth = cell * 0.34f, cap = StrokeCap.Round)
        drawCircle(shade(i), radius = cell * 0.34f, center = points[i])
        drawCircle(colors.onPrimary.copy(alpha = 0.45f), radius = cell * 0.11f, center = points[i])
    }
    // A packet running down the links, from the head to the tail.
    if (points.size > 1) {
        val run = (time * PACKET_SPEED) % (points.size - 1)
        val i = run.toInt()
        val at = lerp(points[i], points[i + 1], run - i)
        glow(at, cell * 0.6f, colors.onSurface)
        drawCircle(colors.onSurface, radius = cell * 0.12f, center = at)
    }
    val head = points.first()
    glow(head, cell * 1.3f, colors.primary)
    drawCircle(colors.primary, radius = cell * 0.52f, center = head)
    translate(head.x - cell * 0.4f, head.y - cell * 0.4f) {
        with(logo) { draw(Size(cell * 0.8f, cell * 0.8f), colorFilter = ColorFilter.tint(colors.onPrimary)) }
    }
}

private const val MILLIS = 1000f
private const val PACKET_SPEED = 9f
