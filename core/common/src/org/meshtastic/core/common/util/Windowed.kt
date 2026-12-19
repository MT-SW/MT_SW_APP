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

package org.meshtastic.core.common.util

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit

/**
 * MT_SW: runs [action] for every item with at most [window] running at the same time, in list order. Used where each
 * action waits for a slow device (a radio over Bluetooth) to confirm: one at a time wastes the waiting, all at once
 * overruns the device.
 */
suspend fun <T> List<T>.forEachInWindow(window: Int, action: suspend (T) -> Unit) {
    val permits = Semaphore(window.coerceAtLeast(1))
    coroutineScope { map { item -> async { permits.withPermit { action(item) } } }.awaitAll() }
}
