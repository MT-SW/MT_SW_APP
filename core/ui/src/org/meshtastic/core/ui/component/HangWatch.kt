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
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import co.touchlab.kermit.Logger
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.time.TimeSource

/** Where the screen's thread is right now, or null where the platform cannot say (iPhone, browser). */
internal expect fun mainThreadStack(): String?

private const val ASK_EVERY_MS = 500L

/** A screen that does not answer this long is something a person notices. */
private const val HANG_MS = 1_000L

/**
 * MT_SW: writes to the log when the screen stops answering: how long, what the screen's thread was doing (where it can
 * be read) and whether the memory was being cleaned meanwhile. Watches only while the app is in front, so a sleeping
 * app is not taken for a hanging one. Only code names and numbers are written.
 */
@Composable
internal fun HangWatch() {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    LaunchedEffect(lifecycle) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) { withContext(Dispatchers.Default) { watchScreen() } }
    }
}

private suspend fun watchScreen() = coroutineScope {
    val log = Logger.withTag("Zawieszenie")
    while (isActive) {
        delay(ASK_EVERY_MS)
        val before = memorySnapshot()
        val answered = CompletableDeferred<Unit>()
        val asked = TimeSource.Monotonic.markNow()
        launch(Dispatchers.Main) { answered.complete(Unit) }
        if (withTimeoutOrNull(HANG_MS) { answered.await() } == null) {
            val stack = mainThreadStack() ?: "tego system nie podaje"
            log.w { "Ekran nie odpowiada od ${asked.elapsedNow().inWholeMilliseconds} ms; wątek ekranu: $stack" }
            answered.await()
        }
        val waited = asked.elapsedNow().inWholeMilliseconds
        if (waited >= HANG_MS) {
            val after = memorySnapshot()
            val was = before?.cleanings
            val cleanings = if (was != null && after?.cleanings != null) after.cleanings - was else null
            log.w {
                "Ekran stał $waited ms, pamięć ${before?.usedMb} -> ${after?.usedMb} MB, " +
                    "czyszczeń pamięci $cleanings, pozycji na liście ${ScreenFacts.items}"
            }
        }
    }
}
