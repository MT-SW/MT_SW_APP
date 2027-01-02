---
title: Aggiornamenti del firmware
parent: Guida utente
nav_order: 13
last_updated: 2026-12-18
description: Aggiorna il firmware del tuo nodo via Bluetooth, Wi-Fi o USB — procedura OTA, canali di versione, controlli preliminari e ripristino.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Aggiornamenti del firmware

Mantieni il tuo nodo della rete mesh aggiornato con l'ultimo firmware, per avere nuove funzioni, correzioni di errori e miglioramenti di sicurezza.

## Controllo degli aggiornamenti

1. Apri **Impostazioni** del nodo collegato e, in **Avanzate**, tocca **Aggiornamento firmware**. La voce compare solo per i nodi che supportano l'aggiornamento OTA.
2. La schermata si apre con una scheda per la tua radio: la sua immagine e il nome, il firmware che usa, e il confronto con la versione selezionata: **Aggiornato**, **La versione X è disponibile**, oppure **La versione X è più vecchia di questo firmware** quando l'installazione riporterebbe indietro la radio. **Avanzate** sulla scheda mostra il target PlatformIO e l'architettura, per l'assistenza.
3. Sotto la scheda, scegli un canale di rilascio. Le note della versione selezionata si trovano sotto il pulsante **Aggiorna**. Una versione più nuova è subito in cima e scelta in modo predefinito, anche per MT_SW_FIRMWARE, e le nuove schede di un rilascio compaiono nell’elenco senza aggiornare l’app.

![La scheda della radio con un aggiornamento disponibile](../../assets/screenshots/firmware_radio_card.png)

L'app ti avvisa anche quando il nodo collegato è indietro rispetto all'ultima versione stabile. La scheda **Connessione** mostra una scheda **Aggiornamento firmware disponibile** con la versione installata e quella stabile, e una notifica dice lo stesso una volta per nodo e per versione. Il suo pulsante dice **Aggiorna** quando l'app può aggiornare il nodo con la connessione attuale, e apre la schermata Aggiornamento firmware con la versione stabile già selezionata. Dice **Apri MT_SW Flasher** quando l'app non può farlo.

## Metodi di aggiornamento

La schermata Aggiornamento firmware sceglie il metodo in base a come è collegato il nodo. Il suo pulsante **Aggiorna** mostra l'icona del metodo: Bluetooth, Wi-Fi o USB.

| Connessione | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | OTA BLE | OTA BLE | — |
| Rete | — | OTA Wi-Fi | — |
| USB | Trasferimento file USB | — | Trasferimento file USB |

Dove la tabella non indica alcun metodo, la schermata segnala che gli aggiornamenti del firmware non sono supportati con questa connessione. Collegati in un altro modo, oppure usa il [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) via Bluetooth

Il metodo di aggiornamento più comune per gli utenti Android:

> ⚠️ **Attenzione:** interrompere un aggiornamento del firmware può lasciare il nodo incapace di avviarsi. Tieni il telefono o il computer vicino e entrambi i dispositivi accesi fino al termine dell'aggiornamento.

1. Assicurati che il nodo sia collegato via Bluetooth.
2. Vai alla schermata Aggiornamento firmware.
3. Scegli **Stabile**, **Alpha**, **Nightly** o **File locale**, poi seleziona la versione del firmware desiderata.
4. Controlla l'elenco **Prima di aggiornare, assicurati che:** sopra il pulsante: la radio è carica o collegata alla corrente, il telefono o il computer resta vicino, e l'app resta aperta fino al termine. Via Wi-Fi la seconda riga dice «il telefono o il computer e il dispositivo restano sulla stessa rete», via USB «il cavo resta collegato».
5. Tocca **Aggiorna**. L'aggiornamento parte subito. Con **Cancella dispositivo durante l'aggiornamento** attivo, viene prima chiesto **Cancellare e aggiornare?**. Per **File locale** il pulsante dice **Seleziona file locale** e apre il selettore dei file.
6. Attendi il completamento dell'aggiornamento. La schermata indica il passaggio in corso: **Preparazione della radio**, **Invio del firmware**, poi **Riavvio della radio**. Mentre l'app comunica con la radio, **Dettagli** mostra che cosa sta facendo in quel momento.

