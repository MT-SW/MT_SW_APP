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
@file:Suppress("FunctionName", "FunctionNaming", "MagicNumber", "TooManyFunctions", "ReturnCount")

package org.meshtastic.desktop.notification

import co.touchlab.kermit.Logger
import com.sun.jna.Callback
import com.sun.jna.CallbackReference
import com.sun.jna.CallbackThreadInitializer
import com.sun.jna.Function
import com.sun.jna.Library
import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference
import com.sun.jna.ptr.LongByReference
import com.sun.jna.ptr.PointerByReference
import org.meshtastic.core.common.util.desktopDataDir
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.UUID
import java.util.concurrent.ExecutionException
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger

/**
 * Shows a toast described by its XML; `false` when Windows did not take it. A toast with the [tag] of one already shown
 * takes its place, so a conversation keeps one.
 */
internal fun interface WindowsToastBridge {
    fun show(xml: String, tag: String?): Boolean
}

/**
 * The app's identity towards Windows notifications (AppUserModelID), written to the current user's registry by the app
 * itself. Changing it would make Windows forget the user's notification settings for the app.
 */
private const val APP_USER_MODEL_ID = "org.meshtastic.MeshtasticDesktop"
private const val REGISTRY_PATH = "Software\\Classes\\AppUserModelId\\$APP_USER_MODEL_ID"
private const val ICON_RESOURCE = "/icon.png"
private const val ICON_FILE = "notification-icon.png"

// Interface identifiers from the Windows SDK (windows.ui.notifications.idl, windows.data.xml.dom.idl).
private const val IID_UNKNOWN = "00000000-0000-0000-c000-000000000046"
private const val IID_AGILE_OBJECT = "94ea2b94-e9cc-49e0-c0ff-ee64ca8f5b90"
private const val IID_XML_DOCUMENT = "f7f3a506-1e87-42d6-bcfb-b8c809fa5494"
private const val IID_XML_DOCUMENT_IO = "6cd0e74e-ee65-4489-9ebf-ca43e87ba637"
private const val IID_TOAST_MANAGER_STATICS = "50ac103f-d235-4598-bbef-98fe4d1a3ad4"
private const val IID_TOAST_FACTORY = "04124b20-82c6-4229-b109-fd9ed4662b53"
private const val IID_TOAST_2 = "9dfb9fd1-143a-490e-90bf-b9fba7132de7"
private const val IID_TOAST_ACTIVATED_ARGS = "e3bf92f3-c197-436f-8265-0625824f8dac"

/** `TypedEventHandler<ToastNotification, IInspectable>`, derived from that signature by the WinRT rule. */
private const val IID_ACTIVATED_HANDLER = "ab54de2d-97d9-5528-b6ad-105afe156530"

// Method positions in the interfaces' tables: 0-2 are IUnknown, 3-5 IInspectable.
private const val SLOT_QUERY_INTERFACE = 0
private const val SLOT_RELEASE = 2
private const val SLOT_LOAD_XML = 6
private const val SLOT_CREATE_NOTIFIER_WITH_ID = 7
private const val SLOT_CREATE_TOAST = 6
private const val SLOT_PUT_TAG = 6
private const val SLOT_ADD_ACTIVATED = 11
private const val SLOT_SHOW = 6
private const val SLOT_GET_SETTING = 8
private const val SLOT_GET_ARGUMENTS = 6

private const val S_OK = 0
private const val E_NOINTERFACE = 0x80004002.toInt()
private const val RPC_E_CHANGED_MODE = 0x80010106.toInt()
private const val RO_INIT_MULTITHREADED = 1
private const val REG_SZ = 1

/** `HKEY_CURRENT_USER`, the sign-extended 0x80000001. */
private const val HKEY_CURRENT_USER = -0x7FFFFFFFL
private const val GUID_BYTES = 16

/** A toast's events are only delivered while the app holds it, so the latest ones are kept. */
private const val KEPT_TOASTS = 20
private const val SHOW_TIMEOUT_SECONDS = 5L

/** The longest tag Windows takes. */
private const val MAX_TAG_LENGTH = 64

@Suppress("unused")
private interface CombaseLibrary : Library {
    fun RoInitialize(initType: Int): Int

    fun RoActivateInstance(classId: Pointer, instance: PointerByReference): Int

