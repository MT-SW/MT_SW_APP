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
@file:OptIn(ExperimentalMaterial3AdaptiveApi::class)
@file:Suppress("LongMethod", "ReturnCount", "UnusedPrivateProperty")

package org.meshtastic.core.ui.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.VerticalDragHandle
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.movableContentOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope
import co.touchlab.kermit.Logger
import kotlin.math.roundToInt
import org.meshtastic.core.model.UiOptions

/**
 * Which column a screen takes in the list / detail / extra layout. The library's own layout draws its width slider only
 * between two columns, so on a wide desktop window (three columns) [DesktopThreeColumnSceneStrategy] lays the columns
 * out itself and needs to know the role of each screen. The library's own metadata is added too, so everywhere else the
 * screens behave exactly as before.
 */
object MeshtasticPanes {
    private const val ROLE_KEY = "org.meshtastic.pane.role"
    private const val LIST = "list"
    private const val DETAIL = "detail"
    private const val EXTRA = "extra"
    private const val NARROW_LIST_KEY = "org.meshtastic.pane.narrowList"

    /**
     * A list column. With [narrow] the list takes a smaller share of the window than usual: the conversations list
     * needs little room, so the messages beside it get more (desktop and tablet).
     */
    fun list(narrow: Boolean = false): Map<String, Any> =
        ListDetailSceneStrategy.listPane() + (ROLE_KEY to LIST) + (NARROW_LIST_KEY to narrow)

    internal fun isNarrowList(entry: NavEntry<*>) = entry.metadata[NARROW_LIST_KEY] == true

    fun detail(): Map<String, Any> = ListDetailSceneStrategy.detailPane() + (ROLE_KEY to DETAIL)

    fun extra(): Map<String, Any> = ListDetailSceneStrategy.extraPane() + (ROLE_KEY to EXTRA)

    internal fun roleOf(entry: NavEntry<*>): String? = entry.metadata[ROLE_KEY] as? String

    internal fun isList(entry: NavEntry<*>) = roleOf(entry) == LIST

    internal fun isDetail(entry: NavEntry<*>) = roleOf(entry) == DETAIL

    internal fun isExtra(entry: NavEntry<*>) = roleOf(entry) == EXTRA
}

/** The widths of the three columns, as shares of the window width; they live as long as the navigation host. */
internal class ThreeColumnWidths {
    var listShare by mutableFloatStateOf(DEFAULT_LIST_SHARE)
    var extraShare by mutableFloatStateOf(DEFAULT_EXTRA_SHARE)

    /** Share of the list in the two-column list / detail layout. */
    var listDetailShare by mutableFloatStateOf(DEFAULT_LIST_DETAIL_SHARE)

    /** Share of the conversations list in the two-column list / messages layout (the messages get the rest). */
    var chatListDetailShare by mutableFloatStateOf(CHAT_LIST_SHARE)

    /** Share of the extra screen in the two-column detail / extra layout. */
    var detailExtraShare by mutableFloatStateOf(DEFAULT_DETAIL_EXTRA_SHARE)

    /** Moves the divider between the list and the detail by [deltaDp] (the detail gets the rest). */
    fun moveListDivider(deltaDp: Float, totalDp: Float) {
        if (totalDp <= 0f) return
        val max = 1f - extraShare - MIN_DETAIL_DP / totalDp
        listShare = (listShare + deltaDp / totalDp).coerceIn(MIN_PANE_DP / totalDp, maxOf(MIN_PANE_DP / totalDp, max))
    }

    /** Moves the divider between the detail and the extra column by [deltaDp]. */
    fun moveExtraDivider(deltaDp: Float, totalDp: Float) {
        if (totalDp <= 0f) return
        val max = 1f - listShare - MIN_DETAIL_DP / totalDp
        extraShare = (extraShare - deltaDp / totalDp).coerceIn(MIN_PANE_DP / totalDp, maxOf(MIN_PANE_DP / totalDp, max))
    }

