---
title: Otkrivanje lokalne mreže
parent: Korisnički priručnik
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Otkrivanje lokalne mreže

Alati za otkrivanje pomažu Vam razumjeti **kako** je Vaša mreža povezana — koji čvorovi mogu čuti jedni druge, kojim putanjama idu poruke i gdje postoje uska grla ili slabe veze.

Aplikacija nudi dva komplementarna pristupa:

- **Otkrivanje lokalne mreže (Skener)** — automatski način koji povezani čvor prebacuje kroz različite LoRa presetove, osluškuje na svakom i rangira koji preset najbolje radi na Vašoj lokaciji.
- **Ručno istraživanje** — praćenje rute, Informacije o susjedima i popis čvorova, koje možete koristiti u bilo kojem trenutku za ispitivanje određenih putanja i topologije.

## Otkrivanje lokalne mreže (Skener)

Otkrivanje lokalne mreže je zaseban način skeniranja koji pomaže pronaći najbolji LoRa modemski preset za Vašu lokaciju i vidjeti koji su čvorovi aktivni na svakom presetu. Povezani čvor prebacuje kroz jedan ili više presetova koje odaberete, zadržava se na svakom — osluškuje zadano vrijeme — da prikupi pakete, zatim analizira i rangira rezultate.

Povežite čvor, pa otvorite **Postavke → Napredno → Otkrivanje lokalne mreže**. Na Androidu se odjeljak **Napredno** pojavljuje samo za lokalno povezan čvor, nikad pri daljinskoj administraciji, i ostaje sivo dok aplikacija ne završi čitanje konfiguracije čvora. Na upravljanom uređaju njegove stavke su onemogućene, osim **Ploče za otklanjanje grešaka**, koja čita lokalne dnevnike aplikacije i ostaje dostupna. Na računalu Otkrivanje lokalne mreže ima vlastitu stavku na zaslonu Postavke, bez takvog ograničenja.

Otkrivanje mijenja LoRa postavke Vašeg čvora dok skenira, a zatim vraća Vašu izvornu konfiguraciju kad završi.

Svaki preset se skenira na javnoj mreži: zadani frekvencijski slot za taj preset, dekodiran zadanim javnim kanalom. Ako Vaš čvor koristi prilagođeni frekvencijski slot, skeniranje koristi zadani slot, a Vaš slot vraća kad završi. Ako Vaš primarni kanal ima prilagođeni naziv ili ključ, skeniranje ga prije prve promjene preseta prebacuje na zadani javni kanal, a Vaš kanal vraća kad skeniranje završi — bilo da se dovrši, da ga zaustavite ili da ne uspije. Promjene kanala ne ponovno pokreću čvor, pa se to događa odmah na početku i na kraju skeniranja.

### Postavljanje skeniranja

Prije pokretanja podesite ove kontrole:

| Kontrola | Opis |
|---------|-------------|
| **LoRa presetovi** | Odaberite jedan ili više presetova za skeniranje. Otkrivanje se redom zadržava na svakom odabranom presetu. |
| **Vrijeme zadržavanja** | Vrijeme osluškivanja na svakom presetu. Odaberite između 1, 5, 15, 30, 45, 60, 90, 120 ili 180 minuta. Dulje zadržavanje prikuplja više paketa i daje jasniju sliku, ali traje duže. |
| **Zaslon ostaje budan** | Održava zaslon uključenim za vrijeme skeniranja. Samo skeniranje drži zaključavanje CPU-a tijekom cijelog trajanja i prikazuje obavijest **Skeniranje LoRa presetova…**, pa nastavlja prikupljati podatke s isključenim zaslonom ili kad je aplikacija u pozadini. |

Gumb **Pokreni skeniranje** ostaje onemogućen — s objašnjenjem zašto — dok skeniranje ne može započeti. Uobičajeni razlozi zbog kojih je onemogućen:

- Čvor **nije povezan**.
- Za skeniranje **nije odabran nijedan preset**.
- Odabrani preset koristi **2,4 GHz**, što Vaš hardver ne podržava.

