---
title: Postavke — Uređaj i korisnik
parent: Korisnički priručnik
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Postavke — Uređaj i korisnik

Konfigurirajte korisnički identitet svog čvora, regiju i LoRa parametre, ponašanje položaja i napajanja, mrežnu i Bluetooth povezivost te sigurnosne postavke.

## Kako rade ovi zasloni

Sve je ovdje na zaslonu **Postavke**. **Korisnik**, **LoRa**, **Kanali** i **Sigurnost** navedeni su ondje izravno, pod **Konfiguracija**. **Uređaj**, **Položaj**, **Napajanje**, **Mreža**, **Zaslon** i **Bluetooth** su jednu razinu niže, pod **Postavke → Konfiguracija uređaja**. **Mreža** se pojavljuje samo na čvorovima s Wi-Fijem ili Ethernetom, a **Bluetooth** samo na čvorovima s Bluetoothom.

Polje **Pretraži postavke** na vrhu zaslona **Postavke** pronalazi postavku prema njezinom nazivu, opisu ili srodnom pojmu, kao što je *ttl* za **Ograničenje skokova**. Odabir rezultata otvara zaslon koji sadrži postavku, pomiče se do nje i na trenutak je istakne. Dok administrirate udaljeni čvor, rezultati izostavljaju postavke ove aplikacije na ovom telefonu.

Bez povezanog čvora zasloni se i dalje otvaraju i prikazuju postavke zadnje očitane sa Vašeg čvora, pod retkom *Povežite uređaj da promijenite ove postavke.* Upravljački elementi ostaju onemogućeni dok se čvor ne poveže.

Postavke koriste standardne upravljačke elemente — padajuće izbornike, prekidače i klizače:

| Upravljački element | Snimka zaslona |
|---------|------------|
| Padajući izbornik | ![Postavka s padajućim izbornikom, proširenim da prikaže popis opcija](../../assets/screenshots/settings_dropdown.png) |
| Prekidač | ![Postavka s prekidačem u položaju uključeno](../../assets/screenshots/settings_switch.png) |
| Klizač | ![Postavka s klizačem i prikazanom trenutačnom brojčanom vrijednosti](../../assets/screenshots/settings_slider.png) |

## Korisničke postavke

### Korisnički profil

