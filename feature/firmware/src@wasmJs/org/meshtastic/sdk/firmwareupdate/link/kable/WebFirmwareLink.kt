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
@file:Suppress("UnusedParameter") // read by name inside the js() bodies

package org.meshtastic.sdk.firmwareupdate.link.kable

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.sdk.firmwareupdate.link.FirmwareLink
import org.meshtastic.sdk.firmwareupdate.link.LinkConnection
import org.meshtastic.sdk.firmwareupdate.link.LinkFailureKind
import org.meshtastic.sdk.firmwareupdate.link.LinkPeripheral
import org.meshtastic.sdk.firmwareupdate.link.LinkService
import org.meshtastic.sdk.firmwareupdate.link.LinkState
import org.meshtastic.sdk.firmwareupdate.link.LinkWriteType
import kotlin.io.encoding.Base64
import kotlin.js.Promise
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds
import kotlin.uuid.Uuid

/**
 * The update's Bluetooth link in a browser, written against the browser's GATT calls (Kable's web connect does not link
 * here). A "scan" is the user choosing the device.
 */
class WebFirmwareLink : FirmwareLink {
    override fun scan(serviceUuid: Uuid?, timeout: Duration): Flow<LinkPeripheral> = flow {
        val service = serviceUuid ?: return@flow
        val device = WebFirmwareDevices.pickedFor(service) ?: WebFirmwareDevices.ask(service)
        if (device != null) emit(WebPeripheral(device.id, device.name))
    }

    override fun open(scope: CoroutineScope, tag: String): LinkConnection = WebLinkConnection()
}

private class WebPeripheral(override val address: String, override val name: String?) : LinkPeripheral

private class WebLinkConnection : LinkConnection {
    private val state = MutableStateFlow<LinkState>(LinkState.Disconnected())
    private var link: JsAny? = null

    // Counts disconnect() calls, so one of them ends the attempts of a connect under way.
    private var closes = 0

    // The browser refuses a second GATT operation while one is running.
    private val gatt = Mutex()

    override val currentState: LinkState
        get() = state.value

    override val connectionState: Flow<LinkState> = state

    override suspend fun connectAndAwait(peripheral: LinkPeripheral, timeout: Duration): LinkState =
        connectAndAwait(peripheral.address, timeout)

    @Suppress("TooGenericExceptionCaught")
    override suspend fun connectAndAwait(address: String, timeout: Duration): LinkState {
        disconnect()
        state.value = LinkState.Connecting
        Logger.i { "Web Bluetooth firmware link: connecting" }
        val opened =
            try {
                withTimeoutOrNull(timeout) { openWithRetries(address) }
            } catch (e: CancellationException) {
                fwAbort(address)
                throw e
            }
        // Out of time or out of attempts: a connect still pending would keep the adapter busy.
        if (opened == null) fwAbort(address)
        link = opened
        Logger.i { "Web Bluetooth firmware link: ${if (opened != null) "connected" else "not connected"}" }
        state.value = if (opened != null) LinkState.Connected else LinkState.Disconnected("Connection failed")
        return state.value
    }

    /** The plain connect first; when the browser refuses it, twice more after a pause. */
    @Suppress("TooGenericExceptionCaught")
    private suspend fun openWithRetries(address: String): JsAny? {
        val started = closes
        for (attempt in 1..CONNECT_ATTEMPTS) {
            if (closes != started) break
            try {
                Logger.i { "Web Bluetooth firmware link: attempt $attempt of $CONNECT_ATTEMPTS" }
                return fwConnect(address) {
                    Logger.i { "Web Bluetooth firmware link: the device dropped the link" }
                    state.value = LinkState.Disconnected("Connection lost")
                }
                    .awaitOrThrowException()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Logger.w(e) { "Web Bluetooth firmware link: attempt $attempt failed" }
                fwAbort(address)
                if (attempt < CONNECT_ATTEMPTS) delay(RETRY_DELAY * attempt)
            }
        }
        return null
    }

