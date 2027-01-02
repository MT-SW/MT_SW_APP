---
title: Mizajou firmware
parent: Gid Itilizatè
nav_order: 13
last_updated: 2026-12-18
description: Mete ajou firmware nœud ou a pa Bluetooth, Wi-Fi oswa USB — pwosesis OTA, chèn vèsyon, verifikasyon anvan ak rekiperasyon.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Mizajou firmware

Kenbe nœud mesh ou a ajou ak dènye firmware a pou nouvo fonksyon, koreksyon erè ak amelyorasyon sekirite.

## Chèche mizajou

1. Louvri **Paramèt** pou nœud konekte a epi, anba **Avanse**, tape **Mizajou firmware**. Antre sa a parèt sèlman pou nœud ki kapab OTA.
2. Ekran an louvri ak yon kat pou aparèy ou a: imaj li ak non li, firmware li kouri, ak jan vèsyon chwazi a konpare: **Ajou**, **Vèsyon X disponib**, oswa **Vèsyon X pi ansyen pase firmware sa a** lè enstale l ta fè aparèy la retounen an aryè. **Avanse** sou kat la montre sib PlatformIO ak achitekti a, pou sipò.
3. Anba kat la, chwazi yon chèn vèsyon. Nòt vèsyon chwazi a parèt anba bouton **Mete ajou**. Vèsyon ki pi nouvo a parèt anwo touswit epi li chwazi pa default, nan MT_SW_FIRMWARE tou, epi nouvo kat yon piblikasyon parèt nan lis la san mete aplikasyon an ajou.

![Kat aparèy la ak yon mizajou disponib](../../assets/screenshots/firmware_radio_card.png)

Aplikasyon an di ou tou lè nœud konekte a dèyè dènye vèsyon stab la. Onglet **Konekte** montre yon kat **Mizajou firmware disponib** ki non vèsyon enstale a ak vèsyon stab la, epi yon notifikasyon di menm bagay la yon sèl fwa pou chak nœud ak vèsyon. Bouton an di **Mete ajou** lè aplikasyon an ka mete ajou nœud la sou koneksyon aktyèl la, epi li louvri ekran Mizajou firmware a ak vèsyon stab la chwazi. Li di **Louvri MT_SW_APP Flasher** lè aplikasyon an pa ka.

## Metòd mizajou

Ekran Mizajou firmware a chwazi metòd la selon jan nœud la konekte. Bouton **Mete ajou** a gen ikòn metòd la: Bluetooth, Wi-Fi oswa USB.

| Koneksyon | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Rezo | — | Wi-Fi OTA | — |
| USB | USB File Transfer | — | USB File Transfer |

Kote tablo a pa gen metòd, ekran an di mizajou firmware pa sipòte sou koneksyon sa a. Konekte yon lòt fason, oswa itilize [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) pa Bluetooth

Metòd mizajou ki pi komen pou itilizatè Android yo:

> ⚠️ **Avètisman:** Si ou entèwonp yon mizajou firmware, nœud la ka pa kapab demare. Kenbe telefòn oswa òdinatè a toupre epi tou de aparèy yo ak kouran jiskaske mizajou a fini.

1. Asire ou ke nœud ou a konekte pa Bluetooth.
2. Ale nan ekran Mizajou firmware a.
3. Chwazi **Stab**, **Alpha**, **Nightly** oswa **Fichye lokal**, epi chwazi vèsyon firmware ou vle a.
4. Verifye lis **Anvan ou mete ajou, asire ou ke:** ki anwo bouton an: aparèy la chaje oswa branche, telefòn oswa òdinatè ou rete toupre l, epi aplikasyon an rete louvri jiskaske l fini. Sou Wi-Fi dezyèm liy lan di "telefòn oswa òdinatè ou ak aparèy la rete sou menm rezo a", sou USB "kab la rete branche".
5. Tape **Mete ajou**. Mizajou a kòmanse touswit. Ak **Efase aparèy pandan mizajou** limen, **Efase epi mete ajou?** mande premye. Pou **Fichye lokal**, bouton an di **Chwazi fichye lokal** epi louvri chwazè fichye a.
6. Tann mizajou a fini. Ekran an di etap li ye a: **Prepare aparèy ou**, **Voye firmware**, epi apre sa **Rekòmanse aparèy ou**. Pandan aplikasyon an ap pale ak aparèy la, **Detay** montre sa li ap fè nan moman sa a.

![Lis verifikasyon ki anwo bouton Mete ajou a](../../assets/screenshots/firmware_checklist.png)

![Ap voye firmware, ak pwogrè transfè a](../../assets/screenshots/firmware_sending.png)

