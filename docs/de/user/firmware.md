---
title: Firmware-Updates
parent: Benutzerhandbuch
nav_order: 13
last_updated: 2026-12-18
description: Aktualisiere die Firmware deines Knotens über Bluetooth, Wi-Fi oder USB — OTA-Ablauf, Versionskanäle, Prüfungen vor dem Update und Wiederherstellung.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Firmware-Updates

Halte deinen Mesh-Knoten mit der neuesten Firmware auf dem aktuellen Stand, für neue Funktionen, Fehlerbehebungen und Sicherheitsverbesserungen.

## Nach Updates suchen

1. Öffne **Einstellungen** für den verbundenen Knoten und tippe unter **Erweitert** auf **Firmware-Update**. Der Eintrag erscheint nur bei Knoten, die OTA unterstützen.
2. Der Bildschirm öffnet eine Karte für dein Funkgerät: sein Bild und sein Name, die Firmware, die es ausführt, und wie sich die gewählte Version vergleicht: **Aktuell**, **Version X ist verfügbar** oder **Version X ist älter als diese Firmware**, wenn die Installation das Funkgerät auf eine ältere Version zurücksetzen würde. **Erweitert** auf der Karte zeigt das PlatformIO-Ziel und die Architektur, für den Support.
3. Wähle unter der Karte einen Versionskanal. Die Hinweise zur gewählten Version stehen unter der Schaltfläche **Aktualisieren**. Eine neuere Version steht sofort oben und ist vorausgewählt, auch bei MT_SW_FIRMWARE, und neue Boards eines Releases erscheinen ohne App-Update in der Liste.

![Die Funkgerät-Karte mit einem verfügbaren Update](../../assets/screenshots/firmware_radio_card.png)

Die App meldet dir auch, wenn der verbundene Knoten hinter der neuesten stabilen Version zurückliegt. Der Reiter **Verbinden** zeigt eine Karte **Firmware-Update verfügbar** mit der installierten und der stabilen Version, und eine Benachrichtigung sagt dasselbe einmal pro Knoten und Version. Ihre Schaltfläche heißt **Aktualisieren**, wenn die App den Knoten über die aktuelle Verbindung aktualisieren kann, und öffnet den Firmware-Update-Bildschirm mit der ausgewählten stabilen Version. Sie heißt **MT_SW_APP Flasher öffnen**, wenn die App das nicht kann.

## Update-Methoden

Der Firmware-Update-Bildschirm wählt die Methode anhand der Verbindung des Knotens. Seine Schaltfläche **Aktualisieren** trägt das Symbol der Methode: Bluetooth, Wi-Fi oder USB.

| Verbindung | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Netzwerk | — | Wi-Fi OTA | — |
| USB | USB-Dateiübertragung | — | USB-Dateiübertragung |

Wo die Tabelle keine Methode nennt, zeigt der Bildschirm an, dass Firmware-Updates über diese Verbindung nicht unterstützt werden. Verbinde den Knoten auf einem anderen Weg oder nutze den [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) über Bluetooth

Die häufigste Update-Methode für Android-Nutzer:

> ⚠️ **Warnung:** Ein unterbrochenes Firmware-Update kann dazu führen, dass der Knoten nicht mehr startet. Halte Telefon oder Computer in der Nähe und beide Geräte eingeschaltet, bis das Update abgeschlossen ist.

1. Stelle sicher, dass dein Knoten per Bluetooth verbunden ist.
2. Öffne den Firmware-Update-Bildschirm.
3. Wähle **Stabil**, **Alpha**, **Nightly** oder **Lokale Datei** und dann die gewünschte Firmware-Version.
4. Prüfe die Liste **Bevor du aktualisierst, stelle sicher, dass:** über der Schaltfläche: Das Funkgerät ist geladen oder angeschlossen, dein Telefon oder Computer bleibt in der Nähe, und die App bleibt geöffnet, bis sie fertig ist. Über Wi-Fi lautet die zweite Zeile „dein Telefon oder Computer und das Gerät bleiben im selben Netzwerk“, über USB „das Kabel bleibt eingesteckt“.
5. Tippe auf **Aktualisieren**. Das Update startet sofort. Ist **Gerät beim Update löschen** aktiviert, fragt **Löschen und aktualisieren?** vorher nach. Bei **Lokale Datei** heißt die Schaltfläche **Lokale Datei auswählen** und öffnet die Dateiauswahl.
6. Warte, bis das Update abgeschlossen ist. Der Bildschirm nennt den aktuellen Schritt: **Funkgerät wird vorbereitet**, **Firmware wird gesendet**, dann **Funkgerät wird neu gestartet**. Während die App mit dem Funkgerät spricht, zeigt **Details**, was sie gerade tut.

![Die Checkliste über der Schaltfläche Aktualisieren](../../assets/screenshots/firmware_checklist.png)

