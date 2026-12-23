---
title: Die App übersetzen
parent: Benutzerhandbuch
nav_order: 17
last_updated: 2026-10-21
description: Wie die App und ihre Dokumentation über Crowdin übersetzt werden und welche Richtlinien für Übersetzungsbeiträge gelten.
aliases:
  - translate
  - crowdin
  - localization
---

# Die App übersetzen

Die App und ihre In-App-Dokumentation werden auf Crowdin übersetzt. Diese Seite zeigt, wie du mitmachen kannst. Die App nutzt [Crowdin](https://crowdin.com/), um Community-Übersetzungen für die Benutzeroberfläche und die In-App-Dokumentation zu verwalten.

## Was übersetzt wird

| Ressource | Quellort | Hinweise |
|---|---|---|
| Oberflächentexte | `core/resources/composeResources/values/strings.xml` | Schaltflächen, Beschriftungen, Meldungen und alle für Nutzer sichtbaren Texte |
| Namen der Einstellungen | `core/resources/composeResources/values/schema_strings.xml` | Namen und Beschreibungen der Einstellungen des Knotens, aus den Mesh-Protobufs erzeugt |
| Seiten des Benutzerhandbuchs | `docs/en/user/*.md` | In-App-Dokumentation, angezeigt unter Hilfe & Dokumentation |
| Fastlane-Metadaten | `fastlane/metadata/android/en-US/` | Titel, Beschreibung und Änderungsprotokolle im Google-Play-Eintrag |

> ℹ️ **Hinweis:** Die Seiten des Entwicklerhandbuchs gibt es nur auf Englisch. Code-orientierte Dokumentation für Mitwirkende wird nicht übersetzt.

## So machst du mit

1. **Besuche das Crowdin-Projekt.** Öffne das [Crowdin-Projekt der ursprünglichen App](https://crowdin.com/project/meshtastic-android) und melde dich an oder erstelle ein kostenloses Konto.
2. **Wähle deine Sprache.** Wähle eine vorhandene Sprache oder beantrage eine neue, indem du im Originalprojekt auf [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) ein Issue eröffnest. Die Übersetzungen laufen im Projekt der ursprünglichen App. Für Themen, die MT_SW selbst betreffen, melde sie uns über Einstellungen → Fehler oder Idee melden.
3. **Übersetze die Texte.** Crowdin zeigt dir links den englischen Originaltext und rechts deine Übersetzung. Übersetze jeden Text und speichere ihn.
4. **Schau dir den Kontext an.** Viele Texte haben Screenshots oder Kommentare zum Kontext. Prüfe sie, um zu verstehen, wo der Text in der App erscheint. Ein geplanter Auftrag holt die Übersetzungen von Crowdin und eröffnet einen Pull Request. Sie kommen in eine Version, sobald ein Betreuer den Pull Request zusammenführt und ein neuer Build veröffentlicht wird.

> 💡 **Tipp:** Halte die Übersetzungen kurz. Oberflächentexte stehen oft auf Schaltflächen, Chips oder in schmalen Spalten. Ist eine Übersetzung deutlich länger als das englische Original, kürze sie, wenn die Bedeutung dabei klar bleibt.

## Eine neue Sprache hinzufügen

Wenn deine Sprache auf Crowdin nicht aufgeführt ist:

1. Eröffne im Originalprojekt auf [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) ein Issue und bitte um die neue Sprache.
2. Ein Betreuer fügt die Sprache dem Crowdin-Projekt hinzu.
3. Danach kannst du mit dem Übersetzen beginnen. Die App bietet jede Sprache an, für die ein Textordner existiert, daher fügt die erste Synchronisierung, die deine Sprache enthält, sie der App hinzu.

## Wie die Übersetzungen organisiert sind

Die Android-App verwendet für alle für Nutzer sichtbaren Texte **Compose-Multiplatform-Ressourcen**:

```text
core/resources/composeResources/
├── values/              ← Englisch (Standard)
│   └── strings.xml
├── values-de/           ← Deutsch
│   └── strings.xml
├── values-fr/           ← Französisch
│   └── strings.xml
└── ...
```

Die In-App-Dokumentation folgt einem ähnlichen Muster unter `docs/`:

```text
docs/
├── en/user/             ← Englisches Original (Standard)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← Französisch
│   ├── onboarding.md
│   └── ...
├── de/user/             ← Deutsch
│   └── ...
└── ...
```

App-Texte und Dokumentationsseiten verwenden dieselben Sprachkürzel, daher enthalten `values-de` und `docs/de` dieselbe Sprache. Meist ist es nur der Sprachcode, der alle Regionen dieser Sprache abdeckt. Einige nennen zusätzlich eine Region oder Schrift, wo die Sprache das braucht: `pt-rBR` (Portugiesisch, Brasilien), `zh-rTW` (Chinesisch, traditionell; einfaches `zh` ist vereinfacht) und `b+sr+Latn` für Serbisch in lateinischer Schrift, während einfaches `sr` kyrillisch ist. Die lateinischen serbischen Texte der App sind vorerst zurückgestellt; ihre Dokumentationsseiten werden wie üblich übersetzt. Norwegisches Bokmål ist `nb`.

Die App folgt der Sprache deines Telefons, außer du wählst unter **Sprache** in den Einstellungen der App eine andere.

Eine Seite, die von Crowdin stammt, ist unter ihrem Titel in der App mit **Von der Community übersetzt** gekennzeichnet. Hat eine Seite keine Crowdin-Übersetzung für deine Sprache, übersetzt der Android-Build der Google-Variante den englischen Originaltext automatisch im Moment des Aufrufs und kennzeichnet ihn mit **Automatisch übersetzt**. Die FOSS- und Desktop-Builds zeigen die englische Seite. Sobald deine Crowdin-Übersetzung vorliegt, ersetzt sie die maschinelle Übersetzung.

## Richtlinien für Übersetzungen

- **Nicht übersetzen:** Fachbegriffe wie „LoRa“, „MQTT“, „BLE“, „TAK“, „SNR“ oder „RSSI“ bleiben, weil sie überall gleich verwendet werden.
- **Platzhalter unverändert lassen.** Texte wie `%1$s` oder `%d` werden zur Laufzeit ausgefüllt. Entferne oder vertausche sie nicht, außer die Grammatik deiner Sprache verlangt es.
- **Ton beibehalten.** Die App spricht freundlich und direkt. Vermeide übertrieben förmliche Sprache.
- **Nach Möglichkeit testen.** Stelle die Sprache deines Telefons um und öffne die App, um zu sehen, wie die Übersetzungen im Zusammenhang wirken.

## Fragen?

Wenn du Fragen zum Kontext eines bestimmten Textes hast oder Hilfe beim Einstieg brauchst, eröffne eine Diskussion in den [GitHub Discussions des ursprünglichen Projekts](https://github.com/orgs/meshtastic/discussions).

Danke, dass du hilfst, die Reichweite von MT_SW zu vergrößern.

## Verwandte Themen

- [Einheiten & Gebietsschema](units-and-locale): wie die App Zahlen-, Datums- und Einheitenformate für deine Region wählt
- [Hilfe & Dokumentation](help-and-docs): der In-App-Dokumentationsbrowser, in dem diese Seiten veröffentlicht werden
- [Erste Schritte](onboarding): wo neue Nutzer den übersetzten Texten zum ersten Mal begegnen
