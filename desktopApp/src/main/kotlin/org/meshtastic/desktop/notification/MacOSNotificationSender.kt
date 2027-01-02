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
import com.sun.jna.Callback
import com.sun.jna.Function
import com.sun.jna.NativeLibrary
import com.sun.jna.Pointer
import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.repository.Notification
import org.meshtastic.core.resources.Res
import org.meshtastic.core.resources.getString
import org.meshtastic.core.resources.meshtastic_alerts_notifications
import org.meshtastic.core.resources.meshtastic_client_notifications
import org.meshtastic.core.resources.meshtastic_low_battery_notifications
import org.meshtastic.core.resources.meshtastic_mesh_beacon_notifications
import org.meshtastic.core.resources.meshtastic_messages_notifications
import org.meshtastic.core.resources.meshtastic_new_nodes_notifications
import org.meshtastic.core.resources.meshtastic_reactions_notifications
import org.meshtastic.core.resources.meshtastic_service_notifications
import org.meshtastic.core.resources.meshtastic_waypoints_notifications
import org.meshtastic.core.resources.node_active_notifications
import org.meshtastic.core.resources.node_silence_notifications
import kotlin.uuid.Uuid

/**
 * Sends notifications through macOS UserNotifications (`UNUserNotificationCenter`) via JNA + Objective-C runtime. This
 * ensures notifications are attributed to the app bundle instead of Script Editor.
 */
class MacOSNotificationSender internal constructor(private val bridge: MacNotificationBridge) :
    NativeNotificationSender {
    constructor() : this(JnaMacNotificationBridge())

    @Volatile private var authorizationRequested = false

    init {
        // A tap on a notification (also the one that started the app) reports the link it carries.
        bridge.installClickHandler { link -> NotificationClicks.clicked(link) }
    }

    override fun send(notification: Notification): Boolean {
        if (!bridge.isAvailable) return false

        if (!authorizationRequested) {
            synchronized(this) {
                if (!authorizationRequested) {
                    val authOk = bridge.requestAuthorization(DEFAULT_AUTHORIZATION_OPTIONS)
                    if (!authOk) {
                        Logger.w { "UNUserNotificationCenter authorization request failed" }
                    }
                    authorizationRequested = true
                }
            }
        }

        return bridge.post(
            title = notification.title,
            message = notification.message,
            subtitle = categorySubtitle(notification.category),
            playSound = !notification.isSilent,
            deepLink = notification.deepLink?.let(NotificationDeepLinks::toUri),
            tag = notification.tag,
        )
    }

    /** The small line over a notification, in the app's language (the same names the Android channels carry). */
    internal fun categorySubtitle(category: Notification.Category): String = getString(
        when (category) {
            Notification.Category.Message -> Res.string.meshtastic_messages_notifications
            Notification.Category.Reaction -> Res.string.meshtastic_reactions_notifications
            Notification.Category.Waypoint -> Res.string.meshtastic_waypoints_notifications
            Notification.Category.NodeEvent -> Res.string.meshtastic_new_nodes_notifications
            Notification.Category.Silence -> Res.string.node_silence_notifications
            Notification.Category.Active -> Res.string.node_active_notifications
            Notification.Category.MeshBeacon -> Res.string.meshtastic_mesh_beacon_notifications
            Notification.Category.Battery -> Res.string.meshtastic_low_battery_notifications
            Notification.Category.Alert -> Res.string.meshtastic_alerts_notifications
            Notification.Category.Client -> Res.string.meshtastic_client_notifications
            Notification.Category.Service -> Res.string.meshtastic_service_notifications
        },
    )

    companion object {
        // UNAuthorizationOptions: badge(1 << 0), sound(1 << 1), alert(1 << 2)
        internal const val DEFAULT_AUTHORIZATION_OPTIONS = 0b111L
    }
}

internal interface MacNotificationBridge {
    val isAvailable: Boolean

    fun requestAuthorization(options: Long): Boolean

    fun post(title: String, message: String, subtitle: String, playSound: Boolean): Boolean

