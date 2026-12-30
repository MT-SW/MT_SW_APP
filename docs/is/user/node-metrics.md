---
title: Mælikvarðar hnúta
parent: Notendahandbók
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Mælikvarðar hnúta

Upplýsingaskjár hnútsins býður upp á ítarlega telemetry og mælikvarða fyrir hvern hnút á mesh-netinu þínu.

## Að skoða mælikvarða

1. Farðu í **Hnútar**.
2. Ýttu á hnútinn sem þú vilt skoða.
3. Skrunaðu að hlutanum **Telemetry** og finndu flokkinn sem þú vilt — **Signal Quality**, **Device Metrics**, **Environment Metrics**, **Air-Quality Metrics**, **Power Metrics**, **Position** og hina.
4. Ýttu á endurnýjunarhnappinn á línu til að biðja hnútinn um nýja mælingu. Línuritshnappurinn við hliðina opnar sögu þess flokks og birtist þegar hnúturinn hefur skilað þeirri tegund telemetry.

![Upplýsingar um hnút — staðbundið tæki](../../assets/screenshots/nodes_detail_local.png)

Línan **Position** fellur út og sýnir staðsetningargögn fyrir hnúta sem deila GPS:

![Staðsetningarefni innbyggt í línu](../../assets/screenshots/nodes_position.png)

> ℹ️ **Athugið:** Mælikvarðar eru aðeins tiltækir þegar fjarhnúturinn hefur skilað þeim. Mælikvarðar uppfærast á bilunum sem eru stillt í telemetry-stillingum hvers hnúts.

## Device Metrics

Grunnupplýsingar um rekstur sem hver hnútur skilar:

| Mælikvarði | Lýsing |
|--------|-------------|
| Battery Level | Núverandi hleðsluprósenta rafhlöðu |
| Voltage | Spennumæling rafhlöðunnar |
| ChUtil | Hlutfall staðbundins loftíma í notkun |
| AirUtil | Hlutfall síðustu klukkustundar sem hnútinn sendi |
| Uptime | Tími frá síðustu endurræsingu |

Device Metrics hefur engin kort á upplýsingaskjá hnútsins. Notaðu línuritshnappinn á línu þess til að opna skjá Device Metrics, þar sem hleðslustig rafhlöðu, spenna, ChUtil og AirUtil eru teiknuð yfir tíma og hver mæling — þar á meðal keyrslutími — er skráð með tímastimpli undir. Veldu tímabil efst á skjánum, og notaðu vistunartáknið á efstu stikunni til að flytja út sýnilega sögu sem CSV.

Töflur, listar og útflutningur á fjarmælingum ná yfir nýjustu 10.000 mælingarnar sem pakkaskráin geymir fyrir hnút. Umfram það segir **Allt** það undir tímabilunum.

> 💡 **Ábending:** Þar sem flokkur sýnir spjöld (Umhverfi, Loftgæði og Orka) haltu inni spjaldi til að afrita gildið á klippiborðið. Á grafskjá, klíptu til að þysja tímaásinn. Brot í línu þýðir að hnúturinn var hljóður lengur en venjulega, og punktur er mæling með broti beggja vegna.

## Environment Metrics

Gögn frá umhverfisskynjurum (krefst samhæfðs vélbúnaðar):

| Mælikvarði | Dæmi um skynjara |
|--------|-----------------|
| Temperature | BME280, BME680, SHT31 |
| Humidity | BME280, BME680, SHT31 |
| Barometric Pressure | BME280, BMP280 |
| Gas Resistance | BME680 |
| IAQ (Air Quality) | BME680 |

Umhverfismælingar eru sýndar á línuriti yfir tíma, eitt línurit fyrir hverja einingu, staflað: hitastig, raki, þrýstingur og hver önnur mæling sem hnúturinn skilar fær sitt eigið línurit með einingunni á Y-ásnum. Raki og jarðvegsraki eru á bilinu 0 til 100%. Eining án gagna fær ekkert línurit. Gasviðnám er í kΩ og er slökkt á meðan hnúturinn skilar IAQ, sem er reiknað út frá því. Pikkaðu á flöguna til að birta það.

