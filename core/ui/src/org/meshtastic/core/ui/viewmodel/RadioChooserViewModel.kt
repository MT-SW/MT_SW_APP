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
package org.meshtastic.core.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.meshtastic.core.common.database.DatabaseManager
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.profile.PlaceView
import org.meshtastic.core.common.profile.RadioClaimControls
import org.meshtastic.core.common.profile.RadioLink
import org.meshtastic.core.common.profile.SharedPlace
import org.meshtastic.core.common.util.isValidDeviceAddress
import org.meshtastic.core.common.util.normalizeAddress
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.model.Node
import org.meshtastic.core.model.UiOptions
import org.meshtastic.core.repository.DeviceBadge
import org.meshtastic.core.repository.NodeRepository
import org.meshtastic.core.repository.RadioBackgroundMonitor
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.RadioSlot
import org.meshtastic.core.repository.RadioSlotsPrefs
import org.meshtastic.core.repository.ServiceRepository
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.repository.badgeFor
import org.meshtastic.sdk.ConnectionState

/** What a saved radio is doing in the chooser of the top bar. */
enum class RadioStatus {
    Connected,
    Connecting,
    Disconnected,
}

/**
 * One saved radio and its state. [active] is the radio the screens show (the one in use); a radio that is connected but
 * not [active] is kept connected in the background. [off] is true after the user disconnected it.
 */
data class RadioChoice(
    val id: Int,
    val name: String?,
    val address: String,
    val selected: Boolean,
    val status: RadioStatus,
    val active: Boolean = false,
    val off: Boolean = false,
    /** Short name and node number of the device, for its coloured plate (null while not known yet). */
    val shortName: String? = null,
    val nodeNum: Int? = null,
    /** New messages that reached this device in the background since it was last shown. */
    val unread: Int = 0,
    /** What the device is doing while it connects in the background (config, channels, node list); null when done. */
    val progress: String? = null,
    /** The steps and retry countdown while it connects in the background (the same the main card shows). */
    val connectionState: ConnectionState? = null,
    /** MT_SW: another window or tab has the device, so it cannot be chosen or connected here. */
    val openElsewhere: Boolean = false,
    /** MT_SW: which other window shows it; None while none does. */
    val shownIn: PlaceView = PlaceView.None,
    /** MT_SW: a window is being opened for it; this one keeps it until that one is ready. */
    val opening: Boolean = false,
)

private data class OtherWindows(
    val elsewhere: Set<String>,
    val links: Map<String, RadioLink>,
    val places: List<SharedPlace>,
    val opening: Set<String>,
)

/**
 * The radio chooser of the top bar: up to [RadioSlotsPrefs.MAX_SLOTS] saved radios, the number of connected ones and
 * whether the selected radio dropped. [dropped] is true after a connected radio went away by itself, until it is
 * connected again (a radio the user disconnected or replaced, or one never connected, is not "dropped").
 */
data class RadioChooserState(
    val radios: List<RadioChoice> = emptyList(),
    val connectedCount: Int = 0,
    val dropped: Boolean = false,
    val canAdd: Boolean = true,
    /** New messages on the devices that are not shown; the circle near the icon of the top bar. */
    val unreadTotal: Int = 0,
    /** The plate of every device whose own database could be read, by address (also the unsaved ones). */
    val badges: Map<String, org.meshtastic.core.repository.DeviceBadge> = emptyMap(),
)

/**
 * Keeps the saved radios in step with the address the app connects to, and carries out the actions of the chooser and
 * of the connection card (choose, connect, disconnect, remove). One radio is in use (the screens show it); the other
 * saved radios stay connected in the background while that is allowed, so choosing another radio does not disconnect
 * the first one. Their databases stay separate.
 */
