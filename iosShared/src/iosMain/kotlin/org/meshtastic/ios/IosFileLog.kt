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
package org.meshtastic.ios

import co.touchlab.kermit.LogWriter
import co.touchlab.kermit.Logger
import co.touchlab.kermit.Severity
import co.touchlab.kermit.platformLogWriter
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.useContents
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import okio.BufferedSink
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import okio.buffer
import org.meshtastic.core.common.log.AppLogLevel
import org.meshtastic.core.common.log.LogInsights
import org.meshtastic.core.common.log.MinSeverityLogWriter
import org.meshtastic.core.database.iosDataDir
import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSLocale
import platform.Foundation.NSLock
import platform.Foundation.NSProcessInfo
import platform.Foundation.NSThread
import platform.Foundation.timeIntervalSince1970
import platform.Foundation.writeToFile
import platform.UIKit.UIApplication
import platform.UIKit.UIDevice
import platform.UIKit.UIGraphicsImageRenderer
import platform.UIKit.UIImagePNGRepresentation
import platform.UIKit.UIScreen
import kotlin.experimental.ExperimentalNativeApi
import kotlin.native.Platform
import kotlin.native.setUnhandledExceptionHook

/**
 * The fork's log files on iPhone and iPad, built exactly like [org.meshtastic.core.common.log.AppLogControl]'s other
 * platforms (Android and desktop):
 * - Off by default; the choice and the switch of the automatic log of the last 24 hours are remembered in a small file
 *   (`logging.conf`) next to the logs.
 * - A log is a series of parts of about [PART_BYTES] each (`mt_sw_log_<session>_<nnn>.txt`) in the `logs` folder; every
 *   part opens with its own header and every line starts with the date and time to the millisecond.
 * - While only the automatic log of the last day runs (on by default), parts older than a day go and the parts stay
 *   under [RECENT_MAX_BYTES]. The oldest parts always go once all of them pass [MAX_TOTAL_BYTES].
 * - The cause of a crash is written to its own small file in `crash/` always: the stack trace and nothing else.
 */
@Suppress("TooManyFunctions")
internal object IosFileLog : LogWriter() {
    const val PART_BYTES = 400L * 1024
    const val RECENT_WINDOW_MS = 24L * 60 * 60 * 1000
    private const val MAX_TOTAL_BYTES = 300L * 1024 * 1024
    private const val MAX_SCREEN_FILES = 60
    private const val SCREEN_MIN_GAP_MS = 30_000L
    private const val FULL_WINDOW_MS = 7L * 24 * 60 * 60 * 1000
    private const val RECENT_MAX_BYTES = 100L * 1024 * 1024
    private const val MAX_CRASH_FILES = 20
    private const val FLUSH_DELAY_MS = 500L
    private const val PART_NUMBER_WIDTH = 3
    private const val MILLIS = 1000.0
    private const val MILLIS_PER_SECOND = 1000L
    private const val BYTES_IN_MB = 1_048_576UL
    private const val CONF_NAME = "logging.conf"

    private val dir: Path by lazy { (iosDataDir() + "/logs").toPath() }
    private val crashDir: Path by lazy { dir / "crash" }
    private val screenDir: Path by lazy { dir / "screenshots" }
    private var lastScreenAt = 0L
    private val lock = NSLock()
    private var part = 0
    private var partBytes = 0L
    private var lastFlushAt = 0L
    private var open = false
    private var currentName = ""
    private var session = ""
    private var startedAt = 0L

    /** The part being written stays open: opening and closing the file for every line made each log call slow. */
    private var sink: BufferedSink? = null

    /** One formatter for every line: making a new one for each line was the slowest part of a log call. */
    private val stampFormatter by lazy {
        NSDateFormatter().apply {
            locale = NSLocale(localeIdentifier = "en_US_POSIX")
            dateFormat = "MM-dd HH:mm:ss.SSS"
        }
    }

    private val levelFlow = MutableStateFlow(AppLogLevel.OFF)
    val level: StateFlow<AppLogLevel>
        get() = levelFlow

