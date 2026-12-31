---
title: Mesaj ak kanal yo
parent: Gid Itilizatè
nav_order: 3
last_updated: 2026-12-30
description: Voye ak resevwa mesaj, jere kanal yo, konfigire chifreman, chèche konvèsasyon yo, epi itilize chat rapid, reyaksyon ak aksyon mesaj yo.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mesaj ak kanal yo

MT_SW sipòte de mòd kominikasyon: **difizyon sou kanal** ak **mesaj dirèk**.

## Kanal yo

Kanal yo se gwoup kominikasyon pataje. Tout nœud ki konfigire ak menm kle kanal la ka li ak voye mesaj sou kanal sa a.

### Kanal default la

Chak nœud mesh vini ak yon kanal default **LongFast**. Li chifre ak yon kle default ke tout moun konnen, kidonk nenpòt moun sou menm preset la ka li l.

### Sekirite kanal

Chak kanal gen yon ikòn kadna ki montre jan li pwoteje byen. Tape ikòn nan pou wè menm eksplikasyon an andedan aplikasyon an.

| Ikòn | Sa li vle di |
|------|---------------|
| Kadna vèt fèmen | Kanal la chifre ak sekirite, ak yon kle AES 128-bit oswa 256-bit. |
| Kadna jòn ouvè | Kanal la pa chifre ak sekirite — li pa itilize okenn kle, oswa yon kle yon-bayt ke tout moun konnen — e li pa pote lokalizasyon presi. |
| Kadna wouj ouvè | Pa chifre ak sekirite, e kanal la pote done lokalizasyon presi. |
| Kadna wouj ouvè ak yon badj avètisman | Pa chifre ak sekirite, pote done lokalizasyon presi, e voye done sa a sou entènèt pa MQTT. |

Longè kle a pou kont li pa chanje ikòn nan: yon kle 128-bit ak yon kle 256-bit montre tou de kadna vèt la.

> 🔒 **Sekirite:** Toujou konfigire yon PSK inik pou kominikasyon prive. Kanal default la louvri entansyonèlman pou nouvo itilizatè ka dekouvri mesh la — men ou dwe kreye yon kanal chifre separe pou nenpòt bagay ki sansib.

### Ajoute yon kanal

