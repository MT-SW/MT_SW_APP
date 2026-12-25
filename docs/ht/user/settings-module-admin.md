---
title: Paramèt — Modil & Administrasyon
parent: Gid Itilizatè
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Paramèt — Modil & Administrasyon

Konfigire modil fonksyon opsyonèl yo epi fè administrasyon aparèy la. Modil yo elaji MT_SW ak kapasite espesyalize — chak ka limen oswa etenn pou kont li.

Aktive sèlman modil ou itilize yo. Etenn modil ki pa itilize yo redwi tan nan lè, konsève batri, epi senplifye konfigirasyon ou. Yon modil ou espere ka manke pou twa rezon: wòl node ou a pa aktive li, mikwojisyèl ou a pi ansyen pase vèsyon ki te ajoute li, oswa konstriksyon mikwojisyèl laefase l pou materyèl sa a.

Paramèt modil yo itilize yon layout ak kat, ak bouton on/off, lis deroulant, chan tèks, ak glisyè:

![Yon paramèt bouton on/off nan pozisyon on](../../assets/screenshots/settings_switch.png)

![Yon paramèt lis deroulant, louvri pou montre lis opsyon li yo](../../assets/screenshots/settings_dropdown.png)

![Yon paramèt chan tèks ak yon valè antre](../../assets/screenshots/settings_text_field.png)

![Yon kat paramèt modil ak tit li ak kontwòl grupe yo](../../assets/screenshots/settings_titled_card.png)

## Konfigirasyon modil

Chak modil egziste anba **Paramèt → Konfigirasyon modil**.

Sove yon ekran modil rekòmanse node a: bouton an li **Sove & rekòmanse**, epi node a pa rive pou kèk segonn apre sa. Notifikasyon Ekstèn ak Baliz Mesh yo se eksepsyon yo: bouton yo li **Sove**. Notifikasyon Ekstèn ka toujou rekòmanse node a pou kèk chanjman, pandan yon chanjman Baliz Mesh aplike san rekòmansman.

### Modil MQTT

Konekte mesaj mesh yo ak yon kourtye MQTT pou konekte ak entènèt. Se konsa ou elaji mesh ou a pi lwen pase pòte LoRa oswa ou entegre ak sistèm otomatizasyon kay.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Adrès | Adrès kourtye MQTT la | `mqtt.meshtastic.org` |
| Chifreman aktive | Pake pibliye yo rete chifre ak kle kanal la | Limen |
| Sòti JSON aktive | Pibliye epi resevwa mesaj MQTT kòm JSON. Montre sèlman pou yon node sou mikwojisyèl ki pi ansyen pase 2.8, ki retire sipò JSON, oswa pandan paramèt la toujou limen | Etenn |
| Rapò kat | Pibliye pozisyon sou kat piblik la — gade kat rapò kat ki vini apre a | Etenn |
| Pwoksi kliyan MQTT | Kite aplikasyon konekte a pote trafik MQTT node a, olye node a rive kourtye a pa pwòp li | Etenn |
| MQTT Aktive | Limen pon MQTT la | Etenn |
| Pwoksi MQTT nan aplikasyon sa a | Mwatye aplikasyon an nan **Pwoksi kliyan MQTT**: si aplikasyon sa a aji kòm relè sa. Li montre si relè a ap mache, epi ou ka limen l sèlman pandan **MQTT Aktive** ak **Pwoksi kliyan MQTT** limen tou de. Gade [MQTT](mqtt) | — |
| Modpas | Modpas otantifikasyon | Sa kourtye piblik la |
| Sijè Rasin | Chemen sijè MQTT debaz | `msh` |
| TLS Aktive | Itilize yon koneksyon sekirize | Etenn |
| Non itilizatè | Non itilizatè otantifikasyon | Sa kourtye piblik la |

Limen **Rapò kat** montre yon kat konsantman tit *Konsantman pou pataje done node ki pa chifre via MQTT*, ak yon bouton **Mwen dakò.** anba l. Rès kat la pa egziste sou ekran jouk ou dakò:

| Paramèt | Deskripsyon |
|---------|-------------|
| Mwen dakò. | Konsantman ekspli pou transmèt done node ou a, ki gen ladan yon pozisyon apwoksimatif, san chifreman. Rapò kat la pa kòmanse san sa |
| Entèval pibliye kat | Konbyen fwa pou rapòte. Yon lis deroulant ak entèval fiks depi 1 èdtan jouk 72 èdtan — pa gen okenn pi kout ki ofri |
| Glisè presizyon | Glisè a pa gen etikèt pwòp li. Li mete konbyen gwo pozisyon ou pibliye, soti nan 12 a 15; liy ki anba a li *±* distans ki rezilte a, nan pwòp inite ou yo |

Gade [MQTT](mqtt) pou yon gid itilizasyon detaye ki gen ladan chifreman, konfidansyalite, ak konfigirasyon kourtye a.

### Modil Seri

Pèmèt kominikasyon pò seri pou entegrasyon aparèy ekstèn (modil GPS, kapteur, oswa materyèl pèsonalize). Lè li aktive, pò seri node a ka voye ak resevwa done protobuf oswa tèks, sa ki pèmèt mikwokontwolè oswa òdinatè ekstèn yo travay ak mesh la.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Baud | Vitès pò a, soti nan **110 Baud** a **921600 Baud** | Defo |
| Eko | Voye pake ou voye yo tounen sou pò seri a | Etenn |
| Mòd | Ki pwotokòl pò a pale: **Defo**, **Senp**, **Protobufs**, **Mesaj Tèks**, **Pozisyon NMEA**, oswa **CalTopo**, ak `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` ak `LOGTEXT` ak non mikwojisyèl yo | Defo |
| Ranplase pò konsòl seri a | Pran pò konsòl debug la nòmalman itilize a | Etenn |
| Pin GPIO pou resevwa done (rxd) / Pin GPIO pou transmèt done (txd) | Pin GPIO pou koneksyon seri a | 0 |
| Seri Aktive | Limen kominikasyon seri a | Etenn |
| Tan limit | Konbyen tan pou tann anvan trete done ki resevwa a kòm yon pake konplè. 0 itilize 250 ms | 0 |

### Modil Notifikasyon Ekstèn

Kontwole alèt bip, LED, oswa vibrasyon sou materyèl node ou a. Itil pou aparèy ki bezwen siyal fizikman lè yon mesaj rive — espesyalman itil pou enstalasyon san sipèvizyon oswa deyò.

Gen de deklanchè endepandan — yon **mesaj** ki rive, ak yon karaktè **kloch** ki resevwa — epi chak ka kondwi LED la, bip la ak motè vibrasyon an separe, sa ki bay sis bouton on/off. Mikwojisyèl la limen modil la, epi li chwazi sòti yo, sou materyèl ki gen yon bip, yon motè vibrasyon oswa yon LED notifikasyon; nan lòt kote tout bagay kòmanse etenn.

| Paramèt | Deskripsyon |
|---------|-------------|
| Aktif | Si pin LED la aktif wo oswa ba. Montre yon fwa **Pin sòti GPIO** mete |
| Alèt lè w resevwa yon kloch / Alèt GPIO bip lè w resevwa yon kloch / Alèt GPIO motè vibrasyon lè w resevwa yon kloch | Ki sòti ki deklanche sou yon karaktè kloch ki resevwa |
| Alèt lè w resevwa yon mesaj / Alèt GPIO bip lè w resevwa yon mesaj / Alèt motè vibrasyon | Ki sòti ki deklanche sou yon mesaj ki rive |
| Notifikasyon Ekstèn Aktive | Bouton prensipal modil la |
| Dire sòti GPIO | Konbyen tan yon sèl alèt dire |
| Delè Nag | Kontinye repete alèt la pou tout tan sa a jouk li rekonèt. **Pa fikse** dezaktive nag la |
| Pin sòti GPIO | Pin LED la konekte ak li |
| Pin sòti bip GPIO | Pin bip la konekte ak li |
| Pin sòti vibrasyon GPIO | Pin motè vibrasyon an konekte ak li |
| Sonri | Ton ki jwe sou yon bip PWM, nan RTTTL. Ou ka enpòte l depi yon fichye |
| Itilize I2S kòm bip | Voye alèt la nan yon sòti odyo I2S olye |
| Itilize bip PWM | Kondwi bip la ak PWM, ki pèmèt ton olye yon sèl son. Montre yon fwa **Pin sòti bip GPIO** mete |