    override suspend fun disconnect() {
        closes++
        link?.let {
            Logger.i { "Web Bluetooth firmware link: closed by the app" }
            fwDisconnect(it)
        }
        link = null
        state.value = LinkState.Disconnected("Closed by the app")
    }

    override suspend fun <T> profile(
        serviceUuid: Uuid,
        timeout: Duration,
        setup: suspend CoroutineScope.(LinkService) -> T,
    ): T {
        val open = link ?: error("Not connected")
        return withTimeout(timeout) {
            val service = fwService(open, serviceUuid.toString()).awaitOrThrowException()
            val uuids = fwCharacteristics(service).split(',').filter { it.isNotEmpty() }.map { Uuid.parse(it) }
            Logger.i { "Web Bluetooth firmware link: service $serviceUuid, ${uuids.size} characteristics" }
            coroutineScope { setup(WebLinkService(service, uuids, gatt)) }
        }
    }

    // Web Bluetooth does not report the negotiated size; the callers then use their own safe value.
    override fun maximumWriteValueLength(writeType: LinkWriteType): Int? = null

    override fun requestHighConnectionPriority(): Boolean = false

    override fun invalidateServiceCache(): Boolean = false

    override fun classifyFailure(error: Throwable): LinkFailureKind =
        if (state.value is LinkState.Disconnected) LinkFailureKind.LinkLost else LinkFailureKind.Other
}

private class WebLinkService(private val service: JsAny, private val uuids: List<Uuid>, private val gatt: Mutex) :
    LinkService {
    override fun hasCharacteristic(characteristic: Uuid): Boolean = characteristic in uuids

    override fun discoveredCharacteristicUuids(): List<Uuid> = uuids

    override fun observe(characteristic: Uuid): Flow<ByteArray> = observe(characteristic) {}

    // Like Kable's, this flow does not end when the link drops; the caller watches the connection state for that.
    override fun observe(characteristic: Uuid, onSubscription: suspend () -> Unit): Flow<ByteArray> = flow {
        val inbox = retrying("notifications") { fwSubscribe(service, characteristic.toString()) }
        try {
            onSubscription()
            while (true) {
                currentCoroutineContext().ensureActive()
                val next = fwNext(inbox, WAIT_MS).awaitOrThrowException().toString()
                if (next.isNotEmpty()) emit(Base64.decode(next.substring(1)))
            }
        } finally {
            fwUnsubscribe(inbox)
        }
    }

    override suspend fun read(characteristic: Uuid): ByteArray =
        Base64.decode(retrying("read") { fwRead(service, characteristic.toString()) }.toString())

    override suspend fun write(characteristic: Uuid, data: ByteArray, writeType: LinkWriteType) {
        val encoded = Base64.encode(data)
        // Only a call the browser never started is sent again: a repeated update packet would spoil the image.
        retrying("write", { "already in progress" in it }) {
            fwWrite(service, characteristic.toString(), encoded, writeType == LinkWriteType.WITH_RESPONSE)
        }
    }

    @Suppress("TooGenericExceptionCaught")
    private suspend fun <T : JsAny?> retrying(
        name: String,
        retryOn: (String) -> Boolean = { true },
        call: () -> Promise<T>,
    ): T {
        var attempt = 0
        while (true) {
            attempt++
            try {
                return gatt.withLock { call().awaitOrThrowException<T>() }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (attempt >= OPERATION_ATTEMPTS || !retryOn(e.message.orEmpty())) throw e
                Logger.w(e) { "Web Bluetooth firmware link: $name failed on attempt $attempt, trying again" }
                delay(OPERATION_DELAY * attempt)
            }
        }
    }

    private companion object {
        const val WAIT_MS = 250
        const val OPERATION_ATTEMPTS = 3
        val OPERATION_DELAY = 500.milliseconds
    }
}

private const val CONNECT_ATTEMPTS = 3
private val RETRY_DELAY = 1.seconds

