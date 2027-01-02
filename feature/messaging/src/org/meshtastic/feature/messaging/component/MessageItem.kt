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
    "MaxLineLength",
    "ComplexCondition",
    "MagicNumber",
    "MutableStateAutoboxing",
    "TooGenericExceptionCaught",
    "TooManyFunctions",
)

package org.meshtastic.feature.messaging.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.isSensitiveData
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import co.touchlab.kermit.Logger
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource
import org.meshtastic.core.common.di.graphAccessor
import org.meshtastic.core.common.di.graphAccessorOrNull
import org.meshtastic.core.common.util.DateFormatter
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.ElementLook
import org.meshtastic.core.model.Message
import org.meshtastic.core.model.MessageStatus
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.Reaction
import org.meshtastic.core.model.TRANSPORT_INTERNET_HISTORY
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.model.effectiveLongName
import org.meshtastic.core.model.isAckProofForged
import org.meshtastic.core.repository.MuteDurations
import org.meshtastic.core.repository.tellsGateways
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.a11y_message_from
import org.meshtastic.core.resources.action_react_with_emoji
import org.meshtastic.core.resources.action_select_message
import org.meshtastic.core.resources.action_show_message_status
import org.meshtastic.core.resources.close
import org.meshtastic.core.resources.filter_message_label
import org.meshtastic.core.resources.image_preview_failed
import org.meshtastic.core.resources.image_preview_loading
import org.meshtastic.core.resources.message_translated_label
import org.meshtastic.core.resources.msg_save_photo
import org.meshtastic.core.resources.mute_1_hour
import org.meshtastic.core.resources.mute_1_month
import org.meshtastic.core.resources.mute_1_week
import org.meshtastic.core.resources.mute_24_hours
import org.meshtastic.core.resources.mute_2_days
import org.meshtastic.core.resources.mute_2_weeks
import org.meshtastic.core.resources.mute_always
import org.meshtastic.core.resources.mute_sender_info
import org.meshtastic.core.resources.mute_sender_marker
import org.meshtastic.core.resources.mute_sender_title
import org.meshtastic.core.resources.netcheck_title
import org.meshtastic.core.resources.nethistory_mark
import org.meshtastic.core.resources.reply
import org.meshtastic.core.resources.security_channel_key_message
import org.meshtastic.core.resources.security_signed_verified
import org.meshtastic.core.resources.trips_import_button
import org.meshtastic.core.resources.trips_import_done
import org.meshtastic.core.resources.trips_import_progress
import org.meshtastic.core.ui.component.AutoLinkText
import org.meshtastic.core.ui.component.Dialog
import org.meshtastic.core.ui.component.HighlightedText
import org.meshtastic.core.ui.component.HopsBars
import org.meshtastic.core.ui.component.MeshtasticDialog
import org.meshtastic.core.ui.component.ModalBottomSheet
import org.meshtastic.core.ui.component.NODE_TINT_EMPHASIZED
import org.meshtastic.core.ui.component.NODE_TINT_MUTED
import org.meshtastic.core.ui.component.NODE_TINT_NORMAL
import org.meshtastic.core.ui.component.NodeChip
import org.meshtastic.core.ui.component.ProgressSpinner
import org.meshtastic.core.ui.component.RelayedByLabel
import org.meshtastic.core.ui.component.Rssi
import org.meshtastic.core.ui.component.SideMotion
import org.meshtastic.core.ui.component.Snr
import org.meshtastic.core.ui.component.SwapMotion
import org.meshtastic.core.ui.component.TextButton
import org.meshtastic.core.ui.component.TransportIcon
import org.meshtastic.core.ui.component.buttonsOnLeft
import org.meshtastic.core.ui.component.crossCorner
import org.meshtastic.core.ui.component.elementLook
import org.meshtastic.core.ui.component.nodeBorderStroke
import org.meshtastic.core.ui.component.nodeTintedContainer
import org.meshtastic.core.ui.component.onRightClick
import org.meshtastic.core.ui.component.popupRim
import org.meshtastic.core.ui.component.pressSpring
import org.meshtastic.core.ui.component.rememberWindowFade
import org.meshtastic.core.ui.component.styledControl
import org.meshtastic.core.ui.component.verticalScrollWithBar
import org.meshtastic.core.ui.emoji.EmojiPickerDialog
import org.meshtastic.core.ui.icon.Close
import org.meshtastic.core.ui.icon.CloudDownload
import org.meshtastic.core.ui.icon.FormatQuote
import org.meshtastic.core.ui.icon.HopCount
import org.meshtastic.core.ui.icon.Icon
import org.meshtastic.core.ui.icon.LockOpen
import org.meshtastic.core.ui.icon.MeshtasticIcons
import org.meshtastic.core.ui.icon.Reply
import org.meshtastic.core.ui.icon.Save
import org.meshtastic.core.ui.icon.ShieldCheck
import org.meshtastic.core.ui.icon.VolumeOff
import org.meshtastic.core.ui.theme.MessageItemColors
import org.meshtastic.core.ui.theme.StatusColors.StatusDisconnected
import org.meshtastic.core.ui.theme.StatusColors.StatusOnline
import org.meshtastic.core.ui.theme.StatusColors.StatusYellow
import org.meshtastic.core.ui.theme.StatusColors.StatusYellowText
import org.meshtastic.core.ui.theme.rememberUiOptions
import org.meshtastic.core.ui.util.HikeImportRequest
import org.meshtastic.core.ui.util.HikeImporter
import org.meshtastic.core.ui.util.HikeLinks
import org.meshtastic.core.ui.util.LocalLnaCorrection
import org.meshtastic.core.ui.util.createClipEntry
import org.meshtastic.feature.messaging.InternetHeardDialog
import org.meshtastic.feature.messaging.di.FeatureMessagingCommonMainMtswAccessors
import org.meshtastic.feature.messaging.downloadImageBytes
import org.meshtastic.feature.messaging.isOwnImageHost
import org.meshtastic.feature.messaging.receivedRelayNode
import org.meshtastic.feature.messaging.rememberImageSaver
import org.meshtastic.feature.messaging.rememberSpeaker
import org.meshtastic.feature.messaging.toImageFileExtension
import kotlin.time.Clock

