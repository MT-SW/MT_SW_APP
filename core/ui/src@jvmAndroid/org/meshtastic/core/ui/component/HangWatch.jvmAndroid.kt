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
package org.meshtastic.core.ui.component

private const val STACK_LINES = 30

// The computer draws on the AWT event thread, Android on "main" (which the computer also has, for something else).
internal actual fun mainThreadStack(): String? {
    val threads = Thread.getAllStackTraces()
    val screen =
        threads.keys.firstOrNull { it.name.startsWith("AWT-EventQueue") }
            ?: threads.keys.firstOrNull { it.name == "main" }
    return screen?.let { thread -> threads[thread]?.take(STACK_LINES)?.joinToString(" <- ") }
}
