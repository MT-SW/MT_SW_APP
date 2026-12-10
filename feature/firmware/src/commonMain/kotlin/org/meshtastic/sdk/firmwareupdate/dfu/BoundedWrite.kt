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
package org.meshtastic.sdk.firmwareupdate.dfu

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.sdk.firmwareupdate.link.LinkService
import org.meshtastic.sdk.firmwareupdate.link.LinkWriteType
import kotlin.time.Duration
import kotlin.uuid.Uuid

/**
 * Writes [data] to [characteristic], failing with [DfuException.WriteTimedOut] when the platform stack leaves the write
 * suspended past [timeout]. An outer cancellation still propagates as itself.
 */
suspend fun LinkService.writeWithin(
    timeout: Duration,
    characteristic: Uuid,
    data: ByteArray,
    writeType: LinkWriteType,
) {
    // The failure travels out as a value and is rethrown outside the timeout block, so callers see the platform's own
    // exception, not a stack-recovered copy of it.
    val outcome = withTimeoutOrNull(timeout) { writeCatching(characteristic, data, writeType) }
    (outcome ?: throw DfuException.WriteTimedOut(timeout)).getOrThrow()
}

private suspend fun LinkService.writeCatching(
    characteristic: Uuid,
    data: ByteArray,
    writeType: LinkWriteType,
): Result<Unit> = try {
    write(characteristic, data, writeType)
    Result.success(Unit)
} catch (e: CancellationException) {
    throw e
} catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
    Result.failure(e)
}
