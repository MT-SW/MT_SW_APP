---
title: Discovery della mesh locale
parent: Guida utente
nav_order: 12
last_updated: 2026-11-20
description: Esplora la tua rete mesh — lo scanner Discovery della mesh locale, i percorsi della traccia percorso, le mappe dei vicini e gli strumenti di scoperta dei nodi.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Discovery della mesh locale

Gli strumenti di discovery ti aiutano a capire **come** è collegata la tua rete mesh — quali nodi si sentono tra loro, quali percorsi seguono i messaggi e dove ci sono colli di bottiglia o collegamenti deboli.

L'app offre due approcci complementari:

- **Discovery della mesh locale (Scanner)** — una modalità automatica che fa passare il tuo nodo collegato tra diversi preset LoRa, ascolta su ciascuno e classifica quale preset rende meglio nella tua posizione.
- **Esplorazione manuale** — traccia percorso, Informazioni sui vicini e l'elenco dei nodi, che puoi usare in qualsiasi momento per indagare percorsi specifici e la topologia.

## Discovery della mesh locale (Scanner)

Discovery della mesh locale è una modalità di scansione dedicata che ti aiuta a trovare il miglior preset del modem LoRa per la tua posizione e a vedere quali nodi sono attivi su ciascun preset. Fa passare il tuo nodo collegato attraverso uno o più preset che scegli, resta su ciascuno per un tempo prestabilito — ascolta per un tempo fissato — per raccogliere pacchetti, poi analizza e classifica i risultati.

Collega il tuo nodo, quindi apri **Impostazioni → Avanzate → Discovery della mesh locale**. Su Android la sezione **Avanzate** compare solo per un nodo collegato localmente, mai tramite amministrazione remota, e resta grigia finché l'app non ha finito di leggere la configurazione del nodo. Su un dispositivo gestito le sue voci sono disattivate, tranne **Pannello di debug**, che legge i log locali dell'app e resta disponibile. Su desktop, Discovery della mesh locale ha una voce propria nella schermata Impostazioni, senza questo blocco.

Discovery cambia le impostazioni LoRa del tuo nodo mentre scansiona, poi ripristina la tua configurazione originale al termine.

Ogni preset viene scansionato sulla mesh pubblica: lo slot di frequenza predefinito per quel preset, decodificato con il canale pubblico predefinito. Se il tuo nodo usa uno slot di frequenza personalizzato, la scansione usa lo slot predefinito e ripristina il tuo slot al termine. Se il tuo canale principale ha un nome o una chiave personalizzati, la scansione passa al canale pubblico predefinito prima del primo cambio di preset e ripristina il tuo canale quando la scansione finisce, che sia completata, interrotta o fallita. I cambi di canale non riavviano il nodo, quindi questo avviene subito all'inizio e alla fine della scansione.

### Impostazione di una scansione

Prima di avviare, configura questi controlli:

| Controllo | Descrizione |
|---------|-------------|
| **Preset LoRa** | Seleziona uno o più preset da scansionare. Discovery resta su ciascun preset selezionato a turno. |
| **Tempo di ascolto** | Tempo di ascolto su ciascun preset. Scegli tra 1, 5, 15, 30, 45, 60, 90, 120 o 180 minuti. Tempi di ascolto più lunghi raccolgono più pacchetti e danno un quadro più chiaro, ma richiedono più tempo. |
| **Tieni lo schermo acceso** | Mantiene il display acceso durante la scansione. La scansione stessa mantiene un blocco di sveglia della CPU per tutta la sua durata e mostra una notifica **Scansione dei preset LoRa…**, così continua a raccogliere dati con lo schermo spento o l'app in background. |

Il pulsante **Avvia scansione** resta disattivato — con la spiegazione del perché — finché la scansione non può partire. Motivi comuni per cui è disattivato:

- Il nodo **non è collegato**.
- **Nessun preset** è stato selezionato da scansionare.
- Il preset selezionato usa **2,4 GHz**, che il tuo hardware non supporta.

### Avanzamento in tempo reale

Mentre una scansione è in corso, Discovery mostra la sua fase attuale:

| Fase | Cosa succede |
|-------|------------------|
| **Preparazione della scansione** | Salvataggio della tua configurazione LoRa attuale e del canale principale e preparazione alla scansione. |
| **Passaggio a \<preset\>** | Cambio del nodo sul preset successivo da testare. |
| **Riconnessione su \<preset\>** | Ristabilimento della connessione dopo il cambio di preset. |
| **Ascolto su \<preset\>** | Ascolto sul preset attuale per raccogliere pacchetti, con un conto alla rovescia al passo successivo. |
| **Analisi dei risultati** | Elaborazione dei pacchetti raccolti e classificazione dei preset. |
| **Ripristino del preset di casa** | Rimessa in funzione della tua configurazione LoRa originale. |
| **Annullamento della scansione** | Hai toccato **Ferma scansione**; i risultati parziali vengono salvati prima di ripristinare il preset originale. |
| **Scansione fallita: \<motivo\>** | La scansione non ha potuto continuare — più spesso perché il nodo non è tornato entro un minuto da un cambio di preset. I risultati raccolti finora vengono salvati, e il preset originale viene ripristinato automaticamente. |

