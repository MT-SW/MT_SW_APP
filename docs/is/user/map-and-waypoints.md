---
title: Kort og leiðarpunktar
parent: Notendahandbók
nav_order: 6
last_updated: 2026-12-22
description: Skoðaðu staðsetningar hnúta á korti, búðu til og deildu leiðarpunktum, stjórnaðu kortlögum, Svæðisskipuleggjandanum og merkjakönnunum, og stjórnaðu deilingu staðsetningar og friðhelgi.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Kort og leiðarpunktar

Kortsýnin sýnir landfræðilegar staðsetningar hnúta á netinu þínu, ásamt deildum leiðarpunktum.

Í vefforritinu virka kortið, hnútakort, slóðir, leiðarrakningarkortið og uppgötvunarkortið á MapLibre, og [Svæðisskipuleggjandinn](#svæðisskipuleggjandi) og [kortlögin](#kortlög) virka þar líka. Innfluttar skrár og þekjumat endast þar til þú endurhleður eða lokar vafraflipanum, og `.kmz`-skrár er ekki hægt að flytja inn. Kort án nets og niðurhal landslags eru aðeins í Android- og tölvuforritunum.

## Kortsýn

Kortið sýnir:
- **Staðsetningar hnúta** — litaðar merkingar fyrir hvern hnút sem tilkynnir staðsetningu
- **Leiðarpunkta** — deilda áhugaverða staði
- **Staðsetning þín** — núverandi GPS-staðsetning þín

### Merkingar hnúta

Hver hnútur sem tilkynnir staðsetningu birtist sem **hnútaflís** sem sýnir stutt heiti hnútsins. Flísin er lituð eftir auðkennislit hnútsins sjálfs (stöðugum lit sem er leiddur af hnútanúmeri hans) — sama flís og á hnútalistanum, svo hnútur lítur eins út alls staðar. Litur merkingarinnar gefur **ekki** til kynna hvort hnúturinn er á netinu eða ekki. Þegar staðsetning hnúts uppfærist í beinni blikkar merkingin hans stuttlega. Með því að ýta á flís opnast upplýsingar um þann hnút.

### Stjórntæki korts

- **Aðdráttur** — klíptu eða notaðu +/- hnappana
- **Hreyfa til** — dragðu til að skoða
- **Miðja** — ýttu á staðsetningarhnappinn til að fylgja staðsetningu þinni
- **Ýta á hnút** — ýttu á hnútamerkingu til að sjá upplýsingar

Fljótandi stikan gefur skjótan aðgang að áttavitanum, valmyndum fyrir korttegund og lög, hnútasíum, Svæðisskipuleggjandanum og staðsetningarrakningu. Ýttu á áttavitann til að stilla norður efst, eða ýttu á staðsetningarhnappinn til að fylgja núverandi staðsetningu þinni. Meðan kortið fylgir þér snýr áttavitinn í staðinn hnitaláshaus á og af, svo kortið snýst með símanum. Á útgáfum fyrir **Google Play** bætist endurnýjunarhnappur í hópinn meðan netlag er sýnilegt; á **FOSS** og **Tölvu** skaltu endurnýja netlag úr eigin línu í lagablaðinu í staðinn.

![Fljótandi stika korts með áttavita, síu, endurnýjun og staðsetningarstýringum](../../assets/screenshots/map_controls_overlay.png)

### Sía kortið

Ýttu á síuhnappinn í fljótandi stikunni til að opna **Sía kort**. **Birting** stjórnar því sem er teiknað: **Aðeins uppáhald**, **Sýna leiðarpunkta**, **Sýna nákvæmnishringi**, og renna sem felur hnúta sem ekki hafa heyrst frá nýlega. **Hlutverk hnúta** er flís fyrir hvert tækishlutverk, auk **Allt** til að sýna öll hlutverk; valin flís þýðir að það hlutverk er sýnt. **Hnútar** þrengir mengið enn frekar með **Fela hnúta utan nets**, **Sýna aðeins beina hnúta**, **Aðeins undirritaðir**, **Aðeins dulkóðaðir**, **Undanskilja MQTT**, **Sýna hunsaða hnúta**, og **Hafa með óþekkta** — sömu reglur og [síurofar hnútalistans](nodes).

Punktur á síuhnappinum þýðir að að minnsta kosti ein sía er að fela hnúta — athugaðu hana áður en þú ályktar að netið sé rólegt. Með því að slökkva á **Sýna leiðarpunkta** felur þú alla leiðarpunkta, þar með talið þína eigin. **Sýna hunsaða hnúta** bætir þeim við kortið í stað þess að sýna aðeins þá — ólíkt **Sýna aðeins hunsaða hnúta** á hnútalistanum.

## Sýn AR-nets

Netsýnin teiknar hnúta og leiðarpunkta yfir myndavél símans, hvern í þeirri átt og í þeirri hæð þar sem hann stendur, með fjarlægð sinni og aldri staðsetningar sinnar. Hún þarf bakmyndavél og stefnuskynjara, svo hún birtist aðeins á Android-símum sem hafa hvort tveggja, bæði í Google Play- og FOSS-útgáfum. Hún er ekki í boði á tölvu. Við opnun biður hún um aðgang að myndavél og síðan staðsetningu.

Ýttu á hnapp netsýnarinnar (**Opna netsýn**) meðal hnappa kortsins, við hliðina á skipuleggjandanum, til að sjá allt netið. Sýnin opnast fyrst sem **landslagsyfirlit**: sjóndeildarhringurinn í allar áttir eins og hann sést frá þeim stað þar sem hnúturinn þinn stendur (staðsetning hans og hæð), með hnútunum settum við hann. Þú breytir staðnum með hnappinum „Frá“: hnútnum þínum (sjálfgefið), þessum síma, hvaða öðrum hnúti sem hefur staðsetningu, eða staðsetningu sem þú skrifar inn handvirkt. Hæð loftnetsins er sjálfgefið reiknuð út frá hæð hnútsins („Frá hnúti“) og má stilla handvirkt (2, 5, 10, 20, 30 m). Hnútar eru teiknaðir eins og á kortinu (litað merki með stutta heitinu) með **grænni** útlínu þegar þeir standa upp fyrir hryggina fyrir framan þá og **rauðri** þegar hryggur felur þá. Dragðu til að snúa sýninni, veldu landslagsdrægi (2, 5, 15, 25, 40, 80 eða 100 km; það hleður aðeins landslag) og, sér, „Hnútar allt að“ (25, 50, 100, 200, 500 eða 1000 km; sjálfgefið 100 km; hnútar utan landslagsdrægis eru samt teiknaðir og aðeins faldir af hæðum innan hlaðna landslagsins), og ýttu á hnút til að opna upplýsingar hans. „Valkostir“ stillir hæð loftnetanna á hnútunum sem sýndir eru, stuðul sjóndeildarhrings útvarps (4/3, eða 1 fyrir hreinlega rúmfræðilegan), sjónsvið (60°–360°), og að sýna aðeins hnúta í sjónlínu og nöfnin. Í „Valkostir“ getur þú líka kveikt á **Byggingum** (slökkt sjálfgefið): sjóndeildarhringurinn hækkar af byggingum úr OpenStreetMap. Þú sækir þær einu sinni („Sækja byggingar“, í kringum tengda tækið þitt: allar byggingar innan 15 km, aðeins þær háu — átta hæðir eða 20 m og hærri — við 25, 50 eða 100 km) og þær eru lesnar úr tækinu, svo opnun landslagsyfirlitsins helst hröð; „Eyða vistuðum byggingum“ fjarlægir þær. Þetta er eingöngu rúmfræði: hnútur í sjónlínu getur samt verið utan útvarpsdrægis, sem línusnið skipuleggjandans ákvarðar. Landslagið kemur frá sömu uppsprettu og skipuleggjandinn (netið þarf) og aðferðin frá Horizon-sýn MeshRF (GPL-3.0). Myndavélartáknið efst skiptir yfir í myndavélarsýnina sem lýst er hér að neðan, og til baka úr myndavélinni fer aftur í landslagsyfirlitið. Slóð eða leiðarrakning opnast beint í myndavélarsýninni. Sýnin er síuð með sömu stillingum **Sía kort** og kortið. Valmynd haldið-og-ýtt á hnútalistanum, upplýsingasíða hnúts, áttavitablaðið hans, staðsetningarskráin hans og leiðarrakningarkort opna sýnina líka. Opnuð frá hnút sýnir hún aðeins þann hnút, auk slóðarinnar eða leiðarinnar sem þú komst af. Landslagsyfirlitið snýst með símanum (hnappurinn **Áttaviti**; snerting á sýninni slekkur á áttavitanum svo þú getir litið í kringum þig með hendinni). Hnappurinn **Færa** sýnir sama kort og aðalkortið (grunnkort, aðdráttur, hnútar sem litaðar merkingar) með krossi í miðjunni: færðu það og slepptu, og landslagsyfirlitið er teiknað aftur frá nýja staðnum, hvar sem er á svæðinu (**Til baka í hnútinn minn** endurheimtir sjálfgefinn stað). Rofinn **Aðeins uppáhald** í „Valkostir“ sýnir aðeins uppáhaldshnúta. Hnútar sem gefa ekki upp nákvæma staðsetningu fá **nákvæmnishringi**: jarðhring á færslukortinu, sporöskjulaga lögun í stærð óvissunnar í landslagsyfirlitinu; slökktu á þeim í „Valkostir“. Drægi, hæðir loftneta, stuðull sjóndeildarhrings útvarps og hnútadrægi eru munuð. Sýnin notar sömu liti og restin af forritinu. Í „Valkostir“ er líka **Landslag án nets**: hnappurinn „Vista landslag“ vistar á tækinu landslagið í kringum staðinn sem þú horfir frá, fyrir hvert drægi upp að því sem valið er í „Hversu mikið landslag á að vista“ (2, 5, 15, 25, 40, 80 eða 100 km; sjálfgefið 100 km) (það tekur frá um tíu upp í nokkra tugi MB, og stærðin er sýnd). Vistaða landslagið virkar án netsins, og landslagsyfirlitið og tengiskipuleggjandinn nota það báðir; „Eyða vistuðu landslagi“ fjarlægir það. Útlit landslagsins (mýkir hryggir, dalþoka, bergáferð, skógar, hlý lágsólarbirta) fer eftir stillingunni **Gæði landslagsyfirlits** í „Fleiri valkostir“: _Sjálfvirkt_ (sjálfgefið: byrjar á bestu og lækkar sjálft þegar myndin hikstar), _Best_, _Mjög gott_ eða _Gott_ (létt). Handvirkt val slekkur á sjálfvirkri stillingu. Hryggirnir hafa glergradient með ljósri útlínu; berg- og skógaráferðin (korn og dökkur skógur í hlíðunum) er kveikt sérstaklega með stillingunni **Berg- og skógaráferð** (slökkt sjálfgefið).

- **Ýttu** á hnút til að opna upplýsingasíðu hans, eða á leiðarpunkt til að opna upplýsingar hans.
- **Haltu inni** hnút eða leiðarpunkti til að finna hann. Sýnin segir hversu langt á að snúa og halla, síminn smellir þegar þú snýrð nær, og hann blikkar einu sinni þegar þú ert á markmiðinu.
- Hnútur sem óvissa staðsetningar hans nær yfir eigin stað þinn hefur enga marktæka stefnu, svo hann fer á ratsjána neðst í staðinn. Beindu símanum niður til að stækka ratsjána.
- Girðingar leiðarpunkta eru dregnar útlínur og sýnin segir þegar þú ert innan einnar.
- [Merkjakannanir](#merkjakönnun) sem sýndar eru á kortinu eru málaðar á jörðina í kringum þig, í sömu litum, allt að um 300 m. Meðan könnun skráir segir sýnin það með fjölda mælinga, svo þú getir gengið leið og horft á þekjuna fyllast.

Þegar staðsetning símans þíns hefur enga hæð eru markmið í sömu hæð og þú og sýnin segir að hæðin sé áætluð. Án aðgangs að myndavél, eða meðan síminn er of heitur, heldur sýnin áfram sem áttaviti.

## Leiðarpunktar

Leiðarpunktar eru deildir áhugaverðir staðir, sýnilegir öllum á netinu þínu.

### Búa til leiðarpunkt

Hnúturinn þinn verður að vera tengdur — kortið hunsar haldið-og-ýtt meðan hann er það ekki, því að vista leiðarpunkt þýðir að senda hann út.

1. Haltu inni á kortinu á þeim stað sem þú vilt.
2. Skrifaðu heiti og valfrjálsa lýsingu.
3. Veldu tákn/emoji fyrir leiðarpunktinn.
4. Ýttu á **Senda** til að deila með netinu.

Leiðarpunktar eru alltaf sendir út á allt netið á aðalrásinni. Ólíkt skilaboðum er ekki hægt að beina leiðarpunkti að einni rás eða senda hann sem bein skilaboð.

### Eiginleikar leiðarpunkts

| Eiginleiki | Lýsing |
|----------|-------------|
| Heiti | Stutt auðkenni (að hámarki 29 stafir) |
| Lýsing | Valfrjáls lengri lýsing |
| Tákn | Sjónræn merking emoji á kortinu |
| Læst | Ef hann er læstur getur aðeins höfundurinn breytt eða eytt honum |
| Gildistími | Valfrjáls dagsetning og tími fyrir sjálfvirka eyðingu |
| Girðing | Valfrjálst svæði fyrir viðvörun um inngöngu/útgöngu — sjá [Girðingar leiðarpunkta](#girðingar-leiðarpunkta) |

### Gildistími leiðarpunkta

Leiðarpunktur helst þar til hann er eytt nema þú kveikir á **Rennur út** í ritlinum fyrir leiðarpunkta. Rofinn setur gildistímann átta klukkustundir fram í tímann; breyttu honum með valmönnum **Dagsetning** og **Tími**. Þegar sá tími er liðinn er leiðarpunkturinn fjarlægður, sem hentar tímabundnum merkjum eins og samkomustöðum, hættum eða fundarstöðum.

Útrunnir leiðarpunktar eru sjálfkrafa faldir af kortinu svo þeir valdi ekki ringulreið á skjánum. Niðurtalningin miðast við þann algilda tíma sem þú valdir, ekki lengd frá því að leiðarpunkturinn var búinn til eða tekinn á móti.

### Girðingar leiðarpunkta

Sérhver leiðarpunktur getur líka skilgreint **girðingu** — viðvörunarsvæði — svo þú eða aðrir fáið tilkynningu þegar hnútur fer inn á það eða út af því:

1. Stilltu **radíus girðingar** úr forstilltu flísunum (eða **Slökkt** til að gera það óvirkt), eða ýttu á **Stilla svæði á korti** og síðan á kortið þangað sem hringurinn utan um nálina á að ná (eigin radíus).
2. Þegar svæði er stillt skaltu kveikja eða slökkva á **Tilkynna við inngöngu** og/eða **Tilkynna við útgöngu**.
3. Valfrjálst: kveiktu á **Aðeins uppáhald** til að takmarka viðvaranir við uppáhaldshnúta þína.

Þar sem leiðarpunktar (og girðingar þeirra) eru sendir út á allt netið fær aðeins **höfundurinn** viðvörun sjálfgefið. Ef einhver annar deilir girðingarmerktum leiðarpunkti með þér, býður upplýsingasýn hans **Tilkynna mér um yfirferðir** sem þú getur valið til að fá líka viðvaranir um inngöngu og útgöngu fyrir hann.

### Stjórna leiðarpunktum

- Ýttu á leiðarpunkt til að sjá heiti hans, lýsingu og radíus girðingar. Í útgáfum fyrir **Google Play** opnar fyrsta ýtingin upplýsingabólu merkingarinnar — ýttu á bóluna til að opna leiðarpunktinn sjálfan
- **Læstum leiðarpunktum** er aðeins hægt að breyta á netinu af hnútnum sem læsti þeim
- Ólæsta leiðarpunkta getur hver meðlimur netsins breytt meðan hann er tengdur við hnút — vistun sendir leiðarpunktinn út aftur
- Staðfesting eyðingar fjarlægir þitt eigið afrit. Til að fjarlægja hann líka af korti allra annarra skaltu velja **Eyða fyrir alla** í eyðingarglugganum; sá reitur birtist aðeins fyrir leiðarpunkt sem þú mátt breyta (ólæstur, eða læstur af þér) og aðeins meðan þú ert tengd/ur

## Kortlög

Ýttu á lagatáknið á kortinu til að opna **Stjórna kortlögum**. Þar flytur þú inn þín eigin yfirlög á sniði `.kml`, `.kmz` eða GeoJSON, þar á meðal KMZ-yfirlög á jörðu (staðsettar myndir, eins og útfluttar topo- eða loftmyndaflísar), sem leggjast yfir á uppgefnum mörkum. Bættu við með því að velja skrá með **Bæta við lagi**, opna skrá með MT_SW, eða deila henni inn í forritið úr öðru forriti. Skrá sem er opnuð eða deild þannig er hafnað ef hún er yfir 50 MB (10 MB fyrir GeoJSON). **Bæta við netlagi** tekur í staðinn heiti og `https://`-vefslóð sem bendir á KML- eða GeoJSON-skrá (`http://` virkar líka á tölvu, en á Android aðeins fyrir `localhost`); það lag er síðan með sinn eigin endurnýjunarhnapp í blaðinu. Blaðið flettist sem ein síða, svo lagalistinn er aðgengilegur undir löngum lista niðurhalaðra svæða. Á útgáfum fyrir **Google Play** endurnær endurnýjunarhnappur stikunnar öllum sýnilegum netlögum í einu.

Stærð lags er takmörkuð til að vernda minni: GeoJSON-lag yfir 10 MB og KML- eða KMZ-lag yfir 50 MB er hafnað við innflutning og ekki teiknað, og `.json`-skrá sem er ekki GeoJSON er hafnað. Á útgáfum fyrir **Google Play** er lag með meiri smáatriðum en kortið hefur pláss til að teikna látið óteiknað, og skilaboð nefna lagið.

Innflutt lög eru á lista með rofa til að sýna/fela hvert þeirra og valkosti til að fjarlægja það. Hvert lag — innflutt eða innbyggt yfirlag — er með eigin gagnsæisrennu meðan það er kveikt, svo hægt er að dofna yfirlag í stað þess að slökkva bara á því. Þetta virkar á útgáfunni fyrir Google Play, FOSS-útgáfunni og **Tölvu**, sem deilir sömu lagageymslu og skráavali.

### Svæðisskipuleggjandi

**Svæðisskipuleggjandinn** áætlar RF-þekju fyrir sendi og teiknar hana á kortið sem litakóðað yfirlag. Opnaðu hann úr hnappi Svæðisskipuleggjandans í kortastikunni, eða úr upplýsingasíðu hnúts með **Áætla þekju** (birtist aðeins fyrir hnúta með þekkta staðsetningu). Formið hefur fjóra hluta:

- **Svæði / sendir**: heiti, breiddar- og lengdargráða, **Sendiafl (W)**, **Tíðni (MHz)**, **Hæð loftnets (m)**, og **Styrkur loftnets (dBi)**. Flísar eins og **Nota staðsetningu núverandi hnúts** og **Nota miðju korts** fylla inn hnitin.
- **Móttakari**: **Næmni móttakara (dBm)** og **Hæð móttakara (m)**.
- **Hermivalkostir**: **Hámarksdrægi (km)**, frá 1 til 150.
- **Birting**: **Litapalletta**.

Ýttu á **Áætla þekju** til að keyra hana. Forritið reiknar áætlunina sjálft, með ITU-R P.1812 útbreiðslulíkaninu yfir Mapterhorn-landslag, á Google Play, FOSS, Tölvu og vefforritinu jafnt. Landslagið sækist í fyrsta skipti sem svæði er áætlað, svo það skref þarf nettengingu; ef það mistekst kemur formið aftur með athugasemd um að athuga tenginguna. Fullbúna áætlunin bætist við undir **Stjórna kortlögum** sem lag fyrir þekjuáætlun, og kortið færist að henni.

### Merkjakönnun

Svæðisskipuleggjandinn spáir fyrir um þekju; **merkjakönnun** mælir hana. Kveiktu á **Skrá** neðst í lagablaðinu, og gakktu eða keyrðu síðan með tækinu þínu. Sérhver pakki sem tækið heyrir yfir LoRa er skráður með merkisstyrk sínum (RSSI og SNR) og staðsetningu símans þíns á því augnabliki. Könnunin hlustar aðeins: hún sendir ekkert á netið.

![Stýringar merkjakönnunar sem skrá lotu, með litaskýringu, rofa fyrir hitakort og tveimur lotum á lista](../../assets/screenshots/map_signal_survey.png)

Í hvert skipti sem þú kveikir á **Skrá** byrjar ný lota, og slökkt á henni lýkur henni. Lotan teiknast á kortið meðan hún skráir: litaðir reitir meðfram leiðinni þinni, þar sem hver stendur fyrir bestu mælinguna sem tekin var innan hans. Reitir eru um 50 m þvert yfir á götuhæð og stækka þegar þú þysjar út, svo könnun sést áfram á borgarkvarða.

- **Litir** meta besta SNR reitsins miðað við mótaldsforstillinguna sem lotan var skráð á, sama mat og merkjamælirinn notar: grænt er gott, gult sæmilegt, appelsínugult slæmt, og rautt of veikt til að treysta á. Sjá [Hvernig merkjamælirinn virkar](signal-meter).
- **Ýttu á reit** fyrir SNR og RSSI hans, hversu margar mælingar hann hefur, hversu marga hnúta mátti heyra þar, og hvenær sú síðasta barst. Línur liggja frá reitnum að hverjum hnút sem heyrðist þar beint, í lit merkis þess hnúts, svo þú sjáir hvaða hnútur þekur hvaða götu. Lína endar þar sem hnúturinn tilkynnir staðsetningu sína, með þeirri nákvæmni sem hann deilir; hnútur sem deilir engri staðsetningu fær enga línu.
- **Sýna sem hitakort** skiptir reitunum út fyrir mjúkan ljóma í sömu litum. Hver litur glóir þar sem leiðin fór yfir reiti með því mati, svo staður sem þú stóðst lengi á glóir ekki skærar en einn sem þú keyrðir framhjá. Ekki er hægt að ýta á reiti meðan hitakortið er sýnt.
- **Í [sýn AR-nets](#sýn-ar-nets)** eru sýnilegu lotur málaðar á jörðina í kringum þig.
- **Lotur** eru á lista undir rofanum, nýjustu fyrst. Augað sýnir eða felur lotu á kortinu, niðurhalstáknið flytur mælingar hennar út sem CSV í skrá sem þú velur, og ruslafatan eyðir henni.

Skráning er slökkt þar til þú kveikir á henni, og helst kveikt þar til þú slekkur á henni eða forritið lokast, svo hún notar staðsetningu meðan forritið keyrir í bakgrunni. Mælingar eru geymdar eftir tæki. Þær eru áfram á tækinu þínu nema þú flytjir þær út, og þær fylgja með í gagnagrunnsafriti. Mæling er staðsett þar sem tækið er: af GPS tækisins sjálfs meðan síðasta staðsetning þess er yngri en 15 sekúndur, annars af staðsetningu símans þíns ef hún er yngri en 15 sekúndur og nákvæm innan 50 m, eða sem ekki gefur upp nákvæmni yfirleitt. Tæki með fasta staðsetningu, eða GPS sem tilkynnir að það standi kyrrt, er staðsett á þeirri staðsetningu. Fyrir tæki sem er tengt um netið er staðsetning símans aðeins notuð meðan tækið tilkynnir enga eigin staðsetningu, þar sem tækið gæti verið annars staðar. Án hvors tveggja er ekkert skráð; línan undir **Skrá** segir hvað vantar, með hnappi til að veita aðgang eða opna staðsetningarstillingar. Skráning er líka í bið meðan ekkert tæki er tengt og fyrstu 15 sekúndurnar eftir tengingu. Merkjakönnun virkar á Android, iPhone/iPad og tölvu. Tölva hefur enga eigin staðsetningu, svo hún notar aðeins GPS-staðsetningu tengda tækisins; þar til tækið hefur tilkynnt eina segir línan undir **Skrá** að það bíði eftir henni.

## Deiling staðsetningar

### Virkja deilingu staðsetningar

Hnúturinn þinn deilir GPS-staðsetningu sinni eftir:
- **Útsendingartíðni** — deilir staðsetningunni á föstum tímamæli
- **Snjöll staðsetning** — deilir aðeins þegar þú hefur farið nógu langt; **Lágmarksbil** stillir stystu bilin milli útsendinga og **Lágmarksfjarlægð** hversu langt þú verður að fara
- **Föst staðsetning** — birtir breiddar-, lengdar- og hæðargráðu sem þú slærð inn handvirkt í stað GPS-lestrar
- **GPS-hamur** — **Virkt**, **Óvirkt**, eða **Ekki til staðar** á þessum vélbúnaði; boðið aðeins meðan **Föst staðsetning** er slökkt

Stilltu hegðun staðsetningar í **Stillingar → Stillingar tækis → Staðsetning**, og vistun hennar endurræsir hnútinn. Án tengingar opnast skjárinn til lestrar eingöngu, með áminningu um að tengjast áður en breytt er einhverju. Fyrir allan listann yfir reiti, sjá [Stillingar — Tæki og notandi](settings-radio-user).

### Atriði um friðhelgi

> 🔒 **Friðhelgi:** Staðsetningargögn eru send út til allra hnúta á rásinni þinni. Ef þú vilt ekki að staðsetning þín sé deilt skaltu stilla **GPS-hamur** á **Óvirkt**, eða nota **Föst staðsetning** annars staðar. Til að halda áfram að deila staðsetningu án þess að staðsetja þig nákvæmlega skaltu breyta rásinni í **Stillingar → Rásir**, slökkva á **Nákvæm staðsetning**, og stilla rennuna undir henni — rásin birtir þá áætlað svæði, sýnt sem ± fjarlægð, í stað nákvæms punkts. Rás sem er ekki örugglega dulkóðuð (eins bæta lykill, sjálfgefni lykillinn, eða enginn lykill á aðalrásinni eða á aukarás sem aðalrásin er einhver af þessum) getur ekki borið nákvæma staðsetningu: rofinn er óvirkur með „Ekki tiltækt á rás sem er ekki örugglega dulkóðuð“, og rennan stoppar við 15 bita.

## Kortaheimildir

Sérhver útgáfa býður val á grunnkorti úr kortastikunni. Útgáfur fyrir **Google Play** opnast á kortagerðum Google sjálfs; **FOSS** og **Tölva** opnast á vektorstílum MapLibre. Neðar í valmyndinni fyrir grunnkort bjóða allar þrjár sömu rastergrunnkortin:

| Grunnkort | Athugasemdir |
| --- | --- |
| Venjulegt / Gervihnöttur / Landslag / Blandað | Aðeins Google Play — kortagerðir Google sjálfs |
| Liberty | Sjálfgefið á FOSS og Tölvu. Vektor-götukort |
| Positron | Aðeins FOSS og Tölva. Vektorkort með lítilli birtuskilum; heldur hnútamerkingum læsilegum ofan á því |
| Dark | Aðeins FOSS og Tölva. Vektorkort sem hentar dökkum þemum |
| OpenStreetMap | Klassískar raster-götuflísar |
| OpenTopoMap | Raster-landfræðikort |
| USGS Topo / USGS Imagery | Aðeins þekja í Bandaríkjunum |
| Esri Topo / Esri Imagery | Landfræðikort og gervihnattamyndir |

Yfirlög má kveikja og slökkva á ofan á hvaða grunnkorti sem er, úr lagablaðinu:

- **Veðurratsjá** — NOAA NEXRAD-endurkast (þekja í Bandaríkjunum)
- **Skuggalandslag** — landslagsléttir úr netflísauppsprettu, aðeins á **FOSS** og **Tölvu**; Google Play teiknar skuggalandslag úr niðurhölaðri landslagi án nets í staðinn. Gagnlegt til að skilja hvers vegna tenging mistekst, því drægi LoRa takmarkast af landslagi

### Bæta við þinni eigin flísauppsprettu

Hvaða XYZ-flísaendapunkt sem er má bæta við sem grunnkort, á hverri útgáfu og á tölvu. Opnaðu **Stjórna sérsniðnum flísauppsprettum** neðst í valmynd grunnkorta og límdu inn vefslóðarsniðmát sem notar `{z}`, `{x}` og `{y}` — ásamt `{s}` ef veitan notar snúandi undirlén. Til dæmis þjónusta þjóðkortagerðar:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Á **Android** verður sniðmátið að nota `https://`; venjulegt `http://` virkar aðeins fyrir `localhost`.

Flísar eru geymdar í skyndiminni á diski, svo það að hreyfa til sækir ekki aftur það sem þú varst nýbúin/n að skoða.

Á **Android** flytur sami skjár líka inn staðbundið `.mbtiles`-safn fyrir fulla notkun án nets.

Á **FOSS**-útgáfum skaltu fyrst velja vektor-grunnkort — Liberty, Positron eða Dark — því niðurhal er skilgreint út frá vektorstíl og **Hefja niðurhal** er óvirkt yfir raster-korti. Rammaðu inn svæðið sem þú vilt á skjánum, ýttu síðan á **Hefja niðurhal** í hlutanum **Skyndiminnisstjóri** í lagablaðinu: þá býr það til hlé-pakka sem nær yfir núverandi aðdrátt og tvö þrep dýpra. Ýttu á spilun á röð pakkans til að sækja hann. Meðan gagnagrunnurinn án nets er opnaður sýnir hlutinn framvindustiku. Ef hann er ekki hægt að opna segir hlutinn **Kort án nets eru ekki tiltæk á þessu tæki** og **Hefja niðurhal** er óvirkt. Ef ekki er hægt að vista svæðið segir hlutinn **Ekki tókst að vista þetta svæði til notkunar án nets**.

Á **Google Play** sækir hlutinn **Niðurhalsstjóri** í lagablaðinu sín eigin svæði án nets í staðinn — vatn, vegi og stjórnsýslumörk dregin úr opnu Protomaps-grunnkortagagnasettinu, teiknuð beint sem kortaform frekar en rasterflísar. Rammaðu inn svæðið sem þú vilt, ýttu á **Hefja niðurhal**, og þegar því er lokið kveiktu á **Sýna á korti** til að teikna það. Rofinn er slökktur sjálfgefið, svo niðurhal hylur aldrei lifandi kortið án þess að þú biðjir um það. Án nets nefnir það líka staðina og vatnsföllin sem sjást. **Tölva** hefur engin niðurhöl grunnkorta án nets, þó að landslag án nets sem lýst er næst virki þar.

### Landslag án nets

Skuggalandslag og hæðarlínur má líka sækja til notkunar án nets, svo svæði sem er sótt sýnir enn hvers vegna tenging mistekst þegar ekkert net er. Landslagsgögnin koma frá Mapterhorn og er getið á kortinu. Á **Google Play** er hver niðurhalað svæði á listanum **Niðurhalsstjóri** með hnappinn **Sækja landslag**. Landslag tengist því svæði og deilir geymslumörkum þess, og svæði sem er of stórt fyrir landslag biður þig um að þysja inn eða velja minna svæði. Þegar landslagið er sótt víkur hnappurinn fyrir rofunum **Skuggalandslag** og **Hæðarlínur**, báðir slökktir þar til þú kveikir á þeim. Skuggalandslag teiknast á fullum styrk einu aðdráttarþrepi dýpra en dýpsta landslag sem er sótt fyrir þann stað, dofnar í hálfan styrk tveimur þrepum dýpra og hverfur við þrjú; hæðarlínur halda áfram að teiknast. Á **Google Play** býður það að kveikja á **Skuggalandslagi** líka **Dökka dali**, slökkt sjálfgefið, sem dekkir dali og gljúfur eftir því hversu lítinn himin þeir sjá, hvaða átt sem þeir snúa við ljósið. Á **FOSS**- og **Tölvu**-útgáfum hefur lagablaðið sinn eigin hluta **Landslag án nets**: rammaðu inn svæðið, ýttu á **Hefja niðurhal**, og skuggalandslagið og hæðarlínurnar teiknast sjálfkrafa eftir það, hvenær sem niðurhalaða svæðið er sýnilegt.

### Fara án nets

Pilla sem segir **Án nets — sýnir vistuð kortagögn** birtist yfir kortinu hvenær sem tækið hefur ekkert nettengingu. Á útgáfum fyrir **Google Play**, ef þú hefur flutt inn staðbundið `.mbtiles`-safn, skiptir kortið yfir í það sjálfkrafa um leið og netið dettur út — engan rofa að muna — og skiptir til baka þegar þú ert tengd/ur aftur, svo framarlega sem þú hefur ekki valið annað grunnkort sjálf/ur á meðan. Á **FOSS**-útgáfum heldur niðurhalað svæði án nets áfram að birtast af sjálfu sér; pillan er þar eingöngu upplýsandi. **Tölva** sækir landslag án nets en engin grunnkortapakka, svo pillan er þar líka eingöngu upplýsandi.

## Tengd efni

- [Hnútar](nodes) — skoðaðu og síaðu hnútalistann þinn
- [Mælingar hnúta](node-metrics) — merkisgæði og staðsetningarsaga einstakra hnúta
- [Staðbundin uppgötvun á mesh-netum](discovery) — leiðarrakning og nágrannaupplýsingar til að skilja uppbyggingu netsins
- [Einingar og staðfærsla](units-and-locale) — snið fyrir vegalengdir og hnit

## Útbreiðslulag

Stillingar kortalaga hafa hlutann **Útbreiðsla (veðurspá)**: litað lag sýnir hvar veðrið lengir drægi útvarpsbands tækisins þíns. Það hefur val um tegund, gagnsæisrennu, klukkustundarrennu (24 tíma spá) og sjálfvirka endurnýjun. Lýsing: [MT_SW-eiginleikar](mt-sw-features). Gögn: Open-Meteo.com (CC BY 4.0). Spáin er sótt fyrir **svæði**: þú getur bætt við nokkrum (allt að 8), minni, stærri, með meiri eða minni smáatriðum (**Bæta við svæði fyrir þessa sýn**, með vali á smáatriðum: venjuleg, nákvæm, mjög nákvæm). Svæði mega skarast; þar sem þau gera það er það með fínna ristinu teiknað efst. Hvert svæði má nefna (nafnareitur við viðbót; ónefnd heita „Svæði 1, 2…“), og þegar þau eru nokkur eru útlínur þeirra teiknaðar á kortið. Hvert svæði er fjarlægt sér með tunnuhnappinum sínum, og **Uppfæra öll svæði** sækir þau öll í einu, hvert innan sinna marka. Svæði eru vistuð á tækinu; sjálfvirk endurnýjun uppfærir þau öll saman þegar elsta spáin er nokkurra klukkustunda gömul.
