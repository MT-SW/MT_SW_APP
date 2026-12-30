---
title: MQTT
parent: Uporabniški priročnik
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT poveže vašo mesh mrežo z internetom in omogoča komunikacijo na razdalje, ki presegajo doseg radia.

## Pregled

Modul MQTT poveže vaše vozlišče z MQTT posrednikom, kar omogoča:
- Da sporočila dosežejo vozlišča na drugih fizičnih meshih prek interneta
- Povezovanje z sistemi za domačo avtomatizacijo in nadzor
- Objavo položajev vozlišč na javnem mesh zemljevidu
- Lastne podatkovne tokove za beleženje in opozarjanje

## Kako deluje

```text
[Vaše vozlišče] → Radio → [Prehajalno vozlišče z Wi-Fi] → MQTT posrednik → [Oddaljeni prehajalnik] → Radio → [Oddaljeno vozlišče]
```

Prehajalno vozlišče z dostopom do interneta (Wi-Fi ali Ethernet) objavlja sporočila mesh mreže v temo MQTT. Oddaljeni prehajalniki, naročeni na isto temo, ta sporočila vnesejo v svojo lokalno mesh mrežo.

## Nastavitve

### Vklop MQTT

1. Pojdite na **Nastavitve → Konfiguracija modulov → MQTT**.
2. Vklopite **MQTT omogočen**.
3. Nastavite povezavo s posrednikom:

| Nastavitev | Opis | Privzeto |
|---------|-------------|---------|
| **Naslov** | Ime gostitelja MQTT posrednika. Prazno pomeni javni posrednik | mqtt.meshtastic.org |
| **Uporabniško ime** | Overitev pri posredniku | meshdev |
| **Geslo** | Overitev pri posredniku | large4cats |
| **Šifriranje omogočeno** | Objavljeni paketi so še vedno šifrirani s ključem kanala | Omogočeno |
| **Izhod JSON omogočen** | Prikazano samo za vozlišče s firmwareom, starejšim od 2.8, ali medtem ko je nastavitev še vklopljena. Glejte [Oblike sporočil](#oblike-sporočil) | Onemogočeno |
| **TLS omogočen** | Varna povezava s posrednikom | Onemogočeno |
| **Korenska tema** | Osnovna tema za sporočila. Sprejete so črke vseh pisav. Prazno polje uporabi privzeto vrednost firmwarea | `msh`, ki ga vozlišče prepiše v `msh/<REGION>`, ko nastavite regijo, medtem ko uporablja javni posrednik |
| **Posrednik MQTT odjemalca** | Posreduje MQTT prek povezane aplikacije | Onemogočeno |
| **Poročanje na zemljevid** | Pošlje položaj na javni zemljevid | Onemogočeno |

Korenska tema, ki bi jo vozlišče zavrnilo, obarva polje rdeče in blokira **Shrani**: presledki ali kontrolni znaki, `+` ali `#`, končna poševnica, dve poševnici zapored ali zadnji segment `2`. Polje sprejme največ 31 bajtov (æ, ø in å štejejo za dva) in ignorira vtipkano preko tega.

### Stanje povezave in preizkus povezave

Na vrhu zaslona z nastavitvami MQTT je prikazano stanje posrednika, ki ga ta aplikacija upravlja:
**Povezano**, **Povezovanje …**, **Ponovno povezovanje …**, **Ni povezano** ali **Neaktivno**. Prikaže **Neaktivno** vedno, kadar aplikacija ne posreduje, vključno z običajnim primerom, ko vozlišče doseže posrednika prek lastnega Wi-Fi ali Etherneta. Lastna povezava vozlišča s posrednikom tukaj ni prikazana.

Kadar posrednik sprejme povezavo, vendar zavrne naročnino, stanje navede zavrnjene teme in razlog posrednika: *Povezano, vendar je posrednik zavrnil vse teme*, kadar ni bila odobrena nobena, ali *Povezano, vendar je posrednik zavrnil*, ki mu sledijo teme, kadar so bile odobrene samo nekatere. Običajni vzrok je seznam nadzora dostopa posrednika.

**Preizkusi povezavo** preveri posrednika, preden nastavitve shranite v vozlišče, in loči načine odpovedi: ime gostitelja se ne razreši, TCP povezava je zavrnjena, TLS ne uspe, poteče čas poskusa ali posrednik zavrne vaše poverilnice z razlogom.

Na namizju posrednik, katerega potrdilo prihaja iz zasebnega overitelja potrdil, deluje, ko operacijski sistem temu overitelju zaupa. Po dodajanju overitelja znova zaženite aplikacijo.

V spletni aplikaciji brskalnik doseže posrednika samo prek WebSocketa. Z golim naslovom posrednika, vključno s privzetim `mqtt.meshtastic.org`, se **Preizkusi povezavo** in **Najdi teme v bližini** ustavita s sporočilom »Brskalnik doseže MQTT samo prek WebSocketa. Naslov posrednika nastavite na njegov URL wss://.«, prav tako pa stanje, ko ima **Posrednik MQTT odjemalca** aplikacijo kot posrednika; brez tega stanje ostane **Neaktivno**. To velja samo za to, kar se povezuje aplikacija; posredovanje vozlišča prek lastnega Wi-Fi ni prizadeto.

### Najdi teme v bližini

Regijska tema (`msh/US`) nosi vse prehajalnike v regiji. **Najdi teme v bližini**, pod poljem korenske teme, posluša posrednika eno minuto in izpiše ožje korenske teme, ki se uporabljajo okoli vas, s številom vozlišč, slišanih na vsaki.

- **V bližini** najprej izpiše regijo, nato državo, kadar jo posrednik prikazuje kot uporabljano (`msh/EU_868/DE`), nato vašo zvezno državo ali pokrajino in mesto, poimenovano iz položaja vozlišča ali, če ga ni, iz lokacije telefona ali računalnika, ki ga uporabljate. Imena krajev prihajajo iz geokodirnika te naprave, kjer ga ima (Android), ki jih lahko poišče na spletu; sama lokacija nikoli ne doseže posrednika. Skupnostne korenske teme, katerih imena ne povedo, kje so (`msh/US/DMV`), sledijo, kadar strežejo vaše območje, iz imenika, ki ga aplikacija osveži iz Meshtastic API-ja.
- **Aktivne teme** izpiše vsako drugo slišano korensko temo. Korenske teme vašega okraja ali mesta so na vrhu, sledijo jim teme v sosednjih zveznih državah, nato ostale.
- **Lastna tema** sprejme vsako korensko temo, ki jo vozlišče sprejme: do 31 bajtov (črke, kot so æ, ø in å, štejejo za dva), brez končne poševnice, brez `+` ali `#`. Predlogi ohranijo črke vašega kraja, zato je korenska tema, kot je `msh/EU_868/NO/Østlandet`, ponujena in shranjena tako, kot je napisana.

Iskalnik samo naroča in ničesar ne objavlja. Izbrana tema napolni polje korenske teme, vozlišče pa do shranjevanja ne prejme ničesar. Potrebna je nastavljena LoRa regija. Brez lokacije ali na namizju še vedno izpiše regijo in vsako korensko temo, ki jo sliši.

### Posrednik MQTT v tej aplikaciji

Če vaše vozlišče nima lastnega dostopa do interneta, lahko kot prehod MQTT uporabi to aplikacijo. Vklopite **MQTT omogočen** in **Posrednik MQTT odjemalca** v konfiguraciji modula. Aplikacija nato posreduje promet MQTT med vozliščem in posrednikom prek internetne povezave vašega telefona ali računalnika.

Stikalo **MQTT posrednik v tej aplikaciji** na vrhu zaslona z nastavitvami MQTT pokaže, ali ta posrednik teče, in ga lahko takoj izklopite (ali znova zaženete), brez urejanja in ponovnega shranjevanja nastavitev MQTT vozlišča. Korenska tema, ki vsebuje `+` ali `#`, ustavi posrednika s sporočilom **MQTT ustavljen: korenska tema vsebuje + ali #. Odstranite jo v nastavitvah MQTT.** Odstranite znak, shranite nastavitve MQTT in posrednika znova vklopite, ko se vozlišče ponovno poveže.

Na Androidu aplikacija drži telefon budnega, dokler je rele povezan z brokerjem, zato sporočila še naprej prenašajo tudi pri ugasnjenem zaslonu. To porabi več baterije. Izklopite stikalo, kadar rele ne potrebujete.

### Privzeti javni posrednik

Skupnost vzdržuje javni posrednik na `mqtt.meshtastic.org`. Namenjen je splošni uporabi in preizkušanju.

Kadar ta aplikacija posreduje MQTT za vozlišče, se povezave s tem posrednikom vedno uporabljajo prek TLS na vratih 8883, tudi če je **TLS omogočen** izklopljen. To nadgradnjo izvaja aplikacija sama, stikalo pa to navaja. Vozlišče, ki doseže posrednika prek lastnega Wi-Fi ali Etherneta, ničesar ne vsiljuje: uporablja **TLS omogočen**, kot je shranjen, zato ga vklopite sami, sicer se vozlišče poveže nešifrirano na vratih 1883. Za vsakega drugega posrednika stikalo v obeh primerih odloči samo. Vrata, zapisana v naslovu, kot v `broker.example.com:8884`, se ohranijo; brez njih TLS uporablja vrata 8883, navadne povezave pa 1883.

> 🔒 **Zasebnost:** Sporočila na javnem posredniku lahko bere vsak, ki je naročen. Za zasebna sporočila vedno uporabite šifriranje kanala.

### Zasebni posrednik

Za boljšo zasebnost in nadzor lahko zaženete svoj MQTT posrednik:
- Mosquitto (lahek, odprtokoden)
- HiveMQ
- EMQX

Vozlišče nastavite tako, da kaže na vaš zasebni posrednik, z ustreznimi poverilnicami.

## Poročanje na zemljevid

Ko je **Poročanje na zemljevid** vklopljeno, vaše vozlišče občasno objavi poročilo o zemljevidu posredniku. Poročilo gre ven nešifrirano, ne glede na to, kateri ključi so na vaših kanalih, in vsebuje ID vozlišča, dolgo in kratko ime, približen položaj, model strojne opreme, vlogo, različico firmwarea, regijo LoRa, modemsko prednastavitev in ime primarnega kanala.

Ko to vklopite, se odpre kartica soglasja. Vklopite **Soglašam.** in izberite **Interval objave na zemljevid** od ene ure ali več — zaslon ne shrani, dokler tega ne storite. Drsnik brez lastne oznake nastavi natančnost položaja od 12 do 15, aplikacija pa rezultirajočo natančnost prikaže kot razdaljo ±, tako da lahko objavite približen, ne natančen položaj.

Poročila se prikažejo na [meshmap.net](https://meshmap.net) in podobnih skupnostnih storitvah zemljevidov.

> 🔒 **Zasebnost:** Poročilo o zemljevidu lahko bere vsak, ki je naročen na posrednika. Če ne želite objaviti svojega približnega položaja, pustite **Poročanje na zemljevid** izklopljeno.

## Navzgor proti navzdol

| Smer | Opis |
|-----------|-------------|
| **Navzgor** | Sporočila iz mesh mreže → MQTT posrednik |
| **Navzdol** | Sporočila iz MQTT posrednika → mesh mreža |

Navzgor in navzdol sta nastavitvi po kanalih, ne nastavitvi modula MQTT. Odprite **Nastavitve → Kanali**, tapnite kanal in uporabite **MQTT navzgor omogočen** in **MQTT navzdol omogočen**. Vsak kanal, ki ga želite premostiti navzven, mora imeti vklopljeno navzgor, vsak kanal, v katerega želite vnesti promet MQTT, pa navzdol.

## Oblike sporočil

Prehajalniki objavljajo pakete kot binarne mesh protobufe v temi `/2/e/`, to je tisto, ki ga uporablja premoščanje mesh mreže med vozlišči.

Firmware 2.7 in starejši lahko objavlja tudi človeku berljiv JSON v temi `/2/json/` za porabnike zunaj mesh mreže, na primer nadzorne plošče in domačo avtomatizacijo, kadar je `json_enabled` vklopljen. Firmware 2.8 je podporo za JSON odstranil in polje ignorira. Aplikacija prikaže **Izhod JSON omogočen** samo za vozlišče s starejšim firmwareom ali medtem ko je nastavitev še vklopljena; medtem ko je vklopljena, se posrednik MQTT v aplikaciji naroča tudi na temo `/2/json/` in dekodira te podatke.

## Šifriranje in zasebnost

Razumevanje plastnega modela šifriranja:

1. **Šifriranje kanala** se zgodi v mesh mreži *pred* MQTT. Če ima vaš kanal PSK, je MQTT podatkovni del že šifriran — posrednik in vsi naročniki vidijo samo šifrirano besedilo.
2. **Šifriranje omogočeno** (nastavitev modula) odloči, katera kopija paketa jo prehajalnik objavi — to ni dodatna plast. Če je vklopljeno, posrednik prejme paket, še vedno šifriran z vašim ključem kanala. Če je izklopljeno, prehajalnik objavi dešifriran paket, zato lahko vsak, ki je naročen na temo, bere vaša sporočila v čistem besedilu. Izklopite samo takrat, ko ste lastnik posrednika in želite navadne podatke za nadzorno ploščo.
3. **TLS** šifrira TCP povezavo do samega posrednika in preprečuje prisluškovanje na omrežni ravni.

> 🔒 **Varnost:** Privzeti javni kanal ima znan ključ. Sporočila na privzetem kanalu, poslana prek MQTT, so dejansko **nešifrirana** — vsak jih lahko dekodira. Za zasebna sporočila vedno uporabite lastni PSK.

## Priporočene prakse

- Uporabite šifriranje na ravni kanala (PSK) na kanalih, ki se premoščajo na MQTT
- Ne vklapljajte MQTT na vozlišču brez lastnega dostopa do interneta, razen če je **Posrednik MQTT odjemalca** vklopljen (vozlišče čaka na sporočila, ki jih ne more poslati, in porablja pomnilnik)
- Za občutljive namestitve uporabite zasebni posrednik
- Pazite na čas v zraku, ko prenašate sporočila iz zaposlenih MQTT tem navzdol — vsako sporočilo, poslano navzdol, porabi čas v zraku na vaši lokalni mesh mreži
- Razmislite o vklopu samo navzgor, če želite mesh mrežo le spremljati na daljavo, brez vnašanja sporočil nazaj

## Odpravljanje težav

### MQTT se ne povezuje

- **Preverite Wi-Fi** — prehajalno vozlišče mora imeti aktivno internetno povezavo (Wi-Fi ali Ethernet). MQTT ne deluje prek same radijske povezave LoRa.
- **Preverite poverilnice** — ob napačnih poverilnicah večina posrednikov odpove tiho — dvakrat preverite presledke na koncu.
- **Požarni zid** — vrata 1883 (MQTT) ali 8883 (MQTT prek TLS) morajo biti dosegljiva. Nekatera omrežja dovoljujejo samo spletni promet (vrata 80 in 443).
- **Razreševanje imen DNS** — če uporabljate lastno ime gostitelja posrednika, preverite, ali vozlišče lahko razreši ime. Poskusite neposredno z IP naslovom posrednika.

### Sporočila se ne premoščajo

- **Preverite nastavitve navzgor/navzdol** — če je vklopljeno samo navzgor, sporočila tečejo od mesh mreže do MQTT, ne pa nazaj. Na sprejemnem prehajalniku vklopite navzdol.
- **Neujemanje kanalov** — oba prehajalnika morata deliti isti kanal z istim PSK. Neujemanje pomeni, da so sporočila šifrirana z različnimi ključi in se prikažejo kot nesmisel.
- **Neujemanje tem** — oba prehajalnika morata uporabljati točno isto korensko temo. Na javnem posredniku nastavitev regije prepiše privzeto korensko temo v `msh/<REGION>` (na primer `msh/US`), zato se prehajalniki v različnih regijah ne srečajo, dokler obema ne daste iste eksplicitne korenske teme. Firmware 2.8.0 in starejši prav tako prepišeta korensko temo, ki se začne z `msh`, na zasebnem posredniku.
- **Ignoriraj MQTT je vklopljeno** — v regiji z omejitvijo cikla zasedenosti vozlišče ob nastavitvi regije vklopi **Ignoriraj MQTT** (nastavitve LoRa, **Napredno**) in nato zavrže vsak paket, ki je do njega prišel prek MQTT. Izklopite ga na sprejemnih vozliščih, ne samo na prehajalniku.
- **V redu za MQTT je izklopljeno** — na javnem posredniku prehajalnik navzgor posreduje pakete drugih vozlišč samo takrat, ko ima pošiljajoče vozlišče vklopljeno **V redu za MQTT** (nastavitve LoRa, **Napredno**). Vaš lastni promet se premosti vedno; promet vaših sosedov se ne, dokler se tudi oni ne odločijo za to.

## Sorodne teme

- [Nastavitve — Moduli in administracija](settings-module-admin) — referenca konfiguracije modula MQTT
- [Sporočila in kanali](messages-and-channels) — šifriranje kanala in nastavitev PSK
- [Vodnik za integracijo MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — podrobna dokumentacija MQTT na meshtastic.org
