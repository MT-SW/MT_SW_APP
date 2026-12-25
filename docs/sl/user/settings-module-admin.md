---
title: Nastavitve — Moduli in skrbništvo
parent: Uporabniški priročnik
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Nastavitve — Moduli in skrbništvo

Nastavite izbirne funkcijske module in izvajajte skrbniška dejanja za napravo. Moduli razširijo MT_SW s posebnimi zmožnostmi — vsak je mogoče neodvisno vklopiti ali izklopiti.

Vklopite samo module, ki jih uporabljate. Izklop neuporabljenih modulov zmanjša zasedenost etra, prihrani baterijo in poenostavi nastavitve. Modul, ki ga pričakujete, lahko manjka iz treh razlogov: vloga vašega vozlišča ga ne omogoča, vaša programska oprema je starejša od izdaje, ki ga je dodala, ali gradnja programske opreme ga za to strojno opremo izključuje.

Nastavitve modulov uporabljajo postavitev s karticami, s stikali za vklop in izklop, spustnimi seznami, polji za besedilo in drsniki:

![Nastavitev s stikalom v položaju vklopljeno](../../assets/screenshots/settings_switch.png)

![Spustna nastavitev, razširjena in prikazuje seznam možnosti](../../assets/screenshots/settings_dropdown.png)

![Nastavitev s poljem za besedilo, v katerega je vpisana vrednost](../../assets/screenshots/settings_text_field.png)

![Kartica nastavitev modula z naslovom in združenimi kontrolniki](../../assets/screenshots/settings_titled_card.png)

## Konfiguracija modulov

Vsi moduli so pod **Nastavitve → Konfiguracija modulov**.

Shranjevanje zaslona modula ponovno zažene vozlišče: gumb se glasi **Shrani in ponovno zaženi**, vozlišče pa je nekaj sekund po tem nedosegljivo. Izjemi sta Zunanje obvestilo in Mesh Beacon: njun gumb se glasi **Shrani**. Zunanje obvestilo lahko pri nekaterih spremembah še vedno ponovno zažene vozlišče, medtem ko se sprememba Mesh Beacon uveljavi brez ponovnega zagona.

### Modul MQTT

Poveže sporočila mesh z brokerjem MQTT za povezavo z internetom. Tako razširite svoj mesh onkraj dosega LoRa ali ga povežete s sistemi za domačo avtomatizacijo.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Naslov | Naslov brokerja MQTT | `mqtt.meshtastic.org` |
| Šifriranje vklopljeno | Objavljeni paketi ostanejo šifrirani s ključem kanala | Vklopljeno |
| JSON izhod vklopljen | Objavljaj in sprejemaj sporočila MQTT kot JSON. Prikazano samo za vozlišče s programsko opremo, starejšo od 2.8, ki je podporo za JSON odstranila, ali dokler je nastavitev še vklopljena | Izklopljeno |
| Poročanje na zemljevid | Objavi položaj na javni zemljevid — glejte kartico poročanja na zemljevid, ki sledi | Izklopljeno |
| MQTT Client Proxy | Naj povezana aplikacija prenaša promet MQTT vozlišča, namesto da do brokerja pride vozlišče samo | Izklopljeno |
| MQTT vklopljen | Vklopi most MQTT | Izklopljeno |
| MQTT posrednik v tej aplikaciji | Aplikacijski del nastavitve **MQTT Client Proxy**: ali ta aplikacija deluje kot posrednik. Prikazuje, ali posrednik teče, in se lahko vklopi samo, kadar sta **MQTT vklopljen** in **MQTT Client Proxy** vklopljena. Glejte [MQTT](mqtt) | — |
| Geslo | Geslo za overitev | Javnega brokerja |
| Korenska tema | Osnovna pot MQTT tem | `msh` |
| TLS vklopljen | Uporabi varno povezavo | Izklopljeno |
| Uporabniško ime | Uporabniško ime za overitev | Javnega brokerja |

Ko vklopite **Poročanje na zemljevid**, se prikaže kartica privolitve z naslovom *Privolitev v deljenje nešifriranih podatkov vozlišča
prek MQTT*, pod njo pa stikalo **Strinjam se.** Preostanek kartice na zaslonu ne obstaja, dokler ne privolite:

