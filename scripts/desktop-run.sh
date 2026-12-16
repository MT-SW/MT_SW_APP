#!/usr/bin/env bash
# Uruchamia aplikację na komputer w wersji wydaniowej.
cd "$(dirname "$0")/.." || exit 1
export MESHTASTIC_BUILD_LABEL=$(sed -n 's/^VERSION_NAME_BASE=//p' config.properties) MESHTASTIC_BUILD_CHANNEL=release
export MESHTASTIC_BUILD_CODE=$(( $(git rev-list --count HEAD) + $(sed -n 's/^VERSION_CODE_OFFSET=//p' config.properties) ))
bash scripts/build-multiplexer.sh && ./kotlin run -m desktopApp
