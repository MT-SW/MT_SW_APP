---
title: TAK-Integration
parent: Benutzerhandbuch
nav_order: 10
last_updated: 2026-11-15
description: Zusammenarbeit mit ATAK und WinTAK – CoT-Positionsfreigabe, TAK-Rollen und Plugin-Einrichtung.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-Integration

MT_SW bindet sich in das Ökosystem des Team Awareness Kit (TAK) ein. So können Mesh-Knoten mit TAK-Anwendungen wie ATAK und WinTAK zusammenarbeiten.

## Überblick

Das TAK-Modul ermöglicht es Mesh-Knoten,
- Positionsdaten im TAK-kompatiblen CoT-Format (Cursor on Target) zu teilen,
- als Teammitglieder auf TAK-Karten zu erscheinen,
- TAK-PLI-Nachrichten (Position Location Information) zu empfangen.

## Einrichtung

### Voraussetzungen

- ATAK (Android Team Awareness Kit), iTAK oder WinTAK ist installiert
- Die **Geräterolle** deines Knotens (Gerätekonfiguration) ist auf **TAK** oder **TAK Tracker** gesetzt.
  Nur so erscheint das TAK-Modul überhaupt in der Modulkonfiguration
- Auf dem Knoten läuft Firmware 2.8.0 oder neuer. Ältere Firmware nimmt eine TAK-Konfiguration zwar an, speichert sie aber nie.
  Deshalb blendet die App den TAK-Modul-Eintrag unten bei älteren Versionen aus, auch wenn die Rolle richtig gesetzt ist.
  Siehe [Firmware-Aktualisierungen](firmware)

> ⚠️ **Warnung:** Das **alte ATAK-Plugin** gehört nicht mehr zu diesem Weg und kann nicht funktionieren.
> Es hat über die plattformübergreifende AIDL-Schnittstelle gebrückt, die in App 2.8.0 entfernt wurde. Der Mesh-Dienst läuft jetzt nur noch innerhalb der App.
> Installiere es nicht.
> Die Zusammenarbeit läuft über den eigenen lokalen TAK-Server der App und den Mesh-zu-CoT-Konverter, beschrieben in den folgenden Abschnitten, mit dem originalen ATAK auf demselben Telefon oder WinTAK auf demselben Computer.

### Konfiguration

Öffne **Einstellungen → Modulkonfiguration → TAK (ATAK)**. Die Einstellungen des Moduls sind deine TAK-Identität.
Einen eigenen Schalter zum Einschalten gibt es hier nicht, denn die **Geräterolle** unter Gerätekonfiguration schaltet TAK ein.
Dein Knoten sendet diese Identität, und sie erscheint auf den TAK-Karten.

| Einstellung | Beschreibung | Standard |
|---------|-------------|---------|
| Rolle | Deine Einsatzrolle im Team: Teammitglied, Teamleiter, HQ, Scharfschütze, Sanitäter, Forward Observer, RTO oder K9 | Standard (Teammitglied) |
| Team | Deine Teamfarbe auf der TAK-Karte, eine der 14 Standard-TAK-Teamfarben wie Blau, Rot, Cyan oder Grün | Standard (Cyan) |

Dein TAK-Rufzeichen ist keine eigene Einstellung. Die Firmware verwendet den langen Namen deines Knotens.

Die Teamfarben sind die Standard-TAK-Teamfarben. Stimme dich deshalb mit deinem TAK-Team ab, damit alle die gleichen Teamzuordnungen verwenden.

### Lokaler TAK-Server

Die App kann außerdem einen **lokalen TAK-Server** betreiben. So kann sich ATAK auf **demselben Telefon**, WinTAK auf demselben Computer mit der Desktop-App oder ATAK/iTAK auf demselben iPhone oder iPad direkt verbinden, ohne einen entfernten TAK-Server. Der Server bindet sich nur an localhost (`127.0.0.1:8089`) und verwendet TLS mit gegenseitiger Zertifikatsauthentifizierung (mTLS). Deshalb ist er von anderen Geräten im Netzwerk nicht erreichbar.

Öffne **Einstellungen → Erweitert → TAK-Server**. Das sind App-Einstellungen, die auf diesem Telefon gespeichert werden. Deshalb stehen sie neben **Firmware-Aktualisierung** und **Debug-Panel** und nicht unter der TAK-Modulkonfiguration. Aus demselben Grund brauchen sie weder eine TAK-Rolle noch Firmware 2.8.0. Unter Android 17 und neuer fragt das Einschalten des Servers nach der Berechtigung für das lokale Netzwerk, die er zum Öffnen seines Sockets braucht. Wenn du sie einmal abgelehnt hast, wird vorher erklärt, warum sie nötig ist. Fragt Android nicht erneut nach, schaltet die App den Server wieder aus und bietet an, die App-Einstellungen zu öffnen:

![Einstellungen des lokalen TAK-Servers mit Schalter zum Einschalten und Exportoption](../../assets/screenshots/tak_server_enabled.png)

- **Lokalen TAK-Server aktivieren**: startet den mTLS-Server, der nur auf Loopback lauscht, auf Port **8089** für ATAK-Verbindungen vom selben Gerät. **Mesh-zu-CoT-Konverter**, **TAK-Mesh-Kanal**, **Exportieren** und **Zertifikate neu erzeugen** erscheinen nur, während er eingeschaltet ist.
- **Status**: steht unter dem Schalter. Mögliche Zustände sind *Aus*, *TAK-Server wird gestartet*, *Lauscht auf 127.0.0.1:8089 – wartet auf ATAK*, die Anzahl der lokalen Client-Verbindungen, *TAK-Server läuft nicht* oder *TAK-Server konnte nicht gestartet werden. Zum Wiederholen ausschalten und wieder einschalten.* Wird ein Client abgewiesen, weil sein Zertifikat nicht zu dieser Installation gehört, erscheint unter dem Status eine Warnung. Exportiere dann das Datenpaket erneut und importiere es in ATAK.
- **Mesh-zu-CoT-Konverter**:
  standardmäßig aus.
  Ist der Server aktiv, erzeugt dieser Schalter für jeden Knoten in deiner Knotendatenbank einen CoT-Kontakt.
  So erscheinen gewöhnliche Mesh-Knoten als Kontakte auf der ATAK-Karte.
  **Das hat die Sichtbarkeit der Knoten aus dem alten Plugin ersetzt.** Ohne ihn erscheinen nur Knoten mit TAK-Rolle.
  Läuft auf dem verbundenen Knoten eine Firmware älter als 2.8.0 und ist der Schalter an, zeigt ein Hinweis darunter, dass nur Standort- und Chatnachrichten nach ATAK übertragen werden.
- **TAK-Mesh-Kanal**: legt fest, auf welchem Mesh-Kanal der ausgehende TAK-Verkehr gesendet wird (Standard: der Hauptkanal, Index 0). Eingehenden TAK-Verkehr nimmt die App von jedem Kanal an. Die Einstellung entspricht der auf iOS und im alten ATAK-Plugin.
- **TAK-Datenpaket exportieren**: erzeugt ein `.zip`-Datenpaket, das ATAK importieren kann, um sich mit diesem Server zu verbinden. Das Teilen-Symbol in der oberen Leiste macht dasselbe. Die Zertifikate im Paket sind nur für diese Installation gültig.
- **Zertifikate neu erzeugen**: stellt nach deiner Bestätigung eine neue Server- und Client-Identität aus. Alle Pakete, die du vorher exportiert hast, funktionieren dann nicht mehr. Exportiere sie erneut und importiere sie in ATAK.
## TAK-Rollen

Knoten mit TAK-bezogenen Rollen verhalten sich anders als normale Clients:

| Rolle | Beschreibung |
|------|-------------|
| **TAK** | Für einen Knoten, der mit einem ATAK-Gerät gekoppelt ist. Schaltet viele routinemäßige Aussendungen ab, um dem CoT-Paketstrom den Vorrang zu geben. |
| **TAK Tracker** | Sendet TAK-PLI automatisch im Intervall der Positionseinstellungen und schaltet viele routinemäßige Aussendungen ab. Geeignet für unbeaufsichtigte Positionsbaken wie Fahrzeuge und Geräte. |

> 💡 **Tipp:** Verwende **TAK Tracker** für Geräte, die nur ihre Position melden müssen, etwa ein Knoten in einem Fahrzeug. Verwende **TAK** für Geräte, bei denen Nutzer aktiv an TAK-Einsätzen teilnehmen.

### CoT-Format (Cursor on Target)

TAK-Nachrichten verwenden das XML-Format Cursor on Target. Das ist ein militärischer Standard zum Teilen von Lagebildinformationen. MT_SW wandelt seine internen Protobuf-Nachrichten beim Übergang zu TAK-Systemen in das CoT-Format um. Eine manuelle Formatumwandlung ist daher nicht nötig.

## Drahtformat (V1 / V2)

MT_SW unterstützt zwei TAK-Drahtformate. Welches verwendet wird, wählt die App automatisch anhand der Firmware des verbundenen Knotens. Du musst nichts konfigurieren:

| Format | Kompatibilität | Funktionen |
|--------|--------------|----------|
| V1 (alt) | Firmware 2.7.x und älter | Einfache Protobuf-Kodierung auf Port 72. Unterstützt nur Positionsfreigabe (PLI) und Chat (GeoChat). Formen, Markierungen, Routen und andere typisierte CoT-Ereignisse werden verworfen |
| V2 (aktuell) | Firmware 2.8.0+ | Kompakte, mit zstd komprimierte Kodierung auf Port 78. Ergänzt zu allem aus V1 die CoT-Typen für Formen, Markierungen, Routen, Luftfahrzeuge, Casevac, Notfälle und Aufgaben |

Ein Knoten leitet alte V1-Pakete von älteren Knoten auch dann weiter, wenn er selbst V2 nutzt. So funktionieren Meshes mit gemischten Firmware-Versionen weiterhin.

## Nutzung mit ATAK

Nach der Einrichtung gilt:
- Mesh-Knoten erscheinen als Markierungen mit Rufzeichen auf der ATAK-Karte
- Chatnachrichten können zwischen Mesh- und TAK-Netzen weitergeleitet werden
- Positionsaktualisierungen fließen in beide Richtungen zwischen MT_SW und TAK
- TAK-Tracker-Knoten senden PLI automatisch. Ihre Positionen erscheinen auf den ATAK-Karten ohne jede Konfiguration auf der ATAK-Seite
- Unter Android werden Routen, die aus dem Mesh empfangen werden, außerdem als Datenpaket (`.zip`) im Ordner **Downloads** gespeichert. Importiere es in ATAK, um die Route hinzuzufügen. Eine Route, die der Absender kürzen musste, wird mit „(incomplete)“ im Namen gespeichert, und eine Route mit einem Wegpunkt außerhalb gültiger Koordinaten oder mit mehr als 64 Wegpunkten wird nicht gespeichert. Eine Aktualisierung derselben Route überschreibt ihre Datei, statt eine Kopie anzulegen. Nach einer Neuinstallation der App speichert die erste Aktualisierung einer Route eine umbenannte Kopie, spätere Aktualisierungen überschreiben diese. Unter Android 9 und älter landet die Datei stattdessen im eigenen Ordner der App unter `Android/data`. Die Desktop-App speichert keine Routendateien

> ℹ️ **Hinweis:** Die TAK-Integration braucht bestimmte Knotenrollen. Gewöhnliche Client-Knoten nehmen nicht automatisch an TAK-Einsätzen teil. Mit aktiviertem **Mesh-zu-CoT-Konverter** erscheinen sie aber trotzdem als Kontakte auf der ATAK-Karte.

## Fehlerbehebung

| Problem | Ursache | Lösung |
|---------|---------|----------|
| Knoten erscheint nicht auf der ATAK-Karte | Falsche Geräterolle oder Mesh-zu-CoT-Konverter ist aus | Setze die **Geräterolle** des Knotens auf TAK oder TAK Tracker. Damit gewöhnliche Knoten (ohne TAK-Rolle) erscheinen, aktiviere außerdem **Mesh-zu-CoT-Konverter** unter **Einstellungen → Erweitert → TAK-Server** |
| Positionsaktualisierungen sind veraltet | GPS-Fix verloren oder Intervall zu lang | Prüfe den GPS-Status und verringere das Intervall der Positionsaussendung in der Positionskonfiguration |
| ATAK zeigt „getrennt“ | Der lokale TAK-Server ist aus oder ATAK verbindet sich mit einer anderen Adresse | Prüfe, ob **Lokalen TAK-Server aktivieren** eingeschaltet ist und ATAK sich mit `127.0.0.1:8089` verbindet. Importiere bei Unsicherheit das exportierte Datenpaket erneut |
| Formen, Markierungen oder Routen werden nicht übertragen | Der sendende Knoten nutzt das alte V1-Format (Firmware 2.7.x oder älter) | Aktualisiere die Firmware des sendenden Knotens auf 2.8.0+ für das V2-Drahtformat |
| CoT-Daten fließen nicht | Kanal stimmt nicht überein | Alle TAK-Knoten müssen auf demselben Kanal mit passender Verschlüsselung sein |

## Sicherheitshinweise

> 🔒 **Datenschutz:** TAK-Daten geben deine Position und dein Rufzeichen preis.
> Das TAK-Modul nutzt dieselbe Kanalverschlüsselung wie andere Mesh-Nachrichten.
> Verwende in heiklen Umgebungen einen Kanal mit einem nicht standardmäßigen Schlüssel.

## Verwandte Themen

- [Einstellungen – Module & Admin](settings-module-admin): TAK-Modulkonfiguration
- [Knoten](nodes): TAK- und TAK-Tracker-Rollen in der Knotenliste
- [Karte & Wegpunkte](map-and-waypoints): Knotenpositionen auf der Karte
