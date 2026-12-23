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
@file:Suppress(
    "MagicNumber",
    "ReturnCount",
    // Every js("...") snippet references its Kotlin parameter inside the JS source, which detekt cannot see.
    "UnusedParameter",
)

package org.meshtastic.feature.map.terrain

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.statement.bodyAsBytes
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import org.khronos.webgl.Int8Array
import org.khronos.webgl.toByteArray
import org.khronos.webgl.toInt8Array
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.network.webRelayUrl
import kotlin.js.Promise
import kotlin.time.Duration.Companion.seconds

actual fun openTerrainTileFetcher(pmtilesUrl: String): TerrainTileFetcher? = WebPmtilesTerrainTileFetcher(pmtilesUrl)

/** A PMTiles v3 reader over HTTP range requests, so only the bytes of the requested tile are downloaded. */
private class WebPmtilesTerrainTileFetcher(private val url: String) : TerrainTileFetcher {

    private val client = HttpClient()
    private var header: PmtilesHeader? = null
    private val directories = HashMap<Long, List<PmtilesEntry>>()

    /** The server of this page first: the terrain server refuses the browser's permission question about ranges. */
    private val addresses = listOfNotNull(webRelayUrl(url), url)
    private var address = 0

    override val version: String? = null

    override suspend fun fetchTile(zoom: Int, x: Int, y: Int): ByteArray? {
        val id = pmtilesTileId(zoom, x, y)
        val h = header ?: parsePmtilesHeader(readRange(0, PMTILES_HEADER_BYTES)).also { header = it }
        var dirOffset = h.rootOffset
        var dirLength = h.rootLength
        repeat(PMTILES_MAX_DEPTH) {
            val entries = directories[dirOffset] ?: loadDirectory(h, dirOffset, dirLength)
            val entry = findPmtilesEntry(entries, id) ?: return null
            if (entry.runLength > 0) {
                val raw = readRange(h.tileDataOffset + entry.offset, entry.length)
                return if (h.tileGzip) gunzip(raw) else raw
            }
            dirOffset = h.leafOffset + entry.offset
            dirLength = entry.length
        }
        return null
    }

    override fun close() = client.close()

    private suspend fun loadDirectory(h: PmtilesHeader, offset: Long, length: Long): List<PmtilesEntry> {
        val raw = readRange(offset, length)
        return parsePmtilesDirectory(if (h.internalGzip) gunzip(raw) else raw).also { directories[offset] = it }
    }

    /** The bytes of one range; tries the next address when one does not answer with just that range. */
    private suspend fun readRange(offset: Long, length: Long): ByteArray {
        if (length <= 0) return ByteArray(0)
        var failure: Throwable? = null
        repeat(addresses.size) {
            try {
                return withTimeout(REQUEST_TIMEOUT) {
                    val response =
                        client.get(addresses[address]) {
                            header(HttpHeaders.Range, "bytes=$offset-${offset + length - 1}")
                        }
                    // Only 206 is a real range answer; a 200 would be the whole archive.
                    check(response.status == HttpStatusCode.PartialContent) { "HTTP ${response.status.value}" }
                    response.bodyAsBytes()
                }
            } catch (@Suppress("TooGenericExceptionCaught") e: Throwable) {
                // A failed browser fetch is a kotlin.Error and a timeout a CancellationException.
                if (e is CancellationException && e !is TimeoutCancellationException) throw e
                failure = e
                address = (address + 1) % addresses.size
            }
        }
        throw IllegalStateException("Terrain data unavailable", failure)
    }

    private companion object {
        val REQUEST_TIMEOUT = 30.seconds
    }
}

private fun gzipStream(bytes: Int8Array): Promise<JsAny> =
    js("new Response(new Blob([bytes]).stream().pipeThrough(new DecompressionStream('gzip'))).arrayBuffer()")

private fun int8View(buffer: JsAny): Int8Array = js("new Int8Array(buffer)")

private suspend fun gunzip(input: ByteArray): ByteArray =
    int8View(gzipStream(input.toInt8Array()).awaitOrThrowException()).toByteArray()
