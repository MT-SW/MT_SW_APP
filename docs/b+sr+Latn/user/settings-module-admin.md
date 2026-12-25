---
title: Podešavanja — Moduli i administracija
parent: Uputstvo za korisnika
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Podešavanja — Moduli i administracija

Podesite opcione module funkcija i obavite administraciju uređaja. Moduli proširuju MT_SW specijalizovanim mogućnostima — svaki se može nezavisno uključiti ili isključiti.

Uključite samo module koje koristite. Isključivanje neupotrebljavanih modula smanjuje vreme prenosa, štedi bateriju i pojednostavljuje podešavanje. Modul koji očekujete može nedostajati iz tri razloga: uloga vašeg čvora ga ne uključuje, firmver je stariji od izdanja koje ga je dodalo, ili izgrađeno izdanje firmvera ga isključuje za ovaj hardver.

Podešavanja modula koriste raspored u karticama sa prekidačima, padajućim listama, tekstualnim poljima i klizačima:

![Podešavanje prekidača u uključenom položaju](../../assets/screenshots/settings_switch.png)

![Podešavanje padajuće liste, prošireno da pokaže listu opcija](../../assets/screenshots/settings_dropdown.png)

![Podešavanje tekstualnog polja sa unetom vrednošću](../../assets/screenshots/settings_text_field.png)

![Kartica podešavanja modula sa naslovom i grupisanim kontrolama](../../assets/screenshots/settings_titled_card.png)

## Konfiguracija modula

Svaki modul se nalazi pod **Podešavanja → Konfiguracija modula**.

Čuvanje ekrana modula ponovo pokreće čvor: dugme glasi **Sačuvaj i ponovo pokreni**, a čvor je nepristupačan nekoliko sekundi posle toga. Spoljno obaveštavanje i Mesh Beacon su izuzeci: njihovo dugme glasi **Sačuvaj**. Spoljno obaveštavanje ipak može ponovo pokrenuti čvor za neke izmene, dok se izmena Mesh Beacon-a primenjuje bez ponovnog pokretanja.

### MQTT modul

Premošćava poruke mreže ka MQTT brokeru i iz njega, radi povezivanja sa internetom. Tako proširujete mrežu van dometa LoRa-e ili je povezujete sa sistemima kućne automatizacije.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Adresa | Adresa MQTT brokera | `mqtt.meshtastic.org` |
| Šifrovanje uključeno | Objavljeni paketi i dalje su šifrovani ključem kanala | Uključeno |
| JSON izlaz uključen | Objavljuje i prima MQTT poruke kao JSON. Prikazuje se samo za čvor sa firmverom starijim od 2.8, koji je uklonio podršku za JSON, ili dok je podešavanje još uključeno | Isključeno |
| Izveštavanje na mapu | Objavljuje položaj na javnu mapu — vidite karticu izveštavanja na mapu koja sledi | Isključeno |
| MQTT proki klijenta | Dozvoljava povezanoj aplikaciji da nosi MQTT saobraćaj čvora, umesto da čvor sam dolazi do brokera | Isključeno |
| MQTT uključen | Uključuje MQTT most | Isključeno |
| MQTT proki u ovoj aplikaciji | Deo **MQTT proki klijenta** na strani aplikacije: da li ova aplikacija radi kao taj posrednik. Pokazuje da li posrednik radi, a može se uključiti samo dok su **MQTT uključen** i **MQTT proki klijenta** uključeni. Vidite [MQTT](mqtt) | — |
| Lozinka | Lozinka za prijavu | Lozinka javnog brokera |
| Osnovni koren | Osnovna putanja MQTT teme | `msh` |
| TLS uključen | Koristi bezbednu vezu | Isključeno |
| Korisničko ime | Korisničko ime za prijavu | Korisničko ime javnog brokera |

Uključivanje **Izveštavanja na mapu** otkriva karticu za pristanak sa naslovom *Pristanak za deljenje nešifrovanih podataka čvora
preko MQTT-a*, sa prekidačem **Slažem se.** ispod. Ostatak kartice se ne pojavljuje na ekranu
dok ne pristanete:

| Podešavanje | Opis |
|---------|-------------|
| Slažem se. | Izričit pristanak za slanje podataka vašeg čvora, uključujući približan položaj, nešifrovano. Izveštavanje na mapu ne počinje bez njega |
| Interval objavljivanja na mapu | Koliko često se izveštava. Padajuća lista fiksnih intervala od 1 sata do 72 sata — kraći se ne nudi |
| Klizač preciznosti | Klizač nema sopstvenu oznaku. Postavlja koliko grubi je objavljeni položaj, od 12 do 15; red ispod glasi *±* dobijeno rastojanje, u vašim jedinicama |

Vidite [MQTT](mqtt) za detaljan vodič o korišćenju, uključujući šifrovanje, privatnost i podešavanje brokera.

### Serial modul

Uključuje komunikaciju preko serijskog porta za spoljne integracije uređaja (GPS moduli, senzori ili hardver po meri). Kad je uključen, serijski port čvora može slati i primati protobuf ili tekstualne podatke, što omogućava spoljnim mikrokontrolerima ili računarima da komuniciraju sa mrežom.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Brzina | Brzina porta, od **110 Baud** do **921600 Baud** | Podrazumevano |
| Eho | Vraća pakete koje šaljete nazad preko serijskog porta | Isključeno |
| Režim | Koji protokol port koristi: **Podrazumevano**, **Simple**, **Protobufs**, **Text Message**, **NMEA Positions** ili **CalTopo**, plus `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` i `LOGTEXT` pod svojim nazivima u firmveru | Podrazumevano |
| Preuzmi port konzole za otklanjanje grešaka | Preuzima port koji konzola za otklanjanje grešaka obično koristi | Isključeno |
| GPIO pin za primanje podataka (rxd) / GPIO pin za slanje podataka (txd) | GPIO pinovi za serijsku vezu | 0 |
| Serial uključen | Uključuje serijsku komunikaciju | Isključeno |
| Vreme čekanja | Koliko se čeka pre nego što se primljeni podaci tretiraju kao ceo paket. 0 koristi 250 ms | 0 |

### Modul spoljnog obaveštavanja

Kontroliše zujalicu, LED ili vibraciona upozorenja na hardveru vašeg čvora. Korisno za uređaje koji treba fizički da signaliziraju kad stigne poruka — naročito korisno za instalacije bez nadzora ili na otvorenom.

Postoje dva nezavisna okidača — dolazna **poruka** i primljeni znak **zvona** —
i svaki može pokretati LED, zujalicu i vibracioni motor zasebno, što daje šest prekidača. Firmver
uključuje modul i bira izlaze na hardveru koji ima zujalicu, vibracioni motor ili LED za obaveštenja;
na ostalom hardveru sve počinje isključeno.

| Podešavanje | Opis |
|---------|-------------|
| Aktivno | Da li je LED pin aktivan na visokom ili niskom nivou. Prikazuje se kad je **GPIO izlazni pin** postavljen |
| Upozori pri primanju zvona / GPIO zujalica upozorava pri primanju zvona / GPIO vibracioni motor upozorava pri primanju zvona | Koji izlazi se aktiviraju pri primljenom znaku zvona |
| Upozori pri primanju poruke / GPIO zujalica upozorava pri primanju poruke / Upozorenje vibracionim motorom | Koji izlazi se aktiviraju pri dolaznoj poruci |
| Spoljno obaveštavanje uključeno | Glavni prekidač za modul |
| Trajanje GPIO izlaza | Koliko dugo jedno upozorenje traje |
| Vreme dosađivanja | Nastavlja da ponavlja upozorenje toliko dugo dok se ne potvrdi. **Nije postavljeno** isključuje dosađivanje |
| GPIO izlazni pin | Pin na koji je LED povezan |
| GPIO izlazni pin zujalice | Pin na koji je zujalica povezana |
| GPIO izlazni pin vibracionog motora | Pin na koji je vibracioni motor povezan |
| Melodija zvona | Ton koji se pušta na PWM zujalici, u RTTTL zapisu. Može se uvesti iz datoteke |
| Koristi I2S kao zujalicu | Šalje upozorenje preko I2S audio izlaza |
| Koristi PWM zujalicu | Pokreće zujalicu PWM-om, što omogućava tonove, a ne jedan visinu. Prikazuje se kad je **GPIO izlazni pin zujalice** postavljen |

