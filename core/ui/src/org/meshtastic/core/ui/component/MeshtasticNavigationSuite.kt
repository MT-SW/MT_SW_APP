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
@file:Suppress("ContentSlotReused", "LongMethod")

package org.meshtastic.core.ui.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuite
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldLayout
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScope
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import androidx.window.core.layout.WindowSizeClass
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.flow.Flow
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import org.meshtastic.core.model.DeviceType
import org.meshtastic.core.model.MeshActivity
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.navigation.MultiBackstack
import org.meshtastic.core.navigation.TopLevelDestination
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.ai_tab_ai
import org.meshtastic.core.resources.ai_tab_assistant
import org.meshtastic.core.resources.ic_auto_awesome
import org.meshtastic.core.resources.live_update_unread
import org.meshtastic.core.resources.node_restarting
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.navigation.icon
import org.meshtastic.core.ui.navigation.newIcon
import org.meshtastic.core.ui.theme.monochromeLayer
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.core.ui.util.AppIconBadge
import org.meshtastic.core.ui.util.LocalTvMode
import org.meshtastic.core.ui.util.MapViewReset
import org.meshtastic.core.ui.util.hideKeyboardOnTapOrScroll
import org.meshtastic.core.ui.util.label
import org.meshtastic.core.ui.viewmodel.RadioChooserViewModel
import org.meshtastic.core.ui.viewmodel.UIViewModel
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.sdk.isInProgress

/**
 * Shared adaptive navigation shell using [NavigationSuiteScaffold].
 *
 * This implementation uses the [MultiBackstack] state holder to manage independent histories for each tab, aligning
 * with Navigation 3 best practices for state preservation during tab switching.
 */
