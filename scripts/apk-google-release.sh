#!/usr/bin/env bash
# Wydanie wariantu google do sklepu (.aab): nasza aplikacja bez usług Google i bez linku do zbiórki.
FLAVOR=google exec "$(dirname "$0")/apk-fdroid-release.sh" "$@"
