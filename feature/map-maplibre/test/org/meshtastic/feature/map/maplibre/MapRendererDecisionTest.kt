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

package org.meshtastic.feature.map.maplibre

import kotlin.test.Test
import kotlin.test.assertEquals

class MapRendererDecisionTest {

    private fun decide(saved: String?, blocker: String? = null) =
        decideMapRenderer(MapRendererRecord.parse(saved), "2-5", blocker).first

    @Test
    fun aNewBuildTriesVulkanWhateverTheOldOneFound() {
        assertEquals(MapRendererChoice.Trial, decide(null))
        assertEquals(MapRendererChoice.Trial, decide("1-4|opengl"))
        assertEquals(MapRendererChoice.Trial, decide("1-4|trying"))
        assertEquals(MapRendererChoice.Trial, decide("broken"))
    }

    @Test
    fun theSameBuildKeepsWhatItFound() {
        assertEquals(MapRendererChoice.Vulkan, decide("2-5|vulkan"))
        assertEquals(MapRendererChoice.OpenGl, decide("2-5|opengl"))
    }

    @Test
    fun aTrialThatNeverEndedOrAnUnknownStateMeansOpenGl() {
        assertEquals(MapRendererChoice.OpenGl, decide("2-5|trying"))
        assertEquals(MapRendererChoice.OpenGl, decide("2-5|something"))
    }

    @Test
    fun askingForItRunsTheTrialAgain() {
        assertEquals(MapRendererChoice.Trial, decide("2-5|again"))
    }

    @Test
    fun aBlockedDeviceNeverTries() {
        assertEquals(MapRendererChoice.OpenGl, decide(null, blocker = "emulator"))
        assertEquals(MapRendererChoice.OpenGl, decide("2-5|vulkan", blocker = "emulator"))
    }
}
