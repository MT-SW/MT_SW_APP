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
package org.meshtastic.core.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import co.touchlab.kermit.Logger
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.okay
import org.meshtastic.core.resources.translation_notice_body
import org.meshtastic.core.resources.translation_notice_report
import org.meshtastic.core.resources.translation_notice_title
import org.meshtastic.core.ui.viewmodel.UIViewModel

/**
 * Languages the app is translated into, other than English and Polish ("iw" is the old code of Hebrew). A device in any
 * other language sees the app in English, so it gets no notice.
 */
private val MACHINE_TRANSLATED =
    ("ar be bg ca cs de el es et fi fr ga gl he iw hr ht hu is it ja ko lt nb nl pt ro ru sk sl sq sr sv tr " + "uk zh")
        .split(" ")
        .toSet()

/** The bare language of a tag such as "zh-CN" or "b+sr+Latn" ("iw" is the old code of Hebrew). */
internal fun noticeLanguage(tag: String): String =
    tag.removePrefix("b+").split('-', '+', '_').first().lowercase().let { if (it == "iw") "he" else it }

internal fun needsTranslationNotice(language: String): Boolean = language.lowercase() in MACHINE_TRANSLATED

/**
 * Shows, after every change of the language to one of these, that the language in use was largely translated by a
 * machine. It reaches a new installation (after the introduction), a person who updates and a person who switches the
 * language again. Returns true while it is on screen or may still come, so other start-up windows wait.
 */
@Composable
internal fun translationNoticeBlocks(uiViewModel: UIViewModel): Boolean {
    val chosen by uiViewModel.chosenLanguage.collectAsStateWithLifecycle()
    val language = noticeLanguage(chosen.ifEmpty { Locale.current.toLanguageTag() })
    val lastLanguage by uiViewModel.translationNoticeLanguage.collectAsStateWithLifecycle()
    if (!needsTranslationNotice(language)) {
        // A language without the notice is remembered too, so coming back to a machine translated one shows it again.
        LaunchedEffect(language, lastLanguage) {
            if (lastLanguage != null && lastLanguage != language) uiViewModel.onTranslationNoticeLanguage(language)
        }
        return false
    }
    // Null while the saved language is still being read; the notice comes after every change of the language.
    val shown: Boolean? = lastLanguage?.let { it == language }
    val introDone by uiViewModel.appIntroCompleted.collectAsStateWithLifecycle()
    var reporting by rememberSaveable { mutableStateOf(false) }
    if (reporting) ReportIssuesDialog(onDismiss = { reporting = false })
    val visible = shown == false && introDone
    if (visible) {
        DisposableEffect(Unit) {
            Logger.withTag("TranslationNotice").i { "Shown for language $language" }
            onDispose {}
        }
        // A window of our own style; it closes only with one of its two buttons.
        InfoWindow(title = stringResource(Res.string.translation_notice_title), onDismiss = {}, closeCross = false) {
            Text(text = stringResource(Res.string.translation_notice_body), style = MaterialTheme.typography.bodyMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
            ) {
                OutlinedButton(
                    onClick = {
                        Logger.withTag("TranslationNotice").i { "Report chosen" }
                        reporting = true
                        uiViewModel.onTranslationNoticeLanguage(language)
                    },
                ) {
                    Text(stringResource(Res.string.translation_notice_report))
                }
                Button(
                    onClick = {
                        Logger.withTag("TranslationNotice").i { "Closed" }
                        uiViewModel.onTranslationNoticeLanguage(language)
                    },
                ) {
                    Text(stringResource(Res.string.okay))
                }
            }
        }
    }
    return shown != true || reporting
}
