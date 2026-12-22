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
package org.meshtastic.ios.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metrox.viewmodel.ViewModelGraph
import io.ktor.client.HttpClient
import org.meshtastic.core.service.stats.ExtraWidgetsFeed
import org.meshtastic.core.common.state.LaunchOptions
import org.meshtastic.core.network.update.AppUpdateService
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.NotificationPrefs
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioBackgroundMonitor
import org.meshtastic.core.repository.SosController
import org.meshtastic.core.repository.SosPrefs
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.service.MeshLogCleanup
import org.meshtastic.core.service.MeshServiceOrchestrator
import org.meshtastic.core.common.util.LocaleUnitsProvider
import org.meshtastic.core.service.stats.MeshStatsFeed
import org.meshtastic.feature.map.layers.MapLayersManager
import org.meshtastic.ios.worker.IosNodeCleanupScheduler

/** Graf zależności iPhone'a/iPada (odpowiednik grafu komputera). Zbiera wszystkie wkłady `@ContributesTo`. */
@DependencyGraph(AppScope::class)
interface IosAppGraph : ViewModelGraph

/** Wejścia do grafu dla kodu startowego iPhone'a (zastępują dawne `koin.get`). */
@ContributesTo(AppScope::class)
interface IosAppAccessors {
    val sosController: SosController
    val sosPrefs: SosPrefs
    val uiPrefs: UiPrefs
    val notificationPrefs: NotificationPrefs
    val meshServiceOrchestrator: MeshServiceOrchestrator
    val iosNodeCleanupScheduler: IosNodeCleanupScheduler
    val meshLogCleanup: MeshLogCleanup
    val meshStatsFeed: MeshStatsFeed
    val packetRepository: PacketRepository
    val radioBackgroundMonitor: RadioBackgroundMonitor
    val appUpdateService: AppUpdateService
    val launchOptions: LaunchOptions
    val nodeRepository: NodeRepository
    val meshLogRepository: MeshLogRepository
    val localeUnitsProvider: LocaleUnitsProvider
    val extraWidgetsFeed: ExtraWidgetsFeed
}

/** Wejścia do grafu dla map i obrazów na iPhonie. */
@ContributesTo(AppScope::class)
interface IosMapAccessors {
    val httpClient: HttpClient
    val mapLayersManager: MapLayersManager
}
