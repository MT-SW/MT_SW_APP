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
@file:OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
@file:Suppress("CONFLICTING_OVERLOADS")

package org.meshtastic.core.service.bridge

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCSignatureOverride
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.convert
import kotlinx.cinterop.usePinned
import platform.CoreBluetooth.CBATTErrorSuccess
import platform.CoreBluetooth.CBATTRequest
import platform.CoreBluetooth.CBAdvertisementDataLocalNameKey
import platform.CoreBluetooth.CBAdvertisementDataServiceUUIDsKey
import platform.CoreBluetooth.CBAttributePermissionsReadable
import platform.CoreBluetooth.CBAttributePermissionsWriteable
import platform.CoreBluetooth.CBCentral
import platform.CoreBluetooth.CBCharacteristic
import platform.CoreBluetooth.CBCharacteristicPropertyNotify
import platform.CoreBluetooth.CBCharacteristicPropertyRead
import platform.CoreBluetooth.CBCharacteristicPropertyWrite
import platform.CoreBluetooth.CBManagerStatePoweredOn
import platform.CoreBluetooth.CBMutableCharacteristic
import platform.CoreBluetooth.CBMutableService
import platform.CoreBluetooth.CBPeripheralManager
import platform.CoreBluetooth.CBPeripheralManagerDelegateProtocol
import platform.CoreBluetooth.CBUUID
import platform.Foundation.NSData
import platform.Foundation.NSError
import platform.Foundation.create
import platform.darwin.NSObject
import platform.darwin.dispatch_async
import platform.darwin.dispatch_get_main_queue
import platform.posix.memcpy

