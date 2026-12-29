#!/usr/bin/env python3
"""MT_SW: sprawdza obrazki urządzeń przy każdej migracji. Niczego nie pobiera poza nazwami plików.

Obrazki z web-flashera (public/img/devices) są (c) Meshtastic LLC, wszelkie prawa zastrzeżone: skrypt ich nie kopiuje.

    python3 scripts/check-device-images.py            # raport
    python3 scripts/check-device-images.py --accept   # po obejrzeniu: zapamiętaj obecne pliki
"""

import json
import pathlib
import sys
import urllib.request

ROOT = pathlib.Path(__file__).resolve().parent.parent
HARDWARE = ROOT / "androidApp/src/main/assets/device_hardware.json"
KNOWN = ROOT / "scripts/device-images-known.txt"
LISTING = "https://api.github.com/repos/meshtastic/web-flasher/contents/public/img/devices"


def main() -> None:
    request = urllib.request.Request(LISTING, headers={"User-Agent": "check-device-images"})
    with urllib.request.urlopen(request, timeout=30) as answer:
        remote = {entry["name"]: entry["sha"] for entry in json.load(answer)}

    without, missing = [], []
    for device in json.loads(HARDWARE.read_text(encoding="utf-8")):
        images = [name for name in device.get("images") or [] if name.endswith(".svg")]
        label = f"{device.get('displayName')} ({device.get('platformioTarget')})"
        if not images:
            without.append(label)
        missing += [f"{label}: {name}" for name in images if name not in remote]

    known = {}
    if KNOWN.exists():
        known = dict(line.split() for line in KNOWN.read_text(encoding="utf-8").splitlines() if line.strip())
    new = sorted(name for name in remote if name not in known)
    changed = sorted(name for name in remote if name in known and remote[name] != known[name])

    for title, rows in (
        ("Urządzenia bez obrazka na liście sprzętu", without),
        ("Obrazki z listy sprzętu, których nie ma u źródła", missing),
        ("Nowe pliki do obejrzenia (logo Meshtastic)", new),
        ("Zmienione pliki do obejrzenia (README.md = licencja: przeczytaj)", changed),
    ):
        print(f"{title}: {len(rows)}")
        for row in rows:
            print(f"  {row}")

    if "--accept" in sys.argv[1:]:
        KNOWN.write_text("".join(f"{name} {sha}\n" for name, sha in sorted(remote.items())), encoding="utf-8")
        print(f"Zapamiętane: {len(remote)} plików w {KNOWN.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
