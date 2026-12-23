---
title: Unitats, mesures i configuració regional
parent: Guia d'usuari
nav_order: 16
last_updated: 2026-10-21
description: Com l'aplicació formata la temperatura, la distància, la velocitat i altres mesures segons la configuració regional del dispositiu.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Unitats, mesures i configuració regional

L'aplicació MT_SW mostra automàticament les temperatures, les distàncies, les velocitats i les hores en les unitats que el vostre dispositiu té configurades. Si la configuració del dispositiu no pot expressar les unitats que voleu, un paràmetre **Unitats** dins de l'aplicació les substitueix.

## Com funciona

Els nodes de la xarxa mesh sempre transmeten les dades en **unitats mètriques** (metres, °C, m/s, hPa, etc.). Quan l'aplicació rep aquestes dades, les converteix i les mostra en el sistema d'unitats que indica la configuració regional del dispositiu.

A Android, les vostres preferències de mesura les determina la configuració del sistema **Idioma i regió**. A l'escriptori (JVM), l'aplicació usa el `Locale` per defecte de la JVM.

Les unitats segueixen la **regió** del dispositiu, no l'idioma de la pantalla. Els idiomes genèrics — com **Anglès** en el paràmetre d'idioma de l'aplicació o en l'idioma per aplicació d'Android — mantenen la regió que tingui el dispositiu. Una opció que indica una regió pròpia, com **Anglès (Canadà)**, la substitueix i porta amb ella les unitats d'aquella regió. A Android 16 i posteriors, la preferència de tot el sistema **Sistema de mesura** substitueix la regió per a la distància, la velocitat i les altres mesures — però no per a la temperatura, que segueix la regió.

> 💡 **Consell:** per defecte no cal configurar res — canvieu les preferències de mesura del sistema i totes les pantalles de MT_SW s'actualitzen automàticament. Si el vostre dispositiu no ofereix cap configuració de regió o de mesura que funcioni (alguns fabricants no en tenen), definiu en lloc d'això **Configuració → Unitats** a l'aplicació.

## La pantalla del node és independent

**Configuració → Configuració del dispositiu → Pantalla → Unitats de pantalla** configura la pantalla del node, no l'aplicació. El paràmetre **Rellotge de 12 hores** també, i tots dos només s'apliquen a la pantalla del node. La temperatura d'aquella pantalla té un paràmetre propi, **Mostra en Fahrenheit**, al mòdul de Telemetria del node. Vegeu la [referència del mòdul de Telemetria](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) a meshtastic.org.

