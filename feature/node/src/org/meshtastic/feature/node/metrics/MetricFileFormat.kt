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
package org.meshtastic.feature.node.metrics

import org.meshtastic.core.ui.util.JsonText
import org.meshtastic.core.ui.util.SimplePdf

/** The file kinds a measurement history can be saved as. */
enum class MetricFileFormat(val label: String, val extension: String, val mime: String) {
    CSV("CSV", "csv", "text/csv"),
    TEXT("TXT", "txt", "text/plain"),
    HTML("HTML", "html", "text/html"),
    JSON("JSON", "json", "application/json"),
    PDF("PDF", "pdf", "application/pdf"),
}

/** Turns the CSV text of a history (the first line holds the column names) into a file of [format]. */
internal fun metricFile(csv: String, title: String, format: MetricFileFormat): ByteArray {
    if (format == MetricFileFormat.CSV) return csv.encodeToByteArray()
    val rows = csv.lineSequence().filter { it.isNotBlank() }.map(::csvCells).toList()
    val header = rows.firstOrNull().orEmpty()
    val body = rows.drop(1)
    fun described(row: List<String>) = header.zip(row).filter { it.second.isNotEmpty() }
    return when (format) {
        MetricFileFormat.CSV -> csv.encodeToByteArray()

        MetricFileFormat.TEXT -> rows.joinToString("\n") { it.joinToString("\t") }.encodeToByteArray()

        MetricFileFormat.HTML -> {
            fun line(cells: List<String>, tag: String) =
                cells.joinToString("", "<tr>", "</tr>") { "<$tag>${escapeHtml(it)}</$tag>" }
            buildString {
                append("<!DOCTYPE html>\n<html><head><meta charset=\"utf-8\"><title>")
                append(escapeHtml(title))
                append("</title><style>table{border-collapse:collapse;font-family:sans-serif}")
                append("td,th{border:1px solid #999;padding:4px 8px}</style></head><body><table>\n")
                append(line(header, "th")).append('\n')
                body.forEach { append(line(it, "td")).append('\n') }
                append("</table></body></html>\n")
            }
                .encodeToByteArray()
        }

        MetricFileFormat.JSON ->
            body
                .joinToString(",\n", "[\n", "\n]\n") { row ->
                    described(row).joinToString(", ", "  {", "}") { (name, value) ->
                        "${JsonText.quote(name)}: ${JsonText.quote(value)}"
                    }
                }
                .encodeToByteArray()

        MetricFileFormat.PDF -> {
            val lines = body.map { row -> described(row).joinToString("  ") { "${it.first}: ${it.second}" } }
            SimplePdf.render(title, "", listOf("" to lines), "", "MT_SW")
        }
    }
}

private fun escapeHtml(text: String) = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")

private fun csvCells(line: String): List<String> {
    val cells = mutableListOf<String>()
    val cell = StringBuilder()
    var quoted = false
    var i = 0
    while (i < line.length) {
        val c = line[i]
        when {
            c == '"' && quoted && line.getOrNull(i + 1) == '"' -> {
                cell.append(c)
                i++
            }

            c == '"' -> quoted = !quoted

            c == ',' && !quoted -> {
                cells.add(cell.toString())
                cell.clear()
            }

            else -> cell.append(c)
        }
        i++
    }
    cells.add(cell.toString())
    return cells
}
