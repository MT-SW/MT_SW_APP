---
title: MQTT
parent: Korisnički priručnik
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT povezuje Vašu mrežu s internetom i omogućuje komunikaciju na dužim udaljenostima od dometa radija.

## Pregled

MQTT modul povezuje Vaš čvor s MQTT posrednikom (brokerom), što omogućuje:
- da poruke stignu do čvorova na drugim fizičkim mrežama preko interneta
- povezivanje s kućnom automatizacijom i sustavima za nadzor
- objavljivanje položaja čvorova na javnoj karti mreže
- prilagođene tokove podataka za bilježenje i upozoravanje

## Kako radi

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Pristupni čvor s pristupom internetu (Wi-Fi ili Ethernet) objavljuje poruke mreže na MQTT temu. Udaljeni pristupnici pretplaćeni na istu temu ubacuju te poruke u svoju lokalnu mrežu.

## Konfiguracija

### Uključivanje MQTT-a

1. Idite na **Postavke → Konfiguracija modula → MQTT**.
2. Uključite **MQTT omogućen**.
3. Konfigurirajte vezu s posrednikom:

| Postavka | Opis | Zadano |
|---------|-------------|---------|
| **Adresa** | Naziv računala posrednika za MQTT. Prazno znači javni posrednik | mqtt.meshtastic.org |
| **Korisničko ime** | Prijava kod posrednika | meshdev |
| **Lozinka** | Prijava kod posrednika | large4cats |
| **Šifriranje omogućeno** | Objavljeni paketi i dalje su šifrirani ključem kanala | Omogućeno |
| **JSON izlaz omogućen** | Prikazuje se samo za čvor s firmwareom starijim od 2.8, ili dok je postavka još uključena. Pogledajte [Formati poruka](#formati-poruka) | Onemogućeno |
| **TLS omogućen** | Sigurna veza s posrednikom | Onemogućeno |
| **Korijenska tema** | Osnovna tema za poruke. Slova u bilo kojem pismu su prihvatljiva. Prazno polje koristi zadanu vrijednost firmwarea | `msh`, koju čvor prepisuje u `msh/<REGION>` kad postavite regiju dok koristi javnog posrednika |
| **MQTT proxy klijent** | Prosljeđuj MQTT kroz povezanu aplikaciju | Onemogućeno |
| **Izvještavanje karte** | Prijavi položaj na javnu kartu | Onemogućeno |

Korijen koji bi čvor odbio pretvara polje u crveno i blokira **Spremi**: razmake ili upravljačke znakove, `+` ili `#`, završnu kosu crtu, dvije kose crte zaredom ili zadnji dio `2`. Polje prima najviše 31 bajt (æ, ø i å broje se kao dva) i ignorira unos nakon toga.

### Status veze i Testiraj vezu

Na vrhu zaslona MQTT postavki prikazan je status prosljeđivanja koje ova aplikacija vodi:
**Povezano**, **Povezivanje…**, **Ponovno povezivanje…**, **Nije povezano** ili **Neaktivno**. Piše
**Neaktivno** kad aplikacija ne prosljeđuje, što je uobičajen slučaj kad čvor do posrednika
dolazi preko vlastitog Wi-Fija ili Ethernet-a. Vlastita veza čvora s posrednikom ovdje se
ne prikazuje.

Kad posrednik prihvati vezu, ali odbije pretplatu, status navodi odbijene
teme i razlog posrednika: *Povezano, ali posrednik je odbio sve teme* kad nijedna nije odobrena,
ili *Povezano, ali posrednik je odbio* praćeno temama kad su neke odbijene. Uobičajeni
uzrok je popis pristupnih pravila posrednika.

**Testiraj vezu** provjerava posrednika prije nego spremite postavke na čvor i razlikuje načine kvara:
naziv računala se ne razrješava, TCP veza je odbijena, TLS ne uspijeva, pokušaj istekne ili posrednik
odbije Vaše podatke uz razlog.

Na računalu posrednik čiji certifikat dolazi od privatnog certifikacijskog tijela radi kad operacijski
sustav vjeruje tom tijelu. Nakon dodavanja tijela ponovno pokrenite aplikaciju.

U web aplikaciji preglednik se s posrednikom povezuje samo preko WebSocketa. Uz goli adresu posrednika,
uključujući zadani `mqtt.meshtastic.org`, **Testiraj vezu** i **Pronađi teme u blizini** staju uz poruku
„Preglednik se s MQTT-om povezuje samo preko WebSocketa. Postavite adresu posrednika na njegov wss:// URL.”, a tako
je i sa statusom kad **MQTT proxy klijent** ima aplikaciju kao posrednika; bez toga status ostaje
**Neaktivno**. Ovo se odnosi samo na ono na što se sama aplikacija povezuje; čvor koji do posrednika
dolazi preko vlastitog Wi-Fija nije pogođen.

### Pronađi teme u blizini

Regionalna tema (`msh/US`) nosi svaki pristupnik u regiji. **Pronađi teme u blizini**, pod poljem
korijenske teme, osluškuje posrednika jednu minutu i navodi uže korijene koji se koriste oko Vas, s
brojem čvorova čutih na svakom.

- **U blizini** navodi regiju, zatim državu kad je posrednik pokazuje u uporabi (`msh/EU_868/DE`),
  zatim Vašu saveznu državu ili pokrajinu i grad, nazvane prema položaju čvora ili, ako ga nema, prema
  lokaciji telefona ili računala koje koristite. Nazivi mjesta dolaze iz geokodera tog uređaja tamo gdje ga ima
  (Android), koji ih može tražiti na internetu; sam položaj nikad ne stiže do posrednika. Zajedničke korijene čiji nazivi ne govore gdje su (`msh/US/DMV`)
  slijede kad služe Vašem području, iz popisa koji aplikacija osvježava iz Meshtastic API-ja.
- **Aktivne teme** navodi svaki drugi čuti korijen. Korijeni unutar Vaše savezne države ili grada dolaze prvi,
  zatim korijeni u susjednim državama, pa ostali.
- **Prilagođena tema** prihvaća svaki korijen koji čvor prihvaća: do 31 bajt (slova poput æ, ø i å uzimaju
  dva), bez završne kose crte, bez `+` ili `#`. Prijedlozi zadržavaju slova iz Vašeg mjesta, pa se
  korijen poput `msh/EU_868/NO/Østlandet` nudi i sprema kako je napisan.

Pronalazač samo se pretplaćuje i ništa ne objavljuje. Odabir teme popunjava polje korijenske teme,
a ništa ne stiže do čvora dok ne spremite. Treba postavljenu LoRa regiju. Bez lokacije, ili na
računalu, i dalje navodi regiju i svaki korijen koji čuje.

### MQTT proxy u ovoj aplikaciji

Ako Vaš čvor nema vlastiti pristup internetu, može koristiti aplikaciju kao svoj MQTT pristupnik. Uključite **MQTT omogućen** i **MQTT proxy klijent** u konfiguraciji modula. Aplikacija tada prosljeđuje MQTT promet između čvora i posrednika preko internetske veze Vašeg telefona ili računala.

Prekidač **MQTT proxy u ovoj aplikaciji** na vrhu zaslona MQTT postavki pokazuje radi li ovo prosljeđivanje i omogućuje Vam da ga odmah isključite (ili ponovno pokrenete), bez uređivanja i ponovnog spremanja MQTT konfiguracije čvora. Korijenska tema koja sadrži `+` ili `#` zaustavlja prosljeđivanje s porukom **MQTT zaustavljen: korijenska tema sadrži + ili #. Uklonite ga u MQTT postavkama.** Uklonite znak, spremite MQTT postavke i ponovno uključite prosljeđivanje kad se čvor ponovno poveže.

Na Androidu aplikacija drži telefon budnim dok je relej povezan s brokerom, pa poruke i dalje prosljeđuju s isključenim zaslonom. Ovo troši više baterije. Isključite prekidač kad vam relej nije potreban.

### Zadani javni posrednik

Zajednica održava javnog posrednika na `mqtt.meshtastic.org`. Namijenjen je općoj upotrebi i testiranju.

Kad ova aplikacija prosljeđuje MQTT za čvor, veze s tim posrednikom uvijek koriste TLS na priključku 8883, čak i kad je **TLS omogućen** isključen. Tu nadogradnju provodi sama aplikacija, a prekidač to kaže. Čvor koji do posrednika dolazi preko vlastitog Wi-Fija ili Ethernet-a ništa ne prisiljava: koristi **TLS omogućen** kako je spremljen, pa ga uključite sami, inače se čvor spaja bez šifriranja na priključku 1883. Za svakog drugog posrednika prekidač odlučuje u oba slučaja. Priključak napisan u adresi, kao u `broker.example.com:8884`, ostaje; bez njega TLS koristi priključak 8883, a obične veze 1883.

> 🔒 **Privatnost:** Poruke na javnom posredniku može čitati svatko tko je pretplaćen. Za privatnu komunikaciju uvijek koristite šifriranje kanala.

### Privatni posrednik

Za bolju privatnost i nadzor možete pokrenuti vlastitog MQTT posrednika:
- Mosquitto (lagan, otvorenog koda)
- HiveMQ
- EMQX

Konfigurirajte čvor da pokazuje na Vašeg privatnog posrednika s odgovarajućom prijavom.

## Izvještavanje karte

Kad je **Izvještavanje karte** uključeno, Vaš čvor povremeno objavljuje izvještaj o karti posredniku. Izvještaj se šalje bez šifriranja, bez obzira na ključeve Vaših kanala, i sadrži ID čvora, dugi i kratki naziv, približnu lokaciju, model hardvera, ulogu, verziju firmwarea, LoRa regiju, modemski preset i naziv primarnog kanala.

Uključivanje otvara karticu za suglasnost. Uključite **Slažem se.** i odaberite **Interval objave na karti** od jednog sata ili više — zaslon se neće spremiti dok to ne učinite. Klizač bez vlastite oznake postavlja preciznost položaja od 12 do 15, a aplikacija prikazuje dobivenu točnost kao udaljenost ±, pa možete objaviti približnu lokaciju umjesto točne.

Izvještaji se pojavljuju na [meshmap.net](https://meshmap.net) i sličnim kartama zajednice.

> 🔒 **Privatnost:** Izvještaj o karti može čitati svatko tko je pretplaćen na posrednika. Ostavite **Izvještavanje karte** isključeno ako ne želite da se Vaša približna lokacija objavljuje.

## Uzlazna i silazna veza

| Smjer | Opis |
|-----------|-------------|
| **Uzlazna** | Poruke iz mreže → MQTT posrednik |
| **Silazna** | Poruke iz MQTT posrednika → mreža |

Uzlazna i silazna veza su postavke po kanalu, a ne postavke MQTT modula. Otvorite **Postavke → Kanali**, dodirnite kanal i koristite **MQTT uzlazna veza omogućena** i **MQTT silazna veza omogućena**. Svaki kanal koji želite premostiti prema van mora imati uključenu uzlaznu vezu, a svaki kanal u koji želite ubacivati MQTT promet mora imati uključenu silaznu vezu.

## Formati poruka

Pristupnici objavljuju pakete kao binarne protobuf poruke mreže na temi `/2/e/`, što koristi premošćivanje mreže među čvorovima.

Firmware 2.7 i stariji mogu također objavljivati poruke čitljive čovjeku kao JSON na temi `/2/json/` za korisnike izvan mreže, kao što su nadzorne ploče i kućna automatizacija, kad je `json_enabled` uključen. Firmware 2.8 uklonio je podršku za JSON i ignorira to polje. Aplikacija prikazuje **JSON izlaz omogućen** samo za čvor sa starijim firmwareom, ili dok je postavka još uključena, a dok je uključena, MQTT proxy aplikacije također se pretplaćuje na temu `/2/json/` i dekodira te podatke.

## Šifriranje i privatnost

Razumijevanje slojevitog modela šifriranja:

1. **Šifriranje kanala** događa se u mreži *prije* MQTT-a. Ako Vaš kanal ima PSK, MQTT podatkovni dio je već šifriran — posrednik i svi pretplatnici vide samo šifrirani tekst.
2. **Šifriranje omogućeno** (postavka modula) određuje koju kopiju paketa pristupnik objavljuje — to nije dodatni sloj. Ostavite ga uključenim i posrednik prima paket još šifriran ključem Vašeg kanala. Isključite ga i pristupnik objavljuje dešifrirani paket, pa svatko pretplaćen na temu čita Vaše poruke bez šifriranja. Isključujte ga samo kad posjedujete posrednika i želite obične podatke za nadzornu ploču.
3. **TLS** šifrira TCP vezu s samim posrednikom, sprječavajući prisluškivanje na razini mreže.

> 🔒 **Sigurnost:** Zadani javni kanal ima poznat ključ. Poruke na zadanom kanalu poslane preko MQTT-a su zapravo **nešifrirane** — svatko ih može dekodirati. Za privatnu komunikaciju uvijek koristite prilagođeni PSK.

## Najbolje prakse

- Koristite šifriranje na razini kanala (PSK) na kanalima koji se premošćuju na MQTT
- Ne uključujte MQTT na čvoru bez vlastitog pristupa internetu, osim ako je **MQTT proxy klijent** uključen (čvor stavlja u red poruke koje ne može poslati i troši memoriju)
- Za osjetljive primjene koristite privatnog posrednika
- Pazite na vrijeme u zraku kad silazno šaljete poruke s zauzetih MQTT tema — svaka silazna poruka troši vrijeme u zraku Vaše lokalne mreže
- Razmislite o uključivanju samo uzlazne veze ako želite samo nadzirati mrežu na daljinu bez vraćanja poruka u nju

## Rješavanje problema

### MQTT se ne povezuje

- **Provjerite Wi-Fi** — pristupni čvor mora imati aktivnu internetsku vezu (Wi-Fi ili Ethernet). MQTT ne radi preko same LoRa veze.
- **Provjerite prijavu** — s netočnom prijavom većina posrednika tiho ne uspijeva — provjerite razmake na kraju.
- **Vatrozid** — priključak 1883 (MQTT) ili 8883 (MQTT preko TLS-a) mora biti dostupan. Neke mreže dopuštaju samo web promet (priključci 80 i 443).
- **Razrješavanje naziva** — ako koristite prilagođeni naziv posrednika, provjerite može li ga čvor razriješiti. Pokušajte izravno s IP adresom posrednika.

### Poruke se ne premošćuju

- **Provjerite postavke uzlazne i silazne veze** — ako je uključena samo uzlazna veza, poruke idu iz mreže na MQTT, ali ne i natrag. Uključite silaznu vezu na primajućem pristupniku.
- **Neusklađenost kanala** — oba pristupnika moraju dijeliti isti kanal s istim PSK-om. Neusklađenost znači da su poruke šifrirane različitim ključevima i vide se kao smeće.
- **Neusklađenost teme** — oba pristupnika moraju koristiti potpuno istu korijensku temu. Na javnom posredniku postavljanje regije prepisuje zadanu korijensku temu u `msh/<REGION>` (npr. `msh/US`), pa se pristupnici u različitim regijama ne susreću dok oboma ne dodate istu eksplicitnu korijensku temu. Firmware 2.8.0 i stariji također prepisuju korijen koji počinje s `msh` na privatnom posredniku.
- **Ignoriraj MQTT je uključeno** — u regiji s ograničenjem ciklusa rada čvor uključuje **Ignoriraj MQTT** (LoRa konfiguracija, **Napredno**) kad postavite regiju, i tada odbacuje svaki paket koji je stigao preko MQTT-a. Isključite ga na primajućim čvorovima, ne samo na pristupniku.
- **U redu za MQTT je isključeno** — na javnom posredniku pristupnik uzlazno šalje pakete drugih čvorova samo kad čvor pošiljatelj ima uključeno **U redu za MQTT** (LoRa konfiguracija, **Napredno**). Vlastiti promet se premošćuje u oba slučaja; promet Vaših susjeda ne dok se oni ne odluče za to.

## Povezane teme

- [Postavke — Moduli i administracija](settings-module-admin) — referenca konfiguracije MQTT modula
- [Poruke i kanali](messages-and-channels) — šifriranje kanala i postavljanje PSK-a
- [Vodič za integraciju MQTT-a](https://meshtastic.org/docs/software/integrations/mqtt) — detaljna MQTT dokumentacija na meshtastic.org
