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
package org.meshtastic.core.data.radio

import co.touchlab.kermit.Logger
import com.juul.kable.Peripheral
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.meshtastic.core.ble.BleScanner
import org.meshtastic.core.ble.MeshtasticBleConstants
import org.meshtastic.core.ble.MeshtasticBleDevice
import org.meshtastic.sdk.Frame
import org.meshtastic.sdk.RadioTransport
import org.meshtastic.sdk.TransportIdentity
import org.meshtastic.sdk.TransportSpec
import org.meshtastic.sdk.TransportState
import org.meshtastic.sdk.forLog
import org.meshtastic.sdk.transport.ble.BleTransport
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TimeSource

/**
 * Bluetooth on Windows and Linux: every [connect] first looks for the device and connects to what was found. A device
 * that is not heard (held by another connection or by the system) is connected by its saved address, as before.
 */
internal class ScanFirstBleTransport(
    private val address: String,
    private val scanner: BleScanner,
    dispatcher: CoroutineDispatcher = Dispatchers.Default,
) : RadioTransport {

    private class Link(val ble: BleTransport, val peripheral: Peripheral?) {
        var mirror: Job? = null
    }

    override val identity: TransportIdentity = TransportIdentity.of(TransportSpec.Ble(address))
    override val linkDropsOnRestartCommands: Boolean = true

    private val status = MutableStateFlow<TransportState>(TransportState.Disconnected)
    override val state: StateFlow<TransportState> = status.asStateFlow()

    private val scope = CoroutineScope(SupervisorJob() + dispatcher)

    @Volatile private var link: Link? = null

    override suspend fun connect() {
        release()
        status.value = TransportState.Connecting
        val started = TimeSource.Monotonic.markNow()
        var opened: Link? = null
        var connected = false
        try {
            val found = find()
            val next = open(found)
            opened = next
            link = next
            // Started before connect() so that the pairing state reaches the screen while it is still running.
            next.mirror =
                scope.launch(start = CoroutineStart.UNDISPATCHED) {
                    next.ble.state.collect { if (it != TransportState.Disconnected || connected) status.value = it }
                }
            next.ble.connect()
            connected = true
            status.value = next.ble.state.value
            Logger.i {
                "${identity.forLog()} connected, found by scan=${found != null}, took ${started.elapsedNow()}"
            }
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.w {
                "${identity.forLog()} connect failed after ${started.elapsedNow()}, " +
                    "found by scan=${opened?.peripheral != null}"
            }
            throw e
        } finally {
            if (!connected) {
                Logger.i { "${identity.forLog()} not connected, ended after ${started.elapsedNow()}" }
                release()
                status.value = TransportState.Disconnected
            }
        }
    }

    /** The advertisement of this device, or null when it was not heard or the scan could not run. */
    private suspend fun find(): MeshtasticBleDevice? = try {
        scanning
            .withLock {
                scanner.scan(SCAN_TIME, MeshtasticBleConstants.SERVICE_UUID, address).firstOrNull {
                    // Linux also lists devices it only remembers; those carry no signal reading.
                    val advertisement = (it as? MeshtasticBleDevice)?.advertisement
                    advertisement != null && advertisement.rssi != Int.MIN_VALUE
                } as? MeshtasticBleDevice
            }
            .also { Logger.i { "${identity.forLog()} scan before connect: heard=${it != null}" } }
    } catch (e: CancellationException) {
        throw e
    } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
        Logger.w { "${identity.forLog()} scan before connect failed (${e::class.simpleName}), using the address" }
        null
    }

    private fun open(found: MeshtasticBleDevice?): Link {
        val advertisement = found?.advertisement ?: return Link(BleTransport(address = address), null)
        val peripheral = Peripheral(advertisement) {}
        return Link(BleTransport(peripheral, address), peripheral)
    }

    /** Ends the current link and gives its native handles back, also when the caller is cancelled. */
    private suspend fun release() = withContext(NonCancellable) {
        val old = link ?: return@withContext
        link = null
        old.mirror?.cancel()
        try {
            old.ble.disconnect()
        } catch (e: CancellationException) {
            throw e
        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
            Logger.w { "${identity.forLog()} disconnect failed (${e::class.simpleName})" }
        }
        old.ble.shutdown()
        // A peripheral handed to BleTransport stays ours to close.
        old.peripheral?.close()
    }

    override suspend fun disconnect() {
        release()
        status.value = TransportState.Disconnected
    }

    override suspend fun send(frame: Frame) {
        checkNotNull(link) { "Not connected" }.ble.send(frame)
    }

    override fun frames(): Flow<Frame> = flow { link?.let { emitAll(it.ble.frames()) } }

    private companion object {
        val SCAN_TIME = 6.seconds

        /** One scan at a time: several saved devices connect at once. */
        val scanning = Mutex()
    }
}
