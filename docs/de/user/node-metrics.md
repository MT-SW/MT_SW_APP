---
title: Knotenmesswerte
parent: Benutzerhandbuch
nav_order: 5
last_updated: 2026-12-26
description: Telemetrie-Dashboards für jeden Mesh-Knoten — Gerätezustand, Umgebungssensoren, Luftqualität, Signalqualität, Strom, Traceroute und Positionsverlauf.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Knotenmesswerte

Der Detailbildschirm eines Knotens bietet umfassende Telemetrie und Messwerte für jeden Knoten in deinem Mesh.

## Messwerte ansehen

1. Öffne **Knoten**.
2. Tippe auf den Knoten, den du dir ansehen möchtest.
3. Scrolle zum Abschnitt **Telemetrie** und suche die gewünschte Kategorie — **Signalqualität**, **Gerätemesswerte**, **Umgebungsmesswerte**, **Luftqualitätsmesswerte**, **Strommesswerte**, **Position** und die übrigen.
4. Tippe auf die Aktualisieren-Schaltfläche einer Zeile, um den Knoten um einen frischen Messwert zu bitten. Die Diagramm-Schaltfläche daneben öffnet den Verlauf dieser Kategorie und erscheint, sobald der Knoten diese Art von Telemetrie gemeldet hat.

![Knotendetails — lokales Gerät](../../assets/screenshots/nodes_detail_local.png)

Die Zeile **Position** klappt Standortdaten für Knoten auf, die GPS teilen:

![Position im Inhalt](../../assets/screenshots/nodes_position.png)

> ℹ️ **Hinweis:** Messwerte sind nur verfügbar, wenn der Remote-Knoten sie gemeldet hat. Messwerte werden in den Intervallen aktualisiert, die in den Telemetrie-Einstellungen jedes Knotens festgelegt sind.

## Gerätemesswerte

Grundlegende Betriebsinformationen, die jeder Knoten meldet:

| Messwert | Beschreibung |
|--------|-------------|
| Akkustand | Aktueller Akkuprozentsatz |
| Spannung | Akkuspannung |
| ChUtil | Prozentsatz des lokalen Sendeplatzes in Benutzung |
| AirUtil | Prozentsatz der letzten Stunde, in der dieser Knoten gesendet hat |
| Betriebszeit | Zeit seit dem letzten Neustart |

Die Gerätemesswerte haben keine Karten auf dem Knotendetails-Bildschirm. Nutze die Diagramm-Schaltfläche in ihrer Zeile, um den Bildschirm Gerätemesswerte zu öffnen. Dort werden Akkustand, Spannung, ChUtil und AirUtil über die Zeit aufgetragen, und jede Messung — inklusive Betriebszeit — ist darunter mit ihrem Zeitstempel aufgelistet. Wähle oben im Bildschirm einen Zeitraum, und nutze das Speichern-Symbol in der oberen Leiste, um den sichtbaren Verlauf als CSV zu exportieren.

Diagramme, Listen und Exporte der Telemetrie umfassen die neuesten 10.000 Messwerte, die das Paketprotokoll für einen Knoten speichert. Darüber hinaus weist **Alle** unter den Zeiträumen darauf hin.

> 💡 **Tipp:** Wo eine Kategorie Karten zeigt — Umgebung, Luftqualität und Strom —, tippe und halte eine Karte, um ihren Wert in die Zwischenablage zu kopieren. Auf einem Diagrammbildschirm zoomst du mit zwei Fingern die Zeitachse. Eine Unterbrechung in einer Linie bedeutet, dass der Knoten länger als üblich still war, und ein Punkt ist ein Messwert, der auf beiden Seiten von einer Unterbrechung begrenzt ist.

## Umgebungsmesswerte

Daten von Umgebungssensoren (erfordert kompatible Hardware):

| Messwert | Beispielsensoren |
|--------|-----------------|
| Temperatur | BME280, BME680, SHT31 |
| Luftfeuchtigkeit | BME280, BME680, SHT31 |
| Luftdruck | BME280, BMP280 |
| Gaswiderstand | BME680 |
| IAQ (Luftqualität) | BME680 |