    private val recentFlow = MutableStateFlow(true)
    val recent: StateFlow<Boolean>
        get() = recentFlow

    /**
     * What is really written: the chosen level, or the detailed level while only the log of the last day is on (it is
     * always on and cannot be switched off). Never message texts, names, positions or keys.
     */
    private fun effectiveLevel(): AppLogLevel =
        levelFlow.value.let { if (it == AppLogLevel.OFF && recentFlow.value) AppLogLevel.DETAILED else it }

    fun nowMillis(): Long = (NSDate().timeIntervalSince1970 * MILLIS).toLong()

    private fun format(pattern: String): String = NSDateFormatter()
        .apply {
            locale = NSLocale(localeIdentifier = "en_US_POSIX")
            dateFormat = pattern
        }
        .stringFromDate(NSDate())

    private fun threadName(): String =
        if (NSThread.isMainThread) "main" else NSThread.currentThread.name?.takeIf { it.isNotBlank() } ?: "worker"

    fun stamp(): String = stampFormatter.stringFromDate(NSDate())

    /** Repeated at the top of every part and of the report. */
    fun header(): String =
        "MT_SW (iOS), ${UIDevice.currentDevice.systemName} ${UIDevice.currentDevice.systemVersion}, " +
            UIDevice.currentDevice.model

    fun install() {
        val _ = runCatching {
            FileSystem.SYSTEM.createDirectories(crashDir)
            // The single-file logs of the earlier versions are replaced by the parts.
            for (name in listOf("ios-app.log", "ios-app.old.log")) {
                val legacy = (iosDataDir() + "/" + name).toPath()
                if (FileSystem.SYSTEM.exists(legacy)) FileSystem.SYSTEM.delete(legacy)
            }
            session = format("yyyyMMdd-HHmmss")
            startedAt = nowMillis()
            val conf = runCatching { FileSystem.SYSTEM.read(dir / CONF_NAME) { readUtf8() }.lines() }.getOrNull()
            levelFlow.value = AppLogLevel.fromKey(conf?.firstOrNull())
            // Always on: an old "recent=off" in the file is ignored.
            recentFlow.value = true
            pruneRecent()
        }
        applySeverity()
        // The console keeps what it always saw, whatever the file log asks for.
        Logger.setLogWriters(MinSeverityLogWriter(platformLogWriter(), baseSeverity), this, LogInsights.writer)
        @OptIn(ExperimentalNativeApi::class)
        setUnhandledExceptionHook { error ->
            val _ = runCatching { Logger.e(error, tag = "Log") { "Uncaught exception in thread ${threadName()}" } }
            captureScreen("Unhandled exception: ${error::class.simpleName}")
            writeCrash(error.stackTraceToString())
        }
    }

    fun setLevel(level: AppLogLevel) {
        val before = levelFlow.value
        levelFlow.value = level
        saveConf()
        if (effectiveLevel() == AppLogLevel.OFF) closeCurrent()
        applySeverity()
        if (before != level) Logger.i(tag = "Log") { "Log level: ${before.key} -> ${level.key}" }
    }

    /** The automatic log of the last day cannot be switched off any more; kept so that older callers still build. */
    @Suppress("UNUSED_PARAMETER")
    fun setRecent(on: Boolean) {
        Logger.i(tag = "Log") { "The automatic log of the last day is always on (request to change it ignored)" }
    }

    /**
     * Kermit's lowest severity, as on Android: what the build normally keeps (Debug in a debug build, Info otherwise),
     * or lower while the full log is on, so the per-packet messages are not even built when nobody reads them.
     */
    @OptIn(ExperimentalNativeApi::class)
    private val baseSeverity: Severity
        get() = if (Platform.isDebugBinary) Severity.Debug else Severity.Info

    private fun applySeverity() {
        val base = baseSeverity
        val chosen = effectiveLevel().severity
        Logger.setMinSeverity(if (chosen != null && chosen < base) chosen else base)
    }

    private fun saveConf() {
        val _ = runCatching {
            FileSystem.SYSTEM.write(dir / CONF_NAME) {
                writeUtf8(levelFlow.value.key + "\nrecent=on")
            }
        }
    }

