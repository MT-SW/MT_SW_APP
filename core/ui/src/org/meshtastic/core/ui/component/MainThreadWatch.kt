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

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.util.safeCatching
import kotlin.coroutines.EmptyCoroutineContext

/** How often the main thread is asked, and how often the answer is looked for. */
private const val ASK_EVERY_MS = 500L
private const val LOOK_EVERY_MS = 250L

/** So many looks without an answer make a hang worth a line in the log. */
private const val LOOKS_FOR_HANG = 4

/**
 * MT_SW: writes to the log when the main thread stops answering, and for how long it did. Together with the line of a
 * screen change it tells a hang of the whole app from a screen that only got no frames. The time is counted in looks,
 * not by the clock: an app the system froze as a whole does not come back as one long hang.
 */
internal suspend fun watchThread(watched: CoroutineDispatcher, report: (String) -> Unit): Unit = coroutineScope {
    while (true) {
        val answer = launch(watched) {}
        var looks = 0
        while (!answer.isCompleted) {
            delay(LOOK_EVERY_MS)
            looks++
            if (looks == LOOKS_FOR_HANG) {
                report("Czujnik zawieszeń: wątek główny nie odpowiada od ${looks * LOOK_EVERY_MS} ms")
            }
        }
        if (looks >= LOOKS_FOR_HANG) {
            report("Czujnik zawieszeń: wątek główny znów odpowiada, stał około ${looks * LOOK_EVERY_MS} ms")
        }
        delay(ASK_EVERY_MS)
    }
}

/**
 * Keeps [watchThread] running while the app is composed. In a browser there is only one thread, so it stays silent
 * there.
 */
@Composable
internal fun MainThreadWatch() {
    LaunchedEffect(Unit) {
        val log = Logger.withTag("Hang")
        // Asked first, without starting anything: a refusal thrown from a started coroutine would also be reported as
        // unhandled, and in the tests it fails whichever test runs next.
        if (safeCatching { Dispatchers.Main.isDispatchNeeded(EmptyCoroutineContext) }.isFailure) {
            log.d { "Czujnik zawieszeń: brak wątku głównego, wyłączony" }
            return@LaunchedEffect
        }
        // A test, or a place without a main thread, has nothing to watch: say so and stop instead of failing.
        // The coroutine library wraps that refusal in an exception of its own, so any failure is caught here.
        @Suppress("TooGenericExceptionCaught")
        try {
            withContext(Dispatchers.Default) { watchThread(Dispatchers.Main) { log.w { it } } }
        } catch (e: Exception) {
            currentCoroutineContext().ensureActive()
            log.d(e) { "Czujnik zawieszeń: brak wątku głównego, wyłączony" }
        }
    }
}