Umgebungsmesswerte werden über die Zeit gezeichnet, ein Diagramm pro Einheit, übereinander gestapelt: Temperatur, Luftfeuchtigkeit, Luftdruck und jeder weitere Messwert, den der Knoten meldet, bekommen ein eigenes Diagramm mit der Einheit auf der Y-Achse. Luftfeuchtigkeit und Bodenfeuchtigkeit laufen von 0 bis 100 %. Eine Einheit ohne Daten bekommt kein Diagramm. Der Gaswiderstand ist in kΩ und startet ausgeschaltet, solange der Knoten den daraus abgeleiteten IAQ meldet. Tippe auf seinen Chip, um ihn anzuzeigen.

Der **IAQ-Index (Innenraumluftqualität)** des BME680 ist ein einzelner Wert von 0 bis 500+, der aus dem Gaswiderstand berechnet und auf einer siebenstufigen Skala angezeigt wird. Jede Stufe hat eine Farbe und ein Label:

| IAQ | Label |
|-----|-------|
| 0–50 | Ausgezeichnet |
| 51–100 | Gut |
| 101–150 | Leicht belastet |
| 151–200 | Mäßig belastet |
| 201–250 | Stark belastet |
| 251–350 | Sehr stark belastet |
| 351 und mehr | Extrem belastet |

Das IAQ-Diagramm hinterlegt diese Bereiche hinter der Linie.

Auf der Detailseite eines Knotens führt die Kachel **IAQ** die Umgebungswerte an. Sie zeigt den Wert mit seinem Stufen-Label, etwa **120 (Leicht belastet)**, in der Farbe der Stufe, mit einem Verlaufsbalken, der zeigt, wo der Wert auf der Skala liegt. Tippe darauf, um die Legende zu öffnen.

