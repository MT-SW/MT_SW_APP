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

package org.meshtastic.core.domain.usecase.settings

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** MT_SW: how far removing nodes from the radio has got, for the progress bar of the clean-up screen. */
data class NodeRemovalState(val done: Int, val total: Int)

/** Holds the [NodeRemovalState] while [CleanNodeDatabaseUseCase] sends removals to the radio; null when idle. */
@SingleIn(AppScope::class)
@Inject
class NodeRemovalProgress {
    private val _state = MutableStateFlow<NodeRemovalState?>(null)
    val state: StateFlow<NodeRemovalState?> = _state.asStateFlow()

    fun start(total: Int) {
        _state.value = NodeRemovalState(done = 0, total = total)
    }

    fun advance() {
        _state.update { current -> current?.copy(done = current.done + 1) }
    }

    fun finish() {
        _state.value = null
    }
}
