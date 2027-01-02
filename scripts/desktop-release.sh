#!/usr/bin/env bash
# MT_SW: builds the desktop app for the system it runs on (macOS, Linux or Windows with Git Bash): the Bluetooth
# helper, the jar, then the installers in build/desktop. An installer can only be built on its own system.
set -euo pipefail
cd "$(dirname "$0")/.."
bash scripts/clean-build-logs.sh
. scripts/bledy-na-dole.sh desktopRelease
# Kompilator Kotlina dostaje domyślnie za mało pamięci (OutOfMemoryError przy :resources).
# The Kotlin compiler's default heap is too small (OutOfMemoryError on :resources).
export _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}"
# Ta sama Java w każdym budowaniu (własna narzędzia budującego, jak w Xcode): po zmianie Javy dużo budowałoby się od nowa.
# The same Java in every build (the Toolchain's own, as in Xcode): a changed Java rebuilds much of the app.
unset JAVA_HOME
case "$(uname -s)-$(uname -m)" in
  Darwin-arm64) system=macos-arm64 ;;
  Linux-x86_64) system=linux-x64 ;;
  Linux-aarch64) system=linux-arm64 ;;
  MINGW*-x86_64 | MSYS*-x86_64 | CYGWIN*-x86_64) system=windows-x64 ;;
  *) echo "Nie obsługuję tego systemu: $(uname -s) $(uname -m)" >&2; exit 1 ;;
esac
echo "Buduję aplikację na komputer dla: $system"
mkdir -p build/logs
czasy=build/logs/desktopRelease-czasy.log
: >"$czasy"
# Godzina każdego etapu, na ekranie i w build/logs/desktopRelease-czasy.log: widać, co trwa najdłużej.
# The time of every stage, on screen and in build/logs/desktopRelease-czasy.log: shows what takes longest.
etap() { printf '[%s, +%4ss] %s\n' "$(date +%H:%M:%S)" "$SECONDS" "$1" | tee -a "$czasy"; }
base=$(sed -n 's/^VERSION_NAME_BASE=//p' config.properties)
offset=$(sed -n 's/^VERSION_CODE_OFFSET=//p' config.properties)
# A release build; without these the desktop app is built as a debug one.
export MESHTASTIC_BUILD_LABEL="$base" MESHTASTIC_BUILD_CHANNEL=release
export MESHTASTIC_BUILD_CODE=$(( $(git rev-list --count HEAD) + ${offset:-0} ))
etap "pomocnik Bluetooth"
bash scripts/build-multiplexer.sh
etap "kompilacja i plik jar"
if [ "$system" = windows-x64 ]; then
  # kotlin.bat must not see Git Bash's tools: its tar reads C:\ as a host, and it has no unzip.
  winpath=$(printf '%s' "$PATH" | tr ':' '\n' | grep -viE '^(/usr/bin|/bin|/usr/local/bin|/mingw64/bin)$|/git/(usr|mingw64)/bin$' | paste -sd: -)
  PATH="$winpath" ./kotlin.bat package -m desktopApp -f executable-jar
else
  ./kotlin package -m desktopApp -f executable-jar
fi
jar=$(find build/tasks -path '*_desktopApp_*' -name '*executable.jar' | head -n 1)
[ -n "$jar" ] || { echo "Nie znaleziono pliku jar w build/tasks" >&2; exit 1; }
etap "instalator"
bash scripts/package-desktop.sh "$base" "$system" "$jar" build/desktop
etap "koniec"
echo "Gotowe: $(pwd)/build/desktop"
