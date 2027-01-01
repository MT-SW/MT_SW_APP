/*
 * Copyright (c) 2027 MT_SW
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
package org.meshtastic.core.service

import co.touchlab.kermit.Logger
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.repository.Location
import java.io.File
import java.util.concurrent.TimeUnit

private const val TIMEOUT_SECONDS = 25L

/** Latitude, longitude and altitude. */
private const val WINDOWS_FIELDS = 3

/** Windows keeps the location behind .NET; PowerShell reaches it without anything to install. */
private const val WINDOWS_SCRIPT =
    "Add-Type -AssemblyName System.Device;" +
        "\$w=New-Object System.Device.Location.GeoCoordinateWatcher 'High';" +
        "\$null=\$w.TryStart(\$false,[TimeSpan]::FromSeconds(10));" +
        "\$n=0;while(\$w.Position.Location.IsUnknown -and \$n -lt 30){Start-Sleep -Milliseconds 500;\$n++};" +
        "\$l=\$w.Position.Location;if(-not \$l.IsUnknown){" +
        "[string]::Format([Globalization.CultureInfo]::InvariantCulture,'{0};{1};{2}'," +
        "\$l.Latitude,\$l.Longitude,\$l.Altitude)}"

/** The small program GeoClue ships to print the place; distributions put it in one of these. */
private val GEOCLUE_TOOLS = listOf("/usr/libexec/geoclue-2.0/demos/where-am-i", "/usr/lib/geoclue-2.0/demos/where-am-i")

/** The computer's own place, or null when the system gives none (no permission, no service, no answer). */
internal suspend fun readComputerLocation(): Location? {
    val system = System.getProperty("os.name").orEmpty().lowercase()
    return runCatching {
        when {
            system.startsWith("mac") -> readMacLocation()

            system.startsWith("windows") ->
                parseWindows(run("powershell.exe", "-NoProfile", "-NonInteractive", "-Command", WINDOWS_SCRIPT))

            else ->
                GEOCLUE_TOOLS.firstOrNull { File(it).canExecute() }
                    ?.let { parseGeoClue(run(it, "-t", "15", "-a", "8")) }
        }
    }
        .onFailure { Logger.w(it) { "Lokalizacja komputera: odczyt się nie udał" } }
        .getOrNull()
        .also { Logger.i { "Lokalizacja komputera: ${if (it == null) "brak" else "odczytana"}" } }
}

private fun run(vararg command: String): String {
    val output = File.createTempFile("mtsw-location", ".txt")
    try {
        val process = ProcessBuilder(*command).redirectErrorStream(true).redirectOutput(output).start()
        if (!process.waitFor(TIMEOUT_SECONDS, TimeUnit.SECONDS)) process.destroyForcibly()
        return output.readText()
    } finally {
        output.delete()
    }
}

internal fun parseWindows(output: String): Location? = output
    .lineSequence()
    .map { it.trim().split(';') }
    .lastOrNull { it.size == WINDOWS_FIELDS }
    ?.let { (latitude, longitude, altitude) ->
        location(latitude.toDoubleOrNull(), longitude.toDoubleOrNull(), altitude.toDoubleOrNull())
    }

private fun location(latitude: Double?, longitude: Double?, altitude: Double?): Location? =
    if (latitude == null || longitude == null) {
        null
    } else {
        Location(latitude, longitude, altitudeMeters = altitude, timeMillis = nowMillis)
    }

/** Lines such as `Latitude: 50.123000°`; the decimal mark follows the system's language. */
internal fun parseGeoClue(output: String): Location? {
    fun value(name: String): Double? = output
        .lineSequence()
        .map { it.trim() }
        .lastOrNull { it.startsWith("$name:") }
        ?.substringAfter(':')
        ?.filter { it.isDigit() || it in "-.," }
        ?.replace(',', '.')
        ?.toDoubleOrNull()

    return location(value("Latitude"), value("Longitude"), value("Altitude"))
}