![Firmware wird gesendet, mit dem Fortschritt der Übertragung](../../assets/screenshots/firmware_sending.png)

Während das Update herunterlädt, verarbeitet, hochlädt oder prüft, bleibt der Bildschirm an. Während eines Updates, auch bei der Bootloader-Prüfung, fragen die Zurück-Taste oder -Geste des Systems und der Pfeil in der oberen Leiste **Update abbrechen?** mit **Abbrechen** und **Weiter**. Ein Knoten mitten im Update bleibt im Update-Modus, bis du es beendest oder wiederherstellst. Du kannst auch auf **Chirpy Hop spielen** tippen, um ein kurzes Lauf-Spiel zu starten: Tippen zum Springen, nach unten wischen zum Ducken. Der Fortschritt des Updates bleibt über dem Spiel sichtbar, und Zurück führt zum Update-Bildschirm zurück. Wenn das Update endet oder fehlschlägt, stoppt das Spiel und bietet **Zurück zum Update** an. Deine Bestpunktzahl wird auf diesem Gerät gespeichert.

![Firmware sucht nach Updates](../../assets/screenshots/firmware_checking.png)

Manche Boards werden mit einem Bootloader ausgeliefert, der kein Bluetooth-Update annehmen kann. Bei diesen zeigt der Bildschirm vor dem Start eine Warnkarte, mit einem Hinweis für das Board, sofern vorhanden. **Für dieses Gerät nicht mehr anzeigen** blendet sie für diesen Knoten aus. Wenn ein Standard-nRF-Bootloader die Geschwindigkeit des Uploads begrenzt, sagt der Bildschirm das während des Uploads und erneut auf dem Erfolgsbildschirm, mit einem Link zum Meshtastic nRF52 Bootloader, der Bluetooth-Updates deutlich schneller macht.

#### Gerät beim Update löschen

Wo die App es anbietet, erscheint über der Update-Schaltfläche ein Schalter **Gerät beim Update löschen**. Er gilt nur für das jeweilige Update und wird nie gespeichert.

| Methode | Was das Löschen bewirkt |
|---|---|
| BLE / Wi-Fi OTA | Setzt das Gerät nach der Prüfung des Updates auf Werkseinstellungen zurück. Alle Einstellungen und die Bluetooth-Kopplung werden entfernt. |
| USB | Löscht den Flash-Speicher des Geräts vollständig und installiert danach die gewählte Firmware neu. |

Für eine lokale Firmware-Datei oder bei einem Wiederherstellungs-Update wird das nicht angeboten; das USB-Löschen läuft über die unten beschriebene Wartungsfolge (Android und Desktop). Über USB wird es nur für nRF52- und RP2040-Knoten angeboten, und wenn die App ein Gerät nicht sicher löschen kann, ist der Schalter mit dem Grund ausgegraut. Danach muss das Gerät wieder eingerichtet und neu gekoppelt werden.

### Unbekannte Hardware: Art wählen

Wenn die App nicht erkennen kann, welche Hardware vorliegt (ein selbstgebautes Board / PRIVATE_HW, oder ein Port bzw. Gerät, das ohne Verbindung ausgewählt wurde), zeigt der Update-Bildschirm die Schaltflächen **ESP32**, **nRF52** und **RP2040**. Die Wahl bestimmt, welcher Installer verwendet wird; danach wählst du deine eigene Datei. Eine Art, die über die aktuelle Verbindung nicht geflasht werden kann, ist ausgegraut. Alle Versionen (per Kabel, wo das System es unterstützt). Ohne Verbindung erscheinen die Schaltflächen erst, nachdem du am Ende der Modellliste **Nicht auf der Liste (DIY oder andere)** gewählt hast. Die Frage und dieser Eintrag erscheinen nur bei der lokalen Datei, da es für ein solches Board nichts zum Herunterladen gibt.

### ESP32 über Bluetooth ohne Verbindung zur App

Ein funktionierender ESP32, der nicht mit der App verbunden ist, kann in der Bluetooth-Geräteliste (Reiter „Anderes Gerät“) ausgewählt, mit seinem Modell angegeben und mit einer Datei geflasht werden. Die App sendet dem Gerät dann direkt den Befehl für den OTA-Modus und schreibt die Datei über Bluetooth.

Das funktioniert nur, wenn das Gerät bereits eine OTA-Partition hat (das hängt davon ab, wie es installiert wurde; die App kann das nicht ändern). Ohne sie lehnt das Gerät ab, und nichts wird verändert. Es funktioniert auch nicht bei einem Gerät mit eingeschaltetem verwalteten Modus. Wenn keine OTA-Partition vorhanden ist, verbinde das Gerät mit einem Kabel und führe in der App eine vollständige Installation durch (Factory- / Full-Datei, auch deine eigene vollständige Datei aus unserer Verteilung). Eine vollständige Installation löscht Einstellungen, Kanäle und Schlüssel, also sichere deine Daten vorher. Danach ist die OTA-Partition vorhanden.

