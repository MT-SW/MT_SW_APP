---
title: Messaggi e canali
parent: Guida utente
nav_order: 3
last_updated: 2026-12-30
description: Invia e ricevi messaggi, gestisci i canali, configura la cifratura, cerca nelle conversazioni e usa la chat rapida, le reazioni e le azioni sui messaggi.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Messaggi e canali

MT_SW supporta due modalità di comunicazione: **trasmissioni sul canale** e **messaggi diretti**.

## Canali

I canali sono gruppi di comunicazione condivisi. Tutti i nodi configurati con la stessa chiave del canale possono leggere e inviare messaggi su quel canale.

### Canale predefinito

Ogni nodo della mesh include il canale predefinito **LongFast**. È cifrato con una chiave predefinita nota, quindi chiunque si trovi sulla stessa preimpostazione può leggerlo.

### Sicurezza del canale

Ogni canale ha un'icona a forma di lucchetto che mostra quanto è protetto. Tocca l'icona per vedere la stessa spiegazione all'interno dell'app.

| Icona | Significato |
|------|---------------|
| Lucchetto verde chiuso | Il canale è cifrato in modo sicuro, con una chiave AES a 128 bit o a 256 bit. |
| Lucchetto giallo aperto | Il canale non è cifrato in modo sicuro: non usa alcuna chiave oppure usa una chiave di un byte nota, e non trasporta la posizione precisa. |
| Lucchetto rosso aperto | Non cifrato in modo sicuro, e il canale trasporta dati di posizione precisa. |
| Lucchetto rosso aperto con badge di avviso | Non cifrato in modo sicuro, trasporta dati di posizione precisa e invia questi dati a internet tramite MQTT. |

La sola lunghezza della chiave non cambia l'icona: una chiave a 128 bit e una a 256 bit mostrano entrambe il lucchetto verde.

> 🔒 **Sicurezza:** configura sempre una PSK unica per le comunicazioni private. Il canale predefinito è volutamente aperto, così i nuovi utenti possono trovare la mesh, ma per tutto ciò che è sensibile dovresti creare un canale separato cifrato.

### Aggiungere un canale

