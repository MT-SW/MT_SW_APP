---
title: Povezivanje
parent: Uputstvo za korisnika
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

# Povezivanje

MT_SW podržava više načina prenosa za komunikaciju između vašeg telefona ili računara i čvora.

## Bluetooth (BLE)

Bluetooth Low Energy je podrazumevani i najčešći način povezivanja na Android-u.

### Uparivanje uređaja

1. Uključite svoj čvor. Većina čvorova se oglašava preko Bluetooth-a čim se pokrene, tako da ne postoji režim uparivanja koji treba uključiti. Čvorovi sa cvetnim ekranom na dodir isporučuju se sa isključenim Bluetooth-om, pa ga prvo uključite iz sopstvenog menija čvora na ekranu.
2. Otvorite aplikaciju i idite na karticu **Poveži**.
3. Dodirnite **Traži Bluetooth uređaje**. Čvorovi mreže u blizini se pojavljuju na spisku.
4. Izaberite svoj čvor sa spiska.
5. Android vas pita za uparivanje. Ako vaš čvor ima ekran, na njemu se prikazuje šestocifreni PIN. Unesite ga u Android prozor. Ako vaš čvor nema ekran, PIN je `123456`.

![Traženje Bluetooth uređaja, sa pronađenim čvorom na spisku](../../assets/screenshots/connections_bluetooth_scan.png)

### Povezivanje pomoću QR koda ili NFC oznake

Neki čvorovi dolaze sa kodom za povezivanje, odštampanim na nalepnici ili prikazanim na ekranu čvora. Skenirajte ga kamerom telefona ili otvorite plutajuće dugme na kartici **Poveži**, dodirnite **Skeniraj QR kod za povezivanje** i usmerite ga na kod. Isto dugme prihvata i vezu nalepljenu kao adresu. Kod može doći i iz NFC oznake: približite telefon oznaci koja sadrži oblik veze `meshtastic://meshtastic/connections`, ili prvo izaberite **Skeniraj NFC kod za povezivanje** iz dugmeta. Aplikacija pita da li da se poveže i prikazuje adresu čvora, kao i njegov PIN za uparivanje kada ga kod sadrži. Dodirnite **Poveži** i aplikacija kopira PIN i upari uređaje. Do Android 16 aplikacija sama unosi PIN, a ako Android to odbije, prozor za uparivanje ga traži; na Android 17 prozor za uparivanje ga traži i vi ga nalepite. Opcija u MT_SW: ako ste uključili meni za uvoz u gornjoj traci (Podešavanja, funkcije MT_SW), isti meni je dugme sa znakom plus na vrhu kartice **Poveži**, umesto plutajućeg dugmeta. Na iPhone/iPad uređajima meni skenira kamerom (iOS traži dozvolu za kameru) ili prihvata vezu kao adresu; NFC oznake tu nisu dostupne.

Skenirani kod koji nije kod za povezivanje mreže, ili kod sa adresom koju aplikacija ne može da koristi, prikazuje poruku „Taj kod nije kod za povezivanje mreže.“ i ni na šta se ne povezuje. Mrežna adresa mora imati domaćina, a USB adresa mora imati naziv porta. PIN u kodu koji nije šestocifren broj od 100000 do 999999 (dakle bez nule na početku) se zanemaruje, a uparivanje ga traži kao i obično.