### OTA über Wi-Fi (ESP32 im Netzwerk)

Wenn ein ESP32-Knoten über das Netzwerk statt über Bluetooth verbunden ist, bietet die App **Wi-Fi OTA** an, das dasselbe Update über TCP überträgt:

1. Verbinde dich über das Netzwerk mit dem Knoten (siehe [Verbindungen](connections)).
2. Öffne den Firmware-Update-Bildschirm und wähle eine Version.
3. Tippe auf **Aktualisieren**. Halte den Knoten und dein Telefon oder deinen Computer während der ganzen Übertragung im selben Netzwerk.

Wi-Fi OTA installiert das ESP32-Anwendungsabbild, eine `.bin`-Datei, statt der `.uf2`-Datei, die ein USB-Update verwendet. Die App wählt die richtige Datei aus der Version für dich aus.

#### Erstmals auf einem ESP32 mit MT_SW-Firmware: die vollständige Datei (`-full.bin`)

Ein Update über die Luft (OTA) aus dieser App funktioniert auf einem ESP32 erst, nachdem du einmal eine spezielle vollständige Datei (`-full.bin`) geflasht hast.

- Flashe diese Datei von einer Webseite aus: dem ursprünglichen Web Flasher oder einem anderen. Das Flashen aus dieser App funktioniert nicht.
- **Warnung:** Die Datei löscht alle Einstellungen des Geräts. Erstelle zuerst eine Sicherung der Einstellungen, flashe dann die Datei und stelle danach die Einstellungen wieder her.
- Danach funktioniert jedes weitere Update über Wi-Fi aus dieser App.
- Wenn du die ursprüngliche Firmware bereits mit dem Web Flasher geflasht und die Löschoption verwendet hast, ist das schon erledigt und du kannst sofort aktualisieren.
- Wenn du eine `-full.bin` für dein Gerät brauchst, frag das MT_SW-Team und sag ihm, welche Hardware du hast.

Dieselben Hinweise zeigt der Firmware-Update-Bildschirm, wenn du für einen ESP32 **Lokale Datei** wählst.

### ESP32 über USB (Android und Desktop)

**Auswahl und Werkzeuge:** „Software-Update“ oder „Vollständige Installation“; erweiterte Einstellungen stehen hinter dem Zahnrad.

**ESP32-Werkzeuge (Android und Desktop).** Automatische Sicherung der Einstellungen vor dem Flashen (kann ausgeschaltet werden), Prüfung, ob die Datei zur Partition passt, vollständige Speichersicherung in eine Datei, Chip-Informationen und ein serieller Monitor. Auf einem Gerät nicht getestet. Sicherungen enthalten die Geräteschlüssel, teile sie daher nicht.

**Weitere ESP32-USB-Optionen.** Hinter dem ESP32-Zahnrad: komprimierter Upload (standardmäßig an), Geschwindigkeit bis 921600, feste Adressen für zusätzliche Dateien und Speicherlöschung mit Bestätigung. Die Flash-Größe wird vom Chip gelesen. Auf einem Gerät nicht getestet.

**Saubere Installation aus einer Version über USB.** Ist die vollständige Installation aktiv, lädt die App die `.factory.bin`-Datei des Geräts selbst herunter. Auf einem Gerät nicht getestet.

Verbinde das Gerät mit einem Kabel und verbinde dich über USB. Eine einfache Anwendungsdatei schreibt nur die Anwendung. Factory- und Full-Dateien brauchen „Vollständige Installation“. Der erweiterte Modus erlaubt eine Adresse, weitere Dateien, das Löschen des Flash-Speichers (nur bei vollständiger Installation) und schnelleres Schreiben. iPhone/iPad erlauben das nicht.

### USB-Update in der App

Wenn dein nRF52- oder RP2040-Knoten über **USB/seriell** (statt Bluetooth) verbunden ist, bietet der Firmware-Update-Bildschirm **USB-Dateiübertragung** an. Die App startet das Gerät im Update-Modus neu und zeigt dann **Update über USB** als nummerierte Schritte: Der erste, das Funkgerät in den Update-Modus zu versetzen, ist schon erledigt, und **Laufwerk wählen** fragt nach dem Laufwerk des Geräts; danach schreibt die App die `.uf2`-Datei darauf. Unter Desktop heißt dieser Schritt **Firmware speichern** und speichert die Datei über eine Dateiauswahl. Diese Option erscheint nur bei einer USB/seriellen Verbindung. Über Bluetooth ist sie nicht verfügbar, und ESP32-Knoten haben in der App keinen USB-Update-Weg.

![Update über USB als nummerierte Schritte, so wie der Desktop sie zeigt](../../assets/screenshots/firmware_usb_steps.png)

