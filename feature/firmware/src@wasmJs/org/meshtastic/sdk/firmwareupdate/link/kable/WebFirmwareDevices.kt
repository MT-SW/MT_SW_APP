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
@file:Suppress("UnusedParameter") // read by name inside the js() bodies

package org.meshtastic.sdk.firmwareupdate.link.kable

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.core.ble.MeshtasticBleConstants
import org.meshtastic.core.common.util.awaitOrThrowException
import kotlin.js.Promise
import kotlin.uuid.Uuid

/** A request for the user to choose a device in the browser's chooser; it opens only from a click. */
class WebDevicePick(private val onConfirm: () -> Unit, private val onDismiss: () -> Unit) {
    /** Call straight from a click handler: the browser refuses the chooser otherwise. */
    fun confirm() = onConfirm()

    fun dismiss() = onDismiss()
}

/** A radio the browser let this page use. */
class WebDevice(val id: String, val name: String?)

/**
 * The devices the browser let this page use for a firmware update. A radio restarting into update mode is a new device
 * to the browser, so the user has to point at it; [pending] is what the app shows that question from.
 */
object WebFirmwareDevices {
    private val picked = mutableMapOf<Uuid, WebDevice>()

    private val request = MutableStateFlow<WebDevicePick?>(null)
    val pending: StateFlow<WebDevicePick?> = request

    /** The device already chosen for [service] in this session. */
    fun pickedFor(service: Uuid): WebDevice? = picked[service]

    /** Asks the user to choose a device offering [service]; null when they decline. */
    @Suppress("TooGenericExceptionCaught")
    suspend fun ask(service: Uuid): WebDevice? {
        val asked = CompletableDeferred<Promise<JsAny>?>()
        val pick =
            WebDevicePick(
                onConfirm = {
                    request.value = null
                    // requestDevice() has to run inside the click, so it is called here and awaited below.
                    asked.complete(requestDevice(service.toString(), MeshtasticBleConstants.SERVICE_UUID.toString()))
                },
                onDismiss = {
                    request.value = null
                    asked.complete(null)
                },
            )
        request.value = pick
        val promise =
            try {
                asked.await()
            } finally {
                if (request.value === pick) request.value = null
            }
        if (promise == null) {
            Logger.i { "Web Bluetooth: the choice was cancelled" }
            return null
        }
        return try {
            val chosen = promise.awaitOrThrowException()
            Logger.i { "Web Bluetooth: a device was chosen for the update" }
            WebDevice(deviceId(chosen), deviceName(chosen)).also { picked[service] = it }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Logger.w(e) { "Web Bluetooth device request refused" }
            null
        }
    }
}

private fun requestDevice(service: String, radioService: String): Promise<JsAny> = js(
    """(() => {
        if (!navigator.bluetooth) return Promise.reject(new Error('This browser has no Web Bluetooth'));
        return navigator.bluetooth
            .requestDevice({ filters: [{ services: [service] }], optionalServices: [radioService] })
            .then((device) => {
                window.mtswFw = window.mtswFw || { devices: new Map() };
                window.mtswFw.devices.set(device.id, device);
                return device;
            });
    })()""",
)

private fun deviceId(device: JsAny): String = js("device.id")

private fun deviceName(device: JsAny): String? = js("device.name || null")
