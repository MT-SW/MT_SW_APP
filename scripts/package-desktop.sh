#!/usr/bin/env bash
# Wrap the desktop executable jar in this OS's native installers, named as the Gradle build named them.
#
#   scripts/package-desktop.sh <version> <platform-id> <executable-jar> <out-dir>
#
# <platform-id> is linux-x64, linux-arm64, macos-arm64 or windows-x64. Output in <out-dir>, <r> being the release name
# from scripts/release-name.sh:
#   linux:   MT_SW_APP-linux_<r>.deb and .rpm, MT_SW_APP-linux_<r>-<uname -m>.AppImage
#   macos:   MT_SW_APP-macos_<r>.dmg
#   windows: MT_SW_APP-windows_<r>.msi and .exe
# With KEEP_JAR=true the jar, stripped of dependency signatures, is also written as MT_SW_APP-<system>_<r>.jar.
# The bundled runtime is a jlinked JetBrains Runtime from the Kotlin Toolchain's cache (run `./kotlin package` first) or
# $DESKTOP_JDK, a JBR SDK with jlink and jpackage. On macOS, SIGN_MACOS=true signs with APPLE_SIGNING_IDENTITY (hardened
# runtime, desktopApp/entitlements.plist) and notarizes with APPLE_ID, APPLE_APP_SPECIFIC_PASSWORD and APPLE_TEAM_ID;
# otherwise the app is signed ad hoc.
set -euo pipefail

root=$(cd "$(dirname "$0")/.." && pwd)
mkdir -p "$root/build/logs"
czasy=$root/build/logs/desktopRelease-czasy.log
# Godzina każdego etapu, na ekranie i w build/logs/desktopRelease-czasy.log: widać, co trwa najdłużej.
# The time of every stage, on screen and in build/logs/desktopRelease-czasy.log: shows what takes longest.
etap() { printf '[%s, +%4ss] %s\n' "$(date +%H:%M:%S)" "$SECONDS" "$1" | tee -a "$czasy"; }

[ $# -eq 4 ] || { sed -n '2,15p' "$0" | sed 's/^# \{0,1\}//' >&2; exit 2; }
label=$1 id=$2 jar=$3 out=$4
[[ $label =~ ^([0-9]+)\.([0-9]+)\.([0-9]+)([0-9A-Za-z.+-]*)$ ]] || { echo "not a version: '$label'" >&2; exit 2; }
version="$((10#${BASH_REMATCH[1]})).$((10#${BASH_REMATCH[2]})).$((10#${BASH_REMATCH[3]}))"
[ -f "$jar" ] || { echo "no jar at $jar" >&2; exit 2; }
res=$root/desktopApp/src/main/resources
name="MT_SW_APP"
# File names carry the release name the app shows.
release=$(bash "$root/scripts/release-name.sh")
bundle_id=org.meshtastic.MeshtasticDesktop

case $id in
  linux-x64|linux-arm64|macos-arm64|windows-x64) ;;
  *) echo "not a platform id: '$id'" >&2; exit 2 ;;
esac

find_jdk() {
  if [ -n "${DESKTOP_JDK:-}" ]; then echo "$DESKTOP_JDK"; return; fi
  local roots=() r tool
  if [ -n "${KOTLIN_SHARED_CACHE_DIR:-}" ]; then roots+=("$KOTLIN_SHARED_CACHE_DIR"); fi
  roots+=("$HOME/.cache/JetBrains/Kotlin" "$HOME/Library/Caches/JetBrains/Kotlin")
  if [ -n "${LOCALAPPDATA:-}" ]; then roots+=("$LOCALAPPDATA/JetBrains/Kotlin"); fi
  for r in "${roots[@]}"; do
    [ -d "$r" ] || continue
    tool=$(find "$r" -path '*jbrsdk*' -path '*/bin/jpackage*' 2>/dev/null | sort | tail -1)
    if [ -n "$tool" ]; then dirname "$(dirname "$tool")"; return; fi
  done
  echo "no JBR SDK found: run ./kotlin package first, or set DESKTOP_JDK" >&2
  return 1
}
etap "instalator: szukanie Javy"
jdk=$(find_jdk)

