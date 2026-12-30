---
title: Dnevnici grešaka
parent: Uputstvo za korisnika
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Dnevnici grešaka

Kada nešto ne radi kako treba, dnevnici grešaka aplikacije su najkorisnija stvar koju možete priložiti uz izveštaj o grešci. MT_SW ih može **prikupiti za vas, iznutra aplikacije** — ne treba vam `adb` niti bilo kakva alatka za računar da ih prikupite.

Otvorite **Panel za otklanjanje grešaka** iz **Podešavanja → Napredno → Panel za otklanjanje grešaka**.

Ako prijavljujete problem, izvezite svoje dnevnike (vidite [Izvoz](#izvoz)) i priložite `.txt` datoteku uz izveštaj: greške MT_SW-a prijavljujte preko **Podešavanja → Prijavi grešku ili ideju** (naš Discord, grupe i mesh); samo kada se greška javlja i u originalnoj aplikaciji možete je prijaviti na [spisku problema Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Snimak dnevnika koji obuhvata trenutak kada je problem nastao pretvara „ne radi“ u nešto što programer stvarno može da prati.

## Tri kartice

Panel za otklanjanje grešaka ima četiri kartice (**Dnevnici uređaja** je dodatak MT_SW-a):

- **Paketi** — dekodovani saobraćaj mreže koji je vaš čvor poslao i primio (poruke na nivou protokola). Korisno za otklanjanje grešaka u ponašanju mreže i rutiranja.
- **Dnevnici aplikacije** — sopstveni dijagnostički dnevnik aplikacije (Android *logcat*), uključujući upozorenja, greške i tragove steka iz same aplikacije. Obično je to ono što izveštaju o grešci treba.
- **Dnevnici uređaja** — dnevnici uživo koje šalje sam uređaj (isto kao na njegovom serial portu), sa pretragom, bojama nivoa i izvozom. Prvo uključite „Dnevnici za otklanjanje grešaka“ u podešavanjima bezbednosti uređaja. Preko Bluetooth-a radi sa bilo kojim firmverom; preko Wi-Fi-ja i USB-a samo sa MT_SW firmverom.
- **Ogledalo** — prikaz uživo ekrana povezanog čvora sa daljinskim kontrolama; vidite [Ogledalo](#ogledalo).

Kartice **Paketi** i **Dnevnici aplikacije** imaju svaki svoje dugme **izvezi** i prave sopstvenu datoteku, pa možete uzeti ono što vam treba — ili oboje.

## Pregled paketa

Kartica **Packets** nabraja svaki zabeleženi paket; dodirnite jedan da ga proširite, uključujući njegov dekodirani sadržaj gde ga ima. Ispod njegove vrste, unos pokazuje kako je radio bio povezan (**Bluetooth**, **Network**, **Serial** ili **Demo Mode**) i kada je ta veza počela, a **Replayed by the radio** stoji na paketu koji je radio čuo pre nego što se aplikacija povezala. Unosi zabeleženi verzijom pre 2.8.7 ovo ne pokazuju.

- **Pretraga** — ukucajte u **Pretraži u dnevnicima…** da označite poklapanja, a između njih se krećete strelicama.
- **Filtri** — dodajte svoje tekstualne filtere, ili izaberite iz **Unapred podešenih filtera**: svoj ID čvora, adresu za emitovanje `!ffffffff`, `decoded`, današnji datum i svaki naziv porta. Prekidač poklapanja prebacuje između poklapanja sa bilo kojim filterom i poklapanja sa svima.
- **Settings** — zupčanik prikazuje **Packet log**: od jednog sata do godinu dana, **Keep forever** ili **Don't store**. Poslednja opcija, posle potvrde, briše sačuvane pakete svih radija i ne čuva nove. Ponovni izbor perioda uključuje dnevnik ponovo. Grafikoni čvorova, tragovi pozicija i traceroute se grade iz ovog dnevnika.
- **Clear Logs** — ikona za brisanje uklanja sačuvane pakete svih radija, posle potvrde. Novi paketi se i dalje čuvaju.

U aplikacijama za Android i računar svaki radio ima svoj dnevnik paketa. **Clear Logs** i **Don't store** brišu sve. Kraći period odmah važi za radio koji koristite, a za dnevnik drugog radija u roku od oko sat vremena posle prelaska na njega.

## Pregled dnevnika aplikacije

Kartica **Dnevnici aplikacije** prikazuje najnovije redove dnevnika **samo ove aplikacije** — nikad druge aplikacije na vašem telefonu.

- **Pretraga** — ukucajte u polje za pretragu da filtrirate na odgovarajuće redove.
- **Filter nivoa** — čipovi **V / D / I / W / E** uključuju ili isključuju redove Verbose, Debug, Info, Warn i Error. Dodirnite nivo da ga sakrijete; još jednom da ga vratite. Redovi Fatal se uvek prikazuju.
- **Osveži** — ikonica za osvežavanje ponovo čita najnovije dnevnike.

Redovi grešaka i upozorenja su obojeni da se problemi vide.

## Ogledalo

Kartica **Ogledalo** prikazuje ekran povezanog čvora. Piše **Nije povezano sa uređajem.** kada veza ne postoji, a **Ogledanje ekrana zahteva noviji firmver** kada čvor ne javlja ekran; D-pad u tom slučaju i dalje šalje tastere.

- **Ogledalo isključeno / Ogleda se** — prekidač stalno prenosi ekran, a **Osveži** preuzima jedan kadar. Na e-ink ekranu je bolje koristiti **Osveži**, jer se ekran sporije ažurira.
- **D-pad** — strelice, **OK** i **Nazad** pritiskaju dugmad čvora.
- **Tastatura** — čip **Tastatura** hvata tastere: strelice se kreću, Enter je OK, Esc je nazad, a ukucani tekst stiže do čvora. Na čvoru bez dodirnog panela, dodir ogledanog ekrana takođe ga uključuje ili isključuje. Na čvoru sa dodirom, dodir ili dodir i zadržavanje slike šalje dodir, a prevlačenje šalje jedan pravac.

Ogledanje prestaje kada napustite karticu, a kontrole su isključene na upravljanom čvoru.

Ogledanje zahteva firmver noviji od 2.8.2 na čvoru koji radi sa BaseUI. Čvorovi sa InkHUD-om ne mogu da se ogledaju, a čvorovi Meshtastic UI (MUI) samo sa firmverom napravljenim sa MUI ogledanjem, koje nijedno izdanje ne uključuje, i samo na pločama koje mogu da rade i sa BaseUI-jem. MUI čvor prenosi jednoj vezi u jednom trenutku, pa druga aplikacija ne dobija sliku dok prva ne prestane.

## Izvoz

Dodirnite ikonicu **preuzimanja** da sačuvate tekuće dnevnike u datoteku. Aplikacija prvo prikazuje upozorenje o tome šta datoteka sadrži — potvrdite ga, pa izaberite gde datoteka ide preko sistemskog birača datoteka. Datoteka nosi naziv s vremenskom oznakom (na primer `meshtastic_logcat_20260701_143312.txt`), pa se ponovni izvozi nikad ne prepisuju. Isto upozorenje štiti i izvoz sa kartice **Paketi**. Posle upozorenja aplikacija pita za format: tekst ili JSON (isti podaci, bez ključeva i lozinki, u strukturisanom obliku), za dnevnike paketa, dnevnike uređaja i logcat.

Veliki dnevnik paketa treba vremena da se sačuva. Ako se izvoz **Packets** zaustavi na pola, fajl se završava sa **Export stopped early: older entries are missing**. Izvezite ponovo da biste dobili ceo dnevnik.

Priložite tu datoteku uz izveštaj (vidite gore gde se šalje).

> 🔒 **Privatnost:** Izvozi automatski **uklanjaju** privatne ključeve, ključeve administratora, sesijske pristupne kodove i PSK-ove kanala, i potiskuju sirove bajtove paketa. Sve ostalo ostaje — datoteka može da sadrži tekst vaših poruka, tačne lokacije i podatke o čvorovima. Pročitajte je pre javnog deljenja, a ako sumnjate, deležite je privatno.

## Računar

Aplikacija za računar nema sistemski logcat, pa kartica **Dnevnici aplikacije** umesto toga prikazuje sopstveni snimljeni dnevnički izlaz aplikacije. Pretraga, filtriranje i izvoz rade na isti način. Izdanja snimaju redove Info, Warn i Error; redovi Verbose i Debug se pojavljuju samo u razvojnim verzijama.

## Povezane teme

- [Pomoć i dokumentacija u aplikaciji](help-and-docs) — čitanje ove dokumentacije van mreže u aplikaciji
- [Povezivanje](connections) — ako je problem već u povezivanju sa vašim čvorom
