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
@file:Suppress("CompositionLocalAllowlist", "MatchingDeclarationName")

package org.meshtastic.core.ui.util

import androidx.compose.runtime.compositionLocalOf

/** The user's choice to send diagnostics of this build to the server it is served from. */
data class DiagnosticsConsent(val enabled: Boolean, val onChange: (Boolean) -> Unit)

/** Provided only by the browser build; null elsewhere, which hides the switch. */
val LocalDiagnosticsConsent = compositionLocalOf<DiagnosticsConsent?> { null }
