---
title: Node yo
parent: Gid Itilizatè
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Node yo

Ekran Node yo montre tout node ki vizib sou mesh ou an.

## Lis node yo

Lis node yo montre tout node ke node ou a tande, ki gen ladan:
- **Non node a** — long non node a, oswa non ou te bay li (gade [Non afichaj yo](#non-afichaj-yo))
- **Kout non** — idantifyan 4 karaktè
- **Kalite siyal** — SNR, RSSI, ak yon mo kalite, yo montre sèlman pou node ke node ou a tande dirèkteman. Nan disposisyon Konplè, yon node ki rive pa yon relè montre kantite hop li isit la; yon node ke yo tande sèlman sou MQTT pa montre ni youn ni lòt
- **Dènyèman tande** — tan depi dènye kominikasyon
- **Distans** — distans estime (si pozisyon yo pataje)
- **Elevasyon** — altitid nan dènye pozisyon node a, yo montre sèlman lè pozisyon an gen youn
- **Batri** — nivo batri node a alwen (si telemetri aktive)

### Chwazi sa lis la montre

Lis la gen de dansite, mete nan **Paramèt → Disposisyon Node**. **Konplè** montre tout chan node a rapòte epi kache sa li pa rapòte. **Konpak** mete plis node sou ekran an epi kite ou chwazi chan yo tèt ou — **Pouvwa**, **Lè dènyèman tande**, **Lè dènyèman tande relatif**, **Distans ak Direksyon**, **Hop lwen**, **Siyal (sèlman dirèk)**, **Kanal**, ak **Aparèy & Wòl**. Bouton **Metrik anviwònman** an aplike pou tou de dansite yo. Yon apèsi anlè bouton yo montre efè a anvan ou kite ekran an.

### Done siplemantè anba yon node

Liy siplemantè anba chak node gen twa pati, yo limen yo nan **Paramèt → Disposisyon node**:

- **Metrik anviwònman** — vòltaj ak kouran nan kapteur a (nan pake telemetri anviwònman oswa pouvwa a; vòltaj ki bò pousantaj batri a pa repete) anlè, ak tout kapteur tan yo anba yo (tanperati, imidite, presyon, van, lapli, limyè, UV ak lòt). Li pran tout liy ki nesesè.
- **Estatistik siplemantè → Eter** — ak etikèt kout (san yo lè "Sèlman ikòn" aktive). Yon node ki gen kantite hop montre yo sèlman kòm ikòn, sou bò dwat liy "Hop" la, san liy siplemantè: itilizasyon kanal ak tan nan lè (pou node ki pa pa ou, paske pa ou a deja montre yo pi wo) ak nivo bri plansè a (ak korijans LNA, si yon sèl li mete).
- **Estatistik siplemantè → Pake** — yon liy separe sou bò dwat: TX, RX, B (move), D (doublon) ak Relè (transmèt).
- **Estatistik siplemantè → Materyèl** — yon liy separe sou bò dwat: CPU, memwa ki itilize (RAM), flash ak PSRAM, ak fòs siyal Wi-Fi node a.

Twa opsyon estatistik yo aktive pa defo. Se sèlman dènye done pake node a yo montre, san istorik ni mezi dirèk; si dènye pake a pa t gen yon valè, yo pran li nan yon pake pi ansyen. Chan ke yon node pa voye yo kache.

Afichaj: **Paj** (yon paj nan yon fwa; paj yo chanje poukont yo, epi glise dwat oswa goch chanje yo ak men epi kanpe chanjman otomatik la pou yon ti moman) oswa **Tout ansanm**. Bouton **Sèlman ikòn (san etikèt)** travay poukont li, kèlkeswa disposisyon an; bouton (i) ki akote li eksplike ikòn yo. Apèsi nan paramèt yo reflete tout bouton yo an menm tan.

### Endikatè Eta Node

| Endikatè | Sa li vle di |
|-------|---------|
| Tan dènyèman tande an vèt | Node tande nan 2 dènye èdtan yo |
| Tan dènyèman tande nòmal | Node pa tande depi plis pase 2 èdtan |
| Tan dènyèman tande an oranj ak ikòn siyal bare | Pa tande depi paramèt LoRa node ou a chanje, konsa li pa ka rive isit la |
| Non bare | Node ou te ignore |
| ⭐ Favori | Node ke ou make kòm favori. |

Pa gen yon nivo "absan" separe, men eta oranj san ka rive a priyorite sou eta vèt la: yon node ka an liy
epi toujou pa ka rive sou paramèt aktyèl ou yo. Node ke yo konnen sèlman sou MQTT yo pa janm montre kòm pa ka rive.
Eta oranj lan mande node ou a sou mikwojisyèl 2.8.1 oswa pi resan, premye vèsyon ki rapòte
ki node li tande sou paramèt LoRa aktyèl li yo.

### Koulè batri sou lis la

Nivo batri sou lis node yo gen koulè pou ou ka wè sitiyasyon kouran an dapre yon sèl gade. Koulè yo menm jan ak tout lòt kote nan aplikasyon an:

| Koulè | Nivo batri | Sa li vle di |
|-------|---------------|---------|
| Lò | 50% ak plis (ak kouran ekstèn) | Bon |
| Wouj | 20% a 49% | Pase pas: lè pou panse chaje |
| Vyolèt | Anba 20% | Ba: node a ka tonbe sou rezo a talè |

Yon node sou kouran ekstèn (adaptè, panno solè) parèt chaje nèt.

### Sante rezo a ak koulè yo

Ekran **Sante Rezo** montre kijan tout node yo ap fè an menm tan. Anlè gen yon sèk ak pwopòsyon node ki nan bon eta, kantite node nan chak eta, ak konbyen ki an liy. Chak onglè (Kouran, Siyal, Eter, Anviwònman, Resous, Trafik, Vwazen) gen yon ikòn nan koulè node ki pi mal nan onglè sa a.

| Koulè | Sa li vle di |
|-------|-------------|
| Lò | Bon |
| Wouj | Pase pas |
| Vyolèt | Pòv |
| Blan (nwa sou tèm klè) | Trè pòv |
| Gri | Pa gen done pou jije |

Limit sou chak onglè:

- **Kouran**: bon: 50% oswa plis, oswa kouran ekstèn; pase pas: 20-49%; pòv: 5-19%; trè pòv: anba 5%.
- **Siyal**: koulè yon nod swiv nivo bri li (noise floor), apre koreksyon LNA si yo mete l: bon anba -100 dBm; pase pas soti -100 rive -90 dBm; pòv soti -90 rive -80 dBm; trè pòv soti -80 dBm rive anwo. Gwo nimewo ki nan lis la se jisteman nivo bri sa a. SNR (sou graf yo, nan rezime a ak nan rapò a) yo evalye l tankou nan lis nod yo, dapre preset ak paramèt radyo a, gade [Ki jan Mèt Siyal MT_SW la mache](signal-meter).
- **Eter** (itilizasyon kanal): bon: anba 15%; pase pas: 15-25%; pòv: 25-40%; trè pòv: 40% oswa plis.
- **Vwazen**: bon: 3 oswa plis; pase pas: 2; pòv: 1; trè pòv: 0.
- **Anviwònman, Resous, Trafik**: pa gen jijman koulè; kat la montre konbyen node ki rapòte done.

Bouton **Sèlman pwoblèm** kenbe sèlman node yo jije pòv oswa trè pòv. Bouton (i) nan tèt ekran an raple ou koulè sa yo ak limit yo pou onglè ou chwazi a.

Lè ou tape sou yon node, detay li louvri. La ou ka wè menm done a nan kat fason: **Liy** (ak zòn koulè), **Jojomèt**, **Ba** ak **Kat chalè**, epi pou batri, SNR ak itilizasyon kanal tou yon bann **Tan nan chak eta**. Ikòn **Rezime** nan tèt ekran an louvri yon rezime tout rezo a ak graf; ou ka pataje li oswa sove li kòm PDF, paj HTML, Markdown, tèks oswa CSV.

### Wòl node yo

Node yo ka konfigire ak diferan wòl ki afekte konpòtman yo nan mesh la:

| Wòl | Deskripsyon |
|------|-------------|
| Kliyan | Node estanda pou itilizatè final |
| Baz Kliyan | Trete trafik node favori yo kòm priyorite Routeur Ta; tout lòt trafik kòm Kliyan |
| Kliyan Silans | Resevwa men pa revoye |
| Kliyan Kache | Tankou Kliyan Silans, plis li kache nan lis node yo |
| Routeur | Priyorize transmisyon mesaj; rete reveye pou relè |
| Routeur Ta | Node enfrastrikti ki re-difize yon sèl fwa, men sèlman apre tout lòt mòd yo (bay kouvèti siplemantè) |
| ~~Routeur Kliyan~~ | ⚠️ **Pa itilize ankò** (retire nan mikwojisyèl 2.3.15) — pa ka chwazi ankò; itilize Routeur oswa Kliyan olye |
| ~~Repeater~~ | ⚠️ **Pa itilize ankò** (retire nan mikwojisyèl 2.7.11) — pa ka chwazi ankò; itilize Routeur olye |
| Tracker | Optimize pou rapò pozisyon ak entèval regilye |
| Kapteur | Optimize pou rapò telemetri |
| TAK | Travay ak sistèm TAK (voye/resevwa CoT) |
| TAK Tracker | Rapò pozisyon TAK sèlman |
| Pèdi ak Jwenn | Voye pozisyon li sou kanal defo a kòm mesaj tèks ak entèval regilye, pou ede rekipere yon node ki pèdi |

### Chwazi yon wòl

Pifò itilizatè dwe kenbe wòl **Kliyan** pa defo a. Konsidere yon lòt wòl lè:

- **Routeur** — Ou gen yon node nan yon kote fiks, wo, ak kouran ki fiab (sou do kay, sou tèt yon mòn). Routeur yo rete reveye tout tan pou relè mesaj pou lòt yo epi yo esansyèl pou elaji kouvèti mesh la. Pa itilize Routeur sou node pòtab ki sou batri.
- **Routeur Ta** — Yon node enfrastrikti ki toujou re-difize pake yon sèl fwa, men sèlman apre tout lòt mòd routaj yo fin pase. Bay kouvèti siplemantè pou gwoup lokal san konpetisyon ak routeur prensipal yo.
- **Baz Kliyan** — Trete trafik ki soti ak ki ale nan node favori ou yo ak priyorite Routeur Ta (pou mesaj sa yo resevwa kouvèti relè siplemantè) pandan li trete tout lòt bagay kòm yon Kliyan nòmal.
- **Kliyan Silans** — Ou vle resevwa trafik mesh men pa kontribye nan relè. Itil pou node ki sèlman pou siveyans oswa pou redwi anbouteyaj nan zòn ki gen anpil moun.
- **Tracker** — Yon node san sipèvizyon ki gen yon sèl objektif: difize pozisyon GPS li (pou egzanp yon machin, yon bèt, oswa yon byen). Li dòmi ant difizyon yo pou konsève batri.
- **Kapteur** — Yon node san sipèvizyon ki rapòte telemetri anviwònman (tanperati, imidite, kalite lè). Pwofil kouran sanblab ak Tracker.
- **TAK / TAK Tracker** — Sèlman nesesè si ou travay ak sistèm ATAK/WinTAK. Gade [Entegrasyon TAK](tak) pou detay yo.

> 💡 **Konsèy:** Mesh la mache pi byen lè pifò node yo se **Kliyan** oswa **Routeur**. Twòp node Kliyan Silans redwi solidite mesh la; twòp Routeur nan yon zòn ki gen anpil moun ka lakòz anbouteyaj. Yon bon règ: yon Routeur pou chak 5–10 Kliyan nan zòn ou.

### Endikatè sekirite

Chak node gen yon sèl ikòn sekirite akote non li nan lis node yo. Tape sou li pou li sa li vle di, epi chwazi **Montre tout siyifikasyon** nan fenèt sa a pou lejann nan konplè. Ekran detay la montre menm eta a an mo, kòm yon liy **Sekirite** ki louvri menm fenèt la.

| Ikòn | Sa li vle di | Montre pou |
|------|-----------|-----------|
| Moun ak bouclier verifye (vèt) | **Kontak verifye** — ou verifye kle node sa a an pèsòn lè ou echanje kòd QR kontak yo, kidonk idantite li konfime. Se pi gwo konfyans lis la montre. Node konekte pa ou a gen li tou | Nenpòt vèsyon mikwojisyèl |
| Ikòn node ak bouclier verifye (vèt) | **Node siyen** — node sa a siyen difizyon li yo ak kle idantite li, kidonk idantite li rete menm nan tan, men ou pa verifye li an pèsòn. Sou mikwojisyèl 2.8 ikòn nan parèt dapre vèsyon an sèlman, anvan okenn difizyon siyen pa tande | Mikwojisyèl 2.8 oswa pi resan, ak nenpòt node ki difizyon siyen li node ou a verifye |
| 🔒 Kadna fèmen (vèt) | **Chifreman kle piblik**: yon kle piblik nan dosye epi li kòresponn, kidonk mesaj dirèk pou node sa a chifre, sof si node pa ou gen lisans | Mikwojisyèl anvan 2.8, oswa pa gen vèsyon rapòte |
| 🔓 Kadna louvri (jòn) | **Pa gen kle piblik**: yo pa resevwa okenn kle piblik pou node sa a, kidonk yo pa ka voye l mesaj dirèk sof si node pa ou gen lisans. Sèvi ak **Mande Enfòmasyon Itilizatè** nan paj detay node a pou mande youn | Mikwojisyèl anvan 2.8, oswa pa gen vèsyon rapòte |
| Kle bare (wouj) | **Kle piblik pa kòresponn** — yon lòt kle rive pou node sa a apre yon sèl te sere. Verifye anvan ou fè konfyans | Nenpòt vèsyon mikwojisyèl |

Chak node sou mikwojisyèl 2.8 oswa pi resan siyen difizyon li yo, kidonk sou mikwojisyèl sa a eta siyen an se baz la epi kadna yo pa parèt.

Mesaj dirèk itilize chifreman kle piblik, kidonk node ou a bezwen kle piblik node lòt la anvan li ka voye youn. Li refize voye a olye li tonbe sou chifreman kanal. Yon node ki gen lisans (radyo amatè) pa bezwen kle: li pa janm chifre, kidonk mesaj dirèk li yo ale san chifreman, epi se sèlman yon node ki gen lisans ki aksepte yo. Kle yo rive andedan enfòmasyon node a, se poutèt sa yon kadna louvri anjeneral disparèt poukont li lè node sa a tande pwopman.

Yon kontradiksyon pa janm ranplase kle ou deja genyen. Aplikasyon an kenbe premye kle li anrejistre epi refize nouvo a, tankou mikwojisyèl la fè, kidonk yon enfòmasyon node ki pèdi oswa move pa ka kase mesaj chifre ak yon kontak an silans. Paj detay node a montre de kle yo, **Kle Piblik nan dosye** ak **Nouvo Kle Piblik**; tape epi kenbe youn nan yo pou kopye li.

Sou mikwojisyèl 2.8 nimewo node a soti nan kle piblik la, men yon kle ki pwodui yon nimewo chwazi fasil pou fè, kidonk yon nimewo ki matche pa pwouve anyen. Lè de kle yo pwodui nimewo node a, avètisman an di sa.

Konpare de kle yo ak pwopriyetè a anvan ou fè konfyans ak youn nan yo. Sèlman lè pwopriyetè a konfime nouvo kle a, pa egzanp apre yo reyinisyalize yon node sou yon mikwojisyèl ki pi ansyen pase 2.8, tape epi kenbe node a pandan ou konekte ak aparèy ou, chwazi **Retire**, epi kite de node yo echanje kle yo ankò. Retire li pi bonè pase sa vle di node ou a fè konfyans ak nenpòt kle li tande premye, ki ka pa kle pwopriyetè a.

## Aksyon rapid

Nan lis node yo, ou ka:
- **Tape** yon node pou wè paj detay li
- **Tape epi kenbe** pou aksyon rapid:
  - **Mesaj**, pou louvri yon mesaj dirèk
  - **Mete non afichaj**, pou bay node a yon [non lokal](#non-afichaj-yo)
  - **Ajoute nan favori** oswa **Retire nan favori**
  - **Bare notifikasyon** oswa **Debare**, montre sèlman lè node ou te rapòte mikwojisyèl 2.7.18 oswa pi resan
  - **Trace Route**, ki li **Trace Route nan** *N* **s** epi rete dezaktive pandan 10 segonn apre nenpòt demann traceroute
  - **Louvri Konpas**, pou yon node ki gen yon pozisyon
  - **Louvri vi mesh**, pou yon node ki gen yon pozisyon sou yon telefòn ki sipòte [vi mesh AR](map-and-waypoints#gade-mesh-ar)
  - **Ignore** oswa **Retire nan ignore**
  - **Retire**

Pandan yon node ignore, aksyon favori, mesaj, trace route ak retire li yo dezaktive.

Olye tape epi kenbe **node pa ou**, ou jwenn yon meni pa li, ak sèlman aksyon sa yo, chak montre sèlman lè node a konekte:

- **Mete estati ajou** louvri ekran paramèt Itilizatè a ak kursè a deja nan chan Mesaj Estati a. Li mande mikwojisyèl 2.7.20 oswa pi resan ak modil Mesaj Estati a. Gade [Paramèt — Aparèy & Itilizatè](settings-radio-user) pou chan an tèt li.
- **Modifye non** louvri [Paramèt - Aparèy & Itilizatè](settings-radio-user), kote ou chanje non node ou a difize bay tout moun.
- **Pataje Kontak** louvri [fenèt kontak la](#pataje-yon-kontak), sou mikwojisyèl 2.6.8 oswa pi resan.

## Pataje yon kontak

Sou ekran detay yon node, tape **Pataje Kontak** pou pwodui yon lyen ak yon kòd QR pou node sa a. Nan menm fenèt la, **Pataje lyen** louvri fèy pataj Android la ak kòd QR la kòm imaj, konsa moun ou voye l bay ka eskane li sou yon lòt ekran (sou òdinatè, **Sove kòd QR** sove kòd la kòm PNG olye), **Ekri sou etikèt NFC** sove li sou yon etikèt NFC ki ka ekri, epi **Kopye** mete l sou presipitasyon an. Pandan fenèt sa a louvri epi devan ou, telefòn lan ofri menm lyen an tou bay nenpòt lektè NFC, kidonk yon moun ka pran kontak la lè li touche telefòn li ak pa ou san okenn etikèt.

Pataje kontak pa ou konsa make li kòm verifye an pèsòn, kidonk moun ki enpòte li wè ikòn **Kontak verifye** olye ikòn siyen an. Pataje kontak yon lòt moun pase sèlman sa aplikasyon ou a te deja anrejistre sou li.

### Enprime yon etikèt non

Sou yon telefòn Android ak Bluetooth, **Enprime etikèt** nan menm fenèt la enprime kontak la kòm yon etikèt non sou yon enprimant etikèt Niimbot D110 ki chaje ak etikèt koupe 12 mm, oswa sou yon Niimbot B1 ki chaje ak etikèt koupe 50 mm. Etikèt la pote kòd QR kontak la, kout non ak long non li, ak ID node li. Sou D110, yon kout non ki se yon sèl emoji chita sou bò dwat tankou yon epenn, epi long non an vin liy gwo a.

Fèy enpresyon an montre etikèt la jan li pral enprime. Chwazi **Longè etikèt** pou matche woulo a: 30 mm oswa 40 mm sou D110, kote yon etikèt 40 mm ajoute yon bann antèt, ak 30 mm, 50 mm won oswa 80 mm sou B1. Yon B1 enprime yon kat ak yon bann antèt anlè, non yo ak ID node a sou bò goch, ak kòd QR a sou bò dwat; kat 80 mm lan se menm bagay la, pi gwo. Yon etikèt won gen bann lan anlè, kout non an sou kòd QR la, epi long non ak ID node a anba. Fèy la aranje etikèt la pou D110 jouk yon B1 konekte, epi apre sa pou enprimant ki te itilize dènyèman. Limen enprimant lan, fèmen aplikasyon Niimbot la si li louvri, epi tape enprimant lan lè li parèt anba **Enprimant**, epi tape **Enprime**. Aplikasyon an sonje longè a ak enprimant lan, epi li konekte ankò ak enprimant sa a pwochen fwa li limen epi fèy la louvri. Enprimant lan gen pwòp koneksyon Bluetooth li, kidonk node ou a rete konekte.

Yon long non ki ta fè kòd QR la twò dans pou eskane yo kout andedan kòd la sèlman, pa sou etikèt la. Yon non ki twò long pou etikèt la koupe ak twa pwen (…). Lè enprimant lan sispann, fèy la di poukisa, tankou kouvèti louvri oswa pa gen etikèt.

Pou ajoute kontak yon lòt moun, itilize bouton enpòte nan lis node yo epi chwazi **Eskane kòd QR Kontak Pataje**, **Eskane Kontak Pataje NFC**, oswa **Antre URL Kontak Pataje**. Aplikasyon an mande ou konfime ak **Enpòte Kontak Pataje?**, epi li avèti ou lè kontak la se yon ou deja genyen.

## Non afichaj yo

Ou ka bay nenpòt node yon non afichaj lokal ki ranplase long non li nan lis node yo, detay node yo, mesaj yo, notifikasyon yo, kat yo ak widget tracker node a. Mete li nan meni tape-epi-kenbe node a (**Mete non afichaj**) oswa nan kat **Non afichaj** nan detay node yo. Sove yon non vid efase li. Non yo limite a 36 bayt UTF-8, menm limit ak aplikasyon Apple a.

Avatar la toujou montre kout non node a difize. Pandan yon non afichaj mete, detay node a montre long non difize node a nan yon liy **Long Non** anba non an, kidonk vrè non an rete lizib.

Non afichaj yo sove sèlman sou aparèy sa a. Yo pa janm voye sou mesh la oswa bay yon lòt aplikasyon, kidonk kòd QR yo, pataje kontak, louvri yon pozisyon nan yon aplikasyon kat, ak ekspòtasyon mesaj, baz done node yo ak GPX yo tout itilize vrè non node a. Sovgad aplikasyon yo gen ladan non afichaj yo, menm jan ak nòt yo. Retire yon node efase tou non afichaj li.

Node pa ou a ka gen yon non afichaj tou, nan kat **Non afichaj** li. Atik **Modifye non** nan meni tape-epi-kenbe node pa ou a fè yon lòt bagay: li chanje non node ou a difize bay tout moun.

## Filtre & triye

### Rechèch tèks

Tape nan chan **Filtre** pou filtre node yo pa long non, kout non, ID node (an hex oswa desimal), oswa mesaj estati. Lis la mete ajou pandan ou ap tape, epi liy ki anlè chan an konte node ki an liy, ki montre, ak total la.

### Bouton filtre

Bouton triye nan fen chan rechèch la louvri yon meni ak opsyon triye anba **Triye pa** ak bouton sa yo anba **Filtre pa**.

| Filtre | Deskripsyon |
|--------|-------------|
| **Kache node ki pa an liy** | Montre sèlman node ke yo tande nan 2 dènye èdtan yo |
| **Montre sèlman node dirèk** | Montre sèlman node ke node ou a tande dirèkteman sou LoRa, san relè nan mitan. Node yo tande sou MQTT yo kite deyò |
| **Enkli enkoni** | Montre node ki poko voye enfòmasyon itilizatè. **Aktive pa defo**, konsa yon node tande anvan enfòmasyon li rive rete vizib; yo gen yon badj ki make yo enkonplè, epi yo pa ka resevwa mesaj dirèk jouk enfòmasyon itilizatè yo pote yon kle piblik, sof si node pa ou gen lisans, epi lè sa a sèlman yon node ki gen lisans aksepte mesaj la |
| **Eskli enfrastrikti** | Kache node ki gen wòl enfrastrikti (Routeur, Routeur Ta, Baz Kliyan, ak node Repeater ansyen) ak nenpòt node ki pa ka resevwa mesaj, kèlkeswa wòl li |
| **Eskli MQTT** | Kache node ke yo tande sèlman atravè pon entènèt MQTT la |
| **Kache node ki pa tande** | Kache node ke node pa ou a pa tande depi paramèt LoRa li yo chanje. Pa aktive pa defo, epi li pa fè anyen sof si node ou a sou mikwojisyèl 2.8.1 oswa pi resan |
| **Sèlman siyen** | Montre sèlman node ki difizyon siyen yo node ou a vre tande epi verifye. Pi strik pase ikòn nan: yon node sou 2.8 parèt siyen dapre vèsyon mikwojisyèl li anvan okenn difizyon siyen rive, epi yon kontak verifye an pèsòn sou ansyen mikwojisyèl pa siyen ditou |
| **Sèlman chifre** | Montre node ki gen yon kle piblik kòresponn nan dosye, kle ke yon mesaj dirèk chifre bezwen. Yon node ki gen yon kontradiksyon kle eksklu |
| **Montre sèlman node ignore** | Ranplase lis la ak node ou te ignore yo. Tout lòt node yo kache pandan sa aktive, epi yon banyè parèt anlè lis la pou ramennen ou |

### Node ki pa tande sou paramèt aktyèl ou yo

Lè paramèt LoRa node ou a chanje — yon lòt preset, rejyon oswa slot frekans — node ki tande anba
ansyen paramèt yo toujou nan lis la men yo pa ka rive ankò. Sou mikwojisyèl 2.8.1 oswa pi resan,
aplikasyon an make yo ak yon tan dènyèman tande oranj ak yon ikòn siyal bare, epi li montre yon
banyè anlè lis la: **N node pa tande sou paramèt LoRa aktyèl ou yo**. Konte a pa gen ladan
favori ou yo, node pa ou a, ak node ke yo tande sèlman sou MQTT.

Banyè a ofri de aksyon:

- **Kenbe** fè banyè a disparèt epi kite chak node nan plas li. Aplikasyon an sonje chwa a pou chak node sa yo,
  kidonk banyè a retounen sèlman pou node ou pa kenbe. Yon node ou kenbe ke node ou a tande ankò,
  yo bliye li, epi yo konte l ankò apre yon chanjman paramèt pita.
- **Retire** mande ou konfime, epi apre sa efase chak node banyè a te konte.

**Retire** se yon efasman an mas epi pa gen dega; konsa itilize **Kenbe** si ou espere retounen nan ansyen paramèt yo.
Node ki retire yo retounen si node ou a tande yo ankò.

Filtre **Kache node ki pa tande** fè menm kache a san efase anyen.

### Opsyon triye

| Triye | Deskripsyon |
|------|-------------|
| **Dènyèman tande** | Node ki tande pi resan yo premye |
| **A-Z** | Triye pa long non node a |
| **Distans** | Node ki pi pre yo premye (mande pataje pozisyon) |
| **Hop lwen** | Ti kantite relè hop yo premye |
| **Kanal** | Gwoupe pa indèks kanal |
| **via MQTT** | Gwoupe MQTT kont node ki tande |
| **via Favori** (defo) | Node favori yo premye, epi lòt yo |

## Node pa hop

Tape ikòn istogram hop nan bar aplikasyon lis node yo pou louvri **Node pa Hop**, yon graf ba kantite node ki chita nan chak distans hop (0 = dirèk, 1 = yon relè lwen, epi konsa de suite). Filtre graf la nan yon fenèt dènyèman tande — **Tout**, **1 Èdtan**, **8 Èdtan** oswa **24H** — pou konpare dènyè èdtan an ak yon peryòd pi long epi evalye konbyen mesh lokal ou a okipe ak konbyen li gaye.

## Detay node

Tape yon node louvri vi detay la ak enfòmasyon konplè. Gade [Metrik Node](node-metrics) pou detay konplè sou metrik ak telemetri.

Kalite siyal evalye kont preset modem ou a. Menm SNR ka bon sou yon preset long-ranje epi pòv sou yon ki pi rapid. Koulè SNR a trace-route ak enfòmasyon vwazen yo itilize preset sa a tou. Tèks RSSI a gen pwòp koulè fòs li; li afekte evalyasyon kalite a sèlman lè yon lekti nivo bri plansè disponib tou.

Kat Detay yo pote kout non node a, wòl, mesaj estati, ID yo, dènye tan tande, hop lwen, tan ki ap mache, SNR ak RSSI, transpò ki te tande l dènyèman, eta **Sekirite** li, ak kle piblik li:

![Seksyon detay node](../../assets/screenshots/nodes_detail_section.png)

Endikatè eta nan liy montre metrik kle yo dapre yon gade:

| Endikatè | Kaptire ekran |
|-----------|------------|
| Kalite siyal | ![Siyal](../../assets/screenshots/nodes_signal_info.png) |
| Nivo batri | ![Batri](../../assets/screenshots/nodes_battery_info.png) |
| Kantite hop | ![Hop](../../assets/screenshots/nodes_hops_info.png) |
| Dènyèman tande | ![Dènyèman tande](../../assets/screenshots/nodes_last_heard.png) |
| Distans | ![Distans](../../assets/screenshots/nodes_distance_info.png) |

### Eta sipò materyèl

Lè materyèl yon node rekonèt, vi detay la bay non aparèy la epi make eta sipò li, pran nan rejis aparèy pwojè orijinal la, pa nan aplikasyon an:

| Mak | Sa li vle di |
| --- | --- |
| Wozèt (vèt) | **Sipòte** — materyèl ke pwojè orijinal la sipòte aktivman |
| Kle (ble syèl) | **Materyèl fabrikan endepandan** — bati ak teste pa yon fabrikan endepandan, montre kòm pwòp ranje li, mèt pwojè a te pwomouvwa l oswa non |
| Pa verifye (wouj) | **Sipòte pa kominote a** — materyèl ke pwojè a pa sipòte aktivman, enkli ansyen kat |

Etikèt la toujou akonpaye mak la, kidonk eta a pa janm transmèt sèlman pa koulè.

### Modèl 3D aparèy la

Lè flashè entènèt Meshtastic la gen yon modèl 3D materyèl node a, imaj aparèy la sou ekran detay la pote yon badj 3D. Tape li pou louvri modèl la plen ekran, kote yon glise fè l vire. Sou vèsyon Google Play, **Gade nan espas ou** mete modèl la sou yon sifas reyèl nan gwosè reyèl ak ARCore, epi sou Android 10 ak pi resan bouton obtirasyon an sove vi a nan Pictures/MT_SW. Vèsyon FOSS ak òdinatè montre modèl la san vi AR la.

Ou ka vire modèl la tou nan navigatè a ak sou iPhone ak iPad, san vi AR tou.

Bouton banann nan (**Banann pou echèl**) mete yon banann gwosè reyèl bò kote aparèy la, nan vizyonè modèl la ak nan vi AR la. Banann lan gen 185 mm (7.3 pous) wotè, kidonk li montre ki gwo aparèy la. Li etenn chak fwa ou louvri modèl la.

### Lyen aparèy ("Mwen ta vle youn")

Lè materyèl yon node rekonèt, vi detay la montre yon seksyon **"Mwen ta vle youn"** ki ka plye ki lye ak kote pou achte oswa aprann plis sou aparèy sa a: paj pwodui fabrikan an, varyant pwodui yo, ak lis mache rejyonal (tankou AliExpress, Amazon, ak machann sipòte yo), filtre pou peyi ou. Chak lyen louvri pa sèvis redirèksyon `msh.to` la. Aparèy ki pa gen lyen ki matche pa montre seksyon an.

Yon répertwa konplè ak ki ka navige nan tout lyen yo disponib tou nan **Paramèt → Lyen Aparèy**. Eleman an kache pandan ou gen Paramèt ouvè pou yon node lwen.

Kèk nan lyen sa yo se lyen afilye. De kote yo di sa anlè lyen yo: lyen pwodui yo ka lyen afilye, epi achte ka fè Meshtastic yon komisyon.

### Shell lwen

**Louvri terminal**, nan kat **Administrasyon** node a, louvri yon shell sou yon node Linux ki kouri `meshtasticd` 2.8.2 oswa pi resan, transpòte sou mesh la. Node a aksepte l sèlman depi yon node ki kle piblik li nan lis **Sekirite → Kle admin** li, menm lis administrasyon lwen itilize. Shell la etenn sof si operatè node a limen l, ak `DMShell: true` anba `Security` nan `config.yaml` li. Aplikasyon an kòmanse sesyon admin sa a an premye si pa gen youn, epi tit kat la montre si li aktif. Liy lan ka parèt sou nenpòt node `meshtasticd` anvan aplikasyon an konnen vèsyon mikwojisyèl li; yon ansyen node refize shell la lè li louvri. Terminal la pran tout fenèt la. Si node a pa janm reponn, ekran an di sa apre yon minit; yon node ak shell etenn pa reponn anyen.

Mesh la pote kèk santèn bayt chak segonn, epi terminal la fèt pou sa:

- Lè node a fin repete premye karaktè yon liy, sa ou tape parèt **soulinye** nan kurseur la jouk node a repete l. Nan yon prompt ki pa repete, tankou yon modpas, pa gen anyen ou tape ki montre; nan mòd liy, bwat kòmand lan kache tèks li epi gade l deyò istorik la.
- Sou sou-tit la gen tan wonn mezire a. Lè node a sispann reponn, yon liy anlè terminal la di konbyen tan depi yo tande l dènyèman.
- De ranje touch siplemantè yo bay **ESC**, **TAB**, flèch, **HOME**, **END**, **PGUP** ak **PGDN**. **CTRL** ak **ALT** rete: tape yon fwa pou aplike sou pwochen touch la, de fwa pou bloke, yon twazyèm fwa pou lage. **CTRL** epi apre sa **c** kanpe yon kòmand k ap kouri. Ctrl ak Alt sou yon klavye fizik mache nòmalman.
- **Mòd liy**, nan meni **⋮**, bay ou yon bwat kòmand: chak kòmand ale nan yon sèl transmisyon, **↑** ak **↓** rapèl kòmand anvan yo san mande node a, epi chip ofri kòmand komen pou yon sèvè `meshtasticd`. Se fason ki pi bon mache pou sèvi ak shell la sou yon mesh ki okipe anpil.
- Meni **⋮** a pèmèt tou kole soti nan presipitasyon an ak chanje gwosè tèks la.

Koulè, liy pwogrè ak `clear` parèt tankou nan yon terminal òdinatè. Pwogram plen ekran tankou `vi` oswa `top` redesine tout ekran an pou chak touch, sa mesh la pa ka pote, kidonk terminal la montre yon avi olye.

## Lè pa gen node ki parèt

Lis la rete vid jouk node ou a tande yon lòt node.

- **Pa gen aparèy konekte** — aplikasyon an pa konekte ak yon node. Gade [Koneksyon yo](connections).
- **Ap chèche node yo** — node a konekte epi li koute, men pa gen anyen ki rive ankò. Verifye ke rejyon li ak preset modem li matche ak mesh ki otou ou, epi kite **Enkli enkoni** aktive pou yon node ki poko voye non li parèt. Gade [Paramèt — Aparèy & Itilizatè](settings-radio-user).
- Yon node ou tann manke — verifye bouton filtre yo. **Montre sèlman node dirèk**, **Eskli MQTT**, ak **Eskli enfrastrikti** kache chak yon yon kategori antye node.

## Sijè ki gen rapò

- [Metrik Node](node-metrics) — tablo bò telemetri detaye pou chak node
- [Mesaj & Kanal](messages-and-channels) — voye yon mesaj dirèk bay yon node
- [Kat & Wèpwen](map-and-waypoints) — gade pozisyon node yo sou kat
- [Dekouvèt Mesh Lokal](discovery) — traceroute ak enfòmasyon vwazen pou eksplore topoloji
- [Mèt Siyal](signal-meter) — konprann sa baton siyal yo vle di
