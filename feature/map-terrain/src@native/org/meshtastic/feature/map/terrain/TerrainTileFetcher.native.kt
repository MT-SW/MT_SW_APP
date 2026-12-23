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
@file:Suppress("MagicNumber", "ReturnCount")

package org.meshtastic.feature.map.terrain

import kotlinx.cinterop.ByteVar
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.alloc
import kotlinx.cinterop.convert
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.readBytes
import kotlinx.cinterop.reinterpret
import kotlinx.cinterop.sizeOf
import kotlinx.cinterop.usePinned
import platform.Foundation.NSHTTPURLResponse
import platform.Foundation.NSLock
import platform.Foundation.NSMutableURLRequest
import platform.Foundation.NSURL
import platform.Foundation.NSURLSession
import platform.Foundation.dataTaskWithRequest
import platform.Foundation.setValue
import platform.darwin.DISPATCH_TIME_NOW
import platform.darwin.NSEC_PER_SEC
import platform.darwin.dispatch_semaphore_create
import platform.darwin.dispatch_semaphore_signal
import platform.darwin.dispatch_semaphore_wait
import platform.darwin.dispatch_time
import platform.posix.memset
import platform.zlib.ZLIB_VERSION
import platform.zlib.Z_NO_FLUSH
import platform.zlib.Z_OK
import platform.zlib.Z_STREAM_END
import platform.zlib.inflate
import platform.zlib.inflateEnd
import platform.zlib.inflateInit2_
import platform.zlib.z_stream

actual fun openTerrainTileFetcher(pmtilesUrl: String): TerrainTileFetcher? = IosPmtilesTerrainTileFetcher(pmtilesUrl)

/**
 * iPhone/iPad: a small PMTiles v3 reader over HTTP range requests (NSURLSession), so only the bytes of the requested
 * tile are downloaded — the same behaviour as the Android/desktop reader.
 */
@OptIn(ExperimentalForeignApi::class)
private class IosPmtilesTerrainTileFetcher(private val url: String) : TerrainTileFetcher {

    /** The archive version is not tracked on iPhone/iPad (the server tag is not read), so it is always unknown. */
    override val version: String? = null

    private val lock = NSLock()
    private var header: PmtilesHeader? = null
    private val directories = HashMap<Long, List<PmtilesEntry>>()

    override suspend fun fetchTile(zoom: Int, x: Int, y: Int): ByteArray? {
        val id = pmtilesTileId(zoom, x, y)
        val h = loadHeader()
        var dirOffset = h.rootOffset
        var dirLength = h.rootLength
        repeat(PMTILES_MAX_DEPTH) {
            val entries = loadDirectory(h, dirOffset, dirLength)
            val entry = findPmtilesEntry(entries, id) ?: return null
            if (entry.runLength > 0) {
                val raw = readRange(h.tileDataOffset + entry.offset, entry.length) ?: return null
                return if (h.tileGzip) gunzip(raw) else raw
            }
            dirOffset = h.leafOffset + entry.offset
            dirLength = entry.length
        }
        return null
    }

    override fun close() = Unit

    private fun loadHeader(): PmtilesHeader {
        lock.lock()
        try {
            header?.let {
                return it
            }
            val b = readRange(0, PMTILES_HEADER_BYTES) ?: error("PMTiles: no header")
            val parsed = parsePmtilesHeader(b)
            header = parsed
            return parsed
        } finally {
            lock.unlock()
        }
    }

    private fun loadDirectory(h: PmtilesHeader, offset: Long, length: Long): List<PmtilesEntry> {
        lock.lock()
        try {
            directories[offset]?.let {
                return it
            }
        } finally {
            lock.unlock()
        }
        val raw = readRange(offset, length) ?: error("PMTiles: directory unavailable")
        val parsed = parsePmtilesDirectory(if (h.internalGzip) gunzip(raw) else raw)
        lock.lock()
        try {
            directories[offset] = parsed
        } finally {
            lock.unlock()
        }
        return parsed
    }

    private fun readRange(offset: Long, length: Long): ByteArray? {
        if (length <= 0) return ByteArray(0)
        val nsUrl = NSURL.URLWithString(url) ?: return null
        val request = NSMutableURLRequest.requestWithURL(nsUrl)
        request.setValue("bytes=$offset-${offset + length - 1}", forHTTPHeaderField = "Range")
        request.setTimeoutInterval(REQUEST_TIMEOUT_SECONDS)
        val done = dispatch_semaphore_create(0)
        var result: ByteArray? = null
        val task =
            NSURLSession.sharedSession.dataTaskWithRequest(request) { data, response, _ ->
                val status = (response as? NSHTTPURLResponse)?.statusCode ?: 0L
                // Only 206 is a real range answer; a 200 would be the whole archive.
                if (status == HTTP_PARTIAL && data != null && data.length > 0uL) {
                    result = data.bytes?.reinterpret<ByteVar>()?.readBytes(data.length.toInt())
                }
                dispatch_semaphore_signal(done)
            }
        task.resume()
        val deadline = dispatch_time(DISPATCH_TIME_NOW, (REQUEST_TIMEOUT_SECONDS.toLong() + 5) * NSEC_PER_SEC.toLong())
        if (dispatch_semaphore_wait(done, deadline) != 0L) {
            task.cancel()
            return null
        }
        return result
    }

    private fun gunzip(input: ByteArray): ByteArray = memScoped {
        val stream = alloc<z_stream>()
        memset(stream.ptr, 0, sizeOf<z_stream>().convert())
        // 15 + 16: a gzip wrapper.
        check(inflateInit2_(stream.ptr, GZIP_WINDOW_BITS, ZLIB_VERSION, sizeOf<z_stream>().toInt()) == Z_OK) {
            "zlib init failed"
        }
        val out = ChunkList()
        val chunk = ByteArray(CHUNK_BYTES)
        try {
            input.usePinned { pinnedIn ->
                stream.next_in = pinnedIn.addressOf(0).reinterpret()
                stream.avail_in = input.size.convert()
                while (true) {
                    var status = 0
                    var produced = 0
                    chunk.usePinned { pinnedOut ->
                        stream.next_out = pinnedOut.addressOf(0).reinterpret()
                        stream.avail_out = CHUNK_BYTES.convert()
                        status = inflate(stream.ptr, Z_NO_FLUSH)
                        produced = CHUNK_BYTES - stream.avail_out.toInt()
                    }
                    check(status == Z_OK || status == Z_STREAM_END) { "zlib error $status" }
                    out.add(chunk.copyOf(produced))
                    check(out.total <= MAX_DECOMPRESSED_BYTES) { "Decompressed terrain data too large" }
                    if (status == Z_STREAM_END) break
                    check(produced > 0 || stream.avail_in > 0u) { "Truncated gzip data" }
                }
            }
        } finally {
            inflateEnd(stream.ptr)
        }
        out.toByteArray()
    }

    private class ChunkList {
        private val parts = ArrayList<ByteArray>()
        var total = 0
            private set

        fun add(part: ByteArray) {
            parts.add(part)
            total += part.size
        }

        fun toByteArray(): ByteArray {
            val all = ByteArray(total)
            var at = 0
            for (p in parts) {
                p.copyInto(all, at)
                at += p.size
            }
            return all
        }
    }

    private companion object {
        const val HTTP_PARTIAL = 206L
        const val REQUEST_TIMEOUT_SECONDS = 30.0
        const val GZIP_WINDOW_BITS = 31
        const val CHUNK_BYTES = 64 * 1024
        const val MAX_DECOMPRESSED_BYTES = 8 * 1024 * 1024
    }
}
