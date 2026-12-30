---
title: MQTT
parent: Guida utente
nav_order: 11
last_updated: 2026-12-26
description: Collega la tua mesh a internet — configurazione del broker MQTT, livelli di cifratura e segnalazione sulla mappa.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT collega la tua rete mesh a internet, permettendo comunicazioni oltre la portata radio.

## Panoramica

Il modulo MQTT collega il tuo nodo a un broker MQTT, consentendo:
- ai messaggi di raggiungere i nodi su mesh fisiche diverse tramite internet
- l'integrazione con sistemi di domotica e monitoraggio
- la pubblicazione delle posizioni dei nodi sulla mappa pubblica della mesh
- pipeline di dati personalizzate per registrazione e avvisi

## Come funziona

```text
[Il tuo nodo] → Radio → [Nodo gateway con Wi-Fi] → Broker MQTT → [Gateway remoto] → Radio → [Nodo remoto]
```

Un nodo gateway con accesso a internet (Wi-Fi o Ethernet) pubblica i messaggi della mesh su un topic MQTT. I gateway remoti iscritti allo stesso topic immettono quei messaggi nella loro mesh locale.

## Configurazione

### Attivare MQTT

1. Vai su **Impostazioni → Configurazione modulo → MQTT**.
2. Attiva **MQTT abilitato**.
3. Configura la connessione al broker:

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| **Indirizzo** | Nome host del broker MQTT. Vuoto significa il broker pubblico | mqtt.meshtastic.org |
| **Nome utente** | Autenticazione al broker | meshdev |
| **Password** | Autenticazione al broker | large4cats |
| **Cifratura abilitata** | I pacchetti pubblicati restano cifrati con la chiave del canale | Abilitata |
| **Output JSON abilitato** | Mostrato solo per un nodo con firmware precedente alla 2.8, o finché l'impostazione è ancora attiva. Vedi [Formati dei messaggi](#formati-dei-messaggi) | Disabilitato |
| **TLS abilitato** | Connessione sicura al broker | Disabilitato |
| **Topic radice** | Topic di base per i messaggi. Sono accettate le lettere di qualsiasi alfabeto. Un campo vuoto usa il valore predefinito del firmware | `msh`, che il nodo riscrive come `msh/<REGIONE>` quando imposti una regione mentre usa il broker pubblico |
| **Proxy client MQTT** | Inoltra MQTT tramite l'app collegata | Disabilitato |
| **Segnalazione sulla mappa** | Segnala la posizione alla mappa pubblica | Disabilitato |

Una radice che il nodo rifiuterebbe fa diventare rosso il campo e blocca **Salva**: spazi o caratteri di controllo, `+` o `#`, una barra finale, due barre di seguito, oppure un ultimo segmento `2`. Il campo accetta al massimo 31 byte (æ, ø e å contano come due) e ignora la digitazione oltre questo limite.

### Stato della connessione e Prova connessione

In cima alla schermata delle impostazioni MQTT compare lo stato del relay che questa app gestisce:
**Connesso**, **Connessione in corso…**, **Riconnessione in corso…**, **Disconnesso** oppure **Inattivo**. Indica **Inattivo** ogni volta che l'app non sta inoltrando, il che include il caso normale di un nodo che raggiunge il broker tramite il proprio Wi-Fi o la propria Ethernet. La connessione propria del nodo al broker non viene segnalata qui.

Quando il broker accetta la connessione ma rifiuta una sottoscrizione, lo stato indica i topic rifiutati e il motivo del broker: *Connesso, ma il broker ha rifiutato tutti i topic* quando non è stato concesso nulla, oppure *Connesso, ma il broker ha rifiutato* seguito dai topic quando ne sono stati rifiutati solo alcuni. La causa più comune è l'elenco di controllo degli accessi del broker.

**Prova connessione** verifica il broker prima che tu salvi le impostazioni nel nodo, e distingue i tipi di errore: nome host non risolto, connessione TCP rifiutata, TLS fallito, tentativo scaduto, oppure il broker che rifiuta le tue credenziali con un motivo.

