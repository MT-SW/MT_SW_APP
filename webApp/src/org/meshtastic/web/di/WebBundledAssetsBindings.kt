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
    // The js("...") snippet references its Kotlin parameter inside the JS source, which detekt cannot see.
    "UnusedParameter",
)

package org.meshtastic.web.di

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn
import okio.Buffer
import org.meshtastic.core.data.datasource.BundledAssetReader
import org.meshtastic.core.data.di.NoBundledAssetsBindings

/**
 * The bundled lists, served next to the page (scripts/build-web.sh copies them into `assets/`). The reader answers at
 * once, so the file is asked for while the page waits: they are small and come from the page's own server.
 */
@ContributesTo(AppScope::class, replaces = [NoBundledAssetsBindings::class])
@BindingContainer
object WebBundledAssetsBindings {

    @Provides
    @SingleIn(AppScope::class)
    fun provideBundledAssetReader(): BundledAssetReader = BundledAssetReader { name ->
        fetchNow("assets/$name")?.let { Buffer().writeUtf8(it) }
    }
}

private fun fetchNow(path: String): String? = js(
    """{
        try {
            const request = new XMLHttpRequest();
            request.open('GET', path, false);
            request.send();
            return request.status === 200 ? request.responseText : null;
        } catch (e) { return null; }
    }""",
)
