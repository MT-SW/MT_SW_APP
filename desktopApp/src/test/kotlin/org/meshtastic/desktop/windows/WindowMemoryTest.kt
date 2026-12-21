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
package org.meshtastic.desktop.windows

import org.meshtastic.core.navigation.PanelTarget
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WindowMemoryTest {

    @Test
    fun `every panel target reopens from the deep link path it saved`() {
        val targets = listOf(PanelTarget.Map, PanelTarget.Chat("0!a1b2c3d4"), PanelTarget.Node(305419896))

        assertEquals(targets, targets.map { panelTargetOf(it.deepLinkPath) })
    }

    @Test
    fun `a path no panel opens on reopens nothing`() {
        listOf("messages/", "nodes/abc", "connections", "map?waypointId=3", "").forEach {
            assertNull(panelTargetOf(it), it)
        }
    }

    @Test
    fun `saved bounds survive a round trip and reject a short record`() {
        val bounds = SavedBounds(480f, 720f, Float.NaN, Float.NaN)

        assertEquals(bounds, SavedBounds.decode(bounds.encode()))
        assertNull(SavedBounds.decode("480.0,720.0"))
    }
}