1. Connettiti al tuo nodo. La voce **Canali** resta grigia finché l'app non è connessa — vedi [Connessioni](connections).
2. Vai su **Impostazioni**, poi tocca **Canali** in **Configurazione**.
3. Tocca il pulsante **+** per aggiungere un canale. L'editor si apre sulla nuova voce.
4. Imposta il nome del canale e la **PSK**, e scegli se il canale usa l'uplink e il downlink MQTT. Dando un nome a un nuovo canale viene generata per te una nuova chiave a 256 bit; l'icona di aggiornamento accanto a **PSK** ne genera un'altra.
5. Tocca **Salva** per chiudere l'editor. La modifica per ora è solo sul telefono.
6. Tocca **Invia** in fondo all'elenco dei canali per scrivere le modifiche sul nodo. **Annulla**, oppure uscire dalla schermata senza toccare **Invia**, le elimina.
7. Facoltativo: condividi i canali con le persone che hanno bisogno di accedervi — vedi [Condivisione e importazione dei canali](#condivisione-e-importazione-dei-canali).

Toccando un canale esistente si apre lo stesso editor, dove puoi cambiare il nome, la PSK, l'uplink e il downlink MQTT e la precisione della posizione. Su un canale non cifrato in modo sicuro, **Posizione precisa** è disattivata e il cursore della precisione si ferma a 15 bit. Con il firmware 2.7.13 o successivo, l'editor include anche **Silenzia sulla radio**, per il tuo nodo e tramite amministrazione remota. Silenzia il cicalino, il LED e gli avvisi a schermo del canale sulla radio, e le sue notifiche in ogni app collegata, tranne un avviso critico o un messaggio che ti menziona. Un messaggio con il carattere campanella fa comunque scattare gli avvisi a campanella della radio, se sono attivi. Nella scheda **Messaggi** un canale del genere mostra l'icona di silenzio, e la sua finestra **Silenzia notifiche** indica che è silenziato sulla radio. Un codice di canale condiviso non porta mai con sé un silenziamento, e un'importazione mantiene i silenziamenti che l'app ha letto per ultimi dal tuo nodo. Ogni modifica in questa schermata — aggiunta, modifica, eliminazione o spostamento di un canale in un nuovo ordine — attende **Invia** allo stesso modo.

### Condivisione e importazione dei canali

Nella schermata **Canali**, tocca **Condividi canali** per mostrare un codice QR e un link per i canali del tuo nodo. Su Android, condividere il link allega anche il codice QR come immagine. Su desktop, **Salva codice QR** salva il codice come PNG, come avviene in un browser che non può condividere testo. Scegli che cosa farà il codice sul nodo dell'altra persona prima di consegnarlo:

- **Sostituisci** sovrascrive tutti i canali del suo nodo con i tuoi e applica le tue impostazioni LoRa.
- **Aggiungi** mantiene i suoi canali e le sue impostazioni LoRa e aggiunge i tuoi.

Su un telefono Android con Bluetooth, **Stampa etichetta** in quella finestra stampa il codice come etichetta del canale su una stampante di etichette Niimbot D110 o B1, allo stesso modo in cui un [contatto viene stampato come cartellino](nodes#stampa-di-un-cartellino-con-il-nome). L'etichetta riporta il primo canale, la sua regione e la sua preimpostazione, e indica se la scansione aggiunge canali o li sostituisce. Un insieme di canali il cui codice QR sarebbe troppo denso per essere letto dall'etichetta non viene stampato; per stamparlo, condividi meno canali.

Per ricevere i canali di un'altra persona, usa il pulsante di importazione nella stessa schermata: **Scansiona codice QR dei canali condivisi**, **Inserisci URL dei canali condivisi** oppure, su un telefono con NFC, **Scansiona canali condivisi via NFC**. La finestra **Importa canali** elenca i canali in arrivo. Un codice creato con **Sostituisci** si apre con **Sostituisci** selezionato, un codice creato con **Aggiungi** offre solo **Aggiungi**, e il controllo **Sostituisci** e **Aggiungi** sceglie soltanto la modalità: non cambia nulla sul tuo nodo finché non tocchi **Sostituisci canali** o **Aggiungi canali**. Un canale che inoltra messaggi verso o da MQTT, oppure condivide la tua posizione, lo indica nella sua riga.

- **Sostituisci** rimuove i canali del tuo nodo, poi elenca ogni impostazione LoRa che cambierà. Le modifiche all'invio e alla ricezione, come disattivare la trasmissione, compaiono per prime in un gruppo a parte.
- **Aggiungi** mantiene i canali e le impostazioni LoRa del tuo nodo, ti permette di selezionare i canali in arrivo che vuoi e mostra quanti slot di canale sono in uso. Se la selezione non entra, una riga indica quanti nuovi canali deselezionare. Solo quando il nodo è pieno puoi deselezionare un canale già presente per fare posto, e una riga rossa indica quanti tuoi canali verranno rimossi. Un canale in arrivo con lo stesso nome di uno dei tuoi ma con una chiave diversa è contrassegnato nella sua riga.

Il titolo e i pulsanti **Annulla** e di conferma restano visibili mentre l'elenco scorre. Se l'importazione fallisce, ad esempio perché il nodo si è disconnesso, un messaggio lo indica con un pulsante **Riprova**. Finché l'app non ha letto i canali del tuo nodo, la finestra lo dice e nessuno dei due pulsanti di conferma può essere toccato.

Un link a un canale condiviso in MT_SW da un'altra app, da solo, apre la stessa finestra **Importa canali**. Qualsiasi altro testo condiviso si apre come messaggio da inviare.

### Canali archiviati

Una conversazione appartiene al canale su cui è stata svolta, non allo slot che quel canale occupava. Quando un canale lascia il tuo nodo — scansioni un altro codice QR di canale, sostituisci la chiave di un canale oppure cambi la preimpostazione del modem — la sua conversazione viene **archiviata**, non eliminata né unita a ciò che occupa lo slot.

Una conversazione archiviata:

- resta nell'elenco **Canali** con il nome che aveva il canale, sotto i canali del tuo nodo, contrassegnata da un'icona di cronologia;
- conserva tutta la cronologia dei messaggi, ricercabile come sempre;
- è di sola lettura — non puoi inviare, rispondere o reagire, perché il canale non è più sul nodo su cui inviare, e non viene proposta come destinazione di condivisione;
- torna automaticamente se aggiungi di nuovo esattamente quello stesso canale, riportando i suoi messaggi nello slot attivo.

Cambiare la preimpostazione del modem archivia anche il canale: la preimpostazione fa parte dell'identità di un canale predefinito, quindi **LongFast** e **MediumFast** sono canali diversi anche se né il nome né la chiave sono cambiati. Cambiare solo la regione non archivia nulla.

Per eliminare definitivamente una conversazione archiviata, scorrila verso sinistra nell'elenco delle conversazioni, oppure tienila premuta e eliminala dalla barra delle azioni.

## Messaggi diretti

I messaggi diretti (DM) vanno a un nodo specifico. Quando entrambi i nodi conoscono le reciproche chiavi pubbliche, il tuo nodo cifra il messaggio con la chiave pubblica dell'altro nodo, quindi nessun altro della mesh può leggerlo — nemmeno i nodi che condividono il tuo canale. Un nodo radioamatoriale (Ham) non cifra mai: i suoi messaggi diretti partono non cifrati, leggibili da chiunque sia in portata, e solo un nodo radioamatoriale li accetta.

A meno che il tuo nodo non sia radioamatoriale, deve già conoscere la chiave pubblica dell'altro nodo prima di poter inviare un DM. Le chiavi viaggiano dentro le informazioni del nodo, che i nodi trasmettono periodicamente, quindi la chiave di solito arriva da sola appena hai sentito quel nodo. Finché non arriva, un nodo che ha una propria coppia di chiavi — l'impostazione predefinita — rifiuta l'invio invece di ripiegare sulla cifratura del canale, e il messaggio mostra **Chiave del destinatario non disponibile**.

Una conversazione con chiave pubblica mostra un'icona di cifratura nella sua barra superiore. Un lucchetto verde chiuso indica che il messaggio diretto è protetto dalla cifratura a chiave pubblica; una chiave rossa barrata indica che la chiave pubblica del nodo è cambiata e non corrisponde più a quella memorizzata dal tuo nodo. Tocca l'icona per i dettagli. Questa icona descrive la cifratura della conversazione, quindi mantiene i lucchetti con ogni versione del firmware invece di mostrare i badge di firmato o verificato dell'elenco dei nodi. Una risposta che arriva cifrata con la chiave di un canale invece che con la cifratura a chiave pubblica resta nella stessa conversazione e porta un lucchetto giallo aperto accanto ai suoi dettagli del segnale; chiunque abbia quella chiave di canale può leggerla. Tieni premuto il messaggio per i dettagli.

### Inviare un messaggio diretto

1. Apri la scheda **Messaggi** e seleziona una conversazione, oppure tieni premuto un nodo nell'elenco dei nodi e scegli **Messaggio**.
2. Scrivi il tuo messaggio e tocca **Invia**.

Con una tastiera fisica, Invio invia il messaggio e Maiusc+Invio va a capo. Il tasto Invio della tastiera a schermo va sempre a capo.

### Gestire l'elenco delle conversazioni

La scheda **Messaggi** elenca le tue conversazioni. Ogni riga mostra ciò che ti serve a colpo d'occhio, e puoi
agire direttamente su di essa:

- **Le bozze non inviate restano.** Scrivi in una conversazione e esci senza inviare: il testo è ancora lì quando torni. La riga
  la mostra come `Bozza: …` al posto dell'ultimo messaggio — una bozza non inviata è ciò per cui la riga aspetta *te*.
- **Contatore dei non letti.** Un numero resta sulla riga finché non apri la conversazione.
- **Scorri verso destra per silenziare** (scorri di nuovo per riattivare) e **scorri verso sinistra per eliminare**. Un silenziamento
  dura finché non lo riattivi. Eliminare chiede conferma; silenziare mostra una barra con **Annulla**. Questi silenziamenti sono
  quelli del telefono; un canale silenziato sulla radio resta silenziato finché non disattivi **Silenzia sulla radio** nell'
  [editor del canale](#aggiungere-un-canale).
- **Tieni premuto per selezionare** una o più conversazioni, poi usa la barra delle azioni per **Fissa**, **Segna come non letto**,
  silenziarle o eliminarle insieme. Il silenziamento della barra delle azioni apre **Silenzia notifiche**, dove scegli **8 ore**,
  **1 settimana** o **Sempre**, oppure **Riattiva**. Quando tutte le conversazioni selezionate sono già fissate, **Fissa** diventa
  **Rimuovi fissaggio**. Le conversazioni fissate mostrano un segno di puntina e salgono in cima alla **loro sezione**.
- **L'icona (i) in cima all'elenco** apre una breve guida: che cosa fanno il tocco, il tenere premuto e lo scorrimento, come silenziare e cosa significano le etichette di consegna.
- **La durata del silenziamento è uguale ovunque:** 1 ora, 24 ore, 2 giorni, 1 settimana, 2 settimane, 1 mese o sempre (chat private, canali e un dispositivo su un canale). I silenziamenti vecchi di 8 ore continuano a funzionare fino alla scadenza. I messaggi silenziati vengono comunque salvati; sono disattivati solo le notifiche e il suono.
- **L'elenco è diviso in Canali e Messaggi diretti**, ciascuno con un'intestazione richiudibile e ordinato in modo indipendente — così un messaggio diretto fissato sale all'interno della sua sezione, non sopra quella dei Canali.

### Bolle di conversazione

Su Android 11 e versioni successive, una notifica di messaggio può essere aperta come **bolla** mobile che resta sopra tutto ciò che stai facendo. Tocca l'icona della bolla sulla notifica per promuovere una conversazione; Android ricorda la scelta per ogni conversazione, e le impostazioni di sistema delle Bolle decidono se vengono proposte.

### Stati dei messaggi

Un'etichetta di stato compare solo sotto i **tuoi** messaggi in uscita (i messaggi in arrivo dagli altri non mostrano alcuna etichetta di stato):

| Stato | Significato |
|-------|---------|
| Invio in corso... | In coda o già passato al tuo nodo, non ancora risolto in un senso o nell'altro. Entrambe le fasi condividono questo testo, ma l'icona e il colore cambiano man mano che avanza — una nuvola gialla di caricamento mentre è in coda, una freccia blu quando il tuo nodo l'ha ricevuto |
| Consegnato al destinatario | È tornata una conferma per un messaggio diretto |
| Consegnato al destinatario · provato | La conferma più forte. La conferma conteneva una prova che solo il destinatario poteva produrre. Richiede il firmware 2.8.1 o successivo |
| Prova di consegna fallita | Qualcosa ha confermato il messaggio senza la chiave che possiede solo il destinatario, quindi la conferma non dimostra che il destinatario l'ha ricevuto |
| Consegnato alla mesh | Per una trasmissione sul canale, il messaggio ha raggiunto la mesh (le trasmissioni non hanno una conferma per destinatario) |
| Inoltrato, non confermato dal destinatario | Per un messaggio diretto, mostrato in colore di avviso — il messaggio è stato inoltrato ma non è ancora tornata una conferma |
| Instradamento tramite catena SF++… | Instradato/bufferizzato dalla catena Store & Forward Plus Plus |
| Confermato sulla catena SF++ | Consegnato e confermato tramite la catena SF++ |
| Errore | Consegna fallita — tocca lo stato per il motivo preciso (vedi [Errori di consegna](#errori-di-consegna)) |

Tocca lo stato sotto un messaggio inviato per aprire i dettagli di consegna. Per un messaggio fallito, o per un messaggio diretto contrassegnato **Inoltrato, non confermato dal destinatario**, scegli **Rinvia** per inviarlo di nuovo. Il messaggio mantiene il suo posto nella conversazione e il suo stato ricomincia da capo. **Rinvia** non viene offerto per **Discrepanza canale/chiave** o **Il messaggio è troppo grande per essere inviato**, che un secondo tentativo non può risolvere, né in una conversazione archiviata.

La stessa finestra indica il nodo che ha inoltrato: per un messaggio di canale il nodo che lo ha inoltrato, e per un messaggio diretto il nodo che ha inoltrato la conferma di ritorno, come **Conferma inoltrata da Ridge (0x5A)**. Un pacchetto porta solo l'ultimo byte dell'ID del nodo che inoltra, quindi il nome è la migliore corrispondenza dell'app tra i nodi che conosce e può essere sbagliato. Non compare alcuna riga quando non è stato registrato alcun inoltro, quando la conferma è arrivata direttamente dal destinatario, o quando il tuo nodo l'ha ricevuta tramite MQTT. Una conferma che ha attraversato un ponte MQTT e poi ha raggiunto il tuo nodo tramite LoRa indica il suo ultimo inoltro LoRa, se il tuo nodo usa il firmware 2.7.5 o successivo.

### Errori di consegna

Quando un messaggio non viene consegnato, l'indicatore di errore mostra che cosa è andato storto:

| Errore | Significato | Che cosa fare |
|-------|---------|------------|
| Nessun percorso | Non esiste un percorso verso il nodo di destinazione | Il destinatario potrebbe essere offline o fuori portata della mesh. Riprova più tardi o avvicinati. |
| Nessuna interfaccia radio | Nessuna interfaccia radio disponibile per inviare | Verifica che il tuo nodo sia connesso e disponibile. |
| Consegna alla mesh fallita | Tentativi esauriti. La stessa etichetta copre tre cause reali — un inoltro che rifiuta (NAK), un semplice timeout e l'esaurimento delle ritrasmissioni. Un messaggio che un inoltro ha già confermato mantiene **Consegnato alla mesh** o **Inoltrato, non confermato dal destinatario** quando le sue ritrasmissioni si esauriscono | Avvicinati, migliora il segnale o aspetta che le condizioni migliorino. Tocca l'errore per la causa precisa. |
| Limite di frequenza | La mesh ti sta limitando perché invii troppo rapidamente | Attendi prima di inviare di nuovo. |
| Non autorizzato | La destinazione ha rifiutato la richiesta | Verifica di avere il canale e le chiavi giuste per quel nodo. |
| Il destinatario richiede la tua chiave | La cifratura del messaggio diretto non è potuta completarsi perché l'altro nodo non ha ancora la tua chiave pubblica | Scambia le informazioni del nodo — la chiave viaggia con esse. Frequente nel primo DM a un nuovo contatto. |
| Chiave del destinatario non disponibile | Non hai la chiave pubblica del destinatario | Aspetta che arrivino le informazioni del suo nodo, oppure chiedigli di trasmetterle. |
| Impossibile inviare il messaggio cifrato | La cifratura è fallita per questo messaggio diretto | Verifica che entrambi i nodi si siano scambiati le chiavi e usino firmware compatibili. |
| Sessione di amministrazione scaduta | Una sessione di amministrazione remota è scaduta | Riapri le impostazioni del nodo remoto per avviare una nuova sessione. |
| Chiave di amministrazione non autorizzata | Il nodo di destinazione non accetta la tua chiave di amministrazione | Verifica che la chiave di amministrazione sia la stessa su entrambi i nodi. |
| Discrepanza canale/chiave | Il canale/la chiave di destinazione non corrisponde | Verifica che entrambi i nodi condividano lo stesso canale e la stessa PSK. |
| Il messaggio è troppo grande per essere inviato | Il messaggio supera la dimensione massima del carico utile | Accorcia il messaggio e riprova. |
| Nessuna risposta dell'app | L'app o il plugin non ha risposto alla richiesta | Riprova oppure controlla lo stato dell'app o del modulo di destinazione. |
| Limite del duty cycle | Raggiunto il limite regionale di tempo di trasmissione | Attendi che la finestra del duty cycle si resetti. |
| Richiesta non valida | Richiesta malformata o non valida | Riprova dopo aver aggiornato o riavviato l'app se il problema persiste. |

> 💡 **Suggerimento:** la maggior parte degli errori di consegna si risolve da sola. Se un nodo è raggiungibile a intermittenza, la mesh riproverà. Per gli errori persistenti **Nessun percorso**, verifica che i nodi Router intermedi siano online.

## Funzioni dei messaggi

### Chat rapida

Messaggi preconfigurati per comunicare rapidamente, utili quando scrivere è poco pratico (guanti, schermo piccolo, urgenze):

- La riga della chat rapida è nascosta finché non la attivi. Apri una conversazione, tocca il menu a tre punti nella barra superiore, poi tocca **Mostra menu chat rapida**. **Nascondi menu chat rapida** la rimette via.
- La riga contiene una voce integrata, la campanella di allerta 🔔. Aggiunge un messaggio di allerta che include il carattere campanella, che i client che lo supportano segnalano come allerta. Ogni altro pulsante della riga è uno che hai creato tu.
- Aggiungi, modifica, riordina ed elimina le tue voci dallo stesso menu a tre punti — tocca **Opzioni chat rapida**.

![Opzione di chat rapida](../../assets/screenshots/messages_quick_chat.png)

Ogni voce della chat rapida ha un **Nome** — l'etichetta del pulsante, limitata a cinque caratteri, scritta tutta in maiuscolo e compilata per te a partire dal testo del messaggio — e il **Messaggio** che trasporta. Un interruttore decide che cosa fa il pulsante quando lo tocchi. Una nuova voce parte con **Invia subito**, quindi un tocco invia il messaggio direttamente; disattiva l'interruttore e l'etichetta diventa **Aggiungi al messaggio**, che mette il testo nel campo di scrittura perché tu lo modifichi prima.

![Nuova finestra di chat rapida con nome, messaggio e interruttore Invia subito](../../assets/screenshots/messages_edit_quick_chat.png)

### Cercare nei messaggi

La ricerca copre tutta la cronologia di qualsiasi conversazione, dalla schermata della chat:

1. Apri una conversazione (un canale o un messaggio diretto).
2. Tocca l'**icona di ricerca** nella barra superiore.
3. Scrivi nel campo **Cerca messaggi…**. La ricerca si esegue mentre scrivi, su tutti i messaggi salvati in quella conversazione.
4. Usa il contatore **N / M** dei risultati e le **frecce precedente / successivo** per passare da una corrispondenza all'altra, evidenziate nella conversazione.

![Barra di ricerca dei messaggi con contatore dei risultati e frecce precedente/successivo](../../assets/screenshots/messages_search_bar.png)

La ricerca resta nella conversazione da cui l'hai aperta e non raggiunge altri canali o contatti. Confronta i messaggi memorizzati sul telefono, quindi funziona anche senza connessione.

### Filtro dei messaggi

Il menu a tre punti della conversazione porta anche al filtro dei messaggi, che nasconde i messaggi che contengono le parole che elenchi. **Filtro messaggi** apre le sue impostazioni, **Mostra N filtrati** rivela ciò che ha nascosto in questa conversazione, e **Disattiva filtro qui** lo spegne solo per questa conversazione. Vedi [Impostazioni — Moduli e amministrazione](settings-module-admin) per l'elenco delle parole.

### Bolle dei messaggi

I messaggi appaiono come bolle di chat — i messaggi inviati a destra, quelli ricevuti a sinistra. Ogni bolla mostra il mittente, l'ora e lo stato di consegna. I messaggi con risposte includono un'anteprima citata del messaggio originale sopra la risposta.

### Formattazione del testo

I messaggi supportano il **Markdown** leggero in linea. I messaggi ricevuti mostrano lo stile con i caratteri di sintassi rimossi:

| Tipo | Sintassi | Appare come |
|------|--------|------------|
| Grassetto | `**grassetto**` | **grassetto** |
| Corsivo | `*corsivo*` | *corsivo* |
| Barrato | `~~barrato~~` | ~~barrato~~ |
| Codice in linea | `` `codice` `` | `codice` in monospazio |
| Link | `[etichetta](https://example.com)` | una **etichetta** da toccare |

Quando scrivi, metti il cursore nel campo del messaggio e digita almeno tre caratteri per mostrare una **barra degli strumenti di formattazione** sotto il campo. Seleziona un testo e tocca uno stile per racchiuderlo (tocca di nuovo per toglierlo); senza selezione, uno stile inserisce una coppia vuota con il cursore tra i marcatori. Il pulsante del link apre una finestra per inserire un URL. Mentre scrivi, il campo mostra il testo formattato, ma il messaggio che invii contiene ancora i caratteri Markdown.

La formattazione viaggia sulla mesh come caratteri letterali, gli stessi byte inviati dal client Apple. I client che non supportano il Markdown (app più vecchie, client firmware semplici) mostrano i caratteri grezzi `**`/`~~`. URL, indirizzi email e numeri di telefono vengono collegati automaticamente, con o senza Markdown.

### Menzioni

Scrivi `@` mentre componi per menzionare un nodo — un selettore suggerisce i contatti corrispondenti man mano che scrivi. In un messaggio ricevuto, una menzione compare come un'etichetta evidenziata con il nome del nodo; toccala per andare direttamente alla pagina dei dettagli di quel nodo.

### Reazioni

Reagisci ai messaggi con emoji:
- **Tieni premuto** un messaggio — oppure toccalo due volte — per far comparire una barra di reazioni rapide sopra la bolla. Aprire la barra non invia nulla.
- La barra si legge da sinistra: **Altre azioni sul messaggio** (i tre puntini), **Altre reazioni** (aggiungi), poi le emoji che usi di più, quella più usata proprio accanto al pulsante di aggiunta.
- Tocca un'emoji nella barra per inviarla; tocca **Altre reazioni** per aprire il selettore completo, oppure tocca un punto qualsiasi fuori dalla barra per chiuderla senza
  inviare. Una reazione è un vero pacchetto della mesh, quindi parte solo quando scegli un'emoji.
- Le reazioni compaiono sotto la bolla del messaggio
- Più utenti possono reagire allo stesso messaggio
- Puoi reagire ai tuoi messaggi o a quelli degli altri
- Tieni premuto un badge di reazione per aprire la stessa barra
- Tocca un badge di reazione per vedere chi ha reagito. Una reazione ricevuta indica il nodo che l'ha inoltrata, e i dettagli di consegna della tua reazione indicano l'inoltro allo stesso modo di un messaggio inviato

![Badge di reazione emoji mostrati sotto un messaggio](../../assets/screenshots/messages_reaction.png)

Le reazioni usano meno banda della mesh rispetto ai messaggi di testo completi.

### Rispondere

**Scorri un messaggio verso destra** per rispondere — la finestra di scrittura si apre con quel messaggio citato.
Superando la soglia di risposta l'azione si attiva; se rilasci prima, il messaggio torna indietro senza inviare nulla.
Anche **Rispondi** è nel foglio delle azioni, raggiungibile tenendo premuto e poi toccando **Altre azioni sul messaggio**.

### Separatori di giorno

I messaggi sono raggruppati per giorno. Il separatore sopra il primo messaggio di ogni giorno riporta **Oggi** o **Ieri** per i due giorni più recenti, e la data stessa per quelli più vecchi.

### Vai all'ultimo

Scorrendo indietro in una conversazione compare un controllo per tornare all'ultimo messaggio. Quando arrivano messaggi mentre sei scorso indietro, indica il mittente più recente e aggiunge un conteggio degli altri messaggi non letti. Quel conteggio riguarda i messaggi, non le persone: cinque messaggi non letti di una sola persona compaiono come il suo nome **+4**.

### Azioni sul messaggio

Tieni premuto o tocca due volte un messaggio per aprire la barra delle reazioni rapide, poi tocca **Altre azioni sul messaggio**
(l'icona dei puntini su quella barra) per aprire il foglio delle azioni. La riga delle emoji corre in cima al foglio — lì vivono le
reazioni. Più in basso, compare **Firmato · verificato** su un messaggio la cui firma il tuo nodo ha controllato con la chiave del
mittente, e **Consegna provata**, **Prova di consegna fallita** o **Prova di consegna non verificata** compare quando la conferma del
tuo messaggio conteneva una prova di consegna. Seguono l'ora del messaggio e lo stato di consegna e, per un messaggio ricevuto, il
nodo che te lo ha inoltrato, come **Inoltrato da Ridge (0x5A)**. Nessun inoltro compare per un messaggio ricevuto direttamente dal
mittente o per uno che il tuo nodo ha ricevuto tramite MQTT. Un messaggio che ha attraversato un ponte MQTT e poi ha raggiunto il
tuo nodo tramite LoRa mostra il suo ultimo inoltro LoRa, se il tuo nodo usa il firmware 2.7.5 o successivo. Poi ci sono queste azioni:

- **Rispondi** — cita il messaggio nella tua risposta
- **Copia** — copia il testo del messaggio negli appunti
- **Traduci** — traduce un messaggio ricevuto nella lingua del dispositivo e passa dal testo originale a quello tradotto (solo versione Google Play; usa la traduzione sul dispositivo). La prima traduzione in una lingua chiede di scaricare un modello linguistico una tantum e ne indica le dimensioni, poi traduce quando il download è finito. Se il download fallisce, o il messaggio è già nella tua lingua, l'app lo dice invece di tradurre
- **Seleziona** — avvia la selezione multipla, così puoi agire su più messaggi insieme
- **Silenzia i messaggi da questo dispositivo su questo canale** — (solo per i canali, non sui tuoi messaggi) scegli una durata di silenziamento dall'elenco. I messaggi restano salvati e visibili; sono disattivate solo le notifiche e il suono, e solo su quel canale. Accanto al nome del dispositivo silenziato compare una piccola icona di altoparlante, e la stessa voce del menu diventa **Riattiva questo dispositivo su questo canale**. Il silenziamento sopravvive al riavvio dell'app
- **Elimina** — rimuove il messaggio da questo telefono. Funziona su qualsiasi messaggio della conversazione, tuo o non tuo, e non lo rimuove dal nodo o dal telefono di nessun altro

### Priorità dei messaggi

L'app invia ogni messaggio che scrivi con la stessa priorità predefinita — non esiste un livello di emergenza o di allerta da scegliere, e nulla nell'app mette un messaggio diretto sopra una trasmissione sul canale. Un'eventuale gerarchia tra loro avviene nel firmware, non qui. (L'app contrassegna come affidabili o in background alcuni suoi traffici interni, come i pacchetti di amministrazione e traceroute, ma questo non è qualcosa che controlli dal compositore dei messaggi.)

### Limiti dei messaggi

- **Lunghezza massima:** 200 byte (circa 200 caratteri per il testo ASCII)
- Il limite di 200 byte vale per il compositore dell'app — il limite del carico utile della mesh è 233 byte, quindi i messaggi di altri mittenti (ad esempio le App Functions) possono arrivare un po' più lunghi
- **Limitazione di frequenza:** la mesh garantisce l'equità nell'uso del tempo di trasmissione; un volume elevato di messaggi può essere rallentato
- **Consegna:** i messaggi vengono rinviati automaticamente se non arriva nessuna conferma

## Buone pratiche

- Usa i canali per il coordinamento di gruppo
- Usa i messaggi diretti per la comunicazione privata tra persone
- Mantieni i messaggi brevi — la banda della mesh è limitata
- Configura la cifratura per le comunicazioni sensibili

## Argomenti correlati

- [Nodi](nodes) — tocca un nodo per iniziare un messaggio diretto
- [Impostazioni — Radio e utente](settings-radio-user) — configura la cifratura dei canali e le preimpostazioni
- [MQTT](mqtt) — collega i messaggi dei canali a internet
- [Configurazione dei canali](https://meshtastic.org/docs/configuration/radio/channels) — impostazioni dettagliate dei canali su meshtastic.org