    override fun isLoggable(tag: String, severity: Severity): Boolean {
        val min = effectiveLevel().severity ?: return false
        return severity >= min
    }

    override fun log(severity: Severity, message: String, tag: String, throwable: Throwable?) {
        val line = buildString {
            append(stamp()).append(' ').append(severity.name.first()).append('/').append(tag)
            append(" [").append(threadName()).append("] ")
            append(message).append('\n')
            throwable?.let { append(it.stackTraceToString()).append('\n') }
        }
        lock.lock()
        try {
            runCatching {
                val head =
                    if (!open) {
                        part++
                        partBytes = 0L
                        open = true
                        currentName = partName(part)
                        "=== MT_SW log, part $part, session $session, opened ${stamp()} ===\n" +
                            header() +
                            "\n=== line: MM-dd HH:mm:ss.SSS L/tag [thread] message ===\n"
                    } else {
                        ""
                    }
                val out = sink ?: FileSystem.SYSTEM.appendingSink(dir / currentName).buffer().also { sink = it }
                out.writeUtf8(head + line)
                // Warnings and errors go to the file at once; the other lines are written together, at most every half
                // second.
                // A write to the file for every line kept the processor busy (the device got warm) with the detailed
                // log.
                if (severity >= Severity.Warn || nowMillis() - lastFlushAt >= FLUSH_DELAY_MS) {
                    out.flush()
                    lastFlushAt = nowMillis()
                }
                partBytes += head.length + line.length
                if (head.isNotEmpty()) pruneOld()
                if (partBytes >= PART_BYTES) closeSink()
            }
                .onFailure { closeSink() }
        } finally {
            lock.unlock()
        }
    }

    private fun closeCurrent() {
        lock.lock()
        closeSink()
        lock.unlock()
    }

    /** Closes the part being written; the next line opens a new one. Called with the lock held. */
    private fun closeSink() {
        open = false
        val _ = runCatching { sink?.close() }
        sink = null
    }

    private fun partName(number: Int) = "mt_sw_log_${session}_${number.toString().padStart(PART_NUMBER_WIDTH, '0')}.txt"

    /** All log parts, oldest first. */
    fun parts(): List<Path> = runCatching {
        FileSystem.SYSTEM.list(dir).filter { it.name.startsWith("mt_sw_log_") }.sortedBy { it.name }
    }
        .getOrDefault(emptyList())

    fun crashFiles(): List<Path> = runCatching {
        FileSystem.SYSTEM.list(crashDir).filter { it.name.startsWith("crash_") }.sortedBy { it.name }
    }
        .getOrDefault(emptyList())

    fun size(path: Path): Long = FileSystem.SYSTEM.metadataOrNull(path)?.size ?: 0L

    fun modified(path: Path): Long = FileSystem.SYSTEM.metadataOrNull(path)?.lastModifiedAtMillis ?: 0L

    /** Drops the parts older than a day while only the automatic log runs; also called every few minutes. */
    fun pruneRecent() {
        if (levelFlow.value != AppLogLevel.OFF) {
            pruneFullByRecordedTime()
            return
        }
        val cutoff = nowMillis() - RECENT_WINDOW_MS
        val all = parts()
        var total = all.sumOf { size(it) }
        for (f in all) {
            if (f.name == currentName) continue
            if (modified(f) < cutoff || total > RECENT_MAX_BYTES) {
                total -= size(f)
                val _ = runCatching { FileSystem.SYSTEM.delete(f) }
            }
        }
    }

