---
title: Čvorovi
parent: Korisnički priručnik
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

# Čvorovi

Zaslon Čvorovi prikazuje svaki čvor vidljiv u Vašoj mreži.

## Popis čvorova

Popis čvorova prikazuje svaki čvor koji je Vaš čvor čuo, uključujući:
- **Naziv čvora** — dugi naziv čvora ili prikazni naziv koji ste mu dali (vidi [Prikazni nazivi](#prikazni-nazivi))
- **Kratki naziv** — 4-znakovni identifikator
- **Kvaliteta signala** — SNR, RSSI i riječ o kvaliteti, prikazano samo za čvorove koje je Vaš čvor čuo izravno. U rasporedu Potpuno čvor koji je dosegnut preko posrednika ovdje prikazuje broj skokova; čvor koji je čuo samo preko MQTT-a ne prikazuje ništa od toga
- **Zadnje viđen** — vrijeme od zadnje komunikacije
- **Udaljenost** — procijenjena udaljenost (ako se dijele položaji)
- **Nadmorska visina** — visina iz zadnjeg položaja čvora, prikazana samo kad položaj sadrži visinu
- **Baterija** — razina baterije udaljenog čvora (ako je telemetrija uključena)

### Odabir onoga što popis prikazuje

Popis ima dvije gustoće, postavljene u **Postavke → Izgled čvorova**. **Potpuno** prikazuje svako polje koje je čvor javio, a skriva ona koja nije javio. **Kompaktno** stane više čvorova na zaslon i dopušta Vam da sami birate polja — **Snaga**, **Vrijeme zadnjeg javljanja**, **Relativno vrijeme zadnjeg javljanja**, **Udaljenost i smjer**, **Skokova udaljen**, **Signal (samo izravni)**, **Kanal** i **Uređaj i uloga**. Prekidač **Mjerenja okoliša** vrijedi za obje gustoće. Pregled iznad prekidača prikazuje učinak prije nego napustite zaslon.

### Dodatni podaci ispod čvora

Dodatni redak ispod svakog čvora ima tri dijela, uključena u **Postavke → Izgled čvorova**:

- **Mjerenja okoliša** — napon i struja sa senzora (iz paketa okoline ili paketa snage telemetrije; napon uz postotak baterije se ne ponavlja) na vrhu, a ispod njih svi meteorološki senzori (temperatura, vlažnost, tlak, vjetar, kiša, svjetlo, UV i drugi). Zauzima onoliko redaka koliko treba.
- **Dodatna statistika → Eter** — s kratkim oznakama (bez njih kad je uključeno „Samo ikone”). Čvor s brojem skokova prikazuje ih samo kao ikone, s desne strane retka „Skokovi”, bez dodatnog retka: iskorištenost kanala i vrijeme u zraku (za čvorove osim Vašeg, jer Vaš već to prikazuje više) te razina šuma (uz LNA korekciju, ako je postavljena).
- **Dodatna statistika → Paketi** — zaseban redak s desnog ruba: TX, RX, B (loš), D (duplikati) i Prosl. (proslijeđeno).
- **Dodatna statistika → Hardver** — zaseban redak s desnog ruba: CPU, iskorištena memorija (RAM), flash i PSRAM te jačina Wi-Fi signala čvora.

Sve tri mogućnosti statistike uključene su prema zadanim postavkama. Prikazuju se samo najnoviji podaci iz paketa čvora, bez povijesti i bez mjerenja uživo; ako u zadnjem paketu vrijednost nedostaje, uzima se iz ranijeg. Polja koja čvor ne šalje su skrivena.

Prikaz: **Stranice** (jedna stranica odjednom; stranice se mijenjaju same, a prijelaz lijevo ili desno ih mijenja ručno i na trenutak zaustavi automatsku promjenu) ili **Sve odjednom**. Prekidač **Samo ikone (bez oznaka)** radi neovisno o rasporedu i uklanja oznake skokova i kanala s kartice čvora (u potpunom rasporedu); gumb (i) pored njega objašnjava ikone. Pregled u postavkama odražava sve prekidače odjednom.

### Oznake stanja čvora

| Oznaka | Značenje |
|-------|---------|
| Zeleno vrijeme zadnjeg javljanja | Čvor čuo u zadnja 2 sata |
| Obično vrijeme zadnjeg javljanja | Čvor nije čut više od 2 sata |
| Narančasto vrijeme zadnjeg javljanja s precrtanom ikonom signala | Nije čut otkad su se LoRa postavke Vašeg čvora promijenile, pa odavde nije dostupan |
| Precrtan naziv | Čvor koji ste zanemarili |
| ⭐ Favorit | Čvor koji ste označili kao favorita. |

Ne postoji zasebna razina „odsutan”, ali narančasto stanje „nedostupan” ima prednost nad zelenim: čvor može biti na mreži, a da i dalje bude nedostupan s Vašim trenutačnim postavkama. Čvorovi poznati samo preko MQTT-a nikad se ne prikazuju kao nedostupni. Narančasto stanje treba Vaš čvor s firmwareom 2.8.1 ili novijim, prvim izdanjem koje javlja koje je čvorove čuo na svojim trenutačnim LoRa postavkama.

### Boje baterije na popisu

Razina baterije na popisu čvorova obojena je da stanje napajanja vidite na prvi pogled. Boje su iste kao i na svim drugim mjestima u aplikaciji:

| Boja | Razina baterije | Značenje |
|-------|---------------|---------|
| Zlatna | 50% i više (i vanjsko napajanje) | Dobro |
| Crvena | 20% do 49% | Zadovoljavajuće: vrijeme je da razmislite o punjenju |
| Ljubičasta | ispod 20% | Nisko: čvor bi uskoro mogao ispasti iz mreže |

Čvor na vanjskom napajanju (adapter, solarni panel) prikazuje se kao potpuno napunjen.

### Zdravlje mreže i boje

Zaslon **Zdravlje mreže** pokazuje kako su svi čvorovi istodobno. Na vrhu je prsten s udjelom čvorova u dobrom stanju, broj čvorova u svakom stanju i koliko ih je na mreži. Svaka kartica (Napajanje, Signal, Eter, Okoliš, Resursi, Promet, Susjedi) ima ikonu u boji najlošijeg čvora na toj kartici.

| Boja | Značenje |
|-------|---------|
| Zlatna | Dobro |
| Crvena | Zadovoljavajuće |
| Ljubičasta | Loše |
| Bijela (na svijetloj temi crna) | Vrlo loše |
| Siva | Nema podataka za procjenu |

Granice na svakoj kartici:

- **Napajanje**: dobro: 50% ili više, ili vanjsko napajanje; zadovoljavajuće: 20-49%; loše: 5-19%; vrlo loše: ispod 5%.
- **Signal**: boja čvora slijedi njegovu razinu šuma (noise floor), nakon LNA korekcije ako je postavljena: dobro ispod -100 dBm; zadovoljavajuće od -100 do -90 dBm; loše od -90 do -80 dBm; vrlo loše od -80 dBm naviše. Veliki broj na popisu upravo je ta razina šuma. SNR (na grafikonima, u sažetku i izvješću) ocjenjuje se kao na popisu čvorova, prema presetu i postavkama radija, vidi [Kako radi mjerač signala MT_SW](signal-meter).
- **Eter** (iskorištenost kanala): dobro: ispod 15%; zadovoljavajuće: 15-25%; loše: 25-40%; vrlo loše: 40% i više.
- **Susjedi**: dobro: 3 ili više; zadovoljavajuće: 2; loše: 1; vrlo loše: 0.
- **Okoliš, Resursi, Promet**: nema ocjene bojom; kartica pokazuje koliko čvorova javlja podatke.

Gumb **Samo problemi** zadržava samo čvorove ocijenjene lošima ili vrlo lošima. Gumb (i) u gornjoj traci podsjeća na ove boje i granice za odabranu karticu.

Dodirom na čvor otvaraju se njegove pojedinosti. Tamo iste podatke možete vidjeti na četiri načina: **Linija** (s obojenim zonama), **Mjerač**, **Stupci** i **Toplinska karta**, a za bateriju, SNR i iskorištenost kanala i traku **Vrijeme u svakom stanju**. Ikona **Sažetak** u gornjoj traci otvara ukupni sažetak mreže s grafikonima; možete ga podijeliti ili spremiti kao PDF, HTML stranicu, Markdown, tekst ili CSV.

### Uloge čvorova

Čvorovi se mogu postaviti s različitim ulogama koje utječu na ponašanje u mreži:

| Uloga | Opis |
|------|-------------|
| Client | Standardni čvor krajnjeg korisnika |
| Client Base | Promet od omiljenih čvorova tretira s prioritetom Router Late; ostali promet kao Client |
| Client Mute | Prima, ali ne ponovno šalje |
| Client Hidden | Kao Client Mute, uz skrivanje s popisa čvorova |
| Router | Daje prednost prosljeđivanju poruka; ostaje budan radi prosljeđivanja |
| Router Late | Infrastrukturni čvor koji ponovno emitira jednom, ali tek nakon svih ostalih načina (pruža dodatno pokrivanje) |
| ~~Router Client~~ | ⚠️ **Zastarjelo** (uklonjeno u firmwareu 2.3.15) — više se ne može odabrati; umjesto toga koristite Router ili Client |
| ~~Repeater~~ | ⚠️ **Zastarjelo** (uklonjeno u firmwareu 2.7.11) — više se ne može odabrati; umjesto toga koristite Router |
| Tracker | Optimiziran za javljanje položaja u redovitim razmacima |
| Sensor | Optimiziran za javljanje telemetrije |
| TAK | Radi s TAK sustavima (šalje i prima CoT) |
| TAK Tracker | Samo javljanje položaja za TAK |
| Lost and Found | U redovitim razmacima šalje svoj položaj na zadani kanal kao tekstualnu poruku, da pomogne u pronalasku izgubljenog čvora |

### Odabir uloge

Većina korisnika treba zadržati zadanu ulogu **Client**. Razmislite o drugoj ulozi kada:

- **Router** — Imate čvor na stalnoj, visokoj lokaciji s pouzdanim napajanjem (krov, brdo). Routeri stalno ostaju budni da prosljeđuju poruke drugima i ključni su za proširenje pokrivenosti mreže. Ne koristite Router na ručnim čvorovima na bateriju.
- **Router Late** — Infrastrukturni čvor koji uvijek ponovno emitira pakete jednom, ali tek nakon što su svi ostali načini usmjeravanja odradili svoje. Pruža dodatnu pokrivenost lokalnim skupinama bez natjecanja s glavnim routerima.
- **Client Base** — Promet od i prema Vašim omiljenim čvorovima tretira s prioritetom Router Late (tako te poruke dobivaju dodatno prosljeđivanje), a sve ostalo obrađuje kao običan Client.
- **Client Mute** — Želite primati promet mreže, ali ne doprinositi prosljeđivanju. Korisno za čvorove samo za praćenje ili za smanjenje zagušenja u gustim područjima.
- **Tracker** — Čvor bez nadzora čija je jedina svrha emitiranje GPS položaja (npr. vozilo, ljubimac ili imovina). Između emitiranja spava radi uštede baterije.
- **Sensor** — Čvor bez nadzora koji javlja telemetriju okoliša (temperatura, vlažnost, kvaliteta zraka). Sličan profil napajanja kao Tracker.
- **TAK / TAK Tracker** — Potrebno samo ako radite s ATAK/WinTAK sustavima. Pojedinosti pogledajte u [TAK integraciji](tak).

> 💡 **Savjet:** Mreža najbolje radi kad je većina čvorova **Client** ili **Router**. Previše čvorova Client Mute smanjuje otpornost mreže; previše routera u gustom području može izazvati zagušenje. Dobro pravilo: jedan Router na svakih 5–10 čvorova Client u Vašem području.

### Sigurnosne oznake

Svaki čvor na popisu čvorova uz svoj naziv ima jednu sigurnosnu ikonu. Dodirnite je da pročitate što znači, a u tom prozoru odaberite **Prikaži sva značenja** za potpuno objašnjenje. Pojedinosti čvora isto stanje prikazuju riječima, kao redak **Sigurnost** koji otvara isti prozor.

| Ikona | Značenje | Prikazano za |
|------|-----------|-----------|
| Osoba sa štitom i kvačicom (zelena) | **Provjereni kontakt** — ovaj čvor ste osobno provjerili razmjenom QR kodova kontakta, pa je identitet potvrđen. Najjače povjerenje koje popis prikazuje. Vaš povezani čvor također ga ima | Bilo koja verzija firmwarea |
| Ikona čvorova sa štitom i kvačicom (zelena) | **Potpisani čvor** — ovaj čvor potpisuje svoje emisije svojim identitetskim ključem, pa je identitet dosljedan kroz vrijeme, ali ga niste osobno provjerili. Na firmwareu 2.8 ikona se pojavljuje samo prema verziji, prije nego što je čuta ijedna potpisana emisija | Firmware 2.8 ili noviji i svaki čvor čiju je potpisanu emisiju Vaš čvor provjerio |
| 🔒 Zatvoreni lokot (zelen) | **Šifriranje javnim ključem**: javni ključ je pohranjen i odgovara, pa su izravne poruke ovom čvoru šifrirane, osim ako je Vaš čvor licenciran | Firmware prije 2.8 ili nepoznata verzija |
| 🔓 Otvoreni lokot (žut) | **Nema javnog ključa**: za ovaj čvor nije primljen javni ključ, pa mu se ne mogu slati izravne poruke, osim ako je Vaš čvor licenciran. Za traženje ključa upotrijebite **Zatraži korisničke podatke** na stranici pojedinosti čvora | Firmware prije 2.8 ili nepoznata verzija |
| Precrtan ključ (crven) | **Neslaganje javnog ključa** — nakon što je pohranjen jedan ključ, za ovaj je čvor stigao drugi. Istražite prije nego mu vjerujete | Bilo koja verzija firmwarea |

Svaki čvor s firmwareom 2.8 ili novijim potpisuje svoje emisije, pa je na tom firmwareu potpisano stanje polazna točka i lokoti se ne prikazuju.

Izravne poruke koriste šifriranje javnim ključem, pa Vaš čvor treba javni ključ drugog čvora prije nego mu ga može poslati. Odbija slanje umjesto da se vrati na šifriranje kanala. Licencirani (Ham) čvor ne treba ključ: nikad ne šifrira, pa njegove izravne poruke odlaze nešifrirane, a prima ih samo licencirani čvor. Ključevi stižu unutar podataka o čvoru, zato se otvoreni lokot obično sam ukloni kada se taj čvor ispravno javi.

Neslaganje nikad ne zamijeni ključ koji već imate. Aplikacija zadržava prvi zabilježeni ključ i odbija novi, kao što to radi firmware, pa slučajni ili neprijateljski podaci o čvoru ne mogu tiho pokvariti šifrirane poruke kontaktu. Stranica pojedinosti čvora prikazuje oba ključa, **Javni ključ u evidenciji** i **Novi javni ključ**; dugi dodir na bilo koji kopira ga.

Na firmwareu 2.8 broj čvora izvodi se iz javnog ključa, ali ključ koji daje odabrani broj lako je napraviti, pa podudaranje broja ništa ne dokazuje. Kad oba ključa daju broj čvora, upozorenje to kaže.

Prije nego vjerujete bilo kojem ključu, usporedite oba s vlasnikom. Tek kad vlasnik potvrdi novi ključ, npr. nakon resetiranja čvora s firmwareom starijim od 2.8, dugo dotaknite čvor dok ste povezani sa svojim uređajem, odaberite **Ukloni** i pustite da se dva čvora ponovno razmijene ključeve. Ako to uklonite ranije, Vaš čvor vjeruje onom ključu koji prvi čuje, a to možda nije ključ vlasnika.

## Brze radnje

S popisa čvorova možete:
- **Dodirnuti** čvor da vidite stranicu pojedinosti
- **Dodirnuti i držati** za brze radnje:
  - **Poruka**, za otvaranje izravne poruke
  - **Postavi prikazni naziv**, za davanje čvoru [lokalnog naziva](#prikazni-nazivi)
  - **Dodaj u favorite** ili **Ukloni iz favorita**
  - **Isključi obavijesti** ili **Uključi**, prikazano tek kad Vaš čvor javi firmware 2.7.18 ili noviji
  - **Praćenje rute**, koje glasi **Praćenje rute za** *N* **s** i ostaje onemogućeno 10 sekundi nakon svakog zahtjeva za praćenjem rute
  - **Otvori kompas**, za čvor s položajem
  - **Otvori prikaz mreže**, za čvor s položajem na telefonu koji podržava [AR prikaz mreže](map-and-waypoints#pogled-ar-mesh-mreže)
  - **Zanemari** ili **Ukloni iz zanemarenih**
  - **Ukloni**

Dok je čvor zanemaren, radnje favorit, poruka, praćenje rute i uklanjanje su onemogućene.

Dodirnite i držite **Vaš vlastiti čvor** i dobit ćete njegov izbornik, s ovim radnjama, od kojih se svaka prikazuje samo dok je čvor povezan:

- **Ažuriraj status** otvara zaslon Korisnik s kursorom već u polju Poruka statusa. Treba firmware 2.7.20 ili noviji s uključenim modulom Poruka statusa. Za samo polje pogledajte [Postavke — Uređaj i korisnik](settings-radio-user).
- **Uredi naziv** otvara [Postavke — Uređaj i korisnik](settings-radio-user), gdje mijenjate naziv koji Vaš čvor emitira svima.
- **Dijeli kontakt** otvara [dijaloški okvir kontakta](#dijeljenje-kontakta), na firmwareu 2.6.8 ili novijem.

## Dijeljenje kontakta

Na zaslonu pojedinosti čvora dodirnite **Dijeli kontakt** da dobijete poveznicu i QR kod za taj čvor. Iz istog okvira **Podijeli poveznicu** otvara Androidov izbornik dijeljenja s QR kodom priloženim kao slika, pa ga osoba kojoj šaljete može skenirati s drugog zaslona (na računalu **Spremi QR kod** sprema kod kao PNG), **Upiši u NFC oznaku** sprema ga na upisivu NFC oznaku, a **Kopiraj** ga stavlja u međuspremnik. Dok je taj okvir otvoren i ispred Vas, telefon istu poveznicu nudi i svakom NFC čitaču, pa netko može preuzeti kontakt tako da telefon prisloni uz Vaš, bez ikakve oznake.

Dijeljenje vlastitog kontakta na ovaj način označava ga kao osobno provjeren, pa tko ga uveze vidi ikonu **Provjereni kontakt**, a ne onu za potpisani čvor. Prosljeđivanje tuđeg kontakta prenosi samo ono što je Vaša aplikacija već zabilježila o njemu.

### Ispis oznake s imenom

Na Android telefonu s Bluetoothom, **Ispiši naljepnicu** u istom okviru ispisuje kontakt kao oznaku s imenom na pisaču naljepnica Niimbot D110 punjenom 12 mm izrezanim naljepnicama ili na Niimbot B1 punjenom izrezanim naljepnicama širine 50 mm. Oznaka nosi QR kod kontakta, kratki i dugi naziv te ID čvora. Na D110 kratki naziv koji je jedan emoji stoji desno kao pribadača, a dugi naziv postaje veliki redak.

List za ispis prikazuje naljepnicu kako će se ispisati. Odaberite **Duljina naljepnice** prema roli: 30 mm ili 40 mm na D110, gdje 40 mm naljepnica dodaje zaglavlje, te 30 mm, 50 mm okruglu ili 80 mm na B1. B1 ispisuje karticu sa zaglavljem preko vrha, nazivima i ID-om čvora lijevo i QR kodom desno; kartica od 80 mm je ista, samo veća. Okrugla naljepnica ima traku preko vrha, kratki naziv iznad QR koda, a dugi naziv i ID čvora ispod. List raspoređuje naljepnicu za D110 sve dok se B1 ne poveže, a od tada za pisač koji je zadnji korišten. Uključite pisač, zatvorite aplikaciju Niimbot ako je otvorena, i dodirnite pisač kad se pojavi pod **Pisač**, zatim dodirnite **Ispiši**. Aplikacija pamti duljinu i pisač i ponovno se spaja na taj pisač sljedeći put kad je on uključen i list otvoren. Pisač ima vlastitu Bluetooth vezu, pa Vaš čvor ostaje povezan.

Dugi naziv koji bi QR kod učinio pregustim za skeniranje skraćuje se samo unutar koda, ne na naljepnici. Naziv predug za naljepnicu reže se s tri točkice (…). Kad pisač stane, list kaže zašto, npr. otvoren poklopac ili nema naljepnica.

Da dodate tuđi kontakt, koristite gumb za uvoz na popisu čvorova i odaberite **Skeniraj QR kod dijeljenog kontakta**, **Skeniraj dijeljeni kontakt putem NFC-a** ili **Unesi poveznicu dijeljenog kontakta**. Aplikacija Vas traži potvrdu s **Uvesti dijeljeni kontakt?**, i upozorava kad je kontakt onaj koji već imate.

## Prikazni nazivi

Bilo kojem čvoru možete dati lokalni prikazni naziv koji zamjenjuje njegov dugi naziv na popisu čvorova, u pojedinostima čvora, porukama, obavijestima, kartama i widgetu praćenja čvora. Postavite ga iz izbornika čvora dugim dodirom (**Postavi prikazni naziv**) ili iz kartice **Prikazni naziv** u pojedinostima čvora. Spremanje praznog naziva ga briše. Nazivi su ograničeni na 36 bajtova UTF-8, isto kao i kod Apple aplikacije.

Avatar uvijek prikazuje emitirani kratki naziv čvora. Dok je prikazni naziv postavljen, pojedinosti čvora ispod naziva prikazuju emitirani dugi naziv u retku **Dugi naziv**, pa stvarni naziv ostaje čitljiv.

Prikazni nazivi pohranjeni su samo na ovom uređaju. Nikad se ne šalju mrežom niti predaju drugoj aplikaciji, pa QR kodovi, dijeljenje kontakata, otvaranje položaja u aplikaciji za karte, te izvoz poruka, baze čvorova i GPX koriste stvarni naziv čvora. Sigurnosne kopije aplikacije uključuju prikazne nazive, kao i bilješke. Uklanjanje čvora uklanja i njegov prikazni naziv.

I Vaš vlastiti čvor može imati prikazni naziv, iz svoje kartice **Prikazni naziv**. Stavka **Uredi naziv** u dugom dodiru Vašeg čvora radi nešto drugo: mijenja naziv koji Vaš čvor emitira svima.

## Filtriranje i razvrstavanje

### Tekstualno pretraživanje

Upišite u polje **Filtar** da filtrirate čvorove po dugom nazivu, kratkom nazivu, ID-u čvora (heksadecimalno ili decimalno) ili poruci statusa. Popis se ažurira dok tipkate, a redak iznad polja broji čvorove na mreži, prikazane i ukupno.

### Prekidači filtra

Gumb za razvrstavanje na kraju polja za pretraživanje otvara izbornik s opcijama razvrstavanja pod **Razvrstaj po** i ovim prekidačima pod **Filtriraj po**.

| Filtar | Opis |
|--------|-------------|
| **Sakrij čvorove izvan mreže** | Prikaži samo čvorove čute u zadnja 2 sata |
| **Prikaži samo izravne čvorove** | Prikaži samo čvorove koje je Vaš čvor čuo izravno preko LoRa-e, bez posrednika. Čvorovi čuti preko MQTT-a se izostavljaju |
| **Uključi nepoznate** | Prikaži čvorove koji još nisu poslali korisničke podatke. **Uključeno je zadano**, pa čvor čut prije nego što su stigli njegovi podaci ostaje vidljiv; ovi nose oznaku da su nepotpuni i ne mogu im se slati izravne poruke dok njihovi korisnički podaci ne donesu javni ključ, osim ako je Vaš čvor licenciran; tada poruku prima samo licencirani čvor |
| **Isključi infrastrukturu** | Sakrij čvorove s ulogom infrastrukture (Router, Router Late, Client Base i naslijeđeni čvorovi Repeater) i svaki čvor kojem se ne može slati poruka, bez obzira na ulogu |
| **Isključi MQTT** | Sakrij čvorove čute samo preko MQTT internetskog mosta |
| **Sakrij nečute čvorove** | Sakrij čvorove koje Vaš čvor nije čuo otkad su se njegove LoRa postavke promijenile. Zadano isključeno, i ne radi ništa dok Vaš čvor ne koristi firmware 2.8.1 ili noviji |
| **Samo potpisani** | Prikaži samo čvorove čije je potpisane emisije Vaš čvor stvarno čuo i provjerio. Strože od ikone: čvor na 2.8 prikazuje se kao potpisan prema verziji firmwarea prije nego stigne ijedna potpisana emisija, a kontakt provjeren osobno na starijem firmwareu uopće nije potpisan |
| **Samo šifrirani** | Prikaži čvorove s odgovarajućim javnim ključem u evidenciji, onim koji treba šifrirana izravna poruka. Čvor s neslaganjem ključa je isključen |
| **Prikaži samo zanemarene čvorove** | Zamijeni popis čvorovima koje ste zanemarili. Svi ostali čvorovi su skriveni dok je ovo uključeno, a na vrhu popisa pojavljuje se traka koja Vas vraća natrag |

### Čvorovi nečuti pod Vašim trenutačnim postavkama

Kad se LoRa postavke Vašeg čvora promijene — drugačiji preset, regija ili frekvencijski slot — čvorovi čuti pod starim postavkama još su na popisu, ali se više ne mogu dosegnuti. Na firmwareu 2.8.1 ili novijem aplikacija ih označava narančastim vremenom zadnjeg javljanja i precrtanom ikonom signala te prikazuje traku na vrhu popisa: **N čvorova nije čuto pod Vašim trenutačnim LoRa postavkama**. Broj izostavlja Vaše favorite, Vaš vlastiti čvor i čvorove čute samo preko MQTT-a.

Traka nudi dvije radnje:

- **Zadrži** zatvara traku i ostavlja svaki čvor na mjestu. Aplikacija pamti izbor za svaki od tih čvorova, pa se traka vraća samo za čvorove koje niste zadržali. Zadržani čvor koji Vaš čvor ponovno čuje je zaboravljen i ponovno se broji nakon kasnije promjene postavki.
- **Ukloni** traži potvrdu, zatim briše svaki čvor koji traka broji.

**Ukloni** je masovno brisanje i nema poništavanja, pa koristite **Zadrži** ako očekujete povratak na stare postavke. Uklonjeni čvorovi se ponovno pojave ako ih Vaš čvor ponovno čuje.

Filtar **Sakrij nečute čvorove** radi isto skrivanje bez brisanja ičega.

### Opcije razvrstavanja

| Razvrstavanje | Opis |
|------|-------------|
| **Zadnje čuti** | Najnedavnije čuti čvorovi prvi |
| **A-Ž** | Razvrstano po dugom nazivu čvora |
| **Udaljenost** | Najbliži čvorovi prvi (potrebno dijeljenje položaja) |
| **Skokovi** | Najmanje skokova prvo |
| **Kanal** | Grupirano po indeksu kanala |
| **preko MQTT-a** | Grupirano prema tome je li čvor čut preko MQTT-a ili izravno |
| **preko favorita** (zadano) | Favoriti prvi, zatim ostali |

## Čvorovi po skoku

Dodirnite ikonu histograma skokova u gornjoj traci popisa čvorova da otvorite **Čvorovi po skoku**, stupčasti grafikon koliko čvorova stoji na kojoj udaljenosti u skokovima (0 = izravno, 1 = jedan posrednik udaljen, i tako dalje). Filtrirajte grafikon prema prozoru zadnjeg javljanja — **Sve**, **1 sat**, **8 sati** ili **24 h** — da usporedite zadnji sat s duljim razdobljem i procijenite koliko je lokalna mreža zauzeta i raširena.

## Pojedinosti čvora

Dodirom na čvor otvara se prikaz pojedinosti sa sveobuhvatnim podacima. Za sve pojedinosti o mjerenjima i telemetriji pogledajte [Mjerenja čvora](node-metrics).

Kvaliteta signala ocjenjuje se prema Vašem modemskom presetu. Isti SNR može biti dobar na presetu velikog dometa i loš na bržem. Boje SNR-a u praćenju rute i informacijama o susjedima također koriste taj preset. RSSI tekst ima vlastite boje jačine; utječe na ocjenu kvalitete samo kad je dostupno i očitanje razine šuma.

Kartica Pojedinosti sadrži kratki naziv čvora, ulogu, poruku statusa, ID-ove, vrijeme zadnjeg javljanja, broj skokova, vrijeme rada, SNR i RSSI, prijenos preko kojeg je zadnji put čut, stanje **Sigurnost** i njegov javni ključ:

![Odjeljak pojedinosti čvora](../../assets/screenshots/nodes_detail_section.png)

Ugrađene oznake stanja prikazuju ključna mjerenja na prvi pogled:

| Oznaka | Snimka zaslona |
|-----------|------------|
| Kvaliteta signala | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Razina baterije | ![Baterija](../../assets/screenshots/nodes_battery_info.png) |
| Broj skokova | ![Skokovi](../../assets/screenshots/nodes_hops_info.png) |
| Zadnje viđen | ![Zadnje viđen](../../assets/screenshots/nodes_last_heard.png) |
| Udaljenost | ![Udaljenost](../../assets/screenshots/nodes_distance_info.png) |

### Status podrške hardveru

Kad se hardver čvora prepozna, pregled pojedinosti imenuje uređaj i označava status podrške, preuzet iz registra uređaja izvornog projekta, a ne iz aplikacije:

| Oznaka | Značenje |
| --- | --- |
| Rozeta (zelena) | **Podržano** — hardver koji izvorni projekt aktivno podržava |
| Ključ (svijetloplava) | **Neovisni proizvođač** — izradio ga je i ispitao neovisni proizvođač, prikazan kao zasebna razina bez obzira je li ga projekt već promaknuo |
| Neprovjereno (crveno) | **Podržava zajednica** — hardver koji projekt ne podržava aktivno, uključujući stare ploče |

Oznaka uvijek prati oznaku, pa se status nikad ne prenosi samo bojom.

### 3D model uređaja

Kad Meshtastic web flasher ima 3D model hardvera čvora, slika uređaja na zaslonu pojedinosti nosi 3D oznaku. Dodirnite je da otvorite model preko cijelog zaslona, gdje ga povlačenjem okrećete. Na Google Play verzijama **Pogledaj u svom prostoru** postavlja model na stvarnu površinu u stvarnoj veličini preko ARCore-a, a na Androidu 10 i novijem gumb okidača sprema prikaz u Pictures/MT_SW. FOSS i verzije za računalo prikazuju model bez AR prikaza.

Model se može okretati i u pregledniku te na iPhoneu i iPadu, također bez AR prikaza.

Gumb banane (**Banana za usporedbu**) postavlja banane stvarne veličine pored uređaja, u prikazu modela i u AR prikazu. Banana je visoka 185 mm (7,3 in), pa pokazuje koliko je uređaj velik. Pri svakom otvaranju modela je isključen.

### Poveznice na uređaj ("Želim jedan")

Kad je hardver čvora prepoznat, pregled pojedinosti prikazuje sklopivi odjeljak **„Želim jedan”** s poveznicama na mjesta gdje možete kupiti uređaj ili saznati više o njemu: stranicu proizvoda proizvođača, varijante proizvoda i oglase na regionalnim tržištima (kao AliExpress, Amazon i podržani trgovci), filtrirane za Vašu zemlju. Svaka se poveznica otvara preko preusmjeravajuće usluge `msh.to`. Uređaji bez odgovarajućih poveznica nemaju taj odjeljak.

Potpuni pregledni imenik svih poveznica dostupan je i pod **Postavke → Poveznice uređaja**. Stavka je skrivena dok su postavke otvorene za udaljeni čvor.

Neke od ovih poveznica su partnerske. Na oba mjesta to stoji iznad poveznica: poveznice proizvoda mogu biti partnerske, a kupnje mogu donijeti proviziju za Meshtastic.

### Udaljena ljuska

**Otvori terminal**, u kartici **Administracija** čvora, otvara ljusku na Linux čvoru koji radi `meshtasticd` 2.8.2 ili noviji, prenesenu preko mreže. Čvor je prihvaća samo od čvora čiji je javni ključ na njegovom popisu **Sigurnost → Administratorski ključ**, istom popisu koji koristi daljinska administracija. Ljuska je isključena dok njezin operater ne uključi `DMShell: true` pod `Security` u svojoj `config.yaml`. Aplikacija prvo pokreće tu administratorsku sesiju ako ne postoji, a naslov kartice pokazuje je li aktivna. Redak se može pojaviti na svakom čvoru `meshtasticd` prije nego aplikacija zna njegovu verziju firmwarea; stariji čvor odbija ljusku kad se otvori. Terminal zauzima cijeli prozor. Ako čvor nikad ne odgovori, zaslon to kaže nakon minute; čvor s isključenom ljuskom ne odgovara ništa.

Mreža prenosi nekoliko stotina bajtova u sekundi, a terminal je tome prilagođen:

- Kad čvor odjekne prvi znak retka, ono što upisujete prikazuje se **podcrtano** na kursoru dok ga čvor ne odjekne natrag. Na upitu koji ne odjekuje, kao lozinka, ništa što upišete se ne prikazuje; u načinu retka polje za naredbe skriva tekst i ne sprema ga u povijest.
- Podnaslov prikazuje izmjereno vrijeme povratnog puta. Kad čvor prestane odgovarati, redak na vrhu terminala kaže koliko je prošlo otkad je zadnji put čut.
- Dva reda dodatnih tipki daju **ESC**, **TAB**, strelice, **HOME**, **END**, **PGUP** i **PGDN**. **CTRL** i **ALT** su ljepljivi: dodirnite jednom da se primijene na sljedeću tipku, dvaput da ih zaključate, treći put da ih otpustite. **CTRL** zatim **c** prekida pokrenutu naredbu. Ctrl i Alt fizičke tipkovnice rade kao obično.
- **Način retka**, u izborniku **⋮**, daje Vam polje za naredbe: svaka naredba ide u jednom prijenosu, **↑** i **↓** prizivaju prethodne naredbe bez pitanja čvora, a čipovi nude uobičajene naredbe za `meshtasticd` domaćina. To je najjeftiniji način korištenja ljuske na zauzetoj mreži.
- Izbornik **⋮** također lijepi iz međuspremnika i mijenja veličinu teksta.

Boje, retci napretka i `clear` prikazuju se kao u terminalu na računalu. Programi preko cijelog zaslona, poput `vi` ili `top`, iscrtavaju cijeli zaslon pri svakoj tipki, što mreža ne može prenijeti, pa terminal umjesto toga prikazuje obavijest.

## Kad se ne pojavi nijedan čvor

Popis ostaje prazan dok Vaš čvor ne čuje drugi čvor.

- **Nije povezan uređaj** — aplikacija nije povezana s čvorom. Pogledajte [Veze](connections).
- **Traženje čvorova** — čvor je povezan i sluša, ali još ništa nije stiglo. Provjerite odgovaraju li mu regija i modemski preset mreži oko Vas, i ostavite uključeno **Uključi nepoznate** da se čvor koji još nije poslao svoj naziv i dalje pojavi. Pogledajte [Postavke — Uređaj i korisnik](settings-radio-user).
- Čvor koji očekujete nedostaje — provjerite prekidače filtra. **Prikaži samo izravne čvorove**, **Isključi MQTT** i **Isključi infrastrukturu** svaki skriva cijelu kategoriju čvorova.

## Povezane teme

- [Mjerenja čvora](node-metrics) — detaljne nadzorne ploče telemetrije za svaki čvor
- [Poruke i kanali](messages-and-channels) — pošaljite izravnu poruku čvoru
- [Karta i točke](map-and-waypoints) — pregledajte položaje čvorova na karti
- [Otkrivanje lokalne mreže](discovery) — praćenje rute i podaci o susjedima za istraživanje topologije
- [Mjerač signala](signal-meter) — razumijevanje što znače stupići signala
