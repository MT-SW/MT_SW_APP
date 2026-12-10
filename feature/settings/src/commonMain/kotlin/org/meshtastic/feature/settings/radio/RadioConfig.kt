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
@file:Suppress(
    "ComposableParamOrder",
    "LambdaParameterInRestartableEffect",
    "ParameterNaming",
    "UnnecessaryLaunchedEffect",
)

package org.meshtastic.feature.settings.radio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.domain.usecase.settings.SnifferControlUseCase
import org.meshtastic.core.navigation.DiscoveryRoute
import org.meshtastic.core.navigation.FirmwareRoute
import org.meshtastic.core.navigation.Route
import org.meshtastic.core.navigation.SettingsRoute
import org.meshtastic.core.repository.ConnectionIdentity
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.administration
import org.meshtastic.core.resources.advanced_title
import org.meshtastic.core.resources.app_database_backup_no_device
import org.meshtastic.core.resources.backup_app_database
import org.meshtastic.core.resources.backup_app_settings
import org.meshtastic.core.resources.backup_restore
import org.meshtastic.core.resources.clean_node_database_title
import org.meshtastic.core.resources.configuration
import org.meshtastic.core.resources.connect_radio_to_change_settings
import org.meshtastic.core.resources.debug_panel
import org.meshtastic.core.resources.device_configuration
import org.meshtastic.core.resources.discovery_local_mesh
import org.meshtastic.core.resources.export_configuration
import org.meshtastic.core.resources.factory_reset
import org.meshtastic.core.resources.firmware_standalone_title
import org.meshtastic.core.resources.firmware_update_title
import org.meshtastic.core.resources.ic_power_settings_new
import org.meshtastic.core.resources.ic_restart_alt
import org.meshtastic.core.resources.ic_restore
import org.meshtastic.core.resources.ic_schedule
import org.meshtastic.core.resources.ic_storage
import org.meshtastic.core.resources.ic_system_update
import org.meshtastic.core.resources.import_configuration
import org.meshtastic.core.resources.merge_app_database
import org.meshtastic.core.resources.message_device_managed
import org.meshtastic.core.resources.module_settings
import org.meshtastic.core.resources.mt_sw_features_title
import org.meshtastic.core.resources.nodedb_reset
import org.meshtastic.core.resources.reboot
import org.meshtastic.core.resources.reboot_into_dfu
import org.meshtastic.core.resources.restore_app_database
import org.meshtastic.core.resources.restore_app_settings
import org.meshtastic.core.resources.set_time
import org.meshtastic.core.resources.shutdown
import org.meshtastic.core.resources.sniffer_settings_title
import org.meshtastic.core.resources.tak_server
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.icon.AdminPanelSettings
import org.meshtastic.core.ui.icon.AppSettingsAlt
import org.meshtastic.core.ui.icon.BugReport
import org.meshtastic.core.ui.icon.ChevronRight
import org.meshtastic.core.ui.icon.CleaningServices
import org.meshtastic.core.ui.icon.Download
import org.meshtastic.core.ui.icon.Language
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PermScanWifi
import org.meshtastic.core.ui.icon.Rssi
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.icon.SystemUpdate
import org.meshtastic.core.ui.icon.Tune
import org.meshtastic.core.ui.icon.Upload
import org.meshtastic.feature.settings.component.ExpressiveSection
import org.meshtastic.feature.settings.navigation.ConfigRoute
import org.meshtastic.feature.settings.radio.setup.radioSetupRowTitle
import org.meshtastic.feature.settings.settingsPlatform
import org.meshtastic.proto.Config.LoRaConfig.RegionCode

