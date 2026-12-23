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

import co.touchlab.kermit.Logger
import kotlinx.browser.window
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.common.log.AppLogControl
import org.meshtastic.core.common.log.AppLogLevel
import org.meshtastic.core.common.log.LogSanitizer
import org.meshtastic.core.common.log.ReportFile
import org.meshtastic.core.common.log.ReportTarget
import org.meshtastic.core.model.MtswRelease
import org.meshtastic.core.ui.util.downloadTextFile
import org.meshtastic.web.WebBuildConfig

private const val REPORT_NAME = "mt_sw_zgloszenie_web.txt"
private const val BYTES_PER_KB = 1024L

/** The browser's side of "report a bug": one text file with the note and the log this browser keeps. */
object WebLogControl : AppLogControl {
    override val level: StateFlow<AppLogLevel> = MutableStateFlow(AppLogLevel.OFF)

    override fun setLevel(level: AppLogLevel) = Unit

    override fun openFolder(): Boolean = false

    override val hasLogSwitches: Boolean = false

    override val canMakeReport: Boolean = true

    override val reportIsDownload: Boolean = true

    @Suppress("TooGenericExceptionCaught")
    override suspend fun buildReport(note: String, withLogs: Boolean, extras: List<Pair<String, ByteArray>>): ReportFile? =
        try {
            val text = buildString {
                appendLine("MT_SW_APP (web) ${MtswRelease.displayName(WebBuildConfig.VERSION_NAME)}")
                appendLine(window.navigator.userAgent)
                appendLine("${window.location.protocol} online=${window.navigator.onLine}")
                appendLine("\n=== Opis ===\n$note")
                extras.forEach { (name, bytes) ->
                    appendLine("\n=== $name ===\n${LogSanitizer.sanitize(bytes.decodeToString())}")
                }
                if (withLogs) appendLine("\n=== Log ===\n${WebStoredLog.text()}")
            }
            downloadTextFile(REPORT_NAME, text)
            ReportFile(REPORT_NAME, REPORT_NAME, text.encodeToByteArray().size / BYTES_PER_KB + 1)
        } catch (e: Exception) {
            Logger.w(e) { "Report could not be built" }
            null
        }

    /** The file is already downloaded; the dialog opens the group. */
    override fun shareReport(report: ReportFile, target: ReportTarget, text: String) =
        false
}
