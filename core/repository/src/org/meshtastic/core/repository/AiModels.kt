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
@file:Suppress("MaxLineLength")

package org.meshtastic.core.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlin.concurrent.Volatile

/** The inference engine a model runs on. */
enum class AiEngine {
    /**
     * GGUF language models through llama.cpp (a separate program the app starts; graphics card and processor share the
     * work).
     */
    LLAMA_CPP,

    /** Whisper speech recognition models through whisper.cpp (dictation only). */
    WHISPER_CPP,
}

/** What a model can be used for. Each has its own list of models in the settings. */
enum class AiRole {
    TRANSLATOR,
    ASSISTANT,
    DICTATION,
}

/** The kind of app a model can run in. */
enum class AiPlatform {
    ANDROID,
    DESKTOP,
    IOS,
}

/** The licence a model is distributed under; the model list shows its name and a link to the model's page. */
enum class AiLicense(val label: String) {
    /** Apache License 2.0 (Gemma 4, Qwen 3.5, Bielik). */
    APACHE_2_0("Apache 2.0"),

    /** MIT licence (Whisper). */
    MIT("MIT"),

    /** Gemma Terms of Use (no model with it is offered now). */
    GEMMA_TERMS("Gemma Terms of Use"),

    /** Not checked by the app: the licence is on the model's page. */
    SEE_MODEL_PAGE("see the model page"),
}

/** What a file of a model is for. */
enum class AiFileKind {
    /** The model itself. */
    MODEL,

    /** The part that lets a Gemma model hear (dictation); downloaded together with the model. */
    HEARING,
}

/**
 * One file of a model that is downloaded as a whole. [sizeMb] is the real size (used to see that a download is
 * complete).
 */
data class AiModelFile(
    val url: String,
    val fileName: String,
    val sizeMb: Int = 0,
    val kind: AiFileKind = AiFileKind.MODEL,
)

/**
 * A model the user can download. [ramMb] is the memory the model needs while running (with some margin) and
 * [minDeviceRamGb] the total memory of the device where it runs comfortably (a smaller one still works: the engine
 * moves part of the model between the graphics card and the main memory). [platforms] says where the model's engine
 * exists. [family] groups models in the list (Gemma, Qwen, Bielik, ...); [recommendedFor] marks the roles for which the
 * app suggests this model (a hint only: nothing is chosen or downloaded by itself).
 */
data class AiModelInfo(
    val id: String,
    val name: String,
    val family: String,
    val engine: AiEngine,
    val roles: Set<AiRole>,
    val sizeMb: Int,
    val ramMb: Int,
    val minDeviceRamGb: Int,
    val license: AiLicense,
    val files: List<AiModelFile>,
    /**
     * Other files for phones, when the version used on computers does not suit a phone's graphics card or NPU (the
     * K-quant files write nonsense or crash on Adreno phones; Q4_0 is handled by those engines). Null: the same files
     * everywhere.
     */
    val phoneFiles: List<AiModelFile>? = null,
    val platforms: Set<AiPlatform>,
    val hearing: Boolean = false,
    /**
     * True when the model may think quietly before it answers. Off for models that think far too long for their size
     * (Qwen 3.5): there thinking is switched off in the engine itself, so even simple questions get quick answers.
     */
    val quietThinking: Boolean = true,
    /**
     * False for a model that must never try the Intel NPU (OpenVINO). No model has it now: every model tries the NPU
     * first, and one that fails there is not tried again for a week (a new NPU driver gives it a new try at once).
     */
    val intelNpu: Boolean = true,
    /**
     * True for a model that gave nonsense on the NPU and the graphics card of a phone with the normal settings (seen:
     * DeepSeek R1 Distill Qwen 1.5B on a Snapdragon). On a phone the NPU and the graphics card are then tried with
     * full-precision attention and cache (no flash attention, 32-bit cache) first; if that fails too, the processor
     * runs it.
     */
    val phoneSafeCache: Boolean = false,
    val recommendedFor: Set<AiRole> = emptySet(),
    val descriptionPl: String = "",
    val descriptionEn: String = "",
    val pageUrl: String = "",
    /**
     * True for a model that a newer one took over: it is listed only for people who already have it, so their choice
     * keeps working until they download the new one.
     */
    val replaced: Boolean = false,
) {
    /** True when the engine of this model exists on the platform the app runs on. */
    val engineReady: Boolean
        get() = AiModels.platform in platforms && engine !in AiModels.unavailableEngines

    /** The files this system downloads and uses: the phone's own list on a phone when there is one. */
    val activeFiles: List<AiModelFile>
        get() = if (AiModels.platform != AiPlatform.DESKTOP) phoneFiles ?: files else files

    /** False for a model that is listed but cannot be taken here (the browser test version). */
    val offered: Boolean
        get() = AiModels.limitedTo?.values?.any { id in it } != false

    /** Like [offered], for one function: a model may be taken for text and still not for dictation. */
    fun offeredFor(role: AiRole): Boolean = AiModels.limitedTo?.let { id in it[role].orEmpty() } ?: true

    fun canDo(role: AiRole): Boolean = role in roles
}

