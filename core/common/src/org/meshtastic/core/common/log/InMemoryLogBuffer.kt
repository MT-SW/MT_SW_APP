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
package org.meshtastic.core.common.log

import co.touchlab.kermit.LogWriter
import co.touchlab.kermit.Severity
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.datetime.toLocalDateTime
import org.meshtastic.core.common.util.nowInstant
import org.meshtastic.core.common.util.systemTimeZone

/**
 * A bounded in-memory ring buffer of recent Kermit log lines. Desktop and web have no system logcat, so their hosts
 * install this writer at startup (`Logger.setLogWriters(platformLogWriter(), InMemoryLogBuffer)`) to let the Debug
 * screen view and export the app's own logs. Lines are formatted to loosely match Android's `logcat -v time` shape
 * (`MM-dd HH:mm:ss.SSS L/tag: message`, MT_SW adds the time) so the same viewer/filters work on both platforms.
 */
object InMemoryLogBuffer : LogWriter() {
    private const val MAX_LINES = 5000
    private val lines = ArrayDeque<String>()
    private val lock = SynchronizedObject()

    override fun log(severity: Severity, message: String, tag: String, throwable: Throwable?) {
        append(format(severity, message, tag, throwable))
    }

    /** One log line as the buffer keeps it. */
    fun format(severity: Severity, message: String, tag: String, throwable: Throwable?): String = buildString {
        append(timeStamp()).append(' ')
        append(severity.name.first()) // V/D/I/W/E/A — matches the viewer's level filter
        append('/')
        append(tag)
        append(": ")
        append(message)
        if (throwable != null) {
            append('\n')
            append(throwable.stackTraceToString())
        }
    }

    /** Adds a line made by [format], or one kept from an earlier session. */
    fun append(line: String) {
        synchronized(lock) {
            lines.addLast(line)
            while (lines.size > MAX_LINES) lines.removeFirst()
        }
    }

    fun snapshot(): String = synchronized(lock) { lines.joinToString("\n") }

    /** `MM-dd HH:mm:ss.SSS` in the local time zone, the way `logcat -v time` writes it. */
    private fun timeStamp(): String {
        val t = nowInstant.toLocalDateTime(systemTimeZone)
        fun two(n: Int) = n.toString().padStart(2, '0')
        val ms = (t.nanosecond / NANOS_PER_MILLI).toString().padStart(MILLI_DIGITS, '0')
        return "${t.date.toString().substring(YEAR_PREFIX_LENGTH)} ${two(t.hour)}:${two(t.minute)}:${two(t.second)}.$ms"
    }
}

private const val NANOS_PER_MILLI = 1_000_000

private const val MILLI_DIGITS = 3

/** The `yyyy-` before the month, which the log line leaves out. */
private const val YEAR_PREFIX_LENGTH = 5
