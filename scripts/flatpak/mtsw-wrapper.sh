#!/usr/bin/env bash
# Uruchamia MT_SW_APP w Flatpaku: Java z /app/jre, ustawienia i pliki tymczasowe w folderze MT_SW.
export JAVA_HOME=/app/jre
config="${XDG_CONFIG_HOME:-$HOME/.config}/MT_SW"
cache="${XDG_CACHE_HOME:-$HOME/.cache}/MT_SW"
mkdir -p "$config" "$cache/tmp"
export TMPDIR="$cache/tmp"
exec "$JAVA_HOME/bin/java" -Dawt.useSystemAAFontSettings=on -Dswing.aatext=true -Djava.awt.headless=false \
  -Djava.util.prefs.userRoot="$config" -jar /app/lib/mtsw-desktop.jar "$@"
