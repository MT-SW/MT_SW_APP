#!/bin/bash
# Buduje plik .ipa bez podpisu (do instalacji przez AltStore / Sideloadly, które podpisują go Apple ID osoby testującej).
# Builds an unsigned .ipa (for AltStore / Sideloadly, which sign it with the tester's own Apple ID).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"
bash scripts/clean-build-logs.sh
. scripts/bledy-na-dole.sh iosRelease
# Ta sama Java co przy budowaniu w Xcode (narzędzie bierze własną). Android Studio podaje swoją w JAVA_HOME, a po zmianie
# Javy duża część aplikacji budowała się od nowa.
# The same Java as an Xcode build (the Toolchain's own): Android Studio passes its own in JAVA_HOME, and a changed Java
# rebuilt much of the app.
echo "Java: własna narzędzia budującego (było JAVA_HOME=${JAVA_HOME:-puste})"
unset JAVA_HOME
cd "$ROOT/iosApp"
# Zawsze Release (szybka aplikacja; nie ma wersji Debug). Pamięć kompilatora iOS ustawia project.yml (_JAVA_OPTIONS).
# Always Release (a fast app; there is no Debug version). project.yml sets the iOS compiler memory (_JAVA_OPTIONS).
CONFIG="Release"
IPA="$ROOT/build/MT_SW_APP-iOS_$(bash "$ROOT/scripts/release-name.sh").ipa"
# Ten sam folder roboczy co przy budowaniu w Xcode (bez -derivedDataPath): to, co Xcode już zbudował, nie buduje się drugi raz.
# Same build folder as Xcode itself (no -derivedDataPath), so what Xcode already built is reused.
ARGS=(-project module.xcodeproj -scheme MTSWApp -sdk iphoneos -configuration "$CONFIG"
  CODE_SIGNING_ALLOWED=NO CODE_SIGNING_REQUIRED=NO CODE_SIGN_IDENTITY="" MTSW_APP_STORE_BUILD="${IPA_APP_STORE:-NO}")
PRODUCTS=""
if [ -d module.xcodeproj ]; then
  SETTINGS="$(xcodebuild "${ARGS[@]}" -showBuildSettings 2>/dev/null || true)"
  PRODUCTS="$(awk -F' = ' '$1 ~ /^ *BUILD_DIR$/ && !found { print $2; found = 1 }' <<<"$SETTINGS")"
fi
APP="${PRODUCTS:+$PRODUCTS/${CONFIG}-iphoneos/MTSWApp.app}"
# Gotowa aplikacja z Xcode (ten sam Release na iPhone'a) jest użyta bez budowania, jeśli żaden plik źródłowy nie jest od niej nowszy.
# Wersja do sklepu (IPA_APP_STORE=YES) ma inne ustawienie w aplikacji, więc ta zawsze się buduje.
# The finished Xcode app (same Release for iPhone) is used as it is when no source file is newer than it.
# The App Store variant (IPA_APP_STORE=YES) has a different setting inside, so it is always built.
REUSE=0
if [ -n "$APP" ] && [ -f "$APP/MTSWApp" ] && [ "${IPA_APP_STORE:-NO}" != "YES" ]; then
  NEWER="$(find "$ROOT" \( -path "$ROOT/build" -o -path "$ROOT/.git" -o -path "$ROOT/.idea" -o -path "$ROOT/.kotlin" \
      -o -path "$ROOT/.gradle" -o -path "$ROOT/iosApp/module.xcodeproj" -o -path '*/node_modules' \) -prune -o \
    -type f \( -name '*.kt' -o -name '*.swift' -o -name '*.yaml' -o -name '*.yml' -o -name '*.xml' -o -name '*.json' \
      -o -name '*.plist' -o -name '*.conf' -o -name '*.xcconfig' -o -name '*.entitlements' -o -name '*.png' \) \
    -newer "$APP/MTSWApp" -print -quit 2>/dev/null || true)"
  if [ -z "$NEWER" ]; then
    REUSE=1
    echo "Używam aplikacji, którą Xcode już zbudował (nic nie zmieniło się od tamtej pory): $APP"
  else
    echo "Budowanie od nowa: plik zmieniony po budowaniu w Xcode: ${NEWER#$ROOT/}"
  fi
else
  echo "Budowanie od nowa: brak gotowej aplikacji z Xcode albo wersja do sklepu."
fi
if [ "$REUSE" != 1 ]; then
  xcodegen
  xcodebuild "${ARGS[@]}" build
  SETTINGS="$(xcodebuild "${ARGS[@]}" -showBuildSettings 2>/dev/null)"
  PRODUCTS="$(awk -F' = ' '$1 ~ /^ *BUILD_DIR$/ && !found { print $2; found = 1 }' <<<"$SETTINGS")"
  [ -n "$PRODUCTS" ] || { echo "Nie znalazłem folderu z gotową aplikacją Xcode."; exit 1; }
  APP="$PRODUCTS/${CONFIG}-iphoneos/MTSWApp.app"
fi
APP="$PRODUCTS/${CONFIG}-iphoneos/MTSWApp.app"
rm -rf "$ROOT/build/ipa" && mkdir -p "$ROOT/build/ipa/Payload"
cp -R "$APP" "$ROOT/build/ipa/Payload/"
# Po budowaniu w Xcode w aplikacji mogą zostać dane Twojego podpisu: usuwamy je z kopii, plik ma być bez podpisu.
# A build from Xcode may leave your signing data inside: strip it from the copy, the .ipa must be unsigned.
find "$ROOT/build/ipa/Payload" \( -name embedded.mobileprovision -o -name _CodeSignature \) -prune -exec rm -rf {} +
# Usuwamy z kopii symbole debugowania (-S): to kilkadziesiąt MB, a nazwy funkcji w raportach o awariach zostają.
# Strip debug symbols (-S) from the copy: tens of MB, while function names in crash reports stay.
BIN="$ROOT/build/ipa/Payload/MTSWApp.app/MTSWApp"
before=$(stat -f%z "$BIN")
xcrun strip -S "$BIN"
echo "Program po usunięciu symboli debugowania: $((before / 1000000)) MB -> $(($(stat -f%z "$BIN") / 1000000)) MB"
# Bez podpisu Xcode nie wpisuje uprawnień (większy limit pamięci, App Group widżetu) do plików: jeśli jest ldid, wpisujemy je tu,
# a narzędzie do wgrywania (AltStore/SideStore) odczyta je i podpisze po swojemu.
if command -v ldid >/dev/null 2>&1; then
  for appex in "$ROOT/build/ipa/Payload/MTSWApp.app/PlugIns/"*.appex; do
    [ -d "$appex" ] && ldid -S"$ROOT/iosApp/MTSWWidget/MTSWWidget.entitlements" "$appex"
  done
  ldid -S"$ROOT/iosApp/MTSWApp/MTSWApp.entitlements" "$ROOT/build/ipa/Payload/MTSWApp.app"
else
  echo "Uwaga: brak ldid (brew install ldid): plik .ipa nie będzie miał uprawnień (większa pamięć, widżet)."
fi
(cd "$ROOT/build/ipa" && zip -qry "$IPA" Payload)
echo "Gotowe: $IPA"
