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
package org.meshtastic.core.service.background

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import okio.Buffer
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.database.DatabaseBackupOperations
import org.meshtastic.core.database.DeviceDatabases
import org.meshtastic.core.database.RestoreStageResult
import org.meshtastic.core.repository.AppDataBundle
import org.meshtastic.core.repository.AppDataFiles
import org.meshtastic.core.repository.AppSettingsBackupOperations
import org.meshtastic.core.repository.CombinedAppDataFiles
import org.meshtastic.core.repository.ProfileHandoffOperations
import org.meshtastic.core.repository.ProfileStart
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioSlotsPrefs
import org.meshtastic.core.repository.SettingsBackupScope
import org.meshtastic.core.repository.UiPrefs

/**
 * The handoff is a few lines of text (device, name, language, whether it is a copy) followed by the same file as "Kopia
 * danych aplikacji" when the person chose to copy from the main profile, or by the look settings alone.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class ProfileHandoffImpl(
    private val settings: AppSettingsBackupOperations,
    private val databases: DeviceDatabases,
    private val backup: DatabaseBackupOperations,
    private val slotsPrefs: RadioSlotsPrefs,
    private val uiPrefs: UiPrefs,
    private val radioController: RadioController,
    dataParts: Set<AppDataFiles>,
) : ProfileHandoffOperations {
    private val dataFiles = CombinedAppDataFiles(dataParts)

    override suspend fun prepare(profile: Int, address: String, name: String?, copyFromMain: Boolean) {
        val windows = AppProfiles.windows ?: return
        val scope = if (copyFromMain) SettingsBackupScope.All else SettingsBackupScope.Look
        val json = Buffer().also { settings.export(scope, it) }.readByteArray()
        windows.writeHandoff(profile) { sink ->
            sink.writeUtf8(oneLine(address) + "\n")
            sink.writeUtf8(oneLine(name.orEmpty()) + "\n")
            sink.writeUtf8(oneLine(uiPrefs.locale.value) + "\n")
            sink.writeUtf8("$copyFromMain\n")
            AppDataBundle.writeHeader(sink, json, dataFiles.takeIf { copyFromMain })
            if (copyFromMain) {
                // A device that was never read has no database yet: the profile then starts without history.
                safeCatching { backup.export(databases.databaseNameFor(address), sink) }
                    .onFailure { Logger.w { "Profile $profile: no history copied (${it::class.simpleName})" } }
            }
        }
        Logger.i { "Profile $profile: handoff left, copy=$copyFromMain" }
    }

    override suspend fun apply(): ProfileStart? {
        val windows = AppProfiles.windows ?: return null
        var start: ProfileStart? = null
        val found = windows.readHandoff { source ->
            val address = source.readUtf8LineStrict()
            val name = source.readUtf8LineStrict().takeIf { it.isNotEmpty() }
            val locale = source.readUtf8LineStrict()
            val copy = source.readUtf8LineStrict().toBoolean()
            dataFiles.discard()
            val json = AppDataBundle.readHeader(source, dataFiles::stage)
            if (json != null) {
                settings.import(if (copy) SettingsBackupScope.All else SettingsBackupScope.Look, Buffer().write(json))
            }
            if (copy) {
                safeCatching { dataFiles.commit() }.onFailure { Logger.w { "Profile: not all data copied" } }
                if (!source.exhausted()) {
                    val result = backup.stageRestore(databases.databaseNameFor(address), source)
                    Logger.i { "Profile: history copied = ${result == RestoreStageResult.Staged}" }
                }
            }
            uiPrefs.setLocale(locale)
            start = ProfileStart(address, name)
        }
        // The person has already read the notice and finished the introduction in the main window.
        uiPrefs.setDataNoticeAcceptedAt(org.meshtastic.core.common.util.nowMillis)
        uiPrefs.setAppIntroCompleted(true)
        Logger.i { "Profile ${AppProfiles.current}: started, handoff found=$found" }
        return start
    }

    override suspend fun connect(start: ProfileStart) {
        val known = slotsPrefs.slots.value.firstOrNull { it.address == start.address }
        val id = known?.id ?: slotsPrefs.put(start.address, start.name)
        if (id != null) {
            slotsPrefs.setOff(id, false)
            slotsPrefs.select(id)
        }
        radioController.setDeviceAddress(start.address)
    }

    private fun oneLine(text: String) = text.replace('\n', ' ').replace('\r', ' ')
}
