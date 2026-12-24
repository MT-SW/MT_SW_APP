---
title: Početak rada
parent: Uputstvo za korisnika
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Početak rada

Ova stranica opisuje tok prvog pokretanja Android aplikacije MT_SW, za šta služi svaka dozvola i kako ih kasnije možete ponovo pregledati.

## Prvo pokretanje

Kada prvi put otvorite aplikaciju, ona vas vodi kroz uvodni tok koji podešava osnovne dozvole i postavke. Pređite svaki korak po redu ili ga preskočite — ništa ovde nije ponuda koja se daje jednom. Svaku dozvolu možete kasnije pregledati i odobriti u odeljku **Dozvole** na ekranu **Podešavanja** unutar aplikacije.

### Ekran dobrodošlice

Ekran dobrodošlice predstavlja MT_SW sa tri reda funkcija:

|                               |                                                                                                                |
| ----------------------------- | -------------------------------------------------------------------------------------------------------------- |
| **Ostanite povezani gde god da ste** | Komunicirajte van mreže sa prijateljima i zajednicom bez mobilne mreže. |
| **Napravite sopstvene mreže** | Lako postavite privatne mesh mreže za bezbednu i pouzdanu komunikaciju na udaljenim područjima. |
| **Pratite i delite položaje** | Delite svoj položaj u realnom vremenu i držite svoju grupu usklađenom uz ugrađene GPS funkcije. |

Dodirnite **Počni** da biste prošli kroz tok podešavanja.

![Ekran dobrodošlice](../../assets/screenshots/onboarding_welcome.png)

## Dozvole

Aplikacija traži više dozvola tokom podešavanja. Svaka služi određenoj svrsi, a neke su neophodne za osnovne funkcije.

### Dozvola za Bluetooth

Bluetooth je glavni način veze između vašeg telefona i čvora mreže. Ekran **Bluetooth** prikazuje šta vam dozvola donosi:
- **Otkrivanje** — nalaženje i prepoznavanje MT_SW uređaja u vašoj blizini.
- **Konfiguracija** — bežično upravljanje podešavanjima uređaja i kanalima.

Na Android-u 12 i novijem, Android pita jednom, za **Uređaje u blizini**, i to jedno odobrenje pokriva i skeniranje i povezivanje. Bez njega ćete morati da koristite USB ili TCP vezu. Na hardveru bez Bluetooth LE-a podešavanje preskače ovaj ekran.

### Dozvola za lokaciju

> ℹ️ **Napomena:** Lokacija nije potrebna za Bluetooth na Android-u 12 i novijem. **Android 11 i stariji** prikazuju jedan korak za lokaciju, na ekranu Bluetooth, a ne dva — ova izdanja tretiraju Bluetooth skeniranje kao mogućnost lokacije, pa aplikacija traži Lokaciju umesto „Uređaja u blizini“. Traženje dva puta gurnulo bi vas do tačke u kojoj Android više uopšte ne prikazuje prozor (drugo odbijanje na Android-u 11; opcija „Ne pitaj ponovo“ na Android-u 10 i starijem). Na **Android-u 12 i novijem** to su dva odvojena zahteva: „Uređaji u blizini“ je objavljen kao `neverForLocation`, a odbijanje lokacije ne sprečava da nađete ili povežete čvor.

MT_SW koristi i vašu lokaciju za:
- Prikaz vašeg položaja na mapi mreže
- Izračunavanje rastojanja do drugih čvorova
- Deljenje vaših GPS koordinata sa drugim članovima mreže (ako je uključeno)

Na Android-u 12 i novijem izaberite **Precizno** da biste delili svoj položaj sa mrežom: približna dozvola i dalje vas prikazuje na mapi, ali deljenje položaja zahteva preciznu lokaciju.

Odobrite **„Dok koristite aplikaciju“**. Aplikacija ne traži lokaciju u pozadini — `ACCESS_BACKGROUND_LOCATION` nije u njenom manifestu — pa Android neće ponuditi opciju „Uvek“, a osvežavanja položaja se dešavaju dok je aplikacija u prvom planu ili radi svojom uslugom u prvom planu.

Odbijanje ostavlja ostatak aplikacije u radu: na Android-u 12 i novijem Bluetooth nije pogođen, a isključeni su samo položaj na mapi i deljenje položaja. Na Android-u 11 i starijem prestaje i Bluetooth skeniranje, jer je to dozvola na koju Android ga vezuje — a da bi skeniranje nešto vratilo, mora biti uključene i sistemske **Usluge lokacije**.

### Dozvola za obaveštenja

Obaveštenja vas upozoravaju na:
- Dolazne poruke sa kanala i direktne poruke
- Nove čvorove koji se pridružuju mreži
- Nisku bateriju na udaljenom čvoru

Postavke obaveštenja možete kasnije fino podesiti u Android sistemskim podešavanjima — aplikacija pravi poseban kanal obaveštenja za svaku kategoriju (uz nekoliko unutrašnjih, kao što je pozadinska usluga), pa ih možete uključiti ili utišati pojedinačno.

### Dozvola za kritična upozorenja

Kritična upozorenja su obaveštenja visokog prioriteta koja probijaju režim Ne uznemiravaj — za hitna upozorenja mreže i urgentne poruke.