    fun RoGetActivationFactory(classId: Pointer, iid: Pointer, factory: PointerByReference): Int

    fun WindowsCreateString(source: WString, length: Int, string: PointerByReference): Int

    fun WindowsDeleteString(string: Pointer?): Int

    fun WindowsGetStringRawBuffer(string: Pointer?, length: IntByReference?): Pointer?
}

private interface Advapi32Library : Library {
    fun RegSetKeyValueW(key: Pointer, subKey: WString, name: WString, type: Int, data: Pointer, bytes: Int): Int
}

internal interface QueryInterfaceCallback : Callback {
    fun invoke(self: Pointer?, iid: Pointer?, result: Pointer?): Int
}

internal interface RefCountCallback : Callback {
    fun invoke(self: Pointer?): Int
}

internal interface ActivatedCallback : Callback {
    fun invoke(self: Pointer?, sender: Pointer?, args: Pointer?): Int
}

/** The 16 bytes of a GUID as Windows lays them out: the first three fields little-endian. */
internal fun guidBytes(guid: String): ByteArray {
    val uuid = UUID.fromString(guid)
    val high = uuid.mostSignificantBits
    return ByteBuffer.allocate(GUID_BYTES)
        .order(ByteOrder.LITTLE_ENDIAN)
        .putInt((high ushr 32).toInt())
        .putShort((high ushr 16).toInt().toShort())
        .putShort(high.toInt().toShort())
        .order(ByteOrder.BIG_ENDIAN)
        .putLong(uuid.leastSignificantBits)
        .array()
}

private class WinRtException(step: String, hresult: Int) :
    RuntimeException("$step failed: 0x${Integer.toHexString(hresult)}")

private fun requireOk(step: String, hresult: Int) {
    if (hresult < 0) throw WinRtException(step, hresult)
}

/** Calls the method at [slot] of a COM object's table. */
private fun call(target: Pointer, slot: Int, vararg args: Any?): Int {
    val method = target.getPointer(0).getPointer(slot.toLong() * Native.POINTER_SIZE)
    return Function.getFunction(method).invokeInt(arrayOf(target, *args))
}

private fun release(target: Pointer) {
    call(target, SLOT_RELEASE)
}

private fun guidMemory(guid: String): Memory =
    Memory(GUID_BYTES.toLong()).apply { write(0, guidBytes(guid), 0, GUID_BYTES) }

private fun query(target: Pointer, iid: String, step: String): Pointer {
    val result = PointerByReference()
    requireOk(step, call(target, SLOT_QUERY_INTERFACE, guidMemory(iid), result))
    return result.value
}

/**
 * The toast API of Windows 10 and later, called directly (WinRT through JNA). All calls run on one thread of their own,
 * which joins the multithreaded apartment; taps arrive on a thread of Windows.
 */
internal class JnaWindowsToastBridge(private val appName: String) : WindowsToastBridge {

    private val thread = Executors.newSingleThreadExecutor { task ->
        Thread(task, "windows-toast").apply { isDaemon = true }
    }
    private val failureWarned = AtomicBoolean(false)

    /** Only touched on [thread]. */
    private var session: Session? = null

    override fun show(xml: String, tag: String?): Boolean = try {
        thread.submit<Boolean> { showOnThread(xml, tag) }.get(SHOW_TIMEOUT_SECONDS, TimeUnit.SECONDS)
    } catch (e: TimeoutException) {
        warn(e, "Windows did not answer in ${SHOW_TIMEOUT_SECONDS}s")
    } catch (e: ExecutionException) {
        warn(e.cause, "Windows did not take the toast")
    } catch (_: InterruptedException) {
        Thread.currentThread().interrupt()
        false
    }

    /** The same reason repeats for every notification, so only the first one is a warning. */
    private fun warn(cause: Throwable?, what: String): Boolean {
        val text = "Toast: $what (${cause?.javaClass?.simpleName}: ${cause?.message})"
        if (failureWarned.compareAndSet(false, true)) Logger.w { text } else Logger.d { text }
        return false
    }

    private fun showOnThread(xml: String, tag: String?): Boolean {
        val current = session ?: Session(appName).also { session = it }
        return current.show(xml, tag)
    }

