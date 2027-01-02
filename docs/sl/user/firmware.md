---
title: Posodobitve vdelane programske opreme
parent: Uporabniški priročnik
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Posodobitve vdelane programske opreme

Vaše vozlišče mesh ohranjajte z najnovejšo vdelano programsko opremo zaradi novih funkcij, popravkov napak in boljše varnosti.

## Preverjanje posodobitev

1. Odprite **Nastavitve** za povezano vozlišče in pod **Napredno** tapnite **Posodobitev firmwarea**. Vnos se prikaže samo pri vozliščih, ki podpirajo posodobitve OTA.
2. Zaslon se odpre s kartico za vaš radio: njegova slika in ime, firmware, ki ga zdaj uporablja, ter kako se izbrana izdaja primerja: **Posodobljeno**, **Na voljo je različica X** ali **Različica X je starejša od tega firmwarea**, če bi namestitev pomenila nazaj na starejšo različico. **Napredno** na kartici prikaže ciljni PlatformIO in arhitekturo, za podporo.
3. Pod kartico izberite kanal izdaj. Opombe k izbrani izdaji so pod gumbom **Posodobi**. Novejša različica je takoj na vrhu in privzeto izbrana, tudi pri MT_SW_FIRMWARE, nove plošče iz izdaje pa se na seznamu pojavijo brez posodobitve aplikacije.

![Kartica radia s posodobitvijo na voljo](../../assets/screenshots/firmware_radio_card.png)

Aplikacija vas tudi obvesti, kadar je povezano vozlišče za najnovejšo stabilno izdajo. Zavihek **Povezava** prikaže kartico **Na voljo je posodobitev firmwarea**, ki navaja nameščeno in stabilno različico, obvestilo pa to pove enkrat na vozlišče in izdajo. Gumb na kartici piše **Posodobi**, kadar lahko aplikacija posodobi vozlišče prek trenutne povezave, in odpre zaslon Posodobitev firmwarea z izbrano stabilno izdajo. Piše **Odpri flasher MT_SW_APP**, kadar tega ne more.

## Načini posodobitve

Zaslon Posodobitev firmwarea izbere način glede na to, kako je vozlišče povezano. Gumb **Posodobi** ima ikono načina: Bluetooth, Wi-Fi ali USB.

| Povezava | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Omrežje | — | Wi-Fi OTA | — |
| USB | Prenos datotek USB | — | Prenos datotek USB |

