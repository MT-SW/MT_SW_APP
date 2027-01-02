---
title: Skjáforritið
parent: Notendahandbók
nav_order: 14
last_updated: 2026-12-27
description: Settu upp og notaðu MT_SW-skjáforritið á Linux, macOS og Windows — tengingar, jöfn virkni og flýtilyklar.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Skjáforritið

Þessi síða fjallar um uppsetningu á MT_SW-skjáforritinu, tengingu hnúts, og hvernig það er frábrugðið Android. Skjáforritið deilir kjarnakóðanum sínum með Android í gegnum Kotlin Multiplatform, svo flestir eiginleikar virka eins á Linux, macOS og Windows.

## Uppsetning

### Linux

- Sæktu `.deb`-, `.rpm`- eða `.AppImage`-pakkann af [útgáfusíðunni](https://github.com/meshtastic/Meshtastic-Android/releases). Hver kemur í x86_64- og arm64 (aarch64)-útgáfu.
- `.deb` mælir með pakkanum `fonts-noto-color-emoji`. Emoji eru teiknuð með leturgerðum kerfisins, svo á lágmarks skjáborði án litaleturs fyrir emoji, eins og Raspberry Pi OS, settu hana upp, annars birtast emoji sem reitir. Einnig er mælt með `libnotify4`, sem skjáborðstilkynningar þurfa. `.rpm` og `.AppImage` hafa engar slíkar tillögur.
- Eða settu upp af Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Eða byggðu úr frumkóða með `./kotlin run -m desktopApp`

### macOS

- Sæktu `.dmg`-pakkann af [útgáfusíðunni](https://github.com/meshtastic/Meshtastic-Android/releases). Hann er smíðaður fyrir Apple silicon eingöngu.
- Eða byggðu úr frumkóða

### Windows

- Sæktu `.msi`- eða `.exe`-uppsetningarforritið af [útgáfusíðunni](https://github.com/meshtastic/Meshtastic-Android/releases). Bæði eru x64-útgáfur.
- Eða byggðu úr frumkóða

## Tengdu hnútinn þinn

Allir þrír flutningarnir eru á flipanum **Tengjast**, eins og á Android. Veldu einn með flutningsvalinu. Sjá [Tengingar](connections) fyrir alla yfirferðina.

### USB-raðtenging (aðal)

Áreiðanlegasta tengiaðferðin á tölvu:

Tengdu hnútinn með USB, veldu **USB** í flutningsvalinu, og smelltu á raðtengi hnútsins á listanum. Listinn endurnýjast sjálfkrafa þegar tengi birtast og hverfa.

### TCP/IP

Fyrir hnúta á neti, veldu **Net** í flutningsvalinu, og gerðu síðan eitthvað af eftirfarandi:

1. Kveiktu á **Leita að netfæki** og smelltu á hnút sem leitin finnur, eða
2. Smelltu á **Bæta við tæki handvirkt…** og skrifaðu inn IP-vistfang hnútsins eða hýsilheiti og gátt (sjálfgefið: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy er stutt á tölvu um [Kable](https://github.com/JuulLabs/kable)-safnið:

1. Gakktu úr skugga um að kerfið þitt hafi Bluetooth-millistykki, og veldu **Bluetooth** í flutningsvalinu.
2. Smelltu á **Leita að Bluetooth-tækjum**, og veldu síðan hnútinn þinn af listanum.

## Jöfn virkni

| Eiginleiki | Android | Tölva | Athugasemdir |
|---------|---------|---------|-------|
| Skilaboð | ✓ | ✓ | Full jöfn virkni |
| Hnútalisti | ✓ | ✓ | Full jöfn virkni |
| Kort | ✓ | ✓ | Gagnvirkt MapLibre-kort, með grunnkorta- og yfirlagsvali og sérsniðnum kortagjöfum. Hægt er að sækja utanaðkomandi landslag (skyggingu og hæðarlínur); grunnkortapakka án nets og staðbundin `.mbtiles`-söfn er ekki hægt að sækja |
| Kortlög (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Sama lagageymsla og blað og á Android; innflutt skrár birtast á korti tölvunnar |
| Svæðisskipuleggjandi | ✓ | ✓ | Reiknar þekjumat í forritinu og bætir því við kortið sem lag, eins og á Android |
| Stillingar | ✓ | ✓ | Full jöfn virkni |
| Bluetooth (BLE) | ✓ | ✓ | Um Kable á tölvu |
| Uppfærsla fastbúnaðar | ✓ | ✓ | Uppfærsla í forritinu um USB, BLE og Wi-Fi (ESP32) virkar eins og á Android. Viðhaldsferli USB — verksmiðjueyðing og uppfærsla ræsihleðslu fyrir nRF52/RP2040 — er aðeins á Android |
| Tilkynningar | ✓ | ✓ | Tilkynningar stýrikerfisins |
| Græjur | ✓ | ✗ | Aðeins Android |
| Gervigreindaraðstoðarmaður (Chirpy) | ✓* | ✗ | Aðeins Android-útgáfa fyrir Google |
| Aðgerðir forrits (kerfis-gervigreind) | ✓† | ✗ | Aðeins Android-útgáfa fyrir Google |

*Chirpy-gervigreind krefst Android 14+ á útgáfum fyrir Google með studdum vélbúnaði.

†Aðgerðir forrits sýna aðgerðir forritsins fyrir kerfis-gervigreind Android á útgáfum fyrir Google. Sjá [Aðgerðir forrits](app-functions).

## Munur á notendaviðmóti

Skjáforritið notar sama Compose Multiplatform-notendaviðmót og aðlagað er fyrir stærri skjái og samskipti á tölvu.

### Flýtilyklar

Flýtilyklar nota **⌘** (Command) á macOS og **Ctrl** á Windows og Linux. (Super- / Windows-takkinn er ekki bundinn.)

| Flýtilykill | Aðgerð |
|----------|--------|
| **⌘/Ctrl+Q** | Hætta í forritinu |
| **⌘/Ctrl+,** | Opna Stillingar |
| **⌘/Ctrl+1** | Skipta yfir á flipann Skilaboð |
| **⌘/Ctrl+2** | Skipta yfir á flipann Hnútar |
| **⌘/Ctrl+3** | Skipta yfir á flipann Kort |
| **⌘/Ctrl+4** | Skipta yfir á flipann Tengjast |
| **⌘/Ctrl+/** | Opna Um forritið |

### Gluggi og kerfisbakki

- **Breyting á stærð glugga** — sveigjanlegt skipulag lagar sig að stærð gluggans
- **Kerfisbakki** — þegar glugganum er lokað fer forritið niður í kerfisbakkann til að halda mesh-netinu gangandi í bakgrunni, að því gefnu að smellt sé á táknið á bakkanum til að opna gluggann aftur. Á Linux þarf til þess skjáborðsumhverfi með StatusNotifierItem-bakka. Þar sem slíkur bakki er ekki til hættir forritið þegar glugganum er lokað
- **Valmynd bakka** — hægrismelltu á táknið á bakkanum fyrir **Sýna MT_SW** eða **Hætta**. Meðan hnútur er tengdur sýnir valmyndin líka nafn hans, ólesin skilaboð og rafhlöðustöðu
- **Fjöldi ólesinna** — á macOS sýnir Dock-táknið hversu mörg skilaboð eru ólesin
- **Fleiri gluggar** — **Gluggi → Opna kort í nýjum glugga** opnar kortið í eigin glugga, og **Opna í spjaldi** efst í samtali eða upplýsingum hnúts gerir það sama fyrir þann skjá
- **Festar töflur** — **Gluggi → Festa töflu** festir **Mælingar**, **Hnútarakningu** eða **Leiðarrakningu** sem lítinn glugga sem situr ofan á öðrum forritum. Hnappar efst á honum slökkva á **Alltaf efst**, lækka ógagnsæi niður í 40% og loka honum
- **Muna skipulag** — gluggar og töflur sem eru opnar þegar þú hættir koma aftur þar sem þær voru við næstu ræsingu
- **Svefn** — tölvan vakir meðan fastbúnaðaruppfærsla fer fram, og meðan leit að mesh-tækjum er keyrð með stillingu sem heldur tækinu vakandi, meðan leitarskjárinn er opinn
- **Músarsamskipti** — stöður við bendingu og venjuleg flakk á tölvu

### Tilkynningastillingar

Skjáforritið býður rofa í forritinu til að stjórna hvaða tilkynningar birtast. Finndu þá í hlutanum **Tilkynningar forritsins** á Stillingaskjánum: **Tilkynningar um bein skilaboð**, **Tilkynningar um nýja hnúta**, **Tilkynningar um lága rafhlöðu**, **Tilkynningar um viðbrögð**, **Tilkynningar um leiðarpunkta**, **Vaktari hnúta (hnútur þegir)**, **Viðvörunartilkynningar** (skilaboð með bjöllunni), **Tilkynningar tækis** og **Uppfærslutilkynningar**.

Í Windows og macOS eru tilkynningar um skilaboð flokkaðar, einn hópur fyrir hvert samtal.

## Innbyggður skjávafri

Skjáforritið hefur innbyggðan skjávafra fyrir skjöl til að skoða hjálparefni fljótt án þess að yfirgefa forritið.

![Skjávafri með efnisyfirliti](../../assets/screenshots/docs-browser_toc.png)

Vafrinn leitar í titlum síðna og leitarorðum í öllum skjölunum:

![Leit í skjávafranum](../../assets/screenshots/docs-browser_search.png)

Einstakar skjalasíður birtast með fullri framsetningu:

![Skjalasíða](../../assets/screenshots/docs-browser_page.png)

## Smíði úr frumkóða

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Kröfur:
- Ekkert þarf að setja upp fyrir JDK: `./kotlin`-umbúðirnar sækja Kotlin Toolchain og útvega sína eigin JDK
- Enginn Android SDK er nauðsynlegur fyrir smíðar sem eingöngu eru fyrir tölvu

## Þekktar takmarkanir

- Niðurhal grunnkorta án nets og staðbundin `.mbtiles`-söfn eru ekki í boði á tölvu. Landslag án nets er í boði — sjá [Kort og leiðarpunktar](map-and-waypoints).
- Innflutningur `.kml`/`.kmz`/GeoJSON-laga virkar — sjá
  [Kort og leiðarpunktar](map-and-waypoints#kortlög). Sérsniðnar kortagjafar á neti virka
  líka — sjá [Kort og leiðarpunktar](map-and-waypoints#bæta-við-þinni-eigin-flísauppsprettu)
- Viðhaldsferli USB — verksmiðjueyðing og uppfærsla ræsihleðslu fyrir nRF52/RP2040 — er aðeins á Android, og
  skjáforritið býður það ekki. Notaðu [Vefflassarann](https://flasher.meshtastic.org) í staðinn
- Sumir eiginleikar sem eru aðeins fyrir Android (græjur, sérstakar tilkynningarrásir) eru ekki í boði
- Afköst geta verið mismunandi á vélbúnaði með lágar forskriftir sem keyrir Compose Desktop. Forritið getur notað allt að 90% af vinnsluminni vélarinnar fyrir haugminni sinn (líkan aðstoðarmannsins og kortin þurfa pláss); JVM tekur aðeins það sem það notar í raun
- BLE-bindingar eru ekki studdar á tölvu (pörun virkar án bindingar)

## Ef forritið ræsist ekki

Hver ræsing skrifar nýja skrá `startup.log` í gagnamöppu MT_SW (þá sem forritið geymir gögn sín í). Hún skráir útgáfu forritsins, stýrikerfið og ræsiskrefin sem forritið náði. Ef villa stöðvar forritið nefnir skilaboð orsökina og skrána.

Hengdu `startup.log` við tilkynninguna þína á [vandamálaskránni](https://github.com/MT-SW/MT_SW_APP/issues). Afritaðu hana áður en þú ræsir forritið aftur, því næsta ræsing skrifar yfir hana.

## Tengd efni

- [Tengingar](connections) — yfirlit yfir tengiaðferðir
- [Uppfærslur fastbúnaðar](firmware) — uppfærsla í forritinu um USB, BLE og Wi-Fi virkar öll eins og á Android
- [Kort og leiðarpunktar](map-and-waypoints) — grunnkort, lög, sérsniðnar kortagjafar, og það sem kort tölvunnar gerir ekki
