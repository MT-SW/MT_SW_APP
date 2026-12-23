#!/usr/bin/env bash
# MT_SW: copies compose_compiler_config.conf into the Kotlin/Native folders. The Compose compiler there is given a
# relative path, so without the copy iOS was built without the stability list (more redrawing than on Android).
# Run by Xcode before the Kotlin build step (iosApp/project.yml).
root=$(cd "$(dirname "$0")/.." && pwd)
n=0
for d in "$HOME/Library/Caches/JetBrains/Kotlin/extract.cache/"*kotlin-native-prebuilt-*.d "$HOME/.konan/"kotlin-native-prebuilt-*; do
  [ -d "$d" ] || continue
  for t in "$d" "$d"/kotlin-native-prebuilt-*; do
    [ -d "$t" ] && cp "$root/compose_compiler_config.conf" "$t/" && n=$((n + 1))
  done
done
echo "MT_SW: plik stabilności Compose skopiowany do $n folderów kompilatora iOS"
# MT_SW: the folder of the release build cache must exist, the compiler does not create it (also after iosCleanCache).
mkdir -p "$root/build/ios-release-cache"
