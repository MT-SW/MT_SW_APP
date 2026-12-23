---
title: Staðbundin uppgötvun mesh-nets
parent: Notendahandbók
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Staðbundin uppgötvun mesh-nets

Uppgötvunartólin hjálpa þér að skilja **hvernig** mesh-netið þitt er tengt — hvaða hnútar geta heyrt hver í öðrum, hvaða leiðir skilaboðin fara og hvar flöskuhálsar eða veikir tenglar eru.

Appið býður upp á tvær aðferðir sem bæta hvor aðra upp:

- **Staðbundin uppgötvun mesh-nets (skanni)** — sjálfvirk stilling sem fer í gegnum mismunandi LoRa-forstillingar á tengda hnútnum þínum, hlustar á hverja þeirra og raðar því hvaða forstilling reynist best á staðsetningu þinni.
- **Handvirk könnun** — rakning leiðar, upplýsingar um nágranna og hnútalistinn, sem þú getur notað hvenær sem er til að kanna tilteknar leiðir og uppbyggingu netsins.

## Staðbundin uppgötvun mesh-nets (skanni)

Staðbundin uppgötvun mesh-nets er sérstök skönnunarstilling sem hjálpar þér að finna bestu LoRa-mótaldsforstillinguna fyrir staðsetningu þína og sjá hvaða hnútar eru virkir á hverri forstillingu. Hún fer með tengda hnútinn í gegnum eina eða fleiri forstillingar sem þú velur, dvelur á hverri þeirra — hlustar í ákveðinn tíma — til að safna pökkum, og greinir síðan niðurstöðurnar og raðar þeim.

Tengdu hnútinn þinn og opnaðu síðan **Stillingar → Advanced → Local Mesh Discovery**. Á Android birtist hlutinn **Advanced** aðeins fyrir staðbundið tengdan hnút, aldrei í fjarstjórnun, og er grár þar til appið hefur lokið við að lesa uppsetningu hnútsins. Á stýrðu tæki eru færslurnar óvirkar, nema **Debug Panel**, sem les staðbundnar skrár appsins og er áfram aðgengileg. Á skjáborði hefur Staðbundin uppgötvun mesh-nets sína eigin færslu á skjánum Stillingar, án þessarar takmörkunar.

Uppgötvun breytir LoRa-stillingum hnútsins þíns meðan hún skannar, og endurheimtir síðan upprunalegu uppsetninguna þegar hún lýkur.

Hver forstilling er skönnuð á opna mesh-netinu: sjálfgefna tíðnirauf þeirrar forstillingar, afkóðuð með sjálfgefna opna almenna rásinni. Ef hnúturinn þinn notar sérsniðna tíðnirauf notar skönnunin sjálfgefnu raufina og setur þína rauf aftur þegar hún lýkur. Ef aðalrásin þín hefur sérsniðið heiti eða lykil skiptir skönnunin henni yfir á sjálfgefnu opnu almennu rásina áður en fyrsta forstillingin breytist, og endurheimtir rásina þína þegar skönnuninni lýkur — hvort sem hún klárast, þú stöðvar hana eða hún mistekst. Breytingar á rásum endurræsa ekki hnútinn, svo þetta gerist strax í upphafi og lok skönnunar.

### Að setja upp skönnun

Áður en þú byrjar skaltu stilla þessi stjórntæki:

| Stjórntæki | Lýsing |
|---------|-------------|
| **LoRa Presets** | Veldu eina eða fleiri forstillingar til að skanna. Uppgötvun dvelur á hverri valinni forstillingu í röð. |
| **Dwell Time** | Tími til að hlusta á hverri forstillingu. Veldu úr 1, 5, 15, 30, 45, 60, 90, 120 eða 180 mínútum. Lengri dvalartími safnar fleiri pökkum og gefur skýrari mynd, en tekur lengri tíma. |
| **Keep screen awake** | Heldur skjánum kveiktum meðan skönnunin stendur yfir. Skönnunin sjálf heldur CPU-vökulás allan tímann og birtir tilkynninguna **Scanning LoRa presets…**, þannig að hún heldur áfram að safna gögnum með slökktum skjá eða appið í bakgrunni. |

