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
package org.meshtastic.feature.firmware

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuEvent
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuLibrary
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuRequest
import platform.Foundation.NSNotification
import platform.Foundation.NSNotificationCenter
import platform.Foundation.NSOperationQueue

// The same names as in iosApp/MTSWApp/NordicDfuBridge.swift.
private const val START = "MTSWNordicDfuStart"
private const val ABORT = "MTSWNordicDfuAbort"
private const val EVENT = "MTSWNordicDfuEvent"

/** Nordic's iOS DFU library is Swift, so the app target runs it and the two sides talk through notifications. */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class IosNordicDfuLibrary : NordicDfuLibrary {
    override val isAvailable: Boolean = true

    override fun flash(request: NordicDfuRequest): Flow<NordicDfuEvent> = callbackFlow {
        val center = NSNotificationCenter.defaultCenter
        var finished = false
        val observer =
            center.addObserverForName(EVENT, null, NSOperationQueue.mainQueue) { note: NSNotification? ->
                val event = note?.userInfo?.toEvent() ?: return@addObserverForName
                if (event is NordicDfuEvent.Completed || event is NordicDfuEvent.Failed) finished = true
                trySend(event)
                if (finished) close()
            }
        val tuning = request.tuning
        center.postNotificationName(
            START,
            null,
            mapOf<Any?, Any?>(
                "zip" to request.zipUri,
                "address" to request.address,
                "receipt" to tuning.receiptInterval.toString(),
                "dataDelayMillis" to tuning.dataDelayMillis.toString(),
                "scanSeconds" to tuning.scanSeconds.toString(),
                "attempts" to tuning.attempts.toString(),
            ),
        )
        awaitClose {
            center.removeObserver(observer)
            if (!finished) {
                Logger.i { "Nordic DFU: cancelled, aborting" }
                center.postNotificationName(ABORT, null)
            }
        }
    }

    private fun Map<Any?, *>.toEvent(): NordicDfuEvent? = when (this["type"] as? String) {
        "connecting" -> NordicDfuEvent.Connecting

        "enteringDfu" -> NordicDfuEvent.EnteringDfu

        "progress" ->
            NordicDfuEvent.Progress(
                (this["percent"] as? String)?.toIntOrNull() ?: 0,
                (this["speed"] as? String)?.toIntOrNull() ?: 0,
            )

        "validating" -> NordicDfuEvent.Validating

        "completed" -> NordicDfuEvent.Completed

        "failed" -> NordicDfuEvent.Failed(this["message"] as? String ?: "")

        else -> null
    }
}