Su desktop, un broker il cui certificato proviene da un'autorità di certificazione privata funziona una volta che quell'autorità è considerata attendibile dal sistema operativo. Riavvia l'app dopo aver aggiunto l'autorità.

Nell'app web, il browser raggiunge un broker solo tramite WebSocket. Con un indirizzo di broker semplice, incluso il predefinito `mqtt.meshtastic.org`, **Prova connessione** e **Trova topic vicino a te** si fermano con il messaggio "Un browser raggiunge MQTT solo tramite WebSocket. Imposta l'indirizzo del broker sul suo URL wss://.", e lo stesso accade allo stato quando **Proxy client MQTT** fa inoltrare l'app; senza di esso lo stato resta **Inattivo**. Questo riguarda solo ciò che l'app stessa collega; un nodo che raggiunge il broker tramite il proprio Wi-Fi non è coinvolto.

### Trova topic vicino a te

Il topic di regione (`msh/US`) porta ogni gateway della regione. **Trova topic vicino a te**, sotto il campo del topic radice, ascolta il broker per un minuto e elenca le radici più specifiche in uso intorno a te, con il numero di nodi sentiti su ciascuna.

- **Vicino a te** elenca la regione, poi il paese quando il broker lo mostra in uso (`msh/EU_868/DE`), poi il tuo stato o provincia e la città, presi dalla posizione del nodo o, in mancanza, dalla posizione del telefono o del computer che usi. I nomi dei luoghi provengono dal geocodificatore di quel dispositivo dove ne ha uno (Android), che può consultarli online; la posizione stessa non arriva mai al broker. Le radici della comunità i cui nomi non indicano dove si trovano (`msh/US/DMV`) seguono quando servono la tua zona, da un elenco che l'app aggiorna dall'API di Meshtastic.
- **Topic attivi** elenca ogni altra radice sentita. Prima le radici del tuo stato o della tua città, poi quelle degli stati vicini, poi le altre.
- **Topic personalizzato** accetta qualsiasi radice che il nodo accetta: fino a 31 byte (lettere come æ, ø e å contano per due), nessuna barra finale, nessun `+` o `#`. I suggerimenti mantengono le lettere proprie del tuo luogo, quindi una radice come `msh/EU_868/NO/Østlandet` viene proposta e salvata come scritta.

Il sistema di ricerca si iscrive soltanto e non pubblica nulla. Scegliere un topic compila il campo del topic radice, e nulla arriva al nodo finché non salvi. Richiede che la regione LoRa sia impostata. Senza una posizione, o su desktop, elenca comunque la regione e ogni radice che sente.

### Proxy MQTT in questa app

Se il tuo nodo non ha un accesso diretto a internet, può usare l'app come gateway MQTT. Attiva **MQTT abilitato** e **Proxy client MQTT** nella configurazione del modulo. L'app inoltra poi il traffico MQTT tra il nodo e il broker tramite la connessione internet del tuo telefono o computer.

L'interruttore **Proxy MQTT in questa app** in cima alla schermata delle impostazioni MQTT mostra se questo relay è in funzione e ti permette di disattivarlo (o riavviarlo) subito, senza modificare e risalvare la configurazione MQTT del nodo. Un topic radice che contiene `+` o `#` ferma il relay con **MQTT fermato: il topic radice contiene + o #. Rimuovilo nelle impostazioni MQTT.** Rimuovi il carattere, salva le impostazioni MQTT e riattiva il relay quando il nodo si riconnette.

Su Android, l'app tiene sveglio il telefono mentre il relay è connesso al broker, così i messaggi continuano a essere inoltrati con lo schermo spento. Questo consuma più batteria. Disattiva l'interruttore quando non ti serve il relay.

### Broker pubblico predefinito

La comunità mantiene un broker pubblico su `mqtt.meshtastic.org`. È pensato per l'uso generale e per i test.

