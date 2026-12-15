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
package org.meshtastic.core.service

import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import org.meshtastic.core.repository.MeshWorkerManager
import org.meshtastic.core.repository.PersistedPacketId
import org.meshtastic.core.service.worker.AppUpdateWorker
import org.meshtastic.core.service.worker.NodeCleanupWorker
import org.meshtastic.core.service.worker.SendMessageWorker
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.toJavaDuration

/** The unique-work request for sending one persisted message: what to enqueue, as plain data. */
data class SendMessageWorkSpec(
    val uniqueName: String,
    val existingWorkPolicy: ExistingWorkPolicy,
    val packetUuid: Long,
    val myNodeNum: Int,
)

/** Keyed per persisted row and KEEP, so scheduling the same row twice never replaces a send that is already running. */
fun sendMessageWorkSpec(persistedId: PersistedPacketId) = SendMessageWorkSpec(
    uniqueName = "${SendMessageWorker.WORK_NAME_PREFIX}${persistedId.myNodeNum}_${persistedId.uuid}",
    existingWorkPolicy = ExistingWorkPolicy.KEEP,
    packetUuid = persistedId.uuid,
    myNodeNum = persistedId.myNodeNum,
)

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class AndroidMeshWorkerManager(private val workManagerProvider: Lazy<WorkManager>) : MeshWorkerManager {
    /** Resolved on first use: WorkManager exists only once the app has initialised it. */
    private val workManager: WorkManager
        get() = workManagerProvider.value

    override fun enqueueSendMessage(persistedId: PersistedPacketId) {
        val spec = sendMessageWorkSpec(persistedId)
        val workRequest =
            OneTimeWorkRequestBuilder<SendMessageWorker>()
                .setInputData(
                    workDataOf(
                        SendMessageWorker.KEY_PACKET_UUID to spec.packetUuid,
                        SendMessageWorker.KEY_MY_NODE_NUM to spec.myNodeNum,
                    ),
                )
                .build()
        workManager.enqueueUniqueWork(spec.uniqueName, spec.existingWorkPolicy, workRequest)
    }

    override fun scheduleAppUpdateCheck() {
        val request =
            PeriodicWorkRequestBuilder<AppUpdateWorker>(repeatInterval = 12.hours.toJavaDuration())
                .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
                .build()

        workManager.enqueueUniquePeriodicWork(AppUpdateWorker.WORK_NAME, ExistingPeriodicWorkPolicy.UPDATE, request)
    }

    override fun scheduleNodeCleanup(intervalDays: Int) {
        val cleanupRequest =
            PeriodicWorkRequestBuilder<NodeCleanupWorker>(repeatInterval = intervalDays.days.toJavaDuration()).build()

        workManager.enqueueUniquePeriodicWork(
            NodeCleanupWorker.WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            cleanupRequest,
        )
    }
}
