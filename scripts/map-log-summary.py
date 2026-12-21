#!/usr/bin/env python3
"""Skrót logu aplikacji dla mapy: wolne klatki, najdłuższa przerwa i czas rysowania kafelków węzłów.

Użycie: python3 scripts/map-log-summary.py PLIK [PLIK ...]
"""
import re
import sys

FRAMES = re.compile(r"Mapa: klatek (\d+), wolnych (\d+), najdłuższa przerwa (\d+) ms(?:, pochylenie (\d+))?")
CHIPS = re.compile(r"Mapa: nowe kafelki węzłów (\d+), razem (\d+), rysowanie (\d+) ms")

MOVES = re.compile(r"Mapa: ruch (\d+) ms, klatki ekranu (\d+), wolne (\d+), najdłuższa (\d+) ms, klatki mapy (\d+)")


def summary(path):
    with open(path, encoding="utf-8", errors="replace") as file:
        text = file.read()
    print(path)
    frames = [(int(m[1]), int(m[2]), int(m[3]), int(m[4] or 0)) for m in FRAMES.finditer(text)]
    if frames:
        total = sum(f[0] for f in frames)
        slow = sum(f[1] for f in frames)
        gaps = sorted(f[2] for f in frames)
        print(f"  okna z wolnymi klatkami: {len(frames)}, wolnych na 60: {60 * slow / total:.1f}")
        print(f"  najdłuższa przerwa: mediana {gaps[len(gaps) // 2]} ms, największa {gaps[-1]} ms")
        print(f"  okna z pochyloną mapą: {sum(1 for f in frames if f[3] > 0)}")
    else:
        print("  brak linii o wolnych klatkach")
    moves = [tuple(map(int, m.groups())) for m in MOVES.finditer(text)]
    if moves:
        seconds = sum(m[0] for m in moves) / 1000
        print(f"  ruchy mapy: {len(moves)}, razem {seconds:.0f} s, ekran {sum(m[1] for m in moves) / seconds:.0f} kl/s, "
              f"mapa {sum(m[4] for m in moves) / seconds:.0f} kl/s, wolne {sum(m[2] for m in moves)}, "
              f"najdłuższa {max(m[3] for m in moves)} ms")
    chips = [(int(m[1]), int(m[3])) for m in CHIPS.finditer(text)]
    if chips:
        times = sorted(c[1] for c in chips)
        print(f"  rysowanie kafelków: {len(chips)} razy, kafelków {sum(c[0] for c in chips)}, "
              f"mediana {times[len(times) // 2]} ms, największy czas {times[-1]} ms")
    else:
        print("  brak linii o rysowaniu kafelków")


if len(sys.argv) < 2:
    sys.exit(__doc__)
for name in sys.argv[1:]:
    summary(name)