| Nastavitev | Opis |
|------------|------|
| Strinjam se. | Izrecna privolitev za oddajanje podatkov vašega vozlišča, vključno z ocenjenim položajem, nešifrirano. Poročanje na zemljevid se brez nje ne zažene |
| Interval objave na zemljevid | Kako pogosto poročati. Spustni seznam fiksnih intervalov od 1 do 72 ur — krajših ni na voljo |
| Drsnik natančnosti | Drsnik nima lastnega imena. Določa, kako grobo se objavi vaš položaj, od 12 do 15; črta pod njim prikazuje *±* ustrezno razdaljo v vaših enotah |

Za podroben vodnik po uporabi, vključno s šifriranjem, zasebnostjo in nastavitvijo brokerja, glejte [MQTT](mqtt).

### Modul Serijska vrata

Omogoča serijsko komunikacijo za zunanje naprave (GPS module, senzorje ali strojno opremo po meri). Ko je vklopljen, lahko serijska vrata vozlišča pošiljajo in sprejemajo podatke protobuf ali besedilo, tako da zunanji mikrokrmilniki ali računalniki sodelujejo z meshom.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Hitrost | Hitrost vrat, od **110 Baud** do **921600 Baud** | Privzeto |
| Odmev | Pošlji pakete, ki jih pošljete, nazaj prek serijskih vrat | Izklopljeno |
| Način | Protokol, ki ga vrata uporabljajo: **Privzeto**, **Preprosto**, **Protobufs**, **Sporočilo z besedilom**, **Položaji NMEA** ali **CalTopo**, ter `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` in `LOGTEXT` pod imeni v programski opremi | Privzeto |
| Prevzemi serijska vrata konzole | Prevzemi vrata, ki jih običajno uporablja konzola za odpravljanje napak | Izklopljeno |
| GPIO pin za sprejem podatkov (rxd) / GPIO pin za oddajanje podatkov (txd) | GPIO pini za serijsko povezavo | 0 |
| Serijska komunikacija vklopljena | Vklopi serijsko komunikacijo | Izklopljeno |
| Časovna omejitev | Kako dolgo počakati, preden se prejeti podatki obravnavajo kot celoten paket. 0 uporabi 250 ms | 0 |

### Modul Zunanje obvestilo

Upravlja zvočnik, LED ali vibriranje na strojni opremi vozlišča. Uporabno za naprave, ki morajo fizično opozoriti, ko prispe sporočilo — še posebej za nenadzorovane ali zunanje namestitve.

Obstajata dva neodvisna sprožilca — dohodno **sporočilo** in prejet znak **zvonec** —
vsak pa lahko ločeno sproži LED, zvočnik in vibracijski motor, kar daje šest stikal. Programska oprema modul vklopi in izbere izhode na strojni opremi z zvočnikom, vibracijskim motorjem ali LED za obvestila; drugje je vse izklopljeno.

| Nastavitev | Opis |
|------------|------|
| Aktivno | Ali je LED pin aktiven visoko ali nizko. Prikazano, ko je nastavljen **GPIO izhodni pin** |
| Opozori ob prejemu zvonca / GPIO zvočnik ob prejemu zvonca / GPIO vibracijski motor ob prejemu zvonca | Kateri izhodi se sprožijo ob prejetem znaku zvonec |
| Opozori ob prejemu sporočila / GPIO zvočnik ob prejemu sporočila / Opozorilo z vibriranjem | Kateri izhodi se sprožijo ob dohodnem sporočilu |
| Zunanje obvestilo vklopljeno | Glavno stikalo za modul |
| Trajanje GPIO izhoda | Kako dolgo traja posamezno opozorilo |
| Časovna omejitev opominjanja | Ponavljaj opozorilo toliko časa, dokler ni potrjeno. **Nenastavljeno** onemogoči opominjanje |
| GPIO izhodni pin | Pin, na katerega je povezana LED |
| GPIO izhodni pin zvočnika | Pin, na katerega je povezan zvočnik |
| GPIO izhodni pin vibracijskega motorja | Pin, na katerega je povezan vibracijski motor |
| Melodija zvonjenja | Ton, ki se predvaja na zvočniku PWM, v formatu RTTTL. Lahko se uvozi iz datoteke |
| Uporabi I2S kot zvočnik | Pošlji opozorilo prek izhoda za zvok I2S |
| Uporabi zvočnik PWM | Zvočnik poganja PWM, ki omogoča tone, ne le enega tona. Prikazano, ko je nastavljen **GPIO izhodni pin zvočnika** |

