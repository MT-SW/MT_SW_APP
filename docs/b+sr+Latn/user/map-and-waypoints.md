---
title: Mapa i tačke puta
parent: Uputstvo za korisnika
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

# Mapa i tačke puta

Ekran Mapa prikazuje geografske položaje čvorova u vašoj mreži, zajedno sa podeljenim tačkama puta.

U veb aplikaciji mapa, mape čvorova, putanje, mapa praćenja rute i mapa otkrivanja rade na MapLibre-u, a [Planer lokacije](#planer-lokacije) i [slojevi mape](#slojevi-mape) rade i tu. Uvezene datoteke i procene pokrivenosti traju dok ne osvežite ili ne zatvorite karticu pregledača, a datoteke `.kmz` se ne mogu uvesti. Mape van mreže i preuzimanja terena su samo u Android i aplikaciji za računar.

## Prikaz mape

Mapa prikazuje:
- **Položaje čvorova** — obojene markere za svaki čvor koji javlja lokaciju
- **Tačke puta** — podeljene tačke od interesa
- **Vaš položaj** — vaša trenutna GPS lokacija

### Markeri čvorova

Svaki čvor koji javlja položaj prikazuje se kao marker **čipa čvora** sa kratkim nazivom čvora. Čip je obojen bojom identiteta samog čvora (stabilna boja izvedena iz njegovog broja čvora) — isti čip koji se koristi na spisku čvorova, pa čvor izgleda isto svuda. Boja markera **ne** pokazuje da li je čvor na vezi ili van nje. Kada se položaj čvora ažurira uživo, njegov marker nakratko pulsira. Dodirom na čip otvara se detalji tog čvora.

### Kontrole mape

- **Uvećanje** — raširite ili stisnete prstima, ili koristite dugmad +/-
- **Pomeranje** — prevucite da istražujete
- **Centriranje** — dodirnite dugme za lokaciju da pratite svoj položaj
- **Dodir čvora** — dodirnite marker čvora da vidite detalje

Plutajuća traka sa alatkama daje brz pristup kompasu, biračima tipa mape i slojeva, filterima čvorova, Planeru lokacije i praćenju lokacije. Dodirnite kompas da ponovo poravnate sever nagore, ili dodirnite dugme za lokaciju da pratite svoj tekući položaj. Dok mapa prati vas, kompas umesto toga uključuje i isključuje zaključavanje pravca, pa se mapa okreće sa telefonom. Na verzijama **Google Play** dugme za osvežavanje im se pridružuje dok je prikazan mrežni sloj; na **FOSS** i **Računaru** osvežite mrežni sloj iz njegovog reda u listu slojeva.

![Plutajuća traka mape sa kompasom, filterom, osvežavanjem i kontrolama lokacije](../../assets/screenshots/map_controls_overlay.png)

### Filtriranje mape

Dodirnite dugme za filter u plutajućoj traci da otvorite **Filter mape**. **Prikaz** određuje šta se iscrtava: **Samo omiljeni**, **Prikaži tačke puta**, **Prikaži krugove preciznosti** i klizač koji sakriva čvorove o kojima se nije čulo skoro. **Uloge čvorova** je čip za svaku ulogu uređaja, plus **Sve** da prikaže svaku ulogu; izabran čip znači da se ta uloga prikazuje. **Čvorovi** dodatno sužava skup sa **Sakrij čvorove van mreže**, **Prikaži samo direktne čvorove**, **Samo potpisani**, **Samo šifrovani**, **Isključi MQTT**, **Prikaži ignorisane čvorove** i **Uključi nepoznate** — ista pravila kao kod [filtera](nodes) na spisku čvorova.

Tačka na dugmetu filtera znači da bar jedan filter skriva čvorove — proverite to pre zaključka da je mreža tiha. Isključivanje **Prikaži tačke puta** sakriva sve tačke puta, uključujući vaše. **Prikaži ignorisane čvorove** ih dodaje na mapu, a ne prikazuje samo njih — za razliku od **Prikaži samo ignorisane čvorove** na spisku čvorova.

## Prikaz AR mreže

Prikaz mreže crta čvorove i tačke puta preko kamere telefona, svaki u smeru i na visini na kojoj se nalazi, sa njegovom daljinom i starošću njegovog položaja. Treba mu zadnja kamera i senzor orijentacije, pa se pojavljuje samo na Android telefonima koji imaju oba, i u Google Play i FOSS verzijama. Nije dostupan na računaru. Pri otvaranju traži pristup kameri, a zatim lokaciji.

Dodirnite dugme prikaza mreže (**Otvori prikaz mreže**) među dugmadima mape, pored planera, da vidite celu mrežu. Prikaz se prvo otvara kao **panorama terena**: horizont u svim pravcima gledano sa mesta gde stoji vaš čvor (njegov položaj i visina), sa čvorovima postavljenim prema njemu. Mesto menjate dugmetom „Od“: vaš čvor (podrazumevano), ovaj telefon, bilo koji drugi čvor sa položajem, ili položaj unesen ručno. Visina antene se podrazumevano računa iz nadmorske visine čvora („Od čvora“) i može se postaviti ručno (2, 5, 10, 20, 30 m). Čvorovi se crtaju kao na mapi (obojena značka sa kratkim nazivom) sa **zelenim** obrubom kada stoje iznad grebena ispred sebe, a **crvenim** kada ih greben krije. Prevucite da okrenete prikaz, izaberite opseg terena (2, 5, 15, 25, 40, 80 ili 100 km; učitava samo teren) i, posebno, „Čvorovi do“ (25, 50, 100, 200, 500 ili 1000 km; podrazumevano 100 km; čvorovi van opsega terena i dalje se crtaju i sakrivaju ih samo brda unutar učitanog terena), pa dodirnite čvor da otvorite njegove detalje. „Opcije“ postavljaju visinu antena prikazanih čvorova, faktor radio-horizonta (4/3, ili 1 za čisto geometrijski), vidno polje (60°–360°), i prikaz samo čvorova u vidokrugu i naziva. U „Opcijama“ možete uključiti i **Zgrade** (podrazumevano isključeno): horizont se podiže zgradama iz OpenStreetMap-a. Preuzimate ih jednom („Preuzmi zgrade“, oko vašeg povezanog uređaja: svaka zgrada do 15 km, samo visoke — osam spratova ili 20 m i više — na 25, 50 ili 100 km), a čitaju se sa uređaja, pa otvaranje panorame ostaje brzo; „Obriši sačuvane zgrade“ ih uklanja. To je samo geometrija: čvor u vidokrugu može i dalje biti van dometa radija, što odlučuje profil veze u planeru. Teren dolazi iz istog izvora kao planer (potreban je internet), a metoda iz prikaza Horizon iz MeshRF-a (GPL-3.0). Ikonica kamere na vrhu prelazi na prikaz kamere opisan ispod, a iz kamere se vraća na panoramu. Praćenje ili trasiranje rute otvara se pravo u prikazu kamere. Prikaz je filtriran istim podešavanjima **Filter mape** kao i mapa. Meni zadržavanja na spisku čvorova, stranica detalja čvora, njegov list kompasa, njegov dnevnik položaja i mapa trasiranja rute takođe otvaraju prikaz. Otvoren iz čvora, prikazuje samo taj čvor, plus praćenje ili rutu iz koje ste došli. Panorama se okreće sa telefonom (dugme **Kompas**; dodir prikaza isključuje kompas da možete sami da gledate okolo). Dugme **Pomeri** prikazuje istu mapu kao glavna (osnovna mapa, uvećanje, čvorovi kao obojene značke) sa krstom u sredini: pomerite je i pustite, pa se panorama ponovo iscrta sa novog mesta, bilo gde u području (**Nazad na moj čvor** vraća podrazumevano mesto). Prekidač **Samo omiljeni** u „Opcijama“ prikazuje samo omiljene čvorove. Čvorovi koji ne javljaju tačan položaj dobijaju **krugove tačnosti**: kružnicu na zemlji na mapi pomeranja, oval veličine sumnje u panorami; isključite ih u „Opcijama“. Opseg, visine antena, faktor radio-horizonta i opseg čvorova se pamte. Prikaz koristi iste boje kao ostatak aplikacije. U „Opcijama“ je i **Teren van mreže**: dugme **Sačuvaj teren** čuva na uređaju teren oko mesta sa kojeg gledate, za svaki opseg do onog izabranog u „Koliko terena sačuvati“ (2, 5, 15, 25, 40, 80 ili 100 km; podrazumevano 100 km) (zauzima od desetak do nekoliko desetina MB, a veličina se prikazuje). Sačuvani teren radi bez interneta, a panorama i planer veze ga oboje koriste; **Obriši sačuvani teren** ga uklanja. Izgled terena (uglađeni grebeni, magla u dolinama, tekstura stena, šume, topla svetlost niskog sunca) zavisi od podešavanja **Kvalitet panorame** u „Još opcija“: _Automatski_ (podrazumevano: počinje od najboljeg i sam smanjuje kada slika štuca), _Najbolji_, _Vrlo dobar_ ili _Dobar_ (lagan). Ručni izbor isključuje automatski režim. Grebeni imaju stakleni prelaz sa svetlim obrubom; tekstura stena i šume (zrno i tamna šuma na padinama) uključuje se posebno podešavanjem **Tekstura stena i šume** (podrazumevano isključeno).

- **Dodirnite** čvor da otvorite njegovu stranicu detalja, ili tačku puta da otvorite njene podatke.
- **Zadržite dodir** na čvoru ili tački puta da ga pronađete. Prikaz kaže koliko da okrenete i nagnete, telefon otkucava dok se približavate, a pulsira jednom kada ste na cilju.
- Čvor čija nesigurnost položaja obuhvata vaše mesto nema smislen pravac, pa se umesto toga prikazuje na radaru pri dnu. Usmerite telefon nadole da uvećate radar.
- Ograde geoograde tačaka puta su ocrtane, a prikaz kaže kada ste unutar njih.
- [Sesije merenja signala](#merenje-signala) prikazane na mapi iscrtavaju se na zemlji oko vas, u istim bojama, do otprilike 300 m. Dok merenje snima, prikaz to pokazuje brojačem očitavanja, pa možete ići trasom i gledati kako se pokrivenost popunjava.

Kada položaj vašeg telefona nema nadmorsku visinu, ciljevi su u nivou sa vama i prikaz kaže da je visina približna. Bez pristupa kameri, ili dok je telefon pregrejan, prikaz se nastavlja kao kompas.

## Tačke puta

Tačke puta su podeljene tačke od interesa, vidljive svima u vašoj mreži.

### Pravljenje tačke puta

Vaš čvor mora biti povezan — mapa zanemaruje zadržavanje dodirom dok nije, jer čuvanje tačke puta znači njeno slanje u mrežu.

1. Zadržite dodir na mapi na željenom mestu.
2. Unesite naziv i neobavezan opis.
3. Izaberite ikonu/emotikon za tačku puta.
4. Dodirnite **Pošalji** da je podelite sa mrežom.

Tačke puta se uvek šalju celoj mreži na glavnom kanalu. Za razliku od poruke, tačka puta ne može biti adresirana na jedan kanal niti poslata kao direktna poruka.

### Svojstva tačke puta

| Svojstvo | Opis |
|----------|-------------|
| Naziv | Kratka oznaka (najviše 29 znakova) |
| Opis | Neobavezan duži opis |
| Ikona | Emotikon vizuelnog markera na mapi |
| Zaključano | Ako je zaključano, samo tvorac može da menja ili briše |
| Istek | Neobavezan datum i vreme automatskog uklanjanja |
| Ograda | Neobavezna zona upozorenja pri ulasku/izlasku — vidite [Ograde tačaka puta](#ograde-tačaka-puta) |

### Istek tačke puta

Tačka puta ostaje dok se ne izbriše, osim ako ne uključite **Ističe** u uredniku tačke puta. Prekidač istek postavlja za osam sati unapred; promenite ga pomoću birača **Datum** i **Vreme**. Kada taj čas prođe, tačka puta se uklanja, što odgovara privremenim oznakama kao što su mesta okupljanja, opasnosti ili sastanci.

Istekle tačke puta se automatski sakrivaju sa mape da ne bi preopterećivale prikaz. Odbrojavanje isteka zasniva se na apsolutnom vremenu koje ste izabrali, a ne na trajanju od trenutka kada je tačka puta napravljena ili primljena.

### Ograde tačaka puta

Svaka tačka puta može takođe da odredi **geoogradu** — zonu upozorenja — pa se vama ili drugima javlja kada čvor uđe u nju ili izađe iz nje:

1. Postavite **poluprečnik geoograde** iz čipova sa unapred podešenim vrednostima (ili **Isključeno** da je isključite), ili dodirnite **Postavi oblast na mapi**, a zatim mapu na mestu do kog treba da seže krug oko pribadače (poluprečnik po vašem izboru).
2. Kada je zona postavljena, uključite **Obavesti pri ulasku** i/ili **Obavesti pri izlasku**.
3. Po želji uključite **Samo omiljeni** da ograničite upozorenja na svoje omiljene čvorove.

Pošto se tačke puta (i njihove ograde) šalju celoj mreži, podrazumevano se upozorava samo **tvorac**. Ako neko drugi podeli sa vama tačku puta sa ogradom, njen prikaz detalja nudi opciju **Obavesti me o prelascima** da i vi primate upozorenja o ulasku/izlasku za nju.

### Upravljanje tačkama puta

- Dodirnite tačku puta da vidite njen naziv, opis i poluprečnik geoograde. Na verzijama **Google Play** prvi dodir otvara balon sa podacima o markeru — dodirnite balon da otvorite samu tačku puta
- **Zaključane tačke puta** na mreži može da menja samo čvor koji ih je zaključao
- Otključane tačke puta može da menja svaki član mreže dok ste povezani sa čvorom — čuvanje ponovo šalje tačku puta
- Potvrda brisanja uklanja vašu vlastitu kopiju. Da je uklonite i sa mape svih ostalih, izaberite **Obriši za sve** u prozoru za brisanje; taj kvadratić se pojavljuje samo za tačku puta koju smete da menjate (otključanu, ili koju ste vi zaključali) i samo dok ste povezani

## Slojevi mape

Dodirnite ikonicu slojeva na mapi da otvorite **Upravljanje slojevima mape**. Tu uvozite svoje preklope u formatu `.kml`, `.kmz` ili GeoJSON, uključujući KMZ zemaljske preklope (slike sa geografskim referencama, kao što su izvezene topografske ili aerofoto pločice), koje se nanose u njihovim navedenim granicama. Dodajte jedan biranjem datoteke sa **Dodaj sloj**, otvaranjem datoteke pomoću MT_SW-a, ili deljenjem u aplikaciju iz druge aplikacije. Datoteka otvorena ili deljena na ovaj način se odbija ako je veća od 50 MB (10 MB za GeoJSON). **Dodaj mrežni sloj** umesto toga uzima naziv i adresu `https://` koja pokazuje na KML ili GeoJSON datoteku (`http://` radi i na računaru, ali na Android-u samo za `localhost`); taj sloj tada ima sopstveno dugme za osvežavanje u listu. List se pomera kao jedna stranica, pa je spisak slojeva dostupan i ispod dugačkog spiska preuzetih oblasti. Na verzijama **Google Play** dugme za osvežavanje na traci ponovo preuzima svaki vidljivi mrežni sloj odjednom.

Veličina sloja je ograničena radi zaštite memorije: GeoJSON sloj preko 10 MB i KML ili KMZ preko 50 MB se odbijaju pri uvozu i ne iscrtavaju se, a datoteka `.json` koja nije GeoJSON se odbija. Na verzijama **Google Play**, sloj sa više detalja nego što mapa ima prostora da iscrta ne iscrtava se, a poruka imenuje sloj.

Uvezeni slojevi su na spisku sa prekidačem za prikaz/skrivanje svakog i opcijom za uklanjanje. Svaki sloj — uvezeni ili ugrađeni preklop — ima sopstveni klizač providnosti dok je uključen, pa se preklop može utišati a ne samo isključiti. Ovo radi na verziji Google Play, FOSS verziji i na **Računaru**, koji deli isto spremište slojeva i birač datoteka.

### Planer lokacije

**Planer lokacije** procenjuje RF pokrivenost predajnika i iscrtava je na mapi kao obojeni preklop. Otvorite ga dugmetom Planer lokacije na traci mape, ili sa stranice detalja čvora pomoću **Proceni pokrivenost** (prikazano samo za čvorove sa poznatim položajem). Obrazac ima četiri odeljka:

- **Mesto / predajnik**: naziv, geografska širina i dužina, **Snaga predajnika (W)**, **Učestanost (MHz)**, **Visina antene (m)** i **Pojačanje antene (dBi)**. Čipovi kao što su **Koristi trenutni položaj čvora** i **Koristi centar mape** popunjavaju koordinate.
- **Prijemnik**: **Osetljivost prijemnika (dBm)** i **Visina prijemnika (m)**.
- **Opcije simulacije**: **Najveći domet (km)**, od 1 do 150.
- **Prikaz**: **Paleta boja**.

Dodirnite **Proceni pokrivenost** da ga pokrenete. Aplikacija sama izračunava procenu, koristeći model prostiranja ITU-R P.1812 preko terena Mapterhorn, podjednako u verzijama Google Play, FOSS, računaru i veb aplikaciji. Teren se preuzima prvi put kada se oblast procenjuje, pa taj korak treba mrežnu vezu; ako ne uspe, obrazac se vraća sa napomenom da proverite vezu. Gotova procena se dodaje pod **Upravljanje slojevima mape** kao sloj procene pokrivenosti, a mapa se pomera na nju.

### Merenje signala

Planer lokacije predviđa pokrivenost; **merenje signala** je meri. Uključite **Snimaj** pri dnu lista slojeva, pa hodajte ili vozite sa svojim uređajem. Svaki paket koji uređaj čuje preko LoRa-e beleži se sa jačinom signala (RSSI i SNR) i lokacijom vašeg telefona u tom trenutku. Merenje samo sluša: ništa ne šalje u mrežu.

![Kontrole merenja signala koje snimaju sesiju, sa legendom boja, prekidačem toplotne mape i dve navedene sesije](../../assets/screenshots/map_signal_survey.png)

Svaki put kada uključite **Snimaj** počinje nova sesija, a isključivanje je završava. Sesija se iscrtava na mapi dok se snima: obojeni kvadrati duž vaše rute, od kojih svaki predstavlja najjasnije očitavanje unutar njega. Kvadrati su oko 50 m široki na nivou ulice i rastu kada se odmičete, pa merenje ostaje vidljivo na nivou grada.

- **Boje** ocenjuju najbolji SNR kvadrata u odnosu na preset modema na kojem je sesija snimljena, istom ocenom koju koristi merač signala: zeleno je dobro, žuto zadovoljavajuće, narandžasto loše, a crveno suviše slabo da bi se na njega oslanjalo. Vidite [Kako radi merač signala](signal-meter).
- **Dodirnite kvadrat** za njegov SNR i RSSI, koliko očitavanja sadrži, koliko čvorova je tamo čuto i kada je stiglo poslednje. Linije vode od kvadrata do svakog čvora čutog tamo direktno, u boji signala tog čvora, pa vidite koji čvor pokriva koju ulicu. Linija se završava tamo gde čvor javlja svoj položaj, s preciznošću koju deli; čvor koji ne deli položaj dobija bez linije.
- **Prikaži kao toplotnu mapu** menja kvadrate za glatki sjaj u istim bojama. Svaka boja svetli tamo gde je ruta prošla kroz kvadrate te ocene, pa mesto na kojem ste duže stajali ne svetli jače od onog kraj kojeg ste samo prošli. Kvadrati se ne mogu dodirnuti dok je prikazana toplotna mapa.
- **U [prikazu AR mreže](#prikaz-ar-mreže)** vidljive sesije se iscrtavaju na zemlji oko vas.
- **Sesije** su navedene ispod prekidača, najnovije prve. Oko prikazuje ili sakriva sesiju na mapi, dugme za preuzimanje izvozi očitavanja kao CSV u datoteku koju izaberete, a kanta je briše.

Snimanje je isključeno dok ga ne uključite, i ostaje uključeno dok ga ne isključite ili se aplikacija ne ugasi, pa i dalje koristi lokaciju dok aplikacija radi u pozadini. Očitavanja se čuvaju po uređaju. Ostaju na vašem uređaju dok ih ne izvezete, a uključena su u rezervnu kopiju baze podataka. Očitavanje se smešta tamo gde je uređaj: po sopstvenom GPS-u uređaja dok je njegov poslednji fiksni položaj stariji od 15 sekundi, inače po fiksnom položaju vašeg telefona ako je mlađi od 15 sekundi i tačan do 50 m, ili ako ne javlja tačnost uopšte. Uređaj sa fiksnim položajem, ili GPS koji javlja da stoji mirno, smešta se na taj položaj. Za uređaj povezan preko mreže koristi se položaj telefona samo dok uređaj sam ne javlja položaj, jer uređaj može biti negde drugde. Bez oboje ništa se ne beleži; red ispod **Snimaj** kaže šta nedostaje, uz dugme za davanje pristupa ili otvaranje podešavanja lokacije. Snimanje je takođe pauzirano dok nijedan uređaj nije povezan i prvih 15 sekundi posle povezivanja. Merenje signala radi na Android-u, iPhone/iPad-u i računaru. Računar nema sopstvenu lokaciju, pa koristi samo GPS položaj povezanog uređaja; dok uređaj ne javi položaj, red ispod **Snimaj** kaže da ga čeka.

## Deljenje položaja

### Uključivanje deljenja položaja

Vaš čvor deli svoj GPS položaj na osnovu:
- **Interval slanja** — deli položaj na fiksnom tajmeru
- **Pametni položaj** — deli tek kada se pomerite dovoljno daleko; **Najmanji interval** određuje najkraći razmak između slanja, a **Najmanja udaljenost** koliko morate da se pomerite
- **Fiksni položaj** — objavljuje geografsku širinu, dužinu i nadmorsku visinu koje unesete ručno, umesto GPS očitavanja
- **GPS režim** — **Uključeno**, **Isključeno** ili **Nije prisutno** na ovom hardveru; nudi se samo dok je **Fiksni položaj** isključen

Podešavanje ponašanja položaja je u **Podešavanja → Podešavanje uređaja → Položaj**, a njegovo čuvanje ponovo pokreće čvor. Bez veze ekran se otvara samo za čitanje, uz upit da se povežete pre bilo kakve promene. Za pun spisak polja vidite [Podešavanja — Uređaj i korisnik](settings-radio-user).

### Pitanja privatnosti

> 🔒 **Privatnost:** Podaci o položaju šalju se svim čvorovima na vašem kanalu. Ako ne želite da se vaša lokacija deli, podesite **GPS režim** na **Isključeno**, ili koristite **Fiksni položaj** negde drugde. Da i dalje delite položaj bez tačnog određivanja, uredite kanal u **Podešavanja → Kanali**, isključite **Precizna lokacija** i postavite klizač ispod nje — kanal tada objavljuje približnu oblast, prikazanu kao ± udaljenost, umesto tačne tačke. Kanal koji nije bezbedno šifrovan (ključ od jednog bajta, podrazumevani ključ, ili bez ključa na glavnom kanalu ili na sekundarnom čija je osnova jedan od ovih) ne može da nosi precizan položaj: prekidač je onemogućen sa „Nije dostupno na kanalu koji nije bezbedno šifrovan“, a klizač staje na 15 bita.

## Izvore mape

Svaka izgradnja nudi birač osnovne mape sa trake mape. Verzije **Google Play** se otvaraju na Google-ovim sopstvenim tipovima mapa; **FOSS** i **Računar** se otvaraju na MapLibre-ovim vektorskim stilovima. Niže u biraču osnovne mape, sva tri nude iste rasterske osnovne mape:

| Osnovna mapa | Napomene |
| --- | --- |
| Normal / Satellite / Terrain / Hybrid | Samo Google Play — Google-ovi sopstveni tipovi mapa |
| Liberty | Podrazumevano na FOSS-u i računaru. Vektorska ulična mapa |
| Positron | Samo FOSS i računar. Vektorska mapa niskog kontrasta; čini oznake čvorova čitljivim preko nje |
| Dark | Samo FOSS i računar. Vektorska mapa pogodna za tamne teme |
| OpenStreetMap | Klasične rasterske ulične pločice |
| OpenTopoMap | Rasterska topografska |
| USGS Topo / USGS Imagery | Samo pokrivenost SAD |
| Esri Topo / Esri Imagery | Topografske i satelitske slike |

Preklopi se mogu uključiti iznad bilo koje osnovne mape, iz lista slojeva:

- **Radar vremenskih prilika** — NOAA NEXRAD reflektivnost (pokrivenost SAD)
- **Senčenje reljefa** — reljef terena iz onlajn izvora pločica, samo na **FOSS** i **Računaru**; Google
  Play senčenje reljefa crta iz preuzetog terena van mreže. Korisno za razumevanje zašto veza
  ne uspeva, jer je LoRa domet ograničen terenom

### Dodavanje sopstvenog izvora pločica

Bilo koja XYZ krajnja tačka pločica može se dodati kao osnovna mapa, na svakoj verziji i na računaru. Otvorite **Upravljanje prilagođenim izvorima pločica** na dnu birača osnovne mape i nalepite šablon adrese sa `{z}`, `{x}` i `{y}` — plus `{s}` ako davalac koristi pomerajuće poddomene. Na primer, nacionalna kartografska služba:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Na **Android**-u šablon mora koristiti `https://`; obično `http://` radi samo za `localhost`.

Pločice se čuvaju na disku, pa pomeranje ne preuzima ponovo ono što ste tek gledali.

Na **Android**-u, isti ekran takođe uvozi lokalnu arhivu `.mbtiles` za potpuno rad van mreže.

Na **FOSS** verzijama prvo izaberite vektorsku osnovnu mapu — Liberty, Positron ili Dark — jer je preuzimanje definisano prema vektorskom stilu i **Pokreni preuzimanje** ostaje onemogućeno nad rasterskim. Uporedite oblast koju želite na ekranu, pa dodirnite **Pokreni preuzimanje** u odeljku **Menadžer keša** lista slojeva: time se pravi pauzirani paket koji pokriva tekuće uvećanje plus dva nivoa dublje. Pritisnite puštanje u redu paketa da ga preuzmete. Dok se baza van mreže otvara, odeljak prikazuje traku napretka. Ako se ne može otvoriti, odeljak glasi **Mape van mreže nisu dostupne na ovom uređaju** i **Pokreni preuzimanje** ostaje onemogućeno. Ako se oblast ne može sačuvati, odeljak glasi **Ne mogu da sačuvam ovu oblast za rad van mreže**.

Na **Google Play**-u odeljak **Menadžer van mreže** u listu slojeva sam preuzima svoje oblasti van mreže — vodu, puteve i administrativne granice izvučene iz javnog skupa podataka osnovne mape Protomaps, iscrtane direktno kao oblici na mapi, a ne kao rasterske pločice. Uporedite oblast koju želite, dodirnite **Pokreni preuzimanje**, a kada se završi uključite **Prikaži na mapi** da je nacrtate. Prekidač je podrazumevano isključen, pa preuzimanje nikad ne prekriva živu mapu bez vašeg zahteva. Bez mreže takođe navodi mesta i vodena tela u vidu. **Računar** nema preuzimanja osnovne mape van mreže, iako teren van mreže opisan u nastavku tamo radi.

### Teren van mreže

Senčenje reljefa i visinske izohipse mogu se takođe preuzeti za rad van mreže, pa preuzeta oblast i dalje pokazuje zašto veza ne uspeva kada nema mreže. Podaci o terenu dolaze od Mapterhorn-a i navedeni su na mapi. Na **Google Play**-u svaka preuzeta oblast na spisku **Menadžer van mreže** ima dugme **Preuzmi teren**. Teren se vezuje za tu oblast i deli njeno ograničenje prostora, a oblast prevelika za teren traži da uvećate ili izaberete manju. Kada je teren preuzet, dugme ustupa mesto prekidačima **Senčenje reljefa** i **Izohipse**, oba isključena dok ih ne uključite. Senčenje reljefa se crta punom jačinom do jednog nivoa uvećanja dublje od najdubljeg preuzetog terena za to mesto, izbledi na polovinu jačine na dva nivoa dublje i nestane na tri; izohipse se i dalje crtaju.
Na **Google Play**-u, uključivanje **Senčenje reljefa** takođe nudi **Zatamni doline**, isključeno podrazumevano, koje zatamnjuje doline i klisure prema tome koliko neba vide, bez obzira na to kojim pravcem su okrenute prema svetlu. Na **FOSS** i **Računaru** verzijama, list slojeva ima sopstveni odeljak **Teren van mreže**: uporedite oblast, dodirnite **Pokreni preuzimanje**, a senčenje reljefa i izohipse se od tada automatski crta kad god je preuzeta oblast na ekranu.

### Rad van mreže

Pilula sa natpisom **Van mreže — prikazujem sačuvane podatke mape** pojavljuje se preko mape kad god uređaj nema mrežnu vezu. Na verzijama **Google Play**, ako ste uvezli lokalnu arhivu `.mbtiles`, mapa se prebacuje na nju automatski čim mreža nestane — bez prekidača koji treba da zapamtite — i vraća se kad se ponovo povežete, sve dok u međuvremenu niste sami izabrali drugu osnovnu mapu. Na **FOSS** verzijama preuzeta oblast van mreže ostaje da se iscrtava sama; pilula je tu samo informativna. **Računar** preuzima teren van mreže, ali ne i pakete osnovne mape, pa je i pilula tamo samo informativna.

## Povezane teme

- [Čvorovi](nodes) — pregled i filtriranje spiska čvorova
- [Metrike čvorova](node-metrics) — kvalitet signala i istorija položaja za pojedinačne čvorove
- [Otkrivanje mreža u blizini](discovery) — trasiranje rute i podaci o susedima za razumevanje topologije mreže
- [Jedinice i lokalna podešavanja](units-and-locale) — formati prikaza daljine i koordinata

## Sloj prostiranja

Podešavanja slojeva mape imaju odeljak **Prostiranje (prognoza vremena)**: obojeni sloj pokazuje gde vremenska prognoza produžava domet vašeg radio opsega. Ima izbor vrste, klizač providnosti, klizač sata (prognoza za 24 sata) i automatsko osvežavanje. Opis: [Funkcije MT_SW](mt-sw-features). Podaci: Open-Meteo.com (CC BY 4.0). Prognoza se preuzima za **oblasti**: možete dodati više njih (do 8), manje, veće, više ili manje detaljne (**Dodaj oblast za ovaj prikaz**, sa izborom detaljnosti: obična, detaljna, vrlo detaljna). Oblasti se mogu preklapati; gde se preklapaju, ona sa finijom mrežom se crta iznad. Svaka oblast može dobiti naziv (polje za naziv pri dodavanju; oblasti bez naziva su „Oblast 1, 2…“), a sa više njih njihove ivice se crtaju na mapi. Svaka oblast se uklanja posebno svojim dugmetom kante, a **Ažuriraj sve oblasti** preuzima sve odjednom, svaku u njenim granicama. Oblasti se čuvaju na uređaju; automatsko osvežavanje ih sve ažurira zajedno čim je najstarija prognoza stara nekoliko sati.
