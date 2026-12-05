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
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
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
import org.meshtastic.core.resources.firmware_dfu_attempts
import org.meshtastic.core.resources.firmware_dfu_data_delay
import org.meshtastic.core.resources.firmware_dfu_distance_warning
import org.meshtastic.core.resources.firmware_dfu_enable_small
import org.meshtastic.core.resources.firmware_dfu_failure_hint
import org.meshtastic.core.resources.firmware_dfu_info
import org.meshtastic.core.resources.firmware_dfu_preset_fast
import org.meshtastic.core.resources.firmware_dfu_preset_long_range
import org.meshtastic.core.resources.firmware_dfu_preset_normal
import org.meshtastic.core.resources.firmware_dfu_reboot_time
import org.meshtastic.core.resources.firmware_dfu_receipt
import org.meshtastic.core.resources.firmware_dfu_report
import org.meshtastic.core.resources.firmware_dfu_retry_delay
import org.meshtastic.core.resources.firmware_dfu_scan_time
import org.meshtastic.core.resources.firmware_dfu_signal
import org.meshtastic.core.resources.firmware_dfu_small_packets
import org.meshtastic.core.resources.firmware_dfu_title
import org.meshtastic.core.resources.firmware_dfu_use_nordic
import org.meshtastic.core.resources.firmware_dfu_weak_signal
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.icon.Acknowledged
import org.meshtastic.core.ui.icon.Bluetooth
import org.meshtastic.core.ui.icon.DataArray
import org.meshtastic.core.ui.icon.History
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.PowerSettingsNew
import org.meshtastic.core.ui.icon.RestartAlt
import org.meshtastic.core.ui.icon.Search
import org.meshtastic.core.ui.icon.Speed
import org.meshtastic.core.ui.icon.Tune
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuLibrary
import org.meshtastic.feature.firmware.ota.dfu.UnavailableNordicDfuLibrary

private const val INFO_YELLOW = 0xFFFFC107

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

/** The choices for the nRF52 Bluetooth update. */
@Composable
internal fun FirmwareDfuSettingsCard(viewModel: FirmwareDfuSettingsViewModel = metroViewModel()) {
    val tuning by viewModel.tuning.collectAsStateWithLifecycle()
    val weakRssi by viewModel.weakRssi.collectAsStateWithLifecycle()
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(Res.string.firmware_dfu_title),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f),
                )
                InfoButton(Res.string.firmware_dfu_title, Res.string.firmware_dfu_info, tint = Color(INFO_YELLOW))
            }
            Text(
                text = stringResource(Res.string.firmware_dfu_distance_warning),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    Res.string.firmware_dfu_preset_fast to DfuTuning.FAST,
                    Res.string.firmware_dfu_preset_normal to DfuTuning.NORMAL,
                    Res.string.firmware_dfu_preset_long_range to DfuTuning.LONG_RANGE,
                )
                    .forEach { (name, preset) ->
                        val chosen = preset.copy(adaptive = tuning.adaptive, useNordic = tuning.useNordic)
                        FilterChip(
                            selected = tuning == chosen,
                            onClick = { viewModel.change(chosen) },
                            label = { Text(stringResource(name)) },
                        )
                    }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Label(MeshtasticIcons.Tune, Res.string.firmware_dfu_adaptive, Modifier.weight(1f))
                Switch(
                    checked = tuning.adaptive,
                    onCheckedChange = { viewModel.change(tuning.copy(adaptive = it)) },
                )
            }
            if (viewModel.hasLibrary) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Label(MeshtasticIcons.Bluetooth, Res.string.firmware_dfu_use_nordic, Modifier.weight(1f))
                    Switch(
                        checked = tuning.useNordic,
                        onCheckedChange = { viewModel.change(tuning.copy(useNordic = it)) },
                    )
                }
            }
            val rssi = weakRssi
            if (rssi != null && !tuning.smallPackets) {
                Text(
                    text = stringResource(Res.string.firmware_dfu_weak_signal, rssi),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
            Choice(MeshtasticIcons.RestartAlt, Res.string.firmware_dfu_attempts, DfuTuning.ATTEMPTS, tuning.attempts) {
                viewModel.change(tuning.copy(attempts = it))
            }
            Choice(
                MeshtasticIcons.Acknowledged,
                Res.string.firmware_dfu_receipt,
                DfuTuning.RECEIPT_INTERVALS,
                tuning.receiptInterval,
            ) {
                viewModel.change(tuning.copy(receiptInterval = it))
            }
            Choice(
                MeshtasticIcons.History,
                Res.string.firmware_dfu_retry_delay,
                DfuTuning.RETRY_DELAYS,
                tuning.retryDelaySeconds,
            ) {
                viewModel.change(tuning.copy(retryDelaySeconds = it))
            }
            Choice(MeshtasticIcons.Search, Res.string.firmware_dfu_scan_time, DfuTuning.SCAN_TIMES, tuning.scanSeconds) {
                viewModel.change(tuning.copy(scanSeconds = it))
            }
            Choice(
                MeshtasticIcons.PowerSettingsNew,
                Res.string.firmware_dfu_reboot_time,
                DfuTuning.REBOOT_TIMES,
                tuning.rebootSeconds,
            ) {
                viewModel.change(tuning.copy(rebootSeconds = it))
            }
            Choice(
                MeshtasticIcons.Speed,
                Res.string.firmware_dfu_data_delay,
                DfuTuning.DATA_DELAYS,
                tuning.dataDelayMillis,
            ) {
                viewModel.change(tuning.copy(dataDelayMillis = it))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Label(MeshtasticIcons.DataArray, Res.string.firmware_dfu_small_packets, Modifier.weight(1f))
                Switch(
                    checked = tuning.smallPackets,
                    onCheckedChange = { viewModel.change(tuning.copy(smallPackets = it)) },
                )
            }
        }
    }
    Spacer(Modifier.height(16.dp))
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
private fun Choice(icon: ImageVector, text: StringResource, options: List<Int>, selected: Int, onSelect: (Int) -> Unit) {
    Column {
        Label(icon, text)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            options.forEach { option ->
                FilterChip(selected = option == selected, onClick = { onSelect(option) }, label = { Text("$option") })
            }
        }
    }
}
