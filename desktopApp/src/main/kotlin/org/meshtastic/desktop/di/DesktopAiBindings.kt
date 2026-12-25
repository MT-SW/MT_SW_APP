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
@file:Suppress("TooManyFunctions", "InjectDispatcher")

package org.meshtastic.desktop.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.combine
import org.meshtastic.core.common.AppDataRoot
import org.meshtastic.core.repository.AiEngine
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiModels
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
import org.meshtastic.feature.messaging.translation.StorageScheduler
import org.meshtastic.feature.messaging.translation.UpdatableKnowledge
import org.meshtastic.feature.messaging.translation.WhisperCppEngine
import java.io.File

/** Keyword-only fallback AI assistant and no-op translators for Desktop (no on-device model). */
@ContributesTo(AppScope::class)
@BindingContainer
object DesktopAiBindings {

    @Provides
    @SingleIn(AppScope::class)
    fun provideDocTranslationService(): DocTranslationService = NoOpDocTranslator()

    @Provides
    @SingleIn(AppScope::class)
    fun discoverySummaryAiProvider(fallback: AlgorithmicSummaryProvider): DiscoverySummaryAiProvider = fallback

    /**
     * The whole data folder (database, settings, logs, maps, models, engine programs) is the one a person chose
     * (default: ~/.meshtastic); a change is made at the next start by [AppDataRoot].
     */
    @Provides
    @SingleIn(AppScope::class)
    fun aiStorageLocation(): AiStorageLocation = AiStorageLocation(
        settingsDir = AppDataRoot.defaultDir,
        // MT_SW: the models and engines are shared by all windows, in the main profile's folder.
        defaultBase = AppDataRoot.mainDir,
        withEngines = true,
        askOnFirstRun = AppDataRoot.canChange,
        scheduler =
        object : StorageScheduler {
            override val root: File
                get() = AppDataRoot.mainDir

            override fun schedule(target: File): String? = AppDataRoot.schedule(target)

            override fun pending(): File? = AppDataRoot.pendingTarget()

            override fun usedMb(): Long = AppDataRoot.usedMb()

            override val canChange: Boolean
                get() = AppDataRoot.canChange

            override fun lastError(): String? = AppDataRoot.lastMoveError()
        },
        folderPicker = {
            kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
                runCatching {
                    val chooser =
                        javax.swing.JFileChooser().apply {
                            dialogTitle = "MT_SW"
                            fileSelectionMode = javax.swing.JFileChooser.DIRECTORIES_ONLY
                        }
                    if (chooser.showOpenDialog(null) == javax.swing.JFileChooser.APPROVE_OPTION) {
                        chooser.selectedFile.path
                    } else {
                        null
                    }
                }
                    .getOrNull()
            }
        },
    )

    @Provides
    @SingleIn(AppScope::class)
    fun modelServerInstaller(location: AiStorageLocation): ModelServerInstaller =
        ModelServerInstaller(location.enginesDir)

    @Provides
    @SingleIn(AppScope::class)
    fun aiModelStoreImpl(
        location: AiStorageLocation,
        installer: ModelServerInstaller,
        uiPrefs: UiPrefs,
    ): AiModelStoreImpl {
        AiModels.platform = AiPlatform.DESKTOP
        AiModels.unavailableEngines = buildSet {
            if (!installer.whisperSupported) add(AiEngine.WHISPER_CPP)
            if (!installer.llamaSupported) add(AiEngine.LLAMA_CPP)
        }
        val chosen =
            combine(uiPrefs.assistantModelId, uiPrefs.translatorModelId, uiPrefs.dictationModelId) { a, t, d ->
                setOf(a, t, d) - ""
            }
        return AiModelStoreImpl(location.modelsDir, installer, location, chosen)
    }

    @Provides
    @SingleIn(AppScope::class)
    fun aiModelStore(impl: AiModelStoreImpl): AiModelStore = impl

    @Provides
    @SingleIn(AppScope::class)
    fun aiTextEngine(store: AiModelStoreImpl, installer: ModelServerInstaller, uiPrefs: UiPrefs): AiTextEngine {
        val logs = File(AppDataRoot.dir, "engine-logs")
        val whisper = if (installer.whisperSupported) WhisperCppEngine(store, installer, logs) else null
        return AiEngineRouter(store, LlamaCppEngine(store, installer, logs), whisper, uiPrefs)
    }

    @Provides
    @SingleIn(AppScope::class)
    fun aiTranslationRouter(engine: AiTextEngine, store: AiModelStoreImpl, uiPrefs: UiPrefs): AiTranslationRouter =
        AiTranslationRouter(GemmaTranslator(engine), store, uiPrefs)

    @Provides
    @SingleIn(AppScope::class)
    fun assistantHistoryStore(): AssistantHistoryStore = FileAssistantHistoryStore(File(AppDataRoot.dir, "assistant"))

    @Provides
    @SingleIn(AppScope::class)
    fun assistantDataProvider(
        nodeRepository: NodeRepository,
        radioConfigRepository: RadioConfigRepository,
        meshLogRepository: MeshLogRepository,
        packetRepository: PacketRepository,
        connection: org.meshtastic.core.repository.ConnectionStateProvider,
        uiPrefs: UiPrefs,
    ): AssistantDataProvider = AssistantDataProvider(
        nodeRepository,
        radioConfigRepository,
        meshLogRepository,
        packetRepository,
        connection,
        null,
    ) {
        uiPrefs.currentInverted.value
    }

    @Provides
    @SingleIn(AppScope::class)
    fun assistantMemory(): AssistantMemory = FileAssistantMemory(File(AppDataRoot.dir, "assistant-memory"))

    @Provides
    @SingleIn(AppScope::class)
    fun assistantService(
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
        knowledge = UpdatableKnowledge(knowledge, File(AppDataRoot.dir, "knowledge").absolutePath, uiPrefs),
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
interface DesktopAiBinds {
    @Binds val KeywordFallbackAssistant.bindAiDocAssistant: AIDocAssistant
}
