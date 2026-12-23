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
@file:Suppress("MagicNumber", "LoopWithTooManyJumpStatements")

package org.meshtastic.core.network.transport

import co.touchlab.kermit.Logger
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.options
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsBytes
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString.Companion.toByteString
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.MeshtasticException
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportState
import org.meshtastic.sdk.WireFraming
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Firmware's HTTP phone API (`/api/v1/toradio`, `/api/v1/fromradio`) from a browser, for radios without the WebSocket
 * link. The browser talks to the radio on the user's own network; the page's server takes no part.
 *
 * @param baseUrls `http://host` and `https://host` candidates, tried in order; the first that answers is used.
 */
class HttpPhoneTransport(private val baseUrls: List<String>, override val identity: TransportIdentity) :
    RadioTransport {

    private val linkState = MutableStateFlow<TransportState>(TransportState.Disconnected)
    override val state: StateFlow<TransportState> = linkState

    private var client: HttpClient? = null
    private var base: String? = null

    @Suppress("TooGenericExceptionCaught")
    override suspend fun connect() {
        linkState.value = TransportState.Connecting
        val http = client ?: HttpClient().also { client = it }
        var lastFailure: Throwable? = null
        for (candidate in baseUrls) {
            try {
                // Generous: the browser may be asking the user to allow access to the local network.
                val response = withTimeoutOrNull(CONNECT_TIMEOUT) { http.options("$candidate$TO_RADIO") }
                if (response != null && response.status.isSuccess()) {
                    base = candidate
                    linkState.value = TransportState.Connected
                    Logger.i { "HTTP radio link open over ${candidate.substringBefore(':')}" }
                    return
                }
                Logger.w { "HTTP radio link refused: ${response?.status?.value ?: "timeout"}" }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                // A failed browser fetch is a kotlin.Error, not an Exception: the next address must still be tried.
                Logger.w { "HTTP radio link failed over ${candidate.substringBefore(':')}: ${e::class.simpleName}" }
                lastFailure = e
            }
        }
        disconnect()
        throw MeshtasticException.Transport("Could not reach the radio over HTTP", lastFailure)
    }

    @Suppress("TooGenericExceptionCaught")
    override fun frames(): Flow<Frame> = flow {
        var failures = 0
        var idle = MIN_POLL
        while (true) {
            val http = client ?: break
            val url = base ?: break
            val payload =
                try {
                    withTimeout(REQUEST_TIMEOUT) {
                        val response = http.get("$url$FROM_RADIO?all=false")
                        check(response.status.isSuccess()) { "HTTP ${response.status.value}" }
                        response.bodyAsBytes()
                    }
                } catch (e: Throwable) {
                    // A failed browser fetch is a kotlin.Error, not an Exception.
                    // A timeout is a CancellationException too: only a closed transport ends the flow quietly.
                    if (client == null) break
                    failures++
                    Logger.w { "HTTP radio read failed ($failures): ${e::class.simpleName}" }
                    if (failures >= MAX_FAILURES) {
                        val failure = MeshtasticException.Transport("HTTP radio link stopped answering", e)
                        linkState.value = TransportState.Error(failure, recoverable = true)
                        throw failure
                    }
                    delay(MAX_POLL)
                    continue
                }
            failures = 0
            if (payload.isEmpty()) {
                delay(idle)
                idle = minOf(idle * 2, MAX_POLL)
            } else if (payload.size <= WireFraming.MAX_PAYLOAD_SIZE) {
                idle = MIN_POLL
                emit(Frame(withHeader(payload).toByteString()))
            }
        }
    }

    @Suppress("TooGenericExceptionCaught", "ThrowsCount")
    override suspend fun send(frame: Frame) {
        val http = client
        val url = base
        if (http == null || url == null) throw MeshtasticException.Transport("HTTP radio link is closed")
        val bytes = frame.bytes.toByteArray()
        // The SDK opens a byte stream with bare wake bytes; over HTTP they would be an empty request, which fails.
        if (bytes.size <= WireFraming.HEADER_SIZE) return
        try {
            withTimeout(REQUEST_TIMEOUT) {
                val response =
                    http.put("$url$TO_RADIO") {
                        contentType(PROTOBUF)
                        setBody(bytes.copyOfRange(WireFraming.HEADER_SIZE, bytes.size))
                    }
                check(response.status.isSuccess()) { "HTTP ${response.status.value}" }
            }
        } catch (e: Throwable) {
            if (e is CancellationException && e !is TimeoutCancellationException) throw e
            throw MeshtasticException.Transport("HTTP radio send failed: ${e::class.simpleName}", e)
        }
    }

    override suspend fun disconnect() {
        val open = client
        client = null
        base = null
        open?.close()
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
        const val TO_RADIO = "/api/v1/toradio"
        const val FROM_RADIO = "/api/v1/fromradio"
        const val MAX_FAILURES = 5
        val PROTOBUF = ContentType("application", "x-protobuf")
        val CONNECT_TIMEOUT: Duration = 30.seconds

        // A radio's web server answers one request at a time, and over a VPN an answer can take long.
        val REQUEST_TIMEOUT: Duration = 30.seconds
        val MIN_POLL: Duration = 100.milliseconds
        val MAX_POLL: Duration = 1.seconds
    }
}
