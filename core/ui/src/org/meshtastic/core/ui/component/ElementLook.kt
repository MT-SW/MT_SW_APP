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
@file:Suppress(
    "CompositionLocalAllowlist",
    "ContentSlotReused",
    "MagicNumber",
    "MissingReadOnlyComposable",
    "TooManyFunctions",
)

package org.meshtastic.core.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.CacheDrawScope
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.inset
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import co.touchlab.kermit.Logger
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazePerformanceMode
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.blur.HazeBlurStyle
import dev.chrisbanes.haze.blur.HazeColorEffect
import dev.chrisbanes.haze.blur.hazeBlur
import org.meshtastic.core.model.ElementLook
import org.meshtastic.core.model.ElementStyle
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.ui.theme.rememberUiOptions
import kotlin.math.ceil

private const val PERCENT = 100f
private const val MIN_ALPHA = 0.12f
private const val GLASS_TINT_SHARE = 0.85f
private const val DEPTH_SHADOW_BASE_DP = 2f
private const val DEPTH_SHADOW_RANGE_DP = 10f
private const val LIGHT_TOP_ALPHA = 0.18f
private const val SHADE_BOTTOM_ALPHA = 0.08f
private const val RIM_TOP_ALPHA = 0.5f
private const val RIM_BOTTOM_ALPHA = 0.06f
private const val FLAT_SHADOW_DP = 14f
private const val GLASS_FALLBACK_MIN_ALPHA = 0.88f

/** The least density of the toolbars lying on the map: they stay clearly more see-through than other glass. */
const val MAP_GLASS_MIN_ALPHA = 0.6f
private const val READABLE_LUMINANCE = 0.5f
private val READABLE_DARK = Color(0xFF1B1B1F)
private const val GLASS_TINT_LIGHT = 1
private const val GLASS_TINT_DARK = 2
private const val GLASS_TINT_ACCENT = 3
private const val GLASS_TINT_MIX = 0.6f

/** The share of the element's own colour that is left when [strength] percent of it is made see-through. */
private fun seeThroughAlpha(strength: Int): Float = (1f - strength / PERCENT).coerceIn(MIN_ALPHA, 1f)

/**
 * Draws this element with [ElementLook.DEPTH] when the person chose it for the group named [group] (one of the
 * `UiOptions.GROUP_` names): a soft shadow, light along the upper edge, a little shade below and a thin bright rim.
 * Every other look leaves the element exactly as it is.
 */
@Composable
fun Modifier.elementLook(
    group: String,
    shape: Shape = RoundedCornerShape(12.dp),
    /** MT_SW: below 1 for a small element (a mini plate), so that its shadow keeps in proportion with its size. */
    shadowScale: Float = 1f,
): Modifier {
    val options = rememberUiOptions()
    val style = options.element(group)
    return when (style.look) {
        ElementLook.DEPTH -> depthLook((style.strength * shadowScale).toInt(), shape, options.rimDp(), isDarkSurface())

        // MT_SW: glass casts a soft shadow of its own ("Shadow under glass"); on a dark theme a black shadow cannot
        // be seen, so there it is a soft light glow that lifts the element off the background.
        ElementLook.GLASS ->
            when (group) {
                in CARD_GROUPS -> cardShadow(options.glassShadowDp() * shadowScale, shape, isDarkSurface())

                UiOptions.GROUP_BUBBLES,
                UiOptions.GROUP_INPUT,
                UiOptions.GROUP_SEARCH,
                ->
                    cardShadow(options.glassShadowDp() * shadowScale * BUBBLE_SHADOW_SHARE, shape, isDarkSurface())

                else -> softShadow(options.glassShadowDp() * shadowScale, shape, isDarkSurface())
            }

        // The cards are see-through ("transparent") by default, and glass-looking as well: they cast the same shadow.
        // The message bubbles cast a lighter one.
        ElementLook.TRANSPARENT ->
            when (group) {
                in CARD_GROUPS -> cardShadow(options.glassShadowDp() * shadowScale, shape, isDarkSurface())

                UiOptions.GROUP_BUBBLES,
                UiOptions.GROUP_INPUT,
                ->
                    cardShadow(options.glassShadowDp() * shadowScale * BUBBLE_SHADOW_SHARE, shape, isDarkSurface())

                // MT_SW: pop-up windows cast a shadow like the cards do.
                UiOptions.GROUP_DIALOGS -> cardShadow(options.glassShadowDp() * shadowScale, shape, isDarkSurface())

                else -> this
            }

        else -> this
    }
}