    companion object {
        const val DEFAULT_LIST_SHARE = 0.24f
        const val DEFAULT_EXTRA_SHARE = 0.30f
        const val DEFAULT_LIST_DETAIL_SHARE = 0.5f

        /** The conversations list is narrow so the messages beside it are wide; also used by the tablet layout. */
        const val CHAT_LIST_SHARE = 0.36f

        /**
         * The width the side bar used to take: the conversations list gets it now that the bar floats at the bottom.
         */
        const val CHAT_LIST_EXTRA_DP = 80f

        /**
         * The share of the conversations list for a window [windowWidthDp] wide: the usual one plus the old side bar.
         */
        fun chatListShare(windowWidthDp: Float): Float = if (windowWidthDp > 0f) {
            (CHAT_LIST_SHARE + CHAT_LIST_EXTRA_DP / windowWidthDp).coerceAtMost(MAX_CHAT_LIST_SHARE)
        } else {
            CHAT_LIST_SHARE
        }

        private const val MAX_CHAT_LIST_SHARE = 0.5f
        const val DEFAULT_DETAIL_EXTRA_SHARE = 0.5f
        const val MIN_PANE_DP = 220f
        const val MIN_DETAIL_DP = 320f
    }
}

/** Which of the desktop layouts a scene uses. */
private enum class ColumnsLayout {
    /** The list alone: the same screen instance then stays when a detail opens beside it, so it is not reloaded. */
    SINGLE,
    LIST_DETAIL,
    DETAIL_EXTRA,
    THREE,
}

/** How many columns the desktop layout draws when a screen is open over the node's details. */
internal enum class ColumnMode {
    /** The library's own layout. */
    OFF,

    /** The list slides away when an extra screen is open: detail and extra screen share the window. */
    TWO,

    /** List, detail and extra screen. */
    THREE,
}

/**
 * Keeps each screen's content movable: when the layout changes (a screen opens beside the details) the details keep
 * their state, including a running map, instead of being built again in the new layout.
 */
internal class MovableEntries {
    var contents: Map<Any, @Composable () -> Unit> = emptyMap()
}

private class MovableSlot(first: NavEntry<NavKey>) {
    var entry by mutableStateOf(first)
    val content: @Composable () -> Unit = movableContentOf { entry.Content() }
}

@Composable
internal fun rememberMovableEntries(entries: List<NavEntry<NavKey>>): MovableEntries {
    val holder = remember { MovableEntries() }
    val contents = HashMap<Any, @Composable () -> Unit>()
    entries.forEach { entry ->
        val slot = key(entry.contentKey) { remember { MovableSlot(entry) } }
        if (slot.entry !== entry) slot.entry = entry
        contents[entry.contentKey] = slot.content
    }
    holder.contents = contents
    return holder
}

/**
 * Two or three columns for the desktop app, with draggable dividers: list and detail; detail and extra screen (the list
 * slides away in a narrower window); or list, detail and extra screen in a wide one. Everything else (also when [mode]
 * is [ColumnMode.OFF]) is left to the library's layout.
 */
internal class DesktopThreeColumnSceneStrategy(
    private val widths: ThreeColumnWidths,
    private val mode: ColumnMode,
    private val movables: MovableEntries,
) : SceneStrategy<NavKey> {

    // The scene key stays the same while one list (and the details opened from it) is on screen, so the list is not
    // composed twice and not reloaded when a detail opens or closes. Another list (a tab switch) gets a new key, so
    // the page transition between the two still plays.
    private var sceneKey: Any = Unit
    private var lastList: Any? = null

    private fun keyFor(list: NavEntry<NavKey>): Any {
        val listKey = list.contentKey
        if (lastList != null && lastList != listKey) sceneKey = listKey
        lastList = listKey
        return sceneKey
    }

    override fun SceneStrategyScope<NavKey>.calculateScene(entries: List<NavEntry<NavKey>>): Scene<NavKey>? {
        if (mode == ColumnMode.OFF) return null
        val last = entries.lastOrNull() ?: return null
        val previous = entries.dropLast(1)
        if (MeshtasticPanes.isExtra(last)) {
            val detail = previous.lastOrNull { MeshtasticPanes.isDetail(it) } ?: return null
            val list = entries.take(entries.indexOf(detail)).lastOrNull { MeshtasticPanes.isList(it) } ?: return null
            return if (mode == ColumnMode.THREE) {
                ColumnsScene(listOf(list, detail, last), ColumnsLayout.THREE, previous, widths, movables, keyFor(list))
            } else {
                ColumnsScene(listOf(detail, last), ColumnsLayout.DETAIL_EXTRA, previous, widths, movables, keyFor(list))
            }
        }
        if (MeshtasticPanes.isDetail(last)) {
            val list = previous.lastOrNull { MeshtasticPanes.isList(it) } ?: return null
            return ColumnsScene(listOf(list, last), ColumnsLayout.LIST_DETAIL, previous, widths, movables, keyFor(list))
        }
        if (MeshtasticPanes.isList(last)) {
            return ColumnsScene(listOf(last), ColumnsLayout.SINGLE, previous, widths, movables, keyFor(last))
        }
        return null
    }
}

