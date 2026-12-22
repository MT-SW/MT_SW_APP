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
@file:Suppress("MagicNumber")

package org.meshtastic.feature.widget

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.text.format.DateUtils
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.LocalSize
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.lazy.LazyColumn
import androidx.glance.appwidget.lazy.items
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import co.touchlab.kermit.Logger
import org.meshtastic.app.R
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.navigation.DEEP_LINK_BASE_URI
import org.meshtastic.core.service.stats.ExtraWidgetsData
import org.meshtastic.core.service.stats.WidgetHop
import org.meshtastic.core.service.stats.WidgetMapNode
import org.meshtastic.core.service.stats.WidgetMessage
import org.meshtastic.core.service.stats.WidgetRoute
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

private const val PADDING_DP = 8
private const val HEADER_DP = 28
private const val MAP_MAX_PX = 600
private const val MIN_RANGE_M = 100.0
private const val DOT_DP = 4f
private const val LABEL_SP = 10f
private const val MAP_EDGE = 0.86f
private const val METERS_IN_KM = 1000
private val MUTED = Color(0xFF8A8A8A)

/** The common frame of the three widgets: surface, header with the MT_SW mark, tap opens [path] in the app. */
abstract class ExtraWidget(private val titleRes: Int, private val path: String) : GlanceAppWidget() {
    override val sizeMode: SizeMode = SizeMode.Exact

    private val stateProvider by lazy { graphAccessor<FeatureWidgetMainMtswAccessors>().extraWidgetsStateProvider }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            val data by stateProvider.state.collectAsState()
            val here = LocalContext.current
            WidgetResourceEnvironment {
                MeshtasticWidgetTheme {
                    val open =
                        Intent(Intent.ACTION_VIEW, "$DEEP_LINK_BASE_URI$path".toUri()).setPackage(here.packageName)
                    Column(
                        modifier =
                        GlanceModifier.fillMaxSize()
                            .roundedBackground(GlanceTheme.colors.widgetBackground, WidgetCorner.Root)
                            .padding(PADDING_DP.dp)
                            .clickable(actionStartActivity(open)),
                    ) {
                        WidgetHeader(title = here.getString(titleRes), compact = true)
                        data?.let { Body(it) }
                    }
                }
            }
        }
    }

    override fun onCompositionError(context: Context, glanceId: GlanceId, appWidgetId: Int, throwable: Throwable) {
        Logger.e(throwable) { "${this::class.simpleName} composition failed; rendering error UI" }
        AppWidgetManager.getInstance(context).updateAppWidget(appWidgetId, compositionErrorViews(context))
    }

    @Composable protected abstract fun Body(data: ExtraWidgetsData)
}

@Composable
private fun Empty(textRes: Int) {
    Text(
        text = LocalContext.current.getString(textRes),
        style = TextStyle(color = GlanceTheme.colors.onSurfaceVariant, fontSize = 12.sp),
    )
}

private fun time(context: Context, millis: Long): String =
    DateUtils.formatDateTime(context, millis, DateUtils.FORMAT_SHOW_TIME)

class MessagesWidget : ExtraWidget(R.string.widget_messages_label, "/messages") {
    @Composable
    override fun Body(data: ExtraWidgetsData) {
        if (data.messages.isEmpty()) {
            Empty(R.string.widget_messages_empty)
            return
        }
        LazyColumn(modifier = GlanceModifier.fillMaxSize()) { items(data.messages) { MessageRow(it) } }
    }

    @Composable
    private fun MessageRow(message: WidgetMessage) {
        val context = LocalContext.current
        Column(modifier = GlanceModifier.fillMaxWidth().padding(vertical = 2.dp)) {
            Row(modifier = GlanceModifier.fillMaxWidth()) {
                Text(
                    text = if (message.unread > 0) "${message.title} (${message.unread})" else message.title,
                    maxLines = 1,
                    style =
                    TextStyle(
                        color = GlanceTheme.colors.onSurface,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                    ),
                    modifier = GlanceModifier.defaultWeight(),
                )
                Text(
                    text = time(context, message.timeMillis),
                    style = TextStyle(color = GlanceTheme.colors.onSurfaceVariant, fontSize = 11.sp),
                )
            }
            Text(
                text = message.text,
                maxLines = 2,
                style = TextStyle(color = GlanceTheme.colors.onSurfaceVariant, fontSize = 12.sp),
            )
        }
    }
}

