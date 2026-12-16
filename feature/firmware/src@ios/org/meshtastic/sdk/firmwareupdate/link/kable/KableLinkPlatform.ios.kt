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

// Matches :core:ble, whose Apple peripheral is not implemented either.
actual fun createKablePeripheral(address: String, builderAction: PeripheralBuilder.() -> Unit): Peripheral =
    throw UnsupportedOperationException("iOS Peripheral not yet implemented")

actual val platformConnectsOnlyToScannedPeripherals: Boolean = false

// CoreBluetooth reports the negotiated length only through Kable's suspend maximumWriteValueLengthForType, read once
// at connect.
actual fun Peripheral.negotiatedMaxWriteLength(atConnect: Int?): Int? = atConnect

// CoreBluetooth has no connection-priority or GATT-cache API to drive.
actual fun Peripheral.requestHighConnectionPriority(log: LogSink): Boolean = false

actual fun Peripheral.refreshGattCache(log: LogSink): Boolean = false
