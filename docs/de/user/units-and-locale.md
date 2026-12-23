---
title: Einheiten, Maße & Region
parent: Benutzerhandbuch
nav_order: 16
last_updated: 2026-10-21
description: Wie die App Temperatur, Entfernung, Geschwindigkeit und andere Messwerte anhand der Ländereinstellung deines Geräts formatiert.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Einheiten, Maße & Region

Die MT_SW-App zeigt Temperaturen, Entfernungen, Geschwindigkeiten und Zeiten automatisch in den Einheiten an, die dein Gerät verwendet. Kann die Gerätekonfiguration die gewünschten Einheiten nicht darstellen, überschreibt die Einstellung **Einheiten** in der App sie.

## So funktioniert es

Mesh-Knoten senden Daten immer in **metrischen Einheiten** (Meter, °C, m/s, hPa usw.). Empfängt die App diese Daten, rechnet sie sie um und zeigt die Werte in dem Einheitensystem an, das die Ländereinstellung deines Geräts vorgibt.

Unter Android bestimmen die Systemeinstellungen **Sprache & Region** deine Maßeinheiten. Auf dem Desktop (JVM) verwendet die App die Standard-`Locale` der JVM.

Die Einheiten richten sich nach der **Region** deines Geräts, nicht nach der Anzeigesprache. Allgemeine Sprachen — etwa **Englisch** in der Spracheinstellung der App oder in der sprachspezifischen Einstellung von Android — behalten die Region, die auf deinem Gerät eingestellt ist. Eine Auswahl mit eigener Region, etwa **Englisch (Kanada)**, überschreibt sie und bringt deren Einheiten mit. Unter Android 16+ überschreibt die systemweite Einstellung **Maßsystem** die Region für Entfernung, Geschwindigkeit und die übrigen Maße — aber nicht für Temperatur, die weiterhin der Region folgt.

> 💡 **Tipp:** Standardmäßig gibt es nichts zu konfigurieren — ändere deine Systemeinstellungen für Maße, und jeder Bildschirm in MT_SW aktualisiert sich automatisch. Bietet dein Gerät keine funktionierende Region- oder Maßeinstellung (manche Hersteller-Versionen fehlt sie), stelle stattdessen **Einstellungen → Einheiten** in der App ein.

## Der Bildschirm des Knotens ist getrennt

**Einstellungen → Geräte-Konfiguration → Anzeige → Anzeigeeinheiten** konfiguriert den Bildschirm am Knoten, nicht die App. Die Einstellung **12-Stunden-Uhr** tut dasselbe, und beide wirken nur auf das Display des Knotens. Die Temperatur auf diesem Bildschirm hat eine eigene Einstellung, **Fahrenheit anzeigen**, im Telemetrie-Modul des Knotens. Siehe die [Referenz zum Telemetrie-Modul](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) auf meshtastic.org.

