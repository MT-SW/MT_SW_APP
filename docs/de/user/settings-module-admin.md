---
title: Einstellungen — Module & Administration
parent: Benutzerhandbuch
nav_order: 8
last_updated: 2026-12-27
description: Optionale Funktionsmodule (MQTT, Telemetrie, Textvorlagen, TAK und mehr) konfigurieren und das Gerät verwalten.
aliases:
  - modules
  - module-config
  - administration
---

# Einstellungen — Module & Administration

Optionale Funktionsmodule konfigurieren und das Gerät verwalten. Module erweitern MT_SW um Spezialfunktionen — jedes lässt sich einzeln ein- oder ausschalten.

Aktiviere nur die Module, die du nutzt. Nicht benötigte Module auszuschalten spart Sendezeit und Akku und vereinfacht deine Konfiguration. Ein Modul, das du erwartest, kann aus drei Gründen fehlen: Die Rolle deines Knotens aktiviert es nicht, deine Firmware ist älter als die Version, die es eingeführt hat, oder der Firmware-Build schließt es für diese Hardware aus.

Die Modul-Einstellungen nutzen ein Layout aus Karten mit Schaltern, Auswahlfeldern, Textfeldern und Reglern:

![Eine Einstellung mit Schalter in der Position Ein](../../assets/screenshots/settings_switch.png)

![Eine Auswahlliste, aufgeklappt mit ihren Optionen](../../assets/screenshots/settings_dropdown.png)

![Ein Textfeld mit eingegebenem Wert](../../assets/screenshots/settings_text_field.png)

![Eine Modul-Karte mit Titel und gruppierten Bedienelementen](../../assets/screenshots/settings_titled_card.png)

## Modulkonfiguration

Jedes Modul findest du unter **Einstellungen → Modulkonfiguration**.

Beim Speichern eines Modul-Bildschirms wird der Knoten neu gestartet: Die Schaltfläche heißt **Speichern & neu starten**, und der Knoten ist danach einige Sekunden nicht erreichbar. Externe Benachrichtigung und Mesh-Beacon sind die Ausnahmen: Ihre Schaltfläche heißt **Speichern**. Externe Benachrichtigung kann bei manchen Änderungen trotzdem neu starten, während eine Änderung am Mesh-Beacon ohne Neustart übernommen wird.

### MQTT-Modul

Verbindet Mesh-Nachrichten mit einem MQTT-Broker und so mit dem Internet. So erweiterst du dein Mesh über die LoRa-Reichweite hinaus oder bindest Smart-Home-Systeme ein.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Adresse | Adresse des MQTT-Brokers | `mqtt.meshtastic.org` |
| Verschlüsselung aktiviert | Pakete weiterhin mit dem Kanalschlüssel verschlüsselt veröffentlichen | Ein |
| JSON-Ausgabe aktiviert | MQTT-Nachrichten als JSON veröffentlichen und empfangen. Nur für einen Knoten mit einer Firmware vor 2.8 angezeigt, die die JSON-Unterstützung entfernt hat, oder solange die Einstellung noch eingeschaltet ist | Aus |
| Kartenmeldung | Position auf der öffentlichen Karte veröffentlichen — siehe die folgende Karte zur Kartenmeldung | Aus |
| MQTT-Client-Proxy | Die verbundene App den MQTT-Verkehr des Knotens übernehmen lassen, statt dass der Knoten selbst den Broker erreicht | Aus |
| MQTT aktiviert | MQTT-Brücke einschalten | Aus |
| MQTT-Proxy in dieser App | Die App-Seite von **MQTT-Client-Proxy**: ob diese App als Relais arbeitet. Sie zeigt, ob das Relais läuft, und kann nur eingeschaltet werden, wenn **MQTT aktiviert** und **MQTT-Client-Proxy** beide an sind. Siehe [MQTT](mqtt) | — |
| Passwort | Passwort zur Anmeldung | Das des öffentlichen Brokers |
| Root-Thema | Basis-Pfad des MQTT-Themas | `msh` |
| TLS aktiviert | Eine sichere Verbindung verwenden | Aus |
| Benutzername | Benutzername zur Anmeldung | Der des öffentlichen Brokers |

Wenn du **Kartenmeldung** einschaltest, erscheint eine Zustimmungskarte mit der Überschrift *Zustimmung zur Weitergabe unverschlüsselter Knotendaten
über MQTT*, darunter ein Schalter **Ich stimme zu.** Der Rest der Karte existiert auf dem Bildschirm erst,
bis du zustimmst:

