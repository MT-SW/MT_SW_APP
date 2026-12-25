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
package org.meshtastic.desktop

import co.touchlab.kermit.Logger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import okio.BufferedSink
import okio.BufferedSource
import okio.buffer
import okio.sink
import okio.source
import org.meshtastic.core.common.AppDataRoot
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.LockedRadioClaims
import org.meshtastic.core.common.profile.ProfileWindows
import org.meshtastic.core.common.profile.RadioLink
import org.meshtastic.core.common.profile.RadioRequest
import java.io.File
import java.io.RandomAccessFile
import java.lang.management.ManagementFactory
import java.nio.channels.FileChannel
import java.nio.channels.FileLock
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.security.MessageDigest
import java.util.concurrent.ConcurrentHashMap

private const val PROFILE_ARG = "--profile="
private const val HANDOFF = "handoff"
private const val PENDING = "handoff.pending"
private const val WAIT_STEP_MS = 200L
private const val CLOSE_FILE = "close-requested"
private const val CLOSE_CHECK_MS = 500L
private const val WAIT_STEPS = 600
private val PROFILE_NUMBERS = 1..9

/** The extra profile named on the command line, or the main one. */
internal fun profileArgument(args: Array<String>): Int = args
    .firstOrNull { it.startsWith(PROFILE_ARG) }
    ?.removePrefix(PROFILE_ARG)
    ?.toIntOrNull()
    ?.takeIf { it in PROFILE_NUMBERS }
    ?: AppProfiles.MAIN

/** A profile is one more copy of the program, started with its number; its data is a folder of its own. */
internal object DesktopProfileWindows : ProfileWindows {
    override val opensTabs = false

    /** Ends this copy of the program; published by the running application. */
    var exit: () -> Unit = {}

    override fun close() = exit()

    override suspend fun askToClose(profile: Int) {
        withContext(Dispatchers.IO) {
            runCatching { File(AppDataRoot.profileDir(profile), CLOSE_FILE).writeText("") }
                .onFailure { Logger.w(it) { "Profile $profile: could not be asked to close" } }
        }
    }

    override val closeRequests: Flow<Unit> = flow {
        val file = File(AppDataRoot.dir, CLOSE_FILE)
        // Left for an earlier window of this profile.
        file.delete()
        while (!file.delete()) delay(CLOSE_CHECK_MS)
        emit(Unit)
    }
        .flowOn(Dispatchers.IO)

    override suspend fun isOpen(profile: Int): Boolean = AppDataRoot.isLocked(AppDataRoot.profileLock(profile))

    override fun open(profile: Int) {
        runCatching {
            val dir = AppDataRoot.profileDir(profile).also { it.mkdirs() }
            File(dir, PENDING).writeText("")
            val process = ProcessBuilder(startCommand() + "$PROFILE_ARG$profile")
                .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                .redirectError(ProcessBuilder.Redirect.DISCARD)
            process.start()
            Logger.i { "Profile $profile: a new window was started" }
        }
            .onFailure { Logger.w(it) { "Profile $profile: the window could not be started" } }
    }

    /** The installed program's own launcher; started from the sources, the same Java with the same classpath. */
    private fun startCommand(): List<String> {
        DesktopAutostart.launcherPath()?.let { path ->
            val name = File(path).name.lowercase().removeSuffix(".exe")
            if (name != "java" && name != "javaw") return listOf(path)
        }
        val java = File(File(System.getProperty("java.home"), "bin"), "java").path
        val options = ManagementFactory.getRuntimeMXBean().inputArguments.filterNot { it.startsWith("-agentlib") }
        return listOf(java) + options +
            listOf("-cp", System.getProperty("java.class.path"), "org.meshtastic.desktop.MainKt")
    }

    override suspend fun writeHandoff(profile: Int, write: suspend (BufferedSink) -> Unit) {
        withContext(Dispatchers.IO) {
            val dir = AppDataRoot.profileDir(profile).also { it.mkdirs() }
            val part = File(dir, "$HANDOFF.part")
            try {
                part.sink().buffer().use { write(it) }
                Files.move(part.toPath(), File(dir, HANDOFF).toPath(), StandardCopyOption.REPLACE_EXISTING)
            } finally {
                part.delete()
                File(dir, PENDING).delete()
            }
        }
    }