Hnappurinn **Start Scan** er óvirkur — með skýringu á því hvers vegna — þar til skönnunin getur keyrt. Algengar ástæður fyrir því að hann er óvirkur:

- Hnúturinn er **ekki tengdur**.
- **Engar forstillingar** hafa verið valdar til að skanna.
- Valda forstillingin notar **2.4 GHz**, sem vélbúnaðurinn þinn styður ekki.

### Stöðuvísir í rauntíma

Meðan skönnun keyrir sýnir Uppgötvun núverandi stig hennar:

| Stig | Hvað er að gerast |
|-------|------------------|
| **Preparing scan** | Vistar núverandi LoRa-uppsetningu og aðalrás og undirbýr skönnunina. |
| **Shifting to \<preset\>** | Skiptir hnútnum yfir á næstu forstillingu sem á að prófa. |
| **Reconnecting on \<preset\>** | Kemur tengingunni aftur á eftir breytingu forstillingar. |
| **Dwelling on \<preset\>** | Hlustar á núverandi forstillingu til að safna pökkum, með niðurtalningu að næsta skrefi. |
| **Analyzing results** | Vinnur úr söfnuðu pökkunum og raðar forstillingunum. |
| **Restoring home preset** | Setur upprunalegu LoRa-uppsetninguna þína aftur á. |
| **Cancelling scan** | Þú ýttir á **Stop Scan**; hlutaniðurstöður eru vistaðar áður en upprunalega forstillingin er endurheimt. |
| **Scan failed: \<reason\>** | Skönnunin gat ekki haldið áfram — oftast vegna þess að hnúturinn kom ekki aftur innan einnar mínútu eftir breytingu forstillingar. Niðurstöðurnar sem safnast hafa þegar eru vistaðar, og upprunalega forstillingin er endurheimt sjálfkrafa. |

![Niðurtalning dvalar sem sýnir eftirstandandi tíma á núverandi forstillingu](../../assets/screenshots/discovery_dwell_progress.png)

Ef skönnun rofnar — appið er lokað, eða hnúturinn hverfur — endurheimtir appið upprunalegu forstillinguna og aðalrásina þína næst þegar það tengist þeim hnúti aftur, og segir þér að það hafi gert það. Tengdu sama hnút aftur til að það gerist; þangað til helst hnúturinn á þeirri forstillingu og rás sem skönnunin skildi hann eftir á.

### Að lesa niðurstöðurnar

Þegar skönnuninni lýkur birtir Uppgötvun niðurstöðukort fyrir hverja forstillingu sem var prófuð, auk heildaryfirlits.

![Niðurstöðukort fyrir forstillingu með röðun og söfnuðum mælingum](../../assets/screenshots/discovery_preset_result.png)

Mælingar innihalda:

| Mæling | Hvað hún segir þér |
|--------|-------------------|
| RF health | Heildargæði útvarpsumhverfisins á þeirri forstillingu. |
| Channel utilization | Hversu annasamar útsendingarbylgjurnar voru meðan á dvölinni stóð. |
| Airtime | Sendingartími sem var greindur. |
| Direct vs. relayed nodes | Hversu margir mesh-hnútar heyrðust beint samanborið við í gegnum endurvarpa. |
| Bad / duplicate packets | Fjöldi skemmdra og endurtekinna pakka, sem bendir til álags eða truflunar. |

Viðbótareiginleikar sem eru aðgengilegir úr niðurstöðunum:

- **Scan History** — vistaðar lotur sem þú getur skoðað aftur; skoða eða eyða fyrri skönnunum.
- **Discovery Map** — kort af hnútunum sem fundust við skönnunina.
- **Report export** — flytja út skýrslu sem PDF á Android, eða sem texta á öðrum kerfum.

Í **Google Play**-útgáfum getur Uppgötvun búið til samantekt með gervigreind á tækinu (Gemini Nano) úr niðurstöðunum þínum. FOSS-útgáfur nota alltaf reiknirithmíska samantekt, því sú útgáfa sleppir háðinni í ML Kit, þannig að sérhver útgáfa gefur læsilega túlkun á skönnuninni.

## Mesh Beacon

