---
title: Traduci l'app
parent: Guida utente
nav_order: 17
last_updated: 2026-10-21
description: Come l'app e la sua documentazione vengono tradotte tramite Crowdin, e linee guida per contribuire con le traduzioni.
aliases:
  - translate
  - crowdin
  - localization
---

# Traduci l'app

L'app e la sua documentazione integrata vengono tradotte su Crowdin: questa pagina spiega come contribuire. L'app usa [Crowdin](https://crowdin.com/) per gestire le traduzioni della comunità sia per l'interfaccia sia per la documentazione integrata.

## Cosa viene tradotto

| Risorsa | Posizione del sorgente | Note |
|---|---|---|
| Testi dell'interfaccia | `core/resources/composeResources/values/strings.xml` | Pulsanti, etichette, messaggi e tutto il testo visibile all'utente |
| Nomi delle impostazioni | `core/resources/composeResources/values/schema_strings.xml` | Nomi e descrizioni delle impostazioni del nodo, generati dai protobuf della mesh |
| Pagine della Guida utente | `docs/en/user/*.md` | Documentazione integrata mostrata in Guida e documentazione |
| Metadati Fastlane | `fastlane/metadata/android/en-US/` | Titolo, descrizione e note di rilascio della scheda Google Play |

> ℹ️ **Nota:** Le pagine della Guida per sviluppatori sono solo in inglese. La documentazione tecnica rivolta ai collaboratori non viene tradotta.

## Come contribuire

1. **Visita il progetto Crowdin.** Apri il [progetto Crowdin dell'app originale](https://crowdin.com/project/meshtastic-android), accedi o crea un account gratuito.
2. **Scegli la tua lingua.** Seleziona una lingua esistente oppure chiedila aprendo una segnalazione nel progetto originale su [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (le traduzioni si fanno nel progetto dell'app originale; per le cose che riguardano MT_SW stesso, segnalale a noi: Impostazioni → Segnala un problema o un'idea).
3. **Traduci i testi.** Crowdin mostra a sinistra il testo inglese originale e a destra la tua traduzione. Traduci ogni testo e salva.
4. **Controlla il contesto.** Molti testi hanno schermate o commenti di contesto: guardali per capire dove compare il testo nell'app. Un'attività pianificata scarica le traduzioni da Crowdin e apre una richiesta di modifica (pull request): entrano in uso quando un manutentore la unisce e esce una nuova versione.

> 💡 **Suggerimento:** Mantieni le traduzioni brevi. I testi dell'interfaccia compaiono spesso nei pulsanti, nei chip o in colonne strette. Se una traduzione è molto più lunga dell'originale inglese, valuta di abbreviarla senza perdere il significato.

## Aggiungere una nuova lingua

Se la tua lingua non è presente su Crowdin:

1. Apri una segnalazione nel progetto originale su [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) chiedendo la nuova lingua.
2. Un manutentore aggiunge la lingua al progetto Crowdin.
3. Una volta aggiunta, puoi iniziare a tradurre. L'app propone ogni lingua che ha una cartella di testi, quindi la prima sincronizzazione che porta la tua lingua la aggiunge all'app.

## Come sono organizzate le traduzioni

L'app Android usa le **risorse Compose Multiplatform** per tutti i testi visibili all'utente:

```text
core/resources/composeResources/
├── values/              ← English (default)
│   └── strings.xml
├── values-de/           ← German
│   └── strings.xml
├── values-fr/           ← French
│   └── strings.xml
└── ...
```

La documentazione integrata segue uno schema simile sotto `docs/`:

```text
docs/
├── en/user/             ← English source (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← French
│   ├── onboarding.md
│   └── ...
├── de/user/             ← German
│   └── ...
└── ...
```

I testi dell'app e le pagine della documentazione usano gli stessi nomi di lingua, quindi `values-de` e `docs/de` contengono la stessa lingua. La maggior parte usa solo il codice della lingua, che vale per tutte le regioni di quella lingua. Alcune indicano anche una regione o uno script quando serve: `pt-rBR` (portoghese, Brasile), `zh-rTW` (cinese tradizionale, mentre `zh` semplice è cinese semplificato) e `b+sr+Latn` per il serbo in alfabeto latino, mentre `sr` semplice è cirillico. I testi dell'app in serbo latino sono per ora sospesi; le sue pagine di documentazione sono tradotte normalmente. Il norvegese bokmål è `nb`.

L'app segue la lingua del telefono, a meno che tu non scelga una lingua in **Lingua** nelle impostazioni dell'app.

Una pagina arrivata da Crowdin è contrassegnata come **Tradotta dalla comunità** sotto il titolo nell'app. Se una pagina non ha una traduzione Crowdin nella tua lingua, la versione Google di Android traduce automaticamente al volo il sorgente inglese e la contrassegna come **Tradotta automaticamente**; le versioni FOSS e desktop mostrano la pagina in inglese. La tua traduzione Crowdin sostituisce quella automatica appena viene pubblicata.

## Linee guida per la traduzione

- **Non tradurre** termini tecnici come "LoRa", "MQTT", "BLE", "TAK", "SNR" o "RSSI": sono universali.
- **Mantieni i segnaposto.** Stringhe come `%1$s` o `%d` vengono riempite a runtime. Non rimuoverli né cambiarne l'ordine, a meno che la grammatica della tua lingua non lo richieda.
- **Mantieni il tono.** L'app usa un tono amichevole e diretto. Evita un linguaggio troppo formale.
- **Prova, se possibile.** Cambia la lingua del telefono e apri l'app per vedere come appaiono le traduzioni nel contesto.

## Domande?

Se hai domande sul contesto di un testo specifico o ti serve aiuto per iniziare, apri una discussione nella pagina [GitHub Discussions](https://github.com/orgs/meshtastic/discussions) del progetto originale.

Grazie per aiutare a far conoscere MT_SW in più paesi.

## Argomenti correlati

- [Unità e locale](units-and-locale): come l'app sceglie i formati di numeri, date e unità per la tua regione
- [Aiuto e documentazione](help-and-docs): il browser della documentazione integrata in cui vengono pubblicate queste pagine
- [Primo avvio](onboarding): dove un nuovo utente incontra per la prima volta i testi tradotti
