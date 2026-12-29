---
title: Vozlišča
parent: Uporabniški priročnik
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Vozlišča

Zaslon Vozlišča prikazuje vsa vozlišča, vidna v vaši mesh mreži.

## Seznam vozlišč

Seznam vozlišč prikazuje vsa vozlišča, ki jih je vaše vozlišče slišalo, vključno z:
- **Ime vozlišča** — dolgo ime vozlišča ali prikazno ime, ki ste ga dodelili (glejte [Prikazna imena](#prikazna-imena))
- **Kratko ime** — 4-znakovni identifikator
- **Kakovost signala** — SNR, RSSI in beseda o kakovosti, prikazano samo za vozlišča, ki jih je vaše vozlišče slišalo neposredno. V postavitvi Celotno tu vozlišče, dosegljivo preko releja, prikaže število skokov; vozlišče, slišano samo prek MQTT, ne prikaže ničesar
- **Nazadnje slišano** — čas od zadnje komunikacije
- **Razdalja** — ocenjena razdalja (če so položaji deljeni)
- **Nadmorska višina** — višina iz zadnjega položaja vozlišča, prikazana samo, če položaj vsebuje višino
- **Baterija** — stopnja baterije oddaljenega vozlišča (če je telemetrija vklopljena)

### Izbira, kaj seznam prikazuje

Seznam ima dve gostoti, nastavljeni v **Nastavitve → Postavitev vozlišč**. **Celotno** prikaže vsa polja, ki jih vozlišče poroča, in skrije tista, ki jih ne pošilja. **Kompaktno** prikaže več vozlišč na zaslonu in vam omogoča, da polja izberete sami — **Moč**, **Nazadnje slišano — čas**, **Nazadnje slišano — relativni čas**, **Razdalja in smer**, **Oddaljenost v skokih**, **Signal (samo neposredni)**, **Kanal** in **Naprava in vloga**. Stikalo **Okoljske meritve** velja za obe gostoti. Predogled nad stikali pokaže učinek, preden zapustite zaslon.

### Dodatni podatki pod vozliščem

Dodatna vrstica pod vsakim vozliščem ima tri dele, vklopljene v **Nastavitve → Postavitev vozlišč**:

- **Okoljske meritve** — napetost in tok senzorja (iz paketa okoljske ali energetske telemetrije; napetost ob odstotku baterije se ne ponovi) na vrhu, pod njimi pa vsi vremenski senzorji (temperatura, vlažnost, tlak, veter, dež, svetloba, UV in drugi). Vrstic je toliko, kolikor je treba.
- **Dodatna statistika → Eter** — s kratkimi oznakami (brez njih, če je vklopljeno »Samo ikone«). Vozlišče s številom skokov jih prikaže samo kot ikone, z desne strani vrstice »Skoki«, brez dodatne vrstice: zasedenost kanala in čas oddajanja (za vozlišča, ki niso vaša, ker vaše že prikazuje višje) ter raven šuma (s korekcijo LNA, če je nastavljena).
- **Dodatna statistika → Paketi** — ločena vrstica ob desnem robu: TX, RX, B (slabi), D (podvojeni) in Post. (posredovani).
- **Dodatna statistika → Strojna oprema** — ločena vrstica ob desnem robu: CPU, zaseden pomnilnik (RAM), flash in PSRAM ter moč Wi-Fi signala vozlišča.

Vse tri možnosti statistike so privzeto vklopljene. Prikazani so samo najnovejši podatki iz paketov vozlišča, brez zgodovine in brez sprotnih meritev; če zadnji paket vrednosti ni vseboval, se vzame iz prejšnjega. Polja, ki jih vozlišče ne pošilja, so skrita.

Prikaz: **Strani** (ena stran naenkrat; strani se menjajo same, z vlečenjem levo ali desno pa jih menjate ročno, samodejna menjava se za trenutek ustavi) ali **Vse naenkrat**. Stikalo **Samo ikone (brez oznak)** deluje neodvisno od postavitve in odstrani tudi oznake skokov in kanala s kartice vozlišča (v polni postavitvi); gumb (i) ob njem pojasni ikone. Predogled v nastavitvah prikaže vsa stikala hkrati.

### Oznake stanja vozlišč

| Oznaka | Pomen |
|-------|---------|
| Zelen čas zadnjega sprejema | Vozlišče slišano v zadnjih 2 urah |
| Navaden čas zadnjega sprejema | Vozlišča ni bilo slišati več kot 2 uri |
| Oranžen čas zadnjega sprejema z prečrtano ikono signala | Od sprememb LoRa nastavitev vašega vozlišča ni bilo slišati, zato od tu ni dosegljivo |
| Prečrtano ime | Vozlišče, ki ste ga prezrli |
| ⭐ Priljubljeno | Vozlišče, ki ste ga označili kot priljubljenega. |

Ločene stopnje »odsoten« ni, vendar oranžno stanje nedosegljivosti prevlada nad zelenim: vozlišče je lahko na spletu in hkrati nedosegljivo pri vaših trenutnih nastavitvah. Vozlišča, ki jih poznamo samo prek MQTT, nikoli niso prikazana kot nedosegljiva. Oranžno stanje zahteva firmware vašega vozlišča 2.8.1 ali novejši, prvo izdajo, ki poroča, katera vozlišča je slišala pri trenutnih LoRa nastavitvah.

### Barve baterije na seznamu

Stopnja baterije na seznamu vozlišč je obarvana, da na prvi pogled vidite stanje napajanja. Barve so enake kot povsod drugje v aplikaciji:

| Barva | Stopnja baterije | Pomen |
|-------|---------------|---------|
| Zlata | 50 % in več (in zunanje napajanje) | Dobro |
| Rdeča | 20 % do 49 % | Zadovoljivo: čas je za polnjenje |
| Vijolična | pod 20 % | Nizko: vozlišče bo kmalu izpadlo iz mreže |

Vozlišče na zunanjem napajanju (adapter, sončna plošča) je prikazano kot popolnoma napolnjeno.

### Zdravje mreže in barve

Zaslon **Zdravje mreže** prikazuje, kako so vsa vozlišča na voljo hkrati. Na vrhu je krog z deležem vozlišč v dobrem stanju, številom vozlišč v vsakem stanju in številom tistih, ki so na spletu. Vsak zavihek (Napajanje, Signal, Eter, Okolje, Viri, Promet, Sosedi) ima ikono v barvi najslabšega vozlišča na tem zavihku.

| Barva | Pomen |
|-------|---------|
| Zlata | Dobro |
| Rdeča | Zadovoljivo |
| Vijolična | Slabo |
| Bela (na svetli temi črna) | Zelo slabo |
| Siva | Ni podatkov za presojo |

Meje na posameznem zavihku:

- **Napajanje**: dobro: 50 % ali več, ali zunanje napajanje; zadovoljivo: 20–49 %; slabo: 5–19 %; zelo slabo: pod 5 %.
- **Signal**: barva vozlišča sledi njegovi ravni šuma (noise floor) po korekciji LNA, če je nastavljena: dobro pod -100 dBm; zadovoljivo od -100 do -90 dBm; slabo od -90 do -80 dBm; zelo slabo od -80 dBm navzgor. Veliko število na seznamu je prav ta raven šuma. SNR (na grafih, v povzetku in poročilu) se ocenjuje kot na seznamu vozlišč, po prednastavitvi in nastavitvah radia, glej [Kako deluje merilnik signala MT_SW](signal-meter).
- **Eter** (zasedenost kanala): dobro: pod 15 %; zadovoljivo: 15–25 %; slabo: 25–40 %; zelo slabo: 40 % in več.
- **Sosedi**: dobro: 3 ali več; zadovoljivo: 2; slabo: 1; zelo slabo: 0.
- **Okolje, Viri, Promet**: brez barvne presoje; kartica prikaže, koliko vozlišč poroča podatke.

Gumb **Samo težave** obdrži samo vozlišča, presojena kot slaba ali zelo slaba. Gumb (i) v zgornji vrstici vas opomni na te barve in meje za izbrani zavihek.

Dotik vozlišča odpre njegove podrobnosti. Tam vidite iste podatke na štiri načine: **Črte** (z barvnimi območji), **Merilnik**, **Stolpci** in **Toplotna karta**, za bateriji, SNR in zasedenost kanala pa tudi trak **Čas v vsakem stanju**. Ikona **Povzetek** v zgornji vrstici odpre skupni povzetek mreže z grafikoni; lahko ga delite ali shranite kot PDF, HTML stran, Markdown, besedilo ali CSV.

### Vloge vozlišč

Vozliščem lahko nastavite različne vloge, ki vplivajo na njihovo obnašanje v mesh mreži:

| Vloga | Opis |
|------|-------------|
| Client | Standardno vozlišče končnega uporabnika |
| Client Base | Promet od priljubljenih vozlišč obravnava s prednostjo Router Late; ves drug promet kot Client |
| Client Mute | Sprejema, vendar ne ponovno oddaja |
| Client Hidden | Kot Client Mute, poleg tega se skrije s seznama vozlišč |
| Router | Prednostno posreduje sporočila; ostane buden za posredovanje |
| Router Late | Infrastrukturno vozlišče, ki enkrat ponovno oddaja, vendar šele po vseh drugih načinih (zagotavlja dopolnilno pokritost) |
| ~~Router Client~~ | ⚠️ **Zastarelo** (odstranjeno v firmwareu 2.3.15) — ni več izbirno; uporabite Router ali Client |
| ~~Repeater~~ | ⚠️ **Zastarelo** (odstranjeno v firmwareu 2.7.11) — ni več izbirno; uporabite Router |
| Tracker | Optimizirano za poročanje položaja v rednih presledkih |
| Sensor | Optimizirano za poročanje telemetrije |
| TAK | Deluje z sistemi TAK (pošilja/sprejema CoT) |
| TAK Tracker | Samo poročanje položaja TAK |
| Lost and Found | V rednih presledkih pošilja svoj položaj na privzeti kanal kot besedilno sporočilo, da pomaga najti izgubljeno vozlišče |

### Izbira vloge

Večina uporabnikov naj ohrani privzeto vlogo **Client**. Razmislite o drugi vlogi, kadar:

- **Router** — vozlišče imate na stalni, visoki lokaciji z zanesljivim napajanjem (streha, vrh hriba). Routerji so ves čas budni, da posredujejo sporočila drugim, in so bistveni za širjenje pokritosti mesh mreže. Router ne uporabljajte na ročnih vozliščih na baterijo.
- **Router Late** — infrastrukturno vozlišče, ki vedno enkrat ponovno odda pakete, vendar šele, ko so na vrsti vsi drugi načini usmerjanja. Zagotavlja dopolnilno pokritost za lokalne skupine, ne da bi tekmovalo z glavnimi routerji.
- **Client Base** — promet od priljubljenih vozlišč in do njih obravnava s prednostjo Router Late (tako ta sporočila dobijo dodatno posredovanje), vse drugo pa kot navadno vozlišče Client.
- **Client Mute** — želite sprejemati mesh promet, vendar ne želite prispevati k posredovanju. Uporabno za vozlišča samo za spremljanje ali za zmanjšanje zasedenosti na gosto poseljenih območjih.
- **Tracker** — vozlišče brez nadzora, katerega edini namen je oddajanje GPS položaja (na primer vozila, hišnega ljubljenčka ali sredstva). Med oddajanji spi, da varuje baterijo.
- **Sensor** — vozlišče brez nadzora, ki poroča okoljsko telemetrijo (temperatura, vlažnost, kakovost zraka). Porabnostni profil je podoben kot pri Tracker.
- **TAK / TAK Tracker** — potrebno samo pri povezovanju s sistemi ATAK/WinTAK. Podrobnosti najdete v [Povezava TAK](tak).

> 💡 **Nasvet:** Mesh najbolje deluje, kadar je večina vozlišč **Client** ali **Router**. Preveč vozlišč Client Mute zmanjša odpornost mreže; preveč routerjev na gosto poseljenem območju lahko povzroči zasičenost. Splošno pravilo: en Router na 5–10 Client vozlišč na vašem območju.

### Oznake varnosti

Vsako vozlišče ima poleg imena na seznamu eno ikono varnosti. Dotaknite se je, da preberete njen pomen, in v tem oknu izberite **Pokaži vse pomene** za celotno legendo. Zaslon s podrobnostmi prikaže isto stanje z besedami, kot vrstico **Varnost**, ki odpre isto okno.

| Ikona | Pomen | Prikazano za |
|------|-----------|-----------|
| Oseba s kljukico v ščitu (zelena) | **Preverjen stik** — ključ tega vozlišča ste preverili osebno z izmenjavo QR kod stikov, zato je identiteta potrjena. Najmočnejše zaupanje, ki ga seznam prikaže. Tudi vaše povezano vozlišče ga ima | Katera koli različica firmwarea |
| Ikona vozlišč s kljukico v ščitu (zelena) | **Podpisano vozlišče** — vozlišče podpisuje svoje oddaje z identitetnim ključem, zato je njegova identiteta skozi čas dosledna, vendar je še niste preverili osebno. Na firmwareu 2.8 se ikona prikaže že iz same različice, preden je slišana katera koli podpisana oddaja | Firmware 2.8 ali novejši in katero koli vozlišče, čigar podpisano oddajo je vaše vozlišče preverilo |
| 🔒 Zaklenjen lakat (zelen) | **Šifriranje z javnim ključem**: javni ključ je shranjen in se ujema, zato so neposredna sporočila temu vozlišču šifrirana, razen če je vaše vozlišče licencirano | Firmware pred 2.8 ali brez prijavljene različice |
| 🔓 Odklenjen lakat (rumen) | **Ni javnega ključa**: za to vozlišče ni bil prejet noben javni ključ, zato mu ni mogoče poslati neposrednega sporočila, razen če je vaše vozlišče licencirano. Za pridobitev uporabite **Zahtevaj uporabniške podatke** na strani s podrobnostmi vozlišča | Firmware pred 2.8 ali brez prijavljene različice |
| Prečrtan ključ (rdeč) | **Neujemanje javnega ključa** — za to vozlišče je prispel drug ključ, potem ko je bil shranjen prejšnji. Preden mu zaupate, preverite | Katera koli različica firmwarea |

Vsako vozlišče na firmwareu 2.8 ali novejšem podpisuje svoje oddaje, zato je na tem firmwareu podpisano stanje izhodišče, ključavnice pa se ne prikažejo.

Neposredna sporočila uporabljajo šifriranje z javnim ključem, zato vaše vozlišče potrebuje javni ključ drugega vozlišča, preden mu lahko pošlje sporočilo. Pošiljanje zavrne in ne preklopi na šifriranje kanala. Licencirano (Ham) vozlišče ključa ne potrebuje: nikoli ne šifrira, zato njegova neposredna sporočila odidejo nešifrirana, sprejme pa jih samo licencirano vozlišče. Ključi prispejo znotraj podatkov vozlišča, zato se odklenjen lakat ponavadi sam pobriše, ko je to vozlišče pravilno slišano.

Neujemanje nikoli ne zamenja ključa, ki ga že hranite. Aplikacija obdrži prvi zabeleženi ključ in novega zavrne, kot to počne firmware, zato nasilni ali naključni podatki vozlišča ne morejo tiho prekiniti šifriranega sporočanja s stikom. Podrobnosti vozlišča prikažejo oba ključa, **Shranjen javni ključ** in **Nov javni ključ**; dolg pritisk na kateregakoli kopira ključ.

Na firmwareu 2.8 je številka vozlišča izpeljana iz javnega ključa, vendar je ključ, ki da izbrano številko, enostavno ustvariti, zato ujemanje številke ne dokazuje ničesar. Kadar obe ključa dasta številko vozlišča, opozorilo to tudi pove.

Preden zaupate kateremu koli ključu, ju primerjajte z lastnikom. Šele ko lastnik potrdi novi ključ, na primer po ponastavitvi vozlišča na firmwareu, starejšem od 2.8, se dolgo pritisnite na vozlišče, ko ste povezani z radiom, izberite **Odstrani** in pustite, da si vozlišči ponovno izmenjata ključe. Če to storite prej, vaše vozlišče zaupa tistemu ključu, ki ga sliši prvega, in ta morda ni lastnikov.

## Hitra dejanja

Na seznamu vozlišč lahko:
- **Tapnete** vozlišče, da odprete njegovo stran s podrobnostmi
- **Dolgo pritisnete** za hitra dejanja:
  - **Sporočilo**, da odprete neposredno sporočilo
  - **Nastavi prikazno ime**, da vozlišču dodelite [lokalno ime](#prikazna-imena)
  - **Dodaj med priljubljene** ali **Odstrani iz priljubljenih**
  - **Izklopi obvestila** ali **Vklopi obvestila**, prikazano samo, ko je vaše vozlišče poročalo firmware 2.7.18 ali novejši
  - **Sledi poti**, ki se glasi **Sledi poti čez** *N* **s** in je za 10 sekund onemogočen po vsaki zahtevi za sledenje poti
  - **Odpri kompas**, za vozlišče s položajem
  - **Odpri mesh pogled**, za vozlišče s položajem na telefonu, ki podpira [pogled AR mesh](map-and-waypoints#pogled-mreže-v-ar)
  - **Prezri** ali **Odstrani iz prezrtih**
  - **Odstrani**

Medtem ko je vozlišče prezrto, so dejanja priljubljeno, sporočilo, sledenje poti in odstranitev onemogočena.

Če pa dolgo pritisnete **svoje vozlišče**, dobite njegov meni z le temi dejanji, vsakim prikazanim samo, ko je vozlišče povezano:

- **Posodobi stanje** odpre zaslon Uporabnik z kazalcem že v polju Sporočilo stanja. Potrebuje firmware 2.7.20 ali novejši z vključenim modulom Sporočilo stanja. Za samo polje glejte [Nastavitve — Radio in uporabnik](settings-radio-user).
- **Uredi ime** odpre [Nastavitve — Radio in uporabnik](settings-radio-user), kjer spremenite ime, ki ga vaše vozlišče oddaja vsem.
- **Deli stik** odpre [pogovorno okno stika](#deljenje-stika), na firmwareu 2.6.8 ali novejšem.

## Deljenje stika

Na zaslonu s podrobnostmi vozlišča tapnite **Deli stik**, da ustvarite povezavo in QR kodo za to vozlišče. Iz istega okna **Deli povezavo** odpre Androidov meni za deljenje s QR kodo kot sliko, tako da jo oseba, ki jo prejme, lahko skenira z drugega zaslona (na računalniku **Shrani QR kodo** shrani kodo kot PNG), **Zapiši na NFC oznako** shrani na zapisljivo NFC oznako, **Kopiraj** pa jo da v odložišče. Medtem ko je to okno odprto in pred vami, telefon ponudi isto povezavo tudi kateremu koli NFC bralniku, tako da lahko nekdo stik prevzame tako, da svoj telefon pristavi k vašemu, brez oznake.

Če tako delite svoj stik, je označen kot osebno preverjen, zato ga uvoznik vidi z ikono **Preverjen stik**, ne pa s podpisano ikono. Posredovanje tujega stika prenese samo tisto, kar je vaša aplikacija o njem že zabeležila.

### Tiskanje imenske značke

Na Android telefonu z Bluetoothom **Natisni nalepko** v istem oknu natisne stik kot imensko značko na tiskalniku nalepk Niimbot D110 z 12 mm izrezanimi nalepkami ali na Niimbot B1 z 50 mm široko izrezanimi nalepkami. Značka vsebuje QR kodo stika, njegovo kratko in dolgo ime ter ID vozlišča. Pri D110 je kratko ime, ki je en sam emoji, postavljeno na desno kot pripenjalka, dolgo ime pa postane velika vrstica.

Tiskalni list prikaže nalepko tako, kot bo natisnjena. Izberite **Dolžina nalepke**, da se ujema z ruljo: 30 mm ali 40 mm na D110, kjer 40 mm nalepka doda glavo, ter 30 mm, 50 mm okroglo ali 80 mm na B1. B1 natisne kartico z glavo čez vrh, imeni in ID vozlišča na levi ter QR kodo na desni; kartica 80 mm je enaka, le večja. Okrogla nalepka ima glavo čez vrh, kratko ime nad QR kodo ter dolgo ime in ID vozlišča pod njo. List razporedi nalepko za D110, dokler ni povezan B1, potem pa za tiskalnik, ki je bil uporabljen nazadnje. Vklopite tiskalnik, zaprite aplikacijo Niimbot, če je odprta, in tapnite tiskalnik, ko se prikaže pod **Tiskalnik**, nato tapnite **Natisni**. Aplikacija si zapomni dolžino in tiskalnik ter se ob naslednjem vklopu tiskalnika in odprtju lista ponovno poveže z njim. Tiskalnik ima lastno povezavo Bluetooth, zato vaše vozlišče ostane povezano.

Dolgo ime, ki bi naredilo QR kodo pregosto za skeniranje, se skrajša samo v kodi, ne na nalepki. Ime, predolgo za nalepko, se odreže z izpustnico (…). Ko se tiskalnik ustavi, list pove razlog, na primer odprt pokrov ali ni nalepk.

Če želite dodati tuj stik, uporabite gumb za uvoz na seznamu vozlišč in izberite **Skeniraj QR kodo deljenega stika**, **Skeniraj deljeni stik NFC** ali **Vnesi URL deljenega stika**. Aplikacija vas vpraša za potrditev z **Uvozi deljeni stik?** in vas opozori, če je stik že imate.

## Prikazna imena

Vsakemu vozlišču lahko dodelite lokalno prikazno ime, ki na seznamu vozlišč, podrobnostih vozlišča, sporočilih, obvestilih, zemljevidih in pripomočku sledilnika vozlišč nadomesti njegovo dolgo ime. Nastavite ga iz menija vozlišča z dolgim pritiskom (**Nastavi prikazno ime**) ali iz kartice **Prikazno ime** v podrobnostih vozlišča. Če shranite prazno ime, se ta odstrani. Imena so omejena na 36 bajtov UTF-8, enako kot v aplikaciji za Apple.

Avatar vedno prikazuje oddano kratko ime vozlišča. Medtem ko je nastavljeno prikazno ime, podrobnosti vozlišča v vrstici **Dolgo ime** pod imenom prikažejo oddano dolgo ime, da ostane pravo ime vidno.

Prikazna imena so shranjena samo v tej napravi. Nikoli se ne pošiljajo prek mesh mreže in se ne predajajo drugi aplikaciji, zato QR kode, deljenje stikov, odpiranje položaja v aplikaciji za zemljevide ter izvozi sporočil, baze vozlišč in GPX uporabljajo pravo ime vozlišča. Varnostne kopije aplikacije prikazna imena vključujejo, enako kot zapiske. Odstranitev vozlišča odstrani tudi njegovo prikazno ime.

Tudi vaše vozlišče lahko ima prikazno ime, in sicer na kartici **Prikazno ime**. Vnos **Uredi ime** v meniju dolgega pritiska na vaše vozlišče pa naredi nekaj drugega: spremeni ime, ki ga vaše vozlišče oddaja vsem.

## Filtriranje in razvrščanje

### Iskanje po besedilu

Vnesite besedilo v polje **Filter**, da filtrirate vozlišča po dolgem imenu, kratkem imenu, ID vozlišča (v šestnajstiškem ali desetiškem zapisu) ali sporočilu stanja. Seznam se posodablja med tipkanjem, vrstica nad poljem pa šteje vozlišča na spletu, prikazana in vsa skupaj.

### Preklopna stikala filtrov

Gumb za razvrščanje na koncu iskalnega polja odpre meni z možnostmi razvrščanja pod **Razvrsti po** in s temi stikali pod **Filtriraj po**.

| Filter | Opis |
|--------|-------------|
| **Skrij vozlišča brez povezave** | Prikaže samo vozlišča, slišana v zadnjih 2 urah |
| **Prikaži samo neposredna vozlišča** | Prikaže samo vozlišča, ki jih je vaše vozlišče slišalo neposredno prek LoRa, brez vmesnega releja. Vozlišča, slišana prek MQTT, so izpuščena |
| **Vključi neznana** | Prikaže vozlišča, ki še niso poslala uporabniških podatkov. **Privzeto vklopljeno**, da vozlišče, slišano pred prihodom podatkov, ostane vidno; ta nosijo značko nepopolnosti in jim ni mogoče poslati neposrednega sporočila, dokler njihovi uporabniški podatki ne prinesejo javnega ključa, razen če je vaše vozlišče licencirano, in tedaj sprejme sporočilo samo licencirano vozlišče |
| **Izključi infrastrukturo** | Skrije vozlišča z vlogo infrastrukture (Router, Router Late, Client Base in zastarela vozlišča Repeater) ter vsako vozlišče, kateremu ni mogoče poslati sporočila, ne glede na vlogo |
| **Izključi MQTT** | Skrije vozlišča, slišana samo prek internetnega mostu MQTT |
| **Skrij neslišana vozlišča** | Skrije vozlišča, ki jih vaše vozlišče od sprememb LoRa nastavitev ni slišalo. Privzeto izklopljeno in nič ne naredi, dokler vaše vozlišče ne uporablja firmwarea 2.8.1 ali novejšega |
| **Samo podpisana** | Prikaže samo vozlišča, katerih podpisane oddaje je vaše vozlišče dejansko slišalo in preverilo. Strožje od ikone: vozlišče na 2.8 je prikazano kot podpisano že po svoji različici firmwarea, preden prispe katera koli podpisana oddaja, stik, preverjen osebno na starejšem firmwareu, pa sploh ni podpisan |
| **Samo šifrirana** | Prikaže vozlišča z ustreznim javnim ključem, ki ga šifrirano neposredno sporočilo potrebuje. Vozlišče z neujemanjem ključa je izključeno |
| **Prikaži samo prezrta vozlišča** | Seznam zamenja z vozlišči, ki ste jih prezrli. Vsa druga vozlišča so medtem skrita, na vrhu seznama pa se prikaže traku, ki vas vrne nazaj |

### Vozlišča, neslišana pri vaših trenutnih nastavitvah

Ko se LoRa nastavitve vašega vozlišča spremenijo — drugačna prednastavitev, regija ali frekvenčna reža — so vozlišča, slišana pri prejšnjih nastavitvah, še vedno na seznamu, vendar do njih ni več mogoče dostopati. Na firmwareu 2.8.1 ali novejšem jih aplikacija označi z oranžnim časom zadnjega sprejema in prečrtano ikono signala ter na vrhu seznama prikaže trak: **N vozlišč ni bilo slišanih pri vaših trenutnih LoRa nastavitvah**. Število ne vključuje vaših priljubljenih, vašega vozlišča in vozlišč, slišanih samo prek MQTT.

Trak ponuja dve dejanji:

- **Ohrani** trak zapre in pusti vsa vozlišča na mestu. Aplikacija si izbiro zapomni za vsako od teh vozlišč, zato se trak vrne samo za vozlišča, ki jih niste ohranili. Ohranjeno vozlišče, ki ga vaše vozlišče spet sliši, se pozabi in se ob poznejši spremembi nastavitev znova šteje.
- **Odstrani** zahteva potrditev, nato izbriše vsa vozlišča, ki jih trak šteje.

**Odstrani** je množično brisanje in ni razveljavitve, zato uporabite **Ohrani**, če pričakujete, da se boste vrnili k starim nastavitvam. Odstranjena vozlišča se ponovno pojavijo, če jih vaše vozlišče spet sliši.

Filter **Skrij neslišana vozlišča** opravi isto skrivanje, vendar ničesar ne izbriše.

### Možnosti razvrščanja

| Razvrsti | Opis |
|------|-------------|
| **Nazadnje slišano** | Najprej vozlišča, slišana nazadnje |
| **A–Z** | Razvrščeno po dolgem imenu vozlišča |
| **Razdalja** | Najprej najbližja vozlišča (zahteva deljenje položaja) |
| **Skoki** | Najprej najmanj skokov preko releja |
| **Kanal** | Združeno po indeksu kanala |
| **prek MQTT** | Združeno po MQTT in po tem, ali je vozlišče slišano neposredno |
| **prek priljubljenih** (privzeto) | Najprej priljubljena vozlišča, nato ostala |

## Vozlišča po skokih

Tapnite ikono histograma skokov v zgornji vrstici seznama vozlišč, da odprete **Vozlišča po skokih**, stolpčni grafikon, koliko vozlišč je na vsaki razdalji skokov (0 = neposredno, 1 = en rele stran itd.). Grafikon filtrirajte po časovnem oknu zadnjega sprejema — **Vse**, **1 ura**, **8 ur** ali **24 ur** — da primerjate zadnjo uro z daljšim obdobjem in ocenite, kako zaposlena in razpršena je vaša lokalna mesh mreža.

## Podrobnosti vozlišča

Tapnite vozlišče, da odprete podroben pogled s podrobnostmi. Za vse podatke o meritvah in telemetriji glejte [Meritve vozlišča](node-metrics).

Kakovost signala se oceni glede na vašo modemsko prednastavitev. Isti SNR je lahko dober pri prednastavitvi za velik doseg in slab pri hitrejši. Barve SNR pri sledenju poti in podatkih o sosedih prav tako uporabljajo to prednastavitev. Besedilo RSSI ima svoje barvne stopnje moči; vpliva na oceno kakovosti samo, kadar je na voljo tudi odčitek ravni šuma.

Kartica Podrobnosti vsebuje kratko ime vozlišča, vlogo, sporočilo stanja, ID-je, čas zadnjega sprejema, oddaljenost v skokih, čas delovanja, SNR in RSSI, prenosni način, prek katerega je bilo nazadnje slišano, stanje **Varnost** in njegov javni ključ:

![Razdelek s podrobnostmi vozlišča](../../assets/screenshots/nodes_detail_section.png)

Vrstične oznake stanja prikazujejo ključne meritve na prvi pogled:

| Oznaka | Posnetek zaslona |
|-----------|------------|
| Kakovost signala | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Stopnja baterije | ![Baterija](../../assets/screenshots/nodes_battery_info.png) |
| Število skokov | ![Skoki](../../assets/screenshots/nodes_hops_info.png) |
| Nazadnje slišano | ![Nazadnje slišano](../../assets/screenshots/nodes_last_heard.png) |
| Razdalja | ![Razdalja](../../assets/screenshots/nodes_distance_info.png) |

### Stanje podpore strojni opremi

Ko je strojna oprema vozlišča prepoznana, pogled s podrobnostmi imenuje napravo in označi njeno stanje podpore, vzeto iz registra naprav izvirnega projekta, ne iz aplikacije:

| Oznaka | Pomen |
| --- | --- |
| Rozeta (zelena) | **Podprto** — strojna oprema, ki jo izvirni projekt aktivno podpira |
| Ključ (nebesno modra) | **Neodvisna strojna oprema izdelovalca** — zgrajena in preizkušena s strani neodvisnega izdelovalca, prikazana kot ločena stopnja, ne glede na to, ali jo je projekt že povzdignil |
| Nepreverjeno (rdeče) | **Podpira skupnost** — strojna oprema, ki je projekt aktivno ne podpira, vključno s starimi ploščami |

Oznaka vedno spremlja značko, zato stanje ni podano samo z barvo.

### 3D model naprave

Kadar ima spletni flasher Meshtastic 3D model strojne opreme vozlišča, ima slika naprave na zaslonu s podrobnostmi značko 3D. Tapnite jo, da model odprete čez cel zaslon, kjer ga zavrtite z vlečenjem. Pri Google Play različicah **Oglej si v svojem prostoru** postavi model na pravo površino v pravi velikosti prek ARCore, na Androidu 10 in novejšem pa gumb za zajem shrani pogled v Slike/MT_SW. Različice FOSS in za namizje prikažejo model brez pogleda AR.

Model lahko vrtite tudi v brskalniku ter na iPhonu in iPadu, prav tako brez pogleda AR.

Gumb z banano (**Banana za primerjavo**) postavi banano v pravi velikosti ob napravo, v pregledovalniku modelov in v pogledu AR. Banana je visoka 185 mm (7,3 palca), zato pokaže, kako velika je naprava. Ob vsakem odprtju modela je izklopljena.

### Povezave do naprave („Želim jo“)

Kadar je strojna oprema vozlišča prepoznana, pogled s podrobnostmi prikaže zložljiv razdelek **„Želim jo“**, ki vodi na mesta, kjer lahko napravo kupite ali o njej preberete več: stran izdelka pri proizvajalcu, različice izdelka in regionalne tržnice (na primer AliExpress, Amazon in podprti trgovci), filtrirane glede na vašo državo. Vsaka povezava se odpre prek preusmeritvene storitve `msh.to`. Naprave brez ustreznih povezav tega razdelka nimajo.

Popoln, pregleden imenik vseh povezav je na voljo na **Nastavitve → Povezave naprav**. Element je skrit, medtem ko imate odprte nastavitve za oddaljeno vozlišče.

Nekatere od teh so partnerske povezave. Obe mesti to povesta nad povezavami: povezave do izdelkov so lahko partnerske, nakupi pa lahko Meshtasticu prinesejo provizijo.

### Oddaljena lupina

**Odpri terminal** v kartici **Administracija** vozlišča odpre lupino na Linux vozlišču, ki poganja `meshtasticd` 2.8.2 ali novejši, prenesno prek mesh mreže. Vozlišče jo sprejme samo od vozlišča, čigar javni ključ je na njegovem seznamu **Varnost → Administratorski ključ**, to je isti seznam, ki ga uporablja oddaljena administracija. Lupina je izklopljena, dokler je upravljavec vozlišča ne vklopi z `DMShell: true` pod `Security` v njegovi datoteki `config.yaml`. Aplikacija najprej zažene to skrbniško sejo, če ta ne obstaja, naslov kartice pa pove, ali je aktivna. Vrstica se lahko prikaže na katerem koli vozlišču `meshtasticd`, preden aplikacija pozna njegovo različico firmwarea; starejše vozlišče ob odprtju lupino zavrne. Terminal zavzame celotno okno. Če vozlišče nikoli ne odgovori, zaslon to po minuti pove; vozlišče z izklopljeno lupino ne odgovori nikoli.

Mesh prenese nekaj sto bajtov na sekundo, terminal pa je zasnovan na tem:

- Ko vozlišče odmeva prvi znak vrstice, je to, kar tipkate, **podčrtano** pri kazalcu, dokler vozlišče tega ne odmeva nazaj. Pri pozivu, ki ne odmeva, na primer pri geslu, se nič od tega, kar tipkate, ne prikaže; v načinu vrstice okno z ukazom skrije besedilo in ga ne shrani v zgodovino.
- Podnaslov prikaže izmerjen krožni čas. Ko vozlišče neha odgovarjati, vrstica na vrhu terminala pove, koliko je minilo od zadnjega sprejema.
- Dve vrstici dodatnih tipk ponujata **ESC**, **TAB**, puščice, **HOME**, **END**, **PGUP** in **PGDN**. **CTRL** in **ALT** sta lepljiva: tapnite enkrat, da veljata za naslednjo tipko, dvakrat, da ostaneta zaklenjena, in tretjič, da se sprostita. **CTRL** nato **c** prekine tekoči ukaz. Ctrl in Alt na fizični tipkovnici delujeta kot ponavadi.
- **Način vrstice** v meniju **⋮** vam da okno z ukazom: vsak ukaz odide v enem prenosu, puščici **↑** in **↓** priklicata prejšnje ukaze, ne da bi vprašali vozlišče, žetoni pa ponudijo pogoste ukaze za gostitelja `meshtasticd`. Je najcenejši način uporabe lupine na zasedeni mesh mreži.
- Meni **⋮** tudi prilepi iz odložišča in spremeni velikost besedila.

Barve, napredek vrstic in `clear` se prikažejo enako kot v namiznem terminalu. Celozaslonski programi, kot sta `vi` ali `top`, ob vsaki tipki prerisujejo ves zaslon, kar mesh ne zmore prenesti, zato terminal namesto tega prikaže obvestilo.

## Ko se ne prikaže nobeno vozlišče

Seznam ostane prazen, dokler vaše vozlišče ne sliši drugega vozlišča.

- **Ni povezane naprave** — aplikacija ni povezana z nobenim vozliščem. Glejte [Povezave](connections).
- **Iskanje vozlišč** — vozlišče je povezano in posluša, vendar še ni nič prispelo. Preverite, ali se njegova regija in modemska prednastavitev ujemata z mesh mrežo okoli vas, in pustite **Vključi neznana** vklopljeno, da se vozlišče, ki še ni poslalo svojega imena, vseeno prikaže. Glejte [Nastavitve — Radio in uporabnik](settings-radio-user).
- Pričakovano vozlišče manjka — preverite stikala filtrov. **Prikaži samo neposredna vozlišča**, **Izključi MQTT** in **Izključi infrastrukturo** vsako skrijejo celotno kategorijo vozlišč.

## Sorodne teme

- [Meritve vozlišča](node-metrics) — podrobne telemetrične nadzorne plošče za vsako vozlišče
- [Sporočila in kanali](messages-and-channels) — pošljite neposredno sporočilo vozlišču
- [Zemljevid in točke poti](map-and-waypoints) — prikaz položajev vozlišč na zemljevidu
- [Odkrivanje lokalne mesh mreže](discovery) — sledenje poti in podatki o sosedih za raziskovanje topologije
- [Merilnik signala](signal-meter) — razumevanje, kaj pomenijo stolpci signala
