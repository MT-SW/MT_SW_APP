---
title: App desktop
parent: Guida utente
nav_order: 14
last_updated: 2026-12-27
description: Installa e usa l'app desktop MT_SW su Linux, macOS e Windows: connessioni, parità di funzioni e scorciatoie da tastiera.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# App desktop

Questa pagina spiega come installare l'app desktop MT_SW, collegare un nodo e in cosa differisce da Android. L'app desktop condivide il suo codice di base con Android tramite Kotlin Multiplatform, quindi la maggior parte delle funzioni funziona allo stesso modo su Linux, macOS e Windows.

## Installazione

### Linux

- Scarica il pacchetto `.deb`, `.rpm` o `.AppImage` dalla [pagina delle versioni](https://github.com/meshtastic/Meshtastic-Android/releases). Ognuno è disponibile nella versione x86_64 e in quella arm64 (aarch64).
- Il `.deb` consiglia il pacchetto `fonts-noto-color-emoji`. Le emoji vengono disegnate con i font del sistema, quindi su un desktop minimale senza un font emoji a colori, come Raspberry Pi OS, installalo o le emoji appariranno come quadratini. Consiglia anche `libnotify4`, necessario per le notifiche desktop. `.rpm` e `.AppImage` non includono questi consigli.
- Oppure installa da Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Oppure compila dal codice sorgente con `./kotlin run -m desktopApp`

### macOS

- Scarica il pacchetto `.dmg` dalla [pagina delle versioni](https://github.com/meshtastic/Meshtastic-Android/releases). È compilato solo per Apple silicon.
- Oppure compila dal codice sorgente

### Windows

- Scarica l'installer `.msi` o `.exe` dalla [pagina delle versioni](https://github.com/meshtastic/Meshtastic-Android/releases). Entrambi sono versioni x64.
- Oppure compila dal codice sorgente

## Collegare il nodo

Tutti e tre i trasporti si trovano nella scheda **Connetti**, come su Android. Scegline uno con il selettore del trasporto. Per la spiegazione completa vedi [Connessioni](connections).

### USB seriale (principale)

Il metodo di connessione più affidabile su desktop:

Collega il nodo via USB, seleziona **USB** nel selettore del trasporto e fai clic sulla porta seriale del nodo nell'elenco. L'elenco si aggiorna da solo quando le porte compaiono e scompaiono.

### TCP/IP

Per i nodi collegati alla rete, seleziona **Rete** nel selettore del trasporto, poi:

1. Attiva **Cerca dispositivi di rete** e fai clic su un nodo trovato dalla ricerca, oppure
2. Fai clic su **Aggiungi dispositivo manualmente…** e inserisci l'indirizzo IP o il nome host del nodo e la porta (predefinita: `4403`).

### Bluetooth (BLE)

Il Bluetooth Low Energy è supportato su desktop tramite la libreria [Kable](https://github.com/JuulLabs/kable):

1. Assicurati che il sistema abbia un adattatore Bluetooth e seleziona **Bluetooth** nel selettore del trasporto.
2. Fai clic su **Cerca dispositivi Bluetooth**, poi seleziona il tuo nodo dall'elenco.

## Parità di funzioni

| Funzione | Android | Desktop | Note |
|---------|---------|---------|-------|
| Messaggi | ✓ | ✓ | Piena parità |
| Elenco nodi | ✓ | ✓ | Piena parità |
| Mappa | ✓ | ✓ | Mappa MapLibre interattiva, con selettori di mappa di base e di livelli e sorgenti di tile personalizzate. Il terreno offline (ombreggiatura e curve di livello) può essere scaricato; i pacchetti offline di mappa di base e gli archivi `.mbtiles` locali no |
| Livelli di mappa (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | Stesso archivio e stesso foglio di Android; i file importati si disegnano sulla mappa desktop |
| Pianificatore di copertura | ✓ | ✓ | Calcola la stima di copertura nell'app e la aggiunge alla mappa come livello, come su Android |
| Impostazioni | ✓ | ✓ | Piena parità |
| Bluetooth (BLE) | ✓ | ✓ | Tramite Kable su desktop |
| Aggiornamento firmware | ✓ | ✓ | L'aggiornamento in app via USB, BLE e Wi-Fi (ESP32) funziona come su Android. Il flusso di manutenzione USB — cancellazione di fabbrica e aggiornamento del bootloader per nRF52/RP2040 — è solo Android |
| Notifiche | ✓ | ✓ | Notifiche native del sistema operativo |
| Widget | ✓ | ✗ | Solo Android |
| Assistente AI (Chirpy) | ✓* | ✗ | Solo Android, versione Google |
| Funzioni dell'app (AI di sistema) | ✓† | ✗ | Solo Android, versione Google |

*Chirpy AI richiede Android 14 o successivo nelle versioni Google, con hardware supportato.

†Le Funzioni dell'app espongono le azioni dell'app all'AI di sistema di Android nelle versioni Google. Vedi [Funzioni dell'app](app-functions).

## Differenze nell'interfaccia

L'app desktop usa la stessa interfaccia Compose Multiplatform, con adattamenti per schermi più grandi e per l'uso con mouse e tastiera.

### Scorciatoie da tastiera

Le scorciatoie usano **⌘** (Command) su macOS e **Ctrl** su Windows e Linux. (Il tasto Super / Windows non è assegnato.)

| Scorciatoia | Azione |
|----------|--------|
| **⌘/Ctrl+Q** | Chiudi l'app |
| **⌘/Ctrl+,** | Apri Impostazioni |
| **⌘/Ctrl+1** | Passa alla scheda Messaggi |
| **⌘/Ctrl+2** | Passa alla scheda Nodi |
| **⌘/Ctrl+3** | Passa alla scheda Mappa |
| **⌘/Ctrl+4** | Passa alla scheda Connetti |
| **⌘/Ctrl+/** | Apri Info |

### Finestra e area di notifica

- **Ridimensionamento della finestra** — il layout reattivo si adatta alle dimensioni della finestra
- **Area di notifica (system tray)** — chiudere la finestra la riduce nell'area di notifica per far funzionare la mesh in background, purché l'icona possa essere cliccata per riportare in primo piano la finestra. Su Linux serve un ambiente desktop con un'area di notifica StatusNotifierItem. Dove non c'è, chiudere la finestra chiude l'app
- **Menu dell'area di notifica** — fai clic destro sull'icona per **Mostra MT_SW** o **Esci**. Mentre un nodo è collegato, il menu mostra anche il suo nome, i messaggi non letti e il livello della batteria
- **Contatore non letti** — su macOS, l'icona nel Dock mostra quanti messaggi non sono letti
- **Altre finestre** — **Finestra → Apri mappa in una nuova finestra** apre la mappa in una finestra propria, e **Apri in pannello** in cima a una conversazione o ai dettagli di un nodo fa lo stesso per quella schermata
- **Schede fissate** — **Finestra → Fissa scheda** fissa **Telemetria**, **Tracciatore nodi** o **Trace Route** come una piccola finestra sempre in primo piano sulle altre app. I pulsanti in cima alla finestra disattivano **Sempre in primo piano**, abbassano l'opacità fino al 40% e la chiudono
- **Disposizione ricordata** — le finestre e le schede aperte al momento dell'uscita tornano al loro posto al prossimo avvio
- **Sospensione** — il computer resta sveglio durante un aggiornamento del firmware e durante una scansione della rete mesh impostata per tenere sveglio il dispositivo, per tutto il tempo in cui la schermata della scansione resta aperta
- **Uso del mouse** — stati al passaggio del cursore e navigazione desktop standard

### Preferenze delle notifiche

L'app desktop offre interruttori interni per scegliere quali notifiche mostrare. Li trovi nella sezione **Notifiche dell'app** della schermata Impostazioni: **Notifiche di messaggi diretti**, **Notifiche di nuovi nodi**, **Notifiche di batteria scarica**, **Notifiche di reazioni**, **Notifiche di waypoint**, **Controllo nodo (un nodo tace)**, **Notifiche di allarme** (messaggi con la campana), **Avvisi dalla radio** e **Notifiche di aggiornamento**.

Su Windows e macOS le notifiche dei messaggi sono raggruppate, un gruppo per conversazione.

## Browser della documentazione integrata

L'app desktop include un browser della documentazione per consultare la guida senza uscire dall'app.

![Browser della documentazione con indice](../../assets/screenshots/docs-browser_toc.png)

Il browser cerca tra i titoli delle pagine e le parole chiave di tutta la documentazione:

![Ricerca nel browser della documentazione](../../assets/screenshots/docs-browser_search.png)

Le singole pagine della documentazione vengono mostrate con la formattazione completa:

![Una pagina della documentazione](../../assets/screenshots/docs-browser_page.png)

## Compilare dal codice sorgente

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Requisiti:
- Nulla da installare per il JDK: il wrapper `./kotlin` scarica il Kotlin Toolchain e provvede da solo al proprio JDK
- Nessun Android SDK richiesto per le compilazioni solo desktop

## Limiti noti

- I download offline della mappa di base e gli archivi `.mbtiles` locali non sono disponibili su desktop. Il terreno offline sì: vedi [Mappa e waypoint](map-and-waypoints).
- L'importazione di `.kml`/`.kmz`/GeoJSON funziona: vedi
  [Mappa e waypoint](map-and-waypoints#livelli-della-mappa). Anche le sorgenti di tile di rete personalizzate
  funzionano: vedi [Mappa e waypoint](map-and-waypoints#aggiungere-una-tua-fonte-di-tessere)
- Il flusso di manutenzione USB — cancellazione di fabbrica e aggiornamento del bootloader per nRF52/RP2040 — è solo Android,
  e l'app desktop non lo offre. Usa invece il [Web Flasher](https://flasher.meshtastic.org)
- Alcune funzioni specifiche di Android (widget, alcuni canali di notifica) non sono disponibili
- Le prestazioni possono variare su hardware poco potente con Compose Desktop. L'app può usare fino al 90% della RAM della macchina per la sua memoria (il modello dell'assistente e le mappe ne hanno bisogno); la JVM prende solo quello che usa davvero
- Il bonding BLE non è supportato su desktop (l'accoppiamento funziona senza bonding)

## Se l'app non si avvia

Ogni avvio scrive un nuovo `startup.log` nella cartella dati di MT_SW (quella in cui l'app conserva i propri dati). Riporta la versione dell'app, il sistema operativo e i passaggi di avvio raggiunti. Se un errore blocca l'app, un messaggio indica la causa e il file.

Allega `startup.log` alla tua segnalazione nel [tracker dei problemi](https://github.com/MT-SW/MT_SW_APP/issues). Copialo prima di riavviare l'app, perché il prossimo avvio lo sostituisce.

## Argomenti correlati

- [Connessioni](connections) — panoramica dei metodi di connessione
- [Aggiornamenti firmware](firmware) — aggiornamento in app via USB, BLE e Wi-Fi, identico ad Android
- [Mappa e waypoint](map-and-waypoints) — mappe di base, livelli, sorgenti di tile personalizzate e ciò che la mappa desktop non fa