Pandan mizajou a ap telechaje, trete, voye oswa verifye, ekran an rete limen. Pandan yon mizajou, ansanm ak revizyon bootloader a, bouton retou sistèm nan oswa jès retou a ak flèch anwo a mande **Sispann mizajou?** ak **Sispann** ak **Kontinye**. Yon nœud ki nan mitan yon mizajou rete nan mòd mizajou jiskaske ou fini oswa rekipere l. Ou ka tou tape **Jwe Chirpy Hop** pou jwe yon ti jwèt kouri: tape pou sote, glise anba pou bese. Pwogrè mizajou a rete vizib anba jwèt la, epi retou a retounen sou ekran mizajou a. Lè mizajou a fini oswa echwe, jwèt la kanpe epi li ofri **Retounen nan mizajou**. Pi bon pwen ou a sove sou aparèy sa a.

![Firmware ap cheche mizajou](../../assets/screenshots/firmware_checking.png)

Gen kèk kat ki vini ak yon bootloader ki pa kapab resevwa yon mizajou Bluetooth. Pou yo, ekran an montre yon kat avètisman anvan ou kòmanse, ak yon konsèy pou kat la lè li egziste. **Pa montre ankò pou aparèy sa a** kache li pou nœud sa a. Lè yon bootloader nRF estòk limite vitès telechajman an, ekran an di sa pandan telechajman an, epi ankò sou ekran siksè a, ak yon lyen ki mennen nan Meshtastic nRF52 Bootloader, ki fè mizajou Bluetooth yo pi rapid.

#### Efase aparèy pandan mizajou

Kote aplikasyon an ofri l, yon bouton **Efase aparèy pandan mizajou** parèt anwo bouton mizajou a. Se yon chwa pou chak mizajou epi li pa janm sonje.

| Metòd | Sa efasman an fè |
|---|---|
| BLE / Wi-Fi OTA | Remèt aparèy la nan konfigirasyon faktori apre yo fin verifye mizajou a. Tout paramèt ak jimelaj Bluetooth yo retire. |
| USB | Efase tout flash aparèy la nèt, epi enstale firmware chwazi a depi nan konmansman. |

Yo pa ofri l pou yon fichye firmware lokal oswa pandan yon mizajou rekiperasyon; efasman USB a mache ak sekans antretyen ki anba a (Android ak òdinatè). Sou USB yo ofri l sèlman pou nœud nRF52 ak RP2040, e lè aplikasyon an pa kapab efase youn san danje, bouton an parèt dezaktive ak rezon an. Apre sa, aparèy la bezwen konfigirasyon ak jimelaj ankò.

### Materyèl ki pa konnen: chwazi kalite a

Lè aplikasyon an pa kapab di ki materyèl sa a ye (yon kat fèt nan kay / PRIVATE_HW, oswa yon pò oswa aparèy chwazi san koneksyon), ekran mizajou a montre bouton **ESP32**, **nRF52** ak **RP2040**. Chwa a detèmine ki enstalatè ki itilize; apre sa ou chwazi pwòp fichye ou. Yon kalite ki pa kapab flash sou koneksyon aktyèl la parèt grizi. Tout vèsyon (kab kote sistèm nan sipòte l). San koneksyon, bouton yo parèt sèlman apre ou chwazi **Pa sou lis la (DIY oswa lòt)** nan fen lis modèl yo. Kestyon an ak antre sa a parèt sèlman ak fichye lokal la, paske pa gen anyen pou telechaje pou yon kat konsa.

### ESP32 pa Bluetooth san koneksyon ak aplikasyon an

Yon ESP32 ki mache men ki pa konekte ak aplikasyon an ka chwazi nan lis aparèy Bluetooth yo (onglet "Lòt aparèy"), bay modèl li, epi flash ak yon fichye. Aplikasyon an voye aparèy la dirèkteman lòd mòd OTA a epi li ekri fichye a pa Bluetooth.

Li mache sèlman si aparèy la deja gen yon patisyon OTA (sa depann de jan li te enstale; aplikasyon an pa kapab chanje l). San l, aparèy la refize epi pa gen anyen ki chanje. Li mache tou pa sou yon aparèy ki gen mòd jere limen. Si pa gen patisyon OTA, konekte aparèy la ak yon kab epi fè yon enstalasyon konplè nan aplikasyon an (faktori / fichye konplè, ak pwòp fichye konplè ou soti nan distribisyon nou an). Yon enstalasyon konplè efase paramèt, kanal ak kle yo, kidonk sove yon kopi sovgad done ou anvan. Apre sa patisyon OTA a la.

