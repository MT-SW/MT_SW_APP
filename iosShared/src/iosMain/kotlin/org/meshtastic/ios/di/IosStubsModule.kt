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
package org.meshtastic.ios.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import org.meshtastic.core.domain.usecase.settings.CleanNodeDatabaseUseCase
import org.meshtastic.core.repository.AppWidgetUpdater
import org.meshtastic.core.repository.LocationRepository
import org.meshtastic.core.repository.MagneticFieldProvider
import org.meshtastic.core.repository.MeshWorkerManager
import org.meshtastic.core.repository.NoopAppWidgetUpdater
import org.meshtastic.core.repository.NoopMagneticFieldProvider
import org.meshtastic.core.repository.NoopPlatformAnalytics
import org.meshtastic.core.repository.PhoneLocationProvider
import org.meshtastic.core.repository.PlatformAnalytics
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.map.hud.CameraPoseProvider
import org.meshtastic.feature.map.hud.PhonePressureProvider
import org.meshtastic.feature.node.compass.CompassHeadingProvider
import org.meshtastic.ios.stub.NoopMeshWorkerManager
import org.meshtastic.ios.worker.IosNodeCleanupScheduler

/** Things the iPhone does not do yet (location, compass, barometer, widgets): the app works without them. */
@ContributesTo(AppScope::class)
@BindingContainer
object IosStubsModule {
    @Provides
    @SingleIn(AppScope::class)
    fun platformAnalytics(): PlatformAnalytics = NoopPlatformAnalytics()

    @Provides
    @SingleIn(AppScope::class)
    fun appWidgetUpdater(): AppWidgetUpdater = NoopAppWidgetUpdater()

    @Provides
    @SingleIn(AppScope::class)
    fun meshWorkerManager(): MeshWorkerManager = NoopMeshWorkerManager()

    @Provides
    @SingleIn(AppScope::class)
    fun nodeCleanupScheduler(
        uiPrefs: UiPrefs,
        cleanNodeDatabaseUseCase: CleanNodeDatabaseUseCase,
    ): IosNodeCleanupScheduler =
        IosNodeCleanupScheduler(uiPrefs = uiPrefs, cleanNodeDatabaseUseCase = cleanNodeDatabaseUseCase)

    @Provides
    @SingleIn(AppScope::class)
    fun locationRepository(provider: PhoneLocationProvider): LocationRepository =
        org.meshtastic.ios.sensor.IosLocationRepository(provider)

    @Provides
    @SingleIn(AppScope::class)
    fun compassHeadingProvider(): CompassHeadingProvider = org.meshtastic.ios.sensor.IosCompassHeadingProvider()

    @Provides
    @SingleIn(AppScope::class)
    fun phoneLocationProvider(): PhoneLocationProvider = org.meshtastic.ios.sensor.IosPhoneLocationProvider()

    @Provides
    @SingleIn(AppScope::class)
    fun magneticFieldProvider(): MagneticFieldProvider = NoopMagneticFieldProvider()

    @Provides
    @SingleIn(AppScope::class)
    fun cameraPoseProvider(): CameraPoseProvider = org.meshtastic.feature.map.hud.IosCameraPoseProvider()

    @Provides
    @SingleIn(AppScope::class)
    fun phonePressureProvider(): PhonePressureProvider = org.meshtastic.ios.sensor.IosPhonePressureProvider()
}
