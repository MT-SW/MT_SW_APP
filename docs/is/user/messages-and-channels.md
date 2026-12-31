---
title: Skilaboð og rásir
parent: Notendahandbók
nav_order: 3
last_updated: 2026-12-30
description: Sendu og taktu á móti skilaboðum, stjórnaðu rásum, stilltu dulkóðun, leitaðu í samtölum, og notaðu skyndispjall, viðbrögð og aðgerðir skilaboða.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Skilaboð og rásir

MT_SW styður tvo samskiptahætti: **útsend á rásum** og **bein skilaboð**.

## Rásir

Rásir eru sameiginlegir samskiptahópar. Allir hnútar sem eru stilltir með sama rásarlykli geta lesið og sent skilaboð á þeirri rás.

### Sjálfgefin rás

Sérhver mesh-hnútur kemur með sjálfgefinni **LongFast**-rás. Hún er dulkóðuð með þekktum sjálfgefnum lykli, svo hver sem er á sömu forstillingu getur lesið hana.

### Öryggi rása

Hver rás er með lástákn sem sýnir hversu vel hún er vernduð. Ýttu á táknið til að sjá sömu skýringu inni í forritinu.

| Tákn | Hvað það þýðir |
|------|---------------|
| Grænn lokaður lás | Rásin er örugglega dulkóðuð, með annaðhvort 128 bita eða 256 bita AES-lykli. |
| Gulur opinn lás | Rásin er ekki örugglega dulkóðuð — hún notar engan lykil, eða þekktan eins bæts lykil — og hún ber ekki nákvæma staðsetningu. |
| Rauður opinn lás | Ekki örugglega dulkóðuð, og rásin ber nákvæm staðsetningargögn. |
| Rauður opinn lás með aðvörunarmerki | Ekki örugglega dulkóðuð, ber nákvæm staðsetningargögn, og sendir þau gögn á netið um MQTT. |

Lengd lykilsins eitt og sér breytir ekki tákninu: 128 bita lykill og 256 bita lykill sýna báðir græna lásinn.

> 🔒 **Öryggi:** Stilltu alltaf einstakan PSK fyrir einkasamskipti. Sjálfgefna rásin er viljandi opin svo nýir notendur geti fundið netið — en þú ættir að búa til sérstaka dulkóðaða rás fyrir allt viðkvæmt.

### Bæta við rás

