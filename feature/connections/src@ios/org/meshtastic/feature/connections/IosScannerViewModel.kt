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
package org.meshtastic.feature.connections

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import org.meshtastic.core.common.state.LaunchOptions
import org.meshtastic.core.network.repository.NetworkRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioInterfaceService
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.connections.data.PendingFirmwareRecoverySource
import org.meshtastic.feature.connections.data.RecentAddressesSource
import org.meshtastic.feature.connections.model.GetDiscoveredDevicesUseCase

/**
 * Desktop/JVM [ScannerViewModel] registration.
 *
 * On Desktop, the base [ScannerViewModel] is used directly. The default [requestBonding] connects without explicit
 * bonding since the OS Bluetooth stack handles pairing during the GATT connection.
 */
@ViewModelKey(ScannerViewModel::class)
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
@Suppress("LongParameterList")
class IosScannerViewModel(
    serviceRepository: ServiceRepository,
    radioController: RadioController,
    radioInterfaceService: RadioInterfaceService,
    radioPrefs: RadioPrefs,
    recentAddressesDataSource: RecentAddressesSource,
    getDiscoveredDevicesUseCase: GetDiscoveredDevicesUseCase,
    networkRepository: NetworkRepository,
    dispatchers: org.meshtastic.core.di.CoroutineDispatchers,
    uiPrefs: UiPrefs,
    firmwareRecoveryDataSource: PendingFirmwareRecoverySource,
    launchOptions: LaunchOptions,
    // Never nullable here: the injection treats "BleScanner?" as another type and would silently pass null.
    bleScanner: org.meshtastic.core.ble.BleScanner,
    slotsPrefs: org.meshtastic.core.repository.RadioSlotsPrefs,
) : ScannerViewModel(
    serviceRepository,
    radioController,
    radioInterfaceService,
    radioPrefs,
    recentAddressesDataSource,
    getDiscoveredDevicesUseCase,
    networkRepository,
    dispatchers,
    uiPrefs,
    firmwareRecoveryDataSource,
    launchOptions,
    bleScanner,
    slotsPrefs = slotsPrefs,
) {
    // iOS gives apps no access to a USB serial port (it would need Apple's special accessory chip), so the USB pane
    // stays visible but says so instead of searching.
    override val usbBlockedBySystem: Boolean = true
    override val scansBluetoothOnEntry: Boolean = true
}
