#!/usr/bin/env bash
# Sprawdzenie, czy buduje się Android (fdroid i google), komputer i iPhone.
cd "$(dirname "$0")/.." || exit 1
bledy=()
krok() { echo; echo "=== $* ==="; "$@" || bledy+=("$*"); }
krok ./kotlin build -m android-foss -m android-google -m desktopApp
krok ./kotlin build -m iosShared -p iosSimulatorArm64
echo
if [ ${#bledy[@]} -eq 0 ]; then echo "WSZYSTKO PRZESZŁO"; else echo "BŁĘDY W:"; printf '  %s\n' "${bledy[@]}"; exit 1; fi
