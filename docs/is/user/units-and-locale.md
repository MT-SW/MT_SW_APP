---
title: Mælieiningar, mælingar og staðstillingar
parent: Notendahandbók
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Mælieiningar, mælingar og staðstillingar

MT_SW appið birtir hitastig, vegalengdir, hraða og tíma sjálfkrafa í þeim einingum sem tækið þitt er stillt á. Ef stillingar tækisins geta ekki lýst þeim einingum sem þú vilt, yfirskrifar stillingin **Mælieiningar** í appinu þær.

## Hvernig þetta virkar

Mesh-hnútar senda alltaf gögn í **metrakerfinu** (metrar, °C, m/s, hPa o.s.frv.). Þegar appið tekur á móti þessum gögnum breytir það þeim og birtir gildin í því einingakerfi sem staðstillingar tækisins tilgreina.

Á Android ráðast mælistillingarnar þínar af stillingum kerfisins fyrir **Tungumál og svæði**. Á skjáborði (JVM) notar appið sjálfgefna `Locale` JVM-umhverfisins.

Einingarnar fylgja **svæði** tækisins, ekki tungumáli skjásins. Einföld tungumál — til dæmis **English** í stillingu tungumáls appsins eða tungumáli hvers forrits í Android — halda því svæði sem tækið er stillt á. Val sem nefnir sitt eigið svæði, eins og **English (Canada)**, yfirskrifar það og kemur með einingar þess svæðis. Á Android 16+ yfirskrifar stillingin **Measurement system** fyrir allt kerfið svæðið fyrir vegalengdir, hraða og aðrar mælingar — en ekki fyrir hitastig, sem heldur áfram að fylgja svæðinu.

> 💡 **Ábending:** Sjálfgefið er ekkert sem þarf að stilla — breyttu mælistillingum kerfisins og hver skjár í MT_SW uppfærist sjálfkrafa. Ef tækið býður enga virka svæðis- eða mælistillingu (sumar útgáfur framleiðenda gera það ekki), stilltu í staðinn **Stillingar → Mælieiningar** í appinu.

## Skjár hnútsins sjálfs er aðskilinn

**Stillingar → Uppsetning tækis → Display → Display Units** stillir skjá hnútsins, ekki appið. Stillingin **12 Hour Clock** gerir það líka, og báðar gilda aðeins fyrir skjá hnútsins. Hitastig á þeim skjá hefur sína eigin stillingu, **Display Fahrenheit**, í Telemetry-einingu hnútsins. Sjá [Telemetry-einingin](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) á meshtastic.org.

