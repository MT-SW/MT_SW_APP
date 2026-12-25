---
title: Nastavenia — moduly a správa
parent: Používateľská príručka
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Nastavenia — moduly a správa

Nastavte voliteľné funkčné moduly a vykonávajte správu zariadenia. Moduly rozširujú MT_SW o špecializované schopnosti — každý možno nezávisle zapnúť alebo vypnúť.

Zapnite iba moduly, ktoré používate. Vypnutie nepoužívaných modulov znižuje vysielací čas, šetrí batériu a zjednodušuje konfiguráciu. Modul, ktorý očakávate, môže chýbať z troch dôvodov: rola vášho uzla ho nezapína, váš firmvér je staršie vydanie, než ktoré ho pridalo, alebo zostavenie firmvéru ho pre tento hardvér vylučuje.

Nastavenia modulov používajú rozloženie na kartách s prepínačmi, rozbaľovacími zoznamami, textovými poľami a posúvačmi:

![Nastavenie prepínačom v zapnutej polohe](../../assets/screenshots/settings_switch.png)

![Nastavenie rozbaľovacím zoznamom, rozbalené na zobrazenie zoznamu možností](../../assets/screenshots/settings_dropdown.png)

![Nastavenie textovým poľom s zadanou hodnotou](../../assets/screenshots/settings_text_field.png)

![Karta nastavení modulu s nadpisom a zoskupenými ovládacími prvkami](../../assets/screenshots/settings_titled_card.png)

## Konfigurácia modulov

Každý modul je v **Nastavenia → Konfigurácia modulov**.

Uloženie obrazovky modulu reštartuje uzol: tlačidlo sa volá **Uložiť a reštartovať** a uzol bude na niekoľko sekúnd nedostupný. Výnimkou sú Externé upozornenie a Mesh maják: ich tlačidlo sa volá **Uložiť**. Externé upozornenie môže pri niektorých zmenách uzol stále reštartovať, zatiaľ čo zmena Mesh majáka sa použije bez reštartu.

### Modul MQTT

Prepája správy mesh siete s MQTT brokerom pre pripojenie na internet. Takto rozšíríte mesh sieť mimo dosahu LoRa alebo ju prepojíte so systémami domácej automatizácie.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Adresa | Adresa MQTT brokera | `mqtt.meshtastic.org` |
| Šifrovanie zapnuté | Pakety sa publikujú stále šifrované kanálovým kľúčom | Zapnuté |
| JSON výstup zapnutý | Publikovať a prijímať MQTT správy ako JSON. Zobrazí sa iba pre uzol s firmvérom staršim ako 2.8, ktorý podporu JSON odstránil, alebo kým je toto nastavenie ešte zapnuté | Vypnuté |
| Hlásenie mapy | Publikovať polohu na verejnú mapu — pozrite nasledujúcu kartu hlásenia mapy | Vypnuté |
| MQTT proxy klienta | Nechať pripojenú aplikáciu prenášať MQTT prevádzku uzla namiesto toho, aby sa uzol spájal s brokerom sám | Vypnuté |
| MQTT zapnuté | Zapnúť MQTT most | Vypnuté |
| MQTT proxy v tejto aplikácii | Časť **MQTT proxy klienta** na strane aplikácie: či táto aplikácia pôsobí ako tento prenášač. Ukazuje, či prenášač beží, a dá sa zapnúť iba vtedy, keď sú zapnuté **MQTT zapnuté** aj **MQTT proxy klienta**. Pozrite [MQTT](mqtt) | — |
| Heslo | Heslo na overenie | Heslo verejného brokera |
| Koreňová téma | Základná cesta MQTT témy | `msh` |
| TLS zapnuté | Použiť zabezpečené pripojenie | Vypnuté |
| Používateľské meno | Používateľské meno na overenie | Používateľské meno verejného brokera |

Keď zapnete **Hlásenie mapy**, zobrazí sa súhlasová karta s nadpisom *Súhlas so zdieľaním nešifrovaných údajov uzla
cez MQTT* a pod ňou prepínač **Súhlasím.** Zvyšok karty sa na obrazovke neobjaví, kým nesúhlasíte:

| Nastavenie | Popis |
|---------|---------|
| Súhlasím. | Výslovný súhlas s prenosom údajov vášho uzla vrátane približnej polohy, nešifrovane. Hlásenie mapy bez neho nezačne |
| Interval publikovania na mapu | Ako často hlásiť. Rozbaľovací zoznam pevných intervalov od 1 do 72 hodín — kratší sa nepodporuje |
| Posúvač presnosti | Posúvač nemá vlastný popisok. Určuje, ako hrubo sa vaša poloha publikuje, od 12 do 15; riadok pod ním ukazuje *±* výslednú vzdialenosť vo vašich jednotkách |

Podrobný návod na použitie vrátane šifrovania, súkromia a nastavenia brokera nájdete v [MQTT](mqtt).

### Modul sériového portu

Zapína komunikáciu cez sériový port pre externé integrácie zariadení (GPS moduly, senzory alebo vlastný hardvér). Keď je zapnutý, sériový port uzla môže odosielať a prijímať protobuf alebo textové dáta, takže externé mikrokontroléry alebo počítače môžu s mesh sieťou komunikovať.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Prenosová rýchlosť | Rýchlosť portu, od **110 Baud** do **921600 Baud** | Predvolené |
| Ozvena | Posielať späť cez sériový port pakety, ktoré odošlete | Vypnuté |
| Režim | Protokol, ktorým port hovorí: **Predvolený**, **Jednoduchý**, **Protobufy**, **Textová správa**, **NMEA polohy**, alebo **CalTopo**, plus `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` a `LOGTEXT` pod ich názvami vo firmvéri | Predvolený |
| Prepísať sériový port konzoly | Prevziať port, ktorý obvykle používa ladiaca konzola | Vypnuté |
| GPIO pin pre príjem dát (rxd) / GPIO pin pre odosielanie dát (txd) | GPIO piny pre sériové pripojenie | 0 |
| Sériový port zapnutý | Zapnúť sériovú komunikáciu | Vypnuté |
| Časový limit | Ako dlho čakať, kým sa prijaté dáta považujú za úplný paket. 0 použije 250 ms | 0 |

### Modul externých upozornení

Ovláda bzučiak, LED alebo vibrácie na hardvéri vášho uzla. Hodí sa pre zariadenia, ktoré musia fyzicky signalizovať príchod správy — obzvlášť užitočné pri nedozorovaných alebo vonkajších inštaláciách.

Existujú dva nezávislé spúšťače — prichádzajúca **správa** a prijatý znak **zvončeka** —
a každý môže samostatne riadiť LED, bzučiak a vibračný motorček, čo dáva šesť prepínačov. Firmvér modul zapne a vyberie výstupy na hardvéri, ktorý má bzučiak, vibračný motorček alebo LED upozornenia; inde sú všetky vypnuté.

| Nastavenie | Popis |
|---------|---------|
| Aktívny | Či je LED pin aktívny v hornej alebo dolnej úrovni. Zobrazí sa, keď je nastavený **GPIO výstupný pin** |
| Upozorniť pri prijatí zvončeka / GPIO bzučiak pri prijatí zvončeka / GPIO vibračný motorček pri prijatí zvončeka | Ktoré výstupy sa spustia pri prijatí znaku zvončeka |
| Upozorniť pri prijatí správy / GPIO bzučiak pri prijatí správy / Upozornenie vibráciou | Ktoré výstupy sa spustia pri prichádzajúcej správe |
| Externé upozornenie zapnuté | Hlavný prepínač modulu |
| Trvanie GPIO výstupu | Ako dlho trvá jedno upozornenie |
| Časový limit pripomienky | Opakovať upozornenie tak dlho, kým nebude potvrdené. **Nenastavené** pripomienky vypne |
| GPIO výstupný pin | Pin, na ktorý je pripojená LED |
| GPIO výstupný pin bzučiaka | Pin, na ktorý je pripojený bzučiak |
| GPIO výstupný pin vibrácií | Pin, na ktorý je pripojený vibračný motorček |
| Melódia | Tón prehrávaný na PWM bzučiaku, vo formáte RTTTL. Dá sa importovať zo súboru |
| Použiť I2S ako bzučiak | Namiesto toho poslať upozornenie cez zvukový výstup I2S |
| Použiť PWM bzučiak | Riadiť bzučiak pomocou PWM, čo umožňuje tóny namiesto jednej výšky. Zobrazí sa, keď je nastavený **GPIO výstupný pin bzučiaka** |

