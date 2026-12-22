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

/** One channel message heard over MQTT, with the gateways that passed it on. */
data class BufferedMqttMessage(
    val packetId: Int,
    val from: Int,
    val time: Long,
    val channel: String,
    val text: String,
    val gateways: List<Int>,
)

/**
 * The channel messages heard over MQTT in the last hours the person chose. They stay in the app's own memory, outside
 * the backups, and reach a conversation only when the person asks for it.
 */
interface MqttHistoryStore {
    val messages: StateFlow<List<BufferedMqttMessage>>

    /** Adds a message, or its gateway to the one already kept, and drops everything older than [keepMs]. */
    fun add(message: BufferedMqttMessage, keepMs: Long)

    fun clear()
}

/** MT_SW: fills [MqttHistoryStore] while the MQTT source is on, over its own receive-only connection. */
fun interface MqttHistoryMonitor {
    fun start(scope: CoroutineScope)
}
