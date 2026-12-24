---
title: Come iniziare
parent: Guida utente
nav_order: 1
last_updated: 2026-12-18
description: Configurazione al primo avvio — permessi, flusso di benvenuto e passi successivi dopo aver collegato il tuo nodo.
aliases:
  - first-launch
  - setup
  - intro
---

# Come iniziare

Questa pagina descrive il flusso del primo avvio dell'app Android MT_SW, a cosa serve ciascun permesso e come rivederli in seguito.

## Primo avvio

Quando apri l'app per la prima volta, l'app ti guida in una introduzione che configura i permessi essenziali e le impostazioni. Completa ogni passo in ordine oppure saltalo — niente qui è una proposta che si fa una volta sola. Ogni permesso può essere rivisto e concesso più tardi dalla sezione **Permessi** delle **Impostazioni** dentro l'app.

### Schermata di benvenuto

La schermata di benvenuto presenta MT_SW con tre righe di funzioni:

| | |
|---|---|
| **Resta connesso ovunque** | Comunica fuori dalla rete con i tuoi amici e la tua comunità, senza copertura cellulare. |
| **Crea le tue reti** | Imposta facilmente reti mesh private per una comunicazione sicura e affidabile in zone remote. |
| **Traccia e condividi le posizioni** | Condividi la tua posizione in tempo reale e tieni coordinato il tuo gruppo con le funzioni GPS integrate. |

Tocca **Inizia** per procedere nel flusso di configurazione.

![Schermata di benvenuto](../../assets/screenshots/onboarding_welcome.png)

## Permessi

Durante la configurazione l'app chiede diversi permessi. Ognuno ha uno scopo preciso, e alcuni sono necessari per le funzioni principali.

### Permesso Bluetooth

Il Bluetooth è il metodo di connessione principale tra il telefono e un nodo della mesh. La schermata **Bluetooth** mostra a cosa serve il permesso:
- **Scoperta** — trova e riconosci i dispositivi MT_SW vicino a te.
- **Configurazione** — gestisci senza fili le impostazioni e i canali del dispositivo.

Su Android 12 e versioni successive, Android chiede una volta sola **Dispositivi nelle vicinanze**, e quella concessione unica copre sia la ricerca sia la connessione. Senza di essa, dovrai usare le connessioni USB o TCP. Su hardware senza Bluetooth LE, la configurazione salta questa schermata.

### Permesso di posizione

> ℹ️ **Nota:** La posizione non è necessaria per il Bluetooth su Android 12 e versioni successive. **Android 11 e versioni precedenti** mostrano un solo passo di posizione, nella schermata Bluetooth, invece di due — quelle versioni considerano la ricerca Bluetooth una funzione di posizione, quindi l'app chiede la Posizione invece di "Dispositivi nelle vicinanze". Chiederla due volte ti porterebbe al punto in cui Android smette di mostrare la finestra del tutto (un secondo rifiuto su Android 11; la casella "Non chiedere più" su Android 10 e versioni precedenti). Su **Android 12 e versioni successive** le due cose sono separate: "Dispositivi nelle vicinanze" è dichiarato `neverForLocation`, e rifiutare la Posizione non ti impedisce di trovare o collegarti a un nodo.

MT_SW usa anche la tua posizione per:
- Mostrare la tua posizione sulla mappa della mesh
- Calcolare le distanze dagli altri nodi
- Condividere le tue coordinate GPS con gli altri membri della mesh (se attivato)

Su Android 12 e versioni successive, scegli **Precisa** per condividere la tua posizione con la mesh: una concessione approssimativa ti mostra comunque sulla mappa, ma la condivisione della posizione richiede la posizione precisa.

Concedi **"Mentre usi l'app"**. L'app non chiede la posizione in background — `ACCESS_BACKGROUND_LOCATION` non è nel suo manifesto — quindi Android non offre l'opzione "Sempre", e gli aggiornamenti di posizione avvengono mentre l'app è in primo piano o esegue il proprio servizio in primo piano.

Se rifiuti, il resto dell'app continua a funzionare: su Android 12 e versioni successive il Bluetooth non cambia e vengono disattivate solo la posizione sulla mappa e la condivisione della posizione. Su Android 11 e versioni precedenti si ferma anche la ricerca Bluetooth, perché è il permesso da cui Android la fa dipendere — e anche i **Servizi di localizzazione** di sistema devono essere attivi perché una ricerca restituisca qualcosa.

### Permesso notifiche

Le notifiche ti avvisano di:
- Messaggi in arrivo dai canali e messaggi diretti
- Nuovi nodi che entrano nella mesh
- Batteria scarica su un nodo remoto

Le preferenze delle notifiche si possono regolare più tardi nelle impostazioni di sistema di Android — l'app crea un canale di notifica separato per ogni categoria (più alcuni interni, come il servizio in background), così puoi attivarli o silenziarli uno per uno.

### Permesso avvisi critici

Gli avvisi critici sono notifiche ad alta priorità che superano la modalità Non disturbare — per gli avvisi di emergenza della mesh e i messaggi urgenti.