### OTA pa Wi-Fi (ESP32 konekte sou rezo)

Lè yon nœud ESP32 konekte sou rezo olye de Bluetooth, aplikasyon an ofri **Wi-Fi OTA**, ki voye menm mizajou a sou TCP:

1. Konekte ak nœud la sou rezo (gade [Koneksyon](connections)).
2. Louvri ekran Mizajou firmware a epi chwazi yon vèsyon.
3. Tape **Mete ajou**. Kenbe nœud la ak telefòn oswa òdinatè ou sou menm rezo a pandan tout transfè a.

Wi-Fi OTA enstale imaj aplikasyon ESP32 la, yon fichye `.bin`, olye de `.uf2` yon mizajou USB itilize. Aplikasyon an chwazi fichye ki kòrèk la nan vèsyon an pou ou.

#### Premye fwa sou yon ESP32 ak firmware MT_SW: fichye konplè a (`-full.bin`)

Mizajou sou lè (OTA) ki soti nan aplikasyon sa a mache sou yon ESP32 sèlman apre ou fin flash yon fichye konplè espesyal (`-full.bin`) yon sèl fwa.

- Flash fichye sa a soti nan yon paj web: web flasher orijinal la oswa yon lòt. Flash li soti nan aplikasyon sa a pa pral mache.
- **Avètisman:** fichye a efase tout paramèt aparèy la. Premyèman fè yon sovgad paramèt yo, apre sa flash fichye a, apre sa restore paramèt yo.
- Apre sa, chak mizajou ki vini sou Wi-Fi mache nan aplikasyon sa a.
- Si ou deja flash firmware orijinal la ak web flasher la epi ou itilize opsyon efasman an, ou gen sa deja e ou ka mete ajou touswit.
- Si ou bezwen yon `-full.bin` pou aparèy ou a, mande ekip MT_SW la epi di yo ki materyèl ou genyen.

Menm enfòmasyon an parèt sou ekran Mizajou firmware a lè ou chwazi **Fichye lokal** pou yon ESP32.

### ESP32 pa USB (Android ak òdinatè)

**Chwa ak zouti:** "Mizajou lojisyèl" oswa "Enstalasyon konplè"; paramèt avanse yo dèyè roulman an.

**Zouti ESP32 (Android ak òdinatè).** Sovgad otomatik paramèt anvan flash (ou ka etenn li), verifye si fichye a antre nan patisyon an, sovgad konplè memwa nan yon fichye, enfòmasyon chip ak yon monitè seri. Poko eseye sou yon aparèy. Sovgad yo gen kle aparèy la, pa pataje yo.

**Lòt opsyon USB ESP32.** Dèyè roulman ESP32 la: telechajman konprese (aktive pa default), vitès jiska 921600, adrès pare pou fichye siplemantè ak efasman memwa ak konfimasyon. Gwosè flash la li nan chip la. Poko eseye sou yon aparèy.

**Enstalasyon pwòp soti nan yon vèsyon pa USB.** Ak enstalasyon konplè limen, aplikasyon an telechaje .factory.bin aparèy la pou kont li. Poko eseye sou yon aparèy.

Konekte aparèy la ak yon kab epi konekte ak li pa USB. Yon fichye aplikasyon senp ekri sèlman aplikasyon an. Fichye faktori ak konplè bezwen "Enstalasyon konplè". Mòd avanse a pèmèt yon adrès, plis fichye, efase flash la (sèlman enstalasyon konplè) ak ekriti pi rapid. iPhone/iPad pa pèmèt sa.

### Mizajou USB nan aplikasyon an

Lè nœud nRF52 oswa RP2040 ou konekte sou **USB/seri** (olye de Bluetooth), ekran Mizajou firmware a ofri **USB File Transfer**. Aplikasyon an rekòmanse aparèy la nan mòd mizajou, epi li montre **Mizajou sou USB** kòm etap ki nimewote: premye a, mete aparèy la nan mòd mizajou, fèt deja, epi **Chwazi lektè** mande lektè aparèy la, apre sa aplikasyon an ekri fichye `.uf2` la sou li. Sou òdinatè etap sa a di **Sove firmware** epi li sove fichye a ak yon chwazè fichye. Opsyon sa a parèt sèlman sou yon koneksyon USB/seri. Li pa disponib pa Bluetooth, e nœud ESP32 yo pa gen chemen mizajou USB nan aplikasyon an.

![Mizajou sou USB kòm etap ki nimewote, jan òdinatè a montre yo](../../assets/screenshots/firmware_usb_steps.png)

