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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.lerp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.vector.VectorPainter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_best
import org.meshtastic.core.resources.game_halt
import org.meshtastic.core.resources.game_run
import org.meshtastic.core.resources.game_score
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.resources.tv_game_hint
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.util.LocalTvMode
import kotlin.math.abs
import kotlin.math.sin
import kotlin.random.Random
import androidx.compose.ui.graphics.lerp as lerpColor

private const val COLUMNS = 13
private const val ROWS = 17
private const val SLOWEST_MS = 260L
private const val FASTEST_MS = 110L
private const val SPEED_UP_MS = 5L
private const val MAX_TURNS = 3
private const val SWIPE_DP = 12
private const val ARROW_DP = 48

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

    /** Turns pressed faster than the snake steps wait their turn, instead of the last one winning. */
    private val turns = ArrayDeque<Cell>()

    val score: Int
        get() = body.size - 1

    fun turn(to: Cell) {
        val last = turns.lastOrNull() ?: heading
        // Straight back into itself is not a turn.
        if (turns.size < MAX_TURNS && to != last && (body.size == 1 || to + last != Cell(0, 0))) turns.addLast(to)
    }

    fun step() {
        if (over) return
        heading = turns.removeFirstOrNull() ?: heading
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
@Suppress("LongMethod")
internal fun MeshSnake(best: Int, onScore: (Int) -> Unit) {
    var snake by remember { mutableStateOf(Snake()) }
    val fx = remember(snake) { GameFx() }
    var score by remember(snake) { mutableIntStateOf(0) }
    var over by remember(snake) { mutableStateOf(false) }
    var since by remember(snake) { mutableFloatStateOf(0f) }
    var part by remember(snake) { mutableFloatStateOf(1f) }
    // Nothing moves until Start, and Stop holds it: time to read how to play.
    var running by remember(snake) { mutableStateOf(false) }
    val focus = remember { FocusRequester() }
    val tv = LocalTvMode.current
    var boardFocused by remember { mutableStateOf(false) }
    val measurer = rememberTextMeasurer()
    val logo = rememberVectorPainter(vectorResource(Res.drawable.ic_meshtastic))
    val colors = MaterialTheme.colorScheme
    val clock =
        rememberGameClock(snake) { seconds ->
            fx.step(seconds)
            if (snake.over || !running) return@rememberGameClock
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
    // The keys are taken by the whole game, so they keep working after a button under the board was pressed.
    Column(
        modifier =
        Modifier.focusRequester(focus)
            .onFocusChanged { boardFocused = it.isFocused }
            .onPreviewKeyEvent { event ->
                if (tv) {
                    // A remote: OK starts and stops; while the game stands, the arrows leave the board for its
                    // buttons.
                    if (boardFocused && event.key.isRemoteOk()) {
                        if (event.type == KeyEventType.KeyDown && !over) running = !running
                        return@onPreviewKeyEvent true
                    }
                    if (!running || over) return@onPreviewKeyEvent false
                }
                if (event.key == Key.Spacebar) {
                    if (event.type == KeyEventType.KeyDown) running = !running
                    return@onPreviewKeyEvent true
                }
                val to =
                    when (event.key) {
                        Key.DirectionUp,
                        Key.W,
                        -> Up

                        Key.DirectionDown,
                        Key.S,
                        -> Down

                        Key.DirectionLeft,
                        Key.A,
                        -> Left

                        Key.DirectionRight,
                        Key.D,
                        -> Right

                        else -> return@onPreviewKeyEvent false
                    }
                if (event.type == KeyEventType.KeyDown) snake.turn(to)
                true
            }
            .focusable()
            .pointerInput(focus) { detectTapGestures(onPress = { focus.requestFocus() }) },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        val record = stringResource(Res.string.game_best, maxOf(best, score))
        GameStat(stringResource(Res.string.game_score, score) + "  ·  " + record)
        if (tv) Text(stringResource(Res.string.tv_game_hint), style = MaterialTheme.typography.bodySmall)
        Box(Modifier.weight(1f, fill = false), contentAlignment = Alignment.Center) {
            Canvas(
                Modifier.aspectRatio(COLUMNS.toFloat() / ROWS, matchHeightConstraintsFirst = true)
                    .gameBoard()
                    .pointerInput(snake) {
                        // A turn as soon as the finger has gone a little way, then from there again.
                        val step = SWIPE_DP.dp.toPx()
                        var from = Offset.Zero
                        boardTouch(onDown = { from = it }) { at ->
                            val way = at - from
                            if (maxOf(abs(way.x), abs(way.y)) >= step) {
                                if (abs(way.x) > abs(way.y)) {
                                    snake.turn(if (way.x > 0) Right else Left)
                                } else {
                                    snake.turn(if (way.y > 0) Down else Up)
                                }
                                from = at
                            }
                        }
                    },
            ) {
                val time = clock.value
                val shake = fx.shake(size.width)
                circuitBoard(COLUMNS, ROWS, time)
                translate(shake.x, shake.y) {
                    board(snake, part, time, colors, logo)
                    with(fx) { draw(measurer) }
                }
            }
            FadeMotion(visible = over) {
                GameOverCard(stringResource(Res.string.game_score, score), onAgain = { snake = Snake() })
            }
        }
        // The outer arrows at the edges, the rest evenly between them; narrow, so the gaps stay on a small phone too.
        Row(
            modifier = Modifier.widthIn(max = GameButtonsWidth).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            val narrow = Modifier.width(ARROW_DP.dp)
            val none = PaddingValues(0.dp)
            GameButton(onPress = { snake.turn(Left) }, modifier = narrow, contentPadding = none) { Text("←") }
            GameButton(onPress = { snake.turn(Up) }, modifier = narrow, contentPadding = none) { Text("↑") }
            // Start and Stop in the middle: two arrows for each thumb.
            GameButton(
                onPress = { running = !running },
                main = true,
                enabled = !over,
                contentPadding = PaddingValues(horizontal = 16.dp),
            ) {
                Text(stringResource(if (running) Res.string.game_halt else Res.string.game_run))
            }
            GameButton(onPress = { snake.turn(Down) }, modifier = narrow, contentPadding = none) { Text("↓") }
            GameButton(onPress = { snake.turn(Right) }, modifier = narrow, contentPadding = none) { Text("→") }
        }
    }
}

private fun DrawScope.board(snake: Snake, part: Float, time: Float, colors: ColorScheme, logo: VectorPainter) {
    val cell = size.width / COLUMNS
    fun centre(c: Cell) = Offset((c.x + 0.5f) * cell, (c.y + 0.5f) * cell)
    val food = centre(snake.food)
    val beat = 1f + 0.15f * sin(time * 6)
    radioWaves(food, cell * 1.8f, time, colors.tertiary)
    glow(food, cell * 1.2f * beat, colors.tertiary)
    radioModule(food, cell * beat, time)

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
        glow(at, cell * 0.6f, Color.White)
        drawCircle(Color.White, radius = cell * 0.12f, center = at)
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
