---
title: Metrik Node
parent: Gid Itilizatè
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metrik Node

Ekran detay node a bay telemetri ak metrik konplè pou chak node sou mesh ou a.

## Gade metrik yo

1. Ale nan **Node yo**.
2. Tape node ou vle enspekte a.
3. Defile jouk seksyon **Telemetri** epi jwenn kategori ou vle a — **Kalite Siyal**, **Metrik Aparèy**, **Metrik Anviwònman**, **Metrik Kalite Lè**, **Metrik Pouvwa**, **Pozisyon**, ak rès yo.
4. Tape bouton rafrechi sou yon liy pou mande node a yon nouvo lekti. Bouton tablo akote l louvri istorik kategori sa a, epi li parèt yon fwa node a fin rapòte kalite telemetri sa a.

![Detay node — aparèy lokal](../../assets/screenshots/nodes_detail_local.png)

Liy **Pozisyon** a louvri pou montre done lokalizasyon pou node ki pataje GPS:

![Kontni pozisyon nan liy lan](../../assets/screenshots/nodes_position.png)

> ℹ️ **Nòt:** Metrik yo disponib sèlman lè node lwen an rapòte yo. Metrik yo mete ajou nan entèval konfigire sou paramèt telemetri chak node.

## Metrik Aparèy

Enfòmasyon debaz sou fonksyonman ki rapòte pa chak node:

| Metrik | Deskripsyon |
|--------|-------------|
| Nivo batri | Pousantaj batri aktyèl la |
| Vòltaj | Lekti vòltaj batri a |
| ChUtil | Pousantaj tan nan lè lokal ki itilize |
| AirUtil | Pousantaj dènyè èdtan node sa a pase ap transmèt |
| Tan ki ap mache | Tan depi dènye rekòmansman |

Metrik Aparèy pa gen kat sou ekran detay node a. Itilize bouton tablo sou liy li a pou louvri ekran Metrik Aparèy la, kote nivo batri, vòltaj, ChUtil, ak AirUtil trase sou tan epi chak lekti — tan ki ap mache tou — parèt ak tanpon dat li anba. Chwazi yon peryòd tan anlè ekran an, epi itilize ikòn sove nan bar aplikasyon an pou ekspòte istorik ki wè a kòm CSV.

Graf, lis ak ekspòtasyon telemetri yo kouvri 10 000 dènye lekti jounal pakè a sere pou yon nœud. Pase sa, **Tout** di sa anba peryòd yo.

> 💡 **Konsèy:** Kote yon kategori montre kat (Anviwònman, Kalite lè ak Pouvwa), kenbe yon kat piske w tape l pou kopye valè li nan prese-papye a. Sou yon ekran graf, pensé pou zoom sou aks tan an. Yon kase nan yon liy vle di nœud la te rete trankil pi lontan pase dabitid, e yon pwen se yon lekti ki gen kase de bò.

## Metrik Anviwònman

Done kapteur anviwònman (mande materyèl konpatib):

| Metrik | Egzanp kapteur |
|--------|-----------------|
| Tanperati | BME280, BME680, SHT31 |
| Imidite | BME280, BME680, SHT31 |
| Presyon barometrik | BME280, BMP280 |
| Rezistans gaz | BME680 |
| IAQ (Kalite Lè) | BME680 |

Mezi anviwònman yo grafike nan tan, yon graf pou chak inite, anpile: tanperati, imidite, presyon, ak chak lòt lekti nœud la rapòte yo jwenn pwòp graf yo, ak inite a sou aks Y la. Imidite ak imidite tè a varye de 0 a 100 %. Yon inite ki pa gen done pa gen graf. Rezistans gaz la mezire nan kΩ, e li rete etenn pandan nœud la rapòte IAQ, ki soti nan li. Tape chip li a pou montre l.

Endèks **IAQ (Kalite Lè Anndan)** BME680 a se yon sèl valè 0–500+ ki soti nan rezistans gaz, epi li montre kont yon echèl sèt bann. Chak bann gen yon koulè ak yon etikèt:

| IAQ | Etikèt |
|-----|-------|
| 0–50 | Eksètan |
| 51–100 | Bon |
| 101–150 | Yon ti polisyon |
| 151–200 | Polisyon modere |
| 201–250 | Gwo polisyon |
| 251–350 | Polisyon grav |
| 351 e pi wo | Polisyon ekstrèm |

Graf IAQ la koloré bann sa yo dèyè liy lan.

