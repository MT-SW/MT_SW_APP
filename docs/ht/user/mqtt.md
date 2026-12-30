---
title: MQTT
parent: Gid Itilizatè
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT konekte rezo mesh ou a ak entènèt, sa ki pèmèt kominikasyon sou distans lontan pi lwen pase pòte radyo a.

## Apèsi

Modil MQTT konekte node ou a ak yon kourtye MQTT, sa ki pèmèt:
- Mesaj rive ba node ki sou lòt mesh fizik yo atravè entènèt
- Entegrasyon ak sistèm otomatizasyon kay ak sistèm siveyans
- Pibliye pozisyon node yo sou kat piblik mesh la
- Chèn done pèsonalize pou jounalizasyon ak alèt

## Ki jan li mache

```text
[Node ou] → Radyo → [Node pòtay ak Wi-Fi] → Kourtye MQTT → [Pòtay lwen] → Radyo → [Node lwen]
```

Yon node pòtay ki gen aksè entènèt (Wi-Fi oswa Ethernet) pibliye mesaj mesh yo sou yon sijè MQTT. Pòtay lwen ki abonnen nan menm sijè a mete mesaj sa yo nan mesh lokal yo.

## Konfigirasyon

### Aktive MQTT

1. Ale nan **Paramèt → Konfigirasyon modil → MQTT**.
2. Limen **MQTT Aktive**.
3. Konfigire koneksyon ak kourtye a:

| Paramèt | Deskripsyon | Defo |
|---------|-------------|---------|
| **Adrès** | Non lame kourtye MQTT la. Vid vle di kourtye piblik la | mqtt.meshtastic.org |
| **Non itilizatè** | Otantifikasyon kourtye a | meshdev |
| **Modpas** | Otantifikasyon kourtye a | large4cats |
| **Chifreman aktive** | Pake pibliye yo rete chifre ak kle kanal la | Aktive |
| **Sòti JSON aktive** | Montre sèlman pou yon node sou mikwojisyèl ki pi ansyen pase 2.8, oswa pandan paramèt la toujou limen. Gade [Fòma mesaj yo](#fòma-mesaj-yo) | Dezaktive |
| **TLS Aktive** | Koneksyon sekirize ak kourtye a | Dezaktive |
| **Sijè Rasin** | Sijè debaz pou mesaj yo. Lèt nan nenpòt script yo aksepte. Yon chan vid itilize defo mikwojisyèl la | `msh`, node a rekri l kòm `msh/<REGION>` lè ou mete yon rejyon pandan li itilize kourtye piblik la |
| **Pwoksi kliyan MQTT** | Relè MQTT atravè aplikasyon konekte a | Dezaktive |
| **Rapò kat** | Rapòte pozisyon sou kat piblik la | Dezaktive |

Yon rasin node a ta rejte fè chan an vin wouj epi bloke **Sove**: espas oswa karaktè kontwòl, `+` oswa `#`, yon bwa oblik nan fen, de bwa oblik youn dèyè lòt, oswa yon dènye segman `2`. Chan an aksepte 31 bayt pou pi plis (æ, ø ak å konte pou de) epi li inyore tape ki pase lè sa.

### Estati koneksyon ak Teste koneksyon

Anlè ekran paramèt MQTT la montre estati relè aplikasyon sa a fè mache a: **Konekte**, **Ap konekte…**, **Ap rekonekte…**, **Dekonekte**, oswa **Inaktif**. Li di **Inaktif** chak fwa aplikasyon an pa relè, ki gen ladan ka nòmal kote node a rive kourtye a pa pwòp Wi-Fi oswa Ethernet li. Koneksyon pwòp node a ak kourtye a pa rapòte isit la.

Lè kourtye a aksepte koneksyon an men li refize yon abònman, estati a di non sijè yo refize ak rezon kourtye a: *Konekte, men kourtye a refize tout sijè yo* lè pa gen youn ki aksepte, oswa *Konekte, men kourtye a refize* ki swiv sijè yo lè se sèlman kèk. Lis kontwòl aksè kourtye a se kòz ki pi komen an.

**Teste koneksyon** tcheke kourtye a anvan ou voye paramèt yo nan node a, epi li fè diferans ant pwoblèm yo: non lame a pa rezoud, koneksyon TCP refize, TLS echwe, tantativ la depase delè a, oswa kourtye a rejte non itilizatè ak modpas ou yo epi di rezon an.

Sou òdinatè, yon kourtye ki gen sètifika ki sòti nan yon otorite sètifika prive mache lè sistèm opere a fè konfyans ak otorite sa a. Rekòmanse aplikasyon an apre ou ajoute otorite a.

Nan aplikasyon web la, navigatè a rive ak yon kourtye sèlman pa WebSocket. Ak yon adrès kourtye ki pa gen anyen, tankou `mqtt.meshtastic.org` ki gen ladan, **Teste koneksyon** ak **Jwenn sijè bò kote ou** sispann ak mesaj "Yon navigatè rive MQTT sèlman pa WebSocket. Mete adrès kourtye a nan URL wss:// li.", epi estati a fè menm bagay la yon fwa **Pwoksi kliyan MQTT** fè aplikasyon an relè; san li, estati a rete **Inaktif**. Sa kouvri sèlman sa aplikasyon an menm konekte ak li; yon node ki rive kourtye a pa pwòp Wi-Fi li pa afekte.

### Jwenn sijè bò kote ou

Sijè rejyon an (`msh/US`) pote tout pòtay nan rejyon an. **Jwenn sijè bò kote ou**, anba chan sijè rasin lan, koute kourtye a pandan yon minit epi li lis rasin ki pi etwat ki itilize bò kote ou, ak kantite node ke yo tande sou chak.

- **Bò kote ou** lis rejyon an, apre sa peyi a lè kourtye a montre l ap itilize (`msh/EU_868/DE`),
  apre sa eta oubyen pwovens ou ak vil ou, yo rele yo dapre pozisyon node a
  oswa, si pa gen youn, dapre kote telefòn oswa òdinatè ou itilize a.
  Non kote yo soti nan geocoder aparèy sa a lè li gen youn (Android), ki ka chèche yo sou entènèt; pozisyon an menm pa janm rive nan kourtye a.
  Rasin kominote ki pa di kote yo ye nan non yo (`msh/US/DMV`) swiv lè yo sèvi zòn ou, soti nan yon répertwa aplikasyon an mete ajou nan API Meshtastic la.
- **Sijè aktif** lis tout lòt rasin yo tande. Rasin ki anba eta oubyen vil ou yo parèt premye,
  apre sa rasin nan eta vwazen yo, epi lòt yo.
- **Sijè pèsonalize** aksepte nenpòt rasin node a aksepte: jiska 31 bayt (lèt tankou æ, ø ak å pran de),
  san bwa oblik nan fen, san `+` oswa `#`.
  Sijesyon yo kenbe lèt pwòp kote ou a, kidonk yon rasin tankou `msh/EU_868/NO/Østlandet` ofri epi sove jan li ekri.

Jwenn lan sèlman abònen epi pa pibliye anyen. Chwazi yon sijè ranpli chan sijè rasin lan, epi anyen pa rive nan node a jouk ou sove. Li mande rejyon LoRa a mete. San pozisyon, oswa sou òdinatè, li lis rejyon an ak tout rasin li tande.

### Pwoksi MQTT nan aplikasyon sa a

Si node ou pa gen aksè entènèt pa pwòp li, li ka itilize aplikasyon an kòm pòtay MQTT li. Limen **MQTT Aktive** ak **Pwoksi kliyan MQTT** nan konfigirasyon modil la. Aplikasyon an apre sa relè trafik MQTT ant node a ak kourtye a atravè koneksyon entènèt telefòn oswa òdinatè ou a.

Bouton **Pwoksi MQTT nan aplikasyon sa a** anlè ekran paramèt MQTT la montre si relè sa a ap mache epi li ba ou pouvwa pou koupe l (oswa rekòmanse l) touswit, san modifye ak resovgade konfigirasyon MQTT node a. Yon sijè rasin ki gen `+` oswa `#` kanpe relè a ak **MQTT kanpe: sijè rasin lan gen + oswa #. Retire l nan paramèt MQTT.** Retire karaktè a, sove paramèt MQTT yo, epi limen relè a ankò lè node a rekonekte.

Sou Android, aplikasyon an kenbe telefòn nan reveye pandan relè a konekte ak broker la, kidonk mesaj yo kontinye pase menm lè ekran an etenn. Sa konsome plis batri. Etenn bouton an lè w pa bezwen relè a.

### Kourtye piblik pa defo

Kominote a jere yon kourtye piblik nan `mqtt.meshtastic.org`. Li fèt pou itilizasyon jeneral ak tès.

Lè aplikasyon sa a relè MQTT pou node a, koneksyon ak kourtye sa a toujou itilize TLS sou pò 8883 menm lè **TLS Aktive** etenn. Mizajou sa a se pa aplikasyon an, epi bouton an di sa. Yon node ki rive kourtye a pa pwòp Wi-Fi oswa Ethernet li pa fòse anyen: li itilize **TLS Aktive** jan li sere l, kidonk limen l tèt ou oswa node a konekte san chifreman sou pò 1883. Pou nenpòt lòt kourtye, bouton an deside nan tou de ka. Yon pò ki ekri nan adrès la, tankou `broker.example.com:8884`, rete; san youn, TLS itilize pò 8883 epi koneksyon senp itilize 1883.

> 🔒 **Konfidansyalite:** Mesaj sou kourtye piblik la ka li pa nenpòt moun ki abonnen. Toujou itilize chifreman kanal pou kominikasyon prive.

### Kourtye prive

Pou plis konfidansyalite ak kontwòl, ou ka fè kourtye MQTT pa pwòp ou:
- Mosquitto (lejè, lib)
- HiveMQ
- EMQX

Konfigire node ou pou li pwente sou kourtye prive ou a ak non itilizatè ak modpas ki bon.

## Rapò kat

Lè **Rapò kat** limen, node ou a pibliye yon rapò kat peryodikman sou kourtye a. Rapò a sòti san chifreman, kèlkeswa kle kanal ou yo itilize, epi li pote ID node ou, long non ak kout non, pozisyon apwoksimatif, modèl materyèl, wòl, vèsyon mikwojisyèl, rejyon LoRa, preset modem, ak non kanal prensipal la.

Lè ou limen l, yon kat konsantman louvri. Limen **Mwen dakò.** epi chwazi yon **Entèval pibliye kat** nan yon èdtan oswa plis — ekran an pa sove jouk ou fè sa. Yon glisè, san etikèt pwòp li, mete presizyon pozisyon an soti nan 12 a 15, epi aplikasyon an montre presizyon ki rezilte a kòm yon distans ±, kidonk ou ka pibliye yon pozisyon apwoksimatif olye yon pozisyon egzak.

Rapò yo parèt sou [meshmap.net](https://meshmap.net) ak sèvis kat kominote sanblab yo.

> 🔒 **Konfidansyalite:** Yon rapò kat ka li pa nenpòt moun ki abonnen nan kourtye a. Kite **Rapò kat** etenn si ou pa vle pibliye pozisyon apwoksimatif ou.

## Uplink vs Downlink

| Direksyon | Deskripsyon |
|-----------|-------------|
| **Uplink** | Mesaj soti nan mesh → kourtye MQTT la |
| **Downlink** | Mesaj soti nan kourtye MQTT la → mesh |

Uplink ak downlink se paramèt pa kanal, pa paramèt modil MQTT la. Louvri **Paramèt → Kanal**, tape kanal la, epi itilize **Uplink MQTT aktive** ak **Downlink MQTT aktive**. Chak kanal ou vle pase deyò bezwen uplink limen, epi chak kanal ou vle trafik MQTT antre andedan bezwen downlink limen.

## Fòma mesaj yo

Pòtay yo pibliye pake kòm pwotobuf mesh binè sou sijè `/2/e/`, sa ki se sa pon mesh nod-a-nod la itilize.

Mikwojisyèl 2.7 ak pi ansyen ka pibliye tou JSON ki ka li pa moun sou sijè `/2/json/` pou itilizatè andeyò mesh la, tankou tablo bò ak otomatizasyon kay, lè `json_enabled` limen. Mikwojisyèl 2.8 retire sipò JSON epi inyore chan an. Aplikasyon an montre **Sòti JSON aktive** sèlman pou yon node sou ansyen mikwojisyèl, oswa pandan paramèt la toujou limen, epi pandan li limen, pwoksi MQTT pwòp aplikasyon an abonnen tou sijè `/2/json/` epi dekode chaj sa yo.

## Chifreman ak konfidansyalite

Konprann modèl chifreman an kouch yo:

1. **Chifreman kanal** fèt sou mesh la *anvan* MQTT. Si kanal ou a gen yon PSK, chaj MQTT lan deja chifre — kourtye a ak nenpòt abonnen wè sèlman tèks chifre a.
2. **Chifreman aktive** (paramèt modil la) deside ki kopi pake pòtay la pibliye — se pa yon kouch siplemantè. Kite l limen epi kourtye a resevwa pake a toujou chifre ak kle kanal ou a. Etenn li epi pòtay la pibliye pake dechifre a, kidonk nenpòt moun ki abonnen sou sijè a li mesaj ou yo nan tèks klè. Etenn li sèlman lè ou posede kourtye a epi ou vle chaj senp pou yon tablo bò.
3. **TLS** chifre koneksyon TCP ak kourtye a menm, sa ki anpeche moun espyone nan nivo rezo a.

> 🔒 **Sekirite:** Kanal piblik pa defo a gen yon kle li konnen byen. Mesaj sou kanal pa defo ki voye via MQTT se **pa chifre** an reyalite — nenpòt moun ka dekode yo. Toujou itilize yon PSK pèsonalize pou kominikasyon prive.

## Bon pratik

- Itilize chifreman nivo kanal (PSK) sou kanal ki pase nan MQTT
- Pa limen MQTT sou yon node ki pa gen aksè entènèt pa pwòp li, sòf si **Pwoksi kliyan MQTT** limen (node a mete mesaj li pa ka voye nan fil epi li gaspiye memwa)
- Itilize yon kourtye prive pou enstalasyon ki sansib
- Pran swen tan nan lè lè ou downlink mesaj ki soti nan sijè MQTT ki okipe anpil — chak mesaj downlink konsome tan nan lè sou mesh lokal ou a
- Konsidere limen uplink sèlman si ou bezwen sèlman siveye mesh ou a alwen san fè mesaj retounen

## Rezoud pwoblèm

### MQTT pa konekte

- **Tcheke Wi-Fi** — node pòtay la dwe gen yon koneksyon entènèt aktif (Wi-Fi oswa Ethernet). MQTT pa mache sou lyen radyo LoRa a menm.
- **Verifye non itilizatè ak modpas** — ak move non itilizatè ak modpas, pifò kourtye echwe san yo pa di anyen — tcheke ankò pou espas ki rete nan fen.
- **Paravan dife** — pò 1883 (MQTT) oswa 8883 (MQTT sou TLS) dwe aksesib. Gen kèk rezo ki pèmèt sèlman trafik web (pò 80 ak 443).
- **Rezolisyon DNS** — si w ap itilize yon non lame kourtye pèsonalize, verifye node a ka rezoud li. Eseye adrès IP kourtye a dirèkteman.

### Mesaj pa pase

- **Tcheke paramèt uplink/downlink** — si se sèlman uplink ki aktive, mesaj yo ale soti nan mesh pou ale nan MQTT men yo pa retounen. Aktive downlink sou pòtay k ap resevwa a.
- **Kanal ki pa matche** — tou de pòtay yo dwe pataje menm kanal ak menm PSK. Yon pa matche vle di mesaj yo chifre ak kle diferan epi parèt kòm fatra.
- **Sijè ki pa matche** — tou de pòtay yo dwe itilize egzakteman menm sijè rasin lan. Sou kourtye piblik la, mete yon rejyon reekri yon rasin defo nan `msh/<REGION>` (pou egzanp `msh/US`), kidonk pòtay nan diferan rejyon pa rankontre jouk ou bay tou de menm rasin eksplicit la. Mikwojisyèl 2.8.0 ak pi ansyen reekri tou yon rasin ki kòmanse ak `msh` sou yon kourtye prive.
- **Ignore MQTT limen** — nan yon rejyon ki gen limit sik devwa, node a limen **Ignore MQTT** (konfigirasyon LoRa, **Avanse**) lè ou mete rejyon an, epi apre sa li jete chak pake ki te rive l pa MQTT. Etenn li sou node k ap resevwa yo, pa sèlman sou pòtay la.
- **OK pou MQTT etenn** — sou yon kourtye piblik, yon pòtay monte pake lòt node yo sèlman lè node ki voye a gen **OK pou MQTT** (konfigirasyon LoRa, **Avanse**) limen. Pwòp trafik ou pase nan tou de fason; sa vwazen ou yo pa pase jouk yo chwazi l.

## Sijè ki gen rapò

- [Paramèt — Modil & Administrasyon](settings-module-admin) — referans konfigirasyon modil MQTT la
- [Mesaj & Kanal](messages-and-channels) — chifreman kanal ak konfigirasyon PSK
- [Gid entegrasyon MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — dokumantasyon MQTT detaye sou meshtastic.org
