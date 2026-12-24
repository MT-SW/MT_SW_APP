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

package org.meshtastic.feature.map.maplibre

import android.opengl.EGL14
import android.opengl.EGLConfig
import android.opengl.GLES20
import android.os.Build
import android.os.Debug
import android.os.Process
import android.system.Os
import android.system.OsConstants
import java.io.File

/** Asked of a throwaway 1x1 OpenGL ES context. The display is shared with the app, so it is never terminated. */
internal actual fun mapGraphicsInfo(): String {
    val device = "Android ${Build.VERSION.SDK_INT}, rdzenie ${Runtime.getRuntime().availableProcessors()}, OpenGL ES"
    return runCatching {
        val display = EGL14.eglGetDisplay(EGL14.EGL_DEFAULT_DISPLAY)
        val version = IntArray(2)
        check(EGL14.eglInitialize(display, version, 0, version, 1))
        val configs = arrayOfNulls<EGLConfig>(1)
        val wanted =
            intArrayOf(
                EGL14.EGL_RENDERABLE_TYPE,
                EGL14.EGL_OPENGL_ES2_BIT,
                EGL14.EGL_SURFACE_TYPE,
                EGL14.EGL_PBUFFER_BIT,
                EGL14.EGL_NONE,
            )
        check(EGL14.eglChooseConfig(display, wanted, 0, configs, 0, 1, IntArray(1), 0))
        val context =
            EGL14.eglCreateContext(
                display,
                configs[0],
                EGL14.EGL_NO_CONTEXT,
                intArrayOf(EGL14.EGL_CONTEXT_CLIENT_VERSION, 2, EGL14.EGL_NONE),
                0,
            )
        val surface =
            EGL14.eglCreatePbufferSurface(
                display,
                configs[0],
                intArrayOf(EGL14.EGL_WIDTH, 1, EGL14.EGL_HEIGHT, 1, EGL14.EGL_NONE),
                0,
            )
        try {
            check(EGL14.eglMakeCurrent(display, surface, surface, context))
            "$device: ${GLES20.glGetString(GLES20.GL_RENDERER)}, ${GLES20.glGetString(GLES20.GL_VENDOR)}, " +
                "${GLES20.glGetString(GLES20.GL_VERSION)}"
        } finally {
            EGL14.eglMakeCurrent(display, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)
            EGL14.eglDestroySurface(display, surface)
            EGL14.eglDestroyContext(display, context)
            EGL14.eglReleaseThread()
        }
    }
        .getOrElse { "$device: nie udało się odczytać (${it::class.simpleName})" }
}

internal actual fun mapProcessSample(): ProcessSample {
    val runtime = Runtime.getRuntime()
    return ProcessSample(
        cpuMillis = Process.getElapsedCpuTime(),
        threadMillis = threadTimes(),
        memory =
        "pamięć Java ${(runtime.totalMemory() - runtime.freeMemory()) / MEGABYTE} MB, " +
            "natywna ${Debug.getNativeHeapAllocatedSize() / MEGABYTE} MB",
    )
}

/**
 * Processor time of each thread from /proc, summed by name. The name is cut at the first space and loses its numbers,
 * so that a network thread's server name does not reach the log.
 */
private fun threadTimes(): Map<String, Long> = runCatching {
    val tick = MILLIS / Os.sysconf(OsConstants._SC_CLK_TCK)
    val times = mutableMapOf<String, Long>()
    File("/proc/self/task").listFiles().orEmpty().forEach { task ->
        // A thread may end while the list is read.
        val stat = runCatching { File(task, "stat").readText() }.getOrNull() ?: return@forEach
        val name = stat.substringAfter('(').substringBeforeLast(')').substringBefore(' ').trimEnd { !it.isLetter() }
        val fields = stat.substringAfterLast(") ").split(' ')
        val used = (fields[USER_TIME].toLong() + fields[SYSTEM_TIME].toLong()) * tick
        times[name] = (times[name] ?: 0) + used
    }
    times
}
    .getOrDefault(emptyMap())

private const val MEGABYTE = 1024 * 1024
private const val MILLIS = 1000L

// Positions after the name in /proc/<pid>/stat.
private const val USER_TIME = 11
private const val SYSTEM_TIME = 12
