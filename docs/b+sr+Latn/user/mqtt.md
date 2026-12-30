---
title: MQTT
parent: Uputstvo za korisnika
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT povezuje vašu mrežu sa internetom, omogućavajući komunikaciju na većim rastojanjima od radio dometa.

## Pregled

MQTT modul povezuje vaš čvor sa MQTT brokerom, što omogućava:
- Da poruke stižu do čvorova na različitim fizičkim mrežama preko interneta
- Povezivanje sa sistemima kućne automatizacije i praćenja
- Slanje položaja čvorova na javnu mapu mreže
- Prilagođene tokove podataka za beleženje i upozorenja

## Kako radi

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Prolazni čvor sa pristupom internetu (Wi-Fi ili Ethernet) objavljuje poruke mreže na MQTT temu. Udaljeni prolazi pretplaćeni na istu temu ubacuju te poruke u svoju lokalnu mrežu.

## Podešavanje

### Uključivanje MQTT-a

1. Idite na **Podešavanja → Konfiguracija modula → MQTT**.
2. Uključite **MQTT uključen**.
3. Podesite vezu sa brokerom:

| Podešavanje | Opis | Podrazumevano |
|---------|-------------|---------|
| **Adresa** | Ime hosta MQTT brokera. Prazno znači javni broker | mqtt.meshtastic.org |
| **Korisničko ime** | Prijava na broker | meshdev |
| **Lozinka** | Prijava na broker | large4cats |
| **Šifrovanje uključeno** | Objavljeni paketi i dalje su šifrovani ključem kanala | Uključeno |
| **JSON izlaz uključen** | Prikazuje se samo za čvor sa firmverom starijim od 2.8, ili dok je podešavanje još uključeno. Vidite [Formati poruka](#formati-poruka) | Isključeno |
| **TLS uključen** | Bezbedna veza sa brokerom | Isključeno |
| **Osnovna tema** | Osnovna tema poruka. Prihvataju se slova bilo kog pisma. Prazno polje koristi podrazumevanu vrednost firmvera | `msh`, koju čvor prebacuje u `msh/<REGION>` kad postavite region dok koristi javni broker |
| **MQTT proki klijenta** | Prosleđuje MQTT kroz povezanu aplikaciju | Isključeno |
| **Izveštavanje na mapu** | Šalje položaj na javnu mapu | Isključeno |

Koren koji bi čvor odbio pretvara polje u crveno i blokira **Sačuvaj**: razmake ili kontrolne znakove, `+` ili `#`, kosu crtu na kraju, dve kose crte jednu za drugom, ili poslednji segment `2`. Polje prihvata najviše 31 bajt (æ, ø i å broje se kao dva) i zanemaruje kucanje preko toga.

### Status veze i provera veze

Vrh ekrana MQTT podešavanja prikazuje status posrednika koji ova aplikacija pokreće:
**Povezano**, **Povezivanje…**, **Ponovno povezivanje…**, **Veza prekinuta** ili **Neaktivno**. Piše
**Neaktivno** kad god aplikacija ne prosleđuje, što uključuje uobičajen slučaj kada čvor
dolazi do brokera preko sopstvenog Wi-Fi-ja ili Ethernet-a. Sopstvena veza čvora sa brokerom
ovde se ne prikazuje.

Kada broker prihvati vezu, ali odbije pretplatu, status navodi odbijene
teme i razlog brokera: *Povezano, ali broker je odbio sve teme* kada ništa nije odobreno, ili
*Povezano, ali broker je odbio* pa teme kada su samo neke. Najčešći uzrok je
lista kontrole pristupa brokera.

**Proveri vezu** proverava broker pre nego što sačuvate podešavanja na čvor, i razlikuje načine na koje može da ne uspe: ime hosta se ne prevodi, TCP veza je odbijena,
TLS ne uspeva, pokušaj ističe zbog vremena ili broker odbija vaše podatke uz razlog.

Na računaru, broker čiji sertifikat dolazi od privatnog sertifikacionog tela radi kad operativni sistem tom telu veruje. Ponovo pokrenite aplikaciju posle dodavanja tela.

U veb aplikaciji pregledač se sa brokerom povezuje samo preko WebSocket-a. Sa golom adresom brokera,
uključujući podrazumevani `mqtt.meshtastic.org`, **Proveri vezu** i **Nađi teme u blizini** staju sa
porukom „Pregledač se sa MQTT-om povezuje samo preko WebSocket-a. Postavite adresu brokera na njegov wss:// URL.”, a
tako i status kad **MQTT proki klijenta** ima aplikaciju kao posrednika; bez toga status ostaje
**Neaktivno**. Ovo važi samo za ono sa čime se sama aplikacija povezuje; čvor koji dolazi do brokera
preko sopstvenog Wi-Fi-ja nije pogođen.

### Nađi teme u blizini

Regionalna tema (`msh/US`) nosi svaki prolaz u regionu. **Nađi teme u blizini**, ispod polja osnovne
teme, sluša broker jedan minut i ispisuje uži koren koji se koristi oko vas, sa brojem čvorova
čutih na svakom.

- **U blizini** ispisuje region, pa državu ako je broker pokazuje u upotrebi (`msh/EU_868/DE`),
  zatim vašu oblast ili pokrajinu i grad, nazvane po položaju čvora ili, ako ga nema, po položaju
  telefona ili računara koji koristite. Nazive mesta daje geokoder tog uređaja gde ga ima (Android), koji ih može tražiti na internetu; sam položaj nikad ne stiže do brokera. Zajedničke osnovne teme čiji nazivi ne govore gde su (`msh/US/DMV`)
  slede kad pokrivaju vaše područje, iz direktorijuma koji aplikacija osvežava sa Meshtastic API-ja.
- **Aktivne teme** ispisuje svaki drugi čuo koren. Prvi su koreni u vašoj oblasti ili gradu, zatim
  koreni u susednim državama, pa ostali.
- **Prilagođena tema** prihvata bilo koji koren koji čvor prihvata: do 31 bajt (slova poput æ, ø i å
  broje se kao dva), bez kose crte na kraju, bez `+` ili `#`. Predlozi zadržavaju slova vašeg mesta, pa
  se koren poput `msh/EU_868/NO/Østlandet` nudi i čuva onako kako je napisan.

Tražilac samo se pretplaćuje i ništa ne objavljuje. Izbor teme popunjava polje osnovne teme, a ništa ne stiže do čvora dok ne sačuvate. Potrebno je da region LoRa-e bude postavljen. Bez položaja, ili na računaru, i dalje ispisuje region i svaki koren koji čuje.

### MQTT proki u ovoj aplikaciji

Ako vaš čvor nema sopstveni pristup internetu, može koristiti aplikaciju kao svoj MQTT prolaz. Uključite **MQTT uključen** i **MQTT proki klijenta** u konfiguraciji modula. Aplikacija tada prosleđuje MQTT saobraćaj između čvora i brokera preko internet veze vašeg telefona ili računara.

Prekidač **MQTT proki u ovoj aplikaciji** na vrhu MQTT ekrana pokazuje da li ovaj posrednik radi i omogućava vam da ga odmah isključite (ili ponovo pokrenete), bez uređivanja i ponovnog čuvanja MQTT konfiguracije čvora. Osnovna tema koja sadrži `+` ili `#` zaustavlja posrednika uz poruku **MQTT zaustavljen: osnovna tema sadrži + ili #. Uklonite je u MQTT podešavanjima.** Uklonite znak, sačuvajte MQTT podešavanja i uključite posrednika ponovo kad se čvor ponovo poveže.

Na Android-u aplikacija drži telefon budnim dok je relej povezan sa brokerom, pa poruke i dalje prolaze sa ugašenim ekranom. Ovo troši više baterije. Isključite prekidač kad vam relej ne treba.

### Podrazumevani javni broker

Zajednica održava javni broker na `mqtt.meshtastic.org`. On je namenjen opštoj upotrebi i isprobavanju.

Kad ova aplikacija prosleđuje MQTT za čvor, veze sa tim brokerom uvek koriste TLS na portu 8883, čak i ako je **TLS uključen** isključen. To podizanje je sopstveno za aplikaciju, a prekidač to i kaže. Čvor koji do brokera dolazi preko svog Wi-Fi-ja ili Ethernet-a ništa ne primorava: koristi **TLS uključen** kako je sačuvano, pa ga sami uključite ili se čvor povezuje bez zaštite na portu 1883. Za svaki drugi broker prekidač odlučuje u oba slučaja. Port napisan u adresi, kao u `broker.example.com:8884`, zadržava se; bez njega TLS koristi port 8883, a obične veze 1883.

> 🔒 **Privatnost:** Poruke na javnom brokeru može da čita svako ko je pretplaćen. Uvek koristite šifrovanje kanala za privatnu komunikaciju.

### Privatni broker

Za bolju privatnost i kontrolu možete pokrenuti sopstveni MQTT broker:
- Mosquitto (lagan, otvorenog koda)
- HiveMQ
- EMQX

Podesite svoj čvor da upućuje na privatni broker sa odgovarajućim podacima za prijavu.

## Izveštavanje na mapu

Kada je **Izveštavanje na mapu** uključeno, vaš čvor periodično objavljuje izveštaj za mapu na broker. Izveštaj se šalje nešifrovan, koji god ključevi da se koriste na vašim kanalima, i sadrži ID čvora, dugo i kratko ime, približan položaj, model hardvera, ulogu, verziju firmvera, LoRa region, predset modema i naziv osnovnog kanala.

Uključivanje otvara karticu za pristanak. Uključite **Slažem se.** i izaberite **Interval objavljivanja na mapu** od jednog sata ili više — ekran neće sačuvati dok to ne uradite. Klizač, bez sopstvene oznake, postavlja preciznost položaja od 12 do 15, a aplikacija prikazuje dobijenu tačnost kao rastojanje ±, pa možete objaviti približan položaj umesto tačnog.

Izveštaji se pojavljuju na [meshmap.net](https://meshmap.net) i sličnim mapama zajednice.

> 🔒 **Privatnost:** Izveštaj za mapu može da čita svako ko je pretplaćen na broker. Ostavite **Izveštavanje na mapu** isključeno ako ne želite da se vaš približan položaj objavljuje.

## Uzlazna veza i silazna veza

| Smer | Opis |
|-----------|-------------|
| **Uzlazna veza** | Poruke iz mreže → MQTT broker |
| **Silazna veza** | Poruke iz MQTT brokera → mreža |

Uzlazna i silazna veza su podešavanja po kanalu, a ne podešavanja MQTT modula. Otvorite **Podešavanja → Kanali**, dodirnite kanal i koristite **MQTT uzlazna veza uključena** i **MQTT silazna veza uključena**. Svaki kanal koji želite da prosleđujete van mreže mora imati uključenu uzlaznu vezu, a svaki kanal u koji želite da ubacujete MQTT saobraćaj mora imati uključenu silaznu vezu.

## Formati poruka

Prolazi objavljuju pakete kao binarne protobuf poruke mreže na temi `/2/e/`, što koristi premošćavanje mreže između čvorova.

Firmver 2.7 i stariji mogu takođe objavljivati čitljiv JSON na temi `/2/json/` za korisnike van mreže, kao što su kontrolne table i kućna automatizacija, kad je `json_enabled` uključeno. Firmver 2.8 je uklonio podršku za JSON i zanemaruje to polje. Aplikacija prikazuje **JSON izlaz uključen** samo za čvor sa starijim firmverom, ili dok je podešavanje još uključeno, a dok je uključeno, MQTT prolaz aplikacije se takođe pretplaćuje na temu `/2/json/` i dekodira te podatke.

## Šifrovanje i privatnost

Razumevanje slojevitog modela šifrovanja:

1. **Šifrovanje kanala** se dešava u mreži *pre* MQTT-a. Ako vaš kanal ima PSK, MQTT podatak je već šifrovan — broker i svaki pretplatnik vide samo šifrat.
2. **Šifrovanje uključeno** (podešavanje modula) odlučuje koju kopiju paketa prolaz objavljuje — to nije dodatni sloj. Ostavite ga uključenim i broker dobija paket još šifrovan ključem vašeg kanala. Isključite ga i prolaz objavljuje dešifrovani paket, pa svako ko je pretplaćen na temu čita vaše poruke bez zaštite. Isključite ga samo kad sami posedujete broker i želite obične podatke za kontrolnu tablu.
3. **TLS** šifruje TCP vezu sa samim brokerom, sprečavajući prisluškivanje na mrežnom nivou.

> 🔒 **Bezbednost:** Podrazumevani javni kanal ima poznat ključ. Poruke na podrazumevanom kanalu poslate preko MQTT-a su u suštini **nešifrovane** — svako ih može dekodirati. Za privatnu komunikaciju uvek koristite sopstveni PSK.

## Dobre prakse

- Koristite šifrovanje na nivou kanala (PSK) na kanalima koji se premošćavaju na MQTT
- Ne uključujte MQTT na čvoru bez sopstvenog pristupa internetu, osim ako je **MQTT proki klijenta** uključen (čvor stavlja u red poruke koje ne može da pošalje i troši memoriju)
- Za osetljiva postrojenja koristite privatni broker
- Vodite računa o vremenu prenosa kad silazno šaljete poruke sa zauzetih MQTT tema — svaki silazno poslat poruku troši vreme prenosa u vašoj lokalnoj mreži
- Razmislite o uključivanju samo uzlazne veze ako želite samo da nadgledate mrežu na daljinu, bez ubacivanja poruka nazad

## Rešavanje problema

### MQTT se ne povezuje

- **Proverite Wi-Fi** — prolazni čvor mora imati aktivnu vezu sa internetom (Wi-Fi ili Ethernet). MQTT ne radi preko samog LoRa radio-linka.
- **Proverite podatke za prijavu** — sa neispravnim podacima većina brokera tiho otkaže — ponovo proverite razmake na kraju.
- **Zaštitni zid** — port 1883 (MQTT) ili 8883 (MQTT preko TLS-a) mora biti dostupan. Neke mreže propuštaju samo veb saobraćaj (portovi 80 i 443).
- **Prevođenje DNS-a** — ako koristite prilagođeno ime brokera, proverite da čvor može da ga prevede. Pokušajte direktno sa IP adresom brokera.

### Poruke se ne premošćavaju

- **Proverite podešavanja uzlazne i silazne veze** — ako je uključena samo uzlazna veza, poruke idu iz mreže na MQTT, ali ne i nazad. Uključite silaznu vezu na prijemnom prolazu.
- **Neusaglašen kanal** — oba prolaza moraju deliti isti kanal sa istim PSK-om. Neusaglašenost znači da su poruke šifrovane različitim ključevima i pojavljuju se kao nerazumljiv niz.
- **Neusaglašena tema** — oba prolaza moraju koristiti potpuno isti osnovni koren. Na javnom brokeru, postavljanje regiona prepisuje podrazumevani koren u `msh/<REGION>` (na primer `msh/US`), pa prolazi u različitim regionima se ne sreću dok obojici ne date isti eksplicitni koren. Firmver 2.8.0 i stariji takođe prepisuju koren koji počinje sa `msh` na privatnom brokeru.
- **„Ignoriši MQTT“ je uključeno** — u regionu sa ograničenjem cikličnog trajanja, čvor uključuje **Ignoriši MQTT** (LoRa konfiguracija, **Napredno**) kad postavite region, a zatim odbacuje svaki paket koji je stigao do njega preko MQTT-a. Isključite ga na prijemnim čvorovima, ne samo na prolazu.
- **„U redu za MQTT“ je isključeno** — na javnom brokeru prolaz uzlazno šalje pakete drugih čvorova samo kad čvor pošiljalac ima uključeno **U redu za MQTT** (LoRa konfiguracija, **Napredno**). Vaš sopstveni saobraćaj se premošćava u svakom slučaju; saobraćaj vaših suseda ne, dok se oni ne odluče.

## Povezane teme

- [Podešavanja — Moduli i administracija](settings-module-admin) — referenca konfiguracije MQTT modula
- [Poruke i kanali](messages-and-channels) — šifrovanje kanala i podešavanje PSK-a
- [MQTT vodič za integraciju](https://meshtastic.org/docs/software/integrations/mqtt) — detaljna MQTT dokumentacija na meshtastic.org
