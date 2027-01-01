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
@file:Suppress("MagicNumber", "TooManyFunctions")

package org.meshtastic.feature.node.health

import androidx.compose.ui.Alignment
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.toLocalDateTime
import org.meshtastic.core.common.util.NumberFormatter
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.presence_info_body
import org.meshtastic.core.resources.presence_info_title
import org.meshtastic.core.resources.traffic_info_body
import org.meshtastic.core.resources.traffic_info_title
import org.meshtastic.core.ui.component.GlassChoiceChip
import org.meshtastic.core.ui.component.InfoButton
import org.meshtastic.core.ui.component.drawChartBar
import org.meshtastic.core.ui.component.rememberChartStyle
import org.meshtastic.core.ui.icon.DataUsage
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Nodes
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.core.ui.util.tr
import kotlin.math.abs
import kotlin.time.Instant

/** A change smaller than this many percent is called "about the same". */
private const val SMALL_CHANGE_PERCENT = 10
private const val SMALL_RATE = 10f
private const val HOUR_BARS_HEIGHT_DP = 90

@Composable
internal fun rememberTrafficUnit(): TrafficUnit = TrafficUnit.of(rememberUiOptions()[UiOptions.TRAFFIC_UNIT])

/** A rate kept in packets per minute, as a number in [unit]; small numbers keep a decimal so they are not zero. */
internal fun formatRateNumber(perMinute: Float, unit: TrafficUnit): String {
    val value = perMinute * unit.minutes
    val decimals =
        when {
            value >= SMALL_RATE || value == 0f -> 0
            value >= 1f -> 1
            else -> 2
        }
    return NumberFormatter.format(value, decimals)
}

internal fun formatRate(perMinute: Float, unit: TrafficUnit): String =
    tr(unit.format, formatRateNumber(perMinute, unit))

internal fun trafficDate(millis: Long): String =
    Instant.fromEpochMilliseconds(millis).toLocalDateTime(TimeZoneContext.System.currentTimeZone()).date.toString()

internal fun partOfDayNames(): List<String> =
    listOf(tr("Noc (0–6)"), tr("Rano (6–12)"), tr("Po południu (12–18)"), tr("Wieczór (18–24)"))

internal fun weekdayNames(): List<String> =
    listOf(tr("pon."), tr("wt."), tr("śr."), tr("czw."), tr("pt."), tr("sob."), tr("niedz."))

/** What the numbers say, in words: the busiest and quietest time of day, the weekend and the recent change. */
internal fun tendencySentences(tendencies: TrafficTendencies): List<String> = buildList {
    val names = partOfDayNames()
    val known = tendencies.byPartOfDay.mapIndexedNotNull { index, rate -> rate?.let { index to it } }
    if (known.size > 1) {
        add(tr("Najwięcej ruchu: %1\$s", names[known.maxBy { it.second }.first]))
        add(tr("Najmniej ruchu: %1\$s", names[known.minBy { it.second }.first]))
    }
    tendencies.weekendChange?.let { change ->
        add(
            when {
                abs(change) < SMALL_CHANGE_PERCENT -> tr("W weekend ruch podobny jak w tygodniu")
                change > 0 -> tr("W weekend ruch większy o %1\$s", "$change%")
                else -> tr("W weekend ruch mniejszy o %1\$s", "${-change}%")
            },
        )
    }
    tendencies.trendChange?.let { change ->
        add(
            when {
                abs(change) < SMALL_CHANGE_PERCENT -> tr("Ostatnio ruch bez większych zmian")
                change > 0 -> tr("Ostatnio ruch rośnie o %1\$s", "$change%")
                else -> tr("Ostatnio ruch maleje o %1\$s", "${-change}%")
            },
        )
    }
}

