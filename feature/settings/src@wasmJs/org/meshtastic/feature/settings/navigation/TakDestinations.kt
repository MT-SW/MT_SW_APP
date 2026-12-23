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
package org.meshtastic.feature.settings.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import org.meshtastic.feature.settings.radio.RadioConfigViewModel
import org.meshtastic.feature.settings.radio.component.TAKConfigScreen

// The TAK server needs an inbound TLS listener, which a browser cannot open, so its screen is not registered (and its
// entry is hidden through settingsPlatform.tak). The module's team and role are ordinary radio settings.
@Composable
actual fun TakModuleConfigContent(viewModel: RadioConfigViewModel, onBack: () -> Unit) =
    TAKConfigScreen(viewModel, onBack = onBack)

actual fun EntryProviderScope<NavKey>.registerTakServerDestination(backStack: NavBackStack<NavKey>) {
    // Intentionally registers no destination.
}
