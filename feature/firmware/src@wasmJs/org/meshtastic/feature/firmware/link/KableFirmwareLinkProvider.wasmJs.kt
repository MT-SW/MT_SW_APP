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
package org.meshtastic.feature.firmware.link

import com.juul.kable.ExperimentalKableApi
import com.juul.kable.Peripheral
import com.juul.kable.PeripheralBuilder
import com.juul.kable.ScannerBuilder
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.meshtastic.core.ble.BleLoggingConfig
import org.meshtastic.sdk.LogSink
import org.meshtastic.sdk.firmwareupdate.link.FirmwareLink
import org.meshtastic.sdk.firmwareupdate.link.LinkConnection
import org.meshtastic.sdk.firmwareupdate.link.LinkPeripheral
import org.meshtastic.sdk.firmwareupdate.link.LinkState
import org.meshtastic.sdk.firmwareupdate.link.kable.KableLinkConnection
import org.meshtastic.sdk.firmwareupdate.link.kable.KableLinkPeripheral
import org.meshtastic.sdk.firmwareupdate.link.kable.KableLinkSetup
import org.meshtastic.sdk.firmwareupdate.link.kable.ScanStartReason
import org.meshtastic.sdk.firmwareupdate.link.kable.WebFirmwareDevices
import org.meshtastic.sdk.firmwareupdate.link.kable.createKablePeripheral
import kotlin.time.Duration
import kotlin.uuid.Uuid

internal actual fun createKableFirmwareLink(
    bleLogging: BleLoggingConfig,
    ioDispatcher: CoroutineDispatcher,
    log: LogSink,
): FirmwareLink = WebFirmwareLink(ioDispatcher, log)

/** The update's Bluetooth link in a browser, where a "scan" is the user choosing the device. */
private class WebFirmwareLink(private val ioDispatcher: CoroutineDispatcher, private val log: LogSink) : FirmwareLink {
    @OptIn(ExperimentalKableApi::class)
    override fun scan(serviceUuid: Uuid?, timeout: Duration): Flow<LinkPeripheral> = flow {
        val service = serviceUuid ?: return@flow
        val device = WebFirmwareDevices.pickedFor(service) ?: WebFirmwareDevices.ask(service)
        if (device != null) emit(KableLinkPeripheral(device.identifier, device.name, advertisement = null))
    }

    override fun open(scope: CoroutineScope, tag: String): LinkConnection {
        val link =
            KableLinkConnection(scope, WebLinkSetup, ioDispatcher, log) { address, _, _ ->
                createKablePeripheral(address) {}
            }
        return object : LinkConnection by link {
            override suspend fun connectAndAwait(address: String, timeout: Duration): LinkState {
                WebFirmwareDevices.restore(address)
                return link.connectAndAwait(address, timeout)
            }

            override suspend fun connectAndAwait(peripheral: LinkPeripheral, timeout: Duration): LinkState =
                link.connectAndAwait(peripheral, timeout)
        }
    }
}

private object WebLinkSetup : KableLinkSetup {
    override fun configureScanner(builder: ScannerBuilder) = Unit

    override fun configurePeripheral(builder: PeripheralBuilder, address: String, autoConnect: () -> Boolean) = Unit

    override fun connectionOpened(peripheral: Peripheral, address: String) = Unit

    override fun connectionClosed(peripheral: Peripheral) = Unit

    override fun scanStartCause(reason: ScanStartReason, cause: Throwable, retryAfterMillis: Long?): Throwable = cause

    override fun bluetoothUnsupported(error: IllegalStateException): Throwable? = null
}
