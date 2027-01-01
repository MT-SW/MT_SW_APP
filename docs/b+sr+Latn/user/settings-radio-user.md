---
title: Podešavanja — Uređaj i korisnik
parent: Uputstvo za korisnika
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Podešavanja — Uređaj i korisnik

Podesite korisničko ime vašeg čvora, region i LoRa parametre, ponašanje položaja i napajanja, mrežnu i Bluetooth vezu, kao i podešavanja bezbednosti.

## Kako rade ovi ekrani

Sve je na ekranu **Podešavanja**. **Korisnik**, **LoRa**, **Kanali** i **Bezbednost** navedeni su tu direktno, pod **Konfiguracija**. **Uređaj**, **Položaj**, **Napajanje**, **Mreža**, **Prikaz** i **Bluetooth** su jedan nivo niže, pod **Podešavanja → Konfiguracija uređaja**. **Mreža** se pojavljuje samo na čvorovima sa Wi-Fi-jem ili Ethernet-om, a **Bluetooth** samo na čvorovima sa Bluetooth-om.

Polje **Pretraži podešavanja** na vrhu ekrana **Podešavanja** pronalazi podešavanje po njegovom nazivu, opisu ili srodnom izrazu, kao što je *ttl* za **Ograničenje skokova**. Izbor rezultata otvara ekran u kojem se podešavanje nalazi, pomera vas do njega i na kratko ga ističe. Dok administrirate daljinski čvor, rezultati izostavljaju podešavanja same aplikacije na ovom telefonu.

Bez povezanog čvora ekrani se i dalje otvaraju i prikazuju podešavanja poslednja očitana sa vašeg sopstvenog čvora, ispod reda *Povežite se sa uređajem da biste menjali ova podešavanja.* Kontrole ostaju onemogućene dok se ne poveže čvor.

Podešavanja koriste standardne kontrole — padajuće liste, prekidače i klizače:

| Kontrola | Snimak ekrana |
|---------|------------|
| Padajuća lista | ![Podešavanje padajuće liste, prošireno da pokaže listu opcija](../../assets/screenshots/settings_dropdown.png) |
| Prekidač | ![Podešavanje prekidača u uključenom položaju](../../assets/screenshots/settings_switch.png) |
| Klizač | ![Podešavanje klizača sa prikazanom trenutnom numeričkom vrednošću](../../assets/screenshots/settings_slider.png) |

## Korisnička podešavanja

### Korisnički profil

