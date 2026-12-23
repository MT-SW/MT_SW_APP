---
title: Lokalno odkrivanje mesha
parent: Uporabniški priročnik
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Lokalno odkrivanje mesha

Orodja za odkrivanje vam pomagajo razumeti, **kako** je vaš mesh omrežje povezano — katera vozlišča se slišijo med seboj, katere poti uporabljajo sporočila in kje so ozka grla ali šibke povezave.

Aplikacija ponuja dva dopolnjujoča se pristopa:

- **Lokalno odkrivanje mesha (skener)** — samodejni način, ki povezano vozlišče zaporedno preklaplja med različnimi prednastavitvami LoRa, posluša na vsaki in razvrsti, katera prednastavitev najbolje deluje na vaši lokaciji.
- **Ročno raziskovanje** — traceroute, podatki o sosedih in seznam vozlišč, ki jih lahko uporabite kadar koli za preiskavo določenih poti in topologije.

## Lokalno odkrivanje mesha (skener)

Lokalno odkrivanje mesha je namenski način skeniranja, ki vam pomaga najti najboljšo prednastavitev modema LoRa za vašo lokacijo in videti, katera vozlišča so aktivna na vsaki prednastavitvi. Povezano vozlišče preklaplja med eno ali več prednastavitvami, ki jih izberete, na vsaki prisluhne določen čas, da zbere pakete, nato pa rezultate analizira in razvrsti.

Povežite vozlišče in nato odprite **Nastavitve → Napredno → Lokalno odkrivanje mesha**. Na Androidu se razdelek **Napredno** prikaže samo za lokalno povezano vozlišče, nikoli prek oddaljenega skrbništva, in ostane zatemnjen, dokler aplikacija ne konča branja konfiguracije vozlišča. Na upravljani napravi so njegovi vnosi onemogočeni, razen **Odpravljanje napak**, ki bere dnevnike aplikacije in ostane na voljo. Na računalniku ima Lokalno odkrivanje mesha svoj vnos na zaslonu Nastavitve, brez takšne omejitve.

Odkrivanje med skeniranjem spremeni nastavitve LoRa vašega vozlišča, nato pa ob koncu obnovi prvotno konfiguracijo.

Vsaka prednastavitev se skenira na javnem mesh omrežju: privzeta frekvenčna reža za to prednastavitev, dekodirana s privzetim javnim kanalom. Če vaše vozlišče uporablja prilagojeno frekvenčno režo, skeniranje uporabi privzeto režo in ob koncu vrne vašo. Če ima vaš primarni kanal prilagojeno ime ali ključ, skeniranje pred prvo spremembo prednastavitve preklopi nanj privzeti javni kanal in ob koncu skeniranja vrne vaš kanal — ne glede na to, ali se skeniranje zaključi, ga ustavite ali ne uspe. Spremembe kanala vozlišča ne ponovno zaženejo, zato se to zgodi takoj na začetku in na koncu skeniranja.

### Nastavitev skeniranja

Pred zagonom nastavite te kontrolnike:

| Kontrolnik | Opis |
|------------|------|
| **Prednastavitve LoRa** | Izberite eno ali več prednastavitev za skeniranje. Odkrivanje se zaporedno zadrži na vsaki izbrani prednastavitvi. |
| **Čas poslušanja** | Čas poslušanja na vsaki prednastavitvi. Izberete lahko med 1, 5, 15, 30, 45, 60, 90, 120 ali 180 minutami. Daljši čas poslušanja zbere več paketov in daje jasnejšo sliko, vendar traja dlje. |
| **Zaslon ostane prižgan** | Ohrani zaslon prižgan med skeniranjem. Samo skeniranje drži budilno zaklepanje procesorja za celoten čas delovanja in objavi obvestilo **Skeniranje prednastavitev LoRa…**, tako da zbira podatke tudi z ugasnjenim zaslonom ali v ozadju. |

Gumb **Začni skeniranje** ostane onemogočen — z razlago, zakaj — dokler skeniranje ne more teči. Pogosti razlogi za onemogočenost:

- Vozlišče **ni povezano**.
- Za skeniranje **ni izbrana nobena prednastavitev**.
- Izbrana prednastavitev uporablja **2,4 GHz**, ki je vaša strojna oprema ne podpira.

### Sprotni napredek

Med skeniranjem odkrivanje prikazuje trenutno fazo:

| Faza | Kaj se dogaja |
|------|---------------|
| **Priprava skeniranja** | Shranjevanje trenutne konfiguracije LoRa in primarnega kanala ter priprava na skeniranje. |
| **Preklop na \<prednastavitev\>** | Preklop vozlišča na naslednjo prednastavitev za preizkus. |
| **Ponovna povezava na \<prednastavitev\>** | Ponovna vzpostavitev povezave po spremembi prednastavitve. |
| **Poslušanje na \<prednastavitvi\>** | Poslušanje na trenutni prednastavitvi za zbiranje paketov, s štetjem do naslednjega koraka. |
| **Analiziranje rezultatov** | Obdelava zbranih paketov in razvrščanje prednastavitev. |
| **Obnavljanje domače prednastavitve** | Vrnitev vaše prvotne konfiguracije LoRa. |
| **Preklicevanje skeniranja** | Tapnili ste **Ustavi skeniranje**; delni rezultati se shranijo, preden se vrne prvotna prednastavitev. |
| **Skeniranje ni uspelo: \<razlog\>** | Skeniranje ni moglo nadaljevati — najpogosteje zato, ker se vozlišče po spremembi prednastavitve ni vrnilo v minuti. Doslej zbrani rezultati se shranijo, prvotna prednastavitev pa se samodejno obnovi. |

![Odštevanje poslušanja, ki prikazuje preostali čas na trenutni prednastavitvi](../../assets/screenshots/discovery_dwell_progress.png)

Če je skeniranje prekinjeno — aplikacija se zapre ali vozlišče odide —, aplikacija ob naslednji ponovni povezavi s tem vozliščem obnovi vašo prvotno prednastavitev in primarni kanal ter vas o tem obvesti. Ponovno povežite isto vozlišče, da se to zgodi; dokler to ne storite, vozlišče ostane na prednastavitvi in kanalu, na katerih ga je pustilo skeniranje.

### Branje rezultatov

Ko se skeniranje zaključi, odkrivanje prikaže kartico rezultatov za vsako preizkušeno prednastavitev ter skupni povzetek.

![Kartica rezultatov za prednastavitev z razvrstitvijo in zbranimi meritvami](../../assets/screenshots/discovery_preset_result.png)

Meritve vključujejo:

| Meritev | Kaj pove |
|---------|----------|
| RF zdravje | Splošna kakovost radijskega okolja na tej prednastavitvi. |
| Zasedenost kanala | Kako zaposlen je bil eter med poslušanjem. |
| Zasedenost etra | Opažen čas oddajanja. |
| Neposredna in posredovana vozlišča | Koliko mesh vozlišč je bilo slišanih neposredno in koliko prek posrednika. |
| Slabi / podvojeni paketi | Števila pokvarjenih in ponovljenih paketov, ki kažejo na zasičenost ali motnje. |

Dodatne funkcije na voljo iz rezultatov:

- **Zgodovina skeniranj** — shranjene seje, ki si jih lahko znova ogledate; oglejte si ali izbrišite pretekla skeniranja.
- **Zemljevid odkrivanja** — zemljevid vozlišč, najdenih med skeniranjem.
- **Izvoz poročila** — izvozite poročilo kot PDF na Androidu ali kot besedilo na drugih platformah.

Pri gradnjah za **Google Play** lahko odkrivanje ustvari povzetek rezultatov z umetno inteligenco na napravi (Gemini Nano). Gradnje FOSS vedno uporabljajo algoritemski povzetek, ker ta izdaja izpušča lastniško odvisnost ML Kit, zato vsaka gradnja poda berljivo razlago skeniranja.

## Mesh Beacon

Mesh Beacon omogoča vozliščem, da vabijo druge v svoj mesh. Vozlišče z oznako beacon občasno oddaja vabilo — po želji z navedbo kanala, regije in prednastavitve modema —, ki ga lahko slišijo bližnja vozlišča, še preden si delijo konfiguracijo.

