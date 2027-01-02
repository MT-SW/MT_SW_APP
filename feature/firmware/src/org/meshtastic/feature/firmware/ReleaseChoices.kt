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
import org.meshtastic.core.model.asDeviceVersion
import org.meshtastic.core.model.mtswBoards
import org.meshtastic.core.model.plainDeviceName

/** The newer of the saved release and the first one of the fresh list; the fresh one when the versions are equal. */
internal fun newestRelease(saved: FirmwareRelease?, listed: FirmwareRelease?): FirmwareRelease? = when {
    listed == null -> saved
    saved == null -> listed
    saved.asDeviceVersion() > listed.asDeviceVersion() -> saved
    else -> listed
}

private val VARIANT_NAMES = mapOf("inkhud" to "InkHUD", "tft" to "TFT", "oled" to "OLED", "eink" to "E-Ink")

private val DeviceHardware.family: String
    get() = architecture.take("esp32".length).lowercase()

/**
 * The catalogue plus the boards our releases have files for and the catalogue lacks, so a newly published build shows
 * without an app update. A variant of a listed board (`<board>-inkhud`) takes its chip, picture and name from it. A
 * board with no such base is named by its target; its exact chip is not in the files, so next to a connected device of
 * the same family it takes that device's [connectedArchitecture].
 */
internal fun List<DeviceHardware>.withReleaseTargets(
    releases: List<FirmwareRelease>,
    connectedArchitecture: String? = null,
): List<DeviceHardware> {
    val listed = map { it.platformioTarget.lowercase() }.toSet()
    val added =
        releases
            .flatMap { it.mtswBoards().entries }
            .distinctBy { it.key.lowercase() }
            .filter { it.key.lowercase() !in listed }
            .map { (target, family) ->
                val guess = DeviceHardware(displayName = target, architecture = family, platformioTarget = target)
                val base =
                    filter {
                        it.family == guess.family &&
                            (
                                target.startsWith("${it.platformioTarget}-", ignoreCase = true) ||
                                    target.startsWith("${it.platformioTarget}_", ignoreCase = true)
                                )
                    }
                        .maxByOrNull { it.platformioTarget.length }
                // The same board under a slightly other spelling: by its target, model name or display name.
                val wanted = plainDeviceName(target)
                val same =
                    firstOrNull { board ->
                        board.family == guess.family &&
                            listOf(board.platformioTarget, board.hwModelSlug, board.displayName)
                                .any { plainDeviceName(it) == wanted }
                    }
                if (same != null) {
                    same.copy(platformioTarget = target, softDeviceVariant = null)
                } else if (base == null) {
                    val connected =
                        connectedArchitecture?.takeIf { guess.copy(architecture = it).family == guess.family }
                    guess.copy(architecture = connected ?: family)
                } else {
                    val variant =
                        target
                            .substring(base.platformioTarget.length + 1)
                            .split('-', '_')
                            .joinToString(" ") { VARIANT_NAMES[it.lowercase()] ?: it }
                    base.copy(
                        displayName = "${base.displayName} ($variant)",
                        platformioTarget = target,
                        // The SoftDevice of a build the catalogue does not know is unknown: erasing stays refused.
                        softDeviceVariant = null,
                    )
                }
            }
    return (this + added).sortedBy { it.displayName.lowercase() }
}
