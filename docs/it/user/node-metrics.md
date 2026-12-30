---
title: Metriche del nodo
parent: Guida utente
nav_order: 5
last_updated: 2026-12-26
description: Cruscotti di telemetria per ogni nodo della mesh — stato del dispositivo, sensori ambientali, qualità dell'aria, qualità del segnale, alimentazione, traccia percorso e cronologia della posizione.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metriche del nodo

La schermata di dettaglio del nodo fornisce telemetria e metriche complete per ogni nodo della tua mesh.

## Visualizzare le metriche

1. Vai su **Nodi**.
2. Tocca il nodo che vuoi esaminare.
3. Scorri fino alla sezione **Telemetria** e trova la categoria che ti interessa — **Qualità del segnale**, **Metriche del dispositivo**, **Metriche ambientali**, **Metriche della qualità dell'aria**, **Metriche di alimentazione**, **Posizione** e le altre.
4. Tocca il pulsante di aggiornamento su una riga per chiedere al nodo una lettura nuova. Il pulsante del grafico accanto apre la cronologia di quella categoria, e compare appena il nodo ha inviato quel tipo di telemetria.

![Dettaglio del nodo — dispositivo locale](../../assets/screenshots/nodes_detail_local.png)

La riga **Posizione** si espande per mostrare i dati di posizione dei nodi che condividono il GPS:

![Contenuto della posizione in linea](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nota:** Le metriche sono disponibili solo quando sono state inviate dal nodo remoto. Le metriche si aggiornano agli intervalli configurati nelle impostazioni di telemetria di ciascun nodo.

## Metriche del dispositivo

Informazioni di base sul funzionamento inviate da ogni nodo:

| Metrica | Descrizione |
|--------|-------------|
| Livello della batteria | Percentuale attuale della batteria |
| Tensione | Lettura della tensione della batteria |
| ChUtil | Percentuale del tempo di trasmissione locale in uso |
| AirUtil | Percentuale dell'ultima ora in cui questo nodo ha trasmesso |
| Tempo di attività | Tempo trascorso dall'ultimo riavvio |

Le Metriche del dispositivo non hanno schede nella schermata di dettaglio del nodo. Usa il pulsante del grafico sulla loro riga per aprire la schermata Metriche del dispositivo, dove livello della batteria, tensione, ChUtil e AirUtil sono tracciati nel tempo e ogni lettura — tempo di attività incluso — è elencata con il suo orario sotto. Scegli un intervallo di tempo in alto nella schermata, e usa l'icona di salvataggio nella barra in alto per esportare la cronologia visibile come CSV.

I grafici, gli elenchi e le esportazioni della telemetria coprono le ultime 10.000 letture che il registro pacchetti conserva per un nodo. Oltre, **Tutti** lo segnala sotto gli intervalli di tempo.

> 💡 **Suggerimento:** Dove una categoria mostra schede (Ambiente, Qualità dell'aria e Alimentazione), tieni premuta una scheda per copiarne il valore negli appunti. In una schermata di grafico, pizzica per ingrandire l'asse del tempo. Un'interruzione in una linea significa che il nodo è stato silenzioso più a lungo del solito, e un punto è una lettura con un'interruzione su entrambi i lati.

## Metriche ambientali

Dati dei sensori ambientali (richiede hardware compatibile):

| Metrica | Esempi di sensori |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Umidità | BME280, BME680, SHT31 |
| Pressione atmosferica | BME280, BMP280 |
| Resistenza al gas | BME680 |
| IAQ (qualità dell'aria) | BME680 |

Le metriche ambientali sono rappresentate nel tempo, un grafico per unità, impilati: temperatura, umidità, pressione e ogni altra lettura che il nodo riporta hanno un grafico proprio, con l'unità sull'asse Y. Umidità e umidità del suolo vanno da 0 a 100%. Un'unità senza dati non ha grafico. La resistenza al gas è in kΩ e resta disattivata mentre il nodo riporta l'IAQ, che ne deriva. Tocca il suo chip per mostrarla.

L'indice **IAQ (qualità dell'aria interna)** del BME680 è un unico valore da 0 a 500+ ricavato dalla resistenza al gas, mostrato su una scala di sette fasce. Ogni fascia ha un colore e un'etichetta:

| IAQ | Etichetta |
|-----|-------|
| 0–50 | Eccellente |
| 51–100 | Buona |
| 101–150 | Leggermente inquinata |
| 151–200 | Moderatamente inquinata |
| 201–250 | Fortemente inquinata |
| 251–350 | Gravemente inquinata |
| 351 e oltre | Estremamente inquinata |

Il grafico IAQ colora queste fasce dietro la linea.

Nella schermata di dettaglio del nodo, la scheda **IAQ** apre la lista delle letture ambientali. Mostra il valore con l'etichetta della sua fascia, per esempio **120 (Leggermente inquinata)**, nel colore della fascia, con una barra sfumata che indica dove cade il valore sulla scala. Toccala per aprire la legenda.

![Legenda IAQ con le sette fasce e i loro colori](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Suggerimento:** Le metriche ambientali richiedono un sensore collegato al nodo remoto. Non tutti i nodi inviano dati ambientali. Vedi [Telemetria e sensori](telemetry-and-sensors) per un elenco completo dei sensori supportati.

## Metriche della qualità dell'aria

La qualità dell'aria è una vista dedicata alle metriche per i nodi dotati di un sensore di particolato, di indice dei gas o di CO₂. È **separata dalla lettura IAQ del BME680** elencata sotto le Metriche ambientali — l'IAQ è un unico indice ricavato dalla resistenza al gas, mentre la vista della qualità dell'aria traccia le misure di particolato, VOC, NOx e CO₂.

Gli indici vengono per primi, poi la CO₂, poi le letture grezze del particolato: AQI, indice VOC, indice NOx, CO₂, PM2.5, PM1.0, PM10.

| Metrica | Unità | Descrizione |
|--------|------|-------------|
| AQI | Indice EPA | AQI **NowCast** dell'EPA calcolato dalla cronologia recente del PM2.5 del nodo, con un'etichetta di gravità colorata e una barra sfumata. Le letture sono mediate per ora dell'orologio, come fa l'EPA, e l'AQI compare mentre 2 delle ultime 3 ore hanno una lettura |
| Indice VOC | 1–500 | Indice VOC di Sensirion (SGP40, SGP41, SEN5x): **Normale** fino a 100, **Moderato** fino a 250, **Alto** fino a 400, **Molto alto** oltre, con una barra sfumata |
| Indice NOx | 1–500 | Indice NOx di Sensirion (SGP41, SEN5x): **Normale** fino a 20, **Moderato** fino a 150, **Alto** fino a 300, **Molto alto** oltre, con una barra sfumata |
| CO₂ | ppm | Concentrazione di anidride carbonica |
| PM2.5 | µg/m³ | Particolato fino a 2,5 micron |
| PM1.0 | µg/m³ | Particolato fino a 1,0 micron |
| PM10 | µg/m³ | Particolato fino a 10 micron |
| Temperatura CO₂ | °C / °F | Temperatura riportata dal sensore di CO₂ stesso (per es. SCD4x) |
| Umidità CO₂ | % | Umidità relativa riportata dal sensore di CO₂ |

Le letture di CO₂ sono colorate per gravità, così puoi leggere la qualità dell'aria a colpo d'occhio. La modalità scura usa tonalità più chiare degli stessi colori:

| Fascia | Intervallo di CO₂ (ppm) | Colore |
|------|-----------------|-------|
| Buona | < 1000 | Verde |
| Afosa | < 2000 | Ambra |
| Scarsa | < 5000 | Arancione |
| Pericolosa | < 30000 | Rosso |
| Evacuare | ≥ 30000 | Rosso scuro |

![Letture della qualità dell'aria con gravità della CO₂ colorata](../../assets/screenshots/node-metrics_air_quality.png)

La riga **Metriche della qualità dell'aria** è sempre elencata nella schermata di dettaglio del nodo; il suo pulsante del grafico compare appena il nodo ha inviato telemetria sulla qualità dell'aria. Dalla vista della qualità dell'aria puoi:

- Selezionare un **intervallo di tempo** per i grafici. Le letture del particolato condividono un unico asse scalato in modo che gli zeri restino visibili, e la CO₂ ha un proprio asse a destra così da non appiattirle.
- Filtra con i **chip delle metriche** — vengono mostrate solo le metriche con dati. Mentre il registro ha un AQI, il grafico parte dagli indici e dalla CO₂, e le letture delle particelle restano fuori dal grafico e dalle voci del registro che hanno un AQI. Con AQI, VOC, NOx o CO₂ come unico dato nel grafico, le sue fasce di gravità colorano lo sfondo. Un chip attivato o disattivato resta tale la volta successiva che apri la vista; i chip della legenda del grafico Ambiente funzionano allo stesso modo.
- Toccare la scheda **AQI**, **Indice VOC** o **Indice NOx** nella schermata di dettaglio del nodo per aprirne la legenda.
- **Aggiornare / richiedere** la telemetria più recente sulla qualità dell'aria.
- **Esportare in CSV** per analizzarla in un foglio di calcolo.

Vedi [Telemetria e sensori](telemetry-and-sensors) per l'hardware supportato per la qualità dell'aria.

## Qualità del segnale

Informazioni sulla qualità del segnale radio:

| Metrica | Descrizione |
|--------|-------------|
| SNR | Rapporto segnale/rumore (più alto è meglio) |
| RSSI | Indicatore della potenza del segnale ricevuto (più vicino a 0 è meglio) |
| Rumore di fondo | Rumore RF di fondo locale in dBm (più negativo è più silenzioso) |

### Riferimento della qualità del segnale

La qualità del segnale è valutata in base all'**SNR rispetto alla soglia di demodulazione del preset attivo del modem LoRa**, non a soglie fisse — uno stesso SNR significa cose diverse su preset diversi (per esempio, −16 dB è valutato Buono su Long Fast ma Nessuno su Short Fast). Quando sono disponibili sia l'RSSI sia una lettura del rumore di fondo, l'app valuta anche la loro differenza rispetto al limite del preset e usa la valutazione peggiore. Altrimenti, l'RSSI è solo informativo. Nella tabella, *limite* è il limite SNR del preset.

| Qualità | Criteri |
|---------|----------|
| Buona | SNR sopra il limite del preset |
| Discreta | meno di 5,5 dB sotto il limite |
| Scarsa | da 5,5 dB a 7,5 dB sotto il limite |
| Nessuna | più di 7,5 dB sotto il limite |

Vedi [Capire il misuratore di segnale](signal-meter) per la spiegazione completa.

Le statistiche locali del nodo connesso sono mostrate anche in Qualità del segnale, quando disponibili. Questi registri includono il rumore di fondo, i contatori di traffico, i contatori dei relay, il numero di nodi online e il tempo di attività. Il grafico del rumore di fondo usa una linea di riferimento tratteggiata a −85 dBm per aiutare a riconoscere un ambiente RF congestionato. Dove viene riportato l'SNR, le linee con etichetta indicano dove iniziano le valutazioni Buono, Discreto e Scarso per il tuo preset LoRa.

- **Richiedi** — chiedi al nodo collegato un nuovo rapporto di telemetria delle Statistiche locali
- **Cancella** — rimuovi i registri delle Statistiche locali per quel nodo
- **Salva** — esporta la cronologia visibile delle Statistiche locali come CSV

## Metriche di alimentazione

Telemetria della gestione dell'alimentazione (richiede un sensore INA o hardware compatibile):

| Metrica | Descrizione |
|--------|-------------|
| Tensione | Lettura della tensione per canale |
| Corrente | Assorbimento per canale, in milliampere |

La schermata di dettaglio del nodo mostra una scheda per ogni canale che ha inviato dati, fino a otto, sotto il nome che hai dato al canale oppure **Canale** *N*. Un canale che ha inviato solo tensione o solo corrente mostra solo quella lettura. Il pulsante del grafico sulla riga **Metriche di alimentazione** apre la schermata del grafico. Elenca un chip per ogni canale che ha inviato dati, fino a otto, e traccia quello che selezioni. Usa il campo dell'etichetta sotto i chip per dare a un canale un nome tuo, come Solare o Batteria. L'app non ricava una potenza in watt dalla tensione e dalla corrente.

## Traccia percorso

La traccia percorso mostra il percorso che un messaggio segue attraverso la mesh:

1. Dalla sezione **Telemetria** della schermata di dettaglio del nodo, tocca il pulsante di aggiornamento sulla riga **Traccia percorso**. Non puoi tracciare il percorso del tuo nodo. L'app invia al massimo una traccia percorso ogni 10 secondi, verso qualsiasi nodo, e **Traccia percorso** nel menu tenuto premuto dell'elenco dei nodi condivide quel tempo di attesa.
2. L'app invia una richiesta di traccia percorso al nodo di destinazione. La richiesta mostra **In attesa di risposta** nella cronologia finché non si chiude.
3. I risultati mostrano ogni salto con il suo SNR.

L'anello sul pulsante della traccia percorso mostra i secondi che mancano alla successiva richiesta consentita, e il **Traccia percorso** dell'elenco dei nodi mostra **Traccia percorso tra** *N* **s** durante la stessa attesa.

### Leggere i risultati della traccia percorso

La traccia percorso è un andata e ritorno, quindi ogni risultato salvato riporta un numero di salti per ciascuna direzione, **Salti in andata** e **Salti al ritorno**, più il tempo di **Andata e ritorno** in secondi. Un risultato contrassegnato **Diretto** ha raggiunto il destinatario senza ripetitori di mezzo. Tocca un risultato per leggere il percorso tracciato verso la destinazione e quello tracciato di ritorno verso di te, con l'SNR di ogni salto. Quella vista offre **Vedi sulla mappa**, che disegna lo stesso percorso con la rotta verso la destinazione in linea continua e quella di ritorno verso di te tratteggiata, purché i nodi di partenza e di destinazione abbiano entrambi condiviso una posizione.

Un ripetitore che non si è registrato nel percorso appare come **Salto sconosciuto**, e un ripetitore di cui il tuo nodo non ha alcuna registrazione appare con il suo ID nodo, per esempio `!a1b2c3d4`. Un salto il cui nodo è stato sentito l'ultima volta via MQTT è contrassegnato con `(MQTT)`.

La cronologia conserva anche le tracce percorso che questa app non ha richiesto:

- **Osservata** segna una risposta di questo nodo a una richiesta fatta altrove, per esempio avviata dalla schermata del tuo nodo. Ha i conteggi dei salti ma non il tempo di andata e ritorno, e i suoi punti sul grafico sono anelli vuoti.
- **Tracciata da** *nodo* segna una traccia percorso che quel nodo ha eseguito verso il tuo. Mostra il percorso in arrivo con l'SNR di ogni salto, ma non il percorso di ritorno, non il tempo di andata e ritorno e non la mappa, e resta fuori dal grafico.

Un risultato contrassegnato **Nessuna risposta** significa che il nodo di destinazione non ha risposto entro due minuti, oppure che la mesh ha segnalato che la richiesta non poteva essere consegnata. Il nodo di destinazione potrebbe essere fuori portata, addormentato o configurato per non rispondere. Aspetta che finisca il tempo di attesa di 10 secondi e riprova; se continua a fallire, invia prima un messaggio diretto per verificare che il nodo sia raggiungibile.

Un risultato contrassegnato **Richiesta limitata** significa che il tuo nodo ha rifiutato la richiesta perché ne invia una traccia percorso ogni 10 secondi. Aspetta la fine dell'attesa e riprova.

## Registro della posizione

Il pulsante del grafico sulla riga **Posizione** apre la cronologia delle posizioni del nodo: il suo percorso su una mappa, e un elenco di ogni rapporto di posizione con latitudine, longitudine, satelliti in vista, altitudine, velocità, direzione e orario. Dalla barra in alto puoi:

- **Esporta GPX** per salvare il percorso come file GPX. I rapporti senza un fix GPS vengono esclusi.
- Salvare l'elenco come CSV.
- **Cancella** il percorso registrato, dopo una conferma. Non si può annullare.
- Chiedere a un nodo remoto una posizione nuova.

## Informazioni sui vicini

Mostra quali nodi un dato nodo può sentire direttamente, utile per capire la topologia della mesh. La riga **Informazioni sui vicini** compare quando l'elenco dei vicini di quel nodo è arrivato all'app, oppure mentre il modulo è attivo per il tuo nodo collegato. Il suo registro traccia il numero di vicini e l'SNR medio di ogni rapporto, ed elenca ogni rapporto e ogni richiesta rimasta senza risposta. Vedi [Discovery della mesh locale](discovery#informazioni-sui-vicini) per attivare il modulo.

## Metriche dell'host

I nodi che eseguono MT_SW su un host Linux, come un Raspberry Pi, riportano lo stato di salute dell'host stesso: memoria libera, spazio libero su disco, carico medio a uno, cinque e quindici minuti, e da quanto tempo l'host è acceso. Una barra del carico è piena con un carico di 1,00. La riga **Metriche host** è sempre elencata; il suo pulsante del grafico compare quando un nodo le ha riportate.

## Metriche PAX

Un nodo che esegue il modulo contatore PAX segnala quanti dispositivi Wi-Fi e Bluetooth ha visto nelle vicinanze, come stima della folla, e traccia i due conteggi insieme al loro totale. La riga **Metriche PAX** è sempre elencata; il suo pulsante del grafico compare appena un nodo le ha inviate. I conteggi riguardano dispositivi, non persone.

## Argomenti correlati

- [Nodi](nodes) — elenco dei nodi, filtri e ordinamento
- [Telemetria e sensori](telemetry-and-sensors) — sensori supportati e configurazione
- [Misuratore di segnale](signal-meter) — come si calcola la qualità del segnale da SNR e RSSI
- [Discovery della mesh locale](discovery) — dettagli della traccia percorso e informazioni sui vicini
- [Unità e lingua](units-and-locale) — formati di visualizzazione di temperatura, distanza e velocità
