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
import org.meshtastic.core.ui.theme.LocalMonochrome
import org.meshtastic.feature.map.maplibre.style.Basemap
import org.meshtastic.feature.map.maplibre.style.Basemaps

/**
 * The map shown to a person who has not picked one: drawn on the device (sharp names), light or dark as the theme.
 * The black-and-white themes keep the picture maps, the only ones whose colour can be taken away. Null while the choice
 * is not yet known: the map must not open with one style and change it a moment later.
 */
@Composable
internal fun rememberThemeBasemap(darkTheme: Boolean): Basemap? {
    val drawn = if (darkTheme) Basemaps.Fiord else Basemaps.Liberty
    val picture = if (darkTheme) Basemaps.OpenStreetMapDark else Basemaps.default
    return if (LocalMonochrome.current) picture else rememberUsableOffline(drawn, picture)
}

/** [drawn], or [picture] for whoever has maps downloaded for the picture map only. Null while not yet known. */
@Composable
internal expect fun rememberUsableOffline(drawn: Basemap.Vector, picture: Basemap): Basemap?
