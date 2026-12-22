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

import co.touchlab.kermit.Logger
import com.juul.kable.ExperimentalKableApi
import com.juul.kable.Options
import com.juul.kable.Peripheral
import com.juul.kable.requestPeripheral
import com.juul.kable.toIdentifier
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.meshtastic.core.ble.MeshtasticBleConstants
import kotlin.uuid.Uuid

/** A request for the user to choose a device in the browser's chooser; it opens only from a click. */
class WebDevicePick(private val onConfirm: () -> Unit, private val onDismiss: () -> Unit) {
    /** Call straight from a click handler: the browser refuses the chooser otherwise. */
    fun confirm() = onConfirm()

    fun dismiss() = onDismiss()
}

/**
 * The devices the browser let this page use for a firmware update. A radio restarting into update mode is a new device
 * to the browser, so the user has to point at it; [pending] is what the app shows that question from.
 */
object WebFirmwareDevices {
    private val peripherals = mutableMapOf<String, Peripheral>()
    private val advertisedServices = mutableMapOf<String, Uuid>()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val request = MutableStateFlow<WebDevicePick?>(null)
    val pending: StateFlow<WebDevicePick?> = request

    fun peripheral(address: String): Peripheral? = peripherals[address]

    /** The device already chosen for [service] in this session. */
    fun pickedFor(service: Uuid): Peripheral? =
        advertisedServices.entries.firstOrNull { it.value == service }?.let { peripherals[it.key] }

    /** Loads a device the page was granted earlier, where the browser can list those. */
    @Suppress("TooGenericExceptionCaught")
    suspend fun restore(address: String) {
        if (address in peripherals) return
        try {
            Peripheral(address.toIdentifier()) {}?.let { peripherals[address] = Reusable(it) }
        } catch (e: Exception) {
            Logger.w { "Web Bluetooth cannot list granted devices: ${e::class.simpleName}" }
        }
    }

    /** Asks the user to choose a device offering [service]; null when they decline. */
    @Suppress("TooGenericExceptionCaught")
    suspend fun ask(service: Uuid): Peripheral? {
        val answer = CompletableDeferred<Peripheral?>()
        val pick =
            WebDevicePick(
                onConfirm = {
                    request.value = null
                    // Undispatched: requestDevice() has to run inside the click.
                    scope.launch(start = CoroutineStart.UNDISPATCHED) {
                        val chosen =
                            try {
                                requestPeripheral(options(service)) {}
                            } catch (e: Exception) {
                                Logger.w { "Web Bluetooth device request refused: ${e::class.simpleName}" }
                                null
                            }
                        val kept = chosen?.let { Reusable(it) }
                        if (kept != null) {
                            peripherals[kept.identifier] = kept
                            advertisedServices[kept.identifier] = service
                        }
                        answer.complete(kept)
                    }
                },
                onDismiss = {
                    request.value = null
                    answer.complete(null)
                },
            )
        request.value = pick
        return try {
            answer.await()
        } finally {
            if (request.value === pick) request.value = null
        }
    }

    private fun options(service: Uuid) = Options {
        filters { match { services = listOf(service) } }
        optionalServices = listOf(MeshtasticBleConstants.SERVICE_UUID)
    }
}

/** The link closes its peripheral after each connect; a granted web device has to survive that for the next one. */
private class Reusable(private val device: Peripheral) : Peripheral by device {
    @OptIn(ExperimentalKableApi::class)
    override val name: String?
        get() = device.name

    override fun close() = Unit
}
