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

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.game_best
import org.meshtastic.core.resources.game_catch
import org.meshtastic.core.resources.game_catch_info
import org.meshtastic.core.resources.game_link
import org.meshtastic.core.resources.game_link_info
import org.meshtastic.core.resources.game_snake
import org.meshtastic.core.resources.game_snake_info
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.di.CoreUiCommonMainMtswAccessors
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.MeshtasticIcons

enum class MtswGame(val id: String, val title: StringResource, val info: StringResource) {
    CATCH("catch", Res.string.game_catch, Res.string.game_catch_info),
    SNAKE("snake", Res.string.game_snake, Res.string.game_snake_info),
    LINK("link", Res.string.game_link, Res.string.game_link_info),
}

/**
 * One of our games over the whole window, with our logo in the bar. [status] and [progress] keep a running update in
 * view; closing the game never touches the update.
 */
@Composable
fun MtswGameDialog(
    game: MtswGame,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
    status: String? = null,
    progress: Float? = null,
) {
    val scores = remember { graphAccessor<CoreUiCommonMainMtswAccessors>().gameScores }
    val best by scores.best.collectAsStateWithLifecycle()
    LaunchedEffect(game) { Logger.i { "Game opened: ${game.id}" } }
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = false),
    ) {
        Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.safeDrawingPadding().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                StyledCard(modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            vectorResource(Res.drawable.ic_meshtastic),
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                        )
                        Column(Modifier.weight(1f).padding(start = 8.dp)) {
                            Text(stringResource(game.title), style = MaterialTheme.typography.titleLarge)
                            Text(
                                stringResource(Res.string.game_best, best[game.id] ?: 0),
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                        InfoButton(game.title, game.info)
                        IconButton(onClick = onClose) {
                            Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.close))
                        }
                    }
                }
                if (status != null) {
                    Text(status, style = MaterialTheme.typography.bodySmall)
                    if (progress != null) {
                        ProgressLine(progress = progress, modifier = Modifier.fillMaxWidth())
                    }
                }
                BoxWithConstraints(Modifier.weight(1f).fillMaxWidth()) {
                    val record: (Int) -> Unit = { scores.record(game.id, it) }
                    val board: @Composable (Modifier) -> Unit = { space ->
                        Box(space, contentAlignment = Alignment.Center) {
                            when (game) {
                                MtswGame.CATCH -> PacketCatcher(record)
                                MtswGame.SNAKE -> MeshSnake(record)
                                MtswGame.LINK -> RelayPuzzle(best[game.id] ?: 0, record)
                            }
                        }
                    }
                    // Read here: inside the column below this scope is no longer the implicit one.
                    val legendMax = maxHeight * LEGEND_SHARE
                    if (maxWidth >= WIDE_DP.dp) {
                        // The board takes only its own width, so the legend stands right beside it.
                        Row(
                            Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            board(Modifier.weight(1f, fill = false).fillMaxHeight())
                            GameLegend(game, Modifier.width(LEGEND_DP.dp))
                        }
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            board(Modifier.weight(1f).fillMaxWidth())
                            GameLegend(game, Modifier.fillMaxWidth().heightIn(max = legendMax))
                        }
                    }
                }
            }
        }
    }
}

private const val WIDE_DP = 640
private const val LEGEND_DP = 300
private const val LEGEND_SHARE = 0.35f
