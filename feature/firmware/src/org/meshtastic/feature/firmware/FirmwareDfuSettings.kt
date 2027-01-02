/*
 * Copyright (c) 2026 MT_SW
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
    "CompositionLocalAllowlist",
    "LambdaParameterEventTrailing",
    "LongMethod",
    "ModifierWithoutDefault",
    "MultipleEmitters",
)

package org.meshtastic.feature.firmware

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.datastore.LocalStatsExtendedDataSource
import org.meshtastic.core.repository.DfuReport
import org.meshtastic.core.repository.DfuTuning
import org.meshtastic.core.repository.FirmwareDfuPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.firmware_dfu_adaptive
import org.meshtastic.core.resources.firmware_dfu_advanced
import org.meshtastic.core.resources.firmware_dfu_attempts
import org.meshtastic.core.resources.firmware_dfu_data_delay
import org.meshtastic.core.resources.firmware_dfu_distance_warning
import org.meshtastic.core.resources.firmware_dfu_enable_small
import org.meshtastic.core.resources.firmware_dfu_failure_hint
import org.meshtastic.core.resources.firmware_dfu_info
import org.meshtastic.core.resources.firmware_dfu_method_ours
import org.meshtastic.core.resources.firmware_dfu_preset_custom
import org.meshtastic.core.resources.firmware_dfu_preset_fast
import org.meshtastic.core.resources.firmware_dfu_preset_long_range
import org.meshtastic.core.resources.firmware_dfu_preset_normal
import org.meshtastic.core.resources.firmware_dfu_reboot_time
import org.meshtastic.core.resources.firmware_dfu_receipt
import org.meshtastic.core.resources.firmware_dfu_report
import org.meshtastic.core.resources.firmware_dfu_retry_delay
import org.meshtastic.core.resources.firmware_dfu_scan_time
import org.meshtastic.core.resources.firmware_dfu_section_link
import org.meshtastic.core.resources.firmware_dfu_section_retries
import org.meshtastic.core.resources.firmware_dfu_section_transfer
import org.meshtastic.core.resources.firmware_dfu_signal
import org.meshtastic.core.resources.firmware_dfu_small_packets
import org.meshtastic.core.resources.firmware_dfu_start_delay
import org.meshtastic.core.resources.firmware_dfu_title
import org.meshtastic.core.resources.firmware_dfu_use_nordic
import org.meshtastic.core.resources.firmware_dfu_wait
import org.meshtastic.core.resources.firmware_dfu_weak_signal
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.InfoWindow
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.component.SidedRow
import org.meshtastic.core.ui.component.StyledCard
import org.meshtastic.core.ui.component.SwitchPreference
import org.meshtastic.core.ui.component.TitledCard
import org.meshtastic.core.ui.icon.Acknowledged
import org.meshtastic.core.ui.icon.Bluetooth
import org.meshtastic.core.ui.icon.CellTower
import org.meshtastic.core.ui.icon.CheckCircle
import org.meshtastic.core.ui.icon.DataArray
import org.meshtastic.core.ui.icon.DeviceSleep
import org.meshtastic.core.ui.icon.FastForward
import org.meshtastic.core.ui.icon.History
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshRadio
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PowerSettingsNew
import org.meshtastic.core.ui.icon.Reconnecting
import org.meshtastic.core.ui.icon.RestartAlt
import org.meshtastic.core.ui.icon.Search
import org.meshtastic.core.ui.icon.Settings
import org.meshtastic.core.ui.icon.Speed
import org.meshtastic.core.ui.icon.Tune
import org.meshtastic.sdk.firmwareupdate.dfu.NordicDfuLibrary
import org.meshtastic.sdk.firmwareupdate.dfu.UnavailableNordicDfuLibrary

private const val INFO_YELLOW = 0xFFF5C839

/** Below this Bluetooth signal (dBm) small packets are suggested. */
private const val WEAK_BLE_RSSI = -80
private const val STOP_TIMEOUT_MS = 5_000L
private const val SECONDS_PER_MINUTE = 60

/** The firmware screen's slot for the update settings; empty in previews and tests, which have no view models. */
internal val LocalFirmwareDfuSettings = staticCompositionLocalOf<@Composable () -> Unit> { {} }

@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class FirmwareDfuSettingsViewModel(
    private val prefs: FirmwareDfuPrefs,
    localStats: LocalStatsExtendedDataSource,
    library: NordicDfuLibrary = UnavailableNordicDfuLibrary,
) : ViewModel() {
    val hasLibrary: Boolean = library.isAvailable

    val tuning: StateFlow<DfuTuning> = prefs.tuning

    /** The last Bluetooth signal the device reported, only when it is weak; 0 there means it reports none. */
    val weakRssi: StateFlow<Int?> =
        localStats.localStatsExtendedFlow
            .map { stats -> stats.bleRssi.takeIf { it != 0 && it < WEAK_BLE_RSSI } }
            .onEach { if (it != null) Logger.i { "DFU: weak Bluetooth signal $it dBm, suggesting small packets" } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), null)

    val report: StateFlow<DfuReport?> = prefs.lastReport

    fun clearReport() = prefs.setReport(null)

    fun change(tuning: DfuTuning) {
        Logger.i { "DFU: settings changed to $tuning" }
        prefs.setTuning(tuning)
    }
}

