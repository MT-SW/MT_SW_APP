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
package org.meshtastic.core.service

import android.content.Intent
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import androidx.core.net.toUri
import org.meshtastic.core.common.util.PendingIntents
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI

/** A Quick Settings tile that opens one screen of the app. Its name is the one given in the manifest. */
abstract class ScreenQuickSettingsTileService(private val path: String) : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        val tile = qsTile ?: return
        tile.state = Tile.STATE_INACTIVE
        tile.updateTile()
    }

    override fun onClick() {
        super.onClick()
        if (isSecure && isLocked) unlockAndRun(::open) else open()
    }

    private fun open() {
        val intent =
            Intent(Intent.ACTION_VIEW, "$DEEP_LINK_BASE_URI$path".toUri())
                .setPackage(packageName)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startActivityAndCollapse(PendingIntents.activity(this, 0, intent))
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }
}

class MessagesQuickSettingsTileService : ScreenQuickSettingsTileService("/messages")

class MapQuickSettingsTileService : ScreenQuickSettingsTileService("/map")
