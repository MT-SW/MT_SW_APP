---
title: Pagalba ir dokumentacija programoje
parent: Naudotojo vadovas
nav_order: 21
last_updated: 2026-10-21
description: Browse this documentation inside the app, search it, and ask Chirpy — the on-device AI assistant — questions about MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Pagalba ir dokumentacija programoje

Ši pati naudotojo dokumentacija pateikiama **programos viduje**, todėl ją galite skaityti neprisijungę, neišeidami iš MT_SW. Atverkite ją per **Nustatymai → Pagalba ir dokumentacija**.

## Naršymas

Dokumentacijos naršyklėje rodomas visų naudotojo vadovo puslapių sąrašas. Palieskite puslapį, kad jį perskaitytumėte; paveikslėliai ir nuorodos veikia taip pat, kaip čia.

![Programos dokumentacijos naršyklės turinys](../../assets/screenshots/docs-browser_toc.png)

### Paieška

Palieskite paieškos lauką dokumentacijos naršyklės viršuje, kad atvertumėte paieškos rodinį visame ekrane. Rašykite, kad filtruotumėte puslapius pagal pavadinimą ir raktinius žodžius – rezultatai atsinaujina rašant, tiesiai po tuo pačiu lauku. Rodyklė atgal arba klaviatūros paieškos mygtukas uždaro rodinį. Lauko nebesimato, kai slenkate puslapių sąrašu žemyn, ir jis vėl pasirodo, kai slenkate aukštyn.

![Paieška programos dokumentacijoje](../../assets/screenshots/docs-browser_search.png)

Puslapis, atvertas naršyklėje:

![Dokumentacijos puslapis, atvaizduotas programoje](../../assets/screenshots/docs-browser_page.png)

### Puslapiai jūsų kalba

Kai programos kalba nėra anglų, puslapis, turintis bendruomenės vertimą, atsiveria ta kalba, o po pavadinimu rodoma žymė **Bendruomenės vertimas**. Android versijoje su Google, jei puslapis neturi bendruomenės vertimo, jis atsiveria anglų kalba ir telefone yra išverčiamas automatiškai; tada rodoma žymė **Automatinis vertimas**. FOSS ir kompiuterio versijose tokie puslapiai rodomi anglų kalba.

## Chirpy – DI asistentas

**Chirpy** atsako į klausimus paprasta kalba apie MT_SW, remdamasis šia įtraukta dokumentacija. Palieskite Chirpy mygtuką dokumentacijos naršyklėje, įrašykite klausimą, o jis atsakys ir pateiks nuorodas į atitinkamus puslapius.

![DI asistentas Chirpy atsako į klausimą ir pateikia puslapių nuorodas](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy veikia tik Android versijoje su Google. FOSS ir kompiuterio versijose asistento mygtuko visai nėra – taip pat ir telefone, kurio techninė įranga negali paleisti įrenginyje veikiančio modelio. Naršymas ir pačios dokumentacijos paieška veikia įprastai visose platformose.

> 🔒 **Privatumas:** Palaikomuose telefonuose su Google variantu Chirpy veikia **įrenginyje** naudodamas Gemini Nano – jūsų klausimai niekada neišeina iš jūsų telefono. Mažas modelis atsisiunčiamas pirmą kartą naudojant.

## Susijusios temos

- [Programos vertimas](translate) – kaip šie puslapiai išverčiami į kitas kalbas
- [Programos funkcijos](app-functions) – atskira sistemos DI integracija (kitokia nei Chirpy)
