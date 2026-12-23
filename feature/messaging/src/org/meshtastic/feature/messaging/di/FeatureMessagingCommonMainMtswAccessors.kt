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
package org.meshtastic.feature.messaging.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import org.meshtastic.core.repository.FieldGuardPrefs
import org.meshtastic.core.repository.FileService
import org.meshtastic.core.repository.HistorySourcePrefs
import org.meshtastic.core.repository.InternetHistory
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.SenderMutePrefs
import org.meshtastic.core.repository.TranslatorModelManager
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.ui.util.HikeImporter
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.feature.messaging.translation.MessageTranslationService

/** Wejścia do grafu dla naszych kompozycji w tym module (zastępują dawne koinInject). */
@ContributesTo(AppScope::class)
interface FeatureMessagingCommonMainMtswAccessors {
    val dictationService: DictationService
    val fieldGuardPrefs: FieldGuardPrefs
    val historySourcePrefs: HistorySourcePrefs
    val internetHistory: InternetHistory
    val meshLogRepository: MeshLogRepository
    val nodeRepository: NodeRepository
    val packetRepository: PacketRepository
    val radioConfigRepository: RadioConfigRepository
    val fileService: FileService
    val hikeImporter: HikeImporter
    val messageTranslationService: MessageTranslationService
    val uiPrefs: UiPrefs
    val senderMutePrefs: SenderMutePrefs
    val translatorModelManager: TranslatorModelManager
}
