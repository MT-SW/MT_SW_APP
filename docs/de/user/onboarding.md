---
title: Erste Schritte
parent: Benutzerhandbuch
nav_order: 1
last_updated: 2026-12-18
description: Ersteinrichtung beim ersten Start — Berechtigungen, Einführungsablauf und nächste Schritte nach dem Verbinden deines Knotens.
aliases:
  - first-launch
  - setup
  - intro
---

# Erste Schritte

Diese Seite behandelt den Ablauf beim ersten Start der MT_SW-Android-App, wofür jede Berechtigung gedacht ist und wie du sie später wieder aufrufst.

## Erster Start

Wenn du die App zum ersten Mal öffnest, führt dich die App durch einen Einführungsablauf, der die wichtigsten Berechtigungen und Einstellungen einrichtet. Gehe die Schritte der Reihe nach durch oder überspringe sie — nichts davon ist einmalig. Jede Berechtigung kannst du später im Abschnitt **Berechtigungen** unter **Einstellungen** in der App prüfen und erteilen.

### Willkommensbildschirm

Der Willkommensbildschirm stellt MT_SW mit drei Funktionszeilen vor:

| | |
|---|---|
| **Immer verbunden bleiben** | Kommuniziere ohne Mobilfunknetz abseits der Zivilisation mit deinen Freunden und deiner Gemeinschaft. |
| **Eigene Netzwerke aufbauen** | Richte mit wenig Aufwand private Mesh-Netzwerke für sichere und zuverlässige Kommunikation in abgelegenen Gebieten ein. |
| **Standorte verfolgen und teilen** | Teile deinen Standort in Echtzeit und halte deine Gruppe mit den integrierten GPS-Funktionen auf dem Laufenden. |

Tippe auf **Loslegen**, um durch die Einrichtung zu gehen.

![Willkommensbildschirm](../../assets/screenshots/onboarding_welcome.png)

## Berechtigungen

Die App fordert während der Einrichtung mehrere Berechtigungen an. Jede hat einen bestimmten Zweck, und einige sind für die Kernfunktionen nötig.

### Bluetooth-Berechtigung

Bluetooth ist die wichtigste Verbindungsart zwischen deinem Telefon und einem Mesh-Knoten. Der Bildschirm **Bluetooth** zeigt, was dir die Berechtigung bringt:
- **Erkennung** — MT_SW-Geräte in deiner Nähe finden und identifizieren.
- **Konfiguration** — die Einstellungen und Kanäle deines Geräts drahtlos verwalten.

Ab Android 12 fragt Android einmal nach **Geräte in der Nähe**, und diese eine Erteilung deckt sowohl das Suchen als auch das Verbinden ab. Ohne sie musst du USB- oder TCP-Verbindungen nutzen. Hardware ohne Bluetooth LE überspringt diesen Bildschirm bei der Einrichtung.

### Standortberechtigung

> ℹ️ **Hinweis:** Standort wird unter Android 12 und neuer nicht für Bluetooth benötigt. **Android 11 und älter** zeigen auf dem Bluetooth-Bildschirm einen Standortschritt statt zwei — diese Versionen behandeln eine Bluetooth-Suche als Standortfunktion, daher fragt die App nach Standort statt nach „Geräte in der Nähe". Zweimal zu fragen würde dich an den Punkt bringen, an dem Android den Dialog gar nicht mehr anbietet (eine zweite Ablehnung unter Android 11; das Kontrollkästchen „Nicht mehr fragen" unter Android 10 und älter). Unter **Android 12 und neuer** sind die beiden getrennt: „Geräte in der Nähe" ist als `neverForLocation` deklariert, und das Ablehnen des Standorts verhindert nicht, dass du einen Knoten findest oder mit ihm verbindest.

MT_SW nutzt deinen Standort außerdem für:
- die Anzeige deiner Position auf der Mesh-Karte
- die Berechnung der Entfernungen zu anderen Knoten
- das Teilen deiner GPS-Koordinaten mit anderen Mesh-Mitgliedern (falls aktiviert)