| Einstellung | Beschreibung |
|---------|-------------|
| Ich stimme zu. | Ausdrückliche Zustimmung, deine Knotendaten einschließlich einer ungefähren Position unverschlüsselt zu senden. Ohne sie startet die Kartenmeldung nicht |
| Intervall der Kartenmeldung | Wie oft gemeldet wird. Eine Auswahlliste mit festen Intervallen von 1 bis 72 Stunden — kürzere werden nicht angeboten |
| Genauigkeitsregler | Der Regler hat keine eigene Beschriftung. Er legt fest, wie grob deine Position veröffentlicht wird, von 12 bis 15; die Zeile darunter zeigt *±* die daraus folgende Entfernung in deinen eigenen Einheiten |

Eine ausführliche Anleitung mit Verschlüsselung, Datenschutz und Broker-Einrichtung findest du unter [MQTT](mqtt).

### Serielles Modul

Aktiviert die serielle Schnittstelle für Anbindungen externer Geräte (GPS-Module, Sensoren oder eigene Hardware). Ist sie aktiviert, kann der serielle Port des Knotens Protobuf- oder Textdaten senden und empfangen, sodass externe Mikrocontroller oder Computer mit dem Mesh interagieren können.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Baudrate | Geschwindigkeit des Ports, von **110 Baud** bis **921600 Baud** | Standard |
| Echo | Deine gesendeten Pakete über den seriellen Port zurückschicken | Aus |
| Modus | Welches Protokoll der Port spricht: **Standard**, **Einfach**, **Protobufs**, **Textnachricht**, **NMEA-Positionen** oder **CalTopo**, außerdem `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` und `LOGTEXT` unter ihren Firmware-Namen | Standard |
| Konsolen-Serialport überschreiben | Den Port übernehmen, den die Debug-Konsole normalerweise nutzt | Aus |
| GPIO-Pin für Empfangsdaten (rxd) / GPIO-Pin für Sendedaten (txd) | GPIO-Pins für die serielle Verbindung | 0 |
| Seriell aktiviert | Serielle Kommunikation einschalten | Aus |
| Zeitlimit | Wie lange gewartet wird, bevor empfangene Daten als vollständiges Paket gelten. 0 verwendet 250 ms | 0 |

### Externe Benachrichtigung

Steuert Summer, LED oder Vibrationsalarme auf deiner Knoten-Hardware. Nützlich für Geräte, die bei einer eingehenden Nachricht körperlich signalisieren müssen — besonders praktisch bei unbeaufsichtigten oder Outdoor-Installationen.

Es gibt zwei unabhängige Auslöser — eine eingehende **Nachricht** und ein empfangenes **Glocken**-Zeichen —
und jeder kann LED, Summer und Vibrationsmotor getrennt ansteuern, also sechs Schalter. Die Firmware schaltet das Modul ein
und wählt die Ausgänge auf Hardware mit Summer, Vibrationsmotor
oder Benachrichtigungs-LED; ansonsten ist alles ausgeschaltet.

| Einstellung | Beschreibung |
|---------|-------------|
| Aktiv | Ob der LED-Pin auf High oder Low aktiv ist. Wird angezeigt, sobald **GPIO des Ausgangspins** gesetzt ist |
| Alarm bei Empfang eines Glockenzeichens / GPIO-Summer-Alarm bei Empfang eines Glockenzeichens / GPIO-Vibrationsalarm bei Empfang eines Glockenzeichens | Welche Ausgänge bei einem empfangenen Glockenzeichen auslösen |
| Alarm bei Empfang einer Nachricht / GPIO-Summer-Alarm bei Empfang einer Nachricht / Vibrationsmotor-Alarm | Welche Ausgänge bei einer eingehenden Nachricht auslösen |
| Externe Benachrichtigung aktiviert | Hauptschalter für das Modul |
| Dauer der GPIO-Ausgabe | Wie lange ein einzelner Alarm dauert |
| Erinnerungs-Timeout | Den Alarm so lange wiederholen, bis er bestätigt wird. **Nicht gesetzt** schaltet das Erinnern aus |
| GPIO des Ausgangspins | Pin, an dem die LED angeschlossen ist |
| GPIO des Summer-Ausgangspins | Pin, an dem der Summer angeschlossen ist |
| GPIO des Vibrations-Ausgangspins | Pin, an dem der Vibrationsmotor angeschlossen ist |
| Klingelton | Der Ton, der über einen PWM-Summer gespielt wird, im RTTTL-Format. Kann aus einer Datei importiert werden |
| I2S als Summer verwenden | Den Alarm stattdessen über einen I2S-Audioausgang senden |
| PWM-Summer verwenden | Den Summer per PWM ansteuern, was Töne statt eines einzelnen Tons erlaubt. Wird angezeigt, sobald **GPIO des Summer-Ausgangspins** gesetzt ist |

