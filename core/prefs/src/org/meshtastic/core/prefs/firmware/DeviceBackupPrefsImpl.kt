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
package org.meshtastic.core.prefs.firmware

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.prefs.di.UiDataStore
import org.meshtastic.core.prefs.store.booleanPrefsKey
import org.meshtastic.core.prefs.store.stringPrefsKey
import org.meshtastic.core.repository.DeviceBackupPrefs

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class DeviceBackupPrefsImpl(private val dataStore: UiDataStore, private val scope: ApplicationCoroutineScope) :
    DeviceBackupPrefs {

    override val autoBackup: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_AUTO] ?: true }.stateIn(scope, SharingStarted.Eagerly, true)

    override val autoRestore: StateFlow<Boolean> =
        dataStore.data.map { it[KEY_RESTORE] ?: false }.stateIn(scope, SharingStarted.Eagerly, false)

    override fun setAutoBackup(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_AUTO] = enabled } }
    }

    override fun setAutoRestore(enabled: Boolean) {
        scope.launch { dataStore.edit { it[KEY_RESTORE] = enabled } }
    }

    override fun backups(nodeNum: Int): Flow<List<String>> =
        dataStore.data.map { prefs -> prefs[key(nodeNum)]?.lines()?.filter { it.isNotBlank() }.orEmpty() }

    override suspend fun setBackups(nodeNum: Int, entries: List<String>) {
        dataStore.edit { it[key(nodeNum)] = entries.joinToString("\n") }
    }

    private fun key(nodeNum: Int) = stringPrefsKey("device_settings_backup_$nodeNum")

    private companion object {
        val KEY_AUTO = booleanPrefsKey("device_settings_auto_backup")
        val KEY_RESTORE = booleanPrefsKey("device_settings_auto_restore")
    }
}
