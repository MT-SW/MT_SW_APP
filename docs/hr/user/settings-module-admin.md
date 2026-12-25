---
title: Postavke — Moduli i administracija
parent: Korisnički priručnik
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Postavke — Moduli i administracija

Konfigurirajte izborne module funkcija i obavljajte administraciju uređaja. Moduli proširuju MT_SW specijaliziranim mogućnostima — svaki se može zasebno uključiti ili isključiti.

Uključite samo module koje koristite. Isključivanje nekorištenih modula smanjuje vrijeme u zraku, štedi bateriju i pojednostavljuje konfiguraciju. Modul koji očekujete može nedostajati iz tri razloga: uloga Vašeg čvora ga ne uključuje, Vaš firmware je stariji od izdanja koje ga je dodalo, ili ga verzija firmwarea za ovaj hardver isključuje.

Postavke modula koriste izgled s karticama, s prekidačima, padajućim izbornicima, tekstualnim poljima i klizačima:

![Postavka s prekidačem u položaju uključeno](../../assets/screenshots/settings_switch.png)

![Postavka s padajućim izbornikom, proširenim da prikaže popis opcija](../../assets/screenshots/settings_dropdown.png)

![Postavka s tekstualnim poljem s unesenom vrijednošću](../../assets/screenshots/settings_text_field.png)

![Kartica postavki modula s naslovom i grupiranim upravljačkim elementima](../../assets/screenshots/settings_titled_card.png)

## Konfiguracija modula

Svaki modul nalazi se pod **Postavke → Konfiguracija modula**.

Spremanje zaslona modula ponovno pokreće čvor: gumb glasi **Spremi i ponovno pokreni**, a čvor je nekoliko sekundi nedostupan nakon toga. Vanjska obavijest i Mesh Beacon su iznimke: njihov gumb glasi **Spremi**. Vanjska obavijest i dalje može ponovno pokrenuti čvor za neke promjene, dok se promjena Mesh Beacona primjenjuje bez ponovnog pokretanja.

### MQTT modul

Premošćuje poruke mreže prema MQTT posredniku i iz njega, radi povezivanja s internetom. Ovako proširujete mrežu izvan dometa LoRa-e ili je povezujete sa sustavima kućne automatizacije.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Adresa | Adresa MQTT posrednika | `mqtt.meshtastic.org` |
| Šifriranje omogućeno | Objavljeni paketi i dalje su šifrirani ključem kanala | Uključeno |
| JSON izlaz omogućen | Objavljuje i prima MQTT poruke kao JSON. Prikazuje se samo za čvor s firmwareom starijim od 2.8, koji je uklonio podršku za JSON, ili dok je postavka još uključena | Isključeno |
| Izvještavanje karte | Objavljuje položaj na javnu kartu — pogledajte karticu izvještavanja karte koja slijedi | Isključeno |
| MQTT proxy klijent | Dopušta povezanoj aplikaciji da prenosi MQTT promet čvora, umjesto da čvor sam dolazi do posrednika | Isključeno |
| MQTT omogućen | Uključuje MQTT most | Isključeno |
| MQTT proxy u ovoj aplikaciji | Dio **MQTT proxy klijenta** na strani aplikacije: je li ova aplikacija taj posrednik. Pokazuje radi li prosljeđivanje i može se uključiti samo dok su i **MQTT omogućen** i **MQTT proxy klijent** uključeni. Pogledajte [MQTT](mqtt) | — |
| Lozinka | Lozinka za prijavu | Ona javnog posrednika |
| Korijenska tema | Osnovna putanja MQTT teme | `msh` |
| TLS omogućen | Koristi sigurnu vezu | Isključeno |
| Korisničko ime | Korisničko ime za prijavu | Ono javnog posrednika |

Uključivanjem **Izvještavanja karte** pojavljuje se kartica suglasnosti naslovljena *Suglasnost za dijeljenje nešifriranih podataka čvora
putem MQTT-a*, s prekidačem **Slažem se.** ispod nje. Ostatak kartice ne postoji na zaslonu dok ne
potvrdite suglasnost:

