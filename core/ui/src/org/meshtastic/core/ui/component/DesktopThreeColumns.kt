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
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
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
import org.meshtastic.core.model.UiOptions
import kotlin.math.roundToInt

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

@Composable
private fun Columns(
    columns: List<NavEntry<NavKey>>,
    layout: ColumnsLayout,
    widths: ThreeColumnWidths,
    movables: MovableEntries,
) {
    val density = LocalDensity.current
    var totalPx by remember { mutableIntStateOf(0) }
    // A change of the screens in the columns is animated: the ones that stay glide to their new place, a new one comes
    // in and one that is closed or replaced goes out, instead of everything jumping at once.
    val motionScale = rememberMotionScale(UiOptions.PAGE_MOTION_SCALE)
    val motion = remember { ColumnMotion() }
    motion.update(
        columns.map { entry ->
            // A screen already gone from the stack (another tab is coming in) keeps the content it had: building it
            // again while it goes out showed as a jerk.
            val content = movables.contents[entry.contentKey] ?: motion.contentOf(entry.contentKey)
            ColumnContent(entry.contentKey, content ?: { entry.Content() })
        },
        animate = motionScale > 0f,
    )
    val change = motion.generation
    val progress = remember(change) { Animatable(if (change == 0) 1f else 0f) }
    var finished by remember { mutableIntStateOf(0) }
    LaunchedEffect(change) {
        if (progress.value < 1f) {
            Logger.d { "Columns: screens change, ${motion.leaving.size} going out" }
            // Built first, then moved: the slow first frames would otherwise eat the start.
            withFrameNanos {}
            withFrameNanos {}
            progress.animateTo(1f, tween((COLUMN_CHANGE_MS * motionScale).roundToInt(), easing = ColumnEase))
        }
        finished = change
    }
    // A screen that was closed stays composed (the same instance) until it has gone out of sight.
    val leaving = if (finished == change) emptyList() else motion.leaving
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
        // Its own background: beside a list alone the rest is empty, and a screen fading in over the map would let the map
        // show through there until the very end of the transition.
        modifier =
        Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .clipToBounds()
            .onSizeChanged { totalPx = it.width },
        content = {
            (motion.current + leaving).forEachIndexed { index, column ->
                key(column.key) {
                    val gone = index >= columns.size
                    Box(Modifier.fillMaxHeight().then(if (gone) Modifier.noTouches() else Modifier)) {
                        column.content()
                    }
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
        val columnWidths = columnWidthsFor(layout, widths, width.coerceAtLeast(0), minPanePx, columns.first())
        val targets = ArrayList<ColumnPlace>(columnWidths.size)
        var right = 0
        columnWidths.forEach { w ->
            targets += ColumnPlace(right, w)
            right += w
        }
        val p = progress.value.coerceIn(0f, 1f)
        val swapPx = with(density) { COLUMN_SWAP_SHIFT_DP.dp.roundToPx() }
        val keys = columns.map { it.contentKey }
        val places = motion.places(keys, targets, leaving, p, width, swapPx)
        fun place(index: Int) = places[index]
        val placeables = measurables.mapIndexed { index, measurable ->
            val w = if (index < places.size) place(index).width else handlePx
            measurable.measure(Constraints(minWidth = w, maxWidth = w, minHeight = height, maxHeight = height))
        }
        layout(width, height) {
            // The ones going out first (underneath), then the columns, then the handles on top of everything.
            val order = (keys.size until places.size) + keys.indices
            order.forEach { index ->
                val at = place(index)
                if (at.alpha >= 1f) {
                    placeables[index].placeRelative(at.x, at.y)
                } else {
                    placeables[index].placeRelativeWithLayer(at.x, at.y) { alpha = at.alpha }
                }
            }
            placeables.drop(places.size).forEachIndexed { index, handle ->
                handle.placeRelative(targets[index + 1].x - handlePx / 2, 0)
            }
        }
    }
}

/** A closed screen that is still going out must not take touches. */
private fun Modifier.noTouches(): Modifier = pointerInput(Unit) {
    awaitPointerEventScope {
        while (true) awaitPointerEvent(PointerEventPass.Initial).changes.forEach { it.consume() }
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

/** How long a change of the columns takes at scale 1 (the screen-transition slider multiplies it), as between tabs. */
private const val COLUMN_CHANGE_MS = 300

/** How far a screen that replaces another one rises into its place. */
private const val COLUMN_SWAP_SHIFT_DP = 20

/** The part of a change in which the replaced screen fades out, before the new one appears. */
private const val SWAP_OUT_SHARE = 0.4f

private val ColumnEase = CubicBezierEasing(0.3f, 0f, 0.2f, 1f)

private class ColumnContent(val key: Any, val content: @Composable () -> Unit)

private class ColumnPlace(val x: Int, val width: Int, val alpha: Float = 1f, val y: Int = 0)

/** Remembers which screens were in the columns and where, so a change can be animated from there. */
private class ColumnMotion {
    var current: List<ColumnContent> = emptyList()
        private set

    /** The screens closed by the last change, still shown while they go out. */
    var leaving: List<ColumnContent> = emptyList()
        private set

    /** Grows with every change of the screens; 0 before the first one. */
    var generation = 0
        private set

    private var from: Map<Any, ColumnPlace> = emptyMap()
    private var oldKeys: List<Any> = emptyList()
    private var drawn: Map<Any, ColumnPlace> = emptyMap()

    fun contentOf(key: Any) = current.firstOrNull { it.key == key }?.content

    fun update(columns: List<ColumnContent>, animate: Boolean) {
        val keys = columns.map { it.key }
        if (keys != current.map { it.key }) {
            if (current.isNotEmpty() && animate) {
                oldKeys = current.map { it.key }
                from = drawn
                leaving = current.filter { it.key !in keys }
                generation++
            } else {
                leaving = emptyList()
            }
        }
        current = columns
    }

    /** Where the columns (first) and the screens going out (after them) are at progress [p]. */
    fun places(
        keys: List<Any>,
        targets: List<ColumnPlace>,
        gone: List<ColumnContent>,
        p: Float,
        total: Int,
        swapPx: Int,
    ): List<ColumnPlace> {
        fun between(a: Int, b: Int) = a + ((b - a) * p).roundToInt()
        fun phase(value: Float, start: Float, end: Float) = ((value - start) / (end - start)).coerceIn(0f, 1f)
        // Whether a screen that stays moves or changes its width: then a new or closed one travels with it.
        val moves =
            keys.indices.any { i ->
                val old = from[keys[i]]
                old != null && (old.x != targets[i].x || old.width != targets[i].width)
            }
        val result =
            keys.indices.mapTo(ArrayList()) { i ->
                val to = targets[i]
                val old = from[keys[i]]
                val replaces = i < oldKeys.size && oldKeys[i] !in keys
                when {
                    p >= 1f || generation == 0 -> to

                    old != null -> ColumnPlace(between(old.x, to.x), between(old.width, to.width))

                    // A list that comes back returns from the left, another screen arrives from the right edge.
                    moves && i == 0 -> ColumnPlace(between(-to.width, to.x), to.width, p)

                    moves && !replaces -> ColumnPlace(between(total, to.x), to.width, p)

                    // Another screen in the same place: the old one goes first, the new one then rises into view.
                    else -> {
                        val shown = if (replaces) phase(p, SWAP_OUT_SHARE, 1f) else p
                        ColumnPlace(to.x, to.width, shown, ((1f - shown) * swapPx).roundToInt())
                    }
                }
            }
        gone.forEach { column ->
            val old = from[column.key] ?: ColumnPlace(total, 0)
            val wasFirst = oldKeys.firstOrNull() == column.key
            val place =
                when {
                    moves && wasFirst -> ColumnPlace(between(old.x, -old.width), old.width, 1f - p)
                    moves -> ColumnPlace(between(old.x, total), old.width, 1f - p)
                    else -> ColumnPlace(old.x, old.width, 1f - phase(p, 0f, SWAP_OUT_SHARE))
                }
            result += place
        }
        drawn = (keys + gone.map { it.key }).zip(result).toMap()
        return result
    }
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
