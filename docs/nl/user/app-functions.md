---
title: App-functies
parent: Gebruikershandleiding
nav_order: 19
last_updated: 2026-10-21
description: Maak mesh-mogelijkheden beschikbaar voor het Android-systeem en AI-assistenten op het apparaat, zoals Gemini, zodat ze meshworkflows kunnen uitvoeren zonder de app te openen.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# App-functies

App-functies maken MT_SW-mogelijkheden beschikbaar voor het Android-systeem en voor AI-assistenten op het apparaat (zoals Gemini), via de Android App Functions-API. Zijn ze ingeschakeld, dan kan een assistent meshworkflows voor je vinden en uitvoeren — bijvoorbeeld een bericht versturen of je meshstatus opvragen — zonder dat je de app opent. App-functies zijn alleen beschikbaar in **Android-versies voor Google**.

> ℹ️ **Opmerking:** Dit staat los van de assistent **Chirpy** in de app. Met App-functies kan de *systeem*-AI-assistent op jouw mesh handelen; Chirpy is een gesprekassistent in de MT_SW-app zelf.

## App-functies inschakelen

Beheer App-functies via **Instellingen → Systeem-AI**. Het scherm heeft:

- Een **hoofdschakelaar** met het label **"Toegang voor AI toestaan"**, met de ondertitel *"Laat systeem-AI-assistenten (bijv. Gemini) mesh-functies vinden en gebruiken"*. Staat hij uit, dan wordt geen enkele functie aan het systeem getoond.
- Een **afzonderlijke schakelaar voor elke functie**, zodat je alleen de mogelijkheden toont die je wilt.

> ⚠️ **Belangrijk:** App-functies staan standaard aan. Op een Android-versie voor Google staan de hoofdschakelaar en elke afzonderlijke functie aan, inclusief **Bericht versturen** — zodat een assistent je meshdata kan lezen en berichten naar je mesh kan sturen totdat je **Toegang voor AI toestaan** uitzet.

De functies zijn gegroepeerd in de sectie **Schrijffuncties** (functies die iets wijzigen of gegevens naar je mesh sturen) en de sectie **Leesfuncties** (functies die alleen informatie teruggeven).

![Scherm App-functies met hoofd- en functieschakelaars](../../assets/screenshots/app-functions_settings.png)

Op de schermafbeelding staan **Bericht versturen** en **Recente berichten ophalen** uit, om de instelling per functie te illustreren; een verse installatie toont alle schakelaars aan.

### Schrijffuncties

| Functie | Wat het doet |
|---------|--------------|
| **Bericht versturen** | Stuurt een tekstbericht naar een contact (direct bericht) of naar een kanaal. Het weigert tekst van meer dan 228 bytes, en verstuurt hooguit vijf berichten per minuut, dus houd door de assistent opgestelde berichten kort. |

### Leesfuncties

| Functie | Wat het teruggeeft |
|---------|--------------------|
| **Meshstatus ophalen** | Of je met een node verbonden bent, en hoeveel nodes online zijn. |
| **Nodelijst ophalen** | De lijst met nodes op je mesh. |
| **Kanaalinfo ophalen** | Informatie over je kanalen. |
| **Apparaatstatus ophalen** | De status van je verbonden node. |
| **Nodedetails ophalen** | Gedetailleerde informatie over een bepaalde node. |
| **Meshmetingen ophalen** | Telemetrie en metingen van je mesh. |
| **Recente berichten ophalen** | Recente berichten uit je gesprekken. |
| **Samenvatting ongelezen ophalen** | Een samenvatting van ongelezen berichten. |

## Privacy

> 🔒 **Privacy:** Met de functie **Bericht versturen** kan een assistent namens jou berichten naar je mesh sturen, en de leesfuncties geven node-, bericht- en meetgegevens aan de assistent. Omdat ze allemaal standaard aanstaan, is je keuze hier wat je uitzet, niet wat je aanzet. Elke functie heeft een eigen schakelaar, en **Toegang voor AI toestaan** zet ze allemaal tegelijk uit.

## Gerelateerde onderwerpen

- [Berichten & kanalen](messages-and-channels) — rechtstreeks in de app berichten versturen
- [Nodes](nodes) — de nodelijst waaruit de leesfuncties putten
- [Nodemetingen](node-metrics) — de telemetrie achter Meshmetingen ophalen