### Stanje u stvarnom vremenu

Dok skeniranje traje, Otkrivanje prikazuje svoju trenutačnu fazu:

| Faza | Što se događa |
|-------|------------------|
| **Pripremanje skeniranja** | Spremanje Vaše trenutačne LoRa konfiguracije i primarnog kanala te priprema za skeniranje. |
| **Prelazak na \<preset\>** | Prebacivanje čvora na sljedeći preset za ispitivanje. |
| **Ponovno povezivanje na \<preset\>** | Ponovno uspostavljanje veze nakon promjene preseta. |
| **Zadržavanje na \<preset\>** | Osluškivanje trenutačnog preseta za prikupljanje paketa, s odbrojavanjem do sljedećeg koraka. |
| **Analiza rezultata** | Obrada prikupljenih paketa i rangiranje presetova. |
| **Vraćanje početnog preseta** | Vraćanje Vaše izvorne LoRa konfiguracije. |
| **Otkazivanje skeniranja** | Dodirnuli ste **Zaustavi skeniranje**; djelomični rezultati se spremaju prije vraćanja izvornog preseta. |
| **Skeniranje nije uspjelo: \<razlog\>** | Skeniranje se nije moglo nastaviti — najčešće zato što se čvor nije vratio u roku od minute nakon promjene preseta. Dosad prikupljeni rezultati se spremaju, a izvorni preset se automatski vraća. |

![Odbrojavanje zadržavanja koje pokazuje preostalo vrijeme na trenutačnom presetu](../../assets/screenshots/discovery_dwell_progress.png)

Ako je skeniranje prekinuto — aplikacija je zatvorena ili čvor nestane — aplikacija vraća Vaš izvorni preset i primarni kanal sljedeći put kad se ponovno poveže s tim čvorom i to Vam javlja. Ponovno povežite isti čvor da se to dogodi; dok to ne učinite, čvor ostaje na presetu i kanalu na koje ga je skeniranje ostavilo.

### Čitanje rezultata

Kad skeniranje završi, Otkrivanje prikazuje karticu rezultata za svaki preset koji je ispitalo, plus ukupni sažetak.

![Kartica rezultata po presetu s rangiranjem i prikupljenim mjerenjima](../../assets/screenshots/discovery_preset_result.png)

Mjerenja uključuju:

| Mjerenje | Što Vam govori |
|--------|-------------------|
| RF zdravlje | Ukupna kvaliteta radijskog okruženja na tom presetu. |
| Iskorištenost kanala | Koliko su eteri bili zauzeti tijekom zadržavanja. |
| Vrijeme u zraku | Zabilježeno vrijeme odašiljanja. |
| Izravni naspram proslijeđenih čvorova | Koliko je čvorova mreže čuto izravno, a koliko preko posrednika. |
| Loši / duplicirani paketi | Brojevi oštećenih i ponovljenih paketa, što ukazuje na zagušenje ili smetnje. |

Dodatne mogućnosti dostupne iz rezultata:

- **Povijest skeniranja** — spremljene sesije kojima se možete vratiti; pregled ili brisanje prošlih skeniranja.
- **Karta otkrivanja** — karta čvorova pronađenih tijekom skeniranja.
- **Izvoz izvještaja** — izvoz izvještaja kao PDF na Androidu ili kao tekst na drugim platformama.

Na verzijama za **Google Play** Otkrivanje može napraviti sažetak rezultata umjetnom inteligencijom na samom uređaju (Gemini Nano). FOSS verzije uvijek koriste algoritamski sažetak, jer ta izvedba izostavlja vlasničku ovisnost ML Kit, pa svaka verzija daje razumljivo tumačenje skeniranja.

## Mesh Beacon

Mesh Beacon omogućuje čvorovima da pozovu druge da se pridruže njihovoj mreži. Čvor koji emitira svjetionik povremeno šalje poziv — uz izborno oglašavanje kanala, regije i modemskog preseta — koji mogu čuti obližnji čvorovi čak i prije nego podijele konfiguraciju.

