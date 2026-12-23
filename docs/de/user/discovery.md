---
title: Lokale Mesh-Erkundung
parent: Benutzerhandbuch
nav_order: 12
last_updated: 2026-11-20
description: Dein Mesh-Netzwerk erkunden — der Scanner für die lokale Mesh-Erkundung, Traceroute-Pfade, Nachbarkarten und Werkzeuge zur Knotenerkennung.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Lokale Mesh-Erkundung

Die Erkundungswerkzeuge helfen dir zu verstehen, **wie** dein Mesh-Netzwerk verbunden ist: welche Knoten sich gegenseitig hören, welche Wege Nachrichten nehmen und wo Engpässe oder schwache Verbindungen liegen.

Die App bietet zwei sich ergänzende Vorgehensweisen:

- **Lokale Mesh-Erkundung (Scanner)** — ein automatischer Modus, der deinen verbundenen Knoten durch verschiedene LoRa-Voreinstellungen schaltet, auf jeder lauscht und einstuft, welche Voreinstellung an deinem Standort am besten funktioniert.
- **Manuelle Erkundung** — Traceroute, Nachbarinfo und die Knotenliste, die du jederzeit nutzen kannst, um bestimmte Wege und die Topologie zu untersuchen.

## Lokale Mesh-Erkundung (Scanner)

Die lokale Mesh-Erkundung ist ein eigener Scanmodus, der dir hilft, die beste LoRa-Modem-Voreinstellung für deinen Standort zu finden und zu sehen, welche Knoten auf jeder Voreinstellung aktiv sind. Er schaltet deinen verbundenen Knoten durch eine oder mehrere von dir gewählte Voreinstellungen, verweilt auf jeder — hört eine festgelegte Zeit zu, um Pakete zu sammeln — und wertet die Ergebnisse dann aus und ordnet sie.

Verbinde deinen Knoten und öffne danach **Einstellungen → Erweitert → Lokale Mesh-Erkundung**. Unter Android erscheint der Bereich **Erweitert** nur bei einem lokal verbundenen Knoten, nie bei der Fernadministration, und bleibt ausgegraut, bis die App die Konfiguration des Knotens fertig gelesen hat. Auf einem verwalteten Gerät sind seine Einträge deaktiviert, außer **Debug-Panel**, das App-lokale Logs liest und verfügbar bleibt. Am Desktop hat die lokale Mesh-Erkundung einen eigenen Eintrag im Bildschirm Einstellungen, ohne diese Sperre.

Die Erkundung ändert die LoRa-Einstellungen deines Knotens während des Scans und stellt danach deine ursprüngliche Konfiguration wieder her.

Jede Voreinstellung wird im öffentlichen Mesh gescannt: die Standard-Frequenzposition für diese Voreinstellung, dekodiert mit dem öffentlichen Standardkanal. Nutzt dein Knoten eine eigene Frequenzposition, scannt der Scan die Standardposition und setzt deine Position am Ende wieder ein. Hat dein Hauptkanal einen eigenen Namen oder Schlüssel, schaltet der Scan ihn vor der ersten Voreinstellungsänderung auf den öffentlichen Standardkanal und stellt deinen Kanal wieder her, wenn der Scan endet — egal ob er fertig ist, du ihn stoppst oder er fehlschlägt. Kanalwechsel starten den Knoten nicht neu, daher geschieht das sofort am Anfang und am Ende des Scans.

### Einen Scan einrichten

Konfiguriere vor dem Start diese Bedienelemente:

| Bedienelement | Beschreibung |
|---------|-------------|
| **LoRa-Voreinstellungen** | Wähle eine oder mehrere Voreinstellungen zum Scannen. Die Erkundung verweilt nacheinander auf jeder ausgewählten Voreinstellung. |
| **Verweilzeit** | Zeit zum Zuhören auf jeder Voreinstellung. Wähle aus 1, 5, 15, 30, 45, 60, 90, 120 oder 180 Minuten. Längere Verweilzeiten sammeln mehr Pakete und ergeben ein klareres Bild, dauern aber länger. |
| **Bildschirm wach halten** | Hält das Display für den Scan an. Der Scan selbst hält während seines gesamten Laufs eine CPU-Wachsperre und zeigt eine Benachrichtigung **Scanne LoRa-Voreinstellungen…**, damit er auch bei ausgeschaltetem Bildschirm oder im Hintergrund weiter Daten sammelt. |

Die Schaltfläche **Scan starten** bleibt deaktiviert, bis der Scan laufen kann, und erklärt dabei, warum. Häufige Gründe für eine Sperre:

- Der Knoten ist **nicht verbunden**.
- Es sind **keine Voreinstellungen** zum Scannen ausgewählt.
- Die gewählte Voreinstellung nutzt **2,4 GHz**, was deine Hardware nicht unterstützt.

### Live-Fortschritt

Während ein Scan läuft, zeigt die Erkundung seine aktuelle Phase:

| Phase | Was passiert |
|-------|------------------|
| **Scan wird vorbereitet** | Deine aktuelle LoRa-Konfiguration und dein Hauptkanal werden gesichert, und der Scan wird vorbereitet. |
| **Wechsel zu \<Voreinstellung\>** | Der Knoten wird auf die nächste zu testende Voreinstellung umgestellt. |
| **Neuverbindung auf \<Voreinstellung\>** | Die Verbindung wird nach dem Voreinstellungswechsel wiederhergestellt. |
| **Verweilen auf \<Voreinstellung\>** | Es wird auf der aktuellen Voreinstellung gelauscht, um Pakete zu sammeln, mit einem Countdown bis zum nächsten Schritt. |
| **Ergebnisse werden ausgewertet** | Die gesammelten Pakete werden verarbeitet und die Voreinstellungen eingeordnet. |
| **Heimat-Voreinstellung wird wiederhergestellt** | Deine ursprüngliche LoRa-Konfiguration wird wieder eingestellt. |
| **Scan wird abgebrochen** | Du hast **Scan stoppen** getippt; Teilergebnisse werden gespeichert, bevor die ursprüngliche Voreinstellung wiederhergestellt wird. |
| **Scan fehlgeschlagen: \<Grund\>** | Der Scan konnte nicht weiterlaufen — meist, weil der Knoten nach einem Voreinstellungswechsel nicht innerhalb einer Minute zurückkam. Die bisher gesammelten Ergebnisse werden gespeichert, und die ursprüngliche Voreinstellung wird automatisch wiederhergestellt. |

![Verweil-Countdown mit der verbleibenden Zeit auf der aktuellen Voreinstellung](../../assets/screenshots/discovery_dwell_progress.png)

Wird ein Scan unterbrochen — die App wird geschlossen oder der Knoten verschwindet —, stellt die App deine ursprüngliche Voreinstellung und deinen Hauptkanal wieder her, sobald sie sich das nächste Mal mit diesem Knoten verbindet, und sagt dir Bescheid. Verbinde denselben Knoten erneut, damit das geschieht. Bis dahin bleibt der Knoten auf der Voreinstellung und dem Kanal, auf die ihn der Scan hinterlassen hat.

### Die Ergebnisse lesen

Wenn der Scan fertig ist, zeigt die Erkundung für jede getestete Voreinstellung eine Ergebniskarte sowie eine Gesamtzusammenfassung.

![Ergebniskarte pro Voreinstellung mit Rangfolge und gesammelten Messwerten](../../assets/screenshots/discovery_preset_result.png)

Die Messwerte umfassen:

| Messwert | Was er dir sagt |
|--------|-------------------|
| HF-Zustand | Gesamtqualität der Funkumgebung auf dieser Voreinstellung. |
| Kanalauslastung | Wie ausgelastet der Funkkanal während des Verweilens war. |
| Sendezeit | Beobachtete Sendezeit. |
| Direkt vs. weitergeleitete Knoten | Wie viele Mesh-Knoten direkt bzw. über ein Relais gehört wurden. |
| Fehlerhafte / doppelte Pakete | Anzahl beschädigter und wiederholter Pakete, ein Hinweis auf Überlastung oder Störung. |

Weitere Funktionen in den Ergebnissen:

- **Scanverlauf** — gespeicherte Sitzungen, die du erneut ansehen kannst; vergangene Scans anzeigen oder löschen.
- **Erkundungskarte** — eine Karte der Knoten, die beim Scan gefunden wurden.
- **Berichtsexport** — einen Bericht als PDF auf Android oder als Text auf anderen Plattformen exportieren.

In **Google Play**-Builds kann die Erkundung eine KI-Zusammenfassung deiner Ergebnisse auf dem Gerät erstellen (Gemini Nano). FOSS-Builds nutzen immer die algorithmische Zusammenfassung, da diese Variante die proprietäre ML-Kit-Abhängigkeit weglässt. So liefert jeder Build eine lesbare Auswertung des Scans.

## Mesh-Leuchtfeuer

Das Mesh-Leuchtfeuer lässt Knoten andere einladen, ihrem Mesh beizutreten. Ein Leuchtfeuer-Knoten sendet regelmäßig eine Einladung — optional mit Kanal, Region und Modem-Voreinstellung —, die nahe Knoten auch hören können, bevor sie eine gemeinsame Konfiguration haben.

