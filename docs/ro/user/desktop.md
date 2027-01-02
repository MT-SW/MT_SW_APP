---
title: Aplicația pentru desktop
parent: Ghidul utilizatorului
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

# Aplicația pentru desktop

Această pagină acoperă instalarea aplicației MT_SW pentru desktop, conectarea unui nod și diferențele față de Android. Aplicația pentru desktop își împarte baza de cod cu Android prin Kotlin Multiplatform, deci majoritatea funcțiilor merg identic pe Linux, macOS și Windows.

## Instalarea

### Linux

- Descărcați pachetul `.deb`, `.rpm` sau `.AppImage` de pe [pagina cu versiuni](https://github.com/meshtastic/Meshtastic-Android/releases). Fiecare vine în versiune x86_64 și arm64 (aarch64).
- Pachetul `.deb` recomandă pachetul `fonts-noto-color-emoji`. Emoji-urile se desenează cu fonturile sistemului, deci pe un desktop minimal fără font emoji color, cum este Raspberry Pi OS, instalați-l, altfel emoji-urile apar ca pătrățele. Recomandă și `libnotify4`, necesar notificărilor de pe desktop. `.rpm` și `.AppImage` nu au aceste recomandări.
- Sau instalați din Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Sau compilați din sursă folosind `./kotlin run -m desktopApp`

### macOS

- Descărcați pachetul `.dmg` de pe [pagina cu versiuni](https://github.com/meshtastic/Meshtastic-Android/releases). Este compilat doar pentru Apple silicon.
- Sau compilați din sursă

### Windows

- Descărcați programul de instalare `.msi` sau `.exe` de pe [pagina cu versiuni](https://github.com/meshtastic/Meshtastic-Android/releases). Ambele sunt versiuni x64.
- Sau compilați din sursă

## Conectarea nodului

Toate cele trei tipuri de transport se află pe fila **Conectare**, la fel ca pe Android. Alegeți unul cu selectorul de transport. Pentru explicația completă, vezi [Conexiuni](connections).

### USB serial (principal)

Cea mai sigură metodă de conectare pe desktop:

Conectați nodul prin USB, selectați **USB** în selectorul de transport și faceți clic pe portul serial al nodului din listă. Lista se reîmprospătează singură când porturile apar și dispar.

### TCP/IP

Pentru nodurile conectate la rețea, selectați **Rețea** în selectorul de transport, apoi:

1. Porniți **Caută dispozitive din rețea** și faceți clic pe nodul găsit de căutare, sau
2. Faceți clic pe **Adaugă manual un dispozitiv…** și introduceți adresa IP sau numele gazdei și portul nodului (implicit: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy este acceptat pe desktop prin biblioteca [Kable](https://github.com/JuulLabs/kable):

1. Asigurați-vă că sistemul are un adaptor Bluetooth și selectați **Bluetooth** în selectorul de transport.
2. Faceți clic pe **Caută dispozitive Bluetooth**, apoi selectați nodul din listă.

## Paritatea funcțiilor

| Funcție | Android | Desktop | Observații |
|---------|---------|---------|-------|
| Mesagerie | ✓ | ✓ | Paritate completă |
| Lista nodurilor | ✓ | ✓ | Paritate completă |
| Harta | ✓ | ✓ | Hartă MapLibre interactivă, cu selectoare pentru harta de bază și straturi, plus surse de dale personalizate. Terenul offline (umbrire și curbe de nivel) poate fi descărcat; pachetele offline pentru harta de bază și arhivele locale `.mbtiles` nu pot |
| Straturi de hartă (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Același depozit de straturi și același panou ca pe Android; fișierele importate se desenează pe harta desktop |
| Planificatorul de site-uri | ✓ | ✓ | Calculează estimarea acoperirii în aplicație și o adaugă pe hartă ca strat, ca pe Android |
| Setări | ✓ | ✓ | Paritate completă |
| Bluetooth (BLE) | ✓ | ✓ | Prin Kable pe desktop |
| Actualizare firmware | ✓ | ✓ | Actualizarea din aplicație prin USB, BLE și Wi-Fi (ESP32) funcționează ca pe Android. Procedura de întreținere prin USB — ștergerea din fabrică și actualizarea bootloader-ului pentru nRF52/RP2040 — este doar pe Android |
| Notificări | ✓ | ✓ | Notificări native ale sistemului de operare |
| Widget-uri | ✓ | ✗ | Doar Android |
| Asistent AI (Chirpy) | ✓* | ✗ | Doar Android, compilația Google |
| Funcții ale aplicației (AI-ul sistemului) | ✓† | ✗ | Doar Android, compilația Google |

*Chirpy AI cere Android 14+ pe compilațiile Google, pe hardware compatibil.

†Funcțiile aplicației expun acțiunile aplicației către AI-ul sistemului Android, pe compilațiile Google. Vezi [Funcțiile aplicației](app-functions).

## Diferențele de interfață

Aplicația pentru desktop folosește aceeași interfață Compose Multiplatform, cu adaptări pentru ecrane mari și pentru interacțiunea cu desktopul.

### Scurtături de la tastatură

Scurtăturile folosesc **⌘** (Command) pe macOS și **Ctrl** pe Windows și Linux. (Tasta Super / Windows nu este atribuită.)

| Scurtătură | Acțiune |
|----------|--------|
| **⌘/Ctrl+Q** | Închide aplicația |
| **⌘/Ctrl+,** | Deschide Setările |
| **⌘/Ctrl+1** | Trece la fila Mesaje |
| **⌘/Ctrl+2** | Trece la fila Noduri |
| **⌘/Ctrl+3** | Trece la fila Hartă |
| **⌘/Ctrl+4** | Trece la fila Conectare |
| **⌘/Ctrl+/** | Deschide Despre |

### Fereastra și bara de sistem

- **Redimensionarea ferestrei** — aspectul adaptiv se ajustează la dimensiunile ferestrei
- **Bara de sistem** — închiderea ferestrei o micșorează în bara de sistem, pentru funcționarea mesh în fundal, cu condiția ca pictograma din bară să poată fi apăsată ca să readucă fereastra. Pe Linux este nevoie de un mediu desktop cu tavă StatusNotifierItem. Unde nu există o astfel de tavă, închiderea oprește aplicația
- **Meniul din bara de sistem** — faceți clic dreapta pe pictograma din bară pentru **Arată MT_SW** sau **Închide**. Cât timp un nod este conectat, meniul arată și numele său, mesajele necitite și nivelul bateriei
- **Numărul necitite** — pe macOS, pictograma din Dock arată câte mesaje nu au fost citite
- **Ferestre suplimentare** — **Fereastră → Deschide harta într-o fereastră nouă** deschide harta într-o fereastră proprie, iar **Deschide în panou**, din partea de sus a unei conversații sau a detaliilor unui nod, face același lucru pentru acel ecran
- **Panouri fixate** — **Fereastră → Fixează panoul** fixează **Telemetrie**, **Urmăritorul nodurilor** sau **Traseu** ca o fereastră mică, deasupra celorlalte aplicații. Butoanele din partea de sus îi dezactivează **Mereu deasupra**, coboară opacitatea până la 40% și o închid
- **Aspectul reținut** — ferestrele și panourile deschise când închideți aplicația revin la locul lor la următoarea pornire
- **Somnul** — calculatorul rămâne treaz în timpul actualizării firmware-ului și în timpul unei căutări de descoperire în mesh, dacă aceasta este setată să țină dispozitivul treaz, cât timp ecranul căutării rămâne deschis
- **Interacțiunea cu mouse-ul** — stările de plutire și navigarea standard de desktop

### Preferințele de notificare

Aplicația pentru desktop are comutatoare în aplicație pentru a controla ce notificări se afișează. Le găsiți în secțiunea **Notificările aplicației** din ecranul Setări: **Notificări pentru mesajele directe**, **Notificări pentru noduri noi**, **Notificări pentru bateria slabă**, **Notificări pentru reacții**, **Notificări pentru waypoint-uri**, **Monitorizarea nodului (un nod tace)**, **Notificări de alarmă** (mesajele cu clopoțel), **Anunțuri de la dispozitiv** și **Notificări de actualizare**.

Pe Windows și macOS notificările de mesaje sunt grupate, câte un grup pentru fiecare conversație.

## Browserul documentației încorporat

Aplicația pentru desktop include un browser de documentație, pentru acces rapid la ajutor fără să părăsiți aplicația.

![Browserul documentației cu cuprinsul](../../assets/screenshots/docs-browser_toc.png)

Browserul caută în titlurile și cuvintele-cheie ale tuturor paginilor:

![Căutarea în browserul documentației](../../assets/screenshots/docs-browser_search.png)

Paginile de documentație se afișează cu toată formatarea:

![O pagină de documentație](../../assets/screenshots/docs-browser_page.png)

## Compilarea din sursă

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Cerințe:
- Nu trebuie instalat nimic pentru JDK: wrapper-ul `./kotlin` descarcă Kotlin Toolchain și își pregătește propriul JDK
- Nu este nevoie de Android SDK pentru compilările doar pentru desktop

## Limitări cunoscute

- Descărcările pachetelor offline pentru harta de bază și arhivele locale `.mbtiles` nu sunt disponibile pe desktop. Terenul offline este disponibil — vezi [Hartă și waypoint-uri](map-and-waypoints).
- Importul straturilor `.kml`/`.kmz`/GeoJSON funcționează — vezi [Hartă și waypoint-uri](map-and-waypoints#straturile-hărții). Sursele personalizate de dale de rețea funcționează și ele — vezi [Hartă și waypoint-uri](map-and-waypoints#adăugarea-propriei-surse-de-dale)
- Procedura de întreținere prin USB — ștergerea din fabrică și actualizarea bootloader-ului pentru nRF52/RP2040 — este doar pentru Android, iar aplicația pentru desktop nu o oferă. Folosiți în schimb [Web Flasher](https://flasher.meshtastic.org)
- Unele funcții specifice Android (widget-uri, anumite canale de notificare) nu sunt disponibile
- Performanța poate varia pe hardware slab, cu Compose Desktop. Aplicația poate folosi până la 90% din memoria RAM a mașinii pentru heap (modelul asistentului și hărțile au nevoie de spațiu); JVM ia doar ce folosește efectiv
- Asocierea BLE nu este acceptată pe desktop (asocierea funcționează fără asociere permanentă)

## Dacă aplicația nu pornește

La fiecare pornire se scrie un nou `startup.log` în dosarul de date MT_SW (cel în care aplicația își păstrează datele). Conține versiunea aplicației, sistemul de operare și pașii de pornire atinși de aplicație. Dacă o eroare oprește aplicația, un mesaj indică motivul și fișierul.

Atașați `startup.log` la raportul dvs. de pe [sistemul de urmărire a problemelor](https://github.com/MT-SW/MT_SW_APP/issues). Copiați-l înainte de a porni din nou aplicația, pentru că următoarea pornire îl înlocuiește.

## Teme conexe

- [Conexiuni](connections) — prezentarea metodelor de conectare
- [Actualizări firmware](firmware) — actualizarea prin USB, BLE și Wi-Fi din aplicație funcționează la fel ca pe Android
- [Hartă și waypoint-uri](map-and-waypoints) — hărțile de bază, straturile, sursele personalizate de dale și ce nu face harta desktop
