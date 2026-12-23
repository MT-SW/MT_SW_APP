---
title: App-Funktionen
parent: Benutzerhandbuch
nav_order: 19
last_updated: 2026-10-21
description: Mesh-Funktionen für das Android-System und KI-Assistenten auf dem Gerät wie Gemini freigeben, damit sie Mesh-Abläufe ausführen können, ohne dass die App geöffnet werden muss.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# App-Funktionen

App-Funktionen stellen MT_SW-Funktionen über die Android App Functions API für das Android-System und für KI-Assistenten auf dem Gerät (etwa Gemini) bereit. Wenn sie aktiviert sind, kann ein Assistent Mesh-Abläufe für dich finden und auslösen, zum Beispiel eine Nachricht senden oder deinen Mesh-Status prüfen, ohne dass du die App öffnen musst. App-Funktionen gibt es **nur in den Android-Builds der Google-Variante**.

> ℹ️ **Hinweis:** Das ist getrennt vom App-internen Assistenten **Chirpy**. Mit App-Funktionen kann der *systemweite* KI-Assistent in deinem Mesh handeln; Chirpy ist ein Gesprächsassistent in der MT_SW-App selbst.

## App-Funktionen aktivieren

Die App-Funktionen verwaltest du unter **Einstellungen → System-KI**. Der Bildschirm enthält:

- Einen **Hauptschalter** mit der Bezeichnung **„KI-Zugriff erlauben“** und dem Untertitel *„Systemweite KI-Assistenten (z. B. Gemini) Mesh-Funktionen finden und nutzen lassen“*. Ist er aus, werden dem System keine Funktionen bereitgestellt.
- Einen **einzelnen Schalter für jede Funktion**, damit du nur die Fähigkeiten freigibst, die du möchtest.

> ⚠️ **Wichtig:** App-Funktionen sind ab Werk eingeschaltet. Auf einem Google-Build sind der Hauptschalter und jede einzelne Funktion, **Nachricht senden** eingeschlossen, von Anfang an aktiv. Ein Assistent kann also deine Mesh-Daten lesen und Nachrichten an dein Mesh senden, bis du **KI-Zugriff erlauben** ausschaltest.

Die Funktionen sind in einen Bereich **Schreibfunktionen** (Funktionen, die etwas ändern oder Daten an dein Mesh senden) und einen Bereich **Lesefunktionen** (Funktionen, die nur Informationen zurückgeben) gegliedert.

![App-Funktionen-Bildschirm mit Hauptschalter und Schaltern für einzelne Funktionen](../../assets/screenshots/app-functions_settings.png)

Der Screenshot zeigt **Nachricht senden** und **Letzte Nachrichten abrufen** ausgeschaltet, um die Steuerung einzelner Funktionen zu veranschaulichen; bei einer frischen Installation sind alle Schalter eingeschaltet.

### Schreibfunktionen

| Funktion | Was sie tut |
|----------|--------------|
| **Nachricht senden** | Sendet eine Textnachricht an einen Kontakt (Direktnachricht) oder an einen Kanal. Text über 228 Byte wird abgelehnt, und es werden höchstens fünf Nachrichten pro Minute gesendet. Halte vom Assistenten verfasste Nachrichten deshalb kurz. |

### Lesefunktionen

| Funktion | Was sie zurückgibt |
|----------|-----------------|
| **Mesh-Status abrufen** | Ob du mit einem Knoten verbunden bist und wie viele Knoten online sind. |
| **Knotenliste abrufen** | Die Liste der Knoten in deinem Mesh. |
| **Kanalinformationen abrufen** | Informationen zu deinen Kanälen. |
| **Gerätestatus abrufen** | Den Status deines verbundenen Knotens. |
| **Knotendetails abrufen** | Ausführliche Informationen zu einem bestimmten Knoten. |
| **Mesh-Messwerte abrufen** | Telemetrie- und Messdaten aus deinem Mesh. |
| **Letzte Nachrichten abrufen** | Aktuelle Nachrichten aus deinen Unterhaltungen. |
| **Zusammenfassung ungelesener Nachrichten abrufen** | Eine Zusammenfassung ungelesener Nachrichten. |

## Datenschutz

> 🔒 **Datenschutz:** Mit der Funktion **Nachricht senden** kann ein Assistent in deinem Auftrag Nachrichten an dein Mesh senden, und die Lesefunktionen geben Knoten-, Nachrichten- und Messdaten an ihn weiter. Da alle Funktionen von Anfang an aktiv sind, musst du hier ausschalten, was du nicht willst, statt einzuschalten, was du willst. Jede Funktion hat ihren eigenen Schalter, und **KI-Zugriff erlauben** schaltet alle auf einmal aus.

## Verwandte Themen

- [Nachrichten & Kanäle](messages-and-channels) — Nachrichten direkt in der App senden
- [Knoten](nodes) — die Knotenliste, aus der die Lesefunktionen schöpfen
- [Knotenmesswerte](node-metrics) — die Telemetrie hinter Mesh-Messwerte abrufen
