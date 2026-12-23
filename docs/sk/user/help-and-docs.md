---
title: Pomocník a dokumentácia v aplikácii
parent: Používateľská príručka
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Pomocník a dokumentácia v aplikácii

Táto ista používateľská dokumentácia je dodávaná **vnútri aplikácie**, takže ju môžete čítať offline bez opustenia MT_SW. Otvorte ju cez **Nastavenia → Pomocník a dokumentácia**.

## Prehliadanie

Prehliadač dokumentácie vypisuje každú stránku používateľskej príručky. Klepnutím na stránku ju otvoríte a prečítate; obrázky a odkazy medzi stránkami fungujú rovnako ako tu.

![Obsah prehliadača dokumentácie v aplikácii](../../assets/screenshots/docs-browser_toc.png)

### Hľadanie

Klepnite na vyhľadávacie pole v hornej časti prehliadača dokumentácie a otvorí sa zobrazenie hľadania na celú obrazovku. Píšte, aby ste filtrovali stránky podľa názvu a kľúčových slov — výsledky sa aktualizujú, ako píšete, pod tým istým poľom. Šípka späť alebo akcia hľadania na klávesnici zobrazenie zatvorí. Pole sa skryje, keď posúvate zoznam stránok nadol, a vráti sa, keď posúvate nahor.

![Hľadanie v dokumentácii aplikácie](../../assets/screenshots/docs-browser_search.png)

Stránka otvorená v prehliadači:

![Stránka dokumentácie zobrazená v aplikácii](../../assets/screenshots/docs-browser_page.png)

### Stránky vo vašom jazyku

Ak je aplikácia nastavená na iný jazyk než angličtinu, stránka, ktorú má komunita preloženú, sa otvorí v tomto jazyku a pod názvom bude označená **Preložila komunita**. V zostave Android pre Google sa stránka bez prekladu komunity otvorí v angličtine a potom sa preloží priamo v telefóne strojovo, označená **Automaticky preložené**. Zostavy FOSS a desktop zobrazujú takúto stránku v angličtine.

## Chirpy — AI asistent

**Chirpy** odpovedá na otázky o MT_SW jednoduchým jazykom a ako zdroj používa túto zabalenú dokumentáciu. Klepnite na tlačidlo Chirpy v prehliadači dokumentácie, napíšte otázku a dostanete odpoveď s odkazmi na príslušné stránky.

![Asistent Chirpy odpovedá na otázku s odkazmi na stránky](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy je len pre Android, zostavu pre Google. V zostavách FOSS a desktop sa tlačidlo asistenta vôbec nezobrazí — to isté platí na telefóne, ktorého hardvér nedokáže spustiť model v zariadení. Prehliadanie a vlastné hľadanie v prehliadači dokumentácie fungujú normálne na každej platforme.

> 🔒 **Súkromie:** Na podporovaných telefónoch so zostavou pre Google Chirpy beží **v zariadení** pomocou Gemini Nano — vaše otázky nikdy neopustia telefón. Malý model sa stiahne pri prvom použití.

## Súvisiace témy

- [Preložiť aplikáciu](translate) — ako sa tieto stránky lokalizujú do ďalších jazykov
- [Funkcie aplikácie](app-functions) — samostatná integrácia systémovej AI (odlišná od Chirpy)
