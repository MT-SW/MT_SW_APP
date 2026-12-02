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
package org.meshtastic.feature.node.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import org.meshtastic.core.repository.EventFirmwareRepository
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.NodeSilenceMonitor
import org.meshtastic.core.repository.NotificationPrefs
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RemoteLastPicks
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.ui.util.HikeImporter
import org.meshtastic.feature.node.list.org.meshtastic.core.repository.UiPrefs

/** Wejścia do grafu dla naszych kompozycji w tym module (zastępują dawne koinInject). */
@ContributesTo(AppScope::class)
interface FeatureNodeCommonMainMtswAccessors {
    val eventFirmwareRepository: EventFirmwareRepository
    val hikeImporter: HikeImporter
    val meshLogRepository: MeshLogRepository
    val nodeRepository: NodeRepository
    val nodeSilenceMonitor: NodeSilenceMonitor
    val notificationPrefs: NotificationPrefs
    val uiPrefs: UiPrefs
    val radioController: RadioController
    val remoteLastPicks: RemoteLastPicks
    val uiPrefs: UiPrefs
}
