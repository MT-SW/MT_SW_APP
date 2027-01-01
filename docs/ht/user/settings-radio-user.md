---
title: Paramèt — Aparèy & Itilizatè
parent: Gid Itilizatè
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Paramèt — Aparèy & Itilizatè

Konfigire idantite itilizatè node ou a, rejyon ak paramèt LoRa yo, konpòtman pozisyon ak kouran an, koneksyon rezo ak Bluetooth, ak paramèt sekirite yo.

## Ki jan ekran sa yo mache

Tout bagay isit la nan ekran **Paramèt**. **Itilizatè**, **LoRa**, **Kanal** ak **Sekirite** yo lis dirèkteman la, anba **Konfigirasyon**. **Aparèy**, **Pozisyon**, **Kouran**, **Rezo**, **Ekran** ak **Bluetooth** yo yon nivo pi ba, anba **Paramèt → Konfigirasyon aparèy**.
**Rezo** parèt sèlman sou node ki gen Wi-Fi oswa Ethernet, ak **Bluetooth** sèlman sou node ki gen Bluetooth.

Chan **Chèche paramèt** ki anlè ekran **Paramèt** la jwenn yon paramèt pa non li, deskripsyon li, oswa yon tèm ki gen rapò tankou *ttl* pou **Limit Hop**. Lè ou chwazi yon rezilta, li louvri ekran ki gen paramèt la, defile jouk li, epi klere li pou yon ti moman. Pandan ou administre yon node lwen, rezilta yo kite deyò paramèt pwòp aplikasyon telefòn sa a.

San okenn node konekte, ekran yo louvri toujou epi yo montre paramèt ki te li dènyèman nan node pa ou a, anba liy *Konekte ak yon aparèy pou chanje paramèt sa yo.* Kontwòl yo rete dezaktive jouk yon node konekte.

Paramèt yo itilize kontwòl estanda — lis deroulant, bouton on/off, ak glisyè:

| Kontwòl | Kaptire ekran |
|---------|------------|
| Lis deroulant | ![Yon paramèt lis deroulant, louvri pou montre lis opsyon li yo](../../assets/screenshots/settings_dropdown.png) |
| Bouton on/off | ![Yon paramèt bouton on/off nan pozisyon on](../../assets/screenshots/settings_switch.png) |
| Glisyè | ![Yon paramèt glisyè ak valè nimerik aktyèl li montre](../../assets/screenshots/settings_slider.png) |

## Paramèt Itilizatè

### Pwofil Itilizatè

