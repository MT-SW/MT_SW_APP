#!/usr/bin/env bash
# MT_SW: packs the built web app with its server into build/MT_SW_APP-Web_<release>.zip, ready to give to someone.
set -euo pipefail
cd "$(dirname "$0")/.."
[ -f build/web/index.html ] || { echo "Najpierw kliknij webRelease." >&2; exit 1; }
out=build/MT_SW_APP-Web_$(bash scripts/release-name.sh).zip
rm -f "$out"
zip -qr "$out" build/web server/web/server.py server/web/start-windows.bat server/web/README.md LICENSE
echo "Gotowe: $(pwd)/$out"
echo "Windows, po rozpakowaniu: dwa razy kliknij server\\web\\start-windows.bat"
echo "Mac i Linux, po rozpakowaniu: python3 server/web/server.py --site build/web --logs logs --port 8765 --radio-relay"
echo "Potem w przeglądarce: http://localhost:8765"
echo "Linux bez ekranu, wejście po IP: python3 server/web/server.py --site build/web --logs logs --https --radio-relay"