Postavlja se pod **Postavke → Konfiguracija modula → Mesh Beacon**. Stavka se pojavljuje samo na čvorovima s firmwareom 2.8.0 ili novijim. Redak **Regija** samo za čitanje na vrhu zaslona prikazuje regiju koju svjetionik oglašava: ta regija i preset su uvijek oni koje sam čvor koristi, pa svjetionik ne može nikoga pozvati na postavke koje Vaš čvor ne koristi.

- **Slušaj svjetionike** — primanje poziva koje emitiraju drugi čvorovi.
- **Emitiraj svjetionik** — povremeno oglašava ovu mrežu obližnjim čvorovima, uz izbornu **Poruku** do 60 bajtova, **Interval emitiranja** odabran među fiksnim intervalima od 1 do 72 sata i **Ponuđeni kanal** odabran među kanalima Vašeg čvora. Ponuđeni kanal je obavezan i zadano je Vaš primarni kanal. Pri daljinskoj administraciji izbornik nudi samo primarni kanal.
- **Ciljevi emitiranja** — mjesta na kojima svjetionik zapravo odašilje. Popis uvijek sadrži barem jedan redak: prvi je sam odašiljaj svjetionika, a ne dodatni. Svaki redak bira **Kanal** i **Preset za odašiljanje**. **Dodaj cilj** dodaje redak, a **Ukloni cilj** briše jedan — uklanjanje zadnjeg retka zamjenjuje ga novim zadanim, umjesto da isprazni popis.

Dva uvjeta blokiraju postavljanje svjetionika:

- **Čvor nema postavljenu regiju.** Zaslon ne prikazuje ništa osim *Postavite regiju svog uređaja prije postavljanja svjetionika.* Najprije postavite regiju na **Postavke → LoRa**.
- **Čvor koristi prilagođene LoRa postavke.** Svjetionik oglašava modemski preset kojem se drugi mogu pridružiti, pa čvor s isključenim **Koristi preset** nema standardni preset za ponuditi. U tom stanju **Emitiraj svjetionik** se može isključiti, ali ne i uključiti, a postavke emitiranja su samo za čitanje. Slušanje svjetionika nije pogođeno.

Primljeni pozivi pojavljuju se kao kartice **Pozivi mreže** na zaslonu Otkrivanje. Svaka kartica prikazuje poruku pošiljatelja uz ponuđeni kanal, regiju, preset i kvalitetu signala, s ovim radnjama:

- **Pridruži se** — prebacuje na ponuđeni kanal i preset (ponovno podešava čvor i ponovno ga pokreće). Kad se ponuda podudara s Vašim trenutačnim frekvencijskim slotom, radnja **Dodaj kanal** dodaje ga bez ponovnog pokretanja.
- **Otkrij** — pokreće skeniranje Otkrivanja s ponuđenim presetom da možete pregledati tu mrežu prije pridruživanja (prikazuje se samo kad svjetionik nudi preset).
- **Odbaci** — zanemari poziv.

Kanali koje oglašavaju svjetionici također se pojavljuju u postavci skeniranja kao **Kanali svjetionika** — odaberite jedan da ga uključite kao cilj skeniranja.

Poziv za mrežu na kojoj je Vaš čvor već je potisnut: nema kartice, nema obavijesti i nema stavke **Kanali svjetionika**. Kanal se smatra onim koji već imate samo kad se i naziv i ključ podudaraju s kanalom na Vašem čvoru — isti naziv s drugim ključem znači drugu mrežu, pa Vam takav poziv i dalje stiže.

## Ručno istraživanje

Sljedeći alati dostupni su u bilo kojem trenutku s popisa čvorova i zaslona pojedinosti čvora. Koristite ih za ispitivanje određenih putanja i izradu slike topologije, uz puno skeniranje ili umjesto njega.

### Praćenje rute

Praćenje rute pokazuje točnu putanju koju poruka prolazi od Vašeg čvora do bilo kojeg drugog čvora u mreži, pa je to prvi alat koji treba posegnuti kad tražite grešku u povezivanju.

