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
    "MagicNumber",
    "NestedBlockDepth",
    "ReturnCount",
    "TooGenericExceptionCaught",
    "TooManyFunctions",
    "InjectDispatcher",
    "SuspendFunSwallowedCancellation",
)

package org.meshtastic.feature.messaging.translation

import co.touchlab.kermit.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.meshtastic.core.common.profile.AppProfiles
import org.meshtastic.core.common.util.tryProcessLock
import org.meshtastic.core.common.util.withProcessLock
import org.meshtastic.core.repository.AiEngine
import org.meshtastic.core.repository.AiFileKind
import org.meshtastic.core.repository.AiModelFile
import org.meshtastic.core.repository.AiModelInfo
import org.meshtastic.core.repository.AiModelStore
import org.meshtastic.core.repository.AiModels
import org.meshtastic.core.repository.AiStorageInfo
import org.meshtastic.core.repository.AiStorageMove
import org.meshtastic.core.repository.TranslatorModelState
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL

/**
 * A program a model needs besides its own files (the llama.cpp or whisper.cpp program on a computer). It is fetched
 * together with the first model that needs it, and only when the user starts that download.
 */
interface AiEngineInstaller {
    /** True when this installer provides the program for [engine]. */
    fun handles(engine: AiEngine): Boolean

    /** True when this device has an NPU that the engine programs can use. */
    val npuSupported: Boolean
        get() = false

    /** Size of the download in megabytes while [engine] is not installed yet, 0 when it is ready. */
    fun missingMb(engine: AiEngine): Int

    /** Downloads and unpacks the program for [engine]; [onProgress] gets 0..1. Throws when it cannot. */
    suspend fun ensure(engine: AiEngine, onProgress: (Float) -> Unit)
}

/**
 * Keeps the downloaded state of every model in [AiModels.all]. Every model is a set of files downloaded here into one
 * folder per model under [ggufDir]. A model's engine program (if it needs one) comes from [installer]. Several models
 * can be on the device at once and each is downloaded, cancelled and deleted on its own.
 */
