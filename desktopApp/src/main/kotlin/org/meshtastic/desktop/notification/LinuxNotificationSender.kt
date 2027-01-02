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
package org.meshtastic.desktop.notification

import co.touchlab.kermit.Logger
import com.sun.jna.Library
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.ptr.PointerByReference
import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.repository.Notification
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * JNA bindings for libnotify (libnotify.so / libnotify-4.so).
 *
 * Only the minimal API surface needed for fire-and-forget desktop notifications is exposed. See:
 * https://developer-old.gnome.org/libnotify/stable/
 *
 * **The GLib entry points below MUST stay on this interface.** They are deliberately resolved through the *libnotify*
 * handle rather than a separate `Native.load("gobject-2.0", ...)`. `dlsym()` on a library handle searches that library
 * *and its dependency chain*, and libnotify has a `DT_NEEDED` on `libgobject-2.0.so.0`/`libglib-2.0.so.0` — so this
 * guarantees we get the exact same GLib instance that libnotify itself is bound to.
 *
 * Loading `gobject-2.0` separately is NOT safe: a JVM process can easily have two distinct GLib copies mapped at once
 * (e.g. the JDK/Compose Desktop AWT stack drags in a bundled GTK3 + GLib, while libnotify binds to the system GLib).
 * Each copy owns a private `GType` registry, so freeing a `NotifyNotification` created by one copy with the other
 * copy's `g_object_unref()` walks the wrong registry and jumps through a null vtable slot — an immediate SIGSEGV at
 * `pc=0x0` inside `g_object_unref`, not a catchable exception.
 */
@Suppress("FunctionNaming", "FunctionParameterNaming", "ktlint:standard:function-naming")
private interface LibNotify : Library {
    fun notify_init(app_name: String): Boolean

    fun notify_notification_new(summary: String, body: String?, icon: String?): Pointer?

    fun notify_notification_set_urgency(notification: Pointer, urgency: Int)

    fun notify_notification_set_category(notification: Pointer, category: String)

    fun notify_notification_set_hint(notification: Pointer, key: String, value: Pointer?)

    fun notify_notification_show(notification: Pointer, error: PointerByReference?): Boolean

    fun notify_uninit()

    // --- GLib, resolved via libnotify's own dependency chain. See the KDoc above before touching these. ---

    fun g_object_unref(obj: Pointer)

    fun g_error_free(error: Pointer)

    fun g_variant_new_boolean(value: Boolean): Pointer

    fun g_variant_new_string(string: String): Pointer
}

/** JNA mapping of GLib's `GError` struct for extracting error diagnostics from libnotify. */
@Suppress("MagicNumber")
@Structure.FieldOrder("domain", "code", "message")
class GErrorStruct(p: Pointer?) : Structure(p) {
    @JvmField var domain: Int = 0

    @JvmField var code: Int = 0

    @JvmField var message: Pointer? = null

    init {
        if (p != null) read()
    }

    val errorMessage: String
        get() = message?.getString(0) ?: "unknown error"
}

private const val MAX_TAP_WAITERS = 5
private const val TAP_START_CHECK_MS = 800L

/** libnotify urgency levels matching `NotifyUrgency` enum. */
private object NotifyUrgency {
    const val LOW = 0
    const val NORMAL = 1
    const val CRITICAL = 2
}

/**
 * Sends notifications via libnotify on Linux, called directly through JNA.
 *
 * This avoids shelling out to `notify-send` and gives direct access to the notification daemon via D-Bus, providing
 * proper urgency, category, and sound suppression support.
 *
 * Requires `libnotify` (typically `libnotify4` or `libnotify.so.4`) to be installed on the system. Falls back
 * gracefully if the library cannot be loaded.
 */
