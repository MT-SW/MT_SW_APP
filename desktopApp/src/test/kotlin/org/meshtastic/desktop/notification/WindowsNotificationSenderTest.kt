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

import org.meshtastic.core.repository.Notification
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WindowsNotificationSenderTest {

    private val sender = WindowsNotificationSender(appName = "TestApp")

    @Test
    fun `command starts with powershell`() {
        val notification = Notification(title = "Hi", message = "There")
        val cmd = sender.buildCommand(notification)
        assertEquals("powershell.exe", cmd[0])
        assertTrue(cmd.contains("-NoProfile"))
        assertTrue(cmd.contains("-NonInteractive"))
    }

    @Test
    fun `silent notification sets audio silent`() {
        val notification = Notification(title = "Quiet", message = "Shhh", isSilent = true)
        val cmd = sender.buildCommand(notification)
        val script = cmd[cmd.indexOf("-Command") + 1]
        assertTrue(script.contains("silent=''true''"), "Expected silent audio in: $script")
    }

    @Test
    fun `non-silent notification uses default sound`() {
        val notification = Notification(title = "Loud", message = "Hey", isSilent = false)
        val cmd = sender.buildCommand(notification)
        val script = cmd[cmd.indexOf("-Command") + 1]
        assertTrue(script.contains("Notification.Default"), "Expected default sound in: $script")
    }

    @Test
    fun `title and message are passed in the environment`() {
        val notification = Notification(title = "My Title", message = "My Message")
        val environment = sender.environmentOf(notification)
        assertEquals(setOf("My Title", "My Message"), environment.values.toSet())
    }

    @Test
    fun `user content never reaches the command line`() {
        val notification = Notification(title = "'; Drop-Database", message = "<script>alert(1)</script>")
        val cmd = sender.buildCommand(notification)
        // The script is the last argument: whatever followed it would be run as code.
        assertEquals(cmd.indexOf("-Command") + 1, cmd.lastIndex)
        assertFalse(cmd.any { "Drop-Database" in it }, "User title on the command line: $cmd")
        assertFalse(cmd.any { "<script>" in it }, "User message on the command line: $cmd")
    }

    @Test
    fun `script has no double quotes for Windows to drop`() {
        val cmd = sender.buildCommand(Notification(title = "Test", message = "Test"), waitForClick = true)
        assertFalse(cmd.last().contains('"'), "Double quote in: ${cmd.last()}")
    }

    @Test
    fun `script uses SecurityElement Escape for XML safety`() {
        val notification = Notification(title = "Test", message = "Test")
        val cmd = sender.buildCommand(notification)
        val script = cmd[cmd.indexOf("-Command") + 1]
        assertTrue(script.contains("[System.Security.SecurityElement]::Escape"), "Expected XML escaping in: $script")
    }

    @Test
    fun `appName with single quotes is escaped in script`() {
        val evilSender = WindowsNotificationSender(appName = "Mesh'Evil")
        val notification = Notification(title = "Test", message = "Test")
        val cmd = evilSender.buildCommand(notification)
        val script = cmd[cmd.indexOf("-Command") + 1]
        // Single quotes should be doubled in PowerShell single-quoted strings
        assertTrue(script.contains("Mesh''Evil"), "Expected doubled quote in: $script")
    }
}