| Postavka | Opis |
|---------|-------------|
| Slažem se. | Izričita suglasnost za slanje podataka Vašeg čvora, uključujući približni položaj, bez šifriranja. Izvještavanje karte ne počinje bez nje |
| Interval objave na karti | Koliko često izvještavati. Padajući izbornik fiksnih intervala od 1 sata do 72 sata — kraći nisu ponuđeni |
| Klizač preciznosti | Klizač nema vlastitu oznaku. Postavlja koliko grubo se Vaš položaj objavljuje, od 12 do 15; redak ispod glasi *±* dobivena udaljenost, u Vašim jedinicama |

Za detaljan vodič o korištenju, uključujući šifriranje, privatnost i postavljanje posrednika, pogledajte [MQTT](mqtt).

### Serijski modul

Omogućuje komunikaciju preko serijskog priključka za vanjske uređaje (GPS module, senzore ili prilagođeni hardver). Kad je uključen, serijski priključak čvora može slati i primati protobuf ili tekstualne podatke, pa vanjski mikrokontroleri ili računala mogu komunicirati s mrežom.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Brzina | Brzina priključka, od **110 Baud** do **921600 Baud** | Zadano |
| Eho | Vraća pakete koje šaljete natrag preko serijskog priključka | Isključeno |
| Način | Koji protokol priključak govori: **Zadano**, **Jednostavno**, **Protobufs**, **Tekstualna poruka**, **NMEA položaji** ili **CalTopo**, te `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` i `LOGTEXT` pod nazivima iz firmwarea | Zadano |
| Nadjačaj serijski priključak konzole | Preuzmi priključak koji obično koristi konzola za otklanjanje grešaka | Isključeno |
| GPIO pin za primanje podataka (rxd) / GPIO pin za slanje podataka (txd) | GPIO pinovi za serijsku vezu | 0 |
| Serijski omogućen | Uključuje serijsku komunikaciju | Isključeno |
| Vremensko ograničenje | Koliko se čeka prije nego se primljeni podaci tretiraju kao potpun paket. 0 koristi 250 ms | 0 |

### Modul vanjske obavijesti

Upravlja zujalicom, LED-om ili vibracijom za upozorenje na hardveru čvora. Korisno za uređaje koji moraju fizički signalizirati dolazak poruke — osobito korisno za instalacije bez nadzora ili na otvorenom.

Postoje dva neovisna okidača — dolazna **poruka** i primljeni znak **zvona** —
i svaki može zasebno pokretati LED, zujalicu i motor za vibraciju, što daje šest prekidača. Firmware uključuje
modul i bira izlaze na hardveru koji ima zujalicu, motor za vibraciju ili LED za obavijest; inače su sve
postavke isključene na početku.

| Postavka | Opis |
|---------|-------------|
| Aktivno | Je li LED pin aktivan visoko ili nisko. Prikazuje se kad je postavljen **GPIO izlazni pin** |
| Upozori pri primanju zvona / GPIO zujalica upozorava pri primanju zvona / GPIO motor za vibraciju upozorava pri primanju zvona | Koji izlazi se aktiviraju pri primanju znaka zvona |
| Upozori pri primanju poruke / GPIO zujalica upozorava pri primanju poruke / Upozorenje vibracijom | Koji izlazi se aktiviraju pri dolaznoj poruci |
| Vanjska obavijest omogućena | Glavni prekidač za modul |
| Trajanje GPIO izlaza | Koliko dugo traje pojedinačno upozorenje |
| Vrijeme ponavljanja | Ponavlja upozorenje ovoliko dugo dok se ne potvrdi. **Nepostavljeno** isključuje ponavljanje |
| GPIO izlazni pin | Pin na koji je spojen LED |
| GPIO izlazni pin zujalice | Pin na koji je spojena zujalica |
| GPIO izlazni pin vibracije | Pin na koji je spojen motor za vibraciju |
| Melodija | Ton koji se svira na PWM zujalici, u RTTTL formatu. Može se uvesti iz datoteke |
| Koristi I2S kao zujalicu | Upozorenje šalje kroz I2S audio izlaz |
| Koristi PWM zujalicu | Pogoni zujalicu PWM-om, što omogućuje tonove, a ne jednu visinu. Prikazuje se kad je postavljen **GPIO izlazni pin zujalice** |

