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
package org.meshtastic.web.platform

import co.touchlab.kermit.LogWriter
import co.touchlab.kermit.Severity
import kotlinx.browser.window
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.meshtastic.core.common.log.InMemoryLogBuffer
import org.meshtastic.core.common.log.LogSanitizer
import kotlin.time.Duration.Companion.seconds

/** The same key `index.html` reads for its `?log` download. */
private const val KEY = "mtsw-log"

// localStorage holds about 5 MB for the whole site, settings included.
private const val MAX_CHARS = 200_000
private const val MAX_STACK_LINES = 15
private const val FLUSH_MS = 2_000.0
private val FLUSH_EVERY = 2.seconds

/**
 * Keeps the last lines of the log in this browser, so they survive a reload or a frozen tab: the Debug screen shows them
 * with the current ones, and the page's address with `?log` saves them to a file even when the app does not start.
 * Lines pass [LogSanitizer] and never leave the device from here.
 */
object WebStoredLog : LogWriter() {
    private val lines = ArrayDeque<String>()
    private var size = 0
    private var dirty = false
    private var flushedAt = 0.0

    /** Takes over the lines of earlier visits; call once, before the first line is logged. */
    fun start() {
        readStored(KEY).takeIf { it.isNotEmpty() }?.split('\n')?.forEach {
            keep(it)
            InMemoryLogBuffer.append(it)
        }
        keep("--- ${window.navigator.userAgent} ---")
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            while (true) {
                delay(FLUSH_EVERY)
                flush()
            }
        }
    }

    /** The kept lines, for a report. */
    fun text(): String = lines.joinToString("\n")

    override fun isLoggable(tag: String, severity: Severity): Boolean = severity >= Severity.Info

    override fun log(severity: Severity, message: String, tag: String, throwable: Throwable?) {
        val line = InMemoryLogBuffer.format(severity, message, tag, null)
        val stack = throwable?.stackTraceToString()?.lineSequence()?.take(MAX_STACK_LINES)?.joinToString("\n")
        // The time stamp is kept out of the sanitizer, which would read parts of it as numbers.
        val start = line.indexOf(' ', line.indexOf(' ') + 1) + 1
        keep(line.take(start) + LogSanitizer.sanitize(line.drop(start) + stack?.let { "\n$it" }.orEmpty()))
        // A busy page never reaches the timer, so the writing also happens from here.
        if (severity >= Severity.Error || window.performance.now() - flushedAt > FLUSH_MS) flush()
    }

    private fun keep(line: String) {
        lines.addLast(line)
        size += line.length + 1
        while (size > MAX_CHARS && lines.size > 1) size -= lines.removeFirst().length + 1
        dirty = true
    }

    private fun flush() {
        if (!dirty) return
        dirty = false
        flushedAt = window.performance.now()
        writeStored(KEY, lines.joinToString("\n"))
    }
}

@Suppress("UnusedParameter") // read by name inside the js() body
private fun readStored(key: String): String =
    js("{ try { return localStorage.getItem(key) || ''; } catch (e) { return ''; } }")

/** A full or blocked storage only costs the kept log. */
@Suppress("UnusedParameter") // read by name inside the js() body
private fun writeStored(key: String, value: String): Unit =
    js("{ try { localStorage.setItem(key, value); } catch (e) {} }")
