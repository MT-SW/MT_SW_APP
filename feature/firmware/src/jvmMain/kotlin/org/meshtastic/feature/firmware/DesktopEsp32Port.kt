/*
 * Copyright (c) 2026 MT_SW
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
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.util.ioDispatcher
import org.meshtastic.feature.firmware.esp32usb.Esp32SerialPort
import java.io.IOException

private const val BAUD_RATE = 115200
private const val DATA_BITS = 8
private const val READ_BUFFER = 4096
private const val WRITE_TIMEOUT_MS = 3_000

internal class DesktopEsp32Port private constructor(private val port: SerialPort) : Esp32SerialPort {
    override suspend fun write(data: ByteArray) = withContext(ioDispatcher) {
        if (port.writeBytes(data, data.size) != data.size) throw IOException("serial write failed")
    }

    override suspend fun read(timeoutMs: Long): ByteArray = withContext(ioDispatcher) {
        port.setComPortTimeouts(SerialPort.TIMEOUT_READ_SEMI_BLOCKING, timeoutMs.toInt(), WRITE_TIMEOUT_MS)
        val buffer = ByteArray(READ_BUFFER)
        buffer.copyOf(port.readBytes(buffer, buffer.size).coerceAtLeast(0))
    }

    override suspend fun setControlLines(dtr: Boolean, rts: Boolean): Unit = withContext(ioDispatcher) {
        if (dtr) port.setDTR() else port.clearDTR()
        if (rts) port.setRTS() else port.clearRTS()
    }

    override suspend fun setBaudRate(baud: Int) = withContext(ioDispatcher) {
        if (!port.setBaudRate(baud)) throw IOException("cannot change baud rate")
    }

    override fun close() {
        port.closePort()
    }

    companion object {
        suspend fun open(name: String): DesktopEsp32Port? = withContext(ioDispatcher) {
            val port = SerialPort.getCommPort(name)
            port.setComPortParameters(BAUD_RATE, DATA_BITS, SerialPort.ONE_STOP_BIT, SerialPort.NO_PARITY)
            if (port.openPort()) {
                DesktopEsp32Port(port)
            } else {
                Logger.w { "ESP32 USB: cannot open serial port, code ${port.lastErrorCode}" }
                null
            }
        }
    }
}
