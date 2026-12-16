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
package org.meshtastic.core.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** How the nRF52 Bluetooth firmware update behaves; the defaults keep the app's built-in behaviour. */
data class DfuTuning(
    val attempts: Int = 3,
    val receiptInterval: Int = 10,
    val smallPackets: Boolean = false,
    val retryDelaySeconds: Int = 2,
    val scanSeconds: Int = 8,
    val rebootSeconds: Int = 3,
    val dataDelayMillis: Int = 400,
    /** Slow down by itself on a weak signal and after each failed attempt. */
    val adaptive: Boolean = true,
    /** Upload with Nordic's own library instead of the app's method; Android and iPhone/iPad only. */
    val useNordic: Boolean = false,
    /** Pause after START_DFU, before the image sizes; Legacy DFU only. */
    val startDelayMillis: Int = 0,
    /** Keep looking for a device that has not shown up in update mode yet. */
    val waitForDevice: Boolean = false,
) {
    /** The choices to use after [level] steps of slowing down; level 0 changes nothing. */
    @Suppress("MagicNumber") // the three receipt steps: 8, 4 and 2 packets
    fun slowedDown(level: Int): DfuTuning = if (!adaptive || level <= 0) {
        this
    } else {
        val receipt =
            when (level) {
                1 -> 8
                2 -> 4
                else -> 2
            }
        copy(receiptInterval = minOf(receiptInterval, receipt), smallPackets = true)
    }

    companion object {
        val ATTEMPTS = listOf(3, 5, 10, 20)
        val RECEIPT_INTERVALS = listOf(32, 20, 12, 10, 8, 4, 2, 1)
        val RETRY_DELAYS = listOf(2, 5, 10, 20)
        val SCAN_TIMES = listOf(8, 15, 30)
        val REBOOT_TIMES = listOf(3, 5, 10, 20)
        val DATA_DELAYS = listOf(0, 400, 800, 1500)
        val START_DELAYS = listOf(0, 400, 800, 1500)

        val FAST = DfuTuning(receiptInterval = 32)
        val NORMAL = DfuTuning()
        val LONG_RANGE =
            DfuTuning(
                attempts = 20,
                receiptInterval = 4,
                smallPackets = true,
                retryDelaySeconds = 10,
                scanSeconds = 30,
                rebootSeconds = 10,
                dataDelayMillis = 800,
            )
    }
}

/** How the last Bluetooth update went. */
data class DfuReport(val seconds: Int, val bytesPerSecond: Int, val drops: Int, val rssi: Int?)

interface FirmwareDfuPrefs {
    val tuning: StateFlow<DfuTuning>

    fun setTuning(tuning: DfuTuning)

    /** Kept in memory only. */
    val lastReport: StateFlow<DfuReport?>

    fun setReport(report: DfuReport?)
}

/** Keeps the choice in memory only; used where no stored preferences are wired, such as tests. */
class InMemoryFirmwareDfuPrefs : FirmwareDfuPrefs {
    private val state = MutableStateFlow(DfuTuning())
    override val tuning: StateFlow<DfuTuning> = state

    override fun setTuning(tuning: DfuTuning) {
        state.value = tuning
    }

    private val report = MutableStateFlow<DfuReport?>(null)
    override val lastReport: StateFlow<DfuReport?> = report

    override fun setReport(report: DfuReport?) {
        this.report.value = report
    }
}
