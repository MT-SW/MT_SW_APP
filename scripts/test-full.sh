#!/usr/bin/env bash
# Pełne testy.
cd "$(dirname "$0")/.." || exit 1
bledy=()
krok() { echo; echo "=== $* ==="; "$@" || bledy+=("$*"); }
krok ./kotlin do lintFormat
krok ./kotlin check detekt lint
krok ./kotlin build -p jvm -p android
krok ./kotlin test -p jvm -p android
echo
if [ ${#bledy[@]} -eq 0 ]; then echo "WSZYSTKO PRZESZŁO"; else echo "BŁĘDY W:"; printf '  %s\n' "${bledy[@]}"; exit 1; fi
