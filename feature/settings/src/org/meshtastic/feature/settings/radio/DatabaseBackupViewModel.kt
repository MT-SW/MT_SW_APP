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
package org.meshtastic.feature.settings.radio

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import okio.Buffer
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.nowInstant
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.database.DatabaseBackup
import org.meshtastic.core.database.DatabaseBackupOperations
import org.meshtastic.core.database.RestoreStageResult
import org.meshtastic.core.repository.AppDataBundle
import org.meshtastic.core.repository.AppDataFiles
import org.meshtastic.core.repository.AppSettingsBackupOperations
import org.meshtastic.core.repository.CombinedAppDataFiles
import org.meshtastic.core.repository.FileService
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.SettingsBackupScope
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.app_database_backup_disconnect_confirmation
import org.meshtastic.core.resources.app_database_backup_failed
import org.meshtastic.core.resources.app_database_backup_saved
import org.meshtastic.core.resources.app_database_merge_done
import org.meshtastic.core.resources.app_database_merge_failed
import org.meshtastic.core.resources.app_database_restore_confirmation
import org.meshtastic.core.resources.app_database_restore_confirmation_all_radios
import org.meshtastic.core.resources.app_database_restore_corrupt
import org.meshtastic.core.resources.app_database_restore_failed
import org.meshtastic.core.resources.app_database_restore_not_backup
import org.meshtastic.core.resources.app_database_restore_staged
import org.meshtastic.core.resources.app_database_restore_staged_reload
import org.meshtastic.core.resources.app_database_restore_wrong_version
import org.meshtastic.core.resources.are_you_sure
import org.meshtastic.core.resources.cancel
import org.meshtastic.core.resources.disconnect
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.reload
import org.meshtastic.core.resources.restore_app_database
import org.meshtastic.core.ui.util.AlertManager
import org.meshtastic.core.ui.viewmodel.safeLaunch
import org.meshtastic.core.ui.viewmodel.stateInWhileSubscribed
import org.meshtastic.feature.settings.settingsPlatform
import org.meshtastic.sdk.ConnectionState

