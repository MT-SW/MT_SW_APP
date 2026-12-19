#!/usr/bin/env bash
# Przygotowuje folder do budowania własnego Flatpaka (pl.sw.mt) flatpak-builderem.
#
#   scripts/flatpak/prepare-own.sh <folder wyjściowy> <adres git (file://...)> <pełny commit> <wersja> <kod wersji>
#
# Wymaga build/flatpak-sources.json i build/flatpak-sources.env.sh (scripts/flatpak/generate.sh).
set -euo pipefail
[ "$#" -eq 5 ] || { echo "użycie: $0 <folder> <adres git> <commit> <wersja> <kod wersji>" >&2; exit 1; }
out=$1 url=$2 commit=$3 label=$4 code=$5
here=$(cd "$(dirname "$0")" && pwd)
root=$(cd "$here/../.." && pwd)
[[ "$commit" =~ ^[0-9a-f]{40}$ ]] || { echo "to nie jest pełny commit: $commit" >&2; exit 1; }
[[ "$code" =~ ^[0-9]+$ ]] || { echo "zły kod wersji: $code" >&2; exit 1; }
mkdir -p "$out"
cp "$here/pl.sw.mt.yaml" "$here/mtsw-wrapper.sh" "$out/"
sed -e "s|@URL@|$url|" -e "s|@COMMIT@|$commit|" -e "s|@LABEL@|$label|" -e "s|@CODE@|$code|" \
  "$here/mtsw-module.yaml" >"$out/mtsw-module.yaml"
! grep -q '@[A-Z]*@' "$out/mtsw-module.yaml" || { echo "w mtsw-module.yaml została niewypełniona wartość" >&2; exit 1; }
cp "$root/build/flatpak-sources.json" "$root/build/flatpak-sources.env.sh" "$out/"
echo "prepare-own.sh: gotowe w $out"
