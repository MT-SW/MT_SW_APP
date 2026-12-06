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
package org.meshtastic.feature.firmware.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import dev.zacsweers.metrox.viewmodel.metroViewModel
import org.meshtastic.core.navigation.FirmwareRoute
import org.meshtastic.feature.firmware.FirmwareDfuFailureHint
import org.meshtastic.feature.firmware.FirmwareDfuReportText
import org.meshtastic.feature.firmware.FirmwareDfuSettingsCard
import org.meshtastic.core.navigation.SettingsRoute
import org.meshtastic.feature.firmware.FirmwareUpdateScreen
import org.meshtastic.feature.firmware.FirmwareUpdateViewModel
import org.meshtastic.feature.firmware.LocalFirmwareDfuFailureHint
import org.meshtastic.feature.firmware.LocalFirmwareDfuReport
import org.meshtastic.feature.firmware.LocalFirmwareDfuSettings
import org.meshtastic.feature.firmware.game.ChirpyHopScreen
import org.meshtastic.feature.firmware.game.ChirpyHopViewModel

@Composable
private fun FirmwareUpdateWithSettings(backStack: NavBackStack<NavKey>) {
    CompositionLocalProvider(
        LocalFirmwareDfuSettings provides { FirmwareDfuSettingsCard() },
        LocalFirmwareDfuFailureHint provides { FirmwareDfuFailureHint() },
        LocalFirmwareDfuReport provides { FirmwareDfuReportText() },
    ) {
        FirmwareUpdateScreen(
            onNavigateUp = dropUnlessResumed { backStack.removeLastOrNull() },
            onOpenBluetoothSettings = dropUnlessResumed { backStack.add(SettingsRoute.Bluetooth) },
            viewModel = metroViewModel<FirmwareUpdateViewModel>(),
        )
    }
}

/** Registers the firmware update screen entries into the Navigation 3 entry provider. */
fun EntryProviderScope<NavKey>.firmwareGraph(backStack: NavBackStack<NavKey>) {
    entry<FirmwareRoute.FirmwareGraph> {
        FirmwareUpdateWithSettings(backStack)
    }
    entry<FirmwareRoute.FirmwareUpdate> {
        FirmwareUpdateWithSettings(backStack)
    }
    entry<FirmwareRoute.ChirpyHop> {
        ChirpyHopScreen(
            viewModel = metroViewModel<ChirpyHopViewModel>(),
            onNavigateUp = dropUnlessResumed { backStack.removeLastOrNull() },
        )
    }
}
