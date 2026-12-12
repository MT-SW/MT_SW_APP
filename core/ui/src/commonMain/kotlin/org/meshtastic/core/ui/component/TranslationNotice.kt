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

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.intl.Locale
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

internal fun needsTranslationNotice(language: String): Boolean = language.lowercase() in MACHINE_TRANSLATED

/**
 * Shows, once per installation, that the language in use was largely translated by a machine. It reaches both a new
 * installation (after the introduction) and a person who updates. Returns true while it is on screen or may still come,
 * so other start-up windows wait.
 */
@Composable
internal fun translationNoticeBlocks(uiViewModel: UIViewModel): Boolean {
    val language = Locale.current.language
    if (!needsTranslationNotice(language)) return false
    val shown by uiViewModel.translationNoticeShown.collectAsStateWithLifecycle()
    val introDone by uiViewModel.appIntroCompleted.collectAsStateWithLifecycle()
    var reporting by rememberSaveable { mutableStateOf(false) }
    if (reporting) ReportIssuesDialog(onDismiss = { reporting = false })
    val visible = shown == false && introDone
    if (visible) {
        DisposableEffect(Unit) {
            Logger.withTag("TranslationNotice").i { "Shown for language $language" }
            onDispose {}
        }
        MeshtasticDialog(
            title = stringResource(Res.string.translation_notice_title),
            text = {
                Column(modifier = Modifier.verticalScrollWithBar(rememberScrollState())) {
                    Text(
                        text = stringResource(Res.string.translation_notice_body),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            },
            confirmText = stringResource(Res.string.okay),
            onConfirm = {
                Logger.withTag("TranslationNotice").i { "Closed" }
                uiViewModel.onTranslationNoticeShown()
            },
            dismissText = stringResource(Res.string.translation_notice_report),
            onDismiss = {
                Logger.withTag("TranslationNotice").i { "Report chosen" }
                reporting = true
                uiViewModel.onTranslationNoticeShown()
            },
            dismissable = false,
        )
    }
    return shown != true || reporting
}
