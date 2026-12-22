#!/usr/bin/env bash
# Nazwa wydania do nazw zbudowanych plików: jak w aplikacji (np. v6(2.8.6).test.1), ale bez nawiasów: v6_2.8.6.test.1.
sed -n 's/^[[:space:]]*versionName:[[:space:]]*//p' "$(dirname "$0")/../apps/android-foss/module.yaml" | head -n 1 | tr -d '\r' | sed 's/(/_/; s/)//'
