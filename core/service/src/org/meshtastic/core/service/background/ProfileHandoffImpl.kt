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
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.dropWhile
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import okio.Buffer
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioClaims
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
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.RadioSlotsPrefs
import org.meshtastic.core.repository.SettingsBackupScope
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.mtsw_profile_left_tab
import org.meshtastic.core.resources.mtsw_shared_wiped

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
    private val radioPrefs: RadioPrefs,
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

    override suspend fun takeBack(address: String, shown: Boolean, read: Boolean) {
        // The window had a copy of the history, so what was waiting here has been read there.
        if (read) {
            safeCatching {
                databases.withDeviceDb(address, includeActive = true) { it.packetDao().clearAllUnreadCounts() }
            }
                .onFailure { Logger.w { "Profile: the messages could not be marked as read" } }
        }
        val slot = slotsPrefs.slots.value.firstOrNull { it.address == address } ?: return
        slotsPrefs.setOff(slot.id, false)
        if (shown) {
            slotsPrefs.select(slot.id)
            radioController.setDeviceAddress(address)
        }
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
        // The main window lets go of the device a moment after it asked for this window.
        RadioClaimControls.current?.let { claims ->
            withTimeoutOrNull(RELEASE_WAIT_MS) {
                do {
                    claims.refresh()
                    val busy = RadioClaimControls.isElsewhere(start.address)
                    if (busy) delay(RELEASE_STEP_MS)
                } while (busy)
            }
        }
        val known = slotsPrefs.slots.value.firstOrNull { it.address == start.address }
        // The same number as in the main window, whose place this window was opened from.
        val id = known?.id ?: slotsPrefs.put(start.address, start.name, AppProfiles.current - 1)
        if (id != null) {
            slotsPrefs.setOff(id, false)
            slotsPrefs.select(id)
        }
        radioController.setDeviceAddress(start.address)
    }

    override suspend fun obey() {
        val claims = RadioClaimControls.current ?: return
        if (AppProfiles.isMain) return
        coroutineScope {
            launch { obeyErase() }
            launch { closeAfterDisconnect() }
            obeyRadios(claims)
        }
    }

    /** The main window is about to erase all data: this one ends first. */
    private suspend fun obeyErase() {
        val windows = AppProfiles.windows ?: return
        windows.closeRequests.collect {
            Logger.i { "Profile ${AppProfiles.current}: closing, all data is being erased" }
            windows.closeErased(getStringSuspend(Res.string.mtsw_shared_wiped))
        }
    }

    /**
     * A device disconnected on purpose takes its window with it, however that was done: its place is then switched off.
     * A lost link (out of range, a restart of the radio) switches nothing off and the window stays.
     */
    private suspend fun closeAfterDisconnect() {
        val switchedOff =
            combine(slotsPrefs.slots, slotsPrefs.offIds) { slots, off ->
                slots.isNotEmpty() && slots.all { it.id in off }
            }
                // A place left switched off from before is not a disconnect of this run.
                .dropWhile { it }
        combine(switchedOff, RadioClaimControls.leaving) { off, leaving -> off || leaving }.first { it }
        Logger.i { "Profile ${AppProfiles.current}: the device was disconnected, the window closes" }
        // Long enough for the main window to see it was let go of, so that it does not take the device back.
        delay(LEFT_WAIT_MS)
        AppProfiles.windows?.closeErased(getStringSuspend(Res.string.mtsw_profile_left_tab))
    }

    private suspend fun obeyRadios(claims: RadioClaims) {
        claims.requests.collect { request ->
            Logger.i { "Profile ${AppProfiles.current}: asked to close, disconnect=${request.disconnect}" }
            if (request.disconnect) {
                letGo(request.key)
                // The choice is written down before the window is gone.
                delay(CLOSE_WAIT_MS)
            }
            AppProfiles.windows?.close()
            // Still here: a tab opened by hand cannot be closed, so at least the device is freed.
            delay(CLOSE_WAIT_MS)
            if (!request.disconnect) letGo(request.key)
        }
    }

    private suspend fun letGo(key: String) {
        slotsPrefs.slots.value
            .filter { RadioClaimControls.key(it.address) == key }
            .forEach { slotsPrefs.setOff(it.id, true) }
        if (radioPrefs.devAddr.value?.let(RadioClaimControls::key) == key) {
            radioPrefs.setDevName(null)
            radioController.setDeviceAddress("n")
        }
    }

    private fun oneLine(text: String) = text.replace('\n', ' ').replace('\r', ' ')

    private companion object {
        const val RELEASE_WAIT_MS = 20_000L
        const val RELEASE_STEP_MS = 500L
        const val CLOSE_WAIT_MS = 1_500L
        const val LEFT_WAIT_MS = 4_000L
    }
}
