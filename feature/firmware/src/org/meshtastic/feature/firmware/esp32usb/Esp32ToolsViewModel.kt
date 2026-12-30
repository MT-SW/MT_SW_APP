/*
 * Copyright (c) 2026 MT_SW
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

package org.meshtastic.feature.firmware.esp32usb

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import co.touchlab.kermit.Logger
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.binding
import dev.zacsweers.metrox.viewmodel.ViewModelKey
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.meshtastic.core.common.util.CommonUri
import org.meshtastic.core.common.util.NO_DEVICE_SELECTED
import org.meshtastic.core.repository.RadioController
import org.meshtastic.core.repository.RadioPrefs
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.core.repository.selectedDevice
import org.meshtastic.feature.firmware.FirmwareFileHandler
import org.meshtastic.feature.firmware.FirmwareUsbManager
import org.meshtastic.sdk.firmwareupdate.MeshLink
import kotlin.time.Clock

private const val PORT_RELEASE_MS = 1_500L
private const val MONITOR_READ_MS = 200L
private const val MONITOR_MAX_CHARS = 20_000
private const val RESET_PULSE_MS = 100L

private val CHIP_NAMES =
    mapOf(0 to "ESP32", 2 to "ESP32-S2", 5 to "ESP32-C3", 9 to "ESP32-S3", 12 to "ESP32-C2", 13 to "ESP32-C6")

/** Not a data class, so that two backups are never compared byte by byte. */
class Esp32Backup(val bytes: ByteArray)

data class Esp32ToolsState(
    val busy: Boolean = false,
    val progress: Float = 0f,
    val chip: String? = null,
    val flashMegabytes: Long? = null,
    val partitions: List<Esp32Partition> = emptyList(),
    val backup: Esp32Backup? = null,
    val monitor: String? = null,
    val failed: Boolean = false,
    val erased: Boolean = false,
)

/** Chip information, full memory backup and serial monitor for an ESP32 on the cable. */
@ViewModelKey
@ContributesIntoMap(AppScope::class, binding<ViewModel>())
class Esp32ToolsViewModel(
    private val usbManager: FirmwareUsbManager,
    private val fileHandler: FirmwareFileHandler,
    private val meshLink: MeshLink,
    private val radioPrefs: RadioPrefs,
    private val radioController: RadioController,
    private val uiPrefs: UiPrefs,
) : ViewModel() {
    val state: StateFlow<Esp32ToolsState>
        field = MutableStateFlow(Esp32ToolsState())

    val autoBackup = uiPrefs.esp32AutoBackup

    private var job: Job? = null

    /** The port chosen by hand when no device is connected; null while the port of the connected device is used. */
    private var standalonePort: String? = null

    fun useStandalonePort(portKey: String?) {
        standalonePort = portKey
    }

    fun setAutoBackup(enabled: Boolean) {
        Logger.i { "ESP32 tools: automatic backup=$enabled" }
        uiPrefs.setEsp32AutoBackup(enabled)
    }

    fun readInfo() = withLoader { loader ->
        val partitions = loader.readPartitions()
        val detected = loader.detectFlashSize()
        state.value =
            state.value.copy(
                chip = loader.chipId?.let { CHIP_NAMES[it] },
                flashMegabytes = (detected ?: partitions.takeIf { it.isNotEmpty() }?.let { flashSizeFor(it) })?.shr(20),
                partitions = partitions,
            )
    }

    fun readBackup() = withLoader { loader ->
        val partitions = loader.readPartitions()
        val size =
            loader.detectFlashSize()
                ?: partitions.takeIf { it.isNotEmpty() }?.let { flashSizeFor(it) }
                ?: throw Esp32LoaderException("flash size unknown")
        loader.setFlashSize(size)
        val bytes =
            loader.readFlash(0, size.toInt()) {
                state.value = state.value.copy(progress = it)
            }
        state.value = state.value.copy(backup = Esp32Backup(bytes))
    }

    /** Erases everything, after saving the settings partitions when automatic backups are on. */
    fun eraseFlash() = withLoader { loader ->
        if (uiPrefs.esp32AutoBackup.value) {
            val stamp = Clock.System.now().epochSeconds
            for (partition in settingsPartitions(loader.readPartitions())) {
                val bytes = loader.readFlash(partition.offset, partition.size.toInt()) {}
                fileHandler.storeBackup(backupName(stamp, partition), bytes)
            }
        }
        loader.eraseFlash()
        state.value = state.value.copy(erased = true)
        Logger.i { "ESP32 tools: flash erased" }
    }

    fun saveBackup(destination: CommonUri) {
        val bytes = state.value.backup?.bytes ?: return
        viewModelScope.launch {
            try {
                fileHandler.writeBytes(bytes, destination)
                Logger.i { "ESP32 tools: backup saved, size=${bytes.size}" }
                state.value = state.value.copy(backup = null)
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.e(e) { "ESP32 tools: saving the backup failed" }
                state.value = state.value.copy(failed = true)
            }
        }
    }

    fun startMonitor() = withPort { port ->
        // Restart the device so that its start-up messages show.
        port.setControlLines(dtr = false, rts = true)
        delay(RESET_PULSE_MS)
        port.setControlLines(dtr = false, rts = false)
        state.value = state.value.copy(monitor = "")
        while (currentCoroutineContext().isActive) {
            val chunk = port.read(MONITOR_READ_MS)
            if (chunk.isNotEmpty()) {
                val text = (state.value.monitor.orEmpty() + chunk.decodeToString()).takeLast(MONITOR_MAX_CHARS)
                state.value = state.value.copy(monitor = text)
            }
        }
    }

    fun stopMonitor() {
        job?.cancel()
        state.value = state.value.copy(monitor = null, busy = false)
    }

    private fun withLoader(block: suspend (Esp32RomLoader) -> Unit) = withPort { port ->
        val loader = Esp32RomLoader(port)
        loader.connect()
        loader.startStub()
        block(loader)
        loader.finish()
    }

    private fun withPort(block: suspend (Esp32SerialPort) -> Unit) {
        if (job?.isActive == true) return
        val portKey = standalonePort ?: radioPrefs.selectedDevice?.identity
        val address = radioPrefs.devAddr.value.takeIf { standalonePort == null }
        job = viewModelScope.launch {
            state.value = state.value.copy(busy = true, failed = false, erased = false, progress = 0f)
            var port: Esp32SerialPort? = null
            try {
                // The app holds the port while connected to the device.
                meshLink.release()
                delay(PORT_RELEASE_MS)
                port = portKey?.let { usbManager.openEsp32Port(it) }
                if (port == null) {
                    Logger.w { "ESP32 tools: no port" }
                    state.value = state.value.copy(failed = true)
                } else {
                    block(port)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                Logger.e(e) { "ESP32 tools: failed" }
                state.value = state.value.copy(failed = true)
            } finally {
                port?.close()
                // Taken back only when nothing else was chosen meanwhile.
                val selected = radioPrefs.devAddr.value
                if (address != null && (selected == null || selected == NO_DEVICE_SELECTED || selected == address)) {
                    radioController.setDeviceAddress(address)
                } else if (address != null) {
                    Logger.i { "ESP32 tools: another radio is selected, it stays" }
                }
                state.value = state.value.copy(busy = false)
            }
        }
    }
}