@Suppress("LongParameterList", "TooManyFunctions") // One action for each thing the saved radios can do.
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class RadioChooserViewModel(
    private val slotsPrefs: RadioSlotsPrefs,
    private val radioPrefs: RadioPrefs,
    private val radioController: RadioController,
    private val serviceRepository: ServiceRepository,
    private val background: RadioBackgroundMonitor,
    private val uiPrefs: UiPrefs,
    nodeRepository: NodeRepository,
    databaseManager: DatabaseManager,
) : ViewModel() {

    // True after a change the user asked for (disconnect, another radio, removal): the disconnection that follows is
    // expected and is not a dropped radio. Cleared when a radio is connected again.
    private var expectedChange = false
    private var lastLoggedOverview = ""

    // True from the moment a connected radio drops by itself until it is connected again, or the list is opened.
    private val dropped = MutableStateFlow(false)

    // The node of each device as the connection card finds it: the node number recorded for the address, looked up in
    // the node list in use. The plate takes it first, so the top bar, the list and the menus show the same name.
    private val knownNodes =
        combine(databaseManager.localNodeNums, nodeRepository.nodeDBbyNum) { nums, nodes -> nums to nodes }

    private val plates =
        combine(background.badges, background.unreadByAddress, nodeRepository.ourNodeInfo, knownNodes) {
                badges,
                unread,
                ours,
                known,
            ->
            Plates(badges, unread, ours, known.first, known.second)
        }

    // MT_SW: what the other windows and tabs have and what they do with it.
    private val windows =
        combine(
            RadioClaimControls.elsewhere,
            RadioClaimControls.current?.links ?: RadioClaimControls.noLinks,
            RadioClaimControls.current?.places ?: RadioClaimControls.noPlaces,
            RadioClaimControls.opening,
        ) { elsewhere, links, places, opening ->
            OtherWindows(elsewhere, links, places, opening)
        }

    val state: StateFlow<RadioChooserState> =
        combine(
            combine(slotsPrefs.slots, slotsPrefs.selectedId, slotsPrefs.offIds) { slots, selectedId, off ->
                Triple(slots, selectedId, off)
            },
            radioPrefs.devAddr,
            serviceRepository.connectionState,
            combine(background.connectedAddresses, background.progressByAddress, background.statusByAddress) {
                    q,
                    g,
                    t,
                ->
                Triple(q, g, t)
            },
            combine(dropped, plates, uiPrefs.uiOptions, windows) { d, p, o, w -> Triple(d, p, o to w) },
        ) {
                (slots, selectedId, off),
                address,
                connection,
                (quiet, steps, statuses),
                (droppedByItself, plate, optionsAndWindows),
            ->
            val (options, otherWindows) = optionsAndWindows
            val (elsewhere, links, places) = otherWindows
            val opening = otherWindows.opening
            val backgroundOn = UiOptions(options)[UiOptions.RADIO_BACKGROUND] == 1
            val badges = plate.badges
            val unread = plate.unread
            val ours = plate.ours
            val recorded = plate.recorded
            val nodeDb = plate.nodes
            val activeId = slots.firstOrNull { it.address == address }?.id ?: selectedId
            val saved = slots.map { slot ->
                val active = slot.id == activeId && isValidDeviceAddress(address)
                val plate = plateOf(slot.address, active, ours, badges, knownPlates, recorded, nodeDb)
                val key = RadioClaimControls.key(slot.address)
                val taken = key in elsewhere
                RadioChoice(
                    id = slot.id,
                    name = slot.name,
                    address = slot.address,
                    selected = slot.id == selectedId,
                    status =
                    when {
                        // What the window that has it says; on the way there or back it is connecting.
                        taken -> links[key]?.takeIf { key in elsewhere }.toStatus()

                        active -> connection.toStatus()

                        slot.address in quiet -> RadioStatus.Connected

                        // Switched on and being connected in the background (retries until it answers).
                        backgroundOn && slot.id !in off -> RadioStatus.Connecting

                        else -> RadioStatus.Disconnected
                    },
                    active = active,
                    off = slot.id in off,
                    shortName = plate?.shortName,
                    nodeNum = plate?.nodeNum,
                    // Messages of a device open elsewhere are read there.
                    unread = if (active || taken) 0 else unread[slot.address] ?: 0,
                    progress = if (active) null else steps[slot.address],
                    connectionState = if (active) null else statuses[slot.address],
                    openElsewhere = taken,
                    opening = key in opening,
                    shownIn = if (taken) PlaceView.OtherWindow else PlaceView.None,
                )
            }
            // MT_SW: a separate window shows the places of the main one, its own device under the same number.
            val choices = if (places.isEmpty()) saved else asMainPlaces(saved, places)
            val overview =
                choices.joinToString(", ") {
                    "${it.id}:${it.status.name}${if (it.active) "*" else ""}${if (it.off) "(off)" else ""}"
                } +
                    " selected=${selectedId ?: "none"} address=${if (isValidDeviceAddress(
                            address,
                        )
                    ) {
                        "set"
                    } else {
                        "none"
                    }}"
            if (overview != lastLoggedOverview) {
                lastLoggedOverview = overview
                Logger.d { "Device list: places $overview" }
            }
            RadioChooserState(
                radios = choices,
                connectedCount = choices.count { it.status == RadioStatus.Connected && !it.openElsewhere },
                dropped = droppedByItself && isValidDeviceAddress(address),
                canAdd = places.isEmpty() && slots.size < RadioSlotsPrefs.MAX_SLOTS,
                unreadTotal = choices.sumOf { it.unread },
                badges = badges,
            )
        }
            .distinctUntilChanged()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), RadioChooserState())

    // The last plate seen for each device, so that a device keeps its plate while the one of its own database is read.
    private val knownPlates = mutableMapOf<String, DeviceBadge>()

    private val switchingState = MutableStateFlow(false)

    /**
     * True while the app changes to showing another device (all screens): the waiting screen covers the content until
     * the new device is connected and its data is shown, at least for a moment so that it never flickers.
     */
    val switching: StateFlow<Boolean> = switchingState.asStateFlow()

    private fun watchSwitching() {
        viewModelScope.launch {
            var previous: String? = null
            radioPrefs.devAddr.collect { address ->
                val before = previous
                previous = address
                if (
                    before != null && before != address && isValidDeviceAddress(before) && isValidDeviceAddress(address)
                ) {
                    switchingState.value = true
                    launch {
                        delay(SWITCH_MIN_MS)
                        withTimeoutOrNull(SWITCH_MAX_MS) {
                            serviceRepository.connectionState.first { it is ConnectionState.Connected }
                        }
                        switchingState.value = false
                    }
                }
            }
        }
    }

    init {
        watchSwitching()
        followMainPlaces()
        // MT_SW: the other windows show what this one's devices are doing.
        RadioClaimControls.current?.let { claims ->
            viewModelScope.launch {
                state.collect { chooser ->
                    val own = chooser.radios.filterNot { it.openElsewhere }
                    claims.publish(own.associate { RadioClaimControls.key(it.address) to it.status.toLink() })
                    if (AppProfiles.isMain) claims.publishPlaces(chooser.radios.map { it.toPlace() })
                }
            }
        }
        // The plate of the device in use is read from its own database as soon as it is shown and again when it is
        // connected (its own node is stored then), not only on the slow round of the background collector.
        viewModelScope.launch {
            combine(radioPrefs.devAddr, serviceRepository.connectionState) { address, connection ->
                address to connection
            }
                .distinctUntilChanged()
                .collect { (address, _) ->
                    if (address != null && isValidDeviceAddress(address)) {
                        delay(BADGE_READ_DELAY_MS)
                        background.readBadge(address)
                    }
                }
        }
        // Every radio the app connects to is remembered; the one in use is the selected one. A radio that is already
        // saved only gets its name refreshed; when all places are taken, the selected radio's place is reused.
        // Devices saved earlier with the same name (the old switch wrote the name of the device shown before): a
        // network device gets its address back as the name, any other duplicate loses the wrong name.
        // A Bluetooth or USB device saved with the network address of another one as its name loses it.
        viewModelScope.launch {
            val all = slotsPrefs.slots.first()
            all.filter { !it.address.startsWith(NETWORK_PREFIX) && it.name?.matches(IP_NAME) == true }
                .forEach {
                    Logger.i { "Urządzenia: miejsce ${it.id} miało nazwę innego urządzenia sieciowego, usunięta" }
                    slotsPrefs.put(it.address, null, it.id)
                }
            val slots = slotsPrefs.slots.first()
            val seen = mutableSetOf<String>()
            for (slot in slots) {
                val name = slot.name?.takeIf { it.isNotBlank() }
                if (name != null && !seen.add(name)) {
                    val fixed = if (slot.address.startsWith(NETWORK_PREFIX)) slot.address.drop(1) else null
                    slotsPrefs.put(slot.address, fixed, slot.id)
                }
            }
        }
        viewModelScope.launch {
            var lastAddress: String? = null
            combine(radioPrefs.devAddr, radioPrefs.devName) { address, name -> address to name }
                .distinctUntilChanged()
                .collect { (address, name) ->
                    // The name is written just before the address, so a change of the name alone still belongs to
                    // the radio that was in use: it must not rename that radio.
                    val changed = address != lastAddress
                    lastAddress = address
                    if (changed && address != null && isValidDeviceAddress(address)) {
                        // The device is shown now: its count of new messages starts again.
                        background.clearUnread(address)
                        remember(address, name)
                    }
                }
        }
        // A radio that was connected and then went away by itself is a dropped one. One that was never connected (the
        // app just started, the radio is off) or that the user disconnected or replaced is not: no signal for those.
        viewModelScope.launch {
            var wasConnected = false
            var connectedAddress: String? = null
            serviceRepository.connectionState.collect { connection ->
                when (connection) {
                    is ConnectionState.Connected -> {
                        wasConnected = true
                        connectedAddress = radioPrefs.devAddr.value
                        expectedChange = false
                        dropped.value = false
                    }

                    // A lost link reads as reconnecting, one given up on as failed.
                    is ConnectionState.Reconnecting,
                    is ConnectionState.Failed,
                    is ConnectionState.Disconnected,
                    -> {
                        // A switch to another device (also from a notification) is not a drop.
                        val switched = radioPrefs.devAddr.value != connectedAddress
                        if (wasConnected && !expectedChange && !switched) dropped.value = true
                        wasConnected = false
                    }

                    else -> Unit
                }
            }
        }
    }

    private suspend fun remember(address: String, name: String?) {
        val key = normalizeAddress(address)
        val known = slotsPrefs.slots.value.firstOrNull { normalizeAddress(it.address) == key }
        // The place picked on the connection card counts only for the pick that was just made.
        val target = slotsPrefs.nextPick()
        slotsPrefs.clearNextPick()
        val id =
            when {
                // A device picked for a place is saved in exactly that place, over what was there; when it was saved
                // in another place, it moves (it is never saved twice). A saved device keeps its name.
                target != null -> {
                    Logger.i { "Urządzenia: nowe urządzenie zapisane w miejscu $target wybranym na karcie" }
                    slotsPrefs.put(address, known?.name?.takeIf { it.isNotBlank() } ?: name, target)
                }

                // The same radio is never saved twice. A saved device keeps its name: when the app only switches to
                // it, the stored name is still the one of the device that was shown before.
                known != null -> slotsPrefs.put(address, known.name?.takeIf { it.isNotBlank() } ?: name, known.id)

                // A new device without a pick takes the place that is selected now (it replaces what was there); only
                // when nothing is selected it takes a free place.
                else -> {
                    val selected = slotsPrefs.selectedId.value
                    Logger.i { "Urządzenia: nowe urządzenie bez wyboru miejsca, miejsce ${selected ?: "wolne"}" }
                    if (selected != null) slotsPrefs.put(address, name, selected) else slotsPrefs.put(address, name)
                }
            }
        id?.let {
            slotsPrefs.setOff(it, false)
            slotsPrefs.select(it)
        }
    }

    /**
     * Says which place the next radio picked from the list goes to: always [id], the place shown on the connection
     * card, whether it is free or taken (the new radio replaces what was there). Called by the connection card just
     * before a device is picked; valid for that pick only.
     */
    fun targetForNextPick(id: Int) {
        slotsPrefs.pickForNext(id)
        Logger.d { "Urządzenia: na karcie wybrano miejsce $id dla następnego urządzenia" }
    }

    /** Reads the plate of the device at [address] from its own database, for a device that is not saved. */
    fun readBadge(address: String) {
        viewModelScope.launch { background.readBadge(address) }
    }

    /** Makes the saved radio [id] the one in use. The radio that was in use stays connected in the background. */
    fun choose(id: Int) {
        val slot = slotsPrefs.slots.value.firstOrNull { it.id == id } ?: return
        if (RadioClaimControls.isElsewhere(slot.address)) return
        Logger.i { "Connect or use tapped: place ${slot.id}, shown=${slot.address == radioPrefs.devAddr.value}" }
        viewModelScope.launch {
            slotsPrefs.setOff(slot.id, false)
            slotsPrefs.select(slot.id)
            if (slot.address != radioPrefs.devAddr.value) {
                expectChange()
                // The name is written before the address, so the device being shown starts with its own name.
                radioPrefs.setDevName(slot.name)
            }
            radioController.setDeviceAddress(slot.address)
        }
    }

    /**
     * Connects the saved radio [id] in the background: it is switched on and the background connections take it up,
     * while the device that is shown stays as it is (no waiting screen, no change of the data). Only when no device is
     * shown at all does it become the shown one. Showing it is done by the user with [choose].
     */
    @Suppress("ReturnCount") // Each early return is a reason not to connect in the background.
    fun connect(id: Int) {
        val slot = slotsPrefs.slots.value.firstOrNull { it.id == id } ?: return
        if (RadioClaimControls.isElsewhere(slot.address)) return
        val backgroundOn = UiOptions(uiPrefs.uiOptions.value)[UiOptions.RADIO_BACKGROUND] == 1
        if (!backgroundOn || !isValidDeviceAddress(radioPrefs.devAddr.value)) {
            choose(id)
            return
        }
        Logger.i { "Connect tapped: place ${slot.id}, in the background" }
        viewModelScope.launch { slotsPrefs.setOff(slot.id, false) }
    }

    /**
     * Disconnects the saved radio [id] (in use or in the background); it stays saved and stays off until connected.
     * When the one in use was connected and is disconnected, another saved radio that is connected right now takes its
     * place. A radio that is off or only trying to connect is never taken up, and stopping a connection attempt keeps
     * the same place on the card.
     */
    fun disconnect(id: Int) {
        val slot = slotsPrefs.slots.value.firstOrNull { it.id == id } ?: return
        // The place counts as shown exactly as the card draws it (see isShown), so a stop is never ignored.
        val shown = isShown(slot, radioPrefs.devAddr.value, slotsPrefs.slots.value, slotsPrefs.selectedId.value)
        val tappedAt = nowMillis
        Logger.i {
            "Disconnect tapped: place ${slot.id}, shown=$shown, " +
                "sameAddress=${slot.address == radioPrefs.devAddr.value}, " +
                "state=${serviceRepository.connectionState.value::class.simpleName}"
        }
        viewModelScope.launch {
            slotsPrefs.setOff(slot.id, true)
            if (shown) {
                val wasConnected = serviceRepository.connectionState.value is ConnectionState.Connected
                expectChange()
                radioPrefs.setDevName(null)
                radioController.setDeviceAddress(NO_DEVICE)
                Logger.i { "Disconnect: place ${slot.id} stopped after ${nowMillis - tappedAt} ms" }
                val live = background.connectedAddresses.value
                val off = slotsPrefs.offIds.value
                val next =
                    slotsPrefs.slots.value
                        .firstOrNull { it.id != slot.id && it.id !in off && it.address in live }
                        .takeIf { wasConnected }
                Logger.i {
                    "Device list: place ${slot.id} disconnected (was connected=$wasConnected, " +
                        "other live links=${live.size}), place shown next=${next?.id ?: "none"}"
                }
                if (next != null) choose(next.id)
            }
        }
    }

    /** Forgets the saved radio [id]; a radio in use is disconnected first. */
    fun remove(id: Int) {
        val slot = slotsPrefs.slots.value.firstOrNull { it.id == id } ?: return
        viewModelScope.launch {
            if (slot.address == radioPrefs.devAddr.value) {
                expectChange()
                radioController.setDeviceAddress(NO_DEVICE)
            }
            slotsPrefs.remove(slot.id)
        }
    }

    /** The user has seen the signal (opened the list): it stops until the next time a radio drops. */
    fun acknowledgeDrop() {
        dropped.value = false
    }

    private fun expectChange() {
        expectedChange = true
        dropped.value = false
    }

    /** MT_SW: in a separate window the own device keeps the number the main window has for it. */
    private fun followMainPlaces() {
        val places = RadioClaimControls.current?.places ?: return
        if (AppProfiles.isMain) return
        viewModelScope.launch {
            combine(places, slotsPrefs.slots) { theirs, own -> theirs to own }
                .collect { (theirs, own) ->
                    val keys = theirs.map { RadioClaimControls.key(it.address) }.toSet()
                    val numbers = theirs.map { it.id }.toSet()
                    own.forEach { slot ->
                        val key = RadioClaimControls.key(slot.address)
                        val place = theirs.firstOrNull { RadioClaimControls.key(it.address) == key }
                        // A device only this window has leaves the numbers the main one uses.
                        val target =
                            place?.id
                                ?: slot.id.takeIf { it !in numbers }
                                ?: ((1..RadioSlotsPrefs.MAX_SLOTS) - numbers - own.map { it.id }.toSet()).firstOrNull()
                        val there = own.firstOrNull { it.id == target }
                        val free = there == null || RadioClaimControls.key(there.address) in keys
                        if (target != null && target != slot.id && free) {
                            val _ = slotsPrefs.put(slot.address, slot.name, target)
                        }
                    }
                }
        }
    }

    private fun asMainPlaces(saved: List<RadioChoice>, places: List<SharedPlace>): List<RadioChoice> {
        val own = saved.filterNot { it.openElsewhere }.associateBy { RadioClaimControls.key(it.address) }
        val shown = places.map { place ->
            val key = RadioClaimControls.key(place.address)
            own[key]?.copy(id = place.id)
                ?: RadioChoice(
                    id = place.id,
                    name = place.name,
                    address = place.address,
                    selected = false,
                    // The main window has every link, so what it says is how things are.
                    status = place.link.toStatus(),
                    active = false,
                    off = true,
                    shortName = place.shortName,
                    nodeNum = place.nodeNum,
                    openElsewhere = true,
                    shownIn = place.view,
                )
        }
        // A device only this window has takes a number the main one leaves empty.
        val keys = places.map { RadioClaimControls.key(it.address) }.toSet()
        val numbers = places.map { it.id }.toSet()
        val extra = own.filterKeys { it !in keys }.values.filterNot { it.id in numbers }
        return (shown + extra).sortedBy { it.id }
    }

    private fun RadioChoice.toPlace(): SharedPlace {
        val view =
            when {
                openElsewhere -> PlaceView.OtherWindow
                active -> PlaceView.MainWindow
                else -> PlaceView.None
            }
        return SharedPlace(id, address, name, shortName, nodeNum, status.toLink(), view)
    }

    private fun RadioLink?.toStatus(): RadioStatus = when (this) {
        RadioLink.Connected -> RadioStatus.Connected

        RadioLink.Disconnected -> RadioStatus.Disconnected

        RadioLink.Connecting,
        null,
        -> RadioStatus.Connecting
    }

    private fun RadioStatus.toLink(): RadioLink = when (this) {
        RadioStatus.Connected -> RadioLink.Connected
        RadioStatus.Connecting -> RadioLink.Connecting
        RadioStatus.Disconnected -> RadioLink.Disconnected
    }

    private fun ConnectionState.toStatus(): RadioStatus = when (this) {
        is ConnectionState.Connected -> RadioStatus.Connected

        is ConnectionState.Connecting,
        is ConnectionState.Configuring,
        is ConnectionState.Reconnecting,
        -> RadioStatus.Connecting

        else -> RadioStatus.Disconnected
    }

    private companion object {
        const val NO_DEVICE = "n"
        const val NETWORK_PREFIX = "t"
        val IP_NAME = Regex("""\d{1,3}(\.\d{1,3}){3}(:\d+)?""")
        const val STOP_TIMEOUT_MS = 5_000L
        const val SWITCH_MIN_MS = 700L
        const val BADGE_READ_DELAY_MS = 800L
        const val SWITCH_MAX_MS = 20_000L
    }
}