![IAQ-Legende mit den sieben Stufen und ihren Farben](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tipp:** Umgebungsmesswerte brauchen einen Sensor, der mit dem Remote-Knoten verbunden ist. Nicht alle Knoten melden Umgebungsdaten. Eine vollständige Liste unterstützter Sensoren findest du unter [Telemetrie & Sensoren](telemetry-and-sensors).

## Luftqualitätsmesswerte

Luftqualität ist eine eigene Ansicht für Knoten mit Partikel-, Gasindex- oder CO₂-Sensor. Sie ist **getrennt vom IAQ-Wert des BME680**, der unter Umgebungsmesswerte steht: IAQ ist ein einzelner Index, der aus dem Gaswiderstand berechnet wird, während die Ansicht Luftqualität die Messungen für Partikel, VOC, NOx und CO₂ aufträgt.

Die Indizes kommen zuerst, dann CO₂, dann die rohen Partikelwerte: AQI, VOC-Index, NOx-Index, CO₂, PM2.5, PM1.0, PM10.

| Messwert | Einheit | Beschreibung |
|--------|------|-------------|
| AQI | EPA-Index | EPA-**NowCast**-AQI, berechnet aus dem letzten PM2.5-Verlauf des Knotens, mit farbiger Schwere-Bezeichnung und Verlaufsbalken. Die Werte werden wie bei der EPA pro Uhrzeitstunde gemittelt, und der AQI wird angezeigt, sobald 2 der letzten 3 Stunden einen Wert haben |
| VOC-Index | 1–500 | Sensirion-VOC-Index (SGP40, SGP41, SEN5x): **Normal** bis 100, **Mäßig** bis 250, **Hoch** bis 400, darüber **Sehr hoch**, mit Verlaufsbalken |
| NOx-Index | 1–500 | Sensirion-NOx-Index (SGP41, SEN5x): **Normal** bis 20, **Mäßig** bis 150, **Hoch** bis 300, darüber **Sehr hoch**, mit Verlaufsbalken |
| CO₂ | ppm | Kohlendioxidkonzentration |
| PM2.5 | µg/m³ | Partikel bis 2,5 Mikrometer |
| PM1.0 | µg/m³ | Partikel bis 1,0 Mikrometer |
| PM10 | µg/m³ | Partikel bis 10 Mikrometer |
| CO₂-Temperatur | °C / °F | Temperatur, die der CO₂-Sensor selbst meldet (z. B. SCD4x) |
| CO₂-Luftfeuchtigkeit | % | Relative Luftfeuchtigkeit, die der CO₂-Sensor meldet |

CO₂-Messwerte sind nach Schweregrad farblich markiert, damit du die Luftqualität auf einen Blick erkennst. Der Dunkelmodus verwendet hellere Töne derselben Farben:

| Stufe | CO₂-Bereich (ppm) | Farbe |
|------|-----------------|-------|
| Gut | < 1000 | Grün |
| Stickig | < 2000 | Bernstein |
| Schlecht | < 5000 | Orange |
| Ungesund | < 30000 | Rot |
| Lüften | ≥ 30000 | Dunkelrot |

![Messwerte der Luftqualität mit farblich markierter CO₂-Schwere](../../assets/screenshots/node-metrics_air_quality.png)

Die Zeile **Luftqualitätsmesswerte** steht immer auf dem Knotendetails-Bildschirm; ihre Diagramm-Schaltfläche erscheint, sobald der Knoten Luftqualitäts-Telemetrie gemeldet hat. Aus der Ansicht Luftqualität kannst du:

- einen **Zeitraum** für die Diagramme wählen. Partikelwerte teilen sich eine Achse, die so skaliert ist, dass Nullwerte sichtbar bleiben, und CO₂ hat eine eigene Achse rechts, damit es die anderen nicht flachdrückt.
- Filtere mit **Messwert-Chips** — nur Messwerte mit Daten werden angezeigt. Solange das Protokoll einen AQI enthält, startet das Diagramm mit den Indizes und CO₂, und die Feinstaubwerte bleiben außerhalb des Diagramms und der Protokolleinträge, die einen AQI haben. Wenn nur AQI, VOC, NOx oder CO₂ im Diagramm sind, färben ihre Schweregrad-Bereiche den Hintergrund. Ein Chip, den du ein- oder ausschaltest, bleibt beim nächsten Öffnen der Ansicht so; die Legenden-Chips des Umgebungsdiagramms funktionieren genauso.
- Tippe auf die Kachel **AQI**, **VOC-Index** oder **NOx-Index** auf dem Detailbildschirm des Knotens, um ihre Legende zu öffnen.
- Die neuesten Luftqualitätsmesswerte **aktualisieren / anfordern**.
- Nach **CSV exportieren** für die Analyse in einer Tabellenkalkulation.

Welche Luftqualitäts-Hardware unterstützt wird, siehe [Telemetrie & Sensoren](telemetry-and-sensors).

## Signalqualität

Informationen zur Funkqualität:

| Messwert | Beschreibung |
|--------|-------------|
| SNR | Signal-Rausch-Verhältnis (höher ist besser) |
| RSSI | Empfangene Signalstärke (näher an 0 ist besser) |
| Grundrauschen | Lokales Hintergrundrauschen im Funk in dBm (negativer ist ruhiger) |

### Referenz zur Signalqualität

Die Signalqualität wird aus dem **SNR relativ zur Demodulationsschwelle der aktiven LoRa-Modem-Voreinstellung** bewertet, nicht anhand fester Grenzen. Ein bestimmter SNR bedeutet auf verschiedenen Voreinstellungen Verschiedenes; −16 dB ist zum Beispiel auf Long Fast gut, auf Short Fast aber keines. Sind RSSI und ein Messwert für das Grundrauschen beide verfügbar, bewertet die App auch deren Differenz gegen die Grenze der Voreinstellung und nimmt die schlechtere Bewertung. Sonst ist RSSI nur eine Anzeige. In der Tabelle ist *Grenze* die SNR-Grenze der Voreinstellung.

| Qualität | Kriterium |
|---------|----------|
| Gut | SNR über der Grenze der Voreinstellung |
| Mittel | weniger als 5,5 dB unter der Grenze |
| Schlecht | 5,5 dB bis 7,5 dB unter der Grenze |
| Keine | mehr als 7,5 dB unter der Grenze |

Siehe [Den Signalmesser verstehen](signal-meter) für die vollständige Erklärung.

Lokale Statistiken deines verbundenen Knotens werden auch in der Signalqualität angezeigt, wenn verfügbar. Diese Protokolle umfassen den Rauschpegel, Verkehrszähler, Relay-Zähler, die Anzahl der Online-Knoten und die Betriebszeit. Das Rauschpegel-Diagramm nutzt eine gestrichelte Referenzlinie bei −85 dBm, die hilft, eine stark belegte Funkumgebung zu erkennen. Wo SNR dargestellt wird, markieren beschriftete Linien, wo die Bewertungen Gut, Mittel und Schlecht für dein LoRa-Preset beginnen.

- **Anfordern** — einen frischen Telemetriebericht mit lokalen Statistiken vom verbundenen Knoten holen
- **Leeren** — die lokalen Statistik-Protokolle für diesen Knoten entfernen
- **Speichern** — den sichtbaren Verlauf der lokalen Statistiken als CSV exportieren

## Strommesswerte

Telemetrie zur Stromversorgung (erfordert INA-Sensor oder kompatible Hardware):

| Messwert | Beschreibung |
|--------|-------------|
| Spannung | Spannungsmesswert pro Kanal |
| Strom | Stromaufnahme pro Kanal in Milliampere |

Der Knotendetails-Bildschirm zeigt für jeden Kanal, der Daten gemeldet hat, eine Karte, bis zu acht, unter dem Namen, den du dem Kanal gegeben hast, oder **Kanal** *N*. Ein Kanal, der nur Spannung oder nur Strom gemeldet hat, zeigt nur diesen Wert. Die Diagramm-Schaltfläche in der Zeile **Strommesswerte** öffnet den Diagrammbildschirm. Er listet einen Chip für jeden Kanal mit Daten, bis zu acht, und zeichnet den gewählten Kanal. Nutze das Textfeld unter den Chips, um einem Kanal einen eigenen Namen zu geben, etwa Solar oder Akku. Die App berechnet aus Spannung und Strom keine Leistung in Watt.

## Traceroute

Traceroute zeigt den Weg, den eine Nachricht durch das Mesh nimmt:

1. Tippe im Abschnitt **Telemetrie** auf der Detailseite des Knotens auf die Aktualisieren-Schaltfläche der Zeile **Traceroute**. Du kannst deinen eigenen Knoten nicht verfolgen. Die App sendet höchstens eine Traceroute alle 10 Sekunden, an einen beliebigen Knoten, und **Route verfolgen** im Menü beim langen Drücken auf die Knotenliste teilt diese Sperre.
2. Die App sendet eine Traceroute-Anfrage an den Zielknoten. Die Anfrage zeigt **Warte auf Antwort** im Verlauf, bis sie abgeschlossen ist.
3. Die Ergebnisse zeigen jeden Hop mit seinem SNR.

Der Ring der Traceroute-Schaltfläche zeigt die Sekunden bis zur nächsten erlaubten Anfrage, und **Route verfolgen** in der Knotenliste zeigt über dieselbe Wartezeit **Route verfolgen in** *N* **s**.

### Traceroute-Ergebnisse lesen

Eine Traceroute ist ein Hin- und Rückweg. Jedes gespeicherte Ergebnis enthält deshalb eine Anzahl Hops in jede Richtung, **Hops hin** und **Hops zurück**, sowie die **Umlaufzeit** in Sekunden. Ein Ergebnis mit der Markierung **Direkt** hat den Zielknoten ohne Relais dazwischen erreicht. Tippe auf ein Ergebnis, um die Route zum Ziel und die Route zurück zu dir zu lesen, mit dem SNR jedes Hops. Diese Ansicht bietet **Auf Karte anzeigen**, das denselben Weg zeichnet: die Route zum Ziel durchgezogen, die Route zurück zu dir gestrichelt, sofern Start- und Zielknoten beide eine Position geteilt haben.

Ein Relais, das sich nicht in der Route eingetragen hat, wird als **Unbekannter Hop** angezeigt. Ein Relais, zu dem dein Knoten keinen Eintrag hat, wird mit seiner Knoten-ID angezeigt, etwa `!a1b2c3d4`. Ein Hop, dessen Knoten zuletzt über MQTT gehört wurde, ist mit `(MQTT)` markiert.

Der Verlauf enthält außerdem Traceroutes, die diese App nicht angefragt hat:

- **Beobachtet** kennzeichnet eine Antwort dieses Knotens auf eine woanders gestartete Anfrage, etwa eine von deinem eigenen Knotenbildschirm. Sie hat Hop-Anzahlen, aber keine Umlaufzeit, und ihre Punkte im Diagramm sind hohle Ringe.
- **Verfolgt von** *Knoten* kennzeichnet eine Traceroute, die dieser Knoten zu deinem gefahren hat. Sie zeigt die eingehende Route mit dem SNR jedes Hops, aber keine Rückroute, keine Umlaufzeit und keine Karte, und sie erscheint nicht im Diagramm.

Ein Ergebnis mit der Markierung **Keine Antwort** bedeutet, dass der Zielknoten nicht innerhalb von zwei Minuten geantwortet hat oder das Mesh meldete, dass die Anfrage nicht zugestellt werden konnte. Der Zielknoten ist vielleicht außer Reichweite, schläft oder ist so eingestellt, dass er nicht antwortet. Warte, bis die 10-Sekunden-Sperre abgelaufen ist, und versuch es erneut. Schlägt es immer wieder fehl, sende zuerst eine Direktnachricht, um zu bestätigen, dass der Knoten überhaupt erreichbar ist.

Ein Ergebnis mit der Markierung **Anfragen begrenzt** bedeutet, dass dein Knoten die Anfrage abgelehnt hat, weil er nur alle 10 Sekunden eine Traceroute sendet. Warte die Sperre ab und versuch es erneut.

## Positionsprotokoll

Die Diagramm-Schaltfläche in der Zeile **Position** öffnet den Positionsverlauf des Knotens: seine Spur auf einer Karte und eine Liste jeder Positionsmeldung mit Breitengrad, Längengrad, sichtbaren Satelliten, Höhe, Geschwindigkeit, Richtung und Zeitstempel. In der oberen Leiste kannst du:

- **GPX exportieren**, um die Spur als GPX-Datei zu speichern. Meldungen ohne GPS-Fix werden ausgelassen.
- die Liste als CSV speichern.
- **Leeren** — die aufgezeichnete Spur nach einer Bestätigung löschen. Das lässt sich nicht rückgängig machen.
- einen Remote-Knoten um eine frische Position bitten.

## Nachbarinfo

Zeigt, welche Knoten ein bestimmter Knoten direkt hören kann, nützlich um die Mesh-Topologie zu verstehen. Die Zeile **Nachbarinfo** erscheint, sobald die Nachbarliste dieses Knotens die App erreicht hat, oder solange das Modul für deinen verbundenen Knoten aktiv ist. Ihr Protokoll zeigt für jeden Bericht die Anzahl der Nachbarn und den mittleren SNR und listet jeden Bericht sowie jede Anfrage ohne Antwort auf. Wie du das Modul einschaltest, siehe [Lokale Mesh-Erkundung](discovery#nachbarinfo).

## Host-Messwerte

Knoten, die MT_SW auf einem Linux-Host wie einem Raspberry Pi betreiben, melden den Zustand des Hosts selbst: freien Speicher, freien Speicherplatz, Auslastungsmittel für eine, fünf und fünfzehn Minuten sowie wie lange der Host schon läuft. Ein Auslastungsbalken ist bei einer Auslastung von 1,00 voll. Die Zeile **Host-Messwerte** steht immer in der Liste; ihre Diagrammschaltfläche erscheint, sobald ein Knoten sie gemeldet hat.

## PAX-Messwerte

Ein Knoten mit dem Modul PAX-Zähler meldet, wie viele WLAN- und Bluetooth-Geräte er in der Nähe gesehen hat, als Schätzung der Menschenmenge, und trägt beide Zahlen zusammen mit ihrer Summe auf. Die Zeile **PAX-Messwerte** steht immer in der Liste; ihre Diagramm-Schaltfläche erscheint, sobald ein Knoten sie gemeldet hat. Die Zahlen zählen Geräte, nicht Personen.

## Verwandte Themen

- [Knoten](nodes) — Knotenliste, Filtern und Sortieren
- [Telemetrie & Sensoren](telemetry-and-sensors) — unterstützte Sensoren und Konfiguration
- [Signalmesser](signal-meter) — wie die Signalqualität aus SNR und RSSI berechnet wird
- [Lokale Mesh-Erkundung](discovery) — Details zu Traceroute und Nachbarinfo
- [Einheiten & Sprache](units-and-locale) — Anzeigeformate für Temperatur, Entfernung und Geschwindigkeit
