---
title: Darbalaukio programa
parent: Naudotojo vadovas
nav_order: 14
last_updated: 2026-12-27
description: Install and use the MT_SW Desktop app on Linux, macOS, and Windows — connections, feature parity, and keyboard shortcuts.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Darbalaukio programa

Šiame puslapyje aprašoma, kaip įdiegti MT_SW darbalaukio programą, prijungti mazgą ir kuo ji skiriasi nuo Android. Darbalaukio programa dalijasi savo pagrindiniu kodu su Android per Kotlin Multiplatform, todėl dauguma funkcijų veikia vienodai Linux, macOS ir Windows sistemose.

## Įdiegimas

### Linux

- Atsisiųskite `.deb`, `.rpm` arba `.AppImage` paketą iš [leidimų puslapio](https://github.com/meshtastic/Meshtastic-Android/releases). Kiekvienas pateikiamas x86_64 ir arm64 (aarch64) versijoms.
- `.deb` rekomenduoja paketą `fonts-noto-color-emoji`. Emoji piešiami sistemos šriftais, todėl minimaliame darbalaukyje be spalvoto emoji šrifto, pavyzdžiui Raspberry Pi OS, įdiekite jį, kitaip emoji rodomi kvadratėliais. Taip pat rekomenduojamas `libnotify4`, reikalingas darbalaukio pranešimams. `.rpm` ir `.AppImage` tokių rekomendacijų neturi.
- Arba įdiekite iš Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Arba sukurkite iš šaltinio naudodami `./kotlin run -m desktopApp`

### macOS

- Atsisiųskite `.dmg` paketą iš [leidimų puslapio](https://github.com/meshtastic/Meshtastic-Android/releases). Jis sukurtas tik Apple silicon procesoriams.
- Arba sukurkite iš šaltinio

### Windows

- Atsisiųskite `.msi` arba `.exe` diegimo programą iš [leidimų puslapio](https://github.com/meshtastic/Meshtastic-Android/releases). Abi yra x64 versijos.
- Arba sukurkite iš šaltinio

## Mazgo prijungimas

Visi trys ryšio būdai yra skirtuke **Prisijungti**, kaip ir Android. Pasirinkite vieną su ryšio būdo pasirinkimu. Visą eigą rasite [Ryšiai](connections) puslapyje.

### USB nuoseklusis (pagrindinis)

Patikimiausias ryšio būdas darbalaukyje:

Prijunkite mazgą USB, pasirinkite **USB** ryšio būdo pasirinkime ir spustelėkite mazgo nuoseklųjį prievadą sąraše. Sąrašas pats atsinaujina, kai prievadai atsiranda ir dingsta.

### TCP/IP

Tinklu prijungtiems mazgams pasirinkite **Tinklas** ryšio būdo pasirinkime, tada arba:

1. Įjunkite **Ieškoti tinklo įrenginių** ir spustelėkite mazgą, kurį randa paieška, arba
2. Spustelėkite **Pridėti įrenginį rankiniu būdu…** ir įveskite mazgo IP adresą arba vardą ir prievadą (numatytasis: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy darbalaukyje palaikoma per [Kable](https://github.com/JuulLabs/kable) biblioteką:

1. Įsitikinkite, kad sistemoje yra Bluetooth adapteris, ir ryšio būdo pasirinkime pasirinkite **Bluetooth**.
2. Spustelėkite **Ieškoti Bluetooth įrenginių**, tada pasirinkite savo mazgą sąraše.

## Funkcijų atitiktis

| Funkcija | Android | Darbalaukis | Pastabos |
|----------|---------|-------------|----------|
| Žinutės | ✓ | ✓ | Pilna atitiktis |
| Mazgų sąrašas | ✓ | ✓ | Pilna atitiktis |
| Žemėlapis | ✓ | ✓ | Interaktyvus MapLibre žemėlapis su bazinio žemėlapio ir perdangos pasirinkimu bei savais plytelių šaltiniais. Galima atsisiųsti neprisijungus veikiantį reljefą (šešėliavimą ir horizontales), bet neprisijungus veikiančių bazinių žemėlapių paketų ir vietinių `.mbtiles` archyvų – ne |
| Žemėlapio sluoksniai (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Tas pats sluoksnių saugykla ir lapas kaip Android; importuoti failai rodomi darbalaukio žemėlapyje |
| Vietos planuotojas | ✓ | ✓ | Programoje apskaičiuoja padengimo įvertį ir prideda jį prie žemėlapio kaip sluoksnį, kaip Android |
| Nustatymai | ✓ | ✓ | Pilna atitiktis |
| Bluetooth (BLE) | ✓ | ✓ | Per Kable darbalaukyje |
| Programinės įrangos atnaujinimas | ✓ | ✓ | Programoje veikiantis USB, BLE ir Wi-Fi (ESP32) atnaujinimas veikia taip pat kaip Android. USB priežiūros eiga – nRF52/RP2040 gamyklinis trynimas ir įkrovos programos atnaujinimas – tik Android |
| Pranešimai | ✓ | ✓ | Vietiniai OS pranešimai |
| Valdikliai | ✓ | ✗ | Tik Android |
| DI asistentas (Chirpy) | ✓* | ✗ | Tik Android su Google variantu |
| Programos funkcijos (sistemos DI) | ✓† | ✗ | Tik Android su Google variantu |

*Chirpy DI reikalauja Android 14+ Google varianto versijose su palaikoma technine įranga.

†Programos funkcijos atveria programos veiksmus Android sistemos DI Google varianto versijose. Žr. [Programos funkcijos](app-functions).

## Sąsajos skirtumai

Darbalaukio programa naudoja tą pačią Compose Multiplatform sąsają, pritaikytą didesniems ekranams ir darbalaukio valdymui.

### Klaviatūros spartieji klavišai

Spartieji klavišai naudoja **⌘** (Command) macOS sistemoje ir **Ctrl** Windows bei Linux sistemose. (Super / Windows klavišas nepriskirtas.)

| Sparčiasis klavišas | Veiksmas |
|---------------------|----------|
| **⌘/Ctrl+Q** | Išeiti iš programos |
| **⌘/Ctrl+,** | Atverti Nustatymus |
| **⌘/Ctrl+1** | Perjungti į skirtuką Žinutės |
| **⌘/Ctrl+2** | Perjungti į skirtuką Mazgai |
| **⌘/Ctrl+3** | Perjungti į skirtuką Žemėlapis |
| **⌘/Ctrl+4** | Perjungti į skirtuką Prisijungti |
| **⌘/Ctrl+/** | Atverti Apie |

### Langas ir sistemos sritis

- **Lango keitimo dydis** – prisitaikantis išdėstymas keičiasi pagal lango matmenis
- **Sistemos sritis** – uždarius langą jis sumažinamas į sistemos sritį, kad mesh veiktų fone, jei sistemos srities piktogramą galima spustelėti ir langą atverti vėl. Linux sistemoje tam reikia darbalaukio aplinkos su StatusNotifierItem sritimi. Kur tokios srities nėra, uždarius programa išsijungia
- **Srities meniu** – dešiniuoju pelės klavišu spustelėkite srities piktogramą, kad pamatytumėte **Rodyti MT_SW** arba **Išeiti**. Kai mazgas prijungtas, meniu rodo ir jo pavadinimą, neskaitytas žinutes bei baterijos lygį
- **Neskaitytų skaičius** – macOS sistemoje Dock piktograma rodo, kiek žinučių neskaityta
- **Daugiau langų** – **Langas → Atverti žemėlapį naujame lange** atveria žemėlapį atskirame lange, o **Atverti skydelyje** viršuje esančiame pokalbyje ar mazgo duomenyse daro tą patį tam ekranui
- **Prisegtos lentos** – **Langas → Prisegti lentą** prisega **Telemetriją**, **Mazgų sekiklį** arba **Maršruto žymėjimą** kaip mažą langą, kuris lieka virš kitų programų. Mygtukai viršuje išjungia **Visada viršuje**, sumažina nepermatomumą iki 40 % ir uždaro jį
- **Įsimenamas išdėstymas** – langai ir lentos, atvirieji išeinant iš programos, kitą kartą paleidžiant atsiranda ten, kur buvo
- **Miegas** – kompiuteris nesumiega programinės įrangos atnaujinimo metu ir mesh įrenginių paieškos metu, jei nustatyta palaikyti įrenginio budėjimą, tol, kol paieškos ekranas atviras
- **Pelės sąveika** – žymeklio būsenos ir įprasta darbalaukio navigacija

### Pranešimų nuostatos

Darbalaukio programoje yra programos jungikliai, kuriais valdoma, kurie pranešimai rodomi. Juos rasite Nustatymų ekrano skyriuje **Programos pranešimai**: **Tiesioginių žinučių pranešimai**, **Naujų mazgų pranešimai**, **Mažo akumuliatoriaus pranešimai**, **Reakcijų pranešimai**, **Žymių pranešimai**, **Mazgo stebėjimas (mazgas tyli)**, **Signalo pranešimai** (žinutės su varpeliu), **Pranešimai iš įrenginio** ir **Atnaujinimų pranešimai**.

„Windows“ ir „macOS“ sistemose pranešimai apie žinutes sugrupuoti pagal pokalbius.

## Įtaisyta dokumentacijos naršyklė

Darbalaukio programoje yra įtaisyta dokumentacijos naršyklė, kad pagalbos turinys būtų greitai pasiekiamas neišeinant iš programos.

![Dokumentacijos naršyklė su turinio rodiniu](../../assets/screenshots/docs-browser_toc.png)

Naršyklė ieško puslapių pavadinimų ir raktinių žodžių visoje dokumentacijoje:

![Paieška dokumentacijos naršyklėje](../../assets/screenshots/docs-browser_search.png)

Atskiri dokumentacijos puslapiai rodomi su visu formatavimu:

![Dokumentacijos puslapis](../../assets/screenshots/docs-browser_page.png)

## Kūrimas iš šaltinio

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Reikalavimai:
- JDK diegti nereikia: `./kotlin` apvalkalas atsisiunčia Kotlin Toolchain ir pats paruošia savo JDK
- Darbalaukio versijoms skirtam kūrimui Android SDK nereikia

## Žinomi apribojimai

- Atsisiunčiami neprisijungus veikiantys bazinių žemėlapių paketai ir vietiniai `.mbtiles` archyvai darbalaukyje neprieinami. Neprisijungus veikiantis reljefas prieinamas – žr. [Žemėlapis ir žymės](map-and-waypoints).
- `.kml`/`.kmz`/GeoJSON sluoksnių importas veikia – žr.
  [Žemėlapis ir žymės](map-and-waypoints#žemėlapio-sluoksniai). Veikia ir savi tinklo plytelių šaltiniai –
  žr. [Žemėlapis ir žymės](map-and-waypoints#savo-plytelių-šaltinio-pridėjimas)
- USB priežiūros eiga – nRF52/RP2040 gamyklinis trynimas ir įkrovos programos atnaujinimas – tik Android, o darbalaukio programa jos nesiūlo.
  Vietoj jos naudokite [Web Flasher](https://flasher.meshtastic.org) (žiniatinklio įrašymo įrankį)
- Kai kurios tik Android funkcijos (valdikliai, konkretūs pranešimų kanalai) nepasiekiamos
- Našumas gali skirtis silpnesnės įrangos kompiuteriuose, kuriuose veikia Compose Desktop. Programa gali naudoti iki 90 % kompiuterio RAM atminties krūvai (asistento modeliui ir žemėlapiams reikia vietos); JVM paima tik tiek, kiek iš tikrųjų naudoja
- BLE susiejimas (bonding) darbalaukyje nepalaikomas (susiejimas veikia be jo)

## Jei programa nesipaleidžia

Kiekvieno paleidimo metu MT_SW duomenų aplanke (kuriame programa laiko savo duomenis) įrašomas naujas `startup.log`. Jame nurodoma programos versija, operacinė sistema ir paleidimo etapai, iki kurių programa nusigavo. Jei klaida sustabdo programą, pranešime nurodoma priežastis ir failas.

Pridėkite `startup.log` prie pranešimo [klaidų sekimo sistemoje](https://github.com/MT-SW/MT_SW_APP/issues). Nukopijuokite jį prieš paleisdami programą dar kartą, nes kitas paleidimas jį pakeis.

## Susijusios temos

- [Ryšiai](connections) – ryšio būdų apžvalga
- [Programinės įrangos atnaujinimai](firmware) – programoje veikiantys USB, BLE ir Wi-Fi atnaujinimai veikia taip pat kaip Android
- [Žemėlapis ir žymės](map-and-waypoints) – bazinai žemėlapiai, sluoksniai, savi plytelių šaltiniai ir ko darbalaukio žemėlapis nedaro
