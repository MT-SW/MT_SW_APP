---
title: Nastavitve — Radio in uporabnik
parent: Uporabniški priročnik
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Nastavitve — Radio in uporabnik

Nastavite uporabniško identiteto vašega vozlišča, regijo in parametre LoRa, obnašanje položaja in napajanja, omrežno in Bluetooth povezljivost ter varnostne nastavitve.

## Kako delujejo ti zasloni

Vse je na zaslonu **Nastavitve**. **Uporabnik**, **LoRa**, **Kanali** in **Varnost** so na tem zaslonu neposredno navedeni pod **Konfiguracija**. **Naprava**, **Položaj**, **Napajanje**, **Omrežje**, **Zaslon** in **Bluetooth** so eno raven nižje, pod **Nastavitve → Konfiguracija naprave**. **Omrežje** se prikaže samo na vozliščih z Wi-Fi ali Ethernetom, **Bluetooth** pa samo na vozliščih z Bluetoothom.

Polje **Iskanje nastavitev** na vrhu zaslona **Nastavitve** najde nastavitev po njenem imenu, opisu ali sorodnem izrazu, kot je *ttl* za **Omejitev skokov**. Ko izberete rezultat, se odpre zaslon, ki nastavitev vsebuje, se pomakne do nje in jo za trenutek označi. Medtem ko upravljate oddaljeno vozlišče, rezultati ne vključujejo lastnih nastavitev aplikacije tega telefona.

Brez povezanega vozlišča se zasloni vseeno odprejo in prikažejo nastavitve, ki so bile nazadnje prebrane iz vašega vozlišča, pod vrstico *Za spremembo nastavitev se povežite z radiom.* Kontrolniki so onemogočeni, dokler se vozlišče ne poveže.

Nastavitve uporabljajo običajne kontrolnike — spustne sezname, stikala in drsnike:

| Kontrolnik | Posnetek zaslona |
|---------|------------|
| Spustni seznam | ![Nastavitev s spustnim seznamom, razširjenim, da prikaže seznam možnosti](../../assets/screenshots/settings_dropdown.png) |
| Stikalo | ![Nastavitev s stikalom v položaju vklopljeno](../../assets/screenshots/settings_switch.png) |
| Drsnik | ![Nastavitev z drsnikom, ki prikazuje trenutno numerično vrednost](../../assets/screenshots/settings_slider.png) |

## Uporabniške nastavitve

### Uporabniški profil

