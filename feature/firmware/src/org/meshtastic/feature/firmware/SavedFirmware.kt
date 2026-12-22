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
import org.meshtastic.core.model.FirmwareRelease
import org.meshtastic.core.model.FirmwareReleaseType

/** How many firmware releases, original or ours, can be saved for use without internet. */
internal const val MAX_SAVED_FIRMWARE = 5

private const val INDEX_NAME = "saved-firmware.json"

/** Name under which a saved firmware file is kept. */
internal fun savedFirmwareFile(fileName: String) = "savedfw-$fileName"

/** One release saved for one model. */
@Serializable
data class SavedFirmware(
    val target: String,
    val name: String,
    val version: String,
    val title: String,
    val zipUrl: String,
    val channel: String,
    val files: List<String>,
    /** Our own releases: where their files are and their digests, so a saved one can still be used. */
    val downloadBase: String = "",
    val assets: Map<String, String> = emptyMap(),
) {
    val releaseType: FirmwareReleaseType
        get() = FirmwareReleaseType.entries.firstOrNull { it.name == channel } ?: FirmwareReleaseType.STABLE

    fun toRelease() =
        FirmwareRelease(
            id = version,
            title = title,
            zipUrl = zipUrl,
            releaseNotes = "",
            releaseType = releaseType,
            downloadBase = downloadBase,
            assets = assets,
        )
}

/** What the saved firmware part of the dialog shows. */
data class SavedFirmwareState(
    val saved: List<SavedFirmware> = emptyList(),
    val models: List<DeviceHardware> = emptyList(),
    /** Official releases to choose from; empty without internet. */
    val releases: List<FirmwareRelease> = emptyList(),
    val busy: Boolean = false,
)

private val indexJson = Json { ignoreUnknownKeys = true }

internal class SavedFirmwareStore(
    private val fileHandler: FirmwareFileHandler,
    private val retriever: FirmwareRetriever,
) {

    suspend fun load(): List<SavedFirmware> = safeCatching {
        fileHandler.keptFile(INDEX_NAME)?.let {
            indexJson.decodeFromString<List<SavedFirmware>>(
                fileHandler.readBytes(FirmwareArtifact(it)).decodeToString(),
            )
        }
    }
        .onFailure { Logger.w(it) { "Saved firmware: unreadable list" } }
        .getOrNull()
        .orEmpty()

    /** Downloads every file an update of [model] can need: for the cable and, where there is one, for Bluetooth. */
    suspend fun save(model: DeviceHardware, release: FirmwareRelease) {
        val target = model.platformioTarget
        val others = load().filterNot { it.target == target && it.version == release.id }
        if (others.size >= MAX_SAVED_FIRMWARE) {
            Logger.w { "Saved firmware: all $MAX_SAVED_FIRMWARE places are taken" }
            return
        }
        val first =
            if (model.isEsp32Arc) {
                retriever.retrieveEsp32Firmware(release, model) {}
            } else {
                retriever.retrieveUsbFirmware(release, model) {}
            }
        val main = first?.let { keep(it) }
        if (main == null) {
            Logger.w { "Saved firmware: $target ${release.id} could not be downloaded" }
            return
        }
        val second =
            when {
                model.isEsp32Arc -> retriever.retrieveEsp32FactoryFirmware(release, model) {}
                model.isNrf52Arc -> retriever.retrieveOtaFirmware(release, model) {}
                else -> null
            }
        val files = listOfNotNull(main, second?.let { keep(it) })
        val entry =
            SavedFirmware(
                target = target,
                name = model.displayName,
                version = release.id,
                title = release.title,
                zipUrl = release.zipUrl,
                channel = release.releaseType.name,
                files = files,
                downloadBase = release.downloadBase,
                assets = release.assets,
            )
        write(others + entry)
        Logger.i { "Saved firmware: $target ${release.id} saved, ${files.size} file(s)" }
    }

    suspend fun remove(item: SavedFirmware) {
        item.files.forEach { fileHandler.deleteKept(it) }
        write(load().filterNot { it.target == item.target && it.version == item.version })
        Logger.i { "Saved firmware: ${item.target} ${item.version} removed" }
    }

    private suspend fun keep(artifact: FirmwareArtifact): String? {
        val fileName = artifact.fileName ?: return null
        val name = savedFirmwareFile(fileName)
        fileHandler.keepBytes(name, fileHandler.readBytes(artifact))
        if (artifact.isTemporary) fileHandler.deleteFile(artifact)
        return name
    }

    private suspend fun write(list: List<SavedFirmware>) =
        fileHandler.keepBytes(INDEX_NAME, indexJson.encodeToString(list).encodeToByteArray())
}
