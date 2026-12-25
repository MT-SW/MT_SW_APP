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

import co.touchlab.kermit.Logger
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import okio.Path
import okio.Path.Companion.toPath
import org.khronos.webgl.Uint8Array
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.common.util.copyBytes
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.common.util.toUint8Array
import kotlin.js.Promise
import kotlin.time.Clock
import kotlin.time.Instant

/**
 * The folders next to the map layers that hold data the user keeps: buildings, hikes, propagation areas, the planner's
 * remembered results, the history of the device comparison and the imported map layers (also the large ones, which do
 * not fit in the small storage of [mapLayerFileSystem]).
 */
private val KEPT_FOLDERS = listOf("buildings", "trips", "propagation", "planner", "device_history", LAYERS_DIR)

private const val SYNC_EVERY_MS = 1_000

/** The clock of the in-memory files: it can be set back, so a restored file keeps the time it was saved. */
internal object WebFileClock : Clock {
    var pinned: Long? = null

    override fun now(): Instant = Instant.fromEpochMilliseconds(pinned ?: nowMillis)
}

private data class Stamp(val savedAt: Long, val size: Long)

private val database: Promise<JsAny> by lazy { openDatabase() }
private val restoring = Mutex()
private var restored = false

/** What the database holds, by file path. */
private val kept = HashMap<String, Stamp>()

/**
 * Brings the saved files of [KEPT_FOLDERS] back from IndexedDB into the in-memory files, then writes every later change
 * through. To be awaited before anything reads them: the stores read their files synchronously.
 */
suspend fun restoreSavedMapData(): Unit = restoring.withLock {
    if (restored) return@withLock
    // On failure the app still starts; what was not read stays in the database, as only known files are ever deleted.
    safeCatching { restoreFiles() }.onFailure { Logger.w { "Map data: not restored: ${it.message}" } }
    syncEvery(SYNC_EVERY_MS, ::sync)
    restored = true
}

private suspend fun restoreFiles() {
    val files = mapLayerFileSystem()
    val rows = readRows(database).awaitOrThrowException()
    for (i in 0 until rowCount(rows)) {
        val name = rowName(rows, i)
        val path = name.toPath()
        val bytes = rowBytes(rows, i).copyBytes()
        val savedAt = rowSavedAt(rows, i).toLong()
        WebFileClock.pinned = savedAt
        try {
            path.parent?.let { files.createDirectories(it) }
            files.write(path) { write(bytes) }
            kept[name] = Stamp(savedAt, bytes.size.toLong())
        } finally {
            WebFileClock.pinned = null
        }
    }
    Logger.i { "Map data: ${kept.size} files restored" }
}

/** Writes what changed since the last time and removes what is gone. */
private fun sync() {
    val files = mapLayerFileSystem()
    val root = mapLayersDirectory().parent ?: mapLayersDirectory()
    runCatching {
        val present = HashSet<String>()
        fun visit(path: Path) {
            val metadata = files.metadataOrNull(path) ?: return
            if (metadata.isDirectory) {
                files.list(path).forEach(::visit)
                return
            }
            val name = path.toString()
            present.add(name)
            val stamp = Stamp(metadata.lastModifiedAtMillis ?: 0L, metadata.size ?: 0L)
            if (kept[name] == stamp) return
            val bytes = files.read(path) { readByteArray() }
            kept[name] = stamp
            val _ = putRow(database, name, stamp.savedAt.toDouble(), bytes.toUint8Array()).then { done ->
                if (!done.toBoolean()) Logger.w { "Map data: the browser refused a file of ${stamp.size} bytes" }
                done
            }
        }
        KEPT_FOLDERS.forEach { visit(root / it) }
        val gone = kept.keys.filterNot { it in present }
        gone.forEach {
            kept.remove(it)
            deleteRow(database, it)
        }
    }
        .onFailure { Logger.w { "Map data: not kept: ${it.message}" } }
}

/** Every second, and once more when the page is left. */
private fun syncEvery(millis: Int, tick: () -> Unit): Unit = js(
    """{
        setInterval(() => tick(), millis);
        addEventListener('pagehide', () => tick());
    }""",
)

private fun openDatabase(): Promise<JsAny> = js(
    """new Promise((resolve, reject) => {
        const request = indexedDB.open('mtsw-mapdata', 1);
        request.onupgradeneeded = () => request.result.createObjectStore('files');
        request.onsuccess = () => resolve(request.result);
        request.onerror = () => reject(request.error);
    })""",
)

/** All saved files as `[path, savedAt, bytes]`; none when the browser gives no database (some private windows). */
private fun readRows(database: Promise<JsAny>): Promise<JsAny> = js(
    """database.then((db) => new Promise((resolve, reject) => {
        const tx = db.transaction('files', 'readonly');
        const store = tx.objectStore('files');
        const names = store.getAllKeys();
        const values = store.getAll();
        tx.oncomplete = () => resolve(names.result.map((n, i) => [n, values.result[i].t, values.result[i].b]));
        tx.onerror = () => reject(tx.error);
    })).catch(() => [])""",
)

private fun rowCount(rows: JsAny): Int = js("rows.length")

private fun rowName(rows: JsAny, index: Int): String = js("rows[index][0]")

private fun rowSavedAt(rows: JsAny, index: Int): Double = js("rows[index][1]")

private fun rowBytes(rows: JsAny, index: Int): Uint8Array = js("rows[index][2]")

/** Resolves to false when the file could not be kept (no space, no database). */
private fun putRow(database: Promise<JsAny>, name: String, savedAt: Double, bytes: Uint8Array): Promise<JsBoolean> = js(
    """database.then((db) => new Promise((resolve) => {
        const tx = db.transaction('files', 'readwrite');
        tx.objectStore('files').put({ t: savedAt, b: bytes }, name);
        tx.oncomplete = () => resolve(true);
        tx.onabort = () => resolve(false);
    })).catch(() => false)""",
)

private fun deleteRow(database: Promise<JsAny>, name: String): Unit = js(
    """{ database.then((db) => db.transaction('files', 'readwrite').objectStore('files').delete(name)).catch(() => {}); }""",
)
