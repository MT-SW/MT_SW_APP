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
package org.meshtastic.core.testing.prefs

import kotlinx.coroutines.flow.MutableStateFlow
import org.meshtastic.core.repository.NotificationPrefs

@Suppress("TooManyFunctions")
class FakeNotificationPrefs : NotificationPrefs {
    override val messagesEnabled = MutableStateFlow(true)

    override fun setMessagesEnabled(enabled: Boolean) {
        messagesEnabled.value = enabled
    }

    override val nodeEventsEnabled = MutableStateFlow(true)

    override fun setNodeEventsEnabled(enabled: Boolean) {
        nodeEventsEnabled.value = enabled
    }

    override val nodeEventsAutoDisabledForEvent = MutableStateFlow(false)

    override fun setNodeEventsAutoDisabledForEvent(disabled: Boolean) {
        nodeEventsAutoDisabledForEvent.value = disabled
    }

    /** Every `isEventFirmware` value passed to [applyEventFirmwareNodeEventDefault], in call order. */
    val eventFirmwareDefaults = mutableListOf<Boolean>()

    override fun applyEventFirmwareNodeEventDefault(isEventFirmware: Boolean) {
        eventFirmwareDefaults += isEventFirmware
        when {
            isEventFirmware && !nodeEventsAutoDisabledForEvent.value && nodeEventsEnabled.value -> {
                nodeEventsEnabled.value = false
                nodeEventsAutoDisabledForEvent.value = true
            }

            !isEventFirmware && nodeEventsAutoDisabledForEvent.value -> {
                nodeEventsEnabled.value = true
                nodeEventsAutoDisabledForEvent.value = false
            }
        }
    }

    override val lowBatteryEnabled = MutableStateFlow(true)

    override fun setLowBatteryEnabled(enabled: Boolean) {
        lowBatteryEnabled.value = enabled
    }

    override val soundWhileOpen = MutableStateFlow(false)

    override fun setSoundWhileOpen(enabled: Boolean) {
        soundWhileOpen.value = enabled
    }

    override val reactionsEnabled = MutableStateFlow(true)

    override fun setReactionsEnabled(enabled: Boolean) {
        reactionsEnabled.value = enabled
    }

    override suspend fun loadReactionsEnabled(): Boolean = reactionsEnabled.value

    override val newWaypointsEnabled = MutableStateFlow(true)

    override fun setNewWaypointsEnabled(enabled: Boolean) {
        newWaypointsEnabled.value = enabled
    }

    override suspend fun loadNewWaypointsEnabled(): Boolean = newWaypointsEnabled.value

    override val alertsEnabled = MutableStateFlow(true)

    override fun setAlertsEnabled(enabled: Boolean) {
        alertsEnabled.value = enabled
    }

    override val radioNoticesEnabled = MutableStateFlow(true)

    override fun setRadioNoticesEnabled(enabled: Boolean) {
        radioNoticesEnabled.value = enabled
    }

    override val updatesEnabled = MutableStateFlow(true)

    override fun setUpdatesEnabled(enabled: Boolean) {
        updatesEnabled.value = enabled
    }

    override val nodeSilenceEnabled = MutableStateFlow(true)

    override fun setNodeSilenceEnabled(enabled: Boolean) {
        nodeSilenceEnabled.value = enabled
    }

    override val nodeActiveEnabled = MutableStateFlow(false)

    override fun setNodeActiveEnabled(enabled: Boolean) {
        nodeActiveEnabled.value = enabled
    }

    override val geofenceAlertOptIns = MutableStateFlow<Set<Int>>(emptySet())

    override fun setGeofenceAlertOptIn(waypointId: Int, enabled: Boolean) {
        geofenceAlertOptIns.value =
            geofenceAlertOptIns.value.toMutableSet().apply { if (enabled) add(waypointId) else remove(waypointId) }
    }

    override val nodeSilenceAlerts = MutableStateFlow<Map<Int, Int>>(emptyMap())

    override fun setNodeSilenceAlert(nodeNum: Int, minutes: Int?) {
        nodeSilenceAlerts.value =
            nodeSilenceAlerts.value.toMutableMap().apply {
                if (minutes == null || minutes <= 0) remove(nodeNum) else put(nodeNum, minutes)
            }
    }

    override val nodeSilenceQuietHours = MutableStateFlow<org.meshtastic.core.repository.QuietHours?>(null)

    override fun setNodeSilenceQuietHours(hours: org.meshtastic.core.repository.QuietHours?) {
        nodeSilenceQuietHours.value = hours
    }

    override val nodeActiveAlerts = MutableStateFlow<Set<Int>>(emptySet())

    override fun setNodeActiveAlert(nodeNum: Int, enabled: Boolean) {
        nodeActiveAlerts.value =
            nodeActiveAlerts.value.toMutableSet().apply { if (enabled) add(nodeNum) else remove(nodeNum) }
    }

    override val nodeAwayAlerts = MutableStateFlow<Set<Int>>(emptySet())

    override fun setNodeAwayAlert(nodeNum: Int, enabled: Boolean) {
        nodeAwayAlerts.value =
            nodeAwayAlerts.value.toMutableSet().apply { if (enabled) add(nodeNum) else remove(nodeNum) }
    }

    override val nodeSilenceCountRelayed = MutableStateFlow<Set<Int>>(emptySet())

    override fun setNodeSilenceCountRelayed(nodeNum: Int, enabled: Boolean) {
        nodeSilenceCountRelayed.value =
            nodeSilenceCountRelayed.value.toMutableSet().apply { if (enabled) add(nodeNum) else remove(nodeNum) }
    }
}