    override suspend fun readHandoff(read: suspend (BufferedSource) -> Unit): Boolean = withContext(Dispatchers.IO) {
        val dir = AppDataRoot.dir
        var steps = 0
        while (File(dir, PENDING).exists() && steps++ < WAIT_STEPS) delay(WAIT_STEP_MS)
        val file = File(dir, HANDOFF)
        if (!file.isFile) return@withContext false
        try {
            file.source().buffer().use { read(it) }
        } finally {
            file.delete()
        }
        true
    }
}

/**
 * One lock file per device, in a folder all the windows share, with the address beside it so that the others can name
 * what is taken. The system drops the lock when a window ends, also after a crash. A file this process has locked is
 * never opened a second time: on some systems closing that would drop the lock.
 */
internal object DesktopRadioClaims : LockedRadioClaims() {
    private val locks = ConcurrentHashMap<String, Pair<FileChannel, FileLock>>()

    private val folder: File
        get() = File(AppDataRoot.defaultDir, AppDataRoot.RADIO_LOCKS)

    override suspend fun lock(key: String): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            folder.mkdirs()
            val name = hash(key)
            val channel = RandomAccessFile(File(folder, name), "rw").channel
            // Another window looking at the file holds it for a moment, so one refusal is not an answer.
            val lock = channel.tryLock() ?: run {
                delay(RETRY_MS)
                channel.tryLock()
            }
            if (lock == null) {
                channel.close()
                false
            } else {
                locks[key] = channel to lock
                // A request left for an earlier holder is not meant for this one.
                File(folder, name + ASK).delete()
                File(folder, name + LINK).delete()
                File(folder, name + ADDRESS).writeText(key)
                true
            }
        }
            .onFailure { Logger.w(it) { "The one-window check of a device failed; it is opened anyway" } }
            .getOrDefault(true)
    }

    override fun unlock(key: String) {
        locks.remove(key)?.let { (channel, lock) ->
            val _ = runCatching {
                File(folder, hash(key) + ADDRESS).delete()
                lock.release()
                channel.close()
            }
        }
    }

    override suspend fun lockedByOthers(own: Set<String>): Set<String> = withContext(Dispatchers.IO) {
        val mine = own.map { hash(it) }.toSet()
        folder
            .listFiles { file -> file.name.endsWith(ADDRESS) && file.name.removeSuffix(ADDRESS) !in mine }
            .orEmpty()
            .filter { AppDataRoot.isLocked(File(folder, it.name.removeSuffix(ADDRESS))) }
            .mapNotNull { runCatching { it.readText() }.getOrNull() }
            .toSet()
    }

    override suspend fun post(key: String, disconnect: Boolean) {
        withContext(Dispatchers.IO) {
            runCatching { File(folder, hash(key) + ASK).writeText(if (disconnect) DISCONNECT else CLOSE) }
                .onFailure { Logger.w(it) { "The other window could not be asked to close" } }
        }
    }

    override suspend fun incoming(own: Set<String>): List<RadioRequest> = withContext(Dispatchers.IO) {
        own.mapNotNull { key ->
            val file = File(folder, hash(key) + ASK)
            if (!file.isFile) return@mapNotNull null
            val text = runCatching { file.readText() }.getOrNull()
            file.delete()
            text?.let { RadioRequest(key, disconnect = it == DISCONNECT) }
        }
    }

    override suspend fun writeLinks(links: Map<String, RadioLink>) {
        withContext(Dispatchers.IO) {
            links.forEach { (key, link) ->
                val _ = runCatching { File(folder, hash(key) + LINK).writeText(link.name) }
            }
        }
    }

    override suspend fun readLinks(keys: Set<String>): Map<String, RadioLink> = withContext(Dispatchers.IO) {
        keys.mapNotNull { key ->
            val text = runCatching { File(folder, hash(key) + LINK).readText() }.getOrNull()
            RadioLink.entries.firstOrNull { it.name == text }?.let { key to it }
        }
            .toMap()
    }

    override suspend fun writePlaces(text: String) {
        withContext(Dispatchers.IO) {
            val _ = runCatching { File(folder, PLACES).writeText(text) }
        }
    }

    override suspend fun readPlaces(): String? =
        withContext(Dispatchers.IO) { runCatching { File(folder, PLACES).readText() }.getOrNull() }

    private fun hash(key: String): String = MessageDigest.getInstance("SHA-256")
        .digest(key.toByteArray())
        .joinToString("") { "%02x".format(it) }

    private const val ADDRESS = ".device"
    private const val ASK = ".ask"
    private const val LINK = ".link"
    private const val PLACES = "places"
    private const val CLOSE = "close"
    private const val DISCONNECT = "disconnect"
    private const val RETRY_MS = 100L
}
