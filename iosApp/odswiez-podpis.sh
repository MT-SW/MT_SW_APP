#!/bin/bash
# Odświeża podpis aplikacji na iPhone/iPad (darmowe konto Apple, profil ważny 7 dni).
# Usuwa stare profile podpisu i generuje projekt od nowa, żeby Xcode utworzył świeży profil.
cd "$(dirname "$0")" || exit 1
# Ta sama Java co w iosRelease (własna narzędzia budującego). Android Studio podaje swoją w JAVA_HOME, a otwarty stąd Xcode
# ją przejmował; po zmianie Javy duża część aplikacji budowała się od nowa.
# The same Java as iosRelease: Xcode opened from here inherited Android Studio's JAVA_HOME.
unset JAVA_HOME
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
