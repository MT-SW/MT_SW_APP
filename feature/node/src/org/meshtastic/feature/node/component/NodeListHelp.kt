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
@file:Suppress("LongMethod")

package org.meshtastic.feature.node.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.connections
import org.meshtastic.core.resources.node_layout_help_signal_bad
import org.meshtastic.core.resources.node_layout_help_signal_fair
import org.meshtastic.core.resources.node_layout_help_signal_good
import org.meshtastic.core.resources.node_layout_help_signal_indicator
import org.meshtastic.core.resources.node_layout_help_signal_none
import org.meshtastic.core.resources.node_layout_signal_quality_indicator
import org.meshtastic.core.resources.node_list_help_battery_external
import org.meshtastic.core.resources.node_list_help_battery_full
import org.meshtastic.core.resources.node_list_help_battery_low
import org.meshtastic.core.resources.node_list_help_battery_medium
import org.meshtastic.core.resources.node_list_help_battery_title
import org.meshtastic.core.resources.node_list_help_battery_unknown
import org.meshtastic.core.resources.node_list_help_hops_body
import org.meshtastic.core.resources.node_list_help_hops_title
import org.meshtastic.core.resources.node_list_help_node_details
import org.meshtastic.core.resources.node_list_help_roles_title
import org.meshtastic.core.resources.node_list_help_title
import org.meshtastic.core.resources.schema_device_role_client_base_description
import org.meshtastic.core.resources.schema_device_role_client_description
import org.meshtastic.core.resources.schema_device_role_client_hidden_description
import org.meshtastic.core.resources.schema_device_role_client_mute_description
import org.meshtastic.core.resources.schema_device_role_lost_and_found_description
import org.meshtastic.core.resources.schema_device_role_router_description
import org.meshtastic.core.resources.schema_device_role_router_late_description
import org.meshtastic.core.resources.schema_device_role_sensor_description
import org.meshtastic.core.resources.schema_device_role_tak_description
import org.meshtastic.core.resources.schema_device_role_tak_tracker_description
import org.meshtastic.core.resources.schema_device_role_tracker_description
import org.meshtastic.core.resources.security
import org.meshtastic.core.ui.component.ConnectionActivityLegendItems
import org.meshtastic.core.ui.component.ConnectionStatusLegendItems
import org.meshtastic.core.ui.component.MaterialBatteryInfo
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.Quality
import org.meshtastic.core.ui.component.RSSI_BAD_THRESHOLD
import org.meshtastic.core.ui.component.RSSI_FAIR_THRESHOLD
import org.meshtastic.core.ui.component.RSSI_GOOD_THRESHOLD
import org.meshtastic.core.ui.component.SecurityLegendItems
import org.meshtastic.core.ui.component.crossRoom
import org.meshtastic.core.ui.component.formatThreshold
import org.meshtastic.core.ui.component.snrBands
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.label
import org.meshtastic.core.ui.icon.role
import org.meshtastic.core.ui.util.LocalModemPreset
import org.meshtastic.proto.Config

