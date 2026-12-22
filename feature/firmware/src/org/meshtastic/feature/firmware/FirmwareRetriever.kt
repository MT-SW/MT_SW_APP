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
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.model.DeviceHardware
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.FirmwareReleaseType
import org.meshtastic.core.model.MTSW_FIRMWARE_PREFIX
import org.meshtastic.core.network.HttpClientDefaults
import org.meshtastic.sdk.firmwareupdate.FirmwareHashUtil

private val KNOWN_ARCHS = setOf("esp32-s3", "esp32-c3", "esp32-c6", "nrf52840", "rp2040", "stm32", "esp32")

/** One kept copy per kind: the last downloaded bootloader package replaces the earlier one. */
private const val KEPT_DFU_ZIP = "bootloader-last.zip"
private const val KEPT_UF2 = "bootloader-last.uf2"
private const val OWN_UF2_NAME = "own_bootloader.uf2"

/** Radix for the hex flash addresses in maintenance-image diagnostics. */
private const val HEX_RADIX = 16

/** OTA partition role in .mt.json manifests — the main application firmware. */
private const val OTA_PART_NAME = "app0"

@OptIn(ExperimentalSerializationApi::class)
private val manifestJson = Json {
    ignoreUnknownKeys = true
    exceptionsWithDebugInfo = false
}

/** Retrieves firmware files, either by direct download or by extracting from a release asset zip. */
@SingleIn(AppScope::class)
@Inject
@Suppress("TooManyFunctions")
open class FirmwareRetriever(private val fileHandler: FirmwareFileHandler) {

