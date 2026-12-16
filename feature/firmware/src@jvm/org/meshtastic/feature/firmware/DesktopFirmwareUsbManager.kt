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
import com.fazecast.jSerialComm.SerialPort
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.ioDispatcher
import org.meshtastic.feature.firmware.esp32usb.Esp32SerialPort
import java.io.File

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class, binding = binding<FirmwareUsbManager>())
class DesktopFirmwareUsbManager : NoMaintenanceFirmwareUsbManager() {
    /** Factory erase and bootloader upgrade run here too; the plain update still saves the file as before. */
    override val supportsUf2Maintenance: Boolean = true

    override val picksDriveForUpdate: Boolean = false

    /** Emits once an update drive that was mounted is gone, or at once when it has already restarted. */
    override fun deviceDetachFlow(): Flow<Unit> = flow {
        val before = withContext(ioDispatcher) { mountedUpdateDrives() }
        while (before.isNotEmpty() && withContext(ioDispatcher) { mountedUpdateDrives().containsAll(before) }) {
            delay(DETACH_POLL_MS)
        }
        Logger.i { "UF2 maintenance: update drive gone, watched=${before.size}" }
        emit(Unit)
    }

    override suspend fun serialPortKeys(): Set<String> =
        withContext(ioDispatcher) { SerialPort.getCommPorts().map { it.systemPortPath }.toSet() }

    override suspend fun unblockCdcPort(excluding: Set<String>, waitMillis: Long, holdMillis: Long): Boolean =
        withContext(ioDispatcher) {
            var waited = 0L
            var opened = false
            while (!opened && waited <= waitMillis) {
                val port = SerialPort.getCommPorts().firstOrNull { it.systemPortPath !in excluding }
                if (port != null && port.openPort()) {
                    port.setDTR()
                    delay(holdMillis)
                    port.closePort()
                    opened = true
                } else {
                    delay(DETACH_POLL_MS)
                    waited += DETACH_POLL_MS
                }
            }
            Logger.i { "UF2 maintenance: serial port unblock, opened=$opened after $waited ms" }
            opened
        }

    /** Polls the written file and its drive: the UF2 bootloader unmounts the drive once it has taken the file. */
    override fun volumeDetachFlow(destination: CommonUri): Flow<Unit> = flow {
        val file = runCatching {
            java.net.URI(destination.toString()).takeIf { it.scheme == "file" }?.let(::File)
        }
            .getOrNull()
        val volume = file?.parentFile
        if (file == null || volume == null) {
            Logger.w { "UF2: the written file has no local path, not waiting for the drive to go away" }
            return@flow
        }
        while (file.exists() && volume.exists()) delay(DETACH_POLL_MS)
        Logger.i { "UF2: the drive is gone, the bootloader took the file" }
        emit(Unit)
    }

    override val supportsEsp32Usb: Boolean = true

    override suspend fun serialPortChoices(): List<SerialPortChoice> = withContext(ioDispatcher) {
        val windows = System.getProperty("os.name").orEmpty().startsWith("Windows", ignoreCase = true)
        val mac = System.getProperty("os.name").orEmpty().startsWith("Mac", ignoreCase = true)
        val ports = SerialPort.getCommPorts().toList()
        // macOS lists every port twice (tty.* and cu.*); cu.* is the one to open for a device that is not dialled
        // in.
        val usable = if (mac) ports.filterNot { it.systemPortPath.contains("/tty.") } else ports
        usable
            .map { port ->
                // The key is what getCommPort() takes back: the short name on Windows, the device path elsewhere.
                val key = if (windows) port.systemPortName else port.systemPortPath
                val name = port.descriptivePortName.orEmpty().ifBlank { port.portDescription.orEmpty() }
                SerialPortChoice(key, if (name.isBlank() || name == key) key else "$key — $name")
            }
            .sortedBy { it.key }
            .also { Logger.i { "ESP32 USB: ${it.size} serial port(s) found (windows=$windows mac=$mac)" } }
    }

    override suspend fun openEsp32Port(portKey: String): Esp32SerialPort? = DesktopEsp32Port.open(portKey)
}

private const val DETACH_POLL_MS = 500L

/** The mounted drives that look like a UF2 update drive, wherever this system mounts removable drives. */
private fun mountedUpdateDrives(): Set<String> {
    val mounted =
        listOf("/Volumes", "/media", "/run/media", "/mnt")
            .flatMap { File(it).listFiles()?.toList().orEmpty() }
            .flatMap { listOf(it) + it.listFiles()?.toList().orEmpty() }
    val windows = System.getProperty("os.name").orEmpty().startsWith("Windows", ignoreCase = true)
    val roots = if (windows) File.listRoots()?.toList().orEmpty() else emptyList()
    return (mounted + roots).filter { File(it, "INFO_UF2.TXT").isFile }.map { it.absolutePath }.toSet()
}
