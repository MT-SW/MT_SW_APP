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
package org.meshtastic.core.data.repository

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.flow.withIndex

/**
 * MT_SW: the first value passes at once; after it at most one every [everyMillis], always the newest. [onMerged] is
 * told how many were passed over. For a list that is read again after every write: a radio that hands over a backlog of
 * messages would otherwise make it reload for each of them, and the screen stutters.
 */
internal fun <T> Flow<T>.atMostEvery(everyMillis: Long, onMerged: (Int) -> Unit = {}): Flow<T> {
    var last = -1
    return withIndex().conflate().transform { (index, value) ->
        // A new collection starts counting from the beginning again.
        val merged = if (index > last) index - last - 1 else 0
        last = index
        if (merged > 0) onMerged(merged)
        emit(value)
        delay(everyMillis)
    }
}
