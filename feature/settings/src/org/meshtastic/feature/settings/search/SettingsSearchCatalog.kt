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
package org.meshtastic.feature.settings.search

import org.jetbrains.compose.resources.StringResource
import org.meshtastic.core.model.schemaEnumValuePrefixes
import org.meshtastic.core.navigation.FirmwareRoute
import org.meshtastic.core.navigation.Route
import org.meshtastic.core.navigation.SettingsRoute
import org.meshtastic.core.navigation.WifiProvisionRoute
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.about
import org.meshtastic.core.resources.acknowledgements
import org.meshtastic.core.resources.ai_assistant_title
import org.meshtastic.core.resources.ai_models_title
import org.meshtastic.core.resources.ai_unload_title
import org.meshtastic.core.resources.allStringResources
import org.meshtastic.core.resources.antenna_calc_title
import org.meshtastic.core.resources.app_data_title
import org.meshtastic.core.resources.app_icon_title
import org.meshtastic.core.resources.app_log_choose_folder
import org.meshtastic.core.resources.app_log_level
import org.meshtastic.core.resources.app_log_recent
import org.meshtastic.core.resources.app_settings
import org.meshtastic.core.resources.app_update_check_title
import org.meshtastic.core.resources.app_update_tests_title
import org.meshtastic.core.resources.archive_title
import org.meshtastic.core.resources.auto_load_chat_images
import org.meshtastic.core.resources.auto_retry_title
import org.meshtastic.core.resources.autostart_title
import org.meshtastic.core.resources.availability_title
import org.meshtastic.core.resources.background_keepalive_title
import org.meshtastic.core.resources.background_refresh_title
import org.meshtastic.core.resources.backup_app_settings
import org.meshtastic.core.resources.backup_look
import org.meshtastic.core.resources.brightness_buttons
import org.meshtastic.core.resources.brightness_general
import org.meshtastic.core.resources.button_glow
import org.meshtastic.core.resources.button_gradient
import org.meshtastic.core.resources.button_outline
import org.meshtastic.core.resources.button_style
import org.meshtastic.core.resources.buttons_left_hand
import org.meshtastic.core.resources.chart_motion_scale
import org.meshtastic.core.resources.chart_motion_style
import org.meshtastic.core.resources.chart_style
import org.meshtastic.core.resources.chart_style_health
import org.meshtastic.core.resources.chart_style_node
import org.meshtastic.core.resources.connection_center_summary
import org.meshtastic.core.resources.connection_center_title
import org.meshtastic.core.resources.console_summary
import org.meshtastic.core.resources.console_title
import org.meshtastic.core.resources.control_style_thin
import org.meshtastic.core.resources.coverage_title
import org.meshtastic.core.resources.data_logs_title
import org.meshtastic.core.resources.db_sync_auto
import org.meshtastic.core.resources.db_sync_title
import org.meshtastic.core.resources.debug_panel
import org.meshtastic.core.resources.device_backup_auto
import org.meshtastic.core.resources.device_backup_restore
import org.meshtastic.core.resources.device_backup_restore_auto
import org.meshtastic.core.resources.device_backup_title
import org.meshtastic.core.resources.device_compare_title
import org.meshtastic.core.resources.device_pictures_boards
import org.meshtastic.core.resources.dictation_enabled_title
import org.meshtastic.core.resources.dictation_external_mic_title
import org.meshtastic.core.resources.element_group_bubbles
import org.meshtastic.core.resources.element_group_cards
import org.meshtastic.core.resources.element_group_dialogs
import org.meshtastic.core.resources.element_group_input
import org.meshtastic.core.resources.element_group_navbar
import org.meshtastic.core.resources.element_group_search
import org.meshtastic.core.resources.element_look_title
import org.meshtastic.core.resources.filter_settings
import org.meshtastic.core.resources.firmware_bootloader_manual
import org.meshtastic.core.resources.firmware_dfu_adaptive
import org.meshtastic.core.resources.firmware_dfu_attempts
import org.meshtastic.core.resources.firmware_dfu_data_delay
import org.meshtastic.core.resources.firmware_dfu_preset_long_range
import org.meshtastic.core.resources.firmware_dfu_reboot_time
import org.meshtastic.core.resources.firmware_dfu_receipt
import org.meshtastic.core.resources.firmware_dfu_retry_delay
import org.meshtastic.core.resources.firmware_dfu_scan_time
import org.meshtastic.core.resources.firmware_dfu_small_packets
import org.meshtastic.core.resources.firmware_dfu_start_delay
import org.meshtastic.core.resources.firmware_dfu_title
import org.meshtastic.core.resources.firmware_dfu_use_nordic
import org.meshtastic.core.resources.firmware_dfu_wait
import org.meshtastic.core.resources.firmware_esp_tools_auto_backup
import org.meshtastic.core.resources.firmware_esp_tools_backup
import org.meshtastic.core.resources.firmware_esp_tools_monitor
import org.meshtastic.core.resources.firmware_esp_tools_title
import org.meshtastic.core.resources.firmware_esp_usb_advanced
import org.meshtastic.core.resources.firmware_esp_usb_compress
import org.meshtastic.core.resources.firmware_esp_usb_fast
import org.meshtastic.core.resources.firmware_esp_usb_merged
import org.meshtastic.core.resources.firmware_esp_usb_title
import org.meshtastic.core.resources.firmware_esp_usb_wipe
import org.meshtastic.core.resources.firmware_hardware_kind_title
import org.meshtastic.core.resources.firmware_maintenance_upgrade_bootloader_action
import org.meshtastic.core.resources.firmware_nrf_tools_bootloader
import org.meshtastic.core.resources.firmware_nrf_tools_erase
import org.meshtastic.core.resources.firmware_saved_bootloaders
import org.meshtastic.core.resources.firmware_saved_firmware
import org.meshtastic.core.resources.firmware_standalone_title
import org.meshtastic.core.resources.floating_nav_bar
import org.meshtastic.core.resources.font_family
import org.meshtastic.core.resources.font_size
import org.meshtastic.core.resources.font_weight
import org.meshtastic.core.resources.game_catch
import org.meshtastic.core.resources.game_link
import org.meshtastic.core.resources.game_menu
import org.meshtastic.core.resources.game_snake
import org.meshtastic.core.resources.glass_rim
import org.meshtastic.core.resources.glass_shadow
import org.meshtastic.core.resources.glass_tint
import org.meshtastic.core.resources.guard_title
import org.meshtastic.core.resources.icon_style
import org.meshtastic.core.resources.import_menu_in_top_bar
import org.meshtastic.core.resources.input_hold_buzz
import org.meshtastic.core.resources.intro_mtsw_planner_title
import org.meshtastic.core.resources.journal_title
import org.meshtastic.core.resources.kb_title
import org.meshtastic.core.resources.list_motion_scale
import org.meshtastic.core.resources.list_motion_style
import org.meshtastic.core.resources.list_reorder_delay
import org.meshtastic.core.resources.live_activity_switch
import org.meshtastic.core.resources.local_stats_title
import org.meshtastic.core.resources.log_folder_app_button
import org.meshtastic.core.resources.log_retention_days
import org.meshtastic.core.resources.look_backup_title
import org.meshtastic.core.resources.look_presets_title
import org.meshtastic.core.resources.message_motion_scale
import org.meshtastic.core.resources.message_motion_style
import org.meshtastic.core.resources.message_pulse_scale
import org.meshtastic.core.resources.message_reveal
import org.meshtastic.core.resources.mt_sw_features_title
import org.meshtastic.core.resources.mt_sw_other_title
import org.meshtastic.core.resources.mtsw_profile_title
import org.meshtastic.core.resources.nav_bar_haptics
import org.meshtastic.core.resources.nav_bar_hide
import org.meshtastic.core.resources.nav_bar_new_icons
import org.meshtastic.core.resources.nav_bar_rim
import org.meshtastic.core.resources.nav_bar_select
import org.meshtastic.core.resources.nav_bar_show
import org.meshtastic.core.resources.nethistory_title
import org.meshtastic.core.resources.network_report_setting
import org.meshtastic.core.resources.node_active_alert
import org.meshtastic.core.resources.node_chip_blink
import org.meshtastic.core.resources.node_chip_style
import org.meshtastic.core.resources.node_color_title
import org.meshtastic.core.resources.node_layout_neighbors
import org.meshtastic.core.resources.node_layout_section_title
import org.meshtastic.core.resources.node_silence_alert
import org.meshtastic.core.resources.notification_test_title
import org.meshtastic.core.resources.own_interval_chart
import org.meshtastic.core.resources.own_interval_save
import org.meshtastic.core.resources.page_motion_scale
import org.meshtastic.core.resources.page_motion_style
import org.meshtastic.core.resources.photo_folder_title
import org.meshtastic.core.resources.planner_site_find
import org.meshtastic.core.resources.pop_motion_scale
import org.meshtastic.core.resources.pop_motion_style
import org.meshtastic.core.resources.presence_ask_now_favorites
import org.meshtastic.core.resources.presence_ask_title
import org.meshtastic.core.resources.presence_device_switch
import org.meshtastic.core.resources.presence_expiry_title
import org.meshtastic.core.resources.presence_icon_title
import org.meshtastic.core.resources.presence_more_title
import org.meshtastic.core.resources.presence_show
import org.meshtastic.core.resources.presence_title
import org.meshtastic.core.resources.press_spring
import org.meshtastic.core.resources.radio_alert
import org.meshtastic.core.resources.radio_alert_color
import org.meshtastic.core.resources.radio_alert_speed
import org.meshtastic.core.resources.radio_background
import org.meshtastic.core.resources.radio_bridge_block_admin
import org.meshtastic.core.resources.radio_bridge_block_messages
import org.meshtastic.core.resources.radio_bridge_bluetooth
import org.meshtastic.core.resources.radio_bridge_config_age
import org.meshtastic.core.resources.radio_bridge_enabled
import org.meshtastic.core.resources.radio_bridge_lan
import org.meshtastic.core.resources.radio_bridge_max_clients
import org.meshtastic.core.resources.radio_bridge_password
import org.meshtastic.core.resources.radio_bridge_port
import org.meshtastic.core.resources.radio_bridge_read_only
import org.meshtastic.core.resources.radio_bridge_refresh_now
import org.meshtastic.core.resources.radio_bridge_title
import org.meshtastic.core.resources.radio_chooser_settings
import org.meshtastic.core.resources.radio_count
import org.meshtastic.core.resources.remote_read_view_title
import org.meshtastic.core.resources.report_issues_title
import org.meshtastic.core.resources.restore_app_settings
import org.meshtastic.core.resources.restore_look
import org.meshtastic.core.resources.ring_style_thin
import org.meshtastic.core.resources.route_motion_scale
import org.meshtastic.core.resources.route_motion_style
import org.meshtastic.core.resources.scroll_motion_scale
import org.meshtastic.core.resources.single_instance_title
import org.meshtastic.core.resources.skip_bad_time_chart_points
import org.meshtastic.core.resources.smart_features_title
import org.meshtastic.core.resources.sos_acks_title
import org.meshtastic.core.resources.sos_notify_on_answer
import org.meshtastic.core.resources.sos_quiet_switch
import org.meshtastic.core.resources.sos_repeat_gate_switch
import org.meshtastic.core.resources.sos_section_bar
import org.meshtastic.core.resources.sos_section_history
import org.meshtastic.core.resources.sos_section_nodes
import org.meshtastic.core.resources.sos_section_receive
import org.meshtastic.core.resources.sos_section_widget
import org.meshtastic.core.resources.sos_stop_on_answer
import org.meshtastic.core.resources.sos_title
import org.meshtastic.core.resources.support_project_title
import org.meshtastic.core.resources.terrain_horizon_title
import org.meshtastic.core.resources.track_compare
import org.meshtastic.core.resources.track_export_kml
import org.meshtastic.core.resources.track_snr_colors
import org.meshtastic.core.resources.translator_title
import org.meshtastic.core.resources.trips_title
import org.meshtastic.core.resources.value_motion_scale
import org.meshtastic.core.resources.view_style
import org.meshtastic.core.resources.whats_new_title
import org.meshtastic.core.resources.widget_others_title
import org.meshtastic.core.resources.widget_stats_title
import org.meshtastic.core.resources.wifi_devices
import org.meshtastic.feature.settings.component.isSupportLinkAllowed
import org.meshtastic.feature.settings.navigation.ConfigRoute
import org.meshtastic.feature.settings.navigation.ModuleRoute
import org.meshtastic.feature.settings.settingsPlatform