Nastavite ga pod **Nastavitve → Konfiguracija modulov → Mesh Beacon**. Vnos se prikaže samo na vozliščih s programsko opremo 2.8.0 ali novejšo. Vrstica **Regija** samo za branje na vrhu zaslona prikazuje regijo, ki jo beacon oglašuje: ta regija in prednastavitev sta vedno tisti, ki ju uporablja samo vozlišče, zato beacon ne more vabiti nikogar v nastavitve, ki jih vaše vozlišče ne uporablja.

- **Poslušaj beacone** — prejemajte vabila, ki jih oddajajo druga vozlišča.
- **Oddajaj beacon** — občasno oglašuje ta mesh bližnjim vozliščem, z izbirnim **Sporočilom** do 60 bajtov, **intervalom oddajanja**, izbranim med fiksnimi intervali od 1 do 72 ur, in **ponujenim kanalom**, izbranim med kanali vašega vozlišča. Ponujeni kanal je obvezen in privzeto je primarni kanal. Prek oddaljenega skrbništva izbirnik ponudi samo primarni kanal.
- **Cilji oddajanja** — kje beacon dejansko oddaja. Seznam vedno vsebuje vsaj eno vrstico: prva je lastna oddaja beacona, ne dodatna. Vsaka vrstica izbere **Kanal** in **Prednastavitev oddajanja**. **Dodaj cilj** doda vrstico, **Odstrani cilj** pa jo izbriše — odstranitev zadnje vrstice jo nadomesti s sveže privzeto vrstico, namesto da bi seznam izpraznil.

Dva pogoja preprečita nastavitev beacona:

- **Vozlišče nima nastavljene regije.** Zaslon prikaže samo *Pred nastavitvijo beacona nastavite regijo radia.* Najprej nastavite regijo v **Nastavitve → LoRa**.
- **Vozlišče uporablja prilagojene nastavitve LoRa.** Beacon oglašuje prednastavitev modema, da se drugi lahko pridružijo, zato vozlišče z izklopljenim **Uporabi prednastavitev** nima standardne prednastavitve za ponudbo. V tem stanju je **Oddajaj beacon** mogoče izklopiti, ne pa vklopiti, nastavitve oddajanja pa so samo za branje. Poslušanje beaconov na to ne vpliva.

Prejeta vabila se prikažejo kot kartice **Vabila v mesh** na zaslonu Odkrivanje. Vsaka kartica prikazuje sporočilo pošiljatelja ter ponujeni kanal, regijo, prednastavitev in kakovost signala, z naslednjimi dejanji:

- **Pridruži se** — preklopi na ponujeni kanal in prednastavitev (ponovno nastavi vozlišče in ga ponovno zažene). Ko se ponudba ujema z vašo trenutno frekvenčno režo, dejanje **Dodaj kanal** doda kanal brez ponovnega zagona.
- **Odkrij** — zažene skeniranje odkrivanja z ponujeno prednastavitvijo, da lahko pregledate ta mesh, preden se mu pridružite (prikazano samo, kadar beacon ponuja prednastavitev).
- **Zavrni** — prezri vabilo.

Kanali, ki jih oglašujejo beacon, se pojavijo tudi pri nastavitvi skeniranja kot **Kanali beaconov** — izberite enega, da ga vključite kot cilj skeniranja.

Vabilo v mesh, na katerem je vaše vozlišče že, je zatrto: brez kartice, brez obvestila in brez vnosa **Kanali beaconov**. Kanal se šteje za tistega, ki ga že imate, samo kadar se ujemata tako njegovo ime kot njegov ključ s kanalom na vašem vozlišču — isto ime z drugim ključem je drug mesh, zato vabilo do vas vseeno pride.

## Ročno raziskovanje

Naslednja orodja so na voljo kadar koli na seznamu vozlišč in na zaslonih s podrobnostmi vozlišč. Uporabite jih za preiskavo določenih poti in za gradnjo slike topologije, skupaj s celotnim skeniranjem ali namesto njega.

### Traceroute