### Store & Forward-Modul

Puffert Nachrichten für Knoten, die vorübergehend offline waren, und spielt sie ab, sobald sich diese Knoten wieder verbinden. Unverzichtbar für Meshes, in denen Knoten regelmäßig in Reichweite kommen und sie wieder verlassen — so gehen Nachrichten bei kurzen Unterbrechungen nicht verloren. Ein Server braucht einen ESP32 mit PSRAM oder einen Linux-Knoten mit `meshtasticd`. Ein Knoten in der Rolle Router oder Router Late agiert als Server, auch wenn die Server-Einstellung aus ist.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Maximale Rückgabe des Verlaufs | Höchstzahl gespeicherter Nachrichten pro Anfrage. 0 verwendet 25 | 0 |
| Zeitfenster des Verlaufs | Wie weit zurück, in Minuten, gespeicherte Nachrichten zurückgegeben werden. 0 verwendet 240 | 0 |
| Anzahl der Einträge | Höchstzahl der zu speichernden Nachrichten. 0 verwendet drei Viertel des freien PSRAM | 0 |
| Heartbeat senden | Regelmäßig ankündigen, dass dieser Knoten ein Store-and-Forward-Server ist | Aus |
| Server | Als Store-and-Forward-Server für das Mesh arbeiten | Aus |
| Store and Forward aktiviert | Store and Forward einschalten | Aus |

### Reichweitentest-Modul

Automatisches Werkzeug zur Prüfung der Verbindungsqualität zwischen Knoten. Ist es aktiviert, sendet der Knoten regelmäßig Testnachrichten mit fortlaufenden Zählern. Ein Empfangsknoten protokolliert diese Nachrichten, sodass du dich entfernen oder fahren kannst und später analysierst, in welcher Entfernung die Nachrichten nicht mehr ankamen.

Der Reichweitentest funktioniert nur auf einem gesicherten primären Kanal. Solange dein primärer Kanal noch den Standard-Kanalschlüssel verwendet,
bleiben die Regler für Intervall und CSV deaktiviert — du kannst ein bereits eingeschaltetes Modul aber trotzdem ausschalten —
und beim Speichern wird das Modul zwangsweise deaktiviert, wenn der Kanal
wieder öffentlich ist.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Reichweitentest aktiviert | Reichweitentest einschalten | Aus |
| Speichern | Empfangene Testdaten als CSV im eigenen Dateisystem des Knotens protokollieren. Nur bei ESP32-Knoten | Aus |
| Sendeintervall | Zeit zwischen den Testsendungen, aus einer Auswahlliste mit festen Intervallen gewählt. **Nicht gesetzt** beendet das Senden | Nicht gesetzt |

### Telemetrie-Modul

Steuert, welche Telemetriedaten dein Knoten im Mesh teilt. Telemetrie umfasst den Gerätezustand (Akku, Betriebszeit) und Umweltsensordaten (Temperatur, Luftfeuchtigkeit, Luftdruck).

Jede der vier Messgruppen hat ihren eigenen Ein-Schalter und ihr eigenes Intervall, sodass du den Akkuzustand oft
und die Sensoren selten melden kannst. Die Intervalle reichen von 30 Minuten bis 72 Stunden.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Luftqualitätsmessung aktiviert | Partikel- und CO₂-Sensordaten melden | Aus |
| Intervall der Luftqualitätsmessung | Wie oft sie gemeldet werden | — |
| Gerätemessung senden | Gerätemessungen an das Mesh senden. Ist sie aus, gehen sie nur an verbundene Clients. Nur bei Firmware 2.7.13 und neuer angezeigt | Aus |
| Intervall der Gerätemessung | Wie oft Akku, Betriebszeit und Kanalauslastung gemeldet werden | — |
| Fahrenheit anzeigen | °F auf dem Display des Geräts verwenden. Das betrifft nur den Bildschirm des Knotens — die App folgt der Ländereinstellung deines Telefons, siehe [Einheiten & Region](units-and-locale) | Aus |
| Umweltmessung aktiviert | Die angeschlossenen Umweltsensoren melden | Aus |
| Intervall der Umweltmessung | Wie oft sie gemeldet werden | — |
| Leistungsmessung aktiviert | Die Spannungs- und Stromwerte pro Kanal melden | Aus |
| Intervall der Leistungsmessung | Wie oft sie gemeldet werden | — |
| Leistungsanzeige | Leistungswerte zusätzlich auf dem Display des Geräts zeigen | Aus |
| Luftqualität auf dem Gerätebildschirm anzeigen | Luftqualitätswerte zusätzlich auf dem Display des Geräts zeigen. Für Firmware 2.7.18 und neuer angezeigt | Aus |
| Umwelt auf dem Gerätebildschirm anzeigen | Umweltwerte zusätzlich auf dem Display des Geräts zeigen | Aus |

