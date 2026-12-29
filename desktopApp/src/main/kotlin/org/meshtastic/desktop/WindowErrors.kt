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
@file:OptIn(ExperimentalComposeUiApi::class)

package org.meshtastic.desktop

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.WindowExceptionHandler
import androidx.compose.ui.window.WindowExceptionHandlerFactory
import co.touchlab.kermit.Logger
import java.awt.Window
import javax.swing.SwingUtilities

private const val TAG = "Window"
private const val ERROR_WINDOW_MS = 60_000L
private const val MAX_HANDLED_PER_WINDOW = 3

/**
 * MT_SW: what happens when drawing or an event of a window throws. Compose's own handler shows an English "Error" box
 * ("Unknown error" when the exception has no message), closes the window and rethrows, which can leave the window never
 * drawn again, with pictures of other programs staying in it. Here the whole stack goes to the log, the program goes on
 * and [recreate], when given, builds the window anew. After [MAX_HANDLED_PER_WINDOW] errors within a minute only a
 * count is kept, so an error repeated with every frame neither floods the log nor rebuilds the window for ever.
 */
internal class WindowErrors(private val recreate: (() -> Unit)? = null) : WindowExceptionHandlerFactory {
    private var since = 0L
    private var count = 0

    override fun exceptionHandler(window: Window) = WindowExceptionHandler { error ->
        // Out of memory and the like are not ours to swallow.
        if (error is VirtualMachineError) throw error
        val now = System.currentTimeMillis()
        if (now - since > ERROR_WINDOW_MS) {
            if (count > MAX_HANDLED_PER_WINDOW) Logger.w(tag = TAG) { "Okno: błędów w ostatniej serii: $count" }
            since = now
            count = 0
        }
        count++
        if (count <= MAX_HANDLED_PER_WINDOW) {
            val action = if (recreate != null) "buduję okno od nowa" else "rysuję dalej"
            Logger.e(error, tag = TAG) { "Okno: błąd ($count), $action" }
            SwingUtilities.invokeLater {
                recreate?.invoke()
                window.repaint()
            }
        }
    }
}
