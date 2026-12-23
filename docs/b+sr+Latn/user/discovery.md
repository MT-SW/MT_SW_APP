---
title: Lokalno otkrivanje mreže
parent: Uputstvo za korisnika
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

# Lokalno otkrivanje mreže

Alatke za otkrivanje pomažu vam da razumete **kako** je vaša mreža povezana — koji čvorovi mogu da čuju jedni druge, kojim putevima idu poruke i gde su uska grla ili slabe veze.

Aplikacija nudi dva dopunska pristupa:

- **Lokalno otkrivanje mreže (skener)** — automatski režim koji redom prebacuje vaš povezani čvor kroz različite LoRa predsete, sluša na svakom i rangira koji predset najbolje radi na vašoj lokaciji.
- **Ručno istraživanje** — trasiranje putanje, podaci o susedima i spisak čvorova, koje možete koristiti u bilo kom trenutku da biste ispitali posebne putanje i topologiju.

## Lokalno otkrivanje mreže (skener)

Lokalno otkrivanje mreže je poseban režim skeniranja koji vam pomaže da nađete najbolji LoRa predset modema za vašu lokaciju i vidite koje su čvorovi aktivni na svakom predsetu. Redom prebacuje vaš povezani čvor kroz jedan ili više predseta koje izaberete, zadržava se na svakom — sluša određeno vreme — da prikupi pakete, pa analizira i rangira rezultate.

Povežite svoj čvor, pa otvorite **Podešavanja → Napredno → Lokalno otkrivanje mreže**. Na Android-u odeljak **Napredno** se pojavljuje samo za lokalno povezan čvor, nikad preko daljinske administracije, i ostaje siv dok aplikacija ne završi sa čitanjem podešavanja čvora. Na upravljanom uređaju njegove stavke su onemogućene, osim **Panela za otklanjanje grešaka**, koji čita dnevnike same aplikacije i ostaje dostupan. Na računaru Lokalno otkrivanje mreže ima sopstvenu stavku na ekranu Podešavanja, bez takve prepreke.

Otkrivanje menja LoRa podešavanja vašeg čvora dok skenira, pa vraća prvobitnu konfiguraciju kad završi.

Svaki predset skenira se na javnoj mreži: podrazumevani frekvencijski slot za taj predset, dekodiran podrazumevanim javnim kanalom. Ako vaš čvor koristi prilagođeni frekvencijski slot, skeniranje koristi podrazumevani slot i vraća vaš slot kad završi. Ako osnovni kanal ima prilagođeni naziv ili ključ, skeniranje ga prebacuje na podrazumevani javni kanal pre prve promene predseta i vraća vaš kanal kad skeniranje završi, bilo da se završi, da ga zaustavite ili da ne uspe. Promene kanala ne pokreću ponovo čvor, pa se to dešava odmah na početku i na kraju skeniranja.

### Podešavanje skeniranja

Pre pokretanja podesite ove kontrole:

| Kontrola | Opis |
|---------|-------------|
| **LoRa predseti** | Izaberite jedan ili više predseta za skeniranje. Otkrivanje se redom zadržava na svakom izabranom predsetu. |
| **Vreme zadržavanja** | Koliko se sluša na svakom predsetu. Izaberite od 1, 5, 15, 30, 45, 60, 90, 120 ili 180 minuta. Duža zadržavanja prikupe više paketa i daju jasniju sliku, ali traju duže. |
| **Drži ekran budnim** | Drži ekran upaljenim za vreme skeniranja. Samo skeniranje drži buđenje procesora tokom celog trajanja i prikazuje obaveštenje **Skeniranje LoRa predseta…**, pa nastavlja da prikuplja sa ugašenim ekranom ili aplikacijom u pozadini. |

Dugme **Pokreni skeniranje** ostaje onemogućeno — s objašnjenjem zašto — dok skeniranje ne može da počne. Uobičajeni razlozi za onemogućenost:

- Čvor **nije povezan**.
- Nije izabran **nijedan predset** za skeniranje.
- Izabrani predset koristi **2,4 GHz**, što vaš hardver ne podržava.

### Napredak u živo

Dok skeniranje radi, otkrivanje prikazuje svoj trenutni korak:

| Korak | Šta se dešava |
|-------|------------------|
| **Priprema skeniranja** | Čuva se vaša trenutna LoRa konfiguracija i osnovni kanal, i priprema se skeniranje. |
| **Prebacivanje na \<predset\>** | Čvor se prebacuje na sledeći predset za ispitivanje. |
| **Ponovno povezivanje na \<predset\>** | Ponovo se uspostavlja veza posle promene predseta. |
| **Zadržavanje na \<predsetu\>** | Sluša se na trenutnom predsetu da bi se prikupili paketi, uz odbrojavanje do sledećeg koraka. |
| **Analiza rezultata** | Obrađuju se prikupljeni paketi i rangiraju predseti. |
| **Vraćanje početnog predseta** | Vaša prvobitna LoRa konfiguracija se vraća. |
| **Otkazivanje skeniranja** | Dodirnuli ste **Zaustavi skeniranje**; delimični rezultati se čuvaju pre vraćanja prvobitnog predseta. |
| **Skeniranje nije uspelo: \<razlog\>** | Skeniranje ne može da se nastavi — najčešće zato što se čvor nije vratio u roku od minuta posle promene predseta. Rezultati prikupljeni do tada se čuvaju, a prvobitni predset se automatski vraća. |

![Odbrojavanje zadržavanja koje prikazuje preostalo vreme na trenutnom predsetu](../../assets/screenshots/discovery_dwell_progress.png)

Ako se skeniranje prekine — aplikacija je zatvorena ili čvor nestane — aplikacija vraća vaš prvobitni predset i osnovni kanal sledeći put kad se poveže sa tim čvorom, i javlja vam da je to uradila. Povežite isti čvor da bi se to dogodilo; dok to ne uradite, čvor ostaje na predsetu i kanalu na kojima ga je skeniranje ostavilo.

### Čitanje rezultata

Kad skeniranje završi, otkrivanje prikazuje karticu rezultata po predsetu za svaki predset koji je ispitalo, plus ukupan pregled.

![Kartica rezultata po predsetu sa rangom i prikupljenim metrikama](../../assets/screenshots/discovery_preset_result.png)

Metrike uključuju:

| Metrika | Šta vam govori |
|--------|-------------------|
| RF zdravlje | Ukupan kvalitet radio-okruženja na tom predsetu. |
| Iskorišćenost kanala | Koliko su vazdušni talasi bili zauzeti za vreme zadržavanja. |
| Vreme prenosa | Primećeno vreme slanja. |
| Direktni naspram prosleđenih čvorova | Koliko je čvorova mreže čuto direktno, a koliko preko releja. |
| Loši / duplikat paketi | Brojevi oštećenih i ponavljanih paketa, što ukazuje na gužvu ili smetnje. |

Dodatne funkcije dostupne iz rezultata:

- **Istorija skeniranja** — sačuvane sesije na koje možete da se vratite; pregledajte ili obrišite prethodna skeniranja.
- **Mapa otkrivanja** — mapa čvorova pronađenih tokom skeniranja.
- **Izvoz izveštaja** — izvezite izveštaj kao PDF na Android-u, ili kao tekst na drugim platformama.

Na verzijama za **Google Play** otkrivanje može napraviti AI rezime vaših rezultata na uređaju (Gemini Nano). FOSS verzije uvek koriste algoritamski rezime, jer ta varijanta izostavlja vlasničku zavisnost ML Kit, pa svaka verzija daje čitljivo tumačenje skeniranja.

## Mesh Beacon

Mesh Beacon omogućava čvorovima da pozivaju druge da se pridruže svojoj mreži. Čvor koji emituje poziv periodično šalje pozivnicu — po želji oglašavajući kanal, region i predset modema — koju obližnji čvorovi mogu da čuju čak i pre nego što dele podešavanje.

