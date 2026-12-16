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

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import org.meshtastic.core.common.BuildConfigProvider
import org.meshtastic.core.common.di.PROCESS_LIFECYCLE

/**
 * Lifecycle of the whole app: on iPhone the process is treated as always resumed (the app keeps its Bluetooth link).
 */
internal class IosProcessLifecycleOwner : LifecycleOwner {
    private val registry = LifecycleRegistry(this)

    init {
        registry.currentState = Lifecycle.State.RESUMED
    }

    override val lifecycle: Lifecycle
        get() = registry
}

/** iPhone platform basics: build information and the process lifecycle. */
@ContributesTo(AppScope::class)
@BindingContainer
object IosPlatformModule {
    @Provides
    @SingleIn(AppScope::class)
    fun buildConfigProvider(): BuildConfigProvider = object : BuildConfigProvider {
        override val isDebug: Boolean = false
        override val applicationId: String = "pl.sw.mt"
        override val versionCode: Int = 1
        override val versionName: String = "2.8.5"
        override val absoluteMinFwVersion: String = "2.3.15"
        override val minFwVersion: String = "2.5.14"
    }

    @Provides
    @SingleIn(AppScope::class)
    internal fun processLifecycleOwner(): IosProcessLifecycleOwner = IosProcessLifecycleOwner()

    @Provides
    @SingleIn(AppScope::class)
    @Named(PROCESS_LIFECYCLE)
    internal fun processLifecycle(owner: IosProcessLifecycleOwner): Lifecycle = owner.lifecycle
}
