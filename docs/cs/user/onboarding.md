---
title: Začínáme
parent: Průvodce uživatele
nav_order: 1
last_updated: 2026-12-18
description: Nastavení při prvním spuštění — oprávnění, úvodní postup a další kroky po připojení uzlu.
aliases:
  - first-launch
  - setup
  - intro
---

# Začínáme

Tato stránka popisuje úvodní postup při prvním spuštění aplikace MT_SW pro Android, k čemu slouží každé oprávnění a jak se k nim vrátit později.

## První spuštění

Když aplikaci poprvé otevřete, provede vás úvodním postupem, který nastaví základní oprávnění a nastavení. Každý krok dokončete v pořadí, nebo ho přeskočte — nic tady není jednorázová nabídka. Každé oprávnění můžete zkontrolovat a udělit později v sekci **Oprávnění** v **Nastavení** uvnitř aplikace.

### Uvítací obrazovka

Uvítací obrazovka představuje MT_SW se třemi řádky funkcí:

| | |
|---|---|
| **Zůstaňte ve spojení kdekoli** | Komunikujte mimo dosah sítí s přáteli a komunitou bez signálu mobilních operátorů. |
| **Vytvořte si vlastní sítě** | Snadno nastavte soukromé mesh sítě pro bezpečnou a spolehlivou komunikaci ve vzdálených oblastech. |
| **Sledujte a sdílejte polohy** | Sdílejte svou polohu v reálném čase a udržujte skupinu v koordinaci díky integrovaným funkcím GPS. |

Klepnutím na **Začít** pokračujte v nastavení.

![Uvítací obrazovka](../../assets/screenshots/onboarding_welcome.png)

## Oprávnění

Aplikace si během nastavení vyžádá několik oprávnění. Každé slouží konkrétnímu účelu a některá jsou nutná pro základní funkce.

### Oprávnění Bluetooth

Bluetooth je hlavní způsob spojení mezi vaším telefonem a mesh uzlem. Obrazovka **Bluetooth** ukazuje, co vám toto oprávnění přináší:
- **Objevování** — najděte a rozpoznejte zařízení MT_SW v okolí.
- **Konfigurace** — bezdrátově spravujte nastavení zařízení a kanály.

Na Androidu 12 a novějším se Android zeptá jednou na **Zařízení v okolí** a tento jediný souhlas pokrývá jak vyhledávání, tak připojení. Bez něj budete muset použít připojení přes USB nebo TCP. U hardwaru bez Bluetooth LE se tato obrazovka při nastavení přeskočí.

### Oprávnění polohy

> ℹ️ **Poznámka:** Poloha není pro Bluetooth na Androidu 12 a novějším vyžadována. **Android 11 a starší** zobrazují jeden krok s polohou na obrazovce Bluetooth místo dvou — tyto verze považují vyhledávání Bluetooth za funkci polohy, takže aplikace žádá o Polohu místo „Zařízení v okolí“. Dotazovat se dvakrát by vás dostalo do bodu, kdy Android přestane dialog nabízet úplně (druhé odmítnutí na Androidu 11; zaškrtávací políčko „Už se nezeptat“ na Androidu 10 a starších). Na **Androidu 12 a novějším** jsou tyto dva oddělené: „Zařízení v okolí“ má deklarováno `neverForLocation`, a odmítnutí polohy vás nezastaví v hledání nebo připojení k uzlu.

MT_SW používá vaši polohu také pro:
- Zobrazení vaší pozice na mesh mapě
- Výpočet vzdáleností k ostatním uzlům
- Sdílení vašich souřadnic GPS s ostatními členy mesh (pokud je to zapnuto)

Na Androidu 12 a novějším zvolte **Přesná**, abyste sdíleli svou polohu s mesh: přibližné povolení vás na mapě sice ukáže, ale sdílení polohy potřebuje přesnou polohu.

Udělte **„Jen při používání aplikace“**. Aplikace nežádá o polohu na pozadí — `ACCESS_BACKGROUND_LOCATION` není v jejím manifestu — takže Android nenabídne možnost „Vždy“ a aktualizace polohy probíhají, když je aplikace v popředí nebo běží její služba v popředí.

Odmítnutí nechá zbytek aplikace fungovat: na Androidu 12 a novějším zůstává Bluetooth nedotčené a vypnuté jsou jen poloha na mapě a sdílení polohy. Na Androidu 11 a starším se zastaví i vyhledávání Bluetooth, protože na něm Android závisí, a aby sken něco vrátil, musí být zapnuté také systémové **Služby určování polohy**.

### Oprávnění oznámení

Oznámení vás upozorní na:
- Příchozí zprávy z kanálů a přímé zprávy
- Nové uzly připojující se k mesh
- Nízkou baterii na vzdáleném uzlu

Předvolby oznámení lze později doladit v systémovém nastavení Androidu — aplikace vytváří samostatný kanál oznámení pro každou kategorii (plus několik vnitřních, například pro běh na pozadí), takže je můžete zapínat nebo ztišit jednotlivě.

### Oprávnění kritických upozornění

Kritická upozornění jsou oznámení s vysokou prioritou, která prorazí režim Nerušit — pro nouzová mesh upozornění a naléhavé zprávy.