/** The shadow of the search field: the same one the message box has (a light glow on a dark theme). */
@Composable
internal fun Modifier.searchShadow(shape: Shape): Modifier =
    cardShadow(rememberUiOptions().glassShadowDp() * BUBBLE_SHADOW_SHARE, shape, isDarkSurface())

/** The shadow under the one main action of a screen, the same as the cards cast. */
@Composable
fun Modifier.mainActionShadow(shape: Shape): Modifier =
    cardShadow(rememberUiOptions().glassShadowDp(), shape, isDarkSurface())

/** The shadow of small choice buttons: a part of the card shadow, which is far too big for their size. */
@Composable
fun Modifier.smallActionShadow(shape: Shape): Modifier =
    cardShadow(rememberUiOptions().glassShadowDp() * SMALL_SHADOW_SHARE, shape, isDarkSurface())

/** Whether the current theme is dark, judged by its surface colour. */
@Composable
internal fun isDarkSurface(): Boolean =
    (LocalWindowSurface.current ?: MaterialTheme.colorScheme.surface).luminance() < READABLE_LUMINANCE

/** How much stronger the sheen of glass is drawn: a dark theme needs more of it to show any depth. */
@Composable internal fun glassSheenBoost(): Float = if (isDarkSurface()) DARK_SHEEN_BOOST else LIGHT_SHEEN_BOOST

private const val DARK_SHEEN_BOOST = 1.8f
private const val LIGHT_SHEEN_BOOST = 1.3f
private const val DARK_GLOW_REACH = 2.3f

/** The groups of cards: they cast the stronger hand-drawn [cardShadow]. */
internal val CARD_GROUPS =
    setOf(
        UiOptions.GROUP_CARDS,
        UiOptions.GROUP_DETAILS,
        UiOptions.GROUP_SETTINGS,
        UiOptions.GROUP_HEALTH,
        UiOptions.GROUP_ASSISTANT,
    )

/** A soft shadow of [dp] under [shape]: black on a light theme, a light glow on a dark one. No shadow for 0. */
internal fun Modifier.softShadow(dp: Float, shape: Shape, dark: Boolean): Modifier = when {
    dp <= 0f -> this

    // A black shadow cannot be seen on a dark theme: a light glow close to the edge, drawn by hand.
    dark -> cardShadow(dp * BAR_GLOW_SHARE, shape, true)

    else -> shadow(elevation = dp.dp, shape = shape, clip = false)
}

/**
 * The shadow of a card: [dp] under [shape], black on a light theme, a light glow on a dark one (a black shadow cannot
 * be seen there). No shadow for 0.
 *
 * It is drawn by hand as a stack of fading outlines, not with [shadow]: the platform shadow is very faint on desktop
 * and on translucent panes, which made glass look flat. Nothing is drawn inside the shape itself, so see-through glass
 * stays clean.
 */
internal fun Modifier.cardShadow(dp: Float, shape: Shape, dark: Boolean): Modifier = if (dp <= 0f) {
    this
} else {
    // The shadow is painted once into a small picture (see [ShadowTiles]); a redraw only pastes that picture,
    // instead of painting dozens of see-through outlines again for every card on every frame.
    drawWithCache {
        val outline = shape.createOutline(size, layoutDirection, this)
        // The shadow follows every corner of the shape (a message bubble has corners of different sizes).
        val box =
            when (outline) {
                is Outline.Rounded -> outline.roundRect
                is Outline.Rectangle -> RoundRect(outline.rect)
                is Outline.Generic -> RoundRect(outline.path.getBounds())
            }
        val reach = dp.dp.toPx() * CARD_SHADOW_REACH * (if (dark) DARK_GLOW_REACH else 1f)
        val tile = ShadowTiles.get(this, box, reach, dark)
        onDrawBehind { tile.paste(this) }
    }
}

/**
 * The picture of one shadow. [corner] is what never stretches at each side; the one pixel between the corners is
 * stretched to the size of the element, where the shadow is the same all along the edge.
 */
