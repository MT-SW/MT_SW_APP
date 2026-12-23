---
title: Funkcie aplikácie
parent: Používateľská príručka
nav_order: 19
last_updated: 2026-10-21
description: Sprístupnenie funkcií siete systémovým a vstavaným AI asistentom, ako je Gemini, aby mohli spúšťať pracovné postupy siete bez otvorenia aplikácie.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funkcie aplikácie

Funkcie aplikácie sprístupňujú možnosti MT_SW systému Android a vstavaným AI asistentom (napríklad Gemini) cez rozhranie Android App Functions API. Keď sú zapnuté, asistent môže za vás zistiť a spustiť pracovné postupy siete – napríklad odoslať správu alebo skontrolovať stav siete – bez toho, aby ste aplikáciu otvárali. Funkcie aplikácie sú dostupné **iba vo verziách pre Android s Google**.

> ℹ️ **Poznámka:** Toto je iné ako asistent **Chirpy** vo vnútri aplikácie. Funkcie aplikácie umožňujú *systémovému* AI asistentovi pracovať so sieťou; Chirpy je konverzačný asistent priamo v aplikácii MT_SW.

## Zapnutie funkcií aplikácie

Funkcie aplikácie ovládate v **Nastavenia → Systémová AI**. Obrazovka obsahuje:

- **hlavný prepínač** s názvom **„Povoliť prístup AI“** s podnadpisom *„Povoliť systémovým AI asistentom (napr. Gemini) zisťovať a používať funkcie siete“*. Keď je vypnutý, systému sa nesprístupní žiadna funkcia;
- **samostatný prepínač pre každú funkciu**, aby ste mohli sprístupniť len tie možnosti, ktoré chcete.

> ⚠️ **Dôležité:** Funkcie aplikácie sú po inštalácii zapnuté. Vo verzii pre Google sú hlavný prepínač aj každá jednotlivá funkcia vrátane **Odoslať správu** zapnuté od začiatku – asistent teda môže čítať údaje o sieti a odosielať správy do vašej siete, kým nevypnete **Povoliť prístup AI**.

Funkcie sú rozdelené do sekcie **Funkcie zápisu** (funkcie, ktoré niečo menia alebo odosielajú údaje do vašej siete) a sekcie **Funkcie čítania** (funkcie, ktoré iba vracajú informácie).

![Obrazovka Funkcie aplikácie s hlavným a jednotlivými prepínačmi](../../assets/screenshots/app-functions_settings.png)

Na snímke sú vypnuté prepínače **Odoslať správu** a **Získať posledné správy**, aby ukazovala ovládanie jednotlivých funkcií; čerstvá inštalácia zobrazuje všetky prepínače zapnuté.

### Funkcie zápisu

| Funkcia | Čo robí |
|----------|--------------|
| **Odoslať správu** | Odošle textovú správu kontaktu (priama správa) alebo do kanála. Odmietne text dlhší ako 228 bajtov a odošle najviac päť správ za minútu, preto nechajte správy, ktoré píše asistent, krátke. |

### Funkcie čítania

| Funkcia | Čo vracia |
|----------|-----------------|
| **Získať stav siete** | Či ste pripojení k uzlu a koľko uzlov je online. |
| **Získať zoznam uzlov** | Zoznam uzlov vo vašej sieti. |
| **Získať informácie o kanáloch** | Informácie o vašich kanáloch. |
| **Získať stav zariadenia** | Stav pripojeného uzla. |
| **Získať podrobnosti o uzle** | Podrobné informácie o konkrétnom uzle. |
| **Získať metriky siete** | Telemetria a metriky zo vašej siete. |
| **Získať posledné správy** | Posledné správy z vašich konverzácií. |
| **Získať súhrn neprečítaných** | Súhrn neprečítaných správ. |

## Súkromie

> 🔒 **Súkromie:** Funkcia **Odoslať správu** umožňuje asistentovi odosielať správy do vašej siete v vašom mene a čítacie funkcie mu sprístupňujú údaje o uzloch, správach a metrikách. Keďže sú všetky zapnuté od začiatku, vaša voľba tu spočíva v tom, čo vypnúť, nie v tom, čo zapnúť. Každá funkcia má vlastný prepínač a **Povoliť prístup AI** vypne všetky naraz.

## Súvisiace témy

- [Správy a kanály](messages-and-channels) – odosielanie správ priamo v aplikácii
- [Uzly](nodes) – zoznam uzlov, z ktorého čerpajú čítacie funkcie
- [Metriky uzla](node-metrics) – telemetria, na ktorej stojí funkcia Získať metriky siete
