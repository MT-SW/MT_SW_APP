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
package org.meshtastic.feature.messaging

import dev.mokkery.MockMode
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.mock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.common.di.AppGraphHolder
import org.meshtastic.core.repository.SenderMutePrefs
import org.meshtastic.core.repository.TranslatorModelManager
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.core.testing.prefs.FakeUiPrefs
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.feature.messaging.translation.DictationService
import org.meshtastic.feature.messaging.translation.MessageTranslationService

/** A dictation service that is never available, so the screens under test show no microphone. */
private class UnavailableDictationService : DictationService {
    override val available: StateFlow<Boolean> = MutableStateFlow(false)
    override val translatorAvailable: StateFlow<Boolean> = MutableStateFlow(false)

    override suspend fun transcribe(wav: ByteArray, translator: Boolean): String = ""
}

/**
 * Podstawia zwykłe atrapy tego, co biorą ekrany wiadomości z grafu, żeby ekran dało się pokazać w teście Compose bez
 * całej aplikacji. Użyj razem z [stopMessagingTestKoin] po teście.
 */
internal fun startMessagingTestKoin() {
    AppGraphHolder.clearTestOverrides()
    val accessors = mock<FeatureMessagingCommonMainMtswAccessors>(MockMode.autofill)
    every { accessors.uiPrefs } returns FakeUiPrefs()
    every { accessors.dictationService } returns UnavailableDictationService()
    every { accessors.senderMutePrefs } returns mock<SenderMutePrefs>(MockMode.autofill)
    every { accessors.translatorModelManager } returns
        mock<TranslatorModelManager>(MockMode.autofill).also {
            every { it.state } returns MutableStateFlow(TranslatorModelState.NotDownloaded)
        }
    every { accessors.messageTranslationService } returns mock<MessageTranslationService>(MockMode.autofill)
    AppGraphHolder.setTestOverride(FeatureMessagingCommonMainMtswAccessors::class, accessors)
}

/** Czyści atrapy podstawione przez [startMessagingTestKoin]. */
internal fun stopMessagingTestKoin() = AppGraphHolder.clearTestOverrides()
