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
package org.meshtastic.feature.docs.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.UriHandler
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import com.mikepenz.markdown.compose.components.markdownComponents
import com.mikepenz.markdown.compose.elements.MarkdownTable
import com.mikepenz.markdown.compose.elements.MarkdownTableHeader
import com.mikepenz.markdown.compose.elements.MarkdownTableRow
import com.mikepenz.markdown.m3.Markdown
import com.mikepenz.markdown.m3.markdownTypography
import com.mikepenz.markdown.model.markdownDimens
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.doc_auto_translated
import org.meshtastic.core.resources.doc_community_translated
import org.meshtastic.core.resources.doc_no_content
import org.meshtastic.core.resources.doc_page_not_found
import org.meshtastic.core.resources.doc_page_not_found_detail
import org.meshtastic.core.resources.documentation
import org.meshtastic.core.resources.navigate_back
import org.meshtastic.core.ui.component.ExpandMotion
import org.meshtastic.core.ui.component.FadeMotion
import org.meshtastic.core.ui.component.FloatingBarUnderlap
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.SosBarAction
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.fabPosition
import org.meshtastic.core.ui.component.floatingBarEndPadding
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.icon.ArrowBack
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.feature.docs.model.AIDocAssistantSessionState
import org.meshtastic.feature.docs.model.DocPageContent
import org.meshtastic.feature.docs.model.ModelReadiness
import org.meshtastic.feature.docs.model.TranslationSource

private const val TEXT_SCALE_DEFAULT = 1.0f
private const val TEXT_SCALE_MIN = 0.6f
private const val TEXT_SCALE_MAX = 1.6f
private const val TEXT_SCALE_STEP = 0.1f

/** Text scale of the help pages; kept for as long as the app runs, so every page opens with the same size. */
private object DocsTextScale {
    var value by mutableFloatStateOf(TEXT_SCALE_DEFAULT)
}

private fun TextStyle.scaled(factor: Float): TextStyle = copy(
    fontSize = if (fontSize.isSpecified) fontSize * factor else fontSize,
    lineHeight = if (lineHeight.isSpecified) lineHeight * factor else lineHeight,
)

/** Markdown typography with smaller headings than the Material defaults, multiplied by the user's text scale. */
@Composable
private fun docsTypography(scale: Float) = MaterialTheme.typography.let { t ->
    val mono = FontFamily.Monospace
    markdownTypography(
        h1 = t.headlineMedium.scaled(scale),
        h2 = t.headlineSmall.scaled(scale),
        h3 = t.titleLarge.scaled(scale),
        h4 = t.titleMedium.scaled(scale),
        h5 = t.titleSmall.scaled(scale),
        h6 = t.labelLarge.scaled(scale),
        text = t.bodyMedium.scaled(scale),
        paragraph = t.bodyMedium.scaled(scale),
        code = t.bodySmall.copy(fontFamily = mono).scaled(scale),
        inlineCode = t.bodyMedium.copy(fontFamily = mono).scaled(scale),
    )
}

