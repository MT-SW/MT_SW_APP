---
title: Karte & Wegpunkte
parent: Benutzerhandbuch
nav_order: 6
last_updated: 2026-12-22
description: Knotenpositionen auf der Karte anzeigen, Wegpunkte erstellen und teilen, Kartenebenen verwalten, Site Planner und Signalmessungen nutzen sowie Positionsfreigabe und Datenschutz steuern.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Karte & Wegpunkte

Der Kartenbildschirm zeigt die geografischen Positionen der Knoten in deinem Mesh zusammen mit geteilten Wegpunkten.

In der Web-App laufen die Karte, die Knotenkarten, die Tracks, die Traceroute-Karte und die Erkennungskarte auf MapLibre. Auch der [Site Planner](#site-planner) und die [Kartenebenen](#kartenebenen) funktionieren dort. Importierte Dateien und Abdeckungsschätzungen bleiben nur bis zum Neuladen oder Schließen des Browser-Tabs erhalten, und `.kmz`-Dateien lassen sich nicht importieren. Offline-Karten und Gelände-Downloads gibt es nur in der Android- und Desktop-App.

## Kartenansicht

Die Karte zeigt:
- **Knotenpositionen** — farbige Markierungen für jeden Knoten, der seinen Standort meldet
- **Wegpunkte** — geteilte Orte von Interesse
- **Deine Position** — dein aktueller GPS-Standort

### Knotenmarkierungen

Jeder Knoten, der eine Position meldet, erscheint als **Knoten-Chip** mit seinem Kurznamen. Der Chip hat die eigene Identitätsfarbe des Knotens (eine feste Farbe, die aus seiner Knotennummer abgeleitet wird). Es ist derselbe Chip wie in der Knotenliste, daher sieht ein Knoten überall gleich aus. Die Markierungsfarbe zeigt **nicht** an, ob ein Knoten online oder offline ist. Aktualisiert sich die Position eines Knotens live, pulsiert seine Markierung kurz. Ein Tippen auf einen Chip öffnet die Details dieses Knotens.

### Kartensteuerung

- **Zoomen** — mit zwei Fingern auseinander- oder zusammenziehen oder die Schaltflächen +/- verwenden
- **Verschieben** — ziehen, um die Karte zu erkunden
- **Zentrieren** — tippe auf die Standortschaltfläche, um deiner Position zu folgen
- **Knoten antippen** — tippe auf eine Knotenmarkierung, um die Details anzuzeigen

Die schwebende Werkzeugleiste bietet schnellen Zugriff auf den Kompass, die Auswahl von Kartentyp und Ebenen, Knotenfilter, den Site Planner und die Standortverfolgung. Tippe auf den Kompass, um die Karte wieder nordorientiert auszurichten, oder auf die Standortschaltfläche, um deiner aktuellen Position zu folgen. Solange die Karte dir folgt, schaltet der Kompass stattdessen die Kursfixierung ein und aus, sodass sich die Karte mit dem Telefon dreht. Auf **Google-Play**-Builds kommt eine Aktualisierungsschaltfläche dazu, solange eine Netzwerkebene angezeigt wird. Auf **FOSS** und **Desktop** aktualisierst du eine Netzwerkebene stattdessen über ihre eigene Zeile im Ebenen-Blatt.

![Schwebende Kartenleiste mit Kompass, Filter, Aktualisierung und Standortsteuerung](../../assets/screenshots/map_controls_overlay.png)

### Karte filtern

Tippe in der schwebenden Werkzeugleiste auf die Filterschaltfläche, um **Karte filtern** zu öffnen. **Anzeige** steuert, was gezeichnet wird: **Nur Favoriten**, **Wegpunkte anzeigen**, **Genauigkeitskreise anzeigen** und ein Schieberegler, der Knoten ausblendet, von denen länger nichts gehört wurde. **Knotenrollen** ist ein Chip pro Gerätrolle, dazu **Alle**, um jede Rolle anzuzeigen. Ein ausgewählter Chip bedeutet, dass diese Rolle angezeigt wird. **Knoten** engt die Auswahl weiter ein mit **Offline-Knoten ausblenden**, **Nur direkte Knoten anzeigen**, **Nur signierte**, **Nur verschlüsselte**, **MQTT ausschließen**, **Ignorierte Knoten anzeigen** und **Unbekannte einbeziehen**. Es gelten dieselben Regeln wie bei den [Filterschaltern](nodes) der Knotenliste.

Ein Punkt auf der Filterschaltfläche bedeutet, dass mindestens ein Filter Knoten ausblendet. Prüfe das, bevor du annimmst, dass im Mesh Ruhe herrscht. Schaltest du **Wegpunkte anzeigen** aus, werden alle Wegpunkte ausgeblendet, auch deine eigenen. **Ignorierte Knoten anzeigen** fügt sie der Karte hinzu, statt nur sie anzuzeigen, anders als **Nur ignorierte Knoten anzeigen** in der Knotenliste.

## AR-Mesh-Ansicht

Die Mesh-Ansicht zeichnet Knoten und Wegpunkte über die Kamera des Telefons. Jeder erscheint in der Richtung und auf der Höhe, in der er steht, mit seiner Entfernung und dem Alter seiner Position. Sie braucht eine Rückkamera und einen Lagesensor. Deshalb erscheint sie nur auf Android-Telefonen, die beides haben, sowohl in Google-Play- als auch in FOSS-Builds. Auf dem Desktop ist sie nicht verfügbar. Beim Öffnen fragt sie zuerst nach Kamerazugriff und dann nach dem Standort.

Tippe auf die Schaltfläche der Mesh-Ansicht (**Mesh-Ansicht öffnen**) unter den Schaltflächen der Karte, neben dem Planer, um das ganze Mesh zu sehen. Die Ansicht öffnet sich zuerst als **Geländepanorama**: die Silhouette ringsum, so wie sie von dem Ort aus zu sehen ist, an dem dein Knoten steht (seine Position und Höhe), mit den Knoten davor. Den Ort änderst du über die Schaltfläche „Von“: dein Knoten (Standard), dieses Telefon, jeder andere Knoten mit Position oder eine von Hand eingegebene Position. Die Antennenhöhe wird standardmäßig aus der Höhe des Knotens berechnet („Von Knoten“) und lässt sich von Hand einstellen (2, 5, 10, 20, 30 m). Knoten werden wie auf der Karte gezeichnet (ein farbiges Abzeichen mit dem Kurznamen). Sie haben einen **grünen** Rand, wenn sie über dem Grat vor ihnen stehen, und einen **roten**, wenn ein Grat sie verdeckt. Ziehe, um die Ansicht zu drehen. Wähle die Geländereichweite (2, 5, 15, 25, 40, 80 oder 100 km; sie lädt nur Gelände) und getrennt davon „Knoten bis“ (25, 50, 100, 200, 500 oder 1000 km; standardmäßig 100 km). Knoten jenseits der Geländereichweite werden trotzdem gezeichnet und nur durch Hügel innerhalb des geladenen Geländes verdeckt. Tippe auf einen Knoten, um seine Details zu öffnen. Unter „Optionen“ legst du die Antennenhöhe der angezeigten Knoten fest, den Faktor des Funkhorizonts (4/3 oder 1 für einen rein geometrischen), das Sichtfeld (60°–360°) sowie ob nur Knoten in Sicht und die Namen angezeigt werden. Unter „Optionen“ kannst du außerdem **Gebäude** einschalten (standardmäßig aus): Dann wird die Silhouette um die Gebäude aus OpenStreetMap erhöht. Du lädst sie einmal herunter („Gebäude herunterladen“, rund um dein verbundenes Funkgerät: alle Gebäude bis 15 km, nur die hohen, also ab acht Stockwerken oder 20 m, bei 25, 50 oder 100 km). Sie werden vom Gerät gelesen, damit das Öffnen des Panoramas schnell bleibt. „Gespeicherte Gebäude löschen“ entfernt sie. Es ist nur Geometrie: Ein Knoten in Sicht kann trotzdem außerhalb der Funkreichweite liegen. Das entscheidet das Linkprofil im Planer. Das Gelände stammt aus derselben Quelle wie der Planer (Internet nötig), und die Methode stammt aus der Horizontansicht von MeshRF (GPL-3.0). Das Kamerasymbol oben schaltet zur unten beschriebenen Kameraansicht um, und von der Kamera führt der Weg zurück zum Panorama. Ein Track oder eine Traceroute öffnet direkt die Kameraansicht. Die Ansicht wird durch dieselben Einstellungen von **Karte filtern** gefiltert wie die Karte. Das Kontextmenü eines Knotens in der Knotenliste, seine Detailseite, sein Kompass-Blatt, sein Standortprotokoll und eine Traceroute-Karte öffnen die Ansicht ebenfalls. Von einem Knoten aus geöffnet, zeigt sie nur diesen Knoten sowie den Track oder die Route, von der du kommst. Das Panorama dreht sich mit dem Telefon (Schaltfläche **Kompass**; berührst du die Ansicht, schaltet sich der Kompass aus, damit du von Hand umsehen kannst). Die Schaltfläche **Verschieben** zeigt dieselbe Karte wie die Hauptkarte (Grundkarte, Zoom, Knoten als farbige Abzeichen) mit einem Kreuz in der Mitte. Verschiebe es und lass los: Dann wird das Panorama vom neuen Ort aus neu gezeichnet, überall im Gebiet (**Zurück zu meinem Knoten** stellt den Standardort wieder her). Der Schalter **Nur Favoriten** unter „Optionen“ zeigt nur Favoriten-Knoten. Knoten, die keine genaue Position melden, erhalten **Genauigkeitskreise**: einen Bodenkreis auf der Verschiebekarte und ein Oval in der Größe der Unsicherheit im Panorama. Schalte sie unter „Optionen“ aus. Reichweite, Antennenhöhen, Faktor des Funkhorizonts und Knotenreichweite werden gemerkt. Die Ansicht nutzt dieselben Farben wie der Rest der App. Unter „Optionen“ findest du außerdem **Gelände offline**: Die Schaltfläche „Gelände speichern“ speichert auf dem Gerät das Gelände um den Ort, von dem aus du schaust, für jede Reichweite bis zu der unter „Wie viel Gelände speichern“ gewählten (2, 5, 15, 25, 40, 80 oder 100 km; standardmäßig 100 km). Es braucht etwa zehn bis einige zehn MB, und die Größe wird angezeigt. Das gespeicherte Gelände funktioniert ohne Internet, und das Panorama sowie der Linkplaner nutzen es. „Gespeichertes Gelände löschen“ entfernt es. Das Aussehen des Geländes (geglättete Grate, Talnebel, Felsstruktur, Wälder, warmes Licht bei tiefer Sonne) hängt von der Einstellung **Panorama-Qualität** unter „Weitere Optionen“ ab: _Automatisch_ (Standard: beginnt mit der besten Qualität und wechselt von selbst auf eine niedrigere, wenn das Bild ruckelt), _Beste_, _Sehr gut_ oder _Gut_ (leicht). Eine manuelle Wahl schaltet den Automatikmodus aus. Die Grate haben einen Glasverlauf mit einer hellen Umrandung. Die Fels- und Waldstruktur (Körnung und dunkler Wald an den Hängen) schaltest du separat über die Einstellung **Fels- und Waldstruktur** ein (standardmäßig aus).

- **Tippen** auf einen Knoten öffnet seine Detailseite, auf einen Wegpunkt seine Informationen.
- **Gedrückt halten** auf einen Knoten oder Wegpunkt, um ihn zu finden. Die Ansicht zeigt, wie weit du drehen und neigen musst. Das Telefon tickt, wenn du näher kommst, und pulsiert einmal, sobald du das Ziel erreicht hast.
- Ein Knoten, dessen Unsicherheit der Position deinen eigenen Standort abdeckt, hat keine sinnvolle Richtung. Er erscheint deshalb stattdessen auf dem Radar unten. Halte das Telefon nach unten, um das Radar zu vergrößern.
- Geofences von Wegpunkten sind umrandet, und die Ansicht zeigt an, wenn du in einem liegst.
- [Signalmessungen](#signalmessung), die auf der Karte angezeigt werden, sind rund um dich am Boden eingezeichnet, in denselben Farben, bis etwa 300 m. Während eine Messung aufzeichnet, zeigt die Ansicht das mit der Anzahl der Messwerte an. So kannst du eine Strecke abgehen und zusehen, wie sich die Abdeckung füllt.

Hat die Position deines Telefons keine Höhe, stehen Ziele auf deiner Höhe, und die Ansicht weist darauf hin, dass die Höhe nur ungefähr ist. Ohne Kamerazugriff oder wenn das Telefon zu heiß ist, läuft die Ansicht als Kompass weiter.

## Wegpunkte

Wegpunkte sind geteilte Orte von Interesse, die für alle in deinem Mesh sichtbar sind.

### Einen Wegpunkt erstellen

Dein Knoten muss verbunden sein. Ohne Verbindung ignoriert die Karte das Gedrückthalten, weil das Speichern eines Wegpunkts bedeutet, ihn zu senden.

1. Halte die Karte am gewünschten Ort gedrückt.
2. Gib einen Namen und optional eine Beschreibung ein.
3. Wähle ein Symbol oder Emoji für den Wegpunkt.
4. Tippe auf **Senden**, um ihn im Mesh zu teilen.

Wegpunkte werden immer an das ganze Mesh im Hauptkanal gesendet. Anders als eine Nachricht kann ein Wegpunkt nicht an einen einzelnen Kanal gerichtet oder als Direktnachricht gesendet werden.

### Eigenschaften des Wegpunkts

| Eigenschaft | Beschreibung |
|----------|-------------|
| Name | Kurze Bezeichnung (maximal 29 Zeichen) |
| Beschreibung | Optionale, ausführlichere Beschreibung |
| Symbol | Emoji als sichtbare Markierung auf der Karte |
| Gesperrt | Ist er gesperrt, können nur die Ersteller ihn bearbeiten oder löschen |
| Ablauf | Optionaler Zeitpunkt für das automatische Entfernen |
| Geofence | Optionaler Bereich für Benachrichtigungen bei Betreten oder Verlassen — siehe [Geofences von Wegpunkten](#geofences-von-wegpunkten) |

### Ablauf von Wegpunkten

Ein Wegpunkt bleibt, bis du ihn löschst, es sei denn, du schaltest in der Wegpunkt-Bearbeitung **Läuft ab** ein. Der Schalter setzt das Ablaufdatum auf acht Stunden später. Ändere es mit den Auswahlfeldern **Datum** und **Uhrzeit**. Ist diese Zeit vorbei, wird der Wegpunkt entfernt. Das eignet sich für vorübergehende Markierungen wie Sammelpunkte, Gefahrenstellen oder Treffpunkte.

Abgelaufene Wegpunkte werden automatisch von der Karte ausgeblendet, damit sie die Anzeige nicht überladen. Der Countdown richtet sich nach der absoluten Zeit, die du gewählt hast, und nicht nach einer Dauer ab dem Erstellen oder Empfangen des Wegpunkts.

### Geofences von Wegpunkten

Jeder Wegpunkt kann außerdem einen **Geofence** festlegen, also einen Warnbereich. So wirst du oder andere benachrichtigt, wenn ein Knoten ihn betritt oder verlässt:

1. Lege einen **Geofence-Radius** über die Voreinstellungs-Chips fest (oder **Aus**, um ihn zu deaktivieren). Alternativ tippe auf **Bereich auf Karte festlegen** und dann auf die Karte an der Stelle, bis zu der der Kreis um die Markierung reichen soll (eigener Radius).
2. Sobald ein Bereich festgelegt ist, schalte **Bei Betreten benachrichtigen** und/oder **Bei Verlassen benachrichtigen** ein.
3. Optional kannst du **Nur Favoriten** aktivieren, um Warnungen auf deine favorisierten Knoten zu beschränken.

Da Wegpunkte (und ihre Geofences) an das ganze Mesh gesendet werden, wird standardmäßig nur der **Ersteller** gewarnt. Teilt dir jemand einen Wegpunkt mit Geofence, bietet dessen Detailansicht eine Option **Benachrichtige mich bei Übergängen** an. Damit erhältst du auch für ihn Warnungen beim Betreten und Verlassen.

### Wegpunkte verwalten

- Tippe auf einen Wegpunkt, um Name, Beschreibung und Geofence-Radius zu sehen. Auf **Google-Play**-Builds öffnet der erste Tipp die Infoblase der Markierung. Tippe auf die Blase, um den Wegpunkt selbst zu öffnen.
- **Gesperrte Wegpunkte** kann im Mesh nur der Knoten ändern, der sie gesperrt hat.
- Ungesperrte Wegpunkte kann jedes Mesh-Mitglied bearbeiten, solange es mit einem Knoten verbunden ist. Beim Speichern wird der Wegpunkt erneut gesendet.
- Beim Bestätigen des Löschens wird nur deine eigene Kopie entfernt. Um ihn auch von allen anderen Karten zu entfernen, wähle im Löschdialog **Für alle löschen**. Dieses Kästchen erscheint nur bei Wegpunkten, die du ändern darfst (ungesperrt oder von dir gesperrt), und nur, solange du verbunden bist.

## Kartenebenen

Tippe auf das Ebenen-Symbol auf der Karte, um **Kartenebenen verwalten** zu öffnen. Dort importierst du eigene Überlagerungen im Format `.kml`, `.kmz` oder GeoJSON. Dazu gehören KMZ-Bodenüberlagerungen (georeferenzierte Bilder, etwa exportierte Topo- oder Luftbildkacheln), die an ihren angegebenen Grenzen liegen. Eine Ebene fügst du hinzu, indem du mit **Ebene hinzufügen** eine Datei wählst, mit MT_SW eine Datei öffnest oder sie aus einer anderen App in die App teilst. Eine so geöffnete oder geteilte Datei wird abgelehnt, wenn sie größer als 50 MB ist (10 MB bei GeoJSON). **Netzwerkebene hinzufügen** nimmt stattdessen einen Namen und eine `https://`-URL zu einer KML- oder GeoJSON-Datei auf (`http://` funktioniert auch auf dem Desktop, auf Android aber nur für `localhost`). Diese Ebene hat dann in der Übersicht ihre eigene Aktualisierungsschaltfläche. Das Blatt scrollt als eine Seite, sodass die Ebenenliste auch unter einer langen Liste heruntergeladener Regionen erreichbar bleibt. Auf **Google-Play**-Builds lädt die Aktualisierungsschaltfläche der Werkzeugleiste alle sichtbaren Netzwerkebenen auf einmal neu.

Die Größe einer Ebene ist begrenzt, um den Arbeitsspeicher zu schützen: Eine GeoJSON-Ebene über 10 MB sowie eine KML- oder KMZ-Ebene über 50 MB werden beim Import abgelehnt und nicht gezeichnet. Eine `.json`-Datei, die kein GeoJSON ist, wird abgelehnt. Auf **Google-Play**-Builds bleibt eine Ebene mit mehr Details, als die Karte darstellen kann, ungezeichnet, und eine Meldung nennt die Ebene.

Importierte Ebenen sind mit einem Schalter zum Ein- und Ausblenden und einer Option zum Entfernen aufgelistet. Jede Ebene, ob importiert oder eingebaute Überlagerung, hat einen eigenen Deckkraft-Schieberegler, solange sie eingeschaltet ist. So lässt sich eine Überlagerung abblenden, statt sie nur ganz auszuschalten. Das funktioniert auf dem Google-Play-Build, dem FOSS-Build und dem **Desktop**, der denselben Ebenenspeicher und Dateiauswahldialog nutzt.

### Site Planner

Der **Site Planner** schätzt die HF-Abdeckung für einen Sender und zeichnet sie als farbcodierte Überlagerung auf die Karte. Öffne ihn über die Schaltfläche Site Planner in der Kartenwerkzeugleiste oder über **Abdeckung schätzen** auf der Detailseite eines Knotens (nur für Knoten mit bekannter Position angezeigt). Das Formular hat vier Abschnitte:

- **Standort / Sender**: Name, Breiten- und Längengrad, **Sendeleistung (W)**, **Frequenz (MHz)**, **Antennenhöhe (m)** und **Antennengewinn (dBi)**. Chips wie **Aktuelle Knotenposition verwenden** und **Kartenmitte verwenden** füllen die Koordinaten aus.
- **Empfänger**: **Empfängerempfindlichkeit (dBm)** und **Empfängerhöhe (m)**.
- **Simulationsoptionen**: **Maximale Reichweite (km)**, von 1 bis 150.
- **Anzeige**: **Farbpalette**.

Tippe auf **Abdeckung schätzen**, um die Berechnung zu starten. Die App rechnet selbst mit dem Ausbreitungsmodell ITU-R P.1812 über das Gelände von Mapterhorn, auf Google-Play-, FOSS-, Desktop- und Web-App gleichermaßen. Das Gelände wird beim ersten Schätzen eines Gebiets heruntergeladen. Dieser Schritt braucht deshalb eine Netzwerkverbindung. Schlägt er fehl, kehrt das Formular mit dem Hinweis zurück, deine Verbindung zu prüfen. Die fertige Schätzung wird unter **Kartenebenen verwalten** als Ebene der Abdeckungsschätzung hinzugefügt, und die Karte springt dorthin.

### Signalmessung

Der Site Planner sagt die Abdeckung voraus, die **Signalmessung** misst sie. Schalte unten im Ebenen-Blatt **Aufnehmen** ein und geh oder fahre dann mit deinem Funkgerät herum. Jedes Paket, das das Funkgerät über LoRa hört, wird mit seiner Signalstärke (RSSI und SNR) und dem Standort deines Telefons in diesem Moment protokolliert. Die Messung empfängt nur. Sie sendet nichts ins Mesh.

![Steuerung der Signalmessung mit laufender Aufnahme, Farblegende, Heatmap-Schalter und zwei aufgelisteten Messungen](../../assets/screenshots/map_signal_survey.png)

Jedes Einschalten von **Aufnehmen** startet eine neue Messung, und das Ausschalten beendet sie. Die Messung wird während der Aufnahme auf der Karte gezeichnet: farbige Quadrate entlang deiner Route, die jeweils für den besten Messwert innerhalb des Quadrats stehen. Die Quadrate sind auf Straßenebene etwa 50 m breit und werden beim Herauszoomen größer, damit eine Messung auch auf Stadtebene sichtbar bleibt.

- **Farben** bewerten den besten SNR des Quadrats im Verhältnis zum Modem-Preset, auf dem die Messung aufgenommen wurde. Es ist dieselbe Bewertung wie beim Signalmesser: Grün ist gut, Gelb mittel, Orange schlecht und Rot zu schwach, um sich darauf zu verlassen. Siehe [So funktioniert der Signalmesser](signal-meter).
- **Tippe auf ein Quadrat** für seinen SNR und RSSI, wie viele Messwerte es enthält, wie viele Knoten dort gehört wurden und wann der letzte eintraf. Von dem Quadrat zu jedem dort direkt gehörten Knoten laufen Linien in der Farbe des Signals dieses Knotens. So siehst du, welcher Knoten welche Straße abdeckt. Eine Linie endet dort, wo der Knoten seine Position meldet, mit der Genauigkeit, die er teilt. Ein Knoten, der keine Position teilt, erhält keine Linie.
- **Als Heatmap anzeigen** ersetzt die Quadrate durch einen weichen Schein in denselben Farben. Jede Farbe leuchtet dort, wo die Route durch Quadrate dieser Bewertung führte. Ein Ort, an dem du eine Weile gestanden hast, leuchtet daher nicht heller als einer, an dem du nur vorbeigefahren bist. Während die Heatmap angezeigt wird, lassen sich Quadrate nicht antippen.
- **In der [AR-Mesh-Ansicht](#ar-mesh-ansicht)** werden die sichtbaren Messungen am Boden um dich herum gezeichnet.
- **Messungen** sind unter dem Schalter aufgelistet, die neuesten zuerst. Das Auge blendet eine Messung auf der Karte ein oder aus, die Download-Schaltfläche exportiert ihre Messwerte als CSV in eine Datei deiner Wahl, und der Papierkorb löscht sie.

Die Aufnahme ist aus, bis du sie einschaltest. Sie bleibt an, bis du sie ausschaltest oder die App beendet wird. So wird der Standort auch genutzt, während die App im Hintergrund läuft. Messwerte werden pro Funkgerät gespeichert. Sie bleiben auf deinem Gerät, sofern du sie nicht exportierst, und sind in einer Datenbanksicherung enthalten. Ein Messwert wird dort platziert, wo das Funkgerät steht: anhand des eigenen GPS des Funkgeräts, solange dessen letzte Bestimmung weniger als 15 Sekunden alt ist. Andernfalls anhand des Standorts deines Telefons, wenn dieser weniger als 15 Sekunden alt und auf 50 m genau ist oder gar keine Genauigkeit angibt. Ein Funkgerät mit fester Position oder ein GPS, das meldet, still zu stehen, wird an dieser Position platziert. Bei einem Funkgerät, das über das Netzwerk verbunden ist, wird der Standort des Telefons nur verwendet, solange das Funkgerät keine eigene Position meldet, denn das Funkgerät kann woanders stehen. Ohne beides wird nichts protokolliert. Die Zeile unter **Aufnehmen** sagt, was fehlt, mit einer Schaltfläche, um den Zugriff zu erlauben oder die Standorteinstellungen zu öffnen. Die Aufnahme pausiert außerdem, solange kein Funkgerät verbunden ist, und in den ersten 15 Sekunden nach dem Verbinden. Die Signalmessung funktioniert auf Android, iPhone/iPad und dem Desktop. Ein Computer hat keinen eigenen Standort und nutzt deshalb nur die GPS-Position des verbundenen Funkgeräts. Hat das Funkgerät noch keine gemeldet, sagt die Zeile unter **Aufnehmen**, dass sie darauf gewartet wird.

## Positionsfreigabe

### Positionsfreigabe aktivieren

Dein Knoten teilt seine GPS-Position auf Grundlage von:
- **Sendeintervall** — die Position im festen Takt teilen
- **Intelligente Position** — erst teilen, wenn du weit genug gezogen bist. **Mindestintervall** legt den kürzesten Abstand zwischen zwei Sendungen fest, **Mindestentfernung**, wie weit du dich bewegt haben musst
- **Feste Position** — eine von dir eingegebene Breite, Länge und Höhe veröffentlichen statt der GPS-Messung
- **GPS-Modus** — **Aktiviert**, **Deaktiviert** oder **Nicht vorhanden** an dieser Hardware. Nur verfügbar, solange **Feste Position** aus ist

Die Positionseinstellungen findest du unter **Einstellungen → Geräte-Konfiguration → Position**. Beim Speichern startet der Knoten neu. Ohne Verbindung öffnet sich der Bildschirm nur zum Lesen, mit dem Hinweis, dich zu verbinden, bevor du etwas änderst. Die vollständige Feldliste steht unter [Einstellungen — Funk & Benutzer](settings-radio-user).

### Datenschutz

> 🔒 **Datenschutz:** Positionsdaten werden an alle Knoten in deinem Kanal gesendet. Willst du deinen Standort nicht teilen, stelle den **GPS-Modus** auf **Deaktiviert** oder nutze eine **Feste Position** an einem anderen Ort. Um weiterhin eine Position zu teilen, ohne dich genau zu verorten, bearbeite den Kanal unter **Einstellungen → Kanäle**, schalte **Genauer Standort** aus und stelle den Schieberegler darunter ein. Der Kanal veröffentlicht dann ein ungefähres Gebiet, angezeigt als ± eine Entfernung, statt eines genauen Punkts. Ein Kanal, der nicht sicher verschlüsselt ist (ein Ein-Byte-Schlüssel, der Standardschlüssel oder kein Schlüssel auf dem Hauptkanal oder auf einem Zusatzkanal, dessen Hauptkanal einer dieser Fälle ist), kann keine genaue Position übertragen. Der Schalter ist dann deaktiviert mit dem Hinweis „Nicht verfügbar auf einem Kanal, der nicht sicher verschlüsselt ist“, und der Schieberegler stoppt bei 15 Bit.

## Kartenquellen

Jeder Build bietet im Kartenwerkzeug eine Auswahl der Grundkarte. **Google-Play**-Builds starten
mit Googles eigenen Kartentypen, **FOSS** und **Desktop** mit den Vektorstilen von MapLibre.
Weiter unten in der Auswahl der Grundkarte bieten alle drei dieselben Rasterkarten an:

| Grundkarte | Hinweise |
| --- | --- |
| Normal / Satellit / Gelände / Hybrid | Nur Google Play — Googles eigene Kartentypen |
| Liberty | Standard auf FOSS und Desktop. Vektor-Straßenkarte |
| Positron | Nur FOSS und Desktop. Vektorkarte mit geringem Kontrast; die Knotenmarkierungen bleiben darauf lesbar |
| Dark | Nur FOSS und Desktop. Vektorkarte für dunkle Designs |
| OpenStreetMap | Klassische Raster-Straßenkacheln |
| OpenTopoMap | Rastertopografie |
| USGS Topo / USGS Imagery | Nur Abdeckung in den USA |
| Esri Topo / Esri Imagery | Topografie und Satellitenbilder |

Überlagerungen lassen sich über jeder Grundkarte im Ebenen-Blatt ein- und ausschalten:

- **Wetterradar** — NOAA NEXRAD-Reflektivität (Abdeckung in den USA)
- **Schummerung** — Geländerelief aus einer Online-Kachelquelle, nur auf **FOSS** und **Desktop**. Google
  Play zeichnet die Schummerung aus heruntergeladenem Offline-Gelände. Hilfreich, um zu verstehen,
  warum eine Verbindung fehlschlägt, denn die Reichweite von LoRa ist durch das Gelände begrenzt

### Eigene Kachelquelle hinzufügen

Jede XYZ-Kachel-Adresse kann als Grundkarte hinzugefügt werden, auf jeder Variante
und auf dem Desktop. Öffne **Eigene Kachelquellen verwalten** am Ende der Auswahl
der Grundkarte und füge eine URL-Vorlage mit `{z}`, `{x}` und `{y}` ein, dazu `{s}`, falls der Anbieter wechselnde Subdomains nutzt. Ein Beispiel für einen nationalen Kartendienst:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Auf **Android** muss die Vorlage `https://` verwenden. Unverschlüsseltes `http://` funktioniert nur für `localhost`.

Kacheln werden auf dem Datenträger zwischengespeichert. Beim Verschieben lädt die Karte daher nicht erneut herunter, was du gerade angesehen hast.

Auf **Android** importiert derselbe Bildschirm außerdem ein lokales `.mbtiles`-Archiv für die vollständige Offline-Nutzung.

Auf **FOSS**-Builds wählst du zuerst eine Vektor-Grundkarte: Liberty, Positron oder Dark. Ein Download ist an einen Vektorstil
gebunden, und **Download starten** bleibt über einer Rasterkarte deaktiviert. Rahme das gewünschte Gebiet auf dem Bildschirm
ein und tippe im Abschnitt **Cache-Manager** des Ebenen-Blatts auf **Download starten**. Das erstellt ein angehaltenes Paket
für die aktuelle Zoomstufe plus zwei tiefere Stufen. Drücke auf den Abspielen-Knopf in der Zeile des Pakets, um es herunterzuladen.
Während sich die Offline-Datenbank öffnet, zeigt der Abschnitt einen Fortschrittsbalken. Lässt sie sich nicht öffnen,
steht im Abschnitt **Offline-Karten sind auf diesem Gerät nicht verfügbar**, und **Download starten** bleibt deaktiviert. Kann
das Gebiet nicht gespeichert werden, steht dort **Dieses Gebiet konnte nicht für die Offline-Nutzung gespeichert werden**.

Auf **Google Play** laden im Abschnitt **Offline-Manager** des Ebenen-Blatts eigene Offline-Regionen herunter. Sie enthalten
Gewässer, Straßen und Verwaltungsgrenzen, die aus dem öffentlichen Basiskarten-Datensatz von Protomaps stammen und direkt
als Kartenformen statt als Rasterkacheln gezeichnet werden. Rahme das gewünschte Gebiet ein, tippe auf **Download
starten** und schalte nach Abschluss **Auf Karte anzeigen** ein, um es zu zeichnen. Der Schalter ist standardmäßig aus,
damit ein Download die Live-Karte nicht ungefragt überdeckt. Ohne Netzwerk nennt er außerdem die Orte und Gewässer im Blickfeld.
**Der Desktop** hat keine Downloads von Offline-Grundkarten, das Offline-Gelände unten funktioniert dort aber.

### Offline-Gelände

Schummerung und Höhenlinien können ebenfalls für die Offline-Nutzung heruntergeladen werden. So zeigt eine heruntergeladene Fläche auch ohne
Netzwerk, warum eine Verbindung fehlschlägt. Die Geländedaten stammen von Mapterhorn und sind auf der Karte angegeben. Auf **Google Play**
hat jede heruntergeladene Region in der Liste **Offline-Manager** eine Schaltfläche **Gelände herunterladen**. Das Gelände gehört zur
Region und teilt ihr Speicherlimit. Ist ein Gebiet für Gelände zu groß, bittet die App, näher heranzuzoomen oder eine kleinere Region zu
wählen. Sobald das Gelände heruntergeladen ist, weicht die Schaltfläche den Schaltern **Schummerung** und **Höhenlinien**. Beide sind aus,
bis du sie einschaltest. Die Schummerung wird bei voller Stärke bis eine Zoomstufe über dem tiefsten heruntergeladenen Gelände an dieser
Stelle gezeichnet, fällt bei zwei Stufen darüber auf die halbe Stärke ab und verschwindet bei drei Stufen. Die Höhenlinien bleiben sichtbar.
Auf **Google Play** bietet das Einschalten von **Schummerung** außerdem **Täler schattieren** an, standardmäßig aus. Das verdunkelt Täler
und Schluchten nach dem Anteil des Himmels, den sie sehen, unabhängig davon, in welche Richtung sie zum Licht liegen. Auf **FOSS**- und
**Desktop**-Builds hat das Ebenen-Blatt einen eigenen Abschnitt **Offline-Gelände**: Rahme das Gebiet ein, tippe auf **Download starten**,
und die Schummerung und die Höhenlinien werden ab dann automatisch gezeichnet, sobald das heruntergeladene Gebiet im Blickfeld liegt.

### Offline gehen

Über der Karte erscheint eine Pille mit der Aufschrift **Offline — zwischengespeicherte Kartendaten werden angezeigt**,
sobald das Gerät keine Netzwerkverbindung hat. Auf **Google-Play**-Builds schaltet die Karte, wenn du ein lokales
`.mbtiles`-Archiv importiert hast, bei Verlust des Netzwerks automatisch darauf um, ganz ohne Schalter. Sobald du
wieder verbunden bist, schaltet sie zurück, solange du dazwischen keine andere Grundkarte selbst gewählt hast. Auf **FOSS**-Builds
bleibt ein heruntergeladenes Offline-Gebiet von selbst sichtbar. Die Pille dient dort nur der Information.
**Desktop** lädt Offline-Gelände, aber keine Grundkarten-Pakete. Die Pille ist dort ebenfalls nur informativ.

## Verwandte Themen

- [Knoten](nodes) — Knotenliste anzeigen und filtern
- [Knotenmesswerte](node-metrics) — Signalqualität und Positionsverlauf einzelner Knoten
- [Lokale Mesh-Erkennung](discovery) — Traceroute und Nachbarinformationen zum Verständnis der Mesh-Topologie
- [Einheiten & Gebietsschema](units-and-locale) — Anzeigeformate für Entfernungen und Koordinaten

## Ausbreitungsschicht

Die Einstellungen der Kartenebenen haben einen Abschnitt **Ausbreitung (Wettervorhersage)**: Eine farbige Ebene zeigt, wo das Wetter die Reichweite deines Funkbandes vergrößert. Sie bietet eine Wahl der Art, einen Transparenz-Schieberegler, einen Stunden-Schieberegler (eine 24-Stunden-Vorhersage) und eine automatische Aktualisierung. Beschreibung: [MT_SW-Funktionen](mt-sw-features). Daten: Open-Meteo.com (CC BY 4.0). Die Vorhersage wird für **Gebiete** heruntergeladen. Du kannst mehrere hinzufügen (bis zu 8), kleinere, größere, mehr oder weniger detaillierte (**Gebiet für diese Ansicht hinzufügen**, mit Auswahl der Detailstufe: normal, detailliert, sehr detailliert). Gebiete dürfen sich überschneiden. Wo sie es tun, wird das mit dem feineren Raster oben gezeichnet. Jedes Gebiet kann benannt werden (ein Namensfeld beim Hinzufügen; unbenannte heißen „Gebiet 1, 2…“). Bei mehreren werden ihre Umrisse auf der Karte gezeichnet. Jedes Gebiet entfernst du einzeln mit seinem Papierkorb-Knopf. **Alle Gebiete aktualisieren** lädt sie alle auf einmal herunter, jeweils innerhalb der eigenen Grenzen. Gebiete werden auf dem Gerät gespeichert. Die automatische Aktualisierung aktualisiert sie alle gemeinsam, sobald die älteste Vorhersage einige Stunden alt ist.
