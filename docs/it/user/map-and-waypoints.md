---
title: Mappa e punti di riferimento
parent: Guida utente
nav_order: 6
last_updated: 2026-12-22
description: Visualizza le posizioni dei nodi sulla mappa, crea e condividi punti di riferimento, gestisci i livelli della mappa, Site Planner e le rilevazioni del segnale, e controlla la condivisione e la privacy della posizione.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Mappa e punti di riferimento

La schermata Mappa mostra le posizioni geografiche dei nodi della tua mesh, insieme ai punti di riferimento condivisi.

Nell'app web la mappa, le mappe dei nodi, i tracciati, la mappa del traceroute e la mappa di scoperta funzionano su MapLibre, e anche [Site Planner](#site-planner) e i [livelli della mappa](#livelli-della-mappa) funzionano lì. I file importati e le stime di copertura durano fino a quando ricarichi o chiudi la scheda del browser, e i file `.kmz` non possono essere importati. Le mappe offline e i download del terreno sono disponibili solo nelle app Android e desktop.

## Vista della mappa

La mappa mostra:
- **Posizioni dei nodi** — indicatori colorati per ogni nodo che comunica la posizione
- **Punti di riferimento** — punti di interesse condivisi
- **La tua posizione** — la tua posizione GPS attuale

### Indicatori dei nodi

Ogni nodo che comunica una posizione è mostrato come un indicatore a **etichetta del nodo** che riporta il nome breve del nodo. L'etichetta ha il colore dell'identità propria del nodo (un colore stabile derivato dal suo numero di nodo) — la stessa etichetta usata nell'elenco dei nodi, così un nodo appare uguale ovunque. Il colore dell'indicatore **non** indica se il nodo è online o offline. Quando la posizione di un nodo si aggiorna in tempo reale, il suo indicatore pulsa brevemente. Toccare un'etichetta apre i dettagli di quel nodo.

### Controlli della mappa

- **Zoom** — pizzica o usa i pulsanti +/-
- **Spostamento** — trascina per esplorare
- **Centra** — tocca il pulsante della posizione per seguire la tua posizione
- **Tocco su un nodo** — tocca un indicatore di nodo per vederne i dettagli

La barra degli strumenti mobile dà accesso rapido alla bussola, ai selettori del tipo di mappa e dei livelli, ai filtri dei nodi, a Site Planner e al tracciamento della posizione. Tocca la bussola per riorientare la mappa con il nord in alto, oppure tocca il pulsante della posizione per seguire la tua posizione attuale. Mentre la mappa ti segue, la bussola attiva o disattiva invece il blocco dell'orientamento, così la mappa ruota con il telefono. Nelle versioni **Google Play** si aggiunge un pulsante di aggiornamento mentre è visibile un livello di rete; nelle versioni **FOSS** e **Desktop**, aggiorna un livello di rete dalla sua riga nel foglio dei livelli.

![Barra degli strumenti mobile della mappa con controlli per bussola, filtro, aggiornamento e posizione](../../assets/screenshots/map_controls_overlay.png)

### Filtrare la mappa

Tocca il pulsante del filtro nella barra degli strumenti mobile per aprire **Filtra mappa**. **Visualizzazione** controlla che cosa viene disegnato: **Solo preferiti**, **Mostra punti di riferimento**, **Mostra cerchi di precisione** e un cursore che nasconde i nodi di cui non si hanno notizie da un po'. **Ruoli dei nodi** è un'etichetta per ogni ruolo del dispositivo, più **Tutti** per mostrarli tutti; un'etichetta selezionata indica che quel ruolo è mostrato. **Nodi** restringe ulteriormente l'insieme con **Nascondi nodi offline**, **Mostra solo nodi diretti**, **Solo firmati**, **Solo cifrati**, **Escludi MQTT**, **Mostra nodi ignorati** e **Includi sconosciuti** — le stesse regole dei [filtri](nodes) dell'elenco dei nodi.

