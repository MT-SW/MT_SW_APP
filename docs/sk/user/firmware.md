---
title: Aktualizácie firmvéru
parent: Používateľská príručka
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Aktualizácie firmvéru

Udržujte svoj uzol mesh na najnovšom firmvéri kvôli novým funkciám, opravám chýb a bezpečnostným vylepšeniam.

## Kontrola aktualizácií

1. Otvorte **Nastavenia** pre pripojený uzol a v časti **Rozšírené** ťuknite na **Aktualizácia firmvéru**. Položka sa zobrazí iba pri uzloch s podporou OTA.
2. Obrazovka sa otvorí s kartou vášho rádia: jeho obrázok a názov, firmvér, ktorý používa, a ako sa vybraná verzia porovnáva: **Aktuálne**, **Verzia X je dostupná**, alebo **Verzia X je staršia ako tento firmvér**, keď by inštalácia rádio vrátila na staršiu verziu. **Rozšírené** na karte ukazuje cieľ PlatformIO a architektúru, na účely podpory.
3. Pod kartou vyberte kanál vydaní. Poznámky k vybranému vydaniu sú pod tlačidlom **Aktualizovať**. Novšia verzia je hneď navrchu a vybraná ako predvolená, aj pri MT_SW_FIRMWARE, a nové dosky z vydania sa v zozname objavia bez aktualizácie aplikácie.

![Karta rádia s dostupnou aktualizáciou](../../assets/screenshots/firmware_radio_card.png)

Aplikácia vás tiež upozorní, keď je pripojený uzol za najnovším stabilným vydaním. Záložka **Pripojiť** zobrazí kartu **Dostupná aktualizácia firmvéru**, ktorá uvádza nainštalovanú a stabilnú verziu, a upozornenie hovorí to isté raz pre každý uzol a vydanie. Jeho tlačidlo sa volá **Aktualizovať**, keď aplikácia vie uzol aktualizovať cez aktuálne spojenie, a otvorí obrazovku Aktualizácia firmvéru s vybraným stabilným vydaním. Volá sa **Otvoriť MT_SW_APP Flasher**, keď aplikácia nemôže.

## Spôsoby aktualizácie

Obrazovka Aktualizácia firmvéru vyberie spôsob podľa toho, ako je uzol pripojený. Tlačidlo **Aktualizovať** nesie ikonu tohto spôsobu: Bluetooth, Wi-Fi alebo USB.

| Pripojenie | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Sieť | — | Wi-Fi OTA | — |
| USB | Prenos súborov cez USB | — | Prenos súborov cez USB |

Keď tabuľka pre dané pripojenie nemá spôsob, obrazovka oznámi, že aktualizácie firmvéru cez toto pripojenie nie sú podporované. Pripojte sa iným spôsobom, alebo použite [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) cez Bluetooth

Najbežnejší spôsob aktualizácie pre používateľov Androidu:

> ⚠️ **Varovanie:** Prerušenie aktualizácie firmvéru môže nechať uzol bez možnosti spustenia. Telefón alebo počítač nechajte v blízkosti a obe zariadenia napájané, kým sa aktualizácia nedokončí.

1. Uistite sa, že je váš uzol pripojený cez Bluetooth.
2. Prejdite na obrazovku Aktualizácia firmvéru.
3. Vyberte **Stabilný**, **Alfa**, **Nočný** alebo **Lokálny súbor**, potom vyberte požadovanú verziu firmvéru.
4. Skontrolujte zoznam **Pred aktualizáciou sa uistite, že:** nad tlačidlom: rádio je nabité alebo pripojené do siete, telefón alebo počítač zostáva blízko a aplikácia zostáva otvorená, kým sa neskončí. Cez Wi-Fi druhý riadok znie „váš telefón alebo počítač a zariadenie sú na tej istej sieti“, cez USB „kábel zostáva zapojený“.
5. Ťuknite na **Aktualizovať**. Aktualizácia sa spustí hneď. Keď je zapnuté **Vymazať zariadenie pri aktualizácii**, najprv sa opýta **Vymazať a aktualizovať?**. Pri **Lokálnom súbore** tlačidlo znie **Vybrať lokálny súbor** a otvorí výber súboru.
6. Počkajte, kým sa aktualizácia dokončí. Obrazovka hovorí, v ktorom kroku je: **Príprava rádia**, potom **Odosielanie firmvéru**, potom **Reštartovanie rádia**. Kým aplikácia komunikuje s rádiom, **Podrobnosti** ukazujú, čo práve robí.

![Zoznam nad tlačidlom Aktualizovať](../../assets/screenshots/firmware_checklist.png)

![Odosielanie firmvéru s priebehom prenosu](../../assets/screenshots/firmware_sending.png)

