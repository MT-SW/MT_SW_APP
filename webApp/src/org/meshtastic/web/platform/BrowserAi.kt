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
@file:Suppress("UnusedParameter") // read by name inside the js() bodies

package org.meshtastic.web.platform

import co.touchlab.kermit.Logger
import kotlinx.browser.localStorage
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AiPlatform
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.messaging.translation.AiTextEngine
import kotlin.js.Promise
import kotlin.time.Duration.Companion.minutes

private const val DOWNLOADED_KEY = "mtsw-ai-models"
private const val CONTEXT_TOKENS = 4096

/**
 * The language models of the browser version: llama.cpp compiled to WebAssembly (wllama, MIT licence) runs them on the
 * user's computer, so no text leaves the browser. The library is loaded from jsDelivr and the model files from Hugging
 * Face the first time they are used; the model stays in the browser's own storage. Only the smallest models are offered.
 */
@Suppress("TooManyFunctions")
class BrowserAi(private val uiPrefs: UiPrefs) :
    AiModelStore,
    AiTextEngine {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val oneAtATime = Mutex()
    private val downloads = mutableMapOf<String, JsAny>()
    private var idle: Job? = null

    init {
        AiModels.platform = AiPlatform.DESKTOP
        // Every model stays on the list; the ones outside this set are greyed out and cannot be downloaded or run.
        AiModels.limitedTo = setOf(AiModels.QWEN_08B, AiModels.BIELIK_15B)
    }

    private val modelStates =
        MutableStateFlow<Map<String, TranslatorModelState>>(
            localStorage.getItem(DOWNLOADED_KEY).orEmpty().split(',').filter { it.isNotEmpty() }.associateWith {
                TranslatorModelState.Ready
            },
        )
    override val states: StateFlow<Map<String, TranslatorModelState>> = modelStates

    private val loaded = MutableStateFlow<Set<String>>(emptySet())
    override val loadedModels: StateFlow<Set<String>> = loaded

    private fun url(id: String): String? = AiModels.byId(id)?.takeIf { it.offered }?.activeFiles?.firstOrNull()?.url

    @Suppress("TooGenericExceptionCaught")
    override suspend fun download(id: String) {
        val url = url(id) ?: return
        if (downloads.containsKey(id)) return
        val abort = newAbort()
        downloads[id] = abort
        setState(id, TranslatorModelState.Downloading(0f))
        try {
            downloadModel(url, abort) { fraction ->
                setState(id, TranslatorModelState.Downloading(fraction.toFloat()))
            }
                .awaitOrThrowException<JsAny?>()
            setState(id, TranslatorModelState.Ready)
        } catch (e: CancellationException) {
            abortNow(abort)
            setState(id, null)
            throw e
        } catch (e: Exception) {
            Logger.w { "Browser AI: the model download failed: ${e.message}" }
            setState(id, TranslatorModelState.Failed(e.message.orEmpty()))
        } finally {
            downloads.remove(id)
        }
    }

    override fun cancelDownload(id: String) {
        downloads[id]?.let { abortNow(it) }
        setState(id, null)
    }

    @Suppress("TooGenericExceptionCaught")
    override suspend fun delete(id: String) {
        val url = url(id) ?: return
        if (id in loaded.value) unloadModels()
        try {
            removeModel(url).awaitOrThrowException<JsAny?>()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Logger.w { "Browser AI: the model could not be removed: ${e.message}" }
        }
        setState(id, null)
    }

    private fun setState(id: String, state: TranslatorModelState?) {
        modelStates.update { if (state == null) it - id else it + (id to state) }
        val ready = modelStates.value.filterValues { it == TranslatorModelState.Ready }.keys
        localStorage.setItem(DOWNLOADED_KEY, ready.joinToString(","))
    }

    override val activeBackend: String
        get() = if (loaded.value.isEmpty()) "" else if (hasWebGpu()) "GPU (WebGPU)" else "CPU"

    override fun contextTokens(modelId: String): Int = CONTEXT_TOKENS

    override suspend fun chat(
        modelId: String,
        messages: List<Pair<String, String>>,
        maxTokens: Int,
        temperature: Float,
        onPiece: (String) -> Unit,
        jsonSchema: String?,
        thinking: Boolean,
    ): String = oneAtATime.withLock {
        val url = checkNotNull(url(modelId)) { "This model is not available in the browser" }
        idle?.cancel()
        val request =
            JsonArray(
                messages.map { (role, text) ->
                    JsonObject(mapOf("role" to JsonPrimitive(role), "content" to JsonPrimitive(text)))
                },
            )
                .toString()
        val abort = newAbort()
        try {
            loadModel(url, CONTEXT_TOKENS).awaitOrThrowException<JsAny?>()
            loaded.value = setOf(modelId)
            complete(request, maxTokens, temperature.toDouble(), jsonSchema.orEmpty(), thinking, abort, onPiece)
                .awaitOrThrowException<JsString>()
                .toString()
        } catch (e: CancellationException) {
            abortNow(abort)
            throw e
        } finally {
            unloadLater()
        }
    }

    override suspend fun transcribe(modelId: String, wav: ByteArray): String =
        error("Dictation is not available in the browser")

    private fun unloadLater() {
        val wait = uiPrefs.aiIdleUnloadMinutes.value
        if (wait <= 0) return
        idle = scope.launch {
            delay(wait.minutes)
            unloadModels()
        }
    }

    override suspend fun unloadModels() {
        unload().awaitOrThrowException<JsAny?>()
        loaded.value = emptySet()
    }

    override suspend fun unloadNow() = unloadModels()
}

