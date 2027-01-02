---
title: Aplicació d'escriptori
parent: Guia d'usuari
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

# Aplicació d'escriptori

Aquesta pàgina explica com instal·lar l'aplicació d'escriptori de MT_SW, com connectar un node, i en què es diferencia d'Android. L'aplicació d'escriptori comparteix el seu codi base amb Android mitjançant Kotlin Multiplatform, així que la majoria de funcions funcionen igual a Linux, macOS i Windows.

## Instal·lació

### Linux

- Descarregueu el paquet `.deb`, `.rpm` o `.AppImage` de la [pàgina de publicacions](https://github.com/meshtastic/Meshtastic-Android/releases). Cadascun arriba en una versió x86_64 i una versió arm64 (aarch64).
- El `.deb` recomana el paquet `fonts-noto-color-emoji`. Els emojis es dibuixen amb les tipografies del sistema, així que en un escriptori mínim sense tipografia d’emojis en color, com Raspberry Pi OS, instal·leu-la o els emojis es veuran com a caixes. També recomana `libnotify4`, que necessiten les notificacions d’escriptori. El `.rpm` i el `.AppImage` no porten aquestes recomanacions.
- O instal·leu-la des de Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- O compileu-la des del codi font amb `./kotlin run -m desktopApp`

### macOS

- Descarregueu el paquet `.dmg` de la [pàgina de publicacions](https://github.com/meshtastic/Meshtastic-Android/releases). Està compilat només per a Apple silicon.
- O compileu-la des del codi font

### Windows

- Descarregueu l'instal·lador `.msi` o `.exe` de la [pàgina de publicacions](https://github.com/meshtastic/Meshtastic-Android/releases). Tots dos són versions x64.
- O compileu-la des del codi font

## Connectar el vostre node

Els tres transports són a la pestanya **Connecta**, igual que a Android. Trieu-ne un amb el selector de transport. Vegeu [Connexions](connections) per a la guia completa.

### Sèrie USB (principal)

El mètode de connexió més fiable a l'ordinador:

Connecteu el vostre node per USB, seleccioneu **USB** al selector de transport, i feu clic al port sèrie del node a la llista. La llista s'actualitza sola quan els ports apareixen i desapareixen.

### TCP/IP

Per als nodes connectats a la xarxa, seleccioneu **Xarxa** al selector de transport, i després:

1. Activeu **Cerca dispositius de xarxa** i feu clic a un node que trobi la cerca, o
2. Feu clic a **Afegeix el dispositiu manualment…** i introduïu l'adreça IP o el nom d'equip i el port del node (per defecte: `4403`).

### Bluetooth (BLE)

La Bluetooth Low Energy és compatible a l'ordinador mitjançant la biblioteca [Kable](https://github.com/JuulLabs/kable):

1. Assegureu-vos que el vostre sistema té un adaptador Bluetooth, i seleccioneu **Bluetooth** al selector de transport.
2. Feu clic a **Cerca dispositius Bluetooth**, i després seleccioneu el vostre node de la llista.

## Paritat de funcions

| Funció | Android | Escriptori | Notes |
|---------|---------|---------|-------|
| Missatges | ✓ | ✓ | Paritat completa |
| Llista de nodes | ✓ | ✓ | Paritat completa |
| Mapa | ✓ | ✓ | Mapa interactiu de MapLibre, amb selectors de mapa base i de superposicions i fonts de rajoles pròpies. Es pot descarregar el terreny sense connexió (ombrejat i contorns); els paquets de mapa base sense connexió i els arxius `.mbtiles` locals no |
| Capes del mapa (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | El mateix emmagatzematge de capes i el mateix full que a Android; els fitxers importats es dibuixen al mapa de l'ordinador |
| Planificador d'emplaçaments | ✓ | ✓ | Calcula l'estimació de cobertura a l'aplicació i l'afegeix al mapa com a capa, igual que a Android |
| Configuració | ✓ | ✓ | Paritat completa |
| Bluetooth (BLE) | ✓ | ✓ | Mitjançant Kable a l'ordinador |
| Actualització del firmware | ✓ | ✓ | L'actualització per USB, BLE i Wi-Fi (ESP32) de l'aplicació funciona igual que a Android. El flux de manteniment per USB — esborrat de fàbrica i actualització del carregador d'arrencada de nRF52/RP2040 — només és a Android |
| Notificacions | ✓ | ✓ | Notificacions natives del sistema |
| Ginys | ✓ | ✗ | Només Android |
| Assistent d'IA (Chirpy) | ✓* | ✗ | Només Android, versió de Google |
| Funcions de l'aplicació (IA del sistema) | ✓† | ✗ | Només Android, versió de Google |

*Chirpy IA necessita Android 14+ en les versions de Google amb maquinari compatible.

†Les funcions de l'aplicació exposen accions de l'aplicació a la IA del sistema Android en les versions de Google. Vegeu [Funcions de l'aplicació](app-functions).

## Diferències de la interfície

L'aplicació d'escriptori fa servir la mateixa interfície de Compose Multiplatform que Android, amb adaptacions per a pantalles més grans i la interacció de l'ordinador.

### Dreceres de teclat

Les dreceres fan servir **⌘** (Command) a macOS i **Ctrl** a Windows i Linux. (La tecla Super / Windows no té cap funció assignada.)

| Drecera | Acció |
|----------|--------|
| **⌘/Ctrl+Q** | Surt de l'aplicació |
| **⌘/Ctrl+,** | Obre la Configuració |
| **⌘/Ctrl+1** | Canvia a la pestanya Missatges |
| **⌘/Ctrl+2** | Canvia a la pestanya Nodes |
| **⌘/Ctrl+3** | Canvia a la pestanya Mapa |
| **⌘/Ctrl+4** | Canvia a la pestanya Connecta |
| **⌘/Ctrl+/** | Obre la informació de l'aplicació |

### Finestra i safata del sistema

- **Canvi de mida de la finestra** — el disseny adaptable s'ajusta a les dimensions de la finestra
- **Safata del sistema** — tancar la finestra la minimitza a la safata del sistema per al funcionament de la malla en segon pla, sempre que es pugui fer clic a la icona de la safata per tornar a obrir la finestra. A Linux això necessita un escriptori amb una safata StatusNotifierItem. Quan no hi ha aquesta safata, tancar la finestra surt de l'aplicació
- **Menú de la safata** — feu clic dret a la icona de la safata per a **Mostra MT_SW** o **Surt**. Mentre un node està connectat, el menú també mostra el seu nom, els missatges no llegits i el nivell de la bateria
- **Recompte de no llegits** — a macOS, la icona del Dock mostra quants missatges no s'han llegit
- **Més finestres** — **Finestra → Obre el mapa en una finestra nova** obre el mapa en una finestra pròpia, i **Obre en un panell** a la part superior d'una conversa o dels detalls d'un node fa el mateix per a aquella pantalla
- **Taulers fixats** — **Finestra → Fixa un tauler** fixa **Telemetria**, **Seguidor de nodes** o **Ruta de traceroute** com una finestra petita que es queda per sobre d'altres aplicacions. Els botons de la seva part superior desactiven **Sempre per sobre**, baixen l'opacitat fins al 40 % i la tanquen
- **Disposició recordada** — les finestres i els taulers que estan oberts quan sortiu tornen a aparèixer on eren a la propera obertura
- **Repòs** — l'ordinador es manté despert durant una actualització del firmware, i durant una cerca de descobriment de la malla configurada per mantenir el dispositiu despert, mentre la pantalla de la cerca estigui oberta
- **Interacció amb el ratolí** — estats en passar-hi per sobre i la navegació estàndard de l'escriptori

### Preferències de notificacions

L'aplicació d'escriptori ofereix interruptors dins de l'aplicació per controlar quines notificacions es mostren. Els trobareu a la secció **Notificacions de l'aplicació** de la pantalla de Configuració: **Notificacions de missatges directes**, **Notificacions de nodes nous**, **Notificacions de bateria baixa**, **Notificacions de reaccions**, **Notificacions de punts de ruta**, **Vigilant de nodes (un node està en silenci)**, **Notificacions d'alarma** (missatges amb la campana), **Avisos del dispositiu de ràdio** i **Notificacions d'actualització**.

Al Windows i al macOS les notificacions de missatges s’agrupen, un grup per conversa.

## Navegador de documentació integrat

L'aplicació d'escriptori inclou un navegador de documentació integrat per accedir ràpidament a l'ajuda sense sortir de l'aplicació.

![Navegador de documentació amb l'índex](../../assets/screenshots/docs-browser_toc.png)

El navegador cerca als títols de pàgina i les paraules clau de tota la documentació:

![Cerca al navegador de documentació](../../assets/screenshots/docs-browser_search.png)

Les pàgines de documentació es mostren amb el format complet:

![Una pàgina de documentació](../../assets/screenshots/docs-browser_page.png)

## Compilar des del codi font

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Requisits:
- No cal instal·lar res per al JDK: l'embolcall `./kotlin` descarrega el Kotlin Toolchain i proveeix el seu propi JDK
- No cal el SDK d'Android per a les compilacions només d'escriptori

## Limitacions conegudes

- Les descàrregues de mapa base sense connexió i els arxius `.mbtiles` locals no estan disponibles a l'escriptori. El terreny sense connexió sí — vegeu [Mapa i punts de ruta](map-and-waypoints).
- La importació de `.kml`/`.kmz`/GeoJSON funciona — vegeu
  [Mapa i punts de ruta](map-and-waypoints#capes-del-mapa). Les fonts de rajoles de xarxa pròpies també funcionen —
  vegeu [Mapa i punts de ruta](map-and-waypoints#afegir-la-vostra-pròpia-font-de-rajoles)
- El flux de manteniment per USB — esborrat de fàbrica i actualització del carregador d'arrencada de nRF52/RP2040 — és només d'Android, i l'aplicació d'escriptori no l'ofereix. Useu el [Flasher web](https://flasher.meshtastic.org) en lloc seu
- Algunes funcions específiques d'Android (ginys, canals de notificació concrets) no estan disponibles
- El rendiment pot variar en maquinari de baixes prestacions que executi Compose Desktop. L'aplicació pot fer servir fins al 90 % de la RAM de la màquina per a la seva memòria dinàmica (el model de l'assistent i els mapes necessiten espai); la JVM només agafa el que realment fa servir
- El vincle BLE no és compatible a l'escriptori (la vinculació funciona sense vincle)

## Si l’aplicació no s’inicia

Cada inici escriu un `startup.log` nou a la carpeta de dades de MT_SW (la que l’aplicació fa servir per guardar les seves dades). Enumera la versió de l’aplicació, el sistema operatiu i els passos d’inici que ha assolit l’aplicació. Si un error atura l’aplicació, un missatge n’indica la causa i el fitxer.

Adjunteu `startup.log` a l’informe que feu al [registre de problemes](https://github.com/MT-SW/MT_SW_APP/issues). Copieu-lo abans d’iniciar l’aplicació de nou, perquè el següent inici el substituirà.

## Temes relacionats

- [Connexions](connections) — visió general dels mètodes de connexió
- [Actualitzacions del firmware](firmware) — l'actualització per USB, BLE i Wi-Fi de l'aplicació funciona igual que a Android
- [Mapa i punts de ruta](map-and-waypoints) — mapes base, capes, fonts de rajoles pròpies i allò que el mapa de l'escriptori no fa