class AiModelStoreImpl(
    val ggufDir: File,
    private val installer: AiEngineInstaller? = null,
    private val location: AiStorageLocation? = null,
    /** MT_SW: the models chosen in this window, for the other windows to leave alone. */
    private val chosen: Flow<Set<String>> = flowOf(emptySet()),
) : AiModelStore {

    private val storageState = MutableStateFlow(storageInfoNow(withSize = false))
    private val storageMoveState = MutableStateFlow<AiStorageMove>(AiStorageMove.Idle)
    private val askFolderState = MutableStateFlow(location?.needsFirstQuestion() == true)

    override val npuAvailable: Boolean
        get() = installer?.npuSupported == true

    override val storage: StateFlow<AiStorageInfo?> = storageState
    override val storageMove: StateFlow<AiStorageMove> = storageMoveState
    override val askStorageFolder: StateFlow<Boolean> = askFolderState

    /** [withSize] counts every file of the data folder, which takes seconds: never on the UI thread. */
    private fun storageInfoNow(withSize: Boolean): AiStorageInfo? = location?.let { l ->
        AiStorageInfo(
            l.base.path,
            l.freeMb(),
            l.choices.map { it.path },
            l.nextBase?.path,
            l.canChange,
            if (withSize) l.movableMb() else null,
            l.previousError(),
        )
    }

    override fun storageFolderAsked() {
        location?.markAsked()
        askFolderState.value = false
    }

    override suspend fun pickStorageFolder(): String? = location?.folderPicker?.invoke()

    override suspend fun moveStorage(folder: String) {
        val l = location ?: return
        if (storageMoveState.value is AiStorageMove.Moving) return
        val busy = gguf.value.values.any { it is TranslatorModelState.Downloading }
        if (busy) {
            storageMoveState.value = AiStorageMove.Failed("a model is being downloaded, wait until it finishes")
            return
        }
        // Phone: the files are copied now, so the models in memory are switched off first so nothing keeps them open.
        // Computer: only a request is saved (the copy is made at the next start), nothing needs to be switched off.
        if (withContext(Dispatchers.IO) { l.movableMb() } == null) unloadAll?.invoke()
        storageMoveState.value = AiStorageMove.Moving(0f)
        val error = l.move(File(folder)) { storageMoveState.value = AiStorageMove.Moving(it) }
        storageMoveState.value = if (error == null) AiStorageMove.Done else AiStorageMove.Failed(error)
        storageState.value = withContext(Dispatchers.IO) { storageInfoNow(withSize = true) }
    }

    override fun freeSpaceAfterMb(id: String): Long? {
        val l = location ?: return null
        val model = AiModels.byId(id) ?: return null
        val engineMb = installer?.takeIf { it.handles(model.engine) }?.missingMb(model.engine) ?: 0
        return l.freeMb(ggufDir) - model.sizeMb - engineMb
    }

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private val gguf = MutableStateFlow(initialGgufStates())
    private val jobs = HashMap<String, Job>()

    private val legacyFreed = MutableStateFlow(0)

    /**
     * Megabytes freed when the files of the old engine (Google LiteRT-LM) were removed at this start of the app; 0 when
     * nothing was removed. The settings show a short notice for it.
     */
    override val legacyFreedMb: StateFlow<Int> = legacyFreed

    init {
        scope.launch(Dispatchers.IO) { storageState.value = storageInfoNow(withSize = true) }
        scope.launch(Dispatchers.IO) {
            cleanLegacyOnce()
            // The NLLB-200 model (CC BY-NC) was removed from the app: delete what an older version downloaded.
            val _ = runCatching { location?.translatorDir?.deleteRecursively() }
            cleanRetiredModels()
            cleanReplacedFiles()
        }
    }

    /**
     * Removes files of a known model that are no longer the one this system uses (an older kind of the same model, for
     * example the K-quant file replaced by the Q4_0 one on phones), so they do not take gigabytes for nothing. Only
     * model files inside the app's own model folders are touched; the files in use and unfinished downloads are kept.
     */
    private fun cleanReplacedFiles() {
        runCatching {
            var bytes = 0L
            AiModels.all.forEach { model ->
                val dir = modelDir(model)
                if (!dir.isDirectory) return@forEach
                val keep = model.activeFiles.map { it.fileName }.toSet()
                dir.listFiles()
                    ?.filter { f ->
                        f.isFile &&
                            (f.name.endsWith(".gguf") || f.name.endsWith(".gguf.part")) &&
                            f.name.removeSuffix(".part") !in keep
                    }
                    ?.forEach { f ->
                        bytes += f.length()
                        f.delete()
                    }
            }
            val mb = (bytes / MB).toInt()
            if (mb > 0) Logger.i(tag = TAG) { "Removed replaced model files: $mb MB" }
        }
            .onFailure { Logger.w(tag = TAG, throwable = it) { "Removing replaced model files failed: ${it.message}" } }
    }

    /*
     * Removes what the old engine left (its model files and its cache) once, the first time the app starts with the new
     * engine. Only files the app itself downloaded into its own model folder are touched, and never again afterwards,
     * so a model the user downloads later is never removed by this.
     */

    /**
     * Removes the files of models that a newer one replaced (see [AiModels.retiredModelIds]); nothing happens when
     * there are none.
     */
    private fun cleanRetiredModels() {
        runCatching {
            AiModels.retiredModelIds
                .map { File(ggufDir, it) }
                .filter { it.exists() }
                .forEach { dir ->
                    val mb = (dir.walkTopDown().filter { it.isFile }.sumOf { it.length() } / MB).toInt()
                    dir.deleteRecursively()
                    Logger.i(tag = TAG) { "Removed a model that a newer one replaced: ${dir.name} ($mb MB)" }
                }
        }
            .onFailure { Logger.w(tag = TAG, throwable = it) { "Removing replaced models failed: ${it.message}" } }
    }

    private fun cleanLegacyOnce() {
        val marker = File(ggufDir.parentFile ?: return, LEGACY_MARKER)
        if (marker.exists()) return
        var bytes = 0L
        fun remove(file: File) {
            if (!file.exists()) return
            bytes += file.walkTopDown().filter { it.isFile }.sumOf { it.length() }
            file.deleteRecursively()
        }
        runCatching {
            AiModels.legacyModelIds.forEach { remove(File(ggufDir, it)) }
            ggufDir.listFiles()?.filter { it.name == "cache" || it.name.startsWith("cache-") }?.forEach { remove(it) }
            ggufDir.walkTopDown().filter { it.isFile && it.name.endsWith(".litertlm") }.forEach { remove(it) }
            marker.writeText("old engine files removed")
        }
            .onFailure { Logger.w(tag = TAG, throwable = it) { "Removing the old engine files failed: ${it.message}" } }
        val mb = (bytes / MB).toInt()
        if (mb > 0) Logger.i(tag = TAG) { "Removed the files of the old engine: $mb MB" }
        legacyFreed.value = mb
    }

    /** Called before a model is deleted so the engine can release its file first. */
    @Volatile var beforeModelDelete: (suspend () -> Unit)? = null

    /** Set by the engines: stops every running model. */
    @Volatile var unloadAll: (suspend () -> Unit)? = null

    /** Set by the engines: forgets the remembered failed chip attempts. */
    @Volatile var clearAttempts: (suspend () -> Unit)? = null

    private val loadedBy = MutableStateFlow<Map<String, String>>(emptyMap())

    override val loadedModels: StateFlow<Set<String>> =
        loadedBy.map { it.values.toSet() }.stateIn(scope, SharingStarted.Eagerly, emptySet())

    /** An engine ([engine] names it) says which model it now holds in memory; null when it holds none. */
    fun reportLoaded(engine: String, modelId: String?) {
        loadedBy.update { if (modelId == null) it - engine else it + (engine to modelId) }
    }

    override suspend fun unloadModels() {
        unloadAll?.invoke()
    }

    override suspend fun clearFailedAttempts() {
        clearAttempts?.invoke()
    }

    override val states: StateFlow<Map<String, TranslatorModelState>> = gguf

    // MT_SW: with several windows each one says which models it uses, and sees what the others downloaded or removed.
    private val marks = mutableMapOf<String, () -> Unit>()

    init {
        if (AppProfiles.windows != null) {
            scope.launch {
                combine(loadedBy, chosen) { loaded, picked -> loaded.values.toSet() + picked }
                    .collectLatest { used ->
                        while (true) {
                            mark(used)
                            lookAgain()
                            delay(SHARED_CHECK_MS)
                        }
                    }
            }
        }
    }

    private fun markPath(id: String, profile: Int) = File(ggufDir, "$id.inuse$profile").path

    private fun mark(used: Set<String>) = synchronized(marks) {
        (marks.keys - used).forEach { marks.remove(it)?.invoke() }
        (used - marks.keys).forEach { id ->
            tryProcessLock(markPath(id, AppProfiles.current))?.let { marks[id] = it }
        }
    }

    private fun lookAgain() = gguf.update { old ->
        old.mapValues { (id, state) ->
            val model = AiModels.byId(id)
            when {
                model == null || state is TranslatorModelState.Downloading -> state
                isComplete(model) -> TranslatorModelState.Ready
                state == TranslatorModelState.Ready -> TranslatorModelState.NotDownloaded
                else -> state
            }
        }
    }

    override suspend fun usedElsewhere(id: String): Boolean = withContext(Dispatchers.IO) {
        AppProfiles.windows != null &&
            (AppProfiles.MAIN..AppProfiles.LAST).any { profile ->
                if (profile == AppProfiles.current) {
                    false
                } else {
                    val free = tryProcessLock(markPath(id, profile))
                    free?.invoke()
                    free == null
                }
            }
    }

    override suspend fun download(id: String) {
        val model = AiModels.byId(id) ?: return
        // After a move was saved, the files of this run are deleted at the next start: a download now would be lost.
        if (location?.nextBase != null) {
            setGguf(id, TranslatorModelState.Failed("restart the app first"))
            return
        }
        if (!model.engineReady) return
        if (gguf.value[id] is TranslatorModelState.Downloading) return
        if (isComplete(model)) {
            setGguf(id, TranslatorModelState.Ready)
            return
        }
        val dir = modelDir(model)
        dir.mkdirs()
        val engineMb = installer?.takeIf { it.handles(model.engine) }?.missingMb(model.engine) ?: 0
        // Leave a little room beyond the model size so a nearly full disk fails early instead of half-way.
        if (dir.usableSpace < (model.sizeMb + engineMb).toLong() * MB * SPACE_MARGIN) {
            setGguf(id, TranslatorModelState.Failed("not enough free space"))
            return
        }
        setGguf(id, TranslatorModelState.Downloading(0f))
        val job = currentCoroutineContext()[Job]
        if (job != null) synchronized(jobs) { jobs[id] = job }
        try {
            withContext(Dispatchers.IO) {
                val total = (model.sizeMb + engineMb).toFloat().coerceAtLeast(1f)
                var done = 0f
                if (engineMb > 0) {
                    installer?.ensure(model.engine) { fraction ->
                        setGguf(id, TranslatorModelState.Downloading((fraction * engineMb / total).coerceIn(0f, 0.99f)))
                    }
                    done += engineMb
                }
                for (file in model.activeFiles) {
                    val size = fileSizeMb(model, file).toFloat()
                    val before = done
                    val target = File(dir, file.fileName)
                    // MT_SW: another window may be downloading the same file; then this one waits and finds it there.
                    withProcessLock(target.path) {
                        if (!target.isFile || target.length() < expectedBytes(model, file)) {
                            downloadFile(file, target) { fraction ->
                                val all = ((before + fraction * size) / total).coerceIn(0f, 0.99f)
                                setGguf(id, TranslatorModelState.Downloading(all))
                            }
                        }
                    }
                    done += size
                }
            }
            setGguf(id, TranslatorModelState.Ready)
        } catch (e: CancellationException) {
            setGguf(id, TranslatorModelState.Failed("cancelled"))
            throw e
        } catch (e: Exception) {
            Logger.w(tag = TAG, throwable = e) { "Download of ${model.name} failed: ${e.message}" }
            setGguf(id, TranslatorModelState.Failed(e.message ?: "download failed"))
        } finally {
            synchronized(jobs) { jobs.remove(id) }
        }
    }

    override fun cancelDownload(id: String) {
        synchronized(jobs) { jobs[id] }?.cancel()
    }

    override suspend fun delete(id: String) {
        val model = AiModels.byId(id) ?: return
        if (usedElsewhere(id)) {
            Logger.i(tag = TAG) { "Model ${model.id} is used in another window, not deleted" }
            return
        }
        cancelDownload(id)
        beforeModelDelete?.invoke()
        withContext(Dispatchers.IO) {
            val dir = modelDir(model)
            // A download of this model in another window is let finish first, so no half file is left behind.
            model.activeFiles.forEach { file -> withProcessLock(File(dir, file.fileName).path) {} }
            dir.deleteRecursively()
        }
        setGguf(id, TranslatorModelState.NotDownloaded)
    }

    /** Absolute path of a downloaded model file (the model itself), or null while the model is not complete. */
    fun fileOf(id: String): File? = fileOf(id, AiFileKind.MODEL)

    /**
     * Absolute path of the file of the given [kind] (for example the hearing part), or null when there is none or it is
     * not complete.
     */
    fun fileOf(id: String, kind: AiFileKind): File? {
        val model = AiModels.byId(id) ?: return null
        val file = model.activeFiles.firstOrNull { it.kind == kind } ?: return null
        return File(modelDir(model), file.fileName).takeIf { isComplete(model) }
    }

    private fun modelDir(model: AiModelInfo) = File(ggufDir, model.id)

    /** The real size of one file; a model that does not list it falls back to the whole model size. */
    private fun fileSizeMb(model: AiModelInfo, file: AiModelFile): Int = file.sizeMb.takeIf { it > 0 } ?: model.sizeMb

    private fun expectedBytes(model: AiModelInfo, file: AiModelFile): Long =
        fileSizeMb(model, file).toLong() * MB * MIN_COMPLETE_FRACTION / 100

    private fun isComplete(model: AiModelInfo): Boolean = model.activeFiles.isNotEmpty() &&
        model.activeFiles.all { f ->
            val file = File(modelDir(model), f.fileName)
            file.isFile && file.length() >= expectedBytes(model, f)
        }

    private fun initialGgufStates(): Map<String, TranslatorModelState> = AiModels.all
        .filter { it.engineReady }
        .associate {
            it.id to (if (isComplete(it)) TranslatorModelState.Ready else TranslatorModelState.NotDownloaded)
        }

    private fun setGguf(id: String, state: TranslatorModelState) {
        gguf.update { it + (id to state) }
    }

    private suspend fun downloadFile(spec: AiModelFile, target: File, onProgress: (Float) -> Unit) {
        val url = spec.url
        val part = File(target.parentFile, target.name + ".part")
        var attempts = 0
        while (true) {
            currentCoroutineContext().ensureActive()
            val have = if (part.isFile) part.length() else 0L

            @Suppress("DEPRECATION")
            val connection = URL(url).openConnection() as HttpURLConnection
            try {
                connection.connectTimeout = CONNECT_TIMEOUT_MS
                connection.readTimeout = READ_TIMEOUT_MS
                connection.instanceFollowRedirects = true
                if (have > 0) connection.setRequestProperty("Range", "bytes=$have-")
                val code = connection.responseCode
                val append = code == HttpURLConnection.HTTP_PARTIAL
                if (code != HttpURLConnection.HTTP_OK && !append) {
                    if (code == HTTP_RANGE_NOT_SATISFIABLE && part.isFile) {
                        part.renameTo(target)
                        return
                    }
                    error("HTTP $code")
                }
                val total = (if (append) have else 0L) + connection.contentLengthLong.coerceAtLeast(0L)
                var written = if (append) have else 0L
                FileOutputStream(part, append).use { out ->
                    connection.inputStream.use { input ->
                        val buffer = ByteArray(BUFFER_SIZE)
                        while (true) {
                            currentCoroutineContext().ensureActive()
                            val n = input.read(buffer)
                            if (n < 0) break
                            out.write(buffer, 0, n)
                            written += n
                            if (total > 0) onProgress(written.toFloat() / total)
                        }
                    }
                }
                if (written < spec.sizeMb.toLong() * MB * MIN_COMPLETE_FRACTION / 100) error("Incomplete download")
                if (target.exists()) target.delete()
                if (!part.renameTo(target)) error("Cannot save ${target.name}")
                return
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                attempts++
                if (attempts >= MAX_ATTEMPTS) throw e
                delay(RETRY_DELAY_MS)
            } finally {
                connection.disconnect()
            }
        }
    }

    private companion object {
        const val TAG = "AiModelStore"
        const val LEGACY_MARKER = ".ai-engine-v2"
        const val SHARED_CHECK_MS = 3_000L
        const val MB = 1_000_000L
        const val MIN_COMPLETE_FRACTION = 90L
        const val SPACE_MARGIN = 1.1
        const val HTTP_RANGE_NOT_SATISFIABLE = 416
        const val CONNECT_TIMEOUT_MS = 20_000
        const val READ_TIMEOUT_MS = 30_000
        const val BUFFER_SIZE = 64 * 1024
        const val MAX_ATTEMPTS = 5
        const val RETRY_DELAY_MS = 3_000L
    }
}
