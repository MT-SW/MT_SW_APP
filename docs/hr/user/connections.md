---
title: Veze
parent: Korisnički priručnik
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Veze

MT_SW podržava više načina veze za komunikaciju između vašeg telefona ili računala i čvora.

## Bluetooth (BLE)

Bluetooth Low Energy zadani je i najčešći način veze na Androidu.

### Uparivanje uređaja

1. Uključite čvor. Većina čvorova odmah nakon pokretanja objavljuje se putem Bluetootha, pa nema posebnog načina uparivanja koji treba uključiti. Čvorovi sa zaslonom u boji isporučuju se s isključenim Bluetoothom, pa ga prvo uključite u izborniku čvora na zaslonu.
2. Otvorite aplikaciju i idite na karticu **Poveži**.
3. Dodirnite **Traži Bluetooth uređaje**. Obližnji mesh čvorovi pojavljuju se na popisu.
4. Odaberite svoj čvor s popisa.
5. Android traži uparivanje. Ako čvor ima zaslon, prikazuje šesteroznamenkasti PIN. Upišite ga u Android dijalog. Ako čvor nema zaslon, PIN je `123456`.

![Traženje Bluetooth uređaja, s pronađenim čvorom na popisu](../../assets/screenshots/connections_bluetooth_scan.png)

### Povezivanje pomoću QR koda ili NFC oznake

Neki čvorovi dolaze s kodom za povezivanje, otisnutim na naljepnici ili prikazanim na zaslonu čvora. Skenirajte ga kamerom telefona ili otvorite plutajući gumb na kartici **Poveži**, dodirnite **Skeniraj QR kod za povezivanje** i usmjerite ga na kod. Isti gumb prima i poveznicu zalijepljenu kao URL. Kod može doći i s NFC oznake: približite telefon oznaci koja sadrži oblik poveznice `meshtastic://meshtastic/connections`, ili prvo iz gumba odaberite **Skeniraj NFC kod za povezivanje**. Aplikacija pita želite li se povezati i prikazuje adresu čvora, a uz nju i PIN za uparivanje ako ga kod sadrži. Dodirnite **Poveži** i aplikacija kopira PIN i upari uređaje. Do Androida 16 aplikacija sama unosi PIN, a ako to Android odbije, dijalog za uparivanje to pita umjesto nje; na Androidu 17 dijalog za uparivanje pita, a vi ga zalijepite. MT_SW opcija: ako ste uključili izbornik za uvoz u gornjoj traci (Postavke, MT_SW funkcije), isti izbornik je umjesto plutajućeg gumba gumb plus na vrhu kartice **Poveži**. Na iPhoneu/iPadu izbornik skenira kamerom (iOS traži dopuštenje za kameru) ili prima poveznicu kao URL; NFC oznake tamo nisu dostupne.

Skenirani kod koji nije kod za povezivanje mesh čvora, ili kod s adresom koju aplikacija ne može koristiti, prikazuje poruku "Taj kod nije kod za povezivanje mesh mreže." i ni na što se ne povezuje. Mrežna adresa treba računalo, a USB adresa treba naziv priključka. PIN u kodu koji nije šesteroznamenkasti broj od 100000 do 999999 (dakle bez vodeće nule) se zanemaruje, a uparivanje ga traži kao i obično.