Traceroute prikaže točno pot, ki jo sporočilo prehodi od vašega vozlišča do katerega koli drugega vozlišča v meshu, zato je to prvo orodje, po katerem seči, ko iščete težave s povezljivostjo.

#### Zagon traceroute

1. Pojdite na **Vozlišča** in tapnite vozlišče, ki ga želite slediti.
2. Na zaslonu s podrobnostmi vozlišča poiščite **Traceroute** v razdelku **Telemetrija** in tapnite njegov gumb za zahtevo. Ko prispe rezultat, drugi gumb v isti vrstici odpre dnevnik traceroute, kjer je vsak skok naveden s kakovostjo signala.

#### Branje rezultatov

Rezultat traceroute izgleda takole:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Vsaka vrstica `⇊` med dvema vozliščema je en posredovani skok, SNR v tej vrstici pa je kakovost samo tega odseka. Aplikacija jo obarva glede na prag demodulacije uporabljene prednastavitve, ne glede na fiksno številko: zelena nad pragom, rumena do 5,5 dB pod njim, oranžna do 7,5 dB in rdeča preko tega. Prag je −7,5 dB pri Short Fast in se izboljša za 2,5 dB na vsak korak faktorja razprševanja, tako da je pri Long Fast −17,5 dB — isti SNR se na različnih prednastavitvah bere drugače. Glejte [Merilnik signala](signal-meter). Zahtevek, na katerega pride tudi odgovor, doda drugi blok pod **Route traced back to us:**.

| Na kaj paziti | Kaj to pomeni |
|---------------|---------------|
| Vsi skoki kažejo dober SNR (zeleno) | Zdrava pot — sporočila zanesljivo potujejo |
| En skok kaže slab SNR (oranžno ali rdeče) | Šibka povezava — ta odsek posredovanja je krhek |
| Veliko skokov (4+) | Dolga pot — razmislite o premestitvi vozlišča, da jo skrajšate |
| Druga pot pri ponovnem poskusu | Mesh se prilagaja — obstaja več poti, kar kaže na redundanco |

Traceroute večkrat zaženite nekaj minut, ob čakanju na 10-sekundno pavzo med zahtevki. Če se pot spremeni, ima vaš mesh rezervne poti, kar je znak dobro povezanega omrežja. Posrednik, ki sam sebe ni zabeležil v poti, je prikazan kot **Neznan skok**.

#### Odpravljanje težav s Traceroute

- **Ni odziva** — traceroute ni dobil nobenega odgovora. Ciljno vozlišče je morda brez povezave, izven dosega ali na drugem kanalu. Preverite, ali imata obe vozlišči vsaj en skupni kanal z istim ključem za šifriranje.
- **Omejeno s hitrostjo** — vozlišče je zavrnilo zahtevo, ker pošilja en traceroute na vsakih 10 sekund. Krog na gumbu traceroute odšteva do naslednjega dovoljenega.
- **Traceroute poteče** — pot je lahko predolga (presega omejitev skokov) ali je posredovalno vozlišče preobremenjeno. Poskusite povečati omejitev skokov v **Nastavitve → LoRa**.
- **Zemljevida traceroute ni mogoče prikazati, ker začetno ali ciljno vozlišče nima podatkov o položaju** — pot je bila sledena, vendar en konec še nikoli ni delil položaja.
- **Asimetrične poti** — traceroute od A do B lahko uporabi drugo pot kot od B do A. To je normalno — radijsko širjenje ni vedno simetrično.

### Neighbor Info

Modul Neighbor Info omogoča vsakemu vozlišču, da oddaja seznam vozlišč, ki jih lahko **neposredno sliši** (en skok). Ko seznam sosedov delijo številna vozlišča, lahko sestavite zemljevid topologije celotnega mesha.

#### Omogočanje Neighbor Info

1. Pojdite na **Nastavitve → Konfiguracija modulov → Neighbor Info**.
2. Vklopite modul.
3. Nastavite **Interval posodobitve**. Aplikacija sprejme, kar vpišete; programska oprema uveljavi svojo najmanjšo vrednost in vrednost pod njo ponastavi.
4. Vklopite **Oddajaj prek LoRa**. Brez tega gre vaš seznam sosedov samo na MQTT in v to aplikacijo, nikoli prek zraka.

