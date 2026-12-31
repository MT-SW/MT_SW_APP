---
title: Integrácia TAK
parent: Používateľská príručka
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integrácia TAK

MT_SW sa integruje s ekosystémom Team Awareness Kit (TAK) a umožňuje spoluprácu medzi mesh uzlami a aplikáciami TAK, ako sú ATAK a WinTAK.

## Prehľad

Modul TAK umožňuje mesh uzlom:
- Zdieľať údaje o polohe vo formáte CoT (Cursor on Target) kompatibilnom s TAK
- Zobrazovať sa ako členovia tímu na mapách TAK
- Prijímať správy TAK PLI (Position Location Information)

## Nastavenie

### Predpoklady

- Nainštalovaný ATAK (Android Team Awareness Kit), iTAK alebo WinTAK
- Vaša **Úloha zariadenia** uzla (konfigurácia zariadenia) nastavená na **TAK** alebo **TAK Tracker** — práve to spôsobí, že sa
  modul TAK vôbec zobrazí v konfigurácii modulov
- Firmvér 2.8.0 alebo novší na uzle. Staršie firmvéry prijmu zápis konfigurácie TAK, ale nikdy ju neuložia,
  preto aplikácia pod touto verziou skryje položku modulu TAK, aj keď je úloha nastavená správne. Pozrite
  [Aktualizácie firmvéru](firmware)

> ⚠️ **Upozornenie:** Starý **plugin ATAK** už nie je súčasťou tohto postupu a nemôže fungovať. Prepájal sa cez medziprocesové rozhranie AIDL,
> ktoré bolo odstránené v aplikácii 2.8.0; mesh služba beží iba vo vnútri procesu. Neinštalujte ho. Spoluprácu zabezpečuje
> vlastný lokálny server TAK aplikácie spolu s Mesh to CoT Converter, obidve popísané v nasledujúcich častiach, so štandardným
> ATAK na tom istom telefóne alebo WinTAK na tom istom počítači.

### Konfigurácia

Prejdite na **Nastavenia → Konfigurácia modulov → TAK (ATAK)**. Nastavenia modulu sú vaša identita TAK — tu nie je samostatný prepínač zapnutia,
pretože zapína TAK nastavenie **Úloha zariadenia** v konfigurácii zariadenia.
Váš uzol túto identitu vysiela a zobrazuje sa na mapách TAK.

| Nastavenie | Popis | Predvolené |
|---------|---------|-----------|
| Úloha | Vaša prevádzková úloha v tíme: Člen tímu, Vedúci tímu, Veliteľstvo, Ostreľovač, Zdravotník, Predsunutý pozorovateľ, RTO alebo K9 | Predvolené (Člen tímu) |
| Tím | Farba vášho tímu na mape TAK, jedna zo 14 štandardných farieb tímov TAK, napríklad Modrá, Červená, Azúrová alebo Zelená | Predvolené (Azúrová) |

Volacie znamenie TAK nie je samostatné nastavenie. Firmvér používa dlhý názov vášho uzla.

Farby tímov sú štandardné farby TAK, preto sa s tímom TAK dohodnite na jednotnom priradení tímov.

### Lokálny server TAK

Aplikácia môže spustiť aj **lokálny server TAK**, aby sa ATAK na **tom istom telefóne**, WinTAK na tom istom počítači s desktopovou aplikáciou alebo ATAK/iTAK na tom istom iPhone alebo iPade mohli pripojiť priamo bez vzdialeného servera TAK. Server sa viaže iba na localhost (`127.0.0.1:8089`) a používa TLS so vzájomným overovaním certifikátov (mTLS), takže nie je dostupný z iných zariadení v sieti.

Otvorte **Nastavenia → Rozšírené → Server TAK**. Sú to nastavenia aplikácie uložené v tomto telefóne, preto sú vedľa **Aktualizácie firmvéru** a **Panel ladenia**, a nie pod konfiguráciou modulu TAK — a preto nepotrebujú ani úlohu TAK, ani firmvér 2.8.0. Na Androide 17 a novšom sa pri zapnutí servera vyžiada oprávnenie lokálnej siete, ktoré potrebuje na otvorenie svojho soketu, a ak ste ho raz odmietli, najprv vysvetlí prečo. Ak sa Android už nebude pýtať, aplikácia server znova vypne a ponúkne otvorenie nastavení aplikácie:

![Nastavenia lokálneho servera TAK s prepínačom zapnutia a možnosťou exportu](../../assets/screenshots/tak_server_enabled.png)

- **Zapnúť lokálny server TAK** — spustí server mTLS dostupný iba cez slučku na porte **8089** pre pripojenia ATAK z toho istého zariadenia. **Mesh to CoT Converter**, **Kanál TAK Mesh**, **Export** a **Obnoviť certifikáty** sa zobrazia iba vtedy, keď je zapnutý.
- **Stav** — pod prepínačom: *Vypnutý*, *Spúšťa sa server TAK*, *Počúva na 127.0.0.1:8089 — čaká na ATAK*, počet lokálnych klientských pripojení, *Server TAK nebeží*, alebo *Server TAK sa nepodarilo spustiť. Vypnite ho a znova zapnite, ak chcete skúsiť znova.* Ak je klient odmietnutý, lebo jeho certifikát nepatrí tejto inštalácii, pod stavom sa zobrazí upozornenie; dátový balík znova exportujte a naimportujte ho do ATAK.
- **Mesh to CoT Converter** — predvolene vypnutý. Keď server beží, vytvorí CoT kontakt pre každý uzol vo vašej databáze uzlov,
  takže bežné mesh uzly sa zobrazia na mape ATAK ako kontakty. **Týmto nahradilo viditeľnosť uzlov zo starého pluginu** —
  bez neho sa zobrazia iba uzly s úlohou TAK.
  Keď pripojený uzol beží na firmvéri staršom ako 2.8.0
  a prepínač je zapnutý, pod ním sa zobrazí upozornenie,
  že do ATAK sa prenášajú iba poloha a chatové správy.
- **Kanál TAK Mesh** — vyberá, na ktorom mesh kanáli sa odchádzajúca komunikácia TAK odosiela (predvolene: primárny kanál, index 0). Prichádzajúca komunikácia TAK sa prijíma z ľubovoľného kanála. Zodpovedá rovnakému nastaveniu na iOS a v pôvodnom plugine ATAK.
- **Exportovať dátový balík TAK** — vytvorí dátový balík `.zip`, ktorý ATAK môže naimportovať na pripojenie k tomuto serveru. Ikona zdieľania na hornej lište urobí to isté. Certifikáty v balíku sú jedinečné pre túto inštaláciu.
- **Obnoviť certifikáty** — po potvrdení vydá novú identitu servera a klienta. Každý balík exportovaný predtým prestane fungovať, preto ho exportujte znova a znova naimportujte do ATAK.
## Úlohy TAK

Uzly nastavené s úlohami súvisiacimi s TAK sa správajú inak ako štandardní klienti:

| Úloha | Popis |
|------|-------------|
| **TAK** | Pre uzol spárovaný so zariadením ATAK. Vypne mnohé bežné vysielania v prospech toku paketov CoT. |
| **TAK Tracker** | Automaticky vysiela TAK PLI v intervale nastavenom v konfigurácii polohy a vypne mnohé bežné vysielania. Hodí sa na bezobslužné majáky polohy, napríklad na vozidlá a zariadenia. |

> 💡 **Tip:** Použite **TAK Tracker** pre zariadenia, ktoré potrebujú iba hlásiť polohu (napr. uzol namontovaný vo vozidle). Použite **TAK** pre zariadenia, kde používatelia aktívne pracujú v operáciách TAK.

### Formát CoT (Cursor on Target)

Správy TAK používajú formát XML Cursor on Target — vojenský štandard na zdieľanie údajov o situačnom povedomí. Keď MT_SW prepája s systémami TAK, svoje interné správy protobuf prevádza do formátu CoT, takže ručný prevod formátu nie je potrebný.

## Formát prenosu (V1 / V2)

MT_SW podporuje dva formáty prenosu TAK, ktoré sa vyberajú automaticky podľa firmvéru pripojeného uzla — ručné nastavenie nie je potrebné:

| Formát | Kompatibilita | Funkcie |
|--------|--------------|----------|
| V1 (zastaraný) | Firmvér 2.7.x a staršie | Čisté kódovanie protobuf na porte 72. Podporuje iba zdieľanie polohy (PLI) a chat (GeoChat) — tvary, značky, trasy a ďalšie typované udalosti CoT sa zahadzujú |
| V2 (aktuálny) | Firmvér 2.8.0+ | Kompaktné kódovanie komprimované zstd na porte 78. Pridáva typy CoT pre tvary, značky, trasy, lietadlá, casevac, núdzové situácie a úlohy nad všetko, čo podporuje V1 |

Uzol aj naďalej preposiela staré pakety V1 zo starších uzlov, aj keď sám beží na V2, takže mesh siete so zmiešaným firmvérom fungujú ďalej.

## Použitie s ATAK

Po nastavení:
- mesh uzly sa zobrazia ako značky na mape ATAK s označením volacieho znamenia
- Chatové správy môžu prepájať mesh a siete TAK
- Aktualizácie polohy prúdia obojsmerne medzi MT_SW a TAK
- Uzly TAK Tracker vysielajú PLI automaticky — ich polohy sa zobrazia na mapách ATAK bez akéhokoľvek nastavenia na strane ATAK
- V Androide sa trasy prijaté z mesh siete ukladajú aj ako dátový balík (`.zip`) do **Stiahnuté súbory**; na pridanie trasy ho naimportujte do ATAK. Trasa, ktorú odosielateľ musel skrátiť, sa uloží s „(incomplete)“ v názve a trasa s bodom mimo platných súradníc alebo s viac ako 64 bodmi sa neuloží. Aktualizácia tej istej trasy prepíše jej súbor namiesto pridania kópie. Po preinštalovaní aplikácie prvá aktualizácia trasy uloží jednu kópiu s novým názvom a ďalšie aktualizácie ju prepisujú. Na Androide 9 a staršom sa súbor namiesto toho uloží do vlastného priečinka aplikácie v `Android/data`. Desktopová aplikácia súbory trás neukladá.

> ℹ️ **Poznámka:** Integrácia TAK vyžaduje špecifické úlohy uzlov. Štandardné klientske uzly automaticky nezapájajú do operácií TAK — hoci pri zapnutom **Mesh to CoT Converter** sa stále zobrazujú na mape ATAK ako kontakty.

## Riešenie problémov

| Problém | Príčina | Riešenie |
|---------|---------|----------|
| Uzol sa nezobrazuje na mape ATAK | Nesprávne nastavenie **Úloha zariadenia**, alebo vypnutý Mesh to CoT Converter | Nastavte **Úloha zariadenia** uzla na TAK alebo TAK Tracker. Aby sa bežné uzly (bez úlohy TAK) zobrazili, zapnite aj **Mesh to CoT Converter** v **Nastavenia → Rozšírené → Server TAK** |
| Aktualizácie polohy sú zastaralé | Stratený signál GPS alebo príliš dlhý interval | Skontrolujte stav GPS; skráťte interval vysielania polohy v konfigurácii polohy |
| ATAK zobrazuje „odpojené“ | Lokálny server TAK je vypnutý alebo ATAK sa pripája inam | Skontrolujte, či je zapnutý **Zapnúť lokálny server TAK** a či sa ATAK pripája na `127.0.0.1:8089` — ak si nie ste istí, znova naimportujte exportovaný dátový balík |
| Tvary, značky alebo trasy sa neprenášajú | Odosielajúci uzol beží na zastaranom V1 (firmvér 2.7.x alebo starší) | Aktualizujte firmvér odosielajúceho uzla na 2.8.0+ pre formát prenosu V2 |
| Údaje CoT neprúdia | Nesúlad kanálov | Všetky uzly TAK musia byť na tom istom kanáli s rovnakým šifrovaním |

## Bezpečnostné aspekty

> 🔒 **Súkromie:** Údaje TAK zdieľajú vašu polohu a volacie znamenie.
> Modul TAK rešpektuje rovnaké šifrovanie kanála ako ostatné mesh správy —
> v citlivom prostredí použite kanál s neštandardným kľúčom.

## Súvisiace témy

- [Nastavenia — Moduly a správca](settings-module-admin) — konfigurácia modulu TAK
- [Uzly](nodes) — úlohy TAK a TAK Tracker v zozname uzlov
- [Mapa a body trasy](map-and-waypoints) — polohy uzlov na mape
