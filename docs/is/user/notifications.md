---
title: Tilkynningar
parent: Notendahandbók
nav_order: 18
last_updated: 2026-12-22
description: Til hvers hver MT_SW-tilkynning er, hvernig þú þaggar eina tegund án hinna, og hvað þú getur gert úr skilaboðatilkynningu eða úr úri.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Tilkynningar

MT_SW sendir tilkynningu þegar eitthvað á netinu þarfnast þín meðan forritið er utan sjónsviðs: skilaboð, nýr hnútur, lág rafhlaða eða tilkynning frá hnútnum þínum. Hver tegund er sinn eigin Android-tilkynningarflokkur, svo þú getur þaggað eina og haldið hinum.

## Tilkynningaflokkar

Til að sjá flokkana, ýttu á **Tilkynningar forritsins** í hlutanum **Upplýsingar** í **Stillingum**. Það opnar tilkynningastillingar Android fyrir MT_SW, þar sem flokkarnir eru í þremur hópum.

Á iPhone/iPad heitir þessi lína **Tilkynningar (í stillingum iPhone)** og opnar síðu forritsins í Stillingum iPhone. Þar eru kerfisstillingar tilkynninga (hljóð, borðar, merki, lásskjár) og rofarnir fyrir hvaða atburðir sýna tilkynningu: bein skilaboð, nýir hnútar, lág rafhlaða, viðbrögð, leiðarpunktar og hljóð meðan forritið er opið. Breyting í stillingum iPhone virkar strax, og breytingar sem forritið gerir sjálft (til dæmis sjálfvirk slökkving á tilkynningum um nýja hnúta á viðburði) birtast þar.

| Hópur | Flokkur | Sent fyrir | Að ýta á hann opnar |
|---|---|---|---|
| Skilaboð | Tilkynningar um bein skilaboð | Skilaboð send beint til þín | Samtalið |
| Skilaboð | Tilkynningar um útsend skilaboð | Skilaboð á einni af rásunum þínum | Rásina |
| Skilaboð | Tilkynningar um viðbrögð | Emoji-viðbrögð við skilaboði í einu samtala þinna | Samtalið |
| Skilaboð | Tilkynningar um leiðarpunkta | Leiðarpunktur sem deilt er á netinu, eða yfirferð um landgirðingu | Leiðarpunktinn á kortinu |
| Skilaboð | Viðvörunartilkynningar | Mikilvæg viðvörun frá hnúti | Samtalið |
| Net | Tilkynningar um nýja hnúta | Hnútur heyrður í fyrsta sinn | Upplýsingar hnútsins, eða hnútalistinn þegar nokkrir eru nýir |
| Net | Vaktari hnúta | Hnútur þegir lengur en stillt er fyrir hann í vaktaranum | Upplýsingar hnútsins |
| Net | Boð um mesh-net | Boð um að ganga í mesh-net í nágrenninu | Staðbundna uppgötvun á mesh-netum |
| Net | Tilkynningar um lága rafhlöðu (uppáhaldshnútar) | Rafhlaða uppáhaldshnúts er að klárast | Upplýsingar hnútsins |
| Tæki | Þjónustutilkynningar | Tengingin við hnútinn þinn meðan forritið keyrir í bakgrunni | Forritið |
| Tæki | Tilkynningar um lága rafhlöðu | Rafhlaða hnútsins þíns er að klárast | Upplýsingar hnútsins |
| Tæki | Tilkynningar tækis | Tilkynningar frá hnútnum þínum, svo sem beiðnir um staðfestingu lykla og öryggisviðvaranir | Forritið |
| Tæki | Uppfærslu- og tengitilkynningar | Fastbúnaðaruppfærsla fyrir hnútinn þinn, eða vandamál við endurtengingu | Uppfærsla fastbúnaðar, eða Tengingar |

Sjálfgefið birtast bein skilaboð, viðvaranir og tilkynningar frá hnútnum þínum á skjánum, boð um mesh-net og þjónustutilkynningin koma án hljóðs, og það sem eftir er gefur frá sér hljóð. Android geymir það sem þú breytir á flokki, og forritið getur ekki breytt því til baka.

