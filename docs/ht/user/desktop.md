---
title: Aplikasyon òdinatè a
parent: Gid Itilizatè
nav_order: 14
last_updated: 2026-12-27
description: Enstale epi itilize aplikasyon Òdinatè MT_SW la sou Linux, macOS ak Windows — koneksyon, menm fonksyon yo, ak rakourci klavye.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Aplikasyon òdinatè a

Paj sa a kouvri enstalasyon aplikasyon òdinatè MT_SW la, konekte yon nœud, ak kijan li diferan de Android. Aplikasyon òdinatè a pataje kod debaz li ak Android nan Kotlin Multiplatform, kidonk pifò fonksyon mache menm jan sou Linux, macOS ak Windows.

## Enstalasyon

### Linux

- Telechaje pakè `.deb`, `.rpm` oswa `.AppImage` la soti nan [paj lage yo](https://github.com/meshtastic/Meshtastic-Android/releases). Chak vini nan yon vèsyon x86_64 ak yon vèsyon arm64 (aarch64).
- `.deb` la rekòmande pakè `fonts-noto-color-emoji`. Emoji yo desine ak polis sistèm nan, kidonk sou yon bi-raso minimal san polis emoji koulè, tankou Raspberry Pi OS, enstale l, sinon emoji yo parèt kòm bwat. Li rekòmande tou `libnotify4`, ke notifikasyon bi-raso yo bezwen. `.rpm` ak `.AppImage` pa gen rekòmandasyon sa yo.
- Oswa enstale soti nan Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Oswa konstwi soti nan sous kòd la ak `./kotlin run -m desktopApp`

### macOS

- Telechaje pakè `.dmg` la soti nan [paj lage yo](https://github.com/meshtastic/Meshtastic-Android/releases). Li konstwi sèlman pou Apple silicon.
- Oswa konstwi soti nan sous kòd la

### Windows

- Telechaje enstalatè `.msi` oswa `.exe` la soti nan [paj lage yo](https://github.com/meshtastic/Meshtastic-Android/releases). Tou de se vèsyon x64.
- Oswa konstwi soti nan sous kòd la

## Konekte nœud ou a

Tout twa transpò yo sou onglet **Konekte**, menm jan ak sou Android. Chwazi youn ak chwazè transpò a. Gade [Koneksyon](connections) pou gid konplè a.

### USB Seri (prensipal)

Metòd koneksyon ki pi fyab sou òdinatè a:

Konekte nœud ou a pa USB, chwazi **USB** nan chwazè transpò a, epi klike sou pò seri nœud la nan lis la. Lis la mete tèt li ajou pou kont li lè pò parèt ak disparèt.

### TCP/IP

Pou nœud ki konekte sou rezo, chwazi **Rezo** nan chwazè transpò a, epi:

1. Limen **Chèche aparèy rezo** epi klike sou yon nœud chèch la jwenn, oswa
2. Klike sou **Ajoute aparèy manyèlman…** epi antre adrès IP oswa non host nœud la ak pò a (default: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy sipòte sou òdinatè atravè bibliyotèk [Kable](https://github.com/JuulLabs/kable):

1. Asire ke sistèm ou a gen yon adaptè Bluetooth, epi chwazi **Bluetooth** nan chwazè transpò a.
2. Klike sou **Chèche aparèy Bluetooth**, epi chwazi nœud ou a nan lis la.

## Menm fonksyon yo

| Fonksyon | Android | Òdinatè | Nòt |
|---------|---------|---------|-------|
| Mesaj | ✓ | ✓ | Menm bagay konplètman |
| Lis nœud | ✓ | ✓ | Menm bagay konplètman |
| Kat | ✓ | ✓ | Kat MapLibre entèaktif, ak chwazè kat debaz ak kouch sipèpoze ak sous tuile pèsonalize. Teren san entènèt (ombraj kolin ak kontou) ka telechaje; pakè kat debaz san entènèt ak achiv lokal `.mbtiles` pa ka |
| Kouch kat (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Menm depo kouch ak fèy ke Android; fichye enpòte yo desine sou kat òdinatè a |
| Planifikatè sit | ✓ | ✓ | Kalkile estimasyon kouvèti a nan aplikasyon an epi ajoute l sou kat la kòm yon kouch, menm jan ak Android |
| Paramèt | ✓ | ✓ | Menm bagay konplètman |
| Bluetooth (BLE) | ✓ | ✓ | Pa Kable sou òdinatè |
| Mizajou firmware | ✓ | ✓ | Mizajou USB, BLE, ak Wi-Fi (ESP32) nan aplikasyon an mache menm jan ak Android. Fliyè antretyen USB la — efasman faktori nRF52/RP2040 ak mizajou bootloader — se sèlman Android |
| Notifikasyon | ✓ | ✓ | Notifikasyon OS natif |
| Widget yo | ✓ | ✗ | Sèlman Android |
| Asistan IA (Chirpy) | ✓* | ✗ | Sèlman Android vèsyon Google |
| Fonksyon aplikasyon an (IA sistèm) | ✓† | ✗ | Sèlman Android vèsyon Google |

*Chirpy AI mande Android 14+ sou vèsyon Google ak materyèl ki sipòte.

†Fonksyon aplikasyon an ekspoze aksyon aplikasyon yo bay IA sistèm Android sou vèsyon Google. Gade [Fonksyon aplikasyon an](app-functions).

## Diferans nan entèfas la

Aplikasyon òdinatè a sèvi ak menm entèfas Compose Multiplatform ak adaptasyon pou ekran pi gwo ak entèraksyon òdinatè.

### Rakourci klavye

Rakourci yo itilize **⌘** (Command) sou macOS ak **Ctrl** sou Windows ak Linux. (Bouton Super / Windows pa konsène.)

| Rakourci | Aksyon |
|----------|--------|
| **⌘/Ctrl+Q** | Fèmen aplikasyon an |
| **⌘/Ctrl+,** | Louvri Paramèt |
| **⌘/Ctrl+1** | Ale nan onglet Mesaj |
| **⌘/Ctrl+2** | Ale nan onglet Nœud yo |
| **⌘/Ctrl+3** | Ale nan onglet Kat |
| **⌘/Ctrl+4** | Ale nan onglet Konekte |
| **⌘/Ctrl+/** | Louvri Sou |

### Fenèt & Baryè sistèm

- **Chanje gwosè fenèt la** — layout responsif la adapte l a dimansyon fenèt la
- **Baryè sistèm** — fèmen fenèt la mete l sou baryè sistèm nan pou mesh la mache nan background, sou kondisyon ke ou ka klike sou ikòn baryè a pou remete fenèt la. Sou Linux sa mande yon anviwònman desktop ak yon baryè StatusNotifierItem. Kote pa gen okenn baryè konsa, fèmen fèmen aplikasyon an olye de sa
- **Meni baryè** — klik dwat sou ikòn baryè a pou **Montre MT_SW** oswa **Fèmen**. Pandan yon nœud konekte, meni an montre tou non li, mesaj ki pa li yo ak nivo batri a
- **Kont mesaj ki pa li** — sou macOS, ikòn Dock la montre konbyen mesaj ki pa li
- **Plis fenèt** — **Fenèt → Louvri kat nan nouvo fenèt** louvri kat la nan yon fenèt pa l, epi **Louvri nan panno** anwo yon konvèsasyon oswa detay yon nœud fè menm bagay pou ekran sa a
- **Tablo kole** — **Fenèt → Kole tablo** kole **Telemetri**, **Tracker nœud** oswa **Trase wout** kòm yon ti fenèt ki rete sou tèt lòt aplikasyon yo. Bouton anlè li fè **Toujou anlè** tounen, bese opasite a jiska 40%, epi fèmen li
- **Layout sonje** — fenèt ak tablo ki louvri lè ou kite yo tounen nan pozisyon yo nan pwochen demaraj la
- **Dòmi** — òdinatè a rete reveye pandan yon mizajou firmware, ak pandan yon eskanè dekouvèt mesh ki mete aparèy la reveye, pou jiskaske ekran eskanè a rete louvri
- **Entèraksyon ak sourit** — eta survòl ak navigasyon òdinatè estanda

### Preferans notifikasyon

Aplikasyon òdinatè a bay bouton pou kontwole ki notifikasyon yo montre. Jwenn yo nan seksyon **Notifikasyon aplikasyon** nan ekran Paramèt la: **Notifikasyon mesaj dirèk**, **Notifikasyon nouvo nœud**, **Notifikasyon batri ki prèske vid**, **Notifikasyon reyaksyon**, **Notifikasyon pwen wout**, **Kontwolè nœud (yon nœud silans)**, **Notifikasyon alam** (mesaj ak kloch la), **Avi nan aparèy la** ak **Notifikasyon mizajou**.

Sou Windows ak macOS notifikasyon mesaj yo gwoupe, yon gwoup pou chak konvèsasyon.

## Navigatè dokimantasyon entegre

Aplikasyon òdinatè a gen yon navigatè dokimantasyon entegre pou aksè rapid a kontni ed san ou pa kite aplikasyon an.

![Navigatè dokiman ak tab matyè](../../assets/screenshots/docs-browser_toc.png)

Navigatè a chèche tit paj ak mo kle nan tout dokimantasyon an:

![Ap chèche nan navigatè dokiman an](../../assets/screenshots/docs-browser_search.png)

Chak paj dokiman rann ak fòmatage konplè:

![Yon paj dokimantasyon](../../assets/screenshots/docs-browser_page.png)

## Konstwi soti nan sous kòd la

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Kondisyon:
- Pa gen anyen pou enstale pou JDK la: anvlòp `./kotlin` la telechaje Kotlin Toolchain epi prepare pwòp JDK li
- Pa bezwen Android SDK pou konstwiksyon ki sèlman pou òdinatè

## Limit ki konnen yo

- Telechajman pakè kat debaz san entènèt ak achiv lokal `.mbtiles` pa disponib sou òdinatè. Teren san entènèt disponib — gade [Kat ak pwen wout yo](map-and-waypoints).
- Enpòtasyon kouch `.kml`/`.kmz`/GeoJSON mache — gade
  [Kat ak pwen wout yo](map-and-waypoints#kouch-kat-la). Sous tuile rezo pèsonalize mache
  tou — gade [Kat ak pwen wout yo](map-and-waypoints#ajoute-pwòp-sous-tuile-ou)
- Fliyè antretyen USB la — efasman faktori nRF52/RP2040 ak mizajou bootloader — se sèlman Android, e
  aplikasyon òdinatè a pa ofri l. Itilize [Web Flasher](https://flasher.meshtastic.org) olye de sa
- Gen kèk fonksyon espesifik a Android (widget yo, kanal notifikasyon espesifik) ki pa disponib
- Pèfòmans ka varye sou materyèl ki gen ti resous k ap mache ak Compose Desktop. Aplikasyon an ka itilize jiska 90% RAM machin nan pou tas memwa li (modèl asistan an ak kat yo bezwen plas); JVM pran sèlman sa li reyèlman itilize
- Bonding BLE pa sipòte sou òdinatè (jimelaj mache san bonding)

## Si aplikasyon an pa kòmanse

Chak lansman ekri yon nouvo `startup.log` nan dosye done MT_SW la (dosye kote aplikasyon an kenbe done li yo). Li fè lis vèsyon aplikasyon an, sistèm eksplwatasyon an, ak etap demaraj aplikasyon an te rive. Si yon erè kanpe aplikasyon an, yon mesaj di kòz la ak fichye a.

Mete `startup.log` nan rapò ou sou [trakè pwoblèm yo](https://github.com/MT-SW/MT_SW_APP/issues). Kopye l anvan ou lanse aplikasyon an ankò, paske pwochen lansman an ranplase l.

## Tèm ki gen rapò

- [Koneksyon](connections) — aperçu metòd koneksyon yo
- [Mizajou firmware](firmware) — mizajou USB, BLE ak Wi-Fi nan aplikasyon an mache menm jan ak sou Android
- [Kat ak pwen wout yo](map-and-waypoints) — kat debaz, kouch, sous tuile pèsonalize, ak sa kat òdinatè a pa fè
