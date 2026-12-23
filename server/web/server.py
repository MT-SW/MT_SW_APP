#!/usr/bin/env python3
# MT_SW_APP: serwer wersji przeglądarkowej. GPL-3.0-or-later.
"""Serwer wersji przeglądarkowej MT_SW_APP (tylko biblioteka standardowa Pythona).

Robi cztery rzeczy i nic więcej:
  * wydaje pliki aplikacji (skompresowane: kopie .gz tworzy przy starcie obok plików strony),
  * przyjmuje POST /diag (diagnostyka za zgodą użytkownika, bez danych osobowych),
  * przekazuje GET /fw?u=... publiczne pliki firmware z dozwolonych adresów,
  * tylko z opcją --radio-relay i tylko na własnym komputerze: pośredniczy między przeglądarką
    a radiem w sieci domowej (/relay/<adres>/api/v1/..., do radia portem 4403). Niczego nie zapisuje.

Z opcją --https serwer sam tworzy certyfikat (potrzebny program openssl) i jest dostępny po adresie IP w sieci
domowej; wtedy --radio-relay obsługuje urządzenia z tej sieci.

Nie zapisuje adresów IP, ciasteczek ani żadnych danych użytkowników.
"""

import argparse
import collections
import datetime
import email.utils
import functools
import gzip
import http.server
import ipaddress
import os
import pathlib
import shutil
import socket
import ssl
import subprocess
import threading
import time
import urllib.error
import urllib.parse
import urllib.request

