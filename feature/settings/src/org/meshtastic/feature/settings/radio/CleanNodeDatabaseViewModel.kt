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
@file:Suppress("TooManyFunctions")

package org.meshtastic.feature.settings.radio

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.meshtastic.core.common.util.nowSeconds
import org.meshtastic.core.domain.usecase.settings.CleanNodeDatabaseUseCase
import org.meshtastic.core.domain.usecase.settings.NodeRemovalProgress
import org.meshtastic.core.model.Node
import org.meshtastic.core.repository.MeshWorkerManager
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.are_you_sure
import org.meshtastic.core.resources.clean_app_node_db_confirmation
import org.meshtastic.core.resources.clean_node_database_confirmation
import org.meshtastic.core.resources.clean_now
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.ui.util.AlertManager
import org.meshtastic.core.ui.viewmodel.safeLaunch

private const val MIN_DAYS_THRESHOLD = 7f

/**
 * ViewModel for [CleanNodeDatabaseScreen]. Manages the state and logic for cleaning the node database based on
 * specified criteria. The "older than X days" filter is always active.
 */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class CleanNodeDatabaseViewModel(
    private val cleanNodeDatabaseUseCase: CleanNodeDatabaseUseCase,
    private val alertManager: AlertManager,
    private val uiPrefs: UiPrefs,
    private val meshWorkerManager: MeshWorkerManager,
    removalProgress: NodeRemovalProgress,
) : ViewModel() {
    /** MT_SW: progress of removing nodes from the radio, null while nothing is being removed. */
    val removalState = removalProgress.state

    val autoCleanEnabled = uiPrefs.autoCleanNodesEnabled
    val autoCleanInactivityDays = uiPrefs.autoCleanNodesInactivityDays
    val autoCleanCheckIntervalDays = uiPrefs.autoCleanNodesCheckIntervalDays

    fun onAutoCleanEnabledChanged(enabled: Boolean) {
        uiPrefs.setAutoCleanNodesEnabled(enabled)
    }

    fun onAutoCleanInactivityDaysChanged(days: Int) {
        uiPrefs.setAutoCleanNodesInactivityDays(days)
    }

    fun onAutoCleanCheckIntervalDaysChanged(days: Int) {
        uiPrefs.setAutoCleanNodesCheckIntervalDays(days)
        meshWorkerManager.scheduleNodeCleanup(days)
    }

    private val _olderThanDays = MutableStateFlow(30f)
    val olderThanDays = _olderThanDays.asStateFlow()

    private val _onlyUnknownNodes = MutableStateFlow(false)
    val onlyUnknownNodes = _onlyUnknownNodes.asStateFlow()

    private val _ignoreDate = MutableStateFlow(false)
    val ignoreDate = _ignoreDate.asStateFlow()

    private val _keepFavorites = MutableStateFlow(true)
    val keepFavorites = _keepFavorites.asStateFlow()

    private val _onlyMismatchedKeys = MutableStateFlow(false)
    val onlyMismatchedKeys = _onlyMismatchedKeys.asStateFlow()

    private val _nodesToDelete = MutableStateFlow<List<Node>>(emptyList())
    val nodesToDelete = _nodesToDelete.asStateFlow()

    fun onOlderThanDaysChanged(value: Float) {
        _olderThanDays.value = value
    }

    fun onOnlyUnknownNodesChanged(value: Boolean) {
        _onlyUnknownNodes.value = value
        if (!value && _olderThanDays.value < MIN_DAYS_THRESHOLD) {
            _olderThanDays.value = MIN_DAYS_THRESHOLD
        }
    }

    fun onKeepFavoritesChanged(value: Boolean) {
        _keepFavorites.value = value
    }

    fun onOnlyMismatchedKeysChanged(value: Boolean) {
        _onlyMismatchedKeys.value = value
    }

    fun onIgnoreDateChanged(value: Boolean) {
        _ignoreDate.value = value
    }

    /** Updates the list of nodes to be deleted based on the current filter criteria. */
    fun getNodesToDelete() {
        safeLaunch(tag = "getNodesToDelete") {
            _nodesToDelete.value =
                if (_onlyMismatchedKeys.value) {
                    cleanNodeDatabaseUseCase.getMismatchedKeyNodesToClean()
                } else if (_onlyUnknownNodes.value && _ignoreDate.value) {
                    cleanNodeDatabaseUseCase.getAllUnknownNodesToClean()
                } else {
                    cleanNodeDatabaseUseCase.getNodesToClean(
                        olderThanDays = _olderThanDays.value,
                        onlyUnknownNodes = _onlyUnknownNodes.value,
                        currentTimeSeconds = nowSeconds,
                    )
                }
        }
    }

    fun requestCleanNodes() {
        safeLaunch(tag = "requestCleanNodes") {
            val count = _nodesToDelete.value.size
            val message = getStringSuspend(Res.string.clean_node_database_confirmation, count)
            alertManager.showAlert(
                titleRes = Res.string.are_you_sure,
                message = message,
                confirmTextRes = Res.string.clean_now,
                onConfirm = { cleanNodes() },
            )
        }
    }

    fun requestClearAppNodeDatabase() {
        safeLaunch(tag = "requestClearAppNodeDatabase") {
            alertManager.showAlert(
                titleRes = Res.string.are_you_sure,
                message = getStringSuspend(Res.string.clean_app_node_db_confirmation),
                confirmTextRes = Res.string.clean_now,
                onConfirm = { clearAppNodeDatabase() },
            )
        }
    }

    private fun clearAppNodeDatabase() {
        safeLaunch(tag = "clearAppNodeDatabase") {
            cleanNodeDatabaseUseCase.clearAppNodeDatabase(preserveFavorites = _keepFavorites.value)
            _nodesToDelete.value = emptyList()
        }
    }

    /**
     * Deletes the nodes currently queued in [_nodesToDelete] from the database and instructs the mesh service to remove
     * them.
     */
    fun cleanNodes() {
        safeLaunch(tag = "cleanNodes") {
            val nodeNums = _nodesToDelete.value.map { it.num }
            cleanNodeDatabaseUseCase.cleanNodes(nodeNums)
            // Clear the list after deletion or if it was empty
            _nodesToDelete.value = emptyList()
        }
    }
}
