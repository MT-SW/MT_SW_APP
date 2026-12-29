---
title: Čvorovi
parent: Uputstvo za korisnika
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

Ekran Čvorovi prikazuje svaki čvor koji je vidljiv u vašoj mreži.

## Spisak čvorova

Spisak čvorova prikazuje svaki čvor koji je vaš čvor čuo, uključujući:
- **Naziv čvora** — dugo ime čvora ili prikazno ime koje ste mu dali (vidite [Prikazna imena](#prikazna-imena))
- **Kratko ime** — identifikator od 4 znaka
- **Kvalitet signala** — SNR, RSSI i reč o kvalitetu, prikazani samo za čvorove koje je vaš čvor čuo direktno. U potpunom rasporedu čvor do kojeg se dolazi preko releja ovde umesto toga prikazuje svoj broj skokova; čvor koji je čut samo preko MQTT-a ne prikazuje ni jedno ni drugo
- **Poslednje čuo** — vreme od poslednje komunikacije
- **Udaljenost** — procenjena udaljenost (ako se dele položaji)
- **Nadmorska visina** — visina sa poslednjeg položaja čvora, prikazana samo kada taj položaj sadrži visinu
- **Baterija** — nivo baterije udaljenog čvora (ako je telemetrija uključena)

### Izbor onoga što spisak prikazuje

Spisak ima dve gustine, podešavaju se u **Podešavanja → Raspored čvora**. **Potpuni** prikazuje svako polje koje je čvor prijavio i skriva ona koja nije poslao. **Zbijeni** staje više čvorova na ekran i omogućava vam da sami izaberete polja: **Snaga**, **Vreme poslednjeg prijema**, **Relativno vreme poslednjeg prijema**, **Udaljenost i smer**, **Skokovi razdaljine**, **Signal (samo direktni)**, **Kanal** i **Uređaj i uloga**. Prekidač **Metrike okoline** važi za obe gustine. Pregled iznad prekidača pokazuje učinak pre nego što napustite ekran.

### Dodatni podaci ispod čvora

Dodatni red ispod svakog čvora ima tri dela, uključuju se u **Podešavanja → Raspored čvora**:

- **Metrike okoline** — napon i struja sa senzora (iz paketa telemetrije okoline ili napajanja; napon pored procenta baterije se ne ponavlja) na vrhu, a ispod njih svi meteorološki senzori (temperatura, vlažnost, pritisak, vetar, kiša, svetlost, UV i drugi). Zauzima onoliko redova koliko je potrebno.
- **Dodatna statistika → Etar** — sa kratkim oznakama (bez njih kada je uključeno „Samo ikonice"). Čvor sa brojem skokova prikazuje ih samo kao ikonice, s desne strane reda „Skokovi", bez dodatnog reda: iskorišćenost kanala i vreme prenosa (za čvorove osim vašeg, jer vaš već prikazuje ih više) i nivo šuma (sa LNA korekcijom, ako je podešena).
- **Dodatna statistika → Paketi** — poseban red na desnoj ivici: TX, RX, B (loši), D (duplikati) i Pros. (prosleđeno).
- **Dodatna statistika → Hardver** — poseban red na desnoj ivici: CPU, iskorišćena memorija (RAM), fleš i PSRAM, i jačina Wi-Fi signala čvora.

Sve tri opcije statistike su uključene podrazumevano. Prikazuju se samo najnoviji podaci iz paketa čvora, bez istorije i bez merenja uživo; ako poslednji paket nije imao vrednost, uzima se iz nekog ranijeg. Polja koja čvor ne šalje su skrivena.

Prikaz: **Stranice** (jedna stranica u isto vreme; stranice se menjaju same, a prevlačenje ulevo ili udesno menja ih ručno i na kratko zaustavi automatsku promenu) ili **Sve odjednom**. Prekidač **Samo ikonice (bez oznaka)** radi nezavisno od rasporeda; dugme (i) pored njega objašnjava ikonice. Pregled u podešavanjima odražava sve prekidače istovremeno.

### Oznake stanja čvora

| Oznaka | Značenje |
|-------|---------|
| Zeleno vreme poslednjeg prijema | Čvor je čut u poslednja 2 sata |
| Obično vreme poslednjeg prijema | Čvor nije čut više od 2 sata |
| Narandžasto vreme poslednjeg prijema sa precrtanom ikonicom signala | Nije čut otkako su se LoRa podešavanja vašeg čvora promenila, pa do njega odavde ne može da se dođe |
| Precrtano ime | Čvor koji ste ignorisali |
| ⭐ Omiljeni | Čvor koji ste označili kao omiljeni. |

Nema posebnog nivoa „odsutan", ali narandžasto stanje nedostupnosti ima prednost nad zelenim: čvor može biti na mreži, a ipak nedostupan na vašim trenutnim podešavanjima. Čvorovi poznati samo preko MQTT-a nikada se ne prikazuju kao nedostupni. Narandžasto stanje zahteva da vaš čvor ima firmver 2.8.1 ili noviji, prvo izdanje koje javlja koje je čvorove čulo na svojim trenutnim LoRa podešavanjima.

### Boje baterije na spisku

Nivo baterije na spisku čvorova je obojen da biste odmah videli stanje napajanja. Boje su iste kao i na svim ostalim mestima u aplikaciji:

| Boja | Nivo baterije | Značenje |
|-------|---------------|---------|
| Zlatna | 50% i više (i spoljno napajanje) | Dobro |
| Crvena | od 20% do 49% | Zadovoljavajuće: vreme je da razmislite o punjenju |
| Ljubičasta | ispod 20% | Nisko: čvor uskoro može ispasti iz mreže |

Čvor na spoljnom napajanju (adapter, solarni panel) prikazuje se kao potpuno napunjen.

### Zdravlje mreže i boje

Ekran **Zdravlje mreže** pokazuje kako se svi čvorovi nalaze u isto vreme. Na vrhu je prsten sa udelom čvorova u dobrom stanju, broj čvorova u svakom stanju i koliko ih je na mreži. Svaka kartica (Napajanje, Signal, Etar, Okolina, Resursi, Saobraćaj, Susedi) ima ikonu u boji najlošijeg čvora na toj kartici.

| Boja | Značenje |
|-------|---------|
| Zlatna | Dobro |
| Crvena | Zadovoljavajuće |
| Ljubičasta | Loše |
| Bela (crna na svetloj temi) | Vrlo loše |
| Siva | Nema podataka za ocenu |

Granice na svakoj kartici:

- **Napajanje**: dobro: 50% ili više, ili spoljno napajanje; zadovoljavajuće: 20–49%; loše: 5–19%; vrlo loše: ispod 5%.
- **Signal**: boja čvora prati njegov nivo šuma (noise floor), posle LNA korekcije ako je podešena: dobro ispod -100 dBm; zadovoljavajuće od -100 do -90 dBm; loše od -90 do -80 dBm; vrlo loše od -80 dBm naviše. Veliki broj na listi upravo je taj nivo šuma. SNR (na grafikonima, u sažetku i u izveštaju) ocenjuje se kao na listi čvorova, prema presetu i podešavanjima radija, vidi [Kako merač signala MT_SW radi](signal-meter).
- **Etar** (iskorišćenost kanala): dobro: ispod 15%; zadovoljavajuće: 15–25%; loše: 25–40%; vrlo loše: 40% i više.
- **Susedi**: dobro: 3 ili više; zadovoljavajuće: 2; loše: 1; vrlo loše: 0.
- **Okolina, Resursi, Saobraćaj**: nema ocene bojom; kartica prikazuje koliko čvorova javlja podatke.

Dugme **Samo problemi** zadržava samo čvorove ocenjene kao loši ili vrlo loši. Dugme (i) u gornjoj traci podseća vas na ove boje i granice za izabranu karticu.

Dodirom na čvor otvara se njegov detalj. Tamo iste podatke možete videti na četiri načina: **Linija** (sa obojenim zonama), **Merač**, **Stubići** i **Toplotna mapa**, a za bateriju, SNR i iskorišćenost kanala i traku **Vreme u svakom stanju**. Ikonica **Sažetak** u gornjoj traci otvara opšti pregled mreže sa grafikonima; možete ga podeliti ili sačuvati kao PDF, HTML stranicu, Markdown, tekst ili CSV.

### Uloge čvorova

Čvorovi mogu biti podešeni s različitim ulogama koje utiču na ponašanje u mreži:

| Uloga | Opis |
|------|-------------|
| Client | Standardni krajnji čvor |
| Client Base | Saobraćaj sa omiljenih čvorova tretira s prioritetom Router Late; sav ostali saobraćaj kao Client |
| Client Mute | Prima, ali ne prenosi dalje |
| Client Hidden | Kao Client Mute, uz skrivanje sa spiska čvorova |
| Router | Daje prednost prosleđivanju poruka; ostaje budan da bi prosleđivao |
| Router Late | Infrastrukturni čvor koji emituje jednom, ali tek posle svih ostalih režima (pruža dopunsko pokrivanje) |
| ~~Router Client~~ | ⚠️ **Zastarelo** (uklonjeno u firmveru 2.3.15) — više se ne može izabrati; umesto toga koristite Router ili Client |
| ~~Repeater~~ | ⚠️ **Zastarelo** (uklonjeno u firmveru 2.7.11) — više se ne može izabrati; umesto toga koristite Router |
| Tracker | Optimizovan za slanje položaja u redovnim razmacima |
| Sensor | Optimizovan za slanje telemetrije |
| TAK | Radi sa TAK sistemima (šalje/prima CoT) |
| TAK Tracker | Samo slanje položaja za TAK |
| Lost and Found | Šalje svoj položaj na podrazumevani kanal kao tekstualnu poruku u redovnim razmacima, da bi se pomoglo pri pronalaženju izgubljenog čvora |

### Izbor uloge

Većina korisnika treba da zadrži podrazumevanu ulogu **Client**. Razmislite o drugoj ulozi kada:

- **Router** — imate čvor na fiksnom, visokom mestu sa pouzdanim napajanjem (krov, brdo). Routeri ostaju budni stalno da bi prosleđivali poruke drugima i neophodni su za proširenje pokrivanja mreže. Nemojte koristiti Router na ručnim čvorovima na baterije.
- **Router Late** — infrastrukturni čvor koji uvek emituje pakete jednom, ali tek posle svih drugih režima rutiranja. Pruža dopunsko pokrivanje za lokalne grupe, a ne konkuriše glavnim ruterima.
- **Client Base** — saobraćaj sa i ka vašim omiljenim čvorovima tretira s prioritetom Router Late (tako da te poruke dobijaju dodatno prosleđivanje), a sve ostalo obrađuje kao običan Client.
- **Client Mute** — želite da primate saobraćaj mreže, ali ne želite da učestvujete u prosleđivanju. Korisno za čvorove samo za praćenje ili za smanjenje gužve u gustim područjima.
- **Tracker** — čvor bez nadzora čija je jedina svrha emitovanje GPS položaja (na primer vozilo, kućni ljubimac ili sredstvo). Spava između emitovanja da bi štedeo bateriju.
- **Sensor** — čvor bez nadzora koji javlja telemetriju okoline (temperatura, vlažnost, kvalitet vazduha). Sličan profil napajanja kao Tracker.
- **TAK / TAK Tracker** — potrebno samo ako radite sa ATAK/WinTAK sistemima. Vidite [TAK integraciju](tak) za detalje.

> 💡 **Savet:** Mreža najbolje radi kada je većina čvorova **Client** ili **Router**. Previše Client Mute čvorova smanjuje otpornost mreže; previše Routera u gustom području može dovesti do gužve. Dobro pravilo je jedan Router na svakih 5–10 Client čvorova u vašem području.

### Oznake bezbednosti

Svaki čvor ima jednu ikonicu bezbednosti pored svog imena na spisku čvorova. Dodirnite je da biste pročitali šta znači, a u tom prozoru izaberite **Prikaži sva značenja** za punu legendu. Detaljni ekran prikazuje isto stanje rečima, kao red **Bezbednost** koji otvara isti prozor.

| Ikonica | Značenje | Prikazuje se za |
|------|-----------|-----------|
| Osoba sa štitom i znakom za potvrdu (zeleno) | **Proveren kontakt** — ključ ovog čvora ste lično proverili razmenom QR kodova kontakta, pa je njegov identitet potvrđen. Najjače poverenje koje spisok prikazuje. Vaš povezani čvor takođe ima ovu oznaku | Bilo koja verzija firmvera |
| Ikonica čvorova sa štitom i znakom za potvrdu (zeleno) | **Potpisan čvor** — ovaj čvor potpisuje svoja emitovanja svojim ključem identiteta, pa je njegov identitet dosledan tokom vremena, ali ga niste lično proverili. Na firmveru 2.8 ikonica se pojavljuje već po verziji, pre nego što je čut ikakav potpisan prenos | Firmver 2.8 ili noviji, i svaki čvor čije je potpisano emitovanje vaš čvor proverio |
| 🔒 Zatvoren katanac (zeleno) | **Šifrovanje javnim ključem**: javni ključ je sačuvan i odgovara, pa su direktne poruke ovom čvoru šifrovane, osim ako je vaš sopstveni čvor licenciran | Firmver pre 2.8 ili bez prijavljene verzije |
| 🔓 Otvoren katanac (žuto) | **Nema javnog ključa**: za ovaj čvor nije primljen javni ključ, pa mu ne mogu slati direktne poruke, osim ako je vaš sopstveni čvor licenciran. Na stranici detalja čvora koristite **Zatraži podatke korisnika** da biste ga zatražili | Firmver pre 2.8 ili bez prijavljene verzije |
| Precrtan ključ (crveno) | **Neslaganje javnog ključa** — za ovaj čvor stigao je drugi ključ nakon što je jedan već bio sačuvan. Istražite pre nego što verujete | Bilo koja verzija firmvera |

Svaki čvor na firmveru 2.8 ili novijem potpisuje svoja emitovanja, pa je na tom firmveru potpisano stanje osnova, a katanci se ne prikazuju.

Direktne poruke koriste šifrovanje javnim ključem, pa vašem čvoru treba javni ključ drugog čvora pre nego što može da pošalje jednu. Odbija slanje umesto da pređe na šifrovanje kanalom. Licenciran (radio-amaterski) čvor ne treba ključ: nikada ne šifruje, pa njegove direktne poruke odlaze nešifrovane, a prihvataju ih samo licencirani čvorovi. Ključevi stižu unutar informacija o čvoru, zato otvoreni katanac obično nestane sam kada se sa tim čvorom pravilno komunicira.

Neslaganje nikada ne zamenjuje ključ koji već imate. Aplikacija zadržava prvi ključ koji je zabeležila i odbija novi, kao što to radi i firmver, pa slučajne ili neprijateljske informacije o čvoru ne mogu tiho prekinuti šifrovanje poruka kontaktu. Stranica detalja čvora prikazuje oba ključa, **Javni ključ u evidenciji** i **Novi javni ključ**; dodirnite i zadržite bilo koji od njih da ga kopirate.

Na firmveru 2.8 broj čvora se izvodi iz javnog ključa, ali ključ koji daje odabrani broj je lako napraviti, pa podudaranje broja ništa ne dokazuje. Kada oba ključa daju broj čvora, upozorenje to kaže.

Uporedite oba ključa sa vlasnikom pre nego što verujete bilo kom od njih. Tek kada vlasnik potvrdi novi ključ, na primer posle resetovanja čvora sa firmverom starijim od 2.8, dodirnite i zadržite čvor dok ste povezani sa uređajem, izaberite **Ukloni** i pustite da dva čvora ponovo razmene ključeve. Ako to uradite ranije, vaš čvor će verovati onom ključu koji prvi čuje, a to možda nije ključ vlasnika.

## Brze radnje

Sa spiska čvorova možete:
- **Dodirnuti** čvor da biste videli njegovu stranicu sa detaljima
- **Dodirnuti i zadržati** za brze radnje:
  - **Poruka**, za otvaranje direktne poruke
  - **Podesi prikazno ime**, da biste čvoru dali [lokalno ime](#prikazna-imena)
  - **Dodaj u omiljene** ili **Ukloni iz omiljenih**
  - **Isključi obaveštenja** ili **Uključi**, prikazano tek kada je vaš sopstveni čvor prijavio firmver 2.7.18 ili noviji
  - **Trasiranje putanje**, koje glasi **Trasiranje putanje za** *N* **s** i ostaje onemogućeno 10 sekundi posle svakog zahteva za trasiranje
  - **Otvori kompas**, za čvor sa položajem
  - **Otvori prikaz mreže**, za čvor sa položajem na telefonu koji podržava [AR prikaz mreže](map-and-waypoints#prikaz-ar-mreže)
  - **Ignoriši** ili **Ukloni iz ignorisanih**
  - **Ukloni**

Dok je čvor ignorisan, radnje omiljeni, poruka, trasiranje putanje i uklanjanje su onemogućene.

Ako dodirnete i zadržite **svoj čvor**, dobijate poseban meni, sa samo ovim radnjama, svaka se prikazuje tek dok je čvor povezan:

- **Ažuriraj status** otvara ekran Korisnička podešavanja sa kursorom već u polju Poruka statusa. Potreban je firmver 2.7.20 ili noviji sa uključenim modulom Poruka statusa. Vidite [Podešavanja — Uređaj i korisnik](settings-radio-user) za samo polje.
- **Izmeni ime** otvara [Podešavanja — Uređaj i korisnik](settings-radio-user), gde menjate ime koje vaš čvor emituje svima.
- **Deli kontakt** otvara [prozor kontakta](#deljenje-kontakta), na firmveru 2.6.8 ili novijem.

## Deljenje kontakta

Na ekranu detalja čvora dodirnite **Deli kontakt** da biste dobili vezu i QR kod za taj čvor. Iz istog prozora, **Deli vezu** otvara listu za deljenje na Android-u sa QR kodom priloženim kao slika, pa osoba kojoj ga šaljete može da ga skenira sa drugog ekrana (na računaru, **Sačuvaj QR kod** umesto toga čuva kod kao PNG), **Upiši na NFC oznaku** ga čuva na oznaku na koju može da se upisuje, a **Kopiraj** ga stavlja u privremenu memoriju. Dok je taj prozor otvoren i ispred vas, telefon istu vezu nudi i bilo kom NFC čitaču, pa neko može da uzme kontakt tako što će telefon približiti vašem, bez ikakve oznake.

Deljenje vašeg sopstvenog kontakta na ovaj način ga označava kao lično proveren, pa ga onaj ko ga uveze vidi sa oznakom **Proveren kontakt**, a ne sa potpisanom. Prosleđivanje tuđeg kontakta prenosi samo ono što je vaša aplikacija već zabeležila o toj osobi.

### Štampanje oznake sa imenom

Na Android telefonu sa Bluetooth-om, **Štampaj nalepnicu** u istom prozoru štampa kontakt kao oznaku sa imenom na štampaču nalepnica Niimbot D110 sa nalepnicama od 12 mm izrezanim po obliku, ili na Niimbot B1 sa nalepnicama širine 50 mm izrezanim po obliku. Oznaka sadrži QR kod kontakta, njegovo kratko i dugo ime i ID čvora. Na D110, kratko ime koje je jedan emodži nalazi se s desne strane kao igla, a dugo ime postaje veliki red.

List za štampu prikazuje nalepnicu onako kako će biti odštampana. Izaberite **Dužina nalepnice** da odgovara rolni: 30 mm ili 40 mm na D110, gde nalepnica od 40 mm dodaje traku zaglavlja, a 30 mm, 50 mm okrugla ili 80 mm na B1. B1 štampa karticu sa trakom zaglavlja preko vrha, imena i ID čvora s leve strane i QR kodom s desne; kartica od 80 mm je ista, samo veća. Okrugla nalepnica ima traku preko vrha, kratko ime iznad QR koda, a dugo ime i ID čvora ispod njega. List raspoređuje nalepnicu za D110 dok se ne poveže B1, a od tada za štampač koji je poslednji korišćen. Uključite štampač, zatvorite aplikaciju Niimbot ako je otvorena, i dodirnite štampač kada se pojavi pod **Štampač**, pa dodirnite **Štampaj**. Aplikacija pamti dužinu i štampač i ponovo se povezuje sa tim štampačem pri sledećem uključivanju, dok je list otvoren. Štampač ima svoju Bluetooth vezu, pa vaš čvor ostaje povezan.

Predugo dugo ime koje bi QR kod učinilo previše gustim za skeniranje skraćuje se samo unutar koda, ne i na nalepnici. Ime predugo za nalepnicu seče se tačkama (…). Kada štampač stane, list kaže zašto, na primer otvoren poklopac ili bez nalepnica.

Da biste dodali tuđi kontakt, koristite dugme za uvoz na spisku čvorova i izaberite **Skeniraj QR kod deljenog kontakta**, **Skeniraj deljeni kontakt preko NFC-a** ili **Unesi URL deljenog kontakta**. Aplikacija traži da potvrdite sa **Uvesti deljeni kontakt?**, i upozorava vas kada je to kontakt koji već imate.

## Prikazna imena

Svakom čvoru možete dati lokalno prikazno ime koje zamenjuje njegovo dugo ime na spisku čvorova, u detaljima čvora, porukama, obaveštenjima, mapama i vidžetu praćenja čvora. Podesite ga iz menija zadržavanja na čvoru (**Podesi prikazno ime**) ili iz kartice **Prikazno ime** u detaljima čvora. Čuvanjem praznog imena briše se. Imena su ograničena na 36 bajtova UTF-8, isto kao u Apple aplikaciji.

Avatar uvek prikazuje kratko ime koje čvor emituje. Dok je prikazno ime podešeno, detalji čvora prikazuju dugo ime koje čvor emituje u redu **Dugo ime** ispod imena, pa stvarno ime ostaje čitljivo.

Prikazna imena se čuvaju samo na ovom uređaju. Nikada se ne šalju mrežom niti se predaju drugoj aplikaciji, pa QR kodovi, deljenje kontakta, otvaranje položaja u aplikaciji za mape, i izvozi poruka, baze čvorova i GPX-a svuda koriste stvarno ime čvora. Rezervne kopije aplikacije uključuju prikazna imena, kao i beleške. Uklanjanje čvora uklanja i njegovo prikazno ime.

I vaš sopstveni čvor može imati prikazno ime, sa svoje kartice **Prikazno ime**. Stavka **Izmeni ime** u meniju zadržavanja na vašem čvoru radi nešto drugo: menja ime koje vaš čvor emituje svima.

## Filtriranje i sortiranje

### Pretraga teksta

Ukucajte u polje **Filter** da biste filtrirali čvorove po dugom imenu, kratkom imenu, ID-ju čvora (u heksadecimalnom ili decimalnom zapisu) ili poruci statusa. Spisak se ažurira dok kucate, a red iznad polja broji čvorove na mreži, prikazane i ukupno.

### Prekidači filtera

Dugme za sortiranje na kraju polja za pretragu otvara meni sa opcijama sortiranja pod **Sortiraj po** i ovim prekidačima pod **Filtriraj po**.

| Filter | Opis |
|--------|-------------|
| **Sakrij čvorove van mreže** | Prikaži samo čvorove čute u poslednja 2 sata |
| **Prikaži samo direktne čvorove** | Prikaži samo čvorove koje je vaš čvor čuo direktno preko LoRa-e, bez releja između. Čvorovi čuti preko MQTT-a se izostavljaju |
| **Uključi nepoznate** | Prikaži čvorove koji još nisu poslali podatke o korisniku. **Uključeno podrazumevano**, pa čvor čut pre nego što stignu njegovi podaci ostaje vidljiv; oni nose značku koja pokazuje da su nepotpuni i ne mogu dobiti direktnu poruku dok njihovi podaci o korisniku ne donesu javni ključ, osim ako je vaš sopstveni čvor licenciran, i tada poruku prima samo licencirani čvor |
| **Isključi infrastrukturu** | Sakrij čvorove infrastrukturne uloge (Router, Router Late, Client Base i starije Repeater čvorove) i svaki čvor komu se ne može slati poruka, bez obzira na ulogu |
| **Isključi MQTT** | Sakrij čvorove čuti samo preko MQTT internet mosta |
| **Sakrij nečute čvorove** | Sakrij čvorove koje vaš sopstveni čvor nije čuo otkako su se njegova LoRa podešavanja promenila. Podrazumevano isključeno, i ništa ne radi dok vaš čvor ne pokreće firmver 2.8.1 ili noviji |
| **Samo potpisani** | Prikaži samo čvorove čija je potpisana emitovanja vaš čvor zaista čuo i proverio. Strožije od ikonice: čvor na 2.8 se prikazuje kao potpisan po verziji firmvera pre nego što stigne ikakvo potpisano emitovanje, a kontakt lično proveren na starijem firmveru uopšte nije potpisan |
| **Samo šifrovani** | Prikaži čvorove sa odgovarajućim javnim ključem u evidenciji, ključem koji šifrovana direktna poruka zahteva. Čvor sa neslaganjem ključa se isključuje |
| **Prikaži samo ignorisane čvorove** | Zameni spisak čvorovima koje ste ignorisali. Svi ostali čvorovi su sakriveni dok je ovo uključeno, a na vrhu spiska se pojavljuje traka koja vas vraća nazad |

### Čvorovi nečuti na vašim trenutnim podešavanjima

Kada se LoRa podešavanja vašeg čvora promene — drugi predset, region ili frekvencijski slot — čvorovi čuti pod starim podešavanjima i dalje su na spisku, ali do njih više ne može da se dođe. Na firmveru 2.8.1 ili novijem aplikacija ih označava narandžastim vremenom poslednjeg prijema i precrtanom ikonicom signala, i prikazuje traku na vrhu spiska: **N čvorova nije čuto na vašim trenutnim LoRa podešavanjima**. Broj izostavlja vaše omiljene, vaš sopstveni čvor i čvorove čuti samo preko MQTT-a.

Traka nudi dve radnje:

- **Zadrži** zatvara traku i ostavlja svaki čvor na mestu. Aplikacija pamti izbor za svaki od tih čvorova, pa se traka vraća samo za čvorove koje niste zadržali. Zadržani čvor koji vaš čvor ponovo čuje se zaboravlja i ponovo se broji posle kasnije promene podešavanja.
- **Ukloni** traži da potvrdite, pa briše svaki čvor koji traka broji.

**Ukloni** je masovno brisanje i nema poništavanja, zato koristite **Zadrži** ako očekujete da se vratite na stara podešavanja. Uklonjeni čvorovi se ponovo pojavljuju ako ih vaš čvor ponovo čuje.

Filter **Sakrij nečute čvorove** radi isto skrivanje, ali ništa ne briše.

### Opcije sortiranja

| Sortiranje | Opis |
|------|-------------|
| **Poslednje čuo** | Najskorije čuti čvorovi prvi |
| **A–Š** | Sortirano po dugom imenu čvora |
| **Udaljenost** | Najbliži čvorovi prvi (zahteva deljenje položaja) |
| **Skokova razdaljine** | Najmanje skokova preko releja prvi |
| **Kanal** | Grupisano po indeksu kanala |
| **preko MQTT-a** | Grupisano po MQTT-u naspram čuto od čvora |
| **preko omiljenih** (podrazumevano) | Omiljeni čvorovi prvi, pa ostali |

## Čvorovi po skoku

Dodirnite ikonicu histograma skokova u gornjoj traci spiska čvorova da biste otvorili **Čvorovi po skoku**, stubičasti grafikon koliko čvorova stoji na svakoj udaljenosti u skokovima (0 = direktno, 1 = jedan relej udaljen, i tako dalje). Filtrirajte grafikon na prozor poslednjeg prijema — **Sve**, **1 sat**, **8 sati** ili **24 č** — da biste uporedili poslednji sat sa dužim periodom i procenili koliko je vaša lokalna mreža zauzeta i raširena.

## Detalji čvora

Dodirom na čvor otvara se prikaz detalja sa sveobuhvatnim podacima. Vidite [Metrike čvora](node-metrics) za sve detalje o metrikama i telemetriji.

Kvalitet signala ocenjuje se prema vašem predsetu modema. Isti SNR može biti dobar na predsetu velikog dometa i loš na bržem. Boje SNR-a u trasiranju putanje i podacima o susedima takođe koriste taj predset. RSSI tekst ima svoje boje jačine; utiče na ocenu kvaliteta samo kada je dostupno i očitavanje nivoa šuma.

Kartica Detalji sadrži kratko ime čvora, ulogu, poruku statusa, ID-jeve, vreme poslednjeg prijema, skokove razdaljine, vreme rada, SNR i RSSI, prenosni put na kojem je poslednji put čut, njegovo stanje **Bezbednost** i njegov javni ključ:

![Odeljak detalja čvora](../../assets/screenshots/nodes_detail_section.png)

Ugrađene oznake stanja pokazuju ključne metrike na prvi pogled:

| Oznaka | Snimak ekrana |
|-----------|------------|
| Kvalitet signala | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Nivo baterije | ![Baterija](../../assets/screenshots/nodes_battery_info.png) |
| Broj skokova | ![Skokovi](../../assets/screenshots/nodes_hops_info.png) |
| Poslednje čuo | ![Poslednje čuo](../../assets/screenshots/nodes_last_heard.png) |
| Udaljenost | ![Udaljenost](../../assets/screenshots/nodes_distance_info.png) |

### Stanje podrške hardveru

Kada se hardver čvora prepozna, prikaz detalja imenuje uređaj i označava njegov status podrške, preuzet iz registra uređaja originalnog projekta, a ne iz aplikacije:

| Oznaka | Značenje |
| --- | --- |
| Rozeta (zeleno) | **Podržano** — hardver koji originalni projekat aktivno podržava |
| Ključ (plavo) | **Hardver nezavisnih proizvođača** — napravljen i testiran od strane nezavisnog proizvođača, prikazan kao svoj stepen bez obzira na to da li ga je projekat već unapredio |
| Nepotvrđeno (crveno) | **Podržano od strane zajednice** — hardver koji projekat ne podržava aktivno, uključujući starije ploče |

Oznaka uvek prati ikonicu, tako da se stanje nikada ne prenosi samo bojom.

### 3D model uređaja

Kada Meshtastic veb flešer ima 3D model hardvera čvora, slika uređaja na ekranu detalja nosi 3D značku. Dodirnite je da biste model otvorili preko celog ekrana, gde prevlačenje okreće model. U Google Play verzijama, **Pogledaj u svom prostoru** postavlja model na stvarnu površinu u stvarnoj veličini preko ARCore-a, a na Android-u 10 i novijem dugme okidača snima prikaz u Pictures/MT_SW. FOSS i verzije za računar prikazuju model bez AR prikaza.

Model se može okretati i u pregledaču i na iPhone i iPad uređajima, takođe bez AR prikaza.

Dugme banane (**Banana za poređenje**) postavlja bananu stvarne veličine pored uređaja, u prikazivaču modela i u AR prikazu. Banana je visoka 185 mm (7,3 in), pa pokazuje koliko je uređaj velik. Isključena je svaki put kada otvorite model.

### Veze za uređaj („Želim jedan")

Kada se hardver čvora prepozna, prikaz detalja prikazuje sakrivljiv odeljak **„Želim jedan"** sa vezama ka mestima za kupovinu ili za više informacija o tom uređaju: stranica proizvođača sa proizvodom, varijante proizvoda i oglasi na regionalnim tržištima (kao AliExpress, Amazon i podržani prodavci), filtrirano za vašu državu. Svaka veza se otvara preko preusmeravanja `msh.to` usluge. Uređaji bez odgovarajućih veza ne prikazuju taj odeljak.

Potpun direktorijum svih veza, po kojem možete da listate, dostupan je i u **Podešavanja → Veze za uređaje**. Stavka je sakrivena dok imate otvorena podešavanja za udaljeni čvor.

Neke od ovih veza su partnerske. Oba mesta to kažu iznad veza: veze ka proizvodima mogu biti partnerske, a kupovine mogu doneti Meshtastic-u proviziju.

### Daljinska školjka

**Otvori terminal**, u kartici **Administracija** čvora, otvara školjku na Linux čvoru koji pokreće `meshtasticd` 2.8.2 ili noviji, prenetu preko mreže. Čvor je prihvata samo od čvora čiji je javni ključ na njegovoj listi **Bezbednost → Administrativni ključ**, istoj listi koju koristi daljinska administracija. Školjka je isključena dok operater čvora ne uključi `DMShell: true` pod `Security` u svom `config.yaml`. Aplikacija prvo pokreće tu administrativnu sesiju ako je nema, a naslov kartice pokazuje da li je aktivna. Red se može pojaviti na bilo kom `meshtasticd` čvoru pre nego što aplikacija zna njegovu verziju firmvera; stariji čvor odbija školjku kada se ona otvori. Terminal zauzima ceo prozor. Ako čvor nikad ne odgovori, ekran to kaže posle minut; čvor sa isključenom školjkom ne odgovara ničim.

Mreža prenosi nekoliko stotina bajtova u sekundi, a terminal je napravljen oko toga:

- Kada čvor ponovi prvi znak reda, ono što ukucate pojavljuje se **podvučeno** na kursoru dok čvor to ne vrati. Na upitu koji ne ponavlja, kao što je lozinka, ništa što ukucate se ne prikazuje; u režimu reda polje za komandu maskira tekst i drži ga van istorije.
- Podnaslov prikazuje izmereno vreme puta u oba smera. Kada čvor prestane da odgovara, red na vrhu terminala kaže koliko je prošlo otkako je poslednji put čut.
- Dva reda dodatnih tastera daju **ESC**, **TAB**, strelice, **HOME**, **END**, **PGUP** i **PGDN**. **CTRL** i **ALT** se lepe: dodirnite jednom da se primene na sledeći taster, dva puta da se zaključaju, treći put da se otpuste. **CTRL** pa **c** prekida izvršavanje komande. Ctrl i Alt hardverske tastature rade uobičajeno.
- **Režim reda**, u meniju **⋮**, daje vam polje za komande: svaka komanda ide u jednom prenosu, **↑** i **↓** vraćaju ranije komande bez pitanja čvora, a čipovi nude uobičajene komande za `meshtasticd` domaćina. To je najjeftiniji način da koristite školjku na zauzetoj mreži.
- Meni **⋮** takođe lepi iz privremene memorije i menja veličinu teksta.

Boje, redovi napretka i `clear` prikazuju se kao u terminalu na računaru. Programi preko celog ekrana, poput `vi` ili `top`, iscrtavaju ceo ekran za svaki taster, što mreža ne može da prenese, pa terminal umesto toga prikazuje obaveštenje.

## Kada se čvorovi ne pojavljuju

Spisak ostaje prazan dok vaš čvor ne čuje drugi čvor.

- **Nema povezanog uređaja** — aplikacija nije povezana sa čvorom. Vidite [Veze](connections).
- **Traženje čvorova** — čvor je povezan i sluša, ali ništa još nije stiglo. Proverite da se njegov region i predset modema poklapaju sa mrežom oko vas, i ostavite **Uključi nepoznate** uključenim, da se čvor koji još nije poslao svoje ime ipak pojavi. Vidite [Podešavanja — Uređaj i korisnik](settings-radio-user).
- Čvor koji očekujete nedostaje — proverite prekidače filtera. **Prikaži samo direktne čvorove**, **Isključi MQTT** i **Isključi infrastrukturu** svaka sakriva čitavu kategoriju čvorova.

## Povezane teme

- [Metrike čvora](node-metrics) — detaljni telemetrijski pregledi za svaki čvor
- [Poruke i kanali](messages-and-channels) — pošaljite direktnu poruku čvoru
- [Mapa i tačke](map-and-waypoints) — pogledajte položaje čvorova na mapi
- [Otkrivanje lokalne mreže](discovery) — trasiranje putanje i podaci o susedima za istraživanje topologije
- [Merač signala](signal-meter) — razumite šta znače stubići signala
