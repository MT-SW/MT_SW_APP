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

package org.meshtastic.core.network.serial

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.util.awaitOrThrowException
import kotlin.js.Promise
import kotlin.time.Duration.Companion.seconds

private fun signals(dtr: Boolean, rts: Boolean): JsAny = js("({ dataTerminalReady: dtr, requestToSend: rts })")

private fun setSignals(port: JsSerialPort, signals: JsAny): Promise<JsAny?> = js("port.setSignals(signals)")

/**
 * A granted port used as plain bytes and control lines, which is what flashing a chip's ROM loader needs. A pump reads
 * the port all the time, so a read that times out loses nothing.
 */
class WebRawSerialPort private constructor(private val port: JsSerialPort) {
    private var reader: JsReadableStreamDefaultReader? = null
    private var writer: JsWritableStreamDefaultWriter? = null
    private var scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var input = Channel<ByteArray>(Channel.UNLIMITED)

    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    private suspend fun openAt(baudRate: Int) {
        port.openSuspend(baudRate)
        val source = checkNotNull(port.readable).getReader()
        reader = source
        writer = checkNotNull(port.writable).getWriter()
        val target = input
        scope.launch { pump(source, target) }
    }

    /** Reads until the port is closed or lost. A break or overrun error only ends one stream, so reading goes on. */
    @Suppress("TooGenericExceptionCaught", "SwallowedException")
    private suspend fun pump(first: JsReadableStreamDefaultReader, target: Channel<ByteArray>) {
        var source = first
        var errors = 0
        while (errors <= MAX_READ_ERRORS) {
            try {
                val result = source.readSuspend()
                if (result.done) return
                errors = 0
                result.valueAsByteArray()?.let { target.trySend(it) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Closed (reader replaced) or unplugged (no new stream): the next write reports it.
                val stream = port.readable?.takeIf { reader === source } ?: return
                errors++
                val _ = runCatching { source.releaseLock() }
                source = stream.getReader().also { reader = it }
            }
        }
    }

    suspend fun write(data: ByteArray) {
        checkNotNull(writer) { "Web Serial port is closed" }.writeBytes(data)
    }

    /** Whatever arrived within [timeoutMs]; empty when nothing did. */
    suspend fun read(timeoutMs: Long): ByteArray {
        val first = withTimeoutOrNull(timeoutMs) { input.receive() } ?: return ByteArray(0)
        var all = first
        while (true) all += input.tryReceive().getOrNull() ?: break
        return all
    }

    suspend fun setControlLines(dtr: Boolean, rts: Boolean) {
        val _: JsAny? = setSignals(port, signals(dtr, rts)).awaitOrThrowException()
    }

    /** Web Serial cannot change the speed of an open port, so it is closed and opened again. */
    suspend fun setBaudRate(baudRate: Int) {
        closeSuspend()
        scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        input = Channel(Channel.UNLIMITED)
        openAt(baudRate)
    }

    private suspend fun closeSuspend() = withContext(NonCancellable) {
        val source = reader
        val sink = writer
        reader = null
        writer = null
        withTimeoutOrNull(CLOSE_TIMEOUT) { runCatching { source?.cancelSuspend() } }
        val _ = runCatching { source?.releaseLock() }
        val _ = runCatching { sink?.releaseLock() }
        scope.cancel()
        val _ = withTimeoutOrNull(CLOSE_TIMEOUT) { runCatching { port.closeSuspend() } }
    }

    /** Closes without waiting, for callers that cannot suspend. */
    fun close() {
        CoroutineScope(Dispatchers.Default).launch { closeSuspend() }
    }

    companion object {
        private val CLOSE_TIMEOUT = 3.seconds
        private const val MAX_READ_ERRORS = 20

        /** Opens the granted port [portId] at [baudRate], or null when it is unknown or cannot be opened. */
        @Suppress("TooGenericExceptionCaught", "SwallowedException")
        suspend fun open(registry: WebSerialPortRegistry, portId: String, baudRate: Int): WebRawSerialPort? {
            val port = registry.find(portId) ?: return null
            return try {
                WebRawSerialPort(port).also { it.openAt(baudRate) }
            } catch (e: Exception) {
                null
            }
        }
    }
}
