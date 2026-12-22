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
@file:Suppress("UnusedParameter") // read by name inside the js() bodies

package org.meshtastic.web.platform

import co.touchlab.kermit.Logger
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.feature.messaging.translation.DownloadResult
import org.meshtastic.feature.messaging.translation.MessageTranslationService
import org.meshtastic.feature.messaging.translation.TranslationResult
import org.meshtastic.feature.messaging.translation.TranslatorLanguages
import kotlin.js.Promise

private const val PACK_SIZE_MB = 30

/**
 * Translation with the browser's own on-device `Translator` and `LanguageDetector` (Chrome 138+ on a computer). The
 * text never leaves the browser. Elsewhere every call answers "unavailable", which hides the translate action.
 */
class BrowserTranslator : MessageTranslationService {
    override suspend fun translate(text: String, targetLocale: String): TranslationResult =
        run(text, source = null, target = targetLocale.substringBefore('-').substringBefore('_'))

    override suspend fun translateBetween(text: String, sourceNllb: String?, targetNllb: String): TranslationResult {
        val target = TranslatorLanguages.fromNllb(targetNllb)?.iso ?: return TranslationResult.Unavailable
        return run(text, sourceNllb?.let { TranslatorLanguages.fromNllb(it)?.iso }, target)
    }

    @Suppress("TooGenericExceptionCaught", "ReturnCount")
    private suspend fun run(text: String, source: String?, target: String): TranslationResult {
        if (!hasTranslator()) return TranslationResult.Unavailable
        return try {
            val from =
                source
                    ?: detect(text).awaitOrThrowException<JsString>().toString().takeIf { it.isNotEmpty() }
                    ?: return TranslationResult.Unavailable
            if (from == target) return TranslationResult.NotRequired
            when (availability(from, target).awaitOrThrowException<JsString>().toString()) {
                "available" ->
                    TranslationResult.Success(
                        translateText(from, target, text).awaitOrThrowException<JsString>().toString(),
                    )

                "downloadable",
                "downloading",
                -> TranslationResult.ModelDownloadRequired(listOf(from, target), PACK_SIZE_MB)

                else -> TranslationResult.Unavailable
            }
        } catch (e: Exception) {
            Logger.w { "Browser translation failed: ${e::class.simpleName}" }
            TranslationResult.Unavailable
        }
    }

    override suspend fun isLanguageAvailable(locale: String): Boolean = hasTranslator()

    /** [languageTags] is the source and target pair [translate] asked for. */
    @Suppress("TooGenericExceptionCaught")
    override suspend fun downloadLanguageModels(languageTags: List<String>): DownloadResult {
        if (!hasTranslator() || languageTags.size < 2) return DownloadResult.Failed("unavailable")
        return try {
            downloadPair(languageTags[0], languageTags[1]).awaitOrThrowException<JsAny?>()
            DownloadResult.Success
        } catch (e: Exception) {
            DownloadResult.Failed(e::class.simpleName.orEmpty())
        }
    }
}

private fun hasTranslator(): Boolean = js("'Translator' in self && 'LanguageDetector' in self")

private fun detect(text: String): Promise<JsString> = js(
    """LanguageDetector.create().then((d) => d.detect(text))
        .then((r) => (r[0] && r[0].detectedLanguage !== 'und') ? r[0].detectedLanguage : '')""",
)

private fun availability(from: String, to: String): Promise<JsString> =
    js("Translator.availability({ sourceLanguage: from, targetLanguage: to })")

private fun translateText(from: String, to: String, text: String): Promise<JsString> =
    js("Translator.create({ sourceLanguage: from, targetLanguage: to }).then((t) => t.translate(text))")

private fun downloadPair(from: String, to: String): Promise<JsAny?> =
    js("Translator.create({ sourceLanguage: from, targetLanguage: to }).then(() => null)")
