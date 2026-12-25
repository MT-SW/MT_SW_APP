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
package org.meshtastic.feature.connections.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.rememberResourceEnvironment
import org.meshtastic.core.common.profile.PlaceView
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.repository.badgeFor
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.action_select_device
import org.meshtastic.core.resources.add
import org.meshtastic.core.resources.bluetooth
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.network
import org.meshtastic.core.resources.remove
import org.meshtastic.core.resources.rssi
import org.meshtastic.core.resources.serial
import org.meshtastic.core.ui.component.LocalAppBarExtras
import org.meshtastic.core.ui.component.NodeChip
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.RadioButton
import org.meshtastic.core.ui.component.Rssi
import org.meshtastic.core.ui.component.SwitchMotion
import org.meshtastic.core.ui.component.buttonsOnLeft
import org.meshtastic.core.ui.component.rowSlots
import org.meshtastic.core.ui.icon.Add
import org.meshtastic.core.ui.icon.Bluetooth
import org.meshtastic.core.ui.icon.BluetoothConnected
import org.meshtastic.core.ui.icon.BluetoothSearching
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Usb
import org.meshtastic.core.ui.icon.Wifi
import org.meshtastic.feature.connections.model.DeviceListEntry
import org.meshtastic.proto.User
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.isInProgress
import kotlin.time.Duration.Companion.seconds

private val RSSI_UPDATE_RATE = 2.seconds

@Suppress("LongMethod", "CyclomaticComplexMethod")
@Composable
fun DeviceListItem(
    connectionState: ConnectionState,
    device: DeviceListEntry,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
    onDelete: (() -> Unit)? = null,
    rssi: Int? = null,
) {
    // Throttle the RSSI updates to match the connected device polling rate. The value stays nullable end-to-end:
    // 0 dBm is the strongest reading on this scale, so defaulting to it would render an unknown signal as excellent.
    // Keyed by address so a recycled list slot drops the previous device's reading instead of showing it for a tick.
    var displayedRssi by remember(device.address) { mutableStateOf(rssi) }
    val currentRssi by rememberUpdatedState(rssi)
    LaunchedEffect(device.address) {
        while (true) {
            delay(RSSI_UPDATE_RATE)
            displayedRssi = currentRssi
        }
    }

    val icon =
        when (device) {
            is DeviceListEntry.Ble ->
                if (connectionState is ConnectionState.Connected) {
                    MeshtasticIcons.BluetoothConnected
                } else if (connectionState.isInProgress) {
                    MeshtasticIcons.BluetoothSearching
                } else {
                    MeshtasticIcons.Bluetooth
                }

            is DeviceListEntry.Usb -> MeshtasticIcons.Usb

            is DeviceListEntry.Tcp -> MeshtasticIcons.Wifi

            is DeviceListEntry.Mock -> MeshtasticIcons.Add

            is DeviceListEntry.Replay -> MeshtasticIcons.Add
        }

    // getStringSuspend, as in ConnectionsScreen, so composition never blocks on the resource cache.
    val resourceEnvironment = rememberResourceEnvironment()
    val descriptionRes =
        when (device) {
            is DeviceListEntry.Ble -> Res.string.bluetooth
            is DeviceListEntry.Usb -> Res.string.serial
            is DeviceListEntry.Tcp -> Res.string.network
            is DeviceListEntry.Mock -> Res.string.add
            is DeviceListEntry.Replay -> Res.string.add
        }
    val contentDescription by
        produceState<String?>(null, descriptionRes, resourceEnvironment) {
            value = getStringSuspend(resourceEnvironment, descriptionRes)
        }
    val selectLabel by
        produceState<String?>(null, resourceEnvironment) {
            value = getStringSuspend(resourceEnvironment, Res.string.action_select_device)
        }
    val rssiLabel by
        produceState<String?>(null, resourceEnvironment) {
            value = getStringSuspend(resourceEnvironment, Res.string.rssi)
        }
    val removeLabel by
        produceState<String?>(null, resourceEnvironment) {
            value = getStringSuspend(resourceEnvironment, Res.string.remove)
        }
    val isSelected = connectionState is ConnectionState.Connected
    // MT_SW: a device open in another window or tab is named as such and cannot be chosen.
    val elsewhere by RadioClaimControls.elsewhere.collectAsStateWithLifecycle()
    val taken = RadioClaimControls.key(device.fullAddress) in elsewhere

    val iconTint =
        if (connectionState is ConnectionState.Connected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        }

    val chosen: @Composable () -> Unit = {
        SwitchMotion(targetState = connectionState.isInProgress) { inProgress ->
            if (inProgress) {
                ProgressSpinner(size = 32.dp)
            } else {
                if (!taken) RadioButton(selected = connectionState is ConnectionState.Connected, onClick = null)
            }
        }
    }
    val deviceIcon: @Composable () -> Unit = {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(32.dp),
            tint = iconTint,
        )
    }
    // MT_SW: for the left-handed the dot stands first; the signal strength stays at the end.
    val left = buttonsOnLeft()
    val slots = rowSlots(chosen, deviceIcon)

    ListItem(
        selected = isSelected,
        onClick = { if (!taken) onSelect() },
        onLongClick = onDelete,
        onLongClickLabel = if (onDelete != null) removeLabel else null,
        modifier =
        modifier.fillMaxWidth().padding(vertical = 4.dp).semantics {
            onClick(label = selectLabel, action = null)
        },
        leadingContent = if (left) slots.leading else deviceIcon,
        supportingContent = {
            Column {
                Text(text = device.displayAddress, style = MaterialTheme.typography.bodyLarge)
                if (taken) ShownWhereText(PlaceView.OtherWindow)
            }
        },
        trailingContent = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                if (rssi != null) {
                    Rssi(rssi = displayedRssi, label = rssiLabel.orEmpty())
                }

                if (!left) chosen()
            }
        },
        colors =
        ListItemDefaults.colors(
            containerColor = Color.Transparent,
            selectedContainerColor = Color.Transparent,
            selectedContentColor = MaterialTheme.colorScheme.onSurface,
            selectedLeadingContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            selectedTrailingContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            selectedSupportingContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
    ) {
        DeviceHeadline(device = device)
    }
}