Kým sa aktualizácia sťahuje, spracúva, nahráva alebo overuje, obrazovka zostáva zapnutá. Počas aktualizácie, vrátane kontroly bootloadera, systémové tlačidlo späť alebo gesto a šípka v hornej lište sa opýtajú **Zastaviť aktualizáciu?** s **Zastaviť** a **Pokračovať**. Uzol, ktorý je uprostred aktualizácie, zostáva v režime aktualizácie, kým ju nedokončíte alebo neobnovíte. Môžete tiež ťuknúť na **Spustiť Chirpy Hop**, aby ste si zahrali krátku hru s behom: ťuknutím skočíte, potiahnutím nadol sa skrčíte. Priebeh aktualizácie zostáva viditeľný nad hrou a späť vás vráti na obrazovku aktualizácie. Keď sa aktualizácia skončí alebo zlyhá, hra sa zastaví a ponúkne **Späť k aktualizácii**. Váš najlepší výsledok sa uchováva na tomto zariadení.

![Firmvér kontroluje aktualizácie](../../assets/screenshots/firmware_checking.png)

Niektoré dosky sa dodávajú s bootloaderom, ktorý nevie prijať aktualizáciu cez Bluetooth. Pri takých obrazovka pred spustením zobrazí varovnú kartu s nápovedou pre dosku, ak existuje. **Už nezobrazovať pre toto zariadenie** ju skryje pre tento uzol. Keď stock bootloader nRF obmedzuje rýchlosť nahrávania, obrazovka to oznámi počas nahrávania a znova na obrazovke úspechu, s odkazom na Meshtastic nRF52 Bootloader, ktorý robí aktualizácie cez Bluetooth oveľa rýchlejšími.

#### Vymazať zariadenie pri aktualizácii

Kde ho aplikácia ponúka, nad tlačidlom aktualizácie sa zobrazí prepínač **Vymazať zariadenie pri aktualizácii**. Je to voľba pre každú aktualizáciu zvlášť a nikdy sa neukladá.

| Spôsob | Čo vymazanie robí |
|---|---|
| BLE / Wi-Fi OTA | Obnoví výrobné nastavenia zariadenia, keď je aktualizácia overená. Všetky nastavenia a párovanie Bluetooth sa odstránia. |
| USB | Úplne vymaže flash zariadenia a potom nainštaluje vybraný firmvér od nuly. |

Nie je ponúkané pre lokálny súbor firmvéru ani počas obnovovacej aktualizácie; vymazanie cez USB beží podľa postupu údržby uvedeného nižšie (Android a počítač). Cez USB je ponúkané iba pre uzly nRF52 a RP2040, a keď aplikácia nemôže jeden bezpečne vymazať, prepínač je zobrazený ako nedostupný s dôvodom. Potom zariadenie treba znova nastaviť — a znova spárovať.

### Neznámy hardvér: výber druhu

Keď aplikácia nevie, čo je za hardvér (doska domácej výroby / PRIVATE_HW, alebo port či zariadenie vybraté bez pripojenia), obrazovka aktualizácie zobrazí tlačidlá **ESP32**, **nRF52** a **RP2040**. Voľba určí, ktorý inštalátor sa použije; potom vyberiete vlastný súbor. Druh, ktorý sa nedá nahrať cez aktuálne pripojenie, je sivý. Všetky verzie (kábel, kde to systém podporuje). Bez pripojenia sa tlačidlá zobrazia až po výbere **Nie je v zozname (DIY alebo iné)** na konci zoznamu modelov. Otázka a táto položka sa zobrazia iba pri lokálnom súbore, lebo pre takú dosku nie je čo sťahovať.

### ESP32 cez Bluetooth bez pripojenia k aplikácii

Funkčný ESP32, ktorý nie je pripojený k aplikácii, sa dá vybrať v zozname zariadení Bluetooth (záložka „Iné zariadenie“), zadať jeho model a nahrať súbor. Aplikácia potom zariadeniu pošle príkaz režimu OTA priamo a zapíše súbor cez Bluetooth.

Funguje to iba vtedy, ak zariadenie už má OTA oddiel (závisí to od toho, ako bolo nainštalované; aplikácia to nemôže zmeniť). Bez neho zariadenie odmietne a nič sa nezmení. Nefunguje ani na zariadení so zapnutým spravovaným režimom. Ak OTA oddiel nie je, pripojte zariadenie káblom a urobte úplnú inštaláciu v aplikácii (továrenský / úplný súbor, aj váš vlastný úplný súbor z našej distribúcie). Úplná inštalácia vymaže nastavenia, kanály a kľúče, preto si najprv uložte zálohu údajov. Potom OTA oddiel existuje.

### OTA cez Wi-Fi (ESP32 pripojené do siete)

