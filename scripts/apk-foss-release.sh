#!/usr/bin/env bash
# Buduje i podpisuje wydaniowy APK (foss). W Android Studio: pozycja „fossRelease” obok zielonej strzałki.
# użycie: scripts/apk-foss-release.sh [folder z keystore.properties] [plik wynikowy]
set -euo pipefail
cd "$(dirname "$0")/.."
bash scripts/clean-build-logs.sh
# Kompilator Kotlina dostaje domyślnie za mało pamięci (OutOfMemoryError przy :resources).
# The Kotlin compiler's default heap is too small (OutOfMemoryError on :resources).
export _JAVA_OPTIONS="${_JAVA_OPTIONS:--Xmx8g}"
. scripts/bledy-na-dole.sh "${FLAVOR:-foss}Release"

# FLAVOR=google buduje wariant google (scripts/apk-google-release.sh).
flavor=${FLAVOR:-foss}
app=android-foss
ext=apk
if [ "$flavor" = google ]; then app=android-google ext=aab; fi # sklep Google przyjmuje .aab
signing=${1:-.}
out=${2:-build/MT_SW_APP-Android_$(bash scripts/release-name.sh).$ext}
export ANDROID_HOME=${ANDROID_HOME:-$HOME/Library/Android/sdk}
studio_java="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
# Do samego podpisu (apksigner, jarsigner) potrzebna jest Java z systemu lub z Android Studio.
# Signing alone needs a Java from the system or Android Studio.
sign_java=${JAVA_HOME:-}
if [ -z "$sign_java" ] && [ -d "$studio_java" ]; then sign_java="$studio_java"; fi
# Ta sama Java w każdym budowaniu (własna narzędzia budującego, jak w Xcode): po zmianie Javy dużo budowałoby się od nowa.
# The same Java in every build (the Toolchain's own, as in Xcode): a changed Java rebuilds much of the app.
unset JAVA_HOME

prop() { sed -n "s/^$1=//p" config.properties | tr -d '\r'; }
label=$(prop VERSION_NAME_BASE)
code=$(( $(git rev-list --count HEAD) + $(prop VERSION_CODE_OFFSET) ))

# Na czas budowania: identyfikator wydaniowy i numer budowy. Potem pliki wracają do poprzedniego stanu.
module=apps/$app/module.yaml
template=android-app.module-template.yaml
backup=$(mktemp -d)
cp "$module" "$backup/module.yaml"
cp "$template" "$backup/template.yaml"
trap 'kod=$?; cp "$backup/module.yaml" "$module"; cp "$backup/template.yaml" "$template"; rm -rf "$backup"; bledy_na_dole $kod' EXIT
sed -i.bak -E "s|^([[:space:]]+)applicationId: .*|\1applicationId: $(prop APPLICATION_ID)|; s|^([[:space:]]+)versionCode: .*|\1versionCode: $code|" "$module"
sed -i.bak -E "s|^([[:space:]]+)versionCode: .*|\1versionCode: $code|" "$template"
rm -f "$module.bak" "$template.bak"

echo "Buduję wersję wydaniową $label ($code)…"
rm -f build/tasks/_${app}_*Release/*."$ext"
MESHTASTIC_BUILD_LABEL="$label" MESHTASTIC_BUILD_CODE="$code" MESHTASTIC_BUILD_CHANNEL=release \
  ./kotlin build -m "$app" -v release
if [ "$ext" = aab ]; then
  MESHTASTIC_BUILD_LABEL="$label" MESHTASTIC_BUILD_CODE="$code" MESHTASTIC_BUILD_CHANNEL=release \
    ./kotlin package -m "$app" -p android -v release -f aab
fi

apk=$(find build/tasks -maxdepth 2 -path "*$app*" -name "*.$ext" -ipath "*release*" | head -n 1)
[ -n "$apk" ] || { echo "Nie znaleziono zbudowanego pliku .$ext w build/tasks" >&2; exit 1; }
mkdir -p "$(dirname "$out")"
# APK: biblioteki natywne pakujemy z kompresją (jak dawne useLegacyPackaging w Gradle), Toolchain nie ma takiej opcji,
# a wpisanego ręcznie extractNativeLibs="true" Gradle nie przyjmuje. Dlatego zmieniamy to w gotowym APK, przed podpisem.
# Compress the native libraries and set extractNativeLibs=true in the built APK's binary manifest, before signing.
if [ "$ext" = apk ] && [ "$flavor" = foss ]; then
  packed="$backup/packed.apk"
  if python3 -I - "$apk" "$packed" <<'PY'
import struct, sys, zipfile

def extract_native_libs(data):
    """Sets android:extractNativeLibs (resource 0x010104ea) to true; None when the manifest has no such attribute."""
    out, ids, found, pos = bytearray(data), [], False, 8
    while pos + 8 <= len(data):
        kind, head, size = struct.unpack_from("<HHI", data, pos)
        if size < 8:
            return None
        if kind == 0x0180:  # resource id map
            ids = struct.unpack_from("<%dI" % ((size - head) // 4), data, pos + head)
        elif kind == 0x0102:  # start of an element
            start, width, count = struct.unpack_from("<HHH", data, pos + head + 8)
            for i in range(count):
                at = pos + head + start + i * width
                name = struct.unpack_from("<I", data, at + 4)[0]
                if name < len(ids) and ids[name] == 0x010104EA and data[at + 15] == 0x12:  # a boolean
                    struct.pack_into("<I", out, at + 16, 0xFFFFFFFF)
                    found = True
        pos += size
    return bytes(out) if found else None

with zipfile.ZipFile(sys.argv[1]) as zin:
    manifest = extract_native_libs(zin.read("AndroidManifest.xml"))
    if manifest is None:
        sys.exit(1)
    with zipfile.ZipFile(sys.argv[2], "w") as zout:
        for item in zin.infolist():
            data = zin.read(item.filename)
            if item.filename == "AndroidManifest.xml":
                data = manifest
            elif item.filename.startswith("lib/") and item.filename.endswith(".so"):
                item.compress_type = zipfile.ZIP_DEFLATED
            zout.writestr(item, data, compresslevel=9)
PY
  then
    echo "APK po spakowaniu bibliotek: $(($(wc -c < "$apk") / 1000000)) MB -> $(($(wc -c < "$packed") / 1000000)) MB"
    apk="$packed"
  else
    echo "UWAGA: nie udało się spakować bibliotek w APK - plik powstaje większy, ale działa."
  fi
fi
if [ -n "$sign_java" ]; then export JAVA_HOME="$sign_java"; fi
bash scripts/sign-release.sh "$signing" "$apk" "$out"
echo "Gotowe: $(pwd)/$out"
