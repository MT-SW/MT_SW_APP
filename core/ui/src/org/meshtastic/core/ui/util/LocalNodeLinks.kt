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
@file:Suppress("MatchingDeclarationName")

package org.meshtastic.core.ui.util

import androidx.compose.runtime.compositionLocalOf

/** MT_SW: what a node plate needs to lead to its node; provided once by the app shell. */
class NodeLinks(
    val isKnown: (Int) -> Boolean,
    /** The known nodes whose number ends in the same byte as this one (the only part a relayed packet names). */
    val sameRelayByte: (Int) -> List<org.meshtastic.core.model.Node>,
    val open: (Int) -> Unit,
)

@Suppress("CompositionLocalAllowlist")
val LocalNodeLinks = compositionLocalOf<NodeLinks?> { null }
