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
package org.meshtastic.feature.firmware.backup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.meshtastic.core.repository.DeviceBackupPrefs
import org.meshtastic.core.repository.NodeRepository

@OptIn(ExperimentalCoroutinesApi::class)
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class DeviceBackupViewModel(
    private val prefs: DeviceBackupPrefs,
    private val backup: DeviceSettingsBackup,
    private val nodeRepository: NodeRepository,
) : ViewModel() {
    val autoBackup = prefs.autoBackup
    val autoRestore = prefs.autoRestore

    val latest: StateFlow<StoredBackup?> =
        nodeRepository.myNodeInfo
            .flatMapLatest { info -> info?.let { prefs.backups(it.myNodeNum) } ?: flowOf(emptyList()) }
            .map { entries -> entries.firstNotNullOfOrNull(::parseBackupEntry) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), null)

    fun setAutoBackup(enabled: Boolean) {
        Logger.i { "Device backup: automatic copy=$enabled" }
        prefs.setAutoBackup(enabled)
    }

    fun setAutoRestore(enabled: Boolean) {
        Logger.i { "Device backup: automatic restore=$enabled" }
        prefs.setAutoRestore(enabled)
    }

    fun saveNow() {
        viewModelScope.launch { backup.save() }
    }

    fun restoreLatest() {
        val saved = latest.value ?: return
        val nodeNum = nodeRepository.myNodeInfo.value?.myNodeNum ?: return
        viewModelScope.launch { backup.restore(nodeNum, saved) }
    }
}
