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
package org.meshtastic.feature.firmware.backup

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import okio.ByteString.Companion.decodeBase64
import org.meshtastic.core.common.di.ApplicationCoroutineScope
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.domain.usecase.settings.InstallProfileUseCase
import org.meshtastic.core.repository.DeviceBackupPrefs
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioConfigRepository
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.proto.Config
import org.meshtastic.proto.DeviceProfile
import org.meshtastic.sdk.ConnectionState
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

private const val KEPT_COPIES = 3
private val READ_TIMEOUT = 5.seconds
private val RESTORE_WATCH = 15.minutes

/** One stored copy of a device's settings. */
data class StoredBackup(val timeMillis: Long, val profile: DeviceProfile)

internal fun StoredBackup.toEntry(): String = "$timeMillis:${profile.encodeByteString().base64()}"

internal fun parseBackupEntry(entry: String): StoredBackup? = runCatching {
    val time = entry.substringBefore(':').toLong()
    val bytes = requireNotNull(entry.substringAfter(':').decodeBase64())
    StoredBackup(time, DeviceProfile.ADAPTER.decode(bytes))
}
    .getOrNull()

/**
 * Copies the connected device's settings (names, configuration, modules, channels, keys) and puts them back. It is a
 * separate step next to the firmware update: nothing here is allowed to stop or fail an update.
 */
@SingleIn(AppScope::class)
@Inject
open class DeviceSettingsBackup(
    private val prefs: DeviceBackupPrefs,
    private val radioConfigRepository: RadioConfigRepository,
    private val nodeRepository: NodeRepository,
    private val serviceRepository: ServiceRepository,
    private val installProfile: InstallProfileUseCase,
    private val scope: ApplicationCoroutineScope,
) {
    private var watch: Job? = null

    /** Called right before a flash. [mayRestore] is false when the user chose to erase the device. */
    open suspend fun beforeUpdate(mayRestore: Boolean) {
        watch?.cancel()
        if (!prefs.autoBackup.value) {
            Logger.i { "Device backup: automatic copy is off" }
            return
        }
        val nodeNum = save() ?: return
        if (mayRestore && prefs.autoRestore.value) watch = scope.launch { restoreIfWiped(nodeNum) }
    }

    /** Saves a copy of the connected device. Returns its node number, or null when nothing was saved. */
    open suspend fun save(): Int? = try {
        withTimeoutOrNull(READ_TIMEOUT) {
            val nodeNum = nodeRepository.myNodeInfo.value?.myNodeNum
            if (nodeNum == null || serviceRepository.connectionState.value !is ConnectionState.Connected) {
                Logger.i { "Device backup: skipped, no connected device" }
                return@withTimeoutOrNull null
            }
            val profile = radioConfigRepository.deviceProfileFlow.first()
            // A wiped device must never push a good copy out.
            if (profile.isWiped()) {
                Logger.i { "Device backup: skipped, the device has default settings" }
                return@withTimeoutOrNull null
            }
            val older = prefs.backups(nodeNum).first()
            val entry = StoredBackup(nowMillis, profile).toEntry()
            prefs.setBackups(nodeNum, (listOf(entry) + older).take(KEPT_COPIES))
            Logger.i { "Device backup: saved, copies=${minOf(older.size + 1, KEPT_COPIES)}" }
            nodeNum
        }
    } catch (e: CancellationException) {
        throw e
    } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
        Logger.w(e) { "Device backup: saving failed" }
        null
    }

    /** Writes [backup] back to the connected device, only when it is the device [nodeNum] it came from. */
    open suspend fun restore(nodeNum: Int, backup: StoredBackup): Boolean = try {
        val node = nodeRepository.ourNodeInfo.value
        if (node?.num != nodeNum || serviceRepository.connectionState.value !is ConnectionState.Connected) {
            Logger.w { "Device backup: restore skipped, that device is not connected" }
            false
        } else {
            Logger.i { "Device backup: restoring" }
            val lora = radioConfigRepository.localConfigFlow.first().lora
            installProfile(nodeNum, backup.profile, node.user, lora, isLocal = true)
            Logger.i { "Device backup: restore sent" }
            true
        }
    } catch (e: CancellationException) {
        throw e
    } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
        Logger.w(e) { "Device backup: restore failed" }
        false
    }

    private suspend fun restoreIfWiped(nodeNum: Int) {
        val wiped =
            withTimeoutOrNull(RESTORE_WATCH) {
                combine(
                    serviceRepository.connectionState,
                    nodeRepository.ourNodeInfo,
                    radioConfigRepository.localConfigFlow,
                ) { connection, node, config ->
                    connection is ConnectionState.Connected &&
                        node?.num == nodeNum &&
                        config.lora?.region == Config.LoRaConfig.RegionCode.UNSET
                }
                    .first { it }
            }
        if (wiped != true) return
        Logger.i { "Device backup: device came back with default settings" }
        val latest = prefs.backups(nodeNum).first().firstNotNullOfOrNull(::parseBackupEntry) ?: return
        restore(nodeNum, latest)
    }

    private fun DeviceProfile.isWiped(): Boolean {
        val region = config?.lora?.region
        return region == null || region == Config.LoRaConfig.RegionCode.UNSET
    }
}