private class ColumnsScene(
    private val columns: List<NavEntry<NavKey>>,
    private val layout: ColumnsLayout,
    override val previousEntries: List<NavEntry<NavKey>>,
    private val widths: ThreeColumnWidths,
    private val movables: MovableEntries,
    override val key: Any,
) : Scene<NavKey> {
    override val entries: List<NavEntry<NavKey>> = columns
    override val content: @Composable () -> Unit = { Columns(columns, layout, widths, movables) }

    override fun equals(other: Any?): Boolean = other is ColumnsScene &&
        other.layout == layout &&
        other.key == key &&
        other.entries == entries &&
        other.previousEntries == previousEntries

    override fun hashCode(): Int = 31 * (31 * entries.hashCode() + previousEntries.hashCode()) + layout.hashCode()
}

/**
 * The way the screens beside the list leave. They cannot be animated after they are gone from the back stack, so
 * whoever closes them all (the button of the open tab pressed again) lets them go out first and closes them then.
 */
internal object ColumnsClosing {
    /** Set by the columns on the screen when they have something to close; runs the animation, then [then]. */
    var closer: (suspend (then: () -> Unit) -> Unit)? = null
}

@Composable
private fun Columns(
    columns: List<NavEntry<NavKey>>,
    layout: ColumnsLayout,
    widths: ThreeColumnWidths,
    movables: MovableEntries,
) {
    val density = LocalDensity.current
    var totalPx by remember { mutableIntStateOf(0) }
    // A screen that opens beside the others slides in and the neighbour gives way smoothly, instead of everything
    // jumping to the new widths at once.
    val motionScale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val reveal = remember { ColumnReveal() }
    reveal.update(columns.map { it.contentKey }, animate = motionScale > 0f)
    val closed = remember { Animatable(0f) }
    DisposableEffect(columns.size, motionScale) {
        val close: suspend (() -> Unit) -> Unit = { then ->
            closed.animateTo(1f, tween((COLUMN_CLOSE_MS * motionScale).roundToInt(), easing = ColumnEase))
            then()
            // Two frames for the new set of columns to take its place before anything is made visible again.
            withFrameNanos {}
            withFrameNanos {}
            closed.snapTo(0f)
        }
        if (columns.size > 1 && motionScale > 0f) ColumnsClosing.closer = close
        onDispose { if (ColumnsClosing.closer === close) ColumnsClosing.closer = null }
    }
    val handlePx = with(density) { HANDLE_WIDTH.roundToPx() }
    val minPanePx = with(density) { ThreeColumnWidths.MIN_PANE_DP.dp.roundToPx() }
    val narrowList =
        (layout == ColumnsLayout.LIST_DETAIL || layout == ColumnsLayout.SINGLE) &&
            MeshtasticPanes.isNarrowList(columns.first())
    // The columns touch each other (the top bars join in the middle); the dividers are only handles drawn over the
    // seam. The usable width in dp, for the dividers' drag maths.
    val usableDp = totalPx.coerceAtLeast(0) / density.density
    // The conversations list beside an open conversation: the floating bar moves under it (see FloatingBarState).
    val bar = LocalFloatingBar.current
    val usablePx = totalPx.coerceAtLeast(0)
    val barSidePx =
        if (narrowList && usablePx > 0) (usablePx * widths.chatListDetailShare).toInt().coerceIn(0, usablePx) else 0
    val barOwner = remember { Any() }
    SideEffect { bar?.setSideWidth(barOwner, barSidePx) }
    DisposableEffect(bar) { onDispose { bar?.clearSideWidth(barOwner) } }
    // A plain Layout, not BoxWithConstraints: that one composes its content late (during layout), and while the window
    // switches between layouts the same screen would then briefly exist in both at once ("Key ... was used multiple
    // times"). A plain Layout composes with the rest of the screen, as the library's does.
    Layout(
        modifier = Modifier.fillMaxSize().clipToBounds().onSizeChanged { totalPx = it.width },
        content = {
            columns.forEach { entry ->
                key(entry.contentKey) {
                    val anim = reveal.animation(entry.contentKey)
                    if (anim != null) {
                        LaunchedEffect(anim) {
                            if (anim.value < 1f) {
                                Logger.d { "Columns: a screen ${reveal.kindName(entry.contentKey)}" }
                                // Built first, then moved: the slow first frame would otherwise eat the start.
                                withFrameNanos {}
                                anim.animateTo(
                                    1f,
                                    tween((COLUMN_REVEAL_MS * motionScale).roundToInt(), easing = ColumnEase),
                                )
                            }
                        }
                    }
                    Box(Modifier.fillMaxHeight()) { movables.contents[entry.contentKey]?.invoke() ?: entry.Content() }
                }
            }
            // The handles come after the columns, so they are drawn over the seam and take the touches there.
            columns.forEachIndexed { index, _ ->
                if (index > 0) {
                    ColumnDivider { deltaPx ->
                        val deltaDp = deltaPx / density.density
                        widths.moveDivider(layout, index, deltaDp, usableDp, narrowList)
                    }
                }
            }
        },
    ) { measurables, constraints ->
        val width = constraints.maxWidth
        val height = constraints.maxHeight
        val usable = width.coerceAtLeast(0)
        val columnWidths = columnWidthsFor(layout, widths, usable, minPanePx, columns.first())
        // A screen that has just opened (kind "width") takes its place gradually: the neighbour is wider for a
        // moment and the new column slides in from the edge. A screen replaced by another one (kind "swap")
        // keeps its place and only fades and slides a little.
        val keys = columns.map { it.contentKey }
        val effective = columnWidths.toMutableList()
        val measureWidths = columnWidths.toMutableList()
        val progress = FloatArray(columnWidths.size) { 1f }
        keys.forEachIndexed { index, key ->
            val anim = reveal.animation(key) ?: return@forEachIndexed
            val p = anim.value.coerceIn(0f, 1f)
            if (p >= 1f || index >= columnWidths.size) return@forEachIndexed
            progress[index] = p
            if (reveal.isWidth(key) && columnWidths.size > 1) {
                val slack = (columnWidths[index] * (1f - p)).toInt()
                effective[index] = columnWidths[index] - slack
                val neighbour = if (index == 0) 1 else index - 1
                effective[neighbour] = effective[neighbour] + slack
                measureWidths[neighbour] = effective[neighbour]
            } else {
                effective[index] = columnWidths[index]
            }
        }
        // Measurables: the columns first, then the handles between them (one fewer than the columns).
        val placeables = measurables.mapIndexed { index, measurable ->
            val w = if (index < measureWidths.size) measureWidths[index] else handlePx
            measurable.measure(Constraints(minWidth = w, maxWidth = w, minHeight = height, maxHeight = height))
        }
        val swapPx = with(density) { COLUMN_SWAP_SHIFT_DP.dp.toPx() }
        layout(width, height) {
            var x = 0
            val seams = ArrayList<Int>()
            // The columns first, the handles after them, so the handles are on top of everything.
            placeables.take(columnWidths.size).forEachIndexed { index, placeable ->
                val p = progress[index]
                val isWidth = reveal.isWidth(keys[index])
                val leaving = if (MeshtasticPanes.isList(columns[index])) 0f else closed.value
                if (leaving > 0f) {
                    placeable.placeRelativeWithLayer(x, 0) {
                        alpha = 1f - leaving
                        translationX = leaving * swapPx * 2
                    }
                } else if (p >= 1f) {
                    placeable.placeRelative(x, 0)
                } else if (isWidth) {
                    val start = if (index == 0) effective[index] - placeable.width else x
                    val fade = COLUMN_FADE_FROM + (1f - COLUMN_FADE_FROM) * p
                    placeable.placeRelativeWithLayer(start, 0) { alpha = fade }
                } else {
                    val shift = (1f - p) * swapPx * (if (index == 0) -1f else 1f)
                    placeable.placeRelativeWithLayer(x, 0) {
                        alpha = p
                        translationX = shift
                    }
                }
                x += effective[index]
                if (index < columnWidths.size - 1) seams += x
            }
            placeables.drop(columnWidths.size).forEachIndexed { index, handle ->
                handle.placeRelative(seams[index] - handlePx / 2, 0)
            }
        }
    }
}

