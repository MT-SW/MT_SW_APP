---
title: Inite, Mezi & Lokal
parent: Gid Itilizatè
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Inite, Mezi & Lokal

Aplikasyon MT_SW afiche otomatikman tanperati, distans, vitès ak tan nan inite aparèy ou a konfigire pou itilize. Si paramèt aparèy ou yo pa ka montre inite ou vle yo, yon paramèt **Inite** andedan aplikasyon an ranplase yo.

## Ki jan li mache

Node mesh yo toujou transmèt done nan **inite metrik** (mèt, °C, m/s, hPa, elatriye). Lè aplikasyon an resevwa done sa a, li konvèti epi montre valè yo nan sistèm inite lokal aparèy ou a di.

Sou Android, preferans mezi ou yo deside pa paramèt sistèm **Lang & Rejyon**. Sou Desktop (JVM), aplikasyon an itilize `Locale` defo JVM la.

Inite yo swiv **rejyon** aparèy ou a, pa lang afichaj la. Lang senp — tankou **Anglè** nan paramèt Lang pwòp aplikasyon an oswa lang pa aplikasyon sou Android — kenbe rejyon aparèy ou a mete a. Yon chwa ki nonmen yon rejyon pa li, tankou **Anglè (Kanada)**, ranplase l epi pote inite rejyon sa a ak li. Sou Android 16+, preferans **Sistèm mezi** nan tout sistèm nan ranplase rejyon an pou distans, vitès ak lòt mezi yo — men pa pou tanperati, ki kontinye swiv rejyon an.

> 💡 **Konsèy:** Pa defo pa gen anyen pou konfigire — chanje preferans mezi sistèm ou yo epi chak ekran nan MT_SW mete ajou otomatikman. Si aparèy ou pa ofri okenn paramèt rejyon oswa mezi ki mache (gen kèk konstriksyon fabrikan ki pa), mete **Paramèt → Inite** nan aplikasyon an olye.

## Ekran pwòp node a separe

**Paramèt → Konfigirasyon aparèy → Ekran → Inite afichaj** konfigire ekran node a, pa aplikasyon an. Paramèt **Revèy 12 èdtan** fè menm bagay la, epi tou de aplike sèlman sou ekran node a. Tanperati sou ekran sa a gen pwòp paramèt li, **Afiche Fahrenheit**, sou modil Telemetri node a. Gade [referans modil Telemetri a](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) sou meshtastic.org.

