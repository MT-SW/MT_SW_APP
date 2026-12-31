---
title: Nachrichten & Kanäle
parent: Benutzerhandbuch
nav_order: 3
last_updated: 2026-12-30
description: Nachrichten senden und empfangen, Kanäle verwalten, Verschlüsselung einrichten, Unterhaltungen durchsuchen sowie Schnellchat, Reaktionen und Nachrichtenaktionen nutzen.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Nachrichten & Kanäle

MT_SW unterstützt zwei Kommunikationsarten: **Kanal-Rundnachrichten** und **Direktnachrichten**.

## Kanäle

Kanäle sind gemeinsame Kommunikationsgruppen. Alle Knoten, die mit demselben Kanalschlüssel eingerichtet sind, können auf diesem Kanal Nachrichten lesen und senden.

### Standardkanal

Jeder Mesh-Knoten kommt mit dem Standardkanal **LongFast**. Er ist mit einem bekannten Standardschlüssel verschlüsselt, daher kann ihn jeder lesen, der dasselbe Preset verwendet.

### Kanalsicherheit

Jeder Kanal hat ein Schloss-Symbol, das zeigt, wie gut er geschützt ist. Tippe auf das Symbol, um dieselbe Erklärung direkt in der App zu sehen.

| Symbol | Bedeutung |
|--------|-----------|
| Grünes geschlossenes Schloss | Der Kanal ist sicher verschlüsselt, mit einem AES-Schlüssel mit 128 oder 256 Bit. |
| Gelbes offenes Schloss | Der Kanal ist nicht sicher verschlüsselt — er verwendet gar keinen Schlüssel oder einen bekannten Ein-Byte-Schlüssel — und überträgt keinen genauen Standort. |
| Rotes offenes Schloss | Nicht sicher verschlüsselt, und der Kanal überträgt genaue Standortdaten. |
| Rotes offenes Schloss mit Warnabzeichen | Nicht sicher verschlüsselt, überträgt genaue Standortdaten und leitet diese Daten über MQTT ins Internet weiter. |

Allein die Schlüssellänge ändert das Symbol nicht: Ein 128-Bit- und ein 256-Bit-Schlüssel zeigen beide das grüne Schloss.

> 🔒 **Sicherheit:** Richte für private Kommunikation immer einen eigenen PSK ein. Der Standardkanal ist bewusst offen, damit neue Nutzer das Mesh finden können. Für alles Vertrauliche solltest du aber einen eigenen verschlüsselten Kanal anlegen.

### Kanal hinzufügen