Keď je uzol ESP32 pripojený cez sieť a nie cez Bluetooth, aplikácia ponúka **Wi-Fi OTA**, ktoré posiela tú istú aktualizáciu cez TCP:

1. Pripojte sa k uzlu cez sieť (pozri [Pripojenia](connections)).
2. Otvorte obrazovku Aktualizácia firmvéru a vyberte verziu.
3. Ťuknite na **Aktualizovať**. Uzol a váš telefón alebo počítač nechajte na tej istej sieti počas celého prenosu.

Wi-Fi OTA nainštaluje obrazový súbor aplikácie ESP32, súbor `.bin`, namiesto `.uf2`, ktorý používa aktualizácia cez USB. Aplikácia vyberie správny súbor z vydania za vás.

#### Prvýkrát na ESP32 s firmvérom MT_SW: úplný súbor (`-full.bin`)

Aktualizácia cez vzduch (OTA) z tejto aplikácie funguje na ESP32 až potom, čo raz nahráte špeciálny úplný súbor (`-full.bin`).

- Nahrajte tento súbor z webovej stránky: pôvodným webovým flasherom alebo iným. Nahrávanie z tejto aplikácie nebude fungovať.
- **Varovanie:** súbor vymaže všetky nastavenia zariadenia. Najprv si urobte zálohu nastavení, potom nahrajte súbor a potom nastavenia obnovte.
- Potom bude každá ďalšia aktualizácia cez Wi-Fi z tejto aplikácie fungovať.
- Ak ste už nahrali pôvodný firmvér webovým flasherom a použili možnosť vymazania, máte to vyriešené a môžete hneď aktualizovať.
- Ak potrebujete `-full.bin` pre svoje zariadenie, opýtajte sa tím MT_SW a napíšte mu, aký hardvér máte.

Rovnaká informácia sa zobrazí na obrazovke Aktualizácia firmvéru, keď pri ESP32 vyberiete **Lokálny súbor**.

### ESP32 cez USB (Android a počítač)

**Výber a nástroje:** „Aktualizácia softvéru“ alebo „Úplná inštalácia“; rozšírené nastavenia sú za ikonou ozubeného kolieska.

**Nástroje pre ESP32 (Android a počítač).** Automatická záloha nastavení pred nahrávaním (dá sa vypnúť), kontrola, či súbor sedí do oddielu, úplná záloha pamäte do súboru, informácie o čipe a sériový monitor. Na zariadení nevyskúšané. Zálohy obsahujú kľúče zariadenia, nezdieľajte ich.

**Ďalšie možnosti USB pre ESP32.** Za ozubeným kolieskom ESP32: komprimované nahrávanie (predvolene zapnuté), rýchlosť až 921600, pripravené adresy pre ďalšie súbory a vymazanie pamäte s potvrdením. Veľkosť flash sa načíta z čipu. Na zariadení nevyskúšané.

**Čistá inštalácia z vydania cez USB.** Keď je zapnutá úplná inštalácia, aplikácia si sama stiahne súbor .factory.bin zariadenia. Na zariadení nevyskúšané.

Pripojte zariadenie káblom a pripojte sa k nemu cez USB. Bežný súbor aplikácie zapíše iba aplikáciu. Továrenské a úplné súbory potrebujú „Úplnú inštaláciu“. Rozšírený režim dovoľuje adresu, ďalšie súbory, vymazanie flash (iba úplná inštalácia) a rýchlejší zápis. iPhone/iPad to nepovoľujú.

### Aktualizácia cez USB v aplikácii

Keď je váš uzol nRF52 alebo RP2040 pripojený cez **USB/sériovú linku** (namiesto Bluetooth), obrazovka Aktualizácia firmvéru ponúka **Prenos súborov cez USB**. Aplikácia reštartuje zariadenie do režimu aktualizácie a potom zobrazí **Aktualizácia cez USB** ako očíslované kroky: prvý, uvedenie rádia do režimu aktualizácie, je už hotový, a **Vybrať jednotku** sa opýta na jednotku zariadenia, potom aplikácia zapíše súbor `.uf2` na ňu. Na počítači tento krok znie **Uložiť firmvér** a súbor uloží cez výber súboru. Táto možnosť sa zobrazí iba pri pripojení cez USB/sériovú linku. Cez Bluetooth nie je dostupná a uzly ESP32 v aplikácii nemajú cestu aktualizácie cez USB.

![Aktualizácia cez USB ako očíslované kroky, tak ako ich zobrazuje počítač](../../assets/screenshots/firmware_usb_steps.png)