### Modul ukladania a preposielania

Ukladá správy pre uzly, ktoré boli dočasne offline, a potom ich pri ich opätovnom pripojení prehrá. Nevyhnutné pre mesh siete, kde uzly pravidelne vchádzajú do dosahu a vychádzajú z neho — zaručí, že sa správy nestratia pri krátkych odpojeniach. Server potrebuje ESP32 s PSRAM alebo uzol Linux `meshtasticd`. Uzol v role Router alebo Router Late pôsobí ako server aj vtedy, keď je nastavenie servera vypnuté.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Maximum vrátených správ z histórie | Najviac uložených správ vrátených na jednu žiadosť. 0 použije 25 | 0 |
| Okno vrátenia histórie | Ako ďaleko dozadu, v minútach, sa vracajú uložené správy. 0 použije 240 | 0 |
| Počet záznamov | Najviac správ na uloženie. 0 použije tri štvrtiny voľnej PSRAM | 0 |
| Odosielať signál živosti | Pravidelne oznamovať, že tento uzol je server ukladania a preposielania | Vypnuté |
| Server | Pôsobiť ako server ukladania a preposielania pre mesh sieť | Vypnuté |
| Ukladanie a preposielanie zapnuté | Zapnúť ukladanie a preposielanie | Vypnuté |

### Modul testu dosahu

Automatický nástroj na testovanie kvality spojenia medzi uzlami. Keď je zapnutý, uzol pravidelne vysiela testovacie správy so zvyšujúcimi sa počítadlami. Prijímací uzol tieto správy zaznamenáva, takže môžete kráčať alebo jazdiť preč a neskôr analyzovať, v akej vzdialenosti správy prestali prichádzať.

Test dosahu funguje iba na zabezpečenom primárnom kanáli. Dokiaľ primárny kanál používa predvolený
kanálový kľúč, ovládacie prvky intervalu a CSV zostávajú vypnuté — stále môžete vypnúť
už zapnutý modul — a uloženie modul núti vypnúť, ak sa kanál vrátil na verejný.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Test dosahu zapnutý | Zapnúť testovanie dosahu | Vypnuté |
| Uložiť | Zaznamenať prijaté testovacie dáta ako CSV do vlastného súborového systému uzla. Iba uzly ESP32 | Vypnuté |
| Interval odosielateľa | Čas medzi testovacími vysielaniami, vybraný z rozbaľovacieho zoznamu pevných intervalov. **Nenastavené** zastaví odosielanie | Nenastavené |

### Modul telemetrie

Ovláda, aké telemetrické údaje váš uzol zdieľa s mesh sieťou. Telemetria zahŕňa stav zariadenia (batéria, čas behu) a údaje environmentálnych senzorov (teplota, vlhkosť, tlak).

Každá zo štyroch skupín metrík má vlastný prepínač zapnutia a vlastný interval, takže batériu môžete hlásiť často a senzory zriedka. Intervaly sa pohybujú od 30 minút do 72 hodín.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Metriky kvality vzduchu zapnuté | Hlásiť údaje o prachových časticiach a senzore CO₂ | Vypnuté |
| Interval metrík kvality vzduchu | Ako často ich hlásiť | — |
| Vysielať metriky zariadenia | Posielať metriky zariadenia do mesh siete. Keď je vypnuté, idú iba pripojeným klientom. Zobrazuje sa iba vo firmvéri 2.7.13 a novšom | Vypnuté |
| Interval metrík zariadenia | Ako často hlásiť batériu, čas behu a využitie kanála | — |
| Zobrazovať stupne Fahrenheita | Používať °F na displeji zariadenia. Ide len o obrazovku uzla — aplikácia sa riadi jazykom a oblasťou vášho telefónu, pozrite [Jednotky a jazyk](units-and-locale) | Vypnuté |
| Metriky prostredia zapnuté | Hlásiť údaje pripojených environmentálnych senzorov | Vypnuté |
| Interval metrík prostredia | Ako často ich hlásiť | — |
| Meranie výkonu zapnuté | Hlásiť napätie a prúd pre jednotlivé kanály | Vypnuté |
| Interval metrík výkonu | Ako často ich hlásiť | — |
| Obrazovka výkonu | Zobrazovať údaje o výkone aj na displeji zariadenia | Vypnuté |
| Zobraziť kvalitu vzduchu na obrazovke zariadenia | Zobrazovať údaje o kvalite vzduchu aj na displeji zariadenia. Zobrazuje sa pre firmvér 2.7.18 a novšie | Vypnuté |
| Zobraziť prostredie na obrazovke zariadenia | Zobrazovať údaje o prostredí aj na displeji zariadenia | Vypnuté |