private class ShadowTile(
    private val image: ImageBitmap,
    private val pad: Int,
    private val width: Int,
    private val height: Int,
    private val corner: Int,
) {
    fun paste(scope: DrawScope) {
        val columns = slices(image.width, width + 2 * pad)
        val rows = slices(image.height, height + 2 * pad)
        for (row in rows) {
            for (column in columns) {
                scope.drawImage(
                    image = image,
                    srcOffset = IntOffset(column.from, row.from),
                    srcSize = IntSize(column.fromSize, row.fromSize),
                    dstOffset = IntOffset(column.to - pad, row.to - pad),
                    dstSize = IntSize(column.toSize, row.toSize),
                    filterQuality = FilterQuality.None,
                )
            }
        }
    }

    private class Slice(val from: Int, val fromSize: Int, val to: Int, val toSize: Int)

    private fun slices(source: Int, target: Int): List<Slice> {
        if (source >= target) return listOf(Slice(0, source, 0, target))
        val side = pad + corner
        return listOf(
            Slice(0, side, 0, side),
            Slice(side, source - 2 * side, side, target - 2 * side),
            Slice(source - side, side, target - side, side),
        )
    }
}

/** The shadow pictures already painted: cards of the same corners and depth share one. Used by the UI thread only. */
private object ShadowTiles {
    private data class Key(
        val width: Int,
        val height: Int,
        val corners: List<Float>,
        val reach: Float,
        val dark: Boolean,
    )

    private const val LIMIT = 48
    private val images = LinkedHashMap<Key, ImageBitmap>()

    fun get(scope: CacheDrawScope, box: RoundRect, reach: Float, dark: Boolean): ShadowTile {
        val corners =
            listOf(
                box.topLeftCornerRadius,
                box.topRightCornerRadius,
                box.bottomRightCornerRadius,
                box.bottomLeftCornerRadius,
            )
                .flatMap { listOf(it.x, it.y) }
        val pad = ceil(reach * (1f + SHADOW_DROP + CONTACT_DROP)).toInt() + 1
        val corner = ceil(corners.maxOrNull() ?: 0f).toInt() + pad
        val width = ceil(box.width).toInt().coerceAtLeast(1)
        val height = ceil(box.height).toInt().coerceAtLeast(1)
        // An element smaller than its two corners is painted at its own size, without stretching.
        val tileWidth = minOf(width, 2 * corner + 1)
        val tileHeight = minOf(height, 2 * corner + 1)
        val key = Key(tileWidth, tileHeight, corners, reach, dark)
        val image =
            images[key]
                ?: paint(scope, box, tileWidth, tileHeight, pad, reach, dark).also {
                    if (images.size >= LIMIT) images.remove(images.keys.first())
                    images[key] = it
                    Logger.d { "Shadow picture painted: ${it.width}x${it.height}, kept ${images.size}" }
                }
        return ShadowTile(image, pad, width, height, corner)
    }

    private fun paint(
        scope: CacheDrawScope,
        box: RoundRect,
        width: Int,
        height: Int,
        pad: Int,
        reach: Float,
        dark: Boolean,
    ): ImageBitmap {
        val image = ImageBitmap(width + 2 * pad, height + 2 * pad)
        val body = box.copy(left = 0f, top = 0f, right = width.toFloat(), bottom = height.toFloat())
        val tint = if (dark) Color.White else Color.Black
        val hole = Path().apply { addRoundRect(body) }

        // Two shadows make it look three-dimensional: a wide soft one, and a tight one right at the edge.
        // On a dark theme the glow is lighter than the background, so it is pushed down: it reads as a shadow
        // under the element (a light ring all around would look like a second outline).
        fun layers(grownBy: Float, drop: Float, topShare: Float, strength: Float) = buildList {
            for (i in SHADOW_LAYERS downTo 1) {
                val grow = grownBy * i / SHADOW_LAYERS
                val shift = grownBy * drop
                // The layers add up to a shadow that fades out smoothly (quadratically) away from the edge.
                val inner = 1f - (i - 1f) / SHADOW_LAYERS
                val outer = 1f - i.toFloat() / SHADOW_LAYERS
                val alpha = strength * (inner * inner - outer * outer)
                fun widen(r: CornerRadius) =
                    if (r.x > 0f || r.y > 0f) CornerRadius(r.x + grow, r.y + grow) else CornerRadius.Zero
                val layer =
                    RoundRect(
                        left = body.left - grow,
                        top = body.top - grow * topShare + shift,
                        right = body.right + grow,
                        bottom = body.bottom + grow + shift,
                        topLeftCornerRadius = widen(body.topLeftCornerRadius),
                        topRightCornerRadius = widen(body.topRightCornerRadius),
                        bottomRightCornerRadius = widen(body.bottomRightCornerRadius),
                        bottomLeftCornerRadius = widen(body.bottomLeftCornerRadius),
                    )
                add(Path().apply { addRoundRect(layer) } to tint.copy(alpha = alpha))
            }
        }
        val painted =
            if (dark) {
                layers(reach, DARK_DROP, DARK_TOP_SHARE, DARK_GLOW_ALPHA) +
                    layers(reach * CONTACT_REACH, CONTACT_DROP, DARK_TOP_SHARE, DARK_CONTACT_ALPHA)
            } else {
                layers(reach, SHADOW_DROP, 1f, SHADOW_ALPHA) +
                    layers(reach * CONTACT_REACH, CONTACT_DROP, CONTACT_TOP_SHARE, SHADOW_CONTACT_ALPHA)
            }
        CanvasDrawScope().draw(
            scope,
            scope.layoutDirection,
            Canvas(image),
            Size(image.width.toFloat(), image.height.toFloat()),
        ) {
            translate(pad.toFloat(), pad.toFloat()) {
                clipPath(hole, ClipOp.Difference) {
                    painted.forEach { (path, color) -> drawPath(path, color = color) }
                }
            }
        }
        return image
    }
}