    /** What is set up once: the libraries, the app's registration, the notifier and the tap handler. */
    private class Session(appName: String) {
        private val combase = Native.load("combase", CombaseLibrary::class.java)
        private val handler = ActivatedHandler(::onActivated)
        private val shown = ArrayDeque<Pointer>()
        private val factory: Pointer
        private val notifier: Pointer

        init {
            val started = combase.RoInitialize(RO_INIT_MULTITHREADED)
            if (started != RPC_E_CHANGED_MODE) requireOk("RoInitialize", started)
            register(appName)
            factory = activationFactory("Windows.UI.Notifications.ToastNotification", IID_TOAST_FACTORY)
            val manager =
                activationFactory("Windows.UI.Notifications.ToastNotificationManager", IID_TOAST_MANAGER_STATICS)
            val result = PointerByReference()
            withString(APP_USER_MODEL_ID) { id ->
                requireOk("CreateToastNotifier", call(manager, SLOT_CREATE_NOTIFIER_WITH_ID, id, result))
            }
            release(manager)
            notifier = result.value
            Logger.i { "Toast: ready (in process, id $APP_USER_MODEL_ID)" }
        }

        fun show(xml: String, tag: String?): Boolean {
            // Windows may not know a just registered app until its first toast, so a failed question is not a "no".
            val setting = IntByReference()
            val asked = call(notifier, SLOT_GET_SETTING, setting)
            if (asked >= 0 && setting.value != 0) {
                Logger.d { "Toast: notifications are turned off in Windows (setting ${setting.value})" }
                return false
            }
            val toast = create(xml)
            var kept = false
            try {
                if (tag != null) putTag(toast, tag.take(MAX_TAG_LENGTH))
                val token = LongByReference()
                val added = call(toast, SLOT_ADD_ACTIVATED, handler.pointer, token)
                if (added < 0) Logger.w { "Toast: taps will not be seen (0x${Integer.toHexString(added)})" }
                requireOk("Show", call(notifier, SLOT_SHOW, toast))
                shown.addLast(toast)
                kept = true
                while (shown.size > KEPT_TOASTS) release(shown.removeFirst())
                Logger.d { "Toast: shown (setting known: ${asked >= 0}, kept: ${shown.size})" }
                return true
            } finally {
                if (!kept) release(toast)
            }
        }

        private fun putTag(toast: Pointer, tag: String) {
            val slotted = query(toast, IID_TOAST_2, "IToastNotification2")
            try {
                withString(tag) { text -> requireOk("put_Tag", call(slotted, SLOT_PUT_TAG, text)) }
            } finally {
                release(slotted)
            }
        }

        private fun create(xml: String): Pointer {
            val instance = PointerByReference()
            withString("Windows.Data.Xml.Dom.XmlDocument") { name ->
                requireOk("XmlDocument", combase.RoActivateInstance(name, instance))
            }
            try {
                val io = query(instance.value, IID_XML_DOCUMENT_IO, "IXmlDocumentIO")
                try {
                    withString(xml) { text -> requireOk("LoadXml", call(io, SLOT_LOAD_XML, text)) }
                } finally {
                    release(io)
                }
                val document = query(instance.value, IID_XML_DOCUMENT, "IXmlDocument")
                try {
                    val toast = PointerByReference()
                    requireOk("CreateToastNotification", call(factory, SLOT_CREATE_TOAST, document, toast))
                    return toast.value
                } finally {
                    release(document)
                }
            } finally {
                release(instance.value)
            }
        }

        /** Runs on a thread of Windows. */
        private fun onActivated(args: Pointer) {
            val details = query(args, IID_TOAST_ACTIVATED_ARGS, "IToastActivatedEventArgs")
            try {
                val text = PointerByReference()
                requireOk("Arguments", call(details, SLOT_GET_ARGUMENTS, text))
                val link = combase.WindowsGetStringRawBuffer(text.value, null)?.getWideString(0).orEmpty()
                combase.WindowsDeleteString(text.value)
                Logger.i { "Toast: tapped (with a link: ${link.isNotEmpty()})" }
                if (link.isNotEmpty()) NotificationClicks.clicked(link)
            } finally {
                release(details)
            }
        }

        private fun activationFactory(className: String, iid: String): Pointer {
            val result = PointerByReference()
            withString(className) { name ->
                requireOk("RoGetActivationFactory", combase.RoGetActivationFactory(name, guidMemory(iid), result))
            }
            return result.value
        }

