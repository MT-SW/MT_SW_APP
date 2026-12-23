---
title: Dekouvèt Mesh Lokal
parent: Gid Itilizatè
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Dekouvèt Mesh Lokal

Zouti dekouvèt yo ede ou konprann **kijan** rezo mesh ou a konekte — ki node ki ka tande youn lòt, ki chemen mesaj yo pran, epi kote ki gen goulo bouteye oswa lyen fèb.

Aplikasyon an ofri de apwòch ki konplete youn lòt:

- **Dekouvèt Mesh Lokal (Skanè)** — yon mòd otomatik ki fè node ki konekte ou a pase nan diferan preset LoRa, koute sou chak, epi klasifye ki preset ki pi bon kote ou ye a.
- **Eksplorasyon manyèl** — trace route, Enfòmasyon Vwazen, ak lis node yo, ke ou ka itilize nenpòt kilè pou envestige chemen espesifik ak topoloji.

## Dekouvèt Mesh Lokal (Skanè)

Dekouvèt Mesh Lokal se yon mòd eskanè espesyal ki ede ou jwenn pi bon preset modem LoRa pou kote ou ye a epi wè ki node ki aktif sou chak preset. Li fè node ou konekte a pase nan yon oswa plizyè preset ou chwazi, rete sou chak — koute pandan yon tan fiks — pou ranmase pake, epi apre sa analize epi klasifye rezilta yo.

Konekte node ou, epi louvri **Paramèt → Avanse → Dekouvèt Mesh Lokal**. Sou Android seksyon **Avanse** parèt sèlman pou yon node konekte lokalman, pa janm sou administrasyon lwen, epi li rete grize jouk aplikasyon an fini li konfigirasyon node a. Sou yon aparèy jere, antre li yo dezaktive, eksepte **Panèl Debug**, ki li jounal lokal aplikasyon an epi rete disponib. Sou òdinatè, Dekouvèt Mesh Lokal gen pwòp antre li sou ekran Paramèt la, san baryè sa.

Dekouvèt chanje paramèt LoRa node ou a pandan li eskane, epi apre sa li retabli konfigirasyon orijinal ou a lè li fini.

Chak preset eskane sou mesh piblik la: slot frekans defo pou preset sa a, dekode ak kanal piblik defo a. Si node ou itilize yon slot frekans pèsonalize, eskanè a itilize slot defo a epi remete slot ou a lè li fini. Si kanal prensipal ou gen yon non oswa kle pèsonalize, eskanè a chanje l pou kanal piblik defo a anvan premye chanjman preset la epi remete kanal ou a lè eskanè a fini, kèlkeswa si li fini, ou kanpe l, oswa li echwe. Chanjman kanal pa rekòmanse node a, kidonk sa rive touswit nan kòmansman ak nan fen eskanè a.

### Mete yon eskanè an plas

Anvan ou kòmanse, konfigire kontwòl sa yo:

| Kontwòl | Deskripsyon |
|---------|-------------|
| **Preset LoRa** | Chwazi yon oswa plizyè preset pou eskane. Dekouvèt rete sou chak preset chwazi a nan lòd. |
| **Tan koute** | Tan pou koute sou chak preset. Chwazi nan 1, 5, 15, 30, 45, 60, 90, 120, oswa 180 minit. Tan koute ki pi long ranmase plis pake epi bay yon foto ki pi klè, men li pran plis tan. |
| **Kenbe ekran reveye** | Kenbe ekran an limen pou eskanè a. Eskanè a menm kenbe yon kadna CPU pandan tout kous li epi li afiche yon notifikasyon **Ap eskane preset LoRa…**, kidonk li kontinye ranmase done ak ekran an etenn oswa aplikasyon an nan background. |

Bouton **Kòmanse Eskanè** rete dezaktive — ak yon eksplikasyon poukisa — jouk eskanè a ka mache. Rezon ki pi komen pou li dezaktive:

- Node a **pa konekte**.
- **Pa gen preset** ki chwazi pou eskane.
- Preset chwazi a itilize **2.4 GHz**, ke materyèl ou a pa sipòte.

### Pwogrè dirèk

Pandan yon eskanè mache, Dekouvèt montre etap aktyèl li:

| Etap | Sa k ap pase |
|-------|------------------|
| **Preparasyon eskanè** | Sove konfigirasyon LoRa aktyèl ou a ak kanal prensipal la epi prepare pou eskane. |
| **Chanje pou \<preset\>** | Chanje node a pou pwochen preset pou tès. |
| **Rekonekte sou \<preset\>** | Retabli koneksyon an apre chanjman preset la. |
| **Koute sou \<preset\>** | Koute sou preset aktyèl la pou ranmase pake, ak yon kont ka pou pwochen etap la. |
| **Analize rezilta yo** | Trete pake yo ranmase yo epi klasifye preset yo. |
| **Retabli preset lakay** | Remete konfigirasyon LoRa orijinal ou a. |
| **Anile eskanè a** | Ou tape **Kanpe Eskanè**; rezilta pasyèl yo sove anvan yo retabli preset orijinal la. |
| **Eskanè echwe: \<rezon\>** | Eskanè a pa ka kontinye — pi souvan node a pa t retounen nan yon minit apre yon chanjman preset. Rezilta yo ranmase jouk lè sa a sove, epi preset orijinal la retabli otomatikman. |

![Kont ka koute ki montre tan ki rete sou preset aktyèl la](../../assets/screenshots/discovery_dwell_progress.png)

Si yon eskanè entèwonpi — aplikasyon an fèmen, oswa node a ale — aplikasyon an retabli preset orijinal ou ak kanal prensipal la pwochen fwa li rekonekte ak node sa a, epi li di ou li fè sa. Rekonekte menm node a pou kite sa rive; jouk ou fè sa, node a rete sou preset ak kanal eskanè a kite l la.

### Li rezilta yo

Lè eskanè a fini, Dekouvèt montre yon kat rezilta pou chak preset li teste, plis yon rezime jeneral.

![Kat rezilta pa preset ak klasman ak metrik ki ranmase](../../assets/screenshots/discovery_preset_result.png)

Metrik yo gen ladan:

| Metrik | Sa li di ou |
|--------|-------------------|
| Sante RF | Kalite jeneral anviwònman radyo a sou preset sa a. |
| Itilizasyon kanal | Konbyen anpil moun ki te sou lè a pandan tan koute a. |
| Tan nan lè | Tan transmisyon yo obsève. |
| Node dirèk vs. relè | Konbyen node mesh yo ki te tande dirèkteman oswa atravè yon relè. |
| Pake move / doub | Kont pake kore ak repete, ki montre konjesyon oswa entèferans. |

Lòt fonksyon ki disponib nan rezilta yo:

- **Istorik Eskanè** — sesyon sove ke ou ka retounen wè; gade oswa efase eskanè pase yo.
- **Kat Dekouvèt** — yon kat node yo jwenn pandan eskanè a.
- **Ekspòte rapò** — ekspòte yon rapò kòm PDF sou Android, oswa kòm tèks sou lòt platfòm yo.

Sou bati **Google Play**, Dekouvèt ka jenere yon rezime IA sou aparèy la (Gemini Nano) pou rezilta ou yo. Bati FOSS yo toujou itilize rezime algoritmik la, paske vèsyon sa a pa gen depandans ML Kit ki pa lib la, kidonk chak bati bay yon entèpretasyon ki ka li sou eskanè a.

## Balis Mesh

Balis Mesh pèmèt node yo envite lòt moun pou antre nan mesh yo. Yon node balis difize peryodikman yon envitasyon — ki opsyonèlman anonse yon kanal, rejyon, ak preset modem — ke node ki toupre yo ka tande menm anvan yo pataje yon konfigirasyon.

