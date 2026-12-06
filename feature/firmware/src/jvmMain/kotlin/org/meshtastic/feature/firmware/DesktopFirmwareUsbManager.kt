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