MAX_REPORT = 64 * 1024
MAX_LOG_PER_DAY = 50 * 1024 * 1024
KEEP_DAYS = 30
MAX_RELAY = 300 * 1024 * 1024
# Boty nie mogą zająć serwera ani zapchać logów. Limity są wspólne: serwer nie zapamiętuje adresów.
RELAY_SLOTS = threading.BoundedSemaphore(4)
MAX_REPORTS_PER_MINUTE = 60
IDLE_SECONDS = 60
COMPRESSED_TYPES = (".wasm", ".js", ".mjs", ".json", ".html", ".css", ".svg", ".ttf", ".otf", ".cvr", ".glb", ".hdr")
RELAY_HOSTS = {
    "api.meshtastic.org",
    # Teren (symulacja łącza, panorama): pobierany kawałkami.
    "download.mapterhorn.com",
    # Past channel messages ("Uzupełnij z sieci"): the example pages of the app.
    "meshview.mt-sw.pl",
    "lorastats.pl",
    "meshview.format.ovh",
    "meshtastic.liamcottle.net",
    "potatomesh.net",
    "meshview.nyme.sh",
    "my.meshview.world",
    "meshview.lsinfra.de",
    "map.cromesh.eu",
    "mv.canadaverse.org",
    "meshview.bayme.sh",
    "meshview.meshcolombia.co",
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


RADIO_PORT = 4403
RADIO_MAGIC = b"\x94\xc3"
RADIO_MAX_FRAME = 512
RADIO_IDLE_SECONDS = 60
LOCAL_NAMES = ("localhost", "127.0.0.1")


class RadioSession:
    """Połączenie z jednym radiem: ramki od radia czekają, aż przeglądarka je odbierze."""

    sessions = {}
    lock = threading.Lock()

    def __init__(self, address):
        self.sock = socket.create_connection((address, RADIO_PORT), timeout=5)
        self.frames = collections.deque(maxlen=2000)
        self.write_lock = threading.Lock()
        self.used = time.monotonic()
        self.closed = False
        threading.Thread(target=self.read, daemon=True).start()

    def read(self):
        data = bytearray()
        try:
            while not self.closed and time.monotonic() - self.used < RADIO_IDLE_SECONDS:
                try:
                    block = self.sock.recv(4096)
                except TimeoutError:
                    continue
                if not block:
                    break
                data += block
                while True:
                    start = data.find(RADIO_MAGIC)
                    if start < 0:
                        del data[:-1]
                        break
                    del data[:start]
                    if len(data) < 4:
                        break
                    size = int.from_bytes(data[2:4], "big")
                    if size > RADIO_MAX_FRAME:
                        del data[:2]
                        continue
                    if len(data) < 4 + size:
                        break
                    self.frames.append(bytes(data[4 : 4 + size]))
                    del data[: 4 + size]
        except OSError:
            pass
        finally:
            self.close()

    def send(self, payload):
        with self.write_lock:
            self.sock.sendall(RADIO_MAGIC + len(payload).to_bytes(2, "big") + payload)

    def close(self):
        self.closed = True
        self.sock.close()

    @classmethod
    def open(cls, address):
        with cls.lock:
            old = cls.sessions.pop(address, None)
            if old:
                old.close()
            cls.sessions[address] = cls(address)

    @classmethod
    def get(cls, address):
        session = cls.sessions.get(address)
        if session:
            session.used = time.monotonic()
        return session


def radio_address(host):
    """Adres radia w sieci domowej albo None: nigdy adres publiczny ani ten komputer."""
    try:
        address = ipaddress.ip_address(socket.gethostbyname(host))
    except (OSError, ValueError, UnicodeError):
        return None
    local = address.is_private and not address.is_loopback and not address.is_unspecified
    return str(address) if local else None


def private(host):
    """Czy to adres IP (nie nazwa) z sieci domowej lub tego komputera."""
    try:
        return ipaddress.ip_address(host).is_private
    except ValueError:
        return False


def own_address():
    """Adres tego komputera w sieci domowej; niczego nie wysyła."""
    with socket.socket(socket.AF_INET, socket.SOCK_DGRAM) as probe:
        try:
            probe.connect(("10.255.255.255", 1))
            return probe.getsockname()[0]
        except OSError:
            return "127.0.0.1"


def https_context(folder, address):
    """Własny certyfikat dla tego adresu, tworzony raz i trzymany w [folder]."""
    folder.mkdir(parents=True, exist_ok=True)
    cert, key = folder / f"{address}.crt", folder / f"{address}.key"
    if not (cert.is_file() and key.is_file()):
        subprocess.run(
            ["openssl", "req", "-x509", "-newkey", "rsa:2048", "-nodes", "-days", "825",
             "-keyout", str(key), "-out", str(cert), "-subj", "/CN=MT_SW",
             "-addext", f"subjectAltName=IP:{address},IP:127.0.0.1,DNS:localhost"],
            check=True, capture_output=True,
        )
        key.chmod(0o600)
    context = ssl.SSLContext(ssl.PROTOCOL_TLS_SERVER)
    context.load_cert_chain(cert, key)
    return context


class CheckedRedirect(urllib.request.HTTPRedirectHandler):
    """Przekierowanie tylko na dozwolony adres."""

    def redirect_request(self, req, fp, code, msg, headers, newurl):
        if not allowed(newurl):
            raise urllib.error.HTTPError(newurl, 403, "redirect not allowed", headers, fp)
        return super().redirect_request(req, fp, code, msg, headers, newurl)


def compress(site):
    """Tworzy brakujące i nieaktualne kopie .gz, żeby nie pakować plików przy każdym wejściu."""
    for source in sorted(site.rglob("*")):
        if source.suffix not in COMPRESSED_TYPES or not source.is_file() or source.stat().st_size < 1024:
            continue
        target = source.with_name(source.name + ".gz")
        if target.is_file() and target.stat().st_mtime >= source.stat().st_mtime:
            continue
        part = target.with_name(target.name + ".part")
        try:
            with source.open("rb") as data, gzip.open(part, "wb", compresslevel=6) as out:
                shutil.copyfileobj(data, out, 1024 * 1024)
            part.replace(target)
        except OSError as error:
            print(f"MT_SW web: pliki bez kompresji ({error})", flush=True)
            return


class Handler(http.server.SimpleHTTPRequestHandler):
    # Jedno połączenie na wiele plików; bezczynne jest zamykane.
    protocol_version = "HTTP/1.1"
    timeout = IDLE_SECONDS
    report_times = collections.deque(maxlen=MAX_REPORTS_PER_MINUTE)
    extensions_map = {
        **http.server.SimpleHTTPRequestHandler.extensions_map,
        ".js": "text/javascript",
        ".mjs": "text/javascript",
        ".wasm": "application/wasm",
        ".webmanifest": "application/manifest+json",
    }
    log_dir = pathlib.Path("logs")
    log_lock = threading.Lock()
    radio_relay = False
    lan = False

    def radio(self):
        """(adres radia, "toradio"/"fromradio") dla dozwolonego żądania pośrednictwa, inaczej None."""
        parts = urllib.parse.urlsplit(self.path).path.strip("/").split("/")
        if len(parts) != 5 or parts[0] != "relay" or parts[2:4] != ["api", "v1"]:
            return None
        # Tylko nasza strona (na tym komputerze, a z --https także w sieci domowej), nie obca witryna.
        name = self.headers.get("Host", "").rsplit(":", 1)[0]
        foreign = self.headers.get("Sec-Fetch-Site") not in (None, "same-origin")
        # Z --https: adres strony i pytający muszą być adresami IP sieci domowej (nazwa mogłaby prowadzić obcych).
        at_home = self.lan and private(name) and private(self.client_address[0])
        if not self.radio_relay or not (name in LOCAL_NAMES or at_home) or foreign:
            return None
        address = radio_address(urllib.parse.unquote(parts[1]))
        return (address, parts[4]) if address else None

    def send_head(self):
        """Gotowa kopia .gz zamiast pliku, gdy przeglądarka ją przyjmuje; inaczej zwykła obsługa."""
        path = self.translate_path(self.path)
        if os.path.isdir(path) and urllib.parse.urlsplit(self.path).path.endswith("/"):
            path = os.path.join(path, "index.html")
        packed = path + ".gz"
        if (
            "gzip" not in self.headers.get("Accept-Encoding", "")
            or not os.path.isfile(path)
            or not os.path.isfile(packed)
            or os.path.getmtime(packed) < os.path.getmtime(path)
        ):
            return super().send_head()
        modified = int(os.path.getmtime(path))
        try:
            since = email.utils.parsedate_to_datetime(self.headers.get("If-Modified-Since", "")).timestamp()
        except (TypeError, ValueError):
            since = None
        if since is not None and modified <= since:
            self.send_response(304)
            self.end_headers()
            return None
        source = open(packed, "rb")
        self.send_response(200)
        self.send_header("Content-Type", self.guess_type(path))
        self.send_header("Content-Encoding", "gzip")
        self.send_header("Vary", "Accept-Encoding")
        self.send_header("Content-Length", str(os.fstat(source.fileno()).st_size))
        self.send_header("Last-Modified", self.date_time_string(modified))
        self.end_headers()
        return source

    def reply(self, status, body=b""):
        self.send_response(status)
        self.send_header("Content-Type", "application/x-protobuf")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_OPTIONS(self):
        target = self.radio()
        if not target or target[1] != "toradio":
            self.send_error(404)
            return
        try:
            RadioSession.open(target[0])
        except OSError:
            self.send_error(502)
            return
        self.reply(200)

    def do_PUT(self):
        target = self.radio()
        if not target or target[1] != "toradio":
            self.send_error(404)
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
        except ValueError:
            length = 0
        if length == 0:
            self.reply(200)
            return
        if not 0 < length <= RADIO_MAX_FRAME:
            self.send_error(413)
            return
        payload = self.rfile.read(length)
        session = RadioSession.get(target[0])
        try:
            if not session or session.closed:
                raise OSError
            session.send(payload)
        except OSError:
            self.send_error(502)
            return
        self.reply(200)

    def from_radio(self):
        target = self.radio()
        if not target or target[1] != "fromradio":
            self.send_error(404)
            return
        session = RadioSession.get(target[0])
        if session and session.frames:
            self.reply(200, session.frames.popleft())
        elif session and not session.closed:
            self.reply(200)
        else:
            self.send_error(502)

    def log_message(self, *args):
        """Bez dziennika wejść: zawierałby adresy IP."""

    def list_directory(self, path):
        self.send_error(404)

    def end_headers(self):
        self.send_header("X-Content-Type-Options", "nosniff")
        # Sam adres strony, bez ścieżki: serwery map OpenStreetMap blokują żądania bez niego (osm.wiki/Blocked).
        self.send_header("Referrer-Policy", "strict-origin-when-cross-origin")
        # Izolacja strony: modele AI w przeglądarce mogą wtedy liczyć na wielu rdzeniach.
        self.send_header("Cross-Origin-Opener-Policy", "same-origin")
        self.send_header("Cross-Origin-Embedder-Policy", "credentialless")
        self.send_header("Cache-Control", "no-cache")
        super().end_headers()

    def do_GET(self):
        parts = urllib.parse.urlsplit(self.path)
        if parts.path.startswith("/relay/"):
            self.from_radio()
        elif parts.path.rstrip("/").endswith("/fw"):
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
        # Inna witryna nie może pobierać przez nasz serwer.
        foreign = self.headers.get("Sec-Fetch-Site") not in (None, "same-origin", "none")
        if foreign or not allowed(url):
            self.send_error(403)
            return
        # Krótkie czekanie: teren to wiele małych kawałków po kolei.
        if not RELAY_SLOTS.acquire(timeout=10):
            self.send_error(503)
            return
        try:
            self.download(url, body)
        finally:
            RELAY_SLOTS.release()

    def download(self, url, body):
        opener = urllib.request.build_opener(CheckedRedirect)
        headers = {"User-Agent": "MT_SW-web"}
        wanted = self.headers.get("Range")
        if wanted:
            headers["Range"] = wanted
        request = urllib.request.Request(url, method="GET" if body else "HEAD", headers=headers)
        started = False
        try:
            with opener.open(request, timeout=30) as reply:
                length = reply.headers.get("Content-Length")
                if length and int(length) > MAX_RELAY:
                    self.send_error(413)
                    return
                self.send_response(reply.status)
                if reply.headers.get("Content-Range"):
                    self.send_header("Content-Range", reply.headers["Content-Range"])
                self.send_header("Content-Type", reply.headers.get("Content-Type", "application/octet-stream"))
                if length:
                    self.send_header("Content-Length", length)
                else:
                    # Bez długości koniec pliku oznacza dopiero zamknięcie połączenia.
                    self.send_header("Connection", "close")
                self.end_headers()
                started = True
                sent = 0
                while body and (block := reply.read(64 * 1024)):
                    sent += len(block)
                    if sent > MAX_RELAY:
                        self.close_connection = True
                        break
                    self.wfile.write(block)
        except urllib.error.HTTPError as error:
            self.send_error(error.code)
        except (urllib.error.URLError, TimeoutError, ConnectionError):
            # Przerwany w połowie: tylko zamknięcie mówi przeglądarce, że plik jest niepełny.
            if started:
                self.close_connection = True
            else:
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
        now = time.monotonic()
        times = self.report_times
        if len(times) == times.maxlen and now - times[0] < 60:
            self.send_error(429)
            return
        times.append(now)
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
    parser.add_argument("--host", help="domyślnie 127.0.0.1, a z --https 0.0.0.0")
    parser.add_argument("--https", action="store_true", help="własny certyfikat i dostęp po IP w sieci domowej")
    parser.add_argument("--radio-relay", action="store_true", help="pośrednictwo do radia w sieci domowej")
    args = parser.parse_args()
    args.host = args.host or ("0.0.0.0" if args.https else "127.0.0.1")

    site = pathlib.Path(args.site).resolve()
    logs = pathlib.Path(args.logs).resolve()
    if logs == site or site in logs.parents:
        parser.error("folder logów nie może być w folderze strony")
    if args.radio_relay and not args.https and args.host not in LOCAL_NAMES:
        parser.error("--radio-relay działa tylko z --host 127.0.0.1 albo z --https")
    compress(site)
    Handler.radio_relay = args.radio_relay
    Handler.lan = args.https
    Handler.log_dir = logs
    handler = functools.partial(Handler, directory=str(site))
    with http.server.ThreadingHTTPServer((args.host, args.port), handler) as server:
        address = args.host
        if args.https:
            address = own_address() if args.host == "0.0.0.0" else args.host
            context = https_context(logs / "https", address)
            # Uzgadnianie dopiero w wątku połączenia, żeby wolny klient nie zatrzymał pozostałych.
            server.socket = context.wrap_socket(server.socket, server_side=True, do_handshake_on_connect=False)
        scheme = "https" if args.https else "http"
        print(f"MT_SW web: {scheme}://{address}:{args.port}  strona={site}  logi={logs}", flush=True)
        server.serve_forever()


if __name__ == "__main__":
    main()
