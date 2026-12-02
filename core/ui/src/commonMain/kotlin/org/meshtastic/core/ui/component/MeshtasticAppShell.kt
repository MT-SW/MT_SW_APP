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

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.model.noiseFloorOrNull
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.navigation.FirmwareRoute
import org.meshtastic.core.navigation.MultiBackstack
import org.meshtastic.core.navigation.NodeDetailRoute
import org.meshtastic.core.navigation.NodesRoute
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.SosController
import org.meshtastic.core.repository.SosPrefs
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.ui.assistant.AssistantLinks
import org.meshtastic.core.ui.di.CoreUiCommonMainMtswAccessors
import org.meshtastic.core.ui.util.LnaCorrection
import org.meshtastic.core.ui.util.LocalLnaCorrection
import org.meshtastic.core.ui.util.LocalMeshActivity
import org.meshtastic.core.ui.util.LocalModemPreset
import org.meshtastic.core.ui.util.LocalNodePresence
import org.meshtastic.core.ui.util.LocalNoiseFloor
import org.meshtastic.core.ui.viewmodel.RadioChooserViewModel
import org.meshtastic.core.ui.viewmodel.UIViewModel
import org.meshtastic.proto.Config
import org.meshtastic.sdk.ConnectionState
import org.meshtastic.core.ui.di.CoreUiCommonAccessors

/**
 * The preset to rate signal quality against. With a manual (non-preset) configuration `modem_preset` is only a leftover
 * default, so the bandwidth decides: up to 62.5 kHz is rated as Narrow, up to 125 kHz as Lite.
 */
private fun Config.LoRaConfig.effectiveModemPreset(): Config.LoRaConfig.ModemPreset = when {
    use_preset -> modem_preset
    bandwidth in 1..NARROW_MAX_BANDWIDTH_KHZ -> Config.LoRaConfig.ModemPreset.NARROW_FAST
    bandwidth in 1..LITE_MAX_BANDWIDTH_KHZ -> Config.LoRaConfig.ModemPreset.LITE_FAST
    else -> modem_preset
}

private const val NARROW_MAX_BANDWIDTH_KHZ = 64
private const val LITE_MAX_BANDWIDTH_KHZ = 130

/**
 * Shared shell for setting up global UI logic across platforms (Android, Desktop).
 *
 * This component handles deep linking, shared dialogs (via [MeshtasticCommonAppSetup]), and provides the global
 * [MeshtasticSnackbarProvider]. Platform entry points should wrap their navigation layout inside this shell.
 */