/** Backs up the app database for the connected device, and stages a restore that applies on the next launch. */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class DatabaseBackupViewModel(
    private val backupService: DatabaseBackupOperations,
    private val fileService: FileService,
    private val nodeRepository: NodeRepository,
    private val radioController: RadioController,
    private val radioPrefs: RadioPrefs,
    private val alertManager: AlertManager,
    private val settingsBackup: AppSettingsBackupOperations,
    dataParts: Set<AppDataFiles>,
) : ViewModel() {

    private val dataFiles = CombinedAppDataFiles(dataParts)

    /** The database and device a backup or restore acts on, captured before disconnecting switches databases. */
    private class Target(val dbName: String, val deviceId: String?)

    private var target: Target? = null

    /** False until some device has a database, so there is nothing to back up or restore into. */
    val hasDeviceDatabase: StateFlow<Boolean> =
        radioController.connectionState
            .map { safeCatching { backupService.backupTargetName() != null }.getOrDefault(false) }
            .stateInWhileSubscribed(initialValue = false)

    private suspend fun captureTarget(): Target? =
        backupService.backupTargetName()?.let { Target(it, nodeRepository.myNodeInfo.value?.deviceId) }

    /** File name offered by the save picker: device id and today's date. */
    fun suggestedFileName(): String =
        DatabaseBackup.fileName(target?.deviceId ?: nodeRepository.myNodeInfo.value?.deviceId, nowInstant)

    /**
     * Runs [onReady] now when the radio is disconnected or stopped trying. Otherwise, including while it sleeps,
     * connects or retries, asks first and, once confirmed, disconnects the radio the same way the Connections screen
     * does, then runs [onReady]. The backup or restore binds to the device database active before the disconnect or,
     * already disconnected, to the last device's; with no device database it does not proceed.
     */
    fun runWhenDisconnected(onReady: () -> Unit) {
        val state = radioController.connectionState.value
        if (state is ConnectionState.Disconnected || state is ConnectionState.Failed) {
            safeLaunch(tag = "databaseBackupTarget") {
                target = captureTarget() ?: return@safeLaunch
                onReady()
            }
            return
        }
        alertManager.showAlert(
            titleRes = Res.string.are_you_sure,
            messageRes = Res.string.app_database_backup_disconnect_confirmation,
            confirmTextRes = Res.string.disconnect,
            onConfirm = {
                safeLaunch(tag = "databaseBackupDisconnect") {
                    val captured = captureTarget()
                    radioPrefs.setDevName(null)
                    radioController.setDeviceAddress(NO_DEVICE_SELECTED)
                    target = captured ?: return@safeLaunch
                    onReady()
                }
            },
        )
    }

    fun backup(uri: CommonUri) {
        val dbName = target?.dbName ?: return
        safeLaunch(tag = "databaseBackup") {
            // One file holds everything: all the app settings, the user's other data, then the radio's database.
            val settings = Buffer().also { settingsBackup.export(SettingsBackupScope.All, it) }.readByteArray()
            val written =
                fileService.write(uri) { sink ->
                    AppDataBundle.writeHeader(sink, settings, dataFiles)
                    backupService.export(dbName, sink)
                }
            val message =
                getStringSuspend(
                    if (written) Res.string.app_database_backup_saved else Res.string.app_database_backup_failed,
                )
            alertManager.showAlert(message = message)
        }
    }

    /** Asks for confirmation, then calls [onConfirmed] so the caller can open its file picker. */
    fun confirmRestore(onConfirmed: () -> Unit) {
        safeLaunch(tag = "databaseRestoreConfirm") {
            alertManager.showAlert(
                titleRes = Res.string.are_you_sure,
                message =
                getStringSuspend(
                    if (settingsPlatform.databasePerDevice) {
                        Res.string.app_database_restore_confirmation
                    } else {
                        Res.string.app_database_restore_confirmation_all_radios
                    },
                ),
                confirmTextRes = Res.string.restore_app_database,
                onConfirm = onConfirmed,
            )
        }
    }

    fun restore(uri: CommonUri) {
        val dbName = target?.dbName ?: return
        safeLaunch(tag = "databaseRestore") {
            var result: RestoreStageResult = RestoreStageResult.Failed(IllegalStateException("file not readable"))
            var settings: ByteArray? = null
            dataFiles.discard()
            fileService.read(uri) { source ->
                settings = AppDataBundle.readHeader(source, dataFiles::stage)
                result = backupService.stageRestore(dbName, source)
            }
            // Settings and other data apply only once the database part has been accepted, so a bad file changes
            // nothing.
            val saved = settings
            if (result is RestoreStageResult.Staged && saved != null) {
                settingsBackup.import(SettingsBackupScope.All, Buffer().write(saved))
                safeCatching { dataFiles.commit() }.onFailure { Logger.w { "Not all data restored: ${it.message}" } }
            } else {
                dataFiles.discard()
            }
            val reloadApp = settingsPlatform.reloadApp
            if (result == RestoreStageResult.Staged && reloadApp != null) {
                // Nothing applies the restore until the app restarts, so offer that restart instead of describing it.
                alertManager.showAlert(
                    message = getStringSuspend(Res.string.app_database_restore_staged_reload),
                    confirmTextRes = Res.string.reload,
                    onConfirm = reloadApp,
                    dismissTextRes = Res.string.cancel,
                    onDismiss = {},
                )
            } else {
                alertManager.showAlert(message = restoreMessage(result))
            }
        }
    }

    /** Merges the statistics of the nodes both this app's database and the chosen backup know; no restart needed. */
    fun mergeFromBackup(uri: CommonUri) {
        safeLaunch(tag = "databaseMerge") {
            val dbName = backupService.backupTargetName()
            var written: Int? = null
            if (dbName != null) {
                fileService.read(uri) { source ->
                    AppDataBundle.readHeader(source)
                    written = backupService.mergeFromBackup(dbName, source)
                }
            }
            val count = written
            alertManager.showAlert(
                message =
                if (count == null) {
                    getStringSuspend(Res.string.app_database_merge_failed)
                } else {
                    getStringSuspend(Res.string.app_database_merge_done, count)
                },
            )
        }
    }

    private suspend fun restoreMessage(result: RestoreStageResult): String = when (result) {
        RestoreStageResult.Staged -> getStringSuspend(Res.string.app_database_restore_staged)

        is RestoreStageResult.Failed -> getStringSuspend(Res.string.app_database_restore_failed)

        is RestoreStageResult.Invalid ->
            when (val reason = result.reason) {
                is DatabaseBackup.Validation.SchemaMismatch ->
                    getStringSuspend(Res.string.app_database_restore_wrong_version, reason.found, reason.expected)

                DatabaseBackup.Validation.Corrupt -> getStringSuspend(Res.string.app_database_restore_corrupt)

                else -> getStringSuspend(Res.string.app_database_restore_not_backup)
            }
    }
}

/** The device address that means "no radio selected"; the same value `ScannerViewModel.disconnect` persists. */
private const val NO_DEVICE_SELECTED = "n"