@Composable
fun MeshtasticNavigationSuite(
    multiBackstack: MultiBackstack,
    uiViewModel: UIViewModel,
    modifier: Modifier = Modifier,
    /** When set, the bottom bar has this height instead of the standard one (used on iPhone, where it is too tall). */
    barHeight: Dp? = null,
    /** Empty space under the bar (only with [barHeight]); it lifts the icons away from the rounded screen corners. */
    barBottomGap: Dp = 0.dp,
    // A host hides a tab it registers no entries for, as the web host does Map.
    visibleDestinations: List<TopLevelDestination> = TopLevelDestination.entries,
    content: @Composable () -> Unit,
) {
    val connectionState by uiViewModel.connectionState.collectAsStateWithLifecycle()
    val nodeRestartExpected by uiViewModel.nodeRestartExpected.collectAsStateWithLifecycle()
    val unreadMessageCount by uiViewModel.unreadMessageCount.collectAsStateWithLifecycle()
    // All unread messages: of the device shown and of the devices kept in the background.
    val chooserState by metroViewModel<RadioChooserViewModel>().state.collectAsStateWithLifecycle()
    AppIconBadge(unreadMessageCount + chooserState.unreadTotal)
    val selectedDevice by uiViewModel.currentDeviceAddressFlow.collectAsStateWithLifecycle()

    val floatingNavBar by uiViewModel.floatingNavBar.collectAsStateWithLifecycle()
    val translatorEnabled by uiViewModel.translatorEnabled.collectAsStateWithLifecycle()
    val assistantEnabled by uiViewModel.assistantEnabled.collectAsStateWithLifecycle()
    val showAiTab = translatorEnabled || assistantEnabled
    val shownDestinations = visibleDestinations.filter { it != TopLevelDestination.Translator || showAiTab }

    val adaptiveInfo = currentWindowAdaptiveInfoSafe()

    val currentTabRoute = multiBackstack.currentTabRoute
    val topLevelDestination = TopLevelDestination.fromNavKey(currentTabRoute)

    // The cards of each tab follow the look chosen for that part of the app (see LocalCardGroup).
    val cardGroup =
        when (topLevelDestination) {
            TopLevelDestination.Settings -> UiOptions.GROUP_SETTINGS
            TopLevelDestination.NetworkHealth -> UiOptions.GROUP_HEALTH
            TopLevelDestination.Translator -> UiOptions.GROUP_ASSISTANT
            else -> UiOptions.GROUP_CARDS
        }
    val tabContent: @Composable () -> Unit = {
        CompositionLocalProvider(LocalCardGroup provides cardGroup) { content() }
    }

    val layoutType = navigationSuiteLayoutType(adaptiveInfo)
    val showLabels = layoutType == NavigationSuiteType.NavigationRail
    val entries = shownDestinations.map { destination ->
        val isSelected = destination == topLevelDestination
        val labelRes =
            when {
                destination != TopLevelDestination.Translator -> destination.label
                translatorEnabled && assistantEnabled -> Res.string.ai_tab_ai
                assistantEnabled -> Res.string.ai_tab_assistant
                else -> destination.label
            }
        val labelText = stringResource(labelRes)
        // For screen readers: the tab's name (a visible label already says it) and what is going on in it.
        val tabSemantics =
            Modifier.navigationTabSemantics(
                name = labelRes.takeUnless { showLabels },
                state = navigationTabState(destination, connectionState, nodeRestartExpected, unreadMessageCount),
            )
        val restarting = nodeRestartExpected && connectionState != ConnectionState.Connected
        val hint =
            if (destination == TopLevelDestination.Connect) {
                connectionTooltipLabel(restarting, connectionState)
            } else {
                stringResource(destination.label)
            }
        NavEntry(
            hint = hint,
            selected = isSelected,
            onClick = {
                handleNavigation(destination, topLevelDestination, multiBackstack, uiViewModel)
            },
            icon = {
                Box(modifier = tabSemantics.monochromeLayer()) {
                    NavigationIconContent(
                        destination = destination,
                        isSelected = isSelected,
                        connectionState = connectionState,
                        nodeRestartExpected = nodeRestartExpected,
                        unreadMessageCount = unreadMessageCount,
                        selectedDevice = selectedDevice,
                        meshActivityFlow = uiViewModel.meshActivity,
                        useAiIcon = assistantEnabled,
                    )
                }
            },
            label = { NavHint(hint) { Text(labelText) } },
            labelText = labelText,
        )
    }

    // TV navigation guidance: Back from a screen's content moves focus to the active tab, and only a further Back goes
    // Home. Registered ahead of the content, so a screen's own back handling (a pop, a selection mode) comes first.
    val tvMode = LocalTvMode.current
    val activeTabFocus = remember { FocusRequester() }
    var contentHasFocus by remember { mutableStateOf(false) }
    NavigationBackHandler(
        state = rememberNavigationEventState(NavigationEventInfo.None),
        isBackEnabled = tvMode && contentHasFocus,
        onBackCompleted = { activeTabFocus.requestFocus() },
    )

    val items: NavigationSuiteScope.() -> Unit = {
        entries.forEach { entry ->
            item(
                selected = entry.selected,
                modifier = if (tvMode && entry.selected) Modifier.focusRequester(activeTabFocus) else Modifier,
                onClick = entry.onClick,
                icon = { NavHint(entry.hint) { entry.icon() } },
                label = if (showLabels) entry.label else null,
            )
        }
    }

    // A TV has no touch, so it keeps the ordinary bar, which the remote can walk.
    if (floatingNavBar && !tvMode) {
        // The floating bar: a rounded island above the screen's bottom edge, on the phone, the tablet and the computer
        // alike (see FloatingNavBarHost for its look, hiding and vibration).
        FloatingNavBarHost(
            entries = entries,
            destinationKey = topLevelDestination,
            barHeight = barHeight,
            barBottomGap = barBottomGap,
            modifier = modifier,
            content = tabContent,
        )
    } else if (barHeight != null && layoutType == NavigationSuiteType.NavigationBar) {
        Surface(
            modifier = modifier.hideKeyboardOnTapOrScroll(),
            color = NavigationSuiteScaffoldDefaults.containerColor,
            contentColor = NavigationSuiteScaffoldDefaults.contentColor,
        ) {
            NavigationSuiteScaffoldLayout(
                navigationSuite = {
                    // While the keyboard is up the bar gives way to it, so the message field is not squeezed.
                    val keyboardUp = WindowInsets.ime.getBottom(LocalDensity.current) > 0
                    if (!keyboardUp) {
                        Column(Modifier.background(NavigationBarDefaults.containerColor)) {
                            NavigationSuite(
                                modifier = Modifier.height(barHeight),
                                layoutType = layoutType,
                                content = items,
                            )
                            Spacer(Modifier.height(barBottomGap))
                        }
                    }
                },
                layoutType = layoutType,
            ) {
                Row(modifier = Modifier.onFocusChanged { contentHasFocus = it.hasFocus }) { tabContent() }
            }
        }
    } else if (layoutType == NavigationSuiteType.NavigationRail) {
        // Tablet and desktop: the side bar keeps its buttons at the bottom of the screen, and a new function is added
        // above the others, so the buttons stay within the reach of the hand.
        Surface(
            modifier = modifier.hideKeyboardOnTapOrScroll(),
            color = NavigationSuiteScaffoldDefaults.containerColor,
            contentColor = NavigationSuiteScaffoldDefaults.contentColor,
        ) {
            NavigationSuiteScaffoldLayout(
                navigationSuite = {
                    NavigationRail {
                        Spacer(Modifier.weight(1f))
                        entries.forEach { entry ->
                            NavigationRailItem(
                                selected = entry.selected,
                                modifier =
                                if (tvMode && entry.selected) Modifier.focusRequester(activeTabFocus) else Modifier,
                                onClick = entry.onClick,
                                icon = { NavHint(entry.hint) { entry.icon() } },
                                label = entry.label,
                                alwaysShowLabel = true,
                            )
                        }
                    }
                },
                layoutType = layoutType,
            ) {
                Row(modifier = Modifier.onFocusChanged { contentHasFocus = it.hasFocus }) { tabContent() }
            }
        }
    } else {
        NavigationSuiteScaffold(
            modifier = modifier.hideKeyboardOnTapOrScroll(),
            layoutType = layoutType,
            navigationSuiteItems = items,
        ) {
            Row(modifier = Modifier.onFocusChanged { contentHasFocus = it.hasFocus }) { tabContent() }
        }
    }
}