Sou ekran detay node a, kat **IAQ** a dirije lekti anviwònman yo. Li montre valè a ak etikèt bann li, tankou **120 (Yon ti polisyon)**, nan koulè bann lan, ak yon bar degradé ki make kote valè a tonbe sou echèl la. Tape li pou louvri lejann lan.

![Lejann IAQ ki bay lis sèt bann yo ak koulè yo](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Konsèy:** Metrik anviwònman mande yon kapteur ki konekte ak node lwen an. Se pa tout node ki rapòte done anviwònman. Gade [Telemetri & Kapteur](telemetry-and-sensors) pou yon lis konplè kapteur ki sipòte yo.

## Metrik Kalite Lè

Kalite Lè se yon vi metrik espesyal pou node ki gen yon kapteur patikil, endèks gaz oswa CO₂. Li **separe de lekti IAQ BME680 la** ki lis anba Metrik Anviwònman — IAQ se yon sèl endèks ki soti nan rezistans gaz, pandan vi Kalite Lè a trase mezi patikil, VOC, NOx ak CO₂ yo.

Endèks yo parèt premye, apre sa CO₂, epi apre lekti patikil brit yo: AQI, Endèks VOC, Endèks NOx, CO₂, PM2.5, PM1.0, PM10.

| Metrik | Inite | Deskripsyon |
|--------|------|-------------|
| AQI | Endèks EPA | AQI EPA **NowCast** kalkile soti nan istorik PM2.5 resan node a, ak yon etikèt grav ki gen koulè ak yon bar degradé. Lekti yo mwayen pa èdtan revèy, jan EPA fè, epi AQI a parèt pandan 2 sou 3 dènye èdtan revèy yo gen yon lekti. |
| Endèks VOC | 1–500 | Endèks VOC Sensirion (SGP40, SGP41, SEN5x): **Nòmal** jiska 100, **Modere** jiska 250, **Wo** jiska 400, **Trè Wo** pi wo, ak yon bar degradé |
| Endèks NOx | 1–500 | Endèks NOx Sensirion (SGP41, SEN5x): **Nòmal** jiska 20, **Modere** jiska 150, **Wo** jiska 300, **Trè Wo** pi wo, ak yon bar degradé |
| CO₂ | ppm | Konsantrasyon gaz kabonik |
| PM2.5 | µg/m³ | Patikil matyè jiska 2.5 mikron |
| PM1.0 | µg/m³ | Patikil matyè jiska 1.0 mikron |
| PM10 | µg/m³ | Patikil matyè jiska 10 mikron |
| Tanperati CO₂ | °C / °F | Tanperati kapteur CO₂ a menm rapòte (pou egzanp SCD4x) |
| Imidite CO₂ | % | Imidite relatif kapteur CO₂ a rapòte |

Lekti CO₂ yo gen koulè selon gravite yo, pou ou ka li kalite lè a dapre yon sèl gade. Mòd nwa a itilize nyans ki pi klè nan menm koulè yo:

| Bann | Echèl CO₂ (ppm) | Koulè |
|------|-----------------|-------|
| Bon | < 1000 | Vèt |
| Fatige | < 2000 | Anm |
| Pòv | < 5000 | Oranj |
| Danjere | < 30000 | Wouj |
| Evakye | ≥ 30000 | Wouj fonse |

![Lekti kalite lè ak gravite CO₂ kode ak koulè](../../assets/screenshots/node-metrics_air_quality.png)

Liy **Metrik Kalite Lè** a toujou lis sou ekran detay node a; bouton tablo li parèt yon fwa node a fin rapòte telemetri kalite lè. Soti nan vi Kalite Lè a ou ka:

- Chwazi yon **peryòd tan** pou graf yo. Lekti patikil yo pataje yon sèl aks ki ajiste pou lekti zewo rete vizib, epi CO₂ gen pwòp aks li sou bò dwat pou li pa ka aplati yo.
- Filtre ak **chip mezi yo** — se sèlman mezi ki gen done ki parèt. Pandan jounal la gen yon AQI, graf la kòmanse ak endèks yo ak CO₂, e lekti patikil yo rete andeyò graf la ak andeyò antre jounal ki gen AQI. Lè AQI, VOC, NOx oswa CO₂ sèl sou graf la, bann gravite yo koloré background lan. Yon chip ou mete sou oswa etenn rete konsa pwochen fwa ou louvri vi a; chip légend graf Anviwònman an fonksyone menm jan an.
- Tape kat **AQI**, **Endèks VOC** oswa **Endèks NOx** sou ekran detay node a pou louvri lejann li.
- **Rafrechi / mande** telemetri kalite lè ki pi resan an.
- **Ekspòte nan CSV** pou analiz nan yon fèy kalkil.

Gade [Telemetri & Kapteur](telemetry-and-sensors) pou materyèl kalite lè ki sipòte yo.

## Kalite Siyal

Enfòmasyon sou kalite siyal LoRa a:

| Metrik | Deskripsyon |
|--------|-------------|
| SNR | Rapò Siyal-a-Bri (pi wo se pi bon) |
| RSSI | Endikatè Fòs Siyal Resevwa (pi pre 0 se pi bon) |
| Plansè bri | Bri RF lokal anba a an dBm (pi negatif se pi trankil) |

### Referans kalite siyal

Kalite siyal evalye apati **SNR kont plansè demodilasyon preset modem LoRa aktif la**, pa apati seyil fiks — yon SNR bay de bagay diferan sou preset diferan (pou egzanp, −16 dB evalye Bon sou Long Fast men Pa gen sou Short Fast). Lè RSSI ak yon lekti plansè bri disponib tou de, aplikasyon an evalye diferans yo tou kont limit preset la epi li itilize evalyasyon ki pi mal la. Si non, RSSI se sèlman pou afichaj. Nan tablo a, *limit* se limit SNR preset la.

| Kalite | Kritè |
|---------|----------|
| Bon | SNR pi wo pase limit preset la |
| Pase pas | mwens pase 5.5 dB anba limit la |
| Pòv | 5.5 dB a 7.5 dB anba limit la |
| Pa gen | plis pase 7.5 dB anba limit la |

Gade [Konprann Mèt Siyal la](signal-meter) pou eksplikasyon konplè a.

Estatistik lokal soti nan nœud ki konekte ou a parèt tou nan Kalite siyal la lè yo disponib. Jounal sa yo gen nivo bri, konte trafik, konte relè, kantite nœud ki en liy, ak tan ki pase depi li limen. Graf nivo bri a itilize yon liy referans an pwentiyé nan −85 dBm pou ede idantifye yon anviwònman RF ki okipe. Lè yo grafike SNR, liy etikèt yo make kote evalyasyon Bon, Pasab ak Move yo kòmanse pou preset LoRa ou a.

- **Mande** — mande node konekte a yon nouvo rapò telemetri Statistik Lokal
- **Efase** — retire jounal Statistik Lokal yo pou node sa a
- **Sove** — ekspòte istorik Statistik Lokal ki wè a kòm CSV

## Metrik Pouvwa

Telemetri jesyon pouvwa (mande kapteur INA oswa materyèl konpatib):

| Metrik | Deskripsyon |
|--------|-------------|
| Vòltaj | Lekti vòltaj pou chak kanal |
| Kouran | Kantite kouran pou chak kanal, an milyanpè |

Ekran detay node a montre yon kat pou chak kanal ki rapòte done, jiska uit, anba non ou bay kanal la oswa **Kanal** *N*. Yon kanal ki rapòte sèlman vòltaj oswa sèlman kouran montre sèlman lekti sa a. Bouton tablo sou liy **Metrik Pouvwa** a louvri ekran graf la. Li lis yon pastiy pou chak kanal ki rapòte done, jiska uit, epi li trase sèl ou chwazi a. Itilize chan etikèt anba pastiy yo pou bay yon kanal yon non pa ou, tankou Solè oswa Batri. Aplikasyon an pa kalkile yon valè watt ak vòltaj ak kouran.

## Traceroute

Traceroute montre chemen yon mesaj pran nan mesh la:

1. Soti nan seksyon **Telemetri** ekran detay node a, tape bouton rafrechi sou liy **Traceroute** a. Ou pa ka trace node pa ou a. Aplikasyon an voye pi plis yon traceroute chak 10 segonn, nenpòt kote, epi **Trace Route** nan meni tape-epi-kenbe lis node yo pataje refwadisman sa a.
2. Aplikasyon an voye yon demann traceroute bay node sib la. Demann lan li **Ap tann repons** nan istorik la jouk li estabilize.
3. Rezilta yo montre chak hop ak SNR li.

Sèk ki sou bouton traceroute a montre kantite segonn ki rete anvan demann swivan an pèmèt, epi **Trace Route** nan lis node yo li **Trace Route nan** *N* **s** pandan menm tan an ap tann.

### Li rezilta Traceroute yo

Yon traceroute se yon vwayaj aller-retou, kidonk chak rezilta sove pote yon kantite hop nan chak direksyon, **Hop Avan** ak **Hop Retou**, plis tan **Aller-Retou** an segonn. Yon rezilta make **Dirèk** rive nan sib la san okenn relè nan mitan. Tape yon rezilta pou li chemen ki trase vè destinasyon an ak chemen ki trase tounen vè ou, ak SNR chak hop. Vi sa a ofri **Gade sou kat**, ki trase menm chemen an ak chemen ki vè destinasyon an plen ak chemen ki tounen vè ou a tirete, pou tout tan node kòmansman ak destinasyon an tou de te pataje yon pozisyon.

Yon relè ki pa t anrejistre tèt li nan chemen an parèt kòm **Hop enkoni**, ak yon relè ke node ou a pa gen dosye sou li parèt kòm ID node li, tankou `!a1b2c3d4`. Yon hop ki node li te tande dènyèman sou MQTT make `(MQTT)`.

Istorik la kenbe tou traceroute ke aplikasyon sa a pa t mande yo:

- **Obsève** make yon repons de node sa a bay yon demann ki te fèt yon lòt kote, tankou yon ki te kòmanse nan ekran node pa ou a. Li gen konte hop men pa gen tan aller-retou, epi pwen li yo sou graf la se sèk vid.
- **Trase pa** *node* make yon traceroute ke node sa a te fè pou ou. Li montre chemen ki rantre a ak SNR chak hop, men pa gen chemen retou, pa gen tan aller-retou, ak pa gen kat, epi li rete deyò graf la.

Yon rezilta make **Pa gen repons** vle di sib la pa reponn nan dis minit, oswa mesh la rapòte ke demann lan pa ka livre. Sib la ka andeyò distans, dòmi, oswa konfigire pou pa reponn. Tann refwadisman 10 segonn lan fini epi eseye ankò; si li kontinye echwe, voye yon mesaj dirèk davans pou konfime si node a rive nan tout.

Yon rezilta make **Limite pousantaj** vle di node ou a refize demann lan paske li voye yon traceroute chak 10 segonn. Tann refwadisman an epi eseye ankò.

## Jounal Pozisyon

Bouton tablo sou liy **Pozisyon** a louvri istorik pozisyon node a: chemen li sou yon kat, ak yon lis chak rapò pozisyon ak latitid, longitid, satelit ki vizib, altitid, vitès, direksyon, ak tanpon dat. Nan bar aplikasyon an ou ka:

- **Ekspòte GPX** pou sove chemen an kòm yon fichye GPX. Rapò ki pa gen yon fiks GPS yo pa enkli.
- Sove lis la kòm CSV.
- **Efase** chemen anrejistre a, apre yon konfimasyon. Sa pa ka anile.
- Mande yon node lwen yon nouvo pozisyon.

## Enfòmasyon Vwazen

Montre ki node yon node bay ka tande dirèkteman, sa ki itil pou konprann topoloji mesh la. Liy **Enfòmasyon Vwazen** a parèt yon fwa lis vwazen node sa a rive nan aplikasyon an, oswa pandan modil la limen pou node ou konekte a. Jounal li trase kantite vwazen ak SNR mwayen chak rapò, epi li lis chak rapò ak chak demann ki pa t resevwa repons. Gade [Dekouvèt Mesh Lokal](discovery#enfòmasyon-vwazen) pou limen modil la.

## Metrik Lame

Nœud ki kouri MT_SW sou yon lame Linux, tankou yon Raspberry Pi, rapòte sante lame a pwòp tèt li: memwa lib, espas disk lib, mwayèn chaj pou yon, senk ak kenz minit, ak konbyen tan lame a ap mache. Yon bann chaj plen a yon chaj 1.00. Liy **Metrik lame** a toujou la; bouton graf li a parèt apre yon nœud rapòte yo.

## Metrik PAX

Yon node ki fè mache modil konteur PAX la rapòte konbyen aparèy Wi-Fi ak Bluetooth li te wè tou pre, kòm yon estimasyon gwosè foul, epi li trase de kont yo ansanm ak total yo. Liy **Metrik PAX** a toujou lis; bouton tablo li parèt yon fwa yon node fin rapòte yo. Kont yo se pou aparèy, pa pou moun.

## Sijè ki gen rapò

- [Node yo](nodes) — lis node, filtraj, ak triye
- [Telemetri & Kapteur](telemetry-and-sensors) — kapteur ki sipòte yo ak konfigirasyon
- [Mèt Siyal](signal-meter) — kijan kalite siyal kalkile apati SNR ak RSSI
- [Dekouvèt Mesh Lokal](discovery) — detay traceroute ak enfòmasyon vwazen
- [Inite & Lokal](units-and-locale) — fòma afichaj tanperati, distans, ak vitès
