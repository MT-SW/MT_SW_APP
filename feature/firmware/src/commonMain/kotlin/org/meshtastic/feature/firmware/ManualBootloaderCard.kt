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
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.firmware_bootloader_manual
import org.meshtastic.core.resources.firmware_bootloader_manual_info
import org.meshtastic.core.resources.firmware_bootloader_manual_once
import org.meshtastic.core.resources.firmware_bootloader_manual_pick_file
import org.meshtastic.core.resources.firmware_bootloader_manual_replace
import org.meshtastic.core.resources.firmware_bootloader_manual_save
import org.meshtastic.core.resources.firmware_bootloader_risk
import org.meshtastic.core.resources.firmware_bootloader_risk_accept
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.Card
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Check
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Wrench

/** A bootloader picked by hand, for a home-made board or one without a known model. */
@Composable
internal fun ManualBootloaderCard(actions: FirmwareUpdateActions) {
    var open by rememberSaveable { mutableStateOf(false) }
    if (open) ManualBootloaderDialog(actions) { open = false }
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(
                onClick = {
                    actions.onLoadSavedBootloaders()
                    open = true
                },
                modifier = Modifier.weight(1f),
            ) {
                Icon(MeshtasticIcons.Wrench, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(Res.string.firmware_bootloader_manual))
            }
            InfoButton(
                Res.string.firmware_bootloader_manual,
                Res.string.firmware_bootloader_manual_info,
                tint = Color(HINT_INFO_YELLOW),
            )
        }
    }
}

@Composable
@Suppress("LongMethod")
private fun ManualBootloaderDialog(actions: FirmwareUpdateActions, onDismiss: () -> Unit) {
    val state = actions.savedBootloaders
    var model by rememberSaveable { mutableStateOf<String?>(null) }
    var version by rememberSaveable { mutableStateOf<String?>(null) }
    var save by rememberSaveable { mutableStateOf(false) }
    var replacing by rememberSaveable { mutableStateOf<String?>(null) }
    var riskAccepted by rememberSaveable(model, version) { mutableStateOf(false) }
    val target = model
    val tag = version
    val needsPlace = save && state.saved.size >= MAX_SAVED_BOOTLOADERS && state.saved.none { it.target == target }
    val ready = target != null && tag != null && riskAccepted && (!needsPlace || replacing != null)
    MeshtasticDialog(
        onDismiss = onDismiss,
        title = stringResource(Res.string.firmware_bootloader_manual),
        confirmText = stringResource(Res.string.firmware_bootloader_manual_pick_file),
        onConfirm =
        if (ready) {
            {
                onDismiss()
                if (save) actions.onSaveBootloader(target, tag, replacing.takeIf { needsPlace })
                actions.onChooseManualBootloader(target, tag)
                actions.onBleBootloaderOwnFile()
            }
        } else {
            null
        },
        dismissText = stringResource(Res.string.cancel),
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScrollWithBar(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // Saved ones first: they work without internet.
                state.saved.forEach { item ->
                    Choice("${item.name} ${item.version}", target == item.target && tag == item.version) {
                        actions.onLoadModelVersions(item.target)
                        model = item.target
                        version = item.version
                    }
                }
                ModelAndVersion(actions, target, tag, { model = it }, { version = it })
                if (target != null && tag != null) {
                    Choice(stringResource(Res.string.firmware_bootloader_manual_once), !save) { save = false }
                    Choice(stringResource(Res.string.firmware_bootloader_manual_save), save) { save = true }
                    if (needsPlace) {
                        Text(stringResource(Res.string.firmware_bootloader_manual_replace))
                        state.saved.forEach { item ->
                            Choice(item.name, replacing == item.target) { replacing = item.target }
                        }
                    }
                    Text(
                        stringResource(Res.string.firmware_bootloader_risk),
                        color = MaterialTheme.colorScheme.error,
                    )
                    Choice(stringResource(Res.string.firmware_bootloader_risk_accept), riskAccepted) {
                        riskAccepted = !riskAccepted
                    }
                }
            }
        },
    )
}

@Composable
private fun ModelAndVersion(
    actions: FirmwareUpdateActions,
    model: String?,
    version: String?,
    onModel: (String?) -> Unit,
    onVersion: (String?) -> Unit,
) {
    val state = actions.savedBootloaders
    if (model == null) {
        state.models.forEach { (target, name) ->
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
        Choice(state.models.firstOrNull { it.first == model }?.second ?: model, true) {
            onModel(null)
            onVersion(null)
        }
        if (state.versionsFor == model) {
            state.versions.forEach { tag -> Choice(tag, tag == version) { onVersion(tag) } }
        }
    }
}

@Composable
private fun Choice(label: String, selected: Boolean, onClick: () -> Unit) {
    if (selected) {
        Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
            Icon(MeshtasticIcons.Check, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text(label)
        }
    } else {
        OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth()) { Text(label) }
    }
}