private const val LIGHT_BLUR_FROM_DP = 8

private const val SHADOW_LAYERS = 24
private const val CONTACT_REACH = 0.3f
private const val CONTACT_DROP = 0.4f
private const val CONTACT_TOP_SHARE = 0.3f
private const val SHADOW_CONTACT_ALPHA = 0.28f
private const val DARK_CONTACT_ALPHA = 0.26f
private const val CARD_SHADOW_REACH = 0.5f
private const val BAR_GLOW_SHARE = 0.9f
private const val BUBBLE_SHADOW_SHARE = 0.8f
private const val SMALL_SHADOW_SHARE = 0.45f
private const val SHADOW_ALPHA = 0.3f
private const val DARK_GLOW_ALPHA = 0.24f
private const val DARK_DROP = 0.25f
private const val DARK_TOP_SHARE = 0.1f
private const val SHADOW_DROP = 0.25f

/** The thickness of the rim chosen in the settings, in dp. */
internal fun UiOptions.rimDp(): Float =
    UiOptions.RIM_STEPS_DP[get(UiOptions.RIM).coerceIn(0, UiOptions.RIM_STEPS_DP.lastIndex)]

/** The depth of the shadow under glass chosen in the settings, in dp. */
internal fun UiOptions.glassShadowDp(): Float =
    UiOptions.GLASS_SHADOW_STEPS_DP[get(UiOptions.GLASS_SHADOW).coerceIn(0, UiOptions.GLASS_SHADOW_STEPS_DP.lastIndex)]

/** The colour of the glass: the given [base] colour changed by the "colour of the glass" option. */
@Composable
internal fun UiOptions.glassBase(base: Color): Color = when (get(UiOptions.GLASS_TINT)) {
    GLASS_TINT_LIGHT -> lerp(base, Color.White, GLASS_TINT_MIX)
    GLASS_TINT_DARK -> lerp(base, Color.Black, GLASS_TINT_MIX)
    GLASS_TINT_ACCENT -> lerp(base, MaterialTheme.colorScheme.primary, GLASS_TINT_MIX)
    else -> base
}

/**
 * The colour for icons and letters placed on an element of [group] that follows the chosen look: the "colour of the
 * glass" option can make the glass nearly white or black, so the usual text colour of the theme could vanish on it;
 * this one is always dark on light glass and white on dark glass.
 */
@Composable
fun glassContentColor(group: String, base: Color = MaterialTheme.colorScheme.surfaceContainerHigh): Color {
    val options = rememberUiOptions()
    if (options.element(group).look != ElementLook.GLASS) return MaterialTheme.colorScheme.contentColorFor(base)
    val tinted = options.glassBase(base)
    return if (tinted.luminance() > READABLE_LUMINANCE) READABLE_DARK else Color.White
}

/**
 * The room a list must leave at its sides so the shadow of the depth look is not cut off: a shadow is drawn outside its
 * card, and a list clips everything that leaves it, so cards touching the edge of a list showed a flat, cut-off side.
 * Zero for the other looks (they draw nothing outside the card).
 */