1. Tengstu við hnútinn þinn. Línan **Rásir** er áfram grá þar til forritið er tengt — sjá [Tengingar](connections).
2. Farðu í **Stillingar**, og ýttu síðan á **Rásir** undir **Stillingar**.
3. Ýttu á **+**-hnappinn til að bæta við rás. Ritillinn opnast á nýju færslunni.
4. Stilltu heiti rásarinnar og **PSK**, og veldu hvort rásin notar MQTT-upphleðslu og -niðurhal. Þegar þú nefnir nýja rás býr forritið til nýjan 256 bita lykil fyrir þig; endurnýjunartáknið við hliðina á **PSK** býr til annan.
5. Ýttu á **Vista** til að loka ritlinum. Breytingin er enn aðeins í símanum þínum.
6. Ýttu á **Senda** neðst á rásalistanum til að skrifa breytingarnar í hnútinn. **Hætta við**, eða að fara af skjánum án þess að ýta á **Senda**, hendir þeim.
7. Valfrjálst: deildu rásunum með þeim sem þurfa aðgang — sjá [Deila og flytja inn rásir](#deila-og-flytja-inn-rásir).

Með því að ýta á rás sem er til opnast sami ritill, þar sem þú getur breytt heitinu, PSK, MQTT-upphleðslu og -niðurhali, og nákvæmni staðsetningar. Á rás sem er ekki örugglega dulkóðuð er **Nákvæm staðsetning** óvirk og nákvæmnisrennan stoppar við 15 bita. Á fastbúnaði 2.7.13 eða nýrri hefur ritillinn líka **Þagga á tæki**, fyrir þinn eigin hnút og um fjarstjórnun stjórnanda. Það þaggar hljóðmerki rásarinnar, ljósdíóðu og skjáviðvaranir á tækinu, og tilkynningar hennar í öllum forritum sem eru tengd við það, nema mikilvæga viðvörun eða skilaboð sem nefna þig. Skilaboð með bjöllutákni kveikja samt á bjölluviðvörunum tækisins, ef þær eru kveiktar. Á flipanum **Skilaboð** sýnir slík rás þöggunartáknið, og valmyndin **Þagga tilkynningar** segir að hún sé þögguð á tækinu. Deilt rásarkóði flytur aldrei þöggun, og innflutningur heldur þöggunum sem forritið las síðast af hnútnum þínum. Sérhver breyting á þessum skjá — að bæta við, breyta, eyða eða draga rás í nýja röð — bíður eftir **Senda** á sama hátt.

### Deila og flytja inn rásir

Á skjánum **Rásir** ýtirðu á **Deila rásum** til að sýna QR-kóða og tengil fyrir rásirnar á hnútnum þínum. Á Android fylgir QR-kóðinn líka sem mynd þegar tengillinn er deildur. Á tölvu vistar **Vista QR-kóða** kóðann sem PNG, eins og gert er í vafra sem getur ekki deilt texta. Veldu hvað kóðinn gerir á hnút hinnar manneskjunnar áður en þú afhendir hann:

- **Skipta út** yfirskrifar hverja rás á hnútnum hennar með þínum og setur þínar LoRa-stillingar.
- **Bæta við** heldur rásum og LoRa-stillingum hennar og bætir þínum við.

Á Android-síma með Bluetooth prentar **Prenta miða** í þeim glugga kóðann sem rásarmiða á Niimbot D110 eða B1 merkjaprentara, á sama hátt og [tengiliður er prentaður sem nafnspjald](nodes#prentun-nafnmiða). Miðinn nefnir fyrstu rásina, svæði hennar og forstillingu, og segir hvort skönnun hans bætir við rásum eða skiptir þeim út. Ef QR-kóði fyrir sett af rásum er of þéttur til að skanna af miðanum er hann ekki prentaður; deildu færri rásum til að prenta.

Til að taka á móti rásum annars fólks notarðu innflutningshnappinn á sama skjá: **Skanna deildan rásar-QR-kóða**, **Setja inn vefslóð deildra rása**, eða, á síma með NFC, **Skanna deilda rás um NFC**. Glugginn **Flytja inn rásir** listar rásirnar sem koma inn. Kóði sem gerður var með **Skipta út** opnast með **Skipta út** valið, kóði sem gerður var með **Bæta við** býður aðeins **Bæta við**, og valið **Skipta út** og **Bæta við** velur aðeins ham: ekkert breytist á hnútnum þínum fyrr en þú ýtir á **Skipta út rásum** eða **Bæta við rásum**. Rás sem sendir skilaboð til eða frá MQTT, eða deilir staðsetningunni þinni, segir það á línunni sinni.

- **Skipta út** fjarlægir rásirnar á hnútnum þínum, og listar síðan allar LoRa-stillingar sem breytast. Breytingar á sendingu og móttöku, eins og að slökkva á sendingu, koma fyrst í sínum eigin hópi.
- **Bæta við** heldur rásum og LoRa-stillingum hnútsins þíns, leyfir þér að velja þær innkomnu rásir sem þú vilt, og sýnir hversu margir rásarpláss eru í notkun. Ef valið passar ekki, segir lína hversu margar nýjar rásir á að afhaka. Aðeins þegar hnúturinn þinn er fullur geturðu afhakað rás sem er þegar á honum til að búa til pláss, og þá segir rauð lína hversu margar af þínum rásum verða fjarlægðar. Innkomin rás sem hefur sama heiti og ein af þínum, en annan lykil, er merkt á línunni sinni.

Titillinn og hnapparnir **Hætta við** og staðfesting eru áfram sýnilegir meðan listinn flettist. Ef innflutningurinn mistekst, til dæmis vegna þess að hnúturinn aftengdist, segir skilaboð það með hnappinum **Reyna aftur**. Þar til forritið hefur lesið rásir hnútsins þíns segir glugginn það og hvorugur staðfestingarhnappurinn er virkur.

Rásartengill sem er deildur í MT_SW úr öðru forriti, einn og sér, opnar sama glugga **Flytja inn rásir**. Annar deilda texti opnast sem skilaboð til að senda.

### Geymdar rásir

Samtal tilheyrir rásinni sem það var haldið á, ekki þeirri rauf sem rásin tók. Þegar rás fer af hnútnum þínum — þú skannar aðra rásar-QR, skiptir um lykil rásar, eða skiptir um mótaldsforstillingu — er samtalinu **geymt** í stað þess að vera eytt eða sameinað því sem tekur raufina.

Geymt samtal:

- er áfram á listanum **Rásir** undir heiti rásarinnar sem hún hafði, fyrir neðan rásirnar á hnútnum þínum, merkt með sögutákni;
- heldur allri skilaboðasögunni sinni, sem er leitanleg eins og venjulega;
- er aðeins lesanlegt — þú getur ekki sent, svarað eða brugðist við, því rásin er ekki lengur á hnútnum til að senda á, og hún er ekki boðin sem deilingarmarkmið;
- kemur sjálfkrafa aftur ef þú bætir þeirri nákvæmu rás aftur við, og færir skilaboðin aftur í lifandi raufina.

Breyting á mótaldsforstillingu geymir rásina líka: forstillingin er hluti af auðkenni sjálfgefinnar rásar, svo **LongFast** og **MediumFast** eru ólíkar rásir þótt hvorki heiti né lykill hafi breyst. Breyting á svæði eingöngu geymir ekkert.

Til að eyða geymdu samtali fyrir fullt og allt, strjúktu því til vinstri á samtalalistanum, eða haltu inni og eyddu því úr aðgerðastikunni.

## Bein skilaboð

Bein skilaboð (DM) fara til eins tiltekins hnúts. Þegar báðir hnútar hafa opinberu lyklana hvors annars dulkóðar hnúturinn þinn skilaboðin með opinbera lyklinum hins hnútsins, svo enginn annar á netinu getur lesið þau — ekki einu sinni hnútar sem deila rásinni þinni. Leyfishafa- (Ham) hnútur dulkóðar aldrei: bein skilaboð hans fara út ódulkóðuð, læsileg öllum innan drægis, og aðeins leyfishafa-hnútur tekur við þeim.

Nema hnúturinn þinn sé með leyfi verður hann að hafa opinbera lykil hins hnútsins áður en hann getur sent bein skilaboð. Lyklar berast inni í hnútaupplýsingum, sem hnútar senda út reglulega, svo lykillinn kemur venjulega sjálfur þegar þú hefur heyrt í þeim hnúti. Þar til hann kemur neitar hnútur sem á sitt eigið lyklapar — sjálfgefið — sendingunni í stað þess að falla aftur á rásardulkóðun, og skilaboðið sýnir **Lykill viðtakanda ekki tiltækur**.

Samtal með opinberum lykli er með dulkóðunartákn í efstu stikunni. Grænn lokaður lás þýðir að beinu skilaboðin eru varin með opinberri dulkóðun; rauður lykill með striki yfir þýðir að opinberi lykill hnútsins breyttist og samsvarar ekki lengur þeim sem hnúturinn þinn geymdi. Ýttu á táknið fyrir nánari upplýsingar. Þetta tákn lýsir dulkóðun samtalsins, svo það heldur læsunum á öllum fastbúnaðarútgáfum í stað þess að sýna undirrituð eða staðfest merki úr hnútalistanum. Svar sem kemur dulkóðað með rásarlykli í stað opinberrar dulkóðunar er áfram í sama samtali og ber gulan opinn lás við hliðina á merkjaupplýsingunum; hver sem hefur þann rásarlykil getur lesið það. Ýttu lengi á skilaboðin til að sjá upplýsingarnar.

### Senda bein skilaboð

1. Opnaðu flipann **Skilaboð** og veldu samtal, eða haltu inni hnúti á hnútalistanum og veldu **Skilaboð**.
2. Skrifaðu skilaboðin þín og ýttu á **Senda**.

Á lyklaborði tækisins sendir Enter skilaboðin og Shift+Enter byrjar nýja línu. Enter-takkinn á skjályklaborðinu byrjar alltaf nýja línu.

### Stjórna samtalalistanum

Flipinn **Skilaboð** listar samtölin þín. Hver lína sýnir það sem þú þarft í fljótu bragði, og þú getur brugðist við henni beint:

- **Ósent drög lifa áfram.** Skrifaðu í samtal og farðu án þess að senda, og textinn er ennþá þar þegar þú kemur aftur. Línan sýnir hann sem `Draft: …` í stað síðasta skilaboðs — ósent drög er það sem línan bíður eftir *þér* með.
- **Ólesið merki.** Fjöldi situr á línunni þar til þú opnar samtalið.
- **Strjúktu til hægri til að þagga** (strjúktu aftur til að hætta þögn) og **strjúktu til vinstri til að eyða**. Strok þaggar þar til þú hættir þögn. Eyðing spyr fyrst; þögn sýnir smáskilaboð með **Afturkalla**. Þessar þagganir eru símans eigin; rás sem er þögguð á tækinu helst þögguð þar til þú slekkur á **Þagga á tæki** í [ritli rásarinnar](#bæta-við-rás).
- **Haltu inni til að velja** eitt eða fleiri samtöl, og notaðu síðan aðgerðastikuna til að **Festa**, **Merkja ólesið**, þagga eða eyða þeim saman. Þögnin á aðgerðastikunni opnar **Þagga tilkynningar**, þar sem þú velur **8 klukkustundir**, **1 viku**, eða **Alltaf**, eða **Hætta þögn**. Þegar öll völdu samtölin eru þegar fest verður **Festa** að **Losa**. Fest samtöl bera festingarmerki og færast efst í **sinn eigin hluta**.
- **(i)-táknið efst á listanum** opnar stutta leiðbeiningu: hvað ýtt, haldið inni og strok gera, hvernig á að þagga, og hvað merkin um afhendingu þýða.
- **Lengdir þagnar eru eins alls staðar:** 1 klukkustund, 24 klukkustundir, 2 dagar, 1 vika, 2 vikur, 1 mánuður eða alltaf (einkaspjall, rásir og tæki á rás). Eldri 8 klukkustunda þagnir virka þar til þær renna út. Þögguð skilaboð eru samt vistuð; það er aðeins tilkynningum og hljóði sem er slökkt á.
- **Listinn skiptist í Rásir og Bein skilaboð**, hvor með samanfellanlegum haus og raðað hvor í sínu lagi — svo fest bein skilaboð færist upp innan eigin hluta, ekki fyrir ofan hluta Rása.

### Samtalsbólur

Á Android 11 og nýrra er hægt að opna skilaboðatilkynningu sem fljótandi **bólu** sem situr ofan á því sem þú ert að gera. Ýttu á bólutáknið á tilkynningunni til að hækka samtal; Android man valið fyrir hvert samtal, og stillingar bóla í kerfinu ráða því hvort þær eru boðnar yfirleitt.

### Stöður skilaboða

Stöðumerki birtist aðeins undir **þínum eigin** útsendum skilaboðum (innkomin skilaboð frá öðrum sýna ekkert stöðumerki):

| Staða | Merking |
|-------|---------|
| Sendi... | Sett í biðröð eða þegar afhent hnútnum þínum, ekki enn afgreitt á hvorn veg sem er. Báðir áfangar deila þessum texta, en táknið og liturinn breytast eftir framvindu — gult upphleðsluský meðan beðið er í röð, blör ör þegar hnúturinn þinn hefur það |
| Afhent viðtakanda | Staðfesting barst til baka fyrir bein skilaboð |
| Afhent viðtakanda · sannað | Sterkasta staðfestingin. Staðfestingin bar sönnun sem aðeins viðtakandinn gat búið til. Krefst fastbúnaðar 2.8.1 eða nýrri |
| Sönnun afhendingar mistókst | Eitthvað staðfesti skilaboðin án lykilsins sem aðeins viðtakandinn hefur, svo staðfestingin sýnir ekki að viðtakandinn fékk þau |
| Afhent á netið | Fyrir útsend á rás náðu skilaboðin netinu (útsend hafa enga staðfestingu fyrir hvern viðtakanda) |
| Endursent, ekki staðfest af viðtakanda | Fyrir bein skilaboð, sýnt í viðvörunarlit — skilaboðin voru endursend en engin staðfesting hefur borist til baka enn |
| Beini um SF++-keðju… | Verið er að beina/buffera í gegnum Store & Forward Plus Plus-keðjuna |
| Staðfest á SF++-keðju | Staðfest afhent um SF++-keðjuna |
| Villa | Afhending mistókst — ýttu á stöðuna fyrir nákvæma ástæðu (sjá [Villur við afhendingu](#villur-við-afhendingu)) |

Ýttu á stöðuna undir hverjum skilaboðum sem þú sendir til að opna upplýsingar um afhendingu. Fyrir skilaboð sem mistókust, eða bein skilaboð merkt **Endursent, ekki staðfest af viðtakanda**, veldu **Senda aftur** til að senda þau aftur. Skilaboðin halda sínum stað í samtalinu og staðan byrjar upp á nýtt. **Senda aftur** er ekki boðið fyrir **Rás/lykill passar ekki** eða **Skilaboðin eru of stór til að senda**, sem önnur tilraun getur ekki lagað, né í geymdu samtali.

Sami gluggi nefnir hnútinn sem endursendi: fyrir skilaboð á rás hnútinn sem endursendi þau, og fyrir bein skilaboð hnútinn sem endursendi staðfestinguna til baka, eins og **Staðfesting endursend af Ridge (0x5A)**. Pakki ber aðeins síðasta bætið af hnútaauðkenni endursendanda, svo nafnið er besta samsvörun forritsins meðal hnútanna sem það þekkir og getur verið rangt. Engin lína birtist þegar enginn endursendandi var skráður, þegar staðfestingin kom beint frá viðtakandanum, eða þegar hnúturinn þinn fékk hana um MQTT. Staðfesting sem fór yfir MQTT-brú og náði síðan hnútnum þínum um LoRa nefnir síðasta LoRa-endursendanda hennar, ef hnúturinn þinn keyrir fastbúnað 2.7.5 eða nýrri.

### Villur við afhendingu

Þegar skilaboð ná ekki til skila sýnir villumerkið hvað fór úrskeiðis:

| Villa | Merking | Hvað á að gera |
|-------|---------|------------|
| Engin leið | Engin leið er til hnútsins sem á að fá skilaboðin | Viðtakandinn gæti verið án nettengingar eða utan drægis netsins. Reyndu síðar eða færðu þig nær. |
| Ekkert útvarpstengi | Ekkert útvarpstengi tiltækt til að senda | Athugaðu að hnúturinn þinn sé tengdur og tiltækur. |
| Tókst ekki að senda á netið | Endurtilraunir búnar. Sami merkimiði nær yfir þrjár undirliggjandi orsakir — endursendandi hafnar (NAK), venjuleg tímamörk og uppgefin endursendingar. Skilaboð sem endursendandi hefur þegar staðfest halda **Afhent á netið** eða **Endursent, ekki staðfest af viðtakanda** þegar endursendingarnar klárast | Færðu þig nær, bættu merkið, eða bíddu eftir betri aðstæðum. Ýttu á villuna fyrir nákvæma orsök. |
| Takmarkað | Netið hægir á þér vegna þess að þú sendir of hratt | Bíddu áður en þú sendir aftur. |
| Ekki heimilt | Viðtakandinn hafnaði beiðninni | Athugaðu að þú hafir réttu rásina og lyklana fyrir þann hnút. |
| Viðtakandinn þarf lykilinn þinn | Dulkóðun beinna skilaboða gat ekki klárast því hinn hnúturinn hefur ekki opinbera lykilinn þinn ennþá | Skiptist á hnútaupplýsingum — lykillinn fylgir með. Algengt í fyrstu beinu skilaboðum til nýs tengiliðar. |
| Lykill viðtakanda ekki tiltækur | Þú hefur ekki opinbera lykil viðtakandans | Bíddu eftir að hnútaupplýsingar hans berist, eða biddu hann um að senda þær út. |
| Gat ekki sent dulkóðuð skilaboð | Dulkóðun mistókst fyrir þessi beinu skilaboð | Staðfestu að báðir hnútar hafi skipst á lyklum og séu á samhæfum fastbúnaði. |
| Stjórnunarlota útrunnin | Fjarstjórnunarlota rann út á tíma | Opnaðu stillingar fjarhnútsins aftur til að byrja nýja lotu. |
| Stjórnunarlykill ekki heimilaður | Markhnúturinn tekur ekki við stjórnunarlyklinum þínum | Staðfestu að stjórnunarlykillinn passi á báðum hnútum. |
| Rás/lykill passar ekki | Rás/lykill áfangastaðar passar ekki | Staðfestu að báðir hnútar deili sömu rás og PSK. |
| Skilaboðin eru of stór til að senda | Skilaboðin fara yfir hámarksstærð hleðslu | Styttu skilaboðin og reyndu aftur. |
| Ekkert svar frá forriti | Forrit eða viðbót svaraði ekki beiðninni | Reyndu aftur, eða athugaðu stöðu áfangastaðaforritsins eða einingarinnar. |
| Takmörk lotu sendingar | Svæðisbundin útvarpstímamörk náð | Bíddu þar til lota sendingar endurstillist. |
| Ógild beiðni | Gölluð eða ógild beiðni | Reyndu aftur eftir að forritið hefur verið uppfært eða endurræst ef þetta heldur áfram. |

> 💡 **Ábending:** Flestar villur við afhendingu leysast af sjálfu sér. Ef hnútur er óstöðugt aðgengilegur mun netið reyna aftur. Fyrir viðvarandi villur **Engin leið** skaltu athuga að milliliðir Router-hnútar séu á netinu.

## Eiginleikar skilaboða

### Skyndispjall

Fyrirfram stillt skilaboð til hraðra samskipta, gagnleg þegar innsláttur er óhentugur (hanskar, lítill skjár, aðkallandi):

- Skyndispjallslínan er falin þar til þú kveikir á henni. Opnaðu samtal, ýttu á yfirfallsvalmyndina í efstu stikunni, og ýttu síðan á **Sýna valmynd skyndispjalls**. **Fela valmynd skyndispjalls** leggur línuna aftur frá.
- Línan ber eitt innbyggt atriði, 🔔-viðvörunarbjölluna. Hún bætir við viðvörunarskilaboðum sem innihalda bjölluklukkustaf, sem forrit sem styðja það merkja sem viðvörun. Hver annar hnappur á línunni er einn sem þú bjóst til.
- Bættu við, breyttu, raðaðu og eyddu þínum eigin atriðum úr sömu yfirfallsvalmynd — ýttu á **Valkostir skyndispjalls**.

![Valkostur skyndispjalls](../../assets/screenshots/messages_quick_chat.png)

Hvert atriði í skyndispjalli hefur **Heiti** — texti hnappsins, takmarkaður við fimm stafi, settur í hástafi, og fylltur inn fyrir þig úr skilaboðatextanum — og **Skilaboðin** sem það ber. Rofi ræður hvað ýtt á hnappinn gerir. Nýtt atriði byrjar á **Senda strax**, svo ýting sendir skilaboðin beint; slökktu á rofanum og textinn breytist í **Bæta við skilaboð**, sem setur textann í innsláttarreitinn svo þú getir breytt honum fyrst.

![Nýr skyndispjallsgluggi með heiti, skilaboðum og rofa fyrir strax sendingu](../../assets/screenshots/messages_edit_quick_chat.png)

### Leita í skilaboðum

Leit nær yfir alla sögu hvers samtals, frá spjallskjánum:

1. Opnaðu samtal (rás eða bein skilaboð).
2. Ýttu á **leitartáknið** í efstu stikunni.
3. Skrifaðu í reitinn **Leita í skilaboðum…**. Leitin keyrir meðan þú skrifar, yfir öll geymd skilaboð í samtalinu.
4. Notaðu teljarann **N / M** og **örvarnar fyrri / næsta** til að hoppa á milli samsvarana, sem eru auðkenndar í samtalinu.

![Leitarstika skilaboða með teljara niðurstaðna og örvum fyrri/næsta](../../assets/screenshots/messages_search_bar.png)

Leitin helst innan samtalsins sem þú opnaðir hana úr og nær ekki til annarra rása eða tengiliða. Hún leitar í skilaboðunum sem eru geymd í símanum þínum, svo hún virkar án nets.

### Sía skilaboð

Yfirfallsvalmynd samtalsins nær líka í síuna fyrir skilaboð, sem felur skilaboð sem innihalda orð sem þú skráir. **Sía skilaboð** opnar stillingar hennar, **Sýna N síuð** sýnir það sem hún faldi í þessu samtali, og **Slökkva á síu hér** slekkur á henni fyrir þetta samtal eitt og sér. Sjá [Stillingar — Einingar og stjórnandi](settings-module-admin) fyrir orðalistann.

### Skilaboðabólur

Skilaboð birtast sem spjallbólur — útsend skilaboð hægra megin, móttekin vinstra megin. Hver bóla sýnir sendanda, tímastimpil og stöðu afhendingar. Skilaboð sem svara öðru sýna forskoðun af upprunalegu skilaboðunum fyrir ofan svarið.

### Textasnið

Skilaboð styðja létt innbyggt **Markdown**. Móttekin skilaboð birta sniðið með setningafræðitáknunum fjarlægðum:

| Tegund | Setningafræði | Birtist sem |
|------|------------|------------|
| Feitletrað | `**feitletrað**` | **feitletrað** |
| Skáletrað | `*skáletrað*` | *skáletrað* |
| Yfirstrikað | `~~yfirstrikað~~` | ~~yfirstrikað~~ |
| Innbyggður kóði | `` `kóði` `` | einbilsletur `kóði` |
| Tengill | `[heiti](https://example.com)` | **heiti** sem ýta má á |

Þegar þú skrifar, færðu fókus á skilaboðareitinn og skrifar að minnsta kosti þrjá stafi til að sýna **sniðstiku** undir innsláttinum. Veldu texta og ýttu á snið til að vefja hann inn (ýttu aftur til að fjarlægja það); án valins texta setur snið inn tóman par með bendlinum á milli merkjanna. Tengilshnappurinn opnar glugga til að skrifa inn vefslóð. Meðan þú skrifar sýnir reiturinn sniðinn texta, en skilaboðin sem þú sendir innihalda ennþá Markdown-táknin.

Snið berst sem bókstafleg tákn á netinu, sömu bæti og Apple-biðlarinn sendir. Biðlarar sem styðja ekki Markdown (eldri forrit, venjulegir fastbúnaðarbiðlarar) sýna hrá `**`/`~~`-tákn. Vefslóðir, netföng og símanúmer eru tengd sjálfkrafa, hvort sem þú notar Markdown eða ekki.

### Tilnefningar

Skrifaðu `@` meðan þú skrifar til að nefna hnút — val birtir samsvarandi tengiliði meðan þú skrifar. Í móttekinni skilaboð birtist nefning sem auðkennd flís með nafni hnútsins; ýttu á hana til að fara beint á upplýsingasíðu þess hnúts.

### Viðbrögð

Bregstu við skilaboðum með emoji:
- **Haltu inni** skilaboðum — eða tvísmelltu á þau — til að lyfta fljótu viðbragðastiku fyrir ofan bóluna. Að opna stikuna sendir ekkert.
- Stikan segir, frá vinstri: **Fleiri aðgerðir skilaboða** (punktarnir þrír), **Fleiri viðbrögð** (bæta við), og síðan þær emoji sem þú notar mest, mest notaða rétt við hliðina á bæta-við-hnappinum.
- Ýttu á emoji á stikunni til að senda það; ýttu á **Fleiri viðbrögð** til að opna allan valmann, eða hvar sem er utan stikunnar til að loka henni án þess að senda. Viðbrögð eru raunverulegur netpakki, svo þau fara aðeins út þegar þú velur emoji.
- Viðbrögð birtast undir skilaboðabólunni
- Margir notendur geta brugðist við sömu skilaboðunum
- Þú getur brugðist við þínum eigin skilaboðum eða skilaboðum annarra
- Haltu fingri á viðbragðsmerki til að opna sömu stikuna
- Ýttu á viðbragðsmerki til að sjá hver brást við. Móttekin viðbrögð nefna hnútinn sem endursendi þau, og afhendingarupplýsingar þinna eigin viðbragða nefna endursendandann á sama hátt og útsend skilaboð gera

![Emoji-viðbragðsmerki sýnd undir skilaboðum](../../assets/screenshots/messages_reaction.png)

Viðbrögð nota minni netbandbreidd en fullir textaskilaboð.

### Svara

**Strjúktu skilaboðum til hægri** til að svara þeim — skrifarinn opnast með skilaboðin tilvitnuð.
Að strjúka yfir svarmörkin virkjar aðgerðina; sleppir þú áður en þau nást fer hún til baka án þess að nokkuð sé sent.
Svara er líka í aðgerðablaðinu, sem þú nærð með því að halda inni og ýta síðan á **Fleiri aðgerðir skilaboða**.

### Dagaskil

Skilaboð eru flokkuð eftir degi. Skilin fyrir ofan fyrstu skilaboð hvers dags segja **Í dag** eða **Í gær** fyrir tvo nýjustu dagana, og dagsetninguna sjálfa fyrir eldri daga.

### Fara á nýjustu

Þegar þú flettir til baka í samtali birtist stjórntæki til að fara á nýjustu skilaboðin. Þegar skilaboð berast meðan þú ert uppflettur, nefnir það nýjasta sendandann og bætir við fjölda hinna ólesnu skilaboðanna. Talan er skilaboð, ekki fólk — fimm ólesin frá einni manneskju birtast sem nafn hennar **+4**.

### Aðgerðir skilaboða

Haltu inni eða tvísmelltu á skilaboð til að opna fljótu viðbragðastikuna, ýttu síðan á **Fleiri aðgerðir skilaboða** (yfirfallstáknið á þeirri stiku) til að opna aðgerðablaðið. Emoji-röðin liggur þvert yfir efst á blaðinu — þar eru viðbrögðin. Fyrir neðan hana birtist **Undirritað · staðfest** á skilaboðum sem undirskrift þeirra var athuguð fyrir af hnútnum þínum gegn lykli sendandans, og **Afhending sönnuð**, **Sönnun afhendingar mistókst** eða **Sönnun afhendingar óathuguð** birtist þegar staðfestingin fyrir skilaboðin þín bar afhendingarsönnun. Tímastimpill skilaboðanna og staða afhendingar fylgja, og fyrir móttekin skilaboð hnúturinn sem endursendi þau til þín, eins og **Endursent af Ridge (0x5A)**. Engin endursending birtist fyrir skilaboð sem heyrðust beint frá sendanda sínum eða sem hnúturinn þinn fékk um MQTT. Skilaboð sem fóru yfir MQTT-brú og náðu síðan hnútnum þínum um LoRa sýna síðasta LoRa-endursendanda sína, ef hnúturinn þinn keyrir fastbúnað 2.7.5 eða nýrri. Síðan eru þessar aðgerðir:

- **Svara** — tilvitna skilaboðin í svarinu þínu
- **Afrita** — afrita texta skilaboðanna á klippiborðið
- **Þýða** — þýða móttekin skilaboð á tungumál tækisins þíns, og skipta á milli upprunalega og þýdda textans (aðeins Google Play-útgáfan; notar þýðingu í tækinu). Fyrsta þýðing á tungumál biður um einskiptis tungumálalíkan, segir þér stærð þess, og þýðir síðan þegar niðurhalinu er lokið. Ef niðurhalið mistekst, eða skilaboðin eru þegar á þínu tungumáli, segir forritið það í stað þess að þýða
- **Velja** — hefja fjölvali, svo þú getir unnið með mörg skilaboð í einu
- **Þagga skilaboð frá þessu tæki á þessari rás** — (aðeins á rásum, ekki á þínum eigin skilaboðum) veldu lengd þagnar af listanum. Skilaboðin eru samt vistuð og sýnileg; aðeins tilkynningum og hljóði er slökkt, og aðeins á þeirri einu rás. Lítið hátalaratákn birtist við hlið nafns þagnaða tækisins, og sama valmyndaratriði breytist í **Hætta þögn á þessu tæki á þessari rás**. Þögnin lifir af endurræsingu forritsins
- **Eyða** — fjarlægja skilaboðin úr þessum síma. Það virkar á hvaða skilaboð sem er í samtalinu, þín eða ekki, og fjarlægir þau ekki úr hnút eða síma nokkurs annars

### Forgangur skilaboða

Forritið sendir hver skilaboð sem þú skrifar með sama, sjálfgefna forgangi — það er enginn neyðar- eða viðvörunarflokkur til að velja, og ekkert í forritinu hækkar bein skilaboð fram yfir útsend á rás. Forgangsröðun milli þeirra fer fram í fastbúnaðinum, ekki hér. (Forritið merkir sumt af eigin innri umferð, eins og stjórnunar- og leiðarrakningarpakka, sem áreiðanleg eða bakgrunns, en það er ekki eitthvað sem þú stjórnar úr skilaboðaskrifaranum.)

### Takmörk skilaboða

- **Hámarkslengd:** 200 bæti (u.þ.b. 200 stafir fyrir ASCII-texta)
- Takmarkið 200 bæti gildir um skrifarann í forritinu — hleðslumörk netsins sjálfs eru 233 bæti, svo skilaboð frá öðrum sendendum (t.d. Aðgerðir forrits) geta borist aðeins lengri
- **Hraðatakmörkun:** Netið tryggir sanngjarna notkun útvarpstíma; mikið magn skilaboða getur verið takmarkað
- **Afhending:** Skilaboð eru endursend sjálfkrafa ef engin staðfesting berst

## Bestu starfshættir

- Notaðu rásir til að samræma hópa
- Notaðu bein skilaboð fyrir einkasamskipti milli tveggja manna
- Haltu skilaboðum stuttum — bandbreidd netsins er takmörkuð
- Stilltu dulkóðun fyrir viðkvæm samskipti

## Tengd efni

- [Hnútar](nodes) — ýttu á hnút til að hefja bein skilaboð
- [Stillingar — Tæki og notandi](settings-radio-user) — stilltu rásardulkóðun og forstillingar
- [MQTT](mqtt) — brúaðu skilaboð rása út á netið
- [Stillingar rása](https://meshtastic.org/docs/configuration/radio/channels) — ítarlegar stillingar rása á meshtastic.org