// Ends a connect still under way on the device.
private fun fwAbort(id: String): Unit = js(
    """{
        const wanted = id.toLowerCase();
        for (const store of [window.mtswFw, window.mtswBle]) {
            if (!store) continue;
            for (const d of store.devices.values()) {
                if (d.id.toLowerCase() === wanted && d.gatt) d.gatt.disconnect();
            }
        }
    }""",
)

private fun fwConnect(id: String, onLost: () -> Unit): Promise<JsAny> = js(
    """(async () => {
        const wanted = id.toLowerCase();
        const same = (d) => d.id.toLowerCase() === wanted;
        const known = [window.mtswFw, window.mtswBle].flatMap((s) => (s ? Array.from(s.devices.values()) : []));
        let device = known.find(same);
        if (!device && navigator.bluetooth.getDevices) {
            device = (await navigator.bluetooth.getDevices()).find(same);
        }
        if (!device) throw new Error('The browser has no access to this device');
        const server = await device.gatt.connect();
        const link = { device, server, lost: () => onLost() };
        device.addEventListener('gattserverdisconnected', link.lost);
        return link;
    })()""",
)

private fun fwDisconnect(link: JsAny): Unit = js(
    """{
        link.device.removeEventListener('gattserverdisconnected', link.lost);
        if (link.device.gatt.connected) link.device.gatt.disconnect();
    }""",
)

private fun fwService(link: JsAny, uuid: String): Promise<JsAny> = js(
    """(async () => {
        const service = await link.server.getPrimaryService(uuid);
        const all = await service.getCharacteristics();
        return { all: new Map(all.map((c) => [c.uuid.toLowerCase(), c])) };
    })()""",
)

private fun fwCharacteristics(service: JsAny): String = js("Array.from(service.all.keys()).join(',')")

private fun fwSubscribe(service: JsAny, uuid: String): Promise<JsAny> = js(
    """(async () => {
        const source = service.all.get(uuid.toLowerCase());
        if (!source) throw new Error('Characteristic not found: ' + uuid);
        const inbox = { source, queue: [], wake: null, listener: null };
        inbox.listener = (event) => {
            const v = event.target.value;
            const bytes = new Uint8Array(v.buffer, v.byteOffset, v.byteLength);
            inbox.queue.push('.' + btoa(String.fromCharCode.apply(null, bytes)));
            if (inbox.wake) inbox.wake();
        };
        source.addEventListener('characteristicvaluechanged', inbox.listener);
        await source.startNotifications();
        return inbox;
    })()""",
)

// Each message starts with a dot, so an empty notification is told apart from "nothing came".
private fun fwNext(inbox: JsAny, maxMs: Int): Promise<JsString> = js(
    """(async () => {
        if (!inbox.queue.length) {
            await new Promise((resolve) => { inbox.wake = resolve; setTimeout(resolve, maxMs); });
            inbox.wake = null;
        }
        return inbox.queue.shift() || '';
    })()""",
)

private fun fwUnsubscribe(inbox: JsAny): Unit =
    js("{ inbox.source.removeEventListener('characteristicvaluechanged', inbox.listener); }")

private fun fwRead(service: JsAny, uuid: String): Promise<JsString> = js(
    """(async () => {
        const value = await service.all.get(uuid.toLowerCase()).readValue();
        const bytes = new Uint8Array(value.buffer, value.byteOffset, value.byteLength);
        return btoa(String.fromCharCode.apply(null, bytes));
    })()""",
)

private fun fwWrite(service: JsAny, uuid: String, data: String, respond: Boolean): Promise<JsAny?> = js(
    """(async () => {
        const target = service.all.get(uuid.toLowerCase());
        const bytes = Uint8Array.from(atob(data), (c) => c.charCodeAt(0));
        if (respond && target.writeValueWithResponse) await target.writeValueWithResponse(bytes);
        else if (!respond && target.writeValueWithoutResponse) await target.writeValueWithoutResponse(bytes);
        else await target.writeValue(bytes);
        return null;
    })()""",
)
