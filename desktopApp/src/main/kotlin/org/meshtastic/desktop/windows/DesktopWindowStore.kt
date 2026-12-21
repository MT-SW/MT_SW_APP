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
package org.meshtastic.desktop.windows

import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.first
import org.meshtastic.core.datastore.di.CorePreferencesDataStore
import org.meshtastic.core.navigation.PanelTarget
import java.io.IOException

/** What the desktop windows beside the main one looked like at the last quit. */
internal data class SavedWindows(
    val panels: List<PanelTarget>,
    val panelBounds: Map<PanelTarget, SavedBounds>,
)

/** Persists the open panel windows and each one's geometry. */
@SingleIn(AppScope::class)
@Inject
class DesktopWindowStore(private val dataStore: CorePreferencesDataStore) {

    internal suspend fun load(): SavedWindows {
        // An unreadable store reopens nothing rather than failing the launch.
        val prefs =
            try {
                dataStore.data.first()
            } catch (e: IOException) {
                Logger.w(e) { "Could not read saved desktop windows" }
                emptyPreferences()
            }
        val panels = prefs[OPEN_PANELS].orEmpty().lines().mapNotNull(::panelTargetOf)
        return SavedWindows(panels = panels, panelBounds = savedPanelBounds(prefs))
    }

    private fun savedPanelBounds(prefs: Preferences): Map<PanelTarget, SavedBounds> = prefs
        .asMap()
        .entries
        .mapNotNull { (key, value) ->
            val target = key.name.takeIf { it.startsWith(PANEL_BOUNDS_PREFIX) }?.removePrefix(PANEL_BOUNDS_PREFIX)
            val bounds = SavedBounds.decode(value as? String)
            target?.let(::panelTargetOf)?.let { t -> bounds?.let { t to it } }
        }
        .toMap()

    internal suspend fun setOpenPanels(panels: List<PanelTarget>) = write {
        it[OPEN_PANELS] = panels.joinToString("\n") { p -> p.deepLinkPath }
    }

    internal suspend fun setPanelBounds(target: PanelTarget, bounds: SavedBounds) = write {
        it[panelBoundsKey(target)] = bounds.encode()
    }

    private suspend fun write(change: suspend (MutablePreferences) -> Unit) {
        try {
            dataStore.edit(change)
        } catch (e: IOException) {
            Logger.w(e) { "Could not save desktop windows" }
        }
    }

    private companion object {
        val OPEN_PANELS = stringPreferencesKey("desktop_open_panels")
        const val PANEL_BOUNDS_PREFIX = "desktop_panel_bounds_"

        fun panelBoundsKey(target: PanelTarget): Preferences.Key<String> =
            stringPreferencesKey(PANEL_BOUNDS_PREFIX + target.deepLinkPath)
    }
}
