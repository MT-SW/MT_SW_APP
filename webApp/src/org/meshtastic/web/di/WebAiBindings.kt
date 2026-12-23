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
import org.meshtastic.core.repository.AssistantKnowledge
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.FolderService
import org.meshtastic.core.repository.LocationRepository
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.TranslatorModelManager
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.messaging.translation.AiTextEngine
import org.meshtastic.feature.messaging.translation.AiTranslationRouter
import org.meshtastic.feature.messaging.translation.AssistantDataProvider
import org.meshtastic.feature.messaging.translation.AssistantHistoryStore
import org.meshtastic.feature.messaging.translation.AssistantService
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.feature.messaging.translation.GemmaTranslator
import org.meshtastic.feature.messaging.translation.LlamaAssistantService
import org.meshtastic.feature.messaging.translation.MessageTranslationService
import org.meshtastic.feature.messaging.translation.ModelDictationService
import org.meshtastic.web.platform.BrowserAi
import org.meshtastic.web.platform.BrowserTranslator
import org.meshtastic.web.platform.WebFolderService
import org.meshtastic.web.platform.WebTranslationRouter
import org.meshtastic.web.stub.BrowserAssistantHistoryStore
import org.meshtastic.web.stub.BrowserAssistantMemory

/** The assistant and translator run on [BrowserAi]; dictation on its Whisper models. */
@ContributesTo(AppScope::class)
@BindingContainer
@Suppress("TooManyFunctions") // one function per thing the graph provides
object WebAiBindings {
    @Provides
    @SingleIn(AppScope::class)
    fun browserAi(uiPrefs: UiPrefs): BrowserAi = BrowserAi(uiPrefs)

    @Provides fun aiModelStore(ai: BrowserAi): AiModelStore = ai

    @Provides fun aiTextEngine(ai: BrowserAi): AiTextEngine = ai

    @Provides
    @SingleIn(AppScope::class)
    fun assistantMemory(): AssistantMemory = BrowserAssistantMemory()

    @Provides
    @SingleIn(AppScope::class)
    fun assistantDataProvider(
        nodeRepository: NodeRepository,
        radioConfigRepository: RadioConfigRepository,
        meshLogRepository: MeshLogRepository,
        packetRepository: PacketRepository,
        connection: ConnectionStateProvider,
        locationRepository: LocationRepository,
        uiPrefs: UiPrefs,
    ): AssistantDataProvider = AssistantDataProvider(
        nodeRepository,
        radioConfigRepository,
        meshLogRepository,
        packetRepository,
        connection,
        locationRepository,
    ) {
        uiPrefs.currentInverted.value
    }

    @Provides
    @SingleIn(AppScope::class)
    fun assistantService(
        engine: AiTextEngine,
        store: AiModelStore,
        uiPrefs: UiPrefs,
        data: AssistantDataProvider,
        knowledge: AssistantKnowledge,
        memory: AssistantMemory,
    ): AssistantService =
        LlamaAssistantService(engine, store, uiPrefs, data, knowledge = knowledge, memoryStore = memory)

    @Provides
    @SingleIn(AppScope::class)
    fun assistantHistoryStore(): AssistantHistoryStore = BrowserAssistantHistoryStore()

    @Provides
    @SingleIn(AppScope::class)
    fun dictationService(engine: AiTextEngine, store: AiModelStore, uiPrefs: UiPrefs): DictationService =
        ModelDictationService(engine, store, uiPrefs)

    @Provides
    @SingleIn(AppScope::class)
    fun aiTranslationRouter(engine: AiTextEngine, store: AiModelStore, uiPrefs: UiPrefs): AiTranslationRouter =
        AiTranslationRouter(GemmaTranslator(engine), store, uiPrefs)

    @Provides fun translatorModelManager(router: AiTranslationRouter): TranslatorModelManager = router

    @Provides
    @SingleIn(AppScope::class)
    fun messageTranslationService(router: AiTranslationRouter, store: AiModelStore): MessageTranslationService =
        WebTranslationRouter(router, BrowserTranslator(), store)

    @Provides
    @SingleIn(AppScope::class)
    fun folderService(): FolderService = WebFolderService()
}