/** The rounding of the highlight of the tappable lines under a bubble. */
private const val TAP_CORNER_DP = 8

internal const val MESSAGE_STATUS_LABEL_TEST_TAG = "message_status_label"

/**
 * Matches the first URL in a message. Many image hosts (CDN proxies/resizers) don't put a literal file extension at the
 * end of the URL, so this deliberately does NOT filter by extension — instead every link is speculatively tried as an
 * image and the preview is hidden on load failure (see the `onError` callback below).
 */
private val FIRST_URL_REGEX =
    Regex(
        """(?:https?://|www\.)[-a-zA-Z0-9@:%._+~#=]{1,256}\.[a-zA-Z0-9()]{1,6}\b(?:[-a-zA-Z0-9()@:%_+.~#?&//=]|,(?=[a-zA-Z0-9-]))*""",
        RegexOption.IGNORE_CASE,
    )

// A link to a map (every SOS carries one) is never a picture, so it is not fetched at all.
private val MAP_LINK_REGEX = Regex("""//(www\.)?(maps\.google\.|google\.[a-z.]+/maps|openstreetmap\.org)""")

private fun firstUrl(text: String): String? =
    FIRST_URL_REGEX.find(text)?.value?.takeUnless { MAP_LINK_REGEX.containsMatchIn(it) }

/** Selects the persisted compact label or formats the raw display instant with platform date/time conventions. */
internal fun formatMessageTimestamp(
    message: Message,
    showFullMessageTimestamp: Boolean,
    fullDateTimeFormatter: (Long) -> String = DateFormatter::formatDateTimeShort,
): String = if (showFullMessageTimestamp) {
    fullDateTimeFormatter(message.displayTime)
} else {
    message.time
}