### Modul Shranjevanje in posredovanje

Hrani sporočila za vozlišča, ki so bila začasno nedosegljiva, nato pa jih ponovno pošlje, ko se ta vozlišča znova povežejo. Bistveno za mesh, kjer se vozlišča redno premikajo v dosegu in iz njega — tako sporočila ne izginejo med kratkimi prekinitvami. Strežnik potrebuje ESP32 s PSRAM ali vozlišče Linux `meshtasticd`. Vozlišče z vlogo Router ali Router Late deluje kot strežnik, tudi če je nastavitev strežnika izklopljena.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Največ vrnjenih zgodovinskih sporočil | Največ shranjenih sporočil, vrnjenih na zahtevo. 0 uporabi 25 | 0 |
| Obdobje vračanja zgodovine | Kako daleč nazaj, v minutah, se vračajo shranjena sporočila. 0 uporabi 240 | 0 |
| Število zapisov | Največ sporočil za shranjevanje. 0 uporabi tri četrtine prostega PSRAM | 0 |
| Pošlji srčni utrip | Redno objavi, da je to vozlišče strežnik za shranjevanje in posredovanje | Izklopljeno |
| Strežnik | Deluj kot strežnik za shranjevanje in posredovanje za mesh | Izklopljeno |
| Shranjevanje in posredovanje vklopljeno | Vklopi shranjevanje in posredovanje | Izklopljeno |

### Modul Preizkus dosega

Samodejno orodje za preizkus dosega za oceno kakovosti povezave med vozlišči. Ko je vklopljen, vozlišče občasno oddaja preskusna sporočila s štetjem, ki se povečuje. Sprejemno vozlišče jih beleži, tako da se lahko, ko se oddaljujete peš ali z vozilom, kasneje preveri, na kateri razdalji sporočila niso več prihajala.

Preizkus dosega deluje samo na zavarovanem primarnem kanalu. Dokler primarni kanal uporablja privzeti ključ kanala, sta kontrolnika intervala in CSV onemogočena — še vedno lahko izklopite že vklopljen modul — shranjevanje pa modul prisilno izklopi, če je kanal spet javen.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Preizkus dosega vklopljen | Vklopi preizkušanje dosega | Izklopljeno |
| Shrani | Zabeleži prejete preskusne podatke kot CSV v lastnem datotečnem sistemu vozlišča. Samo vozlišča ESP32 | Izklopljeno |
| Interval pošiljatelja | Čas med preskusnimi oddajami, izbran iz spustnega seznama fiksnih intervalov. **Nenastavljeno** ustavi pošiljanje | Nenastavljeno |

### Modul Telemetrija

Določa, katere telemetrijske podatke vaše vozlišče deli z meshom. Telemetrija vključuje zdravje naprave (baterija, čas delovanja) in podatke okoljskih senzorjev (temperatura, vlažnost, tlak).

Vsaka od štirih skupin meritev ima svoje stikalo za vklop in svoj interval, tako da lahko stanje baterije poročate pogosto, senzorje pa redko. Intervali segajo od 30 minut do 72 ur.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Meritve kakovosti zraka vklopljene | Poročaj podatke o delcih in senzorju CO₂ | Izklopljeno |
| Interval meritev kakovosti zraka | Kako pogosto jih poročati | — |
| Oddajaj meritve naprave | Pošlji meritve naprave na mesh. Kadar je izklopljeno, gredo samo povezanim odjemalcem. Prikazano samo pri programski opremi 2.7.13 in novejši | Izklopljeno |
| Interval meritev naprave | Kako pogosto poročati o baterije, času delovanja in zasedenosti kanala | — |
| Prikaži Fahrenheit | Uporabi °F na zaslonu naprave. To velja samo za zaslon vozlišča — aplikacija sledi jeziku in nastavitvam vašega telefona, glejte [Enote in jezik](units-and-locale) | Izklopljeno |
| Meritve okolja vklopljene | Poročaj priključene okoljske senzorje | Izklopljeno |
| Interval meritev okolja | Kako pogosto jih poročati | — |
| Meritve moči vklopljene | Poročaj napetost in tok po posameznem kanalu | Izklopljeno |
| Interval meritev moči | Kako pogosto jih poročati | — |
| Zaslon moči | Prikaži meritve moči tudi na zaslonu naprave | Izklopljeno |
| Prikaži kakovost zraka na zaslonu naprave | Prikaži meritve kakovosti zraka tudi na zaslonu naprave. Prikazano za programsko opremo 2.7.18 in novejšo | Izklopljeno |
| Prikaži okolje na zaslonu naprave | Prikaži okoljske meritve tudi na zaslonu naprave | Izklopljeno |

