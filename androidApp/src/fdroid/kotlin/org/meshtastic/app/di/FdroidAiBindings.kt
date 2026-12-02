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
@file:Suppress("TooManyFunctions")

package org.meshtastic.app.di

import android.content.Context
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import java.io.File
import org.meshtastic.core.repository.AiEngine
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiPlatform
import org.meshtastic.core.repository.AssistantKnowledge
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.MeshLogRepository
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.TranslatorModelManager
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.discovery.ai.AlgorithmicSummaryProvider
import org.meshtastic.feature.discovery.ai.DiscoverySummaryAiProvider
import org.meshtastic.feature.docs.ai.AIDocAssistant
import org.meshtastic.feature.docs.ai.KeywordFallbackAssistant
import org.meshtastic.feature.docs.translation.DocTranslationService
import org.meshtastic.feature.docs.translation.NoOpDocTranslator
import org.meshtastic.feature.messaging.translation.AiEngineRouter
import org.meshtastic.feature.messaging.translation.AiModelStoreImpl
import org.meshtastic.feature.messaging.translation.AiStorageLocation
import org.meshtastic.feature.messaging.translation.AiTextEngine
import org.meshtastic.feature.messaging.translation.AiTranslationRouter
import org.meshtastic.feature.messaging.translation.AssistantDataProvider
import org.meshtastic.feature.messaging.translation.AssistantHistoryStore
import org.meshtastic.feature.messaging.translation.AssistantService
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.feature.messaging.translation.FileAssistantHistoryStore
import org.meshtastic.feature.messaging.translation.FileAssistantMemory
import org.meshtastic.feature.messaging.translation.GemmaTranslator
import org.meshtastic.feature.messaging.translation.LlamaAssistantService
import org.meshtastic.feature.messaging.translation.LlamaCppEngine
import org.meshtastic.feature.messaging.translation.MessageTranslationService
import org.meshtastic.feature.messaging.translation.ModelDictationService
import org.meshtastic.feature.messaging.translation.ModelServerInstaller
import org.meshtastic.feature.messaging.translation.UpdatableKnowledge
import org.meshtastic.feature.messaging.translation.WhisperCppEngine

/** Provides keyword-only fallback AI assistant for the F-Droid flavor (no on-device model). */
@ContributesTo(AppScope::class)
@BindingContainer
object FdroidAiBindings {
    @Provides
    @SingleIn(AppScope::class)
    fun docTranslationService(): DocTranslationService = NoOpDocTranslator()

    @Provides
    @SingleIn(AppScope::class)
    fun discoverySummaryAiProvider(fallback: AlgorithmicSummaryProvider): DiscoverySummaryAiProvider = fallback

    @Provides
    @SingleIn(AppScope::class)
    fun docTranslationService(): DocTranslationService = NoOpDocTranslator()

    /**
     * Where the models are kept: the phone's memory, or an SD card when a person chooses it. The engine programs always
     * stay in the app's own memory (the system runs programs only from there).
     */
    @Provides
    @SingleIn(AppScope::class)
    fun aiStorageLocation(context: Context): AiStorageLocation = AiStorageLocation(
        settingsDir = context.filesDir,
        defaultBase = context.filesDir,
        withEngines = false,
        choicesProvider = {
            val removable =
                context
                    .getExternalFilesDirs(null)
                    .filterNotNull()
                    .filter {
                        runCatching {
                            android.os.Environment.isExternalStorageRemovable(it) &&
                                android.os.Environment.getExternalStorageState(it) ==
                                android.os.Environment.MEDIA_MOUNTED
                        }
                            .getOrDefault(false)
                    }
                    .map { File(it, "ai") }
            listOf(context.filesDir) + removable
        },
    )

    @Provides
    @SingleIn(AppScope::class)
    fun modelServerInstaller(context: Context): ModelServerInstaller =
        ModelServerInstaller(File(context.filesDir, "engines"))