Na **Podešavanja → Korisnik**. Ekran takođe prikazuje **ID čvora** i **Model uređaja**, koji se samo čitaju.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Licencirani radio-amater (Ham) | Uključite ako imate dozvolu za radio-amatera. Uključivanje se prvo potvrđuje u prozoru za potvrdu, jer licencirani režim uklanja ključeve šifrovanja kanala i šalje sav saobraćaj kao običan tekst. Na firmveru koji potpisuje pakete, pregled dodaje da potpisani NodeInfo vezuje vaš pozivni znak za ključ vašeg čvora, bez dokaza da imate dozvolu, i da potpisivanje otkriva izmene, ali ne čini saobraćaj privatnim niti sprečava ponavljanje. Na vašem sopstvenom čvoru polje **Dugo ime** tada dobija naziv **Pozivni znak** (do 7 znakova), a dodaje se posebno, opcionalno polje **Dugo ime** koje se dodaje uz pozivni znak. Preko daljinske administracije polje ostaje **Dugo ime** | Isključeno |
| Dugo ime | Ime koje vaš čvor emituje. Do 24 bajta na firmveru 2.8 ili novijem, a 39 na starijem firmveru. Da biste preimenovali drugi čvor samo na ovom uređaju, vidite [Prikazna imena](nodes#prikazna-imena) | Postavlja firmver |
| Kratko ime | Do četiri znaka | Postavlja firmver |
| Poruka statusa | Kratak, javan slobodan tekst statusa koji drugi čvorovi prikazuju uz vaš čvor, do 80 bajtova, briše se sa **✕** u polju. Čvor ga emituje mreži kad ga promenite i ponovo na svakih 12 sati. Potreban je firmver 2.7.20 ili noviji; inače se ne prikazuje | Prazno |
| Nije moguće slati poruke | Označava čvor kao nesnimani ili infrastrukturni, onaj kome ne treba slati poruke. Ova aplikacija ga prikazuje ikonicom na spisku čvorova. Za promenu je potreban firmver 2.6.9 ili noviji | Isključeno |

### Primena izmena

Podnožje se pojavljuje čim nešto promenite. **Odbaci** odbacuje izmenu, a drugo dugme je upisuje na čvor: na ekranima koje firmver primenjuje ponovnim pokretanjem — Položaj, Mreža, Bluetooth, Bezbednost i većina ekrana modula — piše **Sačuvaj i ponovo pokreni**, a svuda drugde piše **Sačuvaj**.

Poruka statusa se čuva istim dugmetom **Sačuvaj**, ali nikad ne ponovo pokreće čvor — i, kao i ostatak ovog ekrana, može se menjati i na daljinskom čvoru koji administrirate. Za svoj čvor postoji prečica dok je povezan: dodirnite i zadržite svoj čvor na [spisku čvorova](nodes.md) i izaberite **Ažuriraj status**. Stariji firmver i nepovezan čvor nemaju prečicu — polje je i dalje način da se dođe do nje.

## Konfiguracija uređaja

Na **Podešavanja → Konfiguracija uređaja → Uređaj**. Ova podešavanja određuju ulogu čvora u mreži i lokalno ponašanje hardvera.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| GPIO dugmeta / GPIO zujalice | Napredno: za koje su pinove povezani korisnički taster i PWM zujalica | 0 (podrazumevano za ploču) |
| Uloga uređaja | Ponašanje čvora: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** ili **Lost and Found**. Opis izabrane uloge se pojavljuje ispod polja. Izbor **Router** ili **Router Late** otvara prozor u kojem potvrđujete da ste pročitali uputstvo o ulogama uređaja, pre nego što se uključi **Prihvati** | Client |
| Isključi LED otkucaj | Kontroliše trepereći LED statusa. Uprkos nazivu, prekidač je uključen dok LED treperi | Uključeno (LED treperi) |
| Dvostruki dodir kao dugme | Tretira dvostruki dodir na podržanom akcelerometru kao pritisak na dugme | Isključeno |
| Interval emitovanja informacija o čvoru | Koliko često čvor ponovo objavljuje sebe. Padajuća lista fiksnih intervala: **Nije postavljeno**, pa od 3 do 72 sata | 3 sata |
| Režim ponovnog emitovanja | Koje pakete čvor prosleđuje: **Svi**, **Svi bez dekodiranja**, **Samo lokalni**, **Samo poznati**, **Nijedan** ili **Samo Core Portnums**. Opis izabranog režima se pojavljuje ispod polja. **Nijedan** nije dozvoljen uz uloge Router | Svi |
| Časovna zona | POSIX niz časovne zone za datume na ekranu čvora i u njegovom dnevniku. **Koristi časovnu zonu ovog uređaja** ga popunjava sa telefona ili računara na kojem radi aplikacija, a **✕** ga briše | Prazno |
| Trostruki klik za ad hoc ping | Šalje položaj na osnovnom kanalu kad se korisnički taster pritisne tri puta | Uključeno |

## LoRa konfiguracija

Na **Podešavanja → LoRa**. Ova podešavanja određuju gde i kako čvor emituje. Region, predset i ručna podešavanja modema su na kartici **Opcije**. Ostalo je na **Napredno**.

> ⚠️ **Važno:** Rad bez ispravnog regiona može biti suprotno lokalnim radio propisima. Vidite [vodič za podešavanje regiona](https://meshtastic.org/docs/getting-started/initial-config) na meshtastic.org za detalje.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Širina pojasa (kHz) | Samo ručni režim: širina kanala u kHz, upisuje se direktno. U regionu 2.4 GHz aplikacija umesto toga nudi listu širina pojasa koje vaš čvor podržava, na vrhu sa **Podrazumevano (812,5 kHz)**. Sačuvana vrednost koja nije na toj listi prikazuje se kao *Nije podržano* i blokira čuvanje dok ne izaberete podržanu | Iz predseta |
| Brzina kodiranja | Samo ručni režim: od 5 do 8, imenilac 4/n. Veća zaštita zahteva više vremena prenosa | Iz predseta |
| Prepisivanje brzine kodiranja | Samo režim predseta, firmver 2.7.18 ili noviji: podiže brzinu kodiranja predseta radi veće ispravke grešaka, a zadržava njegovu širinu pojasa i faktor širenja. Nude se samo brzine veće od predsetove, a predset već na 4/8 ih nema. Čvorovi na istom predsetu i dalje se čuju, ali svaki paket duže traje u etru i troši više cikličnog trajanja. Prelazak na predset koji već ispunjava prepisivanje ga vraća na podrazumevani za predset | Podrazumevano za predset |
| Prepisivanje frekvencije | Potpuno zamenjuje izračunatu radnu frekvenciju, u MHz. Ne pomera izračunatu vrednost. Dok je 0, polje prikazuje izračunatu frekvenciju sa **Automatski** pored nje | 0 (koristi izračunatu) |
| Frekvencijski slot | Koji slot u okviru opsega regiona da se koristi. Na 0 region bira slot, obično prema nazivu osnovnog kanala, a polje prikazuje taj slot sa **Automatski** pored njega | 0 (automatski) |
| Ograničenje skokova | Koliko puta poruka može biti ponovljena pre nego što prestane da se prosleđuje, od 0 do 7 | 3 |
| Ignoriši MQTT | Odbacuje pakete koji su stigli preko MQTT-a, a ne vazduhom. Firmver ovo uključuje sam kad postavite region sa ograničenjem cikličnog trajanja — opsege EU, Tajland i Ukrajinu 433 | Isključeno, dok ne postavite region sa ograničenjem cikličnog trajanja |
| U redu za MQTT | Dozvoljava prolazima da prosleđuju vaše pakete ka MQTT-u | Isključeno |
| Prepisivanje cikličnog trajanja | Zanemaruje ograničenje cikličnog trajanja regiona. U većini regiona je nezakonito; uključite ga samo tamo gde vam dozvola to dopušta | Isključeno |
| Ventilator PA isključen | Isključuje ventilator pojačavača snage. Prikazuje se samo na hardveru koji ga ima | Isključeno |
| Predseti | Kompromis između brzine i dometa, naveden punim nazivom, na primer **Long Range - Fast**. Vidite [Predseti modema](#predseti-modema) | Long Fast. Kad se čvor sa firmverom 2.8 ili novijim prvi put postavi na region Sjedinjenih Država, aplikacija bira Long Turbo |
| Region | Regulatorni region za frekvencijske opsege. Morate ga postaviti pre emitovanja. Na firmveru 2.8 ili novijem prvi postavljen region takođe stvara ključ identiteta čvora i dobija mu novi broj čvora | Nije postavljeno (mora se podesiti) |
| Pojačanje prijema RX Boosted | Dodatno pojačanje prijema na SX126x radio-uređajima; troši malo struje | Uključeno |
| Faktor širenja | Samo ručni režim: od 5 do 12. Veća vrednost širi dalje, ali sporije. Na SX127x (RF95) uređajima firmver ne prihvata 5 ili 6 i umesto toga koristi 11 | Iz predseta |
| Emitovanje uključeno | Isključivanjem ovo čvor postaje samo za prijem | Uključeno |
| Snaga predaje | U dBm. 0 koristi najveću snagu dozvoljenu za region, što najviše odgovara većini čvorova | 0 (najveća za region) |
| Transparentni režim | Čvor pretvara u sirovi LoRa modem za drugi program, kao što je meshtasticd. Aplikacija traži potvrdu pre uključivanja, jer poruke, položaji, ažuriranja čvorova i daljinska administracija prestaju da rade iz aplikacije dok je uključeno. Možete ga menjati samo na čvoru sa kojim ste povezani; daljinski čvor koji ga ima uključen prikazuje ga samo za čitanje, jer daljinska administracija ne doseže čvor u transparentnom režimu. Firmver koji ga ne podržava zanemaruje podešavanje, a čuvanje to javi. Vidite [Transparentni režim](connections#transparentni-režim) | Isključeno |
| Koristi predset | Isključite da biste **Faktor širenja**, **Brzinu kodiranja** i **Širinu pojasa** podesili ručno, umesto da se uzimaju iz predseta modema | Uključeno |

Lista predseta je takođe filtrirana na ono što region zakonski dozvoljava, pa predset dozvoljen u jednom regionu ne pojavljuje se u drugom. Promena regiona zato može ostaviti vaš trenutni predset nezakonitim — aplikacija ga popravlja sama, prelazeći na podrazumevani za region, umesto da ostavi neupotrebljivo podešavanje. Sama lista regiona filtrirana je prema tome šta vaš firmver podržava, pa se regioni dodati u 2.8 pojavljuju samo na 2.8 ili novijem, uz onaj region koji čvor već ima postavljen.

Neki regioni su dodeljeni radio-amaterima, a njihove predsete smeju koristiti samo licencirani operateri. Na firmveru 2.8 ili novijem aplikacija zna koje su to regione i sivi celu listu **Predseti** dok se za čvor koji podešavate ne uključi **Licencirani radio-amater (Ham)**; tekst ispod polja to kaže dok je siva.

### Predseti modema

Predseti Lite, Narrow, Medium Turbo i Tiny zahtevaju firmver 2.8 ili noviji — aplikacija ih na starijim čvorovima sakriva.

Ova tabela koristi kratka imena. Padajuća lista **Predseti** piše svaki pun naziv, na primer **Long Range - Fast**, **Short Range - Turbo** i **Lite - Slow**.

Vrednosti **Granica SNR** namerno su negativne. LoRa može dekodirati signale *ispod* nivoa šuma, pa negativnija granica znači da predset podnosi slabiji, bučniji signal (više dometa). Vidite [Kako merač signala radi](signal-meter) za potpuno objašnjenje.

| Predset | Domet | Brzina | Granica SNR | Najbolje za |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Gust gradski deo sa vidljivošću; aplikacije s mnogo podataka |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Gradska naselja; zgrade u nekoliko blokova |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Prigradski kratak domet; umerena gustina zgrada |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Prigradska područja; umerena gustina zgrada |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Prigradsko/seosko; umeren domet sa sporijom brzinom |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Domet sličan Long Fast, ali sa širinom pojasa 500 kHz; veći protok |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Opšta upotreba (podrazumevano)** — uravnotežen domet i brzina |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Seosko područje s reljefom; povremena upotreba |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU 866 MHz SRD opseg (širina 125 kHz); uporedivo sa Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU 866 MHz SRD opseg (širina 125 kHz); uporedivo sa Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU 868 MHz opseg (širina 62,5 kHz); izbegava smetnje drugih uređaja |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU 868 MHz opseg (širina 62,5 kHz); uporedivo sa Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Kao Medium Fast, ali sa širinom pojasa 500 kHz; nije zakonito u svakom regionu. Potreban je firmver 2.8 ili noviji |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amaterski opsezi koji ograničavaju zauzetu širinu; ovi predseti koriste 15,6 kHz. Potreban je firmver 2.8 ili noviji, SX126x ili SX127x radio-uređaj i TCXO od ±5 ppm ili bolje |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Ista ograničenja opsega kao Tiny Fast, veći domet. Ista zahtevanja za firmver, čvor i TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Zastarelo. Još se može izabrati, ali može biti uklonjeno u budućem izdanju firmvera |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Zastarelo. Firmver 2.6.5 i noviji ga više ne podržavaju |

#### Izbor predseta modema

Predset modema određuje osnovni kompromis između **dometa** i **brzine prenosa**:

- **Sporiji predseti** koriste više širenja, pa se signali dekodiraju i pri slabijim nivoima signala (niža granica SNR). To znači veći domet, ali manje bajtova u sekundi.
- **Brži predseti** stavljaju više podataka u svaki prenos, ali zahtevaju jači signal da bi se dekodirali.

**Praktične smernice:**

- **Gradska mreža (mnogo čvorova, kratke udaljenosti):** Koristite **Long Fast** (podrazumevano) ili **Short Fast**. Veća brzina znači manje gužve u etru kad mnogo čvorova deli kanal.
- **Seoska/retka mreža (malo čvorova, velike udaljenosti):** Koristite **Long Moderate**. Domet je važniji od brzine kad su čvorovi daleko jedan od drugog.
- **Usaglašenost sa regulativom EU 866/868 MHz:** Koristite **Lite Fast**, **Lite Slow**, **Narrow Fast** ili **Narrow Slow** — optimizovani su za EU SRD/868 MHz opsege sa užim širinama pojasa.
- **Fiksne infrastrukturne veze:** Koristite **Short Turbo** ili **Long Turbo** za namenske tačka-tačka veze sa dobrim antenama i vidljivošću.
- **Mešovita okruženja:** Ostanite na **Long Fast** — to je podrazumevani izbor zajednice i obezbeđuje saglasnost sa drugima u vašem području.

Svi čvorovi na istom kanalu moraju koristiti isti predset modema. Čvorovi sa neusaglašenim predsetima ne mogu da komuniciraju, čak ni ako dele istu frekvenciju i ključ šifrovanja.

Procene dometa u tabeli [Predseti modema](#predseti-modema) pretpostavljaju ravan teren i skromne antene. Prednost visine (brdo, krov) znatno povećava efektivni domet. Dobro postavljen Router sa Long Fast često može nadmašiti čvor na nivou tla sa Long Slow.

## Konfiguracija prikaza

Na **Podešavanja → Konfiguracija uređaja → Prikaz**. Ova podešavanja kontrolišu **ekran samog čvora**, a ne aplikacije.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Sat od 12 sati | Prikazuje sat čvora kao 12-časovni, a ne 24-časovni | Isključeno |
| Uvek pokazuj sever | Prikazuje se samo za čvor sa firmverom starijim od 2.7.1, ili dok je podešavanje još uključeno. Firmver 2.7.1 i noviji ga zanemaruju: stil kompasa bira se na samom čvoru, u njegovom meniju **Kompas** | Isključeno |
| Podebljan naslov | Iscrtava tekst naslova ekrana podebljano | Isključeno |
| Interval prelistavanja | Koliko često čvor sam prelazi na sledeći ekran: **Nije postavljeno** (nikad), ili od 15 sekundi do 15 minuta | Nije postavljeno |
| Orijentacija kompasa | Pomak rotacije za ruž kompasa: **0°**, **90°**, **180°** ili **270°**, svaki sa varijantom **Invertovano** | 0° |
| Režim prikaza | Raspored ekrana: **Podrazumevani raspored za 128x64 ekran**, **Optimizovano za 2-bojne ekrane**, **Invertovana gornja traka za 2-bojne ekrane** ili **TFT ekrani u punim bojama** | Podrazumevani, ili boja na čvorovima sa ekranom u boji |
| Jedinice prikaza | **Metričke** ili **Imperijalne** na ekranu čvora | Metričke |
| Okreni ekran | Okreće ekran za obrnutu ugradnju | Isključeno |
| Duga imena čvorova | Prikazuje puna imena čvorova na ekranu čvora, a ne kratka. Prikazuje se za firmver 2.7.13 i noviji | Isključeno |
| Oblačići poruka | Iscrtava poruke na ekranu čvora kao oblačiće. Prikazuje se za firmver 2.7.19 i noviji | Uključeno za ekran u boji od 200 piksela ili veći, inače Isključeno |
| Vrsta OLED-a | Zamenjuje automatsko prepoznavanje OLED-a: **Automatski prepoznaj**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ili **SH1107 okrenut** | Automatski prepoznaj |
| Ekran uključen za | Koliko dugo ekran ostaje upaljen posle pritiska na taster ili primljene poruke: od 15 sekundi do 1 sat, ili **Uvek uključen** | 10 minuta |
| Probudi ekran dodirom ili pokretom | Upali ekran kad se čvor dotakne ili pomeri. Potreban je akcelerometar | Isključeno |

## Konfiguracija položaja

Na **Podešavanja → Konfiguracija uređaja → Položaj**. Ova podešavanja određuju odakle čvor uzima svoj položaj i kako često se deli.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Interval emitovanja | Najduže vreme u kojem čvor ne emituje svoj položaj: **Nije postavljeno**, ili od 1 minuta do 72 sata | 1 sat |
| Fiksni položaj | Emituje ručno unesene **Geografsku širinu**, **Geografsku dužinu** i **Nadmorsku visinu** umesto živog GPS očitavanja. **Postavi iz položaja ovog uređaja** ih popunjava sa telefona ili pregledača na kojem radi aplikacija. Na Android-u, kada aplikacija nema pristup preciznoj lokaciji, prvo ga zatraži, a vi birate preciznu ili približnu. Dugme za postavljanje fiksne pozicije iz vaše lokacije sada radi i na računaru. | Isključeno |
| GPS GPIO za uključivanje / GPS GPIO za prijem / GPS GPIO za slanje | Napredno: pinovi na koje je povezan dodatni GPS modul. Sakriveno na pločama čiji je proizvođač povezao GPS, osim ako pin već ima vrednost | 0 |
| GPS režim | **Uključen**, **Isključen** ili **Nije prisutan**. Sakriveno dok je **Fiksni položaj** uključen | Zavisi od hardvera |
| Najmanja udaljenost | U metrima. Uz uključeno **Pametni položaj**, koliko morate da se pomerite pre nego što se emitovanje uzme u obzir | 100 m |
| Najmanji interval | Uz uključeno **Pametni položaj**, najkraći razmak između emitovanja kada je udaljenost dostignuta | 5 minuta |
| Oznake položaja | Grupa polja za štikliranje koja bira koje podatke putuju uz položaj, kao što su visina, njena referenca i preciznost, vidljivi sateliti i vreme | **Visina**, **Visina je srednji nivo mora**, **Brzina vozila**, **Smer vozila**, **DOP**, **Broj satelita** |
| Pametni položaj | Emituje prema kretanju, a ne isključivo prema satu | Uključeno |
| Interval ažuriranja | Koliko često čvor traži GPS očitavanje. Sakriveno dok je **Fiksni položaj** uključen | 2 minuta |

## Konfiguracija napajanja

Na **Podešavanja → Konfiguracija uređaja → Napajanje**. Ova podešavanja menjaju trajanje baterije i dostupnost.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Ručno prepisivanje ADC množioca | Uključuje ručnu korekciju očitavanja napona baterije | Isključeno |
| ADC prepisivanje | Sam faktor korekcije, prikazan samo dok je prepisivanje uključeno | — |
| I2C adresa INA_2XX baterije | Adresa spoljnog senzora napajanja iz serije INA, ako je ugrađen | 0 |
| Najmanje vreme buđenja | Najkraće vreme u kojem čvor ostaje budan kad se probudi | 10 sekundi |
| Štednja energije | Spava što je više moguće. Kod uloga Tracker i Sensor ovo uključuje i LoRa radio. Nije za čvor koji koristite sa aplikacijom ili za čvor bez korisničkog tastera | Isključeno |
| Isključivanje pri nestanku napajanja | Koliko nakon uklanjanja spoljnog napajanja čvor se isključuje. **Nije postavljeno** ga onemogućava, a vrednosti ispod 30 sekundi se podižu na 30 | Nije postavljeno |
| Trajanje dubokog spavanja | Koliko traje najdublje stanje spavanja | — |
| Trajanje čekanja na Bluetooth | Koliko se čeka da se telefon poveže pre spavanja | 1 minut |

## Konfiguracija mreže

Na **Podešavanja → Konfiguracija uređaja → Mreža**, na čvorovima sa Wi-Fi-jem ili Ethernet-om. Kada je čvor
na mreži, kartica **Trenutne veze:** pri vrhu prikazuje njegov **Wi-Fi IP:** ili **Ethernet IP:**.

> ⚠️ **Upozorenje:** Uključivanje **WiFi uključen** ili **Ethernet uključen** prekida Bluetooth vezu između vašeg telefona i čvora. Posle toga se ponovo povežite preko mreže sa ekrana [Veze](connections), ili ponovo isključite Wi-Fi sa samog ekrana čvora ili preko USB-a. Čuvanje ovog ekrana takođe uvek ponovo pokreće čvor.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Režim adrese | **DHCP**, ili **Statički** sa četiri polja adrese koja slede | DHCP |
| Ethernet uključen | Koristi žičanu vezu. Prikazuje se samo na hardveru koji ima Ethernet | Isključeno |
| IP / Mrežni prolaz / Podmreža / DNS | Statička adresa, prikazana samo kada je **Režim adrese** **Statički** | — |
| NTP server | Server za sinhronizaciju vremena | `meshtastic.pool.ntp.org` |
| Lozinka | Mrežna lozinka. Pojavljuje se tek kad je **WiFi uključen** uključeno | — |
| Rsyslog server | Server za daljinsko beleženje | — |
| SSID | Naziv mreže na koju se povezuje. Pojavljuje se tek kad je **WiFi uključen** uključeno. **Izaberite Wi-Fi mrežu sa liste** prikazuje 2,4 GHz mreže oko telefona ili računara (trenutna mreža je na vrhu, katanac označava mreže sa lozinkom). Nakon što izaberete mrežu sa lozinkom, poseban prozor traži lozinku, a posle **Poveži** uređaj odmah dobija mrežu i lozinku i pridružuje se (kao **Pošalji**); mreža bez lozinke povezuje se odmah. Aplikacija nikad ne čita sačuvane lozinke telefona. **Skeniraj Wi-Fi QR kod** popunjava njega i **Lozinka** iz standardnog Wi-Fi QR koda; na Android-u, držanje telefona uz Wi-Fi NFC oznaku dok je ovaj ekran otvoren popunjava ih na isti način, a aplikacija nudi da otvori sistemska podešavanja ako je NFC isključen | — |
| UDP emitovanje | Deli saobraćaj mreže sa drugim čvorovima preko lokalne mreže | Isključeno |
| WiFi uključen | Povezuje čvor na Wi-Fi | Isključeno |

![Konfiguracija mreže sa unetom statičkom IPv4 adresom](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth konfiguracija

Na **Podešavanja → Konfiguracija uređaja → Bluetooth**, na čvorovima sa Bluetooth-om.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Bluetooth uključen | Uključuje ili isključuje Bluetooth čvora | Uključeno, osim na nekim čvorovima sa ekranom u boji |
| Fiksni PIN | PIN kod za uparivanje, koristi se sa **Fiksni PIN**. Mora imati šest cifara od 100000 do 999999, pa vođeća nula nije dozvoljena. Polje postaje crveno, a **Sačuvaj** ostaje onemogućeno kad uredite PIN u nevažeći, ili kad je **Režim uparivanja** **Fiksni PIN** a PIN je nevažeći | 123456 |
| Režim uparivanja | **Nasumični PIN**, **Fiksni PIN** ili **Bez PIN-a (samo poveži)** | **Nasumični PIN** na čvorovima sa ekranom, **Fiksni PIN** na čvorovima bez njega |

## Konfiguracija bezbednosti

Na **Podešavanja → Bezbednost**. Ekran je podeljen u kartice: **Verodostojnost paketa**, **Ključ za direktne poruke** (par ključeva vašeg čvora), **Administrativni ključevi**, **Dnevnici** i **Administracija**.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Administrativni ključ | Javni ključevi kojima je dozvoljeno da daljinski administriraju ovaj čvor, do tri | Nema |
| Rezervni ključevi | Čuva šifrovanu rezervnu kopiju ključeva čvora na ovom telefonu. Samo za vaš sopstveni čvor, i ne u aplikaciji za računar | — |
| Dnevnici uređaja | Ispis živog dnevnika uživo preko serijske veze, a preko Bluetooth-a prikaz i izvoz dnevnika čvorova sa skrivenim položajima | Isključeno |
| Obriši rezervnu kopiju ključeva | Uklanja sačuvanu rezervnu kopiju ključeva sa ovog telefona | — |
| Upravljani uređaj | Zaključava celu listu Konfiguracija, ne samo kanale — svako podešavanje na čvoru postaje samo za čitanje i samo administrator može nešto da promeni. Može se izabrati tek kada **Administrativni ključ** ima ključ od 32 bajta, a čuvanje bez ijednog administrativnog ključa od 32 bajta ga isključuje. Aplikacija proverava samo dužinu, pa pre nego što ovo uključite proverite da uređaj administratora ima odgovarajući privatni ključ. Ako se izgube svi administrativni ključevi, jedini oporavak je brisanje čvora preko [Web Flasher](https://flasher.meshtastic.org) | Isključeno |
| Privatni ključ | Privatni ključ vašeg čvora (čuvajte ga bezbedno). Prikazuje se precrtano kada gledate drugi čvor preko daljinske administracije — firmver ga ne šalje | Generiše čvor |
| Nivo zaštite | Kako se tretiraju nepotpisani paketi: **Strogo — Zahtevaj potvrdu**, **Uravnoteženo — Prednost potvrđenim**, ili **Kompatibilno — Prihvati nepotpisane**. Potreban je firmver koji podržava potpisivanje paketa; **Strogo** traži potvrdu | Kompatibilno |
| Javni ključ | Javni ključ vašeg čvora (samo za čitanje) | Izveden iz privatnog ključa |
| Obnovi privatni ključ | Izdaje novi par ključeva za ovaj čvor, uz potvrdu. Svaki sagovornik koji je znao stari ključ mora naučiti novi | — |
| Vrati ključeve | Vraća rezervne ključeve na čvor (dostupno kad rezervna kopija postoji) | — |
| Serijska konzola | Serijska konzola preko Stream API-ja | Uključeno |

### Režim zaključavanja

Zaključavanje šifruje memoriju uređaja i traži lozinku-frazu za svaku vezu. Potreban je firmver koji to podržava; red se inače ne pojavljuje.

> ⚠️ **Upozorenje:** Nema oporavka lozinke-fraze. Ako je izgubite, da biste je vratili mora se obrisati uređaj, a to uništava njegove ključeve, kanale i podešavanja.

Uključivanje traži da postavite i potvrdite lozinku-frazu i da potvrdite da **zaključava port za otklanjanje grešaka (SWD) na hardveru gde zaključavanje stupa na snagu**. Taj deo se iz aplikacije ne može poništiti. Kasnije isključivanje zaključavanja dešifruje memoriju i ponovo pokreće uređaj, ali port ostaje zaključan. Ponovno otvaranje zahteva potpuno brisanje čipa sa sondom za otklanjanje grešaka, što uništava sve na uređaju.

Uz lozinku-frazu podešavate ograničenja koja automatski okončavaju sesiju:

| Polje | Šta radi |
|---|---|
| Preostalih pokretanja | Koliko pokretanja uređaja otključano stanje preživljava. Počinje od 50 |
| Sati do isteka | Ukupno trajanje otključanog stanja po kalendaru |
| Ograničenje sesije (minuta) | Ograničenje trajanja rada po pokretanju na otključanom stanju. 0, podrazumevano, znači bez ograničenja |

Kada je aktivno, red glasi *Aktivno — memorija šifrovana, ova veza potvrđena* kad je otključano, ili *Aktivno — unesite lozinku-frazu da biste otključali ovu vezu* kad nije. **Zaključaj odmah** odmah okončava trenutnu sesiju. Ponovljene pogrešne lozinke-fraze ograničene su na učestalost sa usporavanjem pre nego što možete ponovo da pokušate.

## Povezane teme

- [Podešavanja — Moduli i administracija](settings-module-admin) — opcioni moduli funkcija i administracija uređaja
- [Merač signala](signal-meter) — kako predseti modema utiču na pragove kvaliteta signala
- [LoRa konfiguracija](https://meshtastic.org/docs/configuration/radio/lora) — detaljan priručnik za LoRa podešavanja na meshtastic.org
- [Početna konfiguracija](https://meshtastic.org/docs/getting-started/initial-config) — vodič za podešavanje regiona na meshtastic.org