Unterstützte Sensoren und Konfigurationsempfehlungen findest du unter [Telemetrie & Sensoren](telemetry-and-sensors).

### Textvorlagen-Modul

Vorkonfigurierte Nachrichten, die über die physischen Tasten des Knotens erreichbar sind (für Knoten mit Drehgebern, Tastaturen oder ähnlicher Eingabehardware). Lege eine Liste von Schnellnachrichten fest, die auch ohne verbundenes Telefon gesendet werden können — ideal für den Einsatz im Feld.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Ereignis Drehen im Uhrzeigersinn / Ereignis Drehen gegen den Uhrzeigersinn / Ereignis Drücken des Drehgebers | Welches Tastenereignis jede Drehgeber-Aktion auslöst: **Keine**, **Oben**, **Unten**, **Links**, **Rechts**, **Auswählen**, **Zurück** oder **Abbrechen** | Keine |
| Nachrichten | Liste von Nachrichten, eine pro Zeile | Leer |
| Pin A / Pin B / Druck-Pin | Die drei Pins, an denen der Drehgeber angeschlossen ist | 0 |
| Drehgeber | Einen Drehgeber als Eingabegerät verwenden | Aus |
| Glockenzeichen senden | Ein Glockenzeichen zusammen mit der Nachricht senden, damit das Modul „Externe Benachrichtigung“ des empfangenden Knotens ertönen kann | Aus |
| Auf/Ab/Auswahl-Eingabe | Ein separates, einfacheres Eingabeschema mit Auf-, Ab- und Auswahltasten statt eines Drehgebers | Aus |

Manche Boards mit eingebauten Drehgebern oder Tasten kommen mit bereits ausgefüllten Eingabeeinstellungen. Zwei ältere Felder,
**Textvorlage aktiviert** und **Eingabequelle erlauben**, erscheinen nur bei einem Knoten mit einer Firmware vor 2.7
oder solange sie noch einen Wert enthalten.

### Audio-Modul

Codec2-Audiounterstützung für Sprachkommunikation mit geringer Bandbreite über das Mesh. Dies ist eine **experimentelle** Funktion, die Sprache mit dem Codec2-Codec in sehr kleine Datenpakete kodiert. Sie braucht bestimmte Hardware, ein I2S-Mikrofon und einen I2S-Lautsprecher, und die Sprachqualität ist niedrig.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Bitrate | Codec2-Bitrate, von **450 bps** bis **3200 bps**. Niedrigere Raten brauchen weniger Bandbreite und liefern schlechteres Audio | Standard |
| Codec2 aktiviert | Das Audio-Modul einschalten | Aus |
| I2S-Takt-Pin | GPIO-Pin für den I2S-Bittakt | 0 |
| I2S-Dateneingang-Pin | GPIO-Pin für I2S-Dateneingang | 0 |
| I2S-Datenausgang-Pin | GPIO-Pin für I2S-Datenausgang | 0 |
| I2S-Wortauswahl-Pin | GPIO-Pin für I2S-Wortauswahl | 0 |
| PTT-Pin | GPIO-Pin für die Sprechtaste. 0 verwendet GPIO 39 | 0 |

### Remote-Hardware-Modul

GPIO-Steuerung über das Mesh-Netz. Erlaubt einem entfernten Knoten, GPIO-Pins eines anderen Knotens zu lesen oder zu schreiben — nützlich, um Relais zu schalten, Schalter abzufragen oder externe Hardware aus der Ferne zu steuern.

> ⚠️ **Warnung:** Wenn du **Zugriff auf undefinierte Pins erlauben** einschaltest, erhalten entfernte Knoten Zugriff auf alle GPIO-Pins, was die eigene Hardware des Knotens stören kann. Schalte es nur auf dedizierten GPIO-Knoten ein.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Zugriff auf undefinierte Pins erlauben | Zugriff auf jeden beliebigen GPIO-Pin erlauben (Sicherheitsrisiko) | Aus |
| Verfügbare Pins | Bis zu 4 GPIO-Pins, die dieser Knoten für Lese- und Schreibzugriff aus der Ferne freigibt | Keine |
| Remote-Hardware aktiviert | Den GPIO-Zugriff aus der Ferne einschalten | Aus |

### Nachbarninformationen-Modul