Mesh Beacon gerir hnútum kleift að bjóða öðrum að ganga í mesh-netið sitt. Hnútur sem sendir boð útvarpar reglulega boði — valfrjálst með auglýstri rás, svæði og mótaldsforstillingu — sem nálægir hnútar geta heyrt jafnvel áður en þeir deila uppsetningu.

Stilltu það undir **Stillingar → Uppsetning einingar → Mesh Beacon**. Atriðið birtist aðeins á hnútum sem keyra fastbúnað 2.8.0 eða nýrri. Lesaðeins röðin **Region** efst á skjánum sýnir svæðið sem boðið auglýsir: það svæði, og forstillingin, eru alltaf þau sem hnúturinn sjálfur notar, þannig að boð getur ekki boðið neinum á stillingar sem hnúturinn þinn keyrir ekki.

- **Listen for beacons** — taka á móti boðum sem aðrir hnútar senda út.
- **Broadcast a beacon** — auglýsa þetta mesh-net reglulega fyrir nálægum hnútum, með valfrjálsum **Message** allt að 60 bætum, **Broadcast interval** valið úr föstum bilum frá 1 klukkustund til 72 klukkustunda, og **Offered channel** valin úr rásum hnútsins þíns. Boðna rásin er krafist og er sjálfgefið aðalrásin þín. Í fjarstjórnun býður valmyndin aðeins aðalrásina.
- **Broadcast targets** — hvar boðið sendir í raun. Listinn hefur alltaf að minnsta kosti eina röð: sú fyrsta er eigin útsending boðsins, ekki aukaatriði. Hver röð velur **Channel** og **Transmit preset**. **Add target** bætir við röð og **Remove target** eyðir einni — að fjarlægja síðustu röðina setur í staðinn nýja sjálfgefna röð í stað þess að tæma listann.

Tvö skilyrði hindra uppsetningu boðs:

- **Hnúturinn er ekki með stillt svæði.** Skjárinn sýnir aðeins *Set your radio's region before setting up a beacon.* Stilltu svæðið á **Stillingar → LoRa** fyrst.
- **Hnúturinn notar sérsniðnar LoRa-stillingar.** Boð auglýsir mótaldsforstillingu svo aðrir geti gengið í netið, þannig að hnútur með **Use Preset** slökkt hefur enga venjulega forstillingu til að bjóða. Í þessu ástandi er hægt að slökkva á **Broadcast a beacon** en ekki kveikja á því, og útsendingarstillingarnar eru lesaðeins. Að hlusta eftir boðum hefur engin áhrif.

Móttekin boð birtast sem kortin **Mesh invitations** á skjá Uppgötvunar. Hvert kort sýnir skilaboð sendanda ásamt boðinni rás, svæði, forstillingu og gæðum merkis, með þessum aðgerðum:

- **Join** — skipta yfir á boðna rás og forstillingu (stillir hnútinn aftur og endurræsir hann). Þegar boðið passar við núverandi tíðnirauf þína bætir aðgerðin **Add channel** rásinni við án endurræsingar.
- **Discover** — ræsa Uppgötvunarskönnun með boðnu forstillingunni svo þú getir kannað það mesh-net áður en þú gengur í það (sést aðeins þegar boðið býður forstillingu).
- **Dismiss** — hunsa boðið.

Rásir sem boð auglýsa birtast einnig í skönnunaruppsetningunni sem **Beacon channels** — veldu eina til að hafa hana með sem skönnunarmarkmið.

Boð í mesh-net sem hnúturinn þinn er þegar á er bælt: ekkert kort, engin tilkynning og engin færsla í **Beacon channels**. Rás telst þú þegar eiga aðeins þegar bæði heiti hennar og lykill passa við rás á hnútnum þínum — sama heiti með öðrum lykli er annað mesh-net, þannig að það boð nær samt til þín.

## Handvirk könnun

Eftirfarandi verkfæri eru aðgengileg hvenær sem er af hnútalistanum og upplýsingaskjám hnúta. Notaðu þau til að kanna tilteknar leiðir og byggja upp mynd af uppbyggingunni, samhliða eða í staðinn fyrir heila skönnun.

### Rakning leiðar

Rakning leiðar sýnir nákvæma leið sem skilaboð taka frá hnútnum þínum til hvers annars hnúts á mesh-netinu, sem gerir hana að fyrsta verkfærinu sem þú grípur til þegar þú villuleitar tengingavandamál.

