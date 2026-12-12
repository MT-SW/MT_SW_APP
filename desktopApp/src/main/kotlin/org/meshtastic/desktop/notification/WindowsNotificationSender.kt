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
package org.meshtastic.desktop.notification

import co.touchlab.kermit.Logger
import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.repository.Notification
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

private const val PROCESS_TIMEOUT_SECONDS = 5L

/** How long a toast with a link is waited for (a tap on it opens the link), and how many wait at once. */
private const val CLICK_WAIT_SECONDS = 180
private const val MAX_CLICK_WAITERS = 5
private const val SHOWN_MARK = "SHOWN"
private const val ACTIVATED_MARK = "ACTIVATED"
private const val TITLE_VARIABLE = "MTSW_TOAST_TITLE"
private const val MESSAGE_VARIABLE = "MTSW_TOAST_MESSAGE"

/**
 * Sends toast notifications on Windows via PowerShell and the WinRT ToastNotificationManager API.
 *
 * Uses a self-contained PowerShell script passed via `-Command`. Title and message reach it only through environment
 * variables: anything written after the script on the command line is read by PowerShell as more code, so a sender's
 * name or a message put there would break the toast or even be run. In the script they are XML-escaped.
 */
class WindowsNotificationSender(private val appName: String = "Meshtastic") : NativeNotificationSender {

    private val clickWaiters = AtomicInteger(0)

    override fun send(notification: Notification): Boolean {
        val link = notification.deepLink?.let(NotificationDeepLinks::toUri)
        // Every waiting toast is a PowerShell process kept alive, so only a few at once; the rest are shown plainly.
        if (link != null && clickWaiters.get() < MAX_CLICK_WAITERS) {
            return runCommandWithClick(
                buildCommand(notification, waitForClick = true),
                environmentOf(notification),
                link,
            )
        }
        return runCommand(buildCommand(notification), environmentOf(notification))
    }

    internal fun buildCommand(notification: Notification, waitForClick: Boolean = false): List<String> = buildList {
        add("powershell.exe")
        add("-NoProfile")
        add("-NonInteractive")
        add("-Command")

        // The script reads title and message from the environment, see [environmentOf]. The XML sits in a PowerShell
        // single-quoted string, so its own quotes are doubled; the script has no double quotes, which Windows would
        // drop on the way to PowerShell.
        val silent = notification.isSilent
        val audioElement =
            if (silent) {
                "<audio silent=''true''/>"
            } else {
                "<audio src=''ms-winsoundevent:Notification.Default''/>"
            }

        @Suppress("MaxLineLength")
        val script = buildString {
            append("\$title = \$env:$TITLE_VARIABLE; \$msg = \$env:$MESSAGE_VARIABLE; ")
            append("[Windows.UI.Notifications.ToastNotificationManager,")
            append(" Windows.UI.Notifications, ContentType = WindowsRuntime] > \$null; ")
            append("[Windows.Data.Xml.Dom.XmlDocument, Windows.Data.Xml.Dom, ContentType = WindowsRuntime] > \$null; ")
            append("\$template = '<toast>")
            append("<visual><binding template=''ToastGeneric''>")
            append("<text>{0}</text><text>{1}</text>")
            append("</binding></visual>")
            append(audioElement)
            append("</toast>'; ")
            append("\$xml = [Windows.Data.Xml.Dom.XmlDocument]::new(); ")
            // Use string.Format for safe substitution — XML-escapes automatically
            append("\$xml.LoadXml([string]::Format(\$template, ")
            append("[System.Security.SecurityElement]::Escape(\$title), ")
            append("[System.Security.SecurityElement]::Escape(\$msg))); ")
            val safeAppName = appName.replace("'", "''")
            append("\$notifier = [Windows.UI.Notifications.ToastNotificationManager]::")
            append("CreateToastNotifier('$safeAppName'); ")
            append("\$toast = [Windows.UI.Notifications.ToastNotification]::new(\$xml); ")
            append("\$notifier.Show(\$toast)")
            if (waitForClick) {
                // Stays alive until the toast is tapped or dismissed (or the wait ends); the app reads the marks.
                append("; [Console]::Out.WriteLine('$SHOWN_MARK'); ")
                append(
                    "Register-ObjectEvent -InputObject \$toast -EventName Activated -SourceIdentifier ToastTap > \$null; ",
                )
                append(
                    "Register-ObjectEvent -InputObject \$toast -EventName Dismissed -SourceIdentifier ToastGone > \$null; ",
                )
                append("\$e = Wait-Event -Timeout $CLICK_WAIT_SECONDS; ")
                append(
                    "if (\$e -and \$e.SourceIdentifier -eq 'ToastTap') { [Console]::Out.WriteLine('$ACTIVATED_MARK') }",
                )
            }
        }

        add(script)
    }

    /** The user content the script reads; never put it on the command line. */
    internal fun environmentOf(notification: Notification): Map<String, String> =
        mapOf(TITLE_VARIABLE to notification.title, MESSAGE_VARIABLE to notification.message)

    private fun start(command: List<String>, environment: Map<String, String>): Process =
        ProcessBuilder(command).redirectErrorStream(true).also { it.environment().putAll(environment) }.start()

    /** Starts the script, reports success once the toast is shown, and opens [link] if the toast is tapped later. */
    private fun runCommandWithClick(command: List<String>, environment: Map<String, String>, link: String): Boolean =
        try {
            val process = start(command, environment)
            val shown = CompletableFuture<Boolean>()
            clickWaiters.incrementAndGet()
            Thread {
                try {
                    process.inputStream.bufferedReader().useLines { lines ->
                        lines.forEach { line ->
                            when (line.trim()) {
                                SHOWN_MARK -> shown.complete(true)
                                ACTIVATED_MARK -> NotificationClicks.clicked(link)
                            }
                        }
                    }
                } finally {
                    clickWaiters.decrementAndGet()
                    shown.complete(false)
                    process.destroyForcibly()
                }
            }
                .apply {
                    isDaemon = true
                    name = "toast-click-waiter"
                }
                .start()
            val toastShown = runCatching { shown.get(PROCESS_TIMEOUT_SECONDS, TimeUnit.SECONDS) }.getOrDefault(false)
            if (!toastShown) Logger.w { "powershell toast waiting for a tap was not shown" }
            toastShown
        } catch (e: java.io.IOException) {
            Logger.w(e) { "Failed to run powershell toast" }
            false
        }

    private fun runCommand(command: List<String>, environment: Map<String, String>): Boolean = try {
        val process = start(command, environment)
        val completed = process.waitFor(PROCESS_TIMEOUT_SECONDS, TimeUnit.SECONDS)
        if (!completed) {
            process.destroyForcibly()
            Logger.w { "powershell toast timed out after ${PROCESS_TIMEOUT_SECONDS}s" }
            false
        } else {
            val exitCode = process.exitValue()
            if (exitCode != 0) {
                // Only the error codes: the rest of PowerShell's text can quote the title or the message.
                val codes =
                    process.inputStream
                        .bufferedReader()
                        .readLines()
                        .filter { "FullyQualifiedErrorId" in it }
                        .joinToString { it.substringAfter(':').trim() }
                        .take(MAX_STDERR_CHARS)
                Logger.w { "powershell toast exited $exitCode: $codes" }
            }
            exitCode == 0
        }
    } catch (e: java.io.IOException) {
        Logger.w(e) { "Failed to run powershell toast" }
        false
    }

    companion object {
        private const val MAX_STDERR_CHARS = 200
    }
}
