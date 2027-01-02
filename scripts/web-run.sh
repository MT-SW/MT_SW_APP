#!/usr/bin/env bash
# MT_SW: serves the built web app on this computer and opens it in the browser. Build it first with webRelease.
set -euo pipefail
cd "$(dirname "$0")/.."
bash scripts/clean-build-logs.sh
[ -f build/web/index.html ] || { echo "Najpierw kliknij webRelease." >&2; exit 1; }
echo "Aplikacja: http://localhost:8765  (zatrzymanie: czerwony kwadrat w Android Studio)"
(sleep 1; open http://localhost:8765 2>/dev/null || xdg-open http://localhost:8765 2>/dev/null || true) &
exec python3 server/web/server.py --site build/web --logs build/web-logs --port 8765 --radio-relay