### Modul Store & Forward

Baferuje poruke za čvorove koji su privremeno bili van mreže, pa ih ponavlja kad se ti čvorovi ponovo povežu. Suštinski važno za mreže gde čvorovi redovno izlaze i ulaze u domet — osigurava da se poruke ne izgube za vreme kratkih prekida. Server zahteva ESP32 sa PSRAM-om ili Linux `meshtasticd` čvor. Čvor u ulozi Router ili Router Late radi kao server i kad je podešavanje servera isključeno.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Najviše vraćenih iz istorije | Najviše sačuvanih poruka vraćenih po zahtevu. 0 koristi 25 | 0 |
| Prozor vraćanja istorije | Koliko unazad, u minutima, se vraćaju sačuvane poruke. 0 koristi 240 | 0 |
| Broj zapisa | Najviše poruka za čuvanje. 0 koristi tri četvrtine slobodnog PSRAM-a | 0 |
| Pošalji otkucaj | Povremeno najavljuje da je ovaj čvor store-and-forward server | Isključeno |
| Server | Radi kao store-and-forward server za mrežu | Isključeno |
| Store and Forward uključen | Uključuje store and forward | Isključeno |

### Modul Range Test

Alatka za automatsko ispitivanje dometa za procenu kvaliteta veze između čvorova. Kad je uključena, čvor periodično šalje probne poruke sa rastućim brojačima. Čvor-prijemnik beleži te poruke, pa možete da se udaljavate peške ili vozilom, a kasnije analizirate na kojem rastojanju poruke više nisu stizale.

Range Test radi samo na obezbeđenom osnovnom kanalu. Sve dok osnovni kanal još koristi podrazumevani ključ kanala, kontrole intervala i CSV-a ostaju onemogućene — i dalje možete isključiti već uključen modul — a čuvanje silom isključuje modul ako je kanal vraćen na javni.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Range Test uključen | Uključuje ispitivanje dometa | Isključeno |
| Sačuvaj | Beleži primljene probne podatke kao CSV na sopstvenom fajl-sistemu čvora. Samo čvorovi ESP32 | Isključeno |
| Interval slanja | Vreme između probnih slanja, bira se iz padajuće liste fiksnih intervala. **Nije postavljeno** zaustavlja slanje | Nije postavljeno |

### Modul Telemetry

Kontroliše koje telemetrijske podatke vaš čvor deli sa mrežom. Telemetrija obuhvata zdravlje uređaja (baterija, vreme rada) i podatke senzora okoline (temperatura, vlažnost, pritisak).

Svaka od četiri grupe metrika ima svoj prekidač i svoj interval, pa možete često javljati stanje baterije, a senzore retko. Intervali idu od 30 minuta do 72 sata.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Metrike kvaliteta vazduha uključene | Javlja podatke čestičnih i CO₂ senzora | Isključeno |
| Interval metrika kvaliteta vazduha | Koliko često se one javljaju | — |
| Emituj metrike uređaja | Šalje metrike uređaja mreži. Kad je isključeno, idu samo povezanim klijentima. Prikazuje se samo na firmveru 2.7.13 i novijem | Isključeno |
| Interval metrika uređaja | Koliko često se javljaju baterija, vreme rada i iskorišćenost kanala | — |
| Prikaz u Farenhajtu | Koristi °F na ekranu uređaja. Ovo važi samo za ekran čvora — aplikacija prati lokalitet vašeg telefona, vidite [Jedinice i lokalitet](units-and-locale) | Isključeno |
| Metrike okoline uključene | Javlja priljučene senzore okoline | Isključeno |
| Interval metrika okoline | Koliko često se one javljaju | — |
| Merenje snage uključeno | Javlja očitavanja napona i struje po kanalu | Isključeno |
| Interval metrika snage | Koliko često se one javljaju | — |
| Ekran snage | Prikazuje očitavanja snage i na ekranu uređaja | Isključeno |
| Prikaži kvalitet vazduha na ekranu uređaja | Prikazuje očitavanja kvaliteta vazduha i na ekranu uređaja. Prikazuje se za firmver 2.7.18 i noviji | Isključeno |
| Prikaži okolinu na ekranu uređaja | Prikazuje očitavanja okoline i na ekranu uređaja | Isključeno |

