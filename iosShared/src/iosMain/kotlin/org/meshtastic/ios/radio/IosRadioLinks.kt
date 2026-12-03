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

import co.touchlab.kermit.Logger
import com.juul.kable.Peripheral
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withTimeoutOrNull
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
import kotlin.time.Duration.Companion.minutes
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private val PENDING_CONNECT_TIMEOUT = 30.minutes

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

    private val peripherals = mutableMapOf<String, Peripheral>()

    @OptIn(ExperimentalUuidApi::class)
    override fun createTransport(address: String): RadioTransport? {
        val rest = address.drop(1)
        return when {
            // The saved iPhone address is the CoreBluetooth identifier of the radio.
            address.startsWith(InterfaceId.BLUETOOTH.id) || address.startsWith("!") -> runCatching {
                val peripheral = Peripheral(Uuid.parse(rest))
                peripherals[address] = peripheral
                BleTransport(peripheral, rest)
            }
                .getOrNull()

            address.startsWith(InterfaceId.TCP.id) -> {
                val (host, port) = parseTcpRadioAddress(rest)
                TcpTransport(host, port)
            }

            else -> super.createTransport(address)
        }
    }

    override suspend fun awaitBackgroundReady(address: String) {
        val peripheral = peripherals[address] ?: return
        awaitBluetooth()
        Logger.i { "Background Bluetooth: pending connection request handed to the system" }
        peripheral.connect()
        Logger.i { "Background Bluetooth: the device answered the pending request" }
    }

    override fun openBle(address: String, scope: CoroutineScope): RadioLink? = sharedLink(
        address,
        scope,
        ble = true,
        prepare = {
            awaitBluetooth()
            awaitInRange(address)
        },
    )

    /**
     * MT_SW: the system keeps a connection request pending and finishes it by itself, also while the app is in the
     * background. The library gives up after a few seconds, so the request waits here first; the library then finds the
     * radio already connected.
     */
    private suspend fun awaitInRange(address: String) {
        val peripheral = peripherals[address] ?: return
        Logger.i { "Pending Bluetooth connection request started" }
        val connected =
            withTimeoutOrNull(PENDING_CONNECT_TIMEOUT) {
                try {
                    peripheral.connect()
                    true
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.w(e) { "Pending Bluetooth connection request failed" }
                    false
                }
            }
        Logger.i { "Pending Bluetooth connection request ended: connected=$connected" }
    }

    override fun openTcp(address: String, scope: CoroutineScope): RadioLink? = sharedLink(address, scope, ble = false)
}
