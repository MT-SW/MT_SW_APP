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
package org.meshtastic.core.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** The names of the files in a release of MT_SW_FIRMWARE start with this. */
const val MTSW_FIRMWARE_PREFIX = "MT_SW_"

/** One release as the GitHub API lists it; only what the app reads. */
@Serializable
data class GithubRelease(
    @SerialName("tag_name") val tagName: String = "",
    val name: String? = null,
    val body: String? = null,
    @SerialName("html_url") val htmlUrl: String = "",
    val draft: Boolean = false,
    val assets: List<GithubAsset> = emptyList(),
)

@Serializable
data class GithubAsset(
    val name: String = "",
    @SerialName("browser_download_url") val url: String = "",
    val digest: String? = null,
)

private val MTSW_PACKAGE = Regex("^MT_SW_firmware-(.+)-all\\.zip$")
private val MTSW_UF2 = Regex("^MT_SW_firmware-.+-(\\d+\\.\\d+\\.\\d+\\.[0-9a-f]+)\\.uf2$")

private val MTSW_BOARD_FILE =
    Regex("^MT_SW_firmware-(.+)-\\d+\\.\\d+\\.\\d+\\.[0-9a-f]+(-ota\\.zip|\\.uf2|\\.factory\\.bin|\\.bin)$")

/** The boards this release has files for, each with the chip family its kinds of files point to. */
fun FirmwareRelease.mtswBoards(): Map<String, String> = assets.keys
    .mapNotNull { MTSW_BOARD_FILE.find(it) }
    .groupBy({ it.groupValues[1] }, { it.groupValues[2] })
    .mapValues { (_, kinds) ->
        when {
            "-ota.zip" in kinds -> "nrf52840"
            ".uf2" in kinds -> "rp2040"
            else -> "esp32"
        }
    }

private const val MTSW_TITLE = "MT_SW_FIRMWARE"

/** Our own version name from a release tag: "v2(2.8.2)" is V2; the base it was built on is added from the files. */
private fun mtswEdition(tag: String): String = tag.substringBefore('(').trim().replaceFirstChar { it.uppercaseChar() }

/** The version as a person reads it: ours by our own name (V1, V2), the original by its number. */
val FirmwareRelease.versionLabel: String
    get() =
        if (releaseType == FirmwareReleaseType.MTSW) {
            title.removePrefix(MTSW_TITLE).trim().ifBlank { id.removePrefix("v") }
        } else {
            id.removePrefix("v")
        }

/** Null for a release without firmware files (nothing to install from it). */
@Suppress("ReturnCount")
fun GithubRelease.asMtswRelease(): FirmwareRelease? {
    if (draft) return null
    val version =
        assets.firstNotNullOfOrNull { MTSW_PACKAGE.find(it.name) ?: MTSW_UF2.find(it.name) }?.groupValues?.get(1)
            ?: return null
    return FirmwareRelease(
        id = "v$version",
        pageUrl = htmlUrl,
        releaseNotes = body.orEmpty(),
        title = "$MTSW_TITLE ${mtswEdition(tagName.ifBlank { name.orEmpty() })} (${version.substringBeforeLast('.')})",
        releaseType = FirmwareReleaseType.MTSW,
        downloadBase = assets.first().url.substringBeforeLast('/'),
        assets = assets.associate { it.name to it.digest.orEmpty().removePrefix("sha256:") },
    )
}