Einrichten unter **Einstellungen → Modulkonfiguration → Mesh-Leuchtfeuer**. Der Eintrag erscheint nur bei Knoten mit Firmware 2.8.0 oder neuer. Eine nur lesbare Zeile **Region** oben im Bildschirm zeigt die Region, die das Leuchtfeuer ankündigt: Diese Region und die Voreinstellung sind immer die, die der Knoten selbst nutzt. So kann ein Leuchtfeuer niemanden auf Einstellungen einladen, die dein Knoten nicht verwendet.

- **Auf Leuchtfeuer hören** — Einladungen empfangen, die andere Knoten senden.
- **Ein Leuchtfeuer senden** — dieses Mesh regelmäßig nahen Knoten ankündigen, mit optionaler **Nachricht** von bis zu 60 Byte, einem **Sendeintervall**, das aus festen Intervallen zwischen 1 und 72 Stunden gewählt wird, und einem **angebotenen Kanal** aus den eigenen Kanälen deines Knotens. Der angebotene Kanal ist Pflicht und standardmäßig dein Hauptkanal. Bei Fernadministration bietet die Auswahl nur den Hauptkanal an.
- **Sendeziele** — wohin das Leuchtfeuer tatsächlich sendet. Die Liste enthält immer mindestens eine Zeile: Die erste ist die eigene Sendung des Leuchtfeuers, keine zusätzliche. Jede Zeile wählt einen **Kanal** und eine **Sendevoreinstellung**. **Ziel hinzufügen** hängt eine Zeile an, **Ziel entfernen** löscht eine. Wird die letzte Zeile entfernt, wird sie durch eine neue Standardzeile ersetzt, statt die Liste zu leeren.

Zwei Bedingungen blockieren die Einrichtung des Leuchtfeuers:

- **Der Knoten hat keine Region.** Der Bildschirm zeigt nur *Lege die Region deines Funkgeräts fest, bevor du ein Leuchtfeuer einrichtest.* Stelle zuerst die Region unter **Einstellungen → LoRa** ein.
- **Der Knoten nutzt eigene LoRa-Einstellungen.** Ein Leuchtfeuer kündigt eine Modem-Voreinstellung an, damit andere beitreten können. Ein Knoten mit ausgeschaltetem **Voreinstellung verwenden** hat also keine Standard-Voreinstellung anzubieten. In diesem Zustand lässt sich **Ein Leuchtfeuer senden** ausschalten, aber nicht einschalten, und die Sendeeinstellungen sind nur lesbar. Das Hören auf Leuchtfeuer ist davon nicht betroffen.

Empfangene Einladungen erscheinen auf dem Bildschirm Erkundung als Karten **Mesh-Einladungen**. Jede Karte zeigt die Nachricht des Absenders sowie den angebotenen Kanal, die Region, die Voreinstellung und die Signalqualität, mit diesen Aktionen:

- **Beitreten** — auf den angebotenen Kanal und die Voreinstellung wechseln (stimmt den Knoten um und startet ihn neu). Passt das Angebot zu deiner aktuellen Frequenzposition, fügt die Aktion **Kanal hinzufügen** ihn ohne Neustart hinzu.
- **Erkunden** — einen Scan der Erkundung mit der angebotenen Voreinstellung starten, damit du dieses Mesh vor dem Beitritt untersuchen kannst (nur sichtbar, wenn das Leuchtfeuer eine Voreinstellung anbietet).
- **Verwerfen** — die Einladung ignorieren.

Kanäle, die Leuchtfeuer ankündigen, erscheinen außerdem in der Scan-Einrichtung unter **Leuchtfeuer-Kanäle** — wähle einen aus, um ihn als Scanziel aufzunehmen.

Eine Einladung zu einem Mesh, in dem dein Knoten bereits ist, wird unterdrückt: keine Karte, keine Benachrichtigung und kein Eintrag unter **Leuchtfeuer-Kanäle**. Ein Kanal gilt nur dann als bereits vorhanden, wenn sowohl Name als auch Schlüssel mit einem Kanal deines Knotens übereinstimmen. Gleicher Name mit anderem Schlüssel ist ein anderes Mesh, daher erreicht dich diese Einladung trotzdem.

## Manuelle Erkundung

Die folgenden Werkzeuge stehen dir jederzeit in der Knotenliste und in den Knotendetails zur Verfügung. Nutze sie, um bestimmte Wege zu untersuchen und ein Topologiebild aufzubauen, ergänzend zu einem vollständigen Scan oder anstelle davon.

