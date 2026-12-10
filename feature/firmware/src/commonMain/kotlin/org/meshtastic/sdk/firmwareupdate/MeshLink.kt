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
import org.meshtastic.proto.AdminMessage
import org.meshtastic.proto.ClientNotification
import org.meshtastic.sdk.AdminResult

/**
 * What a firmware update needs from the host's connection to the radio: asking it to reboot into its OTA loader,
 * hearing its answer, and freeing the radio's BLE link for the update.
 *
 * A host built on `RadioClient` uses [RadioClientMeshLink]; a host with its own radio connection implements this.
 */
public interface MeshLink {
    /**
     * The radio's client notifications, which carry its answer to an OTA request. Each collection sees only
     * notifications that arrive after it starts, so a retry that receives an identical message still sees it.
     */
    public val notifications: Flow<ClientNotification>

    /** Gets the link ready before the request, for a link that is not yet connected. Nothing to do by default. */
    public suspend fun prepare() {}

    /**
     * Asks the radio to reboot into the OTA loader that [event] names. A non-success result is a request the radio
     * never accepted; the update stops with the mesh connection intact. [AdminResult.Timeout] and
     * [AdminResult.NodeUnreachable] are not final, because a radio that reboots may never acknowledge or may report
     * itself unreachable, so the update keeps waiting for the radio's notification. A host that has no radio to ask,
     * such as one whose node number is unknown, returns [AdminResult.Success].
     */
    public suspend fun requestOta(event: AdminMessage.OTAEvent): AdminResult<Unit>

    /**
     * The update that asked with [requestOta] has ended, however it ended: confirmed, refused, failed or cancelled.
     */
    public fun endRequest(): Unit = Unit

    /** Drops the mesh connection without reconnecting, freeing the radio's BLE link for the update. */
    public suspend fun release()

    /** The radio's node number, or null when unknown. */
    public val nodeNum: Int?
        get() = null
}
