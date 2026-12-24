---
title: Početak rada
parent: Korisnički priručnik
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Početak rada

Ova stranica obuhvaća tijek pokretanja aplikacije MT_SW za Android pri prvom otvaranju, čemu služi svako dopuštenje i kako im se kasnije vratiti.

## Prvo pokretanje

Kad prvi put otvorite aplikaciju, ona Vas vodi kroz uvodni tijek koji postavlja bitna dopuštenja i postavke. Svaki korak završite redom ili ga preskočite — ništa ovdje nije ponuda koja se pojavi samo jednom. Svako dopuštenje možete pregledati i dodijeliti kasnije u odjeljku **Dopuštenja** u **Postavkama** unutar aplikacije.

### Zaslon dobrodošlice

Zaslon dobrodošlice predstavlja MT_SW s tri retka značajki:

| | |
|---|---|
| **Ostanite povezani bilo gdje** | Komunicirajte izvan mreže s prijateljima i zajednicom bez mobilnog signala. |
| **Stvorite vlastite mreže** | Jednostavno postavite privatne mesh mreže za siguran i pouzdan komunikaciju u udaljenim područjima. |
| **Pratite i dijelite lokacije** | Dijelite svoju lokaciju u stvarnom vremenu i držite grupu usklađenom uz ugrađene GPS značajke. |

Dodirnite **Započni** da nastavite kroz postupak postavljanja.

![Zaslon dobrodošlice](../../assets/screenshots/onboarding_welcome.png)

## Dopuštenja

Aplikacija tijekom postavljanja traži nekoliko dopuštenja. Svako ima određenu svrhu, a neka su potrebna za osnovnu funkcionalnost.

### Dopuštenje za Bluetooth

Bluetooth je primarni način veze između Vašeg telefona i mesh čvora. Zaslon **Bluetooth** pokazuje što Vam dopuštenje omogućuje:
- **Otkrivanje** — pronalaženje i prepoznavanje MT_SW uređaja u Vašoj blizini.
- **Konfiguracija** — bežično upravljanje postavkama i kanalima uređaja.

Na Androidu 12 i novijem Android pita jednom, za **Uređaje u blizini**, i to jedno dopuštenje pokriva i skeniranje i povezivanje. Bez njega ćete morati koristiti USB ili TCP veze. Na hardveru bez Bluetooth LE-a postavljanje preskače ovaj zaslon.

### Dopuštenje za lokaciju

> ℹ️ **Napomena:** Lokacija nije potrebna za Bluetooth na Androidu 12 i novijem. **Android 11 i stariji** prikazuju jedan korak lokacije, na zaslonu Bluetooth, umjesto dva — ta izdanja smatraju Bluetooth skeniranje mogućnošću lokacije, pa aplikacija traži Lokaciju umjesto „Uređaja u blizini”. Traženje dvaput Vas gura prema točki u kojoj Android uopće prestaje prikazivati dijaloški okvir (drugo odbijanje na Androidu 11; kućica „Ne pitaj ponovno” na Androidu 10 i starijem). Na **Androidu 12 i novijem** ta dva dopuštenja su odvojena: „Uređaji u blizini” deklarirani su kao `neverForLocation`, a odbijanje Lokacije ne sprječava pronalaženje ili povezivanje s čvorom.

MT_SW Vašu lokaciju koristi i za:
- prikaz Vašeg položaja na mesh karti
- izračun udaljenosti do drugih čvorova
- dijeljenje GPS koordinata s drugim članovima mreže (ako je uključeno)

Na Androidu 12 i novijem odaberite **Precizno** da podijelite svoj položaj s mrežom: približno dopuštenje Vas i dalje prikazuje na karti, ali dijeljenje položaja treba preciznu lokaciju.

Dodijelite **„Dok koristim aplikaciju”**. Aplikacija ne traži lokaciju u pozadini — `ACCESS_BACKGROUND_LOCATION` nije u njezinu manifestu — pa Android neće ponuditi opciju „Uvijek”, a ažuriranja položaja događaju se dok je aplikacija u prvom planu ili dok radi njezina usluga u prvom planu.

Odbijanje ostavlja ostatak aplikacije u radu: na Androidu 12 i novijem Bluetooth ostaje netaknut, a onemogućeni su samo prikaz položaja na karti i dijeljenje položaja. Na Androidu 11 i starijem prestaje i Bluetooth skeniranje, jer je to dopuštenje o kojem Android ovisi — a da bi skeniranje išta vratilo, mora biti uključene i sustavne **Usluge lokacije**.

### Dopuštenje za obavijesti

Obavijesti Vas upozoravaju na:
- dolazne poruke iz kanala i izravne poruke
- nove čvorove koji se pridružuju mreži
- nisku bateriju na udaljenom čvoru

Postavke obavijesti možete naknadno fino podesiti u postavkama sustava Android — aplikacija stvara zaseban kanal obavijesti za svaku kategoriju (uz nekoliko internih, poput pozadinske usluge), pa ih možete uključiti ili utišati pojedinačno.

### Dopuštenje za kritična upozorenja

Kritična upozorenja su obavijesti visokog prioriteta koje probijaju način Ne uznemiravaj — za hitna upozorenja mreže i hitne poruke.