    /**
     * Download the OTA firmware zip for a Nordic (nRF52) DFU update.
     *
     * @return The downloaded `-ota.zip` [FirmwareArtifact], or `null` if the file could not be resolved.
     */
    open suspend fun retrieveOtaFirmware(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? = retrieveArtifact(
        release = release,
        hardware = hardware,
        onProgress = onProgress,
        fileSuffix = "-ota.zip",
        internalFileExtension = ".zip",
    )

    /**
     * Download the UF2 firmware binary for a USB Mass Storage update (nRF52 / RP2040).
     *
     * @return The downloaded `.uf2` [FirmwareArtifact], or `null` if the file could not be resolved.
     */
    open suspend fun retrieveUsbFirmware(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? = retrieveArtifact(
        release = release,
        hardware = hardware,
        onProgress = onProgress,
        fileSuffix = ".uf2",
        internalFileExtension = ".uf2",
    )

    /**
     * Download a pinned maintenance image (factory erase, bootloader upgrade) and verify it before returning.
     *
     * The module's only absolute-URL entry point. Unlike release artifacts, these images have no versioned upstream —
     * the erase images are commit-pinned, not released — so the URL is commit/tag-pinned and the content is the real
     * contract.
     *
     * A digest, address or family-ID mismatch is **terminal**: the file is deleted and `null` is returned with no
     * fallback. The release-zip fallback the other retrievers use would be actively wrong here, because the payload is
     * destructive and "some other file with the right name" is precisely the failure being guarded against.
     *
     * @return The verified [FirmwareArtifact], or `null` when the download failed or verification did not pass.
     */
    @Suppress("ReturnCount") // guard clauses: every failure path must abort before a destructive write
    internal open suspend fun retrieveMaintenanceUf2(
        asset: MaintenanceUf2,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? {
        asset.localUri?.let {
            return importOwnUf2(it)
        }
        val isBootloader = isBootloaderReleaseBase(asset.url.substringBeforeLast('/'))
        // Also finds an erase image saved for use without internet; the digest decides.
        val kept = keptBootloader(KEPT_UF2, asset.fileName, asset.sha256)
        val artifact =
            kept
                ?: try {
                    fileHandler.downloadFile(asset.url, asset.fileName, onProgress)
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.w(e) { "Maintenance image download failed: ${asset.fileName}" }
                    null
                }
                ?: return null

        val bytes = fileHandler.readBytes(artifact)
        val actualDigest = FirmwareHashUtil.bytesToHex(FirmwareHashUtil.calculateSha256Bytes(bytes))
        if (!actualDigest.equals(asset.sha256, ignoreCase = true)) {
            Logger.e {
                "Maintenance image ${asset.fileName} digest mismatch (expected ${asset.sha256}, got $actualDigest)"
            }
            fileHandler.deleteFile(artifact)
            return null
        }

        val expectedAddress = asset.expectedFirstTargetAddress
        if (expectedAddress != null) {
            val actualAddress = uf2FirstTargetAddress(bytes)
            if (actualAddress != expectedAddress) {
                // The digest proved which file arrived; this proves the pinned row itself isn't mismatched — a swapped
                // URL/digest pair is the one authoring error a digest cannot catch, and the one that erases a
                // SoftDevice.
                Logger.e {
                    "Maintenance image ${asset.fileName} targets ${actualAddress?.toString(HEX_RADIX)}, " +
                        "expected ${expectedAddress.toString(HEX_RADIX)} — refusing to write"
                }
                fileHandler.deleteFile(artifact)
                return null
            }
        }

        val expectedFamily = asset.expectedFamilyId
        if (expectedFamily != null) {
            val actualFamily = uf2FamilyId(bytes)
            if (actualFamily != expectedFamily) {
                // The bootloader-driven erase image is a single block the bootloader recognises by family ID; its
                // targetAddr is 0, so this is the row-authoring check that replaces the address check above.
                Logger.e {
                    "Maintenance image ${asset.fileName} declares family ${actualFamily?.toString(HEX_RADIX)}, " +
                        "expected ${expectedFamily.toString(HEX_RADIX)} — refusing to write"
                }
                fileHandler.deleteFile(artifact)
                return null
            }
        }

        Logger.i { "Maintenance image ${asset.fileName} verified (${bytes.size} bytes)" }
        if (isBootloader && kept == null) keepBootloader(KEPT_UF2, bytes)
        return artifact
    }

    /** The user's own bootloader image: only checked to be a UF2 file at all. */
    private suspend fun importOwnUf2(uri: CommonUri): FirmwareArtifact? {
        val artifact = fileHandler.importFromUri(uri) ?: return null
        val isUf2 = uf2FirstTargetAddress(fileHandler.readBytes(artifact)) != null
        Logger.i { "Bootloader image: the user's own file, is UF2=$isUf2" }
        if (!isUf2) fileHandler.deleteFile(artifact)
        return artifact.copy(fileName = OWN_UF2_NAME).takeIf { isUf2 }
    }

    /** The last downloaded bootloader package, copied out for use when it is exactly the one with [sha256]. */
    private suspend fun keptBootloader(keptName: String, fileName: String, sha256: String): FirmwareArtifact? =
        safeCatching {
            // A package saved by hand for this board comes first, then the last downloaded one.
            val uri =
                listOfNotNull(fileHandler.keptFile(savedBootloaderFile(fileName)), fileHandler.keptFile(keptName))
                    .firstOrNull {
                        sha256Of(fileHandler.readBytes(FirmwareArtifact(it))).equals(sha256, ignoreCase = true)
                    }
            if (uri == null) {
                Logger.i { "Bootloader copy: another package is kept, downloading $fileName" }
                return@safeCatching null
            }
            Logger.i { "Bootloader copy: using the kept $fileName, no download" }
            fileHandler.importFromUri(uri)?.copy(fileName = fileName)
        }
            .onFailure { Logger.w(it) { "Bootloader copy: could not read the kept package" } }
            .getOrNull()

    private suspend fun keepBootloader(keptName: String, bytes: ByteArray) {
        safeCatching { fileHandler.keepBytes(keptName, bytes) }
            .onSuccess { Logger.i { "Bootloader copy: kept $keptName (${bytes.size} bytes)" } }
            .onFailure { Logger.w(it) { "Bootloader copy: could not keep $keptName" } }
    }

    private fun sha256Of(bytes: ByteArray): String =
        FirmwareHashUtil.bytesToHex(FirmwareHashUtil.calculateSha256Bytes(bytes))

    /**
     * Download a bootloader's SoftDevice+bootloader DFU package and check it against its pinned digest. A mismatch
     * deletes the file and returns `null`, with no fallback, for the same reason as [retrieveMaintenanceUf2].
     */
    @Suppress("ReturnCount") // guard clauses: every failure path must abort before a destructive write
    internal open suspend fun retrieveBootloaderDfuZip(
        asset: BootloaderDfuZip,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? {
        asset.localUri?.let {
            Logger.i { "Bootloader package: reading the user's own file" }
            return fileHandler.importFromUri(it)
        }
        val kept = keptBootloader(KEPT_DFU_ZIP, asset.fileName, asset.sha256)
        val artifact =
            kept
                ?: try {
                    fileHandler.downloadFile(asset.url, asset.fileName, onProgress)
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.w(e) { "Bootloader package download failed: ${asset.fileName}" }
                    null
                }
                ?: return null
        val bytes = fileHandler.readBytes(artifact)
        if (!sha256Of(bytes).equals(asset.sha256, ignoreCase = true)) {
            Logger.e { "Bootloader package ${asset.fileName} digest mismatch (expected ${asset.sha256})" }
            fileHandler.deleteFile(artifact)
            return null
        }
        if (kept == null) keepBootloader(KEPT_DFU_ZIP, bytes)
        return artifact
    }

    /**
     * Download the ESP32 OTA firmware binary. Tries in order:
     * 1. `.mt.json` manifest resolution (2.7.17+) — the authoritative `app0` partition image. When the manifest names
     *    the image and the download fails its size or digest check, the file is deleted and `null` is returned with no
     *    fallback. The fallbacks below apply only when no manifest is published, it has no `app0` entry, or the image
     *    it names could not be downloaded.
     * 2. `firmware-<target>-<version>-update.bin` — the bare app image. Preferred over the plain `.bin` because on
     *    pre-2.7.17 releases (which ship no manifest) `firmware-<target>-<version>.bin` is a *merged* image
     *    (bootloader + partition table + app); flashing that to the `app0` partition leaves it misaligned and the
     *    device's `esp_ota_end` rejects it. `-update.bin` is the OTA-able app image whenever it is published.
     * 3. `firmware-<target>-<version>.bin` — the bare app image on 2.7.17+ (which publish no `-update.bin`).
     * 4. Any matching `.bin` from the release zip.
     *
     * @return The downloaded `.bin` [FirmwareArtifact], or `null` if the file could not be resolved.
     */
    @Suppress("ReturnCount")
    open suspend fun retrieveEsp32Firmware(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? {
        val version = release.id.removePrefix("v")
        val target = hardware.platformioTarget.ifEmpty { hardware.hwModelSlug }

        // ── Primary: .mt.json manifest (2.7.17+) ────────────────────────────
        when (val resolution = resolveFromManifest(version, target, release, hardware, onProgress)) {
            is ManifestResolution.Verified -> return resolution.artifact
            ManifestResolution.Rejected -> return null
            ManifestResolution.Unavailable -> Unit
        }

        // ── Fallback 1: bare app image `-update.bin` (unambiguous OTA image when published; required for pre-2.7.17,
        //    whose plain `.bin` is a merged bootloader+app image that esp_ota_end rejects) ──
        val updateFilename = "firmware-$target-$version-update.bin"
        retrieveArtifact(
            release = release,
            hardware = hardware,
            onProgress = onProgress,
            fileSuffix = "-update.bin",
            internalFileExtension = "-update.bin",
            preferredFilename = updateFilename,
        )
            ?.let {
                return it
            }

        // ── Fallback 2: plain `firmware-<target>-<version>.bin` (the app image on 2.7.17+) ──
        val currentFilename = "firmware-$target-$version.bin"
        retrieveArtifact(
            release = release,
            hardware = hardware,
            onProgress = onProgress,
            fileSuffix = ".bin",
            internalFileExtension = ".bin",
            preferredFilename = currentFilename,
        )
            ?.let {
                return it
            }

        // ── Fallback 3: any matching .bin from the release zip ───────────────
        return retrieveArtifact(
            release = release,
            hardware = hardware,
            onProgress = onProgress,
            fileSuffix = ".bin",
            internalFileExtension = ".bin",
        )
    }

    /** The merged `.factory.bin` of a release, for a clean install of an ESP32 over the cable. */
    open suspend fun retrieveEsp32FactoryFirmware(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? {
        val version = release.id.removePrefix("v")
        val target = hardware.platformioTarget.ifEmpty { hardware.hwModelSlug }
        Logger.i { "ESP32 clean install: looking for the factory image of $target $version" }
        return retrieveArtifact(
            release = release,
            hardware = hardware,
            onProgress = onProgress,
            fileSuffix = ".factory.bin",
            internalFileExtension = ".factory.bin",
            preferredFilename = "firmware-$target-$version.factory.bin",
        )
    }

    // ── Manifest resolution ──────────────────────────────────────────────────

    private sealed interface ManifestResolution {
        /** The manifest named the image and the download passed its checks. */
        data class Verified(val artifact: FirmwareArtifact) : ManifestResolution

        /** The manifest named the image and the download failed its checks; the file is already deleted. */
        data object Rejected : ManifestResolution

        /** No usable manifest entry, or its image could not be downloaded; the filename fallbacks apply. */
        data object Unavailable : ManifestResolution
    }

    @Suppress("ReturnCount")
    private suspend fun resolveFromManifest(
        version: String,
        target: String,
        release: FirmwareRelease,
        hardware: DeviceHardware,
        onProgress: (Float) -> Unit,
    ): ManifestResolution {
        // Our releases publish no manifest; the file names and digests are enough.
        if (release.releaseType == FirmwareReleaseType.MTSW) return ManifestResolution.Unavailable
        val manifestUrl = "${release.artifactBaseUrl}/firmware-$target-$version.mt.json"

        val text = fileHandler.fetchText(manifestUrl)
        if (text == null) {
            Logger.d { "Manifest not available at $manifestUrl — falling back to filename heuristics" }
            return ManifestResolution.Unavailable
        }

        val manifest =
            try {
                manifestJson.decodeFromString<FirmwareManifest>(text)
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "Failed to parse manifest from $manifestUrl" }
                return ManifestResolution.Unavailable
            }

        val otaEntry = manifest.files.firstOrNull { it.partName == OTA_PART_NAME }
        if (otaEntry == null) {
            Logger.w { "Manifest has no '$OTA_PART_NAME' entry — files: ${manifest.files.map { it.partName }}" }
            return ManifestResolution.Unavailable
        }

        Logger.i { "Manifest resolved OTA firmware: ${otaEntry.name} (${otaEntry.bytes} bytes, md5=${otaEntry.md5})" }

        val artifact =
            retrieveArtifact(
                release = release,
                hardware = hardware,
                onProgress = onProgress,
                fileSuffix = ".bin",
                internalFileExtension = ".bin",
                preferredFilename = otaEntry.name,
            ) ?: return ManifestResolution.Unavailable

        // A mismatch is terminal: no fallback may supply an image the manifest rejected. Failing here also beats
        // rebooting the device into OTA mode, which tears down the mesh link, only to fail device-side verification.
        if (!verifyAgainstManifest(artifact, otaEntry)) {
            fileHandler.deleteFile(artifact)
            return ManifestResolution.Rejected
        }
        return ManifestResolution.Verified(artifact)
    }

    /**
     * Check a downloaded `.bin` against the manifest entry's [FirmwareManifestFile.bytes] and
     * [FirmwareManifestFile.md5] (each enforced only when the manifest actually carries it). The md5 read is skipped
     * when the size already fails, avoiding a full re-read of a known-wrong file.
     */
    private suspend fun verifyAgainstManifest(artifact: FirmwareArtifact, entry: FirmwareManifestFile): Boolean {
        val sizeOk = entry.bytes <= 0 || fileHandler.getFileSize(artifact) == entry.bytes
        val md5Ok =
            !sizeOk ||
                entry.md5.isBlank() ||
                FirmwareHashUtil.calculateMd5Hex(fileHandler.readBytes(artifact)).equals(entry.md5, ignoreCase = true)
        if (!sizeOk || !md5Ok) {
            Logger.w {
                "Manifest integrity check failed for ${entry.name} " +
                    "(expected ${entry.bytes} bytes, md5=${entry.md5}; sizeOk=$sizeOk, md5Ok=$md5Ok)"
            }
        }
        return sizeOk && md5Ok
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    @Suppress("ReturnCount")
    private suspend fun retrieveArtifact(
        release: FirmwareRelease,
        hardware: DeviceHardware,
        onProgress: (Float) -> Unit,
        fileSuffix: String,
        internalFileExtension: String,
        preferredFilename: String? = null,
    ): FirmwareArtifact? {
        val version = release.id.removePrefix("v")
        val target = hardware.platformioTarget.ifEmpty { hardware.hwModelSlug }
        val ours = release.releaseType == FirmwareReleaseType.MTSW
        val plain = preferredFilename ?: "firmware-$target-$version$fileSuffix"
        val filename = if (ours) "$MTSW_FIRMWARE_PREFIX$plain" else plain
        savedFirmware(filename)?.let {
            return it
        }
        val directUrl = "${release.artifactBaseUrl}/$filename"
        // Our releases list their files with digests: nothing else is asked for, and a wrong file is refused.
        if (ours) return release.assets[filename]?.let { downloadChecked(directUrl, filename, it, onProgress) }

        if (fileHandler.checkUrlExists(directUrl)) {
            try {
                fileHandler.downloadFile(directUrl, filename, onProgress)?.let {
                    return it
                }
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "Direct download for $filename failed, falling back to release zip" }
            }
        }

        // Nightly builds publish no release zip, so a failed direct download is terminal for them.
        val downloadedZip =
            if (release.zipUrl.isBlank()) {
                Logger.w { "No release zip for ${release.id}; direct download of $filename was the only source" }
                null
            } else {
                val zipUrl = resolveZipUrl(release.zipUrl, hardware.architecture)
                try {
                    fileHandler.downloadFile(zipUrl, "firmware_release.zip", onProgress)
                } catch (e: CancellationException) {
                    throw e
                } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                    Logger.w(e) { "Release zip download failed for ${release.id}" }
                    null
                }
            }
        return downloadedZip?.let {
            fileHandler.extractFirmwareFromZip(it, hardware, internalFileExtension, preferredFilename)
        }
    }

    @Suppress("ReturnCount")
    private suspend fun downloadChecked(
        url: String,
        fileName: String,
        sha256: String,
        onProgress: (Float) -> Unit,
    ): FirmwareArtifact? {
        val artifact =
            try {
                fileHandler.downloadFile(url, fileName, onProgress)
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.w(e) { "Download of $fileName failed" }
                null
            } ?: return null
        if (sha256.isNotBlank() && !sha256Of(fileHandler.readBytes(artifact)).equals(sha256, ignoreCase = true)) {
            Logger.e { "MT_SW_FIRMWARE file $fileName digest mismatch (expected $sha256)" }
            fileHandler.deleteFile(artifact)
            return null
        }
        return artifact
    }

    /** A copy saved by the user for use without internet. */
    private suspend fun savedFirmware(fileName: String): FirmwareArtifact? = safeCatching {
        fileHandler.keptFile(savedFirmwareFile(fileName))?.let { uri ->
            Logger.i { "Saved firmware: using the saved $fileName, no download" }
            fileHandler.importFromUri(uri)?.copy(fileName = fileName)
        }
    }
        .onFailure { Logger.w(it) { "Saved firmware: could not read $fileName" } }
        .getOrNull()

    /**
     * Base URL holding this release's artifacts. Nightly builds sit flat at the root of the nightly host; stable and
     * alpha use a per-version directory on the release host. Structurally the same split as the web flasher's
     * `getFirmwareBaseUrl`.
     *
     * A release must resolve against the host its version came from. The two buckets track different firmware commits,
     * so a filename built from the other host's version does not exist.
     */
    private val FirmwareRelease.artifactBaseUrl: String
        get() =
            if (releaseType == FirmwareReleaseType.MTSW) {
                downloadBase
            } else if (releaseType == FirmwareReleaseType.NIGHTLY) {
                HttpClientDefaults.NIGHTLY_BASE_URL
            } else {
                "${HttpClientDefaults.RELEASE_BASE_URL}/${id.removePrefix("v")}"
            }

    private fun resolveZipUrl(url: String, targetArch: String): String {
        for (arch in KNOWN_ARCHS) {
            if (url.contains(arch, ignoreCase = true)) {
                return url.replace(arch, targetArch.lowercase(), ignoreCase = true)
            }
        }
        return url
    }
}