### Traceroute

Traceroute zeigt den genauen Weg, den eine Nachricht von deinem Knoten zu einem anderen Knoten im Mesh nimmt. Deshalb ist es das erste Werkzeug, wenn du Verbindungsprobleme eingrenzen willst.

#### Eine Traceroute ausführen

1. Öffne **Knoten** und tippe auf den Knoten, den du verfolgen willst.
2. Suche auf der Detailseite des Knotens **Traceroute** im Abschnitt **Telemetrie** und tippe auf dessen Anfrage-Schaltfläche. Sobald ein Ergebnis eintrifft, öffnet eine zweite Schaltfläche in derselben Zeile das Traceroute-Protokoll, in dem jeder Hop mit seiner Signalqualität aufgelistet ist.

#### Die Ergebnisse lesen

Ein Traceroute-Ergebnis sieht so aus:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Jede `⇊`-Zeile zwischen zwei Knoten ist ein Relais-Hop, und der SNR auf dieser Zeile ist die Qualität nur dieses Abschnitts. Die App färbt ihn nicht nach einem festen Wert, sondern nach der Demodulationsschwelle der verwendeten Voreinstellung: grün über der Schwelle, gelb bis 5,5 dB darunter, orange bis 7,5 dB, und rot darunter. Die Schwelle liegt bei Short Fast bei −7,5 dB und verbessert sich pro Spreizfaktor-Stufe um 2,5 dB, bei Long Fast liegt sie daher bei −17,5 dB — derselbe SNR wird auf verschiedenen Voreinstellungen unterschiedlich gelesen. Siehe [Signalmesser](signal-meter). Eine Anfrage, die auch eine Antwort bekommt, fügt einen zweiten Block unter **Route traced back to us:** hinzu.

| Worauf du achten solltest | Was es bedeutet |
|------------------|---------------|
| Alle Hops zeigen guten SNR (grün) | Gesunder Pfad — Nachrichten kommen zuverlässig an |
| Ein Hop zeigt schlechten SNR (orange oder rot) | Schwache Verbindung — dieser Relais-Abschnitt ist anfällig |
| Viele Hops (4+) | Langer Pfad — erwäge, einen Knoten neu zu platzieren, um ihn zu verkürzen |
| Anderer Pfad beim Wiederholen | Das Mesh passt sich an — es gibt mehrere Routen, ein Zeichen von Redundanz |

Führe Traceroute mehrmals über einige Minuten aus und warte dabei die 10-Sekunden-Sperre zwischen den Anfragen ab. Ändert sich der Pfad, hat dein Mesh redundante Routen, ein Zeichen eines gut verbundenen Netzwerks. Ein Relais, das sich nicht in der Route eingetragen hat, wird als **Unbekannter Hop** angezeigt.

#### Fehlersuche mit Traceroute

- **Keine Antwort** — Die Traceroute hat nichts zurückbekommen. Der Zielknoten ist vielleicht offline, außer Reichweite oder auf einem anderen Kanal. Prüfe, ob beide Knoten mindestens einen Kanal mit demselben Verschlüsselungsschlüssel teilen.
- **Anfragen begrenzt** — Dein Knoten hat die Anfrage abgelehnt, weil er nur alle 10 Sekunden eine Traceroute sendet. Der Ring der Traceroute-Schaltfläche zählt bis zur nächsten erlaubten herunter.
- **Traceroute läuft in die Zeitüberschreitung** — Der Pfad ist vielleicht zu lang (überschreitet das Hop-Limit) oder ein Relais ist überlastet. Versuche, das Hop-Limit unter **Einstellungen → LoRa** zu erhöhen.
- **Traceroute-Karte kann nicht angezeigt werden, weil Start- oder Zielknoten keine Positionsangabe haben** — Der Pfad wurde verfolgt, aber ein Ende hat nie eine Position geteilt.
- **Asymmetrische Pfade** — Eine Traceroute von A→B kann einen anderen Weg nehmen als B→A. Das ist normal, denn Funkausbreitung ist nicht immer symmetrisch.

### Nachbarinfo

Das Modul Nachbarinfo lässt jeden Knoten eine Liste der Knoten senden, die er **direkt hören** kann (ein Hop). Teilen mehrere Knoten ihre Nachbarlisten, lässt sich daraus eine Topologiekarte des gesamten Mesh zusammensetzen.

#### Nachbarinfo aktivieren

