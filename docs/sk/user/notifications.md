---
title: Upozornenia
parent: Používateľská príručka
nav_order: 18
last_updated: 2026-12-22
description: Na čo slúži každé upozornenie MT_SW, ako vypnúť jeden druh bez ostatných a čo môžete urobiť z upozornenia na správu alebo z hodiniek.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Upozornenia

MT_SW zobrazí upozornenie, keď si niečo v sieti vyžaduje vašu pozornosť, a aplikácia nie je na očiach: správu, nový uzol, nízku batériu alebo oznámenie z vášho uzla. Každý druh je samostatná kategória upozornení systému Android, takže môžete jeden vypnúť a ostatné nechať zapnuté.

## Kategórie upozornení

Kategórie zobrazíte klepnutím na **Upozornenia aplikácie** v sekcii **Informácie** v **Nastaveniach**. Otvorí sa nastavenie upozornení systému Android pre MT_SW, kde sú kategórie rozdelené do troch skupín.

Na iPhone/iPad sa tento riadok volá **Upozornenia (v nastaveniach iPhone)** a otvorí stránku aplikácie v nastaveniach iPhonu. Sú tam systémové nastavenia upozornení (zvuk, bannery, odznak, uzamknutá obrazovka) a prepínače, ktoré udalosti zobrazia upozornenie: priama správa, nové uzly, nízka batéria, reakcie, body trasy a zvuk, keď je aplikácia otvorená. Zmena v nastaveniach iPhonu sa prejaví okamžite a zmeny, ktoré vykoná sama aplikácia (napríklad automatické vypnutie upozornení na nové uzly pri podujatí), sa zobrazia tam.

| Skupina | Kategória | Zobrazí sa pri | Klepnutie otvorí |
|---|---|---|---|
| Správy | Upozornenia na priame správy | Správa poslaná priamo vám | Konverzáciu |
| Správy | Upozornenia na všeobecné správy | Správa v jednom z vašich kanálov | Kanál |
| Správy | Upozornenia na reakcie | Emoji reakcia na správu v jednej z vašich konverzácií | Konverzáciu |
| Správy | Upozornenia na body trasy | Bod trasy zdieľaný v sieti alebo prechod geoohraničením | Bod trasy na mape |
| Správy | Upozornenia na výstrahy | Kritická výstraha z uzla | Konverzáciu |
| Sieť | Upozornenia na nové uzly | Uzol, ktorý je prvýkrát zachytený | Podrobnosti o uzle, alebo zoznam uzlov, ak je nových viac |
| Sieť | Strážca uzla | Uzol je ticho dlhšie, ako je nastavené pre neho v strážcovi | Podrobnosti o uzle |
| Sieť | Upozornenia na pozvánky do siete | Pozvánka na pripojenie k blízkej sieti | Miestne objavovanie siete |
| Sieť | Upozornenia na nízku batériu (obľúbené uzly) | Batéria obľúbeného uzla je takmer vybitá | Podrobnosti o uzle |
| Zariadenie | Servisné upozornenia | Spojenie s vaším uzlom, keď aplikácia beží na pozadí | Aplikáciu |
| Zariadenie | Upozornenia na nízku batériu | Batéria vášho uzla je takmer vybitá | Podrobnosti o uzle |
| Zariadenie | Upozornenia rádia | Oznámenia z vášho uzla, napríklad žiadosti o overenie kľúčov a bezpečnostné varovania | Aplikáciu |
| Zariadenie | Upozornenia na aktualizáciu a spojenie | Aktualizácia firmvéru pre váš uzol, alebo problém pri opätovnom pripojení | Aktualizáciu firmvéru, alebo Pripojenia |

Predvolene sa priame správy, výstrahy a oznámenia z vášho uzla zobrazia na obrazovke, pozvánky do siete a servisné upozornenie prichádzajú bez zvuku a ostatné vydávajú zvuk. Systém Android si zapamätá, čo zmeníte pri kategórii, a aplikácia to nemôže vrátiť späť.

