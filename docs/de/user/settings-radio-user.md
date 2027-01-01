---
title: Einstellungen — Funk & Benutzer
parent: Benutzerhandbuch
nav_order: 7
last_updated: 2026-12-18
description: Konfiguriere die Hardware deines Knotens, LoRa-Voreinstellungen, dein Benutzerprofil, die Positionsfreigabe, die Energieverwaltung und die Sicherheit.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Einstellungen — Funk & Benutzer

Konfiguriere die Benutzerkennung deines Knotens, Region und LoRa-Parameter, das Verhalten bei Position und Energie sowie die Netzwerk- und Bluetooth-Verbindung und die Sicherheitseinstellungen.

## So funktionieren diese Bildschirme

Alles hier findest du auf dem Bildschirm **Einstellungen**.
**Benutzer**, **LoRa**, **Kanäle** und **Sicherheit** sind dort direkt unter **Konfiguration** aufgeführt.
**Gerät**, **Position**, **Energie**, **Netzwerk**, **Anzeige** und **Bluetooth** liegen eine Ebene tiefer, unter **Einstellungen → Gerätekonfiguration**.
**Netzwerk** erscheint nur bei Knoten mit WLAN oder Ethernet, und **Bluetooth** nur bei Knoten mit Bluetooth.

Das Feld **Einstellungen durchsuchen** oben auf dem Bildschirm **Einstellungen** findet eine Einstellung anhand ihres Namens, ihrer Beschreibung oder eines verwandten Begriffs, etwa *ttl* für **Hop-Limit**.
Tippst du auf ein Ergebnis, öffnet sich der Bildschirm, der die Einstellung enthält.
Er scrollt zu ihr und hebt sie kurz hervor.
Verwaltest du einen entfernten Knoten, lässt die Suche die eigenen App-Einstellungen dieses Telefons weg.

Ohne verbundenen Knoten öffnen sich die Bildschirme trotzdem, und sie zeigen die zuletzt von deinem
eigenen Knoten gelesenen Einstellungen unter der Zeile *Mit einem Funkgerät verbinden, um diese
Einstellungen zu ändern.* Die Bedienelemente bleiben deaktiviert, bis ein Knoten verbunden ist.

Einstellungen verwenden übliche Bedienelemente: Auswahlfelder, Schalter und Schieberegler:

| Bedienelement | Bildschirmfoto |
|---------|------------|
| Auswahlfeld | ![Eine Auswahl-Einstellung, aufgeklappt mit ihrer Optionsliste](../../assets/screenshots/settings_dropdown.png) |
| Schalter | ![Ein Schalter in der Position Ein](../../assets/screenshots/settings_switch.png) |
| Schieberegler | ![Ein Schieberegler mit seinem aktuellen Zahlenwert](../../assets/screenshots/settings_slider.png) |

## Benutzereinstellungen

### Benutzerprofil

