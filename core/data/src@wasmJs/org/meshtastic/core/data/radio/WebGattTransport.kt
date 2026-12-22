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
@file:Suppress("UnusedParameter", "MagicNumber") // parameters are read by name inside the js() bodies

package org.meshtastic.core.data.radio

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout
import okio.ByteString.Companion.toByteString
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.MeshtasticException
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportState
import org.meshtastic.sdk.WireFraming
import kotlin.io.encoding.Base64
import kotlin.js.Promise
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

/**
 * The phone API over Web Bluetooth, written against the browser's GATT calls. Kable's web connect does not link here:
 * it was built against an older kotlin-wrappers than the map library brings in.
 */
internal class WebGattTransport(private val device: String, override val identity: TransportIdentity) : RadioTransport {

    private val linkState = MutableStateFlow<TransportState>(TransportState.Disconnected)
    override val state: StateFlow<TransportState> = linkState

    // The browser refuses a second GATT operation while one is running.
    private val gatt = Mutex()
    private var open = false

    @Suppress("TooGenericExceptionCaught")
    override suspend fun connect() {
        linkState.value = TransportState.Connecting
        try {
            // Generous: the system may be asking for the pairing code.
            withTimeout(CONNECT_TIMEOUT) { gattConnect(device).awaitOrThrowException() }
        } catch (e: Exception) {
            Logger.w(e) { "Web Bluetooth link failed" }
            gattDisconnect(device)
            linkState.value = TransportState.Disconnected
            throw MeshtasticException.Transport("Could not open the Bluetooth link", e)
        }
        open = true
        linkState.value = TransportState.Connected
        Logger.i { "Web Bluetooth link open" }
    }

    @Suppress("TooGenericExceptionCaught")
    override fun frames(): Flow<Frame> = flow {
        while (open) {
            val payload =
                try {
                    Base64.decode(gatt.withLock { gattRead(device).awaitOrThrowException() }.toString())
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    if (!open) break
                    Logger.w(e) { "Web Bluetooth read failed" }
                    val failure = MeshtasticException.Transport("Bluetooth link lost", e)
                    linkState.value = TransportState.Error(failure, recoverable = true)
                    throw failure
                }
            if (payload.isEmpty()) {
                gattWaitForData(device, IDLE_POLL_MS).awaitOrThrowException()
            } else if (payload.size <= WireFraming.MAX_PAYLOAD_SIZE) {
                emit(Frame(withHeader(payload).toByteString()))
            }
        }
    }

    @Suppress("TooGenericExceptionCaught", "ThrowsCount")
    override suspend fun send(frame: Frame) {
        if (!open) throw MeshtasticException.Transport("Bluetooth link is closed")
        val bytes = frame.bytes.toByteArray()
        val data = Base64.encode(bytes.copyOfRange(WireFraming.HEADER_SIZE, bytes.size))
        try {
            gatt.withLock { gattWrite(device, data).awaitOrThrowException() }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            throw MeshtasticException.Transport("Bluetooth send failed", e)
        }
    }

    override suspend fun disconnect() {
        open = false
        gattDisconnect(device)
        linkState.value = TransportState.Disconnected
    }

    private fun withHeader(payload: ByteArray): ByteArray {
        val out = ByteArray(WireFraming.HEADER_SIZE + payload.size)
        out[0] = WireFraming.MAGIC_0
        out[1] = WireFraming.MAGIC_1
        out[2] = (payload.size shr 8).toByte()
        out[3] = (payload.size and 0xFF).toByte()
        payload.copyInto(out, destinationOffset = WireFraming.HEADER_SIZE)
        return out
    }

    private companion object {
        val CONNECT_TIMEOUT: Duration = 60.seconds
        const val IDLE_POLL_MS = 1_000
    }
}

/**
 * Remembers every device the browser's chooser hands out. A browser without `getDevices()` (Chrome by default) gives
 * the device only once, to whoever opened the chooser.
 */
internal fun rememberChosenBluetoothDevices(): Unit = js(
    """{
        const bluetooth = typeof navigator !== 'undefined' ? navigator.bluetooth : null;
        if (!bluetooth || window.mtswBle) return;
        const store = { devices: new Map(), links: new Map() };
        window.mtswBle = store;
        const request = bluetooth.requestDevice.bind(bluetooth);
        bluetooth.requestDevice = async (options) => {
            const device = await request(options);
            store.devices.set(device.id, device);
            return device;
        };
    }""",
)

private fun gattConnect(id: String): Promise<JsAny?> = js(
    """(async () => {
        const store = window.mtswBle;
        if (!store) throw new Error('This browser has no Web Bluetooth');
        let device = store.devices.get(id);
        if (!device && navigator.bluetooth.getDevices) {
            device = (await navigator.bluetooth.getDevices()).find((d) => d.id === id);
        }
        if (!device) throw new Error('Pick the radio again: the browser no longer grants it');
        const server = await device.gatt.connect();
        const service = await server.getPrimaryService('6ba1b218-15a8-461f-9fa8-5dcae273eafd');
        const link = {
            device,
            toRadio: await service.getCharacteristic('f75c76d2-129e-4dad-a1dd-7866124401e7'),
            fromRadio: await service.getCharacteristic('2c55e69e-4993-11ed-b878-0242ac120002'),
            fresh: false,
            wake: null,
        };
        const signal = () => { link.fresh = true; if (link.wake) link.wake(); };
        try {
            const fromNum = await service.getCharacteristic('ed9da18c-a800-4f66-a670-aa7547e34453');
            fromNum.addEventListener('characteristicvaluechanged', signal);
            await fromNum.startNotifications();
        } catch (e) {
            console.warn('Bluetooth notifications unavailable, polling instead', e);
        }
        store.links.set(id, link);
        return null;
    })()""",
)

private fun gattRead(id: String): Promise<JsString> = js(
    """(async () => {
        const link = window.mtswBle.links.get(id);
        if (!link) throw new Error('Bluetooth link is closed');
        const value = await link.fromRadio.readValue();
        const bytes = new Uint8Array(value.buffer, value.byteOffset, value.byteLength);
        return btoa(String.fromCharCode.apply(null, bytes));
    })()""",
)

private fun gattWrite(id: String, data: String): Promise<JsAny?> = js(
    """(async () => {
        const link = window.mtswBle.links.get(id);
        if (!link) throw new Error('Bluetooth link is closed');
        const bytes = Uint8Array.from(atob(data), (c) => c.charCodeAt(0));
        if (link.toRadio.writeValueWithResponse) await link.toRadio.writeValueWithResponse(bytes);
        else await link.toRadio.writeValue(bytes);
        return null;
    })()""",
)

private fun gattWaitForData(id: String, maxMs: Int): Promise<JsAny?> = js(
    """(async () => {
        const link = window.mtswBle.links.get(id);
        if (!link) return null;
        if (!link.fresh) {
            await new Promise((resolve) => { link.wake = resolve; setTimeout(resolve, maxMs); });
            link.wake = null;
        }
        link.fresh = false;
        return null;
    })()""",
)

private fun gattDisconnect(id: String): Unit = js(
    """{
        const link = window.mtswBle && window.mtswBle.links.get(id);
        if (!link) return;
        window.mtswBle.links.delete(id);
        if (link.wake) link.wake();
        link.device.gatt.disconnect();
    }""",
)
