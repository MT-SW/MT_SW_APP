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
package org.meshtastic.feature.settings.radio.component

import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject
import org.meshtastic.core.common.state.HiddenFeaturesUnlock
import org.meshtastic.core.domain.usecase.settings.SnifferControlUseCase
import org.meshtastic.core.model.Capabilities
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.schema_telemetry_air_quality_enabled
import org.meshtastic.core.resources.schema_telemetry_air_quality_enabled_description
import org.meshtastic.core.resources.schema_telemetry_air_quality_interval
import org.meshtastic.core.resources.schema_telemetry_air_quality_interval_description
import org.meshtastic.core.resources.schema_telemetry_air_quality_screen_enabled
import org.meshtastic.core.resources.schema_telemetry_air_quality_screen_enabled_description
import org.meshtastic.core.resources.schema_telemetry_device_telemetry_enabled
import org.meshtastic.core.resources.schema_telemetry_device_telemetry_enabled_description
import org.meshtastic.core.resources.schema_telemetry_device_update_interval
import org.meshtastic.core.resources.schema_telemetry_device_update_interval_description
import org.meshtastic.core.resources.schema_telemetry_environment_display_fahrenheit
import org.meshtastic.core.resources.schema_telemetry_environment_display_fahrenheit_description
import org.meshtastic.core.resources.schema_telemetry_environment_measurement_enabled
import org.meshtastic.core.resources.schema_telemetry_environment_measurement_enabled_description
import org.meshtastic.core.resources.schema_telemetry_environment_screen_enabled
import org.meshtastic.core.resources.schema_telemetry_environment_screen_enabled_description
import org.meshtastic.core.resources.schema_telemetry_environment_update_interval
import org.meshtastic.core.resources.schema_telemetry_environment_update_interval_description
import org.meshtastic.core.resources.schema_telemetry_power_measurement_enabled
import org.meshtastic.core.resources.schema_telemetry_power_measurement_enabled_description
import org.meshtastic.core.resources.schema_telemetry_power_screen_enabled
import org.meshtastic.core.resources.schema_telemetry_power_screen_enabled_description
import org.meshtastic.core.resources.schema_telemetry_power_update_interval
import org.meshtastic.core.resources.schema_telemetry_power_update_interval_description
import org.meshtastic.core.resources.telemetry
import org.meshtastic.core.resources.telemetry_config
import org.meshtastic.core.ui.component.SwitchPreference
import org.meshtastic.core.ui.component.TitledCard
import org.meshtastic.feature.settings.navigation.ModuleRoute
import org.meshtastic.feature.settings.radio.RadioConfigViewModel
import org.meshtastic.feature.settings.radio.RebootBehavior
import org.meshtastic.feature.settings.search.SettingsSearchCatalog
import org.meshtastic.feature.settings.util.IntervalConfiguration
import org.meshtastic.feature.settings.util.MIN_BROADCAST_INTERVAL_SECS
import org.meshtastic.feature.settings.util.MIN_DEVICE_METRICS_INTERVAL_SECS
import org.meshtastic.feature.settings.util.intervals
import org.meshtastic.proto.LocalStatsBroadcastConfig
import org.meshtastic.proto.ModuleConfig
import org.meshtastic.proto.air_quality_interval
import org.meshtastic.proto.air_quality_screen_enabled
import org.meshtastic.proto.device_telemetry_enabled
import org.meshtastic.proto.device_update_interval
import org.meshtastic.proto.environment_update_interval
import org.meshtastic.proto.power_update_interval

