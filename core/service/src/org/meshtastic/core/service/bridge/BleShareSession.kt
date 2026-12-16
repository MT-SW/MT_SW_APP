/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.core.service.bridge

import kotlin.time.TimeSource

/** The waiting frames of one Bluetooth central. Not thread safe: the owner guards it. */
class BleShareSession(val clientId: Int) {
    var allowed = false

    /** The request for the configuration made before the central was allowed; answered once it is. */
    var held: ByteArray? = null
    private val queue = ArrayDeque<ByteArray>()
    var number = 0
        private set

    /** Queues a frame. False when the central does not keep up (its queue is full). */
    fun offer(payload: ByteArray): Boolean {
        if (queue.size >= CAPACITY) return false
        queue.addLast(payload)
        number++
        return true
    }

    /** How many frames the central has taken. */
    var taken = 0
        private set

    private var emptyReads = 0
    private var mark = TimeSource.Monotonic.markNow()

    fun poll(): ByteArray = queue.removeFirstOrNull()?.also { taken++ } ?: ByteArray(0).also { emptyReads++ }

    /** For the log: how fast the central reads. Not null every tenth frame and when the queue has just run out. */
    fun progress(frame: ByteArray): String? {
        if (frame.isEmpty() || (taken % PROGRESS_STEP != 0 && queue.isNotEmpty())) return null
        val millis = mark.elapsedNow().inWholeMilliseconds
        mark = TimeSource.Monotonic.markNow()
        return "taken=$taken waiting=${queue.size} emptyReads=$emptyReads sinceLast=${millis}ms size=${frame.size}"
    }

    fun clear() = queue.clear()

    private companion object {
        const val PROGRESS_STEP = 10

        // A whole configuration with a large node list has to fit.
        const val CAPACITY = 6_000
    }
}
