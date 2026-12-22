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
package org.meshtastic.core.data.radio

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import kotlinx.atomicfu.atomic
import kotlinx.browser.window
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.ble.WebBleScanner
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.model.util.normalizeWebSocketUrl
import org.meshtastic.core.network.serial.WebSerialPortRegistry
import org.meshtastic.core.network.serial.WebSerialTransport
import org.meshtastic.core.network.transport.HttpPhoneTransport
import org.meshtastic.core.network.transport.WebLanTransport
import org.meshtastic.core.network.transport.httpCandidates
import org.meshtastic.core.repository.RadioLink
import org.meshtastic.core.repository.RadioLinks
import org.meshtastic.core.repository.RadioTransportSource
import org.meshtastic.core.repository.SharedRadioTransports
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportSpec
import org.meshtastic.sdk.transport.ble.BleTransport
import org.meshtastic.sdk.transport.websocket.WebSocketTransport

/** The browser's radio links: Web Bluetooth and Web Serial devices the user granted, and the WebSocket link. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class, binding = binding<RadioLinks>())
@ContributesBinding(AppScope::class, binding = binding<RadioTransportSource>())
class WebRadioLinks(
    private val scanner: WebBleScanner,
    private val serialPorts: WebSerialPortRegistry,
    bluetoothRepository: BluetoothRepository,
    pipeline: RadioSessionPipeline,
    shared: Lazy<SharedRadioTransports>,
) : BaseRadioLinks(bluetoothRepository, pipeline, shared) {

    // Network is the WebSocket phone link alone: raw TCP never reaches a browser.
    override val supportedDeviceTypes: List<DeviceType> = listOf(DeviceType.BLE, DeviceType.TCP, DeviceType.USB)

    override val isRawTcpSupported: Boolean = false

    /** A radio by IP: the WebSocket link, or firmware's HTTP API where the radio has no WebSocket. */
    override fun createTransport(address: String): RadioTransport? {
        if (!address.startsWith(InterfaceId.WEBSOCKET.id)) return super.createTransport(address)
        val rest = address.drop(1)
        val url = normalizeWebSocketUrl(rest) ?: rest
        val webSocket = WebSocketTransport(url)
        return WebLanTransport(webSocket, HttpPhoneTransport(httpCandidates(url), webSocket.identity))
    }

    override val browserPage: BrowserPage
        get() = if (window.location.protocol == "https:") BrowserPage.Https else BrowserPage.Http

    // No unlock gesture and no demo entry exist on web yet (mirrors desktop): `connections?address=m` is reachable
    // from any page via the verified app link, so the virtual transports stay inadmissible.
    override val mockTransportEnabled: StateFlow<Boolean> = MutableStateFlow(false)

    // No bundled capture asset ships on web.
    override val isReplayTransportAvailable: Boolean = false

    /** The browser keeps one tab's connection, so Bluetooth and serial are not shared with a background collector. */
    override fun openBle(address: String, scope: CoroutineScope): RadioLink {
        val device = address.drop(1)
        val transport = atomic<BleTransport?>(null)
        return pipeline.link(
            identity = TransportIdentity.of(TransportSpec.Ble(device)),
            ble = true,
            scope = scope,
            provider = { _, _ ->
                transport.value
                    ?: run {
                        val peripheral =
                            checkNotNull(scanner.grantedPeripheral(device)) {
                                "Web Bluetooth device is no longer granted"
                            }
                        BleTransport(peripheral, device, scope.coroutineContext).also { transport.value = it }
                    }
            },
            close = { transport.value?.shutdown() },
        )
    }

    override fun openSerial(address: String, scope: CoroutineScope): RadioLink {
        val port = address.drop(1)
        return pipeline.link(
            identity = TransportIdentity("serial-web:$port"),
            ble = false,
            scope = scope,
            provider = { _, _ -> WebSerialTransport(port, serialPorts) },
        )
    }
}