/** One button of the navigation bar (the same data feeds the bottom bar and the side bar). */
internal class NavEntry(
    val selected: Boolean,
    val onClick: () -> Unit,
    val icon: @Composable () -> Unit,
    val label: (@Composable () -> Unit)?,
    /** The name of the button as plain text (the floating bar shrinks it to fit). */
    val labelText: String,
    /** What the golden hint over the button says. */
    val hint: String,
)

/** The golden hint of a tab, shown while the pointer is over [content] (or it is held). */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun NavHint(text: String, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
        tooltip = { HintBubble(text) },
        state = rememberTooltipState(),
        modifier = modifier,
        content = content,
    )
}

/**
 * A bottom bar on compact widths and in tabletop posture, a rail everywhere else. Unlike
 * [NavigationSuiteScaffoldDefaults.calculateFromAdaptiveInfo], a compact height (a phone in landscape) keeps the rail:
 * a bottom bar there takes height the screen has least of, while the rail takes width it has spare.
 */
internal fun navigationSuiteLayoutType(adaptiveInfo: WindowAdaptiveInfo): NavigationSuiteType {
    val compactWidth =
        !adaptiveInfo.windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)
    return if (compactWidth || adaptiveInfo.windowPosture.isTabletop) {
        NavigationSuiteType.NavigationBar
    } else {
        NavigationSuiteType.NavigationRail
    }
}

private fun handleNavigation(
    destination: TopLevelDestination,
    topLevelDestination: TopLevelDestination?,
    multiBackstack: MultiBackstack,
    uiViewModel: UIViewModel,
) {
    val isRepress = destination == topLevelDestination
    if (!isRepress) {
        // Another tab opens where it was left, with its own screens and state.
        multiBackstack.navigateTopLevel(destination.route)
        return
    }
    // Pressing the button of the tab already open brings it back to its first screen.
    val wasOnRoot = multiBackstack.activeBackStack.size <= 1
    multiBackstack.navigateTopLevel(destination.route)
    val event =
        when (destination) {
            TopLevelDestination.Nodes -> ScrollToTopEvent.NodesTabPressed
            TopLevelDestination.Messages -> ScrollToTopEvent.ConversationsTabPressed
            else -> null
        }
    if (destination == TopLevelDestination.Map) MapViewReset.events.tryEmit(Unit)
    // Every other screen with a search field or a scroll position goes back to its start too.
    uiViewModel.emitTabRepress(destination, delayed = !wasOnRoot)
    if (event != null) {
        // On the list itself the screen is already there; after going back to it, it has to be built first.
        if (wasOnRoot) uiViewModel.emitScrollToTopEvent(event) else uiViewModel.emitScrollToTopEventDelayed(event)
    }
}

