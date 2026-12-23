---
title: Benachrichtigungen
parent: Benutzerhandbuch
nav_order: 18
last_updated: 2026-12-22
description: Wofür jede MT_SW-Benachrichtigung da ist, wie du eine Art stummschaltest, ohne die anderen zu beeinflussen, und was du über eine Nachrichtenbenachrichtigung oder eine Smartwatch tun kannst.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Benachrichtigungen

MT_SW zeigt eine Benachrichtigung an, wenn im Mesh etwas deine Aufmerksamkeit braucht, während die App nicht sichtbar ist: eine Nachricht, ein neuer Knoten, ein niedriger Akkustand oder ein Hinweis von deinem Knoten. Jede Art ist eine eigene Android-Benachrichtigungskategorie, sodass du eine stummschalten und die übrigen behalten kannst.

## Benachrichtigungskategorien

Um die Kategorien zu sehen, tippe unter **Einstellungen** im Bereich **Informationen** auf **App-Benachrichtigungen**. Es öffnet sich die Android-Benachrichtigungseinstellung für MT_SW, in der die Kategorien in drei Gruppen stehen.

Auf iPhone/iPad heißt diese Zeile **Benachrichtigungen (in den iPhone-Einstellungen)** und öffnet die App-Seite in den iPhone-Einstellungen. Dort findest du die systemweiten Benachrichtigungseinstellungen (Ton, Banner, Abzeichen, Sperrbildschirm) und die Schalter, welche Ereignisse eine Benachrichtigung anzeigen: Direktnachricht, neue Knoten, niedriger Akkustand, Reaktionen, Wegpunkte und der Ton, während die App geöffnet ist. Eine Änderung in den iPhone-Einstellungen wirkt sofort, und Änderungen, die die App selbst vornimmt (zum Beispiel das automatische Ausschalten der Benachrichtigungen für neue Knoten bei einer Veranstaltung), werden dort angezeigt.

| Gruppe | Kategorie | Wird angezeigt für | Antippen öffnet |
|---|---|---|---|
| Nachrichten | Benachrichtigungen für Direktnachrichten | Eine Nachricht, die direkt an dich gesendet wurde | Die Unterhaltung |
| Nachrichten | Benachrichtigungen für Rundnachrichten | Eine Nachricht in einem deiner Kanäle | Den Kanal |
| Nachrichten | Reaktionsbenachrichtigungen | Eine Emoji-Reaktion auf eine Nachricht in einer deiner Unterhaltungen | Die Unterhaltung |
| Nachrichten | Wegpunktbenachrichtigungen | Ein im Mesh geteilter Wegpunkt oder das Überschreiten einer Geofence-Grenze | Den Wegpunkt auf der Karte |
| Nachrichten | Warnbenachrichtigungen | Eine kritische Warnung von einem Knoten | Die Unterhaltung |
| Mesh | Benachrichtigungen für neue Knoten | Ein Knoten, der zum ersten Mal gehört wird | Die Details des Knotens oder die Knotenliste, wenn mehrere neu sind |
| Mesh | Knoten-Watchdog | Ein Knoten, der länger still ist als im Watchdog für ihn eingestellt | Die Details des Knotens |
| Mesh | Benachrichtigungen für Mesh-Einladungen | Eine Einladung, einem nahen Mesh beizutreten | Lokale Mesh-Erkennung |
| Mesh | Benachrichtigungen für niedrigen Akkustand (Favoriten-Knoten) | Der Akku eines Favoriten-Knotens wird schwach | Die Details des Knotens |
| Gerät | Dienstbenachrichtigungen | Die Verbindung zu deinem Knoten, während die App im Hintergrund läuft | Die App |
| Gerät | Benachrichtigungen für niedrigen Akkustand | Der Akku deines Knotens wird schwach | Die Details des Knotens |
| Gerät | Funkbenachrichtigungen | Hinweise von deinem Knoten, etwa Anfragen zur Schlüsselprüfung und Sicherheitswarnungen | Die App |
| Gerät | Update- und Verbindungsbenachrichtigungen | Ein Firmware-Update für deinen Knoten oder ein Problem beim Wiederverbinden | Firmware-Update oder Verbindungen |

Standardmäßig erscheinen Direktnachrichten, Warnungen und Hinweise von deinem Knoten als Bildschirmmeldung, Mesh-Einladungen und die Dienstbenachrichtigung kommen ohne Ton, und die übrigen geben einen Ton aus. Android behält, was du an einer Kategorie änderst, und die App kann es nicht zurücksetzen.

