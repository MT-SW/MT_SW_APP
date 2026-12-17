#!/usr/bin/env bash
# Uruchamia aplikację na komputer w wersji wydaniowej.
cd "$(dirname "$0")/.." || exit 1
export MESHTASTIC_BUILD_LABEL=$(sed -n 's/^VERSION_NAME_BASE=//p' config.properties) MESHTASTIC_BUILD_CHANNEL=release
export MESHTASTIC_BUILD_CODE=$(( $(git rev-list --count HEAD) + $(sed -n 's/^VERSION_CODE_OFFSET=//p' config.properties) ))
# Kompilator Kotlina dostaje domyślnie za mało pamięci (OutOfMemoryError przy :resources).
# The Kotlin compiler's default heap is too small (OutOfMemoryError on :resources).
# Ta sama Java w każdym budowaniu (własna narzędzia budującego, jak w Xcode): po zmianie Javy dużo budowałoby się od nowa.
# The same Java in every build (the Toolchain's own, as in Xcode): a changed Java rebuilds much of the app.
unset JAVA_HOME
# Pamięć tylko dla budowania; uruchomiona aplikacja jej nie dziedziczy. / Build only; the app does not inherit it.
bash scripts/build-multiplexer.sh &&
  _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}" ./kotlin build -m desktopApp &&
  ./kotlin run -m desktopApp
