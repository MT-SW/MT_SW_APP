---
title: Povezave
parent: Uporabniški priročnik
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Povezave

MT_SW podpira več načinov prenosa, s katerimi telefon ali računalnik komunicira z vozliščem.

## Bluetooth (BLE)

Bluetooth Low Energy je privzeti in najpogostejši način povezave v sistemu Android.

### Seznanjanje radia

1. Vklopite vozlišče. Večina vozlišč se po zagonu takoj oglasi prek Bluetootha, zato ni treba vstopiti v noben način seznanjanja. Vozlišča z barvnim dotikalnim zaslonom so izdelana z izklopljenim Bluetoothom, zato ga najprej vklopite v zaslonskem meniju vozlišča.
2. Odprite aplikacijo in pojdite na zavihek **Povezava**.
3. Tapnite **Išči Bluetooth naprave**. Bližnja vozlišča mreže se prikažejo na seznamu.
4. Na seznamu izberite svoje vozlišče.
5. Android vas pozove k seznanjanju. Če ima vaše vozlišče zaslon, prikaže šestmestno kodo PIN. To kodo vtipkajte v pogovorno okno Androida. Če vozlišče nima zaslona, je koda PIN `123456`.

![Iskanje Bluetooth naprav, z odkritim vozliščem na seznamu](../../assets/screenshots/connections_bluetooth_scan.png)

### Povezava prek QR kode ali oznake NFC

Nekatera vozlišča imajo povezovalno kodo, natisnjeno na nalepki ali prikazano na zaslonu vozlišča. Skenirajte jo s kamero telefona ali odprite lebdeči gumb na zavihku **Povezava**, tapnite **Skeniraj QR kodo za povezavo** in usmerite kamero na kodo. Isti gumb sprejme tudi povezavo, prilepljeno kot URL. Kodo lahko dobite tudi iz oznake NFC: držite telefon ob oznako, ki vsebuje obliko `meshtastic://meshtastic/connections` te povezave, ali pa najprej v gumbu izberite **Skeniraj kodo za povezavo NFC**. Aplikacija vpraša, ali naj se poveže, in prikaže naslov vozlišča ter kodo PIN za seznanjanje, če jo koda vsebuje. Tapnite **Poveži**, aplikacija kopira kodo PIN in se seznani. Do Androida 16 aplikacija kodo PIN vnese sama, in če tega Android ne dovoli, pogovorno okno za seznanjanje to vpraša namesto nje; na Androidu 17 pogovorno okno za seznanjanje kodo zahteva, vi pa jo prilepite. Možnost MT_SW: če ste v nastavitvah (Nastavitve, Funkcije MT_SW) vklopili meni za uvoz v zgornji vrstici, je isti meni gumb z znakom plus na vrhu zavihka **Povezava** namesto lebdečega gumba. Na iPhone/iPad meni kodo skenira s kamero (iOS zahteva dovoljenje za kamero) ali sprejme povezavo kot URL; oznake NFC tam niso na voljo.

Skenirana koda, ki ni povezovalna koda mesh, ali koda z naslovom, ki ga aplikacija ne more uporabiti, prikaže sporočilo „Ta koda ni povezovalna koda mesh.“ in ne poveže z ničemer. Omrežni naslov potrebuje gostitelja, naslov USB pa ime vrat. Koda PIN v kodi, ki ni šestmestna številka od 100000 do 999999 (torej brez vodilne ničle), se prezre, in seznanjanje jo zahteva kot običajno.