@Composable
fun rememberShadowInset(group: String = LocalCardGroup.current): Dp {
    val options = rememberUiOptions()
    val style = options.element(group)
    val depth =
        when (style.look) {
            ElementLook.DEPTH -> {
                val s = style.strength.coerceIn(0, PERCENT.toInt()) / PERCENT
                ((DEPTH_SHADOW_BASE_DP + DEPTH_SHADOW_RANGE_DP * s) * SHADOW_REACH).dp
            }

            // MT_SW: glass has its own soft shadow, so its lists keep room for it as well.
            ElementLook.GLASS -> (options.glassShadowDp() * DARK_GLOW_REACH * SHADOW_REACH).dp

            ElementLook.TRANSPARENT ->
                if (group in CARD_GROUPS) {
                    (options.glassShadowDp() * CARD_SHADOW_REACH * DARK_GLOW_REACH * SHADOW_REACH).dp
                } else {
                    0.dp
                }

            else -> 0.dp
        }
    // On a computer or a tablet every look keeps at least [SHADOW_ROOM_DP]: the glow of the outlined buttons and the
    // soft shadows of the other looks are drawn outside their element too.
    val floor = if (isAdaptiveTwoPaneSplit()) SHADOW_ROOM_DP.dp else 0.dp
    return maxOf(depth, floor)
}

/** [this] with [inset] added at the left and the right, so a list keeps the shadow of its cards inside its bounds. */
@Composable
fun PaddingValues.withShadowInset(inset: Dp): PaddingValues {
    val direction = LocalLayoutDirection.current
    return PaddingValues(
        start = calculateStartPadding(direction) + inset,
        top = calculateTopPadding(),
        end = calculateEndPadding(direction) + inset,
        bottom = calculateBottomPadding(),
    )
}

private const val SHADOW_REACH = 0.8f

/**
 * The room, in dp, that a pane gives the shadows and glow of the elements at its sides. The pane is made wider by this
 * much at each side out of the empty margin and gap around it, and its content is inset by the same amount, so the
 * elements keep their size and place while their shadows have room to be drawn inside the pane.
 */
const val SHADOW_ROOM_DP = 14

/** The depth look of [elementLook], with its strength 0-100. */
fun Modifier.depthLook(strength: Int, shape: Shape, rimDp: Float = 1f, dark: Boolean = false): Modifier {
    val s = strength.coerceIn(0, PERCENT.toInt()) / PERCENT
    return this.cardShadow(DEPTH_SHADOW_BASE_DP + DEPTH_SHADOW_RANGE_DP * s, shape, dark).drawWithContent {
        drawContent()
        val outline = shape.createOutline(size, layoutDirection, this)
        drawOutline(
            outline = outline,
            brush =
            Brush.verticalGradient(
                0f to Color.White.copy(alpha = LIGHT_TOP_ALPHA * s),
                0.5f to Color.Transparent,
                1f to Color.Black.copy(alpha = SHADE_BOTTOM_ALPHA * s),
            ),
        )
        drawOutline(
            outline = outline,
            brush =
            Brush.verticalGradient(
                listOf(
                    Color.White.copy(alpha = RIM_TOP_ALPHA * s),
                    Color.White.copy(alpha = RIM_BOTTOM_ALPHA * s),
                ),
            ),
            style = Stroke(width = rimDp.dp.toPx()),
        )
    }
}

/**
 * A surface drawn in the look the person chose for [group]: plain, with depth, see-through, or (for a surface that
 * floats above the content, with a [hazeState] to blur) frosted glass.
 *
 * @param floating adds the shadow a floating surface has in the plain look.
 */
@Composable
fun StyledSurface(
    group: String,
    shape: Shape,
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null,
    baseColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    floating: Boolean = false,
    content: @Composable () -> Unit,
) {
    val options = rememberUiOptions()
    StyledSurface(
        options.element(group),
        shape,
        modifier,
        hazeState,
        options.glassBase(baseColor),
        floating,
        content = content,
    )
}

