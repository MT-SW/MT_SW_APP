---
title: Debug-Protokolle
parent: Benutzerhandbuch
nav_order: 22
last_updated: 2026-12-27
description: Die eigenen Debug-Protokolle der App in der App ansehen und exportieren und einen Mitschnitt an einen Fehlerbericht anhängen, um Fehler zu finden — ganz ohne adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Debug-Protokolle

Wenn etwas nicht richtig funktioniert, sind die Debug-Protokolle der App das Nützlichste, was du einem Fehlerbericht beilegen kannst. MT_SW kann sie **direkt in der App für dich mitschneiden** — du brauchst kein `adb` und keine Desktop-Werkzeuge, um sie zu sammeln.

Öffne das **Debug-Panel** unter **Einstellungen → Erweitert → Debug-Panel**.

Wenn du ein Problem meldest, exportiere deine Protokolle (siehe [Exportieren](#exportieren)) und hänge die `.txt`-Datei an deinen Bericht an: MT_SW-Fehler meldest du über **Einstellungen → Fehler oder Idee melden** (unser Discord, Gruppen und das Mesh). Nur wenn der Fehler auch in der Originalapp auftritt, kannst du ihn im [Problem-Tracker von Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues) melden. Ein Mitschnitt, der den Moment des Problems abdeckt, macht aus „es funktioniert nicht" etwas, dem ein Entwickler tatsächlich nachgehen kann.

## Die drei Reiter

Das Debug-Panel hat vier Reiter (**Gerätelogs** ist eine Ergänzung von MT_SW):

- **Pakete** — der dekodierte Mesh-Verkehr, den dein Knoten gesendet und empfangen hat (Nachrichten auf Protokollebene). Nützlich, um Verhalten bei Mesh und Routing zu diagnostizieren.
- **App-Logs** — das eigene Diagnoseprotokoll der App (Android-*Logcat*), einschließlich Warnungen, Fehlern und Stack-Traces der App selbst. Das braucht ein Fehlerbericht meist.
- **Gerätelogs** — Live-Protokolle, die das Funkgerät selbst sendet (dasselbe wie an seinem seriellen Anschluss), mit Suche, Stufenfarben und Export. Aktiviere zuerst „Debug-Logs" in den Sicherheitseinstellungen des Geräts. Über Bluetooth funktioniert es mit jeder Firmware; über WLAN und USB nur mit MT_SW-Firmware.
- **Spiegel** — eine Live-Ansicht des Bildschirms des verbundenen Knotens mit Fernsteuerung; siehe [Spiegel](#spiegel).

Die Reiter **Pakete** und **App-Logs** haben jeweils eine eigene **Export**-Schaltfläche und erzeugen eine eigene Datei, du kannst also wählen, was relevant ist — oder beides.

## Pakete ansehen

Der Reiter **Pakete** listet jedes protokollierte Paket auf; tippe auf eines, um es aufzuklappen, einschließlich seiner dekodierten Nutzdaten, falls vorhanden. Unter seinem Typ zeigt ein Eintrag, wie das Funkgerät verbunden war (**Bluetooth**, **Network**, **Serial** oder **Demo Mode**) und wann diese Verbindung begann, und bei einem Paket, das das Funkgerät empfangen hat, bevor die App verbunden war, **Vom Funkgerät erneut gesendet**. Einträge, die von einer Version vor 2.8.7 protokolliert wurden, zeigen diese Angaben nicht.

- **Suche** — tippe in **In Protokollen suchen…**, um Treffer hervorzuheben, und blättere mit den Pfeilen zwischen ihnen.
- **Filter** — füge eigene Textfilter hinzu oder wähle unter **Voreinstellungsfilter**: deine eigene Knoten-ID, die Broadcast-Adresse `!ffffffff`, `decoded`, das heutige Datum und jeden Portnamen. Der Schalter für die Übereinstimmung wechselt zwischen „einer der Filter" und „alle Filter".
- **Einstellungen** — das Zahnradsymbol zeigt **Paketprotokoll**: von einer Stunde bis zu einem Jahr, **Immer behalten** oder **Nicht speichern**, was nach deiner Bestätigung die gespeicherten Pakete aller Funkgeräte löscht und keine neuen speichert. Wenn du wieder einen Zeitraum wählst, wird das Protokoll wieder eingeschaltet. Knotendiagramme, Positionsspuren und Traceroutes werden aus diesem Protokoll erstellt.
- **Protokolle löschen** — das Löschsymbol entfernt nach deiner Bestätigung die gespeicherten Pakete aller Funkgeräte. Neue Pakete werden weiterhin gespeichert.

In den Apps für Android und Desktop hat jedes Funkgerät sein eigenes Paketprotokoll. **Protokolle löschen** und **Nicht speichern** leeren alle. Ein kürzerer Zeitraum gilt sofort für das gerade verwendete Funkgerät und für das Protokoll eines anderen Funkgeräts innerhalb von etwa einer Stunde nach dem Wechsel dorthin.

## App-Logs ansehen

Der Reiter **App-Logs** zeigt die neuesten Protokollzeilen nur von **dieser App** — nie von anderen Apps auf deinem Telefon.

- **Suche** — tippe ins Suchfeld, um auf passende Zeilen zu filtern.
- **Stufenfilter** — die Chips **V / D / I / W / E** schalten Verbose-, Debug-, Info-, Warn- und Error-Zeilen ein und aus. Tippe auf eine Stufe, um sie auszublenden; tippe erneut, um sie wieder einzublenden. Fatal-Zeilen werden immer angezeigt.
- **Aktualisieren** — das Aktualisierungssymbol liest die neuesten Protokolle erneut ein.

Fehler- und Warnzeilen sind eingefärbt, damit Probleme auffallen.

## Spiegel

Der Reiter **Spiegel** zeigt den Bildschirm des verbundenen Knotens. Ohne Verbindung steht dort **Nicht mit einem Gerät verbunden.**, und **Bildschirmspiegelung braucht neuere Firmware**, wenn der Knoten kein Display meldet; das Steuerkreuz sendet dann trotzdem Tasten.

- **Spiegel aus / Spiegelt** — der Schalter streamt den Bildschirm laufend, und **Aktualisieren** holt ein einzelnes Bild. Bei einem E-Ink-Display ist **Aktualisieren** besser, weil sich der Bildschirm nur langsam aufbaut.
- **Steuerkreuz** — Pfeiltasten, **OK** und **Zurück** drücken die Tasten des Knotens.
- **Tastatur** — der Chip **Tastatur** nimmt Tastendrücke auf: Pfeile navigieren, Enter ist OK, Esc ist Zurück, und getippter Text erreicht den Knoten. Auf einem Knoten ohne Touchpanel schaltet ein Tipp auf das gespiegelte Bild ihn ebenfalls um. Auf einem Knoten mit Touch sendet ein Tippen oder langes Drücken auf das Bild einen Touch, und eine Wischbewegung sendet eine Richtung.

Die Spiegelung stoppt, sobald du den Reiter verlässt, und die Bedienelemente sind auf einem verwalteten Knoten deaktiviert.

Spiegelung braucht Firmware neuer als 2.8.2 auf einem Knoten mit BaseUI. InkHUD-Knoten lassen sich nicht spiegeln, und Meshtastic-UI-(MUI)-Knoten nur mit einer Firmware, die mit MUI-Spiegelung gebaut wurde — was keine Veröffentlichung aktiviert — und nur auf Boards, die auch BaseUI ausführen können. Ein MUI-Knoten streamt zu jeweils einer Verbindung; eine zweite App bekommt kein Bild, bis die erste aufhört.

## Exportieren

Tippe auf das **Download**-Symbol, um die aktuellen Protokolle in einer Datei zu speichern. Die App zeigt zuerst eine Warnung, was die Datei enthält — bestätige sie und wähle dann über den Systemdateiauswahl-Dialog, wohin die Datei soll. Die Datei trägt einen Zeitstempel im Namen (zum Beispiel `meshtastic_logcat_20260701_143312.txt`), damit sich wiederholte Exporte nie überschreiben. Dieselbe Warnung gilt für den Export im Reiter **Pakete**. Nach der Warnung fragt die App nach dem Format: Text oder JSON (dieselben Daten, ohne Schlüssel und Passwörter, in strukturierter Form) — für die Paketprotokolle, die Gerätelogs und das Logcat.

Ein großes Paketprotokoll braucht eine Weile zum Speichern. Bricht ein Export der **Pakete** auf halbem Weg ab, endet die Datei mit **Export vorzeitig beendet: ältere Einträge fehlen**. Exportiere erneut, um das ganze Protokoll zu erhalten.

Hänge diese Datei an deinen Bericht an (siehe oben, wohin er geht).

> 🔒 **Datenschutz:** Exporte **schwärzen** automatisch private Schlüssel, Admin-Schlüssel, Sitzungs-Passkeys und Kanal-PSKs und unterdrücken rohe Paket-Bytes. Alles andere bleibt erhalten — die Datei kann deinen Nachrichtentext, genaue Standorte und Knotendetails enthalten. Lies sie durch, bevor du sie öffentlich teilst, und teile sie nur privat, wenn du Zweifel hast.

## Desktop

Die Desktop-App hat kein Systemlogcat, daher zeigt der Reiter **App-Logs** stattdessen die eigene erfasste Protokollausgabe der App. Suche, Filter und Export funktionieren genauso. Veröffentlichungs-Builds erfassen Info-, Warn- und Fehlerzeilen; Verbose- und Debug-Zeilen erscheinen nur in Entwicklungs-Builds.

## Verwandte Themen

- [Hilfe & Dokumentation in der App](help-and-docs) — diese Dokumentation offline in der App lesen
- [Verbindungen](connections) — falls das Problem schon beim Verbinden mit deinem Knoten auftritt
