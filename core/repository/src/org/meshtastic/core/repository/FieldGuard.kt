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
package org.meshtastic.core.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

/** "I will be back by then": when nobody confirms in time, an SOS goes out. Times are epoch milliseconds. */
data class ReturnPlan(val deadline: Long, val note: String = "", val reminded: Int = 0, val sent: Boolean = false) {
    /** True from the first reminder on. */
    fun isDue(now: Long): Boolean = now >= deadline - REMIND_BEFORE_MS

    companion object {
        const val REMIND_BEFORE_MS = 15 * 60 * 1000L

        /** How long after [deadline] the SOS waits. */
        const val GRACE_MS = 10 * 60 * 1000L

        /** An app that was not running for this long past the deadline only tells; it raises no stale alarm. */
        const val EXPIRE_MS = 6 * 60 * 60 * 1000L
    }
}

/**
 * A message that waits to be sent: at the time [sendAt] (epoch seconds) when it is set; otherwise when its node is
 * heard again and is not reported as away, or, in a channel ([nodeNum] 0), when our radio hears anyone. [queuedAt] is
 * epoch seconds, like a node's last heard.
 */
data class WaitingMessage(
    val id: Long,
    val contactKey: String,
    val nodeNum: Int,
    val text: String,
    val queuedAt: Int,
    val sendAt: Long = 0,
)

/** Keeps the return plan and the waiting messages of this installation. */
interface FieldGuardPrefs {
    val plan: StateFlow<ReturnPlan?>

    fun setPlan(plan: ReturnPlan?)

    val waiting: StateFlow<List<WaitingMessage>>

    fun add(message: WaitingMessage)

    fun remove(id: Long)

    /** The person's choice: a failed message is sent once more by itself when our radio hears the mesh again. */
    val autoRetry: StateFlow<Boolean>

    fun setAutoRetry(on: Boolean)

    /** Messages already sent again by themselves, so that none is tried twice. */
    val retried: StateFlow<Set<Long>>

    fun markRetried(uuid: Long)
}

/** Watches the return plan and sends the waiting messages. */
fun interface FieldGuardMonitor {
    fun start(scope: CoroutineScope)
}