Aplikasyon web la fè menm mizajou a sou Web Serial: li rekòmanse nœud la nan mòd DFU epi li sove `.uf2` la ak fenèt sove navigatè a; chwazi lektè DFU nœud la la. Kote navigatè a pa gen fenèt sove a, fichye a rive kòm telechajman, epi mizajou a fini sèlman lè ou kopye l sou lektè sa a. Se sèl mizajou aplikasyon web la ofri; mizajou Bluetooth ak nœud ESP32 bezwen aplikasyon Android oswa òdinatè a, oswa [Web Flasher](https://flasher.meshtastic.org). Lis vèsyon yo telechaje sèlman sou sit ki pèmèt sèvè firmware a; yon kopi pwòp aplikasyon web la mete ajou soti nan yon fichye lokal.

Yon bootloader nRF vendè ki bay kòm yon `.zip` (pa egzanp RAK WisBlock RAK4631) pa ka kopye sou lektè a. Itilize mizajou bootloader aplikasyon an, oswa flash `.zip` la ak yon zouti DFU seri tankou `adafruit-nrfutil`. Yon bootloader ki bay kòm yon `update-....uf2` **ka** enstale lè ou kopye l sou lektè a; se konsa mizajou bootloader aplikasyon an pwòp fonksyone. Aplikasyon an montre yon konsèy lè chemen sèlman seri a aplike.

### Efasman faktori ak mizajou bootloader

Sou yon koneksyon **USB/seri**, aparèy nRF52 ak RP2040 yo ka efase kòm yon pati nan yon mizajou — sa a se opsyon **Efase aparèy pandan mizajou** ki dekri pi wo sou paj sa a. Aparèy nRF52 ofri anplis **Mete bootloader ajou** lè yon bootloader amelyore pibliye pou kat la; aparèy RP2040 pa gen bootloader Adafruit, kidonk yo pa janm wè l. Mizajou an enstale [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) vèsyon ki nonmen sou kat la.

Tou de mache sou Android ak òdinatè (sou òdinatè ou chwazi dosye lektè aparèy la). iPhone/iPad pa gen yo — itilize [Web Flasher](https://flasher.meshtastic.org) sou yon òdinatè.

Chwazi yon vèsyon firmware anvan youn oswa lòt: aplikasyon an kache tou de jiskaske yo chwazi yon vèsyon, paske firmware a reenstale apre aparèy la efase oswa apre yo ekri nouvo bootloader la.

Yon efasman USB ak yon mizajou bootloader ekri de fichye youn apre lòt, kidonk yo mande ou chwazi lektè mizajou aparèy la de fwa: yon fwa pou imaj efasman an oswa bootloader la, ankò apre pou firmware a. Chak pasaj montre etap ki nimewote li yo. Yon efasman kòmanse touswit ke ou tape **Chwazi lektè** epi chwazi lektè a; yon mizajou bootloader montre anvan tout bagay vèsyon ki enstale ak dènye vèsyon an, epi pa gen anyen ki ekri jiskaske ou tape **Enstale bootloader**. **Sote** reenstale firmware a san l.

Aplikasyon an li `INFO_UF2.TXT` nan lektè ou chwazi a pou konfime ke se vre lektè mizajou aparèy la epi pou idantifye kat la anvan li ekri anyen.

Pou yon mizajou bootloader, aplikasyon an li tou vèsyon bootloader ki enstale a nan `INFO_UF2.TXT` epi li montre l akote dènye vèsyon an anvan li ekri anyen. Lè firmware k ap mache a pa rapòte bootloader li, vèsyon ki enstale a parèt sèlman apre aparèy la fin rekòmanse nan mòd mizajou. Si de yo koresponn, bootloader la rete jan li ye: tape **Swivan** pou reenstale firmware a. Otreman, chwazi **Enstale bootloader** pou ekri l, oswa **Sote** pou reenstale firmware a san chanje l.

![Bootloader ki enstale a ak dènye a anvan anyen pa ekri](../../assets/screenshots/firmware_bootloader_review.png)

Sou nRF52 aplikasyon an dwe deja konnen ki pil Bluetooth aparèy ou a itilize anvan li kòmanse, paske li pa kapab li bootloader la jiskaske aparèy la fin rekòmanse. Si li pa kapab konfime pil la, li refize efase epi li voye ou nan [Web Flasher](https://flasher.meshtastic.org) olye. Nan Web Flasher, chwazi move pil Bluetooth ka kite nœud la rekiperab sèlman ak yon pwogramè materyèl.

Lè lektè a ka li, fason yon aparèy nRF52 efase depann de bootloader li:

- **Bootloader pi resan yo efase tèt yo.** Yon bootloader ki anonse sipò efasman faktori nan `INFO_UF2.TXT` (OTAFIX 2.4 ak pi resan) pran yon sèl fichye efasman, ki pa depann de kat la. Bootloader la efase paramèt ou, kanal, kle ak lis nœud ki sove a pou kont li, kite firmware ki enstale a la, epi li tounen kòm yon lektè mizajou yon oswa de segonn apre pou fichye firmware a. Pa gen chwa pil Bluetooth pou fè erè sou chemen sa a.
- **Bootloader pi ansyen yo bezwen yon efasman ki espesifik a pil Bluetooth.** Sou yo, aplikasyon an ekri yon ti pwogram efasman ki matche ak pil Bluetooth aparèy ou a, epi li kòmanse l sou pò seri a. Si lektè a rapòte yon lòt pil pase sa ki te atann, aplikasyon an refize olye de devine.

Aplikasyon an chwazi chemen an dapre sa lektè a rapòte; ou pa chwazi l.

Menm jan ak Bluetooth, **Mete bootloader ajou** mande ki bootloader pou enstale (gade anba a) ak sa pou mete tounen: **pwòp fichye .uf2 ou** oswa vèsyon ofisyèl la, ki ekri sèlman lè ou chwazi l, apre yon avètisman.

### Vèsyon bootloader ak mizajou sou Bluetooth

Yon nœud nRF52 sou firmware ki rapòte vèsyon bootloader li montre l pandan l ap mache. Kat aparèy la sou ekran firmware a montre lè sa a yon liy **Bootloader** ak dènye vèsyon an akote, sou nenpòt koneksyon. Tout bootloader anvan 2.6.0 rapòte menm valè a, kidonk yo parèt **Bootloader: pi ansyen pase 2.6.0**. Yon nœud ki pa rapòte okenn vèsyon montre pa gen liy.

Ekran an ofri **Mete bootloader ajou** sou Bluetooth lè tout bagay sa yo vre:

- nœud la konekte pa Bluetooth

Apre ou tape bouton an, ou chwazi **ki bootloader** pou enstale:

- **Dènye vèsyon** (default). Si aparèy la deja genyen l, pa gen anyen ki ekri.
- **Lòt vèsyon**, ansyen yo tou, soti nan lis vèsyon yo ki li sou entènèt; telechajman an verifye ak sòm kontwòl li.
- **Pwòp fichye bootloader ou**: `.zip` sou Bluetooth, `.uf2` sou USB.

Dènye pakè bootloader telechaje a rete nan aplikasyon an: menm yon an ka enstale ankò san entènèt, epi lis vèsyon yo nan dènye telechajman an rete disponib. Firmware orijinal la toujou telechaje soti sou entènèt.

Sou ekran mizajou a, **Bootloader ki sove** kenbe pakè pou jiska 5 modèl (yon vèsyon pou chak modèl) pou kote ki pa gen entènèt. Yon pakè ki sove itilize pou kont li. Lè yon vèsyon pi nouvo sòti, **Mete ajou** telechaje l pou modèl ki sove yo, **Ranplase** chanje yon modèl pou yon lòt, epi **Efase** libere yon plas. Pote pwòp fichye firmware ou.

Lè ou sove, ou chwazi **modèl ak vèsyon**. Lè yon pi nouvo sòti, ekran mizajou a mande si li dwe telechaje l pou tout modèl ki sove yo, pou yonn, oswa pa kounye a. **Bootloader ak men** (yon kat nRF52 fèt nan kay oswa yon ki pa gen modèl li konnen) pèmèt ou chwazi yon modèl ak vèsyon, telechaje l yon fwa oswa sove l, epi enstale l ak pwòp fichye firmware ou. Non modèl la pa verifye lè sa a: yon move chwa ka rann aparèy la enitil.

**nRF pa kab** (Android ak òdinatè): ak yon aparèy nRF52, konekte oswa chwazi nan lis la, ekran mizajou a ofri **Mete bootloader ajou** ak **Efase** (efase sèlman, oswa efase epi enstale firmware a). Aplikasyon an rekòmanse aparèy la nan mòd mizajou pou kont li (konekte, oswa chwazi nan lis pò yo); si pa gen lektè ki parèt, peze RESET de fwa. Apre sa chwazi lektè a. Sou Bluetooth yo ka enstale yon bootloader tou sou yon aparèy chwazi san koneksyon (**Mete bootloader ajou**).

**Efasman nRF52 sou Bluetooth (tout vèsyon).** Bouton **Efase** an mache tou sou Bluetooth, tou sou iPhone/iPad ak san entènèt: aplikasyon an voye pwòp ti pwogram li, ki efase paramèt, kanal, kle, lis nœud ak jimelaj sou nRF52840, epi apre sa enstale firmware a oswa kite aparèy la nan mòd mizajou. Bootloader a pa chanje; memwa ekstèn lan pa efase. Anvan nenpòt efasman (kab tou) aplikasyon an mande yon dezyèm fwa epi ou dwe tcheke yon bwat. Poko eseye sou yon aparèy.

Mizajou: yon aparèy ki rekòmanse pandan yon ekriti lektè a pa rapòte ankò kòm yon echèk; yon konsèy pou debranche USB pandan yon mizajou bootloader. Kalite lè: endis VOC ak NOx.

Jiska 5 vèsyon firmware ofisyèl ka sove pou sèvis sou teren anba roulman ekran mizajou a; pa kab, aplikasyon an ofri pou enstale firmware a apre bootloader la.

Fichye efasman yo sove ak bootloader yo anba roulman an.

Ekran an gen yon sèl bouton **Mete bootloader ajou**; chwazi modèl ak vèsyon ak men louvri nan fenèt pa l (touswit sou Bluetooth). **Efase** grize lè li pa kapab itilize.

Sou Bluetooth bouton **Mete bootloader ajou** rekòmanse aparèy la nan mòd mizajou pou kont li (tout vèsyon).

Bootloader ki sove louvri soti nan **roulman** ki nan baryè anwo ekran mizajou a, ak nenpòt aparèy (ESP32 tou) oswa pa gen.

**Avètisman:** yon bootloader move, andomaje oswa pi ansyen ka rann aparèy la enitil pou tout tan. Yon lòt vèsyon oswa yon fichye pa pa ou mande "Mwen konprann risk la". Aplikasyon an pa kapab verifye si pwòp fichye ou a konvni ak kat la.

Aplikasyon an mande tou kisa pou enstale apre bootloader la: **pwòp fichye OTA .zip ou** oswa vèsyon orijinal la. Orijinal la enstale sèlman lè ou chwazi l, apre yon avètisman ki di ke lòt firmware (pa egzanp MT_SW_FIRMWARE) ta pèdi kèk fonksyon. Lè aparèy la mache ak yon firmware ki pi nouvo pase ofisyèl yo, se sèlman pwòp fichye ou ki ofri.

Debranche kab USB a anvan ou kòmanse. Ak yon kab branche, nouvo bootloader la parèt kòm yon lektè mizajou, pa sou Bluetooth, epi aplikasyon an pa kapab voye firmware a.

Aplikasyon an voye nouvo bootloader la sou Bluetooth, apre sa enstale fichye ou a oswa vèsyon orijinal la, paske ekri bootloader la efase l. Tout mizajou a pran anviwon 10 minit. Apre sa liy **Bootloader** a montre dènye vèsyon an.

Anvan li ekri, aplikasyon an verifye telechajman an epi li li non kat la nan bootloader la. Si pakè a echwe verifikasyon, pa gen anyen ki ekri. Sou Bluetooth mizajou a mache sèlman sou yon bootloader ki itilize Legacy DFU. Sou nenpòt lòt, mizajou a kanpe san anyen ki ekri epi aplikasyon an eseye remete nœud la nan firmware li. Si li rete nan mòd mizajou, gade [Mizajou bloke](#mizajou-bloke). Si bootloader la nonmen yon lòt kat oswa pa nonmen okenn, pa gen anyen ki ekri epi nœud la rekòmanse nan firmware li.

Yon nœud ki pa retounen sou Bluetooth apre bootloader la ekri ka fini nan youn nan de fason: enstale firmware a soti nan lektè mizajou li pa USB, oswa debranche l, rekòmanse l, epi itilize **Repran mizajou firmware** nan onglet **Konekte**.

### Sa bootloader nRF52 la fè

Vèsyon 2.6.0 ak pi resan nan Meshtastic nRF52 Bootloader fè bagay sa yo pandan lektè mizajou a ap mache.

- **Sovgad.** `CURRENT.UF2` sou lektè a se yon kopi firmware ki enstale a. Kopye l pou fè sovgad, oswa mete l tounen sou lektè a pou reenstale.
- **Ekran.** Sou yon nœud ki gen ekran, tit la di BOOTLOADER, ERASE, WRONG FILE oswa NO FIRMWARE, epi yon bann pwogrè montre kopi a.
- **Rapò erè.** Apre yon erè, bootloader enrejistre l yon fwa, epi aplikasyon an montre **Bootloader rapòte yon erè:** ak valè `id`, `pc` ak `info` yo premye fwa li li lektè a pandan yon mizajou USB.
- **Move fichye.** Yon fichye firmware kat la pa kapab pran refize kòm WRONG FILE.
- **Kopi entèwonp.** Si yo rale kab la pandan yon kopi, nœud la pa gen firmware. Branche l ankò epi kopye firmware a yon fwa ankò.
- **Repo.** Apre 6 minit san aktivite mizajou, yon nœud ki gen firmware demare l. Yon nœud ki pa gen firmware kontinye ap tann.
- **Kat ak yon sèl bouton.** T1000-E ak MeshTracker X1 pa gen bouton reset. Kenbe bouton an pandan 3 segonn oswa konsa pandan nœud la ap limen pou antre nan mòd mizajou. Ejekte lektè a nan òdinatè a pou sòti san kopye yon fichye. Mizajou USB aplikasyon an pa bezwen bouton.

### Lòt opsyon flash

Pou rekiperasyon oswa lè ni OTA ni USB nan aplikasyon an pa disponib:
- Itilize [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Oswa [zouti CLI Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) sou òdinatè

## Chèn vèsyon

| Chèn | Deskripsyon |
|---------|-------------|
| Stab | Rekòmande pou pifò itilizatè yo; vèsyon ki teste |
| Alpha | Vèsyon apèsi; ka gen erè |
| Fichye lokal | Flash yon fichye firmware ou chwazi ou menm, olye de yon vèsyon telechaje. Bouton an di **Chwazi fichye lokal**, epi aplikasyon an mande ou konfime non fichye a anvan flash |

## Lis verifikasyon anvan mizajou

Anvan ou mete ajou:
- [ ] Batri pi wo pase 50%, rekòmande. Aplikasyon an pwòp li refize kòmanse yon mizajou sèlman lè nœud la rapòte 10% oswa mwens
- [ ] Yon koneksyon ki estab pa metòd ou ap itilize pou mete ajou a: Bluetooth, Wi-Fi, oswa USB
- [ ] Note paramèt aktyèl ou yo (yo ka remete nan default sou gwo chanjman vèsyon)
- [ ] Gade nòt vèsyon yo pou chanjman ki kase bagay
- [ ] Mete ajou aplikasyon MT_SW ou a menm, avan oswa ansanm ak mizajou firmware yo, pou asire konpatibilite

## Apre mizajou

Apre firmware a ekri, aplikasyon an verifye mizajou a epi li tann aparèy la retounen sou liy:

![Rekòmanse aparèy ou pandan aplikasyon an ap tann li rekonekte](../../assets/screenshots/firmware_verifying.png)

Lè mizajou a reyisi:
- Nœud la rekòmanse pou kont li
- Koneksyon Bluetooth lan tabli ankò
- Verifye si paramèt ou yo rete entak
- Konfime nouvo vèsyon an sou kat aparèy la anwo ekran Mizajou firmware a — li parèt tou sou paj detay nœud la ak sou ekran Koneksyon yo

![Mizajou firmware reyisi](../../assets/screenshots/firmware_success.png)

## Rezoud pwoblèm

### Mizajou bloke

Si mizajou a parèt jele:
- Bay li yon minit. Apre yo fin ekri imaj la, aplikasyon an tann jiska **60 segonn** pou nœud la retounen epi rapòte nouvo vèsyon li, kidonk yon pozisyon nan etap verifikasyon an nòmal.
- Si li toujou bloke apre sa, etenn epi limen nœud la.
- Eseye mete ajou a ankò.

Mesaj **Verifikasyon depase delè a. Aparèy la pa rekonekte alè.** vle di imaj la te ekri men nœud la pa retounen nan fenèt sa a. **Eseye ankò** tann nœud la ankò san ekri anyen, epi **Fini** fèmen ekran an. Si nœud la toujou pa retounen, etenn l, apre sa louvri ankò ekran Mizajou firmware a epi verifye vèsyon an sou kat aparèy la anvan ou re-kouri mizajou a.

### Mizajou a pa fini

Lè yon mizajou kanpe, ekran an di **Mizajou a pa fini** ak sa pou fè apre. Lè sèl eksplikasyon an se yon erè teknik, li di mizajou a kanpe anvan li fini, epi **Detay** montre erè a. **Eseye ankò** tcheke nœud la ankò; lè yon mizajou Bluetooth te kite l ap tann nan mòd mizajou, ekran an ofri mizajou rekiperasyon an olye de sa.

![Erè mizajou firmware](../../assets/screenshots/firmware_error.png)

### Aparèy ou a pa antre nan mòd mizajou

Yon aparèy nRF52 sou yon bootloader pi ansyen pase 2.6.0 souvan rekòmanse dirèk nan firmware li lè yon mizajou Bluetooth mande li tann nan mòd mizajou. Ekran an di sa lè tout bagay sa yo vre: aparèy la te aksepte demand rekòmansman mizajou Bluetooth la, pa gen okenn eskanè ki te jwenn li nan mòd mizajou, bootloader li pi ansyen pase 2.6.0 oswa pa rapòte, epi aplikasyon an gen yon bootloader pi nouvo pou kat sa a. Mete bootloader la ajou sou USB, epi apre sa eseye mizajou Bluetooth la ankò: sou Android, konekte aparèy la ak aplikasyon an ak yon kab epi tape **Mete bootloader ajou** sou **Mizajou firmware**; sou yon òdinatè, swiv [Mete ajou bootloader nRF52 la](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), gid la **Aprann plis** louvri. Si bootloader la deja aktyèl, bliye aparèy la nan paramèt Bluetooth telefòn nan, jimele l ankò epi eseye ankò: yon jimelaj ki vye ka tou anpeche l antre nan mòd mizajou.

### Aparèy la pa demare apre mizajou

Yon mizajou Bluetooth ki kanpe a mitan chemen ka kite nœud la ap tann nan mòd bootloader. Pandan aplikasyon an dekonekte, onglet **Konekte** montre yon kat **Fini mizajou** ki non nœud la. Tape **Repran mizajou firmware** epi kenbe nœud la toupre pou aplikasyon an ka re-flash li, oswa fèmen kat la si mizajou a pa ka fini soti nan telefòn nan.

Si aplikasyon an di ou mizajou Bluetooth la pa t kapab fini, swiv enstriksyon li bay: konekte nœud la sou USB epi sove firmware a sou lektè mizajou li. Yon zouti DFU seri tankou `adafruit-nrfutil` mache tou soti nan yon òdinatè. Yon bootloader nRF ki an estòk pa kapab fini yon mizajou sou lè ki kanpe pa fason serye.

Sou Meshtastic nRF52 Bootloader 2.6.0 ak pi resan, yon mizajou Bluetooth ki koupe ka rekòmanse, e kote nœud la ap tann depann de kouran li:

- Sou batri, li ap tann mizajou Bluetooth la, kidonk **Repran mizajou firmware** ka rive jwenn li.
- Branche nan yon òdinatè, li montre NO FIRMWARE epi li parèt kòm lektè mizajou li, pa sou Bluetooth. Kopye fichye `.uf2` firmware kat ou a sou lektè a, oswa itilize [Web Flasher](https://flasher.meshtastic.org). Debranche l pou repran sou Bluetooth. Mizajou USB aplikasyon an pa kapab kòmanse isit la.

Sinon, si nœud ou a pa demare:
1. Eseye konekte pa USB ak yon òdinatè
2. Itilize web flasher nan mòd rekiperasyon/DFU
3. Flash yon vèsyon firmware ki konnen ki bon
4. Tcheke Discord pwojè orijinal la pou etap rekiperasyon pou aparèy espesifik la

### Avètisman konpatibilite

Lè l ap konekte, aplikasyon an konpare firmware nœud la ak de limit e li reyaji diferan ak chak:

| Vèsyon firmware | Sa ou wè | Sa ki fèt |
|---|---|---|
| Anba **2.3.15** | **Mizajou firmware obligatwa.** | Aplikasyon an dekonekte ak nœud la. Li pa travay ak firmware ki sa vye a. |
| **2.3.15** jiska, san konte, **2.5.14** | **Mizajou firmware obligatwa** | Nœud la rete konekte, men fenèt la bloke rès aplikasyon an jiskaske firmware a mete ajou. Li nonmen vèsyon ki enstale a, minimòm nan ak dènye vèsyon stab la. **Mete firmware ajou** louvri ekran Mizajou firmware a; **Dekonekte** lage nœud la. |
| **2.5.14** oswa pi resan | Pa gen anyen | — |

Yon chèn vèsyon aplikasyon an pa kapab li yo inyore, olye de trete l kòm twò ansyen, kidonk yon lekti tranzitwa pa dekonekte yon nœud ki mache.

## Tèm ki gen rapò

- [Koneksyon](connections) — rekonekte apre yon mizajou firmware
- [Gid flash firmware](https://meshtastic.org/docs/getting-started/flashing-firmware) — gid konplè pou flash firmware sou meshtastic.org
- [Aparèy ki sipòte](https://meshtastic.org/docs/hardware/devices) — tcheke konpatibilite firmware pa aparèy
- [FAQ](https://meshtastic.org/docs/faq/) — kesyon ki pi komen sou meshtastic.org