    @Provides
    @SingleIn(AppScope::class)
    fun aiModelStoreImpl(location: AiStorageLocation, installer: ModelServerInstaller): AiModelStoreImpl {
        // The language model and speech programs exist only for 64-bit phones.
        AiModels.platform = AiPlatform.ANDROID
        AiModels.unavailableEngines = buildSet {
            if (!installer.whisperSupported) add(AiEngine.WHISPER_CPP)
            if (!installer.llamaSupported) add(AiEngine.LLAMA_CPP)
        }
        return AiModelStoreImpl(location.modelsDir, installer, location)
    }

    @Provides
    @SingleIn(AppScope::class)
    fun aiModelStore(impl: AiModelStoreImpl): AiModelStore = impl

    @Provides
    @SingleIn(AppScope::class)
    fun aiTextEngine(
        context: Context,
        store: AiModelStoreImpl,
        installer: ModelServerInstaller,
        uiPrefs: UiPrefs,
    ): AiTextEngine = File(context.filesDir, "engine-logs").let { logs ->
        AiEngineRouter(
            store,
            LlamaCppEngine(store, installer, logs),
            if (installer.whisperSupported) WhisperCppEngine(store, installer, logs) else null,
            uiPrefs,
        )
    }

    @Provides
    @SingleIn(AppScope::class)
    fun aiTranslationRouter(engine: AiTextEngine, store: AiModelStoreImpl, uiPrefs: UiPrefs): AiTranslationRouter =
        AiTranslationRouter(GemmaTranslator(engine), store, uiPrefs)

    @Provides
    @SingleIn(AppScope::class)
    fun assistantHistoryStore(context: Context): AssistantHistoryStore =
        FileAssistantHistoryStore(File(context.filesDir, "assistant"))

    @Provides
    @SingleIn(AppScope::class)
    fun assistantDataProvider(
        nodeRepository: NodeRepository,
        radioConfigRepository: RadioConfigRepository,
        meshLogRepository: MeshLogRepository,
        packetRepository: PacketRepository,
        connection: org.meshtastic.core.repository.ConnectionStateProvider,
        locationRepository: org.meshtastic.core.repository.LocationRepository,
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
    fun assistantMemory(context: Context): AssistantMemory =
        FileAssistantMemory(File(context.filesDir, "assistant-memory"))

    @Provides
    @SingleIn(AppScope::class)
    fun assistantService(
        context: Context,
        engine: AiTextEngine,
        store: AiModelStoreImpl,
        uiPrefs: UiPrefs,
        data: AssistantDataProvider,
        knowledge: AssistantKnowledge,
        memory: AssistantMemory,
    ): AssistantService = LlamaAssistantService(
        engine,
        store,
        uiPrefs,
        data,
        memoryStore = memory,
        testReports = org.meshtastic.feature.messaging.translation.JvmAssistantTestReports(),
        knowledge = UpdatableKnowledge(knowledge, File(context.filesDir, "knowledge").absolutePath, uiPrefs),
    )

    @Provides
    @SingleIn(AppScope::class)
    fun dictationService(engine: AiTextEngine, store: AiModelStoreImpl, uiPrefs: UiPrefs): DictationService =
        ModelDictationService(engine, store, uiPrefs)

    @Provides
    @SingleIn(AppScope::class)
    fun messageTranslationService(router: AiTranslationRouter): MessageTranslationService = router

    @Provides
    @SingleIn(AppScope::class)
    fun translatorModelManager(router: AiTranslationRouter): TranslatorModelManager = router
}

/** Asystent dokumentacji bez modelu: wyszukiwanie po słowach kluczowych (wiązanie, które zginęło przy scalaniu). */
@ContributesTo(AppScope::class)
@BindingContainer
interface FdroidAiBinds {
    @Binds val KeywordFallbackAssistant.bindAiDocAssistant: AIDocAssistant
}
