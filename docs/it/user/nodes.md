---
title: Nodi
parent: Guida utente
nav_order: 4
last_updated: 2026-12-22
description: Sfoglia, filtra e ordina i nodi della mesh — visualizza i dettagli, la qualità del segnale, i ruoli e le azioni rapide.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nodi

La schermata Nodi elenca tutti i nodi visibili nella tua mesh.

## Elenco dei nodi

L'elenco dei nodi mostra tutti i nodi che il tuo nodo ha sentito, con:
- **Nome del nodo** — il nome lungo del nodo, oppure il nome visualizzato che gli hai dato (vedi [Nomi visualizzati](#nomi-visualizzati))
- **Nome breve** — identificativo di 4 caratteri
- **Qualità del segnale** — SNR, RSSI e una parola che descrive la qualità, mostrati solo per i nodi che il tuo nodo ha sentito direttamente. Nel layout Completo un nodo raggiunto tramite un ripetitore mostra qui invece il numero di salti; un nodo sentito solo tramite MQTT non mostra nessuno dei due
- **Ultimo ascolto** — tempo trascorso dall'ultima comunicazione
- **Distanza** — distanza stimata (se le posizioni sono condivise)
- **Altitudine** — altitudine dall'ultima posizione del nodo, mostrata solo quando quella posizione la contiene
- **Batteria** — livello della batteria del nodo remoto (se la telemetria è attiva)

### Scelta di cosa mostra l'elenco

L'elenco ha due densità, impostate in **Impostazioni → Layout nodi**. **Completo** mostra ogni campo che un nodo ha comunicato e nasconde quelli che non ha. **Compatto** fa stare più nodi sullo schermo e ti lascia scegliere i campi da mostrare: **Alimentazione**, **Ora ultimo ascolto**, **Ora relativa dell'ultimo ascolto**, **Distanza e direzione**, **Salti di distanza**, **Segnale (solo diretto)**, **Canale** e **Dispositivo e ruolo**. L'interruttore **Metriche ambientali** vale per entrambe le densità. Un'anteprima sopra gli interruttori mostra l'effetto prima di lasciare la schermata.

### Dati extra sotto un nodo

La riga extra sotto ogni nodo ha tre parti, attivabili in **Impostazioni → Layout nodi**:

- **Metriche ambientali** — tensione e corrente del sensore (dal pacchetto di telemetria ambientale o di alimentazione; la tensione accanto alla percentuale della batteria non viene ripetuta) in alto, e sotto tutti i sensori meteo (temperatura, umidità, pressione, vento, pioggia, luce, UV e altri). Occupa tutte le righe necessarie.
- **Statistiche extra → Etere** — con etichette brevi (senza di esse quando è attivo "Solo icone"). Un nodo con un numero di salti mostra questi dati solo come icone, a destra della riga "Salti", senza riga extra: utilizzo del canale e tempo di trasmissione (per i nodi diversi dal tuo, perché il tuo è già mostrato più in alto) e il rumore di fondo (con la correzione LNA, se impostata).
- **Statistiche extra → Pacchetti** — una riga separata sul bordo destro: TX, RX, B (errati), D (duplicati) e Przek. (inoltrati).
- **Statistiche extra → Hardware** — una riga separata sul bordo destro: CPU, memoria usata (RAM), flash e PSRAM, e la potenza del segnale Wi-Fi del nodo.

Tutte e tre le opzioni statistiche sono attive per impostazione predefinita. Viene mostrato solo il dato più recente dai pacchetti del nodo, senza cronologia e senza misure in tempo reale; se nell'ultimo pacchetto mancava un valore, viene preso da un pacchetto precedente. I campi che un nodo non invia sono nascosti.

Visualizzazione: **Pagine** (una pagina alla volta; le pagine cambiano da sole, e scorrere a sinistra o a destra le cambia a mano e sospende per un attimo il cambio automatico) oppure **Tutto insieme**. L'interruttore **Solo icone (senza etichette)** funziona indipendentemente dal layout e rimuove anche le etichette di salti e canale dalla scheda del nodo (nel layout completo); il pulsante (i) accanto spiega le icone. L'anteprima nelle impostazioni riflette tutti gli interruttori insieme.

### Indicatori di stato del nodo

| Indicatore | Significato |
|-------|---------|
| Ora dell'ultimo ascolto in verde | Nodo sentito nelle ultime 2 ore |
| Ora dell'ultimo ascolto normale | Nodo non sentito da più di 2 ore |
| Ora dell'ultimo ascolto in arancione con icona del segnale barrata | Non sentito da quando le impostazioni LoRa del tuo nodo sono cambiate, quindi da qui non è raggiungibile |
| Nome barrato | Nodo che hai ignorato |
| ⭐ Preferito | Nodo che hai contrassegnato come preferito. |

Non esiste un livello separato "assente", ma lo stato arancione di non raggiungibile ha la precedenza su quello verde: un nodo può essere
online e comunque non raggiungibile con le impostazioni attuali.
I nodi conosciuti solo tramite MQTT non vengono mai mostrati come non raggiungibili.
Lo stato arancione richiede che il tuo nodo abbia il firmware 2.8.1 o più recente, la prima versione che segnala quali nodi ha sentito con le impostazioni LoRa attuali.

### Colori della batteria nell'elenco

Il livello della batteria nell'elenco dei nodi è colorato, così da vedere a colpo d'occhio la situazione dell'energia. I colori sono gli stessi che si usano ovunque nell'app:

| Colore | Livello della batteria | Significato |
|-------|---------------|---------|
| Oro | 50% e oltre (e alimentazione esterna) | Buono |
| Rosso | Dal 20% al 49% | Discreto: è ora di pensare alla ricarica |
| Viola | Sotto il 20% | Basso: il nodo potrebbe presto uscire dalla rete |

Un nodo alimentato dall'esterno (alimentatore, pannello solare) appare come completamente carico.

### Stato della rete e colori

La schermata **Stato della rete** mostra come stanno tutti i nodi insieme. In alto c'è un anello con la quota dei nodi in buone condizioni, il numero di nodi in ogni stato e quanti sono online. Ogni scheda (Alimentazione, Segnale, Etere, Ambiente, Risorse, Traffico, Vicini) ha un'icona del colore del nodo peggiore di quella scheda.

| Colore | Significato |
|-------|---------|
| Oro | Buono |
| Rosso | Discreto |
| Viola | Scarso |
| Bianco (nero con tema chiaro) | Molto scarso |
| Grigio | Nessun dato per giudicare |

Limiti su ogni scheda:

- **Alimentazione**: buono: 50% o più, oppure alimentazione esterna; discreto: 20-49%; scarso: 5-19%; molto scarso: sotto il 5%.
- **Segnale**: il colore di un nodo segue il suo rumore di fondo (noise floor), dopo la correzione LNA se impostata: buono sotto -100 dBm; discreto da -100 a -90 dBm; scarso da -90 a -80 dBm; molto scarso da -80 dBm in su. Il numero grande nell'elenco è proprio quel rumore di fondo. L'SNR (nei grafici, nel riepilogo e nel rapporto) è valutato come nell'elenco dei nodi, in base al preset e alle impostazioni della radio, vedi [Come funziona l'indicatore del segnale di MT_SW](signal-meter).
- **Etere** (utilizzo del canale): buono: sotto il 15%; discreto: 15-25%; scarso: 25-40%; molto scarso: 40% e oltre.
- **Vicini**: buono: 3 o più; discreto: 2; scarso: 1; molto scarso: 0.
- **Ambiente, Risorse, Traffico**: nessun giudizio di colore; la scheda mostra quanti nodi inviano dati.

Il pulsante **Solo problemi** mantiene solo i nodi giudicati scarsi o molto scarsi. Il pulsante (i) nella barra in alto ricorda questi colori e i limiti per la scheda selezionata.

Toccando un nodo si aprono i suoi dettagli. Lì puoi vedere gli stessi dati in quattro modi: **Linea** (con zone colorate), **Indicatore**, **Barre** e **Mappa di calore**, e per la batteria, l'SNR e l'utilizzo del canale anche una striscia **Tempo in ogni stato**. L'icona **Riepilogo** nella barra in alto apre un riepilogo generale della rete con grafici; puoi condividerlo oppure salvarlo come PDF, pagina HTML, Markdown, testo o CSV.

### Ruoli dei nodi

I nodi possono essere configurati con ruoli diversi che influenzano il loro comportamento nella mesh:

| Ruolo | Descrizione |
|------|-------------|
| Client | Nodo standard per l'utente finale |
| Client Base | Tratta il traffico dei nodi preferiti con priorità Router Late; tutto il resto come Client |
| Client Mute | Riceve ma non ritrasmette |
| Client Hidden | Come Client Mute, e in più si nasconde dall'elenco dei nodi |
| Router | Dà priorità all'inoltro dei messaggi; resta sveglio per ripetere |
| Router Late | Nodo di infrastruttura che ritrasmette una volta, ma solo dopo tutte le altre modalità (garantisce copertura supplementare) |
| ~~Router Client~~ | ⚠️ **Obsoleto** (rimosso nel firmware 2.3.15) — non più selezionabile; usa Router o Client |
| ~~Repeater~~ | ⚠️ **Obsoleto** (rimosso nel firmware 2.7.11) — non più selezionabile; usa Router |
| Tracker | Ottimizzato per l'invio della posizione a intervalli regolari |
| Sensor | Ottimizzato per l'invio della telemetria |
| TAK | Interoperabile con i sistemi TAK (invia/riceve CoT) |
| TAK Tracker | Solo invio della posizione TAK |
| Lost and Found | Invia la sua posizione al canale predefinito come messaggio di testo a intervalli regolari, per aiutare a ritrovare un nodo smarrito |

### Scelta del ruolo

La maggior parte degli utenti dovrebbe tenere il ruolo predefinito **Client**. Valuta un ruolo diverso quando:

- **Router** — Hai un nodo in una posizione fissa e alta con alimentazione affidabile (tetto, collina). I Router restano sempre attivi per ritrasmettere i messaggi agli altri e sono essenziali per estendere la copertura della mesh. Non usare Router sui nodi portatili a batteria.
- **Router Late** — Un nodo di infrastruttura che ritrasmette sempre i pacchetti una sola volta, ma solo dopo che tutte le altre modalità di instradamento hanno avuto il loro turno. Fornisce copertura supplementare per i gruppi locali senza fare concorrenza ai router principali.
- **Client Base** — Tratta il traffico da/verso i tuoi nodi preferiti con priorità Router Late (così quei messaggi ricevono una copertura di ritrasmissione in più), mentre tutto il resto viene gestito come un normale Client.
- **Client Mute** — Vuoi ricevere il traffico della mesh senza contribuire a ritrasmetterlo. Utile per nodi solo di monitoraggio o per ridurre la congestione nelle zone densamente popolate.
- **Tracker** — Un nodo senza sorveglianza il cui unico scopo è trasmettere la sua posizione GPS (per esempio un veicolo, un animale domestico o un bene). Dorme tra una trasmissione e l'altra per risparmiare batteria.
- **Sensor** — Un nodo senza sorveglianza che invia telemetria ambientale (temperatura, umidità, qualità dell'aria). Ha un profilo di consumo simile a quello del Tracker.
- **TAK / TAK Tracker** — Serve solo se si interopera con i sistemi ATAK/WinTAK. Vedi [Integrazione TAK](tak) per i dettagli.

> 💡 **Suggerimento:** La mesh funziona al meglio quando la maggior parte dei nodi è **Client** o **Router**. Troppi nodi Client Mute riducono la resilienza della mesh; troppi Router in una zona densa possono causare congestione. Una buona regola pratica: un Router ogni 5–10 Client nella tua zona.

### Indicatori di sicurezza

Ogni nodo ha un'icona di sicurezza accanto al nome nell'elenco dei nodi. Toccala per leggere che cosa significa, e scegli **Mostra tutti i significati** in quella finestra per la legenda completa. La schermata di dettaglio mostra lo stesso stato a parole, come una riga **Sicurezza** che apre la stessa finestra.

| Icona | Significato | Mostrata per |
|------|-----------|-----------|
| Persona con scudo con segno di spunta (verde) | **Contatto verificato** — hai verificato la chiave di questo nodo di persona scambiando i codici QR dei contatti, quindi la sua identità è confermata. La fiducia più forte mostrata nell'elenco. Anche il tuo nodo collegato la porta | Qualsiasi versione del firmware |
| Icona dei nodi con scudo con segno di spunta (verde) | **Nodo firmato** — questo nodo firma le sue trasmissioni con la sua chiave di identità, quindi la sua identità è coerente nel tempo, ma non l'hai verificata di persona. Sul firmware 2.8 l'icona compare già dalla sola versione, prima che sia stata sentita una trasmissione firmata | Firmware 2.8 o più recente, e qualsiasi nodo la cui trasmissione firmata il tuo nodo abbia verificato |
| 🔒 Lucchetto chiuso (verde) | **Cifratura a chiave pubblica**: una chiave pubblica è memorizzata e corrisponde, quindi i messaggi diretti a questo nodo sono cifrati, a meno che il tuo nodo non sia abilitato | Firmware precedente al 2.8, o nessuna versione dichiarata |
| 🔓 Lucchetto aperto (giallo) | **Nessuna chiave pubblica**: non è arrivata alcuna chiave pubblica per questo nodo, quindi non gli si possono inviare messaggi diretti, a meno che il tuo nodo non sia abilitato. Usa **Richiedi info utente** nella pagina di dettaglio del nodo per chiederne una | Firmware precedente al 2.8, o nessuna versione dichiarata |
| Chiave barrata (rosso) | **Chiave pubblica non corrispondente** — è arrivata una chiave diversa per questo nodo dopo che ne era stata memorizzata una. Verifica prima di fidarti | Qualsiasi versione del firmware |

Ogni nodo con firmware 2.8 o più recente firma le sue trasmissioni, quindi su quel firmware lo stato firmato è la base e i lucchetti non vengono mostrati.

I messaggi diretti usano la cifratura a chiave pubblica, quindi il tuo nodo ha bisogno della chiave pubblica dell'altro nodo prima di poterne inviare uno. Rifiuta l'invio invece di ripiegare sulla cifratura del canale. Un nodo abilitato (Ham) non ha bisogno di chiave: non cifra mai, quindi i suoi messaggi diretti partono senza cifratura, e li accetta solo un nodo abilitato. Le chiavi arrivano dentro le informazioni del nodo, ed è per questo che un lucchetto aperto di solito si sblocca da solo quando quel nodo viene sentito di nuovo nel modo corretto.

Una mancata corrispondenza non sostituisce mai la chiave che già possiedi. L'app conserva la prima chiave registrata e rifiuta quella nuova, come fa il firmware, così un'informazione di nodo casuale o ostile non può interrompere in silenzio la messaggistica cifrata verso un contatto. La pagina di dettaglio del nodo mostra entrambe le chiavi, **Chiave pubblica registrata** e **Nuova chiave pubblica**; tieni premuto su una delle due per copiarla.

Sul firmware 2.8 il numero del nodo deriva dalla chiave pubblica, ma una chiave che produce un numero scelto è facile da generare, quindi un numero uguale non dimostra nulla. Quando entrambe le chiavi producono il numero del nodo, l'avviso lo segnala.

Confronta entrambe le chiavi con il proprietario prima di fidarti di una delle due. Solo quando il proprietario conferma la nuova chiave, per esempio dopo aver ripristinato un nodo con firmware precedente al 2.8, tieni premuto sul nodo mentre sei collegato alla tua radio, scegli **Rimuovi** e lascia che i due nodi si scambino di nuovo le chiavi. Rimuoverlo prima significa che il tuo nodo si fiderà della chiave che sente per prima, che potrebbe non essere quella del proprietario.

## Azioni rapide

Dall'elenco dei nodi puoi:
- **Toccare** un nodo per vedere la sua pagina di dettaglio
- **Tenere premuto** per le azioni rapide:
  - **Messaggio**, per aprire un messaggio diretto
  - **Imposta nome visualizzato**, per dare al nodo un [nome locale](#nomi-visualizzati)
  - **Aggiungi ai preferiti** oppure **Rimuovi dai preferiti**
  - **Disattiva notifiche** oppure **Riattiva**, mostrate solo quando il tuo nodo ha segnalato il firmware 2.7.18 o più recente
  - **Traccia percorso**, che legge **Traccia percorso tra** *N* **s** e resta disattivato per 10 secondi dopo qualsiasi richiesta di traccia percorso
  - **Apri bussola**, per un nodo con una posizione
  - **Apri vista mesh**, per un nodo con una posizione su un telefono che supporta la [vista mesh AR](map-and-waypoints#vista-mesh-ar)
  - **Ignora** oppure **Rimuovi dagli ignorati**
  - **Rimuovi**

Mentre un nodo è ignorato, le sue azioni di preferito, messaggio, traccia percorso e rimozione sono disattivate.

Tenendo premuto **il tuo nodo** ottieni invece un menu tutto suo, con solo queste azioni, ciascuna mostrata solo mentre il nodo è collegato:

- **Aggiorna stato** apre la schermata Impostazioni utente con il cursore già nel campo Messaggio di stato. Richiede il firmware 2.7.20 o più recente con il modulo Messaggio di stato incluso. Vedi [Impostazioni — Radio e utente](settings-radio-user) per il campo stesso.
- **Modifica nome** apre [Impostazioni - Radio e utente](settings-radio-user), dove cambi il nome che il tuo nodo trasmette a tutti.
- **Condividi contatto** apre la [finestra del contatto](#condivisione-di-un-contatto), sul firmware 2.6.8 o più recente.

## Condivisione di un contatto

Nella schermata di dettaglio di un nodo tocca **Condividi contatto** per creare un link e un codice QR per quel nodo. Dalla stessa finestra, **Condividi link** apre il foglio di condivisione di Android con il codice QR allegato come immagine, così chi lo riceve può scansionarlo da un altro schermo (su desktop, **Salva codice QR** salva il codice come PNG); **Scrivi su tag NFC** lo salva su un tag NFC scrivibile, e **Copia** lo mette negli appunti. Mentre quella finestra è aperta e davanti a te, il telefono offre anche lo stesso link a qualsiasi lettore NFC, così qualcuno può prendere il contatto avvicinando il suo telefono al tuo, senza alcun tag.

Condividere così il tuo contatto lo segna come verificato di persona, quindi chi lo importa vede l'icona **Contatto verificato** invece di quella firmata. Inoltrare il contatto di qualcun altro trasmette solo ciò che la tua app aveva già registrato su di lui.

### Stampa di un cartellino con il nome

Su un telefono Android con Bluetooth, **Stampa etichetta** nella stessa finestra stampa il contatto come cartellino con il nome su una stampante per etichette Niimbot D110 caricata con etichette fustellate da 12 mm, oppure su una Niimbot B1 caricata con etichette fustellate larghe 50 mm. Il cartellino riporta il codice QR del contatto, il suo nome breve e lungo e il suo ID nodo. Sulla D110, un nome breve che è una sola emoji sta a destra come una spilla, e il nome lungo diventa la riga grande.

Il foglio di stampa mostra l'etichetta come verrà stampata. Scegli **Lunghezza etichetta** in base al rotolo: 30 mm o 40 mm sulla D110, dove un'etichetta da 40 mm aggiunge una fascia d'intestazione, e 30 mm, 50 mm tonda o 80 mm sulla B1. La B1 stampa un cartellino con una fascia d'intestazione in alto, i nomi e l'ID nodo a sinistra e il codice QR a destra; il cartellino da 80 mm è lo stesso, più grande. Un'etichetta tonda ha la fascia in alto, il nome breve sopra il codice QR, e il nome lungo e l'ID nodo sotto. Il foglio dispone l'etichetta per la D110 finché non viene collegata una B1, e da quel momento per la stampante usata per ultima. Accendi la stampante, chiudi l'app Niimbot se è aperta, tocca la stampante quando compare sotto **Stampante**, poi tocca **Stampa**. L'app ricorda la lunghezza e la stampante, e si ricollega a quella stampante la volta successiva che è accesa e il foglio è aperto. La stampante ha una propria connessione Bluetooth, quindi il tuo nodo resta collegato.

Un nome lungo che renderebbe il codice QR troppo fitto per essere scansionato viene accorciato solo dentro il codice, non sull'etichetta. Un nome troppo lungo per stare sull'etichetta viene tagliato con puntini di sospensione (…). Quando la stampante si ferma, il foglio dice il motivo, per esempio coperchio aperto o nessuna etichetta.

Per aggiungere il contatto di qualcun altro, usa il pulsante di importazione nell'elenco dei nodi e scegli **Scansiona codice QR del contatto condiviso**, **Scansiona contatto condiviso via NFC** oppure **Inserisci URL del contatto condiviso**. L'app ti chiede di confermare con **Importare il contatto condiviso?**, e ti avvisa quando il contatto è uno che hai già.

## Nomi visualizzati

Puoi dare a qualsiasi nodo un nome visualizzato locale che sostituisce il suo nome lungo nell'elenco dei nodi, nei dettagli del nodo, nei messaggi, nelle notifiche, nelle mappe e nel widget del tracker dei nodi. Impostalo dal menu tenendo premuto il nodo (**Imposta nome visualizzato**) oppure dalla scheda **Nome visualizzato** nei dettagli del nodo. Salvare un nome vuoto lo cancella. I nomi sono limitati a 36 byte in UTF-8, lo stesso limite dell'app Apple.

L'avatar mostra sempre il nome breve trasmesso dal nodo. Mentre è impostato un nome visualizzato, i dettagli del nodo mostrano il nome lungo trasmesso dal nodo in una riga **Nome lungo** sotto il nome, così il nome reale resta leggibile.

I nomi visualizzati sono memorizzati solo su questo dispositivo. Non vengono mai inviati sulla mesh né passati a un'altra app, quindi i codici QR, la condivisione dei contatti, l'apertura di una posizione in un'app di mappe, e le esportazioni dei messaggi, del database dei nodi e GPX usano tutti il nome reale del nodo. Le copie di backup dell'app includono i nomi visualizzati, come le note. Rimuovere un nodo rimuove anche il suo nome visualizzato.

Anche il tuo nodo può avere un nome visualizzato, dalla sua scheda **Nome visualizzato**. La voce **Modifica nome** nel menu tenuto premuto del tuo nodo fa invece un'altra cosa: cambia il nome che il tuo nodo trasmette a tutti.

## Filtri e ordinamento

### Ricerca di testo

Scrivi nel campo **Filtro** per filtrare i nodi per nome lungo, nome breve, ID nodo (in esadecimale o decimale) o messaggio di stato. L'elenco si aggiorna mentre scrivi, e la riga sopra il campo conta i nodi online, mostrati e in totale.

### Interruttori dei filtri

Il pulsante di ordinamento alla fine del campo di ricerca apre un menu con le opzioni di ordinamento sotto **Ordina per** e questi interruttori sotto **Filtra per**.

| Filtro | Descrizione |
|--------|-------------|
| **Nascondi nodi offline** | Mostra solo i nodi sentiti negli ultimi 2 ore |
| **Mostra solo nodi diretti** | Mostra solo i nodi che il tuo nodo ha sentito direttamente via LoRa, senza ripetitori di mezzo. I nodi sentiti via MQTT sono esclusi |
| **Includi sconosciuti** | Mostra i nodi che non hanno ancora inviato le informazioni utente. **Attivo per impostazione predefinita**, così un nodo sentito prima che arrivino le sue informazioni resta visibile; questi nodi hanno un badge che indica che sono incompleti, e non si possono inviare messaggi diretti finché le loro informazioni utente non portano una chiave pubblica, a meno che il tuo nodo non sia abilitato; in quel caso accetta il messaggio solo un nodo abilitato |
| **Escludi infrastruttura** | Nasconde i nodi con ruolo di infrastruttura (Router, Router Late, Client Base e nodi Repeater obsoleti) e qualsiasi nodo al quale non si possono inviare messaggi, qualunque sia il suo ruolo |
| **Escludi MQTT** | Nasconde i nodi sentiti solo tramite il ponte internet MQTT |
| **Nascondi nodi non sentiti** | Nasconde i nodi che il tuo nodo non ha sentito da quando le sue impostazioni LoRa sono cambiate. Disattivato per impostazione predefinita, e non fa nulla finché il tuo nodo non ha il firmware 2.8.1 o più recente |
| **Solo firmati** | Mostra solo i nodi le cui trasmissioni firmate il tuo nodo ha effettivamente sentito e verificato. Più rigoroso dell'icona: un nodo 2.8 risulta firmato dalla sua versione del firmware prima che arrivi una trasmissione firmata, e un contatto verificato di persona su un firmware più vecchio non risulta affatto firmato |
| **Solo cifrati** | Mostra i nodi con una chiave pubblica corrispondente registrata, la chiave di cui ha bisogno un messaggio diretto cifrato. Un nodo con chiave non corrispondente viene escluso |
| **Mostra solo nodi ignorati** | Sostituisce l'elenco con i nodi che hai ignorato. Mentre questo è attivo ogni altro nodo è nascosto, e in cima all'elenco compare un banner che ti riporta indietro |

### Nodi non sentiti con le tue impostazioni attuali

Quando le impostazioni LoRa del tuo nodo cambiano — un preset, una regione o uno slot di frequenza diversi — i nodi
sentiti con le vecchie impostazioni restano nell'elenco ma non sono più raggiungibili. Sul firmware 2.8.1 o più recente l'app li
contrassegna con un'ora dell'ultimo ascolto arancione e un'icona del segnale barrata, e mostra in cima all'elenco un
banner: **N nodi non sentiti con le tue impostazioni LoRa attuali**. Il conteggio esclude i tuoi preferiti, il tuo nodo
e i nodi sentiti solo tramite MQTT.

Il banner offre due azioni:

- **Mantieni** chiude il banner e lascia ogni nodo al suo posto. L'app ricorda la scelta per ciascuno di quei nodi,
  quindi il banner torna solo per i nodi che non hai mantenuto. Un nodo mantenuto che il tuo nodo sente di nuovo
  viene dimenticato, e viene contato di nuovo dopo un successivo cambio di impostazioni.
- **Rimuovi** chiede una conferma, poi elimina ogni nodo conteggiato dal banner.

**Rimuovi** è un'eliminazione in blocco e non c'è annullamento, quindi usa **Mantieni** se pensi di tornare alle vecchie
impostazioni. I nodi rimossi ricompaiono se il tuo nodo li sente di nuovo.

Il filtro **Nascondi nodi non sentiti** nasconde gli stessi nodi senza eliminare nulla.

### Opzioni di ordinamento

| Ordinamento | Descrizione |
|------|-------------|
| **Ultimo ascolto** | Prima i nodi sentiti più di recente |
| **A-Z** | Ordinati per nome lungo del nodo |
| **Distanza** | Prima i nodi più vicini (richiede la condivisione della posizione) |
| **Salti di distanza** | Prima i nodi con meno salti di ripetitore |
| **Canale** | Raggruppati per indice del canale |
| **via MQTT** | Raggruppati per MQTT o nodo sentito |
| **via Preferito** (predefinito) | Prima i nodi preferiti, poi gli altri |

## Nodi per salto

Tocca l'icona dell'istogramma dei salti nella barra in alto dell'elenco dei nodi per aprire **Nodi per salto**, un grafico a barre di quanti nodi si trovano a ogni distanza di salto (0 = diretto, 1 = a un ripetitore di distanza, e così via). Filtra il grafico su una finestra di ultimo ascolto — **Tutti**, **1 ora**, **8 ore** oppure **24 ore** — per confrontare l'ultima ora con un periodo più lungo e farti un'idea di quanto è trafficata e diffusa la tua mesh locale.

## Dettaglio del nodo

Toccando un nodo si apre la vista di dettaglio con le informazioni complete. Vedi [Metriche del nodo](node-metrics) per tutti i dettagli su metriche e telemetria.

La qualità del segnale è valutata in base al tuo preset del modem. Lo stesso SNR può essere buono su un preset a lungo raggio e scarso su uno più veloce. Anche i colori dell'SNR della traccia percorso e delle informazioni sui vicini usano quel preset. Il testo dell'RSSI ha i suoi colori di intensità; influisce sulla valutazione della qualità solo quando è disponibile anche una lettura del rumore di fondo.

La scheda Dettagli riporta il nome breve del nodo, il ruolo, il messaggio di stato, gli ID, l'ora dell'ultimo ascolto, i salti di distanza, il tempo di attività, SNR e RSSI, il canale su cui è stato sentito per ultimo, lo stato **Sicurezza** e la sua chiave pubblica:

![Sezione dettagli del nodo](../../assets/screenshots/nodes_detail_section.png)

Gli indicatori di stato in linea mostrano a colpo d'occhio le metriche principali:

| Indicatore | Schermata |
|-----------|------------|
| Qualità del segnale | ![Segnale](../../assets/screenshots/nodes_signal_info.png) |
| Livello della batteria | ![Batteria](../../assets/screenshots/nodes_battery_info.png) |
| Numero di salti | ![Salti](../../assets/screenshots/nodes_hops_info.png) |
| Ultimo ascolto | ![Ultimo ascolto](../../assets/screenshots/nodes_last_heard.png) |
| Distanza | ![Distanza](../../assets/screenshots/nodes_distance_info.png) |

### Stato di supporto dell'hardware

Quando l'hardware di un nodo viene riconosciuto, la vista di dettaglio ne indica il nome e segna lo stato di supporto, preso dal registro dei dispositivi del progetto originale e non dall'app:

| Marchio | Significato |
| --- | --- |
| Rosetta (verde) | **Supportato** — hardware che il progetto originale supporta attivamente |
| Chiave inglese (azzurro) | **Hardware di costruttori indipendenti** — costruito e testato da un costruttore indipendente, mostrato come gradino a sé stante, indipendentemente dal fatto che il progetto lo abbia già promosso |
| Non verificato (rosso) | **Supportato dalla comunità** — hardware che il progetto non supporta attivamente, comprese le schede obsolete |

L'etichetta accompagna sempre il marchio, così lo stato non viene comunicato solo dal colore.

### Modello 3D del dispositivo

Quando il flasher web di Meshtastic ha un modello 3D dell'hardware del nodo, l'immagine del dispositivo nella schermata di dettaglio porta un badge 3D. Toccalo per aprire il modello a schermo intero, dove un trascinamento lo fa ruotare. Nelle versioni Google Play, **Vedi nel tuo spazio** posiziona il modello su una superficie reale alla dimensione reale tramite ARCore, e su Android 10 e successivi il pulsante di scatto salva la vista in Immagini/MT_SW. Le versioni FOSS e desktop mostrano il modello senza la vista AR.

Il modello si può ruotare anche nel browser e su iPhone e iPad, sempre senza vista AR.

Il pulsante banana (**Banana per la scala**) mette una banana di dimensioni reali accanto al dispositivo, nel visualizzatore del modello e nella vista AR. La banana è alta 185 mm (7,3 in), quindi mostra quanto è grande il dispositivo. È disattivato ogni volta che apri il modello.

### Link al dispositivo ("Lo voglio")

Quando l'hardware di un nodo viene riconosciuto, la vista di dettaglio mostra una sezione **"Lo voglio"** comprimibile con i link ai luoghi dove acquistare o saperne di più su quel dispositivo: la pagina del prodotto del produttore, le varianti del prodotto e gli annunci dei mercati regionali (come AliExpress, Amazon e i rivenditori supportati), filtrati per il tuo paese. Ogni link si apre tramite il servizio di reindirizzamento `msh.to`. I dispositivi senza link corrispondenti non mostrano la sezione.

Un elenco completo e consultabile di tutti i link è disponibile anche in **Impostazioni → Link dei dispositivi**. La voce è nascosta mentre hai aperte le Impostazioni di un nodo remoto.

Alcuni di questi sono link di affiliazione. Entrambi i luoghi lo dicono sopra i link: i link ai prodotti possono essere link di affiliazione, e gli acquisti possono far guadagnare a Meshtastic una commissione.

### Shell remota

**Apri terminale**, nella scheda **Amministrazione** del nodo, apre una shell su un nodo Linux che esegue `meshtasticd` 2.8.2 o successivo, trasportata attraverso la mesh. Il nodo l'accetta solo da un nodo la cui chiave pubblica è nell'elenco **Sicurezza → Chiave admin** dello stesso nodo, lo stesso elenco usato dall'amministrazione remota. La shell è disattivata finché l'operatore del nodo non la attiva, con `DMShell: true` sotto `Security` nel suo `config.yaml`. L'app avvia prima quella sessione di amministrazione se non ce n'è una, e il titolo della scheda mostra se è attiva. La riga può comparire su qualsiasi nodo `meshtasticd` prima che l'app conosca la sua versione del firmware; un nodo più vecchio rifiuta la shell quando viene aperta. Il terminale occupa tutta la finestra. Se il nodo non risponde mai, la schermata lo dice dopo un minuto; un nodo con la shell disattivata non risponde affatto.

La mesh trasporta poche centinaia di byte al secondo, e il terminale è costruito attorno a questo:

- Una volta che il nodo ha ripetuto il primo carattere di una riga, ciò che digiti appare **sottolineato** sul cursore finché il nodo non lo ripete. In un prompt che non ripete, come una password, non si mostra nulla di ciò che digiti; in modalità riga la casella dei comandi maschera il testo e lo tiene fuori dalla cronologia.
- Il sottotitolo mostra il tempo di andata e ritorno misurato. Quando il nodo smette di rispondere, una riga in cima al terminale dice quanto tempo fa è stato sentito l'ultima volta.
- Le due righe di tasti extra danno **ESC**, **TAB**, frecce, **HOME**, **END**, **PGUP** e **PGDN**. **CTRL** e **ALT** sono bloccanti: tocca una volta per applicarli al tasto successivo, due volte per bloccarli, una terza volta per rilasciarli. **CTRL** poi **c** interrompe un comando in esecuzione. Il Ctrl e l'Alt di una tastiera fisica funzionano come al solito.
- **Modalità riga**, nel menu **⋮**, ti dà una casella dei comandi: ogni comando parte in una sola trasmissione, **↑** e **↓** richiamano i comandi precedenti senza chiederli al nodo, e i suggerimenti offrono i comandi più comuni per un host `meshtasticd`. È il modo meno costoso di usare la shell su una mesh affollata.
- Il menu **⋮** incolla anche dagli appunti e cambia la dimensione del testo.

Colori, righe di avanzamento e `clear` si mostrano come in un terminale desktop. I programmi a schermo intero come `vi` o `top` ridisegnano tutto lo schermo per ogni tasto, cosa che la mesh non può trasportare, quindi il terminale mostra invece un avviso.

## Quando non compare nessun nodo

L'elenco resta vuoto finché il tuo nodo non sente un altro nodo.

- **Nessun dispositivo collegato** — l'app non è collegata a un nodo. Vedi [Connessioni](connections).
- **Ricerca di nodi** — il nodo è collegato e in ascolto, ma non è arrivato ancora nulla. Controlla che la sua regione e il suo preset del modem corrispondano alla mesh intorno a te, e lascia attivo **Includi sconosciuti** così un nodo che non ha ancora inviato il suo nome compare comunque. Vedi [Impostazioni — Radio e utente](settings-radio-user).
- Un nodo che ti aspetti manca — controlla gli interruttori dei filtri. **Mostra solo nodi diretti**, **Escludi MQTT** ed **Escludi infrastruttura** nascondono ciascuno un'intera categoria di nodi.

## Argomenti correlati

- [Metriche del nodo](node-metrics) — cruscotti di telemetria dettagliati per ogni nodo
- [Messaggi e canali](messages-and-channels) — invia un messaggio diretto a un nodo
- [Mappa e waypoint](map-and-waypoints) — vedi geograficamente le posizioni dei nodi
- [Scoperta della mesh locale](discovery) — traccia percorso e informazioni sui vicini per esplorare la topologia
- [Misuratore di segnale](signal-meter) — capisci cosa significano le barre del segnale