### Modil Store & Forward

Kenbe mesaj pou node ki te tanporèman hors liy, epi rejwe yo lè node sa yo rekonekte. Esansyèl pou mesh kote node yo antre ak sòti nan pòte regilyèman — asire mesaj yo pa pèdi pandan dekonneksyon kout. Yon sèvè bezwen yon ESP32 ak PSRAM oswa yon node Linux `meshtasticd`. Yon node nan wòl Routeur oswa Routeur Ta aji kòm sèvè menm si paramèt sèvè a etenn.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Maksimòm retounen istorik | Pi gwo kantite mesaj ki sere yo retounen pou chak demann. 0 itilize 25 | 0 |
| Fenèt retounen istorik | Konbyen lwen dèyè, an minit, mesaj ki sere yo retounen. 0 itilize 240 | 0 |
| Kantite dosye | Pi gwo kantite mesaj pou sere. 0 itilize twa katriyèm nan PSRAM ki lib la | 0 |
| Voye batman kè | Anonse peryodikman ke node sa a se yon sèvè store-and-forward | Etenn |
| Sèvè | Aji kòm yon sèvè store-and-forward pou mesh la | Etenn |
| Store and Forward Aktive | Limen store and forward | Etenn |

### Modil Tès Pòte

Zouti tès pòte otomatik pou evalye kalite koneksyon ant node yo. Lè l aktive, node a transmèt peryodikman mesaj tès ak konte ki monte. Yon node resevwa anrejistre mesaj sa yo, sa ki pèmèt ou mache oswa kondwi pou ale epi apre analize nan ki distans mesaj yo te sispann rive.

Tès Pòte mache sèlman sou yon kanal prensipal sekirize. Jouk kanal prensipal ou a itilize toujou kle kanal defo a, kontwòl entèval ak CSV yo rete dezaktive — ou ka toujou etenn yon modil ki deja limen — epi sove fòse modil la etenn si kanal la retounen piblik.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Tès Pòte Aktive | Limen tès pòte a | Etenn |
| Sove | Anrejistre done tès ki resevwa yo kòm CSV sou pwòp sistèm fichye node a. Sèlman pou node ESP32 | Etenn |
| Entèval Emeteur | Tan ant transmisyon tès yo, chwazi nan yon lis deroulant ak entèval fiks. **Pa fikse** kanpe voye | Pa fikse |

### Modil Telemetri

Kontwole ki done telemetri node ou a pataje ak mesh la. Telemetri gen ladan sante aparèy la (batri, tan ki ap mache) ak done kapteur anviwònman (tanperati, imidite, presyon).

Chak nan kat gwoup metrik yo gen pwòp bouton on/off ak pwòp entèval li, kidonk ou ka rapòte sante batri souvan epi kapteur raman. Entèval yo mache depi 30 minit jouk 72 èdtan.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Metrik Kalite Lè Aktive | Rapòte done kapteur patikil ak CO₂ | Etenn |
| Entèval Metrik Kalite Lè | Konbyen fwa pou rapòte yo | — |
| Difize metrik aparèy | Voye metrik aparèy yo sou mesh la. Lè li etenn, yo ale sèlman nan kliyan konekte yo. Montre sèlman sou mikwojisyèl 2.7.13 ak pi resan | Etenn |
| Entèval Metrik Aparèy | Konbyen fwa pou rapòte batri, tan ki ap mache ak itilizasyon kanal yo | — |
| Afiche Fahrenheit | Itilize °F sou ekran aparèy la. Se sèlman ekran node a — aplikasyon an swiv lokal telefòn ou a, gade [Inite & Lokal](units-and-locale) | Etenn |
| Metrik Anviwònman Aktive | Rapòte kapteur anviwònman ki konekte yo | Etenn |
| Entèval Metrik Anviwònman | Konbyen fwa pou rapòte yo | — |
| Mezi Pouvwa Aktive | Rapòte lekti vòltaj ak kouran pou chak kanal | Etenn |
| Entèval Metrik Pouvwa | Konbyen fwa pou rapòte yo | — |
| Ekran Pouvwa | Montre tou lekti pouvwa sou ekran aparèy la | Etenn |
| Montre kalite lè sou ekran aparèy la | Montre tou lekti kalite lè sou ekran aparèy la. Montre pou mikwojisyèl 2.7.18 ak pi ta | Etenn |
| Montre anviwònman sou ekran aparèy la | Montre tou lekti anviwònman sou ekran aparèy la | Etenn |