Tento krok není výzva za běhu. Nedostanete žádný dialog s povolením ani zamítnutím: tlačítko otevře systémovou stránku nastavení pro kanál **Upozornění** této aplikace, kde si prorážení sami zapnete. Klepnutím na **Nastavit kritická upozornění** otevřete tuto stránku, nebo na **Přeskočit** pokračujete — stejnou stránku najdete později v nastavení oznámení Androidu pro MT_SW. Tento krok se zobrazí jen tehdy, když jste na předchozí obrazovce povolili oznámení — pokud je přeskočíte nebo odmítnete, nastavení tam skončí.

### Kontrola oprávnění později

Sekce **Oprávnění** v **Nastavení** shrnuje, v jakém stavu je každé oprávnění za běhu. Na Androidu 12 a novějším uvádí pět položek: **Oprávnění zařízení v okolí** (Bluetooth), **Oprávnění polohy**, **Oznámení aplikace**, **Oprávnění fotoaparátu** (skenování QR kódů kanálů, kontaktů a připojení) a **Oprávnění místní sítě** (nalezení uzlů ve vaší síti Wi-Fi a dosažení jich). U hardwaru bez Bluetooth LE se řádek **Oprávnění zařízení v okolí** vynechá. Na Androidu 11 a starším jeden řádek **Oprávnění polohy** pokrývá Bluetooth i polohu, takže jich je čtyři. Poslední dvě se během nastavení nikdy nežádají, jen tehdy, když je některá funkce poprvé potřebuje.

Sekce ukazuje *Vše povoleno*, když je každé oprávnění uděleno, *Nic nevyžaduje pozornost*, když některá ještě nebyla vyžádána, a když je některé odmítnuto, uvede jejich počet — a v tom případě se sama rozbalí. Řádek můžete kdykoli rozbalit nebo sbalit klepnutím:

| Stav | Co dělá klepnutí na řádek |
|---|---|
| **Povoleno** | Otevře systémovou stránku, kde ho můžete zkontrolovat nebo odebrat |
| **Zatím nevyžádáno** | Vyžádá ho |
| **Odmítnuto — klepněte pro povolení** | Vysvětlí, k čemu oprávnění slouží, a pokud souhlasíte, zeptá se znovu |
| **Blokováno — klepněte pro otevření systémového nastavení** | Android už dialog nezobrazí, takže se otevře stránka, kde ho můžete znovu zapnout |
| **Na této verzi Androidu nevyžadováno** | Nic — oprávnění na vašem zařízení neexistuje |
| **Jen přibližná** | Zobrazí se na řádku polohy, když je zapnuté sdílení polohy a Android udělí jen přibližnou polohu. Sdílení vyžaduje přesnou polohu |

To je nejdůležitější u oznámení. Pokud je během nastavení odmítnete, je tento řádek cesta zpět: Android přestane zobrazovat dialog, jakmile je pevně odmítnete (druhé odmítnutí), a v tu chvíli se tento řádek změní na **Blokováno** a pošle vás na systémovou stránku nastavení. Výzva k oznámením existuje jen na Androidu 13 a novějším — na starších verzích jsou oznámení ve výchozím stavu zapnutá a spravují se v systémovém nastavení Androidu.

## Po nastavení

Po udělení oprávnění se aplikace otevře na hlavním rozhraní. Vaší první akcí by mělo být připojení k mesh uzlu — podrobné pokyny najdete v [Připojení](connections). Uzel, který ještě nemá oblast LoRa, otevře při prvním připojení průvodce nastavením — viz [Po prvním připojení](connections#po-prvním-připojení).

> 💡 **Tip:** Pokud jste některá oprávnění při nastavení přeskočili, otevřete v aplikaci sekci **Oprávnění** v **Nastavení**. Každé oprávnění za běhu je tam uvedeno s aktuálním stavem a cestou zpět — včetně oznámení, u kterých se systém sám znovu nezeptá.

Funkce se ptají i v kontextu. Na záložce **Připojit** nad seznamem zařízení karta vysvětluje, k čemu slouží oprávnění Bluetooth, a nabízí **Udělit oprávnění**; jakmile se Android přestane ptát, tlačítko se změní na **Otevřít nastavení**.

## Na Google TV

> Verzi pro televizor zatím nevydáváme.

Aplikace se nainstaluje na Google TV a funguje jen s ovladačem. Nastavení končí po kroku Bluetooth. Zaměření se zobrazuje jako prstenec a seznamy uzlů a kontaktů se otevírají na svém prvním řádku; **Zpět** z obsahu obrazovky přesune na aktivní záložku a druhé **Zpět** vás vrátí domů. Na mapě **Výběr** spustí posun šipkami D-padu, dalším **Výběrem** přiblížíte, podržením oddálíte a **Zpět** odejdete. V **Kanálech** má každý kanál vedle sebe tlačítka **Posunout nahoru**, **Posunout dolů** a **Smazat**.

Nově v mesh sítích? [Průvodce začátkem](https://meshtastic.org/docs/getting-started) na meshtastic.org pokrývá výběr hardwaru, počáteční nastavení uzlu a vaši první mesh síť.

## Související témata

- [Připojení](connections) — spárujte svůj první uzel
- [Zprávy a kanály](messages-and-channels) — pošlete svou první zprávu
- [Uzly](nodes) — zjistěte, kdo dalších je ve vaší mesh síti
- [Mapa a body trasy](map-and-waypoints) — zobrazte polohy uzlů
- [Nastavení — rádio a uživatel](settings-radio-user) — nastavte svůj uzel a uživatelský profil