Da biste napravili kod za povezivanje za čvor sa kojim ste povezani, dodirnite **Print label** na kartici veze. Štampa se nalepnica za vezu na štampaču nalepnica Niimbot D110 ili B1, na isti način kao što se [kontakt štampa kao značka](nodes#printing-a-name-tag), sa imenima čvora pored koda ispod trake SCAN TO CONNECT na svakoj dužini nalepnice. Poslednji red pokazuje kako skeniranje povezuje (Bluetooth, Wi-Fi ili Ethernet, sa „PIN” kad kod sadrži PIN) i dodaje ID čvora tamo gde staje; kartica B1 ima ID čvora u posebnom redu, a njena nalepnica od 70 mm pokazuje kako skeniranje povezuje ispod kratkog imena, sa ID-jem čvora u traci pri dnu. Dugme se pojavljuje na Android telefonu sa Bluetooth-om, za čvor povezan preko Bluetooth-a ili mreže; USB veza nema kod za deljenje.

> 🔒 **Bezbednost:** Kada je čvor povezan preko Bluetooth-a i uparuje se fiksnim PIN-om od 100000 do 999999, kod sadrži taj PIN i svako ko skenira nalepnicu može da se upari sa čvorom. Isključite **Uključi PIN za uparivanje** u listu za štampanje da biste odštampali samo adresu. PIN se nikad ne štampa kao tekst, a aplikacija ga nikad ne postavlja niti menja. Čvor povezan preko mreže, ili onaj koji se uparuje nasumičnim PIN-om ili bez PIN-a, dobija kod bez PIN-a.

Da promenite način uparivanja ili uključite Bluetooth za čvor koji ga ima isključenog, otvorite **Podešavanja → Podešavanje uređaja → Bluetooth**. Pogledajte [Podešavanja — Uređaj i korisnik](settings-radio-user). Za više informacija pogledajte [Bluetooth podešavanje](https://meshtastic.org/docs/configuration/radio/bluetooth) na meshtastic.org.

Koristite birač prenosa, red dugmadi ispod kartice veze, da prebacujete između Bluetooth, mrežnog i USB prenosa (u jednom trenutku je aktivan samo jedan):

![Ekran povezivanja sa biračem prenosa koji prikazuje Bluetooth, mrežu i USB](../../assets/screenshots/connections_transport_filters.png)

Na hardveru bez Bluetooth LE-a birač izostavlja **Bluetooth**, a na hardveru bez USB domaćina izostavlja **USB**. Kada je **Mreža** jedini preostali način, birač je skriven.

> 💡 **Savet:** Ako se vaš čvor ne pojavljuje, proverite da li je već povezan sa drugim telefonom ili da li je van domašaja.

Ekran imenuje sve na strani aplikacije što blokira traženje, uz rešenje:

| Šta vidite | Šta to znači |
|---|---|
| Kartica koja traži **Uređaji u blizini** | Dozvola nije odobrena. **Odobri dozvolu** je traži; kada Android prestane da pita, dugme postaje **Otvori podešavanja**. |
| **Bluetooth je isključen** | Adapter je isključen — kartica otvara podešavanja Bluetooth-a. |
| **Bluetooth traženje takođe zahteva usluge lokacije** | Samo Android 11 i stariji: dozvola je odobrena, ali je sistemski prekidač lokacije isključen. |
| Nema kartice, a ispod zaglavlja **Nema viđenih Bluetooth uređaja** | Ništa sa vaše strane ne blokira traženje. Čvor je van domašaja, isključen ili već povezan na drugom mestu. |

Objašnjenje se nalazi u toj kartici, a ne u dugmetu za traženje: dodirivanje **Traži Bluetooth uređaje** nakon što ste jednom odbili dozvolu ponovo direktno pita Android.

### Stanje veze

Ikona kartice **Poveži** na traci za navigaciju pokazuje stanje veze bojom:

| Ikona | Stanje | Opis |
|------|-------|-------------|
| 🟢 | Povezano | Aktivna veza sa čvorom. Značka prikazuje korišćeni prenos: Bluetooth, Wi-Fi ili USB |
| 🟠 | Povezivanje | Povezivanje, učitavanje podešavanja čvora i spiska čvorova ili ponovno povezivanje posle prekida, sa odbrojavanjem do sledećeg pokušaja |
| 🔴 | Veza prekinuta | Nema aktivne veze ili je aplikacija prekinula pokušaje posle neuspeha. Dodirnite **Poveži** da pokušate ponovo |
| 🟡 | Uređaj spava | Čvor koji štedi energiju prekinuo je Bluetooth vezu da bi spavao. Aplikacija čeka da se probudi i ponovo poveže, a ne radi grešku |

Ovo su četiri stanja koja aplikacija koristi. „Uređaj spava“ je uobičajeno kod konfiguracija koje štede energiju i ne zahteva nikakvu radnju.

Dok se povezujete, indikator stanja pokazuje trenutno stanje veze — dodirnite **Prekini povezivanje** da odustanete od pokušaja:

![Stanje povezivanja](../../assets/screenshots/connections_connecting.png)

Red stanja imenuje korak koji je u toku: povezivanje sa uređajem, zatim učitavanje njegovog podešavanja i spiska čvorova. Korak koji traje manje od pola sekunde se preskače, a ne privremeno prikazuje. Posle prekida odbrojava do sledećeg pokušaja. **Čeka povezivanje** znači da neki drugi deo aplikacije koristi vezu, na primer ažuriranje firmvera preko USB-a; veza počinje kada se to završi. Kada pokušaj ne uspe, ispod njega se nalazi red koji objašnjava zašto:

| Poruka | Šta da radite |
|---|---|
| Uređaj nije pronađen | Uključite čvor i priđite bliže. |
| Ne mogu da se povežem | Isključite čvor iz druge aplikacije ili uređaja. Inače priđite bliže ili zaboravite čvor u Bluetooth podešavanjima i uparite ga ponovo. |
| Uređaju je potrebno uparivanje | Uparite kada sistem traži, sa PIN-om sa ekrana čvora ili njegovim fiksnim PIN-om ako je postavljen. |
| Uređaj je odbio vezu | Obično nedostaje uparivanje: pokušajte ponovo i unesite PIN kada se zatraži. |
| Uparivanje nije uspelo | Proverite PIN i uparite ponovo. |
| Veza je prekinuta | Priđite bliže. Aplikacija nastavlja da pokušava. |
| Bluetooth je isključen | Uključite ga. Na Android 11 i starijem poruka takođe pominje usluge lokacije, koje traženje tamo zahteva. |

Platformski tekst greške ide u dnevnik aplikacije, a ne u karticu.

Kada ste povezani, kartica veze prikazuje naziv čvora i verziju firmvera, jačinu signala preko Bluetooth-a, kao i LoRa preset modema i region, na primer „Dugi domet - brzo · Sjedinjene Države“. Čvor sa prilagođenim podešavanjima modema umesto preseta prikazuje **Prilagođeno**. Dodirnite red preseta da otvorite LoRa ekran.

Dok čvor još nije izabran, kartica veze kaže **Nema izabranog uređaja**. Okno bez stvari za prikaz to kaže ispod zaglavlja, sa napomenom:

| Okno | Šta prikazuje |
|---|---|
| Bluetooth | **Nema viđenih Bluetooth uređaja**, i „Proverite da li ste u domašaju uređaja.“ Pokrenite traženje iz zaglavlja. |
| Mreža | **Nema viđenih mrežnih uređaja**, i „Proverite da li ste povezani na istu mrežu kao i uređaj.“ Prikazuje se samo dok ništa nije otkriveno i **Nedavni mrežni uređaji** je prazno. **Dodaj uređaj ručno…** stoji ispod. |
| USB | **Nema otkrivenih USB uređaja**, i „Povežite uređaj USB kablovom za podatke da biste koristili serial.“ U pregledaču, **Nema dodatih serial uređaja**, uz uputstvo na **Dodaj serial uređaj…**. |

### Rešavanje problema sa Bluetooth-om

- **Čvor nije pronađen:** Isključite Bluetooth i ponovo ga uključite. Na Android 11 i starijem proverite i da su usluge lokacije sistema uključene. Te verzije ne vraćaju rezultate traženja bez njih.
- **Traženje Bluetooth uređaja nije moglo da počne:** Pokušajte ponovo, a ako se ponavlja, isključite i uključite Bluetooth.
- **Veza se prekida:** Priđite bliže čvoru; proverite smetnje.
- **Uparivanje nije uspelo ili nije završeno:** Proverite da li je dozvola **Uređaji u blizini** odobrena, pa se uparite ponovo.
- **Uparivanje je odbijeno:** Zaboravite uređaj u Android Bluetooth podešavanjima i pokušajte ponovo.
- **Stabilna veza nije uspostavljena posle više pokušaja:** Aplikacija je prekinula pokušaje posle tri neuspešna rukovanja. Čvor koji ovde stalno ne uspeva obično se ruši pri ponovnom povezivanju. Isključite i ponovo uključite čvor, pa ga ponovo dodirnite na kartici **Poveži** da počnete novi pokušaj.

## USB serial

USB veza je žičani način povezivanja, koristan za računar ili kada Bluetooth nije dostupan.

### Podešavanje

1. Povežite čvor sa telefonom USB kablovom za podatke. Kabl samo za punjenje nema linije za podatke, pa čvor na takvom kablu nikad ne dolazi na spisak.
2. Aplikacija traži dozvolu za USB. Dodirnite **Dozvoli**.
3. Veza se uspostavlja automatski.

> ℹ️ **Napomena:** USB veze zahtevaju OTG podršku na Android uređajima.

### Rešavanje problema sa USB-om

- **USB dozvola je odbijena:** Isključite čvor i ponovo ga uključite. Android ponovo pita pri ponovnom povezivanju.
- **Nema čvora na spisku:** Proverite da kabl prenosi podatke, a ne samo struju, i da telefon podržava OTG.

## TCP/IP (mreža)

Neki čvorovi mreže podržavaju Wi-Fi/Ethernet povezivanje, što omogućava TCP veze preko vaše lokalne mreže. Prvo dovedite čvor na svoju mrežu. Povežite se sa njim preko Bluetooth-a ili USB-a, otvorite **Podešavanja → Podešavanje uređaja → Mreža** i u odeljku **Wi-Fi opcije** uključite **WiFi je uključen**, pa unesite **SSID** i **Lozinku**. Ekran Mreža se pojavljuje samo za čvorove čiji hardver podržava Wi-Fi ili Ethernet. Kada čvor dobije adresu, vratite se i povežite se s njim preko mreže.

### Povezivanje preko mreže

1. Uverite se da je čvor na istoj lokalnoj mreži kao i vaš telefon ili računar.
2. Na kartici **Poveži** izaberite **Mreža** u biraču prenosa.
3. Izaberite čvor na jedan od dva načina:
   - **Traži mrežne uređaje**: uključite ovo da automatski otkrivate čvorove koji se oglašavaju na lokalnoj mreži (mDNS / `_meshtastic._tcp`). Otkriveni uređaji se pojavljuju na spisku; dodirnite jedan da se povežete.
   - **Dodaj uređaj ručno…**: unesite IP adresu (ili naziv domaćina) i port čvora (podrazumevano: `4403`), ili `ws://` ili `wss://` adresu da ga dostignete preko WebSocket-a (ispod).
4. Ranije korišćene mrežne adrese pamte se pod **Nedavni mrežni uređaji** za ponovno povezivanje (dodirnite i zadržite da uklonite jednu).

### WebSocket

Čvor čiji firmver služi WebSocket telefonski API odgovara na `/api/v1/ws`. Objavljeni firmver ga još ne služi. Unesite njegovu adresu kao adresu, na primer `ws://192.168.1.50` ili `wss://meshtastic.local:9443`. Putanja se podrazumevano postavlja na `/api/v1/ws`, a port ide u adresu, pa polje za port nije u upotrebi. Čvorovi koriste samopotpisani sertifikat kojem aplikacija ne veruje, pa na Android-u i računaru se povezujte sa `ws://`.

Ako čvor na `/api/v1/ws` nema ništa, aplikacija kaže da njegov firmver još ne podržava WebSocket veze i da treba ažurirati firmver ili se povezati preko TCP-a. Ako odbije vezu iz drugog razloga, ili adresa ima drugu putanju, aplikacija kaže da proverite da je putanja `/api/v1/ws` i da firmver čvora ima WebSocket API. Aplikacija odbija WebSocket adresu na portu `4403`, TCP API-ju čvora, kao i adresu čija šema ne odgovara portu: `ws://` na `443` ili `9443`, portovima na kojima firmver služi TLS. Adrese koje se razlikuju samo po veličini slova u šemi ili domaćinu, ili po podrazumevanom portu (`80` za `ws://`, `443` za `wss://`), su isti uređaj.

Otkrivanje mreže koristi mDNS, koji radi samo kada su i vaš telefon i čvor na istoj podmreži. Ako telefon uopšte nije na Wi-Fi-ju, aplikacija upozorava da mrežno traženje možda neće ništa pronaći. Na Android 17 i novijem aplikacija treba **dozvolu za lokalnu mrežu** da bi uopšte dostigla čvor na vašem Wi-Fi-ju, a ne samo da bi ga otkrila, pa ručno kucanje adrese ne zaobilazi odbijenu dozvolu. Odobrite je iz kartice na oknu Mreža ili iz odeljka **Dozvole** u **Podešavanjima**. Čvor na javnoj adresi, ili do kojeg se dolazi preko VPN-a, ne treba dozvolu.

### Kada koristiti TCP

- Čvor je na istoj lokalnoj mreži
- Testiranje sa simuliranim čvorom
- Okruženja u kojima Bluetooth ima problema sa smetnjama

### Wi-Fi podešavanje za mPWRD-OS

**Podešavanja → Wi-Fi podešavanje za mPWRD-OS** je posebna, uža alatka. Preko Bluetooth-a šalje Wi-Fi podatke samo **mPWRD-OS** uređajima, po njihovom sopstvenom protokolu. Ne podešava Wi-Fi na običnom čvoru mreže. Dostupna je na Android-u, računaru i vebu.

1. Otvorite ekran i sačekajte dok aplikacija traži preko Bluetooth-a, pa dodirnite svoj uređaj na spisku. Svaki red pokazuje naziv uređaja i jačinu signala, i njegovu Bluetooth adresu tamo gde je platforma prikazuje (Android, i računar na Linux-u). Na macOS-u, iOS-u i u pregledaču platforma skriva adresu, pa birate po imenu. Dodirnite **Traži ponovo** ako uređaj nije na spisku. U pregledaču, **Izaberi uređaj** otvara sopstveni spisak pregledača.
2. Veza koja imenuje uređaj adresom prvo prikazuje tu adresu i dugmad **Poveži** i **Otkaži**. Uporedite adresu sa onom na uređaju, pa dodirnite **Poveži**. Tamo gde platforma ne prikazuje adrese, veza se ne može koristiti: ekran to kaže i uređaj birate sami.
3. Dodirnite **Traži mreže**, pa izaberite mrežu iz **Dostupne mreže**, ili uključite **Skrivena mreža** i ukucajte naziv u **Naziv mreže (SSID)**.
4. Unesite **Lozinku** i dodirnite **Primeni**.
Kada se uređaj pridruži mreži, ekran prikazuje **Uređaj je povezan** sa njegovom **IP adresom** (**IP nije dostupan** kada je nije prijavio), i karticu **Dovršite podešavanje uređaja** sa podrazumevanom prijavom i dugmetom **Otvori SSH klijent**. Prijavite se preko SSH-a da promenite podrazumevano korisničko ime i lozinku.

Ako traženje javi **Nisu pronađene mreže** ili potpuno ne uspe, priđite uređaju bliže i tražite ponovo. Ako se pojavi **Primena Wi-Fi podešavanja nije uspela**, proverite lozinku i pokušajte ponovo.

## Posle prve veze

Biti povezan nije isto što i moći da se prenosi.

Čvor iz fabrike nema postavljen LoRa region i ne prenosi dok ga ne podesite. Prvi put kada povežete takav čvor, aplikacija otvara vodič za podešavanje, a kartica **Poveži** prikazuje karticu **Postavi svoj region** koja ga ponovo otvara. Podešavanje se otvara uvodom (**Dalje**, ili **Ne sada** da izađete) i vodi vas kroz četiri izbora pre sažetka:

1. **Region.** Pretražite spisak za region u kojem ste. Aplikacija predlaže onaj koji odgovara vašim podešavanjima jezika i regiona; potvrdite ili izaberite drugi. **Dalje** ostaje nedostupno dok se ne izabere region.
2. **Preset.** Preset modema određuje domet i brzinu mreže, a svi na mreži koriste isti. **Sačuvaj** upisuje region i preset zajedno. Na firmveru starijem od 2.8 čvor se ponovo pokreće nakon čuvanja, a podešavanje se nastavlja kada se ponovo poveže.
3. **Naziv.** Unesite nazive koje drugi vide na spisku čvorova i na svojim mapama. Na firmveru koji to nudi, stranica ima i **Statusna poruka**. **Sačuvaj** upisuje nazive, a **Preskoči** prelazi dalje bez čuvanja. Licencirani operateri preskaču ovu stranicu.
4. **Čvorovi u blizini.** Na čvoru sa modulom [Mesh Beacon](discovery#mesh-beacon) uključite **Slušaj signale** da biste zadržali pozivnice mreža u blizini, pa dodirnite **Pridruži se** ili **Dodaj kanal** na nekoj koju ste čuli.

Podešavanje piše samo na čvor sa kojim ste povezani i samo dok ta veza traje. Ako zatvorite podešavanje, aplikacija ga za taj čvor sama ponovo ne otvara. Kada se region postavi, kartica se više ne prikazuje. Ekran **Podešavanja** ima red za vaš čvor koji glasi **Podesi uređaj** dok region nije postavljen, a **Izmeni podešavanja uređaja** posle toga.

Kada je region postavljen, kartica takođe upozorava ako je čvor samo za prijem: kartica **Prenošenje je isključeno**, sa tekstom „Ovaj uređaj može da prima, ali ništa ne šalje preko LoRa-e.“ Dodirnite je da otvorite LoRa ekran i ponovo uključite **Prenošenje je uključeno**. Nepostavljen region već zaustavlja prenošenje čvora, pa aplikacija prvo to imenuje i zadržava karticu za prenošenje dok ne postavite region.

Ove kartice se pojavljuju samo za čvor sa kojim ste povezani kada nije u upravljanom režimu i kada su njegova podešavanja moguća za upis.

Za više informacija pogledajte [Podešavanja — Uređaj i korisnik](settings-radio-user#lora-konfiguracija).

### Transparentni režim

Čvor u transparentnom režimu je uređaj za drugi program, na primer meshtasticd. Prosleđuje sirove LoRa okvire tom programu i ništa više ne radi, pa poruke, pozicije, ažuriranja čvorova i udaljena administracija ne funkcionišu iz aplikacije.

Kada se povežete sa čvorom na kojem je transparentni režim uključen, aplikacija prikazuje obaveštenje sa dva izbora:

- **Isključi** briše transparentni režim i ostavlja sva ostala LoRa podešavanja kakva su bila. Ovo zaustavlja svaki domaćin koji koristi čvor kao svoj uređaj. Aplikacija javlja uspeh kada čvor potvrdi da je podešavanje isključeno. Ako čvor i dalje javlja da je uključeno, ili ne odgovara, obaveštenje to kaže i nudi **Pokušaj ponovo**.
- **Ostavi uključeno** zatvara obaveštenje. Kartica **Transparentni režim je uključen** ostaje na kartici **Veze** do kraja te veze; dodirnite je da ponovo otvorite obaveštenje. Obaveštenje se takođe vraća pri sledećem povezivanju sa čvorom.

Dok je transparentni režim uključen, pisanje poruke zamenjuje red koji kaže da je slanje isključeno, a ponovno slanje ili reakcija se odbijaju iz istog razloga. Odgovor ukucan u obaveštenju o poruci takođe se odbija, a obaveštenje kaže zašto.

Podešavanje možete promeniti i u **Podešavanja → LoRa**, na kartici **Napredno**, za čvor sa kojim ste povezani. Isključivanje tamo se potvrđuje na isti način: obaveštenje čita podešavanje nazad i javlja rezultat. Uključivanje se takođe potvrđuje: čuvanje se završava tek kada čvor javi da je transparentni režim uključen. Firmver koji transparentni režim ne podržava zanemaruje podešavanje, a čuvanje to tada kaže.

Zamena kanala iz veze ili QR koda, ili uvoz fajla konfiguracije, ostavlja transparentni režim onakvim kakav jeste na čvoru.

## Adaptivna obaveštenja

Na Android 16 i novijem, **Podešavanja** imaju red **Adaptivna obaveštenja** odmah iznad informativnog odeljka (uz upravljanje obaveštenjima aplikacije). On u traku statusa i obaveštenje usluge stavlja jednu stvar koju birate:

- **Stanje mreže:** sve o vašem čvoru — veza, koliko čvorova je na mreži, nepročitane poruke, baterija, vreme rada, opterećenje kanala i trajanje prenosa, saobraćaj (poslato, primljeno, loše, duplikati, prosleđeno), nivo šuma i opterećenje hardvera: procesor (CPU), RAM, flash, PSRAM i jačina Wi-Fi signala (šta god čvor javi). Traka statusa prikazuje čvorove na mreži, kao `5/12`.
- **Prati čvor:** baterija, signal, uloga, opterećenje kanala i trajanje prenosa, saobraćaj i opterećenje procesora i memorije izabranog čvora (šta je taj čvor poslednji poslao), kada je poslednji put čuo, njegovi skokovi i daljina od vašeg čvora. Traka statusa prikazuje njegovu bateriju, ili koliko je prošlo od poslednjeg prijema kada ne javi bateriju. Izaberite čvor sa spiska, gde su prvo omiljeni, pa najskorije čuti, ili ga potražite po nazivu.

Dodirnite red da pokrenete jedan, pređete na drugi ili ga zaustavite. Istovremeno radi samo jedan, i isključen je dok ga ne pokrenete. Na detaljima čvora, **Prati u adaptivnim obaveštenjima** odmah počinje praćenje tog čvora.

Dok jedan radi, red kaže šta prikazuje i ima dugme **Zaustavi**, a sama obaveštenje usluge ima radnju **Zaustavi adaptivna obaveštenja**. Bilo koja od njih ga završava i ostavlja uređaj povezan; obaveštenje se vraća na uobičajeno stanje veze i statistiku mreže.

Prekinuta veza ga ostavlja da radi i prikazuje stanje veze dok se čvor ne vrati. Prekid veze, promena čvora, ili brisanje ili ignorisanje praćenog čvora ga zaustavlja. Ako red kaže da su adaptivna obaveštenja isključena za aplikaciju, Android ga prikazuje kao obično obaveštenje dok ih ne dozvolite u sistemskim podešavanjima.

## Ponašanje pri ponovnom povezivanju

Aplikacija se pri pokretanju ponovo povezuje sa poslednjim izabranim čvorom. Prenos možete promeniti sa kartice **Poveži** u bilo kom trenutku.

Čvor služi jednu WebSocket vezu u jednom trenutku. Kada je druga aplikacija preuzme („Druga aplikacija je preuzela WebSocket vezu ovog uređaja“), ili je čvor zatvori zbog poruke koja je bila prevelika, aplikacija se sama ne povezuje ponovo, čak ni kada se mreža vrati. Ponovo se povežite sa kartice **Poveži** da je vratite.

Da prekinete vezu, dodirnite dugme za prekid na kartici **Poveži**:

![Prekid veze sa čvorom](../../assets/screenshots/connections_disconnect.png)

## Pločica u brzim podešavanjima

Na Android-u možete dodati pločicu **MT_SW_APP** u brza podešavanja: povucite nadole zasenčenje obaveštenja, dodirnite dugme za izmenu (olovku) i prevucite pločicu na mesto.

- **Povezano** — pločica je uključena i prikazuje kratak naziv vašeg čvora. Dodirnite je da prekinete vezu, isto kao dugme za prekid na kartici **Poveži**.
- **Povezivanje** — pločica je uključena i glasi „Povezivanje“. Dodirnite je da otkažete.
- **Veza prekinuta** ili **Uređaj spava** — pločica je isključena. Dodirnite je da se povežete sa poslednjim izabranim čvorom.
- **Nema izabranog uređaja** — dodirnite pločicu da otvorite karticu **Poveži** i izaberete čvor.

Prekid veze zaboravlja izabrani čvor, pa posle prekida pločica otvara karticu **Poveži**. Ako Android ne dozvoljava aplikaciji da se poveže u pozadini, pločica umesto toga otvara aplikaciju i povezivanje počinje odatle. Na zaključanom telefonu pločica prvo traži da ga otključate.

## Veze na računaru

Na računaru (Linux/macOS/Windows) aplikacija podržava:
- **Bluetooth (BLE)** — preko biblioteke Kable; radi na macOS-u, Linux-u i Windows-u
- **USB serial** — glavni žičani način povezivanja
- **TCP/IP** — za čvorove povezane na mrežu, ili [WebSocket](#websocket) sa `ws://` adresom

Pogledajte [Aplikacija za računar](desktop) za detalje za platformu i prečice na tastaturi.

## Veze u vebu

Veb aplikacija dospeva do uređaja preko sopstvenih Bluetooth i serial API-ja pregledača, i preko [WebSocket](#websocket) na mreži, pa ono što nudi zavisi od pregledača:

| Prenos | Radi u |
|---|---|
| Bluetooth | Chrome, Edge i Opera na Windows-u, macOS-u, ChromeOS-u i Android-u. Chrome na Linux-u zahteva `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serial | Chrome, Edge i Opera na računaru. |
| Mreža | Svaki pregledač, do čvora koji služi WebSocket telefonski API. Pregledač ne može da otvori TCP vezu na portu `4403`. |

Birač prikazuje samo načine prenosa koje ovaj pregledač ima, a kartica kaže šta nedostaje i koji pregledači to imaju. Firefox i Safari nemaju ni Bluetooth ni serial, pa nude samo **Mreža**.

- **Bluetooth:** **Traži Bluetooth uređaje** otvara birač uređaja pregledača. Izbor čvora u njemu je i izbor, a aplikacija se odmah povezuje. Čvor koji zahteva uparivanje traži od sistema PIN, onaj sa ekrana čvora ili njegov fiksni PIN.
- **USB serial:** pregledač prikazuje samo portove koje ste dozvolili ovom sajtu, pa se povezani čvor ne pojavljuje sam od sebe. **Dodaj serial uređaj…** otvara birač portova pregledača, filtriran na USB serial čipove i ploče koje čvorovi mreže koriste, i povezuje se sa portom koji izaberete. **Prikaži sve serial portove…** ga otvara bez filtera. Poznata ploča se prikazuje po imenu, kao RAK4631, a ostali portovi po svom čipu ili USB ID-u.
- **Mreža:** **Dodaj uređaj ručno…** prihvata `ws://` ili `wss://` adresu, ili samo domaćina. Goli domaćin na portu `443` ili `9443`, portovima na kojima firmver služi TLS, povezuje se sa `wss://`, a na portu `80` sa `ws://`; na bilo kom drugom portu koristi `wss://` kada je sama stranica otvorena preko `https://`, a inače `ws://`. Na meshtasticd koristite port `9443`: njegov obični `HTTPPort` sluša samo na samom čvoru osim ako nije postavljen `HTTPBindAll`. IPv6 adresa ide u ugaone zagrade, kao `[fd00::1]`. U pregledaču nema mrežnog traženja. Adresa `wss://` zahteva da se prvo prihvati sertifikat čvora: otvorite u kartici `https://` i adresu i port čvora, kao `https://192.168.1.50:9443`, i prihvatite upozorenje. Chrome pri prvom pristupu čvoru sa stranice otvorene preko `https://` pita da li da dozvoli pristup lokalnoj mreži; neki pregledači blokiraju `ws://` adresu sa takve stranice, pa tamo koristite `wss://`. Pregledač stranici ne javlja zašto WebSocket nije uspeo, pa poruka aplikacije navodi šta da proverite za adresu koju je pokušala.

## Povezane teme

- [Prvi koraci](onboarding) — podešavanje i dozvole pri prvom pokretanju
- [Podešavanja — Uređaj i korisnik](settings-radio-user) — Bluetooth, region i podešavanje mreže
- [Poruke i kanali](messages-and-channels) — pošaljite prvu poruku čim je čvor povezan
- [Čvorovi](nodes) — pogledajte ko je još na vašoj mreži
- [Aplikacija za računar](desktop) — detalji o povezivanju na računaru
- [Podržani uređaji](https://meshtastic.org/docs/hardware/devices) — pun spisak kompatibilnih čvorova na meshtastic.org
