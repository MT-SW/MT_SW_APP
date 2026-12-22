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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_how_catch_1
import org.meshtastic.core.resources.game_how_catch_2
import org.meshtastic.core.resources.game_how_catch_3
import org.meshtastic.core.resources.game_how_link_1
import org.meshtastic.core.resources.game_how_link_2
import org.meshtastic.core.resources.game_how_link_3
import org.meshtastic.core.resources.game_how_snake_1
import org.meshtastic.core.resources.game_how_snake_2
import org.meshtastic.core.resources.game_how_snake_3
import org.meshtastic.core.resources.game_how_title
import org.meshtastic.core.resources.game_legend_catch_message
import org.meshtastic.core.resources.game_legend_catch_move
import org.meshtastic.core.resources.game_legend_catch_noise
import org.meshtastic.core.resources.game_legend_catch_sos
import org.meshtastic.core.resources.game_legend_link_mountain
import org.meshtastic.core.resources.game_legend_link_path
import org.meshtastic.core.resources.game_legend_link_receiver
import org.meshtastic.core.resources.game_legend_link_relay
import org.meshtastic.core.resources.game_legend_link_sender
import org.meshtastic.core.resources.game_legend_snake_chain
import org.meshtastic.core.resources.game_legend_snake_crash
import org.meshtastic.core.resources.game_legend_snake_module
import org.meshtastic.core.resources.game_legend_snake_turn
import org.meshtastic.core.resources.game_legend_title
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.verticalScrollWithBar

/** One line of a legend: the thing as it looks on the board and what it means. */
private class Entry(val text: StringResource, val picture: DrawScope.() -> Unit)

/** How much of the board's width the pictures were drawn for, so they fill a small square. */
private const val ZOOM = 6.5f

/** What is what on the board, next to the game so nobody has to open the description. */
@Composable
@Suppress("LongMethod")
internal fun GameLegend(game: MtswGame, modifier: Modifier = Modifier, scrolls: Boolean = true) {
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val ink = MaterialTheme.colorScheme.onSurface
    val entries =
        when (game) {
            MtswGame.CATCH ->
                listOf(
                    Entry(Res.string.game_legend_catch_message) { scale(ZOOM) { envelope(center, primary) } },
                    Entry(Res.string.game_legend_catch_sos) { drawCircle(Color(0xFFD93025), size.width * 0.45f) },
                    Entry(Res.string.game_legend_catch_noise) { scale(ZOOM) { stormCloud(center, 1f) } },
                    Entry(Res.string.game_legend_catch_move) { arrows(ink) },
                )

            MtswGame.SNAKE ->
                listOf(
                    Entry(Res.string.game_legend_snake_module) { radioModule(center, size.width * 1.2f, 0f) },
                    Entry(Res.string.game_legend_snake_chain) {
                        val y = size.height / 2
                        drawLine(
                            tertiary,
                            Offset(size.width * 0.2f, y),
                            Offset(size.width * 0.8f, y),
                            size.width * 0.14f,
                        )
                        drawCircle(primary, size.width * 0.22f, Offset(size.width * 0.2f, y))
                        drawCircle(tertiary, size.width * 0.16f, Offset(size.width * 0.8f, y))
                    },
                    Entry(Res.string.game_legend_snake_crash) { cross(Color(0xFFD93025)) },
                    Entry(Res.string.game_legend_snake_turn) { arrows(ink) },
                )

            MtswGame.LINK ->
                listOf(
                    Entry(Res.string.game_legend_link_sender) { sendingRadio(center, size.width * 1.05f) },
                    Entry(Res.string.game_legend_link_receiver) { receivingHouse(center, size.width * 1.05f) },
                    Entry(Res.string.game_legend_link_relay) { mastBadge(primary) },
                    Entry(Res.string.game_legend_link_mountain) { mountain(0, 0, size.width, seed = 3) },
                    Entry(Res.string.game_legend_link_path) {
                        val y = size.height / 2
                        drawLine(
                            Color(0xFFFFD54A),
                            Offset(0f, y),
                            Offset(size.width, y),
                            size.width * 0.14f,
                            StrokeCap.Round,
                        )
                    },
                )
        }
    val steps =
        when (game) {
            MtswGame.CATCH ->
                listOf(Res.string.game_how_catch_1, Res.string.game_how_catch_2, Res.string.game_how_catch_3)

            MtswGame.SNAKE ->
                listOf(Res.string.game_how_snake_1, Res.string.game_how_snake_2, Res.string.game_how_snake_3)

            MtswGame.LINK -> listOf(Res.string.game_how_link_1, Res.string.game_how_link_2, Res.string.game_how_link_3)
        }
    StyledCard(modifier = modifier) {
        Column(
            // Inside a page that scrolls as a whole (a small screen) it must not scroll by itself.
            (if (scrolls) Modifier.verticalScrollWithBar(rememberScrollState()) else Modifier).padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(stringResource(Res.string.game_how_title), style = MaterialTheme.typography.titleSmall)
            steps.forEachIndexed { i, step ->
                Text("${i + 1}. ${stringResource(step)}", style = MaterialTheme.typography.bodySmall)
            }
            Text(stringResource(Res.string.game_legend_title), style = MaterialTheme.typography.titleSmall)
            for (entry in entries) {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Canvas(Modifier.size(28.dp)) { entry.picture(this) }
                    Text(stringResource(entry.text), style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

private fun DrawScope.mastBadge(ring: Color) {
    drawCircle(Color(0xFF6E8F4E), size.width * 0.5f)
    drawCircle(ring, size.width * 0.48f, style = Stroke(size.width * 0.09f))
    mast(center, size.width * 0.9f, ring)
}

private fun DrawScope.arrows(color: Color) {
    for (left in listOf(true, false)) {
        val x = if (left) size.width * 0.24f else size.width * 0.76f
        val tip = if (left) -size.width * 0.18f else size.width * 0.18f
        val y = size.height / 2
        drawRoundRect(
            color,
            Offset(x - size.width * 0.14f, y - size.height * 0.05f),
            Size(size.width * 0.28f, size.height * 0.1f),
            CornerRadius(size.height * 0.05f),
        )
        for (side in listOf(-1f, 1f)) {
            val end = Offset(x + tip, y)
            drawLine(
                color,
                end,
                end - Offset(tip * 0.8f, side * size.height * 0.2f),
                size.width * 0.1f,
                StrokeCap.Round,
            )
        }
    }
}

private fun DrawScope.cross(color: Color) {
    val a = size.width * 0.2f
    val b = size.width * 0.8f
    drawLine(color, Offset(a, a), Offset(b, b), size.width * 0.14f, StrokeCap.Round)
    drawLine(color, Offset(b, a), Offset(a, b), size.width * 0.14f, StrokeCap.Round)
}
