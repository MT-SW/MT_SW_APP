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
package org.meshtastic.desktop.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import org.meshtastic.core.network.update.AppUpdateService
import org.meshtastic.core.repository.ProfileHandoffOperations
import org.meshtastic.core.repository.SosAlarmCenter
import org.meshtastic.desktop.worker.DesktopNodeCleanupScheduler

/** Nasze wejścia do grafu dla komputera (zastępują dawne koinInject). */
@ContributesTo(AppScope::class)
interface DesktopAppMtswAccessors {
    val appUpdateService: AppUpdateService
    val profileHandoff: ProfileHandoffOperations
    val desktopNodeCleanupScheduler: DesktopNodeCleanupScheduler
    val sosAlarmCenter: SosAlarmCenter
}
