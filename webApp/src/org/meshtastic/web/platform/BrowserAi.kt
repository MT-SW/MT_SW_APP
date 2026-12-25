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
@file:Suppress("UnusedParameter", "TooManyFunctions", "MagicNumber") // read by name inside the js() bodies

package org.meshtastic.web.platform

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.await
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
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.util.awaitOrThrowException
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AiPlatform
import org.meshtastic.core.repository.AiRole
import org.meshtastic.core.repository.TranslatorModelState
import org.meshtastic.core.repository.UiPrefs
import org.meshtastic.feature.messaging.translation.AiTextEngine
import org.meshtastic.feature.messaging.translation.DictationLanguage
import kotlin.js.Promise
import kotlin.time.Duration.Companion.minutes

private const val DOWNLOADED_KEY = "mtsw-ai-models"
private const val CONTEXT_TOKENS = 4096
private const val WAV_HEADER = 44
private const val SAMPLE_SCALE = 32_768f
private const val SHARED_CHECK_MS = 3_000L

/** The same Whisper models as elsewhere, in the ONNX form the browser library reads. */
private val WHISPER_REPOS =
    mapOf(
        AiModels.WHISPER_SMALL_Q8 to "onnx-community/whisper-small",
        AiModels.WHISPER_MEDIUM_Q8 to "onnx-community/whisper-medium-ONNX",
    )

/**
 * The language models of the browser version: llama.cpp compiled to WebAssembly (wllama, MIT licence) runs them on the
 * user's computer, so no text leaves the browser. Dictation runs on Whisper with transformers.js (Apache-2.0). The
 * libraries are loaded from jsDelivr and the model files from Hugging Face the first time they are used; the models
 * stay in the browser's own storage. Only some of the app's models are offered.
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
        val text = setOf(AiModels.QWEN_08B, AiModels.BIELIK_15B, AiModels.G4_E2B)
        AiModels.limitedTo =
            mapOf(
                AiRole.ASSISTANT to text,
                AiRole.TRANSLATOR to text,
                // Gemma can hear too, but only Whisper is wired to the microphone here.
                AiRole.DICTATION to setOf(AiModels.WHISPER_SMALL_Q8, AiModels.WHISPER_MEDIUM_Q8),
            )
    }

    private val modelStates =
        MutableStateFlow<Map<String, TranslatorModelState>>(
            sharedItem(DOWNLOADED_KEY)
                .orEmpty()
                .split(',')
                .filter { it.isNotEmpty() }
                .associateWith {
                    TranslatorModelState.Ready
                },
        )
    override val states: StateFlow<Map<String, TranslatorModelState>> = modelStates

    // MT_SW: with several tabs each one says which models it uses, and sees what the others downloaded or removed.
    private val marks = mutableMapOf<String, JsAny>()

    private val loaded = MutableStateFlow<Set<String>>(emptySet())
    override val loadedModels: StateFlow<Set<String>> = loaded

    init {
        scope.launch { watchOtherTabs() }
    }

    private suspend fun watchOtherTabs() {
        while (true) {
            val chosen =
                setOf(
                    uiPrefs.assistantModelId.value,
                    uiPrefs.translatorModelId.value,
                    uiPrefs.dictationModelId.value,
                )
            val used = loaded.value + chosen - ""
            (marks.keys - used).forEach { id -> marks.remove(id)?.let(::releaseMark) }
            (used - marks.keys).forEach { id ->
                holdMark(markName(id, AppProfiles.current)).await<JsAny?>()?.let { marks[id] = it }
            }
            val stored = storedModels()
            modelStates.update { old ->
                old.filterNot { (id, state) -> state == TranslatorModelState.Ready && id !in stored } +
                    stored
                        .filter { old[it] !is TranslatorModelState.Downloading }
                        .associateWith { TranslatorModelState.Ready }
            }
            delay(SHARED_CHECK_MS)
        }
    }

    private fun markName(id: String, profile: Int) = "mtsw-ai-use:$id:$profile"

    private fun storedModels(): Set<String> =
        sharedItem(DOWNLOADED_KEY).orEmpty().split(',').filter { it.isNotEmpty() }.toSet()

    override suspend fun usedElsewhere(id: String): Boolean {
        val held = heldMarks("mtsw-ai-use:$id:").await<JsString>().toString().split(' ')
        return held.any { it.isNotEmpty() && it != AppProfiles.current.toString() }
    }

    private fun url(id: String): String? = AiModels.byId(id)?.takeIf { it.offered }?.activeFiles?.firstOrNull()?.url

    @Suppress("TooGenericExceptionCaught")
    override suspend fun download(id: String) {
        val whisper = WHISPER_REPOS[id]
        val url = whisper ?: url(id) ?: return
        if (downloads.containsKey(id)) return
        val abort = newAbort()
        downloads[id] = abort
        setState(id, TranslatorModelState.Downloading(0f))
        try {
            val progress: (Double) -> Unit = { fraction ->
                if (!isAborted(abort)) setState(id, TranslatorModelState.Downloading(fraction.toFloat()))
            }
            if (whisper != null) {
                loadWhisper(whisper, progress).awaitOrThrowException<JsAny?>()
            } else {
                downloadModel(url, abort, progress).awaitOrThrowException<JsAny?>()
            }
            // The speech library has no way to stop a download, so a cancelled one only is not counted.
            setState(id, TranslatorModelState.Ready.takeUnless { isAborted(abort) })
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
        val whisper = WHISPER_REPOS[id]
        val url = whisper ?: url(id) ?: return
        if (usedElsewhere(id)) return
        if (id in loaded.value) unloadModels()
        try {
            val removal = if (whisper != null) removeWhisper(whisper) else removeModel(url)
            removal.awaitOrThrowException<JsAny?>()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Logger.w { "Browser AI: the model could not be removed: ${e.message}" }
        }
        setState(id, null)
    }

    private fun setState(id: String, state: TranslatorModelState?) {
        modelStates.update { if (state == null) it - id else it + (id to state) }
        // Only this model's entry is changed; what other tabs wrote stays.
        val ready = if (state == TranslatorModelState.Ready) storedModels() + id else storedModels() - id
        setSharedItem(DOWNLOADED_KEY, ready.joinToString(","))
    }

    override val activeBackend: String
        get() =
            if (loaded.value.isEmpty()) {
                ""
            } else if (hasWebGpu()) {
                "GPU (WebGPU)"
            } else {
                "CPU"
            }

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

    /** [wav] is what the app records: a 44 byte header, then 16 kHz mono 16 bit samples. */
    override suspend fun transcribe(modelId: String, wav: ByteArray): String = oneAtATime.withLock {
        val repo = checkNotNull(WHISPER_REPOS[modelId]) { "This model cannot hear in the browser" }
        idle?.cancel()
        val count = (wav.size - WAV_HEADER) / 2
        val samples = newSamples(count)
        for (i in 0 until count) {
            val low = wav[WAV_HEADER + 2 * i].toInt() and 0xFF
            val high = wav[WAV_HEADER + 2 * i + 1].toInt()
            setSample(samples, i, ((high shl 8) or low) / SAMPLE_SCALE)
        }
        // The library cannot tell the language by itself, so "any language" falls back to the language of the browser.
        val language = DictationLanguage.hint.takeIf { it != "auto" } ?: browserLanguageCode()
        try {
            loadWhisper(repo) {}.awaitOrThrowException<JsAny?>()
            loaded.value += modelId
            hear(repo, samples, language).awaitOrThrowException<JsString>().toString().trim()
        } finally {
            unloadLater()
        }
    }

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
        unloadWhisper().awaitOrThrowException<JsAny?>()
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