@Composable
fun RadioConfigItemList(
    state: RadioConfigState,
    isManaged: Boolean,
    connectionIdentity: ConnectionIdentity?,
    isOtaCapable: Boolean = false,
    onRouteClick: (Enum<*>) -> Unit = {},
    onImport: () -> Unit = {},
    onExport: () -> Unit = {},
    databaseBackupAvailable: Boolean = true,
    onBackupDatabase: () -> Unit = {},
    onRestoreDatabase: () -> Unit = {},
    onMergeDatabase: () -> Unit = {},
    onNavigate: (Route) -> Unit,
    onSetSnifferEnabled: (Boolean) -> Unit = {},
    onClearResponse: () -> Unit = {},
) {
    val waiting = state.responseState.isWaiting()
    val enabled = radioActionRowsEnabled(state.connected, waiting, isManaged)
    val readable = radioConfigRowsReadable(state.connected, state.isLocal, waiting, isManaged)
    val snifferLoading = state.snifferLoading
    // Sniffer is no longer a ModuleConfig section (our abandoned fork's nodemodadmin field) -- it's answered
    // on demand over port 354 (see SnifferControlUseCase), so "supported" is now: either RadioConfigViewModel has
    // already heard a RESPONSE_SNIFFER_STATE from this connection, or the connected firmware's own fw+ edition
    // version (RESPONSE_FW_PLUS_VERSION) is at or past MIN_FW_PLUS_VERSION_FOR_SNIFFER -- letting fw+ builds that
    // know they support Sniffer say so immediately, instead of waiting out the state-request timeout below. A
    // firmware that answers neither settles to false once that timeout elapses.
    // Sniffer is only ever switched from the connected phone, so a remote node never offers it.
    val snifferSupported =
        state.isLocal &&
            (
                state.snifferEnabled != null ||
                    (state.fwPlusVersion?.let { it >= SnifferControlUseCase.MIN_FW_PLUS_VERSION_FOR_SNIFFER } == true)
                )

    LaunchedEffect(state.responseState) {
        if (state.responseState is ResponseState.Success || state.responseState is ResponseState.Error) {
            onClearResponse()
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        ExpressiveSection(title = stringResource(Res.string.configuration)) {
            if (isManaged) {
                ManagedMessage()
            } else if (!state.connected && state.isLocal) {
                Text(
                    text = stringResource(Res.string.connect_radio_to_change_settings),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (state.isLocal) {
                SetUpRadioContent(state.radioConfig.lora?.region, enabled, connectionIdentity, onNavigate)
            }
            RadioConfigContent(readable, onRouteClick)
            DeviceConfigContent(readable, onNavigate)
            ModuleSettingsContent(readable, onNavigate)
            AdministrationContent(enabled, onNavigate)
        }

        if (state.isLocal) {
            AdvancedSection(
                isManaged = isManaged,
                isOtaCapable = isOtaCapable,
                enabled = enabled,
                onNavigate = onNavigate,
                snifferEnabled = state.snifferEnabled == true,
                snifferLoading = snifferLoading,
                snifferSupported = snifferSupported,
                onSetSnifferEnabled = onSetSnifferEnabled,
            )
            BackupRestoreSection(
                isManaged = isManaged,
                enabled = enabled,
                onImport = onImport,
                onExport = onExport,
                databaseBackupAvailable = databaseBackupAvailable,
                onBackupDatabase = onBackupDatabase,
                onRestoreDatabase = onRestoreDatabase,
                onMergeDatabase = onMergeDatabase,
            )
        }
    }
}

/** Rows that open an editor: the local radio's stored snapshot stays readable while disconnected. */
internal fun radioConfigRowsReadable(connected: Boolean, isLocal: Boolean, isWaiting: Boolean, isManaged: Boolean) =
    (connected || isLocal) && !isWaiting && !isManaged

/** Rows that act on the radio itself and need a live connection. */
internal fun radioActionRowsEnabled(connected: Boolean, isWaiting: Boolean, isManaged: Boolean) =
    connected && !isWaiting && !isManaged

@Composable
private fun ColumnScope.RadioConfigContent(enabled: Boolean, onRouteClick: (Enum<*>) -> Unit) {
    ConfigRoute.radioConfigRoutes.forEach {
        ListItem(
            text = stringResource(it.title),
            leadingIcon = it.icon?.let { res -> vectorResource(res) },
            enabled = enabled,
        ) {
            onRouteClick(it)
        }
    }
}

/** The guided setup, local only: it is bound to the connected radio's address and never writes to a remote node. */
@Composable
private fun ColumnScope.SetUpRadioContent(
    region: RegionCode?,
    enabled: Boolean,
    identity: ConnectionIdentity?,
    onNavigate: (Route) -> Unit,
) {
    ListItem(
        text = stringResource(radioSetupRowTitle(region)),
        leadingIcon = MeshtasticIcons.Language,
        trailingIcon = MeshtasticIcons.ChevronRight,
        enabled = enabled && identity != null,
    ) {
        onNavigate(SettingsRoute.RadioSetup(identity?.address))
    }
}

@Composable
private fun ColumnScope.DeviceConfigContent(enabled: Boolean, onNavigate: (Route) -> Unit) {
    ListItem(
        text = stringResource(Res.string.device_configuration),
        leadingIcon = MeshtasticIcons.AppSettingsAlt,
        trailingIcon = MeshtasticIcons.ChevronRight,
        enabled = enabled,
    ) {
        onNavigate(SettingsRoute.DeviceConfiguration)
    }
}

@Composable
private fun ColumnScope.ModuleSettingsContent(enabled: Boolean, onNavigate: (Route) -> Unit) {
    ListItem(
        text = stringResource(Res.string.module_settings),
        leadingIcon = MeshtasticIcons.Settings,
        trailingIcon = MeshtasticIcons.ChevronRight,
        enabled = enabled,
    ) {
        onNavigate(SettingsRoute.ModuleConfiguration)
    }
}

@Composable
private fun BackupRestoreSection(
    isManaged: Boolean,
    enabled: Boolean,
    onImport: () -> Unit,
    onExport: () -> Unit,
    databaseBackupAvailable: Boolean,
    onBackupDatabase: () -> Unit,
    onRestoreDatabase: () -> Unit,
    onMergeDatabase: () -> Unit,
) {
    ExpressiveSection(title = stringResource(Res.string.backup_restore)) {
        if (isManaged) {
            ManagedMessage()
        }

        ListItem(
            text = stringResource(Res.string.import_configuration),
            leadingIcon = MeshtasticIcons.Download,
            enabled = enabled,
            onClick = onImport,
        )
        ListItem(
            text = stringResource(Res.string.export_configuration),
            leadingIcon = MeshtasticIcons.Upload,
            enabled = enabled,
            onClick = onExport,
        )
        if (!databaseBackupAvailable) {
            Text(
                text = stringResource(Res.string.app_database_backup_no_device),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        ListItem(
            text = stringResource(Res.string.backup_app_database),
            leadingIcon = MeshtasticIcons.Upload,
            enabled = databaseBackupAvailable,
            onClick = onBackupDatabase,
        )
        ListItem(
            text = stringResource(Res.string.restore_app_database),
            leadingIcon = MeshtasticIcons.Download,
            enabled = databaseBackupAvailable,
            onClick = onRestoreDatabase,
        )
        ListItem(
            text = stringResource(Res.string.merge_app_database),
            leadingIcon = MeshtasticIcons.Download,
            enabled = databaseBackupAvailable,
            onClick = onMergeDatabase,
        )
        val settingsBackup = rememberSettingsBackupActions()
        ListItem(
            text = stringResource(Res.string.backup_app_settings),
            leadingIcon = MeshtasticIcons.Upload,
            onClick = settingsBackup.onBackupAll,
        )
        ListItem(
            text = stringResource(Res.string.restore_app_settings),
            leadingIcon = MeshtasticIcons.Download,
            onClick = settingsBackup.onRestoreAll,
        )
    }
}

@Composable
private fun ColumnScope.AdministrationContent(enabled: Boolean, onNavigate: (Route) -> Unit) {
    ListItem(
        text = stringResource(Res.string.administration),
        leadingIcon = MeshtasticIcons.AdminPanelSettings,
        trailingIcon = MeshtasticIcons.ChevronRight,
        leadingIconTint = MaterialTheme.colorScheme.error,
        textColor = MaterialTheme.colorScheme.error,
        trailingIconTint = MaterialTheme.colorScheme.error,
        enabled = enabled,
    ) {
        onNavigate(SettingsRoute.Administration)
    }
}

@Composable
@Suppress("UNUSED_PARAMETER") // sniffer_* params kept for call-site stability; the Sniffer screen now owns this logic
private fun AdvancedSection(
    isManaged: Boolean,
    isOtaCapable: Boolean,
    enabled: Boolean,
    onNavigate: (Route) -> Unit,
    snifferEnabled: Boolean,
    snifferLoading: Boolean,
    snifferSupported: Boolean,
    onSetSnifferEnabled: (Boolean) -> Unit,
) {
    ExpressiveSection(title = stringResource(Res.string.advanced_title)) {
        if (isManaged) {
            ManagedMessage()
        }

        // MT_SW features (translator, assistant, ...) sit at the top so they are quick to find.
        ListItem(
            text = stringResource(Res.string.mt_sw_features_title),
            leadingIcon = MeshtasticIcons.Tune,
            onClick = { onNavigate(SettingsRoute.MtSwFeatures) },
        )

        if (isOtaCapable && settingsPlatform.firmware) {
            ListItem(
                text = stringResource(Res.string.firmware_update_title),
                leadingIcon = MeshtasticIcons.SystemUpdate,
                enabled = enabled,
                onClick = { onNavigate(FirmwareRoute.FirmwareUpdate) },
            )
        }

        // Without a device that can be updated here, the cable update of a port chosen by hand stays reachable.
        if (!isOtaCapable && settingsPlatform.firmware) {
            ListItem(
                text = stringResource(Res.string.firmware_standalone_title),
                leadingIcon = MeshtasticIcons.SystemUpdate,
                onClick = { onNavigate(FirmwareRoute.FirmwareUpdate) },
            )
        }

        ListItem(
            text = stringResource(Res.string.clean_node_database_title),
            leadingIcon = MeshtasticIcons.CleaningServices,
            enabled = enabled,
            onClick = { onNavigate(SettingsRoute.CleanNodeDb) },
        )

        if (settingsPlatform.tak) {
            ListItem(
                text = stringResource(Res.string.tak_server),
                leadingIcon = MeshtasticIcons.Settings,
                enabled = enabled,
                onClick = { onNavigate(SettingsRoute.TakServer) },
            )
        }

        if (settingsPlatform.localMeshDiscovery) {
            ListItem(
                text = stringResource(Res.string.discovery_local_mesh),
                leadingIcon = MeshtasticIcons.PermScanWifi,
                enabled = enabled,
                onClick = { onNavigate(DiscoveryRoute.DiscoveryGraph) },
            )
        }

        // Always enabled so logs stay reachable with no radio attached. Anything on this route that
        // is NOT read-only must gate itself: it does not inherit `enabled` (see DisplayMirrorViewModel).
        ListItem(
            text = stringResource(Res.string.debug_panel),
            leadingIcon = MeshtasticIcons.BugReport,
            onClick = { onNavigate(SettingsRoute.DebugPanel) },
        )

        // Radio + MQTT Sniffer live together on one combined settings screen now -- see SnifferSettingsScreen.
        ListItem(
            text = stringResource(Res.string.sniffer_settings_title),
            leadingIcon = MeshtasticIcons.Rssi,
            enabled = enabled,
            onClick = { onNavigate(SettingsRoute.Sniffer) },
        )
    }
}

enum class AdminRoute(val icon: DrawableResource, val title: StringResource) {
    SET_TIME(Res.drawable.ic_schedule, Res.string.set_time),
    REBOOT(Res.drawable.ic_restart_alt, Res.string.reboot),
    REBOOT_DFU(Res.drawable.ic_system_update, Res.string.reboot_into_dfu),
    SHUTDOWN(Res.drawable.ic_power_settings_new, Res.string.shutdown),
    FACTORY_RESET(Res.drawable.ic_restore, Res.string.factory_reset),
    NODEDB_RESET(Res.drawable.ic_storage, Res.string.nodedb_reset),
}

@Composable
private fun ManagedMessage() {
    Text(
        text = stringResource(Res.string.message_device_managed),
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        color = MaterialTheme.colorScheme.error,
    )
}
