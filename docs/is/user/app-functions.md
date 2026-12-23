---
title: Aðgerðir forrits
parent: Notendahandbók
nav_order: 19
last_updated: 2026-10-21
description: Gerðu mesh-getu sýnilega kerfi Android og gervigreindaraðstoðarmönnum í tækinu, eins og Gemini, svo þeir geti keyrt mesh-verkferla án þess að opna forritið.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Aðgerðir forrits

Aðgerðir forrits gera getu MT_SW sýnilega kerfi Android og gervigreindaraðstoðarmönnum í tækinu (eins og Gemini) í gegnum API Android fyrir aðgerðir forrita. Þegar þær eru virkar geta aðstoðarmenn fundið og ræst mesh-verkferla fyrir þig — til dæmis að senda skilaboð eða athuga stöðu netsins þíns — án þess að þú opnir forritið. Aðgerðir forrits eru aðeins í boði í **Android-útgáfum fyrir Google**.

> ℹ️ **Athugasemd:** Þetta er aðskilið frá **Chirpy**-aðstoðarmanninum í forritinu. Aðgerðir forrits leyfa *kerfis*-gervigreindinni að starfa á netinu þínu; Chirpy er samtalsaðstoðarmaður inni í MT_SW-forritinu sjálfu.

## Virkja aðgerðir forrits

Stjórnaðu aðgerðum forrits úr **Stillingar → Kerfis-gervigreind**. Skjárinn hefur:

- **Aðalrofa** merktan **„Leyfa aðgang gervigreindar“**, með undirtitlinum *„Leyfa kerfis-gervigreindaraðstoðarmönnum (t.d. Gemini) að finna og nota mesh-aðgerðir“*. Þegar hann er slökktur eru engar aðgerðir sýndar kerfinu.
- **Sérrofa fyrir hverja aðgerð**, svo þú getur aðeins sýnt þá getu sem þú vilt.

> ⚠️ **Mikilvægt:** Aðgerðir forrits eru afhentar með kveikt á þeim. Í útgáfu fyrir Google eru aðalrofinn og hver einstök aðgerð, þar með talið **Senda skilaboð**, kveikt frá upphafi — þannig að aðstoðarmaður getur lesið mesh-gögnin þín og sent skilaboð á netið þitt þar til þú slekkur á **Leyfa aðgang gervigreindar**.

Aðgerðunum er skipt í hlutann **Skrifaaðgerðir** (aðgerðir sem breyta einhverju eða senda gögn á netið þitt) og hlutann **Lesaðgerðir** (aðgerðir sem skila aðeins upplýsingum).

![Skjár Aðgerða forrits með aðal- og aðgerðarrofum](../../assets/screenshots/app-functions_settings.png)

Skjámyndin hefur **Senda skilaboð** og **Sækja nýleg skilaboð** slökkt til að sýna stýringu fyrir hverja aðgerð; nýuppsetning sýnir alla rofa kveikta.

### Skrifaaðgerðir

| Aðgerð | Hvað hún gerir |
|----------|--------------|
| **Senda skilaboð** | Sendir textaskilaboð til tengiliðar (bein skilaboð) eða á rás. Hún hafnar texta yfir 228 bætum, og sendir mest fimm skilaboð á mínútu, svo haltu skilaboðum sem aðstoðarmaðurinn semur stuttum. |

### Lesaðgerðir

| Aðgerð | Það sem hún skilar |
|----------|-----------------|
| **Sækja stöðu nets** | Hvort þú ert tengd/ur við hnút, og hversu margir hnútar eru á netinu. |
| **Sækja hnútalista** | Listi yfir hnúta á netinu þínu. |
| **Sækja upplýsingar um rás** | Upplýsingar um rásirnar þínar. |
| **Sækja stöðu tækis** | Staða tengda hnútsins þíns. |
| **Sækja upplýsingar um hnút** | Ítarlegar upplýsingar um tiltekinn hnút. |
| **Sækja mælingar netsins** | Fjarmælingar og mælingar frá netinu þínu. |
| **Sækja nýleg skilaboð** | Nýleg skilaboð úr samtölunum þínum. |
| **Sækja yfirlit ólesinna** | Yfirlit yfir ólesin skilaboð. |

## Friðhelgi

> 🔒 **Friðhelgi:** Aðgerðin **Senda skilaboð** leyfir aðstoðarmanni að senda skilaboð á netið þitt fyrir þína hönd, og lesaðgerðirnar sýna honum gögn um hnúta, skilaboð og mælingar. Þar sem þær eru allar kveiktar frá upphafi er valið sem þú gerir hér það sem þú slekkur á, frekar en það sem þú kveikir á. Hver aðgerð hefur sinn rofa, og **Leyfa aðgang gervigreindar** slekkur á þeim öllum í einu.

## Tengd efni

- [Skilaboð og rásir](messages-and-channels) — senda skilaboð beint í forritinu
- [Hnútar](nodes) — hnútalistinn sem lesaðgerðirnar sækja úr
- [Mælingar hnúta](node-metrics) — fjarmælingarnar á bak við Sækja mælingar netsins