Sou **Paramèt → Itilizatè**. Ekran an montre tou **ID Node** ak **Modèl materyèl** sèlman pou li.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Lisans radyo amatè (Ham) | Limen si ou gen yon lisans radyo amatè. Limen li pase dabò nan yon fenèt konfimasyon, paske mòd ak lisans retire kle chifreman kanal yo epi voye tout trafik kòm tèks klè. Sou mikwojisyèl ki siyen pake yo, rezime an ajoute ke yon NodeInfo siyen mare apèl ou ak kle node ou a san prouve ke ou gen lisans la, epi ke siyen detekte chanjman men li pa fè trafik prive ni arete repetisyon. Sou node pa ou a, apre sa li chanje etikèt **Non long** an **Apèl** (jiska 7 karaktè) epi ajoute yon **Non long** separe, opsyonèl, ki mete dèyè apèl la. Sou administrasyon lwen, chan an rete **Non long** | Etenn |
| Non long | Non node ou a difize. Jiska 24 bayt sou mikwojisyèl 2.8 oswa pi resan, ak 39 sou ansyen mikwojisyèl. Pou chanje non yon lòt node sèlman sou aparèy sa a, gade [Non afichaj yo](nodes#non-afichaj-yo) | Mete pa mikwojisyèl la |
| Kout non | Jiska kat karaktè | Mete pa mikwojisyèl la |
| Mesaj Estati | Yon kout estati piblik an tèks lib ke lòt node yo montre akote node ou a, jiska 80 bayt, efase ak **✕** nan chan an. Node a difize li sou mesh la lè ou chanje li epi ankò chak 12 èdtan. Mande mikwojisyèl 2.7.20 oswa pi resan, epi li absan sou lòt yo | Vid |
| Pa ka resevwa mesaj | Make node a kòm san sipèvizyon oswa enfrastrikti, yon sèl ke pesonn pa dwe eseye voye mesaj. Aplikasyon sa a montre li ak yon ikòn nan lis node yo. Mande mikwojisyèl 2.6.9 oswa pi resan pou chanje li | Etenn |

### Aplike chanjman yo

Pye paj la parèt tousuit lè ou chanje yon bagay. **Jete** efase chanjman an, epi lòt bouton an ekri li sou node a: li li **Sove & rekòmanse** sou ekran yo mikwojisyèl la aplike ak yon rekòmansman — Pozisyon, Rezo, Bluetooth, Sekirite, ak pifò ekran modil yo — epi **Sove** pou tout lòt bagay.

Mesaj estati a sove ak menm **Sove** a, men li pa janm rekòmanse node a — epi, tankou rès ekran sa a, ou ka modifye li sou yon node lwen ke ou administre. Pou node pa ou a gen yon rakousi pandan li konekte: tape epi kenbe node ou a nan [lis node yo](nodes.md) epi chwazi **Mete estati ajou**. Ansyen mikwojisyèl ak yon node ki pa konekte pa gen rakousi — chan an tèt li rete chemen an pou antre.

## Konfig Aparèy

Sou **Paramèt → Konfigirasyon aparèy → Aparèy**. Paramèt sa yo fikse wòl node a sou mesh la ak konpòtman materyèl lokal li.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| GPIO Bouton / GPIO Bip | Avanse: ki pin bouton itilizatè a ak bip PWM a konekte ak yo | 0 (defo tablo a) |
| Wòl Aparèy | Konpòtman node: **Kliyan**, **Kliyan Silans**, **Kliyan Kache**, **Baz Kliyan**, **Routeur**, **Routeur Ta**, **Tracker**, **Kapteur**, **TAK**, **TAK Tracker**, oswa **Pèdi ak Jwenn**. Deskripsyon wòl chwazi a parèt anba chan an. Lè ou chwazi **Routeur** oswa **Routeur Ta**, yon fenèt louvri kote ou konfime ke ou li gid wòl aparèy la anvan **Aksepte** vin aktif | Kliyan |
| Dezaktive batman kè LED | Kontwole LED estati k ap klinyen an. Malgre etikèt la, bouton an limen lè LED a klinyen | Limen (LED klinyen) |
| Doub klik kòm bouton | Trete yon doub klik sou yon akselewomèt ki sipòte kòm yon peze bouton | Etenn |
| Entèval difizyon enfòmasyon node | Konbyen fwa node a re-anonse tèt li. Yon lis deroulant ak entèval fiks: **Pa fikse**, apre sa 3 a 72 èdtan | 3 èdtan |
| Mòd re-difizyon | Ki pake node a relè: **Tout**, **Tout sof dekodaj**, **Sèlman lokal**, **Sèlman konnen**, **Okenn**, oswa **Sèlman Core Portnums**. Deskripsyon mòd chwazi a parèt anba chan an. **Okenn** pa pèmèt ak wòl Routeur yo | Tout |
| Zòn tan | Chèn zòn tan POSIX pou dat sou ekran node a ak nan jounal li. **Itilize zòn tan aparèy sa a** mete l soti nan telefòn oswa òdinatè ki fè aplikasyon an mache, epi **✕** efase l | Vid |
| Triple klik Ping Ad Hoc | Voye yon pozisyon sou kanal prensipal la lè yo trip-klike bouton itilizatè a | Limen |

## Konfig LoRa

Sou **Paramèt → LoRa**. Paramèt sa yo deside kote ak kijan node a transmèt. Rejyon, preset ak paramèt modem manyèl yo sou kat **Opsyon**. Lòt yo sou **Avanse**.

> ⚠️ **Enpòtan:** Travay san rejyon kòrèk ka vyole règleman radyo lokal yo. Gade [gid konfigirasyon rejyon an](https://meshtastic.org/docs/getting-started/initial-config) sou meshtastic.org pou detay yo.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Lajè bann (kHz) | Sèlman mòd manyèl: lajè bann kanal la nan kHz, tape dirèkteman. Sou rejyon 2.4 GHz aplikasyon an ofri yon lis lajè bann node ou a sipòte olye, ki kòmanse ak **Defo (812.5 kHz)**. Yon valè ki sere ki pa sou lis sa a parèt kòm *Pa sipòte* epi bloke sove jouk ou chwazi yon sèl ki sipòte | Soti nan preset |
| To kodaj | Sèlman mòd manyèl: 5 a 8, denominatè 4/n. Plis redondans koute plis tan an lè | Soti nan preset |
| Ranplase to kodaj | Sèlman mòd preset, mikwojisyèl 2.7.18 oswa pi resan: leve to kodaj preset la pou plis koreksyon erè pandan li kenbe lajè bann ak faktè gwoup li. Se sèlman to ki pi wo pase pwòp to preset la yo ofri, epi yon preset ki deja nan 4/8 pa gen okenn. Node sou menm preset yo toujou tande youn lòt, men chak pake pran plis tan nan lè epi itilize plis nan sik devwa a. Chanje pou yon preset ki deja satisfè ranplasman an reyinisyalize li nan defo preset la | Defo preset |
| Ranplase Frekans | Ranplase frekans operasyon kalkile a nèt, nan MHz. Li pa ajiste valè kalkile a. Pandan li se 0, chan an montre frekans kalkile a ak **Otomatik** akote | 0 (itilize kalkile) |
| Slot Frekans | Ki slot nan bann rejyon an pou itilize. Nan 0 rejyon an chwazi slot la, anjeneral dapre non kanal prensipal la, epi chan an montre slot sa a ak **Otomatik** akote | 0 (otomatik) |
| Limit Hop | Konbyen fwa yon mesaj ka repete anvan li sispann transmèt, 0 a 7 | 3 |
| Ignore MQTT | Jete pake ki te rive nan MQTT olye de nan lè a. Mikwojisyèl la limen sa pou ou chak fwa ou chwazi yon rejyon ki gen limit sik devwa — bann EU yo, Tayland, ak Ikrèn 433 | Etenn, jouk ou chwazi yon rejyon ak limit sik devwa |
| OK pou MQTT | Pèmèt pake ou yo transmèt sou MQTT pa pòtay yo | Etenn |
| Ranplase Sik Devwa | Inyore limit sik devwa rejyon an. Ilegal nan pifò rejyon; limen l sèlman kote lisans ou pèmèt | Etenn |
| Vantilatè PA dezaktive | Etenn vantilatè amplifikatè pouvwa a. Montre sèlman sou materyèl ki gen youn | Etenn |
| Preset yo | Konpwomi ant vitès ak distans, lis pa non konplè tankou **Long Range - Fast**. Gade [Preset modem yo](#preset-modem-yo) | Long Fast. Lè yon node sou mikwojisyèl 2.8 oswa pi resan mete premye fwa nan rejyon Etazini, aplikasyon an chwazi Long Turbo |
| Rejyon | Rejyon règleman pou bann frekans yo. Ou dwe mete sa anvan transmisyon. Sou mikwojisyèl 2.8 oswa pi resan, premye rejyon ou mete a kreye tou kle idantite node a epi bay li yon nouvo nimewo node | Pa mete (dwe konfigire) |
| Gain RX ranfòse | Gain resepsyon siplemantè sou radyo SX126x; li koute yon ti kouran | Limen |
| Faktè Gwoupe | Sèlman mòd manyèl: 5 a 12. Pi wo gwoupe pi lwen men pi dousman. Sou radyo SX127x (RF95) mikwojisyèl la pa aksepte 5 oswa 6 epi li itilize 11 olye | Soti nan preset |
| Transmisyon aktive | Etenn sa fè node a resevwa sèlman | Limen |
| Pouvwa transmisyon | An dBm. 0 itilize pi gwo pouvwa legal pou rejyon an, sa ki konvni pou pifò node yo | 0 (maksimòm rejyon) |
| Mòd transparan | Fè node a yon modem LoRa brit pou yon lòt pwogram tankou meshtasticd. Aplikasyon an mande ou konfime anvan ou limen l, paske mesaj, pozisyon, mizajou node ak administrasyon lwen sispann mache nan aplikasyon an pandan li limen. Ou ka chanje l sèlman sou node ou konekte a; yon node lwen ki limen l montre l sèlman pou li, paske administrasyon lwen pa rive jouk yon node nan mòd transparan. Mikwojisyèl ki pa sipòte l inyore paramèt la, epi sove a di sa. Gade [Mòd transparan](connections#mòd-transparan) | Etenn |
| Itilize Preset | Etenn li pou mete **Faktè Gwoupe**, **To kodaj** ak **Lajè bann** ak men olye pou pran yo nan preset modem lan | Limen |

Lis preset yo filtre tou pa sa rejyon ou pèmèt legalman, kidonk yon preset ki pèmèt nan yon rejyon pa parèt nan yon lòt. Chanje rejyon kapab konsa fè preset aktyèl ou vin ilegal — aplikasyon an repare l pou ou, li chanje pou defo pwòp rejyon an olye pou li kite yon paramèt ki pa itilizab nan plas. Lis rejyon yo menm filtre dapre sa mikwojisyèl ou a sipòte, kidonk rejyon ki ajoute nan 2.8 parèt sèlman sou 2.8 oswa pi ta, ansanm ak nenpòt rejyon node a deja mete.

Gen kèk rejyon ki se alokasyon radyo amatè ke operatè ki gen lisans sèlman ka itilize preset yo. Sou mikwojisyèl 2.8 oswa pi resan aplikasyon an konnen ki rejyon sa yo epi li grize tout lis **Preset yo** jouk **Lisans radyo amatè (Ham)** limen pou node ou ap konfigire a; tèks anba chan an di sa pandan li grize.

### Preset modem yo

Preset Lite, Narrow, Medium Turbo, ak Tiny mande mikwojisyèl 2.8 oswa pi resan — aplikasyon an kache yo sou ansyen node yo.

Tablo sa a itilize non kout yo. Lis **Preset yo** ekri chak youn nan lèt long, tankou **Long Range - Fast**, **Short Range - Turbo** ak **Lite - Slow**.

Valè **Limit SNR** yo negatif entansyonèlman. LoRa kapab dekode siyal *anba* nivo bri a, kidonk yon limit ki pi negatif vle di preset la tolere yon siyal ki pi fèb, ki pi bri (plis distans). Gade [Kijan Mèt Siyal la mache](signal-meter) pou eksplikasyon konplè a.

| Preset | Distans | Vitès | Limit SNR | Pi bon pou |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21.9 kbps | −7.5 dB | Vil dans ak liy vi; aplikasyon ki gen anpil done |
| Short Fast | ~3 km | 10.9 kbps | −7.5 dB | Katye iben; bilding nan kèk blòk |
| Short Slow | ~5 km | 6.25 kbps | −10 dB | Banlye distans kout; dansite bilding modere |
| Medium Fast | ~5 km | 3.52 kbps | −12.5 dB | Zòn banlye; dansite bilding modere |
| Medium Slow | ~8 km | 1.95 kbps | −15 dB | Banlye/riral; distans modere ak vitès pi dousman |
| Long Turbo | ~10 km | 1.34 kbps | −17.5 dB | Menm distans ak Long Fast men ak lajè bann 500 kHz; pi vit pou transfè |
| Long Fast | ~10 km | 1.1 kbps | −17.5 dB | **Itilizasyon jeneral (defo)** — distans ak vitès balanse |
| Long Moderate | ~20 km | 0.34 kbps | −17.5 dB | Riral ak kèk teren; itilizasyon detanzantan |
| Lite Fast | ~5 km | 1.76 kbps | −12.5 dB | Bann EU 866 MHz SRD (lajè 125 kHz); konparab ak Medium Fast |
| Lite Slow | ~10 km | 0.98 kbps | −15 dB | Bann EU 866 MHz SRD (lajè 125 kHz); konparab ak Long Fast |
| Narrow Fast | ~5 km | 2.28 kbps | −7.5 dB | Bann EU 868 MHz (lajè 62.5 kHz); evite entèferans ak lòt aparèy |
| Narrow Slow | ~10 km | 1.30 kbps | −10 dB | Bann EU 868 MHz (lajè 62.5 kHz); konparab ak Long Fast |
| Medium Turbo | ~5 km | 7.0 kbps | −12.5 dB | Tankou Medium Fast men ak lajè bann 500 kHz; pa legal nan tout rejyon. Mande mikwojisyèl 2.8 oswa pi resan |
| Tiny Fast | ~10 km | 0.68 kbps | −7.5 dB | Bann radyo amatè ki limite lajè bann ki okipe; preset sa yo itilize 15.6 kHz. Mande mikwojisyèl 2.8 oswa pi resan, yon radyo SX126x oswa SX127x, ak yon TCXO ±5 ppm oswa pi bon |
| Tiny Slow | ~20 km | 0.33 kbps | −10 dB | Menm restriksyon bann ak Tiny Fast, distans pi long. Menm kondisyon mikwojisyèl, node, ak TCXO |
| Long Slow | ~30 km | 0.18 kbps | −20 dB | Pa itilize ankò. Toujou chwazib, men yo ka retire l nan yon mizajou mikwojisyèl pita |
| Very Long Slow | ~40+ km | 0.09 kbps | −20 dB | Pa itilize ankò. Mikwojisyèl 2.6.5 ak pi resan pa sipòte l ankò |

#### Chwazi yon preset modem

Preset modem kontwole konpwomi fondamantal ant **distans** ak **to done**:

- **Preset ki pi dousman** itilize plis gwoupe, sa ki fè siyal yo ka dekode nan nivo siyal ki pi fèb (limit SNR ki pi ba). Sa vle di distans ki pi long men mwens oktè pa segonn.
- **Preset ki pi vit** mete plis done nan chak transmisyon men yo bezwen yon siyal ki pi fò pou dekode.

**Konsèy pratik:**

- **Mesh vil (anpil node, distans kout):** Itilize **Long Fast** (defo) oswa **Short Fast**. Vitès ki pi wo vle di mwens anbouteyaj nan lè lè anpil node pataje kanal la.
- **Mesh riral/ti (ti kantite node, distans long):** Itilize **Long Moderate**. Distans enpòtan pi plis pase vitès lè node yo lwen youn de lòt.
- **Konfòmite règleman EU 866/868 MHz:** Itilize **Lite Fast**, **Lite Slow**, **Narrow Fast**, oswa **Narrow Slow** — yo optimize pou bann EU SRD/868 MHz ak lajè bann pi etwat.
- **Liy enfrastrikti fiks:** Itilize **Short Turbo** oswa **Long Turbo** pou liy pwen-a-pwen dedye ak bon antèn ak liy vi.
- **Anviwònman melanje:** Rete ak **Long Fast** — se defo kominote a epi li asire konpatibilite ak lòt moun nan zòn ou.

Tout node sou menm kanal la dwe itilize menm preset modem lan. Node ak preset ki pa matche pa ka kominike menm si yo pataje menm frekans ak menm kle chifreman.

Estimasyon distans nan tablo [Preset Modem yo](#preset-modem-yo) sipoze teren plat ak antèn modès. Avantaj wotè (sou tèt yon mòn, sou do kay) ogmante distans efikas la anpil. Yon Routeur byen plase ak Long Fast souvan ka pi bon pase yon node nan nivo tè ak Long Slow.

## Konfig Ekran

Sou **Paramèt → Konfigirasyon aparèy → Ekran**. Yo kontwole **ekran pwòp node a**, pa aplikasyon an.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Ore 12 | Montre revèy node a sou 12 èdtan olye de 24 | Etenn |
| Toujou pwen nò | Montre sèlman pou yon node sou mikwojisyèl ki pi ansyen pase 2.7.1, oswa pandan paramèt la toujou limen. Mikwojisyèl 2.7.1 ak pi resan inyore li: style bousòl la chwazi sou node a, nan meni **Bousòl** li | Etenn |
| Tèt an gra | Desine tèks tèt ekran an an gra | Etenn |
| Entèval Karousèl | Konbyen fwa node a ale nan pwochen ekran li pou kont li: **Pa fikse** (jamè), oswa 15 segonn a 15 minit | Pa fikse |
| Oryantasyon bousòl | Dekalaj rotasyon pou rozas bousòl la: **0°**, **90°**, **180°** oswa **270°**, chak ak yon varyant **Envèse** | 0° |
| Mòd ekran | Disposisyon ekran an: **Disposisyon ekran 128x64 defo**, **Optimize pou ekran 2 koulè**, **Ba anlè envèse pou ekran 2 koulè**, oswa **Ekran TFT Koulè Plen** | Defo, oswa koulè sou node ki gen ekran koulè |
| Inite afichaj | **Metrik** oswa **Enperyal** sou ekran node a | Metrik |
| Vire ekran | Vire ekran an pou yon mòn envèse | Etenn |
| Long non node yo | Montre non node konplè sou ekran node a olye de kout non. Montre pou mikwojisyèl 2.7.13 ak pi ta | Etenn |
| Bil mesaj | Desine mesaj sou ekran node a kòm bil. Montre pou mikwojisyèl 2.7.19 ak pi ta | Limen pou yon ekran koulè 200 pixèl oswa pi gwo, sinon Etenn |
| Kalite OLED | Ranplase deteksyon otomatik OLED: **Detekte Otomatikman**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128**, oswa **SH1107 Vire** | Detekte Otomatikman |
| Ekran limen pou | Konbyen tan ekran an rete limen apre yon peze bouton oswa yon mesaj resevwa: 15 segonn a 1 èdtan, oswa **Toujou Limen** | 10 minit |
| Reveye ekran lè w tape oswa bouje | Limen ekran an lè yo tape node a oswa bouje l. Bezwen yon akselewomèt | Etenn |

## Konfig Pozisyon

Sou **Paramèt → Konfigirasyon aparèy → Pozisyon**. Paramèt sa yo deside kote pozisyon node a soti ak konbyen fwa li pataje.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Entèval difizyon | Pi long tan node a ale san difize pozisyon li: **Pa fikse**, oswa 1 minit a 72 èdtan | 1 èdtan |
| Pozisyon fiks | Difize yon **Latitid**, **Longitid** ak **Altitid** ke ou antre manyèlman olye yon GPS dirèk. **Mete sou pozisyon aparèy sa a** ranpli yo nan telefòn oswa navigatè ki fè aplikasyon an mache. Sou Android, lè aplikasyon an pa gen aksè a kote egzak la, li mande l anvan, epi ou chwazi egzak oswa apwoksimatif. Bouton ki mete pozisyon fiks la apati kote ou ye a mache kounye a sou òdinatè tou. | Etenn |
| GPS Aktive GPIO / GPS Resevwa GPIO / GPS Transmèt GPIO | Avanse: pin modil GPS siplemantè a konekte ak yo. Kache sou tablo ki gen GPS nan fabrikan an, sof si yon pin deja gen yon valè | 0 |
| Mòd GPS | **Aktive**, **Dezaktive**, oswa **Pa prezan**. Kache pandan **Pozisyon fiks** limen | Depann de materyèl la |
| Distans minimòm | An mèt. Ak **Pozisyon Entelijan** limen, konbyen ou dwe deplase anvan yon difizyon konsidere | 100 m |
| Entèval minimòm | Ak **Pozisyon Entelijan** limen, pi kout espas ant difizyon yo yon fwa distans lan rive | 5 minit |
| Drapo pozisyon | Yon gwoup kazye ki chwazi ki chan ki vwayaje ak yon pozisyon, tankou altitid, referans ak presizyon li, satelit ki vizib, ak tanpon dat | **Altitid**, **Altitid se Nivo lanmè mwayen**, **Vitès veyikil**, **Direksyon veyikil**, **DOP**, **Nimewo satelit** |
| Pozisyon Entelijan | Difize dapre mouvman olye sèlman dapre revèy la | Limen |
| Entèval mizajou | Konbyen fwa node a mande GPS li yon pozisyon. Kache pandan **Pozisyon fiks** limen | 2 minit |

## Konfig Kouran

Sou **Paramèt → Konfigirasyon aparèy → Kouran**. Paramèt sa yo chanje lavi batri kont disponiblite.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Ranplase miltiplikatè ADC | Limen yon korijans manyèl pou lekti vòltaj batri | Etenn |
| Ranplase ADC | Faktè korijans lan tèt li, montre sèlman pandan ranplasman an limen | — |
| Adrès I2C INA_2XX batri | Adrès yon kapteur kouran seri INA ekstèn, si li enstale | 0 |
| Tan reveye minimòm | Pi kout tan node a rete reveye yon fwa li reveye | 10 segonn |
| Ekonomi kouran | Dòmi osi lontan ke posib. Sou wòl Tracker ak Kapteur sa gen ladan modil LoRa a. Pa pou yon node ou itilize ak aplikasyon an, oswa youn ki pa gen yon bouton itilizatè | Etenn |
| Fèmen lè kouran ale | Konbyen tan apre yo retire kouran ekstèn node a etenn. **Pa fikse** dezaktive l, epi valè anba 30 segonn monte a 30 | Pa fikse |
| Dòmi super pwofon dire | Konbyen tan eta dòmi ki pi pwofon an dire | — |
| Tan tann Bluetooth | Konbyen tan pou tann yon telefòn konekte anvan dòmi | 1 minit |

## Konfig Rezo

Sou **Paramèt → Konfigirasyon aparèy → Rezo**, sou node ki gen Wi-Fi oswa Ethernet. Lè node a sou yon rezo, yon kat **Koneksyon aktyèl:** anlè montre **Wi-Fi IP:** oswa **Ethernet IP:** li.

> ⚠️ **Avètisman:** Limen **WiFi Aktive** oswa **Ethernet Aktive** fini koneksyon Bluetooth ant telefòn ou ak node a. Rekonekte sou rezo a apre sa soti nan ekran [Koneksyon yo](connections), oswa etenn Wi-Fi ankò sou ekran pwòp node a oswa pa USB. Sove ekran sa a rekòmanse node a toujou tou.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Mòd Adrès | **DHCP**, oswa **Estatik** ak kat chan adrès ki vini apre yo | DHCP |
| Ethernet Aktive | Itilize yon koneksyon fil. Montre sèlman sou materyèl ki gen Ethernet | Etenn |
| IP / Pòtay / Sous-rezo / DNS | Adrès estatik la, montre sèlman lè **Mòd Adrès** se **Estatik** | — |
| Sèvè NTP | Sèvè senkwonizasyon tan | `meshtastic.pool.ntp.org` |
| Modpas | Modpas rezo. Parèt sèlman yon fwa **WiFi Aktive** limen | — |
| Sèvè Rsyslog | Sèvè jounalizasyon a distans | — |
| SSID | Non rezo pou konekte. Parèt sèlman yon fwa **WiFi Aktive** limen. **Chwazi yon rezo Wi-Fi nan lis la** montre rezo 2.4 GHz ki otou telefòn oswa òdinatè a (rezo aktyèl la anlè, yon kadna make rezo ki gen modpas). Apre ou chwazi yon rezo ak modpas, yon fenèt separe mande l, epi apre **Konekte** aparèy la jwenn rezo a ak modpas la touswit epi li antre (tankou **Voye**); yon rezo san modpas konekte touswit. Aplikasyon an pa janm li modpas telefòn ki sove yo. **Eskane kòd QR Wi-Fi** ranpli li ak **Modpas** nan yon kòd QR Wi-Fi estanda; sou Android, kenbe telefòn kont yon etikèt NFC Wi-Fi pandan ekran sa a louvri ranpli yo menm jan an, epi aplikasyon an ofri louvri paramèt sistèm si NFC etenn | — |
| Difizyon UDP | Pataje trafik mesh ak lòt node sou rezo lokal la | Etenn |
| WiFi Aktive | Konekte node a ak Wi-Fi | Etenn |

![Konfig Rezo ak yon adrès IPv4 estatik antre](../../assets/screenshots/settings_ipv4_field.png)

## Konfig Bluetooth

Sou **Paramèt → Konfigirasyon aparèy → Bluetooth**, sou node ki gen Bluetooth.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Bluetooth Aktive | Limen oswa etenn Bluetooth node a | Limen, eksepte sou kèk node ki gen yon ekran koulè |
| Kòd Fiks | Kòd PIN pou jwenn ak lòt aparèy, itilize ak **PIN Fiks**. Dwe gen sis chif ant 100000 ak 999999, kidonk yon zewo nan kòmansman pa pèmèt. Chan an vin wouj epi **Sove** rete dezaktive lè ou modifye PIN an nan yon valè ki pa valab, oswa lè **Mòd jwenn** se **PIN Fiks** epi PIN an pa valab | 123456 |
| Mòd jwenn | **PIN o kas**, **PIN Fiks**, oswa **Pa gen PIN (Make li marche)** | **PIN o kas** sou node ki gen yon ekran, **PIN Fiks** sou node ki pa gen youn |

## Konfig Sekirite

Sou **Paramèt → Sekirite**. Ekran an gen kat: **Otantisite pake**, **Kle Mesaj Dirèk** (pè kle node ou a), **Kle Admin**, **Jounal**, ak **Administrasyon**.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Kle Admin | Kle piblik ki gen dwa administre node sa a lwen, jiska twa | Okenn |
| Kle sovgad | Sove yon kopi chifre kle node a sou telefòn sa a. Sèlman pou node pa ou, epi pa nan aplikasyon òdinatè a | — |
| Jounal debug | Sòti jounalizasyon debug dirèk sou seri, epi gade ak ekspòte jounal node ak pozisyon kache sou Bluetooth | Etenn |
| Efase kopi kle | Retire kopi kle sove a nan telefòn sa a | — |
| Aparèy jere | Bloke tout lis Konfigirasyon, pa sèlman kanal — chak paramèt node a vin sèlman pou li epi sèlman yon admin ka chanje yon bagay. Ou ka chwazi l sèlman lè yon **Kle Admin** gen yon kle 32 bayt, epi sove san okenn kle admin 32 bayt rete etenn li. Aplikasyon an tcheke longè a sèlman, kidonk konfime ke yon aparèy admin gen kle prive ki matche anvan ou limen sa. Si yo pèdi tout kle admin yo, sèl fason pou rekipere se efase node a ak [Flasher Web](https://flasher.meshtastic.org) | Etenn |
| Kle prive | Kle prive node ou a (trete l ak presosyon). Kache lè ou ap gade yon lòt node pa administrasyon lwen — mikwojisyèl la pa voye l | Jenere pa node a |
| Nivo pwoteksyon | Ki jan yo trete pake ki pa siyen: **Strik — Mande otantifikasyon**, **Ekilibre — Prefere otantifye**, oswa **Konpatib — Aksepte ki pa siyen**. Bezwen mikwojisyèl ki sipòte siyen pake; **Strik** mande konfimasyon | Konpatib |
| Kle piblik | Kle piblik node ou a (sèlman pou li) | Soti nan kle prive a |
| Jenere kle prive | Bay yon nouvo pè kle pou node sa a, dèyè yon konfimasyon. Chak pè ki te konnen ansyen kle ou a dwe aprann nouvo a | — |
| Restore kle yo | Ekri kle sovgade yo tounen sou node a (disponib yon fwa yon kopi egziste) | — |
| Konsòl seri | Konsòl seri sou API Stream la | Limen |

### Mòd Konfinman

Konfinman chifre depo aparèy la epi mande yon pasfraz pou chak koneksyon. Li bezwen mikwojisyèl ki sipòte l; liy lan pa parèt otreman.

> ⚠️ **Avètisman:** Pa gen rekipewasyon pasfraz. Si ou pèdi l, sèl fason pou rekipere se efase aparèy la,
> sa ki detwi kle li yo, kanal yo ak paramèt yo.

Limen l mande ou mete epi konfime yon pasfraz, epi rekonèt ke **li bloke pò debug la (SWD) sou materyèl kote bloka a pran efè**. Pati sa a pa ka anile soti nan aplikasyon an. Si w etenn konfinman pita, li dekode depo ou a epi li rekòmanse aparèy la, men pò a rete bloke. Pou louvri l ankò fò w fè yon efasman tout pwosesè ak yon sonde debug, sa ki detwi tout bagay sou aparèy la.

Ak pasfraz la, ou mete limit ki fini yon sesyon poukont li:

| Chan | Sa li fè |
|---|---|
| Demaraj ki rete | Konbyen demaraj aparèy eta devèwouye a siviv. Kòmanse nan 50 |
| Èdtan jiska ekspirasyon | Dire vi eta devèwouye a dapre revèy la |
| Limit sesyon (minit) | Yon limit tan lè depi demaraj sou eta devèwouye a. 0, defo a, vle di pa gen limit |

Lè l aktif, liy lan li *Aktif — depo chifre, koneksyon sa otantifye* lè l devèwouye, oswa *Aktif — antre pasfraz ou pou devèwouye koneksyon sa* lè l pa devèwouye. **Bloke Kounye a** fini sesyon aktyèl la imedyatman. Plizyè pasfraz move yo limite ak yon delè anvan ou ka eseye ankò.

## Sijè ki gen rapò

- [Paramèt — Modil & Administrasyon](settings-module-admin) — modil fonksyon opsyonèl ak administrasyon aparèy la
- [Mèt Siyal](signal-meter) — kijan preset modem yo afekte limit kalite siyal yo
- [Konfigirasyon LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referans detaye paramèt LoRa yo sou meshtastic.org
- [Konfigirasyon inisyal](https://meshtastic.org/docs/getting-started/initial-config) — gid konfigirasyon rejyon an sou meshtastic.org
