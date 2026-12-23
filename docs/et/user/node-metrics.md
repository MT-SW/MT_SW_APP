---
title: Sõlme mõõdikud
parent: Kasutusjuhend
nav_order: 5
last_updated: 2026-11-20
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Sõlme mõõdikud

Sõlme üksikasjade ekraan annab sinu kärgvõrgu iga sõlme kohta põhjaliku telemeetria ja mõõdikud.

## Mõõdikute vaatamine

1. Ava **Sõlmed**.
2. Puuduta sõlme, mida soovid vaadata.
3. Kerige jaotisse **Telemeetria** ja leia soovitud kategooria — **Signaali kvaliteet**, **Seadme mõõdikud**, **Keskkonnamõõdikud**, **Õhukvaliteedi mõõdikud**, **Toitemõõdikud**, **Asukoht** ja ülejäänud.
4. Puuduta rea värskendusnuppu, et paluda sõlmelt uus näit. Selle kõrval olev graafikunupp avab selle kategooria ajaloo ja ilmub siis, kui sõlm on seda tüüpi telemeetriat edastanud.

![Sõlme üksikasjad — kohalik seade](../../assets/screenshots/nodes_detail_local.png)

Rida **Asukoht** avab GPS-i jagavate sõlmede asukohaandmed:

![Asukoha sisu reas](../../assets/screenshots/nodes_position.png)

> ℹ️ **Märkus:** Mõõdikud on saadaval ainult siis, kui kaugsõlm on need edastanud. Mõõdikud uuenevad iga sõlme telemeetria seadetes määratud intervalliga.

## Seadme mõõdikud

Iga sõlme edastatud põhiline tööteave:

| Mõõdik | Kirjeldus |
|--------|-------------|
| Akutase | Praegune akuprotsent |
| Pinge | Aku pingenäit |
| ChUtil | Protsent kohalikust õhuajast, mis on kasutusel |
| AirUtil | Protsent viimasest tunnist, mille see sõlm edastas |
| Tööaeg | Aeg viimasest taaskäivitusest |

Seadme mõõdikutel ei ole kaarte sõlme üksikasjade ekraanil. Kasuta selle rea graafikunuppu, et avada seadme mõõdikute ekraan, kus akutase, pinge, ChUtil ja AirUtil on joonistatud ajas ning iga näit — sealhulgas tööaeg — on loetletud koos ajatempliga all. Vali ekraani ülaosas ajavahemik ja kasuta tegevusriba salvestamisikooni, et eksportida nähtav ajalugu CSV-na.

> 💡 **Nipp:** Kus kategoorias on kaardid — Keskkond, Õhukvaliteet ja Toide —, puuduta kaarti ja hoia all, et kopeerida selle väärtus lõikelauale. Graafikute ekraanil suumi ajatelge näppudega.

## Keskkonnamõõdikud

Keskkonnaandurite andmed (nõuab ühilduvat riistvara):

| Mõõdik | Anduri näited |
|--------|-----------------|
| Temperatuur | BME280, BME680, SHT31 |
| Õhuniiskus | BME280, BME680, SHT31 |
| Õhurõhk | BME280, BMP280 |
| Gaasitakistus | BME680 |
| IAQ (õhukvaliteet) | BME680 |

Keskkonnamõõdikuid joonistatakse graafikutena ajas, üks graafik ühiku kohta, üksteise peal: temperatuur, õhuniiskus, rõhk ja iga muu näit, mida sõlm edastab, saavad oma graafiku, mille Y-teljel on ühik. Õhuniiskus ja pinnase niiskus ulatuvad 0 kuni 100%. Ühik, millel andmeid pole, graafikut ei saa.

BME680 **IAQ (siseõhu kvaliteet)** indeks on üks 0–500+ väärtus, mis tuletatakse gaasitakistusest ja mida näidatakse seitsmeastmelise skaala järgi. Igal astmel on oma värv ja silt:

| IAQ | Silt |
|-----|-------|
| 0–50 | Suurepärane |
| 51–100 | Hea |
| 101–150 | Kergelt saastunud |
| 151–200 | Mõõdukalt saastunud |
| 201–250 | Tugevalt saastunud |
| 251–350 | Väga tugevalt saastunud |
| 351 ja üle selle | Äärmiselt saastunud |

Sõlme üksikasjade ekraanil juhib **IAQ** plaat keskkonnanäitude loetelu. See näitab väärtust koos astme sildiga, näiteks **120 (Kergelt saastunud)**, astme värvis, ning gradientriba näitab, kus väärtus skaalal asub. Puuduta seda, et avada legend.

