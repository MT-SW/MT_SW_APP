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
package org.meshtastic.feature.map.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import org.meshtastic.core.common.state.HiddenFeaturesUnlock
import org.meshtastic.core.repository.FileService
import org.meshtastic.core.repository.MapPrefs
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.SosAcks
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.map.coverage.CoverageController
import org.meshtastic.feature.map.layers.LayerOpacityStore
import org.meshtastic.feature.map.layers.MapLayersManager
import org.meshtastic.feature.map.playback.RoutePlayback
import org.meshtastic.feature.map.propagation.PropagationController
import org.meshtastic.feature.map.track.TrackRecorder
import org.meshtastic.feature.map.trip.TripShare
import org.meshtastic.feature.map.trip.TripStore

/** Wejścia do grafu dla naszych kompozycji w tym module (zastępują dawne koinInject). */
@ContributesTo(AppScope::class)
interface FeatureMapMaplibreCommonMainMtswAccessors {
    val coverageController: CoverageController
    val fileService: FileService
    val hiddenFeaturesUnlock: HiddenFeaturesUnlock
    val layerOpacityStore: LayerOpacityStore
    val mapLayersManager: MapLayersManager
    val mapPrefs: MapPrefs
    val meshLogRepository: MeshLogRepository
    val nodeRepository: NodeRepository
    val packetRepository: PacketRepository
    val propagationController: PropagationController
    val routePlayback: RoutePlayback
    val sosAcks: SosAcks
    val trackRecorder: TrackRecorder
    val tripShare: TripShare
    val tripStore: TripStore
    val uiPrefs: UiPrefs
}
