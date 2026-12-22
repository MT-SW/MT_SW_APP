#!/usr/bin/env python3
# MT_SW_APP: serwer wersji przeglądarkowej. GPL-3.0-or-later.
"""Serwer wersji przeglądarkowej MT_SW_APP (tylko biblioteka standardowa Pythona).

Robi trzy rzeczy i nic więcej:
  * wydaje pliki aplikacji,
  * przyjmuje POST /diag (diagnostyka za zgodą użytkownika, bez danych osobowych),
  * przekazuje GET /fw?u=... publiczne pliki firmware z dozwolonych adresów.

Nie zapisuje adresów IP, ciasteczek ani żadnych danych użytkowników.
"""

import argparse
import datetime
import functools
import http.server
import pathlib
import threading
import urllib.error
import urllib.parse
import urllib.request

MAX_REPORT = 64 * 1024
MAX_LOG_PER_DAY = 50 * 1024 * 1024
KEEP_DAYS = 30
MAX_RELAY = 300 * 1024 * 1024
RELAY_HOSTS = {
    "api.meshtastic.org",
    "release.meshtastic.org",
    "meshtastic.github.io",
    "github.com",
    "api.github.com",
    "raw.githubusercontent.com",
    "objects.githubusercontent.com",
    "release-assets.githubusercontent.com",
}


def allowed(url):
    parts = urllib.parse.urlsplit(url)
    return parts.scheme == "https" and parts.hostname in RELAY_HOSTS and parts.port in (None, 443)


class CheckedRedirect(urllib.request.HTTPRedirectHandler):
    """Przekierowanie tylko na dozwolony adres."""

    def redirect_request(self, req, fp, code, msg, headers, newurl):
        if not allowed(newurl):
            raise urllib.error.HTTPError(newurl, 403, "redirect not allowed", headers, fp)
        return super().redirect_request(req, fp, code, msg, headers, newurl)


class Handler(http.server.SimpleHTTPRequestHandler):
    extensions_map = {
        **http.server.SimpleHTTPRequestHandler.extensions_map,
        ".js": "text/javascript",
        ".mjs": "text/javascript",
        ".wasm": "application/wasm",
        ".webmanifest": "application/manifest+json",
    }
    log_dir = pathlib.Path("logs")
    log_lock = threading.Lock()

    def log_message(self, *args):
        """Bez dziennika wejść: zawierałby adresy IP."""

    def list_directory(self, path):
        self.send_error(404)

    def end_headers(self):
        self.send_header("X-Content-Type-Options", "nosniff")
        self.send_header("Referrer-Policy", "no-referrer")
        # Izolacja strony: modele AI w przeglądarce mogą wtedy liczyć na wielu rdzeniach.
        self.send_header("Cross-Origin-Opener-Policy", "same-origin")
        self.send_header("Cross-Origin-Embedder-Policy", "credentialless")
        self.send_header("Cache-Control", "no-cache")
        super().end_headers()

    def do_GET(self):
        parts = urllib.parse.urlsplit(self.path)
        if parts.path.rstrip("/").endswith("/fw"):
            self.relay(urllib.parse.parse_qs(parts.query).get("u", [""])[0], body=True)
        else:
            super().do_GET()

    def do_HEAD(self):
        parts = urllib.parse.urlsplit(self.path)
        if parts.path.rstrip("/").endswith("/fw"):
            self.relay(urllib.parse.parse_qs(parts.query).get("u", [""])[0], body=False)
        else:
            super().do_HEAD()

    def relay(self, url, body):
        if not allowed(url):
            self.send_error(403)
            return
        opener = urllib.request.build_opener(CheckedRedirect)
        request = urllib.request.Request(url, method="GET" if body else "HEAD", headers={"User-Agent": "MT_SW-web"})
        try:
            with opener.open(request, timeout=30) as reply:
                length = reply.headers.get("Content-Length")
                if length and int(length) > MAX_RELAY:
                    self.send_error(413)
                    return
                self.send_response(200)
                self.send_header("Content-Type", reply.headers.get("Content-Type", "application/octet-stream"))
                if length:
                    self.send_header("Content-Length", length)
                self.end_headers()
                sent = 0
                while body and (block := reply.read(64 * 1024)):
                    sent += len(block)
                    if sent > MAX_RELAY:
                        break
                    self.wfile.write(block)
        except urllib.error.HTTPError as error:
            self.send_error(error.code)
        except (urllib.error.URLError, TimeoutError, ConnectionError):
            self.send_error(502)

    def do_POST(self):
        if not urllib.parse.urlsplit(self.path).path.rstrip("/").endswith("/diag"):
            self.send_error(404)
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
        except ValueError:
            length = 0
        if not 0 < length <= MAX_REPORT:
            self.send_error(413)
            return
        report = self.rfile.read(length).decode("utf-8", "replace").replace("\r", "")
        self.save(report)
        self.send_response(204)
        self.end_headers()

    def save(self, report):
        now = datetime.datetime.now()
        with self.log_lock:
            self.log_dir.mkdir(parents=True, exist_ok=True)
            target = self.log_dir / f"{now:%Y-%m-%d}.log"
            if target.exists() and target.stat().st_size > MAX_LOG_PER_DAY:
                return
            with target.open("a", encoding="utf-8") as out:
                out.write(f"--- {now:%H:%M:%S}\n{report}\n")
            oldest = f"{now - datetime.timedelta(days=KEEP_DAYS):%Y-%m-%d}.log"
            for old in self.log_dir.glob("*.log"):
                if old.name < oldest:
                    old.unlink()


def main():
    parser = argparse.ArgumentParser(description="Serwer wersji przeglądarkowej MT_SW_APP")
    parser.add_argument("--site", required=True, help="folder ze zbudowaną aplikacją")
    parser.add_argument("--logs", required=True, help="folder na logi diagnostyczne (poza --site)")
    parser.add_argument("--port", type=int, default=8765)
    parser.add_argument("--host", default="127.0.0.1", help="0.0.0.0, gdy serwer pośredniczący jest na innej maszynie")
    args = parser.parse_args()

    site = pathlib.Path(args.site).resolve()
    logs = pathlib.Path(args.logs).resolve()
    if logs == site or site in logs.parents:
        parser.error("folder logów nie może być w folderze strony")
    Handler.log_dir = logs
    handler = functools.partial(Handler, directory=str(site))
    with http.server.ThreadingHTTPServer((args.host, args.port), handler) as server:
        print(f"MT_SW web: http://{args.host}:{args.port}  strona={site}  logi={logs}")
        server.serve_forever()


if __name__ == "__main__":
    main()