Ovaj korak nije upit za dopuštenje tijekom rada. Nema dijaloškog okvira za dodjelu ili odbijanje: gumb otvara stranicu postavki sustava Android za kanal **Upozorenja obavijesti** aplikacije, gdje sami uključujete probijanje. Dodirnite **Podesi kritična upozorenja** da otvorite tu stranicu, ili **Preskoči** da nastavite — istoj stranici možete kasnije doći iz postavki obavijesti Androida za MT_SW. Ovaj korak se pojavljuje samo ako ste na prethodnom zaslonu dodijelili obavijesti — ako ih preskočite ili odbijete, postavljanje tu završava.

### Kasnije pregledavanje dopuštenja

Odjeljak **Dopuštenja** u **Postavkama** sažima stanje svakog dopuštenja tijekom rada. Na Androidu 12 i novijem navodi pet: **Dopuštenje za uređaje u blizini** (Bluetooth), **Dopuštenje za lokaciju**, **Obavijesti aplikacije**, **Dopuštenje za kameru** (skeniranje QR kodova kanala, kontakata i kodova za povezivanje) i **Dopuštenje za lokalnu mrežu** (pronalaženje i dosezanje čvorova na Vašoj Wi-Fi mreži). Na hardveru bez Bluetooth LE-a redak **Dopuštenje za uređaje u blizini** izostavlja se. Na Androidu 11 i starijem jedan redak **Dopuštenje za lokaciju** pokriva i Bluetooth i lokaciju, pa ih je četiri. Posljednja dva se nikad ne traže tijekom postavljanja, nego tek kad ih značajka prvi put zatraži.

Odjeljak glasi *Sve dopušteno* kad je svako dopuštenje dodijeljeno, *Ništa ne traži Vašu pozornost* kad neka nikad nisu bila zatražena, a kad je neko odbijeno navodi broj — u tom slučaju se sam raširi. Redak dodirnite da ga raširite ili sažmete u bilo kojem trenutku:

| Stanje | Što radi dodir na redak |
|---|---|
| **Dopušteno** | Otvara stranicu sustava, da pregledate ili opozovete dopuštenje |
| **Još nije traženo** | Traži ga |
| **Odbijeno — odaberite za dopuštanje** | Objašnjava čemu dopuštenje služi, zatim pita ponovno ako pristanete |
| **Blokirano — odaberite za otvaranje postavki sustava** | Android više neće prikazati dijaloški okvir, pa se otvara stranica na kojoj ga možete ponovno uključiti |
| **Nije potrebno u ovoj verziji Androida** | Ništa — dopuštenje ne postoji na Vašem uređaju |
| **Samo približno** | Prikazuje se u retku lokacije dok je dijeljenje položaja uključeno, a Android dodjeljuje samo približnu lokaciju. Dijeljenje treba preciznu lokaciju |

Ovo je najvažnije za obavijesti. Ako ih odbijete tijekom postavljanja, ovaj redak je put natrag: Android prestaje prikazivati dijaloški okvir kad ga čvrsto odbijete (drugo odbijanje), a tada se ovaj redak mijenja u **Blokirano** i šalje Vas na stranicu postavki sustava. Upit za obavijesti postoji samo na Androidu 13 i novijem — na starijim verzijama obavijesti su uključene prema zadanim postavkama i upravljaju se iz postavki samog Androida.

## Nakon postavljanja

Nakon što dodijelite dopuštenja, aplikacija otvara glavno sučelje. Vaša prva radnja treba biti povezivanje s mesh čvorom — detaljne upute potražite u [Veze](connections). Čvor koji još nema LoRa regiju pri prvom povezivanju otvara vođeno postavljanje — pogledajte [Nakon prvog povezivanja](connections#nakon-prve-veze).

> 💡 **Savjet:** Ako ste tijekom postavljanja preskočili neka dopuštenja, otvorite odjeljak **Dopuštenja** u **Postavkama** aplikacije. Tamo je navedeno svako dopuštenje tijekom rada s njegovim trenutačnim stanjem i putom natrag — uključujući obavijesti, za koje sustav sam od sebe neće ponovno pitati.

Značajke također pitaju u kontekstu. Na kartici **Poveži** kartica iznad popisa uređaja objašnjava čemu služi Bluetooth dopuštenje i nudi gumb **Dodijeli dopuštenje**; kad Android prestane pitati, taj gumb postaje **Otvori postavke**.

## Na Google TV-u

> Verziju za televizor zasad ne objavljujemo.

Aplikacija se instalira na Google TV i radi samo s daljinskim upravljačem. Postavljanje završava nakon koraka za Bluetooth. Fokus se prikazuje kao prsten, a popisi čvorova i kontakata otvaraju se na svom prvom retku; **Natrag** iz sadržaja zaslona vraća na aktivnu karticu, a drugi **Natrag** vodi na početni zaslon. Na karti **Odaberi** započinje pomicanje smjerovnim tipkama, ponovni **Odaberi** povećava, držanje ga smanjuje, a **Natrag** izlazi. U **Kanalima** uz svaki kanal su **Pomakni gore**, **Pomakni dolje** i **Obriši**.

Ako ste novi u mesh mrežama, [vodič za početak rada](https://meshtastic.org/docs/getting-started) na meshtastic.org pokriva odabir hardvera, početnu konfiguraciju čvora i Vaše prvo postavljanje mreže.

## Povezane teme

- [Veze](connections) — uparivanje prvog čvora
- [Poruke i kanali](messages-and-channels) — slanje prve poruke
- [Čvorovi](nodes) — pogledajte tko je još na Vašoj mreži
- [Karta i točke](map-and-waypoints) — prikaz položaja čvorova
- [Postavke — Uređaj i korisnik](settings-radio-user) — konfiguracija čvora i korisničkog profila
