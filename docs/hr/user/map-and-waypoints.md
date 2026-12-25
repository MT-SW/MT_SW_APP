---
title: Karta i točke
parent: Korisnički priručnik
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

# Karta i točke

Zaslon Karta prikazuje zemljopisne položaje čvorova na vašoj mesh mreži, zajedno s podijeljenim točkama.

U web aplikaciji karta, karte čvorova, tragovi, karta traceroutea i karta otkrivanja rade na MapLibreu, a [Planer lokacija](#planer-lokacija) i [slojevi karte](#slojevi-karte) rade i tamo. Uvezene datoteke i procjene pokrivanja traju do ponovnog učitavanja ili zatvaranja kartice preglednika, a datoteke `.kmz` ne mogu se uvesti. Izvanmrežne karte i preuzimanja terena dostupni su samo u aplikacijama za Android i računalo.

## Prikaz karte

Karta prikazuje:
- **Položaje čvorova** — obojene oznake za svaki čvor koji javlja lokaciju
- **Točke** — podijeljene točke interesa
- **Vaš položaj** — vaša trenutačna GPS lokacija

### Oznake čvorova

Svaki čvor koji javlja položaj prikazan je kao oznaka **čipa čvora** s kratkim imenom čvora. Čip je obojen bojom identiteta samog čvora (stabilnom bojom izvedenom iz njegovog broja čvora) — isti čip koji se koristi na popisu čvorova, pa čvor izgleda isto svugdje. Boja oznake **ne** pokazuje je li čvor na mreži ili izvan nje. Kad se položaj čvora ažurira uživo, njegova oznaka nakratko pulsira. Dodir na čip otvara detalje tog čvora.

### Upravljanje kartom

- **Povećavanje** — stisnite prstima ili koristite gumbe +/-
- **Pomicanje** — povucite za istraživanje
- **Središte** — dodirnite gumb lokacije da karta prati vaš položaj
- **Dodir na čvor** — dodirnite oznaku čvora za pregled detalja

Plutajuća traka s alatima pruža brz pristup kompasu, izbornicima vrste karte i slojeva, filtrima čvorova, Planeru lokacija i praćenju lokacije. Dodirnite kompas za ponovno usmjeravanje prema sjeveru, ili dodirnite gumb lokacije za praćenje vašeg trenutačnog položaja. Dok karta prati vas, kompas umjesto toga uključuje i isključuje zaključavanje smjera, pa se karta zakreće s telefonom. Na verzijama za **Google Play** uz njih se pridružuje gumb za osvježavanje dok je prikazan mrežni sloj; na **FOSS** i **Računalu** mrežni sloj osvježite iz njegovog vlastitog retka u listu slojeva.

![Plutajuća traka karte s kompasom, filtrom, osvježavanjem i upravljanjem lokacijom](../../assets/screenshots/map_controls_overlay.png)

### Filtriranje karte

Dodirnite gumb filtra u plutajućoj traci za otvaranje **Filtriraj kartu**. **Prikaz** upravlja onim što se crta: **Samo omiljeni**, **Prikaži točke**, **Prikaži krugove preciznosti** i klizač koji skriva čvorove koji se dugo nisu javili. **Uloge čvorova** je čip za svaku ulogu uređaja, plus **Sve** za prikaz svih uloga; odabrani čip znači da se ta uloga prikazuje. **Čvorovi** dodatno sužava skup pomoću **Sakrij čvorove izvan mreže**, **Prikaži samo izravne čvorove**, **Samo potpisani**, **Samo šifrirani**, **Isključi MQTT**, **Prikaži zanemarene čvorove** i **Uključi nepoznate** — ista pravila kao [filtri popisa čvorova](nodes).

Točkica na gumbu filtra znači da barem jedan filtar skriva čvorove — provjerite je to prije nego što zaključite da je mesh mreža tiha. Isključivanje **Prikaži točke** skriva svaku točku, uključujući vaše vlastite. **Prikaži zanemarene čvorove** dodaje ih na kartu umjesto da prikazuje samo njih — za razliku od **Prikaži samo zanemarene čvorove** na popisu čvorova.

## Pogled AR mesh mreže

Pogled mesh mreže crta čvorove i točke preko kamere telefona, svaki u smjeru i na visini na kojoj se nalazi, s njegovom udaljenošću i starošću njegovog položaja. Treba stražnju kameru i senzor orijentacije, pa se pojavljuje samo na Android telefonima koji imaju oboje, i na verzijama Google Play i FOSS jednako. Nije dostupan na računalu. Pri otvaranju traži pristup kameri, pa zatim lokaciji.

Dodirnite gumb pogleda mesh mreže (**Otvori pogled mesh mreže**) među gumbima karte, uz planer, za pregled cijele mesh mreže. Pogled se prvo otvara kao **panorama terena**: obzor u svim smjerovima kako se vidi s mjesta na kojem stoji vaš čvor (njegov položaj i visina), s čvorovima postavljenima prema njemu. Mjesto mijenjate gumbom "Od": vaš čvor (zadano), ovaj telefon, bilo koji drugi čvor s položajem ili položaj upisan ručno. Visina antene zadano se izračunava iz nadmorske visine čvora ("Od čvora") i može se postaviti ručno (2, 5, 10, 20, 30 m). Čvorovi se crtaju kao na karti (obojena oznaka s kratkim imenom) s **zelenim** obrubom kad stoje iznad grebena ispred njih, a **crvenim** kad ih greben skriva. Povucite za okretanje pogleda, odaberite raspon terena (2, 5, 15, 25, 40, 80 ili 100 km; učitava samo teren) i zasebno "Čvorovi do" (25, 50, 100, 200, 500 ili 1000 km; zadano 100 km; čvorovi izvan raspona terena i dalje se crtaju, a skrivaju ih samo brda unutar učitanog terena), te dodirnite čvor za otvaranje njegovih detalja. "Mogućnosti" postavljaju visinu antena prikazanih čvorova, faktor radijskog horizonta (4/3, ili 1 za čisto geometrijski), vidno polje (60°–360°), te prikaz samo čvorova u vidokrugu i imena. U "Mogućnostima" možete također uključiti **Zgrade** (isključeno zadano): obzor se podiže zgradama iz OpenStreetMapa. Preuzimate ih jednom ("Preuzmi zgrade", oko vašeg povezanog uređaja: sve zgrade do 15 km, samo visoke — osam katova ili 20 m i više — na 25, 50 ili 100 km) i čitaju se s uređaja, pa otvaranje panorame ostaje brzo; "Obriši spremljene zgrade" ih uklanja. To je samo geometrija: čvor u vidokrugu može i dalje biti izvan dometa radija, što odlučuje profil veze u planeru. Teren dolazi iz istog izvora kao i planer (potreban je internet), a metoda iz pogleda Horizon u MeshRF-u (GPL-3.0). Ikona kamere na vrhu prebacuje na pogled kamere opisan niže, a povratak iz kamere vraća na panoramu. Trag ili traceroute otvara se izravno u pogledu kamere. Pogled se filtrira istim postavkama **Filtriraj kartu** kao i karta. Izbornik držanja dodirom na popisu čvorova, stranica s detaljima čvora, njegov list kompasa, njegov dnevnik položaja i karta traceroutea također otvaraju pogled. Otvoren iz čvora, prikazuje samo taj čvor, plus trag ili rutu iz koje dolazite. Panorama se okreće s telefonom (gumb **Kompas**; dodir na pogled isključuje kompas da možete gledati rukom). Gumb **Pomakni** prikazuje istu kartu kao glavna (osnovna karta, povećanje, čvorovi kao obojene oznake) s križićem u sredini: pomaknite je i pustite, pa se panorama ponovno crta s novog mjesta, bilo gdje na tom području (**Natrag na moj čvor** vraća zadano mjesto). Prekidač **Samo omiljeni** u "Mogućnostima" prikazuje samo omiljene čvorove. Čvorovi koji ne javljaju točan položaj dobivaju **krugove točnosti**: zemljasti krug na karti pomaka, ovalni oblik veličine nesigurnosti u panorami; isključite ih u "Mogućnostima". Raspon, visine antena, faktor radijskog horizonta i raspon čvorova pamte se. Pogled koristi iste boje kao i ostatak aplikacije. "Mogućnosti" sadrže i **Izvanmrežni teren**: gumb "Spremi teren" sprema na uređaj teren oko mjesta s kojeg gledate, za svaki raspon do onog odabranog u "Koliko terena spremiti" (2, 5, 15, 25, 40, 80 ili 100 km; zadano 100 km) (zauzima od desetak do nekoliko desetaka MB, a veličina se prikazuje). Spremljeni teren radi bez interneta, a panorama i planer poveznica oboje ga koriste; "Obriši spremljeni teren" ga uklanja. Izgled terena (zaglađeni grebeni, dolinska magla, tekstura stijene, šume, topla svjetlost niskog sunca) ovisi o postavci **Kvaliteta panorame** u "Više mogućnosti": _Automatski_ (zadano: počinje s najboljim i sam se spušta kad slika zapinje), _Najbolje_, _Vrlo dobro_ ili _Dobro_ (lagano). Ručni odabir isključuje automatski način. Grebeni imaju staklasti prijelaz sa svijetlim obrubom; tekstura stijene i šume (zrnatost i tamna šuma na padinama) uključuje se zasebno postavkom **Tekstura stijene i šume** (zadano isključeno).

- **Dodirnite** čvor za otvaranje njegove stranice s detaljima ili točku za otvaranje njezinih podataka.
- **Držite dodirom** čvor ili točku za pronalaženje. Pogled kaže koliko treba okrenuti i nagnuti, telefon otkucava dok se približavate, a jednom kad ste na meti pulsira.
- Čvor čija nesigurnost položaja pokriva vaše vlastito mjesto nema smislen smjer, pa umjesto toga ide na radar pri dnu. Usmjerite telefon prema dolje da povećate radar.
- Ograde točaka su ocrtane, a pogled kaže kad ste unutar jedne.
- [Mjerenja signala](#mjerenje-signala) prikazana na karti crtaju se na tlu oko vas, istim bojama, do otprilike 300 m. Dok mjerenje bilježi, pogled to kaže uz broj očitanja, pa možete proći rutu i gledati kako se pokrivanje popunjava.

Kad telefon nema nadmorsku visinu, mete su na vašoj razini i pogled kaže da je visina približna. Bez pristupa kameri, ili dok je telefon pregrijan, pogled nastavlja kao kompas.

## Točke

Točke su podijeljene točke interesa, vidljive svima na vašoj mesh mreži.

### Stvaranje točke

Vaš čvor mora biti povezan — karta ignorira držanje dodirom dok nije, jer spremanje točke znači njeno emitiranje.

1. Držite dodirom kartu na željenom mjestu.
2. Upišite naziv i opcionalni opis.
3. Odaberite ikonu/emoji za točku.
4. Dodirnite **Pošalji** za dijeljenje s mesh mrežom.

Točke se uvijek emitiraju cijeloj mesh mreži na primarnom kanalu. Za razliku od poruke, točka se ne može uputiti jednom kanalu niti poslati kao izravna poruka.

### Svojstva točke

| Svojstvo | Opis |
|----------|-------------|
| Naziv | Kratka oznaka (najviše 29 znakova) |
| Opis | Opcionalni duži opis |
| Ikona | Emoji vizualne oznake na karti |
| Zaključano | Ako je zaključano, samo autor može uređivati ili brisati |
| Istek | Opcionalni datum i vrijeme automatskog uklanjanja |
| Ograda | Opcionalno područje upozorenja pri ulasku/izlasku — vidi [Ograde točaka](#ograde-točaka) |

### Istek točke

Točka ostaje dok se ne obriše, osim ako u uređivaču točaka ne uključite **Ističe**. Prekidač postavlja istek osam sati unaprijed; promijenite ga biračima **Datum** i **Vrijeme**. Kad to vrijeme prođe, točka se uklanja, što odgovara privremenim oznakama kao što su sastajališta, opasnosti ili mjesta susreta.

Istekle točke automatski se sakrivaju s karte kako ne bi zatrpavale prikaz. Odbrojavanje isteka temelji se na apsolutnom vremenu koje ste odabrali, a ne na trajanju od trenutka kad je točka stvorena ili primljena.

### Ograde točaka

Svaka točka može definirati i **ogradu** — područje upozorenja — pa vi ili drugi dobivate obavijest kad čvor uđe u nju ili iz nje izađe:

1. Postavite **polumjer ograde** iz ponuđenih čipova (ili **Isključeno** za gašenje), ili dodirnite **Postavi područje na karti**, a zatim kartu na mjestu do kojeg treba doseći krug oko pribadače (vlastiti polumjer).
2. Kad je područje postavljeno, uključite **Obavijesti pri ulasku** i/ili **Obavijesti pri izlasku**.
3. Po želji uključite **Samo omiljeni** da upozorenja ograničite na vaše omiljene čvorove.

Budući da se točke (i njihove ograde) emitiraju cijeloj mesh mreži, zadano je upozoren samo **autor**. Ako netko drugi podijeli s vama točku s ogradom, njezin prikaz detalja nudi **Obavijesti me o prijelazima** kao izbor, pa također možete primati upozorenja o ulasku i izlasku.

### Upravljanje točkama

- Dodirnite točku za pregled njezinog naziva, opisa i polumjera ograde. Na verzijama za **Google Play** prvi dodir otvara balončić podataka oznake — dodirnite balončić za otvaranje same točke
- **Zaključane točke** na mesh mreži može mijenjati samo čvor koji ih je zaključao
- Otključane točke može uređivati bilo koji član mesh mreže dok je povezan s čvorom — spremanje ponovno emitira točku
- Potvrda brisanja uklanja vašu vlastitu kopiju. Da je uklonite i s karata svih ostalih, u dijaloškom okviru za brisanje odaberite **Obriši za sve**; taj okvir se pojavljuje samo za točku koju smijete mijenjati (otključanu ili zaključanu od vas) i samo dok ste povezani

## Slojevi karte

Dodirnite ikonu slojeva na karti za otvaranje **Upravljanje slojevima karte**. Uvozi vaše vlastite preklope u formatu `.kml`, `.kmz` ili GeoJSON, uključujući KMZ preklope tla (georeferencirane slike, kao što su izvezene topografske ili zračne karte), koji se polažu na navedene granice. Dodajte ga odabirom datoteke pomoću **Dodaj sloj**, otvaranjem datoteke s MT_SW ili dijeljenjem u aplikaciju iz druge aplikacije. Datoteka otvorena ili podijeljena na ovaj način odbija se ako je veća od 50 MB (10 MB za GeoJSON). **Dodaj mrežni sloj** umjesto toga prima naziv i URL `https://` koji upućuje na datoteku KML ili GeoJSON (`http://` radi i na računalu, ali na Androidu samo za `localhost`); taj sloj zatim ima vlastiti gumb za osvježavanje u listu. List se pomiče kao jedna stranica, pa je popis slojeva dostupan i ispod dugog popisa preuzetih područja. Na verzijama za **Google Play** gumb za osvježavanje na traci s alatima ponovno dohvaća svaki vidljivi mrežni sloj odjednom.

Veličina sloja ograničena je radi zaštite memorije: GeoJSON sloj veći od 10 MB te KML ili KMZ veći od 50 MB odbijaju se pri uvozu i ne crtaju se, a datoteka `.json` koja nije GeoJSON se odbija. Na verzijama za **Google Play**, sloj s više detalja nego što karta ima mjesta za crtanje ne crta se, a poruka navodi sloj.

Uvezeni slojevi navedeni su s prekidačem za prikaz/skrivanje svakog i mogućnošću uklanjanja. Svaki sloj — uvezeni ili ugrađeni preklop — ima vlastiti klizač prozirnosti dok je uključen, pa se preklop može utišati umjesto da se samo isključi. To radi na verziji za Google Play, FOSS verziji i na **računalu**, koje dijeli istu spremište slojeva i birač datoteka.

### Planer lokacija

**Planer lokacija** procjenjuje RF pokrivanje za odašiljač i crta ga na karti kao obojeni preklop. Otvorite ga gumbom Planer lokacija na traci s alatima karte ili s detalja čvora pomoću **Procijeni pokrivanje** (prikazano samo za čvorove s poznatim položajem). Obrazac ima četiri odjeljka:

- **Lokacija / odašiljač**: naziv, zemljopisna širina i dužina, **Snaga odašiljača (W)**, **Frekvencija (MHz)**, **Visina antene (m)** i **Dobitak antene (dBi)**. Čipovi kao što su **Koristi trenutačni položaj čvora** i **Koristi središte karte** popunjavaju koordinate.
- **Prijemnik**: **Osjetljivost prijemnika (dBm)** i **Visina prijemnika (m)**.
- **Mogućnosti simulacije**: **Najveći domet (km)**, od 1 do 150.
- **Prikaz**: **Paleta boja**.

Dodirnite **Procijeni pokrivanje** za pokretanje. Aplikacija sama računa procjenu, koristeći model širenja ITU-R P.1812 preko terena Mapterhorn, jednako na Google Play, FOSS, računalu i web aplikaciji. Teren se preuzima prvi put kad se procjenjuje područje, pa je taj korak potreban s mrežnom vezom; ako ne uspije, obrazac se vraća s napomenom da provjerite vezu. Gotova procjena dodaje se pod **Upravljanje slojevima karte** kao sloj procjene pokrivanja, a karta se pomiče na nju.

### Mjerenje signala

Planer lokacija predviđa pokrivanje; **mjerenje signala** ga mjeri. Uključite **Snimaj** na dnu lista slojeva, zatim hodajte ili vozite s vašim uređajem. Svaki paket koji uređaj čuje preko LoRa-e bilježi se s jačinom signala (RSSI i SNR) i položajem vašeg telefona u tom trenutku. Mjerenje samo sluša: ne šalje ništa na mesh mrežu.

![Kontrole mjerenja signala koje snimaju sesiju, s legendom boja, prekidačem toplinske karte i dvije navedene sesije](../../assets/screenshots/map_signal_survey.png)

Svaki put kad uključite **Snimaj** počinje nova sesija, a isključivanje je završava. Sesija se crta na karti dok se snima: obojeni kvadrati duž vaše rute, a svaki predstavlja najjasnije očitanje uzeto unutar njega. Kvadrati su široki oko 50 m na razini ulice i rastu kad se udaljavate, pa mjerenje ostaje vidljivo na razini grada.

- **Boje** ocjenjuju najbolji SNR kvadrata u odnosu na unaprijed postavku modema na kojoj je sesija snimljena, istom ocjenom koju koristi mjerač signala: zelena je dobra, žuta zadovoljavajuća, narančasta loša, a crvena preslaba da bi se na nju moglo računati. Pogledajte [Kako radi mjerač signala](signal-meter).
- **Dodirnite kvadrat** za njegov SNR i RSSI, koliko očitanja sadrži, koliko je čvorova tamo čuto i kad je stigao zadnji. Linije idu od kvadrata do svakog čvora čuvenog izravno tamo, u boji signala tog čvora, pa vidite koji čvor pokriva koju ulicu. Linija završava tamo gdje čvor javlja svoj položaj, s preciznošću koju dijeli; čvor koji ne dijeli položaj nema liniju.
- **Prikaži kao toplinsku kartu** mijenja kvadrate u glatki sjaj istih boja. Svaka boja svijetli tamo gdje je ruta prošla kroz kvadrate te ocjene, pa mjesto na kojem ste dugo stajali ne svijetli jače od onog kroz koje ste samo prošli. Kvadrati se ne mogu dodirivati dok je toplinska karta prikazana.
- **U [pogledu AR mesh mreže](#pogled-ar-mesh-mreže)** vidljive sesije crtaju se na tlu oko vas.
- **Sesije** su navedene ispod prekidača, najnovija prva. Oko prikazuje ili skriva sesiju na karti, gumb za preuzimanje izvozi njena očitanja kao CSV u datoteku koju odaberete, a kanta je briše.

Snimanje je isključeno dok ga ne uključite, a ostaje uključeno dok ga ne isključite ili dok se aplikacija ne zatvori, pa i dalje koristi lokaciju dok aplikacija radi u pozadini. Očitanja se čuvaju po uređaju. Ostaju na vašem uređaju dok ih ne izvezete, a uključena su u sigurnosnu kopiju baze podataka. Očitanje se smješta tamo gdje je uređaj: prema vlastitom GPS-u uređaja dok mu je posljednja popravka starija od 15 sekundi, inače prema položaju vašeg telefona ako je mlađi od 15 sekundi i točan na 50 m, ili ako ne javlja nikakvu točnost. Uređaj s fiksnim položajem, ili GPS koji javlja da miruje, smješta se na taj položaj. Za uređaj povezan preko mreže lokacija telefona koristi se samo dok uređaj ne javlja vlastiti položaj, jer uređaj može biti negdje drugdje. Bez ijednog od toga ništa se ne bilježi; redak ispod **Snimaj** kaže što nedostaje, s gumbom za dodjelu pristupa ili otvaranje postavki lokacije. Snimanje je također pauzirano dok nijedan uređaj nije povezan i prvih 15 sekundi nakon povezivanja. Mjerenje signala radi na Androidu, iPhoneu/iPadu i računalu. Računalo nema vlastitu lokaciju, pa koristi samo GPS položaj povezanog uređaja; dok uređaj ne javi položaj, redak ispod **Snimaj** kaže da se čeka.

## Dijeljenje položaja

### Uključivanje dijeljenja položaja

Vaš čvor dijeli svoj GPS položaj prema:
- **Interval emitiranja** — dijeli položaj na fiksni tajmer
- **Pametni položaj** — dijeli tek kad se pomaknete dovoljno daleko; **Najmanji interval** postavlja najkraći razmak između emitiranja, a **Najmanja udaljenost** koliko se morate pomaknuti
- **Fiksni položaj** — objavljuje zemljopisnu širinu, dužinu i nadmorsku visinu koje ručno unesete, umjesto očitanja GPS-a
- **GPS način** — **Uključen**, **Isključen** ili **Nije prisutan** na ovom hardveru; nudi se samo dok je **Fiksni položaj** isključen

Ponašanje položaja podesite u **Postavke → Konfiguracija uređaja → Položaj**, a spremanje ponovno pokreće čvor. Bez veze zaslon se otvara samo za čitanje, uz upit da se povežete prije bilo kakve promjene. Za cijeli popis polja pogledajte [Postavke — Uređaj i korisnik](settings-radio-user).

### Razmatranja o privatnosti

> 🔒 **Privatnost:** Podaci o položaju emitiraju se svim čvorovima na vašem kanalu. Ako ne želite dijeliti svoju lokaciju, postavite **GPS način** na **Isključen**, ili koristite **Fiksni položaj** negdje drugdje. Da i dalje dijelite položaj bez točnog određivanja, uredite kanal u **Postavke → Kanali**, isključite **Precizna lokacija** i postavite klizač ispod nje — kanal tada objavljuje približno područje, prikazano kao ± udaljenost, umjesto točne točke. Kanal koji nije sigurno šifriran (ključ od jednog bajta, zadani ključ, ili nema ključa na primarnom kanalu ili na sekundarnom čiji je primarni jedan od ovih) ne može nositi preciznu lokaciju: prekidač je onemogućen uz poruku "Nije dostupno na kanalu koji nije sigurno šifriran", a klizač staje na 15 bitova.

## Izvori karte

Svaka verzija nudi birač osnovne karte na traci s alatima karte. **Verzije Google Play** otvaraju se na Googleovim vlastitim vrstama karte;
**FOSS** i **računalo** otvaraju se na MapLibreovim vektorskim stilovima. Niže u birača osnovne karte
sve tri nude iste rasterske osnovne karte:

| Osnovna karta | Napomene |
| --- | --- |
| Normalna / Satelit / Teren / Hibrid | Samo Google Play — Googleove vlastite vrste karte |
| Liberty | Zadano na FOSS-u i računalu. Vektorska ulična karta |
| Positron | Samo FOSS i računalo. Vektorska karta niskog kontrasta; oznake čvorova ostaju čitljive preko nje |
| Dark | Samo FOSS i računalo. Vektorska karta prilagođena tamnim temama |
| OpenStreetMap | Klasične rasterske ulične pločice |
| OpenTopoMap | Rasterska topografska |
| USGS Topo / USGS Imagery | Samo pokrivanje SAD-a |
| Esri Topo / Esri Imagery | Topografske i satelitske snimke |

Preklopi se mogu uključiti preko bilo koje osnovne karte, iz lista slojeva:

- **Vremenski radar** — NOAA NEXRAD refleksivnost (pokrivanje SAD-a)
- **Sjenčanje reljefa** — reljef terena iz mrežnog izvora pločica, samo na **FOSS-u** i **računalu**; Google
  Play crta sjenčanje reljefa iz preuzetog izvanmrežnog terena. Korisno za razumijevanje zašto veza
  ne uspijeva, jer je LoRa domet ograničen terenom

### Dodavanje vlastitog izvora pločica

Bilo koja XYZ krajnja točka za pločice može se dodati kao osnovna karta, na svakoj verziji i na računalu. Otvorite **Upravljanje prilagođenim izvorima pločica**
na dnu birača osnovne karte i zalijepite URL predložak s `{z}`, `{x}` i `{y}`
— plus `{s}` ako pružatelj koristi rotirajuće poddomene. Na primjer, nacionalna kartografska služba:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Na **Androidu** predložak mora koristiti `https://`; običan `http://` radi samo za `localhost`.

Pločice se predmemoriraju na disku, pa pomicanje ne preuzima ponovno ono što ste upravo gledali.

Na **Androidu** isti zaslon uvozi i lokalni arhiv `.mbtiles` za potpuno izvanmrežnu upotrebu.

Na FOSS verzijama prvo odaberite vektorsku osnovnu kartu — Liberty, Positron ili Dark — jer je preuzimanje definirano
prema vektorskom stilu, a **Pokreni preuzimanje** ostaje onemogućen nad rasterskom. Namjestite područje koje želite na zaslonu,
zatim dodirnite **Pokreni preuzimanje** u odjeljku **Upravitelj predmemorije** u listu slojeva: stvara se pauzirani paket koji
pokriva trenutačnu razinu povećanja plus dvije razine dublje. Pritisnite reprodukciju u retku paketa za preuzimanje. Dok se
izvanmrežna baza otvara, odjeljak prikazuje traku napretka. Ako se ne može otvoriti, odjeljak piše **Izvanmrežne karte nisu
dostupne na ovom uređaju** i **Pokreni preuzimanje** ostaje onemogućen. Ako se područje ne može spremiti, odjeljak piše
**Ovo područje nije moguće spremiti za izvanmrežnu upotrebu**.

Na **Google Play** verziji odjeljak **Upravitelj izvanmrežnih podataka** u listu slojeva preuzima vlastita izvanmrežna područja
— vodu, ceste i administrativne granice izdvojene iz javnog skupa podataka Protomaps osnovne karte, crtane izravno kao oblici karte
umjesto rasterskih pločica. Namjestite područje koje želite, dodirnite **Pokreni preuzimanje** i, kad završi, uključite **Prikaži na karti**
za crtanje. Prekidač je zadano isključen, pa preuzimanje nikad ne prekriva živu kartu bez pitanja. Bez mreže također imenuje mjesta
i vodena tijela u pogledu. **Računalo** nema preuzimanja izvanmrežne osnovne karte,
iako izvanmrežni teren opisan u nastavku tamo radi.

### Izvanmrežni teren

Sjenčanje reljefa i izohipse visine mogu se također preuzeti za izvanmrežnu upotrebu, pa preuzeto područje i dalje pokazuje
zašto veza ne uspijeva kad nema mreže. Podaci o terenu dolaze od Mapterhorna i navedeni su na karti. Na **Google Play** verziji
svako preuzeto područje na popisu **Upravitelj izvanmrežnih podataka** ima gumb **Preuzmi teren**. Teren se vezuje uz to područje
i dijeli njegovo ograničenje pohrane, a područje preveliko za teren traži da povećate prikaz ili odaberete manje područje.
Kad je teren preuzet, gumb ustupa mjesto prekidačima **Sjenčanje reljefa** i **Izohipse**, oba isključena dok ih ne uključite.
Sjenčanje reljefa crta se punom snagom do jedne razine povećanja dalje od najdubljeg preuzetog terena za to mjesto,
blijedi na pola snage na dvije razine dalje i nestaje na tri; izohipse se i dalje crtaju.
Na verziji **Google Play** uključivanje **Sjenčanja reljefa** također nudi **Zasjenjivanje dolina**, isključeno zadano, koje tamni
doline i klance prema tome koliko malo neba vide, bez obzira na smjer u kojem su okrenuti prema svjetlu. Na verzijama **FOSS** i
**računalo** list slojeva ima vlastiti odjeljak **Izvanmrežni teren**: namjestite područje, dodirnite **Pokreni preuzimanje**,
a sjenčanje reljefa i izohipse crtaju se automatski od tada, kad god je preuzeto područje na zaslonu.

### Rad izvan mreže

Pilula s natpisom **Izvan mreže — prikazuju se predmemorirani podaci karte** pojavljuje se preko karte kad uređaj nema mrežnu vezu.
Na verzijama **Google Play**, ako ste uvezli lokalni arhiv `.mbtiles`, karta se na njega prebacuje čim mreža nestane —
nema prekidača koji treba pamtiti — i vraća se kad ste ponovno povezani, sve dok između toga niste sami odabrali drugu osnovnu kartu.
Na verziji **FOSS** preuzeto izvanmrežno područje nastavlja se prikazivati samostalno;
pilula je tamo samo informativna. **Računalo** preuzima izvanmrežni teren, ali ne i pakete osnovne karte,
pa je i pilula tamo samo informativna.

## Povezane teme

- [Čvorovi](nodes) — pregled i filtriranje popisa čvorova
- [Metrike čvora](node-metrics) — kvaliteta signala i povijest položaja za pojedine čvorove
- [Lokalno otkrivanje mreže](discovery) — traceroute i informacije o susjedima za razumijevanje topologije mesh mreže
- [Jedinice i lokalizacija](units-and-locale) — prikaz udaljenosti i formata koordinata

## Sloj širenja

Postavke slojeva karte imaju odjeljak **Širenje (vremenska prognoza)**: obojeni sloj pokazuje gdje vremenska prognoza proširuje domet vašeg radijskog pojasa. Ima izbor vrste, klizač prozirnosti, klizač sata (prognoza za 24 sata) i automatsko osvježavanje. Opis: [Funkcije MT_SW](mt-sw-features). Podaci: Open-Meteo.com (CC BY 4.0). Prognoza se preuzima za **područja**: možete dodati više (do 8), manjih, većih, više ili manje detaljnih (**Dodaj područje za ovaj prikaz**, s izborom detalja: normalno, detaljno, vrlo detaljno). Područja se mogu preklapati; gdje se preklapaju, ono s finijom mrežom crta se na vrhu. Svako područje može se imenovati (polje za naziv pri dodavanju; neimenovana su "Područje 1, 2…"), a kad ih ima više, njihove se obrisi crtaju na karti. Svako područje uklanja se zasebno gumbom kante, a **Ažuriraj sva područja** preuzima sva odjednom, svako unutar vlastitih granica. Područja se spremaju na uređaj; automatsko osvježavanje ih ažurira sva zajedno kad je najstarija prognoza stara nekoliko sati.