@Composable
fun TelemetryConfigScreen(viewModel: RadioConfigViewModel, onBack: () -> Unit) {
    val state by viewModel.radioConfigState.collectAsStateWithLifecycle()
    val unlocked by koinInject<HiddenFeaturesUnlock>().unlocked.collectAsStateWithLifecycle()
    val telemetryConfig = state.moduleConfig.telemetry ?: ModuleConfig.TelemetryConfig.Builder().build()
    val formState = rememberConfigState(initialValue = telemetryConfig)

    val firmwareVersion = state.metadata?.firmware_version
    val capabilities = remember(firmwareVersion) { Capabilities(firmwareVersion) }

    // Extra telemetry (the node's own statistics) works only from MT_SW_FIRMWARE v3; on older firmware the card is
    // shown
    // but does not react. It is not part of the module config, but it is saved with the same save bar.
    val localStatsConfig = state.localStatsConfig
    val localStatsSupported =
        localStatsConfig != null ||
            (state.fwPlusVersion ?: 0) >= SnifferControlUseCase.MIN_FW_PLUS_VERSION_FOR_LOCAL_STATS
    var localStatsForm by remember(localStatsConfig) { mutableStateOf(localStatsConfig ?: LocalStatsBroadcastConfig()) }
    val localStatsDirty = localStatsSupported && localStatsConfig != null && localStatsForm != localStatsConfig

    RadioConfigScreenList(
        // Only the node's own statistics changed: they are applied without a restart.
        rebootBehavior =
        if (localStatsDirty && !formState.isDirty) RebootBehavior.MAY_RESTART else RebootBehavior.ALWAYS,
        title = stringResource(Res.string.telemetry),
        onBack = onBack,
        configState = formState,
        enabled = state.connected,
        responseState = state.responseState,
        showConnectPrompt = state.connectPromptVisible,
        onDismissPacketResponse = viewModel::clearPacketResponse,
        saveEnabled = state.connected && !state.localStatsLoading,
        additionalDirtyCheck = { localStatsDirty },
        onDiscard = { localStatsForm = localStatsConfig ?: LocalStatsBroadcastConfig() },
        onSave = {
            if (formState.isDirty) {
                val config = ModuleConfig.Builder().also { wb -> wb.telemetry = it }.build()
                viewModel.setModuleConfig(config)
            }
            if (localStatsDirty) viewModel.setLocalStatsConfig(localStatsForm)
        },
    ) {
        fieldItem(SettingsSearchCatalog.fieldKeys(ModuleRoute.TELEMETRY.route)) {
            TitledCard(title = stringResource(Res.string.telemetry_config)) {
                if (capabilities.offers(ModuleConfig.TelemetryConfig.device_telemetry_enabled)) {
                    SwitchPreference(
                        title = stringResource(Res.string.schema_telemetry_device_telemetry_enabled),
                        modifier = Modifier.settingsField(Res.string.schema_telemetry_device_telemetry_enabled),
                        summary = stringResource(Res.string.schema_telemetry_device_telemetry_enabled_description),
                        checked = formState.value.device_telemetry_enabled,
                        enabled = state.connected,
                        onCheckedChange = {
                            formState.value =
                                formState.value.newBuilder().also { wb -> wb.device_telemetry_enabled = it }.build()
                        },
                        containerColor = CardDefaults.cardColors().containerColor,
                    )
                    HorizontalDivider()
                }
<<<<<<< ours
                val items =
                    IntervalConfiguration.BROADCAST_SHORT.intervals(
                        unlocked,
                        MIN_DEVICE_METRICS_INTERVAL_SECS,
                        formState.value.device_update_interval.toLong(),
                    )
                DropDownPreference(
||||||| base
                val items = remember { IntervalConfiguration.BROADCAST_SHORT.allowedIntervals }
                DropDownPreference(
=======
                IntervalPreference(
>>>>>>> up
                    title = stringResource(Res.string.schema_telemetry_device_update_interval),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_device_update_interval),
                    summary = stringResource(Res.string.schema_telemetry_device_update_interval_description),
                    selectedValue = formState.value.device_update_interval,
                    configuration = IntervalConfiguration.BROADCAST_SHORT,
                    metadata = ModuleConfig.TelemetryConfig.device_update_interval,
                    enabled = state.connected,
                    onValueSelect = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.device_update_interval = it }.build()
                    },
                )
                HorizontalDivider()
                SwitchPreference(
                    title = stringResource(Res.string.schema_telemetry_environment_measurement_enabled),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_environment_measurement_enabled),
                    summary = stringResource(Res.string.schema_telemetry_environment_measurement_enabled_description),
                    checked = formState.value.environment_measurement_enabled,
                    enabled = state.connected,
                    onCheckedChange = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.environment_measurement_enabled = it }.build()
                    },
                    containerColor = CardDefaults.cardColors().containerColor,
                )
                HorizontalDivider()
<<<<<<< ours
                val envItems =
                    IntervalConfiguration.BROADCAST_SHORT.intervals(
                        unlocked,
                        MIN_BROADCAST_INTERVAL_SECS,
                        formState.value.environment_update_interval.toLong(),
                    )
                DropDownPreference(
||||||| base
                val envItems = remember { IntervalConfiguration.BROADCAST_SHORT.allowedIntervals }
                DropDownPreference(
=======
                IntervalPreference(
>>>>>>> up
                    title = stringResource(Res.string.schema_telemetry_environment_update_interval),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_environment_update_interval),
                    summary = stringResource(Res.string.schema_telemetry_environment_update_interval_description),
                    selectedValue = formState.value.environment_update_interval,
                    configuration = IntervalConfiguration.BROADCAST_SHORT,
                    metadata = ModuleConfig.TelemetryConfig.environment_update_interval,
                    enabled = state.connected,
                    onValueSelect = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.environment_update_interval = it }.build()
                    },
                )
                HorizontalDivider()
                SwitchPreference(
                    title = stringResource(Res.string.schema_telemetry_environment_screen_enabled),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_environment_screen_enabled),
                    summary = stringResource(Res.string.schema_telemetry_environment_screen_enabled_description),
                    checked = formState.value.environment_screen_enabled,
                    enabled = state.connected,
                    onCheckedChange = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.environment_screen_enabled = it }.build()
                    },
                    containerColor = CardDefaults.cardColors().containerColor,
                )
                HorizontalDivider()
                SwitchPreference(
                    title = stringResource(Res.string.schema_telemetry_environment_display_fahrenheit),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_environment_display_fahrenheit),
                    summary = stringResource(Res.string.schema_telemetry_environment_display_fahrenheit_description),
                    checked = formState.value.environment_display_fahrenheit,
                    enabled = state.connected,
                    onCheckedChange = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.environment_display_fahrenheit = it }.build()
                    },
                    containerColor = CardDefaults.cardColors().containerColor,
                )
                HorizontalDivider()
                SwitchPreference(
                    title = stringResource(Res.string.schema_telemetry_air_quality_enabled),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_air_quality_enabled),
                    summary = stringResource(Res.string.schema_telemetry_air_quality_enabled_description),
                    checked = formState.value.air_quality_enabled,
                    enabled = state.connected,
                    onCheckedChange = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.air_quality_enabled = it }.build()
                    },
                    containerColor = CardDefaults.cardColors().containerColor,
                )
                HorizontalDivider()
