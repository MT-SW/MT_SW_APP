#!/usr/bin/env bash
# MT_SW Multiplexer: compiles this computer's Bluetooth helper into the desktop app's resources. Run it before
# `./kotlin run -m desktopApp` or packaging. Linux needs gcc and libglib2.0-dev, Windows the .NET 8 SDK.
set -euo pipefail
root=$(cd "$(dirname "$0")/.." && pwd)
src="$root/native/multiplexer"
out="$root/desktopApp/src/main/resources/multiplexer"
mkdir -p "$out"
case $(uname -s) in
  Darwin)
    xcrun swiftc -O "$src/mac.swift" -o "$out/mtsw-ble-mac" \
      -Xlinker -sectcreate -Xlinker __TEXT -Xlinker __info_plist -Xlinker "$src/mac-info.plist" ;;
  Linux) gcc -O2 "$src/linux.c" -o "$out/mtsw-ble-linux" $(pkg-config --cflags --libs gio-2.0) ;;
  *) dotnet publish "$src/windows/mtsw-ble.csproj" -c Release -o "$out" ;;
esac
echo "Gotowe: $out"
