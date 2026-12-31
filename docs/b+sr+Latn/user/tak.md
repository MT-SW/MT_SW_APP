---
title: TAK integracija
parent: Uputstvo za korisnika
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK integracija

MT_SW se integriše sa ekosistemom Team Awareness Kit (TAK), što omogućava saradnju između čvorova mreže i TAK aplikacija, kao što su ATAK i WinTAK.

## Pregled

TAK modul omogućava čvorovima mreže da:
- Dele podatke o položaju u CoT (Cursor on Target) formatu koji je saglasan sa TAK-om
- Pojave se kao članovi tima na TAK mapama
- Primaju TAK PLI (Position Location Information) poruke

## Podešavanje

### Preduslovi

- Instaliran ATAK (Android Team Awareness Kit), iTAK ili WinTAK
- **Uloga uređaja** vašeg čvora (Konfiguracija uređaja) postavljena na **TAK** ili **TAK Tracker** — to je ono što uopšte čini da se TAK modul pojavi u Konfiguraciji modula
- Firmver 2.8.0 ili noviji na čvoru. Stariji firmver prihvata upis TAK konfiguracije, ali je nikad ne čuva, pa aplikacija sakriva stavku TAK modula ispod te verzije čak i kad je uloga ispravno postavljena. Vidite [Ažuriranja firmvera](firmware)

> ⚠️ **Upozorenje:** Stari **ATAK dodatak** više nije deo ovog puta i ne može
> da radi. Premošćavao je preko međuprocesnog AIDL API-ja, koji je uklonjen u verziji aplikacije 2.8.0; mrežni
> servis radi samo u istom procesu. Nemojte ga instalirati. Saradnja radi preko lokalnog TAK servera same aplikacije i Konvertora Mesh u CoT, oba opisana u sledećim odeljcima, uz standardni ATAK na istom telefonu ili WinTAK na istom računaru.

### Podešavanje

Idite na **Podešavanja → Konfiguracija modula → TAK (ATAK)**. Sopstvena podešavanja modula su vaš TAK identitet —
ovde nema posebnog prekidača za uključivanje, jer je **Uloga uređaja** u Konfiguraciji uređaja ono što uključuje TAK. Vaš čvor emituje ovaj identitet, koji se pojavljuje na TAK mapama.

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| Uloga | Vaša operativna uloga u timu: Član tima, Vođa tima, Štab, Snajperist, Sanitetlija, Napredni izviđač, RTO ili K9 | Podrazumevano (Član tima) |
| Tim | Boja vašeg tima na TAK mapi, jedna od 14 standardnih TAK boja timova, kao što su Plava, Crvena, Cijan ili Zelena | Podrazumevano (Cijan) |

Vaš TAK pozivni znak nije posebno podešavanje. Firmver koristi dugo ime vašeg čvora.

Boje timova su standardne TAK boje timova, zato se dogovorite sa svojim TAK timom da koristite dosledne raspodele timova.

### Lokalni TAK server

Aplikacija može pokrenuti i **lokalni TAK server**, tako da se ATAK na **istom telefonu**, WinTAK na istom računaru na kojem radi aplikacija za računar, ili ATAK/iTAK na istom iPhone-u ili iPad-u mogu povezati direktno, bez udaljenog TAK servera. Server se vezuje samo za localhost (`127.0.0.1:8089`) i koristi TLS sa uzajamnom autentifikacijom sertifikata (mTLS), pa nije dostupan sa drugih uređaja na mreži.

Otvorite **Podešavanja → Napredno → TAK server**. To su podešavanja aplikacije koja se čuvaju na ovom telefonu, zato stoje pored **Ažuriranja firmvera** i **Panela za otklanjanje grešaka**, a ne ispod konfiguracije TAK modula — i zato ne trebaju ni TAK ulogu ni firmver 2.8.0. Na Android-u 17 i novijem, uključivanje servera traži dozvolu za lokalnu mrežu koju treba da otvori svoju utičnicu, i najpre objašnjava zašto ako ste je jednom odbili. Ako Android više ne pita, aplikacija ponovo isključuje server i nudi da otvori podešavanja aplikacije:

![Podešavanja lokalnog TAK servera sa prekidačem za uključivanje i opcijom izvoza](../../assets/screenshots/tak_server_enabled.png)

- **Uključi lokalni TAK server** — pokreće mTLS server samo za petlju na portu **8089** za ATAK veze sa istog uređaja. **Konvertor Mesh u CoT**, **TAK kanal mreže**, **Izvezi** i **Ponovo napravi sertifikate** pojavljuju se samo dok je uključen.
- **Stanje** — ispod prekidača: *Isključeno*, *Pokretanje TAK servera*, *Sluša na 127.0.0.1:8089 — čeka ATAK*, broj lokalnih povezanih klijenata, *TAK server ne radi* ili *Nije moguće pokrenuti TAK server. Isključite i uključite ga da biste pokušali ponovo.* Ako se klijent odbije jer njegov sertifikat ne pripada ovoj instalaciji, upozorenje se pojavljuje ispod stanja; ponovo izvezite paket podataka i uvezite ga u ATAK.
- **Konvertor Mesh u CoT** — podrazumevano isključeno. Kad server radi, ovo stvara CoT kontakt za svaki čvor u vašoj bazi čvorova, tako da se obični čvorovi mreže pojavljuju na ATAK mapi kao kontakti. **Ovo je ono što je zamenilo vidljivost čvorova starog dodatka** — bez njega se pojavljuju samo čvorovi sa TAK ulogom. Kad povezani čvor ima firmver stariji od 2.8.0 i prekidač je uključen, ispod njega se pojavljuje napomena koja kaže da se ka ATAK-u premošćavaju samo položaj i poruke za ćaskanje.
- **TAK kanal mreže** — bira na koji kanal mreže se šalje odlazni TAK saobraćaj (podrazumevano: osnovni kanal, indeks 0). Dolazni TAK saobraćaj se prihvata sa bilo kog kanala. Odgovara istovetnom podešavanju na iOS-u i u starom ATAK dodatku.
- **Izvezi TAK paket podataka** — pravi `.zip` paket podataka koji ATAK može da uveze da bi se povezao na ovaj server. Ikonica deljenja u gornjoj traci radi isto. Sertifikati u paketu su jedinstveni za ovu instalaciju.
- **Ponovo napravi sertifikate** — izdaje novi identitet servera i klijenta posle potvrde. Svaki paket koji ste ranije izvezli prestaje da radi, pa ga ponovo izvezite i ponovo uvezite u ATAK.
## TAK uloge

Čvorovi podešeni sa TAK ulogama ponašaju se drugačije od standardnih klijenata:

| Uloga | Opis |
|------|-------------|
| **TAK** | Za čvor uparen sa ATAK uređajem. Isključuje mnoga redovna emitovanja da bi se dala prednost toku CoT paketa. |
| **TAK Tracker** | Automatski emituje TAK PLI, u intervalu podešenom u konfiguraciji položaja, i isključuje mnoga redovna emitovanja. Pogodan za pozicione signale bez nadzora, kao što su vozila i oprema. |

> 💡 **Savet:** Koristite **TAK Tracker** za uređaje kojima je potrebno samo da jave položaj (na primer čvor postavljen u vozilu). Koristite **TAK** za uređaje na kojima korisnici aktivno učestvuju u TAK operacijama.

### CoT (Cursor on Target) format

TAK poruke koriste XML format Cursor on Target — vojni standard za deljenje podataka o situacionoj svesnosti. MT_SW pretvara svoje interne protobuf poruke u CoT format kad premošćava ka TAK sistemima, pa nije potrebna ručna konverzija formata.

## Format prenosa (V1 / V2)

MT_SW podržava dva TAK formata prenosa, koja se biraju automatski prema firmveru povezanog čvora — nije potrebno ručno podešavanje:

| Format | Saglasnost | Funkcije |
|--------|--------------|----------|
| V1 (zastareo) | Firmver 2.7.x i stariji | Čisto protobuf kodiranje na portu 72. Podržava samo deljenje položaja (PLI) i ćaskanje (GeoChat) — oblici, oznake, rute i drugi tipizovani CoT događaji se odbacuju |
| V2 (aktuelni) | Firmver 2.8.0+ | Kompaktno kodiranje kompresovano zstd-om na portu 78. Dodaje oblike, oznake, rute, vazduhoplove, casevac, hitne slučajeve i CoT tipove zadataka na sve što V1 podržava |

