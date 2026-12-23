---
title: Njoftimet
parent: Udhëzuesi i përdoruesit
nav_order: 18
last_updated: 2026-12-22
description: What each MT_SW notification is for, how to silence one kind without the others, and what you can do from a message notification or a watch.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Njoftimet

MT_SW postoi një njoftim kur diçka në mesh kërkon prezencën tuaj ndërsa aplikacioni është jashtë shikimit: një mesazh, një nyje e re, bateri e ulët, ose një njoftim nga nyja juaj. Secili lloj është kategoria e vet e njoftimeve të Android, kështu që mund ta heshtni njërin dhe t'i mbani të tjerët.

## Kategoritë e njoftimeve

Për t'i parë kategoritë, prekni **Njoftimet e aplikacionit** te seksioni **Informacioni** i **Cilësimeve**. Hapet cilësimi i njoftimeve të Android për MT_SW, ku kategoritë janë në tre grupe.

Në iPhone/iPad ky rresht quhet **Njoftimet (te cilësimet e iPhone)** dhe hap faqen e aplikacionit te Cilësimet e iPhone. Aty janë cilësimet e njoftimeve të sistemit (tingulli, banderolat, shenja, ekrani i kyçjes) dhe ndërruesit për cilat ngjarje shfaqin njoftim: mesazh direkt, nyje të reja, bateri e ulët, reagime, pika të rëndësishme dhe tingulli kur aplikacioni është i hapur. Një ndryshim te cilësimet e iPhone funksionon menjëherë, dhe ndryshimet e bëra nga vetë aplikacioni (për shembull fikja automatike e njoftimeve për nyje të reja në një ngjarje) shfaqen aty.

| Grupi | Kategoria | Dërgohet për | Prekja e saj hap |
|---|---|---|---|
| Mesazhet | Njoftimet e mesazheve direkte | Një mesazh të dërguar drejtpërdrejt për ju | Bisedën |
| Mesazhet | Njoftimet e mesazheve publike | Një mesazh në një nga kanalet tuaja | Kanalin |
| Mesazhet | Njoftimet e reagimeve | Një reagim me emoji ndaj një mesazhi në një nga bisedat tuaja | Bisedën |
| Mesazhet | Njoftimet e pikave | Një pikë e ndarë në mesh, ose kalimi i një gardhi gjeografik | Pikën në hartë |
| Mesazhet | Njoftimet e alarmeve | Një alarm kritik nga një nyje | Bisedën |
| Mesh | Njoftimet për nyje të reja | Një nyje e dëgjuar për herë të parë | Detajet e nyjes, ose lista e nyjeve kur janë disa të reja |
| Mesh | Roja e nyjes | Një nyje e heshtur për më shumë kohë se sa është caktuar për të te roja | Detajet e nyjes |
| Mesh | Njoftimet e ftesave në mesh | Një ftesë për t'u bashkuar me një mesh afër | Zbulimin e mesh-it lokal |
| Mesh | Njoftimet e baterisë së ulët (nyjet e preferuara) | Bateria e një nyjeje të preferuar po ulet | Detajet e nyjes |
| Pajisja | Njoftimet e shërbimit | Lidhja me nyjen tuaj ndërsa aplikacioni punon në sfond | Aplikacionin |
| Pajisja | Njoftimet e baterisë së ulët | Bateria e nyjes suaj po ulet | Detajet e nyjes |
| Pajisja | Njoftimet e pajisjes | Njoftime nga nyja juaj, si kërkesat për verifikimin e çelësave dhe paralajmërimet e sigurisë | Aplikacionin |
| Pajisja | Njoftimet e përditësimit dhe të lidhjes | Një përditësim firmware-i për nyjen tuaj, ose një problem në rilidhje me të | Përditësimin e firmware-it, ose Lidhjet |

Si parazgjedhje, mesazhet direkte, alarmet dhe njoftimet nga nyja juaj shfaqen me kërcim në ekran, ndërsa ftesat në mesh dhe njoftimi i shërbimit vijnë pa tingull, dhe të tjerat bëjnë tingull. Android i mban ndryshimet që bëni në një kategori, dhe aplikacioni nuk mund t'i kthejë ato mbrapsht.

Njoftimet e alarmeve luajnë një tingull alarmi. Për t'i lejuar të kalojnë edhe te Mos shqetëso, hapni kategorinë dhe lejoni që ajo të anashkalojë Mos shqetëso, që është hapi që [Fillimi](onboarding#critical-alerts-permission) ju ofron gjatë konfigurimit.

