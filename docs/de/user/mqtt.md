---
title: MQTT
parent: Benutzerhandbuch
nav_order: 11
last_updated: 2026-12-26
description: Dein Mesh mit dem Internet verbinden — Einrichtung des MQTT-Brokers, Verschlüsselungsebenen und Kartenmeldung.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT verbindet dein Mesh-Netzwerk mit dem Internet und ermöglicht so Kommunikation über die Reichweite des Funks hinaus.

## Überblick

Das MQTT-Modul verbindet deinen Knoten mit einem MQTT-Broker. Damit wird Folgendes möglich:
- Nachrichten erreichen Knoten in anderen physischen Meshes über das Internet
- Integration mit Smart-Home- und Überwachungssystemen
- Veröffentlichung von Knotenpositionen auf der öffentlichen Mesh-Karte
- Eigene Datenverarbeitungsketten für Protokollierung und Warnungen

## So funktioniert es

```text
[Dein Knoten] → Funk → [Gateway-Knoten mit WLAN] → MQTT-Broker → [Entferntes Gateway] → Funk → [Entfernter Knoten]
```

Ein Gateway-Knoten mit Internetzugang (WLAN oder Ethernet) veröffentlicht Mesh-Nachrichten in einem MQTT-Thema. Entfernte Gateways, die dasselbe Thema abonniert haben, speisen diese Nachrichten in ihr lokales Mesh ein.

## Konfiguration

### MQTT aktivieren

