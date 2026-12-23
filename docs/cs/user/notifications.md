---
title: Oznámení
parent: Uživatelská příručka
nav_order: 18
last_updated: 2026-12-22
description: Co slouží každé oznámení MT_SW, jak ztlumit jeden druh bez ostatních a co můžete udělat z oznámení zprávy nebo z hodinek.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Oznámení

MT_SW posílá oznámení, když si něco na mesh vyžaduje vaši pozornost, zatímco aplikace není vidět: zprávu, nový uzel, nízkou baterii nebo hlášení z vašeho uzlu. Každý druh je samostatná kategorie oznámení Androidu, takže můžete jeden ztlumit a ostatní nechat.

## Kategorie oznámení

Chcete-li kategorie vidět, klepněte v sekci **Informace** v **Nastavení** na **Oznámení aplikace**. Otevře se nastavení oznámení Androidu pro MT_SW, kde jsou kategorie ve třech skupinách.

Na iPhonu/iPadu se tento řádek jmenuje **Oznámení (v nastavení iPhonu)** a otevře stránku aplikace v Nastavení iPhonu. Obsahuje systémová nastavení oznámení (zvuk, bannery, odznak, zamykací obrazovka) a přepínače, které určují, které události zobrazí oznámení: přímou zprávu, nové uzly, nízkou baterii, reakce, body trasy a zvuk, když je aplikace otevřená. Změna v nastavení iPhonu platí hned a změny, které provede sama aplikace (například automatické vypnutí oznámení o nových uzlech na akci), se tam zobrazí.

| Skupina | Kategorie | Posíláno při | Klepnutí otevře |
|---|---|---|---|
| Zprávy | Oznámení přímých zpráv | Zpráva poslaná přímo vám | Konverzaci |
| Zprávy | Oznámení vysílání | Zpráva v jednom z vašich kanálů | Kanál |
| Zprávy | Oznámení reakcí | Emoji reakce na zprávu v jedné z vašich konverzací | Konverzaci |
| Zprávy | Oznámení bodů trasy | Bod trasy sdílený v mesh, nebo překročení geofence | Bod trasy na mapě |
| Zprávy | Oznámení upozornění | Kritické upozornění z uzlu | Konverzaci |
| Mesh | Oznámení nových uzlů | Uzel slyšen poprvé | Podrobnosti uzlu, nebo seznam uzlů, když je nových více |
| Mesh | Hlídač uzlů | Uzel mlčí déle, než je nastaveno v hlídači | Podrobnosti uzlu |
| Mesh | Oznámení pozvánky do mesh | Pozvánka k připojení k blízké mesh síti | Místní objevování mesh |
| Mesh | Oznámení o nízké baterii (oblíbené uzly) | Baterie oblíbeného uzlu je téměř vybitá | Podrobnosti uzlu |
| Zařízení | Oznámení služby | Připojení k vašemu uzlu, když aplikace běží na pozadí | Aplikaci |
| Zařízení | Oznámení o nízké baterii | Baterie vašeho uzlu je téměř vybitá | Podrobnosti uzlu |
| Zařízení | Oznámení rádia | Hlášení z vašeho uzlu, například žádosti o ověření klíčů a bezpečnostní varování | Aplikaci |
| Zařízení | Oznámení aktualizace a připojení | Aktualizace firmwaru pro váš uzel, nebo problém s opětovným připojením | Aktualizace firmwaru, nebo Připojení |

Ve výchozím nastavení se přímé zprávy, upozornění a hlášení z vašeho uzlu zobrazují na obrazovce, pozvánky do mesh a oznámení služby přicházejí bez zvuku a ostatní vydávají zvuk. Android si uchová, cokoli na kategorii změníte, a aplikace to nemůže vrátit zpět.