Konfigire l anba **Paramèt → Konfigirasyon modil → Balis Mesh**. Antre a parèt sèlman sou node ki fè mache mikwojisyèl 2.8.0 oswa pi resan. Yon liy **Rejyon** sèlman pou li anlè ekran an montre rejyon balis la anonse a: rejyon sa a ak preset la se toujou sa node a menm itilize, kidonk yon balis pa ka envite nenpòt moun sou paramèt node ou a pa fè mache.

- **Koute balis yo** — resevwa envitasyon ki difize pa lòt node yo.
- **Difize yon balis** — anonse peryodikman mesh sa a bay node ki toupre yo, ak yon **Mesaj** opsyonèl ki gen jiska 60 bayt, yon **Entèval difizyon** chwazi nan entèval fiks ant 1 èdtan ak 72 èdtan, ak yon **Kanal ofri** chwazi nan kanal node ou a pwòp. Kanal ofri a obligatwa, epi li defo sou kanal prensipal ou a. Sou administrasyon lwen chwazisè a ofri sèlman kanal prensipal la.
- **Sib difizyon** — kote balis la vre transmèt. Lis la toujou gen omwen yon liy: premye a se pwòp transmisyon balis la, li pa yon bagay siplemantè. Chak liy chwazi yon **Kanal** ak yon **Preset transmisyon**. **Ajoute sib** mete yon liy nan fen, epi **Retire sib** efase youn — retire dènye liy lan ranplase l ak yon nouvo defo olye pou vide lis la.

De kondisyon bloke konfigirasyon balis:

- **Node a pa gen rejyon mete.** Ekran an montre sèlman *Mete rejyon aparèy ou a anvan ou konfigire yon balis.* Mete rejyon an sou **Paramèt → LoRa** davans.
- **Node a itilize paramèt LoRa pèsonalize.** Yon balis anonse yon preset modem pou lòt moun rantre ladann, kidonk yon node ak **Itilize Preset** etenn pa gen preset estanda pou ofri. Nan eta sa a **Difize yon balis** ka etenn men pa limen, epi paramèt difizyon yo se sèlman pou li. Koute balis yo pa afekte.

Envitasyon ki resevwa parèt kòm kat **Envitasyon mesh** sou ekran Dekouvèt la. Chak kat montre mesaj moun ki voye a plis kanal ofri a, rejyon, preset, ak kalite siyal la, ak aksyon sa yo:

- **Antre** — chanje sou kanal ak preset ki ofri yo (retune node a epi li rekòmanse). Lè ofri a matche ak slot frekans aktyèl ou a, yon aksyon **Ajoute kanal** ajoute li san rekòmansman.
- **Dekouvri** — plante yon eskanè Dekouvèt ak preset ki ofri a pou ou ka gade mesh sa a anvan ou antre (parèt sèlman lè balis la ofri yon preset).
- **Kache** — inyore envitasyon an.

Kanal ke balis yo anonse parèt tou nan konfigirasyon eskanè a kòm **Kanal balis** — chwazi youn pou mete l kòm sib eskanè.

Yon envitasyon pou yon mesh node ou a deja sou li koupe: pa gen kat, pa gen notifikasyon, ak pa gen antre **Kanal balis**. Yon kanal kont kòm youn ou deja genyen sèlman lè non li ak kle li tou de matche ak yon kanal sou node ou a — menm non ak yon lòt kle se yon lòt mesh, kidonk envitasyon sa a rive toujou nan ou.

## Eksplorasyon manyèl

Zouti sa yo disponib nenpòt kilè nan lis node yo ak ekran detay node yo. Itilize yo pou envestige chemen espesifik epi konstwi yon imaj topoloji, pandan yon eskanè konplè oswa olye de sa.

### Trace route

Trace route montre chemen egzak yon mesaj pran soti nan node ou rive nenpòt lòt node sou mesh la, sa ki fè li premye zouti pou pran lè w ap debogue pwoblèm koneksyon.

#### Lanse yon Trace route