class LinuxNotificationSender(
    private val appName: String = "MT_SW_APP",
    private val desktopEntry: String = appName.lowercase(),
) : NativeNotificationSender,
    AutoCloseable {

    /**
     * Cleared by [close]. Volatile so a [close] on the shutdown path is visible to any thread that is about to call
     * [send]; a send already past its null check will still complete against the old handle, which is why [close] is
     * documented as "once sends have stopped".
     */
    @Volatile private var lib: LibNotify?

    init {
        var loadedLib: LibNotify? = null
        try {
            loadedLib = Native.load("notify", LibNotify::class.java) as LibNotify
            if (loadedLib.notify_init(appName)) {
                Logger.i { "libnotify initialized for '$appName'" }
            } else {
                Logger.w { "notify_init('$appName') returned false" }
                loadedLib = null
            }
        } catch (e: UnsatisfiedLinkError) {
            Logger.w(e) { "libnotify not available — native Linux notifications disabled" }
            loadedLib = null
        }
        lib = loadedLib
    }

    /** Whether libnotify was successfully loaded and initialized. */
    val isAvailable: Boolean
        get() = lib != null

    @Suppress("ReturnCount")
    override fun send(notification: Notification): Boolean {
        val libnotify = lib ?: return false

        // A notification with a link (a message) goes through notify-send, which can report a tap on it.
        notification.deepLink?.let(NotificationDeepLinks::toUri)?.let { link ->
            if (sendWithTapAction(notification, link)) return true
        }

        val ptr =
            libnotify.notify_notification_new(
                notification.title,
                notification.message,
                null, // icon — could be set to an app icon path in the future
            )
                ?: run {
                    Logger.w { "notify_notification_new returned null" }
                    return false
                }

        applyMetadata(libnotify, ptr, notification)

        val errorRef = PointerByReference()
        return try {
            val shown = libnotify.notify_notification_show(ptr, errorRef)
            if (!shown) {
                val errMsg = errorRef.value?.let { GErrorStruct(it).errorMessage } ?: "unknown"
                Logger.w { "notify_notification_show failed for category=${notification.category}: $errMsg" }
            }
            shown
        } finally {
            // On failure libnotify hands us ownership of a GError; nothing else frees it, so without this every
            // failed send leaks the struct and its message. Freed here rather than in the `if (!shown)` branch so
            // it is released even if `show()` reports success while still having set an error. The message is read
            // above, before the free — GErrorStruct dereferences the pointer.
            errorRef.value?.let { libnotify.g_error_free(it) }
            libnotify.g_object_unref(ptr)
        }
    }

    private val tapWaiters = AtomicInteger(0)

    /** What the daemon calls the shown notification of each tag, and the process waiting for its tap. */
    private val shownIds = ConcurrentHashMap<String, Int>()
    private val waiting = ConcurrentHashMap<String, Process>()

    @Volatile private var tapActionSupported = true

    private val notifySend: String? by lazy {
        System.getenv("PATH")
            .orEmpty()
            .split(File.pathSeparator)
            .map { File(it, "notify-send") }
            .firstOrNull {
                it.canExecute()
            }
            ?.path
    }

    /**
     * Shows [notification] with `notify-send --action --wait`, which prints the action name when the user taps the
     * notification; the tap opens [link]. Returns false (so the plain libnotify path runs) when `notify-send` is
     * missing or too old to know `--action` (libnotify-bin before 0.7.10), or too many are already waiting.
     *
     * libnotify itself cannot be used for the tap: its callbacks need a running GLib main loop, which a JVM does not
     * provide.
     */
    @Suppress("ReturnCount")
    private fun sendWithTapAction(notification: Notification, link: String): Boolean {
        val exe = notifySend ?: return false
        if (!tapActionSupported || tapWaiters.get() >= MAX_TAP_WAITERS) return false
        val urgency =
            when (notification.type) {
                Notification.Type.Error -> "critical"
                Notification.Type.Warning -> "normal"
                else -> "low"
            }
        val tag = notification.tag
        val replaced = tag?.let(shownIds::get)
        val command =
            listOfNotNull(
                exe,
                "--app-name=$appName",
                "--urgency=$urgency",
                "--hint=string:desktop-entry:$desktopEntry",
                "--action=default=Open",
                "--wait",
                "--print-id",
                replaced?.let { "--replace-id=$it" },
                "--",
                notification.title,
                notification.message,
            )
        val process =
            try {
                ProcessBuilder(command).redirectErrorStream(true).start()
            } catch (e: java.io.IOException) {
                Logger.w(e) { "notify-send could not be started" }
                return false
            }
        // The one it replaces has nothing left to wait for.
        tag?.let { waiting.put(it, process) }?.destroy()
        tapWaiters.incrementAndGet()
        Thread {
            try {
                process.inputStream.bufferedReader().useLines { lines ->
                    lines.forEach { line ->
                        val text = line.trim()
                        if (text == "default") NotificationClicks.clicked(link)
                        if (tag != null) text.toIntOrNull()?.let { shownIds[tag] = it }
                    }
                }
            } catch (e: java.io.IOException) {
                Logger.d(e) { "notify-send: the replaced notification's waiter ended" }
            } finally {
                tag?.let { waiting.remove(it, process) }
                tapWaiters.decrementAndGet()
                process.destroyForcibly()
            }
        }
            .apply {
                isDaemon = true
                name = "notify-send-tap-waiter"
            }
            .start()
        // Still running after a moment means it was shown and is waiting; an early exit means it did not work.
        val exited = process.waitFor(TAP_START_CHECK_MS, TimeUnit.MILLISECONDS)
        if (exited && process.exitValue() != 0) {
            Logger.w { "notify-send does not support --action; links in notifications disabled" }
            tapActionSupported = false
            return false
        }
        return true
    }

    /**
     * Releases libnotify's process-wide state — the D-Bus proxy and cached app name allocated by `notify_init()`.
     *
     * Idempotent: the second and later calls are no-ops. Afterwards [isAvailable] is false and [send] returns false
     * rather than calling into a torn-down library.
     *
     * Call this once sends have stopped. `notify_uninit()` is resolved through the libnotify handle, so it runs against
     * the same GLib instance that allocated the state — see the [LibNotify] KDoc for why that matters.
     */
    @Synchronized
    override fun close() {
        val libnotify = lib ?: return
        lib = null
        runCatching { libnotify.notify_uninit() }
            .onFailure { Logger.w(it) { "notify_uninit() failed during shutdown" } }
    }

    private fun applyMetadata(libnotify: LibNotify, ptr: Pointer, notification: Notification) {
        val urgency =
            when (notification.type) {
                Notification.Type.Error -> NotifyUrgency.CRITICAL
                Notification.Type.Warning -> NotifyUrgency.NORMAL
                else -> NotifyUrgency.LOW
            }
        libnotify.notify_notification_set_urgency(ptr, urgency)

        val category =
            when (notification.category) {
                Notification.Category.Message,
                Notification.Category.Reaction,
                -> "im.received"

                Notification.Category.Waypoint -> "network"

                Notification.Category.Battery -> "device.warning"

                Notification.Category.Alert,
                Notification.Category.Client,
                -> "device.error"

                Notification.Category.NodeEvent -> "network"

                Notification.Category.Silence -> "network"

                Notification.Category.Active -> "network"

                Notification.Category.MeshBeacon -> "network"

                Notification.Category.Service -> "device"
            }
        libnotify.notify_notification_set_category(ptr, category)

        // desktop-entry hint associates notifications with the app's .desktop file,
        // enabling proper icon resolution and notification grouping by the daemon.
        // The GVariants below are floating refs; notify_notification_set_hint() sinks them, so we must not unref.
        libnotify.notify_notification_set_hint(ptr, "desktop-entry", libnotify.g_variant_new_string(desktopEntry))

        if (notification.isSilent) {
            libnotify.notify_notification_set_hint(ptr, "suppress-sound", libnotify.g_variant_new_boolean(true))
        }
    }
}
