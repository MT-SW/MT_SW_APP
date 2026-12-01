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

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportState

/** A transport that is opened afresh by every [connect], for a USB port that is gone after the radio reboots. */
internal class DeferredRadioTransport(
    override val identity: TransportIdentity,
    private val openPort: suspend () -> RadioTransport,
) : RadioTransport {
    private var port: RadioTransport? = null
    private val status = MutableStateFlow<TransportState>(TransportState.Disconnected)
    private val current = MutableStateFlow<RadioTransport?>(null)

    override val state: StateFlow<TransportState>
        get() = port?.state ?: status

    override val linkDropsOnRestartCommands: Boolean
        get() = port?.linkDropsOnRestartCommands ?: false

    override suspend fun connect() {
        val opened = openPort()
        opened.connect()
        port = opened
        current.value = opened
    }

    override suspend fun disconnect() {
        port?.disconnect()
        port = null
        current.value = null
    }

    override suspend fun send(frame: Frame) {
        checkNotNull(port) { "Not connected" }.send(frame)
    }

    override fun frames(): Flow<Frame> = flow { current.value?.let { emitAll(it.frames()) } }
}
