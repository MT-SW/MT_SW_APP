---
title: Kaart ja teekonnapunktid
parent: Kasutusjuhend
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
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

# Kaart ja teekonnapunktid

Kaardi ekraan näitab sinu mesh-i sõlmede geograafilisi asukohti koos jagatud teekonnapunktidega.

Veebirakenduses töötavad kaart, sõlmede kaardid, rajad, marsruudikaart ja avastamiskaart MapLibre peal ning [Asukohaplaneerija](#asukohaplaneerija) ja [kaardikihid](#kaardikihid) töötavad seal samuti. Imporditud failid ja levialahinnangud kestavad seni, kuni brauseri vahekaarti uuesti laadid või sulged, ning `.kmz`-faile ei saa importida. Võrguvälised kaardid ja maastiku allalaadimised on ainult Androidi ja töölaua rakendustes.

## Kaardivaade

Kaart näitab:
- **Sõlmede asukohti** — värvilised markerid igale asukohta teatavale sõlmele
- **Teekonnapunkte** — jagatud huvipunkte
- **Sinu asukohta** — sinu praegust GPS-asukohta

### Sõlmede markerid

Iga sõlm, mis teatab asukoha, kuvatakse **sõlme sildina**, mis näitab sõlme lühinime. Silt on värvitud sõlme enda identiteedivärviga (sõlme numbrist tuletatud püsiv värv) — sama silt, mis sõlmede loendis, nii et sõlm näeb igal pool ühesugune. Markeri värv **ei** näita võrgus olekut. Kui sõlme asukoht uueneb reaalajas, markeri vilgub hetkeks. Sildi puudutamine avab selle sõlme üksikasjad.

### Kaardi juhtimine

- **Suumimine** — näpista või kasuta +/- nuppe
- **Liikumine** — lohista, et uurida
- **Keskmine** — puuduta asukohanuppu, et jälgida oma asukohta
- **Sõlme puudutamine** — puuduta sõlme markerit, et näha üksikasju

Ujuv tööriistariba annab kiire ligipääsu kompassile, kaardi tüübi ja kihtide valijale, sõlmede filtritele, asukohaplaneerijale ja asukoha jälgimisele. Puuduta kompassi, et pöörata kaart põhjapoolsesse suunda, või puuduta asukohanuppu, et jälgida oma praegust asukohta. Kui kaart sind jälgib, lülitab kompass selle asemel suuna lukustuse sisse ja välja, nii et kaart pöörleb koos telefoniga. **Google Play** versioonides ilmub nende hulka värskendusnupp, kui on näha võrgukiht; **FOSS**-is ja **töölaual** värskenda võrgukihti selle enda reast kihtide paneelil.

![Kaardi ujuv tööriistariba kompassi, filtri, värskenduse ja asukohanuppudega](../../assets/screenshots/map_controls_overlay.png)

### Kaardi filtreerimine

Puuduta ujuvas tööriistaribas filtrinuppu, et avada **Filtreeri kaarti**. **Kuva** juhib, mida joonistatakse: **Ainult lemmikud**, **Näita teekonnapunkte**, **Näita täpsusringe** ja liugur, mis peidab sõlmed, mida on hiljuti kuuldud. **Sõlme rollid** on kiip iga seadme rolli kohta ning **Kõik** näitab kõiki rolle; valitud kiip tähendab, et see roll on näha. **Sõlmed** kitsendab hulka veel: **Peida võrguvälised sõlmed**, **Näita ainult otseühenduses olevaid sõlmi**, **Ainult allkirjastatud**, **Ainult krüpteeritud**, **Jäta MQTT välja**, **Näita ignoreeritud sõlmi** ja **Kaasa tundmatud** — samad reeglid nagu sõlmede loendi [filtrilülitid](nodes).

Filtrinupu täpp tähendab, et vähemalt üks filter peidab sõlmi — kontrolli seda, enne kui järeldad, et mesh on vaikne. Kui lülitad **Näita teekonnapunkte** välja, peidab see kõik teekonnapunktid, sealhulgas sinu enda. **Näita ignoreeritud sõlmi** lisab need kaardile, mitte ei näita ainult neid — erinevalt sõlmede loendi valikust **Näita ainult ignoreeritud sõlmi**.

## AR-mesh-vaade

Mesh-vaade joonistab sõlmed ja teekonnapunktid üle telefoni kaamerapildi, igaüks selles suunas ja kõrgusel, kus ta asub, koos kauguse ja tema asukoha vanusega. See vajab tagakaamerat ja orientatsioonisensorit, seega ilmub see ainult Androidi telefonidesse, millel on mõlemad, nii Google Play kui FOSS versioonis. Töölaual seda pole. Avamisel küsib see kõigepealt kaameraluba ja seejärel asukohta.

Puuduta kaardi nuppude hulgas planeerija kõrval mesh-vaate nuppu (**Ava mesh-vaade**), et näha kogu mesh-i. Vaade avaneb esmalt **maastiku panoraamina**: taevajoon ümberringi nii, nagu see paistab sinu sõlme asukohast (asukoht ja kõrgus), sõlmed on sellele paigutatud. Kohta muudad nupuga "Algus": sinu sõlm (vaikimisi), see telefon, mõni muu sõlm asukohaga või käsitsi sisestatud asukoht. Antenni kõrgus arvutatakse vaikimisi sõlme kõrgusest ("Sõlmest") ja seda saab seada käsitsi (2, 5, 10, 20, 30 m). Sõlmed joonistatakse nagu kaardil (värviline silt lühinimega), **rohelise** joonega, kui nad seisavad ees oleva harja kohal, ja **punase**, kui hari neid varjab. Lohista, et vaadet pöörata, vali maastiku ulatus (2, 5, 15, 25, 40, 80 või 100 km; see laadib ainult maastikku) ja eraldi "Sõlmed kuni" (25, 50, 100, 200, 500 või 1000 km; vaikimisi 100 km), sõlmed maastiku ulatusest kaugemal joonistatakse ka, kuid neid varjavad ainult laaditud maastikul olevad mäed, ning puuduta sõlme, et avada selle üksikasjad. "Valikud" määrab näidatavate sõlmede antennide kõrguse, raadiohorisondi teguri (4/3 või 1 puhtalt geomeetrilise jaoks), vaatevälja (60°–360°) ning ainult nähtavate sõlmede ja nimede näitamise. "Valikutes" saad sisse lülitada ka **Hooned** (vaikimisi väljas): taevajoont tõstavad OpenStreetMapi hooned. Need laadid alla üks kord ("Laadi hooned alla", ühendatud seadme ümber: kõik hooned kuni 15 km kaugusel, ainult kõrged — kaheksa korrust või 20 m ja rohkem — 25, 50 või 100 km raadiuses) ja need loetakse seadmest, nii et panoraami avamine jääb kiireks; "Kustuta salvestatud hooned" eemaldab need. See on ainult geomeetria: nähtav sõlm võib ikka olla raadiokauguse väljas, mille otsustab planeerija lingiprofiil. Maastik tuleb samast allikast mis planeerija (vajalik on internet) ja meetod MeshRF-i Horizon-vaatest (GPL-3.0). Ülal olev kaameraikoon lülitab kaameravaatesse, kirjeldatud allpool, ja kaamerast tagasi naasmine viib panoraami. Rada või marsruudi jälgimine avaneb otse kaameravaates. Vaadet filtreerivad samad **Filtreeri kaarti** seaded mis kaarti. Sõlmede loendi puudutamise ja hoidmise menüü, sõlme üksikasjade leht, selle kompassi leht, asukohalogi ja marsruudikaart avavad samuti vaate. Sõlmest avades näidatakse ainult seda sõlme ning rada või marsruuti, kust tulid. Panoraam pöörleb koos telefoniga (nupp **Kompass**; vaate puudutamine lülitab kompassi välja, nii et saad ringi vaadata käsitsi). Nupp **Liiguta** näitab sama kaarti nagu põhikaart (taustkaart, suum, sõlmed värviliste siltidena) keskel ristiga: liiguta seda ja lase lahti, ning panoraam joonistatakse uuesti uuest kohast, kuhu iganes alal (**Tagasi minu sõlme juurde** taastab vaikimisi koha). Lüliti **Ainult lemmikud** valikutes näitab ainult lemmiksõlmi. Sõlmed, mis ei teata täpset asukohta, saavad **täpsusringid**: maapinna ring liikumiskaardil, ovaal panoraamil, mida suuruse järgi näed kahtluse ulatust; lülita need valikutes välja. Ulatus, antennide kõrgused, raadiohorisondi tegur ja sõlmede ulatus jäävad meelde. Vaade kasutab samu värve nagu kogu rakendus. Valikutes on ka **Võrguvälise maastik**: nupp "Salvesta maastik" salvestab seadmesse maastiku ümber vaatepunkti kõigi ulatuste jaoks kuni valitud ulatuseni jaotises "Kui palju maastikku salvestada" (2, 5, 15, 25, 40, 80 või 100 km; vaikimisi 100 km) (see võtab umbes kümme kuni mõnikümmend MB, suurus näidatakse). Salvestatud maastik töötab ilma internetita ning panoraam ja lingiplaneerija kasutavad mõlemad seda; "Kustuta salvestatud maastik" eemaldab selle. Maastiku välimus (silutud harjad, oru udu, kivitekstuur, metsad, madala päikese soe valgus) sõltub seadest **Panoraami kvaliteet** jaotises "Rohkem valikuid": _Automaatne_ (vaikimisi: alustab parimast ja astub ise alla, kui pilt hakkab kõikuma), _Parim_, _Väga hea_ või _Hea_ (kerge). Käsitsi valik lülitab automaatrežiimi välja. Hargid on klaasjas gradiendiga ja heleda kontuuriga; kivi- ja metsatekstuur (tera ja tume mets nõlvadel) lülitatakse eraldi sisse seadega **Kivi- ja metsatekstuur** (vaikimisi väljas).

- **Puuduta** sõlme, et avada selle üksikasjade leht, või teekonnapunkti, et avada selle teave.
- **Puuduta ja hoia all** sõlme või teekonnapunkti, et seda leida. Vaade ütleb, kui palju pöörata ja kallutada, telefon kriipsutab, kui lähened, ning vibreerib korra, kui oled sihtmärgil.
- Sõlm, kelle asukoha ebakindlus katab sinu enda koha, ei oma mõttekat suunda, seega läheb see selle asemel radarile all. Suuna telefon allapoole, et radarit suurendada.
- Teekonnapunkti geoaiad on joonistatud kontuuriga ja vaade ütleb, kui oled ühe sees.
- [Signaali mõõdistuse](#signaali-mõõdistus) seansid, mis on kaardil, joonistatakse sinu ümber maapinnale samade värvidega, umbes 300 m raadiuses. Kui mõõdistus salvestab, ütleb vaade seda oma lugemiste arvuga, et saaksid kõndida marsruudil ja jälgida, kuidas levi täitub.

Kui sinu telefoni asukohal pole kõrgust, on sihtmärgid sinuga samal tasapinnal ja vaade ütleb, et kõrgus on ligikaudne. Ilma kaameraloata või siis, kui telefon on liiga kuum, jätkab vaade kompassina.

## Teekonnapunktid

Teekonnapunktid on jagatud huvipunktid, mis on nähtavad kõigile sinu mesh-is.

### Teekonnapunkti loomine

Sinu sõlm peab olema ühendatud — kaart ignoreerib puudutamist ja hoidmist, kui see pole, sest teekonnapunkti salvestamine tähendab selle saatmist eetrisse.

1. Puuduta ja hoia kaarti soovitud kohas all.
2. Sisesta nimi ja valikuline kirjeldus.
3. Vali teekonnapunktile ikoon/emoji.
4. Puuduta **Saada**, et jagada mesh-iga.

Teekonnapunktid saadetakse alati kogu mesh-ile põhikanalil. Erinevalt sõnumist ei saa teekonnapunkti suunata ühele kanalile ega saata otsesõnumina.

### Teekonnapunkti omadused

| Omadus | Kirjeldus |
|----------|-------------|
| Nimi | Lühike identifikaator (kuni 29 tähemärki) |
| Kirjeldus | Valikuline pikem kirjeldus |
| Ikoon | Kaardil nähtav markeri emoji |
| Lukustatud | Kui lukustatud, saab muuta või kustutada ainult looja |
| Aegumine | Valikuline automaatse eemaldamise kuupäev ja kellaaeg |
| Geoaed | Valikuline sisenemis-/väljumishoiatuse ala — vt [Teekonnapunkti geoaiad](#teekonnapunkti-geoaiad) |

### Teekonnapunkti aegumine

Teekonnapunkt jääb alles, kuni see kustutatakse, kui just teekonnapunkti redaktoris ei lülita sisse **Aegub**. Lüliti seab aegumise kaheksa tunni pärast; muuda seda kuupäeva ja kellaaja valijaga. Kui see aeg möödub, eemaldatakse teekonnapunkt, mis sobib ajutistele märkidele, näiteks kogunemiskohtadele, ohtudele või kohtumiskohtadele.

Aegunud teekonnapunktid peidetakse kaardilt automaatselt, et need ekraani ei segaks. Aegumise loendus põhineb sinu valitud absoluutsel ajal, mitte kestusel alates teekonnapunkti loomisest või vastuvõtmisest.

### Teekonnapunkti geoaiad

Iga teekonnapunkt võib määrata ka **geoaia** — hoiatusala —, et sind või teisi teavitataks, kui sõlm sellesse siseneb või sealt lahkub:

1. Määra **geoaia raadius** eelseadistatud kiipidest (või **Väljas**, et keelata), või puuduta **Määra ala kaardil** ja seejärel kaarti kohas, kuhu peab ulatuma nõela ümber olev ring (oma raadius).
2. Kui piirkond on määratud, lülita sisse **Teata sisenemisest** ja/või **Teata väljumisest**.
3. Valikuliselt lülita sisse **Ainult lemmikud**, et piirata hoiatusi lemmiksõlmedega.

Kuna teekonnapunkte (ja nende geoaedu) saadetakse kogu mesh-ile, hoiatatakse vaikimisi ainult **looja**. Kui keegi teine jagab sinuga geoaiaga teekonnapunkti, pakub selle üksikasjade vaade valikut **Teata mulle ületamistest**, et saaksid selle puhul samuti sisenemis- ja väljumishoiatusi.

### Teekonnapunktide haldamine

- Puuduta teekonnapunkti, et näha selle nime, kirjeldust ja geoaia raadiust. **Google Play** versioonis avab esimene puudutus markeri teabemulli — puuduta mullit, et avada teekonnapunkt ise
- **Lukustatud teekonnapunkte** saab mesh-is muuta ainult sõlm, mis need lukustas
- Lukustamata teekonnapunkte saab muuta iga mesh-i liige, kui oled sõlmega ühendatud — salvestamine saadab teekonnapunkti uuesti laiali
- Kustutamise kinnitamine eemaldab sinu enda koopia. Et see eemaldada ka kõigi teiste kaardilt, vali kustutamisdialoogis **Kustuta kõigilt**; see märkeruut ilmub ainult teekonnapunktile, mida sa võid muuta (lukustamata või sinu lukustatud), ja ainult siis, kui oled ühendatud

## Kaardikihid

Puuduta kaardil kihtide ikooni, et avada **Halda kaardikihte**. Siin saad importida oma kattekihte formaatides `.kml`, `.kmz` või GeoJSON, sealhulgas KMZ maapealseid katteid (geograafiliselt seotud pilte, näiteks eksporditud topo- või õhufotosid), mis paigutuvad nende deklareeritud piiridesse. Lisa kiht, valides faili nupuga **Lisa kiht**, avades faili MT_SW-ga või jagades seda teisest rakendusest rakendusse. Sel viisil avatud või jagatud faili keeldutakse, kui see on üle 50 MB (GeoJSON puhul üle 10 MB). **Lisa võrgukiht** võtab selle asemel nime ja `https://` URL-i, mis viitab KML- või GeoJSON-failile (`http://` töötab ka töölaual, Androidis aga ainult `localhost` puhul); see kiht saab siis lehel oma värskendusnupu. Leht kerib ühe lehena, nii et kihtide loend jääb kättesaadavaks ka pikal allalaaditud piirkondade loendil. **Google Play** versioonides laadib tööriistariba värskendusnupp kõik nähtavad võrgukihid korraga uuesti.

Kihi suurus on mälu kaitseks piiratud: GeoJSON-kiht üle 10 MB ning KML või KMZ üle 50 MB keeldutakse importimast ja ei joonistata, ning `.json`-fail, mis pole GeoJSON, keeldutakse. **Google Play** versioonides jäetakse kiht, mille detailsus on suurem, kui kaart jõuab joonistada, joonistamata ja teade nimetab kihi.

Imporditud kihid on loetletud lülitiga, et iga kiht kuvada või peita, ning valikuga see eemaldada. Igal kihil — imporditud või sisseehitatud kattekihil — on sisselülitatuna oma läbipaistvuse liugur, nii et kattekihti saab hääbutada, mitte ainult välja lülitada. See töötab Google Play versioonis, FOSS versioonis ja **töölaual**, mis jagab sama kihtide salvestust ja failivalijat.

### Asukohaplaneerija

**Asukohaplaneerija** hindab raadioleviala saatja jaoks ja joonistab selle kaardile värvikoodiga katteni. Ava see kaardi tööriistariba nupust Asukohaplaneerija või sõlme üksikasjade lehelt nupuga **Hinda levi** (näidatakse ainult sõlmedele, mille asukoht on teada). Vorm koosneb neljast jaotisest:

- **Asukoht / saatja**: nimi, laiuskraad ja pikkuskraad, **Saatja võimsus (W)**, **Sagedus (MHz)**, **Antenni kõrgus (m)** ja **Antenni võimendus (dBi)**. Kiibid nagu **Kasuta praeguse sõlme asukohta** ja **Kasuta kaardi keskpunkti** täidavad koordinaadid.
- **Vastuvõtja**: **Vastuvõtja tundlikkus (dBm)** ja **Vastuvõtja kõrgus (m)**.
- **Simulatsiooni valikud**: **Maksimaalne ulatus (km)**, vahemikus 1 kuni 150.
- **Kuvamine**: **Värvipalett**.

Puuduta **Hinda levi**, et see käivitada. Rakendus arvutab hinnangu ise, kasutades ITU-R P.1812 levimudelit Mapterhorni maastiku kohal, nii Google Play, FOSS, töölaua kui ka veebirakenduses. Maastik laaditakse alla esimesel korral, kui ala hinnatakse, seega see samm vajab võrguühendust; kui see ebaõnnestub, tuleb vorm tagasi koos märkusega kontrollida ühendust. Valmis hinnang lisatakse jaotisse **Halda kaardikihte** levialahinnangu kihina ja kaart liigub sinna.

### Signaali mõõdistus

Asukohaplaneerija ennustab katet; **Signaali mõõdistus** mõõdab seda. Lülita kihtide paneeli all sisse **Salvesta** ja kõnni või sõida oma seadmega. Iga pakett, mida seade kuuleb LoRa kaudu, logitakse koos signaalitugevusega (RSSI ja SNR) ja sinu telefoni asukohaga sel hetkel. Mõõdistus ainult kuulab: see ei saada midagi mesh-i.

![Signaali mõõdistuse juhtnupud seansi salvestamisel, värviselgituse, heatmap-lüliti ja kahe seansiga loend](../../assets/screenshots/map_signal_survey.png)

Iga kord, kui **Salvesta** sisse lülitad, algab uus seanss ja selle väljalülitamine lõpetab selle. Seanss joonistub kaardile salvestamise ajal: värvilised ruudud mööda sinu marsruuti, igaüks tähistab selles tehtud kõige selgemat lugemist. Ruudud on tänavatasemel umbes 50 m laiused ja suurenevad, kui suumid välja, nii et mõõdistus jääb nähtavaks linnatasemel.

- **Värvid** hindavad ruudu parimat SNR-i selle modemi eelseadistuse järgi, millel seanss salvestati, sama hinnang, mida kasutab signaalimõõdik: roheline on hea, kollane rahuldav, oranž halb ja punane liiga nõrk, et sellele loota. Vt [Kuidas signaalimõõdik töötab](signal-meter).
- **Puuduta ruutu**, et näha selle SNR-i ja RSSI-d, mitu lugemist see sisaldab, mitu sõlme seal kuuldi ja millal viimane saabus. Jooned lähevad ruudust iga sinna otse kuuldud sõlmeni, selle sõlme signaali värvis, nii et näed, milline sõlm millist tänavat katab. Joon lõpeb seal, kus sõlm teatab oma asukoha, jagatud täpsusega; sõlm, mis ei jaga asukohta, ei saa joont.
- **Näita soojuskaardina** vahetab ruudud sujuva hõõguga samades värvides. Iga värv hõõgub seal, kus marsruut läbis selle hinnangu ruute, seega koht, kus seisid kaua, ei hõõgu heledamalt kui see, mida mööda sõitsid. Ruute ei saa puudutada, kui soojuskaart on näha.
- **[AR-mesh-vaates](#ar-mesh-vaade)** joonistatakse nähtavad seansid sinu ümber maapinnale.
- **Seansid** on loetletud lüliti all, uusimad esimesena. Silm näitab või peidab seansi kaardil, allalaadimisnupp ekspordib lugemised CSV-failina failile, mille valid, ja prügikast kustutab selle.

Salvestamine on välja lülitatud, kuni sisse lülitad, ning jääb sisse, kuni välja lülitad või rakendus sulgub, seega jätkab asukoha kasutamist ka siis, kui rakendus töötab taustal. Lugemised hoitakse seadme kohta. Need jäävad sinu seadmesse, kui neid ei ekspordi, ja need on kaasatud andmebaasi varukoopiasse. Lugem paigutatakse sinna, kus seade asub: seadme enda GPS-iga, kui selle viimane asukohaparandus on alla 15 sekundi vana; muidu sinu telefoni asukohaga, kui see on alla 15 sekundi vana ja täpne 50 m piires või ei teata üldse täpsust. Kindla asukohaga seade või GPS, mis teatab, et seisab paigal, paigutatakse selle asukohta. Võrgu kaudu ühendatud seadme puhul kasutatakse telefoni asukohta ainult siis, kui seade ei teata enda asukohta, sest seade võib olla mujal. Kui kumbagi pole, ei logita midagi; rea all **Salvesta** ütleb, mis puudu on, nupuga loa andmiseks või asukohaseadete avamiseks. Salvestamine on peatatud ka siis, kui ühtegi seadet pole ühendatud, ja esimesed 15 sekundit pärast ühendumist. Signaali mõõdistus töötab Androidis, iPhone'is/iPadis ja töölaual. Arvutil pole enda asukohta, seega kasutab see ainult ühendatud seadme GPS-asukohta; kuni seade seda pole teatanud, ütleb rea all **Salvesta**, et ootab seda.

## Asukoha jagamine

### Asukoha jagamise sisselülitamine

Sinu sõlm jagab oma GPS-asukohta järgmise põhjal:
- **Edastusintervall** — jagab asukohta fikseeritud ajastijaga
- **Nutikas asukoht** — jagab ainult siis, kui oled piisavalt liikunud; **Minimaalne intervall** määrab lühima vahe edastuste vahel ja **Minimaalne kaugus** selle, kui kaugele pead liikuma
- **Fikseeritud asukoht** — avaldab laiuskraadi, pikkuskraadi ja kõrguse, mille sisestad käsitsi GPS-näidu asemel
- **GPS-režiim** — **Sisse lülitatud**, **Välja lülitatud** või **Pole sellel riistvaral**; pakutakse ainult siis, kui **Fikseeritud asukoht** on väljas

Asukoha käitumist seadistatakse jaotises **Seaded → Seadme sätted → Asukoht**, ja selle salvestamine taaskäivitab sõlme. Ilma ühenduseta avaneb ekraan ainult lugemiseks, koos palvega ühenduda enne midagi muutmist. Täieliku väljade loendi leiad lehelt [Seaded — seade ja kasutaja](settings-radio-user).

### Privaatsuse kaalutlused

> 🔒 **Privaatsus:** Asukohaandmeid edastatakse kõigile sinu kanali sõlmedele. Kui ei soovi oma asukohta jagada, sea **GPS-režiim** väärtusele **Välja lülitatud** või kasuta mujal **Fikseeritud asukohta**. Et asukohta jagada ilma täpselt end näitamata, muuda kanalit jaotises **Seaded → Kanalid**, lülita välja **Täpne asukoht** ja sea selle all olev liugur — kanal avaldab siis ligikaudse ala, mida näidatakse kui ± kaugus, mitte täpse punktina. Kanal, mis pole kindlalt krüpteeritud (ühebaidine võti, vaikevõti või võti puudub põhikanalil või teisesel kanalil, mille põhikanal on üks neist), ei saa edastada täpset asukohta: lüliti on keelatud teatega "Pole saadaval kanalil, mis pole kindlalt krüpteeritud" ja liugur peatub 15 bitis.

## Kaardi allikad

Iga versioon pakub kaardi tööriistaribalt taustkaardi valijat. **Google Play** versioonid avanevad Google'i enda kaardi tüüpidega; **FOSS** ja **töölaud** avanevad MapLibre vektorstiilidega. Taustkaardi valija allosas pakuvad kõik kolm sama rastertaustkaarti:

| Taustkaart | Märkused |
| --- | --- |
| Tavaline / Satelliit / Maastik / Hübriid | Ainult Google Play — Google'i enda kaardi tüübid |
| Liberty | Vaikimisi FOSS-is ja töölaual. Vektortänavakaart |
| Positron | Ainult FOSS ja töölaud. Madala kontrastsusega vektorkaart; hoiab sõlmede markerid selgelt loetavana |
| Dark | Ainult FOSS ja töölaud. Tumedale teemale sobiv vektorkaart |
| OpenStreetMap | Klassikalised rastertänavaplaadid |
| OpenTopoMap | Rasterkujutis topograafiline |
| USGS Topo / USGS Imagery | Ainult USA |
| Esri Topo / Esri Imagery | Topograafiline ja satelliidikujutis |

Kattekihte saab taustkaardi peale sisse lülitada kihtide paneelilt:

- **Ilmaradar** — NOAA NEXRAD peegeldus (ainult USA)
- **Varjutus** — maastiku reljeef veebipõhisest plaadiallikast, ainult **FOSS**-is ja **töölaual**; Google
  Play joonistab varjutuse selle asemel allalaaditud võrguvälisest maastikust. Kasulik, et mõista, miks link
  ebaõnnestub, sest LoRa ulatust piirab maastik

### Oma plaadiallika lisamine

Iga XYZ-plaadi lõpp-punkti saab lisada taustkaardina igal versioonil ja töölaual. Ava taustkaardi valija all **Halda kohandatud plaadiallikaid** ja kleebi URL-mall, kasutades `{z}`, `{x}` ja `{y}` — ning `{s}`, kui pakkuja kasutab pöörlevaid alamdomeene. Näiteks riigi kaardiplatvorm:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

**Androidis** peab mall kasutama `https://`-i; tavaline `http://` töötab ainult `localhost`-i puhul.

Plaadid vahemällu salvestatakse kettale, nii et liikumine ei lae uuesti alla seda, mida just vaatasid.

**Androidis** impordib sama ekraan ka kohaliku `.mbtiles`-arhiivi täielikuks võrguvabaks kasutamiseks.

**FOSS**-i versioonides vali kõigepealt vektortaustkaart — Liberty, Positron või Dark —, sest allalaadimine on määratud vektorstiili järgi ja **Alusta allalaadimist** jääb rastertaustkaardi juures keelatuks. Too ekraanile ala, mida soovid, ja puuduta kihtide paneeli jaotises **Vahemälu haldur** nuppu **Alusta allalaadimist**: see loob peatatud paketi, mis katab praeguse suumi ja kaks taset sügavamale. Vajuta paketi reas mängunuppu, et alla laadida. Kui võrguvaba andmebaas avatakse, näitab jaotis edenemisriba. Kui seda ei saa avada, loeb jaotis **Võrguvälised kaardid pole selles seadmes saadaval** ja **Alusta allalaadimist** jääb keelatuks. Kui ala ei saa salvestada, loeb jaotis **Seda ala ei saanud võrguväliseks kasutamiseks salvestada**.

**Google Play** versioonis laadib kihtide paneeli jaotis **Võrguvälise haldur** alla oma võrguvälised piirkonnad — vee, teede ja halduspiiride andmed, mis on eraldatud avalikust Protomapsi taustkaardi andmestikust ja joonistatud otse kaardikujunditena, mitte rasterplaatidena. Too ekraanile soovitud ala, puuduta **Alusta allalaadimist** ja kui see lõpeb, lülita sisse **Näita kaardil**, et see joonistada. Lüliti on vaikimisi väljas, nii et allalaadimine ei kata elavat kaarti ilma küsimata. Võrguühenduseta nimetab see ka vaates olevad kohad ja veekogud. **Töölaual** ei ole võrguvälisi taustkaardi allalaadimisi, kuigi allpool kirjeldatud võrguvaline maastik seal töötab.

### Võrguvaline maastik

Varjutust ja kõrgusjooni saab samuti alla laadida võrguvaliseks kasutamiseks, nii et allalaaditud ala näitab ka võrguühenduseta, miks link ebaõnnestub. Maastikuandmed pärinevad Mapterhornist ja on kaardil tunnustatud. **Google Play** versioonis on igal allalaaditud piirkonnal jaotises **Võrguvaline haldur** nupp **Laadi maastik alla**. Maastik kuulub selle piirkonna külge ja jagab selle salvestuspiirangut, ning liiga suur ala maastiku jaoks palub sul suumida sisse või valida väiksem piirkond. Kui maastik on alla laaditud, asendub nupp lülititega **Varjutus** ja **Kontuurid**, mõlemad väljas, kuni sisse lülitad. Varjutus joonistub täistugevusega kuni ühe suumitaseme kaugusele sügavaimast sellele kohale allalaaditud maastikust, hääbub poole tugevuseni kahe taseme kaugusel ja kaob kolme taseme kaugusel; kontuurid joonistuvad edasi. **Google Play** versioonis pakub **Varjutus** sisselülitamisel ka **Varjuta orud**, vaikimisi väljas, mis tumestab orud ja kurud selle järgi, kui vähe taevast nad näevad, sõltumata sellest, millisesse suunda nad valguse poole jäävad. **FOSS**-i ja **töölaua** versioonides on kihtide paneelil oma jaotis **Võrguvaline maastik**: too ala ekraanile, puuduta **Alusta allalaadimist** ja varjutus ning kontuurid joonistuvad sellest hetkest automaatselt, kui allalaaditud ala on nähtaval.

### Võrguühenduseta olek

Pilt tekstiga **Võrguvaline — näitab vahemällu salvestatud kaardiandmeid** ilmub kaardi peale alati, kui seadmel pole võrguühendust. **Google Play** versioonides, kui oled importinud kohaliku `.mbtiles`-arhiivi, lülitub kaart sellele automaatselt samal hetkel, kui võrk katkeb — lülitit meeles pidada ei ole — ja lülitub tagasi, kui oled uuesti ühendatud, kui just vahepeal pole valinud mõnda muud taustkaarti. **FOSS**-i versioonides joonistub allalaaditud võrguvaline ala ise edasi; pilt on seal ainult teaberiba. **Töölaud** laadib alla võrguvalise maastiku, kuid mitte taustkaardi pakette, seega on pilt seal samuti ainult teavitav.

## Seotud teemad

- [Sõlmed](nodes) — vaata ja filtreeri oma sõlmede loendit
- [Sõlme mõõdikud](node-metrics) — signaali kvaliteet ja asukohaajalugu üksikute sõlmede kohta
- [Kohalik mesh-i avastamine](discovery) — marsruudikaart ja naabriinfo mesh-i ülesehituse mõistmiseks
- [Ühikud ja keel](units-and-locale) — kauguste ja koordinaatide kuvamise vormingud

## Levikukiht

Kaardikihtide seadetes on jaotis **Levi (ilmaprognoos)**: värviline kiht näitab, kus ilm pikendab sinu raadioriba ulatust. Seal on valik liigi, läbipaistvuse liugur, tunnivalija (24-tunnine prognoos) ja automaatne värskendamine. Kirjeldus: [MT_SW funktsioonid](mt-sw-features). Andmed: Open-Meteo.com (CC BY 4.0). Prognoos laaditakse alla **aladele**: võid lisada mitu (kuni 8), väiksemaid, suuremaid, rohkem või vähem üksikasjalikke (**Lisa ala sellele vaatele**, detailsuse valikuga: tavaline, üksikasjalik, väga üksikasjalik). Alad võivad kattuda; kui kattuvad, joonistatakse peale see, millel on peenem võrk. Igale alale saab anda nime (nimeväli lisamisel; nimetamata alad on "Ala 1, 2…"), ja kui neid on mitu, joonistatakse nende piirjooned kaardile. Iga ala eemaldatakse eraldi oma prügikasti nupuga ning **Uuenda kõiki alasid** laadib need kõik korraga alla, igaüks oma piiride piires. Alad salvestatakse seadmesse; automaatne värskendamine uuendab need kõik koos, kui vanim prognoos on mõne tunni vana.
