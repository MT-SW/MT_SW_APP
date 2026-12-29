---
title: Uzly
parent: Používateľská príručka
nav_order: 4
last_updated: 2026-12-22
description: Prechádzajte, filtrujte a radte mesh uzly — zobrazte podrobnosti, kvalitu signálu, roly a rýchle akcie.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Uzly

Obrazovka Uzly zobrazuje všetky uzly viditeľné vo vašom meshi.

## Zoznam uzlov

Zoznam uzlov zobrazuje každý uzol, ktorý váš uzol počul, vrátane:
- **Názov uzla** — dlhý názov uzla alebo zobrazovaný názov, ktorý ste mu dali (pozri [Zobrazované názvy](#zobrazované-názvy))
- **Krátky názov** — 4-znakový identifikátor
- **Kvalita signálu** — SNR, RSSI a slovné hodnotenie, zobrazené len pri uzloch, ktoré váš uzol počul priamo. V rozložení Complete tu uzol prijatý cez relé ukazuje namiesto toho počet skokov; uzol počutý len cez MQTT nezobrazuje ani jedno
- **Naposledy počutý** — čas od poslednej komunikácie
- **Vzdialenosť** — odhadovaná vzdialenosť (ak sú polohy zdieľané)
- **Nadmorská výška** — výška z poslednej polohy uzla, zobrazená len vtedy, ak poloha výšku obsahuje
- **Batéria** — úroveň batérie vzdialeného uzla (ak je telemetria zapnutá)

### Výber toho, čo zoznam zobrazuje

Zoznam má dve hustoty, nastavujú sa v **Nastavenia → Rozloženie uzlov**. **Complete** zobrazuje všetky polia, ktoré uzol nahlásil, a skrýva tie, ktoré nenahlásil. **Compact** zmestí na obrazovku viac uzlov a polia si vyberiete sami — **Napájanie**, **Čas posledného počutia**, **Relatívny čas posledného počutia**, **Vzdialenosť a smer**, **Počet skokov**, **Signál (len priamy)**, **Kanál** a **Zariadenie a rola**. Prepínač **Environmentálne údaje** platí pre obe hustoty. Náhľad nad prepínačmi ukazuje výsledok skôr, než obrazovku opustíte.

### Extra údaje pod uzlom

Dodatočný riadok pod každým uzlom má tri časti, zapínané v **Nastavenia → Rozloženie uzlov**:

- **Environmentálne údaje** — napätie a prúd zo senzora (z paketu telemetrie prostredia alebo napájania; napätie vedľa percenta batérie sa neopakuje) hore a pod nimi všetky meteo senzory (teplota, vlhkosť, tlak, vietor, dážď, svetlo, UV a ďalšie). Zaberie toľko riadkov, koľko treba.
- **Extra štatistiky → Éter** — so skrátenými popiskami (bez nich, ak je zapnuté „Iba ikony“). Uzol s počtom skokov zobrazuje tieto údaje iba ako ikony, vpravo od riadku „Hops“, bez extra riadku: vyťaženie kanála a čas vysielania (pri iných uzloch než vašom, lebo ten ich už ukazuje vyššie) a šumová podlaha (s korekciou LNA, ak je nastavená).
- **Extra štatistiky → Pakety** — samostatný riadok na pravom okraji: TX, RX, B (chybné), D (duplicity) a Prep. (preposlané).
- **Extra štatistiky → Hardvér** — samostatný riadok na pravom okraji: CPU, využitá pamäť (RAM), flash a PSRAM a sila Wi-Fi signálu uzla.

Všetky tri možnosti štatistík sú predvolene zapnuté. Zobrazujú sa iba najnovšie údaje z paketov uzla, bez histórie a bez živých meraní; ak posledný paket hodnotu neobsahoval, berie sa z predchádzajúceho. Polia, ktoré uzol neposiela, sú skryté.

Zobrazenie: **Stránky** (jedna stránka naraz; stránky sa menia samy a potiahnutie doľava alebo doprava ich mení ručne a na chvíľu pozastaví automatickú zmenu) alebo **Všetko naraz**. Prepínač **Iba ikony (bez popisov)** funguje nezávisle od rozloženia a tiež odstraňuje popisy skokov a kanála z karty uzla (v úplnom rozložení); tlačidlo (i) vedľa neho vysvetľuje ikony. Náhľad v nastaveniach odráža všetky prepínače naraz.

### Stavové indikátory uzla

| Indikátor | Význam |
|-------|---------|
| Zelený čas posledného počutia | Uzol počutý za posledné 2 hodiny |
| Obyčajný čas posledného počutia | Uzol nebol počutý viac ako 2 hodiny |
| Oranžový čas posledného počutia s prečiarknutou ikonou signálu | Od zmeny LoRa nastavení vášho uzla nebol počutý, preto sa naň odtiaľto nedá dosiahnuť |
| Prečiarknutý názov | Uzol, ktorý ste ignorovali |
| ⭐ Obľúbený | Uzol, ktorý ste označili ako obľúbený. |

Samostatná úroveň „preč“ neexistuje, ale oranžový stav nedostupnosti má prednosť pred zeleným: uzol môže byť online a zároveň nedostupný pri vašich aktuálnych nastaveniach. Uzly známe len cez MQTT sa nikdy nezobrazujú ako nedostupné. Oranžový stav vyžaduje, aby váš uzol mal firmvér 2.8.1 alebo novší, prvé vydanie, ktoré hlási, ktoré uzly počul pri svojich aktuálnych LoRa nastaveniach.

### Farby batérie v zozname

Úroveň batérie v zozname uzlov má farbu, aby ste stav napájania videli na prvý pohľad. Farby sú rovnaké ako všade inde v aplikácii:

| Farba | Úroveň batérie | Význam |
|-------|---------------|---------|
| Zlatá | 50 % a viac (a externé napájanie) | Dobré |
| Červená | 20 % až 49 % | Stredné: čas myslieť na nabíjanie |
| Fialová | menej ako 20 % | Nízke: uzol môže čoskoro vypadnúť zo siete |

Uzol na externom napájaní (adaptér, solárny panel) sa zobrazuje ako plne nabitý.

### Stav siete a farby

Obrazovka **Stav siete** ukazuje, ako sa všetkým uzlom darí naraz. Hore je kruh s podielom uzlov v dobrom stave, počet uzlov v každom stave a koľko ich je online. Každá karta (Napájanie, Signál, Éter, Prostredie, Zdroje, Prevádzka, Susedia) má ikonu vo farbe najhoršieho uzla na tej karte.

| Farba | Význam |
|-------|---------|
| Zlatá | Dobré |
| Červená | Stredné |
| Fialová | Slabé |
| Biela (na svetlom motíve čierna) | Veľmi slabé |
| Sivá | Nie sú údaje na posúdenie |

Limity na každej karte:

- **Napájanie**: dobré: 50 % alebo viac, alebo externé napájanie; stredné: 20–49 %; slabé: 5–19 %; veľmi slabé: menej ako 5 %.
- **Signál**: farba uzla sleduje jeho úroveň šumu (noise floor) po korekcii LNA, ak je nastavená: dobré pod -100 dBm; stredné od -100 do -90 dBm; zlé od -90 do -80 dBm; veľmi zlé od -80 dBm vyššie. Veľké číslo v zozname je práve táto úroveň šumu. SNR (v grafoch, v súhrne a správe) sa hodnotí ako v zozname uzlov, podľa presetu a nastavení rádia, pozri [Ako funguje signálový merač MT_SW](signal-meter).
- **Éter** (vyťaženie kanála): dobré: pod 15 %; stredné: 15–25 %; slabé: 25–40 %; veľmi slabé: 40 % a viac.
- **Susedia**: dobré: 3 alebo viac; stredné: 2; slabé: 1; veľmi slabé: 0.
- **Prostredie, Zdroje, Prevádzka**: bez farebného hodnotenia; karta ukazuje, koľko uzlov hlási údaje.

Tlačidlo **Iba problémy** ponechá len uzly hodnotené ako slabé alebo veľmi slabé. Tlačidlo (i) v hornom paneli pripomína tieto farby a limity pre zvolenú kartu.

Ťuknutím na uzol sa otvoria jeho podrobnosti. Tam vidíte tie isté údaje štyrmi spôsobmi: **Čiara** (s farebnými pásmami), **Ukazovateľ**, **Stĺpce** a **Teplotná mapa**; pri batérii, SNR a vyťažení kanála aj pásik **Čas v jednotlivých stavoch**. Ikona **Súhrn** v hornom paneli otvorí celkový prehľad siete s grafmi; môžete ho zdieľať alebo uložiť ako PDF, HTML stránku, Markdown, text alebo CSV.

### Roly uzlov

Uzly možno nastaviť na rôzne roly, ktoré ovplyvňujú ich správanie v meshi:

| Rola | Popis |
|------|-------------|
| Client | Štandardný koncový uzol |
| Client Base | Prevádza prevádzku obľúbených uzlov s prioritou Router Late; všetku ostatnú prevádzku ako Client |
| Client Mute | Prijíma, ale nevysiela ďalej |
| Client Hidden | Ako Client Mute, navyše sa skrýva v zozname uzlov |
| Router | Uprednostňuje preposielanie správ; zostáva bdelý, aby preposielal |
| Router Late | Infraštruktúrny uzol, ktorý vysiela znova iba raz, a to až po všetkých ostatných režimoch (poskytuje doplnkové pokrytie) |
| ~~Router Client~~ | ⚠️ **Zastarané** (odstránené vo firmvéri 2.3.15) — už sa nedá vybrať; použite Router alebo Client |
| ~~Repeater~~ | ⚠️ **Zastarané** (odstránené vo firmvéri 2.7.11) — už sa nedá vybrať; použite Router |
| Tracker | Optimalizovaný na hlásenie polohy v pravidelných intervaloch |
| Sensor | Optimalizovaný na hlásenie telemetrie |
| TAK | Spolupracuje so systémami TAK (posiela/prijíma CoT) |
| TAK Tracker | Iba hlásenie polohy pre TAK |
| Lost and Found | V pravidelných intervaloch posiela svoju polohu na predvolený kanál ako textovú správu, aby pomohla nájsť stratený uzol |

### Výber roly

Väčšina používateľov má ponechať predvolenú rolu **Client**. Zvážte inú rolu, keď:

- **Router** — máte uzol na pevnom, vyvýšenom mieste so spoľahlivým napájaním (strecha, kopec). Routery zostávajú stále zapnuté, preposielajú správy ostatným a sú nevyhnutné na rozšírenie pokrytia meshu. Router nepoužívajte na ručných uzloch na batériu.
- **Router Late** — infraštruktúrny uzol, ktorý vždy vysiela pakety znova iba raz, ale až potom, čo dostali slovo všetky ostatné režimy smerovania. Poskytuje doplnkové pokrytie pre miestne zoskupenia bez konkurencie s hlavnými routermi.
- **Client Base** — prevádza prevádzku z/do obľúbených uzlov s prioritou Router Late (aby tieto správy dostali extra preposielanie) a všetku ostatnú prevádzku spracúva ako bežný Client.
- **Client Mute** — chcete prijímať prevádzku meshu, ale nechcete sa podieľať na jej preposielaní. Hodí sa na uzly len na sledovanie alebo na zníženie preťaženia v hustých oblastiach.
- **Tracker** — bezobslužný uzol, ktorého jediným účelom je vysielať svoju GPS polohu (napríklad vozidlo, domáce zviera, majetok). Medzi vysielaniami spí, aby šetril batériu.
- **Sensor** — bezobslužný uzol, ktorý hlási údaje prostredia (teplota, vlhkosť, kvalita vzduchu). Má podobný profil napájania ako Tracker.
- **TAK / TAK Tracker** — potrebné len pri spolupráci so systémami ATAK/WinTAK. Podrobnosti pozri v [Integrácia TAK](tak).

> 💡 **Tip:** Mesh funguje najlepšie, keď je väčšina uzlov **Client** alebo **Router**. Príliš veľa uzlov Client Mute znižuje odolnosť meshu; príliš veľa routerov v hustej oblasti môže spôsobiť preťaženie. Praktické pravidlo: jeden Router na 5–10 Clientov vo vašom okolí.

### Bezpečnostné indikátory

Každý uzol má v zozname uzlov pri názve jednu bezpečnostnú ikonu. Ťuknutím na ňu zistíte, čo znamená, a v tom dialógu zvoľte **Zobraziť všetky významy** pre úplnú legendu. Obrazovka podrobností ukazuje ten istý stav slovami, ako riadok **Zabezpečenie**, ktorý otvorí ten istý dialóg.

| Ikona | Význam | Zobrazuje sa pri |
|------|-----------|-----------|
| Osoba so štítom s fajkou (zelená) | **Overený kontakt** — kľúč tohto uzla ste overili osobne výmenou QR kódov kontaktu, takže jeho identita je potvrdená. Najsilnejšia dôvera, akú zoznam zobrazuje. Nesie ju aj váš pripojený uzol | Akákoľvek verzia firmvéru |
| Ikona uzlov so štítom s fajkou (zelená) | **Podpísaný uzol** — tento uzol podpisuje svoje vysielania svojím identifikačným kľúčom, takže jeho identita je v čase konzistentná, ale neoverili ste ju osobne. Vo firmvéri 2.8 sa ikona objaví už len z verzie, pred prijatím akéhokoľvek podpísaného vysielania | Firmvér 2.8 alebo novší a každý uzol, ktorého podpísané vysielanie váš uzol overil |
| 🔒 Zatvorený zámok (zelený) | **Šifrovanie verejným kľúčom**: verejný kľúč je uložený a sedí, takže priame správy tomuto uzlu sú šifrované, pokiaľ váš uzol nemá licenciu | Firmvér pred 2.8 alebo bez nahlásenej verzie |
| 🔓 Otvorený zámok (žltý) | **Chýba verejný kľúč**: pre tento uzol nebol prijatý žiadny verejný kľúč, takže sa mu nedajú posielať priame správy, pokiaľ váš uzol nemá licenciu. Na stránke podrobností uzla použite **Požiadať o informácie o používateľovi**, aby ho poslal | Firmvér pred 2.8 alebo bez nahlásenej verzie |
| Prečiarknutý kľúč (červený) | **Nesúlad verejného kľúča** — po uložení jedného kľúča prišiel pre tento uzol iný kľúč. Pred dôverou to preverte | Akákoľvek verzia firmvéru |

Každý uzol s firmvérom 2.8 alebo novším podpisuje svoje vysielania, takže na tomto firmvéri je podpísaný stav základom a zámky sa nezobrazujú.

Priame správy používajú šifrovanie verejným kľúčom, takže váš uzol potrebuje verejný kľúč druhého uzla, kým mu môže poslať správu. Odmietne odoslanie a nevráti sa k šifrovaniu kanála. Licencovaný (Ham) uzol kľúč nepotrebuje: nikdy nešifruje, takže jeho priame správy odchádzajú nešifrované a prijme ich iba licencovaný uzol. Kľúče prichádzajú v informáciách o uzle, preto otvorený zámok zvyčajne zmizne sám, keď sa uzol riadne ozve.

Nesúlad nikdy nenahradí kľúč, ktorý už máte. Aplikácia si zachová prvý zaznamenaný kľúč a nový odmietne, ako to robí firmvér, takže náhodné alebo nepriateľské informácie o uzle nemôžu potichu rozbiť šifrované správy s kontaktom. Stránka podrobností uzla ukazuje oba kľúče, **Uložený verejný kľúč** a **Nový verejný kľúč**; ktorýkoľvek z nich skopírujete podržaním.

Vo firmvéri 2.8 sa číslo uzla odvodzuje z verejného kľúča, ale kľúč, ktorý vytvorí zvolené číslo, sa ľahko vygeneruje, takže zhodné číslo nič nedokazuje. Keď oba kľúče vytvárajú číslo uzla, varovanie to povie.

Pred dôverou ktorémukoľvek kľúču ich porovnajte s vlastníkom. Až keď vlastník potvrdí nový kľúč, napríklad po resetovaní uzla s firmvérom staršim ako 2.8, podržte uzol počas pripojenia k rádiu, zvoľte **Odstrániť** a nechajte oba uzly znova vymeniť kľúče. Odstránenie skôr znamená, že váš uzol bude dôverovať tomu kľúču, ktorý počuje ako prvý, a ten nemusí byť kľúč vlastníka.

## Rýchle akcie

Zo zoznamu uzlov môžete:
- **Ťuknúť** na uzol, aby ste zobrazili jeho stránku podrobností
- **Podržať dlhším dotykom** pre rýchle akcie:
  - **Správa**, na otvorenie priamej správy
  - **Nastaviť zobrazovaný názov**, ak chcete uzlu dať [miestny názov](#zobrazované-názvy)
  - **Pridať k obľúbeným** alebo **Odstrániť z obľúbených**
  - **Stlmiť upozornenia** alebo **Zrušiť stlmenie**, zobrazené len vtedy, keď váš uzol nahlásil firmvér 2.7.18 alebo novší
  - **Sledovanie trasy**, ktoré číta **Sledovanie trasy o** *N* **s** a po každej žiadosti o sledovanie trasy zostane 10 sekúnd neaktívne
  - **Otvoriť kompas**, pri uzle s polohou
  - **Otvoriť pohľad mesh**, pri uzle s polohou na telefóne, ktorý podporuje [AR pohľad mesh](map-and-waypoints#zobrazenie-ar-siete)
  - **Ignorovať** alebo **Odstrániť z ignorovaných**
  - **Odstrániť**

Kým je uzol ignorovaný, jeho akcie obľúbený, správa, sledovanie trasy a odstránenie sú vypnuté.

Ak podržíte dlhším dotykom **váš vlastný uzol**, dostanete jeho vlastnú ponuku s týmito akciami, každá sa zobrazí len vtedy, keď je uzol pripojený:

- **Aktualizovať stav** otvorí obrazovku Používateľ s kurzorom už v poli Stavová správa. Vyžaduje firmvér 2.7.20 alebo novší so zahrnutým modulom Stavová správa. Samotné pole pozri v [Nastavenia — Rádio a používateľ](settings-radio-user).
- **Upraviť názov** otvorí [Nastavenia — Rádio a používateľ](settings-radio-user), kde zmeníte názov, ktorý váš uzol vysiela všetkým.
- **Zdieľať kontakt** otvorí [dialóg kontaktu](#zdieľanie-kontaktu), vo firmvéri 2.6.8 alebo novšom.

## Zdieľanie kontaktu

Na obrazovke podrobností uzla ťuknite na **Zdieľať kontakt**, čím vytvoríte odkaz a QR kód pre tento uzol. V tom istom dialógu **Zdieľať odkaz** otvorí zdieľací panel Androidu s QR kódom pripojeným ako obrázok, aby ho príjemca mohol naskenovať z iného zariadenia (na počítači **Uložiť QR kód** uloží kód ako PNG), **Zapísať na NFC štítok** ho uloží na zapisovateľný NFC štítok a **Kopírovať** ho vloží do schránky. Kým je tento dialóg otvorený a pred vami, telefón ponúka ten istý odkaz aj každej NFC čítačke, takže ho niekto môže získať tak, že priloží svoj telefón k vášmu, bez akéhokoľvek štítka.

Zdieľanie vlastného kontaktu týmto spôsobom ho označí ako osobne overený, takže ten, kto ho importuje, uvidí ikonu **Overený kontakt**, nie podpísaný. Preposlanie cudzieho kontaktu prenesie iba to, čo si vaša aplikácia už o ňom zaznamenala.

### Tlač menovky

Na telefóne s Androidom a Bluetooth **Tlačiť štítok** v tom istom dialógu vytlačí kontakt ako menovku na štítkovej tlačiarni Niimbot D110 naplnenej 12 mm vyrezanými štítkami alebo na Niimbot B1 naplnenej 50 mm širokými vyrezanými štítkami. Menovka nesie QR kód kontaktu, jeho krátky a dlhý názov a jeho ID uzla. Na D110 krátky názov, ktorý je jediným emotikonom, sedí vpravo ako špendlík a dlhý názov sa stáva veľkým riadkom.

Náhľad tlače ukazuje štítok tak, ako sa vytlačí. Zvoľte **Dĺžka štítku** podľa role: 30 mm alebo 40 mm na D110, pričom 40 mm štítok pridá hlavičku, a 30 mm, 50 mm kruhový alebo 80 mm na B1. B1 tlačí kartu s hlavičkou cez horný okraj, mená a ID uzla vľavo a QR kód vpravo; 80 mm karta je rovnaká, len väčšia. Kruhový štítok má pásik cez hornú časť, krátky názov nad QR kódom a dlhý názov a ID uzla pod ním. Náhľad rozloží štítok pre D110, kým sa nepripojí B1, a odvtedy pre naposledy použitú tlačiareň. Zapnite tlačiareň, zatvorte aplikáciu Niimbot, ak je otvorená, a ťuknite na tlačiareň, keď sa objaví pod **Tlačiareň**, potom ťuknite na **Tlačiť**. Aplikácia si pamätá dĺžku a tlačiareň a pri ďalšom zapnutí tlačiarne a otvorení náhľadu sa k nej znova pripojí. Tlačiareň má vlastné Bluetooth spojenie, takže váš uzol zostane pripojený.

Dlhý názov, ktorý by QR kód urobil príliš hustým na skenovanie, sa skráti len vnútri kódu, nie na štítku. Názov, ktorý sa na štítok nezmestí, sa orezáva trojbodkou (…). Keď sa tlačiareň zastaví, náhľad napíše dôvod, napríklad otvorený kryt alebo žiadne štítky.

Ak chcete pridať cudzí kontakt, použite tlačidlo importu v zozname uzlov a zvoľte **Skenovať zdieľaný QR kód kontaktu**, **Skenovať zdieľaný kontakt cez NFC** alebo **Zadať URL zdieľaného kontaktu**. Aplikácia vás požiada o potvrdenie tlačidlom **Importovať zdieľaný kontakt?** a upozorní, ak máte taký kontakt už uložený.

## Zobrazované názvy

Ľubovoľnému uzlu môžete dať miestny zobrazovaný názov, ktorý nahradí jeho dlhý názov v zozname uzlov, podrobnostiach uzla, správach, upozorneniach, mapách a widgete sledovania uzlov. Nastavte ho v ponuke uzla podržaním dlhším dotykom (**Nastaviť zobrazovaný názov**) alebo na karte **Zobrazovaný názov** v podrobnostiach uzla. Uloženie prázdneho názvu ho vymaže. Názvy sú obmedzené na 36 bajtov UTF-8, rovnaký limit ako v aplikácii pre Apple.

Avatar vždy zobrazuje vysielaný krátky názov uzla. Kým je nastavený zobrazovaný názov, podrobnosti uzla zobrazujú vysielaný dlhý názov v riadku **Dlhý názov** pod menom, aby zostal skutočný názov čitateľný.

Zobrazované názvy sa ukladajú iba v tomto zariadení. Nikdy sa neposielajú cez mesh ani neodovzdávajú inej aplikácii, takže QR kódy, zdieľanie kontaktov, otváranie polohy v mapovej aplikácii a exporty správ, databázy uzlov a GPX používajú skutočný názov uzla. Zálohy aplikácie zobrazovaný názov obsahujú, rovnako ako poznámky. Odstránenie uzla odstráni aj jeho zobrazovaný názov.

Aj váš vlastný uzol môže mať zobrazovaný názov, z karty **Zobrazovaný názov**. Položka **Upraviť názov** v ponuke vlastného uzla podržaním robí niečo iné: mení názov, ktorý váš uzol vysiela všetkým.

## Filtrovanie a radenie

### Textové hľadanie

Píšte do poľa **Filter**, aby ste filtrovali uzly podľa dlhého názvu, krátkeho názvu, ID uzla (v hex alebo desiatkovo) alebo stavovej správy. Zoznam sa aktualizuje počas písania a riadok nad poľom počíta uzly online, zobrazené a celkovo.

### Prepínače filtrov

Tlačidlo radenia na konci vyhľadávacieho poľa otvorí ponuku s možnosťami radenia pod **Zoradiť podľa** a týmito prepínačmi pod **Filtrovať podľa**.

| Filter | Popis |
|--------|-------------|
| **Skryť offline uzly** | Zobrazí len uzly počuté za posledné 2 hodiny |
| **Zobraziť len priame uzly** | Zobrazí len uzly, ktoré váš uzol počul priamo cez LoRa, bez relé medzi nimi. Uzly počuté cez MQTT sú vynechané |
| **Zahrnúť neznáme** | Zobrazí uzly, ktoré zatiaľ neposlali používateľské informácie. **Predvolene zapnuté**, aby uzol počutý pred príchodom svojich informácií zostal viditeľný; tieto nesú odznak označujúci neúplnosť a nedajú sa im poslať priame správy, kým ich používateľské informácie neprinesú verejný kľúč, pokiaľ váš uzol nemá licenciu; potom správu prijme iba licencovaný uzol |
| **Vylúčiť infraštruktúru** | Skryje uzly infraštruktúrnych rolí (Router, Router Late, Client Base a staršie uzly Repeater) a každý uzol, ktorému sa nedá posielať správa, bez ohľadu na rolu |
| **Vylúčiť MQTT** | Skryje uzly počuté len cez internetový most MQTT |
| **Skryť nepočuté uzly** | Skryje uzly, ktoré váš uzol nepočul od zmeny svojich LoRa nastavení. Predvolene vypnuté a nič nerobí, kým váš uzol nemá firmvér 2.8.1 alebo novší |
| **Len podpísané** | Zobrazí len uzly, ktorých podpísané vysielania váš uzol skutočne počul a overil. Prísnejšie ako ikona: uzol na 2.8 sa zobrazuje ako podpísaný podľa verzie firmvéru ešte pred príchodom akéhokoľvek podpísaného vysielania, a kontakt overený osobne na staršom firmvéri podpísaný vôbec nie je |
| **Len šifrované** | Zobrazí uzly, ku ktorým je uložený zodpovedajúci verejný kľúč, ten, ktorý šifrovaná priama správa potrebuje. Uzol s nesúladom kľúča je vylúčený |
| **Zobraziť len ignorované uzly** | Nahradí zoznam uzlami, ktoré ste ignorovali. Počas zapnutia sú všetky ostatné uzly skryté a na vrchu zoznamu sa objaví panel, ktorý vás vráti späť |

### Uzly nepočuté pri aktuálnych nastaveniach

Keď sa zmenia LoRa nastavenia vášho uzla — iná predvoľba, región alebo frekvenčný slot — uzly počuté pri starých nastaveniach zostávajú v zozname, ale už sa na ne nedá dosiahnuť. Vo firmvéri 2.8.1 alebo novšom ich aplikácia označí oranžovým časom posledného počutia a prečiarknutou ikonou signálu a na vrchu zoznamu zobrazí panel: **N uzlov nepočutých pri vašich aktuálnych LoRa nastaveniach**. Počet nezahŕňa vaše obľúbené, váš vlastný uzol ani uzly počuté len cez MQTT.

Panel ponúka dve akcie:

- **Ponechať** panel zavrie a všetky uzly nechá na mieste. Aplikácia si pre každý z nich zapamätá voľbu, takže panel sa vráti len pre uzly, ktoré ste neponechali. Ponechaný uzol, ktorý váš uzol znova počuje, sa zabudne a pri neskoršej zmene nastavení sa počíta znova.
- **Odstrániť** vás požiada o potvrdenie a potom vymaže každý uzol, ktorý panel započítal.

**Odstrániť** je hromadné mazanie a nedá sa vrátiť späť, takže ak očakávate návrat k starým nastaveniam, použite **Ponechať**. Odstránené uzly sa znova objavia, ak ich váš uzol znova počuje.

Filter **Skryť nepočuté uzly** robí to isté skrývanie bez mazania čohokoľvek.

### Možnosti radenia

| Radenie | Popis |
|------|-------------|
| **Naposledy počutý** | Najskôr uzly počuté najnedávnejšie |
| **A–Z** | Zoradené podľa dlhého názvu uzla |
| **Vzdialenosť** | Najskôr najbližšie uzly (vyžaduje zdieľanie polohy) |
| **Počet skokov** | Najskôr uzly s najmenším počtom relé skokov |
| **Kanál** | Zoskupené podľa indexu kanála |
| **cez MQTT** | Zoskupené podľa MQTT verzus priameho počutia |
| **cez obľúbené** (predvolené) | Najskôr obľúbené uzly, potom ostatné |

## Uzly podľa skoku

Ťuknutím na ikonu histogramu skokov na paneli zoznamu uzlov otvoríte **Uzly podľa skoku**, stĺpcový graf počtu uzlov v každej vzdialenosti v skokoch (0 = priamo, 1 = jedno relé ďalej, a tak ďalej). Graf môžete filtrovať podľa okna posledného počutia — **Všetko**, **1 hodina**, **8 hodín** alebo **24 h** — a porovnať poslednú hodinu s dlhším obdobím a posúdiť, ako rušný a rozptýlený je váš lokálny mesh.

## Podrobnosti uzla

Ťuknutím na uzol sa otvorí podrobný pohľad s kompletnými informáciami. Úplné podrobnosti o metrikách a telemetrii pozri v [Metriky uzla](node-metrics).

Kvalita signálu sa hodnotí voči vašej predvoľbe modemu. Rovnaké SNR môže byť dobré na predvoľbe dlhého dosahu a slabé na rýchlejšej. Farby SNR pri sledovaní trasy a informáciách o susedoch používajú tiež túto predvoľbu. Text RSSI má vlastné farby sily; ovplyvňuje hodnotenie kvality len vtedy, keď je k dispozícii aj údaj o šumovej podlahe.

Karta Podrobnosti obsahuje krátky názov uzla, rolu, stavovú správu, ID, čas posledného počutia, počet skokov, čas behu, SNR a RSSI, prenos, cez ktorý bol naposledy počutý, jeho stav **Zabezpečenie** a jeho verejný kľúč:

![Sekcia podrobností uzla](../../assets/screenshots/nodes_detail_section.png)

Vnútorné stavové indikátory ukazujú kľúčové metriky na prvý pohľad:

| Indikátor | Snímka obrazovky |
|-----------|------------|
| Kvalita signálu | ![Signál](../../assets/screenshots/nodes_signal_info.png) |
| Úroveň batérie | ![Batéria](../../assets/screenshots/nodes_battery_info.png) |
| Počet skokov | ![Skoky](../../assets/screenshots/nodes_hops_info.png) |
| Naposledy počutý | ![Naposledy počutý](../../assets/screenshots/nodes_last_heard.png) |
| Vzdialenosť | ![Vzdialenosť](../../assets/screenshots/nodes_distance_info.png) |

### Stav podpory hardvéru

Keď je hardvér uzla rozpoznaný, podrobný pohľad pomenuje zariadenie a označí jeho stav podpory, prevzatý z registra zariadení pôvodného projektu, nie z aplikácie:

| Značka | Význam |
| --- | --- |
| Rozeta (zelená) | **Podporované** — hardvér, ktorý pôvodný projekt aktívne podporuje |
| Kľúč (nebeská modrá) | **Nezávislý hardvér výrobcu** — vytvorený a otestovaný nezávislým výrobcom, zobrazený ako vlastný stupeň bez ohľadu na to, či ho projekt už povýšil |
| Neoverené (červená) | **Podporované komunitou** — hardvér, ktorý projekt aktívne nepodporuje, vrátane starých dosiek |

Označenie vždy sprevádza značku, takže stav nie je vyjadrený len farbou.

### 3D model zariadenia

Keď má webová stránka Meshtastic flasher 3D model hardvéru uzla, obrázok zariadenia na obrazovke podrobností nesie odznak 3D. Ťuknutím ho otvoríte na celú obrazovku, kde ho potiahnutím otáčate. Na zostavách z Google Play **Zobraziť vo vašom priestore** umiestni model na skutočný povrch v skutočnej veľkosti cez ARCore a na Androide 10 a novšom tlačidlo spúšte uloží pohľad do Obrázkov/MT_SW. Zostavy FOSS a pre počítač zobrazujú model bez AR pohľadu.

Modelom sa dá otáčať aj v prehliadači a na iPhone a iPade, tiež bez AR zobrazenia.

Tlačidlo banánu (**Banán pre mierku**) postaví banán v skutočnej veľkosti vedľa zariadenia, v prehliadači modelu aj v AR pohľade. Banán má výšku 185 mm (7,3 palca), takže ukazuje, aké veľké je zariadenie. Pri každom otvorení modelu je vypnutý.

### Odkazy na zariadenie („Chcem jedno“)

Keď je hardvér uzla rozpoznaný, podrobný pohľad zobrazuje zbaliteľnú sekciu **„Chcem jedno“** s odkazmi na miesta, kde si zariadenie kúpiť alebo sa o ňom dozvedieť viac: stránku produktu u výrobcu, varianty produktu a regionálne ponuky na tržiskách (napríklad AliExpress, Amazon a podporovaní predajcovia), filtrované podľa vašej krajiny. Každý odkaz sa otvorí cez presmerovaciu službu `msh.to`. Zariadenia bez zodpovedajúcich odkazov sekciu nezobrazujú.

Úplný prehľadávateľný adresár všetkých odkazov je dostupný aj v **Nastavenia → Odkazy na zariadenia**. Položka je skrytá, kým máte otvorené nastavenia vzdialeného uzla.

Niektoré z týchto odkazov sú partnerské. Obe miesta to uvádzajú nad odkazmi: odkazy na produkty môžu byť partnerské a nákupy môžu Meshtastic priniesť províziu.

### Vzdialený shell

**Otvoriť terminál** v karte **Správa** uzla otvorí shell na uzle s Linuxom, ktorý beží na `meshtasticd` 2.8.2 alebo novšom, prenášaný cez mesh. Uzol ho prijme len od uzla, ktorého verejný kľúč je v zozname **Zabezpečenie → Kľúč správcu**, rovnakom zozname, aký používa vzdialená správa. Shell je vypnutý, pokiaľ jeho prevádzkovateľ nezapne `DMShell: true` v sekcii `Security` vo svojom `config.yaml`. Aplikácia najprv spustí reláciu správcu, ak žiadna nie je, a názov karty ukazuje, či je aktívna. Riadok sa môže objaviť pri každom uzle `meshtasticd` skôr, než aplikácia pozná jeho verziu firmvéru; starší uzol pri otvorení shell odmietne. Terminál zaberá celé okno. Ak uzol nikdy neodpovie, obrazovka to po minúte povie; uzol s vypnutým shellom nikdy neodpovie.

Mesh prenesie len niekoľko stoviek bajtov za sekundu a terminál je na to postavený:

- Keď uzol zopakuje prvý znak riadku, to, čo napíšete, sa zobrazí **podčiarknuté** pri kurzore, kým ho uzol nevráti. Pri výzve, ktorá nezobrazuje písanie, napríklad pri hesle, sa nezobrazí nič z toho, čo napíšete; v riadkovom režime pole príkazu text skryje a nedostane sa do histórie.
- Podnadpis zobrazuje nameraný čas odozvy. Keď uzol prestane odpovedať, riadok hore v termináli povie, ako dávno bol naposledy počutý.
- Dva riadky dodatočných klávesov obsahujú **ESC**, **TAB**, šípky, **HOME**, **END**, **PGUP** a **PGDN**. **CTRL** a **ALT** sú lepiace: jedným ťuknutím sa použijú na ďalší kláves, dvojitým sa zamknú a tretím sa uvoľnia. **CTRL** a potom **c** preruší bežiaci príkaz. Ctrl a Alt na hardvérovej klávesnici fungujú ako obvykle.
- **Riadkový režim**, v ponuke **⋮**, dáva pole príkazu: každý príkaz odíde v jednom prenose, **↑** a **↓** vyvolajú predchádzajúce príkazy bez toho, aby sa pýtali uzla, a čipy ponúkajú bežné príkazy pre hostiteľa `meshtasticd`. Je to najlacnejší spôsob použitia shellu v rušnom meshi.
- Ponuka **⋮** tiež vkladá zo schránky a mení veľkosť textu.

Farby, priebehové riadky a `clear` sa zobrazujú tak, ako by v desktopovom termináli. Programy na celú obrazovku, ako `vi` alebo `top`, prekresľujú celú obrazovku pri každom stlačení klávesu, čo mesh nedokáže preniesť, preto terminál namiesto toho zobrazí upozornenie.

## Keď sa nezobrazujú žiadne uzly

Zoznam zostane prázdny, kým váš uzol nepočuje iný uzol.

- **Nie je pripojené zariadenie** — aplikácia nie je pripojená k uzlu. Pozri [Pripojenia](connections).
- **Hľadanie uzlov** — uzol je pripojený a počúva, ale zatiaľ nič neprišlo. Skontrolujte, či sa jeho región a predvoľba modemu zhodujú s okolitým meshom, a nechajte zapnuté **Zahrnúť neznáme**, aby sa uzol, ktorý ešte neposlal svoje meno, aj tak zobrazil. Pozri [Nastavenia — Rádio a používateľ](settings-radio-user).
- Uzol, ktorý očakávate, chýba — skontrolujte prepínače filtrov. **Zobraziť len priame uzly**, **Vylúčiť MQTT** a **Vylúčiť infraštruktúru** skryjú celú kategóriu uzlov.

## Súvisiace témy

- [Metriky uzla](node-metrics) — podrobné telemetrické prehľady pre každý uzol
- [Správy a kanály](messages-and-channels) — pošlite priamu správu uzlu
- [Mapa a body záujmu](map-and-waypoints) — zobrazte polohy uzlov na mape
- [Objavovanie lokálneho meshu](discovery) — sledovanie trasy a informácie o susedoch na skúmanie topológie
- [Merač signálu](signal-meter) — pochopte, čo znamenajú ukazovatele signálu