private fun hasWebGpu(): Boolean = js("'gpu' in navigator")

private fun newAbort(): JsAny = js("new AbortController()")

private fun abortNow(controller: JsAny): Unit = js("controller.abort()")

// The library and what is loaded live in globalThis.mtswAi, made by the first call that needs it.
private fun downloadModel(url: String, abort: JsAny, onProgress: (Double) -> Unit): Promise<JsAny?> = js(
    """(async () => {
        const lib = await import('https://cdn.jsdelivr.net/npm/@wllama/wllama@4.1.0/esm/index.js');
        await new lib.ModelManager().downloadModel(url, {
            signal: abort.signal,
            progressCallback: ({ loaded, total }) => onProgress(total > 0 ? loaded / total : 0),
        });
        return null;
    })()""",
)

private fun removeModel(url: String): Promise<JsAny?> = js(
    """(async () => {
        const lib = await import('https://cdn.jsdelivr.net/npm/@wllama/wllama@4.1.0/esm/index.js');
        for (const model of await new lib.ModelManager().getModels({ includeInvalid: true })) {
            if (model.url === url) await model.remove();
        }
        return null;
    })()""",
)

private fun loadModel(url: String, context: Int): Promise<JsAny?> = js(
    """(async () => {
        const base = 'https://cdn.jsdelivr.net/npm/@wllama/wllama@4.1.0/esm/';
        const lib = await import(base + 'index.js');
        const ai = globalThis.mtswAi ??= { engine: new lib.Wllama({ default: base + 'wasm/wllama.wasm' }), url: null };
        if (ai.url === url) return null;
        ai.url = null;
        await ai.engine.exit();
        await ai.engine.loadModelFromUrl(url, { n_ctx: context, n_parallel: 1 });
        ai.url = url;
        return null;
    })()""",
)

private fun complete(
    messages: String,
    maxTokens: Int,
    temperature: Double,
    schema: String,
    thinking: Boolean,
    abort: JsAny,
    onPiece: (String) -> Unit,
): Promise<JsString> = js(
    """(async () => {
        const request = {
            messages: JSON.parse(messages),
            temperature,
            stream: true,
            abortSignal: abort.signal,
            chat_template_kwargs: { enable_thinking: thinking },
        };
        if (maxTokens > 0) request.max_tokens = maxTokens;
        if (schema) {
            request.response_format = {
                type: 'json_schema',
                json_schema: { name: 'answer', schema: JSON.parse(schema), strict: true },
            };
        }
        let text = '';
        for await (const chunk of await globalThis.mtswAi.engine.createChatCompletion(request)) {
            const piece = chunk.choices[0]?.delta?.content;
            if (piece) { text += piece; onPiece(piece); }
        }
        return text;
    })()""",
)

private fun unload(): Promise<JsAny?> = js(
    """(async () => {
        const ai = globalThis.mtswAi;
        if (ai) { ai.url = null; await ai.engine.exit(); }
        return null;
    })()""",
)
