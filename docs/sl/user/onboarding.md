---
title: Začetek uporabe
parent: Uporabniški priročnik
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Začetek uporabe

Ta stran opisuje potek prvega zagona aplikacije MT_SW za Android, čemu služi vsako dovoljenje in kako ga kasneje znova pregledate.

## Prvi zagon

Ko prvič odprete aplikacijo, vas ta vodi skozi uvodni potek, ki nastavi bistvena dovoljenja in nastavitve. Vsak korak dokončajte po vrsti ali ga preskočite — nič tukaj ni enkratna ponudba. Vsako dovoljenje lahko kasneje pregledate in odobrite v razdelku **Dovoljenja** v **Nastavitvah** znotraj aplikacije.

### Pozdravni zaslon

Pozdravni zaslon predstavi MT_SW s tremi vrsticami funkcij:

| | |
|---|---|
| **Ostanite povezani kjerkoli** | Sporočajte brez mobilnega omrežja s prijatelji in skupnostjo, tudi izven dosega mobilnih omrežij. |
| **Ustvarite lastna omrežja** | Zlahka nastavite zasebna omrežja mesh za varno in zanesljivo komunikacijo na oddaljenih območjih. |
| **Spremljajte in delite lokacije** | Delite svojo lokacijo v realnem času in s pomočjo vgrajenih funkcij GPS ohranjajte skupino usklajeno. |

Tapnite **Začni**, da nadaljujete skozi potek nastavitve.

![Pozdravni zaslon](../../assets/screenshots/onboarding_welcome.png)

## Dovoljenja

Aplikacija med nastavitvijo zahteva več dovoljenj. Vsako služi določenemu namenu, nekatera pa so nujna za osnovno delovanje.

### Dovoljenje za Bluetooth

Bluetooth je glavni način povezave med vašim telefonom in vozliščem mesh. Zaslon **Bluetooth** pokaže, kaj vam dovoljenje prinaša:
- **Odkrivanje** — najdete in prepoznate naprave MT_SW v bližini.
- **Konfiguracija** — brezžično upravljate nastavitve in kanale naprave.

Na Androidu 12 in novejšem Android vpraša enkrat, za **Naprave v bližini**, in ta ena odobritev pokrije tako iskanje kot povezovanje. Brez nje boste morali uporabiti povezavo prek USB ali TCP. Na strojni opremi brez Bluetooth LE ta zaslon pri nastavitvi preskoči.

### Dovoljenje za lokacijo

> ℹ️ **Opomba:** Lokacija ni potrebna za Bluetooth na Androidu 12 in novejšem. **Android 11 in starejši** prikažeta en korak za lokacijo na zaslonu Bluetooth namesto dveh — ti različici obravnavata iskanje Bluetooth kot zmožnost lokacije, zato aplikacija namesto »Naprave v bližini« zahteva lokacijo. Dvakratno vprašanje bi vas pripeljalo do točke, kjer Android sploh preneha prikazovati pogovorno okno (ob drugi zavrnitvi na Androidu 11; potrditveno polje »Ne vprašaj več« na Androidu 10 in starejšem). Na **Androidu 12 in novejšem** sta dovoljenji ločeni: »Naprave v bližini« je deklarirano kot `neverForLocation`, zavrnitev lokacije pa vas ne ovira pri iskanju ali povezovanju z vozliščem.

MT_SW lokacijo uporablja tudi za:
- Prikaz vašega položaja na zemljevidu mreže
- Izračun razdalj do drugih vozlišč
- Deljenje vaših koordinat GPS z drugimi člani mreže (če je omogočeno)

Na Androidu 12 in novejšem izberite **Natančno**, da svoj položaj delite z mrežo: približna odobritev vas sicer še vedno prikaže na zemljevidu, deljenje položaja pa zahteva natančno lokacijo.

Odobrite **»Med uporabo aplikacije«**. Aplikacija ne zahteva lokacije v ozadju — `ACCESS_BACKGROUND_LOCATION` ni v njenem manifestu —, zato Android ne ponudi možnosti »Vedno«, posodobitve položaja pa se dogajajo, medtem ko je aplikacija v ospredju ali teče v svoji storitvi v ospredju.

Če lokacije zavrnete, ostane preostala aplikacija v redu: na Androidu 12 in novejšem Bluetooth ostane nespremenjen, onemogočena pa sta samo položaj na zemljevidu in deljenje položaja. Na Androidu 11 in starejšem se ustavi tudi iskanje Bluetooth, ker je to dovoljenje, od katerega Android to odvisno, in da iskanje sploh vrne rezultate, mora biti vklopljena tudi sistemska **Storitev lokacije**.

### Dovoljenje za obvestila

Obvestila vas opozorijo na:
- Dohodna sporočila iz kanalov in neposredna sporočila
- Nova vozlišča, ki se pridružijo mreži
- Nizko raven baterije na oddaljenem vozlišču

Nastavitve obvestil lahko kasneje natančneje prilagodite v sistemskih nastavitvah Androida. Aplikacija ustvari ločen kanal obvestil za vsako kategorijo (in nekaj notranjih, na primer za storitev v ozadju), zato jih lahko vklapljate ali utišate posamično.

### Dovoljenje za kritična opozorila

Kritična opozorila so obvestila z visoko prioriteto, ki prodrejo skozi način Ne moti — za nujna opozorila mreže in nujna sporočila.

