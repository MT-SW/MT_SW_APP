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

package org.meshtastic.feature.map.planner.data

import co.touchlab.kermit.Logger
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.khronos.webgl.Uint8Array
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.common.util.copyBytes
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.toUint8Array
import kotlin.js.Promise

internal actual fun terrainFiles(): TerrainFiles = BrowserTerrainFiles()

/**
 * The browser's local storage is far too small for terrain and a browser has no synchronous files: the tiles are kept
 * in IndexedDB, read into memory once, and every change is written through.
 */
private class BrowserTerrainFiles : TerrainFiles {
    private class Entry(val bytes: ByteArray, val savedAt: Long)

    private val entries = HashMap<String, Entry>()
    private val database: Promise<JsAny> by lazy { openDatabase() }
    private val loading = Mutex()
    private var loaded = false

    /** Writes not yet confirmed by the browser, by file name. */
    private val pending = ArrayList<Pair<String, Promise<JsBoolean>>>()

    override suspend fun load(): Unit = loading.withLock {
        if (loaded) return@withLock
        val rows = readRows(database).awaitOrThrowException()
        for (i in 0 until rowCount(rows)) {
            val entry = Entry(rowBytes(rows, i).copyBytes(), rowSavedAt(rows, i).toLong())
            entries[rowName(rows, i)] = entry
        }
        loaded = true
    }

    override fun savedAt(name: String): Long? = entries[name]?.savedAt

    override fun read(name: String): ByteArray? = entries[name]?.bytes

    override fun write(name: String, bytes: ByteArray): Boolean {
        val savedAt = nowMillis
        entries[name] = Entry(bytes, savedAt)
        pending.add(name to putRow(database, name, savedAt.toDouble(), bytes.toUint8Array()))
        return true
    }

    override suspend fun flush(): Boolean {
        val waiting = pending.toList()
        pending.clear()
        var refused = 0
        for ((name, write) in waiting) {
            if (!write.awaitOrThrowException().toBoolean()) {
                // Not kept, so not "saved": the next save fetches and writes it again.
                entries.remove(name)
                refused++
            }
        }
        if (refused > 0) Logger.w { "Terrain: the browser refused $refused of ${waiting.size} tiles" }
        return refused == 0
    }

    override fun sizeBytes(): Long = entries.values.sumOf { it.bytes.size.toLong() }

    override fun clear() {
        entries.clear()
        pending.clear()
        clearRows(database)
    }
}

private fun openDatabase(): Promise<JsAny> = js(
    """new Promise((resolve, reject) => {
        const request = indexedDB.open('mtsw-terrain', 1);
        request.onupgradeneeded = () => request.result.createObjectStore('tiles');
        request.onsuccess = () => resolve(request.result);
        request.onerror = () => reject(request.error);
    })""",
)

/** All saved tiles as `[name, savedAt, bytes]`; none when the browser gives no database (some private windows). */
private fun readRows(database: Promise<JsAny>): Promise<JsAny> = js(
    """database.then((db) => new Promise((resolve, reject) => {
        const tx = db.transaction('tiles', 'readonly');
        const store = tx.objectStore('tiles');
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

/** Resolves to false when the tile could not be kept (no space, no database). */
private fun putRow(database: Promise<JsAny>, name: String, savedAt: Double, bytes: Uint8Array): Promise<JsBoolean> = js(
    """database.then((db) => new Promise((resolve) => {
        const tx = db.transaction('tiles', 'readwrite');
        tx.objectStore('tiles').put({ t: savedAt, b: bytes }, name);
        tx.oncomplete = () => resolve(true);
        tx.onabort = () => resolve(false);
    })).catch(() => false)""",
)

private fun clearRows(database: Promise<JsAny>): Unit = js(
    """{ database.then((db) => db.transaction('tiles', 'readwrite').objectStore('tiles').clear()).catch(() => {}); }""",
)