private const val ICON_SIZE = 24

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NodeListHelp(onDismiss: () -> Unit) {
    val sheetState =
        rememberBottomSheetState(
            initialValue = SheetValue.Hidden,
            enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
        )
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        val barScroll = rememberScrollState()
        Box {
            Column(
                modifier =
                Modifier.fillMaxWidth()
                    .verticalScrollWithBar(barScroll, sideMargin = 16.dp)
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    text = stringResource(Res.string.node_list_help_title),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.crossRoom(36.dp).semantics { heading() },
                )

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.security),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )

                SecurityLegendItems()

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.connections),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )

                ConnectionStatusLegendItems()

                ConnectionActivityLegendItems()

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.node_list_help_node_details),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )

                val bands = LocalModemPreset.current.snrBands()
                val snrGood = formatThreshold(bands.good)
                val snrFair = formatThreshold(bands.fair)
                val snrBad = formatThreshold(bands.bad)
                SignalQualityEntry(
                    Quality.GOOD,
                    stringResource(Res.string.node_layout_help_signal_good, snrGood, RSSI_GOOD_THRESHOLD.toString()),
                )
                SignalQualityEntry(
                    Quality.FAIR,
                    stringResource(
                        Res.string.node_layout_help_signal_fair,
                        snrFair,
                        snrGood,
                        RSSI_FAIR_THRESHOLD.toString(),
                        RSSI_GOOD_THRESHOLD.toString(),
                    ),
                )
                SignalQualityEntry(
                    Quality.BAD,
                    stringResource(
                        Res.string.node_layout_help_signal_bad,
                        snrBad,
                        snrFair,
                        RSSI_BAD_THRESHOLD.toString(),
                        RSSI_FAIR_THRESHOLD.toString(),
                    ),
                )
                SignalQualityEntry(
                    Quality.NONE,
                    stringResource(Res.string.node_layout_help_signal_none, snrBad, RSSI_BAD_THRESHOLD.toString()),
                )

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.node_layout_signal_quality_indicator),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )
                Text(
                    text = stringResource(Res.string.node_layout_help_signal_indicator),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.node_list_help_hops_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )
                Text(
                    text = stringResource(Res.string.node_list_help_hops_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.node_list_help_battery_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )
                BatteryEntry(
                    level = BATTERY_SAMPLE_FULL,
                    description = stringResource(Res.string.node_list_help_battery_full),
                )
                BatteryEntry(
                    level = BATTERY_SAMPLE_MEDIUM,
                    description = stringResource(Res.string.node_list_help_battery_medium),
                )
                BatteryEntry(
                    level = BATTERY_SAMPLE_LOW,
                    description = stringResource(Res.string.node_list_help_battery_low),
                )
                BatteryEntry(
                    level = BATTERY_SAMPLE_EXTERNAL,
                    description = stringResource(Res.string.node_list_help_battery_external),
                )
                BatteryEntry(level = null, description = stringResource(Res.string.node_list_help_battery_unknown))

                HorizontalDivider()

                Text(
                    text = stringResource(Res.string.node_list_help_roles_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.semantics { heading() },
                )

                roleHelpEntries.forEach { (role, descRes) -> RoleEntry(role, stringResource(descRes)) }
            }
        }
    }
}

@Composable
private fun SignalQualityEntry(quality: Quality, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = vectorResource(quality.icon),
            contentDescription = stringResource(quality.nameRes),
            modifier = Modifier.size(ICON_SIZE.dp),
            tint = quality.color(),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = stringResource(quality.nameRes), style = MaterialTheme.typography.titleSmall)
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

private const val BATTERY_SAMPLE_FULL = 85
private const val BATTERY_SAMPLE_MEDIUM = 35
private const val BATTERY_SAMPLE_LOW = 10
private const val BATTERY_SAMPLE_EXTERNAL = 101
private const val BATTERY_ENTRY_WIDTH = 72

/** One battery indicator exactly as the node list draws it, with what its colour means. */
@Composable
private fun BatteryEntry(level: Int?, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.width(BATTERY_ENTRY_WIDTH.dp)) { MaterialBatteryInfo(level = level) }
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
    }
}

private val roleHelpEntries =
    listOf(
        Config.DeviceConfig.Role.CLIENT to Res.string.schema_device_role_client_description,
        Config.DeviceConfig.Role.CLIENT_BASE to Res.string.schema_device_role_client_base_description,
        Config.DeviceConfig.Role.CLIENT_MUTE to Res.string.schema_device_role_client_mute_description,
        Config.DeviceConfig.Role.ROUTER to Res.string.schema_device_role_router_description,
        Config.DeviceConfig.Role.TRACKER to Res.string.schema_device_role_tracker_description,
        Config.DeviceConfig.Role.SENSOR to Res.string.schema_device_role_sensor_description,
        Config.DeviceConfig.Role.TAK to Res.string.schema_device_role_tak_description,
        Config.DeviceConfig.Role.CLIENT_HIDDEN to Res.string.schema_device_role_client_hidden_description,
        Config.DeviceConfig.Role.LOST_AND_FOUND to Res.string.schema_device_role_lost_and_found_description,
        Config.DeviceConfig.Role.TAK_TRACKER to Res.string.schema_device_role_tak_tracker_description,
        Config.DeviceConfig.Role.ROUTER_LATE to Res.string.schema_device_role_router_late_description,
    )

@Composable
private fun RoleEntry(role: Config.DeviceConfig.Role, description: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = MeshtasticIcons.role(role),
            contentDescription = stringResource(role.label),
            modifier = Modifier.size(ICON_SIZE.dp),
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(text = stringResource(role.label), style = MaterialTheme.typography.titleSmall)
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
