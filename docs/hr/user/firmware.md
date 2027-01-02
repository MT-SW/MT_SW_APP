---
title: Ažuriranje firmvera
parent: Korisnički priručnik
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Ažuriranje firmvera

Držite svoj mesh čvor ažurnim s najnovijim firmverom za nove funkcije, ispravke grešaka i poboljšanja sigurnosti.

## Provjera ažuriranja

1. Otvorite **Postavke** za povezani čvor i pod **Napredno** dodirnite **Ažuriranje firmvera**. Stavka se pojavljuje samo za čvorove koji podržavaju OTA.
2. Zaslon se otvara s karticom za vaš uređaj: slikom i imenom, firmverom koji radi, te usporedbom odabranog izdanja: **Ažurno**, **Verzija X je dostupna** ili **Verzija X je starija od ovog firmvera** kad bi instaliranje značilo vraćanje uređaja na stariju verziju. **Napredno** na kartici prikazuje PlatformIO cilj i arhitekturu, radi podrške.
3. Ispod kartice odaberite kanal izdanja. Bilješke odabranog izdanja nalaze se ispod gumba **Ažuriraj**. Novija verzija odmah je na vrhu i zadano odabrana, i za MT_SW_FIRMWARE, a nove pločice iz izdanja pojavljuju se na popisu bez ažuriranja aplikacije.

![Kartica uređaja s dostupnim ažuriranjem](../../assets/screenshots/firmware_radio_card.png)

Aplikacija vas također obavještava kad je povezani čvor iza zadnjeg stabilnog izdanja. Kartica **Poveži** prikazuje karticu **Dostupno je ažuriranje firmvera** s instaliranom i stabilnom verzijom, a obavijest kaže isto jednom po čvoru i izdanju. Njezin gumb glasi **Ažuriraj** kad aplikacija može ažurirati čvor preko trenutačne veze, i otvara zaslon Ažuriranje firmvera s odabranim stabilnim izdanjem. Glasi **Otvori MT_SW_APP Flasher** kad aplikacija to ne može.

## Načini ažuriranja

Zaslon Ažuriranje firmvera bira način prema tome kako je čvor povezan. Gumb **Ažuriraj** nosi ikonu načina: Bluetooth, Wi-Fi ili USB.

| Veza | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Mreža | — | Wi-Fi OTA | — |
| USB | Prijenos datoteka putem USB-a | — | Prijenos datoteka putem USB-a |

