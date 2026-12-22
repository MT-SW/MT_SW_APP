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
package org.meshtastic.core.datastore

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Plain holder for the fw+ `local_stats_extended` fields. Kept local to `core:datastore` (instead of reusing
 * `core.model.util.LocalStatsExtended`) to avoid adding a new inter-module dependency for 7 ints — the mapping to the
 * domain type happens in `core:data` where both modules are already available.
 */
data class LocalStatsExtendedPrefs(
    val memoryFreeCheap: Int = 0,
    val memoryTotal: Int = 0,
    val cpuUsagePercent: Int = 0,
    val flashUsedBytes: Int = 0,
    val flashTotalBytes: Int = 0,
    val memoryPsramFree: Int = 0,
    val memoryPsramTotal: Int = 0,
    val wifiRssi: Int = 0,
    val wifiDrops: Int = 0,
    val wifiDropReason: Int = 0,
    val bleRssi: Int = 0,
)

/**
 * Persists the latest fw+ `local_stats_extended` telemetry snapshot in the shared core store ([CoreValues]) — the same
 * store already used by [BootloaderWarningDataSource] and others — rather than a new dedicated DataStore file.
 */
@SingleIn(AppScope::class)
@Inject
open class LocalStatsExtendedDataSource(private val store: CoreValues) {

    private object PreferencesKeys {
        const val MEMORY_FREE_CHEAP = "local-stats-extended-memory-free-cheap"
        const val MEMORY_TOTAL = "local-stats-extended-memory-total"
        const val CPU_USAGE_PERCENT = "local-stats-extended-cpu-usage-percent"
        const val FLASH_USED_BYTES = "local-stats-extended-flash-used-bytes"
        const val FLASH_TOTAL_BYTES = "local-stats-extended-flash-total-bytes"
        const val MEMORY_PSRAM_FREE = "local-stats-extended-memory-psram-free"
        const val MEMORY_PSRAM_TOTAL = "local-stats-extended-memory-psram-total"
        const val WIFI_RSSI = "local-stats-extended-wifi-rssi"
        const val WIFI_DROPS = "local-stats-extended-wifi-drops"
        const val WIFI_DROP_REASON = "local-stats-extended-wifi-drop-reason"
        const val BLE_RSSI = "local-stats-extended-ble-rssi"
    }

    open val localStatsExtendedFlow: Flow<LocalStatsExtendedPrefs> =
        store.values.map { prefs ->
            LocalStatsExtendedPrefs(
                memoryFreeCheap = (prefs[PreferencesKeys.MEMORY_FREE_CHEAP] as? Int) ?: 0,
                memoryTotal = (prefs[PreferencesKeys.MEMORY_TOTAL] as? Int) ?: 0,
                cpuUsagePercent = (prefs[PreferencesKeys.CPU_USAGE_PERCENT] as? Int) ?: 0,
                flashUsedBytes = (prefs[PreferencesKeys.FLASH_USED_BYTES] as? Int) ?: 0,
                flashTotalBytes = (prefs[PreferencesKeys.FLASH_TOTAL_BYTES] as? Int) ?: 0,
                memoryPsramFree = (prefs[PreferencesKeys.MEMORY_PSRAM_FREE] as? Int) ?: 0,
                memoryPsramTotal = (prefs[PreferencesKeys.MEMORY_PSRAM_TOTAL] as? Int) ?: 0,
                wifiRssi = (prefs[PreferencesKeys.WIFI_RSSI] as? Int) ?: 0,
                wifiDrops = (prefs[PreferencesKeys.WIFI_DROPS] as? Int) ?: 0,
                wifiDropReason = (prefs[PreferencesKeys.WIFI_DROP_REASON] as? Int) ?: 0,
                bleRssi = (prefs[PreferencesKeys.BLE_RSSI] as? Int) ?: 0,
            )
        }

    open suspend fun setLocalStatsExtended(stats: LocalStatsExtendedPrefs) {
        store.putAll(
            mapOf(
                PreferencesKeys.MEMORY_FREE_CHEAP to stats.memoryFreeCheap,
                PreferencesKeys.MEMORY_TOTAL to stats.memoryTotal,
                PreferencesKeys.CPU_USAGE_PERCENT to stats.cpuUsagePercent,
                PreferencesKeys.FLASH_USED_BYTES to stats.flashUsedBytes,
                PreferencesKeys.FLASH_TOTAL_BYTES to stats.flashTotalBytes,
                PreferencesKeys.MEMORY_PSRAM_FREE to stats.memoryPsramFree,
                PreferencesKeys.MEMORY_PSRAM_TOTAL to stats.memoryPsramTotal,
                PreferencesKeys.WIFI_RSSI to stats.wifiRssi,
                PreferencesKeys.WIFI_DROPS to stats.wifiDrops,
                PreferencesKeys.WIFI_DROP_REASON to stats.wifiDropReason,
                PreferencesKeys.BLE_RSSI to stats.bleRssi,
            ),
        )
    }
}
