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
@file:Suppress("LambdaParameterInRestartableEffect", "LongMethod", "MagicNumber", "UnnecessaryLaunchedEffect")

package org.meshtastic.feature.node.health

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.toLocalDateTime
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.component.clipChartReveal
import org.meshtastic.core.ui.component.rememberChartReveal
import org.meshtastic.core.ui.component.rememberChartStyle
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.feature.node.di.FeatureNodeCommonMainMtswAccessors
import kotlin.math.abs
import kotlin.time.Clock
import kotlin.time.Instant

private const val GROW_MILLIS = 900
private const val MAX_DRAWN_POINTS = 300
private const val FILL_ALPHA = 0.35f
private const val ZONE_ALPHA = 0.14f
private const val GRID_ALPHA = 0.18f
private const val RANGE_PADDING = 0.15f
private const val MILLIS_PER_DAY = 24 * 60 * 60 * 1000L
private const val TWO_DIGITS = 2
private const val DATE_START = 5

/** "HH:mm", or "MM-dd HH:mm" when the chart covers more than a day. */
internal fun chartTimeLabel(millis: Long, withDay: Boolean): String {
    val dt = Instant.fromEpochMilliseconds(millis).toLocalDateTime(TimeZoneContext.System.currentTimeZone())
    val time = "${dt.hour.toString().padStart(TWO_DIGITS, '0')}:${dt.minute.toString().padStart(TWO_DIGITS, '0')}"
    return if (withDay) "${dt.date.toString().substring(DATE_START)} $time" else time
}

/**
 * A smooth line chart with a soft gradient below the line, dashed grid, value labels on the left, times underneath and
 * a touch cursor: press or drag on the chart and [onSelect] reports the nearest point (null again when released).
 */