Na **Nastavitve → Uporabnik**. Zaslon prikaže tudi samo za branje **ID vozlišča** in **Model strojne opreme**.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Licenciran radioamater (Ham) | Vklopite, če imate licenco za radioamaterje. Vklop je zadržan za potrditveno okno, ker licenciran način odstrani ključe za šifriranje kanala in pošlje ves promet kot čisto besedilo. Na firmwareu, ki podpisuje pakete, povzetek doda, da podpisani NodeInfo veže vaš klicni znak na ključ vozlišča, vendar ne dokazuje, da imate licenco, in da podpisovanje zazna spremembe, vendar promet ne naredi zasebnega in ne preprečuje ponovne predvajanja. Na vašem vozlišču nato preimenuje **Dolgo ime** v **Klicni znak** (do 7 znakov) in doda ločeno, neobvezno **Dolgo ime**, ki se doda h klicnemu znaku. Pri oddaljeni administraciji polje ostane **Dolgo ime** | Izključeno |
| Dolgo ime | Ime, ki ga vaše vozlišče oddaja. Do 24 bajtov na firmwareu 2.8 ali novejšem in 39 na starejšem. Če želite preimenovati drugo vozlišče samo na tej napravi, glejte [Prikazna imena](nodes#prikazna-imena) | Nastavi firmware |
| Kratko ime | Do štirje znaki | Nastavi firmware |
| Sporočilo stanja | Kratko, javno besedilo stanja, ki ga drugi vozlišči prikažejo poleg vašega vozlišča, do 80 bajtov, počisti se s **✕** v polju. Vozlišče ga ob vsaki spremembi oddaja mesh mreži in nato še vsakih 12 ur. Potrebuje firmware 2.7.20 ali novejši, sicer ni prikazano | Prazno |
| Ni sprejemljivo za sporočila | Označi vozlišče kot nenadzorovano ali infrastrukturo, ki ji nihče ne bi smel pošiljati sporočil. Ta aplikacija to prikaže z ikono na seznamu vozlišč. Za spremembo je potreben firmware 2.6.9 ali novejši | Izključeno |

### Uveljavitev sprememb

Noga zaslona se prikaže takoj, ko nekaj spremenite. **Zavrzi** spremembo odstrani, drugi gumb pa jo zapiše v vozlišče: na zaslonih, ki jih firmware uveljavi s ponovnim zagonom — Položaj, Omrežje, Bluetooth, Varnost in večina zaslonov modulov — se glasi **Shrani in ponovno zaženi**, povsod drugje pa **Shrani**.

Sporočilo stanja se shrani z istim gumbom **Shrani**, vendar nikoli ne zažene vozlišča znova — in kot ostali ta zaslon ga je mogoče urejati tudi na oddaljenem vozlišču, ki ga upravljate. Za vaše vozlišče je med povezavo na voljo bližnjica: dolgo pritisnite svoje vozlišče na [seznamu vozlišč](nodes.md) in izberite **Posodobi stanje**. Starejši firmware in nepovezano vozlišče nimata bližnjice — polje samo je še vedno pot do tja.

## Konfiguracija naprave

Na **Nastavitve → Konfiguracija naprave → Naprava**. Te nastavitve določajo vlogo vozlišča v mesh mreži in njegovo lokalno obnašanje strojne opreme.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Button GPIO / Buzzer GPIO | Napredno: na katere zatiče sta povezana uporabniški gumb in PWM zvočnik | 0 (privzeto za ploščo) |
| Vloga naprave | Obnašanje vozlišča: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** ali **Lost and Found**. Opis izbrane vloge se prikaže pod poljem. Če izberete **Router** ali **Router Late**, se odpre okno, kjer potrdite, da ste prebrali navodila o vlogi naprave, preden se omogoči **Sprejmi** | Client |
| Onemogoči LED utrip | Nadzoruje utripajočo statusno LED. Kljub oznaki je stikalo vklopljeno, ko LED utripa | Vklopljeno (LED utripa) |
| Dvojni dotik kot gumb | Dvojni dotik na podprtem pospeškomeru obravnava kot pritisk gumba | Izključeno |
| Interval oddajanja informacij vozlišča | Kako pogosto se vozlišče znova oglasi. Spustni seznam fiksnih intervalov: **Nedoločeno**, nato od 3 do 72 ur | 3 ure |
| Način ponovnega oddajanja | Kateri paketi se posredujejo: **Vse**, **Vse brez dekodiranja**, **Samo lokalno**, **Samo znani**, **Nobenega** ali **Samo osnovni portnumi**. Opis izbranega načina se prikaže pod poljem. **Nobenega** ni dovoljeno z vlogami Router | Vse |
| Časovni pas | Niz POSIX časovnega pasu za datume na zaslonu vozlišča in v njegovem dnevniku. **Uporabi časovni pas te naprave** ga izpolni iz telefona ali računalnika, na katerem teče aplikacija, **✕** pa ga počisti | Prazno |
| Trojni klik za ad hoc ping | Ob trikratnem kliku uporabniškega gumba pošlje položaj na primarnem kanalu | Vklopljeno |

## Nastavitve LoRa

Na **Nastavitve → LoRa**. Te nastavitve odločajo, kje in kako vozlišče oddaja. Regija, prednastavitev in ročne modemske nastavitve so na kartici **Možnosti**. Ostalo je pod **Napredno**.

> ⚠️ **Pomembno:** Delovanje brez pravilne regije lahko krši lokalne radijske predpise. Podrobnosti najdete v [vodniku za nastavitev regije](https://meshtastic.org/docs/getting-started/initial-config) na meshtastic.org.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Pasovna širina (kHz) | Samo ročni način: pasovna širina kanala v kHz, vpisana neposredno. Na regiji 2,4 GHz aplikacija namesto tega ponudi seznam pasovnih širin, ki jih vaše vozlišče podpira, na vrhu z **Privzeto (812,5 kHz)**. Shranjena vrednost, ki ni na tem seznamu, se prikaže kot *Ni podprto* in prepreči shranjevanje, dokler ne izberete podprte | Iz prednastavitve |
| Stopnja kodiranja | Samo ročni način: od 5 do 8, imenovalec v 4/n. Več zalogov pomeni več časa v zraku | Iz prednastavitve |
| Preglasitev stopnje kodiranja | Samo način prednastavitve, firmware 2.7.18 ali novejši: dvigne stopnjo kodiranja prednastavitve za boljšo korekcijo napak, pri čemer ohrani njeno pasovno širino in faktor razprševanja. Ponujene so samo stopnje, višje od prednastavitvene, prednastavitev, ki je že pri 4/8, nima nobene. Vozlišča na isti prednastavitvi se še vedno slišijo med seboj, vsak paket pa traja dlje v zraku in porabi več cikla zasedenosti. Preklop na prednastavitev, ki že ustreza preglasitvi, jo ponastavi na privzeto za prednastavitev | Privzeto za prednastavitev |
| Preglasitev frekvence | Neposredno preglasi izračunano delovno frekvenco v MHz. Izračunane vrednosti ne zamakne. Dokler je 0, polje prikaže izračunano frekvenco z **Samodejno** poleg nje | 0 (uporabi izračunano) |
| Frekvenčna reža | Katera reža znotraj pasu regije se uporabi. Pri 0 regija izbere režo, navadno iz imena primarnega kanala, polje pa prikaže to režo z **Samodejno** poleg nje | 0 (samodejno) |
| Omejitev skokov | Koliko največ krat se sporočilo lahko ponovi, preden preneha biti posredovano, od 0 do 7 | 3 |
| Prezri MQTT | Zavrže pakete, ki so prišli prek MQTT namesto po zraku. Firmware to vklopi samodejno, kadar nastavite regijo z omejitvijo cikla zasedenosti — pasove EU, Tajsko in Ukrajino 433 | Izključeno, dokler ne nastavite regije z omejitvijo cikla |
| V redu za MQTT | Dovoli prehajalnikom, da vaše pakete posredujejo na MQTT | Izključeno |
| Preglasi cikel zasedenosti | Prezre omejitev cikla zasedenosti regije. V večini regij je nezakonito; vklopite le tam, kjer to dovoljuje vaša licenca | Izključeno |
| Ventilator PA onemogočen | Izklopi ventilator ojačevalnika moči. Prikazano samo na strojni opremi, ki ga ima | Izključeno |
| Prednastavitve | Kompromis med hitrostjo in dosegom, naveden s polnim imenom, na primer **Long Range - Fast**. Glejte [Modemske prednastavitve](#modemske-prednastavitve) | Long Fast. Ko je vozlišče z firmwareom 2.8 ali novejšim prvič nastavljeno na regijo Združene države, aplikacija izbere Long Turbo |
| Regija | Regulativna regija za frekvenčne pasove. To morate nastaviti pred oddajanjem. Na firmwareu 2.8 ali novejšem prva nastavljena regija ustvari tudi identitetni ključ vozlišča in mu dodeli novo številko vozlišča | Nedoločeno (treba nastaviti) |
| Ojačanje sprejemnika | Dodatno ojačanje sprejema na radijih SX126x; malo več toka | Vklopljeno |
| Faktor razprševanja | Samo ročni način: od 5 do 12. Višje se širi dlje, a počasneje. Na radijih SX127x (RF95) firmware ne sprejme 5 ali 6 in uporabi 11 | Iz prednastavitve |
| Oddajanje omogočeno | Če to izklopite, vozlišče samo sprejema | Vklopljeno |
| Moč oddajnika | V dBm. 0 uporabi največjo moč, dovoljeno v regiji, kar ustreza večini vozlišč | 0 (največ v regiji) |
| Prosojni način | Naredi vozlišče za surov modem LoRa za drug program, kot je meshtasticd. Aplikacija pred vklopom zahteva potrditev, ker sporočanje, položaji, posodobitve vozlišč in oddaljena administracija iz aplikacije medtem ne delujejo. To lahko spremenite samo na vozlišču, s katerim ste povezani; oddaljeno vozlišče, ki ga ima vklopljenega, je prikazano samo za branje, ker oddaljena administracija ne doseže vozlišča v prosojnem načinu. Firmware, ki tega ne podpira, nastavitev ignorira, shranjevanje pa to pove. Glejte [Prosojni način](connections#prosojni-način) | Izključeno |
| Uporabi prednastavitev | Izklopite, če želite **Faktor razprševanja**, **Stopnjo kodiranja** in **Pasovno širino** nastaviti ročno namesto iz modemske prednastavitve | Vklopljeno |

Seznam prednastavitev je tudi filtriran glede na to, kar regija zakonito dovoljuje, zato prednastavitev, dovoljena v eni regiji, ne prikaže v drugi. Ob spremembi regije lahko vaša trenutna prednastavitev postane nezakonita — aplikacija jo popravi sama in preklopi na privzeto prednastavitev regije, namesto da pusti neuporabno nastavitev. Seznam regij je prav tako filtriran glede na to, kaj firmware podpira, zato se regije, dodane v 2.8, prikažejo samo na 2.8 ali novejšem, poleg tiste regije, ki jo vozlišče že ima nastavljeno.

Nekatere regije so dodeljeni pasovi radioamaterjev, katerih prednastavitve lahko uporabljajo samo licencirani operaterji. Na firmwareu 2.8 ali novejšem aplikacija ve, katere regije to so, in zasivi celoten seznam **Prednastavitve**, dokler za vozlišče, ki ga nastavljate, ni vklopljen **Licenciran radioamater (Ham)**; besedilo pod poljem to pove, medtem ko je zasiveno.

### Modemske prednastavitve

Prednastavitve Lite, Narrow, Medium Turbo in Tiny potrebujejo firmware 2.8 ali novejši — aplikacija jih na starejših vozliščih skrije.

Ta tabela uporablja kratka imena. Spustni seznam **Prednastavitve** vsako naniza s polnim imenom, na primer **Long Range - Fast**, **Short Range - Turbo** in **Lite - Slow**.

Vrednosti **Meja SNR** so namenoma negativne. LoRa lahko dekodira signale *pod* ravnjo šuma, zato bolj negativna meja pomeni, da prednastavitev prenese šibkejši, bolj hrupen signal (večji doseg). Za celotno razlago glejte [Kako deluje merilnik signala](signal-meter).

| Prednastavitev | Doseg | Hitrost | Meja SNR | Najboljše za |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kb/s | −7,5 dB | Gosto mestno območje z vidnostjo; podatkovno zahtevne aplikacije |
| Short Fast | ~3 km | 10,9 kb/s | −7,5 dB | Mestne soseske; stavbe nekaj blokov stran |
| Short Slow | ~5 km | 6,25 kb/s | −10 dB | Predmestni kratki doseg; zmerna gostota stavb |
| Medium Fast | ~5 km | 3,52 kb/s | −12,5 dB | Predmestna območja; zmerna gostota stavb |
| Medium Slow | ~8 km | 1,95 kb/s | −15 dB | Predmestje/podeželje; zmeren doseg s počasnejšo hitrostjo |
| Long Turbo | ~10 km | 1,34 kb/s | −17,5 dB | Podoben doseg kot Long Fast, vendar s pasovno širino 500 kHz; hitrejši prenos |
| Long Fast | ~10 km | 1,1 kb/s | −17,5 dB | **Splošna uporaba (privzeto)** — uravnotežen doseg in hitrost |
| Long Moderate | ~20 km | 0,34 kb/s | −17,5 dB | Podeželje z nekaj terena; občasna uporaba |
| Lite Fast | ~5 km | 1,76 kb/s | −12,5 dB | Pas EU 866 MHz SRD (pasovna širina 125 kHz); primerljivo z Medium Fast |
| Lite Slow | ~10 km | 0,98 kb/s | −15 dB | Pas EU 866 MHz SRD (pasovna širina 125 kHz); primerljivo z Long Fast |
| Narrow Fast | ~5 km | 2,28 kb/s | −7,5 dB | Pas EU 868 MHz (pasovna širina 62,5 kHz); izogiba se motnjam drugih naprav |
| Narrow Slow | ~10 km | 1,30 kb/s | −10 dB | Pas EU 868 MHz (pasovna širina 62,5 kHz); primerljivo z Long Fast |
| Medium Turbo | ~5 km | 7,0 kb/s | −12,5 dB | Kot Medium Fast, vendar s pasovno širino 500 kHz; ni dovoljeno v vseh regijah. Potrebuje firmware 2.8 ali novejši |
| Tiny Fast | ~10 km | 0,68 kb/s | −7,5 dB | Radioamaterski pasovi, ki omejujejo zasedeno pasovno širino; te prednastavitve uporabljajo 15,6 kHz. Potrebuje firmware 2.8 ali novejši, radio SX126x ali SX127x in TCXO ±5 ppm ali bolje |
| Tiny Slow | ~20 km | 0,33 kb/s | −10 dB | Enake omejitve pasov kot Tiny Fast, večji doseg. Enake zahteve za firmware, vozlišče in TCXO |
| Long Slow | ~30 km | 0,18 kb/s | −20 dB | Zastarelo. Še vedno izbirno, vendar bo morda odstranjeno v prihodnji izdaji firmwarea |
| Very Long Slow | ~40+ km | 0,09 kb/s | −20 dB | Zastarelo. Firmware 2.6.5 in novejši je ne podpira več |

#### Izbira modemske prednastavitve

Modemska prednastavitev nadzoruje temeljni kompromis med **dosegom** in **hitrostjo prenosa**:

- **Počasnejše prednastavitve** uporabljajo več razprševanja, zato se signali dekodirajo pri šibkejših ravneh signala (nižja meja SNR). To pomeni večji doseg, a manj bajtov na sekundo.
- **Hitrejše prednastavitve** v vsakem prenosu stlačijo več podatkov, vendar za dekodiranje potrebujejo močnejši signal.

**Praktična navodila:**

- **Mestni mesh (veliko vozlišč, kratke razdalje):** Uporabite **Long Fast** (privzeto) ali **Short Fast**. Višja hitrost pomeni manj zasedenosti v zraku, ko veliko vozlišč deli kanal.
- **Podeželski/redki mesh (malo vozlišč, velike razdalje):** Uporabite **Long Moderate**. Doseg je pomembnejši od hitrosti, ko so vozlišča daleč narazen.
- **Skladnost z regulativo EU 866/868 MHz:** Uporabite **Lite Fast**, **Lite Slow**, **Narrow Fast** ali **Narrow Slow** — optimizirane so za pasove EU SRD/868 MHz z ožjimi pasovnimi širinami.
- **Fiksne infrastrukturne povezave:** Uporabite **Short Turbo** ali **Long Turbo** za namenske točka-točka povezave z dobrimi anteneami in vidnostjo.
- **Mešana okolja:** Ostanite pri **Long Fast** — je skupnostni privzeti izbor in zagotavlja združljivost z drugimi na vašem območju.

Vsa vozlišča na istem kanalu morajo uporabljati isto modemsko prednastavitev. Vozlišča z neujemajočimi prednastavitvami ne morejo komunicirati, tudi če delijo isto frekvenco in šifrirni ključ.

Ocene dosega v tabeli [Modemske prednastavitve](#modemske-prednastavitve) predpostavljajo ravan teren in skromne antene. Prednost nadmorske višine (vrh hriba, streha) močno poveča učinkovit doseg. Dobro postavljen Router z Long Fast lahko pogosto prekaša vozlišče na tleh z Long Slow.

## Konfiguracija zaslona

Na **Nastavitve → Konfiguracija naprave → Zaslon**. Te nastavitve nadzorujejo **zaslon vozlišča**, ne zaslona aplikacije.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| 12-urna ura | Prikaže uro vozlišča v 12-urnem namesto 24-urnem zapisu | Izključeno |
| Vedno kaži proti severu | Prikazano samo za vozlišče z firmwareom, starejšim od 2.7.1, ali medtem ko je nastavitev še vklopljena. Firmware 2.7.1 in novejši jo ignorira: slog kompasa se izbere na vozlišču, v meniju **Kompas** | Izključeno |
| Krepka glava | Besedilo glave zaslona nariše krepko | Izključeno |
| Interval karuzele | Kako pogosto se vozlišče samo premakne na naslednji zaslon: **Nedoločeno** (nikoli) ali od 15 sekund do 15 minut | Nedoločeno |
| Usmerjenost kompasa | Zamik vrtenja za kompasovo rožo: **0°**, **90°**, **180°** ali **270°**, vsak z varianto **Obrnjeno** | 0° |
| Način zaslona | Postavitev zaslona: **Privzeta postavitev 128x64**, **Optimizirano za 2-barvne zaslone**, **Obrnjena zgornja vrstica za 2-barvne zaslone** ali **Barvni zasloni TFT** | Privzeto, ali barvno na vozliščih z barvnim zaslonom |
| Enote zaslona | **Metrične** ali **Imperialne** enote na zaslonu vozlišča | Metrične |
| Obrni zaslon | Obrne zaslon za obrnjeno montažo | Izključeno |
| Dolga imena vozlišč | Prikaže polna imena vozlišč na zaslonu vozlišča namesto kratkih imen. Prikazano za firmware 2.7.13 in novejši | Izključeno |
| Mehurčki sporočil | Sporočila na zaslonu vozlišča nariše kot mehurčke. Prikazano za firmware 2.7.19 in novejši | Vklopljeno za barvni zaslon, širok 200 slikovnih pik ali več, sicer izključeno |
| Vrsta OLED | Preglasi samodejno zaznavanje OLED: **Samodejno zaznaj**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** ali **SH1107 zasukan** | Samodejno zaznaj |
| Zaslon vklopljen za | Kako dolgo zaslon ostane osvetljen po pritisku gumba ali prejetem sporočilu: od 15 sekund do 1 ure, ali **Vedno vklopljen** | 10 minut |
| Prebudi zaslon ob dotiku ali gibanju | Osvetli zaslon, ko se vozlišče dotakne ali premakne. Potreben je pospeškomer | Izključeno |

## Konfiguracija položaja

Na **Nastavitve → Konfiguracija naprave → Položaj**. Te nastavitve določajo, od kod pride položaj vozlišča in kako pogosto se deli.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Interval oddajanja | Najdaljši čas, ko vozlišče ne oddaja svojega položaja: **Nedoločeno** ali od 1 minute do 72 ur | 1 ura |
| Fiksni položaj | Oddaja ročno vneseno **zemljepisno širino**, **dolžino** in **nadmorsko višino** namesto sprotnega GPS fiksa. **Nastavi z lokacije te naprave** jih izpolni iz telefona ali brskalnika, na katerem teče aplikacija. V Androidu, kadar aplikacija nima dostopa do natančne lokacije, najprej zaprosi zanj, vi pa izberete natančno ali približno. Gumb za nastavitev stalnega položaja z vaše lokacije zdaj deluje tudi v računalniku. | Izključeno |
| GPS Enable GPIO / GPS Receive GPIO / GPS Transmit GPIO | Napredno: zatiči, na katere je povezan dodatni GPS modul. Skriti na ploščah, katerih proizvajalec je GPS že povezal, razen če zatič že ima vrednost | 0 |
| Način GPS | **Omogočeno**, **Onemogočeno** ali **Ni prisoten**. Skrito, medtem ko je **Fiksni položaj** vklopljen | Odvisno od strojne opreme |
| Najmanjša razdalja | V metrih. Ob vklopljenem **Pametnem položaju** je to, kako daleč se morate premakniti, preden se oddaja šteje | 100 m |
| Najkrajši interval | Ob vklopljenem **Pametnem položaju** najkrajši presledek med oddajami, ko je razdalja dosežena | 5 minut |
| Zastavice položaja | Skupina potrditvenih polj, ki izberejo, katera polja potujejo skupaj s položajem, na primer nadmorska višina, njen referenčni sistem in natančnost, vidni sateliti in časovni žig | **Nadmorska višina**, **Nadmorska višina je srednja morska gladina**, **Hitrost vozila**, **Smer vozila**, **DOP**, **Število satelitov** |
| Pametni položaj | Oddaja glede na premikanje in ne samo na uro | Vklopljeno |
| Interval posodabljanja | Kako pogosto vozlišče zahteva GPS fiks. Skrito, medtem ko je **Fiksni položaj** vklopljen | 2 minuti |

## Konfiguracija napajanja

Na **Nastavitve → Konfiguracija naprave → Napajanje**. Te nastavitve menjajo življenjsko dobo baterije za razpoložljivost.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Ročni popravek ADC množitelja | Vklopi ročni popravek branj napetosti baterije | Izključeno |
| ADC preglasitev | Sam korekcijski faktor, prikazan samo, ko je preglasitev vklopljena | — |
| Naslov I2C za Battery INA_2XX | Naslov zunanjega senzorja moči serije INA, če je nameščen | 0 |
| Najkrajši čas budnosti | Najkrajši čas, ko vozlišče ostane budno, ko se prebudi | 10 sekund |
| Varčevanje z energijo | Spi kolikor se da. Pri vlogah Tracker in Sensor to vključuje tudi radio LoRa. Ni primerno za vozlišče, ki ga uporabljate z aplikacijo, ali za vozlišče brez uporabniškega gumba | Izključeno |
| Izklop ob izgubi napajanja | Kako dolgo po odstranitvi zunanjega napajanja se vozlišče izklopi. **Nedoločeno** to onemogoči, vrednosti pod 30 sekund pa se dvignejo na 30 | Nedoločeno |
| Trajanje globokega spanja | Kako dolgo traja najglobje stanje spanja | — |
| Čakaj na trajanje Bluetootha | Kako dolgo čaka na povezavo telefona, preden zaspi | 1 minuta |

## Konfiguracija omrežja

Na **Nastavitve → Konfiguracija naprave → Omrežje**, na vozliščih z Wi-Fi ali Ethernetom. Ko je vozlišče v omrežju, kartica **Trenutne povezave:** na vrhu prikaže njegov **IP Wi-Fi:** ali **IP Ethernet:**.

> ⚠️ **Opozorilo:** Vklop **Wi-Fi omogočen** ali **Ethernet omogočen** prekine Bluetooth povezavo med vašim telefonom in vozliščem. Nato se ponovno povežite prek omrežja na zaslonu [Povezave](connections) ali izklopite Wi-Fi na zaslonu samega vozlišča ali prek USB. Shranjevanje tega zaslona vedno tudi znova zažene vozlišče.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Način naslova | **DHCP** ali **Statičen** s štirimi polji naslova, ki sledijo | DHCP |
| Ethernet omogočen | Uporabi žično povezavo. Prikazano samo na strojni opremi, ki ima Ethernet | Izključeno |
| IP / Prehod / Podomrežje / DNS | Statični naslov, prikazan samo, ko je **Način naslova** **Statičen** | — |
| Strežnik NTP | Strežnik za sinhronizacijo časa | `meshtastic.pool.ntp.org` |
| Geslo | Geslo omrežja. Prikaže se, ko je **Wi-Fi omogočen** vklopljen | — |
| Strežnik Rsyslog | Strežnik za oddaljeno beleženje | — |
| SSID | Ime omrežja, s katerim se povežete. Prikaže se, ko je **Wi-Fi omogočen** vklopljen. **Izberite Wi-Fi omrežje s seznama** prikaže omrežja 2,4 GHz okoli telefona ali računalnika (trenutno omrežje je na vrhu, ključavnica označuje omrežja z geslom). Ko izberete omrežje z geslom, se odpre ločeno okno, ki ga zahteva, in ko tapnete **Poveži**, radio dobi omrežje in geslo takoj ter se pridruži (kot **Pošlji**); omrežje brez gesla se poveže takoj. Aplikacija nikoli ne bere shranjenih gesel telefona. **Skeniraj Wi-Fi QR kodo** ga izpolni, skupaj z **Geslo**, iz standardne Wi-Fi QR kode; na Androidu enako izpolni, če med odprtim tem zaslonom telefon držite ob Wi-Fi NFC oznako, aplikacija pa ponudi odpiranje sistemskih nastavitev, če je NFC izklopljen | — |
| Oddajanje UDP | Deli mesh promet z drugimi vozlišči v lokalnem omrežju | Izključeno |
| Wi-Fi omogočen | Poveže vozlišče z Wi-Fi | Izključeno |

![Konfiguracija omrežja z vnesenim statičnim naslovom IPv4](../../assets/screenshots/settings_ipv4_field.png)

## Konfiguracija Bluetootha

Na **Nastavitve → Konfiguracija naprave → Bluetooth**, na vozliščih z Bluetoothom.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Bluetooth omogočen | Vklopi ali izklopi Bluetooth vozlišča | Vklopljeno, razen na nekaterih vozliščih z barvnim zaslonom |
| Fiksna PIN koda | PIN koda za seznanjanje, uporabljena z **Fiksni PIN**. Mora imeti šest števk od 100000 do 999999, zato vodilna ničla ni dovoljena. Polje postane rdeče in **Shrani** ostane onemogočen, ko PIN uredite v neveljavnega, ali ko je **Način seznanjanja** **Fiksni PIN** in je PIN neveljaven | 123456 |
| Način seznanjanja | **Naključni PIN**, **Fiksni PIN** ali **Brez PIN-a (Just Works)** | **Naključni PIN** na vozliščih z zaslonom, **Fiksni PIN** na vozliščih brez njega |

## Konfiguracija varnosti

Na **Nastavitve → Varnost**. Zaslon je razdeljen na kartice: **Verodostojnost paketov**, **Ključ za neposredna sporočila** (par ključev vašega vozlišča), **Administratorski ključi**, **Dnevniki** in **Administracija**.

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| Administratorski ključ | Javni ključi, ki smejo oddaljeno administrirati to vozlišče, do trije | Brez |
| Varnostne kopije ključev | Shrani šifrirano varnostno kopijo ključev vozlišča na ta telefon. Samo za vaše vozlišče in ne v namizni aplikaciji | — |
| Dnevniki za odpravljanje napak | Izpisuje dnevnik za odpravljanje napak v živo prek serijskega vmesnika ter prikazuje in izvaža dnevnike vozlišč, očiščene položajev, prek Bluetootha | Izključeno |
| Izbriši varnostno kopijo ključev | Odstrani shranjeno varnostno kopijo ključev s tega telefona | — |
| Upravljana naprava | Zaklene celoten seznam Konfiguracija, ne le kanalov — vsaka nastavitev na vozlišču postane samo za branje in lahko karkoli spremeni samo skrbnik. Izbirno šele, ko **Administratorski ključ** vsebuje 32-bajtni ključ, shranjevanje brez nobenega 32-bajtnega administratorskega ključa pa to izklopi. Aplikacija preverja samo dolžino, zato pred vklopom potrdite, da naprava skrbnika hrani ustrezni zasebni ključ. Če se izgubijo vsi administratorski ključi, je edina rešitev izbris vozlišča prek [Web Flasherja](https://flasher.meshtastic.org) | Izključeno |
| Zasebni ključ | Zasebni ključ vašega vozlišča (ravnajte varno). Pri ogledu drugega vozlišča prek oddaljene administracije je zabrisan, ker ga firmware ne pošlje | Ustvari vozlišče |
| Raven zaščite | Kako se obravnavajo nepodpisani paketi: **Strogo — Zahtevaj overitev**, **Uravnoteženo — Raje overjeno** ali **Združljivo — Sprejmi nepodpisano**. Potrebuje firmware, ki podpira podpisovanje paketov; **Strogo** zahteva potrditev | Združljivo |
| Javni ključ | Javni ključ vašega vozlišča (samo za branje) | Izpeljan iz zasebnega ključa |
| Ponovno ustvari zasebni ključ | Ustvari nov par ključev za to vozlišče, za potrditvenim oknom. Vsak sovrstnik, ki je poznal vaš stari ključ, se mora naučiti novega | — |
| Obnovi ključe | Zapiše varnostno kopirane ključe nazaj v vozlišče (na voljo, ko varnostna kopija obstaja) | — |
| Serijska konzola | Serijska konzola prek Stream API | Vklopljeno |

### Način zaklepanja

Zaklepanje šifrira shrambo naprave in za vsako povezavo zahteva geslo. Potrebuje podporni firmware; vrstica se sicer ne prikaže.

> ⚠️ **Opozorilo:** Obnovitve gesla ni. Če ga izgubite, je edini način, da ga vrnete, izbris naprave,
> kar uniči njene ključe, kanale in nastavitve.

Ob vklopu morate nastaviti in potrditi geslo ter potrditi, da **zaklene vmesnik za odpravljanje napak (SWD) na strojni opremi, kjer zaklep začne veljati**. Ta del iz aplikacije ni povrnljiv. Če zaklepanje kasneje izklopite, se shramba dešifrira in naprava se znova zažene, vendar vmesnik ostane zaklenjen. Ponovno odprtje zahteva popolni izbris čipa z orodjem za odpravljanje napak, kar uniči vse na napravi.

Poleg gesla nastavite meje, ki sejo samodejno končajo:

| Polje | Kaj stori |
|---|---|
| Preostali zagoni | Koliko zagonov naprave odklenjeno stanje preživi. Začne se pri 50 |
| Ure do poteka | Življenjska doba odklenjenega stanja po stenski uri |
| Omejitev seje (minute) | Omejitev odklenjenega stanja na čas delovanja v posameznem zagonu. 0, privzeto, pomeni brez omejitve |

Ko je aktivno, vrstica prikaže *Aktivno — shramba šifrirana, ta povezava overjena*, ko je odklenjeno, ali *Aktivno — vnesite geslo, da odklenete to povezavo*, ko ni. **Zakleni zdaj** takoj konča trenutno sejo. Ponavljajoča se napačna gesla so omejena s čakanjem, preden lahko poskusite znova.

## Sorodne teme

- [Nastavitve — Moduli in administracija](settings-module-admin) — neobvezni moduli funkcij in administracija naprave
- [Merilnik signala](signal-meter) — kako modemske prednastavitve vplivajo na pragove kakovosti signala
- [Konfiguracija LoRa](https://meshtastic.org/docs/configuration/radio/lora) — podrobna referenca LoRa nastavitev na meshtastic.org
- [Začetna konfiguracija](https://meshtastic.org/docs/getting-started/initial-config) — vodnik za nastavitev regije na meshtastic.org
