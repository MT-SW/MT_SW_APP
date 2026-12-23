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

// Meshtastic Web's service worker: shows notifications and routes their clicks into the app, and keeps the app shell
// cached so a reload works offline. Served from the distribution root, so its scope is the directory the app is in.

const CACHE = "meshtastic-shell-v2";
const SCOPE = new URL(self.registration.scope);
const INDEX = new URL("./", SCOPE).href;
const OPEN_PARAM = "open";

// Map and terrain tiles already looked at, kept so the map works without internet. Weather and search answers are not
// kept: they go stale. The oldest tiles are let go past the limit.
const MAP_CACHE = "mtsw-map-v1";
const MAP_LIMIT = 4000;
const MAP_HOSTS = new Set([
    "tiles.openfreemap.org", "tile.openstreetmap.org", "tile.opentopomap.org", "server.arcgisonline.com",
    "clarity.maptiles.arcgis.com", "basemap.nationalmap.gov", "s3.amazonaws.com", "download.mapterhorn.com",
]);
let mapWrites = 0;

// The build keeps the scripts, wasm modules and string tables (.cvr) under the same names across deploys, so they come
// from the network first, as the page does: a cached webApp.wasm would load the previous build once more after every
// deploy, and a cached .cvr, read by offsets the new module knows, would show the wrong texts.
const SCRIPT = /\.(js|mjs|wasm|cvr)$/;
const SHELL = /\.(wasm|js|mjs|css|png|svg|ico|webmanifest|json|cvr|xml|ttf|otf|woff2?)$/;

self.addEventListener("install", (event) => {
    event.waitUntil(
        caches.open(CACHE).then((cache) => cache.addAll([INDEX, "webApp.mjs", "manifest.webmanifest"]))
            .catch((e) => console.warn("Meshtastic SW: precache failed", e))
            .then(() => self.skipWaiting()),
    );
});

self.addEventListener("activate", (event) => {
    event.waitUntil(
        caches.keys()
            .then((keys) => Promise.all(keys.filter((k) => k.startsWith("meshtastic-shell-") && k !== CACHE)
                .map((k) => caches.delete(k))))
            .then(() => self.clients.claim()),
    );
});

/** Same-origin static files under the scope; the radio's HTTP API, WebSockets and anything else pass straight by. */
function cacheable(url) {
    if (url.origin !== SCOPE.origin || !url.href.startsWith(SCOPE.href)) return false;
    const path = url.pathname.slice(SCOPE.pathname.length);
    if (path.startsWith("api/") || path.startsWith("json/") || path === "sw.js") return false;
    return SHELL.test(url.pathname);
}

/** The app's own page: the scope itself or its index.html, whatever the query. */
function isIndex(url) {
    return url.origin === SCOPE.origin &&
        (url.pathname === SCOPE.pathname || url.pathname === SCOPE.pathname + "index.html");
}

function store(cache, request, response) {
    if (response.ok && response.type === "basic") return cache.put(request, response.clone()).then(() => response);
    return response;
}

self.addEventListener("fetch", (event) => {
    const request = event.request;
    if (request.method !== "GET") return;
    const url = new URL(request.url);
    if (isMap(url)) {
        event.respondWith(mapResponse(event, request, url));
        return;
    }
    if (request.headers.has("range")) return;
    if (isRadar(url)) {
        event.respondWith(smoothRadar(request, url).catch(() => fetch(request)));
        return;
    }

    // Any other page on the origin, such as a host's sign-in form, passes by and is never cached.
    if (request.mode === "navigate") {
        if (isIndex(url)) {
            event.respondWith(networkFirstIndex(request));
        }
        return;
    }
    if (!cacheable(url)) return;
    if (SCRIPT.test(url.pathname)) event.respondWith(networkFirst(request, request));
    else event.respondWith(staleWhileRevalidate(event, request));
});

// NOAA's radar has cells of about a kilometre (in the map's own metres), which show as squares when zoomed in.
const RADAR_CELL = 1300;

function isRadar(url) {
    return url.hostname === "opengeo.ncep.noaa.gov" && url.pathname.startsWith("/geoserver/conus/") &&
        typeof OffscreenCanvas !== "undefined";
}

/**
 * Blurs a radar tile by about a cell once its pixels are much finer than the cells. A wider area is asked for and cut
 * back, so neighbouring tiles meet without a seam. Where the browser has no canvas blur the tile stays as it was.
 */