Za podprte senzorje in priporočila za nastavitev glejte [Telemetrija in senzorji](telemetry-and-sensors).

### Modul Gotova sporočila

Vnaprej nastavljena sporočila, dostopna prek fizičnih gumbov vozlišča (za vozlišča z vrtljivimi kodirniki, tipkovnicami ali podobno vhodno strojno opremo). Določite seznam sporočil za hitro pošiljanje, ki jih je mogoče poslati brez priključenega telefona — idealno za terensko uporabo.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Dogodek vrtenja v smeri urnega kazalca / Dogodek vrtenja v nasprotni smeri / Dogodek pritiska kodirnika | Kateri dogodek tipke ustvari vsako dejanje kodirnika: **Brez**, **Gor**, **Dol**, **Levo**, **Desno**, **Izberi**, **Nazaj** ali **Prekliči** | Brez |
| Sporočila | Seznam sporočil, ločen z novimi vrsticami | Prazno |
| Pin A / Pin B / Pin pritiska | Trije pini, na katere je povezan vrtljivi kodirnik | 0 |
| Vrtljivi kodirnik | Uporabi vrtljivi kodirnik kot vhodno napravo | Izklopljeno |
| Pošlji zvonec | Pošlji znak zvonec skupaj s sporočilom, da lahko modul Zunanje obvestilo sprejemajočega vozlišča zazvoni | Izklopljeno |
| Vhod gor/dol/izberi | Ločena, enostavnejša shema vnosa z gumbi gor, dol in izberi namesto kodirnika | Izklopljeno |

Nekatere plošče z vgrajenimi kodirniki ali tipkami imajo nastavitve vnosa že izpolnjene. Dve starejši polji, **Gotova sporočila vklopljena** in **Dovoli vir vnosa**, se prikažeta samo pri vozlišču s programsko opremo, starejšo od 2.7, ali dokler še hranita vrednost.

### Modul Zvok

Podpora za zvok Codec2 za glasovno komunikacijo z nizko pasovno širino prek mesha. To je **eksperimentalna** funkcija, ki glas kodira v zelo majhne podatkovne pakete s kodekom Codec2. Potrebuje posebno strojno opremo, mikrofon in zvočnik I2S, kakovost glasu pa je nizka.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Bitna hitrost | Bitna hitrost Codec2, od **450 bps** do **3200 bps**. Nižje hitrosti porabijo manj pasovne širine in dajejo slabši zvok | Privzeto |
| Codec2 vklopljen | Vklopi modul za zvok | Izklopljeno |
| GPIO pin za takt I2S | GPIO pin za bitni takt I2S | 0 |
| GPIO pin za podatke v I2S | GPIO pin za podatke v I2S | 0 |
| GPIO pin za podatke iz I2S | GPIO pin za podatke iz I2S | 0 |
| GPIO pin za izbiro besede I2S | GPIO pin za izbiro besede I2S | 0 |
| PTT pin | GPIO pin za gumb govori (potisni za govor). 0 uporabi GPIO 39 | 0 |

### Modul Oddaljena strojna oprema

Upravljanje GPIO prek mesh omrežja. Oddaljenemu vozlišču omogoča branje ali pisanje GPIO pinov na drugem vozlišču — uporabno za vklop relejev, branje stikal ali upravljanje zunanje strojne opreme na daljavo.

> ⚠️ **Opozorilo:** Če vklopite **Dovoli dostop do nedefiniranih pinov**, imajo oddaljena vozlišča dostop do vseh GPIO pinov, kar lahko moti lastno strojno opremo vozlišča. Vklopite ga samo na namenskih GPIO vozliščih.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Dovoli dostop do nedefiniranih pinov | Dovoli dostop do katerega koli GPIO pina (varnostno tveganje) | Izklopljeno |
| Razpoložljivi pini | Do 4 GPIO pini, ki jih to vozlišče izpostavi za oddaljeno branje/pisanje | Brez |
| Oddaljena strojna oprema vklopljena | Vklopi oddaljen dostop do GPIO | Izklopljeno |

