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
@file:Suppress(
    // Every js("...") snippet references its Kotlin parameters inside the JS source, which detekt cannot see.
    "UnusedParameter",
)

package org.meshtastic.feature.map.layers

import org.khronos.webgl.Uint8Array
import org.meshtastic.core.common.profile.AppProfiles
import kotlin.js.Promise

// The IndexedDB side of the saved map data (see restoreSavedMapData).

internal fun openDatabase(): Promise<JsAny> =
    openNamed(if (AppProfiles.isMain) SHARED_NAME else "$SHARED_NAME-p${AppProfiles.current}")

/** The database all tabs use for what is downloaded; the main profile's own. */
internal fun openSharedDatabase(): Promise<JsAny> = openNamed(SHARED_NAME)

private const val SHARED_NAME = "mtsw-mapdata"

private fun openNamed(name: String): Promise<JsAny> = js(
    """new Promise((resolve, reject) => {
        const request = indexedDB.open(name, 1);
        request.onupgradeneeded = () => request.result.createObjectStore('files');
        request.onsuccess = () => resolve(request.result);
        request.onerror = () => reject(request.error);
    })""",
)

/** All saved files as `[path, savedAt, bytes]`; none when the browser gives no database (some private windows). */
internal fun readRows(database: Promise<JsAny>): Promise<JsAny> = js(
    """database.then((db) => new Promise((resolve, reject) => {
        const tx = db.transaction('files', 'readonly');
        const store = tx.objectStore('files');
        const names = store.getAllKeys();
        const values = store.getAll();
        tx.oncomplete = () => resolve(names.result.map((n, i) => [n, values.result[i].t, values.result[i].b]));
        tx.onerror = () => reject(tx.error);
    })).catch(() => [])""",
)

internal fun rowCount(rows: JsAny): Int = js("rows.length")

internal fun rowName(rows: JsAny, index: Int): String = js("rows[index][0]")

internal fun rowSavedAt(rows: JsAny, index: Int): Double = js("rows[index][1]")

internal fun rowBytes(rows: JsAny, index: Int): Uint8Array = js("rows[index][2]")

/** Resolves to false when the file could not be kept (no space, no database). */
internal fun putRow(database: Promise<JsAny>, name: String, savedAt: Double, bytes: Uint8Array): Promise<JsBoolean> =
    js(
        """database.then((db) => new Promise((resolve) => {
        const tx = db.transaction('files', 'readwrite');
        tx.objectStore('files').put({ t: savedAt, b: bytes }, name);
        tx.oncomplete = () => resolve(true);
        tx.onabort = () => resolve(false);
    })).catch(() => false)""",
    )

internal fun deleteRow(database: Promise<JsAny>, name: String): Unit = js(
    """{
        database
            .then((db) => db.transaction('files', 'readwrite').objectStore('files').delete(name))
            .catch(() => {});
    }""",
)
