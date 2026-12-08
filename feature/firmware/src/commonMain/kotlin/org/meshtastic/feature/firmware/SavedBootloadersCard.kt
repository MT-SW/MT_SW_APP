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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.delete
import org.meshtastic.core.resources.firmware_saved_bootloaders
import org.meshtastic.core.resources.firmware_saved_bootloaders_add
import org.meshtastic.core.resources.firmware_saved_bootloaders_ask
import org.meshtastic.core.resources.firmware_saved_bootloaders_empty
import org.meshtastic.core.resources.firmware_saved_bootloaders_full
import org.meshtastic.core.resources.firmware_saved_bootloaders_info
import org.meshtastic.core.resources.firmware_saved_bootloaders_not_now
import org.meshtastic.core.resources.firmware_saved_bootloaders_outdated
import org.meshtastic.core.resources.firmware_saved_bootloaders_replace
import org.meshtastic.core.resources.firmware_saved_bootloaders_update
import org.meshtastic.core.resources.firmware_saved_bootloaders_update_all
import org.meshtastic.core.resources.firmware_saved_firmware
import org.meshtastic.core.resources.firmware_saved_firmware_add
import org.meshtastic.core.resources.firmware_saved_firmware_info
import org.meshtastic.core.resources.firmware_saved_title
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Memory
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.icon.SystemUpdate

/** The gear on the update screen: bootloaders kept for use without internet, whatever device is connected. */
@Composable
internal fun SavedBootloadersAction(actions: FirmwareUpdateActions) {
    var open by rememberSaveable { mutableStateOf(false) }
    if (open) SavedBootloadersDialog(actions) { open = false }
    NewerBootloaderPrompt(actions)
    LaunchedEffect(Unit) { actions.onLoadSavedFirmware() }
    IconButton(
        onClick = {
            Logger.i { "Firmware update: saved bootloaders opened from the gear" }
            actions.onLoadSavedBootloaders()
            actions.onLoadSavedFirmware()
            open = true
        },
    ) {
        Icon(MeshtasticIcons.Settings, contentDescription = stringResource(Res.string.firmware_saved_bootloaders))
    }
}

/** Asks once per new version whether to download it for one saved model or for all of them. */
@Composable
private fun NewerBootloaderPrompt(actions: FirmwareUpdateActions) {
    val state = actions.savedBootloaders
    var answeredFor by rememberSaveable { mutableStateOf("") }
    LaunchedEffect(Unit) { actions.onLoadSavedBootloaders() }
    if (state.outdated.isEmpty() || state.busy || answeredFor == state.latest) return
    MeshtasticDialog(
        onDismiss = { answeredFor = state.latest },
        title = stringResource(Res.string.firmware_saved_bootloaders_outdated, state.latest),
        dismissText = stringResource(Res.string.firmware_saved_bootloaders_not_now),
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(stringResource(Res.string.firmware_saved_bootloaders_ask))
                Button(
                    onClick = {
                        answeredFor = state.latest
                        actions.onUpdateSavedBootloaders(null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(Res.string.firmware_saved_bootloaders_update_all))
                }
                state.outdated.forEach { item ->
                    OutlinedButton(
                        onClick = {
                            answeredFor = state.latest
                            actions.onUpdateSavedBootloaders(item.target)
                        },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(item.name)
                    }
                }
            }
        },
    )
}

@Composable
private fun SavedBootloadersDialog(actions: FirmwareUpdateActions, onDismiss: () -> Unit) {
    val state = actions.savedBootloaders
    // The place being filled: "" for a new one, a saved model to change or replace it, null for none.
    var place by rememberSaveable { mutableStateOf<String?>(null) }
    var model by rememberSaveable(place) { mutableStateOf<String?>(null) }
    MeshtasticDialog(
        onDismiss = onDismiss,
        title = stringResource(Res.string.firmware_saved_title),
        dismissText = stringResource(Res.string.close),
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(MeshtasticIcons.SystemUpdate, contentDescription = null)
                    Text(
                        stringResource(Res.string.firmware_saved_bootloaders),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f).padding(start = 8.dp),
                    )
                    InfoButton(
                        Res.string.firmware_saved_bootloaders,
                        Res.string.firmware_saved_bootloaders_info,
                        tint = Color(HINT_INFO_YELLOW),
                    )
                }
                if (state.busy) ProgressSpinner()
                if (state.saved.isEmpty()) Text(stringResource(Res.string.firmware_saved_bootloaders_empty))
                val picker: @Composable () -> Unit = {
                    val taken = state.saved.map { it.target }.filter { it != place }
                    ModelVersionPicker(
                        actions = actions,
                        models = state.models.filterNot { it.first in taken },
                        model = model,
                        onModel = { model = it },
                        onVersion = { target, tag ->
                            actions.onSaveBootloader(target, tag, place?.takeIf { it.isNotEmpty() })
                            place = null
                        },
                    )
                }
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
                            onClick = { place = item.target.takeIf { it != place } },
                            enabled = !state.busy,
                        ) {
                            Text(stringResource(Res.string.firmware_saved_bootloaders_replace))
                        }
                        TextButton(onClick = { actions.onRemoveSavedBootloader(item.target) }, enabled = !state.busy) {
                            Text(stringResource(Res.string.delete))
                        }
                    }
                    if (place == item.target && !state.busy) picker()
                }
                if (state.saved.size >= MAX_SAVED_BOOTLOADERS) {
                    Text(
                        stringResource(Res.string.firmware_saved_bootloaders_full),
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                if (state.outdated.isNotEmpty() && !state.busy) {
                    Button(onClick = { actions.onUpdateSavedBootloaders(null) }, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(Res.string.firmware_saved_bootloaders_update))
                    }
                }
                if (state.saved.size < MAX_SAVED_BOOTLOADERS && !state.busy) {
                    OutlinedButton(
                        onClick = { place = if (place == "") null else "" },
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
                    if (place == "") picker()
                }
                SavedFirmwareSection(actions)
            }
        },
    )
}

