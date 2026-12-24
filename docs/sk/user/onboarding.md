---
title: Prvé kroky
parent: Používateľská príručka
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Prvé kroky

Táto stránka popisuje prvé spustenie aplikácie MT_SW pre Android, na čo slúži každé oprávnenie a ako sa k nim neskôr vrátiť.

## Prvé spustenie

Pri prvom otvorení aplikácie vás sprievodca úvodom prevedie nastavením základných oprávnení a možností. Každý krok dokončite v poradí, alebo ho preskočte — nič tu nie je ponúkané iba raz. Každé oprávnenie môžete neskôr prezrieť a udeliť v sekcii **Oprávnenia** v **Nastaveniach** aplikácie.

### Uvítacia obrazovka

Uvítacia obrazovka predstavuje MT_SW tromi riadkami funkcií:

| | |
|---|---|
| **Zostaňte spojení kdekoľvek** | Komunikujte mimo siete s priateľmi a komunitou bez mobilného signálu. |
| **Vytvárajte vlastné siete** | Jednoducho nastavte súkromné mesh siete pre bezpečnú a spoľahlivú komunikáciu v odľahlých oblastiach. |
| **Sledujte a zdieľajte polohy** | Zdieľajte svoju polohu v reálnom čase a udržujte skupinu koordinovanú pomocou integrovaných funkcií GPS. |

Klepnutím na **Začať** pokračujte nastavením.

![Uvítacia obrazovka](../../assets/screenshots/onboarding_welcome.png)

## Oprávnenia

Aplikácia si počas nastavenia vyžiada niekoľko oprávnení. Každé slúži konkrétnemu účelu a niektoré sú nevyhnutné pre základné funkcie.

### Oprávnenie Bluetooth

Bluetooth je hlavný spôsob pripojenia medzi telefónom a mesh uzlom. Obrazovka **Bluetooth** ukazuje, čo vám oprávnenie prináša:
- **Vyhľadávanie** — nájdenie a rozpoznanie zariadení MT_SW vo vašom okolí.
- **Konfigurácia** — bezdrôtová správa nastavení a kanálov vášho zariadenia.

Na Androide 12 a novšom sa systém pýta raz na **Zariadenia v okolí** a jedno udelenie pokrýva vyhľadávanie aj pripájanie. Bez neho budete musieť použiť pripojenie cez USB alebo TCP. Na hardvéri bez Bluetooth LE nastavenie túto obrazovku preskočí.

### Oprávnenie polohy

> ℹ️ **Poznámka:** Poloha nie je pre Bluetooth na Androide 12 a novšom potrebná. **Android 11 a staršie** zobrazia jeden krok polohy na obrazovke Bluetooth namiesto dvoch — tieto verzie považujú vyhľadávanie Bluetooth za funkciu polohy, preto aplikácia žiada o Polohu namiesto „Zariadenia v okolí“. Dvojité žiadanie by vás priblížilo k bodu, keď Android prestane dialóg ponúkať úplne (druhé odmietnutie na Androide 11; začiarkavacie políčko „Už sa nepýtať“ na Androide 10 a starších). Na **Androide 12 a novšom** sú tieto dva oprávnenia oddelené: „Zariadenia v okolí“ je deklarované ako `neverForLocation` a odmietnutie Polohy vás nezastaví v hľadaní alebo pripájaní uzla.

MT_SW použije vašu polohu aj na:
- Zobrazenie vašej polohy na mape mesh siete
- Výpočet vzdialeností k ostatným uzlom
- Zdieľanie vašich súradníc GPS s ostatnými členmi mesh siete (ak je zapnuté)

Na Androide 12 a novšom vyberte **Presná**, aby ste svoju polohu zdieľali s mesh sieťou: približné udelenie vás na mape síce ukáže, ale zdieľanie polohy vyžaduje presnú polohu.

Udeľte **„Počas používania aplikácie“**. Aplikácia nežiada o polohu na pozadí — `ACCESS_BACKGROUND_LOCATION` nie je v jej manifeste — takže Android neponúkne možnosť „Vždy“ a aktualizácie polohy prebiehajú, kým je aplikácia v popredí alebo beží jej služba v popredí.

Odmietnutie nechá zvyšok aplikácie funkčný: na Androide 12 a novšom Bluetooth nie je ovplyvnené a vypnuté sú iba zobrazenie polohy na mape a zdieľanie polohy. Na Androide 11 a staršom sa zastaví aj vyhľadávanie Bluetooth, pretože práve za týmto oprávnením ho Android skrýva — a aby vyhľadávanie niečo vrátilo, musia byť zapnuté aj systémové **Služby určovania polohy**.

### Oprávnenie oznámení

Oznámenia vás upozornia na:
- Prichádzajúce správy z kanálov a priame správy
- Nové uzly, ktoré sa pripoja k mesh sieti
- Nízku batériu na vzdialenom uzle

Nastavenia oznámení môžete neskôr doladiť v systémových nastaveniach Androidu — aplikácia vytvára samostatný kanál oznámení pre každú kategóriu (plus niekoľko interných, napríklad pre službu na pozadí), takže ich môžete zapínať alebo stíšiť jednotlivo.

### Oprávnenie kritických upozornení

Kritické upozornenia sú oznámenia s vysokou prioritou, ktoré prerušia režim Nerušiť — pre núdzové mesh upozornenia a naliehavé správy.

