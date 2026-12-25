#!/usr/bin/env python3
"""Z logu budowania i testów wybiera same błędy (bez ostrzeżeń i powtórek)."""
import re
import sys

ansi = re.compile(r"\x1b\[[0-9;]*m")
lines = [ansi.sub("", l.rstrip("\n")) for l in open(sys.argv[1], encoding="utf-8", errors="replace")]
root = re.compile(r"/[^ ]*/MT_SW_APP/")
found = []

for i, line in enumerate(lines):
    text = None
    if "╭─ ERROR" in line:  # błąd kompilacji: opis i pierwszy wskazany plik
        where = next((l.split("→", 1)[1].strip() for l in lines[i + 1 : i + 15] if "→" in l), "")
        text = line.split("╭─", 1)[1].strip() + (f"  [{where}]" if where else "")
    elif "=> Exception:" in line:  # nieudany test: nazwa, powód, nasze miejsce w kodzie
        name = next((l for l in reversed(lines[max(0, i - 6) : i]) if l.startswith("Failed ")), "")
        at = next((l.strip() for l in lines[i + 1 : i + 40] if "at org.meshtastic" in l), "")
        text = " ".join(filter(None, [name, line.split("=>", 1)[1].strip()[:300], at]))
    elif re.search(r"(^|\] )e: |\.kts?:\d+:\d+: .*\(standard:|: not formatted as |does not open with the license|: (?:fatal )?error: ", line):
        text = line.strip()
    elif "TaskExecutionFailed: " in line:  # zadanie budowania przerwane wyjątkiem (np. zły plik tekstów)
        text = line.split("TaskExecutionFailed: ", 1)[1].strip()
    elif line.startswith("ERROR: "):
        text = line.strip()
    if text:
        text = root.sub("", text)
        if text not in found:
            found.append(text)

if not found:  # nieznany rodzaj błędu: pokaż końcówkę logu, żeby było widać, co się stało
    found = [root.sub("", l.strip()) for l in lines if l.strip()][-15:]

print(f"\n===== LISTA BŁĘDÓW ({len(found)}) =====")
for text in found[:150]:
    print("- " + text[:500])
if len(found) > 150:
    print(f"... i jeszcze {len(found) - 150} (całość w {sys.argv[1]})")
