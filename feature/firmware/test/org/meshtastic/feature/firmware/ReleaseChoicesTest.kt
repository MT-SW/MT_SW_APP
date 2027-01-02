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
package org.meshtastic.feature.firmware

import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.FirmwareReleaseType
import kotlin.test.Test
import kotlin.test.assertEquals

class ReleaseChoicesTest {

    private val board =
        DeviceHardware(displayName = "Paper", architecture = "esp32-s3", platformioTarget = "paper")

    private fun ours(vararg files: String) = FirmwareRelease(
        id = "v2.8.3.abc",
        releaseType = FirmwareReleaseType.MTSW,
        assets = files.associateWith { "" },
    )

    @Test
    fun `newer listed release replaces the saved one`() {
        val saved = FirmwareRelease(id = "v2.8.3.aaa")
        val listed = FirmwareRelease(id = "v2.8.4.bbb")

        assertEquals(listed, newestRelease(saved, listed))
        assertEquals(listed, newestRelease(listed, saved))
        assertEquals(saved, newestRelease(saved, null))
    }

    @Test
    fun `boards of a release missing from the catalogue are added`() {
        val release =
            ours(
                "MT_SW_firmware-2.8.3.abc-all.zip",
                "MT_SW_firmware-paper-2.8.3.abc.bin",
                "MT_SW_firmware-paper-inkhud-2.8.3.abc.factory.bin",
                "MT_SW_firmware-new_board-2.8.3.abc-ota.zip",
                "MT_SW_firmware-new_board-2.8.3.abc.uf2",
                "MT_SW_firmware-other-2.8.3.abc.bin",
            )

        val all = listOf(board).withReleaseTargets(listOf(release), connectedArchitecture = "esp32-s3")

        assertEquals(
            mapOf(
                "paper" to "esp32-s3",
                "paper-inkhud" to "esp32-s3",
                "new_board" to "nrf52840",
                "other" to "esp32-s3",
            ),
            all.associate { it.platformioTarget to it.architecture },
        )
        assertEquals("Paper (InkHUD)", all.single { it.platformioTarget == "paper-inkhud" }.displayName)
    }

    @Test
    fun `a listed board spelled otherwise in the file keeps its name`() {
        val release = ours("MT_SW_firmware-Paper_-2.8.3.abc.bin")

        val added = listOf(board).withReleaseTargets(listOf(release)).single { it.platformioTarget == "Paper_" }

        assertEquals("Paper", added.displayName)
    }
}
