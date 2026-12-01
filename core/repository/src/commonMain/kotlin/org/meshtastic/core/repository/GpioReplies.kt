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

import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeoutOrNull
import org.koin.core.annotation.Single
import kotlin.time.Duration.Companion.seconds

/**
 * Remote Hardware answers carry no request number, so a read waits by the node it asked: one waiting read per node.
 */
@Single
class GpioReplies {
    private val lock = SynchronizedObject()
    private val waiting = mutableMapOf<Int, CompletableDeferred<Long>>()

    /** Registers the wait, runs [send] and returns the pin states [fromNum] reported, or null on no answer. */
    suspend fun await(fromNum: Int, send: suspend () -> Unit): Long? {
        val reply = CompletableDeferred<Long>()
        synchronized(lock) { waiting[fromNum] = reply }
        return try {
            send()
            withTimeoutOrNull(REPLY_TIMEOUT) { reply.await() }
        } finally {
            synchronized(lock) { if (waiting[fromNum] === reply) waiting.remove(fromNum) }
        }
    }

    fun complete(fromNum: Int, gpioValue: Long) {
        synchronized(lock) { waiting[fromNum] }?.complete(gpioValue)
    }

    private companion object {
        val REPLY_TIMEOUT = 15.seconds
    }
}