/** Routes a page ID to the appropriate page renderer surface. */
@Suppress("LongMethod", "LongParameterList")
@Composable
fun DocsPageRouteScreen(
    pageId: String,
    content: DocPageContent?,
    isLoading: Boolean,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    translationSource: TranslationSource = TranslationSource.UNTRANSLATED,
    isNonEnglish: Boolean = false,
    isAiSupported: Boolean = false,
    modelReadiness: ModelReadiness = ModelReadiness.Checking,
    showChirpy: Boolean = false,
    chirpyState: AIDocAssistantSessionState = AIDocAssistantSessionState(),
    onChirpyToggle: () -> Unit = {},
    onChirpyDismiss: () -> Unit = {},
    onChirpyDraftChange: (String) -> Unit = {},
    onChirpySubmit: () -> Unit = {},
    onChirpyNavigateToPage: (String) -> Unit = {},
    onNavigateToPage: (String) -> Unit = {},
) {
    FloatingBarUnderlap()
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = content?.page?.title ?: stringResource(Res.string.documentation),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        val translationLabel =
                            when (translationSource) {
                                TranslationSource.ML_KIT -> Res.string.doc_auto_translated
                                TranslationSource.BUNDLED -> Res.string.doc_community_translated
                                TranslationSource.UNTRANSLATED -> null
                            }
                        ExpandMotion(
                            value = translationLabel?.takeIf { isNonEnglish && !isLoading && content != null },
                        ) { label ->
                            Text(
                                text = stringResource(label),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                },
                actions = {
                    SosBarAction()
                    TextButton(
                        onClick = {
                            DocsTextScale.value = (DocsTextScale.value - TEXT_SCALE_STEP).coerceAtLeast(TEXT_SCALE_MIN)
                        },
                    ) {
                        Text("A−")
                    }
                    TextButton(
                        onClick = {
                            DocsTextScale.value = (DocsTextScale.value + TEXT_SCALE_STEP).coerceAtMost(TEXT_SCALE_MAX)
                        },
                    ) {
                        Text("A+")
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = MeshtasticIcons.ArrowBack,
                            contentDescription = stringResource(Res.string.navigate_back),
                        )
                    }
                },
            )
        },
        floatingActionButtonPosition = fabPosition(),
        floatingActionButton = {
            FadeMotion(visible = isAiSupported) {
                ChirpyFab(modelReadiness = modelReadiness, onClick = onChirpyToggle)
            }
        },
        modifier = modifier,
    ) { innerPadding ->
        SwapMotion(
            isLoading to content,
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentKey = { it.first to (it.second == null) },
        ) { (loading, page) ->
            Column(modifier = Modifier.fillMaxSize()) {
                when {
                    loading -> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            ProgressSpinner()
                        }
                    }

                    page == null -> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = stringResource(Res.string.doc_page_not_found, pageId),
                                style = MaterialTheme.typography.bodyLarge,
                            )
                            Text(
                                text = stringResource(Res.string.doc_page_not_found_detail),
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 8.dp),
                            )
                        }
                    }

                    else -> {
                        val markdownText = page.markdown ?: stringResource(Res.string.doc_no_content)
                        val platformUriHandler = LocalUriHandler.current
                        val docsUriHandler =
                            remember(platformUriHandler) {
                                DocsLinkUriHandler(onNavigateToPage = onNavigateToPage, fallback = platformUriHandler)
                            }
                        CompositionLocalProvider(LocalUriHandler provides docsUriHandler) {
                            Markdown(
                                content = markdownText,
                                imageTransformer = ComposeResourceImageTransformer(),
                                typography = docsTypography(DocsTextScale.value),
                                dimens = markdownDimens(tableCellWidth = 108.dp),
                                components =
                                markdownComponents(
                                    table = {
                                        MarkdownTable(
                                            content = it.content,
                                            node = it.node,
                                            style = it.typography.text,
                                            headerBlock = { c, h, tw, s ->
                                                MarkdownTableHeader(
                                                    content = c,
                                                    header = h,
                                                    tableWidth = tw,
                                                    style = s,
                                                    maxLines = Int.MAX_VALUE,
                                                    overflow = TextOverflow.Clip,
                                                )
                                            },
                                            rowBlock = { c, r, tw, s ->
                                                MarkdownTableRow(
                                                    content = c,
                                                    header = r,
                                                    tableWidth = tw,
                                                    style = s,
                                                    maxLines = Int.MAX_VALUE,
                                                    overflow = TextOverflow.Clip,
                                                )
                                            },
                                        )
                                    },
                                ),
                                modifier =
                                Modifier.fillMaxSize()
                                    .verticalScrollWithBar(rememberScrollState(), sideMargin = 16.dp)
                                    .padding(16.dp)
                                    .floatingBarEndPadding(),
                            )
                        }
                    }
                }
            }
        }

        if (showChirpy) {
            ChirpyAssistantSheet(
                state = chirpyState,
                modelReadiness = modelReadiness,
                onDraftChange = onChirpyDraftChange,
                onSubmit = onChirpySubmit,
                onDismiss = onChirpyDismiss,
                onNavigateToPage = onChirpyNavigateToPage,
            )
        }
    }
}

/**
 * Custom [UriHandler] that intercepts relative doc links and navigates in-app.
 *
 * Relative links like `connections`, `../developer/architecture`, or anchor-only `#section` are resolved to a page ID
 * and dispatched via [onNavigateToPage]. External `http(s)://` URLs are forwarded to the [fallback] platform handler.
 */
internal class DocsLinkUriHandler(private val onNavigateToPage: (String) -> Unit, private val fallback: UriHandler) :
    UriHandler {
    override fun openUri(uri: String) {
        if (uri.startsWith("http://") || uri.startsWith("https://")) {
            fallback.openUri(uri)
            return
        }
        // Anchor-only links (e.g. "#permissions") — ignore, stay on current page
        if (uri.startsWith("#")) return

        // Resolve relative path to a page ID:
        //   "connections"                    -> "connections"
        //   "../developer/architecture"      -> "architecture"
        //   "mqtt.html"                      -> "mqtt"
        val cleaned =
            uri.substringBefore('#') // strip anchor
                .substringAfterLast('/') // take filename segment
                .removeSuffix(".html") // strip .html if present
                .removeSuffix(".md") // strip .md if present

        if (cleaned.isNotBlank()) {
            onNavigateToPage(cleaned)
        }
    }
}
