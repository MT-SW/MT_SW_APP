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
@file:Suppress("UnusedParameter")

package org.meshtastic.core.ble

import co.touchlab.kermit.Logger
import com.juul.kable.ExperimentalKableApi
import com.juul.kable.Filter
import com.juul.kable.Options
import com.juul.kable.Peripheral
import com.juul.kable.requestPeripheral
import com.juul.kable.toIdentifier
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.model.util.anonymize
import kotlin.js.Promise
import kotlin.time.Duration
import kotlin.uuid.Uuid

/**
 * [BleScanner] over Kable's Web Bluetooth `requestPeripheral` picker.
 *
 * Kable's web `Scanner` needs `requestLEScan`, which Chrome ships only behind a flag, so discovery here is the
 * browser's device chooser: one-shot, gated on a user gesture, and limited to devices offering [serviceUuid]. A scan
 * with no [address] opens the chooser and emits at most the one device picked, then completes; dismissing it completes
 * empty. Kable calls `requestDevice()` before its first suspension, so the gesture that started the scan still counts.
 *
 * A scan for an [address] never opens the chooser, since reconnects run without a gesture. It emits the peripheral the
 * page was already granted, from [WebBluetoothGrants] or `getDevices()` where the browser has it, and otherwise
 * completes empty. Like a scan on the other platforms it first looks for the device advertising: Chrome drops a picked
 * device from its adapter once the chooser's scan ends, and `gatt.connect()` then fails at once with "Bluetooth Device
 * is no longer in range", so the scan watches the device's advertisements, which puts it back. [timeout] is not
 * applied: the chooser cannot be closed from script.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class WebBleScanner(private val loggingConfig: BleLoggingConfig) : BleScanner {
    override val picksDevice: Boolean = true

    // A Web Bluetooth device id is opaque to the page and unrelated to the MAC.
    override val addressIsHardware: Boolean = false

    override fun scan(timeout: Duration, serviceUuid: Uuid?, address: String?): Flow<BleDevice> = flow {
        val peripheral =
            when {
                address != null -> grantedPeripheral(address)

                // Only the label printer looks without a service: it advertises none, so it is picked by its name.
                serviceUuid == null -> pickLabelPrinter()

                else -> pick(serviceUuid)
            }
        if (peripheral != null) emit(peripheral.toBleDevice())
    }

    private suspend fun pick(serviceUuid: Uuid): Peripheral? {
        // Kable dereferences navigator.bluetooth without a check, so a browser without it would throw.
        if (!hasWebBluetooth()) {
            Logger.w { "This browser has no Web Bluetooth; completing empty" }
            return null
        }
        val options = Options {
            filters { match { services = listOf(serviceUuid) } }
            // A later firmware update restarts the radio through these; the browser grants only what was listed.
            optionalServices = FIRMWARE_UPDATE_SERVICES
        }
        // The handler fires only after a connection subscribes, long after the pick has named the device.
        var picked: String? = null
        return try {
            asException {
                requestPeripheral(options) {
                    meshtasticConfig(loggingConfig, identifier = null) { cause ->
                        picked?.let { WebBluetoothGrants.recordObservationFailure(it, cause) }
                    }
                }
            }
                ?.also { picked = it.identifier }
                ?.let(WebBluetoothGrants::remember)
        } catch (e: IllegalStateException) {
            // No Web Bluetooth here, or no user gesture / insecure context: Kable says which in the message.
            Logger.w(e) { "Web Bluetooth device request refused" }
            null
        }
    }

    private suspend fun pickLabelPrinter(): Peripheral? {
        if (!hasWebBluetooth()) {
            Logger.w { "This browser has no Web Bluetooth; completing empty" }
            return null
        }
        val options = Options {
            filters {
                match { name = Filter.Name.Prefix("D110") }
                match { name = Filter.Name.Prefix("B1-") }
                match { name = Filter.Name.Prefix("B1_") }
            }
            optionalServices = listOf(NIIMBOT_SERVICE)
        }
        var picked: String? = null
        return try {
            asException {
                requestPeripheral(options) {
                    meshtasticConfig(loggingConfig, identifier = null) { cause ->
                        picked?.let { WebBluetoothGrants.recordObservationFailure(it, cause) }
                    }
                }
            }
                ?.also { picked = it.identifier }
                ?.let(WebBluetoothGrants::remember)
        } catch (e: IllegalStateException) {
            Logger.w(e) { "Web Bluetooth device request refused" }
            null
        }
    }

    /** Returns the page's granted peripheral without opening the browser chooser. */
    suspend fun grantedPeripheral(address: String): Peripheral? {
        val peripheral = WebBluetoothGrants.find(address) ?: restoreGrant(address)?.let(WebBluetoothGrants::remember)
        if (peripheral != null) {
            // Without the new permissions backend there is no watchAdvertisements; the connect then tries as it is.
            try {
                watchAdvertisementsOf(address, ADVERTISEMENT_WAIT_MS, WATCH_WINDOW_MS).awaitOrThrowException()
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.d { "[${address.anonymize()}] watchAdvertisements unavailable: ${e.message}" }
            }
        }
        return peripheral
    }

    private suspend fun restoreGrant(address: String): Peripheral? {
        if (!hasGetDevices()) return null
        return try {
            asException {
                Peripheral(address.toIdentifier()) {
                    meshtasticConfig(loggingConfig, address.anonymize()) { cause ->
                        WebBluetoothGrants.recordObservationFailure(address, cause)
                    }
                }
            }
        } catch (e: IllegalStateException) {
            Logger.w(e) { "[${address.anonymize()}] Web Bluetooth getDevices() refused" }
            null
        }
    }
}