<<<<<<< ours
                val airItems =
                    IntervalConfiguration.BROADCAST_SHORT.intervals(
                        unlocked,
                        MIN_BROADCAST_INTERVAL_SECS,
                        formState.value.air_quality_interval.toLong(),
                    )
                DropDownPreference(
||||||| base
                val airItems = remember { IntervalConfiguration.BROADCAST_SHORT.allowedIntervals }
                DropDownPreference(
=======
                IntervalPreference(
>>>>>>> up
                    title = stringResource(Res.string.schema_telemetry_air_quality_interval),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_air_quality_interval),
                    summary = stringResource(Res.string.schema_telemetry_air_quality_interval_description),
                    selectedValue = formState.value.air_quality_interval,
                    configuration = IntervalConfiguration.BROADCAST_SHORT,
                    metadata = ModuleConfig.TelemetryConfig.air_quality_interval,
                    enabled = state.connected,
                    onValueSelect = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.air_quality_interval = it }.build()
                    },
                )
                HorizontalDivider()
                if (capabilities.offers(ModuleConfig.TelemetryConfig.air_quality_screen_enabled)) {
                    SwitchPreference(
                        title = stringResource(Res.string.schema_telemetry_air_quality_screen_enabled),
                        modifier = Modifier.settingsField(Res.string.schema_telemetry_air_quality_screen_enabled),
                        summary = stringResource(Res.string.schema_telemetry_air_quality_screen_enabled_description),
                        checked = formState.value.air_quality_screen_enabled,
                        enabled = state.connected,
                        onCheckedChange = {
                            formState.value =
                                formState.value.newBuilder().also { wb -> wb.air_quality_screen_enabled = it }.build()
                        },
                        containerColor = CardDefaults.cardColors().containerColor,
                    )
                    HorizontalDivider()
                }
                SwitchPreference(
                    title = stringResource(Res.string.schema_telemetry_power_measurement_enabled),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_power_measurement_enabled),
                    summary = stringResource(Res.string.schema_telemetry_power_measurement_enabled_description),
                    checked = formState.value.power_measurement_enabled,
                    enabled = state.connected,
                    onCheckedChange = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.power_measurement_enabled = it }.build()
                    },
                    containerColor = CardDefaults.cardColors().containerColor,
                )
                HorizontalDivider()
<<<<<<< ours
                val powerItems =
                    IntervalConfiguration.BROADCAST_SHORT.intervals(
                        unlocked,
                        MIN_BROADCAST_INTERVAL_SECS,
                        formState.value.power_update_interval.toLong(),
                    )
                DropDownPreference(
||||||| base
                val powerItems = remember { IntervalConfiguration.BROADCAST_SHORT.allowedIntervals }
                DropDownPreference(
=======
                IntervalPreference(
>>>>>>> up
                    title = stringResource(Res.string.schema_telemetry_power_update_interval),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_power_update_interval),
                    summary = stringResource(Res.string.schema_telemetry_power_update_interval_description),
                    selectedValue = formState.value.power_update_interval,
                    configuration = IntervalConfiguration.BROADCAST_SHORT,
                    metadata = ModuleConfig.TelemetryConfig.power_update_interval,
                    enabled = state.connected,
                    onValueSelect = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.power_update_interval = it }.build()
                    },
                )
                HorizontalDivider()
                SwitchPreference(
                    title = stringResource(Res.string.schema_telemetry_power_screen_enabled),
                    modifier = Modifier.settingsField(Res.string.schema_telemetry_power_screen_enabled),
                    summary = stringResource(Res.string.schema_telemetry_power_screen_enabled_description),
                    checked = formState.value.power_screen_enabled,
                    enabled = state.connected,
                    onCheckedChange = {
                        formState.value =
                            formState.value.newBuilder().also { wb -> wb.power_screen_enabled = it }.build()
                    },
                    containerColor = CardDefaults.cardColors().containerColor,
                )
            }
        }
        item {
            LocalStatsCard(
                config = localStatsConfig,
                form = localStatsForm,
                supported = localStatsSupported,
                loading = state.localStatsLoading,
                connected = state.connected,
                unlocked = unlocked,
                onFormChange = { localStatsForm = it },
            )
        }
    }
}