Čvor i dalje prosleđuje zastarele V1 pakete sa starijih čvorova, čak i kad sam radi na V2, pa mreže sa mešanim firmverom i dalje rade.

## Korišćenje sa ATAK-om

Kad je podešeno:
- čvorovi mreže se pojavljuju kao oznake na ATAK mapi sa natpisima pozivnih znakova
- poruke za ćaskanje mogu se premošćavati između mreže i TAK mreža
- ažuriranja položaja teku u oba smera između MT_SW-a i TAK-a
- čvorovi TAK Tracker automatski emituju PLI — njihovi položaji se pojavljuju na ATAK mapama bez ikakve podešavanja na strani ATAK-a
- Na Android-u se rute primljene iz mreže takođe čuvaju kao paket podataka (`.zip`) u **Preuzimanjima**; uvezite ga u ATAK da dodate rutu. Ruta koju je pošiljalac morao da skrati čuva se sa „(incomplete)” u nazivu, a ruta sa tačkom van važećih koordinata ili sa više od 64 tačke se ne čuva. Ažuriranje iste rute prepisuje njenu datoteku, a ne dodaje kopiju. Nakon ponovnog instaliranja aplikacije, prvo ažuriranje rute sačuva jednu kopiju sa drugim nazivom, a kasnija ažuriranja prepisuju tu. Na Android-u 9 i starijem datoteka ide u fasciklu same aplikacije pod `Android/data`. Aplikacija za računar ne čuva datoteke ruta

> ℹ️ **Napomena:** Saradnja sa TAK-om zahteva određene uloge čvorova. Standardni klijentski čvorovi ne učestvuju automatski u TAK operacijama — iako se, sa uključenim **Konvertorom Mesh u CoT**, i dalje pojavljuju na ATAK mapi kao kontakti.

## Rešavanje problema

| Problem | Uzrok | Rešenje |
|---------|-------|--------|
| Čvor se ne pojavljuje na ATAK mapi | Pogrešna **Uloga uređaja** ili isključen Konvertor Mesh u CoT | Postavite **Ulogu uređaja** čvora na TAK ili TAK Tracker. Da bi se obični čvorovi (bez TAK uloge) pojavili, uključite i **Konvertor Mesh u CoT** pod **Podešavanja → Napredno → TAK server** |
| Ažuriranja položaja su zastarela | Izgubljen GPS fiksni položaj ili predug interval | Proverite stanje GPS-a; smanjite interval emitovanja položaja u Konfiguraciji položaja |
| ATAK prikazuje „veza prekinuta” | Lokalni TAK server je isključen, ili je ATAK usmeren na drugi server | Proverite da je **Uključi lokalni TAK server** uključen i da se ATAK povezuje na `127.0.0.1:8089` — ako niste sigurni, ponovo uvezite izvezeni paket podataka |
| Oblici, oznake ili rute se ne premošćavaju | Čvor pošiljalac je na zastarelom V1 (firmver 2.7.x ili stariji) | Ažurirajte firmver čvora pošiljaoca na 2.8.0+ za V2 format prenosa |
| CoT podaci ne teku | Neusaglašen kanal | Svi TAK čvorovi moraju biti na istom kanalu sa odgovarajućim šifrovanjem |

## Bezbednosna razmatranja

> 🔒 **Privatnost:** TAK podaci dele vaš položaj i podatke o pozivnom znaku. TAK modul poštuje
> isto šifrovanje kanala kao i ostale poruke mreže — u osetljivim okruženjima koristite
> kanal sa ključem koji nije podrazumevani.

## Povezane teme

- [Podešavanja — Moduli i administracija](settings-module-admin) — konfiguracija TAK modula
- [Čvorovi](nodes) — TAK i TAK Tracker uloge na spisku čvorova
- [Mapa i tačke](map-and-waypoints) — položaji čvorova na mapi
