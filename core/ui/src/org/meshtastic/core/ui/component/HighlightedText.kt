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
package org.meshtastic.core.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.unit.dp

/**
 * A [Text] component that highlights occurrences of [query] within [text] using the tertiary container color. Each
 * matching token in the query is highlighted independently (case-insensitive).
 */
@Composable
fun HighlightedText(
    text: String,
    query: String,
    modifier: Modifier = Modifier,
    style: TextStyle = TextStyle.Default,
    color: Color = Color.Unspecified,
) {
    // MT_SW: what was searched for sits on a rounded golden mark, in the colour of the theme.
    val highlightColor = MaterialTheme.colorScheme.primary
    val highlightContentColor = MaterialTheme.colorScheme.onPrimary
    val ranges = remember(text, query) { matchRanges(text, query) }
    val annotatedString =
        remember(text, ranges, highlightContentColor) {
            buildAnnotatedString {
                append(text)
                ranges.forEach { addStyle(SpanStyle(color = highlightContentColor), it.first, it.last + 1) }
            }
        }
    var layout by remember { mutableStateOf<TextLayoutResult?>(null) }
    Text(
        text = annotatedString,
        modifier =
        modifier.drawBehind {
            val result = layout ?: return@drawBehind
            ranges.forEach { drawMark(result, it, highlightColor) }
        },
        style = style.copy(color = color),
        onTextLayout = { layout = it },
    )
}

/** One rounded mark for every line the [range] runs through. */
private fun DrawScope.drawMark(layout: TextLayoutResult, range: IntRange, color: Color) {
    val length = layout.layoutInput.text.length
    // A layout of the previous text may still be here for one frame.
    if (range.last >= length) return
    val side = MARK_SIDE_DP.dp.toPx()
    val corner = CornerRadius(MARK_CORNER_DP.dp.toPx())
    for (line in layout.getLineForOffset(range.first)..layout.getLineForOffset(range.last)) {
        val start = maxOf(range.first, layout.getLineStart(line))
        val end = minOf(range.last, layout.getLineEnd(line, visibleEnd = true) - 1)
        if (end < start) continue
        val first = layout.getBoundingBox(start)
        val last = layout.getBoundingBox(end)
        val left = minOf(first.left, last.left) - side
        val right = maxOf(first.right, last.right) + side
        drawRoundRect(
            color = color,
            topLeft = Offset(left, layout.getLineTop(line)),
            size = Size(right - left, layout.getLineBottom(line) - layout.getLineTop(line)),
            cornerRadius = corner,
        )
    }
}

private const val MARK_SIDE_DP = 2
private const val MARK_CORNER_DP = 6

private fun matchRanges(text: String, query: String): List<IntRange> {
    val lowerText = text.lowercase()
    val tokens = query.split("\\s+".toRegex()).filter { it.isNotBlank() }.map { it.lowercase() }
    val matches = mutableListOf<IntRange>()
    for (token in tokens) {
        var start = lowerText.indexOf(token)
        while (start != -1) {
            matches.add(start until start + token.length)
            start = lowerText.indexOf(token, start + token.length)
        }
    }
    // A letter whose small form is longer would push a range past the end of the text.
    return mergeRanges(matches.sortedBy { it.first }).filter { it.last < text.length }
}

private fun mergeRanges(sorted: List<IntRange>): List<IntRange> {
    if (sorted.isEmpty()) return emptyList()
    val result = mutableListOf(sorted.first())
    for (range in sorted.drop(1)) {
        val last = result.last()
        if (range.first <= last.last + 1) {
            result[result.lastIndex] = last.first..maxOf(last.last, range.last)
        } else {
            result.add(range)
        }
    }
    return result
}
