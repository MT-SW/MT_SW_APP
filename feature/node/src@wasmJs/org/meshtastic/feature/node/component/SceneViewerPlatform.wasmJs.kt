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
package org.meshtastic.feature.node.component

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.HtmlElementView
import org.meshtastic.core.model.ScreenColors
import org.meshtastic.core.ui.component.LocalWindowFade
import org.meshtastic.feature.node.model.GlbBounds
import org.meshtastic.sdk.DisplayImage
import org.w3c.dom.HTMLElement
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

/** Room under the element for the model's copyright button: the element covers what Compose draws beneath it. */
private val NOTICE_ROOM = 72.dp

/** The 3D device view in the browser: the same bundled `model-viewer` library (Google, Apache-2.0) as on iPhone. */
@OptIn(ExperimentalComposeUiApi::class, ExperimentalEncodingApi::class) // HtmlElementView, Base64
@Composable
internal actual fun DeviceModelScene(
    glb: ByteArray,
    bounds: GlbBounds,
    onError: () -> Unit,
    modifier: Modifier,
    visible: Boolean,
    screen: GlbBounds?,
    screenFrame: DisplayImage?,
    screenColors: ScreenColors?,
) {
    if (!visible) return
    val currentOnError by rememberUpdatedState(onError)
    val style = rememberModelViewerStyle()
    val holder = remember { createModelHolder { currentOnError() } }

    HtmlElementView(factory = { holder }, modifier = modifier.padding(bottom = NOTICE_ROOM))

    LaunchedEffect(holder, style.backgroundCss, style.transitionCss) {
        styleModelHolder(holder, style.backgroundCss, style.hiddenCss, style.transitionCss)
    }
    LaunchedEffect(holder) { fadeHolder(holder, 0.0, 1.0, style.fadeMillis) }
    val fade = LocalWindowFade.current
    val closing = fade?.closing == true
    LaunchedEffect(holder, closing) { if (closing) fadeHolder(holder, 1.0, 0.0, fade?.closeMillis ?: 0) }
    val model = remember(glb, screen) { glbWithScreen(glb, screen) }
    LaunchedEffect(holder, model) { showModel(holder, Base64.encode(model)) }
    LaunchedEffect(holder) { installScreenScript(MODEL_VIEWER_SCREEN_SCRIPT) }
    LaunchedEffect(holder, screenFrame, screenColors) {
        val frame = screenFrame ?: return@LaunchedEffect
        val rgba = frame.screenRgba(screenColors) ?: return@LaunchedEffect
        installScreenScript(MODEL_VIEWER_SCREEN_SCRIPT)
        showScreen(holder, frame.width, frame.height, Base64.encode(rgba))
    }
    DisposableEffect(holder) { onDispose { releaseModel(holder) } }
}

internal actual val deviceModelDrawsScreen: Boolean = true

private fun installScreenScript(source: String) {
    js(
        """{
        if (window.mtswScreen) return;
        const script = document.createElement('script');
        script.textContent = source;
        document.head.appendChild(script);
    }""",
    )
}

private fun showScreen(holder: HTMLElement, width: Int, height: Int, base64: String) {
    js("""{ window.mtswScreen(holder.firstElementChild, width, height, base64); }""")
}

private fun createModelHolder(onError: () -> Unit): HTMLElement = js(
    """{
    const holder = document.createElement('div');
    holder.style.cssText = 'width:100%;height:100%;overflow:hidden;';
    const viewer = document.createElement('model-viewer');
    const settings = {
        'camera-controls': '', 'touch-action': 'none', 'environment-image': 'neutral', 'shadow-intensity': '0.6',
        'exposure': '1.1', 'camera-orbit': '30deg 70deg auto', 'interaction-prompt': 'none'
    };
    for (const name in settings) viewer.setAttribute(name, settings[name]);
    viewer.style.cssText = 'width:100%;height:100%;display:block;background:transparent;--poster-color:transparent';
    viewer.addEventListener('load', () => { viewer.style.opacity = '1'; });
    viewer.addEventListener('error', () => onError());
    holder.appendChild(viewer);
    if (!customElements.get('model-viewer') && !document.getElementById('mtsw-model-viewer')) {
        const script = document.createElement('script');
        script.id = 'mtsw-model-viewer';
        script.src = 'lib/model-viewer/model-viewer.min.js';
        script.onerror = () => { script.remove(); onError(); };
        document.head.appendChild(script);
    }
    return holder;
}""",
)

private fun styleModelHolder(holder: HTMLElement, background: String, hidden: String, transition: String) {
    js(
        """{
        const viewer = holder.firstElementChild;
        holder.style.background = background;
        viewer.style.transition = transition;
        if (!viewer.loaded) hidden.split(';').forEach((rule) => {
            const [name, value] = rule.split(':');
            if (value) viewer.style.setProperty(name, value);
        });
    }""",
    )
}

// The element and its background fade with the window: a page element takes no Compose modifier.
private fun fadeHolder(holder: HTMLElement, from: Double, to: Double, millis: Int) {
    js(
        """{
        if (millis > 0) holder.animate([{ opacity: from }, { opacity: to }],
            { duration: millis, easing: 'cubic-bezier(0.37,0,0.63,1)', fill: 'forwards' });
    }""",
    )
}

private fun showModel(holder: HTMLElement, base64: String) {
    js(
        """{
        const viewer = holder.firstElementChild;
        const bytes = Uint8Array.from(atob(base64), (c) => c.charCodeAt(0));
        if (holder.mtswUrl) URL.revokeObjectURL(holder.mtswUrl);
        holder.mtswUrl = URL.createObjectURL(new Blob([bytes], { type: 'model/gltf-binary' }));
        viewer.setAttribute('src', holder.mtswUrl);
    }""",
    )
}

private fun releaseModel(holder: HTMLElement) {
    js("""{ if (holder.mtswUrl) URL.revokeObjectURL(holder.mtswUrl); holder.mtswUrl = null; }""")
}