Nyjet e reja ndajnë një njoftim të vetëm, që i numëron dhe liston pesë më të rejat. Alarmon më së shumti një herë në 15 minuta, dhe përditësohet pa tingull në mes.

Njoftimi i shërbimit qëndron në paneli ndërsa MT_SW është i lidhur në sfond. Shfaq gjendjen e lidhjes, dhe tregon edhe progresin kur po zhvillohet një përditësim firmware-i ose një skanim i presetit. Në Android 16 dhe më të reja mund ta ktheni në një [njoftim adaptiv](connections#adaptive-notifications) që shfaq mesh-in tuaj ose një nyje në shiritin e statusit.

Në një TV aplikacioni shkëputet nga nyja juaj kur largoheni prej tij, pasi të ketë përfunduar çdo përditësim firmware-i ose skanim presetit, dhe rilidhet kur e hapni sërish.

> ℹ️ **Shënim:** Aplikacioni për kompjuter nuk ka kategori njoftimesh. Në vend të kësaj i ndërron njoftimet nga cilësimet e veta, të përshkruara te [Preferencat e njoftimeve](desktop#notification-preferences).

## Kur një mesazh ju njofton

Një njoftim i vetëm mbledh mesazhet e fundit të secilës bisedë. Nëse një mesazh i ri shtohet te ai, varet nga vendi ku jeni:

- **Duke lexuar atë bisedë:** asgjë nuk dërgohet, sepse mesazhi është tashmë në ekran.
- **Në aplikacion, në një ekran tjetër:** njoftimi përditësohet pa tingull.
- **Kudo tjetër:** njoftimi përditësohet dhe ju njofton sipas asaj çfarë është caktuar për kategorinë e tij.

Heshtimi i një bisede ose kanali ndal njoftimet e tij, me përjashtim të një mesazhi që ju përmend. Heshtimi i një nyjeje ndal njoftimet e saj edhe kur ju përmend. Si të heshtni është te [Mesazhet dhe kanalet](messages-and-channels). Një alarm kritik ju njofton edhe kur po lexoni bisedën e tij, dhe vetëm heshtimi e heq atë. Një kanal i heshtur te pajisja heshtet edhe në telefon, me përjashtim të një alarmi kritik ose të një mesazhi që ju përmend.

## Veprimi nga një njoftim

Një njoftim mesazhi ka tri veprime:

- **Përgjigju** dërgon një mesazh në atë bisedë pa hapur aplikacionin. Njoftimi më pas përditësohet për të treguar përgjigjen tuaj.
- **Shëno si të lexuar** pastron numrin e mesazheve të palexuara të bisedës dhe e mbyll njoftimin.
- **👍** i reagon mesazhit më të ri me një gisht lart.

Në Android 11 dhe më të reja, një njoftim mesazhi mund të hapet edhe si flluskë lundruese, e përshkruar te [Flluskat e bisedave](messages-and-channels#conversation-bubbles).

## Në një orë

Një orë Wear OS e çiftuar me telefonin tuaj shfaq çdo njoftim të MT_SW, me përjashtim të njoftimit të shërbimit, që Android e mban në telefon sepse nuk zhduket kurrë. Një njoftim mesazhi i mban veprimet e veta edhe në orë, dhe **Përgjigju** atje mund të ofrojë përgjigje të sugjeruara. Cilësimet e njoftimeve të vetë orës vendosin nëse MT_SW shfaqet fare në të.

## Njoftimet e provës

Te Cilësimet (kompjuter dhe telefon) ka tri butona provë: "Provo alarmin (SOS)", "Provo njoftimin nga pajisja" dhe "Provo njoftimin për nyje të re". Ato tregojnë menjëherë si duken këto njoftime dhe nëse arrijnë fare, pa pritur një ngjarje të vërtetë. Një lloj që është i fikur në cilësime nuk arrin as si provë. Prova e rojes së nyjes është te detajet e nyjes.

## Tema të lidhura

- [Mesazhet dhe kanalet](messages-and-channels) — heshtimi i bisedave dhe nyjeve, flluskat dhe gjendjet e mesazheve
- [Fillimi](onboarding) — hapat e njoftimeve dhe të alarmeve kritike në konfigurim
- [Përditësimet e firmware-it](firmware) — ekrani që hap një njoftim përditësimi
- [Zbulimi i mesh-it lokal](discovery) — çfarë ofron një ftesë në mesh