async function smoothRadar(request, url) {
    const params = new Map([...url.searchParams].map(([k, v]) => [k.toLowerCase(), [k, v]]));
    const box = params.has("bbox") ? params.get("bbox")[1].split(",").map(Number) : [];
    const width = params.has("width") ? Number(params.get("width")[1]) : 0;
    const height = params.has("height") ? Number(params.get("height")[1]) : 0;
    const pixel = (box[2] - box[0]) / width;
    const radius = Math.min(32, RADAR_CELL / pixel / 2);
    if (box.length !== 4 || !width || !height || !(radius >= 1)) return fetch(request);
    const margin = Math.ceil(radius * 2);
    const wide = new URL(url.href);
    wide.searchParams.set(params.get("bbox")[0], [box[0] - margin * pixel, box[1] - margin * pixel,
        box[2] + margin * pixel, box[3] + margin * pixel].join(","));
    wide.searchParams.set(params.get("width")[0], width + 2 * margin);
    wide.searchParams.set(params.get("height")[0], height + 2 * margin);
    const response = await fetch(wide.href);
    if (!response.ok) return fetch(request);
    const image = await createImageBitmap(await response.blob());
    const canvas = new OffscreenCanvas(width, height);
    const context = canvas.getContext("2d");
    context.filter = "blur(" + radius / 2 + "px)";
    context.drawImage(image, -margin, -margin);
    const body = await canvas.convertToBlob({type: "image/png"});
    return new Response(body, {headers: {"Content-Type": "image/png", "Cache-Control": "max-age=120"}});
}

/** A map host, asked directly or through the page's own relay (/fw?u=…). */
function isMap(url) {
    if (url.origin !== SCOPE.origin) return MAP_HOSTS.has(url.hostname);
    if (url.pathname !== SCOPE.pathname + "fw") return false;
    try {
        return MAP_HOSTS.has(new URL(url.searchParams.get("u")).hostname);
    } catch (e) {
        return false;
    }
}

/**
 * Tiles never change under one address in a way that matters here, so the kept copy answers first. A part of a file
 * (terrain) is kept under its range, as a whole answer, and given back as the part it is.
 */
async function mapResponse(event, request, url) {
    const range = request.headers.get("range");
    const key = range ? url.href + (url.search ? "&" : "?") + "mtsw-range=" + encodeURIComponent(range) : url.href;
    const cache = await caches.open(MAP_CACHE);
    const kept = await cache.match(key);
    if (kept) {
        if (!range) return kept;
        const headers = new Headers(kept.headers);
        return new Response(await kept.blob(), {status: 206, headers});
    }
    const response = await fetch(request);
    // Answers a page may not read (opaque) are left alone: they cannot be checked and weigh far more when kept.
    if (response.ok && response.type !== "opaque") {
        const copy = response.clone();
        event.waitUntil(copy.blob()
            .then((body) => cache.put(key, new Response(body, {status: 200, headers: copy.headers})))
            .then(() => (++mapWrites % 200 === 0 ? trim(cache) : undefined))
            .catch(() => undefined));
    }
    return response;
}

async function trim(cache) {
    const keys = await cache.keys();
    await Promise.all(keys.slice(0, Math.max(0, keys.length - MAP_LIMIT)).map((k) => cache.delete(k)));
}

/** The page itself: the network's copy when there is one, so a deploy shows on the next load. */
function networkFirstIndex(request) {
    return networkFirst(request, INDEX);
}

/** The network's copy, kept under [key]; the cached one only when the network fails, as offline. */
async function networkFirst(request, key) {
    const cache = await caches.open(CACHE);
    try {
        const response = await fetch(request);
        if (response.ok) await cache.put(key, response.clone());
        return response;
    } catch (e) {
        return (await cache.match(key, { ignoreSearch: true })) || Response.error();
    }
}

async function staleWhileRevalidate(event, request) {
    const cache = await caches.open(CACHE);
    const cached = await cache.match(request, { ignoreSearch: true });
    const network = fetch(request).then((response) => store(cache, request, response));
    if (cached) {
        event.waitUntil(network.catch(() => undefined));
        return cached;
    }
    return network;
}

self.addEventListener("message", (event) => {
    const data = event.data || {};
    // The page lists what it loaded before this worker controlled it, which a first visit fetched past the cache.
    if (data.type === "cache-loaded" && Array.isArray(data.urls)) {
        event.waitUntil(caches.open(CACHE).then((cache) => Promise.all(data.urls
            .map((href) => new URL(href))
            .filter(cacheable)
            .map((url) => cache.match(url.href).then((hit) => hit || cache.add(url.href).catch(() => undefined))))));
    }
});

self.addEventListener("notificationclick", (event) => {
    event.notification.close();
    const deepLink = (event.notification.data && event.notification.data.deepLink) || null;
    event.waitUntil(openApp(deepLink));
});

/** Focuses a window of the app and hands it [deepLink], or opens one that reads it from its address. */
async function openApp(deepLink) {
    const windows = await self.clients.matchAll({ type: "window", includeUncontrolled: true });
    const client = windows.find((c) => c.url.startsWith(SCOPE.href));
    if (client) {
        await client.focus().catch(() => undefined);
        if (deepLink) client.postMessage({ type: "meshtastic-open", deepLink });
        return;
    }
    const url = new URL(INDEX);
    if (deepLink) url.searchParams.set(OPEN_PARAM, deepLink);
    await self.clients.openWindow(url.href);
}