    /** Same as [post], with a link the notification carries (reported to the click handler when it is tapped). */
    fun post(title: String, message: String, subtitle: String, playSound: Boolean, deepLink: String?): Boolean =
        post(title, message, subtitle, playSound)

    /** Same, with a [tag]: the notification takes the place of the delivered one with the same tag. */
    fun post(
        title: String,
        message: String,
        subtitle: String,
        playSound: Boolean,
        deepLink: String?,
        tag: String?,
    ): Boolean = post(title, message, subtitle, playSound, deepLink)

    /** Starts reporting taps on notifications to [onClick] with the link they carry. */
    fun installClickHandler(onClick: (String) -> Unit) {}
}

/** Key of the link in a notification's user info. */
private const val USER_INFO_DEEP_LINK = "deepLink"

/** Offset of the function pointer in an Objective-C block (isa 8, flags 4, reserved 4). */
private const val BLOCK_INVOKE_OFFSET = 16L

/** Callback behind `userNotificationCenter:didReceiveNotificationResponse:withCompletionHandler:`. */
internal interface NotificationResponseCallback : Callback {
    @Suppress("unused")
    fun invoke(self: Pointer?, cmd: Pointer?, center: Pointer?, response: Pointer?, completion: Pointer?)
}

@Suppress("TooManyFunctions")
private class JnaMacNotificationBridge : MacNotificationBridge {
    private val objc: NativeLibrary?
    private val objcGetClass: Function?
    private val selRegisterName: Function?
    private val objcMsgSend: Function?

    init {
        val loaded =
            if (!isMacOs()) {
                LoadedBridge(null, null, null, null)
            } else {
                try {
                    NativeLibrary.getInstance("UserNotifications")
                    val nativeObjc = NativeLibrary.getInstance("objc")
                    LoadedBridge(
                        objc = nativeObjc,
                        objcGetClass = nativeObjc.getFunction("objc_getClass"),
                        selRegisterName = nativeObjc.getFunction("sel_registerName"),
                        objcMsgSend = nativeObjc.getFunction("objc_msgSend"),
                    )
                } catch (e: UnsatisfiedLinkError) {
                    Logger.w(e) { "Failed to initialize macOS notification bridge" }
                    LoadedBridge(null, null, null, null)
                } catch (e: SecurityException) {
                    Logger.w(e) { "Failed to initialize macOS notification bridge" }
                    LoadedBridge(null, null, null, null)
                }
            }

        objc = loaded.objc
        objcGetClass = loaded.objcGetClass
        selRegisterName = loaded.selRegisterName
        objcMsgSend = loaded.objcMsgSend
    }

    override val isAvailable: Boolean
        get() = objcLoaded && hasBundleIdentity

    private val objcLoaded: Boolean
        get() = objc != null && objcGetClass != null && selRegisterName != null && objcMsgSend != null

    /**
     * Whether the running process has an application bundle.
     *
     * `+[UNUserNotificationCenter currentNotificationCenter]` raises `NSInternalInconsistencyException`
     * ("bundleProxyForCurrentProcess is nil") when it does not, which aborts the process with SIGABRT — an Objective-C
     * exception unwinds through the JNA frame into `libc++abi`, so the `runCatching` below never sees it and cannot
     * degrade gracefully. Running from Gradle (`:desktopApp:run`, or `hotRun`) is exactly that case: the main bundle is
     * the JDK's `bin/` directory. Probing the bundle identity first turns an unbundled launch into "no notifications"
     * instead of a crash on the first incoming message.
     *
     * Tested by bundle *path*, not by `bundleIdentifier`. The identifier is not a reliable signal: the JetBrains
     * Runtime ships its own `Info.plist`, so a Gradle-launched process has a perfectly good identifier while
     * `bundleProxyForCurrentProcess` is still nil, and the crash happens anyway. The path is the thing that actually
     * differs — a packaged app sits in `Foo.app`, this sits in the JDK's `Contents/Home/bin`, which is precisely what
     * the exception message reports.
     *
     * Resolved once — a process cannot acquire a bundle identity while running.
     */
    private val hasBundleIdentity: Boolean by lazy {
        if (!objcLoaded) {
            false
        } else {
            val path = mainBundlePath()
            val bundled = path != null && path.endsWith(APP_BUNDLE_SUFFIX)
            if (!bundled) {
                Logger.w { "Not running from an application bundle — macOS notifications disabled for this process" }
            }
            bundled
        }
    }