### Modul Store & Forward

Privremeno pohranjuje poruke za čvorove koji su bili izvan mreže, pa ih ponovno šalje kad se ti čvorovi vrate. Ključno za mreže u kojima čvorovi redovito ulaze i izlaze iz dometa — osigurava da se poruke ne izgube pri kratkim prekidima. Poslužitelj treba ESP32 s PSRAM-om ili Linux `meshtasticd` čvor. Čvor u ulozi Router ili Router Late ponaša se kao poslužitelj i kad je postavka poslužitelja isključena.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Najveći broj vraćenih poruka | Najviše pohranjenih poruka vraćenih po zahtjevu. 0 koristi 25 | 0 |
| Vremenski prozor povijesti | Koliko unatrag, u minutama, se vraćaju pohranjene poruke. 0 koristi 240 | 0 |
| Broj zapisa | Najviše poruka za pohranu. 0 koristi tri četvrtine slobodnog PSRAM-a | 0 |
| Pošalji otkucaj | Povremeno najavljuje da je ovaj čvor poslužitelj za pohranu i slanje | Isključeno |
| Poslužitelj | Djeluje kao poslužitelj za pohranu i slanje za mrežu | Isključeno |
| Store and Forward omogućen | Uključuje pohranu i slanje | Isključeno |

### Modul Range Test

Automatizirani alat za ispitivanje dometa radi procjene kvalitete veze među čvorovima. Kad je uključen, čvor povremeno šalje testne poruke s brojačima koji rastu. Čvor primatelj bilježi te poruke, pa možete hodati ili voziti i poslije analizirati na kojoj udaljenosti su poruke prestale stizati.

Range Test radi samo na zaštićenom primarnom kanalu. Dok Vaš primarni kanal još koristi zadani ključ kanala, kontrole intervala i CSV-a ostaju onemogućene — i dalje možete isključiti modul koji je već uključen — a spremanje prisilno isključuje modul ako je kanal vraćen na javni.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Range Test omogućen | Uključuje ispitivanje dometa | Isključeno |
| Spremi | Bilježi primljene testne podatke kao CSV na vlastitom datotečnom sustavu čvora. Samo za ESP32 čvorove | Isključeno |
| Interval pošiljatelja | Vrijeme između testnih slanja, odabrano iz padajućeg izbornika fiksnih intervala. **Nepostavljeno** zaustavlja slanje | Nepostavljeno |

### Modul Telemetrija

Upravlja time koje telemetrijske podatke Vaš čvor dijeli s mrežom. Telemetrija uključuje zdravlje uređaja (bateriju, vrijeme rada) i podatke senzora okoline (temperaturu, vlažnost, tlak).

Svaka od četiri skupine mjerenja ima vlastiti prekidač za uključivanje i vlastiti interval, pa možete često javljati stanje baterije, a senzore rijetko. Intervali idu od 30 minuta do 72 sata.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Mjerenja kvalitete zraka omogućena | Javlja podatke čestičnog i CO₂ senzora | Isključeno |
| Interval mjerenja kvalitete zraka | Koliko često ih javljati | — |
| Emitiraj mjerenja uređaja | Šalje mjerenja uređaja mreži. Kad je isključeno, šalju se samo povezanim klijentima. Prikazuje se samo na firmwareu 2.7.13 i novijem | Isključeno |
| Interval mjerenja uređaja | Koliko često javljati bateriju, vrijeme rada i iskorištenost kanala | — |
| Prikaz u Fahrenheitima | Koristi °F na zaslonu uređaja. Ovo je samo zaslon čvora — aplikacija slijedi jezičnu postavku Vašeg telefona, pogledajte [Jedinice i jezična postavka](units-and-locale) | Isključeno |
| Mjerenja okoline omogućena | Javlja priključene senzore okoline | Isključeno |
| Interval mjerenja okoline | Koliko često ih javljati | — |
| Mjerenje snage omogućeno | Javlja očitanja napona i struje po kanalu | Isključeno |
| Interval mjerenja snage | Koliko često ih javljati | — |
| Zaslon snage | Prikazuje očitanja snage i na zaslonu uređaja | Isključeno |
| Prikaži kvalitetu zraka na zaslonu uređaja | Prikazuje očitanja kvalitete zraka i na zaslonu uređaja. Prikazuje se za firmware 2.7.18 i novije | Isključeno |
| Prikaži okolinu na zaslonu uređaja | Prikazuje očitanja okoline i na zaslonu uređaja | Isključeno |

