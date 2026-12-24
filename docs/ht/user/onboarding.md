---
title: Kòmanse
parent: Gid Itilizatè
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Kòmanse

Paj sa a kouvri pwosesis premye lansman aplikasyon Android MT_SW la, sa chak pèmisyon ye pou, ak ki jan pou retounen jwenn yo pita.

## Premye lansman

Lè ou louvri aplikasyon an pou premye fwa, aplikasyon an gide ou nan yon pwosesis entwodiksyon ki konfigire pèmisyon ak paramèt esansyèl yo. Fè chak etap nan lòd oswa sote l — pa gen anyen isit la ki yon òf yon sèl fwa. Chak pèmisyon ka revize epi bay pita nan seksyon **Pèmisyon** nan **Paramèt** andedan aplikasyon an.

### Ekran akeyi

Ekran akeyi a prezante MT_SW ak twa liy fonksyon:

| | |
|---|---|
| **Rete konekte nenpòt kote** | Kominike san siyal telefòn ak zanmi ou ak kominote ou a. |
| **Kreye pwòp rezo ou** | Fasilman mete an plas rezo mesh prive pou kominikasyon an sekirite ak fyab nan zòn lwen. |
| **Swiv ak pataje kote** | Pataje kote ou an tan reyèl epi kenbe gwoup ou an òdonnen ak fonksyon GPS entegre yo. |

Tape **Kòmanse** pou kontinye nan pwosesis konfigirasyon an.

![Ekran akeyi](../../assets/screenshots/onboarding_welcome.png)

## Pèmisyon

Aplikasyon an mande plizyè pèmisyon pandan konfigirasyon an. Chak youn sèvi yon objektif espesifik, epi gen kèk ki nesesè pou fonksyon debaz yo.

### Pèmisyon Bluetooth

Bluetooth se metòd koneksyon prensipal ant telefòn ou ak yon node mesh. Ekran **Bluetooth** montre ki sa pèmisyon an ba ou:
- **Dekouvèt** — jwenn ak idantifye aparèy MT_SW ki toupre ou.
- **Konfigirasyon** — jere paramèt aparèy ou ak kanal yo san fil.

Sou Android 12 ak pi resan, Android mande yon sèl fwa, pou **Aparèy toupre**, epi sèl sa a kouvri tou de eskanè ak koneksyon. San li, ou pral bezwen itilize koneksyon USB oswa TCP. Sou materyèl ki pa gen Bluetooth LE, konfigirasyon an sote ekran sa a.

### Pèmisyon Kote

> ℹ️ **Nòt:** Kote pa obligatwa pou Bluetooth sou Android 12 ak pi resan. **Android 11 ak pi ansyen** montre yon sèl etap kote, sou ekran Bluetooth lan, olye de de — vèsyon sa yo trete yon eskanè Bluetooth kòm yon kapasite kote, kidonk aplikasyon an mande Kote olye "Aparèy toupre". Mande de fwa ta pouse ou jouk nan pwen kote Android sispann ofri dyalòg la nèt (yon dezyèm refi sou Android 11; kazye "Pa mande ankò" sou Android 10 ak pi ansyen). Sou **Android 12 ak pi resan** de yo separe: "Aparèy toupre" deklare `neverForLocation`, epi refize Kote pa anpeche ou jwenn oswa konekte ak yon node.

MT_SW itilize tou kote ou pou:
- Montre pozisyon ou sou kat mesh la
- Kalkile distans ak lòt node yo
- Pataje kowòdone GPS ou ak lòt manm mesh la (si sa aktive)

Sou Android 12 ak pi resan, chwazi **Egzak** pou pataje pozisyon ou ak mesh la: yon pèmisyon apwoksimatif toujou montre ou sou kat la, men pataje pozisyon mande kote egzak.

Bay **"Pandan w ap itilize aplikasyon an"**. Aplikasyon an pa mande kote nan background — `ACCESS_BACKGROUND_LOCATION` pa nan manifest li — kidonk Android pa pral ofri yon opsyon "Toujou", epi mizajou pozisyon yo fèt pandan aplikasyon an nan premye plan oswa ap kouri sèvis premye plan li.

Si ou refize, rès aplikasyon an kontinye mache: sou Android 12 ak pi resan, Bluetooth pa afekte, epi se sèlman pozisyon sou kat la ak pataj pozisyon ki dezaktive. Sou Android 11 ak pi ansyen, eskanè Bluetooth a kanpe tou, paske se pèmisyon sa Android kondisyone li ak li — epi **Sèvis Kote** sistèm nan dwe limen tou pou yon eskanè retounen anyen.

### Pèmisyon Notifikasyon

Notifikasyon avèti ou pou:
- Mesaj ki rive nan kanal ak mesaj dirèk
- Nouvo node ki rantre nan mesh la
- Batri ba sou yon node lwen

Ou ka fin ajiste preferans notifikasyon yo pita nan paramèt sistèm Android yo — aplikasyon an kreye yon kanal notifikasyon separe pou chak kategori (plis kèk kanal entèn, tankou sèvis background lan), kidonk ou ka aktive oswa silans yo youn pa youn.

### Alèt Kritik Pèmisyon

Alèt kritik yo se notifikasyon gwo priyorite ki pase Pa Deranje — pou alèt ijans mesh ak mesaj ijan.