    /**
     * A log switched on by hand keeps seven days of RECORDED time, not calendar time: how long a part took is the time
     * between its creation and its last line, so a pause of days between two sessions costs nothing and recording goes
     * on until seven days are filled. Then the oldest parts go.
     */
    private fun pruneFullByRecordedTime() {
        val all = parts()
        var kept = 0L
        var drop = false
        var oldestKeptStart = 0L
        for (f in all.reversed()) {
            if (drop && f.name != currentName) {
                val _ = runCatching { FileSystem.SYSTEM.delete(f) }
            }
            val meta = FileSystem.SYSTEM.metadataOrNull(f)
            val end = meta?.lastModifiedAtMillis ?: 0L
            val start = meta?.createdAtMillis ?: end
            if (!drop) oldestKeptStart = start
            kept += (end - start).coerceAtLeast(0L)
            if (kept > FULL_WINDOW_MS) drop = true
        }
        // The window pictures go with the parts they belong to.
        if (drop) screenFiles().filter { modified(it) < oldestKeptStart }.forEach { delete(it) }
    }

    private fun delete(path: Path) {
        val _ = runCatching { FileSystem.SYSTEM.delete(path) }
    }

    /** The saved window pictures and sizes, oldest first. */
    fun screenFiles(): List<Path> = runCatching {
        FileSystem.SYSTEM.list(screenDir).sortedBy { it.name }
    }
        .getOrDefault(emptyList())

    /**
     * Saves the size of the window and a picture of it when the interface goes wrong ([reason]). Only while the full
     * log (switched on by hand) is on, never for the automatic log of the last day, at most once in [SCREEN_MIN_GAP_MS]
     * and never more than [MAX_SCREEN_FILES] files. The picture is taken only on the main thread.
     */
    @OptIn(ExperimentalForeignApi::class)
    @Suppress("DEPRECATION")
    fun captureScreen(reason: String) {
        if (levelFlow.value == AppLogLevel.OFF) return
        val now = nowMillis()
        if (now - lastScreenAt < SCREEN_MIN_GAP_MS) return
        lastScreenAt = now
        val _ = runCatching {
            FileSystem.SYSTEM.createDirectories(screenDir)
            val name = format("yyyyMMdd-HHmmss")
            val window = UIApplication.sharedApplication.keyWindow
            val size = window?.bounds?.useContents { size.width to size.height }
            FileSystem.SYSTEM.write(screenDir / "${name}_powod.txt") {
                writeUtf8(
                    "Reason: $reason\nTime: ${stamp()}\n${header()}\n" +
                        "Window: ${size?.first} x ${size?.second} pt, scale ${UIScreen.mainScreen.scale}\n",
                )
            }
            if (window != null && NSThread.isMainThread) {
                val image =
                    UIGraphicsImageRenderer(bounds = window.bounds).imageWithActions { _ ->
                        window.drawViewHierarchyInRect(window.bounds, afterScreenUpdates = false)
                    }
                UIImagePNGRepresentation(image)?.writeToFile((screenDir / "${name}_okno.png").toString(), true)
            }
            screenFiles().dropLast(MAX_SCREEN_FILES).forEach { delete(it) }
            Logger.i { "Window picture saved ($reason)" }
        }
    }

    @Suppress("LoopWithTooManyJumpStatements")
    private fun pruneOld() {
        val all = parts()
        var total = all.sumOf { size(it) }
        for (f in all) {
            if (total <= MAX_TOTAL_BYTES) break
            if (f.name.contains(session)) continue
            total -= size(f)
            val _ = runCatching { FileSystem.SYSTEM.delete(f) }
        }
    }

    /** The cause of a crash: the stack trace and nothing else (no messages, no positions, no keys). */
    private fun writeCrash(trace: String) {
        val _ = runCatching {
            FileSystem.SYSTEM.createDirectories(crashDir)
            val name = "crash_" + format("yyyyMMdd-HHmmss") + ".txt"
            FileSystem.SYSTEM.write(crashDir / name) {
                writeUtf8(
                    "Crash at ${stamp()}, ${(nowMillis() - startedAt) / MILLIS_PER_SECOND} s after start\n" +
                        header() +
                        "\nThread: ${threadName()}\n" +
                        "Memory: device ${NSProcessInfo.processInfo.physicalMemory / BYTES_IN_MB} MB\n\n$trace\n",
                )
            }
            crashFiles().dropLast(MAX_CRASH_FILES).forEach {
                val _ = runCatching { FileSystem.SYSTEM.delete(it) }
            }
        }
    }
}
