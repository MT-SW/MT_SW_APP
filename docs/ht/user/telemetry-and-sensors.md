---
title: Telemetri & Kapteur
parent: Gid Itilizatè
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetri & Kapteur

Node mesh yo ka ranmase epi pataje done kapteur atravè rezo mesh la. Telemetri pèmèt node ki gen kapteur difize enfòmasyon anviwònman, pouvwa, ak sante aparèy la, ki vizib sou ekran detay node a epi anrejistre sou tan.

## Telemetri aparèy

Tout node mesh rapòte telemetri aparèy debaz:

| Metrik | Deskripsyon | Plaj tipik |
|--------|-------------|---------------|
| Nivo batri | Pousantaj chaj | 0–100% |
| Vòltaj | Vòltaj batri | 3.0–4.2V (LiPo) |
| ChUtil | % tan nan lè lokal ki itilize | 0–100% |
| AirUtil | % dènyè èdtan node a pase ap transmèt | 0–100% |
| Tan ki ap mache | Segonn depi dènye demaraj | Varye |

## Kapteur anviwònman

Kapteur anviwònman ki sipòte yo:

### Tanperati & Imidite

| Kapteur | Tanperati | Imidite | Presyon | Nòt |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Rekòmande tout-nan-yon |
| BME680 | ✓ | ✓ | ✓ | Ajoute rezistans gaz/IAQ |
| SHT31 | ✓ | ✓ | — | Gwo presizyon |
| MCP9808 | ✓ | — | — | Tanperati presi |
| LPS22 | — | — | ✓ | Presyon sèlman |

### Kalite lè

