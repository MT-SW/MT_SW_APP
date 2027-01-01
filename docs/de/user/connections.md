---
title: Verbindungen
parent: Benutzerhandbuch
nav_order: 2
last_updated: 2027-01-01
description: Verbinde dein Telefon, deinen Desktop oder Browser über Bluetooth, USB, TCP/IP oder WebSocket mit einem Mesh-Knoten.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Verbindungen

MT_SW unterstützt mehrere Übertragungswege, über die dein Telefon oder Desktop mit einem Knoten kommunizieren kann.

## Bluetooth (BLE)

Bluetooth Low Energy ist unter Android der Standard und der gebräuchlichste Verbindungsweg.

### Ein Funkgerät koppeln

1. Schalte deinen Knoten ein. Die meisten Knoten senden sofort nach dem Start über Bluetooth, es gibt also keinen Kopplungsmodus, den du aktivieren musst. Knoten mit farbigem Touchscreen werden mit ausgeschaltetem Bluetooth ausgeliefert. Schalte es daher zuerst im Bildschirmmenü des Knotens ein.
2. Öffne die App und wechsle zum Reiter **Verbinden**.
3. Tippe auf **Nach Bluetooth-Geräten suchen**. Mesh-Knoten in der Nähe erscheinen in der Liste.
4. Wähle deinen Knoten aus der Liste aus.
5. Android fordert dich zur Kopplung auf. Hat dein Knoten einen Bildschirm, zeigt er eine sechsstellige PIN. Gib sie in den Android-Dialog ein. Hat dein Knoten keinen Bildschirm, lautet die PIN `123456`.

![Suche nach Bluetooth-Geräten mit einem gefundenen Knoten in der Liste](../../assets/screenshots/connections_bluetooth_scan.png)

### Verbinden per QR-Code oder NFC-Tag

Manche Knoten werden mit einem Verbindungscode geliefert, der auf einem Etikett steht oder auf dem Bildschirm des Knotens angezeigt wird. Scanne ihn mit der Kamera deines Telefons oder öffne die schwebende Schaltfläche am Reiter **Verbinden**, tippe auf **Verbindungscode-QR-Code scannen** und halte die Kamera auf den Code. Dieselbe Schaltfläche nimmt auch den Link entgegen, den du als URL einfügst. Ein Code kann auch von einem NFC-Tag kommen: Halte das Telefon an ein Tag, auf dem die Form `meshtastic://meshtastic/connections` des Links steht. Alternativ wähle zuerst **Verbindungscode per NFC scannen** aus der Schaltfläche. Die App fragt, ob sie sich verbinden soll, und zeigt die Adresse des Knotens sowie seine Kopplungs-PIN, falls der Code eine enthält. Tippe auf **Verbinden**, dann kopiert die App die PIN und koppelt. Bis Android 16 gibt die App die PIN für dich ein. Verweigert Android das, fragt der Kopplungsdialog stattdessen danach. Unter Android 17 fragt der Kopplungsdialog immer, und du fügst die PIN ein. MT_SW-Option: Hast du das Importmenü in der oberen Leiste eingeschaltet (Einstellungen, MT_SW-Funktionen), ist dasselbe Menü der Plus-Knopf oben am Reiter **Verbinden** statt der schwebenden Schaltfläche. Auf iPhone/iPad scannt das Menü mit der Kamera (iOS fragt nach der Kameraberechtigung) oder nimmt den Link als URL entgegen. NFC-Tags gibt es dort nicht.

Ein gescannter Code, der kein Verbindungscode für ein Mesh ist, oder einer mit einer Adresse, die die App nicht verwenden kann, zeigt „Dieser Code ist kein Mesh-Verbindungscode.“ und verbindet mit nichts. Eine Netzwerkadresse braucht einen Host, eine USB-Adresse braucht einen Portnamen. Eine PIN im Code, die keine sechsstellige Zahl von 100000 bis 999999 ist (also ohne führende Null), wird ignoriert, und die Kopplung fragt wie üblich danach.

