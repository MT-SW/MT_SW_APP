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

import co.touchlab.kermit.Logger
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.MaintenanceUf2Manifest

private const val BOOTLOADER_RELEASES_URL =
    "https://api.github.com/repos/meshtastic/nRF52_Bootloader/releases?per_page=30"
private const val KEPT_RELEASES = "bootloader-releases.json"
private const val SHA256_PREFIX = "sha256:"

@Serializable
internal data class BootloaderReleaseAsset(
    val name: String = "",
    @SerialName("browser_download_url") val url: String = "",
    val digest: String? = null,
)

@Serializable
internal data class BootloaderRelease(
    @SerialName("tag_name") val tag: String = "",
    val draft: Boolean = false,
    val assets: List<BootloaderReleaseAsset> = emptyList(),
)

/** The bootloader the user chose instead of the latest one. */
internal sealed interface BootloaderPick {
    data object Latest : BootloaderPick

    data class Version(val tag: String) : BootloaderPick

    data class OwnFile(val uri: CommonUri, val fileName: String) : BootloaderPick
}

/**
 * What the bootloader choice dialog shows. [versions] is empty until the list has been read.
 *
 * @property version The chosen release tag, or `null` for the latest one or an own file.
 * @property ownFileName The chosen own bootloader file, or `null`.
 */
data class BootloaderPickerState(
    val versions: List<String> = emptyList(),
    val loading: Boolean = false,
    val version: String? = null,
    val ownFileName: String? = null,
) {
    val isLatest: Boolean
        get() = version == null && ownFileName == null
}

private val releaseJson = Json { ignoreUnknownKeys = true }

/** The published bootloader releases, newest first, or an empty list when they cannot be read. */
internal suspend fun fetchBootloaderReleases(fileHandler: FirmwareFileHandler): List<BootloaderRelease> {
    val online = fileHandler.fetchText(BOOTLOADER_RELEASES_URL)?.let { body -> parseReleases(body)?.to(body) }
    if (online != null) {
        safeCatching { fileHandler.keepBytes(KEPT_RELEASES, online.second.encodeToByteArray()) }
            .onFailure { Logger.w(it) { "Bootloader releases: could not keep the list" } }
        return online.first
    }
    val kept =
        safeCatching {
            fileHandler.keptFile(KEPT_RELEASES)?.let {
                parseReleases(fileHandler.readBytes(FirmwareArtifact(it)).decodeToString())
            }
        }
            .onFailure { Logger.w(it) { "Bootloader releases: could not read the kept list" } }
            .getOrNull()
    Logger.i { "Bootloader releases: offline, kept list has ${kept?.size ?: 0} release(s)" }
    return kept.orEmpty()
}

private fun parseReleases(body: String): List<BootloaderRelease>? =
    safeCatching { releaseJson.decodeFromString<List<BootloaderRelease>>(body).filterNot { it.draft } }
        .onFailure { Logger.w(it) { "Bootloader releases: unreadable list" } }
        .getOrNull()
        ?.takeIf { it.isNotEmpty() }

/** The download of [fileName] in release [tag]: only from the bootloader repository and only with a digest. */
private fun List<BootloaderRelease>.assetFor(tag: String, fileName: String): BootloaderReleaseAsset? =
    firstOrNull { it.tag == tag }
        ?.assets
        ?.firstOrNull { it.name == fileName }
        ?.takeIf {
            isBootloaderReleaseBase(it.url.substringBeforeLast('/')) && it.digest?.startsWith(SHA256_PREFIX) == true
        }

/** The release tags that carry a Bluetooth package for the board [base] was built for. */
internal fun List<BootloaderRelease>.tagsFor(base: BootloaderDfuZip): List<String> =
    map { it.tag }.filter { assetFor(it, base.fileName.replace(base.version, it)) != null }

/** The Bluetooth package for [pick], made from the latest one for this board. `null` when there is none. */
internal fun List<BootloaderRelease>.dfuZipFor(base: BootloaderDfuZip, pick: BootloaderPick): BootloaderDfuZip? =
    when (pick) {
        BootloaderPick.Latest -> base

        is BootloaderPick.Version -> {
            val name = base.fileName.replace(base.version, pick.tag)
            assetFor(pick.tag, name)?.let {
                base.copy(
                    url = it.url,
                    fileName = name,
                    sha256 = it.digest.orEmpty().removePrefix(SHA256_PREFIX),
                    version = pick.tag,
                    chosen = true,
                )
            }
        }

        is BootloaderPick.OwnFile ->
            base.copy(
                url = "",
                fileName = "own_bootloader.zip",
                sha256 = "",
                version = "",
                chosen = true,
                localUri = pick.uri,
            )
    }

/**
 * The drive image to write for [pick] in place of [asset]. Only the latest bootloader image is replaced, so an erase
 * image passes through. `null` when the chosen release has no image for this board.
 */
internal fun List<BootloaderRelease>.uf2For(
    manifest: MaintenanceUf2Manifest,
    asset: MaintenanceUf2,
    pick: BootloaderPick,
): MaintenanceUf2? {
    if (manifest.otafixBase.isBlank() || !asset.url.startsWith(manifest.otafixBase)) return asset
    return when (pick) {
        BootloaderPick.Latest -> asset

        is BootloaderPick.Version -> {
            val name = asset.fileName.replace(manifest.otafixReleaseTag, pick.tag)
            assetFor(pick.tag, name)?.let {
                MaintenanceUf2(it.url, name, it.digest.orEmpty().removePrefix(SHA256_PREFIX))
            }
        }

        is BootloaderPick.OwnFile ->
            MaintenanceUf2(url = "", fileName = "own_bootloader.uf2", sha256 = "", localUri = pick.uri)
    }
}
