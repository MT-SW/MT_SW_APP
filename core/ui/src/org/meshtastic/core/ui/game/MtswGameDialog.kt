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
@file:Suppress("MatchingDeclarationName")

package org.meshtastic.core.ui.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.game_catch
import org.meshtastic.core.resources.game_catch_info
import org.meshtastic.core.resources.game_link
import org.meshtastic.core.resources.game_link_info
import org.meshtastic.core.resources.game_reset
import org.meshtastic.core.resources.game_reset_ask
import org.meshtastic.core.resources.game_snake
import org.meshtastic.core.resources.game_snake_info
import org.meshtastic.core.resources.ic_meshtastic
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ProgressLine
import org.meshtastic.core.ui.component.SidedButtons
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.WindowDialog
import org.meshtastic.core.ui.component.WindowKind
import org.meshtastic.core.ui.component.rememberWindowMotion
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.di.CoreUiCommonMainMtswAccessors
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.Delete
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
@Suppress("LongMethod")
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
    var askReset by remember { mutableStateOf(false) }
    var resets by remember { mutableIntStateOf(0) }
    if (askReset) {
        MeshtasticDialog(
            title = stringResource(Res.string.game_reset),
            message = stringResource(Res.string.game_reset_ask),
            confirmText = stringResource(Res.string.game_reset),
            onConfirm = {
                scores.reset(game.id)
                resets++
                askReset = false
            },
            dismissText = stringResource(Res.string.cancel),
            onDismiss = { askReset = false },
        )
    }
    // A game slides up over the screen and goes back down, calmly.
    val motion = rememberWindowMotion(WindowKind.BOTTOM, GAME_CLOSE_MS)
    val close = { motion.close(onClose) }
    WindowDialog(
        motion = motion,
        onDismissRequest = close,
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnClickOutside = false),
    ) {
        Surface(modifier = motion.modifier.then(modifier).fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.safeDrawingPadding().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                StyledCard(modifier = Modifier.fillMaxWidth()) {
                    SidedRow(
                        control = {
                            SidedButtons(
                                {
                                    IconButton(onClick = { askReset = true }) {
                                        Icon(MeshtasticIcons.Delete, contentDescription = stringResource(Res.string.game_reset))
                                    }
                                },
                                {
                                    InfoButton(game.title, game.info)
                                },
                                {
                                    IconButton(onClick = close) {
                                        Icon(MeshtasticIcons.Close, contentDescription = stringResource(Res.string.close))
                                    }
                                },
                            )
                        },
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            vectorResource(Res.drawable.ic_meshtastic),
                            contentDescription = null,
                            modifier = Modifier.size(32.dp),
                        )
                        Text(
                            stringResource(game.title),
                            modifier = Modifier.weight(1f).padding(start = 8.dp),
                            style = MaterialTheme.typography.titleLarge,
                        )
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
                            // A new game after the progress was deleted.
                            key(resets) {
                                val top = best[game.id] ?: 0
                                when (game) {
                                    MtswGame.CATCH -> PacketCatcher(top, record)
                                    MtswGame.SNAKE -> MeshSnake(top, record)
                                    MtswGame.LINK -> RelayPuzzle(top, record)
                                }
                            }
                        }
                    }
                    // Read here: inside the column below this scope is no longer the implicit one.
                    val boardHeight = maxHeight - LEGEND_PEEK_DP.dp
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
                        // A small screen: the board takes nearly all of it, how to play is scrolled to below.
                        Column(
                            Modifier.fillMaxSize().verticalScrollWithBar(rememberScrollState()),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            board(Modifier.fillMaxWidth().height(boardHeight))
                            GameLegend(game, Modifier.fillMaxWidth(), scrolls = false)
                        }
                    }
                }
            }
        }
    }
}

private const val GAME_CLOSE_MS = 600
private const val WIDE_DP = 640
private const val LEGEND_DP = 300
private const val LEGEND_PEEK_DP = 56
