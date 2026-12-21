#!/usr/bin/env bash
# Wysyła gałąź main na GitHuba MT-SW (zdalne „swietokrzyskie”). Nigdy do „oryginal” (to oryginał).
cd "$(dirname "$0")/.." || exit 1
if [ -n "$(git status --porcelain)" ]; then
  echo "Uwaga: te zmiany nie są jeszcze w commicie i NIE zostaną wysłane:"; git status --short; echo
fi
if git push swietokrzyskie main; then echo; echo "WYSŁANE"; else echo; echo "NIE WYSŁANO"; exit 1; fi
