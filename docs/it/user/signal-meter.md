---
title: Come funziona l'indicatore del segnale di MT_SW
parent: Guida utente
nav_order: 15
last_updated: 2026-10-21
description: Come l'indicatore del segnale valuta la qualità in base al rapporto SNR rispetto al preset del modem LoRa — spettro diffuso, preset e che cosa significano davvero le barre.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Come funziona l'indicatore del segnale di MT_SW

L'indicatore del segnale — le barre o il colore di stato accanto a un nodo — viene calcolato in modo diverso dalle barre del telefono cellulare o del router Wi-Fi. Questa pagina spiega che cosa misura e perché la stessa lettura può avere un significato diverso su un altro preset.

## RSSI e SNR

Ogni volta che la radio LoRa riceve un messaggio, riporta due misure:

- **RSSI (Received Signal Strength Indicator)** — la potenza grezza che arriva all'antenna.
- **SNR (Signal-to-Noise Ratio)** — quanto il segnale si trova al di sopra del rumore di fondo.

> 💡 **Suggerimento:** Pensa all'RSSI come a quanto è forte la voce di un amico e all'SNR come a quanto facilmente riesci a distinguere la sua voce dal rumore della stanza. Un amico che grida a un concerto rock può essere molto forte (RSSI alto) ma incomprensibile (SNR cattivo), mentre un sussurro in una biblioteca silenziosa è debole (RSSI basso) ma perfettamente chiaro (SNR ottimo).

## Decodifica sotto il livello del rumore

Le radio standard, come FM o Wi-Fi, perdono un segnale nel fruscio appena il rumore di fondo è più forte di esso (un SNR negativo). La modulazione a spettro diffuso di LoRa permette alla radio di estrarre un segnale dal rumore anche quando il rumore è più forte, quindi valori SNR negativi sono comuni e normali su LoRa — per esempio, −10 dB significa che il segnale è 10 decibel più debole del rumore di fondo.

Ogni preset del modem ha un limite SNR: il valore più basso di SNR al quale quel preset riesce ancora a decodificare un messaggio. I preset più lenti tollerano un segnale più debole e più rumoroso (un limite più negativo, portata maggiore); i preset più veloci richiedono un segnale più forte (un limite meno negativo, portata minore).

## Valutazione della qualità del segnale

L'app valuta la qualità del segnale (Nessuno, Scarso, Discreto o Buono) in base all'SNR rispetto al limite SNR del preset attivo. Quando sono disponibili sia l'RSSI sia una lettura del livello del rumore, valuta anche la differenza tra i due rispetto al limite e usa la valutazione peggiore. Altrimenti usa solo l'SNR.

Con una configurazione LoRa manuale (senza preset) il livello di riferimento deriva dal suo fattore di diffusione (SF), come per il preset con lo stesso SF. Le bande stretta e lite hanno limiti propri (la stretta da -3/-7/-12 dB con SF7, la lite da -5/-10/-15 dB con SF9), abbassati di 2,5 dB per ogni SF più alto.

Poiché la valutazione è relativa al preset, lo stesso SNR viene valutato in modo diverso su preset diversi. Un SNR di −16 dB risulta Buono su Long Fast (limite SNR −17,5 dB) ma Nessuno su Short Fast (limite SNR −7,5 dB). Sia `limit` il limite SNR del preset attivo:

| Livello | Barre | Criterio | Significato |
|-------|------|----------|---------|
| Buono | Piene | SNR superiore a `limit` | Ben al di sopra del livello di demodulazione — un collegamento sano. |
| Discreto | 3 | meno di 5,5 dB sotto `limit` | Decodificabile, ma vicino al limite. |
| Scarso | 2 | da 5,5 dB a 7,5 dB sotto `limit` | Al limite di ciò che il preset riesce a recuperare. |
| Nessuno | 1 | più di 7,5 dB sotto `limit` | Ben sotto il livello minimo del preset; è probabile che i pacchetti successivi di questo nodo vadano persi. |

L'icona non diventa mai vuota, quindi conta le barre con attenzione: una sola barra significa Nessuno, non un collegamento debole ma utilizzabile, e Buono è un cuneo pieno invece di un insieme di barre. Un'icona grigia a tre barre con la scritta Sconosciuto è un altro stato ancora — il pacchetto non portava alcuna misura SNR, cosa diversa dal misurarla e trovarla troppo debole.

> ℹ️ **Nota:** Anche i colori SNR di traceroute e delle informazioni sui vicini usano i limiti del preset attivo. Il testo dell'RSSI ha colori di intensità separati: verde sopra −115 dBm, giallo sopra −120 dBm, arancione sopra −126 dBm, e rosso a −126 dBm o meno.

## Diagnosi delle interferenze locali

Un RSSI molto buono abbinato a una valutazione di una o due barre (Nessuno o Scarso) indica interferenze locali, non distanza. Un alimentatore economico, un computer rumoroso o un trasmettitore vicino possono generare abbastanza disturbo da coprire un segnale altrimenti forte.

## Dove compaiono le informazioni sul segnale

Nell'app i dati del segnale compaiono in più punti:

- **Elenco dei nodi** — un'icona a barre del segnale, mostrata solo per i nodi che il tuo nodo ha sentito direttamente via LoRa. Un nodo raggiunto tramite un ripetitore mostra invece il numero di salti, perché l'SNR misurato dal tuo nodo descrive l'ultimo salto, non l'intero percorso
- **Dettagli del nodo** — SNR, RSSI e la parola della qualità nella scheda **Dettagli** in cima alla schermata
- **Traceroute** — qualità del segnale per ogni salto, per ogni nodo ripetitore
- **Qualità del segnale** — dati storici di SNR e RSSI nei grafici delle metriche

![Voce dell'elenco dei nodi con una valutazione del segnale Buono: SNR 12,5 dB, RSSI −42 dBm e l'icona verde dell'intensità del segnale](../../assets/screenshots/nodes_signal_info.png)

## Argomenti correlati

- [Nodi](nodes) — dove compaiono le barre del segnale nell'elenco dei nodi
- [Metriche del nodo](node-metrics) — storico di SNR e RSSI e riferimento della qualità del segnale per nodo
- [Impostazioni — Radio e utente](settings-radio-user) — preset del modem e relativi limiti SNR
