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
import dev.zacsweers.metro.Binds
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import io.ktor.client.HttpClient
import io.ktor.client.engine.darwin.Darwin
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okio.FileSystem
import okio.Path.Companion.toPath
import org.meshtastic.core.ble.BluetoothRepository
import org.meshtastic.core.data.datasource.BundledAssetReader
import org.meshtastic.core.data.radio.RadioSessionPipeline
import org.meshtastic.core.di.CoroutineDispatchers
import org.meshtastic.core.network.HttpClientDefaults
import org.meshtastic.core.network.configureDefaultRetry
import org.meshtastic.core.network.service.ApiService
import org.meshtastic.core.network.service.ApiServiceImpl
import org.meshtastic.core.repository.ActiveConversationTracker
import org.meshtastic.core.repository.ConnectionStateProvider
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.MessageQueue
import org.meshtastic.core.repository.NeighborInfoResponseProvider
import org.meshtastic.core.repository.NotificationManager
import org.meshtastic.core.repository.NotificationPrefs
import org.meshtastic.core.repository.PacketRepository
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioLinks
import org.meshtastic.core.repository.RadioTransportSource
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.core.repository.ServiceStateWriter
import org.meshtastic.core.repository.SharedRadioTransports
import org.meshtastic.core.repository.TracerouteResponseProvider
import org.meshtastic.core.service.ServiceRepositoryImpl
import org.meshtastic.ios.notification.IosMeshNotificationManager
import org.meshtastic.ios.notification.IosNotificationManager
import org.meshtastic.ios.radio.IosMessageQueue
import org.meshtastic.ios.radio.IosRadioLinks
import platform.Foundation.NSBundle

/** Radio, network, notifications and message queue for iPhone. */
@ContributesTo(AppScope::class)
@BindingContainer
object IosRuntimeModule {
    @Provides
    @SingleIn(AppScope::class)
    fun serviceRepositoryImpl(): ServiceRepositoryImpl = ServiceRepositoryImpl()

    @Provides
    @SingleIn(AppScope::class)
    fun radioLinks(
        bluetoothRepository: BluetoothRepository,
        pipeline: RadioSessionPipeline,
        shared: Lazy<SharedRadioTransports>,
    ): IosRadioLinks = IosRadioLinks(bluetoothRepository, pipeline, shared)

    @Provides fun radioLinksBinding(links: IosRadioLinks): RadioLinks = links

    @Provides fun radioTransportSource(links: IosRadioLinks): RadioTransportSource = links

    @Provides
    @SingleIn(AppScope::class)
    fun notificationManager(prefs: NotificationPrefs, tracker: ActiveConversationTracker): NotificationManager =
        IosNotificationManager(prefs, tracker)

    @Provides
    @SingleIn(AppScope::class)
    fun meshNotificationManager(notificationManager: NotificationManager): MeshNotificationManager =
        IosMeshNotificationManager(notificationManager)

    @Provides
    @SingleIn(AppScope::class)
    fun messageQueue(
        packetRepository: PacketRepository,
        radioController: RadioController,
        dispatchers: CoroutineDispatchers,
    ): MessageQueue = IosMessageQueue(
        packetRepository = packetRepository,
        radioController = radioController,
        dispatchers = dispatchers,
    )

    @Provides
    @SingleIn(AppScope::class)
    fun apiService(httpClient: HttpClient): ApiService = ApiServiceImpl(httpClient)

    @Provides
    @SingleIn(AppScope::class)
    fun httpClient(json: Json): HttpClient = HttpClient(Darwin) {
        install(ContentNegotiation) { json(json) }
        install(DefaultRequest) {
            url(HttpClientDefaults.API_BASE_URL)
            header(HttpHeaders.UserAgent, "MT_SW-iOS")
        }
        install(HttpTimeout) {
            requestTimeoutMillis = HttpClientDefaults.REQUEST_TIMEOUT_MS
            connectTimeoutMillis = HttpClientDefaults.TIMEOUT_MS
            socketTimeoutMillis = HttpClientDefaults.TIMEOUT_MS
        }
        install(HttpRequestRetry) { configureDefaultRetry() }
    }

    /**
     * The bundled JSON assets (firmware releases, device list, links ...) are copied into the app by `project.yml` from
     * the same folder the Android app reads, so a fresh install has them before the first network refresh.
     */
    @Provides
    @SingleIn(AppScope::class)
    fun bundledAssetReader(): BundledAssetReader = BundledAssetReader { name ->
        val path = NSBundle.mainBundle.pathForResource(name.substringBeforeLast('.'), name.substringAfterLast('.', ""))
        path?.let { runCatching { FileSystem.SYSTEM.source(it.toPath()) }.getOrNull() }
    }
}

/** Jedna instancja [ServiceRepositoryImpl] służy pod wszystkimi swoimi interfejsami (jak na komputerze). */
@ContributesTo(AppScope::class)
@BindingContainer
interface IosRuntimeBinds {
    @Binds val ServiceRepositoryImpl.bindServiceRepository: ServiceRepository

    @Binds val ServiceRepositoryImpl.bindConnectionStateProvider: ConnectionStateProvider

    @Binds val ServiceRepositoryImpl.bindTracerouteResponseProvider: TracerouteResponseProvider

    @Binds val ServiceRepositoryImpl.bindNeighborInfoResponseProvider: NeighborInfoResponseProvider

    @Binds val ServiceRepositoryImpl.bindServiceStateWriter: ServiceStateWriter
}
