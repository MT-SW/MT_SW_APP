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
@file:Suppress("ModifierMissing", "MultipleEmitters")

package org.meshtastic.feature.settings.mtsw

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.repository.BleShareProblem
import org.meshtastic.core.repository.BridgePassword
import org.meshtastic.core.repository.RadioBridgeConfig
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.radio_bridge_address
import org.meshtastic.core.resources.radio_bridge_ble_failed
import org.meshtastic.core.resources.radio_bridge_ble_name
import org.meshtastic.core.resources.radio_bridge_ble_no_adapter
import org.meshtastic.core.resources.radio_bridge_ble_no_permission
import org.meshtastic.core.resources.radio_bridge_ble_off
import org.meshtastic.core.resources.radio_bridge_ble_starting
import org.meshtastic.core.resources.radio_bridge_ble_unsupported
import org.meshtastic.core.resources.radio_bridge_ble_visible
import org.meshtastic.core.resources.radio_bridge_block_admin
import org.meshtastic.core.resources.radio_bridge_block_messages
import org.meshtastic.core.resources.radio_bridge_bluetooth
import org.meshtastic.core.resources.radio_bridge_bluetooth_client
import org.meshtastic.core.resources.radio_bridge_bluetooth_needs_connection
import org.meshtastic.core.resources.radio_bridge_config_age
import org.meshtastic.core.resources.radio_bridge_config_age_connection
import org.meshtastic.core.resources.radio_bridge_config_age_hours
import org.meshtastic.core.resources.radio_bridge_config_age_minutes
import org.meshtastic.core.resources.radio_bridge_device_number
import org.meshtastic.core.resources.radio_bridge_enabled
import org.meshtastic.core.resources.radio_bridge_lan
import org.meshtastic.core.resources.radio_bridge_max_clients
import org.meshtastic.core.resources.radio_bridge_no_radio
import org.meshtastic.core.resources.radio_bridge_password
import org.meshtastic.core.resources.radio_bridge_password_hint
import org.meshtastic.core.resources.radio_bridge_password_info
import org.meshtastic.core.resources.radio_bridge_password_off
import org.meshtastic.core.resources.radio_bridge_password_on
import org.meshtastic.core.resources.radio_bridge_password_remove
import org.meshtastic.core.resources.radio_bridge_password_show
import org.meshtastic.core.resources.radio_bridge_port
import org.meshtastic.core.resources.radio_bridge_read_only
import org.meshtastic.core.resources.radio_bridge_refresh_now
import org.meshtastic.core.resources.save
import org.meshtastic.core.ui.component.AlertDialog
import org.meshtastic.core.ui.component.Button
import org.meshtastic.core.ui.component.DropDownPreference
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InputFieldShape
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.component.NodeChip
import org.meshtastic.core.ui.component.SecretTextField
import org.meshtastic.core.ui.component.SwitchListItem
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.inputFieldColors
import org.meshtastic.core.ui.component.utf8ByteLimit
import org.meshtastic.core.ui.icon.AdminPanelSettings
import org.meshtastic.core.ui.icon.Bluetooth
import org.meshtastic.core.ui.icon.BluetoothConnected
import org.meshtastic.core.ui.icon.Lock
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Message
import org.meshtastic.core.ui.icon.Refresh
import org.meshtastic.core.ui.icon.Share
import org.meshtastic.core.ui.icon.Udp
import org.meshtastic.core.ui.icon.Visibility
import org.meshtastic.core.ui.icon.VisibilityOff
import org.meshtastic.core.ui.util.rememberBluetoothAdvertisePermissionState
import org.meshtastic.proto.User

/**
 * The settings of the TCP bridges: one block for every saved device, so several devices can be shared at the same time,
 * each on its own port. Everything is off by default; the restrictions only limit what the connected programs may send.
 * The name of a device that is not connected is not shown.
 */
