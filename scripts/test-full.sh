#!/usr/bin/env bash
# Pełne testy.
cd "$(dirname "$0")/.." || exit 1
# Kompilator Kotlina dostaje domyślnie za mało pamięci (OutOfMemoryError przy :resources).
# The Kotlin compiler's default heap is too small (OutOfMemoryError on :resources).
export _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}"
# Cały wynik trafia też do pliku, żeby dało się go później przeczytać.
mkdir -p build/logs
exec > >(tee build/logs/testFull.log) 2>&1
echo "Wynik zapisuje się w build/logs/testFull.log"
bledy=()
krok() { echo; echo "=== $* ==="; "$@" || bledy+=("$*"); }
krok ./kotlin do lintFormat
krok ./kotlin check detekt lint
krok ./kotlin build -p jvm -p android
krok ./kotlin test -p jvm -p android
echo
if [ ${#bledy[@]} -eq 0 ]; then echo "WSZYSTKO PRZESZŁO"; else
  sleep 2 # tee dopisuje log z małym opóźnieniem
  python3 scripts/lista-bledow.py build/logs/testFull.log
  echo; echo "BŁĘDY W:"; printf '  %s\n' "${bledy[@]}"; exit 1
fi