Um einen Verbindungscode für den Knoten zu erstellen, mit dem du verbunden bist, tippe auf der Verbindungskarte auf **Etikett drucken**. Es druckt ein Verbindungsetikett auf einem Niimbot D110 oder B1 Etikettendrucker, genauso wie [ein Kontakt als Namensschild gedruckt wird](nodes#printing-a-name-tag). Neben dem Code stehen die Namen des Knotens unter einem Band SCAN TO CONNECT, auf jeder Etikettenlänge. Die unterste Zeile sagt, wie das Scannen verbindet (Bluetooth, WLAN oder Ethernet, mit "PIN", wenn der Code eine enthält), und ergänzt die Knoten-ID, wo Platz ist; die Karte einer B1 hat die Knoten-ID in einer eigenen Zeile, und das 70-mm-Etikett einer B1 sagt unter dem Kurznamen, wie das Scannen verbindet, mit der Knoten-ID im Streifen am unteren Rand. Die Schaltfläche erscheint auf einem Android-Telefon mit Bluetooth, für einen Knoten, der per Bluetooth oder Netzwerk verbunden ist; eine USB-Verbindung hat keinen Code zum Teilen.

> 🔒 **Sicherheit:** Ist der Knoten über Bluetooth verbunden und koppelt er mit einer festen PIN von 100000 bis 999999, enthält der Code diese PIN. Dann kann jeder, der das Etikett scannt, den Knoten koppeln. Deaktiviere **Kopplungs-PIN einschließen** im Druckblatt, um nur die Adresse zu drucken. Die PIN wird nie als Text gedruckt, und die App setzt oder ändert sie nie. Ein Knoten, der über das Netzwerk verbunden ist oder mit einer Zufalls-PIN oder ganz ohne PIN koppelt, bekommt einen Code ohne PIN.

Um die Kopplungsmethode zu ändern oder Bluetooth für einen Knoten einzuschalten, der es ausgeschaltet ausliefert, öffne **Einstellungen → Gerätekonfiguration → Bluetooth**. Siehe [Einstellungen – Funk & Benutzer](settings-radio-user). Weitere Informationen findest du unter [Bluetooth-Konfiguration](https://meshtastic.org/docs/configuration/radio/bluetooth) auf meshtastic.org.

Mit dem Übertragungsauswahlfeld, einer segmentierten Schaltflächenzeile unter der Verbindungskarte, wechselst du zwischen den Übertragungswegen Bluetooth, Netzwerk und USB (es ist immer nur einer aktiv):

![Verbindungsbildschirm mit dem Übertragungsauswahlfeld für Bluetooth, Netzwerk und USB](../../assets/screenshots/connections_transport_filters.png)

Auf Hardware ohne Bluetooth LE fehlt **Bluetooth** im Auswahlfeld, auf Hardware ohne USB-Host fehlt **USB**. Bleibt nur **Netzwerk** übrig, ist das Auswahlfeld ausgeblendet.

> 💡 **Tipp:** Erscheint dein Knoten nicht, prüfe, ob er nicht schon mit einem anderen Telefon verbunden ist oder außer Reichweite liegt.

Die Oberfläche nennt alles auf Seiten der App, das einen Suchlauf blockiert, zusammen mit der Lösung:

| Was du siehst | Was es bedeutet |
|---|---|
| Eine Karte, die nach **Geräte in der Nähe** fragt | Die Berechtigung wurde nicht erteilt. **Berechtigung erteilen** fordert sie an. Fragt Android nicht mehr nach, wird die Schaltfläche zu **Einstellungen öffnen**. |
| **Bluetooth ist aus** | Der Adapter ist deaktiviert. Die Karte öffnet die Bluetooth-Einstellungen. |
| **Bluetooth-Suche braucht auch die Standortdienste** | Nur Android 11 und älter: Die Berechtigung ist erteilt, der Standortschalter des Systems ist aber aus. |
| Keine Karte, und unter der Überschrift **Keine Bluetooth-Geräte gesehen** | Auf dieser Seite blockiert nichts den Suchlauf. Der Knoten ist außer Reichweite, aus oder bereits woanders verbunden. |

Die Erklärung steht in dieser Karte und nicht bei der Suchschaltfläche. Tippst du auf **Nach Bluetooth-Geräten suchen**, nachdem du die Berechtigung einmal abgelehnt hast, fragt Android direkt erneut.

### Verbindungsstatus

Das Symbol des Reiters **Verbinden** in der Navigationsleiste zeigt den Verbindungszustand über seine Farbe:

| Symbol | Zustand | Beschreibung |
|------|-------|-------------|
| 🟢 | Verbunden | Aktive Verbindung zum Knoten. Die Anzeige zeigt den verwendeten Übertragungsweg: Bluetooth, WLAN oder USB |
| 🟠 | Verbindet | Verbindung wird aufgebaut, die Konfiguration und die Knotenliste werden geladen oder nach einem Abbruch wird neu verbunden, mit einem Countdown bis zum nächsten Versuch |
| 🔴 | Getrennt | Keine aktive Verbindung, oder die App hat nach einem Fehler aufgegeben. Tippe auf **Verbinden**, um es erneut zu versuchen |
| 🟡 | Gerät schläft | Ein Knoten im Energiesparmodus hat seine Bluetooth-Verbindung zum Schlafen getrennt. Die App wartet, bis er aufwacht und sich neu verbindet. Das ist kein Fehler |

Dies sind die vier Zustände, die die App unterscheidet. „Gerät schläft“ ist bei Konfigurationen mit Energiesparen normal und braucht keine Aktion.

Beim Verbinden zeigt eine Statusanzeige den aktuellen Verbindungszustand. Tippe auf **Verbindungsaufbau abbrechen**, um den Versuch abzubrechen:

![Verbindungsstatus](../../assets/screenshots/connections_connecting.png)

Die Statuszeile nennt den laufenden Schritt: Verbindung zum Funkgerät, dann Laden der Konfiguration und der Knotenliste. Ein Schritt, der weniger als eine halbe Sekunde dauert, wird übersprungen, statt kurz aufzublitzen. Nach einem Abbruch läuft ein Countdown bis zum nächsten Versuch. **Wartet auf Verbindung** bedeutet, dass eine andere Funktion der App die Verbindung gerade nutzt, etwa ein Firmware-Update über USB; die Verbindung startet danach. Schlägt ein Versuch fehl, sagt eine Zeile darunter, warum:

| Meldung | Was du tun solltest |
|---|---|
| Funkgerät nicht gefunden | Schalte den Knoten ein und geh näher heran. |
| Verbindung nicht möglich | Trenne den Knoten von anderen Apps oder Geräten. Sonst geh näher heran oder vergiss den Knoten in deinen Bluetooth-Einstellungen und koppele ihn neu. |
| Das Funkgerät braucht eine Kopplung | Koppele, wenn das System danach fragt, mit der PIN auf dem Bildschirm des Knotens oder mit seiner festen PIN, falls eine gesetzt ist. |
| Das Funkgerät hat die Verbindung abgelehnt | Meist fehlt die Kopplung: Versuche es erneut und gib die PIN ein, wenn du danach gefragt wirst. |
| Kopplung fehlgeschlagen | Prüfe die PIN und koppele erneut. |
| Die Verbindung ist abgebrochen | Geh näher heran. Die App versucht es weiter. |
| Bluetooth ist aus | Schalte es ein. Unter Android 11 und älter nennt die Meldung außerdem die Standortdienste, die die Suche dort braucht. |

Der Fehlertext der Plattform landet im App-Protokoll, nicht auf der Karte.

Ist die Verbindung hergestellt, zeigt die Verbindungskarte den Namen und die Firmware-Version des Knotens, seine Signalstärke über Bluetooth sowie seine LoRa-Modemvoreinstellung und Region, zum Beispiel „Long Range - Fast · Vereinigte Staaten“. Ein Knoten mit eigenen Modemeinstellungen zeigt **Benutzerdefiniert** statt der Voreinstellung. Tippe auf die Zeile der Voreinstellung, um den LoRa-Bildschirm zu öffnen.

Ist noch kein Knoten ausgewählt, zeigt die Verbindungskarte **Kein Gerät ausgewählt**. Ein Bereich ohne Einträge sagt das unter seiner Überschrift mit einem Hinweis:

| Bereich | Was er zeigt |
|---|---|
| Bluetooth | **Keine Bluetooth-Geräte gesehen** und „Stell sicher, dass du in Reichweite des Geräts bist.“ Starte eine Suche über die Überschrift. |
| Netzwerk | **Keine Netzwerkgeräte gesehen** und „Stell sicher, dass du mit demselben Netzwerk wie das Gerät verbunden bist.“ Wird nur angezeigt, solange nichts gefunden wurde und **Zuletzt verwendete Netzwerkgeräte** leer ist. **Gerät manuell hinzufügen…** bleibt darunter stehen. |
| USB | **Keine USB-Geräte erkannt** und „Verbinde ein Gerät mit einem USB-Datenkabel, um die serielle Verbindung zu nutzen.“ Im Browser steht **Keine seriellen Geräte hinzugefügt** und ein Hinweis auf **Serielles Gerät hinzufügen…**. |

### Fehlerbehebung bei Bluetooth

- **Knoten nicht gefunden:** Schalte Bluetooth aus und wieder ein. Unter Android 11 und älter prüfe außerdem, ob die Standortdienste des Systems eingeschaltet sind. Diese Versionen liefern ohne sie keine Suchergebnisse.
- **Bluetooth-Suche konnte nicht starten:** Versuche es erneut. Wiederholt sich der Fehler, schalte Bluetooth aus und wieder ein.
- **Verbindung bricht ab:** Geh näher an den Knoten heran und prüfe auf Störungen.
- **Kopplung fehlgeschlagen oder nicht abgeschlossen:** Prüfe, ob die Berechtigung **Geräte in der Nähe** erteilt ist, und koppele dann erneut.
- **Kopplung abgelehnt:** Vergiss das Gerät in den Bluetooth-Einstellungen von Android und versuche es erneut.
- **Keine stabile Verbindung nach wiederholten Versuchen:** Die App hat nach drei fehlgeschlagenen Handshakes aufgehört, es erneut zu versuchen. Ein Knoten, der hier ständig scheitert, stürzt meist beim Neuverbinden ab. Schalte den Knoten aus und wieder ein und tippe ihn danach auf dem Reiter **Verbinden** erneut an, um einen frischen Versuch zu starten.

## USB-Seriell

USB-Verbindungen bieten eine kabelgebundene Alternative, nützlich am Desktop oder wenn Bluetooth nicht verfügbar ist.

### Einrichtung

1. Verbinde deinen Knoten mit einem USB-Datenkabel mit deinem Telefon. Reine Ladekabel führen keine Datenleitungen, und ein Knoten an einem solchen Kabel erscheint nie in der Liste.
2. Die App fragt nach der USB-Berechtigung. Tippe auf **Zulassen**.
3. Die Verbindung wird automatisch hergestellt.

> ℹ️ **Hinweis:** USB-Verbindungen brauchen OTG-Unterstützung auf Android-Geräten.

### Fehlerbehebung bei USB

- **USB-Berechtigung verweigert:** Ziehe den Knoten ab und stecke ihn wieder ein. Android fragt beim erneuten Verbinden wieder nach.
- **Kein Knoten in der Liste:** Prüfe, ob das Kabel Daten und nicht nur Strom führt, und ob das Telefon OTG unterstützt.

## TCP/IP (Netzwerk)

Manche Mesh-Knoten unterstützen WLAN- oder Ethernet-Verbindungen. Damit sind TCP-basierte Verbindungen über dein lokales Netzwerk möglich. Bringe den Knoten zuerst ins Netzwerk. Verbinde dich mit ihm über Bluetooth oder USB, öffne **Einstellungen → Gerätekonfiguration → Netzwerk** und schalte unter **WLAN-Optionen** **WLAN aktiviert** ein. Gib die **SSID** und das **Passwort** ein. Der Bildschirm Netzwerk erscheint nur bei Knoten, deren Hardware WLAN oder Ethernet unterstützt. Sobald der Knoten eine Adresse hat, komm zurück und verbinde dich über das Netzwerk mit ihm.

### Verbinden über das Netzwerk

1. Stelle sicher, dass der Knoten im selben lokalen Netzwerk wie dein Telefon oder Desktop ist.
2. Wähle auf dem Reiter **Verbinden** im Übertragungsauswahlfeld **Netzwerk**.
3. Wähle den Knoten auf eine von zwei Arten:
   - **Netzwerkgeräte suchen**: Schalte dies ein, um Knoten automatisch zu finden, die sich im lokalen Netzwerk ankündigen (mDNS / `_meshtastic._tcp`). Gefundene Geräte erscheinen in der Liste. Tippe auf eines, um dich zu verbinden.
   - **Gerät manuell hinzufügen…**: Gib die IP-Adresse (oder den Hostnamen) und den Port des Knotens ein (Standard: `4403`) oder eine `ws://`- oder `wss://`-URL, um über WebSocket zu verbinden (siehe unten).
4. Zuvor verwendete Netzwerkadressen werden unter **Zuletzt verwendete Netzwerkgeräte** für das erneute Verbinden gespeichert (gedrückt halten, um eine zu entfernen).

### WebSocket

Ein Knoten, dessen Firmware die WebSocket-Schnittstelle für Telefone bereitstellt, antwortet unter `/api/v1/ws`. Die veröffentlichte Firmware bietet das noch nicht an. Gib seine Adresse als URL ein, zum Beispiel `ws://192.168.1.50` oder `wss://meshtastic.local:9443`. Der Pfad ist standardmäßig `/api/v1/ws`, und der Port gehört in die URL, daher wird das Portfeld nicht verwendet. Knoten nutzen ein selbstsigniertes Zertifikat, dem die App nicht vertraut. Verbinde deshalb unter Android und am Desktop mit `ws://`.

Hat der Knoten unter `/api/v1/ws` nichts, sagt die App, dass seine Firmware WebSocket-Verbindungen noch nicht unterstützt, und dass du die Firmware aktualisieren oder über TCP verbinden sollst. Verweigert er die Verbindung aus einem anderen Grund oder hat die Adresse einen anderen Pfad, sagt die App, du sollst prüfen, ob der Pfad `/api/v1/ws` ist und ob die Firmware des Knotens die WebSocket-Schnittstelle hat. Die App lehnt eine WebSocket-Adresse auf Port `4403` ab, das ist die TCP-Schnittstelle des Knotens. Ebenso lehnt sie eine Adresse ab, deren Schema nicht zum Port passt: `ws://` auf `443` oder `9443`, den Ports, auf denen die Firmware TLS bereitstellt. Adressen, die sich nur in der Groß- und Kleinschreibung von Schema oder Host oder in einem Standardport (`80` für `ws://`, `443` für `wss://`) unterscheiden, bezeichnen dasselbe Gerät.

Die Netzwerksuche verwendet mDNS. Das funktioniert nur, wenn sich dein Telefon und der Knoten im selben Subnetz befinden. Ist das Telefon gar nicht im WLAN, warnt die App, dass eine Netzwerksuche möglicherweise nichts findet. Unter Android 17 und neuer braucht die App die **Berechtigung für das lokale Netzwerk**, um einen Knoten in deinem eigenen WLAN überhaupt zu erreichen, nicht nur um ihn zu finden. Deshalb hilft es nicht, die Adresse von Hand einzugeben, wenn die Berechtigung verweigert wurde. Erteile sie über die Karte im Bereich Netzwerk oder im Abschnitt **Berechtigungen** der **Einstellungen**. Ein Knoten mit öffentlicher Adresse oder einer Verbindung über ein VPN braucht keine Berechtigung.

### Wann TCP verwenden

- Der Knoten ist im selben lokalen Netzwerk
- Test mit einem simulierten Knoten
- Umgebungen, in denen Bluetooth Störungen hat

### WLAN-Einrichtung für mPWRD-OS

**Einstellungen → WLAN-Einrichtung für mPWRD-OS** ist ein eigenes, engeres Werkzeug. Es sendet WLAN-Zugangsdaten über Bluetooth nur an **mPWRD-OS**-Geräte und nutzt deren eigenes Protokoll. Es konfiguriert kein WLAN auf einem gewöhnlichen Mesh-Knoten. Es ist unter Android, am Desktop und im Web verfügbar.

1. Öffne den Bildschirm und warte, während die App per Bluetooth sucht. Tippe dann in der Liste auf dein Gerät. Jede Zeile zeigt den Namen und die Signalstärke des Geräts sowie seine Bluetooth-Adresse, wenn die Plattform sie meldet (Android und Desktop unter Linux). Unter macOS, iOS und im Browser verbirgt die Plattform die Adresse, wähle dort nach Namen. Tippe auf **Erneut suchen**, wenn das Gerät nicht aufgeführt ist. Im Browser öffnet **Gerät wählen** die eigene Liste des Browsers.
2. Ein Link, der ein Gerät über seine Adresse benennt, zeigt zuerst diese Adresse und die Schaltflächen **Verbinden** und **Abbrechen**. Vergleiche die Adresse mit der am Gerät und tippe dann auf **Verbinden**. Meldet die Plattform keine Adressen, lässt sich der Link nicht verwenden. Der Bildschirm sagt das, und du wählst das Gerät selbst.
3. Tippe auf **Netzwerke suchen** und wähle dann ein Netzwerk aus **Verfügbare Netzwerke**. Oder schalte **Verstecktes Netzwerk** ein und tippe den Namen in **Netzwerkname (SSID)**.
4. Gib das **Passwort** ein und tippe auf **Anwenden**.
Tritt das Gerät dem Netzwerk bei, zeigt der Bildschirm **Gerät verbunden** mit seiner **IP-Adresse** (**IP nicht verfügbar**, wenn es keine meldete) und eine Karte **Gerätekonfiguration abschließen** mit dem Standard-Anmeldenamen und einer Schaltfläche **SSH-Client öffnen**. Melde dich per SSH an, um Benutzernamen und Passwort des Standards zu ändern.

Meldet die Suche **Keine Netzwerke gefunden** oder schlägt sie ganz fehl, geh mit dem Telefon näher an das Gerät heran und suche erneut. Kommt **Die WLAN-Konfiguration konnte nicht angewendet werden**, prüfe das Passwort und versuche es erneut.

## Nach deiner ersten Verbindung

Verbunden zu sein heißt nicht, senden zu können.

Ein Knoten verlässt das Werk ohne eingestellte LoRa-Region, und er sendet erst, wenn du eine Region setzt. Beim ersten Verbinden mit einem solchen Knoten öffnet die App eine geführte Einrichtung. Der Reiter **Verbinden** zeigt außerdem eine Karte **Region festlegen**, die sie wieder öffnet. Die Einrichtung beginnt mit einer Einführung (**Weiter** oder **Nicht jetzt**, um sie zu verlassen) und führt dich dann durch vier Auswahlen, bevor eine Zusammenfassung kommt:

1. **Region.** Suche in der Liste nach der Region, in der du dich befindest. Die App schlägt die vor, die zu deinen Sprach- und Regionseinstellungen passt. Bestätige sie oder wähle eine andere. **Weiter** bleibt gesperrt, bis eine Region gewählt ist.
2. **Voreinstellung.** Die Modemvoreinstellung legt Reichweite und Geschwindigkeit des Mesh fest, und alle im Mesh verwenden dieselbe. **Speichern** schreibt Region und Voreinstellung zusammen. Mit Firmware älter als 2.8 startet der Knoten nach dem Speichern neu, und die Einrichtung läuft weiter, sobald die Verbindung wieder steht.
3. **Name.** Gib die Namen ein, die andere in ihren Knotenlisten und auf ihren Karten sehen. Bietet die Firmware es an, hat die Seite außerdem eine **Statusnachricht**. **Speichern** schreibt die Namen, und **Überspringen** geht weiter, ohne etwas zu speichern. Lizenzierte Funkamateure überspringen diese Seite.
4. **Mesh in der Nähe.** Hat ein Knoten das Modul [Mesh-Leuchtfeuer](discovery#mesh-leuchtfeuer), aktiviere **Leuchtfeuer abhören**, um Einladungen von Meshes in der Nähe zu empfangen. Tippe dann bei einem, von dem du gehört hast, auf **Beitreten** oder **Kanal hinzufügen**.

Die Einrichtung schreibt nur auf den Knoten, mit dem du verbunden bist, und nur solange diese Verbindung besteht. Schließt du die Einrichtung, öffnet die App sie für diesen Knoten nicht von selbst wieder. Ist die Region gesetzt, wird die Karte nicht mehr angezeigt. Der Bereich **Einstellungen** hat eine Zeile für deinen eigenen Knoten. Sie lautet **Funk einrichten**, bis die Region gesetzt ist, danach **Funkeinstellungen bearbeiten**.

Ist die Region gesetzt, warnt dich der Reiter außerdem, wenn der Knoten nur empfängt. Dann erscheint eine Karte **Senden ist deaktiviert** mit dem Text: „Dieses Gerät kann empfangen, sendet aber nichts über LoRa.“ Tippe darauf, um den LoRa-Bildschirm zu öffnen und **Senden aktiviert** wieder einzuschalten. Eine nicht gesetzte Region verhindert das Senden ohnehin. Deshalb nennt die App das zuerst und hält die Sendekarte zurück, bis du eine Region gesetzt hast.

Diese Karten erscheinen nur für den Knoten, mit dem du verbunden bist, wenn er nicht im verwalteten Modus ist und seine Einstellungen beschreibbar sind.

Weitere Informationen findest du unter [Einstellungen – Funk & Benutzer](settings-radio-user#lora-konfiguration).

### Transparenter Modus

Ein Knoten im transparenten Modus ist das Funkgerät für ein anderes Programm, etwa meshtasticd. Er leitet rohe LoRa-Rahmen an dieses Programm weiter und tut sonst nichts. Nachrichten, Positionen, Knotenaktualisierungen und Fernadministration funktionieren deshalb nicht über die App.

Verbindest du dich mit einem Knoten, auf dem der transparente Modus eingeschaltet ist, zeigt die App einen Hinweis mit zwei Auswahlmöglichkeiten:

- **Ausschalten** entfernt den transparenten Modus und lässt alle anderen LoRa-Einstellungen unverändert. Damit hört jedes Programm auf, den Knoten als Funkgerät zu nutzen. Die App meldet Erfolg, sobald der Knoten bestätigt, dass die Einstellung aus ist. Meldet der Knoten weiterhin „an“ oder antwortet er nicht, sagt der Hinweis das und bietet **Erneut versuchen** an.
- **Eingeschaltet lassen** schließt den Hinweis. Eine Karte **Transparenter Modus ist aktiv** bleibt für die restliche Verbindung auf dem Reiter **Verbindungen** stehen. Tippe darauf, um den Hinweis erneut zu öffnen. Der Hinweis erscheint auch beim nächsten Verbinden mit dem Knoten wieder.

Solange der transparente Modus aktiv ist, wird das Nachrichtenfeld durch eine Zeile ersetzt, die sagt, dass Senden ausgeschaltet ist. Ein erneutes Senden oder eine Reaktion wird mit demselben Grund abgelehnt. Eine Antwort, die du in einer Nachrichtenbenachrichtigung eintippst, wird ebenfalls abgelehnt, und die Benachrichtigung sagt, warum.

Du kannst die Einstellung auch unter **Einstellungen → LoRa** in der Karte **Erweitert** für den verbundenen Knoten ändern. Das Ausschalten dort wird genauso bestätigt: Der Hinweis liest die Einstellung zurück und meldet das Ergebnis. Auch das Einschalten wird bestätigt. Das Speichern endet, sobald der Knoten den transparenten Modus als eingeschaltet meldet. Firmware, die den transparenten Modus nicht unterstützt, ignoriert die Einstellung, und das Speichern sagt es dir.

Das Ersetzen deiner Kanäle über einen Link oder QR-Code oder das Importieren einer Konfigurationsdatei lässt den transparenten Modus auf dem Knoten, wie er ist.

## Adaptive Benachrichtigungen

Unter Android 16 und neuer hat **Einstellungen** eine Zeile **Adaptive Benachrichtigungen** direkt über dem Infobereich (neben der Benachrichtigungsverwaltung der App). Sie zeigt eine Sache, die du auswählst, in der Statusleiste und in der Dienstbenachrichtigung:

- **Mesh-Status:** alles über deinen Knoten: die Verbindung, wie viele Knoten online sind, ungelesene Nachrichten, Akku, Laufzeit, Kanalauslastung und Sendezeit, Datenverkehr (gesendet, empfangen, fehlerhaft, Duplikate, weitergeleitet), Rauschpegel und die Auslastung der Hardware: Prozessor (CPU), RAM, Flash, PSRAM und WLAN-Signalstärke (was der Knoten jeweils meldet). Die Statusleiste zeigt die online befindlichen Knoten, etwa `5/12`.
- **Einen Knoten verfolgen:** Akku, Signal, Rolle, Kanalauslastung und Sendezeit, Datenverkehr sowie Prozessor- und Speicherauslastung des gewählten Knotens (was dieser zuletzt gesendet hat), wann er zuletzt gehört wurde, seine Sprünge und seine Entfernung zu deinem Knoten. Die Statusleiste zeigt seinen Akku oder, wenn er keinen meldet, wie lange er zuletzt zu hören war. Wähle den Knoten aus einer Liste, mit Favoriten zuerst, dann die zuletzt gehörten, oder suche ihn nach Namen.

Tippe auf die Zeile, um eine Anzeige zu starten, zur anderen zu wechseln oder sie zu beenden. Es läuft immer nur eine, und sie ist aus, bis du sie startest. In den Details eines Knotens startet **In adaptiven Benachrichtigungen verfolgen** die Verfolgung dieses Knotens direkt.

Solange eine läuft, zeigt die Zeile, was sie anzeigt, und hat eine Schaltfläche **Beenden**. Die Dienstbenachrichtigung selbst hat die Aktion **Adaptive Benachrichtigungen beenden**. Beides beendet sie und lässt das Funkgerät verbunden. Die Benachrichtigung kehrt zu ihrem üblichen Verbindungszustand und den Mesh-Statistiken zurück.

Eine abgebrochene Verbindung lässt sie weiterlaufen und zeigt den Verbindungszustand, bis der Knoten wieder da ist. Trennen, zu einem anderen Knoten wechseln oder den verfolgten Knoten löschen oder ignorieren beendet sie. Sagt die Zeile, dass adaptive Benachrichtigungen für die App ausgeschaltet sind, zeigt Android sie als gewöhnliche Benachrichtigung, bis du sie in den Systemeinstellungen erlaubst.

## Verhalten beim erneuten Verbinden

Die App verbindet sich beim Start wieder mit dem zuletzt gewählten Knoten. Du kannst jederzeit über den Reiter **Verbinden** den Übertragungsweg wechseln.

Ein Knoten bedient nur eine WebSocket-Verbindung gleichzeitig. Übernimmt eine andere App sie („Eine andere App hat die WebSocket-Verbindung dieses Funkgeräts übernommen“), oder schließt der Knoten sie wegen einer zu großen Nachricht, verbindet die App nicht von selbst neu, auch nicht, wenn das Netzwerk zurückkommt. Verbinde dich über den Reiter **Verbinden** erneut, um sie zurückzuholen.

Zum Trennen tippst du auf der Registerkarte **Verbinden** auf die Trennen-Schaltfläche:

![Vom Knoten trennen](../../assets/screenshots/connections_disconnect.png)

## Schnelleinstellungs-Kachel

Unter Android kannst du eine Kachel **MT_SW_APP** zu den Schnelleinstellungen hinzufügen: Zieh das Benachrichtigungsfeld herunter, tippe auf die Bearbeiten-Schaltfläche (Stift) und zieh die Kachel an ihren Platz.

- **Verbunden**: Die Kachel ist an und zeigt den Kurznamen deines Knotens. Tippe darauf, um zu trennen. Das entspricht der Trennen-Schaltfläche auf dem Reiter **Verbinden**.
- **Verbindet**: Die Kachel ist an und zeigt „Verbindet“. Tippe darauf, um abzubrechen.
- **Getrennt** oder **Gerät schläft**: Die Kachel ist aus. Tippe darauf, um dich mit dem zuletzt gewählten Knoten zu verbinden.
- **Kein Gerät ausgewählt**: Tippe auf die Kachel, um den Reiter **Verbinden** zu öffnen und einen Knoten zu wählen.

Trennen vergisst den gewählten Knoten. Nach dem Trennen öffnet die Kachel daher den Reiter **Verbinden**. Lässt Android die App im Hintergrund nicht verbinden, öffnet die Kachel stattdessen die App, und die Verbindung beginnt dort. Auf einem gesperrten Telefon fordert die Kachel dich zuerst zum Entsperren auf.

## Desktop-Verbindungen

Am Desktop (Linux/macOS/Windows) unterstützt die App:
- **Bluetooth (BLE)**: über die Bibliothek Kable. Funktioniert unter macOS, Linux und Windows
- **USB-Seriell**: der wichtigste kabelgebundene Verbindungsweg
- **TCP/IP**: für Knoten im Netzwerk oder [WebSocket](#websocket) mit einer `ws://`-URL

Siehe [Desktop-App](desktop) für plattformspezifische Details und Tastenkürzel.

## Web-Verbindungen

Die Web-App erreicht ein Funkgerät über die Bluetooth- und Seriell-Schnittstellen des Browsers sowie über [WebSocket](#websocket) im Netzwerk. Was sie anbietet, hängt also vom Browser ab:

| Übertragungsweg | Funktioniert in |
|---|---|
| Bluetooth | Chrome, Edge und Opera unter Windows, macOS, ChromeOS und Android. Chrome unter Linux braucht `chrome://flags/#enable-experimental-web-platform-features`. |
| USB-Seriell | Chrome, Edge und Opera auf einem Computer. |
| Netzwerk | Jeder Browser, zu einem Knoten, der die WebSocket-Schnittstelle für Telefone bereitstellt. Ein Browser kann die TCP-Verbindung auf Port `4403` nicht öffnen. |

Das Auswahlfeld zeigt nur die Übertragungswege, die dieser Browser hat. Eine Karte nennt, was fehlt, und welche Browser es haben. Firefox und Safari haben weder Bluetooth noch Seriell, daher bieten sie nur **Netzwerk** an.

- **Bluetooth:** **Bluetooth-Geräte suchen** öffnet die Geräteauswahl des Browsers. Wählst du dort einen Knoten, gilt das als Auswahl, und die App verbindet sofort. Verlangt ein Knoten eine Kopplung, fragt das System nach seiner PIN, der auf dem Bildschirm des Knotens oder seiner festen PIN.
- **USB-Seriell:** Der Browser listet nur die Ports auf, die du dieser Seite erlaubt hast. Ein angestecktes Gerät erscheint deshalb nicht von allein. **Serielles Gerät hinzufügen…** öffnet die Portauswahl des Browsers, gefiltert auf die USB-Seriell-Chips und Platinen, die Mesh-Knoten nutzen, und verbindet mit dem Port, den du wählst. **Alle seriellen Ports anzeigen…** öffnet sie ungefiltert. Eine bekannte Platine erscheint mit ihrem Namen, etwa RAK4631, andere Ports nach ihrem Chip oder ihrer USB-ID.
- **Netzwerk:** **Gerät manuell hinzufügen…** nimmt eine `ws://`- oder `wss://`-URL oder einen nackten Host entgegen. Ein nackter Host auf Port `443` oder `9443`, den Ports, auf denen die Firmware TLS bereitstellt, verbindet mit `wss://`, auf Port `80` mit `ws://`. Auf anderen Ports nutzt er `wss://`, wenn die Seite über `https://` geöffnet wurde, sonst `ws://`. Auf meshtasticd verwende Port `9443`. Dessen einfacher `HTTPPort` lauscht nur auf dem Knoten selbst, außer `HTTPBindAll` ist gesetzt. Eine IPv6-Adresse steht in eckigen Klammern, etwa `[fd00::1]`. Im Browser gibt es keine Netzwerksuche. Eine `wss://`-Adresse braucht zuerst, dass das Zertifikat des Knotens akzeptiert wird. Öffne dafür `https://` mit der Adresse und dem Port des Knotens in einem Tab, etwa `https://192.168.1.50:9443`, und akzeptiere die Warnung. Chrome fragt beim ersten Zugriff einer über `https://` geöffneten Seite auf einen Knoten, ob der Zugriff auf das lokale Netzwerk erlaubt wird. Manche Browser blockieren eine `ws://`-Adresse von einer solchen Seite. Verwende dort deshalb `wss://`. Ein Browser sagt der Seite nicht, warum eine WebSocket-Verbindung fehlschlug. Die Meldung der App listet deshalb auf, was du für die versuchte Adresse prüfen solltest.

## Verwandte Themen

- [Erste Schritte](onboarding): Ersteinrichtung und Berechtigungen beim ersten Start
- [Einstellungen – Funk & Benutzer](settings-radio-user): Bluetooth-, Regions- und Netzwerkkonfiguration
- [Nachrichten & Kanäle](messages-and-channels): deine erste Nachricht senden, sobald der Knoten verbunden ist
- [Knoten](nodes): sehen, wer sonst noch in deinem Mesh ist
- [Desktop-App](desktop): desktopspezifische Verbindungsdetails
- [Unterstützte Geräte](https://meshtastic.org/docs/hardware/devices): vollständige Liste kompatibler Knoten auf meshtastic.org
