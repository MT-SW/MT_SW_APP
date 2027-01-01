---
title: Connessioni
parent: Guida utente
nav_order: 2
last_updated: 2027-01-01
description: Collega il telefono, il computer o il browser a un nodo della mesh tramite Bluetooth, USB, TCP/IP o WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Connessioni

MT_SW supporta più metodi di trasporto per comunicare tra il telefono o il computer e un nodo.

## Bluetooth (BLE)

Il Bluetooth Low Energy è il metodo di connessione predefinito e più comune su Android.

### Abbinare una radio

1. Accendi il nodo. La maggior parte dei nodi annuncia la propria presenza via Bluetooth appena si avvia, quindi non c'è alcuna modalità di abbinamento da attivare. I nodi con uno schermo tattile a colori escono di fabbrica con il Bluetooth spento, quindi prima attivalo dal menu sullo schermo del nodo.
2. Apri l'app e vai alla scheda **Connetti**.
3. Tocca **Cerca dispositivi Bluetooth**. I nodi della mesh vicini compaiono nell'elenco.
4. Seleziona il tuo nodo dall'elenco.
5. Android ti chiede di abbinare. Se il nodo ha uno schermo, mostra un PIN a sei cifre. Digitalo nella finestra di Android. Se il nodo non ha schermo, il PIN è `123456`.