/**
 * The plate of the device at [address], always taken from the database of that device: the live node of the device in
 * use only when it really is that device's node (right after a switch it can still be the previous device's node),
 * otherwise the plate read from its own database, otherwise the last one seen.
 */
private data class Plates(
    val badges: Map<String, DeviceBadge>,
    val unread: Map<String, Int>,
    val ours: Node?,
    val recorded: Map<String, Int>,
    val nodes: Map<Int, Node>,
)

@Suppress("LongParameterList")
private fun plateOf(
    address: String,
    active: Boolean,
    ours: Node?,
    badges: Map<String, DeviceBadge>,
    knownPlates: MutableMap<String, DeviceBadge>,
    recorded: Map<String, Int>,
    nodes: Map<Int, Node>,
): DeviceBadge? {
    val key = normalizeAddress(address)
    val badge = badges.badgeFor(address)
    val live = ours?.takeIf { node ->
        active &&
            node.user.short_name.isNotBlank() &&
            (badge == null || badge.nodeNum == node.num) &&
            badges.none { (other, b) -> other != key && b.nodeNum == node.num }
    }
    // The same source as the connection card: the recorded node number of the device, found in the node list in use.
    val fromList =
        recorded[key]
            ?.let(nodes::get)
            ?.takeIf { it.user.short_name.isNotBlank() }
            ?.let {
                DeviceBadge(it.num, it.user.short_name)
            }
    val found =
        when {
            live != null -> DeviceBadge(live.num, live.user.short_name)
            fromList != null -> fromList
            badge != null && badge.shortName.isNotBlank() -> badge
            else -> knownPlates[key] ?: badge
        }
    if (found != null && found.shortName.isNotBlank()) knownPlates[key] = found
    return found
}

/**
 * True when [slot] is the place that the card shows as the one in use: the place whose address is in use, or, when the
 * address in use is not saved in any place (a USB port that changed its name), the selected place. The same rule as the
 * card's "active" mark, so what is drawn as connecting can always be stopped.
 */
private fun isShown(slot: RadioSlot, devAddr: String?, slots: List<RadioSlot>, selectedId: Int?): Boolean =
    isValidDeviceAddress(devAddr) &&
        (slot.address == devAddr || (slots.none { it.address == devAddr } && selectedId == slot.id))
