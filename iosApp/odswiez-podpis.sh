#!/bin/bash
# Odświeża podpis aplikacji na iPhone/iPad (darmowe konto Apple, profil ważny 7 dni).
# Usuwa stare profile podpisu i generuje projekt od nowa, żeby Xcode utworzył świeży profil.
cd "$(dirname "$0")" || exit 1
# Xcode 16 i nowszy trzyma profile w Developer/Xcode/UserData, starszy w MobileDevice: czyścimy oba miejsca.
usuniete=0
for folder in "$HOME/Library/Developer/Xcode/UserData/Provisioning Profiles" "$HOME/Library/MobileDevice/Provisioning Profiles"; do
    for profil in "$folder"/*.mobileprovision; do
        [ -f "$profil" ] && rm -f "$profil" && usuniete=$((usuniete + 1))
    done
done
echo "Usunięte stare profile podpisu: $usuniete"
xcodegen generate
echo "Gotowe. Otwieram module.xcodeproj: uruchom aplikację w Xcode na iPhonie, żeby powstał nowy podpis na 7 dni."
open module.xcodeproj