Un punto sul pulsante del filtro indica che almeno un filtro sta nascondendo dei nodi — controllalo prima di concludere che la mesh è silenziosa. Disattivare **Mostra punti di riferimento** nasconde tutti i punti di riferimento, compresi i tuoi. **Mostra nodi ignorati** li aggiunge alla mappa invece di mostrare solo quelli — a differenza di **Mostra solo i nodi ignorati** dell'elenco dei nodi.

## Vista mesh AR

La vista mesh disegna nodi e punti di riferimento sopra la fotocamera del telefono, ciascuno nella direzione e all'altezza in cui si trova, con la sua distanza e l'età della sua posizione. Richiede la fotocamera posteriore e un sensore di orientamento, quindi compare solo sui telefoni Android che hanno entrambi, nelle versioni Google Play e FOSS. Non è disponibile su Desktop. All'apertura chiede prima l'accesso alla fotocamera e poi alla posizione.

Tocca il pulsante della vista mesh (**Apri vista mesh**) tra i pulsanti della mappa, accanto al planner, per vedere l'intera mesh. La vista si apre per prima come **panorama del terreno**: l'orizzonte tutt'intorno visto da dove si trova il tuo nodo (la sua posizione e la sua altezza), con i nodi collocati contro di esso. Cambi il punto di osservazione con il pulsante "Da": il tuo nodo (predefinito), questo telefono, qualsiasi altro nodo con una posizione, oppure una posizione digitata a mano. L'altezza dell'antenna viene calcolata per impostazione predefinita dall'altitudine del nodo ("Dal nodo") e può essere impostata a mano (2, 5, 10, 20, 30 m). I nodi sono disegnati come sulla mappa (un badge colorato con il nome breve) con un contorno **verde** quando si trovano sopra la cresta davanti a loro e **rosso** quando una cresta li nasconde. Trascina per ruotare la vista, scegli l'intervallo del terreno (2, 5, 15, 25, 40, 80 o 100 km; carica solo il terreno) e, separatamente, "Nodi fino a" (25, 50, 100, 200, 500 o 1000 km; 100 km per impostazione predefinita; i nodi oltre l'intervallo del terreno vengono comunque disegnati e nascosti solo dalle colline dentro il terreno caricato), e tocca un nodo per aprirne i dettagli. "Opzioni" imposta l'altezza delle antenne dei nodi mostrati, il fattore dell'orizzonte radio (4/3, oppure 1 per un calcolo puramente geometrico), il campo visivo (60°–360°), e mostrare solo i nodi in vista e i nomi. In "Opzioni" puoi anche attivare **Edifici** (disattivato per impostazione predefinita): l'orizzonte viene alzato dagli edifici di OpenStreetMap. Li scarichi una volta ("Scarica edifici", intorno alla radio collegata: ogni edificio entro 15 km, solo quelli alti — otto piani o 20 m e oltre — a 25, 50 o 100 km) e vengono letti dal dispositivo, quindi aprire il panorama resta rapido; "Elimina edifici salvati" li rimuove. È solo geometria: un nodo in vista può comunque essere fuori portata radio, cosa che decide il profilo del collegamento nel planner. Il terreno proviene dalla stessa fonte del planner (serve internet) e il metodo dalla vista Orizzonte di MeshRF (GPL-3.0). L'icona della fotocamera in alto passa alla vista fotocamera descritta sotto, e dalla fotocamera si torna al panorama. Un tracciato o un traceroute si apre direttamente nella vista fotocamera. La vista è filtrata dalle stesse impostazioni di **Filtra mappa** della mappa. Il menu al tocco prolungato dell'elenco dei nodi, la pagina dei dettagli di un nodo, il suo foglio della bussola, il suo registro delle posizioni e una mappa del traceroute aprono anch'essi la vista. Aperta da un nodo, mostra solo quel nodo, più il tracciato o il percorso da cui arrivavi. Il panorama ruota con il telefono (pulsante **Bussola**; toccare la vista disattiva la bussola così puoi guardare intorno a mano). Il pulsante **Sposta** mostra la stessa mappa di quella principale (sfondo, zoom, nodi come badge colorati) con una croce al centro: spostala e lascia andare, e il panorama viene ridisegnato dal nuovo punto, ovunque nell'area (**Torna al mio nodo** ripristina il punto predefinito). L'interruttore **Solo preferiti** in "Opzioni" mostra solo i nodi preferiti. I nodi che non comunicano una posizione esatta ricevono **cerchi di precisione**: un cerchio a terra sulla mappa di spostamento, un ovale della dimensione dell'incertezza nel panorama; disattivali in "Opzioni". Il raggio, le altezze delle antenne, il fattore dell'orizzonte radio e l'intervallo dei nodi vengono ricordati. La vista usa gli stessi colori del resto dell'app. In "Opzioni" ci sono anche **Terreno offline**: il pulsante "Salva terreno" salva sul dispositivo il terreno attorno al punto da cui guardi, per ogni intervallo fino a quello scelto in "Quanto terreno salvare" (2, 5, 15, 25, 40, 80 o 100 km; 100 km per impostazione predefinita) (occupa da circa dieci a qualche decina di MB, e la dimensione viene mostrata). Il terreno salvato funziona senza internet e sia il panorama sia il planner dei collegamenti lo usano; "Elimina terreno salvato" lo rimuove. L'aspetto del terreno (creste levigate, foschia nelle valli, testura di roccia, foreste, luce calda di sole basso) dipende dall'impostazione **Qualità panorama** in "Altre opzioni": _Automatica_ (predefinita: parte dalla migliore e scala da sola quando l'immagine scatta), _Migliore_, _Molto buona_ o _Buona_ (leggera). Una scelta manuale disattiva la modalità automatica. Le creste hanno una sfumatura di vetro con un contorno chiaro; la texture di roccia e foresta (grana e foresta scura sui pendii) si attiva separatamente con l'impostazione **Texture di roccia e foresta** (disattivata per impostazione predefinita).

- **Tocca** un nodo per aprire la sua pagina dei dettagli, oppure un punto di riferimento per aprirne le informazioni.
- **Tieni premuto** un nodo o un punto di riferimento per trovarlo. La vista indica di quanto girare e inclinare, il telefono emette un ticchettio man mano che ti avvicini, e pulsa una volta quando sei sul bersaglio.
- Un nodo la cui incertezza di posizione copre la tua posizione non ha una direzione significativa, quindi finisce sul radar in basso. Punta il telefono verso il basso per ingrandire il radar.
- I geofence dei punti di riferimento sono delineati, e la vista ti avvisa quando sei dentro uno di essi.
- Le sessioni di [rilevazione del segnale](#rilevazione-del-segnale) visibili sulla mappa vengono dipinte a terra intorno a te, con gli stessi colori, fino a circa 300 m. Mentre una rilevazione registra, la vista lo indica con il suo conteggio delle letture, così puoi percorrere un tragitto e vedere la copertura riempirsi.

Quando la posizione del telefono non ha altitudine, i bersagli si trovano alla tua stessa altezza e la vista indica che l'elevazione è approssimativa. Senza accesso alla fotocamera, o quando il telefono è troppo caldo, la vista continua a funzionare come bussola.

## Punti di riferimento

I punti di riferimento sono punti di interesse condivisi, visibili a tutti nella tua mesh.

### Creare un punto di riferimento

Il tuo nodo deve essere connesso — la mappa ignora il tocco prolungato mentre non lo è, perché salvare un punto di riferimento significa trasmetterlo.

1. Tieni premuto sulla mappa nella posizione desiderata.
2. Inserisci un nome e una descrizione facoltativa.
3. Scegli un'icona/emoji per il punto di riferimento.
4. Tocca **Invia** per condividerlo con la mesh.

I punti di riferimento vengono sempre trasmessi a tutta la mesh sul canale primario. A differenza di un messaggio, un punto di riferimento non può essere indirizzato a un solo canale né inviato come messaggio diretto.

### Proprietà del punto di riferimento

| Proprietà | Descrizione |
|----------|-------------|
| Nome | Identificativo breve (massimo 29 caratteri) |
| Descrizione | Descrizione lunga facoltativa |
| Icona | Emoji di marcatore visibile sulla mappa |
| Bloccato | Se bloccato, solo chi l'ha creato può modificarlo o eliminarlo |
| Scadenza | Data e ora facoltative di rimozione automatica |
| Geofence | Area facoltativa di allerta per entrata/uscita — vedi [Geofence dei punti di riferimento](#geofence-dei-punti-di-riferimento) |

### Scadenza dei punti di riferimento

Un punto di riferimento resta finché non viene eliminato, a meno che tu non attivi **Scade** nell'editor dei punti di riferimento. L'interruttore imposta la scadenza a otto ore da adesso; cambiala con i selettori **Data** e **Ora**. Quando quel momento passa, il punto di riferimento viene rimosso, il che è adatto a segnaposto temporanei come punti di raduno, pericoli o luoghi di incontro.

I punti di riferimento scaduti vengono nascosti automaticamente dalla mappa, così non ingombrano la schermata. Il conto alla rovescia della scadenza si basa sull'ora assoluta che hai scelto, non su una durata calcolata dal momento in cui il punto di riferimento è stato creato o ricevuto.

### Geofence dei punti di riferimento

Qualsiasi punto di riferimento può anche definire un **geofence** — un'area di allerta — così tu o altri ricevete una notifica quando un nodo entra o esce da essa:

1. Imposta un **raggio del geofence** dalle etichette predefinite (oppure **Disattivato** per spegnerlo), oppure tocca **Imposta area sulla mappa** e poi la mappa nel punto in cui deve arrivare il cerchio attorno allo spillo (un raggio personalizzato).
2. Una volta impostata una regione, attiva **Notifica all'entrata** e/o **Notifica all'uscita**.
3. Facoltativo: attiva **Solo preferiti** per limitare gli avvisi ai nodi preferiti.

Poiché i punti di riferimento (e i loro geofence) vengono trasmessi a tutta la mesh, per impostazione predefinita viene avvisato solo il **creatore**. Se qualcun altro ti condivide un punto di riferimento con geofence, la sua vista dei dettagli offre una scelta **Avvisami degli attraversamenti** per ricevere anche tu gli avvisi di entrata/uscita.

### Gestire i punti di riferimento

- Tocca un punto di riferimento per vederne il nome, la descrizione e il raggio del geofence. Nelle versioni **Google Play** il primo tocco apre il fumetto informativo del marcatore — tocca il fumetto per aprire il punto di riferimento stesso
- I **punti di riferimento bloccati** possono essere modificati sulla mesh solo dal nodo che li ha bloccati
- I punti di riferimento non bloccati possono essere modificati da qualsiasi membro della mesh mentre è connesso a un nodo — salvare ritrasmette il punto di riferimento
- Confermare un'eliminazione rimuove la tua copia. Per rimuoverlo anche dalla mappa di tutti gli altri, seleziona **Elimina per tutti** nella finestra di eliminazione; quella casella compare solo per un punto di riferimento che puoi modificare (non bloccato, o bloccato da te) e solo mentre sei connesso

## Livelli della mappa

Tocca l'icona dei livelli sulla mappa per aprire **Gestisci livelli della mappa**. Importa le tue sovrapposizioni in formato `.kml`, `.kmz` o GeoJSON, inclusi i sovrapposti a terra KMZ (immagini georeferenziate, come riquadri topografici o aerei esportati), che vengono applicati ai loro limiti dichiarati. Aggiungine uno scegliendo un file con **Aggiungi livello**, aprendo un file con MT_SW, oppure condividendolo nell'app da un'altra app. Un file aperto o condiviso in questo modo viene rifiutato se supera 50 MB (10 MB per GeoJSON). **Aggiungi livello di rete** invece richiede un nome e un URL `https://` che punta a un file KML o GeoJSON (`http://` funziona anche su Desktop, ma su Android solo per `localhost`); quel livello ha poi il proprio pulsante di aggiornamento nel foglio. Il foglio scorre come un'unica pagina, così l'elenco dei livelli resta raggiungibile anche con un lungo elenco di regioni scaricate. Nelle versioni **Google Play** il pulsante di aggiornamento della barra riscarica tutti i livelli di rete visibili in una volta sola.

La dimensione di un livello è limitata per proteggere la memoria: un livello GeoJSON oltre 10 MB e un KML o KMZ oltre 50 MB vengono rifiutati all'importazione e non vengono disegnati, e un file `.json` che non è GeoJSON viene rifiutato. Nelle versioni **Google Play**, un livello con più dettagli di quanti la mappa ne possa disegnare non viene disegnato, e un messaggio indica il livello.

I livelli importati sono elencati con un interruttore per mostrare/nascondere ciascuno e un'opzione per rimuoverlo. Ogni livello — importato o sovrapposizione integrata — ha il proprio cursore di opacità mentre è attivo, così una sovrapposizione può essere sbiadita invece di essere solo spenta. Funziona nella versione Google Play, nella versione FOSS e su **Desktop**, che condivide lo stesso archivio dei livelli e lo stesso selettore di file.

### Site Planner

**Site Planner** stima la copertura RF di un trasmettitore e la disegna sulla mappa come sovrapposizione colorata. Aprilo dal pulsante Site Planner nella barra degli strumenti della mappa, oppure dalla pagina dei dettagli di un nodo con **Stima copertura** (mostrato solo per i nodi con una posizione nota). Il modulo ha quattro sezioni:

- **Sito / Trasmettitore**: nome, latitudine e longitudine, **Potenza TX (W)**, **Frequenza (MHz)**, **Altezza antenna (m)** e **Guadagno antenna (dBi)**. Etichette come **Usa posizione del nodo attuale** e **Usa centro mappa** riempiono le coordinate.
- **Ricevitore**: **Sensibilità del ricevitore (dBm)** e **Altezza del ricevitore (m)**.
- **Opzioni di simulazione**: **Portata massima (km)**, da 1 a 150.
- **Visualizzazione**: **Tavolozza colori**.

Tocca **Stima copertura** per eseguirla. L'app calcola la stima da sola, usando il modello di propagazione ITU-R P.1812 sul terreno Mapterhorn, nelle versioni Google Play, FOSS, Desktop e nell'app web. Il terreno viene scaricato la prima volta che si stima un'area, quindi quel passaggio richiede una connessione di rete; se fallisce, il modulo torna indietro con una nota che invita a controllare la connessione. La stima completata viene aggiunta in **Gestisci livelli della mappa** come livello di stima della copertura, e la mappa si sposta su di essa.

### Rilevazione del segnale

Site Planner prevede la copertura; la **rilevazione del segnale** la misura. Attiva **Registra** in fondo al foglio dei livelli, poi cammina o guida con la tua radio. Ogni pacchetto che la radio sente via LoRa viene registrato con la sua intensità del segnale (RSSI e SNR) e la posizione del telefono in quel momento. La rilevazione si limita ad ascoltare: non invia nulla alla mesh.

![Controlli della rilevazione del segnale che registrano una sessione, con la legenda dei colori, l'interruttore della mappa di calore e due sessioni elencate](../../assets/screenshots/map_signal_survey.png)

Ogni volta che attivi **Registra** inizia una nuova sessione, e disattivarlo la termina. La sessione si disegna sulla mappa mentre registra: quadrati colorati lungo il tuo percorso, ciascuno dei quali rappresenta la lettura più chiara effettuata al loro interno. I quadrati misurano circa 50 m di lato a livello di strada e crescono quando ti allontani con lo zoom, così una rilevazione resta visibile a livello di città.

- I **colori** valutano il miglior SNR del quadrato rispetto alla preimpostazione del modem su cui è stata registrata la sessione, la stessa valutazione usata dal misuratore del segnale: il verde è buono, il giallo discreto, l'arancione scarso e il rosso troppo debole per fidarsene. Vedi [Come funziona il misuratore del segnale](signal-meter).
- **Tocca un quadrato** per il suo SNR e RSSI, quanti valori contiene, quanti nodi sono stati sentiti lì e quando è arrivato l'ultimo. Dal quadrato partono linee verso ciascun nodo sentito lì direttamente, del colore del segnale di quel nodo, così puoi vedere quale nodo copre quale strada. Una linea termina dove il nodo comunica la sua posizione, alla precisione che condivide; un nodo che non condivide alcuna posizione non riceve alcuna linea.
- **Mostra come mappa di calore** sostituisce i quadrati con un bagliore morbido dello stesso colore. Ogni colore brilla dove il percorso è passato attraverso quadrati di quella valutazione, quindi un punto dove sei rimasto a lungo non brilla più di uno che hai solo attraversato in auto. I quadrati non possono essere toccati mentre la mappa di calore è visibile.
- **Nella [vista mesh AR](#vista-mesh-ar)** le sessioni visibili vengono dipinte a terra intorno a te.
- Le **sessioni** sono elencate sotto l'interruttore, dalla più recente. L'occhio mostra o nasconde una sessione sulla mappa, il pulsante di download esporta le sue letture in CSV su un file che scegli, e il cestino la elimina.

La registrazione è disattivata finché non la attivi, e resta attiva finché non la disattivi o l'app si chiude, quindi continua a usare la posizione mentre l'app gira in background. Le letture vengono conservate per ogni radio. Restano sul tuo dispositivo finché non le esporti, e sono incluse in un backup del database. Una lettura viene posizionata dove si trova la radio: dal GPS della radio stessa se il suo ultimo fix ha meno di 15 secondi, altrimenti dal fix del telefono se ha meno di 15 secondi e una precisione di 50 m, oppure se non dichiara alcuna precisione. Una radio con una posizione fissa, o un GPS che segnala che è ferma, viene posizionata in quella posizione. Per una radio collegata tramite rete viene usata la posizione del telefono solo mentre la radio non comunica una posizione propria, perché la radio potrebbe trovarsi altrove. Senza nessuna delle due, non viene registrato nulla: la riga sotto **Registra** spiega che cosa manca, con un pulsante per concedere l'accesso o aprire le impostazioni della posizione. La registrazione è anche in pausa mentre non è collegata alcuna radio e per i primi 15 secondi dopo la connessione. La rilevazione del segnale funziona su Android, iPhone/iPad e desktop. Un computer non ha una posizione propria, quindi usa solo la posizione GPS della radio collegata; finché la radio non ne ha comunicata una, la riga sotto **Registra** indica che è in attesa.

## Condivisione della posizione

### Attivare la condivisione della posizione

Il tuo nodo condivide la sua posizione GPS in base a:
- **Intervallo di trasmissione** — condivide la posizione con un timer fisso
- **Posizione intelligente** — condivide solo dopo che ti sei spostato abbastanza; **Intervallo minimo** imposta la distanza minima di tempo tra due trasmissioni e **Distanza minima** quanto devi spostarti
- **Posizione fissa** — pubblica una latitudine, una longitudine e un'altitudine che inserisci a mano invece della lettura GPS
- **Modalità GPS** — **Attivata**, **Disattivata** o **Non presente** su questo hardware; offerta solo mentre **Posizione fissa** è disattivata

Configura il comportamento della posizione in **Impostazioni → Configurazione dispositivo → Posizione**, e il salvataggio riavvia il nodo. Senza connessione la schermata si apre in sola lettura, con un invito a connettersi prima di cambiare qualcosa. Per l'elenco completo dei campi, vedi [Impostazioni — Radio e utente](settings-radio-user).

### Considerazioni sulla privacy

> 🔒 **Privacy:** i dati di posizione vengono trasmessi a tutti i nodi del tuo canale. Se non vuoi che la tua posizione venga condivisa, imposta **Modalità GPS** su **Disattivata**, oppure usa una **Posizione fissa** da un'altra parte. Per continuare a condividere una posizione senza indicare esattamente dove ti trovi, modifica il canale in **Impostazioni → Canali**, disattiva **Posizione precisa** e imposta il cursore sotto di essa — il canale pubblicherà allora un'area approssimativa, mostrata come ± una distanza, invece di un punto esatto. Un canale non cifrato in modo sicuro (una chiave di un byte, la chiave predefinita, oppure nessuna chiave sul canale primario o su un canale secondario il cui primario è una di queste) non può trasportare la posizione precisa: l'interruttore è disattivato con la scritta "Non disponibile su un canale non cifrato in modo sicuro", e il cursore si ferma a 15 bit.

## Fonti della mappa

Ogni versione offre un selettore del tipo di mappa dalla barra degli strumenti. Le versioni **Google Play** si aprono sui tipi di mappa di Google; le versioni **FOSS** e **Desktop** si aprono sugli stili vettoriali di MapLibre. Più in basso nel selettore del tipo di mappa, tutte e tre offrono gli stessi tipi di mappa raster:

| Tipo di mappa | Note |
| --- | --- |
| Normale / Satellite / Terreno / Ibrida | Solo Google Play — i tipi di mappa di Google |
| Liberty | Predefinita su FOSS e Desktop. Mappa stradale vettoriale |
| Positron | Solo FOSS e Desktop. Mappa vettoriale a basso contrasto; mantiene leggibili gli indicatori dei nodi |
| Dark | Solo FOSS e Desktop. Mappa vettoriale adatta ai temi scuri |
| OpenStreetMap | Tessere stradali raster classiche |
| OpenTopoMap | Raster topografico |
| USGS Topo / USGS Imagery | Solo copertura USA |
| Esri Topo / Esri Imagery | Immagini topografiche e satellitari |

Le sovrapposizioni possono essere attivate sopra qualsiasi tipo di mappa, dal foglio dei livelli:

- **Radar meteo** — riflettività NOAA NEXRAD (copertura USA)
- **Ombreggiatura** — rilievo del terreno da una fonte di tessere online, solo su **FOSS** e **Desktop**; Google Play disegna l'ombreggiatura dal terreno offline scaricato; utile per capire perché un collegamento non funziona, dato che la portata LoRa è limitata dal terreno

### Aggiungere una tua fonte di tessere

Qualsiasi endpoint di tessere XYZ può essere aggiunto come tipo di mappa, su ogni versione e su desktop. Apri **Gestisci fonti di tessere personalizzate** in fondo al selettore del tipo di mappa e incolla un modello di URL usando `{z}`, `{x}` e `{y}` — più `{s}` se il fornitore usa sottodomini a rotazione. Ad esempio, un servizio cartografico nazionale:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Su **Android** il modello deve usare `https://`; il semplice `http://` funziona solo per `localhost`.

Le tessere vengono salvate nella cache del disco, quindi spostare la mappa non riscarica ciò che avevi appena visto.

Su **Android**, la stessa schermata importa anche un archivio `.mbtiles` locale per un uso completamente offline.

Nelle versioni **FOSS**, seleziona prima un tipo di mappa vettoriale — Liberty, Positron o Dark — perché un download è definito su uno stile vettoriale e **Avvia download** resta disattivato su uno raster. Inquadra l'area che ti interessa sullo schermo, poi tocca **Avvia download** nella sezione **Gestione cache** del foglio dei livelli: crea un pacchetto in pausa che copre lo zoom attuale più due livelli più in profondità. Premi play sulla riga del pacchetto per scaricarlo. Mentre si apre il database offline, la sezione mostra una barra di avanzamento. Se non può essere aperto, la sezione dice **Le mappe offline non sono disponibili su questo dispositivo** e **Avvia download** resta disattivato. Se l'area non può essere salvata, la sezione dice **Impossibile salvare quest'area per l'uso offline**.

Su **Google Play**, la sezione **Gestore offline** del foglio dei livelli scarica invece le sue regioni offline — acque, strade e confini amministrativi estratti dal set di dati pubblico della mappa base Protomaps, disegnati direttamente come forme sulla mappa anziché come tessere raster. Inquadra l'area che ti interessa, tocca **Avvia download** e, una volta terminato, attiva **Mostra sulla mappa** per disegnarla. L'interruttore è disattivato per impostazione predefinita, così un download non copre mai la mappa attiva senza che tu lo chieda. Senza rete, indica anche i luoghi e gli specchi d'acqua visibili. **Desktop** non ha download di mappe base offline, anche se il terreno offline descritto di seguito funziona anche lì.

### Terreno offline

Ombreggiatura e curve di livello possono essere scaricate anche per l'uso offline, così un'area scaricata mostra comunque perché un collegamento fallisce quando non c'è rete. I dati del terreno provengono da Mapterhorn e sono citati sulla mappa. Su **Google Play**, ogni regione scaricata nell'elenco del **Gestore offline** ha un pulsante **Scarica terreno**. Il terreno si associa a quella regione e condivide il suo limite di archiviazione, e un'area troppo grande per il terreno ti chiede di ingrandire o di scegliere una regione più piccola. Una volta scaricato il terreno, il pulsante lascia il posto agli interruttori **Ombreggiatura** e **Curve di livello**, entrambi disattivati finché non li attivi. L'ombreggiatura si disegna a piena intensità fino a un livello di zoom oltre il terreno più dettagliato scaricato per quel punto, scende a metà intensità a due livelli oltre e sparisce a tre. Le curve di livello continuano a disegnarsi.
Su **Google Play**, attivando **Ombreggiatura** viene offerta anche **Ombreggia valli**, disattivata per impostazione predefinita, che scurisce valli e gole in base a quanto poco cielo vedono, indipendentemente dalla direzione in cui sono rivolte rispetto alla luce. Nelle versioni **FOSS** e **Desktop**, il foglio dei livelli ha una sezione **Terreno offline** tutta sua: inquadra l'area, tocca **Avvia download**, e da quel momento l'ombreggiatura e le curve di livello si disegnano automaticamente, ogni volta che l'area scaricata è in vista.

### Andare offline

Una pillola con la scritta **Offline — mostra i dati della mappa in cache** compare sopra la mappa ogni volta che il dispositivo non ha una connessione di rete. Nelle versioni **Google Play**, se hai importato un archivio `.mbtiles` locale, la mappa passa automaticamente a quello nel momento in cui la rete cade — nessun interruttore da ricordare — e torna indietro quando sei di nuovo connesso, purché nel frattempo tu non abbia scelto un altro tipo di mappa. Nelle versioni **FOSS**, un'area offline scaricata continua a essere disegnata da sola; la pillola è solo informativa. **Desktop** scarica il terreno offline ma nessun pacchetto di mappe base, quindi anche lì la pillola è solo informativa.

## Argomenti correlati

- [Nodi](nodes) — visualizza e filtra l'elenco dei nodi
- [Metriche dei nodi](node-metrics) — qualità del segnale e cronologia della posizione dei singoli nodi
- [Scoperta della mesh locale](discovery) — traceroute e informazioni sui vicini per capire la topologia della mesh
- [Unità e localizzazione](units-and-locale) — formati di visualizzazione di distanze e coordinate

## Livello di propagazione

Le impostazioni dei livelli della mappa hanno una sezione **Propagazione (previsioni meteo)**: un livello colorato mostra dove il meteo estende la portata della tua banda radio. Ha una scelta del tipo, un cursore di trasparenza, un cursore delle ore (una previsione di 24 ore) e l'aggiornamento automatico. Descrizione: [Funzioni di MT_SW](mt-sw-features). Dati: Open-Meteo.com (CC BY 4.0). La previsione viene scaricata per **aree**: puoi aggiungerne più d'una (fino a 8), più piccole, più grandi, più o meno dettagliate (**Aggiungi area per questa vista**, con una scelta del dettaglio: normale, dettagliato, molto dettagliato). Le aree possono sovrapporsi; dove succede, quella con la griglia più fine viene disegnata sopra. Ogni area può avere un nome (un campo nome quando la aggiungi; quelle senza nome sono "Area 1, 2…"), e con più aree i loro contorni vengono disegnati sulla mappa. Ogni area si rimuove separatamente con il pulsante del cestino, e **Aggiorna tutte le aree** le scarica tutte in una volta, ciascuna entro i propri limiti. Le aree vengono salvate sul dispositivo; l'aggiornamento automatico le aggiorna tutte insieme quando la previsione più vecchia ha qualche ora.
