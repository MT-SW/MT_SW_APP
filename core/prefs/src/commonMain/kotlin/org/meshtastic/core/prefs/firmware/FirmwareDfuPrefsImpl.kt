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
package org.meshtastic.core.prefs.firmware

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.booleanPrefsKey
import org.meshtastic.core.prefs.store.intPrefsKey
import org.meshtastic.core.repository.DfuReport
import org.meshtastic.core.repository.DfuTuning
import org.meshtastic.core.repository.FirmwareDfuPrefs

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class FirmwareDfuPrefsImpl(private val dataStore: UiDataStore, private val scope: ApplicationCoroutineScope) :
    FirmwareDfuPrefs {

    override val tuning: StateFlow<DfuTuning> =
        dataStore.data
            .map {
                val defaults = DfuTuning()
                DfuTuning(
                    attempts = it[KEY_ATTEMPTS] ?: defaults.attempts,
                    receiptInterval = it[KEY_RECEIPT] ?: defaults.receiptInterval,
                    smallPackets = it[KEY_SMALL] ?: defaults.smallPackets,
                    retryDelaySeconds = it[KEY_DELAY] ?: defaults.retryDelaySeconds,
                    scanSeconds = it[KEY_SCAN] ?: defaults.scanSeconds,
                    rebootSeconds = it[KEY_REBOOT] ?: defaults.rebootSeconds,
                    dataDelayMillis = it[KEY_DATA_DELAY] ?: defaults.dataDelayMillis,
                    adaptive = it[KEY_ADAPTIVE] ?: defaults.adaptive,
                    useNordic = it[KEY_NORDIC] ?: defaults.useNordic,
                    startDelayMillis = it[KEY_START_DELAY] ?: defaults.startDelayMillis,
                    waitForDevice = it[KEY_WAIT] ?: defaults.waitForDevice,
                )
            }
            .stateIn(scope, SharingStarted.Eagerly, DfuTuning())

    override fun setTuning(tuning: DfuTuning) {
        scope.launch {
            dataStore.edit {
                it[KEY_ATTEMPTS] = tuning.attempts
                it[KEY_RECEIPT] = tuning.receiptInterval
                it[KEY_SMALL] = tuning.smallPackets
                it[KEY_DELAY] = tuning.retryDelaySeconds
                it[KEY_SCAN] = tuning.scanSeconds
                it[KEY_REBOOT] = tuning.rebootSeconds
                it[KEY_DATA_DELAY] = tuning.dataDelayMillis
                it[KEY_ADAPTIVE] = tuning.adaptive
                it[KEY_NORDIC] = tuning.useNordic
                it[KEY_START_DELAY] = tuning.startDelayMillis
                it[KEY_WAIT] = tuning.waitForDevice
            }
        }
    }

    private val report = MutableStateFlow<DfuReport?>(null)
    override val lastReport: StateFlow<DfuReport?> = report

    override fun setReport(report: DfuReport?) {
        this.report.value = report
    }

    private companion object {
        val KEY_ATTEMPTS = intPrefsKey("firmware_dfu_attempts")
        val KEY_RECEIPT = intPrefsKey("firmware_dfu_receipt_interval")
        val KEY_SMALL = booleanPrefsKey("firmware_dfu_small_packets")
        val KEY_DELAY = intPrefsKey("firmware_dfu_retry_delay")
        val KEY_SCAN = intPrefsKey("firmware_dfu_scan_seconds")
        val KEY_REBOOT = intPrefsKey("firmware_dfu_reboot_seconds")
        val KEY_DATA_DELAY = intPrefsKey("firmware_dfu_data_delay_ms")
        val KEY_ADAPTIVE = booleanPrefsKey("firmware_dfu_adaptive")
        val KEY_NORDIC = booleanPrefsKey("firmware_dfu_use_nordic")
        val KEY_START_DELAY = intPrefsKey("firmware_dfu_start_delay_ms")
        val KEY_WAIT = booleanPrefsKey("firmware_dfu_wait_for_device")
    }
}