    /** Filesystem path of the running process's main bundle, or null if it cannot be read. */
    private fun mainBundlePath(): String? {
        val bundleClass = classRef("NSBundle")
        val mainBundle = bundleClass?.let { msg(it, selector("mainBundle")) }
        val path = mainBundle?.let { msg(it, selector("bundlePath")) }
        val utf8 = path?.let { msg(it, selector("UTF8String")) }
        return utf8?.getString(0)
    }

    override fun requestAuthorization(options: Long): Boolean = runCatching {
        val centerClass = classRef("UNUserNotificationCenter") ?: return false
        val center = msg(centerClass, selector("currentNotificationCenter")) ?: return false
        msg(center, selector("requestAuthorizationWithOptions:completionHandler:"), options, Pointer.NULL)
        true
    }
        .getOrElse { e ->
            Logger.w(e) { "Failed to request UNUserNotificationCenter authorization" }
            false
        }

    // Kept in fields: a callback that is garbage collected would crash the process on the next tap.
    private var responseCallback: NotificationResponseCallback? = null
    private var clickDelegate: Pointer? = null

    @Synchronized
    @Suppress("ReturnCount")
    override fun installClickHandler(onClick: (String) -> Unit) {
        if (!isAvailable || clickDelegate != null) return
        runCatching {
            val runtime = objc ?: return
            val superclass = classRef("NSObject") ?: return
            val cls =
                runtime
                    .getFunction("objc_allocateClassPair")
                    .invoke(Pointer::class.java, arrayOf(superclass, DELEGATE_CLASS_NAME, 0L)) as? Pointer ?: return
            val callback =
                object : NotificationResponseCallback {
                    override fun invoke(
                        self: Pointer?,
                        cmd: Pointer?,
                        center: Pointer?,
                        response: Pointer?,
                        completion: Pointer?,
                    ) {
                        try {
                            deepLinkOf(response)?.let(onClick)
                        } catch (@Suppress("TooGenericExceptionCaught") e: Exception) {
                            Logger.w(e) { "Failed to read a tapped notification" }
                        } finally {
                            completion?.let { callBlock(it) }
                        }
                    }
                }
            runtime
                .getFunction("class_addMethod")
                .invoke(
                    Int::class.java,
                    arrayOf(cls, selector(DID_RECEIVE_SELECTOR), callback, "v@:@@@"),
                )
            runtime.getFunction("objc_registerClassPair").invoke(Void::class.java, arrayOf(cls))
            val instance = msg(msg(cls, selector("alloc")), selector("init")) ?: return
            val centerClass = classRef("UNUserNotificationCenter") ?: return
            val center = msg(centerClass, selector("currentNotificationCenter")) ?: return
            msg(center, selector("setDelegate:"), instance)
            responseCallback = callback
            clickDelegate = instance
        }
            .onFailure { e -> Logger.w(e) { "Failed to install the macOS notification click handler" } }
    }

    private fun deepLinkOf(response: Pointer?): String? {
        val notification = msg(response, selector("notification"))
        val request = msg(notification, selector("request"))
        val content = msg(request, selector("content"))
        val info = msg(content, selector("userInfo"))
        val value = msg(info, selector("objectForKey:"), nsString(USER_INFO_DEEP_LINK) ?: return null)
        return msg(value, selector("UTF8String"))?.getString(0)
    }

    /** Calls an Objective-C block (the completion handler UserNotifications hands over) with no arguments. */
    private fun callBlock(block: Pointer) {
        Function.getFunction(block.getPointer(BLOCK_INVOKE_OFFSET)).invoke(Void::class.java, arrayOf(block))
    }

    override fun post(title: String, message: String, subtitle: String, playSound: Boolean): Boolean =
        post(title, message, subtitle, playSound, null)

    override fun post(title: String, message: String, subtitle: String, playSound: Boolean, deepLink: String?) =
        post(title, message, subtitle, playSound, deepLink, null)