/**
 * One thing the user can search for: a settings screen, or a single control on one.
 *
 * @param title the row's own name. For a proto-backed control this is the schema's label.
 * @param description the schema's one-sentence explanation, where it has one. Matched as well as shown.
 * @param route where tapping the result goes.
 * @param screenTitle the destination's name, shown beside the result so "Enabled" says which Enabled it is.
 * @param keywords the schema's `|`-separated extra search terms, where it has them. Matched, never shown.
 * @param fieldKey the schema string key of the control, which a config screen's list item can carry as its key. Null
 *   for a screen or an app-level setting, which has no single control to land on.
 */
data class SettingsSearchEntry(
    val title: StringResource,
    val description: StringResource?,
    val route: Route,
    val screenTitle: StringResource,
    val keywords: StringResource? = null,
    val fieldKey: String? = null,
    /** True for settings that belong to this phone rather than to a radio, which a remote session must not offer. */
    val isAppLocal: Boolean = false,
) {
    /** The title's resource name plus the destination. Unique across the catalog, which the results list keys on. */
    val id: String
        get() = "${title.key}@$route"
}

/**
 * The searchable surface of Settings.
 *
 * Proto-backed entries are not listed here. They are read at runtime out of the generated `schema_strings.xml`, keyed
 * by the prefix the schema path derives (`Config.LoRaConfig.hop_limit` is `schema_lora_hop_limit`), so a field the
 * schema gains becomes searchable with no edit here. What is declared is only the part the schema cannot know: which
 * settings destination owns a message. `SettingsSearchCatalogTest` fails when a prefix stops matching the registry, so
 * the mapping cannot drift silently.
 *
 * App-level settings have no schema behind them and are listed by hand.
 */