Si lis node ou a montre mil pandan ekran node a montre kilomèt, sa se poukisa: de yo konfigire nan kote diferan. Chanje paramèt node a pa janm chanje sa aplikasyon an afiche. Gade gid [Konfig Ekran](https://meshtastic.org/docs/configuration/radio/display) sou meshtastic.org pou opsyon ki sou bò aparèy la.

## Tanperati

Valè tanperati ki soti nan kapteur anviwònman yo transmèt kòm **°C** epi yo montre dapre preferans inite tanperati aparèy ou a.

![Metrik anviwònman ak tanperati](../../assets/screenshots/nodes_environment_metrics.png)

| Paramèt ou | Sa ou wè |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Sa afekte tout afichaj tanperati nan aplikasyon an: telemetri anviwònman node a, tanperati tè a, pwen larozè, ak aks graf telemetri yo.

Tanperati swiv **preferans tanperati** lokal ou a, endepandan de sistèm distans lan. Lokal ki melanje sistèm yo mache kòrèkteman — yon telefòn Ingperi montre mil pou distans men **°C** pou tanperati. Sou Android 14+, preferans rejyonal **Tanperati** (Paramèt → Sistèm → Lang → Preferans rejyonal) ranplase defo lokal la.

## Distans & Altitid

Distans ant node yo ak altitid GPS yo transmèt kòm **mèt** epi yo ajiste ak konvèti otomatikman.

![Afichaj enfòmasyon distans](../../assets/screenshots/nodes_distance_info.png)

| Paramèt ou | Ti distans | Gwo distans | Altitid |
|---|---|---|---|
| Metrik | 350 m | 2.5 km | 1,200 m |
| Enperyal (US) | 1,148 ft | 1.6 mi | 3,937 ft |

Aplikasyon an itilize ajisteman natirèl — ti distans rete nan mèt oswa pye, pandan ke pi long distans chanje otomatikman pou kilomèt oswa mil.

### Ki kote sa parèt

- **Lis node** — distans ak direksyon pou chak node
- **Detay node** — altitid, distans depi pozisyon ou
- **Kat** — distans pwen repè yo, distans hop trace route yo
- **Bousòl** — distans pou node chwazi a

## Vitès

Vitès GPS sou tè afiche nan inite vitès lokal ou a prefere.

| Paramèt ou | Sa ou wè |
|---|---|
| Metrik | 12 km/h |
| Enperyal (US) | 7 mph |

## Van

Vitès van, rafal ak kalm yo transmèt pa kapteur an kòm **m/s** epi yo konvèti pou afichaj — aplikasyon an montre inite previzyon meteyo itilize nan rejyon ou, pa inite kapteur brit la.

| Paramèt ou | Sa ou wè |
|---|---|
| Metrik | 18.0 km/h |
| Enperyal (US) | 11.2 mph |

Tout twa li nan menm inite kote yo parèt: seksyon anviwònman Detay Node la, jounal Telemetri Anviwònman an, ak graf yo.

## Pwa

Lekti yon balans konekte yo transmèt nan **kg** epi yo konvèti pou afichaj.

| Paramèt ou | Sa ou wè |
|---|---|
| Metrik | 1.50 kg |
| Enperyal (US) | 3.31 lb |

## Lapli

Mezi lapli yo (total 1 èdtan ak 24 èdtan) yo transmèt kòm **mm** epi yo konvèti pou afichaj.

| Paramèt ou | Sa ou wè |
|---|---|
| Metrik | 12.0 mm |
| Enperyal (US) | 0.47 in |

## Inite ki pa janm chanje

Gen kèk inite ki estanda entènasyonal epi yo afiche menm jan kèlkeswa lokal ou a:

| Mezi | Inite | Poukisa |
|---|---|---|
| Presyon barometrik | hPa | Estanda meteyorolojik entènasyonal |
| Direksyon / kap | ° (degre) | Konvansyon navigasyon inivèsèl |
| Radyasyon | µR/h | Inite dozimetri estanda |
| Kowòdone GPS | degre desimal | Estanda jeografik inivèsèl |
| Imidite, batri, imidite tè | % | Inivèsèl |
| Gwosè done ak vitès transfè | B, kB, MB, GB (desimal: 1 MB se 1,000,000 bayt) | Koresponn ak chif estokaj Android montre a; nimewo a li menm swiv fòma lokal ou a |

## Dat & Tan

Tout tanpon dat nan aplikasyon an — dènyèman tande, lè mesaj yo, jounal telemetri, aks graf yo — swiv preferans dat ak tan aparèy ou a.

| Paramèt | Sa li kontwole | Egzanp |
|---|---|---|
| **Tan 24 èdtan** | Fòma revèy | 14:30 vs 2:30 PM |
| **Fòma dat** | Lòd dat | 09/05/2026 vs 05/09/2026 |

Aplikasyon an itilize tou **tan relatif** kote sa fè sans — pou egzanp, "sa fè 5 min" oswa "sa fè 2 èdtan" nan lis node yo — ki otomatikman adapte nan lang aparèy ou a.

## Chanje sistèm mezi ou a

Pa defo aplikasyon an swiv aparèy ou a, epi sistèm mezi ou (metrik oswa enperyal) lye ak paramèt rejyon ou a:

1. Louvri **Paramèt Android → Sistèm → Lang & Rejyon**
2. Chanje **Rejyon** ou a
3. Tounen nan MT_SW — valè yo mete ajou touswit

Sou Android 16+, preferans **Sistèm mezi** nan tout sistèm nan ranplase rejyon an pou distans, vitès ak lòt mezi yo — men pa pou tanperati. Tanperati deside separe, epi sou Android 14+ ou ranplase l pou kont li anba **Preferans rejyonal → Tanperati**.

Se pa tout rejyon Anglè ki antyèman metrik. **Anglè (Wayòm Ini)** itilize mil ak pye pou distans, kidonk lis node a montre mil ak altitid nan pye. Pou distans metrik, mete paramèt **Inite** aplikasyon an sou Metrik (gade [Ranplase inite yo nan aplikasyon an](#ranplase-inite-yo-nan-aplikasyon-an)), oswa chwazi yon rejyon ki antyèman metrik tankou Anglè (Kanada), Anglè (Iland), oswa Anglè (Nouvèl Zelann).

Gen kèk telefòn ki pa ofri meni **Preferans rejyonal** nan tout epi yo montre sèlman Anglè (Etazini). Sou aparèy sa yo, itilize paramèt **Inite** aplikasyon an (gade [Ranplase inite yo nan aplikasyon an](#ranplase-inite-yo-nan-aplikasyon-an)).

### Ranplase inite yo nan aplikasyon an

Pa chak aparèy ka montre chak preferans — gen kèk konstriksyon fabrikan ki pa gen okenn preferans rejyonal, gen kèk ki ofri sèlman yon varyant Anglè, epi rejyon Wayòm Ini yo enperyal pou distans menm si ou ta pito li altitid nan
mèt. Pou ka sa yo aplikasyon an gen pwòp bouton li:

1. Nan MT_SW, louvri **Paramèt → Inite**
2. Chwazi **Defo sistèm**, **Metrik**, oswa **Enperyal**
3. Chak ekran mete ajou touswit — pa bezwen rekòmanse

**Defo sistèm** swiv paramèt rejyon ak mezi telefòn oswa òdinatè ou a. Fòse **Metrik** oswa **Enperyal** aplike sou
tout bagay, tanperati tou (metrik → °C, enperyal → °F), menm lè preferans rejyonal sistèm nan di lòt bagay. Paramèt sa a egziste sou Android ak Desktop tou de.

## Sijè ki gen rapò

- [Metrik Node](node-metrics) — kote tanperati, distans, ak valè kapteur yo parèt
- [Telemetri & Kapteur](telemetry-and-sensors) — kapteur ki pwodui mezi sa yo
- [Mezi & Fòmataj](../developer/measurement) — referans developè pou zouti fòmataj yo
- [Paramèt — Aparèy & Itilizatè](settings-radio-user) — konfig Ekran ki mete inite sou ekran pwòp node a
- [Konfig Ekran](https://meshtastic.org/docs/configuration/radio/display) — paramèt inite, revèy, ak bousòl pou ekran pwòp node a, sou meshtastic.org
