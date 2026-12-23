---
title: Unità, misure e impostazioni regionali
parent: Guida utente
nav_order: 16
last_updated: 2026-10-21
description: Come l'app formatta temperatura, distanza, velocità e altre misure in base alle impostazioni regionali del tuo dispositivo.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unità, misure e impostazioni regionali

L'app MT_SW mostra automaticamente temperature, distanze, velocità e orari nelle unità che il tuo dispositivo è configurato per usare. Se le impostazioni del tuo dispositivo non possono esprimere le unità che vuoi, un'impostazione **Unità** dell'app le sostituisce.

## Come funziona

I nodi della mesh trasmettono sempre i dati in **unità metriche** (metri, °C, m/s, hPa, ecc.). Quando l'app riceve questi dati, li converte e li mostra nel sistema di unità indicato dalle impostazioni regionali del tuo dispositivo.

Su Android, le tue preferenze di misura dipendono dalle impostazioni di sistema **Lingua e regione**. Su desktop (JVM), l'app usa il `Locale` predefinito della JVM.

Le unità seguono la **regione** del tuo dispositivo, non la lingua di visualizzazione. Le lingue generiche — come **Inglese** nell'impostazione Lingua dell'app o nella lingua per app di Android — mantengono la regione impostata sul tuo dispositivo. Una scelta che nomina una regione propria, come **Inglese (Canada)**, la sostituisce e porta con sé le unità di quella regione. Su Android 16 e successivi, la preferenza di sistema **Sistema di misura** sostituisce la regione per distanza, velocità e le altre misure, ma non per la temperatura, che continua a seguire la regione.

> 💡 **Suggerimento:** Di norma non c'è nulla da configurare — cambia le preferenze di misura del sistema e ogni schermata di MT_SW si aggiorna automaticamente. Se il tuo dispositivo non offre alcuna impostazione di regione o di misura funzionante (alcune versioni dei produttori non lo fanno), imposta **Impostazioni → Unità** nell'app.

## Lo schermo del nodo è separato

**Impostazioni → Configurazione dispositivo → Schermo → Unità dello schermo** configura lo schermo del nodo, non l'app. Anche l'impostazione **Orologio a 12 ore** agisce così, e entrambe si applicano solo allo schermo del nodo. La temperatura su quello schermo ha una propria impostazione, **Mostra in Fahrenheit**, nel modulo Telemetria del nodo. Vedi il [riferimento del modulo Telemetria](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) su meshtastic.org.

Se l'elenco dei nodi mostra miglia mentre lo schermo del nodo mostra chilometri, il motivo è questo: le due impostazioni si trovano in posti diversi. Cambiare l'impostazione del nodo non modifica mai ciò che l'app mostra. Vedi la guida [Configurazione dello schermo](https://meshtastic.org/docs/configuration/radio/display) su meshtastic.org per le opzioni lato dispositivo.

## Temperatura

I valori di temperatura dei sensori ambientali vengono trasmessi in **°C** e mostrati in base alla preferenza di unità di temperatura del tuo dispositivo.

