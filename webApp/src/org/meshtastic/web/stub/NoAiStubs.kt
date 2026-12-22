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
package org.meshtastic.web.stub

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import okio.BufferedSink
import org.meshtastic.core.repository.AiEngine
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AssistantMemory
import org.meshtastic.core.repository.FolderService
import org.meshtastic.core.repository.MemoryNote
import org.meshtastic.core.repository.TranslatorModelManager
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.feature.messaging.translation.AssistantHistoryStore
import org.meshtastic.feature.messaging.translation.AssistantService
import org.meshtastic.feature.messaging.translation.AssistantTurn
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.feature.messaging.translation.StoredChat

private const val NO_MODELS = "On-device models are not available in the browser"

class NoAiModelStore : AiModelStore {
    init {
        AiModels.unavailableEngines = AiEngine.entries.toSet()
    }

    override val states: StateFlow<Map<String, TranslatorModelState>> = MutableStateFlow(emptyMap())

    override suspend fun download(id: String) = Unit

    override fun cancelDownload(id: String) = Unit

    override suspend fun delete(id: String) = Unit
}

class NoAssistantMemory : AssistantMemory {
    override val notes: StateFlow<List<MemoryNote>> = MutableStateFlow(emptyList())

    override fun save(name: String, text: String) = Unit

    override fun delete(name: String) = Unit

    override fun clearLearned() = Unit

    override fun promptText(maxChars: Int): String = ""
}

class NoAssistantService : AssistantService {
    override val ready: StateFlow<Boolean> = MutableStateFlow(false)

    override suspend fun reply(history: List<AssistantTurn>, onPiece: (String) -> Unit): String = error(NO_MODELS)

    override val polishApp: Boolean = false

    override fun placeInAppLanguage(backend: String): String = backend
}

/** Nothing is ever answered, so the conversations only need to live as long as the page. */
class SessionAssistantHistoryStore : AssistantHistoryStore {
    private val chats = mutableMapOf<String, StoredChat>()

    override suspend fun list(): List<StoredChat> = chats.values.sortedByDescending { it.updatedAt }

    override suspend fun save(chat: StoredChat) {
        chats[chat.id] = chat
    }

    override suspend fun delete(id: String) {
        chats.remove(id)
    }
}

class NoDictationService : DictationService {
    override val available: StateFlow<Boolean> = MutableStateFlow(false)
    override val translatorAvailable: StateFlow<Boolean> = MutableStateFlow(false)

    override suspend fun transcribe(wav: ByteArray, translator: Boolean): String = ""
}

class NoTranslatorModelManager : TranslatorModelManager {
    override val state: StateFlow<TranslatorModelState> = MutableStateFlow(TranslatorModelState.NotDownloaded)
    override val approximateSizeMb: Int = 0
    override val approximateRamMb: Int = 0

    override suspend fun download() = Unit

    override fun cancelDownload() = Unit

    override suspend fun deleteModel() = Unit
}

/** A page cannot write into a folder on its own, so archiving to a folder reports that it failed. */
class NoFolderService : FolderService {
    override suspend fun writeFile(folder: String, name: String, block: suspend (BufferedSink) -> Unit): Boolean = false

    override suspend fun readFiles(folder: String, suffixes: List<String>): List<Pair<String, ByteArray>> = emptyList()
}
