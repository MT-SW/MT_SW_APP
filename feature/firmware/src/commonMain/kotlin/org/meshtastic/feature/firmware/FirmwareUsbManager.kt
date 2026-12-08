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

import kotlinx.coroutines.flow.Flow
import org.meshtastic.feature.firmware.esp32usb.Esp32SerialPort

/** A serial port the user can pick for an update when no device is connected: [key] opens it, [label] names it. */
data class SerialPortChoice(val key: String, val label: String)

interface FirmwareUsbManager {
    /**
     * Whether this platform can run the multi-pass UF2 maintenance sequence (factory erase, OTAFIX bootloader upgrade)
     * at all.
     *
     * Android and desktop: the sequence needs a bootloader drive the platform can recognise
     * (`FirmwareFileHandler.isRemovableDestination`) and a CDC port it can unblock ([unblockCdcPort]). iPhone/iPad and
     * the web have neither. Carried here rather than as an `expect val` so the capability stays injectable.
     */
    val supportsUf2Maintenance: Boolean

    /** Whether the plain USB update also asks for the drive, instead of saving the file through a file picker. */
    val picksDriveForUpdate: Boolean
        get() = supportsUf2Maintenance

    fun deviceDetachFlow(): Flow<Unit>

    /**
     * Emits once the drive the firmware file was written to is gone (the bootloader took the file and restarted). Hosts
     * that cannot see the drive itself fall back to [deviceDetachFlow].
     */
    fun volumeDetachFlow(destination: org.meshtastic.core.common.util.CommonUri): Flow<Unit> = deviceDetachFlow()

    /**
     * Records which serial ports are present, so a port that appears *after* a UF2 write can be told apart from one
     * that was already there.
     *
     * Snapshot-then-diff rather than matching a VID/PID table: bootloader-mode ids are per-board and collide (four
     * OTAFIX boards share `239A/0029`), and identifying by serial number needs a permission grant we may not hold yet.
     */
    suspend fun serialPortKeys(): Set<String>

    /**
     * Opens the port that appeared since [excluding] was captured and holds DTR asserted, so firmware waiting on a host
     * will run.
     *
     * The SoftDevice-specific nRF52 erase sketch blocks in `while (!Serial)` before `InternalFS.format()`, and `Serial`
     * only becomes truthy once DTR is asserted — without this the erase never starts. A failure here is therefore safe:
     * the image is written but has destroyed nothing. Never called after the bootloader-driven erase image: the only
     * port present then is the bootloader's own (see `MaintenanceUf2.requiresCdcUnblock`).
     *
     * @return true when a port was claimed and DTR held.
     */
    suspend fun unblockCdcPort(excluding: Set<String>, waitMillis: Long, holdMillis: Long): Boolean

    /**
     * Waits up to [waitMillis] for a serial device to be present and ensures the app holds USB permission for it,
     * prompting the user when needed.
     *
     * Post-update verification depends on this: every USB re-enumeration is a new device identity to Android, so the
     * grant earned before an update does not carry across the device's reboot — without a fresh one the transport's
     * auto-recovery fails with SecurityException and verification times out on a healthy device.
     *
     * Advisory: reconnection still rides the transport's own recovery; a denial just means verification times out as it
     * would have anyway.
     */
    suspend fun ensureSerialPermission(waitMillis: Long): Boolean

    /** Whether this platform can flash an ESP32 over its serial port. False on iPhone/iPad and the web. */
    val supportsEsp32Usb: Boolean
        get() = false

    /**
     * The serial ports present now, for an update with no connected device. Each system names and finds ports its own
     * way (COM ports on Windows, /dev/cu.* on macOS, /dev/tty* on Linux, USB devices on Android), so each platform
     * lists its own. Empty where ESP32 USB is not supported.
     */
    suspend fun serialPortChoices(): List<SerialPortChoice> = emptyList()

    /** Opens the serial port named by [portKey] at the bootloader's speed, or null when it cannot be opened. */
    suspend fun openEsp32Port(portKey: String): Esp32SerialPort? = null
}
