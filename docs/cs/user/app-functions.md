---
title: Funkce aplikace
parent: Průvodce uživatele
nav_order: 19
last_updated: 2026-10-21
description: Zpřístupněte funkce meshe systému Android a asistentům s umělou inteligencí na zařízení, jako je Gemini, aby mohli spouštět postupy meshe bez otevření aplikace.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# Funkce aplikace

Funkce aplikace zpřístupňují možnosti MT_SW systému Android a asistentům s umělou inteligencí na zařízení (například Gemini) přes API funkcí aplikace v Androidu. Když jsou zapnuté, asistent může za vás najít a spustit postupy meshe — například odeslat zprávu nebo zkontrolovat stav meshe — aniž byste aplikaci museli otevřít. Funkce aplikace jsou dostupné **jen ve verzích pro Android s Google**.

> ℹ️ **Poznámka:** Toto je odlišné od vestavěného asistenta **Chirpy** v aplikaci. Funkce aplikace umožňují *systémovému* AI asistentovi jednat s vaším meshem; Chirpy je konverzační asistent uvnitř samotné aplikace MT_SW.

## Zapnutí funkcí aplikace

Funkce aplikace ovládáte v **Nastavení → Systémová AI**. Obrazovka obsahuje:

- **Hlavní přepínač** s popiskem **„Povolit přístup AI“**, s podnadpisem *„Nechte systémové AI asistenty (např. Gemini) najít a používat funkce meshe“*. Když je vypnutý, systému se nezpřístupní žádná funkce.
- **Samostatný přepínač pro každou funkci**, takže můžete zpřístupnit jen ty možnosti, které chcete.

> ⚠️ **Důležité:** Funkce aplikace jsou při instalaci zapnuté. Ve verzi pro Android s Google jsou hlavní přepínač i každá jednotlivá funkce, včetně **Odeslat zprávu**, zapnuté od začátku — asistent tedy může číst data vašeho meshe a posílat zprávy do meshe, dokud nevypnete **Povolit přístup AI**.

Funkce jsou rozdělené do sekce **Funkce zápisu** (funkce, které něco mění nebo posílají data do vašeho meshe) a sekce **Funkce čtení** (funkce, které jen vracejí informace).

![Obrazovka Funkce aplikace s hlavním a jednotlivými přepínači](../../assets/screenshots/app-functions_settings.png)

Snímek má vypnuté přepínače **Odeslat zprávu** a **Získat nedávné zprávy**, aby ukázal ovládání jednotlivých funkcí; čerstvá instalace ukazuje všechny přepínače zapnuté.

### Funkce zápisu

| Funkce | Co dělá |
|----------|--------------|
| **Odeslat zprávu** | Odešle textovou zprávu kontaktu (přímou zprávu) nebo do kanálu. Odmítne text delší než 228 bajtů a odešle nejvýše pět zpráv za minutu, takže zprávy, které skládá asistent, udržujte krátké. |

### Funkce čtení

| Funkce | Co vrací |
|----------|-----------------|
| **Získat stav meshe** | Zda jste připojeni k uzlu a kolik uzlů je online. |
| **Získat seznam uzlů** | Seznam uzlů ve vašem meshi. |
| **Získat informace o kanálech** | Informace o vašich kanálech. |
| **Získat stav zařízení** | Stav připojeného uzlu. |
| **Získat podrobnosti uzlu** | Podrobné informace o konkrétním uzlu. |
| **Získat metriky meshe** | Telemetrie a metriky z vašeho meshe. |
| **Získat nedávné zprávy** | Nedávné zprávy z vašich konverzací. |
| **Získat souhrn nepřečtených** | Souhrn nepřečtených zpráv. |

## Soukromí

> 🔒 **Soukromí:** Funkce **Odeslat zprávu** umožňuje asistentovi posílat zprávy do vašeho meshe jménem vaším a funkce čtení mu zpřístupňují data o uzlech, zprávách a metrikách. Protože všechny jsou zapnuté od začátku, volba, kterou zde děláte, je to, co vypnout, ne to, co zapnout. Každá funkce má vlastní přepínač a **Povolit přístup AI** vypne všechny najednou.

## Související témata

- [Zprávy a kanály](messages-and-channels) — odesílání zpráv přímo v aplikaci
- [Uzly](nodes) — seznam uzlů, ze kterého čerpají funkce čtení
- [Metriky uzlu](node-metrics) — telemetrie, na které stojí Získat metriky meshe