@Suppress("ViewModelForwarding", "LongMethod")
@Composable
fun MeshtasticAppShell(
    multiBackstack: MultiBackstack,
    uiViewModel: UIViewModel,
    hostModifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    // Buttons under the assistant's answers ask for a screen through [AssistantLinks]; it is opened like any link.
    LaunchedEffect(uiViewModel) {
        AssistantLinks.links.collect { uri -> uiViewModel.handleDeepLink(CommonUri.parse(uri)) }
    }
    LaunchedEffect(uiViewModel) {
        uiViewModel.navigationDeepLink.collect { navKeys ->
            multiBackstack.handleDeepLink(navKeys)
            uiViewModel.onDeepLinkHandled()
        }
    }

    // Connected device's modem preset, provided once here so signal-quality rating is preset-relative across all
    // screens without per-screen plumbing. Distinct so the value only changes when the preset itself does.
    val radioConfigRepository = remember { graphAccessor<CoreUiCommonAccessors>().radioConfigRepository }
    val modemPreset by
        remember(radioConfigRepository) {
            radioConfigRepository.localConfigFlow.map { it.lora?.effectiveModemPreset() }.distinctUntilChanged()
        }
            .collectAsStateWithLifecycle(initialValue = null)

    // Connected device's own noise floor (dBm, from its LocalStats telemetry), provided once here so signal-quality
    // rating can blend it in (design#15) without per-screen plumbing. See [noiseFloorOrNull] for the "no reading yet"
    // sentinel normalization.
    val nodeRepository = remember { graphAccessor<CoreUiCommonAccessors>().nodeRepository }
    val noiseFloor by
        remember(nodeRepository) { nodeRepository.localStats.map { it.noiseFloorOrNull }.distinctUntilChanged() }
            .collectAsStateWithLifecycle(initialValue = null)

    // LNA gain correction: display-only offsets for noise floor / RSSI, remembered per node (see [LnaCorrection]).
    val uiPrefs = remember { graphAccessor<CoreUiCommonMainMtswAccessors>().uiPrefs }
    val myNodeNum by
        remember(nodeRepository) { nodeRepository.myNodeInfo.map { it?.myNodeNum }.distinctUntilChanged() }
            .collectAsStateWithLifecycle(initialValue = null)
    val lnaGains by uiPrefs.lnaGains.collectAsStateWithLifecycle()
    val currentInverted by uiPrefs.currentInverted.collectAsStateWithLifecycle()
    val batteryInverted by uiPrefs.batteryInverted.collectAsStateWithLifecycle()
    val lnaCorrection =
        remember(myNodeNum, lnaGains, currentInverted, batteryInverted) {
            LnaCorrection(myNodeNum, lnaGains, currentInverted, batteryInverted)
        }

    // What every top bar shows: the plate of our node, and the red SOS button (on the cards chosen in the settings; all
    // by default). Provided once here so that no card has to be wired by hand.
    val sosPrefs = remember { graphAccessor<CoreUiCommonMainMtswAccessors>().sosPrefs }
    // The holder is passed on, never read here, so a change of a status redraws only the badges (LocalNodePresence).
    val nodePresence = uiViewModel.nodePresence.collectAsStateWithLifecycle()
    val sosScreens by sosPrefs.barScreens.collectAsStateWithLifecycle()
    val sosConfig by sosPrefs.config.collectAsStateWithLifecycle()
    val sosController = remember { graphAccessor<CoreUiCommonMainMtswAccessors>().sosController }
    val ourNodeLive by nodeRepository.ourNodeInfo.collectAsStateWithLifecycle()
    // The top bars only draw the number, the short name, the colour and the "ignored" mark of our node. Our node is
    // updated with every packet it sends or hears (last heard, signal, telemetry), so the bars would be given a new
    // value and drawn again each time, and the plate with its shadow flickered. The value is replaced only when
    // something that is drawn really changes.
    val ourNode =
        remember(
            ourNodeLive?.num,
            ourNodeLive?.user?.short_name,
            ourNodeLive?.user?.long_name,
            ourNodeLive?.isIgnored,
        ) {
            ourNodeLive
        }
    val connectionState by uiViewModel.connectionState.collectAsStateWithLifecycle()
    // The saved radios (up to three) and what the chooser of the top bar can do with them.
    val radioChooser = metroViewModel<RadioChooserViewModel>()
    val radioChooserState by radioChooser.state.collectAsStateWithLifecycle()
    val radioActions =
        remember(radioChooserState, radioChooser, uiViewModel) {
            RadioChooserActions(
                state = radioChooserState,
                onChoose = radioChooser::choose,
                onConnect = radioChooser::connect,
                onDisconnect = radioChooser::disconnect,
                onRemove = radioChooser::remove,
                onTargetNextPick = radioChooser::targetForNextPick,
                onSeen = radioChooser::acknowledgeDrop,
                onReadBadge = radioChooser::readBadge,
            )
        }
    val appBarExtras =
        remember(ourNode, connectionState, sosScreens, sosConfig.barHoldSeconds, uiViewModel, radioActions) {
            AppBarExtras(
                ourNode = ourNode,
                connected = connectionState is ConnectionState.Connected,
                sosScreens = sosScreens,
                onOpenSos = { uiViewModel.handleDeepLink(CommonUri.parse("$DEEP_LINK_BASE_URI/sos")) },
                // Held long enough: send now with the settings of the SOS screen and open it to show the progress.
                onSendSos = {
                    sosController.start(sosPrefs.config.value)
                    uiViewModel.handleDeepLink(CommonUri.parse("$DEEP_LINK_BASE_URI/sos"))
                },
                sosHoldSeconds = sosConfig.barHoldSeconds,
                radios = radioActions,
            )
        }

    MeshtasticSnackbarProvider(snackbarManager = uiViewModel.snackbarManager, hostModifier = hostModifier) {
        // Provide the activity FLOW (stable ref) — not a collected value — so it costs no recomposition; only the
        // local-node connection badge collects it, animating in the draw phase. See LocalMeshActivity.
        CompositionLocalProvider(
            LocalModemPreset provides modemPreset,
            LocalNoiseFloor provides noiseFloor,
            LocalLnaCorrection provides lnaCorrection,
            LocalMeshActivity provides uiViewModel.meshActivity,
            LocalNodePresence provides nodePresence,
            LocalAppBarExtras provides appBarExtras,
            LocalSosBarSlots provides remember { SosBarSlots() },
            LocalDeviceBarSlots provides remember { SosBarSlots() },
        ) {
            // Inside the provider: dialogs raised here (e.g. the traceroute result) read LocalModemPreset etc.
            MeshtasticCommonAppSetup(
                uiViewModel = uiViewModel,
                isFirmwareUpdateOpen = multiBackstack.activeBackStack.lastOrNull() is FirmwareRoute,
                onUpdateFirmware = { multiBackstack.handleDeepLink(listOf(FirmwareRoute.FirmwareGraph)) },
                onNavigateToTracerouteMap = { destNum, requestId, logUuid ->
                    multiBackstack.handleDeepLink(
                        listOf(
                            NodesRoute.Nodes,
                            // The node's details stay in the middle column, so the map has the same place and size
                            // as when it is opened from the list of traces.
                            NodesRoute.NodeDetail(destNum),
                            NodeDetailRoute.TracerouteMap(destNum = destNum, requestId = requestId, logUuid = logUuid),
                        ),
                    )
                },
            )
            // The list of what is new: after an update, or (once the first setup is done) for a new installation.
            WhatsNewHost(uiViewModel)
            // The alarm of a received SOS covers everything, so it sits over the content in one box.
            Box(modifier = Modifier.fillMaxSize()) {
                content()
                // The waiting screen while another device is being shown: a big loading circle over everything.
                val switching by radioChooser.switching.collectAsStateWithLifecycle()
                if (switching) {
                    Surface(
                        modifier = Modifier.fillMaxSize().pointerInput(Unit) { detectTapGestures {} },
                        color = MaterialTheme.colorScheme.background.copy(alpha = SWITCH_SCRIM_ALPHA),
                    ) {
                        FullScreenLoading()
                    }
                }
                SosAlarmOverlay(uiViewModel)
            }
        }
    }
}

private const val SWITCH_SCRIM_ALPHA = 0.94f
