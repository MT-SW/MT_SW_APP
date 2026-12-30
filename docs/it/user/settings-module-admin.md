---
title: Impostazioni — Moduli e amministrazione
parent: Guida utente
nav_order: 8
last_updated: 2026-12-27
description: Configura i moduli facoltativi (MQTT, telemetria, messaggi predefiniti, TAK e altri) ed esegui l'amministrazione del dispositivo.
aliases:
  - modules
  - module-config
  - administration
---

# Impostazioni — Moduli e amministrazione

Configura i moduli facoltativi ed esegui l'amministrazione del dispositivo. I moduli estendono MT_SW con funzioni specializzate — ognuno può essere attivato o disattivato in modo indipendente.

Attiva solo i moduli che usi. Disattivare i moduli inutilizzati riduce il tempo di trasmissione, risparmia batteria e semplifica la configurazione. Un modulo che ti aspetti può mancare per tre motivi: il ruolo del tuo nodo non lo attiva, il tuo firmware è più vecchio della versione che lo ha introdotto, oppure la build del firmware lo esclude per questo hardware.

Le impostazioni dei moduli usano un layout a schede con interruttori, menu a tendina, campi di testo e cursori:

![Un'impostazione a interruttore in posizione attiva](../../assets/screenshots/settings_switch.png)

![Un'impostazione a menu a tendina, aperta per mostrare l'elenco delle opzioni](../../assets/screenshots/settings_dropdown.png)

![Un'impostazione a campo di testo con un valore inserito](../../assets/screenshots/settings_text_field.png)

![Una scheda delle impostazioni di un modulo con il titolo e i comandi raggruppati](../../assets/screenshots/settings_titled_card.png)

## Configurazione dei moduli

Ogni modulo si trova in **Impostazioni → Configurazione moduli**.

Salvando una schermata di modulo il nodo si riavvia: il pulsante dice **Salva e riavvia**, e il nodo non è raggiungibile per alcuni secondi. Notifica esterna e Faro mesh fanno eccezione: il loro pulsante dice **Salva**. Notifica esterna può comunque riavviare il nodo per alcune modifiche, mentre una modifica al Faro mesh si applica senza riavvio.

### Modulo MQTT

Collega i messaggi della mesh a un broker MQTT e viceversa, per la connessione a internet. È così che estendi la tua mesh oltre la portata di LoRa o la integri con i sistemi di domotica.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Indirizzo | Indirizzo del broker MQTT | `mqtt.meshtastic.org` |
| Crittografia attiva | Pubblica i pacchetti ancora cifrati con la chiave del canale | Attivo |
| Output JSON attivo | Pubblica e riceve i messaggi MQTT in formato JSON. Visibile solo per un nodo con firmware più vecchio della 2.8, che ha rimosso il supporto JSON, oppure finché l'impostazione è ancora attiva | Disattivato |
| Segnalazione sulla mappa | Pubblica la posizione sulla mappa pubblica — vedi la scheda di segnalazione sulla mappa che segue | Disattivato |
| Proxy client MQTT | Lascia che l'app collegata trasporti il traffico MQTT del nodo, invece che il nodo raggiunga da solo il broker | Disattivato |
| MQTT attivo | Attiva il ponte MQTT | Disattivato |
| Proxy MQTT in questa app | La parte lato app di **Proxy client MQTT**: indica se questa app fa da ripetitore. Mostra se il ripetitore è in funzione, e può essere attivato solo mentre **MQTT attivo** e **Proxy client MQTT** sono entrambi attivi. Vedi [MQTT](mqtt) | — |
| Password | Password di autenticazione | Quella del broker pubblico |
| Topic principale | Percorso base del topic MQTT | `msh` |
| TLS attivo | Usa una connessione sicura | Disattivato |
| Nome utente | Nome utente di autenticazione | Quello del broker pubblico |

Attivando **Segnalazione sulla mappa** compare una scheda di consenso intitolata *Consenso alla condivisione dei dati del nodo non cifrati
via MQTT*, con un interruttore **Accetto.** sotto. Il resto della scheda non esiste sullo schermo
finché non accetti:

| Impostazione | Descrizione |
|---------|-------------|
| Accetto. | Consenso esplicito a trasmettere i dati del tuo nodo, inclusa una posizione approssimativa, non cifrati. Senza di esso la segnalazione sulla mappa non parte |
| Intervallo di pubblicazione sulla mappa | Ogni quanto segnalare. Un menu a tendina di intervalli fissi da 1 ora a 72 ore — non ne viene offerto uno più breve |
| Cursore di precisione | Il cursore non ha una propria etichetta. Imposta quanto grossolanamente viene pubblicata la tua posizione, da 12 a 15; la riga sotto riporta *±* la distanza risultante, nelle tue unità |

Vedi [MQTT](mqtt) per una guida dettagliata all'uso, comprese la crittografia, la privacy e la configurazione del broker.

### Modulo seriale

Attiva la comunicazione sulla porta seriale per le integrazioni con dispositivi esterni (moduli GPS, sensori o hardware personalizzato). Quando è attivo, la porta seriale del nodo può inviare e ricevere dati protobuf o di testo, permettendo a microcontrollori o computer esterni di interagire con la mesh.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Baud | Velocità della porta, da **110 Baud** a **921600 Baud** | Predefinito |
| Eco | Rimanda al mittente i pacchetti che invii sulla porta seriale | Disattivato |
| Modalità | Quale protocollo parla la porta: **Predefinito**, **Semplice**, **Protobuf**, **Messaggio di testo**, **Posizioni NMEA**, oppure **CalTopo**, più `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` e `LOGTEXT` con i nomi del firmware | Predefinito |
| Sostituisci la porta della console | Prende il controllo della porta che di solito usa la console di debug | Disattivato |
| Pin GPIO di ricezione dati (rxd) / Pin GPIO di trasmissione dati (txd) | Pin GPIO per la connessione seriale | 0 |
| Seriale attiva | Attiva la comunicazione seriale | Disattivato |
| Timeout | Quanto attendere prima di considerare i dati ricevuti un pacchetto completo. 0 usa 250 ms | 0 |

### Modulo Notifica esterna

Controlla gli avvisi con cicalino, LED o vibrazione sull'hardware del nodo. È utile per i dispositivi che devono segnalare fisicamente l'arrivo di un messaggio — particolarmente utile per installazioni incustodite o all'aperto.

Ci sono due attivazioni indipendenti — un **messaggio** in arrivo e un carattere campanello ricevuto —
e ciascuna può comandare separatamente il LED, il cicalino e il motorino di vibrazione, dando sei interruttori. Il firmware
accende il modulo e sceglie le uscite, su hardware che ha un cicalino, un motorino di vibrazione
o un LED di notifica; altrove tutto parte spento.

| Impostazione | Descrizione |
|---------|-------------|
| Attivo | Se il pin del LED è attivo alto o basso. Compare una volta impostato **Pin GPIO di uscita** |
| Avvisa alla ricezione di un campanello / Avvisa cicalino GPIO alla ricezione di un campanello / Avvisa vibrazione GPIO alla ricezione di un campanello | Quali uscite si attivano alla ricezione di un carattere campanello |
| Avvisa alla ricezione di un messaggio / Avvisa cicalino GPIO alla ricezione di un messaggio / Avviso vibrazione | Quali uscite si attivano alla ricezione di un messaggio |
| Notifica esterna attiva | Interruttore generale del modulo |
| Durata dell'uscita GPIO | Quanto dura un singolo avviso |
| Timeout di insistenza | Ripete l'avviso per questo tempo finché non viene confermato. **Non impostato** disattiva l'insistenza |
| Pin GPIO di uscita | Pin a cui è collegato il LED |
| Pin GPIO del cicalino di uscita | Pin a cui è collegato il cicalino |
| Pin GPIO della vibrazione di uscita | Pin a cui è collegato il motorino di vibrazione |
| Suoneria | Il tono riprodotto da un cicalino PWM, in RTTTL. Può essere importato da un file |
| Usa I2S come cicalino | Invia l'avviso attraverso un'uscita audio I2S |
| Usa cicalino PWM | Pilota il cicalino con PWM, che consente toni invece di una sola nota. Compare una volta impostato **Pin GPIO del cicalino di uscita** |

### Modulo Store & Forward

Conserva i messaggi destinati ai nodi temporaneamente offline, poi li riproduce quando quei nodi si ricollegano. Essenziale per le mesh in cui i nodi entrano e escono dalla portata regolarmente — assicura che i messaggi non vadano persi durante brevi disconnessioni. Un server richiede un ESP32 con PSRAM o un nodo `meshtasticd` su Linux. Un nodo con ruolo Router o Router Late agisce da server anche con l'impostazione server disattivata.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Numero massimo di messaggi restituiti alla richiesta | Il massimo di messaggi memorizzati restituiti per richiesta. 0 usa 25 | 0 |
| Finestra di restituzione della cronologia | Quanto indietro, in minuti, vengono restituiti i messaggi memorizzati. 0 usa 240 | 0 |
| Numero di record | Il massimo di messaggi da memorizzare. 0 usa tre quarti della PSRAM libera | 0 |
| Invia battito | Annuncia periodicamente che questo nodo è un server store-and-forward | Disattivato |
| Server | Agisce da server store-and-forward per la mesh | Disattivato |
| Store and Forward attivo | Attiva store and forward | Disattivato |

### Modulo Test di portata

Strumento automatico per valutare la qualità del collegamento tra i nodi. Quando è attivo, il nodo trasmette periodicamente messaggi di test con contatori progressivi. Un nodo ricevitore registra questi messaggi, così puoi allontanarti a piedi o in auto e poi analizzare a quale distanza hanno smesso di arrivare.

Il test di portata funziona solo su un canale primario protetto. Finché il tuo canale primario usa ancora
la chiave predefinita, i controlli di intervallo e CSV restano disattivati — puoi comunque spegnere
un modulo già attivo — e salvando il modulo viene forzatamente disattivato se il canale è tornato
pubblico.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Test di portata attivo | Attiva il test di portata | Disattivato |
| Salva | Registra i dati di test ricevuti come CSV nel filesystem del nodo. Solo nodi ESP32 | Disattivato |
| Intervallo di invio | Tempo tra una trasmissione di test e l'altra, scelto da un menu a tendina di intervalli fissi. **Non impostato** interrompe l'invio | Non impostato |

### Modulo Telemetria

Controlla quali dati di telemetria il tuo nodo condivide con la mesh. La telemetria comprende lo stato del dispositivo (batteria, tempo di attività) e i dati dei sensori ambientali (temperatura, umidità, pressione).

Ognuno dei quattro gruppi di metriche ha il proprio interruttore di attivazione e il proprio intervallo, così puoi segnalare
lo stato della batteria spesso e i sensori raramente. Gli intervalli vanno da 30 minuti a 72 ore.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Metriche della qualità dell'aria attive | Segnala i dati dei sensori di particolato e CO₂ | Disattivato |
| Intervallo delle metriche della qualità dell'aria | Ogni quanto segnalarle | — |
| Trasmetti metriche del dispositivo | Invia le metriche del dispositivo alla mesh. Quando è disattivato, vengono inviate solo ai client collegati. Visibile solo con firmware 2.7.13 e successivi | Disattivato |
| Intervallo delle metriche del dispositivo | Ogni quanto segnalare batteria, tempo di attività e utilizzo del canale | — |
| Mostra in Fahrenheit | Usa °F sullo schermo del dispositivo. È solo lo schermo del nodo — l'app segue la lingua e la regione del tuo telefono, vedi [Unità e impostazioni regionali](units-and-locale) | Disattivato |
| Metriche ambientali attive | Segnala i sensori ambientali collegati | Disattivato |
| Intervallo delle metriche ambientali | Ogni quanto segnalarle | — |
| Misura della potenza attiva | Segnala le letture di tensione e corrente per canale | Disattivato |
| Intervallo delle metriche di potenza | Ogni quanto segnalarle | — |
| Schermata della potenza | Mostra anche le letture di potenza sullo schermo del dispositivo | Disattivato |
| Mostra qualità dell'aria sullo schermo del dispositivo | Mostra anche le letture della qualità dell'aria sullo schermo del dispositivo. Visibile per il firmware 2.7.18 e successivi | Disattivato |
| Mostra ambiente sullo schermo del dispositivo | Mostra anche le letture ambientali sullo schermo del dispositivo | Disattivato |

Vedi [Telemetria e sensori](telemetry-and-sensors) per i sensori supportati e le raccomandazioni di configurazione.

### Modulo Messaggi predefiniti

Messaggi preconfigurati accessibili dai pulsanti fisici del nodo (per i nodi con encoder rotativi, tastierini o hardware di input simile). Definisci un elenco di messaggi di invio rapido che possono essere trasmessi senza un telefono collegato — ideale per l'uso sul campo.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Evento rotazione oraria / Evento rotazione antioraria / Evento pressione encoder | Quale evento di tasto produce ogni azione dell'encoder: **Nessuno**, **Su**, **Giù**, **Sinistra**, **Destra**, **Seleziona**, **Indietro**, oppure **Annulla** | Nessuno |
| Messaggi | Elenco di messaggi separati da a capo | Vuoto |
| Pin A / Pin B / Pin di pressione | I tre pin a cui è collegato l'encoder rotativo | 0 |
| Encoder rotativo | Usa un encoder rotativo come dispositivo di input | Disattivato |
| Invia campanello | Invia un carattere campanello insieme al messaggio, così il modulo Notifica esterno del nodo ricevente può suonare | Disattivato |
| Input Su/Giù/Seleziona | Uno schema di input separato e più semplice, con pulsanti su/giù/seleziona invece di un encoder | Disattivato |

Alcune schede con encoder o tasti integrati arrivano con le impostazioni di input già compilate. Due campi più vecchi,
**Messaggi predefiniti attivi** e **Consenti sorgente di input**, compaiono solo per un nodo con firmware più vecchio della 2.7,
oppure finché contengono ancora un valore.

### Modulo Audio

Supporto audio Codec2 per la comunicazione vocale a bassa larghezza di banda sulla mesh. È una funzione **sperimentale**: codifica la voce in pacchetti di dati molto piccoli usando il codec Codec2. Richiede un hardware specifico, un microfono e un altoparlante I2S, e la qualità vocale è bassa.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Bitrate | Bitrate di Codec2, da **450 bps** a **3200 bps**. Velocità più basse usano meno banda e danno un audio più scarso | Predefinito |
| Codec2 attivo | Attiva il modulo audio | Disattivato |
| Pin del clock I2S | Pin GPIO per il clock di bit I2S | 0 |
| Pin dati in ingresso I2S | Pin GPIO per i dati I2S in ingresso | 0 |
| Pin dati in uscita I2S | Pin GPIO per i dati I2S in uscita | 0 |
| Pin di selezione di parola I2S | Pin GPIO per la selezione di parola I2S | 0 |
| Pin PTT | Pin GPIO del pulsante per parlare (push-to-talk). 0 usa il GPIO 39 | 0 |

### Modulo Hardware remoto

Controllo dei GPIO attraverso la rete mesh. Permette a un nodo remoto di leggere o scrivere i pin GPIO di un altro nodo — utile per attivare relè, leggere interruttori o controllare hardware esterno a distanza.

> ⚠️ **Attenzione:** attivando **Consenti accesso a pin non definiti** i nodi remoti ottengono accesso a tutti i pin GPIO, il che può interferire con l'hardware del nodo. Attivalo solo su nodi GPIO dedicati.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Consenti accesso a pin non definiti | Consente l'accesso a qualsiasi pin GPIO (rischio per la sicurezza) | Disattivato |
| Pin disponibili | Fino a 4 pin GPIO che questo nodo espone per la lettura/scrittura remota | Nessuno |
| Hardware remoto attivo | Attiva l'accesso GPIO remoto | Disattivato |

### Modulo Informazioni sui vicini

Trasmette informazioni sui nodi vicini che sente direttamente, permettendo la mappatura della topologia della mesh. Ogni nodo attivo condivide periodicamente un elenco degli altri nodi che può sentire e della loro qualità del segnale.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Informazioni sui vicini attive | Attiva la trasmissione delle informazioni sui vicini | Disattivato |
| Trasmetti via LoRa | Trasmette le informazioni sui vicini anche via LoRa, non solo via MQTT e l'app collegata. Non disponibile su un canale che usa la chiave e il nome predefiniti | Disattivato |
| Intervallo di aggiornamento | Ogni quanto trasmettere l'elenco dei vicini, in secondi. Minimo 4 ore | 0 (predefinito del firmware) |

Vedi [Scoperta della mesh locale](discovery) per sapere come usare i dati dei vicini per esplorare la topologia della mesh.

### Modulo Luce ambientale

Controlla i NeoPixel o altri LED RGB indirizzabili presenti sull'hardware supportato. Possono servire come indicatori di stato visivi, luci di notifica o effetti decorativi.

Scegli il colore con la riga **Colori predefiniti** del campione o con i cursori **Rosso**, **Verde** e **Blu**.
**Avanzate** apre campi numerici per gli stessi tre valori.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Corrente | Corrente di pilotaggio del LED, da 0 a 31 | 10 |
| Stato del LED | Accende o spegne il LED | Disattivato |
| Rosso / Verde / Blu | Singoli valori dei canali colore, da 0 a 255 | Derivati dal numero del nodo |

### Modulo Sensore di rilevamento

Trasforma il tuo nodo in un sistema di allarme per sensori di movimento o di porta. Quando un pin GPIO rileva un cambio di stato (movimento rilevato, porta aperta), il nodo trasmette un messaggio di allarme sulla mesh.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Sensore di rilevamento attivo | Attiva il sensore di rilevamento. Deve essere attivo anche per i nodi che ricevono i suoi allarmi o ne tracciano il registro | Disattivato |
| Pin GPIO da monitorare | Pin GPIO collegato al sensore. 0 disattiva il modulo | 0 |
| Tempo minimo tra le trasmissioni di rilevamento | Tempo minimo tra le trasmissioni di allarme | 0, che il firmware tratta come 1 ora (12 ore sui ruoli Router) |
| Nome | Nome personalizzato di questo sensore, usato nei suoi messaggi | Vuoto |
| Invia campanello | Include un carattere campanello negli allarmi | Disattivato |
| Intervallo di trasmissione dello stato | Ogni quanto inviare lo stato del sensore, che sia stato rilevato qualcosa o no. **Non impostato** invia solo al rilevamento | Non impostato |
| Tipo di innesco | Come lo stato del pin corrisponde a un evento di rilevamento: **Alto**, **Basso**, **Fronte di salita**, **Fronte di discesa**, **Entrambi i fronti alti**, oppure **Entrambi i fronti bassi** | Alto |
| Usa pull-up interno | Attiva la resistenza di pull-up interna del pin | Disattivato |

### Modulo Contapersone

Conta le persone usando le richieste di probe Wi-Fi e BLE. Conta i dispositivi vicini ascoltando passivamente le richieste di probe che telefoni e computer emettono quando cercano reti. Disponibile solo su dispositivi ESP32. I conteggi sono approssimativi, perché una persona può portare più dispositivi, quindi il modulo è adatto a stimare il passaggio di persone a inizio sentiero o in luoghi di eventi.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Soglia BLE (dBm) | Stessa soglia per gli annunci BLE | 0, che il firmware tratta come −80 dBm |
| Contapersone attivo | Attiva il conteggio delle persone. Wi-Fi e Bluetooth devono essere entrambi disattivati sul nodo perché funzioni | Disattivato |
| Intervallo di aggiornamento | Ogni quanto segnalare i conteggi | — |
| Soglia Wi-Fi (dBm) | Ignora le probe Wi-Fi più deboli di questa soglia, così i dispositivi lontani non vengono contati | 0, che il firmware tratta come −80 dBm |

### Modulo Messaggio di stato

Il messaggio di stato non ha una schermata del modulo. Si modifica insieme al resto dell'identità del nodo, in
[Impostazioni — Radio e utente](settings-radio-user#profilo-utente).

### Modulo Faro mesh

Trasmette un invito alla tua mesh e riceve gli inviti degli altri. La voce compare solo sui nodi
con firmware 2.8.0 o successivo. Vedi [Scoperta della mesh locale](discovery) per la
procedura completa.

### Modulo TAK

Integrazione con Team Awareness Kit per l'interoperabilità con ATAK e WinTAK. La voce è etichettata
**TAK (ATAK)**. Prima che compaia nell'elenco dei moduli devono essere vere due condizioni: il nodo usa il firmware 2.8.0 o successivo, e il suo
**Ruolo del dispositivo** in **Impostazioni → Configurazione dispositivo → Dispositivo** è impostato su **TAK** o **TAK Tracker**. Vedi [Integrazione TAK](tak) per la
configurazione e l'uso dettagliati.

## Amministrazione

### Amministrazione remota

L'amministrazione remota modifica le impostazioni di un altro nodo attraverso la mesh. Il nodo di destinazione deve elencare la chiave pubblica del tuo nodo come una delle sue voci **Chiave amministratore**, impostate nella schermata **Impostazioni → Sicurezza** del nodo.

1. Tocca il nodo di destinazione nell'elenco dei nodi per aprire la sua pagina dei dettagli.
2. Nella scheda **Amministrazione**, tocca **Amministrazione remota**. L'app prima stabilisce una sessione con il nodo, mostrando *Connessione remota in corso…*, poi apre le sue **Impostazioni**.
3. Modifica la configurazione.
4. Tocca **Salva** o **Salva e riavvia**. Le modifiche vengono inviate attraverso la mesh.

### Azioni sul dispositivo

**Impostazioni → Amministrazione** contiene azioni una tantum, ciascuna dietro una finestra di conferma che indica il nodo che raggiungerà:

| Azione | Che cosa fa |
|---|---|
| Imposta l'ora | Invia al nodo l'orologio del tuo telefono |
| Riavvia | Riavvia il nodo |
| Riavvia in modalità DFU | Riavvia un nodo nRF52 nel suo bootloader, dove resta fuori dalla mesh finché non viene flashato un nuovo firmware o non viene resettato. Sul bootloader 2.6.0 e successivi avvia il firmware installato dopo 6 minuti senza attività di aggiornamento. Visibile solo sui nodi nRF52 |
| Spegni | Spegne il nodo |
| Ripristino di fabbrica | Riporta ogni impostazione al valore predefinito di fabbrica |
| Ripristino del database dei nodi | Svuota il database dei nodi. Questa finestra contiene un interruttore **Conserva i preferiti?** |

> ⚠️ **Attenzione:** il ripristino di fabbrica cancella tutte le impostazioni, i canali e le chiavi, e non può essere annullato. Prima di ripristinare, usa **Esporta configurazione** per salvare le impostazioni del nodo e **Backup chiavi** nella schermata Sicurezza per salvare le sue chiavi, così potrai rimetterle entrambe in seguito.

### Backup e ripristino

**Impostazioni → Backup e ripristino** scrive l'intera configurazione del nodo collegato in un file con
**Esporta configurazione**, e legge un file salvato con **Importa configurazione**. Le impostazioni di gestione del traffico
vengono esportate ma non applicate all'importazione. Esporta prima di un ripristino di fabbrica, oppure per copiare
la configurazione di un nodo su un altro. La sezione è mostrata solo per il tuo
nodo, non tramite amministrazione remota.

La stessa sezione esegue il backup dei dati dell'app per un nodo: i suoi messaggi e nodi così come sono memorizzati
nell'app, non le impostazioni del nodo.

- **Backup dei dati dell'app** salva quei dati in un file con il nome del nodo e la data. Contiene anche le escursioni con le foto, i risultati salvati del pianificatore, la cronologia dei dispositivi, le aree di propagazione salvate, i livelli di mappa importati e le conversazioni e la memoria dell'assistente. Il ripristino le aggiunge e non elimina le altre (l'elenco dei risultati del pianificatore e la cronologia dello stesso dispositivo vengono presi dal backup). Mappe scaricate, terreno, edifici e modelli restano fuori dal backup.
- **Ripristina dati dell'app** sostituisce i messaggi e i nodi dell'app per quel nodo con un backup, dopo una conferma.
  conferma. Accetta un backup integro di questa versione dell'app o di una precedente, ma non
  di una versione con un database più recente.
  Il ripristino ha effetto dopo che riavvii l'app e ti riconnetti a quel nodo.

Entrambi disconnettono prima il nodo, dopo aver chiesto conferma, e agiscono sui dati del nodo che era collegato.
Se nessun nodo è collegato, agiscono sul nodo collegato più di recente. Restano disattivati, con la riga
*Collegati prima a una radio. Non ci sono ancora dati dell'app da salvare o ripristinare.*, finché l'app
non ha memorizzato dati per qualche nodo.

### Avanzate

**Impostazioni → Avanzate** raccoglie gli strumenti che leggono o riscrivono lo stato locale, ed è mostrata anch'essa
solo per il tuo nodo: **Aggiornamento firmware** sull'hardware con supporto OTA, **Pulisci database dei nodi**,
**Server TAK**, **Scoperta della mesh locale** e il **Pannello di debug**.

#### Pulisci database dei nodi

Elimina i nodi dal database dei nodi — dalla copia dell'app *e* da quella del nodo, quindi non è
una pulizia solo visiva. I due filtri si combinano anziché agire separatamente; la schermata lo indica come
*Le selezioni si sommano*.

- **Pulisci i nodi visti l'ultima volta più di N giorni fa** — sempre applicato. Il cursore va da 7 giorni a 365
  e parte da 30; con **Pulisci solo i nodi sconosciuti** attivo, il minimo scende a 0.
- **Pulisci solo i nodi sconosciuti** — restringe la stessa pulizia ai nodi che non hanno mai inviato le loro
  informazioni utente. Il limite di età si applica comunque sopra di esso.

La schermata elenca i nodi messi in coda per l'eliminazione mentre sposti i filtri. **Pulisci ora** esegue la pulizia,
dopo un'ulteriore conferma, e non può essere annullata. I nodi preferiti, i nodi ignorati e i nodi con una chiave pubblica
sentita negli ultimi sette giorni non vengono mai rimossi, qualunque cosa dicano i filtri — per questo l'elenco in coda
può essere più corto di quanto ti aspetti.

#### Pannello di debug

Apre le schede **Pacchetti** e **Log dell'app** per visualizzare, filtrare ed esportare i dati diagnostici. Vedi [Log di debug](debug-logs) per la guida completa.

### Impostazioni dell'app

La sezione **App** della schermata **Impostazioni** configura l'app anziché il nodo, e
compare solo quando è selezionato il tuo nodo. Contiene, in ordine:

- **Consenti analisi e segnalazione degli arresti anomali.** — accetta o rifiuta la diagnostica. Solo per la versione Google Play.
- **Fornisci la posizione del telefono alla mesh** — condivide la posizione di questo telefono quando il nodo non ha un fix GPS.
  Richiede la posizione precisa: con la posizione approssimativa consentita, attivarlo chiede quella precisa.
  Mentre il telefono è fermo il suo GPS riposa: dopo tre fix di seguito nella stessa zona, alla precisione con cui il tuo nodo condivide la sua posizione, l'app smette di chiedere la posizione finché il telefono non si muove, e il nodo continua a trasmettere l'ultima posizione. Il GPS resta acceso quando nessun canale condivide una posizione, a piena precisione, con il ruolo Lost and Found, oppure su un telefono senza sensore di movimento.
- **Codifica compatta per il cirillico** — come vengono gestiti i caratteri simili nei nomi.
- **Lingua**, **Tema** e **Unità**. Oltre a chiaro, scuro e dinamico, **Tema** ha due temi **bianco e nero** (chiaro: sfondo bianco e testo scuro, scuro: sfondo nero e testo chiaro). In essi tutto l'interno dell'app è in sfumature di grigio, compresi segnale, grafici, colori dei nodi e mappa. Le finestre e i menu possono mostrare ancora alcuni colori. **Unità** è metrico, imperiale o segue il sistema, ed è
  la voce a cui ti indirizza [Unità e impostazioni regionali](units-and-locale).
- **Mostra data e ora complete dei messaggi**.
- **Limite cache database dispositivi**, che stabilisce quanti database di radio restano su questo dispositivo. Oltre il limite, viene eliminato il database della radio usata meno di recente, messaggi compresi.
- **Esporta pacchetti rangetest**, **Esporta tutti i pacchetti** ed **Esporta database nodi**. I due file di pacchetti terminano con le colonne **link**, **connected** e **replay**: come era collegata la radio, quando è iniziata quella connessione e se la radio ha ricevuto il pacchetto prima che l'app si connettesse. Sono vuote nelle righe registrate da una versione precedente alla 2.8.7.
- **Layout dei nodi** — quanti dettagli mostra ogni riga dell'elenco dei nodi.
- **Configurazione Wi-Fi per mPWRD-OS** — vedi [Connessioni](connections).
- **Filtro messaggi** — nasconde i messaggi in arrivo che contengono le parole che elenchi.
  Senza parole configurate non fa nulla.
- **IA di sistema** — compare solo dove sono disponibili le funzioni dell'app; vedi
  [Funzioni dell'app](app-functions).

Una sezione **Permessi** si trova sopra **App**, così un utente che ha saltato un permesso
durante l'introduzione può tornarci. **Informazioni** si trova sotto, con **Mostra introduzione**, **Notifiche dell'app**,
**Impostazioni di sistema**, **Info**, la versione dell'app e **Chirpy Hop**, il gioco di corsa.
**Guida e documentazione** chiude la schermata.

### Info

**Impostazioni → Info** riporta l'identità dell'app stessa anziché quella del nodo, in tre sezioni:

- **Che cos'è MT_SW?** — una breve descrizione del progetto.
- **App** — si apre con **Ti serve l'hardware?**, un carosello a rotazione di dispositivi popolari che rimanda ai punti di vendita.
  Elenca anche il repository GitHub, la versione dell'app in esecuzione e
  **Riconoscimenti** (vedi la sezione successiva).
- **Informazioni sul progetto** — collegamenti al sito web, a questa documentazione e alla licenza GNU GPL v3
  con cui l'app viene rilasciata.

Il piè di pagina riporta il copyright e il fatto che l'app è software libero senza garanzia,
che puoi ridistribuire con la stessa licenza.

### Riconoscimenti

Raggiunto da **Info**, elenca ogni libreria open source inclusa nell'app, con la sua licenza,
generata in fase di build da AboutLibraries.

### Risoluzione dei problemi dell'amministrazione remota

- **«Impossibile raggiungere il nodo — riprova o avvicinati.»** Il nodo di destinazione potrebbe essere fuori portata o offline, oppure non elenca la chiave pubblica del tuo nodo come chiave amministratore. Controlla le voci **Chiave amministratore** sul nodo di destinazione.
- **«Collegati a una radio per amministrare i nodi remoti.»** Il tuo nodo non è collegato. Ricollegalo dalla schermata [Connessioni](connections).
- **Modifiche non applicate** — alcune impostazioni richiedono un riavvio per avere effetto. Prova l'azione Riavvia dopo aver salvato.

## Argomenti correlati

- [Impostazioni — Radio e utente](settings-radio-user) — impostazioni principali del nodo e del profilo utente
- [Riferimento dei moduli](https://meshtastic.org/docs/configuration/module) — documentazione dettagliata dei moduli su meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — domande frequenti su meshtastic.org