Če želite ustvariti povezovalno kodo za vozlišče, s katerim ste povezani, na kartici povezave tapnite **Print label** (Natisni nalepko). Natisne se nalepka za povezavo na tiskalniku nalepk Niimbot D110 ali B1, enako kot [stik, natisnjen kot ime na znački](nodes#printing-a-name-tag), z imeni vozlišča ob kodi pod trakom SCAN TO CONNECT pri vseh dolžinah nalepk. Spodnja vrstica pove, kako se pri skeniranju povežete (Bluetooth, Wi-Fi ali Ethernet, z »PIN«, če ga koda vsebuje), in tam, kjer se prostor najde, doda ID vozlišča; kartica B1 ima ID vozlišča v svoji vrstici, nalepka 70 mm pa pod kratkim imenom pove, kako se pri skeniranju povežete, ID vozlišča pa je v traku ob spodnjem robu. Gumb se prikaže na telefonu Android z Bluetoothom, za vozlišče, povezano prek Bluetootha ali omrežja; povezava USB nima kode za deljenje.

> 🔒 **Varnost:** Kadar je vozlišče povezano prek Bluetootha in se seznani s fiksno kodo PIN od 100000 do 999999, koda vsebuje to kodo PIN in kdorkoli jo skenira z nalepke, se lahko seznani z vozliščem. Izklopite **Vključi kodo PIN za seznanjanje** v listu za tiskanje, da natisnete samo naslov. Koda PIN se nikoli ne natisne kot besedilo, aplikacija pa je nikoli ne nastavi ali spremeni. Vozlišče, povezano prek omrežja, ali vozlišče, ki se seznani z naključno kodo PIN ali brez nje, dobi kodo brez kode PIN.

Če želite spremeniti način seznanjanja ali vklopiti Bluetooth za vozlišče, na katerem je izklopljen, odprite **Nastavitve → Konfiguracija naprave → Bluetooth**. Glejte [Nastavitve — Radio in uporabnik](settings-radio-user). Za več informacij glejte [konfiguracijo Bluetootha](https://meshtastic.org/docs/configuration/radio/bluetooth) na meshtastic.org.

Za preklop med prenosi Bluetooth, Omrežje in USB uporabite izbirnik prenosa, vrsto segmentiranih gumbov pod kartico povezave (vedno je aktiven en način):

![Zaslon povezav z izbirnikom prenosa, ki prikazuje Bluetooth, Omrežje in USB](../../assets/screenshots/connections_transport_filters.png)

Na strojni opremi brez Bluetooth LE izbirnik izpusti **Bluetooth**, na strojni opremi brez gostiteljskega vmesnika USB pa izpusti **USB**. Če je **Omrežje** edini preostali prenos, je izbirnik skrit.

> 💡 **Namig:** Če se vaše vozlišče ne prikaže, preverite, ali ni že povezano z drugim telefonom, ali pa je preveč oddaljeno.

Zaslon imenuje vse, kar na strani aplikacije blokira iskanje, s predlogom za rešitev:

| Kaj vidite | Kaj to pomeni |
|---|---|
| Kartica, ki zahteva **Bližnje naprave** | Dovoljenje ni bilo odobreno. **Odobri dovoljenje** ga zahteva; ko Android preneha vprašati, se gumb spremeni v **Odpri nastavitve**. |
| **Bluetooth je izklopljen** | Adapter je onemogočen — kartica odpre nastavitve Bluetootha. |
| **Iskanje Bluetooth potrebuje tudi lokacijske storitve** | Samo Android 11 in starejši: dovoljenje je odobreno, vendar je sistemsko stikalo za lokacijo izklopljeno. |
| Ni kartice in pod glavo **Nobena Bluetooth naprava ni bila zaznana** | Na tej strani ni nič, kar bi blokiralo iskanje. Vozlišče je preveč oddaljeno, izklopljeno ali že povezano drugje. |

Razlaga je v tej kartici, ne v gumbu za iskanje: če ste enkrat zavrnili dovoljenje, tapnitev **Išči Bluetooth naprave** ponovno neposredno vpraša Android.

### Stanje povezave

Ikona zavihka **Povezava** v navigacijski vrstici prikazuje stanje povezave z barvo:

| Ikona | Stanje | Opis |
|------|-------|-------------|
| 🟢 | Povezano | Aktivna povezava z vozliščem. Značka prikazuje uporabljen prenos: Bluetooth, Wi-Fi ali USB |
| 🟠 | Povezovanje | Povezovanje, nalaganje konfiguracije vozlišča in seznama vozlišč ali ponovno povezovanje po prekinitvi s odštevanjem do naslednjega poskusa |
| 🔴 | Brez povezave | Ni aktivne povezave ali je aplikacija po napaki nehala poskušati. Tapnite **Poveži**, da poskusite znova |
| 🟡 | Naprava spi | Vozlišče za varčevanje z energijo je prekinilo povezavo Bluetooth in spi. Aplikacija čaka, da se zbudi in se ponovno poveže, ne pa da bi odpovedala |

To so štiri stanja, ki jih aplikacija prikazuje. „Naprava spi“ je običajno pri konfiguracijah za varčevanje z energijo in ne zahteva nobenega ukrepa.

Med povezovanjem kaže indikator stanja trenutno stanje povezave — tapnite **Ustavi povezovanje**, če želite poskus prekiniti:

![Stanje povezovanja](../../assets/screenshots/connections_connecting.png)

Vrstica stanja navaja korak, ki teče: povezovanje z radiom, nato nalaganje njegove konfiguracije in seznama vozlišč. Korak, ki traja manj kot pol sekunde, se preskoči in ne bliskne na zaslonu. Po prekinitvi odšteva do naslednjega poskusa. **Čaka na povezavo** pomeni, da drug del aplikacije uporablja povezavo, na primer posodobitev vdelane programske opreme prek USB; povezava se začne, ko se to konča. Ko poskus ne uspe, vrstica pod njim pove razlog:

| Sporočilo | Kaj storiti |
|---|---|
| Radia ni mogoče najti | Vklopite vozlišče in se mu približajte. |
| Povezave ni bilo mogoče vzpostaviti | Prekinite povezavo vozlišča z drugo aplikacijo ali napravo. Sicer se mu približajte ali pozabite vozlišče v nastavitvah Bluetootha in ga ponovno seznanite. |
| Radio zahteva seznanjanje | Seznanite se, ko sistem vpraša, s kodo PIN z zaslona vozlišča ali z njegovo fiksno kodo PIN, če je nastavljena. |
| Radio je povezavo zavrnil | Običajno manjka seznanjanje: poskusite znova in vnesite kodo PIN, ko jo zahteva. |
| Seznanjanje ni uspelo | Preverite kodo PIN in se ponovno seznanite. |
| Povezava je bila prekinjena | Približajte se. Aplikacija nenehno poskuša znova. |
| Bluetooth je izklopljen | Vklopite ga. Na Androidu 11 in starejših sporočilo navaja tudi lokacijske storitve, ki jih iskanje tam potrebuje. |

Sistemsko sporočilo o napaki platforme gre v dnevnik aplikacije, ne na kartico.

Ko ste povezani, kartica povezave prikazuje ime vozlišča in različico firmwarea, moč signala prek Bluetootha ter predpostavljeno konfiguracijo modema LoRa in regijo, na primer „Dolgi doseg - Hitro · Združene države“. Vozlišče z lastnimi nastavitvami modema prikaže **Po meri** namesto predpostavljene konfiguracije. Tapnite vrstico predpostavljene konfiguracije, da odprete zaslon LoRa.

Če vozlišče še ni izbrano, kartica povezave prikaže **Ni izbrane naprave**. Podokno, kjer ni nič za prikazati, to pove pod svojo glavo s namigom:

| Podokno | Kaj prikazuje |
|---|---|
| Bluetooth | **Nobena Bluetooth naprava ni bila zaznana** in „Prepričajte se, da ste v dosegu naprave.“ Iskanje začnete v glavi. |
| Omrežje | **Nobena omrežna naprava ni bila zaznana** in „Prepričajte se, da ste povezani v isto omrežje kot naprava.“ Prikaže se samo, dokler nič ni bilo odkrito in je seznam **Nedavne omrežne naprave** prazen. Pod njim ostane **Dodaj napravo ročno…**. |
| USB | **Nobene naprave USB ni bilo zaznane** in „Priključite napravo s podatkovnim kablom USB, da uporabite serijski prenos.“ V brskalniku **Ni dodanih serijskih naprav**, ki kaže na **Dodaj serijsko napravo…**. |

### Odpravljanje težav z Bluetoothom

- **Vozlišče ni najdeno:** Izklopite in znova vklopite Bluetooth. Na Androidu 11 in starejših preverite, ali so sistemske lokacijske storitve vklopljene. Te različice brez njih ne vrnejo rezultatov iskanja.
- **Iskanja Bluetooth ni bilo mogoče začeti:** Poskusite znova, in če se napaka ponovi, izklopite in vklopite Bluetooth.
- **Povezava se prekinja:** Približajte se vozlišču in preverite, ali je prisotno motenje.
- **Seznanjanje ni uspelo ali se ni končalo:** Preverite, ali je odobreno dovoljenje **Bližnje naprave**, nato se ponovno seznanite.
- **Seznanjanje zavrnjeno:** V nastavitvah Bluetootha v Androidu pozabite napravo in poskusite znova.
- **Stabilne povezave tudi po ponovnih poskusih ni bilo mogoče vzpostaviti:** Aplikacija je po treh neuspelih rokovanjih nehala poskušati. Vozlišče, ki tu stalno odpove, se običajno sesuje ob ponovni povezavi. Vozlišče izklopite in ponovno vklopite, nato ga na zavihku **Povezava** tapnite, da začnete nov poskus.

## USB serijski prenos

Povezave USB so žični način, uporaben za računalnik ali kadar Bluetooth ni na voljo.

### Nastavitev

1. Vozlišče priključite na telefon s podatkovnim kablom USB. Kabli samo za polnjenje nimajo podatkovnih žil, zato se vozlišče na takšnem kablu nikoli ne prikaže na seznamu.
2. Aplikacija zahteva dovoljenje za USB. Tapnite **Dovoli**.
3. Povezava se vzpostavi samodejno.

> ℹ️ **Opomba:** Povezave USB na napravah Android zahtevajo podporo OTG.

### Odpravljanje težav z USB

- **Dovoljenje za USB zavrnjeno:** Izklopite vozlišče in ga ponovno priključite. Android ob ponovni povezavi vpraša znova.
- **Vozlišče ni na seznamu:** Preverite, ali kabel prenaša podatke, ne samo napajanja, in ali telefon podpira OTG.

## TCP/IP (omrežje)

Nekatera vozlišča mreže podpirajo povezljivost Wi-Fi/Ethernet, kar omogoča povezave na osnovi TCP v vašem lokalnem omrežju. Najprej povežite vozlišče z omrežjem. Povežite se z njim prek Bluetootha ali USB, odprite **Nastavitve → Konfiguracija naprave → Omrežje** in v razdelku **Možnosti Wi-Fi** vklopite **WiFi omogočen** ter vnesite **SSID** in **Geslo**. Zaslon Omrežje se prikaže samo pri vozliščih, katerih strojna oprema podpira Wi-Fi ali Ethernet. Ko ima vozlišče naslov, se vrnite in se z njim povežite prek omrežja.

### Povezava prek omrežja

1. Prepričajte se, da je vozlišče v istem lokalnem omrežju kot vaš telefon ali računalnik.
2. Na zavihku **Povezava** v izbirniku prenosa izberite **Omrežje**.
3. Vozlišče izberite na enega od dveh načinov:
   - **Išči omrežne naprave**: vklopite to možnost, da samodejno odkrijete vozlišča, ki se oglašajo v lokalnem omrežju (mDNS / `_meshtastic._tcp`). Odkrite naprave se prikažejo na seznamu; tapnite eno, da se povežete.
   - **Dodaj napravo ročno…**: vnesite IP naslov (ali ime gostitelja) vozlišča in vrata (privzeto: `4403`) ali URL `ws://` ali `wss://`, da dosežete vozlišče prek WebSocketa (spodaj).
4. Prej uporabljeni omrežni naslovi so zapomnjeni pod **Nedavne omrežne naprave** za ponovno povezavo (dotaknite se in držite, da enega odstranite).

### WebSocket

Vozlišče, katerega firmware streže API telefona WebSocket, odgovarja na `/api/v1/ws`. Izdani firmware tega še ne streže. Vnesite njegov naslov kot URL, na primer `ws://192.168.1.50` ali `wss://meshtastic.local:9443`. Pot je privzeto `/api/v1/ws`, vrata pa vpišete v URL, zato polje za vrata ni uporabljeno. Vozlišča uporabljajo samopodpisano potrdilo, ki ga aplikacija ne zaupa, zato na Androidu in računalniku se povežite z `ws://`.

Če vozlišče na `/api/v1/ws` nima ničesar, aplikacija sporoči, da firmware še ne podpira povezav WebSocket, in naj posodobite firmware ali se povežite prek TCP. Če zavrne povezavo iz drugega razloga ali ima naslov drugačno pot, aplikacija sporoči, naj preverite, ali je pot `/api/v1/ws` in ali firmware vozlišča ima API WebSocket. Aplikacija zavrne naslov WebSocket na vratih `4403`, to je TCP API vozlišča, in tudi naslov, katerega shema ne ustreza vratom: `ws://` na `443` ali `9443`, vratih, na katerih firmware streže TLS. Naslova, ki se razlikujeta samo po velikosti črk v shemi ali gostitelju ali po privzetih vratih (`80` za `ws://`, `443` za `wss://`), sta ista naprava.

Odkrivanje omrežja uporablja mDNS, ki deluje samo, kadar sta telefon in vozlišče v istem podomrežju. Če telefon sploh ni na Wi-Fi, aplikacija opozori, da iskanje v omrežju morda ne bo nič našlo. Na Androidu 17 in novejših aplikacija za dostop do vozlišča v vašem Wi-Fi potrebuje **dovoljenje za lokalno omrežje**, ne samo za odkrivanje, zato ročni vnos naslova ne obide zavrnjenega dovoljenja. Odobrite ga s kartice v podoknu Omrežje ali v razdelku **Dovoljenja** v **Nastavitvah**. Vozlišče z javnim naslovom ali dostopno prek VPN ne potrebuje dovoljenja.

### Kdaj uporabiti TCP

- Vozlišče je v istem lokalnem omrežju
- Testiranje s simuliranim vozliščem
- Okolja, kjer Bluetooth ima težave z motnjami

### Nastavitev Wi-Fi za mPWRD-OS

**Nastavitve → Nastavitev Wi-Fi za mPWRD-OS** je ločeno, ožje orodje. Poverilnice Wi-Fi pošilja prek Bluetootha samo napravam **mPWRD-OS**, z njihovim lastnim protokolom. Ne nastavlja Wi-Fi na običajnem vozlišču mesh. Na voljo je na Androidu, računalniku in spletu.

1. Odprite zaslon in počakajte, da aplikacija išče prek Bluetootha, nato tapnite svojo napravo na seznamu. Vsaka vrstica prikazuje ime naprave in moč signala, ter njen naslov Bluetooth, kjer ga platforma sporoči (Android in računalnik z Linuxom). Na macOS, iOS in v brskalniku platforma naslov skrije, zato izbirate po imenu. Tapnite **Išči znova**, če naprave ni na seznamu. V brskalniku **Izberi napravo** odpre lastni seznam brskalnika.
2. Povezava, ki napravo označi z naslovom, najprej pokaže ta naslov in gumba **Poveži** in **Prekliči**. Primerjajte naslov z naslovom na napravi, nato tapnite **Poveži**. Kjer platforma naslovov ne sporoča, povezave ni mogoče uporabiti: zaslon to sporoči, napravo pa izberete sami.
3. Tapnite **Išči omrežja**, nato izberite omrežje iz **Razpoložljiva omrežja**, ali vklopite **Skrito omrežje** in v **Ime omrežja (SSID)** vpišite ime.
4. Vnesite **Geslo** in tapnite **Uveljavi**.
Ko se naprava pridruži omrežju, zaslon prikaže **Naprava povezana** z njenim **IP naslovom** (**IP ni na voljo**, če ga ni sporočila), in kartico **Dokončaj nastavitev naprave** s privzeto prijavo ter gumbom **Odpri odjemalec SSH**. Za spremembo privzetega uporabniškega imena in gesla se prijavite prek SSH.

Če iskanje sporoči **Omrežij ni bilo najdenih** ali sploh ne uspe, približajte telefon napravi in ponovno iščite. Če se prikaže **Nastavitev Wi-Fi ni bilo mogoče uveljaviti**, preverite geslo in poskusite znova.

## Po prvi povezavi

Biti povezan ne pomeni, da lahko tudi oddajate.

Vozlišče iz tovarne nima nastavljene regije LoRa in ne oddaja, dokler je ne nastavite. Ob prvi povezavi s takim vozliščem aplikacija odpre vodeno nastavitev, zavihek **Povezava** pa prikaže kartico **Nastavi regijo**, ki vodeno nastavitev ponovno odpre. Nastavitev se začne z uvodom (**Naprej**, ali **Ne zdaj**, če želite zapustiti) in vas vodi skozi štiri izbire pred povzetkom:

1. **Regija.** V seznamu poiščite regijo, v kateri ste. Aplikacija predlaga tisto, ki ustreza vašim jezikovnim in regijskim nastavitvam; potrdite jo ali izberite drugo. **Naprej** ostane nedostopen, dokler ni izbrana regija.
2. **Predpostavljena konfiguracija.** Predpostavljena konfiguracija modema določa doseg in hitrost mesha, vsi v mesh pa uporabljajo isto. **Shrani** zapiše regijo in predpostavljeno konfiguracijo skupaj. Na firmwareu starejšem od 2.8 se vozlišče po shranjevanju znova zažene, nastavitev pa se nadaljuje, ko se ponovno poveže.
3. **Ime.** Vnesite imena, ki jih drugi vidijo na seznamih vozlišč in na zemljevidih. Na firmwareu, ki to ponuja, stran ima tudi **Sporočilo o stanju**. **Shrani** zapiše imena, **Preskoči** pa gre naprej brez shranjevanja. Operaterji z licenco to stran preskočijo.
4. **Bližnje mreže.** Na vozlišču z modulom [Mesh Beacon](discovery#mesh-beacon) vklopite **Poslušaj svetilnike**, da ohranite vabila bližnjih mrež, nato tapnite **Pridruži se** ali **Dodaj kanal** pri tisti, ki ste jo slišali.

Nastavitev piše samo v vozlišče, s katerim ste povezani, in samo dokler ta povezava traja. Če nastavitev zaprete, je aplikacija za to vozlišče ne bo več sama odprla. Ko je regija nastavljena, kartica ni več prikazana. Zaslon **Nastavitve** ima vrstico za vaše vozlišče, ki piše **Nastavi radio**, dokler regija ni nastavljena, in **Uredi nastavitve radia** potem.

Ko je regija nastavljena, zavihek vas tudi opozori, če je vozlišče samo za sprejem: kartica **Oddajanje je onemogočeno** z besedilom „Ta naprava lahko sprejema, vendar prek LoRa ne bo nič oddajala.“ Tapnite jo, da odprete zaslon LoRa, in ponovno vklopite **Oddajanje omogočeno**. Nenastavljena regija že sama ustavi oddajanje vozlišča, zato aplikacija to imenuje najprej in kartico oddajanja zadrži, dokler ne nastavite regije.

Te kartice se prikažejo samo za vozlišče, s katerim ste povezani, kadar ni v upravljanem načinu in so njegove nastavitve nastavljive.

Za več informacij glejte [Nastavitve — Radio in uporabnik](settings-radio-user#nastavitve-lora).

### Prosojni način

Vozlišče v prosojnem načinu je radio za drug program, na primer meshtasticd. Surove okvirje LoRa posreduje temu programu in nič drugega, zato sporočila, položaji, posodobitve vozlišč in oddaljeno upravljanje iz aplikacije ne delujejo.

Ko se povežete z vozliščem, na katerem je prosojni način vklopljen, aplikacija prikaže obvestilo z dvema izbirama:

- **Izklopi** prosojni način izključi in pusti vse druge nastavitve LoRa, kot so bile. To ustavi vsakega gostitelja, ki vozlišče uporablja kot svoj radio. Aplikacija sporoči uspeh, ko vozlišče potrdi, da je nastavitev izklopljena. Če vozlišče še vedno prijavi, da je vklopljena, ali ne odgovori, obvestilo to pove in ponudi **Poskusi znova**.
- **Pusti vklopljeno** zapre obvestilo. Kartica **Prosojni način je vklopljen** ostane na zavihku **Povezave** za preostanek povezave; tapnite jo, da obvestilo ponovno odprete. Obvestilo se vrne tudi ob naslednji povezavi z vozliščem.

Dokler je prosojni način vklopljen, sestavljalnik sporočil nadomesti vrstica, ki pove, da je pošiljanje izklopljeno, ponovno pošiljanje ali odziv pa sta zavrnjena z istim razlogom. Odgovor, vpisan v obvestilo o sporočilu, je prav tako zavrnjen, obvestilo pa pove zakaj.

Nastavitev lahko spremenite tudi v **Nastavitve → LoRa**, na kartici **Napredno**, za vozlišče, s katerim ste povezani. Izklop tam se potrdi enako: obvestilo nastavitev prebere in prijavi rezultat. Vklop se prav tako potrdi: shranjevanje se konča, ko vozlišče prijavi, da je prosojni način vklopljen. Firmware, ki prosojnega načina ne podpira, nastavitev prezre, shranjevanje pa to tudi sporoči.

Zamenjava kanalov iz povezave ali QR kode ali uvoz konfiguracijske datoteke pusti prosojni način na vozlišču takšen, kot je.

## Prilagodljiva obvestila

Na Androidu 16 in novejših ima **Nastavitve** vrstico **Prilagodljiva obvestila** tik nad informacijskim razdelkom (ob upravljanju obvestil aplikacije). Vrstica v vrstico stanja in obvestilo storitve da eno stvar, ki jo izberete:

- **Stanje mesh:** vse o vašem vozlišču — povezava, koliko vozlišč je na spletu, neprebrana sporočila, baterija, čas delovanja, obremenitev kanala in zrak, promet (poslano, prejeto, slabo, podvojeno, posredovano), raven hrupa in obremenitev strojne opreme: procesor (CPU), RAM, flash, PSRAM in moč signala Wi-Fi (kar vozlišče sporoča). Vrstica stanja prikaže vozlišča na spletu, na primer `5/12`.
- **Sledi vozlišču:** baterija izbranega vozlišča, signal, vloga, obremenitev kanala in zraka, promet ter obremenitev procesorja in pomnilnika (kar je vozlišče zadnje poslalo), kdaj je bilo nazadnje slišano, njegovi skoki in razdalja od vašega vozlišča. Vrstica stanja prikaže njegovo baterijo ali koliko je minilo od zadnjega slišanja, če baterije ne sporoča. Izberite vozlišče s seznama, kjer so najprej priljubljena, nato zadnje slišana, ali ga poiščite po imenu.

Tapnite vrstico, da začnete eno, preklopite na drugo ali ustavite. Hkrati teče samo ena, izklopljena pa je, dokler je ne zaženete. V podrobnostih vozlišča **Sledi v prilagodljivih obvestilih** začne sledenje temu vozlišču neposredno.

Dokler teče, vrstica pove, kaj prikazuje, in ima gumb **Ustavi**, obvestilo storitve pa ima dejanje **Ustavi prilagodljiva obvestila**. Oboje jo konča in pusti radio povezan; obvestilo se vrne v običajno stanje povezave in statistike mesha.

Prekinjena povezava jo pusti delovati in prikazuje stanje povezave, dokler vozlišče ne vrne. Prekinitev povezave, preklop vozlišča ali brisanje ali ignoriranje sledenega vozlišča jo ustavi. Če vrstica pove, da so prilagodljiva obvestila za aplikacijo izklopljena, jo Android prikaže kot običajno obvestilo, dokler v sistemskih nastavitvah ne dovolite obvestil.

## Obnašanje ob ponovni povezavi

Aplikacija se ob zagonu ponovno poveže z zadnjim izbranim vozliščem. Prenos lahko kadarkoli zamenjate na zavihku **Povezava**.

Vozlišče streže eno povezavo WebSocket naenkrat. Ko jo vzame druga aplikacija („Druga aplikacija je prevzela povezavo WebSocket tega radia“) ali jo vozlišče zapre zaradi predolgega sporočila, se aplikacija ne poveže sama, tudi ko se omrežje vrne. Za ponovni prevzem se povežite znova z zavihka **Povezava**.

Če želite prekiniti povezavo, tapnite gumb za prekinitev na zavihku **Povezava**:

![Prekinitev povezave z vozliščem](../../assets/screenshots/connections_disconnect.png)

## Hitra nastavitev (ploščica)

Na Androidu lahko v **Hitre nastavitve** dodate ploščico **MT_SW_APP**: povlecite navzdol zaslon z obvestili, tapnite gumb za urejanje (svinčnik) in ploščico povlecite na mesto.

- **Povezano** - ploščica je vklopljena in prikazuje kratko ime vašega vozlišča. Tapnite jo, da prekinete povezavo, enako kot gumb za prekinitev na zavihku **Povezava**.
- **Povezovanje** - ploščica je vklopljena in piše „Povezovanje“. Tapnite jo, da prekličete.
- **Brez povezave** ali **Naprava spi** - ploščica je izklopljena. Tapnite jo, da se ponovno povežete z vozliščem, ki ste ga nazadnje izbrali.
- **Ni izbrane naprave** - tapnite ploščico, da odprete zavihek **Povezava** in izberete vozlišče.

Prekinitev povezave pozabi izbrano vozlišče, zato po prekinitvi ploščica odpre zavihek **Povezava**. Če Android aplikaciji ne dovoli ponovne povezave v ozadju, ploščica namesto tega odpre aplikacijo in se povezava začne od tam. Na zaklenjenem telefonu ploščica najprej zahteva odklep.

## Povezave na računalniku

Na računalniku (Linux/macOS/Windows) aplikacija podpira:
- **Bluetooth (BLE)** — prek knjižnice Kable; deluje na macOS, Linuxu in Windows
- **USB serijski prenos** — glavna žična povezava
- **TCP/IP** — za vozlišča, povezana z omrežjem, ali [WebSocket](#websocket) z URL `ws://`

Za podrobnosti, značilne za platformo, in bližnjice na tipkovnici glejte [Namizno aplikacijo](desktop).

## Povezave v spletu

Spletna aplikacija doseže radio prek lastnih vmesnikov brskalnika za Bluetooth in serijska vrata ter prek [WebSocketa](#websocket) v omrežju, zato je na voljo, kar podpira brskalnik:

| Prenos | Deluje v |
|---|---|
| Bluetooth | Chrome, Edge in Opera na Windows, macOS, ChromeOS in Androidu. Chrome na Linuxu potrebuje `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serijski prenos | Chrome, Edge in Opera na računalniku. |
| Omrežje | Vsak brskalnik, do vozlišča, ki streže API telefona WebSocket. Brskalnik ne more odpreti povezave TCP na vratih `4403`. |

Izbirnik prikaže samo prenose, ki jih ima ta brskalnik, kartica pa pove, kaj manjka in kateri brskalniki to imajo. Firefox in Safari nimata ne Bluetootha ne serijskih vrat, zato ponujata samo **Omrežje**.

- **Bluetooth:** **Išči Bluetooth naprave** odpre izbirnik naprav brskalnika. Izbira vozlišča tam je izbira, aplikacija se takoj poveže. Vozlišče, ki zahteva seznanjanje, sistem vpraša za kodo PIN, tisto z zaslona vozlišča ali njegovo fiksno kodo PIN.
- **USB serijski prenos:** brskalnik prikaže samo vrata, ki ste temu spletnemu mestu dovolili uporabljati, zato se priključeno vozlišče ne prikaže samo od sebe. **Dodaj serijsko napravo…** odpre izbirnik vrat brskalnika, filtriran na čipe in plošče USB serijskih vrat, ki jih vozlišča mesh uporabljajo, in poveže z vrati, ki jih izberete. **Pokaži vsa serijska vrata…** ga odpre brez filtra. Znana plošča se prikaže z imenom, na primer RAK4631, druga vrata pa z oznako čipa ali ID-jem USB.
- **Omrežje:** **Dodaj napravo ročno…** sprejme URL `ws://` ali `wss://` ali samo gostitelja. Samo gostitelj na vratih `443` ali `9443`, vratih, na katerih firmware streže TLS, se poveže z `wss://`, na vratih `80` pa z `ws://`; na drugih vratih uporabi `wss://`, če je sama stran odprta prek `https://`, sicer `ws://`. Pri meshtasticd uporabite vrata `9443`: njegova navadna `HTTPPort` posluša samo na samem vozlišču, razen če je nastavljen `HTTPBindAll`. Naslov IPv6 gre v oklepaje, na primer `[fd00::1]`. V brskalniku iskanja omrežja ni. Naslov `wss://` najprej potrebuje sprejeto potrdilo vozlišča: v zavihku odprite `https://` in naslov ter vrata vozlišča, na primer `https://192.168.1.50:9443`, ter sprejmite opozorilo. Chrome ob prvem dostopu strani, odprte prek `https://`, do vozlišča vpraša za dovoljenje za dostop do lokalnega omrežja; nekateri brskalniki blokirajo naslov `ws://` s takšne strani, zato tam uporabite `wss://`. Brskalnik ne pove strani, zakaj je WebSocket odpovedal, zato sporočilo aplikacije navede, kaj preveriti za naslov, ki ga je poskusila.

## Sorodne teme

- [Začetek](onboarding) — prva nastavitev in dovoljenja ob zagonu
- [Nastavitve — Radio in uporabnik](settings-radio-user) — Bluetooth, regija in omrežna konfiguracija
- [Sporočila in kanali](messages-and-channels) — pošiljanje prvega sporočila, ko je vozlišče povezano
- [Vozlišča](nodes) — poglejte, kdo je še v vašem mesh
- [Namizna aplikacija](desktop) — podrobnosti povezave na računalniku
- [Podprte naprave](https://meshtastic.org/docs/hardware/devices) — celoten seznam združljivih vozlišč na meshtastic.org