@Composable
internal fun LineAreaChart(
    points: List<MetricPoint>,
    color: Color,
    yLabel: (Float) -> String,
    onSelect: (MetricPoint?) -> Unit,
    modifier: Modifier = Modifier,
    scale: LevelScale? = null,
    palette: Map<HealthLevel, Color> = emptyMap(),
    // The line stops at a hole in the readings instead of running across it.
    breakGaps: Boolean = false,
) {
    val skipBadTimes by remember {
        graphAccessor<FeatureNodeCommonMainMtswAccessors>().uiPrefs
    }
        .skipBadTimeChartPoints
        .collectAsStateWithLifecycle()
    val sorted =
        remember(points, skipBadTimes) {
            val finite = points.filter { it.value.isFinite() }
            if (skipBadTimes) finite.withSaneTimes() else finite.sortedBy { it.timestampMillis }
        }
    if (sorted.size < 2) return
    val minV = sorted.minOf { it.value }
    val maxV = sorted.maxOf { it.value }
    val pad = ((maxV - minV).takeIf { it > 0f } ?: (abs(maxV).coerceAtLeast(1f) * 0.1f)) * RANGE_PADDING
    val lo = minV - pad
    val hi = maxV + pad
    val t0 = sorted.first().timestampMillis
    val span = (sorted.last().timestampMillis - t0).coerceAtLeast(1L)

    var selectedX by remember { mutableStateOf<Float?>(null) }
    var width by remember { mutableFloatStateOf(0f) }
    // The drawing-in follows the person's chart animation scale and style from Look.
    val reveal = rememberChartReveal(baseMs = GROW_MILLIS)
    // Fading is not possible for a drawn line here, so that style draws from the left.
    val revealStyle =
        rememberUiOptions()[UiOptions.CHART_MOTION_STYLE].takeIf { it != UiOptions.CHART_MOTION_FADE }
            ?: UiOptions.CHART_MOTION_LEFT

    fun xOf(point: MetricPoint) = (point.timestampMillis - t0).toFloat() / span * width
    val selected = selectedX?.let { x -> sorted.minByOrNull { abs(xOf(it) - x) } }
    LaunchedEffect(selected) { onSelect(selected) }

    val chartStyle = rememberChartStyle(UiOptions.CHART_STYLE_HEALTH)
    val gridColor = MaterialTheme.colorScheme.onSurface.copy(alpha = GRID_ALPHA)
    val labelColor = MaterialTheme.colorScheme.onSurfaceVariant
    val labelStyle = MaterialTheme.typography.labelSmall

    Row(modifier = modifier) {
        Column(
            modifier = Modifier.width(58.dp).fillMaxHeight().padding(bottom = 18.dp, end = 6.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End,
        ) {
            listOf(hi, (hi + lo) / 2, lo).forEach {
                Text(text = yLabel(it), style = labelStyle, color = labelColor, textAlign = TextAlign.End, maxLines = 1)
            }
        }
        Column(modifier = Modifier.weight(1f)) {
            Canvas(
                modifier =
                Modifier.fillMaxWidth()
                    .weight(1f)
                    .onSizeChanged { width = it.width.toFloat() }
                    .pointerInput(Unit) {
                        awaitEachGesture {
                            val down = awaitFirstDown()
                            selectedX = down.position.x
                            do {
                                val event = awaitPointerEvent()
                                event.changes.firstOrNull()?.let { selectedX = it.position.x }
                            } while (event.changes.any { it.pressed })
                            selectedX = null
                        }
                    },
            ) {
                drawChart(
                    sorted = sorted,
                    color = color,
                    lo = lo,
                    hi = hi,
                    t0 = t0,
                    span = span,
                    reveal = reveal,
                    revealStyle = revealStyle,
                    gridColor = gridColor,
                    selected = selected,
                    minPoint = sorted.minByOrNull { it.value },
                    maxPoint = sorted.maxByOrNull { it.value },
                    scale = scale,
                    palette = palette,
                    style = chartStyle,
                    breakGaps = breakGaps,
                )
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                val withDay = span > MILLIS_PER_DAY
                Text(chartTimeLabel(t0, withDay), style = labelStyle, color = labelColor)
                Text(chartTimeLabel(t0 + span, withDay), style = labelStyle, color = labelColor)
            }
        }
    }
}

private const val CHART_MIN_GAP_MILLIS = 100 * 60 * 1000L

/**
 * Silence that counts as a hole. The traffic points are at most an hour apart where there is data, so anything well
 * over that (or over the usual spacing of thinned points) is missing data.
 */
private fun chartGapMillis(points: List<MetricPoint>): Long {
    val steps = points.zipWithNext { a, b -> b.timestampMillis - a.timestampMillis }.sorted()
    val usual = steps.getOrElse(steps.size / 2) { 0L }
    return maxOf(CHART_MIN_GAP_MILLIS, usual * 3)
}

@Suppress("LongParameterList", "LongMethod")
private fun DrawScope.drawChart(
    sorted: List<MetricPoint>,
    color: Color,
    lo: Float,
    hi: Float,
    t0: Long,
    span: Long,
    reveal: Float,
    revealStyle: Int,
    gridColor: Color,
    selected: MetricPoint?,
    minPoint: MetricPoint?,
    maxPoint: MetricPoint?,
    scale: LevelScale?,
    palette: Map<HealthLevel, Color>,
    style: Int,
    breakGaps: Boolean,
) {
    val w = size.width
    val h = size.height
    fun x(p: MetricPoint) = (p.timestampMillis - t0).toFloat() / span * w
    fun y(v: Float) = h - (v - lo) / (hi - lo) * h
    fun y(p: MetricPoint) = y(p.value)

    // Coloured zones behind the line: gold = good, red = fair, purple = poor, white = very poor.
    scale?.ranges()?.forEach { (level, lowBound, upBound) ->
        val top = (upBound?.let { y(it) } ?: 0f).coerceIn(0f, h)
        val bottom = (lowBound?.let { y(it) } ?: h).coerceIn(0f, h)
        if (bottom > top) {
            drawRect(
                color = (palette[level] ?: Color.Gray).copy(alpha = ZONE_ALPHA),
                topLeft = Offset(0f, top),
                size = Size(w, bottom - top),
            )
        }
    }

    val dash = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
    listOf(0f, h / 2, h).forEach {
        drawLine(gridColor, Offset(0f, it), Offset(w, it), strokeWidth = 1.5f, pathEffect = dash)
    }

    val stride = (sorted.size / MAX_DRAWN_POINTS).coerceAtLeast(1)
    val drawn = sorted.filterIndexed { index, _ -> index % stride == 0 || index == sorted.lastIndex }
    val gap = if (breakGaps) chartGapMillis(drawn) else Long.MAX_VALUE
    val line = Path()
    val area = Path()
    var segmentStart = 0
    drawn.forEachIndexed { index, p ->
        if (index == segmentStart) {
            line.moveTo(x(p), y(p))
        } else {
            val prev = drawn[index - 1]
            val midX = (x(prev) + x(p)) / 2
            line.cubicTo(midX, y(prev), midX, y(p), x(p), y(p))
        }
        val ends = index == drawn.lastIndex || drawn[index + 1].timestampMillis - p.timestampMillis > gap
        if (ends) {
            val segment = drawn.subList(segmentStart, index + 1)
            area.moveTo(x(segment.first()), h)
            area.lineTo(x(segment.first()), y(segment.first()))
            segment.zipWithNext { from, to ->
                val midX = (x(from) + x(to)) / 2
                area.cubicTo(midX, y(from), midX, y(to), x(to), y(to))
            }
            area.lineTo(x(p), h)
            area.close()
            // A lone reading between two holes has no line, so it gets a dot.
            if (segment.size == 1) drawCircle(color, radius = 3f, center = Offset(x(p), y(p)))
            segmentStart = index + 1
        }
    }
    clipChartReveal(revealStyle, reveal) { drawLineChartBody(style, color, line, area, h) }

    val outline = style == UiOptions.CHART_STYLE_OUTLINE
    listOfNotNull(minPoint, maxPoint).distinct().forEach {
        if (outline) {
            drawCircle(color, radius = 5f, center = Offset(x(it), y(it)), style = Stroke(width = 2f))
        } else {
            drawCircle(color, radius = 5f, center = Offset(x(it), y(it)))
            drawCircle(Color.White.copy(alpha = 0.9f), radius = 2f, center = Offset(x(it), y(it)))
        }
    }
    val last = sorted.last()
    drawCircle(color.copy(alpha = 0.25f), radius = 13f, center = Offset(x(last), y(last)))
    if (outline) {
        drawCircle(color, radius = 7f, center = Offset(x(last), y(last)), style = Stroke(width = 3f))
    } else {
        drawCircle(color, radius = 7f, center = Offset(x(last), y(last)))
    }

    selected?.let {
        drawLine(color.copy(alpha = 0.6f), Offset(x(it), 0f), Offset(x(it), h), strokeWidth = 2f)
        drawCircle(color.copy(alpha = 0.3f), radius = 16f, center = Offset(x(it), y(it)))
        drawCircle(color, radius = 8f, center = Offset(x(it), y(it)))
        drawCircle(Color.White, radius = 3.5f, center = Offset(x(it), y(it)))
    }
}

/**
 * The area and the line of the chart in the chosen chart [style]: flat (the old look), glass (a gradient below, a
 * glowing line with a bright highlight, like a glossy tube), gradient, outline (a thin line with a very light area) or
 * glow.
 */
private fun DrawScope.drawLineChartBody(style: Int, color: Color, line: Path, area: Path, height: Float) {
    val round = Stroke(width = LINE_WIDTH, cap = StrokeCap.Round, join = StrokeJoin.Round)
    fun glow(width: Float, alpha: Float) = drawPath(
        line,
        color.copy(alpha = alpha),
        style = Stroke(width = width, cap = StrokeCap.Round, join = StrokeJoin.Round),
    )
    fun fill(top: Float) =
        drawPath(area, Brush.verticalGradient(listOf(color.copy(alpha = top), Color.Transparent), endY = height))
    when (style) {
        UiOptions.CHART_STYLE_GLASS,
        UiOptions.CHART_STYLE_RIBBON,
        -> {
            fill(GLASS_FILL_ALPHA)
            glow(GLASS_HALO_WIDTH, GLASS_HALO_ALPHA)
            drawPath(line, color, style = round)
            translate(top = -HIGHLIGHT_SHIFT) {
                drawPath(
                    line,
                    Color.White.copy(alpha = HIGHLIGHT_ALPHA),
                    style = Stroke(width = HIGHLIGHT_WIDTH, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
            }
        }

        UiOptions.CHART_STYLE_GRADIENT -> {
            fill(GLASS_FILL_ALPHA)
            drawPath(line, color, style = round)
        }

        UiOptions.CHART_STYLE_OUTLINE -> {
            fill(OUTLINE_FILL_ALPHA)
            drawPath(
                line,
                color,
                style = Stroke(width = OUTLINE_WIDTH, cap = StrokeCap.Round, join = StrokeJoin.Round),
            )
        }

        UiOptions.CHART_STYLE_GLOW -> {
            fill(FILL_ALPHA)
            glow(GLOW_FAR_WIDTH, GLOW_FAR_ALPHA)
            glow(GLASS_HALO_WIDTH, GLASS_HALO_ALPHA)
            drawPath(line, color, style = round)
        }

        else -> {
            fill(FILL_ALPHA)
            glow(FLAT_HALO_WIDTH, FLAT_HALO_ALPHA)
            drawPath(line, color, style = round)
        }
    }
}

private const val LINE_WIDTH = 4f
private const val GLASS_FILL_ALPHA = 0.40f
private const val GLASS_HALO_WIDTH = 12f
private const val GLASS_HALO_ALPHA = 0.22f
private const val HIGHLIGHT_SHIFT = 1.2f
private const val HIGHLIGHT_ALPHA = 0.45f
private const val HIGHLIGHT_WIDTH = 1.4f
private const val OUTLINE_FILL_ALPHA = 0.08f
private const val OUTLINE_WIDTH = 2.5f
private const val GLOW_FAR_WIDTH = 22f
private const val GLOW_FAR_ALPHA = 0.10f
private const val FLAT_HALO_ALPHA = 0.25f
private const val FLAT_HALO_WIDTH = 10f

private const val MAX_FUTURE_MILLIS = 30L * 24 * 60 * 60 * 1000
private const val MAX_AGE_MILLIS = 365L * 24 * 60 * 60 * 1000

/**
 * Sorted points with the ones a node with a wrong clock would add left out: readings more than 30 days in the future,
 * readings more than a year older than the newest sane one, and repeats of the same timestamp. A stray point would
 * otherwise stretch the time axis until the real readings squash into a line. Only the chart is trimmed; tables and
 * exports keep every reading.
 */
internal fun List<MetricPoint>.withSaneTimes(
    nowMillis: Long = Clock.System.now().toEpochMilliseconds(),
): List<MetricPoint> {
    val notFuture = filter { it.timestampMillis <= nowMillis + MAX_FUTURE_MILLIS }
    val newest = notFuture.maxOfOrNull { it.timestampMillis } ?: return emptyList()
    return notFuture
        .filter { it.timestampMillis >= newest - MAX_AGE_MILLIS }
        .distinctBy { it.timestampMillis }
        .sortedBy { it.timestampMillis }
}
