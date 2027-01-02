---
title: Ažuriranja firmvera
parent: Uputstvo za korisnika
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Ažuriranja firmvera

Držite svoj čvor mreže ažurnim najnovijim firmverom radi novih funkcija, popravki grešaka i poboljšanja bezbednosti.

## Provera ažuriranja

1. Otvorite **Podešavanja** za povezani čvor i, u odeljku **Napredno**, dodirnite **Ažuriranje firmvera**. Stavka se pojavljuje samo za čvorove koji podržavaju OTA.
2. Ekran se otvara sa karticom za vaš uređaj: njegova slika i naziv, firmver koji pokreće i kako se izabrano izdanje poredi: **Ažurirano**, **Verzija X je dostupna** ili **Verzija X je starija od ovog firmvera** kada bi njeno instaliranje vratilo uređaj na stariju verziju. **Napredno** na kartici pokazuje PlatformIO cilj i arhitekturu, za podršku.
3. Ispod kartice izaberite kanal izdanja. Beleške izabranog izdanja nalaze se ispod dugmeta **Ažuriraj**. Novija verzija je odmah na vrhu i podrazumevano izabrana, i za MT_SW_FIRMWARE, a nove pločice iz izdanja pojavljuju se na spisku bez ažuriranja aplikacije.

![Kartica uređaja sa dostupnim ažuriranjem](../../assets/screenshots/firmware_radio_card.png)

Aplikacija vas takođe obaveštava kada je povezani čvor iza najnovijeg stabilnog izdanja. Kartica **Poveži** prikazuje karticu **Dostupno je ažuriranje firmvera** sa imenom instalirane i stabilne verzije, a obaveštenje kaže isto jednom po čvoru i izdanju. Dugme glasi **Ažuriraj** kada aplikacija može da ažurira čvor preko aktuelne veze, i otvara ekran Ažuriranje firmvera sa izabranim stabilnim izdanjem. Glasi **Otvori MT_SW_APP Flasher** kada aplikacija to ne može.

## Načini ažuriranja

Ekran Ažuriranje firmvera bira način prema tome kako je čvor povezan. Dugme **Ažuriraj** ima ikonu tog načina: Bluetooth, Wi-Fi ili USB.

| Veza | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Mreža | — | Wi-Fi OTA | — |
| USB | USB File Transfer | — | USB File Transfer |

