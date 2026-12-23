---
title: Notifiche
parent: Guida utente
nav_order: 18
last_updated: 2026-12-22
description: A cosa serve ogni notifica di MT_SW, come silenziarne una senza le altre, e cosa puoi fare da una notifica di messaggio o da un orologio.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Notifiche

MT_SW pubblica una notifica quando qualcosa sulla mesh richiede la tua attenzione mentre l'app non è in vista: un messaggio, un nuovo nodo, una batteria scarica o un avviso dal tuo nodo. Ogni tipo è una propria categoria di notifica Android, quindi puoi silenziarne una e lasciare le altre.

## Categorie di notifiche

Per vedere le categorie, tocca **Notifiche app** nella sezione **Informazioni** di **Impostazioni**. Si apre le impostazioni di notifica di Android per MT_SW, dove le categorie sono divise in tre gruppi.

Su iPhone/iPad questa voce si chiama **Notifiche (nelle impostazioni dell'iPhone)** e apre la pagina dell'app nelle Impostazioni dell'iPhone. Contiene le impostazioni di notifica di sistema (suono, banner, badge, schermata di blocco) e gli interruttori per gli eventi che mostrano una notifica: messaggio diretto, nuovi nodi, batteria scarica, reazioni, punti di riferimento e il suono mentre l'app è aperta. Una modifica nelle impostazioni dell'iPhone ha effetto subito, e le modifiche fatte dall'app stessa (per esempio la disattivazione automatica delle notifiche dei nuovi nodi durante un evento) compaiono lì.

| Gruppo | Categoria | Inviata per | Toccandola si apre |
|---|---|---|---|
| Messaggi | Notifiche di messaggi diretti | Un messaggio inviato direttamente a te | La conversazione |
| Messaggi | Notifiche di messaggi sul canale | Un messaggio su uno dei tuoi canali | Il canale |
| Messaggi | Notifiche di reazioni | Una reazione emoji a un messaggio in una delle tue conversazioni | La conversazione |
| Messaggi | Notifiche di punti di riferimento | Un punto di riferimento condiviso sulla mesh, o un attraversamento di un geofence | Il punto di riferimento sulla mappa |
| Messaggi | Notifiche di allerta | Un avviso critico da un nodo | La conversazione |
| Mesh | Notifiche di nuovi nodi | Un nodo sentito per la prima volta | I dettagli del nodo, oppure l'elenco dei nodi quando ce ne sono più di uno nuovo |
| Mesh | Controllo nodo | Un nodo silenzioso per più tempo di quanto impostato per lui nel controllo | I dettagli del nodo |
| Mesh | Notifiche di invito alla mesh | Un invito a unirsi a una mesh vicina | Scoperta della mesh locale |
| Mesh | Notifiche di batteria scarica (nodi preferiti) | La batteria di un nodo preferito in esaurimento | I dettagli del nodo |
| Dispositivo | Notifiche di servizio | La connessione al tuo nodo mentre l'app gira in background | L'app |
| Dispositivo | Notifiche di batteria scarica | La batteria del tuo nodo in esaurimento | I dettagli del nodo |
| Dispositivo | Notifiche della radio | Avvisi dal tuo nodo, come richieste di verifica delle chiavi e avvisi di sicurezza | L'app |
| Dispositivo | Notifiche di aggiornamento e connessione | Un aggiornamento del firmware per il tuo nodo, o un problema nel riconnettersi | Aggiornamento del firmware, oppure Connessioni |

Per impostazione predefinita, messaggi diretti, avvisi e avvisi dal tuo nodo compaiono a schermo, gli inviti alla mesh e la notifica di servizio arrivano senza suono, e le altre emettono un suono. Android mantiene ciò che modifichi su una categoria, e l'app non può ripristinarlo.

Le notifiche di allerta riproducono un suono di allarme. Per farle passare anche in Non disturbare, apri la categoria e consenti di sovrascrivere Non disturbare, il passaggio che [Primi passi](onboarding#critical-alerts-permission) propone durante la configurazione.

I nuovi nodi condividono una sola notifica, che li conta e elenca i cinque più recenti. Avvisa al massimo una volta ogni 15 minuti e si aggiorna senza suono nel frattempo.

La notifica di servizio resta nella barra di stato mentre MT_SW è connesso in background. Mostra lo stato della connessione, e mostra anche l'avanzamento mentre è in corso un aggiornamento del firmware o una scansione delle preimpostazioni. Su Android 16 e versioni successive puoi trasformarla in una [notifica adattiva](connections#adaptive-notifications) che mostra la tua mesh o un solo nodo nella barra di stato.

Su una TV l'app si disconnette dal tuo nodo quando la lasci, una volta terminato eventuale aggiornamento del firmware o scansione delle preimpostazioni, e si riconnette quando la riapri.

> ℹ️ **Nota:** l'app Desktop non ha categorie di notifiche. Attiva o disattiva le notifiche dalle proprie impostazioni, descritte in [Preferenze di notifica](desktop#notification-preferences).

## Quando un messaggio ti avvisa

Una notifica raccoglie i messaggi recenti di ogni conversazione. Se un nuovo messaggio si aggiunge dipende da dove ti trovi:

- **Stai leggendo quella conversazione:** non viene inviato nulla, perché il messaggio è già sullo schermo.
- **Nell'app, su un'altra schermata:** la notifica si aggiorna senza suono.
- **Altrove:** la notifica si aggiorna e ti avvisa secondo l'impostazione della sua categoria.

Silenziare una conversazione o un canale ferma le sue notifiche, tranne per un messaggio che ti menziona. Silenziare un nodo ferma le sue notifiche anche quando ti menziona. Come silenziare è spiegato in [Messaggi e canali](messages-and-channels). Un avviso critico ti avvisa anche mentre stai leggendo la sua conversazione, e solo il silenziamento lo mette a tacere. Un canale silenziato sulla radio viene silenziato anche sul telefono, tranne che per un avviso critico o un messaggio che ti menziona.

## Azioni da una notifica

Una notifica di messaggio ha tre azioni:

- **Rispondi** invia un messaggio a quella conversazione senza aprire l'app. La notifica si aggiorna poi per mostrare la tua risposta.
- **Segna come letto** azzera il contatore dei non letti della conversazione e chiude la notifica.
- **👍** reagisce all'ultimo messaggio con un pollice in su.

Su Android 11 e versioni successive, una notifica di messaggio può anche aprirsi come bolla mobile, descritta in [Bolle di conversazione](messages-and-channels#conversation-bubbles).

## Su un orologio

Un orologio Wear OS abbinato al telefono mostra tutte le notifiche di MT_SW tranne quella di servizio, che Android tiene sul telefono perché non scompare mai. Una notifica di messaggio mantiene le sue azioni sull'orologio, e **Rispondi** lì può proporre risposte suggerite. Le impostazioni di notifica dell'orologio stesso decidono se MT_SW compare su di esso.

## Notifiche di prova

Nelle Impostazioni (desktop e telefono) ci sono tre pulsanti di prova: "Prova allarme (SOS)", "Prova avviso dalla radio" e "Prova notifica nuovo nodo". Mostrano subito come sono queste notifiche e se arrivano davvero, senza attendere un evento reale. Un tipo disattivato nelle impostazioni non arriva nemmeno come prova. Il test del controllo nodo si trova nei dettagli del nodo.

## Argomenti correlati

- [Messaggi e canali](messages-and-channels) — silenziare conversazioni e nodi, bolle e stati dei messaggi
- [Primi passi](onboarding) — i passaggi di notifica e di allerta critica della configurazione
- [Aggiornamenti del firmware](firmware) — la schermata che apre una notifica di aggiornamento
- [Scoperta della mesh locale](discovery) — cosa offre un invito alla mesh