/** The choice of the unit: per minute, per hour or per day. It is remembered. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TrafficUnitChips(onSelect: (Int) -> Unit, modifier: Modifier = Modifier) {
    val selected = rememberTrafficUnit()
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TrafficUnit.entries.forEach { unit ->
            GlassChoiceChip(onClick = { onSelect(unit.ordinal) }, selected = unit == selected) {
                Text(tr(unit.label))
            }
        }
    }
}

@Composable
private fun TrafficInfo() {
    InfoButton(
        title = Res.string.traffic_info_title,
        Res.string.traffic_info_body,
        tint = MaterialTheme.colorScheme.primary,
    )
}

@Composable
private fun Figure(label: String, value: String) {
    Column {
        Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun Note(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

private const val MINUTES_PER_HOUR = 60

private fun spanText(millis: Long): String {
    val minutes = millis / MILLIS_PER_TRAFFIC_MINUTE
    return if (minutes < MINUTES_PER_HOUR) "$minutes min" else formatHours(minutes.toFloat() / MINUTES_PER_HOUR)
}

/** The rates and the packet counts of the last hour, today and the last 24 hours. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TrafficFigures(stats: TrafficStats, showRange: Boolean) {
    val unit = rememberTrafficUnit()
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Figure(tr("Teraz"), stats.latestPerMinute?.let { formatRate(it, unit) } ?: "—")
        Figure(tr("Średnio"), stats.averagePerMinute?.let { formatRate(it, unit) } ?: "—")
        Figure(
            tr("Ostatnia godzina"),
            stats.lastHour?.let { if (stats.lastHourEstimated) "≈ $it" else "$it" } ?: "—",
        )
        Figure(tr("Dzisiaj"), stats.today?.toString() ?: "—")
        Figure(tr("Ostatnie 24 godziny"), stats.lastDay?.toString() ?: "—")
        if (showRange) Figure(tr("W wybranym zakresie"), stats.inRange?.toString() ?: "—")
    }
    val span = stats.latestSpanMillis
    val end = stats.latestEndMillis
    if (span != null && end != null) {
        Note(tr("„Teraz” to średnia z %1\$s, do %2\$s.", spanText(span), chartTimeLabel(end, withDay = false)))
    }
    if (stats.lastHourEstimated) Note(tr("Ostatnia godzina (≈) to szacunek z tej średniej."))
    if (stats.hasLongIntervals) {
        Note(tr("Przy rzadkich odczytach wykres pokazuje równą linię: to średnia z całego czasu między nimi."))
    }
    if (stats.averagePerMinute == null && stats.counters != null) {
        Note(tr("Za rzadkie odczyty, żeby policzyć tempo."))
    }
    stats.firstReadingMillis?.let { Note("${tr("Odczyty od")} ${trafficDate(it)}") }
}

@Composable
internal fun TrafficTotalsCard(stats: TrafficStats) {
    SummarySection(title = tr("Odebrane pakiety"), icon = MeshtasticIcons.DataUsage, action = { TrafficInfo() }) {
        TrafficFigures(stats, showRange = true)
    }
}

/** The plain counters of the newest reading, as the radio reports them. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TrafficCountersCard(stats: TrafficStats) {
    val counters = stats.counters ?: return
    SummarySection(title = tr("Liczniki od uruchomienia radia"), icon = MeshtasticIcons.DataUsage) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Figure("RX", "${counters.rx}")
            Figure("TX", "${counters.tx}")
            Figure(tr("Duplikaty"), "${counters.dupe}")
            Figure(tr("Przekazane"), "${counters.relay}")
            Figure(tr("Uszkodzone"), "${counters.bad}")
        }
    }
}

/** A bar for each hour of the day; a touch shows the number of that hour. */
@Composable
private fun HourBars(rates: List<Float?>, format: (Float) -> String) {
    val busiest = rates.indices.maxByOrNull { rates[it] ?: -1f } ?: return
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        var touched by remember { mutableStateOf<Int?>(null) }
        val shown = touched ?: busiest
        val max = rates.maxOf { it ?: 0f }
        val color = MaterialTheme.colorScheme.primary
        val style = rememberChartStyle(UiOptions.CHART_STYLE_HEALTH)
        Text(
            text = "$shown:00 — ${rates[shown]?.let(format) ?: "—"}",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = color,
        )
        Canvas(
            modifier =
            Modifier.fillMaxWidth().height(HOUR_BARS_HEIGHT_DP.dp).pointerInput(rates.size) {
                detectTapGestures { position ->
                    touched = (position.x / size.width * rates.size).toInt().coerceIn(0, rates.lastIndex)
                }
            },
        ) {
            val slot = size.width / rates.size
            rates.forEachIndexed { hour, rate ->
                if (rate != null) {
                    val height = if (max > 0f) (rate / max * size.height).coerceAtLeast(2f) else 2f
                    drawChartBar(
                        style,
                        color.copy(alpha = if (hour == shown) 1f else 0.55f),
                        Offset(hour * slot + slot * 0.1f, size.height - height),
                        Size(slot * 0.8f, height),
                        4f,
                    )
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("0", "6", "12", "18", "24").forEach { Note(it) }
        }
    }
}

/** When there is the most traffic: words first, then the bars by time of day, weekday and hour. */
@Composable
private fun TendencyContent(tendencies: TrafficTendencies) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        val unit = rememberTrafficUnit()
        if (tendencies.byPartOfDay.isEmpty()) {
            Note(tr("Tendencje pokażą się po odczytach z co najmniej dwóch dni."))
            return@Column
        }
        tendencySentences(tendencies).forEach { Text(text = it, style = MaterialTheme.typography.bodyMedium) }
        if (tendencies.byPartOfDay.all { it == null }) {
            Note(tr("Odczyty są za rzadkie, by dzielić je na pory dnia i dni tygodnia."))
            return@Column
        }
        fun bars(names: List<String>, rates: List<Float?>) = rates.mapIndexedNotNull { index, rate ->
            rate?.let { ReportBar(names[index], it, formatRate(it, unit)) }
        }
        val color = MaterialTheme.colorScheme.primary
        Text(tr("Według pory dnia"), style = MaterialTheme.typography.labelLarge)
        BarList(bars = bars(partOfDayNames(), tendencies.byPartOfDay), color = color, ranked = false)
        Text(tr("Według dnia tygodnia"), style = MaterialTheme.typography.labelLarge)
        if (tendencies.byWeekday.isEmpty()) {
            Note(tr("Dni tygodnia pokażą się po tygodniu odczytów."))
        } else if (tendencies.byWeekday.all { it == null }) {
            Note(tr("Odczyty są za rzadkie, by dzielić je na pory dnia i dni tygodnia."))
        } else {
            BarList(bars = bars(weekdayNames(), tendencies.byWeekday), color = color, ranked = false)
        }
        Text(tr("Według godziny"), style = MaterialTheme.typography.labelLarge)
        HourBars(tendencies.byHour) { formatRate(it, unit) }
        Note(tr("Średnie z dostępnych odczytów, w przybliżeniu."))
    }
}

