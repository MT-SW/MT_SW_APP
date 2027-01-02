#!/usr/bin/env bash
# Uruchamia aplikację na komputer w wersji wydaniowej.
cd "$(dirname "$0")/.." || exit 1
bash scripts/clean-build-logs.sh
export MESHTASTIC_BUILD_LABEL=$(sed -n 's/^VERSION_NAME_BASE=//p' config.properties) MESHTASTIC_BUILD_CHANNEL=release
export MESHTASTIC_BUILD_CODE=$(( $(git rev-list --count HEAD) + $(sed -n 's/^VERSION_CODE_OFFSET=//p' config.properties) ))
# Kompilator Kotlina dostaje domyślnie za mało pamięci (OutOfMemoryError przy :resources).
# The Kotlin compiler's default heap is too small (OutOfMemoryError on :resources).
# Ta sama Java w każdym budowaniu (własna narzędzia budującego, jak w Xcode): po zmianie Javy dużo budowałoby się od nowa.
# The same Java in every build (the Toolchain's own, as in Xcode): a changed Java rebuilds much of the app.
unset JAVA_HOME
# Pamięć tylko dla budowania; uruchomiona aplikacja jej nie dziedziczy. / Build only; the app does not inherit it.
# Budowanie zapisuje się też do pliku; gdy się nie uda, na dole są same błędy, jak w testBuild.
# The build also goes to a file; when it fails, the errors alone are listed at the end, as in testBuild.
mkdir -p build/logs
log=build/logs/desktopRun.log
{ bash scripts/build-multiplexer.sh &&
  _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}" ./kotlin build -m desktopApp; } 2>&1 | tee "$log"
if [ "${PIPESTATUS[0]}" -ne 0 ]; then
  python3 scripts/lista-bledow.py "$log"
  echo; echo "BŁĄD: aplikacja się nie zbudowała (cały wynik: $log)"
  exit 1
fi
./kotlin run -m desktopApp