![Metriche ambientali con temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| La tua impostazione | Cosa vedi |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Questo riguarda tutte le visualizzazioni della temperatura nell'app: telemetria ambientale del nodo, temperatura del suolo, punto di rugiada e assi dei grafici della telemetria.

La temperatura segue la **preferenza di temperatura** della tua località, indipendentemente dal sistema di distanze. Le località che mescolano i sistemi funzionano correttamente — un telefono inglese del Regno Unito mostra le miglia per la distanza ma **°C** per la temperatura. Su Android 14 e successivi, la preferenza regionale **Temperatura** (Impostazioni → Sistema → Lingue → Preferenze regionali) sostituisce l'impostazione predefinita della località.

## Distanza e altitudine

Le distanze tra i nodi e le altitudini GPS vengono trasmesse in **metri** e scalate e convertite automaticamente.

![Visualizzazione delle informazioni sulla distanza](../../assets/screenshots/nodes_distance_info.png)

| La tua impostazione | Distanza corta | Distanza lunga | Altitudine |
|---|---|---|---|
| Metrico | 350 m | 2,5 km | 1.200 m |
| Imperiale (US) | 1.148 ft | 1,6 mi | 3.937 ft |

L'app usa una scala naturale: le distanze brevi restano in metri o piedi, mentre quelle più lunghe passano automaticamente a chilometri o miglia.

### Dove compaiono

- **Elenco dei nodi** — distanza e direzione verso ogni nodo
- **Dettagli del nodo** — altitudine, distanza dalla tua posizione
- **Mappa** — distanze dei waypoint, distanze dei salti del traceroute
- **Bussola** — distanza dal nodo selezionato

## Velocità

La velocità GPS sul terreno viene mostrata nell'unità di velocità preferita dalla tua località.

| La tua impostazione | Cosa vedi |
|---|---|
| Metrico | 12 km/h |
| Imperiale (US) | 7 mph |

## Vento

Velocità del vento, raffica e calma vengono trasmesse dal sensore in **m/s** e convertite per la visualizzazione — l'app mostra l'unità che le previsioni meteo usano nella tua regione, non l'unità grezza del sensore.

| La tua impostazione | Cosa vedi |
|---|---|
| Metrico | 18,0 km/h |
| Imperiale (US) | 11,2 mph |

Tutti e tre si leggono nella stessa unità ovunque compaiano: nella sezione ambiente dei Dettagli del nodo, nel registro della telemetria ambientale e nei grafici.

## Peso

Le letture da una bilancia collegata vengono trasmesse in **kg** e convertite per la visualizzazione.

| La tua impostazione | Cosa vedi |
|---|---|
| Metrico | 1,50 kg |
| Imperiale (US) | 3,31 lb |

## Pioggia

Le misure di pioggia (totali di 1 ora e di 24 ore) vengono trasmesse in **mm** e convertite per la visualizzazione.

| La tua impostazione | Cosa vedi |
|---|---|
| Metrico | 12,0 mm |
| Imperiale (US) | 0,47 in |

## Unità che non cambiano mai

Alcune unità sono standard internazionali e vengono mostrate allo stesso modo indipendentemente dalla tua località:

| Misura | Unità | Perché |
|---|---|---|
| Pressione barometrica | hPa | Standard meteorologico internazionale |
| Direzione / rilevamento | ° (gradi) | Convenzione universale della navigazione |
| Radiazione | µR/h | Unità standard di dosimetria |
| Coordinate GPS | gradi decimali | Standard geografico universale |
| Umidità, batteria, umidità del suolo | % | Universale |
| Dimensioni dei dati e velocità di trasferimento | B, kB, MB, GB (decimali: 1 MB sono 1.000.000 byte) | Corrisponde ai valori di spazio che mostra Android; il numero stesso segue la formattazione della tua località |

## Data e ora

Tutti gli orari dell'app — ultimo contatto, orari dei messaggi, registri della telemetria, assi dei grafici — seguono le preferenze di data e ora del tuo dispositivo.

| Impostazione | Cosa controlla | Esempio |
|---|---|---|
| **Orologio 24 ore** | Formato dell'orario | 14:30 oppure 2:30 PM |
| **Formato data** | Ordine della data | 09/05/2026 oppure 05/09/2026 |

L'app usa anche l'**orario relativo** dove ha senso — per esempio «5 min fa» o «2 ore fa» nell'elenco dei nodi — che viene localizzato automaticamente nella lingua del tuo dispositivo.

## Cambiare il sistema di misura

Di norma l'app segue il tuo dispositivo, e il sistema di misura (metrico o imperiale) è collegato all'impostazione della regione:

1. Apri **Impostazioni di Android → Sistema → Lingua e regione**
2. Cambia la **Regione**
3. Torna in MT_SW — i valori si aggiornano subito

Su Android 16 e successivi, la preferenza di sistema **Sistema di misura** sostituisce la regione per distanza, velocità e le altre misure, ma non per la temperatura. La temperatura viene risolta a parte, e su Android 14 e successivi la sostituisci da sola in **Preferenze regionali → Temperatura**.

Non tutte le regioni inglesi sono completamente metriche. **Inglese (Regno Unito)** usa miglia e piedi per la distanza, quindi l'elenco dei nodi mostra le miglia e l'altitudine in piedi. Per le distanze metriche, imposta l'impostazione **Unità** dell'app su Metrico (vedi [Sostituire le unità nell'app](#sostituire-le-unità-nellapp-overriding-the-units-in-the-app)), oppure scegli una regione completamente metrica come Inglese (Canada), Inglese (Irlanda) o Inglese (Nuova Zelanda).

Alcuni telefoni non offrono affatto il menu **Preferenze regionali** e elencano solo Inglese (Stati Uniti). Su quei dispositivi, usa l'impostazione **Unità** dell'app (vedi [Sostituire le unità nell'app](#sostituire-le-unità-nellapp-overriding-the-units-in-the-app)).

### Sostituire le unità nell'app {#overriding-the-units-in-the-app}

Non ogni dispositivo può esprimere ogni preferenza — alcune versioni dei produttori non offrono affatto preferenze regionali, alcune offrono
una sola variante di inglese, e le regioni del Regno Unito sono imperiali per la distanza anche se preferiresti leggere l'altitudine
in metri. Per questi casi l'app ha un proprio interruttore:

1. In MT_SW, apri **Impostazioni → Unità**
2. Scegli **Predefinito di sistema**, **Metrico** oppure **Imperiale**
3. Ogni schermata si aggiorna subito — non serve riavviare

**Predefinito di sistema** segue la regione e le impostazioni di misura del tuo telefono o computer. Forzare **Metrico** o **Imperiale** si applica a tutto,
compresa la temperatura (metrico → °C, imperiale → °F), anche dove le preferenze regionali del sistema dicono altrimenti.
L'impostazione esiste su Android e su desktop allo stesso modo.

## Argomenti correlati

- [Metriche del nodo](node-metrics) — dove vengono mostrati temperatura, distanza e valori dei sensori
- [Telemetria e sensori](telemetry-and-sensors) — i sensori che producono queste misure
- [Misure e formattazione](../developer/measurement) — riferimento per sviluppatori sulle funzioni di formattazione
- [Impostazioni — Radio e utente](settings-radio-user) — la configurazione dello schermo che imposta le unità sullo schermo del nodo
- [Configurazione dello schermo](https://meshtastic.org/docs/configuration/radio/display) — unità, orologio e impostazioni della bussola per lo schermo del nodo, su meshtastic.org