    override fun post(
        title: String,
        message: String,
        subtitle: String,
        playSound: Boolean,
        deepLink: String?,
        tag: String?,
    ): Boolean = runCatching {
        val contentClass = classRef("UNMutableNotificationContent") ?: return false
        val requestClass = classRef("UNNotificationRequest") ?: return false
        val centerClass = classRef("UNUserNotificationCenter") ?: return false

        val content = msg(msg(contentClass, selector("alloc")), selector("init")) ?: return false
        msg(content, selector("setTitle:"), nsString(title) ?: return false)
        msg(content, selector("setBody:"), nsString(message) ?: return false)
        msg(content, selector("setSubtitle:"), nsString(subtitle) ?: return false)

        if (deepLink != null) {
            val dictionaryClass = classRef("NSDictionary")
            val info = dictionaryClass?.let {
                msg(
                    it,
                    selector("dictionaryWithObject:forKey:"),
                    nsString(deepLink) ?: return false,
                    nsString(USER_INFO_DEEP_LINK) ?: return false,
                )
            }
            if (info != null) msg(content, selector("setUserInfo:"), info)
        }

        if (playSound) {
            val soundClass = classRef("UNNotificationSound")
            val defaultSound = soundClass?.let { msg(it, selector("defaultSound")) }
            if (defaultSound != null) {
                msg(content, selector("setSound:"), defaultSound)
            }
        }

        val request =
            msg(
                requestClass,
                selector("requestWithIdentifier:content:trigger:"),
                nsString(tag ?: Uuid.random().toString()) ?: return false,
                content,
                Pointer.NULL,
            ) ?: return false

        val center = msg(centerClass, selector("currentNotificationCenter")) ?: return false
        // Taken down first: a notification that only replaces a delivered one makes no sound.
        if (tag != null) removeDelivered(center, tag)
        msg(center, selector("addNotificationRequest:withCompletionHandler:"), request, Pointer.NULL)
        true
    }
        .getOrElse { e ->
            Logger.w(e) { "Failed to post macOS notification" }
            false
        }

    private fun removeDelivered(center: Pointer, tag: String) {
        val arrayClass = classRef("NSArray") ?: return
        val identifiers = msg(arrayClass, selector("arrayWithObject:"), nsString(tag) ?: return) ?: return
        msg(center, selector("removeDeliveredNotificationsWithIdentifiers:"), identifiers)
    }

    private fun classRef(name: String): Pointer? = objcGetClass?.invoke(Pointer::class.java, arrayOf(name)) as? Pointer

    private fun selector(name: String): Pointer =
        selRegisterName?.invoke(Pointer::class.java, arrayOf(name)) as? Pointer
            ?: error("Unable to resolve selector '$name'")

    private fun nsString(value: String): Pointer? {
        val nsStringClass = classRef("NSString") ?: return null
        return msg(nsStringClass, selector("stringWithUTF8String:"), value)
    }

    private fun msg(receiver: Pointer?, selector: Pointer, vararg args: Any?): Pointer? {
        val function = objcMsgSend
        val target = receiver
        if (function == null || target == null) return null
        val callArgs = arrayOfNulls<Any>(args.size + 2)
        callArgs[0] = target
        callArgs[1] = selector
        args.copyInto(callArgs, destinationOffset = 2)
        return function.invoke(Pointer::class.java, callArgs) as? Pointer
    }

    private fun isMacOs(): Boolean =
        System.getProperty("os.name", "").lowercase().let { it.contains("mac") || it.contains("darwin") }

    private data class LoadedBridge(
        val objc: NativeLibrary?,
        val objcGetClass: Function?,
        val selRegisterName: Function?,
        val objcMsgSend: Function?,
    )
}

/** macOS application bundles are directories with this suffix; a Gradle-launched JVM is not one. */
private const val APP_BUNDLE_SUFFIX = ".app"

private const val DELEGATE_CLASS_NAME = "MTSWNotificationDelegate"
private const val DID_RECEIVE_SELECTOR = "userNotificationCenter:didReceiveNotificationResponse:withCompletionHandler:"
