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
package org.meshtastic.feature.firmware

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

/** iPhone has no USB access to the radio, so the USB firmware steps are reported as unsupported. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class IosFirmwareUsbManager : FirmwareUsbManager {
    override val supportsUf2Maintenance: Boolean = false

    override fun deviceDetachFlow(): Flow<Unit> = emptyFlow()

    override suspend fun serialPortKeys(): Set<String> = emptySet()

    override suspend fun unblockCdcPort(excluding: Set<String>, waitMillis: Long, holdMillis: Long): Boolean = false

    override suspend fun ensureSerialPermission(waitMillis: Long): Boolean = true
}