### Modul Podatki o sosedih

Oddaja podatke o neposredno slišanih sosedih in tako omogoča preslikavo topologije mesha. Vsako vklopljeno vozlišče občasno deli seznam drugih vozlišč, ki jih sliši, in kakovost njihovega signala.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Podatki o sosedih vklopljeni | Vklopi oddajanje podatkov o sosedih | Izklopljeno |
| Oddajaj prek LoRa | Oddajaj podatke o sosedih tudi prek LoRa, ne le prek MQTT in povezane aplikacije. Ni na voljo za kanal s privzetim ključem in imenom | Izklopljeno |
| Interval posodobitve | Kako pogosto oddajati seznam sosedov, v sekundah. Najmanj 4 ure | 0 (privzeto v programski opremi) |

Za uporabo podatkov o sosedih pri raziskovanju topologije mesha glejte [Lokalno odkrivanje mesha](discovery).

### Modul Ambientna svetloba

Upravlja vgrajene NeoPixel ali druge naslovljive RGB LED na podprti strojni opremi. Uporablja se lahko za vizualne statusne kazalnike, opozorilne luči ali okrasne učinke.

Barvo izberete z vrsto **Prednastavljene barve** na vzorcu ali z drsniki **Rdeča**, **Zelena** in **Modra**.
**Napredno** odpre polja s številkami za iste tri vrednosti.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Tok | Tok za napajanje LED, od 0 do 31 | 10 |
| Stanje LED | Vklopi ali izklopi LED | Izklopljeno |
| Rdeča / Zelena / Modra | Posamezne vrednosti barvnih kanalov, od 0 do 255 | Izpeljano iz številke vozlišča |

### Modul Senzor zaznavanja

Vaše vozlišče spremeni v sistem opozoril za senzor gibanja ali vrat. Ko GPIO pin zazna spremembo stanja (zaznano gibanje, odprta vrata), vozlišče prek mesha oddaja opozorilno sporočilo.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Senzor zaznavanja vklopljen | Vklopi senzor zaznavanja. Mora biti vklopljen tudi za vozlišča, ki prejemajo njegova opozorila ali risajo njegov dnevnik | Izklopljeno |
| GPIO pin za nadzor | GPIO pin, povezan s senzorjem. 0 onemogoči modul | 0 |
| Najmanjši čas med oddajami zaznavanj | Najmanjši čas med oddajami opozoril | 0, kar programska oprema obravnava kot 1 uro (12 ur pri vlogah Router) |
| Ime | Ime tega senzorja, uporabljeno v njegovih sporočilih | Prazno |
| Pošlji zvonec | Vključi znak zvonec v opozorila | Izklopljeno |
| Interval oddaje stanja | Kako pogosto poslati stanje senzorja, ne glede na to, ali je kaj zaznal. **Nenastavljeno** pošlje samo ob zaznavi | Nenastavljeno |
| Vrsta sprožilca | Kako stanje pina preslika v dogodek zaznave: **Visoko**, **Nizko**, **Naraščajoč rob**, **Padajoč rob**, **Oba roba visoko** ali **Oba roba nizko** | Visoko |
| Uporabi notranji pull-up | Vklopi notranji pull-up upor pina | Izklopljeno |

### Modul Števec oseb

Števec ljudi z zaznavanjem zahtevkov Wi-Fi in BLE. Šteje bližnje naprave tako, da pasivno posluša zahtevke, ki jih telefoni in prenosniki oddajajo, ko iščejo omrežja. Na voljo samo za naprave ESP32. Števila so približna, saj lahko ena oseba nosi več naprav, zato je modul primeren za oceno prometa na izhodiščih za pohode ali prizoriščih dogodkov.

| Nastavitev | Opis | Privzeto |
|------------|------|----------|
| Prag BLE (dBm) | Enaka meja za oglase BLE | 0, kar programska oprema obravnava kot −80 dBm |
| Števec oseb vklopljen | Vklopi štetje oseb. Za delovanje morata biti na vozlišču izklopljena Wi-Fi in Bluetooth | Izklopljeno |
| Interval posodobitve | Kako pogosto poročati o številih | — |
| Prag Wi-Fi (dBm) | Prezri zahtevke Wi-Fi, šibkejše od tega, da daljnih naprav ne štejemo | 0, kar programska oprema obravnava kot −80 dBm |

