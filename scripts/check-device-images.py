#!/usr/bin/env python3
"""MT_SW: obrazki urządzeń przy każdej migracji. Wszystko na miejscu, bez internetu.

Aplikacja pokazuje tylko nasze rysunki z grafika-urzadzen/. Obrazki Meshtastic (flasher) są (c) Meshtastic LLC,
wszelkie prawa zastrzeżone, i nie wolno ich pobierać ani wbudowywać. Skrypt kończy się błędem, gdy migracja
przywróciła ich pobieranie lub pliki albo gdy kopie dla aplikacji są nieaktualne.

    python3 scripts/check-device-images.py
"""

import json
import pathlib
import subprocess
import sys

ROOT = pathlib.Path(__file__).resolve().parent.parent
HARDWARE = ROOT / "androidApp/src/main/assets/device_hardware.json"
OURS = ROOT / "grafika-urzadzen"
BUNDLED = ROOT / "core/resources/composeResources/files"
FORBIDDEN = "img/devices|DEVICE_IMAGE_BASE_URL|heroImageUrl|img_hw_unknown"


def main() -> None:
    ours = {path.stem for path in OURS.glob("*.svg")}

    without = []
    for device in json.loads(HARDWARE.read_text(encoding="utf-8")):
        names = [name.removesuffix(".svg") for name in device.get("images") or []]
        names.append(device.get("platformioTarget"))
        if not any(name in ours for name in names):
            without.append(f"{device.get('displayName')} ({device.get('platformioTarget')})")

    found = subprocess.run(
        ["git", "grep", "-nE", FORBIDDEN, "--", "*.kt", "*.swift", "*.js"],
        cwd=ROOT, capture_output=True, text=True, check=False,
    ).stdout.splitlines()
    foreign = [str(path.relative_to(ROOT)) for path in BUNDLED.glob("*.svg")]
    bundled = {path.stem for path in (BUNDLED / "devices").glob("*.svg")}
    stale = sorted(ours ^ bundled)

    for title, rows in (
        ("Urządzenia bez naszego rysunku (pokazują nieznane)", without),
        ("BŁĄD: kod znowu sięga po obrazki Meshtastic", found),
        ("BŁĄD: obce rysunki w zasobach aplikacji", foreign),
        ("BŁĄD: kopie nieaktualne (uruchom: java scripts/DeviceImages.java)", stale),
    ):
        print(f"{title}: {len(rows)}")
        for row in rows:
            print(f"  {row}")

    sys.exit(1 if found or foreign or stale else 0)


if __name__ == "__main__":
    main()
