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
@file:OptIn(ExperimentalForeignApi::class)

package org.meshtastic.ios

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import co.touchlab.kermit.Logger
import kotlinx.cinterop.ExperimentalForeignApi
import org.meshtastic.core.repository.UiPrefs
import platform.Foundation.NSLocale
import platform.Foundation.NSUserDefaults
import platform.Foundation.preferredLanguages

private const val APPLE_LANGUAGES_KEY = "AppleLanguages"

/** The language tag the iPhone expects for the tags of the picker (Chinese is told apart by script there). */
internal fun iosLanguageTag(tag: String): String = when (tag) {
    "zh-CN" -> "zh-Hans-CN"
    "zh-TW" -> "zh-Hant-TW"
    else -> tag
}

/**
 * Applies the language chosen in the app settings. The iPhone keeps the language of an app in "AppleLanguages", so the
 * choice is written there (an empty choice means the language of the phone again). It is certain to be in force after
 * the next start of the app; where the running screen does not follow at once, restarting the app is enough.
 */
@Composable
internal fun IosLanguageSync(uiPrefs: UiPrefs) {
    val tag by uiPrefs.locale.collectAsState(initial = "")
    val log = remember { Logger.withTag("IosLanguage") }
    LaunchedEffect(tag) {
        val defaults = NSUserDefaults.standardUserDefaults
        if (tag.isEmpty()) {
            defaults.removeObjectForKey(APPLE_LANGUAGES_KEY)
        } else {
            defaults.setObject(listOf(iosLanguageTag(tag)), forKey = APPLE_LANGUAGES_KEY)
        }
        defaults.synchronize()
        val reported = NSLocale.preferredLanguages.firstOrNull()
        log.i { "Language of the app: '${tag.ifEmpty { "system" }}', the phone now reports $reported" }
    }
}
