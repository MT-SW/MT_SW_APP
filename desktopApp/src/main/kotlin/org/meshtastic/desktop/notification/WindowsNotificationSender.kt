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

import org.meshtastic.core.navigation.NotificationDeepLinks
import org.meshtastic.core.repository.Notification

/**
 * Sends toast notifications on Windows from the app's own process (WinRT through JNA, see [JnaWindowsToastBridge]); no
 * other program is started. A tap on a toast reports its link to [NotificationClicks]. When Windows does not take the
 * toast, [send] returns `false` and the tray notification is used instead.
 */
class WindowsNotificationSender internal constructor(private val bridge: WindowsToastBridge) :
    NativeNotificationSender {
    constructor(appName: String = "MT_SW_APP") : this(JnaWindowsToastBridge(appName))

    override fun send(notification: Notification): Boolean = bridge.show(toastXml(notification))

    /**
     * The toast's description. The link travels in `launch`: Windows hands that text back when the toast is tapped, so
     * one handler serves every toast.
     */
    internal fun toastXml(notification: Notification): String = buildString {
        append("<toast")
        notification.deepLink?.let(NotificationDeepLinks::toUri)?.let { append(" launch=\"${escapeXml(it)}\"") }
        append(">")
        appendConversationHeader(notification)
        append("<visual><binding template=\"ToastGeneric\">")
        append("<text>${escapeXml(notification.title)}</text>")
        append("<text>${escapeXml(notification.message)}</text>")
        append("</binding></visual>")
        if (notification.isSilent) {
            append("<audio silent=\"true\"/>")
        } else {
            append("<audio src=\"ms-winsoundevent:Notification.Default\"/>")
        }
        append("</toast>")
    }

    /** Messages of one conversation sit together in the notification center, under a header with its name. */
    private fun StringBuilder.appendConversationHeader(notification: Notification) {
        val tag = notification.tag?.takeIf { notification.category == Notification.Category.Message } ?: return
        val link = notification.deepLink?.let(NotificationDeepLinks::toUri).orEmpty()
        append("<header id=\"${escapeXml(tag)}\" title=\"${escapeXml(notification.title)}\"")
        append(" arguments=\"${escapeXml(link)}\"/>")
    }

    /** Escapes [text] for XML and drops the characters XML cannot hold at all (a radio message may carry any). */
    private fun escapeXml(text: String): String = buildString {
        var index = 0
        while (index < text.length) {
            val codePoint = text.codePointAt(index)
            index += Character.charCount(codePoint)
            when (codePoint) {
                '&'.code -> append("&amp;")
                '<'.code -> append("&lt;")
                '>'.code -> append("&gt;")
                '"'.code -> append("&quot;")
                '\''.code -> append("&apos;")
                else -> if (isXmlCharacter(codePoint)) appendCodePoint(codePoint)
            }
        }
    }

    @Suppress("MagicNumber")
    private fun isXmlCharacter(codePoint: Int): Boolean = codePoint == 0x9 ||
        codePoint == 0xA ||
        codePoint == 0xD ||
        codePoint in 0x20..0xD7FF ||
        codePoint in 0xE000..0xFFFD ||
        codePoint >= 0x10000
}
