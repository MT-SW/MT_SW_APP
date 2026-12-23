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

import co.touchlab.kermit.Logger
import java.awt.EventQueue
import java.lang.management.ManagementFactory
import kotlin.concurrent.thread

private const val TAG = "Stall"
private const val TICK_MS = 1_000L

/** The window thread silent this long is logged, with what it is doing. */
private const val STUCK_MS = 4_000L
private const val STUCK_AGAIN_MS = 30_000L

/** A longer gap of the watching thread itself means the computer slept, not that the program hung. */
private const val SLEEP_GAP_MS = 5_000L

/** How often the processor time of the threads is looked at, and from which share of one core it is written down. */
private const val CPU_EVERY_MS = 30_000L
private const val CPU_BUSY_PERCENT = 30L
private const val TOP_THREADS = 3
private const val STUCK_FRAMES = 40
private const val BUSY_FRAMES = 8
private const val NANOS_IN_MS = 1_000_000L
private const val PERCENT = 100L

/**
 * MT_SW: watches the desktop program from a thread of its own. It writes to the log when the window thread stops
 * answering (with the code it is stuck in) and when the program keeps the processor busy (which threads and where), so
 * a freeze or stutter on somebody else's computer can be traced. Only names of code and threads are written.
 */
internal object DesktopUiWatchdog {
    @Volatile private var answered = true

    fun start() {
        val _ = thread(name = "mtsw-ui-watchdog", isDaemon = true) { watch() }
    }

    private fun watch() {
        var sentAt = now()
        var last = sentAt
        var reportAt = STUCK_MS
        var cpuAt = last
        var cpu = cpuTimes()
        while (true) {
            Thread.sleep(TICK_MS)
            val time = now()
            if (time - last > SLEEP_GAP_MS) {
                sentAt = time
                cpuAt = time
                cpu = cpuTimes()
            }
            last = time
            if (answered) {
                if (reportAt > STUCK_MS) Logger.w(tag = TAG) { "Okno znów odpowiada po ${time - sentAt} ms" }
                reportAt = STUCK_MS
                answered = false
                sentAt = time
                EventQueue.invokeLater { answered = true }
            } else if (time - sentAt >= reportAt) {
                reportStuck(time - sentAt)
                reportAt += STUCK_AGAIN_MS
            }
            if (time - cpuAt >= CPU_EVERY_MS) {
                val newer = cpuTimes()
                reportBusy(cpu, newer, time - cpuAt)
                cpu = newer
                cpuAt = time
            }
        }
    }

    private fun reportStuck(silentMs: Long) {
        val stacks = Thread.getAllStackTraces().entries.filter { it.key.name.startsWith("AWT-EventQueue") }
        val where = stacks.joinToString("\n") { (thread, stack) -> describe(thread, stack, STUCK_FRAMES) }
        Logger.w(tag = TAG) { "Okno nie odpowiada od $silentMs ms. Wątek okna:\n$where" }
    }

    private fun cpuTimes(): Map<Long, Long> {
        val bean = ManagementFactory.getThreadMXBean()
        if (!bean.isThreadCpuTimeSupported) return emptyMap()
        return bean.allThreadIds.associateWith { bean.getThreadCpuTime(it) }
    }

    private fun reportBusy(before: Map<Long, Long>, after: Map<Long, Long>, spanMs: Long) {
        val used = after.mapValues { (id, nanos) ->
            (nanos - (before[id] ?: nanos)).coerceAtLeast(0) / NANOS_IN_MS * PERCENT / spanMs
        }
        val total = used.values.sum()
        if (total < CPU_BUSY_PERCENT) return
        val stacks = Thread.getAllStackTraces()
        val top =
            used.entries
                .sortedByDescending { it.value }
                .take(TOP_THREADS)
                .mapNotNull { (id, percent) ->
                    stacks.entries
                        .firstOrNull { it.key.threadId() == id }
                        ?.let { (thread, stack) ->
                            "$percent% " + describe(thread, stack, BUSY_FRAMES)
                        }
                }
        Logger.w(tag = TAG) {
            "Procesor: wątki programu razem $total% jednego rdzenia przez ${spanMs / TICK_MS} s. Najwięcej:\n" +
                top.joinToString("\n")
        }
    }

    private fun describe(thread: Thread, stack: Array<StackTraceElement>, frames: Int): String =
        "\"${thread.name}\" ${thread.state}\n" + stack.take(frames).joinToString("\n") { "    at $it" }

    private fun now(): Long = System.nanoTime() / NANOS_IN_MS
}