Si la llista de nodes mostra milles mentre la pantalla del node mostra quilòmetres, aquesta n'és la causa: els dos es configuren en llocs diferents. Canviar el paràmetre del node mai no altera el que mostra l'aplicació. Vegeu la guia [Configuració de pantalla](https://meshtastic.org/docs/configuration/radio/display) a meshtastic.org per a les opcions del costat del dispositiu.

## Temperatura

Els valors de temperatura dels sensors d'entorn es transmeten en **°C** i es mostren segons la preferència d'unitat de temperatura del vostre dispositiu.

![Mètriques de l'entorn amb temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| El vostre paràmetre | Veieu |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Això afecta totes les visualitzacions de temperatura de l'aplicació: la telemetria d'entorn del node, la temperatura del sòl, el punt de rosada i els eixos dels gràfics de telemetria.

La temperatura segueix la **preferència de temperatura** de la configuració regional, independentment del sistema de distàncies. Les configuracions regionals que barregen sistemes funcionen bé — un telèfon del Regne Unit mostra milles per a la distància però **°C** per a la temperatura. A Android 14 i posteriors, la preferència regional de **Temperatura** (Configuració → Sistema → Idiomes → Preferències regionals) substitueix el valor per defecte de la configuració regional.

## Distància i altitud

Les distàncies entre nodes i les altituds GPS es transmeten en **metres** i s'escalen i es converteixen automàticament.

![Visualització de la informació de distància](../../assets/screenshots/nodes_distance_info.png)

| El vostre paràmetre | Distància curta | Distància llarga | Altitud |
|---|---|---|---|
| Mètric | 350 m | 2,5 km | 1.200 m |
| Imperial (EUA) | 1.148 ft | 1,6 mi | 3.937 ft |

L'aplicació usa un escalat natural: les distàncies curtes es queden en metres o peus, mentre que les més llargues passen a quilòmetres o milles automàticament.

### On apareixen

- **Llista de nodes** — distància i direcció a cada node
- **Detall del node** — altitud, distància des de la vostra posició
- **Mapa** — distàncies als punts de ruta, distàncies dels salts de la traça de ruta
- **Brúixola** — distància al node seleccionat

## Velocitat

La velocitat GPS sobre el terreny es mostra en la unitat de velocitat preferida de la vostra configuració regional.

| El vostre paràmetre | Veieu |
|---|---|
| Mètric | 12 km/h |
| Imperial (EUA) | 7 mph |

## Vent

La velocitat del vent, la ràfega i la calma els transmet el sensor en **m/s** i es converteixen per mostrar-los — l'aplicació mostra la unitat que usen les previsions del temps a la vostra regió, no la unitat en brut del sensor.

| El vostre paràmetre | Veieu |
|---|---|
| Mètric | 18,0 km/h |
| Imperial (EUA) | 11,2 mph |

Les tres es llegeixen amb la mateixa unitat allà on apareguin: la secció d'entorn del Detall del node, el registre de Telemetria d'entorn i els gràfics.

## Pes

Les lectures d'una bàscula connectada es transmeten en **kg** i es converteixen per mostrar-les.

| El vostre paràmetre | Veieu |
|---|---|
| Mètric | 1,50 kg |
| Imperial (EUA) | 3,31 lb |

## Pluja

Les mesures de pluja (totals d'1 hora i de 24 hores) es transmeten en **mm** i es converteixen per mostrar-les.

| El vostre paràmetre | Veieu |
|---|---|
| Mètric | 12,0 mm |
| Imperial (EUA) | 0,47 in |

## Unitats que mai no canvien

Algunes unitats són estàndards internacionals i es mostren de la mateixa manera independentment de la configuració regional:

| Mesura | Unitat | Per què |
|---|---|---|
| Pressió atmosfèrica | hPa | Estàndard meteorològic internacional |
| Encapçalament / direcció | ° (graus) | Convenció universal de navegació |
| Radiació | µR/h | Unitat estàndard de dosimetria |
| Coordenades GPS | graus decimals | Estàndard geogràfic universal |
| Humitat, bateria, humitat del sòl | % | Universal |
| Mides de dades i velocitats de transferència | B, kB, MB, GB (decimal: 1 MB són 1.000.000 de bytes) | Coincideix amb les xifres d'emmagatzematge que mostra Android; el número en si segueix el format de la vostra configuració regional |

## Data i hora

Totes les marques de temps de l'aplicació — l'última escolta, les hores dels missatges, els registres de telemetria, els eixos dels gràfics — segueixen les preferències de data i hora del vostre dispositiu.

| Paràmetre | Què controla | Exemple |
|---|---|---|
| **Format de 24 hores** | Format del rellotge | 14:30 o 2:30 PM |
| **Format de data** | Ordre de la data | 09/05/2026 o 05/09/2026 |

L'aplicació també usa l'**hora relativa** quan té sentit — per exemple, «fa 5 min» o «fa 2 hores» a la llista de nodes — que es localitza automàticament a l'idioma del vostre dispositiu.

## Canviar el sistema de mesura

Per defecte l'aplicació segueix el vostre dispositiu, i el sistema de mesura (mètric o imperial) depèn de la configuració de regió:

1. Obriu **Configuració d'Android → Sistema → Idioma i regió**
2. Canvieu la **Regió**
3. Torneu a MT_SW — els valors s'actualitzen immediatament

A Android 16 i posteriors, la preferència de tot el sistema **Sistema de mesura** substitueix la regió per a la distància, la velocitat i les altres mesures — però no per a la temperatura. La temperatura es resol per separat, i a Android 14 i posteriors la podeu substituir sola a **Preferències regionals → Temperatura**.

No totes les regions d'anglès són totalment mètriques. **Anglès (Regne Unit)** usa milles i peus per a la distància, així que la llista de nodes mostra milles i l'altitud en peus. Per a distàncies mètriques, definiu el paràmetre **Unitats** de l'aplicació a Mètric (vegeu [Substituir les unitats a l'aplicació](#substituir-les-unitats-a-laplicació)), o trieu una regió totalment mètrica com Anglès (Canadà), Anglès (Irlanda) o Anglès (Nova Zelanda).

Alguns telèfons no ofereixen el menú **Preferències regionals** i només mostren Anglès (Estats Units). En aquests dispositius, useu el paràmetre **Unitats** de l'aplicació (vegeu [Substituir les unitats a l'aplicació](#substituir-les-unitats-a-laplicació)).

### Substituir les unitats a l'aplicació

No tots els dispositius poden expressar totes les preferències — algunes versions dels fabricants no porten cap preferència regional, algunes només ofereixen una variant de l'anglès, i les regions del Regne Unit són imperials per a la distància encara que preferiu llegir l'altitud en metres. Per a aquests casos, l'aplicació té el seu propi interruptor:

1. A MT_SW, obriu **Configuració → Unitats**
2. Trieu **Per defecte del sistema**, **Mètric** o **Imperial**
3. Totes les pantalles s'actualitzen immediatament — no cal reiniciar

**Per defecte del sistema** segueix la configuració de regió i de mesura del telèfon o de l'ordinador. Forçar **Mètric** o **Imperial** s'aplica a tot, inclosa la temperatura (mètric → °C, imperial → °F), fins i tot quan les preferències regionals del sistema diguin una altra cosa. El paràmetre existeix tant a Android com a l'escriptori.

## Temes relacionats

- [Mètriques del node](node-metrics) — on es mostren la temperatura, la distància i els valors dels sensors
- [Telemetria i sensors](telemetry-and-sensors) — els sensors que produeixen aquestes mesures
- [Mesura i formatació](../developer/measurement) — referència per a desenvolupadors de les utilitats de formatació
- [Configuració — Dispositiu i usuari](settings-radio-user) — la configuració de Pantalla que fixa les unitats a la pantalla del propi node
- [Configuració de pantalla](https://meshtastic.org/docs/configuration/radio/display) — unitats, rellotge i paràmetres de la brúixola per a la pantalla del propi node, a meshtastic.org
