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
package org.meshtastic.feature.messaging.translation

import org.meshtastic.core.common.util.currentLocaleTag
import kotlin.concurrent.Volatile

/**
 * The language dictation is expected in. With a fixed language Whisper skips the pass that first guesses the language
 * (a whole extra run of the model), which makes short dictations clearly faster. "auto" lets Whisper guess.
 */
object DictationLanguage {
    @Volatile var hint: String = "auto"

    private val SUPPORTED =
        setOf(
            "pl",
            "en",
            "de",
            "fr",
            "es",
            "it",
            "cs",
            "sk",
            "uk",
            "ru",
            "nl",
            "pt",
            "sv",
            "no",
            "da",
            "fi",
            "hu",
            "ro",
            "bg",
            "hr",
            "sl",
            "lt",
            "lv",
            "et",
            "tr",
        )

    /** The language of the app's interface when Whisper knows it, otherwise "auto". */
    fun ofApp(): String =
        currentLocaleTag().substringBefore('-').substringBefore('_').lowercase().takeIf { it in SUPPORTED } ?: "auto"
}