Ko je modul vklopljen in oddaja prek LoRa, vaše vozlišče občasno oddaja svoj seznam sosedov. Drugi z vklopljenim Neighbor Info storijo enako.

#### Ogled podatkov o sosedih

- Odprite zaslon s podrobnostmi vozlišča in poiščite **Neighbor Info** v razdelku **Telemetrija**. Vrstica se prikaže, ko je aplikacija prejela seznam sosedov tega vozlišča, ali medtem ko je modul Neighbor Info vklopljen za vaše povezano vozlišče. Njen gumb za zahtevo vozlišču pošlje prošnjo za svež seznam in se prikaže samo, kadar ima vaše povezano vozlišče modul vklopljen, ker programska oprema podatke o sosedih na vozlišču, kjer je modul izklopljen, zavrže. Njen gumb za dnevnik odpre [dnevnik Neighbor Info](node-metrics#neighbor-info) vozlišča.
- Vsak vnos soseda prikazuje vozlišče, ki je bilo neposredno slišano, in njegovo kakovost signala.
- Združite podatke o sosedih z več vozlišč, da razumete celotno topologijo mesha.

> ℹ️ **Opomba:** Neighbor Info poveča zasedenost etra, saj vsako vklopljeno vozlišče občasno oddaja svoj seznam sosedov. Programska oprema iz tega razloga ne sprejme intervala, krajšega od 14400 sekund (4 ure); na zasedenih meshih ga pustite na privzetih 21600 sekundah ali ga še povečajte.

### Seznam vozlišč kot orodje za odkrivanje

Filtriranje in razvrščanje seznama vozlišč ga naredi za samostojno orodje za odkrivanje.

#### Iskanje novih vozlišč

- Razvrstite po **Nazadnje slišano**, da so na vrhu najbolj nedavno aktivna vozlišča.
- Vklopite **Vključi neznana**, da vidite vozlišča, ki so se pojavila v meshu, a še niso poslala uporabniških podatkov — to so pogosto na novo vklopljena vozlišča.

#### Ocena povezljivosti

- Razvrstite po **Skoki stran**, da vidite, katera vozlišča so neposredno dosegljiva (0 skokov) in katera posredovana.
- Razvrstite po **Razdalja**, da najdete bližnja vozlišča in preverite, ali so dosegljiva.
- Uporabite **Izključi MQTT**, da se osredotočite na vozlišča, dosegljiva prek LoRa (ne prek internetnega mostu).

#### Revizija infrastrukture

- Onemogočite **Izključi infrastrukturo**, da vidite vozlišča Router, Router Late in Client Base.
- Preverite njihovo kakovost signala in čase zadnjega slišanja, da potrdite, da so vaša infrastrukturna vozlišča zdrava.

Za podrobnosti o možnostih filtriranja in razvrščanja glejte [Vozlišča](nodes).

## Nasveti za raziskovanje mesha

- **Začnite s traceroute** — takoj vam da uporabne informacije o določeni poti.
- **Vklopite Neighbor Info na ključnih vozliščih** — zlasti na usmerjevalnikih, da zgradite sliko hrbtenice.
- **Preverite zemljevid** — položaji vozlišč na [Zemljevidu](map-and-waypoints) skupaj s podatki o signalu pomagajo razumeti, zakaj so nekatere povezave močne, druge pa šibke.
- **Primerjajte signal skozi čas** — uporabite vodnik [Merilnik signala](signal-meter) za pravilno razlago vrednosti SNR in RSSI.

## Sorodne teme

- [Vozlišča](nodes) — seznam vozlišč, ki ga napolnijo ta skeniranja
- [Zemljevid in točke poti](map-and-waypoints) — ogled odkritih vozlišč na zemljevidu
- [Merilnik signala](signal-meter) — razlaga SNR in RSSI, ki ju poroča skeniranje
- [Nastavitve — moduli in skrbništvo](settings-module-admin) — konfiguracija modulov Mesh Beacon in Neighbor Info
- [Sporočila in kanali](messages-and-channels) — pridružite se meshu, ki ste ga našli, in začnite pogovor
