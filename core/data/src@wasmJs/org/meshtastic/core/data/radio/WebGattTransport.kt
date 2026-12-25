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
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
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
        var attempt = 0
        while (true) {
            attempt++
            Logger.i { "Web Bluetooth: connecting, attempt $attempt of $CONNECT_ATTEMPTS" }
            try {
                // Generous: the system may be asking for the pairing code.
                withTimeout(CONNECT_TIMEOUT) {
                    gattConnect(device, attempt) { step -> Logger.i { "Web Bluetooth: $step" } }
                        .awaitOrThrowException()
                }
                break
            } catch (e: Exception) {
                Logger.w(e) { "Web Bluetooth: attempt $attempt failed" }
                gattDisconnect(device)
                // A timeout is a cancellation too: only the caller's own cancellation ends the attempts.
                currentCoroutineContext().ensureActive()
                if (attempt >= CONNECT_ATTEMPTS || !worthRetrying(e)) {
                    linkState.value = TransportState.Disconnected
                    throw MeshtasticException.Transport("Could not open the Bluetooth link", e)
                }
            } finally {
                if (!currentCoroutineContext().isActive) gattDisconnect(device)
            }
            delay(RETRY_DELAY * attempt)
        }
        open = true
        linkState.value = TransportState.Connected
        Logger.i { "Web Bluetooth link open after $attempt attempt(s)" }
    }

    /** Not when the browser lost the grant or has no Bluetooth, nor when the user turned the pairing down. */
    private fun worthRetrying(error: Exception): Boolean {
        val message = error.message.orEmpty()
        return FINAL_FAILURES.none { it in message }
    }

    /**
     * One GATT read or write, tried again while the radio stays connected: a weak adapter, or a pairing still under way,
     * refuses a call that succeeds a moment later.
     */
    @Suppress("TooGenericExceptionCaught")
    private suspend fun <T : JsAny?> operation(name: String, call: (attempt: Int) -> Promise<T>): T {
        var attempt = 0
        while (true) {
            attempt++
            try {
                val result =
                    gatt.withLock {
                        withTimeoutOrNull(OPERATION_TIMEOUT) { Answer(call(attempt).awaitOrThrowException<T>()) }
                    } ?: error("Bluetooth $name timed out")
                if (attempt > 1) Logger.i { "Web Bluetooth: $name worked on attempt $attempt" }
                return result.value
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (!open || attempt >= OPERATION_ATTEMPTS || !gattIsConnected(device) || !worthRetrying(e)) throw e
                Logger.w(e) { "Web Bluetooth: $name failed on attempt $attempt, trying again" }
                delay(RETRY_DELAY * attempt)
            }
        }
    }

    // Wraps the result, so a null answer is not mistaken for the timeout.
    private class Answer<T>(val value: T)

    @Suppress("TooGenericExceptionCaught")
    override fun frames(): Flow<Frame> = flow {
        while (open) {
            val payload =
                try {
                    Base64.decode(operation("read") { gattRead(device) }.toString())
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
            operation("write") { attempt -> gattWrite(device, data, attempt >= OPERATION_ATTEMPTS) }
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
        val OPERATION_TIMEOUT: Duration = 60.seconds
        val RETRY_DELAY: Duration = 1.seconds
        const val CONNECT_ATTEMPTS = 3
        const val OPERATION_ATTEMPTS = 3
        val FINAL_FAILURES =
            listOf(
                "Pick the radio again",
                "no Web Bluetooth",
                "Authentication canceled",
                "Authentication rejected",
            )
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

// The first attempt is the plain connect that works for most. A later one first waits to hear the radio's advertisement
// (where the browser can), as a weak adapter often connects only to a radio it has just seen.
private fun gattConnect(id: String, attempt: Int, log: (String) -> Unit): Promise<JsAny?> = js(
    """(async () => {
        const store = window.mtswBle;
        if (!store) throw new Error('This browser has no Web Bluetooth');
        store.attempts = store.attempts || new Map();
        store.pending = store.pending || new Map();
        const token = {};
        store.attempts.set(id, token);
        const current = () => {
            if (store.attempts.get(id) !== token) throw new Error('Bluetooth attempt abandoned');
        };
        const within = (promise, ms, what) => new Promise((resolve, reject) => {
            const timer = setTimeout(() => reject(new Error('Bluetooth ' + what + ' timed out')), ms);
            promise.then(
                (v) => { clearTimeout(timer); resolve(v); },
                (e) => { clearTimeout(timer); reject(e); },
            );
        });
        const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));
        const why = (e) => (e && e.name ? e.name + ': ' + e.message : String(e));
        let device = store.devices.get(id);
        if (!device && navigator.bluetooth.getDevices) {
            device = (await navigator.bluetooth.getDevices()).find((d) => d.id === id);
        }
        if (!device) throw new Error('Pick the radio again: the browser no longer grants it');
        store.pending.set(id, device);
        if (attempt > 1 && device.watchAdvertisements) {
            const stop = new AbortController();
            try {
                const heard = new Promise((resolve) => {
                    device.addEventListener('advertisementreceived', () => resolve(true), { once: true });
                    setTimeout(() => resolve(false), 8000);
                });
                await within(device.watchAdvertisements({ signal: stop.signal }), 3000, 'scan start');
                log((await heard) ? 'the radio was heard advertising' : 'no advertisement heard');
            } catch (e) {
                log('waiting for an advertisement failed: ' + why(e));
            } finally {
                stop.abort();
            }
        } else if (attempt > 1) {
            log('this browser cannot wait for an advertisement');
        }
        current();
        const server = await within(device.gatt.connect(), 30000, 'connect');
        current();
        log('connected, looking for the service');
        const service = await within(
            server.getPrimaryService('6ba1b218-15a8-461f-9fa8-5dcae273eafd'), 20000, 'service discovery');
        const link = {
            device,
            toRadio: await service.getCharacteristic('f75c76d2-129e-4dad-a1dd-7866124401e7'),
            fromRadio: await service.getCharacteristic('2c55e69e-4993-11ed-b878-0242ac120002'),
            fresh: false,
            wake: null,
            lost: null,
        };
        log('service found, turning notifications on');
        const signal = () => { link.fresh = true; if (link.wake) link.wake(); };
        try {
            const fromNum = await service.getCharacteristic('ed9da18c-a800-4f66-a670-aa7547e34453');
            fromNum.addEventListener('characteristicvaluechanged', signal);
            // Asked more than once: the first call is the one the system's pairing interrupts.
            for (let i = 1; ; i++) {
                current();
                try {
                    await fromNum.startNotifications();
                    log('notifications on');
                    break;
                } catch (e) {
                    log('notifications refused (' + i + '): ' + why(e));
                    if (i >= 3 || !device.gatt.connected) throw e;
                    await sleep(1500 * i);
                }
            }
        } catch (e) {
            if (!device.gatt.connected) throw e;
            log('notifications unavailable, polling instead');
        }
        current();
        link.lost = () => { log('the radio dropped the link'); if (link.wake) link.wake(); };
        device.addEventListener('gattserverdisconnected', link.lost);
        store.links.set(id, link);
        store.pending.delete(id);
        return null;
    })()""",
)

private fun gattIsConnected(id: String): Boolean = js(
    """{
        const link = window.mtswBle && window.mtswBle.links.get(id);
        return !!(link && link.device.gatt.connected);
    }""",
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

private fun gattWrite(id: String, data: String, lastTry: Boolean): Promise<JsAny?> = js(
    """(async () => {
        const link = window.mtswBle.links.get(id);
        if (!link) throw new Error('Bluetooth link is closed');
        const bytes = Uint8Array.from(atob(data), (c) => c.charCodeAt(0));
        // The last try goes without a response, when the radio allows it.
        if (lastTry && link.toRadio.properties.writeWithoutResponse && link.toRadio.writeValueWithoutResponse) {
            await link.toRadio.writeValueWithoutResponse(bytes);
        } else if (link.toRadio.writeValueWithResponse) await link.toRadio.writeValueWithResponse(bytes);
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

// Also ends an attempt still under way: without it an abandoned connect keeps the adapter busy.
private fun gattDisconnect(id: String): Unit = js(
    """{
        const store = window.mtswBle;
        if (!store) return;
        if (store.attempts) store.attempts.delete(id);
        const pending = store.pending && store.pending.get(id);
        if (pending) {
            store.pending.delete(id);
            pending.gatt.disconnect();
        }
        const link = store.links.get(id);
        if (!link) return;
        store.links.delete(id);
        if (link.lost) link.device.removeEventListener('gattserverdisconnected', link.lost);
        if (link.wake) link.wake();
        link.device.gatt.disconnect();
    }""",
)
