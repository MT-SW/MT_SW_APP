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
package org.meshtastic.feature.firmware

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.delete
import org.meshtastic.core.resources.firmware_saved_bootloaders
import org.meshtastic.core.resources.firmware_saved_bootloaders_add
import org.meshtastic.core.resources.firmware_saved_bootloaders_empty
import org.meshtastic.core.resources.firmware_saved_bootloaders_full
import org.meshtastic.core.resources.firmware_saved_bootloaders_info
import org.meshtastic.core.resources.firmware_saved_bootloaders_outdated
import org.meshtastic.core.resources.firmware_saved_bootloaders_replace
import org.meshtastic.core.resources.firmware_saved_bootloaders_update
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.CloudDownload
import org.meshtastic.core.ui.icon.MeshtasticIcons

/** Opens the bootloaders saved for use without internet. */
@Composable
internal fun SavedBootloadersCard(actions: FirmwareUpdateActions) {
    var open by rememberSaveable { mutableStateOf(false) }
    if (open) SavedBootloadersDialog(actions) { open = false }
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(
                onClick = {
                    actions.onLoadSavedBootloaders()
                    open = true
                },
                modifier = Modifier.weight(1f),
            ) {
                Icon(MeshtasticIcons.CloudDownload, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_saved_bootloaders))
            }
            InfoButton(
                Res.string.firmware_saved_bootloaders,
                Res.string.firmware_saved_bootloaders_info,
                tint = Color(HINT_INFO_YELLOW),
            )
        }
    }
}

@Composable
private fun SavedBootloadersDialog(actions: FirmwareUpdateActions, onDismiss: () -> Unit) {
    val state = actions.savedBootloaders
    var listShown by rememberSaveable { mutableStateOf(false) }
    var replacing by rememberSaveable { mutableStateOf<String?>(null) }
    val free = state.models.filterNot { model -> state.saved.any { it.target == model.first } }
    MeshtasticDialog(
        onDismiss = onDismiss,
        title = stringResource(Res.string.firmware_saved_bootloaders),
        dismissText = stringResource(Res.string.close),
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (state.busy) ProgressSpinner()
                if (state.saved.isEmpty()) Text(stringResource(Res.string.firmware_saved_bootloaders_empty))
                state.saved.forEach { item ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.name, style = MaterialTheme.typography.titleSmall)
                            Text(item.version, style = MaterialTheme.typography.bodySmall)
                            if (item in state.outdated) {
                                Text(
                                    stringResource(Res.string.firmware_saved_bootloaders_outdated, state.latest),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                )
                            }
                        }
                        TextButton(
                            onClick = {
                                listShown = false
                                replacing = item.target.takeIf { it != replacing }
                            },
                            enabled = !state.busy,
                        ) {
                            Text(stringResource(Res.string.firmware_saved_bootloaders_replace))
                        }
                        TextButton(onClick = { actions.onRemoveSavedBootloader(item.target) }, enabled = !state.busy) {
                            Text(stringResource(Res.string.delete))
                        }
                    }
                    if (replacing == item.target && !state.busy) {
                        ModelList(free) { target ->
                            replacing = null
                            actions.onSaveBootloader(target, item.target)
                        }
                    }
                }
                if (state.saved.size >= MAX_SAVED_BOOTLOADERS) {
                    Text(
                        stringResource(Res.string.firmware_saved_bootloaders_full),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                if (state.outdated.isNotEmpty() && !state.busy) {
                    Button(onClick = actions.onUpdateSavedBootloaders, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(Res.string.firmware_saved_bootloaders_update))
                    }
                }
                if (state.saved.size < MAX_SAVED_BOOTLOADERS && !state.busy) {
                    OutlinedButton(
                        onClick = {
                            replacing = null
                            listShown = !listShown
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            stringResource(
                                Res.string.firmware_saved_bootloaders_add,
                                state.saved.size,
                                MAX_SAVED_BOOTLOADERS,
                            ),
                        )
                    }
                    if (listShown) {
                        ModelList(free) { target ->
                            listShown = false
                            actions.onSaveBootloader(target, null)
                        }
                    }
                }
            }
        },
    )
}

@Composable
private fun ModelList(models: List<Pair<String, String>>, onPick: (String) -> Unit) {
    Column { models.forEach { (target, name) -> TextButton(onClick = { onPick(target) }) { Text(name) } } }
}
