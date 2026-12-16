#!/usr/bin/env bash
# Nazwa wydania widoczna w aplikacji (np. v6(2.8.6).test.1), do nazw zbudowanych plików.
sed -n 's/^[[:space:]]*versionName:[[:space:]]*//p' "$(dirname "$0")/../apps/android-foss/module.yaml" | head -n 1 | tr -d '\r'