@OptIn(ExperimentalKableApi::class)
private fun Peripheral.toBleDevice(): BleDevice =
    MeshtasticBleDevice(address = identifier, name = name, isBonded = false)

// The print service of Niimbot printers: a browser opens only the services listed when the printer is picked.
private val NIIMBOT_SERVICE = Uuid.parse("e7810a71-73ae-499d-8c15-faa9aef0c3f2")

private val FIRMWARE_UPDATE_SERVICES =
    listOf(
        Uuid.parse("0000fe59-0000-1000-8000-00805f9b34fb"),
        Uuid.parse("00001530-1212-efde-1523-785feabcd123"),
    )

private const val ADVERTISEMENT_WAIT_MS = 3_000
private const val WATCH_WINDOW_MS = 10_000

/**
 * Watches the granted device [id]'s advertisements for [windowMs], resolving on the first one or after [waitMs],
 * whichever comes first. A device that is not granted or a browser without the API resolves at once.
 */
private fun watchAdvertisementsOf(id: String, waitMs: Int, windowMs: Int): Promise<JsAny?> = js(
    """(async () => {
        if (!navigator.bluetooth || typeof navigator.bluetooth.getDevices !== 'function') return null;
        const device = (await navigator.bluetooth.getDevices()).find((d) => d.id === id);
        if (!device || typeof device.watchAdvertisements !== 'function') return null;
        const abort = new AbortController();
        const seen = new Promise((resolve) => {
            device.addEventListener('advertisementreceived', () => resolve(null), { once: true, signal: abort.signal });
            setTimeout(() => resolve(null), waitMs);
        });
        await device.watchAdvertisements({ signal: abort.signal });
        setTimeout(() => abort.abort(), windowMs);
        await seen;
        return null;
    })()""",
)

private fun hasWebBluetooth(): Boolean = js("typeof navigator !== 'undefined' && !!navigator.bluetooth")

// Kable turns a missing getDevices() into an InternalError; Chrome exposes it only with its new permissions backend.
private fun hasGetDevices(): Boolean = js(
    "typeof navigator !== 'undefined' && !!navigator.bluetooth && typeof navigator.bluetooth.getDevices === 'function'",
)