Quando questa app inoltra MQTT per il nodo, le connessioni a quel broker usano sempre TLS sulla porta 8883 anche se **TLS abilitato** è disattivato. Questo passaggio a TLS è dell'app stessa, e l'interruttore lo dichiara. Un nodo che raggiunge il broker tramite il proprio Wi-Fi o la propria Ethernet non forza nulla: usa **TLS abilitato** così come salvato, quindi attivalo tu stesso, altrimenti il nodo si connette in chiaro sulla porta 1883. Per qualsiasi altro broker, l'interruttore decide in entrambi i casi. Una porta scritta nell'indirizzo, come in `broker.example.com:8884`, viene mantenuta; senza di essa, TLS usa la porta 8883 e le connessioni semplici la 1883.

> 🔒 **Privacy:** i messaggi sul broker pubblico sono leggibili da chiunque sia iscritto. Usa sempre la cifratura del canale per le comunicazioni private.

### Broker privato

Per una maggiore privacy e controllo, puoi gestire un tuo broker MQTT:
- Mosquitto (leggero, open-source)
- HiveMQ
- EMQX

Configura il tuo nodo per puntare al tuo broker privato con le credenziali appropriate.

## Segnalazione sulla mappa

Quando **Segnalazione sulla mappa** è attiva, il tuo nodo pubblica periodicamente un rapporto sulla mappa al broker. Il rapporto esce non cifrato, qualunque siano le chiavi dei tuoi canali, e contiene l'ID del nodo, il nome lungo e breve, la posizione approssimativa, il modello hardware, il ruolo, la versione del firmware, la regione LoRa, la preimpostazione del modem e il nome del canale primario.

Attivandola si apre una scheda di consenso. Attiva **Acconsento.** e scegli un **Intervallo di pubblicazione sulla mappa** di almeno un'ora — la schermata non salva finché non lo fai. Un cursore, senza etichetta propria, imposta la precisione della posizione da 12 a 15, e l'app mostra la precisione risultante come distanza ±, così puoi pubblicare una posizione approssimativa invece di una esatta.