Vidite [Telemetrija i senzori](telemetry-and-sensors) za podržane senzore i preporuke za podešavanje.

### Modul Canned Message

Unapred podešene poruke kojima se pristupa sa fizičkih tastera čvora (za čvorove sa rotacionim enkoderima, tastaturama ili sličnim ulaznim hardverom). Definišite spisak brzih poruka koje se mogu poslati bez povezanog telefona — idealno za terensku upotrebu.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Događaj rotacije u smeru kazaljke / Događaj rotacije u suprotnom smeru / Događaj pritiska enkodera | Koji događaj tastera proizvodi svaka radnja enkodera: **Nijedan**, **Gore**, **Dole**, **Levo**, **Desno**, **Izaberi**, **Nazad** ili **Otkaži** | Nijedan |
| Poruke | Spisak poruka odvojen novim redom | Prazno |
| Pin A / Pin B / Pin pritiska | Tri pina na koja je rotacioni enkoder povezan | 0 |
| Rotacioni enkoder | Koristi rotacioni enkoder kao ulazni uređaj | Isključeno |
| Pošalji zvono | Šalje znak zvona uz poruku, kako bi modul Spoljno obaveštavanje na prijemnom čvoru mogao da zazvoni | Isključeno |
| Ulaz Gore/Dole/Izaberi | Posebna, jednostavnija šema unosa sa tasterima gore/dole/izaberi, umesto enkodera | Isključeno |

Neke ploče sa ugrađenim enkoderima ili tasterima dolaze sa popunjenim ulaznim podešavanjima. Dva starija
polja, **Canned message uključen** i **Dozvoli izvor unosa**, pojavljuju se samo za čvor sa firmverom
starijim od 2.7, ili dok još imaju neku vrednost.

### Modul Audio

Podrška za Codec2 audio za glasovnu komunikaciju male širine pojasa preko mreže. Ovo je **eksperimentalna** funkcija koja šifruje glas u vrlo male podatkove pakete pomoću Codec2 kodeka. Potreban je određeni hardver, I2S mikrofon i zvučnik, a kvalitet glasa je nizak.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Bitska brzina | Bitska brzina Codec2, od **450 bps** do **3200 bps**. Niže brzine troše manje širine pojasa i daju lošiji zvuk | Podrazumevano |
| Codec2 uključen | Uključuje audio modul | Isključeno |
| I2S pin takta | GPIO pin za I2S bit takt | 0 |
| I2S pin ulaznih podataka | GPIO pin za I2S ulazne podatke | 0 |
| I2S pin izlaznih podataka | GPIO pin za I2S izlazne podatke | 0 |
| I2S pin izbora reči | GPIO pin za I2S izbor reči | 0 |
| PTT pin | GPIO pin za taster za govor (pritisni-za-govor). 0 koristi GPIO 39 | 0 |

### Modul Remote Hardware

GPIO upravljanje preko mreže. Omogućava udaljenom čvoru da čita ili upisuje GPIO pinove na drugom čvoru — korisno za uključivanje releja, čitanje prekidača ili upravljanje spoljnim hardverom na daljinu.

> ⚠️ **Upozorenje:** Uključivanje **Dozvoli pristup nedefinisanim pinovima** daje udaljenim čvorovima pristup svim GPIO pinovima, što može da ometa sopstveni hardver čvora. Uključite ga samo na namenskim GPIO čvorovima.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Dozvoli pristup nedefinisanim pinovima | Dozvoljava pristup bilo kom GPIO pinu (bezbednosni rizik) | Isključeno |
| Dostupni pinovi | Do 4 GPIO pina koje ovaj čvor izlaže za čitanje/upis sa daljine | Nema |
| Remote Hardware uključen | Uključuje daljinski GPIO pristup | Isključeno |

