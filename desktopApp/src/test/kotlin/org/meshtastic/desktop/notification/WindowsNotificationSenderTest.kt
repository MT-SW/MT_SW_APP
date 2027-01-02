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
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WindowsNotificationSenderTest {

    private val shown = mutableListOf<String>()
    private var accepted = true
    private val sender = WindowsNotificationSender(WindowsToastBridge { xml, _ -> shown.add(xml) && accepted })

    @Test
    fun `the toast carries the title, the message and the default sound`() {
        assertTrue(sender.send(Notification(title = "Loud", message = "Hey")))

        val xml = shown.single()
        assertTrue("<text>Loud</text><text>Hey</text>" in xml, xml)
        assertTrue("ms-winsoundevent:Notification.Default" in xml, xml)
        assertFalse("launch=" in xml, xml)
    }

    @Test
    fun `a silent notification has a silent toast`() {
        val xml = sender.toastXml(Notification(title = "Quiet", message = "Shhh", isSilent = true))

        assertTrue("<audio silent=\"true\"/>" in xml, xml)
    }

    @Test
    fun `the link travels in the launch text`() {
        val link = NotificationDeepLinks.conversation("0!abcd1234")

        val xml = sender.toastXml(Notification(title = "Hi", message = "There", deepLink = link))

        assertTrue("launch=\"${NotificationDeepLinks.toUri(link)}\"" in xml, xml)
    }

    @Test
    fun `text is escaped for XML and characters XML cannot hold are dropped`() {
        val xml = sender.toastXml(Notification(title = "<a & \"b\">", message = "x\u0000y\u0007z\uD800 ok 😀 'q'"))

        assertTrue("<text>&lt;a &amp; &quot;b&quot;&gt;</text>" in xml, xml)
        assertTrue("<text>xyz ok 😀 &apos;q&apos;</text>" in xml, xml)
    }

    @Test
    fun `send reports a toast Windows did not take`() {
        accepted = false

        assertFalse(sender.send(Notification(title = "Hi", message = "There")))
        assertEquals(1, shown.size)
    }

    @Test
    fun `a GUID is laid out as Windows reads it`() {
        val expected = byteArrayOf(4, 3, 2, 1, 6, 5, 8, 7, 9, 10, 11, 12, 13, 14, 15, 16)

        assertContentEquals(expected, guidBytes("01020304-0506-0708-090a-0b0c0d0e0f10"))
    }
}
