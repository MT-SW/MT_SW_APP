#!/usr/bin/env bash
# Sprawdzenie, czy buduje się Android (fdroid i google), komputer i iPhone.
cd "$(dirname "$0")/.." || exit 1
# Cały wynik trafia też do pliku, żeby dało się go później przeczytać.
mkdir -p build/logs
exec > >(tee build/logs/testBuild.log) 2>&1
echo "Wynik zapisuje się w build/logs/testBuild.log"
bledy=()
krok() { echo; echo "=== $* ==="; "$@" || bledy+=("$*"); }
krok ./kotlin build -m android-foss -m android-google -m desktopApp
if [ "$(uname -s)" = Darwin ]; then krok ./kotlin build -m iosShared -p iosSimulatorArm64; else echo "iPhone: pominięty (tylko na Macu)"; fi
echo
if [ ${#bledy[@]} -eq 0 ]; then echo "WSZYSTKO PRZESZŁO"; else
  sleep 2 # tee dopisuje log z małym opóźnieniem
  python3 scripts/lista-bledow.py build/logs/testBuild.log
  echo; echo "BŁĘDY W:"; printf '  %s\n' "${bledy[@]}"; exit 1
fi
