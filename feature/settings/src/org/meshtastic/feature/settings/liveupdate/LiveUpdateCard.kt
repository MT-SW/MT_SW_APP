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
package org.meshtastic.feature.settings.liveupdate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.NodeAddress
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.repository.LiveUpdateMode
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.favorite
import org.meshtastic.core.resources.live_update
import org.meshtastic.core.resources.live_update_mesh_status
import org.meshtastic.core.resources.live_update_mesh_status_shown
import org.meshtastic.core.resources.live_update_mesh_status_shown_shade
import org.meshtastic.core.resources.live_update_mesh_status_summary
import org.meshtastic.core.resources.live_update_no_nodes
import org.meshtastic.core.resources.live_update_off_summary
import org.meshtastic.core.resources.live_update_promotion_off
import org.meshtastic.core.resources.live_update_search_nodes
import org.meshtastic.core.resources.live_update_start
import org.meshtastic.core.resources.live_update_stop
import org.meshtastic.core.resources.live_update_switch
import org.meshtastic.core.resources.live_update_track_node
import org.meshtastic.core.resources.live_update_track_node_summary
import org.meshtastic.core.resources.live_update_tracking_shown
import org.meshtastic.core.resources.live_update_tracking_shown_shade
import org.meshtastic.core.resources.open_settings
import org.meshtastic.core.resources.widget_adaptive_mesh_status_shown
import org.meshtastic.core.resources.widget_adaptive_off_summary
import org.meshtastic.core.resources.widget_adaptive_title
import org.meshtastic.core.resources.widget_adaptive_tracking_shown
import org.meshtastic.core.ui.component.BasicListItem
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.RadioButton
import org.meshtastic.core.ui.component.ScrollbarLazyColumn
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.buttonsArrangement
import org.meshtastic.core.ui.component.crossRoom
import org.meshtastic.core.ui.component.icon
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.icon.ChevronRight
import org.meshtastic.core.ui.icon.Favorite
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Notifications
import org.meshtastic.core.ui.icon.Search
import org.meshtastic.core.ui.util.formatAgo
import org.meshtastic.core.ui.util.rememberLiveUpdateSupport

/** The adaptive notifications row and its chooser (Settings), on platforms that have Live Updates. */
@Composable
fun LiveUpdateSection(modifier: Modifier = Modifier, viewModel: LiveUpdateViewModel = metroViewModel()) {
    val support = rememberLiveUpdateSupport()
    if (!support.available) return
    val mode by viewModel.mode.collectAsStateWithLifecycle()
    val trackedNode by viewModel.trackedNode.collectAsStateWithLifecycle()
    val candidates by viewModel.candidates.collectAsStateWithLifecycle()
    var showChooser by rememberSaveable { mutableStateOf(false) }

    LiveUpdateCard(
        mode = mode,
        trackedNode = trackedNode,
        turnedOffInSettings = support.turnedOff,
        onClick = { showChooser = true },
        onStop = { viewModel.setMode(LiveUpdateMode.Off) },
        onOpenSettings = support.openSettings,
        widget = support.widget,
        modifier = modifier,
    )
    if (showChooser) {
        LiveUpdateChooserSheet(
            mode = mode,
            candidates = candidates,
            onStart = {
                viewModel.setMode(it)
                showChooser = false
            },
            onStop = {
                viewModel.setMode(LiveUpdateMode.Off)
                showChooser = false
            },
            onDismiss = { showChooser = false },
            widget = support.widget,
        )
    }
}

/**
 * The Connections row that says what the Live Update shows and where, and opens the chooser. While one runs the row
 * carries its own Stop, so ending it never needs the chooser.
 */
