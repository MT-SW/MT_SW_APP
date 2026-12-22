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
package org.meshtastic.ios.map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okio.ByteString.Companion.encodeUtf8
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import okio.SYSTEM
import okio.buffer
import okio.use
import org.meshtastic.core.common.util.ioDispatcher
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.ui.util.rememberOpenFileLauncher
import org.meshtastic.feature.map.tiles.BasemapViewModel
import org.meshtastic.feature.map.tiles.CustomTileProviderConfig
import platform.Foundation.NSApplicationSupportDirectory
import platform.Foundation.NSSearchPathForDirectoriesInDomains
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask
import kotlin.uuid.Uuid

/**
 * Stored instead of a full path: iPhone moves the app's folder on an update, so only the file name stays valid.
 */
private const val PREFIX = "mbtiles:"

/** An MBTiles archive is an SQLite database; anything else would crash the map, so it is not accepted. */
private val SQLITE_HEADER = "SQLite format 3".encodeUtf8()

private fun mbTilesFolder(): Path =
    (NSSearchPathForDirectoriesInDomains(NSApplicationSupportDirectory, NSUserDomainMask, true).first() as String)
        .toPath() / "mbtiles"

/** The current path of a stored archive, or null if it has gone. */
internal fun iosTileArchivePath(localUri: String): String? {
    if (!localUri.startsWith(PREFIX)) return null
    val file = mbTilesFolder() / localUri.removePrefix(PREFIX)
    return file.toString().takeIf { FileSystem.SYSTEM.exists(file) }
}

private fun copyArchive(source: Path, target: Path): Boolean {
    val isDatabase =
        FileSystem.SYSTEM.source(source).buffer().use {
            it.request(SQLITE_HEADER.size.toLong()) && it.rangeEquals(0, SQLITE_HEADER)
        }
    if (!isDatabase) return false
    target.parent?.let { FileSystem.SYSTEM.createDirectories(it) }
    FileSystem.SYSTEM.copy(source, target)
    return true
}

/** Opens a picker for an MBTiles archive and stores what it returns as a custom tile source. */
@Composable
internal fun rememberIosMbTilesImport(viewModel: BasemapViewModel = metroViewModel()): () -> Unit {
    val scope = rememberCoroutineScope()
    val open =
        rememberOpenFileLauncher { uri ->
            val path = uri?.let { NSURL.URLWithString(it.toString())?.path } ?: return@rememberOpenFileLauncher
            scope.launch {
                val fileName = "mbtiles_${Uuid.random()}.mbtiles"
                val copied =
                    withContext(ioDispatcher) {
                        safeCatching { copyArchive(path.toPath(), mbTilesFolder() / fileName) }
                            .onFailure { Logger.w(it) { "Could not copy the picked MBTiles file" } }
                            .getOrDefault(false)
                    }
                if (copied) {
                    viewModel.addCustomTileProvider(
                        CustomTileProviderConfig(
                            name = path.substringAfterLast('/').substringBeforeLast('.'),
                            urlTemplate = "",
                            localUri = PREFIX + fileName,
                        ),
                    )
                } else {
                    Logger.w { "The picked file is not an MBTiles archive" }
                }
            }
        }
    return { open("*/*") }
}
