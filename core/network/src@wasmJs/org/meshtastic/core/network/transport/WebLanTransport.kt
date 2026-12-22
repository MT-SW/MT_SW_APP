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
package org.meshtastic.core.network.transport

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.MeshtasticException
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportState

/**
 * A radio on the user's network from a browser: the WebSocket link first, firmware's HTTP API when that fails. Both
 * carry the same identity, so the radio keeps one database whichever answered.
 */
class WebLanTransport(private val webSocket: RadioTransport, private val http: RadioTransport) : RadioTransport {
    override val identity = webSocket.identity

    private val linkState = MutableStateFlow<TransportState>(TransportState.Disconnected)
    override val state: StateFlow<TransportState> = linkState

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var active = webSocket
    private var mirror: Job? = null

    override suspend fun connect() {
        mirror?.cancel()
        linkState.value = TransportState.Connecting
        // Whichever worked last is tried first on a reconnect.
        val first = active
        val second = if (first === webSocket) http else webSocket
        try {
            first.connect()
            active = first
        } catch (firstFailure: MeshtasticException) {
            first.disconnect()
            try {
                second.connect()
                active = second
            } catch (secondFailure: MeshtasticException) {
                second.disconnect()
                // The WebSocket failure carries the codes the connection screen explains.
                val failure = if (first === webSocket) firstFailure else secondFailure
                linkState.value = TransportState.Error(failure, recoverable = true)
                throw failure
            }
        }
        val connected = active
        linkState.value = TransportState.Connected
        mirror = scope.launch { connected.state.collect { linkState.value = it } }
    }

    override fun frames(): Flow<Frame> = flow { emitAll(active.frames()) }

    override suspend fun send(frame: Frame) = active.send(frame)

    override suspend fun disconnect() {
        mirror?.cancel()
        mirror = null
        webSocket.disconnect()
        http.disconnect()
        linkState.value = TransportState.Disconnected
    }
}

/**
 * The HTTP API addresses behind a `ws://` or `wss://` radio URL. Plain `http` comes first where no port was typed: it
 * needs no certificate, and the browser allows it to a local address after asking the user.
 */
fun httpCandidates(webSocketUrl: String): List<String> {
    val secure = webSocketUrl.startsWith("wss://", ignoreCase = true)
    val authority = webSocketUrl.substringAfter("://").substringBefore('/').substringBefore('?')
    val hasPort = authority.substringAfterLast(']').contains(':')
    return when {
        hasPort -> listOf("${if (secure) "https" else "http"}://$authority")
        else -> listOf("http://$authority", "https://$authority")
    }
}
