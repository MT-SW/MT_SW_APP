---
title: Telemetria e sensori
parent: Guida utente
nav_order: 9
last_updated: 2026-11-15
description: Dati dei sensori sulla mesh — sensori ambientali, della qualità dell'aria e di potenza supportati, più guide alla configurazione e alla visualizzazione.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetria e sensori

I nodi della mesh possono raccogliere e condividere dati dei sensori attraverso la rete mesh. La telemetria consente ai nodi dotati di sensori di trasmettere informazioni ambientali, di potenza e sullo stato del dispositivo, visibili nella schermata dei dettagli del nodo e registrate nel tempo.

## Telemetria del dispositivo

Tutti i nodi della mesh riportano la telemetria di base del dispositivo:

| Metrica | Descrizione | Intervallo tipico |
|--------|-------------|---------------|
| Livello batteria | Percentuale di carica | 0–100% |
| Tensione | Tensione della batteria | 3,0–4,2 V (LiPo) |
| ChUtil | % del tempo d'aria locale in uso | 0–100% |
| AirUtil | % dell'ultima ora in cui questo nodo ha trasmesso | 0–100% |
| Tempo di attività | Secondi dall'ultimo avvio | Variabile |

## Sensori ambientali

Sensori ambientali supportati:

### Temperatura e umidità

| Sensore | Temperatura | Umidità | Pressione | Note |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Consigliato, tutto in uno |
| BME680 | ✓ | ✓ | ✓ | Aggiunge resistenza al gas / IAQ |
| SHT31 | ✓ | ✓ | — | Alta precisione |
| MCP9808 | ✓ | — | — | Temperatura di precisione |
| LPS22 | — | — | ✓ | Solo pressione |

### Qualità dell'aria

