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

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import dev.zacsweers.metro.binding
import org.meshtastic.core.network.serial.WebRawSerialPort
import org.meshtastic.core.network.serial.WebSerialPortRegistry
import org.meshtastic.feature.firmware.esp32usb.Esp32SerialPort

private const val BOOTLOADER_BAUD = 115_200

/**
 * The browser's [FirmwareUsbManager]. ESP32 chips are flashed over Web Serial, on ports the user already granted to the
 * page; no bootloader drive can be vetted, so the UF2 maintenance operations stay hidden.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class, binding = binding<FirmwareUsbManager>())
class WebFirmwareUsbManager(private val registry: WebSerialPortRegistry) : NoMaintenanceFirmwareUsbManager() {

    override val supportsEsp32Usb: Boolean = true

    override suspend fun serialPortChoices(): List<SerialPortChoice> =
        registry.refreshGrantedPorts().map { SerialPortChoice(key = it.id, label = "USB ${it.id}") }

    override suspend fun openEsp32Port(portKey: String): Esp32SerialPort? {
        val port = WebRawSerialPort.open(registry, portKey, BOOTLOADER_BAUD) ?: return null
        return object : Esp32SerialPort {
            override suspend fun write(data: ByteArray) = port.write(data)

            override suspend fun read(timeoutMs: Long): ByteArray = port.read(timeoutMs)

            override suspend fun setControlLines(dtr: Boolean, rts: Boolean) = port.setControlLines(dtr, rts)

            override suspend fun setBaudRate(baud: Int) = port.setBaudRate(baud)

            override fun close() = port.close()
        }
    }
}