Sendet Informationen über direkt gehörte Nachbarn und ermöglicht so die Kartierung der Mesh-Topologie. Jeder aktivierte Knoten teilt regelmäßig eine Liste der anderen Knoten, die er hören kann, samt deren Signalqualität.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Nachbarninformationen aktiviert | Senden der Nachbarliste einschalten | Aus |
| Über LoRa senden | Nachbarinformationen auch über LoRa senden, nicht nur über MQTT und die verbundene App. Auf einem Kanal mit dem Standardschlüssel und -namen nicht verfügbar | Aus |
| Aktualisierungsintervall | Wie oft die Nachbarliste gesendet wird, in Sekunden. Mindestens 4 Stunden | 0 (Firmware-Standard) |

Wie du Nachbardaten zur Erkundung der Mesh-Topologie nutzt, erfährst du unter [Lokale Mesh-Erkennung](discovery).

### Umgebungsbeleuchtungs-Modul

Steuert eingebaute NeoPixel- oder andere adressierbare RGB-LEDs auf unterstützter Hardware. Kann für visuelle Statusanzeigen, Benachrichtigungslichter oder dekorative Effekte genutzt werden.

Wähle die Farbe mit der Zeile **Voreingestellte Farben** des Farbfelds oder mit den Reglern **Rot**, **Grün** und **Blau**.
**Erweitert** öffnet Zahlenfelder für dieselben drei Werte.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Strom | LED-Stromstärke, 0 bis 31 | 10 |
| LED-Zustand | Die LED ein- oder ausschalten | Aus |
| Rot / Grün / Blau | Einzelne Farbkanalwerte, 0 bis 255 | Aus der Knotennummer abgeleitet |

### Erkennungssensor-Modul

Macht deinen Knoten zu einem Bewegungs- oder Türsensor-Alarmsystem. Erkennt ein GPIO-Pin eine Zustandsänderung (Bewegung erkannt, Tür geöffnet), sendet der Knoten eine Alarmnachricht über das Mesh.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Erkennungssensor aktiviert | Den Erkennungssensor einschalten. Er muss auch bei Knoten eingeschaltet sein, die seine Alarme empfangen oder sein Protokoll grafisch darstellen | Aus |
| Zu überwachender GPIO-Pin | GPIO-Pin, der mit dem Sensor verbunden ist. 0 schaltet das Modul aus | 0 |
| Mindestabstand zwischen Erkennungsmeldungen | Mindestzeit zwischen den Alarmmeldungen | 0, was die Firmware als 1 Stunde behandelt (12 Stunden bei Router-Rollen) |
| Name | Eigener Name für diesen Sensor, der in seinen Nachrichten verwendet wird | Leer |
| Glockenzeichen senden | Ein Glockenzeichen in die Alarme aufnehmen | Aus |
| Intervall der Zustandsmeldung | Wie oft der Zustand des Sensors gesendet wird, unabhängig davon, ob etwas erkannt wurde. **Nicht gesetzt** sendet nur bei einer Erkennung | Nicht gesetzt |
| Auslösertyp | Wie der Zustand des Pins auf ein Erkennungsereignis abgebildet wird: **Hoch**, **Niedrig**, **Steigende Flanke**, **Fallende Flanke**, **Beide Flanken, Hoch** oder **Beide Flanken, Niedrig** | Hoch |
| Interner Pull-up verwenden | Den internen Pull-up-Widerstand des Pins aktivieren | Aus |

### Paxcounter-Modul

Personenzähler über Wi-Fi- und BLE-Probe-Requests. Zählt Geräte in der Nähe, indem er passiv auf Probe-Requests lauscht, die Telefone und Laptops beim Suchen nach Netzwerken senden. Nur auf ESP32-Geräten verfügbar. Die Zählungen sind ungefähr, da eine Person mehrere Geräte bei sich haben kann; das Modul eignet sich daher zur Schätzung des Besucheraufkommens an Wanderparkplätzen oder bei Veranstaltungen.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| BLE-Schwelle (dBm) | Dieselbe Grenze für BLE-Werbesignale | 0, was die Firmware als −80 dBm behandelt |
| PAX-Zähler aktiviert | Personenzählung einschalten. Wi-Fi und Bluetooth müssen auf dem Knoten beide ausgeschaltet sein, damit sie funktioniert | Aus |
| Aktualisierungsintervall | Wie oft die Zählungen gemeldet werden | — |
| WLAN-Schwelle (dBm) | Wi-Fi-Probes ignorieren, die schwächer sind als dieser Wert, damit entfernte Geräte nicht gezählt werden | 0, was die Firmware als −80 dBm behandelt |

### Statusnachrichten-Modul