1. Öffne **Einstellungen → Modulkonfiguration → Nachbarinfo**.
2. Aktiviere das Modul.
3. Lege **Aktualisierungsintervall** fest. Die App nimmt jeden Wert an, den du eingibst; die Firmware erzwingt ihr eigenes Minimum und setzt einen zu kleinen Wert darauf zurück.
4. Schalte **Über LoRa senden** ein. Ohne diese Option geht deine Nachbarliste nur an MQTT und an diese App, nie über die Luft.

Ist das Modul aktiv und sendet über LoRa, sendet dein Knoten regelmäßig seine Nachbarliste. Andere Knoten mit aktiver Nachbarinfo tun dasselbe.

#### Nachbardaten ansehen

- Öffne die Detailseite eines Knotens und suche **Nachbarinfo** im Abschnitt **Telemetrie**. Die Zeile erscheint, sobald die App die Nachbarliste dieses Knotens empfangen hat, oder solange das Modul Nachbarinfo für deinen verbundenen Knoten aktiv ist. Ihre Anfrage-Schaltfläche bittet den Knoten um eine frische Liste und erscheint nur, solange dein verbundener Knoten das Modul aktiv hat, weil die Firmware Nachbarinfo auf einem Knoten mit ausgeschaltetem Modul verwirft. Ihre Protokoll-Schaltfläche öffnet das [Nachbarinfo-Protokoll](node-metrics#neighbor-info) des Knotens.
- Jeder Nachbareintrag zeigt den Knoten, der direkt gehört wurde, und seine Signalqualität.
- Kombiniere Nachbardaten mehrerer Knoten, um die gesamte Mesh-Topologie zu verstehen.

> ℹ️ **Hinweis:** Nachbarinfo erhöht die Sendezeit, weil jeder aktivierte Knoten regelmäßig seine Nachbarliste sendet. Die Firmware akzeptiert deshalb kein Intervall unter 14400 Sekunden (4 Stunden). In belasteten Meshes lass es beim Standard von 21600 Sekunden oder erhöhe es weiter.

### Knotenliste als Erkundungswerkzeug

Die Filter und Sortierungen der Knotenliste machen sie zu einem eigenen Erkundungswerkzeug.

#### Neue Knoten finden

- Sortiere nach **Zuletzt gehört**, um die zuletzt aktiven Knoten oben zu sehen.
- Aktiviere **Unbekannte einschließen**, um Knoten zu sehen, die im Mesh aufgetaucht sind, aber noch keine Benutzerinfo gesendet haben — das sind oft neu eingeschaltete Knoten.

#### Erreichbarkeit beurteilen

- Sortiere nach **Hops entfernt**, um zu sehen, welche Knoten direkt erreichbar sind (0 Hops) und welche über Relais laufen.
- Sortiere nach **Entfernung**, um nahe Knoten zu finden und ihre Erreichbarkeit zu prüfen.
- Verwende **MQTT ausschließen**, um dich auf Knoten zu konzentrieren, die über LoRa erreichbar sind (nicht über die Internetbrücke).

#### Prüfung der Infrastruktur

- Deaktiviere **Infrastruktur ausschließen**, um Router, Router Late und Client Base zu sehen.
- Prüfe ihre Signalqualität und die Zeiten „zuletzt gehört", um zu bestätigen, dass deine Infrastrukturknoten gesund sind.

Siehe [Knoten](nodes) für alle Details zu Filter- und Sortieroptionen.

## Tipps zur Mesh-Erkundung

- **Fang mit Traceroute an** — es liefert dir sofort verwertbare Informationen zu einem bestimmten Pfad.
- **Aktiviere Nachbarinfo auf wichtigen Knoten** — besonders bei Routern, um ein Bild des Rückgrats zu bekommen.
- **Schau auf die Karte** — die Knotenpositionen auf der [Karte](map-and-waypoints) zusammen mit den Signaldaten helfen dir zu verstehen, warum manche Verbindungen stark und andere schwach sind.
- **Vergleiche das Signal über die Zeit** — nutze die Anleitung [Signalmesser](signal-meter), um SNR- und RSSI-Werte richtig zu deuten.

## Verwandte Themen

- [Knoten](nodes) — die Knotenliste, die diese Scans füllen
- [Karte & Wegpunkte](map-and-waypoints) — entdeckte Knoten geografisch sehen
- [Signalmesser](signal-meter) — die SNR- und RSSI-Werte eines Scans deuten
- [Einstellungen — Module & Admin](settings-module-admin) — das Mesh-Leuchtfeuer und das Modul Nachbarinfo konfigurieren
- [Nachrichten & Kanäle](messages-and-channels) — einem gefundenen Mesh beitreten und loslegen
