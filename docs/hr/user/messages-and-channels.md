---
title: Poruke i kanali
parent: Korisnički priručnik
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

MT_SW podržava dva načina komunikacije: **emitiranje na kanal** i **izravne poruke**.

## Kanali

Kanali su zajedničke komunikacijske skupine. Svi čvorovi postavljeni s istim ključem kanala mogu čitati i slati poruke na tom kanalu.

### Zadani kanal

Svaki mesh čvor dolazi sa zadanim kanalom **LongFast**. Šifriran je poznatim zadanim ključem, pa ga može čitati svatko na istoj unaprijed postavci.

### Sigurnost kanala

Svaki kanal ima ikonu lokota koja pokazuje koliko je dobro zaštićen. Dodirnite ikonu za isto objašnjenje unutar aplikacije.

| Ikona | Što znači |
|------|---------------|
| Zeleni zatvoreni lokot | Kanal je sigurno šifriran, s AES ključem od 128 ili 256 bita. |
| Žuti otvoreni lokot | Kanal nije sigurno šifriran — nema nikakav ključ ili koristi poznat ključ od jednog bajta — i ne nosi preciznu lokaciju. |
| Crveni otvoreni lokot | Nije sigurno šifriran, a kanal nosi podatke o preciznoj lokaciji. |
| Crveni otvoreni lokot sa znakom upozorenja | Nije sigurno šifriran, nosi podatke o preciznoj lokaciji i šalje te podatke na internet preko MQTT-a. |

Sama duljina ključa ne mijenja ikonu: ključ od 128 bita i ključ od 256 bita oba prikazuju zeleni lokot.

> 🔒 **Sigurnost:** Uvijek postavite jedinstveni PSK za privatne komunikacije. Zadani kanal namjerno je otvoren kako bi novi korisnici mogli pronaći mesh mrežu — ali za sve osjetljivo napravite zaseban šifrirani kanal.

### Dodavanje kanala

