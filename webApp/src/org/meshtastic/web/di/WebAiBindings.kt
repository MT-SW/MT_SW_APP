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
package org.meshtastic.web.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.FolderService
import org.meshtastic.core.repository.TranslatorModelManager
import org.meshtastic.feature.messaging.translation.AssistantHistoryStore
import org.meshtastic.feature.messaging.translation.AssistantService
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.web.stub.NoAiModelStore
import org.meshtastic.web.stub.NoAssistantMemory
import org.meshtastic.web.stub.NoAssistantService
import org.meshtastic.web.stub.NoDictationService
import org.meshtastic.web.platform.WebFolderService
import org.meshtastic.web.stub.NoTranslatorModelManager
import org.meshtastic.web.stub.SessionAssistantHistoryStore

/** The on-device models need native engines, which a browser does not have, so these say "nothing here". */
@ContributesTo(AppScope::class)
@BindingContainer
object WebAiBindings {
    @Provides
    @SingleIn(AppScope::class)
    fun aiModelStore(): AiModelStore = NoAiModelStore()

    @Provides
    @SingleIn(AppScope::class)
    fun assistantMemory(): AssistantMemory = NoAssistantMemory()

    @Provides
    @SingleIn(AppScope::class)
    fun assistantService(): AssistantService = NoAssistantService()

    @Provides
    @SingleIn(AppScope::class)
    fun assistantHistoryStore(): AssistantHistoryStore = SessionAssistantHistoryStore()

    @Provides
    @SingleIn(AppScope::class)
    fun dictationService(): DictationService = NoDictationService()

    @Provides
    @SingleIn(AppScope::class)
    fun translatorModelManager(): TranslatorModelManager = NoTranslatorModelManager()

    @Provides
    @SingleIn(AppScope::class)
    fun folderService(): FolderService = WebFolderService()
}
