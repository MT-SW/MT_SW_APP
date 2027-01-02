---
title: Desktop-App
parent: Benutzerhandbuch
nav_order: 14
last_updated: 2026-12-27
description: Installation und Nutzung der MT_SW-Desktop-App unter Linux, macOS und Windows – Verbindungen, Funktionsgleichheit und Tastenkürzel.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Desktop-App

Diese Seite beschreibt, wie du die MT_SW-Desktop-App installierst, einen Knoten verbindest und wie sie sich von Android unterscheidet. Die Desktop-App teilt ihre Kernbasis mit Android über Kotlin Multiplatform. Deshalb funktionieren die meisten Funktionen unter Linux, macOS und Windows gleich.

## Installation

### Linux

- Lade das Paket `.deb`, `.rpm` oder `.AppImage` von der [Seite der Veröffentlichungen](https://github.com/meshtastic/Meshtastic-Android/releases) herunter. Jedes gibt es als x86_64- und als arm64-(aarch64-)Build.
- Die `.deb`-Datei empfiehlt das Paket `fonts-noto-color-emoji`. Emojis werden mit den Systemschriften gezeichnet, deshalb installiere es auf einem minimalen Desktop ohne farbige Emoji-Schrift, wie Raspberry Pi OS, sonst werden Emojis als Kästchen angezeigt. Außerdem empfiehlt sie `libnotify4`, das Desktop-Benachrichtigungen brauchen. Die `.rpm`- und `.AppImage`-Dateien enthalten diese Empfehlungen nicht.
- Oder installiere es von Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Oder baue es aus dem Quellcode mit `./kotlin run -m desktopApp`

### macOS

- Lade das `.dmg`-Paket von der [Seite der Veröffentlichungen](https://github.com/meshtastic/Meshtastic-Android/releases) herunter. Es ist nur für Apple-Silicon-Macs gebaut.
- Oder baue es aus dem Quellcode

### Windows

- Lade den `.msi`- oder `.exe`-Installer von der [Seite der Veröffentlichungen](https://github.com/meshtastic/Meshtastic-Android/releases) herunter. Beide sind x64-Builds.
- Oder baue es aus dem Quellcode

## Knoten verbinden

Alle drei Übertragungswege liegen auf dem Reiter **Verbinden**, genau wie unter Android. Wähle einen mit dem Übertragungsauswahlfeld. Die vollständige Anleitung findest du unter [Verbindungen](connections).

### USB-Seriell (primär)

Die zuverlässigste Verbindungsart am Desktop:

Verbinde deinen Knoten per USB, wähle **USB** im Übertragungsauswahlfeld und klicke in der Liste auf den seriellen Anschluss des Knotens. Die Liste aktualisiert sich selbst, sobald Anschlüsse erscheinen oder verschwinden.

### TCP/IP

Für Knoten, die über das Netzwerk verbunden sind: Wähle **Netzwerk** im Übertragungsauswahlfeld und dann entweder:

1. Aktiviere **Netzwerkgeräte suchen** und klicke auf einen Knoten, den die Suche findet, oder
2. klicke auf **Gerät manuell hinzufügen…** und gib die IP-Adresse oder den Hostnamen und den Port des Knotens ein (Standard: `4403`).

### Bluetooth (BLE)

Bluetooth Low Energy wird am Desktop über die Bibliothek [Kable](https://github.com/JuulLabs/kable) unterstützt:

1. Stelle sicher, dass dein System einen Bluetooth-Adapter hat, und wähle **Bluetooth** im Übertragungsauswahlfeld.
2. Klicke auf **Bluetooth-Geräte suchen** und wähle deinen Knoten aus der Liste.

## Funktionsgleichheit

| Funktion | Android | Desktop | Hinweise |
|---------|---------|---------|-------|
| Nachrichten | ✓ | ✓ | Vollständig gleich |
| Knotenliste | ✓ | ✓ | Vollständig gleich |
| Karte | ✓ | ✓ | Interaktive MapLibre-Karte mit Auswahl für Grundkarte und Überlagerungen sowie eigene Kachelquellen. Offline-Gelände (Schummerung und Höhenlinien) kann heruntergeladen werden. Offline-Grundkartenpakete und lokale `.mbtiles`-Archive nicht |
| Kartenebenen (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Gleicher Ebenenspeicher und gleiches Blatt wie unter Android. Importierte Dateien erscheinen auf der Desktop-Karte |
| Standortplaner | ✓ | ✓ | Berechnet die Abdeckungsschätzung in der App und fügt sie als Ebene zur Karte hinzu, wie unter Android |
| Einstellungen | ✓ | ✓ | Vollständig gleich |
| Bluetooth (BLE) | ✓ | ✓ | Über Kable am Desktop |
| Firmware-Aktualisierung | ✓ | ✓ | Aktualisierung in der App per USB, BLE und WLAN (ESP32) funktioniert wie unter Android. Der USB-Wartungsablauf – Werksreset und Bootloader-Upgrade für nRF52/RP2040 – ist nur unter Android verfügbar |
| Benachrichtigungen | ✓ | ✓ | Native Benachrichtigungen des Betriebssystems |
| Widgets | ✓ | ✗ | Nur Android |
| KI-Assistent (Chirpy) | ✓* | ✗ | Nur Android, Google-Variante |
| App-Funktionen (System-KI) | ✓† | ✗ | Nur Android, Google-Variante |

*Chirpy KI braucht Android 14+ auf Google-Builds mit unterstützter Hardware.

†App-Funktionen stellen App-Aktionen für die KI des Android-Systems bereit, nur auf Google-Builds. Siehe [App-Funktionen](app-functions).

## Unterschiede in der Oberfläche

Die Desktop-App verwendet dieselbe Compose-Multiplatform-Oberfläche, angepasst an größere Bildschirme und die Bedienung am Desktop.

### Tastenkürzel

Die Kürzel verwenden **⌘** (Command) unter macOS und **Strg** unter Windows und Linux. Die Super-/Windows-Taste ist nicht belegt.

| Kürzel | Aktion |
|----------|--------|
| **⌘/Strg+Q** | App beenden |
| **⌘/Strg+,** | Einstellungen öffnen |
| **⌘/Strg+1** | Zum Reiter Nachrichten wechseln |
| **⌘/Strg+2** | Zum Reiter Knoten wechseln |
| **⌘/Strg+3** | Zum Reiter Karte wechseln |
| **⌘/Strg+4** | Zum Reiter Verbinden wechseln |
| **⌘/Strg+/** | Über-Seite öffnen |

### Fenster & Systemleiste

- **Größe des Fensters ändern**: das flexible Layout passt sich an die Fenstergröße an
- **Systemleiste**: Schließt du das Fenster, wird es in die Systemleiste minimiert, damit das Mesh im Hintergrund weiterläuft. Voraussetzung ist, dass sich das Symbol in der Leiste anklicken lässt, um das Fenster zurückzuholen. Unter Linux braucht das eine Desktop-Umgebung mit einer StatusNotifierItem-Leiste. Gibt es keine solche Leiste, beendet das Schließen die App
- **Menü der Systemleiste**: Rechtsklick auf das Symbol in der Leiste zeigt **MT_SW anzeigen** oder **Beenden**. Ist ein Knoten verbunden, zeigt das Menü außerdem seinen Namen, ungelesene Nachrichten und den Akkustand
- **Anzahl ungelesener Nachrichten**: Unter macOS zeigt das Dock-Symbol, wie viele Nachrichten ungelesen sind
- **Weitere Fenster**: **Fenster → Karte in neuem Fenster öffnen** öffnet die Karte in einem eigenen Fenster. **In Fenster öffnen** oben in einer Unterhaltung oder den Details eines Knotens tut dasselbe für diesen Bildschirm
- **Angeheftete Tafeln**: **Fenster → Tafel anheften** heftet **Telemetrie**, **Knoten-Tracker** oder **Traceroute** als kleines Fenster an, das über anderen Apps bleibt. Die Knöpfe oben am Fenster schalten **Immer im Vordergrund** aus, verringern die Deckkraft auf 40 % und schließen es
- **Gespeichertes Layout**: Fenster und Tafeln, die beim Beenden offen sind, erscheinen beim nächsten Start an derselben Stelle
- **Ruhezustand**: Der Computer bleibt während einer Firmware-Aktualisierung wach, ebenso während einer Mesh-Suche, deren Einstellung das Gerät wach hält, solange der Suchbildschirm geöffnet ist
- **Mausbedienung**: Hover-Zustände und übliche Desktop-Navigation

### Benachrichtigungseinstellungen

Die Desktop-App bietet In-App-Schalter, mit denen du steuerst, welche Benachrichtigungen angezeigt werden. Du findest sie im Abschnitt **App-Benachrichtigungen** der Einstellungen: **Benachrichtigungen für Direktnachrichten**, **Benachrichtigungen für neue Knoten**, **Benachrichtigungen bei niedrigem Akkustand**, **Reaktionsbenachrichtigungen**, **Wegpunkt-Benachrichtigungen**, **Knoten-Wachhund (ein Knoten ist still)**, **Alarmbenachrichtigungen** (Nachrichten mit der Glocke), **Hinweise vom Funkgerät** und **Update-Benachrichtigungen**.

Unter Windows und macOS sind Nachrichtenbenachrichtigungen gruppiert, eine Gruppe je Unterhaltung.

## Eingebauter Dokumentationsbrowser

Die Desktop-App enthält einen eingebauten Dokumentationsbrowser, mit dem du Hilfeinhalte aufrufen kannst, ohne die App zu verlassen.

![Dokumentationsbrowser mit Inhaltsverzeichnis](../../assets/screenshots/docs-browser_toc.png)

Der Browser durchsucht Seitentitel und Schlagwörter aller Dokumentationen:

![Suche im Dokumentationsbrowser](../../assets/screenshots/docs-browser_search.png)

Einzelne Dokumentationsseiten werden mit vollständiger Formatierung angezeigt:

![Eine Dokumentationsseite](../../assets/screenshots/docs-browser_page.png)

## Aus dem Quellcode bauen

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Voraussetzungen:
- Für das JDK musst du nichts installieren: Der Wrapper `./kotlin` lädt das Kotlin Toolchain herunter und stellt sein eigenes JDK bereit
- Kein Android SDK nötig für reine Desktop-Builds

## Bekannte Einschränkungen

- Offline-Downloads von Grundkarten und lokale `.mbtiles`-Archive sind am Desktop nicht verfügbar. Offline-Gelände schon – siehe [Karte & Wegpunkte](map-and-waypoints).
- `.kml`-/`.kmz`-/GeoJSON-Import von Kartenebenen funktioniert – siehe [Karte &
  Wegpunkte](map-and-waypoints#kartenebenen). Eigene Netzwerk-Kachelquellen funktionieren
  ebenfalls – siehe [Karte & Wegpunkte](map-and-waypoints#eigene-kachelquelle-hinzufügen)
- Der USB-Wartungsablauf – Werksreset und Bootloader-Upgrade für nRF52/RP2040 – ist nur unter Android verfügbar.
  Die Desktop-App bietet ihn nicht an. Nutze stattdessen den [Web Flasher](https://flasher.meshtastic.org)
- Einige Android-spezifische Funktionen (Widgets, bestimmte Benachrichtigungskanäle) sind nicht verfügbar
- Die Leistung kann auf schwacher Hardware mit Compose Desktop variieren. Die App darf bis zu 90 % des Arbeitsspeichers des Rechners für ihren Heap nutzen (das Modell des Assistenten und die Karten brauchen Platz). Die JVM beansprucht nur, was sie tatsächlich braucht
- BLE-Bonding wird am Desktop nicht unterstützt (das Koppeln funktioniert ohne Bonding)

## Wenn die App nicht startet

Bei jedem Start wird eine neue `startup.log` im MT_SW-Datenordner geschrieben (dem Ordner, in dem die App ihre Daten ablegt). Sie enthält die App-Version, das Betriebssystem und die Startschritte, die die App erreicht hat. Wenn ein Fehler die App stoppt, nennt eine Meldung die Ursache und die Datei.

Hänge die `startup.log` an deinen Bericht im [Problem-Tracker](https://github.com/MT-SW/MT_SW_APP/issues) an. Kopiere sie, bevor du die App erneut startest, denn der nächste Start ersetzt sie.

## Verwandte Themen

- [Verbindungen](connections): Übersicht der Verbindungsarten
- [Firmware-Aktualisierungen](firmware): Aktualisierung per USB, BLE und WLAN funktioniert am Desktop wie unter Android
- [Karte & Wegpunkte](map-and-waypoints): Grundkarten, Ebenen, eigene Kachelquellen und was die Desktop-Karte nicht kann