#### Pokretanje praćenja rute

1. Idite na **Čvorovi** i dodirnite čvor koji želite pratiti.
2. Na zaslonu pojedinosti čvora pronađite **Praćenje rute** u odjeljku **Telemetrija** i dodirnite njegov gumb za zahtjev. Kad stigne rezultat, drugi gumb u istom retku otvara dnevnik praćenja rute, gdje je svaki skok naveden uz svoju kvalitetu signala.

#### Čitanje rezultata

Rezultat praćenja rute izgleda ovako:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Svaki redak `⇊` između dva čvora je jedan posrednički skok, a SNR na tom retku je kvaliteta samo tog segmenta. Aplikacija ga boji prema granici demodulacije preseta koji se koristi, a ne prema fiksnom broju: zeleno iznad granice, žuto unutar 5,5 dB ispod nje, narančasto unutar 7,5 dB, a crveno dalje od toga. Granica je −7,5 dB na Short Fast i poboljšava se za 2,5 dB po koraku faktora raspršenja, pa je −17,5 dB na Long Fast — isti SNR se čita drukčije na različitim presetima. Pogledajte [Mjerač signala](signal-meter). Zahtjev koji dobije i odgovor dodaje drugi blok pod **Ruta praćena natrag do nas:**.

| Na što pripaziti | Što to znači |
|------------------|---------------|
| Svi skokovi pokazuju dobar SNR (zeleno) | Zdrava putanja — poruke pouzdano idu |
| Jedan skok pokazuje loš SNR (narančasto ili crveno) | Slaba veza — taj segment posrednika je krhak |
| Mnogo skokova (4+) | Duga putanja — razmislite o premještanju čvora da je skratite |
| Drugačija putanja pri ponovnom pokušaju | Mreža se prilagođava — postoji više ruta, što je znak redundancije |

Pokrenite praćenje rute nekoliko puta u razmaku od nekoliko minuta, čekajući 10-sekundno čekanje između zahtjeva. Ako se putanja mijenja, Vaša mreža ima redundantne rute, što je znak dobro povezane mreže. Posrednik koji se nije zabilježio u ruti prikazuje se kao **Nepoznat skok**.

#### Rješavanje problema s praćenjem rute

- **Nema odgovora** — praćenje rute nije dobilo ništa natrag. Ciljni čvor može biti nedostupan, izvan dometa ili na drugom kanalu. Provjerite dijele li oba čvora barem jedan kanal s istim ključem šifriranja.
- **Ograničeno brzinom** — Vaš čvor je odbio zahtjev jer šalje jedno praćenje rute svakih 10 sekundi. Prsten na gumbu za praćenje rute odbrojava do sljedećeg dopuštenog zahtjeva.
- **Praćenje rute istječe** — putanja može biti predugačka (premašuje ograničenje skokova) ili je posrednički čvor zagušen. Pokušajte povećati ograničenje skokova u **Postavke → LoRa**.
- **Ne mogu prikazati kartu praćenja rute jer početni ili odredišni čvor nema podatke o položaju** — putanja je praćena, ali jedan kraj nikad nije dijelio položaj.
- **Asimetrične putanje** — praćenje rute od A→B može ići drugom putanjom nego B→A. To je normalno — širenje radijskih valova nije uvijek simetrično.

### Informacije o susjedima

Modul Informacije o susjedima omogućuje svakom čvoru da emitira popis čvorova koje može **izravno čuti** (jedan skok). Kad više čvorova dijeli svoje popise susjeda, možete složiti kartu topologije cijele mreže.

#### Uključivanje Informacija o susjedima

1. Idite na **Postavke → Konfiguracija modula → Informacije o susjedima**.
2. Uključite modul.
3. Postavite **Interval ažuriranja**. Aplikacija prihvaća što god upišete; firmware primjenjuje vlastiti najmanji iznos i resetira vrijednost koja je ispod njega.
4. Uključite **Odašiljanje preko LoRa-e**. Bez toga, Vaš popis susjeda ide samo na MQTT i u ovu aplikaciju, nikad zrakom.