![Conto alla rovescia dell'ascolto che mostra il tempo rimasto sul preset attuale](../../assets/screenshots/discovery_dwell_progress.png)

Se una scansione viene interrotta — l'app viene chiusa, oppure il nodo scompare — l'app ripristina il tuo preset originale e il canale principale la prossima volta che si ricollega a quel nodo, e te lo segnala. Ricollega lo stesso nodo per far avvenire il ripristino; finché non lo fai, il nodo resta sul preset e sul canale in cui l'ha lasciato la scansione.

### Lettura dei risultati

Quando la scansione termina, Discovery presenta una scheda di risultato per ogni preset testato, più un riepilogo generale.

![Scheda di risultato per preset con classifica e metriche raccolte](../../assets/screenshots/discovery_preset_result.png)

Le metriche includono:

| Metrica | Cosa ti dice |
|--------|-------------------|
| Salute RF | Qualità complessiva dell'ambiente radio su quel preset. |
| Utilizzo del canale | Quanto erano occupate le onde radio durante l'ascolto. |
| Tempo di trasmissione | Tempo di trasmissione osservato. |
| Nodi diretti e inoltrati | Quanti nodi della mesh sono stati sentiti direttamente e quanti tramite un ripetitore. |
| Pacchetti errati / duplicati | Conteggi di pacchetti corrotti e ripetuti, che indicano congestione o interferenze. |

Funzioni aggiuntive disponibili dai risultati:

- **Cronologia delle scansioni** — sessioni salvate che puoi riaprire; visualizza o elimina le scansioni passate.
- **Mappa di Discovery** — una mappa dei nodi trovati durante la scansione.
- **Esportazione del report** — esporta un report in PDF su Android, o in testo sulle altre piattaforme.

Nelle versioni **Google Play**, Discovery può generare un riepilogo AI sul dispositivo (Gemini Nano) dei tuoi risultati. Le versioni FOSS usano sempre il riepilogo algoritmico, perché quella variante non include la dipendenza proprietaria ML Kit, quindi ogni versione fornisce un'interpretazione leggibile della scansione.

## Mesh Beacon

Mesh Beacon permette ai nodi di invitare altri a unirsi alla loro mesh. Un nodo che fa da beacon trasmette periodicamente un invito — facoltativamente pubblicizzando un canale, una regione e un preset del modem — che i nodi vicini possono sentire anche prima di condividere una configurazione.

Configuralo in **Impostazioni → Configurazione moduli → Mesh Beacon**. La voce compare solo sui nodi con firmware 2.8.0 o più recente. Una riga **Regione** di sola lettura in cima alla schermata mostra la regione che il beacon pubblicizza: quella regione e il preset sono sempre quelli che usa il nodo stesso, quindi un beacon non può invitare nessuno su impostazioni che il tuo nodo non sta usando.

- **Ascolta i beacon** — ricevi gli inviti trasmessi da altri nodi.
- **Trasmetti un beacon** — pubblicizza periodicamente questa mesh ai nodi vicini, con un **Messaggio** facoltativo di fino a 60 byte, un **Intervallo di trasmissione** scelto tra intervalli fissi da 1 a 72 ore, e un **Canale offerto** scelto tra i canali del tuo nodo. Il canale offerto è obbligatorio e predefinito è il tuo canale principale. Tramite amministrazione remota il selettore offre solo il canale principale.
- **Destinazioni del beacon** — dove il beacon trasmette davvero. L'elenco contiene sempre almeno una riga: la prima è la trasmissione del beacon stesso, non una riga in più. Ogni riga sceglie un **Canale** e un **Preset di trasmissione**. **Aggiungi destinazione** aggiunge una riga, e **Rimuovi destinazione** ne elimina una — rimuovere l'ultima riga la sostituisce con una nuova predefinita invece di svuotare l'elenco.

Due condizioni bloccano la configurazione del beacon:

- **Il nodo non ha una regione impostata.** La schermata mostra solo *Imposta la regione della radio prima di configurare un beacon.* Imposta prima la regione in **Impostazioni → LoRa**.
- **Il nodo usa impostazioni LoRa personalizzate.** Un beacon pubblicizza un preset del modem a cui altri possono unirsi, quindi un nodo con **Usa preset** disattivato non ha un preset standard da offrire. In quello stato **Trasmetti un beacon** può essere disattivato ma non attivato, e le impostazioni di trasmissione sono di sola lettura. L'ascolto dei beacon non è influenzato.

Gli inviti ricevuti compaiono come schede **Inviti mesh** nella schermata Discovery. Ogni scheda mostra il messaggio del mittente insieme al canale offerto, alla regione, al preset e alla qualità del segnale, con queste azioni:

- **Unisciti** — passa al canale e al preset offerti (sintonizza di nuovo il nodo e lo riavvia). Quando l'offerta corrisponde al tuo slot di frequenza attuale, un'azione **Aggiungi canale** lo aggiunge senza riavvio.
- **Scopri** — avvia una scansione Discovery con il preset offerto così puoi esaminare quella mesh prima di unirti (mostrata solo quando il beacon offre un preset).
- **Ignora** — ignora l'invito.

I canali pubblicizzati dai beacon compaiono anche nella configurazione della scansione come **Canali dei beacon** — selezionane uno per includerlo come destinazione della scansione.

Un invito a una mesh su cui il tuo nodo è già viene soppresso: nessuna scheda, nessuna notifica e nessuna voce in **Canali dei beacon**. Un canale conta come uno che già hai solo quando sia il suo nome sia la sua chiave corrispondono a un canale del tuo nodo — lo stesso nome con una chiave diversa è una mesh diversa, quindi quell'invito ti raggiunge comunque.

## Esplorazione manuale

I seguenti strumenti sono disponibili in qualsiasi momento dall'elenco dei nodi e dalle schermate di dettaglio dei nodi. Usali per indagare percorsi specifici e costruire un'immagine della topologia, insieme a una scansione completa oppure al suo posto.

### Traccia percorso

La traccia percorso rivela il percorso esatto che un messaggio segue dal tuo nodo a qualsiasi altro nodo della mesh, ed è quindi il primo strumento da usare quando si risolvono problemi di connettività.

#### Eseguire una traccia percorso

1. Vai su **Nodi** e tocca il nodo che vuoi tracciare.
2. Nella schermata di dettaglio del nodo, trova **Traccia percorso** nella sezione **Telemetria** e tocca il suo pulsante di richiesta. Quando arriva un risultato, un secondo pulsante sulla stessa riga apre il log della traccia percorso, dove ogni salto è elencato con la sua qualità del segnale.

#### Lettura dei risultati

Un risultato della traccia percorso appare così:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Ogni riga `⇊` tra due nodi è un salto di ripetitore, e l'SNR su quella riga è la qualità del solo segmento. L'app la colora in base alla soglia di demodulazione del preset in uso, non a un numero fisso: verde sopra la soglia, giallo fino a 5,5 dB sotto, arancione fino a 7,5 dB, e rosso oltre. La soglia è −7,5 dB su Short Fast e migliora di 2,5 dB per ogni passo dello spreading factor, quindi è −17,5 dB su Long Fast — lo stesso SNR si legge in modo diverso su preset diversi. Vedi [Misuratore di segnale](signal-meter). Una richiesta che riceve anche una risposta aggiunge un secondo blocco sotto **Route traced back to us:**.

| Cosa cercare | Cosa significa |
|------------------|---------------|
| Tutti i salti mostrano un SNR buono (verde) | Percorso sano — i messaggi arrivano in modo affidabile |
| Un salto mostra un SNR scarso (arancione o rosso) | Collegamento debole — quel segmento del ripetitore è fragile |
| Molti salti (4+) | Percorso lungo — valuta di riposizionare un nodo per accorciarlo |
| Percorso diverso al tentativo successivo | La mesh si sta adattando — esistono più rotte, segno di ridondanza |

Esegui la traccia percorso più volte nell'arco di qualche minuto, aspettando il tempo di raffreddamento di 10 secondi tra una richiesta e l'altra. Se il percorso cambia, la tua mesh ha rotte ridondanti, segno di una rete ben collegata. Un ripetitore che non si è registrato nel percorso appare come **Salto sconosciuto**.

#### Risoluzione dei problemi con la traccia percorso

- **Nessuna risposta** — La traccia percorso non ha ricevuto nulla. Il nodo di destinazione potrebbe essere offline, fuori portata o su un canale diverso. Controlla che entrambi i nodi condividano almeno un canale con la stessa chiave di cifratura.
- **Richiesta limitata** — Il tuo nodo ha rifiutato la richiesta perché ne invia una traccia percorso ogni 10 secondi. L'anello sul pulsante della traccia percorso conta alla rovescia fino alla successiva consentita.
- **La traccia percorso va in timeout** — Il percorso potrebbe essere troppo lungo (supera il limite di salti) oppure un nodo ripetitore è congestionato. Prova ad aumentare il limite di salti in **Impostazioni → LoRa**.
- **Impossibile mostrare la mappa della traccia percorso perché il nodo di partenza o di destinazione non ha informazioni sulla posizione** — Il percorso è stato tracciato, ma uno dei due estremi non ha mai condiviso una posizione.
- **Percorsi asimmetrici** — Una traccia percorso da A→B può seguire un percorso diverso da B→A. È normale — la propagazione radio non è sempre simmetrica.

### Informazioni sui vicini

Il modulo Informazioni sui vicini permette a ogni nodo di trasmettere un elenco dei nodi che può **sentire direttamente** (un salto). Quando più nodi condividono i loro elenchi di vicini, puoi ricostruire una mappa della topologia dell'intera mesh.

#### Attivare Informazioni sui vicini

1. Vai su **Impostazioni → Configurazione moduli → Informazioni sui vicini**.
2. Attiva il modulo.
3. Imposta **Intervallo di aggiornamento**. L'app accetta qualsiasi valore digiti; il firmware applica il proprio minimo e riporta un valore inferiore a quel minimo.
4. Attiva **Trasmetti via LoRa**. Senza di esso, l'elenco dei tuoi vicini va solo a MQTT e a questa app, mai via radio.

Una volta attivato e in trasmissione via LoRa, il tuo nodo trasmette periodicamente il proprio elenco di vicini. Anche gli altri nodi con Informazioni sui vicini attivo fanno lo stesso.

#### Visualizzare i dati dei vicini

- Apri la schermata di dettaglio di un nodo e trova **Informazioni sui vicini** nella sezione **Telemetria**. La riga compare quando l'app ha ricevuto l'elenco dei vicini di quel nodo, oppure mentre il modulo Informazioni sui vicini è attivo per il tuo nodo collegato. Il suo pulsante di richiesta chiede al nodo un elenco aggiornato, e compare solo mentre il tuo nodo collegato ha il modulo attivo, perché il firmware scarta le informazioni sui vicini su un nodo che lo ha disattivato. Il suo pulsante del log apre il [log delle Informazioni sui vicini](node-metrics#informazioni-sui-vicini) del nodo.
- Ogni voce di vicino mostra il nodo che è stato sentito direttamente e la sua qualità del segnale.
- Combina i dati dei vicini di più nodi per capire la topologia completa della mesh.

> ℹ️ **Nota:** Le Informazioni sui vicini aumentano l'uso del tempo di trasmissione, perché ogni nodo attivo trasmette periodicamente il proprio elenco di vicini. Il firmware non accetta un intervallo inferiore a 14400 secondi (4 ore) proprio per questo; sulle mesh affollate lascialo sul valore predefinito di 21600 secondi o aumentalo ancora.

### L'elenco dei nodi come strumento di discovery

Il filtro e l'ordinamento dell'elenco dei nodi lo rendono uno strumento di discovery a sé stante.

#### Trovare nuovi nodi

- Ordina per **Ultimo ascolto** per vedere in cima i nodi attivi più di recente.
- Attiva **Includi sconosciuti** per vedere i nodi comparsi nella mesh ma che non hanno ancora inviato le informazioni utente — spesso sono nodi appena accesi.

#### Valutare la connettività

- Ordina per **Salti di distanza** per vedere quali nodi sono raggiungibili direttamente (0 salti) e quali tramite ripetitori.
- Ordina per **Distanza** per trovare i nodi vicini e verificare che siano raggiungibili.
- Usa **Escludi MQTT** per concentrarti sui nodi raggiungibili via LoRa (non tramite il ponte internet).

#### Verifica dell'infrastruttura

- Disattiva **Escludi infrastruttura** per vedere i nodi Router, Router Late e Client Base.
- Controlla la loro qualità del segnale e gli orari dell'ultimo ascolto per verificare che i nodi di infrastruttura siano in buono stato.

Vedi [Nodi](nodes) per tutti i dettagli sulle opzioni di filtro e ordinamento.

## Consigli per esplorare la mesh

- **Inizia con la traccia percorso** — ti dà informazioni immediate e utilizzabili su un percorso specifico.
- **Attiva Informazioni sui vicini sui nodi chiave** — soprattutto sui router, per costruire un quadro della dorsale.
- **Controlla la mappa** — le posizioni dei nodi sulla [Mappa](map-and-waypoints) insieme ai dati del segnale aiutano a capire perché alcuni collegamenti sono forti e altri deboli.
- **Confronta il segnale nel tempo** — usa la guida [Misuratore di segnale](signal-meter) per interpretare correttamente i valori di SNR e RSSI.

## Argomenti correlati

- [Nodi](nodes) — l'elenco dei nodi che queste scansioni popolano
- [Mappa e waypoint](map-and-waypoints) — vedi i nodi scoperti geograficamente
- [Misuratore di segnale](signal-meter) — interpreta l'SNR e l'RSSI che una scansione riporta
- [Impostazioni — Moduli e amministrazione](settings-module-admin) — configura i moduli Mesh Beacon e Informazioni sui vicini
- [Messaggi e canali](messages-and-channels) — unisciti a una mesh trovata e inizia a comunicare
