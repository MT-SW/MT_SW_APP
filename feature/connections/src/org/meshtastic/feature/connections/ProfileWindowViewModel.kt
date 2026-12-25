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
package org.meshtastic.feature.connections

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.ProfileWindows
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioClaims
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.repository.ProfileHandoffOperations

private const val START_POLL_MS = 500L
private const val START_POLLS = 120
private const val GRACE_POLLS = 30
private const val SETTLE_MS = 5_000L
private const val WATCH_POLL_MS = 1_000L
private const val CLOSED_POLLS = 3
private const val RELEASED_POLLS = 3

/** The devices "Rozłącz" was chosen for; their windows end without the main one connecting them again. */
private val keptOff = mutableSetOf<String>()

/** MT_SW: opens a saved radio in a window (computer) or tab (browser) of its own. */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class ProfileWindowViewModel(
    private val handoff: ProfileHandoffOperations,
    private val appScope: ApplicationCoroutineScope,
) : ViewModel() {

    /** Tells [onResult] whether the window of [slotId] is open already. */
    fun check(slotId: Int, onResult: (Boolean) -> Unit) {
        val windows = AppProfiles.windows ?: return
        viewModelScope.launch {
            onResult(safeCatching { windows.isOpen(AppProfiles.forSlot(slotId)) }.getOrDefault(false))
        }
    }

    /**
     * Opens the window of [slotId]; must be called straight from a click, or a browser blocks the new tab. When the
     * window ends, or does not come up, and [takeBack] is not null, this window connects the device again (true also
     * shows it), unless it was disconnected on purpose.
     */
    fun open(slotId: Int, address: String, name: String?, copyFromMain: Boolean, takeBack: Boolean?) {
        val windows = AppProfiles.windows ?: return
        val profile = AppProfiles.forSlot(slotId)
        windows.open(profile)
        val key = RadioClaimControls.key(address)
        keptOff -= key
        // It comes back, so on the card it is never "disconnected" in between.
        if (takeBack != null) RadioClaimControls.lent.update { it + key }
        // The application's scope: leaving the screen must not stop the copy half way.
        appScope.launch {
            safeCatching { handoff.prepare(profile, address, name, copyFromMain) }
                .onFailure { Logger.w(it) { "Profile $profile: nothing could be left for it" } }
            val started = safeCatching { started(windows, profile, address) }.getOrDefault(true)
            if (!started) Logger.e { "Profile $profile: the window did not start" }
            if (takeBack == null) return@launch
            val back = !started || safeCatching { ended(windows, profile, address) }.getOrDefault(false)
            if (back && RadioClaimControls.key(address) !in keptOff) {
                Logger.i { "Profile $profile: the device is taken back, shown=$takeBack" }
                handoff.takeBack(address, shown = takeBack, read = copyFromMain)
            }
            RadioClaimControls.lent.update { it - key }
        }
    }

    /** Waits for the new window to take the device and stay; false when it ended or never appeared. */
    private suspend fun started(windows: ProfileWindows, profile: Int, address: String): Boolean {
        val claims = RadioClaimControls.current ?: return true
        repeat(START_POLLS) { poll ->
            delay(START_POLL_MS)
            claims.refresh()
            if (RadioClaimControls.isElsewhere(address)) {
                delay(SETTLE_MS)
                return windows.isOpen(profile)
            }
            if (poll >= GRACE_POLLS && !windows.isOpen(profile)) return false
        }
        return windows.isOpen(profile)
    }

    /**
     * Waits until the window is gone, however it ended. False when it had let go of the device well before that, which
     * means it was disconnected there.
     */
    private suspend fun ended(windows: ProfileWindows, profile: Int, address: String): Boolean {
        val claims = RadioClaimControls.current ?: return false
        var closed = 0
        var released = 0
        // A reloaded tab is away for a moment, so one look is not enough.
        while (closed < CLOSED_POLLS) {
            delay(WATCH_POLL_MS)
            claims.refresh()
            if (windows.isOpen(profile)) {
                closed = 0
                released = if (RadioClaimControls.isElsewhere(address)) 0 else released + 1
                // Let go of in the window itself: from now on the card says so.
                val key = RadioClaimControls.key(address)
                RadioClaimControls.lent.update { if (released < RELEASED_POLLS) it + key else it - key }
            } else {
                closed++
            }
        }
        return released < RELEASED_POLLS
    }

    /** Asks the window that has [address] to close. */
    fun ask(claims: RadioClaims, address: String, disconnect: Boolean) {
        val key = RadioClaimControls.key(address)
        if (disconnect) {
            keptOff += key
            RadioClaimControls.lent.update { it - key }
        } else {
            keptOff -= key
        }
        appScope.launch {
            safeCatching { claims.ask(address, disconnect) }
                .onFailure { Logger.w(it) { "The other window could not be asked to close" } }
        }
    }
}