/** The list of models offered by the app (light to strong, grouped in families). */
object AiModels {
    // The ids differ from those of the old engine (gemma4-e2b, ...) so old and new can never be mixed up.
    const val G4_E2B = "g4-e2b-q4"
    const val G4_E4B = "g4-e4b-q4"
    const val G4_12B = "g4-12b-q4"
    const val G4_26B = "g4-26b-a4b-q4"
    const val QWEN_08B = "qwen35-0_8b-q4"
    const val QWEN_2B = "qwen35-2b-q4"
    const val QWEN_4B = "qwen35-4b-q4"
    const val QWEN_9B = "qwen35-9b-q4"
    const val QWEN_35B = "qwen36-35b-a3b-q4"
    const val BIELIK_15B = "bielik-1_5b-q8"
    const val BIELIK_45B = "bielik-4_5b-q8"
    const val BIELIK_7B = "bielik-minitron-7b-q4"
    const val BIELIK_11B = "bielik-11b-v3-q4"
    const val BIELIK_11B_32 = "bielik-11b-v32-q4"
    const val QWEN4_35B = "qwen4-35b-a3b-q4"
    const val PLLUM_12B = "pllum-12b-q4"
    const val QWEN_27B = "qwen38-27b-q4"
    const val GPT_OSS_20B = "gpt-oss-20b-mxfp4"
    const val GRANITE_8B = "granite42-8b-q4"
    const val PHI_MINI = "phi4-mini-q4"
    const val DEEPSEEK_8B = "deepseek-r1-qwen3-8b-q4"
    const val DEEPSEEK_15B = "deepseek-r1-qwen-1p5b-q4"
    const val DEEPSEEK_7B = "deepseek-r1-qwen-7b-q4"
    const val DEEPSEEK_LLAMA_8B = "deepseek-r1-llama-8b-q4"
    const val DEEPSEEK_14B = "deepseek-r1-qwen-14b-q4"
    const val DEEPSEEK_32B = "deepseek-r1-qwen-32b-q4"
    const val DEEPSEEK_LLAMA_70B = "deepseek-r1-llama-70b-q4"
    const val MISTRAL_24B = "mistral-small32-24b-q4"
    const val LLAMA_1B = "llama32-1b-q4"
    const val OLMOE_7B = "olmoe-1b-7b-q4"
    const val TG_4B = "translategemma-4b-q4"
    const val TG_12B = "translategemma-12b-q4"
    const val WHISPER_SMALL_Q8 = "whisper-small-q8"
    const val WHISPER_MEDIUM_Q8 = "whisper-medium-q8"
    const val WHISPER_TURBO_Q8 = "whisper-large-v3-turbo-q8"

    /**
     * The family of the models that belong to no main family (PLLuM, curiosities for people who want to try them). Not
     * a name to show: the settings translate it, and put a note about curiosities above the list.
     */
    const val OTHER_FAMILY = "Other"

    /** The family of the DeepSeek R1 "thinking" models, from the smallest to the largest that runs at home. */
    const val DEEPSEEK_FAMILY = "DeepSeek"

    /** True when the assistant screen exists. */
    const val ASSISTANT_SCREEN_READY = true

    /**
     * Which kind of app is running; set once at start by the platform's own module. Decides which models are offered.
     */
    @Volatile var platform: AiPlatform = AiPlatform.ANDROID

    /**
     * Engines that cannot run on this particular system (for example the speech program on a Mac); set once at start.
     */
    @Volatile var unavailableEngines: Set<AiEngine> = emptySet()

    /**
     * Ids of the only models that can be taken for each function; the others are greyed out. Null: all of them. Set
     * once at start.
     */
    @Volatile var limitedTo: Map<AiRole, Set<String>>? = null

    private const val HF = "https://huggingface.co/"

    private val BOTH = setOf(AiPlatform.ANDROID, AiPlatform.DESKTOP, AiPlatform.IOS)
    private val TEXT = setOf(AiRole.TRANSLATOR, AiRole.ASSISTANT)

    private fun hf(repo: String, name: String, mb: Int, kind: AiFileKind = AiFileKind.MODEL) =
        AiModelFile("$HF$repo/resolve/main/$name", name, mb, kind)

    /** One part of a model split into several files, which lie in [folder] of the repository. */
    private fun part(repo: String, folder: String, name: String, mb: Int) =
        AiModelFile("$HF$repo/resolve/main/$folder/$name", name, mb)

    // ---- GGUF models run by llama.cpp (computer and phone) ----

    private const val G4_E_MMPROJ_REPO = "ggml-org/gemma-4-E2B-it-GGUF"

    val G4E2b =
        AiModelInfo(
            id = G4_E2B,
            name = "Gemma 4 E2B",
            recommendedFor = setOf(AiRole.ASSISTANT, AiRole.TRANSLATOR),
            family = "Gemma",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT + AiRole.DICTATION,
            sizeMb = 3350 + 557,
            ramMb = 4500,
            minDeviceRamGb = 6,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(
                hf("google/gemma-4-E2B-it-qat-q4_0-gguf", "gemma-4-E2B_q4_0-it.gguf", 3350),
                hf(G4_E_MMPROJ_REPO, "mmproj-gemma-4-E2B-it-Q8_0.gguf", 557, AiFileKind.HEARING),
            ),
            platforms = BOTH,
            hearing = true,
            descriptionPl =
            "Mały model Google (wersja QAT od Google): tłumaczy, odpowiada i rozumie mowę. Szybki, nawet na samym procesorze.",
            descriptionEn =
            "Small Google model (Google's own QAT version): translates, answers and understands speech. Fast, even on the processor alone.",
            pageUrl = "${HF}google/gemma-4-E2B-it-qat-q4_0-gguf",
        )

