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
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import io.ktor.client.HttpClient
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.AppDataRoot
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.ioDispatcher
import org.meshtastic.core.common.util.safeCatching
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.net.URI
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.zip.Deflater
import java.util.zip.DeflaterOutputStream

@Suppress("TooManyFunctions")
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class, binding = binding<FirmwareFileHandler>())
class JvmFirmwareFileHandler(client: HttpClient) :
    BaseFirmwareFileHandler(client, File(System.getProperty("java.io.tmpdir"), "meshtastic/firmware_update")) {

    override fun openUri(uri: CommonUri): InputStream? = uri.toLocalFileOrNull()?.inputStream()

    override suspend fun getFileSize(file: FirmwareArtifact): Long =
        withContext(ioDispatcher) { file.toLocalFileOrNull()?.takeIf { it.exists() }?.length() ?: 0L }

    override suspend fun readBytes(artifact: FirmwareArtifact): ByteArray = withContext(ioDispatcher) {
        val file =
            artifact.toLocalFileOrNull() ?: throw IOException("Cannot resolve artifact to file: ${artifact.uri}")
        file.readBytes()
    }

    override suspend fun importFromUri(uri: CommonUri): FirmwareArtifact? = withContext(ioDispatcher) {
        val sourceFile = uri.toLocalFileOrNull() ?: return@withContext null
        if (!sourceFile.exists()) return@withContext null
        if (!tempDir.exists()) tempDir.mkdirs()
        val dest = File(tempDir, "ota_firmware.bin")
        sourceFile.copyTo(dest, overwrite = true)
        dest.toFirmwareArtifact()
    }

    override suspend fun getDisplayName(uri: CommonUri): String? = withContext(ioDispatcher) {
        val localFile = uri.toLocalFileOrNull()
        localFile?.name?.takeIf { it.isNotBlank() }
            ?: run {
                val scheme = runCatching { URI(uri.toString()).scheme }.getOrNull()
                if (scheme == "file") {
                    uri.pathSegments.lastOrNull()?.takeIf { it.isNotBlank() }
                } else {
                    null
                }
            }
    }

    /**
     * Fully expands [artifact] into memory, keyed by entry name.
     *
     * Shares [extractZipEntriesBounded] with the Android handler, so both apply the same bounds.
     */
    override suspend fun extractZipEntries(artifact: FirmwareArtifact): Map<String, ByteArray> =
        withContext(ioDispatcher) {
            val file = artifact.toLocalFileOrNull() ?: throw IOException("Cannot resolve artifact: ${artifact.uri}")
            require(file.length() <= MAX_FIRMWARE_ZIP_BYTES) {
                "Firmware archive is ${file.length()} bytes, over the $MAX_FIRMWARE_ZIP_BYTES limit"
            }
            file.inputStream().use { extractZipEntriesBounded(it) }
        }

    override suspend fun writeBytes(bytes: ByteArray, destinationUri: CommonUri): Unit = withContext(ioDispatcher) {
        val file = destinationUri.toLocalFileOrNull() ?: throw IOException("Cannot open destination URI")
        file.writeBytes(bytes)
    }

    override suspend fun deflate(bytes: ByteArray): ByteArray = withContext(ioDispatcher) {
        val out = ByteArrayOutputStream()
        DeflaterOutputStream(out, Deflater(Deflater.BEST_COMPRESSION)).use { it.write(bytes) }
        out.toByteArray()
    }

    override suspend fun keepBytes(name: String, bytes: ByteArray): Unit = withContext(ioDispatcher) {
        val folder = File(AppDataRoot.dir, "bootloader")
        folder.mkdirs()
        File(folder, name).writeBytes(bytes)
    }

    override suspend fun keptFile(name: String): CommonUri? = withContext(ioDispatcher) {
        val file = File(File(AppDataRoot.dir, "bootloader"), name)
        if (file.isFile) CommonUri.parse(file.toURI().toString()) else null
    }

    override suspend fun deleteKept(name: String): Unit = withContext(ioDispatcher) {
        File(File(AppDataRoot.dir, "bootloader"), name).delete()
    }

    override suspend fun storeBackup(name: String, bytes: ByteArray): String = withContext(ioDispatcher) {
        val folder = File(AppDataRoot.dir, "kopie")
        folder.mkdirs()
        File(folder, name).apply { writeBytes(bytes) }.absolutePath
    }

    override suspend fun copyToUri(source: FirmwareArtifact, destinationUri: CommonUri): Long =
        withContext(ioDispatcher) {
            val sourceFile = source.toLocalFileOrNull() ?: throw IOException("Cannot open source URI")
            val destinationFile = destinationUri.toLocalFileOrNull() ?: throw IOException("Cannot open destination URI")
            destinationFile.parentFile?.mkdirs()
            Files.copy(sourceFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING)
            destinationFile.length()
        }

    /**
     * An update drive is recognised by its `INFO_UF2.TXT` and its tiny size, so a folder on a computer disk that merely
     * holds a copy of that file is refused.
     */
    override suspend fun isRemovableDestination(destinationUri: CommonUri): Boolean = withContext(ioDispatcher) {
        val dir = destinationUri.toLocalFileOrNull()
        val size = dir?.takeIf { it.isDirectory }?.totalSpace ?: 0L
        val isUpdateDrive =
            dir != null && File(dir, "INFO_UF2.TXT").isFile && size in 1..MAX_UPDATE_DRIVE_BYTES
        Logger.i { "UF2 drive check: update drive=$isUpdateDrive, size=$size bytes" }
        isUpdateDrive
    }

    override suspend fun isDestinationReadable(destinationUri: CommonUri): Boolean =
        withContext(ioDispatcher) { destinationUri.toLocalFileOrNull()?.canRead() == true }

    /**
     * Directory-based equivalents of the Android tree operations. Used by the desktop erase and bootloader sequence.
     */
    override suspend fun readSiblingText(treeUri: CommonUri, fileName: String): String? = withContext(ioDispatcher) {
        val dir = treeUri.toLocalFileOrNull() ?: return@withContext null
        dir.listFiles()
            ?.firstOrNull { it.name.equals(fileName, ignoreCase = true) }
            ?.let { file -> safeCatching { file.readText() }.getOrNull() }
    }

    override suspend fun createDocumentInTree(treeUri: CommonUri, fileName: String, mimeType: String): CommonUri? =
        withContext(ioDispatcher) {
            val dir = treeUri.toLocalFileOrNull() ?: return@withContext null
            safeCatching {
                dir.mkdirs()
                val target = File(dir, fileName)
                target.createNewFile()
                CommonUri.parse(target.toURI().toString())
            }
                .getOrNull()
        }
}

/** UF2 update drives are a few dozen MB; anything larger is a real disk. */
private const val MAX_UPDATE_DRIVE_BYTES = 256L * 1024 * 1024