class TracerouteWidget : ExtraWidget(R.string.widget_traceroute_label, "/nodes") {
    @Composable
    override fun Body(data: ExtraWidgetsData) {
        val route = data.route
        if (route == null) {
            Empty(R.string.widget_traceroute_empty)
            return
        }
        LazyColumn(modifier = GlanceModifier.fillMaxSize()) { items(lines(route)) { HopRow(it) } }
    }

    /** The way there, then the way back under its own caption (a null hop). */
    private fun lines(route: WidgetRoute): List<WidgetHop?> =
        if (route.back.isEmpty()) route.towards else route.towards + listOf(null) + route.back

    @Composable
    private fun HopRow(hop: WidgetHop?) {
        if (hop == null) {
            Empty(R.string.widget_traceroute_back)
            return
        }
        Row(
            modifier = GlanceModifier.fillMaxWidth().padding(vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            NodeChip(hop.name, hop.color, hop.textColor)
            hop.snr?.let {
                Spacer(GlanceModifier.width(8.dp))
                Text("$it dB", style = TextStyle(color = GlanceTheme.colors.onSurfaceVariant, fontSize = 11.sp))
            }
        }
    }
}

class NodeMapWidget : ExtraWidget(R.string.widget_node_map_label, "/map") {
    @Composable
    override fun Body(data: ExtraWidgetsData) {
        if (data.nodes.isEmpty()) {
            Empty(R.string.widget_node_map_empty)
            return
        }
        val size = LocalSize.current
        val density = LocalContext.current.resources.displayMetrics.density
        val width = ((size.width.value - 2 * PADDING_DP) * density).toInt()
        val height = ((size.height.value - 2 * PADDING_DP - HEADER_DP) * density).toInt()
        if (width <= 0 || height <= 0) return
        Image(
            provider = ImageProvider(drawNodes(data.ourName, data.nodes, width, height, density)),
            contentDescription = LocalContext.current.getString(R.string.widget_node_map_label),
            contentScale = ContentScale.Fit,
            modifier = GlanceModifier.fillMaxSize(),
        )
    }
}

/** Our node in the middle, the others around it, north at the top, with a ring that says how far its edge is. */
private fun drawNodes(ourName: String, nodes: List<WidgetMapNode>, width: Int, height: Int, density: Float): Bitmap {
    // A widget update is limited in size, so the picture is never larger than this.
    val scale = min(1f, MAP_MAX_PX.toFloat() / max(width, height))
    val w = (width * scale).toInt().coerceAtLeast(1)
    val h = (height * scale).toInt().coerceAtLeast(1)
    val px = density * scale
    val bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val cx = w / 2f
    val cy = h / 2f
    val radius = min(cx, cy) * MAP_EDGE
    val range = max(MIN_RANGE_M, nodes.maxOf { max(abs(it.eastMeters), abs(it.northMeters)) })
    val perMeter = (radius / range).toFloat()
    val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textSize = LABEL_SP * px }
    paint.color = MUTED.toArgb()
    paint.style = Paint.Style.STROKE
    paint.strokeWidth = px
    canvas.drawCircle(cx, cy, radius, paint)
    canvas.drawCircle(cx, cy, radius / 2, paint)
    paint.style = Paint.Style.FILL
    val label =
        if (range >= METERS_IN_KM) {
            "${(range / METERS_IN_KM * 10).roundToInt() / 10.0} km"
        } else {
            "${range.roundToInt()} m"
        }
    canvas.drawText(label, 0f, h - 2 * px, paint)
    paint.textAlign = Paint.Align.CENTER
    for (node in nodes.asReversed()) {
        val x = cx + (node.eastMeters * perMeter).toFloat()
        val y = cy - (node.northMeters * perMeter).toFloat()
        paint.color = node.color
        canvas.drawCircle(x, y, DOT_DP * px, paint)
        paint.color = MUTED.toArgb()
        canvas.drawText(node.name, x, y - DOT_DP * px - px, paint)
    }
    paint.color = MUTED.toArgb()
    canvas.drawCircle(cx, cy, (DOT_DP + 2) * px, paint)
    canvas.drawText(ourName, cx, cy + (DOT_DP + 2 + LABEL_SP) * px, paint)
    return bitmap
}

class MessagesWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = MessagesWidget()
}

class TracerouteWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = TracerouteWidget()
}

class NodeMapWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = NodeMapWidget()
}