object SettingsSearchCatalog {

    /** Suffix the generator gives a field's explanation; the base key is its title. */
    private const val DESCRIPTION_SUFFIX = "_description"

    /** Suffix the generator gives a field's extra search terms. */
    private const val KEYWORDS_SUFFIX = "_keywords"

    private const val PREFIX = "schema_"

    /**
     * Schema message prefixes owned by each configuration destination.
     *
     * A screen may own more than one message: the MQTT screen edits `MQTTConfig` and the `MapReportSettings` nested in
     * it, and the TAK screen edits `TAKConfig` plus the two top-level enums its fields take.
     */
    private val schemaPrefixes: Map<Route, List<String>> =
        mapOf(
            ConfigRoute.DEVICE.route to listOf("device"),
            ConfigRoute.POSITION.route to listOf("position"),
            ConfigRoute.POWER.route to listOf("power"),
            ConfigRoute.NETWORK.route to listOf("network"),
            ConfigRoute.DISPLAY.route to listOf("display"),
            ConfigRoute.LORA.route to listOf("lora"),
            ConfigRoute.BLUETOOTH.route to listOf("bluetooth"),
            ConfigRoute.SECURITY.route to listOf("security"),
            ModuleRoute.MQTT.route to listOf("mqtt", "mapreportsettings"),
            ModuleRoute.SERIAL.route to listOf("serial"),
            ModuleRoute.EXT_NOTIFICATION.route to listOf("externalnotification"),
            ModuleRoute.STORE_FORWARD.route to listOf("storeforward"),
            ModuleRoute.RANGE_TEST.route to listOf("rangetest"),
            ModuleRoute.TELEMETRY.route to listOf("telemetry"),
            ModuleRoute.CANNED_MESSAGE.route to listOf("cannedmessage"),
            ModuleRoute.AUDIO.route to listOf("audio"),
            ModuleRoute.REMOTE_HARDWARE.route to listOf("remotehardware"),
            ModuleRoute.NEIGHBOR_INFO.route to listOf("neighborinfo"),
            ModuleRoute.AMBIENT_LIGHTING.route to listOf("ambientlighting"),
            ModuleRoute.DETECTION_SENSOR.route to listOf("detectionsensor"),
            ModuleRoute.PAXCOUNTER.route to listOf("paxcounter"),
            ModuleRoute.TAK.route to listOf("tak", "team", "memberrole"),
            ModuleRoute.MESH_BEACON.route to listOf("meshbeacon"),
        )

