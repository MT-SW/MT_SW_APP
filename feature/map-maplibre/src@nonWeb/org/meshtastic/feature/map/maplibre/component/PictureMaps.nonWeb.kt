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
package org.meshtastic.feature.map.maplibre.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull
import org.maplibre.compose.map.DefaultMapRuntime
import org.maplibre.compose.offline.OfflineStorageState
import org.maplibre.compose.offline.offlineStorage

private const val STORAGE_TIMEOUT_MS = 2_000L

/** Decided once for the life of a map, so the picture source is not changed under it. */
@Composable
internal actual fun rememberHasPictureMaps(): Boolean? {
    val storage = DefaultMapRuntime.instance.offlineStorage
    var found by remember { mutableStateOf(hasPictureMaps(storage.state.value)) }
    LaunchedEffect(Unit) {
        if (found == null) {
            val state =
                withTimeoutOrNull(STORAGE_TIMEOUT_MS) { storage.state.first { it !is OfflineStorageState.Loading } }
            // Not known in time: the usual size is the safe one.
            found = state?.let(::hasPictureMaps) ?: true
            Logger.i { "Map: downloaded picture maps $found" }
        }
    }
    return found
}

/** A picture map is downloaded through a style file of its own (see the offline maps section). */
private fun hasPictureMaps(state: OfflineStorageState): Boolean? = when (state) {
    is OfflineStorageState.Loading -> null
    is OfflineStorageState.Ready -> state.packs.any { it.definition.styleUrl.startsWith("file:") }
    else -> false
}