Die Web-App führt dasselbe Update über Web Serial aus: Sie startet den Knoten im DFU-Modus neu und speichert die `.uf2` über den Speichern-Dialog des Browsers; dort wählst du das DFU-Laufwerk des Knotens. Wo der Browser keinen Speichern-Dialog hat, kommt die Datei stattdessen als Download, und das Update ist erst fertig, wenn du sie auf dieses Laufwerk kopierst. Es ist das einzige Update, das die Web-App anbietet; Bluetooth-Updates und ESP32-Knoten brauchen die Android- oder Desktop-App oder den [Web Flasher](https://flasher.meshtastic.org). Die Versionsliste lädt nur auf Seiten herunter, die der Firmware-Server erlaubt, daher aktualisiert sich eine selbst gehostete Kopie der Web-App aus einer lokalen Datei.

Ein herstellereigener nRF-Bootloader, der als `.zip` geliefert wird (z. B. RAK WisBlock RAK4631), lässt sich nicht auf das Laufwerk kopieren. Nutze das Bootloader-Upgrade der App oder flashe die `.zip` mit einem seriellen DFU-Werkzeug wie `adafruit-nrfutil`. Ein Bootloader, der als `update-....uf2` geliefert wird, **kann** durch Kopieren auf das Laufwerk installiert werden; so funktioniert auch das eigene Bootloader-Upgrade der App. Die App zeigt einen Hinweis, wenn der Weg nur über die serielle Schnittstelle möglich ist.

### Werkseinstellungen löschen und Bootloader-Upgrade

Über eine **USB/serielle** Verbindung können nRF52- und RP2040-Geräte als Teil eines Updates zurückgesetzt werden — das ist die oben auf dieser Seite beschriebene Option **Gerät beim Update löschen**. nRF52-Geräte bieten außerdem **Bootloader aktualisieren**, wenn für das Board ein neuerer Bootloader veröffentlicht ist; RP2040-Geräte nutzen keinen Adafruit-Bootloader und sehen die Option nie. Das Upgrade installiert die auf der Karte genannte Version des [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader).

Beides funktioniert unter Android und Desktop (auf dem Desktop wählst du den Ordner des Geräte-Laufwerks). iPhone/iPad haben sie nicht — nutze dafür den [Web Flasher](https://flasher.meshtastic.org) auf einem Computer.

Wähle vor beidem eine Firmware-Version: Die App blendet beide Optionen aus, bis eine Version gewählt ist, weil die Firmware nach dem Löschen des Geräts bzw. dem Schreiben des neuen Bootloaders neu installiert wird.

Sowohl ein USB-Löschen als auch ein Bootloader-Upgrade schreiben nacheinander zwei Dateien, daher wirst du zweimal gefragt, das Update-Laufwerk des Geräts zu wählen: einmal für das Lösch- oder Bootloader-Abbild, dann noch einmal für die Firmware. Jeder Durchgang zeigt seine nummerierten Schritte. Ein Löschvorgang beginnt, sobald du auf **Laufwerk wählen** tippst und das Laufwerk auswählst; ein Bootloader-Upgrade zeigt zuerst die installierte und die neueste Version, und es wird erst etwas geschrieben, wenn du auf **Bootloader installieren** tippst. **Überspringen** installiert die Firmware ohne ihn.

Die App liest `INFO_UF2.TXT` vom gewählten Laufwerk, um sicherzugehen, dass es wirklich das Update-Laufwerk des Geräts ist, und um das Board zu erkennen, bevor etwas geschrieben wird.

Bei einem Bootloader-Upgrade liest die App außerdem die installierte Bootloader-Version aus `INFO_UF2.TXT` und zeigt sie neben der neuesten Version, bevor etwas geschrieben wird. Wenn die laufende Firmware ihren Bootloader nicht meldet, erscheint die installierte Version erst, wenn das Gerät im Update-Modus neu gestartet wurde. Stimmen beide überein, bleibt der Bootloader unverändert: Tippe auf **Weiter**, um die Firmware neu zu installieren. Andernfalls wähle **Bootloader installieren**, um ihn zu schreiben, oder **Überspringen**, um die Firmware ohne Änderung neu zu installieren.

![Der installierte und der neueste Bootloader, bevor etwas geschrieben wird](../../assets/screenshots/firmware_bootloader_review.png)

Bei nRF52 muss die App vor dem Start bereits wissen, welchen Bluetooth-Stack dein Gerät verwendet, denn sie kann den Bootloader erst lesen, wenn das Gerät neu gestartet ist. Kann sie den Stack nicht bestätigen, verweigert sie das Löschen und verweist dich auf den [Web Flasher](https://flasher.meshtastic.org). Im Web Flasher kann die Wahl des falschen Bluetooth-Stacks dazu führen, dass der Knoten nur noch mit einem Hardware-Programmer wiederherstellbar ist.

Sobald das Laufwerk lesbar ist, hängt das Löschen eines nRF52-Geräts von seinem Bootloader ab:

- **Neuere Bootloader löschen sich selbst.** Ein Bootloader, der in `INFO_UF2.TXT` die Unterstützung für Werkseinstellungen-Löschen ankündigt (OTAFIX 2.4 und neuer), nimmt eine einzige, boardunabhängige Löschdatei an. Der Bootloader entfernt selbst deine Einstellungen, Kanäle, Schlüssel und die gespeicherte Knotenliste, lässt die installierte Firmware unangetastet und erscheint nach ein oder zwei Sekunden wieder als Update-Laufwerk für die Firmware-Datei. Auf diesem Weg gibt es keine Bluetooth-Stack-Auswahl, die falsch sein könnte.
- **Ältere Bootloader brauchen ein Löschen, das zum Bluetooth-Stack passt.** Dann schreibt die App ein kleines Löschprogramm, das zum Bluetooth-Stack deines Geräts passt, und startet es über den seriellen Port. Meldet das Laufwerk einen anderen Stack als erwartet, verweigert die App das, statt zu raten.

Die App wählt den Weg anhand dessen, was das Laufwerk meldet; du wählst ihn nicht.

Wie über Bluetooth fragt **Bootloader aktualisieren** nach, welcher Bootloader installiert werden soll (siehe unten), und was danach zurückgespielt wird: **deine eigene .uf2-Datei** oder die offizielle Version, die erst nach einer Warnung und nur auf deine Wahl geschrieben wird.

### Bootloader-Version und Upgrade über Bluetooth

Ein nRF52-Knoten mit einer Firmware, die ihre Bootloader-Version meldet, zeigt sie während des Betriebs an. Die Gerätekarte auf dem Firmware-Bildschirm zeigt dann eine Zeile **Bootloader** mit der neuesten Version daneben, unabhängig von der Verbindung. Alle Bootloader vor 2.6.0 melden denselben Wert, daher steht dort **Bootloader: älter als 2.6.0**. Ein Knoten, der keine Version meldet, zeigt keine Zeile.

Der Bildschirm bietet **Bootloader aktualisieren** über Bluetooth an, wenn alle diese Bedingungen erfüllt sind:

- der Knoten ist über Bluetooth verbunden

Nach dem Tippen auf die Schaltfläche wählst du, **welchen Bootloader** du installieren willst:

- **Neueste Version** (Standard). Ist sie auf dem Gerät schon vorhanden, wird nichts geschrieben.
- **Andere Version**, auch ältere, aus der Versionsliste, die aus dem Internet gelesen wird; der Download wird anhand seiner Prüfsumme kontrolliert.
- **Eigene Bootloader-Datei**: `.zip` über Bluetooth, `.uf2` über USB.

Das zuletzt heruntergeladene Bootloader-Paket bleibt in der App: Dasselbe kann ohne Internet erneut installiert werden, und die Versionsliste vom letzten Download bleibt verfügbar. Die ursprüngliche Firmware wird weiterhin aus dem Internet geladen.

Auf dem Update-Bildschirm behalten **Gespeicherte Bootloader** Pakete für bis zu 5 Modelle (eine Version pro Modell) für Orte ohne Internet. Ein gespeichertes Paket wird automatisch verwendet. Erscheint eine neuere Version, lädt **Aktualisieren** sie für die gespeicherten Modelle herunter, **Ersetzen** tauscht ein Modell gegen ein anderes aus und **Löschen** gibt einen Platz frei. Bring deine eigene Firmware-Datei mit.

Beim Speichern wählst du **Modell und Version**. Erscheint eine neuere Version, fragt der Update-Bildschirm, ob sie für alle gespeicherten Modelle, nur für eines oder gar nicht heruntergeladen werden soll. **Bootloader von Hand** (ein selbstgebautes nRF52-Board oder eines ohne bekanntes Modell) lässt dich Modell und Version wählen, einmal herunterladen oder speichern und mit deiner eigenen Firmware-Datei installieren. Der Modellname wird dann nicht geprüft: Eine falsche Wahl kann das Gerät unbrauchbar machen.

**nRF per Kabel** (Android und Desktop): Bei einem nRF52-Gerät, verbunden oder aus der Liste ausgewählt, bietet der Update-Bildschirm **Bootloader aktualisieren** und **Löschen** (nur löschen oder löschen und Firmware installieren) an. Die App startet das Gerät selbst im Update-Modus neu (verbunden oder aus der Portliste gewählt); erscheint kein Laufwerk, drücke zweimal RESET. Wähle dann das Laufwerk. Über Bluetooth kann ein Bootloader auch auf einem Gerät installiert werden, das ohne Verbindung ausgewählt wurde (**Bootloader aktualisieren**).

**nRF52-Löschung über Bluetooth (alle Versionen).** Die Schaltfläche **Löschen** funktioniert auch über Bluetooth, auch auf iPhone/iPad und ohne Internet: Die App sendet ihr eigenes kleines Programm, das bei einem nRF52840 Einstellungen, Kanäle, Schlüssel, die Knotenliste und Kopplungen entfernt und danach die Firmware installiert oder das Gerät im Update-Modus lässt. Der Bootloader wird nicht angetastet; der externe Speicher wird nicht gelöscht. Vor jedem Löschen (auch per Kabel) fragt die App ein zweites Mal nach, und du musst ein Kästchen ankreuzen. Nicht auf einem Gerät getestet.

Update: Ein Neustart des Geräts während eines Schreibvorgangs aufs Laufwerk wird nicht mehr als Fehler gemeldet; stattdessen gibt es einen Hinweis, das USB-Kabel während eines Bootloader-Updates abzuziehen. Luftqualität: VOC- und NOx-Indizes.

Bis zu 5 offizielle Firmware-Versionen können unter dem Zahnrad des Update-Bildschirms für den Einsatz im Feld gespeichert werden; per Kabel bietet die App an, die Firmware nach dem Bootloader zu installieren.

Löschdateien werden zusammen mit den Bootloadern unter dem Zahnrad gespeichert.

Der Bildschirm hat eine Schaltfläche **Bootloader aktualisieren**; Modell und Version von Hand wählst du in deren Fenster (sofort über Bluetooth). **Löschen** ist ausgegraut, wenn sie nicht verwendet werden kann.

Über Bluetooth startet die Schaltfläche **Bootloader aktualisieren** das Gerät selbst im Update-Modus neu (alle Versionen).

Gespeicherte Bootloader öffnest du über das **Zahnrad** in der oberen Leiste des Update-Bildschirms, mit jedem Gerät (auch ESP32) oder ganz ohne Gerät.

**Warnung:** Ein falscher, beschädigter oder älterer Bootloader kann das Gerät dauerhaft unbrauchbar machen. Eine andere Version oder eine eigene Datei braucht „Ich verstehe das Risiko“. Die App kann nicht prüfen, ob deine eigene Datei zum Board passt.

Die App fragt außerdem, was nach dem Bootloader installiert werden soll: **deine eigene OTA-.zip-Datei** oder die Originalversion. Die Originalversion wird nur installiert, wenn du sie auswählst, nach einer Warnung, dass andere Firmware (z. B. MT_SW_FIRMWARE) einige Funktionen verlieren würde. Läuft auf dem Gerät eine neuere Firmware als die offiziellen, wird nur deine eigene Datei angeboten.

Ziehe vor dem Start das USB-Kabel ab. Ist ein Kabel angeschlossen, erscheint der neue Bootloader als Update-Laufwerk und nicht über Bluetooth, und die App kann die Firmware nicht senden.

Die App sendet den neuen Bootloader über Bluetooth und installiert danach deine Datei oder die Originalversion, weil das Schreiben des Bootloaders diese löscht. Das ganze Upgrade dauert etwa 10 Minuten. Danach zeigt die Zeile **Bootloader** die neueste Version.

Vor dem Schreiben prüft die App den Download und liest den Boardnamen aus dem Bootloader. Schlägt die Prüfung des Pakets fehl, wird nichts geschrieben. Über Bluetooth funktioniert das Upgrade nur bei einem Bootloader, der Legacy DFU verwendet. Bei jedem anderen bricht das Update ab, ohne etwas zu schreiben, und die App versucht, den Knoten zu seiner Firmware zurückzubringen. Bleibt er im Update-Modus, siehe [Update hängt](#update-hängt). Nennt der Bootloader ein anderes Board oder keines, wird nichts geschrieben und der Knoten startet mit seiner Firmware neu.

Ein Knoten, der nach dem Schreiben des Bootloaders nicht über Bluetooth zurückkommt, kann auf zwei Wegen fertiggestellt werden: Installiere die Firmware vom Update-Laufwerk über USB, oder ziehe das Kabel ab, setze den Knoten zurück und nutze **Firmware-Update fortsetzen** im Reiter **Verbinden**.

### Was der nRF52-Bootloader macht

Ab Version 2.6.0 des Meshtastic nRF52 Bootloader geschieht Folgendes, solange das Update-Laufwerk aktiv ist:

- **Sicherung.** `CURRENT.UF2` auf dem Laufwerk ist eine Kopie der installierten Firmware. Kopiere sie herunter, um eine Sicherung zu haben, oder zurück auf das Laufwerk, um neu zu installieren.
- **Bildschirm.** Auf einem Knoten mit Bildschirm zeigt der Titel BOOTLOADER, ERASE, WRONG FILE oder NO FIRMWARE, und ein Fortschrittsbalken zeigt das Kopieren.
- **Fehlerbericht.** Nach einem Fehler speichert der Bootloader ihn einmal, und die App zeigt **Bootloader meldet einen Fehler:** mit den Werten `id`, `pc` und `info`, wenn sie das Laufwerk beim ersten Mal während eines USB-Updates liest.
- **Falsche Datei.** Eine Firmware-Datei, die das Board nicht annehmen kann, wird als WRONG FILE abgelehnt.
- **Unterbrochenes Kopieren.** Wird das Kabel während des Kopierens abgezogen, hat der Knoten keine Firmware. Stecke ihn wieder ein und kopiere die Firmware noch einmal.
- **Leerlauf.** Nach 6 Minuten ohne Update-Aktivität startet ein Knoten mit Firmware diese. Ein Knoten ohne Firmware wartet weiter.
- **Boards mit einer Taste.** Das T1000-E und das MeshTracker X1 haben keine Reset-Taste. Halte beim Einschalten des Knotens die Taste etwa 3 Sekunden gedrückt, um den Update-Modus zu öffnen. Werfe das Laufwerk am Computer aus, um ohne Kopieren einer Datei zu beenden. Das USB-Update der App braucht keine Taste.

### Weitere Flash-Möglichkeiten

Für die Wiederherstellung oder wenn weder OTA noch das USB-Update in der App verfügbar ist:
- Nutze den [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Oder das [Meshtastic CLI-Werkzeug](https://meshtastic.org/docs/getting-started/flashing-firmware) auf dem Desktop

## Versionskanäle

| Kanal | Beschreibung |
|-------|-------------|
| Stabil | Empfohlen für die meisten Nutzer; geprüfte Versionen |
| Alpha | Vorab-Versionen; können Fehler enthalten |
| Lokale Datei | Flashe eine Firmware-Datei, die du selbst auswählst, statt einer heruntergeladenen Version. Die Schaltfläche heißt **Lokale Datei auswählen**, und die App bittet dich, den Dateinamen vor dem Flashen zu bestätigen |

## Checkliste vor dem Update

Vor dem Update:
- [ ] Akku über 50 %, empfohlen. Die App selbst startet ein Update nur dann nicht, wenn der Knoten 10 % oder weniger meldet
- [ ] Eine stabile Verbindung über die Methode, mit der du aktualisierst: Bluetooth, Wi-Fi oder USB
- [ ] Notiere deine aktuellen Einstellungen (sie können bei Hauptversionswechseln zurückgesetzt werden)
- [ ] Prüfe die Versionshinweise auf Änderungen, die nicht abwärtskompatibel sind
- [ ] Aktualisiere die MT_SW-App selbst, vor oder zusammen mit den Firmware-Updates, damit alles zusammenpasst

## Nach dem Update

Nachdem die Firmware geschrieben wurde, prüft die App das Update und wartet, bis das Gerät wieder online ist:

![Funkgerät wird neu gestartet, während die App auf die erneute Verbindung wartet](../../assets/screenshots/firmware_verifying.png)

Sobald das Update erfolgreich war:
- Der Knoten startet automatisch neu
- Die Bluetooth-Verbindung wird wiederhergestellt
- Prüfe, ob deine Einstellungen noch vorhanden sind
- Bestätige die neue Version auf der Funkgerät-Karte oben im Firmware-Update-Bildschirm — sie wird auch auf der Detailseite des Knotens und im Bildschirm Verbindungen angezeigt

![Firmware-Update erfolgreich](../../assets/screenshots/firmware_success.png)

## Fehlerbehebung

### Update hängt

Wenn das Update eingefroren scheint:
- Gib ihm eine Minute. Nachdem das Abbild geschrieben wurde, wartet die App bis zu **60 Sekunden**, bis der Knoten zurückkommt und seine neue Version meldet, daher ist eine Pause beim Prüfschritt normal.
- Ist er danach immer noch hängen geblieben, schalte den Knoten aus und wieder ein.
- Versuche das Update erneut.

Die Meldung **Zeitüberschreitung bei der Prüfung. Das Gerät hat sich nicht rechtzeitig wieder verbunden.** bedeutet, dass das Abbild geschrieben wurde, der Knoten aber nicht innerhalb dieses Zeitfensters zurückkam. **Erneut versuchen** wartet wieder auf den Knoten, ohne etwas zu schreiben, und **Fertig** schließt den Bildschirm. Kehrt der Knoten immer noch nicht zurück, schalte ihn aus und wieder ein, öffne dann den Firmware-Update-Bildschirm erneut und prüfe die Version auf der Funkgerät-Karte, bevor du das Update wiederholst.

### Das Update wurde nicht abgeschlossen

Wenn ein Update stoppt, zeigt der Bildschirm **Das Update wurde nicht abgeschlossen** mit dem, was als Nächstes zu tun ist. Ist die einzige Erklärung ein technischer Fehler, steht dort, dass das Update vor dem Ende abgebrochen ist, und **Details** zeigt diesen Fehler. **Erneut versuchen** prüft den Knoten noch einmal; hat ein Bluetooth-Update ihn im Update-Modus warten lassen, bietet der Bildschirm stattdessen das Wiederherstellungs-Update an.

![Fehler beim Firmware-Update](../../assets/screenshots/firmware_error.png)

### Dein Funkgerät ist nicht in den Update-Modus gewechselt

Ein nRF52-Funkgerät mit einem Bootloader vor 2.6.0 startet oft direkt wieder seine Firmware, wenn ein Bluetooth-Update es bittet, im Update-Modus zu warten. Der Bildschirm sagt das, wenn alle diese Bedingungen zutreffen: Das Funkgerät hat die Neustart-Anforderung des Bluetooth-Updates angenommen, danach hat kein Scan es im Update-Modus gefunden, sein Bootloader ist älter als 2.6.0 oder nicht gemeldet, und die App hat einen neueren Bootloader für dieses Board. Aktualisiere den Bootloader über USB und versuche dann das Bluetooth-Update erneut: Verbinde unter Android das Funkgerät mit einem Kabel mit der App und tippe bei **Firmware-Updates** auf **Bootloader aktualisieren**; am Computer folge [Update the nRF52 bootloader](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), die Anleitung öffnet sich über **Mehr erfahren**. Ist der Bootloader bereits aktuell, vergiss das Funkgerät in den Bluetooth-Einstellungen des Telefons, koppele es neu und versuche es erneut: Eine veraltete Kopplung kann es ebenfalls daran hindern, in den Update-Modus zu wechseln.

### Funkgerät startet nach dem Update nicht

Ein Bluetooth-Update, das mittendrin stoppt, kann den Knoten im Bootloader-Modus warten lassen. Während die App getrennt ist, zeigt der Reiter **Verbinden** dann eine Karte **Update abschließen** mit dem Namen des Knotens. Tippe auf **Firmware-Update fortsetzen** und halte den Knoten in der Nähe, damit die App ihn erneut flashen kann, oder schließe die Karte, wenn das Update nicht vom Telefon aus abgeschlossen werden kann.

Hat die App gemeldet, dass das Bluetooth-Update nicht abgeschlossen werden konnte, folge der Anweisung der App: Verbinde den Knoten über USB und speichere die Firmware auf seinem Update-Laufwerk. Ein serielles DFU-Werkzeug wie `adafruit-nrfutil` funktioniert ebenfalls vom Computer aus. Ein Standard-nRF-Bootloader kann ein unterbrochenes Update über die Luft nicht zuverlässig abschließen.

Auf dem Meshtastic nRF52 Bootloader 2.6.0 und neuer kann ein abgebrochenes Bluetooth-Update neu beginnen, und wo der Knoten wartet, hängt von seiner Stromversorgung ab:

- Am Akku wartet er auf das Bluetooth-Update, sodass **Firmware-Update fortsetzen** ihn erreichen kann.
- Am Computer angeschlossen zeigt er NO FIRMWARE und erscheint als Update-Laufwerk, nicht über Bluetooth. Kopiere die `.uf2`-Firmware deines Boards auf das Laufwerk oder nutze den [Web Flasher](https://flasher.meshtastic.org). Ziehe das Kabel ab, um über Bluetooth fortzusetzen. Das USB-Update der App kann hier nicht starten.

Andernfalls, wenn dein Knoten nicht startet:
1. Versuche eine Verbindung per USB an einem Computer
2. Nutze den Web Flasher im Wiederherstellungs-/DFU-Modus
3. Flashe eine bekannt funktionierende Firmware-Version
4. Prüfe den Discord des ursprünglichen Projekts auf gerätespezifische Wiederherstellungsschritte

### Kompatibilitätswarnungen

Beim Verbinden vergleicht die App die Firmware des Knotens mit zwei Schwellen und reagiert bei jeder anders:

| Firmware-Version | Was du siehst | Was passiert |
|---|---|---|
| Unter **2.3.15** | **Firmware-Update erforderlich.** | Die App trennt die Verbindung zum Knoten. Mit so alter Firmware arbeitet sie nicht. |
| **2.3.15** bis unter **2.5.14** | **Firmware-Update erforderlich** | Der Knoten bleibt verbunden, aber der Dialog blockiert den Rest der App, bis die Firmware aktualisiert ist. Er nennt die installierte, die mindestens nötige und die neueste stabile Version. **Firmware aktualisieren** öffnet den Firmware-Update-Bildschirm; **Trennen** trennt den Knoten. |
| **2.5.14** oder neuer | Nichts | — |

Eine Versionszeichenfolge, die die App nicht lesen kann, wird ignoriert statt als zu alt behandelt, damit ein vorübergehender Lesefehler nie einen funktionierenden Knoten trennt.

## Verwandte Themen

- [Verbindungen](connections) — erneutes Verbinden nach einem Firmware-Update
- [Anleitung zum Flashen der Firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — vollständige Anleitung zum Flashen auf meshtastic.org
- [Unterstützte Geräte](https://meshtastic.org/docs/hardware/devices) — Firmware-Kompatibilität je Gerät prüfen, auf meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — häufige Fragen auf meshtastic.org