@Suppress("LongMethod")
@Composable
fun RadioBridgeSettings(viewModel: RadioBridgeViewModel = metroViewModel()) {
    val devices by viewModel.devices.collectAsStateWithLifecycle()
    ExpandMotion(visible = devices.isEmpty()) { Text(stringResource(Res.string.radio_bridge_no_radio)) }
    if (devices.isEmpty()) return
    val clients by viewModel.bluetoothClients.collectAsStateWithLifecycle()
    val advertising by viewModel.bluetoothAdvertising.collectAsStateWithLifecycle()
    val problem by viewModel.bluetoothProblem.collectAsStateWithLifecycle()
    val permission = rememberBluetoothAdvertisePermissionState()
    devices.forEach { device ->
        RadioBridgeDeviceSettings(device) { change ->
            viewModel.update(device.slotId, change)
        }
        // Always in sight, so it can be set before the device is shared; it guards both ways of sharing.
        BridgePasswordItem(device.config.passwordHash.isNotEmpty()) { hash ->
            viewModel.update(device.slotId) { it.copy(passwordHash = hash) }
        }
        if (viewModel.bluetoothSupported) {
            SwitchListItem(
                text = stringResource(Res.string.radio_bridge_bluetooth),
                leadingIcon = MeshtasticIcons.Bluetooth,
                checked = device.config.bluetooth,
                enabled = device.connected || device.config.bluetooth,
                supportingText =
                stringResource(Res.string.radio_bridge_bluetooth_needs_connection).takeIf { !device.connected },
                onClick = {
                    if (!permission.isGranted) permission.request() else viewModel.toggleBluetooth(device.slotId)
                },
            )
        }
        clients
            .filter { it.slotId == device.slotId }
            .forEach { client ->
                SwitchListItem(
                    text = stringResource(Res.string.radio_bridge_bluetooth_client, client.id.takeLast(CLIENT_TAIL)),
                    leadingIcon = MeshtasticIcons.BluetoothConnected,
                    checked = client.allowed,
                    onClick = { viewModel.setBluetoothClientAllowed(client.id, !client.allowed) },
                )
            }
        if (viewModel.bluetoothSupported && device.config.bluetooth) {
            Text(
                text =
                stringResource(
                    when (problem) {
                        BleShareProblem.NO_ADAPTER -> Res.string.radio_bridge_ble_no_adapter

                        BleShareProblem.UNSUPPORTED -> Res.string.radio_bridge_ble_unsupported

                        BleShareProblem.OFF -> Res.string.radio_bridge_ble_off

                        BleShareProblem.NO_PERMISSION -> Res.string.radio_bridge_ble_no_permission

                        null ->
                            when (advertising) {
                                true -> Res.string.radio_bridge_ble_visible
                                false -> Res.string.radio_bridge_ble_failed
                                null -> Res.string.radio_bridge_ble_starting
                            }
                    },
                ),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
            )
            BridgeTextField(
                key = device.slotId,
                label = stringResource(Res.string.radio_bridge_ble_name),
                hint = RadioBridgeConfig.DEFAULT_BLUETOOTH_NAME,
                saved = device.config.bluetoothName,
                maxLength = RadioBridgeConfig.MAX_BLUETOOTH_NAME,
            ) { value ->
                viewModel.update(device.slotId) { it.copy(bluetoothName = value) }
            }
        }
        // The limits apply to both ways of sharing.
        if (device.config.enabled || device.config.bluetooth) {
            RadioBridgeLimits(device, onRefresh = { viewModel.refreshConfiguration(device.slotId) }) { change ->
                viewModel.update(device.slotId, change)
            }
        }
    }
}