### Modul Statusno sporočilo

Statusno sporočilo nima zaslona modula. Ureja se skupaj z ostalo identiteto vozlišča na zaslonu [Nastavitve — Radio in uporabnik](settings-radio-user#uporabniški-profil).

### Modul Mesh Beacon

Oddaja vabilo v vaš mesh in sprejema vabila drugih. Vnos se prikaže samo na vozliščih s programsko opremo 2.8.0 ali novejšo. Celoten potek je opisan v [Lokalno odkrivanje mesha](discovery).

### Modul TAK

Integracija sistema Team Awareness Kit za sodelovanje z ATAK in WinTAK. Vnos je označen kot **TAK (ATAK)**. Preden se pojavi na seznamu modulov, morata biti izpolnjena dva pogoja: vozlišče mora imeti programsko opremo 2.8.0 ali novejšo, njegova **Vloga naprave** pod **Nastavitve → Konfiguracija naprave → Naprava** pa mora biti nastavljena na **TAK** ali **TAK Tracker**. Za podrobno nastavitev in uporabo glejte [Integracija TAK](tak).

## Skrbništvo

### Oddaljeno skrbništvo

Oddaljeno skrbništvo spremeni nastavitve drugega vozlišča prek mesha. Ciljno vozlišče mora med svojimi vnosi **Skrbniški ključ** navesti javni ključ vašega vozlišča, nastavljen na zaslonu **Nastavitve → Varnost** tega vozlišča.

1. Tapnite ciljno vozlišče na seznamu vozlišč, da odprete njegov zaslon s podrobnostmi.
2. Na kartici **Skrbništvo** tapnite **Oddaljeno skrbništvo**. Aplikacija najprej vzpostavi sejo z vozliščem in prikaže *Vzpostavljanje oddaljene seje…*, nato odpre njegove **Nastavitve**.
3. Spremenite konfiguracijo.
4. Tapnite **Shrani** ali **Shrani in ponovno zaženi**. Spremembe se pošljejo prek mesha.

### Dejanja naprave

**Nastavitve → Skrbništvo** vsebuje enkratna dejanja, vsako za potrditvenim pogovornim oknom:

| Dejanje | Kaj naredi |
|---|---|
| Nastavi čas | Pošlje čas vašega telefona vozlišču |
| Ponovni zagon | Ponovno zažene vozlišče |
| Ponovni zagon v način DFU | Ponovno zažene vozlišče nRF52 v zagonski nalagalnik, kjer ostane izven mesha, dokler ni naložena nova programska oprema ali dokler ni ponastavljeno. Pri zagonskem nalagalniku 2.6.0 in novejšem po 6 minutah brez dejavnosti posodobitve zažene nameščeno programsko opremo. Prikazano samo za vozlišča nRF52 |
| Izklop | Izklopi vozlišče |
| Ponastavitev na tovarniške nastavitve | Vrne vse nastavitve na tovarniško privzete vrednosti |
| Ponastavitev baze vozlišč | Počisti bazo vozlišč. To pogovorno okno vsebuje stikalo **Ohrani priljubljene?** |

> ⚠️ **Opozorilo:** Ponastavitev na tovarniške nastavitve izbriše vse nastavitve, kanale in ključe ter je ni mogoče razveljaviti. Pred ponastavitvijo uporabite **Izvozi konfiguracijo**, da shranite nastavitve vozlišča, in **Varnostno kopiranje ključev** na zaslonu Varnost, da shranite njegove ključe, tako da ju lahko kasneje vrnete nazaj.

### Varnostna kopija in obnovitev

**Nastavitve → Varnostna kopija in obnovitev** zapiše celotno konfiguracijo povezanega vozlišča v datoteko z **Izvozi konfiguracijo** in prebere shranjeno datoteko z **Uvozi konfiguracijo**. Nastavitve upravljanja prometa se izvozijo, pri uvozu pa se ne uveljavijo. Izvozite pred ponastavitvijo na tovarniške nastavitve ali zato, da nastavitve enega vozlišča prenesete na drugo. Razdelek je prikazan samo za vaše lastno vozlišče, ne prek oddaljenega skrbništva.

Isti razdelek varnostno kopira tudi podatke aplikacije za vozlišče: njena sporočila in vozlišča, shranjena v aplikaciji, ne nastavitve vozlišča.

- **Varnostno kopiraj podatke aplikacije** shrani te podatke v datoteko, poimenovano po vozlišču in datumu. Vsebuje tudi pohode s fotografijami, zapomnjene rezultate načrtovalnika, zgodovino naprav, shranjena območja razširjanja, uvožene plasti zemljevida ter pogovore in spomin pomočnika. Obnovitev jih doda in ne izbriše drugih (seznam rezultatov načrtovalnika in zgodovina iste naprave se vzameta iz varnostne kopije). Preneseni zemljevidi, teren, stavbe in modeli v kopijo ne spadajo.
- **Obnovi podatke aplikacije** po potrditvi nadomesti sporočila in vozlišča aplikacije za to vozlišče z varnostno kopijo. Sprejme samo nepoškodovano varnostno kopijo, ustvarjeno z aplikacijo z enako različico baze podatkov. Obnova začne veljati, ko aplikacijo znova zaženete in se ponovno povežete s tem vozliščem.

Obe dejanji najprej prekineta povezavo z vozliščem, potem ko vprašata za potrditev, in delujeta na podatkih povezanega vozlišča. Če vozlišče ni povezano, delujeta na zadnje povezanem vozlišču. Ostaneta onemogočeni z vrstico *Najprej se povežite z radiem. Podatkov aplikacije za varnostno kopiranje ali obnovo še ni.*, dokler aplikacija ne shrani podatkov za nek vozlišče.

### Napredno

**Nastavitve → Napredno** zbira orodja, ki berejo ali prepisujejo lokalno stanje, in je prav tako prikazana samo za vaše lastno vozlišče: **Posodobitev programske opreme** na strojni opremi, ki omogoča posodobitev prek zraka (OTA), **Počisti bazo vozlišč**, **Strežnik TAK**, **Lokalno odkrivanje mesha** in **Odpravljanje napak**.

#### Počisti bazo vozlišč

Odstrani vozlišča iz baze vozlišč — iz kopije v aplikaciji *in* iz kopije v samem vozlišču, zato to ni samo čiščenje prikaza. Filtra se seštevata in ne delujeta ločeno; zaslon to označi kot *Izbire se seštevajo*.

- **Počisti vozlišča, ki so bila nazadnje videna pred več kot N dnevi** — vedno uporabljeno. Drsnik gre od 7 do 365 dni in začne pri 30; ko je vklopljeno **Počisti samo neznana vozlišča**, se spodnja meja zniža na 0.
- **Počisti samo neznana vozlišča** — zoži isto čiščenje na vozlišča, ki nikoli niso poslala svojih uporabniških podatkov. Omejitev starosti se še vedno uporablja poleg tega.

Zaslon prikazuje vozlišča, ki so pripravljena za brisanje, medtem ko spreminjate filtra. **Počisti zdaj** izvede čiščenje po še eni potrditvi in ga ni mogoče razveljaviti. Priljubljena vozlišča, prezrta vozlišča in vozlišča z javnim ključem, slišana v zadnjih sedmih dneh, se ne odstranijo, ne glede na filtra — zato je seznam za brisanje lahko krajši, kot pričakujete.

#### Odpravljanje napak

Odpre zavihka **Paketi** in **Dnevniki aplikacije** za pregled, filtriranje in izvoz diagnostičnih podatkov. Za podroben vodnik glejte [Dnevniki za odpravljanje napak](debug-logs).

### Nastavitve aplikacije

Razdelek **Aplikacija** na zaslonu **Nastavitve** konfigurira aplikacijo, ne vozlišča, in se prikaže samo, kadar je izbrano vaše lastno vozlišče. Vsebuje po vrstnem redu:

- **Dovoli analitiko in poročanje o zrušitvah.** — izbira, ali želite diagnostiko. Samo različica za Google Play.
- **Posreduj telefonski položaj mreži** — deli položaj tega telefona, kadar vozlišče nima GPS-ja. Potrebuje natančno lokacijo: če je dovoljena približna lokacija, jo ob vklopu zahteva kot natančno. Ko telefon miruje, GPS počiva: po treh zaporednih določitvah na istem območju, na natančnosti, s katero vaše vozlišče deli svoj položaj, aplikacija preneha zahtevati lokacijo, dokler se telefon ne premakne, vozlišče pa še naprej oddaja zadnji položaj. GPS ostane vklopljen, kadar noben kanal ne deli položaja, pri polni natančnosti, pri vlogi Lost and Found ali na telefonu brez senzorja gibanja.
- **Stiskanje kodiranja za cirilico** — kako se obravnavajo znakom podobni znaki v imenih.
- **Jezik**, **Tema** in **Enote**. Poleg svetle, temne in dinamične teme ima **Tema** še dve **črno-beli** temi (svetla: beli ozadje in temno besedilo, temna: črno ozadje in svetlo besedilo). V njiju je celotna notranjost aplikacije v odtenkih sive, vključno s signalom, grafikoni, barvami vozlišč in zemljevidom. Pogovorna okna in meniji lahko še vedno prikazujejo nekaj barv. **Enote** so metrične, imperialne ali po sistemu, in je vnos, na katerega vas pošlje [Enote in jezik](units-and-locale).
- **Prikaži polne časovne oznake sporočil**.
- **Omejitev predpomnilnika baze naprave**, ki določa, koliko zgodovine se hrani.
- **Izvozi pakete preizkusa dosega**, **Izvozi vse pakete** in **Izvozi bazo vozlišč**.
- **Postavitev vozlišč** — kako podroben je vsak vrstica na seznamu vozlišč.
- **Priprava Wi-Fi za mPWRD-OS** — glejte [Povezave](connections).
- **Filter sporočil** — skrije dohodna sporočila, ki vsebujejo besede, ki jih navedete. Brez nastavljenih besed ne naredi ničesar.
- **Sistemska umetna inteligenca** — se prikaže samo tam, kjer so funkcije aplikacije na voljo; glejte [Funkcije aplikacije](app-functions).

Nad razdelkom **Aplikacija** je razdelek **Dovoljenja**, da lahko uporabnik, ki je med uvodom preskočil dovoljenje, to kasneje ureja. Pod njim je **Informacije** z **Prikaži uvod**, **Obvestila aplikacije**, **Sistemske nastavitve**, **O aplikaciji**, različico aplikacije in **Chirpy Hop**, igro teka. Zaslon zaključuje **Pomoč in dokumentacija**.

### O aplikaciji

**Nastavitve → O aplikaciji** prikazuje identiteto aplikacije, ne vozlišča, v treh razdelkih:

- **Kaj je MT_SW?** — kratek opis projekta.
- **Aplikacije** — se odpre z **Potrebujete strojno opremo?**, krožnim prikazom priljubljenih naprav, ki vodi do mesta za nakup. Prikazuje tudi repozitorij GitHub, različico aplikacije, ki teče, in **Zahvale** (glejte naslednji razdelek).
- **Informacije o projektu** — povezave do spletne strani, do te dokumentacije in do licence GNU GPL v3, pod katero je aplikacija izdana.

Noga navaja avtorske pravice in to, da je aplikacija prosta programska oprema brez jamstva, ki jo lahko ponovno razdelite pod isto licenco.

### Zahvale

Dosegljivo iz **O aplikaciji**, prikazuje vse odprtokodne knjižnice, ki jih aplikacija vsebuje, z licenco, ki jo ob gradnji ustvari AboutLibraries.

### Odpravljanje težav z oddaljenim skrbništvom

- **„Vozlišča ni mogoče doseči — poskusite znova ali se približajte.“** Ciljno vozlišče je morda izven dosega ali brez povezave, ali pa med skrbniškimi ključi nima vašega javnega ključa vozlišča. Preverite vnose **Skrbniški ključ** na ciljnem vozlišču.
- **„Za skrbništvo oddaljenih vozlišč se povežite z radiem.“** Vaše lastno vozlišče ni povezano. Ponovno ga povežite z zaslona [Povezave](connections).
- **Spremembe se ne uveljavijo** — nekatere nastavitve zahtevajo ponovni zagon, da začnejo veljati. Po shranjevanju poskusite dejanje Ponovni zagon.

## Sorodne teme

- [Nastavitve — Radio in uporabnik](settings-radio-user) — osnovne nastavitve vozlišča in profil uporabnika
- [Referenca konfiguracije modulov](https://meshtastic.org/docs/configuration/module) — podrobna dokumentacija modulov na meshtastic.org
- [Pogosta vprašanja](https://meshtastic.org/docs/faq/) — pogosta vprašanja na meshtastic.org