![L'elenco di controllo sopra il pulsante Aggiorna](../../assets/screenshots/firmware_checklist.png)

![Invio del firmware, con l'avanzamento del trasferimento](../../assets/screenshots/firmware_sending.png)

Mentre l'aggiornamento scarica, elabora, carica o verifica, la schermata resta accesa. Durante un aggiornamento, compresa la verifica del bootloader, il tasto indietro di sistema o il gesto e la freccia nella barra superiore chiedono **Interrompere l'aggiornamento?** con **Interrompi** e **Continua**. Un nodo che è a metà di un aggiornamento resta in modalità aggiornamento finché non lo termini o non lo ripristini. Puoi anche toccare **Gioca a Chirpy Hop** per avviare un breve gioco di corsa: tocca per saltare, scorri verso il basso per accovacciarti. L'avanzamento dell'aggiornamento resta visibile sopra il gioco, e il tasto indietro torna alla schermata di aggiornamento. Quando l'aggiornamento termina o fallisce, il gioco si ferma e propone **Torna all'aggiornamento**. Il tuo punteggio migliore viene salvato su questo dispositivo.

![Il firmware controlla la presenza di aggiornamenti](../../assets/screenshots/firmware_checking.png)

Alcune schede vengono fornite con un bootloader che non può ricevere un aggiornamento via Bluetooth. Per queste, la schermata mostra una scheda di avviso prima dell'avvio, con un suggerimento per la scheda, dove disponibile. **Non mostrare più per questo dispositivo** la nasconde per quel nodo. Quando un bootloader nRF standard limita la velocità del caricamento, la schermata lo segnala durante il caricamento e di nuovo nella schermata di successo, con un link al Bootloader nRF52 di Meshtastic, che rende gli aggiornamenti Bluetooth molto più veloci.

#### Cancella dispositivo durante l'aggiornamento

Dove l'app lo offre, sopra il pulsante di aggiornamento compare un interruttore **Cancella dispositivo durante l'aggiornamento**. È una scelta da confermare per ogni aggiornamento e non viene mai ricordata.

| Metodo | Che cosa fa la cancellazione |
|---|---|
| OTA BLE / Wi-Fi | Ripristina il dispositivo alle impostazioni di fabbrica una volta verificato l'aggiornamento. Tutte le impostazioni e l'abbinamento Bluetooth vengono rimossi. |
| USB | Cancella completamente la memoria flash del dispositivo, poi installa da zero il firmware selezionato. |

Non viene offerta per un file firmware locale né durante un aggiornamento di ripristino; la cancellazione via USB esegue la sequenza di manutenzione descritta più sotto (Android e desktop). Via USB è offerta solo per i nodi nRF52 e RP2040, e quando l'app non può cancellare un nodo in sicurezza, l'interruttore appare disattivato con il motivo. Dopo la cancellazione il dispositivo va di nuovo configurato — e abbinato.

### Hardware sconosciuto: scegliere il tipo

Quando l'app non riesce a capire quale hardware sia (una scheda autocostruita / PRIVATE_HW, oppure una porta o un dispositivo scelto senza connessione), la schermata di aggiornamento mostra i pulsanti **ESP32**, **nRF52** e **RP2040**. La scelta determina quale installer viene usato; poi scegli il tuo file. Un tipo che non può essere flashato con la connessione attuale appare disattivato. Tutte le versioni (via cavo dove il sistema lo supporta). Senza connessione, i pulsanti compaiono solo dopo aver scelto **Non in elenco (fai da te o altro)** in fondo all'elenco dei modelli. La domanda e questa voce compaiono solo con il file locale, poiché per una scheda del genere non c'è nulla da scaricare.

### ESP32 via Bluetooth senza connessione all'app

Un ESP32 funzionante che non è collegato all'app può essere scelto nell'elenco dei dispositivi Bluetooth (scheda «Altro dispositivo»), indicandone il modello, e flashato con un file. L'app invia poi al dispositivo il comando di modalità OTA direttamente e scrive il file via Bluetooth.

Funziona solo se il dispositivo ha già una partizione OTA (dipende da come è stato installato; l'app non può cambiarlo). Senza di essa il dispositivo rifiuta e non cambia nulla. Inoltre non funziona su un dispositivo con la modalità gestita attiva. Se non c'è una partizione OTA, collega il dispositivo con un cavo e fai un'installazione completa nell'app (file di fabbrica / completo, anche il tuo file completo dalla nostra distribuzione). Un'installazione completa cancella impostazioni, canali e chiavi, quindi prima salva una copia di backup dei tuoi dati. Dopo di essa la partizione OTA è presente.

### OTA via Wi-Fi (ESP32 collegato alla rete)

Quando un nodo ESP32 è collegato via rete anziché via Bluetooth, l'app offre **OTA Wi-Fi**, che invia lo stesso aggiornamento via TCP:

1. Collegati al nodo via rete (vedi [Connessioni](connections)).
2. Apri la schermata Aggiornamento firmware e scegli una versione.
3. Tocca **Aggiorna**. Tieni il nodo e il tuo telefono o computer sulla stessa rete per tutto il trasferimento.

L'OTA Wi-Fi installa l'immagine dell'applicazione ESP32, un file `.bin`, invece del `.uf2` usato dall'aggiornamento USB. L'app seleziona per te il file giusto dalla versione.

#### Prima volta su un ESP32 con firmware MT_SW: il file completo (`-full.bin`)

L'aggiornamento via aria (OTA) da questa app funziona su un ESP32 solo dopo che hai flashato una volta un file completo speciale (`-full.bin`).

- Flasha quel file da una pagina web: il web flasher originale o un altro. Flasharlo da questa app non funzionerà.
- **Attenzione:** il file cancella tutte le impostazioni del dispositivo. Prima fai una copia di backup delle impostazioni, poi flasha il file, poi ripristina le impostazioni.
- Dopo di ciò, ogni successivo aggiornamento via Wi-Fi funziona da questa app.
- Se hai già flashato il firmware originale con il web flasher e hai usato l'opzione di cancellazione, è già tutto a posto e puoi aggiornare subito.
- Se ti serve un `-full.bin` per il tuo dispositivo, chiedi al team di MT_SW e indica quale hardware hai.

Le stesse informazioni vengono mostrate nella schermata Aggiornamento firmware quando scegli **File locale** per un ESP32.

### ESP32 via USB (Android e desktop)

**Scelta e strumenti:** «Aggiornamento software» oppure «Installazione completa»; le impostazioni avanzate si trovano dietro l'ingranaggio.

**Strumenti ESP32 (Android e desktop).** Backup automatico delle impostazioni prima del flash (può essere disattivato), verifica che il file stia nella partizione, backup completo della memoria in un file, informazioni sul chip e un monitor seriale. Non provato su un dispositivo. I backup contengono le chiavi del dispositivo, non condividerli.

**Altre opzioni USB per ESP32.** Dietro l'ingranaggio dell'ESP32: caricamento compresso (attivo di default), velocità fino a 921600, indirizzi predefiniti per file extra e cancellazione della memoria con conferma. La dimensione della flash viene letta dal chip. Non provato su un dispositivo.

**Installazione pulita da una versione via USB.** Con l'installazione completa attiva, l'app scarica da sola il file .factory.bin del dispositivo. Non provato su un dispositivo.

Collega il dispositivo con un cavo e connettiti via USB. Un semplice file applicativo scrive solo l'applicazione. I file di fabbrica e completi richiedono «Installazione completa». La modalità avanzata permette un indirizzo, altri file, la cancellazione della flash (solo installazione completa) e una scrittura più veloce. iPhone/iPad non lo consentono.

### Aggiornamento USB nell'app

Quando il tuo nodo nRF52 o RP2040 è collegato via **USB/seriale** (anziché via Bluetooth), la schermata Aggiornamento firmware offre **Trasferimento file USB**. L'app riavvia il dispositivo in modalità aggiornamento, poi mostra **Aggiornamento via USB** come passaggi numerati: il primo, mettere la radio in modalità aggiornamento, è già fatto, e **Scegli unità** chiede l'unità del dispositivo, poi l'app scrive il file `.uf2` su di essa. Su desktop quel passaggio dice **Salva firmware** e salva il file tramite un selettore di file. Questa opzione compare solo con una connessione USB/seriale. Non è disponibile via Bluetooth, e i nodi ESP32 non hanno un percorso di aggiornamento USB nell'app.

![Aggiornamento via USB come passaggi numerati, come li mostra il desktop](../../assets/screenshots/firmware_usb_steps.png)

L'app web esegue lo stesso aggiornamento tramite Web Serial: riavvia il nodo in modalità DFU e salva il `.uf2` tramite la finestra di salvataggio del browser; scegli lì l'unità DFU del nodo. Dove il browser non ha una finestra di salvataggio, il file arriva come download, e l'aggiornamento termina solo quando lo copi su quell'unità. È l'unico aggiornamento che l'app web offre; gli aggiornamenti Bluetooth e i nodi ESP32 richiedono l'app Android o desktop, oppure il [Web Flasher](https://flasher.meshtastic.org). L'elenco delle versioni si scarica solo sui siti che l'host del firmware consente, quindi una copia self-hosted dell'app web si aggiorna da un file locale.

Un bootloader nRF fornito dal produttore come file `.zip` (per esempio RAK WisBlock RAK4631) non può essere copiato sull'unità. Usa l'aggiornamento del bootloader dell'app, oppure flasha il `.zip` con uno strumento DFU seriale come `adafruit-nrfutil`. Un bootloader fornito come `update-....uf2` **può** essere installato copiandolo sull'unità; è così che funziona l'aggiornamento del bootloader dell'app stessa. L'app mostra un suggerimento quando si applica il percorso solo seriale.

### Cancellazione di fabbrica e aggiornamento del bootloader

Con una connessione **USB/seriale**, i dispositivi nRF52 e RP2040 possono essere ripuliti come parte di un aggiornamento — è l'opzione **Cancella dispositivo durante l'aggiornamento** descritta prima in questa pagina. I dispositivi nRF52 offrono inoltre **Aggiorna bootloader** dove per la scheda è pubblicato un bootloader aggiornato; i dispositivi RP2040 non usano alcun bootloader Adafruit, quindi non lo vedono mai. L'aggiornamento installa il [Bootloader nRF52 di Meshtastic](https://github.com/meshtastic/nRF52_Bootloader) indicato sulla scheda.

Entrambe funzionano su Android e desktop (su desktop scegli la cartella dell'unità del dispositivo). iPhone/iPad non le hanno — usa il [Web Flasher](https://flasher.meshtastic.org) da un computer.

Seleziona una versione del firmware prima di una delle due: l'app nasconde entrambe finché non è scelta una versione, perché il firmware viene reinstallato dopo la cancellazione del dispositivo o la scrittura del nuovo bootloader.

Sia una cancellazione USB sia un aggiornamento del bootloader scrivono due file uno dopo l'altro, quindi ti viene chiesto di scegliere l'unità di aggiornamento del dispositivo due volte: una per l'immagine di cancellazione o del bootloader, poi di nuovo per il firmware. Ogni passaggio mostra i suoi passaggi numerati. Una cancellazione inizia appena tocchi **Scegli unità** e selezioni l'unità; un aggiornamento del bootloader mostra prima le versioni installata e più recente, e non scrive nulla finché non tocchi **Installa bootloader**. **Salta** reinstalla il firmware senza di esso.

L'app legge `INFO_UF2.TXT` dall'unità che hai selezionato per confermare che sia davvero l'unità di aggiornamento del dispositivo e per identificare la scheda prima di scrivere qualsiasi cosa.

Per un aggiornamento del bootloader, l'app legge anche la versione del bootloader installata da `INFO_UF2.TXT` e la mostra accanto all'ultima versione prima di scrivere qualsiasi cosa. Quando il firmware in esecuzione non riporta il proprio bootloader, la versione installata compare solo dopo che il dispositivo si è riavviato in modalità aggiornamento. Se le due coincidono, il bootloader resta com'è: tocca **Avanti** per reinstallare il firmware. Altrimenti scegli **Installa bootloader** per scriverlo, oppure **Salta** per reinstallare il firmware senza modificarlo.

![Il bootloader installato e quello più recente prima che venga scritto qualcosa](../../assets/screenshots/firmware_bootloader_review.png)

Su nRF52 l'app deve già sapere quale stack Bluetooth usa il tuo dispositivo prima di iniziare, perché non può leggere il bootloader finché il dispositivo non si è riavviato. Se non riesce a confermare lo stack, rifiuta di cancellare e ti indirizza invece al [Web Flasher](https://flasher.meshtastic.org). Nel Web Flasher, scegliere lo stack Bluetooth sbagliato può lasciare il nodo recuperabile solo con un programmatore hardware.

Quando l'unità è leggibile, il modo in cui un dispositivo nRF52 viene cancellato dipende dal suo bootloader:

- **I bootloader più recenti si cancellano da soli.** Un bootloader che dichiara il supporto alla cancellazione di fabbrica in `INFO_UF2.TXT` (OTAFIX 2.4 e successivi) accetta un unico file di cancellazione indipendente dalla scheda. Il bootloader cancella da solo impostazioni, canali, chiavi e l'elenco dei nodi memorizzati, lascia in place il firmware installato e ritorna come unità di aggiornamento un secondo o due dopo per il file del firmware. Su questo percorso non c'è alcuna scelta dello stack Bluetooth da sbagliare.
- **I bootloader più vecchi richiedono una cancellazione specifica per lo stack Bluetooth.** Su questi l'app scrive un piccolo programma di cancellazione abbinato allo stack Bluetooth del tuo dispositivo, poi lo avvia tramite la porta seriale. Se l'unità riporta uno stack diverso da quello previsto, l'app rifiuta anziché indovinare.

L'app sceglie il percorso in base a ciò che riporta l'unità; non lo scegli tu.

Come via Bluetooth, **Aggiorna bootloader** chiede quale bootloader installare (vedi sotto) e che cosa rimettere: **il tuo file .uf2** oppure la versione ufficiale, che viene scritta solo se la scegli, dopo un avviso.

### Versione del bootloader e aggiornamento via Bluetooth

Un nodo nRF52 con un firmware che riporta la versione del bootloader la mostra mentre è in esecuzione. La scheda del dispositivo nella schermata del firmware mostra allora una riga **Bootloader** con accanto l'ultima versione, su qualsiasi connessione. Ogni bootloader precedente alla 2.6.0 riporta lo stesso valore, quindi questi mostrano **Bootloader: più vecchio di 2.6.0**. Un nodo che non riporta alcuna versione non mostra alcuna riga.

La schermata offre **Aggiorna bootloader** via Bluetooth quando valgono tutte queste condizioni:

- il nodo è collegato via Bluetooth

Dopo aver toccato il pulsante scegli **quale bootloader** installare:

- **Ultima versione** (predefinita). Se il dispositivo la ha già, non viene scritto nulla.
- **Altra versione**, anche quelle più vecchie, dall'elenco delle versioni letto da internet; il download viene verificato con il suo checksum.
- **File bootloader personale**: `.zip` via Bluetooth, `.uf2` via USB.

L'ultimo pacchetto di bootloader scaricato resta nell'app: lo stesso può essere reinstallato senza internet, e l'elenco delle versioni dell'ultimo download resta disponibile. Il firmware originale viene ancora scaricato da internet.

Nella schermata di aggiornamento, **Bootloader salvati** conserva i pacchetti per un massimo di 5 modelli (una versione per modello) per i luoghi senza internet. Un pacchetto salvato viene usato automaticamente. Quando esce una versione più recente, **Aggiorna** la scarica per i modelli salvati, **Sostituisci** cambia un modello con un altro e **Elimina** libera spazio. Porta il tuo file firmware.

Quando salvi scegli il **modello e la versione**. Quando ne esce una più recente, la schermata di aggiornamento chiede se scaricarla per tutti i modelli salvati, per uno solo, oppure non ora. **Bootloader manuale** (una scheda nRF52 autocostruita o senza un modello noto) ti permette di scegliere un modello e una versione, scaricarla una volta o salvarla, e installarla con il tuo file firmware. In quel caso il nome del modello non viene verificato: una scelta sbagliata può rendere il dispositivo inutilizzabile.

**nRF via cavo** (Android e desktop): con un dispositivo nRF52, collegato o scelto dall'elenco, la schermata di aggiornamento offre **Aggiorna bootloader** e **Cancella** (solo cancella, oppure cancella e installa il firmware). L'app riavvia da sola il dispositivo in modalità aggiornamento (collegato, oppure scelto dall'elenco delle porte); se non compare alcuna unità, premi RESET due volte. Poi scegli l'unità. Via Bluetooth un bootloader può essere installato anche su un dispositivo scelto senza connessione (**Aggiorna bootloader**).

**Cancellazione nRF52 via Bluetooth (tutte le versioni).** Il pulsante **Cancella** funziona anche via Bluetooth, anche su iPhone/iPad e senza internet: l'app invia il proprio piccolo programma, che cancella impostazioni, canali, chiavi, elenco dei nodi e abbinamenti su un nRF52840, poi installa il firmware oppure lascia il dispositivo in modalità aggiornamento. Il bootloader non viene toccato; la memoria esterna non viene cancellata. Prima di qualsiasi cancellazione (anche via cavo) l'app chiede una seconda volta e devi spuntare una casella. Non provato su un dispositivo.

Aggiornamento: un dispositivo che si riavvia durante la scrittura sull'unità non viene più segnalato come errore; un suggerimento invita a scollegare l'USB durante un aggiornamento del bootloader. Qualità dell'aria: indici VOC e NOx.

Fino a 5 versioni ufficiali del firmware possono essere salvate per l'uso sul campo sotto l'ingranaggio della schermata di aggiornamento; via cavo l'app offre di installare il firmware dopo il bootloader.

I file di cancellazione vengono salvati insieme ai bootloader sotto l'ingranaggio.

La schermata ha un unico pulsante **Aggiorna bootloader**; scegliere a mano modello e versione si apre dalla sua finestra (subito via Bluetooth). **Cancella** è disattivato quando non può essere usato.

Via Bluetooth il pulsante **Aggiorna bootloader** riavvia da solo il dispositivo in modalità aggiornamento (tutte le versioni).

I bootloader salvati si aprono dall'**ingranaggio** nella barra superiore della schermata di aggiornamento, con qualsiasi dispositivo (anche ESP32) o senza alcuno.

**Attenzione:** un bootloader sbagliato, danneggiato o più vecchio può rendere il dispositivo permanentemente inutilizzabile. Un'altra versione o un file personale richiedono «Capisco il rischio». L'app non può verificare che il tuo file sia adatto alla scheda.

L'app chiede anche che cosa installare dopo il bootloader: **il tuo file OTA .zip** oppure la versione originale. L'originale viene installato solo se la scegli, dopo un avviso che altro firmware (ad esempio MT_SW_FIRMWARE) perderebbe alcune funzioni. Quando il dispositivo esegue un firmware più recente di quelli ufficiali, viene offerto solo il tuo file.

Scollega il cavo USB prima di iniziare. Con un cavo collegato, il nuovo bootloader si presenta come unità di aggiornamento, non via Bluetooth, e l'app non può inviare il firmware.

L'app invia il nuovo bootloader via Bluetooth, poi installa il tuo file o la versione originale, perché scrivere il bootloader lo cancella. L'intero aggiornamento richiede circa 10 minuti. Dopo, la riga **Bootloader** mostra l'ultima versione.

Prima di scrivere, l'app verifica il download e legge il nome della scheda dal bootloader. Se il pacchetto non supera la verifica, non viene scritto nulla. Via Bluetooth l'aggiornamento funziona solo su un bootloader che usa il DFU Legacy. Su qualsiasi altro, l'aggiornamento si interrompe senza scrivere nulla e l'app cerca di riportare il nodo al suo firmware. Se resta in modalità aggiornamento, vedi [Aggiornamento bloccato](#aggiornamento-bloccato-update-stuck). Se il bootloader indica una scheda diversa o nessuna, non viene scritto nulla e il nodo si riavvia nel suo firmware.

Un nodo che non torna su via Bluetooth dopo la scrittura del bootloader può essere completato in entrambi i modi: installa il firmware dalla sua unità di aggiornamento via USB, oppure scollegalo, resettalo e usa **Riprendi aggiornamento firmware** nella scheda **Connessione**.

### Che cosa fa il bootloader nRF52

La versione 2.6.0 e successive del Bootloader nRF52 di Meshtastic fa quanto segue mentre l'unità di aggiornamento è attiva.

- **Backup.** `CURRENT.UF2` sull'unità è una copia del firmware installato. Copialo per fare un backup, oppure ricopialo sull'unità per reinstallare.
- **Schermo.** Su un nodo con schermo, il titolo mostra BOOTLOADER, ERASE, WRONG FILE o NO FIRMWARE, e una barra di avanzamento mostra la copia.
- **Segnalazione di guasto.** Dopo un guasto il bootloader lo registra una sola volta, e l'app mostra **Il bootloader ha segnalato un guasto:** con i valori `id`, `pc` e `info` la prima volta che legge l'unità durante un aggiornamento USB.
- **File sbagliato.** Un file firmware che la scheda non può accettare viene rifiutato come WRONG FILE.
- **Copia interrotta.** Se il cavo viene staccato a metà della copia, il nodo non ha alcun firmware. Ricollegalo e copia di nuovo il firmware una volta.
- **Inattività.** Dopo 6 minuti senza attività di aggiornamento, un nodo con firmware lo avvia. Un nodo senza firmware continua ad attendere.
- **Schede con un solo pulsante.** Il T1000-E e il MeshTracker X1 non hanno un pulsante di reset. Tieni premuto il pulsante per circa 3 secondi mentre il nodo si accende per entrare in modalità aggiornamento. Espelli l'unità dal computer per uscire senza copiare un file. L'aggiornamento USB dell'app non richiede alcun pulsante.

### Altre opzioni di flash

Per il ripristino o quando non sono disponibili né OTA né l'aggiornamento USB nell'app:
- Usa il [Web Flasher di Meshtastic](https://flasher.meshtastic.org)
- Oppure lo strumento CLI di [Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) su desktop

## Canali di versione

| Canale | Descrizione |
|---------|-------------|
| Stabile | Consigliato per la maggior parte degli utenti; versioni collaudate |
| Alpha | Versioni di anteprima; possono contenere errori |
| File locale | Flasha un file firmware che scegli tu, al posto di una versione scaricata. Il pulsante dice **Seleziona file locale**, e l'app ti chiede di confermare il nome del file prima del flash |

## Elenco di controllo prima dell'aggiornamento

Prima di aggiornare:
- [ ] Batteria sopra il 50%, consigliato. L'app stessa rifiuta di avviare un aggiornamento solo quando il nodo segnala il 10% o meno
- [ ] Una connessione stabile con il metodo con cui aggiorni: Bluetooth, Wi-Fi o USB
- [ ] Annota le impostazioni attuali (possono ripristinarsi con i cambi di versione principale)
- [ ] Leggi le note di rilascio per le modifiche incompatibili
- [ ] Aggiorna l'app MT_SW stessa, prima o insieme agli aggiornamenti del firmware, per garantire la compatibilità

## Dopo l'aggiornamento

Dopo la scrittura del firmware, l'app verifica l'aggiornamento e attende che il dispositivo torni online:

![Riavvio della radio mentre l'app attende la riconnessione](../../assets/screenshots/firmware_verifying.png)

Quando l'aggiornamento riesce:
- Il nodo si riavvia automaticamente
- La connessione Bluetooth viene ristabilita
- Verifica che le tue impostazioni siano intatte
- Conferma la nuova versione sulla scheda della radio in cima alla schermata Aggiornamento firmware — è mostrata anche nella pagina dei dettagli del nodo e nella schermata Connessioni

![Aggiornamento del firmware riuscito](../../assets/screenshots/firmware_success.png)

## Risoluzione dei problemi

### Aggiornamento bloccato {#update-stuck}

Se l'aggiornamento sembra bloccato:
- Dagli un minuto. Dopo aver scritto l'immagine, l'app attende fino a **60 secondi** che il nodo torni e segnali la sua nuova versione, quindi una pausa nel passaggio di verifica è normale.
- Se è ancora bloccato dopo, spegni e riaccendi il nodo.
- Riprova l'aggiornamento.

Il messaggio **Verifica scaduta. Il dispositivo non si è riconnesso in tempo.** significa che l'immagine è stata scritta ma il nodo non è tornato entro quella finestra. **Riprova** attende di nuovo il nodo senza scrivere nulla, e **Fatto** chiude la schermata. Se il nodo non torna ancora, spegnilo e riaccendilo, poi riapri la schermata Aggiornamento firmware e controlla la versione sulla scheda della radio prima di ripetere l'aggiornamento.

### L'aggiornamento non è terminato

Quando un aggiornamento si interrompe, la schermata riporta **L'aggiornamento non è terminato** con che cosa fare dopo. Quando l'unica spiegazione è un errore tecnico, dice che l'aggiornamento si è fermato prima di finire, e **Dettagli** mostra quell'errore. **Riprova** controlla di nuovo il nodo; quando un aggiornamento Bluetooth lo ha lasciato in attesa in modalità aggiornamento, la schermata propone invece l'aggiornamento di ripristino.

![Errore di aggiornamento del firmware](../../assets/screenshots/firmware_error.png)

### La radio non è entrata in modalità aggiornamento

Una radio nRF52 con un bootloader precedente alla 2.6.0 spesso si riavvia subito nel suo firmware quando un aggiornamento Bluetooth le chiede di attendere in modalità aggiornamento. La schermata lo dice quando valgono tutte queste condizioni: la radio ha accettato la richiesta di riavvio dell'aggiornamento Bluetooth, nessuna scansione l'ha trovata poi in modalità aggiornamento, il suo bootloader è più vecchio della 2.6.0 o non riportato, e l'app dispone di un bootloader più recente per quella scheda. Aggiorna il bootloader via USB, poi riprova l'aggiornamento Bluetooth: su Android, collega la radio all'app con un cavo e tocca **Aggiorna bootloader** in **Aggiornamenti firmware**; da un computer, segui [Aggiornare il bootloader nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), che si apre dal link **Scopri di più**. Se il bootloader è già aggiornato, dimentica la radio nelle impostazioni Bluetooth del telefono, abbinala di nuovo e riprova: un abbinamento obsoleto può anche impedirle di entrare in modalità aggiornamento.

### La radio non si avvia dopo l'aggiornamento

Un aggiornamento Bluetooth che si interrompe a metà può lasciare il nodo in attesa in modalità bootloader. Mentre l'app è disconnessa, la scheda **Connessione** mostra allora una scheda **Completa l'aggiornamento** con il nome del nodo. Tocca **Riprendi aggiornamento firmware** e tieni il nodo vicino perché l'app possa riflasharlo, oppure chiudi la scheda se l'aggiornamento non può essere completato dal telefono.

Se l'app ti ha detto che l'aggiornamento Bluetooth non è stato completato, segui l'istruzione che ti ha dato: collega il nodo via USB e salva il firmware sulla sua unità di aggiornamento. Anche uno strumento DFU seriale come `adafruit-nrfutil` funziona da un computer. Un bootloader nRF standard non può completare in modo affidabile un aggiornamento via aria interrotto.

Sul Bootloader nRF52 di Meshtastic 2.6.0 e successivi, un aggiornamento Bluetooth interrotto può ripartire da capo, e il punto in cui il nodo attende dipende dalla sua alimentazione:

- A batteria, attende l'aggiornamento Bluetooth, quindi **Riprendi aggiornamento firmware** può raggiungerlo.
- Collegato a un computer, mostra NO FIRMWARE e si presenta come unità di aggiornamento, non via Bluetooth. Copia il file `.uf2` del firmware della tua scheda sull'unità, oppure usa il [Web Flasher](https://flasher.meshtastic.org). Scollegalo per riprendere via Bluetooth. L'aggiornamento USB dell'app non può partire in questo caso.

Altrimenti, se il nodo non si avvia:
1. Prova a collegarlo via USB a un computer
2. Usa il web flasher in modalità recupero/DFU
3. Flasha una versione del firmware di cui sei sicuro
4. Controlla il Discord del progetto originale per i passaggi di recupero specifici del dispositivo

### Avvisi di compatibilità

Quando ti connetti, l'app confronta il firmware del nodo con due soglie e reagisce in modo diverso a ciascuna:

| Versione del firmware | Che cosa vedi | Che cosa succede |
|---|---|---|
| Sotto la **2.3.15** | **È richiesto un aggiornamento del firmware.** | L'app si disconnette dal nodo. Non opera con un firmware così vecchio. |
| Da **2.3.15** fino a, escluso, **2.5.14** | **È richiesto un aggiornamento del firmware** | Il nodo resta connesso, ma la finestra blocca il resto dell'app finché il firmware non viene aggiornato. Indica le versioni installata, minima e stabile più recente. **Aggiorna firmware** apre la schermata Aggiornamento firmware; **Disconnetti** scollega il nodo. |
| **2.5.14** o più recente | Nulla | — |

Una stringa di versione che l'app non riesce a interpretare viene ignorata anziché considerata troppo vecchia, così una lettura momentanea non disconnette un nodo funzionante.

## Argomenti correlati

- [Connessioni](connections) — riconnessione dopo un aggiornamento del firmware
- [Guida al flash del firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — procedura completa di flash del firmware su meshtastic.org
- [Dispositivi supportati](https://meshtastic.org/docs/hardware/devices) — verifica la compatibilità del firmware per dispositivo
- [FAQ](https://meshtastic.org/docs/faq/) — domande frequenti su meshtastic.org