@Suppress("LongMethod")
@Composable
private fun RadioBridgeDeviceSettings(
    device: RadioBridgeDevice,
    update: ((RadioBridgeConfig) -> RadioBridgeConfig) -> Unit,
) {
    val slotId = device.slotId
    val config = device.config
    if (device.name != null && device.nodeNum != null) {
        NodeChip(
            node = Node(num = device.nodeNum, user = User.Builder().also { it.short_name = device.name }.build()),
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
        )
    } else {
        Text(stringResource(Res.string.radio_bridge_device_number, slotId))
    }
    SwitchListItem(
        text = stringResource(Res.string.radio_bridge_enabled),
        leadingIcon = MeshtasticIcons.Share,
        checked = config.enabled,
        onClick = { update { it.copy(enabled = !it.enabled) } },
    )
    if (!config.enabled) return
    val port = config.portFor(slotId)
    Text(stringResource(Res.string.radio_bridge_address, if (config.lanAccess) "0.0.0.0" else "127.0.0.1", port))
    BridgeTextField(
        key = slotId,
        label = stringResource(Res.string.radio_bridge_port),
        hint = RadioBridgeConfig.defaultPort(slotId).toString(),
        saved = config.port.takeIf { it != 0 }?.toString().orEmpty(),
        maxLength = PORT_DIGITS,
        digitsOnly = true,
    ) { value ->
        update { it.copy(port = (value.toIntOrNull() ?: 0).coerceAtMost(RadioBridgeConfig.MAX_PORT)) }
    }
    SwitchListItem(
        text = stringResource(Res.string.radio_bridge_lan),
        leadingIcon = MeshtasticIcons.Udp,
        checked = config.lanAccess,
        onClick = { update { it.copy(lanAccess = !it.lanAccess) } },
    )
}

@Composable
private fun RadioBridgeLimits(
    device: RadioBridgeDevice,
    onRefresh: () -> Unit,
    update: ((RadioBridgeConfig) -> RadioBridgeConfig) -> Unit,
) {
    val config = device.config
    DropDownPreference(
        title = stringResource(Res.string.radio_bridge_max_clients),
        enabled = true,
        items = RadioBridgeConfig.MAX_CLIENTS_CHOICES.map { it to it.toString() },
        selectedItem = config.maxClients,
        likeInput = true,
        onItemSelected = { value -> update { it.copy(maxClients = value) } },
    )
    DropDownPreference(
        title = stringResource(Res.string.radio_bridge_config_age),
        enabled = true,
        items =
        RadioBridgeConfig.CONFIG_MAX_AGE_CHOICES.map { minutes ->
            minutes to
                when (minutes) {
                    0 -> stringResource(Res.string.radio_bridge_config_age_connection)

                    in 1..MINUTES_IN_HOUR_LESS ->
                        stringResource(Res.string.radio_bridge_config_age_minutes, minutes)

                    else -> stringResource(Res.string.radio_bridge_config_age_hours, minutes / MINUTES_IN_HOUR)
                }
        },
        selectedItem = config.configMaxAgeMinutes,
        likeInput = true,
        onItemSelected = { value -> update { it.copy(configMaxAgeMinutes = value) } },
    )
    ListItem(
        text = stringResource(Res.string.radio_bridge_refresh_now),
        leadingIcon = MeshtasticIcons.Refresh,
        onClick = onRefresh,
    )
    SwitchListItem(
        text = stringResource(Res.string.radio_bridge_read_only),
        leadingIcon = MeshtasticIcons.Visibility,
        checked = config.readOnly,
        onClick = { update { it.copy(readOnly = !it.readOnly) } },
    )
    SwitchListItem(
        text = stringResource(Res.string.radio_bridge_block_admin),
        leadingIcon = MeshtasticIcons.AdminPanelSettings,
        checked = config.blockAdmin,
        onClick = { update { it.copy(blockAdmin = !it.blockAdmin) } },
    )
    SwitchListItem(
        text = stringResource(Res.string.radio_bridge_block_messages),
        leadingIcon = MeshtasticIcons.Message,
        checked = config.blockMessages,
        onClick = { update { it.copy(blockMessages = !it.blockMessages) } },
    )
}

/**
 * The optional password of the bridge. Only its salted hash is saved, so it cannot be read back: a new one is typed
 * over it or it is removed. [onChange] gets the hash, or an empty text for "no password".
 */
