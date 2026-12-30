---
title: Dnevnici za otklanjanje grešaka
parent: Korisnički priručnik
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Dnevnici za otklanjanje grešaka

Kad nešto ne radi kako treba, dnevnici za otklanjanje grešaka aplikacije su najkorisnija stvar koju možete priložiti prijavi greške. MT_SW ih može snimiti **za vas, unutar same aplikacije** — ne treba vam `adb` ni bilo kakav alat na računalu da ih prikupite.

Otvorite **Panel za otklanjanje grešaka** iz **Postavke → Napredno → Panel za otklanjanje grešaka**.

Ako šaljete prijavu problema, izvezite svoje dnevnike (vidi [Izvoz](#izvoz)) i priložite datoteku `.txt` uz prijavu: greške MT_SW prijavljujte preko **Postavke → Prijavi grešku ili ideju** (naš Discord, grupe i mesh); samo ako se greška javlja i u izvornoj aplikaciji, možete je prijaviti na [popisu problema Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Snimka dnevnika koja obuhvaća trenutak kad se problem dogodio pretvara "ne radi" u nešto što programer stvarno može pratiti.

## Tri kartice

Panel za otklanjanje grešaka ima četiri kartice (**Dnevnici uređaja** su dodatak MT_SW):

- **Paketi** — dekodirani mesh promet koji je vaš čvor poslao i primio (poruke na razini protokola). Korisno za dijagnozu ponašanja mesh mreže i usmjeravanja.
- **Dnevnici aplikacije** — vlastiti dijagnostički dnevnik aplikacije (Android *logcat*), uključujući upozorenja, greške i tragove poziva same aplikacije. Obično ovo treba prijava greške.
- **Dnevnici uređaja** — uživo dnevnici koje šalje sam uređaj (isto kao na njegovom serijskom priključku), uz pretraživanje, boje razina i izvoz. Prvo uključite "Dnevnike za otklanjanje grešaka" u sigurnosnim postavkama uređaja. Preko Bluetootha radi s bilo kojim firmverom; preko Wi-Fi-ja i USB-a samo s MT_SW firmverom.
- **Zrcalo** — prikaz uživo zaslona povezanog čvora s daljinskim upravljanjem; vidi [Zrcalo](#zrcalo).

Kartice **Paketi** i **Dnevnici aplikacije** imaju svaka svoj gumb **izvoz** i stvaraju svoju datoteku, pa uzmete onu koja vam treba — ili obje.

## Pregled paketa

Kartica **Paketi** prikazuje svaki zabilježeni paket; dodirnite jedan da ga proširite, uključujući njegov dekodirani sadržaj ako ga ima. Ispod njegove vrste unos pokazuje kako je radio bio povezan (**Bluetooth**, **Mreža**, **Serijski** ili **Demo način**) i kada je ta veza započela, te **Ponovno emitirao radio** na paketu koji je radio čuo prije nego što se aplikacija povezala. Unosi zabilježeni verzijom prije 2.8.7 ne prikazuju ove podatke.

- **Pretraga** — upišite u **Traži u dnevnicima…** za isticanje podudaranja, a između njih se krećete strelicama.
- **Filtri** — dodajte vlastite tekstualne filtre ili odaberite iz **Unaprijed postavljenih filtara**: vaš ID čvora, adresu za emitiranje `!ffffffff`, `decoded`, današnji datum i svaki naziv porta. Prekidač podudaranja mijenja između podudaranja bilo kojeg filtra i podudaranja svih.
- **Postavke** — ikona zupčanika prikazuje **Zapisnik paketa**: od jednog sata do godine, **Čuvaj zauvijek** ili **Ne pohranjuj**, što nakon potvrde briše spremljene pakete svih radija i ne sprema nove. Ponovni odabir razdoblja ponovno uključuje zapisnik. Grafovi čvorova, putanje položaja i traceroute grade se iz ovog zapisnika.
- **Obriši zapisnike** — ikona za brisanje uklanja, nakon potvrde, spremljene pakete svih radija. Novi paketi se i dalje spremaju.

U aplikacijama za Android i računalo svaki radio ima vlastiti zapisnik paketa. **Obriši zapisnike** i **Ne pohranjuj** brišu ih sve. Kraće razdoblje odmah se primjenjuje na radio koji koristite, a na zapisnik drugog radija unutar otprilike sat vremena nakon prebacivanja na njega.

## Pregled dnevnika aplikacije

Kartica **Dnevnici aplikacije** prikazuje najnovije retke dnevnika **samo ove aplikacije** — nikad druge aplikacije na vašem telefonu.

- **Pretraga** — upišite u okvir za pretraživanje da filtrirate na podudarajuće retke.
- **Filtar razina** — oznake **V / D / I / W / E** uključuju ili isključuju retke Verbose, Debug, Info, Warn i Error. Dodirnite razinu da je sakrijete; dodirnite ponovno da se vrati. Retke Fatal uvijek prikazuje.
- **Osvježi** — ikona osvježavanja ponovno čita najnovije dnevnike.

Retci s greškama i upozorenjima obojeni su tako da se problemi ističu.

## Zrcalo

Kartica **Zrcalo** prikazuje zaslon povezanog čvora. Bez veze piše **Nije povezano s uređajem.**, a kad čvor ne javlja zaslon, piše **Zrcaljenje zaslona treba noviji firmver**; tada D-pad i dalje šalje tipke.

- **Zrcalo isključeno / Zrcaljenje** — prekidač neprekidno prenosi zaslon, a **Osvježi** dohvaća jedan kadar. Na e-ink zaslonu radije koristite **Osvježi**, jer se zaslon sporo mijenja.
- **D-pad** — tipke sa strelicama, **OK** i **Natrag** pritiskaju gumbe čvora.
- **Tipkovnica** — oznaka **Tipkovnica** hvata tipke: strelice se kreću, Enter je OK, Esc je natrag, a upisani tekst stiže na čvor. Na čvoru bez dodirnog zaslona dodir zrcaljenog zaslona također ga uključuje ili isključuje. Na čvoru s dodirom dodir ili dodir i držanje slike šalje dodir, a povlačenje šalje jedan smjer.

Zrcaljenje se zaustavlja kad napustite karticu, a kontrole su isključene na upravljanom čvoru.

Zrcaljenje treba firmver noviji od 2.8.2 na čvoru koji radi s BaseUI. Čvorovi InkHUD ne mogu se zrcaliti, a čvorovi Meshtastic UI (MUI) samo na firmveru izgrađenom s MUI zrcaljenjem, koje nijedno izdanje ne uključuje, i samo na pločama koje mogu raditi i s BaseUI. Čvor MUI šalje sliku jednoj vezi u isto vrijeme, pa druga aplikacija ne dobiva sliku dok prva ne prestane.

## Izvoz

Dodirnite ikonu **preuzimanja** za spremanje trenutačnih dnevnika u datoteku. Aplikacija prvo prikazuje upozorenje o tome što datoteka sadrži — potvrdite ga, zatim odaberite gdje datoteka ide preko sistemskog birača datoteka. Datoteka dobiva naziv s vremenskom oznakom (na primjer `meshtastic_logcat_20260701_143312.txt`), pa se ponovljeni izvozi nikad ne prepisuju. Isto upozorenje štiti izvoz kartice **Paketi**. Nakon upozorenja aplikacija pita za format: tekst ili JSON (isti podaci, bez ključeva i lozinki, u strukturiranom obliku), za dnevnike paketa, dnevnike uređaja i logcat.

Velik zapisnik paketa sporo se sprema. Ako se izvoz **Paketi** zaustavi usred puta, datoteka završava porukom **Izvoz zaustavljen prerano: nedostaju stariji unosi**. Izvezite ponovno da biste dobili cijeli zapisnik.

Priložite tu datoteku uz prijavu (vidi gore kamo je poslati).

> 🔒 **Privatnost:** Izvozi automatski **uklanjaju** privatne ključeve, ključeve administratora, sesijske pristupne kodove i PSK-ove kanala, te potiskuju sirove bajtove paketa. Sve ostalo ostaje — datoteka može sadržavati tekst vaših poruka, precizne lokacije i podatke o čvorovima. Pročitajte je prije javnog dijeljenja, a ako ste u nedoumici, dijelite privatno.

## Računalo

Aplikacija za računalo nema sistemski logcat, pa kartica **Dnevnici aplikacije** umjesto toga prikazuje izlaz vlastitog dnevnika aplikacije. Pretraživanje, filtriranje i izvoz rade isto. Izdanja za objavu bilježe retke Info, Warn i Error; retci Verbose i Debug pojavljuju se samo u razvojnim verzijama.

## Srodne teme

- [Pomoć i dokumentacija u aplikaciji](help-and-docs) — čitanje ove dokumentacije izvan mreže unutar aplikacije
- [Veze](connections) — ako je problem u samom povezivanju s čvorom