        private fun withString(value: String, use: (Pointer) -> Unit) {
            val string = PointerByReference()
            requireOk("WindowsCreateString", combase.WindowsCreateString(WString(value), value.length, string))
            try {
                use(string.value)
            } finally {
                combase.WindowsDeleteString(string.value)
            }
        }

        /**
         * Tells Windows the name and icon that go with [APP_USER_MODEL_ID]; without this an app that is not from the
         * Store has its toasts dropped. Needs no installer and no administrator, and is written again at each start.
         */
        private fun register(appName: String) {
            val advapi = Native.load("advapi32", Advapi32Library::class.java)
            fun write(name: String, value: String) {
                val data = Memory((value.length + 1L) * Native.WCHAR_SIZE).apply { setWideString(0, value) }
                val result =
                    advapi.RegSetKeyValueW(
                        Pointer.createConstant(HKEY_CURRENT_USER),
                        WString(REGISTRY_PATH),
                        WString(name),
                        REG_SZ,
                        data,
                        data.size().toInt(),
                    )
                if (result != 0) Logger.w { "Toast: registry value $name not written (error $result)" }
            }
            write("DisplayName", appName)
            iconFile()?.let { write("IconUri", it) }
        }

        /** The app's icon as a file, which is what the registration takes. */
        private fun iconFile(): String? = runCatching {
            val bytes = JnaWindowsToastBridge::class.java.getResourceAsStream(ICON_RESOURCE)?.use { it.readBytes() }
            bytes?.let {
                val file = File(desktopDataDir(), ICON_FILE)
                if (file.length() != it.size.toLong()) file.writeBytes(it)
                file.absolutePath
            }
        }
            .onFailure { Logger.w { "Toast: icon not written (${it.javaClass.simpleName})" } }
            .getOrNull()
    }
}

/**
 * The COM object Windows calls on a tap: a pointer to a table of four functions. One instance serves every toast and
 * lives as long as the app, so Windows never holds a pointer to freed memory; the reference count is only reported.
 */
private class ActivatedHandler(private val onActivated: (Pointer) -> Unit) {
    private val references = AtomicInteger(1)
    private val accepted = listOf(IID_UNKNOWN, IID_AGILE_OBJECT, IID_ACTIVATED_HANDLER).map(::guidBytes)

    private val queryInterface =
        object : QueryInterfaceCallback {
            override fun invoke(self: Pointer?, iid: Pointer?, result: Pointer?): Int {
                if (self == null || iid == null || result == null) return E_NOINTERFACE
                val wanted = iid.getByteArray(0, GUID_BYTES)
                return if (accepted.any { it.contentEquals(wanted) }) {
                    references.incrementAndGet()
                    result.setPointer(0, self)
                    S_OK
                } else {
                    result.setPointer(0, null)
                    E_NOINTERFACE
                }
            }
        }

    private val addRef =
        object : RefCountCallback {
            override fun invoke(self: Pointer?): Int = references.incrementAndGet()
        }

    private val releaseRef =
        object : RefCountCallback {
            override fun invoke(self: Pointer?): Int = references.decrementAndGet()
        }

    private val invoked =
        object : ActivatedCallback {
            @Suppress("TooGenericExceptionCaught")
            override fun invoke(self: Pointer?, sender: Pointer?, args: Pointer?): Int {
                // Nothing may be thrown back into Windows.
                try {
                    args?.let(onActivated)
                } catch (e: Throwable) {
                    Logger.w { "Toast: tap not handled (${e.javaClass.simpleName}: ${e.message})" }
                }
                return S_OK
            }
        }

    private val table: Memory
    val pointer: Memory

    init {
        val callbacks = listOf<Callback>(queryInterface, addRef, releaseRef, invoked)
        // Windows' threads are attached to the JVM as daemons, so they never keep it from exiting.
        callbacks.forEach {
            Native.setCallbackThreadInitializer(it, CallbackThreadInitializer(true, false, "windows-toast-event"))
        }
        table = Memory(callbacks.size.toLong() * Native.POINTER_SIZE)
        callbacks.forEachIndexed { index, callback ->
            table.setPointer(index.toLong() * Native.POINTER_SIZE, CallbackReference.getFunctionPointer(callback))
        }
        pointer = Memory(Native.POINTER_SIZE.toLong()).apply { setPointer(0, table) }
    }
}