Gade [Telemetri & Kapteur](telemetry-and-sensors) pou kapteur ki sipòte yo ak konsèy konfigirasyon yo.

### Modil Mesaj Prepare

Mesaj prekonfigire ki aksesib nan bouton fizik node a (pou node ki gen kodaj wotatif, klavye, oswa menm kalite materyèl antre). Defini yon lis mesaj voye rapid ki ka transmèt san yon telefòn konekte — ideyal pou itilizasyon nan jaden.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Evènman wotasyon an sans aguy / Evènman wotasyon an sans envès / Evènman peze kodaj | Ki evènman klavye chak aksyon kodaj pwodui: **Okenn**, **Anlè**, **Anba**, **Goch**, **Dwat**, **Chwazi**, **Retounen**, oswa **Anile** | Okenn |
| Mesaj | Lis mesaj separe pa liy nouvo | Vid |
| Pin A / Pin B / Pin Peze | Twa pin kodaj wotatif la konekte ak yo | 0 |
| Kodaj Wotatif | Itilize yon kodaj wotatif kòm aparèy antre | Etenn |
| Voye kloch | Voye yon karaktè kloch ansanm ak mesaj la, pou Modil Notifikasyon Ekstèn node k ap resevwa a ka sonnen | Etenn |
| Antre Anlè/Anba/Chwazi | Yon plan antre separe, pi senp, ki itilize bouton anlè/anba/chwazi olye yon kodaj | Etenn |

Gen kèk kat ki gen kodaj oswa kle entegre ki vini ak paramèt antre yo deja ranpli. De chan pi ansyen, **Mesaj prepare aktive** ak **Pèmèt sous antre**, parèt sèlman pou yon node sou mikwojisyèl ki pi ansyen pase 2.7, oswa pandan yo toujou kenbe yon valè.

### Modil Odyo

Sipò odyo Codec2 pou kominikasyon vwa ki gen ti lajè bann sou mesh la. Sa a se yon fonksyon **eksperimantal** ki kode vwa nan pake done ki trè piti lè l itilize kodèk Codec2 la. Li bezwen materyèl espesifik, yon mikwo I2S ak yon hoparleur I2S, epi kalite vwa a ba.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Bitrate | Bitrate Codec2, soti nan **450 bps** a **3200 bps**. To ki pi ba itilize mwens lajè bann epi bay pi mal odyo | Defo |
| Codec2 Aktive | Limen modil odyo a | Etenn |
| Pin Revèy I2S | Pin GPIO pou revèy bit I2S la | 0 |
| Pin Done Antre I2S | Pin GPIO pou done antre I2S | 0 |
| Pin Done Sòti I2S | Pin GPIO pou done sòti I2S | 0 |
| Pin Seleksyon Mo I2S | Pin GPIO pou seleksyon mo I2S | 0 |
| Pin PTT | Pin GPIO pou bouton pale-pou-pale a. 0 itilize GPIO 39 | 0 |

### Modil Materyèl Lwen

Kontwòl GPIO sou rezo mesh la. Pèmèt yon node lwen li oswa ekri sou pin GPIO yon lòt node — itil pou aktive relè, li switch, oswa kontwole materyèl ekstèn a yon distans.

> ⚠️ **Avètisman:** Limen **Pèmèt aksè a pin ki pa defini** bay node lwen yo aksè a tout pin GPIO yo, sa ki ka entèfere ak materyèl pwòp node a. Limen l sèlman sou node GPIO ki dedye.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Pèmèt aksè a pin ki pa defini | Pèmèt aksè a nenpòt pin GPIO (risk sekirite) | Etenn |
| Pin ki disponib | Jiska 4 pin GPIO node sa a ekspoze pou li/ekri lwen | Okenn |
| Materyèl Lwen Aktive | Limen aksè GPIO lwen an | Etenn |

