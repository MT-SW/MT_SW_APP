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

import org.meshtastic.core.common.AppDataRoot
import java.io.File

/**
 * Resolves the desktop data directory for persistent storage (DataStore files, Room database, map layers, terrain).
 * Defaults to `~/MT_SW/`; a person can choose another folder in the settings (see [AppDataRoot]), and the
 * `MT_SW_DATA_DIR` environment variable always wins.
 */
fun desktopDataDir(): String = resolvedDataDir

/**
 * The default `~/MT_SW/` is restricted to the current user the first time it is resolved, including when it already
 * exists. An explicit `MT_SW_DATA_DIR` is left as the user set it; the app restricts its own subdirectories and files
 * inside it.
 */
private val resolvedDataDir: String by lazy {
    // MT_SW: the person may have chosen another folder (see AppDataRoot); the default one is restricted as upstream.
    val dir = AppDataRoot.dir
    if (dir == AppDataRoot.defaultDir) {
        prepareDataDir(AppDataRoot.envDir, System.getProperty("user.home"))
    } else {
        dir.path
    }
}

fun prepareDataDir(override: String?, home: String): String {
    // Okio-backed DataStores reject a relative path.
    if (!override.isNullOrBlank()) return File(override).absolutePath
    return "$home/${AppDataRoot.SUBFOLDER}".also { createOwnerOnlyDirectories(File(it)) }
}