@Composable
internal fun TrafficTendenciesCard(tendencies: TrafficTendencies) {
    SummarySection(title = tr("Tendencje ruchu"), icon = MeshtasticIcons.DataUsage, action = { TrafficInfo() }) {
        TendencyContent(tendencies)
    }
}

/** The network summary's section: what our radio hears, now and as a habit of the days and hours. */
@Composable
internal fun TrafficSummarySection(stats: TrafficStats?, onUnit: (Int) -> Unit) {
    SummarySection(title = tr("Tendencje ruchu"), icon = MeshtasticIcons.DataUsage, action = { TrafficInfo() }) {
        if (stats == null) {
            SectionLoading()
            return@SummarySection
        }
        TrafficUnitChips(onSelect = onUnit)
        TrafficFigures(stats, showRange = true)
        TendencyContent(stats.tendencies)
    }
}

/** The spinner of a section whose data is still being read. */
@Composable
private fun SectionLoading() {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
}

/** The periods of the network summary: the same ranges as on the charts, from a day up. */
private val SUMMARY_PERIODS = NodeMetricRange.entries.filter { it != NodeMetricRange.HOUR }

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun PeriodChips(selected: NodeMetricRange, onSelect: (NodeMetricRange) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(tr("Okres"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            SUMMARY_PERIODS.forEach { period ->
                GlassChoiceChip(onClick = { onSelect(period) }, selected = period == selected) {
                    Text(tr(period.label))
                }
            }
        }
        Note(tr("Okres dotyczy ruchu i urządzeń poniżej; reszta kart pokazuje stan obecny."))
    }
}

/** Whole or one decimal: "3" or "2,5". */
internal fun formatCount(value: Float): String =
    NumberFormatter.format(value, if (value >= SMALL_RATE || value % 1f == 0f) 0 else 1)