I rapporti compaiono su [meshmap.net](https://meshmap.net) e servizi di mappa della comunità simili.

> 🔒 **Privacy:** un rapporto sulla mappa è leggibile da chiunque sia iscritto al broker. Lascia **Segnalazione sulla mappa** disattivata se non vuoi che la tua posizione approssimativa venga pubblicata.

## Uplink e downlink

| Direzione | Descrizione |
|-----------|-------------|
| **Uplink** | Messaggi dalla mesh → broker MQTT |
| **Downlink** | Messaggi dal broker MQTT → mesh |

Uplink e downlink sono impostazioni per canale, non impostazioni del modulo MQTT. Apri **Impostazioni → Canali**, tocca il canale e usa **Uplink MQTT abilitato** e **Downlink MQTT abilitato**. Ogni canale che vuoi collegare verso l'esterno deve avere l'uplink attivo, e ogni canale in cui vuoi immettere il traffico MQTT deve avere il downlink attivo.

## Formati dei messaggi

I gateway pubblicano i pacchetti come protobuf binari della mesh sul topic `/2/e/`, che è ciò che usa il collegamento tra nodi della mesh.

Il firmware 2.7 e precedenti possono anche pubblicare JSON leggibile sul topic `/2/json/` per consumatori esterni alla mesh, come dashboard e domotica, quando `json_enabled` è attivo. Il firmware 2.8 ha rimosso il supporto JSON e ignora il campo. L'app mostra **Output JSON abilitato** solo per un nodo con firmware più vecchio, o finché l'impostazione è ancora attiva, e mentre è attiva il proxy MQTT dell'app si iscrive anche al topic `/2/json/` e decodifica quei payload.

## Cifratura e privacy

Comprendere il modello di cifratura a più livelli:

1. **La cifratura del canale** avviene sulla mesh *prima* di MQTT. Se il tuo canale ha una PSK, il payload MQTT è già cifrato — il broker e chiunque sia iscritto vedono solo il testo cifrato.
2. **Cifratura abilitata** (l'impostazione del modulo) decide quale copia del pacchetto pubblica il gateway — non è un livello aggiuntivo. Lasciala attiva e il broker riceve il pacchetto ancora cifrato con la chiave del tuo canale. Disattivala e il gateway pubblica il pacchetto decifrato, quindi chiunque sia iscritto al topic legge i tuoi messaggi in chiaro. Disattivala solo se possiedi il broker e vuoi payload in chiaro per una dashboard.
3. **TLS** cifra la connessione TCP verso il broker, impedendo l'intercettazione a livello di rete.

> 🔒 **Sicurezza:** il canale pubblico predefinito ha una chiave nota. I messaggi sul canale predefinito inviati via MQTT sono di fatto **non cifrati** — chiunque può decodificarli. Usa sempre una PSK personalizzata per le comunicazioni private.

## Buone pratiche

- Usa la cifratura a livello di canale (PSK) sui canali collegati a MQTT
- Non attivare MQTT su un nodo senza accesso diretto a internet, a meno che **Proxy client MQTT** non sia attivo (il nodo accoda i messaggi che non può inviare e spreca memoria)
- Usa un broker privato per installazioni sensibili
- Fai attenzione al tempo di trasmissione quando inoltri in downlink messaggi da topic MQTT molto trafficati — ogni messaggio inoltrato consuma tempo di trasmissione radio sulla tua mesh locale
- Valuta l'uso del solo uplink se ti serve solo monitorare la tua mesh a distanza senza rimandare messaggi indietro

## Risoluzione dei problemi

### MQTT non si connette

- **Controlla il Wi-Fi** — il nodo gateway deve avere una connessione internet attiva (Wi-Fi o Ethernet). MQTT non funziona sul collegamento radio LoRa in sé.
- **Verifica le credenziali** — con credenziali errate, la maggior parte dei broker fallisce in silenzio — controlla gli spazi finali.
- **Firewall** — la porta 1883 (MQTT) o 8883 (MQTT su TLS) deve essere raggiungibile. Alcune reti consentono solo il traffico web (porte 80 e 443).
- **Risoluzione DNS** — se usi un nome host di broker personalizzato, verifica che il nodo riesca a risolverlo. Prova direttamente l'indirizzo IP del broker.

### I messaggi non vengono collegati

- **Controlla le impostazioni di uplink/downlink** — se è attivo solo l'uplink, i messaggi vanno dalla mesh a MQTT ma non tornano indietro. Attiva il downlink sul gateway ricevente.
- **Canale diverso** — entrambi i gateway devono condividere lo stesso canale con la stessa PSK. Una differenza significa che i messaggi sono cifrati con chiavi diverse e appaiono come rumore.
- **Topic diverso** — entrambi i gateway devono usare esattamente la stessa radice di topic. Sul broker pubblico, impostare una regione riscrive una radice predefinita in `msh/<REGIONE>` (per esempio `msh/US`), quindi i gateway di regioni diverse non si incontrano finché non dai a entrambi la stessa radice esplicita. Il firmware 2.8.0 e precedenti riscrivono anche una radice che inizia con `msh` su un broker privato.
- **Ignora MQTT è attivo** — in una regione con un limite di duty cycle, il nodo attiva **Ignora MQTT** (configurazione LoRa, **Avanzate**) quando imposti la regione, e poi scarta ogni pacchetto che gli è arrivato tramite MQTT. Disattivalo sui nodi riceventi, non solo sul gateway.
- **OK per MQTT è disattivato** — su un broker pubblico un gateway invia in uplink i pacchetti di altri nodi solo quando il nodo mittente ha **OK per MQTT** (configurazione LoRa, **Avanzate**) attivo. Il tuo traffico si collega comunque; quello dei tuoi vicini no finché non acconsentono.

## Argomenti correlati

- [Impostazioni — Moduli e amministrazione](settings-module-admin) — riferimento della configurazione del modulo MQTT
- [Messaggi e canali](messages-and-channels) — cifratura dei canali e configurazione della PSK
- [Guida all'integrazione MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — documentazione dettagliata di MQTT su meshtastic.org