Viðvörunartilkynningar spila hljóð viðvörunar. Til að þær komist líka í gegnum Ónáðið ekki, opnaðu flokkinn og leyfðu honum að ganga framar Ónáðið ekki, en það er skrefið sem [Byrjun](onboarding#critical-alerts-permission) býður við uppsetningu.

Nýir hnútar deila einni tilkynningu, sem telur þá og sýnir þá fimm nýjustu. Hún gefur hljóðmerki í mesta lagi einu sinni á 15 mínútna fresti og uppfærist án hljóðs þar á milli.

Þjónustutilkynningin er áfram í tilkynningaskugganum meðan MT_SW er tengt í bakgrunni. Hún sýnir tengistöðuna, og sýnir líka framvindu meðan fastbúnaðaruppfærsla eða forskönnun stillinga er í gangi. Á Android 16 og nýrra má gera hana að [aðlagandi tilkynningu](connections#adaptive-notifications) sem sýnir netið þitt eða einn hnút á stöðustikunni.

Í sjónvarpi aftengist forritið hnútnum þínum þegar þú ferð úr því, þegar fastbúnaðaruppfærslu eða forskönnun stillinga er lokið, og tengist aftur þegar þú opnar það.

> ℹ️ **Athugasemd:** Skjáforritið hefur engan tilkynningaflokka. Það kveikir og slekkur á tilkynningum í eigin stillingum í staðinn, sem lýst er í [Tilkynningastillingum](desktop#notification-preferences).

## Hvenær skilaboð senda þér tilkynningu

Ein tilkynning safnar nýlegum skilaboðum hvers samtals. Hvort nýtt skilaboð bætist við hana fer eftir því hvar þú ert:

- **Lesandi það samtal:** ekkert er sent, því skilaboðin eru þegar á skjánum.
- **Í forritinu, á öðrum skjá:** tilkynningin uppfærist án hljóðs.
- **Hvar sem er annars staðar:** tilkynningin uppfærist og lætur vita af sér eins og flokkurinn er stilltur.

Að þagga samtal eða rás stöðvar tilkynningar þess, nema skilaboð sem nefna þig. Að þagga hnút stöðvar tilkynningar hans jafnvel þegar hann nefnir þig. Hvernig þú þaggar er í [Skilaboð og rásir](messages-and-channels). Mikilvæg viðvörun lætur þig samt vita meðan þú lest samtalið hennar, og aðeins þöggun þaggar hana. Rás sem er þögguð á tækinu er líka þögguð í símanum, nema mikilvæg viðvörun eða skilaboð sem nefna þig.

## Aðgerðir úr tilkynningu

Skilaboðatilkynning hefur þrjár aðgerðir:

- **Svara** sendir skilaboð í það samtal án þess að opna forritið. Tilkynningin uppfærist þá til að sýna svarið þitt.
- **Merkja sem lesið** hreinsar ólesna fjölda samtalsins og fjarlægir tilkynninguna.
- **👍** bregst við nýjasta skilaboðinu með þumli upp.

Á Android 11 og nýrra getur skilaboðatilkynning líka opnast sem fljótandi kúla, sem lýst er í [Samtalskúlum](messages-and-channels#conversation-bubbles).

## Á úri

Úr með Wear OS sem er parað við símann þinn sýnir allar MT_SW-tilkynningar nema þjónustutilkynninguna, sem Android geymir í símanum því hún fer aldrei. Skilaboðatilkynning heldur aðgerðum sínum á úrinu, og **Svara** þar getur boðið tillögur að svörum. Stillingar úrsins sjálfs ráða því hvort MT_SW birtist á því yfirleitt.

## Prófunartilkynningar

Í Stillingum (tölvu og síma) eru þrír prófunarhnappar: „Prófunarviðvörun (SOS)“, „Prófunartilkynning frá tækinu“ og „Prófunartilkynning um nýjan hnút“. Þeir sýna strax hvernig þessar tilkynningar líta út og hvort þær berast yfirleitt, án þess að bíða eftir raunverulegum atburði. Tegund sem er slökkt á í stillingunum berst ekki sem prófun heldur. Prófun vaktarans fyrir hnúta er í upplýsingum hnútsins.

## Tengd efni

- [Skilaboð og rásir](messages-and-channels) — þöggun samtala og hnúta, kúlur og stöður skilaboða
- [Byrjun](onboarding) — skref tilkynninga og mikilvægra viðvarana við uppsetningu
- [Uppfærslur fastbúnaðar](firmware) — skjárinn sem tilkynning um uppfærslu opnar
- [Staðbundin uppgötvun á mesh-netum](discovery) — það sem boð um mesh-net býður
