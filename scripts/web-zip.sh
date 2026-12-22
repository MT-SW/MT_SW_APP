#!/usr/bin/env bash
# MT_SW: packs the built web app with its server into build/MT_SW_web.zip, ready to give to someone.
set -euo pipefail
cd "$(dirname "$0")/.."
[ -f build/web/index.html ] || { echo "Najpierw kliknij webRelease." >&2; exit 1; }
rm -f build/MT_SW_web.zip
zip -qr build/MT_SW_web.zip build/web server/web/server.py server/web/README.md LICENSE
echo "Gotowe: $(pwd)/build/MT_SW_web.zip"
echo "U kolegi, po rozpakowaniu: python3 server/web/server.py --site build/web --logs logs --port 8765 --radio-relay"
echo "Potem w przeglądarce: http://localhost:8765"
