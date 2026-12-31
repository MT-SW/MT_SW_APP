---
title: Integracija TAK
parent: Uporabniški priročnik
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integracija TAK

MT_SW se povezuje z ekosistemom Team Awareness Kit (TAK) in omogoča sodelovanje med vozlišči mesh ter aplikacijami TAK, kot sta ATAK in WinTAK.

## Pregled

Modul TAK omogoča vozliščem mesh, da:
- Delijo podatke o položaju v formatu CoT (Cursor on Target), združljivem s TAK
- Se prikažejo kot člani ekipe na zemljevidih TAK
- Sprejemajo sporočila TAK PLI (Position Location Information)

## Nastavitev

### Zahteve

- Nameščen ATAK (Android Team Awareness Kit), iTAK ali WinTAK
- **Vloga naprave** vašega vozlišča (Konfiguracija naprave) nastavljena na **TAK** ali **TAK Tracker** — prav to omogoča, da se modul TAK sploh prikaže v Konfiguraciji modulov
- Programska oprema vozlišča 2.8.0 ali novejša. Starejša programska oprema sprejme zapis konfiguracije TAK, vendar je nikoli ne shrani, zato aplikacija pod to različico skrije vnos modula TAK, tudi kadar je vloga pravilno nastavljena. Glejte [Posodobitve programske opreme](firmware)

> ⚠️ **Opozorilo:** Star vtičnik **ATAK** ni več del te poti in ne more delovati. Povezoval se je prek medprocesnega vmesnika AIDL,
> ki je bil odstranjen v aplikaciji 2.8.0; storitev mesh zdaj teče samo znotraj procesa. Ne nameščajte ga. Povezovanje poteka
> prek lastnega lokalnega strežnika TAK aplikacije in pretvornika Mesh v CoT, opisanih v naslednjih razdelkih,
> s standardnim ATAK na istem telefonu ali WinTAK na istem računalniku.

### Konfiguracija

Pojdite na **Nastavitve → Konfiguracija modulov → TAK (ATAK)**. Nastavitve modula so vaša identiteta TAK — tukaj ni ločenega stikala za vklop, ker nastavitev **Vloga naprave** v Konfiguraciji naprave to, da se TAK vklopi. Vaše vozlišče oddaja to identiteto, ki se prikaže na zemljevidih TAK.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Vloga | Vaša operativna vloga v ekipi: član ekipe, vodja ekipe, PS (HQ), ostrostrelec, zdravnik, napredni opazovalec, RTO ali K9 | Privzeto (član ekipe) |
| Ekipa | Barva vaše ekipe na zemljevidu TAK, ena od 14 standardnih barv ekip TAK, npr. Modra, Rdeča, Cijan ali Zelena | Privzeto (Cijan) |

Vaš klicni znak TAK ni ločena nastavitev. Programska oprema uporabi dolgo ime vašega vozlišča.

Barve ekip so standardne barve ekip TAK, zato dodelitve ekip uskladite s svojo ekipo TAK.

### Lokalni strežnik TAK

Aplikacija lahko zažene tudi **lokalni strežnik TAK**, tako da se ATAK na **istem telefonu**, WinTAK na istem računalniku, na katerem teče namizna aplikacija, ali ATAK/iTAK na istem iPhonu ali iPadu lahko povežejo neposredno brez oddaljenega strežnika TAK. Strežnik se veže samo na localhost (`127.0.0.1:8089`) in uporablja TLS z medsebojno overitvijo potrdil (mTLS), zato drugi napravi v omrežju ne moreta doseči.

Odprite **Nastavitve → Napredno → Strežnik TAK**. To so nastavitve aplikacije, shranjene na tem telefonu, zato so poleg **Posodobitve programske opreme** in **Odpravljanja napak**, ne pa pod nastavitvami modula TAK — in zato ne potrebujejo vloge TAK ali programske opreme 2.8.0. Na Androidu 17 in novejšem vklop strežnika zahteva dovoljenje za lokalno omrežje, ki ga potrebuje za odpiranje vtiča, in najprej pojasni, zakaj, če ste ga enkrat zavrnili. Če Android ne bo več vprašal, aplikacija strežnik znova izklopi in ponudi odpiranje nastavitev aplikacije:

![Nastavitve lokalnega strežnika TAK s stikalom za vklop in možnostjo izvoza](../../assets/screenshots/tak_server_enabled.png)

- **Vklopi lokalni strežnik TAK** — zažene strežnik mTLS, ki posluša samo na loopbacku, na vratih **8089** za povezave ATAK iz iste naprave. **Pretvornik Mesh v CoT**, **Kanal mesh za TAK**, **Izvozi** in **Ponovno ustvari potrdila** se prikažejo samo, dokler je vklopljen.
- **Stanje** — pod stikalom: *Izklopljeno*, *Zaganjam strežnik TAK*, *Posluša na 127.0.0.1:8089 — čakam na ATAK*, število lokalnih povezav odjemalcev, *Strežnik TAK ne teče* ali *Strežnika TAK ni mogoče zagnati. Izklopite in vklopite za ponovni poskus.* Če odjemalca zavrne, ker njegovo potrdilo ne pripada tej namestitvi, se pod stanjem prikaže opozorilo; izvozite paket s podatki znova in ga uvozite v ATAK.
- **Pretvornik Mesh v CoT** — privzeto izklopljen. Ko strežnik teče, ta ustvari stik CoT za vsako vozlišče v vaši bazi vozlišč, tako da se običajna vozlišča mesh prikažejo na zemljevidu ATAK kot stiki. **To je zamenjalo vidnost vozlišč starega vtičnika** — brez tega se prikažejo samo vozlišča z vlogo TAK. Kadar povezano vozlišče poganja programsko opremo, starejšo od 2.8.0, in je stikalo vklopljeno, se pod njim prikaže obvestilo, da do ATAK mostijo samo lokacija in klepetalna sporočila.
- **Kanal mesh za TAK** — izbere, na katerem kanalu mesh se pošilja odhodni promet TAK (privzeto: primarni kanal, indeks 0). Dohodni promet TAK je sprejet z vseh kanalov. Ujema se z ustrezno nastavitvijo na iOS-u in v starem vtičniku ATAK.
- **Izvozi paket podatkov TAK** — ustvari datoteko `.zip` s paketom podatkov, ki jo ATAK lahko uvozi za povezavo s tem strežnikom. Ikona za deljenje v zgornji vrstici naredi isto. Potrdila v paketu so edinstvena za to namestitev.
- **Ponovno ustvari potrdila** — po potrditvi izda novo identiteto strežnika in odjemalca. Vsi prej izvoženi paketi prenehajo delovati, zato jih izvozite znova in ponovno uvozite v ATAK.
## Vloge TAK

Vozlišča, nastavljena z vlogami, povezanimi s TAK, se obnašajo drugače kot standardni odjemalci:

| Vloga | Opis |
|-------|------|
| **TAK** | Za vozlišče, združeno z napravo ATAK. Izklopi mnoga rutinska oddajanja v korist toka paketov CoT. |
| **TAK Tracker** | Samodejno oddaja TAK PLI v intervalu, nastavljenem v nastavitvah položaja, in izklopi mnoga rutinska oddajanja. Primerno za nenadzorovane položajne oddajnike, kot so vozila in oprema. |

> 💡 **Nasvet:** Uporabite **TAK Tracker** za naprave, ki morajo samo poročati položaj (npr. vozlišče, nameščeno v vozilu). Uporabite **TAK** za naprave, kjer uporabniki aktivno sodelujejo v operacijah TAK.

### Format CoT (Cursor on Target)

Sporočila TAK uporabljajo format XML Cursor on Target — vojaški standard za deljenje podatkov o situacijski zavesti. MT_SW pretvori svoja interna sporočila protobuf v format CoT, ko se mosti do sistemov TAK, zato ročna pretvorba formata ni potrebna.

## Format zapisa (V1 / V2)

MT_SW podpira dva formata zapisa TAK, ki se samodejno izbereta glede na programsko opremo povezanega vozlišča — ročna nastavitev ni potrebna:

| Format | Združljivost | Zmožnosti |
|--------|--------------|-----------|
| V1 (zastareli) | Programska oprema 2.7.x in starejša | Goli zapis protobuf na vratih 72. Podpira samo deljenje položaja (PLI) in klepet (GeoChat) — oblike, oznake, poti in drugi tipizirani dogodki CoT se izpustijo |
| V2 (trenutni) | Programska oprema 2.8.0+ | Kompakten zapis, stisnjen z zstd, na vratih 78. Dodaja oblike, oznake, poti, letala, dogodke casevac, emergency in task CoT poleg vsega, kar podpira V1 |

Vozlišče še vedno posreduje zastarele pakete V1 s starejših vozlišč, tudi ko samo teče V2, zato mesh z mešano programsko opremo še naprej deluje.

## Uporaba z ATAK

Ko je nastavljeno:
- se vozlišča mesh prikažejo kot oznake na zemljevidu ATAK z oznakami klicnih znakov
- sporočila klepeta se lahko mostijo med omrežjema mesh in TAK
- posodobitve položaja tečejo dvosmerno med MT_SW in TAK
- vozlišča TAK Tracker samodejno oddajajo PLI — njihovi položaji se prikažejo na zemljevidih ATAK brez kakršne koli nastavitve na strani ATAK
- v sistemu Android se poti, prejete iz mesha, shranijo tudi kot paket podatkov (`.zip`) v **Prenosih**; uvozite ga v ATAK, da dodate pot. Pot, ki jo je pošiljatelj moral skrajšati, se shrani z »(incomplete)« v imenu, pot s točko zunaj veljavnih koordinat ali z več kot 64 točkami pa se ne shrani. Posodobitev iste poti prepiše njeno datoteko, namesto da bi dodala kopijo. Po ponovni namestitvi aplikacije prva posodobitev poti shrani eno preimenovano kopijo, kasnejše posodobitve pa jo prepišejo. V sistemu Android 9 in starejšem datoteka namesto tega konča v mapi aplikacije pod `Android/data`. Namizna aplikacija datotek poti ne shranjuje

> ℹ️ **Opomba:** Integracija TAK zahteva posebne vloge vozlišč. Standardna vozlišča odjemalcev ne sodelujejo samodejno v operacijah TAK — čeprav se z vklopljenim **Pretvornikom Mesh v CoT** še vedno prikazujejo na zemljevidu ATAK kot stiki.

## Odpravljanje težav

| Težava | Vzrok | Rešitev |
|--------|-------|---------|
| Vozlišče se ne prikaže na zemljevidu ATAK | Napačna nastavitev **Vloge naprave** ali izklopljen **Pretvornik Mesh v CoT** | Nastavite **Vlogo naprave** vozlišča na TAK ali TAK Tracker. Da se navadna vozlišča (brez vloge TAK) prikažejo, v **Nastavitve → Napredno → Strežnik TAK** vklopite tudi **Pretvornik Mesh v CoT** |
| Posodobitve položaja so zastarele | Izgubljena GPS določitev ali predolg interval | Preverite stanje GPS; skrajšajte interval oddajanja položaja v Konfiguraciji položaja |
| ATAK prikaže »disconnected« (prekinjeno) | Lokalni strežnik TAK je izklopljen ali pa je ATAK usmerjen drugam | Preverite, ali je **Vklopi lokalni strežnik TAK** vklopljen in da se ATAK povezuje na `127.0.0.1:8089` — če niste prepričani, ponovno uvozite izvoženi paket podatkov |
| Oblike, oznake ali poti se ne mostijo | Oddajno vozlišče je na zastareli V1 (programska oprema 2.7.x ali starejša) | Posodobite programsko opremo oddajnega vozlišča na 2.8.0+ za format zapisa V2 |
| Podatki CoT ne tečejo | Neusklajen kanal | Vsa vozlišča TAK morajo biti na istem kanalu z enakim šifriranjem |

## Varnostni vidiki

> 🔒 **Zasebnost:** Podatki TAK delijo vaš položaj in klicni znak.
> Modul TAK upošteva isto šifriranje kanala kot druga sporočila mesh —
> v občutljivih okoljih uporabite kanal z neprivzetim ključem.

## Sorodne teme

- [Nastavitve — moduli in skrbništvo](settings-module-admin) — konfiguracija modula TAK
- [Vozlišča](nodes) — vloge TAK in TAK Tracker na seznamu vozlišč
- [Zemljevid in točke poti](map-and-waypoints) — položaji vozlišč na zemljevidu
