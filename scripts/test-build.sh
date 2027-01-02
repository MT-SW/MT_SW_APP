#!/usr/bin/env bash
# Sprawdzenie, czy buduje się Android (foss i google, także telewizor), komputer, iPhone i wersja w przeglądarce.
cd "$(dirname "$0")/.." || exit 1
bash scripts/clean-build-logs.sh
# Kompilator Kotlina dostaje domyślnie za mało pamięci (OutOfMemoryError przy :resources).
# The Kotlin compiler's default heap is too small (OutOfMemoryError on :resources).
export _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}"
# Ta sama Java w każdym budowaniu (własna narzędzia budującego, jak w Xcode): po zmianie Javy dużo budowałoby się od nowa.
# The same Java in every build (the Toolchain's own, as in Xcode): a changed Java rebuilds much of the app.
unset JAVA_HOME
# Cały wynik trafia też do pliku, żeby dało się go później przeczytać.
mkdir -p build/logs
# Linię "Picked up _JAVA_OPTIONS" wypisuje sama Java (pamięć 8 GB), nie jest błędem: nie trafia do logu.
# Java prints "Picked up _JAVA_OPTIONS" itself (8 GB heap); it is not an error, so it stays out of the log.
exec > >(grep --line-buffered -v "Picked up _JAVA_OPTIONS" | tee build/logs/testBuild.log) 2>&1
echo "Wynik zapisuje się w build/logs/testBuild.log"
bledy=()
krok() { echo; echo "=== $* ==="; "$@" || bledy+=("$*"); }
krok ./kotlin build -m android-foss -m android-google -m desktopApp
krok bash scripts/kotlin-wasm.sh build -m webApp -p wasmJs -v release
if [ "$(uname -s)" = Darwin ]; then bash scripts/ios-stability-config.sh; krok ./kotlin build -m iosShared -p iosSimulatorArm64; else echo "iPhone: pominięty (tylko na Macu)"; fi
echo
if [ ${#bledy[@]} -eq 0 ]; then echo "WSZYSTKO PRZESZŁO"; else
  sleep 2 # tee dopisuje log z małym opóźnieniem
  python3 scripts/lista-bledow.py build/logs/testBuild.log
  echo; echo "BŁĘDY W:"; printf '  %s\n' "${bledy[@]}"; exit 1
fi