/** Official releases saved for use without internet. */
@Composable
private fun SavedFirmwareSection(actions: FirmwareUpdateActions) {
    val state = actions.savedFirmware
    var adding by rememberSaveable { mutableStateOf(false) }
    var target by rememberSaveable { mutableStateOf<String?>(null) }
    HorizontalDivider()
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(MeshtasticIcons.Memory, contentDescription = null)
        Text(
            stringResource(Res.string.firmware_saved_firmware),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.weight(1f).padding(start = 8.dp),
        )
        InfoButton(
            Res.string.firmware_saved_firmware,
            Res.string.firmware_saved_firmware_info,
            tint = Color(HINT_INFO_YELLOW),
        )
    }
    if (state.busy) ProgressSpinner()
    state.saved.forEach { item ->
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(item.name, style = MaterialTheme.typography.titleSmall)
                Text(item.version.removePrefix("v"), style = MaterialTheme.typography.bodySmall)
            }
            TextButton(onClick = { actions.onRemoveSavedFirmware(item) }, enabled = !state.busy) {
                Text(stringResource(Res.string.delete))
            }
        }
    }
    if (state.saved.size >= MAX_SAVED_FIRMWARE || state.busy) return
    OutlinedButton(
        onClick = {
            adding = !adding
            target = null
            if (adding) actions.onLoadFirmwareToSave()
        },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(stringResource(Res.string.firmware_saved_firmware_add, state.saved.size, MAX_SAVED_FIRMWARE))
    }
    if (!adding) return
    val model = state.models.firstOrNull { it.platformioTarget == target }
    if (model == null) {
        state.models.forEach { item ->
            TextButton(onClick = { target = item.platformioTarget }) { Text(item.displayName) }
        }
    } else {
        Text(model.displayName, style = MaterialTheme.typography.titleSmall)
        if (state.releases.isEmpty()) ProgressSpinner()
        state.releases.forEach { release ->
            TextButton(
                onClick = {
                    adding = false
                    actions.onSaveFirmware(model, release)
                },
            ) {
                Text(release.title.ifBlank { release.id })
            }
        }
    }
}

/** On the update screen: the saved releases that fit this model. */
@Composable
internal fun SavedFirmwareChoice(actions: FirmwareUpdateActions, target: String, selected: String?) {
    val fitting = actions.savedFirmware.saved.filter { it.target == target }
    if (fitting.isEmpty()) return
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(stringResource(Res.string.firmware_saved_firmware), style = MaterialTheme.typography.titleSmall)
        fitting.forEach { item ->
            GlassChoiceChip(
                onClick = { actions.onUseSavedFirmware(item) },
                modifier = Modifier.fillMaxWidth(),
                selected = item.version == selected,
            ) {
                Text(item.version.removePrefix("v"))
            }
        }
    }
    Spacer(Modifier.height(16.dp))
}

/** First the model, then one of its versions. */
@Composable
private fun ModelVersionPicker(
    actions: FirmwareUpdateActions,
    models: List<Pair<String, String>>,
    model: String?,
    onModel: (String) -> Unit,
    onVersion: (String, String) -> Unit,
) {
    val state = actions.savedBootloaders
    Column {
        if (model == null) {
            models.forEach { (target, name) ->
                TextButton(
                    onClick = {
                        actions.onLoadModelVersions(target)
                        onModel(target)
                    },
                ) {
                    Text(name)
                }
            }
        } else {
            Text(
                models.firstOrNull { it.first == model }?.second ?: model,
                style = MaterialTheme.typography.titleSmall,
            )
            if (state.versionsFor != model || state.versions.isEmpty()) {
                ProgressSpinner()
            } else {
                state.versions.forEach { tag -> TextButton(onClick = { onVersion(model, tag) }) { Text(tag) } }
            }
        }
    }
}
