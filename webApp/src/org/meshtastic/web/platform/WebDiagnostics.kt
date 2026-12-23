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
import kotlinx.browser.localStorage
import kotlinx.browser.window
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.meshtastic.core.common.log.LogSanitizer
import kotlin.random.Random
import kotlin.time.Duration.Companion.seconds

private const val CONSENT_KEY = "mtsw-diagnostics"
private const val YES = "yes"
private const val NO = "no"
private const val MAX_QUEUED = 300
private const val MAX_STACK_LINES = 15

// The server refuses a larger report as a whole (MAX_REPORT of server.py, 64 KB in bytes).
private const val MAX_BODY_CHARS = 40_000
private val SEND_EVERY = 30.seconds

/**
 * Sends warnings and errors to `diag` next to the page, so the owner of the server can see what fails on which browser
 * and radio. Only after the user agreed, and only lines that passed [LogSanitizer]. The session number is random and
 * lives as long as the tab.
 */
object WebDiagnostics : LogWriter() {
    private val queue = ArrayDeque<String>()
    private val session = Random.nextInt(Int.MAX_VALUE).toString(radix = 36)
    private var environment = ""

    private val consent = MutableStateFlow(localStorage.getItem(CONSENT_KEY)?.let { it == YES })

    /** Null until the user answered. */
    val answer: StateFlow<Boolean?> = consent

    fun choose(allowed: Boolean) {
        localStorage.setItem(CONSENT_KEY, if (allowed) YES else NO)
        consent.value = allowed
        if (!allowed) queue.clear()
    }

    /** What the lines are about: app version, and the radio's model and firmware once known. */
    fun describe(appVersion: String, hardware: String?, firmware: String?) {
        val browser = window.navigator.userAgent
        environment = "app=$appVersion browser=\"$browser\" hw=${hardware ?: "-"} fw=${firmware ?: "-"}"
        add("env $environment")
    }

    override fun isLoggable(tag: String, severity: Severity): Boolean = severity >= Severity.Warn

    override fun log(severity: Severity, message: String, tag: String, throwable: Throwable?) {
        if (consent.value == false) return
        val line = buildString {
            append(severity.name.first()).append('/').append(tag).append(": ").append(message)
            if (throwable != null) {
                throwable.stackTraceToString().lineSequence().take(MAX_STACK_LINES).forEach { append('\n').append(it) }
            }
        }
        add(LogSanitizer.sanitize(line))
    }

    private fun add(line: String) {
        queue.addLast(line)
        while (queue.size > MAX_QUEUED) queue.removeFirst()
    }

    /** As many of the oldest lines as fit in one report; the rest goes with the next one. */
    private fun nextBody(): String = buildString {
        append("session=$session $environment")
        do {
            append('\n').append(queue.removeFirst().take(MAX_BODY_CHARS / 2))
        } while (queue.isNotEmpty() && length + queue.first().length < MAX_BODY_CHARS)
    }

    fun start() {
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            while (true) {
                delay(SEND_EVERY)
                if (consent.value != true || queue.isEmpty()) continue
                post(nextBody())
            }
        }
    }
}

/** A lost report is not worth a retry, so failures are ignored. */
@Suppress("UnusedParameter") // read by name inside the js() body
private fun post(body: String): Unit =
    js("""{ fetch('diag', { method: 'POST', headers: { 'Content-Type': 'text/plain' }, body }).catch(() => {}); }""")
