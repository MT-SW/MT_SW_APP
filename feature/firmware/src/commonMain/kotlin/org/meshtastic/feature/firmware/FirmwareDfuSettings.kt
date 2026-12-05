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
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.flow.StateFlow
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.repository.DfuTuning
import org.meshtastic.core.repository.FirmwareDfuPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.firmware_dfu_attempts
import org.meshtastic.core.resources.firmware_dfu_info
import org.meshtastic.core.resources.firmware_dfu_receipt
import org.meshtastic.core.resources.firmware_dfu_retry_delay
import org.meshtastic.core.resources.firmware_dfu_scan_time
import org.meshtastic.core.resources.firmware_dfu_small_packets
import org.meshtastic.core.resources.firmware_dfu_title
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.icon.Acknowledged
import org.meshtastic.core.ui.icon.DataArray
import org.meshtastic.core.ui.icon.History
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.RestartAlt
import org.meshtastic.core.ui.icon.Search

private const val INFO_YELLOW = 0xFFFFC107

/** The firmware screen's slot for the update settings; empty in previews and tests, which have no view models. */
internal val LocalFirmwareDfuSettings = staticCompositionLocalOf<@Composable () -> Unit> { {} }

@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class FirmwareDfuSettingsViewModel(private val prefs: FirmwareDfuPrefs) : ViewModel() {
    val tuning: StateFlow<DfuTuning> = prefs.tuning

    fun change(tuning: DfuTuning) {
        Logger.i { "DFU: settings changed to $tuning" }
        prefs.setTuning(tuning)
    }
}

/** The choices for the nRF52 Bluetooth update. */
@Composable
internal fun FirmwareDfuSettingsCard(viewModel: FirmwareDfuSettingsViewModel = metroViewModel()) {
    val tuning by viewModel.tuning.collectAsStateWithLifecycle()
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