    /**
     * Message prefixes deliberately left out of the index, with the reason.
     *
     * `SettingsSearchCatalogTest` fails when a prefix in the generated file is neither claimed above nor excused here,
     * so a message the schema starts labelling cannot quietly go missing from search.
     */
    private val notSearchable: Map<String, String> =
        mapOf(
            "trafficmanagement" to "no settings screen offers these fields yet",
            "clientnotification" to "notification types the device raises, not settings",
        )

    /**
     * Keys that name an enum *value* rather than a field, so search does not offer "Long Fast" as though it were a
     * setting. Meshtastic-Apple's settings search excludes them the same way (spec 019, FR-004).
     *
     * Generated alongside the enum labels, because nothing in a key's spelling separates `schema_bluetooth_fixed_pin`
     * (a field) from `schema_bluetooth_pairingmode_fixed_pin` (a value of one). An enum the schema starts or stops
     * labelling moves this set on the next sync rather than leaving search filtering on a stale copy.
     */
    private val enumValuePrefixes: Set<String>
        get() = schemaEnumValuePrefixes

    /** The settings destinations themselves, so a query for a screen's own name finds it. */
    private fun screenEntries(): List<SettingsSearchEntry> = (
        ConfigRoute.entries.map {
            it.title to it.route
        } + ModuleRoute.entries.map { it.title to it.route }
        )
        .map { (title, route) ->
            SettingsSearchEntry(title = title, description = null, route = route, screenTitle = title)
        }