/** Moves the divider [index] of [layout] by [deltaDp]; [usableDp] is the width the columns share. */
private fun ThreeColumnWidths.moveDivider(
    layout: ColumnsLayout,
    index: Int,
    deltaDp: Float,
    usableDp: Float,
    narrowList: Boolean,
) {
    val minShare = if (usableDp > 0f) ThreeColumnWidths.MIN_PANE_DP / usableDp else 0f
    when (layout) {
        ColumnsLayout.THREE ->
            if (index == 1) {
                moveListDivider(deltaDp, usableDp)
            } else {
                moveExtraDivider(deltaDp, usableDp)
            }

        ColumnsLayout.SINGLE -> Unit

        ColumnsLayout.LIST_DETAIL ->
            if (usableDp > 0f) {
                val current = if (narrowList) chatListDetailShare else listDetailShare
                val moved = (current + deltaDp / usableDp).coerceIn(minShare, 1f - minShare)
                if (narrowList) chatListDetailShare = moved else listDetailShare = moved
            }

        ColumnsLayout.DETAIL_EXTRA ->
            if (usableDp > 0f) {
                detailExtraShare = (detailExtraShare - deltaDp / usableDp).coerceIn(minShare, 1f - minShare)
            }
    }
}

/** The width in pixels of each column of [layout] in a window [usable] pixels wide. [first] is the first column. */
private fun columnWidthsFor(
    layout: ColumnsLayout,
    widths: ThreeColumnWidths,
    usable: Int,
    minPanePx: Int,
    first: NavEntry<NavKey>,
): List<Int> {
    val narrowList = MeshtasticPanes.isNarrowList(first)
    val listDetailShare = if (narrowList) widths.chatListDetailShare else widths.listDetailShare
    return when (layout) {
        ColumnsLayout.THREE -> {
            val listW = (usable * widths.listShare).toInt().coerceAtLeast(minPanePx).coerceAtMost(usable)
            val extraW =
                (usable * widths.extraShare)
                    .toInt()
                    .coerceAtLeast(minPanePx)
                    .coerceAtMost((usable - listW).coerceAtLeast(0))
            listOf(listW, (usable - listW - extraW).coerceAtLeast(0), extraW)
        }

        // The list keeps the width it has beside a detail; the rest stays empty, as in the library's layout.
        ColumnsLayout.SINGLE -> listOf((usable * listDetailShare).toInt().coerceIn(0, usable))

        ColumnsLayout.LIST_DETAIL -> {
            val listW = (usable * listDetailShare).toInt().coerceIn(0, usable)
            listOf(listW, usable - listW)
        }

        ColumnsLayout.DETAIL_EXTRA -> {
            val extraW = (usable * widths.detailExtraShare).toInt().coerceIn(0, usable)
            listOf(usable - extraW, extraW)
        }
    }
}