Etap sa a pa yon mande pèmisyon pandan aplikasyon an ap mache. Pa gen dyalòg akòde/refize: bouton an louvri paj paramèt sistèm Android pou kanal **Notifikasyon alèt** aplikasyon an, kote ou mete konpòtman pase a tèt ou. Tape **Konfigire Alèt Kritik** pou louvri paj sa a, oswa **Sote** pou kontinye — ou ka rive nan menm paj la pita nan paramèt notifikasyon Android pou MT_SW. Etap sa a parèt sèlman si ou te akòde notifikasyon sou ekran anvan an — si ou sote yo oswa refize yo, konfigirasyon an fini la.

### Revize pèmisyon yo pita

Seksyon **Pèmisyon** nan **Paramèt** rezime kote chak pèmisyon pandan an ye. Sou Android 12 ak pi resan li lis senk: **Pèmisyon aparèy toupre** (Bluetooth), **Pèmisyon kote**, **Notifikasyon aplikasyon yo**, **Pèmisyon kamera** (eskane kòd QR kanal, kontak ak kòd konèksyon) ak **Pèmisyon rezo lokal** (jwenn ak rive nan node sou rezo Wi-Fi ou an). Sou materyèl ki pa gen Bluetooth LE, liy **Pèmisyon aparèy toupre** a kite deyò. Sou Android 11 ak pi ansyen yon sèl liy **Pèmisyon kote** kouvri Bluetooth ak kote, kidonk gen kat. De dènye yo pa janm mande pandan konfigirasyon an, sèlman lè yon fonksyon bezwen yo pou premye fwa.

Seksyon an li *Tout otorize* lè tout pèmisyon yo akòde, *Pa gen anyen ki bezwen atansyon ou* lè gen kèk ki pa janm mande, epi li site yon kantite lè yon moun refize — nan ka sa a li louvri tèt li. Tape liy lan pou louvri oswa fèmen l nenpòt ki lè:

| Eta | Sa tape liy lan fè |
|---|---|
| **Otorize** | Louvri paj sistèm nan, pou ou revize oswa retire l |
| **Pa mande ankò** | Mande l |
| **Refize — chwazi pou otorize** | Eksplike pou sa pèmisyon an sèvi, epi mande ankò si ou dakò |
| **Bloke — chwazi pou louvri paramèt sistèm** | Android pa montre dyalòg li ankò, kidonk sa louvri paj kote ou ka mete l sou la ankò |
| **Pa nesesè sou vèsyon Android sa a** | Pa gen anyen — pèmisyon an pa egziste sou aparèy ou a |
| **Apwoksimatif sèlman** | Parèt sou liy kote a lè pataj pozisyon limen epi Android bay sèlman kote apwoksimatif. Pataj mande kote egzak |

Sa gen plis enpòtans pou notifikasyon yo. Si ou refize yo pandan konfigirasyon an, liy sa a se chemen pou retounen: Android sispann montre dyalòg la lè ou fin refize fèm (yon dezyèm refi), e nan moman sa a liy sa a chanje pou **Bloke** epi voye ou nan paj paramèt sistèm nan. Mande notifikasyon an egziste sèlman sou Android 13 ak pi resan — sou vèsyon ki pi ansyen yo, notifikasyon aktive pa defo epi yo jere nan paramèt pwòp Android yo.

## Apre konfigirasyon an

Apre ou akòde pèmisyon yo, aplikasyon an louvri antèfas prensipal la. Premye aksyon ou ta dwe konekte ak yon node mesh — gade [Koneksyon yo](connections) pou detay enstriksyon yo. Yon node ki poko gen rejyon LoRa louvri yon konfigirasyon ki gide premye fwa ou konekte li — gade [Apre premye koneksyon ou an](connections#apre-premye-koneksyon-ou).

> 💡 **Konsèy:** Si ou sote nenpòt pèmisyon pandan konfigirasyon an, louvri seksyon **Pèmisyon** nan **Paramèt** andedan aplikasyon an. Chak pèmisyon lè l ap mache lis la ak eta aktyèl li ak yon chemen pou retounen l — notifikasyon yo tou, ke sistèm nan pa pral mande ankò poukont li.

Fonksyon yo mande tou nan kontèks. Sou tab **Konekte**, yon kat anlè lis aparèy la eksplike ki sa pèmisyon Bluetooth lan ye pou epi ofri **Bay pèmisyon**; yon fwa Android sispann mande, bouton sa a vin **Louvri paramèt**.

## Sou Google TV

> Pou kounye a nou pa pibliye vèsyon televizyon an.

Aplikasyon an enstale sou Google TV epi li mache ak telekòmann sèlman. Konfigirasyon an fini apre etap Bluetooth lan. Foka a parèt kòm yon sèk, epi lis node yo ak kontak yo louvri sou premye liy yo; **Retounen** depi kontni yon ekran ale nan tab aktif la, epi yon dezyèm **Retounen** ale lakay. Sou kat la, **Chwazi** kòmanse deplase ak D-pad la, **Chwazi** ankò zoom ann avan, kenbe l zoom deyò, epi **Retounen** kite. Nan **Kanal yo**, chak kanal gen **Moute**, **Desann** ak **Efase** kote li.

Ou nouvo nan rezo mesh? [Gid kòmansman an](https://meshtastic.org/docs/getting-started) sou meshtastic.org kouvri chwa materyèl, konfigirasyon inisyal node a, ak premye konfigirasyon mesh ou a.

## Sijè ki gen rapò

- [Koneksyon yo](connections) — kouple premye node ou a
- [Mesaj & Kanal](messages-and-channels) — voye premye mesaj ou a
- [Node yo](nodes) — wè ki lòt moun ki sou mesh ou a
- [Kat & Wèpwen](map-and-waypoints) — wè pozisyon node yo
- [Paramèt — Aparèy & Itilizatè](settings-radio-user) — konfigire node ou ak pwofil itilizatè ou a