Tamo gdje tablica nema način, zaslon kaže da ažuriranja firmvera nisu podržana na ovoj vezi. Povežite se drugačije ili koristite [Web Flasher](https://flasher.meshtastic.org).

### OTA (bežično) preko Bluetootha

Najčešći način ažuriranja za korisnike Androida:

> ⚠️ **Upozorenje:** Prekid ažuriranja firmvera može ostaviti čvor bez mogućnosti pokretanja. Držite telefon ili računalo blizu i oba uređaja uključena dok ažuriranje ne završi.

1. Provjerite je li čvor povezan putem Bluetootha.
2. Idite na zaslon Ažuriranje firmvera.
3. Odaberite **Stabilno**, **Alfa**, **Nightly** ili **Lokalna datoteka**, zatim odaberite željenu verziju firmvera.
4. Provjerite popis **Prije ažuriranja provjerite da:** iznad gumba: uređaj je napunjen ili priključen, telefon ili računalo ostaje blizu, a aplikacija ostaje otvorena dok ne završi. Preko Wi-Fi-ja drugi redak glasi "vaš telefon ili računalo i uređaj ostaju na istoj mreži", preko USB-a "kabel ostaje priključen".
5. Dodirnite **Ažuriraj**. Ažuriranje kreće odmah. Uz uključeno **Obriši uređaj tijekom ažuriranja**, prvo pita **Obrisati i ažurirati?**. Za **Lokalna datoteka** gumb glasi **Odaberi lokalnu datoteku** i otvara birač datoteka.
6. Pričekajte da ažuriranje završi. Zaslon navodi korak na kojem je: **Pripremanje uređaja**, **Slanje firmvera**, zatim **Ponovno pokretanje uređaja**. Dok aplikacija razgovara s uređajem, **Detalji** prikazuju što u tom trenutku radi.

![Popis provjere iznad gumba Ažuriraj](../../assets/screenshots/firmware_checklist.png)

![Slanje firmvera, s napretkom prijenosa](../../assets/screenshots/firmware_sending.png)

Dok se ažuriranje preuzima, obrađuje, šalje ili provjerava, zaslon ostaje uključen. Tijekom ažuriranja, uključujući pregled bootloadera, sistemska tipka ili gesta za natrag i strelica u gornjoj traci traže **Zaustaviti ažuriranje?** s gumbima **Zaustavi** i **Nastavi**. Čvor koji je usred ažuriranja ostaje u načinu ažuriranja dok ga ne dovršite ili oporavite. Također možete dodirnuti **Pokreni Chirpy Hop** za kratku igru trčanja: dodirnite za skok, povucite prema dolje za čučanj. Napredak ažuriranja ostaje vidljiv iznad igre, a natrag vraća na zaslon ažuriranja. Kad ažuriranje završi ili ne uspije, igra se zaustavlja i nudi **Natrag na ažuriranje**. Vaš najbolji rezultat čuva se na ovom uređaju.

![Firmver provjerava ažuriranja](../../assets/screenshots/firmware_checking.png)

Neke ploče dolaze s bootloaderom koji ne može primiti ažuriranje preko Bluetootha. Za njih zaslon prije početka prikazuje karticu upozorenja, uz savjet za ploču ako postoji. **Ne prikazuj ponovno za ovaj uređaj** je skriva za taj čvor. Kad standardni nRF bootloader ograničava brzinu slanja, zaslon to kaže tijekom slanja i opet na zaslonu uspjeha, s poveznicom na Meshtastic nRF52 Bootloader, koji Bluetooth ažuriranja čini mnogo bržima.

#### Obriši uređaj tijekom ažuriranja

Tamo gdje ga aplikacija nudi, iznad gumba za ažuriranje pojavljuje se prekidač **Obriši uređaj tijekom ažuriranja**. To je izbor za svako ažuriranje posebno i nikad se ne pamti.

| Način | Što brisanje radi |
|---|---|
| BLE / Wi-Fi OTA | Vraća uređaj na tvorničke postavke nakon što je ažuriranje provjereno. Uklanjaju se sve postavke i Bluetooth uparivanja. |
| USB | Potpuno briše flash uređaja, zatim instalira odabrani firmver od početka. |

Ne nudi se za lokalnu datoteku firmvera ni tijekom oporavka ažuriranja; brisanje preko USB-a izvodi niz održavanja ispod (Android i računalo). Preko USB-a nudi se samo za čvorove nRF52 i RP2040, a kad aplikacija ne može sigurno obrisati čvor, prekidač je prikazan onemogućen s razlogom. Nakon toga uređaj treba ponovno postaviti — i ponovno upariti.

### Nepoznat hardver: odabir vrste

Kad aplikacija ne može utvrditi što je hardver (ploča izrađena kod kuće / PRIVATE_HW, ili priključak ili uređaj odabran bez veze), zaslon ažuriranja prikazuje gumbe **ESP32**, **nRF52** i **RP2040**. Izbor određuje koji se instalater koristi; zatim odaberete vlastitu datoteku. Vrsta koju nije moguće upisati preko trenutačne veze je zasivljena. Sve verzije (kabel tamo gdje ga sustav podržava). Bez veze gumbi se pojavljuju tek nakon odabira **Nije na popisu (DIY ili drugo)** na kraju popisa modela. Pitanje i taj unos pojavljuju se samo uz lokalnu datoteku, jer za takvu ploču nema što preuzeti.

### ESP32 preko Bluetootha bez veze s aplikacijom

Ispravan ESP32 koji nije povezan s aplikacijom može se odabrati na popisu Bluetooth uređaja (kartica "Drugi uređaj"), uz unos modela, i upisati datotekom. Aplikacija zatim uređaju izravno šalje naredbu za OTA način i piše datoteku preko Bluetootha.

To radi samo ako uređaj već ima OTA particiju (to ovisi o tome kako je instaliran; aplikacija to ne može promijeniti). Bez nje uređaj odbija i ništa se ne mijenja. Ne radi ni na uređaju s uključenim upravljanim načinom. Ako OTA particije nema, spojite uređaj kabelom i napravite potpunu instalaciju u aplikaciji (tvornička / potpuna datoteka, također vlastitu potpunu datoteku iz naše distribucije). Potpuna instalacija briše postavke, kanale i ključeve, pa prvo spremite sigurnosnu kopiju podataka. Nakon nje OTA particija je prisutna.

### OTA preko Wi-Fi-ja (ESP32 povezan na mrežu)

Kad je ESP32 čvor povezan preko mreže, a ne Bluetootha, aplikacija nudi **Wi-Fi OTA**, koji šalje isto ažuriranje preko TCP-a:

1. Povežite se s čvorom preko mreže (vidi [Veze](connections)).
2. Otvorite zaslon Ažuriranje firmvera i odaberite verziju.
3. Dodirnite **Ažuriraj**. Čvor i vaš telefon ili računalo držite na istoj mreži tijekom cijelog prijenosa.

Wi-Fi OTA instalira ESP32 aplikacijsku sliku, datoteku `.bin`, a ne `.uf2` koji koristi USB ažuriranje. Aplikacija za vas bira ispravnu datoteku iz izdanja.

#### Prvi put na ESP32 s MT_SW firmverom: potpuna datoteka (`-full.bin`)

Ažuriranje bežičnim putem (OTA) iz ove aplikacije radi na ESP32 tek nakon što jednom upišete posebnu potpunu datoteku (`-full.bin`).

- Tu datoteku upišite s web stranice: izvornog web flashera ili nekog drugog. Upisivanje iz ove aplikacije neće raditi.
- **Upozorenje:** datoteka briše sve postavke uređaja. Prvo napravite sigurnosnu kopiju postavki, zatim upišite datoteku, pa vratite postavke.
- Nakon toga svako sljedeće ažuriranje preko Wi-Fi-ja radi iz ove aplikacije.
- Ako ste već upisali izvorni firmver web flasherom i koristili opciju brisanja, to je već riješeno i možete odmah ažurirati.
- Ako vam treba `-full.bin` za vaš uređaj, pitajte tim MT_SW i javite im koji hardver imate.

Iste informacije prikazuju se na zaslonu Ažuriranje firmvera kad za ESP32 odaberete **Lokalna datoteka**.

### ESP32 preko USB-a (Android i računalo)

**Izbor i alati:** "Ažuriranje softvera" ili "Potpuna instalacija"; napredne postavke su iza zupčanika.

**Alati za ESP32 (Android i računalo).** Automatska sigurnosna kopija postavki prije upisivanja (može se isključiti), provjera stane li datoteka u particiju, potpuna sigurnosna kopija memorije u datoteku, informacije o čipu i serijski monitor. Nije isprobano na uređaju. Sigurnosne kopije sadrže ključeve uređaja, nemojte ih dijeliti.

**Dodatne USB opcije za ESP32.** Iza zupčanika za ESP32: slanje u sažetom obliku (uključeno zadano), brzina do 921600, gotove adrese za dodatne datoteke i brisanje memorije uz potvrdu. Veličina flasha čita se iz čipa. Nije isprobano na uređaju.

**Čista instalacija iz izdanja preko USB-a.** Uz uključenu potpunu instalaciju, aplikacija sama preuzima .factory.bin uređaja. Nije isprobano na uređaju.

Spojite uređaj kabelom i povežite se s njim preko USB-a. Obična datoteka aplikacije upisuje samo aplikaciju. Tvorničke i potpune datoteke trebaju "Potpunu instalaciju". Napredni način dopušta adresu, više datoteka, brisanje flasha (samo potpuna instalacija) i brže pisanje. iPhone/iPad to ne dopuštaju.

### USB ažuriranje u aplikaciji

Kad je čvor nRF52 ili RP2040 povezan preko **USB/serijske veze** (a ne Bluetootha), zaslon Ažuriranje firmvera nudi **Prijenos datoteka putem USB-a**. Aplikacija ponovno pokreće uređaj u način ažuriranja, zatim prikazuje **Ažuriranje preko USB-a** kao numerirane korake: prvi, stavljanje uređaja u način ažuriranja, već je gotov, a **Odaberi disk** traži disk uređaja, nakon čega aplikacija na njega upisuje datoteku `.uf2`. Na računalu taj korak glasi **Spremi firmver** i sprema datoteku preko birača datoteka. Ova opcija se pojavljuje samo na USB/serijskoj vezi. Nije dostupna preko Bluetootha, a čvorovi ESP32 nemaju USB put ažuriranja u aplikaciji.

![Ažuriranje preko USB-a kao numerirani koraci, kako ih prikazuje računalo](../../assets/screenshots/firmware_usb_steps.png)

Web aplikacija izvodi isto ažuriranje preko Web Serial: ponovno pokreće čvor u DFU način i sprema `.uf2` kroz dijaloški okvir za spremanje preglednika; tamo odaberite DFU disk čvora. Ako preglednik nema dijaloški okvir za spremanje, datoteka stiže kao preuzimanje, a ažuriranje završava tek kad je kopirate na taj disk. To je jedino ažuriranje koje web aplikacija nudi; Bluetooth ažuriranja i čvorovi ESP32 trebaju aplikaciju za Android ili računalo, ili [Web Flasher](https://flasher.meshtastic.org). Popis izdanja preuzima se samo s web mjesta koja poslužitelj firmvera dopušta, pa se samostalna kopija web aplikacije ažurira iz lokalne datoteke.

Dobavljačev nRF bootloader isporučen kao `.zip` (npr. RAK WisBlock RAK4631) ne može se kopirati na disk. Koristite nadogradnju bootloadera u aplikaciji ili upišite `.zip` nekim serijskim DFU alatom, kao što je `adafruit-nrfutil`. Bootloader isporučen kao `update-....uf2` **može** se instalirati kopiranjem na disk; tako radi i vlastita nadogradnja bootloadera u aplikaciji. Aplikacija prikazuje savjet kad vrijedi put samo preko serijske veze.

### Tvornički brisanje i nadogradnja bootloadera

Na **USB/serijskoj** vezi uređaji nRF52 i RP2040 mogu se obrisati kao dio ažuriranja — to je izbor **Obriši uređaj tijekom ažuriranja** opisan ranije na ovoj stranici. nRF52 uređaji dodatno nude **Nadogradi bootloader** tamo gdje je za ploču objavljen nadograđeni bootloader; uređaji RP2040 ne koriste Adafruit bootloader, pa ga nikad ne vide. Nadogradnja instalira izdanje [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) imenovano na kartici.

Oboje radi na Androidu i računalu (na računalu birate mapu diska uređaja). iPhone/iPad to nemaju — na računalu koristite [Web Flasher](https://flasher.meshtastic.org).

Prije jednog ili drugog odaberite verziju firmvera: aplikacija ih skriva dok se ne odabere izdanje, jer se firmver ponovno instalira nakon brisanja uređaja ili pisanja novog bootloadera.

I brisanje preko USB-a i nadogradnja bootloadera upisuju dvije datoteke redom, pa se od vas dvaput traži da odaberete disk za ažuriranje uređaja: jednom za sliku brisanja ili bootloadera, a zatim za firmver. Svaki prolaz prikazuje svoje numerirane korake. Brisanje počinje čim dodirnete **Odaberi disk** i odaberete disk; nadogradnja bootloadera prvo prikazuje instaliranu i najnoviju verziju, a ništa se ne upisuje dok ne dodirnete **Instaliraj bootloader**. **Preskoči** ponovno instalira firmver bez njega.

Aplikacija čita `INFO_UF2.TXT` s odabranog diska da potvrdi da je to stvarno disk za ažuriranje uređaja i da prepozna ploču prije nego što išta upiše.

Za nadogradnju bootloadera aplikacija također čita instaliranu verziju bootloadera iz `INFO_UF2.TXT` i prikazuje je uz najnovije izdanje prije pisanja. Kad pokrenuti firmver ne javlja svoj bootloader, instalirana verzija se pojavi tek kad se uređaj ponovno pokrene u način ažuriranja. Ako se verzije podudaraju, bootloader ostaje kakav jest: dodirnite **Dalje** za ponovnu instalaciju firmvera. Inače odaberite **Instaliraj bootloader** za upisivanje ili **Preskoči** za ponovnu instalaciju firmvera bez promjene.

![Instalirani i najnoviji bootloader prije nego što se išta upiše](../../assets/screenshots/firmware_bootloader_review.png)

Na nRF52 aplikacija mora unaprijed znati koji Bluetooth stog vaš uređaj koristi prije nego što počne, jer ne može očitati bootloader dok se uređaj ne ponovno pokrene. Ako ne može potvrditi stog, odbija brisanje i upućuje vas na [Web Flasher](https://flasher.meshtastic.org). U Web Flasheru odabir pogrešnog Bluetooth stoga može ostaviti čvor oporativim samo uz hardverski programator.

Kad je disk čitljiv, način brisanja nRF52 uređaja ovisi o njegovom bootloaderu:

- **Noviji bootloaderi brišu se sami.** Bootloader koji u `INFO_UF2.TXT` javlja podršku za tvorničko brisanje (OTAFIX 2.4 i noviji) prihvaća jednu datoteku brisanja neovisnu o ploči. Bootloader sam briše postavke, kanale, ključeve i spremljeni popis čvorova, ostavlja instalirani firmver na mjestu i nakon sekunde-dvije se vraća kao disk za ažuriranje za datoteku firmvera. Na ovom putu nema izbora Bluetooth stoga koji bi se mogao pogrešno odabrati.
- **Stariji bootloaderi trebaju brisanje specifično za Bluetooth stog.** Na njima aplikacija piše mali program za brisanje prilagođen Bluetooth stogu vašeg uređaja, zatim ga pokreće preko serijskog porta. Ako disk javi drugačiji stog od očekivanog, aplikacija odbija umjesto da pogađa.

Put bira aplikacija prema onome što disk javlja; vi ga ne birate.

Kao i preko Bluetootha, **Nadogradi bootloader** pita koji bootloader instalirati (vidi niže) i što vratiti: **vašu vlastitu .uf2 datoteku** ili službeno izdanje, koje se upisuje tek kad ga odaberete, nakon upozorenja.

### Verzija bootloadera i nadogradnja preko Bluetootha

nRF52 čvor na firmveru koji javlja verziju svog bootloadera prikazuje je dok radi. Kartica uređaja na zaslonu firmvera tada prikazuje redak **Bootloader** s najnovijim izdanjem uz njega, na bilo kojoj vezi. Svi bootloaderi prije 2.6.0 javljaju istu vrijednost, pa oni pokazuju **Bootloader: stariji od 2.6.0**. Čvor koji ne javlja verziju ne prikazuje redak.

Zaslon nudi **Nadogradi bootloader** preko Bluetootha kad vrijedi sve ovo:

- čvor je povezan preko Bluetootha

Nakon dodirivanja gumba birate **koji bootloader** instalirati:

- **Najnovija verzija** (zadano). Ako ga uređaj već ima, ništa se ne upisuje.
- **Druga verzija**, uključujući starije, s popisa izdanja učitanog s interneta; preuzimanje se provjerava kontrolnim zbrojem.
- **Vlastita datoteka bootloadera**: `.zip` preko Bluetootha, `.uf2` preko USB-a.

Posljednji preuzeti paket bootloadera ostaje u aplikaciji: isti se može ponovno instalirati bez interneta, a popis verzija iz zadnjeg preuzimanja ostaje dostupan. Izvorni firmver se i dalje preuzima s interneta.

Na zaslonu ažuriranja **Spremljeni bootloaderi** čuva pakete za najviše 5 modela (jedna verzija po modelu) za mjesta bez interneta. Spremljeni paket koristi se automatski. Kad izađe novija verzija, **Ažuriraj** je preuzima za spremljene modele, **Zamijeni** mijenja model za drugi, a **Obriši** oslobađa mjesto. Donesite vlastitu datoteku firmvera.

Pri spremanju birate **model i verziju**. Kad izađe novija, zaslon ažuriranja pita želite li je preuzeti za sve spremljene modele, za jedan ili ne sada. **Bootloader ručno** (nRF52 ploča izrađena kod kuće ili bez poznatog modela) omogućuje odabir modela i verzije, jednokratno preuzimanje ili spremanje i instaliranje s vlastitom datotekom firmvera. Naziv modela tada se ne provjerava: pogrešan izbor može uređaj učiniti neupotrebljivim.

**nRF kabelom** (Android i računalo): uz nRF52 uređaj, povezan ili odabran s popisa, zaslon ažuriranja nudi **Ažuriraj bootloader** i **Obriši** (samo brisanje ili brisanje i instalacija firmvera). Aplikacija sama ponovno pokreće uređaj u način ažuriranja (povezan ili odabran s popisa priključaka); ako se disk ne pojavi, dvaput pritisnite RESET. Zatim odaberite disk. Preko Bluetootha bootloader se može instalirati i na uređaj odabran bez veze (**Ažuriraj bootloader**).

**Brisanje nRF52 preko Bluetootha (sve verzije).** Gumb **Obriši** radi i preko Bluetootha, također na iPhone/iPad i bez interneta: aplikacija šalje vlastiti mali program koji briše postavke, kanale, ključeve, popis čvorova i uparivanja na nRF52840, zatim instalira firmver ili ostavlja uređaj u načinu ažuriranja. Bootloader se ne dira; vanjska memorija se ne briše. Prije svakog brisanja (i kabelom) aplikacija pita drugi put i morate označiti kućicu. Nije isprobano na uređaju.

Ažuriranje: uređaj koji se ponovno pokrene tijekom upisivanja na disk više se ne prijavljuje kao greška; savjet je da tijekom ažuriranja bootloadera iskopčate USB. Kvaliteta zraka: indeksi VOC i NOx.

Do 5 službenih izdanja firmvera može se spremiti za terensku upotrebu pod zupčanikom na zaslonu ažuriranja; kabelom aplikacija nudi instalaciju firmvera nakon bootloadera.

Datoteke brisanja spremaju se uz bootloadere pod zupčanikom.

Zaslon ima jedan gumb **Ažuriraj bootloader**; odabir modela i verzije ručno otvara se iz njegova prozora (odmah preko Bluetootha). **Obriši** je zasivljen kad se ne može koristiti.

Preko Bluetootha gumb **Ažuriraj bootloader** sam ponovno pokreće uređaj u način ažuriranja (sve verzije).

Spremljeni bootloaderi otvaraju se iz **zupčanika** u gornjoj traci zaslona ažuriranja, uz bilo koji uređaj (i ESP32) ili bez uređaja.

**Upozorenje:** pogrešan, oštećen ili stariji bootloader može trajno onesposobiti uređaj. Druga verzija ili vlastita datoteka traže "Razumijem rizik". Aplikacija ne može provjeriti odgovara li vaša datoteka ploči.

Aplikacija također pita što instalirati nakon bootloadera: **vašu vlastitu OTA .zip datoteku** ili izvorno izdanje. Izvorno se instalira tek kad ga odaberete, nakon upozorenja da bi drugi firmver (npr. MT_SW_FIRMWARE) izgubio neke funkcije. Kad uređaj ima firmver noviji od službenih, nudi se samo vaša vlastita datoteka.

Prije početka iskopčajte USB kabel. Dok je kabel spojen, novi bootloader se pojavljuje kao disk za ažuriranje, a ne preko Bluetootha, pa aplikacija ne može poslati firmver.

Aplikacija šalje novi bootloader preko Bluetootha, zatim instalira vašu datoteku ili izvorno izdanje, jer pisanje bootloadera briše firmver. Cijela nadogradnja traje oko 10 minuta. Nakon toga redak **Bootloader** prikazuje najnovije izdanje.

Prije pisanja aplikacija provjerava preuzimanje i čita naziv ploče iz bootloadera. Ako paket ne prođe provjeru, ništa se ne upisuje. Preko Bluetootha nadogradnja radi samo na bootloaderu koji koristi Legacy DFU. Na bilo kojem drugom ažuriranje staje bez upisa, a aplikacija pokušava vratiti čvor na njegov firmver. Ako ostane u načinu ažuriranja, pogledajte [Ažuriranje zapelo](#ažuriranje-zapelo). Ako bootloader imenuje drugu ploču ili nijednu, ništa se ne upisuje i čvor se ponovno pokreće u svoj firmver.

Čvor koji se ne vrati preko Bluetootha nakon upisa bootloadera može se dovršiti na jedan od dva načina: instalirajte firmver s njegovog diska za ažuriranje preko USB-a ili ga iskopčajte, resetirajte i koristite **Nastavi ažuriranje firmvera** na kartici **Poveži**.

### Što radi nRF52 bootloader

Verzija 2.6.0 i novija Meshtastic nRF52 Bootloadera radi sljedeće dok je disk za ažuriranje aktivan.

- **Sigurnosna kopija.** `CURRENT.UF2` na disku je kopija instaliranog firmvera. Kopirajte ga za sigurnosnu kopiju ili ga vratite na disk za ponovnu instalaciju.
- **Zaslon.** Na čvoru sa zaslonom naslov glasi BOOTLOADER, ERASE, WRONG FILE ili NO FIRMWARE, a traka napretka prikazuje kopiranje.
- **Izvješće o grešci.** Nakon greške bootloader je jednom bilježi, a aplikacija pri prvom čitanju diska tijekom USB ažuriranja prikazuje **Bootloader je prijavio grešku:** s vrijednostima `id`, `pc` i `info`.
- **Pogrešna datoteka.** Datoteka firmvera koju ploča ne može primiti odbija se kao WRONG FILE.
- **Prekinuto kopiranje.** Ako se kabel izvuče usred kopiranja, čvor nema firmver. Ponovno ga spojite i kopirajte firmver još jednom.
- **Mirovanje.** Nakon 6 minuta bez aktivnosti ažuriranja, čvor s firmverom ga pokreće. Čvor bez firmvera čeka dalje.
- **Ploče s jednim gumbom.** T1000-E i MeshTracker X1 nemaju gumb za resetiranje. Držite gumb oko 3 sekunde dok se čvor pali da uđe u način ažuriranja. Za izlaz bez kopiranja datoteke izbacite disk s računala. USB ažuriranje u aplikaciji ne treba gumb.

### Ostale mogućnosti upisivanja

Za oporavak ili kad nisu dostupni ni OTA ni USB u aplikaciji:
- Koristite [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Ili [Meshtastic CLI alat](https://meshtastic.org/docs/getting-started/flashing-firmware) na računalu

## Kanali izdanja

| Kanal | Opis |
|---------|-------------|
| Stabilno | Preporučeno za većinu korisnika; testirana izdanja |
| Alfa | Pregledna izdanja; mogu sadržavati greške |
| Lokalna datoteka | Upišite datoteku firmvera koju sami odaberete, umjesto preuzetog izdanja. Gumb glasi **Odaberi lokalnu datoteku**, a aplikacija traži potvrdu naziva datoteke prije upisivanja |

## Popis provjere prije ažuriranja

Prije ažuriranja:
- [ ] Baterija iznad 50%, preporučeno. Aplikacija sama odbija pokrenuti ažuriranje tek kad čvor javi 10% ili manje
- [ ] Stabilna veza načinom kojim ažurirate: Bluetooth, Wi-Fi ili USB
- [ ] Zapišite trenutne postavke (mogu se resetirati pri promjenama glavne verzije)
- [ ] Provjerite bilješke o izdanju zbog promjena koje ruše kompatibilnost
- [ ] Ažurirajte samu MT_SW aplikaciju prije ili uz ažuriranje firmvera, radi kompatibilnosti

## Nakon ažuriranja

Nakon što se firmver upiše, aplikacija provjerava ažuriranje i čeka da se uređaj vrati na mrežu:

![Ponovno pokretanje uređaja dok aplikacija čeka da se ponovno poveže](../../assets/screenshots/firmware_verifying.png)

Kad ažuriranje uspije:
- Čvor se sam ponovno pokreće
- Bluetooth veza se ponovno uspostavlja
- Provjerite jesu li postavke netaknute
- Potvrdite novu verziju na kartici uređaja na vrhu zaslona Ažuriranje firmvera — prikazana je i na stranici detalja čvora i na zaslonu Veze

![Uspjeh ažuriranja firmvera](../../assets/screenshots/firmware_success.png)

## Rješavanje problema

### Ažuriranje zapelo

Ako se ažuriranje čini zamrznutim:
- Pričekajte minutu. Nakon upisivanja slike aplikacija čeka do **60 sekundi** da se čvor vrati i javi svoju novu verziju, pa je pauza u koraku provjere normalna.
- Ako je i nakon toga zapelo, isključite i ponovno uključite čvor.
- Pokušajte ažuriranje ponovno.

Poruka **Istek vremena provjere. Uređaj se nije vratio na vrijeme.** znači da je slika upisana, ali se čvor nije vratio u tom roku. **Pokušaj ponovno** čeka čvor ponovno bez ičega upisivanja, a **Gotovo** zatvara zaslon. Ako se čvor i dalje ne vrati, isključite ga i ponovno uključite, zatim ponovno otvorite zaslon Ažuriranje firmvera i provjerite verziju na kartici uređaja prije ponovnog pokretanja ažuriranja.

### Ažuriranje nije završilo

Kad se ažuriranje zaustavi, zaslon piše **Ažuriranje nije završilo** s onim što slijedi. Ako je jedino objašnjenje tehnička greška, zaslon kaže da se ažuriranje zaustavilo prije kraja, a **Detalji** prikazuju tu grešku. **Pokušaj ponovno** ponovno provjerava čvor; kad je Bluetooth ažuriranje ostavilo čvor kako čeka u načinu ažuriranja, zaslon umjesto toga nudi oporavak.

![Greška ažuriranja firmvera](../../assets/screenshots/firmware_error.png)

### Uređaj nije ušao u način ažuriranja

nRF52 uređaj s bootloaderom starijim od 2.6.0 često se odmah vrati u svoj firmver kad ga Bluetooth ažuriranje zamoli da ostane u načinu ažuriranja. Zaslon to kaže kad vrijedi sve ovo: uređaj je prihvatio zahtjev za ponovno pokretanje iz Bluetooth ažuriranja, nijedno naknadno traženje ga nije pronašlo u načinu ažuriranja, njegov bootloader je stariji od 2.6.0 ili nije javljen, a aplikacija ima noviji bootloader za tu ploču. Ažurirajte bootloader preko USB-a, zatim ponovno pokušajte Bluetooth ažuriranje: na Androidu uređaj spojite na aplikaciju kabelom i dodirnite **Nadogradi bootloader** na **Ažuriranjima firmvera**; s računala slijedite [Ažuriranje nRF52 bootloadera](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), otvara ga vodič **Saznaj više**. Ako je bootloader već najnoviji, zaboravite uređaj u Bluetooth postavkama telefona, ponovno ga upari i pokušajte ponovno: zastarjelo uparivanje također ga može spriječiti da uđe u način ažuriranja.

### Uređaj se ne pokreće nakon ažuriranja

Bluetooth ažuriranje koje stane na pola može ostaviti čvor kako čeka u načinu bootloadera. Dok je aplikacija odspojena, kartica **Poveži** tada prikazuje karticu **Dovrši ažuriranje** s imenom čvora. Dodirnite **Nastavi ažuriranje firmvera** i držite čvor blizu da ga aplikacija može ponovno upisati, ili zatvorite karticu ako se ažuriranje ne može dovršiti s telefona.

Ako vam je aplikacija javila da Bluetooth ažuriranje nije moglo biti dovršeno, slijedite uputu koju je dala: spojite čvor preko USB-a i spremite firmver na njegov disk za ažuriranje. Serijski DFU alat kao što je `adafruit-nrfutil` također radi s računala. Standardni nRF bootloader ne može pouzdano dovršiti prekinuto ažuriranje bežičnim putem.

Na Meshtastic nRF52 Bootloaderu 2.6.0 i novijem prekinuto Bluetooth ažuriranje može krenuti ispočetka, a mjesto na kojem čvor čeka ovisi o napajanju:

- Na bateriji čeka Bluetooth ažuriranje, pa ga **Nastavi ažuriranje firmvera** može doseći.
- Priključen na računalo prikazuje NO FIRMWARE i pojavljuje se kao disk za ažuriranje, a ne preko Bluetootha. Kopirajte `.uf2` firmver za svoju ploču na disk ili koristite [Web Flasher](https://flasher.meshtastic.org). Iskopčajte ga za nastavak preko Bluetootha. USB ažuriranje aplikacije ovdje ne može započeti.

Inače, ako se čvor ne pokreće:
1. Pokušajte spojiti se preko USB-a na računalo
2. Koristite web flasher u načinu oporavka/DFU
3. Upišite poznatu ispravnu verziju firmvera
4. Provjerite Discord izvornog projekta za korake oporavka specifične za uređaj

### Upozorenja o kompatibilnosti

Pri povezivanju aplikacija uspoređuje firmver čvora s dva praga i drugačije reagira na svaki:

| Verzija firmvera | Što vidite | Što se događa |
|---|---|---|
| Ispod **2.3.15** | **Potrebno ažuriranje firmvera.** | Aplikacija se odspaja od čvora. Ne radi s tako starim firmverom. |
| Od **2.3.15** do, uključujući, ali ne i **2.5.14** | **Potrebno ažuriranje firmvera** | Čvor ostaje povezan, ali dijaloški okvir blokira ostatak aplikacije dok se firmver ne ažurira. Navodi instaliranu, minimalnu i najnoviju stabilnu verziju. **Ažuriraj firmver** otvara zaslon Ažuriranje firmvera; **Odspoji** odspaja čvor. |
| **2.5.14** ili novija | Ništa | — |

Niz verzije koji aplikacija ne može pročitati se zanemaruje umjesto da se tretira kao prestar, pa privremeno čitanje nikad ne odspaja ispravan čvor.

## Srodne teme

- [Veze](connections) — ponovno povezivanje nakon ažuriranja firmvera
- [Vodič za upisivanje firmvera](https://meshtastic.org/docs/getting-started/flashing-firmware) — potpuni vodič za upisivanje firmvera na meshtastic.org
- [Podržani uređaji](https://meshtastic.org/docs/hardware/devices) — provjera kompatibilnosti firmvera po uređaju
- [FAQ](https://meshtastic.org/docs/faq/) — česta pitanja na meshtastic.org