| Sensore | Metrica | Note |
|--------|--------|-------|
| BME680 | Resistenza al gas / IAQ | Composti organici volatili |
| PMSA003I | PM1.0, PM2.5, PM10 | Vedi [Metriche della qualità dell'aria](#metriche-della-qualità-dellaria-air-quality-metrics) |
| SEN55 | PM, VOC, NOx, temperatura, umidità | Sensore multiplo. I suoi indici VOC e NOx compaiono come schede e serie dei grafici |
| SEN6x | PM, CO₂, temperatura, umidità | Il suo registro di stato viene sempre esportato; quando segnala un guasto (ventola, RH&T, gas, CO₂, HCHO o PM), i nomi dei guasti compaiono come scheda Stato del sensore e in ogni voce del registro della qualità dell'aria |

### Suolo

| Metrica | Unità | Note |
|--------|------|-------|
| Temperatura del suolo | °C / °F | Riportata insieme all'umidità del suolo dalle sonde del suolo |
| Umidità del suolo | % | Contenuto volumetrico d'acqua |

Entrambe compaiono come schede informative nella schermata dei dettagli del nodo, accanto alle altre letture ambientali.

La chimica delle sonde del suolo e delle sonde per la qualità dell'acqua (pH, conducibilità, salinità, NPK, ossigeno disciolto, ORP, torbidità, nitrato, ammonio, domanda di ossigeno, irraggiamento solare) appare come una riga di schede informative **Suolo e acqua** nella schermata dei dettagli del nodo, appena il nodo ne riporta una parte, ed è inclusa nell'esportazione del database dei nodi. Non ha una schermata di grafico o di registro, e la riga non ha un pulsante di richiesta.

### Luce e UV

| Sensore | Metrica |
|--------|--------|
| OPT3001 | Luce ambientale (lux) |
| VEML7700 | Luce ambientale (lux) |
| LTR390 | Indice UV |

### Meteo e altre letture

| Metrica | Unità | Dove compare |
|--------|------|------------------|
| Velocità del vento | km/h o mph | Scheda e grafico. I sensori riportano metri al secondo; l'app converte per adattarsi all'impostazione delle unità, e il grafico usa la stessa unità della scheda |
| Direzione del vento, raffica e calma | gradi, km/h o mph | Elencata con ogni lettura nella schermata Metriche ambientali; non è in grafico |
| Pioggia, ultima ora e ultime 24 ore | mm o in | Elencata con ogni lettura nella schermata Metriche ambientali; non è in grafico |
| Fulmini, colpi nell'ultima ora e distanza del temporale | conteggio, km o mi | Scheda ed elencata con ogni lettura nella schermata Metriche ambientali; non è in grafico. Dal rilevatore AS3935. La distanza del temporale è sempre in km o mi, perché il rilevatore risolve solo chilometri interi |
| Radiazione | µR/h | Scheda e grafico |
| Peso | kg o lb | Solo scheda — celle di carico, come una bilancia per alveari |
| Distanza | mm o in | Solo scheda — livello dell'acqua, da un sensore di distanza |
| Punto di rugiada | °C o °F | Solo scheda — calcolato da temperatura e umidità |
| Temperatura 1-Wire | °C o °F | Scheda e grafico, fino a otto sonde tipo DS18B20 |
| Tensione ADC | V | Scheda e grafico, fino a otto canali analogici grezzi |

## Metriche di potenza

I nodi con sensori di potenza della serie INA possono riportare:

| Metrica | Descrizione |
|--------|-------------|
| Tensione | Lettura della tensione per canale |
| Corrente | Assorbimento di corrente per canale, in mA |

La schermata dei dettagli del nodo mostra schede di sola lettura per ogni canale che ha riportato dati, fino a otto. Usa il pulsante grafico della riga **Metriche di potenza** per aprire la schermata del grafico, che elenca un chip per ogni canale che ha riportato dati — fino a otto — e disegna il grafico di quello selezionato. Rinomina un canale lì, nel campo etichetta sotto i chip, con un nome come Solare o Batteria. Non esiste una lettura separata dei watt; l'app disegna il grafico di tensione e corrente, e non calcola la potenza a partire da esse.

Utile per monitorare la ricarica solare o la salute della batteria sui nodi remoti.

## Configurazione della telemetria

1. Vai su **Impostazioni → Configurazione moduli → Telemetria**.
2. Ogni gruppo di metriche ha il proprio interruttore di attivazione e il proprio intervallo:
   - **Metriche del dispositivo** — batteria, tensione, tempo di attività, ChUtil e AirUtil. Il suo interruttore, **Trasmetti metriche del dispositivo**, compare solo sul firmware 2.7.13 e successivi. Se è disattivato, il nodo smette di trasmettere queste metriche alla mesh ma continua a inviarle all'app collegata; sui firmware più vecchi puoi cambiare l'intervallo ma non fermare la trasmissione
   - **Metriche ambientali** — temperatura, umidità, pressione e le altre letture dei sensori
   - **Metriche della qualità dell'aria** — letture di particolato e CO₂
   - **Metriche di potenza** — le letture di tensione e corrente per canale

   L'ambiente ha un interruttore in più, **Mostra sullo schermo del dispositivo**, per mostrare le sue letture sullo schermo del nodo, e
   **Mostra in Fahrenheit** per mostrarvi le temperature in Fahrenheit. La potenza ha **Schermata della potenza** per lo stesso
   scopo.

### Scegliere un intervallo

Questi sono valori indicativi, non orari fissi. Su una mesh congestionata il firmware sceglie automaticamente intervalli più lunghi
in base a quanti nodi sono online, quindi non serve regolarli a mano in base alla dimensione della mesh. Allungali deliberatamente
solo per risparmiare batteria.


## Metriche della qualità dell'aria {#air-quality-metrics}

I nodi con sensori di particolato o di CO₂ riportano i dati sulla qualità dell'aria:

| Metrica | Unità | Descrizione |
|--------|------|-------------|
| PM1.0 | µg/m³ | Particolato ultrafine |
| PM2.5 | µg/m³ | Particolato fine |
| PM10 | µg/m³ | Particolato grossolano |
| Indice VOC | 1–500 | Composti organici volatili, da un Sensirion SGP40, SGP41 o SEN5x |
| Indice NOx | 1–500 | Ossidi di azoto, da un Sensirion SGP41 o SEN5x |
| CO₂ | ppm | Concentrazione di anidride carbonica |

I sensori di CO₂ come lo SCD4x riportano anche la propria temperatura e umidità, che compaiono accanto alle letture qui sopra. A partire dalla cronologia del PM2.5 l'app ricava inoltre un valore di **AQI EPA NowCast**.

La lettura della CO₂ è colorata in base alla gravità (Buona → Pesante → Scarsa → Pericolosa → Evacuare). Vedi [Metriche del nodo — Qualità dell'aria](node-metrics#metriche-della-qualità-dellaria) per le fasce esatte in ppm, i colori e i dettagli dell'AQI.

I dati sulla qualità dell'aria possono essere visti come schede informative nella schermata dei dettagli del nodo, disegnati nel tempo ed esportati in CSV.

## Visualizzare la telemetria

1. Vai su **Nodi** e seleziona un nodo.
2. La sezione **Telemetria** elenca una riga per ogni tipo di metrica — Dispositivo, Ambiente, Qualità dell'aria, Potenza, Host, PAX e le altre — che questo nodo abbia riportato o meno. Una riga si riempie di letture, e mostra un pulsante grafico, appena il nodo ha inviato quel tipo di telemetria. Una riga vuota significa che non è arrivato nulla, non che il sensore manchi. **Suolo e acqua** fa eccezione: la sua riga compare solo dopo che il nodo ha riportato letture del suolo o dell'acqua.
3. Usa il pulsante grafico di una riga per aprire la cronologia di quella metrica, dove puoi scegliere un intervallo di tempo. Le schermate Dispositivo, Ambiente, Qualità dell'aria, Potenza, Qualità del segnale e Posizione esportano anche le loro letture in CSV.

![Schermata dei dettagli del nodo con il menu delle azioni del grafico della telemetria aperto](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Risoluzione dei problemi

- **Non vedi dati ambientali?** Il nodo remoto deve avere un sensore fisico collegato (per esempio un BME280 su I2C). La telemetria del dispositivo (batteria, tempo di attività) è sempre disponibile, ma le metriche ambientali richiedono l'hardware.
- **Letture ferme?** Controlla l'intervallo di segnalazione — intervalli molto lunghi (7200 s e oltre) significano che i dati si aggiornano raramente. Verifica anche che il nodo remoto sia ancora online.
- **Conflitto di sensori sul bus I2C?** Alcuni sensori condividono gli stessi indirizzi I2C. Se hai più sensori sullo stesso bus, cerca conflitti di indirizzo nell'output di debug seriale del nodo.

## Argomenti correlati

- [Metriche del nodo](node-metrics) — visualizza la telemetria nella schermata dei dettagli del nodo
- [Impostazioni — Moduli e amministrazione](settings-module-admin) — configurazione del modulo telemetria
- [Unità e impostazioni regionali](units-and-locale) — unità di visualizzazione di temperatura e pressione