/**
 * The peripheral of iPhone and iPad. All CoreBluetooth work runs on the main queue. iOS has no event for a central that
 * only disconnects, so a client counts as gone when it stops listening for notifications.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class IosBlePeripheral : BlePeripheral {
    override val supported: Boolean = true

    private var manager: CBPeripheralManager? = null
    private var advertisedName = ""
    private var listener: BlePeripheralListener? = null
    private var fromNum: CBMutableCharacteristic? = null
    private val centrals = HashMap<String, CBCentral>()

    // A long value is read in parts, so the frame is kept until the next read from the start.
    private val reading = HashMap<String, ByteArray>()

    private val delegate =
        object : NSObject(), CBPeripheralManagerDelegateProtocol {
            override fun peripheralManagerDidUpdateState(peripheral: CBPeripheralManager) {
                if (peripheral.state == CBManagerStatePoweredOn) {
                    publish(peripheral)
                } else {
                    listener?.onAdvertising(false)
                    Logger.i { "Multiplexer: Bluetooth is not ready, state ${peripheral.state}" }
                }
            }

            override fun peripheralManagerDidStartAdvertising(peripheral: CBPeripheralManager, error: NSError?) {
                listener?.onAdvertising(error == null)
                if (error != null) Logger.w { "Multiplexer: advertising failed: ${error.localizedDescription}" }
            }

            @ObjCSignatureOverride
            override fun peripheralManager(
                peripheral: CBPeripheralManager,
                central: CBCentral,
                didSubscribeToCharacteristic: CBCharacteristic,
            ) {
                seen(central)
            }

            @ObjCSignatureOverride
            override fun peripheralManager(
                peripheral: CBPeripheralManager,
                central: CBCentral,
                didUnsubscribeFromCharacteristic: CBCharacteristic,
            ) {
                val id = central.identifier.UUIDString
                centrals.remove(id)
                reading.remove(id)
                listener?.onGone(id)
            }

            override fun peripheralManager(peripheral: CBPeripheralManager, didReceiveReadRequest: CBATTRequest) {
                val request = didReceiveReadRequest
                val id = seen(request.central)
                val offset = request.offset.toInt()
                val whole =
                    if (request.characteristic.UUID == CBUUID.UUIDWithString(BlePeripheralIds.FROM_RADIO)) {
                        if (offset == 0) reading[id] = listener?.onRead(id) ?: ByteArray(0)
                        reading[id] ?: ByteArray(0)
                    } else {
                        ByteArray(Int.SIZE_BYTES)
                    }
                request.value = whole.copyOfRange(offset.coerceAtMost(whole.size), whole.size).toData()
                peripheral.respondToRequest(request, CBATTErrorSuccess)
            }

            override fun peripheralManager(peripheral: CBPeripheralManager, didReceiveWriteRequests: List<*>) {
                val requests = didReceiveWriteRequests.filterIsInstance<CBATTRequest>()
                // Parts of one long write arrive together, each with its offset.
                val values = LinkedHashMap<String, ByteArray>()
                for (request in requests) {
                    val id = seen(request.central)
                    values[id] = (values[id] ?: ByteArray(0)) + (request.value?.toBytes() ?: ByteArray(0))
                }
                requests.firstOrNull()?.let { peripheral.respondToRequest(it, CBATTErrorSuccess) }
                values.forEach { (id, value) -> listener?.onWrite(id, value) }
            }
        }

    override fun start(name: String, listener: BlePeripheralListener): Boolean {
        dispatch_async(dispatch_get_main_queue()) {
            this.listener = listener
            advertisedName = name
            val running = manager
            if (running == null) {
                // The service is published when the manager reports that Bluetooth is on.
                manager = CBPeripheralManager(delegate = delegate, queue = null)
            } else if (running.state == CBManagerStatePoweredOn) {
                publish(running)
            }
        }
        return true
    }

    override fun stop() {
        dispatch_async(dispatch_get_main_queue()) {
            manager?.stopAdvertising()
            manager?.removeAllServices()
            listener = null
            centrals.clear()
            reading.clear()
        }
    }

    override fun notify(id: String, number: Int) {
        dispatch_async(dispatch_get_main_queue()) {
            val central = centrals[id] ?: return@dispatch_async
            val characteristic = fromNum ?: return@dispatch_async
            val value = ByteArray(Int.SIZE_BYTES) { (number shr (it * Byte.SIZE_BITS)).toByte() }
            val sent = manager?.updateValue(value.toData(), characteristic, listOf(central))
            if (sent == false) Logger.d { "Multiplexer: the notification queue is full" }
        }
    }

    private fun seen(central: CBCentral): String {
        val id = central.identifier.UUIDString
        centrals[id] = central
        listener?.onCentral(id)
        return id
    }

    private fun publish(peripheral: CBPeripheralManager) {
        if (listener == null) return
        peripheral.removeAllServices()
        val toRadio =
            characteristic(BlePeripheralIds.TO_RADIO, CBCharacteristicPropertyWrite, CBAttributePermissionsWriteable)
        val fromRadio =
            characteristic(BlePeripheralIds.FROM_RADIO, CBCharacteristicPropertyRead, CBAttributePermissionsReadable)
        val number =
            characteristic(
                BlePeripheralIds.FROM_NUM,
                CBCharacteristicPropertyRead or CBCharacteristicPropertyNotify,
                CBAttributePermissionsReadable,
            )
        fromNum = number
        val uuid = CBUUID.UUIDWithString(BlePeripheralIds.SERVICE)
        val service = CBMutableService(type = uuid, primary = true)
        service.setCharacteristics(listOf(toRadio, fromRadio, number))
        peripheral.addService(service)
        peripheral.startAdvertising(
            mapOf<Any?, Any?>(
                CBAdvertisementDataServiceUUIDsKey to listOf(uuid),
                CBAdvertisementDataLocalNameKey to advertisedName,
            ),
        )
        Logger.i { "Multiplexer: the Bluetooth service is published" }
    }

    private fun characteristic(uuid: String, properties: ULong, permissions: ULong) = CBMutableCharacteristic(
        type = CBUUID.UUIDWithString(uuid),
        properties = properties,
        value = null,
        permissions = permissions,
    )

    private fun ByteArray.toData(): NSData =
        if (isEmpty()) NSData() else usePinned { NSData.create(bytes = it.addressOf(0), length = size.convert()) }

    private fun NSData.toBytes(): ByteArray {
        val out = ByteArray(length.toInt())
        if (out.isNotEmpty()) out.usePinned { memcpy(it.addressOf(0), bytes, length) }
        return out
    }
}