Unter **Einstellungen → Benutzer**. Der Bildschirm zeigt außerdem die nur lesbare **Knoten-ID** und das **Hardwaremodell**.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Lizenzierter Funkamateur (Ham) | Einschalten, wenn du eine Lizenz für den Amateurfunk hast. Das Einschalten wird erst nach einem Bestätigungsdialog wirksam, weil der lizenzierte Modus die Kanalverschlüsselungsschlüssel entfernt und den gesamten Verkehr unverschlüsselt sendet. Auf Firmware, die Pakete signiert, weist die Zusammenfassung darauf hin, dass ein signiertes NodeInfo dein Rufzeichen an deinen Knotenschlüssel bindet, ohne zu beweisen, dass du die Lizenz hast. Die Signatur erkennt Änderungen, macht den Verkehr aber nicht privat und verhindert keine Wiederholungen. Auf deinem eigenen Knoten benennt das **Langer Name** dann in **Rufzeichen** um (bis zu 7 Zeichen) und fügt einen zusätzlichen, optionalen **Langer Name** hinzu, der an das Rufzeichen angehängt wird. Über die entfernte Administration bleibt das Feld **Langer Name** | Aus |
| Langer Name | Der Name, den dein Knoten aussendet. Bis zu 24 Byte mit Firmware 2.8 oder neuer, sonst 39 Byte. Um einen anderen Knoten nur auf diesem Gerät umzubenennen, siehe [Anzeigenamen](nodes#anzeigenamen) | Von der Firmware festgelegt |
| Kurzname | Bis zu vier Zeichen | Von der Firmware festgelegt |
| Statusnachricht | Ein kurzer, öffentlicher Freitext-Status, den andere Knoten neben deinem Knoten anzeigen, bis zu 80 Byte. Löschen mit dem **✕** im Feld. Der Knoten sendet sie beim Ändern ins Mesh und danach alle 12 Stunden erneut. Braucht Firmware 2.7.20 oder neuer, ohne sie fehlt sie | Leer |
| Nicht erreichbar | Markiert den Knoten als unbeaufsichtigt oder als Infrastruktur, an die niemand Nachrichten schicken sollte. Diese App zeigt das mit einem Symbol in der Knotenliste. Zum Ändern braucht es Firmware 2.6.9 oder neuer | Aus |

### Änderungen übernehmen

Die Fußzeile erscheint, sobald du etwas änderst. **Verwerfen** macht die Änderung rückgängig. Die andere Schaltfläche schreibt sie auf den Knoten. Sie heißt **Speichern & neu starten** auf den Bildschirmen, die die Firmware mit einem Neustart übernimmt, also Position, Netzwerk, Bluetooth, Sicherheit und die meisten Modulbildschirme. Überall sonst heißt sie **Speichern**.

Die Statusnachricht wird mit demselben **Speichern** gespeichert, sie startet den Knoten aber nie neu.
Wie der Rest dieses Bildschirms kannst du sie auch auf einem entfernten Knoten ändern, den du verwaltest.
Für deinen eigenen Knoten gibt es bei bestehender Verbindung eine Abkürzung:
Tippe in der [Knotenliste](nodes.md) lange auf deinen Knoten und wähle **Status aktualisieren**.
Ältere Firmware und ein getrennter Knoten haben keine Abkürzung. Das Feld selbst ist dann weiterhin der Weg.

## Gerätekonfiguration

Unter **Einstellungen → Gerätekonfiguration → Gerät**. Diese Einstellungen legen die Rolle des Knotens im Mesh und das lokale Verhalten der Hardware fest.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| GPIO der Taste / GPIO des Summers | Erweitert: an welche Pins die Benutzertaste und der PWM-Summer angeschlossen sind | 0 (Standard der Platine) |
| Geräterolle | Verhalten des Knotens: **Client**, **Client stumm**, **Client versteckt**, **Client-Basis**, **Router**, **Router verzögert**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** oder **Verloren und gefunden**. Die Beschreibung der gewählten Rolle erscheint unter dem Feld. Wählst du **Router** oder **Router verzögert**, öffnet sich ein Dialog, in dem du bestätigst, dass du die Hinweise zur Geräterolle gelesen hast. Erst dann wird **Akzeptieren** aktiv | Client |
| LED-Herzschlag deaktivieren | Steuert die blinkende Status-LED. Trotz des Namens ist der Schalter eingeschaltet, während die LED blinkt | Ein (LED blinkt) |
| Doppeltippen als Taste | Ein Doppeltippen auf einem unterstützten Beschleunigungssensor zählt als Tastendruck | Aus |
| Intervall der Knoteninfo-Aussendung | Wie oft der Knoten sich neu ankündigt. Ein Auswahlfeld mit festen Intervallen: **Nicht gesetzt**, dann 3 bis 72 Stunden | 3 Stunden |
| Weiterleitungsmodus | Welche Pakete der Knoten weiterleitet: **Alle**, **Alle ohne Dekodierung**, **Nur lokal**, **Nur bekannte**, **Keine** oder **Nur Core-Portnummern**. Die Beschreibung des gewählten Modus erscheint unter dem Feld. **Keine** ist mit den Router-Rollen nicht erlaubt | Alle |
| Zeitzone | POSIX-Zeitzonenzeichenkette für Datumsangaben auf dem Bildschirm des Knotens und in seinem Protokoll. **Zeitzone dieses Geräts verwenden** füllt sie mit der Zeitzone des Telefons oder Computers, auf dem die App läuft. Das **✕** leert sie | Leer |
| Dreifachtippen für Ad-hoc-Ping | Eine Position auf dem Hauptkanal senden, wenn die Benutzertaste dreimal getippt wird | Ein |

## LoRa-Konfiguration

Unter **Einstellungen → LoRa**. Diese Einstellungen legen fest, wo und wie der Knoten sendet. Region, Voreinstellung und die manuellen Modemeinstellungen stehen auf der Karte **Optionen**. Der Rest steht unter **Erweitert**.

> ⚠️ **Wichtig:** Ohne die richtige Region kann der Betrieb gegen die örtlichen Funkvorschriften verstoßen. Details findest du im [Leitfaden zur Regionskonfiguration](https://meshtastic.org/docs/getting-started/initial-config) auf meshtastic.org.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Bandbreite (kHz) | Nur im manuellen Modus: die Kanalbandbreite in kHz, direkt eingetippt. In der Region 2,4 GHz bietet die App stattdessen eine Liste der Bandbreiten an, die dein Knoten unterstützt, oben mit **Standard (812,5 kHz)**. Ein gespeicherter Wert, der nicht auf dieser Liste steht, erscheint als *Nicht unterstützt* und verhindert das Speichern, bis du einen unterstützten wählst | Aus der Voreinstellung |
| Coding-Rate | Nur im manuellen Modus: 5 bis 8, der Nenner von 4/n. Mehr Redundanz kostet Sendezeit | Aus der Voreinstellung |
| Coding-Rate-Überschreibung | Nur im Voreinstellungsmodus, Firmware 2.7.18 oder neuer: erhöht die Coding-Rate der Voreinstellung für mehr Fehlerkorrektur und behält ihre Bandbreite und ihren Spreizfaktor. Angeboten werden nur Raten über der eigenen der Voreinstellung. Eine Voreinstellung bereits bei 4/8 hat keine. Knoten auf derselben Voreinstellung hören sich weiterhin, aber jedes Paket braucht länger in der Luft und belegt mehr vom Duty-Cycle. Wechselst du zu einer Voreinstellung, die die Überschreibung schon erfüllt, wird sie auf den Standard der Voreinstellung zurückgesetzt | Standard der Voreinstellung |
| Frequenzüberschreibung | Überschreibt die berechnete Betriebsfrequenz vollständig, in MHz. Sie verschiebt den berechneten Wert nicht. Ist sie 0, zeigt das Feld die berechnete Frequenz mit **Auto** daneben | 0 (berechnet verwenden) |
| Frequenzkanal | Welcher Kanal innerhalb des Frequenzbands der Region verwendet wird. Bei 0 wählt die Region den Kanal, meist anhand des Namens des Hauptkanals. Das Feld zeigt diesen Kanal mit **Auto** daneben | 0 (automatisch) |
| Sprunglimit (Hop-Limit) | Wie oft eine Nachricht weitergeleitet werden darf, bevor sie nicht mehr weitergegeben wird, 0 bis 7 | 3 |
| MQTT ignorieren | Pakete verwerfen, die über MQTT statt über die Luft eingetroffen sind. Die Firmware schaltet dies für dich ein, sobald du eine Region mit Duty-Cycle-Begrenzung setzt, also die EU-Bänder, Thailand und Ukraine 433 | Aus, bis du eine Region mit Duty-Cycle-Begrenzung setzt |
| MQTT erlaubt | Erlaubt, dass deine Pakete von Gateways an MQTT weitergeleitet werden | Aus |
| Duty-Cycle überschreiben | Ignoriert die Duty-Cycle-Begrenzung der Region. In den meisten Regionen illegal. Schalte es nur ein, wo deine Lizenz es erlaubt | Aus |
| PA-Lüfter deaktiviert | Schaltet den Lüfter des Leistungsverstärkers aus. Nur bei Hardware mit Lüfter sichtbar | Aus |
| Voreinstellungen | Abwägung zwischen Geschwindigkeit und Reichweite, aufgeführt mit vollem Namen wie **Long Range - Fast**. Siehe [Modem-Voreinstellungen](#modem-voreinstellungen) | Long Fast. Wird ein Knoten mit Firmware 2.8 oder neuer erstmals auf die Region Vereinigte Staaten gesetzt, wählt die App Long Turbo |
| Region | Regulatorische Region für die Frequenzbänder. Du musst sie setzen, bevor du sendest. Mit Firmware 2.8 oder neuer erzeugt die zuerst gesetzte Region außerdem den Identitätsschlüssel des Knotens und gibt ihm eine neue Knotennummer | Nicht gesetzt (muss konfiguriert werden) |
| RX-Verstärkung erhöhen | Zusätzliche Empfangsverstärkung bei SX126x-Funkchips, kostet etwas Strom | Ein |
| Spreizfaktor | Nur im manuellen Modus: 5 bis 12. Höher reicht weiter, ist aber langsamer. Bei SX127x-(RF95-)Funkchips akzeptiert die Firmware 5 und 6 nicht und verwendet stattdessen 11 | Aus der Voreinstellung |
| Senden aktiviert | Ausschalten macht den Knoten rein zum Empfänger | Ein |
| Sendeleistung | In dBm. 0 verwendet die höchste für die Region zulässige Leistung, was für die meisten Knoten passt | 0 (Maximum der Region) |
| Transparenter Modus | Macht den Knoten zu einem reinen LoRa-Modem für ein anderes Programm wie meshtasticd. Die App bittet dich um Bestätigung, bevor sie ihn einschaltet, weil Nachrichten, Positionen, Knotenaktualisierungen und die Fernadministration in der App funktionsunfähig werden, solange er an ist. Du kannst ihn nur auf dem Knoten ändern, mit dem du verbunden bist. Ein entfernter Knoten mit eingeschaltetem Modus zeigt ihn nur lesbar an, weil die Fernadministration einen Knoten im transparenten Modus nicht erreicht. Firmware ohne Unterstützung ignoriert die Einstellung, und das Speichern sagt es dir. Siehe [Transparenter Modus](connections#transparenter-modus) | Aus |
| Voreinstellung verwenden | Ausschalten, um **Spreizfaktor**, **Coding-Rate** und **Bandbreite** von Hand zu setzen, statt sie aus der Modem-Voreinstellung zu übernehmen | Ein |

Die Liste der Voreinstellungen wird außerdem auf das gefiltert, was deine Region rechtlich erlaubt.
Eine Voreinstellung, die in einer Region erlaubt ist, erscheint in einer anderen Region deshalb nicht. Ein Regionswechsel kann daher deine aktuelle Voreinstellung unzulässig machen.
Die App repariert das für dich und wechselt zur Standard-Voreinstellung der Region, statt eine unbrauchbare Einstellung stehen zu lassen.
Die Regionsliste wird wiederum nach dem gefiltert, was deine Firmware unterstützt.
Die in Version 2.8 hinzugekommenen Regionen erscheinen deshalb nur mit Version 2.8 oder neuer, zusammen mit der Region, die der Knoten bereits gesetzt hat.

Einige Regionen sind Amateurfunk-Zuteilungen, deren Voreinstellungen nur lizenzierte Funkamateure nutzen dürfen. Mit Firmware 2.8 oder neuer kennt die App diese Regionen. Sie blendet dann die gesamte Liste **Voreinstellungen** aus, bis du **Lizenzierter Funkamateur (Ham)** für den Knoten einschaltest, den du konfigurierst. Der Text unter dem Feld sagt dir das, solange es ausgeblendet ist.

### Modem-Voreinstellungen

Die Voreinstellungen Lite, Narrow, Medium Turbo und Tiny brauchen Firmware 2.8 oder neuer. Die App blendet sie auf älteren Knoten aus.

Diese Tabelle verwendet die Kurznamen. Das Auswahlfeld **Voreinstellungen** schreibt jede voll aus, etwa **Long Range - Fast**, **Short Range - Turbo** und **Lite - Slow**.

Die Werte des **SNR-Limits** sind absichtlich negativ. LoRa kann Signale *unterhalb* des Rauschpegels dekodieren. Ein negativeres Limit heißt daher, dass die Voreinstellung ein schwächeres, verrauschteres Signal toleriert (mehr Reichweite). Die vollständige Erklärung findest du unter [So funktioniert das Signalmessgerät](signal-meter).

| Voreinstellung | Reichweite | Geschwindigkeit | SNR-Limit | Am besten für |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Dichte Stadt mit Sichtverbindung; datenintensive Anwendungen |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Städtische Viertel; Gebäude über wenige Blöcke |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Vorstadt, kurze Reichweite; mittlere Bebauungsdichte |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Vororte; mittlere Bebauungsdichte |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Vorstadt/ländlich; mittlere Reichweite bei langsamerer Geschwindigkeit |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Ähnliche Reichweite wie Long Fast, aber mit 500 kHz Bandbreite; höherer Durchsatz |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Allgemeine Nutzung (Standard)**: ausgewogene Reichweite und Geschwindigkeit |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Ländlich mit etwas Gelände; gelegentliche Nutzung |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU-SRD-Band 866 MHz (125 kHz Bandbreite); vergleichbar mit Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU-SRD-Band 866 MHz (125 kHz Bandbreite); vergleichbar mit Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU-Band 868 MHz (62,5 kHz Bandbreite); vermeidet Störungen mit anderen Geräten |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU-Band 868 MHz (62,5 kHz Bandbreite); vergleichbar mit Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Wie Medium Fast, aber mit 500 kHz Bandbreite; nicht in jeder Region zulässig. Braucht Firmware 2.8 oder neuer |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amateurbänder, die die belegte Bandbreite begrenzen; diese Voreinstellungen nutzen 15,6 kHz. Braucht Firmware 2.8 oder neuer, einen SX126x- oder SX127x-Funkchip und einen TCXO mit ±5 ppm oder besser |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Gleiche Bandbeschränkungen wie Tiny Fast, größere Reichweite. Gleiche Anforderungen an Firmware, Knoten und TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Veraltet. Noch wählbar, kann aber in einer künftigen Firmware-Version entfernt werden |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Veraltet. Firmware 2.6.5 und neuer unterstützt sie nicht mehr |

#### Eine Modem-Voreinstellung wählen

Die Modem-Voreinstellung bestimmt den grundlegenden Kompromiss zwischen **Reichweite** und **Datenrate**:

- **Langsamere Voreinstellungen** verwenden mehr Spreizung. Dadurch lassen sich Signale auch bei schwächerem Pegel dekodieren (niedrigeres SNR-Limit). Das bedeutet größere Reichweite, aber weniger Bytes pro Sekunde.
- **Schnellere Voreinstellungen** packen mehr Daten in jede Übertragung, brauchen dafür aber ein stärkeres Signal zum Dekodieren.

**Praktische Hinweise:**

- **Städtisches Mesh (viele Knoten, kurze Strecken):** Verwende **Long Fast** (Standard) oder **Short Fast**. Eine höhere Geschwindigkeit bedeutet weniger Belastung der Sendezeit, wenn sich viele Knoten den Kanal teilen.
- **Ländliches oder dünn besetztes Mesh (wenige Knoten, große Entfernungen):** Verwende **Long Moderate**. Reichweite zählt mehr als Geschwindigkeit, wenn die Knoten weit auseinander stehen.
- **Einhaltung der EU-Vorschriften für 866/868 MHz:** Verwende **Lite Fast**, **Lite Slow**, **Narrow Fast** oder **Narrow Slow**. Sie sind für die SRD- und 868-MHz-Bänder der EU mit schmaleren Bandbreiten optimiert.
- **Feste Infrastruktur-Verbindungen:** Verwende **Short Turbo** oder **Long Turbo** für dedizierte Punkt-zu-Punkt-Verbindungen mit guten Antennen und Sichtverbindung.
- **Gemischte Umgebungen:** Bleib bei **Long Fast**. Das ist die Standardvoreinstellung der Community und sorgt für Kompatibilität mit anderen in deiner Nähe.

Alle Knoten auf demselben Kanal müssen dieselbe Modem-Voreinstellung verwenden. Knoten mit unterschiedlichen Voreinstellungen können nicht miteinander kommunizieren, auch wenn sie dieselbe Frequenz und denselben Verschlüsselungsschlüssel haben.

Die Reichweitenangaben in der Tabelle [Modem-Voreinstellungen](#modem-voreinstellungen) gelten für flaches Gelände und einfache Antennen. Ein erhöhter Standort (Hügel, Dach) vergrößert die effektive Reichweite stark. Ein gut platzierter Router mit Long Fast kann einen Knoten auf Bodenhöhe mit Long Slow oft übertreffen.

## Anzeige-Konfiguration

Unter **Einstellungen → Gerätekonfiguration → Anzeige**. Diese Einstellungen steuern den **eigenen Bildschirm des Knotens**, nicht den der App.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| 12-Stunden-Uhr | Die Uhr des Knotens im 12-Stunden-Format statt im 24-Stunden-Format anzeigen | Aus |
| Immer nach Norden zeigen | Nur sichtbar für einen Knoten mit Firmware älter als 2.7.1 oder solange die Einstellung noch an ist. Firmware 2.7.1 und neuer ignoriert sie: Den Kompassstil wählst du am Knoten im Menü **Kompass** | Aus |
| Fettgedruckte Überschrift | Den Text der Überschrift auf dem Bildschirm fett zeichnen | Aus |
| Karussell-Intervall | Wie oft der Knoten von allein zum nächsten Bildschirm wechselt: **Nicht gesetzt** (nie) oder 15 Sekunden bis 15 Minuten | Nicht gesetzt |
| Ausrichtung des Kompasses | Drehversatz der Kompassrose: **0°**, **90°**, **180°** oder **270°**, jeweils mit einer **Invertiert**-Variante | 0° |
| Anzeigemodus | Bildschirmlayout: **Standardlayout für 128x64-Bildschirm**, **Optimiert für 2-Farben-Displays**, **Obere Leiste invertiert für 2-Farben-Displays** oder **TFT-Vollfarbdisplays** | Standard, oder Farbe bei Knoten mit Farbbildschirm |
| Anzeigeeinheiten | **Metrisch** oder **Imperial** auf dem Bildschirm des Knotens | Metrisch |
| Bildschirm drehen | Das Display für eine umgekehrte Montage drehen | Aus |
| Lange Knotennamen | Vollständige Knotennamen auf dem Bildschirm des Knotens statt Kurznamen anzeigen. Ab Firmware 2.7.13 sichtbar | Aus |
| Nachrichtenblasen | Nachrichten auf dem Bildschirm des Knotens als Sprechblasen zeichnen. Ab Firmware 2.7.19 sichtbar | Ein bei einem Farbbildschirm mit mindestens 200 Pixeln, sonst Aus |
| OLED-Typ | Überschreibt die automatische OLED-Erkennung: **Automatisch erkennen**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** oder **SH1107 gedreht** | Automatisch erkennen |
| Bildschirm an für | Wie lange das Display nach einem Tastendruck oder einer empfangenen Nachricht leuchtet: 15 Sekunden bis 1 Stunde oder **Immer an** | 10 Minuten |
| Bildschirm aufwecken bei Berührung oder Bewegung | Den Bildschirm leuchten lassen, wenn der Knoten berührt oder bewegt wird. Braucht einen Beschleunigungssensor | Aus |

## Positions-Konfiguration

Unter **Einstellungen → Gerätekonfiguration → Position**. Diese Einstellungen legen fest, woher die Position des Knotens kommt und wie oft sie geteilt wird.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Sendeintervall | Die längste Zeit, die der Knoten ohne Positionsaussendung verstreichen lässt: **Nicht gesetzt** oder 1 Minute bis 72 Stunden | 1 Stunde |
| Feste Position | Eine von Hand eingegebene **Breite**, **Länge** und **Höhe** statt eines Live-GPS-Fixes aussenden. **Standort dieses Geräts verwenden** füllt sie mit dem Standort des Telefons oder Browsers, auf dem die App läuft. Unter Android fragt die App, wenn sie keinen genauen Standortzugriff hat, zuerst danach, und Sie wählen genau oder ungefähr. Die Schaltfläche, die die feste Position aus dem Standort übernimmt, funktioniert jetzt auch am Computer. | Aus |
| GPS-Aktivierungs-GPIO / GPS-Empfangs-GPIO / GPS-Sende-GPIO | Erweitert: die Pins, an die ein zusätzliches GPS-Modul angeschlossen ist. Auf Platinen, deren Hersteller das GPS bereits verdrahtet hat, ausgeblendet, es sei denn, ein Pin hat schon einen Wert | 0 |
| GPS-Modus | **Aktiviert**, **Deaktiviert** oder **Nicht vorhanden**. Ausgeblendet, solange **Feste Position** an ist | Hängt von der Hardware ab |
| Mindestabstand | In Metern. Bei eingeschalteter **Intelligenter Position** die Strecke, die du zurücklegen musst, bevor eine Aussendung zählt | 100 m |
| Mindestintervall | Bei eingeschalteter **Intelligenter Position** der kürzeste Abstand zwischen zwei Aussendungen, sobald der Mindestabstand erreicht ist | 5 Minuten |
| Positionsoptionen | Eine Gruppe von Kontrollkästchen, die festlegt, welche Felder mit einer Position mitgesendet werden, etwa Höhe, Bezugspunkt und Genauigkeit, sichtbare Satelliten und Zeitstempel | **Höhe**, **Höhe ist Meeresspiegel**, **Fahrzeuggeschwindigkeit**, **Fahrzeugkurs**, **DOP**, **Anzahl der Satelliten** |
| Intelligente Position | Aussendung anhand von Bewegung statt allein anhand der Uhr | Ein |
| Aktualisierungsintervall | Wie oft der Knoten sein GPS nach einem Fix fragt. Ausgeblendet, solange **Feste Position** an ist | 2 Minuten |

## Energie-Konfiguration

Unter **Einstellungen → Gerätekonfiguration → Energie**. Diese Einstellungen wägen Akkulaufzeit gegen Erreichbarkeit ab.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| ADC-Multiplikator überschreiben | Eine manuelle Korrektur für die Akkuspannungsmesswerte einschalten | Aus |
| ADC-Überschreibung | Der Korrekturfaktor selbst, nur sichtbar, solange die Überschreibung an ist | — |
| I²C-Adresse des INA_2XX-Akkus | Adresse eines externen Energiesensors der INA-Reihe, falls eingebaut | 0 |
| Mindest-Aufwachzeit | Die kürzeste Zeit, die der Knoten nach dem Aufwachen wach bleibt | 10 Sekunden |
| Energiesparen | So viel wie möglich schlafen. Bei den Rollen Tracker und Sensor schließt das das LoRa-Funkmodul ein. Nicht für einen Knoten, den du mit der App verwendest, oder einen ohne Benutzertaste | Aus |
| Abschalten bei Stromverlust | Wie lange nach dem Entfernen der externen Stromversorgung der Knoten sich ausschaltet. **Nicht gesetzt** deaktiviert es, Werte unter 30 Sekunden werden auf 30 angehoben | Nicht gesetzt |
| Dauer des Tiefschlafs | Wie lange der tiefste Schlafzustand dauert | — |
| Wartezeit auf Bluetooth | Wie lange auf die Verbindung eines Telefons gewartet wird, bevor der Knoten schlafen geht | 1 Minute |

## Netzwerk-Konfiguration

Unter **Einstellungen → Gerätekonfiguration → Netzwerk**, bei Knoten mit WLAN oder Ethernet.
Ist der Knoten in einem Netzwerk, zeigt eine Karte **Aktuelle Verbindungen** oben seine **WLAN-IP:** oder **Ethernet-IP:**.

> ⚠️ **Warnung:** Das Einschalten von **WLAN aktiviert** oder **Ethernet aktiviert** beendet die Bluetooth-Verbindung zwischen deinem Telefon und dem Knoten. Verbinde dich danach über den Bildschirm [Verbindungen](connections) wieder über das Netzwerk, oder schalte das WLAN über den eigenen Bildschirm des Knotens oder per USB wieder aus. Das Speichern dieses Bildschirms startet den Knoten außerdem immer neu.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Adressmodus | **DHCP**, oder **Statisch** mit den vier Adressfeldern, die folgen | DHCP |
| Ethernet aktiviert | Eine Kabelverbindung nutzen. Nur bei Hardware mit Ethernet sichtbar | Aus |
| IP / Gateway / Subnetzmaske / DNS | Die statische Adresse, nur sichtbar, wenn der **Adressmodus** **Statisch** ist | — |
| NTP-Server | Server für die Zeitsynchronisation | `meshtastic.pool.ntp.org` |
| Passwort | Netzwerkpasswort. Erscheint erst, wenn **WLAN aktiviert** an ist | — |
| Rsyslog-Server | Server für die Protokollierung auf einem anderen Rechner | — |
| SSID | Name des Netzwerks, mit dem sich der Knoten verbindet. Erscheint erst, wenn **WLAN aktiviert** an ist. **Ein WLAN aus der Liste wählen** zeigt die 2,4-GHz-Netze in der Nähe des Telefons oder Computers (das aktuelle Netz steht oben, ein Schloss markiert Netze mit Passwort). Nachdem du ein Netz mit Passwort gewählt hast, fragt ein eigenes Fenster danach. Nach **Verbinden** erhält das Funkgerät Netz und Passwort sofort und tritt bei (wie bei **Senden**). Ein Netz ohne Passwort verbindet sofort. Die App liest nie die gespeicherten Passwörter des Telefons. **QR-Code für WLAN scannen** füllt es und **Passwort** aus einem üblichen WLAN-QR-Code. Unter Android füllt das Halten des Telefons an einen WLAN-NFC-Tag denselben Inhalt aus, solange dieser Bildschirm offen ist. Die App bietet dann an, die Systemeinstellungen zu öffnen, falls NFC ausgeschaltet ist | — |
| UDP-Broadcasting | Mesh-Verkehr über das lokale Netzwerk mit anderen Knoten teilen | Aus |
| WLAN aktiviert | Den Knoten mit dem WLAN verbinden | Aus |

![Netzwerk-Konfiguration mit eingegebener statischer IPv4-Adresse](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-Konfiguration

Unter **Einstellungen → Gerätekonfiguration → Bluetooth**, bei Knoten mit Bluetooth.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Bluetooth aktiviert | Bluetooth des Knotens ein- oder ausschalten | Ein, außer bei einigen Knoten mit Farbbildschirm |
| Feste PIN | PIN-Code für die Kopplung, zusammen mit **Feste PIN** verwendet. Muss eine sechsstellige Zahl von 100000 bis 999999 sein, eine führende Null ist also nicht erlaubt. Das Feld wird rot und **Speichern** bleibt deaktiviert, wenn du die PIN zu einer ungültigen geändert hast oder wenn der **Kopplungsmodus** **Feste PIN** ist und die PIN ungültig ist | 123456 |
| Kopplungsmodus | **Zufällige PIN**, **Feste PIN** oder **Keine PIN (einfach koppeln)** | **Zufällige PIN** bei Knoten mit Bildschirm, **Feste PIN** bei Knoten ohne Bildschirm |

## Sicherheits-Konfiguration

Unter **Einstellungen → Sicherheit**. Der Bildschirm ist in Karten gegliedert: **Paketechtheit**, **Direktnachrichten-Schlüssel** (das Schlüsselpaar deines Knotens), **Admin-Schlüssel**, **Protokolle** und **Administration**.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Admin-Schlüssel | Öffentliche Schlüssel, die diesen Knoten aus der Ferne verwalten dürfen, bis zu drei | Keiner |
| Sicherungsschlüssel | Eine verschlüsselte Sicherung der Schlüssel des Knotens auf diesem Telefon speichern. Nur für deinen eigenen Knoten, und nicht in der Desktop-App | — |
| Debug-Protokolle | Live-Debug-Protokollierung über die serielle Schnittstelle ausgeben, sowie Knotenprotokolle mit verborgener Position über Bluetooth ansehen und exportieren | Aus |
| Schlüsselsicherung löschen | Die gespeicherte Schlüsselsicherung von diesem Telefon entfernen | — |
| Verwaltetes Gerät | Sperrt die gesamte Konfigurationsliste, nicht nur die Kanäle. Jede Einstellung des Knotens wird nur lesbar, und nur ein Admin kann etwas ändern. Wählbar erst, wenn ein **Admin-Schlüssel** einen 32-Byte-Schlüssel hält. Speicherst du ohne 32-Byte-Admin-Schlüssel, schaltet es sich aus. Die App prüft nur die Länge, also vergewissere dich vor dem Einschalten, dass ein Admin-Gerät den passenden privaten Schlüssel besitzt. Gehen alle Admin-Schlüssel verloren, bleibt als einziger Ausweg, den Knoten mit dem [Web Flasher](https://flasher.meshtastic.org) zu löschen | Aus |
| Privater Schlüssel | Der private Schlüssel deines Knotens (sorgfältig behandeln). Wird unkenntlich gemacht, wenn du einen anderen Knoten über die Fernadministration ansiehst, da die Firmware ihn nicht sendet | Vom Knoten erzeugt |
| Schutzstufe | Wie unsignierte Pakete behandelt werden: **Streng: Authentifizierung verlangen**, **Ausgewogen: Authentifizierte bevorzugen** oder **Kompatibel: Unsignierte annehmen**. Braucht eine Firmware, die die Paketsignatur unterstützt. **Streng** verlangt eine Bestätigung | Kompatibel |
| Öffentlicher Schlüssel | Der öffentliche Schlüssel deines Knotens (nur lesbar) | Aus dem privaten Schlüssel abgeleitet |
| Privaten Schlüssel neu erzeugen | Erzeugt ein neues Schlüsselpaar für diesen Knoten, nach einer Bestätigung. Jeder Partner, der deinen alten Schlüssel kannte, muss den neuen erfahren | — |
| Schlüssel wiederherstellen | Schreibt die gesicherten Schlüssel zurück auf den Knoten (verfügbar, sobald eine Sicherung existiert) | — |
| Serielle Konsole | Serielle Konsole über die Stream-API | Ein |

### Sperrmodus

Der Sperrmodus verschlüsselt den Speicher des Geräts und verlangt bei jeder Verbindung eine Passphrase.
Er braucht Firmware, die ihn unterstützt. Ohne sie erscheint die Zeile nicht.

> ⚠️ **Warnung:** Eine Passphrase lässt sich nicht wiederherstellen. Wenn du sie verlierst, musst du das Gerät löschen, um es wieder zu nutzen.
> Dabei werden seine Schlüssel, Kanäle und Einstellungen vernichtet.

Beim Einschalten sollst du eine Passphrase festlegen und bestätigen.
Außerdem musst du bestätigen, dass **dadurch der Debug-Port (SWD) auf der Hardware gesperrt wird, auf der die Sperre wirkt**. Dieser Teil lässt sich in der App nicht rückgängig machen.
Schaltest du den Sperrmodus später aus, wird der Speicher entschlüsselt und das Gerät startet neu. Der Port bleibt aber gesperrt.
Ihn wieder zu öffnen erfordert ein vollständiges Chip-Löschen mit einem Debug-Probe, das alles auf dem Gerät vernichtet.

Neben der Passphrase legst du die Grenzen fest, die eine Sitzung automatisch beenden:

| Feld | Was es bewirkt |
|---|---|
| Verbleibende Starts | Wie viele Geräte-Starts der entsperrte Zustand übersteht. Beginnt bei 50 |
| Stunden bis zum Ablauf | Die Lebensdauer des entsperrten Zustands nach der Uhr |
| Sitzungsgrenze (Minuten) | Eine Obergrenze der Laufzeit pro Start für den entsperrten Zustand. 0, der Standard, bedeutet keine Grenze |

Ist der Modus aktiv, lautet die Zeile *Aktiv — Speicher verschlüsselt, diese Verbindung ist
authentifiziert*, wenn er entsperrt ist, oder *Aktiv — Passphrase eingeben, um diese Verbindung zu
entsperren*, wenn nicht. **Jetzt sperren** beendet die aktuelle Sitzung sofort. Wiederholt falsch
eingegebene Passphrasen werden mit einer Wartezeit gedrosselt, bevor du es erneut versuchen darfst.

## Verwandte Themen

- [Einstellungen — Module & Administration](settings-module-admin): optionale Funktionsmodule und Geräteadministration
- [Signalmessgerät](signal-meter): wie Modem-Voreinstellungen die Schwellenwerte der Signalqualität beeinflussen
- [LoRa-Konfiguration](https://meshtastic.org/docs/configuration/radio/lora): ausführliche LoRa-Referenz auf meshtastic.org
- [Erste Konfiguration](https://meshtastic.org/docs/getting-started/initial-config): Anleitung zur Regionseinrichtung auf meshtastic.org