Tamo gde tabela nema način, ekran kaže da ažuriranja firmvera nisu podržana preko ove veze. Povežite se na drugi način ili koristite [veb Flasher](https://flasher.meshtastic.org).

### OTA (ažuriranje preko vazduha) preko Bluetooth-a

Najčešći način ažuriranja za korisnike Android-a:

> ⚠️ **Upozorenje:** Prekid ažuriranja firmvera može ostaviti čvor bez mogućnosti pokretanja. Držite telefon ili računar u blizini i oba uređaja uključena dok se ažuriranje ne završi.

1. Uverite se da je čvor povezan preko Bluetooth-a.
2. Idite na ekran Ažuriranje firmvera.
3. Izaberite **Stabilno**, **Alfa**, **Noćno** ili **Lokalna datoteka**, pa izaberite željenu verziju firmvera.
4. Proverite spisak **Pre ažuriranja, uverite se da:** iznad dugmeta: uređaj je napunjen ili priključen, vaš telefon ili računar ostaje blizu njega, a aplikacija ostaje otvorena dok se ne završi. Preko Wi-Fi-ja drugi red glasi „vaš telefon ili računar i uređaj ostaju na istoj mreži“, a preko USB-a „kabl ostaje priključen“.
5. Dodirnite **Ažuriraj**. Ažuriranje počinje odmah. Sa uključenim **Obriši uređaj pri ažuriranju**, **Obrisati i ažurirati?** pita prvi. Za **Lokalna datoteka** dugme glasi **Izaberi lokalnu datoteku** i otvara birač datoteka.
6. Sačekajte da se ažuriranje završi. Ekran imenuje korak u kojem je: **Priprema uređaja**, **Slanje firmvera**, zatim **Ponovno pokretanje uređaja**. Dok aplikacija razgovara sa uređajem, **Detalji** prikazuju šta trenutno radi.

![Spisak iznad dugmeta Ažuriraj](../../assets/screenshots/firmware_checklist.png)

![Slanje firmvera, sa napretkom prenosa](../../assets/screenshots/firmware_sending.png)

Dok se ažuriranje preuzima, obrađuje, šalje ili proverava, ekran ostaje uključen. Tokom ažuriranja, uključujući proveru pokretača, sistemsko dugme ili gest za nazad i strelica na gornjoj traci traže **Zaustaviti ažuriranje?** sa dugmadima **Zaustavi** i **Nastavi**. Čvor koji je usred ažuriranja ostaje u režimu ažuriranja dok ga ne završite ili ne oporavite. Možete i da dodirnete **Pokreni Chirpy Hop** da pustite kratku igru trčanja: dodirnite da skočite, prevucite nadole da se sagnete. Napredak ažuriranja ostaje vidljiv iznad igre, a nazad vraća na ekran ažuriranja. Kada se ažuriranje završi ili ne uspe, igra se zaustavlja i nudi **Nazad na ažuriranje**. Vaš najbolji rezultat se čuva na ovom uređaju.

![Firmver proverava ažuriranja](../../assets/screenshots/firmware_checking.png)

Neke ploče dolaze sa pokretačem koji ne može da primi ažuriranje preko Bluetooth-a. Za njih ekran pre početka prikazuje karticu upozorenja, sa savetom za ploču tamo gde postoji. **Ne prikazuj ponovo za ovaj uređaj** je sakriva za taj čvor. Kada standardni nRF pokretač ograničava brzinu otpremanja, ekran to kaže tokom otpremanja, i ponovo na ekranu uspeha, sa vezom na Meshtastic nRF52 Bootloader, koji Bluetooth ažuriranja znatno ubrzava.

#### Obriši uređaj pri ažuriranju

Tamo gde aplikacija to nudi, prekidač **Obriši uređaj pri ažuriranju** se pojavljuje iznad dugmeta za ažuriranje. Uključuje se za svako ažuriranje posebno i nikad se ne pamti.

| Način | Šta brisanje radi |
|---|---|
| BLE / Wi-Fi OTA | Vraća uređaj na fabrička podešavanja kada se ažuriranje proveri. Sva podešavanja i Bluetooth uparivanje se uklanjaju. |
| USB | Potpuno briše fleš memoriju uređaja, pa instalira izabrani firmver ispočetka. |

Ne nudi se za lokalnu datoteku firmvera ili tokom ažuriranja za oporavak; brisanje preko USB-a pokreće dole navedeni niz održavanja (Android i računar). Preko USB-a se nudi samo za čvorove nRF52 i RP2040, a kada aplikacija ne može bezbedno da obriše neki čvor, prekidač je prikazan kao neaktivan sa razlogom. Posle toga uređaj treba ponovo podesiti — i upariti.

### Nepoznat hardver: izbor vrste

Kada aplikacija ne može da utvrdi šta je hardver (ploča napravljena kod kuće / PRIVATE_HW, ili port ili uređaj izabran bez veze), ekran ažuriranja prikazuje dugmad **ESP32**, **nRF52** i **RP2040**. Izbor određuje koji instaler se koristi; zatim birate svoju datoteku. Vrsta koja se ne može otpremiti preko aktuelne veze je zasivljena. Sve verzije (kabl tamo gde sistem to podržava). Bez veze dugmad se pojavljuju tek nakon izbora **Nije na listi (DIY ili drugo)** na kraju spiska modela. Pitanje i taj unos se pojavljuju samo uz lokalnu datoteku, jer za takvu ploču nema šta da se preuzme.

### ESP32 preko Bluetooth-a bez veze sa aplikacijom

Ispravan ESP32 koji nije povezan sa aplikacijom može se izabrati na spisku Bluetooth uređaja (kartica „Drugi uređaj“), navede mu se model, i otpremi datotekom. Aplikacija zatim uređaju direktno šalje komandu za OTA režim i piše datoteku preko Bluetooth-a.

Radi samo ako uređaj već ima OTA particiju (ovo zavisi od toga kako je instaliran; aplikacija to ne može promeniti). Bez nje uređaj odbija i ništa se ne menja. Ne radi ni na uređaju sa uključenim upravljanim režimom. Ako OTA particije nema, povežite uređaj kablom i uradite punu instalaciju u aplikaciji (fabrička / puna datoteka, ili svoju punu datoteku iz naše distribucije). Puna instalacija briše podešavanja, kanale i ključeve, pa prvo sačuvajte rezervnu kopiju podataka. Posle nje OTA particija postoji.

### OTA preko Wi-Fi-ja (ESP32 povezan na mrežu)

Kada je ESP32 čvor povezan preko mreže, a ne Bluetooth-a, aplikacija nudi **Wi-Fi OTA**, koji šalje isto ažuriranje preko TCP-a:

1. Povežite se sa čvorom preko mreže (pogledajte [Povezivanje](connections)).
2. Otvorite ekran Ažuriranje firmvera i izaberite verziju.
3. Dodirnite **Ažuriraj**. Držite čvor i svoj telefon ili računar na istoj mreži tokom celog prenosa.

Wi-Fi OTA instalira ESP32 sliku aplikacije, datoteku `.bin`, a ne `.uf2` koji koristi USB ažuriranje. Aplikacija za vas bira ispravnu datoteku iz izdanja.

#### Prvi put na ESP32 sa MT_SW firmverom: puna datoteka (`-full.bin`)

Ažuriranje preko vazduha (OTA) iz ove aplikacije radi na ESP32 tek nakon što jednom upisete posebnu punu datoteku (`-full.bin`).

- Upisite tu datoteku sa veb stranice: originalnog veb Flasher-a ili nekog drugog. Upisivanje iz ove aplikacije neće raditi.
- **Upozorenje:** datoteka briše sva podešavanja uređaja. Prvo napravite rezervnu kopiju podešavanja, zatim upišite datoteku, pa vratite podešavanja.
- Posle toga, svako sledeće ažuriranje preko Wi-Fi-ja radi iz ove aplikacije.
- Ako ste već upisali originalni firmver veb Flasher-om i koristili opciju brisanja, to je pokriveno i možete odmah da ažurirate.
- Ako vam treba `-full.bin` za svoj uređaj, pitajte MT_SW tim i recite im koji hardver imate.

Ista informacija se prikazuje na ekranu Ažuriranje firmvera kada za ESP32 izaberete **Lokalna datoteka**.

### ESP32 preko USB-a (Android i računar)

**Izbor i alati:** „Ažuriranje softvera“ ili „Puna instalacija“; napredna podešavanja su iza zupčanika.

**ESP32 alati (Android i računar).** Automatska rezervna kopija podešavanja pre upisivanja (može se isključiti), provera da datoteka staje u particiju, puna rezervna kopija memorije u datoteku, podaci o čipu i serijski monitor. Nije isprobano na uređaju. Rezervne kopije sadrže ključeve uređaja, ne delite ih.

**Više USB opcija za ESP32.** Iza zupčanika za ESP32: sažeto otpremanje (uključeno po podrazumevanom), brzina do 921600, spremne adrese za dodatne datoteke i brisanje memorije uz potvrdu. Veličina fleš memorije se čita iz čipa. Nije isprobano na uređaju.

**Čista instalacija iz izdanja preko USB-a.** Kada je puna instalacija uključena, aplikacija sama preuzima .factory.bin uređaja. Nije isprobano na uređaju.

Povežite uređaj kablom i povežite se s njim preko USB-a. Obična datoteka aplikacije upisuje samo aplikaciju. Fabričke i pune datoteke zahtevaju „Punu instalaciju“. Napredni režim omogućava adresu, više datoteka, brisanje fleš memorije (samo puna instalacija) i brži upis. iPhone/iPad to ne dozvoljavaju.

### Ažuriranje preko USB-a u aplikaciji

Kada je vaš čvor nRF52 ili RP2040 povezan preko **USB/serial** (a ne Bluetooth-a), ekran Ažuriranje firmvera nudi **USB File Transfer**. Aplikacija ponovo pokreće uređaj u režim ažuriranja, pa prikazuje **Ažuriranje preko USB-a** kao numerisane korake: prvi, stavljanje uređaja u režim ažuriranja, je već urađen, a **Izaberi disk** traži disk uređaja, posle čega aplikacija na njega upisuje `.uf2` datoteku. Na računaru taj korak glasi **Sačuvaj firmver** i datoteku čuva preko birača datoteka. Ova opcija se pojavljuje samo na USB/serial vezi. Nije dostupna preko Bluetooth-a, a ESP32 čvorovi nemaju USB put ažuriranja u aplikaciji.

![Ažuriranje preko USB-a kao numerisani koraci, kako ih prikazuje računar](../../assets/screenshots/firmware_usb_steps.png)

Veb aplikacija izvršava isto ažuriranje preko Web Serial-a: ponovo pokreće čvor u DFU režim i čuva `.uf2` kroz prozor za čuvanje pregledača; tamo izaberite DFU disk čvora. Tamo gde pregledač nema prozor za čuvanje, datoteka stiže kao preuzimanje, a ažuriranje se završava tek kada je kopirate na taj disk. To je jedino ažuriranje koje veb aplikacija nudi; ažuriranja preko Bluetooth-a i ESP32 čvorovi zahtevaju Android ili računarsku aplikaciju, ili [veb Flasher](https://flasher.meshtastic.org). Spisak izdanja se preuzima samo na sajtovima koje server firmvera dozvoljava, pa se samostalno postavljena kopija veb aplikacije ažurira iz lokalne datoteke.

Proizvođački nRF pokretač isporučen kao `.zip` (npr. RAK WisBlock RAK4631) ne može se kopirati na disk. Koristite ažuriranje pokretača u aplikaciji, ili upisujte `.zip` alatom za serial DFU, kao što je `adafruit-nrfutil`. Pokretač isporučen kao `update-....uf2` **može** da se instalira kopiranjem na disk; tako radi i sopstveno ažuriranje pokretača u aplikaciji. Aplikacija prikazuje savet kada važi put samo preko serial-a.

### Fabričko brisanje i ažuriranje pokretača

Na **USB/serial** vezi, uređaji nRF52 i RP2040 mogu se obrisati kao deo ažuriranja — to je opcija **Obriši uređaj pri ažuriranju** opisana ranije na ovoj stranici. Uređaji nRF52 dodatno nude **Ažuriraj pokretač** tamo gde je za ploču objavljen noviji pokretač; uređaji RP2040 ne koriste Adafruit pokretač, pa ga nikad ne vide. Ažuriranje instalira [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) izdanje navedeno na kartici.

Oba rade na Android-u i računaru (na računaru birate fasciklu diska uređaja). iPhone/iPad ih nemaju — koristite [veb Flasher](https://flasher.meshtastic.org) na računaru.

Pre bilo koje od ove dve opcije izaberite verziju firmvera: aplikacija ih sakriva dok se ne izabere izdanje, jer se firmver ponovo instalira posle brisanja uređaja ili upisivanja novog pokretača.

I USB brisanje i ažuriranje pokretača redom upisuju dve datoteke, pa se dva puta traži da izaberete disk za ažuriranje uređaja: prvi put za sliku brisanja ili pokretača, pa zatim za firmver. Svaki prolaz prikazuje svoje numerisane korake. Brisanje počinje čim dodirnete **Izaberi disk** i izaberete disk; ažuriranje pokretača prvo prikazuje instaliranu i najnoviju verziju, a ništa se ne upisuje dok ne dodirnete **Instaliraj pokretač**. **Preskoči** ponovo instalira firmver bez njega.

Aplikacija čita `INFO_UF2.TXT` sa diska koji izaberete da potvrdi da je to zaista disk za ažuriranje uređaja i da prepozna ploču pre upisivanja bilo čega.

Za ažuriranje pokretača, aplikacija iz `INFO_UF2.TXT` čita i instaliranu verziju pokretača i prikazuje je pored najnovijeg izdanja pre upisivanja bilo čega. Kada pokrenuti firmver ne javi svoj pokretač, instalirana verzija se pojavljuje tek nakon što se uređaj ponovo pokrene u režim ažuriranja. Ako se dve verzije poklapaju, pokretač ostaje kako jeste: dodirnite **Dalje** da ponovo instalirate firmver. Inače izaberite **Instaliraj pokretač** da ga upisete, ili **Preskoči** da ponovo instalirate firmver bez promene.

![Instalirani i najnoviji pokretač pre upisivanja bilo čega](../../assets/screenshots/firmware_bootloader_review.png)

Na nRF52 aplikacija mora već da zna koji Bluetooth stek uređaj koristi pre početka, jer ne može da pročita pokretač dok se uređaj ne ponovo pokrene. Ako ne može da potvrdi stek, odbija brisanje i upućuje vas na [veb Flasher](https://flasher.meshtastic.org). U veb Flasher-u, izbor pogrešnog Bluetooth steka može ostaviti čvor koji se može oporaviti samo hardverskim programerom.

Kada disk može da se čita, način brisanja nRF52 uređaja zavisi od njegovog pokretača:

- **Noviji pokretači se brišu sami.** Pokretač koji u `INFO_UF2.TXT` najavljuje podršku za fabričko brisanje (OTAFIX 2.4 i noviji) prihvata jednu datoteku brisanja, nezavisnu od ploče. Pokretač briše vaša podešavanja, kanale, ključeve i sačuvani spisak čvorova sam, ostavlja instalirani firmver na mestu i vraća se kao disk za ažuriranje za sekundu-dve radi datoteke firmvera. Na ovom putu nema izbora Bluetooth steka koji može da se pogreši.
- **Stariji pokretači zahtevaju brisanje specifično za Bluetooth stek.** Tada aplikacija upisuje mali program za brisanje prilagođen Bluetooth steku vašeg uređaja, pa ga pokreće preko serial porta. Ako disk javi drugi stek od očekivanog, aplikacija odbija, a ne pogađa.

Aplikacija bira put prema tome šta disk javlja; vi ga ne birate.

Kao i preko Bluetooth-a, **Ažuriraj pokretač** pita koji pokretač da instalira (vidite ispod) i šta da vrati: **vašu sopstvenu .uf2 datoteku** ili zvanično izdanje, koje se upisuje samo kada ga izaberete, posle upozorenja.

### Verzija pokretača i ažuriranje preko Bluetooth-a

Čvor nRF52 sa firmverom koji javlja verziju svog pokretača prikazuje je dok radi. Kartica uređaja na ekranu firmvera tada prikazuje red **Pokretač** sa najnovijim izdanjem pored njega, na bilo kojoj vezi. Svaki pokretač pre 2.6.0 javlja istu vrednost, pa ti čitaju **Pokretač: stariji od 2.6.0**. Čvor koji ne javlja verziju ne prikazuje red.

Ekran nudi **Ažuriraj pokretač** preko Bluetooth-a kada važi sve ovo:

- čvor je povezan preko Bluetooth-a

Posle dodirivanja dugmeta birate **koji pokretač** da instalirate:

- **Najnovija verzija** (podrazumevano). Ako uređaj već ima nju, ništa se ne upisuje.
- **Druga verzija**, uključujući starije, sa spiska izdanja preuzetog sa interneta; preuzimanje se proverava pomoću kontrolnog zbira.
- **Sopstvena datoteka pokretača**: `.zip` preko Bluetooth-a, `.uf2` preko USB-a.

Poslednji preuzeti paket pokretača ostaje u aplikaciji: isti može ponovo da se instalira bez interneta, a spisak verzija iz poslednjeg preuzimanja ostaje dostupan. Originalni firmver se i dalje preuzima sa interneta.

Na ekranu ažuriranja **Sačuvani pokretači** čuva pakete za do 5 modela (po jedna verzija za svaki model) za mesta bez interneta. Sačuvani paket se koristi automatski. Kada izađe novija verzija, **Ažuriraj** je preuzima za sačuvane modele, **Zameni** menja jedan model za drugi, a **Obriši** oslobađa mesto. Donesite sopstvenu datoteku firmvera.

Kada čuvate, birate **model i verziju**. Kada izađe novija, ekran ažuriranja pita da li da je preuzme za sve sačuvane modele, za jedan, ili ne sada. **Pokretač ručno** (ploča napravljena kod kuće ili bez poznatog modela nRF52) omogućava izbor modela i verzije, preuzimanje jednom ili čuvanje, i instalaciju sa vašom sopstvenom datotekom firmvera. Naziv modela se tada ne proverava: pogrešan izbor može da onesposobi uređaj.

**nRF kablom** (Android i računar): sa uređajem nRF52, povezanim ili izabranim sa spiska, ekran ažuriranja nudi **Ažuriraj pokretač** i **Obriši** (samo brisanje, ili brisanje i instalacija firmvera). Aplikacija sama ponovo pokreće uređaj u režim ažuriranja (povezan ili izabran sa spiska portova); ako se disk ne pojavi, pritisnite RESET dva puta. Zatim izaberite disk. Preko Bluetooth-a pokretač se može instalirati i na uređaj izabran bez veze (**Ažuriraj pokretač**).

**Brisanje nRF52 preko Bluetooth-a (sve verzije).** Dugme **Obriši** radi i preko Bluetooth-a, takođe na iPhone/iPad i bez interneta: aplikacija šalje svoj mali program koji na nRF52840 briše podešavanja, kanale, ključeve, spisak čvorova i uparivanja, pa instalira firmver ili ostavlja uređaj u režimu ažuriranja. Pokretač se ne dira; spoljna memorija se ne briše. Pre bilo kakvog brisanja (i kablom) aplikacija pita drugi put i morate da označite polje. Nije isprobano na uređaju.

Ažuriranje: uređaj koji se ponovo pokreće tokom upisa na disk više se ne prijavljuje kao greška; savet da isključite USB tokom ažuriranja pokretača. Kvalitet vazduha: indeksi VOC i NOx.

Do 5 zvaničnih izdanja firmvera može se sačuvati za teren pod zupčanikom na ekranu ažuriranja; kablom aplikacija nudi da instalira firmver posle pokretača.

Datoteke za brisanje se čuvaju zajedno sa pokretačima pod zupčanikom.

Ekran ima jedno dugme **Ažuriraj pokretač**; izbor modela i verzije ručno se otvara iz njegovog prozora (odmah preko Bluetooth-a). **Obriši** je zasivljeno kada se ne može koristiti.

Preko Bluetooth-a dugme **Ažuriraj pokretač** samo ponovo pokreće uređaj u režim ažuriranja (sve verzije).

Sačuvani pokretači se otvaraju iz **zupčanika** na gornjoj traci ekrana ažuriranja, uz bilo koji uređaj (i ESP32) ili bez njega.

**Upozorenje:** pogrešan, oštećen ili stariji pokretač može trajno da onesposobi uređaj. Druga verzija ili sopstvena datoteka zahtevaju „Razumem rizik“. Aplikacija ne može proveriti da li vaša datoteka odgovara ploči.

Aplikacija takođe pita šta da instalira posle pokretača: **vašu sopstvenu OTA .zip datoteku** ili originalno izdanje. Originalno se instalira samo kada ga izaberete, posle upozorenja da bi drugi firmver (npr. MT_SW_FIRMWARE) izgubio neke funkcije. Kada uređaj radi firmver noviji od zvaničnih, nudi se samo vaša sopstvena datoteka.

Pre početka isključite USB kabl. Sa priključenim kablom novi pokretač se pojavljuje kao disk za ažuriranje, a ne preko Bluetooth-a, i aplikacija ne može poslati firmver.

Aplikacija šalje novi pokretač preko Bluetooth-a, zatim instalira vašu datoteku ili originalno izdanje, jer upisivanje pokretača briše firmver. Celo ažuriranje traje oko 10 minuta. Posle toga red **Pokretač** prikazuje najnovije izdanje.

Pre upisivanja aplikacija proverava preuzimanje i iz pokretača čita naziv ploče. Ako paket ne prođe proveru, ništa se ne upisuje. Preko Bluetooth-a ažuriranje radi samo na pokretaču koji koristi Legacy DFU. Na bilo kom drugom ažuriranje se zaustavlja bez upisivanja, a aplikacija pokušava da vrati čvor na njegov firmver. Ako ostane u režimu ažuriranja, vidite [Ažuriranje zaglavilo](#ažuriranje-zaglavilo). Ako pokretač navodi drugu ploču ili nijednu, ništa se ne upisuje i čvor se ponovo pokreće u svom firmveru.

Čvor koji se ne vrati preko Bluetooth-a posle upisivanja pokretača može se dovršiti na bilo koji način: instalirajte firmver sa njegovog diska za ažuriranje preko USB-a, ili ga isključite, resetujte i koristite **Nastavi ažuriranje firmvera** na kartici **Poveži**.

### Šta radi nRF52 pokretač

Verzija 2.6.0 i novija Meshtastic nRF52 Bootloader radi sledeće dok je disk za ažuriranje aktivan.

- **Rezervna kopija.** `CURRENT.UF2` na disku je kopija instaliranog firmvera. Kopirajte ga radi rezervne kopije, ili nazad na disk da ponovo instalirate.
- **Ekran.** Na čvoru sa ekranom, naslov glasi BOOTLOADER, ERASE, WRONG FILE ili NO FIRMWARE, a traka napretka prikazuje kopiranje.
- **Izveštaj o grešci.** Posle greške pokretač je jednom beleži, a aplikacija prikazuje **Pokretač je prijavio grešku:** sa vrednostima `id`, `pc` i `info` pri prvom čitanju diska tokom USB ažuriranja.
- **Pogrešna datoteka.** Datoteka firmvera koju ploča ne može da primi odbija se kao WRONG FILE.
- **Prekinuto kopiranje.** Ako se kabl izvuče usred kopiranja, čvor nema firmver. Ponovo ga priključite i kopirajte firmver još jednom.
- **Mirovanje.** Posle 6 minuta bez aktivnosti ažuriranja, čvor sa firmverom ga pokreće. Čvor bez firmvera nastavlja da čeka.
- **Ploče sa jednim dugmetom.** T1000-E i MeshTracker X1 nemaju dugme za reset. Držite dugme oko 3 sekunde dok se čvor uključuje da uđete u režim ažuriranja. Izbacite disk sa računara da izađete bez kopiranja datoteke. USB ažuriranje iz aplikacije ne treba dugme.

### Druge opcije upisivanja

Za oporavak ili kada ni OTA ni USB ažuriranje u aplikaciji nisu dostupni:
- Koristite [Meshtastic veb Flasher](https://flasher.meshtastic.org)
- Ili [Meshtastic CLI alat](https://meshtastic.org/docs/getting-started/flashing-firmware) na računaru

## Kanali izdanja

| Kanal | Opis |
|---------|-------------|
| Stabilno | Preporučeno za većinu korisnika; testirana izdanja |
| Alfa | Probna izdanja; mogu sadržati greške |
| Lokalna datoteka | Upisujete datoteku firmvera koju sami izaberete, umesto preuzetog izdanja. Dugme glasi **Izaberi lokalnu datoteku**, a aplikacija pre upisivanja traži da potvrdite naziv datoteke |

## Kontrolna lista pre ažuriranja

Pre ažuriranja:
- [ ] Baterija preko 50%, preporučeno. Aplikacija sama odbija da pokrene ažuriranje tek kada čvor javi 10% ili manje
- [ ] Stabilna veza preko načina kojim ažurirate: Bluetooth, Wi-Fi ili USB
- [ ] Zapišite aktuelna podešavanja (mogu se vratiti na početna pri velikim promenama verzije)
- [ ] Proverite beleške izdanja za nespojive promene
- [ ] Ažurirajte samu MT_SW aplikaciju, pre ili uz ažuriranja firmvera, radi kompatibilnosti

## Posle ažuriranja

Nakon što se firmver upiše, aplikacija proverava ažuriranje i čeka da se uređaj ponovo javi na mreži:

![Ponovno pokretanje uređaja dok aplikacija čeka da se ponovo poveže](../../assets/screenshots/firmware_verifying.png)

Kada ažuriranje uspe:
- Čvor se sam ponovo pokreće
- Bluetooth veza se ponovo uspostavlja
- Proverite da su podešavanja sačuvana
- Potvrdite novu verziju na kartici uređaja na vrhu ekrana Ažuriranje firmvera — prikazuje se i na stranici detalja čvora i na ekranu Povezivanje

![Uspeh ažuriranja firmvera](../../assets/screenshots/firmware_success.png)

## Rešavanje problema

### Ažuriranje zaglavilo

Ako ažuriranje izgleda zamrznuto:
- Sačekajte minut. Posle upisivanja slike aplikacija čeka do **60 sekundi** da se čvor vrati i javi svoju novu verziju, pa je pauza na koraku provere očekivana.
- Ako je i posle toga zaglavljeno, isključite i uključite čvor.
- Pokušajte ažuriranje ponovo.

Poruka **Isteklo je vreme provere. Uređaj se nije ponovo povezao na vreme.** znači da je slika upisana, ali se čvor nije vratio u tom vremenskom prozoru. **Pokušaj ponovo** ponovo čeka čvor bez upisivanja ičega, a **Gotovo** zatvara ekran. Ako se čvor i dalje ne vrati, isključite ga i uključite, pa ponovo otvorite ekran Ažuriranje firmvera i proverite verziju na kartici uređaja pre ponavljanja ažuriranja.

### Ažuriranje nije završeno

Kada se ažuriranje zaustavi, ekran piše **Ažuriranje nije završeno** sa onim što treba da uradite sledeće. Tamo gde je jedino objašnjenje tehnička greška, piše da se ažuriranje zaustavilo pre kraja, a **Detalji** prikazuju tu grešku. **Pokušaj ponovo** ponovo proverava čvor; kada je ažuriranje preko Bluetooth-a ostavilo uređaj da čeka u režimu ažuriranja, ekran umesto toga nudi ažuriranje za oporavak.

![Greška ažuriranja firmvera](../../assets/screenshots/firmware_error.png)

### Vaš uređaj nije ušao u režim ažuriranja

Uređaj nRF52 sa pokretačem starijim od 2.6.0 često se odmah vrati u svoj firmver kada ažuriranje preko Bluetooth-a zatraži da čeka u režimu ažuriranja. Ekran to kaže kada važi sve ovo: uređaj je prihvatio zahtev za ponovno pokretanje ažuriranja preko Bluetooth-a, nijedno traženje ga posle toga nije našlo u režimu ažuriranja, njegov pokretač je stariji od 2.6.0 ili nije javljen, a aplikacija ima noviji pokretač za tu ploču. Ažurirajte pokretač preko USB-a, pa ponovo pokušajte ažuriranje preko Bluetooth-a: na Android-u povežite uređaj sa aplikacijom kablom i dodirnite **Ažuriraj pokretač** na **Ažuriranjima firmvera**; sa računara sledite [Ažuriranje nRF52 pokretača](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), na koji vodi **Saznaj više**. Ako je pokretač već aktuelan, zaboravite uređaj u Bluetooth podešavanjima telefona, uparite ga ponovo i pokušajte: zastarelo uparivanje takođe može da spreči ulazak u režim ažuriranja.

### Uređaj se ne pokreće posle ažuriranja

Ažuriranje preko Bluetooth-a koje se zaustavi na pola može ostaviti čvor da čeka u režimu pokretača. Dok je aplikacija isključena, kartica **Poveži** tada prikazuje karticu **Dovršite ažuriranje** sa nazivom čvora. Dodirnite **Nastavi ažuriranje firmvera** i držite čvor u blizini da aplikacija može ponovo da ga upiše, ili odbacite karticu ako se ažuriranje ne može dovršiti sa telefona.

Ako vam je aplikacija rekla da ažuriranje preko Bluetooth-a nije moglo da se dovrši, pratite uputstvo koje je dala: povežite čvor preko USB-a i sačuvajte firmver na njegov disk za ažuriranje. Alat za serial DFU, kao što je `adafruit-nrfutil`, takođe radi sa računara. Standardni nRF pokretač ne može pouzdano da dovrši prekinuto ažuriranje preko vazduha.

Na Meshtastic nRF52 Bootloader 2.6.0 i novijem, prekinuto ažuriranje preko Bluetooth-a može da počne ispočetka, a gde čvor čeka zavisi od napajanja:

- Na bateriji čeka ažuriranje preko Bluetooth-a, pa **Nastavi ažuriranje firmvera** može da ga dostigne.
- Priključen na računar, prikazuje NO FIRMWARE i pojavljuje se kao svoj disk za ažuriranje, a ne preko Bluetooth-a. Kopirajte `.uf2` firmver vaše ploče na disk, ili koristite [veb Flasher](https://flasher.meshtastic.org). Isključite ga da nastavite preko Bluetooth-a. USB ažuriranje iz aplikacije tu ne može da počne.

Inače, ako se čvor ne pokreće:
1. Pokušajte da se povežete preko USB-a na računar
2. Koristite veb Flasher u režimu oporavka/DFU
3. Upisite poznatu ispravnu verziju firmvera
4. Proverite Discord originalnog projekta za korake oporavka za uređaj

### Upozorenja o kompatibilnosti

Pri povezivanju aplikacija poredi firmver čvora sa dva praga i različito reaguje na svaki:

| Verzija firmvera | Šta vidite | Šta se dešava |
|---|---|---|
| Ispod **2.3.15** | **Potrebno je ažuriranje firmvera.** | Aplikacija prekida vezu sa čvorom. Ne radi sa tako starim firmverom. |
| Od **2.3.15** do, ali ne uključujući, **2.5.14** | **Potrebno je ažuriranje firmvera** | Čvor ostaje povezan, ali prozor blokira ostatak aplikacije dok se firmver ne ažurira. Navodi instaliranu, minimalnu i najnoviju stabilnu verziju. **Ažuriraj firmver** otvara ekran Ažuriranje firmvera; **Prekini vezu** raskida vezu sa čvorom. |
| **2.5.14** ili novija | Ništa | — |

String verzije koji aplikacija ne može da protumači se zanemaruje, a ne smatra starim, pa privremeno čitanje nikad ne prekida vezu sa ispravnim čvorom.

## Povezane teme

- [Povezivanje](connections) — ponovno povezivanje posle ažuriranja firmvera
- [Vodič za upisivanje firmvera](https://meshtastic.org/docs/getting-started/flashing-firmware) — ceo vodič za upisivanje firmvera na meshtastic.org
- [Podržani uređaji](https://meshtastic.org/docs/hardware/devices) — provera kompatibilnosti firmvera po uređaju
- [ČPP](https://meshtastic.org/docs/faq/) — čest pitanja na meshtastic.org
