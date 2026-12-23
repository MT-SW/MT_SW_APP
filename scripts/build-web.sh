#!/usr/bin/env bash
# Build the web app (webApp), the one way every path builds it: the Toolchain build, its npm .bin retry, MapLibre's
# WebAssembly engine (scripts/unpack-web-map-engine.sh), the merge of webApp/import-map.json into the site's import map,
# and the skiko.mjs patch Safari 27.2 needs. A release build also optimizes the wasm module. The site is left in
# build/tasks/_webApp_buildWasmJsAppWasmJs<Release|Debug>, which this script prints on its last line.
#
#   scripts/build-web.sh [--debug]      release unless --debug; Binaryen runs on Linux x64 and macOS
#
# The Toolchain does not run Binaryen, which cuts the wasm module roughly in half (it also drops the function names); skiko.wasm is the library's own
# build and is shipped as is. The build goes through scripts/kotlin-wasm.sh for its npm .bin retry.
set -euo pipefail

root=$(cd "$(dirname "$0")/.." && pwd)
cd "$root"
case "${1:-}" in
  --debug) variant=debug; Variant=Debug ;;
  "") variant=release; Variant=Release ;;
  *) echo "usage: scripts/build-web.sh [--debug]" >&2; exit 2 ;;
esac
site=build/tasks/_webApp_buildWasmJsAppWasmJs$Variant
binaryen_version=version_133
tmp=${RUNNER_TEMP:-$(mktemp -d)}

scripts/kotlin-wasm.sh build -m webApp -p wasmJs -v "$variant"
"$root/scripts/unpack-web-map-engine.sh" "$site" >&2
"$root/scripts/merge-web-import-map.py" "$site" >&2
"$root/scripts/patch-skiko-safari.py" "$site" >&2
# The lists the Android and desktop apps ship with (firmware releases, hardware and the like), read by the app at need.
mkdir -p "$site/assets"
cp "$root"/androidApp/src/main/assets/*.json "$site/assets/"

if [ "$variant" = debug ]; then
  echo "$site"
  exit 0
fi

# Binaryen is downloaded once, checked against the release's own digest; elsewhere the site is built without it.
case "$(uname -s)-$(uname -m)" in
  Linux-x86_64) binaryen_platform=x86_64-linux; binaryen_sha256=2dc9c7813f5375db93d96ead4b78222fcc3e2677bbb832297af4797782a37489 ;;
  Darwin-arm64) binaryen_platform=arm64-macos; binaryen_sha256=ad66da82ac13f163e424b1643f16c6dfcccc98b5966296b43e52d3cab04f84a8 ;;
  Darwin-x86_64) binaryen_platform=x86_64-macos; binaryen_sha256=13a9b90be775c6389ce3d1f879cb8627bea56708ba8c122983941d53a8199b95 ;;
  *) echo "no Binaryen for this system: webApp.wasm is not optimized" >&2; echo "$site"; exit 0 ;;
esac

archive=$tmp/binaryen.tar.gz
curl -fsSL --retry 5 --retry-delay 10 "https://github.com/WebAssembly/binaryen/releases/download/$binaryen_version/binaryen-$binaryen_version-$binaryen_platform.tar.gz" \
  -o "$archive"
# macOS has shasum instead of sha256sum.
if command -v sha256sum > /dev/null; then check=(sha256sum -c -); else check=(shasum -a 256 -c -); fi
echo "$binaryen_sha256  $archive" | "${check[@]}" >&2
tar -xzf "$archive" -C "$tmp"
before=$(wc -c < "$site/webApp.wasm")
# -all would enable the proposals this Binaryen knows and Chrome does not yet read (custom descriptors and compact
# imports fail to compile there), so the newer ones stay off.
newer=(--disable-custom-descriptors --disable-compact-imports --disable-custom-page-sizes
  --disable-acquire-release-atomics --disable-relaxed-atomics --disable-shared-everything
  --disable-stack-switching --disable-wide-arithmetic --disable-multimemory --disable-strings
  --disable-call-indirect-overlong)
"$tmp/binaryen-$binaryen_version/bin/wasm-opt" -all "${newer[@]}" --closed-world --traps-never-happen -O3 \
  "$site/webApp.wasm" -o "$tmp/webApp.opt.wasm"
mv "$tmp/webApp.opt.wasm" "$site/webApp.wasm"
echo "webApp.wasm: $before -> $(wc -c < "$site/webApp.wasm") bytes" >&2
echo "$site"
