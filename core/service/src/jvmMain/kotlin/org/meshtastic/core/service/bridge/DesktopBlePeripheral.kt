/*
 * Copyright (c) 2026 MT_SW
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
package org.meshtastic.core.service.bridge

import org.meshtastic.core.repository.BleShareProblem

import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.SingleIn
import java.io.BufferedWriter
import java.io.File
import kotlin.concurrent.thread

/**
 * The peripheral of the computer. Java has no way to act as a Bluetooth device, so a small helper program of ours does
 * it and talks to the app in lines of text (see native/multiplexer). One helper for macOS, Linux and Windows.
 */
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class DesktopBlePeripheral : BlePeripheral {
    private var process: Process? = null
    private var input: BufferedWriter? = null

    override val supported: Boolean = helperResource() != null

    @Synchronized
    override fun start(name: String, listener: BlePeripheralListener): Boolean = runCatching {
        stop()
        val resource = checkNotNull(helperResource()) { "no helper for this system" }
        val file = File.createTempFile("mtsw-ble", ".exe").apply { deleteOnExit() }
        resource.openStream().use { from -> file.outputStream().use { from.copyTo(it) } }
        check(file.setExecutable(true)) { "the helper cannot be made executable" }
        val started = ProcessBuilder(file.absolutePath, name).redirectErrorStream(true).start()
        process = started
        input = started.outputStream.bufferedWriter()
        thread(isDaemon = true, name = "mtsw-ble") {
            runCatching { started.inputStream.bufferedReader().forEachLine { handle(it, listener) } }
                .onFailure { Logger.d { "Multiplexer: reading from the helper ended: ${it.message}" } }
            val code = runCatching { started.waitFor() }.getOrNull()
            Logger.i { "Multiplexer: the Bluetooth helper ended, exit code $code" }
            // Not after a stop or a restart asked by the app.
            if (process === started) listener.onAdvertising(false)
        }
    }
        .onFailure { Logger.w(it) { "Multiplexer: Bluetooth sharing could not start: ${it.message}" } }
        .isSuccess

    @Synchronized
    override fun stop() {
        process?.destroy()
        process = null
        input = null
    }

    override fun notify(id: String, number: Int) = send("notify $id $number")

    override fun answerPairing(id: String, accept: Boolean) = send("pairing $id ${if (accept) "yes" else "no"}")

    @Synchronized
    private fun send(line: String) {
        runCatching {
            input?.apply {
                write(line)
                newLine()
                flush()
            }
        }
            .onFailure { Logger.d { "Multiplexer: writing to the helper failed: ${it.message}" } }
    }

    /** One line of the helper: `central id`, `read request id`, `write id hex`, `gone id` or `log text`. */
    private fun handle(line: String, listener: BlePeripheralListener) {
        val parts = line.split(' ', limit = 3)
        if (parts[0] !in COMMANDS) {
            // Anything else is an error text of the system, printed by the helper or its runtime.
            if (line.isNotBlank()) Logger.w { "Multiplexer helper said: $line" }
            return
        }
        val first = parts.getOrNull(1) ?: return
        val second = parts.getOrNull(2).orEmpty()
        when (parts[0]) {
            "central" -> listener.onCentral(first)

            "read" -> send("value $first ${listener.onRead(second).toHexString()}")

            "write" ->
                runCatching { listener.onWrite(first, second.hexToByteArray()) }
                    .onFailure { Logger.w { "Multiplexer: a damaged write from the helper" } }

            "gone" -> listener.onGone(first)

            "pair" -> listener.onPairing(first, second.takeIf { it != "-" })

            "unpair" -> listener.onPairing(null, null)

            "log" -> {
                Logger.i { "Multiplexer helper: $first $second" }
                problemOf(first, second)?.let(listener::onProblem)
                when (first) {
                    "published" -> listener.onAdvertising(true)

                    "RegisterAdvertisement" -> listener.onAdvertising(second == "ok")

                    "failed",
                    "state",
                    "service",
                    -> listener.onAdvertising(false)
                }
            }
        }
    }

    // The reason in a log line of a helper; null when it does not tell one.
    private fun problemOf(what: String, detail: String): BleShareProblem? = when {
        what == "failed" && detail == "noadapter" -> BleShareProblem.NO_ADAPTER

        what == "failed" && (detail == "unsupported" || "0x8007013c" in detail) -> BleShareProblem.UNSUPPORTED

        // The state numbers of macOS.
        what == "state" && detail == "2" -> BleShareProblem.UNSUPPORTED

        what == "state" && detail == "3" -> BleShareProblem.NO_PERMISSION

        what == "state" && detail == "4" -> BleShareProblem.OFF

        what == "service" && detail == "RadioNotAvailable" -> BleShareProblem.OFF

        // BlueZ: no adapter or one without advertising, and an adapter switched off.
        what == "RegisterAdvertisement" && ("UnknownMethod" in detail || "UnknownObject" in detail) ->
            BleShareProblem.UNSUPPORTED

        what == "RegisterAdvertisement" && "NotReady" in detail -> BleShareProblem.OFF

        else -> null
    }

    private companion object {
        val COMMANDS = setOf("central", "read", "write", "gone", "log", "pair", "unpair")
    }

    // Null when the helper of this system was not built into this copy of the app.
    private fun helperResource(): java.net.URL? {
        val system = System.getProperty("os.name")
        val name =
            when {
                system.startsWith("Mac") -> "mtsw-ble-mac"
                system.startsWith("Windows") -> "mtsw-ble.exe"
                else -> "mtsw-ble-linux"
            }
        return javaClass.getResource("/multiplexer/$name")
    }
}
