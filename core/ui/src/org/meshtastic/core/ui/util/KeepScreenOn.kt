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
@file:Suppress("TooManyFunctions", "ModifierComposed")

package org.meshtastic.core.ui.util

import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed

/**
 * Keeps the screen awake while [enabled] is true, as a modifier like in the original app. MT_SW: it goes through our
 * own [KeepScreenOn] on every platform, because Compose's own modifier does nothing on the iPhone/iPad, and it also
 * holds the platform's [LocalScreenWakeLock] (desktop keeps the system awake through it).
 */
fun Modifier.keepScreenOnWhile(enabled: Boolean): Modifier = composed {
    KeepScreenOn(enabled)
    val lock = LocalScreenWakeLock.current
    val currentLock = rememberUpdatedState(lock)
    DisposableEffect(enabled, currentLock.value) {
        val held = if (enabled) currentLock.value?.acquire() else null
        onDispose { held?.close() }
    }
    this
}
