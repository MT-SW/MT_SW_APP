#!/usr/bin/env bash
# MT_SW: builds the desktop app (DMG) on a Mac: the Bluetooth helper, the jar, then the installer in build/dmg.
set -euo pipefail
cd "$(dirname "$0")/.."
base=$(sed -n 's/^VERSION_NAME_BASE=//p' config.properties)
offset=$(sed -n 's/^VERSION_CODE_OFFSET=//p' config.properties)
# A release build; without these the desktop app is built as a debug one.
export MESHTASTIC_BUILD_LABEL="$base" MESHTASTIC_BUILD_CHANNEL=release
export MESHTASTIC_BUILD_CODE=$(( $(git rev-list --count HEAD) + ${offset:-0} ))
bash scripts/build-multiplexer.sh
./kotlin package -m desktopApp -f executable-jar
jar=$(find build/tasks -path '*_desktopApp_*' -name '*executable.jar' | head -n 1)
[ -n "$jar" ] || { echo "Nie znaleziono pliku jar w build/tasks" >&2; exit 1; }
bash scripts/package-desktop.sh "$base" macos-arm64 "$jar" build/dmg
