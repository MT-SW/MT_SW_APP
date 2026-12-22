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
package org.meshtastic.sdk.firmwareupdate.link.kable

import com.juul.kable.Peripheral
import com.juul.kable.PeripheralBuilder
import org.meshtastic.sdk.LogSink

/** The browser builds a peripheral only from a device the user granted, which [WebFirmwareDevices] holds. */
actual fun createKablePeripheral(address: String, builderAction: PeripheralBuilder.() -> Unit): Peripheral =
    checkNotNull(WebFirmwareDevices.peripheral(address)) { "The browser has no access to this device" }

actual val platformConnectsOnlyToScannedPeripherals: Boolean = false

/** Web Bluetooth does not report the negotiated size, so the value Kable gave at connect is all there is. */
actual fun Peripheral.negotiatedMaxWriteLength(atConnect: Int?): Int? = atConnect

actual fun Peripheral.requestHighConnectionPriority(log: LogSink): Boolean = false

actual fun Peripheral.refreshGattCache(log: LogSink): Boolean = false
