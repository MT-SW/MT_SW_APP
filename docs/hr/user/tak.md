---
title: Integracija TAK-a
parent: Korisnički priručnik
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integracija TAK-a

MT_SW se integrira s ekosustavom Team Awareness Kit (TAK), što omogućuje suradnju čvorova mreže s TAK aplikacijama poput ATAK-a i WinTAK-a.

## Pregled

TAK modul omogućuje čvorovima mreže da:
- dijele podatke o položaju u CoT (Cursor on Target) formatu koji je kompatibilan s TAK-om
- se prikazuju kao članovi tima na TAK kartama
- primaju TAK PLI (Position Location Information) poruke

## Postavljanje

### Preduvjeti

- Instaliran ATAK (Android Team Awareness Kit), iTAK ili WinTAK
- Vaša **Uloga uređaja** (Konfiguracija uređaja) postavljena na **TAK** ili **TAK Tracker** — to je ono što uopće čini da se TAK modul pojavi u Konfiguraciji modula
- Firmware 2.8.0 ili noviji na čvoru. Stariji firmware prihvaća upis TAK konfiguracije, ali je nikad ne pohranjuje, pa aplikacija sakriva stavku TAK modula ispod te verzije čak i kad je uloga ispravno postavljena. Pogledajte [Ažuriranja firmwarea](firmware)

> ⚠️ **Upozorenje:** Stari **ATAK dodatak** više nije dio ovog puta i ne može
> raditi. Povezivao se preko međuprocesnog AIDL API-ja, koji je uklonjen u aplikaciji 2.8.0; usluga mreže
> radi samo unutar procesa. Nemojte ga instalirati. Suradnja se odvija preko lokalnog TAK poslužitelja aplikacije
> i Pretvarača mreže u CoT, oboje opisano u sljedećim odjeljcima, uz standardni ATAK na istom telefonu ili WinTAK na istom računalu.

### Konfiguracija

Idite na **Postavke → Konfiguracija modula → TAK (ATAK)**. Postavke modula su Vaš TAK identitet —
ovdje nema zasebnog prekidača za uključivanje, jer je postavka **Uloga uređaja** u Konfiguraciji uređaja ono što
uključuje TAK. Vaš čvor emitira taj identitet, koji se prikazuje na TAK kartama.

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| Uloga | Vaša operativna uloga unutar tima: Član tima, Vođa tima, Stožer, Snajperist, Liječnik, Prethodni promatrač, RTO ili K9 | Zadano (Član tima) |
| Tim | Boja Vašeg tima na TAK karti, jedna od 14 standardnih TAK boja tima, poput Plava, Crvena, Cijan ili Zelena | Zadano (Cijan) |

Vaš TAK pozivni znak nije zasebna postavka. Firmware koristi dugi naziv Vašeg čvora.

Boje timova su standardne TAK boje, pa se dogovorite sa svojim TAK timom da koristite dosljedne dodjele timova.

### Lokalni TAK poslužitelj

Aplikacija može pokrenuti i **lokalni TAK poslužitelj**, pa se ATAK na **istom telefonu**, WinTAK na istom računalu na kojem radi aplikacija za računalo, ili ATAK/iTAK na istom iPhoneu ili iPadu mogu izravno povezati bez udaljenog TAK poslužitelja. Poslužitelj se veže samo na localhost (`127.0.0.1:8089`) i koristi TLS s uzajamnom provjerom certifikata (mTLS), pa mu ne mogu pristupiti drugi uređaji na mreži.

Otvorite **Postavke → Napredno → TAK poslužitelj**. To su postavke aplikacije spremljene na ovom telefonu, zbog čega su uz **Ažuriranje firmwarea** i **Ploču za otklanjanje grešaka**, a ne pod konfiguracijom TAK modula — i zato ne trebaju ni TAK ulogu ni firmware 2.8.0. Na Androidu 17 i novijem, uključivanje poslužitelja traži dopuštenje za lokalnu mrežu koje je potrebno za otvaranje njegova priključka, i prije toga objašnjava zašto ako ste ga jednom odbili. Ako Android ne želi više pitati, aplikacija poslužitelj ponovno isključuje i nudi otvaranje postavki aplikacije:

![Postavke lokalnog TAK poslužitelja s prekidačem za uključivanje i opcijom izvoza](../../assets/screenshots/tak_server_enabled.png)

- **Uključi lokalni TAK poslužitelj** — pokreće mTLS poslužitelj samo za povratnu vezu na priključku **8089** za ATAK veze s istog uređaja. **Pretvarač mreže u CoT**, **TAK kanal mreže**, **Izvezi** i **Ponovno generiraj certifikate** pojavljuju se samo dok je uključen.
- **Status** — ispod prekidača: *Isključeno*, *Pokretanje TAK poslužitelja*, *Osluškuje na 127.0.0.1:8089 — čeka ATAK*, broj lokalnih klijentskih veza, *TAK poslužitelj ne radi* ili *Nije moguće pokrenuti TAK poslužitelj. Isključite ga i uključite da biste pokušali ponovno.* Ako klijent bude odbijen jer njegov certifikat ne pripada ovoj instalaciji, ispod statusa se pojavljuje upozorenje; ponovno izvezite paket podataka i uvezite ga u ATAK.
- **Pretvarač mreže u CoT** — isključeno zadano. Dok poslužitelj radi, ovo stvara CoT kontakt za svaki čvor u Vašoj bazi čvorova, pa se obični čvorovi mreže pojavljuju na ATAK karti kao kontakti. **Ovo je zamijenilo vidljivost čvorova iz starog dodatka** — bez toga se prikazuju samo čvorovi s TAK ulogom. Kad povezani čvor ima firmware stariji od 2.8.0 i prekidač je uključen, ispod njega se pojavljuje obavijest da se u ATAK prenose samo lokacija i chat poruke.
- **TAK kanal mreže** — bira na koji se kanal mreže šalje odlazni TAK promet (zadano: primarni kanal, indeks 0). Dolazni TAK promet prihvaća se s bilo kojeg kanala. Odgovara istoj postavci na iOS-u i u starom ATAK dodatku.
- **Izvezi TAK paket podataka** — stvara `.zip` paket podataka koji ATAK može uvesti da se poveže s ovim poslužiteljem. Ikona za dijeljenje na gornjoj traci radi isto. Certifikati u paketu jedinstveni su za ovu instalaciju.
- **Ponovno generiraj certifikate** — nakon potvrde izdaje novi identitet poslužitelja i klijenta. Svaki paket koji ste prije izvezli prestaje raditi, pa ga ponovno izvezite i ponovno uvezite u ATAK.
## TAK uloge

Čvorovi konfigurirani s ulogama povezanima s TAK-om ponašaju se drukčije od standardnih klijenata:

| Uloga | Opis |
|------|-------------|
| **TAK** | Za čvor uparen s ATAK uređajem. Isključuje mnoga rutinska emitiranja kako bi dala prednost toku CoT paketa. |
| **TAK Tracker** | Automatski emitira TAK PLI u intervalu koji postavlja konfiguracija položaja i isključuje mnoga rutinska emitiranja. Pogodan za čvorove položaja bez nadzora, poput vozila i opreme. |

> 💡 **Savjet:** Koristite **TAK Tracker** za uređaje kojima je potrebno samo javljanje položaja (npr. čvor montiran u vozilo). Koristite **TAK** za uređaje na kojima korisnici aktivno sudjeluju u TAK operacijama.

### CoT (Cursor on Target) format

TAK poruke koriste XML format Cursor on Target — vojni standard za dijeljenje podataka o situacijskoj svijesti. MT_SW pri premošćivanju prema TAK sustavima pretvara svoje interne protobuf poruke u CoT format, pa ručna pretvorba formata nije potrebna.

## Format prijenosa (V1 / V2)

MT_SW podržava dva TAK formata prijenosa, koji se biraju automatski prema firmwareu povezanog čvora — nije potrebna ručna konfiguracija:

| Format | Kompatibilnost | Značajke |
|--------|--------------|----------|
| V1 (naslijeđeni) | Firmware 2.7.x i stariji | Goli protobuf zapis na priključku 72. Podržava samo dijeljenje položaja (PLI) i chat (GeoChat) — oblici, oznake, rute i drugi tipizirani CoT događaji se odbacuju |
| V2 (trenutačni) | Firmware 2.8.0+ | Kompaktan zapis kompresiran zstd-om na priključku 78. Dodaje oblike, oznake, rute, zrakoplove, casevac, hitne slučajeve i zadatke CoT tipove, uz sve što podržava V1 |

Čvor i dalje prosljeđuje naslijeđene V1 pakete sa starijih čvorova, čak i dok sam radi V2, pa mreže s mješovitim firmwareom nastavljaju raditi.

## Korištenje s ATAK-om

Nakon postavljanja:
- čvorovi mreže se pojavljuju kao oznake na ATAK karti s natpisima pozivnih znakova
- chat poruke mogu premošćivati između mreže i TAK mreža
- ažuriranja položaja teku dvosmjerno između MT_SW i TAK-a
- čvorovi TAK Tracker automatski emitiraju PLI — njihovi se položaji pojavljuju na ATAK kartama bez ikakve konfiguracije na strani ATAK-a
- Na Androidu se rute primljene iz mreže također spremaju kao paket podataka (`.zip`) u **Preuzimanja**; uvezite ga u ATAK da dodate rutu. Ruta koju je pošiljatelj morao skratiti sprema se s „(incomplete)“ u nazivu, a ruta s točkom izvan valjanih koordinata ili s više od 64 točke ne sprema se. Ažuriranje iste rute prepisuje njezinu datoteku umjesto da dodaje kopiju. Nakon ponovnog instaliranja aplikacije, prvo ažuriranje rute sprema jednu kopiju s novim imenom, a kasnija ažuriranja prepisuju tu kopiju. Na Androidu 9 i starijim datoteka se umjesto toga sprema u mapu same aplikacije pod `Android/data`. Aplikacija za računalo ne sprema datoteke ruta

> ℹ️ **Napomena:** Integracija TAK-a zahtijeva određene uloge čvorova. Standardni klijentski čvorovi automatski ne sudjeluju u TAK operacijama — iako s uključenim **Pretvaračem mreže u CoT** i dalje se pojavljuju na ATAK karti kao kontakti.

## Rješavanje problema

| Problem | Uzrok | Rješenje |
|---------|-------|----------|
| Čvor se ne pojavljuje na ATAK karti | Pogrešna postavka **Uloge uređaja**, ili je Pretvarač mreže u CoT isključen | Postavite **Ulogu uređaja** čvora na TAK ili TAK Tracker. Da se obični čvorovi (bez TAK uloge) pojave, također uključite **Pretvarač mreže u CoT** pod **Postavke → Napredno → TAK poslužitelj** |
| Ažuriranja položaja su zastarjela | Izgubljen GPS signal ili predug interval | Provjerite stanje GPS-a; smanjite interval emitiranja položaja u Konfiguraciji položaja |
| ATAK prikazuje „odspojen” | Lokalni TAK poslužitelj je isključen, ili je ATAK usmjeren drugdje | Provjerite je li **Uključi lokalni TAK poslužitelj** uključen i povezuje li se ATAK na `127.0.0.1:8089` — ako niste sigurni, ponovno uvezite izvezeni paket podataka |
| Oblici, oznake ili rute se ne premošćuju | Čvor pošiljatelj koristi naslijeđeni V1 (firmware 2.7.x ili stariji) | Ažurirajte firmware čvora pošiljatelja na 2.8.0+ za V2 format prijenosa |
| CoT podaci ne teku | Neusklađenost kanala | Svi TAK čvorovi moraju biti na istom kanalu s odgovarajućim šifriranjem |

## Sigurnosna razmatranja

> 🔒 **Privatnost:** TAK podaci dijele Vaš položaj i informacije o pozivnom znaku. TAK modul poštuje isto šifriranje kanala
> kao i ostale poruke mreže — u osjetljivim okruženjima
> koristite kanal s ključem koji nije zadani.

## Povezane teme

- [Postavke — Moduli i administracija](settings-module-admin) — konfiguracija TAK modula
- [Čvorovi](nodes) — uloge TAK i TAK Tracker na popisu čvorova
- [Karta i točke](map-and-waypoints) — položaji čvorova na karti
