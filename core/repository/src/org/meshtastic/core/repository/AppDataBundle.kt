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
package org.meshtastic.core.repository

import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString.Companion.encodeUtf8
import okio.IOException
import org.meshtastic.core.common.util.safeCatching

/**
 * MT_SW: data the user keeps outside the database and the settings, as files of "Kopia danych aplikacji". A path is
 * relative, with `/` on every platform (`trips/<hike>/<file>`, `assistant/chats/<id>.json`); its first part says which
 * kind of data it is. Each kind is one implementation, so the file is the same on every platform.
 */
interface AppDataFiles {
    /** Whether [path] is one of this kind. */
    fun owns(path: String): Boolean

    /** The paths of all the files to save. */
    suspend fun paths(): List<String>

    suspend fun read(path: String): ByteArray

    /** Puts a file of a backup aside; nothing the user sees changes until [commit]. */
    fun stage(path: String, bytes: ByteArray)

    /** Brings the staged files in: what the backup has replaces the same thing here, everything else stays. */
    suspend fun commit()

    /** Forgets the staged files. */
    fun discard()
}

/** All the kinds together. A file of a kind this version does not know (a newer backup) is left out. */
class CombinedAppDataFiles(private val parts: Set<AppDataFiles>) : AppDataFiles {
    override fun owns(path: String): Boolean = parts.any { it.owns(path) }

    override suspend fun paths(): List<String> = parts.flatMap { it.paths() }.sorted()

    override suspend fun read(path: String): ByteArray = parts.first { it.owns(path) }.read(path)

    override fun stage(path: String, bytes: ByteArray) {
        parts.firstOrNull { it.owns(path) }?.stage(path, bytes)
    }

    /** One kind that fails does not stop the others; the first failure is thrown afterwards. */
    override suspend fun commit() {
        val failures = parts.mapNotNull { part -> safeCatching { part.commit() }.exceptionOrNull() }
        failures.firstOrNull()?.let { throw it }
    }

    override fun discard() = parts.forEach { it.discard() }
}

/**
 * MT_SW: the file of "Kopia danych aplikacji". It holds all the app settings (the same JSON as the settings backup),
 * the user's files (hikes) and the radio's database, so one file brings back everything. A plain database file from an
 * older version has no header and is still accepted everywhere a backup is read.
 *
 * Without files the header is the first version (`MTSWBK01`: settings, database), which older versions of the app can
 * read. With files it is `MTSWBK02`: settings, then each file as path length, path, content length and content, then a
 * path length of 0, then the database.
 */
object AppDataBundle {
    private val MAGIC = "MTSWBK01\n".encodeUtf8()
    private val MAGIC_WITH_FILES = "MTSWBK02\n".encodeUtf8()
    private const val MAX_SETTINGS_BYTES = 16 * 1024 * 1024
    private const val MAX_PATH_BYTES = 1024
    private const val MAX_FILE_BYTES = 64L * 1024 * 1024

    /** Writes the settings and the [files]; the database follows straight after. */
    suspend fun writeHeader(sink: BufferedSink, settingsJson: ByteArray, files: AppDataFiles? = null) {
        val paths = files?.paths().orEmpty()
        sink.write(if (paths.isEmpty()) MAGIC else MAGIC_WITH_FILES)
        sink.writeInt(settingsJson.size)
        sink.write(settingsJson)
        if (files == null || paths.isEmpty()) return
        for (path in paths) {
            val name = path.encodeUtf8()
            val content = files.read(path)
            sink.writeInt(name.size)
            sink.write(name)
            sink.writeLong(content.size.toLong())
            sink.write(content)
            sink.emitCompleteSegments()
        }
        sink.writeInt(0)
    }

    /**
     * Reads and removes the header from [source], leaving the database as the rest of it. Each file of the backup is
     * handed to [onFile]. Returns the settings, or null when [source] is a plain database without a header (nothing is
     * consumed then).
     */
    fun readHeader(source: BufferedSource, onFile: (String, ByteArray) -> Unit = { _, _ -> }): ByteArray? {
        val withFiles = source.rangeEquals(0, MAGIC_WITH_FILES)
        if (!withFiles && !source.rangeEquals(0, MAGIC)) return null
        source.skip(MAGIC.size.toLong())
        val size = source.readInt()
        if (size < 0 || size > MAX_SETTINGS_BYTES) throw IOException("Damaged settings part of the backup")
        val settings = source.readByteArray(size.toLong())
        if (withFiles) readFiles(source, onFile)
        return settings
    }

    private fun readFiles(source: BufferedSource, onFile: (String, ByteArray) -> Unit) {
        while (true) {
            val nameSize = source.readInt()
            if (nameSize == 0) return
            if (nameSize < 0 || nameSize > MAX_PATH_BYTES) throw IOException("Damaged files part of the backup")
            val path = source.readUtf8(nameSize.toLong())
            val size = source.readLong()
            if (size < 0 || size > MAX_FILE_BYTES) throw IOException("Damaged files part of the backup")
            onFile(path, source.readByteArray(size))
        }
    }
}
