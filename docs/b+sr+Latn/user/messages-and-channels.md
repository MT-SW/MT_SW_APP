---
title: Poruke i kanali
parent: Uputstvo za korisnika
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Poruke i kanali

MT_SW podržava dva režima komunikacije: **emitovanje na kanalu** i **direktne poruke**.

## Kanali

Kanali su deljene grupe za komunikaciju. Svi čvorovi podešeni istim ključem kanala mogu čitati i slati poruke na tom kanalu.

### Podrazumevani kanal

Svaki čvor mreže dolazi sa podrazumevanim kanalom **LongFast**. Šifrovan je dobro poznatim podrazumevanim ključem, pa ga može pročitati svako na istom presetu.

### Bezbednost kanala

Svaki kanal ima ikonicu katanaca koja pokazuje koliko je dobro zaštićen. Dodirnite ikonicu da vidite isto objašnjenje u samoj aplikaciji.

| Ikona | Šta znači |
|------|---------------|
| Zeleni zatvoreni katanac | Kanal je bezbedno šifrovan, sa AES ključem od 128 ili 256 bita. |
| Žuti otvoreni katanac | Kanal nije bezbedno šifrovan — nema nikakav ključ, ili koristi dobro poznat ključ od jednog bajta — i ne prenosi preciznu lokaciju. |
| Crveni otvoreni katanac | Nije bezbedno šifrovan, a kanal prenosi podatke o preciznoj lokaciji. |
| Crveni otvoreni katanac sa značkom upozorenja | Nije bezbedno šifrovan, prenosi podatke o preciznoj lokaciji i šalje te podatke na internet preko MQTT-a. |

Sama dužina ključa ne menja ikonu: ključ od 128 bita i ključ od 256 bita oba prikazuju zeleni katanac.

> 🔒 **Bezbednost:** Uvek podesite jedinstveni PSK za privatne komunikacije. Podrazumevani kanal je namerno otvoren da bi novi korisnici mogli da otkriju mrežu — ali za sve osetljivo napravite poseban šifrovan kanal.

### Dodavanje kanala