    /** App-level settings, which have no schema behind them and so are listed by hand. */
    private val appSettings: List<Pair<StringResource, Route>> =
        listOf(
            Res.string.mt_sw_features_title to SettingsRoute.MtSwFeatures,
            Res.string.radio_bridge_title to SettingsRoute.ConnectionCenter,
            Res.string.connection_center_title to SettingsRoute.ConnectionCenter,
            Res.string.connection_center_summary to SettingsRoute.ConnectionCenter,
            Res.string.device_compare_title to SettingsRoute.ConnectionCenter,
            Res.string.trips_title to SettingsRoute.MtSwFeatures,
            Res.string.network_report_setting to SettingsRoute.MtSwFeatures,
            Res.string.console_title to SettingsRoute.Console,
            Res.string.console_summary to SettingsRoute.Console,
            Res.string.radio_bridge_enabled to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_bluetooth to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_port to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_lan to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_max_clients to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_password to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_config_age to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_refresh_now to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_read_only to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_block_admin to SettingsRoute.ConnectionCenter,
            Res.string.radio_bridge_block_messages to SettingsRoute.ConnectionCenter,
            Res.string.firmware_esp_usb_title to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_standalone_title to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_usb_merged to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_usb_advanced to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_usb_compress to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_usb_fast to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_usb_wipe to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_tools_title to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_tools_auto_backup to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_tools_backup to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_esp_tools_monitor to FirmwareRoute.FirmwareUpdate,
            Res.string.device_backup_title to FirmwareRoute.FirmwareUpdate,
            Res.string.device_backup_auto to FirmwareRoute.FirmwareUpdate,
            Res.string.device_backup_restore_auto to FirmwareRoute.FirmwareUpdate,
            Res.string.device_backup_restore to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_maintenance_upgrade_bootloader_action to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_saved_bootloaders to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_saved_firmware to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_bootloader_manual to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_nrf_tools_bootloader to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_nrf_tools_erase to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_hardware_kind_title to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_title to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_attempts to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_receipt to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_retry_delay to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_scan_time to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_reboot_time to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_data_delay to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_adaptive to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_start_delay to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_wait to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_use_nordic to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_preset_long_range to FirmwareRoute.FirmwareUpdate,
            Res.string.firmware_dfu_small_packets to FirmwareRoute.FirmwareUpdate,
            Res.string.antenna_calc_title to SettingsRoute.AntennaCalculator,
            Res.string.kb_title to SettingsRoute.KnowledgeBase,
            Res.string.mt_sw_other_title to SettingsRoute.MtSwOtherFeatures,
            Res.string.node_silence_alert to SettingsRoute.MtSwOtherFeatures,
            Res.string.notification_test_title to SettingsRoute.DataAndLogs,
            Res.string.live_activity_switch to SettingsRoute.DataAndLogs,
            Res.string.whats_new_title to SettingsRoute.MtSwFeatures,
            Res.string.journal_title to SettingsRoute.ReceivedHistory,
            Res.string.nethistory_title to SettingsRoute.InternetHistory,
            Res.string.sos_title to SettingsRoute.Sos,
            Res.string.guard_title to SettingsRoute.ReturnGuard,
            Res.string.game_menu to SettingsRoute.Games,
            Res.string.game_catch to SettingsRoute.Games,
            Res.string.game_snake to SettingsRoute.Games,
            Res.string.game_link to SettingsRoute.Games,
            Res.string.sos_section_nodes to SettingsRoute.Sos,
            Res.string.sos_section_bar to SettingsRoute.Sos,
            Res.string.sos_section_widget to SettingsRoute.Sos,
            Res.string.sos_section_receive to SettingsRoute.Sos,
            Res.string.sos_section_history to SettingsRoute.Sos,
            Res.string.sos_quiet_switch to SettingsRoute.Sos,
            Res.string.sos_repeat_gate_switch to SettingsRoute.Sos,
            Res.string.sos_acks_title to SettingsRoute.Sos,
            Res.string.sos_stop_on_answer to SettingsRoute.Sos,
            Res.string.sos_notify_on_answer to SettingsRoute.Sos,
            Res.string.archive_title to SettingsRoute.MessageArchive,
            Res.string.availability_title to SettingsRoute.MtSwOtherFeatures,
            Res.string.coverage_title to SettingsRoute.MtSwOtherFeatures,
            Res.string.track_compare to SettingsRoute.MtSwOtherFeatures,
            Res.string.track_export_kml to SettingsRoute.MtSwOtherFeatures,
            Res.string.track_snr_colors to SettingsRoute.MtSwOtherFeatures,
            Res.string.auto_load_chat_images to SettingsRoute.MtSwFeatures,
            Res.string.skip_bad_time_chart_points to SettingsRoute.MtSwFeatures,
            Res.string.auto_retry_title to SettingsRoute.MtSwFeatures,
            Res.string.import_menu_in_top_bar to SettingsRoute.ElementLook,
            Res.string.floating_nav_bar to SettingsRoute.ElementLook,
            Res.string.element_look_title to SettingsRoute.ElementLook,
            Res.string.data_logs_title to SettingsRoute.DataAndLogs,
            Res.string.own_interval_save to SettingsRoute.DataAndLogs,
            Res.string.own_interval_chart to SettingsRoute.DataAndLogs,
            Res.string.element_group_navbar to SettingsRoute.ElementLook,
            Res.string.element_group_cards to SettingsRoute.ElementLook,
            Res.string.element_group_bubbles to SettingsRoute.ElementLook,
            Res.string.element_group_input to SettingsRoute.ElementLook,
            Res.string.element_group_search to SettingsRoute.ElementLook,
            Res.string.nav_bar_hide to SettingsRoute.ElementLook,
            Res.string.nav_bar_show to SettingsRoute.ElementLook,
            Res.string.nav_bar_new_icons to SettingsRoute.ElementLook,
            Res.string.nav_bar_haptics to SettingsRoute.ElementLook,
            Res.string.nav_bar_rim to SettingsRoute.ElementLook,
            Res.string.nav_bar_select to SettingsRoute.ElementLook,
            Res.string.input_hold_buzz to SettingsRoute.ElementLook,
            Res.string.icon_style to SettingsRoute.ElementLook,
            Res.string.ring_style_thin to SettingsRoute.ElementLook,
            Res.string.control_style_thin to SettingsRoute.ElementLook,
            Res.string.button_style to SettingsRoute.ElementLook,
            Res.string.brightness_general to SettingsRoute.ElementLook,
            Res.string.brightness_buttons to SettingsRoute.ElementLook,
            Res.string.button_glow to SettingsRoute.ElementLook,
            Res.string.button_outline to SettingsRoute.ElementLook,
            Res.string.buttons_left_hand to SettingsRoute.ElementLook,
            Res.string.device_pictures_boards to SettingsRoute.ElementLook,
            Res.string.radio_alert to SettingsRoute.ConnectionCenter,
            Res.string.radio_background to SettingsRoute.ConnectionCenter,
            Res.string.radio_alert_color to SettingsRoute.ConnectionCenter,
            Res.string.radio_alert_speed to SettingsRoute.ConnectionCenter,
            Res.string.radio_count to SettingsRoute.ConnectionCenter,
            Res.string.radio_chooser_settings to SettingsRoute.ConnectionCenter,
            Res.string.node_chip_style to SettingsRoute.ElementLook,
            Res.string.node_chip_blink to SettingsRoute.ElementLook,
            Res.string.view_style to SettingsRoute.ElementLook,
            Res.string.chart_style to SettingsRoute.ElementLook,
            Res.string.chart_style_health to SettingsRoute.ElementLook,
            Res.string.chart_style_node to SettingsRoute.ElementLook,
            Res.string.look_presets_title to SettingsRoute.ElementLook,
            Res.string.look_backup_title to SettingsRoute.ElementLook,
            Res.string.backup_look to SettingsRoute.ElementLook,
            Res.string.restore_look to SettingsRoute.ElementLook,
            Res.string.backup_app_settings to SettingsRoute.Settings(),
            Res.string.restore_app_settings to SettingsRoute.Settings(),
            Res.string.element_group_dialogs to SettingsRoute.ElementLook,
            Res.string.glass_tint to SettingsRoute.ElementLook,
            Res.string.glass_rim to SettingsRoute.ElementLook,
            Res.string.glass_shadow to SettingsRoute.ElementLook,
            Res.string.button_gradient to SettingsRoute.ElementLook,
            Res.string.press_spring to SettingsRoute.ElementLook,
            Res.string.page_motion_style to SettingsRoute.ElementLook,
            Res.string.page_motion_scale to SettingsRoute.ElementLook,
            Res.string.pop_motion_scale to SettingsRoute.ElementLook,
            Res.string.pop_motion_style to SettingsRoute.ElementLook,
            Res.string.list_motion_scale to SettingsRoute.ElementLook,
            Res.string.list_motion_style to SettingsRoute.ElementLook,
            Res.string.scroll_motion_scale to SettingsRoute.ElementLook,
            Res.string.list_reorder_delay to SettingsRoute.ElementLook,
            Res.string.message_motion_scale to SettingsRoute.ElementLook,
            Res.string.message_reveal to SettingsRoute.ElementLook,
            Res.string.message_motion_style to SettingsRoute.ElementLook,
            Res.string.route_motion_scale to SettingsRoute.ElementLook,
            Res.string.route_motion_style to SettingsRoute.ElementLook,
            Res.string.chart_motion_scale to SettingsRoute.ElementLook,
            Res.string.chart_motion_style to SettingsRoute.ElementLook,
            Res.string.value_motion_scale to SettingsRoute.ElementLook,
            Res.string.message_pulse_scale to SettingsRoute.ElementLook,
            Res.string.app_update_check_title to SettingsRoute.MtSwFeatures,
            Res.string.app_update_tests_title to SettingsRoute.MtSwFeatures,
            Res.string.node_layout_section_title to SettingsRoute.NodeList,
            Res.string.node_layout_neighbors to SettingsRoute.NodeList,
            Res.string.wifi_devices to WifiProvisionRoute.WifiProvision(),
            Res.string.filter_settings to SettingsRoute.FilterSettings,
            Res.string.debug_panel to SettingsRoute.DebugPanel,
            Res.string.log_retention_days to SettingsRoute.DataAndLogs,
            Res.string.background_keepalive_title to SettingsRoute.MtSwFeatures,
            Res.string.background_refresh_title to SettingsRoute.MtSwFeatures,
            Res.string.autostart_title to SettingsRoute.MtSwFeatures,
            Res.string.single_instance_title to SettingsRoute.MtSwFeatures,
            Res.string.mtsw_profile_title to SettingsRoute.MtSwFeatures,
            Res.string.app_icon_title to SettingsRoute.ElementLook,
            Res.string.widget_stats_title to SettingsRoute.MtSwFeatures,
            Res.string.widget_others_title to SettingsRoute.MtSwFeatures,
            Res.string.db_sync_title to SettingsRoute.MtSwFeatures,
            Res.string.db_sync_auto to SettingsRoute.MtSwFeatures,
            Res.string.font_family to SettingsRoute.ElementLook,
            Res.string.font_weight to SettingsRoute.ElementLook,
            Res.string.font_size to SettingsRoute.ElementLook,
            Res.string.app_log_level to SettingsRoute.DataAndLogs,
            Res.string.app_log_recent to SettingsRoute.DataAndLogs,
            Res.string.app_log_choose_folder to SettingsRoute.DataAndLogs,
            Res.string.log_folder_app_button to SettingsRoute.DataAndLogs,
            Res.string.report_issues_title to SettingsRoute.MtSwFeatures,
            Res.string.photo_folder_title to SettingsRoute.DataAndLogs,
            Res.string.intro_mtsw_planner_title to SettingsRoute.MtSwFeatures,
            Res.string.planner_site_find to SettingsRoute.MtSwFeatures,
            Res.string.terrain_horizon_title to SettingsRoute.MtSwFeatures,
            Res.string.node_color_title to SettingsRoute.Security,
            Res.string.dictation_enabled_title to SettingsRoute.SmartFeatures,
            Res.string.dictation_external_mic_title to SettingsRoute.SmartFeatures,
            Res.string.smart_features_title to SettingsRoute.MtSwFeatures,
            Res.string.ai_models_title to SettingsRoute.SmartFeatures,
            Res.string.ai_unload_title to SettingsRoute.SmartFeatures,
            Res.string.app_data_title to SettingsRoute.MtSwFeatures,
            Res.string.ai_assistant_title to SettingsRoute.SmartFeatures,
            Res.string.translator_title to SettingsRoute.SmartFeatures,
            Res.string.local_stats_title to SettingsRoute.Telemetry,
            Res.string.remote_read_view_title to SettingsRoute.MtSwFeatures,
            Res.string.presence_title to SettingsRoute.MtSwFeatures,
            Res.string.presence_more_title to SettingsRoute.MtSwFeatures,
            Res.string.presence_ask_title to SettingsRoute.MtSwFeatures,
            Res.string.presence_ask_now_favorites to SettingsRoute.MtSwFeatures,
            Res.string.node_active_alert to SettingsRoute.MtSwFeatures,
            Res.string.presence_show to SettingsRoute.MtSwFeatures,
            Res.string.presence_icon_title to SettingsRoute.MtSwFeatures,
            Res.string.presence_expiry_title to SettingsRoute.MtSwFeatures,
            Res.string.presence_device_switch to SettingsRoute.User,
            Res.string.about to SettingsRoute.About,
            Res.string.acknowledgements to SettingsRoute.Acknowledgements,
        ) +
            // The donation link is not offered in the App Store build of the iPhone/iPad app.
            if (isSupportLinkAllowed()) {
                listOf(Res.string.support_project_title to SettingsRoute.MtSwFeatures)
            } else {
                emptyList()
            }