Podporované senzory a odporúčania pre konfiguráciu nájdete v [Telemetria a senzory](telemetry-and-sensors).

### Modul prednastavených správ

Vopred pripravené správy dostupné z fyzických tlačidiel uzla (pre uzly s otočnými kodérmi, klávesnicami alebo podobným vstupným hardvérom). Definujte zoznam rýchlo odosielaných správ, ktoré sa dajú poslať bez pripojeného telefónu — ideálne na terénne použitie.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Udalosť otočenia v smere hodinových ručičiek / Udalosť otočenia proti smeru hodinových ručičiek / Udalosť stlačenia kodéra | Ktorú udalosť klávesu vyvolá každá akcia kodéra: **Žiadna**, **Hore**, **Dole**, **Vľavo**, **Vpravo**, **Výber**, **Späť**, alebo **Zrušiť** | Žiadna |
| Správy | Zoznam správ oddelených novým riadkom | Prázdne |
| Pin A / Pin B / Pin stlačenia | Tri piny, na ktoré je pripojený otočný kodér | 0 |
| Otočný kodér | Použiť otočný kodér ako vstupné zariadenie | Vypnuté |
| Odoslať zvonček | Poslať spolu so správou znak zvončeka, aby mohol zaznieť externý modul upozornení prijímajúceho uzla | Vypnuté |
| Vstup Hore/Dole/Výber | Samostatná, jednoduchšia schéma vstupu pomocou tlačidiel hore/dole/výber namiesto kodéra | Vypnuté |

Niektoré dosky s vstavanými kodérmi alebo klávesmi majú nastavenia vstupu predvyplnené. Dve staršie
polia, **Prednastavená správa zapnutá** a **Povoliť zdroj vstupu**, sa zobrazia iba pre uzol s firmvérom
staršom ako 2.7, alebo kým ešte obsahujú hodnotu.

### Modul zvuku

Podpora zvuku Codec2 pre hlasovú komunikáciu s nízkou šírkou pásma cez mesh sieť. Ide o **experimentálnu** funkciu, ktorá kóduje hlas do veľmi malých dátových paketov pomocou kodeku Codec2. Vyžaduje konkrétny hardvér, mikrofón a reproduktor I2S a kvalita hlasu je nízka.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Prenosová rýchlosť | Prenosová rýchlosť Codec2, od **450 bps** do **3200 bps**. Nižšie rýchlosti používajú menej šírky pásma a dávajú horší zvuk | Predvolená |
| Codec2 zapnuté | Zapnúť zvukový modul | Vypnuté |
| I2S pin hodín | GPIO pin pre bitové hodiny I2S | 0 |
| I2S pin dát vstup | GPIO pin pre dáta I2S na vstupe | 0 |
| I2S pin dát výstup | GPIO pin pre dáta I2S na výstupe | 0 |
| I2S pin výberu slova | GPIO pin pre výber slova I2S | 0 |
| PTT pin | GPIO pin pre tlačidlo hovoru (push-to-talk). 0 použije GPIO 39 | 0 |

### Modul vzdialeného hardvéru

Ovládanie GPIO cez mesh sieť. Umožňuje vzdialenému uzlu čítať alebo zapisovať GPIO piny na inom uzle — užitočné na aktiváciu relé, čítanie spínačov alebo ovládanie externého hardvéru na diaľku.

> ⚠️ **Upozornenie:** Zapnutie **Povoliť prístup k nedefinovaným pinom** dá vzdialeným uzlom prístup ku všetkým GPIO pinom, čo môže rušiť vlastný hardvér uzla. Zapínajte ho iba na vyhradených GPIO uzloch.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Povoliť prístup k nedefinovaným pinom | Povoliť prístup k ľubovoľnému GPIO pinu (bezpečnostné riziko) | Vypnuté |
| Dostupné piny | Až 4 GPIO piny, ktoré tento uzol sprístupňuje na vzdialené čítanie/zápis | Žiadne |
| Vzdialený hardvér zapnutý | Zapnúť vzdialený prístup ku GPIO | Vypnuté |

