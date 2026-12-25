---
title: Zemljevid in točke poti
parent: Uporabniški priročnik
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

# Zemljevid in točke poti

Zaslon Zemljevid prikazuje zemljepisne položaje vozlišč v vaši mreži in skupne točke poti.

V spletni aplikaciji zemljevid, zemljevidi vozlišč, sledi, zemljevid poti z usmerjevalnikom (traceroute) in zemljevid odkrivanja delujejo na MapLibre; [Načrtovalnik postaj](#načrtovalnik-postaj) in [plasti zemljevida](#plasti-zemljevida) delujejo tam prav tako. Uvoženi datoteke in ocene pokritosti ostanejo do ponovnega nalaganja ali zaprtja zavihka brskalnika, datoteke `.kmz` pa ni mogoče uvoziti. Zemljevidi brez povezave in prenosi reliefa so na voljo samo v aplikacijah za Android in namizje.

## Pogled zemljevida

Zemljevid prikazuje:
- **Položaje vozlišč** — barvne oznake za vsako vozlišče, ki poroča lokacijo
- **Točke poti** — skupne zanimive točke
- **Vaš položaj** — vaša trenutna lokacija GPS

### Oznake vozlišč

Vsako vozlišče, ki poroča položaj, je prikazano kot oznaka **čipa vozlišča** s kratkim imenom vozlišča. Čip je obarvan z lastno barvo identitete vozlišča (stabilna barva, izpeljana iz njegove številke vozlišča) — enak čip kot na seznamu vozlišč, zato je vozlišče povsod videti enako. Barva oznake **ne** kaže, ali je vozlišče na spletu ali brez povezave. Ko se položaj vozlišča posodobi v živo, njegova oznaka za trenutek utripa. Dotik čipa odpre podrobnosti tega vozlišča.

### Upravljanje zemljevida

- **Približanje** — stisnite s prstoma ali uporabite gumba +/-
- **Premikanje** — povlecite za raziskovanje
- **Središče** — tapnite gumb lokacije, da zemljevid sledi vašemu položaju
- **Dotik vozlišča** — tapnite oznako vozlišča za ogled podrobnosti

Lebdeča orodna vrstica omogoča hiter dostop do kompasa, izbirnikov vrste zemljevida in plasti, filtrov vozlišč, Načrtovalnika postaj in sledenja lokaciji. Tapnite kompas, da zemljevid ponovno usmerite proti severu, ali tapnite gumb lokacije, da sledite svojemu trenutnemu položaju. Medtem ko zemljevid sledi vam, kompas namesto tega vklopi ali izklopi zaklep smeri, tako da se zemljevid vrti skupaj s telefonom. Pri gradnjah za **Google Play** se med njima pojavi gumb za osvežitev, kadar je prikazana omrežna plast; pri **FOSS** in **Namizju** pa omrežno plast osvežite v njeni lastni vrstici v listu plasti.

![Lebdeča orodna vrstica zemljevida s kompasom, filtrom, osvežitvijo in gumbi lokacije](../../assets/screenshots/map_controls_overlay.png)

### Filtriranje zemljevida

Tapnite gumb filtra v lebdeči orodni vrstici, da odprete **Filtriraj zemljevid**. **Prikaz** določa, kaj se riše: **Samo priljubljeni**, **Prikaži točke poti**, **Prikaži kroge natančnosti** in drsnik, ki skrije vozlišča, od katerih dolgo ni bilo slišati. **Vloge vozlišč** so čip za vsako vlogo naprave ter **Vse**, da prikažete vse vloge; izbran čip pomeni, da je ta vloga prikazana. **Vozlišča** dodatno zožijo nabor z možnostmi **Skrij vozlišča brez povezave**, **Prikaži samo neposredna vozlišča**, **Samo podpisana**, **Samo šifrirana**, **Izključi MQTT**, **Prikaži prezrta vozlišča** in **Vključi neznana** — enaka pravila kot [preklopniki filtra](nodes) na seznamu vozlišč.

Pika na gumbu filtra pomeni, da vsaj en filter skriva vozlišča — preverite jo, preden zaključite, da je mreža tiha. Če izklopite **Prikaži točke poti**, se skrije vsaka točka poti, tudi vaša. **Prikaži prezrta vozlišča** jih doda na zemljevid, namesto da bi prikazal samo njih — za razliko od možnosti **Prikaži samo prezrta vozlišča** na seznamu vozlišč.

## Pogled mreže v AR

Pogled mreže riše vozlišča in točke poti čez kamero telefona, vsako v smeri in na višini, kjer stoji, z razdaljo in starostjo njegovega položaja. Potrebuje zadnjo kamero in senzor orientacije, zato se pojavi samo na telefonih Android, ki imajo oboje, v gradnjah za Google Play in FOSS. Na namizju ni na voljo. Ob odprtju zahteva dostop do kamere, nato do lokacije.

Dotaknite se gumba pogleda mreže (**Odpri pogled mreže**) med gumbi zemljevida, poleg načrtovalnika, da vidite celotno mrežo. Pogled se najprej odpre kot **panorama terena**: obzorje na vse strani, kakor se vidi z mesta, kjer stoji vaše vozlišče (njegov položaj in višina), z vozlišči, postavljenimi ob njem. Mesto spremenite z gumbom »Od«: vaše vozlišče (privzeto), ta telefon, katero koli drugo vozlišče s položajem ali položaj, vnesen ročno. Višina antene se privzeto izračuna iz nadmorske višine vozlišča (»Od vozlišča«), nastavite pa jo lahko tudi ročno (2, 5, 10, 20, 30 m). Vozlišča so narisana kot na zemljevidu (barvna značka s kratkim imenom) z **zeleno** obrobo, kadar stojijo nad grebenom pred njimi, in **rdečo**, kadar jih greben skriva. Povlecite za obračanje pogleda, izberite doseg terena (2, 5, 15, 25, 40, 80 ali 100 km; naloži samo teren) in ločeno »Vozlišča do« (25, 50, 100, 200, 500 ali 1000 km; privzeto 100 km); vozlišča zunaj dosega terena so še vedno narisana in skrita samo z griči znotraj naloženega terena. Tapnite vozlišče, da odprete njegove podrobnosti. »Možnosti« nastavijo višino anten prikazanih vozlišč, faktor radijskega obzorja (4/3 ali 1 za čisto geometrijskega), vidno polje (60°–360°) ter prikaz samo vozlišč v vidnem polju in imen. V »Možnostih« lahko vklopite tudi **Stavbe** (privzeto izklopljeno): obzorje se dvigne za stavbe iz OpenStreetMap. Stavbe prenesete enkrat (»Prenesi stavbe«, okoli vašega priključenega radia: vse stavbe do 15 km, samo visoke — osem nadstropij ali 20 m in več — pri 25, 50 ali 100 km), berejo pa se iz naprave, zato odpiranje panorame ostane hitro; »Izbriši shranjene stavbe« jih odstrani. Gre samo za geometrijo: vozlišče v vidnem polju je lahko še vedno izven radijskega dosega, o čemer odloča profil povezave v načrtovalniku. Teren prihaja iz istega vira kot v načrtovalniku (potrebna je internetna povezava), metoda pa iz pogleda Horizon projekta MeshRF (GPL-3.0). Ikona kamere na vrhu preklopi na pogled kamere, opisan spodaj, iz kamere pa se vrnete v panoramo. Sled ali usmerjevalnik poti se odpreta neposredno v pogledu kamere. Pogled filtrirajo iste nastavitve **Filtriraj zemljevid** kot zemljevid. Meni s pridržanim dotikom na seznamu vozlišč, stran podrobnosti vozlišča, njegov list kompasa, njegov dnevnik položajev in zemljevid usmerjevalnika poti prav tako odprejo pogled. Odprt iz vozlišča prikazuje samo to vozlišče ter sled ali pot, od koder ste prišli. Panorama se vrti s telefonom (gumb **Kompas**; dotik pogleda izklopi kompas, da lahko gledate sami). Gumb **Premakni** prikaže isti zemljevid kot glavni (podlaga, približanje, vozlišča kot barvne značke) s križcem na sredini: premaknite ga in spustite, panorama pa se nariše znova z novega mesta, kjerkoli na območju (**Nazaj na moje vozlišče** povrne privzeto mesto). Stikalo **Samo priljubljena** v »Možnostih« prikaže samo priljubljena vozlišča. Vozlišča, ki ne poročajo točnega položaja, dobijo **kroge natančnosti**: krog na tleh na zemljevidu premika, elipso velikosti negotovosti v panorami; izklopite jih v »Možnostih«. Doseg, višine anten, faktor radijskega obzorja in doseg vozlišč se zapomnijo. Pogled uporablja iste barve kot preostala aplikacija. »Možnosti« vsebujejo tudi **Teren brez povezave**: gumb »Shrani teren« shrani v napravo teren okoli mesta, s katerega gledate, za vsak doseg do tistega, izbranega v »Koliko terena shraniti« (2, 5, 15, 25, 40, 80 ali 100 km; privzeto 100 km) (zavzame od približno deset do nekaj deset MB, velikost pa je prikazana). Shranjen teren deluje brez interneta, panorama in načrtovalnik povezave pa ga uporabljata oba; »Izbriši shranjen teren« ga odstrani. Videz terena (zglajeni grebeni, dolinska megla, tekstura skal, gozdovi, topla svetloba nizkega sonca) je odvisen od nastavitve **Kakovost panorame** v »Več možnosti«: _Samodejno_ (privzeto: začne z najboljšo in se sama spusti nižje, ko slika začne trzati), _Najboljša_, _Zelo dobra_ ali _Dobra_ (lahka). Ročna izbira izklopi samodejni način. Grebeni imajo steklast prelivni prehod s svetlo obrobo; tekstura skal in gozda (zrnatost in temen gozd na pobočjih) se vklopi ločeno z nastavitvijo **Tekstura skal in gozda** (privzeto izklopljena).

- **Tapnite** vozlišče, da odprete njegovo stran s podrobnostmi, ali točko poti, da odprete njene podatke.
- **Pridržite dotik** vozlišča ali točke poti, da jo poiščete. Pogled pove, koliko se je treba obrniti in nagniti, telefon ob približevanju zavibrira, ob cilju pa enkrat utripne.
- Vozlišče, katerega negotovost položaja pokriva vaše mesto, nima smiselne smeri, zato je namesto tega na radarju na dnu. Usmerite telefon navzdol, da povečate radar.
- Ograje točk poti so obrobljene, pogled pa pove, kdaj ste znotraj ene.
- [Seje meritve signala](#meritev-signala), prikazane na zemljevidu, so narisane na tleh okoli vas, v istih barvah, do približno 300 m. Medtem ko seja snema, pogled to pove s številom meritev, tako da lahko prehodite pot in gledate, kako se pokritost zapolnjuje.

Kadar položaj vašega telefona nima nadmorske višine, so cilji v isti višini kot vi, pogled pa pove, da je višina približna. Brez dostopa do kamere ali kadar je telefon pregret, pogled deluje naprej kot kompas.

## Točke poti

Točke poti so skupne zanimive točke, vidne vsem v vaši mreži.

### Ustvarjanje točke poti

Vaše vozlišče mora biti povezano — zemljevid ob pridržanem dotiku brez povezave ne naredi ničesar, ker shranjevanje točke poti pomeni, da jo oddajate.

1. Pridržite dotik zemljevida na želenem mestu.
2. Vnesite ime in po želji opis.
3. Izberite ikono/emotikon za točko poti.
4. Tapnite **Pošlji**, da jo delite z mrežo.

Točke poti se vedno oddajajo vsej mreži na glavnem kanalu. Za razliko od sporočila točke poti ni mogoče nasloviti na en kanal ali poslati kot neposredno sporočilo.

### Lastnosti točke poti

| Lastnost | Opis |
|----------|-------------|
| Ime | Kratek identifikator (največ 29 znakov) |
| Opis | Neobvezen daljši opis |
| Ikona | Vizualni označevalni emotikon na zemljevidu |
| Zaklenjeno | Če je zaklenjeno, lahko urejuje ali briše samo ustvarjalec |
| Iztek | Neobvezen datum in čas samodejne odstranitve |
| Ograja | Neobvezno območje opozorila ob vstopu/izstopu — glejte [Geografske ograde točk poti](#geografske-ograde-točk-poti) |

### Iztek točke poti

Točka poti ostane, dokler je ne izbrišete, razen če v urejevalniku točk poti vklopite **Poteče**. Stikalo nastavi iztek osem ur vnaprej; spremenite ga z izbirnikoma **Datum** in **Čas**. Ko ta čas mine, se točka poti odstrani, kar ustreza začasnim oznakam, kot so zbirna mesta, nevarnosti ali mesta srečanja.

Potekle točke poti se samodejno skrijejo z zemljevida, da ne zamašijo prikaza. Odštevanje do izteka temelji na absolutnem času, ki ste ga izbrali, ne na trajanju od trenutka, ko je bila točka poti ustvarjena ali sprejeta.

### Geografske ograde točk poti

Vsaka točka poti lahko določi tudi **geografsko ograjo** — območje opozorila —, tako da vi ali drugi dobite obvestilo, kadar vozlišče vstopi vanjo ali iz nje izstopi:

1. Nastavite **polmer ograje** z vnaprej pripravljenimi čipi (ali **Izklop**, da jo onemogočite), ali tapnite **Določi območje na zemljevidu** in nato zemljevid na mestu, do katerega naj sega krog okoli zatiča (lasten polmer).
2. Ko je območje nastavljeno, vklopite **Obvesti ob vstopu** in/ali **Obvesti ob izstopu**.
3. Po želji vklopite **Samo priljubljeni**, da omejite opozorila na priljubljena vozlišča.

Ker se točke poti (in njihove ograje) oddajajo vsej mreži, je privzeto opozorjen samo **ustvarjalec**. Če vam kdo drug deli točko poti z ograjo, njen pogled podrobnosti ponudi možnost **Obvesti me o prehodih**, tako da lahko prejmete tudi opozorila o vstopu in izstopu zanjo.

### Upravljanje točk poti

- Tapnite točko poti, da vidite njeno ime, opis in polmer ograje. Pri gradnjah za **Google Play** prvi dotik odpre oblaček z informacijami o oznaki — tapnite oblaček, da odprete samo točko poti
- **Zaklenjene točke poti** na mreži lahko spremeni samo vozlišče, ki jih je zaklenilo
- Odklenjene točke poti lahko ureja kateri koli član mreže, medtem ko ste povezani z vozliščem — shranjevanje točko poti ponovno oddaja
- Potrditev brisanja odstrani vašo lastno kopijo. Če jo želite odstraniti tudi z zemljevidov vseh drugih, v pogovornem oknu za brisanje izberite **Izbriši za vse**; to polje se pojavi samo za točko poti, ki jo smete spremeniti (odklenjeno ali zaklenjeno z vaše strani), in samo medtem ko ste povezani

## Plasti zemljevida

Tapnite ikono plasti na zemljevidu, da odprete **Upravljanje plasti zemljevida**. Uvozite lastne prekrivne plasti v formatu `.kml`, `.kmz` ali GeoJSON, vključno s prekrivnimi slikami na tleh KMZ (georeferencirane slike, na primer izvoženi topografski ali zračni ploščici), ki se prilegajo na njihove navedene meje. Dodate jo tako, da izberete datoteko z **Dodaj plast**, odprete datoteko z MT_SW ali jo v aplikacijo delite iz druge aplikacije. Datoteka, odprta ali deljena na ta način, je zavrnjena, če je večja od 50 MB (10 MB za GeoJSON). **Dodaj omrežno plast** namesto tega zahteva ime in naslov `https://`, ki kaže na datoteko KML ali GeoJSON (`http://` deluje tudi na namizju, na Androidu pa samo za `localhost`); ta plast nato v listu dobi svoj gumb za osvežitev. List se pomika kot ena sama stran, tako da je seznam plasti dosegljiv tudi pod dolgim seznamom prenesenih regij. Pri gradnjah za **Google Play** gumb za osvežitev na orodni vrstici znova naloži vse vidne omrežne plasti hkrati.

Velikost plasti je omejena zaradi pomnilnika: plast GeoJSON, večja od 10 MB, in KML ali KMZ, večja od 50 MB, sta zavrnjeni ob uvozu in se ne rišeta, datoteka `.json`, ki ni GeoJSON, pa je zavrnjena. Pri gradnjah za **Google Play** plast s preveč podrobnostmi, kot jih zemljevid lahko riše, ostane neizrisana, sporočilo pa jo poimenuje.

Uvožene plasti so navedene s preklopnikom za prikaz/skrivanje vsake in možnostjo odstranitve. Vsaka plast — uvožena ali vgrajena prekrivna — ima med vklopom lastni drsnik prosojnosti, tako da lahko prekrivno plast zbledite, namesto da jo samo izklopite. To deluje v gradnji za Google Play, v gradnji FOSS in na **Namizju**, ki deli isto shrambo plasti in izbirnik datotek.

### Načrtovalnik postaj

**Načrtovalnik postaj** oceni pokritost RF za oddajnik in jo riše na zemljevid kot barvno označen prekrivni sloj. Odprete ga z gumbom Načrtovalnika postaj v orodni vrstici zemljevida ali iz strani podrobnosti vozlišča z **Oceni pokritost** (prikazano samo za vozlišča z znanim položajem). Obrazec ima štiri razdelke:

- **Postaja / oddajnik**: ime, zemljepisna širina in dolžina, **Moč TX (W)**, **Frekvenca (MHz)**, **Višina antene (m)** in **Ojačanje antene (dBi)**. Čipi, kot sta **Uporabi trenutni položaj vozlišča** in **Uporabi središče zemljevida**, izpolnijo koordinate.
- **Sprejemnik**: **Občutljivost sprejemnika (dBm)** in **Višina sprejemnika (m)**.
- **Možnosti simulacije**: **Največji doseg (km)**, od 1 do 150.
- **Prikaz**: **Barvna paleta**.

Tapnite **Oceni pokritost**, da ga zaženete. Aplikacija oceno izračuna sama, z modelom širjenja ITU-R P.1812 nad reliefom Mapterhorn, enako v Google Play, FOSS, na namizju in v spletni aplikaciji. Teren se prenese ob prvi oceni območja, zato ta korak potrebuje omrežno povezavo; če ne uspe, se obrazec vrne z opombo, naj preverite povezavo. Končana ocena se doda pod **Upravljanje plasti zemljevida** kot plast ocene pokritosti, zemljevid pa se premakne nanjo.

### Meritev signala

Načrtovalnik postaj napoveduje pokritost; **Meritev signala** jo meri. Na dnu lista plasti vklopite **Snemaj**, nato hodite ali vozite z radiem. Vsak paket, ki ga radio sliši prek LoRa, se zabeleži z močjo signala (RSSI in SNR) in položajem vašega telefona v tistem trenutku. Meritev samo posluša: na mrežo ne pošlje ničesar.

![Kontrole meritve signala med snemanjem seje, z barvno legendo, stikalom za toplotno karto in dvema seznamljenima sejama](../../assets/screenshots/map_signal_survey.png)

Vsakič, ko vklopite **Snemaj**, se začne nova seja, izklop pa jo konča. Seja se na zemljevidu riše med snemanjem: barvni kvadratki ob vaši poti, vsak predstavlja najjasnejšo meritev znotraj njega. Kvadratki so na ulični ravni široki približno 50 m in se povečujejo, ko se oddaljujete, tako da je meritev vidna tudi na ravni mesta.

- **Barve** ocenijo najboljši SNR kvadratka glede na prednastavitev modema, na kateri je bila seja posneta, enako oceno kot pri merilniku signala: zelena je dobra, rumena zadostna, oranžna slaba in rdeča prešibka za zanesljivo uporabo. Glejte [Kako deluje merilnik signala](signal-meter).
- **Tapnite kvadratek** za njegov SNR in RSSI, koliko meritev vsebuje, koliko vozlišč je bilo tam slišanih in kdaj je prišla zadnja. Črte potekajo od kvadratka do vsakega vozlišča, ki je bilo tam slišano neposredno, v barvi signala tega vozlišča, tako da vidite, katero vozlišče pokriva katero ulico. Črta se konča tam, kjer vozlišče poroča svoj položaj, z natančnostjo, ki jo deli; vozlišče, ki ne deli položaja, nima črte.
- **Prikaži kot toplotno karto** zamenja kvadratke z gladkim sijajem v istih barvah. Vsaka barva sveti tam, kjer je pot šla skozi kvadratke s to oceno, zato mesto, kjer ste stali dlje časa, ne sveti močneje od mesta, kjer ste samo peljali mimo. Med prikazom toplotne karte kvadratkov ni mogoče tapniti.
- **V [pogledu mreže AR](#pogled-mreže-v-ar)** so vidne seje naslikane na tla okoli vas.
- **Seje** so navedene pod stikalom, najnovejša najprej. Oko prikaže ali skrije sejo na zemljevidu, gumb za prenos izvozi njene meritve kot CSV v datoteko, ki jo izberete, koš pa jo izbriše.

Snemanje je izklopljeno, dokler ga ne vklopite, in ostane vklopljeno, dokler ga ne izklopite ali se aplikacija ne zapre, zato uporablja lokacijo tudi, ko aplikacija deluje v ozadju. Meritve se hranijo za vsak radio posebej. Ostanejo v vaši napravi, razen če jih izvozite, in so vključene v varnostno kopijo podatkov. Meritev se postavi tam, kjer je radio: z lastnim GPS radia, dokler je njegov zadnji fiks star manj kot 15 sekund, sicer z vašim fiksom telefona, če je ta star manj kot 15 sekund in natančen na 50 m ali pa ne poroča natančnosti. Radio s fiksnim položajem ali GPS, ki poroča, da miruje, se postavi na ta položaj. Za radio, povezan prek omrežja, se položaj telefona uporabi samo, dokler radio sam ne poroča svojega položaja, saj je radio lahko nekje drugje. Če ni nobenega, se ne zabeleži nič; vrstica pod **Snemaj** pove, kaj manjka, z gumbom za dodelitev dostopa ali odprtje nastavitev lokacije. Snemanje je prav tako začasno ustavljeno, dokler noben radio ni priključen, in prvih 15 sekund po povezavi. Meritev signala deluje v Androidu, na iPhone/iPad in na namizju. Računalnik nima lastne lokacije, zato uporablja samo položaj GPS priključenega radia; dokler radio ne poroči svojega položaja, vrstica pod **Snemaj** pove, da na njega čaka.

## Deljenje položaja

### Vklop deljenja položaja

Vaše vozlišče deli položaj GPS na podlagi:
- **Interval oddajanja** — deli položaj na stalnem časovniku
- **Pametni položaj** — deli samo, ko se premaknete dovolj daleč; **Najkrajši interval** določa najkrajši presledek med oddajami, **Najmanjša razdalja** pa, kako daleč se morate premakniti
- **Fiksni položaj** — objavi zemljepisno širino, dolžino in nadmorsko višino, ki jih vnesete ročno, namesto branja GPS
- **Način GPS** — **Vklopljen**, **Izklopljen** ali **Ni prisoten** na tej strojni opremi; ponujen samo, kadar je **Fiksni položaj** izklopljen

Vedenje položaja nastavite v **Nastavitve → Konfiguracija naprave → Položaj**; shranjevanje ponovno zažene vozlišče. Brez povezave se zaslon odpre samo za branje, s pozivom, naj se povežete, preden kar koli spremenite. Za celoten seznam polj glejte [Nastavitve — radio in uporabnik](settings-radio-user).

### Vidiki zasebnosti

> 🔒 **Zasebnost:** Podatki o položaju se oddajajo vsem vozliščem na vašem kanalu. Če ne želite deliti svoje lokacije, nastavite **Način GPS** na **Izklopljen** ali uporabite **Fiksni položaj** nekje drugje. Če želite še vedno deliti položaj, ne da bi se natančno določili, uredite kanal v **Nastavitve → Kanali**, izklopite **Natančna lokacija** in nastavite drsnik pod njim — kanal nato objavi približno območje, prikazano kot ± razdalja, namesto točne točke. Kanal, ki ni varno šifriran (ključ z enim bajtom, privzeti ključ ali brez ključa na glavnem kanalu ali na sekundarnem, katerega glavni je eden od teh), ne more nositi natančnega položaja: stikalo je onemogočeno s sporočilom „Ni na voljo na kanalu, ki ni varno šifriran“, drsnik pa se ustavi pri 15 bitih.

## Viri zemljevidov

Vsaka gradnja ponuja izbirnik osnovnega zemljevida v orodni vrstici zemljevida. Gradnje za **Google Play** se odprejo na lastnih vrstah zemljevidov Googla; gradnje **FOSS** in **Namizje** se odprejo na vektorskih slogih MapLibre. Nižje v izbirniku osnovnega zemljevida vse tri ponujajo iste rastrske osnovne zemljevide:

| Osnovni zemljevid | Opombe |
| --- | --- |
| Normalno / satelit / teren / hibrid | Samo Google Play — lastne vrste zemljevidov Googla |
| Liberty | Privzeto na FOSS in Namizju. Vektorski cestni zemljevid |
| Positron | Samo FOSS in Namizje. Vektorski zemljevid z nizkim kontrastom; oznake vozlišč ostanejo berljive čez njega |
| Dark | Samo FOSS in Namizje. Vektorski zemljevid, primeren za temne teme |
| OpenStreetMap | Klasične rastrske cestne ploščice |
| OpenTopoMap | Rastrska topografska |
| USGS Topo / USGS Imagery | Samo pokritost ZDA |
| Esri Topo / Esri Imagery | Topografski in satelitski posnetki |

Prekrivne plasti lahko vklopite čez katerikoli osnovni zemljevid iz lista plasti:

- **Vremenski radar** — odbojnost NOAA NEXRAD (pokritost ZDA)
- **Senčenje reliefa** — reliefni prikaz iz spletnega vira ploščic, samo na **FOSS** in **Namizju**; Google Play riše senčenje reliefa iz prenesenega terena brez povezave; koristno za razumevanje, zakaj povezava ne uspe, ker je doseg LoRa omejen z reliefom

### Dodajanje lastnega vira ploščic

Vsako končno točko vzorca XYZ ploščic lahko dodate kot osnovni zemljevid na vsaki različici in na namizju. Odprite **Upravljanje lastnih virov ploščic** na dnu izbirnika osnovnega zemljevida in prilepite predlogo naslova z `{z}`, `{x}` in `{y}` — plus `{s}`, če ponudnik uporablja rotirajoče poddomene. Na primer nacionalna kartografska služba:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Na **Androidu** mora predloga uporabljati `https://`; običajni `http://` deluje samo za `localhost`.

Ploščice se predpomnijo na disku, zato premikanje ne prenese znova tistega, kar ste pravkar gledali.

Na **Androidu** isti zaslon uvozi tudi lokalni arhiv `.mbtiles` za popolnoma brezpovezavno uporabo.

Na gradnjah **FOSS** najprej izberite vektorski osnovni zemljevid — Liberty, Positron ali Dark —, ker je prenos določen za vektorski slog, **Začni prenos** pa ostane onemogočen nad rastrskim. Izberite območje, ki ga želite na zaslonu, nato tapnite **Začni prenos** v razdelku **Upravljalnik predpomnilnika** lista plasti: to ustvari zaustavljen paket, ki pokriva trenutno približanje in dve ravni globlje. Pritisnite predvajanje v vrstici paketa, da ga prenesete. Medtem ko se odpira brezpovezavna baza, razdelek prikaže vrstico napredka. Če je ni mogoče odpreti, razdelek piše **Zemljevidi brez povezave na tej napravi niso na voljo** in **Začni prenos** ostane onemogočen. Če območja ni mogoče shraniti, razdelek piše **Tega območja ni mogoče shraniti za uporabo brez povezave**.

Pri **Google Play** razdelek **Upravitelj brez povezave** v listu plasti prenese lastne brezpovezavne regije — vodo, ceste in upravne meje, izluščene iz javnega nabora podatkov osnovnega zemljevida Protomaps, ki se rišejo neposredno kot oblike zemljevida, ne kot rastrske ploščice. Izberite območje, tapnite **Začni prenos** in ko se konča, vklopite **Prikaži na zemljevidu**, da ga narišete. Stikalo je privzeto izklopljeno, tako da prenos nikoli ne prekrije žive karte brez vašega dovoljenja. Brez omrežja poimenuje tudi kraje in vodna telesa v pogledu. **Namizje** nima prenosov brezpovezavnih osnovnih zemljevidov, čeprav tam deluje brezpovezavni teren, opisan naslednje.

### Reliev brez povezave

Senčenje reliefa in višinske plasti lahko prav tako prenesete za uporabo brez povezave, tako da preneseno območje še vedno pokaže, zakaj povezava ne uspe, kadar ni omrežja. Podatki o terenu prihajajo iz Mapterhorn in so navedeni na zemljevidu. Pri **Google Play** ima vsaka prenesena regija na seznamu **Upravitelj brez povezave** gumb **Prenesi teren**. Teren se pripne k tej regiji in deli njeno omejitev shrambe, območje, ki je za teren preveliko, pa vas pozove, naj približate ali izberete manjšo regijo. Ko je teren prenesen, gumb preide v stikali **Senčenje reliefa** in **Višinske črte**, oba izklopljena, dokler ju ne vklopite. Senčenje reliefa se riše s polno močjo do ene ravni približanja za najgloblji prenesen teren za to točko, na dveh ravneh zbledi na polovično moč in na treh izgine; višinske črte se rišejo naprej. Pri **Google Play** vklop **Senčenja reliefa** ponudi tudi **Zatemni doline**, privzeto izklopljeno, ki potemni doline in soteske glede na to, koliko neba vidijo, ne glede na smer, v katero so obrnjene proti svetlobi. Pri gradnjah **FOSS** in **Namizje** ima list plasti lastni razdelek **Teren brez povezave**: izberite območje, tapnite **Začni prenos**, nato se senčenje reliefa in višinske črte začnejo risati samodejno, kadar je preneseno območje na zaslonu.

### Delo brez povezave

Oblaček z napisom **Brez povezave — prikazani predpomnjeni podatki zemljevida** se prikaže čez zemljevid, kadarkoli naprava nima omrežne povezave. Pri gradnjah za **Google Play**, če ste uvozili lokalni arhiv `.mbtiles`, zemljevid preklopi nanj samodejno v trenutku, ko se omrežje izgubi — brez stikala, ki bi si ga morali zapomniti — in se preklopi nazaj, ko ste ponovno povezani, če med tem niste izbrali drugega osnovnega zemljevida. Pri gradnjah **FOSS** brezpovezavno območje še naprej deluje samo, oblaček pa je tam zgolj informativen. **Namizje** prenaša brezpovezavni teren, a ne paketov osnovnih zemljevidov, zato je oblaček tam prav tako informativen.

## Sorodne teme

- [Vozlišča](nodes) — pregled in filtriranje seznama vozlišč
- [Meritve vozlišča](node-metrics) — kakovost signala in zgodovina položajev za posamezna vozlišča
- [Lokalno odkrivanje mreže](discovery) — usmerjevalnik poti in informacije o sosedih za razumevanje topologije mreže
- [Enote in jezik](units-and-locale) — prikazi razdalj in koordinat

## Plast širjenja

Nastavitve plasti zemljevida imajo razdelek **Širjenje (vremenska napoved)**: barvna plast pokaže, kje vremenska napoved širi doseg vašega radijskega pasu. Ima izbiro vrste, drsnik prosojnosti, drsnik ur (24-urna napoved) in samodejno osvežitev. Opis: [Funkcije MT_SW](mt-sw-features). Podatki: Open-Meteo.com (CC BY 4.0). Napoved se prenese za **območja**: dodate jih lahko več (do 8), manjših, večjih, bolj ali manj podrobnih (**Dodaj območje za ta pogled**, z izbiro podrobnosti: normalno, podrobno, zelo podrobno). Območja se lahko prekrivajo; kjer se, je tisto z finejšo mrežo narisano zgoraj. Vsako območje lahko poimenujete (polje za ime ob dodajanju; neimenovana so „Območje 1, 2 …“), ko jih je več, pa so njihovi obrisi narisani na zemljevidu. Vsako območje odstranite posebej z gumbom za koš, **Posodobi vsa območja** pa jih vsa prenese hkrati, vsako znotraj svojih meja. Območja se shranijo v napravo; samodejna osvežitev jih vse posodobi skupaj, ko je najstarejša napoved stara nekaj ur.
