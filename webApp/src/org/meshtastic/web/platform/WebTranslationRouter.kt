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
package org.meshtastic.web.platform

import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AiRole
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.feature.messaging.translation.AiTranslationRouter
import org.meshtastic.feature.messaging.translation.DownloadResult
import org.meshtastic.feature.messaging.translation.MessageTranslationService
import org.meshtastic.feature.messaging.translation.TranslationResult

/**
 * Translation in the browser: with the downloaded model when there is one, otherwise with the browser's own translator
 * ([BrowserTranslator]).
 */
class WebTranslationRouter(
    private val model: AiTranslationRouter,
    private val browser: BrowserTranslator,
    private val store: AiModelStore,
) : MessageTranslationService {
    private val chosen: MessageTranslationService
        get() {
            // A downloaded speech model cannot translate, so only the translator's models count.
            val states = store.states.value
            val ready =
                AiModels.forRole(AiRole.TRANSLATOR).any {
                    it.offeredFor(AiRole.TRANSLATOR) && states[it.id] == TranslatorModelState.Ready
                }
            return if (ready) model else browser
        }

    override suspend fun translate(text: String, targetLocale: String): TranslationResult =
        chosen.translate(text, targetLocale)

    override suspend fun translateBetween(text: String, sourceNllb: String?, targetNllb: String): TranslationResult =
        chosen.translateBetween(text, sourceNllb, targetNllb)

    override suspend fun isLanguageAvailable(locale: String): Boolean = chosen.isLanguageAvailable(locale)

    override suspend fun downloadLanguageModels(languageTags: List<String>): DownloadResult =
        chosen.downloadLanguageModels(languageTags)
}
