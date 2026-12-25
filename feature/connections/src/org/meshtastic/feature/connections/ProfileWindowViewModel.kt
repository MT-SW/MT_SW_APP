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
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioClaims
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.repository.ProfileHandoffOperations

private const val START_POLL_MS = 500L

/** How many looks in a row must find no window and no program before it counts as not started. */
private const val GONE_POLLS = 120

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
     * Opens the window of [slotId]; must be called straight from a click, or a browser blocks the new tab. Nothing
     * happens to the link: this window keeps it and the new one uses it through here.
     */
    fun open(slotId: Int, address: String, name: String?, copyFromMain: Boolean) {
        val windows = AppProfiles.windows ?: return
        val profile = AppProfiles.forSlot(slotId)
        windows.open(profile)
        val key = RadioClaimControls.key(address)
        RadioClaimControls.opening.update { it + key }
        // The application's scope: leaving the screen must not stop the copy half way.
        appScope.launch {
            try {
                safeCatching { handoff.prepare(profile, address, name, copyFromMain) }
                    .onFailure { Logger.w(it) { "Profile $profile: nothing could be left for it" } }
                var gone = 0
                while (key !in RadioClaimControls.relayed.value && gone < GONE_POLLS) {
                    delay(START_POLL_MS)
                    gone = if (windows.isOpen(profile) || windows.isStarting(profile)) 0 else gone + 1
                }
                if (gone >= GONE_POLLS) Logger.e { "Profile $profile: the window did not start" }
            } finally {
                RadioClaimControls.opening.update { it - key }
            }
        }
    }

    /** Asks the window that has [address] to close. */
    fun ask(claims: RadioClaims, address: String, disconnect: Boolean) {
        appScope.launch {
            safeCatching { claims.ask(address, disconnect) }
                .onFailure { Logger.w(it) { "The other window could not be asked to close" } }
        }
    }
}