Podešavate ga na **Podešavanja → Konfiguracija modula → Mesh Beacon**. Stavka se pojavljuje samo na čvorovima sa firmverom 2.8.0 ili novijim. Polje **Region**, samo za čitanje, na vrhu ekrana pokazuje region koji poziv oglašava: taj region i predset su uvek oni koje sam čvor koristi, pa poziv ne može nikoga pozvati na podešavanja koja vaš čvor ne koristi.

- **Slušaj pozive** — prima pozivnice koje emituju drugi čvorovi.
- **Emituj poziv** — periodično oglašava ovu mrežu obližnjim čvorovima, uz izbornu **Poruku** do 60 bajtova, **Interval emitovanja** izabran iz fiksnih intervala od 1 sata do 72 sata, i **Ponuđeni kanal** izabran iz kanala vašeg čvora. Ponuđeni kanal je obavezan i podrazumevano je vaš osnovni kanal. Preko daljinske administracije birač nudi samo osnovni kanal.
- **Ciljevi emitovanja** — gde poziv zaista šalje. Spisak uvek sadrži najmanje jedan red: prvi je sopstveno slanje poziva, a ne dodatni. Svaki red bira **Kanal** i **Predset slanja**. **Dodaj cilj** dodaje red, a **Ukloni cilj** briše jedan — uklanjanje poslednjeg reda zamenjuje ga novim podrazumevanim, a ne prazni spisak.

Dva uslova blokiraju podešavanje poziva:

- **Čvor nema postavljen region.** Ekran ne prikazuje ništa osim *Postavite region vašeg uređaja pre podešavanja poziva.* Prvo postavite region na **Podešavanja → LoRa**.
- **Čvor koristi prilagođena LoRa podešavanja.** Poziv oglašava predset modema da bi mu se drugi pridružili, pa čvor sa isključenim **Koristi predset** nema standardni predset da ponudi. U tom stanju **Emituj poziv** može da se isključi, ali ne i uključi, a podešavanja emitovanja su samo za čitanje. Slušanje poziva nije pogođeno.

Primljene pozivnice pojavljuju se kao kartice **Pozivi mreže** na ekranu Otkrivanje. Svaka kartica prikazuje poruku pošiljaoca, plus ponuđeni kanal, region, predset i kvalitet signala, uz ove radnje:

- **Pridruži se** — prelazi na ponuđeni kanal i predset (ponovo podešava čvor i pokreće ga ponovo). Kada ponuda odgovara vašem trenutnom frekvencijskom slotu, radnja **Dodaj kanal** ga dodaje bez ponovnog pokretanja.
- **Otkrij** — pokreće skeniranje otkrivanja sa ponuđenim predsetom, da biste pregledali tu mrežu pre pridruživanja (prikazuje se samo kad poziv nudi predset).
- **Odbaci** — ignoriše pozivnicu.

Kanali koje oglašavaju pozivi takođe se pojavljuju u podešavanju skeniranja kao **Kanali poziva** — izaberite jedan da bi bio uključen kao cilj skeniranja.

Pozivnica za mrežu na kojoj je vaš čvor već potiskuje se: nema kartice, nema obaveštenja i nema stavke **Kanali poziva**. Kanal se smatra onim koji već imate samo kad se i njegov naziv i ključ poklapaju sa kanalom na vašem čvoru — isti naziv sa drugim ključem je druga mreža, pa ta pozivnica do vas ipak stiže.

## Ručno istraživanje

Sledeće alatke su dostupne u bilo kom trenutku sa spiska čvorova i ekrana detalja čvora. Koristite ih da biste ispitali posebne putanje i napravili sliku topologije, uz skeniranje ili umesto njega.

### Trasiranje putanje

