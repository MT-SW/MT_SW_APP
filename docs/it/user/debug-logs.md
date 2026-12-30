---
title: Log di debug
parent: Guida utente
nav_order: 22
last_updated: 2026-12-27
description: Visualizza ed esporta i log di debug dell'app dall'interno dell'app, e allega una registrazione a una segnalazione di errore per aiutare a diagnosticare i bug — senza bisogno di adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Log di debug

Quando qualcosa non funziona, i log di debug dell'app sono la cosa più utile da allegare a una segnalazione di errore. MT_SW può raccoglierli **per te, dall'interno dell'app** — non ti servono `adb` né strumenti da desktop per raccoglierli.

Apri il **Pannello di debug** da **Impostazioni → Avanzate → Pannello di debug**.

Se stai inviando una segnalazione, esporta i tuoi log (vedi [Esportazione](#esportazione)) e allega il file `.txt` alla segnalazione: segnala i bug di MT_SW tramite **Impostazioni → Segnala un errore o un'idea** (il nostro Discord, i gruppi e la mesh); solo quando il bug accade anche nell'app originale puoi segnalarlo sul [tracker dei problemi di Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Una registrazione dei log che copre il momento in cui è successo il problema trasforma "non funziona" in qualcosa che uno sviluppatore può davvero rintracciare.

## Le tre schede

Il Pannello di debug ha quattro schede (**Log del dispositivo** è un'aggiunta di MT_SW):

- **Pacchetti** — il traffico della mesh decodificato che il tuo nodo ha inviato e ricevuto (messaggi a livello di protocollo). Utile per diagnosticare il comportamento della mesh e dell'instradamento.
- **Log dell'app** — il log diagnostico dell'app (*logcat* di Android), compresi avvisi, errori e tracce dello stack dell'app stessa. Di solito è ciò che serve a una segnalazione di errore.
- **Log del dispositivo** — log in tempo reale inviati dalla radio stessa (come sulla sua porta seriale), con ricerca, colori per livello ed esportazione. Attiva prima "Log di debug" nelle impostazioni di sicurezza del dispositivo. Via Bluetooth funziona con qualsiasi firmware; via Wi-Fi e USB solo con il firmware MT_SW.
- **Specchio** — una vista in tempo reale dello schermo del nodo collegato con comandi a distanza; vedi [Specchio](#specchio).

Le schede **Pacchetti** e **Log dell'app** hanno ciascuna il proprio pulsante **esporta** e producono un file proprio, così puoi prendere quello che ti serve — o entrambi.

## Visualizzare i pacchetti

La scheda **Pacchetti** elenca ogni pacchetto registrato; tocca un pacchetto per espanderlo, incluso il suo payload decodificato quando presente. Sotto il tipo, una voce mostra come era collegata la radio (**Bluetooth**, **Rete**, **Seriale** o **Modalità demo**) e quando è iniziata quella connessione, e **Riprodotto dalla radio** su un pacchetto che la radio ha ricevuto prima che l'app si connettesse. Le voci registrate da una versione precedente alla 2.8.7 non mostrano queste informazioni.

- **Cerca** — scrivi in **Cerca nei log…** per evidenziare le corrispondenze, e spostati tra di esse con le frecce.
- **Filtri** — aggiungi i tuoi filtri di testo, oppure scegli tra i **Filtri predefiniti**: l'ID del tuo nodo, l'indirizzo di trasmissione `!ffffffff`, `decoded`, la data di oggi e ciascun nome di porta. L'interruttore di corrispondenza passa tra "corrisponde a uno qualsiasi dei filtri" e "corrisponde a tutti".
- **Impostazioni** — l'icona a ingranaggio mostra **Registro pacchetti**: da un'ora a un anno, **Conserva per sempre** o **Non memorizzare**, che, dopo la conferma, elimina i pacchetti memorizzati di tutte le radio e non ne salva di nuovi. Scegliere di nuovo un periodo riattiva il registro. Grafici dei nodi, tracciati di posizione e traceroute sono costruiti da questo registro.
- **Cancella registri** — l'icona di eliminazione rimuove, dopo la conferma, i pacchetti memorizzati di tutte le radio. I nuovi pacchetti continuano a essere salvati.

Nelle app Android e desktop, ogni radio ha il proprio registro pacchetti. **Cancella registri** e **Non memorizzare** li svuotano tutti. Un periodo più breve si applica subito alla radio in uso, e al registro di un'altra radio entro circa un'ora dal passaggio a essa.

## Visualizzare i log dell'app

La scheda **Log dell'app** mostra le righe di log più recenti di **questa sola app** — mai di altre app del tuo telefono.

- **Cerca** — scrivi nella casella di ricerca per filtrare le righe corrispondenti.
- **Filtro per livello** — i chip **V / D / I / W / E** attivano o disattivano le righe Verbose, Debug, Info, Warn ed Error. Tocca un livello per nasconderlo; tocca di nuovo per rimetterlo. Le righe Fatal sono sempre mostrate.
- **Aggiorna** — l'icona di aggiornamento rilegge gli ultimi log.

Le righe di errore e di avviso sono colorate così i problemi risaltano.

## Specchio

La scheda **Specchio** mostra lo schermo del nodo collegato. Riporta **Non collegato a un dispositivo.** senza connessione, e **Lo specchio dello schermo richiede un firmware più recente** quando il nodo non segnala un display; in quel caso la croce direzionale invia comunque i tasti.

- **Specchio disattivato / In specchio** — l'interruttore trasmette lo schermo in continuo, e **Aggiorna** recupera un singolo fotogramma. Su un display e-ink preferisci **Aggiorna**, perché lo schermo si aggiorna lentamente.
- **Croce direzionale** — i tasti freccia, **OK** e **Indietro** premono i pulsanti del nodo.
- **Tastiera** — il chip **Tastiera** cattura i tasti: le frecce navigano, Invio è OK, Esc è indietro, e il testo digitato arriva al nodo. Su un nodo senza pannello tattile, toccare lo schermo specchiato attiva o disattiva anche la tastiera. Su un nodo con touch, un tocco o un tocco prolungato sull'immagine invia un tocco, e uno scorrimento invia una direzione.

Lo specchio si ferma quando lasci la scheda, e i comandi sono disattivati su un nodo gestito.

Lo specchio richiede un firmware più recente della 2.8.2 su un nodo che esegue BaseUI. I nodi InkHUD non possono essere specchiati, e i nodi Meshtastic UI (MUI) solo con un firmware compilato con lo specchio MUI, che nessuna versione attiva, e solo su schede che possono eseguire anche BaseUI. Un nodo MUI trasmette a una sola connessione alla volta, quindi una seconda app non riceve immagini finché la prima non si ferma.

## Esportazione

Tocca l'icona **scarica** per salvare i log attuali in un file. L'app mostra prima un avviso su cosa contiene il file — confermalo, poi scegli dove salvare il file con il selettore di file di sistema. Il file ha un nome con data e ora (per esempio `meshtastic_logcat_20260701_143312.txt`), così esportazioni ripetute non si sovrascrivono mai. Lo stesso avviso protegge l'esportazione della scheda **Pacchetti**. Dopo l'avviso l'app chiede il formato: testo o JSON (gli stessi dati, senza chiavi e password, in forma strutturata), per i log dei pacchetti, i log del dispositivo e il logcat.

Un registro pacchetti grande impiega un po' a salvarsi. Se un'esportazione di **Pacchetti** si interrompe a metà, il file termina con **Esportazione interrotta in anticipo: mancano le voci più vecchie**. Esporta di nuovo per ottenere l'intero registro.

Allega quel file alla tua segnalazione (vedi sopra dove inviarla).

> 🔒 **Privacy:** Le esportazioni **oscurano** automaticamente le chiavi private, le chiavi di amministrazione, i codici di sessione e le PSK dei canali, e sopprimono i byte grezzi dei pacchetti. Tutto il resto resta — il file può contenere il testo dei tuoi messaggi, posizioni precise e dati dei nodi. Leggilo prima di condividerlo pubblicamente, e condividilo in privato se hai dei dubbi.

## Desktop

L'app desktop non ha un logcat di sistema, quindi la scheda **Log dell'app** mostra invece l'output di log che l'app stessa ha registrato. Ricerca, filtri ed esportazione funzionano allo stesso modo. Le versioni di rilascio registrano le righe Info, Warn ed Error; le righe Verbose e Debug compaiono solo nelle versioni di sviluppo.

## Argomenti correlati

- [Aiuto e documentazione nell'app](help-and-docs) — leggere questa documentazione offline dentro l'app
- [Connessioni](connections) — se il problema è collegarsi al tuo nodo
