#!/bin/bash
# Czyści pamięć podręczną budowania na iPhone'a (przed głównym wydaniem). Nie rusza źródeł ani danych aplikacji.
# Clears the iOS release build cache (before a main release). Sources and app data are not touched.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
CACHE="$ROOT/build/ios-release-cache"
if [ -d "$CACHE" ]; then
  echo "Usuwam pamięć podręczną iPhone'a ($(du -sh "$CACHE" | cut -f1)): $CACHE"
  rm -rf "$CACHE"
  echo "Gotowe. Następne budowanie na iPhone'a potrwa dłużej."
else
  echo "Pamięć podręczna iPhone'a jest już pusta."
fi
