#!/usr/bin/env bash
# Pełne testy. Bez budowania aplikacji: robi to testBuild, który puszcza się przed testFull.
# No app build here: testBuild does it and is run before testFull.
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
exec > >(grep --line-buffered -v "Picked up _JAVA_OPTIONS" | tee build/logs/testFull.log) 2>&1
echo "Wynik zapisuje się w build/logs/testFull.log"
bledy=()
krok() { echo; echo "=== $* ==="; "$@" || bledy+=("$*"); }
krok ./kotlin do lintFormat
# Bez „lint”: lintFormat wyżej robi te same sprawdzenia (ktfmt, ktlint, nagłówki, nazwy testów) i też kończy się błędem.
# No "lint": lintFormat above runs the same checks and fails on whatever it cannot fix.
krok ./kotlin check detekt
krok ./kotlin test -p jvm -p android
# Testy w przeglądarce oczekują liczb z kropką. Testowy Chrome (osobny od zwykłego) dostaje język angielski.
if command -v defaults >/dev/null; then defaults write com.google.chrome.for.testing AppleLanguages '("en-US")'; fi
# Strona testowa modułu nie zna skryptu mapy (MapLibre), więc ten moduł jest testowany tylko na Androidzie i komputerze.
krok bash scripts/kotlin-wasm.sh test -p wasmJs --exclude-module map-maplibre
echo
if [ ${#bledy[@]} -eq 0 ]; then echo "WSZYSTKO PRZESZŁO"; else
  sleep 2 # tee dopisuje log z małym opóźnieniem
  python3 scripts/lista-bledow.py build/logs/testFull.log
  echo; echo "BŁĘDY W:"; printf '  %s\n' "${bledy[@]}"; exit 1
fi
