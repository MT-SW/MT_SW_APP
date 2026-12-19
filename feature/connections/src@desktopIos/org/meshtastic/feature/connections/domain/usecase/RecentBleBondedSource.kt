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
package org.meshtastic.feature.connections.domain.usecase

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.ble.MeshtasticBleDevice
import org.meshtastic.feature.connections.BLE_DEVICE_PREFIX
import org.meshtastic.feature.connections.data.RecentAddressesSource
import org.meshtastic.feature.connections.model.DeviceListEntry

/**
 * MT_SW: desktop and iPhone/iPad have no OS-level bonding list, so a previously connected BLE device (saved to
 * [RecentAddressesSource] on connect) is shown on the Connect list right away, before any scan - the counterpart of
 * Android's always-visible system-bonded list. A live scan result for the same address replaces it in the view model.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class RecentBleBondedSource(recentAddresses: RecentAddressesSource, bluetoothRepository: BluetoothRepository) :
    BondedBleSource {
    override val bondedBleDevices: Flow<List<DeviceListEntry.Ble>> =
        recentAddresses.recentAddresses.map { recentList ->
            recentList
                .filter { it.address.startsWith(BLE_DEVICE_PREFIX) }
                .map { recent ->
                    val address = recent.address.removePrefix(BLE_DEVICE_PREFIX)
                    DeviceListEntry.Ble(
                        device =
                        MeshtasticBleDevice(
                            address = address,
                            name = recent.name,
                            isBonded = bluetoothRepository.isBonded(address),
                        ),
                    )
                }
                .distinctBy { it.fullAddress }
        }
}