@Composable
fun LiveUpdateCard(
    mode: LiveUpdateMode,
    trackedNode: Node?,
    turnedOffInSettings: Boolean,
    onClick: () -> Unit,
    onStop: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
    widget: Boolean = false,
) {
    // With promotion off, Android keeps the update out of the status bar and shows it in the shade only.
    val summary =
        when (mode) {
            LiveUpdateMode.Off ->
                stringResource(
                    if (widget) Res.string.widget_adaptive_off_summary else Res.string.live_update_off_summary,
                )

            LiveUpdateMode.MeshStatus ->
                if (widget) {
                    stringResource(Res.string.widget_adaptive_mesh_status_shown)
                } else if (turnedOffInSettings) {
                    stringResource(Res.string.live_update_mesh_status_shown_shade)
                } else {
                    stringResource(Res.string.live_update_mesh_status_shown)
                }

            is LiveUpdateMode.TrackNode -> {
                val name = trackedNode?.listName() ?: NodeAddress.numToDefaultId(mode.nodeNum)
                if (widget) {
                    stringResource(Res.string.widget_adaptive_tracking_shown, name)
                } else if (turnedOffInSettings) {
                    stringResource(Res.string.live_update_tracking_shown_shade, name)
                } else {
                    stringResource(Res.string.live_update_tracking_shown, name)
                }
            }
        }
    Card(modifier = modifier.fillMaxWidth()) {
        BasicListItem(
            text = stringResource(if (widget) Res.string.widget_adaptive_title else Res.string.live_update),
            supportingText = summary,
            leadingIcon = MeshtasticIcons.Notifications,
            trailingContent = if (mode == LiveUpdateMode.Off) MeshtasticIcons.ChevronRight.icon() else null,
            control =
            if (mode == LiveUpdateMode.Off) {
                null
            } else {
                { TextButton(onClick = onStop) { Text(stringResource(Res.string.live_update_stop)) } }
            },
            onClick = onClick,
        )
        ExpandMotion(visible = turnedOffInSettings && mode != LiveUpdateMode.Off) {
            SidedRow(
                control = {
                    TextButton(onClick = onOpenSettings) { Text(stringResource(Res.string.open_settings)) }
                },
                modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(Res.string.live_update_promotion_off),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

private enum class LiveUpdateChoice {
    MeshStatus,
    TrackNode,
}

/**
 * Picks what the Live Update shows: Mesh Status, or one node from a searchable list. [candidates] arrive already
 * ordered, favorites first.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Suppress("LongMethod")
@Composable
fun LiveUpdateChooserSheet(
    mode: LiveUpdateMode,
    candidates: List<Node>,
    onStart: (LiveUpdateMode) -> Unit,
    onStop: () -> Unit,
    onDismiss: () -> Unit,
    widget: Boolean = false,
) {
    var choice by rememberSaveable {
        mutableStateOf(
            if (mode is LiveUpdateMode.TrackNode) LiveUpdateChoice.TrackNode else LiveUpdateChoice.MeshStatus,
        )
    }
    var selectedNum by rememberSaveable { mutableStateOf((mode as? LiveUpdateMode.TrackNode)?.nodeNum) }
    var query by rememberSaveable { mutableStateOf("") }
    val selection =
        when (choice) {
            LiveUpdateChoice.MeshStatus -> LiveUpdateMode.MeshStatus
            LiveUpdateChoice.TrackNode -> selectedNum?.let { LiveUpdateMode.TrackNode(it) }
        }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState =
        rememberBottomSheetState(
            initialValue = SheetValue.Hidden,
            enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
        ),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(if (widget) Res.string.widget_adaptive_title else Res.string.live_update),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.crossRoom(44.dp),
            )
            Column(modifier = Modifier.selectableGroup()) {
                ChoiceRow(
                    selected = choice == LiveUpdateChoice.MeshStatus,
                    title = stringResource(Res.string.live_update_mesh_status),
                    summary = stringResource(Res.string.live_update_mesh_status_summary),
                    onSelect = { choice = LiveUpdateChoice.MeshStatus },
                )
                ChoiceRow(
                    selected = choice == LiveUpdateChoice.TrackNode,
                    title = stringResource(Res.string.live_update_track_node),
                    summary = stringResource(Res.string.live_update_track_node_summary),
                    onSelect = { choice = LiveUpdateChoice.TrackNode },
                )
            }
            ExpandMotion(visible = choice == LiveUpdateChoice.TrackNode) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    leadingIcon = { Icon(MeshtasticIcons.Search, contentDescription = null) },
                    placeholder = { Text(stringResource(Res.string.live_update_search_nodes)) },
                    shape = InputFieldShape,
                    colors = inputFieldColors(),
                )
                val shown = filterLiveUpdateCandidates(candidates, query)
                if (shown.isEmpty()) {
                    Text(
                        text = stringResource(Res.string.live_update_no_nodes),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 16.dp),
                    )
                } else {
                    val barList = rememberLazyListState()
                    Box(modifier = Modifier.fillMaxWidth().heightIn(max = 320.dp)) {
                        ScrollbarLazyColumn(
                            state = barList,
                            modifier = Modifier.fillMaxWidth().heightIn(max = 320.dp).selectableGroup(),
                        ) {
                            items(shown, key = { it.num }) { node ->
                                NodeChoiceRow(
                                    node = node,
                                    selected = node.num == selectedNum,
                                    onSelect = { selectedNum = node.num },
                                )
                            }
                        }
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = buttonsArrangement(),
            ) {
                if (mode != LiveUpdateMode.Off) {
                    TextButton(onClick = onStop) { Text(stringResource(Res.string.live_update_stop)) }
                }
                Button(
                    onClick = { selection?.let(onStart) },
                    enabled = selection != null && selection != mode,
                ) {
                    val label =
                        if (mode == LiveUpdateMode.Off) Res.string.live_update_start else Res.string.live_update_switch
                    Text(stringResource(label))
                }
            }
        }
    }
}

@Composable
private fun ChoiceRow(selected: Boolean, title: String, summary: String, onSelect: () -> Unit) {
    Row(
        modifier =
        Modifier.fillMaxWidth()
            .selectable(selected = selected, role = Role.RadioButton, onClick = onSelect)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        Column(modifier = Modifier.padding(start = 16.dp)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = summary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun NodeChoiceRow(node: Node, selected: Boolean, onSelect: () -> Unit) {
    Row(
        modifier =
        Modifier.fillMaxWidth()
            .selectable(selected = selected, role = Role.RadioButton, onClick = onSelect)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(selected = selected, onClick = null)
        Column(modifier = Modifier.weight(1f).padding(start = 16.dp)) {
            Text(text = node.listName(), style = MaterialTheme.typography.bodyLarge)
            Text(
                text = formatAgo(node.lastHeard),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (node.isFavorite) {
            Icon(
                imageVector = MeshtasticIcons.Favorite,
                contentDescription = stringResource(Res.string.favorite),
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

private fun Node.listName(): String = effectiveLongName.ifBlank { user.short_name }.ifBlank { user.id }