Upozornenia na výstrahy prehrávajú alarmový zvuk. Ak ich chcete prepustiť aj cez režim Nerušiť, otvorte kategóriu a povoľte jej obchádzať režim Nerušiť. Tento krok ponúka [Začíname](onboarding#oprávnenie-kritických-upozornení) pri prvom nastavení.

Nové uzly zdieľajú jedno upozornenie, ktoré ich počíta a vypíše najnovších päť. Upozorní najviac raz za 15 minút a medzitým sa aktualizuje bez zvuku.

Servisné upozornenie zostáva v paneli oznámení, kým je MT_SW pripojený na pozadí. Zobrazuje stav pripojenia a tiež priebeh počas aktualizácie firmvéru alebo hľadania predvolieb. Na Androide 16 a novšom z neho môžete urobiť [prispôsobivé upozornenie](connections#adaptívne-upozornenia), ktoré zobrazí vašu sieť alebo jeden uzol v stavovom riadku.

Na televízore sa aplikácia po opustení odpojí od vášho uzla, keď sa dokončí aktualizácia firmvéru alebo hľadanie predvolieb, a pri opätovnom otvorení sa znovu pripojí.

> ℹ️ **Poznámka:** Aplikácia pre počítač nemá kategórie upozornení. Upozornenia zapína a vypína vo vlastnom nastavení, ktoré je opísané v [Predvoľby upozornení](desktop#nastavenia-upozornení).

## Kedy vás správa upozorní

Jedno upozornenie zbiera posledné správy každej konverzácie. To, či nová správa pridá do upozornenia, závisí od toho, kde sa nachádzate:

- **Čítate tú konverzáciu:** nič sa nezobrazí, pretože správa je už na obrazovke.
- **V aplikácii, na inej obrazovke:** upozornenie sa aktualizuje bez zvuku.
- **Kdekoľvek inde:** upozornenie sa aktualizuje a upozorní vás podľa nastavenia svojej kategórie.

Stlmenie konverzácie alebo kanála zastaví jej upozornenia, okrem správy, ktorá vás spomína. Stlmenie uzla zastaví jeho upozornenia aj vtedy, keď vás spomenie. Ako stlmiť, je opísané v [Správy a kanály](messages-and-channels). Kritická výstraha vás upozorní aj vtedy, keď čítate jej konverzáciu, a vypnúť ju môže iba stlmenie. Kanál stlmený na rádiu je stlmený aj v telefóne, okrem kritickej výstrahy alebo správy, ktorá vás spomína.

## Práca z upozornenia

Upozornenie na správu má tri akcie:

- **Odpovedať** odošle správu do tej konverzácie bez otvorenia aplikácie. Upozornenie sa potom aktualizuje a zobrazí vašu odpoveď.
- **Označiť ako prečítané** zruší počet neprečítaných v konverzácii a upozornenie zatvorí.
- **👍** dá najnovšej správe palec nahor.

Na Androide 11 a novšom sa upozornenie na správu môže otvoriť ako plávajúca **bublina**, ktorá je opísaná v [Bubliny konverzácií](messages-and-channels#bubliny-konverzácií).

## Na hodinkách

Hodinky s Wear OS spárované s telefónom zobrazujú každé upozornenie MT_SW okrem servisného upozornenia, ktoré zostáva v telefóne, lebo nikdy nezmizne. Upozornenie na správu si na hodinkách zachová svoje akcie a **Odpovedať** tam môže ponúknuť navrhnuté odpovede. Nastavenia upozornení samotných hodiniek rozhodujú, či sa MT_SW na nich vôbec zobrazí.

## Skúšobné upozornenia

V Nastaveniach (na počítači aj v telefóne) sú tri skúšobné tlačidlá: „Skúšobný alarm (SOS)“, „Skúšobné oznámenie z rádia“ a „Skúšobné upozornenie na nový uzol“. Okamžite ukážu, ako tieto upozornenia vyzerajú a či vôbec prichádzajú, bez čakania na skutočnú udalosť. Druh, ktorý je v nastaveniach vypnutý, sa nezobrazí ani ako skúška. Skúšku strážcu uzla nájdete v podrobnostiach o uzle.

## Súvisiace témy

- [Správy a kanály](messages-and-channels) – stlmenie konverzácií a uzlov, bubliny a stavy správ
- [Začíname](onboarding) – kroky nastavenia pre upozornenia a kritické výstrahy
- [Aktualizácie firmvéru](firmware) – obrazovka, ktorú otvorí upozornenie na aktualizáciu
- [Miestne objavovanie siete](discovery) – čo ponúka pozvánka do siete