1. Öffne **Einstellungen → Modulkonfiguration → MQTT**.
2. Schalte **MQTT aktiviert** ein.
3. Konfiguriere die Verbindung zum Broker:

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| **Adresse** | Hostname des MQTT-Brokers. Leer bedeutet der öffentliche Broker | mqtt.meshtastic.org |
| **Benutzername** | Anmeldung am Broker | meshdev |
| **Passwort** | Anmeldung am Broker | large4cats |
| **Verschlüsselung aktiviert** | Veröffentlichte Pakete bleiben mit dem Kanalschlüssel verschlüsselt | Aktiviert |
| **JSON-Ausgabe aktiviert** | Nur sichtbar für einen Knoten mit einer Firmware älter als 2.8 oder solange die Einstellung noch an ist. Siehe [Nachrichtenformate](#nachrichtenformate) | Deaktiviert |
| **TLS aktiviert** | Gesicherte Verbindung zum Broker | Deaktiviert |
| **Root-Thema** | Basisthema für Nachrichten. Buchstaben aller Schriften sind erlaubt. Ein leeres Feld verwendet den Firmware-Standard | `msh`, das der Knoten zu `msh/<REGION>` umschreibt, sobald du eine Region setzt, während er den öffentlichen Broker verwendet |
| **MQTT-Client-Proxy** | MQTT über die verbundene App weiterleiten | Deaktiviert |
| **Kartenmeldung** | Position an die öffentliche Karte melden | Deaktiviert |

Ein Root-Thema, das der Knoten ablehnen würde, färbt das Feld rot und blockiert **Speichern**: Leerzeichen oder Steuerzeichen, `+` oder `#`, ein abschließender Schrägstrich, zwei Schrägstriche hintereinander oder ein letztes Segment `2`. Das Feld nimmt höchstens 31 Byte auf (æ, ø und å zählen doppelt) und ignoriert weitere Eingaben.

### Verbindungsstatus und Verbindungstest

Oben im MQTT-Einstellungsbildschirm steht der Status des Relais, das diese App betreibt: **Verbunden**,
**Verbindung wird hergestellt…**, **Verbindung wird erneut hergestellt…**, **Getrennt**
oder **Inaktiv**. Er zeigt **Inaktiv** immer dann, wenn die App nicht weiterleitet.
Das ist der normale Fall, wenn ein Knoten den Broker über sein eigenes WLAN oder Ethernet
erreicht. Die eigene Verbindung des Knotens zum Broker wird hier nicht angezeigt.

Akzeptiert der Broker die Verbindung, verweigert aber ein Abonnement, nennt der Status die abgelehnten
Themen und den Grund des Brokers: *Verbunden, aber der Broker hat alle Themen abgelehnt*,
wenn nichts gewährt wurde, oder *Verbunden, aber der Broker hat abgelehnt*, gefolgt von den Themen,
wenn nur einige abgelehnt wurden. Meist liegt die Ursache in der Zugriffsliste des Brokers.

**Verbindung testen** prüft den Broker, bevor du die Einstellungen auf den Knoten überträgst, und unterscheidet
die Fehlerarten: der Hostname wird nicht aufgelöst, die TCP-Verbindung wird abgelehnt, TLS schlägt fehl, der
Versuch läuft in eine Zeitüberschreitung oder der Broker weist deine Anmeldedaten mit einem Grund zurück.

Auf dem Desktop funktioniert ein Broker, dessen Zertifikat von einer privaten Zertifizierungsstelle stammt,
sobald das Betriebssystem dieser Stelle vertraut. Starte die App nach dem Hinzufügen der Stelle neu.

In der Web-App erreicht der Browser einen Broker nur über WebSocket. Bei einer reinen Broker-Adresse,
auch dem Standard `mqtt.meshtastic.org`, brechen **Verbindung testen** und **Themen in deiner Nähe
finden** mit der Meldung „Ein Browser erreicht MQTT nur über WebSocket. Setze die Broker-Adresse
auf seine wss://-URL.“ ab. Dasselbe gilt für den Status, sobald **MQTT-Client-Proxy** die App als
Relais nutzt; ohne ihn bleibt der Status **Inaktiv**. Das betrifft nur die Verbindung, die die App
selbst aufbaut; erreicht ein Knoten den Broker über sein eigenes WLAN, ist das nicht betroffen.

### Themen in deiner Nähe finden

Das Regionsthema (`msh/US`) trägt jedes Gateway in der Region. **Themen in deiner Nähe finden**
unter dem Feld für das Root-Thema hört eine Minute lang auf den Broker und listet die engeren
Root-Themen in deiner Umgebung auf, mit der Anzahl der Knoten, die auf jedem gehört wurden.

- **In deiner Nähe** listet zuerst die Region auf, dann das Land, wenn der Broker es in Gebrauch zeigt (`msh/EU_868/DE`), dann dein Bundesland
  oder deine Provinz und deine Stadt. Diese Namen stammen aus der Position des Knotens oder, falls nicht vorhanden, aus dem Standort
  des Telefons oder Computers, den du verwendest. Ortsnamen kommen vom Geocoder dieses Geräts, sofern es einen hat (Android). Dieser kann
  sie online nachschlagen. Der Standort selbst gelangt nie zum Broker. Gemeinschafts-Roots, deren Namen nicht verraten, wo sie liegen (`msh/US/DMV`),
  folgen, wenn sie dein Gebiet bedienen. Sie stammen aus einem Verzeichnis, das die App von der Meshtastic API aktualisiert.
- **Aktive Themen** listet jedes andere gehörte Root auf. Roots in deinem Bundesland oder
  deiner Stadt kommen zuerst, danach Roots in den Nachbarbundesländern, dann der Rest.
- **Eigenes Thema** nimmt jedes Root an, das der Knoten akzeptiert: bis zu 31 Byte (Buchstaben wie æ, ø und å zählen
  doppelt), kein abschließender Schrägstrich, kein `+` und kein `#`. Vorschläge behalten die Buchstaben deines Ortes
  bei, daher wird ein Root wie `msh/EU_868/NO/Østlandet` so angeboten und gespeichert, wie es geschrieben ist.

Der Finder abonniert nur und veröffentlicht nichts. Ein gewähltes Thema füllt das Feld für das Root-Thema
aus, und bis du speicherst, gelangt nichts zum Knoten. Dafür muss die LoRa-Region eingestellt
sein. Ohne Standort oder auf dem Desktop listet er trotzdem die Region und jedes Root, das er hört.

### MQTT-Proxy in dieser App

Hat dein Knoten keinen eigenen Internetzugang, kann er die App als MQTT-Gateway nutzen. Schalte **MQTT aktiviert** und **MQTT-Client-Proxy** in der Modulkonfiguration ein. Die App leitet dann den MQTT-Verkehr zwischen Knoten und Broker über die Internetverbindung deines Telefons oder Computers weiter.

Der Schalter **MQTT-Proxy in dieser App** oben im MQTT-Einstellungsbildschirm zeigt, ob dieses Relais läuft, und lässt dich es sofort abschalten oder neu starten, ohne die MQTT-Konfiguration des Knotens zu bearbeiten und erneut zu speichern. Enthält ein Root-Thema `+` oder `#`, stoppt das Relais mit **MQTT gestoppt: Das Root-Thema enthält + oder #. Entferne es in den MQTT-Einstellungen.** Entferne das Zeichen, speichere die MQTT-Einstellungen und schalte das Relais wieder ein, sobald der Knoten sich neu verbunden hat.

Unter Android hält die App das Telefon wach, solange der Relay mit dem Broker verbunden ist, damit Nachrichten auch bei ausgeschaltetem Bildschirm weitergeleitet werden. Das verbraucht mehr Akku. Schalte den Schalter aus, wenn du den Relay nicht brauchst.

### Öffentlicher Standard-Broker

Die Community betreibt einen öffentlichen Broker unter `mqtt.meshtastic.org`. Er ist für den allgemeinen Gebrauch und zum Testen gedacht.

Wenn diese App MQTT für den Knoten weiterleitet, verwenden Verbindungen zu diesem Broker immer TLS auf Port 8883, auch wenn **TLS aktiviert** aus ist. Diese Hochstufung stammt von der App selbst, und der Schalter weist darauf hin. Ein Knoten, der den Broker über sein eigenes WLAN oder Ethernet erreicht, erzwingt nichts: Er verwendet **TLS aktiviert** so, wie es gespeichert ist. Schalte es also selbst ein, sonst verbindet sich der Knoten unverschlüsselt über Port 1883. Bei jedem anderen Broker entscheidet der Schalter in beiden Fällen. Ein Port, der in der Adresse steht, etwa `broker.example.com:8884`, bleibt erhalten. Ohne Angabe verwendet TLS Port 8883 und unverschlüsselte Verbindungen Port 1883.

> 🔒 **Datenschutz:** Nachrichten auf dem öffentlichen Broker kann jeder lesen, der sie abonniert hat. Verwende für private Kommunikation immer die Kanalverschlüsselung.

### Eigener Broker

Für mehr Datenschutz und Kontrolle kannst du deinen eigenen MQTT-Broker betreiben:
- Mosquitto (schlank, Open Source)
- HiveMQ
- EMQX

Richte deinen Knoten mit passenden Anmeldedaten auf deinen eigenen Broker aus.

## Kartenmeldung

Ist **Kartenmeldung** eingeschaltet, veröffentlicht dein Knoten regelmäßig einen Kartenbericht an den Broker. Der Bericht wird unverschlüsselt gesendet, unabhängig davon, welche Schlüssel deine Kanäle verwenden. Er enthält deine Knoten-ID, den langen und kurzen Namen, eine ungefähre Position, das Hardwaremodell, die Rolle, die Firmware-Version, die LoRa-Region, das Modem-Preset und den Namen des Hauptkanals.

Schaltest du sie ein, erscheint eine Einwilligungskarte. Aktiviere **Ich stimme zu.** und wähle ein **Intervall für die Kartenveröffentlichung** von einer Stunde oder mehr. Der Bildschirm speichert erst, wenn du das getan hast. Ein Schieberegler ohne eigene Beschriftung stellt die Genauigkeit der Position von 12 bis 15 ein. Die App zeigt die daraus folgende Genauigkeit als ±-Entfernung an, sodass du einen ungefähren statt eines genauen Standorts veröffentlichen kannst.

Berichte erscheinen auf [meshmap.net](https://meshmap.net) und ähnlichen Karten der Community.

> 🔒 **Datenschutz:** Ein Kartenbericht kann von jedem gelesen werden, der den Broker abonniert hat. Lass **Kartenmeldung** aus, wenn du deinen ungefähren Standort nicht veröffentlichen willst.

## Uplink und Downlink

| Richtung | Beschreibung |
|-----------|-------------|
| **Uplink** | Nachrichten vom Mesh → MQTT-Broker |
| **Downlink** | Nachrichten vom MQTT-Broker → Mesh |

Uplink und Downlink sind Einstellungen pro Kanal, nicht Einstellungen des MQTT-Moduls. Öffne **Einstellungen → Kanäle**, tippe auf den Kanal und nutze **MQTT-Uplink aktiviert** und **MQTT-Downlink aktiviert**. Jeder Kanal, den du nach außen weiterleiten willst, braucht Uplink, und jeder Kanal, in den MQTT-Verkehr eingespeist werden soll, braucht Downlink.

## Nachrichtenformate

Gateways veröffentlichen Pakete als binäre Mesh-Protobufs im Thema `/2/e/`. Diese Form nutzt die Brücke zwischen Knoten im Mesh.

Firmware 2.7 und älter kann außerdem menschenlesbares JSON im Thema `/2/json/` für Verbraucher außerhalb des Meshes veröffentlichen, etwa für Dashboards und Smart-Home-Systeme, wenn `json_enabled` eingeschaltet ist. Firmware 2.8 hat die JSON-Unterstützung entfernt und ignoriert das Feld. Die App zeigt **JSON-Ausgabe aktiviert** nur für einen Knoten mit älterer Firmware oder solange die Einstellung noch an ist. Ist sie an, abonniert der MQTT-Proxy der App außerdem das Thema `/2/json/` und dekodiert diese Daten.

## Verschlüsselung und Datenschutz

Das mehrstufige Verschlüsselungsmodell im Überblick:

1. **Kanalverschlüsselung** geschieht im Mesh *vor* MQTT. Hat dein Kanal einen PSK, ist die MQTT-Nutzlast bereits verschlüsselt. Der Broker und alle Abonnenten sehen nur den Geheimtext.
2. **Verschlüsselung aktiviert** (die Moduleinstellung) legt fest, welche Kopie des Pakets das Gateway veröffentlicht. Es ist keine zusätzliche Ebene. Ist sie an, erhält der Broker das Paket weiterhin mit deinem Kanalschlüssel verschlüsselt. Ist sie aus, veröffentlicht das Gateway das entschlüsselte Paket, und jeder Abonnent des Themas liest deine Nachrichten im Klartext. Schalte sie nur aus, wenn du den Broker selbst betreibst und für ein Dashboard unverschlüsselte Nutzdaten willst.
3. **TLS** verschlüsselt die TCP-Verbindung zum Broker selbst und verhindert das Mitlesen im Netzwerk.

> 🔒 **Sicherheit:** Der öffentliche Standardkanal hat einen bekannten Schlüssel. Nachrichten auf dem Standardkanal, die über MQTT gesendet werden, sind praktisch **unverschlüsselt**, jeder kann sie entschlüsseln. Verwende für private Kommunikation immer einen eigenen PSK.

## Empfehlungen

- Verwende Kanalverschlüsselung (PSK) auf Kanälen, die zu MQTT überbrücken
- Aktiviere MQTT nicht auf einem Knoten ohne eigenen Internetzugang, es sei denn, **MQTT-Client-Proxy** ist eingeschaltet. Der Knoten stellt Nachrichten, die er nicht senden kann, in eine Warteschlange und verschwendet Speicher
- Verwende für sensible Einsätze einen eigenen Broker
- Achte auf die Sendezeit, wenn du Nachrichten aus stark genutzten MQTT-Themen in das Mesh einspeist. Jede eingespeiste Nachricht belegt Funkzeit in deinem lokalen Mesh
- Erwäge reinen Uplink, wenn du dein Mesh nur aus der Ferne beobachten willst, ohne Nachrichten zurückzuspeisen

## Fehlerbehebung

### MQTT verbindet sich nicht

- **WLAN prüfen** — das Gateway braucht eine aktive Internetverbindung (WLAN oder Ethernet). MQTT funktioniert nicht über die LoRa-Funkstrecke selbst.
- **Anmeldedaten prüfen** — bei falschen Anmeldedaten schlagen die meisten Broker stillschweigend fehl. Prüfe auf nachgestellte Leerzeichen.
- **Firewall** — Port 1883 (MQTT) oder 8883 (MQTT über TLS) muss erreichbar sein. Manche Netzwerke erlauben nur Webverkehr (Ports 80 und 443).
- **DNS-Auflösung** — verwendest du einen eigenen Broker-Hostnamen, prüfe, ob der Knoten ihn auflösen kann. Versuche die IP-Adresse des Brokers direkt.

### Nachrichten werden nicht überbrückt

- **Uplink- und Downlink-Einstellungen prüfen** — ist nur Uplink aktiv, fließen Nachrichten vom Mesh zu MQTT, aber nicht zurück. Aktiviere Downlink auf dem empfangenden Gateway.
- **Kanal stimmt nicht überein** — beide Gateways müssen denselben Kanal mit demselben PSK verwenden. Bei Abweichung sind die Nachrichten mit verschiedenen Schlüsseln verschlüsselt und erscheinen als Kauderwelsch.
- **Thema stimmt nicht überein** — beide Gateways müssen exakt dasselbe Root-Thema verwenden. Auf dem öffentlichen Broker schreibt das Setzen einer Region ein Standard-Root zu `msh/<REGION>` um (zum Beispiel `msh/US`). Gateways in verschiedenen Regionen finden sich daher nicht, bis du beiden dasselbe explizite Root gibst. Firmware 2.8.0 und älter schreiben außerdem ein Root, das mit `msh` beginnt, auf einem eigenen Broker um.
- **Ignore MQTT ist aktiv** — in einer Region mit Begrenzung der Sendezeit schaltet der Knoten beim Setzen der Region **Ignore MQTT** (LoRa-Konfiguration, **Erweitert**) ein und verwirft dann jedes Paket, das per MQTT bei ihm angekommen ist. Schalte es auf den empfangenden Knoten aus, nicht nur auf dem Gateway.
- **OK to MQTT ist aus** — auf einem öffentlichen Broker gibt ein Gateway die Pakete anderer Knoten nur dann per Uplink weiter, wenn der sendende Knoten **OK to MQTT** (LoRa-Konfiguration, **Erweitert**) eingeschaltet hat. Deine eigene Kommunikation wird in jedem Fall überbrückt, die deiner Nachbarn erst, wenn sie zustimmen.

## Verwandte Themen

- [Einstellungen — Module & Admin](settings-module-admin) — Referenz zur MQTT-Modulkonfiguration
- [Nachrichten & Kanäle](messages-and-channels) — Kanalverschlüsselung und PSK-Einrichtung
- [MQTT-Integrationsanleitung](https://meshtastic.org/docs/software/integrations/mqtt) — ausführliche MQTT-Dokumentation auf meshtastic.org