Das Statusnachrichten-Modul hat keinen eigenen Modul-Bildschirm. Sie wird zusammen mit der übrigen Identität des Knotens bearbeitet, unter
[Einstellungen — Funkgerät & Benutzer](settings-radio-user#benutzerprofil).

### Mesh-Beacon-Modul

Sendet eine Einladung in dein Mesh und empfängt Einladungen von anderen. Der Eintrag erscheint nur auf Knoten mit
Firmware 2.8.0 oder neuer. Die vollständige Anleitung findest du unter
[Lokale Mesh-Erkennung](discovery).

### TAK-Modul

Integration des Team Awareness Kit für die Zusammenarbeit mit ATAK und WinTAK. Der Eintrag heißt
**TAK (ATAK)**. Zwei Bedingungen müssen erfüllt sein, bevor er in der Modulliste erscheint: Der Knoten läuft mit Firmware 2.8.0 oder neuer,
und seine **Geräterolle** unter **Einstellungen → Geräte-Konfiguration → Gerät** ist auf **TAK** oder **TAK Tracker** gesetzt.
Einrichtung und Nutzung im Detail findest du unter [TAK-Integration](tak).

## Administration

### Administration aus der Ferne

Die Fernadministration ändert die Einstellungen eines anderen Knotens über das Mesh. Der Zielknoten muss den öffentlichen Schlüssel deines Knotens als einen seiner **Admin-Schlüssel**-Einträge führen, eingestellt auf seinem Bildschirm **Einstellungen → Sicherheit**.

1. Tippe in der Knotenliste auf den Zielknoten, um seinen Detailbildschirm zu öffnen.
2. Tippe in der Karte **Administration** auf **Fernadministration**. Die App baut zuerst eine Sitzung mit dem Knoten auf und zeigt *Fernsitzung wird hergestellt…*, dann öffnet sie dessen **Einstellungen**.
3. Ändere die Konfiguration.
4. Tippe auf **Speichern** oder **Speichern & neu starten**. Die Änderungen werden über das Mesh gesendet.

### Geräteaktionen

**Einstellungen → Verwaltung** enthält einmalige Aktionen, jede hinter einem Bestätigungsdialog, der den Knoten nennt, den sie erreichen werden:

| Aktion | Was sie tut |
|---|---|
| Uhrzeit setzen | Sendet die Uhrzeit deines Telefons an den Knoten |
| Neu starten | Startet den Knoten neu |
| In DFU-Modus neu starten | Startet einen nRF52-Knoten in seinen Bootloader neu, wo er vom Mesh getrennt bleibt, bis neue Firmware geflasht oder er zurückgesetzt wird. Auf Bootloader 2.6.0 und neuer startet er nach 6 Minuten ohne Update-Aktivität die installierte Firmware. Nur für nRF52-Knoten angezeigt |
| Herunterfahren | Schaltet den Knoten aus |
| Werkseinstellungen | Setzt jede Einstellung auf den Werkszustand zurück |
| NodeDB zurücksetzen | Leert die Knotendatenbank. Dieser Dialog enthält einen Schalter **Favoriten behalten?** |

> ⚠️ **Warnung:** Werkseinstellungen löscht alle Einstellungen, Kanäle und Schlüssel und kann nicht rückgängig gemacht werden. Bevor du zurücksetzt, nutze **Konfiguration exportieren**, um die Einstellungen des Knotens zu speichern, und **Schlüssel sichern** auf dem Sicherheitsbildschirm, um seine Schlüssel zu sichern, damit du beides danach wieder herstellen kannst.

### Sicherung & Wiederherstellung

**Einstellungen → Sicherung & Wiederherstellung** schreibt die gesamte Konfiguration des verbundenen Knotens mit **Konfiguration exportieren** in eine Datei
und liest eine gespeicherte Datei mit **Konfiguration importieren** wieder ein. Einstellungen des Verkehrsmanagements werden exportiert, beim Import aber nicht angewendet.
Exportiere vor einem Zurücksetzen auf die Werkseinstellungen
oder um die Einrichtung eines Knotens auf einen anderen zu kopieren. Der Bereich wird nur für deinen eigenen Knoten angezeigt,
nicht bei der Fernadministration.

Derselbe Bereich sichert auch die eigenen Daten der App für einen Knoten: seine Nachrichten und Knoten, so wie die App sie speichert,
nicht die Einstellungen des Knotens.

- **App-Daten sichern** speichert diese Daten in einer Datei, die nach dem Knoten und dem Datum benannt ist. Sie enthält außerdem die Wanderungen mit Fotos, die gemerkten Planer-Ergebnisse, den Geräteverlauf, die gespeicherten Ausbreitungsgebiete, die importierten Kartenebenen sowie die Gespräche und das Gedächtnis des Assistenten. Beim Wiederherstellen kommen sie hinzu, andere werden nicht gelöscht (die Liste der Planer-Ergebnisse und der Verlauf desselben Geräts werden aus der Sicherung übernommen). Heruntergeladene Karten, Gelände, Gebäude und Modelle gehören nicht dazu.
- **App-Daten wiederherstellen** ersetzt die Nachrichten und Knoten der App für diesen Knoten durch eine Sicherung, nach einer Bestätigung.
  Bestätigung. Es akzeptiert ein unbeschädigtes Backup aus dieser oder einer älteren App-Version, aber nicht
  aus einer Version mit einer neueren Datenbank.
  Die Wiederherstellung wirkt, nachdem du die App neu gestartet und dich mit diesem Knoten erneut verbunden hast.

Beide trennen zuerst den Knoten, nachdem sie gefragt haben, und wirken auf die Daten des verbundenen Knotens.
Ist kein Knoten verbunden, wirken sie auf den zuletzt verbundenen Knoten. Sie bleiben deaktiviert, mit dem Hinweis
*Verbinde dich zuerst mit einem Funkgerät. Es gibt noch keine App-Daten zum Sichern oder Wiederherstellen.*, bis die App
Daten für einen Knoten gespeichert hat.

### Erweitert

**Einstellungen → Erweitert** enthält die Werkzeuge, die lokalen Zustand lesen oder umschreiben, und wird ebenfalls nur für deinen eigenen Knoten angezeigt:
**Firmware-Update** bei OTA-fähiger Hardware, **Knotendatenbank bereinigen**,
**TAK-Server**, **Lokale Mesh-Erkennung** und das **Debug-Panel**.

#### Knotendatenbank bereinigen

Entfernt Knoten aus deiner Knotendatenbank — aus der Kopie der App *und* aus der des Knotens selbst, es ist also keine reine Anzeigebereinigung.
Die beiden Filter wirken zusammen statt getrennt; der Bildschirm nennt es
*Auswahlen werden addiert*.

- **Knoten bereinigen, die zuletzt vor mehr als N Tagen gesehen wurden** — wird immer angewendet. Der Regler reicht von 7 bis
  365 Tage und beginnt bei 30; ist **Nur unbekannte Knoten bereinigen** eingeschaltet, sinkt seine Untergrenze auf 0.
- **Nur unbekannte Knoten bereinigen** — beschränkt dieselbe Bereinigung auf Knoten, die nie ihre Benutzerdaten gesendet haben.
  Die Altersgrenze gilt weiterhin zusätzlich.

Der Bildschirm listet die Knoten, die zum Löschen vorgemerkt sind, während du die Filter änderst. **Jetzt bereinigen** führt die Bereinigung
nach einer weiteren Bestätigung aus, und sie kann nicht rückgängig gemacht werden. Favoriten, ignorierte Knoten
und Knoten mit einem in den letzten sieben Tagen gehörten öffentlichen Schlüssel werden nie entfernt, egal was die Filter sagen
— deshalb kann die vorgemerkte Liste kürzer sein, als du erwartest.

#### Debug-Panel

Öffnet die Reiter **Pakete** und **App-Protokolle** zum Ansehen, Filtern und Exportieren der Diagnoseausgabe. Die vollständige Anleitung findest du unter [Debug-Protokolle](debug-logs).

### App-Einstellungen

Der Bereich **App** im Bildschirm **Einstellungen** konfiguriert die App statt des Knotens und
erscheint nur, wenn dein eigener Knoten ausgewählt ist. Er enthält der Reihe nach:

- **Analyse und Absturzberichte erlauben.** — Diagnosen ein- oder ausschalten. Nur bei der Google-Play-Version.
- **Telefonstandort an das Mesh weitergeben** — die Position dieses Telefons teilen, wenn der Knoten kein GPS-Signal hat.
  Dafür ist der genaue Standort nötig: Ist nur der ungefähre Standort erlaubt, fragt das Einschalten nach dem genauen Standort.
  Solange das Telefon still liegt, ruht sein GPS: Nach drei Fixes hintereinander im selben Bereich, mit der Genauigkeit, mit der dein Knoten seine Position teilt, fragt die App nicht mehr nach dem Standort, bis sich das Telefon bewegt, und der Knoten sendet weiter die letzte Position. Das GPS bleibt an, wenn kein Kanal eine Position teilt, mit voller Genauigkeit, bei der Rolle Lost and Found oder auf einem Telefon ohne Bewegungssensor.
- **Kompakte Kodierung für Kyrillisch** — wie ähnlich aussehende Zeichen in Namen behandelt werden.
- **Sprache**, **Design** und **Einheiten**. Neben Hell, Dunkel und Dynamisch bietet **Design** zwei **Schwarz-Weiß-Designs** (hell: weißer Hintergrund und dunkler Text, dunkel: schwarzer Hintergrund und heller Text). In ihnen ist das Innere der App in Grautönen gehalten, einschließlich Signal, Diagrammen, Knotenfarben und Karte. Dialoge und Menüs können noch einige Farben zeigen. **Einheiten** ist metrisch, imperial oder folgt dem System und
  ist der Eintrag, zu dem [Einheiten & Region](units-and-locale) führt.
- **Vollständige Zeitstempel der Nachrichten anzeigen**.
- **Limit des Gerätedatenbank-Caches**, der festlegt, wie viele Datenbanken von Funkgeräten auf diesem Gerät bleiben. Über dem Limit wird die Datenbank des zuletzt genutzten Funkgeräts gelöscht, einschließlich der Nachrichten.
- **Reichweitentest-Pakete exportieren**, **Alle Pakete exportieren** und **Knotendatenbank exportieren**. Die beiden Paketdateien enden mit den Spalten **link**, **connected** und **replay**: wie das Funkgerät verbunden war, wann diese Verbindung begann und ob das Funkgerät das Paket empfangen hat, bevor die App verbunden war. Sie sind bei Zeilen leer, die von einer Version vor 2.8.7 protokolliert wurden.
- **Knotenlayout** — wie viele Details jede Zeile der Knotenliste zeigt.
- **Wi-Fi-Einrichtung für mPWRD-OS** — siehe [Verbindungen](connections).
- **Nachrichtenfilter** — blendet eingehende Nachrichten aus, die Wörter enthalten, die du auflistest.
  Ohne eingetragene Wörter bewirkt er nichts.
- **System-KI** — erscheint nur dort, wo App-Funktionen verfügbar sind; siehe
  [App-Funktionen](app-functions).

Ein Bereich **Berechtigungen** steht über **App**, damit jemand, der eine Berechtigung beim Einrichten übersprungen hat,
dorthin zurückkommt. **Informationen** steht darunter, mit **Einführung anzeigen**,
**App-Benachrichtigungen**, **Systemeinstellungen**, **Über**, der App-Version und **Chirpy Hop**,
dem Lauf-Spiel. **Hilfe & Dokumentation** schließt den Bildschirm ab.

### Über

**Einstellungen → Über** zeigt die eigene Identität der App statt der des Knotens, in drei Abschnitten:

- **Was ist MT_SW?** — eine kurze Beschreibung des Projekts.
- **Apps** — öffnet sich mit **Hardware nötig?**, einem wechselnden Karussell beliebter Geräte, das zu den Bezugsquellen verlinkt.
  Außerdem listet er das GitHub-Repository, die laufende App-Version und
  **Danksagungen** (siehe den nächsten Abschnitt).
- **Projektinformationen** — Links zur Website, zu dieser Dokumentation und zur GNU GPL v3,
  unter der die App veröffentlicht wird.

Die Fußzeile nennt das Urheberrecht und dass die App freie Software ohne Gewährleistung ist, die du
unter derselben Lizenz weitergeben darfst.

### Danksagungen

Über **Über** erreichbar, listet dieser Bereich jede Open-Source-Bibliothek auf, die die App enthält, mit ihrer Lizenz,
beim Build von AboutLibraries erzeugt.

### Fehlerbehebung bei Fernadministration

- **„Knoten nicht erreichbar — versuche es erneut oder geh näher heran.“** Das Ziel ist möglicherweise außer Reichweite oder offline, oder es führt den öffentlichen Schlüssel deines Knotens nicht als Admin-Schlüssel. Prüfe die Einträge **Admin-Schlüssel** auf dem Zielknoten.
- **„Verbinde dich mit einem Funkgerät, um entfernte Knoten zu verwalten.“** Dein eigener Knoten ist nicht verbunden. Verbinde ihn auf dem Bildschirm [Verbindungen](connections) erneut.
- **Änderungen wirken nicht** — manche Einstellungen brauchen einen Neustart. Versuche nach dem Speichern die Aktion Neu starten.

## Verwandte Themen

- [Einstellungen — Funkgerät & Benutzer](settings-radio-user) — grundlegende Einstellungen des Knotens und des Benutzerprofils
- [Referenz der Modulkonfiguration](https://meshtastic.org/docs/configuration/module) — ausführliche Modul-Dokumentation auf meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — häufige Fragen auf meshtastic.org
