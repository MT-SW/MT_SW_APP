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
package org.meshtastic.sdk.firmwareupdate

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.ClientNotification
import org.meshtastic.sdk.AdminResult

/** A [MeshLink] a test scripts: [onRequest] answers the OTA request and may publish the radio's notification. */
internal class FakeMeshLink : MeshLink {
    private val published = MutableSharedFlow<ClientNotification>(extraBufferCapacity = 16)

    val requests = mutableListOf<AdminMessage.OTAEvent>()
    var released = false
        private set

    var onRequest: suspend (AdminMessage.OTAEvent) -> AdminResult<Unit> = { AdminResult.Success(Unit) }

    override val notifications: Flow<ClientNotification> = published

    fun publish(message: String) {
        published.tryEmit(ClientNotification.Builder().also { wb -> wb.message = message }.build())
    }

    override suspend fun requestOta(event: AdminMessage.OTAEvent): AdminResult<Unit> {
        requests += event
        return onRequest(event)
    }

    var releaseFailure: Exception? = null

    override suspend fun release() {
        releaseFailure?.let { throw it }
        released = true
    }
}
