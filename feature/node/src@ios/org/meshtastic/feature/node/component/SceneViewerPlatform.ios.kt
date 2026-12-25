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
@file:Suppress("LambdaParameterInRestartableEffect", "ReturnCount")

package org.meshtastic.feature.node.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.viewinterop.UIKitView
import co.touchlab.kermit.Logger
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.delay
import org.meshtastic.core.model.ScreenColors
import org.meshtastic.core.ui.component.LocalWindowFade
import org.meshtastic.feature.node.model.GlbBounds
import org.meshtastic.sdk.DisplayImage
import platform.CoreGraphics.CGRectMake
import platform.Foundation.NSBundle
import platform.Foundation.NSFileManager
import platform.Foundation.NSString
import platform.Foundation.NSTemporaryDirectory
import platform.Foundation.NSURL
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.create
import platform.Foundation.writeToFile
import platform.UIKit.UIColor
import platform.UIKit.UIView
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

private const val MILLIS_PER_SECOND = 1000.0
private const val SCREEN_ATTEMPTS = 50
private const val SCREEN_RETRY_MILLIS = 100L

private class ViewerPage(val dir: String, val html: String)

/**
 * Writes the page for the 3D view into a temporary folder: the bundled `model-viewer` library (Google, Apache-2.0) and
 * the model, which the page reads from its own text so no network and no file access from the page is needed.
 */
@OptIn(ExperimentalEncodingApi::class, ExperimentalForeignApi::class, BetaInteropApi::class)
private fun prepareViewerPage(glb: ByteArray, style: ModelViewerStyle): ViewerPage? {
    val library = NSBundle.mainBundle.pathForResource("model-viewer.min", ofType = "js") ?: return null
    val fm = NSFileManager.defaultManager
    val dir = NSTemporaryDirectory().trimEnd('/') + "/device-viewer"
    fm.createDirectoryAtPath(dir, withIntermediateDirectories = true, attributes = null, error = null)
    val target = "$dir/model-viewer.min.js"
    fm.removeItemAtPath(target, error = null)
    if (!fm.copyItemAtPath(library, toPath = target, error = null)) return null
    val page =
        """
        <!doctype html><html><head><meta name="viewport" content="width=device-width,initial-scale=1">
        <style>html,body{margin:0;height:100%;background:${style.backgroundCss};overflow:hidden}
        model-viewer{width:100%;height:100%;background:transparent;--poster-color:transparent;${style.hiddenCss};transition:${style.transitionCss}}
        model-viewer.shown{opacity:1}</style>
        <script src="model-viewer.min.js"></script></head><body>
        <model-viewer id="v" camera-controls touch-action="none" environment-image="neutral" shadow-intensity="0.6"
          exposure="1.1" camera-orbit="30deg 70deg auto" interaction-prompt="none"></model-viewer>
        <script>
        const b=atob("${Base64.encode(glb)}");const a=new Uint8Array(b.length);
        for(let i=0;i<b.length;i++)a[i]=b.charCodeAt(i);
        document.getElementById('v').addEventListener('load',e=>e.target.classList.add('shown'));
        document.getElementById('v').src=URL.createObjectURL(new Blob([a],{type:'model/gltf-binary'}));
        </script>
        <script>
        $MODEL_VIEWER_SCREEN_SCRIPT
        </script></body></html>
        """
            .trimIndent()
    val path = "$dir/index.html"
    val ok =
        NSString.create(string = page)
            .writeToFile(path, atomically = true, encoding = NSUTF8StringEncoding, error = null)
    return if (ok) ViewerPage(dir, path) else null
}

private fun Color.toUIColor(): UIColor =
    UIColor(red = red.toDouble(), green = green.toDouble(), blue = blue.toDouble(), alpha = 1.0)

/** The 3D device view: the model is shown in a web view with `model-viewer`, so it can be turned with a finger. */
@OptIn(ExperimentalForeignApi::class)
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
    val style = rememberModelViewerStyle()
    val model = remember(glb, screen) { glbWithScreen(glb, screen) }
    val page = remember(model, style.backgroundCss, style.transitionCss) { prepareViewerPage(model, style) }
    if (page == null) {
        LaunchedEffect(Unit) { onError() }
        return
    }
    val fade = LocalWindowFade.current
    var view by remember(page) { mutableStateOf<WKWebView?>(null) }
    MirrorOnPage(view, screenFrame, screenColors)
    // The factory runs once per view, so a changed model (the banana beside it) needs a new view to load its page.
    key(page) {
        UIKitView(
            factory = {
                val web = WKWebView(frame = CGRectMake(0.0, 0.0, 0.0, 0.0), configuration = WKWebViewConfiguration())
                web.opaque = false
                val background = style.background.toUIColor()
                web.backgroundColor = background
                web.scrollView.backgroundColor = background
                web.scrollView.bounces = false
                val readAccess = NSURL.fileURLWithPath(page.dir)
                web.loadFileURL(NSURL.fileURLWithPath(page.html), allowingReadAccessToURL = readAccess)
                // The view and its background fade in with the window: a native view takes no Compose modifier.
                if (style.fadeMillis > 0) {
                    web.alpha = 0.0
                    UIView.animateWithDuration(style.fadeMillis / MILLIS_PER_SECOND) { web.alpha = 1.0 }
                }
                view = web
                web
            },
            modifier = modifier,
            // The window is closing: the view goes with it.
            update = { web ->
                if (fade?.closing == true) {
                    UIView.animateWithDuration(fade.closeMillis / MILLIS_PER_SECOND) { web.alpha = 0.0 }
                }
            },
        )
    }
}

internal actual val deviceModelDrawsScreen: Boolean = true

/**
 * Hands the frame to the page's script, asking again while the page is still loading: a still screen sends no second
 * frame.
 */
@OptIn(ExperimentalEncodingApi::class)
@Composable
private fun MirrorOnPage(web: WKWebView?, frame: DisplayImage?, colors: ScreenColors?) {
    LaunchedEffect(web, frame, colors) {
        if (web == null || frame == null) return@LaunchedEffect
        val rgba = frame.screenRgba(colors) ?: return@LaunchedEffect
        val script =
            "window.mtswScreen ? (window.mtswScreen(document.getElementById('v'), ${frame.width}, " +
                "${frame.height}, '${Base64.encode(rgba)}'), 'ok') : 'wait'"
        var delivered = false
        var attempts = 0
        while (!delivered && attempts++ < SCREEN_ATTEMPTS) {
            web.evaluateJavaScript(script) { result, _ -> if (result == "ok") delivered = true }
            delay(SCREEN_RETRY_MILLIS)
        }
        if (!delivered) Logger.w { "3D model: the page did not take the screen frame" }
    }
}
