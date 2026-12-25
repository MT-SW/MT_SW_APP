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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import okio.BufferedSink
import okio.BufferedSource
import okio.buffer
import okio.sink
import okio.source
import org.meshtastic.core.common.AppDataRoot
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.ProfileWindows
import org.meshtastic.core.common.profile.RadioClaims
import java.io.File
import java.io.RandomAccessFile
import java.lang.management.ManagementFactory
import java.nio.channels.FileChannel
import java.nio.channels.FileLock
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.security.MessageDigest

private const val PROFILE_ARG = "--profile="
private const val HANDOFF = "handoff"
private const val PENDING = "handoff.pending"
private const val WAIT_STEP_MS = 200L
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
 * One lock file per device, in a folder all the windows share. The system drops the lock when a window ends, also after
 * a crash. The file is named by a hash, so no address is written to disk.
 */
internal object DesktopRadioClaims : RadioClaims {
    private val held = mutableMapOf<String, Pair<FileChannel, FileLock>>()
    private val blocked = MutableStateFlow<Set<String>>(emptySet())
    override val heldElsewhere: StateFlow<Set<String>> = blocked

    @Synchronized
    private fun take(address: String): Boolean {
        if (address in held) return true
        return runCatching {
            val folder = File(AppDataRoot.defaultDir, AppDataRoot.RADIO_LOCKS).also { it.mkdirs() }
            val channel = RandomAccessFile(File(folder, hash(address)), "rw").channel
            val lock = channel.tryLock()
            if (lock == null) {
                channel.close()
                false
            } else {
                held[address] = channel to lock
                true
            }
        }
            .onFailure { Logger.w(it) { "The one-window check of a device failed; it is opened anyway" } }
            .getOrDefault(true)
    }

    override suspend fun claim(address: String): Boolean {
        val taken = take(address)
        blocked.update { if (taken) it - address else it + address }
        if (!taken) Logger.i { "A device is in use by another window" }
        return taken
    }

    @Synchronized
    override fun release(address: String) {
        held.remove(address)?.let { (channel, lock) ->
            val _ = runCatching {
                lock.release()
                channel.close()
            }
        }
    }

    private fun hash(address: String): String = MessageDigest.getInstance("SHA-256")
        .digest(address.uppercase().toByteArray())
        .joinToString("") { "%02x".format(it) }
}
