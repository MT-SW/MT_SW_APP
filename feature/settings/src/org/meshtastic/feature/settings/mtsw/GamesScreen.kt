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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.game_menu
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.component.MainAppBar
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.game.MtswGame
import org.meshtastic.core.ui.game.MtswGameDialog
import org.meshtastic.core.ui.icon.Antenna
import org.meshtastic.core.ui.icon.CellTower
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Route

/** Our three games. */
@Composable
fun GamesScreen(onBack: () -> Unit) {
    var open by rememberSaveable { mutableStateOf<MtswGame?>(null) }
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
                .padding(16.dp),
        ) {
            for (game in MtswGame.entries) {
                val icon =
                    when (game) {
                        MtswGame.CATCH -> MeshtasticIcons.Antenna
                        MtswGame.SNAKE -> MeshtasticIcons.Route
                        MtswGame.LINK -> MeshtasticIcons.CellTower
                    }
                ListItem(text = stringResource(game.title), leadingIcon = icon) { open = game }
            }
        }
    }
}