Kjer tabela nima načina, zaslon sporoči, da posodobitve firmwarea prek te povezave niso podprte. Povežite se drugače ali uporabite [spletni flasher](https://flasher.meshtastic.org).

### OTA (po zraku) prek Bluetootha

Najpogostejši način posodobitve za uporabnike Androida:

> ⚠️ **Opozorilo:** Prekinitev posodobitve firmwarea lahko vozlišče pusti nezmožno zagona. Telefon ali računalnik in obe napravi ohranjajte v bližini in napajani, dokler posodobitev ne konča.

1. Prepričajte se, da je vozlišče povezano prek Bluetootha.
2. Pojdite na zaslon Posodobitev firmwarea.
3. Izberite **Stabilno**, **Alfa**, **Nočno** ali **Lokalna datoteka**, nato izberite želeno različico firmwarea.
4. Preverite seznam **Preden posodobite, se prepričajte, da:** nad gumbom: radio je napolnjen ali priključen na napajanje, telefon ali računalnik ostaja blizu njega in aplikacija ostane odprta, dokler se ne konča. Prek Wi-Fi druga vrstica pravi „vaš telefon ali računalnik in naprava ostajata v istem omrežju“, prek USB pa „kabel ostane priključen“.
5. Tapnite **Posodobi**. Posodobitev se začne takoj. Z vklopljeno možnostjo **Izbriši napravo med posodobitvijo** vas **Izbrisati in posodobiti?** najprej vpraša. Pri **Lokalna datoteka** gumb piše **Izberi lokalno datoteko** in odpre izbirnik datotek.
6. Počakajte, da se posodobitev konča. Zaslon pove korak, na katerem je: **Pripravljam vaš radio**, nato **Pošiljam firmware**, nato **Ponovno zaganjam vaš radio**. Medtem ko aplikacija komunicira z radiom, **Podrobnosti** pokažejo, kaj v tistem trenutku počne.

![Seznam pred gumbom Posodobi](../../assets/screenshots/firmware_checklist.png)

![Pošiljanje firmwarea z napredkom prenosa](../../assets/screenshots/firmware_sending.png)

Medtem ko se posodobitev prenaša, obdeluje, pošilja ali preverja, zaslon ostane prižgan. Med posodobitvijo, vključno s pregledom zagonskega nalagalnika, gumb nazaj v sistemu ali poteza in puščica v zgornji vrstici vprašata **Ustaviti posodobitev?** z gumboma **Ustavi** in **Nadaljuj**. Vozlišče, ki je sredi posodobitve, ostane v načinu posodabljanja, dokler posodobitve ne končate ali je ne obnovite. Lahko tapnete tudi **Predvajaj Chirpy Hop**, kratko igro teka: tapnite za skok, povlecite navzdol za počep. Napredek posodobitve ostane viden nad igro, gumb nazaj pa vrne na zaslon posodobitve. Ko se posodobitev konča ali ne uspe, se igra ustavi in ponudi **Nazaj na posodobitev**. Vaš najboljši rezultat se shrani na tej napravi.

![Firmware preverja posodobitve](../../assets/screenshots/firmware_checking.png)

Nekatere plošče imajo zagonski nalagalnik, ki ne more sprejeti posodobitve prek Bluetootha. Za te zaslon pred začetkom prikaže opozorilno kartico, kjer obstaja, z namigom za ploščo. **Ne pokaži znova za to napravo** to skrije za to vozlišče. Kadar standardni nalagalnik nRF omeji hitrost prenosa, zaslon to pove med prenosom in ponovno na zaslonu uspeha, s povezavo do nalagalnika nRF52 Meshtastic, ki Bluetooth posodobitve precej pospeši.

#### Izbriši napravo med posodobitvijo

Kjer aplikacija to ponuja, se nad gumbom za posodobitev prikaže stikalo **Izbriši napravo med posodobitvijo**. Gre za izbiro za vsako posodobitev posebej in se nikoli ne shrani.

| Način | Kaj brisanje naredi |
|---|---|
| BLE / Wi-Fi OTA | Ko je posodobitev preverjena, napravo povrne na tovarniške nastavitve. Odstranijo se vse nastavitve in seznanitve Bluetooth. |
| USB | Popolnoma izbriše flash naprave, nato namesti izbrani firmware od začetka. |

Ni na voljo za lokalno datoteko firmwarea ali med obnovitveno posodobitvijo; brisanje prek USB izvede spodnje zaporedje vzdrževanja (Android in računalnik). Prek USB je na voljo samo za vozlišča nRF52 in RP2040, in kadar aplikacija ne more varno izbrisati vozlišča, je stikalo prikazano onemogočeno z razlogom. Po tem je treba napravo znova nastaviti — in znova seznaniti.

### Neznana strojna oprema: izbira vrste

Kadar aplikacija ne more ugotoviti, kaj je strojna oprema (plošča po meri / PRIVATE_HW ali vrata oziroma naprava, izbrana brez povezave), zaslon posodobitve prikaže gumbe **ESP32**, **nRF52** in **RP2040**. Izbira določi, kateri namestitveni program se uporabi; nato izberete svojo datoteko. Vrsta, ki prek trenutne povezave ne more dobiti firmwarea, je zatemnjena. Vse različice (kabel, kjer sistem to podpira). Brez povezave se gumbi prikažejo šele, ko na koncu seznama modelov izberete **Ni na seznamu (DIY ali drugo)**. Vprašanje in ta vnos se prikažeta samo z lokalno datoteko, saj za tako ploščo ni ničesar za prenos.

### ESP32 prek Bluetootha brez povezave z aplikacijo

Delujoč ESP32, ki ni povezan z aplikacijo, lahko izberete na seznamu naprav Bluetooth (zavihek „Druga naprava“), mu dodelite model in naložite datoteko. Aplikacija nato napravi pošlje ukaz za način OTA neposredno in datoteko zapiše prek Bluetootha.

Deluje samo, če naprava že ima particijo OTA (to je odvisno od tega, kako je bila nameščena; aplikacija tega ne more spremeniti). Brez nje naprava zavrne in nič se ne spremeni. Ne deluje tudi na napravi z vklopljenim upravljanim načinom. Če particije OTA ni, povežite napravo s kablom in opravite polno namestitev v aplikaciji (tovarniška / polna datoteka, tudi lastno polno datoteko iz naše distribucije). Polna namestitev izbriše nastavitve, kanale in ključe, zato najprej shranite varnostno kopijo podatkov. Po tem je particija OTA na voljo.

### OTA prek Wi-Fi (ESP32 v omrežju)

Kadar je vozlišče ESP32 povezano z omrežjem in ne prek Bluetootha, aplikacija ponudi **Wi-Fi OTA**, ki isto posodobitev pošlje prek TCP:

1. Povežite se z vozliščem prek omrežja (glejte [Povezave](connections)).
2. Odprite zaslon Posodobitev firmwarea in izberite različico.
3. Tapnite **Posodobi**. Vozlišče in telefon ali računalnik ostanita v istem omrežju med celotnim prenosom.

Wi-Fi OTA namesti sliko aplikacije ESP32, datoteko `.bin`, namesto `.uf2`, ki ga uporablja posodobitev USB. Aplikacija za vas izbere pravo datoteko iz izdaje.

#### Prvič na ESP32 z firmwareom MT_SW: polna datoteka (`-full.bin`)

Posodobitev po zraku (OTA) iz te aplikacije na ESP32 deluje šele, ko enkrat naložite posebno polno datoteko (`-full.bin`).

- To datoteko naložite z spletne strani: izvirnega spletnega flasherja ali drugega. Nalaganje iz te aplikacije ne bo delovalo.
- **Opozorilo:** datoteka izbriše vse nastavitve naprave. Najprej naredite varnostno kopijo nastavitev, nato naložite datoteko in nato nastavitve obnovite.
- Po tem vsaka naslednja posodobitev prek Wi-Fi iz te aplikacije deluje.
- Če ste izvirni firmware že naložili s spletnim flasherjem in uporabili možnost brisanja, je to urejeno in lahko takoj posodobite.
- Če za svojo napravo potrebujete `-full.bin`, vprašajte ekipo MT_SW in jim povejte, katero strojno opremo imate.

Enake informacije se prikažejo na zaslonu Posodobitev firmwarea, ko za ESP32 izberete **Lokalna datoteka**.

### ESP32 prek USB (Android in računalnik)

**Izbira in orodja:** „Posodobitev programske opreme“ ali „Popolna namestitev“; napredne nastavitve so za zobnikom.

**Orodja ESP32 (Android in računalnik).** Samodejna varnostna kopija nastavitev pred nalaganjem (mogoče izklopiti), preverjanje, ali datoteka ustreza particiji, polna varnostna kopija pomnilnika v datoteko, informacije o čipu in serijski monitor. Na napravi ni bilo preizkušeno. Varnostne kopije vsebujejo ključe naprave, ne delite jih.

**Več možnosti ESP32 prek USB.** Za zobnikom ESP32: stisnjen prenos (privzeto vklopljen), hitrost do 921600, pripravljeni naslovi za dodatne datoteke in brisanje pomnilnika s potrditvijo. Velikost flasha se prebere iz čipa. Na napravi ni bilo preizkušeno.

**Čista namestitev iz izdaje prek USB.** Ko je vklopljena polna namestitev, aplikacija sama prenese .factory.bin naprave. Na napravi ni bilo preizkušeno.

Napravo povežite s kablom in se nanjo povežite prek USB. Navadna datoteka aplikacije zapiše samo aplikacijo. Tovarniške in polne datoteke potrebujejo „Popolno namestitev“. Napredni način dovoli naslov, več datotek, brisanje flasha (samo za popolno namestitev) in hitrejše pisanje. iPhone/iPad tega ne dovolita.

### Posodobitev prek USB v aplikaciji

Kadar je vaše vozlišče nRF52 ali RP2040 povezano prek **USB/serijsko** (namesto Bluetootha), zaslon Posodobitev firmwarea ponudi **Prenos datotek USB**. Aplikacija napravo znova zažene v načinu posodabljanja, nato prikaže **Posodobitev prek USB** kot oštevilčene korake: prvi, postavitev radia v način posodabljanja, je že opravljen, **Izberi pogon** pa zahteva pogon naprave, nato aplikacija na pogon zapiše datoteko `.uf2`. Na računalniku ta korak piše **Shrani firmware** in datoteko shrani prek izbirnika datotek. Ta možnost se prikaže samo pri povezavi USB/serijsko. Ni na voljo prek Bluetootha, vozlišča ESP32 pa v aplikaciji nimajo poti posodobitve prek USB.

![Posodobitev prek USB kot oštevilčeni koraki, kot jih prikazuje računalnik](../../assets/screenshots/firmware_usb_steps.png)

Spletna aplikacija izvede isto posodobitev prek Web Serial: napravo znova zažene v način DFU in shrani `.uf2` prek pogovornega okna shranjevanja brskalnika; tam izberite DFU pogon naprave. Kjer brskalnik nima pogovornega okna za shranjevanje, datoteka pride kot prenos, posodobitev pa se konča šele, ko jo kopirate na ta pogon. Je edina posodobitev, ki jo spletna aplikacija ponuja; posodobitve prek Bluetootha in vozlišča ESP32 potrebujejo aplikacijo za Android ali računalnik ali [spletni flasher](https://flasher.meshtastic.org). Seznam izdaj se prenese samo na spletnih mestih, ki jih gostitelj firmwarea dovoli, zato se lokalna kopija spletne aplikacije posodablja iz lokalne datoteke.

Nadomestni nalagalnik nRF, dobavljen kot `.zip` (npr. RAK WisBlock RAK4631), ne more biti kopiran na pogon. Uporabite posodobitev nalagalnika v aplikaciji ali zapišite `.zip` z orodjem za serijski DFU, na primer `adafruit-nrfutil`. Nalagalnik, dobavljen kot `update-....uf2`, **lahko** namestite s kopiranjem na pogon; tako deluje posodobitev nalagalnika v sami aplikaciji. Aplikacija prikaže namig, kadar velja pot samo prek serijskih vrat.

### Tovarniško brisanje in posodobitev nalagalnika

Pri povezavi **USB/serijsko** je mogoče naprave nRF52 in RP2040 pobrisati kot del posodobitve — to je izbira **Izbriši napravo med posodobitvijo**, opisana zgoraj na tej strani. Naprave nRF52 dodatno ponudijo **Posodobi nalagalnik**, kjer je za ploščo objavljen posodobljen nalagalnik; naprave RP2040 nimajo nalagalnika Adafruit, zato tega nikoli ne vidijo. Posodobitev namesti [nalagalnik nRF52 Meshtastic](https://github.com/meshtastic/nRF52_Bootloader), izdajo, ki je navedena na kartici.

Obe deluje na Androidu in računalniku (na računalniku izberete mapo pogona naprave). iPhone/iPad ju nimata — na računalniku uporabite [spletni flasher](https://flasher.meshtastic.org).

Pred katerokoli izmed obeh izberite različico firmwarea: aplikacija ju skrije, dokler ni izbrana izdaja, ker se firmware po brisanju naprave ali pisanju novega nalagalnika znova namesti.

Brisanje prek USB in posodobitev nalagalnika zapišeta dve datoteki zapored, zato vas dvakrat vprašajo za pogon posodobitve naprave: enkrat za sliko brisanja ali nalagalnika, nato še za firmware. Vsak prehod prikaže svoje oštevilčene korake. Brisanje se začne takoj, ko tapnete **Izberi pogon** in izberete pogon; posodobitev nalagalnika najprej prikaže nameščeno in najnovejšo različico, nič pa se ne zapiše, dokler ne tapnete **Namesti nalagalnik**. **Preskoči** znova namesti firmware brez njega.

Aplikacija iz pogona, ki ga izberete, prebere `INFO_UF2.TXT`, da potrdi, da gre res za pogon posodobitve naprave, in prepozna ploščo, preden kaj zapiše.

Pri posodobitvi nalagalnika aplikacija iz `INFO_UF2.TXT` prebere tudi nameščeno različico nalagalnika in jo prikaže ob najnovejši izdaji, preden kaj zapiše. Kadar tekoči firmware nalagalnika ne sporoči, se nameščena različica prikaže šele, ko se naprava ponovno zažene v način posodabljanja. Če se različici ujemata, nalagalnik ostane kot je: tapnite **Naprej**, da znova namestite firmware. Sicer izberite **Namesti nalagalnik**, da ga zapišete, ali **Preskoči**, da firmware znova namestite brez spremembe.

![Nameščeni in najnovejši nalagalnik, preden se kaj zapiše](../../assets/screenshots/firmware_bootloader_review.png)

Pri nRF52 mora aplikacija, preden začne, že vedeti, kateri sklad Bluetooth naprava uporablja, ker nalagalnika ne more prebrati, dokler se naprava ne ponovno zažene. Če sklada ne more potrditi, brisanja ne izvede in vas usmeri na [spletni flasher](https://flasher.meshtastic.org). V spletnem flasherju lahko izbira napačnega sklada Bluetooth pusti vozlišče, ki ga je mogoče obnoviti le s strojnim programatorjem.

Ko je pogon berljiv, je način brisanja naprave nRF52 odvisen od njenega nalagalnika:

- **Novejši nalagalniki se izbrišejo sami.** Nalagalnik, ki v `INFO_UF2.TXT` oglašuje podporo za tovarniško brisanje (OTAFIX 2.4 in novejši), sprejme eno samo datoteko za brisanje, neodvisno od plošče. Nalagalnik sam pobriše vaše nastavitve, kanale, ključe in shranjeni seznam vozlišč, nameščeni firmware pusti na mestu in se čez eno ali dve sekundi vrne kot pogon posodobitve za datoteko firmwarea. Na tej poti ni izbire sklada Bluetooth, ki bi jo lahko napačno izbrali.
- **Starejši nalagalniki potrebujejo brisanje, specifično za sklad Bluetooth.** Pri teh aplikacija zapiše majhen program za brisanje, prilagojen skladu Bluetooth vaše naprave, nato ga zažene prek serijskih vrat. Če pogon sporoči drug sklad, kot je pričakovan, aplikacija zavrne, namesto da bi ugibala.

Pot izbere aplikacija glede na to, kaj pogon sporoča; vi je ne izbirate.

Kot prek Bluetootha tudi **Posodobi nalagalnik** vpraša, kateri nalagalnik naj se namesti (glejte spodaj) in kaj naj se vrne: **vašo lastno datoteko .uf2** ali uradno izdajo, ki se zapiše samo, ko jo izberete, po opozorilu.

### Različica nalagalnika in posodobitev prek Bluetootha

Vozlišče nRF52 na firmwareu, ki sporoča različico nalagalnika, jo prikaže med delovanjem. Kartica naprave na zaslonu firmwarea nato prikaže vrstico **Nalagalnik** z najnovejšo izdajo ob njej, na kateri koli povezavi. Vsi nalagalniki pred 2.6.0 sporočajo isto vrednost, zato ti kažejo **Nalagalnik: starejši od 2.6.0**. Vozlišče, ki ne sporoči različice, nima te vrstice.

Zaslon ponudi **Posodobi nalagalnik** prek Bluetootha, kadar veljajo vsi naslednji pogoji:

- vozlišče je povezano prek Bluetootha

Po tapnitvi gumba izberete, **kateri nalagalnik** naj se namesti:

- **Najnovejša različica** (privzeto). Če je naprava že ima, se nič ne zapiše.
- **Druga različica**, tudi starejše, s seznama izdaj, prebranega iz interneta; prenos se preveri z vsoto za preverjanje.
- **Lastna datoteka nalagalnika**: `.zip` prek Bluetootha, `.uf2` prek USB.

Zadnji preneseni paket nalagalnika ostane v aplikaciji: isti lahko namestite znova brez interneta, seznam različic iz zadnjega prenosa pa ostane na voljo. Izvirni firmware se še vedno prenese iz interneta.

Na zaslonu posodobitve **Shranjeni nalagalniki** hrani pakete za največ 5 modelov (ena različica na model) za kraje brez interneta. Shranjen paket se uporabi samodejno. Ko izide novejša različica, **Posodobi** prenese zanjo za shranjene modele, **Zamenjaj** zamenja model z drugim, **Izbriši** pa sprosti prostor. Prinesite svojo datoteko firmwarea.

Pri shranjevanju izberete **model in različico**. Ko izide novejša, zaslon posodobitve vpraša, ali naj jo prenese za vse shranjene modele, za enega ali zdaj ne. **Nalagalnik ročno** (ročno izdelana plošča nRF52 ali plošča brez znanega modela) vam omogoča izbiro modela in različice, prenos enkrat ali shranjevanje ter namestitev s svojo datoteko firmwarea. Ime modela tedaj ni preverjeno: napačna izbira lahko napravo naredi neuporabno.

**nRF s kablom** (Android in računalnik): pri napravi nRF52, povezani ali izbrani s seznama, zaslon posodobitve ponudi **Posodobi nalagalnik** in **Izbriši** (samo brisanje ali brisanje in namestitev firmwarea). Aplikacija napravo sama znova zažene v način posodabljanja (povezano ali izbrano s seznama vrat); če se pogon ne pojavi, dvakrat pritisnite RESET. Nato izberite pogon. Prek Bluetootha lahko nalagalnik namestite tudi na napravo, izbrano brez povezave (**Posodobi nalagalnik**).

**Brisanje nRF52 prek Bluetootha (vse različice).** Gumb **Izbriši** deluje tudi prek Bluetootha, tudi na iPhone/iPad in brez interneta: aplikacija pošlje svoj majhen program, ki na nRF52840 pobriše nastavitve, kanale, ključe, seznam vozlišč in seznanitve, nato namesti firmware ali pusti napravo v načinu posodabljanja. Nalagalnik se ne spreminja; zunanji pomnilnik se ne briše. Pred kakršnimkoli brisanjem (tudi s kablom) aplikacija vpraša še enkrat in morate označiti polje. Na napravi ni bilo preizkušeno.

Posodobitev: ponovni zagon naprave med pisanjem na pogon ni več prijavljen kot napaka; namig, naj med posodobitvijo nalagalnika izključite USB. Kakovost zraka: indeksa VOC in NOx.

Do 5 uradnih izdaj firmwarea lahko shranite za terenska dela pod zobnikom na zaslonu posodobitve; s kablom aplikacija ponudi namestitev firmwarea po nalagalniku.

Datoteke za brisanje se shranijo skupaj z nalagalniki pod zobnikom.

Zaslon ima en gumb **Posodobi nalagalnik**; izbira modela in različice ročno se odpre iz njegovega okna (takoj prek Bluetootha). **Izbriši** je zatemnjen, kadar ga ni mogoče uporabiti.

Prek Bluetootha gumb **Posodobi nalagalnik** napravo sam znova zažene v način posodabljanja (vse različice).

Shranjeni nalagalniki se odprejo z **zobnika** v zgornji vrstici zaslona posodobitve, z ločeno napravo (tudi ESP32) ali brez nje.

**Opozorilo:** napačen, poškodovan ali starejši nalagalnik lahko trajno naredi napravo neuporabno. Druga različica ali lastna datoteka zahteva „Razumem tveganje“. Aplikacija ne more preveriti, ali se vaša datoteka prilega plošči.

Aplikacija po nalagalniku vpraša tudi, kaj naj se namesti: **vašo lastno datoteko OTA .zip** ali izvirno izdajo. Izvirna se namesti samo, ko jo izberete, po opozorilu, da bi drug firmware (npr. MT_SW_FIRMWARE) izgubil nekatere funkcije. Kadar naprava uporablja firmware novejši od uradnih, je ponujena samo vaša lastna datoteka.

Pred začetkom odklopite kabel USB. Ko je kabel priključen, se novi nalagalnik pojavi kot pogon posodobitve, ne prek Bluetootha, aplikacija pa ne more poslati firmwarea.

Aplikacija novi nalagalnik pošlje prek Bluetootha, nato namesti vašo datoteko ali izvirno izdajo, ker zapis nalagalnika izbriše prejšnjega. Celotna posodobitev traja približno 10 minut. Nato vrstica **Nalagalnik** prikaže najnovejšo izdajo.

Pred zapisom aplikacija preveri prenos in iz nalagalnika prebere ime plošče. Če paket ne uspe preverjanja, nič se ne zapiše. Prek Bluetootha posodobitev deluje samo na nalagalniku, ki uporablja Legacy DFU. Pri katerem koli drugem se posodobitev ustavi, nič se ne zapiše, aplikacija pa poskuša vrniti vozlišče na njegov firmware. Če ostane v načinu posodabljanja, glejte [Posodobitev obstala](#posodobitev-obstala). Če nalagalnik navede drugo ploščo ali nobene, se nič ne zapiše in vozlišče se ponovno zažene s svojim firmwareom.

Vozlišče, ki se po zapisu nalagalnika ne vrne prek Bluetootha, lahko dokončate na enega od dveh načinov: namestite firmware z njegovega pogona posodobitve prek USB ali pa ga odklopite, ponastavite in v zavihku **Povezava** uporabite **Nadaljuj posodobitev firmwarea**.

### Kaj počne nalagalnik nRF52

Različica 2.6.0 in novejša nalagalnika Meshtastic nRF52 dela naslednje, medtem ko je pogon posodobitve aktiven.

- **Varnostna kopija.** `CURRENT.UF2` na pogonu je kopija nameščenega firmwarea. Kopirajte jo ven za varnostno kopijo ali nazaj na pogon za ponovno namestitev.
- **Zaslon.** Na vozlišču z zaslonom naslov prikaže BOOTLOADER, ERASE, WRONG FILE ali NO FIRMWARE, vrstica napredka pa prikazuje kopiranje.
- **Poročilo o napaki.** Po napaki nalagalnik to zabeleži enkrat, aplikacija pa ob prvem branju pogona med posodobitvijo prek USB prikaže **Nalagalnik je prijavil napako:** z vrednostmi `id`, `pc` in `info`.
- **Napačna datoteka.** Datoteka firmwarea, ki je plošča ne more sprejeti, je zavrnjena kot WRONG FILE.
- **Prekinjeno kopiranje.** Če se kabel med kopiranjem izvleče, vozlišče nima firmwarea. Ponovno ga priključite in firmware kopirajte še enkrat.
- **Nedejavnost.** Po 6 minutah brez dejavnosti posodobitve vozlišče s firmwareom zažene firmware. Vozlišče brez firmwarea čaka naprej.
- **Plošče z enim gumbom.** T1000-E in MeshTracker X1 nimata gumba za ponastavitev. Med vklopom držite gumb približno 3 sekunde, da vstopite v način posodabljanja. Pogon izvrzite iz računalnika, da zapustite brez kopiranja datoteke. Posodobitev prek USB v aplikaciji ne potrebuje gumba.

### Druge možnosti nalaganja

Za obnovitev ali kadar ne sta na voljo ne OTA ne posodobitev prek USB v aplikaciji:
- Uporabite [spletni flasher Meshtastic](https://flasher.meshtastic.org)
- Ali [orodje CLI Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) na računalniku

## Kanali izdaj

| Kanal | Opis |
|---------|-------------|
| Stabilno | Priporočeno za večino uporabnikov; preizkušene izdaje |
| Alfa | Predogledne izdaje; lahko vsebujejo napake |
| Lokalna datoteka | Naložite datoteko firmwarea, ki jo sami izberete, namesto prenesene izdaje. Gumb piše **Izberi lokalno datoteko**, aplikacija pa pred nalaganjem zahteva potrditev imena datoteke |

## Kontrolni seznam pred posodobitvijo

Pred posodobitvijo:
- [ ] Priporočeno je stanje baterije nad 50 %. Aplikacija sama zavrne začetek posodobitve samo, kadar vozlišče sporoči 10 % ali manj
- [ ] Stabilna povezava prek načina, s katerim posodabljate: Bluetooth, Wi-Fi ali USB
- [ ] Zapišite trenutne nastavitve (ob večjih spremembah različice se lahko ponastavijo)
- [ ] Preverite opombe k izdaji glede nezdružljivih sprememb
- [ ] Posodobite tudi aplikacijo MT_SW, pred posodobitvami firmwarea ali sočasno, da zagotovite združljivost

## Po posodobitvi

Ko je firmware zapisan, aplikacija posodobitev preveri in počaka, da se naprava znova poveže:

![Ponovni zagon radia, medtem ko aplikacija čaka, da se znova poveže](../../assets/screenshots/firmware_verifying.png)

Ko posodobitev uspe:
- Vozlišče se samodejno ponovno zažene
- Povezava Bluetooth se ponovno vzpostavi
- Preverite, ali so vaše nastavitve nedotaknjene
- Potrdite novo različico na kartici radia na vrhu zaslona Posodobitev firmwarea — prikazana je tudi na podrobnostih vozlišča in na zaslonu Povezave

![Uspešna posodobitev firmwarea](../../assets/screenshots/firmware_success.png)

## Odpravljanje težav

### Posodobitev obstala

Če se posodobitev zdi zamrznjena:
- Počakajte minuto. Po zapisu slike aplikacija do **60 sekund** čaka, da se vozlišče vrne in sporoči svojo novo različico, zato je pavza v koraku preverjanja pričakovana.
- Če je še vedno obstala, vozlišče izklopite in ponovno vklopite.
- Posodobitev poskusite znova.

Sporočilo **Preverjanje je poteklo. Naprava se v tem času ni znova povezala.** pomeni, da je bila slika zapisana, vendar se vozlišče ni vrnilo v tem oknu. **Poskusi znova** znova čaka na vozlišče, ne da bi kaj zapisal, **Končano** pa zapusti zaslon. Če se vozlišče še vedno ne vrne, ga izklopite in ponovno vklopite, nato znova odprite zaslon Posodobitev firmwarea in preverite različico na kartici radia, preden ponovno zaženete posodobitev.

### Posodobitev se ni končala

Ko se posodobitev ustavi, zaslon prikaže **Posodobitev se ni končala** z opisom, kaj storiti naprej. Kjer je edina razlaga tehnična napaka, pove, da se je posodobitev ustavila, preden se je končala, **Podrobnosti** pa prikažejo to napako. **Poskusi znova** ponovno preveri vozlišče; kadar je posodobitev prek Bluetootha vozlišče pustila v načinu posodabljanja, zaslon ponudi obnovitveno posodobitev.

![Napaka posodobitve firmwarea](../../assets/screenshots/firmware_error.png)

### Vaš radio ni preklopil v način posodabljanja

Radio nRF52 na nalagalniku, starejšem od 2.6.0, se pogosto takoj vrne v svoj firmware, kadar ga posodobitev prek Bluetootha pozove, naj počaka v načinu posodabljanja. Zaslon to pove, kadar veljajo vsi naslednji pogoji: radio je sprejel zahtevo posodobitve za ponovni zagon, nobeno iskanje ga nato ni našlo v načinu posodabljanja, njegov nalagalnik je starejši od 2.6.0 ali ni prijavljen, aplikacija pa ima za to ploščo novejši nalagalnik. Posodobite nalagalnik prek USB, nato poskusite posodobitev prek Bluetootha znova: v Androidu povežite radio s kablom in tapnite **Posodobi nalagalnik** pri **Posodobitve firmwarea**; z računalnika sledite [Posodobitev nalagalnika nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), odpre se vodič **Več informacij**. Če je nalagalnik že najnovejši, v nastavitvah Bluetootha telefona pozabite radio, ga ponovno seznanite in poskusite znova: zastarel seznam seznanitev lahko prav tako prepreči vstop v način posodabljanja.

### Radio se ne zažene po posodobitvi

Posodobitev prek Bluetootha, ki se ustavi na pol poti, lahko pusti vozlišče, da čaka v načinu nalagalnika. Ko je aplikacija brez povezave, zavihek **Povezava** nato prikaže kartico **Dokončaj posodobitev** z imenom vozlišča. Tapnite **Nadaljuj posodobitev firmwarea** in vozlišče naj bo blizu, da ga aplikacija lahko znova naloži, ali kartico zavrnite, če posodobitve ni mogoče dokončati s telefona.

Če vam je aplikacija sporočila, da posodobitve prek Bluetootha ni mogoče dokončati, sledite njenemu navodilu: povežite vozlišče prek USB in shranite firmware na njegov pogon posodobitve. Orodje za serijski DFU, kot je `adafruit-nrfutil`, deluje tudi z računalnika. Standardni nalagalnik nRF zanesljivo ne dokonča prekinjene posodobitve po zraku.

Na nalagalniku Meshtastic nRF52 2.6.0 in novejšem se lahko prekinjena posodobitev prek Bluetootha začne znova, kje vozlišče čaka pa je odvisno od njegovega napajanja:

- Na bateriji čaka na posodobitev prek Bluetootha, zato **Nadaljuj posodobitev firmwarea** lahko doseže.
- Priključeno na računalnik pokaže NO FIRMWARE in se pojavi kot njegov pogon posodobitve, ne prek Bluetootha. Na pogon kopirajte datoteko `.uf2` firmwarea za svojo ploščo ali uporabite [spletni flasher](https://flasher.meshtastic.org). Za nadaljevanje prek Bluetootha ga odklopite. Posodobitev prek USB v aplikaciji tukaj ne more začeti.

Sicer, če vozlišče ne zažene:
1. Poskusite povezavo prek USB z računalnikom
2. Uporabite spletni flasher v načinu obnovitve/DFU
3. Naložite znano dobro različico firmwarea
4. Preverite Discord prvotnega projekta za korake obnovitve za vašo napravo

### Opozorila o združljivosti

Ob povezavi aplikacija primerja firmware vozlišča z dvema mejama in se na vsako odzove drugače:

| Različica firmwarea | Kaj vidite | Kaj se zgodi |
|---|---|---|
| Pod **2.3.15** | **Potrebna je posodobitev firmwarea.** | Aplikacija prekine povezavo z vozliščem. Ne deluje z tako starim firmwareom. |
| **2.3.15** do, vključno ne **2.5.14** | **Potrebna je posodobitev firmwarea** | Vozlišče ostane povezano, pogovorno okno pa blokira preostanek aplikacije, dokler firmware ni posodobljen. Navede nameščeno, najmanjšo in najnovejšo stabilno različico. **Posodobi firmware** odpre zaslon Posodobitev firmwarea; **Prekini povezavo** odklopi vozlišče. |
| **2.5.14** ali novejša | Nič | — |

Niz različice, ki ga aplikacija ne more razčleniti, se prezre in ne obravnava kot prestar, zato en sam neuspešen branje nikoli ne prekine delujočega vozlišča.

## Sorodne teme

- [Povezave](connections) — ponovna povezava po posodobitvi firmwarea
- [Navodilo za nalaganje firmwarea](https://meshtastic.org/docs/getting-started/flashing-firmware) — celoten vodič za nalaganje firmwarea na meshtastic.org
- [Podprte naprave](https://meshtastic.org/docs/hardware/devices) — preverite združljivost firmwarea po napravi
- [FAQ](https://meshtastic.org/docs/faq/) — pogosta vprašanja na meshtastic.org
