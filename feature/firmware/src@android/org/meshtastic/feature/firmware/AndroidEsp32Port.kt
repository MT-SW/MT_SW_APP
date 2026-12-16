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
@file:Suppress("ReturnCount")

package org.meshtastic.feature.firmware

import android.hardware.usb.UsbManager
import co.touchlab.kermit.Logger
import com.hoho.android.usbserial.driver.UsbSerialDriver
import com.hoho.android.usbserial.driver.UsbSerialPort
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.util.ioDispatcher
import org.meshtastic.feature.firmware.esp32usb.Esp32SerialPort
import java.io.IOException

private const val BAUD_RATE = 115200
private const val DATA_BITS = 8
private const val READ_BUFFER = 4096
private const val WRITE_TIMEOUT_MS = 3_000

internal class AndroidEsp32Port private constructor(private val port: UsbSerialPort) : Esp32SerialPort {
    override suspend fun write(data: ByteArray) = withContext(ioDispatcher) { port.write(data, WRITE_TIMEOUT_MS) }

    override suspend fun read(timeoutMs: Long): ByteArray = withContext(ioDispatcher) {
        val buffer = ByteArray(READ_BUFFER)
        buffer.copyOf(port.read(buffer, timeoutMs.toInt()))
    }

    override suspend fun setControlLines(dtr: Boolean, rts: Boolean) = withContext(ioDispatcher) {
        port.dtr = dtr
        port.rts = rts
    }

    override suspend fun setBaudRate(baud: Int) = withContext(ioDispatcher) {
        port.setParameters(baud, DATA_BITS, UsbSerialPort.STOPBITS_1, UsbSerialPort.PARITY_NONE)
    }

    override fun close() {
        try {
            port.close()
        } catch (e: IOException) {
            Logger.d(e) { "ESP32 USB: port already closed" }
        }
    }

    companion object {
        fun open(usbManager: UsbManager, driver: UsbSerialDriver): AndroidEsp32Port? {
            val port = driver.ports.firstOrNull() ?: return null
            val connection = usbManager.openDevice(driver.device) ?: return null
            return try {
                port.open(connection)
                port.setParameters(BAUD_RATE, DATA_BITS, UsbSerialPort.STOPBITS_1, UsbSerialPort.PARITY_NONE)
                AndroidEsp32Port(port)
            } catch (e: IOException) {
                Logger.w(e) { "ESP32 USB: cannot open port" }
                connection.close()
                null
            }
        }
    }
}