    val G4E4b =
        AiModelInfo(
            id = G4_E4B,
            name = "Gemma 4 E4B",
            family = "Gemma",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT + AiRole.DICTATION,
            sizeMb = 5155 + 560,
            ramMb = 6500,
            minDeviceRamGb = 8,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(
                hf("google/gemma-4-E4B-it-qat-q4_0-gguf", "gemma-4-E4B_q4_0-it.gguf", 5155),
                hf("ggml-org/gemma-4-E4B-it-GGUF", "mmproj-gemma-4-E4B-it-Q8_0.gguf", 560, AiFileKind.HEARING),
            ),
            platforms = BOTH,
            hearing = true,
            recommendedFor = setOf(AiRole.ASSISTANT, AiRole.TRANSLATOR),
            descriptionPl = "Dobry początek: lepsze odpowiedzi niż E2B, rozumie mowę. Na komputery od 8 GB RAM.",
            descriptionEn =
            "A good start: better answers than E2B, understands speech. For computers from 8 GB of RAM.",
            pageUrl = "${HF}google/gemma-4-E4B-it-qat-q4_0-gguf",
        )

    val G4_12b =
        AiModelInfo(
            id = G4_12B,
            name = "Gemma 4 12B",
            recommendedFor = setOf(AiRole.ASSISTANT, AiRole.TRANSLATOR),
            family = "Gemma",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 6976,
            ramMb = 9000,
            minDeviceRamGb = 12,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("google/gemma-4-12B-it-qat-q4_0-gguf", "gemma-4-12b-it-qat-q4_0.gguf", 6976)),
            platforms = BOTH,
            descriptionPl =
            "Mocniejszy model Google. Zmieści się częściowo na karcie graficznej, resztę weźmie procesor.",
            descriptionEn =
            "A stronger Google model. Part of it fits on the graphics card, the processor takes the rest.",
            pageUrl = "${HF}google/gemma-4-12B-it-qat-q4_0-gguf",
        )

    val G4_26b =
        AiModelInfo(
            id = G4_26B,
            name = "Gemma 4 26B A4B",
            recommendedFor = setOf(AiRole.ASSISTANT, AiRole.TRANSLATOR),
            family = "Gemma",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 14439,
            ramMb = 17000,
            minDeviceRamGb = 24,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("google/gemma-4-26B-A4B-it-qat-q4_0-gguf", "gemma-4-26B_q4_0-it.gguf", 14439)),
            platforms = BOTH,
            descriptionPl =
            "Bardzo duży model, ale w trakcie pracy używa tylko części (4 mld parametrów), więc jest szybszy niż wielkość sugeruje. Wymaga dużo RAM.",
            descriptionEn =
            "A very large model that uses only part of itself while working (4 billion parameters), so it is faster than its size suggests. Needs a lot of RAM.",
            pageUrl = "${HF}google/gemma-4-26B-A4B-it-qat-q4_0-gguf",
        )

    val Qwen08b =
        AiModelInfo(
            id = QWEN_08B,
            quietThinking = false,
            name = "Qwen 3.5 0.8B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 507,
            ramMb = 1200,
            minDeviceRamGb = 3,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("unsloth/Qwen3.5-0.8B-GGUF", "Qwen3.5-0.8B-Q4_0.gguf", 507)),
            platforms = BOTH,
            descriptionPl =
            "Najmniejszy i najszybszy model: do bardzo prostych pytań i najsłabszych telefonów. Odpowiada krótko, polski prosty.",
            descriptionEn =
            "The smallest and fastest model: for very simple questions and the weakest phones. Answers briefly, simple Polish.",
            pageUrl = "${HF}unsloth/Qwen3.5-0.8B-GGUF",
        )

    val Qwen2b =
        AiModelInfo(
            id = QWEN_2B,
            quietThinking = false,
            name = "Qwen 3.5 2B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 1215,
            ramMb = 2200,
            minDeviceRamGb = 4,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("unsloth/Qwen3.5-2B-GGUF", "Qwen3.5-2B-Q4_0.gguf", 1215)),
            platforms = BOTH,
            descriptionPl = "Bardzo mały model do prostych zadań i do słabszych komputerów.",
            descriptionEn = "A very small model for simple tasks and weaker computers.",
            pageUrl = "${HF}unsloth/Qwen3.5-2B-GGUF",
        )

    val Qwen4b =
        AiModelInfo(
            id = QWEN_4B,
            quietThinking = false,
            name = "Qwen 3.5 4B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 2464,
            ramMb = 4000,
            minDeviceRamGb = 6,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("unsloth/Qwen3.5-4B-GGUF", "Qwen3.5-4B-Q4_0.gguf", 2464)),
            platforms = BOTH,
            descriptionPl =
            "Mały model dobrze radzący sobie z narzędziami i rozumowaniem; polski słabszy niż w modelach Google i Bielik.",
            descriptionEn =
            "A small model that handles tools and reasoning well; its Polish is weaker than the Google and Bielik models.",
            pageUrl = "${HF}unsloth/Qwen3.5-4B-GGUF",
        )

    val Qwen9b =
        AiModelInfo(
            id = QWEN_9B,
            quietThinking = false,
            name = "Qwen 3.5 9B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 5130,
            ramMb = 7500,
            minDeviceRamGb = 12,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("unsloth/Qwen3.5-9B-GGUF", "Qwen3.5-9B-Q4_0.gguf", 5130)),
            platforms = BOTH,
            descriptionPl = "Średni model z dobrym korzystaniem z narzędzi aplikacji.",
            descriptionEn = "A mid-size model that uses the app's tools well.",
            pageUrl = "${HF}unsloth/Qwen3.5-9B-GGUF",
        )

    val QwenMoe =
        AiModelInfo(
            id = QWEN_35B,
            replaced = true,
            quietThinking = false,
            name = "Qwen 3.6 35B A3B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 22630,
            ramMb = 25000,
            minDeviceRamGb = 32,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("unsloth/Qwen3.6-35B-A3B-GGUF", "Qwen3.6-35B-A3B-UD-Q4_K_M.gguf", 22630)),
            platforms = BOTH,
            descriptionPl =
            "Bardzo duży model, który w trakcie pracy używa tylko części (3 mld parametrów). Tylko dla komputerów z dużą ilością RAM.",
            descriptionEn =
            "A very large model that uses only part of itself while working (3 billion parameters). Only for computers with a lot of RAM.",
            pageUrl = "${HF}unsloth/Qwen3.6-35B-A3B-GGUF",
        )

    val Qwen4Moe: AiModelInfo =
        AiModelInfo(
            id = QWEN4_35B,
            quietThinking = false,
            name = "Qwen4 35B A3B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 23664 + 11520,
            ramMb = 27000,
            minDeviceRamGb = 32,
            license = AiLicense.APACHE_2_0,
            // Two parts of one model: the engine is given the first and finds the second beside it by its name.
            files =
            listOf(
                part("unsloth/Qwen4-35B-A3B-GGUF", "UD-Q4_K_M", "Qwen4-35B-A3B-UD-Q4_K_M-00001-of-00002.gguf", 23664),
                part("unsloth/Qwen4-35B-A3B-GGUF", "UD-Q4_K_M", "Qwen4-35B-A3B-UD-Q4_K_M-00002-of-00002.gguf", 11520),
            ),
            platforms = BOTH,
            descriptionPl =
            "Bardzo duży model, który w trakcie pracy używa tylko części (3 mld parametrów). Tylko dla komputerów z dużą ilością RAM.",
            descriptionEn =
            "A very large model that uses only part of itself while working (3 billion parameters). Only for computers with a lot of RAM.",
            pageUrl = "${HF}unsloth/Qwen4-35B-A3B-GGUF",
        )

    val Qwen27b =
        AiModelInfo(
            id = QWEN_27B,
            quietThinking = false,
            name = "Qwen 3.8 27B",
            family = "Qwen",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 16896,
            ramMb = 20000,
            minDeviceRamGb = 32,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("unsloth/Qwen3.8-27B-GGUF", "Qwen3.8-27B-UD-Q4_K_M.gguf", 16896)),
            platforms = BOTH,
            descriptionPl = "Największy i najnowszy Qwen w tej liście. Wymaga dużo pamięci (około 20 GB).",
            descriptionEn = "The biggest and newest Qwen in this list. Needs a lot of memory (about 20 GB).",
            pageUrl = "${HF}unsloth/Qwen3.8-27B-GGUF",
        )

    val Bielik15b =
        AiModelInfo(
            id = BIELIK_15B,
            name = "Bielik 1.5B v3",
            family = "Bielik",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 1700,
            ramMb = 2600,
            minDeviceRamGb = 4,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(hf("speakleash/Bielik-1.5B-v3.0-Instruct-GGUF", "Bielik-1.5B-v3.0-Instruct.Q8_0.gguf", 1700)),
            platforms = BOTH,
            descriptionPl =
            "Najmniejszy polski model od SpeakLeash: lekki, dobrze radzi sobie z polskim w prostych rozmowach.",
            descriptionEn =
            "The smallest Polish model from SpeakLeash: light, handles Polish well in simple conversations.",
            pageUrl = "${HF}speakleash/Bielik-1.5B-v3.0-Instruct-GGUF",
        )

    val Bielik45b =
        AiModelInfo(
            id = BIELIK_45B,
            name = "Bielik 4.5B v3",
            family = "Bielik",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 5061,
            ramMb = 6500,
            minDeviceRamGb = 8,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(hf("speakleash/Bielik-4.5B-v3.0-Instruct-GGUF", "Bielik-4.5B-v3.0-Instruct.Q8_0.gguf", 5061)),
            platforms = BOTH,
            descriptionPl = "Polski model od SpeakLeash, mały; bardzo dobra polszczyzna.",
            descriptionEn = "A Polish model from SpeakLeash, small; very good Polish.",
            pageUrl = "${HF}speakleash/Bielik-4.5B-v3.0-Instruct-GGUF",
        )

    val Bielik7b =
        AiModelInfo(
            id = BIELIK_7B,
            name = "Bielik Minitron 7B v3",
            family = "Bielik",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 4502,
            ramMb = 6000,
            minDeviceRamGb = 8,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(
                hf(
                    "speakleash/Bielik-Minitron-7B-v3.0-Instruct-GGUF",
                    "minitron-Bielik-7B-v3.0-Instruct-GGUF.Q4_K_M.gguf",
                    4502,
                ),
            ),
            platforms = BOTH,
            descriptionPl = "Polski model od SpeakLeash, odchudzona wersja 11B: dobra polszczyzna, mniejsze wymagania.",
            descriptionEn = "A Polish model from SpeakLeash, a slimmed-down 11B: good Polish, lower requirements.",
            pageUrl = "${HF}speakleash/Bielik-Minitron-7B-v3.0-Instruct-GGUF",
        )

    val Bielik11b =
        AiModelInfo(
            id = BIELIK_11B,
            replaced = true,
            name = "Bielik 11B v3",
            family = "Bielik",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 6724,
            ramMb = 8500,
            minDeviceRamGb = 12,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(hf("speakleash/Bielik-11B-v3.0-Instruct-GGUF", "Bielik-11B-v3.0-Instruct.Q4_K_M.gguf", 6724)),
            platforms = BOTH,
            descriptionPl = "Polski model od SpeakLeash, najlepsza polszczyzna w tej liście.",
            descriptionEn = "A Polish model from SpeakLeash, the best Polish in this list.",
            pageUrl = "${HF}speakleash/Bielik-11B-v3.0-Instruct-GGUF",
        )

    val Bielik11b32: AiModelInfo =
        AiModelInfo(
            id = BIELIK_11B_32,
            name = "Bielik 11B v3.2",
            family = "Bielik",
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 6724,
            ramMb = 8500,
            minDeviceRamGb = 12,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(hf("speakleash/Bielik-11B-v3.2-Instruct-GGUF", "Bielik-11B-v3.2-Instruct.Q4_K_M.gguf", 6724)),
            platforms = BOTH,
            descriptionPl = "Polski model od SpeakLeash, najlepsza polszczyzna w tej liście.",
            descriptionEn = "A Polish model from SpeakLeash, the best Polish in this list.",
            pageUrl = "${HF}speakleash/Bielik-11B-v3.2-Instruct-GGUF",
        )

    val Pllum12b =
        AiModelInfo(
            id = PLLUM_12B,
            name = "PLLuM 12B instruct",
            family = OTHER_FAMILY,
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 7477,
            ramMb = 9500,
            minDeviceRamGb = 12,
            license = AiLicense.SEE_MODEL_PAGE,
            files =
            listOf(hf("mradermacher/PLLuM-12B-instruct-2512-GGUF", "PLLuM-12B-instruct-2512.Q4_K_M.gguf", 7477)),
            platforms = BOTH,
            descriptionPl =
            "Polski model (polskie ministerstwo cyfryzacji i uczelnie): dobry język urzędowy i ogólny. Plik pochodzi od osoby trzeciej (mradermacher).",
            descriptionEn =
            "A Polish model (made for the Polish government and universities): good official and general language. The file comes from a third party (mradermacher).",
            pageUrl = "${HF}mradermacher/PLLuM-12B-instruct-2512-GGUF",
        )

    val GptOss20b =
        AiModelInfo(
            id = GPT_OSS_20B,
            name = "gpt-oss 20B",
            family = OTHER_FAMILY,
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 12390,
            ramMb = 14000,
            minDeviceRamGb = 16,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("ggml-org/gpt-oss-20b-GGUF", "gpt-oss-20b-MXFP4.gguf", 12390)),
            platforms = BOTH,
            descriptionPl =
            "Otwarty model od OpenAI. Ciekawostka do własnych testów: zajmuje dużo pamięci i długo myśli przed odpowiedzią.",
            descriptionEn =
            "An open model from OpenAI. A curiosity for your own tests: it takes a lot of memory and thinks for a long time before it answers.",
            pageUrl = "${HF}ggml-org/gpt-oss-20b-GGUF",
        )

    val Granite8b =
        AiModelInfo(
            id = GRANITE_8B,
            name = "Granite 4.2 8B",
            family = OTHER_FAMILY,
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 5181,
            ramMb = 7000,
            minDeviceRamGb = 12,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("ibm-granite/granite-4.2-8b-GGUF", "granite-4.2-8b-Q4_0.gguf", 5181)),
            platforms = BOTH,
            descriptionPl = "Model od IBM. Ciekawostka do własnych testów: słabszy po polsku niż Gemma.",
            descriptionEn = "A model from IBM. A curiosity for your own tests: weaker in Polish than Gemma.",
            pageUrl = "${HF}ibm-granite/granite-4.2-8b-GGUF",
        )

    val PhiMini =
        AiModelInfo(
            id = PHI_MINI,
            name = "Phi-4 mini",
            family = OTHER_FAMILY,
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 2386,
            ramMb = 3300,
            minDeviceRamGb = 6,
            license = AiLicense.MIT,
            files =
            listOf(
                hf("bartowski/microsoft_Phi-4-mini-instruct-GGUF", "microsoft_Phi-4-mini-instruct-Q4_0.gguf", 2386),
            ),
            platforms = BOTH,
            descriptionPl = "Mały model od Microsoftu. Ciekawostka do własnych testów: szybki, ale słaby po polsku.",
            descriptionEn = "A small model from Microsoft. A curiosity for your own tests: fast, but weak in Polish.",
            pageUrl = "${HF}bartowski/microsoft_Phi-4-mini-instruct-GGUF",
        )

    /**
     * One of the "thinking" DeepSeek R1 models (the whole family is offered on every platform; the list shows what each
     * needs).
     */
    private fun deepSeek(
        id: String,
        name: String,
        repo: String,
        file: String,
        mb: Int,
        ramMb: Int,
        minGb: Int,
        license: AiLicense,
        pl: String,
        en: String,
        phoneSafeCache: Boolean = false,
    ) = AiModelInfo(
        id = id,
        phoneSafeCache = phoneSafeCache,
        name = name,
        family = DEEPSEEK_FAMILY,
        engine = AiEngine.LLAMA_CPP,
        roles = TEXT,
        sizeMb = mb,
        ramMb = ramMb,
        minDeviceRamGb = minGb,
        license = license,
        files = listOf(hf(repo, file, mb)),
        platforms = BOTH,
        descriptionPl = pl,
        descriptionEn = en,
        pageUrl = "$HF$repo",
    )

    val DeepSeek15b =
        deepSeek(
            DEEPSEEK_15B,
            "DeepSeek R1 Distill Qwen 1.5B",
            "bartowski/DeepSeek-R1-Distill-Qwen-1.5B-GGUF",
            "DeepSeek-R1-Distill-Qwen-1.5B-Q8_0.gguf",
            1807,
            2900,
            6,
            AiLicense.MIT,
            "Najmniejszy model „myślący” DeepSeek: zalecane minimum to 6 GB RAM, ale rozumuje płytko i po polsku jest słaby. Do prostych zadań i prób.",
            "The smallest \"thinking\" DeepSeek model: recommended minimum is 6 GB of RAM, but its reasoning is shallow and its Polish is poor. For simple tasks and trying things out.",
            phoneSafeCache = true,
        )

    val DeepSeek7b =
        deepSeek(
            DEEPSEEK_7B,
            "DeepSeek R1 Distill Qwen 7B",
            "bartowski/DeepSeek-R1-Distill-Qwen-7B-GGUF",
            "DeepSeek-R1-Distill-Qwen-7B-Q4_0.gguf",
            4238,
            6600,
            12,
            AiLicense.MIT,
            "Średni model „myślący” DeepSeek: dobry w rachunkach i logice, przed odpowiedzią długo rozumuje. Po polsku słabszy niż Gemma i Bielik.",
            "A mid-size \"thinking\" DeepSeek model: good at arithmetic and logic, and it reasons for a long time before it answers. Its Polish is weaker than Gemma and Bielik.",
        )

    val DeepSeek8b =
        deepSeek(
            DEEPSEEK_8B,
            "DeepSeek R1 0528 Qwen3 8B",
            "unsloth/DeepSeek-R1-0528-Qwen3-8B-GGUF",
            "DeepSeek-R1-0528-Qwen3-8B-Q4_0.gguf",
            4905,
            6800,
            12,
            AiLicense.MIT,
            "Najnowszy z małych modeli „myślących” DeepSeek (na bazie Qwen3): najlepiej rozumuje spośród modeli do 8B. Przed odpowiedzią długo myśli, po polsku słabszy niż Gemma.",
            "The newest of the small \"thinking\" DeepSeek models (built on Qwen3): the best reasoner among the models up to 8B. It thinks for a long time before it answers; its Polish is weaker than Gemma.",
        )

    val DeepSeek14b =
        deepSeek(
            DEEPSEEK_14B,
            "DeepSeek R1 Distill Qwen 14B",
            "bartowski/DeepSeek-R1-Distill-Qwen-14B-GGUF",
            "DeepSeek-R1-Distill-Qwen-14B-Q4_0.gguf",
            8149,
            11500,
            16,
            AiLicense.MIT,
            "Większy model „myślący” DeepSeek: wyraźnie lepszy w rozumowaniu, rachunkach i kodzie. Na mocniejszy telefon albo komputer; po polsku nadal słabszy niż Gemma.",
            "A larger \"thinking\" DeepSeek model: clearly better at reasoning, arithmetic and code. For a stronger phone or a computer; its Polish is still weaker than Gemma.",
        )

    val DeepSeek32b =
        deepSeek(
            DEEPSEEK_32B,
            "DeepSeek R1 Distill Qwen 32B",
            "unsloth/DeepSeek-R1-Distill-Qwen-32B-GGUF",
            "DeepSeek-R1-Distill-Qwen-32B-Q4_K_M.gguf",
            18932,
            23000,
            32,
            AiLicense.MIT,
            "Duży model „myślący” DeepSeek: najlepszy z rodziny, który da się uruchomić w domu. Na komputer z dużą pamięcią; odpowiada wolno.",
            "A large \"thinking\" DeepSeek model: the best of the family that can be run at home. For a computer with a lot of memory; it answers slowly.",
        )

    val Mistral24b =
        AiModelInfo(
            id = MISTRAL_24B,
            name = "Mistral Small 3.2 24B",
            family = OTHER_FAMILY,
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 13824,
            ramMb = 16500,
            minDeviceRamGb = 24,
            license = AiLicense.APACHE_2_0,
            files =
            listOf(
                hf(
                    "unsloth/Mistral-Small-3.2-24B-Instruct-2506-GGUF",
                    "Mistral-Small-3.2-24B-Instruct-2506-Q4_0.gguf",
                    13824,
                ),
            ),
            platforms = BOTH,
            descriptionPl = "Duży model od Mistral AI. Ciekawostka do własnych testów: wymaga dużo pamięci.",
            descriptionEn = "A large model from Mistral AI. A curiosity for your own tests: needs a lot of memory.",
            pageUrl = "${HF}unsloth/Mistral-Small-3.2-24B-Instruct-2506-GGUF",
        )

    val Olmoe7b =
        AiModelInfo(
            id = OLMOE_7B,
            name = "OLMoE 1B-7B",
            family = OTHER_FAMILY,
            engine = AiEngine.LLAMA_CPP,
            roles = TEXT,
            sizeMb = 4024,
            ramMb = 5500,
            minDeviceRamGb = 8,
            license = AiLicense.APACHE_2_0,
            files = listOf(hf("allenai/OLMoE-1B-7B-0125-Instruct-GGUF", "OLMoE-1B-7B-0125-Instruct-Q4_0.gguf", 4024)),
            platforms = BOTH,
            descriptionPl =
            "Model od Allen AI, który w trakcie pracy używa tylko części siebie (1 mld z 7 mld parametrów). Ciekawostka do własnych testów: sprawdzony na NPU Snapdragona, słaby po polsku.",
            descriptionEn =
            "A model from Allen AI that uses only part of itself while working (1 of 7 billion parameters). A curiosity for your own tests: checked on the Snapdragon NPU, weak in Polish.",
            pageUrl = "${HF}allenai/OLMoE-1B-7B-0125-Instruct-GGUF",
        )

    private fun whisper(id: String, name: String, file: String, mb: Int, ramMb: Int, pl: String, en: String) =
        AiModelInfo(
            id = id,
            name = name,
            family = "Whisper",
            engine = AiEngine.WHISPER_CPP,
            roles = setOf(AiRole.DICTATION),
            sizeMb = mb,
            ramMb = ramMb,
            minDeviceRamGb = 4,
            license = AiLicense.MIT,
            files = listOf(hf("ggerganov/whisper.cpp", file, mb)),
            platforms = BOTH,
            recommendedFor = setOf(AiRole.DICTATION),
            descriptionPl = pl,
            descriptionEn = en,
            pageUrl = "${HF}ggerganov/whisper.cpp",
        )

    // Only the Q8_0 files are offered, one list for every platform: best quality, and about 7 times faster on the
    // processor
    // than the full FP16 files (log 2026-10-30: 2.3 s against 16 s for 3 s of speech). The graphics card and NPU
    // programs of
    // whisper.cpp still fail on the Adreno 750 with every format (Q5, Q8 and FP16).
    val WhisperSmallQ8 =
        whisper(
            WHISPER_SMALL_Q8,
            "Whisper small",
            "ggml-small-q8_0.bin",
            264,
            1000,
            "Mały model do dyktowania: dobry kompromis szybkości i dokładności.",
            "A small dictation model: a good balance of speed and accuracy.",
        )
    val WhisperMediumQ8 =
        whisper(
            WHISPER_MEDIUM_Q8,
            "Whisper medium",
            "ggml-medium-q8_0.bin",
            823,
            2200,
            "Dokładniejszy model do dyktowania, także dla polskiego.",
            "A more accurate dictation model, also for Polish.",
        )
    val WhisperTurboQ8 =
        whisper(
            WHISPER_TURBO_Q8,
            "Whisper large v3 turbo",
            "ggml-large-v3-turbo-q8_0.bin",
            874,
            2500,
            "Najdokładniejszy model do dyktowania, a mimo to dość szybki.",
            "The most accurate dictation model, and still fairly fast.",
        )

    /** Every model the app knows, for every platform. */
    val all: List<AiModelInfo> =
        listOf(
            G4E2b,
            G4E4b,
            G4_12b,
            G4_26b,
            Qwen08b,
            Qwen2b,
            Qwen4b,
            Qwen9b,
            Qwen4Moe,
            QwenMoe,
            Qwen27b,
            Bielik15b,
            Bielik45b,
            Bielik7b,
            Bielik11b32,
            Bielik11b,
            DeepSeek15b,
            DeepSeek7b,
            DeepSeek8b,
            DeepSeek14b,
            DeepSeek32b,
            Pllum12b,
            GptOss20b,
            Granite8b,
            PhiMini,
            Mistral24b,
            Olmoe7b,
            WhisperSmallQ8,
            WhisperMediumQ8,
            WhisperTurboQ8,
        )

    /** The models that exist on the platform the app runs on. */
    val available: List<AiModelInfo>
        get() = all.filter { it.engineReady }

    /**
     * The models of the platform that can do [role], in the order of the list (for dictation: the recommended ones
     * first).
     */
    fun forRole(role: AiRole): List<AiModelInfo> {
        val list = available.filter { it.canDo(role) }
        // Dictation: the models recommended for it (the Whisper family: small, accurate, light on memory) are shown
        // first.
        return if (role == AiRole.DICTATION) list.sortedBy { if (role in it.recommendedFor) 0 else 1 } else list
    }

    fun byId(id: String?): AiModelInfo? = all.firstOrNull { it.id == id }

    /*
     * Ids of the models of the old engine (Google LiteRT-LM); their files are removed once, when the app first starts
     * with the new engine.
     */

    /**
     * Ids of models that a newer one has replaced (same place in the list). Their files are removed at every start of
     * the app, so nobody keeps tens of gigabytes of a model the list no longer offers.
     */
    val retiredModelIds: List<String> =
        listOf(
            "qwen35-35b-a3b-q4",
            // Removed for licence reasons (Llama and Gemma licences are not GPL-compatible to offer): files are
            // deleted.
            DEEPSEEK_LLAMA_8B,
            DEEPSEEK_LLAMA_70B,
            LLAMA_1B,
            TG_4B,
            TG_12B,
        )

    val legacyModelIds: List<String> = listOf("gemma4-e2b", "gemma4-e4b", "gemma4-12b")
}