![Ricerca di dispositivi Bluetooth, con un nodo trovato nell'elenco](../../assets/screenshots/connections_bluetooth_scan.png)

### Connettersi da un codice QR o da un tag NFC

Alcuni nodi hanno un codice di connessione, stampato su un'etichetta o mostrato sullo schermo del nodo. Inquadralo con la fotocamera del telefono, oppure apri il pulsante fluttuante nella scheda **Connetti**, tocca **Scansiona codice QR di connessione** e puntalo sul codice. Lo stesso pulsante accetta anche il link incollato come URL. Un codice può arrivare anche da un tag NFC: avvicina il telefono a un tag che contiene il link nella forma `meshtastic://meshtastic/connections`, oppure scegli prima **Scansiona codice NFC di connessione** dal pulsante. L'app chiede se connettersi e mostra l'indirizzo del nodo, più il suo PIN di abbinamento quando il codice ne ha uno. Tocca **Connetti** e l'app copia il PIN e abbina. Fino ad Android 16 l'app inserisce il PIN per te, e se Android lo rifiuta, la finestra di abbinamento lo chiede; su Android 17 la finestra di abbinamento lo chiede e tu lo incolli. Opzione MT_SW: se hai attivato il menu di importazione nella barra in alto (Impostazioni, Funzioni MT_SW), lo stesso menu è il pulsante più in cima alla scheda **Connetti**, al posto del pulsante fluttuante. Su iPhone/iPad il menu legge il codice con la fotocamera (iOS chiede il permesso della fotocamera) oppure accetta il link come URL; i tag NFC lì non sono disponibili.

Un codice letto che non è un codice di connessione della mesh, oppure che ha un indirizzo che l'app non può usare, mostra "Questo codice non è un codice di connessione della mesh." e non collega nulla. Un indirizzo di rete richiede un host, e un indirizzo USB richiede un nome di porta. Un PIN nel codice che non sia di sei cifre da 100000 a 999999 (quindi senza zero iniziale) viene ignorato, e l'abbinamento lo chiede come al solito.

Per creare un codice di connessione per il nodo a cui sei connesso, tocca **Stampa etichetta** sulla scheda di connessione. Stampa un'etichetta di connessione su una stampante di etichette Niimbot D110 o B1, nello stesso modo in cui un [contatto viene stampato come badge](nodes#printing-a-name-tag), con i nomi del nodo accanto al codice sotto una fascia SCAN TO CONNECT su tutte le lunghezze di etichetta. La riga in basso indica come la scansione stabilisce la connessione (Bluetooth, Wi-Fi o Ethernet, con «PIN» quando il codice ne contiene uno) e aggiunge l'ID del nodo dove c'è spazio; la scheda della B1 ha l'ID del nodo su una riga propria, e la sua etichetta da 70 mm indica come la scansione stabilisce la connessione sotto il nome breve, con l'ID del nodo nella striscia lungo il fondo. Il pulsante compare su un telefono Android con Bluetooth, per un nodo connesso via Bluetooth o rete; una connessione USB non ha codice da condividere.

> 🔒 **Sicurezza:** Quando il nodo è collegato via Bluetooth e abbina con un PIN fisso da 100000 a 999999, il codice contiene quel PIN, e chiunque scansiona l'etichetta può abbinarsi al nodo. Disattiva **Includi il PIN di abbinamento** nel foglio di stampa per stampare solo l'indirizzo. Il PIN non viene mai stampato come testo, e l'app non lo imposta né lo cambia mai. Un nodo collegato via rete, oppure uno che abbina con un PIN casuale o senza PIN, riceve un codice senza PIN.

Per cambiare il metodo di abbinamento, oppure per accendere il Bluetooth su un nodo che lo esce di fabbrica spento, apri **Impostazioni → Configurazione dispositivo → Bluetooth**. Vedi [Impostazioni — Radio e utente](settings-radio-user). Per maggiori informazioni, vedi [Configurazione Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) su meshtastic.org.

Usa il selettore del trasporto — una riga di pulsanti segmentati sotto la scheda della connessione — per passare tra i trasporti Bluetooth, Rete e USB (ne è attivo uno alla volta):

![Schermata Connessioni con il selettore del trasporto che mostra Bluetooth, Rete e USB](../../assets/screenshots/connections_transport_filters.png)

Sull'hardware senza Bluetooth LE il selettore non mostra **Bluetooth**, e sull'hardware senza host USB non mostra **USB**. Quando **Rete** è l'unico trasporto rimasto, il selettore è nascosto.

> 💡 **Suggerimento:** Se il tuo nodo non compare, controlla che non sia già collegato a un altro telefono, oppure che non sia fuori portata.

L'app mostra cosa, dal lato dell'app, blocca una ricerca, insieme alla soluzione:

| Cosa vedi | Cosa significa |
|---|---|
| Una scheda che chiede **Dispositivi nelle vicinanze** | Il permesso non è stato concesso. **Concedi permesso** lo richiede; quando Android smette di chiederlo, il pulsante diventa **Apri impostazioni**. |
| **Il Bluetooth è spento** | L'adattatore è disattivato — la scheda apre le impostazioni del Bluetooth. |
| **La scansione Bluetooth richiede anche i servizi di localizzazione** | Solo Android 11 e precedenti: il permesso c'è, ma l'interruttore di sistema della localizzazione è spento. |
| Nessuna scheda, e **Nessun dispositivo Bluetooth rilevato** sotto l'intestazione | Dal lato dell'app non c'è nulla che blocchi la ricerca. Il nodo è fuori portata, spento, oppure già collegato altrove. |

La spiegazione sta in quella scheda, non nel pulsante di ricerca: toccando **Cerca dispositivi Bluetooth** dopo averlo rifiutato una volta, Android viene richiesto di nuovo direttamente.

### Stato della connessione

L'icona della scheda **Connetti** nella barra di navigazione mostra lo stato della connessione con il colore:

| Icona | Stato | Descrizione |
|------|-------|-------------|
| 🟢 | Collegato | Collegamento attivo con il nodo. La targhetta mostra il trasporto in uso: Bluetooth, Wi-Fi o USB |
| 🟠 | Connessione in corso | Connessione in corso, caricamento della configurazione e dell'elenco dei nodi, oppure riconnessione dopo una caduta con un conto alla rovescia fino al prossimo tentativo |
| 🔴 | Disconnesso | Nessuna connessione attiva, oppure l'app ha smesso di provare dopo un errore. Tocca **Connetti** per riprovare |
| 🟡 | Dispositivo in sospensione | Un nodo che risparmia energia ha chiuso il collegamento Bluetooth per andare in sospensione. L'app aspetta che si svegli e si ricolleghi, non è un errore |

Questi sono i quattro stati che l'app gestisce. "Dispositivo in sospensione" è normale con le configurazioni che risparmiano energia e non richiede alcuna azione.

Durante la connessione, un indicatore mostra lo stato attuale — tocca **Interrompi connessione** per abbandonare il tentativo:

![Stato di connessione](../../assets/screenshots/connections_connecting.png)

La riga di stato indica il passo in corso: connessione alla radio, poi caricamento della sua configurazione e del suo elenco di nodi. Un passo che dura meno di mezzo secondo viene saltato invece di lampeggiare. Dopo una caduta, mostra un conto alla rovescia fino al prossimo tentativo. **In attesa di connessione** significa che un'altra parte dell'app sta usando il collegamento, ad esempio un aggiornamento del firmware via USB; la connessione parte quando questo finisce. Quando un tentativo fallisce, una riga sotto spiega il motivo:

| Messaggio | Cosa fare |
|---|---|
| Radio non trovata | Accendi il nodo e avvicinati. |
| Impossibile connettersi | Scollega il nodo da qualsiasi altra app o dispositivo. Altrimenti avvicinati, oppure dimentica il nodo nelle impostazioni Bluetooth e abbina di nuovo. |
| La radio richiede l'abbinamento | Abbina quando il sistema lo chiede, con il PIN sullo schermo del nodo, oppure con il suo PIN fisso se ne è impostato uno. |
| La radio ha rifiutato la connessione | Di solito manca l'abbinamento: riprova e inserisci il PIN quando richiesto. |
| Abbinamento non riuscito | Controlla il PIN e abbina di nuovo. |
| La connessione è caduta | Avvicinati. L'app continua a riprovare. |
| Il Bluetooth è spento | Accendilo. Su Android 11 e precedenti il messaggio nomina anche i servizi di localizzazione, che lì servono alla scansione. |

Il testo d'errore della piattaforma va nel registro dell'app, non sulla scheda.

Una volta collegato, la scheda della connessione mostra il nome e la versione firmware del nodo, la sua potenza del segnale via Bluetooth, e la sua preimpostazione del modem LoRa e la regione, per esempio "Long Range - Fast · Stati Uniti". Un nodo con impostazioni modem personalizzate mostra **Personalizzato** al posto della preimpostazione. Tocca la riga della preimpostazione per aprire la schermata LoRa.

Se non hai ancora scelto un nodo, la scheda della connessione mostra **Nessun dispositivo selezionato**. Un pannello senza nulla da elencare lo dice sotto la sua intestazione, con un suggerimento:

| Pannello | Cosa mostra |
|---|---|
| Bluetooth | **Nessun dispositivo Bluetooth rilevato**, e "Assicurati di essere nel raggio del dispositivo." Avvia una ricerca dall'intestazione. |
| Rete | **Nessun dispositivo di rete rilevato**, e "Assicurati di essere connesso alla stessa rete del dispositivo." Mostrato solo finché non è stato trovato nulla e **Dispositivi di rete usati di recente** è vuoto. **Aggiungi dispositivo manualmente…** resta sotto. |
| USB | **Nessun dispositivo USB rilevato**, e "Collega un dispositivo con un cavo USB dati per usare la seriale." Nel browser, **Nessun dispositivo seriale aggiunto**, con il rimando a **Aggiungi dispositivo seriale…**. |

### Risoluzione dei problemi Bluetooth

- **Nodo non trovato:** Spegni e riaccendi il Bluetooth. Su Android 11 e precedenti, controlla anche che i servizi di localizzazione di sistema siano accesi. Quelle versioni non restituiscono risultati di ricerca senza di essi.
- **La ricerca Bluetooth non è potuta partire:** Riprova, e se si ripete spegni e riaccendi il Bluetooth.
- **La connessione cade:** Avvicinati al nodo; controlla le interferenze.
- **Abbinamento non riuscito, oppure abbinamento non completato:** Controlla che il permesso **Dispositivi nelle vicinanze** sia concesso, poi abbina di nuovo.
- **Abbinamento rifiutato:** Dimentica il dispositivo nelle impostazioni Bluetooth di Android e riprova.
- **Impossibile stabilire una connessione stabile dopo ripetuti tentativi:** L'app ha smesso di riprovare dopo tre handshake falliti. Un nodo che qui continua a fallire di solito va in crash alla riconnessione. Riavvia il nodo spegnendolo e riaccendendolo, poi tocca di nuovo il nodo nella scheda **Connetti** per avviare un tentativo nuovo.

## USB seriale

Le connessioni USB sono un'alternativa cablata, utile su computer o quando il Bluetooth non è disponibile.

### Configurazione

1. Collega il nodo al telefono con un cavo USB dati. I cavi solo di ricarica non hanno linee dati, e un nodo collegato con uno di questi non compare mai nell'elenco.
2. L'app chiede il permesso USB. Tocca **Consenti**.
3. La connessione si stabilisce automaticamente.

> ℹ️ **Nota:** Le connessioni USB richiedono il supporto OTG sui dispositivi Android.

### Risoluzione dei problemi USB

- **Permesso USB negato:** Scollega il nodo e ricollegalo. Android lo chiede di nuovo alla riconnessione.
- **Nessun nodo nell'elenco:** Controlla che il cavo trasporti dati e non solo corrente, e che il telefono supporti OTG.

## TCP/IP (Rete)

Alcuni nodi della mesh supportano la connettività Wi-Fi/Ethernet, che permette connessioni basate su TCP sulla rete locale. Porta prima il nodo sulla tua rete. Collegalo via Bluetooth o USB, apri **Impostazioni → Configurazione dispositivo → Rete**, e in **Opzioni Wi-Fi** attiva **WiFi attivato** e inserisci l'**SSID** e la **Password**. La schermata Rete compare solo per i nodi il cui hardware supporta Wi-Fi o Ethernet. Quando il nodo ha un indirizzo, torna qui e collegati ad esso tramite la rete.

### Collegarsi tramite la rete

1. Assicurati che il nodo sia sulla stessa rete locale del tuo telefono o computer.
2. Nella scheda **Connetti**, seleziona **Rete** nel selettore del trasporto.
3. Scegli il nodo in uno dei due modi:
   - **Cerca dispositivi di rete**: attivalo per rilevare automaticamente i nodi che si annunciano sulla rete locale (mDNS / `_meshtastic._tcp`). I dispositivi trovati compaiono nell'elenco; toccane uno per collegarti.
   - **Aggiungi dispositivo manualmente…**: inserisci l'indirizzo IP (o il nome host) del nodo e la porta (predefinita: `4403`), oppure un URL `ws://` o `wss://` per raggiungerlo via WebSocket (sotto).
4. Gli indirizzi di rete già usati vengono ricordati sotto **Dispositivi di rete usati di recente** per riconnettersi (tocca e tieni premuto per rimuoverne uno).

### WebSocket

Un nodo il cui firmware serve l'API WebSocket per il telefono risponde su `/api/v1/ws`. Il firmware rilasciato non la serve ancora. Inserisci il suo indirizzo come URL, per esempio `ws://192.168.1.50` oppure `wss://meshtastic.local:9443`. Il percorso predefinito è `/api/v1/ws`, e la porta va nell'URL, quindi il campo porta non viene usato. I nodi usano un certificato autofirmato che l'app non riconosce come attendibile, quindi su Android e desktop collegati con `ws://`.

Se il nodo non ha nulla su `/api/v1/ws`, l'app dice che il suo firmware non supporta ancora le connessioni WebSocket e di aggiornare il firmware o di collegarsi tramite TCP. Se rifiuta la connessione per un altro motivo, oppure l'indirizzo ha un percorso diverso, l'app dice di controllare che il percorso sia `/api/v1/ws` e che il firmware del nodo abbia l'API WebSocket. L'app rifiuta un indirizzo WebSocket sulla porta `4403`, cioè l'API TCP del nodo, e uno il cui schema non corrisponde alla porta: `ws://` su `443` o `9443`, le porte su cui il firmware serve TLS. Gli indirizzi che differiscono solo per le maiuscole/minuscole dello schema o dell'host, oppure per una porta predefinita (`80` per `ws://`, `443` per `wss://`) sono lo stesso dispositivo.

La scoperta di rete usa mDNS, che funziona solo quando telefono e nodo sono sulla stessa sottorete. Se il telefono non è affatto sul Wi-Fi, l'app avverte che una ricerca in rete potrebbe non trovare nulla. Su Android 17 e successivi, l'app ha bisogno del **permesso Rete locale** per raggiungere un nodo sul tuo Wi-Fi, non solo per trovarlo, quindi digitare l'indirizzo a mano non aggira un permesso negato. Concedilo dalla scheda nel pannello Rete, oppure dalla sezione **Permessi** di **Impostazioni**. Un nodo con indirizzo pubblico, oppure raggiunto tramite VPN, non richiede il permesso.

### Quando usare TCP

- Il nodo è sulla stessa rete locale
- Test con un nodo simulato
- Ambienti in cui il Bluetooth ha problemi di interferenze

### Configurazione Wi-Fi per mPWRD-OS

**Impostazioni → Configurazione Wi-Fi per mPWRD-OS** è uno strumento separato e più ristretto. Invia le credenziali Wi-Fi via Bluetooth solo ai dispositivi **mPWRD-OS**, usando il loro protocollo. Non configura il Wi-Fi su un normale nodo della mesh. È disponibile su Android, desktop e web.

1. Apri la schermata e attendi mentre l'app cerca via Bluetooth, poi tocca il tuo dispositivo nell'elenco. Ogni riga mostra il nome del dispositivo e la sua potenza del segnale, e il suo indirizzo Bluetooth dove la piattaforma lo riporta (Android, e desktop su Linux). Su macOS, iOS e nel browser la piattaforma nasconde l'indirizzo, quindi scegli per nome. Tocca **Cerca di nuovo** se il dispositivo non è nell'elenco. Nel browser, **Scegli dispositivo** apre l'elenco del browser.
2. Un link che indica un dispositivo tramite indirizzo mostra prima quell'indirizzo e i pulsanti **Connetti** e **Annulla**. Confronta l'indirizzo con quello sul dispositivo, poi tocca **Connetti**. Dove la piattaforma non riporta gli indirizzi, il link non può essere usato: la schermata lo dice e tu scegli il dispositivo da solo.
3. Tocca **Cerca reti**, poi scegli una rete da **Reti disponibili**, oppure attiva **Rete nascosta** e digita il nome in **Nome rete (SSID)**.
4. Inserisci la **Password** e tocca **Applica**.
Quando il dispositivo si unisce alla rete, la schermata mostra **Dispositivo collegato** con il suo **Indirizzo IP** (**IP non disponibile** quando non l'ha riportato), e una scheda **Completa la configurazione del dispositivo** con l'accesso predefinito e un pulsante **Apri client SSH**. Accedi via SSH per cambiare il nome utente e la password predefiniti.

Se la ricerca riporta **Nessuna rete trovata** o fallisce del tutto, avvicina il telefono al dispositivo e cerca di nuovo. Se compare **Impossibile applicare la configurazione Wi-Fi**, controlla la password e riprova.

## Dopo la prima connessione

Essere collegati non significa poter trasmettere.

Un nodo esce di fabbrica senza regione LoRa impostata, e non trasmette finché non ne imposti una. La prima volta che colleghi un nodo del genere, l'app apre una configurazione guidata, e la scheda **Connetti** mostra una scheda **Imposta la tua regione** che la riapre. La configurazione si apre con una presentazione (**Avanti**, oppure **Non ora** per uscire) e ti guida attraverso quattro scelte prima del riepilogo:

1. **Regione.** Cerca nell'elenco la regione in cui ti trovi. L'app suggerisce quella che corrisponde alla lingua e alle impostazioni regionali; confermala oppure scegline un'altra. **Avanti** resta non disponibile finché non scegli una regione.
2. **Preimpostazione.** La preimpostazione del modem stabilisce portata e velocità della mesh, e tutti sulla mesh usano la stessa. **Salva** scrive insieme regione e preimpostazione. Con firmware precedente alla 2.8 il nodo si riavvia dopo il salvataggio, e la configurazione prosegue quando si riconnette.
3. **Nome.** Inserisci i nomi che gli altri vedono nei loro elenchi di nodi e sulle loro mappe. Con il firmware che lo offre, la pagina ha anche un **Messaggio di stato**. **Salva** scrive i nomi, e **Salta** va avanti senza salvare. Gli operatori radioamatori saltano questa pagina.
4. **Mesh vicine.** Su un nodo con il modulo [Mesh Beacon](discovery#mesh-beacon), attiva **Ascolta i beacon** per ricevere gli inviti delle mesh vicine, poi tocca **Unisciti** o **Aggiungi canale** su una di quelle che hai sentito.

La configurazione scrive solo sul nodo a cui sei collegato, e solo finché quella connessione dura. Se chiudi la configurazione, l'app non la riapre da sola per quel nodo. Una volta impostata la regione, la scheda non viene più mostrata. La schermata **Impostazioni** ha una riga per il tuo nodo che dice **Imposta radio** finché la regione non è impostata, e **Modifica impostazioni radio** dopo.

Una volta impostata la regione, la scheda avvisa anche se il nodo è solo in ricezione: una scheda **La trasmissione è disattivata**, con scritto "Questo dispositivo può ricevere ma non invia nulla via LoRa." Tocca la scheda per aprire la schermata LoRa e riattivare **Trasmissione attivata**. Una regione non impostata impedisce già al nodo di trasmettere, quindi l'app lo segnala per prima e trattiene la scheda di trasmissione finché non imposti una regione.

Queste schede compaiono solo per il nodo a cui sei collegato, quando non è in modalità gestita e le sue impostazioni sono modificabili.

Per maggiori informazioni, vedi [Impostazioni — Radio e utente](settings-radio-user#configurazione-lora).

### Modalità trasparente

Un nodo in modalità trasparente è la radio di un altro programma, come meshtasticd. Passa i frame LoRa grezzi a quel programma e non fa altro, quindi messaggi, posizioni, aggiornamenti dei nodi e amministrazione remota non funzionano dall'app.

Quando ti colleghi a un nodo con la modalità trasparente attiva, l'app mostra un avviso con due scelte:

- **Spegni** disattiva la modalità trasparente e lascia invariate tutte le altre impostazioni LoRa. Questo ferma ogni host che usa il nodo come sua radio. L'app segnala il successo quando il nodo conferma che l'impostazione è spenta. Se il nodo risulta ancora acceso, oppure non risponde, l'avviso lo dice e propone **Riprova**.
- **Lascia acceso** chiude l'avviso. Una scheda **La modalità trasparente è attiva** resta nella scheda **Connessioni** per tutta la connessione; tocca la scheda per riaprire l'avviso. L'avviso ricompare anche la volta successiva che ti colleghi al nodo.

Mentre la modalità trasparente è attiva, la composizione dei messaggi viene sostituita da una riga che dice che l'invio è disattivato, e un reinvio o una reazione vengono rifiutati per lo stesso motivo. Anche una risposta scritta da una notifica di messaggio viene rifiutata, e una notifica spiega perché.

Puoi cambiare l'impostazione anche in **Impostazioni → LoRa**, nella scheda **Avanzate**, per il nodo a cui sei collegato. Spegnerla lì viene confermato allo stesso modo: l'avviso rilegge l'impostazione e riporta il risultato. Accenderla viene confermato anche: il salvataggio termina quando il nodo riporta la modalità trasparente attiva. Il firmware che non supporta la modalità trasparente ignora l'impostazione, e il salvataggio lo dice.

Sostituire i canali da un link o un codice QR, oppure importare un file di configurazione, lascia la modalità trasparente com'è sul nodo.

## Notifiche adattive

Su Android 16 e successivi, **Impostazioni** ha una riga **Notifiche adattive** appena sopra la sezione informazioni (accanto alla gestione delle notifiche dell'app). Mette in barra di stato e nella notifica del servizio una sola cosa che scegli:

- **Stato della mesh:** tutto sul tuo nodo — la connessione, quanti nodi sono online, i messaggi non letti, la batteria, il tempo di attività, il carico del canale e il tempo in aria, il traffico (inviato, ricevuto, errato, duplicati, ritrasmessi), il livello di rumore e il carico dell'hardware: processore (CPU), RAM, memoria flash, PSRAM e potenza del segnale Wi-Fi (tutto ciò che il nodo riporta). La barra di stato mostra i nodi online, per esempio `5/12`.
- **Segui un nodo:** la batteria del nodo scelto, il segnale, il ruolo, il carico del canale e il tempo in aria, il traffico e il carico di processore e memoria (ciò che quel nodo ha inviato per ultimo), quando è stato sentito per l'ultima volta, i suoi salti e la sua distanza dal tuo nodo. La barra di stato mostra la sua batteria, oppure da quanto tempo è stato sentito quando non riporta una batteria. Scegli il nodo da un elenco con prima i preferiti, poi quelli sentiti più di recente, oppure cercalo per nome.

Tocca la riga per avviarne una, passare all'altra o fermarla. Ne gira una sola alla volta, ed è spenta finché non la avvii. Nei dettagli di un nodo, **Segui nelle notifiche adattive** avvia direttamente il monitoraggio di quel nodo.

Mentre una è in funzione, la riga dice cosa mostra e ha un pulsante **Ferma**, e la notifica del servizio ha un'azione **Ferma notifiche adattive**. Entrambe la terminano e lasciano la radio collegata; la notifica torna al suo consueto stato di connessione e alle statistiche della mesh.

Un collegamento caduto la mantiene in funzione e mostra lo stato della connessione finché il nodo non torna. Disconnettersi, cambiare nodo, oppure eliminare o ignorare il nodo seguito la ferma. Se la riga dice che le notifiche adattive sono disattivate per l'app, Android la mostra come una normale notifica finché non le consenti nelle impostazioni di sistema.

## Comportamento della riconnessione

L'app si riconnette all'ultimo nodo selezionato all'avvio. Puoi cambiare trasporto dalla scheda **Connetti** in qualsiasi momento.

Un nodo serve una sola connessione WebSocket alla volta. Quando un'altra app se la prende ("Un'altra app ha preso la connessione WebSocket di questa radio"), oppure il nodo la chiude per un messaggio troppo grande, l'app non si riconnette da sola, nemmeno quando la rete torna. Collegati di nuovo dalla scheda **Connetti** per riprenderla.

Per disconnetterti, tocca il pulsante di disconnessione nella scheda **Connetti**:

![Disconnessione dal nodo](../../assets/screenshots/connections_disconnect.png)

## Riquadro delle Impostazioni rapide

Su Android puoi aggiungere un riquadro **MT_SW_APP** alle Impostazioni rapide: scorri in basso il pannello delle notifiche, tocca il pulsante di modifica (la matita) e trascina il riquadro al suo posto.

- **Collegato** - il riquadro è acceso e mostra il nome breve del tuo nodo. Toccalo per disconnetterti, come il pulsante di disconnessione nella scheda **Connetti**.
- **Connessione in corso** - il riquadro è acceso e dice "Connessione in corso". Toccalo per annullare.
- **Disconnesso** oppure **Dispositivo in sospensione** - il riquadro è spento. Toccalo per riconnetterti al nodo che hai scelto per ultimo.
- **Nessun dispositivo selezionato** - tocca il riquadro per aprire la scheda **Connetti** e scegliere un nodo.

Disconnettersi dimentica il nodo selezionato, quindi dopo una disconnessione il riquadro apre la scheda **Connetti**. Se Android non permette all'app di riconnettersi in background, il riquadro apre invece l'app, e la connessione parte da lì. Con il telefono bloccato, il riquadro chiede prima di sbloccarlo.

## Connessioni desktop

Su desktop (Linux/macOS/Windows), l'app supporta:
- **Bluetooth (BLE)** — tramite la libreria Kable; funziona su macOS, Linux e Windows
- **USB seriale** — il collegamento cablato principale
- **TCP/IP** — per i nodi collegati alla rete, oppure [WebSocket](#websocket) con un URL `ws://`

Vedi [App desktop](desktop) per i dettagli specifici di ogni piattaforma e le scorciatoie da tastiera.

## Connessioni web

L'app web raggiunge una radio tramite le API Bluetooth e seriali del browser, e via [WebSocket](#websocket) sulla rete, quindi ciò che offre dipende dal browser:

| Trasporto | Funziona in |
|---|---|
| Bluetooth | Chrome, Edge e Opera su Windows, macOS, ChromeOS e Android. Chrome su Linux richiede `chrome://flags/#enable-experimental-web-platform-features`. |
| USB seriale | Chrome, Edge e Opera su computer. |
| Rete | Ogni browser, verso un nodo che serve l'API WebSocket per il telefono. Un browser non può aprire la connessione TCP sulla porta `4403`. |

Il selettore mostra solo i trasporti che questo browser ha, e una scheda dice cosa manca e quali browser lo hanno. Firefox e Safari non hanno né Bluetooth né seriale, quindi offrono solo **Rete**.

- **Bluetooth:** **Cerca dispositivi Bluetooth** apre il selettore di dispositivi del browser. Scegliere un nodo lì è la selezione, e l'app si collega subito. Un nodo che richiede l'abbinamento fa chiedere al sistema il suo PIN, quello sullo schermo del nodo oppure il PIN fisso.
- **USB seriale:** il browser elenca solo le porte che hai permesso a questo sito di usare, quindi un nodo collegato non compare da solo. **Aggiungi dispositivo seriale…** apre il selettore di porte del browser, filtrato sui chip e sulle schede USB seriali usati dai nodi della mesh, e si collega alla porta che scegli. **Mostra tutte le porte seriali…** lo apre senza filtro. Una scheda nota compare con il suo nome, per esempio RAK4631, e le altre porte con il loro chip o ID USB.
- **Rete:** **Aggiungi dispositivo manualmente…** accetta un URL `ws://` o `wss://`, oppure un semplice host. Un semplice host sulla porta `443` o `9443`, le porte su cui il firmware serve TLS, si collega con `wss://`, e sulla porta `80` con `ws://`; su qualsiasi altra porta usa `wss://` quando la pagina stessa è stata aperta via `https://`, e altrimenti `ws://`. Su meshtasticd usa la porta `9443`: il suo `HTTPPort` semplice ascolta solo sul nodo stesso, a meno che non sia impostato `HTTPBindAll`. Nel browser non c'è una ricerca in rete. Un indirizzo `wss://` richiede prima che il certificato del nodo venga accettato: apri `https://` e l'indirizzo e la porta del nodo in una scheda, per esempio `https://192.168.1.50:9443`, e accetta l'avviso. Chrome chiede di consentire l'accesso alla rete locale la prima volta che una pagina aperta via `https://` raggiunge un nodo; alcuni browser bloccano un indirizzo `ws://` da una pagina del genere, quindi lì usa `wss://`. Un browser non dice alla pagina perché un WebSocket è fallito, quindi il messaggio dell'app elenca cosa controllare per l'indirizzo che ha provato.

## Argomenti correlati

- [Primo avvio](onboarding) — configurazione del primo avvio e permessi
- [Impostazioni — Radio e utente](settings-radio-user) — configurazione di Bluetooth, regione e rete
- [Messaggi e canali](messages-and-channels) — invia il tuo primo messaggio una volta collegato il nodo
- [Nodi](nodes) — vedi chi altro c'è nella tua mesh
- [App desktop](desktop) — dettagli di connessione specifici per desktop
- [Dispositivi supportati](https://meshtastic.org/docs/hardware/devices) — elenco completo dei nodi compatibili su meshtastic.org