private fun isAborted(controller: JsAny): Boolean = js("controller.signal.aborted")

private fun newSamples(count: Int): JsAny = js("new Float32Array(count)")

private fun setSample(samples: JsAny, index: Int, value: Float): Unit = js("{ samples[index] = value; }")

private fun browserLanguageCode(): String = js("(navigator.language || 'en').slice(0, 2).toLowerCase()")

// One speech model at a time, kept in globalThis.mtswEar; its files stay in the browser's "transformers-cache".
private fun loadWhisper(repo: String, onProgress: (Double) -> Unit): Promise<JsAny?> = js(
    """(async () => {
        if (globalThis.mtswEar?.repo === repo) return null;
        const lib = await import('https://cdn.jsdelivr.net/npm/@huggingface/transformers@4.3.2');
        await globalThis.mtswEar?.run.dispose();
        globalThis.mtswEar = null;
        const files = {};
        const run = await lib.pipeline('automatic-speech-recognition', repo, {
            dtype: 'q8',
            progress_callback: (p) => {
                if (p.status !== 'progress' || !p.total) return;
                files[p.file] = [p.loaded, p.total];
                const all = Object.values(files);
                const sum = (i) => all.reduce((a, f) => a + f[i], 0);
                onProgress(sum(0) / sum(1));
            },
        });
        globalThis.mtswEar = { repo, run };
        return null;
    })()""",
)

private fun hear(repo: String, samples: JsAny, language: String): Promise<JsString> =
    js("globalThis.mtswEar.run(samples, { language, task: 'transcribe' }).then((out) => out.text)")

private fun unloadWhisper(): Promise<JsAny?> = js(
    """(async () => {
        await globalThis.mtswEar?.run.dispose();
        globalThis.mtswEar = null;
        return null;
    })()""",
)

private fun removeWhisper(repo: String): Promise<JsAny?> = js(
    """(async () => {
        const cache = await caches.open('transformers-cache');
        for (const request of await cache.keys()) {
            if (request.url.includes('/' + repo + '/')) await cache.delete(request);
        }
        return null;
    })()""",
)

// The models are in the browser once for all tabs, so their list is not kept per profile.
private fun sharedItem(key: String): String? = js("(globalThis.__mtswRawStorage || localStorage).getItem(key)")

private fun setSharedItem(key: String, value: String): Unit =
    js("{ (globalThis.__mtswRawStorage || localStorage).setItem(key, value); }")

// A shared Web Lock says "this tab uses the model"; the browser frees it when the tab is gone.
private fun holdMark(name: String): Promise<JsAny?> = js(
    """(navigator.locks
        ? new Promise((resolve) => {
              navigator.locks.request(name, { mode: 'shared' }, () => new Promise((done) => resolve(done)));
          })
        : Promise.resolve(null))""",
)

private fun releaseMark(release: JsAny): Unit = js("{ release(); }")

private fun heldMarks(prefix: String): Promise<JsString> = js(
    """(navigator.locks
        ? navigator.locks.query().then((s) => s.held
              .filter((l) => l.name.startsWith(prefix))
              .map((l) => l.name.slice(prefix.length))
              .join(' '))
        : Promise.resolve(''))""",
)