/**
 * Headline for a device row. When we have a [DeviceListEntry.node] in the local DB (i.e. we've previously connected and
 * learned the device's mesh identity), render the colored [NodeChip] alongside the node's **long name** so users can
 * distinguish devices that share a similar short/advertised name (see #5808). Otherwise fall back to the raw advertised
 * name. The name is allowed to wrap to two lines so long names are legible rather than truncated at a single line.
 */
@Suppress("UnnecessaryLaunchedEffect")
@Composable
private fun DeviceHeadline(device: DeviceListEntry) {
    // A node found in the database of the device in use, else the plate read from the device's own saved database
    // (the other devices are not in the node list of the one in use).
    val radios = LocalAppBarExtras.current.radios
    LaunchedEffect(device.fullAddress, device.node == null) {
        if (device.node == null) radios.onReadBadge(device.fullAddress)
    }
    val badge = radios.state.badges.badgeFor(device.fullAddress)?.takeIf { it.shortName.isNotBlank() }
    val node =
        device.node
            ?: badge?.let {
                Node(num = it.nodeNum, user = User.Builder().also { user -> user.short_name = it.shortName }.build())
            }
    if (node != null) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            NodeChip(node = node)
            DeviceName(
                text = node.effectiveLongName.ifBlank { device.name.removeIdSuffix() },
                modifier = Modifier.weight(1f),
            )
        }
    } else {
        DeviceName(text = device.name)
    }
}

@Composable
private fun DeviceName(text: String, modifier: Modifier = Modifier) {
    Text(
        modifier = modifier,
        text = text,
        style = MaterialTheme.typography.titleLarge,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
    )
}

// A device with no long name yet is listed by its address; the "_" and id that discovery adds are left off, the plate
// already stands for the device.
private val ID_SUFFIX = Regex("_[0-9a-fA-F]{8}$")

private fun String.removeIdSuffix(): String = replace(ID_SUFFIX, "")
