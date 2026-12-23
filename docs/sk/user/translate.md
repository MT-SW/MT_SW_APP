---
title: Preklad aplikácie
parent: Používateľská príručka
nav_order: 17
last_updated: 2026-10-21
description: How the app and its documentation are translated via Crowdin, and guidelines for contributing translations.
aliases:
  - translate
  - crowdin
  - localization
---

# Preklad aplikácie

Aplikácia aj jej dokumentácia v aplikácii sa prekladajú na Crowdin — táto stránka ukazuje, ako sa zapojiť. Aplikácia používa [Crowdin](https://crowdin.com/) na správu komunitných prekladov používateľského rozhrania aj dokumentácie v aplikácii.

## Čo sa prekladá

| Časť | Umiestnenie zdroja | Poznámky |
|---|---|---|
| Texty rozhrania | `core/resources/composeResources/values/strings.xml` | Tlačidlá, popisky, správy a všetok text viditeľný používateľom |
| Názvy nastavení | `core/resources/composeResources/values/schema_strings.xml` | Názvy a popisy nastavení uzla, vygenerované z protobufov mesh |
| Stránky používateľskej príručky | `docs/en/user/*.md` | Dokumentácia v aplikácii zobrazená v Pomoci a dokumentácii |
| Metadáta Fastlane | `fastlane/metadata/android/en-US/` | Názov, popis a zoznam zmien v Google Play |

> ℹ️ **Poznámka:** Stránky Príručky pre vývojárov sú iba v angličtine. Dokumentácia zameraná na kód pre prispievateľov sa neprekladá.

## Ako prispieť

1. **Navštívte projekt Crowdin.** Otvorte [projekt Crowdin pôvodnej aplikácie](https://crowdin.com/project/meshtastic-android) a prihláste sa alebo si vytvorte bezplatný účet.
2. **Vyberte svoj jazyk.** Vyberte existujúci jazyk alebo si vyžiadajte nový otvorením problému v pôvodnom projekte na [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) (preklady sa spravujú v projekte pôvodnej aplikácie; o veciach týkajúcich sa samotnej aplikácie MT_SW nám napíšte: Nastavenia → Nahlásiť chybu alebo nápad).
3. **Preložte texty.** Crowdin zobrazuje anglický zdroj vľavo a váš preklad vpravo. Preložte každý text a uložte ho.
4. **Skontrolujte kontext.** Mnohé texty obsahujú snímky obrazovky alebo komentáre ku kontextu — pozrite si ich, aby ste pochopili, kde sa text v aplikácii zobrazuje. Naplánovaná úloha preberá preklady z Crowdin a otvára pull request; dostanú sa do aplikácie, až keď ich správca zlúči a vyjde nové zostavenie.

> 💡 **Tip:** Držte preklady krátke. Texty rozhrania sa často zobrazujú v tlačidlách, štítkoch alebo úzkych stĺpcoch. Ak je preklad výrazne dlhší ako anglický originál, zvážte skrátenie tam, kde zostane význam jasný.

## Pridanie nového jazyka

Ak váš jazyk nie je na Crowdin uvedený:

1. Otvorte problém v pôvodnom projekte na [GitHub](https://github.com/meshtastic/Meshtastic-Android/issues/new) s žiadosťou o nový jazyk.
2. Správca pridá jazyk do projektu Crowdin.
3. Po pridaní môžete začať prekladať. Aplikácia ponúka každý jazyk, ktorý má priečinok s textami, takže prvá synchronizácia, ktorá ho prinesie, ho pridá do aplikácie.

## Ako sú preklady usporiadané

Aplikácia pre Android používa **zdroje Compose Multiplatform** pre všetky texty viditeľné používateľom:

```text
core/resources/composeResources/
├── values/              ← English (default)
│   └── strings.xml
├── values-de/           ← German
│   └── strings.xml
├── values-fr/           ← French
│   └── strings.xml
└── ...
```

Dokumentácia v aplikácii má podobnú štruktúru v `docs/`:

```text
docs/
├── en/user/             ← English source (default)
│   ├── onboarding.md
│   └── ...
├── fr/user/             ← French
│   ├── onboarding.md
│   └── ...
├── de/user/             ← German
│   └── ...
└── ...
```

Texty aplikácie a stránky dokumentácie používajú rovnaké názvy jazykov, takže `values-de` a `docs/de` obsahujú ten istý jazyk. Väčšina je iba kód jazyka, ktorý pokrýva všetky regióny daného jazyka. Niektoré uvádzajú región alebo písmo tam, kde to jazyk potrebuje: `pt-rBR` (portugalčina, Brazília), `zh-rTW` (čínština, tradičná; obyčajné `zh` je zjednodušená) a `b+sr+Latn` pre srbčinu v latinke, kde obyčajné `sr` je cyrilika. Srbské latinské texty aplikácie sú zatiaľ pozastavené; jej stránky dokumentácie sa prekladajú ako obvykle. Nórska bokmål je `nb`.

Aplikácia nasleduje jazyk vášho telefónu, pokiaľ v nastaveniach aplikácie nevyberiete jeden v časti **Jazyk**.

Stránka, ktorá pochádza z Crowdin, je v aplikácii pod nadpisom označená **Preložené komunitou**. Ak stránka nemá preklad na Crowdin pre váš jazyk, verzia Android pre Google na mieste strojovo preloží anglický zdroj a namiesto toho ju označí **Automaticky preložené**; zostavenia FOSS a desktop zobrazujú anglickú stránku. Váš preklad na Crowdin nahradí strojový hneď, ako sa dostane do aplikácie.

## Pokyny k prekladu

- **Neprekladajte** technické pojmy ako „LoRa“, „MQTT“, „BLE“, „TAK“, „SNR“ alebo „RSSI“ — sú univerzálne.
- **Zachovajte zástupné znaky.** Texty ako `%1$s` alebo `%d` sa dopĺňajú za behu. Neodstraňujte ich ani nemeňte ich poradie, pokiaľ to nevyžaduje gramatika vášho jazyka.
- **Zachovajte tón.** Aplikácia používa priateľský a priamy štýl. Vyhýbajte sa príliš formálnemu jazyku.
- **Otestujte, ak je to možné.** Prepnite jazyk telefónu a otvorte aplikáciu, aby ste videli, ako preklady vyzerajú v kontexte.

## Otázky?

Ak máte otázky k súvislostiam konkrétneho textu alebo potrebujete pomoc so začiatkom, otvorte diskusiu na stránke [GitHub Discussions pôvodného projektu](https://github.com/orgs/meshtastic/discussions).

Ďakujeme, že pomáhate rozširovať dosah MT_SW.

## Súvisiace témy

- [Jednotky a lokalizácia](units-and-locale) — ako aplikácia vyberá formáty čísel, dátumov a jednotiek pre váš región
- [Pomoc a dokumentácia](help-and-docs) — prehliadač dokumentácie v aplikácii, kam sa tieto stránky publikujú
- [Prvé kroky](onboarding) — kde sa nový používateľ prvýkrát stretne s prekladanými textami
