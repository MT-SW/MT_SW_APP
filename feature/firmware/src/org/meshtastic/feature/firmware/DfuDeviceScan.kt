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
package org.meshtastic.feature.firmware

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.ble.BleDevice
import org.meshtastic.core.ble.BleScanner
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.ble.MeshtasticBleConstants
import org.meshtastic.core.ble.NordicDfu
import kotlin.time.Duration.Companion.seconds
import kotlin.uuid.Uuid

/**
 * A device found over Bluetooth: [address] is the one it advertises from (a hardware address, or on macOS, iPhone and
 * iPad the identifier the system made up for it). [inUpdateMode] is true for one waiting in its update mode, false for
 * one that works as usual (paired with this device, or in range, also in another network).
 */
data class DfuDeviceChoice(val address: String, val name: String, val inUpdateMode: Boolean = true)

data class DfuScanState(
    val devices: List<DfuDeviceChoice> = emptyList(),
    val scanning: Boolean = false,
    /** False only where Bluetooth is not there at all; every platform can pick a device over Bluetooth. */
    val supported: Boolean = false,
)

/**
 * Looks for devices over Bluetooth: nRF52 ones waiting in their update mode, devices paired with this one, and working
 * ones in range (also from other networks). One is updated over Bluetooth with no connection to the app.
 */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class DfuScanViewModel(private val scanner: BleScanner, private val bluetoothRepository: BluetoothRepository) :
    ViewModel() {
    val state: StateFlow<DfuScanState>
        field =
            MutableStateFlow(
                DfuScanState(supported = runCatching { bluetoothRepository.isSupported }.getOrDefault(false)),
            )

    private var job: Job? = null

    fun scan() {
        if (job?.isActive == true || !state.value.supported) return
        job = viewModelScope.launch {
            val found = linkedMapOf<String, DfuDeviceChoice>()
            fun publish() {
                val all = found.values.sortedByDescending { it.inUpdateMode }
                state.value = state.value.copy(devices = all)
            }
            state.value = state.value.copy(devices = emptyList(), scanning = true)
            Logger.i { "DFU scan: looking for devices in update mode and for working ones" }
            bluetoothRepository.state.value.bondedDevices.forEach { device ->
                found[device.address] = DfuDeviceChoice(device.address, nameOf(device), inUpdateMode = false)
            }
            publish()
            try {
                val services =
                    listOf(
                        SECURE_DFU_SERVICE to true,
                        NordicDfu.LEGACY_SERVICE_UUID to true,
                        MeshtasticBleConstants.SERVICE_UUID to false,
                    )
                for ((service, inUpdateMode) in services) {
                    withTimeoutOrNull(SCAN_TIME + SCAN_GRACE) {
                        scanner.scan(SCAN_TIME, serviceUuid = service).collect { device ->
                            val known = found[device.address]
                            // A device seen in its update mode stays one; a working one never replaces it.
                            if (known == null || (inUpdateMode && !known.inUpdateMode)) {
                                found[device.address] = DfuDeviceChoice(device.address, nameOf(device), inUpdateMode)
                                publish()
                            }
                        }
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "DFU scan: failed" }
            } finally {
                Logger.i {
                    "DFU scan: ${found.values.count { it.inUpdateMode }} device(s) in update mode, " +
                        "${found.values.count { !it.inUpdateMode }} working one(s) found"
                }
                state.value = state.value.copy(scanning = false)
            }
        }
    }

    /** Ends a search the user no longer wants; what was found so far stays in the list. */
    fun stop() {
        if (job?.isActive != true) return
        Logger.i { "DFU scan: stopped by the user" }
        job?.cancel()
    }

    private fun nameOf(device: BleDevice): String = device.name?.takeIf { it.isNotBlank() } ?: device.address
}

private val SECURE_DFU_SERVICE: Uuid = Uuid.parse("0000FE59-0000-1000-8000-00805F9B34FB")
private val SCAN_TIME = 8.seconds
private val SCAN_GRACE = 3.seconds