### Modul Neighbor Info

Emituje podatke o direktno čutim susedima, što omogućava mapiranje topologije mreže. Svaki uključeni čvor periodično deli spisak drugih čvorova koje čuje i kvalitet njihovog signala.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Neighbor Info uključen | Uključuje emitovanje podataka o susedima | Isključeno |
| Prenosi preko LoRa-e | Emituje podatke o susedima i preko LoRa-e, a ne samo preko MQTT-a i povezane aplikacije. Nije dostupno na kanalu koji koristi podrazumevani ključ i naziv | Isključeno |
| Interval ažuriranja | Koliko često se emituje spisak suseda, u sekundama. Najmanje 4 sata | 0 (podrazumevano za firmver) |

Vidite [Lokalno otkrivanje mreže](discovery) za to kako se podaci o susedima koriste za istraživanje topologije mreže.

### Modul Ambient Lighting

Kontroliše ugrađene NeoPixel ili druge adresabilne RGB LED-ove na podržanom hardveru. Može se koristiti za vizuelne indikatore statusa, svetla za obaveštenja ili dekorativne efekte.

Boju birate u redu **Unapred podešene boje** na uzorku ili klizačima **Crvena**, **Zelena** i **Plava**.
**Napredno** otvara polja za brojeve za te tri iste vrednosti.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Struja | Struja pogona LED-a, od 0 do 31 | 10 |
| Stanje LED-a | Uključuje ili isključuje LED | Isključeno |
| Crvena / Zelena / Plava | Pojedinačne vrednosti kanala boje, od 0 do 255 | Izvedeno iz broja čvora |

### Modul Detection Sensor

Pretvara vaš čvor u sistem upozorenja za detekciju pokreta ili vrata. Kad GPIO pin otkrije promenu stanja (pokret detektovan, vrata otvorena), čvor šalje upozorenje preko mreže.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Detection Sensor uključen | Uključuje senzor detekcije. Mora biti uključen i na čvorovima koji primaju njegova upozorenja ili beleže njegov dnevnik | Isključeno |
| GPIO pin za praćenje | GPIO pin povezan sa senzorom. 0 isključuje modul | 0 |
| Najmanje vreme između emitovanja detekcija | Najmanje vreme između emitovanja upozorenja | 0, koje firmver tumači kao 1 sat (12 sati na ulogama Router) |
| Naziv | Prilagođeni naziv ovog senzora, koristi se u njegovim porukama | Prazno |
| Pošalji zvono | Uključuje znak zvona u upozorenja | Isključeno |
| Interval emitovanja stanja | Koliko često se šalje stanje senzora, bez obzira na to da li nešto jeste ili nije detektovano. **Nije postavljeno** šalje samo pri detekciji | Nije postavljeno |
| Vrsta okidača | Kako stanje pina odgovara događaju detekcije: **Visoko**, **Nisko**, **Uzlazna ivica**, **Silazna ivica**, **Bilo koja ivica — visoko** ili **Bilo koja ivica — nisko** | Visoko |
| Koristi interni pull-up | Uključuje interni pull-up otpornik pina | Isključeno |

### Modul Paxcounter

Brojač ljudi pomoću Wi-Fi i BLE proba. Broji obližnje uređaje pasivnim slušanjem proba koje telefoni i laptopovi šalju kad traže mreže. Dostupno samo na ESP32 uređajima. Brojevi su približni, jer jedna osoba može nositi više uređaja, pa modul dobro služi za procenu pešačkog saobraćaja na polaznim tačkama ili na događajima.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| BLE prag (dBm) | Ista granica za BLE oglase | 0, koje firmver tumači kao −80 dBm |
| PAX brojač uključen | Uključuje brojanje ljudi. Wi-Fi i Bluetooth moraju oba biti isključeni na čvoru da bi radilo | Isključeno |
| Interval ažuriranja | Koliko često se brojevi javljaju | — |
| Wi-Fi prag (dBm) | Zanemaruje Wi-Fi probe slabije od ovoga, tako da se udaljeni uređaji ne broje | 0, koje firmver tumači kao −80 dBm |

