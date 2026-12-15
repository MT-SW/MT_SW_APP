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
package org.meshtastic.core.testing.radio

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import org.meshtastic.core.repository.DeviceBadge
import org.meshtastic.core.repository.RadioBackgroundMonitor

/** [RadioBackgroundMonitor] with nothing connected in the background; [held] records the addresses passed to [hold]. */
class FakeRadioBackgroundMonitor : RadioBackgroundMonitor {
    override val badges = MutableStateFlow<Map<String, DeviceBadge>>(emptyMap())
    override val connectedAddresses = MutableStateFlow<Set<String>>(emptySet())
    override val progressByAddress = MutableStateFlow<Map<String, String>>(emptyMap())
    override val statusByAddress = MutableStateFlow<Map<String, org.meshtastic.sdk.ConnectionState>>(emptyMap())
    override val unreadByAddress = MutableStateFlow<Map<String, Int>>(emptyMap())

    /** Every address passed to [hold], in order. */
    val held = mutableListOf<String>()

    override fun hold(address: String) {
        held += address
    }

    override fun clearUnread(address: String) = Unit

    override fun start(scope: CoroutineScope) = Unit
}