@Suppress("LongMethod")
@Composable
private fun BridgePasswordItem(isSet: Boolean, onChange: (String) -> Unit) {
    var asking by remember { mutableStateOf(false) }
    ListItem(
        text = stringResource(Res.string.radio_bridge_password),
        supportingText =
        stringResource(if (isSet) Res.string.radio_bridge_password_on else Res.string.radio_bridge_password_off),
        leadingIcon = MeshtasticIcons.Lock,
        onClick = { asking = true },
    )
    if (!asking) return
    var password by remember { mutableStateOf("") }
    var shown by remember { mutableStateOf(false) }
    AlertDialog(
        onDismissRequest = { asking = false },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(Res.string.radio_bridge_password), modifier = Modifier.weight(1f))
                InfoButton(
                    Res.string.radio_bridge_password,
                    Res.string.radio_bridge_password_info,
                    tint = Color(INFO_YELLOW),
                )
            }
        },
        text = {
            SecretTextField(
                value = password,
                onValueChange = { password = it },
                revealed = shown,
                modifier = Modifier.fillMaxWidth().elementLook(UiOptions.GROUP_INPUT, InputFieldShape),
                placeholder = { Text(stringResource(Res.string.radio_bridge_password_hint)) },
                trailingIcon = {
                    IconButton(onClick = { shown = !shown }) {
                        Icon(
                            if (shown) MeshtasticIcons.VisibilityOff else MeshtasticIcons.Visibility,
                            contentDescription = stringResource(Res.string.radio_bridge_password_show),
                        )
                    }
                },
                inputTransformation = utf8ByteLimit(BridgePassword.MAX_BYTES),
            )
        },
        confirmButton = {
            Button(
                onClick = {
                    Logger.i { "Multiplexer: a password was set" }
                    onChange(BridgePassword.hash(password))
                    asking = false
                },
                enabled = password.isNotEmpty(),
            ) {
                Text(stringResource(Res.string.save))
            }
        },
        dismissButton = {
            if (isSet) {
                TextButton(
                    onClick = {
                        Logger.i { "Multiplexer: the password was removed" }
                        onChange("")
                        asking = false
                    },
                ) {
                    Text(stringResource(Res.string.radio_bridge_password_remove))
                }
            }
            TextButton(onClick = { asking = false }) { Text(stringResource(Res.string.cancel)) }
        },
    )
}

/**
 * A text field with the look of the message field. It keeps its own text while typing: the saved value comes back later
 * than the next key, and writing it into the field moved the cursor.
 */
@Composable
private fun BridgeTextField(
    key: Int,
    label: String,
    hint: String,
    saved: String,
    maxLength: Int,
    digitsOnly: Boolean = false,
    onChange: (String) -> Unit,
) {
    var text by remember(key) { mutableStateOf(saved) }
    var focused by remember { mutableStateOf(false) }
    SideEffect(saved) { if (!focused) text = saved }
    OutlinedTextField(
        value = text,
        onValueChange = { new ->
            val value = (if (digitsOnly) new.filter(Char::isDigit) else new).take(maxLength)
            text = value
            onChange(value)
        },
        modifier =
        Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .elementLook(UiOptions.GROUP_INPUT, InputFieldShape)
            .onFocusChanged { focused = it.isFocused },
        prefix = { Text("$label: ") },
        placeholder = { Text(hint) },
        singleLine = true,
        shape = InputFieldShape,
        colors = inputFieldColors(),
        keyboardOptions = KeyboardOptions(keyboardType = if (digitsOnly) KeyboardType.Number else KeyboardType.Text),
    )
}

private const val PORT_DIGITS = 5
private const val CLIENT_TAIL = 5
private const val MINUTES_IN_HOUR = 60
private const val MINUTES_IN_HOUR_LESS = 59

private const val INFO_YELLOW = 0xFFF5C839