Da biste napravili kôd za povezivanje čvora s kojim ste spojeni, dodirnite **Ispiši naljepnicu** na kartici veze. Ispisuje naljepnicu za povezivanje na pisaču naljepnica Niimbot D110 ili B1, na isti način kao što se [kontakt ispisuje kao značka](nodes#printing-a-name-tag), s nazivima čvora pored koda ispod trake SCAN TO CONNECT na svakoj duljini naljepnice. Donji redak kaže kako skeniranje uspostavlja vezu (Bluetooth, Wi-Fi ili Ethernet, uz „PIN“ kad kôd sadrži PIN) i dodaje ID čvora gdje stane; kartica B1 ima ID čvora u zasebnom retku, a njegova naljepnica od 70 mm kaže kako skeniranje uspostavlja vezu ispod kratkog naziva, s ID-om čvora u traci uz dno. Gumb se pojavljuje na Android telefonu s Bluetoothom, za čvor povezan preko Bluetootha ili mreže; USB veza nema kôd za dijeljenje.

> 🔒 **Sigurnost:** Kad je čvor povezan putem Bluetootha i uparuje se fiksnim PIN-om od 100000 do 999999, kod sadrži taj PIN, pa svatko tko skenira naljepnicu može se upariti s čvorom. Isključite **Uključi PIN za uparivanje** u listu za ispis da ispišete samo adresu. PIN se nikad ne ispisuje kao tekst, a aplikacija ga nikad ne postavlja niti mijenja. Čvor povezan preko mreže, ili onaj koji se upari nasumičnim PIN-om ili nikakvim, dobiva kod bez PIN-a.

Za promjenu načina uparivanja, ili za uključivanje Bluetootha na čvoru koji ga isporučuje isključenog, otvorite **Postavke → Konfiguracija uređaja → Bluetooth**. Pogledajte [Postavke — Uređaj i korisnik](settings-radio-user). Za više informacija pogledajte [konfiguraciju Bluetootha](https://meshtastic.org/docs/configuration/radio/bluetooth) na meshtastic.org.

Koristite izbornik načina veze, redak gumba u obliku segmenata ispod kartice veze, za prebacivanje između Bluetooth, Mreža i USB načina (aktivan je uvijek jedan):

![Zaslon Veze s izbornikom načina veze koji prikazuje Bluetooth, Mreža i USB](../../assets/screenshots/connections_transport_filters.png)

Na hardveru bez Bluetooth LE izbornik ne prikazuje **Bluetooth**, a na hardveru bez USB hosta ne prikazuje **USB**. Kad je **Mreža** jedini preostali način, izbornik je sakriven.

> 💡 **Savjet:** Ako se vaš čvor ne pojavljuje, provjerite da nije već povezan s drugim telefonom ili da nije izvan dometa.

Zaslon imenuje sve na strani aplikacije što blokira pretraživanje, uz rješenje:

| Što vidite | Što to znači |
|---|---|
| Kartica koja traži **Obližnji uređaji** | Dozvola nije odobrena. **Odobri dozvolu** je traži; kad Android prestane pitati, gumb postaje **Otvori postavke**. |
| **Bluetooth je isključen** | Adapter je onemogućen — kartica otvara Bluetooth postavke. |
| **Bluetooth pretraživanje također treba lokacijske usluge** | Samo Android 11 i stariji: dozvola je odobrena, ali je sistemska sklopka lokacije isključena. |
| Nema kartice, a pod zaglavljem piše **Nema viđenih Bluetooth uređaja** | Ništa na ovoj strani ne blokira pretraživanje. Čvor je izvan dometa, isključen ili već povezan drugdje. |

Objašnjenje se nalazi na toj kartici, a ne na gumbu za pretraživanje: dodirivanje **Traži Bluetooth uređaje** nakon što ste jednom odbili traži od Androida ponovno izravno.

### Stanje veze

Ikona kartice **Poveži** u navigacijskoj traci pokazuje stanje veze bojom:

| Ikona | Stanje | Opis |
|------|-------|-------|
| 🟢 | Povezano | Aktivna veza s čvorom. Oznaka prikazuje način veze u upotrebi: Bluetooth, Wi-Fi ili USB |
| 🟠 | Povezivanje | Povezivanje, učitavanje konfiguracije čvora i popisa čvorova ili ponovno povezivanje nakon prekida s odbrojavanjem do sljedećeg pokušaja |
| 🔴 | Nije povezano | Nema aktivne veze ili je aplikacija prestala pokušavati nakon greške. Dodirnite **Poveži** za novi pokušaj |
| 🟡 | Uređaj spava | Čvor za uštedu energije prekinuo je Bluetooth vezu kako bi spavao. Aplikacija čeka da se probudi i ponovno poveže, ne javlja grešku |

Ovo su četiri stanja koja aplikacija prikazuje. "Uređaj spava" je normalno kod konfiguracija za uštedu energije i ne zahtijeva nikakvu radnju.

Tijekom povezivanja indikator stanja prikazuje trenutačno stanje veze. Dodirnite **Prekini povezivanje** za odustajanje od pokušaja:

![Stanje povezivanja](../../assets/screenshots/connections_connecting.png)

Redak stanja navodi korak koji je u tijeku: povezivanje s uređajem, zatim učitavanje njegove konfiguracije i popisa čvorova. Korak koji traje manje od pola sekunde se preskače i ne bljesne na zaslonu. Nakon prekida odbrojava do sljedećeg pokušaja. **Čeka povezivanje** znači da neki drugi dio aplikacije koristi vezu, na primjer ažuriranje firmvera preko USB-a; veza počinje kad to završi. Kad pokušaj ne uspije, redak ispod kaže zašto:

| Poruka | Što učiniti |
|---|---|
| Uređaj nije pronađen | Uključite čvor i približite se. |
| Nije moguće povezati se | Odspojite čvor od druge aplikacije ili uređaja. Inače se približite ili zaboravite čvor u Bluetooth postavkama i ponovno ga uparite. |
| Uređaj treba uparivanje | Uparite se kad sustav to zatraži, PIN-om s zaslona čvora ili njegovim fiksnim PIN-om ako je postavljen. |
| Uređaj je odbio vezu | Obično nedostaje uparivanje: pokušajte ponovno i upišite PIN kad se to zatraži. |
| Uparivanje nije uspjelo | Provjerite PIN i ponovno se upari. |
| Veza je prekinuta | Približite se. Aplikacija nastavlja pokušavati. |
| Bluetooth je isključen | Uključite ga. Na Androidu 11 i starijem poruka navodi i lokacijske usluge, koje su tamo potrebne za pretraživanje. |

Izvorna poruka greške platforme ide u dnevnik aplikacije, a ne na karticu.

Kad je veza uspostavljena, kartica veze prikazuje ime čvora i verziju firmvera, jačinu signala preko Bluetootha te LoRa unaprijed postavku modema i regiju, npr. "Dugi domet - brzo · Sjedinjene Američke Države". Čvor s prilagođenim postavkama modema prikazuje **Prilagođeno** umjesto unaprijed postavke. Dodirnite redak unaprijed postavke za otvaranje LoRa zaslona.

Dok čvor nije odabran, kartica veze glasi **Nije odabran uređaj**. Okno bez popisa to navodi ispod naslova, s napomenom:

| Okno | Što prikazuje |
|---|---|
| Bluetooth | **Nema viđenih Bluetooth uređaja**, i "Provjerite da ste u dometu uređaja." Pokrenite pretraživanje iz zaglavlja. |
| Mreža | **Nema viđenih mrežnih uređaja**, i "Provjerite da ste povezani na istu mrežu kao i uređaj." Prikazuje se samo dok ništa nije otkriveno i dok su **Nedavni mrežni uređaji** prazni. **Dodaj uređaj ručno…** stoji ispod. |
| USB | **Nije otkriven USB uređaj**, i "Spojite uređaj USB kabelom s podacima za serijsku vezu." U pregledniku **Nema dodanih serijskih uređaja**, s uputom na **Dodaj serijski uređaj…**. |

### Rješavanje problema s Bluetoothom

- **Čvor nije pronađen:** Isključite Bluetooth pa ga ponovno uključite. Na Androidu 11 i starijem provjerite jesu li uključene i sistemske lokacijske usluge. Te verzije ne vraćaju rezultate pretraživanja bez njih.
- **Bluetooth pretraživanje nije moglo započeti:** Pokušajte ponovno, a ako se ponavlja, isključite i uključite Bluetooth.
- **Veza se prekida:** Približite se čvoru; provjerite ima li smetnji.
- **Uparivanje nije uspjelo ili nije završeno:** Provjerite je li odobrena dozvola **Obližnji uređaji**, pa se ponovno upari.
- **Uparivanje odbijeno:** Zaboravite uređaj u Bluetooth postavkama Androida i pokušajte ponovno.
- **Nije moguće uspostaviti stabilnu vezu nakon više pokušaja:** Aplikacija je prestala pokušavati nakon tri neuspjela rukovanja. Čvor koji ovdje stalno pada obično se ruši pri ponovnom povezivanju. Isključite napajanje čvora pa ga ponovno uključite, zatim ga dodirnite na kartici **Poveži** za novi pokušaj.

## USB serijska veza

USB veze nude žičanu alternativu, korisnu za računalo ili kad Bluetooth nije dostupan.

### Postavljanje

1. Spojite čvor s telefonom USB kabelom za podatke. Kabeli samo za punjenje nemaju podatkovne žice, pa se čvor na njima nikad ne pojavi na popisu.
2. Aplikacija traži USB dozvolu. Dodirnite **Dopusti**.
3. Veza se uspostavlja automatski.

> ℹ️ **Napomena:** USB veze zahtijevaju podršku za OTG na Android uređajima.

### Rješavanje problema s USB-om

- **USB dozvola odbijena:** Iskopčajte čvor i ponovno ga spojite. Android pita ponovno pri ponovnom povezivanju.
- **Nema čvora na popisu:** Provjerite prenosi li kabel podatke, a ne samo struju, i podržava li telefon OTG.

## TCP/IP (mreža)

Neki mesh čvorovi podržavaju Wi-Fi/Ethernet povezivost, što omogućuje TCP veze preko vaše lokalne mreže. Prvo spojite čvor na mrežu. Povežite se s njim putem Bluetootha ili USB-a, otvorite **Postavke → Konfiguracija uređaja → Mreža** i pod **Wi-Fi opcije** uključite **WiFi omogućen** te upišite **SSID** i **Lozinku**. Zaslon Mreža pojavljuje se samo za čvorove čiji hardver podržava Wi-Fi ili Ethernet. Kad čvor dobije adresu, vratite se i povežite se s njim preko mreže.

### Povezivanje preko mreže

1. Provjerite je li čvor na istoj lokalnoj mreži kao i vaš telefon ili računalo.
2. Na kartici **Poveži** odaberite **Mreža** u izborniku načina veze.
3. Odaberite čvor na jedan od dva načina:
   - **Traži mrežne uređaje**: uključite ovo za automatsko otkrivanje čvorova koji se objavljuju na lokalnoj mreži (mDNS / `_meshtastic._tcp`). Otkriveni uređaji pojavljuju se na popisu; dodirnite jedan za povezivanje.
   - **Dodaj uređaj ručno…**: upišite IP adresu (ili ime računala) čvora i port (zadano: `4403`), ili URL `ws://` ili `wss://` za pristup putem WebSocketa (dolje).
4. Prethodno korištene mrežne adrese pamte se pod **Nedavni mrežni uređaji** za ponovno povezivanje (dodirnite i držite za uklanjanje).

### WebSocket

Čvor čiji firmver poslužuje WebSocket telefonsko API odgovara na `/api/v1/ws`. Objavljeni firmver to još ne poslužuje. Upišite adresu kao URL, npr. `ws://192.168.1.50` ili `wss://meshtastic.local:9443`. Putanja je zadano `/api/v1/ws`, a port ide u URL, pa se polje porta ne koristi. Čvorovi koriste samopotpisani certifikat kojemu aplikacija ne vjeruje, zato na Androidu i na računalu povežite s `ws://`.

Ako čvor nema ništa na `/api/v1/ws`, aplikacija kaže da njegov firmver još ne podržava WebSocket veze i da ažurirate firmver ili se povežete preko TCP-a. Ako odbije vezu iz drugog razloga ili adresa ima drugu putanju, aplikacija kaže da provjerite je li putanja `/api/v1/ws` i ima li firmver WebSocket API. Aplikacija odbija WebSocket adresu na portu `4403`, TCP API čvora, i onu čija shema ne odgovara portu: `ws://` na `443` ili `9443`, portovima na kojima firmver poslužuje TLS. Adrese koje se razlikuju samo u velikim i malim slovima u shemi ili hostu, ili u zadanom portu (`80` za `ws://`, `443` za `wss://`) jesu isti uređaj.

Otkrivanje mreže koristi mDNS, koji radi samo kad su telefon i čvor na istoj podmreži. Ako telefon uopće nije na Wi-Fi-ju, aplikacija upozorava da mrežno pretraživanje možda neće ništa naći. Na Androidu 17 i novijem aplikacija treba **Dozvolu za lokalnu mrežu** da bi uopće dosegnula čvor na vašem Wi-Fi-ju, ne samo da bi ga otkrila, pa ručni upis adrese ne zaobilazi odbijenu dozvolu. Odobrite je s kartice na zaslonu Mreža ili u odjeljku **Dozvole** u **Postavkama**. Čvor na javnoj adresi ili onaj do kojeg se dolazi preko VPN-a ne treba dozvolu.

### Kad koristiti TCP

- Čvor je na istoj lokalnoj mreži
- Testiranje sa simuliranim čvorom
- Okruženja u kojima Bluetooth ima smetnje

### Wi-Fi postavljanje za mPWRD-OS

**Postavke → Wi-Fi postavljanje za mPWRD-OS** je zaseban, uži alat. Šalje Wi-Fi podatke putem Bluetootha samo uređajima **mPWRD-OS**, koristeći njihov vlastiti protokol. Ne konfigurira Wi-Fi na običnom mesh čvoru. Dostupan je na Androidu, računalu i webu.

1. Otvorite zaslon i pričekajte dok aplikacija traži putem Bluetootha, zatim dodirnite svoj uređaj na popisu. Svaki redak prikazuje ime uređaja i jačinu signala te njegovu Bluetooth adresu tamo gdje je platforma javlja (Android i računalo na Linuxu). Na macOS-u, iOS-u i u pregledniku platforma skriva adresu, pa birajte po imenu. Dodirnite **Ponovno traži** ako uređaj nije na popisu. U pregledniku **Odaberi uređaj** otvara popis preglednika.
2. Poveznica koja imenuje uređaj po adresi prvo prikazuje tu adresu i gumbe **Poveži** i **Odustani**. Usporedite adresu s onom na uređaju, pa dodirnite **Poveži**. Tamo gdje platforma ne javlja adrese, poveznica se ne može koristiti: zaslon to kaže i sami birate uređaj.
3. Dodirnite **Traži mreže**, zatim odaberite mrežu iz **Dostupne mreže** ili uključite **Skrivena mreža** i upišite ime u **Naziv mreže (SSID)**.
4. Upišite **Lozinku** i dodirnite **Primijeni**.
Kad se uređaj pridruži mreži, zaslon prikazuje **Uređaj povezan** s njegovom **IP adresom** (**IP nedostupan** ako nije javio jednu) i karticu **Dovrši postavljanje uređaja** sa zadanom prijavom i gumbom **Otvori SSH klijent**. Prijavite se putem SSH-a da promijenite zadano korisničko ime i lozinku.

Ako pretraga javi **Nema pronađenih mreža** ili potpuno ne uspije, približite telefon uređaju i pretražite ponovno. Ako se pojavi **Primjena Wi-Fi konfiguracije nije uspjela**, provjerite lozinku i pokušajte ponovno.

## Nakon prve veze

Biti povezan nije isto što i moći odašiljati.

Čvor iz tvornice nema postavljenu LoRa regiju i ne odašilje dok je ne postavite. Kad prvi put spojite takav čvor, aplikacija otvara vođeno postavljanje, a kartica **Poveži** prikazuje karticu **Postavite regiju** koja ga ponovno otvara. Postavljanje počinje uvodom (**Dalje**, ili **Ne sada** za izlazak) i vodi kroz četiri izbora prije sažetka:

1. **Regija.** Pretražite popis za regiju u kojoj ste. Aplikacija predlaže onu koja odgovara vašim postavkama jezika i regije; potvrdite je ili odaberite drugu. **Dalje** ostaje nedostupno dok se ne odabere regija.
2. **Unaprijed postavka.** Unaprijed postavka modema određuje domet i brzinu mreže, a svi na mreži koriste istu. **Spremi** zapisuje regiju i unaprijed postavku zajedno. Na firmveru starijem od 2.8 čvor se nakon spremanja ponovno pokreće, a postavljanje se nastavlja kad se ponovno poveže.
3. **Ime.** Upišite imena koja drugi vide na popisima čvorova i na kartama. Na firmveru koji to nudi stranica ima i **Poruku statusa**. **Spremi** zapisuje imena, a **Preskoči** prelazi dalje bez spremanja. Licencirani operateri preskaču ovu stranicu.
4. **Obližnje mreže.** Na čvoru s modulom [Mesh Beacon](discovery#mesh-beacon) uključite **Slušaj svjetionike** da zadržite pozivnice iz obližnjih mreža, zatim dodirnite **Pridruži se** ili **Dodaj kanal** na onoj koju ste čuli.

Postavljanje piše samo na čvor s kojim ste povezani i samo dok ta veza traje. Ako zatvorite postavljanje, aplikacija ga za taj čvor sama više ne otvara. Kad je regija postavljena, kartica se više ne prikazuje. Zaslon **Postavke** ima redak za vaš čvor koji glasi **Postavi uređaj** dok regija nije postavljena, a nakon toga **Uredi postavke uređaja**.

Kad je regija postavljena, kartica također upozorava ako je čvor samo za primanje: kartica **Odašiljanje je isključeno**, s tekstom "Ovaj uređaj može primati, ali ništa neće slati preko LoRa-e." Dodirnite je za otvaranje LoRa zaslona i ponovno uključite **Odašiljanje omogućeno**. Nepostavljena regija već zaustavlja odašiljanje čvora, pa aplikacija to navodi prvo i zadržava karticu odašiljanja dok ne postavite regiju.

Ove kartice prikazuju se samo za čvor s kojim ste povezani kad nije u upravljanom načinu i kad su njegove postavke upisive.

Za više informacija pogledajte [Postavke — Uređaj i korisnik](settings-radio-user#lora-konfiguracija).

### Transparentni način

Čvor u transparentnom načinu služi kao uređaj za drugi program, kao što je meshtasticd. Prosljeđuje sirove LoRa okvire tom programu i ništa drugo, pa poruke, položaji, ažuriranja čvorova i daljinska administracija ne rade iz aplikacije.

Kad se povežete s čvorom koji ima uključen transparentni način, aplikacija prikazuje obavijest s dva izbora:

- **Isključi** briše transparentni način i ostavlja sve ostale LoRa postavke kakve jesu. Time se zaustavlja svaki domaćin koji koristi čvor kao svoj uređaj. Aplikacija javlja uspjeh kad čvor potvrdi da je postavka isključena. Ako čvor i dalje javlja da je uključena ili ne odgovara, obavijest to kaže i nudi **Pokušaj ponovo**.
- **Ostavi uključeno** zatvara obavijest. Kartica **Transparentni način je uključen** ostaje na kartici **Veze** za cijelu vezu; dodirnite je za ponovno otvaranje obavijesti. Obavijest se vraća i sljedeći put kad se povežete s čvorom.

Dok je transparentni način uključen, sastavljač poruka zamijenjen je redom koji kaže da je slanje isključeno, a ponovno slanje ili reakcija odbijaju se istim razlogom. Odgovor upisan u obavijest o poruci također se odbija, a obavijest kaže zašto.

Postavku možete promijeniti i u **Postavke → LoRa**, na kartici **Napredno**, za čvor s kojim ste povezani. Isključivanje tamo potvrđuje se na isti način: obavijest čita postavku i javlja rezultat. Uključivanje se također potvrđuje: spremanje završava kad čvor javi da je transparentni način uključen. Firmver koji ne podržava transparentni način ignorira postavku, a spremanje to tada javlja.

Zamjena vaših kanala iz poveznice ili QR koda, ili uvoz datoteke konfiguracije, ostavlja prozirni način rada onakvim kakav jest na čvoru.

## Prilagodljive obavijesti

Na Androidu 16 i novijem, **Postavke** imaju redak **Prilagodljive obavijesti** odmah iznad informativnog odjeljka (uz upravljanje obavijestima aplikacije). Stavlja jednu stvar koju birate u statusnu traku i obavijest usluge:

- **Stanje mreže:** sve o vašem čvoru — veza, koliko je čvorova na mreži, nepročitane poruke, baterija, vrijeme rada, opterećenje kanala i vrijeme emitiranja, promet (poslano, primljeno, neispravno, duplikati, prosljeđeno), razina šuma i opterećenje hardvera: procesor (CPU), RAM, flash, PSRAM i jačina Wi-Fi signala (što god čvor javlja). Statusna traka prikazuje čvorove na mreži, npr. `5/12`.
- **Prati čvor:** baterija, signal, uloga, opterećenje kanala i vrijeme emitiranja, promet te opterećenje procesora i memorije odabranog čvora (što je zadnje poslao), kad je zadnji put čuo, njegovi skokovi i udaljenost od vašeg čvora. Statusna traka prikazuje njegovu bateriju, ili koliko je prošlo otkad ga je čuo kad ne javlja bateriju. Odaberite čvor s popisa, s favoritima na vrhu, zatim onim zadnje čuvenim, ili ga potražite po imenu.

Dodirnite redak za pokretanje, prebacivanje na drugo ili zaustavljanje. Istovremeno radi samo jedno, i isključeno je dok ga ne pokrenete. Na detaljima čvora, **Prati u prilagodljivim obavijestima** izravno pokreće praćenje tog čvora.

Dok radi, redak kaže što prikazuje i ima gumb **Zaustavi**, a sama obavijest usluge ima radnju **Zaustavi prilagodljive obavijesti**. Oba zaustavljaju praćenje i ostavljaju uređaj povezanim; obavijest se vraća na uobičajeno stanje veze i statistiku mreže.

Prekinuta veza ne zaustavlja ga, nego prikazuje stanje veze dok se čvor ne vrati. Odspajanje, prelazak na drugi čvor, ili brisanje ili ignoriranje praćenog čvora zaustavlja ga. Ako redak kaže da su prilagodljive obavijesti za aplikaciju isključene, Android ga prikazuje kao običnu obavijest dok ih ne dopustite u postavkama sustava.

## Ponašanje pri ponovnom povezivanju

Aplikacija se pri pokretanju ponovno povezuje s posljednje odabranim čvorom. Način veze možete promijeniti na kartici **Poveži** u bilo kojem trenutku.

Čvor poslužuje jednu WebSocket vezu istovremeno. Kad je drugi program preuzme ("Drugi program je preuzeo WebSocket vezu ovog uređaja"), ili je čvor zatvori zbog prevelike poruke, aplikacija se sama ne ponovno povezuje, čak ni kad se mreža vrati. Ponovno se povežite s kartice **Poveži** da je vratite.

Za odspajanje dodirnite gumb za odspajanje na kartici **Poveži**:

![Odspajanje od čvora](../../assets/screenshots/connections_disconnect.png)

## Pločica brzih postavki

Na Androidu možete dodati pločicu **MT_SW_APP** u Brze postavke: povucite obavijesti prema dolje, dodirnite gumb za uređivanje (olovka) i povucite pločicu na mjesto.

- **Povezano** - pločica je uključena i prikazuje kratko ime vašeg čvora. Dodirnite je za odspajanje, isto kao gumb za odspajanje na kartici **Poveži**.
- **Povezivanje** - pločica je uključena i piše "Povezivanje". Dodirnite je za otkazivanje.
- **Nije povezano** ili **Uređaj spava** - pločica je isključena. Dodirnite je za ponovno povezivanje s čvorom koji ste zadnji odabrali.
- **Nije odabran uređaj** - dodirnite pločicu za otvaranje kartice **Poveži** i odaberite čvor.

Odspajanje zaboravlja odabrani čvor, pa nakon odspajanja pločica otvara karticu **Poveži**. Ako Android ne dopušta aplikaciji ponovno povezivanje u pozadini, pločica umjesto toga otvara aplikaciju i veza počinje odatle. Na zaključanom telefonu pločica traži da prvo otključate.

## Veze na računalu

Na računalu (Linux/macOS/Windows) aplikacija podržava:
- **Bluetooth (BLE)** — putem biblioteke Kable; radi na macOS-u, Linuxu i Windowsu
- **USB serijska veza** — glavni žičani način veze
- **TCP/IP** — za čvorove spojene na mrežu, ili [WebSocket](#websocket) s `ws://` URL-om

Za detalje specifične za platformu i tipkovničke prečace pogledajte [Aplikaciju za računalo](desktop).

## Veze u pregledniku

Web aplikacija dohvaća uređaj putem Bluetooth i serijskih API-ja samog preglednika te putem [WebSocketa](#websocket) na mreži, pa ono što nudi ovisi o pregledniku:

| Način veze | Radi u |
|---|---|
| Bluetooth | Chrome, Edge i Opera na Windowsu, macOS-u, ChromeOS-u i Androidu. Chrome na Linuxu treba `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serijska veza | Chrome, Edge i Opera na računalu. |
| Mreža | Svaki preglednik, do čvora koji poslužuje WebSocket telefonsko API. Preglednik ne može otvoriti TCP vezu na portu `4403`. |

Izbornik načina veze prikazuje samo načine koje ovaj preglednik ima, a kartica navodi što nedostaje i koji preglednici to imaju. Firefox i Safari nemaju ni Bluetooth ni serijsku vezu, pa nude samo **Mreža**.

- **Bluetooth:** **Traži Bluetooth uređaje** otvara birač uređaja preglednika. Odabir čvora tamo je ujedno i izbor, a aplikacija se odmah povezuje. Čvor koji treba uparivanje traži od sustava PIN, onaj na zaslonu čvora ili njegov fiksni PIN.
- **USB serijska veza:** preglednik prikazuje samo priključke koje ste dopustili ovoj web stranici, pa se spojen čvor ne pojavljuje sam od sebe. **Dodaj serijski uređaj…** otvara birač priključaka preglednika, filtriran na USB serijske čipove i ploče koje mesh čvorovi koriste, i povezuje se s odabranim priključkom. **Prikaži sve serijske priključke…** otvara ga bez filtra. Poznata ploča prikazuje se imenom, npr. RAK4631, a ostali priključci prema čipu ili USB ID-u.
- **Mreža:** **Dodaj uređaj ručno…** prima URL `ws://` ili `wss://`, ili samo ime računala. Samo ime računala na portu `443` ili `9443`, portovima na kojima firmver poslužuje TLS, povezuje se s `wss://`, a na portu `80` s `ws://`; na bilo kojem drugom portu koristi `wss://` kad je sama stranica otvorena preko `https://`, a inače `ws://`. Na meshtasticd koristite port `9443`: njegov obični `HTTPPort` sluša samo na samom čvoru, osim ako nije postavljen `HTTPBindAll`. IPv6 adresa ide u uglate zagrade, npr. `[fd00::1]`. U pregledniku nema mrežnog pretraživanja. Adresa `wss://` zahtijeva da prvo prihvatite certifikat čvora: u kartici otvorite `https://` i adresu i port čvora, npr. `https://192.168.1.50:9443`, i prihvatite upozorenje. Chrome prvi put traži dopuštenje za pristup lokalnoj mreži kad stranica otvorena preko `https://` dođe do čvora; neki preglednici blokiraju adresu `ws://` s takve stranice, zato tamo koristite `wss://`. Preglednik ne javlja stranici zašto WebSocket nije uspio, pa poruka aplikacije navodi što provjeriti za adresu koju je pokušala.

## Srodne teme

- [Početak rada](onboarding) — postavljanje pri prvom pokretanju i dozvole
- [Postavke — Uređaj i korisnik](settings-radio-user) — Bluetooth, regija i konfiguracija mreže
- [Poruke i kanali](messages-and-channels) — pošaljite prvu poruku kad je čvor povezan
- [Čvorovi](nodes) — pogledajte tko je još na vašoj mreži
- [Aplikacija za računalo](desktop) — detalji veze specifični za računalo
- [Podržani uređaji](https://meshtastic.org/docs/hardware/devices) — potpuni popis kompatibilnih čvorova na meshtastic.org