Tento krok nie je výzva na oprávnenie počas behu. Nie je tu dialóg na udelenie alebo odmietnutie: tlačidlo otvorí stránku systémových nastavení Androidu pre kanál **Upozornenia** aplikácie, kde režim prerušenia zapnete sami. Klepnutím na **Nastaviť kritické upozornenia** otvoríte túto stránku, alebo na **Preskočiť** pokračujete ďalej — rovnakú stránku nájdete neskôr v oznámeniach Androidu pre MT_SW. Tento krok sa zobrazí, iba ak ste na predchádzajúcej obrazovke udelili oznámenia; ak ich preskočíte alebo odmietnete, nastavenie sa tu skončí.

### Kontrola oprávnení neskôr

Sekcia **Oprávnenia** v **Nastaveniach** zhŕňa stav každého oprávnenia za behu. Na Androide 12 a novšom uvádza päť: **Oprávnenie Zariadenia v okolí** (Bluetooth), **Oprávnenie polohy**, **Oznámenia aplikácie**, **Oprávnenie fotoaparátu** (skenovanie QR kódov kanálov, kontaktov a kódov pripojenia) a **Oprávnenie lokálnej siete** (hľadanie a dosahovanie uzlov vo vašej sieti Wi-Fi). Na hardvéri bez Bluetooth LE sa riadok **Oprávnenie Zariadenia v okolí** vynechá. Na Androide 11 a staršom jeden riadok **Oprávnenie polohy** pokrýva Bluetooth aj polohu, takže ich je štyri. Posledné dve sa počas nastavenia nikdy nepýtajú, iba vtedy, keď ich funkcia prvýkrát potrebuje.

Sekcia zobrazí *Všetko povolené*, keď je udelené každé oprávnenie, *Nevyžaduje vašu pozornosť*, keď niektoré ešte neboli vyžiadané, a pri odmietnutom oprávnení uvedie počet — vtedy sa sama rozbalí. Riadok môžete kedykoľvek rozbaliť alebo zbaliť klepnutím:

| Stav | Čo robí klepnutie na riadok |
|---|---|
| **Povolené** | Otvorí systémovú stránku, kde ho môžete skontrolovať alebo odobrať |
| **Ešte nevyžiadané** | Vyžiada ho |
| **Odmietnuté — vyberte na povolenie** | Vysvetlí, na čo oprávnenie slúži, a potom sa opýta znova, ak súhlasíte |
| **Zablokované — vyberte na otvorenie systémových nastavení** | Android už neukáže svoj dialóg, preto sa otvorí stránka, kde ho môžete znova zapnúť |
| **Na tejto verzii Androidu nie je potrebné** | Nič — oprávnenie vo vašom zariadení neexistuje |
| **Iba približne** | Zobrazí sa na riadku polohy, keď je zdieľanie polohy zapnuté a Android udelí iba približnú polohu. Zdieľanie vyžaduje presnú polohu |

Najviac to platí pre oznámenia. Ak ich počas nastavenia odmietnete, tento riadok je cesta späť: Android prestane dialóg ukazovať, keď ho dôrazne odmietnete (druhé odmietnutie), a v tom prípade sa tento riadok prepne na **Zablokované** a pošle vás do systémových nastavení. Výzva na oznámenia existuje iba na Androide 13 a novšom — na starších verziách sú oznámenia predvolene zapnuté a spravujú sa v nastaveniach samotného Androidu.

## Po nastavení

Po udelení oprávnení aplikácia otvorí hlavné rozhranie. Vaším prvým krokom by malo byť pripojenie k mesh uzlu — podrobné pokyny nájdete v časti [Pripojenia](connections). Uzol, ktorý ešte nemá región LoRa, pri prvom pripojení otvorí sprievodcu nastavením — pozrite [Po prvom pripojení](connections#po-prvom-pripojení).

> 💡 **Tip:** Ak ste počas nastavenia preskočili nejaké oprávnenia, otvorte v aplikácii sekciu **Oprávnenia** v **Nastaveniach**. Každé oprávnenie za behu je tam uvedené s aktuálnym stavom a cestou späť — vrátane oznámení, o ktoré sa systém sám druhýkrát nepýta.

Funkcie sa pýtajú aj priamo v súvislosti. Na karte **Pripojiť** karta nad zoznamom zariadení vysvetlí, na čo slúži oprávnenie Bluetooth, a ponúkne **Udeliť oprávnenie**; keď Android prestane výzvy zobrazovať, toto tlačidlo sa zmení na **Otvoriť nastavenia**.

## Na Google TV

> Verziu pre televízor zatiaľ nevydávame.

Aplikácia sa nainštaluje na Google TV a ovláda sa iba diaľkovým ovládačom. Nastavenie sa skončí po kroku Bluetooth. Zameranie sa zobrazuje ako krúžok a zoznamy uzlov a kontaktov sa otvoria na prvom riadku; **Späť** z obsahu obrazovky presunie na aktívnu záložku a druhé **Späť** vás vráti domov. Na mape **Výber** spustí posúvanie smerovými tlačidlami, ďalší **Výber** priblíži, podržanie ho oddiali a **Späť** opustí mapu. V **Kanáloch** má každý kanál vedľa seba **Posunúť nahor**, **Posunúť nadol** a **Odstrániť**.

Prvýkrát v mesh sieťach? [Príručka pre začiatočníkov](https://meshtastic.org/docs/getting-started) na meshtastic.org popisuje výber hardvéru, prvotné nastavenie uzla a vaše prvé nastavenie mesh siete.

## Súvisiace témy

- [Pripojenia](connections) — spárujte svoj prvý uzol
- [Správy a kanály](messages-and-channels) — pošlite svoju prvú správu
- [Uzly](nodes) — pozrite, kto ďalší je vo vašej mesh sieti
- [Mapa a body trasy](map-and-waypoints) — zobrazte polohy uzlov
- [Nastavenia — Rádio a používateľ](settings-radio-user) — nastavte svoj uzol a profil používateľa
