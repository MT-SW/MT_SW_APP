---
title: Impostazioni — Radio e utente
parent: Guida utente
nav_order: 7
last_updated: 2026-12-18
description: Configura l'hardware del nodo, le preimpostazioni LoRa, il profilo utente, la condivisione della posizione, la gestione dell'energia e la sicurezza.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Impostazioni — Radio e utente

Configura l'identità utente del nodo, la regione e i parametri LoRa, il comportamento di posizione e alimentazione, la connettività di rete e Bluetooth, e le impostazioni di sicurezza.

## Come funzionano queste schermate

Tutto si trova nella schermata **Impostazioni**. **Utente**, **LoRa**, **Canali** e **Sicurezza** sono elencati
direttamente lì, sotto **Configurazione**. **Dispositivo**, **Posizione**, **Energia**, **Rete**, **Schermo**
e **Bluetooth** si trovano un livello più in basso, sotto **Impostazioni → Configurazione dispositivo**.
**Rete** compare solo sui nodi con Wi-Fi o Ethernet, e **Bluetooth** solo sui nodi con Bluetooth.

Il campo **Cerca impostazioni** in cima alla schermata **Impostazioni** trova un'impostazione dal suo nome, dalla
sua descrizione o da un termine correlato, come *ttl* per **Limite di salti**. Scegliendo un risultato si
apre la schermata che contiene l'impostazione, la si raggiunge con lo scorrimento e la si evidenzia per un momento.
Mentre amministri un nodo remoto, i risultati escludono le impostazioni di questa app sul telefono.

Senza un nodo collegato, le schermate si aprono comunque e mostrano le impostazioni letta
l'ultima volta dal tuo nodo, sotto la riga *Collegati a una radio per modificare
queste impostazioni.* I comandi restano disattivati finché un nodo non si collega.

Le impostazioni usano i normali controlli: menu a tendina, interruttori e cursori:

| Controllo | Schermata |
|---------|------------|
| Menu a tendina | ![Un'impostazione a menu a tendina, aperta per mostrare l'elenco delle opzioni](../../assets/screenshots/settings_dropdown.png) |
| Interruttore | ![Un'impostazione con interruttore nella posizione accesa](../../assets/screenshots/settings_switch.png) |
| Cursore | ![Un'impostazione a cursore con il valore numerico attuale](../../assets/screenshots/settings_slider.png) |

## Impostazioni utente

### Profilo utente

In **Impostazioni → Utente**. La schermata mostra anche l'**ID nodo** e il **Modello hardware**, che sono di sola lettura.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Radioamatore con licenza (Ham) | Attivalo se possiedi una licenza di radioamatore. Attivarlo passa da una finestra di conferma, perché la modalità con licenza rimuove le chiavi di crittografia dei canali e invia tutto il traffico in chiaro. Sul firmware che firma i pacchetti, il riepilogo aggiunge che un NodeInfo firmato collega il tuo nominativo alla chiave del tuo nodo senza dimostrare che possiedi la licenza, e che la firma rileva le modifiche ma non rende il traffico privato né blocca il replay. Sul tuo nodo, poi, rinomina **Nome lungo** in **Nominativo** (fino a 7 caratteri) e aggiunge un **Nome lungo** separato e facoltativo, accodato al nominativo. Tramite amministrazione remota il campo resta **Nome lungo** | Disattivato |
| Nome lungo | Il nome che il tuo nodo trasmette. Fino a 24 byte con firmware 2.8 o successivo, e 39 con firmware più vecchio. Per rinominare un altro nodo solo su questo dispositivo, vedi [Nomi visualizzati](nodes#nomi-visualizzati) | Impostato dal firmware |
| Nome breve | Fino a quattro caratteri | Impostato dal firmware |
| Messaggio di stato | Un breve testo libero pubblico che gli altri nodi mostrano accanto al tuo, fino a 80 byte, cancellato con la **✕** nel campo. Il nodo lo trasmette alla mesh quando lo cambi e di nuovo ogni 12 ore. Richiede firmware 2.7.20 o successivo, e manca su quelli precedenti | Vuoto |
| Non messaggiabile | Segna il nodo come non monitorato o di infrastruttura, uno a cui nessuno dovrebbe provare a scrivere. Questa app lo mostra con un'icona nell'elenco dei nodi. Per cambiarlo serve il firmware 2.6.9 o successivo | Disattivato |

### Applicare le modifiche

La barra in basso compare appena cambi qualcosa. **Scarta** annulla la modifica, e l'altro pulsante la scrive sul nodo: si chiama **Salva e riavvia** sulle schermate che il firmware applica con un riavvio — Posizione, Rete, Bluetooth, Sicurezza e la maggior parte delle schermate dei moduli — e **Salva** in tutti gli altri casi.

Il messaggio di stato si salva con lo stesso **Salva**, ma non riavvia mai il nodo — e, come
il resto di questa schermata, può essere modificato anche su un nodo remoto che amministri.
Per il tuo nodo c'è una scorciatoia mentre è collegato: tieni premuto il tuo nodo
nell'[elenco dei nodi](nodes.md) e scegli **Aggiorna stato**. Il firmware più vecchio e
un nodo disconnesso non hanno la scorciatoia — il campo stesso resta il modo per farlo.

## Configurazione dispositivo

In **Impostazioni → Configurazione dispositivo → Dispositivo**. Queste impostazioni definiscono il ruolo del nodo nella mesh e il comportamento locale dell'hardware.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| GPIO pulsante / GPIO cicalino | Avanzato: a quali pin sono collegati il pulsante utente e il cicalino PWM | 0 (predefinito della scheda) |
| Ruolo dispositivo | Comportamento del nodo: **Client**, **Client silenzioso**, **Client nascosto**, **Client base**, **Router**, **Router tardivo**, **Tracker**, **Sensore**, **TAK**, **TAK Tracker** oppure **Lost and Found**. La descrizione del ruolo scelto compare sotto il campo. Scegliere **Router** o **Router tardivo** apre una finestra in cui confermi di aver letto le indicazioni sul ruolo del dispositivo prima che **Accetta** diventi attivo | Client |
| Disattiva battito LED | Controlla il LED di stato lampeggiante. Nonostante l'etichetta, l'interruttore è acceso quando il LED lampeggia | Acceso (LED lampeggia) |
| Doppio tocco come pulsante | Tratta un doppio tocco su un accelerometro supportato come una pressione del pulsante | Disattivato |
| Intervallo di trasmissione info nodo | Ogni quanto il nodo si ri-annuncia. Un menu a tendina di intervalli fissi: **Non impostato**, poi da 3 a 72 ore | 3 ore |
| Modalità di ritrasmissione | Quali pacchetti il nodo inoltra: **Tutti**, **Tutti senza decodifica**, **Solo locali**, **Solo noti**, **Nessuno** o **Solo portnum principali**. La descrizione della modalità scelta compare sotto il campo. **Nessuno** non è consentito con i ruoli Router | Tutti |
| Fuso orario | Stringa di fuso orario POSIX per le date sullo schermo del nodo e nel suo registro. **Usa il fuso orario di questo dispositivo** lo compila dal telefono o dal computer che esegue l'app, e la **✕** lo cancella | Vuoto |
| Ping ad hoc con triplo clic | Invia una posizione sul canale principale quando il pulsante utente viene premuto tre volte | Attivo |

## Configurazione LoRa

In **Impostazioni → LoRa**. Queste impostazioni decidono dove e come il nodo trasmette. Regione, preimpostazione e le impostazioni manuali del modem sono nella scheda **Opzioni**. Le altre sono nella scheda **Avanzate**.

> ⚠️ **Importante:** Operare senza la regione corretta può violare le normative radio locali. Vedi la [guida alla configurazione della regione](https://meshtastic.org/docs/getting-started/initial-config) su meshtastic.org per i dettagli.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Larghezza di banda (kHz) | Solo modalità manuale: la larghezza di banda del canale in kHz, digitata direttamente. Sulla regione a 2,4 GHz l'app offre invece un elenco delle larghezze di banda supportate dal tuo nodo, con in testa **Predefinita (812,5 kHz)**. Un valore salvato che non è in quell'elenco appare come *Non supportato* e blocca il salvataggio finché non ne scegli uno supportato | Dalla preimpostazione |
| Rapporto di codifica | Solo modalità manuale: da 5 a 8, il denominatore di 4/n. Più ridondanza costa tempo in aria | Dalla preimpostazione |
| Sovrascrittura rapporto di codifica | Solo modalità preimpostazione, firmware 2.7.18 o successivo: alza il rapporto di codifica della preimpostazione per una correzione d'errore maggiore, mantenendo la sua larghezza di banda e il suo fattore di diffusione. Sono offerti solo i rapporti superiori a quello della preimpostazione, e una preimpostazione già a 4/8 non ne ha. I nodi sulla stessa preimpostazione continuano a sentirsi, ma ogni pacchetto richiede più tempo in aria e usa più del ciclo di lavoro. Passare a una preimpostazione che già soddisfa la sovrascrittura la riporta al valore predefinito della preimpostazione | Predefinito della preimpostazione |
| Sovrascrittura frequenza | Sostituisce direttamente la frequenza operativa calcolata, in MHz. Non la corregge di un offset. Finché è 0, il campo mostra la frequenza calcolata con **Auto** accanto | 0 (usa calcolata) |
| Slot di frequenza | Quale slot della banda della regione usare. A 0 è la regione a scegliere, di solito dal nome del canale principale, e il campo mostra quello slot con **Auto** accanto | 0 (automatico) |
| Limite di salti | Quante volte un messaggio può essere ripetuto prima di smettere di essere inoltrato, da 0 a 7 | 3 |
| Ignora MQTT | Scarta i pacchetti arrivati da MQTT invece che via radio. Il firmware lo attiva da solo ogni volta che imposti una regione con un limite di ciclo di lavoro — le bande UE, la Thailandia e l'Ucraina 433 | Disattivato, finché non imposti una regione con limite di ciclo |
| OK per MQTT | Consenti che i tuoi pacchetti vengano inoltrati a MQTT dai gateway | Disattivato |
| Sovrascrivi ciclo di lavoro | Ignora il limite del ciclo di lavoro della regione. Illegale nella maggior parte delle regioni; attivalo solo dove la tua licenza lo consente | Disattivato |
| Ventola PA disattivata | Spegne la ventola dell'amplificatore di potenza. Mostrata solo sull'hardware che ne ha una | Disattivato |
| Preimpostazioni | Compromesso tra velocità e portata, elencato con il nome completo come **Long Range - Fast**. Vedi [Preimpostazioni del modem](#preimpostazioni-del-modem) | Long Fast. Quando un nodo con firmware 2.8 o successivo viene impostato per la prima volta sulla regione Stati Uniti, l'app sceglie Long Turbo |
| Regione | Regione normativa per le bande di frequenza. Devi impostarla prima di trasmettere. Con firmware 2.8 o successivo, la prima regione impostata crea anche la chiave di identità del nodo e gli assegna un nuovo numero di nodo | Non impostata (da configurare) |
| Guadagno RX potenziato | Guadagno di ricezione extra sulle radio SX126x; consuma un po' più di corrente | Acceso |
| Fattore di diffusione | Solo modalità manuale: da 5 a 12. Più alto si diffonde più lontano ma più lentamente. Sulle radio SX127x (RF95) il firmware non accetta 5 o 6 e usa 11 al loro posto | Dalla preimpostazione |
| Trasmissione attivata | Spegnerla rende il nodo solo in ricezione | Acceso |
| Potenza di trasmissione | In dBm. 0 usa la potenza più alta consentita nella regione, adatta alla maggior parte dei nodi | 0 (massimo della regione) |
| Modalità trasparente | Rende il nodo un semplice modem LoRa per un altro programma come meshtasticd. L'app chiede conferma prima di attivarla, perché messaggi, posizioni, aggiornamenti dei nodi e amministrazione remota smettono di funzionare dall'app mentre è accesa. Puoi cambiarla solo sul nodo a cui sei collegato; un nodo remoto che l'ha accesa la mostra in sola lettura, perché l'amministrazione remota non raggiunge un nodo in modalità trasparente. Il firmware che non la supporta ignora l'impostazione, e il salvataggio lo dice. Vedi [Modalità trasparente](connections#modalità-trasparente) | Disattivato |
| Usa preimpostazione | Spegnilo per impostare a mano **Fattore di diffusione**, **Rapporto di codifica** e **Larghezza di banda** invece di prenderli dalla preimpostazione del modem | Acceso |

L'elenco delle preimpostazioni è anche filtrato in base a ciò che la tua regione consente per legge, quindi una preimpostazione
consentita in una regione non compare in un'altra. Cambiare regione può quindi rendere illegale la preimpostazione
attuale — l'app la sistema da sola, passando alla preimpostazione predefinita della regione invece di lasciare un'impostazione
inutilizzabile. L'elenco delle regioni è a sua volta filtrato in base a ciò che supporta il tuo firmware, quindi
le regioni aggiunte nella 2.8 compaiono solo con la 2.8 o successive, insieme a quella che il nodo ha già impostata.

Alcune regioni sono allocazioni per radioamatori, le cui preimpostazioni possono essere usate solo da operatori con licenza. Con firmware 2.8 o successivo l'app riconosce quali sono quelle regioni e mostra in grigio l'intero elenco **Preimpostazioni** finché **Radioamatore con licenza (Ham)** non è attivo per il nodo che stai configurando; il testo sotto il campo lo dice mentre è in grigio.

### Preimpostazioni del modem

Le preimpostazioni Lite, Narrow, Medium Turbo e Tiny richiedono firmware 2.8 o successivo — l'app le nasconde sui nodi più vecchi.

Questa tabella usa i nomi brevi. Il menu a tendina **Preimpostazioni** scrive per esteso ciascuna, come **Long Range - Fast**, **Short Range - Turbo** e **Lite - Slow**.

I valori di **Limite SNR** sono negativi di proposito. LoRa può decodificare segnali *sotto* il livello di rumore, quindi un limite più negativo significa che la preimpostazione tollera un segnale più debole e rumoroso (più portata). Vedi [Come funziona il misuratore di segnale](signal-meter) per la spiegazione completa.

| Preimpostazione | Portata | Velocità | Limite SNR | Ideale per |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Città fitta con vista diretta; applicazioni con molti dati |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Quartieri urbani; edifici a qualche isolato di distanza |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Corto raggio in periferia; densità di edifici moderata |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Zone periferiche; densità di edifici moderata |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Periferia/campagna; portata moderata con velocità più bassa |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Portata simile a Long Fast ma con larghezza di banda di 500 kHz; trasmissione più veloce |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Uso generale (predefinita)** — portata e velocità equilibrate |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Campagna con qualche rilievo; uso occasionale |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | Banda SRD UE 866 MHz (larghezza 125 kHz); paragonabile a Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | Banda SRD UE 866 MHz (larghezza 125 kHz); paragonabile a Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | Banda UE 868 MHz (larghezza 62,5 kHz); evita interferenze con altri dispositivi |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | Banda UE 868 MHz (larghezza 62,5 kHz); paragonabile a Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Come Medium Fast ma con larghezza di banda di 500 kHz; non legale in ogni regione. Richiede firmware 2.8 o successivo |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Bande radioamatoriali che limitano la larghezza occupata; queste preimpostazioni usano 15,6 kHz. Richiede firmware 2.8 o successivo, una radio SX126x o SX127x e un TCXO di ±5 ppm o migliore |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Stesse restrizioni di banda di Tiny Fast, portata maggiore. Stessi requisiti di firmware, nodo e TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Obsoleta. Ancora selezionabile, ma potrebbe essere rimossa in una futura versione del firmware |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Obsoleta. Il firmware 2.6.5 e successivi non la supportano più |

#### Scegliere una preimpostazione del modem

La preimpostazione del modem controlla il compromesso fondamentale tra **portata** e **velocità di dati**:

- **Le preimpostazioni più lente** usano più diffusione, rendendo decodificabili segnali più deboli (limite SNR più basso). Questo significa più portata ma meno byte al secondo.
- **Le preimpostazioni più veloci** mettono più dati in ogni trasmissione ma richiedono un segnale più forte per essere decodificate.

**Indicazioni pratiche:**

- **Mesh urbana (molti nodi, distanze brevi):** Usa **Long Fast** (predefinita) oppure **Short Fast**. Una velocità più alta significa meno congestione del tempo in aria quando molti nodi condividono il canale.
- **Mesh rurale/rada (pochi nodi, distanze lunghe):** Usa **Long Moderate**. La portata conta più della velocità quando i nodi sono lontani.
- **Conformità normativa UE 866/868 MHz:** Usa **Lite Fast**, **Lite Slow**, **Narrow Fast** o **Narrow Slow** — sono ottimizzate per le bande SRD UE/868 MHz con larghezze di banda più strette.
- **Collegamenti fissi di infrastruttura:** Usa **Short Turbo** oppure **Long Turbo** per collegamenti punto-punto dedicati con buone antenne e vista diretta.
- **Ambienti misti:** Resta su **Long Fast** — è la predefinita della comunità e garantisce la compatibilità con gli altri nella tua zona.

Tutti i nodi sullo stesso canale devono usare la stessa preimpostazione del modem. Nodi con preimpostazioni diverse non possono comunicare, anche se condividono la stessa frequenza e la stessa chiave di crittografia.

Le stime di portata nella tabella [Preimpostazioni del modem](#preimpostazioni-del-modem) presuppongono terreno piatto e antenne modeste. Un vantaggio di altezza (collina, tetto) aumenta molto la portata effettiva. Un Router ben posizionato con Long Fast può spesso superare un nodo a livello del suolo con Long Slow.

## Configurazione schermo

In **Impostazioni → Configurazione dispositivo → Schermo**. Questi controllano lo **schermo del nodo**, non quello dell'app.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Orologio a 12 ore | Mostra l'orologio del nodo in formato a 12 ore invece che a 24 | Disattivato |
| Punta sempre a nord | Mostrata solo per un nodo con firmware precedente alla 2.7.1, oppure finché l'impostazione è ancora accesa. Il firmware 2.7.1 e successivi la ignorano: lo stile della bussola si sceglie sul nodo, nel suo menu **Bussola** | Disattivato |
| Titolo in grassetto | Disegna il testo del titolo della schermata in grassetto | Disattivato |
| Intervallo di rotazione | Ogni quanto il nodo passa da solo alla schermata successiva: **Non impostato** (mai), oppure da 15 secondi a 15 minuti | Non impostato |
| Orientamento bussola | Offset di rotazione per la rosa dei venti: **0°**, **90°**, **180°** o **270°**, ciascuno con una variante **Invertita** | 0° |
| Modalità schermo | Layout dello schermo: **Layout predefinito 128x64**, **Ottimizzato per display a 2 colori**, **Barra superiore invertita per display a 2 colori** oppure **Display TFT a colori pieni** | Predefinito, oppure colore sui nodi con schermo a colori |
| Unità di visualizzazione | **Metriche** o **Imperiali** sullo schermo del nodo | Metriche |
| Ruota schermo | Ruota il display per un montaggio capovolto | Disattivato |
| Nomi lunghi dei nodi | Mostra i nomi completi dei nodi sullo schermo del nodo invece dei nomi brevi. Mostrata per firmware 2.7.13 e successivi | Disattivato |
| Bolle dei messaggi | Disegna i messaggi sullo schermo del nodo come bolle. Mostrata per firmware 2.7.19 e successivi | Acceso per uno schermo a colori di 200 pixel o più, altrimenti disattivato |
| Tipo OLED | Sostituisce il rilevamento automatico dell'OLED: **Rileva automaticamente**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** oppure **SH1107 ruotato** | Rileva automaticamente |
| Schermo acceso per | Per quanto tempo il display resta illuminato dopo una pressione del pulsante o un messaggio ricevuto: da 15 secondi a 1 ora, oppure **Sempre acceso** | 10 minuti |
| Riattiva schermo al tocco o al movimento | Accende lo schermo quando il nodo viene toccato o spostato. Richiede un accelerometro | Disattivato |

## Configurazione posizione

In **Impostazioni → Configurazione dispositivo → Posizione**. Queste impostazioni decidono da dove viene la posizione del nodo e con che frequenza viene condivisa.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Intervallo di trasmissione | Il tempo massimo che il nodo passa senza trasmettere la sua posizione: **Non impostato**, oppure da 1 minuto a 72 ore | 1 ora |
| Posizione fissa | Trasmette una **Latitudine**, una **Longitudine** e una **Altitudine** inserite a mano invece di un fix GPS in tempo reale. **Imposta dalla posizione di questo dispositivo** le compila dal telefono o dal browser che esegue l'app. Su Android, quando l’app non ha accesso alla posizione precisa, prima lo chiede e tu scegli precisa o approssimativa. Il pulsante che imposta la posizione fissa dalla tua posizione ora funziona anche sul computer. | Disattivato |
| GPIO abilitazione GPS / GPIO ricezione GPS / GPIO trasmissione GPS | Avanzato: i pin a cui è collegato un modulo GPS aggiuntivo. Nascosti sulle schede il cui produttore ha già collegato il GPS, a meno che un pin non contenga già un valore | 0 |
| Modalità GPS | **Abilitato**, **Disabilitato** oppure **Non presente**. Nascosta mentre **Posizione fissa** è attiva | Dipende dall'hardware |
| Distanza minima | In metri. Con **Posizione intelligente** attiva, quanto devi spostarti prima che venga considerata una trasmissione | 100 m |
| Intervallo minimo | Con **Posizione intelligente** attiva, il tempo minimo tra due trasmissioni una volta raggiunta la distanza | 5 minuti |
| Opzioni di posizione | Un gruppo di caselle per scegliere quali campi viaggiano insieme alla posizione, come altitudine, suo riferimento e precisione, satelliti visibili e marca temporale | **Altitudine**, **L'altitudine è il livello medio del mare**, **Velocità del veicolo**, **Direzione del veicolo**, **DOP**, **Numero di satelliti** |
| Posizione intelligente | Trasmette in base al movimento invece che solo all'orologio | Attivo |
| Intervallo di aggiornamento | Ogni quanto il nodo chiede al suo GPS un fix. Nascosto mentre **Posizione fissa** è attiva | 2 minuti |

## Configurazione energia

In **Impostazioni → Configurazione dispositivo → Energia**. Queste impostazioni bilanciano la durata della batteria con la disponibilità.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Override moltiplicatore ADC | Attiva una correzione manuale per le letture della tensione della batteria | Disattivato |
| Override ADC | Il fattore di correzione stesso, mostrato solo mentre l'override è attivo | — |
| Indirizzo I2C INA_2XX della batteria | Indirizzo di un sensore di potenza esterno della serie INA, se montato | 0 |
| Tempo minimo di veglia | Il tempo più breve in cui il nodo resta sveglio una volta risvegliato | 10 secondi |
| Risparmio energetico | Dormi il più possibile. Sui ruoli Tracker e Sensore include anche la radio LoRa. Non adatto a un nodo che usi con l'app, né a uno senza pulsante utente | Disattivato |
| Spegnimento alla perdita di alimentazione | Quanto tempo dopo che l'alimentazione esterna viene tolta il nodo si spegne. **Non impostato** lo disattiva, e i valori sotto i 30 secondi vengono portati a 30 | Non impostato |
| Durata del sonno profondo | Quanto dura lo stato di sonno più profondo | — |
| Tempo di attesa del Bluetooth | Quanto attendere che un telefono si colleghi prima di dormire | 1 minuto |

## Configurazione rete

In **Impostazioni → Configurazione dispositivo → Rete**, sui nodi con Wi-Fi o Ethernet. Quando il nodo è collegato
a una rete, una scheda **Connessioni attuali:** in alto mostra il suo **IP Wi-Fi:** oppure **IP Ethernet:**.

> ⚠️ **Attenzione:** Attivare **WiFi attivato** o **Ethernet attivato** termina la connessione Bluetooth tra il telefono e il nodo. Dopo, ricollegati via rete dalla schermata [Connessioni](connections), oppure spegni di nuovo il Wi-Fi dallo schermo del nodo o via USB. Salvare questa schermata riavvia sempre il nodo.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Modalità indirizzo | **DHCP**, oppure **Statico** con i quattro campi dell'indirizzo che seguono | DHCP |
| Ethernet attivato | Usa una connessione cablata. Mostrata solo sull'hardware che ha Ethernet | Disattivato |
| IP / Gateway / Sottorete / DNS | L'indirizzo statico, mostrato solo quando **Modalità indirizzo** è **Statico** | — |
| Server NTP | Server di sincronizzazione dell'ora | `meshtastic.pool.ntp.org` |
| Password | Password della rete. Compare solo quando **WiFi attivato** è attivo | — |
| Server Rsyslog | Server di registrazione remota | — |
| SSID | Nome della rete a cui connettersi. Compare solo quando **WiFi attivato** è attivo. **Scegli una rete Wi-Fi dall'elenco** mostra le reti a 2,4 GHz intorno al telefono o al computer (la rete attuale è in cima, un lucchetto contrassegna le reti con password). Dopo aver scelto una rete con password, una finestra separata la chiede, e dopo **Connetti** la radio riceve subito la rete e la password e si unisce (come **Invia**); una rete senza password si collega subito. L'app non legge mai le password salvate del telefono. **Scansiona codice QR Wi-Fi** lo compila insieme a **Password** da un codice QR Wi-Fi standard; su Android, avvicinare il telefono a un tag NFC Wi-Fi mentre questa schermata è aperta fa la stessa cosa, e l'app propone di aprire le impostazioni di sistema se l'NFC è spento | — |
| Trasmissione UDP | Condividi il traffico della mesh con gli altri nodi sulla rete locale | Disattivato |
| WiFi attivato | Collega il nodo al Wi-Fi | Disattivato |

![Configurazione rete con un indirizzo IPv4 statico inserito](../../assets/screenshots/settings_ipv4_field.png)

## Configurazione Bluetooth

In **Impostazioni → Configurazione dispositivo → Bluetooth**, sui nodi con Bluetooth.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Bluetooth attivato | Accende o spegne il Bluetooth del nodo | Acceso, tranne su alcuni nodi con schermo a colori |
| PIN fisso | Codice PIN per l'abbinamento, usato con **PIN fisso**. Deve essere di sei cifre da 100000 a 999999, quindi non è ammesso uno zero iniziale. Il campo diventa rosso e **Salva** resta disattivato quando hai modificato il PIN rendendolo non valido, oppure quando **Modalità di abbinamento** è **PIN fisso** e il PIN non è valido | 123456 |
| Modalità di abbinamento | **PIN casuale**, **PIN fisso** oppure **Nessun PIN (Just Works)** | **PIN casuale** sui nodi con schermo, **PIN fisso** su quelli senza |

## Configurazione sicurezza

In **Impostazioni → Sicurezza**. La schermata è raggruppata in schede: **Autenticità dei pacchetti**, **Chiave per messaggi diretti** (la coppia di chiavi del tuo nodo), **Chiavi di amministrazione**, **Registri** e **Amministrazione**.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Chiave di amministrazione | Chiavi pubbliche autorizzate ad amministrare questo nodo da remoto, fino a tre | Nessuna |
| Chiavi di backup | Salva su questo telefono una copia cifrata delle chiavi del nodo. Solo per il tuo nodo, e non nell'app desktop | — |
| Registri di debug | Emette il registro di debug in tempo reale via seriale, e visualizza ed esporta via Bluetooth i registri dei nodi con la posizione oscurata | Disattivato |
| Elimina backup delle chiavi | Rimuove da questo telefono il backup delle chiavi salvato | — |
| Dispositivo gestito | Blocca l'intero elenco Configurazione, non solo i canali — ogni impostazione del nodo diventa di sola lettura e solo un amministratore può cambiare qualcosa. Selezionabile solo quando una **Chiave di amministrazione** contiene una chiave da 32 byte, e salvare senza più una chiave di amministrazione da 32 byte lo disattiva. L'app controlla solo la lunghezza, quindi verifica che un dispositivo amministratore possieda la chiave privata corrispondente prima di attivarlo. Se si perdono tutte le chiavi di amministrazione, l'unico ripristino è cancellare il nodo con il [Web Flasher](https://flasher.meshtastic.org) | Disattivato |
| Chiave privata | La chiave privata del tuo nodo (da trattare con cura). Mostrata oscurata quando vedi un altro nodo tramite amministrazione remota — il firmware non la invia | Generata dal nodo |
| Livello di protezione | Come vengono trattati i pacchetti non firmati: **Rigoroso — Richiedi autenticazione**, **Bilanciato — Preferisci autenticati** oppure **Compatibile — Accetta non firmati**. Richiede firmware che supporti la firma dei pacchetti; **Rigoroso** chiede conferma | Compatibile |
| Chiave pubblica | La chiave pubblica del tuo nodo (sola lettura) | Derivata dalla chiave privata |
| Rigenera chiave privata | Crea una nuova coppia di chiavi per questo nodo, dopo una conferma. Ogni peer che conosceva la tua vecchia chiave deve impararne una nuova | — |
| Ripristina chiavi | Riscrive sul nodo le chiavi salvate nel backup (disponibile una volta che esiste un backup) | — |
| Console seriale | Console seriale tramite l'API Stream | Attivo |

### Modalità blocco

La modalità blocco cifra la memoria del dispositivo e richiede una passphrase per ogni
connessione. Serve un firmware che la supporti; la riga non compare altrimenti.

> ⚠️ **Attenzione:** Non esiste recupero della passphrase. Se la perdi, per riaverla bisogna
> cancellare il dispositivo, e questo distrugge le sue chiavi, i canali e le impostazioni.

Attivarla chiede di impostare e confermare una passphrase, e di confermare che **blocca la porta di debug (SWD)
sull'hardware dove il blocco ha effetto**. Quella parte non si annulla dall'app. Disattivare il blocco
più tardi decifra la memoria e riavvia il dispositivo, ma la porta resta bloccata. Riaprirla richiede una
cancellazione completa del chip con una sonda di debug, che distrugge tutto ciò che è sul dispositivo.

Insieme alla passphrase imposti i limiti che chiudono automaticamente una sessione:

| Campo | Cosa fa |
|---|---|
| Avvii rimanenti | Quanti avvii del dispositivo sopravvive lo stato sbloccato. Parte da 50 |
| Ore fino alla scadenza | Durata in tempo reale dello stato sbloccato |
| Limite di sessione (minuti) | Un limite per avvio, sul tempo di attività, dello stato sbloccato. 0, il predefinito, significa nessun limite |

Una volta attiva, la riga dice *Attiva — memoria cifrata, questa connessione autenticata*
quando è sbloccata, oppure *Attiva — inserisci la passphrase per sbloccare questa connessione*
quando non lo è. **Blocca ora** termina subito la sessione attuale. Le passphrase
sbagliate ripetute sono limitate da un ritardo crescente prima che tu possa riprovare.

## Argomenti correlati

- [Impostazioni — Moduli e amministrazione](settings-module-admin) — moduli facoltativi e amministrazione del dispositivo
- [Misuratore di segnale](signal-meter) — come le preimpostazioni del modem influenzano le soglie di qualità del segnale
- [Configurazione LoRa](https://meshtastic.org/docs/configuration/radio/lora) — riferimento dettagliato delle impostazioni LoRa su meshtastic.org
- [Configurazione iniziale](https://meshtastic.org/docs/getting-started/initial-config) — guida alla regione su meshtastic.org
