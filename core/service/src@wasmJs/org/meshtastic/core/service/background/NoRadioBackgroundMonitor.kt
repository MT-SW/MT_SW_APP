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
package org.meshtastic.core.service.background

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.repository.DeviceBadge
import org.meshtastic.core.repository.RadioBackgroundMonitor
import org.meshtastic.sdk.ConnectionState

/** The browser keeps one database, so only the radio in use is connected: nothing is collected in the background. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class NoRadioBackgroundMonitor : RadioBackgroundMonitor {
    override val badges: StateFlow<Map<String, DeviceBadge>> = MutableStateFlow(emptyMap())
    override val connectedAddresses: StateFlow<Set<String>> = MutableStateFlow(emptySet())
    override val progressByAddress: StateFlow<Map<String, String>> = MutableStateFlow(emptyMap())
    override val statusByAddress: StateFlow<Map<String, ConnectionState>> = MutableStateFlow(emptyMap())
    override val unreadByAddress: StateFlow<Map<String, Int>> = MutableStateFlow(emptyMap())

    override fun clearUnread(address: String) = Unit

    override fun start(scope: CoroutineScope) = Unit
}
