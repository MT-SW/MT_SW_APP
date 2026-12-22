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
package org.meshtastic.core.ui.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

private const val TAP_MILLIS = 15
private const val HOLD_MILLIS = 10_000

/** The Vibration API: phones in Chromium vibrate, other browsers ignore it. */
@Composable
actual fun rememberHoldVibration(): HoldVibration = remember {
    object : HoldVibration {
        private var running = false

        override fun start() {
            if (!running) vibrate(HOLD_MILLIS)
            running = true
        }

        override fun stop() {
            if (running) vibrate(0)
            running = false
        }
    }
}

@Composable actual fun rememberTapHaptic(): () -> Unit = { vibrate(TAP_MILLIS) }

private fun vibrate(millis: Int) {
    js("{ if (navigator.vibrate) navigator.vibrate(millis); }")
}