### Modil Enfòmasyon Vwazen

Difize enfòmasyon sou vwazen ki tande dirèkteman, sa ki pèmèt kat topoloji mesh la. Chak node ki aktive pataje peryodikman yon lis lòt node li ka tande ak kalite siyal yo.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Enfòmasyon Vwazen Aktive | Limen difizyon vwazen yo | Etenn |
| Transmèt sou LoRa | Difize tou enfòmasyon vwazen sou LoRa, pa sèlman MQTT ak aplikasyon konekte a. Pa disponib sou yon kanal ki itilize kle ak non defo a | Etenn |
| Entèval mizajou | Konbyen fwa pou difize lis vwazen an, nan segonn. Minimòm 4 èdtan | 0 (defo mikwojisyèl la) |

Gade [Dekouvèt Mesh Lokal](discovery) pou ki jan pou itilize done vwazen yo pou eksplore topoloji mesh la.

### Modil Eklerajman Ambyan

Kontwole LED NeoPixel oswa lòt LED RGB adresab sou materyèl ki sipòte. Yo ka itilize pou endikatè estati vizyèl, lòt notifikasyon, oswa efè dekoratif.

Chwazi koulè a ak liy **Koulè prepare** nan echantiyon an oswa ak glisè **Wouj**, **Vèt** ak **Ble**.
**Avanse** louvri chan nimerik pou menm twa valè yo.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Kouran | Kouran kondwi LED la, 0 a 31 | 10 |
| Eta LED | Limen oswa etenn LED la | Etenn |
| Wouj / Vèt / Ble | Valè chak chanèl koulè, 0 a 255 | Soti nan nimewo node a |

### Modil Kapteur Deteksyon

Transfòme node ou a an yon sistèm alèt kapteur mouvman oswa pòt. Lè yon pin GPIO detekte yon chanjman eta (mouvman detekte, pòt louvri), node a difize yon mesaj alèt sou mesh la.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Kapteur Deteksyon Aktive | Limen kapteur deteksyon an. Li dwe limen tou pou node ki resevwa alèt li yo oswa ki trase jounal li a | Etenn |
| Pin GPIO pou siveye | Pin GPIO konekte ak kapteur a. 0 dezaktive modil la | 0 |
| Minimòm tan ant difizyon deteksyon | Pi kout tan ant difizyon alèt yo | 0, ke mikwojisyèl la trete kòm 1 èdtan (12 èdtan sou wòl Routeur) |
| Non | Non pèsonalize pou kapteur sa a, yo itilize nan mesaj li yo | Vid |
| Voye kloch | Mete yon karaktè kloch nan alèt yo | Etenn |
| Entèval difizyon eta | Konbyen fwa pou voye eta kapteur a, menm si pa gen anyen ki detekte. **Pa fikse** voye sèlman lè deteksyon |  Pa fikse |
| Kalite Deklanche | Kijan eta pin nan kòresponn ak yon evènman deteksyon: **Wo**, **Ba**, **Fwonti Monte**, **Fwonti Desann**, **Fwonti Tou de Wo**, oswa **Fwonti Tou de Ba** | Wo |
| Itilize Pull-up entèn | Aktive rezistans pull-up entèn pin nan | Etenn |

### Modil Konte Paks

Konteur moun ki itilize demann sonde Wi-Fi ak BLE. Li konte aparèy ki tou pre yo lè li koute pasif demann sonde ke telefòn ak laptop voye lè y ap chèche rezo. Disponib sèlman sou aparèy ESP32. Kont yo apwoksimatif, paske yon sèl moun ka pote plizyè aparèy, kidonk modil la bon pou estime trafik pye nan tèt chemen oswa nan kote evènman yo.

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| Seyil BLE (dBm) | Menm limit pou anons BLE yo | 0, ke mikwojisyèl la trete kòm −80 dBm |
| Konteur PAX Aktive | Limen konte moun yo. Wi-Fi ak Bluetooth dwe tou de etenn sou node a pou li mache | Etenn |
| Entèval mizajou | Konbyen fwa pou rapòte kont yo | — |
| Seyil WiFi (dBm) | Inyore sonde Wi-Fi ki pi fèb pase sa a, pou aparèy lwen yo pa konte | 0, ke mikwojisyèl la trete kòm −80 dBm |