/** The failure screen's slot for the weak-link hint; empty in previews and tests. */
internal val LocalFirmwareDfuFailureHint = staticCompositionLocalOf<@Composable () -> Unit> { {} }

/** The success and failure screens' slot for the update summary; empty in previews and tests. */
internal val LocalFirmwareDfuReport = staticCompositionLocalOf<@Composable () -> Unit> { {} }

/** The basic choices for the nRF52 Bluetooth update; everything else is behind the gear. */
@Composable
internal fun FirmwareDfuSettingsCard(viewModel: FirmwareDfuSettingsViewModel = metroViewModel()) {
    val tuning by viewModel.tuning.collectAsStateWithLifecycle()
    val weakRssi by viewModel.weakRssi.collectAsStateWithLifecycle()
    var advanced by remember { mutableStateOf(false) }
    StyledCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SidedRow(
                control = {
                    IconButton(
                        onClick = {
                            Logger.i { "DFU: advanced settings opened" }
                            advanced = true
                        },
                    ) {
                        Icon(
                            imageVector = MeshtasticIcons.Settings,
                            contentDescription = stringResource(Res.string.firmware_dfu_advanced),
                        )
                    }
                    InfoButton(Res.string.firmware_dfu_title, Res.string.firmware_dfu_info, tint = Color(INFO_YELLOW))
                },
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = stringResource(Res.string.firmware_dfu_title), style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.weight(1f))
            }
            Presets(tuning, viewModel::change)
            if (viewModel.hasLibrary) MethodChoice(tuning, viewModel::change)
            val rssi = weakRssi
            ExpandMotion(value = rssi.takeIf { !tuning.smallPackets }) { rssi ->
                Text(
                    text = stringResource(Res.string.firmware_dfu_weak_signal, rssi),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }
    }
    Spacer(Modifier.height(16.dp))
    if (advanced) {
        InfoWindow(title = stringResource(Res.string.firmware_dfu_advanced), onDismiss = { advanced = false }) {
            AdvancedSettings(tuning, viewModel::change)
        }
    }
}

