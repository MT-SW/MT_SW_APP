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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.MAP_RENDERER_AGAIN
import org.meshtastic.core.common.MAP_RENDERER_FILE
import org.meshtastic.core.common.mapRendererInUse
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.mtsw_map_engine_now
import org.meshtastic.core.resources.mtsw_map_engine_unknown
import org.meshtastic.core.resources.mtsw_map_renderer_reset
import org.meshtastic.core.resources.mtsw_map_renderer_reset_summary
import org.meshtastic.core.ui.component.OutlinedButton
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.RestartAlt
import java.io.File

@Composable
internal actual fun MapRendererRow() {
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                // The build the file is about stays, so the next start can tell this from an update.
                val file = File(context.noBackupFilesDir, MAP_RENDERER_FILE)
                runCatching { file.writeText(file.readText().substringBefore('|') + "|" + MAP_RENDERER_AGAIN) }
                    .onFailure { file.delete() }
                Logger.i { "Mapa: sposób rysowania zostanie sprawdzony od nowa po ponownym uruchomieniu" }
            },
        ) {
            Icon(MeshtasticIcons.RestartAlt, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
            Text(stringResource(Res.string.mtsw_map_renderer_reset))
        }
        Text(
            text = stringResource(Res.string.mtsw_map_renderer_reset_summary),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        val engine = mapRendererInUse
        Text(
            text =
            if (engine == null) {
                stringResource(Res.string.mtsw_map_engine_unknown)
            } else {
                stringResource(Res.string.mtsw_map_engine_now, engine)
            },
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}
