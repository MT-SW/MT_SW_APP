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
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.MaintenanceUf2Manifest
import org.meshtastic.core.model.SoftDeviceVariant
import org.meshtastic.feature.firmware.ota.FirmwareHashUtil

/** How many models can have a bootloader saved for use without internet. */
internal const val MAX_SAVED_BOOTLOADERS = 5

private const val INDEX_NAME = "saved-bootloaders.json"
private const val SHA256 = "sha256:"

/** Name under which a saved package is kept. */
internal fun savedBootloaderFile(fileName: String) = "saved-$fileName"

/** The bootloader saved for one model: one version only, a newer download replaces it. */
@Serializable
data class SavedBootloader(val target: String, val name: String, val version: String, val files: List<String>)

/** A bootloader picked by model and version: the Bluetooth package and, when it is published, the drive image. */
internal data class ModelBootloader(val zip: BootloaderDfuZip, val uf2: MaintenanceUf2?)

@Suppress("ReturnCount")
internal fun bootloaderForModel(
    manifest: MaintenanceUf2Manifest,
    releases: List<BootloaderRelease>,
    target: String,
    tag: String,
): ModelBootloader? {
    val base = bootloaderDfuZipFor(manifest, target, null) ?: return null
    val slug = manifest.otafixBleDfuByTarget[target]?.otafixBoardSlug ?: return null
    val pick = if (tag == manifest.otafixReleaseTag) BootloaderPick.Latest else BootloaderPick.Version(tag)
    val zip = releases.dfuZipFor(base, pick) ?: return null
    val uf2Name = "update-${slug}_bootloader-${tag}_nosd.uf2"
    val asset = releases.firstOrNull { it.tag == tag }?.assets?.firstOrNull { it.name == uf2Name }
    val digest = asset?.digest
    val uf2 =
        if (
            asset != null &&
            digest?.startsWith(SHA256) == true &&
            isBootloaderReleaseBase(asset.url.substringBeforeLast('/'))
        ) {
            MaintenanceUf2(asset.url, uf2Name, digest.removePrefix(SHA256))
        } else {
            null
        }
    return ModelBootloader(zip, uf2)
}

/** What the saved bootloaders dialog shows. */
data class SavedBootloadersState(
    val saved: List<SavedBootloader> = emptyList(),
    /** Models that can still be added: target to display name. */
    val models: List<Pair<String, String>> = emptyList(),
    val latest: String = "",
    val busy: Boolean = false,
    /** The model [versions] belongs to, and its release tags, newest first. */
    val versionsFor: String? = null,
    val versions: List<String> = emptyList(),
) {
    val outdated: List<SavedBootloader>
        get() = saved.filter { latest.isNotBlank() && it.version != latest }
}

private val indexJson = Json { ignoreUnknownKeys = true }

internal class SavedBootloaderStore(private val fileHandler: FirmwareFileHandler) {

    suspend fun load(): List<SavedBootloader> = safeCatching {
        fileHandler.keptFile(INDEX_NAME)?.let {
            indexJson.decodeFromString<List<SavedBootloader>>(
                fileHandler.readBytes(FirmwareArtifact(it)).decodeToString(),
            )
        }
    }
        .onFailure { Logger.w(it) { "Saved bootloaders: unreadable list" } }
        .getOrNull()
        .orEmpty()

    /** Models of the catalogue (or, without it, of the manifest) that have a bootloader package. */
    fun models(manifest: MaintenanceUf2Manifest, catalogue: List<DeviceHardware>): List<Pair<String, String>> {
        val names = catalogue.associate { it.platformioTarget.lowercase() to it.displayName }
        return manifest.otafixBleDfuByTarget.keys
            .filter { bootloaderDfuZipFor(manifest, it, null) != null }
            .map { it to (names[it.lowercase()]?.takeIf(String::isNotBlank) ?: it) }
            .sortedBy { it.second.lowercase() }
    }

    /**
     * Downloads release [tag] for [target], taking the place of [replacing] when given. The old copies stay when
     * anything fails.
     */
    @Suppress("ReturnCount")
    suspend fun save(
        manifest: MaintenanceUf2Manifest,
        target: String,
        name: String,
        releases: List<BootloaderRelease>,
        tag: String,
        replacing: String? = null,
    ) {
        val current = load()
        val old = current.firstOrNull { it.target == target }
        val replaced = current.firstOrNull { it.target == replacing }
        if (old == null && replaced == null && current.size >= MAX_SAVED_BOOTLOADERS) {
            Logger.w { "Saved bootloaders: all $MAX_SAVED_BOOTLOADERS places are taken" }
            return
        }
        val chosen = bootloaderForModel(manifest, releases, target, tag) ?: return
        if (!download(chosen.zip.url, chosen.zip.fileName, chosen.zip.sha256)) return
        val files = mutableListOf(savedBootloaderFile(chosen.zip.fileName))
        val uf2 = chosen.uf2
        if (uf2 != null && download(uf2.url, uf2.fileName, uf2.sha256)) files += savedBootloaderFile(uf2.fileName)
        listOfNotNull(old, replaced)
            .flatMap { it.files }
            .filterNot { it in files }
            .forEach { fileHandler.deleteKept(it) }
        val entry = SavedBootloader(target, name, tag, files)
        // The new entry keeps the place of the one it takes over.
        val place = current.indexOfFirst { it.target == (replacing ?: target) }
        val others = current.filterNot { it.target == target || it.target == replacing }.toMutableList()
        others.add(if (place in 0..others.size) place else others.size, entry)
        write(others)
        Logger.i { "Saved bootloaders: $target $tag saved, ${files.size} file(s)" }
        saveEraseImages(manifest)
    }

    /** The erase images go along, so an erase works without internet too. They take none of the places. */
    private suspend fun saveEraseImages(manifest: MaintenanceUf2Manifest) {
        val images =
            listOfNotNull(bootloaderEraseUf2For(manifest, manifest.erase?.nrf52Bootloader?.expectedFamilyId)) +
                SoftDeviceVariant.entries.mapNotNull { eraseUf2ForVariant(manifest, it) }
        var kept = 0
        images.forEach { image ->
            val have = fileHandler.keptFile(savedBootloaderFile(image.fileName)) != null
            val ok =
                have ||
                    safeCatching { download(image.url, image.fileName, image.sha256) }
                        .onFailure { Logger.w(it) { "Saved bootloaders: erase image not downloaded" } }
                        .getOrDefault(false)
            if (ok) kept++
        }
        Logger.i { "Saved bootloaders: $kept of ${images.size} erase image(s) kept" }
    }

    suspend fun remove(target: String) {
        val current = load()
        current.firstOrNull { it.target == target }?.files?.forEach { fileHandler.deleteKept(it) }
        write(current.filterNot { it.target == target })
        Logger.i { "Saved bootloaders: $target removed" }
    }

    private suspend fun write(list: List<SavedBootloader>) =
        fileHandler.keepBytes(INDEX_NAME, indexJson.encodeToString(list).encodeToByteArray())

    private suspend fun download(url: String, fileName: String, sha256: String): Boolean {
        val artifact = fileHandler.downloadFile(url, fileName) {} ?: return false
        val bytes = fileHandler.readBytes(artifact)
        val matches =
            FirmwareHashUtil.bytesToHex(FirmwareHashUtil.calculateSha256Bytes(bytes)).equals(sha256, ignoreCase = true)
        if (matches) {
            fileHandler.keepBytes(savedBootloaderFile(fileName), bytes)
        } else {
            Logger.e { "Saved bootloaders: digest mismatch for $fileName" }
        }
        fileHandler.deleteFile(artifact)
        return matches
    }
}
