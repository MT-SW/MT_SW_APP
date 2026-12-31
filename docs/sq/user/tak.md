---
title: Integrimi TAK
parent: Udhëzuesi i përdoruesit
nav_order: 10
last_updated: 2026-11-15
description: Ndërveproni me ATAK dhe WinTAK — ndarja e pozicionit CoT, rolet TAK dhe konfigurimi i shtojcës.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integrimi TAK

MT_SW integrohet me ekosistemin Team Awareness Kit (TAK), duke mundësuar ndërveprimin mes nyjave mesh dhe aplikacioneve TAK si ATAK dhe WinTAK.

## Përmbledhje

Moduli TAK lejon nyjat mesh të:
- Ndajnë të dhëna pozicioni në formatin CoT (Cursor on Target) të pajtueshëm me TAK
- Shfaqen si anëtarë ekipi në hartat TAK
- Marrin mesazhe TAK PLI (Position Location Information)

## Konfigurimi

### Kërkesat paraprake

- ATAK (Android Team Awareness Kit), iTAK ose WinTAK të instaluar
- **Roli i pajisjes** i nyjës suaj (Konfigurimi i pajisjes) i vendosur në **TAK** ose **TAK Tracker** — kjo është ajo që e bën modulin TAK të shfaqet fare te Konfigurimi i moduleve
- Firmware 2.8.0 ose më i ri në nyjë. Firmware më i vjetër pranon një shkrim konfigurimi TAK dhe kurrë nuk e ruan, ndaj aplikacioni e fsheh hyrjen e modulit TAK nën atë version edhe kur roli është vendosur saktë. Shih [Përditësimet e firmware-it](firmware)

> ⚠️ **Kujdes:** **Shtojca e vjetër e ATAK-ut** nuk është më pjesë e kësaj rruge dhe nuk mund të punojë. Ajo lidhej përmes API-t AIDL ndër-proces,
> që u hoq në aplikacionin 2.8.0; shërbimi mesh punon vetëm brenda procesit. Mos e instaloni. Ndërveprimi kalon përmes serverit
> lokal TAK të aplikacionit dhe Konvertuesit Mesh në CoT, të dyja të përshkruara në seksionet në vijim,
> me ATAK të zakonshëm në të njëjtin telefon ose WinTAK në të njëjtin kompjuter.

### Konfigurimi

Shkoni te **Cilësimet → Konfigurimi i moduleve → TAK (ATAK)**. Cilësimet e vetë modulit janë identiteti juaj TAK — nuk ka këtu një ndërrues të veçantë aktivizimi, sepse cilësimi **Roli i pajisjes** te Konfigurimi i pajisjes është ai që e ndez TAK-un. Nyja juaj transmeton këtë identitet, që shfaqet në hartat TAK.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Roli | Roli juaj operacional brenda ekipit: Anëtar ekipi, Udhëheqës ekipi, HQ, Snajper, Mjek, Vëzhgues i përparuar, RTO, ose K9 | Parazgjedhja (Anëtar ekipi) |
| Ekipi | Ngjyra e ekipit tuaj në hartën TAK, një nga 14 ngjyrat standarde të ekipeve TAK, si Blu, E kuqe, Qiellore ose E gjelbër | Parazgjedhja (Qiellore) |

Thirrja juaj TAK nuk është cilësim i veçantë. Firmware-i përdor emrin e gjatë të nyjës suaj.

Ngjyrat e ekipeve janë ngjyrat standarde TAK, prandaj koordinoni me ekipin tuaj TAK që të përdorni caktime të njëtrajtshme ekipesh.

### Serveri lokal TAK

Aplikacioni mund të ekzekutojë edhe një **server lokal TAK**, që ATAK në **të njëjtin telefon**, WinTAK në të njëjtin kompjuter ku punon aplikacioni për kompjuter, ose ATAK/iTAK në të njëjtin iPhone ose iPad, të lidhen drejtpërdrejt pa një server TAK në distancë. Serveri lidhet vetëm me localhost (`127.0.0.1:8089`) dhe përdor TLS me vërtetim reciprok të certifikatave (mTLS), kështu që nuk arrihet nga pajisje të tjera në rrjet.

Hapni **Cilësimet → Të avancuara → Serveri TAK**. Këto janë cilësime të aplikacionit të ruajtura në këtë telefon, prandaj ndodhen pranë **Përditësimit të firmware-it** dhe **Panelit të korrigjimit**, jo nën konfigurimin e modulit TAK — dhe për këtë nuk kërkojnë as rol TAK, as firmware 2.8.0. Në Android 17 dhe më të ri, ndezja e serverit kërkon lejen e rrjetit lokal që i nevojitet për të hapur lidhjen e vet, dhe shpjegon pse më parë, nëse e keni refuzuar një herë. Nëse Android nuk pyet më, aplikacioni e fik serverin përsëri dhe ofron hapjen e cilësimeve të aplikacionit:

![Cilësimet e Serverit lokal TAK me ndërruesin e aktivizimit dhe opsionin e eksportit](../../assets/screenshots/tak_server_enabled.png)

- **Aktivizo serverin lokal TAK** — nis serverin mTLS vetëm për loopback në portën **8089** për lidhjet ATAK nga e njëjta pajisje. **Konvertuesi Mesh në CoT**, **Kanali TAK i rrjetit mesh**, **Eksporto** dhe **Rigjenero certifikatat** shfaqen vetëm ndërsa është i ndezur.
- **Gjendja** — nën ndërrues: *Off*, *Duke nisur serverin TAK*, *Duke dëgjuar në 127.0.0.1:8089 — duke pritur ATAK-un*, numri i lidhjeve të klientëve lokalë, *Serveri TAK nuk po punon*, ose *Nuk u nis dot serveri TAK. Fikeni dhe ndezeni për të provuar përsëri.* Nëse një klient refuzohet sepse certifikata e tij nuk i përket kësaj instalimi, nën gjendje shfaqet një paralajmërim; eksportoni përsëri paketën e të dhënave dhe importojeni në ATAK.
- **Konvertuesi Mesh në CoT** — i fikur si parazgjedhje. Me serverin që punon, ky sintetizon një kontakt CoT për çdo nyjë në bazën tuaj të të dhënave të nyjave, kështu që nyjat e zakonshme mesh shfaqen në hartën e ATAK-ut si kontakte. **Kjo është ajo që zëvendësoi dukshmërinë e nyjave të shtojcës së vjetër** — pa të, shfaqen vetëm nyjat me rol TAK. Kur nyja e lidhur ka firmware më të vjetër se 2.8.0 dhe ndërrimi është i ndezur, nën të shfaqet një njoftim që thotë se në ATAK kalojnë vetëm vendndodhjet dhe mesazhet e bisedës.
- **Kanali TAK i rrjetit mesh** — zgjedh në cilin kanal të rrjetit mesh dërgohet trafiku TAK dalës (parazgjedhja: kanali kryesor, indeksi 0). Trafiku TAK hyrës pranohet nga çdo kanal. Përputhet me cilësimin e njëjtë në iOS dhe në shtojcën e vjetër të ATAK-ut.
- **Eksporto paketën e të dhënave TAK** — krijon një paketë të dhënash `.zip` që ATAK mund ta importojë për t'u lidhur me këtë server. Ikona e ndarjes në shiritin e sipërm bën të njëjtën gjë. Certifikatat në paketë janë unike për këtë instalim.
- **Rigjenero certifikatat** — nxjerr një identitet të ri serveri dhe klienti pas konfirmimit. Çdo paketë që keni eksportuar më parë nuk punon më, prandaj eksportojeni përsëri dhe importojeni përsëri në ATAK.
## Rolet TAK

Nyjat e konfiguruara me role të lidhura me TAK sillen ndryshe nga klientët standardë:

| Roli | Përshkrimi |
|------|-------------|
| **TAK** | Për një nyjë të çiftuar me një pajisje ATAK. Fik shumë transmetime të rregullta, për t'i dhënë përparësi rrjedhës së paketave CoT. |
| **TAK Tracker** | Transmeton automatikisht TAK PLI, në intervalin e caktuar nga konfigurimi i pozicionit, dhe fik shumë transmetime të rregullta. E përshtatshme për fanarë pozicioni pa mbikëqyrje, si automjete dhe pajisje. |

> 💡 **Këshillë:** Përdorni **TAK Tracker** për pajisje që duhet vetëm të raportojnë pozicionin (p.sh. një nyjë e montuar në një automjet). Përdorni **TAK** për pajisje ku përdoruesit marrin pjesë aktive në operacionet TAK.

### Formati CoT (Cursor on Target)

Mesazhet TAK përdorin formatin XML Cursor on Target — një standard ushtarak për ndarjen e të dhënave të vetëdijes situative. MT_SW i konverton mesazhet e veta protobuf të brendshme në formatin CoT kur lidh me sistemet TAK, kështu që nuk nevojitet konvertim manual i formatit.

## Formati në tel (V1 / V2)

MT_SW mbështet dy formate TAK në tel, që zgjidhen automatikisht sipas firmware-it të nyjës së lidhur — pa konfigurim manual:

| Formati | Pajtueshmëria | Veçoritë |
|--------|--------------|----------|
| V1 (i vjetër) | Firmware 2.7.x dhe më i vjetër | Kodim i thjeshtë protobuf në portën 72. Mbështet vetëm ndarjen e pozicionit (PLI) dhe bisedën (GeoChat) — format, shenja, rrugë dhe ngjarje të tjera CoT të tipizuara lihen jashtë |
| V2 (aktual) | Firmware 2.8.0+ | Kodim i kompaktuar me zstd në portën 78. Shton format, shenja, rrugë, avionë, casevac, emergjencë dhe llojet e detyrave CoT mbi gjithçka që mbështet V1 |

Një nyjë ende përcjell paketat e vjetra V1 nga nyjat më të vjetra, edhe kur vetë punon me V2, kështu që rrjetet mesh me firmware të përzier vazhdojnë të punojnë.

## Përdorimi me ATAK

Pasi të jetë konfiguruar:
- nyjat mesh shfaqen si shenja në hartën ATAK, me etiketa thirrjesh
- Mesazhet e bisedës mund të kalojnë mes rrjeteve mesh dhe TAK
- Përditësimet e pozicionit rrjedhin në të dy drejtimet mes MT_SW dhe TAK
- Nyjat TAK Tracker transmetojnë PLI automatikisht — pozicionet e tyre shfaqen në hartat ATAK pa asnjë konfigurim në anën e ATAK
- Në Android, rrugët e marra nga rrjeti mesh ruhen gjithashtu si paketë të dhënash (`.zip`) në **Shkarkimet**; importojeni në ATAK për të shtuar rrugën. Rruga që dërguesi duhej ta shkurtonte ruhet me «(incomplete)» në emër, ndërsa rruga me një pikë jashtë koordinatave të vlefshme ose me më shumë se 64 pika nuk ruhet. Një përditësim i së njëjtës rrugë e mbishkruan skedarin e saj në vend që të shtojë një kopje. Pasi aplikacioni instalohet përsëri, përditësimi i parë i një rruge ruan një kopje me emër të ndryshuar, dhe përditësimet e mëvonshme e mbishkruajnë atë. Në Android 9 dhe më të vjetër skedari shkon në dosjen e vetë aplikacionit nën `Android/data` në vend të kësaj. Aplikacioni për kompjuter nuk ruan skedarë rrugësh

> ℹ️ **Shënim:** Integrimi TAK kërkon role specifike të nyjave. Nyjat standarde klient nuk marrin pjesë automatikisht në operacionet TAK — megjithëse me **Konvertuesin Mesh në CoT** të aktivizuar ato vazhdojnë të shfaqen në hartën e ATAK si kontakte.

## Zgjidhja e problemeve

| Problemi | Shkaku | Zgjidhja |
|---------|-------------|---------|
| Nyja nuk shfaqet në hartën ATAK | Cilësimi i gabuar i **Rolit të pajisjes**, ose Konvertuesi Mesh në CoT është i fikur | Vendosni **Rolin e pajisjes** të nyjës në TAK ose TAK Tracker. Që nyjat e zakonshme (jo me rol TAK) të shfaqen, aktivizoni gjithashtu **Konvertuesin Mesh në CoT** te **Cilësimet → Të avancuara → Serveri TAK** |
| Përditësimet e pozicionit janë të vjetruara | Fiksimi GPS u humb ose intervali është shumë i gjatë | Kontrolloni gjendjen e GPS-it; zvogëloni intervalin e transmetimit të pozicionit te Konfigurimi i pozicionit |
| ATAK shfaq "disconnected" | Serveri lokal TAK është i fikur, ose ATAK është drejtuar gjetkë | Kontrolloni që **Aktivizo serverin lokal TAK** të jetë i ndezur, dhe që ATAK të lidhet me `127.0.0.1:8089` — riimportoni paketën e eksportuar të të dhënave nëse nuk jeni të sigurt |
| Format, shenja ose rrugë që nuk kalojnë | Nyja dërguese është në V1 të vjetër (firmware 2.7.x ose më i vjetër) | Përditësoni firmware-in e nyjës dërguese në 2.8.0+ për formatin V2 në tel |
| Të dhënat CoT nuk rrjedhin | Mospërputhje kanali | Të gjitha nyjat TAK duhet të jenë në të njëjtin kanal me enkriptim të njëjtë |

## Konsiderata të sigurisë

> 🔒 **Privatësia:** Të dhënat TAK ndajnë pozicionin dhe informacionin e thirrjes suaj. Moduli TAK respekton të njëjtin enkriptim kanali
> si mesazhet e tjera mesh.
> Në mjedise delikate, përdorni një kanal me çelës jo të parazgjedhur.

## Tema të lidhura

- [Cilësimet — Modulet dhe administrimi](settings-module-admin) — konfigurimi i modulit TAK
- [Nyjat](nodes) — rolet TAK dhe TAK Tracker në listën e nyjave
- [Harta dhe pikat referuese](map-and-waypoints) — pozicionet e nyjave në hartë
