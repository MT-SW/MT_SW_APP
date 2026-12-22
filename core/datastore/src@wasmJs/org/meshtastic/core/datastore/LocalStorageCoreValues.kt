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
@file:Suppress("LoopWithTooManyJumpStatements")

package org.meshtastic.core.datastore

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.browser.localStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

private const val PREFIX = "core:"

/** The core values in `localStorage`; the first character of each stored text says its type. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class LocalStorageCoreValues : CoreValues {
    private val state = MutableStateFlow(readAll())

    override val values: Flow<Map<String, Any>> = state

    override suspend fun putAll(changes: Map<String, Any>) {
        for ((name, value) in changes) {
            val type =
                when (value) {
                    is Boolean -> 'b'
                    is Int -> 'i'
                    is Long -> 'l'
                    is String -> 's'
                    else -> continue
                }
            localStorage.setItem(PREFIX + name, "$type$value")
        }
        state.value = readAll()
    }

    private fun readAll(): Map<String, Any> = buildMap {
        for (index in 0 until localStorage.length) {
            val stored = localStorage.key(index)?.takeIf { it.startsWith(PREFIX) } ?: continue
            val text = localStorage.getItem(stored)?.takeIf { it.isNotEmpty() } ?: continue
            val raw = text.drop(1)
            val value: Any? =
                when (text.first()) {
                    'b' -> raw.toBooleanStrictOrNull()
                    'i' -> raw.toIntOrNull()
                    'l' -> raw.toLongOrNull()
                    else -> raw
                }
            if (value != null) put(stored.removePrefix(PREFIX), value)
        }
    }
}