/** The same as above for an already known [style]. */
@Composable
fun StyledSurface(
    style: ElementStyle,
    shape: Shape,
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null,
    baseColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    floating: Boolean = false,
    /** False: no shadow at all under this surface (the floating bar has none unless the person turns it on). */
    castShadow: Boolean = true,
    rimDp: Float? = null,
    fallbackMinAlpha: Float = GLASS_FALLBACK_MIN_ALPHA,
    /** No darker shade at the bottom of the glass: the sheen just fades out (a small, low pane such as the bar). */
    flatBottom: Boolean = false,
    content: @Composable () -> Unit,
) {
    val options = rememberUiOptions()
    val rimWidth = rimDp ?: options.rimDp()
    // MT_SW: glass casts a soft shadow of its own (the "Shadow under glass" option); a floating surface keeps at least
    // the shadow it has in the plain look.
    val glassShadow = if (style.look == ElementLook.GLASS) options.glassShadowDp() else 0f
    val shadowDp = if (castShadow) maxOf(glassShadow, if (floating) FLAT_SHADOW_DP else 0f) else 0f
    val dark = isDarkSurface()
    val boost = glassSheenBoost()
    when {
        style.look == ElementLook.GLASS && hazeState != null -> {
            val tint = baseColor.copy(alpha = seeThroughAlpha(style.strength) * GLASS_TINT_SHARE)
            val blur = HazeBlurStyle {
                blurRadius(style.blur.coerceIn(1, MAX_BLUR_DP).dp)
                colorEffects(listOf(HazeColorEffect.tint(tint)))
            }
            Box(
                modifier =
                modifier
                    .softShadow(shadowDp, shape, dark)
                    .clip(shape)
                    .hazeBlur(
                        input = HazeInput.Sources(hazeState),
                        style = blur,
                        // A strong blur looks the same when worked out on fewer pixels, and costs much less.
                        performanceMode =
                        HazePerformanceMode.Performance.takeIf { style.blur >= LIGHT_BLUR_FROM_DP },
                    )
                    .glassEdge(shape, rimWidth, flatBottom, boost),
            ) {
                content()
            }
        }

        style.look == ElementLook.GLASS || style.look == ElementLook.TRANSPARENT ->
            Surface(
                modifier =
                modifier
                    .let { if (style.look == ElementLook.GLASS) it.softShadow(shadowDp, shape, dark) else it }
                    .glassEdge(shape, rimWidth, flatBottom, boost),
                shape = shape,
                // Glass that cannot blur (over a map, on an old Android) imitates a frosted pane: it stays dense enough
                // to read what is on it.
                color =
                baseColor.copy(
                    alpha =
                    if (style.look == ElementLook.GLASS) {
                        maxOf(seeThroughAlpha(style.strength), fallbackMinAlpha)
                    } else {
                        seeThroughAlpha(style.strength)
                    },
                ),
                shadowElevation =
                if (style.look != ElementLook.GLASS && floating && castShadow) FLAT_SHADOW_DP.dp else 0.dp,
                content = content,
            )

        style.look == ElementLook.DEPTH ->
            Box(modifier = modifier.depthLook(style.strength, shape, dark = dark).clip(shape).background(baseColor)) {
                content()
            }

        else ->
            Surface(
                modifier = modifier,
                shape = shape,
                color = baseColor,
                shadowElevation = if (floating && castShadow) FLAT_SHADOW_DP.dp else 0.dp,
                content = content,
            )
    }
}

/** The biggest blur the settings offer, in dp. */
const val MAX_BLUR_DP = 60

/**
 * The group of looks that the cards ([StyledCard], [TitledCard] and the like) of the current screen follow. Screens
 * with their own group of looks (node details, the assistant, network health, settings) provide it; everywhere else it
 * is the general "cards" group.
 */
val LocalCardGroup = staticCompositionLocalOf { UiOptions.GROUP_CARDS }

/** The colour of a card of [group]: [base], made see-through when the group is transparent or glass. */
@Composable
fun cardContainerColor(base: Color, group: String = LocalCardGroup.current): Color {
    val options = rememberUiOptions()
    val style = options.element(group)
    return when (style.look) {
        ElementLook.GLASS -> options.glassBase(base).copy(alpha = seeThroughAlpha(style.strength))
        ElementLook.TRANSPARENT -> base.copy(alpha = seeThroughAlpha(style.strength))
        else -> base
    }
}

/**
 * A card in the look chosen for its group (see [LocalCardGroup]): plain, with depth (shadow, light along the upper
 * edge, a thin rim) or see-through with a thin rim.
 */
