/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.feature.firmware.ota.dfu

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import org.meshtastic.core.repository.DfuTuning

/** One request to Nordic Semiconductor's own DFU library: [zipUri] is installed on the device at [address]. */
data class NordicDfuRequest(val zipUri: String, val address: String, val tuning: DfuTuning)

sealed interface NordicDfuEvent {
    data object Connecting : NordicDfuEvent

    data object EnteringDfu : NordicDfuEvent

    data class Progress(val percent: Int, val bytesPerSecond: Int) : NordicDfuEvent

    data object Validating : NordicDfuEvent

    data object Completed : NordicDfuEvent

    data class Failed(val message: String) : NordicDfuEvent
}

/** The second update method, available on Android and iPhone/iPad. */
interface NordicDfuLibrary {
    val isAvailable: Boolean

    /** The flow ends after [NordicDfuEvent.Completed] or [NordicDfuEvent.Failed]; cancelling it aborts the upload. */
    fun flash(request: NordicDfuRequest): Flow<NordicDfuEvent>
}

/** Used where Nordic has no library: desktop, web and tests. */
object UnavailableNordicDfuLibrary : NordicDfuLibrary {
    override val isAvailable: Boolean = false

    override fun flash(request: NordicDfuRequest): Flow<NordicDfuEvent> = emptyFlow()
}
