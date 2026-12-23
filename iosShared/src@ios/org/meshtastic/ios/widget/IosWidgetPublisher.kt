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
package org.meshtastic.ios.widget

import co.touchlab.kermit.Logger
import kotlin.time.Clock
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch
import org.meshtastic.core.repository.SosPrefs
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.getStringSuspend
import org.meshtastic.core.resources.widget_updated
import org.meshtastic.core.service.stats.ExtraWidgetsData
import org.meshtastic.core.service.stats.ExtraWidgetsFeed
import org.meshtastic.core.service.stats.MeshStatsFeed
import org.meshtastic.core.service.stats.MeshStatsNodeCard
import org.meshtastic.core.service.stats.MeshStatsSnapshot
import org.meshtastic.core.service.stats.WidgetHop
import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSFileManager
import platform.Foundation.NSNotificationCenter
import platform.Foundation.NSString
import platform.Foundation.NSURL
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.NSUserDefaults
import platform.Foundation.create
import platform.Foundation.writeToURL

/** The shared folder of the app and its widget (App Group). */
internal const val WIDGET_APP_GROUP = "group.pl.sw.mt"

/** The file in that folder the widget reads. */
private const val WIDGET_FILE = "widget-stats.json"

/** Name of the in-process notification the Swift side listens to, to reload the widget. */
private const val WIDGET_REFRESH = "MTSWWidgetRefresh"

/** Read by MeshActivity.swift. */
private const val LIVE_ACTIVITY_OFF = "MTSWLiveActivityOff"

private val MIN_PUBLISH_INTERVAL = 30.seconds

/** The widget is asked to reload at most this often: iOS limits the reloads and ignores them once they run out. */
private val MIN_RELOAD_INTERVAL = 5.minutes

/** Everything one written file depends on; a change of any part writes a new file. */
private data class WidgetInputs(
    val snapshot: MeshStatsSnapshot,
    val small: Int,
    val second: Int,
    val sosTaps: Int,
    val extra: ExtraWidgetsData,
)

/**
 * Publishes the statistics for the widget of iPhone/iPad: the same lines as the permanent notification on Android (the
 * shared [MeshStatsFeed]). Without the App Group (for example a build signed without it) nothing is written and the
 * widget shows a hint to open the app.
 */