/** Where the AI files are kept: [folder], the free space there and, on a phone, the places a person can choose from. */
data class AiStorageInfo(
    val folder: String,
    val freeMb: Long,
    /** Folders offered in a list (phone: memory and SD card); empty = any folder can be picked (computer). */
    val choices: List<String> = emptyList(),
    /** After a move, the folder that will be used from the next start; null = none. */
    val nextFolder: String? = null,
    /** False when the folder is fixed from outside (computers: the MT_SW_DATA_DIR variable). */
    val canChange: Boolean = true,
    /** Megabytes a move has to copy (computers: the whole data folder, not only the AI files); null = not known. */
    val movableMb: Long? = null,
    /** Why the last move (made at a start of the app) failed; null = no failure to report. */
    val previousError: String? = null,
)

/** State of moving the AI files to another folder. */
sealed interface AiStorageMove {
    data object Idle : AiStorageMove

    data class Moving(val fraction: Float) : AiStorageMove

    /** Finished: the new folder is used from the next start of the app. */
    data object Done : AiStorageMove

    data class Failed(val reason: String) : AiStorageMove
}

/**
 * Tracks the downloaded state of every model in [AiModels.all]. Several models can be on the device at once; each one
 * is downloaded, cancelled and deleted on its own. Which downloaded model is used is a preference (see [UiPrefs]).
 */