#### Að keyra rakningu leiðar

1. Farðu í **Hnútar** og ýttu á hnútinn sem þú vilt rekja.
2. Á upplýsingaskjá hnútsins finnur þú **Traceroute** í hlutanum **Telemetry** og ýtir á beiðnihnappinn þess. Þegar niðurstaða berst opnar annar hnappur á sömu línu skrá rakningar leiðar, þar sem hvert stökk er skráð ásamt gæðum merkis þess.

#### Að lesa niðurstöðurnar

Niðurstaða rakningar leiðar lítur svona út:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Hver lína `⇊` milli tveggja hnúta er eitt endurvarpsstökk, og SNR á þeirri línu er gæði þess hluta eingöngu. Appið litar hana eftir afkóðunarmörkum forstillingarinnar sem er í notkun, ekki föstu gildi: græn yfir mörkunum, gul innan 5,5 dB undir þeim, appelsínugul innan 7,5 dB, og rauð fyrir neðan það. Mörkin eru −7,5 dB á Short Fast og batna um 2,5 dB fyrir hvert skref í dreifistuðli, þannig að þau eru −17,5 dB á Long Fast — sama SNR birtist öðruvísi á mismunandi forstillingum. Sjá [Merkismælir](signal-meter). Beiðni sem fær líka svar bætir við öðrum reit undir **Route traced back to us:**.

| Hvað á að leita að | Hvað það þýðir |
|------------------|---------------|
| Öll stökk sýna gott SNR (grænt) | Heilbrigð leið — skilaboð flæða áreiðanlega |
| Eitt stökk sýnir slæmt SNR (appelsínugult eða rautt) | Veikur tengill — þessi hluti endurvarpsins er viðkvæmur |
| Mörg stökk (4+) | Löng leið — íhugaðu að færa hnút til að stytta hana |
| Önnur leið við endurtekningu | Mesh-netið aðlagar sig — margar leiðir eru til, merki um varaleiðir |

Keyrðu rakningu leiðar nokkrum sinnum á nokkrum mínútum og bíddu eftir 10 sekúndna biðtímanum milli beiðna. Ef leiðin breytist hefur mesh-netið þitt varaleiðir, sem er merki um vel tengt net. Endurvarpi sem skráði sig ekki sjálfur í leiðina birtist sem **Unknown hop**.

#### Úrræðaleit með rakningu leiðar

- **No Response** — Rakning leiðar fékk ekkert svar til baka. Markhnúturinn gæti verið ótengdur, utan drægni eða á annarri rás. Athugaðu hvort báðir hnútar deila að minnsta kosti einni rás með sama dulkóðunarlykli.
- **Rate limited** — Hnúturinn þinn hafnaði beiðninni því hann sendir eina rakningu á 10 sekúndna fresti. Hringurinn á rakningarhnappinum telur niður þar til næsta beiðni er leyfð.
- **Traceroute times out** — Leiðin gæti verið of löng (fer yfir hop limit) eða endurvarpshnútur er í álagi. Prófaðu að hækka hop limit undir **Stillingar → LoRa**.
- **Cannot show traceroute map because the start or destination node has no position information** — Leiðin var rakin, en annar endinn hefur aldrei deilt staðsetningu.
- **Asymmetric paths** — Rakning frá A→B getur farið aðra leið en B→A. Þetta er eðlilegt — útbreiðsla útvarps er ekki alltaf samhverf.

### Upplýsingar um nágranna

Einingin Neighbor Info gerir hverjum hnút kleift að senda út lista yfir hnúta sem hann getur **heyrt beint** (eitt stökk). Þegar margir hnútar deila nágrannalistum sínum er hægt að setja saman kortlagningu á uppbyggingu alls mesh-netsins.

#### Að virkja Neighbor Info

1. Farðu í **Stillingar → Uppsetning einingar → Neighbor Info**.
2. Virkjaðu eininguna.
3. Stilltu **Update Interval**. Appið tekur við öllu sem þú slærð inn; fastbúnaðurinn framfylgir eigin lágmarki og endurstillir gildi undir því.
4. Kveiktu á **Transmit over LoRa**. Án þess fer nágrannalistinn þinn aðeins til MQTT og til þessa apps, aldrei út í loftið.

