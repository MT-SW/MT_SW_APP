---
title: Ühikud, mõõtmine ja lokaat
parent: Kasutusjuhend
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

# Ühikud, mõõtmine ja lokaat

MT_SW rakendus kuvab temperatuure, vahemaid, kiiruseid ja aegu automaatselt selles ühikusüsteemis, mida sinu seade kasutab. Kui seadme seaded ei suuda väljendada soovitud ühikuid, alistab rakenduse sisene seade **Ühikud** need.

## Kuidas see toimib

Kärgvõrgu sõlmed edastavad andmeid alati **meetrilistes ühikutes** (meetrid, °C, m/s, hPa jne). Kui rakendus need andmed saab, teisendab ja kuvab ta väärtused selles ühikusüsteemis, mille määrab sinu seadme lokaat.

Androidis määravad sinu mõõtmiseelistused süsteemi seaded **Keel ja piirkond**. Töölaual (JVM) kasutab rakendus JVM-i vaikimisi `Locale`'it.

Ühikud järgivad sinu seadme **piirkonda**, mitte kuvamiskeelt. Lihtsad keeled — näiteks **inglise** rakenduse enda keelevalikus või Androidi rakendusepõhises keeles — jätavad alles seadme piirkonna. Valik, mis nimetab oma piirkonna, näiteks **inglise (Kanada)**, alistab selle ja toob kaasa selle piirkonna ühikud. Androidis 16+ alistab kogu süsteemi seade **Mõõtühikute süsteem** piirkonna vahemaa, kiiruse ja muude mõõtmiste puhul — aga mitte temperatuuri puhul, mis järgib jätkuvalt piirkonda.

> 💡 **Nipp:** Vaikimisi pole midagi seadistada — muuda süsteemi mõõtmiseelistusi ja iga MT_SW ekraan uueneb automaatselt. Kui sinu seade ei paku toimivat piirkonna ega mõõtmise seadet (mõned tootjate versioonid ei paku), sea selle asemel rakenduses **Seaded → Ühikud**.

## Sõlme enda ekraan on eraldi

**Seaded → Seadme seadistus → Ekraan → Ekraani ühikud** seadistab sõlme ekraani, mitte rakendust. Sama kehtib seadele **12-tunnine kell**; mõlemad mõjutavad ainult sõlme ekraani. Sellel ekraanil on temperatuuril oma seade **Kuva Fahrenheit**, mis asub sõlme telemeetria moodulis. Vaata [telemeetria mooduli viidet](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) meshtastic.org-il.