Pogledajte [Telemetrija i senzori](telemetry-and-sensors) za podržane senzore i preporuke za konfiguraciju.

### Modul Gotove poruke

Unaprijed postavljene poruke dostupne s fizičkih gumba čvora (za čvorove s okretnim enkoderima, tipkovnicama ili sličnim ulaznim hardverom). Definirajte popis brzih poruka koje se mogu poslati bez povezanog telefona — idealno za terenski rad.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Događaj okretanja u smjeru kazaljke / Događaj okretanja suprotno od kazaljke / Događaj pritiska enkodera | Koji događaj tipke proizvodi svaka radnja enkodera: **Nema**, **Gore**, **Dolje**, **Lijevo**, **Desno**, **Odaberi**, **Natrag** ili **Odustani** | Nema |
| Poruke | Popis poruka odvojen novim redom | Prazno |
| Pin A / Pin B / Pin pritiska | Tri pina na koja je spojen okretni enkoder | 0 |
| Okretni enkoder | Koristi okretni enkoder kao ulazni uređaj | Isključeno |
| Pošalji zvono | Šalje znak zvona uz poruku, da se modul vanjske obavijesti čvora primatelja može oglasiti | Isključeno |
| Ulaz gore/dolje/odaberi | Zasebna, jednostavnija shema unosa pomoću gumba gore/dolje/odaberi umjesto enkodera | Isključeno |

Neke ploče s ugrađenim enkoderima ili tipkama dolaze s popunjenim postavkama unosa. Dva starija
polja, **Gotova poruka omogućena** i **Dopusti izvor unosa**, pojavljuju se samo za čvor s firmwareom
starijim od 2.7 ili dok još imaju vrijednost.

### Modul Audio

Podrška za Codec2 audio za glasovnu komunikaciju niske propusnosti preko mreže. Ovo je **eksperimentalna** funkcija koja glas kodira u vrlo male podatkovne pakete koristeći Codec2 kodek. Treba određeni hardver, I2S mikrofon i zvučnik, a kvaliteta glasa je niska.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Bitrate | Codec2 bitrate, od **450 bps** do **3200 bps**. Niže brzine troše manje propusnosti i daju lošiji zvuk | Zadano |
| Codec2 omogućen | Uključuje audio modul | Isključeno |
| I2S pin takta | GPIO pin za I2S bitni takt | 0 |
| I2S pin ulaznih podataka | GPIO pin za I2S ulazne podatke | 0 |
| I2S pin izlaznih podataka | GPIO pin za I2S izlazne podatke | 0 |
| I2S pin odabira riječi | GPIO pin za I2S odabir riječi | 0 |
| PTT pin | GPIO pin za gumb za govor (push-to-talk). 0 koristi GPIO 39 | 0 |

### Modul Remote Hardware

Upravljanje GPIO pinovima preko mreže. Omogućuje udaljenom čvoru da čita ili piše GPIO pinove na drugom čvoru — korisno za aktiviranje releja, čitanje prekidača ili upravljanje vanjskim hardverom na daljinu.

> ⚠️ **Upozorenje:** Uključivanje **Dopusti pristup nedefiniranim pinovima** daje udaljenim čvorovima pristup svim GPIO pinovima, što može ometati vlastiti hardver čvora. Uključite ga samo na namjenskim GPIO čvorovima.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Dopusti pristup nedefiniranim pinovima | Dopušta pristup bilo kojem GPIO pinu (sigurnosni rizik) | Isključeno |
| Dostupni pinovi | Do 4 GPIO pina koje ovaj čvor izlaže za čitanje/pisanje na daljinu | Nema |
| Remote Hardware omogućen | Uključuje udaljeni pristup GPIO-u | Isključeno |

