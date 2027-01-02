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
package org.meshtastic.ios.notification

import org.meshtastic.core.model.FirmwareUpdateNotice
import org.meshtastic.core.model.MeshBeaconOffer
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.repository.MeshNotificationManager
import org.meshtastic.core.repository.Notification
import org.meshtastic.core.repository.NotificationManager
import org.meshtastic.core.repository.SosAlarmStyle
import org.meshtastic.core.repository.deviceNotificationTitle
import org.meshtastic.core.repository.notificationId
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.app_update_message
import org.meshtastic.core.resources.app_update_test_message
import org.meshtastic.core.resources.app_update_title
import org.meshtastic.core.resources.firmware_update_available
import org.meshtastic.core.resources.firmware_update_notification_android
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.low_battery_message
import org.meshtastic.core.resources.low_battery_title
import org.meshtastic.core.resources.mesh_beacon_notification_body
import org.meshtastic.core.resources.mesh_beacon_notification_title
import org.meshtastic.core.resources.sos_alarm_notification_title
import org.meshtastic.proto.ClientNotification
import org.meshtastic.proto.Telemetry
import org.meshtastic.sdk.ConnectionState

private const val APP_UPDATE_NOTIFICATION_ID = 0x4D5453
private const val NETWORK_REPORT_NOTIFICATION_ID = 0x4D5454

/** The same link Android uses: a tap opens the conversation the notification came from. */
private fun openMessageLink(contactKey: String, deviceAddress: String? = null) =
    "$DEEP_LINK_BASE_URI/${NotificationDeepLinks.conversation(contactKey)}" +
        (deviceAddress?.let { "?device=$it" } ?: "")

private const val SOS_ALARM_ID = 3
private const val SOS_REPEATS = 60
private const val SOS_REPEAT_SECONDS = 10

/**
 * iPhone implementation of [MeshNotificationManager]: turns each mesh event into a [Notification] record and hands it
 * to [NotificationManager], which gates it on the user's notification preferences and shows it through the OS.
 *
 * Android-only concepts (notification channels, the foreground-service notification, updating a posted notification in
 * place) are no-ops here.
 */
@Suppress("TooManyFunctions")
class IosMeshNotificationManager(private val notificationManager: NotificationManager) : MeshNotificationManager {

    private val lowBatteryEpisodes = mutableMapOf<Int, Any>()

    override fun clearNotifications() {
        lowBatteryEpisodes.clear()
        notificationManager.cancelAll()
    }

    override fun initChannels() {
        // No-op: desktop has no Android notification channels.
    }

    override fun updateServiceStateNotification(state: ConnectionState, telemetry: Telemetry?) {
        // No-op: desktop has no foreground service notification.
    }

    override suspend fun updateMessageNotification(
        contactKey: String,
        name: String,
        message: String,
        isBroadcast: Boolean,
        channelName: String?,
        isSilent: Boolean,
    ) {
        notificationManager.dispatch(
            Notification(
                title = name,
                message = message,
                category = Notification.Category.Message,
                isSilent = isSilent,
                id = contactKey.hashCode(),
                deepLink = openMessageLink(contactKey),
            ),
        )
    }

    @Suppress("LongParameterList")
    override suspend fun showBackgroundMessageNotification(
        deviceAddress: String,
        deviceName: String,
        contactKey: String,
        sender: String,
        text: String,
        isBroadcast: Boolean,
        channelName: String?,
    ) {
        notificationManager.dispatch(
            Notification(
                title = deviceNotificationTitle(deviceName, channelName?.takeIf { isBroadcast } ?: sender),
                message = if (isBroadcast) "$sender: $text" else text,
                category = Notification.Category.Message,
                id = (deviceAddress + contactKey).hashCode(),
                deepLink = openMessageLink(contactKey, deviceAddress),
            ),
        )
    }

    override suspend fun updateWaypointNotification(
        contactKey: String,
        name: String,
        message: String,
        waypointId: Int,
        isSilent: Boolean,
    ) {
        notificationManager.dispatch(
            Notification(
                title = name,
                message = message,
                category = Notification.Category.Waypoint,
                isSilent = isSilent,
            ),
        )
    }

    override suspend fun updateReactionNotification(
        contactKey: String,
        name: String,
        emoji: String,
        isBroadcast: Boolean,
        channelName: String?,
        isSilent: Boolean,
    ) {
        notificationManager.dispatch(
            Notification(
                title = name,
                message = emoji,
                category = Notification.Category.Reaction,
                isSilent = isSilent,
                deepLink = openMessageLink(contactKey),
            ),
        )
    }

    override suspend fun showAlertNotification(contactKey: String, name: String, alert: String) {
        notificationManager.dispatch(
            Notification(
                title = name,
                message = alert,
                category = Notification.Category.Alert,
                deepLink = openMessageLink(contactKey),
            ),
        )
    }

    /**
     * The SOS alarm: ten minutes of the same notification posted every ten seconds with a ten-second siren as its
     * sound, so it sounds without a break even when the app is closed. Confirming the alarm (in the app) removes the
     * rest.
     */
    override suspend fun showSosAlarmNotification(
        contactKey: String,
        name: String,
        text: String,
        style: SosAlarmStyle,
    ) {
        notificationManager.dispatch(
            Notification(
                title = getStringSuspend(Res.string.sos_alarm_notification_title, name),
                message = text,
                category = Notification.Category.Alert,
                id = SOS_ALARM_ID,
                deepLink = openMessageLink(contactKey),
                alarm = true,
                soundName = ensureSosSoundFile(style),
                repeatTimes = SOS_REPEATS,
                repeatEverySeconds = SOS_REPEAT_SECONDS,
            ),
        )
    }

