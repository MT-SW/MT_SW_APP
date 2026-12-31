---
title: Integrazione TAK
parent: Guida utente
nav_order: 10
last_updated: 2026-11-15
description: Interoperabilità con ATAK e WinTAK — condivisione della posizione CoT, ruoli TAK e configurazione dei plugin.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integrazione TAK

MT_SW si integra con l'ecosistema Team Awareness Kit (TAK), consentendo l'interoperabilità tra i nodi della mesh e le app TAK come ATAK e WinTAK.

## Panoramica

Il modulo TAK permette ai nodi della mesh di:
- Condividere i dati di posizione in formato CoT (Cursor on Target) compatibile con TAK
- Apparire come membri della squadra sulle mappe TAK
- Ricevere messaggi PLI (Position Location Information) di TAK

## Configurazione

### Requisiti

- ATAK (Android Team Awareness Kit), iTAK o WinTAK installato
- Il **Ruolo dispositivo** del nodo (Configurazione dispositivo) impostato su **TAK** o **TAK Tracker**: è questo che fa comparire
  il modulo TAK nella configurazione dei moduli
- Firmware 2.8.0 o successivo sul nodo. Il firmware precedente accetta la scrittura della configurazione TAK ma non la
  memorizza mai, quindi l'app nasconde la voce del modulo TAK sotto questa versione anche quando il ruolo è impostato
  correttamente. Vedi [Aggiornamenti firmware](firmware)

> ⚠️ **Attenzione:** Il **vecchio plugin ATAK** non fa più parte di questo percorso e non può
> funzionare. Si collegava tramite l'API AIDL tra processi, che è stata rimossa nell'app 2.8.0; il servizio mesh
> ora funziona solo all'interno del processo. Non installarlo. L'interoperabilità avviene tramite il server TAK locale
> dell'app e il Mesh to CoT Converter, descritti nelle sezioni seguenti, con ATAK standard sullo stesso telefono o WinTAK sullo stesso computer.

### Configurazione

Vai su **Impostazioni → Configurazione moduli → TAK (ATAK)**. Le impostazioni del modulo sono la tua identità TAK: non c'è un
interruttore separato qui, perché è il **Ruolo dispositivo** nella Configurazione dispositivo ad attivare TAK. Il nodo
trasmette questa identità, che compare sulle mappe TAK.

| Impostazione | Descrizione | Predefinito |
|---------|-------------|---------|
| Ruolo | Il tuo ruolo operativo nella squadra: Membro della squadra, Capo squadra, Quartier generale, Cecchino, Medico, Osservatore avanzato, RTO o K9 | Predefinito (Membro della squadra) |
| Squadra | Il colore della tua squadra sulla mappa TAK, uno dei 14 colori standard TAK, come Blu, Rosso, Ciano o Verde | Predefinito (Ciano) |

Il tuo nominativo TAK non è un'impostazione separata. Il firmware usa il nome lungo del tuo nodo.

I colori delle squadre sono i colori standard TAK, quindi coordinati con la tua squadra TAK per usare assegnazioni di squadra coerenti.

### Server TAK locale

L'app può anche far girare un **server TAK locale**, così ATAK sullo **stesso telefono**, WinTAK sullo stesso computer con l'app desktop, oppure ATAK/iTAK sullo stesso iPhone o iPad possono collegarsi direttamente senza un server TAK remoto. Il server si collega solo a localhost (`127.0.0.1:8089`) e usa TLS con autenticazione reciproca dei certificati (mTLS), quindi non è raggiungibile da altri dispositivi della rete.

Apri **Impostazioni → Avanzate → Server TAK**. Sono impostazioni dell'app salvate su questo telefono, ed è per questo che stanno accanto a **Aggiornamento firmware** e **Pannello di debug** e non nella configurazione del modulo TAK — e per questo non richiedono né un ruolo TAK né il firmware 2.8.0. Su Android 17 e successivi, accendendo il server viene chiesto il permesso di rete locale che serve per aprire il suo socket, con una spiegazione prima se lo avevi rifiutato una volta. Se Android non lo chiede più, l'app spegne di nuovo il server e propone di aprire le impostazioni dell'app:

![Impostazioni del Server TAK locale con interruttore di attivazione e opzione di esportazione](../../assets/screenshots/tak_server_enabled.png)

- **Attiva server TAK locale** — avvia il server mTLS solo in loopback sulla porta **8089** per le connessioni ATAK dallo stesso dispositivo. **Convertitore Mesh in CoT**, **Canale mesh TAK**, **Esporta** e **Rigenera certificati** compaiono solo quando è acceso
- **Stato** — sotto l'interruttore: *Spento*, *Avvio del server TAK*, *In ascolto su 127.0.0.1:8089 — in attesa di ATAK*, il numero delle connessioni dei client locali, *Il server TAK non è in esecuzione*, oppure *Impossibile avviare il server TAK. Spegnilo e riaccendilo per riprovare.* Se un client viene respinto perché il suo certificato non appartiene a questa installazione, sotto lo stato compare un avviso; esporta di nuovo il pacchetto dati e importalo in ATAK
- **Convertitore Mesh in CoT** — disattivato per impostazione predefinita.
  Con il server in esecuzione, crea un contatto CoT per ogni
  nodo presente nel tuo database dei nodi, così i normali nodi della mesh compaiono come contatti sulla mappa di ATAK.
  **È questo che ha sostituito la visibilità dei nodi del vecchio plugin** — senza di esso,
  si vedono solo i nodi con ruolo TAK. Quando il nodo collegato ha un firmware precedente alla 2.8.0
  e l'interruttore è acceso, sotto compare un avviso che dice che solo posizione e messaggi di chat passano ad ATAK
- **Canale mesh TAK** — sceglie su quale canale della mesh viene inviato il traffico TAK in uscita (predefinito: il canale principale, indice 0). Il traffico TAK in arrivo viene accettato da qualsiasi canale. Corrisponde all'impostazione equivalente su iOS e nel vecchio plugin ATAK
- **Esporta pacchetto dati TAK** — genera un pacchetto dati `.zip` che ATAK può importare per collegarsi a questo server. L'icona di condivisione nella barra in alto fa lo stesso. I certificati nel pacchetto sono unici per questa installazione
- **Rigenera certificati** — crea una nuova identità del server e del client dopo la tua conferma. Ogni pacchetto esportato prima smette di funzionare, quindi esportalo di nuovo e reimportalo in ATAK.
## Ruoli TAK

I nodi configurati con ruoli legati a TAK si comportano diversamente dai client standard:

| Ruolo | Descrizione |
|------|-------------|
| **TAK** | Per un nodo abbinato a un dispositivo ATAK. Disattiva molte trasmissioni di routine per dare priorità al flusso di pacchetti CoT. |
| **TAK Tracker** | Trasmette automaticamente il PLI TAK, con l'intervallo impostato nella configurazione della posizione, e disattiva molte trasmissioni di routine. Adatto a balise di posizione senza sorveglianza, come veicoli e attrezzature. |

> 💡 **Suggerimento:** Usa **TAK Tracker** per i dispositivi che devono solo segnalare la posizione (ad esempio un nodo montato su un veicolo). Usa **TAK** per i dispositivi su cui gli utenti partecipano attivamente alle operazioni TAK.

### Formato CoT (Cursor on Target)

I messaggi TAK usano il formato XML Cursor on Target — uno standard militare per condividere dati di consapevolezza situazionale. MT_SW converte i suoi messaggi protobuf interni nel formato CoT quando collega i sistemi TAK, quindi non serve alcuna conversione manuale del formato.

## Formato di trasmissione (V1 / V2)

MT_SW supporta due formati di trasmissione TAK, scelti automaticamente in base al firmware del nodo collegato — nessuna configurazione manuale necessaria:

| Formato | Compatibilità | Funzioni |
|--------|--------------|----------|
| V1 (Legacy) | Firmware 2.7.x e precedenti | Codifica protobuf semplice sulla porta 72. Supporta solo condivisione della posizione (PLI) e chat (GeoChat) — forme, marcatori, percorsi e altri eventi CoT tipizzati vengono scartati |
| V2 (Attuale) | Firmware 2.8.0+ | Codifica compatta compressa con zstd sulla porta 78. Aggiunge forme, marcatori, percorsi, aerei, casevac, emergenze e tipi di attività CoT a tutto ciò che supporta la V1 |

Un nodo continua a ritrasmettere i pacchetti V1 legacy dei nodi più vecchi anche mentre esegue lui stesso la V2, così le mesh con firmware misti continuano a funzionare.

## Uso con ATAK

Una volta configurato:
- i nodi della mesh compaiono come marcatori sulla mappa di ATAK con etichette del nominativo
- i messaggi di chat possono passare tra la rete mesh e quella TAK
- gli aggiornamenti di posizione fluiscono in entrambe le direzioni tra MT_SW e TAK
- i nodi TAK Tracker trasmettono automaticamente il PLI — le loro posizioni compaiono sulle mappe di ATAK senza alcuna configurazione lato ATAK
- Su Android, i percorsi ricevuti dalla mesh vengono anche salvati come pacchetto dati (`.zip`) in **Download**; importalo in ATAK per aggiungere il percorso. Un percorso che il mittente ha dovuto accorciare viene salvato con «(incomplete)» nel nome, mentre un percorso con un punto fuori dalle coordinate valide o con più di 64 punti non viene salvato. Un aggiornamento dello stesso percorso sovrascrive il suo file invece di creare una copia. Dopo la reinstallazione dell'app, il primo aggiornamento di un percorso salva una copia con nome diverso, e quelli successivi la sovrascrivono. Su Android 9 e precedenti il file va invece nella cartella dell'app sotto `Android/data`. L'app desktop non salva i file dei percorsi

> ℹ️ **Nota:** L'integrazione TAK richiede ruoli specifici dei nodi. I nodi client standard non partecipano automaticamente alle operazioni TAK — anche se con il **Convertitore Mesh in CoT** attivo compaiono comunque sulla mappa di ATAK come contatti.

## Risoluzione dei problemi

| Problema | Causa | Soluzione |
|---------|-------|----------|
| Il nodo non compare sulla mappa di ATAK | Ruolo dispositivo errato, oppure Convertitore Mesh in CoT spento | Imposta il **Ruolo dispositivo** del nodo su TAK o TAK Tracker. Perché i nodi normali (senza ruolo TAK) compaiano, attiva anche il **Convertitore Mesh in CoT** in **Impostazioni → Avanzate → Server TAK** |
| Gli aggiornamenti di posizione sono vecchi | Fix GPS perso o intervallo troppo lungo | Controlla lo stato del GPS; riduci l'intervallo di trasmissione della posizione nella Configurazione posizione |
| ATAK mostra "disconnesso" | Il server TAK locale è spento, oppure ATAK punta altrove | Controlla che **Attiva server TAK locale** sia acceso e che ATAK si colleghi a `127.0.0.1:8089` — se hai dubbi, reimporta il pacchetto dati esportato |
| Forme, marcatori o percorsi non vengono inoltrati | Il nodo mittente usa la V1 legacy (firmware 2.7.x o precedente) | Aggiorna il firmware del nodo mittente alla 2.8.0+ per il formato V2 |
| I dati CoT non fluiscono | Canale non corrispondente | Tutti i nodi TAK devono usare lo stesso canale con la stessa crittografia |

## Considerazioni sulla sicurezza

> 🔒 **Privacy:** I dati TAK condividono la tua posizione e le informazioni sul tuo nominativo. Il modulo TAK
> rispetta la stessa crittografia del canale degli altri messaggi della mesh — in ambienti sensibili,
> usa un canale con una chiave non predefinita.

## Argomenti correlati

- [Impostazioni — Moduli e amministrazione](settings-module-admin) — configurazione del modulo TAK
- [Nodi](nodes) — ruoli TAK e TAK Tracker nell'elenco dei nodi
- [Mappa e waypoint](map-and-waypoints) — posizioni dei nodi sulla mappa