Na **Postavke → Korisnik**. Zaslon također prikazuje samo za čitanje **ID čvora** i **Model hardvera**.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Licencirani amaterski radio (Ham) | Uključite ako imate licencu za amaterski radio. Uključivanje se potvrđuje u dijaloškom okviru, jer licencirani način uklanja ključeve šifriranja kanala i sve promet šalje kao običan tekst. Na firmwareu koji potpisuje pakete sažetak dodatno kaže da potpisani NodeInfo povezuje Vaš pozivni znak s ključem čvora, ali ne dokazuje da imate licencu, te da potpisivanje otkriva promjene, ali ne čini promet privatnim niti sprječava ponavljanje. Na Vašem čvoru tada **Dugi naziv** preimenuje u **Pozivni znak** (do 7 znakova) i dodaje zasebni, izborni **Dugi naziv** koji se dodaje uz pozivni znak. Pri udaljenoj administraciji polje ostaje **Dugi naziv** | Isključeno |
| Dugi naziv | Naziv koji Vaš čvor emitira. Do 24 bajta na firmwareu 2.8 ili novijem, a 39 na starijem firmwareu. Za preimenovanje drugog čvora samo na ovom uređaju pogledajte [Prikazni nazivi](nodes#prikazni-nazivi) | Postavlja firmware |
| Kratki naziv | Do četiri znaka | Postavlja firmware |
| Poruka statusa | Kratki, javni slobodni tekst statusa koji drugi čvorovi prikazuju uz Vaš čvor, do 80 bajtova, briše se s **✕** u polju. Čvor je emitira mreži kad je promijenite i opet svakih 12 sati. Treba firmware 2.7.20 ili noviji, inače se ne prikazuje | Prazno |
| Nije moguće slati poruke | Označava čvor kao nenadzirani ili infrastrukturni, onaj kojem nitko ne bi trebao pokušavati slati poruke. Ova aplikacija ga prikazuje ikonom na popisu čvorova. Za promjenu treba firmware 2.6.9 ili noviji | Isključeno |

### Primjena promjena

Podnožje se pojavi čim nešto promijenite. **Odbaci** odbacuje promjenu, a drugo dugme je upisuje u čvor: glasi **Spremi i ponovno pokreni** na zaslonima koje firmware primjenjuje ponovnim pokretanjem — Položaj, Mreža, Bluetooth, Sigurnost i većina zaslona modula — a **Spremi** na svim ostalim.

Poruka statusa sprema se istim gumbom **Spremi**, ali nikad ne pokreće čvor ponovno — i, kao i ostatak ovog zaslona, može se uređivati na udaljenom čvoru kojim administrirate. Za Vaš vlastiti čvor postoji prečac dok je povezan: dodirnite i držite čvor na [popisu čvorova](nodes.md) i odaberite **Ažuriraj status**. Stariji firmware i nepovezani čvor nemaju prečac — samo je polje i dalje put do cilja.

## Konfiguracija uređaja

Na **Postavke → Konfiguracija uređaja → Uređaj**. Ove postavke određuju ulogu čvora u mreži i njegovo lokalno ponašanje hardvera.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Button GPIO / Buzzer GPIO | Napredno: na koje su pinove spojeni korisnički gumb i PWM zujalica | 0 (zadano za ploču) |
| Uloga uređaja | Ponašanje čvora: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** ili **Lost and Found**. Opis odabrane uloge pojavljuje se ispod polja. Odabir **Router** ili **Router Late** otvara dijaloški okvir u kojem potvrđujete da ste pročitali upute o ulozi uređaja prije nego što se omogući **Prihvaćam** | Client |
| Isključi LED otkucaj | Upravlja treperećom LED statusa. Unatoč nazivu, prekidač je uključen dok LED treperi | Uključeno (LED treperi) |
| Dvostruki dodir kao gumb | Dvostruki dodir na podržanom akcelerometru tretira kao pritisak gumba | Isključeno |
| Interval emitiranja podataka o čvoru | Koliko često čvor ponovno objavljuje sebe. Padajući izbornik fiksnih intervala: **Nepostavljeno**, zatim 3 do 72 sata | 3 sata |
| Način ponovnog emitiranja | Koje pakete čvor prosljeđuje: **All**, **All Skip Decoding**, **Local Only**, **Known Only**, **None** ili **Core Portnums Only**. Opis odabranog načina pojavljuje se ispod polja. **None** nije dopušten uz uloge Router | All |
| Vremenska zona | Tekst vremenske zone u POSIX formatu za datume na zaslonu čvora i u njegovu dnevniku. **Koristi vremensku zonu ovog uređaja** ga popunjava iz telefona ili računala na kojem radi aplikacija, a **✕** ga briše | Prazno |
| Trostruki klik kao ad hoc ping | Pošalji položaj na primarni kanal kad se korisnički gumb pritisne tri puta | Uključeno |

## LoRa konfiguracija

Na **Postavke → LoRa**. Ove postavke određuju gdje i kako čvor odašilje. Regija, preset i ručne modemske postavke nalaze se na kartici **Opcije**. Ostale su na **Napredno**.

> ⚠️ **Važno:** Rad bez ispravne regije može kršiti lokalne propise o radiju. Pojedinosti potražite u [vodiču za konfiguraciju regije](https://meshtastic.org/docs/getting-started/initial-config) na meshtastic.org.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Širina pojasa (kHz) | Samo ručni način: širina pojasa kanala u kHz, upisuje se izravno. Za regiju 2,4 GHz aplikacija umjesto toga nudi popis širina pojasa koje Vaš čvor podržava, s naslovom **Zadano (812,5 kHz)**. Spremljena vrijednost koja nije na tom popisu prikazuje se kao *Nepodržano* i blokira spremanje dok ne odaberete podržanu | Iz preseta |
| Stopa kodiranja | Samo ručni način: 5 do 8, nazivnik omjera 4/n. Veća redundancija troši vrijeme u zraku | Iz preseta |
| Nadjačavanje stope kodiranja | Samo način preseta, firmware 2.7.18 ili noviji: povisuje stopu kodiranja preseta radi bolje zaštite od grešaka, uz zadržavanje njegove širine pojasa i faktora raspršenja. Nude se samo stope veće od presetove, a preset već na 4/8 nema nijednu. Čvorovi na istom presetu i dalje čuju jedni druge, ali svaki paket duže traje u zraku i troši više ciklusa rada. Prelazak na preset koji već zadovoljava nadjačavanje vraća ga na zadano za preset | Zadano za preset |
| Nadjačavanje frekvencije | Izravno nadjačava izračunatu radnu frekvenciju, u MHz. Ne pomiče izračunatu vrijednost. Dok je 0, polje prikazuje izračunatu frekvenciju uz **Automatski** | 0 (koristi izračunatu) |
| Frekvencijski slot | Koji slot unutar pojasa regije koristiti. Na 0 regija odabire slot, obično prema nazivu primarnog kanala, a polje prikazuje taj slot uz **Automatski** | 0 (automatski) |
| Ograničenje skokova | Koliko puta se poruka smije ponoviti prije nego se prestane prosljeđivati, 0 do 7 | 3 |
| Ignoriraj MQTT | Odbaci pakete koji su stigli preko MQTT-a, a ne zrakom. Firmware ovo uključuje umjesto Vas kad postavite regiju s ograničenjem ciklusa rada — pojase u EU, Tajland i Ukrajinu 433 | Isključeno, dok ne postavite regiju s ograničenjem ciklusa rada |
| U redu za MQTT | Dopusti da se Vaši paketi prosljeđuju na MQTT preko pristupnika | Isključeno |
| Nadjačaj ciklus rada | Zaobilazi ograničenje ciklusa rada regije. U većini regija nezakonito; uključite ga samo tamo gdje Vaša licenca to dopušta | Isključeno |
| Ventilator PA isključen | Isključuje ventilator pojačala snage. Prikazuje se samo na hardveru koji ga ima | Isključeno |
| Presetovi | Kompromis između brzine i dometa, navedeni punim nazivom kao **Long Range - Fast**. Pogledajte [Modemski presetovi](#modemski-presetovi) | Long Fast. Kad se čvor s firmwareom 2.8 ili novijim prvi put postavi na regiju Sjedinjene Države, aplikacija odabire Long Turbo |
| Regija | Regulatorna regija za frekvencijske pojaseve. Morate je postaviti prije odašiljanja. Na firmwareu 2.8 ili novijem prva postavljena regija također stvara identitetski ključ čvora i daje mu novi broj čvora | Nepostavljeno (morate konfigurirati) |
| Pojačanje prijema (RX Boosted Gain) | Dodatno pojačanje prijema na SX126x radijima; troši malo struje | Uključeno |
| Faktor raspršenja | Samo ručni način: 5 do 12. Veća vrijednost seže dalje, ali sporije. Na SX127x (RF95) radijima firmware ne prihvaća 5 ili 6 i umjesto toga koristi 11 | Iz preseta |
| Odašiljanje omogućeno | Isključivanjem čvor postaje samo prijemnik | Uključeno |
| Snaga odašiljanja | U dBm. 0 koristi najveću snagu dopuštenu u regiji, što odgovara većini čvorova | 0 (najveća za regiju) |
| Prozirni način | Čvor postaje sirovi LoRa modem za drugi program, kao što je meshtasticd. Aplikacija traži potvrdu prije uključivanja, jer poruke, položaji, ažuriranja čvorova i udaljena administracija prestaju raditi iz aplikacije dok je uključeno. Može se mijenjati samo na čvoru s kojim ste povezani; udaljeni čvor koji ga ima uključenog prikazuje se samo za čitanje, jer udaljena administracija ne dopire do čvora u prozirnom načinu. Firmware koji ga ne podržava ignorira postavku, a spremanje to kaže. Pogledajte [Prozirni način](connections#transparentni-način) | Isključeno |
| Koristi preset | Isključite da biste **Faktor raspršenja**, **Stopu kodiranja** i **Širinu pojasa** postavili ručno umjesto da ih uzmete iz modemskog preseta | Uključeno |

Popis presetova također se filtrira prema onome što regija zakonski dopušta, pa se preset dopušten u jednoj regiji ne pojavljuje u drugoj. Promjena regije zato može učiniti Vaš trenutačni preset nedopuštenim — aplikacija ga popravlja sama i prebacuje na zadani preset regije, umjesto da ostavi neupotrebljivu postavku. Popis regija sam je filtriran prema onome što Vaš firmware podržava, pa se regije dodane u 2.8 pojavljuju samo na 2.8 ili novijem, uz onu regiju koju čvor već ima postavljenu.

Neke regije su dodjele za amaterski radio čiji presetovi smiju koristiti samo licencirani operateri. Na firmwareu 2.8 ili novijem aplikacija zna koje su to regije i sivi cijeli popis **Presetovi** dok se za čvor koji konfigurirate ne uključi **Licencirani amaterski radio (Ham)**; tekst ispod polja to kaže dok je sivo.

### Modemski presetovi

Presetovi Lite, Narrow, Medium Turbo i Tiny zahtijevaju firmware 2.8 ili noviji — aplikacija ih skriva na starijim čvorovima.

Ova tablica koristi kratke nazive. Padajući izbornik **Presetovi** ispisuje svaki puni naziv, kao **Long Range - Fast**, **Short Range - Turbo** i **Lite - Slow**.

Vrijednosti **SNR ograničenja** namjerno su negativne. LoRa može dekodirati signale *ispod* razine šuma, pa negativnije ograničenje znači da preset podnosi slabiji, bučniji signal (veći domet). Za potpuno objašnjenje pogledajte [Kako radi mjerač signala](signal-meter).

| Preset | Domet | Brzina | SNR ograničenje | Najbolje za |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Gusti urbani prostor uz vidljivost; aplikacije s puno podataka |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Urbana naselja; zgrade u nekoliko blokova |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Prigradski kratki domet; umjerena gustoća zgrada |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Prigradska područja; umjerena gustoća zgrada |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Prigradsko/ruralno; umjeren domet uz sporiju brzinu |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Sličan domet kao Long Fast, ali s širinom pojasa 500 kHz; brži protok |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Opća upotreba (zadano)** — uravnotežen domet i brzina |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Ruralno s određenim terenom; povremena upotreba |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU 866 MHz SRD pojas (širina 125 kHz); usporediv s Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU 866 MHz SRD pojas (širina 125 kHz); usporediv s Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU 868 MHz pojas (širina 62,5 kHz); izbjegava smetnje drugim uređajima |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU 868 MHz pojas (širina 62,5 kHz); usporediv s Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Kao Medium Fast, ali s širinom pojasa 500 kHz; nije dopušten u svim regijama. Treba firmware 2.8 ili noviji |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amaterski pojasevi koji ograničavaju zauzetu širinu pojasa; ovi presetovi koriste 15,6 kHz. Treba firmware 2.8 ili noviji, čip SX126x ili SX127x i TCXO od ±5 ppm ili bolji |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Ista ograničenja pojasa kao Tiny Fast, veći domet. Isti zahtjevi za firmware, čvor i TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Zastarjelo. Još se može odabrati, ali može biti uklonjen u budućem izdanju firmwarea |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Zastarjelo. Firmware 2.6.5 i noviji ga više ne podržava |

#### Odabir modemskog preseta

Modemski preset određuje osnovni kompromis između **dometa** i **brzine prijenosa**:

- **Sporiji presetovi** koriste više raspršenja, pa se signali dekodiraju pri slabijim razinama signala (niže SNR ograničenje). To znači veći domet, ali manje bajtova u sekundi.
- **Brži presetovi** stavljaju više podataka u jedan prijenos, ali za dekodiranje trebaju jači signal.

**Praktične upute:**

- **Urbana mreža (mnogo čvorova, kratke udaljenosti):** Koristite **Long Fast** (zadano) ili **Short Fast**. Veća brzina znači manje zagušenja u zraku kad mnogo čvorova dijeli kanal.
- **Ruralna/rijetka mreža (malo čvorova, velike udaljenosti):** Koristite **Long Moderate**. Kad su čvorovi daleko, domet je važniji od brzine.
- **Usklađenost s EU propisima za 866/868 MHz:** Koristite **Lite Fast**, **Lite Slow**, **Narrow Fast** ili **Narrow Slow** — optimizirani su za EU SRD/868 MHz pojaseve s užim širinama.
- **Fiksne infrastrukturne veze:** Koristite **Short Turbo** ili **Long Turbo** za namjenske veze točka-do-točke s dobrim antenama i vidljivošću.
- **Mješovita okruženja:** Ostanite na **Long Fast** — to je zadani izbor zajednice i osigurava kompatibilnost s drugima u Vašem području.

Svi čvorovi na istom kanalu moraju koristiti isti modemski preset. Čvorovi s neusklađenim presetovima ne mogu komunicirati, čak i kad dijele istu frekvenciju i ključ šifriranja.

Procjene dometa u tablici [Modemski presetovi](#modemski-presetovi) pretpostavljaju ravan teren i skromne antene. Prednost visine (brdo, krov) znatno povećava stvarni domet. Dobro postavljen Router s Long Fast često može nadmašiti čvor na razini tla s Long Slow.

## Konfiguracija zaslona

Na **Postavke → Konfiguracija uređaja → Zaslon**. Ove postavke upravljaju **zaslonom samog čvora**, a ne zaslonom aplikacije.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| 12-satni sat | Prikaži sat čvora kao 12-satni, a ne 24-satni | Isključeno |
| Uvijek pokaži sjever | Prikazuje se samo za čvor s firmwareom starijim od 2.7.1 ili dok je postavka još uključena. Firmware 2.7.1 i noviji je ignorira: stil kompasa bira se na čvoru, u izborniku **Kompas** | Isključeno |
| Podebljani naslov | Ispiši tekst naslova na zaslonu podebljano | Isključeno |
| Interval karusela | Koliko često čvor sam prelazi na sljedeći zaslon: **Nepostavljeno** (nikad) ili 15 sekundi do 15 minuta | Nepostavljeno |
| Orijentacija kompasa | Pomak rotacije za ružu kompasa: **0°**, **90°**, **180°** ili **270°**, svaki s varijantom **Obrnuto** | 0° |
| Način zaslona | Raspored zaslona: **Zadani raspored za zaslon 128x64**, **Optimizirano za dvobojne zaslone**, **Obrnuta gornja traka za dvobojne zaslone** ili **TFT zasloni u punim bojama** | Zadano, ili boja na čvorovima s farbanim zaslonom |
| Jedinice zaslona | **Metričke** ili **Imperijalne** na zaslonu čvora | Metričke |
| Okreni zaslon | Okreni zaslon za obrnutu ugradnju | Isključeno |
| Dugi nazivi čvorova | Prikaži pune nazive čvorova na zaslonu čvora umjesto kratkih. Prikazuje se za firmware 2.7.13 i novije | Isključeno |
| Oblački poruka | Crtaj poruke na zaslonu čvora kao oblačiće. Prikazuje se za firmware 2.7.19 i novije | Uključeno za farbani zaslon od 200 piksela ili većeg, inače Isključeno |
| Vrsta OLED-a | Nadjačava automatsko otkrivanje OLED-a: **Automatski otkrij**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ili **SH1107 zakrenut** | Automatski otkrij |
| Zaslon uključen za | Koliko dugo zaslon ostaje upaljen nakon pritiska gumba ili primljene poruke: 15 sekundi do 1 sat, ili **Uvijek uključeno** | 10 minuta |
| Probudi zaslon dodirom ili pokretom | Upali zaslon kad se čvor dodirne ili pomakne. Treba akcelerometar | Isključeno |

## Konfiguracija položaja

Na **Postavke → Konfiguracija uređaja → Položaj**. Ove postavke određuju odakle čvor dobiva položaj i koliko često se dijeli.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Interval emitiranja | Najduže vrijeme bez emitiranja položaja čvora: **Nepostavljeno** ili 1 minuta do 72 sata | 1 sat |
| Fiksni položaj | Emitiraj ručno upisanu **geografsku širinu**, **geografsku dužinu** i **nadmorsku visinu** umjesto uživo GPS očitanja. **Postavi prema lokaciji ovog uređaja** ih popunjava iz telefona ili preglednika na kojem radi aplikacija. Na Androidu, kad aplikacija nema pristup preciznoj lokaciji, prvo ga zatraži, a vi birate preciznu ili približnu. Gumb za postavljanje fiksnog položaja iz vaše lokacije sada radi i na računalu. | Isključeno |
| GPS Enable GPIO / GPS Receive GPIO / GPS Transmit GPIO | Napredno: pinovi na koje je spojen dodatni GPS modul. Skriveno na pločama čiji je proizvođač ugradio GPS, osim ako pin već ima vrijednost | 0 |
| GPS način | **Uključen**, **Isključen** ili **Nije prisutan**. Skriveno dok je uključen **Fiksni položaj** | Ovisi o hardveru |
| Minimalna udaljenost | U metrima. Uz uključen **Pametni položaj**, koliko se morate pomaknuti prije nego se emitiranje razmatra | 100 m |
| Minimalni interval | Uz uključen **Pametni položaj**, najkraći razmak između emitiranja kad je udaljenost zadovoljena | 5 minuta |
| Oznake položaja | Skupina potvrdnih okvira koji biraju koja se polja šalju uz položaj, kao što su nadmorska visina, njezina referenca i preciznost, vidljivi sateliti i vremenska oznaka | **Nadmorska visina**, **Nadmorska visina je srednja razina mora**, **Brzina vozila**, **Smjer vozila**, **DOP**, **Broj satelita** |
| Pametni položaj | Emitiranje prema kretanju, a ne samo prema satu | Uključeno |
| Interval ažuriranja | Koliko često čvor traži GPS očitanje. Skriveno dok je uključen **Fiksni položaj** | 2 minute |

## Konfiguracija napajanja

Na **Postavke → Konfiguracija uređaja → Napajanje**. Ove postavke mijenjaju trajanje baterije i dostupnost.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Nadjačavanje ADC množitelja | Uključite ručnu korekciju očitanja napona baterije | Isključeno |
| ADC nadjačavanje | Sam faktor korekcije, prikazan samo dok je nadjačavanje uključeno | — |
| Adresa Battery INA_2XX I2C | Adresa vanjskog senzora snage serije INA, ako je ugrađen | 0 |
| Najkraće vrijeme buđenja | Najkraće vrijeme koliko čvor ostaje budan nakon buđenja | 10 sekundi |
| Štednja energije | Spavaj što je više moguće. Na ulogama Tracker i Sensor to uključuje i LoRa modul. Nije za čvor koji koristite s aplikacijom ili za čvor bez korisničkog gumba | Isključeno |
| Isključi pri nestanku napajanja | Koliko dugo nakon uklanjanja vanjskog napajanja čvor se isključuje. **Nepostavljeno** to isključuje, a vrijednosti ispod 30 sekundi podižu se na 30 | Nepostavljeno |
| Trajanje super dubokog sna | Koliko traje najdublje stanje spavanja | — |
| Čekaj Bluetooth | Koliko čekati da se telefon poveže prije spavanja | 1 minuta |

## Konfiguracija mreže

Na **Postavke → Konfiguracija uređaja → Mreža**, na čvorovima s Wi-Fijem ili Ethernetom. Kad je čvor na mreži, kartica **Trenutačne veze:** na vrhu prikazuje njegov **Wi-Fi IP:** ili **Ethernet IP:**.

> ⚠️ **Upozorenje:** Uključivanje **WiFi omogućen** ili **Ethernet omogućen** prekida Bluetooth vezu između Vašeg telefona i čvora. Nakon toga se ponovno povežite preko mreže na zaslonu [Veze](connections), ili ponovno isključite Wi-Fi s vlastitog zaslona čvora ili preko USB-a. Spremanje ovog zaslona uvijek također ponovno pokreće čvor.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Način adrese | **DHCP** ili **Statički** s četiri polja adrese koja slijede | DHCP |
| Ethernet omogućen | Koristi žičanu vezu. Prikazuje se samo na hardveru koji ima Ethernet | Isključeno |
| IP / Gateway / Subnet / DNS | Statička adresa, prikazana samo kad je **Način adrese** **Statički** | — |
| NTP poslužitelj | Poslužitelj za sinkronizaciju vremena | `meshtastic.pool.ntp.org` |
| Lozinka | Lozinka mreže. Pojavljuje se tek kad je uključeno **WiFi omogućen** | — |
| Rsyslog poslužitelj | Poslužitelj za udaljeno bilježenje | — |
| SSID | Naziv mreže na koju se povezuje. Pojavljuje se tek kad je uključeno **WiFi omogućen**. **Odaberi Wi-Fi mrežu s popisa** prikazuje 2,4 GHz mreže oko telefona ili računala (trenutačna mreža je na vrhu, a lokot označava mreže s lozinkom). Nakon što odaberete mrežu s lozinkom, zaseban prozor je traži, a nakon **Poveži** uređaj odmah dobiva mrežu i lozinku te se pridružuje (kao **Pošalji**); mreža bez lozinke povezuje se odmah. Aplikacija nikad ne čita spremljene lozinke telefona. **Skeniraj Wi-Fi QR kod** popunjava je i **Lozinku** iz standardnog Wi-Fi QR koda; na Androidu, dok je ovaj zaslon otvoren, telefon prislonjen uz Wi-Fi NFC oznaku popunjava ih na isti način, a aplikacija ponudi otvaranje postavki sustava ako je NFC isključen | — |
| UDP emitiranje | Dijeli promet mreže s drugim čvorovima preko lokalne mreže | Isključeno |
| WiFi omogućen | Povezuje čvor na Wi-Fi | Isključeno |

![Konfiguracija mreže s unesenom statičkom IPv4 adresom](../../assets/screenshots/settings_ipv4_field.png)

## Konfiguracija Bluetootha

Na **Postavke → Konfiguracija uređaja → Bluetooth**, na čvorovima s Bluetoothom.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Bluetooth omogućen | Uključuje ili isključuje Bluetooth čvora | Uključeno, osim na nekim čvorovima s farbanim zaslonom |
| Fiksni PIN | PIN kod za uparivanje, koristi se uz **Fiksni PIN**. Mora imati šest znamenki od 100000 do 999999, pa vodeća nula nije dopuštena. Polje postaje crveno i **Spremi** ostaje onemogućen kad uredite PIN u nevažeći, ili kad je **Način uparivanja** **Fiksni PIN** a PIN je nevažeći | 123456 |
| Način uparivanja | **Slučajni PIN**, **Fiksni PIN** ili **Bez PIN-a (Just Works)** | **Slučajni PIN** na čvorovima sa zaslonom, **Fiksni PIN** na čvorovima bez njega |

## Konfiguracija sigurnosti

Na **Postavke → Sigurnost**. Zaslon je podijeljen u kartice: **Vjerodostojnost paketa**, **Ključ izravne poruke** (par ključeva Vašeg čvora), **Administratorski ključevi**, **Dnevnici** i **Administracija**.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Administratorski ključ | Javni ključevi kojima je dopušteno administrirati ovaj čvor na daljinu, do tri | Nema |
| Sigurnosne kopije ključeva | Spremi šifriranu sigurnosnu kopiju ključeva čvora na ovaj telefon. Samo za Vaš vlastiti čvor, i ne u aplikaciji za računalo | — |
| Dnevnici za otklanjanje grešaka | Ispis zapisa za otklanjanje grešaka uživo preko serijske veze, te pregled i izvoz dnevnika čvora s uklonjenim položajima preko Bluetootha | Isključeno |
| Obriši sigurnosnu kopiju ključeva | Uklanja spremljenu sigurnosnu kopiju ključeva s ovog telefona | — |
| Upravljani uređaj | Zaključava cijeli popis Konfiguracija, ne samo kanale — svaka postavka čvora postaje samo za čitanje i samo administrator može bilo što mijenjati. Može se odabrati tek kad **Administratorski ključ** ima 32-bajtni ključ, a spremanje bez ijednog 32-bajtnog administratorskog ključa ga isključuje. Aplikacija provjerava samo duljinu, pa prije uključivanja provjerite ima li administratorski uređaj odgovarajući privatni ključ. Ako se izgube svi administratorski ključevi, jedini oporavak je brisanje čvora pomoću [Web Flasher](https://flasher.meshtastic.org) | Isključeno |
| Privatni ključ | Privatni ključ Vašeg čvora (čuvajte ga sigurno). Prikazan zamaskiran kad gledate drugi čvor preko udaljene administracije — firmware ga ne šalje | Generira čvor |
| Razina zaštite | Kako se tretiraju nepotpisani paketi: **Strogo — Zahtijevaj autentikaciju**, **Uravnoteženo — Preferiraj autentificirane** ili **Kompatibilno — Prihvati nepotpisane**. Treba firmware koji podržava potpisivanje paketa; **Strogo** traži potvrdu | Kompatibilno |
| Javni ključ | Javni ključ Vašeg čvora (samo za čitanje) | Izveden iz privatnog ključa |
| Ponovo generiraj privatni ključ | Izdaje novi par ključeva za ovaj čvor, uz potvrdu. Svaki sugovornik koji je poznavao stari ključ mora saznati novi | — |
| Vrati ključeve | Upisuje sigurnosno kopirane ključeve natrag u čvor (dostupno kad postoji sigurnosna kopija) | — |
| Serijska konzola | Serijska konzola preko Stream API-ja | Uključeno |

### Način zaključavanja

Zaključavanje šifrira pohranu uređaja i za svaku vezu traži lozinku. Treba firmware koji to podržava; inače se redak ne pojavljuje.

> ⚠️ **Upozorenje:** Oporavak lozinke ne postoji. Ako je izgubite, jedini način da uređaj ponovno koristite je brisanje,
> a ono uništava njegove ključeve, kanale i postavke.

Uključivanje traži da postavite i potvrdite lozinku te da potvrdite da **zaključava debug (SWD) port na hardveru gdje zaključavanje stupa na snagu**. Taj dio se iz aplikacije ne može poništiti. Kasnije isključivanje zaključavanja dešifrira pohranu i ponovno pokreće uređaj, ali port ostaje zaključan. Ponovno otvaranje traži potpuno brisanje čipa pomoću debug sonde, što uništava sve na uređaju.

Uz lozinku postavljate ograničenja koja automatski završavaju sesiju:

| Polje | Što radi |
|---|---|
| Preostalo pokretanja | Koliko pokretanja uređaja otključeno stanje preživi. Počinje od 50 |
| Sati do isteka | Vrijeme trajanja otključenog stanja prema satu na zidu |
| Ograničenje sesije (minute) | Ograničenje vremena rada po pokretanju za otključeno stanje. 0, zadano, znači bez ograničenja |

Kad je aktivno, redak glasi *Aktivno — pohrana šifrirana, ova veza ovjerena* kad je otključeno, ili *Aktivno — unesite lozinku za otključavanje ove veze* kad nije. **Zaključaj sada** odmah završava trenutačnu sesiju. Ponovljene pogrešne lozinke ograničene su odgodom prije nego možete pokušati ponovno.

## Povezane teme

- [Postavke — Moduli i administracija](settings-module-admin) — izborni moduli funkcija i administracija uređaja
- [Mjerač signala](signal-meter) — kako modemski presetovi utječu na pragove kvalitete signala
- [LoRa konfiguracija](https://meshtastic.org/docs/configuration/radio/lora) — detaljna referenca LoRa postavki na meshtastic.org
- [Početna konfiguracija](https://meshtastic.org/docs/getting-started/initial-config) — vodič za postavljanje regije na meshtastic.org
