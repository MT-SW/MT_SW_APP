/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.core.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/** Automatic copies of a device's settings made before a firmware update. They stay in the app's own storage. */
interface DeviceBackupPrefs {
    val autoBackup: StateFlow<Boolean>
    val autoRestore: StateFlow<Boolean>

    fun setAutoBackup(enabled: Boolean)

    fun setAutoRestore(enabled: Boolean)

    /** Stored copies of one device, newest first, one text entry each. */
    fun backups(nodeNum: Int): Flow<List<String>>

    suspend fun setBackups(nodeNum: Int, entries: List<String>)
}