1. Povežite se sa svojim čvorom. Red **Kanali** ostaje zasivljen dok aplikacija nema vezu — vidite [Povezivanje](connections).
2. Idite na **Podešavanja**, pa dodirnite **Kanali** pod **Podešavanje**.
3. Dodirnite dugme **+** da dodate kanal. Uređivač se otvara na novom unosu.
4. Postavite naziv kanala i **PSK**, pa izaberite da li kanal koristi MQTT slanje i primanje. Kada imenujete novi kanal, aplikacija sama stvara novi ključ od 256 bita; ikonica osvežavanja pored **PSK** stvara drugi.
5. Dodirnite **Sačuvaj** da zatvorite uređivač. Promena je i dalje samo na vašem telefonu.
6. Dodirnite **Pošalji** na dnu spiska kanala da zapišete izmene na čvor. **Otkaži**, ili napuštanje ekrana bez dodirivanja **Pošalji**, ih odbacuje.
7. Po želji: podelite kanale sa ljudima kojima treba pristup — vidite [Deljenje i uvoz kanala](#deljenje-i-uvoz-kanala).

Dodirivanje postojećeg kanala otvara isti uređivač, gde možete promeniti naziv, PSK, MQTT slanje i primanje i preciznost položaja. Na kanalu koji nije bezbedno šifrovan, **Precizna lokacija** je onemogućena, a klizač preciznosti staje na 15 bita. Na firmveru 2.7.13 ili novijem uređivač ima i **Utišaj na uređaju**, za vaš čvor i za daljinsku administraciju. Utišava zvučnik, LED i upozorenja na ekranu kanala na uređaju, kao i njegova obaveštenja u svakoj aplikaciji povezanoj sa njim, osim kritičnog upozorenja ili poruke koja vas pominje. Poruka sa znakom zvona i dalje aktivira zvono uređaja, ako je ono uključeno. Na kartici **Poruke** takav kanal prikazuje ikonicu utišavanja, a njegov prozor **Utišaj obaveštenja** kaže da je utišan na uređaju. Šifra deljenog kanala nikad ne nosi utišavanje, a uvoz zadržava utišavanja koja je aplikacija poslednje očitala sa vašeg čvora. Svaka izmena na ovom ekranu — dodavanje, uređivanje, brisanje ili prevlačenje kanala u novi redosled — čeka **Pošalji** na isti način.

### Deljenje i uvoz kanala

Na ekranu **Kanali** dodirnite **Podeli kanale** da prikažete QR kod i vezu za kanale na vašem čvoru. Na Android-u deljenje veze prilaže i QR kod kao sliku. Na računaru **Sačuvaj QR kod** čuva kod kao PNG, kao što to čini i u pregledaču koji ne može da deli tekst. Pre nego što ga date, izaberite šta kod radi na čvoru druge osobe:

- **Zameni** prepisuje svaki kanal na njihovom čvoru vašim i primenjuje vaša LoRa podešavanja.
- **Dodaj** zadržava njihove kanale i LoRa podešavanja i dodaje vaše.

Na Android telefonu sa Bluetooth-om, **Štampaj nalepnicu** u tom prozoru štampa kod kao nalepnicu kanala na štampaču nalepnica Niimbot D110 ili B1, na isti način na koji se [kontakt štampa kao značka sa imenom](nodes#štampanje-oznake-sa-imenom). Nalepnica imenuje prvi kanal, njegov region i preset, i kaže da li skeniranje dodaje kanale ili ih zamenjuje. Skup kanala čiji bi QR kod bio previše gust da se skenira sa nalepnice se ne štampa; podelite manje kanala da biste štampali.

Da primite tuđe kanale, koristite dugme za uvoz na istom ekranu: **Skeniraj QR kod deljenih kanala**, **Unesi URL deljenih kanala**, ili, na telefonu sa NFC-om, **Skeniraj NFC deljenih kanala**. Prozor **Uvezi kanale** navodi dolazne kanale. Kod napravljen sa **Zameni** se otvara sa izabranim **Zameni**, kod napravljen sa **Dodaj** nudi samo **Dodaj**, a kontrola **Zameni** i **Dodaj** samo bira režim: ništa se ne menja na vašem čvoru dok ne dodirnete **Zameni kanale** ili **Dodaj kanale**. Kanal koji prosleđuje poruke ka ili iz MQTT-a, ili deli vaš položaj, to naznačava u svom redu.

- **Zameni** uklanja kanale na vašem čvoru, pa navodi svaku LoRa postavku koja će se promeniti. Promene slanja i primanja, kao što je isključivanje prenosa, dolaze prve u svojoj grupi.
- **Dodaj** zadržava kanale i LoRa podešavanja vašeg čvora, omogućava vam da izaberete dolazne kanale koje želite, i pokazuje koliko su mesta za kanale zauzeta. Ako izbor ne staje, red kaže koliko novih kanala treba da odštiklirate. Tek kada je vaš čvor pun možete da odštiklirate kanal koji je već na njemu da napravite mesto, a tada crveni red kaže koliko vaših kanala će biti uklonjeno. Dolazni kanal sa istim nazivom kao neki vaš, ali sa drugim ključem, označen je u svom redu.

Naslov i dugmad **Otkaži** i potvrde ostaju vidljivi dok se lista pomera. Ako uvoz ne uspe, na primer zato što se čvor isključio, poruka to kaže i nudi dugme **Pokušaj ponovo**. Dok aplikacija ne pročita kanale vašeg čvora, prozor to kaže i nijedno dugme za potvrdu ne može da se dodirne.

Veza kanala koja je iz druge aplikacije deljena u MT_SW, sama po sebi, otvara isti prozor **Uvezi kanale**. Bilo koji drugi deljeni tekst otvara se kao poruka za slanje.

### Arhivirani kanali

Razgovor pripada kanalu na kojem je vođen, a ne mestu koje je taj kanal zauzimao. Kada kanal napusti vaš čvor — skenirate QR drugi kanal, zamenite ključ kanala ili promenite preset modema — njegov razgovor se **arhivira**, a ne briše niti spaja sa onim što zauzme to mesto.

Arhivirani razgovor:

- ostaje na spisku **Kanala** pod nazivom koji je kanal imao, ispod kanala na vašem čvoru, označen ikonicom istorije;
- zadržava celu istoriju poruka, koja se pretražuje kao i obično;
- je samo za čitanje — ne možete slati, odgovarati niti reagovati, jer kanal više nije na čvoru sa kojeg bi se slalo, i ne nudi se kao meta deljenja;
- vraća se automatski ako ponovo dodate taj tačan kanal, vraćajući njegove poruke u živo mesto.

Promena preseta modema takođe arhivira kanal: preset je deo identiteta podrazumevanog kanala, pa su **LongFast** i **MediumFast** različiti kanali iako se ni naziv ni ključ nisu promenili. Promena samo regiona ništa ne arhivira.

Da arhivirani razgovor trajno uklonite, prevucite ga ulevo na spisku razgovora, ili ga zadržite dodirom i izbrišite iz trake radnji.

## Direktne poruke

Direktne poruke (DM) idu jednom određenom čvoru. Kada oba čvora imaju jedni druge javne ključeve, vaš čvor šifruje poruku javnim ključem drugog čvora, pa je niko drugi na mreži ne može pročitati — ni čvorovi koji dele vaš kanal. Licencirani (Ham) čvor nikad ne šifruje: njegove direktne poruke idu nešifrovane, pa ih može pročitati svako u dometu, a samo licencirani čvor ih prihvata.

Osim ako vaš čvor nije licenciran, mora već da ima javni ključ drugog čvora pre nego što može da pošalje DM. Ključevi putuju unutar informacija o čvoru, koje čvorovi emituju periodično, pa ključ obično stigne sam kada čujete taj čvor. Dok ne stigne, čvor koji ima sopstveni par ključeva — podrazumevano — odbija slanje, umesto da pređe na šifrovanje kanalom, a poruka pokazuje **Ključ primaoca nije dostupan**.

Razgovor sa javnim ključem ima ikonicu šifrovanja na svojoj gornjoj traci. Zeleni zatvoreni katanac znači da je direktna poruka zaštićena šifrovanjem javnim ključem; crveni precrtani ključ znači da se javni ključ čvora promenio i više se ne poklapa sa onim koje je vaš čvor sačuvao. Dodirnite ikonicu za detalje. Ova ikonica opisuje šifrovanje razgovora, pa zadržava katance na svakoj verziji firmvera, umesto da prikazuje značke potpisano ili provereno sa spiska čvorova. Odgovor koji stigne šifrovan ključem kanala, a ne šifrovanjem javnim ključem, ostaje u istom razgovoru i uz podatke o signalu ima žuti otvoreni katanac; svako sa tim ključem kanala može ga pročitati. Zadržite pritisak na poruku za detalje.

### Slanje direktne poruke

1. Otvorite karticu **Poruke** i izaberite razgovor, ili zadržite dodir na čvoru na spisku čvorova i izaberite **Poruka**.
2. Ukucajte poruku i dodirnite **Pošalji**.

Na hardverskoj tastaturi, Enter šalje poruku, a Shift+Enter počinje novi red. Taster Enter na ekranskoj tastaturi uvek počinje novi red.

### Upravljanje spiskom razgovora

Kartica **Poruke** navodi vaše razgovore. Svaki red pokazuje šta vam treba na prvi pogled, i na njemu možete odmah delovati:

- **Nacrti se čuvaju.** Ukucajte u razgovor i izađite bez slanja, a tekst je i dalje tu kad se vratite. Red ga prikazuje kao `Draft: …` umesto poslednje poruke — neposlani nacrt je ono što red čeka od *vas*.
- **Značka nepročitanih.** Broj stoji na redu dok ne otvorite razgovor.
- **Prevucite udesno za utišavanje** (ponovo prevucite za ukidanje) i **prevucite ulevo za brisanje**. Prevlačenje utišava dok ga ne ukinete. Brisanje prvo pita; utišavanje prikazuje traku sa **Poništi**. Ova utišavanja su samog telefona; kanal utišan na uređaju ostaje utišan dok ne isključite **Utišaj na uređaju** u [uređivaču kanala](#dodavanje-kanala).
- **Zadržite dodir za izbor** jednog ili više razgovora, pa koristite traku radnji da ih zajedno **Zakačite**, **Označite kao nepročitano**, utišate ili izbrišete. Utišavanje u traci radnji otvara **Utišaj obaveštenja**, gde birate **8 sati**, **1 nedelju**, ili **Uvek**, ili **Ukini utišavanje**. Kada su svi izabrani razgovori već zakačeni, **Zakači** postaje **Otkači**. Zakačeni razgovori imaju znak za zakačeno i uzdižu se na vrh **svog odeljka**.
- **Ikonica (i) na vrhu spiska** otvara kratak vodič: šta rade dodir, zadržavanje dodirom i prevlačenje, kako se utišava, i šta znače oznake isporuke.
- **Trajanja utišavanja su ista svuda:** 1 sat, 24 sata, 2 dana, 1 nedelja, 2 nedelje, 1 mesec ili uvek (privatni razgovori, kanali i uređaj na kanalu). Starija utišavanja od 8 sati rade do isteka. Utišane poruke se i dalje čuvaju; isključena su samo obaveštenja i zvuk.
- **Spisak je podeljen na Kanale i Direktne poruke**, svaki sa sažetim zaglavljem i svaki se sortira posebno — pa se zakačena direktna poruka uzdiže u svom odeljku, a ne iznad odeljka Kanali.

### Baloni razgovora

Na Android 11 i novijem, obaveštenje o poruci može da se otvori kao plutajući **balon** koji ostaje iznad svega čime se bavite. Dodirnite ikonicu balona na obaveštenju da unapredite razgovor; Android pamti izbor po razgovoru, a sistemska podešavanja balona određuju da li se uopšte nude.

### Stanja poruka

Oznaka stanja se pojavljuje ispod **vaših** odlaznih poruka samo (dolazne poruke od drugih nemaju oznaku stanja):

| Stanje | Značenje |
|-------|---------|
| Šalje se... | U redu čekanja ili već predato vašem čvoru, još nije rešeno ni u jednom smeru. Obe faze dele ovaj tekst, ali se ikona i boja menjaju kako napreduje — žuti oblak otpremanja dok čeka, plava strelica kada ga vaš čvor dobije |
| Isporučeno primaocu | Potvrda je stigla za direktnu poruku |
| Isporučeno primaocu · dokazano | Najjača potvrda. Potvrda je nosila dokaz koji je mogao da stvori samo primalac. Treba firmver 2.8.1 ili noviji |
| Dokaz isporuke nije uspeo | Nešto je potvrdilo poruku bez ključa koji drži samo primalac, pa potvrda ne pokazuje da ju je primalac primio |
| Isporučeno mreži | Za emitovanje na kanalu, poruka je stigla do mreže (emitovanja nemaju potvrdu po primaocu) |
| Prosleđeno, primalac nije potvrdio | Za direktnu poruku, prikazano u boji upozorenja — poruka je prosleđena, ali potvrda još nije stigla |
| Usmeravanje preko SF++ lanca… | Usmerava se/baferuje preko lanca Store & Forward Plus Plus |
| Potvrđeno na SF++ lancu | Isporučeno i potvrđeno preko SF++ lanca |
| Greška | Isporuka nije uspela — dodirnite stanje za tačan razlog (vidite [Greške isporuke](#greške-isporuke)) |

Dodirnite stanje ispod bilo koje poruke koju ste poslali da otvorite detalje isporuke. Za neuspelu poruku, ili direktnu poruku označenu **Prosleđeno, primalac nije potvrdio**, izaberite **Pošalji ponovo** da je pošaljete još jednom. Poruka zadržava svoje mesto u razgovoru, a njeno stanje počinje ispočetka. **Pošalji ponovo** se ne nudi za **Neusklađen kanal/ključ** ili **Poruka je prevelika za slanje**, koje drugi pokušaj ne može da popravi, niti u arhiviranom razgovoru.

Isti prozor imenuje čvor koji je prosledio: za poruku na kanalu čvor koji ju je prosleđivao, a za direktnu poruku čvor koji je potvrdu vratio nazad, kao što je **Potvrda prosleđena preko Ridge (0x5A)**. Paket nosi samo poslednji bajt ID-a čvora koji prosleđuje, pa je naziv najbolje poklapanje aplikacije među čvorovima koje zna i može biti pogrešan. Red se ne pojavljuje kada prosleđivanje nije zabeleženo, kada je potvrda stigla pravo od primaoca, ili kada je vaš čvor primio preko MQTT-a. Potvrda koja je prešla MQTT most, pa zatim stigla do vašeg čvora preko LoRa-e, imenuje svoj poslednji LoRa prenos, ako vaš čvor radi sa firmverom 2.7.5 ili novijim.

### Greške isporuke

Kada poruka ne uspe da se isporuči, indikator greške pokazuje šta je pošlo naopako:

| Greška | Značenje | Šta da radite |
|-------|---------|------------|
| Nema rute | Ne postoji putanja do odredišnog čvora | Primalac možda nije na mreži ili je van dometa mreže. Pokušajte kasnije ili se približite. |
| Nema interfejsa uređaja | Nema dostupnog interfejsa uređaja za slanje | Proverite da li je vaš čvor povezan i dostupan. |
| Nije isporučeno mreži | Pokušaji su iscrpljeni. Ista oznaka pokriva tri osnovna uzroka — prosleđivač odbija (NAK), obično istek vremena i ponestajanje ponovnih prenosa. Poruka koju je prosleđivač već potvrdio zadržava **Isporučeno mreži** ili **Prosleđeno, primalac nije potvrdio** kada ponovni prenosi ponestanu | Priđite bliže, poboljšajte signal ili sačekajte da se uslovi poboljšaju. Dodirnite grešku za tačan uzrok. |
| Ograničeno | Mreža vas usporava jer šaljete prebrzo | Sačekajte pre novog slanja. |
| Niste ovlašćeni | Odredište je odbilo zahtev | Proverite da imate ispravan kanal i ključeve za taj čvor. |
| Primalac treba vaš ključ | Šifrovanje direktne poruke nije moglo da se dovrši jer drugi čvor još nema vaš javni ključ | Razmenite informacije o čvoru — ključ putuje s njima. Čest slučaj pri prvoj DM poruci novom kontaktu. |
| Ključ primaoca nije dostupan | Nemate javni ključ primaoca | Sačekajte da stignu njegove informacije o čvoru, ili ga zamolite da ih emituje. |
| Šifrovana poruka nije mogla da se pošalje | Šifrovanje nije uspelo za ovu direktnu poruku | Proverite da su oba čvora razmena ključeve i da su na kompatibilnom firmveru. |
| Administrativna sesija je istekla | Sesija daljinske administracije je istekla | Ponovo otvorite podešavanja udaljenog čvora da počnete novu sesiju. |
| Administratorski ključ nije ovlašćen | Ciljni čvor ne prihvata vaš administratorski ključ | Proverite da se administratorski ključ poklapa na oba čvora. |
| Neusklađen kanal/ključ | Kanal/ključ odredišta se ne poklapa | Proverite da oba čvora dele isti kanal i PSK. |
| Poruka je prevelika za slanje | Poruka prelazi najveću veličinu korisnog tereta | Skratite poruku i pokušajte ponovo. |
| Nema odgovora aplikacije | Aplikacija ili dodatak nije odgovorio na zahtev | Pokušajte ponovo ili proverite stanje odredišne aplikacije ili modula. |
| Ograničenje ciklusa rada | Dostignuto regionalno ograničenje vremena prenosa | Sačekajte da se ciklus rada obnovi. |
| Neispravan zahtev | Neispravan ili pogrešan zahtev | Pokušajte ponovo nakon ažuriranja ili ponovnog pokretanja aplikacije ako se ovo ponavlja. |

> 💡 **Savet:** Većina grešaka isporuke se sama rešava. Ako je čvor povremeno dostupan, mreža će ponovo pokušati. Za uporne greške **Nema rute** proverite da su međurouteri na mreži.

## Funkcije poruka

### Brzi razgovor

Unapred podešene poruke za brzu komunikaciju, korisno kad kucanje nije praktično (rukavice, mali ekran, hitno):

- Red brzog razgovora je skriven dok ga ne uključite. Otvorite razgovor, dodirnite meni sa tri tačke na gornjoj traci, pa dodirnite **Prikaži meni brzog razgovora**. **Sakrij meni brzog razgovora** ga sklanja ponovo.
- Red ima jednu ugrađenu stavku, 🔔 ikonicu zvona za uzbunu. Dodaje poruku upozorenja koja sadrži znak zvona, a klijenti koji ga podržavaju označavaju kao upozorenje. Svako drugo dugme na redu napravili ste vi.
- Dodajte, uređujte, menjajte redosled i brišite svoje stavke iz istog menija — dodirnite **Opcije brzog razgovora**.

![Opcija brzog razgovora](../../assets/screenshots/messages_quick_chat.png)

Svaka stavka brzog razgovora ima **Naziv** — oznaku dugmeta, ograničenu na pet znakova, pisanu velikim slovima i popunjenu za vas iz teksta poruke — i **Poruku** koju nosi. Prekidač odlučuje šta dodir dugmeta radi. Nova stavka počinje sa **Odmah pošalji**, pa dodir šalje poruku odmah; isključite prekidač i oznaka postaje **Dodaj na poruku**, što stavlja tekst u polje za unos da ga prvo uredite.

![Novi prozor brzog razgovora sa nazivom, porukom i prekidačem odmah pošalji](../../assets/screenshots/messages_edit_quick_chat.png)

### Pretraga poruka

Pretraga pokriva celu istoriju bilo kog razgovora, sa ekrana ćaskanja:

1. Otvorite razgovor (kanal ili direktnu poruku).
2. Dodirnite **ikonicu pretrage** na gornjoj traci.
3. Ukucajte u polje **Pretraži poruke…**. Pretraga se vrši dok kucate, kroz sve sačuvane poruke u tom razgovoru.
4. Koristite brojač rezultata **N / M** i **strelice prethodno / sledeće** da skočite između poklapanja, koja su označena u razgovoru.

![Traka pretrage poruka sa brojačem rezultata i strelicama prethodno/sledeće](../../assets/screenshots/messages_search_bar.png)

Pretraga ostaje u razgovoru iz kojeg ste je otvorili i ne ide do drugih kanala ili kontakata. Pretražuje poruke sačuvane na vašem telefonu, pa radi van mreže.

### Filter poruka

Meni sa tri tačke u razgovoru takođe vodi do filtera poruka, koji sakriva poruke koje sadrže reči koje navedete. **Filter poruka** otvara njegova podešavanja, **Prikaži N filtriranih** otkriva šta je sakrio u ovom razgovoru, a **Isključi filter ovde** ga isključuje samo za ovaj razgovor. Vidite [Podešavanja — Moduli i administrator](settings-module-admin) za spisak reči.

### Oblačići poruka

Poruke se prikazuju kao oblačići ćaskanja — poslate poruke desno, primljene levo. Svaki oblačić pokazuje pošiljaoca, vreme i stanje isporuke. Poruke sa odgovorima imaju navedeni pregled originalne poruke iznad odgovora.

### Formatiranje teksta

Poruke podržavaju lagan umetnuti **Markdown**. Primljene poruke prikazuju stilizovanje bez znakova sintakse:

| Vrsta | Sintaksa | Prikazuje se kao |
|------|--------|------------|
| Podebljano | `**bold**` | **podebljano** |
| Kurziv | `*italic*` | *kurziv* |
| Precrtano | `~~strike~~` | ~~precrtano~~ |
| Umetnuti kod | `` `code` `` | monoširinski `kod` |
| Veza | `[label](https://example.com)` | **oznaka** na koju može da se dodirne |

Dok pišete, postavite fokus u polje za poruku i ukucajte bar tri znaka da se ispod unosa pojavi **traka formatiranja**. Izaberite tekst i dodirnite stil da ga obavijete (ponovo dodirnite da uklonite); bez izbora, stil umeće prazan par sa kursorom između oznaka. Dugme za vezu otvara prozor za unos adrese. Dok kucate, polje prikazuje stilizovan tekst, ali poruka koju šaljete i dalje sadrži znakove Markdown-a.

Formatiranje se prenosi kao književni znakovi preko mreže, isti bajtovi koje šalje Apple klijent. Klijenti koji ne podržavaju Markdown (starije aplikacije, obični klijenti firmvera) prikazuju sirove znakove `**`/`~~`. Adrese, imejl adrese i brojevi telefona se automatski pretvaraju u veze, bez obzira na to da li koristite Markdown.

### Pominjanja

Otkucajte `@` dok pišete da pomenete čvor — birač predlaže odgovarajuće kontakte dok kucate. U primljenoj poruci, pominjanje se pojavljuje kao istaknut čip sa nazivom čvora; dodirnite ga da odmah skočite na stranicu detalja tog čvora.

### Reakcije

Reagujte na poruke emotikonima:
- **Zadržite dodir** na poruci — ili je dvaput dodirnite — da podignete trak brze reakcije iznad oblačića. Otvaranje traka ništa ne šalje.
- Trak glasi, s leve strane: **Još radnji nad porukom** (tri tačke), **Još reakcija** (dodavanje), pa vaši najčešće korišćeni emotikoni, najčešći odmah uz dugme za dodavanje.
- Dodirnite emotikon na traku da ga pošaljete; dodirnite **Još reakcija** da otvorite pun birač, ili bilo gde van traka da ga zatvorite bez slanja. Reakcija je pravi paket mreže, pa se šalje tek kada izaberete emotikon.
- Reakcije se pojavljuju ispod oblačića poruke
- Više korisnika može da reaguje na istu poruku
- Reagujte na svoje poruke ili na tuđe poruke
- Dodirnite i zadržite značku reakcije da biste otvorili istu traku
- Dodirnite značku reakcije da vidite ko je reagovao. Primljena reakcija imenuje čvor koji ju je prosleđivao, a detalji isporuke vaše reakcije imenuju prosleđivač na isti način kao kod poslate poruke

![Značke emotikon reakcija ispod poruke](../../assets/screenshots/messages_reaction.png)

Reakcije troše manje propusnosti mreže nego pune tekstualne poruke.

### Odgovaranje

**Prevucite poruku udesno** da odgovorite na nju — uređivač se otvara sa tom porukom navedenom kao citat.
Prevlačenje preko praga odgovora aktivira radnju; puštanje pre toga vraća je nazad bez slanja ičega.
Odgovor je takođe u listu radnji, do kog se dolazi zadržavanjem dodirom, pa dodirom **Još radnji nad porukom**.

### Razdvajači dana

Poruke su grupisane po danu. Razdvajač iznad prve poruke svakog dana glasi **Danas** ili **Juče** za dva najnovija dana, a za starije sam datum.

### Skoči na najnovije

Vraćanje unazad kroz razgovor podiže kontrolu za skok na najnovije. Kada poruke stižu dok ste pomereni nagore, ona imenuje poslednjeg pošiljaoca i dodaje broj ostalih nepročitanih poruka. Taj broj su poruke, a ne ljudi — pet nepročitanih od jedne osobe glasi njeno ime **+4**.

### Radnje nad porukama

Zadržite dodir ili dvaput dodirnite poruku da otvorite trak brze reakcije, pa dodirnite **Još radnji nad porukom** (ikonica sa tri tačke na tom traku) da otvorite list radnji. Red emotikona ide preko vrha lista — tu su reakcije. Ispod njega, **Potpisano · provereno** se pojavljuje na poruci čiji je potpis vaš čvor proverio prema ključu pošiljaoca, a **Isporuka dokazana**, **Dokaz isporuke nije uspeo** ili **Dokaz isporuke neproveren** se pojavljuje kada je potvrda za vašu poruku nosila dokaz isporuke. Zatim slede vremena i stanje isporuke, a za primljenu poruku čvor koji vam ju je prosleđio, kao što je **Prosleđeno preko Ridge (0x5A)**. Prosleđivač se ne prikazuje za poruku čutu direktno od pošiljaoca ili onu koju je vaš čvor primio preko MQTT-a. Poruka koja je prešla MQTT most, pa stigla do vašeg čvora preko LoRa-e, prikazuje svoj poslednji LoRa prenos, ako vaš čvor radi sa firmverom 2.7.5 ili novijim. Zatim ove radnje:

- **Odgovori** — citirajte poruku u svom odgovoru
- **Kopiraj** — kopirajte tekst poruke u privremenu memoriju
- **Prevedi** — prevedite primljenu poruku na jezik vašeg uređaja, i prebacujte se između originalnog i prevedenog teksta (samo verzija Google Play; koristi prevođenje na uređaju). Prvi prevod na neki jezik traži preuzimanje jednokratnog jezičkog modela i saopštava njegovu veličinu, pa prevodi kada se preuzimanje završi. Ako preuzimanje ne uspe, ili je poruka već na vašem jeziku, aplikacija to kaže umesto da prevodi
- **Izaberi** — pokrenite višestruki izbor, pa možete raditi nad više poruka odjednom
- **Utiši poruke sa ovog uređaja na ovom kanalu** — (samo kanali, ne vaše poruke) izaberite trajanje utišavanja sa liste. Poruke se i dalje čuvaju i vidljive su; isključena su samo obaveštenja i zvuk, i to samo na tom jednom kanalu. Mala ikonica zvučnika se pojavljuje pored naziva utišanog uređaja, a ista stavka menija postaje **Ukini utišavanje ovog uređaja na ovom kanalu**. Utišavanje preživljava ponovno pokretanje aplikacije
- **Obriši** — uklonite poruku sa ovog telefona. Radi na bilo kojoj poruci u razgovoru, vaša ili ne, i ne uklanja je sa tuđeg čvora ili telefona

### Prioritet poruka

Aplikacija šalje svaku poruku koju napišete istim, podrazumevanim prioritetom — nema
hitnog ili nivoa upozorenja za izbor, i ništa u aplikaciji ne podiže direktnu poruku iznad
emitovanja na kanalu. Svako određivanje prioriteta između njih dešava se u firmveru, a ne ovde. (Aplikacija
ipak označava neki svoj unutrašnji saobraćaj, kao što su paketi administracije i trasiranja rute,
kao pouzdan ili u pozadini, ali to nije nešto što kontrolišete iz uređivača poruka.)

### Ograničenja poruka

- **Najveća dužina:** 200 bajtova (otprilike 200 znakova za ASCII tekst)
- Ograničenje od 200 bajtova važi za uređivač u aplikaciji — sam mrežni korisni teret je 233 bajta, pa poruke drugih pošiljalaca (npr. Funkcije aplikacije) mogu stići malko duže
- **Ograničenje brzine:** Mreža primenjuje pravičnost vremena prenosa; velika količina poruka može biti usporena
- **Isporuka:** Poruke se automatski ponovo šalju ako ne stigne potvrda

## Najbolje prakse

- Koristite kanale za grupnu koordinaciju
- Koristite direktne poruke za privatnu komunikaciju od osobe do osobe
- Držite poruke kratkim — propusnost mreže je ograničena
- Podesite šifrovanje za osetljive komunikacije

## Povezane teme

- [Čvorovi](nodes) — dodirnite čvor da počnete direktnu poruku
- [Podešavanja — Uređaj i korisnik](settings-radio-user) — podešavanje šifrovanja kanala i preseta
- [MQTT](mqtt) — povežite poruke kanala sa internetom
- [Podešavanje kanala](https://meshtastic.org/docs/configuration/radio/channels) — detaljna podešavanja kanala na meshtastic.org