1. Verbinde dich mit deinem Knoten. Die Zeile **Kanäle** bleibt ausgegraut, bis die App eine Verbindung hat — siehe [Verbindungen](connections).
2. Gehe zu **Einstellungen** und tippe unter **Konfiguration** auf **Kanäle**.
3. Tippe auf die Schaltfläche **+**, um einen Kanal hinzuzufügen. Der Editor öffnet sich mit dem neuen Eintrag.
4. Lege den Kanalnamen und den **PSK** fest und wähle, ob der Kanal MQTT-Uplink und -Downlink nutzt. Beim Benennen eines neuen Kanals erzeugt die App für dich einen frischen 256-Bit-Schlüssel. Das Aktualisierungssymbol neben **PSK** erzeugt einen weiteren.
5. Tippe auf **Speichern**, um den Editor zu schließen. Die Änderung existiert bis dahin nur auf deinem Telefon.
6. Tippe unten in der Kanalliste auf **Senden**, um die Änderungen auf den Knoten zu schreiben. **Abbrechen** oder das Verlassen des Bildschirms ohne Tippen auf **Senden** verwirft sie.
7. Optional: Teile die Kanäle mit den Personen, die Zugriff brauchen — siehe [Kanäle teilen und importieren](#kanäle-teilen-und-importieren).

Tippst du auf einen bestehenden Kanal, öffnet sich derselbe Editor. Dort kannst du den Namen, den PSK, MQTT-Uplink und -Downlink sowie die Genauigkeit der Position ändern. Bei einem Kanal, der nicht sicher verschlüsselt ist, ist **Genauer Standort** deaktiviert, und der Genauigkeitsschieber stoppt bei 15 Bit. Ab Firmware 2.7.13 hat der Editor außerdem **Am Funkgerät stummschalten** für deinen eigenen Knoten und über Fernadministration. Dadurch werden die Summer-, LED- und Bildschirmwarnungen des Kanals am Funkgerät stummgeschaltet, ebenso seine Benachrichtigungen in jeder verbundenen App, außer bei einer kritischen Warnung oder einer Nachricht, die dich erwähnt. Eine Nachricht mit einem Glockenzeichen löst trotzdem die Glockenwarnungen des Funkgeräts aus, wenn diese aktiv sind. Auf dem Tab **Nachrichten** zeigt so ein Kanal das Stummschalt-Symbol, und sein Dialog **Benachrichtigungen stummschalten** sagt, dass er am Funkgerät stummgeschaltet ist. Ein geteilter Kanalcode überträgt nie eine Stummschaltung, und ein Import behält die Stummschaltungen, die die App zuletzt von deinem Knoten gelesen hat. Jede Änderung auf diesem Bildschirm — Hinzufügen, Bearbeiten, Löschen oder das Verschieben eines Kanals in eine neue Reihenfolge — wartet wie bei den anderen Änderungen auf **Senden**.

### Kanäle teilen und importieren

Tippe auf dem Bildschirm **Kanäle** auf **Kanäle teilen**, um einen QR-Code und einen Link für die Kanäle deines Knotens anzuzeigen. Auf Android hängt das Teilen des Links auch den QR-Code als Bild an. Auf dem Desktop speichert **QR-Code speichern** den Code als PNG, so wie es auch in einem Browser geschieht, der keinen Text teilen kann. Lege vor der Weitergabe fest, was der Code auf dem Knoten der anderen Person bewirkt:

- **Ersetzen** überschreibt jeden Kanal auf ihrem Knoten mit deinen und übernimmt deine LoRa-Einstellungen.
- **Hinzufügen** behält ihre Kanäle und LoRa-Einstellungen und hängt deine an.

Auf einem Android-Telefon mit Bluetooth druckt **Etikett drucken** in diesem Dialog den Code als Kanaletikett auf einem Etikettendrucker Niimbot D110 oder B1. Das funktioniert genauso wie ein [Kontakt, der als Namensschild gedruckt wird](nodes#namensschild-drucken). Das Etikett nennt den ersten Kanal, dessen Region und Preset und sagt, ob das Scannen Kanäle hinzufügt oder ersetzt. Eine Gruppe von Kanälen, deren QR-Code für das Scannen vom Etikett zu dicht wäre, wird nicht gedruckt. Teile dann weniger Kanäle, um ein Etikett zu drucken.

Um die Kanäle einer anderen Person zu übernehmen, nutze die Importschaltfläche auf demselben Bildschirm: **Geteilten Kanal-QR-Code scannen**, **Geteilte Kanal-URL eingeben** oder auf einem Telefon mit NFC **Geteilte Kanäle per NFC scannen**. Der Dialog **Kanäle importieren** listet die eingehenden Kanäle. Ein Code, der mit **Ersetzen** erstellt wurde, öffnet sich mit ausgewähltem **Ersetzen**, ein mit **Hinzufügen** erstellter Code bietet nur **Hinzufügen** an. Die Steuerung **Ersetzen** und **Hinzufügen** wählt nur den Modus. Auf deinem Knoten ändert sich erst etwas, wenn du auf **Kanäle ersetzen** oder **Kanäle hinzufügen** tippst. Ein Kanal, der Nachrichten von oder zu MQTT weiterleitet oder deinen Standort teilt, sagt das in seiner Zeile.

- **Ersetzen** entfernt die Kanäle auf deinem Knoten und listet dann jede LoRa-Einstellung auf, die sich ändert. Änderungen beim Senden und Empfangen, etwa das Ausschalten des Sendens, stehen zuerst in einer eigenen Gruppe.
- **Hinzufügen** behält die Kanäle und LoRa-Einstellungen deines Knotens, lässt dich die eingehenden Kanäle auswählen, die du willst, und zeigt, wie viele Kanalplätze belegt sind. Passt die Auswahl nicht, sagt eine Zeile, wie viele neue Kanäle du abwählen musst. Nur wenn dein Knoten voll ist, kannst du einen bereits vorhandenen Kanal abwählen, um Platz zu schaffen. Eine rote Zeile sagt dann, wie viele deiner Kanäle entfernt werden. Ein eingehender Kanal mit demselben Namen wie einer deiner Kanäle, aber einem anderen Schlüssel, wird in seiner Zeile markiert.

Der Titel sowie die Schaltflächen **Abbrechen** und Bestätigen bleiben sichtbar, während die Liste scrollt. Schlägt der Import fehl, etwa weil der Knoten getrennt wurde, zeigt eine Meldung das mit einer Schaltfläche **Erneut versuchen**. Solange die App die Kanäle deines Knotens nicht gelesen hat, sagt der Dialog das, und keine der Bestätigungsschaltflächen lässt sich antippen.

Ein Kanallink, der aus einer anderen App in MT_SW geteilt wird, öffnet für sich allein denselben Dialog **Kanäle importieren**. Anderer geteilter Text öffnet sich als Nachricht zum Senden.

### Archivierte Kanäle

Eine Unterhaltung gehört zu dem Kanal, auf dem sie geführt wurde, nicht zu dem Platz, den dieser Kanal belegte. Verlässt ein Kanal deinen Knoten — du scannst einen anderen Kanal-QR-Code, ersetzt den Schlüssel eines Kanals oder wechselst das Modem-Preset —, wird seine Unterhaltung **archiviert**. Sie wird weder gelöscht noch in das übernommen, was den Platz einnimmt.

Eine archivierte Unterhaltung:

- bleibt in der Liste **Kanäle** unter dem Namen, den der Kanal hatte, unterhalb der Kanäle deines Knotens, mit einem Verlaufssymbol markiert;
- behält ihren vollständigen Nachrichtenverlauf, der wie gewohnt durchsuchbar ist;
- ist nur lesbar — du kannst nicht senden, antworten oder reagieren, weil der Kanal nicht mehr auf dem Knoten ist, über den gesendet werden könnte, und er wird nicht als Ziel zum Teilen angeboten;
- kehrt automatisch zurück, wenn du genau diesen Kanal erneut hinzufügst, und bringt seine Nachrichten zurück in den aktiven Platz.

Auch das Wechseln des Modem-Presets archiviert den Kanal: Das Preset ist Teil der Identität eines Standardkanals. **LongFast** und **MediumFast** sind deshalb verschiedene Kanäle, obwohl sich weder Name noch Schlüssel geändert haben. Das Ändern nur der Region archiviert nichts.

Um eine archivierte Unterhaltung endgültig zu entfernen, wische sie in der Unterhaltungsliste nach links, oder halte sie gedrückt und lösche sie in der Aktionsleiste.

## Direktnachrichten

Direktnachrichten (DMs) gehen an einen bestimmten Knoten. Wenn beide Knoten den öffentlichen Schlüssel des anderen haben, verschlüsselt dein Knoten die Nachricht mit dem öffentlichen Schlüssel des anderen Knotens. So kann niemand sonst im Mesh sie lesen, auch nicht Knoten, die deinen Kanal teilen. Ein lizenzierter (Ham-)Knoten verschlüsselt nie: Seine Direktnachrichten gehen unverschlüsselt hinaus und sind für jeden in Reichweite lesbar, und nur ein lizenzierter Knoten nimmt sie an.

Sofern dein Knoten nicht lizenziert ist, muss er den öffentlichen Schlüssel des anderen Knotens bereits haben, bevor er eine DM senden kann. Schlüssel reisen in den Knoteninformationen, die Knoten regelmäßig senden. Der Schlüssel kommt deshalb meist von selbst an, sobald du von diesem Knoten gehört hast. Bis dahin verweigert ein Knoten, der ein eigenes Schlüsselpaar hat (der Standard), das Senden, statt auf die Kanalverschlüsselung zurückzufallen. Die Nachricht zeigt dann **Empfängerschlüssel nicht verfügbar**.

Eine Unterhaltung mit öffentlichem Schlüssel trägt in ihrer oberen Leiste ein Verschlüsselungssymbol. Ein grünes geschlossenes Schloss bedeutet, dass die Direktnachricht durch öffentliche Schlüsselverschlüsselung geschützt ist. Ein rot durchgestrichener Schlüssel bedeutet, dass sich der öffentliche Schlüssel des Knotens geändert hat und nicht mehr zu dem passt, den dein Knoten gespeichert hat. Tippe auf das Symbol für die Details. Dieses Symbol beschreibt die Verschlüsselung der Unterhaltung. Es zeigt deshalb die Schlösser bei jeder Firmware-Version und nicht die Abzeichen für signiert oder verifiziert aus der Knotenliste. Eine Antwort, die mit einem Kanalschlüssel statt mit öffentlicher Schlüsselverschlüsselung ankommt, bleibt in derselben Unterhaltung und trägt neben ihren Signaldetails ein gelbes offenes Schloss. Jeder mit diesem Kanalschlüssel kann sie lesen. Halte die Nachricht gedrückt, um die Details zu sehen.

### Direktnachricht senden

1. Öffne den Tab **Nachrichten** und wähle eine Unterhaltung aus, oder halte einen Knoten in der Knotenliste gedrückt und wähle **Nachricht**.
2. Tippe deine Nachricht ein und tippe auf **Senden**.

Mit einer Hardwaretastatur sendet Enter die Nachricht, und Umschalt+Enter beginnt eine neue Zeile. Die Enter-Taste der Bildschirmtastatur beginnt immer eine neue Zeile.

### Die Unterhaltungsliste verwalten

Der Tab **Nachrichten** listet deine Unterhaltungen. Jede Zeile zeigt auf einen Blick, was du wissen musst, und du kannst
direkt darauf reagieren:

- **Nicht gesendete Entwürfe bleiben erhalten.** Schreibst du in einer Unterhaltung und gehst weg, ohne zu senden,
  ist der Text noch da, wenn du zurückkommst. Die Zeile zeigt ihn als `Entwurf: …` anstelle der letzten Nachricht.
  Ein nicht gesendeter Entwurf ist das, worauf die Zeile *dich* wartet.
- **Abzeichen für ungelesene Nachrichten.** Eine Zahl steht auf der Zeile, bis du die Unterhaltung öffnest.
- **Nach rechts wischen, um stummzuschalten** (nochmals wischen, um die Stummschaltung aufzuheben), und **nach links wischen, um zu löschen**.
  Ein Wischen schaltet stumm, bis du es aufhebst. Beim Löschen wird vorher nachgefragt, beim Stummschalten erscheint eine Meldung mit **Rückgängig**.
  Diese Stummschaltungen gehören zum Telefon. Ein am Funkgerät stummgeschalteter Kanal bleibt stumm, bis du **Am Funkgerät stummschalten**
  im [Kanaleditor](#kanal-hinzufügen) ausschaltest.
- **Gedrückt halten, um eine oder mehrere Unterhaltungen auszuwählen**, und dann in der Aktionsleiste **Anheften**, **Als ungelesen markieren**,
  stummschalten oder gemeinsam löschen. Das Stummschalten in der Aktionsleiste öffnet **Benachrichtigungen stummschalten**.
  Dort wählst du **8 Stunden**, **1 Woche** oder **Immer** oder **Stummschaltung aufheben**. Sind alle ausgewählten Unterhaltungen bereits angeheftet,
  wird **Anheften** zu **Lösen**. Angeheftete Unterhaltungen tragen eine Pinnadel und steigen nach oben
  in **ihrem eigenen Bereich**.
- **Das (i)-Symbol oben in der Liste** öffnet eine kurze Anleitung: was Tippen, Gedrückthalten und Wischen tun, wie du stummschaltest und was die Zustellungsmarkierungen bedeuten.
- **Die Stummschaltungsdauern sind überall gleich:** 1 Stunde, 24 Stunden, 2 Tage, 1 Woche, 2 Wochen, 1 Monat oder immer (private Chats, Kanäle und ein Gerät in einem Kanal). Ältere Stummschaltungen von 8 Stunden funktionieren weiter, bis sie ablaufen. Stummgeschaltete Nachrichten werden trotzdem gespeichert. Nur Benachrichtigungen und Ton sind aus.
- **Die Liste ist in Kanäle und Direktnachrichten geteilt.** Jeder Bereich hat eine einklappbare Überschrift
  und wird unabhängig sortiert. Eine angeheftete Direktnachricht steigt deshalb nur in ihrem eigenen Bereich nach oben,
  nicht über den Bereich der Kanäle.

### Unterhaltungsblasen

Unter Android 11 und neuer lässt sich eine Nachrichtenbenachrichtigung als schwebende **Blase** öffnen,
die über allem bleibt, was du gerade tust. Tippe auf das Blasensymbol der Benachrichtigung, um eine Unterhaltung als Blase anzuzeigen.
Android merkt sich die Wahl für jede Unterhaltung.
Die Blasen-Einstellungen des Systems bestimmen, ob sie überhaupt angeboten werden.

### Nachrichtenstatus

Eine Statusbezeichnung erscheint nur unter **deinen eigenen** gesendeten Nachrichten. Eingehende Nachrichten anderer zeigen keinen Status:

| Status | Bedeutung |
|-------|---------|
| Wird gesendet... | In der Warteschlange oder bereits an deinen Knoten übergeben, noch nicht entschieden. Beide Stufen teilen diesen Text, aber Symbol und Farbe ändern sich mit dem Fortschritt: eine gelbe Hochladewolke in der Warteschlange, ein blauer Pfeil, sobald dein Knoten sie hat |
| An Empfänger zugestellt | Für eine Direktnachricht kam eine Bestätigung zurück |
| An Empfänger zugestellt · nachgewiesen | Die stärkste Bestätigung. Die Bestätigung trug einen Nachweis, den nur der Empfänger erzeugen konnte. Benötigt Firmware 2.8.1 oder neuer |
| Zustellnachweis fehlgeschlagen | Etwas hat die Nachricht ohne den Schlüssel bestätigt, den nur der Empfänger besitzt. Die Bestätigung zeigt deshalb nicht, dass der Empfänger sie erhalten hat |
| Im Mesh zugestellt | Bei einer Kanal-Rundnachricht hat die Nachricht das Mesh erreicht (Rundnachrichten haben keine Bestätigung pro Empfänger) |
| Weitergeleitet, nicht vom Empfänger bestätigt | Bei einer Direktnachricht, angezeigt in einer Warnfarbe: Die Nachricht wurde weitergeleitet, aber es ist noch keine Bestätigung zurückgekommen |
| Routing über SF++-Kette… | Wird über die Store-&-Forward-Plus-Plus-Kette weitergeleitet oder zwischengespeichert |
| Auf SF++-Kette bestätigt | Über die SF++-Kette als zugestellt bestätigt |
| Fehler | Zustellung fehlgeschlagen — tippe auf den Status für den genauen Grund (siehe [Zustellfehler](#zustellfehler)) |

Tippe auf den Status unter einer gesendeten Nachricht, um ihre Zustellungsdetails zu öffnen. Bei einer fehlgeschlagenen Nachricht oder einer Direktnachricht mit der Markierung **Weitergeleitet, nicht vom Empfänger bestätigt** wählst du **Erneut senden**, um sie noch einmal zu senden. Die Nachricht behält ihren Platz in der Unterhaltung, und ihr Status beginnt von vorn. **Erneut senden** wird bei **Kanal/Schlüssel stimmt nicht überein** oder **Nachricht ist zu groß zum Senden** nicht angeboten, weil ein zweiter Versuch dort nichts ändert. Auch in einer archivierten Unterhaltung wird es nicht angeboten.

Derselbe Dialog nennt den weiterleitenden Knoten: bei einer Kanalnachricht den Knoten, der sie weitergeleitet hat, bei einer Direktnachricht den Knoten, der die Bestätigung zurückgeleitet hat, etwa **Bestätigung weitergeleitet von Ridge (0x5A)**. Ein Paket trägt nur das letzte Byte der Knotennummer des Relais. Der Name ist deshalb die beste Zuordnung der App unter den ihr bekannten Knoten und kann falsch sein. Es erscheint keine Zeile, wenn kein Relais aufgezeichnet wurde, wenn die Bestätigung direkt vom Empfänger kam oder wenn dein Knoten sie über MQTT erhalten hat. Hat eine Bestätigung eine MQTT-Brücke überquert und dann über LoRa deinen Knoten erreicht, nennt sie das letzte LoRa-Relais, sofern dein Knoten Firmware 2.7.5 oder neuer nutzt.

### Zustellfehler

Schlägt eine Nachricht fehl, zeigt die Fehleranzeige, was schiefging:

| Fehler | Bedeutung | Was tun |
|-------|---------|------------|
| Keine Route | Es gibt keinen Weg zum Zielknoten | Der Empfänger ist vielleicht offline oder außerhalb der Mesh-Reichweite. Versuche es später oder geh näher heran. |
| Keine Funkschnittstelle | Keine Funkschnittstelle zum Senden verfügbar | Prüfe, ob dein Knoten verbunden und erreichbar ist. |
| Zustellung ans Mesh fehlgeschlagen | Wiederholungen aufgebraucht. Dieselbe Bezeichnung deckt drei Ursachen ab: ein Relais lehnt ab (NAK), eine einfache Zeitüberschreitung und das Ende der Sendewiederholungen. Eine Nachricht, die ein Relais bereits bestätigt hat, behält **Im Mesh zugestellt** oder **Weitergeleitet, nicht vom Empfänger bestätigt**, wenn ihre Wiederholungen aufgebraucht sind | Geh näher heran, verbessere das Signal oder warte, bis sich die Bedingungen bessern. Tippe auf den Fehler für die genaue Ursache. |
| Gedrosselt | Das Mesh bremst dich, weil du zu schnell sendest | Warte, bevor du erneut sendest. |
| Nicht autorisiert | Das Ziel hat die Anfrage abgelehnt | Prüfe, ob du den richtigen Kanal und die richtigen Schlüssel für diesen Knoten hast. |
| Empfänger braucht deinen Schlüssel | Die Direktnachricht-Verschlüsselung konnte nicht abgeschlossen werden, weil der andere Knoten deinen öffentlichen Schlüssel noch nicht hat | Tauscht die Knoteninformationen aus. Der Schlüssel reist mit ihnen. Häufig bei der ersten DM an einen neuen Kontakt. |
| Empfängerschlüssel nicht verfügbar | Du hast den öffentlichen Schlüssel des Empfängers nicht | Warte, bis seine Knoteninformationen ankommen, oder bitte ihn, sie zu senden. |
| Verschlüsselte Nachricht konnte nicht gesendet werden | Die Verschlüsselung ist für diese Direktnachricht fehlgeschlagen | Prüfe, ob beide Knoten Schlüssel ausgetauscht haben und kompatible Firmware nutzen. |
| Admin-Sitzung abgelaufen | Eine Fernadministrations-Sitzung ist abgelaufen | Öffne die Einstellungen des entfernten Knotens erneut, um eine neue Sitzung zu starten. |
| Admin-Schlüssel nicht autorisiert | Der Zielknoten akzeptiert deinen Admin-Schlüssel nicht | Prüfe, ob der Admin-Schlüssel auf beiden Knoten übereinstimmt. |
| Kanal/Schlüssel stimmt nicht überein | Kanal oder Schlüssel des Ziels passen nicht | Prüfe, ob beide Knoten denselben Kanal und PSK teilen. |
| Nachricht ist zu groß zum Senden | Die Nachricht überschreitet die maximale Nutzlastgröße | Kürze die Nachricht und versuche es erneut. |
| Keine Antwort der App | Die App oder das Plugin hat auf die Anfrage nicht reagiert | Versuche es erneut oder prüfe den Zustand der Ziel-App oder des Moduls. |
| Sendezeit-Limit | Das regionale Sendezeit-Limit ist erreicht | Warte, bis sich das Sendezeitfenster zurücksetzt. |
| Ungültige Anfrage | Fehlerhafte oder ungültige Anfrage | Versuche es erneut, nachdem du die App aktualisiert oder neu gestartet hast, falls das anhält. |

> 💡 **Tipp:** Die meisten Zustellfehler lösen sich von selbst. Ist ein Knoten zeitweise erreichbar, wiederholt das Mesh den Versuch. Bei hartnäckigen Fehlern **Keine Route** prüfe, ob die dazwischenliegenden Router-Knoten online sind.

## Nachrichtenfunktionen

### Schnellchat

Vorkonfigurierte Nachrichten für schnelle Kommunikation, nützlich, wenn Tippen unpraktisch ist (Handschuhe, kleiner Bildschirm, dringend):

- Die Schnellchat-Zeile ist ausgeblendet, bis du sie einschaltest. Öffne eine Unterhaltung, tippe in der oberen Leiste auf das Überlaufmenü und dann auf **Schnellchat-Menü anzeigen**. **Schnellchat-Menü ausblenden** räumt die Zeile wieder weg.
- Die Zeile enthält einen eingebauten Eintrag, die 🔔-Alarmglocke. Sie hängt eine Alarmnachricht an, die ein Glockenzeichen enthält. Apps, die das unterstützen, markieren sie als Alarm. Jede andere Schaltfläche in der Zeile hast du selbst erstellt.
- Füge eigene Einträge hinzu, bearbeite, sortiere und lösche sie über dasselbe Überlaufmenü — tippe auf **Schnellchat-Optionen**.

![Schnellchat-Option](../../assets/screenshots/messages_quick_chat.png)

Jeder Schnellchat-Eintrag hat einen **Namen** — die Beschriftung der Schaltfläche, auf höchstens fünf Zeichen begrenzt, immer in Großbuchstaben und aus dem Nachrichtentext vorausgefüllt — und die **Nachricht**, die er enthält. Ein Schalter bestimmt, was das Tippen auf die Schaltfläche bewirkt. Ein neuer Eintrag startet mit **Sofort senden**, sodass ein Tippen die Nachricht direkt sendet. Schaltest du den Schalter aus, ändert sich die Beschriftung zu **An Nachricht anhängen**. Der Text landet dann im Eingabefeld, damit du ihn vorher bearbeiten kannst.

![Neuer Schnellchat-Dialog mit Name, Nachricht und Schalter für sofort senden](../../assets/screenshots/messages_edit_quick_chat.png)

### Nachrichten durchsuchen

Die Suche umfasst den gesamten Verlauf jeder Unterhaltung, direkt vom Chat-Bildschirm aus:

1. Öffne eine Unterhaltung (einen Kanal oder eine Direktnachricht).
2. Tippe in der oberen Leiste auf das **Suchsymbol**.
3. Tippe in das Feld **Nachrichten durchsuchen…**. Die Suche läuft während des Tippens über alle gespeicherten Nachrichten dieser Unterhaltung.
4. Nutze den Zähler **N / M** und die Pfeile **vorherige / nächste**, um zwischen den Treffern zu springen. Sie sind in der Unterhaltung markiert.

![Suchleiste für Nachrichten mit Trefferzähler und Pfeilen vor und zurück](../../assets/screenshots/messages_search_bar.png)

Die Suche bleibt in der Unterhaltung, aus der du sie geöffnet hast, und erreicht keine anderen Kanäle oder Kontakte. Sie durchsucht die Nachrichten, die auf deinem Telefon gespeichert sind, daher funktioniert sie auch offline.

### Nachrichtenfilter

Das Überlaufmenü der Unterhaltung führt außerdem zum Nachrichtenfilter. Er blendet Nachrichten aus, die Wörter enthalten, die du aufgelistet hast. **Nachrichtenfilter** öffnet seine Einstellungen, **N gefilterte anzeigen** zeigt, was er in dieser Unterhaltung ausgeblendet hat, und **Filter hier deaktivieren** schaltet ihn nur für diese Unterhaltung aus. Die Wortliste findest du unter [Einstellungen — Module & Admin](settings-module-admin).

### Nachrichtenblasen

Nachrichten erscheinen als Chatblasen: gesendete Nachrichten rechts, empfangene links. Jede Blase zeigt Absender, Zeitstempel und Zustellstatus. Nachrichten mit Antworten zeigen oberhalb der Antwort eine zitierte Vorschau der Originalnachricht.

### Textformatierung

Nachrichten unterstützen einfaches Inline-**Markdown**. Empfangene Nachrichten zeigen die Formatierung ohne die Syntaxzeichen:

| Art | Syntax | Wird angezeigt als |
|------|--------|------------|
| Fett | `**fett**` | **fett** |
| Kursiv | `*kursiv*` | *kursiv* |
| Durchgestrichen | `~~durchgestrichen~~` | ~~durchgestrichen~~ |
| Code im Text | `` `code` `` | nichtproportionaler `code` |
| Link | `[Bezeichnung](https://example.com)` | eine antippbare **Bezeichnung** |

Beim Verfassen tippst du in das Nachrichtenfeld und schreibst mindestens drei Zeichen, dann erscheint unter dem Eingabefeld eine **Formatierungsleiste**. Markiere Text und tippe auf einen Stil, um ihn einzufassen (nochmals tippen, um ihn zu entfernen). Ohne Markierung fügt ein Stil ein leeres Paar ein, mit dem Cursor zwischen den Markierungen. Die Link-Schaltfläche öffnet einen Dialog für eine URL. Während du tippst, zeigt das Feld den formatierten Text. Die Nachricht, die du sendest, enthält aber weiterhin die Markdown-Zeichen.

Die Formatierung wird als wörtliche Zeichen im Mesh übertragen, dieselben Bytes, die der Apple-Client sendet. Clients ohne Markdown-Unterstützung (ältere Apps, einfache Firmware-Clients) zeigen die rohen Zeichen `**` und `~~`. URLs, E-Mail-Adressen und Telefonnummern werden automatisch verlinkt, unabhängig davon, ob du Markdown nutzt.

### Erwähnungen

Tippe beim Verfassen `@`, um einen Knoten zu erwähnen. Eine Auswahl schlägt passende Kontakte vor, während du tippst. In einer empfangenen Nachricht erscheint eine Erwähnung als hervorgehobener Chip mit dem Namen des Knotens. Tippe darauf, um direkt zur Detailseite dieses Knotens zu springen.

### Reaktionen

Reagiere auf Nachrichten mit Emojis:
- **Halte** eine Nachricht **gedrückt** — oder tippe sie doppelt an —, um eine Schnellreaktionsleiste über der Blase einzublenden. Das Öffnen der Leiste sendet nichts.
- Die Leiste zeigt von links: **Weitere Nachrichtenaktionen** (die drei Punkte), **Weitere Reaktionen** (hinzufügen), dann deine meistgenutzten Emojis. Das meistgenutzte liegt direkt neben der Hinzufügen-Schaltfläche.
- Tippe in der Leiste auf ein Emoji, um es zu senden. Tippe auf **Weitere Reaktionen**, um die volle Auswahl zu öffnen,
  oder außerhalb der Leiste, um sie zu schließen, ohne zu senden.
  Eine Reaktion ist ein echtes Mesh-Paket und wird nur gesendet, wenn du ein Emoji wählst.
- Reaktionen erscheinen unter der Nachrichtenblase.
- Mehrere Nutzer können auf dieselbe Nachricht reagieren.
- Du kannst auf deine eigenen und auf fremde Nachrichten reagieren.
- Halte eine Reaktionsmarkierung gedrückt, um dieselbe Leiste zu öffnen.
- Tippe auf eine Reaktionsmarkierung, um zu sehen, wer reagiert hat. Eine empfangene Reaktion nennt den Knoten, der sie weitergeleitet hat. Die Zustellungsdetails deiner eigenen Reaktion nennen das Relais genauso wie bei einer gesendeten Nachricht.

![Emoji-Reaktionsmarkierungen unter einer Nachricht](../../assets/screenshots/messages_reaction.png)

Reaktionen belegen weniger Mesh-Bandbreite als vollständige Textnachrichten.

### Antworten

**Wische eine Nachricht nach rechts**, um darauf zu antworten. Der Verfasser öffnet sich mit dieser Nachricht als Zitat.
Überschreitest du die Antwortschwelle, ist die Aktion scharf. Lässt du vorher los, springt sie zurück, und nichts wird gesendet.
Antworten steht auch im Aktionsblatt. Dorthin gelangst du, indem du gedrückt hältst und dann auf **Weitere Nachrichtenaktionen** tippst.

### Tagestrenner

Nachrichten werden nach Tagen gruppiert. Der Trenner über der ersten Nachricht jedes Tages zeigt **Heute** oder **Gestern**
für die beiden neuesten Tage und für ältere das Datum selbst.

### Zum Neuesten springen

Wenn du in einer Unterhaltung zurückscrollst, erscheint eine Steuerung zum Springen zum Neuesten.
Kommen Nachrichten an, während du weiter oben bist, nennt sie den letzten Absender
und zeigt eine Anzahl der übrigen ungelesenen Nachrichten. Diese Zahl zählt Nachrichten, nicht Personen.
Fünf ungelesene von einer Person ergeben als ihren Namen **+4**.

### Nachrichtenaktionen

Halte eine Nachricht gedrückt oder tippe sie doppelt an, um die Schnellreaktionsleiste zu öffnen.
Tippe dann auf **Weitere Nachrichtenaktionen** (das Überlaufsymbol dieser Leiste), um das Aktionsblatt zu öffnen.
Die Emoji-Reihe läuft oben über das Blatt — dort liegen die Reaktionen.
Darunter erscheint **Signiert · verifiziert** bei einer Nachricht, deren Signatur dein Knoten mit dem Schlüssel des Absenders geprüft hat.
**Zustellung nachgewiesen**,
**Zustellnachweis fehlgeschlagen** oder **Zustellnachweis ungeprüft** erscheint, wenn die Bestätigung für deine Nachricht einen Zustellnachweis trug.
Danach folgen Zeitstempel und Zustellstatus der Nachricht und bei einer empfangenen Nachricht das Relais, das sie dir weitergeleitet hat,
etwa **Weitergeleitet von Ridge (0x5A)**. Ohne Relais steht dort nichts bei einer Nachricht, die direkt vom Absender kam
oder die dein Knoten über MQTT erhalten hat. Eine Nachricht, die eine MQTT-Brücke überquert und dann über LoRa deinen Knoten erreicht hat,
zeigt ihr letztes LoRa-Relais, sofern dein Knoten Firmware 2.7.5 oder neuer nutzt. Dann folgen diese Aktionen:

- **Antworten** — zitiere die Nachricht in deiner Antwort
- **Kopieren** — kopiert den Nachrichtentext in die Zwischenablage
- **Übersetzen** — übersetzt eine empfangene Nachricht in die Sprache deines Geräts und wechselt zwischen Original und Übersetzung (nur Google-Play-Build; nutzt die Übersetzung auf dem Gerät). Die erste Übersetzung in eine Sprache fragt nach einem einmaligen Sprachmodell und nennt dessen Größe. Danach wird übersetzt, sobald der Download abgeschlossen ist. Schlägt der Download fehl oder ist die Nachricht bereits in deiner Sprache, sagt die App das, statt zu übersetzen
- **Auswählen** — startet die Mehrfachauswahl, damit du mehrere Nachrichten auf einmal bearbeiten kannst
- **Nachrichten von diesem Gerät auf diesem Kanal stummschalten** — (nur bei Kanälen, nicht bei eigenen Nachrichten) wähle eine Dauer aus der Liste. Die Nachrichten bleiben gespeichert und sichtbar. Nur Benachrichtigungen und Ton sind aus, und nur auf diesem einen Kanal. Ein kleines Lautsprechersymbol erscheint neben dem Namen des stummgeschalteten Geräts, und derselbe Menüeintrag wird zu **Dieses Gerät auf diesem Kanal wieder aktivieren**. Die Stummschaltung übersteht einen Neustart der App
- **Löschen** — entfernt die Nachricht von diesem Telefon. Das gilt für jede Nachricht der Unterhaltung, eigene oder fremde, und entfernt sie nicht von fremden Knoten oder Telefonen

### Nachrichtenpriorität

Die App sendet jede Nachricht, die du verfasst, mit derselben Standardpriorität. Es gibt keine Stufe für Notfälle oder Alarme zur Auswahl,
und nichts in der App hebt eine Direktnachricht über eine Kanal-Rundnachricht.
Eine Priorisierung zwischen beiden geschieht in der Firmware,
nicht hier. (Die App kennzeichnet einen Teil ihres eigenen internen Verkehrs, etwa Admin- und Traceroute-Pakete,
als zuverlässig oder als Hintergrund. Das steuerst du aber nicht im Nachrichtenverfasser.)

### Nachrichtenlimits

- **Maximale Länge:** 200 Byte (etwa 200 Zeichen bei ASCII-Text)
- Die 200-Byte-Grenze gilt für den Verfasser in der App. Die Nutzlast im Mesh liegt bei 233 Byte, deshalb können Nachrichten anderer Absender (zum Beispiel über App-Funktionen) etwas länger ankommen.
- **Begrenzung der Rate:** Das Mesh teilt die Sendezeit fair auf. Viel Nachrichtenverkehr kann gedrosselt werden.
- **Zustellung:** Nachrichten werden automatisch erneut gesendet, wenn keine Bestätigung eintrifft.

## Empfehlungen

- Nutze Kanäle für die Abstimmung in Gruppen
- Nutze Direktnachrichten für private Kommunikation von Person zu Person
- Halte Nachrichten kurz — die Mesh-Bandbreite ist begrenzt
- Richte Verschlüsselung für vertrauliche Kommunikation ein

## Verwandte Themen

- [Knoten](nodes) — tippe auf einen Knoten, um eine Direktnachricht zu beginnen
- [Einstellungen — Funk & Benutzer](settings-radio-user) — Kanalverschlüsselung und Presets einrichten
- [MQTT](mqtt) — Kanalnachrichten ins Internet überbrücken
- [Kanalkonfiguration](https://meshtastic.org/docs/configuration/radio/channels) — ausführliche Kanaleinstellungen auf meshtastic.org
