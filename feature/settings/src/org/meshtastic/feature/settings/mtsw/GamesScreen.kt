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
package org.meshtastic.feature.settings.mtsw

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_best
import org.meshtastic.core.resources.game_menu
import org.meshtastic.core.resources.game_start
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.di.CoreUiCommonMainMtswAccessors
import org.meshtastic.core.ui.game.MtswGame
import org.meshtastic.core.ui.game.MtswGameDialog
import org.meshtastic.core.ui.icon.Antenna
import org.meshtastic.core.ui.icon.CellTower
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Route
import org.meshtastic.feature.settings.component.ExpressiveSection

/** Our three games. */
@Composable
@Suppress("ModifierMissing")
fun GamesScreen(onBack: () -> Unit) {
    var open by rememberSaveable { mutableStateOf<MtswGame?>(null) }
    val scores = remember { graphAccessor<CoreUiCommonMainMtswAccessors>().gameScores }
    val best by scores.best.collectAsStateWithLifecycle()
    open?.let { game -> MtswGameDialog(game, onClose = { open = null }) }
    Scaffold(
        topBar = {
            MainAppBar(
                title = stringResource(Res.string.game_menu),
                canNavigateUp = true,
                onNavigateUp = onBack,
                ourNode = null,
                showNodeChip = false,
                actions = {},
                onClickChip = {},
            )
        },
    ) { paddingValues ->
        Column(
            Modifier.padding(paddingValues)
                .verticalScrollWithBar(rememberScrollState(), sideMargin = 16.dp)
                .padding(16.dp)
                .floatingBarEndPadding(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            for (game in MtswGame.entries) {
                GameCard(game, best[game.id] ?: 0) { open = game }
            }
        }
    }
}

@Composable
private fun GameCard(game: MtswGame, best: Int, onPlay: () -> Unit) {
    val icon =
        when (game) {
            MtswGame.CATCH -> MeshtasticIcons.Antenna
            MtswGame.SNAKE -> MeshtasticIcons.Route
            MtswGame.LINK -> MeshtasticIcons.CellTower
        }
    ExpressiveSection(title = stringResource(game.title)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                val primary = MaterialTheme.colorScheme.primary
                Box(
                    Modifier.size(64.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.verticalGradient(listOf(primary.copy(alpha = 0.35f), primary.copy(alpha = 0.08f))),
                        )
                        .border(1.dp, primary, RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(icon, contentDescription = null, modifier = Modifier.size(32.dp), tint = primary)
                }
                Text(
                    stringResource(game.info),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f),
                )
            }
            SidedRow(
                control = {
                    Button(onClick = onPlay) { Text(stringResource(Res.string.game_start)) }
                },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    stringResource(Res.string.game_best, best),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
