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
package org.meshtastic.core.service.background

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.profile.RadioRelay
import org.meshtastic.core.common.profile.RelayConnection
import org.meshtastic.core.common.profile.RelayMessage
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportState
import org.meshtastic.sdk.WireFraming

private const val READY_MS = 50_000L

/** MT_SW: the link of a separate window: it goes through the main window, which has the real one. */
internal class RelayRadioTransport(private val relay: RadioRelay, private val address: String) : RadioTransport {
    override val identity = TransportIdentity("mtsw-relay")
    private val status = MutableStateFlow<TransportState>(TransportState.Disconnected)
    override val state: StateFlow<TransportState> = status
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val frames = Channel<Frame>(Channel.UNLIMITED)
    private var connection: RelayConnection? = null
    private var reading: Job? = null

    override suspend fun connect() {
        status.value = TransportState.Connecting
        val channel = relay.connect(address) ?: error("The main window cannot be reached")
        connection = channel
        val ready = CompletableDeferred<Unit>()
        reading = scope.launch {
            try {
                channel.incoming.collect { message ->
                    when (message.firstOrNull()) {
                        RelayMessage.READY -> ready.complete(Unit)

                        RelayMessage.FRAME -> frames.trySend(frameOf(message.copyOfRange(1, message.size)))
                    }
                }
            } finally {
                ready.completeExceptionally(IllegalStateException("The main window closed the channel"))
                frames.close()
                status.value = TransportState.Disconnected
            }
        }
        channel.send(byteArrayOf(RelayMessage.OPEN))
        withTimeoutOrNull(READY_MS) { ready.await() } ?: error("The main window did not open the device")
        status.value = TransportState.Connected
    }

    override fun frames(): Flow<Frame> = flow { emitAll(frames.receiveAsFlow()) }

    override suspend fun send(frame: Frame) {
        val channel = connection ?: error("Not connected")
        val payload = frame.bytes.substring(WireFraming.HEADER_SIZE).toByteArray()
        channel.send(byteArrayOf(RelayMessage.FRAME) + payload)
    }

    override suspend fun disconnect() {
        connection?.close()
        connection = null
        reading?.cancel()
        scope.cancel()
        frames.close()
        status.value = TransportState.Disconnected
    }
}