1. Povežite se s vašim čvorom. Redak **Kanali** ostaje zasivljen dok aplikacija nema vezu — pogledajte [Veze](connections).
2. Idite u **Postavke**, zatim dodirnite **Kanali** pod **Konfiguracija**.
3. Dodirnite gumb **+** za dodavanje kanala. Uređivač se otvara na novom unosu.
4. Postavite naziv kanala i **PSK**, te odaberite koristi li kanal MQTT uplink i downlink. Pri imenovanju novog kanala aplikacija sama stvara novi ključ od 256 bita; ikona osvježavanja pored **PSK** stvara još jedan.
5. Dodirnite **Spremi** za zatvaranje uređivača. Promjena je još samo na vašem telefonu.
6. Dodirnite **Pošalji** na dnu popisa kanala za upis promjena na čvor. **Odustani**, ili napuštanje zaslona bez dodira na **Pošalji**, odbacuje promjene.
7. Po želji: podijelite kanale s osobama kojima treba pristup — pogledajte [Dijeljenje i uvoz kanala](#dijeljenje-i-uvoz-kanala).

Dodirom na postojeći kanal otvara se isti uređivač, u kojem možete promijeniti naziv, PSK, MQTT uplink i downlink te preciznost položaja. Na kanalu koji nije sigurno šifriran **Precizna lokacija** je onemogućena, a klizač preciznosti staje na 15 bitova. Na firmveru 2.7.13 ili novijem uređivač ima i **Utišaj na uređaju**, za vaš čvor i daljinsku administraciju. Utišava zvučnik, LED i upozorenja na zaslonu kanala na uređaju te njegove obavijesti u svakoj aplikaciji povezanoj s njim, osim kritičnog upozorenja ili poruke koja vas spominje. Poruka sa znakom zvona i dalje aktivira zvonjava upozorenja uređaja, ako su uključena. Na kartici **Poruke** takav kanal prikazuje ikonu utišavanja, a njegov dijaloški okvir **Utišaj obavijesti** kaže da je utišan na uređaju. Dijeljeni kod kanala nikad ne nosi utišavanje, a uvoz zadržava utišavanja koja je aplikacija zadnji put očitala s vašeg čvora. Svaka izmjena na ovom zaslonu — dodavanje, uređivanje, brisanje ili povlačenje kanala u novi poredak — čeka **Pošalji** na isti način.

### Dijeljenje i uvoz kanala

Na zaslonu **Kanali** dodirnite **Podijeli kanale** za prikaz QR koda i poveznice za kanale na vašem čvoru. Na Androidu dijeljenje poveznice uz nju priloži i QR kod kao sliku. Na računalu **Spremi QR kod** sprema kod kao PNG, kao i u pregledniku koji ne može dijeliti tekst. Prije nego što ga predate, odaberite što kod radi na čvoru druge osobe:

- **Zamijeni** prepisuje svaki kanal na njihovom čvoru vašima i primjenjuje vaše LoRa postavke.
- **Dodaj** zadržava njihove kanale i LoRa postavke te dodaje vaše na kraj.

Na Android telefonu s Bluetoothom **Ispiši naljepnicu** u tom dijaloškom okviru ispisuje kod kao naljepnicu kanala na pisaču naljepnica Niimbot D110 ili B1, na isti način na koji se [kontakt ispisuje kao oznaka za ime](nodes#ispis-oznake-s-imenom). Naljepnica navodi prvi kanal, njegovu regiju i unaprijed postavku, te kaže dodaje li skeniranje kanale ili ih zamjenjuje. Skup kanala čiji bi QR kod bio pregust za skeniranje s naljepnice ne ispisuje se; podijelite manje kanala da ispišete jedan.

Za preuzimanje tuđih kanala koristite gumb za uvoz na istom zaslonu: **Skeniraj QR kod dijeljenih kanala**, **Unesi URL dijeljenih kanala** ili, na telefonu s NFC-om, **Skeniraj dijeljene kanale putem NFC-a**. Dijaloški okvir **Uvezi kanale** navodi dolazne kanale. Kod napravljen s **Zamijeni** otvara se s odabranim **Zamijeni**, kod napravljen s **Dodaj** nudi samo **Dodaj**, a kontrola **Zamijeni** i **Dodaj** samo bira način: na vašem čvoru ništa se ne mijenja dok ne dodirnete **Zamijeni kanale** ili **Dodaj kanale**. Kanal koji prosljeđuje poruke prema MQTT-u ili od njega, ili dijeli vašu lokaciju, to navodi u svom retku.

- **Zamijeni** uklanja kanale na vašem čvoru, zatim navodi svaku LoRa postavku koja će se promijeniti. Promjene slanja i primanja, poput isključivanja odašiljanja, dolaze prve u vlastitoj skupini.
- **Dodaj** zadržava kanale i LoRa postavke vašeg čvora, dopušta odabir dolaznih kanala koje želite i pokazuje koliko je mjesta za kanale zauzeto. Ako odabir ne stane, redak kaže koliko novih kanala treba odznačiti. Tek kad je vaš čvor pun možete odznačiti kanal koji već ima da oslobodite mjesto, a crveni redak tada kaže koliko će vaših kanala biti uklonjeno. Dolazni kanal s istim imenom kao jedan od vaših, ali s drugim ključem, označen je u svom retku.

Naslov te gumbi **Odustani** i potvrde ostaju vidljivi dok se popis pomiče. Ako uvoz ne uspije, na primjer zato što se čvor odspojio, poruka to kaže s gumbom **Pokušaj ponovno**. Dok aplikacija ne očita kanale vašeg čvora, dijaloški okvir to kaže i nijedan gumb potvrde se ne može dodirnuti.

Poveznica na kanal podijeljena u MT_SW iz druge aplikacije, sama za sebe, otvara isti dijaloški okvir **Uvezi kanale**. Svaki drugi podijeljeni tekst otvara se kao poruka za slanje.

### Arhivirani kanali

Razgovor pripada kanalu na kojem je vođen, a ne mjestu koje je taj kanal zauzimao. Kad kanal napusti vaš čvor — skenirate drugi QR kod kanala, zamijenite ključ kanala ili promijenite unaprijed postavku modema — njegov razgovor se **arhivira**, a ne briše niti spaja s onim što zauzme to mjesto.

Arhivirani razgovor:

- ostaje na popisu **Kanali** pod imenom koje je kanal imao, ispod kanala na vašem čvoru, označen ikonom povijesti;
- zadržava punu povijest poruka, koja se pretražuje kao i inače;
- je samo za čitanje — ne možete slati, odgovarati ni reagirati, jer kanal više nije na čvoru preko kojeg bi se slalo, i ne nudi se kao cilj dijeljenja;
- vraća se automatski ako ponovno dodate taj točno kanal, vraćajući mu poruke u aktivno mjesto.

Promjena unaprijed postavke modema također arhivira kanal: unaprijed postavka dio je identiteta zadanog kanala, pa su **LongFast** i **MediumFast** različiti kanali, iako se ni naziv ni ključ nisu promijenili. Promjena samo regije ništa ne arhivira.

Za trajno uklanjanje arhiviranog razgovora prevucite ga ulijevo na popisu razgovora ili ga držite dodirom i obrišite s trake radnji.

## Izravne poruke

Izravne poruke (DM) idu jednom određenom čvoru. Kad oba čvora imaju javne ključeve jedan drugoga, vaš čvor šifrira poruku javnim ključem drugog čvora, pa je nitko drugi na mesh mreži ne može pročitati — čak ni čvorovi koji dijele vaš kanal. Licencirani (Ham) čvor nikad ne šifrira: njegove izravne poruke odlaze nešifrirane, čitljive svakome u dometu, a samo licencirani čvor ih prihvaća.

Osim ako vaš čvor nije licenciran, mora već imati javni ključ drugog čvora prije nego može poslati izravnu poruku. Ključevi putuju unutar informacija o čvoru, koje čvorovi povremeno emitiraju, pa ključ obično stigne sam čim čujete taj čvor. Dok ne stigne, čvor koji ima vlastiti par ključeva — zadano — odbija slanje umjesto da se vrati na šifriranje kanala, a poruka pokazuje **Ključ primatelja nije dostupan**.

Razgovor s javnim ključem ima ikonu šifriranja u gornjoj traci. Zeleni zatvoreni lokot znači da je izravna poruka zaštićena šifriranjem javnim ključem; crveni precrtani ključ znači da se javni ključ čvora promijenio i više se ne podudara s onim koji je vaš čvor spremio. Dodirnite ikonu za detalje. Ova ikona opisuje šifriranje razgovora, pa lokote zadržava na svakoj verziji firmvera, umjesto da prikazuje značke potpisanog ili provjerenog s popisa čvorova. Odgovor koji stigne šifriran ključem kanala, umjesto šifriranjem javnim ključem, ostaje u istom razgovoru i uz svoje podatke o signalu ima žuti otvoreni lokot; svatko s tim ključem kanala može ga pročitati. Dugim pritiskom na poruku dobijete detalje.

### Slanje izravne poruke

1. Otvorite karticu **Poruke** i odaberite razgovor, ili držite dodirom čvor na popisu čvorova i odaberite **Poruka**.
2. Upišite poruku i dodirnite **Pošalji**.

Na fizičkoj tipkovnici Enter šalje poruku, a Shift+Enter počinje novi red. Tipka Enter na tipkovnici na zaslonu uvijek počinje novi red.

### Upravljanje popisom razgovora

Kartica **Poruke** navodi vaše razgovore. Svaki redak pokazuje ono što trebate na prvi pogled, a
na njemu možete odmah djelovati:

- **Neposlani nacrti ostaju.** Upišite nešto u razgovor i izađite bez slanja, a tekst je i dalje tu kad se vratite.
  Redak ga prikazuje kao `Draft: …` umjesto zadnje poruke —
  neposlani nacrt je ono što redak čeka *od vas*.
- **Značka nepročitanog.** Broj stoji na retku dok ne otvorite razgovor.
- **Prevucite udesno za utišavanje** (ponovno prevucite za uključivanje) i **prevucite ulijevo za brisanje**. Prevlačenje utišava dok ga ne uključite.
  Brisanje prvo pita; utišavanje prikazuje traku s **Poništi**. Ta utišavanja su telefonova vlastita;
  kanal utišan na uređaju ostaje utišan dok ne isključite **Utišaj na uređaju** u
  [uređivaču kanala](#dodavanje-kanala).
- **Držite dodirom za odabir** jednog ili više razgovora, zatim trakom radnji **prikvačite**,
  **označite kao nepročitano**, utišajte ili obrišite ih zajedno. Utišavanje na traci radnji otvara **Utišaj obavijesti**,
  gdje birate **8 sati**, **1 tjedan** ili **Uvijek**, ili **Uključi**. Kad su svi odabrani razgovori već prikvačeni, **Prikvači** postaje **Otkvači**.
  Prikvačeni razgovori imaju oznaku za prikvačivanje i podižu se na vrh
  **svog odjeljka**.
- **Ikona (i) na vrhu popisa** otvara kratki vodič: što rade dodir, držanje dodirom i prevlačenje, kako se utišava i što znače oznake dostave.
- **Duljine utišavanja su iste svugdje:** 1 sat, 24 sata, 2 dana, 1 tjedan, 2 tjedna, 1 mjesec ili zauvijek (privatni razgovori, kanali i uređaj na kanalu). Stariji 8-satni tišine rade dok ne isteknu. Utišane poruke i dalje se spremaju; isključeni su samo obavijesti i zvuk.
- **Popis je podijeljen na Kanale i Izravne poruke**, svaki sa sklopivim zaglavljem i svaki sortiran neovisno —
  pa se prikvačena izravna poruka podiže unutar svog odjeljka, a ne iznad odjeljka
  Kanali.

### Balončići razgovora

Na Androidu 11 i novijem obavijest o poruci može se otvoriti kao plutajući **balončić** koji
ostaje iznad svega što radite. Dodirnite ikonu balončića na obavijesti za pretvaranje razgovora u balončić;
Android pamti izbor za svaki razgovor, a postavke sustava za balončiće određuju hoće li se
uopće nuditi.

### Stanja poruke

Oznaka stanja pojavljuje se samo ispod **vaših** odlaznih poruka (dolazne poruke drugih nemaju oznaku stanja):

| Stanje | Značenje |
|-------|---------|
| Šalje se... | Stavljeno u red ili već predano vašem čvoru, još nije riješeno na jedan ili drugi način. Obje faze dijele ovaj tekst, ali se ikona i boja mijenjaju kako napreduje — žuti oblak za prijenos dok je u redu, plava strelica kad ju je vaš čvor preuzeo |
| Primljeno primatelju | Potvrda je stigla za izravnu poruku |
| Primljeno primatelju · dokazano | Najjača potvrda. Potvrda je nosila dokaz koji je mogao proizvesti samo primatelj. Treba firmver 2.8.1 ili noviji |
| Dokaz dostave nije uspio | Nešto je potvrdilo poruku bez ključa koji ima samo primatelj, pa potvrda ne pokazuje da ju je primatelj primio |
| Dostavljeno na mesh | Za emitiranje na kanal poruka je stigla na mesh mrežu (emitiranja nemaju potvrdu po primatelju) |
| Preneseno, primatelj nije potvrdio | Za izravnu poruku, prikazano u boji upozorenja — poruka je prosljeđena, ali potvrda još nije stigla |
| Usmjeravanje preko SF++ lanca… | Poruku usmjerava/privremeno sprema lanac Store & Forward Plus Plus |
| Potvrđeno na SF++ lancu | Dostava potvrđena preko SF++ lanca |
| Greška | Dostava nije uspjela — dodirnite stanje za određeni razlog (vidi [Greške dostave](#greške-dostave)) |

Dodirnite stanje ispod bilo koje poruke koju ste poslali za otvaranje detalja dostave. Za neuspjelu poruku ili izravnu poruku označenu **Preneseno, primatelj nije potvrdio**, odaberite **Pošalji ponovno** za ponovno slanje. Poruka zadržava svoje mjesto u razgovoru, a njezino stanje kreće ispočetka. **Pošalji ponovno** se ne nudi za **Kanal/ključ se ne podudara** ili **Poruka je prevelika za slanje**, što drugi pokušaj ne može popraviti, niti u arhiviranom razgovoru.

Isti dijaloški okvir navodi čvor koji je prosljedio poruku: za poruku na kanalu čvor koji ju je prosljedio, a za izravnu poruku čvor koji je prosljedio potvrdu natrag, kao što je **Potvrdu prosljedio Greben (0x5A)**. Paket nosi samo zadnji bajt ID-a čvora koji prosljeđuje, pa je ime najbolje podudaranje aplikacije među čvorovima koje poznaje i može biti pogrešno. Redak se ne pojavljuje kad prosljeđivanje nije zabilježeno, kad je potvrda došla izravno od primatelja ili kad je vaš čvor dobio poruku preko MQTT-a. Potvrda koja je prešla MQTT most, a zatim do vašeg čvora stigla preko LoRa-e, navodi svoj zadnji LoRa prosljeditelj, ako vaš čvor ima firmver 2.7.5 ili noviji.

### Greške dostave

Kad poruka ne uspije doći, indikator greške pokazuje što nije u redu:

| Greška | Značenje | Što učiniti |
|-------|---------|------------|
| Nema rute | Ne postoji put do odredišnog čvora | Primatelj možda nije na mreži ili je izvan dometa mesh mreže. Pokušajte kasnije ili se približite. |
| Nema radijskog sučelja | Nema dostupnog radijskog sučelja za slanje | Provjerite je li vaš čvor povezan i dostupan. |
| Dostava na mesh nije uspjela | Pokušaji iscrpljeni. Ista oznaka pokriva tri uzroka — prosljeditelj odbija (NAK), obični istek vremena i ponestanak ponovnih prijenosa. Poruka koju je prosljeditelj već potvrdio zadržava **Dostavljeno na mesh** ili **Preneseno, primatelj nije potvrdio** kad iscrpe ponovni prijenos | Približite se, poboljšajte signal ili pričekajte da se uvjeti poboljšaju. Dodirnite grešku za određeni uzrok. |
| Ograničena brzina | Mesh vas guši jer šaljete prebrzo | Pričekajte prije ponovnog slanja. |
| Nije ovlašteno | Odredište je odbilo zahtjev | Provjerite imate li ispravan kanal i ključeve za taj čvor. |
| Primatelju treba vaš ključ | Šifriranje izravne poruke nije moglo dovršiti jer drugi čvor još nema vaš javni ključ | Razmijenite informacije o čvoru — ključ putuje s njima. Često kod prve izravne poruke novom kontaktu. |
| Ključ primatelja nije dostupan | Nemate javni ključ primatelja | Pričekajte da stignu informacije o njegovom čvoru, ili ga zamolite da ih emitira. |
| Šifrirana poruka nije mogla biti poslana | Šifriranje nije uspjelo za ovu izravnu poruku | Provjerite jesu li oba čvora razmijenila ključeve i na kompatibilnom firmveru. |
| Administratorska sesija istekla | Daljinska administratorska sesija je istekla | Ponovno otvorite postavke daljinskog čvora za novu sesiju. |
| Administratorski ključ nije ovlašten | Ciljni čvor ne prihvaća vaš administratorski ključ | Provjerite podudara li se administratorski ključ na oba čvora. |
| Kanal/ključ se ne podudara | Kanal/ključ odredišta se ne podudara | Provjerite dijele li oba čvora isti kanal i PSK. |
| Poruka je prevelika za slanje | Poruka prelazi najveću veličinu korisnog tereta | Skratite poruku i pokušajte ponovno. |
| Nema odgovora aplikacije | Aplikacija ili dodatak nije odgovorio na zahtjev | Pokušajte ponovno ili provjerite stanje odredišne aplikacije ili modula. |
| Ograničenje duty cycle | Dostignuto regionalno ograničenje emitiranja | Pričekajte da se prozor duty cycle resetira. |
| Neispravan zahtjev | Neispravan ili pogrešan zahtjev | Pokušajte ponovno nakon ažuriranja ili ponovnog pokretanja aplikacije ako se ponavlja. |

> 💡 **Savjet:** Većina grešaka dostave riješi se sama. Ako je čvor povremeno dostupan, mesh će ponovno pokušati. Za stalne greške **Nema rute** provjerite jesu li srednji Router čvorovi na mreži.

## Značajke poruka

### Brzi razgovor

Unaprijed postavljene poruke za brzu komunikaciju, korisne kad tipkanje nije praktično (rukavice, mali zaslon, hitno):

- Redak brzog razgovora skriven je dok ga ne uključite. Otvorite razgovor, dodirnite izbornik s tri točke na gornjoj traci, zatim dodirnite **Prikaži izbornik brzog razgovora**. **Sakrij izbornik brzog razgovora** ponovno ga sklanja.
- Redak ima jedan ugrađeni unos, 🔔 zvono za upozorenje. Dodaje poruku upozorenja koja sadrži znak zvona, a klijenti koji to podržavaju označavaju je kao upozorenje. Svaki drugi gumb na retku je onaj koji ste sami napravili.
- Dodajte, uredite, preslažite i obrišite vlastite unose iz istog izbornika — dodirnite **Opcije brzog razgovora**.

![Opcija brzog razgovora](../../assets/screenshots/messages_quick_chat.png)

Svaki unos brzog razgovora ima **Naziv** — oznaku gumba, ograničenu na pet znakova, pretvorenu u velika slova i automatski popunjenu iz teksta poruke — te **Poruku** koju nosi. Prekidač određuje što dodir na gumb radi. Novi unos počinje na **Odmah pošalji**, pa dodir šalje poruku odmah; isključite prekidač i oznaka se mijenja u **Dodaj u poruku**, što stavlja tekst u polje za unos da ga prvo uredite.

![Novi dijaloški okvir brzog razgovora s nazivom, porukom i prekidačem odmah pošalji](../../assets/screenshots/messages_edit_quick_chat.png)

### Pretraživanje poruka

Pretraga obuhvaća cijelu povijest bilo kojeg razgovora, s ekrana razgovora:

1. Otvorite razgovor (kanal ili izravnu poruku).
2. Dodirnite **ikonu pretrage** na gornjoj traci.
3. Upišite u polje **Traži poruke…**. Pretraga se izvodi dok tipkate, kroz sve spremljene poruke u tom razgovoru.
4. Koristite brojač rezultata **N / M** i **strelice prethodno / sljedeće** za skakanje između podudaranja, koja su istaknuta u razgovoru.

![Traka za pretragu poruka s brojačem rezultata i strelicama prethodno/sljedeće](../../assets/screenshots/messages_search_bar.png)

Pretraga ostaje unutar razgovora iz kojeg ste je pokrenuli i ne seže do drugih kanala ili kontakata. Pretražuje poruke spremljene na vašem telefonu, pa radi izvan mreže.

### Filtar poruka

Izbornik s tri točke razgovora također vodi do filtra poruka, koji skriva poruke koje sadrže riječi koje navedete. **Filtar poruka** otvara njegove postavke, **Prikaži N filtriranih** otkriva što je skriveno u ovom razgovoru, a **Isključi filtar ovdje** ga gasi samo za ovaj razgovor. Popis riječi pogledajte u [Postavke — Moduli i administracija](settings-module-admin).

### Balončići poruka

Poruke se prikazuju kao balončići u razgovoru — poslane poruke desno, primljene lijevo. Svaki balončić pokazuje pošiljatelja, vremensku oznaku i stanje dostave. Poruke s odgovorima uz odgovor uključuju citirani pregled izvorne poruke iznad njega.

### Oblikovanje teksta

Poruke podržavaju jednostavan umetnuti **Markdown**. Primljene poruke prikazuju oblikovanje bez znakova sintakse:

| Vrsta | Sintaksa | Prikazuje se kao |
|------|--------|------------|
| Podebljano | `**bold**` | **podebljano** |
| Kurziv | `*italic*` | *kurziv* |
| Precrtano | `~~strike~~` | ~~precrtano~~ |
| Kod u retku | `` `code` `` | jednakim razmakom `code` |
| Poveznica | `[label](https://example.com)` | **oznaka** na koju se može dodirnuti |

Pri sastavljanju fokusirajte polje za poruku i upišite najmanje tri znaka za prikaz **trake za oblikovanje** ispod unosa. Odaberite tekst i dodirnite stil za njegovo omatanje (ponovnim dodirom uklanjate); bez odabira stil umeće prazan par s kursorom između oznaka. Gumb poveznice otvara dijaloški okvir za unos URL-a. Dok tipkate, polje prikazuje oblikovan tekst, ali poruka koju šaljete i dalje sadrži znakove Markdowna.

Oblikovanje se prenosi kao doslovni znakovi na mesh mreži, istim bajtovima koje šalje Apple klijent. Klijenti koji ne podržavaju Markdown (stariji programi, obični firmverski klijenti) prikazuju sirove znakove `**`/`~~`. URL-ovi, adrese e-pošte i telefonski brojevi automatski se pretvaraju u poveznice, bez obzira koristite li Markdown.

### Spominjanja

Upišite `@` dok sastavljate da spomenete čvor — izbornik predlaže odgovarajuće kontakte dok tipkate. U primljenoj poruci spominjanje se pojavljuje kao istaknuti čip s imenom čvora; dodirnite ga za izravan skok na stranicu detalja tog čvora.

### Reakcije

Reagirajte na poruke emojijem:
- **Držite dodirom** poruku — ili je dvaput dodirnite — za prikaz trake brze reakcije iznad balončića. Otvaranje trake ne šalje ništa.
- Traka se čita s lijeva: **Više radnji s porukom** (tri točke), **Više reakcija** (dodaj), zatim vaši najčešće korišteni emoji, najčešći odmah uz gumb dodavanja.
- Dodirnite emoji na traci da ga pošaljete; dodirnite **Više reakcija** za otvaranje punog birača, ili bilo gdje izvan
  trake za odbacivanje bez slanja. Reakcija je pravi mesh paket, pa odlazi
  tek kad odaberete emoji.
- Reakcije se pojavljuju ispod balončića poruke
- Više korisnika može reagirati na istu poruku
- Reagirajte na vlastite poruke ili na tuđe
- Dodirnite i zadržite značku reakcije za otvaranje iste trake
- Dodirnite značku reakcije za vidjeti tko je reagirao. Primljena reakcija navodi čvor koji ju je prosljedio, a detalji dostave vaše reakcije navode prosljeditelja na isti način kao poslana poruka

![Značke emoji reakcija prikazane ispod poruke](../../assets/screenshots/messages_reaction.png)

Reakcije troše manje propusnosti mesh mreže od punih tekstualnih poruka.

### Odgovaranje

**Prevucite poruku udesno** za odgovor na nju — sastavljač se otvara s tom porukom citiranom.
Prevlačenje preko praga odgovora aktivira radnju; ako pustite prije toga, vraća se bez slanja.
Odgovor je također u listu radnji, do kojeg se dolazi držanjem dodirom pa dodirom na **Više radnji s porukom**.

### Razdjelnici dana

Poruke su grupirane po danu. Razdjelnik iznad prve poruke svakog dana glasi **Danas** ili **Jučer** za dva najnovija dana,
a za starije sam datum.

### Skok na najnovije

Pomicanje unatrag kroz razgovor pojavljuje kontrolu za skok na najnovije. Kad poruke stignu dok ste pomaknuti prema gore,
imenuje zadnjeg pošiljatelja i dodaje broj ostalih nepročitanih poruka.
Taj broj su poruke, a ne osobe: pet nepročitanih od jedne osobe
čita se kao njezino ime **+4**.

### Radnje s porukom

Držite dodirom ili dvaput dodirnite poruku za otvaranje trake brze reakcije, zatim dodirnite **Više radnji s porukom**
(ikona s tri točke na traci) za otvaranje lista radnji. Red emojija ide preko vrha lista — tu žive reakcije. Ispod njega,
**Potpisano · provjereno** pojavljuje se na poruci čiji je potpis vaš čvor provjerio prema ključu pošiljatelja, a
**Dostava dokazana**, **Dokaz dostave nije uspio** ili **Dokaz dostave nije provjeren**
pojavljuje se kad potvrda vaše poruke nosi dokaz dostave. Slijede vremenska oznaka poruke i stanje dostave,
a za primljenu poruku čvor koji ju je prosljedio do vas, kao što je **Prosljeđeno preko Grebena (0x5A)**.
Nijedan prosljeditelj se ne prikazuje za poruku koju ste čuli izravno od pošiljatelja ili onu koju je vaš čvor dobio preko MQTT-a.
Poruka koja je prešla MQTT most, a zatim do vašeg čvora stigla preko LoRa-e,
prikazuje svoj zadnji LoRa prosljeditelj, ako vaš čvor ima firmver 2.7.5 ili noviji.
Zatim slijede ove radnje:

- **Odgovori** — citiraj poruku u svom odgovoru
- **Kopiraj** — kopiraj tekst poruke u međuspremnik
- **Prevedi** — prevedi primljenu poruku na jezik vašeg uređaja i prebacuj se između izvornog i prevedenog teksta (samo verzija za Google Play; koristi prijevod na uređaju). Prvi prijevod na jedan jezik traži preuzimanje jednokratnog jezičnog modela i navodi njegovu veličinu, pa prevodi jednom kad preuzimanje završi. Ako preuzimanje ne uspije, ili je poruka već na vašem jeziku, aplikacija to kaže umjesto da prevodi
- **Odaberi** — pokreni višestruki odabir, da možete raditi s više poruka odjednom
- **Utišaj poruke s ovog uređaja na ovom kanalu** — (samo kanali, ne vaše vlastite poruke) odaberite duljinu utišavanja s popisa. Poruke se i dalje spremaju i vidljive su; isključeni su samo obavijesti i zvuk, i to samo na tom jednom kanalu. Pored naziva utišanog uređaja pojavljuje se mala ikona zvučnika, a ista stavka izbornika postaje **Uključi ovaj uređaj na ovom kanalu**. Utišavanje preživljava ponovno pokretanje aplikacije
- **Obriši** — ukloni poruku s ovog telefona. Radi na bilo kojoj poruci u razgovoru, vašoj ili tuđoj, i ne uklanja je s tuđeg čvora ili telefona

### Prioritet poruka

Aplikacija šalje svaku poruku koju sastavite istim, zadanim prioritetom —
nema razine za hitnost ili upozorenje koju biste birali, a ništa u aplikaciji ne podiže izravnu poruku
iznad emitiranja na kanal. Eventualno određivanje prioriteta među njima odvija se u firmveru, a ne ovdje.
(Aplikacija ipak označava neki vlastiti interni promet, poput administratorskih paketa i paketa traceroutea,
kao pouzdan ili u pozadini, ali to nije nešto što kontrolirate iz sastavljača poruka.)

### Ograničenja poruka

- **Najveća duljina:** 200 bajtova (otprilike 200 znakova za ASCII tekst)
- Ograničenje od 200 bajtova vrijedi za sastavljač u aplikaciji — sama granica korisnog tereta mesh mreže je 233 bajta, pa poruke od drugih pošiljatelja (npr. Funkcije aplikacije) mogu stići malo duže
- **Ograničenje brzine:** Mesh provodi pravednu raspodjelu emitiranja; veliki broj poruka može biti usporen
- **Dostava:** Poruke se automatski ponovno šalju ako potvrda nije primljena

## Najbolje prakse

- Koristite kanale za grupnu koordinaciju
- Koristite izravne poruke za privatnu komunikaciju od osobe do osobe
- Držite poruke kratkima — propusnost mesh mreže je ograničena
- Postavite šifriranje za osjetljive komunikacije

## Srodne teme

- [Čvorovi](nodes) — dodirnite čvor za početak izravne poruke
- [Postavke — Uređaj i korisnik](settings-radio-user) — konfiguracija šifriranja kanala i unaprijed postavki
- [MQTT](mqtt) — povežite poruke kanala s internetom
- [Konfiguracija kanala](https://meshtastic.org/docs/configuration/radio/channels) — detaljne postavke kanala na meshtastic.org