    override fun cancelSosAlarmNotification() = notificationManager.cancel(Notification.Category.Alert, SOS_ALARM_ID)

    override suspend fun showMeshBeaconNotification(offer: MeshBeaconOffer) {
        notificationManager.dispatch(
            Notification(
                title = getStringSuspend(Res.string.mesh_beacon_notification_title),
                message = offer.message.ifBlank { getStringSuspend(Res.string.mesh_beacon_notification_body) },
                category = Notification.Category.MeshBeacon,
            ),
        )
    }

    override suspend fun showNewNodeSeenNotification(node: Node, title: String) {
        notificationManager.dispatch(
            Notification(
                title = title,
                message = node.effectiveLongName,
                category = Notification.Category.NodeEvent,
                id = node.num,
            ),
        )
    }

    override fun cancelNewNodeNotification(nodeNum: Int) {
        notificationManager.cancel(Notification.Category.NodeEvent, nodeNum)
    }

    override suspend fun showNodeSilenceNotification(node: Node, title: String) {
        notificationManager.dispatch(
            Notification(
                title = title,
                message = node.effectiveLongName,
                category = Notification.Category.Silence,
                id = node.num,
            ),
        )
    }

    override fun cancelNodeSilenceNotification(nodeNum: Int) {
        notificationManager.cancel(Notification.Category.Silence, nodeNum)
    }

    override suspend fun showNodeActiveNotification(node: Node, title: String) {
        notificationManager.dispatch(
            Notification(
                title = title,
                message = node.effectiveLongName,
                category = Notification.Category.Active,
                id = node.num,
            ),
        )
    }

    // An OS notification cannot be refreshed in place, and re-posting would alert again, so only an episode's first
    // reading shows.
    override suspend fun notifyLowBattery(node: Node, isRemote: Boolean) {
        val episode = Any()
        if (lowBatteryEpisodes.containsKey(node.num)) return
        lowBatteryEpisodes[node.num] = episode
        var shown = false
        try {
            val notification =
                Notification(
                    title = getStringSuspend(Res.string.low_battery_title, node.user.short_name),
                    message =
                    getStringSuspend(
                        Res.string.low_battery_message,
                        node.effectiveLongName,
                        node.batteryLevel ?: 0,
                    ),
                    category = Notification.Category.Battery,
                    id = node.num,
                )
            // Recovery may have ended this episode while its text was resolving.
            if (lowBatteryEpisodes[node.num] !== episode) return
            shown = notificationManager.dispatch(notification)
        } finally {
            // A warning that never showed ends its own episode, so the next low reading tries again.
            if (!shown && lowBatteryEpisodes[node.num] === episode) lowBatteryEpisodes.remove(node.num)
        }
    }

    override fun cancelLowBatteryNotification(nodeNum: Int) {
        lowBatteryEpisodes.remove(nodeNum)
        notificationManager.cancel(Notification.Category.Battery, nodeNum)
    }

    override suspend fun showClientNotification(
        clientNotification: ClientNotification,
        title: String,
        severity: Notification.Type,
    ) {
        notificationManager.dispatch(
            Notification(
                title = title,
                message = clientNotification.message,
                type = severity,
                category = Notification.Category.Client,
                id = clientNotification.notificationId(),
            ),
        )
    }

    override fun clearClientNotification(clientNotification: ClientNotification) {
        notificationManager.cancel(Notification.Category.Client, clientNotification.notificationId())
    }

    override suspend fun showFirmwareUpdateNotification(notice: FirmwareUpdateNotice): Boolean =
        notificationManager.dispatch(
            Notification(
                title = getStringSuspend(Res.string.firmware_update_available),
                message =
                getStringSuspend(
                    Res.string.firmware_update_notification_android,
                    notice.currentVersion,
                    notice.stableVersion,
                ),
                category = Notification.Category.Service,
                id = notice.notificationKey.hashCode(),
            ),
        )

    // The notification only opens the app.
    override suspend fun showAppUpdateNotification(tag: String, isTest: Boolean, url: String): Boolean =
        notificationManager.dispatch(
            Notification(
                title = getStringSuspend(Res.string.app_update_title),
                message =
                getStringSuspend(
                    if (isTest) Res.string.app_update_test_message else Res.string.app_update_message,
                    tag,
                ),
                category = Notification.Category.Service,
                id = APP_UPDATE_NOTIFICATION_ID,
            ),
        )

    override suspend fun showNetworkReportNotification(title: String, message: String): Boolean =
        notificationManager.dispatch(
            Notification(
                title = title,
                message = message,
                category = Notification.Category.Service,
                id = NETWORK_REPORT_NOTIFICATION_ID,
            ),
        )

    // The reconnect-blocked notice is about an Android runtime permission; iPhone never raises it.
    override suspend fun showReconnectBlockedNotification(title: String, message: String): Boolean = false

    override suspend fun cancelMessageNotification(contactKey: String) {
        notificationManager.cancel(Notification.Category.Message, contactKey.hashCode())
        notificationManager.cancel(Notification.Category.Reaction, contactKey.hashCode())
    }
}