@OptIn(ExperimentalMaterial3Api::class)
@Suppress("LongMethod", "CyclomaticComplexMethod")
@Composable
fun MessageItem(
    modifier: Modifier = Modifier,
    node: Node,
    ourNode: Node,
    message: Message,
    selected: Boolean,
    inSelectionMode: Boolean = false,
    onReply: () -> Unit = {},
    sendReaction: (String) -> Unit = {},
    onShowReactions: () -> Unit = {},
    showUserName: Boolean = true,
    showFullMessageTimestamp: Boolean = false,
    emojis: List<Reaction> = emptyList(),
    quickEmojis: List<String> = DEFAULT_QUICK_EMOJIS,
    /** False for an archived conversation: existing reactions still render, but none can be added. */
    canReact: Boolean = true,
    /** False for an archived conversation: its channel is gone, so there is nothing to reply into. */
    canReply: Boolean = true,
    /**
     * Hoisted so the list can keep at most one bar open and close it on a tap anywhere else; owning it here would leave
     * every row's bar independent, and none of them able to see a tap outside their own bubble.
     */
    quickReactionsOpen: Boolean = false,
    onQuickReactionsOpenChange: (Boolean) -> Unit = {},
    onClick: () -> Unit = {},
    onLongClick: () -> Unit = {},
    onDoubleClick: () -> Unit = {},
    onSelect: () -> Unit = {},
    onDelete: () -> Unit = {},
    onClickChip: (Node) -> Unit = {},
    resolveMention: (String) -> Node? = { null },
    relayNode: Node? = null,
    onNavigateToOriginalMessage: (Int) -> Unit = {},
    onStatusClick: () -> Unit = {},
    hasSamePrev: Boolean = false,
    hasSameNext: Boolean = false,
    searchQuery: String = "",
    translationAvailable: Boolean = false,
    isDirectMessage: Boolean = false,
    /** Names the node behind a relay byte; called only when the actions sheet opens. */
    resolveRelay: (Int?) -> String? = { null },
    onTranslate: () -> Unit = {},
    onToggleTranslation: () -> Unit = {},
    /** Null when muting this sender makes no sense (own messages, private chats). */
    onMuteSender: ((untilMillis: Long) -> Unit)? = null,
    senderMuted: Boolean = false,
) = Column(
    modifier =
    modifier
        .fillMaxWidth()
        // Wider gap between sender groups, tight spacing within a group, so runs read as one unit.
        .padding(
            top =
            if (hasSamePrev) {
                2.dp
            } else {
                10.dp
            },
        ),
) {
    var activeSheet by remember { mutableStateOf<ActiveSheet?>(null) }
    val historyPrefs = remember {
        graphAccessorOrNull<FeatureMessagingCommonMainMtswAccessors>()?.historySourcePrefs
    }
    var checkInternet by remember { mutableStateOf(false) }
    // MT_SW: a tap on the signal and hops line of a received channel message opens the window with the gateways.
    val historySources by remember { historyPrefs?.sources ?: MutableStateFlow(emptyList()) }.collectAsState()
    val tellsHeard = !isDirectMessage && historySources.any { it.type.tellsGateways }
    if (checkInternet) {
        InternetHeardDialog(
            packetId = message.packetId,
            onDismiss = { checkInternet = false },
        )
    }
    var fullScreenImageUrl by remember { mutableStateOf<String?>(null) }
    val clipboardManager = LocalClipboard.current
    val coroutineScope = rememberCoroutineScope()
    val speaker = rememberSpeaker()
    val sheetState =
        rememberBottomSheetState(
            initialValue = SheetValue.Hidden,
            enabledValues = setOf(SheetValue.Hidden, SheetValue.Expanded),
        )
    val isLocal = node.num == ourNode.num
    val timestamp = formatMessageTimestamp(message, showFullMessageTimestamp)
    val statusString = message.getStatusStringRes(isDirectMessage)
    val isDirectImplicitAck = message.status == MessageStatus.DELIVERED && isDirectMessage
    val isRetryableFailure = message.status == MessageStatus.ERROR && message.isStatusRetryable(isDirectMessage)
    val isForgedAck = isAckProofForged(message.ackProofStatus)
    // While searching, always show the original text — FTS matches and highlights apply to it, not the translation.
    val showsTranslation = message.showTranslated && message.translatedText != null && searchQuery.isEmpty()
    val bodyText = message.displayedText(searching = searchQuery.isNotEmpty())
    if (activeSheet != null && activeSheet != ActiveSheet.MuteSender) {
        KeepRowInList()
        ModalBottomSheet(onDismissRequest = { activeSheet = null }, sheetState = sheetState) {
            when (activeSheet) {
                ActiveSheet.Actions -> {
                    val actionsScroll = rememberScrollState()
                    Box {
                        Column(modifier = Modifier.verticalScrollWithBar(actionsScroll)) {
                            MessageActionsContent(
                                quickEmojis = if (canReact) quickEmojis else emptyList(),
                                canReply = canReply,
                                onReply = {
                                    activeSheet = null
                                    onReply()
                                },
                                onReact = { emoji ->
                                    activeSheet = null
                                    sendReaction(emoji)
                                },
                                onMoreReactions = { activeSheet = ActiveSheet.Emoji },
                                onCopy = {
                                    activeSheet = null
                                    coroutineScope.launch {
                                        clipboardManager.setClipEntry(createClipEntry(bodyText, "message"))
                                    }
                                },
                                onSelect = {
                                    activeSheet = null
                                    onSelect()
                                },
                                onDelete = {
                                    activeSheet = null
                                    onDelete()
                                },
                                statusString = statusString,
                                status =
                                if (isLocal) {
                                    message.status
                                } else {
                                    null
                                },
                                // Mesh time (rx_time), matching the bubble header. receivedTime is when this phone
                                // pulled the packet off the node, which is misleading after an offline backlog
                                // sync.
                                timestamp = timestamp,
                                // A sent message's relay is the ack's, shown in its status dialog instead.
                                relay =
                                if (message.fromLocal) {
                                    null
                                } else {
                                    resolveRelay(
                                        receivedRelayNode(
                                            message.relayNode,
                                            message.hopsAway,
                                            message.viaMqtt,
                                            message.transportMechanism,
                                        ),
                                    )
                                },
                                xeddsaSigned = message.xeddsaSigned,
                                channelKeyEncrypted = message.channelKeyEncrypted,
                                ackProofStatus = message.ackProofStatus,
                                onStatus = onStatusClick,
                                translationRowState = translationRowStateFor(message, translationAvailable),
                                onTranslate = {
                                    activeSheet = null
                                    onTranslate()
                                },
                                onToggleTranslation = {
                                    activeSheet = null
                                    onToggleTranslation()
                                },
                                senderMuted = senderMuted,
                                // Asked at the moment the sheet opens: the list of pages rarely changes.
                                onCheckInternet =
                                if (
                                    !isLocal &&
                                    !isDirectMessage &&
                                    historyPrefs?.sources?.value.orEmpty().any { it.type.tellsGateways }
                                ) {
                                    {
                                        activeSheet = null
                                        checkInternet = true
                                    }
                                } else {
                                    null
                                },
                                onReadAloud = {
                                    activeSheet = null
                                    speaker.speak(bodyText)
                                },
                                onMuteSender =
                                onMuteSender?.let { mute ->
                                    {
                                        if (senderMuted) {
                                            activeSheet = null
                                            mute(0L)
                                        } else {
                                            activeSheet = ActiveSheet.MuteSender
                                        }
                                    }
                                },
                            )
                        }
                    }
                }

                ActiveSheet.MuteSender -> Unit

                ActiveSheet.Emoji -> {
                    EmojiPickerDialog(
                        onDismiss = { activeSheet = null },
                        onConfirm = { emoji ->
                            activeSheet = null
                            sendReaction(emoji)
                        },
                    )
                }

                null -> {}
            }
        }
    }

    fullScreenImageUrl?.let { url ->
        FullScreenImageViewer(imageUrl = url, onDismiss = { fullScreenImageUrl = null })
    }

    val containsBel = message.text.contains('\u0007')

    val nodeColor = Color(if (message.fromLocal) ourNode.colors.second else node.colors.second)
    // Match the node card: a faint node wash over the neutral surface + a node outline (more AA than a saturated
    // fill).
    val tintFraction =
        when {
            inSelectionMode && selected -> NODE_TINT_EMPHASIZED
            message.filtered || (inSelectionMode && !selected) -> NODE_TINT_MUTED
            else -> NODE_TINT_NORMAL
        }
    // MT_SW: the look the person chose for the message bubbles (plain, with depth, see-through or glass).
    val bubbleLook = rememberUiOptions().element(UiOptions.GROUP_BUBBLES)
    val bubbleFade =
        if (bubbleLook.look == ElementLook.TRANSPARENT || bubbleLook.look == ElementLook.GLASS) {
            (1f - bubbleLook.strength / BUBBLE_PERCENT).coerceIn(BUBBLE_MIN_ALPHA, 1f)
        } else {
            1f
        }
    val containerColor = nodeTintedContainer(nodeColor, fraction = tintFraction).copy(alpha = bubbleFade)
    val cardBorder = nodeBorderStroke(nodeColor, active = selected)
    val contentColor = MaterialTheme.colorScheme.onSurface
    val metadataStyle = MaterialTheme.typography.labelSmall
    val messageShape =
        getMessageBubbleShape(
            cornerRadius = 18.dp,
            isSender = message.fromLocal,
            hasSamePrev = hasSamePrev,
            hasSameNext = hasSameNext,
        )
    val messageModifier =
        Modifier.padding(horizontal = 12.dp)
            .then(
                if (containsBel) {
                    Modifier.border(2.dp, color = MessageItemColors.Red, shape = messageShape)
                } else {
                    Modifier
                },
            )
    if (activeSheet == ActiveSheet.MuteSender && onMuteSender != null) {
        val muteLabels =
            listOf(
                Res.string.mute_1_hour,
                Res.string.mute_24_hours,
                Res.string.mute_2_days,
                Res.string.mute_1_week,
                Res.string.mute_2_weeks,
                Res.string.mute_1_month,
                Res.string.mute_always,
            )
        MeshtasticDialog(
            title = stringResource(Res.string.mute_sender_title, node.effectiveLongName),
            messageRes = Res.string.mute_sender_info,
            choices =
            muteLabels
                .mapIndexed { index, label ->
                    stringResource(label) to
                        {
                            activeSheet = null
                            onMuteSender(MuteDurations.millis[index].toUntilMillis())
                        }
                }
                .toMap(),
            onDismiss = { activeSheet = null },
        )
    }
    val senderName = if (message.fromLocal) ourNode.effectiveLongName else node.effectiveLongName
    val messageA11yText = stringResource(Res.string.a11y_message_from, senderName, bodyText)
    val selectLabel = stringResource(Res.string.action_select_message)
    val reactLabel = stringResource(Res.string.action_react_with_emoji)
    // Timestamp lives in the group header (Google Chat pattern) rather than inside every bubble; grouping is
    // time-windowed upstream, so the header time is always close to every message in the run.
    if (showUserName) {
        if (message.fromLocal) {
            // Our own messages get the same header as received ones: our short-name plate and our name, mirrored to
            // the right side.
            Row(
                modifier = Modifier.align(Alignment.End).padding(start = 12.dp, end = 12.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(text = timestamp, style = metadataStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(
                    text = ourNode.effectiveLongName,
                    modifier = Modifier.weight(1f, fill = false),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                NodeChip(node = ourNode, onClick = onClickChip, modifier = Modifier.heightIn(min = 28.dp))
            }
        } else {
            Row(
                modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 2.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                NodeChip(node = node, onClick = onClickChip)
                Text(
                    text = node.effectiveLongName,
                    modifier = Modifier.weight(1f, fill = false),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(text = timestamp, style = metadataStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (senderMuted) {
                    Icon(
                        imageVector = MeshtasticIcons.VolumeOff,
                        contentDescription = stringResource(Res.string.mute_sender_marker),
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
    // Reactions live on the bubble, where the eye already is, instead of behind a modal that covers the
    // conversation.
    // Reached by long press or double tap; neither sends anything on its own, because a reaction is a real packet
    // on a
    // duty-cycled radio. The overflow button keeps the full actions sheet one tap away.
    AnimatedVisibility(
        // Stays available on an archived conversation even though its emoji are gone: this bar carries the only
        // route to the actions sheet, and copy, select, delete and status all still apply to archived messages.
        visible = quickReactionsOpen && !inSelectionMode,
        modifier = Modifier.align(if (message.fromLocal) Alignment.End else Alignment.Start),
    ) {
        // MT_SW: the bar is in the look of our app (shadow, sheen and rim only on the bar itself).
        val barShape = RoundedCornerShape(QUICK_REACTION_BAR_CORNER)
        Surface(
            modifier =
            Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                .background(MaterialTheme.colorScheme.surfaceColorAtElevation(3.dp), barShape)
                .elementLook(UiOptions.GROUP_DIALOGS, barShape)
                .popupRim(barShape),
            shape = barShape,
            color = Color.Transparent,
            shadowElevation = 0.dp,
        ) {
            QuickEmojiRow(
                quickEmojis = quickEmojis,
                onReact = { emoji ->
                    onQuickReactionsOpenChange(false)
                    sendReaction(emoji)
                },
                onMoreReactions = {
                    onQuickReactionsOpenChange(false)
                    activeSheet = ActiveSheet.Emoji
                },
                onMoreActions = {
                    onQuickReactionsOpenChange(false)
                    activeSheet = ActiveSheet.Actions
                },
            )
        }
    }

    val haptics = LocalHapticFeedback.current
    val swipeThresholdPx = with(LocalDensity.current) { REPLY_SWIPE_THRESHOLD.toPx() }
    // Drag toward the reading direction, so the gesture reads the same way under RTL.
    val swipeSign = if (LocalLayoutDirection.current == LayoutDirection.Rtl) -1f else 1f
    val swipeOffset = remember(message.uuid) { Animatable(0f) }
    val settleSpec = MaterialTheme.motionScheme.defaultSpatialSpec<Float>()
    var swipeArmed by remember(message.uuid) { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        // An archived conversation cannot send, so the swipe neither renders nor arms. Left in place it would buzz
        // at the threshold and then drop the reply silently.
        if (canReply) {
            ReplySwipeAffordance(
                progress = (swipeOffset.value * swipeSign / swipeThresholdPx).coerceIn(0f, 1f),
                modifier = Modifier.align(if (message.fromLocal) Alignment.CenterEnd else Alignment.CenterStart),
            )
        }
        Surface(
            modifier =
            Modifier.align(if (message.fromLocal) Alignment.CenterEnd else Alignment.CenterStart)
                .graphicsLayer { translationX = swipeOffset.value }
                .pointerInput(message.uuid, inSelectionMode, canReply) {
                    if (inSelectionMode || !canReply) return@pointerInput
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            val reached = swipeOffset.value * swipeSign >= swipeThresholdPx
                            swipeArmed = false
                            // Fire before animating home: Animatable serializes mutations, so a fresh drag
                            // would
                            // cancel the settle coroutine and take the reply with it.
                            if (reached) onReply()
                            coroutineScope.launch { swipeOffset.animateTo(0f, settleSpec) }
                        },
                        onDragCancel = {
                            swipeArmed = false
                            coroutineScope.launch { swipeOffset.animateTo(0f, settleSpec) }
                        },
                    ) { change, dragAmount ->
                        // detectHorizontalDragGestures already applies horizontal touch slop, so this tests
                        // direction, not axis: claim the gesture only while dragging toward reply, so a
                        // back-swipe still reaches whatever is behind.
                        val next = (swipeOffset.value + dragAmount) * swipeSign
                        if (next > 0f) change.consume()
                        val clamped = next.coerceIn(0f, swipeThresholdPx * REPLY_SWIPE_OVERDRAG) * swipeSign
                        coroutineScope.launch { swipeOffset.snapTo(clamped) }
                        val reached = clamped * swipeSign >= swipeThresholdPx
                        if (reached != swipeArmed) {
                            swipeArmed = reached
                            if (reached) haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                    }
                }
                // Reserve space on the opposite side and cap the width so bubbles never span the
                // whole screen (keeps sender sides scannable on phones and wide layouts alike).
                .padding(
                    start = if (!message.fromLocal) 0.dp else 36.dp,
                    end = if (message.fromLocal) 0.dp else 36.dp,
                )
                .widthIn(max = 480.dp)
                .then(messageModifier)
                .pressSpring()
                .elementLook(UiOptions.GROUP_BUBBLES, messageShape)
                // The click (and its hover highlight) sits inside the shadow and has the bubble's own shape.
                .clip(messageShape)
                // MT_SW: on the computer the right mouse button does the same as a long press.
                .onRightClick {
                    onLongClick()
                    if (!inSelectionMode) {
                        onQuickReactionsOpenChange(true)
                    }
                }
                .combinedClickable(
                    onClickLabel = if (inSelectionMode) selectLabel else null,
                    onClick = { if (quickReactionsOpen) onQuickReactionsOpenChange(false) else onClick() },
                    onLongClickLabel = if (inSelectionMode) selectLabel else reactLabel,
                    onLongClick = {
                        onLongClick()
                        if (!inSelectionMode) {
                            onQuickReactionsOpenChange(true)
                        }
                    },
                    onDoubleClick = {
                        onDoubleClick()
                        if (!inSelectionMode) onQuickReactionsOpenChange(!quickReactionsOpen)
                    },
                )
                .semantics(mergeDescendants = true) {
                    contentDescription = messageA11yText
                    role = Role.Button
                    isSensitiveData = true
                },
            color = containerColor,
            contentColor = contentColor,
            // Bubble corners follow the sender side and grouping with neighboring messages.
            shape = messageShape,
            border = cardBorder,
        ) {
            Column(modifier = Modifier.width(IntrinsicSize.Max)) {
                OriginalMessageSnippet(
                    modifier = Modifier.fillMaxWidth(),
                    message = message,
                    ourNode = ourNode,
                    onNavigateToOriginalMessage = onNavigateToOriginalMessage,
                )

                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                    if (searchQuery.isNotEmpty()) {
                        HighlightedText(
                            text = message.text,
                            query = searchQuery,
                            style = MaterialTheme.typography.bodyLarge,
                            color = contentColor,
                        )
                    } else {
                        val mentionDisplayName =
                            remember(resolveMention) {
                                { id: String ->
                                    resolveMention(id)?.let { it.effectiveLongName.ifEmpty { it.user.short_name } }
                                }
                            }
                        AutoLinkText(
                            text = bodyText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = contentColor,
                            mentionName = mentionDisplayName,
                            onMentionClick = { id -> resolveMention(id)?.let(onClickChip) },
                        )
                    }

                    val linkUrl = remember(message.text) { firstUrl(message.text) }
                    val autoLoadChatImages by remember {
                        graphAccessorOrNull<FeatureMessagingCommonMainMtswAccessors>()?.uiPrefs?.autoLoadChatImages
                            ?: MutableStateFlow(false)
                    }
                        .collectAsState()
                    var linkImageFailed by remember(linkUrl) { mutableStateOf(false) }
                    var linkImageLoading by remember(linkUrl) { mutableStateOf(true) }
                    var linkImageAttempt by remember(linkUrl) { mutableStateOf(0) }
                    // A picture of our own image host that does not load is shown as a failure that can be tried
                    // again;
                    // any other link is a guess at an image and is quietly hidden when it is none.
                    val ownHost = linkUrl?.let(::isOwnImageHost) == true
                    val hikeUrl = remember(message.text) { HikeLinks.hikeUrl(message.text) }
                    if (hikeUrl != null) HikeLinkButton(hikeUrl, node.num)
                    if (linkUrl != null && hikeUrl == null && autoLoadChatImages && (!linkImageFailed || ownHost)) {
                        if (linkImageFailed) {
                            Text(
                                text = stringResource(Res.string.image_preview_failed),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                modifier =
                                Modifier.padding(top = 8.dp).clickable {
                                    linkImageFailed = false
                                    linkImageLoading = true
                                    linkImageAttempt++
                                },
                            )
                        } else {
                            androidx.compose.runtime.key(linkImageAttempt) {
                                AsyncImage(
                                    model =
                                    ImageRequest.Builder(LocalPlatformContext.current).data(linkUrl).build(),
                                    contentDescription = null,
                                    contentScale = ContentScale.Fit,
                                    onLoading = { linkImageLoading = true },
                                    onSuccess = { linkImageLoading = false },
                                    onError = {
                                        linkImageLoading = false
                                        linkImageFailed = true
                                    },
                                    modifier =
                                    Modifier.padding(top = 8.dp)
                                        .animateContentSize()
                                        .fillMaxWidth()
                                        .heightIn(max = 240.dp)
                                        .clickable {
                                            fullScreenImageUrl = linkUrl
                                        },
                                )
                            }
                            if (linkImageLoading && ownHost) {
                                Row(
                                    modifier = Modifier.padding(top = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    ProgressSpinner(size = 14.dp)
                                    Text(
                                        text = stringResource(Res.string.image_preview_loading),
                                        style = MaterialTheme.typography.bodySmall,
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.padding(top = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        if (!message.fromLocal) {
                            // All mesh diagnostics (signature, signal or hops, transport) grouped in one compact
                            // run.
                            DiagnosticsRow(
                                modifier =
                                if (tellsHeard && !inSelectionMode) {
                                    // Long press stays what it is on the rest of the bubble.
                                    Modifier.clip(RoundedCornerShape(TAP_CORNER_DP.dp))
                                        .combinedClickable(
                                            onClickLabel = stringResource(Res.string.netcheck_title),
                                            role = Role.Button,
                                            onClick = {
                                                if (quickReactionsOpen) {
                                                    onQuickReactionsOpenChange(false)
                                                } else {
                                                    checkInternet = true
                                                }
                                            },
                                            onLongClick = {
                                                onLongClick()
                                                onQuickReactionsOpenChange(true)
                                            },
                                        )
                                        .padding(horizontal = 4.dp, vertical = 4.dp)
                                } else {
                                    Modifier
                                },
                            ) {
                                // XEdDSA is only set on verified broadcasts, never DMs — so this never shows on a
                                // DM.
                                if (message.xeddsaSigned) {
                                    Icon(
                                        imageVector = MeshtasticIcons.ShieldCheck,
                                        contentDescription = stringResource(Res.string.security_signed_verified),
                                        modifier = Modifier.size(14.dp),
                                        tint = MaterialTheme.colorScheme.StatusOnline,
                                    )
                                }
                                // The conversation's lock claims public-key encryption; this reply did not have it.
                                if (message.channelKeyEncrypted) {
                                    Icon(
                                        imageVector = MeshtasticIcons.LockOpen,
                                        contentDescription =
                                        stringResource(Res.string.security_channel_key_message),
                                        modifier = Modifier.size(14.dp),
                                        tint = MaterialTheme.colorScheme.StatusDisconnected,
                                    )
                                }
                                if (message.transportMechanism == TRANSPORT_INTERNET_HISTORY) {
                                    Icon(
                                        imageVector = MeshtasticIcons.CloudDownload,
                                        contentDescription = null,
                                        modifier = Modifier.size(14.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Text(
                                        text = stringResource(Res.string.nethistory_mark),
                                        style = metadataStyle,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                } else {
                                    TransportIcon(
                                        transport = message.transportMechanism,
                                        viaMqtt = message.viaMqtt,
                                        modifier = Modifier.size(14.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    if (message.hopsAway == 0 && !message.viaMqtt) {
                                        Snr(message.snr)
                                        Rssi(message.rssi, displayOffset = LocalLnaCorrection.current.localGain)
                                    } else {
                                        Icon(
                                            imageVector = MeshtasticIcons.HopCount,
                                            contentDescription = null,
                                            modifier = Modifier.size(14.dp),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        ) {
                                            Text(
                                                text =
                                                if (message.hopsAway >= 0) message.hopsAway.toString() else "?",
                                                style = metadataStyle,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                            if (message.hopsAway > 0) {
                                                HopsBars(
                                                    hops = message.hopsAway,
                                                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                            }
                                            if (relayNode != null) {
                                                RelayedByLabel(
                                                    relayNode = relayNode,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (containsBel) {
                            Text(text = "\uD83D\uDD14")
                        }
                        if (message.filtered) {
                            Text(
                                text = stringResource(Res.string.filter_message_label),
                                style = metadataStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        SideMotion(visible = showsTranslation) {
                            Text(
                                text = stringResource(Res.string.message_translated_label),
                                style = metadataStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        if (message.fromLocal) {
                            MessageStatusLabel(
                                status = message.status ?: MessageStatus.UNKNOWN,
                                text = stringResource(statusString.second),
                                metadataStyle = metadataStyle,
                                isWarning = isDirectImplicitAck || isRetryableFailure || isForgedAck,
                                isDirectMessage = isDirectMessage,
                                onStatusClick = onStatusClick,
                            )
                        }
                    }
                }
            }
        }
    }

    ReactionRow(
        modifier =
        Modifier.align(if (message.fromLocal) Alignment.End else Alignment.Start)
            .padding(
                top = 2.dp,
                start = if (!message.fromLocal) 12.dp else 48.dp,
                end = if (message.fromLocal) 12.dp else 48.dp,
            ),
        reactions = if (message.fromLocal) emojis.reversed() else emojis,
        myId = ourNode.user.id,
        canReact = canReact,
        onSendReaction = sendReaction,
        onShowReactions = onShowReactions,
        onReact = { if (!inSelectionMode) onQuickReactionsOpenChange(true) },
    )
}

/** Drag distance at which a horizontal swipe on a bubble commits to a reply. */
private val REPLY_SWIPE_THRESHOLD = 64.dp

/** How far past the threshold the bubble may still be dragged, so the gesture has some give. */
private const val REPLY_SWIPE_OVERDRAG = 1.5f

private val QUICK_REACTION_BAR_CORNER = 20.dp

/** Reply arrow revealed behind a bubble as it is dragged; [progress] runs 0..1 up to the commit threshold. */
@Composable
private fun ReplySwipeAffordance(progress: Float, modifier: Modifier = Modifier) {
    if (progress <= 0f) return
    Icon(
        imageVector = MeshtasticIcons.Reply,
        contentDescription = null,
        modifier = modifier.padding(horizontal = 14.dp).size(20.dp).alpha(progress),
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

private enum class ActiveSheet {
    Actions,
    Emoji,
    MuteSender,
}

internal val MessageStatusColorKey = SemanticsPropertyKey<Color>("MessageStatusColor")

/** Row grouping a received message's mesh diagnostics (signature, signal or hops, transport). */
@Composable
private fun DiagnosticsRow(modifier: Modifier = Modifier, content: @Composable RowScope.() -> Unit) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        content = content,
    )
}

@Composable
private fun MessageStatusLabel(
    status: MessageStatus,
    text: String,
    metadataStyle: TextStyle,
    isWarning: Boolean,
    isDirectMessage: Boolean,
    onStatusClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val statusColor = messageStatusColor(status, isWarning = isWarning, isDirectMessage = isDirectMessage)
    val colorScheme = MaterialTheme.colorScheme
    val textColor = if (statusColor == colorScheme.StatusYellow) colorScheme.StatusYellowText else statusColor
    Row(
        modifier =
        modifier
            .fillMaxWidth()
            .testTag(MESSAGE_STATUS_LABEL_TEST_TAG)
            .semantics { this[MessageStatusColorKey] = statusColor }
            .clip(RoundedCornerShape(TAP_CORNER_DP.dp))
            .clickable(
                onClickLabel = stringResource(Res.string.action_show_message_status),
                role = Role.Button,
                onClick = onStatusClick,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        MessageStatusIcon(
            status = status,
            modifier = Modifier.size(14.dp),
            tint = statusColor,
            includeContentDescription = false,
        )
        Text(
            text = text,
            modifier = Modifier.weight(1f, fill = false),
            style = metadataStyle,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private fun translationRowStateFor(message: Message, translationAvailable: Boolean): TranslationRowState? = when {
    // Toggling a persisted translation is just a DB flag flip — offer it even when
    // the translation engine is no longer available for the current locale.
    message.translatedText != null ->
        if (message.showTranslated) TranslationRowState.ShowOriginal else TranslationRowState.ShowTranslation

    !translationAvailable || message.text.isBlank() -> null

    else -> TranslationRowState.Translate
}

@Composable
private fun OriginalMessageSnippet(
    message: Message,
    ourNode: Node,
    onNavigateToOriginalMessage: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val originalMessage = message.originalMessage
    if (originalMessage != null && originalMessage.packetId != 0) {
        val originalMessageNode = if (originalMessage.fromLocal) ourNode else originalMessage.node
        // Same node-tinted treatment as the bubble (keeps onSurface text AA), but at the emphasized tint so the quoted
        // header still reads as distinct from the bubble body below it.
        val replyContainerColor =
            nodeTintedContainer(Color(originalMessageNode.colors.second), fraction = NODE_TINT_EMPHASIZED)
        val replyContentColor = MaterialTheme.colorScheme.onSurface
        // The quote is a small rounded block set inside the bubble: a tint of the quoted node's colour, the same soft
        // gradient as the buttons and an outline in that colour, so it matches the look of the rest of the app.
        val quoteShape = RoundedCornerShape(REPLY_QUOTE_CORNER_DP.dp)
        Box(modifier = modifier.fillMaxWidth().padding(start = 6.dp, top = 6.dp, end = 6.dp)) {
            Surface(
                modifier =
                Modifier.fillMaxWidth()
                    .styledControl(quoteShape)
                    .clickable { onNavigateToOriginalMessage(originalMessage.packetId) }
                    // clickable makes this its own a11y node, so the bubble's isSensitiveData doesn't reach it
                    .semantics { isSensitiveData = true },
                contentColor = replyContentColor,
                color = replyContainerColor.copy(alpha = REPLY_QUOTE_ALPHA),
                shape = quoteShape,
                border = nodeBorderStroke(Color(originalMessageNode.colors.second), active = true),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        MeshtasticIcons.FormatQuote,
                        contentDescription = stringResource(Res.string.reply),
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = originalMessageNode.user.short_name,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = originalMessage.text,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

private const val REPLY_QUOTE_ALPHA = 0.7f
private const val REPLY_QUOTE_CORNER_DP = 10

/** Full-screen, dark-backdrop viewer for a chat image — tap the image, the close button, or outside to dismiss. */
@Composable
private fun FullScreenImageViewer(imageUrl: String, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        var scale by remember(imageUrl) { mutableStateOf(1f) }
        var offset by remember(imageUrl) { mutableStateOf(Offset.Zero) }
        // MT_SW: the picture comes and goes with the fade of our full-screen windows.
        val fade = rememberWindowFade()
        val leave = { fade.close(onDismiss) }
        Box(
            modifier =
            Modifier.fillMaxSize()
                .then(fade.modifier)
                .background(Color.Black)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = leave,
                ),
            contentAlignment = Alignment.Center,
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalPlatformContext.current).data(imageUrl).build(),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier =
                Modifier.fillMaxSize()
                    .graphicsLayer(scaleX = scale, scaleY = scale, translationX = offset.x, translationY = offset.y)
                    .pointerInput(imageUrl) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            scale = (scale * zoom).coerceIn(1f, 5f)
                            offset = if (scale > 1f) offset + pan else Offset.Zero
                        }
                    }
                    .pointerInput(imageUrl) {
                        detectTapGestures(
                            onDoubleTap = {
                                scale = 1f
                                offset = Offset.Zero
                            },
                        )
                    },
            )
            // MT_SW: save stands right beside the cross; for the left-handed both are at the left and change places.
            val close: @Composable () -> Unit = {
                IconButton(onClick = leave) {
                    Icon(
                        imageVector = MeshtasticIcons.Close,
                        contentDescription = stringResource(Res.string.close),
                        tint = Color.White,
                    )
                }
            }
            val left = buttonsOnLeft()
            Row(modifier = Modifier.align(crossCorner()).padding(16.dp)) {
                if (left) close()
                SaveImageButton(imageUrl = imageUrl)
                if (!left) close()
            }
        }
    }
}

/** Downloads [imageUrl]'s bytes and hands them to the platform's save-file flow; shows a spinner while working. */
@Composable
private fun SaveImageButton(imageUrl: String, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    val imageSaver = rememberImageSaver()
    var isSaving by remember(imageUrl) { mutableStateOf(false) }
    IconButton(
        modifier = modifier,
        enabled = !isSaving,
        onClick = {
            isSaving = true
            scope.launch {
                val downloaded = downloadImageBytes(imageUrl)
                isSaving = false
                if (downloaded == null) {
                    Logger.e { "SaveImageButton: failed to download image: $imageUrl" }
                } else {
                    val timestamp = Clock.System.now().toEpochMilliseconds()
                    val ext = downloaded.mimeType.toImageFileExtension()
                    imageSaver.save(downloaded.bytes, "meshtastic_$timestamp.$ext", downloaded.mimeType)
                }
            }
        },
    ) {
        if (isSaving) {
            ProgressSpinner(size = 20.dp, color = Color.White)
        } else {
            Icon(
                imageVector = MeshtasticIcons.Save,
                contentDescription = stringResource(Res.string.msg_save_photo),
                tint = Color.White,
            )
        }
    }
}

/** Turns a mute length into an end time; "always" stays [Long.MAX_VALUE] instead of overflowing. */
private fun Long.toUntilMillis(): Long = if (this == Long.MAX_VALUE) this else nowMillis + this

private const val BUBBLE_PERCENT = 100f
private const val BUBBLE_MIN_ALPHA = 0.12f

/** MT_SW: under a message that carries a shared hike: reads it into the own hikes, where the map replays it. */
@Composable
private fun HikeLinkButton(url: String, senderNum: Int) {
    val importer: HikeImporter = remember { graphAccessor<FeatureMessagingCommonMainMtswAccessors>().hikeImporter }
    val scope = rememberCoroutineScope()
    // -1: not started, 0..: files done, DONE: saved.
    var done by remember(url) { mutableStateOf(NOT_STARTED) }
    var total by remember(url) { mutableStateOf(0) }
    Row(
        modifier = Modifier.padding(top = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        SwapMotion(done, contentKey = { minOf(it, 0) to (it == DONE) }) { shown ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                when (shown) {
                    NOT_STARTED ->
                        TextButton(
                            onClick = {
                                done = 0
                                Logger.i { "Wędrówki: odbieranie z wiadomości" }
                                scope.launch {
                                    try {
                                        val id =
                                            importer.import(url, senderNum) { d, t ->
                                                done = d
                                                total = t
                                            }
                                        HikeImportRequest.pendingReplay.value = id
                                        done = DONE
                                    } catch (e: CancellationException) {
                                        throw e
                                    } catch (e: Exception) {
                                        Logger.w { "Wędrówki: odbieranie nie udało się: ${e.message}" }
                                        done = NOT_STARTED
                                    }
                                }
                            },
                        ) {
                            Text(stringResource(Res.string.trips_import_button))
                        }

                    DONE ->
                        Text(
                            text = stringResource(Res.string.trips_import_done),
                            style = MaterialTheme.typography.bodySmall,
                        )

                    else -> {
                        ProgressSpinner(size = 14.dp)
                        Text(
                            text = stringResource(Res.string.trips_import_progress, done, total),
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }
            }
        }
    }
}

private const val NOT_STARTED = -1
private const val DONE = -2