Questo passo non è una richiesta di permesso durante l'uso: non c'è una finestra di concessione o rifiuto. Il pulsante apre la pagina delle impostazioni di sistema di Android per il canale **Avvisi** dell'app, dove attivi tu stesso il comportamento prioritario. Tocca **Configura avvisi critici** per aprire quella pagina, oppure **Salta** per andare avanti — puoi raggiungere la stessa pagina più tardi dalle impostazioni delle notifiche di Android per MT_SW. Questo passo compare solo se hai concesso le notifiche nella schermata precedente — se le salti o le rifiuti, la configurazione finisce lì.

### Rivedere i permessi più tardi

La sezione **Permessi** delle **Impostazioni** riassume la situazione di ogni permesso. Su Android 12 e versioni successive ne elenca cinque: **Permesso dispositivi nelle vicinanze** (Bluetooth), **Permesso di posizione**, **Notifiche dell'app**, **Permesso fotocamera** (per scansionare i codici QR di canali, contatti e connessione) e **Permesso rete locale** (per trovare e raggiungere i nodi sulla tua rete Wi-Fi). Su hardware senza Bluetooth LE la riga **Permesso dispositivi nelle vicinanze** non compare. Su Android 11 e versioni precedenti una sola riga **Permesso di posizione** copre sia il Bluetooth sia la posizione, quindi le righe sono quattro. Le ultime due non vengono mai chieste durante la configurazione, ma solo quando una funzione ne ha bisogno per la prima volta.

La sezione indica *Tutto consentito* quando ogni permesso è concesso, *Nulla richiede la tua attenzione* quando alcuni non sono mai stati chiesti, e indica un numero quando uno è negato — nel qual caso si espande da sola. Tocca la riga per espanderla o comprimerla in qualsiasi momento:

| Stato | Cosa fa toccare la riga |
|---|---|
| **Consentito** | Apre la pagina di sistema, così puoi rivederlo o revocarlo |
| **Non ancora chiesto** | Lo richiede |
| **Negato — tocca per consentire** | Spiega a cosa serve il permesso, poi chiede di nuovo se accetti |
| **Bloccato — tocca per aprire le impostazioni di sistema** | Android non mostra più la sua finestra, quindi questo apre la pagina dove puoi riattivarlo |
| **Non richiesto in questa versione di Android** | Niente — il permesso non esiste sul tuo dispositivo |
| **Solo approssimativa** | Mostrata sulla riga della posizione mentre la condivisione è attiva e Android concede solo la posizione approssimativa. La condivisione richiede la posizione precisa |

Questo conta soprattutto per le notifiche. Se le rifiuti durante la configurazione, questa riga è la via del ritorno: Android smette di mostrare la finestra dopo un rifiuto deciso (un secondo rifiuto), e a quel punto questa riga diventa **Bloccato** e ti porta alla pagina delle impostazioni di sistema. La richiesta per le notifiche esiste solo su Android 13 e versioni successive — nelle versioni precedenti le notifiche sono attive per impostazione predefinita e si gestiscono dalle impostazioni di Android.

## Dopo la configurazione

Dopo aver concesso i permessi, l'app apre la schermata principale. La tua prima azione dovrebbe essere collegarti a un nodo della mesh — vedi [Connessioni](connections) per le istruzioni dettagliate. Un nodo che non ha ancora una regione LoRa apre una configurazione guidata la prima volta che lo colleghi — vedi [Dopo il primo collegamento](connections#dopo-la-prima-connessione).

> 💡 **Suggerimento:** Se hai saltato qualche permesso durante la configurazione, apri la sezione **Permessi** delle **Impostazioni** nell'app. Ogni permesso è elencato lì con il suo stato attuale e un modo per tornarci — compreso quello delle notifiche, che il sistema non chiederà di nuovo da solo.

Anche le funzioni chiedono nel contesto. Nella scheda **Connetti**, una scheda sopra l'elenco dei dispositivi spiega a cosa serve il permesso Bluetooth e offre **Concedi permesso**; quando Android smette di chiedere, quel pulsante diventa **Apri impostazioni**.

## Su Google TV

> Per ora non pubblichiamo la versione per TV.

L'app si installa su Google TV e funziona con il solo telecomando. La configurazione finisce dopo il passo Bluetooth. Il focus si mostra come un anello, e gli elenchi di nodi e contatti si aprono sulla loro prima riga; **Indietro** dal contenuto di una schermata porta alla scheda attiva, e un secondo **Indietro** torna alla home. Sulla mappa, **Seleziona** inizia a spostarsi con la croce direzionale, **Seleziona** di nuovo ingrandisce, tenerlo premuto rimpicciolisce, e **Indietro** esce. Nei **Canali**, accanto a ogni canale ci sono **Sposta su**, **Sposta giù** ed **Elimina**.

Nuovo nelle reti mesh? La [guida introduttiva](https://meshtastic.org/docs/getting-started) su meshtastic.org spiega la scelta dell'hardware, la configurazione iniziale del nodo e la tua prima rete mesh.

## Argomenti correlati

- [Connessioni](connections) — abbina il tuo primo nodo
- [Messaggi e canali](messages-and-channels) — invia il tuo primo messaggio
- [Nodi](nodes) — vedi chi altro è nella tua mesh
- [Mappa e waypoint](map-and-waypoints) — vedi le posizioni dei nodi
- [Impostazioni — Radio e utente](settings-radio-user) — configura il tuo nodo e il tuo profilo utente
