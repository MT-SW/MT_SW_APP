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
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.dropWhile
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import okio.Buffer
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioClaims
import org.meshtastic.core.common.profile.RadioLink
import org.meshtastic.core.common.profile.RadioRelayControls
import org.meshtastic.core.common.profile.RelayClient
import org.meshtastic.core.common.profile.RelayMessage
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
@Suppress("TooManyFunctions") // Both ends of one handoff: the main window and the separate one.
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
    private val pool: RadioTransportPool,
    dataParts: Set<AppDataFiles>,
) : ProfileHandoffOperations {
    private val dataFiles = CombinedAppDataFiles(dataParts)

    /** The devices whose window started with a copy of the history, so what arrived is read there. */
    private val copied = mutableSetOf<String>()

    /** How many channels of separate windows each device has. */
    private val sessions = mutableMapOf<String, Int>()
    private val sessionsLock = Mutex()

    override suspend fun prepare(profile: Int, address: String, name: String?, copyFromMain: Boolean) {
        val windows = AppProfiles.windows ?: return
        val key = RadioClaimControls.key(address)
        if (copyFromMain) copied += key else copied -= key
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
        // The same number as in the main window, whose place this window was opened from.
        val id = known?.id ?: slotsPrefs.put(start.address, start.name, AppProfiles.current - 1)
        if (id != null) {
            slotsPrefs.setOff(id, false)
            slotsPrefs.select(id)
        }
        // The app has already started to connect a device saved before; asking again would break that off and begin
        // anew.
        if (radioPrefs.devAddr.value != start.address) radioController.setDeviceAddress(start.address)
    }

    override suspend fun obey() {
        val claims = RadioClaimControls.current ?: return
        if (AppProfiles.isMain) {
            serveWindows(claims)
            return
        }
        coroutineScope {
            launch { obeyErase() }
            launch { closeAfterDisconnect() }
            obeyRadios(claims)
        }
    }

    /** The main window keeps every link and passes it on to the windows that ask. */
    private suspend fun serveWindows(claims: RadioClaims) {
        val relay = RadioRelayControls.current ?: return
        coroutineScope { relay.clients.collect { client -> launch { serve(claims, client) } } }
    }

    private suspend fun serve(claims: RadioClaims, client: RelayClient) {
        val out = Channel<ByteArray>(Channel.UNLIMITED)
        val first = CompletableDeferred<Byte>()
        val end =
            RelayEnd(
                onFrame = { out.trySend(byteArrayOf(RelayMessage.FRAME) + it) },
                onLost = { out.close() },
            )
        coroutineScope {
            val reading = launch {
                safeCatching {
                    client.connection.incoming.collect { message ->
                        val kind = message.firstOrNull() ?: return@collect
                        first.complete(kind)
                        if (kind == RelayMessage.FRAME) {
                            pool.sendFromRelay(client.address, message.copyOfRange(1, message.size), end.onFrame)
                        }
                    }
                }
                first.completeExceptionally(IllegalStateException("Closed before anything was said"))
                out.close()
            }
            try {
                when (safeCatching { first.await() }.getOrNull()) {
                    RelayMessage.OFF -> {
                        letGo(RadioClaimControls.key(client.address))
                        // The place lets go a moment later; then the link ends at once.
                        delay(SAY_MS)
                        pool.closeIfUnused(client.address)
                    }

                    RelayMessage.OPEN -> passOn(claims, client, end, out)
                }
            } finally {
                client.connection.close()
                reading.cancel()
            }
        }
    }

    private suspend fun passOn(claims: RadioClaims, client: RelayClient, end: RelayEnd, out: Channel<ByteArray>) {
        val windows = AppProfiles.windows ?: return
        val key = RadioClaimControls.key(client.address)
        // A device a window uses is one that is on here too, so closing that window never ends its link.
        slotsPrefs.slots.value
            .filter { RadioClaimControls.key(it.address) == key }
            .forEach { slotsPrefs.setOff(it.id, false) }
        val already = client.address in pool.connectedAddresses.value
        say(claims, key, +1, if (already) RadioLink.Connected else RadioLink.Connecting)
        try {
            val open = safeCatching {
                pool.attachRelay(client.address, end)
            }
                .onFailure { Logger.w(it) { "Profile ${client.profile}: its device could not be opened" } }
                .getOrDefault(false)
            if (!open) return
            say(claims, key, 0, RadioLink.Connected)
            Logger.i { "Profile ${client.profile}: uses its device through this window" }
            coroutineScope {
                val watching = launch {
                    while (windows.isOpen(client.profile)) delay(WINDOW_POLL_MS)
                    out.close()
                }
                safeCatching {
                    client.connection.send(byteArrayOf(RelayMessage.READY))
                    for (message in out) client.connection.send(message)
                }
                watching.cancel()
            }
        } finally {
            withContext(NonCancellable) {
                pool.detachRelay(client.address, end)
                // The window may only be reopening its channel; the card must not change for that.
                if (windows.isOpen(client.profile)) delay(REOPEN_MS)
                say(claims, key, -1, RadioLink.Disconnected)
                Logger.i { "Profile ${client.profile}: no longer uses its device" }
                if (key in copied) markRead(client.address)
            }
        }
    }

    /** Keeps [RadioClaimControls.relayed] in step with the channels there are. */
    private suspend fun say(claims: RadioClaims, key: String, change: Int, link: RadioLink) {
        sessionsLock.withLock {
            val count = (sessions[key] ?: 0) + change
            if (count > 0) sessions[key] = count else sessions -= key
            RadioClaimControls.relayed.update {
                when {
                    count <= 0 -> it - key

                    // A channel that ends or starts beside a working one changes nothing on the card.
                    change < 0 || it[key] == RadioLink.Connected -> it

                    else -> it + (key to link)
                }
            }
        }
        claims.refresh()
    }

    private suspend fun markRead(address: String) {
        safeCatching {
            databases.withDeviceDb(address, includeActive = true) { it.packetDao().clearAllUnreadCounts() }
        }
            .onFailure { Logger.w { "Profile: the messages could not be marked as read" } }
    }

    /** Tells the main window that the device was disconnected on purpose here. */
    private suspend fun sayOff() {
        val relay = RadioRelayControls.current ?: return
        slotsPrefs.slots.value.forEach { slot ->
            safeCatching {
                relay.connect(slot.address)?.let { channel ->
                    channel.send(byteArrayOf(RelayMessage.OFF))
                    delay(SAY_MS)
                    channel.close()
                }
            }
                .onFailure { Logger.w(it) { "The main window could not be told of the disconnect" } }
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
        sayOff()
        AppProfiles.windows?.closeErased(getStringSuspend(Res.string.mtsw_profile_left_tab))
    }

    private suspend fun obeyRadios(claims: RadioClaims) {
        claims.requests.collect { request ->
            Logger.i { "Profile ${AppProfiles.current}: asked to close, disconnect=${request.disconnect}" }
            if (request.disconnect) {
                letGo(request.key)
                // The choice is written down, and the main window told, before this one is gone.
                delay(CLOSE_WAIT_MS)
            }
            // The link is the main window's, so ending here never breaks it. A tab the browser will not close shows
            // a note instead.
            AppProfiles.windows?.closeErased(getStringSuspend(Res.string.mtsw_profile_left_tab))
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
        const val WINDOW_POLL_MS = 1_000L
        const val SAY_MS = 300L
        const val REOPEN_MS = 5_000L
        const val CLOSE_WAIT_MS = 1_500L
    }
}
