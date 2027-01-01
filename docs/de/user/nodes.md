---
title: Knoten
parent: Benutzerhandbuch
nav_order: 4
last_updated: 2027-01-01
description: Mesh-Knoten durchsuchen, filtern und sortieren — Details, Signalqualität, Rollen und Schnellaktionen ansehen.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Knoten

Der Bildschirm Knoten listet jeden Knoten auf, der in deinem Mesh sichtbar ist.

## Knotenliste

Die Knotenliste zeigt jeden Knoten, den dein Knoten gehört hat, mit:
- **Knotenname** — der lange Name des Knotens oder der Anzeigename, den du vergeben hast (siehe [Anzeigenamen](#anzeigenamen))
- **Kurzname** — 4-stellige Kennung
- **Signalqualität** — SNR, RSSI und ein Qualitätswort, nur angezeigt für Knoten, die dein Knoten direkt gehört hat. Im Layout Vollständig zeigt ein Knoten, der über ein Relais erreicht wird, hier stattdessen seine Anzahl an Hops; ein Knoten, der nur über MQTT gehört wurde, zeigt keins von beiden
- **Zuletzt gehört** — Zeit seit der letzten Kommunikation
- **Entfernung** — geschätzte Entfernung (wenn Positionen geteilt werden)
- **Höhe** — Höhe aus der letzten Position des Knotens, nur angezeigt, wenn diese Position eine Höhe enthält
- **Akku** — Akkustand des Remote-Knotens (wenn Telemetrie aktiviert ist)

### Auswählen, was die Liste zeigt

Die Liste hat zwei Dichten, eingestellt unter **Einstellungen → Knoten-Layout**. **Vollständig** zeigt jedes Feld, das ein Knoten gemeldet hat, und blendet die aus, die er nicht gemeldet hat. **Kompakt** passt mehr Knoten auf den Bildschirm und lässt dich die Felder selbst wählen — **Strom**, **Zeit zuletzt gehört**, **Relative Zeit zuletzt gehört**, **Entfernung und Richtung**, **Hops entfernt**, **Signal (nur direkt)**, **Kanal** und **Gerät & Rolle**. Der Schalter **Umgebungsmesswerte** gilt für beide Dichten. Eine Vorschau über den Schaltern zeigt die Wirkung, bevor du den Bildschirm verlässt.

### Zusatzdaten unter einem Knoten

Die Zusatzzeile unter jedem Knoten hat drei Teile, die unter **Einstellungen → Knoten-Layout** eingeschaltet werden:

- **Umgebungsmesswerte** — Spannung und Stromstärke vom Sensor (aus dem Umgebungs- oder Strom-Telemetriepaket; die Spannung neben dem Akkuprozent wird nicht wiederholt) oben, und darunter alle Wettersensoren (Temperatur, Luftfeuchtigkeit, Luftdruck, Wind, Regen, Licht, UV und andere). Es nimmt so viele Zeilen wie nötig.
- **Zusatzstatistik → Äther** — mit kurzen Bezeichnungen (ohne sie, wenn „Nur Symbole" aktiv ist). Ein Knoten mit Hop-Anzahl zeigt sie nur als Symbole, rechts von der Zeile „Hops", ohne eigene Zeile: Kanalauslastung und Sendezeit (für andere Knoten als deinen, da deine schon weiter oben angezeigt werden) und das Grundrauschen (mit LNA-Korrektur, falls eingestellt).
- **Zusatzstatistik → Pakete** — eine eigene Zeile am rechten Rand: TX, RX, B (fehlerhaft), D (Duplikate) und Przek. (weitergeleitet).
- **Zusatzstatistik → Hardware** — eine eigene Zeile am rechten Rand: CPU, belegter Speicher (RAM), Flash und PSRAM sowie die WLAN-Signalstärke des Knotens.

Alle drei Statistikoptionen sind standardmäßig aktiv. Es werden nur die neuesten Daten aus den Paketen des Knotens angezeigt, ohne Verlauf und ohne Live-Messungen; fehlt im letzten Paket ein Wert, wird er aus einem früheren übernommen. Felder, die ein Knoten nicht sendet, werden ausgeblendet.

Anzeige: **Seiten** (eine Seite gleichzeitig; die Seiten wechseln von selbst, und Wischen nach links oder rechts wechselt sie von Hand und pausiert den automatischen Wechsel kurz) oder **Alle auf einmal**. Der Schalter **Nur Symbole (ohne Beschriftung)** funktioniert unabhängig vom Layout und entfernt außerdem die Beschriftungen für Sprünge und Kanal von der Knotenkarte (im vollständigen Layout); die (i)-Schaltfläche daneben erklärt die Symbole. Die Vorschau in den Einstellungen zeigt alle Schalter gleichzeitig.

### Statusanzeigen der Knoten

| Anzeige | Bedeutung |
|-------|---------|
| Grüne Zeit „zuletzt gehört" | Knoten innerhalb der letzten 2 Stunden gehört |
| Normale Zeit „zuletzt gehört" | Knoten seit über 2 Stunden nicht gehört |
| Orange Zeit „zuletzt gehört" mit durchgestrichenem Signalsymbol | Dein Radio hat keine Aufzeichnung, dass es diesen Knoten mit den aktuellen LoRa-Einstellungen gehört hat, daher von hier aus nicht erreichbar |
| Durchgestrichener Name | Knoten, den du ignoriert hast |
| ⭐ Favorit | Knoten, den du als Favorit markiert hast. |

Es gibt keine eigene Stufe „abwesend", aber der orange Status „nicht erreichbar" hat Vorrang vor dem grünen: Ein Knoten kann online sein und trotzdem mit deinen aktuellen Einstellungen nicht erreichbar.
Nur über MQTT bekannte Knoten und Knoten, die zuletzt über die UDP-Brücke gehört wurden, werden nie als nicht erreichbar angezeigt.
Der orange Status setzt voraus, dass dein Knoten Firmware 2.8.1 oder neuer hat,
die erste Version, die meldet, welche Knoten sie mit ihren aktuellen LoRa-Einstellungen gehört hat.

### Akkufarben in der Liste

Der Akkustand in der Knotenliste ist farbig, damit du die Energielage auf einen Blick siehst. Die Farben sind überall in der App gleich:

| Farbe | Akkustand | Bedeutung |
|-------|---------------|---------|
| Gold | 50 % und mehr (und externe Stromversorgung) | Gut |
| Rot | 20 % bis 49 % | Mittel: Zeit, ans Laden zu denken |
| Lila | unter 20 % | Niedrig: der Knoten kann bald aus dem Netz fallen |

Ein Knoten mit externer Stromversorgung (Netzteil, Solarpanel) wird als vollständig geladen angezeigt.

### Netzwerkzustand und Farben

Der Bildschirm **Netzwerkzustand** zeigt, wie es allen Knoten zusammen geht. Oben ist ein Ring mit dem Anteil der Knoten in gutem Zustand, die Anzahl der Knoten je Zustand und wie viele online sind. Jeder Reiter (Strom, Signal, Äther, Umgebung, Ressourcen, Verkehr, Nachbarn) hat ein Symbol in der Farbe des schlechtesten Knotens auf diesem Reiter.

| Farbe | Bedeutung |
|-------|---------|
| Gold | Gut |
| Rot | Mittel |
| Lila | Schlecht |
| Weiß (auf hellem Design schwarz) | Sehr schlecht |
| Grau | Keine Daten zur Beurteilung |

Grenzwerte pro Reiter:

- **Strom**: gut: 50 % oder mehr, oder externe Stromversorgung; mittel: 20–49 %; schlecht: 5–19 %; sehr schlecht: unter 5 %.
- **Signal**: Die Farbe eines Knotens richtet sich nach seinem Rauschpegel (Noise Floor), nach LNA-Korrektur, falls eingestellt: gut unter -100 dBm; mittel von -100 bis -90 dBm; schlecht von -90 bis -80 dBm; sehr schlecht ab -80 dBm. Die große Zahl in der Liste ist genau dieser Rauschpegel. SNR (in den Diagrammen, der Zusammenfassung und dem Bericht) wird wie in der Knotenliste bewertet, nach der Voreinstellung und den Einstellungen des Funkgeräts, siehe [So funktioniert das MT_SW-Signalmessgerät](signal-meter).
- **Äther** (Kanalauslastung): gut: unter 15 %; mittel: 15–25 %; schlecht: 25–40 %; sehr schlecht: 40 % und mehr.
- **Nachbarn**: gut: 3 oder mehr; mittel: 2; schlecht: 1; sehr schlecht: 0.
- **Umgebung, Ressourcen, Verkehr**: kein Farburteil; die Karte zeigt, wie viele Knoten Daten melden.

Die Schaltfläche **Nur Probleme** behält nur die Knoten, die als schlecht oder sehr schlecht beurteilt wurden. Die (i)-Schaltfläche in der oberen Leiste erinnert dich an diese Farben und Grenzwerte für den gewählten Reiter.

Ein Tipp auf einen Knoten öffnet seine Details. Dort siehst du dieselben Daten auf vier Arten: **Linie** (mit farbigen Zonen), **Anzeige**, **Balken** und **Heatmap**, und bei Akku, SNR und Kanalauslastung zusätzlich einen Streifen **Zeit in jedem Zustand**. Das Symbol **Zusammenfassung** in der oberen Leiste öffnet eine Gesamtübersicht des Netzwerks mit Diagrammen; du kannst sie teilen oder als PDF, HTML-Seite, Markdown, Text oder CSV speichern.

### Knotenrollen

Knoten können mit verschiedenen Rollen eingerichtet werden, die ihr Verhalten im Mesh beeinflussen:

| Rolle | Beschreibung |
|------|-------------|
| Client | Standard-Endbenutzerknoten |
| Client Base | Behandelt Datenverkehr von Favoritenknoten mit Router-Late-Priorität; allen übrigen Datenverkehr wie Client |
| Client Mute | Empfängt, sendet aber nicht weiter |
| Client Hidden | Wie Client Mute, zusätzlich in der Knotenliste ausgeblendet |
| Router | Priorisiert die Weiterleitung von Nachrichten; bleibt wach, um weiterzuleiten |
| Router Late | Infrastrukturknoten, der Pakete nur einmal weitersendet, aber erst nach allen anderen Modi (liefert zusätzliche Abdeckung) |
| ~~Router Client~~ | ⚠️ **Veraltet** (in Firmware 2.3.15 entfernt) — nicht mehr wählbar; stattdessen Router oder Client verwenden |
| ~~Repeater~~ | ⚠️ **Veraltet** (in Firmware 2.7.11 entfernt) — nicht mehr wählbar; stattdessen Router verwenden |
| Tracker | Optimiert für Positionsmeldungen in regelmäßigen Abständen |
| Sensor | Optimiert für Telemetrie-Meldungen |
| TAK | Arbeitet mit TAK-Systemen zusammen (sendet/empfängt CoT) |
| TAK Tracker | Nur TAK-Positionsmeldung |
| Lost and Found | Sendet seine Position in regelmäßigen Abständen als Textnachricht an den Standardkanal, um einen verlorenen Knoten wiederzufinden |

### Eine Rolle wählen

Die meisten Nutzer sollten die Standardrolle **Client** behalten. Eine andere Rolle kommt infrage, wenn:

- **Router** — Du hast einen Knoten an einem festen, erhöhten Ort mit zuverlässiger Stromversorgung (Dach, Hügel). Router bleiben ständig wach, um Nachrichten für andere weiterzuleiten, und sind wichtig, um die Mesh-Abdeckung zu erweitern. Verwende Router nicht auf akkubetriebenen Handgeräten.
- **Router Late** — ein Infrastrukturknoten, der Pakete immer einmal weitersendet, aber erst, nachdem alle anderen Routing-Modi an der Reihe waren. Liefert zusätzliche Abdeckung für lokale Gruppen, ohne mit den primären Routern zu konkurrieren.
- **Client Base** — behandelt Datenverkehr von und an deine Favoritenknoten mit Router-Late-Priorität (damit diese Nachrichten zusätzliche Weiterleitung bekommen) und alles andere wie einen normalen Client.
- **Client Mute** — du willst Mesh-Datenverkehr empfangen, aber nicht zum Weiterleiten beitragen. Nützlich für reine Beobachtungsknoten oder um Überlastung in dicht besiedelten Gebieten zu verringern.
- **Tracker** — ein unbeaufsichtigter Knoten, dessen einziger Zweck das Senden seiner GPS-Position ist (z. B. Fahrzeug, Haustier oder Gegenstand). Schläft zwischen den Sendungen, um Akku zu sparen.
- **Sensor** — ein unbeaufsichtigter Knoten, der Umgebungstelemetrie meldet (Temperatur, Luftfeuchtigkeit, Luftqualität). Ähnliches Energieprofil wie Tracker.
- **TAK / TAK Tracker** — nur nötig, wenn mit ATAK/WinTAK-Systemen zusammengearbeitet wird. Details siehe [TAK-Integration](tak).

> 💡 **Tipp:** Das Mesh funktioniert am besten, wenn die meisten Knoten **Client** oder **Router** sind. Zu viele Client-Mute-Knoten verringern die Ausfallsicherheit des Mesh; zu viele Router in einem dicht besiedelten Gebiet können Überlastung verursachen. Faustregel: ein Router auf 5–10 Clients in deiner Umgebung.

### Sicherheitsanzeigen

Jeder Knoten trägt in der Knotenliste neben seinem Namen ein Sicherheitssymbol. Tippe darauf, um seine Bedeutung zu lesen, und wähle im Dialog **Alle Bedeutungen anzeigen** für die vollständige Legende. Die Detailseite zeigt denselben Zustand in Worten, als Zeile **Sicherheit**, die denselben Dialog öffnet.

| Symbol | Bedeutung | Angezeigt für |
|------|---------|-----------|
| Person mit Schild und Häkchen (grün) | **Verifizierter Kontakt** — du hast den Schlüssel dieses Knotens persönlich verifiziert, indem ihr Kontakt-QR-Codes getauscht habt, daher ist seine Identität bestätigt. Das stärkste Vertrauenssignal in der Liste. Auch dein eigener verbundener Knoten trägt es | Jede Firmware-Version |
| Knotensymbol mit Schild und Häkchen (grün) | **Signierter Knoten** — dieser Knoten signiert seine Sendungen mit seinem Identitätsschlüssel, daher ist seine Identität über die Zeit gleichbleibend, du hast sie aber nicht persönlich verifiziert. Bei Firmware 2.8 erscheint das Symbol allein aufgrund der Version, bevor eine signierte Sendung gehört wurde | Firmware 2.8 oder neuer, und jeder Knoten, dessen signierte Sendung dein Knoten verifiziert hat |
| 🔒 Geschlossenes Schloss (grün) | **Public-Key-Verschlüsselung**: ein öffentlicher Schlüssel ist gespeichert und passt, daher sind Direktnachrichten an diesen Knoten verschlüsselt, außer dein eigener Knoten ist lizenziert | Firmware vor 2.8 oder keine gemeldete Version |
| 🔓 Offenes Schloss (gelb) | **Kein öffentlicher Schlüssel**: für diesen Knoten wurde kein öffentlicher Schlüssel empfangen, daher ist ihm keine Direktnachricht möglich, außer dein eigener Knoten ist lizenziert. Verwende **Benutzerinfo anfordern** auf der Detailseite des Knotens, um einen anzufordern | Firmware vor 2.8 oder keine gemeldete Version |
| Durchgestrichener Schlüssel (rot) | **Public-Key-Konflikt** — nachdem ein Schlüssel gespeichert war, ist ein anderer Schlüssel für diesen Knoten eingetroffen. Prüfe das, bevor du ihm vertraust | Jede Firmware-Version |

Jeder Knoten mit Firmware 2.8 oder neuer signiert seine Sendungen. Auf dieser Firmware ist der signierte Zustand daher die Grundlage, und die Schlösser werden nicht angezeigt.

Direktnachrichten nutzen Public-Key-Verschlüsselung, daher braucht dein Knoten den öffentlichen Schlüssel des anderen Knotens, bevor er eine senden kann. Er lehnt den Versand ab, statt auf Kanalverschlüsselung zurückzufallen. Ein lizenzierter (Ham-)Knoten braucht keinen Schlüssel: Er verschlüsselt nie, daher gehen seine Direktnachrichten unverschlüsselt hinaus, und nur ein lizenzierter Knoten nimmt sie an. Schlüssel kommen in den Knoteninformationen an, deshalb verschwindet ein offenes Schloss meist von selbst, sobald dieser Knoten ordnungsgemäß gehört wurde.

Ein Konflikt ersetzt nie den Schlüssel, den du schon hast. Die App behält den ersten gespeicherten Schlüssel und lehnt den neuen ab, wie es auch die Firmware tut. So kann eine versehentliche oder feindliche Knoteninfo verschlüsselte Nachrichten an einen Kontakt nicht unbemerkt unterbrechen. Die Detailseite des Knotens zeigt beide Schlüssel, **Gespeicherter öffentlicher Schlüssel** und **Neuer öffentlicher Schlüssel**; halte einen davon gedrückt, um ihn zu kopieren.

Bei Firmware 2.8 wird die Knotennummer aus dem öffentlichen Schlüssel abgeleitet. Ein Schlüssel, der eine gewählte Nummer ergibt, ist aber leicht zu erzeugen, daher beweist eine passende Nummer nichts. Wenn beide Schlüssel dieselbe Knotennummer ergeben, sagt die Warnung das ausdrücklich.

Vergleiche beide Schlüssel mit dem Besitzer, bevor du einem von beiden vertraust. Erst wenn der Besitzer den neuen Schlüssel bestätigt hat, zum Beispiel nach dem Zurücksetzen eines Knotens mit Firmware älter als 2.8, halte den Knoten gedrückt, während du mit deinem Funkgerät verbunden bist, wähle **Entfernen** und lass die beiden Knoten erneut Schlüssel austauschen. Wenn du früher entfernst, vertraut dein Knoten dem Schlüssel, den er zuerst hört, und der ist vielleicht nicht der des Besitzers.

## Schnellaktionen

In der Knotenliste kannst du:
- **Tippen** auf einen Knoten, um seine Detailseite zu sehen
- **Gedrückt halten** für Schnellaktionen:
  - **Nachricht**, um eine Direktnachricht zu öffnen
  - **Anzeigename festlegen**, um dem Knoten einen [lokalen Namen](#anzeigenamen) zu geben
  - **Zu Favoriten hinzufügen** oder **Aus Favoriten entfernen**
  - **Benachrichtigungen stummschalten** oder **Stummschaltung aufheben**, nur angezeigt, wenn dein eigener Knoten Firmware 2.7.18 oder neuer gemeldet hat
  - **Route verfolgen**, das **Route verfolgen in** *N* **s** liest und nach jeder Traceroute-Anfrage 10 Sekunden deaktiviert bleibt
  - **Kompass öffnen**, für einen Knoten mit Position
  - **Mesh-Ansicht öffnen**, für einen Knoten mit Position auf einem Telefon, das die [AR-Mesh-Ansicht](map-and-waypoints#ar-mesh-ansicht) unterstützt
  - **Ignorieren** oder **Nicht mehr ignorieren**
  - **Entfernen**

Solange ein Knoten ignoriert wird, sind seine Aktionen Favorit, Nachricht, Route verfolgen und Entfernen deaktiviert.

Gedrückt halten auf **deinem eigenen Knoten** öffnet stattdessen ein eigenes Menü mit nur diesen Aktionen, die jeweils nur angezeigt werden, während der Knoten verbunden ist:

- **Status aktualisieren** öffnet den Bildschirm Benutzereinstellungen mit dem Cursor schon im Feld Statusnachricht. Dafür werden Firmware 2.7.20 oder neuer mit dem Modul Statusnachricht benötigt. Zum Feld selbst siehe [Einstellungen — Funkgerät & Benutzer](settings-radio-user).
- **Namen bearbeiten** öffnet [Einstellungen – Funkgerät & Benutzer](settings-radio-user), wo du den Namen änderst, den dein Knoten allen sendet.
- **Kontakt teilen** öffnet den [Kontaktdialog](#kontakt-teilen), mit Firmware 2.6.8 oder neuer.

### Anfrage auf einem sekundären Kanal

Um eine Anfrage auf einem sekundären Kanal zu senden, öffne im Detail des Knotens den Bereich **Telemetrie**, tippe und halte bzw. klicke mit der rechten Maustaste auf die Aktualisieren-Schaltfläche in der Zeile **Benutzerinfo**, **Traceroute** oder **Standort** und wähle unter **Auf Kanal anfragen** einen Kanal. Die Schaltfläche **Standort austauschen** im Kompass sowie die Aktualisieren-Schaltflächen der Standort- und Traceroute-Protokolle haben dasselbe Menü. Es listet die aktivierten sekundären Kanäle deines Funkgeräts auf und öffnet sich nicht, wenn keine vorhanden sind.

Der andere Knoten muss diesen Kanal haben, um die Anfrage zu lesen. Ob er mit seiner Position antwortet, hängt von seiner eigenen Positionsfreigabe für den Kanal ab, nicht von deiner.

## Kontakt teilen

Tippe auf der Detailseite eines Knotens auf **Kontakt teilen**, um einen Link und einen QR-Code für diesen Knoten zu erzeugen. Im selben Dialog öffnet **Link teilen** das Android-Teilen-Menü mit dem QR-Code als Bild angehängt, damit die Person, an die du ihn schickst, ihn auf einem anderen Bildschirm scannen kann (am Desktop speichert **QR-Code speichern** den Code stattdessen als PNG). **Auf NFC-Tag schreiben** speichert ihn auf einem beschreibbaren NFC-Tag, und **Kopieren** legt ihn in die Zwischenablage. Solange dieser Dialog geöffnet und vor dir ist, bietet das Telefon denselben Link auch jedem NFC-Lesegerät an. So kann jemand den Kontakt übernehmen, indem er sein Telefon an deins hält, ganz ohne Tag.

Wenn du deinen eigenen Kontakt auf diese Weise teilst, wird er als persönlich verifiziert markiert. Wer ihn importiert, sieht daher das Symbol **Verifizierter Kontakt** statt des signierten. Den Kontakt eines anderen weiterzugeben gibt nur weiter, was deine App bereits über ihn gespeichert hatte.

### Namensschild drucken

Auf einem Android-Telefon mit Bluetooth druckt **Etikett drucken** im selben Dialog den Kontakt als Namensschild auf einem Niimbot-D110-Etikettendrucker mit 12-mm-Stanzetiketten oder auf einem Niimbot B1 mit 50 mm breiten Stanzetiketten. Das Schild trägt den QR-Code des Kontakts, seinen Kurz- und Langnamen und seine Knoten-ID. Bei einem D110 steht ein Kurzname, der aus einem einzigen Emoji besteht, rechts wie eine Nadel, und der Langname wird zur großen Zeile.

Das Druckblatt zeigt das Etikett so, wie es gedruckt wird. Wähle **Etikettenlänge**, passend zur Rolle: 30 mm oder 40 mm auf einem D110, wobei ein 40-mm-Etikett ein Kopfband hinzufügt, und 30 mm, 50 mm rund, 70 mm oder 80 mm auf einer B1. Eine B1 druckt eine Karte mit einem Kopfband oben, den Namen und der Knoten-ID links und dem QR-Code rechts; die 80-mm-Karte ist dieselbe, nur größer. Ein rundes Etikett hat das Band oben, den Kurznamen über dem QR-Code und darunter den langen Namen und die Knoten-ID. Ein 70-mm-Etikett wird wie ein Aufkleber-Namensschild gedruckt: die Wörter des Bandes groß oben, darunter der lange Name, der Kurzname groß neben dem QR-Code und die Knoten-ID in einem Streifen am unteren Rand. Das Blatt gestaltet das Etikett für den D110, bis eine B1 verbunden wurde, und ab dann für den zuletzt verwendeten Drucker. Schalte den Drucker ein, schließe die Niimbot-App, falls sie offen ist, und tippe auf den Drucker, sobald er unter **Drucker** erscheint, und dann auf **Drucken**. Die App merkt sich die Länge und den Drucker und verbindet sich beim nächsten Mal, wenn er eingeschaltet ist und das Blatt geöffnet ist, wieder mit diesem Drucker. Der Drucker hat eine eigene Bluetooth-Verbindung, daher bleibt dein Knoten verbunden.

Ein langer Name, der den QR-Code zu dicht zum Scannen machen würde, wird nur im Code gekürzt, nicht auf dem Etikett. Ein Name, der nicht auf das Etikett passt, wird mit Auslassungszeichen (…) abgeschnitten. Wenn der Drucker anhält, nennt das Blatt den Grund, etwa eine offene Abdeckung oder keine Etiketten.

Um den Kontakt einer anderen Person hinzuzufügen, verwende die Import-Schaltfläche in der Knotenliste und wähle **Geteilten Kontakt-QR-Code scannen**, **Geteilten Kontakt per NFC scannen** oder **Geteilte Kontakt-URL eingeben**. Die App fragt zur Bestätigung **Geteilten Kontakt importieren?** und warnt, wenn du den Kontakt schon hast.

## Anzeigenamen

Du kannst jedem Knoten einen lokalen Anzeigenamen geben. Er ersetzt den langen Namen in der Knotenliste, den Knotendetails, Nachrichten, Benachrichtigungen, Karten und dem Knoten-Tracker-Widget. Lege ihn über das Menü beim langen Drücken auf den Knoten fest (**Anzeigename festlegen**) oder über die Karte **Anzeigename** in den Knotendetails. Ein leeres Speichern entfernt ihn. Namen sind auf 36 Byte UTF-8 begrenzt, dasselbe Limit wie bei der Apple-App.

Der Avatar zeigt immer den gesendeten Kurznamen des Knotens. Solange ein Anzeigename gesetzt ist, zeigen die Knotendetails den gesendeten langen Namen in einer Zeile **Langname** unter dem Namen, damit der echte Name lesbar bleibt.

Anzeigenamen werden nur auf diesem Gerät gespeichert. Sie werden nie über das Mesh gesendet oder an eine andere App weitergegeben. QR-Codes, Kontaktteilen, das Öffnen einer Position in einer Karten-App sowie die Exporte von Nachrichten, Knotendatenbank und GPX verwenden deshalb den echten Namen des Knotens. App-Backups enthalten Anzeigenamen, genauso wie Notizen. Wenn du einen Knoten entfernst, wird auch sein Anzeigename entfernt.

Auch dein eigener Knoten kann einen Anzeigenamen haben, über seine Karte **Anzeigename**. Der Eintrag **Namen bearbeiten** im Menü beim langen Drücken auf deinen eigenen Knoten tut etwas anderes: Er ändert den Namen, den dein Knoten allen sendet.

## Filtern & Sortieren

### Textsuche

Gib im Feld **Filter** einen Text ein, um Knoten nach langem Namen, Kurzname, Knoten-ID (hex oder dezimal) oder Statusnachricht zu filtern. Die Liste aktualisiert sich beim Tippen, und die Zeile über dem Feld zählt die Knoten online, angezeigt und insgesamt.

### Filterschalter

Die Sortierschaltfläche am Ende des Suchfelds öffnet ein Menü mit den Sortieroptionen unter **Sortieren nach** und diesen Schaltern unter **Filtern nach**.

| Filter | Beschreibung |
|--------|--------|
| **Offline-Knoten ausblenden** | Zeigt nur Knoten, die in den letzten 2 Stunden gehört wurden |
| **Nur direkte Knoten anzeigen** | Zeigt nur Knoten, die dein Knoten direkt über LoRa gehört hat, ohne Relais dazwischen. Über MQTT gehörte Knoten bleiben weg |
| **Unbekannte einschließen** | Zeigt Knoten, die noch keine Benutzerinfo gesendet haben. **Standardmäßig an**, damit ein Knoten sichtbar bleibt, der gehört wurde, bevor seine Info eintraf; diese tragen ein Abzeichen, das sie als unvollständig kennzeichnet, und können keine Direktnachricht erhalten, bis ihre Benutzerinfo einen öffentlichen Schlüssel liefert, außer dein eigener Knoten ist lizenziert — dann nimmt nur ein lizenzierter Knoten die Nachricht an |
| **Infrastruktur ausschließen** | Blendet Knoten mit Infrastrukturrolle aus (Router, Router Late, Client Base und veraltete Repeater-Knoten) sowie jeden Knoten, dem keine Nachricht gesendet werden kann, unabhängig von seiner Rolle |
| **MQTT ausschließen** | Blendet Knoten aus, die nur über die MQTT-Internetbrücke gehört wurden |
| **Nicht gehörte Knoten ausblenden** | Blendet Knoten aus, zu denen dein Radio keine Aufzeichnung hat, dass es sie mit den aktuellen LoRa-Einstellungen gehört hat. Standardmäßig aus, und ohne Wirkung, solange dein Knoten nicht Firmware 2.8.1 oder neuer hat |
| **Nur signierte** | Zeigt nur Knoten, deren signierte Sendungen dein Knoten tatsächlich gehört und verifiziert hat. Strenger als das Symbol: Ein Knoten mit 2.8 wird anhand seiner Firmware-Version als signiert angezeigt, bevor eine signierte Sendung eintrifft, und ein persönlich verifizierter Kontakt auf älterer Firmware ist gar nicht signiert |
| **Nur verschlüsselte** | Zeigt Knoten mit einem passenden gespeicherten öffentlichen Schlüssel, den eine verschlüsselte Direktnachricht braucht. Ein Knoten mit Schlüsselkonflikt wird ausgeschlossen |
| **Nur ignorierte Knoten anzeigen** | Ersetzt die Liste durch die Knoten, die du ignoriert hast. Alle anderen Knoten sind bei aktivem Schalter ausgeblendet, und oben in der Liste erscheint ein Banner, das dich zurückbringt |

### Knoten, die auf deinen aktuellen Einstellungen nicht gehört wurden

Bei Firmware 2.8.1 oder neuer merkt sich dein Radio, mit welchen LoRa-Einstellungen es jeden Knoten zuletzt über die Luft gehört hat. Hat dein Radio keine Aufzeichnung, dass es einen Knoten mit den Einstellungen gehört hat, die es jetzt verwendet, markiert die App diesen Knoten mit einer orangen Zeit „zuletzt gehört“ und einem durchgestrichenen Signalsymbol. Ein Knoten wird markiert, wenn dein Radio:

- ihn zuletzt mit anderen Einstellungen gehört hat: eine andere Region, Voreinstellung oder eigene Modem-Einstellungen, Frequenzslot, Frequenzüberschreibung oder den Namen des Hauptkanals
- ihn zuletzt gehört hat, bevor es Firmware 2.8.1 hatte
- ihn nie über LoRa gehört hat, außer er wurde über MQTT oder die UDP-Brücke gehört

Die App kann nicht erkennen, welcher dieser Fälle zutrifft. Wenn du zu früheren Einstellungen zurückkehrst, werden die Knoten, die dort zuletzt gehört wurden, nicht mehr markiert.

Ein Banner oben in der Liste zählt die markierten Knoten: **Ihr Radio hat keine Aufzeichnung, dass es N Knoten mit den aktuellen LoRa-Einstellungen gehört hat.** Die Zählung lässt deine Favoriten, deinen eigenen Knoten, nur über MQTT gehörte Knoten und Knoten aus, die zuletzt über die UDP-Brücke gehört wurden. Das Banner bietet zwei Aktionen:

- **Behalten** blendet das Banner aus und lässt alle Knoten an ihrem Platz. Die App merkt sich die Wahl für jeden dieser Knoten, daher erscheint das Banner nur noch für Knoten, die du nicht behalten hast. Ein behaltener Knoten, den dein Radio wieder hört, wird vergessen und beim späteren Markieren erneut gezählt.
- **Entfernen** fragt nach einer Bestätigung und löscht dann jeden Knoten, den das Banner gezählt hat, aus der App und von deinem Radio.

**Entfernen** kann nicht rückgängig gemacht werden, verwende daher **Behalten**, wenn du zu früheren Einstellungen zurückkehren willst. Ein entfernter Knoten kehrt zurück, wenn dein Radio ihn wieder hört.

Der Filter **Nicht gehörte Knoten ausblenden** blendet die markierten Knoten aus, ohne etwas zu löschen.

### Sortieroptionen

| Sortierung | Beschreibung |
|------|-------------|
| **Zuletzt gehört** | Zuletzt gehörte Knoten zuerst |
| **A-Z** | Nach langem Knotennamen sortiert |
| **Entfernung** | Nächste Knoten zuerst (setzt Positionsfreigabe voraus) |
| **Hops entfernt** | Wenigste Relais-Hops zuerst |
| **Kanal** | Nach Kanalindex gruppiert |
| **über MQTT** | Gruppiert nach MQTT bzw. direkt gehört |
| **über Favorit** (Standard) | Favoritenknoten zuerst, dann der Rest |

## Knoten pro Hop

Tippe in der App-Leiste der Knotenliste auf das Hop-Histogramm-Symbol, um **Knoten pro Hop** zu öffnen. Das ist ein Balkendiagramm, wie viele Knoten in jeder Hop-Entfernung liegen (0 = direkt, 1 = ein Relais entfernt, und so weiter). Filtere das Diagramm nach einem Zeitfenster für „zuletzt gehört" — **Alle**, **1 Stunde**, **8 Stunden** oder **24 Std.** —, um die letzte Stunde mit einem längeren Zeitraum zu vergleichen und einzuschätzen, wie ausgelastet und verteilt dein lokales Mesh ist.

## Knotendetails

Ein Tipp auf einen Knoten öffnet die Detailansicht mit umfassenden Informationen. Siehe [Knotenmesswerte](node-metrics) für alle Details zu Messwerten und Telemetrie.

Die Signalqualität wird anhand deiner Modem-Voreinstellung bewertet. Derselbe SNR kann auf einer Reichweiten-Voreinstellung gut und auf einer schnelleren schlecht sein. Die SNR-Farben bei Traceroute und Nachbarinfo verwenden ebenfalls diese Voreinstellung. Der RSSI-Text hat eigene Stärkefarben; er beeinflusst die Qualitätsbewertung nur, wenn zusätzlich ein Messwert für das Grundrauschen vorliegt.

Die Karte Details enthält den Kurznamen des Knotens, seine Rolle, Statusnachricht, IDs, Zeit seit dem letzten Hören, Hops entfernt, Betriebszeit, SNR und RSSI, den Übertragungsweg, über den er zuletzt gehört wurde, seinen Status **Sicherheit** und seinen öffentlichen Schlüssel:

![Abschnitt Knotendetails](../../assets/screenshots/nodes_detail_section.png)

Eingebettete Statusanzeigen zeigen die wichtigsten Messwerte auf einen Blick:

| Anzeige | Screenshot |
|-----------|------------|
| Signalqualität | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Akkustand | ![Akku](../../assets/screenshots/nodes_battery_info.png) |
| Anzahl Hops | ![Hops](../../assets/screenshots/nodes_hops_info.png) |
| Zuletzt gehört | ![Zuletzt gehört](../../assets/screenshots/nodes_last_heard.png) |
| Entfernung | ![Entfernung](../../assets/screenshots/nodes_distance_info.png) |

### Status der Hardwareunterstützung

Wenn die Hardware eines Knotens erkannt wird, nennt die Detailansicht das Gerät und zeigt seinen Unterstützungsstatus. Dieser stammt aus der Geräteliste des ursprünglichen Projekts, nicht aus der App:

| Markierung | Bedeutung |
| --- | --- |
| Rosette (grün) | **Unterstützt** — Hardware, die das ursprüngliche Projekt aktiv unterstützt |
| Schraubenschlüssel (himmelblau) | **Unabhängige Maker-Hardware** — von einem unabhängigen Maker gebaut und getestet; sie wird als eigene Stufe angezeigt, ob das Projekt sie schon übernommen hat oder nicht |
| Unverifiziert (rot) | **Von der Community unterstützt** — Hardware, die das Projekt nicht aktiv unterstützt, einschließlich älterer Boards |

Das Label begleitet die Markierung immer, daher wird der Status nie allein über die Farbe vermittelt.

### Remote-Shell

**Terminal öffnen** in der Karte **Administration** des Knotens öffnet eine Shell auf einem Linux-Knoten mit `meshtasticd` 2.8.2 oder neuer, die über das Mesh übertragen wird. Der Knoten nimmt sie nur von einem Knoten an, dessen öffentlicher Schlüssel in seiner Liste **Sicherheit → Admin-Schlüssel** steht, derselben Liste, die auch die Fernadministration nutzt. Die Shell ist aus, bis der Betreiber des Knotens sie mit `DMShell: true` unter `Security` in seiner `config.yaml` einschaltet. Die App startet zuerst eine Admin-Sitzung, falls keine besteht; der Titel der Karte zeigt, ob sie aktiv ist. Die Zeile kann bei jedem `meshtasticd`-Knoten erscheinen, bevor die App seine Firmware-Version kennt. Ein älterer Knoten verweigert die Shell beim Öffnen. Das Terminal füllt das ganze Fenster. Antwortet der Knoten nie, sagt der Bildschirm es nach einer Minute; ein Knoten mit ausgeschalteter Shell antwortet überhaupt nicht.

Das Mesh überträgt einige hundert Byte pro Sekunde, und das Terminal ist darauf ausgelegt:

- Sobald der Knoten das erste Zeichen einer Zeile zurückgespiegelt hat, wird das, was du tippst, am Cursor **unterstrichen** angezeigt, bis der Knoten es zurückspiegelt. Bei einer Eingabeaufforderung, die nicht spiegelt, etwa einem Passwort, wird nichts von dem angezeigt, was du tippst. Im Zeilenmodus maskiert das Befehlsfeld seinen Text und hält ihn aus dem Verlauf heraus.
- Der Untertitel zeigt die gemessene Umlaufzeit. Antwortet der Knoten nicht mehr, sagt eine Zeile oben im Terminal, wie lange er zuletzt gehört wurde.
- Die beiden Zeilen mit Zusatztasten bieten **ESC**, **TAB**, Pfeile, **POS1**, **ENDE**, **BILD↑** und **BILD↓**. **STRG** und **ALT** bleiben haften: einmal tippen wirkt auf die nächste Taste, zweimal sperrt, ein drittes Mal hebt auf. **STRG** und dann **c** unterbricht einen laufenden Befehl. Strg und Alt einer Hardware-Tastatur funktionieren wie gewohnt.
- **Zeilenmodus** im Menü **⋮** gibt dir ein Befehlsfeld: Jeder Befehl wird in einer einzigen Übertragung gesendet, **↑** und **↓** rufen frühere Befehle ab, ohne den Knoten zu fragen, und Chips bieten gängige Befehle für einen `meshtasticd`-Host an. Es ist der günstigste Weg, die Shell in einem ausgelasteten Mesh zu nutzen.
- Das Menü **⋮** fügt außerdem aus der Zwischenablage ein und ändert die Textgröße.

Farben, Fortschrittszeilen und `clear` werden so angezeigt, wie in einem Desktop-Terminal. Vollbildprogramme wie `vi` oder `top` zeichnen bei jeder Taste den ganzen Bildschirm neu, was das Mesh nicht übertragen kann. Deshalb zeigt das Terminal stattdessen einen Hinweis.

## Wenn keine Knoten erscheinen

Die Liste bleibt leer, bis dein Knoten einen anderen Knoten hört.

- **Kein Gerät verbunden** — die App ist mit keinem Knoten verbunden. Siehe [Verbindungen](connections).
- **Suche nach Knoten** — der Knoten ist verbunden und hört zu, aber es ist noch nichts angekommen. Prüfe, ob Region und Modem-Voreinstellung zum Mesh in deiner Umgebung passen, und lass **Unbekannte einschließen** aktiviert, damit ein Knoten, der seinen Namen noch nicht gesendet hat, trotzdem erscheint. Siehe [Einstellungen — Funkgerät & Benutzer](settings-radio-user).
- Ein erwarteter Knoten fehlt — prüfe die Filterschalter. **Nur direkte Knoten anzeigen**, **MQTT ausschließen** und **Infrastruktur ausschließen** blenden jeweils eine ganze Kategorie von Knoten aus.

## Verwandte Themen

- [Knotenmesswerte](node-metrics) — detaillierte Telemetrie-Dashboards für jeden Knoten
- [Nachrichten & Kanäle](messages-and-channels) — eine Direktnachricht an einen Knoten senden
- [Karte & Wegpunkte](map-and-waypoints) — Knotenpositionen geografisch anzeigen
- [Lokale Mesh-Erkundung](discovery) — Traceroute und Nachbarinfo zur Erkundung der Topologie
- [Signalmesser](signal-meter) — verstehen, was die Signalbalken bedeuten