Wähle unter Android 12 und neuer **Genau**, um deine Position mit dem Mesh zu teilen: Eine ungefähre Erteilung zeigt dich zwar weiterhin auf der Karte, für das Teilen der Position braucht es aber den genauen Standort.

Erteile **„Während der Nutzung der App"**. Die App fordert keinen Hintergrundstandort an — `ACCESS_BACKGROUND_LOCATION` steht nicht in ihrem Manifest —, daher bietet Android keine Option „Immer" an, und Positionsaktualisierungen geschehen nur, während die App im Vordergrund läuft oder ihren Vordergrunddienst ausführt.

Wenn du ablehnst, funktioniert der Rest der App weiter: Unter Android 12 und neuer bleibt Bluetooth unberührt, und nur die Kartenposition und das Teilen der Position sind deaktiviert. Unter Android 11 und älter stoppt auch die Bluetooth-Suche, denn diese Berechtigung steuert Android dafür. Außerdem müssen die systemweiten **Standortdienste** eingeschaltet sein, damit eine Suche überhaupt Ergebnisse liefert.

### Benachrichtigungsberechtigung

Benachrichtigungen informieren dich über:
- eingehende Nachrichten aus Kanälen und Direktnachrichten
- neue Knoten, die dem Mesh beitreten
- niedrigen Akkustand eines Remote-Knotens

Die Benachrichtigungseinstellungen kannst du später in den Android-Systemeinstellungen feinabstimmen. Die App legt für jede Kategorie einen eigenen Benachrichtigungskanal an (dazu noch einige interne, etwa für den Hintergrunddienst), sodass du sie einzeln ein- oder stummschalten kannst.

### Berechtigung für kritische Warnungen

Kritische Warnungen sind Benachrichtigungen mit hoher Priorität, die den Nicht-stören-Modus durchbrechen — für Notfall-Mesh-Warnungen und dringende Nachrichten.

Dieser Schritt ist keine Laufzeit-Berechtigungsabfrage. Es gibt keinen Dialog zum Erteilen oder Ablehnen: Die Schaltfläche öffnet die Android-Systemeinstellungen für den Kanal **Warnbenachrichtigungen** der App, wo du das Durchbrechen selbst einschaltest. Tippe auf **Kritische Warnungen einrichten**, um diese Seite zu öffnen, oder auf **Überspringen**, um weiterzugehen — dieselbe Seite erreichst du später über die Android-Benachrichtigungseinstellungen für MT_SW. Dieser Schritt erscheint nur, wenn du im vorherigen Bildschirm Benachrichtigungen erteilt hast. Überspringst oder lehnst du sie ab, endet die Einrichtung dort.

### Berechtigungen später prüfen

Der Abschnitt **Berechtigungen** unter **Einstellungen** zeigt, wo jede Laufzeitberechtigung steht. Unter Android 12 und neuer listet er fünf: **Berechtigung für Geräte in der Nähe** (Bluetooth), **Standortberechtigung**, **App-Benachrichtigungen**, **Kameraberechtigung** (zum Scannen von QR-Codes für Kanäle, Kontakte und Verbindungscodes) und **Berechtigung für lokales Netzwerk** (um Knoten in deinem WLAN zu finden und zu erreichen). Hardware ohne Bluetooth LE lässt die Zeile **Berechtigung für Geräte in der Nähe** weg. Unter Android 11 und älter deckt eine einzige Zeile **Standortberechtigung** Bluetooth und Standort ab, daher gibt es vier. Die beiden letzten werden bei der Einrichtung nie angefragt, sondern erst, wenn eine Funktion sie zum ersten Mal braucht.

Der Abschnitt zeigt *Alles erlaubt*, wenn jede Berechtigung erteilt ist, *Nichts braucht deine Aufmerksamkeit*, wenn manche noch nie angefragt wurden, und nennt eine Anzahl, wenn eine abgelehnt wurde — dann klappt er selbst auf. Tippe auf die Zeile, um sie jederzeit ein- oder auszuklappen:

| Zustand | Was das Tippen auf die Zeile bewirkt |
|---|---|
| **Erlaubt** | Öffnet die Systemseite, damit du sie prüfen oder widerrufen kannst |
| **Noch nicht gefragt** | Fordert sie an |
| **Abgelehnt — zum Erlauben tippen** | Erklärt, wofür die Berechtigung ist, und fragt dann erneut, wenn du zustimmst |
| **Gesperrt — zum Öffnen der Systemeinstellungen tippen** | Android zeigt seinen Dialog nicht mehr an, daher öffnet dies die Seite, auf der du sie wieder einschaltest |
| **Auf dieser Android-Version nicht erforderlich** | Nichts — die Berechtigung existiert auf deinem Gerät nicht |
| **Nur ungefähr** | Erscheint in der Standortzeile, wenn das Teilen der Position eingeschaltet ist und Android nur einen ungefähren Standort erteilt. Das Teilen braucht den genauen Standort |

Das ist vor allem bei Benachrichtigungen wichtig. Wenn du sie bei der Einrichtung abgelehnt hast, führt diese Zeile zurück: Android zeigt den Dialog nicht mehr, sobald du fest abgelehnt hast (eine zweite Ablehnung). Dann wechselt diese Zeile zu **Gesperrt** und schickt dich auf die Systemeinstellungen. Der Benachrichtigungsdialog existiert nur unter Android 13 und neuer — auf älteren Versionen sind Benachrichtigungen standardmäßig an und werden in den Android-Einstellungen verwaltet.

## Nach der Einrichtung

Nachdem du die Berechtigungen erteilt hast, öffnet die App die Hauptoberfläche. Deine erste Aktion sollte eine Verbindung zu einem Mesh-Knoten sein — eine ausführliche Anleitung findest du unter [Verbindungen](connections). Ein Knoten ohne LoRa-Region öffnet beim ersten Verbinden eine geführte Einrichtung — siehe [Nach deiner ersten Verbindung](connections#nach-deiner-ersten-verbindung).

> 💡 **Tipp:** Hast du bei der Einrichtung Berechtigungen übersprungen, öffne im Bereich **Berechtigungen** unter **Einstellungen** der App. Dort ist jede Laufzeitberechtigung mit ihrem aktuellen Zustand und einem Weg zurück aufgeführt — auch die Benachrichtigungen, nach denen das System nicht von selbst ein zweites Mal fragt.

Funktionen fragen auch im Kontext nach. Auf dem Reiter **Verbinden** erklärt eine Karte über der Geräteliste, wofür die Bluetooth-Berechtigung gedacht ist, und bietet **Berechtigung erteilen** an. Sobald Android nicht mehr fragt, wird daraus die Schaltfläche **Einstellungen öffnen**.

## Auf Google TV

> Die TV-Version veröffentlichen wir vorerst nicht.

Die App lässt sich auf Google TV installieren und funktioniert nur mit der Fernbedienung. Die Einrichtung endet nach dem Bluetooth-Schritt. Der Fokus wird als Ring angezeigt, und die Knoten- und Kontaktlisten öffnen sich auf ihrer ersten Zeile. **Zurück** aus dem Inhalt eines Bildschirms führt zum aktiven Reiter, und ein zweites **Zurück** geht zur Startseite. Auf der Karte startet **Auswahl** das Verschieben mit dem Steuerkreuz, ein erneutes **Auswahl** zoomt hinein, langes Halten zoomt heraus, und **Zurück** verlässt sie. Unter **Kanäle** hat jeder Kanal daneben **Nach oben**, **Nach unten** und **Löschen**.

Neu bei Mesh-Netzwerken? Der [Einstieg in die Anleitung](https://meshtastic.org/docs/getting-started) auf meshtastic.org behandelt die Auswahl der Hardware, die erste Konfiguration des Knotens und dein erstes Mesh-Setup.

## Verwandte Themen

- [Verbindungen](connections) — deinen ersten Knoten koppeln
- [Nachrichten & Kanäle](messages-and-channels) — deine erste Nachricht senden
- [Knoten](nodes) — sehen, wer sonst in deinem Mesh ist
- [Karte & Wegpunkte](map-and-waypoints) — Knotenpositionen ansehen
- [Einstellungen — Funkgerät & Benutzer](settings-radio-user) — deinen Knoten und dein Benutzerprofil konfigurieren