Þegar hún er virk og sendir yfir LoRa sendir hnúturinn þinn reglulega út nágrannalistann sinn. Aðrir hnútar með Neighbor Info virkt gera það sama.

#### Að skoða gögn um nágranna

- Opnaðu upplýsingaskjá hnúts og finndu **Neighbor Info** í hlutanum **Telemetry**. Línan birtist þegar appið hefur tekið á móti nágrannalista þess hnúts, eða meðan einingin Neighbor Info er kveikt á tengda hnútnum þínum. Beiðnihnappurinn biður hnútinn um nýjan lista og birtist aðeins meðan tengdi hnúturinn þinn hefur eininguna kveikta, því fastbúnaðurinn hendir upplýsingum um nágranna á hnút sem hefur hana slökkta. Skráarhnappurinn opnar [skrá Neighbor Info](node-metrics#neighbor-info) hnútsins.
- Hver færsla um nágranna sýnir hnútinn sem heyrðist beint og gæði merkis hans.
- Sameinaðu gögn um nágranna frá mörgum hnútum til að skilja alla uppbyggingu mesh-netsins.

> ℹ️ **Athugið:** Neighbor Info eykur notkun loftsins, því sérhver virkur hnútur sendir reglulega út nágrannalistann sinn. Fastbúnaðurinn samþykkir ekki bil styttra en 14400 sekúndur (4 klukkustundir) af þessari ástæðu; á annasömum mesh-netum skaltu láta það vera á sjálfgefnu 21600 sekúndunum eða hækka það enn frekar.

### Hnútalistinn sem uppgötvunartól

Sía og raðanir hnútalistans gera hann að sérstöku uppgötvunartóli.

#### Að finna nýja hnúta

- Raðaðu eftir **Last heard** til að sjá nýlega virkustu hnútana efst.
- Kveiktu á **Include unknown** til að sjá hnúta sem hafa birst á mesh-netinu en hafa ekki enn sent notandaupplýsingar — þetta eru oft nýkveiktir hnútar.

#### Að meta tengingu

- Raðaðu eftir **Hops away** til að sjá hvaða hnútar eru beint aðgengilegir (0 stökk) samanborið við þá sem eru endurvarpaðir.
- Raðaðu eftir **Distance** til að finna nálæga hnúta og staðfesta að þeir séu aðgengilegir.
- Notaðu **Exclude MQTT** til að einbeita þér að hnútum sem náðst er í yfir LoRa (ekki um netbrúna).

#### Úttekt á innviðum

- Slökktu á **Exclude infrastructure** til að sjá Router-, Router Late- og Client Base-hnúta.
- Athugaðu gæði merkis þeirra og síðast heyrt-tíma til að staðfesta að innviðahnútarnir þínir séu heilbrigðir.

Sjá [Hnútar](nodes) fyrir allar nánari upplýsingar um síu- og raðarvalkostina.

## Ráð við könnun á mesh-neti

- **Byrjaðu á rakningu leiðar** — hún gefur þér tafarlausar, nothæfar upplýsingar um tiltekna leið.
- **Kveiktu á Neighbor Info á lykilhnútum** — sérstaklega endurvarpa, til að byggja upp mynd af burðarásinni.
- **Skoðaðu kortið** — staðsetningar hnúta á [Kortinu](map-and-waypoints) ásamt merkjagögnum hjálpa þér að skilja hvers vegna sumir tenglar eru sterkir og aðrir veikir.
- **Berðu saman merki yfir tíma** — notaðu leiðbeiningarnar [Merkismælir](signal-meter) til að túlka SNR- og RSSI-gildi rétt.

## Tengd efni

- [Hnútar](nodes) — hnútalistinn sem þessar skannanir fylla
- [Kort og vegpunktar](map-and-waypoints) — sjáðu uppgötvaða hnúta landfræðilega
- [Merkismælir](signal-meter) — túlkaðu SNR og RSSI sem skönnunin skilar
- [Stillingar — Einingar og stjórnun](settings-module-admin) — stilltu einingarnar Mesh Beacon og Neighbor Info
- [Skilaboð og rásir](messages-and-channels) — gakktu í mesh-net sem þú fannst og byrjaðu að tala saman