Warnbenachrichtigungen spielen einen Alarmton. Damit sie auch den Nicht-stören-Modus durchbrechen, öffne die Kategorie und erlaube, den Nicht-stören-Modus zu überschreiben. Diesen Schritt bietet [Erste Schritte](onboarding#berechtigung-für-kritische-warnungen) bei der Einrichtung an.

Benachrichtigungen für neue Knoten teilen sich eine Benachrichtigung, die sie zählt und die neuesten fünf auflistet. Sie alarmiert höchstens alle 15 Minuten und aktualisiert sich dazwischen ohne Ton.

Die Dienstbenachrichtigung bleibt im Benachrichtigungsbereich, solange MT_SW im Hintergrund mit deinem Knoten verbunden ist. Sie zeigt den Verbindungsstatus und außerdem den Fortschritt, während ein Firmware-Update oder ein Preset-Scan läuft. Unter Android 16 und neuer kannst du sie in eine [adaptive Benachrichtigung](connections#adaptive-benachrichtigungen) umwandeln, die dein Mesh oder einen einzelnen Knoten in der Statusleiste zeigt.

Auf einem Fernseher trennt die App die Verbindung zu deinem Knoten, sobald du sie verlässt, nachdem ein Firmware-Update oder Preset-Scan abgeschlossen ist, und verbindet sich wieder, wenn du sie erneut öffnest.

> ℹ️ **Hinweis:** Die Desktop-App hat keine Benachrichtigungskategorien. Sie schaltet Benachrichtigungen stattdessen über ihre eigenen Einstellungen, beschrieben unter [Benachrichtigungseinstellungen](desktop#benachrichtigungseinstellungen).

## Wann dich eine Nachricht benachrichtigt

Eine Benachrichtigung fasst die letzten Nachrichten jeder Unterhaltung zusammen. Ob eine neue Nachricht hinzukommt, hängt davon ab, wo du gerade bist:

- **Du liest diese Unterhaltung:** Es wird nichts angezeigt, da die Nachricht schon auf dem Bildschirm steht.
- **In der App, auf einem anderen Bildschirm:** Die Benachrichtigung wird ohne Ton aktualisiert.
- **Überall sonst:** Die Benachrichtigung wird aktualisiert und meldet sich so, wie ihre Kategorie eingestellt ist.

Eine Unterhaltung oder einen Kanal stummzuschalten beendet deren Benachrichtigungen, außer bei einer Nachricht, die dich erwähnt. Einen Knoten stummzuschalten beendet seine Benachrichtigungen auch dann, wenn er dich erwähnt. Wie du stummschaltest, steht unter [Nachrichten & Kanäle](messages-and-channels). Eine kritische Warnung meldet sich auch, wenn du deren Unterhaltung liest; nur Stummschalten bringt sie zum Schweigen. Ein Kanal, der am Funkgerät stummgeschaltet ist, ist auch auf dem Telefon stumm, außer bei einer kritischen Warnung oder einer Nachricht, die dich erwähnt.

## Aus einer Benachrichtigung heraus handeln

Eine Nachrichtenbenachrichtigung hat drei Aktionen:

- **Antworten** sendet eine Nachricht an diese Unterhaltung, ohne die App zu öffnen. Die Benachrichtigung zeigt danach deine Antwort an.
- **Als gelesen markieren** setzt den Zähler ungelesener Nachrichten der Unterhaltung zurück und schließt die Benachrichtigung.
- **👍** reagiert auf die neueste Nachricht mit einem Daumen nach oben.

Unter Android 11 und neuer kann sich eine Nachrichtenbenachrichtigung auch als schwebende **Blase** öffnen, beschrieben unter [Unterhaltungsblasen](messages-and-channels#unterhaltungsblasen).

## Auf der Smartwatch

Eine mit deinem Telefon gekoppelte Wear-OS-Smartwatch zeigt jede MT_SW-Benachrichtigung außer der Dienstbenachrichtigung an, die Android auf dem Telefon belässt, weil sie nie verschwindet. Eine Nachrichtenbenachrichtigung behält ihre Aktionen auf der Uhr, und **Antworten** kann dort vorgeschlagene Antworten anbieten. Die eigenen Benachrichtigungseinstellungen der Uhr entscheiden, ob MT_SW auf ihr überhaupt erscheint.

## Testbenachrichtigungen

In den Einstellungen (Desktop und Telefon) gibt es drei Testschaltflächen: „Alarm testen (SOS)“, „Hinweis vom Funkgerät testen“ und „Testbenachrichtigung für neuen Knoten“. Sie zeigen sofort, wie diese Benachrichtigungen aussehen und ob sie überhaupt ankommen, ohne auf ein echtes Ereignis zu warten. Eine Art, die in den Einstellungen ausgeschaltet ist, kommt auch als Test nicht an. Der Watchdog-Test für Knoten steht in den Knotendetails.

## Verwandte Themen

- [Nachrichten & Kanäle](messages-and-channels) — Unterhaltungen und Knoten stummschalten, Blasen und Nachrichtenstatus
- [Erste Schritte](onboarding) — die Schritte zu Benachrichtigungen und kritischen Warnungen bei der Einrichtung
- [Firmware-Aktualisierungen](firmware) — der Bildschirm, den eine Update-Benachrichtigung öffnet
- [Lokale Mesh-Erkennung](discovery) — was eine Mesh-Einladung anbietet