/** What a tab's icon shows beyond its name: the connection on Connect, the unread count on Messages. */
@Composable
internal fun navigationTabState(
    destination: TopLevelDestination,
    connectionState: ConnectionState,
    nodeRestartExpected: Boolean,
    unreadMessageCount: Int,
): String? = when {
    destination == TopLevelDestination.Connect ->
        connectionTooltipLabel(
            restarting = nodeRestartExpected && connectionState != ConnectionState.Connected,
            connectionState = connectionState,
        )

    destination == TopLevelDestination.Messages && unreadMessageCount > 0 ->
        stringResource(Res.string.live_update_unread, unreadMessageCount)

    else -> null
}

@Composable
internal fun Modifier.navigationTabSemantics(name: StringResource?, state: String?): Modifier {
    val description = name?.let { stringResource(it) }
    return semantics {
        description?.let { contentDescription = it }
        state?.let { stateDescription = it }
    }
}

/** The icon alone is silent to accessibility services: [navigationTabSemantics] on the tab speaks for it. */
@Composable
internal fun NavigationIconContent(
    destination: TopLevelDestination,
    connectionState: ConnectionState,
    unreadMessageCount: Int,
    selectedDevice: String?,
    meshActivityFlow: Flow<MeshActivity>,
    nodeRestartExpected: Boolean = false,
    useAiIcon: Boolean = false,
    isSelected: Boolean = false,
) {
    val isConnectionsRoute = destination == TopLevelDestination.Connect
    // An expected node restart (reboot-applying config save) presents as an in-progress state, not a scary
    // red disconnect: the icon borrows the Connecting treatment and the tooltip says "Restarting".
    val restarting = nodeRestartExpected && connectionState != ConnectionState.Connected
    val presentedState =
        if (restarting && !connectionState.isInProgress) ConnectionState.Connecting(attempt = 1) else connectionState

    if (isConnectionsRoute) {
        AnimatedConnectionsNavIcon(
            connectionState = presentedState,
            deviceType = DeviceType.fromAddress(selectedDevice ?: "NoDevice"),
            meshActivityFlow = meshActivityFlow,
        )
    } else {
        BadgedBox(
            badge = {
                if (destination == TopLevelDestination.Messages) {
                    var lastNonZeroCount by remember { mutableIntStateOf(unreadMessageCount) }
                    if (unreadMessageCount > 0) {
                        lastNonZeroCount = unreadMessageCount
                    }
                    val badgeMotion = rememberMotionMillis() > 0
                    AnimatedVisibility(
                        visible = unreadMessageCount > 0,
                        enter = if (badgeMotion) scaleIn(motionSpec()) + fadeIn(motionSpec()) else EnterTransition.None,
                        exit =
                        if (badgeMotion) {
                            scaleOut(motionSpec()) + fadeOut(motionSpec())
                        } else {
                            ExitTransition.None
                        },
                    ) {
                        UnreadBadge(count = lastNonZeroCount)
                    }
                }
            },
        ) {
            val newIcons = rememberUiOptions().flag(UiOptions.NAV_ICONS)
            Crossfade(isSelected, animationSpec = motionSpec(), label = "BottomBarIcon") { isSelectedState ->
                Icon(
                    imageVector =
                    vectorResource(
                        when {
                            destination == TopLevelDestination.Translator && useAiIcon ->
                                Res.drawable.ic_auto_awesome

                            newIcons -> destination.newIcon(isSelectedState) ?: destination.icon

                            else -> destination.icon
                        },
                    ),
                    contentDescription = null,
                    tint = if (isSelectedState) colorScheme.primary else LocalContentColor.current,
                )
            }
        }
    }
}

@Composable
private fun connectionTooltipLabel(restarting: Boolean, connectionState: ConnectionState): String = when {
    restarting -> stringResource(Res.string.node_restarting)
    else -> stringResource(connectionState.label)
}
