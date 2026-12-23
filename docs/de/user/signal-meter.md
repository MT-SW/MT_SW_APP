---
title: So funktioniert das MT_SW-Signalmessgerät
parent: Benutzerhandbuch
nav_order: 15
last_updated: 2026-10-21
description: Wie das Signalmessgerät die Qualität anhand des SNR relativ zur LoRa-Modem-Voreinstellung bewertet — Spreizspektrum, Voreinstellungen und was die Balken wirklich bedeuten.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# So funktioniert das MT_SW-Signalmessgerät

Das Signalmessgerät — die Balken oder Statusfarbe neben einem Knoten — wird anders berechnet als die Balken eines Handys oder WLAN-Routers. Diese Seite erklärt, was gemessen wird und warum derselbe Messwert auf einer anderen Voreinstellung etwas anderes bedeuten kann.

## RSSI und SNR

Jedes Mal, wenn das LoRa-Funkgerät eine Nachricht empfängt, meldet es zwei Messwerte:

- **RSSI (Received Signal Strength Indicator)** — die rohe Leistung, die an der Antenne ankommt.
- **SNR (Signal-Rausch-Verhältnis)** — wie weit das Signal über dem Hintergrundrauschen liegt.

> 💡 **Tipp:** Stell dir RSSI wie die Lautstärke eines Freundes vor und SNR wie die Frage, wie gut du seine Stimme aus dem Lärm im Raum heraushörst. Ein Freund, der auf einem Rockkonzert schreit, ist laut (hoher RSSI), aber unverständlich (schlechter SNR), während ein Flüstern in einer ruhigen Bibliothek leise ist (niedriger RSSI), aber glasklar (hervorragender SNR).

## Dekodieren unter der Rauschgrenze

Standardfunkgeräte wie FM oder WLAN verlieren ein Signal im Rauschen, sobald das Hintergrundrauschen lauter ist als das Signal (ein negativer SNR). Die Spreizspektrum-Modulation von LoRa kann das Signal auch dann aus dem Rauschen holen, wenn das Rauschen lauter ist. Daher sind negative SNR-Werte bei LoRa häufig und normal — zum Beispiel bedeutet −10 dB, dass das Signal 10 Dezibel schwächer ist als das Hintergrundrauschen.

Jede Modem-Voreinstellung hat eine SNR-Grenze: den niedrigsten SNR, bei dem diese Voreinstellung eine Nachricht noch dekodieren kann. Langsamere Voreinstellungen vertragen ein schwächeres, verrauschteres Signal (eine negativere Grenze, größere Reichweite); schnellere brauchen ein stärkeres Signal (eine weniger negative Grenze, kürzere Reichweite).

## Signalqualität bewerten

Die App bewertet die Signalqualität (Keins, Schlecht, Mittel oder Gut) anhand des SNR relativ zur SNR-Grenze der aktiven Voreinstellung. Sind RSSI und ein Rauschpegelwert beide verfügbar, bewertet sie außerdem die Differenz zwischen ihnen gegen diese Grenze und nimmt die schlechtere Bewertung. Andernfalls nutzt sie allein den SNR.

Bei einer manuellen LoRa-Konfiguration (ohne Voreinstellung) stammt die Grenze vom Spreizfaktor (SF) dieser Konfiguration, wie bei der Voreinstellung mit demselben SF. Die Schmalband- und Lite-Bänder haben eigene Grenzen (Schmalband bei SF7 von −3/−7/−12 dB, Lite bei SF9 von −5/−10/−15 dB), die für jeden höheren SF um 2,5 dB sinken.

Da die Bewertung auf die Voreinstellung bezogen ist, bewertet derselbe SNR auf verschiedenen Voreinstellungen unterschiedlich. Ein SNR von −16 dB ist auf Long Fast (SNR-Grenze −17,5 dB) mit Gut bewertet, auf Short Fast (SNR-Grenze −7,5 dB) aber mit Keins. Sei `limit` die SNR-Grenze der aktiven Voreinstellung:

| Stufe | Balken | Kriterium | Bedeutung |
|-------|---------|----------|---------|
| Gut | Voll | SNR über `limit` | Deutlich über der Demodulationsgrenze — eine gesunde Verbindung. |
| Mittel | 3 | weniger als 5,5 dB unter `limit` | Dekodierbar, aber nahe an der Grenze. |
| Schlecht | 2 | 5,5 dB bis 7,5 dB unter `limit` | Am Rand dessen, was die Voreinstellung noch wiederherstellen kann. |
| Keins | 1 | mehr als 7,5 dB unter `limit` | Weit unter der Grenze der Voreinstellung; weitere Pakete von diesem Knoten gehen wahrscheinlich verloren. |

Das Symbol ist nie leer, also zähle die Balken genau: Ein einzelner Balken bedeutet Keins, nicht eine schwache, aber nutzbare Verbindung, und Gut ist ein voller Keil statt einer Reihe von Balken. Ein graues Drei-Balken-Symbol mit der Bezeichnung Unbekannt ist ein anderer Zustand — das Paket enthielt gar keine SNR-Messung, was nicht dasselbe ist wie eine Messung, die zu schwach war.

> ℹ️ **Hinweis:** Die SNR-Farben bei Traceroute und Nachbarinformationen nutzen ebenfalls die Grenzen der aktiven Voreinstellung. Die RSSI-Texte haben eigene Stärkefarben: grün über −115 dBm, gelb über −120 dBm, orange über −126 dBm und rot bei −126 dBm oder darunter.

## Lokale Störungen erkennen

Ein sehr guter RSSI zusammen mit einer Bewertung mit einem oder zwei Balken (Keins oder Schlecht) deutet auf lokale Störungen hin, nicht auf Entfernung. Ein billiges Netzteil, ein lauter Computer oder ein nahe gelegener Sender können genug Rauschen erzeugen, um ein an sich starkes Signal zu übertönen.

## Wo Signalinformationen erscheinen

In der App erscheinen Signaldaten an mehreren Stellen:

- **Knotenliste** — ein Symbol mit Signalbalken, nur für Knoten, die dein Knoten direkt über LoRa gehört hat. Ein Knoten, der über ein Relais erreicht wird, zeigt stattdessen seine Sprunganzahl, denn der SNR, den dein Knoten gemessen hat, beschreibt nur den letzten Sprung, nicht den ganzen Weg.
- **Knotendetails** — SNR, RSSI und das Qualitätswort in der Karte **Details** oben auf dem Bildschirm
- **Traceroute** — Signalqualität jedes Sprungs für jeden Relais-Knoten
- **Signalqualität** — historische SNR- und RSSI-Daten in den Messdiagrammen

![Eintrag in der Knotenliste mit der Bewertung Gut: 12,5 dB SNR, −42 dBm RSSI und dem grünen Signalstärke-Symbol](../../assets/screenshots/nodes_signal_info.png)

## Verwandte Themen

- [Knoten](nodes) — wo Signalbalken in der Knotenliste erscheinen
- [Knotenmesswerte](node-metrics) — SNR-/RSSI-Verlauf und die Signalqualitäts-Referenz pro Knoten
- [Einstellungen — Funkgerät & Benutzer](settings-radio-user) — Modem-Voreinstellungen und ihre SNR-Grenzen
