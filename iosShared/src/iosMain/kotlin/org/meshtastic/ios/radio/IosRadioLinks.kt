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
package org.meshtastic.ios.radio

import com.juul.kable.Peripheral
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.data.radio.BaseRadioLinks
import org.meshtastic.core.data.radio.RadioSessionPipeline
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.network.transport.parseTcpRadioAddress
import org.meshtastic.core.repository.RadioLink
import org.meshtastic.core.repository.SharedRadioTransports
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.transport.ble.BleTransport
import org.meshtastic.sdk.transport.tcp.TcpTransport
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/** iPhone links: Bluetooth, TCP (Wi-Fi) and WebSocket. No USB on iPhone. */
class IosRadioLinks(
    bluetoothRepository: BluetoothRepository,
    pipeline: RadioSessionPipeline,
    shared: Lazy<SharedRadioTransports>,
) : BaseRadioLinks(bluetoothRepository, pipeline, shared) {

    override val supportedDeviceTypes: List<DeviceType> = listOf(DeviceType.TCP, DeviceType.BLE)

    override val isSerialSupported: Boolean = false

    override val mockTransportEnabled: StateFlow<Boolean> = MutableStateFlow(false)

    override val isReplayTransportAvailable: Boolean = false

    @OptIn(ExperimentalUuidApi::class)
    override fun createTransport(address: String): RadioTransport? {
        val rest = address.drop(1)
        return when {
            // The saved iPhone address is the CoreBluetooth identifier of the radio.
            address.startsWith(InterfaceId.BLUETOOTH.id) || address.startsWith("!") ->
                runCatching { BleTransport(Peripheral(Uuid.parse(rest)), rest) }.getOrNull()

            address.startsWith(InterfaceId.TCP.id) -> {
                val (host, port) = parseTcpRadioAddress(rest)
                TcpTransport(host, port)
            }

            else -> super.createTransport(address)
        }
    }

    override fun openTcp(address: String, scope: CoroutineScope): RadioLink? =
        sharedLink(address, scope, ble = false)
}