@Composable
fun StyledCard(
    modifier: Modifier = Modifier,
    baseColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest,
    shape: Shape = MaterialTheme.shapes.medium,
    group: String = LocalCardGroup.current,
    content: @Composable ColumnScope.() -> Unit,
) {
    val options = rememberUiOptions()
    val style = options.element(group)
    val seeThrough = style.look == ElementLook.TRANSPARENT || style.look == ElementLook.GLASS
    val look = modifier.elementLook(group, shape)
    Card(
        modifier = if (seeThrough) look.glassEdge(shape, options.rimDp(), sheenBoost = glassSheenBoost()) else look,
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = cardContainerColor(baseColor, group)),
        content = content,
    )
}

private const val SHEEN_TOP_ALPHA = 0.22f
private const val SHEEN_MID_STOP = 0.45f
private const val SHEEN_BOTTOM_ALPHA = 0.10f
private const val EDGE_LIGHT_ALPHA = 0.8f
private const val EDGE_MID_ALPHA = 0.1f
private const val EDGE_FAR_ALPHA = 0.4f
private const val EDGE_INNER_SHARE = 0.5f

/**
 * The edge of a glass surface, like the glass of iPhone: a soft sheen across the upper part (light falling from the
 * top), a faint shade at the bottom, and a thin bright edge that is strongest on the upper left and lower right, with a
 * second finer line just inside it, so the glass seems to have thickness.
 */
internal fun Modifier.glassEdge(
    shape: Shape,
    rimDp: Float,
    flatBottom: Boolean = false,
    sheenBoost: Float = 1f,
): Modifier = drawWithContent {
    val outline = shape.createOutline(size, layoutDirection, this)
    drawOutline(
        outline = outline,
        brush =
        Brush.verticalGradient(
            0f to Color.White.copy(alpha = (SHEEN_TOP_ALPHA * sheenBoost).coerceAtMost(1f)),
            SHEEN_MID_STOP to Color.Transparent,
            1f to
                if (flatBottom) {
                    Color.Transparent
                } else {
                    Color.Black.copy(alpha = (SHEEN_BOTTOM_ALPHA * sheenBoost).coerceAtMost(1f))
                },
        ),
    )
    drawContent()
    if (rimDp > 0f) {
        val width = rimDp.dp.toPx()
        val edge =
            Brush.linearGradient(
                colors =
                listOf(
                    Color.White.copy(alpha = EDGE_LIGHT_ALPHA),
                    Color.White.copy(alpha = EDGE_MID_ALPHA),
                    Color.White.copy(alpha = EDGE_FAR_ALPHA),
                ),
                start = Offset.Zero,
                end = Offset(size.width, size.height),
            )
        drawOutline(outline = outline, brush = edge, style = Stroke(width = width))
        // A window that is not laid out yet has no size: an inset larger than half of it would throw.
        if (size.minDimension > width * 2f) {
            inset(width) {
                val inner = shape.createOutline(this.size, layoutDirection, this)
                drawOutline(
                    outline = inner,
                    brush = edge,
                    alpha = EDGE_INNER_SHARE,
                    style = Stroke(width = width * EDGE_INNER_SHARE),
                )
            }
        }
    }
}

/**
 * The one shape of every text input of the app (message field, assistants, remote fields, search): a rounded rectangle,
 * never a pill. In dp, so it looks the same on every screen density.
 */
val InputFieldShape = RoundedCornerShape(20.dp)

/**
 * The colours of a text field in the look of the message field of the chats: the background follows the look chosen for
 * the input group (plain, see-through or glass), so every input field of the app matches.
 */
@Composable
fun inputFieldColors(): TextFieldColors {
    val look = rememberUiOptions().element(UiOptions.GROUP_INPUT)
    val fade =
        if (look.look == ElementLook.TRANSPARENT || look.look == ElementLook.GLASS) {
            (1f - look.strength / INPUT_PERCENT).coerceIn(INPUT_MIN_ALPHA, 1f)
        } else {
            1f
        }
    val container =
        if (look.look == ElementLook.FLAT) {
            Color.Transparent
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = fade)
        }
    return OutlinedTextFieldDefaults.colors(
        focusedContainerColor = container,
        unfocusedContainerColor = container,
        disabledContainerColor = container,
    )
}

private const val INPUT_PERCENT = 100f
private const val INPUT_MIN_ALPHA = 0.12f