Kui sinu sõlmede loend näitab miile, aga sõlme ekraan kilomeetreid, on põhjus see: need kaks on seadistatud eri kohtades. Sõlme seadistuse muutmine ei muuda kunagi seda, mida rakendus kuvab. Seadme poolsete valikute kohta vaata meshtastic.org-i juhendit [Ekraani seadistus](https://meshtastic.org/docs/configuration/radio/display).

## Temperatuur

Keskkonnaandurite temperatuuriväärtused edastatakse **°C** ja kuvatakse sinu seadme temperatuuriühiku eelistuse järgi.

![Keskkonnanäitajad temperatuuriga](../../assets/screenshots/nodes_environment_metrics.png)

| Sinu seade | Sa näed |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

See mõjutab kõiki temperatuuri kuvasid rakenduses: sõlme keskkonnatelemeetriat, pinnase temperatuuri, kastepunkti ja telemeetriagraafikute telgi.

Temperatuur järgib sinu lokaadi **temperatuurieelistust**, sõltumata vahemaasüsteemist. Segasüsteemidega lokaadid töötavad korrektselt — Suurbritannia telefon näitab vahemaa jaoks miile, aga temperatuuri jaoks **°C**. Androidis 14+ alistab piirkondlik eelistus **Temperatuur** (Seaded → Süsteem → Keeled → Piirkondlikud eelistused) lokaadi vaikeväärtuse.

## Vahemaa ja kõrgus

Sõlmede vahelised kaugused ja GPS-i kõrgused edastatakse **meetrites** ning need skaleeritakse ja teisendatakse automaatselt.

![Vahemaa teave](../../assets/screenshots/nodes_distance_info.png)

| Sinu seade | Lühike vahemaa | Pikk vahemaa | Kõrgus |
|---|---|---|---|
| Meetriline | 350 m | 2,5 km | 1200 m |
| Inglise (USA) | 1148 ft | 1,6 mi | 3937 ft |

Rakendus kasutab loomulikku skaleerimist — lühikesed vahemaad jäävad meetriteks või jalgadeks, pikemad vahetuvad automaatselt kilomeetriteks või miilideks.

### Kus need ilmuvad

- **Sõlmede loend** — vahemaa ja suund igani sõlmeni
- **Sõlme üksikasjad** — kõrgus, kaugus sinu asukohast
- **Kaart** — teekonnapunktide vahemaad, marsruudi jälgimise hüpete vahemaad
- **Kompass** — kaugus valitud sõlmeni

## Kiirus

GPS-i maapinnakiirus kuvatakse sinu lokaadi eelistatud kiiruseühikus.

| Sinu seade | Sa näed |
|---|---|
| Meetriline | 12 km/h |
| Inglise (USA) | 7 mph |

## Tuul

Tuule kiirus, puhang ja vaikus edastatakse andurilt **m/s** ning teisendatakse kuvamiseks — rakendus näitab ühikut, mida sinu piirkonna ilmaprognoosid kasutavad, mitte anduri algset ühikut.

| Sinu seade | Sa näed |
|---|---|
| Meetriline | 18,0 km/h |
| Inglise (USA) | 11,2 mph |

Kõik kolm on samas ühikus, kus iganes need ilmuvad: sõlme üksikasjade keskkonnaosas, keskkonnatelemeetria logis ja graafikutel.

## Kaal

Ühendatud kaalu näidud edastatakse **kg** ja teisendatakse kuvamiseks.

| Sinu seade | Sa näed |
|---|---|
| Meetriline | 1,50 kg |
| Inglise (USA) | 3,31 lb |

## Sademed

Sademete mõõtmised (1-tunni ja 24-tunni summad) edastatakse **mm** ja teisendatakse kuvamiseks.

| Sinu seade | Sa näed |
|---|---|
| Meetriline | 12,0 mm |
| Inglise (USA) | 0,47 in |

## Ühikud, mis ei muutu

Mõned ühikud on rahvusvahelised standardid ja neid kuvatakse sama viisiga sõltumata sinu lokaadist:

| Mõõtmine | Ühik | Miks |
|---|---|---|
| Õhurõhk | hPa | Rahvusvaheline meteoroloogiline standard |
| Suund / peilimine | ° (kraadid) | Universaalne navigatsioonikonventsioon |
| Kiirgus | µR/h | Standardne dosimeetria ühik |
| GPS-koordinaadid | kümnendkraadid | Universaalne geograafiline standard |
| Niiskus, aku, pinnase niiskus | % | Universaalne |
| Andmemahud ja siirdekiirused | B, kB, MB, GB (kümnendsüsteemis: 1 MB on 1 000 000 baiti) | Vastab Androidi näidatud mäluhulkadele; arv ise järgib sinu lokaadi vormindust |

## Kuupäev ja kellaaeg

Kõik ajatemplid kogu rakenduses — viimati kuuldud, sõnumite ajad, telemeetria logid, graafikute teljed — järgivad sinu seadme kuupäeva- ja kellaaja eelistusi.

| Seade | Mida see juhib | Näide |
|---|---|---|
| **24-tunnine kell** | Kellaaja vorming | 14:30 vs 2:30 PM |
| **Kuupäeva vorming** | Kuupäeva järjekord | 09.05.2026 vs 05.09.2026 |

Rakendus kasutab ka **suhtelist aega**, kui see on mõistlik — näiteks „5 min tagasi" või „2 tundi tagasi" sõlmede loendis — ning see lokaliseeritakse automaatselt sinu seadme keelde.

## Mõõtühikute süsteemi muutmine

Vaikimisi järgib rakendus sinu seadet ja mõõtühikute süsteem (meetriline või inglise) on seotud sinu piirkonna seadega:

1. Ava **Androidi seaded → Süsteem → Keel ja piirkond**
2. Muuda oma **Piirkonda**
3. Mine tagasi MT_SW-sse — väärtused uuenevad kohe

Androidis 16+ alistab kogu süsteemi seade **Mõõtühikute süsteem** piirkonna vahemaa, kiiruse ja muude mõõtmiste puhul — aga mitte temperatuuri puhul. Temperatuur lahendatakse eraldi ja Androidis 14+ alistad selle ise jaotises **Piirkondlikud eelistused → Temperatuur**.

Mitte iga inglise piirkond pole täielikult meetriline. **Inglise (Suurbritannia)** kasutab vahemaa jaoks miile ja jalgu, seega sõlmede loend näitab miile ja kõrgust jalgades. Meetrilise vahemaa jaoks sea rakenduse seade **Ühikud** väärtusele Meetriline (vt [Ühikute alistamine rakenduses](#overriding-the-units-in-the-app)) või vali täielikult meetriline piirkond, näiteks inglise (Kanada), inglise (Iirimaa) või inglise (Uus-Meremaa).

Mõned telefonid ei paku menüüd **Piirkondlikud eelistused** üldse ning loetlevad ainult inglise (USA). Neil seadmetel kasuta rakenduse seadet **Ühikud** (vt [Ühikute alistamine rakenduses](#overriding-the-units-in-the-app)).

### Ühikute alistamine rakenduses

Mitte iga seade ei suuda väljendada iga eelistust — mõned tootjate versioonid ei sisalda piirkondlikke eelistusi üldse, mõned pakuvad ainult ühte inglise keele varianti ning Suurbritannia piirkonnad on vahemaa jaoks inglise ühikutes isegi siis, kui eelistaksid kõrgust meetrites lugeda. Nende juhtumite jaoks on rakendusel oma lüliti:

1. MT_SW-s ava **Seaded → Ühikud**
2. Vali **Süsteemi vaikimisi**, **Meetriline** või **Inglise**
3. Iga ekraan uueneb kohe — taaskäivitust pole vaja

**Süsteemi vaikimisi** järgib sinu telefoni või arvuti piirkonna ja mõõtmise seadeid. Kui sunnid **Meetrilise** või **Inglise** ühikud, kehtivad need kõigele, sealhulgas temperatuurile (meetriline → °C, inglise → °F), isegi siis, kui süsteemi enda piirkondlikud eelistused ütlevad teisiti. Seade on olemas nii Androidis kui töölaual.

## Seotud teemad

- [Sõlme mõõdikud](node-metrics) — kus temperatuur, vahemaa ja andurite näidud kuvatakse
- [Telemeetria ja andurid](telemetry-and-sensors) — andurid, mis neid mõõtmisi annavad
- [Mõõtmine ja vormindus](../developer/measurement) — arendaja viide vormindamise abivahenditele
- [Seaded — Seade ja kasutaja](settings-radio-user) — Ekraani seadistus, mis määrab ühikud sõlme enda ekraanil
- [Ekraani seadistus](https://meshtastic.org/docs/configuration/radio/display) — ühikute, kella ja kompassi seaded sõlme enda ekraanil meshtastic.org-il
