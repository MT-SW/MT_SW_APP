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

import android.app.Activity
import android.content.Context
import android.net.Uri
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flowOn
import no.nordicsemi.android.dfu.DfuBaseService
import no.nordicsemi.android.dfu.DfuProgressListenerAdapter
import no.nordicsemi.android.dfu.DfuServiceInitiator
import no.nordicsemi.android.dfu.DfuServiceListenerHelper
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuEvent
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuLibrary
import org.meshtastic.feature.firmware.ota.dfu.NordicDfuRequest

private const val BYTES_PER_MILLI_TO_SECOND = 1000

/** The foreground service Nordic's library uploads from. */
class NordicDfuService : DfuBaseService() {
    override fun getNotificationTarget(): Class<out Activity> {
        val name = packageManager.getLaunchIntentForPackage(packageName)?.component?.className
        return name?.let { Class.forName(it).asSubclass(Activity::class.java) } ?: Activity::class.java
    }

    override fun isDebug(): Boolean = false
}

/** Nordic Semiconductor Android-DFU-Library (BSD-3-Clause). */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class AndroidNordicDfuLibrary(private val context: Context) : NordicDfuLibrary {
    override val isAvailable: Boolean = true

    override fun flash(request: NordicDfuRequest): Flow<NordicDfuEvent> = callbackFlow {
        var finished = false
        val listener =
            object : DfuProgressListenerAdapter() {
                override fun onDeviceConnecting(deviceAddress: String) {
                    trySend(NordicDfuEvent.Connecting)
                }

                override fun onEnablingDfuMode(deviceAddress: String) {
                    trySend(NordicDfuEvent.EnteringDfu)
                }

                override fun onProgressChanged(
                    deviceAddress: String,
                    percent: Int,
                    speed: Float,
                    avgSpeed: Float,
                    currentPart: Int,
                    partsTotal: Int,
                ) {
                    trySend(NordicDfuEvent.Progress(percent, (avgSpeed * BYTES_PER_MILLI_TO_SECOND).toInt()))
                }

                override fun onFirmwareValidating(deviceAddress: String) {
                    trySend(NordicDfuEvent.Validating)
                }

                override fun onDfuCompleted(deviceAddress: String) {
                    finished = true
                    trySend(NordicDfuEvent.Completed)
                    close()
                }

                override fun onDfuAborted(deviceAddress: String) {
                    finished = true
                    trySend(NordicDfuEvent.Failed("aborted"))
                    close()
                }

                override fun onError(deviceAddress: String, error: Int, errorType: Int, message: String?) {
                    Logger.w { "Nordic DFU: error $error type $errorType $message" }
                    finished = true
                    trySend(NordicDfuEvent.Failed("$message ($error)"))
                    close()
                }
            }
        DfuServiceListenerHelper.registerProgressListener(context, listener)
        DfuServiceInitiator.createDfuNotificationChannel(context)
        val tuning = request.tuning
        val initiator =
            DfuServiceInitiator(request.address)
                .setKeepBond(true)
                .setNumberOfRetries((tuning.attempts - 1).coerceAtLeast(0))
                .setPacketsReceiptNotificationsEnabled(true)
                .setPacketsReceiptNotificationsValue(tuning.receiptInterval)
                .setPrepareDataObjectDelay(tuning.dataDelayMillis.toLong())
                .setRebootTime(tuning.rebootSeconds * BYTES_PER_MILLI_TO_SECOND.toLong())
                .setScanTimeout(tuning.scanSeconds * BYTES_PER_MILLI_TO_SECOND.toLong())
                .setZip(Uri.parse(request.zipUri))
        if (tuning.smallPackets) initiator.disableMtuRequest()
        val controller = initiator.start(context, NordicDfuService::class.java)
        awaitClose {
            DfuServiceListenerHelper.unregisterProgressListener(context, listener)
            if (!finished) {
                Logger.i { "Nordic DFU: cancelled, aborting" }
                controller.abort()
            }
        }
    }
        .flowOn(Dispatchers.Main)
}
