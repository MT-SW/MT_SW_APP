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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.random.Random
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_again
import org.meshtastic.core.resources.game_over
import org.meshtastic.core.resources.game_score
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.ui.component.Button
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
        val head = body.first() + heading
        val grows = head == food
        val rest = if (grows) body else body.dropLast(1)
        if (head.x !in 0 until COLUMNS || head.y !in 0 until ROWS || head in rest) {
            over = true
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
    var tick by remember { mutableIntStateOf(0) }
    val focus = remember { FocusRequester() }
    val logo = rememberVectorPainter(vectorResource(Res.drawable.ic_meshtastic))
    val colors = MaterialTheme.colorScheme
    LaunchedEffect(snake) {
        focus.requestFocus()
        while (!snake.over) {
            delay((SLOWEST_MS - snake.score * SPEED_UP_MS).coerceAtLeast(FASTEST_MS))
            snake.step()
            tick++
        }
        onScore(snake.score)
    }
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(stringResource(Res.string.game_score, snake.score + 0 * tick))
        if (snake.over) {
            Text(stringResource(Res.string.game_over), style = MaterialTheme.typography.titleLarge)
            Button(onClick = { snake = Snake() }) { Text(stringResource(Res.string.game_again)) }
        }
        Canvas(
            Modifier.weight(1f, fill = false)
                .aspectRatio(COLUMNS.toFloat() / ROWS, matchHeightConstraintsFirst = true)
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
            if (tick < 0) return@Canvas
            drawRect(colors.surfaceContainer)
            val cell = size.width / COLUMNS
            fun centre(c: Cell) = Offset((c.x + 0.5f) * cell, (c.y + 0.5f) * cell)
            val body = snake.body
            for (i in 1 until body.size) {
                drawLine(colors.primary, centre(body[i - 1]), centre(body[i]), strokeWidth = cell * 0.2f)
            }
            for (i in body.indices.reversed()) {
                drawCircle(colors.primary, radius = cell * (if (i == 0) 0.48f else 0.34f), center = centre(body[i]))
            }
            drawCircle(colors.tertiary, radius = cell * 0.38f, center = centre(snake.food))
            drawCircle(colors.surface, radius = cell * 0.18f, center = centre(snake.food))
            // The head carries our logo.
            translate(body.first().x * cell + cell * 0.1f, body.first().y * cell + cell * 0.1f) {
                with(logo) {
                    draw(Size(cell * 0.8f, cell * 0.8f), colorFilter = ColorFilter.tint(colors.onPrimary))
                }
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