1. Ale nan **Node yo** epi tape node ou vle trase a.
2. Sou ekran detay node a, jwenn **Trace route** nan seksyon **Telemetri** epi tape bouton demann li. Yon fwa yon rezilta rive, yon dezyèm bouton sou menm liy lan louvri jounal trace route a, kote chak hop ap parèt ak kalite siyal li.

#### Li rezilta yo

Yon rezilta trace route sanble ak sa a:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Chak liy `⇊` ant de node se yon hop relè, epi SNR sou liy sa a se kalite pati sa a sèlman. Aplikasyon an kolore li kont plansè demodilasyon preset ap itilize a, pa yon nimewo fiks: vèt pi wo pase plansè a, jòn nan 5.5 dB anba l, oranj nan 7.5 dB, ak wouj pi lwen pase sa. Plansè a se −7.5 dB sou Short Fast epi li amelyore 2.5 dB pou chak etap faktè gwoupe, kidonk li se −17.5 dB sou Long Fast — menm SNR la li yon fason diferan sou preset diferan. Gade [Mèt Siyal](signal-meter). Yon demann ki resevwa tou yon repons ajoute yon dezyèm blòk anba **Chemen tras retounen nan nou:**.

| Sa pou gade | Sa li vle di |
|------------------|---------------|
| Tout hop yo montre SNR Bon (vèt) | Chemen an sante — mesaj yo kouri fyab |
| Yon hop montre yon SNR pòv (oranj oswa wouj) | Lyen fèb — segman relè sa a fragil |
| Anpil hop (4+) | Chemen long — konsidere repozisyone yon node pou raccourcir li |
| Chemen diferan nan yon nouvo eseye | Mesh la ap adapte — gen plizyè chemen, yon siy redondans |

Lanse trace route plizyè fwa sou plizyè minit, epi tann pandan 10 segonn refwadisman ant demann yo. Si chemen an chanje, mesh ou a gen chemen redondan, yon siy yon rezo byen konekte. Yon relè ki pa anrejistre tèt li nan chemen an parèt kòm **Hop enkoni**.

#### Rezoud pwoblèm ak Trace route

- **Pa gen repons** — trace route a pa jwenn anyen. Node sib la ka hors liy, andeyò distans, oswa sou yon lòt kanal. Verifye si tou de node yo pataje omwen yon kanal ak menm kle chifreman an.
- **Limite pousantaj** — node ou a refize demann nan paske li voye yon trace route chak 10 segonn. Sèk ki sou bouton trace route a kont anrè jouk pwochen an pèmèt.
- **Trace route depase delè** — chemen an ka twò long (depase limit hop) oswa yon node relè konjesyone. Eseye ogmante limit hop nan **Paramèt → LoRa**.
- **Pa ka montre kat trace route paske node kòmansman oswa destinasyon an pa gen enfòmasyon pozisyon** — chemen an te trase, men yon bout pa janm pataje yon pozisyon.
- **Chemen asimetrik** — yon trace route soti nan A→B ka pran yon lòt chemen pase B→A. Sa nòmal — pwopagasyon radyo a pa toujou simetrik.

### Enfòmasyon Vwazen

Modil Enfòmasyon Vwazen pèmèt chak node difize yon lis node li ka **tande dirèkteman** (yon sèl hop). Lè plizyè node pataje lis vwazen yo, ou ka rekonstwi yon kat topoloji tout mesh la.

#### Aktive Enfòmasyon Vwazen

1. Ale nan **Paramèt → Konfigirasyon modil → Enfòmasyon Vwazen**.
2. Aktive modil la.
3. Mete **Entèval mizajou**. Aplikasyon an aksepte sa ou tape; mikwojisyèl la aplike pwòp minimòm li epi li remete yon valè ki pi ba pase l a.
4. Limen **Transmèt sou LoRa**. San li, lis vwazen ou a ale sèlman sou MQTT ak nan aplikasyon sa a, jamè pa sou lè a.