# The app runs without the map's native renderer, so only this stops an installer whose map never draws.
python3 -I - "$jar" "$id" <<'PY' || exit 2
import sys, zipfile
jar, platform = sys.argv[1:]
if not any("maplibre-native-ffi-runtime" in n and n.endswith(f"-natives-{platform}.jar") for n in zipfile.ZipFile(jar).namelist()):
    sys.exit(f"no MapLibre runtime for {platform} in {jar}; see desktopApp/module.yaml")
PY

work=$(mktemp -d)
trap 'rm -rf "$work"' EXIT
mkdir -p "$work/in" "$out"

etap "instalator: przepakowanie programu"
# BouncyCastle ships signed; its signature files make the JVM reject a jar that merges its classes.
# The jar carries the map's native libraries of every system (desktopApp/module.yaml); an installer keeps its own only.
python3 -I -X utf8 - "$jar" "$work/in/app.jar" "$id" org.meshtastic.desktop.MainKt <<'PY'
import io, re, sys, zipfile
src, dst, host, main_class = sys.argv[1:]
map_native = re.compile(r"META-INF/maplibre-native-ffi/natives-([a-z]+-[a-z0-9]+)/")
gl_native = re.compile(r"(?:META-INF/)?(windows|linux|macos)/(x64|arm64)/org/lwjgl/")


# Skiko natives are named by system too.
skiko_native = re.compile(r"(?:^|/)(?:lib)?skiko-((?:linux|macos|windows)-[a-z0-9]+)\.")


def foreign(name):
    o = skiko_native.search(name)
    if o:
        return o.group(1) != host
    m = map_native.match(name)
    if m:
        return m.group(1) != host
    g = gl_native.match(name)
    return bool(g) and f"{g.group(1)}-{g.group(2)}" != host


sig = re.compile(r"META-INF/[^/]+\.(SF|RSA|DSA|EC)$", re.I)
skip = re.compile(r"(^|/)module-info\.class$|^META-INF/(MANIFEST\.MF|INDEX\.LIST)$")
seen, services, counts = set(), {}, {"jars": 0, "foreign": 0}


def add(zout, name, data):
    if not name or name.endswith("/") or sig.match(name) or skip.search(name):
        return
    if foreign(name):
        counts["foreign"] += len(data)
    elif name.startswith("META-INF/services/"):
        services.setdefault(name, []).append(data.rstrip(b"\n"))
    elif name not in seen:
        seen.add(name)
        zout.writestr(name, data, zipfile.ZIP_DEFLATED)


# The Toolchain's executable jar is a Spring Boot one: dependencies are whole jars inside BOOT-INF/lib. Unpack it into a
# plain jar, so the other systems' native libraries can be left out, jdeps sees the real code and classes load directly.
with zipfile.ZipFile(src) as zin, zipfile.ZipFile(dst, "w", zipfile.ZIP_DEFLATED) as zout:
    names = zin.namelist()
    boot = any(n.startswith("BOOT-INF/") for n in names)
    zout.writestr("META-INF/MANIFEST.MF", f"Manifest-Version: 1.0\r\nMain-Class: {main_class}\r\nMulti-Release: true\r\n\r\n")
    if not boot:
        for n in names:
            add(zout, n, zin.read(n))
    else:
        for n in names:
            if n.startswith("BOOT-INF/classes/"):
                add(zout, n[len("BOOT-INF/classes/"):], zin.read(n))
        libs = [n for n in names if n.startswith("BOOT-INF/lib/") and n.endswith(".jar")]
        if "BOOT-INF/classpath.idx" in names:
            order = re.findall(r'"(BOOT-INF/lib/[^"]+)"', zin.read("BOOT-INF/classpath.idx").decode())
            libs = [n for n in order if n in libs] + [n for n in libs if n not in order]
        for lib in libs:
            counts["jars"] += 1
            with zipfile.ZipFile(io.BytesIO(zin.read(lib))) as jar:
                for n in jar.namelist():
                    add(zout, n, jar.read(n))
    for name, parts in services.items():
        zout.writestr(name, b"\n".join(parts) + b"\n", zipfile.ZIP_DEFLATED)
    if main_class.replace(".", "/") + ".class" not in seen:
        sys.exit(f"main class {main_class} not found in {src}")