Webová aplikácia robí tú istú aktualizáciu cez Web Serial: reštartuje uzol do režimu DFU a uloží `.uf2` cez dialóg ukladania prehliadača; tam vyberte jednotku DFU uzla. Tam, kde prehliadač nemá dialóg ukladania, súbor príde ako sťahovanie a aktualizácia sa dokončí, až keď ho skopírujete na túto jednotku. Je to jediná aktualizácia, akú webová aplikácia ponúka; aktualizácie cez Bluetooth a uzly ESP32 potrebujú aplikáciu pre Android alebo počítač, alebo [Web Flasher](https://flasher.meshtastic.org). Zoznam vydaní sa sťahuje iba na stránkach, ktoré hostiteľ firmvéru povoľuje, takže vlastná kópia webovej aplikácie sa aktualizuje z lokálneho súboru.

Vendorský bootloader nRF dodaný ako `.zip` (napr. RAK WisBlock RAK4631) sa nedá skopírovať na jednotku. Použite aktualizáciu bootloadera v aplikácii, alebo nahrajte `.zip` nástrojom sériového DFU, napríklad `adafruit-nrfutil`. Bootloader dodaný ako `update-....uf2` sa **dá** nainštalovať skopírovaním na jednotku; tak funguje aj aktualizácia bootloadera v našej aplikácii. Aplikácia zobrazí nápovedu, keď platí cesta iba cez sériovú linku.

### Obnovenie továrenských nastavení a aktualizácia bootloadera

Na pripojení **USB/sériová linka** sa zariadenia nRF52 a RP2040 môžu vymazať ako súčasť aktualizácie — to je voľba **Vymazať zariadenie pri aktualizácii** opísaná vyššie na tejto stránke. Zariadenia nRF52 navyše ponúkajú **Aktualizovať bootloader**, ak je pre dosku zverejnený aktualizovaný bootloader; zariadenia RP2040 nepoužívajú bootloader Adafruit, takže ho nikdy nevidia. Aktualizácia nainštaluje vydanie [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) uvedené na karte.

Obe fungujú na Androide a počítači (na počítači vyberiete priečinok jednotky zariadenia). iPhone/iPad ich nemajú — na počítači použite [Web Flasher](https://flasher.meshtastic.org).

Pred oboma vyberte verziu firmvéru: aplikácia ich skryje, kým nie je vybraté vydanie, lebo firmvér sa po vymazaní zariadenia alebo zápise nového bootloadera znova nainštaluje.

Vymazanie cez USB aj aktualizácia bootloadera zapisujú dva súbory po sebe, takže sa dvakrát opýtate na jednotku aktualizácie zariadenia: raz pre obraz vymazania alebo bootloadera, potom znova pre firmvér. Každý prechod zobrazí svoje očíslované kroky. Vymazanie sa spustí hneď, ako ťuknete na **Vybrať jednotku** a vyberiete ju; aktualizácia bootloadera najprv zobrazí nainštalovanú a najnovšiu verziu a nič sa nezapíše, kým neťuknete na **Nainštalovať bootloader**. **Preskočiť** znovu nainštaluje firmvér bez neho.

Aplikácia číta `INFO_UF2.TXT` z jednotky, ktorú vyberiete, aby potvrdila, že ide naozaj o jednotku aktualizácie zariadenia, a aby pred zápisom určila dosku.

Pri aktualizácii bootloadera aplikácia tiež číta nainštalovanú verziu bootloadera z `INFO_UF2.TXT` a ukáže ju vedľa najnovšieho vydania, ešte pred zápisom. Keď bežiaci firmvér nehlási svoj bootloader, nainštalovaná verzia sa zobrazí až potom, čo sa zariadenie reštartovalo do režimu aktualizácie. Ak sa obe zhodujú, bootloader zostane, ako je: ťuknite na **Ďalej** a firmvér sa znova nainštaluje. Inak vyberte **Nainštalovať bootloader** na zápis, alebo **Preskočiť** na nainštalovanie firmvéru bez zmeny.

![Nainštalovaný a najnovší bootloader pred zápisom čohokoľvek](../../assets/screenshots/firmware_bootloader_review.png)

Na nRF52 musí aplikácia vedieť, aký Bluetooth stack zariadenie používa, ešte predtým, než sa spustí, lebo bootloader nevie prečítať, kým sa zariadenie nereštartuje. Ak stack nevie potvrdiť, odmietne vymazanie a nasmeruje vás na [Web Flasher](https://flasher.meshtastic.org). Vo Web Flasheri môže zlý výber Bluetooth stacku nechať uzol obnoviteľný iba programátorom hardvéru.

Keď je jednotka čitateľná, spôsob vymazania zariadenia nRF52 závisí od jeho bootloadera:

- **Novšie bootloadery sa vymažú samy.** Bootloader, ktorý v `INFO_UF2.TXT` oznamuje podporu továrenského vymazania (OTAFIX 2.4 a novšie), prijme jediný, od dosky nezávislý súbor vymazania. Bootloader vymaže vaše nastavenia, kanály, kľúče a uloženú sieť uzlov sám, nechá nainštalovaný firmvér na mieste a o sekundu či dve sa vráti ako jednotka aktualizácie pre súbor firmvéru. Na tejto ceste niet voľby Bluetooth stacku, ktorú by ste mohli pokaziť.
- **Staršie bootloadery potrebujú vymazanie špecifické pre Bluetooth stack.** Na nich aplikácia zapíše malý program vymazania zodpovedajúci Bluetooth stacku vášho zariadenia a potom ho spustí cez sériový port. Ak jednotka hlási iný stack, než sa čakalo, aplikácia odmietne a neháda.

Aplikácia vyberie cestu podľa toho, čo jednotka hlási; nevyberáte ju vy.

Ako pri Bluetooth, **Aktualizovať bootloader** sa opýta, ktorý bootloader nainštalovať (pozri nižšie) a čo vrátiť späť: **váš vlastný súbor .uf2** alebo oficiálne vydanie, ktoré sa zapíše iba vtedy, keď ho vyberiete, po varovaní.

### Verzia bootloadera a aktualizácia cez Bluetooth

Uzol nRF52 s firmvérom, ktorý hlási verziu svojho bootloadera, ju zobrazí, kým beží. Karta zariadenia na obrazovke firmvéru potom ukáže riadok **Bootloader** s najnovším vydaním vedľa, pri akomkoľvek pripojení. Každý bootloader pred 2.6.0 hlási rovnakú hodnotu, takže tieto ukazujú **Bootloader: staršie ako 2.6.0**. Uzol, ktorý nehlási žiadnu verziu, nezobrazí riadok.

Obrazovka ponúka **Aktualizovať bootloader** cez Bluetooth, keď platí všetko toto:

- uzol je pripojený cez Bluetooth

Po ťuknutí na tlačidlo vyberiete, **ktorý bootloader** nainštalovať:

- **Najnovšia verzia** (predvolene). Ak ju zariadenie už má, nič sa nezapíše.
- **Iná verzia**, vrátane starších, zo zoznamu vydaní načítaného z internetu; stiahnutie sa overí kontrolným súčtom.
- **Vlastný súbor bootloadera**: `.zip` cez Bluetooth, `.uf2` cez USB.

Naposledy stiahnutý balík bootloadera zostáva v aplikácii: ten istý sa dá nainštalovať znova bez internetu a zoznam verzií z posledného sťahovania zostáva dostupný. Pôvodný firmvér sa stále sťahuje z internetu.

Na obrazovke aktualizácie **Uložené bootloadery** uchováva balíky pre najviac 5 modelov (jedna verzia na model) pre miesta bez internetu. Uložený balík sa použije automaticky. Keď vyjde novšia verzia, **Aktualizovať** ju stiahne pre uložené modely, **Nahradiť** vymení model za iný a **Vymazať** uvoľní miesto. Vlastný súbor firmvéru priniesete sami.

Pri ukladaní vyberiete **model a verziu**. Keď vyjde novšia, obrazovka aktualizácie sa opýta, či ju stiahnuť pre všetky uložené modely, pre jeden, alebo teraz nie. **Bootloader ručne** (doska domácej výroby nRF52 alebo bez známeho modelu) vám dovolí vybrať model a verziu, stiahnuť ju raz alebo uložiť a nainštalovať s vlastným súborom firmvéru. Názov modelu sa vtedy neoverí: zlá voľba môže zariadenie zničiť.

**nRF cez kábel** (Android a počítač): pri zariadení nRF52, pripojenom alebo vybranom zo zoznamu, obrazovka aktualizácie ponúka **Aktualizovať bootloader** a **Vymazať** (iba vymazať, alebo vymazať a nainštalovať firmvér). Aplikácia reštartuje zariadenie do režimu aktualizácie sama (pripojené, alebo vybrané zo zoznamu portov); ak sa žiadna jednotka neobjaví, stlačte RESET dvakrát. Potom vyberte jednotku. Cez Bluetooth sa bootloader dá nainštalovať aj na zariadenie vybrané bez pripojenia (**Aktualizovať bootloader**).

**Vymazanie nRF52 cez Bluetooth (všetky verzie).** Tlačidlo **Vymazať** funguje aj cez Bluetooth, takisto na iPhone/iPad a bez internetu: aplikácia pošle svoj vlastný malý program, ktorý na nRF52840 vymaže nastavenia, kanály, kľúče, zoznam uzlov a párovania, a potom nainštaluje firmvér alebo nechá zariadenie v režime aktualizácie. Bootloader sa nedotkne; externá pamäť sa nevymaže. Pred každým vymazaním (aj káblom) sa aplikácia opýta ešte raz a musíte zaškrtnúť políčko. Na zariadení nevyskúšané.

Aktualizácia: zariadenie, ktoré sa reštartuje počas zápisu na jednotku, sa už nehlási ako zlyhanie; nápoveď, aby ste počas aktualizácie bootloadera odpojili USB. Kvalita vzduchu: indexy VOC a NOx.

Až 5 oficiálnych vydaní firmvéru sa dá uložiť pre terén pod ozubeným kolieskom na obrazovke aktualizácie; cez kábel aplikácia ponúkne nainštalovať firmvér po bootloaderi.

Súbory vymazania sa ukladajú spolu s bootloadermi pod ozubeným kolieskom.

Obrazovka má jedno tlačidlo **Aktualizovať bootloader**; výber modelu a verzie ručne sa otvorí z jeho okna (cez Bluetooth hneď). **Vymazať** je sivé, keď sa nedá použiť.

Cez Bluetooth tlačidlo **Aktualizovať bootloader** reštartuje zariadenie do režimu aktualizácie samo (všetky verzie).

Uložené bootloadery sa otvoria z **ozubeného kolieska** v hornej lište obrazovky aktualizácie, s ľubovoľným zariadením (aj ESP32) alebo bez neho.

**Varovanie:** nesprávny, poškodený alebo starší bootloader môže zariadenie natrvalo zničiť. Iná verzia alebo vlastný súbor vyžaduje „Rozumiem riziku“. Aplikácia nevie overiť, že váš vlastný súbor sedí na dosku.

Aplikácia sa tiež opýta, čo nainštalovať po bootloaderi: **váš vlastný súbor OTA .zip** alebo pôvodné vydanie. Pôvodné sa nainštaluje, iba keď ho vyberiete, po varovaní, že iný firmvér (napr. MT_SW_FIRMWARE) príde o niektoré funkcie. Keď zariadenie beží na firmvéri novšom ako oficiálne, ponúka sa iba váš vlastný súbor.

Pred začatím odpojte kábel USB. Keď je pripojený kábel, nový bootloader sa spustí ako jednotka aktualizácie, nie cez Bluetooth, a aplikácia nemôže poslať firmvér.

Aplikácia pošle nový bootloader cez Bluetooth a potom nainštaluje váš súbor alebo pôvodné vydanie, lebo zápis bootloadera ho vymaže. Celá aktualizácia trvá asi 10 minút. Potom riadok **Bootloader** zobrazí najnovšie vydanie.

Pred zápisom aplikácia overí stiahnutie a z bootloadera prečíta názov dosky. Ak balík neprejde overením, nič sa nezapíše. Cez Bluetooth aktualizácia funguje iba na bootloaderi, ktorý používa Legacy DFU. Na akomkoľvek inom sa aktualizácia zastaví, nič sa nezapíše a aplikácia sa pokúsi vrátiť uzol k jeho firmvéru. Ak zostane v režime aktualizácie, pozri [Aktualizácia uviazla](#aktualizácia-uviazla). Ak bootloader uvedie inú dosku alebo žiadnu, nič sa nezapíše a uzol sa reštartuje do svojho firmvéru.

Uzol, ktorý sa po zápise bootloadera necvrátí cez Bluetooth, sa dá dokončiť ktorýmkoľvek spôsobom: nainštalovať firmvér z jeho jednotky aktualizácie cez USB, alebo ho odpojiť, resetovať a použiť **Pokračovať v aktualizácii firmvéru** na karte **Pripojiť**.

### Čo robí bootloader nRF52

Verzia 2.6.0 a novšia Meshtastic nRF52 Bootloader robí toto, kým je jednotka aktualizácie spustená.

- **Záloha.** `CURRENT.UF2` na jednotke je kópia nainštalovaného firmvéru. Skopírujte ho preč na zálohu, alebo späť na jednotku na nový inštalovanie.
- **Displej.** Na zariadení s displejom sa nadpis zobrazí ako BOOTLOADER, ERASE, WRONG FILE alebo NO FIRMWARE a ukazovateľ priebehu ukazuje kopírovanie.
- **Hlásenie chyby.** Po chybe bootloader ju zaznamená raz a aplikácia pri prvom čítaní jednotky počas aktualizácie cez USB zobrazí **Bootloader nahlásil chybu:** s hodnotami `id`, `pc` a `info`.
- **Nesprávny súbor.** Súbor firmvéru, ktorý doska nevie prijať, sa odmietne ako WRONG FILE.
- **Prerušené kopírovanie.** Ak sa kábel vytiahne uprostred kopírovania, uzol nemá firmvér. Znova ho zapojte a firmvér skopírujte ešte raz.
- **Nečinnosť.** Po 6 minútach bez aktivity aktualizácie uzol s firmvérom ho spustí. Uzol bez firmvéru čaká ďalej.
- **Dosky s jedným tlačidlom.** T1000-E a MeshTracker X1 nemajú tlačidlo reset. Podržte tlačidlo asi 3 sekundy, keď sa uzol zapína, aby ste vstúpili do režimu aktualizácie. Vysuňte jednotku z počítača, ak chcete odísť bez kopírovania súboru. USB aktualizácia v aplikácii tlačidlo nepotrebuje.

### Ďalšie spôsoby nahrávania

Na obnovu alebo keď nie je k dispozícii ani OTA, ani aktualizácia v aplikácii cez USB:
- Použite [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Alebo [nástroj Meshtastic CLI](https://meshtastic.org/docs/getting-started/flashing-firmware) na počítači

## Kanály verzií

| Kanál | Popis |
|---------|-------------|
| Stabilný | Odporúčané pre väčšinu používateľov; otestované vydania |
| Alfa | Predbežné vydania; môžu obsahovať chyby |
| Lokálny súbor | Nahrajte súbor firmvéru, ktorý vyberiete sami, namiesto stiahnutého vydania. Tlačidlo znie **Vybrať lokálny súbor** a aplikácia pred nahrávaním požiada o potvrdenie názvu súboru |

## Kontrolný zoznam pred aktualizáciou

Pred aktualizáciou:
- [ ] Batéria nad 50 %, odporúčané. Aplikácia sama odmietne spustiť aktualizáciu, iba keď uzol hlási 10 % alebo menej
- [ ] Stabilné spojenie cez spôsob, akým aktualizujete: Bluetooth, Wi-Fi alebo USB
- [ ] Poznačte si aktuálne nastavenia (pri zmenách hlavnej verzie sa môžu resetovať)
- [ ] Skontrolujte poznámky k vydaniu kvôli nekompatibilným zmenám
- [ ] Aktualizujte samotnú aplikáciu MT_SW pred alebo spolu s aktualizáciami firmvéru, aby sa zachovala kompatibilita

## Po aktualizácii

Po zapísaní firmvéru aplikácia aktualizáciu overí a čaká, kým sa zariadenie znova pripojí:

![Reštartovanie rádia, kým aplikácia čaká na jeho opätovné pripojenie](../../assets/screenshots/firmware_verifying.png)

Keď aktualizácia uspeje:
- Uzol sa reštartuje automaticky
- Spojenie cez Bluetooth sa znovu nadviaže
- Overte, že vaše nastavenia sú v poriadku
- Potvrďte novú verziu na karte rádia hore na obrazovke Aktualizácia firmvéru — zobrazuje sa aj na detailnej stránke uzla a na obrazovke Pripojenia

![Aktualizácia firmvéru úspešná](../../assets/screenshots/firmware_success.png)

## Riešenie problémov

### Aktualizácia uviazla

Keď sa aktualizácia javí ako zamrznutá:
- Počkajte minútu. Po zápise obrazu aplikácia čaká až **60 sekúnd**, kým sa uzol vráti a nahlási svoju novú verziu, takže pauza pri kroku overenia je očakávaná.
- Ak stále uviazla, vypnite a znova zapnite napájanie uzla.
- Skúste aktualizáciu znova.

Hlásenie **Overenie vypršalo. Zariadenie sa v čase nepripojilo znova.** znamená, že obraz bol zapísaný, ale uzol sa nevrátil v tom okne. **Skúsiť znova** čaká na uzol znova bez zápisu čohokoľvek a **Hotovo** opustí obrazovku. Ak sa uzol stále nevráti, vypnite a znova zapnite jeho napájanie, potom znova otvorte obrazovku Aktualizácia firmvéru a pred opätovným spustením aktualizácie skontrolujte verziu na karte rádia.

### Aktualizácia sa nedokončila

Keď sa aktualizácia zastaví, obrazovka zobrazí **Aktualizácia sa nedokončila** s tým, čo robiť ďalej. Keď je jediným vysvetlením technická chyba, povie, že aktualizácia sa zastavila pred dokončením, a **Podrobnosti** zobrazia túto chybu. **Skúsiť znova** skontroluje uzol znova; keď aktualizácia cez Bluetooth nechala uzol čakať v režime aktualizácie, obrazovka ponúkne obnovovaciu aktualizáciu.

![Chyba aktualizácie firmvéru](../../assets/screenshots/firmware_error.png)

### Rádio sa neprepnulo do režimu aktualizácie

Rádio nRF52 s bootloaderom staršom ako 2.6.0 sa často reštartuje rovno späť do svojho firmvéru, keď ho aktualizácia cez Bluetooth požiada počkať v režime aktualizácie. Obrazovka to povie, keď platí všetko toto: rádio prijalo žiadosť o reštart z aktualizácie cez Bluetooth, žiadne vyhľadávanie ho potom nenašlo v režime aktualizácie, jeho bootloader je starší ako 2.6.0 alebo nehlásený a aplikácia má pre túto dosku novší bootloader. Aktualizujte bootloader cez USB a potom skúste aktualizáciu cez Bluetooth znova: na Androide pripojte rádio k aplikácii káblom a ťuknite na **Aktualizovať bootloader** v **Aktualizáciách firmvéru**; z počítača postupujte podľa [Aktualizácia bootloadera nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), sprievodca **Zistiť viac** sa otvorí. Ak je bootloader už aktuálny, zabudnite rádio v nastaveniach Bluetooth telefónu, spárujte ho znova a skúste znova: zastaralé párovanie ho tiež môže odradiť od vstupu do režimu aktualizácie.

### Rádio sa po aktualizácii nespustí

Aktualizácia cez Bluetooth, ktorá sa zastaví v polovici, môže nechať uzol čakať v režime bootloadera. Keď je aplikácia odpojená, záložka **Pripojiť** potom zobrazí kartu **Dokončiť aktualizáciu** s názvom uzla. Ťuknite na **Pokračovať v aktualizácii firmvéru** a nechajte uzol v blízkosti, aby ho aplikácia mohla znova nahrať, alebo kartu zavrite, ak sa aktualizácia nedá dokončiť z telefónu.

Ak vám aplikácia povedala, že aktualizáciu cez Bluetooth nebolo možné dokončiť, postupujte podľa jej pokynu: pripojte uzol cez USB a uložte firmvér na jeho jednotku aktualizácie. Nástroj sériového DFU, napríklad `adafruit-nrfutil`, funguje aj z počítača. Stock bootloader nRF nedokáže spoľahlivo dokončiť prerušenú aktualizáciu cez vzduch.

Na Meshtastic nRF52 Bootloader 2.6.0 a novšom sa zlyhaná aktualizácia cez Bluetooth dá spustiť odznova a miesto, kde uzol čaká, závisí od jeho napájania:

- Na batérii čaká na aktualizáciu cez Bluetooth, takže **Pokračovať v aktualizácii firmvéru** ho dosiahne.
- Pripojený k počítaču ukáže NO FIRMWARE a spustí sa ako jednotka aktualizácie, nie cez Bluetooth. Skopírujte `.uf2` firmvér vašej dosky na jednotku, alebo použite [Web Flasher](https://flasher.meshtastic.org). Na pokračovanie cez Bluetooth ho odpojte. Aktualizácia cez USB v aplikácii sa tu nedá spustiť.

Inak, ak uzol nenabootuje:
1. Skúste pripojiť cez USB k počítaču
2. Použite webový flasher v režime obnovy/DFU
3. Nahrajte známu funkčnú verziu firmvéru
4. Pozrite si Discord pôvodného projektu kvôli postupom obnovy pre konkrétne zariadenie

### Upozornenia o kompatibilite

Pri pripojení aplikácia porovná firmvér uzla s dvoma prahmi a na každý reaguje inak:

| Verzia firmvéru | Čo vidíte | Čo sa stane |
|---|---|---|
| Nižšia ako **2.3.15** | **Vyžaduje sa aktualizácia firmvéru.** | Aplikácia sa od uzla odpojí. S takto starým firmvérom nepracuje. |
| **2.3.15** až po, ale bez **2.5.14** | **Vyžaduje sa aktualizácia firmvéru** | Uzol zostane pripojený, ale dialóg zablokuje zvyšok aplikácie, kým sa firmvér neaktualizuje. Uvádza nainštalovanú, minimálnu a najnovšiu stabilnú verziu. **Aktualizovať firmvér** otvorí obrazovku Aktualizácia firmvéru; **Odpojiť** uzol odpojí. |
| **2.5.14** alebo novšia | Nič | — |

Reťazec verzie, ktorý aplikácia nevie spracovať, sa ignoruje a nepovažuje sa za príliš starý, takže dočasné čítanie nikdy neodpojí fungujúci uzol.

## Súvisiace témy

- [Pripojenia](connections) — opätovné pripojenie po aktualizácii firmvéru
- [Návod na nahrávanie firmvéru](https://meshtastic.org/docs/getting-started/flashing-firmware) — úplný postup nahrávania firmvéru na meshtastic.org
- [Podporované zariadenia](https://meshtastic.org/docs/hardware/devices) — overenie kompatibility firmvéru podľa zariadenia
- [FAQ](https://meshtastic.org/docs/faq/) — časté otázky na meshtastic.org