Trasiranje putanje otkriva tačan put koji poruka prelazi od vašeg čvora do bilo kog drugog čvora u mreži, što ga čini prvom alatkom koju treba uzeti kad otklanjate probleme sa povezivanjem.

#### Pokretanje trasiranja putanje

1. Idite na **Čvorovi** i dodirnite čvor koji želite da trasirate.
2. Na ekranu detalja čvora nađite **Trasiranje putanje** u odeljku **Telemetrija** i dodirnite njegovo dugme za zahtev. Kad stigne rezultat, drugo dugme u istom redu otvara dnevnik trasiranja, gde je svaki skok naveden sa kvalitetom signala.

#### Čitanje rezultata

Rezultat trasiranja putanje izgleda ovako:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Svaki red `⇊` između dva čvora je jedan skok preko releja, a SNR u tom redu je kvalitet samo tog odseka. Aplikacija ga boji prema podlozi za demodulaciju predseta koji se koristi, a ne prema fiksnom broju: zeleno iznad podloge, žuto do 5,5 dB ispod nje, narandžasto do 7,5 dB, a crveno dalje od toga. Podloga je −7,5 dB na Short Fast i poboljšava se za 2,5 dB po koraku faktora širenja, pa je −17,5 dB na Long Fast — isti SNR se na različitim predsetima drugačije čita. Vidite [Merač signala](signal-meter). Zahtev koji dobije i odgovor dodaje drugi blok ispod **Route traced back to us:**.

| Šta tražiti | Šta znači |
|------------------|---------------|
| Svi skokovi pokazuju dobar SNR (zeleno) | Zdrav put — poruke teku pouzdano |
| Jedan skok pokazuje loš SNR (narandžasto ili crveno) | Slaba veza — taj odsek releja je krhak |
| Mnogo skokova (4+) | Dug put — razmislite o pomeranju čvora da bi se skratio |
| Drugi put pri ponovnom pokušaju | Mreža se prilagođava — postoji više ruta, znak redundanse |

Pokrenite trasiranje putanje nekoliko puta tokom nekoliko minuta, čekajući 10-sekundnu pauzu između zahteva. Ako se put menja, vaša mreža ima redundantne rute, što je znak dobro povezane mreže. Relej koji sebe nije upisao u rut prikazuje se kao **Nepoznat skok**.

#### Rešavanje problema sa trasiranjem putanje

- **Nema odgovora** — trasiranje putanje nije dobilo ništa nazad. Ciljni čvor možda je van mreže, van dometa ili na drugom kanalu. Proverite da oba čvora dele bar jedan kanal sa istim ključem šifrovanja.
- **Ograničeno učestalošću** — vaš čvor je odbio zahtev jer šalje jedno trasiranje putanje na svakih 10 sekundi. Prsten na dugmetu za trasiranje putanje odbrojava do sledećeg dozvoljenog.
- **Trasiranje putanje ističe zbog vremena** — put možda je predug (prelazi ograničenje skokova) ili je relej zagušen. Pokušajte da povećate ograničenje skokova u **Podešavanja → LoRa**.
- **Mapa trasiranja putanje ne može da se prikaže jer početni ili odredišni čvor nema podatke o položaju** — put je trasiran, ali jedan kraj nikad nije delio položaj.
- **Asimetrične putanje** — trasiranje putanje od A→B može ići drugim putem nego B→A. To je normalno — širenje radio-talasa nije uvek simetrično.

### Podaci o susedima

Modul Neighbor Info omogućava svakom čvoru da emituje spisak čvorova koje može **direktno da čuje** (jedan skok). Kad više čvorova deli svoje liste suseda, možete sastaviti mapu topologije cele mreže.

#### Uključivanje Neighbor Info

1. Idite na **Podešavanja → Konfiguracija modula → Neighbor Info**.
2. Uključite modul.
3. Podesite **Interval ažuriranja**. Aplikacija prihvata šta god upisite; firmver sam nametne svoju najmanju vrednost i vraća vrednost ispod nje.
4. Uključite **Prenosi preko LoRa-e**. Bez toga, vaša lista suseda ide samo na MQTT i u ovu aplikaciju, nikad vazduhom.

