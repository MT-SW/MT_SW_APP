/*
 * Copyright (c) 2027 MT_SW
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
package org.meshtastic.core.service

import co.touchlab.kermit.Logger
import com.sun.jna.Callback
import com.sun.jna.Function
import com.sun.jna.NativeLibrary
import com.sun.jna.Pointer
import com.sun.jna.Structure
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.repository.Location

private const val POLL_MS = 500L
private const val POLLS = 60
private const val MAIN_WAIT_MS = 5_000L
private const val STATUS_RESTRICTED = 1L
private const val STATUS_DENIED = 2L

/** `CLLocationCoordinate2D`, which the system returns by value. */
@Structure.FieldOrder("latitude", "longitude")
internal open class Coordinate : Structure() {
    @JvmField var latitude: Double = 0.0

    @JvmField var longitude: Double = 0.0

    class ByValue :
        Coordinate(),
        Structure.ByValue
}

private interface MainWork : Callback {
    fun invoke(context: Pointer?)
}

/** Core Location through the Objective-C runtime, as the notifications are (no helper program to build or sign). */
private object MacLocation {
    private val objc = NativeLibrary.getInstance("objc")
    private val system = NativeLibrary.getInstance("System")
    private val send: Function = objc.getFunction("objc_msgSend")
    private var manager: Pointer? = null

    /** Held here so the native side never calls something already collected. */
    private val pending = mutableSetOf<MainWork>()

    private fun selector(name: String): Pointer = objc.getFunction("sel_registerName").invokePointer(arrayOf(name))

    fun objectOf(target: Pointer, name: String): Pointer? = send.invokePointer(arrayOf(target, selector(name)))

    fun number(target: Pointer, name: String): Long = send.invokeLong(arrayOf(target, selector(name)))

    fun decimal(target: Pointer, name: String): Double = send.invokeDouble(arrayOf(target, selector(name)))

    fun coordinate(target: Pointer): Coordinate =
        send.invoke(Coordinate.ByValue::class.java, arrayOf(target, selector("coordinate"))) as Coordinate

    /** The manager belongs to the main thread, whose run loop brings it the answers. */
    suspend fun onMain(block: () -> Unit): Boolean {
        val done = CompletableDeferred<Boolean>()
        val work =
            object : MainWork {
                override fun invoke(context: Pointer?) {
                    done.complete(runCatching(block).isSuccess)
                }
            }
        synchronized(pending) { pending += work }
        system
            .getFunction("dispatch_async_f")
            .invokeVoid(arrayOf(system.getGlobalVariableAddress("_dispatch_main_q"), null, work))
        return (withTimeoutOrNull(MAIN_WAIT_MS) { done.await() } ?: false).also {
            if (done.isCompleted) synchronized(pending) { pending -= work }
        }
    }

    fun start(): Pointer {
        NativeLibrary.getInstance("CoreLocation")
        val current =
            manager
                ?: run {
                    val type = objc.getFunction("objc_getClass").invokePointer(arrayOf("CLLocationManager"))
                    checkNotNull(objectOf(checkNotNull(objectOf(type, "alloc")), "init")).also { manager = it }
                }
        send.invokeVoid(arrayOf(current, selector("requestWhenInUseAuthorization")))
        send.invokeVoid(arrayOf(current, selector("startUpdatingLocation")))
        return current
    }

    fun stop(current: Pointer) = send.invokeVoid(arrayOf(current, selector("stopUpdatingLocation")))
}

/** Waits up to half a minute, which also covers the time the person takes to answer the permission question. */
internal suspend fun readMacLocation(): Location? {
    var started: Pointer? = null
    val ran = MacLocation.onMain { started = MacLocation.start() }
    return started
        ?.takeIf { ran }
        ?.let { manager ->
            try {
                awaitFix(manager)
            } finally {
                MacLocation.onMain { MacLocation.stop(manager) }
            }
        }
}

private suspend fun awaitFix(manager: Pointer): Location? {
    var fix: Location? = null
    var refused = false
    var polls = 0
    while (fix == null && !refused && polls < POLLS) {
        val status = MacLocation.number(manager, "authorizationStatus")
        refused = status == STATUS_DENIED || status == STATUS_RESTRICTED
        if (refused) {
            Logger.i { "Lokalizacja komputera: system nie pozwala (stan $status)" }
        } else {
            fix = currentFix(manager)
            if (fix == null) delay(POLL_MS)
        }
        polls++
    }
    return fix
}

private fun currentFix(manager: Pointer): Location? = MacLocation.objectOf(manager, "location")
    ?.takeIf { MacLocation.decimal(it, "horizontalAccuracy") >= 0 }
    ?.let { fix ->
        val place = MacLocation.coordinate(fix)
        Location(
            latitude = place.latitude,
            longitude = place.longitude,
            mslAltitudeMeters = MacLocation.decimal(fix, "altitude"),
            accuracyMeters = MacLocation.decimal(fix, "horizontalAccuracy").toFloat(),
            timeMillis = nowMillis,
        )
    }
