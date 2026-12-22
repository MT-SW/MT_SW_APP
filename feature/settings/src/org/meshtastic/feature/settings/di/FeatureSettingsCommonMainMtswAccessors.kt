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
package org.meshtastic.feature.settings.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.common.state.HiddenFeaturesUnlock
import org.meshtastic.core.domain.usecase.settings.GenerateVanityKeyUseCase
import org.meshtastic.core.domain.usecase.settings.NodePresenceUseCase
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.FieldGuardPrefs
import org.meshtastic.core.repository.FileService
import org.meshtastic.core.repository.HistorySourcePrefs
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.MessageArchivePrefs
import org.meshtastic.core.repository.MessageArchiver
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.ReceivedJournal
import org.meshtastic.core.repository.SosAcks
import org.meshtastic.core.repository.SosAlarmCenter
import org.meshtastic.core.repository.SosController
import org.meshtastic.core.repository.SosHistory
import org.meshtastic.core.repository.SosPrefs
import org.meshtastic.core.repository.UiPrefs

/** Wejścia do grafu dla naszych kompozycji w tym module (zastępują dawne koinInject). */
@ContributesTo(AppScope::class)
interface FeatureSettingsCommonMainMtswAccessors {
    val aiModelStore: AiModelStore
    val applicationCoroutineScope: ApplicationCoroutineScope
    val assistantMemory: AssistantMemory
    val fileService: FileService
    val historySourcePrefs: HistorySourcePrefs
    val generateVanityKeyUseCase: GenerateVanityKeyUseCase
    val hiddenFeaturesUnlock: HiddenFeaturesUnlock
    val meshNotificationManager: MeshNotificationManager
    val messageArchivePrefs: MessageArchivePrefs
    val messageArchiver: MessageArchiver
    val nodePresenceUseCase: NodePresenceUseCase
    val nodeRepository: NodeRepository
    val radioConfigRepository: RadioConfigRepository
    val sosAcks: SosAcks
    val sosAlarmCenter: SosAlarmCenter
    val sosController: SosController
    val fieldGuardPrefs: FieldGuardPrefs
    val receivedJournal: ReceivedJournal
    val sosHistory: SosHistory
    val sosPrefs: SosPrefs
    val uiPrefs: UiPrefs
}
