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
import org.meshtastic.feature.map.maplibre.LocalMapLibreRuntimeProbe
import org.meshtastic.feature.map.maplibre.style.Basemap
import org.meshtastic.feature.map.maplibre.style.Basemaps

private const val STORAGE_TIMEOUT_MS = 2_000L

/**
 * Maps downloaded earlier for the picture map (the earlier default) do not work with the drawn one. Whoever has such
 * a download and none of the new dark map keeps the darkened picture map, so the map does not go blank without network.
 */
@Composable
internal actual fun rememberDarkBasemap(): Basemap? {
    if (!LocalMapLibreRuntimeProbe.current()) return Basemaps.Fiord
    val storage = DefaultMapRuntime.instance.offlineStorage
    var chosen by remember { mutableStateOf(darkBasemapFor(storage.state.value)) }
    LaunchedEffect(Unit) {
        if (chosen == null) {
            val state =
                withTimeoutOrNull(STORAGE_TIMEOUT_MS) { storage.state.first { it !is OfflineStorageState.Loading } }
            chosen = state?.let(::darkBasemapFor) ?: Basemaps.Fiord
            Logger.i { "Map: dark default ${chosen?.id}" }
        }
    }
    return chosen
}

/** Null while the downloaded maps are still being read. */
private fun darkBasemapFor(state: OfflineStorageState): Basemap? = when (state) {
    is OfflineStorageState.Loading -> null

    is OfflineStorageState.Ready -> {
        val styles = state.packs.map { it.definition.styleUrl }
        val onlyPictureMaps = styles.any { it.startsWith("file:") } && Basemaps.Fiord.styleUri !in styles
        if (onlyPictureMaps) Basemaps.OpenStreetMapDark else Basemaps.Fiord
    }

    else -> Basemaps.Fiord
}