Vísitalan **IAQ (Indoor Air Quality)** frá BME680 er eitt gildi á bilinu 0–500+ reiknað út frá gasviðnámi, og birtist á sjö þrepa kvarða. Hvert þrep hefur lit og merkimiða:

| IAQ | Merkimiði |
|-----|-----------|
| 0–50 | Excellent |
| 51–100 | Good |
| 101–150 | Lightly Polluted |
| 151–200 | Moderately Polluted |
| 201–250 | Heavily Polluted |
| 251–350 | Severely Polluted |
| 351 og hærra | Extremely Polluted |

IAQ-línuritið skyggir þessi bil á bak við línuna.

Á upplýsingaskjá hnúts er reiturinn **IAQ** fremstur umhverfismælinganna. Hann sýnir gildið með merkimiða þrepsins, til dæmis **120 (Lightly Polluted)**, í lit þrepsins, með stiku sem sýnir hvar gildið liggur á kvarðanum. Ýttu á hann til að opna skýringuna.

![IAQ-skýring sem sýnir þrepin sjö með litum þeirra](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Ábending:** Umhverfismælingar krefjast skynjara tengds við fjarhnútinn. Ekki skila allir hnútar umhverfisgögnum. Sjá [Telemetry og skynjarar](telemetry-and-sensors) fyrir heildarlista yfir studda skynjara.

## Air Quality Metrics

Air Quality er sérstakt mælingasvæði fyrir hnúta með svifryks-, gasvísitölu- eða CO₂-skynjara. Það er **aðskilið frá IAQ-mælingu BME680** sem er skráð undir Environment Metrics — IAQ er ein vísitala sem er reiknuð út frá gasviðnámi, en svæðið Air Quality teiknar svifryks-, VOC-, NOx- og CO₂-mælingar.

Vísitölurnar koma fyrst, síðan CO₂, og síðan hrá svifryksgildi: AQI, VOC Index, NOx Index, CO₂, PM2.5, PM1.0, PM10.

| Mælikvarði | Eining | Lýsing |
|--------|------|-------------|
| AQI | EPA-vísitala | EPA **NowCast** AQI reiknuð út frá nýlegri PM2.5-sögu hnútsins, með alvarleikamerkimiða í lit og stiku. Mælingar eru meðaltaldar á hverri klukkustund, eins og EPA gerir, og AQI birtist meðan 2 af síðustu 3 klukkustundum hafa mælingu. |
| VOC Index | 1–500 | Sensirion VOC-vísitala (SGP40, SGP41, SEN5x): **Normal** upp í 100, **Moderate** upp í 250, **High** upp í 400, **Very High** fyrir ofan, með stiku |
| NOx Index | 1–500 | Sensirion NOx-vísitala (SGP41, SEN5x): **Normal** upp í 20, **Moderate** upp í 150, **High** upp í 300, **Very High** fyrir ofan, með stiku |
| CO₂ | ppm | Styrkur koltvísýrings |
| PM2.5 | µg/m³ | Svifryk allt að 2,5 míkrómetrum |
| PM1.0 | µg/m³ | Svifryk allt að 1,0 míkrómetra |
| PM10 | µg/m³ | Svifryk allt að 10 míkrómetrum |
| CO₂ temperature | °C / °F | Hitastig sem CO₂-skynjarinn sjálfur skilar (t.d. SCD4x) |
| CO₂ humidity | % | Afstæður raki sem CO₂-skynjarinn skilar |

CO₂-mælingar eru litakóðaðar eftir alvarleika svo þú getir lesið loftgæði í fljótu bragði. Dökki hamurinn notar ljósari tóna af sömu litum:

| Þrep | CO₂-svið (ppm) | Litur |
|------|-----------------|-------|
| Good | < 1000 | Grænt |
| Stuffy | < 2000 | Gulbrúnt |
| Poor | < 5000 | Appelsínugult |
| Unsafe | < 30000 | Rautt |
| Evacuate | ≥ 30000 | Dökkrautt |

![Loftgæðamælingar með CO₂-alvarleika litmerktum](../../assets/screenshots/node-metrics_air_quality.png)

Línan **Air-Quality Metrics** er alltaf skráð á upplýsingaskjá hnútsins; línuritshnappur hennar birtist þegar hnúturinn hefur skilað loftgæða-telemetry. Af Air Quality-skjánum getur þú:

- Valið **tímabil** fyrir línuritin. Svifrykmælingar deila einum ási sem er kvarðaður þannig að núllmælingar sjást alltaf, og CO₂ hefur sinn eigin ás hægra megin svo hann geti ekki flatt þær út.
- Síaðu með **mæliflögum** — aðeins mælingar sem hafa gögn eru sýndar. Á meðan skráin hefur AQI byrjar línuritið á vísitölunum og CO₂, og svifryksmælingar haldast utan línuritsins og utan skráðra færslna sem hafa AQI. Þegar AQI, VOC, NOx eða CO₂ er eitt á línuriti, skyggja alvarleikabil þess bakgrunninn. Flaga sem þú kveikir eða slekkur á helst þannig næst þegar þú opnar yfirlitið; skýringarflögur umhverfislínuritsins virka eins.
- Ýtt á flísarnar **AQI**, **VOC Index** eða **NOx Index** á upplýsingaskjá hnútsins til að opna skýringu þeirra.
- **Endurnýjað / beðið um** nýjustu loftgæða-telemetry.
- **Flutt út sem CSV** til greiningar í töflureikni.

Sjá [Telemetry og skynjarar](telemetry-and-sensors) fyrir studdan loftgæðavélbúnað.

## Signal Quality

Upplýsingar um gæði útvarpsmerkis:

| Mælikvarði | Lýsing |
|--------|-------------|
| SNR | Hlutfall merkis og hávaða (hærra er betra) |
| RSSI | Received Signal Strength Indicator (nær 0 er betra) |
| Noise Floor | Staðbundinn bakgrunnshávaði útvarps í dBm (neikvæðara er hljóðlátara) |

### Viðmið fyrir gæði merkis

Gæði merkis eru metin út frá **SNR miðað við afkóðunarmörk virku LoRa-mótaldsforstillingarinnar**, ekki föst þröskuldagildi — tiltekið SNR þýðir mismunandi hluti á mismunandi forstillingum (til dæmis fær −16 dB Good á Long Fast en None á Short Fast). Þegar bæði RSSI og mæling á hávaðagólfi eru til metur appið líka muninn á þeim gegn mörkum forstillingarinnar og notar lakara matið. Annars er RSSI aðeins til birtingar. Í töflunni er *limit* SNR-mörk forstillingarinnar.

| Gæði | Viðmið |
|---------|----------|
| Good | SNR yfir mörkum forstillingarinnar |
| Fair | minna en 5,5 dB undir mörkunum |
| Bad | 5,5 dB til 7,5 dB undir mörkunum |
| None | meira en 7,5 dB undir mörkunum |

Sjá [Hvernig merkismælirinn virkar](signal-meter) fyrir ítarlega skýringu.

Staðbundin tölfræði frá tengda hnútnum birtist einnig í Merkisgæði þegar hún er tiltæk. Þessar skrár innihalda suðmörk, umferðarteljara, endurvarpsteljara, fjölda hnúta á netinu og spennutíma. Suðmarksrit notar brotna viðmiðunarlínu við −85 dBm til að hjálpa við að greina annasamt RF-umhverfi. Þar sem SNR er sýnt merkja merktar línur hvar einkunnirnar Góð, Sæmileg og Slæm byrja fyrir LoRa-forstillinguna þína.

- **Request** — biðja tengda hnútinn um nýja skýrslu Local Stats telemetry
- **Clear** — fjarlægja Local Stats-skrár fyrir þann hnút
- **Save** — flytja út sýnilega sögu Local Stats sem CSV

## Power Metrics

Aflstjórnunar-telemetry (krefst INA-skynjara eða samhæfðs vélbúnaðar):

| Mælikvarði | Lýsing |
|--------|-------------|
| Voltage | Spennumæling fyrir hverja rás |
| Current | Straumnotkun fyrir hverja rás, í milliampera |

Upplýsingaskjá hnútsins sýnir kort fyrir hverja rás sem skilaði gögnum, allt að átta, undir heitinu sem þú gafst rásinni eða **Channel** *N*. Rás sem skilaði aðeins spennu eða aðeins straumi sýnir aðeins þá mælingu. Línuritshnappurinn á línunni **Power Metrics** opnar línuritsskjáinn. Hann listar flögu fyrir hverja rás sem skilaði gögnum, allt að átta, og teiknar þá sem þú velur. Notaðu reitinn fyrir merkimiða undir flísunum til að gefa rás þitt eigið heiti, svo sem Solar eða Battery. Appið reiknar ekki út vött út frá spennu og straumi.

## Traceroute

Rakning leiðar sýnir leiðina sem skilaboð fara um mesh-netið:

1. Á hlutanum **Telemetry** á upplýsingaskjá hnútsins ýtirðu á endurnýjunarhnappinn á línunni **Traceroute**. Þú getur ekki rakið þinn eigin hnút. Appið sendir í mesta lagi eina rakningu á 10 sekúndna fresti, á hvaða hnút sem er, og **Trace Route** í langri ýtingarvalmynd hnútalistans deilir þeirri biðtíma.
2. Appið sendir rakningarbeiðni á markhnútinn. Beiðnin sýnir **Waiting for response** í sögunni þar til hún klárast.
3. Niðurstöður sýna hvert stökk með SNR þess.

Hringurinn á rakningarhnappinum sýnir sekúndurnar sem eftir eru þar til næsta beiðni er leyfð, og **Trace Route** á hnútalistanum sýnir **Trace Route in** *N* **s** á sama biðtíma.

### Að lesa niðurstöður rakningar leiðar

Rakning leiðar er ferð fram og til baka, þannig að hver vistuð niðurstaða ber fjölda stökka í hvora átt, **Forward Hops** og **Return Hops**, auk **Round Trip**-tímans í sekúndum. Niðurstaða merkt **Direct** náði markhnútnum án endurvarpa á milli. Ýttu á niðurstöðu til að lesa leiðina sem var rakin að áfangastaðnum og leiðina sem var rakin til baka til þín, með SNR hvers stökks. Í þeirri sýn er **View on map**, sem teiknar sömu leið með leiðinni að áfangastaðnum heila og leiðinni til baka til þín brotna, svo lengi sem upphafs- og áfangahnútarnir hafa báðir deilt staðsetningu.

Endurvarpi sem skráði sig ekki sjálfan í leiðina birtist sem **Unknown hop**, og endurvarpi sem hnúturinn þinn hefur enga skrá um birtist sem auðkenni hnúts síns, svo sem `!a1b2c3d4`. Stökk þar sem hnútinn var síðast heyrt um MQTT er merkt `(MQTT)`.

Sagan geymir einnig rakningar sem þetta app bað ekki um:

- **Observed** merkir svar frá þessum hnúti við beiðni sem var gerð annars staðar, svo sem beiðni sem var ræst af eigin skjá hnútsins þíns. Hún hefur fjölda stökka en engan umferðartíma, og punktar hennar á línuritinu eru holir hringir.
- **Traced by** *node* merkir rakningu sem sá hnútur framkvæmdi á þinn. Hún sýnir innleiðleiðina með SNR hvers stökks, en enga afturleið, engan umferðartíma og ekkert kort, og er utan línuritsins.

Niðurstaða merkt **No Response** þýðir að markhnúturinn svaraði ekki innan tveggja mínútna, eða að mesh-netið tilkynnti að ekki væri hægt að skila beiðninni. Markhnúturinn gæti verið utan drægni, í svefnham eða stilltur á að svara ekki. Bíddu þar til 10 sekúndna biðtíminn er liðinn og reyndu aftur; ef það mistekst áfram skaltu fyrst senda bein skilaboð til að staðfesta að hnúturinn sé yfirhöfuð aðgengilegur.

Niðurstaða merkt **Rate limited** þýðir að hnúturinn þinn hafnaði beiðninni því hann sendir eina rakningu á 10 sekúndna fresti. Bíddu eftir biðtímanum og reyndu aftur.

## Staðsetningarskrá

Línuritshnappurinn á línunni **Position** opnar staðsetningarsögu hnútsins: slóð hans á korti, og lista yfir hverja staðsetningarskýrslu með breiddargráðu, lengdargráðu, gervitunglum í sjónlínu, hæð, hraða, stefnu og tímastimpli. Af efstu stikunni getur þú:

- **Export GPX** til að vista slóðina sem GPX-skrá. Skýrslur án GPS-staðsetningar eru sleppt.
- Vistað listann sem CSV.
- **Clear** skráðu slóðina, eftir staðfestingu. Þetta er ekki hægt að afturkalla.
- Beðið fjarhnút um nýja staðsetningu.

## Neighbor Info

Sýnir hvaða hnútar tiltekinn hnútur getur heyrt beint, sem er gagnlegt til að skilja uppbyggingu mesh-netsins. Línan **Neighbor Info** birtist þegar nágrannalisti þess hnúts hefur borist appinu, eða meðan einingin er kveikt á tengda hnútnum þínum. Skrá hennar sýnir línurit yfir fjölda nágranna og meðal-SNR hverrar skýrslu, og listar hverja skýrslu og hverja beiðni sem fékk ekkert svar. Sjá [Staðbundin uppgötvun mesh-nets](discovery#upplýsingar-um-nágranna) til að kveikja á einingunni.

## Host Metrics

Hnútar sem keyra MT_SW á Linux-hýsingu, eins og Raspberry Pi, skila eigin heilsufari hýsingarinnar: lausu minni, lausu diskplássi, meðalálagi yfir eina, fimm og fimmtán mínútur og hversu lengi hýsingin hefur verið í gangi. Álagsstika er full við álag 1,00. Línan **Hýsingarmælingar** er alltaf á listanum; línuritshnappurinn birtist þegar hnútur hefur skilað þeim.

## PAX Metrics

Hnútur sem keyrir PAX-teljaraeininguna skilar því hversu mörg Wi-Fi- og Bluetooth-tæki hann sá í nágrenninu, sem áætlun um fjölda fólks, og teiknar bæði teljarana ásamt samtölu þeirra. Línan **PAX Metrics** er alltaf skráð; línuritshnappur hennar birtist þegar hnútur hefur skilað þeim. Teljararnir telja tæki, ekki fólk.

## Tengd efni

- [Hnútar](nodes) — hnútalisti, síun og röðun
- [Telemetry og skynjarar](telemetry-and-sensors) — studdir skynjarar og uppsetning
- [Merkismælir](signal-meter) — hvernig gæði merkis eru reiknuð út frá SNR og RSSI
- [Staðbundin uppgötvun mesh-nets](discovery) — nánar um rakningu leiðar og upplýsingar um nágranna
- [Mælieiningar og staðstilling](units-and-locale) — snið fyrir hitastig, vegalengdir og hraða