1. Konekte ak nœud ou a. Liy **Kanal yo** rete grizi jiskaske aplikasyon an gen yon koneksyon — gade [Koneksyon](connections).
2. Ale nan **Paramèt**, epi tape **Kanal yo** anba **Konfigirasyon**.
3. Tape bouton **+** pou ajoute yon kanal. Editè a louvri sou nouvo antre a.
4. Mete non kanal la ak **PSK**, epi chwazi si kanal la itilize liyen MQTT monte ak desann. Bay yon nouvo kanal yon non kreye yon nouvo kle 256-bit pou ou; ikòn rafrechi a bò **PSK** kreye yon lòt.
5. Tape **Sove** pou fèmen editè a. Chanjman an toujou sèlman sou telefòn ou.
6. Tape **Voye** anba lis kanal yo pou ekri chanjman yo sou nœud la. **Anile**, oswa kite ekran an san tape **Voye**, jete yo.
7. Si ou vle: pataje kanal yo ak moun ki bezwen aksè — gade [Pataje ak enpòte kanal yo](#pataje-ak-enpòte-kanal-yo).

Tape yon kanal ki egziste deja louvri menm editè a, kote ou ka chanje non an, PSK la, liyen MQTT monte ak desann, ak presizyon pozisyon an. Sou yon kanal ki pa chifre ak sekirite, **Lokalizasyon presi** dezaktive e glisyè presizyon an sispann nan 15 bit. Sou firmware 2.7.13 oswa pi resan editè a gen tou **Silansye sou aparèy la**, pou nœud pa ou ak sou administrasyon alwen. Li fè silans alèt bip, LED ak ekran kanal la sou aparèy la, ak notifikasyon li nan chak aplikasyon konekte, eksepte yon alèt kritik oswa yon mesaj ki mansyone ou. Yon mesaj ak yon karaktè kloch toujou deklanche alèt kloch aparèy la, si yo limen. Sou onglet **Mesaj**, yon kanal konsa montre ikòn silans lan, e dyalòg **Silansye notifikasyon yo** li di li silansye sou aparèy la. Yon kòd kanal pataje pa janm pote yon silans, e yon enpòtasyon konsève silans aplikasyon an te li dènyèman sou nœud ou a. Chak modifikasyon nan ekran sa a — ajoute, modifye, efase, oswa trennen yon kanal nan yon nouvo lòd — tann **Voye** menm jan an.

### Pataje ak enpòte kanal yo

Sou ekran **Kanal yo**, tape **Pataje kanal yo** pou montre yon kòd QR ak yon lyen pou kanal yo sou nœud ou a. Sou Android, pataje lyen an mete kòd QR la kòm imaj tou. Sou òdinatè, **Sove kòd QR** sove kòd la kòm PNG, jan li fè nan yon navigatè ki pa kapab pataje tèks. Chwazi sa kòd la fè sou nœud lòt moun nan anvan ou bay li:

- **Ranplase** ekri sou tout kanal ki sou nœud yo ak pa ou, epi aplike paramèt LoRa ou yo.
- **Ajoute** kenbe kanal yo ak paramèt LoRa yo, epi mete pa ou yo nan fen.

Sou yon telefòn Android ki gen Bluetooth, **Enprime etikèt** nan dyalòg sa a enprime kòd la kòm yon etikèt kanal sou yon enprimant etikèt Niimbot D110 oswa B1, menm jan ak [yon kontak ki enprime kòm badj non](nodes#enprime-yon-etikèt-non). Etikèt la non premye kanal la, rejyon ak preset li, epi li di si eskanaj li ajoute kanal yo oswa ranplase yo. Yon seri kanal ki gen yon kòd QR twò dans pou eskane sou etikèt la pa enprime; pataje mwens kanal pou enprime youn.

Pou resevwa kanal lòt moun, sèvi ak bouton enpòte ki sou menm ekran an: **Eskane kòd QR kanal pataje yo**, **Antre URL kanal pataje a**, oswa, sou yon telefòn ki gen NFC, **Eskane kanal pataje NFC**. Dyalòg **Enpòte kanal yo** fè lis kanal ki ap vini yo. Yon kòd ki fèt ak **Ranplase** louvri ak **Ranplase** chwazi, yon kòd ki fèt ak **Ajoute** pwopoze sèlman **Ajoute**, e kontwòl **Ranplase** ak **Ajoute** chwazi sèlman mòd la: pa gen anyen ki chanje sou nœud ou jiskaske ou tape **Ranplase kanal yo** oswa **Ajoute kanal yo**. Yon kanal ki voye mesaj nan oswa soti nan MQTT, oswa ki pataje pozisyon ou, di sa sou liy li.

- **Ranplase** retire kanal yo sou nœud ou a, epi apre sa fè lis chak paramèt LoRa ki pral chanje. Chanjman sou voye ak resevwa, tankou etenn transmisyon, vin premye nan pwòp gwoup yo.
- **Ajoute** kenbe kanal yo ak paramèt LoRa nœud ou a, pèmèt ou chwazi kanal ki ap vini yo ke ou vle, epi montre konbyen plas kanal ki okipe. Si seleksyon an pa antre, yon liy di konbyen nouvo kanal pou dekoche. Se sèlman lè nœud ou a plen ou ka dekoche yon kanal deja sou li pou fè plas, epi yon liy wouj Lè sa a di konbyen nan kanal ou yo ki pral retire. Yon kanal ki ap vini ak menm non ak youn nan pa ou men yon lòt kle make sou liy li.

Tit la, ak bouton **Anile** ak bouton konfimasyon yo rete vizib pandan lis la defile. Si enpòtasyon an echwe, pou egzanp paske nœud la dekonekte, yon mesaj di sa ak yon bouton **Eseye ankò**. Jiskaske aplikasyon an li kanal nœud ou yo, dyalòg la di sa e pa gen ni youn ni lòt bouton konfimasyon ki ka tape.

Yon lyen kanal pataje nan MT_SW soti nan yon lòt aplikasyon, pou kont li, louvri menm dyalòg **Enpòte kanal yo**. Nenpòt lòt tèks pataje louvri kòm yon mesaj pou voye.

### Kanal achive

Yon konvèsasyon fè pati kanal kote li te fèt, pa slot kanal sa a te okipe. Lè yon kanal kite nœud ou a — ou eskane yon lòt kòd QR kanal, ou ranplase kle yon kanal, oswa ou chanje preset modem lan — konvèsasyon li **achive** olye de efase oswa fizyone nan nenpòt sa ki pran slot la.

Yon konvèsasyon achive:

- rete nan lis **Kanal yo** ak non kanal la te genyen, anba kanal ki sou nœud ou yo, make ak yon ikòn istwa;
- kenbe tout istwa mesaj li, ka chèche tankou dabitid;
- li sèlman — ou pa ka voye, repon, oswa reyaji, paske kanal la pa sou nœud la ankò pou voye sou li, e li pa ofri kòm sib pataj;
- retounen otomatikman si ou ajoute ankò egzakteman kanal sa a, epi li mennen mesaj li yo tounen nan slot aktif la.

Chanje preset modem lan achive kanal la tou: preset la fè pati idantite yon kanal default, kidonk **LongFast** ak **MediumFast** se de kanal diferan menm lè ni non ni kle pa chanje. Chanje rejyon sèlman pa achive anyen.

Pou efase yon konvèsasyon achive pou toujou, glise l sou gòch nan lis konvèsasyon yo, oswa kenbe dwèt sou li epi efase l nan ba aksyon an.

## Mesaj dirèk

Mesaj dirèk (DM) ale bay yon nœud espesifik. Lè de nœud yo gen kle piblik lòt la, nœud ou a chifre mesaj la ak kle piblik nœud lòt la, kidonk pa gen okenn lòt moun sou mesh la ki ka li l — menm pa nœud ki pataje kanal ou a. Yon nœud lisansye (Ham) pa janm chifre: mesaj dirèk li yo ale san chifreman, lisib pa tout moun ki nan pòtè, e se sèlman yon nœud lisansye ki aksepte yo.

Sof si nœud ou a lisansye, li dwe deja gen kle piblik nœud lòt la anvan li kapab voye yon DM. Kle yo vwayaje andedan enfòmasyon nœud, ke nœud yo difize peryodikman, kidonk kle a anjeneral rive pou kont li yon fwa ou fin tande nœud sa a. Jiskaske sa rive, yon nœud ki gen pwòp pè kle li — default la — refize voye a olye de tonbe sou chifreman kanal, e mesaj la montre **Kle resevè a pa disponib**.

Yon konvèsasyon ak kle piblik gen yon ikòn chifreman nan baryè anwo a. Yon kadna vèt fèmen vle di mesaj dirèk la pwoteje ak chifreman kle piblik; yon kle wouj bare vle di kle piblik nœud la chanje e li pa koresponn ankò ak sa nœud ou a te sere a. Tape ikòn nan pou detay yo. Ikòn sa dekri chifreman konvèsasyon an, kidonk li kenbe kadna yo nan chak vèsyon firmware olye de montre badj siyen oswa verifye ki nan lis nœud yo. Yon repons ki rive chifre ak yon kle kanal olye de chifreman kle piblik rete nan menm konvèsasyon an epi li gen yon kadna jòn ouvè bò detay siyal li yo; nenpòt moun ki gen kle kanal sa a ka li l. Peze long sou mesaj la pou wè detay yo.

### Voye yon mesaj dirèk

1. Louvri onglet **Mesaj** epi chwazi yon konvèsasyon, oswa kenbe dwèt sou yon nœud nan lis nœud yo epi chwazi **Mesaj**.
2. Tape mesaj ou a epi tape **Voye**.

Sou klavye materyèl, Enter voye mesaj la epi Shift+Enter kòmanse yon nouvo liy. Bouton Enter klavye ekran an toujou kòmanse yon nouvo liy.

### Jere lis konvèsasyon yo

Onglet **Mesaj** fè lis konvèsasyon ou yo. Chak liy montre sa ou bezwen yon sèl kou dèy, epi ou ka aji sou li dirèkteman:

- **Brouillon ki pa voye yo rete.** Tape nan yon konvèsasyon epi kite san voye, tèks la toujou la lè ou tounen. Liy lan montre l kòm `Brouillon: …` olye de dènye mesaj la — yon brouillon ki pa voye se bagay liy lan ap tann *ou* pou li.
- **Badj ki pa li.** Yon kont parèt sou liy lan jiskaske ou louvri konvèsasyon an.
- **Glise adwat pou silansye** (glise ankò pou anile silans) ak **glise agoch pou efase**. Yon glisman silansye jiskaske ou anile l. Efasman mande premye; silans montre yon snackbar ak **Anile**. Silans sa yo se pa telefòn lan pwòp; yon kanal silansye sou aparèy la rete silansye jiskaske ou etenn **Silansye sou aparèy la** nan [editè kanal la](#ajoute-yon-kanal).
- **Kenbe dwèt sou pou chwazi** youn oswa plizyè konvèsasyon, epi itilize ba aksyon an pou **Kole anlè**, **Make kòm pa li**, silansye oswa efase yo ansanm. Silans ba aksyon an louvri **Silansye notifikasyon yo**, kote ou chwazi **8 èdtan**, **1 semèn**, oswa **Toujou**, oswa **Retire silans**. Lè chak konvèsasyon chwazi deja kole anlè, **Kole anlè** vin **Retire anlè**. Konvèsasyon kole anlè yo gen yon mak pwen e yo monte o pi wo nan **pwòp seksyon yo**.
- **Ikòn (i) anlè lis la** louvri yon gid kout: sa tap, kenbe dwèt ak glise fè, kijan pou silansye, ak sa etikèt livrezon yo vle di.
- **Longè silans yo se menm bagay pou tout kote:** 1 èdtan, 24 èdtan, 2 jou, 1 semèn, 2 semèn, 1 mwa oswa toujou (chat prive, kanal ak yon aparèy sou yon kanal). Silans 8 èdtan ki pi ansyen yo kontinye mache jiskaske yo fini. Mesaj silansye yo toujou sove; se sèlman notifikasyon ak son ki etenn.
- **Lis la divize an Kanal yo ak Mesaj dirèk**, chak ak yon tèt ki ka pliye ak chak sotre endepandan — kidonk yon mesaj dirèk kole anlè monte nan pwòp seksyon l, pa anlè seksyon Kanal yo.

### Bul konvèsasyon

Sou Android 11 ak pi resan, yon notifikasyon mesaj ka louvri kòm yon **bul** flotan ki rete sou tèt tout lòt bagay ou ap fè. Tape ikòn bul la sou notifikasyon an pou promouvwa yon konvèsasyon; Android sonje chwa a pou chak konvèsasyon, e paramèt Bul sistèm yo kontwole si yo ofri yo ditou.

### Eta mesaj yo

Yon etikèt estati parèt sou mesaj **pa ou** ki ap sòti sèlman (mesaj ki rive de lòt moun pa montre etikèt estati):

| Eta | Sa li vle di |
|-------|---------|
| Ap voye... | Mete nan fil oswa deja bay nœud ou a, pa rezoud nan ni yon fason ni lòt. De etap yo pataje tèks sa a, men ikòn lan ak koulè a chanje pandan l ap avanse — yon nyaj telechajman jòn pandan li nan fil, yon flèch ble yon fwa nœud ou a resevwa li |
| Livre bay moun ki resevwa a | Yon konfimasyon retounen pou yon mesaj dirèk |
| Livre bay moun ki resevwa a · pwouve | Konfimasyon ki pi fò a. Konfimasyon an te pote yon prèv ke sèl moun ki resevwa a te kapab pwodui. Bezwen firmware 2.8.1 oswa pi resan |
| Prèv livrezon echwe | Yon bagay konfime mesaj la san kle ke sèl moun ki resevwa a genyen, kidonk konfimasyon an pa montre ke moun ki resevwa a te resevwa l |
| Livre bay mesh la | Pou yon difizyon sou kanal, mesaj la rive nan mesh la (difizyon yo pa gen konfimasyon pou chak moun) |
| Relaye, pa konfime pa moun ki resevwa a | Pou yon mesaj dirèk, montre nan koulè avètisman — mesaj la te relaye men yo pa retounen okenn konfimasyon ankò |
| Wout pa SF++ chèn… | Y ap wout/bufere pa chèn Store & Forward Plus Plus la |
| Konfime sou chèn SF++ | Konfime livre pa chèn SF++ la |
| Erè | Livrezon echwe — tape estati a pou rezon espesifik la (gade [Erè livrezon](#erè-livrezon)) |

Tape estati anba nenpòt mesaj ou te voye pou louvri detay livrezon li. Pou yon mesaj ki echwe, oswa yon mesaj dirèk make **Relaye, pa konfime pa moun ki resevwa a**, chwazi **Voye ankò** pou voye l ankò. Mesaj la kenbe plas li nan konvèsasyon an epi estati li rekòmanse. **Voye ankò** pa ofri pou **Pa konkòdans kanal/kle** oswa **Mesaj twò gwo pou voye**, ke yon dezyèm tantativ pa ka korije, oswa nan yon konvèsasyon achive.

Dyalòg la menm nonmen nœud ki relaye a: pou yon mesaj kanal, nœud ki relaye li, ak pou yon mesaj dirèk, nœud ki relaye konfimasyon an tounen, tankou **Konfimasyon relaye pa Ridge (0x5A)**. Yon pakè pote sèlman dènye oktè ID nœud relè a, kidonk non an se pi bon konkòdans aplikasyon an nan nœud ki konnen li yo e li ka make erè. Pa gen liy ki parèt lè pa gen relè ki te anrejistre, lè konfimasyon an te vini dirèk soti nan moun ki resevwa a, oswa lè nœud ou a te resevwa l pa MQTT. Yon konfimasyon ki te travèse yon pon MQTT epi ki apre sa rive nan nœud ou a pa LoRa nonmen dènye relè LoRa li, si nœud ou a mache ak firmware 2.7.5 oswa pi resan.

### Erè livrezon

Lè yon mesaj pa livre, endikatè erè a montre ki pwoblèm ki te rive:

| Erè | Sa li vle di | Sa pou fè |
|-------|---------|------------|
| Pa gen wout | Pa gen chemen ki ale nan nœud destinasyon an | Moun ki resevwa a ka deyò liy oswa deyò pòtè mesh la. Eseye pita oswa pwoche pi pre. |
| Pa gen entèfas radyo | Pa gen entèfas aparèy disponib pou voye | Verifye si nœud ou a konekte epi disponib. |
| Echèk livrezon sou mesh la | Tantativ yo fini. Menm etikèt la kouvri twa kòz anba-a — yon relè ki refize (NAK), yon depas tan senp, ak fini retransmisyon yo. Yon mesaj yon relè deja konfime kenbe **Livre bay mesh la** oswa **Relaye, pa konfime pa moun ki resevwa a** lè retransmisyon li yo fini | Pwoche pi pre, amelyore siyal la, oswa tann kondisyon yo amelyore. Tape erè a pou kòz espesifik la. |
| Limite pousantaj | Mesh la ralanti ou paske ou voye twò vit | Tann anvan ou voye ankò. |
| Pa otorize | Destinasyon an refize demann lan | Verifye si ou gen bon kanal ak kle pou nœud sa a. |
| Moun ki resevwa a bezwen kle ou | Chifreman mesaj dirèk la pa t ka fini paske nœud lòt la poko gen kle piblik ou a | Echanj enfòmasyon nœud — kle a vwayaje avèk li. Komen sou premye DM bay yon nouvo kontak. |
| Kle moun ki resevwa a pa disponib | Ou pa gen kle piblik moun ki resevwa a | Tann pou enfòmasyon nœud yo rive, oswa mande yo difize l. |
| Pa t kapab voye mesaj chifre | Chifreman an echwe pou mesaj dirèk sa a | Verifye si tou de nœud yo echanje kle yo epi yo sou firmware konpatib. |
| Sesyon admin ekspire | Yon sesyon administrasyon alwen depase tan | Louvri ankò paramèt nœud alwen an pou kòmanse yon nouvo sesyon. |
| Kle admin pa otorize | Nœud sib la pa aksepte kle admin ou a | Verifye si kle admin lan konkòde sou tou de nœud yo. |
| Pa konkòdans kanal/kle | Kanal/kle destinasyon an pa konkòde | Verifye si tou de nœud yo pataje menm kanal ak menm PSK. |
| Mesaj twò gwo pou voye | Mesaj depase gwosè chaj maksimòm nan | Kout mesaj la epi eseye ankò. |
| Pa gen repons aplikasyon | Aplikasyon oswa plugin la pa reponn a demann lan | Eseye ankò oswa tcheke estati aplikasyon oswa modil destinasyon an. |
| Limit sik devwa | Limit tan lè rejyonal la rive | Tann jiskaske fenèt sik devwa a reyinisyalize. |
| Demann ki pa valab | Demann mal fòme oswa ki pa valab | Eseye ankò apre yo fin mete ajou oswa redemare aplikasyon an si pwoblèm nan kontinye. |

> 💡 **Konsèy:** Pifò erè livrezon rezoud tèt yo. Si yon nœud pa toujou ka rive, mesh la ap eseye ankò. Pou erè **Pa gen wout** ki kontinye, verifye si nœud Router entèmedyè yo an liy.

## Fonksyon mesaj yo

### Chat rapid

Mesaj ki preconfigire pou kominikasyon rapid, itil lè tape a pa pratik (gan, ekran piti, ijan):

- Liy chat rapid la kache jiskaske ou limen l. Louvri yon konvèsasyon, tape meni plis nan baryè anwo a, epi tape **Montre meni chat rapid**. **Kache meni chat rapid** mete liy lan tounen.
- Liy lan gen yon sèl antre entegre, kloch alèt 🔔. Li ajoute yon mesaj alèt ki gen yon karaktè kloch, ke kliyan ki sipòte l make kòm alèt. Chak lòt bouton sou liy lan se yon sèl ou kreye.
- Ajoute, modifye, reòdone, ak efase pwòp antre ou yo nan menm meni plis la — tape **Opsyon chat rapid**.

![Opsyon chat rapid](../../assets/screenshots/messages_quick_chat.png)

Chak antre chat rapid gen yon **Non** — etikèt bouton an, limite a senk karaktè, fòse an majiskil, e ranpli pou ou nan tèks mesaj la — ak **Mesaj** li pote a. Yon swich deside kisa tape bouton an fè. Yon nouvo antre kòmanse sou **Voye touswit**, kidonk yon tap voye mesaj la dirèkteman; etenn swich la epi etikèt la chanje a **Ajoute nan mesaj**, ki mete tèks la nan chan antre a pou ou modifye avan.

![Nouvo dyalòg chat rapid ak non, mesaj, ak baskil voye touswit](../../assets/screenshots/messages_edit_quick_chat.png)

### Chèche mesaj yo

Rechèch la kouvri tout istwa yon konvèsasyon, depi ekran chat la:

1. Louvri yon konvèsasyon (yon kanal oswa yon mesaj dirèk).
2. Tape **ikòn rechèch** nan baryè anwo a.
3. Tape nan chan **Chèche mesaj…**. Rechèch la kouri pandan ou ap tape, sou tout mesaj ki sove nan konvèsasyon an.
4. Sèvi ak kontè rezilta **N / M** ak **flèch anvan / apre** yo pou ale nan chak matche, ki klere nan konvèsasyon an.

![Bar rechèch mesaj ak kontè rezilta ak flèch anvan/apre](../../assets/screenshots/messages_search_bar.png)

Rechèch la rete andedan konvèsasyon ou te louvri li a epi li pa ale nan lòt kanal oswa kontak yo. Li matche mesaj ki sove sou telefòn ou, kidonk li mache san entènèt.

### Filtre mesaj

Meni plis konvèsasyon an rive tou nan filtre mesaj la, ki kache mesaj ki gen mo ou fè lis yo. **Filtre mesaj** louvri paramèt li yo, **Montre N ki filtre** montre sa li te kache nan konvèsasyon sa a, epi **Dezaktive filtre la isit la** etenn li pou konvèsasyon sa a sèlman. Gade [Paramèt — Modil ak Administrasyon](settings-module-admin) pou lis mo yo.

### Bul mesaj yo

Mesaj parèt kòm bul chat — mesaj ki voye adwat, mesaj ki resevwa agoch. Chak bul montre moun ki voye a, lè a, ak estati livrezon an. Mesaj ki gen repons gen yon apèsi site nan mesaj orijinal la anlè repons lan.

### Fòmatage tèks

Mesaj yo sipòte **Markdown** lejè andedan liy. Mesaj ki resevwa montre style a ak karaktè sentaks yo retire:

| Kalite | Sentaks | Parèt kòm |
|------|--------|------------|
| Gra | `**bold**` | **gra** |
| Italik | `*italic*` | *italik* |
| Bare | `~~strike~~` | ~~bare~~ |
| Kòd ann liy | `` `code` `` | `kòd` nan monospas |
| Lyen | `[label](https://example.com)` | yon **etikèt** ki ka tape |

Lè w ap ekri, mete kurseur sou chan mesaj la epi tape omwen twa karaktè pou fè yon **barye fòmatage** parèt anba antre a. Chwazi tèks la epi tape yon style pou mete l anba-a (tape ankò pou retire l); san seleksyon, yon style mete yon pè vid ak kurseur a ant makè yo. Bouton lyen an louvri yon dyalòg pou antre yon URL. Pandan w ap tape, chan an montre tèks ak style, men mesaj ou voye a toujou gen karaktè Markdown yo.

Fòmatage a vwayaje kòm karaktè literal sou mesh la, menm oktè ke kliyan Apple voye a. Kliyan ki pa sipòte Markdown (aplikasyon ansyen yo, kliyan firmware senp) montre karaktè brit `**`/`~~` yo. URL, adrès imèl, ak nimewo telefòn yo lye otomatikman, ou itilize Markdown oswa non.

### Mansyon

Tape `@` pandan w ap ekri pou mansyone yon nœud — yon chwazè pwopoze kontak ki matche pandan ou tape. Nan yon mesaj ki resevwa, yon mansyon parèt kòm yon chip ki klere ki montre non nœud la; tape li pou ale dirèkteman nan paj detay nœud sa a.

### Reyaksyon

Reyaji ak mesaj yo ak emoji:
- **Kenbe dwèt sou** yon mesaj — oswa double tap li — pou leve yon ba reyaksyon rapid anlè bul la. Louvri ba a pa voye anyen.
- Ba a di, soti agoch: **Plis aksyon mesaj** (twa pwen yo), **Plis reyaksyon** (ajoute), epi apre sa emoji ou itilize plis yo, plis itilize a dirèkteman akote bouton ajoute a.
- Tape yon emoji nan ba a pou voye l; tape **Plis reyaksyon** pou louvri chwazè konplè a, oswa nenpòt kote andeyò
  ba a pou fèmen l san voye anyen. Yon reyaksyon se yon vrai pakè mesh, kidonk li pati sèlman lè ou chwazi yon emoji.
- Reyaksyon yo parèt anba bul mesaj la
- Plizyè itilizatè ka reyaji ak menm mesaj la
- Reyaji ak pwòp mesaj ou yo oswa ak mesaj lòt moun yo
- Peze epi kenbe yon badj reyaksyon pou louvri menm ba a
- Tape yon badj reyaksyon pou wè ki moun ki reyaji. Yon reyaksyon ki resevwa non nœud ki relaye li, e detay livrezon reyaksyon pa ou nonmen relè a menm jan ak yon mesaj voye.

![Badj reyaksyon emoji ki parèt anba yon mesaj](../../assets/screenshots/messages_reaction.png)

Reyaksyon itilize mwens bann pasant mesh pase mesaj tèks konplè yo.

### Repon

**Glise yon mesaj adwat** pou reponn ba li — konpozè a louvri ak mesaj sa a site.
Glise pase limit repons lan aktive aksyon an; lage anvan sa retounen ak pa gen anyen voye.
Repons lan tou nan fèy aksyon yo, ki rive lè ou kenbe dwèt sou epi apre sa tape **Plis aksyon mesaj**.

### Separatè jou yo

Mesaj yo gwoupe pa jou. Separatè ki anwo premye mesaj chak jou li di **Jodi a** oswa **Yè** pou de dènye jou yo, epi dat la menm pou pi ansyen yo.

### Ale nan dènye a

Lè ou defile tounen nan yon konvèsasyon, yon kontwòl ale nan dènye a parèt. Lè mesaj rive pandan ou ap monte, li non dènye moun ki voye a epi li ajoute yon kont lòt mesaj ki pa li yo. Kont sa a se mesaj, pa moun: senk mesaj ki pa li soti nan yon sèl moun parèt kòm non li **+4**.

### Aksyon mesaj yo

Kenbe dwèt sou oswa double tap yon mesaj pou louvri ba reyaksyon rapid la, epi tape **Plis aksyon mesaj** (ikòn twa pwen sou ba a) pou louvri fèy aksyon an. Ranje emoji a monte anlè fèy la — se la reyaksyon yo ye. Anba li, **Siyen · verifye** parèt sou yon mesaj ki gen siyati nœud ou a verifye kont kle moun ki voye a, e **Livrezon pwouve**, **Prèv livrezon echwe**, oswa **Prèv livrezon pa verifye** parèt lè konfimasyon mesaj ou a te pote yon prèv livrezon. Dat ak lè mesaj la ak estati livrezon li vin apre, e pou yon mesaj ki resevwa, nœud ki relaye li a, tankou **Relaye pa Ridge (0x5A)**. Pa gen relè ki parèt pou yon mesaj ki te tande dirèkteman soti nan moun ki voye a oswa ke nœud ou a te resevwa pa MQTT. Yon mesaj ki te travèse yon pon MQTT epi apre sa rive nan nœud ou pa LoRa montre dènye relè LoRa li, si nœud ou a mache ak firmware 2.7.5 oswa pi resan. Apre sa vini aksyon sa yo:

- **Repon** — site mesaj la nan repons ou
- **Kopye** — kopye tèks mesaj la nan presepapye a
- **Tradui** — tradui yon mesaj ki resevwa nan lang aparèy ou, epi chanje ant tèks orijinal la ak tèks tradui a (sèlman vèsyon Google Play; itilize tradiksyon sou aparèy la). Premye tradiksyon nan yon lang mande pou telechaje yon modèl lang yon sèl fwa epi li di ou gwosè li, apre sa li tradui yon fwa telechajman an fini. Si telechajman an echwe, oswa mesaj la deja nan lang ou, aplikasyon an di sa olye de tradui
- **Chwazi** — kòmanse seleksyon plizyè, pou ou ka aji sou plizyè mesaj an menm tan
- **Silansye mesaj ki soti nan aparèy sa a sou kanal sa a** — (sèlman kanal yo, pa sou pwòp mesaj ou yo) chwazi yon longè silans nan lis la. Mesaj yo toujou sove epi yo vizib; se sèlman notifikasyon ak son ki etenn, e sèlman sou kanal sa a. Yon ti ikòn ojanlè parèt akote non aparèy silansye a, epi menm antre meni an vin **Retire silans aparèy sa a sou kanal sa a**. Silans lan kenbe apre yon redemaraj aplikasyon an
- **Efase** — retire mesaj la nan telefòn sa a. Li mache sou nenpòt mesaj nan konvèsasyon an, pa ou oswa pa lòt moun, e li pa retire l nan nœud oswa telefòn lòt moun

### Priyorite mesaj

Aplikasyon an voye chak mesaj ou ekri ak menm priyorite default la — pa gen okenn nivo ijans oswa alèt pou chwazi, e pa gen anyen nan aplikasyon an ki mete yon mesaj dirèk pi wo pase yon difizyon sou kanal. Nenpòt priyorite ant yo fèt nan firmware, pa isit la. (Aplikasyon an make kèk nan pwòp trafik entèn li yo, tankou pakè admin ak traceroute, kòm fyab oswa anviwònman, men sa pa yon bagay ou kontwole soti nan ekriti mesaj la.)

### Limit mesaj yo

- **Longè maksimòm:** 200 byte (apeprè 200 karaktè pou tèks ASCII)
- Limit 200 byte a aplike nan konpozè andedan aplikasyon an — limit chaj mesh la pwòp li se 233 byte, kidonk mesaj ki soti nan lòt moun ki voye (pa egzanp App Functions) ka rive yon ti kras pi long
- **Limit pousantaj:** Mesh la aplike ekite tan lè; gwo volim mesaj ka ralanti
- **Livrezon:** Mesaj yo eseye ankò otomatikman si yo pa resevwa konfimasyon

## Bon pratik

- Sèvi ak kanal pou kowòdinasyon gwoup
- Sèvi ak mesaj dirèk pou kominikasyon prive ant de moun
- Kenbe mesaj yo kout — bann pasant mesh la limite
- Konfigire chifreman pou kominikasyon sansib

## Tèm ki gen rapò

- [Nœud](nodes) — tape yon nœud pou kòmanse yon mesaj dirèk
- [Paramèt — Aparèy ak Itilizatè](settings-radio-user) — konfigire chifreman kanal ak preset yo
- [MQTT](mqtt) — konekte mesaj kanal yo ak entènèt
- [Konfigirasyon kanal](https://meshtastic.org/docs/configuration/radio/channels) — paramèt kanal detaye sou meshtastic.org