### Modil Mesaj Estati

Mesaj estati a pa gen ekran modil. Yo modifye l ansanm ak rès idantite node a, sou
[Paramèt — Aparèy & Itilizatè](settings-radio-user#pwofil-itilizatè).

### Modil Baliz Mesh

Difize yon envitasyon pou mesh ou a, epi resevwa envitasyon nan men lòt yo. Antre a parèt sèlman sou node ki fè mache mikwojisyèl 2.8.0 oswa pi resan. Gade [Dekouvèt Mesh Lokal](discovery) pou gid konplè a.

### Modil TAK

Entegrasyon Team Awareness Kit pou travay ak ATAK ak WinTAK. Antre a make **TAK (ATAK)**. De bagay dwe vrè anvan li parèt nan lis modil yo: node a fè mache mikwojisyèl 2.8.0 oswa pi resan, epi **Wòl Aparèy** li sou **Paramèt → Konfigirasyon aparèy → Aparèy** mete sou **TAK** oswa **TAK Tracker**. Gade [Entegrasyon TAK](tak) pou konfigirasyon ak itilizasyon detaye yo.

## Administrasyon

### Administrasyon lwen

Administrasyon lwen chanje paramèt yon lòt node sou mesh la. Node sib la dwe lis kle piblik node ou a kòm youn nan antre **Kle Admin** li yo, ki mete sou ekran **Paramèt → Sekirite** li.

1. Tape node sib la nan lis node yo pou louvri ekran detay li.
2. Nan kat **Administrasyon**, tape **Administrasyon lwen**. Aplikasyon an premye etabli yon sesyon ak node a, epi li montre *Ap etabli sesyon lwen…*, apre sa li louvri **Paramèt** li.
3. Modifye konfigirasyon an.
4. Tape **Sove** oswa **Sove & rekòmanse**. Chanjman yo voye sou mesh la.

### Aksyon aparèy

**Paramèt → Administrasyon** kenbe aksyon yon sèl fwa, chak dèyè yon fenèt konfimasyon:

| Aksyon | Sa li fè |
|---|---|
| Mete lè a | Voye revèy telefòn ou a nan node a |
| Rekòmanse | Rekòmanse node a |
| Rekòmanse nan mòd DFU | Rekòmanse yon node nRF52 nan bootloader li, kote li rete etenn sou mesh la jouk yo flache nouvo mikwojisyèl oswa li reyinisyalize. Sou bootloader 2.6.0 ak pi resan li kòmanse mikwojisyèl ki enstale apre 6 minit san okenn aktivite mizajou. Montre sèlman pou node nRF52 |
| Etenn | Etenn node a |
| Retounen nan defo fabrik | Retounen chak paramèt nan defo fabrik li |
| Reyinisyalize NodeDB | Efase baz done node a. Fenèt sa a gen yon bouton **Konsève Favori?** |

> ⚠️ **Avètisman:** Retounen nan defo fabrik efase tout paramèt, kanal ak kle yo, epi sa pa ka anile. Anvan ou reyinisyalize, itilize **Ekspòte konfigirasyon** pou sove paramèt node a ak **Kle sovgad** nan ekran Sekirite a pou sove kle li yo, pou ou ka remete tou de apre sa.

### Sovgad & Restore

**Paramèt → Sovgad & Restore** ekri tout konfigirasyon node konekte a nan yon fichye ak **Ekspòte konfigirasyon**, epi li yon fichye sove ankò ak **Enpòte konfigirasyon**. Paramèt Jesyon Trafik yo ekspòte men yo pa aplike lè w enpòte. Ekspòte anvan yon retounen nan defo fabrik, oswa pou kopye konfigirasyon yon node sou yon lòt. Seksyon an parèt sèlman pou pwòp node ou a, pa sou administrasyon lwen.

Menm seksyon an sove done aplikasyon an pou yon node: mesaj ak node yo jan yo sere nan aplikasyon an, pa paramèt node a.

- **Sove done aplikasyon** sove done sa a nan yon fichye ki gen non node a ak dat la. Li gen ladan tou randone yo ak foto yo, rezilta planifikatè ou sonje yo, istwa aparèy yo, zòn pwopagasyon ou sove yo, kouch kat ou enpòte yo ak konvèsasyon ak memwa asistan an. Restore a ajoute yo epi li pa efase lòt yo (lis rezilta planifikatè a ak istwa menm aparèy la pran nan backup la). Kat ou telechaje yo, tèren an, batiman yo ak modèl yo rete andeyò backup la.
- **Restore done aplikasyon** ranplase mesaj ak node aplikasyon an pou node sa a ak yon sovgad, apre yon konfimasyon.
  Li aksepte sèlman yon sovgad ki pa domaje, ki te fèt pa yon aplikasyon ki gen menm vèsyon baz done a.
  Restore a pran efè apre ou rekòmanse aplikasyon an epi rekonekte ak node sa a.

Tou de dekonekte node a an premye, apre ou mande, epi yo aji sou done node ki te konekte a. San okenn node konekte, yo aji sou node ki te konekte pi resan. Yo rete dezaktive, ak liy *Konekte ak yon aparèy an premye. Pa gen done aplikasyon pou sove oswa restore toujou.*, jouk aplikasyon an sere done pou kèk node.

### Avanse

**Paramèt → Avanse** rasanble zouti ki li oswa reekri eta lokal yo, epi li montre sèlman pou pwòp node ou a tou: **Mizajou mikwojisyèl** sou materyèl ki kapab OTA, **Netwaye baz done node yo**, **Sèvè TAK**, **Dekouvèt Mesh Lokal**, ak **Panèl Debug** la.

#### Netwaye baz done node yo

Retire node yo nan baz done node ou a — nan kopi aplikasyon an *ak* nan pwòp kopi node a, kidonk sa pa yon netwayaj ki sèlman afichaj. De filtr yo konbine olye yo aji separe; ekran an di li kòm *Chwa yo ajoute.*

- **Netwaye node ki te wè pou dènyèman plis pase N jou** — toujou aplike. Glisè a ale soti nan 7 jou a
  365 epi li kòmanse nan 30; ak **Netwaye sèlman node ki pa konnen** limen, plancher li desann a 0.
- **Netwaye sèlman node ki pa konnen** — retrési menm netwayaj la nan node ki pa janm voye enfòmasyon itilizatè yo.
  Limit laj la toujou aplike anlè li.

Ekran an lis node ki nan fil pou efase pandan ou deplase filtr yo. **Netwaye kounye a** fè netwayaj la, apre yon lòt konfimasyon, epi li pa ka anile. Node ki favori yo, node ignore yo, ak node ki gen yon kle piblik ke yo tande nan sèt dènye jou yo pa janm retire, kèlkeswa filtr yo — sa esplike poukisa lis nan fil la ka pi kout pase ou espere.

#### Panèl Debug

Louvri onglè **Pake** ak **Jounal aplikasyon** pou gade, filtre, ak ekspòte sòti dyagnostik. Gade [Jounal Debug](debug-logs) pou gid konplè a.

### Paramèt Aplikasyon

Seksyon **Aplikasyon** nan ekran **Paramèt** konfigire aplikasyon an olye node a, epi li parèt sèlman lè pwòp node ou a chwazi. Li gen, nan lòd:

- **Pèmèt analiz ak rapò erè.** — chwazi pou oswa kont dyagnostik. Sèlman vèsyon Google Play.
- **Bay pozisyon telefòn lan bay mesh la** — pataje pozisyon telefòn sa a lè node a pa gen yon fiks GPS.
  Li bezwen pozisyon egzak: si yo pèmèt pozisyon apwoksimatif, limen l mande pozisyon egzak.
  Pandan telefòn lan rete tou dwat, GPS li repoze: apre twa fiks youn dèyè lòt nan menm zòn lan, nan presizyon node ou a pataje pozisyon li a, aplikasyon an sispann mande pozisyon jouk telefòn lan bouje, epi node a kontinye difize dènye pozisyon an. GPS la rete limen lè okenn kanal pa pataje yon pozisyon, nan presizyon konplè, sou wòl Pèdi ak Jwenn, oswa sou yon telefòn ki pa gen kapteur mouvman.
- **Kodaj konpak pou Sirilik** — ki jan karaktè ki sanble youn ak lòt nan non yo trete.
- **Lang**, **Tèm**, ak **Inite**. Anplis tèm klè, sonm ak dinamik, **Tèm** gen de tèm **nwa ak blan** (klè: fon blan ak tèks nwa, sonm: fon nwa ak tèks klè). Nan yo tout enteryè aplikasyon an se nyans gri, sa ki gen ladan siyal, graf, koulè node yo ak kat la. Dyalòg ak meni ka montre kèk koulè toujou. **Inite** se metrik, enperyal, oswa swiv sistèm nan, epi
  se antre [Inite & Lokal](units-and-locale) voye ou ale.
- **Montre dat konplè mesaj yo**.
- **Limit kach baz done aparèy la**, ki mete konbyen istorik yo kenbe.
- **Ekspòte pake tès pòte**, **Ekspòte tout pake** ak **Ekspòte baz done node yo**.
- **Disposisyon node** — konbyen detay chak liy lis node yo montre.
- **Pwovizyon Wi-Fi pou mPWRD-OS** — gade [Koneksyon yo](connections).
- **Filtr mesaj** — kache mesaj ki rive ki gen mo ou fè lis yo.
  San mo ki konfigire, li pa fè anyen.
- **IA Sistèm** — parèt sèlman kote fonksyon aplikasyon yo disponib;
  gade [Fonksyon Aplikasyon yo](app-functions).

Yon seksyon **Pèmisyon** chita anlè **Aplikasyon**, pou yon itilizatè ki sote yon pèmisyon pandan entwodiksyon an ka retounen jwenn li. **Enfòmasyon** chita anba l, ak **Montre entwodiksyon**, **Notifikasyon aplikasyon**, **Paramèt sistèm**, **Sou**, vèsyon aplikasyon an, ak **Chirpy Hop**, jwèt kous la. **Èd & Dokimantasyon** ferme ekran an.

### Sou

**Paramèt → Sou** pote idantite pwòp aplikasyon an olye node a, nan twa seksyon:

- **Kisa MT_SW ye?** — yon kout deskripsyon pwojè a.
- **Aplikasyon yo** — louvri ak **Ou bezwen materyèl?**, yon karousèl vire ak popilè aparèy
  ki bay lyen pou kote pou achte youn.
  Li lis tou depo GitHub la, vèsyon aplikasyon k ap mache a, ak **Remèsiman** (gade pwochen seksyon an).
- **Enfòmasyon pwojè** — lyen pou sit entènèt la, pou dokimantasyon sa a,
  ak pou lisans GNU GPL v3 aplikasyon an pibliye anba li.

Pye paj la eksplike dwa otè yo ak ke aplikasyon an se yon lojisyèl lib san garanti, ke ou ka redistribye anba menm lisans lan.

### Remèsiman

Ateri nan **Sou**, sa lis tout bibliyotèk lojisyèl lib aplikasyon an gen ladan, ak lisans yo, yo jenere pandan konstriksyon pa AboutLibraries.

### Rezoud pwoblèm administrasyon lwen

- **"Pa ka rive node a — eseye ankò oswa pwoche."** Node sib la ka andeyò distans oswa hors liy, oswa li pa lis kle piblik node ou a kòm yon kle admin. Verifye antre **Kle Admin** yo sou node sib la.
- **"Konekte ak yon aparèy pou administre node lwen."** Pwòp node ou a pa konekte. Rekonekte l sou ekran [Koneksyon yo](connections).
- **Chanjman yo pa aplike** — gen kèk paramèt ki bezwen yon rekòmansman pou pran efè. Eseye aksyon Rekòmanse apre ou sove.

## Sijè ki gen rapò

- [Paramèt — Aparèy & Itilizatè](settings-radio-user) — paramèt nwayo node ak pwofil itilizatè a
- [Referans konfigirasyon modil](https://meshtastic.org/docs/configuration/module) — dokimantasyon modil detaye sou meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — kesyon ki pi komen yo sou meshtastic.org