Oznámení upozornění přehrávají alarm. Chcete-li je pustit i přes Nerušit, otevřete kategorii a povolte jí přebít režim Nerušit — tento krok nabízí [Začínáme](onboarding#critical-alerts-permission) při nastavení.

Nové uzly sdílejí jedno oznámení, které je počítá a vypisuje pět nejnovějších. Upozorní nejvýše jednou za 15 minut a mezitím se aktualizuje bez zvuku.

Oznámení služby zůstává v panelu oznámení, dokud je MT_SW připojen na pozadí. Ukazuje stav připojení a také ukazuje průběh, když běží aktualizace firmwaru nebo hledání předvoleb. Na Androidu 16 a novějším jej můžete přepnout na [adaptivní oznámení](connections#adaptive-notifications), které ukazuje vaši mesh síť nebo jeden uzel ve stavovém řádku.

Na TV aplikace při opuštění odpojí váš uzel, jakmile skončí jakákoli aktualizace firmwaru nebo hledání předvoleb, a při opětovném otevření se znovu připojí.

> ℹ️ **Poznámka:** Počítačová aplikace nemá kategorie oznámení. Oznámení nastavuje ve vlastním nastavení, popsaném v [Předvolby oznámení](desktop#notification-preferences).

## Kdy vás zpráva upozorní

Jedno oznámení sbírá poslední zprávy každé konverzace. Zda nová zpráva přidá do něj, závisí na tom, kde jste:

- **Čtete tuto konverzaci:** nic se neodešle, protože zpráva je už na obrazovce.
- **V aplikaci, na jiné obrazovce:** oznámení se aktualizuje bez zvuku.
- **Kdekoli jinde:** oznámení se aktualizuje a upozorní vás podle nastavení své kategorie.

Ztlumení konverzace nebo kanálu zastaví její oznámení, kromě zprávy, která vás zmiňuje. Ztlumení uzlu zastaví jeho oznámení i tehdy, když vás zmíní. Jak ztlumit, je v [Zprávy a kanály](messages-and-channels). Kritické upozornění vás upozorní i tehdy, když čtete jeho konverzaci, a jen ztlumení jej umlčí. Kanál ztlumený na rádiu je ztlumen i v telefonu, kromě kritického upozornění nebo zprávy, která vás zmiňuje.

## Akce z oznámení

Oznámení zprávy má tři akce:

- **Odpovědět** odešle zprávu do té konverzace, aniž byste aplikaci otevřeli. Oznámení se pak aktualizuje a ukáže vaši odpověď.
- **Označit jako přečtené** vynuluje počet nepřečtených v konverzaci a oznámení zavře.
- **👍** zareaguje na nejnovější zprávu palcem nahoru.

Na Androidu 11 a novějším se oznámení zprávy může také otevřít jako plovoucí bublina, popsaná v [Bubliny konverzace](messages-and-channels#conversation-bubbles).

## Na hodinkách

Hodinky Wear OS spárované s telefonem ukazují všechna oznámení MT_SW kromě oznámení služby, které Android nechává v telefonu, protože nikdy nezmizí. Oznámení zprávy si na hodinkách zachová své akce a **Odpovědět** tam může nabídnout navrhované odpovědi. Vlastní nastavení oznámení hodinek rozhoduje, zda se MT_SW na nich vůbec objeví.

## Zkušební oznámení

V Nastavení (počítač i telefon) jsou tři zkušební tlačítka: „Zkušební alarm (SOS)“, „Zkušební hlášení z rádia“ a „Zkušební oznámení nového uzlu“. Okamžitě ukážou, jak tato oznámení vypadají a zda vůbec přicházejí, aniž byste čekali na skutečnou událost. Druh, který je v nastavení vypnutý, nepřijde ani jako zkouška. Zkouška hlídače uzlů je v podrobnostech uzlu.

## Související témata

- [Zprávy a kanály](messages-and-channels) — ztlumení konverzací a uzlů, bubliny a stavy zpráv
- [Začínáme](onboarding) — kroky nastavení pro oznámení a kritická upozornění
- [Aktualizace firmwaru](firmware) — obrazovka, kterou otevře oznámení o aktualizaci
- [Místní objevování mesh](discovery) — co nabízí pozvánka do mesh