### Modul Status Message

Poruka statusa nema ekran modula. Menja se zajedno sa ostalim identitetom čvora, na
[Podešavanja — Uređaj i korisnik](settings-radio-user#korisnički-profil).

### Modul Mesh Beacon

Emituje poziv vašoj mreži i prima pozive drugih. Stavka se pojavljuje samo na čvorovima sa firmverom 2.8.0 ili novijim. Vidite [Lokalno otkrivanje mreže](discovery) za potpun vodič.

### Modul TAK

Integracija Team Awareness Kit za saradnju sa ATAK i WinTAK. Stavka je označena kao
**TAK (ATAK)**. Pre nego što se pojavi na spisku modula, mora biti ispunjeno dve stvari: čvor radi sa
firmverom 2.8.0 ili novijim, a njegova **Uloga uređaja** pod **Podešavanja → Konfiguracija uređaja → Uređaj** je postavljena na **TAK** ili **TAK Tracker**. Vidite [TAK integraciju](tak) za detaljno podešavanje i korišćenje.

## Administracija

### Daljinska administracija

Daljinska administracija menja podešavanja drugog čvora preko mreže. Ciljni čvor mora na svom ekranu **Podešavanja → Bezbednost** u listi **Administrativni ključ** navesti javni ključ vašeg čvora.

1. Dodirnite ciljni čvor na spisku čvorova da biste otvorili njegov ekran detalja.
2. U kartici **Administracija** dodirnite **Daljinska administracija**. Aplikacija prvo uspostavlja sesiju sa čvorom, prikazujući *Uspostavljanje daljinske sesije…*, pa otvara njegova **Podešavanja**.
3. Izmenite konfiguraciju.
4. Dodirnite **Sačuvaj** ili **Sačuvaj i ponovo pokreni**. Izmene se šalju preko mreže.

### Radnje uređaja

**Podešavanja → Administracija** sadrži radnje jednokratnog dejstva, svaka iza prozora za potvrdu:

| Radnja | Šta radi |
|---|---|
| Postavi vreme | Šalje vreme sa telefona na čvor |
| Ponovo pokreni | Ponovo pokreće čvor |
| Ponovo pokreni u DFU režim | Ponovo pokreće nRF52 čvor u njegov pokretački program, gde ostaje van mreže dok se ne upiše novi firmver ili se ne resetuje. Sa pokretačkim programom 2.6.0 i novijim, posle 6 minuta bez aktivnosti ažuriranja pokreće instalirani firmver. Prikazuje se samo za nRF52 čvorove |
| Isključi | Isključuje čvor |
| Fabričko resetovanje | Vraća svako podešavanje na fabričku vrednost |
| Resetovanje NodeDB | Briše bazu čvorova. Ovaj prozor sadrži prekidač **Sačuvaj omiljene?** |

> ⚠️ **Upozorenje:** Fabričko resetovanje briše sva podešavanja, kanale i ključeve, i ne može se poništiti. Pre resetovanja koristite **Izvezi konfiguraciju** da biste sačuvali podešavanja čvora i **Rezervni ključevi** na ekranu Bezbednost da biste sačuvali njegove ključeve, pa ih kasnije možete vratiti.

### Rezervna kopija i vraćanje

**Podešavanja → Rezervna kopija i vraćanje** zapisuje celu konfiguraciju povezanog čvora u datoteku pomoću **Izvezi konfiguraciju**, a sačuvanu datoteku vraća pomoću **Uvezi konfiguraciju**.
Podešavanja upravljanja saobraćajem se izvoze, ali se ne primenjuju pri uvozu. Izvezite pre fabričkog resetovanja ili da biste podešavanje jednog čvora preneli na drugi. Odeljak se prikazuje
samo za vaš sopstveni čvor, ne preko daljinske administracije.

Isti odeljak pravi rezervnu kopiju podataka same aplikacije za čvor: njegovih poruka i čvorova onako kako su sačuvani u
aplikaciji, a ne podešavanja čvora.

- **Napravi rezervnu kopiju podataka aplikacije** čuva te podatke u datoteku nazvanu po čvoru i datumu. Sadrži i ture sa fotografijama, zapamćene rezultate planera, istoriju uređaja, sačuvane zone prostiranja, uvezene slojeve mape, razgovore i memoriju asistenta. Vraćanje ih dodaje i ne briše ostale (lista rezultata planera i istorija istog uređaja uzimaju se iz rezervne kopije). Preuzete mape, teren, zgrade i modeli ostaju van nje.
- **Vrati podatke aplikacije** zamenjuje poruke i čvorove aplikacije za taj čvor rezervnom kopijom, posle potvrde. Prihvata samo neoštećenu rezervnu kopiju napravljenu aplikacijom sa istom verzijom baze podataka.
  Vraćanje stupa na snagu tek kad ponovo pokrenete aplikaciju i ponovo se povežete sa tim čvorom.

Obe radnje prvo isključuju čvor, posle pitanja, i deluju na podatke čvora koji je bio povezan. Bez povezanog čvora deluju na najnovije povezani čvor. Ostaju onemogućene, sa redom
*Prvo povežite uređaj. Još nema podataka aplikacije za pravljenje rezervne kopije ili vraćanje.*, dok aplikacija ne sačuva podatke za neki čvor.

### Napredno

**Podešavanja → Napredno** okuplja alatke koje čitaju ili ponovo pišu lokalno stanje, i takođe se prikazuju
samo za vaš sopstveni čvor: **Ažuriranje firmvera** na hardveru sa OTA podrškom, **Očisti bazu čvorova**,
**TAK server**, **Lokalno otkrivanje mreže** i **Panel za otklanjanje grešaka**.

#### Očisti bazu čvorova

Briše čvorove iz baze čvorova — iz kopije aplikacije *i* iz čvora samog, pa ovo nije čišćenje samo za prikaz. Dva filtera se kombinuju, a ne deluju odvojeno; ekran to kaže kao *Izbori se sabiraju*.

- **Očisti čvorove poslednji put viđene starije od N dana** — uvek se primenjuje. Klizač ide od 7 do 365 dana i počinje od 30; kad je uključeno **Očisti samo nepoznate čvorove**, njegova donja granica pada na 0.
- **Očisti samo nepoznate čvorove** — sužava isto čišćenje na čvorove koji nikad nisu poslali svoje podatke o korisniku. Ograničenje starosti se i dalje primenjuje uz to.

Ekran nabraja čvorove zakazane za brisanje dok pomerate filtere. **Očisti odmah** sprovodi čišćenje, posle još jedne potvrde, i ne može se poništiti. Omiljeni čvorovi, ignorisani čvorovi i čvorovi sa javnim ključem čutim u poslednjih sedam dana nikad se ne uklanjaju, bez obzira na filtere — zato spisak zakazanih može biti kraći nego što očekujete.

#### Panel za otklanjanje grešaka

Otvara kartice **Paketi** i **Dnevnici aplikacije** za pregled, filtriranje i izvoz dijagnostičkog izlaza. Vidite [Dnevnici za otklanjanje grešaka](debug-logs) za potpun vodič.

### Podešavanja aplikacije

Odeljak **Aplikacija** na ekranu **Podešavanja** podešava aplikaciju, a ne čvor, i
pojavljuje se samo kad je vaš sopstveni čvor izabran. Sadrži, redom:

- **Dozvoli analize i izveštavanje o padovima.** — uključivanje ili isključivanje dijagnostike. Samo verzija za Google Play.
- **Dostavi položaj telefona mreži** — deli položaj ovog telefona kad čvor nema GPS očitavanje.
  Potreban je tačan položaj: ako je dozvoljen približan položaj, uključivanje traži tačan.
  Dok telefon miruje, njegov GPS se odmara: posle tri očitavanja zaredom na istom mestu, na preciznosti na kojoj vaš čvor deli svoj položaj, aplikacija prestaje da traži položaj dok se telefon ne pomeri, a čvor nastavlja da emituje poslednji položaj. GPS ostaje uključen kad nijedan kanal ne deli položaj, na preciznosti pune vrednosti, na ulozi Lost and Found ili na telefonu bez senzora pokreta.
- **Kompaktno kodiranje za ćirilicu** — kako se znakovi koji liče jedan na drugi u nazivima tretiraju.
- **Jezik**, **Tema** i **Jedinice**. Osim svetle, tamne i dinamičke, **Tema** ima dve **crno-bele** teme (svetla: bela pozadina i tamni tekst, tamna: crna pozadina i svetli tekst). U njima je cela unutrašnjost aplikacije u nijansama sive, uključujući signal, grafikone, boje čvorova i mapu. Prozori i meniji mogu i dalje da prikazuju poneku boju. **Jedinice** su metričke, imperijalne ili prate sistem, i
  to je stavka na koju vas [Jedinice i lokalitet](units-and-locale) upućuje.
- **Prikaži pune vremenske žigove poruka**.
- **Ograničenje keša baze uređaja**, koje određuje koliko se istorije čuva.
- **Izvezi pakete opsega**, **Izvezi sve pakete** i **Izvezi bazu čvorova**.
- **Raspored čvora** — koliko detalja prikazuje svaki red spiska čvorova.
- **Wi-Fi podešavanje za mPWRD-OS** — vidite [Veze](connections).
- **Filter poruka** — skriva dolazne poruke koje sadrže reči koje nabrojite. Bez unetih reči ne radi ništa.
- **Sistemska veštačka inteligencija** — pojavljuje se samo tamo gde su funkcije aplikacije dostupne; vidite
  [Funkcije aplikacije](app-functions).

Odeljak **Dozvole** stoji iznad **Aplikacije**, pa korisnik koji je preskočio dozvolu tokom početnog uvoda može da se vrati na nju. **Informacije** stoje ispod, sa **Prikaži uvod**,
**Obaveštenja aplikacije**, **Sistemska podešavanja**, **O aplikaciji**, verzijom aplikacije i **Chirpy Hop**,
igrom trčanja. **Pomoć i dokumentacija** zatvara ekran.

### O aplikaciji

**Podešavanja → O aplikaciji** sadrži identitet same aplikacije, a ne čvora, u tri odeljka:

- **Šta je MT_SW?** — kratak opis projekta.
- **Aplikacije** — otvara se sa **Treba vam hardver?**, pokretnom karticom popularnih uređaja koja vodi ka mestu gde se može kupiti. Takođe navodi GitHub repozitorijum, verziju aplikacije koja radi i
  **Priznanja** (vidite sledeći odeljak).
- **Informacije o projektu** — veze ka sajtu, ka ovoj dokumentaciji i ka GNU GPL v3
  licenci pod kojom je aplikacija objavljena.

Podnožje navodi autorska prava i to da je aplikacija slobodan softver bez garancije, koji možete
dalje deliti pod istom licencom.

### Priznanja

Doseže se iz **O aplikaciji**, i navodi svaku biblioteku otvorenog koda koju aplikacija sadrži, sa njenom licencom,
generisano pri izgradnji pomoću AboutLibraries.

### Rešavanje problema sa daljinskom administracijom

- **„Nije moguće doći do čvora — pokušajte ponovo ili se približite.”** Ciljni čvor možda je van dometa ili van mreže, ili ne navodi javni ključ vašeg čvora kao administrativni ključ. Proverite unose **Administrativni ključ** na ciljnom čvoru.
- **„Povežite uređaj da biste administrirali udaljene čvorove.”** Vaš sopstveni čvor nije povezan. Ponovo ga povežite sa ekrana [Veze](connections).
- **Izmene se ne primenjuju** — neka podešavanja zahtevaju ponovno pokretanje da bi stupila na snagu. Pokušajte radnju Ponovo pokreni posle čuvanja.

## Povezane teme

- [Podešavanja — Uređaj i korisnik](settings-radio-user) — osnovna podešavanja čvora i korisnički profil
- [Referenca konfiguracije modula](https://meshtastic.org/docs/configuration/module) — detaljna dokumentacija o modulima na meshtastic.org
- [Često postavljana pitanja](https://meshtastic.org/docs/faq/) — česta pitanja na meshtastic.org
