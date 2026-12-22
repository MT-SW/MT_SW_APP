#!/usr/bin/env bash
# MT_SW: copies the APK signing key of this computer into the secrets of our GitHub repository, so the
# "Build Binaries" workflow can sign the APK. Needed once (again only after the key changes). Run it yourself.
set -euo pipefail
cd "$(dirname "$0")/.."
repo=MT-SW/MT_SW_APP
[ -f keystore.properties ] || { echo "Brak pliku keystore.properties w folderze projektu." >&2; exit 1; }
store=$(sed -n 's/^storeFile[[:space:]]*=[[:space:]]*//p' keystore.properties | head -n 1 | tr -d '\r')
[ -f "$store" ] || { echo "Brak pliku klucza wskazanego w keystore.properties." >&2; exit 1; }
name=$(basename "$store")
base64 -i "$store" | gh secret set KEYSTORE -R "$repo"
gh secret set KEYSTORE_FILENAME -R "$repo" --body "$name"
sed "s|^storeFile[[:space:]]*=.*|storeFile=$name|" keystore.properties | gh secret set KEYSTORE_PROPERTIES -R "$repo"
echo "Gotowe. Teraz możesz uruchomić automat na GitHubie."
