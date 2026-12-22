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

import org.meshtastic.core.repository.BleShareProblem

/** The values of the Bluetooth service of a device, as the programs that connect to it expect them. */
object BlePeripheralIds {
    const val SERVICE = "6ba1b218-15a8-461f-9fa8-5dcae273eafd"
    const val TO_RADIO = "f75c76d2-129e-4dad-a1dd-7866124401e7"
    const val FROM_RADIO = "2c55e69e-4993-11ed-b878-0242ac120002"
    const val FROM_NUM = "ed9da18c-a800-4f66-a670-aa7547e34453"
}

/** What the platform reports about the centrals connected to it. Called from platform threads. */
interface BlePeripheralListener {
    /** A central used the service. May be called many times for the same one. */
    fun onCentral(id: String)

    /** The next frame for the central, or an empty array when there is none. */
    fun onRead(id: String): ByteArray

    fun onWrite(id: String, value: ByteArray)

    fun onGone(id: String)

    /** Whether the platform managed to start advertising. */
    fun onAdvertising(ok: Boolean) = Unit

    /** Why advertising cannot work. */
    fun onProblem(problem: BleShareProblem) = Unit

    /** The system asks the app to confirm a pairing; a null [id] means the question was withdrawn. */
    fun onPairing(id: String?, code: String?) = Unit
}

/** The Bluetooth LE peripheral of the platform: it only moves bytes, the rules are in [RadioBridgeServer]. */
interface BlePeripheral {
    val supported: Boolean

    /** Starts advertising the service. False when it could not be started (the reason is logged). */
    fun start(name: String, listener: BlePeripheralListener): Boolean

    fun stop()

    /** Tells the central that [number] frames have been queued so far, so it should read. */
    fun notify(id: String, number: Int)

    fun answerPairing(id: String, accept: Boolean, pin: String? = null) = Unit
}
