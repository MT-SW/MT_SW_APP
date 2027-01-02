#!/usr/bin/env bash
# MT_SW: builds the web app (release) and copies the finished site to build/web.
set -euo pipefail
cd "$(dirname "$0")/.."
bash scripts/clean-build-logs.sh
export _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}"
unset JAVA_HOME
base=$(sed -n 's/^VERSION_NAME_BASE=//p' config.properties)
offset=$(sed -n 's/^VERSION_CODE_OFFSET=//p' config.properties)
export MESHTASTIC_BUILD_LABEL="$base" MESHTASTIC_BUILD_CHANNEL=release
export MESHTASTIC_BUILD_CODE=$(( $(git rev-list --count HEAD) + ${offset:-0} ))
mkdir -p build/logs
site=$(bash scripts/build-web.sh 2>&1 | tee build/logs/webRelease.log | tail -n 1) || {
  python3 scripts/lista-bledow.py build/logs/webRelease.log
  echo "Błąd budowania, pełny log: build/logs/webRelease.log" >&2
  exit 1
}
rm -rf build/web
cp -R "$site" build/web
echo "Gotowe: $(pwd)/build/web"