interface AiModelStore {
    val states: StateFlow<Map<String, TranslatorModelState>>

    /**
     * True on a computer with an NPU that our engine can use (Intel Core Ultra); the "Skip NPU" setting is shown by
     * default only then (never on phones).
     */
    val npuAvailable: Boolean
        get() = false

    /** Where the models (and on computers the engine programs) are kept, and what can be chosen; null = not known. */
    val storage: StateFlow<AiStorageInfo?>
        get() = MutableStateFlow(null)

    /** Progress of moving the files to another folder (see [moveStorage]). */
    val storageMove: StateFlow<AiStorageMove>
        get() = MutableStateFlow(AiStorageMove.Idle)

    /** True until the person has seen (and closed) the first-start question about the folder. */
    val askStorageFolder: StateFlow<Boolean>
        get() = MutableStateFlow(false)

    /** Marks the first-start question as answered. */
    fun storageFolderAsked() {}

    /** Opens the system's folder chooser (computers); null when nothing was chosen or the platform has no chooser. */
    suspend fun pickStorageFolder(): String? = null

    /**
     * Phone: copies the model files to [folder] and uses it from the next start; the old files are removed then.
     * Computer: saves the request; all the data of the app is moved to [folder] when the app starts the next time.
     */
    suspend fun moveStorage(folder: String) {}

    /** Megabytes that would be left free on the disk after downloading [id]; null when it cannot be told. */
    fun freeSpaceAfterMb(id: String): Long? = null

    /**
     * Megabytes freed when the files of the old engine were removed at this start (0 = nothing removed); only the first
     * start after the change.
     */
    val legacyFreedMb: StateFlow<Int>
        get() = MutableStateFlow(0)

    suspend fun download(id: String)

    fun cancelDownload(id: String)

    suspend fun delete(id: String)

    /** Ids of the models that are in memory right now (empty when none is running). */
    val loadedModels: StateFlow<Set<String>>
        get() = MutableStateFlow(emptySet())

    /** Stops every running model and frees its memory; the next question starts the model again. */
    suspend fun unloadModels() {}

    /** Forgets the remembered failed chip attempts so the next start tries every chip again. */
    suspend fun clearFailedAttempts() {}
}