### Modul Informácie o susedoch

Vysiela informácie o priamo počutých susedoch, čo umožňuje mapovanie topológie mesh siete. Každý zapnutý uzol pravidelne zdieľa zoznam ostatných uzlov, ktoré počuje, a kvalitu ich signálu.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Informácie o susedoch zapnuté | Zapnúť vysielanie informácií o susedoch | Vypnuté |
| Vysielať cez LoRa | Vysielať informácie o susedoch aj cez LoRa, nielen cez MQTT a pripojenú aplikáciu. Nedostupné na kanáli s predvoleným kľúčom a názvom | Vypnuté |
| Interval aktualizácie | Ako často vysielať zoznam susedov, v sekundách. Minimum 4 hodiny | 0 (predvolená hodnota firmvéru) |

Ako využiť údaje o susedoch na prieskum topológie mesh siete, pozrite [Lokálne objavovanie mesh siete](discovery).

### Modul ambientného osvetlenia

Ovláda vstavané NeoPixel alebo iné adresovateľné RGB LED na podporovanom hardvéri. Dá sa použiť ako vizuálne indikátory stavu, svetlá upozornení alebo dekoratívne efekty.

Farbu vyberte pomocou riadku **Prednastavené farby** vo vzorke alebo posúvačmi **Červená**, **Zelená** a **Modrá**.
**Rozšírené** otvorí číselné polia pre tie isté tri hodnoty.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Prúd | Prúd na napájanie LED, 0 až 31 | 10 |
| Stav LED | Zapnúť alebo vypnúť LED | Vypnuté |
| Červená / Zelená / Modrá | Jednotlivé hodnoty farebných kanálov, 0 až 255 | Odvodené z čísla uzla |

### Modul detekčného senzora

Mení váš uzol na systém upozornení pri pohybe alebo otvorení dverí. Keď GPIO pin zaznamená zmenu stavu (zistený pohyb, otvorené dvere), uzol cez mesh sieť vyšle upozornenie.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Detekčný senzor zapnutý | Zapnúť detekčný senzor. Musí byť zapnutý aj na uzloch, ktoré jeho upozornenia prijímajú alebo zobrazujú jeho záznam | Vypnuté |
| GPIO pin na sledovanie | GPIO pin pripojený k senzoru. 0 modul vypne | 0 |
| Minimálny čas medzi vysielaniami detekcie | Minimálny čas medzi vysielaniami upozornení | 0, ktoré firmvér berie ako 1 hodinu (12 hodín pri rolách Router) |
| Názov | Vlastný názov tohto senzora, použitý v jeho správach | Prázdne |
| Odoslať zvonček | Zahrnúť do upozornení znak zvončeka | Vypnuté |
| Interval vysielania stavu | Ako často posielať stav senzora, bez ohľadu na to, či niečo zistil. **Nenastavené** posiela iba pri detekcii | Nenastavené |
| Typ spúšťača | Ako stav pinu zodpovedá udalosti detekcie: **Vysoký**, **Nízky**, **Nábežná hrana**, **Dobežná hrana**, **Obe hrany vysoké**, alebo **Obe hrany nízke** | Vysoký |
| Použiť interný pull-up | Zapnúť interný pull-up rezistor pinu | Vypnuté |

### Modul počítadla osôb

Počítadlo ľudí pomocou Wi-Fi a BLE probe požiadaviek. Počíta okolité zariadenia pasívnym počúvaním probe požiadaviek, ktoré telefóny a notebooky vysielajú pri hľadaní sietí. Dostupné iba na zariadeniach ESP32. Počty sú približné, pretože jeden človek môže nosiť viac zariadení, takže modul sa hodí na odhad návštevnosti na turistických chodníkoch alebo na podujatiach.

| Nastavenie | Popis | Predvolené |
|---------|---------|---------|
| Prah BLE (dBm) | Rovnaký limit pre BLE reklamy | 0, ktoré firmvér berie ako −80 dBm |
| Počítadlo PAX zapnuté | Zapnúť počítanie osôb. Aby fungovalo, na uzle musia byť vypnuté Wi-Fi aj Bluetooth | Vypnuté |
| Interval aktualizácie | Ako často hlásiť počty | — |
| Prah Wi-Fi (dBm) | Ignorovať Wi-Fi probe slabšie než toto, aby sa nerátali vzdialené zariadenia | 0, ktoré firmvér berie ako −80 dBm |

