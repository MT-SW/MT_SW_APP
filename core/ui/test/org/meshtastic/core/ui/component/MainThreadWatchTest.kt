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
package org.meshtastic.core.ui.component

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Runnable
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private class StuckThread : CoroutineDispatcher() {
    private val queued = mutableListOf<Runnable>()

    override fun dispatch(context: CoroutineContext, block: Runnable) {
        queued += block
    }

    fun answer() {
        while (queued.isNotEmpty()) queued.removeAt(0).run()
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class MainThreadWatchTest {
    @Test
    fun `a thread that stops answering is reported once and again when it is back`() = runTest {
        // What is queued there runs only when the test says so.
        val stuck = StuckThread()
        val lines = mutableListOf<String>()
        val watch = launch { watchThread(stuck) { lines += it } }

        advanceTimeBy(5_000)
        assertEquals(1, lines.size)

        stuck.answer()
        advanceTimeBy(300)
        runCurrent()
        assertEquals(2, lines.size)
        assertTrue("znów odpowiada" in lines.last())
        watch.cancel()
        stuck.answer()
    }
}