![IAQ legend, mis loetleb seitse astet nende värvidega](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Nipp:** Keskkonnamõõdikud nõuavad, et kaugsõlmega oleks ühendatud andur. Kõik sõlmed ei edasta keskkonnaandmeid. Toetatud andurite täieliku loendi leiad lehelt [Telemeetria ja andurid](telemetry-and-sensors).

## Õhukvaliteedi mõõdikud

Õhukvaliteet on eraldi mõõdikute vaade sõlmedele, millel on tahkete osakeste, gaasiindeksi või CO₂ andur. See on **eraldi BME680 IAQ näidust**, mis on loetletud keskkonnamõõdikute all — IAQ on üks gaasitakistusest tuletatud indeks, samas kui õhukvaliteedi vaade joonistab tahkete osakeste, VOC-, NOx- ja CO₂ mõõtmisi.

Indeksid tulevad esimesena, seejärel CO₂ ja siis toorosakeste näidud: AQI, VOC indeks, NOx indeks, CO₂, PM2.5, PM1.0, PM10.

| Mõõdik | Ühik | Kirjeldus |
|--------|------|-------------|
| AQI | EPA indeks | EPA **NowCast** AQI, arvutatud sõlme viimasest PM2.5 ajaloost, värvikoodiga raskusastme sildi ja gradientriba abil. Näidud keskmistatakse kellaaja tunniti, nagu EPA teeb, ja AQI kuvatakse, kui viimase 3 kellaaja tunni hulgas on 2 näitu |
| VOC indeks | 1–500 | Sensirioni VOC indeks (SGP40, SGP41, SEN5x): **Normaalne** kuni 100, **Mõõdukas** kuni 250, **Kõrge** kuni 400, sellest kõrgem **Väga kõrge**, gradientriba abil |
| NOx indeks | 1–500 | Sensirioni NOx indeks (SGP41, SEN5x): **Normaalne** kuni 20, **Mõõdukas** kuni 150, **Kõrge** kuni 300, sellest kõrgem **Väga kõrge**, gradientriba abil |
| CO₂ | ppm | Süsinikdioksiidi kontsentratsioon |
| PM2.5 | µg/m³ | Tahked osakesed kuni 2,5 mikronit |
| PM1.0 | µg/m³ | Tahked osakesed kuni 1,0 mikronit |
| PM10 | µg/m³ | Tahked osakesed kuni 10 mikronit |
| CO₂ temperatuur | °C / °F | CO₂ anduri enda edastatud temperatuur (nt SCD4x) |
| CO₂ õhuniiskus | % | CO₂ anduri edastatud suhteline õhuniiskus |

CO₂ näidud on raskusastme järgi värvikoodiga, et saaksid õhukvaliteedi ühe pilguga lugeda:

| Aste | CO₂ vahemik (ppm) | Värv |
|------|-----------------|-------|
| Hea | < 1000 | Roheline |
| Umbne | < 2000 | Merevaik |
| Halb | < 5000 | Oranž |
| Ohtlik | < 30000 | Punane |
| Evakueeru | ≥ 30000 | Tumepunane |

![Õhukvaliteedi näidud CO₂ raskusastme värvikoodiga](../../assets/screenshots/node-metrics_air_quality.png)

Rida **Õhukvaliteedi mõõdikud** on sõlme üksikasjade ekraanil alati loetletud; selle graafikunupp ilmub siis, kui sõlm on edastanud õhukvaliteedi telemeetriat. Õhukvaliteedi vaatest saad:

- Valida graafikutele **ajavahemiku**. Tahkete osakeste näidud jagavad ühte telge, mis on skaleeritud nii, et nullnäidud jääksid nähtavaks, ja CO₂-l on oma telg paremal, nii et see ei lameda neid.
- Filtreerida **mõõdikuvalikutega** — näidatakse ainult mõõdikuid, millel on andmeid. Kui logis on AQI, algab graafik indeksite ja CO₂-ga ning tahkete osakeste näidud jäävad graafikust ja nende logikirjetest välja, millel on AQI. Mõõdikuvalik, mille sisse või välja lülitad, jääb samaks järgmisel vaatamisel; keskkonnagraafiku legendi valikud töötavad samamoodi.
- Puuduta sõlme üksikasjade ekraanil plaati **AQI**, **VOC indeks** või **NOx indeks**, et avada selle legend.
- **Värskenda / küsi** viimast õhukvaliteedi telemeetriat.
- **Ekspordi CSV-na** analüüsiks tabelarvutuses.

Toetatud õhukvaliteedi riistvara kohta vaata [Telemeetria ja andurid](telemetry-and-sensors).

## Signaali kvaliteet

Raadiosignaali kvaliteedi teave:

| Mõõdik | Kirjeldus |
|--------|-------------|
| SNR | Signaali ja müra suhe (kõrgem on parem) |
| RSSI | Vastuvõetud signaali tugevuse näitaja (lähemal 0-le on parem) |
| Müratase | Kohaliku taustamüra RF tase dBm-ides (negatiivsem on vaiksem) |

### Signaali kvaliteedi viide

Signaali kvaliteet hinnatakse **SNR-i järgi võrreldes aktiivse LoRa modemi eelseade demodulatsiooni piiriga**, mitte fikseeritud lävedega — antud SNR tähendab eri eelseadetel erinevat asja (näiteks −16 dB hinnatakse Long Fast'il heaks, kuid Short Fast'il puuduvaks). Kui RSSI ja müratasemi näit on mõlemad kättesaadavad, hindab rakendus ka nende vahet eelseade piiri suhtes ja kasutab halvemat hinnangut. Vastasel juhul on RSSI ainult kuvamiseks. Tabelis on *piir* eelseade SNR-i piir.

| Kvaliteet | Kriteerium |
|---------|----------|
| Hea | SNR on eelseade piirist kõrgem |
| Rahuldav | vähem kui 5,5 dB piirist allpool |
| Halb | 5,5 dB kuni 7,5 dB piirist allpool |
| Puudub | rohkem kui 7,5 dB piirist allpool |

Täieliku selgituse leiad lehelt [Signaalimõõtja mõistmine](signal-meter).

Ühendatud sõlme kohalikud statistikud kuvatakse signaali kvaliteedi all, kui need on saadaval. Need logid sisaldavad müratasemet, liiklusloendureid, edastusloendureid, võrgus olevate sõlmede arvu ja tööaega. Müratasemete graafikul on katkendjoon −85 dBm juures, et aidata tuvastada hõivatud RF-keskkonda.

- **Küsi** — palu ühendatud sõlmelt värsket kohalike statistikute telemeetria aruannet
- **Tühjenda** — eemalda selle sõlme kohalike statistikute logid
- **Salvesta** — ekspordi nähtav kohalike statistikute ajalugu CSV-na

## Toitemõõdikud

Toitehaldusega seotud telemeetria (nõuab INA andurit või ühilduvat riistvara):

| Mõõdik | Kirjeldus |
|--------|-------------|
| Pinge | Kanali kaupa pinge näit |
| Vool | Kanali kaupa tarbimine milliamprites |

Sõlme üksikasjade ekraan näitab kaarti iga kanali kohta, mis on andmeid edastanud, kuni kaheksa, selle nime all, mille oled kanalile andnud, või **Kanal** *N*. Kanal, mis edastas ainult pinge või ainult voolu, näitab ainult seda näitu. Rea **Toitemõõdikud** graafikunupp avab graafikute ekraani. See loetleb iga andmeid edastanud kanali jaoks valiku, kuni kaheksa, ja joonistab valitud kanali. Kasuta valikute all olevat sildivälja, et anda kanalile oma nimi, näiteks Päike või Aku. Rakendus ei arvuta pinge ja voolu põhjal vatte.

## Traceroute

Marsruudi jälgimine näitab teed, mida sõnum käib läbi kärgvõrgu:

1. Sõlme üksikasjade ekraani jaotises **Telemeetria** puuduta rea **Marsruudi jälgimine** värskendusnuppu. Oma sõlme ei saa marsruudi jälgida. Rakendus saadab kõige rohkem ühe marsruudi jälgimise iga 10 sekundi tagant, mistahes sõlmele, ja sõlmede loendi hoia-all menüü **Marsruudi jälgimine** jagab sama jahtumisaega.
2. Rakendus saadab marsruudi jälgimise päringu sihtsõlmele. Päring näitab ajaloos teksti **Ootan vastust**, kuni see lahendub.
3. Tulemused näitavad iga hüpet koos selle SNR-iga.

Marsruudi jälgimise nupu rõngas näitab sekundeid, mis on jäänud enne järgmise päringu lubamist, ja sõlmede loendi **Marsruudi jälgimine** näitab sama ooteaja jooksul teksti **Marsruudi jälgimine N s pärast**.

### Marsruudi jälgimise tulemuste lugemine

Marsruudi jälgimine on edasi-tagasi ring, seega igal salvestatud tulemusel on mõlemas suunas hüpete arv, **Edasi hüpped** ja **Tagasi hüpped**, ning **Edasi-tagasi aeg** sekundites. Tulemus, mis on märgitud **Otse**, jõudis sihtmärgini ilma vahelüliti. Puuduta tulemust, et lugeda sihtmärgi suunas jäljitud teed ja sulle tagasi jäljitud teed, koos iga hüppe SNR-iga. See vaade pakub **Vaata kaardil**, mis joonistab sama tee: sihtmärgi suunas oleva tee tahkena ja sinu suunas tagasi oleva tee katkendjoonena, niikaua kui algus- ja sihtsõlm on mõlemad asukoha jaganud.

Edastaja, mis ei salvestanud end marsruudile, ilmub kui **Tundmatu hüpe**, ja edastaja, mille kohta sinu sõlmel pole kirjet, ilmub oma sõlme ID-na, näiteks `!a1b2c3d4`. Hüpe, mille sõlme viimati kuuldi MQTT kaudu, on märgitud `(MQTT)`.

Ajalugu hoiab ka marsruudi jälgimisi, mida see rakendus ei tellinud:

- **Täheldatud** märgib selle sõlme vastust päringule, mis tehti mujal, näiteks sinu sõlme enda ekraanilt algatatud päringule. Sellel on hüpete arv, aga mitte edasi-tagasi aega, ja selle punktid graafikul on õõnsad rõngad.
- **Jälitas** *sõlm* märgib marsruudi jälgimist, mille see sõlm tegi sinu sõlmeni. See näitab sissetulevat teed koos iga hüppe SNR-iga, aga mitte tagasiteed, mitte edasi-tagasi aega ega kaarti, ja jääb graafikust välja.

Tulemus, mis on märgitud **Vastust pole**, tähendab, et sihtmärk ei vastanud kahe minuti jooksul või kärgvõrk teatas, et päringut ei saanud kohale toimetada. Sihtmärk võib olla ulatusest väljas, magamas või seadistatud mitte vastama. Oota, kuni 10-sekundiline jahtumisaeg möödub, ja proovi uuesti; kui see jätkuvalt ebaõnnestub, saada kõigepealt otsesõnum, et kinnitada, kas sõlm on üldse kättesaadav.

Tulemus, mis on märgitud **Päringute piirang**, tähendab, et sinu sõlm keeldus päringust, sest see saadab ühe marsruudi jälgimise iga 10 sekundi tagant. Oota jahtumisaeg läbi ja proovi uuesti.

## Asukoha logi

Rea **Asukoht** graafikunupp avab sõlme asukoha ajaloo: selle rada kaardil ja loendi iga asukohateate kohta laiuskraadi, pikkuskraadi, nähtavate satelliitide, kõrguse, kiiruse, suuna ja ajatempliga. Tegevusribalt saad:

- **Ekspordi GPX** salvestamaks raja GPX-failina. GPS-i fiksita teated jäetakse välja.
- Salvestada loendi CSV-na.
- **Tühjenda** salvestatud rada pärast kinnitust. Seda ei saa tagasi võtta.
- Paluda kaugsõlmelt värsket asukohta.

## Naabriinfo

Näitab, milliseid sõlmi antud sõlm saab otse kuulda, mis aitab mõista kärgvõrgu topoloogiat. Rida **Naabriinfo** ilmub siis, kui selle sõlme naabriloend on jõudnud rakendusse, või kui moodul on sinu ühendatud sõlmel sees. Selle logi joonistab naabrite arvu ja iga aruande keskmise SNR-i ning loetleb iga aruande ja iga päringu, millele ei tulnud vastust. Mooduli sisselülitamiseks vt [Kohalik kärgvõrgu avastamine](discovery#neighbor-info).

## Hosti mõõdikud

Sõlmed, mis töötavad MT_SW-ga Linuxi hostil, näiteks Raspberry Pi, edastavad hosti enda tervise — vaba mälu, vaba kettaruumi, ühe, viie ja viieteistkümne minuti keskmise koormuse ning selle, kui kaua host on töötanud. Rida **Hosti mõõdikud** on alati loetletud; selle graafikunupp ilmub, kui sõlm on need edastanud.

## PAX mõõdikud

PAX-loenduri moodulit käitav sõlm edastab, mitu WiFi- ja Bluetooth-seadet ta lähedal nägi, rahvahulga suuruse hinnanguna, ja joonistab kaks arvu koos nende summaga. Rida **PAX mõõdikud** on alati loetletud; selle graafikunupp ilmub, kui sõlm on need edastanud. Arvud on seadmete, mitte inimeste arvud.

## Seotud teemad

- [Sõlmed](nodes) — sõlmede loend, filtreerimine ja sortimine
- [Telemeetria ja andurid](telemetry-and-sensors) — toetatud andurid ja seadistus
- [Signaalimõõtja](signal-meter) — kuidas signaali kvaliteet arvutatakse SNR-i ja RSSI järgi
- [Kohalik kärgvõrgu avastamine](discovery) — marsruudi jälgimise üksikasjad ja naabriinfo
- [Ühikud ja lokaat](units-and-locale) — temperatuuri, vahemaa ja kiiruse kuvamise vormingud
