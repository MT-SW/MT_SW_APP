---
title: Funzioni dell'app
parent: Guida utente
nav_order: 19
last_updated: 2026-10-21
description: Espone le funzioni della mesh al sistema Android e agli assistenti IA sul dispositivo, come Gemini, perché possano eseguire flussi di lavoro della mesh senza aprire l'app.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funzioni dell'app

Le App Functions espongono le funzioni di MT_SW al sistema Android e agli assistenti IA sul dispositivo (come Gemini) tramite l'API App Functions di Android. Quando sono attive, un assistente può trovare e avviare flussi di lavoro della mesh per te — per esempio inviare un messaggio o controllare lo stato della tua mesh — senza che tu apra l'app. Le App Functions sono disponibili **solo nelle build Android di tipo Google**.

> ℹ️ **Nota:** questa funzione è separata dall'assistente **Chirpy** integrato nell'app. Le App Functions permettono all'assistente *di sistema* di agire sulla tua mesh; Chirpy è un assistente conversazionale dentro l'app MT_SW stessa.

## Attivare le App Functions

Gestisci le App Functions da **Impostazioni → IA di sistema**. La schermata contiene:

- Un **interruttore generale** con la scritta **"Consenti accesso IA"**, con il sottotitolo *"Consenti agli assistenti IA di sistema (es. Gemini) di trovare e usare le funzioni della mesh"*. Quando è spento, nessuna funzione è esposta al sistema.
- Un **interruttore individuale per ogni funzione**, così puoi esporre solo le capacità che desideri.

> ⚠️ **Importante:** le App Functions sono attive dall'inizio. Nelle build di tipo Google l'interruttore generale e ogni singola funzione, **Invia messaggio** compresa, partono attivati — quindi un assistente può leggere i dati della tua mesh e inviare messaggi alla tua mesh finché non spegni **Consenti accesso IA**.

Le funzioni sono raggruppate in una sezione **Funzioni di scrittura** (funzioni che modificano qualcosa o inviano dati alla tua mesh) e una sezione **Funzioni di lettura** (funzioni che restituiscono solo informazioni).

![Schermata delle App Functions con l'interruttore generale e gli interruttori per funzione](../../assets/screenshots/app-functions_settings.png)

Lo screenshot mostra **Invia messaggio** e **Ottieni messaggi recenti** disattivati per illustrare il controllo per funzione; una nuova installazione mostra tutti gli interruttori attivi.

### Funzioni di scrittura

| Funzione | Cosa fa |
|----------|--------------|
| **Invia messaggio** | Invia un messaggio di testo a un contatto (messaggio diretto) oppure a un canale. Rifiuta testi oltre 228 byte e invia al massimo cinque messaggi al minuto, quindi mantieni brevi i messaggi composti dall'assistente. |

### Funzioni di lettura

| Funzione | Cosa restituisce |
|----------|-----------------|
| **Ottieni stato della mesh** | Se sei connesso a un nodo e quanti nodi sono online. |
| **Ottieni elenco dei nodi** | L'elenco dei nodi della tua mesh. |
| **Ottieni informazioni sui canali** | Informazioni sui tuoi canali. |
| **Ottieni stato del dispositivo** | Stato del nodo a cui sei collegato. |
| **Ottieni dettagli del nodo** | Informazioni dettagliate su un nodo specifico. |
| **Ottieni metriche della mesh** | Telemetria e metriche dalla tua mesh. |
| **Ottieni messaggi recenti** | Messaggi recenti delle tue conversazioni. |
| **Ottieni riepilogo dei non letti** | Un riepilogo dei messaggi non letti. |

## Privacy

> 🔒 **Privacy:** la funzione **Invia messaggio** permette a un assistente di inviare messaggi alla tua mesh per tuo conto, e le funzioni di lettura espongono all'assistente dati di nodi, messaggi e metriche. Poiché sono tutte attive dall'inizio, la scelta da fare è quale spegnere, non quale accendere. Ogni funzione ha il proprio interruttore, e **Consenti accesso IA** li spegne tutti insieme.

## Argomenti correlati

- [Messaggi e canali](messages-and-channels) — inviare messaggi direttamente dall'app
- [Nodi](nodes) — l'elenco dei nodi da cui attingono le funzioni di lettura
- [Metriche dei nodi](node-metrics) — la telemetria alla base di Ottieni metriche della mesh