| Kapteur | Metrik | Nòt |
|--------|--------|-------|
| BME680 | Rezistans gaz / IAQ | Konpoze òganik vole |
| PMSA003I | PM1.0, PM2.5, PM10 | Gade [Metrik Kalite Lè](#air-quality-metrics) |
| SEN55 | PM, VOC, NOx, Tanperati, Imidite | Miltikapteur. Endèks VOC ak NOx li yo parèt kòm kat ak seri graf |
| SEN6x | PM, CO₂, Tanperati, Imidite | Rejis estati li toujou ekspòte; lè li rapòte yon pànn (vantilatè, RH&T, gaz, CO₂, HCHO oswa PM), non pànn yo parèt kòm yon kat Estati Kapteur ak sou chak antre jounal Kalite Lè |

### Tè

| Metrik | Inite | Nòt |
|--------|------|-------|
| Tanperati tè | °C / °F | Rapòte ansanm ak imidite tè a pa pwob tè yo |
| Imidite tè | % | Kontni dlo volimetrik |

De yo parèt kòm kat enfòmasyon sou ekran detay node a, akote lòt lekti anviwònman yo.

Chimi pwob tè ak sonde kalite dlo (pH, kondiktivite, salinite, NPK, oksijèn diskou, ORP, turbidite, nitrat, amonyòm, demann oksijèn, radyasyon solè) parèt kòm yon liy **Tè & Dlo** nan kat enfòmasyon sou ekran detay node a, yon fwa yon node rapòte nenpòt nan yo, epi li enkli nan ekspòtasyon baz done node yo. Li pa gen ekran graf oswa jounal, epi liy lan pa gen bouton demann.

### Limyè & UV

| Kapteur | Metrik |
|--------|--------|
| OPT3001 | Limyè ambyan (lux) |
| VEML7700 | Limyè ambyan (lux) |
| LTR390 | Endèks UV |

### Tan ak lòt lekti

| Metrik | Inite | Kote li parèt |
|--------|--------|------------------|
| Vitès van | km/h oswa mph | Kat ak graf. Kapteur yo rapòte mèt pa segonn; aplikasyon an konvèti pou koresponn ak paramèt inite ou a, epi graf la itilize menm inite ak kat la |
| Direksyon van, rafal, ak kalm | degre, km/h oswa mph | Lis ak chak lekti sou ekran Metrik Anviwònman an; pa trase sou graf |
| Lapli, dènyè èdtan an ak 24 dènyè èdtan yo | mm oswa in | Lis ak chak lekti sou ekran Metrik Anviwònman an; pa trase sou graf |
| Lapòt, frap nan dènyè èdtan an ak distans tanpèt la | kont, km oswa mi | Kat ak lis ak chak lekti sou ekran Metrik Anviwònman an; pa trase sou graf. Soti nan yon detektè AS3935. Distans tanpèt la toujou nan km oswa mi, paske detektè a rezoud sèlman kilomèt antye |
| Radyasyon | µR/h | Kat ak graf |
| Pwa | kg oswa lb | Kat sèlman — sèl chaj, tankou yon balans ruch |
| Distans | mm oswa in | Kat sèlman — nivo dlo, soti nan yon kapteur distans |
| Pwen larozè | °C oswa °F | Kat sèlman — kalkile apati tanperati ak imidite |
| Tanperati 1-Wire | °C oswa °F | Kat ak graf, jiska uit pwob style DS18B20 |
| Vòltaj ADC | V | Kat ak graf, jiska uit kanal analòg brit |

## Metrik Pouvwa

Node ki gen kapteur pouvwa seri INA ka rapòte:

| Metrik | Deskripsyon |
|--------|-------------|
| Vòltaj | Lekti vòltaj pou chak kanal |
| Kouran | Kouran pou chak kanal, an mA |

Ekran detay node a montre kat sèlman-pou-li pou chak kanal ki rapòte done, jiska uit. Itilize bouton tablo sou liy **Metrik Pouvwa** a pou louvri ekran graf la, ki lis yon pastiy pou chak kanal ki rapòte done — jiska uit — epi li trase sèl ou chwazi a. Chanje non yon kanal la, nan chan etikèt anba pastiy yo, pou bay li yon non tankou Solè oswa Batri. Pa gen lekti watt separe; aplikasyon an trase vòltaj ak kouran, epi li pa kalkile pouvwa ak yo.

Itil pou siveye chaj solè oswa sante batri sou node lwen yo.

## Konfigire telemetri

1. Ale nan **Paramèt → Konfigirasyon modil → Telemetri**.
2. Chak gwoup metrik gen pwòp bouton on/off ak pwòp entèval li:
   - **Metrik Aparèy** — batri, vòltaj, tan ki ap mache, ChUtil, ak AirUtil. Bouton li, **Difize Metrik Aparèy**, parèt sèlman sou mikwojisyèl 2.7.13 ak pi ta. Lè li etenn, node a sispann difize metrik sa yo sou mesh la men li toujou voye yo nan aplikasyon konekte a; sou ansyen mikwojisyèl ou ka chanje entèval la men ou pa ka sispann difizyon an
   - **Metrik Anviwònman** — tanperati, imidite, presyon ak lòt lekti kapteur yo
   - **Metrik Kalite Lè** — lekti patikil ak CO₂
   - **Metrik Pouvwa** — lekti vòltaj ak kouran pou chak kanal

   Anviwònman gen yon bouton siplemantè, **Montre sou ekran aparèy la**, pou montre lekti li yo sou ekran pwòp node a, epi **Afiche Fahrenheit** pou montre tanperati yo la an Fahrenheit. Pouvwa gen **Ekran Pouvwa** pou menm objektif la.

### Chwazi yon entèval

Sa yo se valè nominal, pa orè fiks. Sou yon mesh ki okipe anpil, mikwojisyèl la otomatikman bese pousantaj li pou entèval ki pi long selon konbyen node ki an liy, kidonk ou pa bezwen ajiste yo ak men pou gwosè mesh la. Ogmante yo entansyonèlman sèlman pou konsève batri.


## Metrik Kalite Lè

Node ki gen kapteur patikil matyè oswa CO₂ rapòte done kalite lè:

| Metrik | Inite | Deskripsyon |
|--------|------|-------------|
| PM1.0 | µg/m³ | Patikil matyè ultra-fin |
| PM2.5 | µg/m³ | Patikil matyè fin |
| PM10 | µg/m³ | Patikil matyè gwo |
| Endèks VOC | 1–500 | Konpoze òganik vole, soti nan yon Sensirion SGP40, SGP41 oswa SEN5x |
| Endèks NOx | 1–500 | Oksid nitwojèn, soti nan yon Sensirion SGP41 oswa SEN5x |
| CO₂ | ppm | Konsantrasyon gaz kabonik |

Kapteur CO₂ tankou SCD4x rapòte tou pwòp tanperati ak imidite yo, ki parèt akote lekti ki anwo yo. Soti nan istorik PM2.5 aplikasyon an fè plis pase sa epi li kalkile yon valè **EPA NowCast AQI**.

Lekti CO₂ a gen koulè selon gravite (Bon → Fatige → Pòv → Danjere → Evakye). Gade [Metrik Node — Kalite Lè](node-metrics#air-quality-metrics) pou bann ppm egzak yo, koulè yo, ak detay AQI yo.

Done kalite lè ka wè kou kat enfòmasyon sou ekran detay node a, trase sou tan, epi ekspòte nan CSV.

## Gade telemetri

1. Ale nan **Node yo** epi chwazi yon node.
2. Seksyon **Telemetri** a lis yon liy pou chak kalite metrik — Aparèy, Anviwònman, Kalite Lè, Pouvwa, Lame, PAX, ak rès yo — kèlkeswa si node sa a rapòte li oswa non. Yon liy ranpli ak lekti, epi li grandi yon bouton tablo, yon fwa node sa a voye kalite telemetri sa a. Yon liy vid vle di pa gen anyen ki rive, pa sèlman kapteur la manke. **Tè & Dlo** se eksepsyon an: liy li parèt sèlman apre node a rapòte lekti tè oswa dlo.
3. Itilize bouton tablo sou yon liy pou louvri istorik metrik sa a, kote ou ka chwazi yon peryòd tan. Ekran Aparèy, Anviwònman, Kalite Lè, Pouvwa, Kalite Siyal, ak Pozisyon yo ekspòte tou lekti yo kòm CSV.

![Ekran detay node ak meni aksyon tablo telemetri ouvè](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Rezoud pwoblèm

- **Pa gen done anviwònman ki parèt?** Node lwen an bezwen yon kapteur fizik konekte (pou egzanp BME280 sou I2C). Telemetri aparèy la (batri, tan ki ap mache) disponib toujou, men metrik anviwònman mande materyèl.
- **Lekti ki vye?** Tcheke entèval rapò a — entèval ki trè long (7200s+) vle di done mete ajou raman. Verifye tou si node lwen an toujou an liy.
- **Konfli kapteur sou bis I2C?** Gen kèk kapteur ki pataje adrès I2C. Si ou gen plizyè kapteur sou menm bis la, tcheke si gen konfli adrès nan sòti debug seri node a.

## Sijè ki gen rapò

- [Metrik Node](node-metrics) — wè done telemetri sou ekran detay node a
- [Paramèt — Modil & Administrasyon](settings-module-admin) — konfigirasyon modil telemetri a
- [Inite & Lokal](units-and-locale) — inite afichaj tanperati ak presyon
