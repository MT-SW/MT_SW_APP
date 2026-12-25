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

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.util.LocalSnackbarManager
import org.meshtastic.core.ui.util.SnackbarManager

/** MT_SW: how much of the foot of the window the bottom tabs take, told by the bar to the message bar above it. */
internal val LocalBottomBarSpace = staticCompositionLocalOf<MutableState<Dp>?> { null }

/**
 * Shared composable that observes [SnackbarManager.events] and provides a global [SnackbarHostState].
 *
 * It renders an [AnimatedSnackbarHost] using the provided [hostModifier] over the provided [content], and provides
 * [LocalSnackbarManager] to it.
 */
@Composable
fun MeshtasticSnackbarProvider(
    snackbarManager: SnackbarManager,
    modifier: Modifier = Modifier,
    hostModifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(snackbarManager) {
        snackbarManager.events.collect { event ->
            val result =
                snackbarHostState.showSnackbar(
                    message = event.message,
                    actionLabel = event.actionLabel,
                    withDismissAction = event.withDismissAction,
                    duration = event.duration,
                )
            if (result == SnackbarResult.ActionPerformed) {
                event.onAction?.invoke()
            }
        }
    }

    val barSpace = remember { mutableStateOf(0.dp) }
    Box(modifier = modifier.fillMaxSize()) {
        CompositionLocalProvider(
            LocalSnackbarManager provides snackbarManager,
            LocalBottomBarSpace provides barSpace,
            content = content,
        )
        AnimatedSnackbarHost(
            hostState = snackbarHostState,
            // Above the bottom tabs, so they stay usable while a message shows.
            modifier =
            Modifier.align(Alignment.BottomCenter)
                .safeDrawingPadding()
                .padding(bottom = barSpace.value)
                .then(hostModifier),
        )
    }
}

/**
 * MT_SW: our message bar slides up from the bottom and slides back down. The host of the Material library only fades it
 * for a moment, which looked like the bar appearing and vanishing at once. The times it stays are the library's.
 */
@Composable
fun AnimatedSnackbarHost(hostState: SnackbarHostState, modifier: Modifier = Modifier) {
    val current = hostState.currentSnackbarData
    val accessibility = LocalAccessibilityManager.current
    LaunchedEffect(current) {
        if (current == null) return@LaunchedEffect
        val hasAction = current.visuals.actionLabel != null
        val millis =
            when (current.visuals.duration) {
                SnackbarDuration.Short -> SHORT_MS
                SnackbarDuration.Long -> LONG_MS
                SnackbarDuration.Indefinite -> Long.MAX_VALUE
            }
        delay(
            accessibility?.calculateRecommendedTimeoutMillis(
                originalTimeoutMillis = millis,
                containsIcons = true,
                containsText = true,
                containsControls = hasAction,
            ) ?: millis,
        )
        current.dismiss()
    }
    val enterMs = rememberMotionMillis(ENTER_BAR_MS, UiOptions.POP_MOTION_SCALE)
    val exitMs = rememberMotionMillis(EXIT_BAR_MS, UiOptions.POP_MOTION_SCALE)
    AnimatedContent(
        targetState = current,
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.BottomCenter,
        transitionSpec = {
            (slideInVertically(tween(enterMs)) { it } + fadeIn(tween(enterMs)))
                .togetherWith(slideOutVertically(tween(exitMs)) { it } + fadeOut(tween(exitMs)))
                .using(SizeTransform(clip = false))
        },
        label = "snackbar",
    ) { data ->
        if (data == null) {
            Box(Modifier.fillMaxWidth())
        } else {
            StyledSnackbar(data, Modifier.semantics { liveRegion = LiveRegionMode.Polite })
        }
    }
}

private const val SHORT_MS = 4_000L
private const val LONG_MS = 10_000L
private const val ENTER_BAR_MS = 300
private const val EXIT_BAR_MS = 260
