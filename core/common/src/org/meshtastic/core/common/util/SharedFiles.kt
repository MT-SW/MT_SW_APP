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

import kotlinx.coroutines.delay
import okio.FileSystem
import okio.Path
import kotlin.random.Random

/*
 * MT_SW: what several windows of the app use at once (the AI models, the downloaded terrain and buildings).
 */

private const val LOCK_RETRY_MS = 500L

/**
 * Takes the lock of [path] against the other copies of the program: null when another one holds it, else the call that
 * frees it. The system frees it also when a program ends or crashes. Where only one copy can run it always succeeds.
 */
expect fun tryProcessLock(path: String): (() -> Unit)?

/** Runs [block] while no other copy of the program holds [path]; waits for its turn. */
suspend fun <T> withProcessLock(path: String, block: suspend () -> T): T {
    var release = tryProcessLock(path)
    while (release == null) {
        delay(LOCK_RETRY_MS)
        release = tryProcessLock(path)
    }
    return try {
        block()
    } finally {
        release()
    }
}

/** Writes [bytes] beside [path] and moves them into place, so a reader never sees half a file. */
fun FileSystem.writeAtomically(path: Path, bytes: ByteArray) {
    val part = path.parent!! / "${path.name}.${Random.nextInt(Int.MAX_VALUE)}.tmp"
    try {
        write(part) { write(bytes) }
        atomicMove(part, path)
    } finally {
        delete(part)
    }
}