Ta korak ni poziv za dovoljenje med delovanjem. Ni pogovornega okna za odobritev ali zavrnitev: gumb odpre sistemske nastavitve Androida za kanal **Opozorilna obvestila** aplikacije, kjer prebojni način vklopite sami. Tapnite **Nastavi kritična opozorila**, da odprete to stran, ali **Preskoči**, da nadaljujete — isto stran lahko kasneje dosežete iz nastavitev obvestil Androida za MT_SW. Ta korak se prikaže samo, če ste na prejšnjem zaslonu odobrili obvestila; če jih preskočite ali zavrnete, se nastavitev tam konča.

### Pregled dovoljenj pozneje

Razdelek **Dovoljenja** v **Nastavitvah** povzame, kakšno je stanje vsakega dovoljenja med delovanjem. Na Androidu 12 in novejšem navede pet: **Dovoljenje za naprave v bližini** (Bluetooth), **Dovoljenje za lokacijo**, **Obvestila aplikacije**, **Dovoljenje za kamero** (branje QR kod za kanale, stike in kode za povezavo) in **Dovoljenje za lokalno omrežje** (iskanje in doseganje vozlišč v vašem omrežju Wi-Fi). Na strojni opremi brez Bluetooth LE vrstica **Dovoljenje za naprave v bližini** manjka. Na Androidu 11 in starejšem ena vrstica **Dovoljenje za lokacijo** pokriva Bluetooth in lokacijo, zato jih je štiri. Zadnji dve med nastavitvijo nikoli nista zahtevani, ampak samo takrat, ko ju funkcija prvič potrebuje.

Razdelek prikaže *Vse dovoljeno*, kadar so vsa dovoljenja odobrena, *Nič ni treba pozornosti*, kadar jih nekatera še nikoli niste zahtevali, in navede število, kadar je kakšno zavrnjeno — takrat se razširi sam. Vrstico lahko kadar koli razširite ali skrčite s tapom:

| Stanje | Kaj stori tap na vrstico |
|---|---|
| **Dovoljeno** | Odpre sistemsko stran, kjer lahko pregledate ali prekličete dovoljenje |
| **Še ni vprašano** | Zahteva ga |
| **Zavrnjeno — izberite za dovoljenje** | Pojasni, čemu služi dovoljenje, nato vpraša znova, če se strinjate |
| **Blokirano — izberite za odpiranje sistemskih nastavitev** | Android več ne prikaže pogovornega okna, zato se odpre stran, kjer ga lahko znova vklopite |
| **Na tej različici Androida ni potrebno** | Nič — dovoljenje na vaši napravi ne obstaja |
| **Samo približno** | Prikazano v vrstici lokacije, kadar je deljenje položaja vklopljeno in Android odobri samo približno lokacijo. Deljenje zahteva natančno lokacijo |

To je najpomembneje za obvestila. Če jih med nastavitvijo zavrnete, je ta vrstica pot nazaj: Android preneha prikazovati pogovorno okno, ko ga trdno zavrnete (druga zavrnitev), takrat se ta vrstica preklopi na **Blokirano** in vas pošlje na stran sistemskih nastavitev. Poziv za obvestila obstaja samo na Androidu 13 in novejšem — na starejših različicah so obvestila privzeto vklopljena in se upravljajo v sistemskih nastavitvah Androida.

## Po nastavitvi

Ko odobrite dovoljenja, aplikacija odpre glavni vmesnik. Vaše prvo dejanje naj bo povezava z vozliščem mesh — podrobna navodila najdete na strani [Povezave](connections). Vozlišče, ki še nima regije LoRa, ob prvi povezavi odpre vodeno nastavitev — glejte [Po prvi povezavi](connections#po-prvi-povezavi).

> 💡 **Nasvet:** Če ste med nastavitvijo preskočili katero koli dovoljenje, odprite razdelek **Dovoljenja** v **Nastavitvah** znotraj aplikacije. Vsako dovoljenje je tam navedeno z njegovim trenutnim stanjem in potjo do njega — vključno z obvestili, za katera sistem sam ne bo več vprašal.

Funkcije vprašajo tudi kontekstualno. Na zavihku **Poveži** kartica nad seznamom naprav pojasni, čemu služi dovoljenje za Bluetooth, in ponudi gumb **Odobri dovoljenje**; ko Android preneha vpraševati, se ta gumb spremeni v **Odpri nastavitve**.

## Na Google TV

> Različice za televizor za zdaj ne izdajamo.

Aplikacija se namesti na Google TV in deluje samo z daljincem. Nastavitev se konča po koraku Bluetooth. Fokus je prikazan kot obroč, seznama vozlišč in stikov pa se odpreta na prvi vrstici; **Nazaj** iz vsebine zaslona premakne na aktivni zavihek, drugi **Nazaj** pa vas vrne na začetni zaslon. Na zemljevidu **Izberi** začne premikanje s smernim gumbom (D-pad), ponovni **Izberi** približa, držanje pa oddalji, **Nazaj** pa zapusti zemljevid. V **Kanalih** ima vsak kanal ob sebi gumbe **Premakni gor**, **Premakni dol** in **Izbriši**.

Ste novi v mrežah mesh? [Vodnik za začetek](https://meshtastic.org/docs/getting-started) na meshtastic.org zajema izbiro strojne opreme, začetno nastavitev vozlišča in vašo prvo postavitev mreže mesh.

## Sorodne teme

- [Povezave](connections) — povežite svoje prvo vozlišče
- [Sporočila in kanali](messages-and-channels) — pošljite prvo sporočilo
- [Vozlišča](nodes) — oglejte si, kdo je še v vaši mreži
- [Zemljevid in točke poti](map-and-waypoints) — oglejte si položaje vozlišč
- [Nastavitve — radio in uporabnik](settings-radio-user) — nastavite vozlišče in uporabniški profil