print(f"app.jar: {counts['jars']} bibliotek rozpakowanych, pominięte biblioteki innych systemów: {counts['foreign'] // 1000000} MB")
PY
# Shrinking with ProGuard, as the Gradle build did: unused code leaves the jar (smaller installer, faster start, less
# memory). Same rule files; no obfuscation. MTSW_NO_SHRINK=true skips it (to tell whether a problem comes from it).
shrink_jar() {
  local version=7.9.1 sha=159a5c81f7a293520496b5896e3a2b8d56dff9d8d168b893188fb1a12525c4bb jmods java_bin before after
  etap "instalator: pobieranie ProGuard"
  curl -fsSL --retry 5 --retry-delay 10 --connect-timeout 10 --max-time 600 -o "$work/proguard.zip" \
    "https://github.com/Guardsquare/proguard/releases/download/v$version/proguard-$version.zip" || return 1
  python3 -I -X utf8 - "$work/proguard.zip" "$work/proguard.jar" "proguard-$version/lib/proguard.jar" "$sha" <<'PY' || return 1
import hashlib, sys, zipfile
src, dst, member, sha = sys.argv[1:]
if hashlib.sha256(open(src, "rb").read()).hexdigest() != sha:
    sys.exit("ProGuard: zła suma kontrolna pobranego pliku")
open(dst, "wb").write(zipfile.ZipFile(src).read(member))
PY
  [ -d "$jdk/jmods" ] || { echo "ProGuard: brak folderu jmods w $jdk" >&2; return 1; }
  jmods=$jdk/jmods
  cp "$root/config/proguard/shared-rules.pro" "$work/shared.pro"
  cp "$root/desktopApp/proguard-rules.pro" "$work/desktop.pro"
  cp "$root/config/proguard/compose-desktop-rules.pro" "$work/compose.pro"
  if command -v cygpath >/dev/null 2>&1; then jmods=$(cygpath -m "$jmods"); fi
  java_bin=$jdk/bin/java
  {
    echo "-injars in/app.jar"
    echo "-outjars shrunk.jar"
    for m in "$jdk"/jmods/*.jmod; do echo "-libraryjars '$jmods/$(basename "$m")'(!**.jar;!module-info.class)"; done
    echo "-include shared.pro"
    echo "-include desktop.pro"
    echo "-include compose.pro"
    echo "-dontobfuscate"
  } >"$work/all.pro"
  etap "instalator: zmniejszanie (ProGuard)"
  (cd "$work" && "$java_bin" -Xmx4g -jar proguard.jar @all.pro >proguard.log 2>&1) || {
    grep -E 'Warning|Error|error' "$work/proguard.log" | head -n 40 >&2
    return 1
  }
  before=$(wc -c <"$work/in/app.jar") after=$(wc -c <"$work/shrunk.jar")
  mv "$work/shrunk.jar" "$work/in/app.jar"
  echo "ProGuard: app.jar $((before / 1000000)) MB -> $((after / 1000000)) MB"
}
if [ "${MTSW_NO_SHRINK:-}" != true ]; then
  shrink_jar || echo "UWAGA: ProGuard się nie udał (powód wyżej) - instalator powstaje z niezmniejszonym programem." >&2
fi
if [ "${KEEP_JAR:-}" = true ]; then cp "$work/in/app.jar" "$out/MT_SW_APP-${id%%-*}_$release.jar"; fi

etap "instalator: składanie Javy (jdeps, jlink)"
# What the app loads that jdeps may miss (reflection, JNI): the list the Gradle build pinned, plus what jdeps finds.
pinned=java.base,java.desktop,java.instrument,java.logging,java.management,java.naming,java.net.http,java.prefs,java.sql,jdk.accessibility,jdk.crypto.ec,jdk.httpserver,jdk.security.auth,jdk.unsupported
found=$("$jdk/bin/jdeps" --print-module-deps --ignore-missing-deps --multi-release 25 "$work/in/app.jar" 2>/dev/null | tail -1 || true)
# Windows-ROOT (the OS root store MQTT TLS trusts) lives in a module only the Windows JDK ships.
mscapi=$("$jdk/bin/java" --list-modules | grep -o '^jdk.crypto.mscapi' || true)
modules=$(printf '%s,%s,%s' "$pinned" "$found" "$mscapi" | tr ',' '\n' | grep -E '^[a-z][a-z0-9.]*$' | sort -u | paste -sd, -)
"$jdk/bin/jlink" --add-modules "$modules" --strip-debug --no-header-files --no-man-pages --output "$work/runtime"

# Skiko and SQLite load from the runtime's bin directory before they unpack a DLL into the user's profile, where a Windows
# application control policy can refuse to load it. The app does not start without either.
if [ "$id" = windows-x64 ]; then
  python3 -I - "$work/in/app.jar" "$work/runtime/bin" <<'PY'
import os, sys, zipfile
jar, bin_dir = sys.argv[1:]
wanted = {"skiko-windows-x64.dll", "icudtl.dat", "natives/windows_x64/sqliteJni.dll"}
# app.jar is the plain jar made above, so the libraries' files sit in it under their own names (not as whole jars).
with zipfile.ZipFile(jar) as app:
    for name in wanted & set(app.namelist()):
        with open(os.path.join(bin_dir, os.path.basename(name)), "wb") as out:
            out.write(app.read(name))
        wanted.remove(name)
if wanted:
    sys.exit(f"no {', '.join(sorted(wanted))} in {jar}")
PY
fi

# The JVM arguments the Gradle build set; the bundle id keeps the macOS menu and notifications under one identity.
jvm_args=(--enable-native-access=ALL-UNNAMED
  -XX:MaxRAMPercentage=90
  -XX:+IgnoreUnrecognizedVMOptions
  -Xms256m
  -XX:+UseCompactObjectHeaders
  -Dapple.awt.application.appearance=system
  "-Dapple.awt.application.name=$name"
  "-Dcom.apple.mrj.application.apple.menu.about.name=$name"
  "-Dcom.apple.bundle.identifier=$bundle_id")
java_opts=()
# jpackage splits each value on spaces unless it is quoted inside, and the app name has one.
for a in "${jvm_args[@]}"; do java_opts+=(--java-options "'$a'"); done

case $id in
  linux-*) icon=$res/icon.png ;;
  macos-*) icon=$res/icon.icns ;;
  windows-*) icon=$res/icon.ico ;;
esac
common=(--input "$work/in" --main-jar app.jar --runtime-image "$work/runtime" --name "$name" --app-version "$version"
  --vendor "MT-SW" --copyright "GPL-3.0 (based on Meshtastic-Android)" --description "MT_SW_APP Desktop" --icon "$icon"
  "${java_opts[@]}" --dest "$work/dist")

# Pinned by version and SHA-256; bump a version together with both of its hashes.
build_appimage() {
  local tool_sha runtime_sha tools=$work/appimage-tools uname_arch app_dir appdir slug=mt-sw-app
  uname_arch=$(uname -m)
  case $uname_arch in
    x86_64) tool_sha=ed4ce84f0d9caff66f50bcca6ff6f35aae54ce8135408b3fa33abfc3cb384eb0
      runtime_sha=2fca8b443c92510f1483a883f60061ad09b46b978b2631c807cd873a47ec260d ;;
    aarch64) tool_sha=f0837e7448a0c1e4e650a93bb3e85802546e60654ef287576f46c71c126a9158
      runtime_sha=00cbdfcf917cc6c0ff6d3347d59e0ca1f7f45a6df1a428a0d6d8a78664d87444 ;;
    *) echo "no AppImage for $uname_arch" >&2; return 1 ;;
  esac
  mkdir -p "$tools"
  curl -fsSL --retry 5 --retry-delay 10 --connect-timeout 10 --max-time 300 -o "$tools/appimagetool" \
    "https://github.com/AppImage/appimagetool/releases/download/1.9.1/appimagetool-$uname_arch.AppImage"
  curl -fsSL --retry 5 --retry-delay 10 --connect-timeout 10 --max-time 300 -o "$tools/runtime" \
    "https://github.com/AppImage/type2-runtime/releases/download/20251108/runtime-$uname_arch"
  printf '%s  %s\n' "$tool_sha" "$tools/appimagetool" "$runtime_sha" "$tools/runtime" | sha256sum -c --quiet -
  chmod +x "$tools/appimagetool"

  "$jdk/bin/jpackage" --type app-image "${common[@]}"
  app_dir="$work/dist/$name"
  appdir=$work/$slug.AppDir
  cp -a "$app_dir" "$appdir"
  cat >"$appdir/AppRun" <<EOF
#!/bin/sh
HERE="\$(dirname "\$(readlink -f "\$0")")"
exec "\$HERE/bin/$name" "\$@"
EOF
  chmod +x "$appdir/AppRun"
  cp "$res/icon.png" "$appdir/$slug.png"
  cat >"$appdir/$slug.desktop" <<EOF
[Desktop Entry]
Type=Application
Name=$name
Exec=AppRun
Icon=$slug
Comment=MT_SW_APP Desktop
Categories=Network;
Terminal=false
EOF
  # MT_SW: no update information, so no .zsync file is made next to the AppImage.
  local output="MT_SW_APP-linux_$release-$uname_arch.AppImage"
  mkdir -p "$work/appimage-out"
  (cd "$work/appimage-out" && ARCH=$uname_arch APPIMAGE_EXTRACT_AND_RUN=1 "$tools/appimagetool" --no-appstream \
    --runtime-file "$tools/runtime" \
    "$appdir" "$output" >&2)
  cp "$work/appimage-out/$output" "$out/"
  echo "packaged $out/$output"
}

# The Bluetooth and local-network strings, the URL scheme and the minimum macOS are Info.plist keys jpackage cannot
# add, so build the bundle, add them, sign it, and wrap that in the dmg.
build_dmg() {
  local plist="$work/dist/$name.app/Contents/Info.plist" pb=/usr/libexec/PlistBuddy sign=false app="$work/dist/$name.app"
  [ "${SIGN_MACOS:-}" = true ] && sign=true
  etap "instalator: składanie aplikacji (jpackage)"
  "$jdk/bin/jpackage" --type app-image "${common[@]}" --mac-package-name "$name" --mac-package-identifier "$bundle_id" \
    --mac-app-category public.app-category.utilities
  # The texts of the system permission windows: Polish in the plist itself (the app's main language, like on the
  # iPhone) and per language in InfoPlist.strings below.
  "$pb" -c "Add :NSBluetoothAlwaysUsageDescription string MT_SW łączy się przez Bluetooth z radiem LoRa (mesh)." "$plist"
  "$pb" -c "Add :NSLocationUsageDescription string MT_SW wpisuje położenie tego komputera jako stałą pozycję radia, gdy o to poprosisz." "$plist"
  "$pb" -c "Add :NSLocalNetworkUsageDescription string MT_SW łączy się z radiem LoRa (mesh) przez Wi-Fi w sieci lokalnej." "$plist"
  # jpackage may already write this key: set it, and add it only when missing.
  mic="MT_SW używa mikrofonu do dyktowania wiadomości."
  "$pb" -c "Set :NSMicrophoneUsageDescription $mic" "$plist" 2>/dev/null || "$pb" -c "Add :NSMicrophoneUsageDescription string $mic" "$plist"
  "$pb" -c "Add :NSUserNotificationAlertStyle string alert" "$plist"
  # The same InfoPlist.strings as the iPhone app (iosApp/MTSWApp/<language>.lproj), so the permission windows speak the
  # language of the system; the keys the Mac does not use are ignored.
  local res="$app/Contents/Resources" lp lang i=0
  "$pb" -c "Delete :CFBundleLocalizations" "$plist" 2>/dev/null || true
  "$pb" -c "Add :CFBundleLocalizations array" "$plist"
  for lp in "$root"/iosApp/MTSWApp/*.lproj; do
    [ -f "$lp/InfoPlist.strings" ] || continue
    lang=$(basename "$lp" .lproj)
    mkdir -p "$res/$lang.lproj"
    cp "$lp/InfoPlist.strings" "$res/$lang.lproj/InfoPlist.strings"
    "$pb" -c "Add :CFBundleLocalizations:$i string $lang" "$plist"
    i=$((i + 1))
  done
  "$pb" -c "Add :CFBundleURLTypes array" -c "Add :CFBundleURLTypes:0 dict" \
    -c "Add :CFBundleURLTypes:0:CFBundleURLName string MT_SW link" \
    -c "Add :CFBundleURLTypes:0:CFBundleURLSchemes array" -c "Add :CFBundleURLTypes:0:CFBundleURLSchemes:0 string meshtastic" "$plist"
  "$pb" -c "Set :LSMinimumSystemVersion 12.0" "$plist" 2>/dev/null || "$pb" -c "Add :LSMinimumSystemVersion string 12.0" "$plist"
  etap "instalator: podpisywanie"
  if [ "$sign" = true ]; then
    : "${APPLE_SIGNING_IDENTITY:?SIGN_MACOS needs APPLE_SIGNING_IDENTITY}"
    codesign --force --deep --timestamp --options runtime --entitlements "$root/desktopApp/entitlements.plist" \
      --sign "$APPLE_SIGNING_IDENTITY" "$app"
  else
    codesign --force --deep --sign - "$app"
  fi
  etap "instalator: kompresja pliku dmg"
  "$jdk/bin/jpackage" --type dmg --app-image "$app" --name "$name" --app-version "$version" \
    --mac-package-name "$name" --mac-package-identifier "$bundle_id" --dest "$work/dmg"
  local dmg
  dmg=$(find "$work/dmg" -maxdepth 1 -name '*.dmg')
  if [ "$sign" = true ]; then
    etap "instalator: sprawdzenie u Apple"
    codesign --force --timestamp --sign "$APPLE_SIGNING_IDENTITY" "$dmg"
    xcrun notarytool submit "$dmg" --apple-id "${APPLE_ID:?}" --password "${APPLE_APP_SPECIFIC_PASSWORD:?}" \
      --team-id "${APPLE_TEAM_ID:?}" --wait
    xcrun stapler staple "$dmg"
  fi
  cp "$dmg" "$out/MT_SW_APP-macos_$release.dmg"
  echo "packaged $out/MT_SW_APP-macos_$release.dmg"
}

# jpackage sees no library packed in the jar and writes no Recommends, so finish its control file here.
finish_deb() {
  local deb=$1 dir=$work/deb control dep needed=(libfontconfig1 libgcc-s1 libgl1 'libstdc++6')
  rm -rf "$dir"
  dpkg-deb -R "$deb" "$dir"
  control=$dir/DEBIAN/control
  # What Skiko and Filament link from inside the jar; only the arm64 Skiko links EGL.
  if grep -q '^Architecture: arm64$' "$control"; then needed+=(libegl1); fi
  for dep in "${needed[@]}"; do
    grep -qxF "$dep" <(sed -n 's/^Depends: //p' "$control" | tr ',|' '\n' | awk '{print $1}') ||
      sed -i "/^Depends:/ s/\$/, $dep/" "$control"
  done
  # Emoji come from the system fonts, and Raspberry Pi OS ships no color emoji font. Notifications load libnotify at
  # run time, and the app runs without it.
  grep -q '^Recommends:' "$control" || sed -i '/^Depends:/a Recommends: fonts-noto-color-emoji, libnotify4' "$control"
  # jpackage's postinst and prerm run xdg-desktop-menu, which fails when these are missing, as on a server.
  install -d -m 755 "$dir/usr/share/applications" "$dir/usr/share/desktop-directories"
  dpkg-deb -b --root-owner-group "$dir" "$deb"
}

case $id in
  linux-*)
    "$jdk/bin/jpackage" --type deb "${common[@]}" --linux-package-name mt-sw-app --linux-shortcut \
      --linux-menu-group Network --linux-app-category Network --linux-deb-maintainer developers@meshtastic.org
    "$jdk/bin/jpackage" --type rpm "${common[@]}" --linux-package-name mt-sw-app --linux-shortcut \
      --linux-menu-group Network --linux-app-category Network --linux-rpm-license-type GPL-3.0-or-later
    for deb in "$work"/dist/*.deb; do finish_deb "$deb"; done
    cp "$work"/dist/*.deb "$out/MT_SW_APP-linux_$release.deb"
    cp "$work"/dist/*.rpm "$out/MT_SW_APP-linux_$release.rpm"
    build_appimage
    ;;
  macos-*) build_dmg ;;
  windows-*)
    # Windows installs over an existing copy only when the number is higher: the third part is the commit count.
    build=$(git -C "$root" rev-list --count HEAD)
    if [ "$build" -le 65535 ]; then
      for i in "${!common[@]}"; do
        if [ "${common[$i]}" = --app-version ]; then common[$((i + 1))]="${version%.*}.$build"; fi
      done
    fi
    # The upgrade UUID makes an MSI replace the previous install instead of sitting beside it: never change it.
    for t in msi exe; do
      "$jdk/bin/jpackage" --type "$t" "${common[@]}" --win-menu --win-menu-group MT_SW_APP --win-shortcut --win-dir-chooser \
        --win-upgrade-uuid 4974EA87-98AA-470E-B590-0BD5CF9FAE8E
    done
        cp "$work"/dist/*.msi "$out/MT_SW_APP-windows_$release.msi"
    cp "$work"/dist/*.exe "$out/MT_SW_APP-windows_$release.exe"
    ;;
esac
etap "instalator: gotowy"
ls -l "$out"
