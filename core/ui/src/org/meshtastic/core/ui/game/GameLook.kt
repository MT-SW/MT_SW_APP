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

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_again
import org.meshtastic.core.resources.game_over
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.popIn
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.core.ui.util.requestFocusAfterLayout

private val BoardShape = RoundedCornerShape(24.dp)

/** The board every game is drawn on: rounded, with a soft gradient and an outline in the colour of the theme. */
@Composable
internal fun Modifier.gameBoard(): Modifier {
    val colors = MaterialTheme.colorScheme
    return clip(BoardShape)
        .background(Brush.verticalGradient(listOf(colors.surfaceContainerHighest, colors.surfaceContainerLow)))
        .border(1.5.dp, colors.primary.copy(alpha = 0.6f), BoardShape)
}

/** A number of the game (points, lives, level) in its own small card. */
@Composable
internal fun GameStat(text: String, modifier: Modifier = Modifier) {
    StyledCard(modifier = modifier) {
        Text(
            text,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            style = MaterialTheme.typography.titleMedium,
        )
    }
}

/** The card over the board when a game ends. */
@Composable
internal fun GameOverCard(points: String, onAgain: () -> Unit, modifier: Modifier = Modifier) {
    StyledCard(modifier = modifier.popIn()) {
        Column(
            Modifier.padding(horizontal = 32.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(stringResource(Res.string.game_over), style = MaterialTheme.typography.headlineSmall)
            Text(points, style = MaterialTheme.typography.bodyMedium)
            // A remote has to find the button: it takes the focus as soon as the game is over.
            val tv = LocalTvMode.current
            val again = remember { FocusRequester() }
            if (tv) LaunchedEffect(Unit) { again.requestFocusAfterLayout() }
            Button(onClick = onAgain, modifier = Modifier.focusRequester(again)) {
                Text(stringResource(Res.string.game_again))
            }
        }
    }
}

/** A light around something that matters: the food, an SOS, a radio with a link. */
internal fun DrawScope.glow(at: Offset, radius: Float, color: Color) {
    drawCircle(
        Brush.radialGradient(listOf(color.copy(alpha = 0.45f), Color.Transparent), center = at, radius = radius),
        radius = radius,
        center = at,
    )
}
