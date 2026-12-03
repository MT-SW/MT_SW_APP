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
@file:Suppress("MissingPermission", "DEPRECATION")

package org.meshtastic.core.service.bridge

import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothGattServer
import android.bluetooth.BluetoothGattServerCallback
import android.bluetooth.BluetoothGattService
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.AdvertiseCallback
import android.bluetooth.le.AdvertiseData
import android.bluetooth.le.AdvertiseSettings
import android.content.Context
import android.os.ParcelUuid
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

/** The GATT server and the advertisement of Android. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class AndroidBlePeripheral(private val context: Context) : BlePeripheral {
    private val manager: BluetoothManager?
        get() = context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager

    private var server: BluetoothGattServer? = null
    private var listener: BlePeripheralListener? = null
    private var fromNum: BluetoothGattCharacteristic? = null
    private val devices = ConcurrentHashMap<String, BluetoothDevice>()
    private val reading = ConcurrentHashMap<String, ByteArray>()
    private val writing = ConcurrentHashMap<String, ByteArray>()

    override val supported: Boolean
        get() = manager?.adapter != null

    private val advertiseCallback =
        object : AdvertiseCallback() {
            override fun onStartSuccess(settingsInEffect: AdvertiseSettings?) {
                listener?.onAdvertising(true)
            }

            override fun onStartFailure(errorCode: Int) {
                listener?.onAdvertising(false)
                Logger.w { "Multiplexer: advertising failed, code $errorCode" }
            }
        }

    override fun start(name: String, listener: BlePeripheralListener): Boolean = runCatching {
        val bluetooth = checkNotNull(manager) { "no Bluetooth" }
        val advertiser = checkNotNull(bluetooth.adapter?.bluetoothLeAdvertiser) { "off or cannot advertise" }
        this.listener = listener
        val gatt = checkNotNull(bluetooth.openGattServer(context, callback)) { "no GATT server" }
        server = gatt
        gatt.addService(service())
        val settings =
            AdvertiseSettings.Builder()
                .setAdvertiseMode(AdvertiseSettings.ADVERTISE_MODE_BALANCED)
                .setConnectable(true)
                .setTimeout(0)
                .build()
        val data = AdvertiseData.Builder().addServiceUuid(ParcelUuid.fromString(BlePeripheralIds.SERVICE)).build()
        val response = AdvertiseData.Builder().setIncludeDeviceName(true).build()
        advertiser.startAdvertising(settings, data, response, advertiseCallback)
    }
        .onFailure {
            Logger.w(it) { "Multiplexer: Bluetooth sharing could not start: ${it.message}" }
            stop()
        }
        .isSuccess

    override fun stop() {
        runCatching { manager?.adapter?.bluetoothLeAdvertiser?.stopAdvertising(advertiseCallback) }
            .onFailure { Logger.d { "Multiplexer: stopping the advertisement failed: ${it.message}" } }
        runCatching { server?.close() }
            .onFailure { Logger.d { "Multiplexer: closing the server failed: ${it.message}" } }
        server = null
        listener = null
        devices.clear()
        reading.clear()
        writing.clear()
    }

    override fun notify(id: String, number: Int) {
        val device = devices[id] ?: return
        val characteristic = fromNum ?: return
        characteristic.value = ByteArray(Int.SIZE_BYTES) { (number shr (it * Byte.SIZE_BITS)).toByte() }
        runCatching { server?.notifyCharacteristicChanged(device, characteristic, false) }
            .onFailure { Logger.d { "Multiplexer: notify failed: ${it.message}" } }
    }

    private fun service(): BluetoothGattService {
        val service =
            BluetoothGattService(UUID.fromString(BlePeripheralIds.SERVICE), BluetoothGattService.SERVICE_TYPE_PRIMARY)
        service.addCharacteristic(
            BluetoothGattCharacteristic(
                UUID.fromString(BlePeripheralIds.TO_RADIO),
                BluetoothGattCharacteristic.PROPERTY_WRITE,
                BluetoothGattCharacteristic.PERMISSION_WRITE,
            ),
        )
        service.addCharacteristic(
            BluetoothGattCharacteristic(
                UUID.fromString(BlePeripheralIds.FROM_RADIO),
                BluetoothGattCharacteristic.PROPERTY_READ,
                BluetoothGattCharacteristic.PERMISSION_READ,
            ),
        )
        val number =
            BluetoothGattCharacteristic(
                UUID.fromString(BlePeripheralIds.FROM_NUM),
                BluetoothGattCharacteristic.PROPERTY_READ or BluetoothGattCharacteristic.PROPERTY_NOTIFY,
                BluetoothGattCharacteristic.PERMISSION_READ,
            )
        number.addDescriptor(
            BluetoothGattDescriptor(
                CLIENT_CONFIG,
                BluetoothGattDescriptor.PERMISSION_READ or BluetoothGattDescriptor.PERMISSION_WRITE,
            ),
        )
        service.addCharacteristic(number)
        fromNum = number
        return service
    }

    private fun seen(device: BluetoothDevice): String {
        devices[device.address] = device
        listener?.onCentral(device.address)
        return device.address
    }

    private fun answer(device: BluetoothDevice, requestId: Int, offset: Int, value: ByteArray?) {
        server?.sendResponse(device, requestId, BluetoothGatt.GATT_SUCCESS, offset, value)
    }

    private val callback =
        object : BluetoothGattServerCallback() {
            override fun onConnectionStateChange(device: BluetoothDevice, status: Int, newState: Int) {
                // The app's own link to a device also shows here, so a client counts only once it uses the service.
                if (newState != BluetoothProfile.STATE_DISCONNECTED) return
                if (devices.remove(device.address) == null) return
                reading.remove(device.address)
                writing.remove(device.address)
                listener?.onGone(device.address)
            }

            override fun onCharacteristicReadRequest(
                device: BluetoothDevice,
                requestId: Int,
                offset: Int,
                characteristic: BluetoothGattCharacteristic,
            ) {
                val id = seen(device)
                val whole =
                    if (characteristic.uuid.toString() == BlePeripheralIds.FROM_RADIO) {
                        // A long value is read in parts: a new frame is taken only for the first part.
                        if (offset == 0) reading[id] = listener?.onRead(id) ?: ByteArray(0)
                        reading[id] ?: ByteArray(0)
                    } else {
                        ByteArray(Int.SIZE_BYTES)
                    }
                answer(device, requestId, offset, whole.copyOfRange(offset.coerceAtMost(whole.size), whole.size))
            }

            override fun onCharacteristicWriteRequest(
                device: BluetoothDevice,
                requestId: Int,
                characteristic: BluetoothGattCharacteristic,
                preparedWrite: Boolean,
                responseNeeded: Boolean,
                offset: Int,
                value: ByteArray,
            ) {
                val id = seen(device)
                if (preparedWrite) {
                    writing[id] = (writing[id] ?: ByteArray(0)) + value
                } else {
                    listener?.onWrite(id, value)
                }
                if (responseNeeded) answer(device, requestId, offset, value)
            }

            override fun onExecuteWrite(device: BluetoothDevice, requestId: Int, execute: Boolean) {
                val whole = writing.remove(device.address)
                if (execute && whole != null) listener?.onWrite(device.address, whole)
                answer(device, requestId, 0, null)
            }

            override fun onDescriptorWriteRequest(
                device: BluetoothDevice,
                requestId: Int,
                descriptor: BluetoothGattDescriptor,
                preparedWrite: Boolean,
                responseNeeded: Boolean,
                offset: Int,
                value: ByteArray,
            ) {
                seen(device)
                if (responseNeeded) answer(device, requestId, offset, value)
            }

            override fun onDescriptorReadRequest(
                device: BluetoothDevice,
                requestId: Int,
                offset: Int,
                descriptor: BluetoothGattDescriptor,
            ) {
                answer(device, requestId, offset, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE)
            }
        }

    private companion object {
        val CLIENT_CONFIG: UUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb")
    }
}