Kad je uključen i prenosi preko LoRa-e, vaš čvor periodično emituje svoju listu suseda. Drugi čvorovi sa uključenim Neighbor Info rade isto.

#### Pregled podataka o susedima

- Otvorite ekran detalja čvora i nađite **Neighbor Info** u odeljku **Telemetrija**. Red se pojavljuje kad aplikacija primi listu suseda tog čvora, ili dok je modul Neighbor Info uključen za vaš povezani čvor. Njegovo dugme za zahtev traži od čvora novu listu, i pojavljuje se samo dok vaš povezani čvor ima uključen modul, jer firmver odbacuje podatke o susedima na čvoru koji ga ima isključen. Njegovo dugme za dnevnik otvara [dnevnik Neighbor Info](node-metrics#podaci-o-susedima) čvora.
- Svaki unos suseda prikazuje čvor koji je direktno čut i kvalitet njegovog signala.
- Spojite podatke o susedima sa više čvorova da biste razumeli celu topologiju mreže.

> ℹ️ **Napomena:** Neighbor Info povećava korišćenje vremena prenosa, jer svaki uključeni čvor periodično emituje svoju listu suseda. Firmver ne prihvata interval kraći od 14400 sekundi (4 sata) iz tog razloga; na zauzetim mrežama ostavite podrazumevano 21600 sekundi ili ga dodatno povećajte.

### Spisak čvorova kao alatka za otkrivanje

Filtriranje i sortiranje spiska čvorova čine ga alatkom za otkrivanje za sebe.

#### Nalaženje novih čvorova

- Sortirajte po **Poslednje čuo** da biste najnovije aktivne čvorove videli na vrhu.
- Uključite **Uključi nepoznate** da biste videli čvorove koji su se pojavili u mreži, ali još nisu poslali podatke o korisniku — to su često tek uključeni čvorovi.

#### Procena povezivosti

- Sortirajte po **Skokova razdaljine** da biste videli koji su čvorovi direktno dosežni (0 skokova), a koji se prosleđuju.
- Sortirajte po **Udaljenost** da biste našli obližnje čvorove i proverili da su dosežni.
- Koristite **Isključi MQTT** da biste se fokusirali na čvorove dosežne preko LoRa-e (a ne preko internet mosta).

#### Revizija infrastrukture

- Isključite **Isključi infrastrukturu** da biste videli čvorove Router, Router Late i Client Base.
- Proverite njihov kvalitet signala i vremena poslednjeg prijema da biste potvrdili da su infrastrukturni čvorovi ispravni.

Vidite [Čvorovi](nodes) za sve detalje o opcijama filtriranja i sortiranja.

## Saveti za istraživanje mreže

- **Počnite sa trasiranjem putanje** — daje vam odmah koristan podatak o posebnom putu.
- **Uključite Neighbor Info na ključnim čvorovima** — naročito na ruterima, da biste sastavili sliku magistrale.
- **Proverite mapu** — položaji čvorova na [mapi](map-and-waypoints) zajedno sa podacima o signalu pomažu vam da razumete zašto su neke veze jake, a druge slabe.
- **Upoređujte signal tokom vremena** — koristite vodič [Merač signala](signal-meter) da biste pravilno tumačili vrednosti SNR i RSSI.

## Povezane teme

- [Čvorovi](nodes) — spisak čvorova koji popunjavaju ova skeniranja
- [Mapa i tačke](map-and-waypoints) — vidite otkrivene čvorove geografski
- [Merač signala](signal-meter) — tumačite SNR i RSSI koje skeniranje prikazuje
- [Podešavanja — Moduli i administracija](settings-module-admin) — podešavanje modula Mesh Beacon i Neighbor Info
- [Poruke i kanali](messages-and-channels) — pridružite se mreži koju ste našli i počnite da komunicirate
