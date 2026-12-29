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
package org.meshtastic.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.awt.ComposeWindow
import co.touchlab.kermit.Logger
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import java.beans.PropertyChangeListener
import java.util.concurrent.TimeUnit
import javax.swing.Timer
import kotlin.concurrent.thread

private const val TAG = "Window"

/** The restore animation of Windows is over by then. */
private const val SECOND_REPAINT_MS = 350

private const val GPU_QUERY_TIMEOUT_S = 20L

private val isWindows = System.getProperty("os.name").startsWith("Windows")

private var systemLogged = false

/**
 * MT_SW: a tester on Windows saw pictures of other programs stay inside our window after they were minimised, until the
 * app was restarted. The cause is not confirmed (suspected: the OpenGL surface is not presented again), so on Windows
 * the whole window is painted anew each time it comes back or is activated: one frame, nothing while it is in use. The
 * events and the way of drawing go to the log.
 */
@Composable
internal fun RedrawOnReturn(window: ComposeWindow) {
    DisposableEffect(window) {
        logSystemOnce()
        val later = Timer(SECOND_REPAINT_MS) { repaintAll(window) }.apply { isRepeats = false }
        fun back(event: String) {
            Logger.i(tag = TAG) { "Okno: $event, rysowanie ${window.renderApi}" }
            if (isWindows) {
                repaintAll(window)
                later.restart()
            }
        }
        val listener =
            object : WindowAdapter() {
                override fun windowIconified(e: WindowEvent) = Logger.i(tag = TAG) { "Okno: zminimalizowane" }

                override fun windowDeiconified(e: WindowEvent) = back("przywrócone")

                override fun windowActivated(e: WindowEvent) = back("aktywne")

                override fun windowDeactivated(e: WindowEvent) = Logger.i(tag = TAG) { "Okno: nieaktywne" }
            }
        window.addWindowListener(listener)
        // Another resolution, a screen plugged in or out, the window moved to another one.
        val screenChange = PropertyChangeListener { _ ->
            val mode = window.graphicsConfiguration?.device?.displayMode
            val screen = "${mode?.width}x${mode?.height} ${mode?.refreshRate} Hz"
            back("zmiana ekranu ($screen), okno ${window.width}x${window.height}")
        }
        window.addPropertyChangeListener("graphicsConfiguration", screenChange)
        onDispose {
            later.stop()
            window.removeWindowListener(listener)
            window.removePropertyChangeListener("graphicsConfiguration", screenChange)
        }
    }
}

private fun repaintAll(window: ComposeWindow) {
    window.invalidate()
    window.validate()
    window.repaint()
    window.contentPane.repaint()
}

/** The system, Java, the chosen way of drawing and, on Windows, the graphics cards with their drivers. */
private fun logSystemOnce() {
    if (systemLogged) return
    systemLogged = true
    Logger.i(tag = TAG) {
        "System: ${System.getProperty("os.name")} ${System.getProperty("os.version")} " +
            "${System.getProperty("os.arch")}, Java ${System.getProperty("java.version")}, " +
            "skiko.renderApi=${System.getProperty("skiko.renderApi")}, " +
            "SKIKO_RENDER_API=${System.getenv("SKIKO_RENDER_API")}"
    }
    if (!isWindows) return
    thread(name = "gpu-log", isDaemon = true) {
        runCatching {
            val process =
                ProcessBuilder(
                    "powershell",
                    "-NoProfile",
                    "-Command",
                    "Get-CimInstance Win32_VideoController | " +
                        "ForEach-Object { \$_.Name + ' (sterownik ' + \$_.DriverVersion + ')' }",
                )
                    .redirectErrorStream(true)
                    .start()
            if (!process.waitFor(GPU_QUERY_TIMEOUT_S, TimeUnit.SECONDS)) {
                process.destroyForcibly()
                error("brak odpowiedzi")
            }
            process.inputStream.bufferedReader().readLines().filter { it.isNotBlank() }.joinToString("; ")
        }
            .onSuccess { cards -> Logger.i(tag = TAG) { "Karty graficzne: $cards" } }
            .onFailure { Logger.w(tag = TAG) { "Karty graficzne: nie udało się odczytać (${it.message})" } }
    }
}