internal fun formatHours(value: Float): String = tr("%1\$s godz.", formatCount(value))

/** One line about a node: how often, when and for how long. */
internal fun habitText(habit: NodePresenceHabit, stats: PresenceStats): String = listOfNotNull(
    if (stats.byDays) {
        tr("%1\$s z %2\$s dni", habit.daysHeard, stats.listenedDays)
    } else {
        tr("%1\$s z %2\$s godzin", habit.hoursHeard, stats.listenedHours)
    },
    tr("zwykle: %1\$s", partOfDayNames()[habit.usualPart]),
    habit.stayHours?.let { tr("jest ok. %1\$s", formatHours(it)) },
    habit.awayHours?.let { tr("znika na ok. %1\$s", formatHours(it)) },
)
    .joinToString(" · ")

@Composable
private fun HabitList(title: String, habits: List<NodePresenceHabit>, stats: PresenceStats, names: Map<Int, String>) {
    if (habits.isEmpty()) return
    Text(title, style = MaterialTheme.typography.labelLarge)
    habits.forEach { habit ->
        Column {
            Text(text = names[habit.nodeNum] ?: "?", style = MaterialTheme.typography.bodyMedium)
            Note(habitText(habit, stats))
        }
    }
}

/** Who was around in the chosen period. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun PresenceSection(stats: PresenceStats?, names: Map<Int, String>) {
    SummarySection(
        title = tr("Urządzenia w okresie"),
        icon = MeshtasticIcons.Nodes,
        action = {
            InfoButton(
                title = Res.string.presence_info_title,
                Res.string.presence_info_body,
                tint = MaterialTheme.colorScheme.primary,
            )
        },
    ) {
        if (stats == null) {
            SectionLoading()
            return@SummarySection
        }
        if (stats.listenedHours == 0) {
            Note(tr("Za mało danych z tego okresu."))
            return@SummarySection
        }
        stats.firstHourMillis?.let {
            Note(tr("Nasłuch: %1\$s godz., od %2\$s", stats.listenedHours, trafficDate(it)))
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Figure(tr("Słyszane urządzenia"), "${stats.heard}")
            Figure(tr("Nowe"), stats.arrived?.toString() ?: "—")
            Figure(tr("Zniknęły"), stats.gone?.toString() ?: "—")
            Figure(tr("Średnio dziennie"), stats.averagePerDay?.let(::formatCount) ?: "—")
        }
        if (stats.arrived == null) Note(tr("Za krótka historia, żeby wskazać nowe i te, które zniknęły."))
        if (!stats.enough) {
            Note(tr("Za mało danych z tego okresu."))
            return@SummarySection
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Figure(tr("Stali bywalcy"), "${stats.regularCount}")
            Figure(tr("Co jakiś czas"), "${stats.occasionalCount}")
            Figure(tr("Tylko na chwilę"), "${stats.visitorCount}")
        }
        stats.stayHours?.let { Text(tr("Zwykle są przez ok. %1\$s", formatHours(it))) }
        stats.awayHours?.let { Text(tr("Zwykle znikają na ok. %1\$s", formatHours(it))) }
        stats.busiestDay?.let { Text(tr("Najwięcej urządzeń: %1\$s (%2\$s)", it, stats.busiestDayCount)) }
        HabitList(tr("Stali bywalcy"), stats.regulars, stats, names)
        HabitList(tr("Tylko na chwilę"), stats.visitors, stats, names)
        if (stats.byWeekday.isNotEmpty()) {
            Text(tr("Urządzenia według dnia tygodnia"), style = MaterialTheme.typography.labelLarge)
            val days = weekdayNames()
            BarList(
                bars =
                stats.byWeekday.mapIndexedNotNull { index, count ->
                    count?.let { ReportBar(days[index], it, formatCount(it)) }
                },
                color = MaterialTheme.colorScheme.primary,
                ranked = false,
            )
        }
        Text(tr("Urządzenia według godziny"), style = MaterialTheme.typography.labelLarge)
        HourBars(stats.byHour, ::formatCount)
        Note(tr("Średnie z dostępnych odczytów, w przybliżeniu."))
    }
}