### Modul stavovej správy

Stavová správa nemá obrazovku modulu. Upravuje sa spolu so zvyškom identity uzla v [Nastavenia — rádio a používateľ](settings-radio-user#profil-používateľa).

### Modul Mesh maják

Vysiela pozvánku do vašej mesh siete a prijíma pozvánky od ostatných. Položka sa zobrazí iba na uzloch s firmvérom 2.8.0 alebo novším. Úplný postup nájdete v [Lokálne objavovanie mesh siete](discovery).

### Modul TAK

Integrácia Team Awareness Kit pre spoluprácu s ATAK a WinTAK. Položka je označená **TAK (ATAK)**. Pred zobrazením v zozname modulov musia platiť dve veci: uzol musí mať firmvér 2.8.0 alebo novší a jeho **Rolu zariadenia** v **Nastavenia → Konfigurácia zariadenia → Zariadenie** musí mať nastavenú na **TAK** alebo **TAK Tracker**. Podrobné nastavenie a použitie nájdete v [Integrácia TAK](tak).

## Správa

### Vzdialená správa

Vzdialená správa mení nastavenia iného uzla cez mesh sieť. Cieľový uzol musí mať váš verejný kľúč uvedený ako jeden zo záznamov **Správcovský kľúč**, nastavených na obrazovke **Nastavenia → Zabezpečenie** na ňom.

1. Klepnite na cieľový uzol v zozname uzlov, aby sa otvorila jeho obrazovka podrobností.
2. V karte **Správa** klepnite na **Vzdialená správa**. Aplikácia najprv nadviaže reláciu s uzlom a zobrazí *Nadväzujem vzdialenú reláciu…*, potom otvorí jeho **Nastavenia**.
3. Upravte konfiguráciu.
4. Klepnite na **Uložiť** alebo **Uložiť a reštartovať**. Zmeny sa odošlú cez mesh sieť.

### Akcie zariadenia

**Nastavenia → Správa** obsahuje jednorazové akcie, každá za potvrdzovacím dialógom:

| Akcia | Čo robí |
|---|---|
| Nastaviť čas | Pošle hodiny vášho telefónu do uzla |
| Reštartovať | Reštartuje uzol |
| Reštartovať do režimu DFU | Reštartuje uzol nRF52 do jeho zavádzača, kde zostane mimo mesh siete, kým sa nenahrá nový firmvér alebo sa nevykoná reset. Na zavádzači 2.6.0 a novšom spustí nainštalovaný firmvér po 6 minútach bez aktivity aktualizácie. Zobrazí sa iba pre uzly nRF52 |
| Vypnúť | Vypne uzol |
| Obnovenie továrenských nastavení | Vráti každé nastavenie na továrenskú predvolenú hodnotu |
| Reset databázy uzlov | Vymaže databázu uzlov. Tento dialóg obsahuje prepínač **Zachovať obľúbené?** |

> ⚠️ **Upozornenie:** Obnovenie továrenských nastavení vymaže všetky nastavenia, kanály a kľúče a nedá sa vrátiť späť. Pred resetom použite **Exportovať konfiguráciu** na uloženie nastavení uzla a **Zálohovať kľúče** na obrazovke Zabezpečenie na uloženie jeho kľúčov, aby ste ich potom mohli obnoviť.

### Záloha a obnova

**Nastavenia → Záloha a obnova** zapíše celú konfiguráciu pripojeného uzla do súboru pomocou **Exportovať konfiguráciu** a uloženého súboru sa pomocou **Importovať konfiguráciu** znovu načíta.
Nastavenia správy dopravy sa exportujú, ale pri importe sa neaplikujú. Exportujte pred obnovením továrenských nastavení alebo ak chcete nastavenie jedného uzla skopírovať na druhý. Sekcia sa zobrazí iba pre váš vlastný uzol, nie cez vzdialenú správu.

Tá istá sekcia zálohuje údaje samotnej aplikácie pre uzol: jeho správy a uzly tak, ako sú uložené v aplikácii, nie nastavenia uzla.

- **Zálohovať dáta aplikácie** uloží tieto údaje do súboru pomenovaného podľa uzla a dátumu. Obsahuje aj výlety s fotkami, zapamätané výsledky plánovača, históriu zariadení, uložené oblasti šírenia, importované vrstvy mapy a konverzácie a pamäť asistenta. Obnovenie ich pridá a ostatné nezmaže (zoznam výsledkov plánovača a história toho istého zariadenia sa berú zo zálohy). Stiahnuté mapy, terén, budovy a modely do zálohy nepatria.
- **Obnoviť dáta aplikácie** nahradí správy a uzly aplikácie pre daný uzol zálohou, po potvrdení. Prijme iba nepoškodenú zálohu vytvorenú aplikáciou s rovnakou verziou databázy. Obnova sa prejaví až po reštarte aplikácie a opätovnom pripojení k tomuto uzlu.

Obe akcie najprv po potvrdení odpoja uzol a pracujú s údajmi pripojeného uzla. Ak nie je pripojený žiadny uzol, pracujú s údajmi naposledy pripojeného uzla. Zostanú vypnuté s riadkom *Najprv sa pripojte k rádiu. Zatiaľ nie sú žiadne dáta aplikácie na zálohovanie alebo obnovenie.*, dokým aplikácia neuloží dáta pre nejaký uzol.

### Pokročilé

**Nastavenia → Pokročilé** zhromažďuje nástroje, ktoré čítajú alebo prepisujú lokálny stav, a rovnako sa zobrazuje iba pre váš vlastný uzol: **Aktualizácia firmvéru** na hardvéri s podporou OTA, **Vyčistiť databázu uzlov**, **Server TAK**, **Lokálne objavovanie mesh siete** a **Panel ladenia**.

#### Vyčistenie databázy uzlov

Odstraňuje uzly z databázy uzlov — z kópie v aplikácii *aj* z databázy samotného uzla, takže nejde len o čistenie zobrazenia. Dva filtre sa kombinujú, nepôsobia oddelene; obrazovka to uvádza ako *Výbery sa sčítavajú*.

- **Vyčistiť uzly naposledy videné pred viac ako N dňami** — vždy sa uplatní. Posúvač ide od 7 dní do 365 a začína na 30; keď je zapnuté **Vyčistiť iba neznáme uzly**, jeho spodná hranica klesne na 0.
- **Vyčistiť iba neznáme uzly** — zúži to isté odstránenie na uzly, ktoré nikdy neposlali svoje používateľské údaje. Limit veku sa na to stále uplatní.

Obrazovka ukazuje uzly zaradené na odstránenie, ako upravujete filtre. **Vyčistiť teraz** vykoná odstránenie po ešte jednom potvrdení a nedá sa vrátiť späť. Obľúbené uzly, ignorované uzly a uzly s verejným kľúčom počutým za posledných sedem dní sa nikdy neodstránia, bez ohľadu na filtre — preto môže byť zoznam zaradených uzlov kratší, než čakáte.

#### Panel ladenia

Otvorí karty **Pakety** a **Logy aplikácie** na prezeranie, filtrovanie a export diagnostického výstupu. Úplný postup nájdete v [Logy ladenia](debug-logs).

### Nastavenia aplikácie

Sekcia **Aplikácia** na obrazovke **Nastavenia** konfiguruje aplikáciu, nie uzol, a zobrazí sa iba vtedy, keď je vybraný váš vlastný uzol. Obsahuje, v tomto poradí:

- **Povoliť analytiku a hlásenie pádov.** — prihlásiť sa alebo odhlásiť z diagnostiky. Iba verzia pre Google Play.
- **Poskytovať polohu telefónu mesh sieti** — zdieľať polohu tohto telefónu, keď uzol nemá GPS zámok. Potrebuje presnú polohu: ak je povolená približná poloha, zapnutie vyžiada presnú. Keď telefón leží nehybne, jeho GPS odpočíva: po troch zámkoch za sebou na tom istom mieste, s presnosťou, s akou váš uzol zdieľa svoju polohu, aplikácia prestane pýtať polohu, kým sa telefón nepohne, a uzol ďalej vysiela poslednú polohu. GPS zostáva zapnutý, keď žiadny kanál nezdieľa polohu, s plnou presnosťou, pri role Lost and Found alebo na telefóne bez senzora pohybu.
- **Kompaktné kódovanie pre cyriliku** — ako sa spracúvajú znaky podobné latinským v názvoch.
- **Jazyk**, **Téma** a **Jednotky**. Okrem svetlej, tmavej a dynamickej má **Téma** dve **čiernobiele** témy (svetlá: biele pozadie a tmavý text, tmavá: čierne pozadie a svetlý text). V nich je celý vnútok aplikácie v odtieňoch sivej vrátane signálu, grafov, farieb uzlov a mapy. Dialógy a ponuky môžu stále zobrazovať niekoľko farieb. **Jednotky** sú metrické, imperiálne alebo podľa systému a je to položka, na ktorú vás posiela [Jednotky a jazyk](units-and-locale).
- **Zobrazovať úplné časové známky správ**.
- **Limit vyrovnávacej pamäte DB zariadenia**, ktorý určuje, koľko histórie sa uchováva.
- **Exportovať pakety testu dosahu**, **Exportovať všetky pakety** a **Exportovať databázu uzlov**.
- **Rozloženie uzlov** — koľko podrobností ukazuje každý riadok zoznamu uzlov.
- **Nastavenie Wi-Fi pre mPWRD-OS** — pozrite [Pripojenia](connections).
- **Filter správ** — skrýva prichádzajúce správy, ktoré obsahujú slová, ktoré zadáte. Bez nakonfigurovaných slov nerobí nič.
- **Systémová AI** — zobrazí sa iba tam, kde sú dostupné funkcie aplikácie; pozrite [Funkcie aplikácie](app-functions).

Nad sekciou **Aplikácia** je sekcia **Oprávnenia**, takže sa používateľ, ktorý oprávnenie preskočil pri úvodnom nastavení, môže k nemu vrátiť. Pod ňou je **Informácie** s **Zobraziť úvod**, **Upozornenia aplikácie**, **Systémové nastavenia**, **O aplikácii**, verziou aplikácie a **Chirpy Hop**, hrou s behom. Obrazovku uzatvára **Pomoc a dokumentácia**.

### O aplikácii

**Nastavenia → O aplikácii** obsahuje identitu samotnej aplikácie, nie uzla, v troch sekciách:

- **Čo je MT_SW?** — stručný popis projektu.
- **Aplikácie** — otvorí sa s **Potrebujete hardvér?**, rotujúcim kolotočom obľúbených zariadení, ktorý odkazuje na miesto, kde si ho kúpiť. Uvádza tiež repozitár na GitHube, aktuálnu verziu aplikácie a **Poďakovania** (pozrite ďalšiu sekciu).
- **Informácie o projekte** — odkazy na webovú stránku, na túto dokumentáciu a na licenciu GNU GPL v3, pod ktorou je aplikácia vydaná.

Pätička uvádza autorské práva a to, že aplikácia je slobodný softvér bez záruky, ktorý môžete šíriť za rovnakej licencie.

### Poďakovania

Dostupné z **O aplikácii**, zoznamuje každú knižnicu s otvoreným zdrojovým kódom, ktorú aplikácia obsahuje, s jej licenciou, generované pri zostavení pomocou AboutLibraries.

### Riešenie problémov so vzdialenou správou

- **„Nepodarilo sa dosiahnuť uzol — skúste znova alebo sa priblížte.“** Cieľ môže byť mimo dosahu alebo offline, alebo nemá váš verejný kľúč uvedený ako správcovský kľúč. Skontrolujte záznamy **Správcovský kľúč** na cieľovom uzle.
- **„Pripojte sa k rádiu, aby ste mohli spravovať vzdialené uzly.“** Váš vlastný uzol nie je pripojený. Znova ho pripojte na obrazovke [Pripojenia](connections).
- **Zmeny sa neaplikujú** — niektoré nastavenia vyžadujú reštart, aby sa prejavili. Po uložení skúste akciu Reštartovať.

## Súvisiace témy

- [Nastavenia — rádio a používateľ](settings-radio-user) — základné nastavenia uzla a profilu používateľa
- [Referencia konfigurácie modulov](https://meshtastic.org/docs/configuration/module) — podrobná dokumentácia modulov na meshtastic.org
- [Časté otázky](https://meshtastic.org/docs/faq/) — bežné otázky na meshtastic.org
