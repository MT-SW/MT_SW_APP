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

package org.meshtastic.feature.settings.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.MAP_RENDERER_FILE
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mtsw_map_renderer_reset
import org.meshtastic.core.resources.mtsw_map_renderer_reset_summary
import org.meshtastic.core.ui.component.ListItem
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.RestartAlt
import java.io.File

@Composable
internal actual fun MapRendererRow() {
    val context = LocalContext.current
    ListItem(
        text = stringResource(Res.string.mtsw_map_renderer_reset),
        supportingText = stringResource(Res.string.mtsw_map_renderer_reset_summary),
        leadingIcon = MeshtasticIcons.RestartAlt,
        trailingIcon = null,
    ) {
        File(context.noBackupFilesDir, MAP_RENDERER_FILE).delete()
        Logger.i { "Mapa: zapomniany wynik próby rysowania" }
    }
}
