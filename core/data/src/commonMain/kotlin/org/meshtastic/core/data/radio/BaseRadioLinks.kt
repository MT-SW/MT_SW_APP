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

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.first
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.data.radio.sim.MockRadioTransport
import org.meshtastic.core.data.radio.sim.ReplayRadioTransport
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.InterfaceId
import org.meshtastic.core.model.util.normalizeWebSocketUrl
import org.meshtastic.core.repository.RadioLink
import org.meshtastic.core.repository.RadioLinks
import org.meshtastic.core.repository.RadioTransportSource
import org.meshtastic.core.repository.SharedRadioTransports
import org.meshtastic.core.repository.TransportDisconnectReason
import org.meshtastic.sdk.MeshtasticException
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.transport.websocket.WebSocketTransport

/** Address admission and prefix dispatch for every platform's [RadioLinks]. */
@Suppress("TooManyFunctions")
abstract class BaseRadioLinks(
    private val bluetoothRepository: BluetoothRepository,
    protected val pipeline: RadioSessionPipeline,
    /** Lazy: the pool of connections itself asks this class for the transports. */
    private val shared: Lazy<SharedRadioTransports>,
) : RadioLinks,
    RadioTransportSource {

    /** One transport per saved address, kept so its Bluetooth recovery state survives reconnects. */
    private val transports = mutableMapOf<String, RadioTransport>()

    /** Builds a new platform transport for [address], or null when this platform cannot open it. */
    protected open fun createTransport(address: String): RadioTransport? {
        val rest = address.drop(1)
        return if (address.startsWith(InterfaceId.WEBSOCKET.id)) {
            WebSocketTransport(normalizeWebSocketUrl(rest) ?: rest)
        } else {
            null
        }
    }

    override fun transportFor(address: String): RadioTransport? {
        if (!isAddressValid(address)) return null
        return transports[address] ?: createTransport(address)?.also { transports[address] = it }
    }

    /** A link over the one shared connection of [address]. [prepare] waits for what the connection needs. */
    protected fun sharedLink(
        address: String,
        scope: CoroutineScope,
        ble: Boolean,
        prepare: suspend (attempt: Int) -> Unit = {},
        gattCache: GattCacheRefresh? = null,
        failureReason: (MeshtasticException) -> TransportDisconnectReason? = { null },
    ): RadioLink? {
        val raw = transportFor(address) ?: return null
        val foreground = shared.value.foreground(address, raw.identity)
        shared.value.setFrameTap("packets") { from, payload -> pipeline.sessionProjection.onRawFrame(from, payload) }
        return pipeline.link(
            identity = raw.identity,
            ble = ble,
            scope = scope,
            provider = { attempt, _ ->
                prepare(attempt)
                foreground
            },
            gattCache = gattCache,
            failureReason = failureReason,
            handOver = foreground::handOverOnDisconnect,
        )
    }

    /** Logged once, the first time an address is checked or opened, so construction reads no hardware capability. */
    private val bluetoothSupportNote = lazy {
        if (!bluetoothRepository.isSupported) Logger.w { "No Bluetooth LE on this hardware; BLE addresses are refused" }
    }

    /** Whether a `t` address can open; the Network pane can exist without it, as the WebSocket link does on web. */
    protected open val isRawTcpSupported: Boolean
        get() = DeviceType.TCP in supportedDeviceTypes

    override fun isAddressValid(address: String?): Boolean {
        bluetoothSupportNote.value
        val spec = address?.firstOrNull() ?: return false
        return when (spec) {
            // A saved TCP address restored where the platform has no raw TCP (the browser) is kept but never armed.
            InterfaceId.TCP.id -> isRawTcpSupported

            InterfaceId.WEBSOCKET.id -> DeviceType.TCP in supportedDeviceTypes

            // A saved serial address restored onto hardware with no USB host is kept but never armed.
            InterfaceId.SERIAL.id -> isSerialSupported

            // A saved BLE address restored onto hardware with no Bluetooth LE is kept but never armed.
            InterfaceId.BLUETOOTH.id,
            '!',
            -> bluetoothRepository.isSupported

            // Virtual transports stay inadmissible until deliberately enabled: `connections?address=m` is reachable
            // from any web page through the verified meshtastic.org app link, so a drive-by deep link must not be able
            // to swap a user's real radio for a fake one.
            InterfaceId.MOCK.id,
            InterfaceId.REPLAY.id,
            -> mockTransportEnabled.value

            else -> false
        }
    }

    /** Whether this hardware can host a USB serial radio. */
    protected open val isSerialSupported: Boolean = true

    override fun toInterfaceAddress(interfaceId: InterfaceId, rest: String): String = "${interfaceId.id}$rest"

    override fun open(address: String, scope: CoroutineScope): RadioLink? {
        bluetoothSupportNote.value
        val rest = address.drop(1)
        return when {
            address.startsWith(InterfaceId.BLUETOOTH.id) || address.startsWith("!") -> openBle(address, scope)

            address.startsWith(InterfaceId.WEBSOCKET.id) -> openWebSocket(address, scope)

            else ->
                when (address.firstOrNull()?.let(InterfaceId::forIdChar)) {
                    InterfaceId.MOCK -> openMock(rest, scope)
                    InterfaceId.REPLAY -> openReplay(rest, scope)
                    InterfaceId.TCP -> openTcp(address, scope)
                    InterfaceId.SERIAL -> openSerial(address, scope)
                    else -> null
                }
        }
    }

    /** Opens a Bluetooth link for a saved address. */
    protected open fun openBle(address: String, scope: CoroutineScope): RadioLink? =
        sharedLink(address, scope, ble = true, prepare = { awaitBluetooth() })

    /** The page a browser build runs in, which shapes WebSocket failure messages; null off the web. */
    internal open val browserPage: BrowserPage? = null

    protected open fun openWebSocket(address: String, scope: CoroutineScope): RadioLink? {
        val rest = address.drop(1)
        // Normalizing here also gives a saved or linked bare `ws://host` firmware's path.
        val url = normalizeWebSocketUrl(rest) ?: rest
        return sharedLink(
            address,
            scope,
            ble = false,
            failureReason = { webSocketFailureReason(it, url, browserPage) },
        )
    }

    protected open fun openTcp(address: String, scope: CoroutineScope): RadioLink? = null

    protected open fun openSerial(address: String, scope: CoroutineScope): RadioLink? = null

    /** A virtual radio, fresh for every attempt. */
    protected fun openMock(rest: String, scope: CoroutineScope): RadioLink = pipeline.link(
        identity = TransportIdentity("mock:$rest"),
        ble = false,
        scope = scope,
        provider = { _, _ -> MockRadioTransport(scope, rest) },
    )

    /** Replays a bundled packet capture; a build without one opens the plain mock. */
    protected open fun openReplay(rest: String, scope: CoroutineScope): RadioLink {
        val frames = replayFrames() ?: return openMock(rest, scope)
        return pipeline.link(
            identity = TransportIdentity("replay:$rest"),
            ble = false,
            scope = scope,
            provider = { _, _ -> ReplayRadioTransport(scope, rest, frames) },
        )
    }

    /** The bundled capture a replay radio plays, or null where none ships. */
    protected open fun replayFrames(): ByteArray? = null

    /** Waits for Bluetooth to be on: a link that drops when the adapter turns off resumes once it is back. */
    protected suspend fun awaitBluetooth() {
        bluetoothRepository.state.first { it.enabled }
    }
}