/** How long a screen takes to open beside the others at scale 1 (the screen-transition slider multiplies it). */
private const val COLUMN_REVEAL_MS = 440

/** How far a screen replaced by another one slides. */
private const val COLUMN_SWAP_SHIFT_DP = 48

private const val COLUMN_CLOSE_MS = 260

private const val COLUMN_FADE_FROM = 0f

private val ColumnEase = CubicBezierEasing(0.3f, 0f, 0.2f, 1f)

/**
 * Which columns have just appeared, and how far each one is on its way in. A column that arrives while the number of
 * columns grows is a "width" opening; one that arrives while the number stays the same replaces another ("swap").
 */
private class ColumnReveal {
    private val animations = HashMap<Any, Animatable<Float, AnimationVector1D>>()
    private val widthKind = HashSet<Any>()
    private var known: Set<Any>? = null
    private var count = 0

    fun update(keys: List<Any>, animate: Boolean) {
        val before = known
        if (before != null && animate) {
            // Only a third screen makes the others give way; a detail beside a lone list just slides in.
            val grows = keys.size > count && count > 1
            keys.forEach { key ->
                if (key !in before && key !in animations) {
                    animations[key] = Animatable(0f)
                    if (grows) widthKind += key
                }
            }
        }
        val now = keys.toSet()
        known = now
        count = keys.size
        animations.keys.retainAll(now)
        widthKind.retainAll(now)
    }

    fun animation(key: Any) = animations[key]

    fun isWidth(key: Any) = key in widthKind

    fun kindName(key: Any) = if (isWidth(key)) "slides in" else "replaces the previous one"
}

/** The width of the handle over the seam between two columns; the columns themselves touch. */
private val HANDLE_WIDTH: Dp = 24.dp

/** A draggable divider between two columns; [onDrag] gets the horizontal movement in pixels. */
@Composable
private fun ColumnDivider(onDrag: (Float) -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier =
        Modifier.width(HANDLE_WIDTH)
            .fillMaxHeight()
            .draggable(
                state = rememberDraggableState { delta -> onDrag(delta) },
                orientation = Orientation.Horizontal,
                interactionSource = interactionSource,
            ),
        contentAlignment = Alignment.Center,
    ) {
        VerticalDragHandle(interactionSource = interactionSource)
    }
}
