---
title: Hnútar
parent: Notendahandbók
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Hnútar

Skjárinn Hnútar sýnir alla hnúta sem sjást á mesh-netinu þínu.

## Listi yfir hnúta

Listinn yfir hnúta sýnir alla hnúta sem hnúturinn þinn hefur heyrt í, þar á meðal:
- **Nafn hnúts** — langa nafn hnútsins, eða birtingarnafnið sem þú gafst honum (sjá [Birtingarnöfn](#birtingarnöfn))
- **Stutt nafn** — 4 stafa auðkenni
- **Gæði merkis** — SNR, RSSI og lýsingarorð um gæðin, sýnt aðeins fyrir hnúta sem hnúturinn þinn heyrði beint. Í heildarútlitinu sýnir hnútur sem náðst er í gegnum endurvarpa hér fjölda stökka í staðinn; hnútur sem heyrst hefur aðeins um MQTT sýnir hvorugt
- **Síðast heyrður** — tími frá síðustu samskiptum
- **Fjarlægð** — áætluð fjarlægð (ef staðsetningar eru deildar)
- **Hæð** — hæð samkvæmt síðustu staðsetningu hnútsins, sýnd aðeins þegar sú staðsetning inniheldur hæð
- **Rafhlaða** — hleðslustig fjarhnútsins (ef fjarmælingar eru virkar)

### Að velja hvað listinn sýnir

Listinn hefur tvær þéttleikastillingar, stilltar undir **Stillingar → Útlit hnúta**. **Heildarútlit** sýnir alla reiti sem hnútur hefur skilað og felur þá sem hann hefur ekki skilað. **Þjappað** kemur fleiri hnútum á skjáinn og leyfir þér að velja reitina sjálf(ur) — **Rafmagn**, **Síðast heyrt (tími)**, **Síðast heyrt (hlutfallslegur tími)**, **Fjarlægð og stefna**, **Stökk í burtu**, **Merki (aðeins beint)**, **Rás** og **Tæki og hlutverk**. Rofinn **Umhverfismælingar** gildir fyrir báðar þéttleikastillingar. Forskoðun fyrir ofan rofana sýnir áhrifin áður en þú yfirgefur skjáinn.

### Auka gögn undir hnút

Aukalínan undir hverjum hnút hefur þrjá hluta, kveikt á undir **Stillingar → Útlit hnúta**:

- **Umhverfismælingar** — spenna og straumur frá skynjaranum (úr umhverfis- eða aflmælingarpakka; spennan við hliðina á hleðsluprósentunni er ekki endurtekin) efst, og allir veðurskynjarar fyrir neðan (hitastig, raki, þrýstingur, vindur, regn, birta, UV og fleiri). Hún tekur eins margar línur og þörf er á.
- **Auka tölfræði → Eter** — með stuttum merkimiðum (án þeirra þegar „Aðeins tákn“ er kveikt). Hnútur með fjölda stökka sýnir þau aðeins sem tákn, hægra megin á línunni „Stökk“, án aukalínu: nýtingu rásar og flutningstíma (fyrir aðra hnúta en þinn, því þinn sýnir þau þegar ofar) og hávaðagólfið (með LNA-leiðréttingu, ef hún er stillt).
- **Auka tölfræði → Pakkar** — sér lína hægra megin: TX, RX, B (slæmir), D (tvítekningar) og Áfr. (áframsendir).
- **Auka tölfræði → Vélbúnaður** — sér lína hægra megin: CPU, notað minni (RAM), flash og PSRAM, og styrkur Wi-Fi merkis hnútsins.

Allir þrír valkostir tölfræðinnar eru kveiktir sjálfgefið. Aðeins nýjustu gögnin úr pökkum hnútsins eru sýnd, án sögu og án beinna mælinga; ef síðasti pakki vantaði gildi er það tekið úr eldri pakka. Reitir sem hnútur sendir ekki eru faldir.

Birting: **Síður** (ein síða í einu; síðurnar skipta sér sjálfkrafa, og strok til vinstri eða hægri skiptir um síðu handvirkt og gerir sjálfvirka skiptingu hlé í smá stund) eða **Allt í einu**. Rofinn **Aðeins tákn (án merkimiða)** virkar óháð útlitinu og fjarlægir einnig skýringar stökka og rásar af hnútakortinu (í heildarútliti); hnappurinn (i) við hliðina útskýrir táknin. Forskoðunin í stillingunum endurspeglar alla rofana í einu.

### Stöðuvísar hnúta

| Vísir | Merking |
|-------|---------|
| Grænn tími „síðast heyrt“ | Hnúturinn heyrðist innan síðustu 2 klukkustunda |
| Venjulegur tími „síðast heyrt“ | Hnúturinn hefur ekki heyrst í meira en 2 klukkustundir |
| Appelsínugulur tími „síðast heyrt“ með yfirstrikuðu merkistákni | Ekki heyrst síðan LoRa-stillingar hnútsins þíns breyttust, svo ekki er hægt að ná í hann héðan |
| Yfirstrikað nafn | Hnútur sem þú hefur hunsað |
| ⭐ Uppáhald | Hnútur sem þú merktir sem uppáhald. |

Það er ekkert sérstakt „fjarverandi“ stig, en appelsínugula ástandið „ekki hægt að ná í“ gengur framar því græna: hnútur getur verið á netinu
og samt ekki verið hægt að ná í hann með núverandi stillingum. Hnútar sem aðeins eru þekktir yfir MQTT eru aldrei sýndir sem óaðgengilegir. Appelsínugula
ástandið krefst þess að hnútur þinn keyri fastbúnað 2.8.1 eða nýrri, fyrstu útgáfuna sem
tilkynnir hvaða hnúta hann hefur heyrt á núverandi LoRa-stillingum sínum.

### Litir rafhlöðu á listanum

Hleðslustig rafhlöðunnar á hnútalistanum er litað svo þú sjáir stöðu aflsins í fljótu bragði. Litirnir eru þeir sömu og annars staðar í appinu:

| Litur | Hleðslustig | Merking |
|-------|-------------|---------|
| Gull | 50% og meira (og ytra rafmagn) | Gott |
| Rauður | 20% til 49% | Sæmilegt: kominn tími til að hugsa um hleðslu |
| Fjólublár | minna en 20% | Lágt: hnúturinn gæti fljótlega dottið út af netinu |

Hnútur á ytra rafmagni (straumbreytir, sólarrafhlaða) birtist sem fullhlaðinn.

### Heilsa netsins og litir

Skjárinn **Heilsa netsins** sýnir hvernig allir hnútar standa sig í einu. Efst er hringur með hlutfalli hnúta í góðu ástandi, fjölda hnúta í hverju ástandi og hversu margir eru á netinu. Hver flipi (Rafmagn, Merki, Eter, Umhverfi, Tilföng, Umferð, Nágrannar) er með tákn í lit versta hnútsins á þeim flipa.

| Litur | Merking |
|-------|---------|
| Gull | Gott |
| Rauður | Sæmilegt |
| Fjólublár | Slæmt |
| Hvítt (svart á ljósu þema) | Mjög slæmt |
| Grátt | Engin gögn til að meta út frá |

Mörk á hverjum flipa:

- **Rafmagn**: gott: 50% eða meira, eða ytra rafmagn; sæmilegt: 20-49%; slæmt: 5-19%; mjög slæmt: minna en 5%.
- **Merki**: litur hnúts fylgir suðgólfi hans (noise floor), eftir LNA-leiðréttingu ef hún er stillt: gott undir -100 dBm; sæmilegt frá -100 til -90 dBm; slæmt frá -90 til -80 dBm; mjög slæmt frá -80 dBm og upp. Stóra talan á listanum er einmitt þetta suðgólf. SNR (á línuritum, í samantekt og skýrslu) er metið eins og á hnútalistanum, eftir forstillingu og stillingum útvarpsins, sjá [Hvernig merkismælir MT_SW virkar](signal-meter).
- **Eter** (nýting rásar): gott: undir 15%; sæmilegt: 15-25%; slæmt: 25-40%; mjög slæmt: 40% og meira.
- **Nágrannar**: gott: 3 eða fleiri; sæmilegt: 2; slæmt: 1; mjög slæmt: 0.
- **Umhverfi, tilföng, umferð**: engin litadómur; kortið sýnir hversu margir hnútar skila gögnum.

Hnappurinn **Aðeins vandamál** heldur aðeins eftir hnútum sem metnir eru slæmir eða mjög slæmir. Hnappurinn (i) í efstu stikunni minnir þig á þessa liti og mörk fyrir valda flipann.

Ef þú ýtir á hnút opnast nánari upplýsingar hans. Þar má sjá sömu gögn á fjóra vegu: **Lína** (með lituðum svæðum), **Mælir**, **Súlur** og **Hitakort**, og fyrir rafhlöðu, SNR og nýtingu rásar einnig rönd **Tími í hverju ástandi**. Táknið **Yfirlit** í efstu stikunni opnar heildaryfirlit netsins með gröfum; þú getur deilt því eða vistað það sem PDF, HTML-síðu, Markdown, texta eða CSV.

### Hlutverk hnúta

Hnúta má stilla með mismunandi hlutverkum sem hafa áhrif á hegðun þeirra á mesh-netinu:

| Hlutverk | Lýsing |
|----------|--------|
| Client | Venjulegur notendahnútur |
| Client Base | Meðhöndlar umferð frá uppáhaldshnútum sem Router Late forgang; alla aðra umferð sem Client |
| Client Mute | Tekur á móti en endursendir ekki |
| Client Hidden | Eins og Client Mute, auk þess að vera falinn á hnútalistanum |
| Router | Forgangsraðar áframsendingu skilaboða; er vakandi til að endurvarpa |
| Router Late | Innviðahnútur sem endursendir einu sinni, en aðeins eftir allar aðrar stillingar (veitir viðbótarþekju) |
| ~~Router Client~~ | ⚠️ **Úrelt** (fjarlægt í fastbúnaði 2.3.15) — ekki lengur hægt að velja; notaðu Router eða Client í staðinn |
| ~~Repeater~~ | ⚠️ **Úrelt** (fjarlægt í fastbúnaði 2.7.11) — ekki lengur hægt að velja; notaðu Router í staðinn |
| Tracker | Bjartsýnn fyrir staðsetningarskýrslur með reglulegu millibili |
| Sensor | Bjartsýnn fyrir skýrslur fjarmælinga |
| TAK | Vinnur með TAK-kerfum (sendir/tekur á móti CoT) |
| TAK Tracker | Aðeins staðsetningarskýrslur fyrir TAK |
| Lost and Found | Sendir staðsetningu sína á sjálfgefnu rásina sem textaskilaboð með reglulegu millibili, til að hjálpa við að endurheimta týndan hnút |

### Að velja hlutverk

Flestir notendur ættu að halda sjálfgefna hlutverkinu **Client**. Íhugaðu annað hlutverk þegar:

- **Router** — Þú ert með hnút á föstum, upphækkuðum stað með áreiðanlegu rafmagni (þakið, hæðarbrún). Routerar haldast vakandi stöðugt til að endurvarpa skilaboðum fyrir aðra og eru nauðsynlegir til að auka þekju mesh-netsins. Ekki nota Router á handhæga hnúta sem keyra á rafhlöðu.
- **Router Late** — Innviðahnútur sem endursendir pakka alltaf einu sinni en aðeins eftir að allar aðrar leiðingarstillingar hafa fengið sína röð. Veitir viðbótarþekju fyrir staðbundna hópa án þess að keppa við aðalrouterana.
- **Client Base** — Meðhöndlar umferð til/frá uppáhaldshnútum þínum með Router Late forgangi (svo skilaboðin fái aukna þekju við endursendingu) en annað sem Client.
- **Client Mute** — Þú vilt taka á móti umferð mesh-netsins en ekki leggja til við endursendingu. Gagnlegt fyrir hnúta sem eingöngu fylgjast með eða til að draga úr álagi á þéttbýlum svæðum.
- **Tracker** — Hnútur án eftirlits sem hefur þann eina tilgang að senda út GPS-staðsetningu sína (til dæmis farartæki, gæludýr eða eign). Sefur á milli sendinga til að spara rafhlöðu.
- **Sensor** — Hnútur án eftirlits sem skilar umhverfismælingum (hitastig, raka, loftgæðum). Svipuð orkunotkun og Tracker.
- **TAK / TAK Tracker** — Aðeins þörf ef unnið er með ATAK/WinTAK kerfum. Sjá [TAK-samþætting](tak) til að fá nánari upplýsingar.

> 💡 **Ábending:** Mesh-netið virkar best þegar flestir hnútar eru **Client** eða **Router**. Of margir Client Mute hnútar draga úr seiglu netsins; of margir Routerar á þéttu svæði geta valdið álagi. Gróf þumalputtaregla: einn Router fyrir hverja 5–10 Client á þínu svæði.

### Öryggisvísar

Hver hnútur ber eitt öryggistákn við hliðina á nafni sínu á hnútalistanum. Ýttu á það til að lesa hvað það merkir, og veldu **Sýna allar merkingar** í þeim glugga til að fá alla skýringuna. Nánari upplýsingaskjárinn sýnir sama ástand með orðum, sem línu **Öryggi** sem opnar sama glugga.

| Tákn | Merking | Sýnt fyrir |
|------|---------|------------|
| Manneskja með gátað skjöld (grænt) | **Staðfestur tengiliður** — þú staðfestir lykil þessa hnúts persónulega með því að skiptast á QR-kóðum tengiliða, þannig að auðkenni hans er staðfest. Sterkasta traustið sem listinn sýnir. Þinn eigin tengdi hnútur ber það líka | Hvaða útgáfu fastbúnaðar sem er |
| Hnútatákn með gátaðan skjöld (grænt) | **Undirritaður hnútur** — þessi hnútur undirritar útsendingar sínar með auðkennislykli sínum, þannig að auðkenni hans er samkvæmt yfir tíma, en þú hefur ekki staðfest hann persónulega. Á fastbúnaði 2.8 birtist táknið út frá útgáfunni einni saman, áður en nokkur undirrituð útsending hefur heyrst | Fastbúnaður 2.8 eða nýrri, og hver hnútur sem undirrituð útsending hans hefur verið staðfest af hnútnum þínum |
| 🔒 Lokaður lás (grænt) | **Almenn lykilsdulkóðun**: almennur lykill er til og passar, þannig að beinu skilaboðin til þessa hnúts eru dulkóðuð, nema þinn eigin hnútur sé með leyfi | Fastbúnaður eldri en 2.8, eða engin útgáfa tilkynnt |
| 🔓 Opinn lás (gult) | **Enginn almennur lykill**: enginn almennur lykill hefur borist fyrir þennan hnút, svo ekki er hægt að senda honum bein skilaboð nema þinn eigin hnútur sé með leyfi. Notaðu **Biðja um notandaupplýsingar** á síðu hnútsins til að biðja um einn | Fastbúnaður eldri en 2.8, eða engin útgáfa tilkynnt |
| Yfirstrikaður lykill (rautt) | **Misræmi almennra lykla** — annar lykill barst fyrir þennan hnút eftir að einn var vistaður. Athugaðu málið áður en þú treystir | Hvaða útgáfu fastbúnaðar sem er |

Sérhver hnútur á fastbúnaði 2.8 eða nýrri undirritar útsendingar sínar, þannig að á þeim fastbúnaði er undirritaða ástandið grunnlínan og læsin eru ekki sýnd.

Bein skilaboð nota lykilsdulkóðun með almennum lykli, þannig að hnúturinn þinn þarf almennan lykil hins hnútsins áður en hann getur sent slík skilaboð. Hann neitar sendingunni í stað þess að falla aftur á rásardulkóðun. Hnútur með leyfi (Ham) þarf engan lykil: hann dulkóðar aldrei, þannig að bein skilaboð hans fara ódulkóðuð, og aðeins hnútur með leyfi tekur við þeim. Lyklar berast innan upplýsinga hnútsins, og þess vegna losnar opni lásinn yfirleitt af sjálfu sér þegar heyrist almennilega frá þeim hnúti.

Misræmi skiptir aldrei út lyklinum sem þú átt þegar. Appið heldur fyrsta lyklinum sem var skráður og hafnar þeim nýja, eins og fastbúnaðurinn gerir, þannig að villandi eða óvinveitt upplýsingar hnúts geta ekki þagnarlega rofið dulkóðuð skilaboð til tengiliðar. Upplýsingasíða hnútsins sýnir báða lykla, **Almennur lykill á skrá** og **Nýr almennur lykill**; haltu inni hvorum sem er til að afrita hann.

Á fastbúnaði 2.8 er hnútanúmerið leitt af almenna lyklinum, en lykill sem gefur valið númer er auðvelt að búa til, þannig að samsvarandi númer sannar ekkert. Þegar báðir lyklar gefa hnútanúmerið segir viðvörunin það.

Berðu báða lyklana saman við eigandann áður en þú treystir öðrum hvorum. Fyrst þegar eigandinn staðfestir nýja lykilinn, til dæmis eftir endurstillingu hnúts á fastbúnaði eldri en 2.8, haltu inni hnútnum á meðan þú ert tengd(ur) við tækið þitt, veldu **Fjarlægja** og láttu hnútana tvo skiptast á lyklum aftur. Ef þú fjarlægir hann fyrr treystir hnúturinn þinn þeim lykli sem hann heyrir fyrst, sem gæti ekki verið lykill eigandans.

## Flýtiaðgerðir

Af hnútalistanum getur þú:
- **Ýtt** á hnút til að sjá upplýsingasíðu hans
- **Haldið inni** fyrir flýtiaðgerðir:
  - **Skilaboð**, til að opna bein skilaboð
  - **Stilla birtingarnafn**, til að gefa hnútnum [staðbundið nafn](#birtingarnöfn)
  - **Bæta í uppáhald** eða **Fjarlægja úr uppáhaldi**
  - **Þagga tilkynningar** eða **Hætta þöggun**, sem birtist aðeins þegar hnútur þinn hefur tilkynnt fastbúnað 2.7.18 eða nýrri
  - **Rekja leið**, sem sýnir **Rekja leið eftir** *N* **s** og er óvirkt í 10 sekúndur eftir hverja beiðni um rakningu leiðar
  - **Opna áttavita**, fyrir hnút með staðsetningu
  - **Opna mesh-sýn**, fyrir hnút með staðsetningu í síma sem styður [AR mesh-sýn](map-and-waypoints#sýn-ar-nets)
  - **Hunsa** eða **Fjarlægja úr hunsuðum**
  - **Fjarlægja**

Meðan hnútur er hunsaður eru aðgerðirnar uppáhald, skilaboð, rekja leið og fjarlægja óvirkar.

Ef þú heldur inni **þínum eigin hnúti** færð þú þess í stað sérvalmynd með aðeins þessum aðgerðum, og hver þeirra birtist aðeins meðan hnúturinn er tengdur:

- **Uppfæra stöðu** opnar skjá Notandastillinga með bendilinn þegar í reitnum Staðastexti. Það krefst fastbúnaðar 2.7.20 eða nýrri með Status Message einingunni með. Sjá [Stillingar — Tæki og notandi](settings-radio-user) fyrir reitinn sjálfan.
- **Breyta nafni** opnar [Stillingar — Tæki og notandi](settings-radio-user), þar sem þú breytir nafninu sem hnúturinn þinn sendir öllum.
- **Deila tengilið** opnar [tengiliðagluggann](#að-deila-tengilið), á fastbúnaði 2.6.8 eða nýrri.

## Að deila tengilið

Á upplýsingaskjá hnúts skaltu ýta á **Deila tengilið** til að búa til tengil og QR-kóða fyrir hnútinn. Úr sama glugga opnar **Deila tengli** deilingarvalmynd Android með QR-kóðanum sem mynd, svo sá sem þú sendir hana til geti skannað hana úr öðru tæki (á tölvu vistar **Vista QR-kóða** kóðann sem PNG í staðinn), **Skrifa á NFC-merki** vistar hann á skrifanlegt NFC-merki, og **Afrita** setur hann á klippiborðið. Meðan þessi gluggi er opinn og fyrir framan þig býður síminn líka sama tengil hvaða NFC-lesara sem er, þannig að einhver getur tekið tengiliðinn með því að leggja síma sinn að þínum án nokkurs merkis.

Ef þú deilir þínum eigin tengilið á þennan hátt er hann merktur sem persónulega staðfestur, þannig að sá sem flytur hann inn sér táknið **Staðfestur tengiliður** en ekki undirritaða táknið. Þegar þú deilir tengilið annars manns berst aðeins það sem appið þitt hafði þegar skráð um hann.

### Prentun nafnmiða

Á Android-síma með Bluetooth prentar **Prenta merkimiða** í sama glugga tengiliðinn sem nafnmiða á Niimbot D110 merkimiðaprentara með 12 mm sniðmerkimiðum, eða á Niimbot B1 með 50 mm breiðum sniðmerkimiðum. Miðinn ber QR-kóða tengiliðarins, stutt og langt nafn hans og hnútaauðkenni hans. Á D110 situr stutt nafn sem er eitt emoji hægra megin eins og nál, og langa nafnið verður stóra línan.

Prentarkið sýnir merkimiðann eins og hann verður prentaður. Veldu **Lengd merkimiða** til að passa við rúlluna: 30 mm eða 40 mm á D110, þar sem 40 mm merkimiði bætir við hausbandi, og 30 mm, 50 mm hringlaga eða 80 mm á B1. B1 prentar kort með hausbandi efst, nöfnin og hnútaauðkennið vinstra megin og QR-kóðann hægra megin; 80 mm kortið er það sama, bara stærra. Hringlaga merkimiði er með bandið efst, stutta nafnið fyrir ofan QR-kóðann og langa nafnið og hnútaauðkennið undir honum. Prentarkið raðar merkimiðanum fyrir D110 þar til B1 hefur verið tengdur, og frá þeim tíma fyrir síðast notaða prentarann. Kveiktu á prentaranum, lokaðu Niimbot appinu ef það er opið, og ýttu á prentarann þegar hann birtist undir **Prentari**, og síðan á **Prenta**. Appið man lengdina og prentarann, og tengist aftur við þann prentara næst þegar hann er kveiktur og prentarkið er opið. Prentarinn er með sína eigin Bluetooth-tengingu, þannig að hnúturinn þinn helst tengdur.

Langt nafn sem myndi gera QR-kóðann of þéttan til að hægt sé að skanna hann er stytt inni í kóðanum einum, ekki á merkimiðanum sjálfum. Nafn sem er of langt til að passa á merkimiðann er skorið með þremur punktum (…). Þegar prentarinn stöðvast segir prentarkið ástæðuna, til dæmis opið lok eða engir merkimiðar.

Til að bæta við tengilið annars manns skaltu nota innflutningshnappinn á hnútalistanum og velja **Skanna QR-kóða deilds tengiliðar**, **Skanna deilt tengilið með NFC** eða **Setja inn slóð deilds tengiliðar**. Appið biður þig að staðfesta með **Flytja inn deildan tengilið?**, og varar þig við þegar tengiliðurinn er þegar til hjá þér.

## Birtingarnöfn

Þú getur gefið hvaða hnúti sem er staðbundið birtingarnafn sem kemur í stað langa nafnsins á hnútalistanum, upplýsingum hnúta, skilaboðum, tilkynningum, kortum og græjunni fyrir rakningu hnúta. Stilltu það úr valmynd hnútsins sem opnast við langa ýtingu (**Stilla birtingarnafn**) eða úr kortinu **Birtingarnafn** í upplýsingum hnúta. Ef þú vistar tómt nafn er það hreinsað. Nöfn eru takmörkuð við 36 bæti af UTF-8, sama mörk og í Apple-appinu.

Auðkennismyndin sýnir alltaf stutta nafn hnútsins eins og það er sent út. Meðan birtingarnafn er stillt sýna upplýsingar hnúts langa nafnið eins og það er sent út í línunni **Langt nafn** undir nafninu, svo raunverulega nafnið sé áfram læsilegt.

Birtingarnöfn eru aðeins geymd í þessu tæki. Þau eru aldrei send yfir mesh-netið né afhent öðru forriti, þannig að QR-kóðar, deiling tengiliða, opnun staðsetningar í kortaforriti og útflutningur skilaboða, gagnagrunns hnúta og GPX nota allir raunverulega nafn hnútsins. Öryggisafrit forritsins innihalda birtingarnöfn, eins og glósur. Ef þú fjarlægir hnút fjarlægist birtingarnafn hans líka.

Þinn eigin hnútur getur líka haft birtingarnafn, af kortinu **Birtingarnafn**. Atriðið **Breyta nafni** í langri ýtingarvalmynd þíns eigin hnúts gerir hins vegar annað: það breytir nafninu sem hnúturinn þinn sendir öllum.

## Sía og raða

### Textaleit

Skrifaðu í reitinn **Sía** til að sía hnúta eftir löngu nafni, stuttu nafni, hnútaauðkenni (í hex eða aukastöfum) eða stöðutexta. Listinn uppfærist meðan þú skrifar, og línan fyrir ofan reitinn telur hnúta á netinu, þá sem sýndir eru og alla.

### Síurofar

Raðahnappurinn við enda leitarreitsins opnar valmynd með raðavalkostunum undir **Raða eftir** og þessum rofum undir **Sía eftir**.

| Sía | Lýsing |
|-----|--------|
| **Fela hnúta utan nets** | Sýna aðeins hnúta sem heyrðust innan síðustu 2 klukkustunda |
| **Sýna aðeins beina hnúta** | Sýna aðeins hnúta sem hnúturinn þinn heyrði beint yfir LoRa, án endurvarpa á milli. Hnútar sem heyrðust yfir MQTT eru sleppt |
| **Hafa með óþekkta** | Sýna hnúta sem hafa ekki sent notandaupplýsingar enn. **Kveikt sjálfgefið**, svo hnútur sem heyrðist áður en upplýsingarnar bárust sé áfram sýnilegur; þeir bera merki sem gefur til kynna að þeir séu ófullkomnir, og ekki er hægt að senda þeim bein skilaboð fyrr en notandaupplýsingar þeirra koma með almennan lykil, nema þinn eigin hnútur sé með leyfi, og þá tekur aðeins hnútur með leyfi við skilaboðunum |
| **Útiloka innviði** | Fela innviðahnúta með hlutverk (Router, Router Late, Client Base og eldri Repeater-hnúta) og alla hnúta sem ekki er hægt að senda skilaboð til, hvaða hlutverk sem þeir hafa |
| **Útiloka MQTT** | Fela hnúta sem aðeins heyrðust um MQTT-netbrúna |
| **Fela hnúta sem ekki hafa heyrst** | Fela hnúta sem hnúturinn þinn hefur ekki heyrt síðan LoRa-stillingar hans breyttust. Slökkt sjálfgefið, og gerir ekkert nema hnúturinn þinn keyri fastbúnað 2.8.1 eða nýrri |
| **Aðeins undirritaðir** | Sýna aðeins hnúta sem undirrituð útsending þeirra hefur raunverulega heyrst og verið staðfest af hnútnum þínum. Strangari en táknið: hnútur á 2.8 birtist sem undirritaður út frá útgáfu fastbúnaðar áður en undirrituð útsending berst, og tengiliður sem staðfestur var persónulega á eldri fastbúnaði er alls ekki undirritaður |
| **Aðeins dulkóðaðir** | Sýna hnúta með samsvarandi almennan lykil á skrá, lykilinn sem dulkóðuð bein skilaboð þurfa. Hnútur með misræmi lykla er útilokaður |
| **Sýna aðeins hunsaða hnúta** | Skipta listanum út fyrir hnútana sem þú hefur hunsað. Allir aðrir hnútar eru faldir meðan þetta er á, og borði birtist efst á listanum til að fara til baka |

### Hnútar sem ekki hafa heyrst á núverandi stillingum þínum

Þegar LoRa-stillingar hnútsins þíns breytast — önnur forstilling, svæði eða tíðnirauf — eru hnútar sem heyrðust undir gömlu stillingunum
enn á listanum en ekki er lengur hægt að ná í þá. Á fastbúnaði 2.8.1 eða nýrri merkir appið þá með appelsínugulum tíma „síðast heyrt“
og yfirstrikuðu merkistákni, og sýnir borða
efst á listanum: **N hnútar ekki heyrðir á núverandi LoRa-stillingum þínum**.
Talan sleppir uppáhaldshnútunum þínum, þínum eigin hnút og hnútum sem aðeins heyrðust yfir MQTT.

Borðinn býður upp á tvær aðgerðir:

- **Halda** lokar borðanum og skilur alla hnúta eftir á sínum stað. Appið man valið fyrir hvern þessara hnúta, þannig að borðinn kemur
  aðeins aftur fyrir hnúta sem þú hefur ekki haldið eftir. Hnútur sem þú hefur haldið eftir og hnúturinn þinn
  heyrir aftur er gleymdur, og er talinn aftur eftir síðari breytingu á stillingum.
- **Fjarlægja** biður þig um staðfestingu, og eyðir síðan öllum hnútunum sem borðinn taldi.

**Fjarlægja** er fjöldaeyðing og ekki er hægt að afturkalla hana, svo notaðu **Halda** ef þú býst við að skipta aftur yfir í gömlu stillingarnar.
Fjarlægðir hnútar birtast aftur ef hnúturinn þinn heyrir í þeim aftur.

Rofinn **Fela hnúta sem ekki hafa heyrst** gerir sömu felingu án þess að eyða neinu.

### Raðarvalkostir

| Röð | Lýsing |
|-----|--------|
| **Síðast heyrt** | Nýlega heyrðir hnútar fyrst |
| **A-Ö** | Raðað eftir löngu nafni hnúts |
| **Fjarlægð** | Næstu hnútar fyrst (krefst deilingar staðsetningar) |
| **Stökk í burtu** | Fæstir endurvarpastökk fyrst |
| **Rás** | Raðað eftir vísitölu rásar |
| **um MQTT** | Raðað eftir MQTT og hnúturinn heyrðist |
| **um uppáhald** (sjálfgefið) | Uppáhaldshnútar fyrst, svo hinir |

## Hnútar eftir stökki

Ýttu á súlurittstáknið fyrir stökk í efri stiku hnútalistans til að opna **Hnútar eftir stökki**, súluríti yfir hversu margir hnútar eru á hverri fjarlægð í stökkum (0 = beint, 1 = einn endurvarpi í burtu, og svo framvegis). Síaðu ritið við tímabil síðast heyrt — **Allt**, **1 klukkustund**, **8 klukkustundir** eða **24 klst** — til að bera síðustu klukkustundina saman við lengra tímabil og meta hversu annasamt og dreift staðbundna mesh-netið þitt er.

## Upplýsingar um hnút

Ef þú ýtir á hnút opnast nákvæm sýn með ítarlegum upplýsingum. Sjá [Mælikvarðar hnúta](node-metrics) fyrir allar nánari upplýsingar um mælikvarða og fjarmælingar.

Gæði merkis eru metin út frá mótaldsforstillingunni þinni. Sama SNR getur verið gott á forstillingu með langdrægni og slæmt á hraðari forstillingu. SNR-litir rakningar leiðar og upplýsinga um nágranna nota þá forstillingu líka. RSSI-texti hefur sína eigin styrkliti; hann hefur aðeins áhrif á gæðamatið þegar hávaðagólfsmæling er einnig til staðar.

Kortið Upplýsingar ber stutt nafn hnútsins, hlutverk, stöðutexta, auðkenni, tímann síðast heyrt, stökk í burtu, keyrslutíma, SNR og RSSI, flutningsleiðina sem hann heyrðist síðast um, stöðu sína **Öryggi** og almenna lykil sinn:

![Hluti upplýsinga um hnút](../../assets/screenshots/nodes_detail_section.png)

Innbyggðir stöðuvísar sýna helstu mælikvarða í fljótu bragði:

| Vísir | Skjámynd |
|-----------|------------|
| Gæði merkis | ![Merki](../../assets/screenshots/nodes_signal_info.png) |
| Hleðslustig rafhlöðu | ![Rafhlaða](../../assets/screenshots/nodes_battery_info.png) |
| Fjöldi stökka | ![Stökk](../../assets/screenshots/nodes_hops_info.png) |
| Síðast heyrt | ![Síðast heyrt](../../assets/screenshots/nodes_last_heard.png) |
| Fjarlægð | ![Fjarlægð](../../assets/screenshots/nodes_distance_info.png) |

### Staða stuðnings við vélbúnað

Þegar vélbúnaður hnúts er þekktur nefnir upplýsingasýnin tækið og merkir stöðu stuðningsins, tekna úr tækjaskrá upprunalega verkefnisins en ekki úr appinu:

| Merki | Merking |
| --- | --- |
| Rósetta (grænt) | **Stutt** — vélbúnaður sem upprunalega verkefnið styður virkt |
| Skiptilykill (ljósblátt) | **Óháður vélbúnaður framleiðanda** — smíðaður og prófaður af óháðum framleiðanda, sýndur sem sérstakt þrep hvort sem verkefnið hefur kynnt hann eða ekki |
| Óstaðfest (rautt) | **Stutt af samfélaginu** — vélbúnaður sem verkefnið styður ekki virkt, þar á meðal eldri borð |

Merkimiðinn fylgir alltaf merkinu, þannig að stöðunni er aldrei miðlað með lit einum saman.

### 3D-líkan af tæki

Þegar vefsmiðjan Meshtastic er með þrívíddarlíkan af vélbúnaði hnútsins fylgir mynd tækisins á upplýsingaskjánum 3D-merki. Ýttu á það til að opna líkanið á öllum skjánum, þar sem hægt er að snúa því með því að draga. Í Google Play útgáfum setur **Skoða í þínu rými** líkanið á raunverulegan flöt í réttri stærð í gegnum ARCore, og á Android 10 og nýrri vistar lokarahnappurinn sýnina í Pictures/MT_SW. FOSS- og skjáborðsútgáfur sýna líkanið án AR-sýnarinnar.

Einnig má snúa líkaninu í vafranum og á iPhone og iPad, líka án AR-sýnar.

Bananahnappurinn (**Banani til samanburðar**) setur banana í réttri stærð við hlið tækisins, bæði í líkanaskoðaranum og í AR-sýninni. Bananinn er 185 mm (7,3 tommur) á hæð, svo hann sýnir hversu stórt tækið er. Hann er óvirkur í hvert skipti sem þú opnar líkanið.

### Tenglar á tæki („Mig langar í eitt“)

Þegar vélbúnaður hnúts er þekktur sýnir upplýsingasýnin fellanlegan hluta **„Mig langar í eitt“** með tenglum á staði þar sem hægt er að kaupa tækið eða fræðast meira um það: vörusíðu framleiðandans, afbrigði vörunnar og svæðisbundnar sölusíður (svo sem AliExpress, Amazon og studdir söluaðilar), síaðar eftir landinu þínu. Hver tengill opnast í gegnum endurbeiningarþjónustuna `msh.to`. Tæki án samsvarandi tengla sýna ekki hlutann.

Heildarskrá yfir alla tengla sem hægt er að fletta í er einnig aðgengileg undir **Stillingar → Tenglar á tæki**. Atriðið er falið meðan þú hefur Stillingar opnar fyrir fjarhnút.

Sumir þessara tengla eru samstarfstenglar. Báðir staðir segja það fyrir ofan tenglana: vöru tenglar geta verið samstarfstenglar, og kaup geta fært Meshtastic þóknun.

### Fjarskel

**Opna flugstöð**, á kortinu **Stjórnun** hnútsins, opnar skel á Linux-hnúti sem keyrir `meshtasticd` 2.8.2 eða nýrri, flutta yfir mesh-netið. Hnúturinn tekur aðeins við henni frá hnút sem almenni lykillinn er á listanum **Öryggi → Stjórnunarlykill**, sami listinn og fjarstjórnun notar. Skelin er óvirk nema rekstraraðili hnútsins kveiki á henni, með `DMShell: true` undir `Security` í `config.yaml` hans. Appið ræsir þá stjórnunarlotu fyrst ef hún er ekki til staðar, og titill kortsins sýnir hvort hún er virk. Röðin getur birst á hvaða `meshtasticd` hnút sem er áður en appið þekkir útgáfu fastbúnaðar hans; eldri hnútur hafnar skelinni þegar hún opnast. Flugstöðin tekur allan gluggann. Ef hnúturinn svarar aldrei segir skjárinn það eftir eina mínútu; hnútur með slökkta skel svarar engu.

Mesh-netið flytur nokkur hundruð bæti á sekúndu, og flugstöðin er smíðuð með það í huga:

- Þegar hnúturinn hefur endurvarpað fyrsta stafnum í línu birtist það sem þú skrifar **undirstrikað** við bendilinn þar til hnúturinn endurvarpar því. Í skipun sem endurvarpar ekki, eins og lykilorði, sést ekkert af því sem þú skrifar; í línuham felur skipanareiturinn textann og heldur honum úr sögunni.
- Undirtitillinn sýnir mælda umferðartímann. Þegar hnúturinn hættir að svara sýnir lína efst í flugstöðinni hversu langt er síðan hann heyrðist síðast.
- Tvær raðir aukatakka gefa **ESC**, **TAB**, örvar, **HOME**, **END**, **PGUP** og **PGDN**. **CTRL** og **ALT** eru límd: ýttu einu sinni til að beita á næsta takka, tvisvar til að læsa, og í þriðja sinn til að losa. **CTRL** og síðan **c** stöðvar skipun sem er í gangi. Ctrl og Alt á vélrænu lyklaborði virka eins og venjulega.
- **Línuhamur**, í valmyndinni **⋮**, gefur þér skipanareit: hver skipun er send í einni sendingu, **↑** og **↓** kalla fram fyrri skipanir án þess að spyrja hnútinn, og flísar bjóða algengar skipanir fyrir `meshtasticd` hýsil. Þetta er ódýrasta leiðin til að nota skelina á annasömu mesh-neti.
- Valmyndin **⋮** límir líka inn úr klippiborðinu og breytir textastærð.

Litir, framvinduræmur og `clear` birtast eins og í venjulegri skjáborðsflugstöð. Forrit á öllum skjánum eins og `vi` eða `top` teikna allan skjáinn upp aftur við hvern takka, sem mesh-netið ber ekki, svo flugstöðin sýnir tilkynningu í staðinn.

## Þegar engir hnútar birtast

Listinn er tómur þar til hnúturinn þinn heyrir í öðrum hnúti.

- **Ekkert tæki tengt** — appið er ekki tengt við hnút. Sjá [Tengingar](connections).
- **Leit að hnútum** — hnúturinn er tengdur og hlustar, en ekkert hefur borist enn. Athugaðu hvort svæði hans og mótaldsforstilling passa við mesh-netið í kringum þig, og láttu **Hafa með óþekkta** vera kveikt svo hnútur sem hefur ekki enn sent nafnið sitt birtist samt. Sjá [Stillingar — Tæki og notandi](settings-radio-user).
- Hnútur sem þú átt von á vantar — athugaðu síurofana. **Sýna aðeins beina hnúta**, **Útiloka MQTT** og **Útiloka innviði** fela hver um sig heilan flokk hnúta.

## Tengd efni

- [Mælikvarðar hnúta](node-metrics) — ítarleg fjarmælingamælaborð fyrir hvern hnút
- [Skilaboð og rásir](messages-and-channels) — sendu beint skilaboð til hnúts
- [Kort og vegpunktar](map-and-waypoints) — sjáðu staðsetningar hnúta á korti
- [Staðbundin uppgötvun mesh-nets](discovery) — rakning leiðar og upplýsingar um nágranna til að kanna tengingar netsins
- [Merkismælir](signal-meter) — skildu hvað merkjastikurnar þýða