class IosWidgetPublisher(
    private val feed: MeshStatsFeed,
    private val uiPrefs: UiPrefs,
    private val sosPrefs: SosPrefs,
    private val classic: IosClassicWidgetData,
    private val extraFeed: ExtraWidgetsFeed,
) {
    private var lastReload = Clock.System.now() - MIN_RELOAD_INTERVAL
    private var folderMissingLogged = false

    /** Runs for as long as the caller lives: writes a new file whenever the statistics change (at most every 30 s). */
    suspend fun run(): Unit = coroutineScope {
        launch { followLiveActivitySwitch() }
        // What the widget shows in its sizes is chosen in the app settings and travels with the statistics.
        combine(
            feed.snapshots(withNodes = true),
            uiPrefs.androidWidgetSmall,
            uiPrefs.androidWidgetSecond,
            sosPrefs.widgetTaps,
            extraFeed.data(),
        ) { snapshot, small, second, sosTaps, extra ->
            WidgetInputs(snapshot, small, second, sosTaps, extra)
        }
            .conflate()
            .collect { inputs ->
                runCatching {
                    // The words on the widget follow the language of the app, not of the phone: the app writes them.
                    val updated = getStringSuspend(Res.string.widget_updated) + " " + clockTime()
                    val body = json(inputs.snapshot, updated, inputs.small, inputs.second, inputs.sosTaps)
                    // The classic widgets (local stats, node tracker, telemetry) read their own part of the same file.
                    write(
                        body.dropLast(1) +
                            ",\"classic\":" +
                            classic.json() +
                            ",\"extra\":" +
                            extraJson(inputs.extra) +
                            "}",
                    )
                }
                    .onFailure { Logger.w(it) { "Could not publish the widget statistics" } }
                delay(MIN_PUBLISH_INTERVAL)
            }
    }

    /** The Swift side reads the switch from the user defaults and acts at once, without waiting for new statistics. */
    private suspend fun followLiveActivitySwitch() {
        uiPrefs.liveActivity.filterNotNull().collect { enabled ->
            NSUserDefaults.standardUserDefaults.setBool(!enabled, forKey = LIVE_ACTIVITY_OFF)
            Logger.i { "Karta na ekranie blokady: ${if (enabled) "włączona" else "wyłączona"}" }
            NSNotificationCenter.defaultCenter.postNotificationName(WIDGET_REFRESH, null)
        }
    }

    private fun clockTime(): String = NSDateFormatter().apply { dateFormat = "HH:mm" }.stringFromDate(NSDate())

    private fun json(snapshot: MeshStatsSnapshot, updatedText: String, small: Int, second: Int, sosTaps: Int): String =
        "{\"title\":${quote(snapshot.title)},\"chip\":${quote(snapshot.chip)}," +
            "${chipJson(snapshot.shortName, snapshot.color, snapshot.textColor)}," +
            "\"connected\":${snapshot.connected}," +
            "\"updated\":${Clock.System.now().epochSeconds},\"updatedText\":${quote(updatedText)}," +
            "\"groups\":[${snapshot.groups.joinToString(",") { group ->
                "{\"title\":${quote(group.title)},\"column\":${group.column},\"lines\":${lines(group.lines)}}"
            }}]," +
            "\"small\":$small,\"second\":$second,\"sosTaps\":$sosTaps,\"favorites\":${cards(
                snapshot.favorites,
            )},\"others\":${cards(snapshot.others)},\"network\":${cards(snapshot.network)}}"

    /** The short name and the colours of a node's chip, as JSON members (colours as unsigned ARGB). */
    private fun chipJson(short: String, color: Int, textColor: Int): String =
        "\"short\":${quote(short)},\"color\":${color.toUInt()},\"textColor\":${textColor.toUInt()}"

    private fun lines(lines: List<String>): String = "[${lines.joinToString(",") { quote(it) }}]"

    private fun cards(cards: List<MeshStatsNodeCard>): String = "[${cards.joinToString(",") { card ->
        "{\"title\":${quote(card.title)},${chipJson(card.shortName, card.color, card.textColor)}," +
            "\"lines\":${lines(card.lines)}}"
    }}]"

    private fun quote(text: String): String = jsonQuote(text)

    @OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
    private fun write(json: String) {
        val folder = NSFileManager.defaultManager.containerURLForSecurityApplicationGroupIdentifier(WIDGET_APP_GROUP)
        if (folder == null) {
            // Logged once: the folder does not appear while the app runs, so every 30 s would only fill the log.
            if (!folderMissingLogged) {
                folderMissingLogged = true
                Logger.w { "The widget folder (App Group) is not available (logged once)" }
            }
            return
        }
        val url: NSURL = folder.URLByAppendingPathComponent(WIDGET_FILE) ?: return
        NSString.create(string = json).writeToURL(url, atomically = true, encoding = NSUTF8StringEncoding, error = null)
        val now = Clock.System.now()
        if (now - lastReload >= MIN_RELOAD_INTERVAL) {
            lastReload = now
            Logger.i { "Widżet: zapisano statystyki i poproszono system o odświeżenie" }
            NSNotificationCenter.defaultCenter.postNotificationName(WIDGET_REFRESH, null)
        }
    }
}

private fun extraJson(data: ExtraWidgetsData): String {
    val messages =
        data.messages.joinToString(",") {
            "{\"title\":${jsonQuote(it.title)},\"text\":${jsonQuote(it.text)}," +
                "\"time\":${it.timeMillis / MILLIS_PER_SECOND},\"unread\":${it.unread}}"
        }
    fun hops(hops: List<WidgetHop>) = hops.joinToString(",") {
        "{\"name\":${jsonQuote(it.name)},\"color\":${it.color.toUInt()},\"textColor\":${it.textColor.toUInt()}" +
            (it.snr?.let { snr -> ",\"snr\":$snr" } ?: "") +
            "}"
    }
    val nodes =
        data.nodes.joinToString(",") {
            "{\"name\":${jsonQuote(it.name)},\"color\":${it.color.toUInt()}," +
                "\"e\":${it.eastMeters.toInt()},\"n\":${it.northMeters.toInt()}}"
        }
    return "{\"messages\":[$messages]," +
        "\"towards\":[${hops(data.route?.towards.orEmpty())}]," +
        "\"back\":[${hops(data.route?.back.orEmpty())}]," +
        "\"our\":${jsonQuote(data.ourName)},\"nodes\":[$nodes]}"
}

private const val MILLIS_PER_SECOND = 1000

/** [text] as a JSON string. */
internal fun jsonQuote(text: String): String = buildString {
    append('"')
    for (c in text) {
        when {
            c == '"' -> append("\\\"")
            c == '\\' -> append("\\\\")
            c == '\n' -> append("\\n")
            c.code < FIRST_PRINTABLE -> append(' ')
            else -> append(c)
        }
    }
    append('"')
}

private const val FIRST_PRINTABLE = 0x20
