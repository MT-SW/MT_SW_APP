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
    "LoopWithTooManyJumpStatements",
    "ReturnCount",
    "TooGenericExceptionCaught",
    "TooManyFunctions",
    "ImplicitDefaultLocale",
    "InjectDispatcher",
)

package org.meshtastic.feature.messaging.translation

import co.touchlab.kermit.Logger
import kotlinx.atomicfu.locks.SynchronizedObject
import kotlinx.atomicfu.locks.synchronized
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okio.ByteString.Companion.toByteString
import okio.FileSystem
import okio.Path
import okio.Path.Companion.toPath
import org.meshtastic.core.common.util.nowMillis
import org.meshtastic.core.repository.AssistantKnowledge
import org.meshtastic.core.repository.KnowledgeIndex
import org.meshtastic.core.repository.UiPrefs
import kotlin.concurrent.Volatile

/**
 * Knowledge about the app that can be refreshed from our own repository. It works only while the user has switched the
 * assistant's internet access on; with the switch off nothing is downloaded and the knowledge built into the app is
 * used. Every downloaded file is checked against the SHA-1 that GitHub publishes for it, so a damaged or swapped file
 * is dropped. If anything fails, the built-in knowledge keeps working.
 */
class UpdatableKnowledge(
    private val builtIn: AssistantKnowledge,
    directoryPath: String,
    private val uiPrefs: UiPrefs,
) : AssistantKnowledge {

    private val directory: Path = directoryPath.toPath()
    private val fs = knowledgeFileSystem()
    private val lock = SynchronizedObject()

    private fun file(name: String): Path = directory / name

    private fun Path.exists() = fs.exists(this)

    private fun Path.readText(): String = fs.read(this) { readUtf8() }

    private fun Path.readBytes(): ByteArray = fs.read(this) { readByteArray() }

    private fun Path.writeBytes(bytes: ByteArray) = fs.write(this) { write(bytes) }

    private fun Path.lastModified(): Long = fs.metadataOrNull(this)?.lastModifiedAtMillis ?: 0L

    private fun Path.mdFiles(): List<Path> =
        if (exists()) fs.list(this).filter { it.name.endsWith(".md") }.sortedBy { it.name } else emptyList()

    @Volatile private var index: KnowledgeIndex? = null

    @Volatile private var loadedFrom = 0L

    override suspend fun lookup(question: String, maxChars: Int): String {
        if (uiPrefs.assistantInternetEnabled.value) {
            withContext(Dispatchers.Default) { refreshIfDue() }
        }
        // With the switch off the downloaded copy is still used: it was verified, it is just not refreshed.
        val downloaded = withContext(Dispatchers.Default) { loadIndex() }
        val fromDownloaded = downloaded?.lookup(question, maxChars).orEmpty()
        return fromDownloaded.ifBlank { builtIn.lookup(question, maxChars) }
    }

    override suspend fun lookup(question: String, maxChars: Int, language: String?): String {
        if (uiPrefs.assistantInternetEnabled.value) withContext(Dispatchers.Default) { refreshIfDue() }
        // The manual built into this app first (a test build is newer than the repository); the downloaded copy
        // fills in what the built-in one does not have.
        val builtInText = builtIn.lookup(question, maxChars, language)
        if (builtInText.isNotBlank()) return builtInText
        val downloaded = withContext(Dispatchers.Default) { loadIndex() }
        return downloaded?.lookup(question, maxChars).orEmpty()
    }

    /** The core facts: the copy downloaded from our repository when there is one (newer), else the built-in one. */
    // The technical knowledge base lives only in the built-in files: without these two lines the interface's empty
    // default answered, and the assistant never saw a single entry of the base.
    override suspend fun lookupBase(question: String, maxChars: Int, language: String?): String =
        builtIn.lookupBase(question, maxChars, language)

    override suspend fun lookupBaseOnly(question: String, maxChars: Int, language: String?): String =
        builtIn.lookupBaseOnly(question, maxChars, language)

    override suspend fun coreFacts(language: String): String {
        val file = file("project/core.md")
        val downloaded =
            withContext(Dispatchers.Default) {
                runCatching { if (file.exists()) file.readText() else "" }.getOrDefault("")
            }
        val built = builtIn.coreFacts(language)
        if (downloaded.isBlank()) return built
        val fresh = org.meshtastic.core.repository.knowledgeSection(downloaded, language)
        // A test build is newer than the repository: the downloaded copy is used only when it has every line of the
        // built-in one (so it is the same or newer), otherwise the built-in facts win.
        val have = fresh.lines().map { it.trim() }.toSet()
        return if (built.lines().map { it.trim() }.filter { it.isNotEmpty() }.all { it in have }) fresh else built
    }

    override suspend fun answerStrings(language: String): Map<String, String> = builtIn.answerStrings(language)

    override suspend fun latestNews(maxChars: Int): String {
        val built = builtIn.latestNews(maxChars)
        val downloaded = withContext(Dispatchers.Default) { loadIndex() }?.latestNews(maxChars).orEmpty()
        // The downloaded list is used only when it already has the newest entry of the built-in one (so it is not
        // older).
        val newestBuilt = built.lines().firstOrNull { it.trim().startsWith("•") }?.trim().orEmpty()
        return if (
            downloaded.isNotBlank() &&
            (built.isBlank() || (newestBuilt.isNotEmpty() && downloaded.contains(newestBuilt)))
        ) {
            downloaded
        } else {
            built
        }
    }

    private fun loadIndex(): KnowledgeIndex? {
        val stamp = file(STAMP).lastModified()
        if (stamp == 0L) return null
        if (stamp == loadedFrom && index != null) return index
        val docs = buildList {
            file("docs").mdFiles().forEach { f ->
                add(KnowledgeIndex.Document(f.name.removeSuffix(".md"), f.readText()))
            }
            file("project").mdFiles().forEach { f ->
                add(KnowledgeIndex.Document("MT_SW ${f.name.removeSuffix(".md")}", f.readText()))
            }
            file("CHANGELOG.md")
                .takeIf { it.exists() }
                ?.let { add(KnowledgeIndex.Document("CHANGELOG", it.readText(), news = true)) }
        }
        index = docs.takeIf { it.isNotEmpty() }?.let { KnowledgeIndex(it) }
        loadedFrom = stamp
        return index
    }

    private fun refreshIfDue() = synchronized(lock) {
        val stamp = file(STAMP)
        if (nowMillis - stamp.lastModified() < DAY_MS) return@synchronized
        try {
            fs.createDirectories(directory)
            fs.createDirectories(file("docs"))
            download("CHANGELOG.md", file("CHANGELOG.md"), "CHANGELOG.md")
            for (lang in listOf("pl", "en")) {
                val listing = WebAccess.fetch("$API/docs/$lang/user", "application/json")
                val entries = ENTRY.findAll(listing).map { it.groupValues[1] to it.groupValues[2] }.toList()
                for ((name, sha) in entries) {
                    if (!name.endsWith(".md")) continue
                    val target = file("docs/$lang-$name")
                    if (target.exists() && gitSha(target.readBytes()) == sha) continue
                    download("docs/$lang/user/$name", target, null, sha)
                }
            }
            // The other parts of the project (firmware, integration) come from their own repositories.
            fs.createDirectories(file("project"))
            for ((repo, path, name) in PROJECT_SOURCES) {
                try {
                    download(repo, path, file("project/$name.md"), path)
                } catch (e: Exception) {
                    Logger.w { "Assistant knowledge: $repo/$path skipped: ${e.message}" }
                }
            }
            fs.write(stamp) { writeUtf8(nowMillis.toString()) }
            Logger.i { "Assistant knowledge updated from the repository" }
        } catch (e: Exception) {
            Logger.w { "Assistant knowledge update skipped: ${e.message}" }
        }
    }

    /** Downloads one file and keeps it only if its git blob hash matches [expectedSha] (looked up when null). */
    private fun download(repo: String, path: String, target: Path, apiPath: String?) =
        download(path, target, apiPath, null, repo)

    private fun download(
        path: String,
        target: Path,
        apiPath: String?,
        expectedSha: String? = null,
        repo: String = REPO,
    ) {
        val sha =
            expectedSha
                ?: ENTRY_SHA.find(
                    WebAccess.fetch(
                        "https://api.github.com/repos/$repo/contents/${apiPath ?: path}",
                        "application/json",
                    ),
                )
                    ?.groupValues
                    ?.get(1)
                ?: error("No hash for $path")
        val bytes = WebAccess.fetchBytes("https://raw.githubusercontent.com/$repo/main/$path")
        check(gitSha(bytes) == sha) { "Hash mismatch for $path" }
        target.writeBytes(bytes)
    }

    private fun gitSha(bytes: ByteArray): String {
        val header = "blob ${bytes.size}\u0000".encodeToByteArray()
        return (header + bytes).toByteString().sha1().hex()
    }

    private companion object {
        const val REPO = "MT-SW/MT_SW_APP"
        const val API = "https://api.github.com/repos/$REPO/contents"
        const val RAW = "https://raw.githubusercontent.com/$REPO/main"
        const val STAMP = "updated.stamp"
        const val DAY_MS = 24L * 60 * 60 * 1000
        val PROJECT_SOURCES =
            listOf(
                Triple("MT-SW/MT_SW_APP", "knowledge/core.md", "core"),
                Triple("MT-SW/MT_SW_APP", "knowledge/project.md", "project"),
                Triple("MT-SW/MT_SW_APP", "knowledge/achievements.md", "achievements"),
                Triple("MT-SW/MT_SW_FIRMWARE", "README.md", "firmware"),
                Triple("MT-SW/MT_SW_INTEGRATION", "README.md", "integration"),
                Triple(
                    "MT-SW/MT_SW_INTEGRATION",
                    "custom_components/meshtastic/meshtastic_web/MTSW_WEB_CLIENT.md",
                    "integration-web-client",
                ),
                Triple(
                    "MT-SW/MT_SW_INTEGRATION",
                    "custom_components/meshtastic/ha_frontend/planner/API.md",
                    "integration-planner-api",
                ),
            )
        val ENTRY = Regex("\"name\"\\s*:\\s*\"([^\"]+)\"[^{}]*?\"sha\"\\s*:\\s*\"([0-9a-f]{40})\"")
        val ENTRY_SHA = Regex("\"sha\"\\s*:\\s*\"([0-9a-f]{40})\"")
    }
}

/** The disk of this device, where the refreshed knowledge is kept. A browser has none, and does not use it. */
internal expect fun knowledgeFileSystem(): FileSystem