@Composable
private fun Presets(tuning: DfuTuning, onChange: (DfuTuning) -> Unit) {
    val presets =
        listOf(
            Triple(MeshtasticIcons.FastForward, Res.string.firmware_dfu_preset_fast, DfuTuning.FAST),
            Triple(MeshtasticIcons.CheckCircle, Res.string.firmware_dfu_preset_normal, DfuTuning.NORMAL),
            Triple(MeshtasticIcons.CellTower, Res.string.firmware_dfu_preset_long_range, DfuTuning.LONG_RANGE),
        )
            .map { (icon, name, preset) ->
                Triple(
                    icon,
                    name,
                    preset.copy(
                        adaptive = tuning.adaptive,
                        useNordic = tuning.useNordic,
                        startDelayMillis = tuning.startDelayMillis,
                        waitForDevice = tuning.waitForDevice,
                    ),
                )
            }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        presets.forEach { (icon, name, preset) ->
            BigChoice(icon, name, tuning == preset, Modifier.weight(1f)) { onChange(preset) }
        }
    }
    if (presets.none { it.third == tuning }) {
        Text(
            text = stringResource(Res.string.firmware_dfu_preset_custom),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun MethodChoice(tuning: DfuTuning, onChange: (DfuTuning) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        val half = Modifier.weight(1f)
        BigChoice(MeshtasticIcons.MeshRadio, Res.string.firmware_dfu_method_ours, !tuning.useNordic, half) {
            onChange(tuning.copy(useNordic = false))
        }
        BigChoice(MeshtasticIcons.Bluetooth, Res.string.firmware_dfu_use_nordic, tuning.useNordic, half) {
            onChange(tuning.copy(useNordic = true))
        }
    }
}

/** An icon over a short name, in the app's glass choice button: the chosen one is yellow, the others grey. */
@Composable
internal fun BigChoice(
    icon: ImageVector,
    text: StringResource,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    GlassChoiceChip(onClick = onClick, modifier = modifier, selected = selected) {
        Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(imageVector = icon, contentDescription = null)
            Spacer(Modifier.height(4.dp))
            Text(text = stringResource(text), textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun AdvancedSettings(tuning: DfuTuning, onChange: (DfuTuning) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TitledCard(title = stringResource(Res.string.firmware_dfu_section_link)) {
            SwitchPreference(
                title = stringResource(Res.string.firmware_dfu_adaptive),
                checked = tuning.adaptive,
                enabled = true,
                onCheckedChange = { onChange(tuning.copy(adaptive = it)) },
                icon = MeshtasticIcons.Tune,
            )
            SwitchPreference(
                title = stringResource(Res.string.firmware_dfu_small_packets),
                summary = stringResource(Res.string.firmware_dfu_distance_warning),
                checked = tuning.smallPackets,
                enabled = true,
                onCheckedChange = { onChange(tuning.copy(smallPackets = it)) },
                icon = MeshtasticIcons.DataArray,
            )
        }
        TitledCard(title = stringResource(Res.string.firmware_dfu_section_transfer)) {
            Choice(
                MeshtasticIcons.DeviceSleep,
                Res.string.firmware_dfu_start_delay,
                DfuTuning.START_DELAYS,
                tuning.startDelayMillis,
            ) {
                onChange(tuning.copy(startDelayMillis = it))
            }
            Choice(
                MeshtasticIcons.Acknowledged,
                Res.string.firmware_dfu_receipt,
                DfuTuning.RECEIPT_INTERVALS,
                tuning.receiptInterval,
            ) {
                onChange(tuning.copy(receiptInterval = it))
            }
            Choice(
                MeshtasticIcons.Speed,
                Res.string.firmware_dfu_data_delay,
                DfuTuning.DATA_DELAYS,
                tuning.dataDelayMillis,
            ) {
                onChange(tuning.copy(dataDelayMillis = it))
            }
        }
        TitledCard(title = stringResource(Res.string.firmware_dfu_section_retries)) {
            SwitchPreference(
                title = stringResource(Res.string.firmware_dfu_wait),
                checked = tuning.waitForDevice,
                enabled = true,
                onCheckedChange = { onChange(tuning.copy(waitForDevice = it)) },
                icon = MeshtasticIcons.Reconnecting,
            )
            Choice(MeshtasticIcons.RestartAlt, Res.string.firmware_dfu_attempts, DfuTuning.ATTEMPTS, tuning.attempts) {
                onChange(tuning.copy(attempts = it))
            }
            Choice(
                MeshtasticIcons.History,
                Res.string.firmware_dfu_retry_delay,
                DfuTuning.RETRY_DELAYS,
                tuning.retryDelaySeconds,
            ) {
                onChange(tuning.copy(retryDelaySeconds = it))
            }
            Choice(
                MeshtasticIcons.Search,
                Res.string.firmware_dfu_scan_time,
                DfuTuning.SCAN_TIMES,
                tuning.scanSeconds,
            ) {
                onChange(tuning.copy(scanSeconds = it))
            }
            Choice(
                MeshtasticIcons.PowerSettingsNew,
                Res.string.firmware_dfu_reboot_time,
                DfuTuning.REBOOT_TIMES,
                tuning.rebootSeconds,
            ) {
                onChange(tuning.copy(rebootSeconds = it))
            }
        }
    }
}

/** Shown after a failed update while small packets are off: suggests them and can turn them on. */
@Composable
internal fun FirmwareDfuFailureHint(viewModel: FirmwareDfuSettingsViewModel = metroViewModel()) {
    val tuning by viewModel.tuning.collectAsStateWithLifecycle()
    if (tuning.smallPackets) return
    Spacer(Modifier.height(16.dp))
    Text(
        text = stringResource(Res.string.firmware_dfu_failure_hint),
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
    )
    OutlinedButton(onClick = { viewModel.change(tuning.copy(smallPackets = true)) }) {
        Text(stringResource(Res.string.firmware_dfu_enable_small))
    }
}

/** How the finished update went; forgotten once its screen is left. */
@Composable
internal fun FirmwareDfuReportText(viewModel: FirmwareDfuSettingsViewModel = metroViewModel()) {
    val report by viewModel.report.collectAsStateWithLifecycle()
    DisposableEffect(Unit) { onDispose { viewModel.clearReport() } }
    val shown = report ?: return
    Spacer(Modifier.height(16.dp))
    Text(
        text =
        stringResource(
            Res.string.firmware_dfu_report,
            shown.seconds / SECONDS_PER_MINUTE,
            shown.seconds % SECONDS_PER_MINUTE,
            shown.bytesPerSecond,
            shown.drops,
        ),
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
    )
    shown.rssi?.let {
        Text(text = stringResource(Res.string.firmware_dfu_signal, it), style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun Label(icon: ImageVector, text: StringResource, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(text = stringResource(text), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun Choice(
    icon: ImageVector,
    text: StringResource,
    options: List<Int>,
    selected: Int,
    onSelect: (Int) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Label(icon, text)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            options.forEach { option ->
                GlassChoiceChip(onClick = { onSelect(option) }, selected = option == selected) { Text("$option") }
            }
        }
    }
}