Ovaj korak nije zahtev za dozvolu tokom rada. Nema prozora za odobrenje ili odbijanje: dugme otvara Android sistemsku stranicu za kanal **Obaveštenja o upozorenjima** aplikacije, gde sami uključujete proboj. Dodirnite **Podesi kritična upozorenja** da biste otvorili tu stranicu, ili **Preskoči** da nastavite — do iste stranice možete doći kasnije iz Android podešavanja obaveštenja za MT_SW. Ovaj korak se pojavljuje samo ako ste odobrili obaveštenja na prethodnom ekranu — preskočite ih ili odbacite i podešavanje se tu završava.

### Kasnije pregledajte dozvole

Odeljak **Dozvole** na ekranu **Podešavanja** sažima gde je stala svaka dozvola tokom rada. Na Android-u 12 i novijem navodi pet: **Dozvola za uređaje u blizini** (Bluetooth), **Dozvola za lokaciju**, **Obaveštenja aplikacije**, **Dozvola za kameru** (skeniranje QR kodova kanala, kontakata i kodova za povezivanje) i **Dozvola za lokalnu mrežu** (nalaženje i dosezanje čvorova na vašoj Wi-Fi mreži). Na hardveru bez Bluetooth LE-a red **Dozvola za uređaje u blizini** se izostavlja. Na Android-u 11 i starijem jedan red **Dozvola za lokaciju** pokriva i Bluetooth i lokaciju, pa ih ima četiri. Poslednje dve se nikad ne traže tokom podešavanja, već tek kad ih funkcija prvi put zatraži.

Odeljak glasi *Sve je dozvoljeno* kad su sve dozvole odobrene, *Ništa ne zahteva vašu pažnju* kad neke nikad nisu tražene, a kad je neka odbijena navodi broj — i tada se sam proširuje. Dodirnite red da ga proširite ili skupite u bilo kom trenutku:

| Stanje | Šta dodir reda radi |
|---|---|
| **Dozvoljeno** | Otvara sistemsku stranicu, pa možete pregledati ili opozvati dozvolu |
| **Još nije zatraženo** | Traži je |
| **Odbijeno — dodirnite za dozvolu** | Objašnjava čemu dozvola služi, pa ponovo pita ako pristanete |
| **Blokirano — dodirnite za sistemska podešavanja** | Android više ne prikazuje svoj prozor, pa ovo otvara stranicu gde je možete ponovo uključiti |
| **Nije potrebno na ovoj verziji Android-a** | Ništa — dozvola ne postoji na vašem uređaju |
| **Samo približno** | Prikazuje se u redu lokacije kad je deljenje položaja uključeno a Android daje samo približnu lokaciju. Deljenje zahteva preciznu lokaciju |

Ovo je najvažnije za obaveštenja. Ako ih odbacite tokom podešavanja, ovaj red je način da se vratite: Android prestaje da prikazuje prozor kad ga čvrsto odbacite (drugo odbijanje), a tada se ovaj red pretvara u **Blokirano** i šalje vas na sistemsku stranicu podešavanja. Upit za obaveštenja postoji samo na Android-u 13 i novijem — na starijim verzijama obaveštenja su podrazumevano uključena i upravljaju se iz samih Android podešavanja.

## Posle podešavanja

Nakon što odobrite dozvole, aplikacija otvara glavni interfejs. Vaša prva radnja treba da bude povezivanje sa čvorom mreže — vidite [Veze](connections) za detaljna uputstva. Čvor koji još nema LoRa region pri prvom povezivanju otvara vođeno podešavanje — vidite [Posle prvog povezivanja](connections#posle-prve-veze).

> 💡 **Savet:** Ako ste preskočili neke dozvole tokom podešavanja, otvorite odeljak **Dozvole** na ekranu **Podešavanja** u aplikaciji. Sve dozvole tokom rada su navedene tamo sa svojim trenutnim stanjem i načinom da se vratite na njih — uključujući obaveštenja, za koja sistem sam neće ponovo tražiti dozvolu.

Funkcije takođe traže dozvolu prema kontekstu. Na kartici **Poveži** kartica iznad spiska uređaja objašnjava čemu služi dozvola za Bluetooth i nudi **Odobri dozvolu**; kada Android prestane da traži, to dugme postaje **Otvori podešavanja**.

## Na Google TV-u

> Verziju za televizor za sada ne objavljujemo.

Aplikacija se instalira na Google TV i radi samo sa daljinskim upravljačem. Podešavanje se završava posle koraka za Bluetooth. Fokus se prikazuje kao prsten, a liste čvorova i kontakata se otvaraju na prvom redu; **Nazad** iz sadržaja ekrana prelazi na aktivnu karticu, a drugi **Nazad** vodi na početni ekran. Na mapi, **Izaberi** počinje pomeranje strelicama, ponovo **Izaberi** uveličava, držanje ga umanjuje, a **Nazad** izlazi. Na **Kanalima** svaki kanal ima pored sebe **Pomeri gore**, **Pomeri dole** i **Obriši**.

Novi ste u mesh mrežama? [Vodič za početak](https://meshtastic.org/docs/getting-started) na meshtastic.org obuhvata izbor hardvera, početno podešavanje čvora i vašu prvu mesh mrežu.

## Povezane teme

- [Veze](connections) — uparite prvi čvor
- [Poruke i kanali](messages-and-channels) — pošaljite prvu poruku
- [Čvorovi](nodes) — vidite ko je još u vašoj mreži
- [Mapa i tačke](map-and-waypoints) — pregledajte položaje čvorova
- [Podešavanja — Uređaj i korisnik](settings-radio-user) — podesite svoj čvor i korisnički profil