### Modul Informacije o susjedima

Emitira informacije o izravno čutim susjedima, što omogućuje kartiranje topologije mreže. Svaki omogućeni čvor povremeno dijeli popis drugih čvorova koje može čuti i kvalitetu njihova signala.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Informacije o susjedima omogućene | Uključuje emitiranje podataka o susjedima | Isključeno |
| Odašiljanje preko LoRa-e | Emitira informacije o susjedima i preko LoRa-e, ne samo preko MQTT-a i povezane aplikacije. Nedostupno na kanalu koji koristi zadani ključ i naziv | Isključeno |
| Interval ažuriranja | Koliko često emitirati popis susjeda, u sekundama. Najmanje 4 sata | 0 (zadano za firmware) |

Pogledajte [Otkrivanje lokalne mreže](discovery) za to kako koristiti podatke o susjedima za istraživanje topologije mreže.

### Modul Ambijentalno osvjetljenje

Upravlja ugrađenim NeoPixel ili drugim adresabilnim RGB LED-ovima na podržanom hardveru. Može služiti kao vizualni prikaz stanja, svjetla za obavijesti ili ukrasni efekti.

Boju birajte u retku **Unaprijed postavljene boje** uzorka ili klizačima **Crvena**, **Zelena** i **Plava**.
**Napredno** otvara polja s brojevima za ove iste tri vrijednosti.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Struja | Struja pogona LED-a, 0 do 31 | 10 |
| Stanje LED-a | Uključuje ili isključuje LED | Isključeno |
| Crvena / Zelena / Plava | Pojedinačne vrijednosti kanala boje, 0 do 255 | Izvedeno iz broja čvora |

### Modul Senzor detekcije

Pretvara Vaš čvor u sustav upozorenja za senzor pokreta ili vrata. Kad GPIO pin zabilježi promjenu stanja (pokret otkriven, vrata otvorena), čvor preko mreže emitira poruku upozorenja.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Senzor detekcije omogućen | Uključuje senzor detekcije. Također mora biti uključen za čvorove koji primaju njegova upozorenja ili crtaju njegov dnevnik | Isključeno |
| GPIO pin za praćenje | GPIO pin spojen na senzor. 0 isključuje modul | 0 |
| Najmanje vrijeme između emitiranja detekcija | Najmanje vrijeme između emitiranja upozorenja | 0, što firmware tretira kao 1 sat (12 sati na ulogama Router) |
| Naziv | Prilagođeni naziv ovog senzora, koristi se u njegovim porukama | Prazno |
| Pošalji zvono | Uključuje znak zvona u upozorenja | Isključeno |
| Interval emitiranja stanja | Koliko često slati stanje senzora bez obzira je li išta otkriveno. **Nepostavljeno** šalje samo pri detekciji | Nepostavljeno |
| Vrsta okidača | Kako se stanje pina preslikava u događaj detekcije: **Visoko**, **Nisko**, **Uzlazni rub**, **Silazni rub**, **Oba ruba visoko** ili **Oba ruba nisko** | Visoko |
| Koristi interni pull-up | Uključuje interni pull-up otpornik pina | Isključeno |

### Modul Paxcounter

Brojač ljudi pomoću Wi-Fi i BLE zahtjeva za sondiranje. Broji obližnje uređaje pasivnim osluškivanjem zahtjeva za sondiranje koje telefoni i prijenosna računala šalju pri traženju mreža. Dostupan samo na ESP32 uređajima. Brojevi su približni, jer jedna osoba može nositi više uređaja, pa modul odgovara za procjenu prometa pješaka na početku staza ili na mjestima održavanja događaja.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| BLE prag (dBm) | Ista granica za BLE oglase | 0, što firmware tretira kao −80 dBm |
| PAX brojač omogućen | Uključuje brojanje ljudi. Wi-Fi i Bluetooth moraju biti oboje isključeni na čvoru da bi funkcija radila | Isključeno |
| Interval ažuriranja | Koliko često javljati brojeve | — |
| Wi-Fi prag (dBm) | Zanemaruje Wi-Fi sondiranja slabija od ove vrijednosti, da se udaljeni uređaji ne broje | 0, što firmware tretira kao −80 dBm |

