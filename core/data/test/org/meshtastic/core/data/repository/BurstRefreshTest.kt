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
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class BurstRefreshTest {
    @Test
    fun `a burst is passed on as its first and newest value`() = runTest {
        var merged = 0
        val burst = flow {
            for (value in 1..30) {
                emit(value)
                delay(10)
            }
        }

        val seen = burst.atMostEvery(400) { merged += it }.toList()

        assertEquals(listOf(1, 30), seen)
        assertEquals(28, merged)
    }

    @Test
    fun `values far apart all pass`() = runTest {
        val slow = flow {
            for (value in 1..3) {
                emit(value)
                delay(1_000)
            }
        }

        assertEquals(listOf(1, 2, 3), slow.atMostEvery(400).toList())
    }
}