Wenn deine Knotenliste Meilen anzeigt, der Bildschirm des Knotens aber Kilometer, liegt es daran: Beide werden an verschiedenen Stellen eingestellt. Eine Änderung der Einstellung am Knoten verändert nie, was die App anzeigt. Die geräteseitigen Optionen findest du in der Anleitung [Display-Konfiguration](https://meshtastic.org/docs/configuration/radio/display) auf meshtastic.org.

## Temperatur

Temperaturwerte von Umweltsensoren werden als **°C** übertragen und entsprechend der Temperatureinheit deines Geräts angezeigt.

![Umweltmessungen mit Temperatur](../../assets/screenshots/nodes_environment_metrics.png)

| Deine Einstellung | Du siehst |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Das betrifft alle Temperaturanzeigen in der App: Umwelttelemetrie des Knotens, Bodentemperatur, Taupunkt und die Achsen der Telemetrie-Diagramme.

Die Temperatur folgt der **Temperatureinstellung** deiner Region, unabhängig vom Entfernungssystem. Regionen mit gemischten Systemen funktionieren richtig — ein Telefon aus Großbritannien zeigt für Entfernung Meilen, für Temperatur aber **°C**. Unter Android 14+ überschreibt die Einstellung **Temperatur** (Einstellungen → System → Sprachen → Regionale Einstellungen) den Standard der Region.

## Entfernung & Höhe

Entfernungen zwischen Knoten und GPS-Höhen werden als **Meter** übertragen und automatisch skaliert und umgerechnet.

![Anzeige der Entfernung](../../assets/screenshots/nodes_distance_info.png)

| Deine Einstellung | Kurze Entfernung | Große Entfernung | Höhe |
|---|---|---|---|
| Metrisch | 350 m | 2,5 km | 1.200 m |
| Imperial (USA) | 1.148 ft | 1,6 mi | 3.937 ft |

Die App skaliert natürlich: Kurze Entfernungen bleiben in Metern oder Fuß, längere wechseln automatisch zu Kilometern oder Meilen.

### Wo diese erscheinen

- **Knotenliste** — Entfernung und Peilung zu jedem Knoten
- **Knotendetails** — Höhe, Entfernung von deiner Position
- **Karte** — Entfernungen zu Wegpunkten, Entfernungen der Traceroute-Sprünge
- **Kompass** — Entfernung zum gewählten Knoten

## Geschwindigkeit

Die GPS-Bodengeschwindigkeit wird in der bevorzugten Geschwindigkeitseinheit deiner Region angezeigt.

| Deine Einstellung | Du siehst |
|---|---|
| Metrisch | 12 km/h |
| Imperial (USA) | 7 mph |

## Wind

Windgeschwindigkeit, Böen und Flaute werden vom Sensor als **m/s** übertragen und für die Anzeige umgerechnet — die App zeigt die Einheit, die Wetterdienste in deiner Region verwenden, nicht die rohe Sensoreinheit.

| Deine Einstellung | Du siehst |
|---|---|
| Metrisch | 18,0 km/h |
| Imperial (USA) | 11,2 mph |

Alle drei stehen überall in derselben Einheit: im Umweltbereich der Knotendetails, im Umwelt-Telemetrieprotokoll und in den Diagrammen.

## Gewicht

Messwerte einer angeschlossenen Waage werden in **kg** übertragen und für die Anzeige umgerechnet.

| Deine Einstellung | Du siehst |
|---|---|
| Metrisch | 1,50 kg |
| Imperial (USA) | 3,31 lb |

## Niederschlag

Niederschlagsmessungen (Summen der letzten 1 und 24 Stunden) werden als **mm** übertragen und für die Anzeige umgerechnet.

| Deine Einstellung | Du siehst |
|---|---|
| Metrisch | 12,0 mm |
| Imperial (USA) | 0,47 in |

## Einheiten, die sich nie ändern

Manche Einheiten sind internationale Standards und werden unabhängig von deiner Region immer gleich angezeigt:

| Messgröße | Einheit | Warum |
|---|---|---|
| Luftdruck | hPa | Internationaler meteorologischer Standard |
| Richtung / Peilung | ° (Grad) | Allgemeine Navigationskonvention |
| Strahlung | µR/h | Standardeinheit der Dosimetrie |
| GPS-Koordinaten | Dezimalgrad | Universeller geografischer Standard |
| Luftfeuchtigkeit, Akku, Bodenfeuchte | % | Universell |
| Datengrößen und Übertragungsraten | B, kB, MB, GB (dezimal: 1 MB sind 1.000.000 Bytes) | Entspricht den Speicherangaben, die Android zeigt; die Zahl selbst folgt der Zahlenformatierung deiner Region |

## Datum & Uhrzeit

Alle Zeitstempel in der App — zuletzt gehört, Nachrichtenzeiten, Telemetrieprotokolle, Diagrammachsen — folgen den Datums- und Uhrzeiteinstellungen deines Geräts.

| Einstellung | Was sie steuert | Beispiel |
|---|---|---|
| **24-Stunden-Zeit** | Uhrzeitformat | 14:30 statt 2:30 PM |
| **Datumsformat** | Reihenfolge des Datums | 09.05.2026 statt 05.09.2026 |

Wo es sinnvoll ist, verwendet die App außerdem die **relative Zeit**, etwa „vor 5 Min.“ oder „vor 2 Stunden“ in der Knotenliste; sie wird automatisch in die Sprache deines Geräts übersetzt.

## Maßsystem ändern

Standardmäßig folgt die App deinem Gerät, und dein Maßsystem (metrisch oder imperial) hängt von deiner Regionseinstellung ab:

1. Öffne **Android-Einstellungen → System → Sprache & Region**
2. Ändere deine **Region**
3. Kehre zu MT_SW zurück — die Werte aktualisieren sich sofort

Unter Android 16+ überschreibt die systemweite Einstellung **Maßsystem** die Region für Entfernung, Geschwindigkeit und die übrigen Maße — aber nicht für Temperatur. Die Temperatur wird separat ermittelt, und unter Android 14+ stellst du sie gesondert unter **Regionale Einstellungen → Temperatur** ein.

Nicht jede englische Region ist vollständig metrisch. **Englisch (Vereinigtes Königreich)** nutzt Meilen und Fuß für Entfernungen, daher zeigt die Knotenliste Meilen und die Höhe in Fuß. Für metrische Entfernungen stelle in der App die Einstellung **Einheiten** auf Metrisch ein (siehe [Einheiten in der App überschreiben](#einheiten-in-der-app-überschreiben)), oder wähle eine vollständig metrische Region wie Englisch (Kanada), Englisch (Irland) oder Englisch (Neuseeland).

Manche Telefone bieten das Menü **Regionale Einstellungen** gar nicht an und listen nur Englisch (USA) auf. Auf diesen Geräten nutze die Einstellung **Einheiten** der App (siehe [Einheiten in der App überschreiben](#einheiten-in-der-app-überschreiben)).

### Einheiten in der App überschreiben

Nicht jedes Gerät kann jede Einstellung darstellen — manche Hersteller-Versionen haben gar keine regionalen Einstellungen, manche bieten nur eine englische Variante an,
und Regionen im Vereinigten Königreich sind bei Entfernungen imperial, auch wenn du die Höhe lieber in Metern lesen würdest.
Für diese Fälle hat die App einen eigenen Schalter:

1. Öffne in MT_SW **Einstellungen → Einheiten**
2. Wähle **Systemstandard**, **Metrisch** oder **Imperial**
3. Jeder Bildschirm aktualisiert sich sofort — kein Neustart nötig

**Systemstandard** folgt den Region- und Maßeinstellungen deines Telefons oder Computers. Erzwingst du **Metrisch** oder **Imperial**, gilt das für
alles, auch für die Temperatur (metrisch → °C, imperial → °F), selbst wenn die regionalen Einstellungen des Systems etwas anderes sagen.
Die Einstellung gibt es sowohl unter Android als auch auf dem Desktop.

## Verwandte Themen

- [Knotenmesswerte](node-metrics) — wo Temperatur, Entfernung und Sensorwerte angezeigt werden
- [Telemetrie & Sensoren](telemetry-and-sensors) — die Sensoren, die diese Messwerte liefern
- [Messung & Formatierung](../developer/measurement) — Entwicklerreferenz für die Formatierungsfunktionen
- [Einstellungen — Funkgerät & Benutzer](settings-radio-user) — die Display-Konfiguration, die die Einheiten auf dem Bildschirm des Knotens festlegt
- [Display-Konfiguration](https://meshtastic.org/docs/configuration/radio/display) — Einheiten, Uhr und Kompass für den Bildschirm des Knotens, auf meshtastic.org