### Modul Poruka statusa

Poruka statusa nema zaslon modula. Uređuje se zajedno s ostatkom identiteta čvora, na
[Postavke — Uređaj i korisnik](settings-radio-user#korisnički-profil).

### Modul Mesh Beacon

Emitira poziv u Vašu mrežu i prima pozive od drugih. Stavka se pojavljuje samo na čvorovima s firmwareom 2.8.0 ili novijim. Za cijeli postupak pogledajte [Otkrivanje lokalne mreže](discovery).

### Modul TAK

Integracija Team Awareness Kit za suradnju s ATAK-om i WinTAK-om. Stavka je označena
**TAK (ATAK)**. Prije nego se pojavi na popisu modula moraju biti ispunjena dva uvjeta: čvor ima
firmware 2.8.0 ili novijeg, a njegova **Uloga uređaja** pod **Postavke → Konfiguracija uređaja → Uređaj**
postavljena je na **TAK** ili **TAK Tracker**. Pojedinosti o postavljanju i korištenju potražite u [Integracija TAK-a](tak).

## Administracija

### Daljinska administracija

Daljinska administracija mijenja postavke drugog čvora preko mreže. Ciljni čvor mora imati Vaš javni ključ na popisu svojih unosa **Administratorski ključ**, postavljenih na zaslonu **Postavke → Sigurnost**.

1. Dodirnite ciljni čvor na popisu čvorova da otvorite njegov zaslon pojedinosti.
2. U kartici **Administracija** dodirnite **Daljinska administracija**. Aplikacija prvo uspostavlja sesiju s čvorom, prikazujući *Uspostavljanje daljinske sesije…*, zatim otvara njegove **Postavke**.
3. Izmijenite konfiguraciju.
4. Dodirnite **Spremi** ili **Spremi i ponovno pokreni**. Promjene se šalju preko mreže.

### Radnje uređaja

**Postavke → Administracija** sadrži jednokratne radnje, svaka iza dijaloškog okvira za potvrdu:

| Radnja | Što radi |
|---|---|
| Postavi vrijeme | Šalje sat Vašeg telefona čvoru |
| Ponovno pokreni | Ponovno pokreće čvor |
| Ponovno pokreni u DFU način | Ponovno pokreće nRF52 čvor u njegov bootloader, gdje ostaje izvan mreže dok se ne upiše novi firmware ili dok se ne resetira. Na bootloaderu 2.6.0 i novijem pokreće instalirani firmware nakon 6 minuta bez aktivnosti ažuriranja. Prikazuje se samo za nRF52 čvorove |
| Isključi | Isključuje čvor |
| Tvornički reset | Vraća sve postavke na tvorničke zadane vrijednosti |
| Reset baze čvorova | Briše bazu čvorova. Ovaj dijaloški okvir ima prekidač **Sačuvaj favorite?** |

> ⚠️ **Upozorenje:** Tvornički reset briše sve postavke, kanale i ključeve i ne može se poništiti. Prije resetiranja koristite **Izvezi konfiguraciju** da spremite postavke čvora i **Sigurnosne kopije ključeva** na zaslonu Sigurnost da spremite njegove ključeve, kako biste ih poslije mogli vratiti.

### Sigurnosna kopija i vraćanje

**Postavke → Sigurnosna kopija i vraćanje** zapisuje cijelu konfiguraciju povezanog čvora u datoteku pomoću **Izvezi konfiguraciju**, a spremljenu datoteku čita pomoću **Uvezi konfiguraciju**. Postavke upravljanja prometom izvoze se, ali se pri uvozu ne primjenjuju. Izvezite prije tvorničkog reseta ili da kopirate postavke jednog čvora na drugi. Odjeljak se prikazuje samo za Vaš vlastiti čvor, a ne za daljinsku administraciju.

Isti odjeljak čuva i podatke same aplikacije za čvor: njegove poruke i čvorove onako kako su pohranjeni u aplikaciji, a ne postavke čvora.

- **Sigurnosna kopija podataka aplikacije** sprema te podatke u datoteku nazvanu prema čvoru i datumu. Sadrži i ture s fotografijama, zapamćene rezultate planera, povijest uređaja, spremljena područja širenja, uvezene slojeve karte te razgovore i memoriju asistenta. Vraćanje ih dodaje i ne briše ostale. (Popis rezultata planera i povijest istog uređaja uzimaju se iz kopije.) Preuzete karte, teren, zgrade i modeli ostaju izvan kopije.
- **Vrati podatke aplikacije** zamjenjuje poruke i čvorove aplikacije za taj čvor sigurnosnom kopijom, nakon potvrde. Prihvaća samo neoštećenu sigurnosnu kopiju napravljenu aplikacijom iste verzije baze podataka. Vraćanje stupa na snagu nakon što ponovno pokrenete aplikaciju i ponovno se povežete s tim čvorom.

Obje radnje prvo prekidaju vezu s čvorom, nakon pitanja, i djeluju na podatke čvora koji je bio povezan. Bez povezanog čvora djeluju na posljednje povezani čvor. Ostaju onemogućene, uz redak *Najprije se povežite s uređajem. Još nema podataka aplikacije za sigurnosno kopiranje ili vraćanje.*, dok aplikacija ne pohrani podatke za neki čvor.

### Napredno

**Postavke → Napredno** sadrži alate koji čitaju ili ponovno pišu lokalno stanje, a također se prikazuju samo za Vaš vlastiti čvor: **Ažuriranje firmwarea** na hardveru koji podržava ažuriranje preko zraka, **Očisti bazu čvorova**, **TAK poslužitelj**, **Lokalno otkrivanje mreže** i **Ploča za otklanjanje grešaka**.

#### Očisti bazu čvorova

Uklanja čvorove iz baze čvorova — iz kopije u aplikaciji *i* iz same baze čvora, pa ovo nije samo čišćenje prikaza. Dva filtra se kombiniraju umjesto da djeluju odvojeno; zaslon to kaže kao *Odabiri se zbrajaju*.

- **Očisti čvorove zadnje viđene prije N dana** — uvijek se primjenjuje. Klizač ide od 7 do 365 dana i počinje od 30; kad je uključeno **Očisti samo nepoznate čvorove**, donja granica pada na 0.
- **Očisti samo nepoznate čvorove** — sužava isto čišćenje na čvorove koji nikad nisu poslali svoje korisničke podatke. Ograničenje dobi i dalje se primjenjuje uz to.

Zaslon prikazuje čvorove predviđene za brisanje dok mijenjate filtre. **Očisti sada** provodi čišćenje, nakon još jedne potvrde, i ne može se poništiti. Favoriti, zanemareni čvorovi i čvorovi s javnim ključem čutim u zadnjih sedam dana nikad se ne uklanjaju, bez obzira na filtre — zato popis za brisanje može biti kraći nego što očekujete.

#### Ploča za otklanjanje grešaka

Otvara kartice **Paketi** i **Dnevnici aplikacije** za pregled, filtriranje i izvoz dijagnostičkog ispisa. Pogledajte [Dnevnici za otklanjanje grešaka](debug-logs) za cijeli vodič.

### Postavke aplikacije

Odjeljak **Aplikacija** na zaslonu **Postavke** konfigurira aplikaciju, a ne čvor, i pojavljuje se samo kad je odabran Vaš vlastiti čvor. Sadrži, redom:

- **Dopusti analitiku i izvještavanje o padovima.** — uključivanje ili isključivanje dijagnostike. Samo verzija za Google Play.
- **Dostavi položaj telefona mreži** — dijeli položaj ovog telefona kad čvor nema GPS očitanje.
  Treba precizan položaj: ako je dopušten približan položaj, uključivanje traži precizan. Dok telefon miruje, njegov GPS miruje: nakon tri uzastopna očitanja na istom području, s preciznošću kojom čvor dijeli svoj položaj, aplikacija prestaje tražiti položaj dok se telefon ne pomakne, a čvor nastavlja emitirati zadnji položaj. GPS ostaje uključen kad nijedan kanal ne dijeli položaj, s punom preciznošću, na ulozi Lost and Found, ili na telefonu bez senzora pokreta.
- **Kompaktno kodiranje za ćirilicu** — kako se tretiraju znakovi slični drugima u nazivima.
- **Jezik**, **Tema** i **Jedinice**. Osim svjetle, tamne i dinamičke, **Tema** ima dvije **crno-bijele** teme (svijetla: bijela pozadina i tamni tekst, tamna: crna pozadina i svijetli tekst). U njima je cijela unutrašnjost aplikacije u nijansama sive, uključujući signal, grafikone, boje čvorova i kartu. Dijaloški okviri i izbornici mogu i dalje prikazivati nekoliko boja. **Jedinice** su metričke, imperijalne ili prate sustav, i to je stavka na koju vas šalje [Jedinice i jezična postavka](units-and-locale).
- **Prikaži pune vremenske oznake poruka**.
- **Ograničenje predmemorije baze uređaja**, koje određuje koliko se povijesti čuva.
- **Izvezi pakete dometa**, **Izvezi sve pakete** i **Izvezi bazu čvorova**.
- **Raspored čvorova** — koliko detalja prikazuje svaki redak popisa čvorova.
- **Pripremanje Wi-Fija za mPWRD-OS** — pogledajte [Veze](connections).
- **Filtar poruka** — skriva dolazne poruke koje sadrže riječi koje navedete. Bez navedenih riječi ne radi ništa.
- **Sustavni AI** — pojavljuje se samo tamo gdje su dostupne funkcije aplikacije; pogledajte
  [Funkcije aplikacije](app-functions).

Odjeljak **Dopuštenja** nalazi se iznad odjeljka **Aplikacija**, pa se korisnik koji je preskočio dopuštenje tijekom uvođenja može vratiti na njega. Ispod njega je **Informacije** s **Prikaži uvod**, **Obavijesti aplikacije**, **Postavke sustava**, **O aplikaciji**, verzijom aplikacije i **Chirpy Hop**, igricom trčanja. Zaslon zatvara **Pomoć i dokumentacija**.

### O aplikaciji

**Postavke → O aplikaciji** prikazuje identitet same aplikacije, a ne čvora, u tri odjeljka:

- **Što je MT_SW?** — kratak opis projekta.
- **Aplikacije** — otvara se s **Trebate hardver?**, rotirajućim prikazom popularnih uređaja koji vodi na mjesto gdje ga možete kupiti. Također navodi GitHub repozitorij, verziju pokrenute aplikacije i **Zahvale** (pogledajte sljedeći odjeljak).
- **Informacije o projektu** — poveznice na web stranicu, na ovu dokumentaciju i na licencu GNU GPL v3 pod kojom je aplikacija objavljena.

Podnožje navodi autorsko pravo i to da je aplikacija slobodan softver bez jamstva, koji smijete dalje distribuirati pod istom licencom.

### Zahvale

Dolazi se iz **O aplikaciji**, a popisuje svaku biblioteku otvorenog koda koju aplikacija sadrži, s njezinom licencom, generiranu pri izgradnji pomoću AboutLibraries.

### Rješavanje problema s daljinskom administracijom

- **„Nije moguće doći do čvora — pokušajte ponovno ili se približite.”** Ciljni čvor može biti izvan dometa ili nedostupan, ili ne navodi Vaš javni ključ kao administratorski ključ. Provjerite unose **Administratorski ključ** na ciljnom čvoru.
- **„Povežite uređaj za administraciju daljinskih čvorova.”** Vaš vlastiti čvor nije povezan. Ponovno ga povežite na zaslonu [Veze](connections).
- **Promjene se ne primjenjuju** — neke postavke zahtijevaju ponovno pokretanje da bi stupile na snagu. Nakon spremanja pokušajte radnju Ponovno pokreni.

## Povezane teme

- [Postavke — Uređaj i korisnik](settings-radio-user) — osnovne postavke čvora i profil korisnika
- [Referenca konfiguracije modula](https://meshtastic.org/docs/configuration/module) — detaljna dokumentacija modula na meshtastic.org
- [Česta pitanja](https://meshtastic.org/docs/faq/) — česta pitanja na meshtastic.org
