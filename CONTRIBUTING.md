# Współpraca / Contributing

[🇵🇱 Po polsku](#po-polsku) · [🇬🇧 English](#english)

---

## Po polsku

MT_SW_APP to nasza aplikacja sieci LoRa mesh (opis: [README.md](README.md)). Błędy i pomysły możesz zgłosić:

- na GitHubie: [nowe zgłoszenie](https://github.com/MT-SW/MT_SW_APP/issues/new/choose),
- w aplikacji: Ustawienia → „Zgłoś błąd lub pomysł”,
- przez nasze kanały: lokalne grupy, Discord, WhatsApp, Signal albo sieć mesh.

### Dobre zgłoszenie błędu

- krótko: co się dzieje,
- na czym: system, wersja aplikacji, model i firmware radia,
- kroki, jak to powtórzyć,
- czego się spodziewałeś, a co się stało,
- logi (Ustawienia → Zaawansowane → Panel debugowania) bez haseł, kluczy i cudzych danych. Więcej: [debugging-android.md](debugging-android.md).

### Zmiany w kodzie

1. Zrób fork i gałąź od `main`. Jedna zmiana to jeden commit, z opisem po polsku lub angielsku.
2. Zmiana ma działać na wszystkich platformach: Android, komputer, iPhone/iPad i przeglądarka.
3. Teksty w aplikacji dodawaj w `core/resources/composeResources` (co najmniej po polsku i angielsku), potem uruchom `python3 scripts/sort-strings.py`.
4. Zaktualizuj [README.md](README.md) i [CHANGELOG.md](CHANGELOG.md) (po polsku i angielsku).
5. Sprawdź styl i testy:

```bash
./kotlin do lintFormat
./kotlin check detekt
./kotlin test -p jvm -p android
```

6. Wyślij pull request i napisz, co i po co zmieniasz. Do zmian wyglądu dodaj zrzuty ekranu.

Budowanie: `./kotlin` (JDK pobiera się sam, Gradle nie jest potrzebny). Mapa kodu i zasady: [AGENTS.md](AGENTS.md).

### Licencja

Wysyłając zmiany, zgadzasz się, że będą na [licencji GPL v3 lub nowszej](LICENSE), tak jak nasz kod.

---

## English

MT_SW_APP is our LoRa mesh app (see [README.md](README.md)). You can report bugs and ideas:

- on GitHub: [new issue](https://github.com/MT-SW/MT_SW_APP/issues/new/choose),
- in the app: Settings → "Report a bug or idea",
- through our channels: local groups, Discord, WhatsApp, Signal or the mesh network.

### A good bug report

- a short summary of what happens,
- where: system, app version, radio model and firmware,
- steps to reproduce,
- what you expected and what actually happened,
- logs (Settings → Advanced → Debug Panel) without passwords, keys or other people's data. More: [debugging-android.md](debugging-android.md).

### Code changes

1. Fork the repository and branch from `main`. One change is one commit, described in Polish or English.
2. A change has to work on every platform: Android, desktop, iPhone/iPad and the browser.
3. Put app texts in `core/resources/composeResources` (at least Polish and English), then run `python3 scripts/sort-strings.py`.
4. Update [README.md](README.md) and [CHANGELOG.md](CHANGELOG.md) (Polish and English).
5. Check the style and the tests:

```bash
./kotlin do lintFormat
./kotlin check detekt
./kotlin test -p jvm -p android
```

6. Open a pull request and say what you change and why. Add screenshots for visual changes.

Building: `./kotlin` (the JDK is downloaded by itself, Gradle is not needed). Code map and rules: [AGENTS.md](AGENTS.md).

### Licence

By contributing, you agree that your contributions are licensed under the [GPL v3 or later](LICENSE), like our code.

---

## Forks and rebrands / Forki i zmiana nazwy

**PL:** Program jest na licencji GPL v3 lub nowszej: możesz go zmieniać, nazwać inaczej i rozdawać, także odpłatnie, pod tymi warunkami:

- zostaje plik [LICENSE](LICENSE) i [NOTICE](NOTICE), a do każdej wydanej wersji udostępniasz kod źródłowy,
- nie usuwasz nagłówków o prawach autorskich (także „Meshtastic LLC”) i piszesz wyraźnie, co i kiedy zmieniłeś,
- w aplikacji zostają informacje o prawach autorskich, odnośnik do kodu i ekran „Podziękowania”,
- używasz własnej nazwy, ikony, identyfikatora aplikacji i kluczy podpisu; nie przedstawiasz swojej wersji jako naszej,
- nazwa i logo Meshtastic® są znakami towarowymi Meshtastic LLC ([zasady](https://meshtastic.org/docs/legal/licensing-and-trademark/)); nie używaj ich w nazwie ani ikonie.

**EN:** The program is licensed under GPL v3 or later: you may change it, rename it and distribute it, also for money, on these conditions:

- keep [LICENSE](LICENSE) and [NOTICE](NOTICE), and publish the source code of every binary you distribute,
- keep the copyright headers (including "Meshtastic LLC") and say prominently what you changed and when,
- keep the copyright notices, the source link and the Acknowledgements screen in the app,
- use your own name, icon, application ID and signing keys; do not present your version as ours,
- the Meshtastic® name and logo are trademarks of Meshtastic LLC ([policy](https://meshtastic.org/docs/legal/licensing-and-trademark/)); do not use them in your name or icon.
