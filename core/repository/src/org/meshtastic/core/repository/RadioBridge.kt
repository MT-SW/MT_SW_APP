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
package org.meshtastic.core.repository

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import okio.Buffer
import okio.ByteString
import okio.ByteString.Companion.decodeHex
import okio.ByteString.Companion.encodeUtf8
import okio.ByteString.Companion.toByteString
import kotlin.random.Random

/**
 * The TCP bridge (MT_SW) of one radio: a local server that other programs can connect to as if they connected to the
 * radio itself. [enabled] is off by default. The restrictions are optional and all off by default.
 */
data class RadioBridgeConfig(
    val enabled: Boolean = false,
    /** The port; 0 means the default of the radio (see [defaultPort]). */
    val port: Int = 0,
    /** Off: only this device can connect (loopback). On: other devices of the local network can connect too. */
    val lanAccess: Boolean = false,
    /** On: clients can only read; nothing they send reaches the radio. */
    val readOnly: Boolean = false,
    /** On: remote administration (the admin port) sent by clients is not passed on. */
    val blockAdmin: Boolean = false,
    /** On: text messages sent by clients are not passed on. */
    val blockMessages: Boolean = false,
    /** The most clients connected at the same time. */
    val maxClients: Int = DEFAULT_MAX_CLIENTS,
    /**
     * How long the app's copy of the configuration (settings, channels, device info, node list) is handed to clients
     * without asking the radio again, in minutes. 0 = until the app connects to the radio again.
     */
    val configMaxAgeMinutes: Int = 0,
    /** On: the device is also shared over Bluetooth LE. Only one device at a time can be shared this way. */
    val bluetooth: Boolean = false,
    /** The name shown to those who search over Bluetooth; empty means [DEFAULT_BLUETOOTH_NAME]. */
    val bluetoothName: String = "",
    /** A salted hash of the password clients must give (see [BridgePassword]); empty = no password. */
    val passwordHash: String = "",
) {
    /** The port to listen on for the saved radio [slotId]: the chosen one, or the default of that radio. */
    fun portFor(slotId: Int): Int = if (port in MIN_PORT..MAX_PORT) port else defaultPort(slotId)

    companion object {
        /** The port of the radio itself. */
        private const val RADIO_PORT = 4403

        const val MIN_PORT = 1024
        const val DEFAULT_BLUETOOTH_NAME = "MT_SW"
        const val MAX_BLUETOOTH_NAME = 20
        const val MAX_PORT = 65535
        const val DEFAULT_MAX_CLIENTS = 4
        val MAX_CLIENTS_CHOICES = listOf(1, 2, 4, 8)

        /** The choices for [configMaxAgeMinutes]: 0 = until the next connection. */
        val CONFIG_MAX_AGE_CHOICES = listOf(0, 15, 60, 360, 1440)

        /** 4404 for radio 1, 4405 for radio 2, 4406 for radio 3 (4403 is the port of the radio itself). */
        fun defaultPort(slotId: Int): Int = RADIO_PORT + slotId.coerceAtLeast(1)
    }
}

/**
 * The optional password of a bridge. Clients give it the way they unlock a radio in lockdown mode (the
 * `lockdown_auth` admin command), so the official apps ask for it by themselves. Only a salted hash is kept.
 */
object BridgePassword {
    /** The most bytes the protocol carries. */
    const val MAX_BYTES = 32

    private const val SALT_BYTES = 16

    fun hash(password: String, salt: ByteString = Random.nextBytes(SALT_BYTES).toByteString()): String =
        salt.hex() + ":" + digest(salt, password.encodeUtf8())

    fun matches(stored: String, attempt: ByteString): Boolean {
        val salt = stored.substringBefore(':').decodeHex()
        return stored.substringAfter(':') == digest(salt, attempt)
    }

    private fun digest(salt: ByteString, password: ByteString): String =
        Buffer().write(salt).write(password).readByteString().sha256().hex()
}

/** The bridge settings of every saved radio, kept per radio id (see [RadioSlotsPrefs]). */
interface RadioBridgePrefs {
    val configs: StateFlow<Map<Int, RadioBridgeConfig>>

    fun setConfig(slotId: Int, config: RadioBridgeConfig)
}

/** A program or phone connected over Bluetooth. It gets and sends nothing until [allowed]. */
data class BleShareClient(val id: String, val slotId: Int, val allowed: Boolean)

/** A system asking whether to pair with [id]; [code] is the number both sides show, null when there is none. */
data class BlePairingRequest(val id: String, val code: String?)

/** Why a computer cannot share a device over Bluetooth, when the system tells. */
enum class BleShareProblem {
    NO_ADAPTER,
    UNSUPPORTED,
    OFF,
    NO_PERMISSION,
}

/** Runs the bridge while the mesh service runs; it hands the frames of the radios on to the connected clients. */
interface RadioBridgeMonitor {
    fun start(scope: CoroutineScope)

    /** One frame (a FromRadio message) sent by a device kept in the background, identified by its [address]. */
    fun onDeviceFrame(address: String, payload: ByteString) = Unit

    /** Asks the device at [address] for its configuration again, so the copy handed to clients is renewed. */
    fun refreshConfiguration(address: String) = Unit

    /** Whether this platform can share a device over Bluetooth. */
    val bluetoothSupported: Boolean
        get() = false

    val bluetoothClients: StateFlow<List<BleShareClient>>
        get() = MutableStateFlow(emptyList())

    /** Whether others can find the shared device now: null while it is starting, false when it failed. */
    val bluetoothAdvertising: StateFlow<Boolean?>
        get() = MutableStateFlow(null)

    val bluetoothProblem: StateFlow<BleShareProblem?>
        get() = MutableStateFlow(null)

    /** A pairing waiting for the user. Only where the system has no window of its own for it (Linux). */
    val bluetoothPairing: StateFlow<BlePairingRequest?>
        get() = MutableStateFlow(null)

    fun answerBluetoothPairing(id: String, accept: Boolean, pin: String? = null) = Unit

    /** Lets the Bluetooth client [id] use the shared device, or takes that back. */
    fun setBluetoothClientAllowed(id: String, allowed: Boolean) = Unit
}
