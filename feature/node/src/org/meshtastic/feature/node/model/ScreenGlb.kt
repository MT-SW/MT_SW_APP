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
package org.meshtastic.feature.node.model

import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject

/**
 * The live screen's glass as a model of its own, for the renderers that only show what a GLB holds: one unlit quad just
 * proud of the display, facing +Z like the flasher's models, whose texture the renderer replaces with each frame. Until
 * then its texture is one clear pixel that the alpha mask drops, so nothing shows. Android draws the same quad with its
 * own image node.
 */
object ScreenGlb {
    /** The quad's material, by which a renderer finds the texture to replace. */
    const val MATERIAL = "mtsw-screen"

    /** How far in front of the glass the quad stands, so the two do not fight over the same depth. */
    const val LIFT_METERS = 0.0001f

    private const val FLOAT = 5126
    private const val UNSIGNED_SHORT = 5123
    private const val LINEAR = 9729
    private const val CLAMP_TO_EDGE = 33071
    private const val FLOAT_BYTES = 4
    private const val SHORT_BYTES = 2
    private const val BYTE_BITS = 8
    private const val VERTICES = 4

    /** [screen]'s quad alone, in the device model's coordinates. */
    @Suppress("LongMethod", "MagicNumber") // One glTF document, written out in order, with its indices.
    fun quad(screen: GlbBounds): ByteArray {
        val (left, bottom) = screen.min
        val (right, top) = screen.max
        val z = screen.max[2] + LIFT_METERS
        // Top left, bottom left, bottom right, top right: counter-clockwise from the front, the image's top row on top.
        val positions = floatArrayOf(left, top, z, left, bottom, z, right, bottom, z, right, top, z)
        val uvs = floatArrayOf(0f, 0f, 0f, 1f, 1f, 1f, 1f, 0f)
        val indices = intArrayOf(0, 1, 2, 0, 2, 3)

        val positionBytes = positions.size * FLOAT_BYTES
        val uvBytes = uvs.size * FLOAT_BYTES
        val indexBytes = indices.size * SHORT_BYTES
        val bin = ByteArray(positionBytes + uvBytes + indexBytes + CLEAR_PIXEL.size)
        var at = 0
        fun little(value: Int, bytes: Int) {
            for (i in 0 until bytes) bin[at++] = (value ushr (BYTE_BITS * i)).toByte()
        }
        positions.forEach { little(it.toRawBits(), FLOAT_BYTES) }
        uvs.forEach { little(it.toRawBits(), FLOAT_BYTES) }
        indices.forEach { little(it, SHORT_BYTES) }
        CLEAR_PIXEL.copyInto(bin, at)

        val json = buildJsonObject {
            putJsonObject("asset") { put("version", "2.0") }
            put("scene", 0)
            putJsonArray("scenes") {
                addJsonObject { putJsonArray("nodes") { add(JsonPrimitive(0)) } }
            }
            putJsonArray("nodes") { addJsonObject { put("mesh", 0) } }
            putJsonArray("meshes") {
                addJsonObject {
                    putJsonArray("primitives") {
                        addJsonObject {
                            putJsonObject("attributes") {
                                put("POSITION", 0)
                                put("TEXCOORD_0", 1)
                            }
                            put("indices", 2)
                            put("material", 0)
                        }
                    }
                }
            }
            putJsonArray("materials") {
                addJsonObject {
                    put("name", MATERIAL)
                    put("alphaMode", "MASK")
                    putJsonObject("pbrMetallicRoughness") { putJsonObject("baseColorTexture") { put("index", 0) } }
                    putJsonObject("extensions") { putJsonObject(GlbMerge.UNLIT) {} }
                }
            }
            putJsonArray("extensionsUsed") { add(JsonPrimitive(GlbMerge.UNLIT)) }
            putJsonArray("textures") {
                addJsonObject {
                    put("source", 0)
                    put("sampler", 0)
                }
            }
            putJsonArray("samplers") {
                addJsonObject {
                    put("magFilter", LINEAR)
                    put("minFilter", LINEAR)
                    put("wrapS", CLAMP_TO_EDGE)
                    put("wrapT", CLAMP_TO_EDGE)
                }
            }
            putJsonArray("images") {
                addJsonObject {
                    put("mimeType", "image/png")
                    put("bufferView", 3)
                }
            }
            putJsonArray("accessors") {
                addJsonObject {
                    put("bufferView", 0)
                    put("componentType", FLOAT)
                    put("count", VERTICES)
                    put("type", "VEC3")
                    putJsonArray("min") {
                        listOf(left, bottom, z).forEach { add(JsonPrimitive(it)) }
                    }
                    putJsonArray("max") {
                        listOf(right, top, z).forEach { add(JsonPrimitive(it)) }
                    }
                }
                addJsonObject {
                    put("bufferView", 1)
                    put("componentType", FLOAT)
                    put("count", VERTICES)
                    put("type", "VEC2")
                }
                addJsonObject {
                    put("bufferView", 2)
                    put("componentType", UNSIGNED_SHORT)
                    put("count", indices.size)
                    put("type", "SCALAR")
                }
            }
            putJsonArray("bufferViews") {
                var offset = 0
                for (length in intArrayOf(positionBytes, uvBytes, indexBytes, CLEAR_PIXEL.size)) {
                    addJsonObject {
                        put("buffer", 0)
                        put("byteOffset", offset)
                        put("byteLength", length)
                    }
                    offset += length
                }
            }
            putJsonArray("buffers") { addJsonObject { put("byteLength", bin.size) } }
        }
        return GlbFile(json, bin).write()
    }

    /** [glb] with [screen]'s quad in it, its notice and coordinates unchanged; null when the two cannot be merged. */
    fun onModel(glb: ByteArray, screen: GlbBounds): ByteArray? =
        GlbMerge.append(glb, quad(screen), floatArrayOf(0f, 0f, 0f), copyright = null)

    /** A 1x1 fully transparent PNG. */
    private val CLEAR_PIXEL =
        byteArrayOf(
            -119,
            80,
            78,
            71,
            13,
            10,
            26,
            10,
            0,
            0,
            0,
            13,
            73,
            72,
            68,
            82,
            0,
            0,
            0,
            1,
            0,
            0,
            0,
            1,
            8,
            6,
            0,
            0,
            0,
            31,
            21,
            -60,
            -119,
            0,
            0,
            0,
            11,
            73,
            68,
            65,
            84,
            120,
            -100,
            99,
            96,
            0,
            2,
            0,
            0,
            5,
            0,
            1,
            122,
            94,
            -85,
            63,
            0,
            0,
            0,
            0,
            73,
            69,
            78,
            68,
            -82,
            66,
            96,
            -126,
        )
}