    private fun appEntries(): List<SettingsSearchEntry> = appSettings.map { (title, route) ->
        SettingsSearchEntry(
            title = title,
            description = null,
            route = route,
            screenTitle = Res.string.app_settings,
            isAppLocal = true,
        )
    }

    /** Every proto-backed control the schema labels, attributed to the screen that owns its message. */
    private fun schemaEntries(): List<SettingsSearchEntry> {
        val all = Res.allStringResources
        val screenTitleByRoute =
            (
                ConfigRoute.entries.associate { it.route to it.title } +
                    ModuleRoute.entries.associate { it.route to it.title }
                )

        return schemaPrefixes.flatMap { (route, messages) ->
            val screenTitle = screenTitleByRoute[route] ?: return@flatMap emptyList()
            messages.flatMap { message ->
                val messagePrefix = PREFIX + message + "_"
                all.keys
                    .asSequence()
                    .filter { it.startsWith(messagePrefix) }
                    .filterNot { it.endsWith(DESCRIPTION_SUFFIX) || it.endsWith(KEYWORDS_SUFFIX) }
                    .filterNot { key -> enumValuePrefixes.any { key.startsWith(it) } }
                    .sorted()
                    .map { key ->
                        SettingsSearchEntry(
                            title = all.getValue(key),
                            description = all[key + DESCRIPTION_SUFFIX],
                            route = route,
                            screenTitle = screenTitle,
                            keywords = all[key + KEYWORDS_SUFFIX],
                            fieldKey = key,
                        )
                    }
                    .toList()
            }
        }
    }

    /** The schema keys of the controls [route] owns, which its list items carry so search can land on them. */
    fun fieldKeys(route: Route): Set<String> = fieldKeysByRoute[route].orEmpty()

    private val fieldKeysByRoute: Map<Route, Set<String>> by lazy {
        schemaEntries().groupBy({ it.route }, { it.fieldKey }).mapValues { (_, keys) -> keys.filterNotNull().toSet() }
    }

    /** Everything searchable on this platform, screens before the controls on them. */
    fun entries(): List<SettingsSearchEntry> =
        (screenEntries() + appEntries() + schemaEntries()).filter { settingsPlatform.supports(it.route) }

    /** Exposed for the test that pins the mapping against the generated file. */
    internal fun declaredMessagePrefixes(): Set<String> = schemaPrefixes.values.flatten().toSet()

    internal fun excusedMessagePrefixes(): Set<String> = notSearchable.keys

    internal fun declaredEnumValuePrefixes(): Set<String> = enumValuePrefixes
}
