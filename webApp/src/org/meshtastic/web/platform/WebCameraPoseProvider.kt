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
    // Every js("...") snippet references its Kotlin parameters inside the JS source, which detekt cannot see.
    "UnusedParameter",
    "MagicNumber",
)

package org.meshtastic.web.platform

import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import org.meshtastic.feature.map.hud.CameraPose
import org.meshtastic.feature.map.hud.CameraPoseProvider
import org.meshtastic.feature.map.hud.CameraPoseState
import org.meshtastic.feature.map.hud.Vec3
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Where the back camera looks, from the browser's orientation events (east, north, up; magnetic north). */
class WebCameraPoseProvider : CameraPoseProvider {
    override fun poseUpdates(): Flow<CameraPoseState> = callbackFlow {
        trySend(CameraPoseState())
        val watch =
            watchPose(
                onPose = { alpha, beta, gamma, screen ->
                    trySend(CameraPoseState(pose = pose(alpha, beta, gamma, screen)))
                },
                onUnavailable = { trySend(CameraPoseState(hasSensor = false)) },
            )
        awaitClose { stopPose(watch) }
    }
}

/**
 * The device axes of the W3C orientation angles (rotations Z, X', Y'' in degrees), turned with the screen: [screen] is
 * `screen.orientation.angle`. The back camera looks down the device's -Z.
 */
private fun pose(alpha: Double, beta: Double, gamma: Double, screen: Int): CameraPose {
    val a = alpha * PI / 180
    val b = beta * PI / 180
    val g = gamma * PI / 180
    val x =
        Vec3(
            cos(a) * cos(g) - sin(a) * sin(b) * sin(g),
            sin(a) * cos(g) + cos(a) * sin(b) * sin(g),
            -cos(b) * sin(g),
        )
    val y = Vec3(-sin(a) * cos(b), cos(a) * cos(b), sin(b))
    val forward =
        Vec3(
            -(cos(a) * sin(g) + sin(a) * sin(b) * cos(g)),
            -(sin(a) * sin(g) - cos(a) * sin(b) * cos(g)),
            -(cos(b) * cos(g)),
        )
    val (right, up) =
        when (screen) {
            90 -> negated(y) to x
            270 -> y to negated(x)
            180 -> negated(x) to negated(y)
            else -> x to y
        }
    return CameraPose(right = right, up = up, forward = forward)
}

private fun negated(v: Vec3) = Vec3(-v.x, -v.y, -v.z)

/** As the compass does: Safari sends nothing until asked from a tap, and a computer may register and never fire. */
private fun watchPose(onPose: (Double, Double, Double, Int) -> Unit, onUnavailable: () -> Unit): JsAny = js(
    """(() => {
        const watch = { listeners: [], timer: null };
        const listen = (target, type, handler, options) => {
            target.addEventListener(type, handler, options);
            watch.listeners.push(() => target.removeEventListener(type, handler, options));
        };
        if (typeof DeviceOrientationEvent === 'undefined') {
            onUnavailable();
            return watch;
        }
        let heard = false;
        const onOrientation = (event) => {
            if (typeof event.beta !== 'number' || typeof event.gamma !== 'number') return;
            let alpha = null;
            if (typeof event.webkitCompassHeading === 'number') alpha = (360 - event.webkitCompassHeading) % 360;
            else if (event.absolute && typeof event.alpha === 'number') alpha = event.alpha;
            if (alpha === null) return;
            heard = true;
            const angle = (screen.orientation && screen.orientation.angle) || 0;
            onPose(alpha, event.beta, event.gamma, angle);
        };
        const absolute = 'ondeviceorientationabsolute' in window;
        listen(window, absolute ? 'deviceorientationabsolute' : 'deviceorientation', onOrientation);
        const startTimer = () => {
            watch.timer = setTimeout(() => { if (!heard) onUnavailable(); }, 3000);
        };
        if (typeof DeviceOrientationEvent.requestPermission === 'function') {
            const ask = () => {
                watch.listeners.splice(1).forEach((remove) => remove());
                DeviceOrientationEvent.requestPermission()
                    .then((answer) => { if (answer === 'granted') startTimer(); else onUnavailable(); })
                    .catch(() => onUnavailable());
            };
            listen(document, 'click', ask, true);
            listen(document, 'touchend', ask, true);
        } else {
            startTimer();
        }
        return watch;
    })()""",
)

private fun stopPose(watch: JsAny): Unit = js(
    """{
        clearTimeout(watch.timer);
        watch.listeners.forEach((remove) => remove());
    }""",
)