Ef hnútalistinn þinn sýnir mílur en skjár hnútsins sýnir kílómetra, þá er það ástæðan: þessi tvö eru stillt á mismunandi stöðum. Breyting á stillingu hnútsins breytir aldrei því sem appið birtir. Sjá leiðbeiningarnar [Display Config](https://meshtastic.org/docs/configuration/radio/display) á meshtastic.org fyrir valkosti á hliðinni á tækinu.

## Hitastig

Hitastigsgildi frá umhverfisskynjurum berast sem **°C** og eru birt út frá hitaeiningarstillingu tækisins þíns.

![Umhverfismælingar með hitastigi](../../assets/screenshots/nodes_environment_metrics.png)

| Stilling þín | Þú sérð |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Þetta hefur áhrif á allar hitastigsbirtingar í appinu: umhverfis-telemetry hnúta, jarðvegshita, daggarmark og ása telemetry-línurita.

Hitastig fylgir **hitastigsstillingu** staðstillingar þinnar, óháð vegalengdarkerfinu. Staðstillingar sem blanda kerfum virka rétt — sími í Bretlandi sýnir mílur fyrir vegalengdir en **°C** fyrir hitastig. Á Android 14+ yfirskrifar stillingin **Temperature** undir svæðisstillingum (Stillingar → Kerfi → Tungumál → Svæðisstillingar) sjálfgildi staðstillingarinnar.

## Vegalengdir og hæð

Vegalengdir milli hnúta og GPS-hæðir berast sem **metrar** og eru sjálfkrafa kvarðaðar og breytt.

![Birting upplýsinga um vegalengd](../../assets/screenshots/nodes_distance_info.png)

| Stilling þín | Stutt vegalengd | Löng vegalengd | Hæð |
|---|---|---|---|
| Metric | 350 m | 2.5 km | 1,200 m |
| Imperial (US) | 1,148 ft | 1.6 mi | 3,937 ft |

Appið notar eðlilega kvörðun — stuttar vegalengdir haldast í metrum eða fetum, en lengri vegalengdir skipta sjálfkrafa yfir í kílómetra eða mílur.

### Hvar þetta birtist

- **Hnútalisti** — vegalengd og stefna að hverjum hnút
- **Upplýsingar um hnút** — hæð, vegalengd frá staðsetningu þinni
- **Kort** — vegalengdir vegpunkta, vegalengdir stökka í rakningu leiðar
- **Áttaviti** — vegalengd að völdum hnút

## Hraði

GPS-hraði yfir jörð birtist í þeirri hraðaeiningu sem staðstillingin þín kýs.

| Stilling þín | Þú sérð |
|---|---|
| Metric | 12 km/h |
| Imperial (US) | 7 mph |

## Vindur

Vindhraði, vindhviður og lognið berast frá skynjaranum sem **m/s** og eru breytt til birtingar — appið sýnir þá einingu sem veðurspár nota á þínu svæði, ekki hrá einingu skynjarans.

| Stilling þín | Þú sérð |
|---|---|
| Metric | 18.0 km/h |
| Imperial (US) | 11.2 mph |

Öll þrjú gildin eru sýnd í sömu einingu hvar sem þau birtast: umhverfishluti upplýsinga um hnút, skrá umhverfis-telemetry og línuritin.

## Þyngd

Mælingar frá tengdri vog berast í **kg** og eru breyttar til birtingar.

| Stilling þín | Þú sérð |
|---|---|
| Metric | 1.50 kg |
| Imperial (US) | 3.31 lb |

## Úrkoma

Úrkomumælingar (heildarsumma fyrir 1 klukkustund og 24 klukkustundir) berast sem **mm** og eru breyttar til birtingar.

| Stilling þín | Þú sérð |
|---|---|
| Metric | 12.0 mm |
| Imperial (US) | 0.47 in |

## Einingar sem breytast aldrei

Sumar einingar eru alþjóðlegir staðlar og eru birtar eins óháð staðstillingu:

| Mæling | Eining | Hvers vegna |
|---|---|---|
| Loftþrýstingur | hPa | Alþjóðlegur veðurfræðistaðall |
| Stefna / peiling | ° (gráður) | Almenn leiðsagnarregla |
| Geislun | µR/h | Staðlaða skammtaeiningin |
| GPS-hnit | aukastig gráðu | Almennur landfræðilegur staðall |
| Raki, rafhlaða, jarðvegsraki | % | Almennt |
| Gagnastærðir og flutningshraði | B, kB, MB, GB (aukastafakerfi: 1 MB er 1.000.000 bæti) | Passar við geymslutölur sem Android sýnir; talan sjálf fylgir sniði staðstillingarinnar |

## Dagsetning og tími

Allir tímastimplar í appinu — síðast heyrt, tími skilaboða, telemetry-skrár, ásar línurita — fylgja dagsetningar- og tímastillingum tækisins þíns.

| Stilling | Hvað hún stjórnar | Dæmi |
|---|---|---|
| **24-Hour Time** | Klukkusnið | 14:30 eða 2:30 PM |
| **Date Format** | Röð dagsetningar | 09/05/2026 eða 05/09/2026 |

Appið notar einnig **afstæðan tíma** þar sem það á við — til dæmis „fyrir 5 mín.“ eða „fyrir 2 klst.“ á hnútalistanum — sem er sjálfkrafa staðfært yfir á tungumál tækisins.

## Að breyta mælikerfinu

Sjálfgefið fylgir appið tækinu, og mælikerfið þitt (metrakerfi eða breskt/bandarískt) er tengt svæðisstillingunni:

1. Opnaðu **Stillingar Android → Kerfi → Tungumál og svæði**
2. Breyttu **Svæði** (Region)
3. Farðu aftur í MT_SW — gildin uppfærast strax

Á Android 16+ yfirskrifar stillingin **Measurement system** fyrir allt kerfið svæðið fyrir vegalengdir, hraða og aðrar mælingar — en ekki fyrir hitastig. Hitastig er ákvarðað sérstaklega, og á Android 14+ yfirskrifar þú það á eigin spýtur undir **Svæðisstillingar → Temperature**.

Ekki er hvert enskt svæði alveg metrískt. **English (United Kingdom)** notar mílur og fet fyrir vegalengdir, þannig að hnútalistinn sýnir mílur og hæð í fetum. Fyrir metrískar vegalengdir skaltu stilla **Mælieiningar** í appinu á Metric (sjá [Yfirskrift eininga í appinu](#overriding-the-units-in-the-app)), eða velja svæði sem er alveg metrískt, svo sem English (Canada), English (Ireland) eða English (New Zealand).

Sumir símar bjóða alls ekki valmyndina **Svæðisstillingar** og sýna aðeins English (United States). Á þeim tækjum skaltu nota stillingu **Mælieiningar** í appinu (sjá [Yfirskrift eininga í appinu](#overriding-the-units-in-the-app)).

### Yfirskrift eininga í appinu

Ekki getur hvert tæki lýst hverri stillingu — sumar útgáfur framleiðenda eru alls ekki með svæðisstillingar, sumar bjóða aðeins eitt enskt afbrigði, og svæði í Bretlandi nota breskt mílukerfi fyrir vegalengdir jafnvel þótt þú viljir frekar lesa hæð í metrum. Í þeim tilvikum hefur appið sinn eigin rofa:

1. Í MT_SW, opnaðu **Stillingar → Mælieiningar**
2. Veldu **Sjálfgefið kerfi**, **Metric** eða **Imperial**
3. Hver skjár uppfærist strax — engin endurræsing þarf

**Sjálfgefið kerfi** fylgir svæðis- og mælistillingum símans eða tölvunnar. Þegar þú þvingar **Metric** eða **Imperial** gildir það um allt, líka hitastig (metrakerfi → °C, breska/bandaríska → °F), jafnvel þar sem svæðisstillingar kerfisins segja annað. Stillingin er til bæði á Android og skjáborði.

## Tengd efni

- [Mælikvarðar hnúta](node-metrics) — hvar hitastig, vegalengdir og gildi skynjara birtast
- [Telemetry og skynjarar](telemetry-and-sensors) — skynjararnir sem framleiða þessar mælingar
- [Mæling og snið](../developer/measurement) — handbók forritara um sniðtólin
- [Stillingar — Tæki og notandi](settings-radio-user) — Display-uppsetningin sem stillir einingar á skjá hnútsins
- [Display Config](https://meshtastic.org/docs/configuration/radio/display) — einingar, klukka og stillingar áttavita fyrir skjá hnútsins, á meshtastic.org
