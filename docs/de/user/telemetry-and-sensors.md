---
title: Telemetrie & Sensoren
parent: Benutzerhandbuch
nav_order: 9
last_updated: 2026-11-15
description: Sensordaten im Mesh — unterstützte Umwelt-, Luftqualitäts- und Leistungssensoren, plus Anleitungen zur Konfiguration und Anzeige.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetrie & Sensoren

Mesh-Knoten mit Sensoren können Sensordaten im Mesh-Netzwerk austauschen. Telemetrie erlaubt Knoten mit Sensoren, Umwelt-, Leistungs- und Gerätezustandsdaten zu senden, die auf der Detailseite des Knotens sichtbar sind und über die Zeit protokolliert werden.

## Gerätetelemetrie

Alle Mesh-Knoten melden grundlegende Gerätetelemetrie:

| Messwert | Beschreibung | Typischer Bereich |
|--------|-------------|---------------|
| Akkustand | Ladestand in Prozent | 0–100 % |
| Spannung | Akkuspannung | 3,0–4,2 V (LiPo) |
| ChUtil | % der lokalen Sendezeit in Benutzung | 0–100 % |
| AirUtil | % der letzten Stunde, in der dieser Knoten gesendet hat | 0–100 % |
| Betriebszeit | Sekunden seit dem letzten Start | Unterschiedlich |

## Umweltsensoren

Unterstützte Umweltsensoren:

### Temperatur & Luftfeuchtigkeit

| Sensor | Temperatur | Luftfeuchtigkeit | Luftdruck | Hinweise |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Empfohlen, alles in einem |
| BME680 | ✓ | ✓ | ✓ | Ergänzt Gaswiderstand/IAQ |
| SHT31 | ✓ | ✓ | — | Hohe Genauigkeit |
| MCP9808 | ✓ | — | — | Präzise Temperatur |
| LPS22 | — | — | ✓ | Nur Luftdruck |

### Luftqualität

