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
package org.meshtastic.feature.settings.export

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import co.touchlab.kermit.Logger
import kotlinx.coroutines.launch
import org.meshtastic.core.ui.util.rememberSaveFileLauncher
import org.meshtastic.core.ui.util.writeWebFile

@Composable
actual fun rememberLogExportSaver(): LogExportSaverLauncher {
    val scope = rememberCoroutineScope()
    val pending = remember { mutableListOf<LogExportContent>() }
    val save = rememberSaveFileLauncher { uri ->
        val export = pending.removeLastOrNull() ?: return@rememberSaveFileLauncher
        scope.launch {
            if (!writeWebFile(uri, export.content)) Logger.w { "Log export could not be written" }
        }
    }
    return LogExportSaverLauncher { export ->
        pending.clear()
        pending.add(export)
        save(export.fileName, export.mimeType)
    }
}
