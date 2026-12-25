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
     * window does not come up and [takeBack] is not null, this window takes the device again; true also shows it.
     */
    fun open(slotId: Int, address: String, name: String?, copyFromMain: Boolean, takeBack: Boolean?) {
        val windows = AppProfiles.windows ?: return
        val profile = AppProfiles.forSlot(slotId)
        windows.open(profile)
        // The application's scope: leaving the screen must not stop the copy half way.
        appScope.launch {
            safeCatching { handoff.prepare(profile, address, name, copyFromMain) }
                .onFailure { Logger.w(it) { "Profile $profile: nothing could be left for it" } }
            if (!safeCatching { started(windows, profile, address) }.getOrDefault(true)) {
                Logger.e { "Profile $profile: the window did not start, the device is taken back" }
                if (takeBack != null) handoff.takeBack(address, shown = takeBack)
            }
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

    /** Asks the window that has [address] to close. */
    fun ask(claims: RadioClaims, address: String, disconnect: Boolean) {
        appScope.launch {
            safeCatching { claims.ask(address, disconnect) }
                .onFailure { Logger.w(it) { "The other window could not be asked to close" } }
        }
    }
}