| Sensor | Messwert | Hinweise |
|--------|--------|-------|
| BME680 | Gaswiderstand / IAQ | Flüchtige organische Verbindungen |
| PMSA003I | PM1.0, PM2.5, PM10 | Siehe [Luftqualitätsmessung](#luftqualitätsmessung) |
| SEN55 | PM, VOC, NOx, Temp, Luftfeuchtigkeit | Mehrfachsensor. Seine VOC- und NOx-Indizes erscheinen als Karten und Diagrammreihen |
| SEN6x | PM, CO₂, Temp, Luftfeuchtigkeit | Sein Statusregister wird immer exportiert; meldet er einen Fehler (Lüfter, RH&T, Gas, CO₂, HCHO oder PM), erscheinen die Fehlernamen als Karte Sensorstatus und bei jedem Luftqualitätseintrag im Protokoll |

### Boden

| Messwert | Einheit | Hinweise |
|--------|--------|-------|
| Bodentemperatur | °C / °F | Wird zusammen mit der Bodenfeuchte von Bodensonden gemeldet |
| Bodenfeuchte | % | Volumetrischer Wassergehalt |

Beide erscheinen als Infokarten auf der Detailseite des Knotens, neben den übrigen Umweltwerten.

Die Chemiewerte von Bodensonden und Wasserqualitäts-Sonden (pH, Leitfähigkeit, Salzgehalt, NPK, gelöster Sauerstoff, ORP, Trübung, Nitrat, Ammonium, Sauerstoffbedarf, Sonneneinstrahlung) erscheinen als Reihe **Boden & Wasser** mit Infokarten auf der Detailseite des Knotens, sobald ein Knoten einen davon meldet, und sind im Export der Knotendatenbank enthalten. Dafür gibt es weder ein Diagramm noch ein Protokoll, und die Reihe hat keine Anforderungstaste.

### Licht & UV

| Sensor | Messwert |
|--------|--------|
| OPT3001 | Umgebungslicht (lux) |
| VEML7700 | Umgebungslicht (lux) |
| LTR390 | UV-Index |

### Wetter und weitere Werte

| Messwert | Einheit | Wo es erscheint |
|--------|--------|------------------|
| Windgeschwindigkeit | km/h oder mph | Karte und Diagramm. Sensoren melden Meter pro Sekunde; die App rechnet passend zu deiner Einheiteneinstellung um, und das Diagramm nutzt dieselbe Einheit wie die Karte |
| Windrichtung, Böe und Flaute | Grad, km/h oder mph | Bei jedem Messwert im Bildschirm Umweltmessungen aufgelistet; nicht im Diagramm |
| Niederschlag, letzte Stunde und letzte 24 Stunden | mm oder in | Bei jedem Messwert im Bildschirm Umweltmessungen aufgelistet; nicht im Diagramm |
| Blitze, Einschläge in der letzten Stunde und Gewitterentfernung | Anzahl, km oder mi | Karte und bei jedem Messwert im Bildschirm Umweltmessungen aufgelistet; nicht im Diagramm. Von einem AS3935-Detektor. Die Gewitterentfernung steht immer in km oder mi, da der Detektor ganze Kilometer auflöst |
| Strahlung | µR/h | Karte und Diagramm |
| Gewicht | kg oder lb | Nur Karte — Wägezellen, etwa eine Bienenstockwaage |
| Entfernung | mm oder in | Nur Karte — Wasserstand, von einem Abstandssensor |
| Taupunkt | °C oder °F | Nur Karte — berechnet aus Temperatur und Luftfeuchtigkeit |
| 1-Wire-Temperatur | °C oder °F | Karte und Diagramm, bis zu acht DS18B20-ähnliche Fühler |
| ADC-Spannung | V | Karte und Diagramm, bis zu acht rohe analoge Kanäle |

## Leistungsmessung

Knoten mit INA-Leistungssensoren können melden:

| Messwert | Beschreibung |
|--------|-------------|
| Spannung | Spannungswert pro Kanal |
| Strom | Stromaufnahme pro Kanal, in mA |

Die Detailseite des Knotens zeigt schreibgeschützte Karten für jeden Kanal, der Daten gemeldet hat, bis zu acht. Mit der Diagrammtaste in der Zeile **Leistungsmessung** öffnest du den Diagrammbildschirm, der für jeden Kanal mit Daten einen Chip anzeigt — bis zu acht — und den gewählten Kanal grafisch darstellt. Benenne einen Kanal dort im Beschriftungsfeld unter den Chips, etwa in Solar oder Akku. Eine eigene Leistungsangabe in Watt gibt es nicht; die App stellt Spannung und Strom dar und berechnet daraus keine Leistung.

Nützlich zur Überwachung von Solarladung oder Akkuzustand an entfernten Knoten.

## Telemetrie konfigurieren

1. Navigiere zu **Einstellungen → Modulkonfiguration → Telemetrie**.
2. Jede Messgruppe hat ihren eigenen Ein-Schalter und ihr eigenes Intervall:
   - **Gerätemessungen** — Akku, Spannung, Betriebszeit, ChUtil und AirUtil. Der Schalter **Gerätemessungen senden** erscheint nur bei Firmware 2.7.13 und neuer. Ist er aus, sendet der Knoten diese Messwerte nicht mehr an das Mesh, schickt sie aber weiterhin an die verbundene App; bei älterer Firmware kannst du das Intervall ändern, die Übertragung aber nicht stoppen
   - **Umweltmessungen** — Temperatur, Luftfeuchtigkeit, Luftdruck und die übrigen Sensorwerte
   - **Luftqualitätsmessungen** — Partikel- und CO₂-Werte
   - **Leistungsmessungen** — die Spannungs- und Stromwerte pro Kanal

   Die Umweltmessung hat einen zusätzlichen Schalter, **Auf dem Gerätebildschirm anzeigen**, um ihre Werte auf dem Bildschirm des Knotens zu zeigen, und **Fahrenheit anzeigen**, um die
   Temperaturen dort in Fahrenheit darzustellen. Bei der Leistung gibt es dafür
   **Leistungsanzeige**.

### Intervall wählen

Diese Werte sind Richtwerte, keine festen Zeitpläne. In einem überlasteten Mesh weicht die Firmware automatisch auf längere Intervalle aus,
abhängig davon, wie viele Knoten online sind, du musst sie also nicht
von Hand an die Meshgröße anpassen. Verlängere sie bewusst nur, um Akku zu sparen.


## Luftqualitätsmessung

Knoten mit Partikel- oder CO₂-Sensoren melden Luftqualitätsdaten:

| Messwert | Einheit | Beschreibung |
|--------|--------|-------------|
| PM1.0 | µg/m³ | Ultrafeine Partikel |
| PM2.5 | µg/m³ | Feinstaub |
| PM10 | µg/m³ | Grobstaub |
| VOC-Index | 1–500 | Flüchtige organische Verbindungen, von einem Sensirion SGP40, SGP41 oder SEN5x |
| NOx-Index | 1–500 | Stickoxide, von einem Sensirion SGP41 oder SEN5x |
| CO₂ | ppm | Kohlendioxid-Konzentration |

CO₂-Sensoren wie der SCD4x melden außerdem ihre eigene Temperatur und Luftfeuchtigkeit, die neben den oben genannten Werten erscheinen. Aus dem PM2.5-Verlauf leitet die App zusätzlich einen Wert **EPA-NowCast-AQI** ab.

Der CO₂-Wert ist nach Schwere farblich markiert (Gut → Stickig → Schlecht → Ungesund → Evakuieren). Die genauen ppm-Bereiche, Farben und den AQI-Hintergrund findest du unter [Knotenmesswerte — Luftqualität](node-metrics#luftqualitätsmesswerte).

Luftqualitätsdaten kannst du als Infokarten auf der Detailseite des Knotens sehen, über die Zeit grafisch darstellen und als CSV exportieren.

## Telemetrie ansehen

1. Navigiere zu **Knoten** und wähle einen Knoten aus.
2. Der Bereich **Telemetrie** listet eine Zeile für jede Messart — Gerät, Umwelt, Luftqualität, Leistung, Host, PAX und weitere —, unabhängig davon, ob dieser Knoten sie gemeldet hat. Eine Zeile füllt sich mit Messwerten und bekommt eine Diagrammtaste, sobald dieser Knoten diese Art Telemetrie gesendet hat. Eine leere Zeile bedeutet, dass noch nichts angekommen ist, nicht dass der Sensor fehlt. **Boden & Wasser** ist die Ausnahme: Seine Zeile erscheint erst, wenn der Knoten Boden- oder Wasserwerte meldet.
3. Nutze die Diagrammtaste einer Zeile, um den Verlauf dieser Messart zu öffnen, wo du einen Zeitraum wählen kannst. Die Bildschirme Gerät, Umwelt, Luftqualität, Leistung, Signalqualität und Position exportieren ihre Werte außerdem als CSV.

![Detailseite des Knotens mit geöffnetem Menü der Telemetrie-Diagramme](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Fehlerbehebung

- **Keine Umweltdaten sichtbar?** Der entfernte Knoten braucht einen angeschlossenen physischen Sensor (z. B. BME280 am I2C-Bus). Gerätetelemetrie (Akku, Betriebszeit) ist immer verfügbar, Umweltwerte brauchen aber Hardware.
- **Veraltete Werte?** Prüfe das Meldeintervall — sehr lange Intervalle (7200 s und mehr) bedeuten, dass sich die Daten selten aktualisieren. Prüfe außerdem, ob der entfernte Knoten noch online ist.
- **Sensorkonflikt am I2C-Bus?** Manche Sensoren teilen sich I2C-Adressen. Hast du mehrere Sensoren am selben Bus, prüfe die serielle Debug-Ausgabe des Knotens auf Adresskollisionen.

## Verwandte Themen

- [Knotenmesswerte](node-metrics) — Telemetriedaten auf der Detailseite des Knotens ansehen
- [Einstellungen — Module & Administration](settings-module-admin) — Konfiguration des Telemetrie-Moduls
- [Einheiten & Region](units-and-locale) — Anzeigeeinheiten für Temperatur und Luftdruck