Yon fwa aktive epi li transmèt sou LoRa, node ou a difize lis vwazen li yo peryodikman. Lòt node ki gen Enfòmasyon Vwazen aktive fè menm bagay la.

#### Gade done vwazen yo

- Louvri ekran detay yon node epi jwenn **Enfòmasyon Vwazen** nan seksyon **Telemetri**. Liy lan parèt yon fwa aplikasyon an resevwa lis vwazen node sa a, oswa pandan modil Enfòmasyon Vwazen limen pou node ou konekte a. Bouton demann li mande node a yon nouvo lis, epi li parèt sèlman pandan node ou konekte a gen modil la limen, paske mikwojisyèl retire enfòmasyon vwazen sou yon node ki etenn li. Bouton jounal li louvri [jounal Enfòmasyon Vwazen](node-metrics#enfòmasyon-vwazen) node a.
- Chak antre vwazen montre node ki te tande dirèkteman ak kalite siyal li.
- Konbine done vwazen soti nan plizyè node pou konprann tout topoloji mesh la.

> ℹ️ **Nòt:** Enfòmasyon Vwazen ogmante itilizasyon tan nan lè paske chak node ki aktive difize lis vwazen li peryodikman. Mikwojisyèl la pa aksepte yon entèval ki pi kout pase 14400 segonn (4 èdtan) pou rezon sa a; sou mesh ki okipe anpil, kite l nan defo 21600 segonn lan oswa ogmante l toujou.

### Lis node kòm zouti dekouvèt

Filtraj ak triye lis node yo fè li yon zouti dekouvèt pou kont li.

#### Jwenn nouvo node yo

- Triye pa **Dènyèman tande** pou wè node ki pi aktif resamman yo anlè.
- Aktive **Enkli enkoni** pou wè node ki parèt sou mesh la men ki poko voye enfòmasyon itilizatè — sa yo souvan se node ki fèk limen.

#### Evalye koneksyon

- Triye pa **Hop lwen** pou wè ki node ki rive dirèkteman (0 hop) kont sa ki pase pa yon relè.
- Triye pa **Distans** pou jwenn node ki tou pre epi verifye yo rive.
- Itilize **Eskli MQTT** pou konsantre sou node ki rive sou LoRa (non atravè pon entènèt).

#### Odit enfrastrikti

- Dezaktive **Eskli enfrastrikti** pou wè node Routeur, Routeur Ta, ak Baz Kliyan yo.
- Verifye kalite siyal yo ak dènye tan yo tande yo pou verifye node enfrastrikti ou yo an sante.

Gade [Node yo](nodes) pou detay konplè sou opsyon filtraj ak triye yo.

## Konsèy pou eksplorasyon mesh la

- **Kòmanse ak trace route** — li bay ou yon enfòmasyon imedya ak ki ka aji sou yon chemen espesifik.
- **Aktive Enfòmasyon Vwazen sou node kle yo** — sitou routeur yo, pou konstwi yon imaj kolòn vètebral la.
- **Gade kat la** — pozisyon node yo sou [Kat](map-and-waypoints) ansanm ak done siyal yo ede ou konprann poukisa gen kèk lyen ki fò epi lòt ki fèb.
- **Konpare siyal nan tan** — itilize gid [Mèt Siyal](signal-meter) pou entèprete valè SNR ak RSSI yo kòrèkteman.

## Sijè ki gen rapò

- [Node yo](nodes) — lis node eskanè yo ranpli yo
- [Kat & Wèpwen](map-and-waypoints) — wè node yo jwenn yo jewografikman
- [Mèt Siyal](signal-meter) — entèprete SNR ak RSSI yon eskanè rapòte
- [Paramèt — Modil & Administrasyon](settings-module-admin) — konfigire modil Balis Mesh ak Enfòmasyon Vwazen yo
- [Mesaj & Kanal](messages-and-channels) — antre nan yon mesh ou jwenn epi kòmanse pale
