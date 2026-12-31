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
package org.meshtastic.core.network

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.TransitionHandler
import kotlinx.datetime.toInstant
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.common.util.safeCatching
import org.meshtastic.core.repository.HistoryMessage
import org.meshtastic.core.repository.HistorySource
import org.meshtastic.core.repository.HistorySourceType
import org.meshtastic.core.repository.InternetHistory
import org.meshtastic.core.repository.MqttHistoryStore
import kotlin.time.Instant

private const val BROADCAST = 0xFFFFFFFFL
private const val REUSE_MS = 60_000L
private const val MICROS = 1000L
private const val SECOND_MS = 1000L
private const val HEX = 16
private const val PACKET_DIGITS = 8

@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class InternetHistoryImpl(private val client: HttpClient, private val mqtt: MqttHistoryStore) : InternetHistory {
    // The same answer is used again for a minute, so repeated clicks do not load somebody's page.
    private val recent = mutableMapOf<String, Pair<Long, String>>()

    override suspend fun fetch(source: HistorySource, since: Long, channel: String?): List<HistoryMessage> =
        safeCatching {
            if (source.type == HistorySourceType.MQTT) return@safeCatching buffered(source, since, channel)
            val body = read(url(source, since, channel)) ?: return@safeCatching emptyList()
            parse(source, Json.parseToJsonElement(body)).filter {
                it.time >= since && it.text.isNotBlank() && (channel == null || it.channel == channel)
            }
        }
            // The address of the page only; never what was in it.
            .onFailure { Logger.w { "Internet history ${source.type}: not read (${it::class.simpleName})" } }
            .getOrDefault(emptyList())

    override suspend fun heardBy(source: HistorySource, packetId: Int): List<Int> = safeCatching {
        if (source.type == HistorySourceType.MQTT) {
            return@safeCatching mqtt.messages.value.firstOrNull { it.packetId == packetId }?.gateways.orEmpty()
        }
        val id = packetId.toUInt()
        val url =
            when (source.type) {
                HistorySourceType.MESHVIEW -> "${base(source)}/api/packets_seen/$id"

                HistorySourceType.LORASTATS ->
                    "https://lorastats.pl/API/${source.address}/PacketReports/JSON" +
                        "?packet=${id.toString(HEX).padStart(PACKET_DIGITS, '0')}"

                else -> return@safeCatching emptyList()
            }
        val body = read(url) ?: return@safeCatching emptyList()
        val root = Json.parseToJsonElement(body)
        val meshView = source.type == HistorySourceType.MESHVIEW
        val rows = (if (meshView) (root as? JsonObject)?.get("seen") else root) as? JsonArray
        rows
            .orEmpty()
            .mapNotNull { row ->
                val field = (row as? JsonObject)?.get(if (meshView) "node_id" else "Gateway") as? JsonPrimitive
                val value = field?.content
                (if (meshView) value?.toLongOrNull() else value?.toLongOrNull(HEX))?.toInt()
            }
            .distinct()
    }
        .onFailure { Logger.w { "Internet history ${source.type}: gateways not read (${it::class.simpleName})" } }
        .getOrDefault(emptyList())

    private fun buffered(source: HistorySource, since: Long, channel: String?): List<HistoryMessage> =
        mqtt.messages.value
            .filter { it.time >= since && (channel == null || it.channel == channel) }
            .map { HistoryMessage(it.packetId, it.from, it.time, it.channel, it.text, source) }

    private fun base(source: HistorySource): String =
        source.address.trim().trimEnd('/').let { if ("://" in it) it else "https://$it" }

    private fun url(source: HistorySource, since: Long, channel: String?): String {
        val base = base(source)
        return when (source.type) {
            HistorySourceType.MESHVIEW -> "$base/api/packets?portnum=1&limit=1000&since=${since * MICROS}"

            HistorySourceType.LORASTATS -> "https://lorastats.pl/API/${source.address}/PacketsParsed/JSON"

            HistorySourceType.MESHMAP -> {
                val only = channel?.let { "&channel_id=${it.replace(" ", "%20")}" }.orEmpty()
                "$base/api/v1/text-messages?order=desc&count=2000&to=$BROADCAST$only"
            }

            HistorySourceType.POTATOMESH -> "$base/api/messages?limit=1000&since=${since / SECOND_MS}"

            HistorySourceType.MQTT -> error("MQTT is read from the buffer")
        }
    }

    @Suppress("ReturnCount")
    private suspend fun read(url: String): String? {
        recent[url]?.let { (at, body) -> if (nowMillis - at < REUSE_MS) return body }
        // In a browser the pages refuse other origins, so our server passes the request on.
        val response =
            client.get(webRelayUrl(url) ?: url) {
                if (webRelayUrl(url) == null) header(HttpHeaders.UserAgent, "MT_SW_APP (+https://www.mt-sw.pl)")
            }
        if (!response.status.isSuccess()) {
            Logger.w { "Internet history: the page answered ${response.status.value}" }
            return null
        }
        return response.bodyAsText().also { recent[url] = nowMillis to it }
    }

    private fun parse(source: HistorySource, root: JsonElement): List<HistoryMessage> {
        val key =
            when (source.type) {
                HistorySourceType.MESHVIEW -> "packets"
                HistorySourceType.MESHMAP -> "text_messages"
                else -> null
            }
        val list = (if (key != null) (root as? JsonObject)?.get(key) else root) as? JsonArray ?: return emptyList()
        return list.mapNotNull { (it as? JsonObject)?.let { o -> safeCatching { message(source, o) }.getOrNull() } }
    }

    @Suppress("ReturnCount")
    private fun message(source: HistorySource, o: JsonObject): HistoryMessage? {
        fun text(name: String): String? = (o[name] as? JsonPrimitive)?.takeUnless { it is JsonNull }?.content
        fun number(name: String): Long? = text(name)?.toLongOrNull()
        fun nodeId(name: String): Long? = text(name)?.removePrefix("!")?.toLongOrNull(HEX)
        return when (source.type) {
            HistorySourceType.MQTT -> null

            HistorySourceType.MESHVIEW -> {
                if (number("to_node_id") != BROADCAST) return null
                HistoryMessage(
                    packetId = (number("packet_id") ?: number("id"))?.toInt() ?: return null,
                    from = number("from_node_id")?.toInt() ?: return null,
                    time = (number("import_time_us") ?: return null) / MICROS,
                    channel = text("channel").orEmpty(),
                    text = text("payload").orEmpty(),
                    source = source,
                )
            }

            HistorySourceType.LORASTATS -> {
                // Text messages to everybody only; direct ones are never taken.
                if (number("PortNum") != 1L || text("ToNode") != null) return null
                HistoryMessage(
                    packetId = nodeId("PacketId")?.toInt() ?: return null,
                    from = nodeId("FromNode")?.toInt() ?: return null,
                    time = time(text("Time") ?: return null),
                    channel = text("Channel").orEmpty(),
                    text = text("Payload").orEmpty(),
                    source = source,
                )
            }

            HistorySourceType.MESHMAP -> {
                if (number("to") != BROADCAST) return null
                HistoryMessage(
                    packetId = number("packet_id")?.toInt() ?: return null,
                    from = number("from")?.toInt() ?: return null,
                    time = time(text("created_at") ?: return null),
                    channel = text("channel_id").orEmpty(),
                    text = text("text").orEmpty(),
                    source = source,
                )
            }

            HistorySourceType.POTATOMESH -> {
                // The same page also records another kind of mesh; only ours is taken.
                if (text("protocol") != "meshtastic" || text("to_id") != "^all") return null
                HistoryMessage(
                    packetId = number("id")?.toInt() ?: return null,
                    from = nodeId("from_id")?.toInt() ?: return null,
                    time = (number("rx_time") ?: return null) * SECOND_MS,
                    channel = text("channel_name").orEmpty(),
                    text = text("text").orEmpty(),
                    source = source,
                )
            }
        }
    }

    /** ISO time; lorastats.pl leaves the zone out for some rows, and those are its local (Polish) time. */
    private fun time(value: String): Long = safeCatching {
        Instant.parse(value).toEpochMilliseconds()
    }
        .getOrElse {
            LocalDateTime.parse(value)
                .toInstant(TimeZoneContext.System.currentTimeZone(), TransitionHandler.USE_OFFSET_BEFORE)
                .toEpochMilliseconds()
        }
}
