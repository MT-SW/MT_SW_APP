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
package org.meshtastic.core.service.bridge

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn

/** Sharing over Bluetooth is not written for this platform yet. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class WebBlePeripheral : BlePeripheral {
    override val supported: Boolean = false

    override fun start(name: String, listener: BlePeripheralListener): Boolean = false

    override fun stop() = Unit

    override fun notify(id: String, number: Int) = Unit
}