Kad je uključen i odašilje preko LoRa-e, Vaš čvor povremeno emitira svoj popis susjeda. Drugi čvorovi s uključenim Informacijama o susjedima rade isto.

#### Pregled podataka o susjedima

- Otvorite zaslon pojedinosti čvora i pronađite **Informacije o susjedima** u odjeljku **Telemetrija**. Redak se pojavljuje kad aplikacija primi popis susjeda tog čvora, ili dok je modul Informacije o susjedima uključen za Vaš povezani čvor. Njegov gumb za zahtjev traži od čvora svjež popis i pojavljuje se samo dok Vaš povezani čvor ima uključen modul, jer firmware briše informacije o susjedima s čvora koji ih ima isključene. Njegov gumb za dnevnik otvara [dnevnik Informacija o susjedima](node-metrics#informacije-o-susjedima) čvora.
- Svaki unos susjeda prikazuje čvor koji je čut izravno i njegovu kvalitetu signala.
- Spojite podatke o susjedima s više čvorova da razumijete cijelu topologiju mreže.

> ℹ️ **Napomena:** Informacije o susjedima povećavaju potrošnju vremena u zraku, jer svaki omogućeni čvor povremeno emitira svoj popis susjeda. Firmware zbog toga ne prihvaća interval kraći od 14400 sekundi (4 sata); na zauzetim mrežama ostavite zadanih 21600 sekundi ili ga još povećajte.

### Popis čvorova kao alat za otkrivanje

Filtriranje i razvrstavanje na popisu čvorova čine ga zasebnim alatom za otkrivanje.

#### Pronalaženje novih čvorova

- Razvrstajte po **Zadnje čuti** da najaktivniji nedavni čvorovi budu na vrhu.
- Uključite **Uključi nepoznate** da vidite čvorove koji su se pojavili u mreži, ali još nisu poslali korisničke podatke — to su često čvorovi koji su tek uključeni.

#### Procjena povezanosti

- Razvrstajte po **Skokovi** da vidite koji su čvorovi izravno dostupni (0 skokova), a koji se prosljeđuju.
- Razvrstajte po **Udaljenost** da pronađete obližnje čvorove i provjerite jesu li dostupni.
- Koristite **Isključi MQTT** da se usredotočite na čvorove dostupne preko LoRa-e (a ne preko internetskog mosta).

#### Revizija infrastrukture

- Isključite **Isključi infrastrukturu** da vidite čvorove Router, Router Late i Client Base.
- Provjerite njihovu kvalitetu signala i vrijeme zadnjeg javljanja da potvrdite da su Vaši infrastrukturni čvorovi zdravi.

Pogledajte [Čvorovi](nodes) za sve pojedinosti o mogućnostima filtriranja i razvrstavanja.

## Savjeti za istraživanje mreže

- **Počnite s praćenjem rute** — daje Vam trenutačne, upotrebljive informacije o određenoj putanji.
- **Uključite Informacije o susjedima na ključnim čvorovima** — osobito na routerima, da izgradite sliku okosnice.
- **Pogledajte kartu** — položaji čvorova na [karti](map-and-waypoints) zajedno s podacima o signalu pomažu razumjeti zašto su neke veze jake, a druge slabe.
- **Uspoređujte signal kroz vrijeme** — koristite vodič [Mjerač signala](signal-meter) za ispravno tumačenje vrijednosti SNR-a i RSSI-ja.

## Povezane teme

- [Čvorovi](nodes) — popis čvorova koji se popunjava ovim skeniranjima
- [Karta i točke](map-and-waypoints) — prikaz otkrivenih čvorova na karti
- [Mjerač signala](signal-meter) — tumačenje SNR-a i RSSI-ja koje prijavljuje skeniranje
- [Postavke — Moduli i administracija](settings-module-admin) — postavljanje modula Mesh Beacon i Informacije o susjedima
- [Poruke i kanali](messages-and-channels) — pridružite se mreži koju ste pronašli i počnite razgovarati
