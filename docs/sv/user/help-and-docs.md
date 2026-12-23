---
title: Hjälp och dokumentation i appen
parent: Användarguide
nav_order: 21
last_updated: 2026-10-21
description: Bläddra i den här dokumentationen inne i appen, sök i den och ställ frågor till Chirpy — den inbyggda AI-assistenten — om MT_SW.
aliases:
  - help
  - docs-browser
  - chirpy
  - assistant
---

# Hjälp och dokumentation i appen

Samma användardokumentation finns **inne i appen**, så att du kan läsa den offline utan att lämna MT_SW. Öppna den under **Inställningar → Hjälp och dokumentation**.

## Bläddring

Dokumentationsvisaren listar varje sida i användarguiden. Tryck på en sida för att läsa den; bilder och korslänkar fungerar som de gör här.

![Innehållsförteckning i dokumentationsvisaren i appen](../../assets/screenshots/docs-browser_toc.png)

### Sök

Tryck på sökfältet överst i dokumentationsvisaren för att öppna en sökvy i helskärm. Skriv för att filtrera sidor efter titel och nyckelord — resultaten uppdateras medan du skriver, under samma fält. Tillbakapilen, eller sökknappen på tangentbordet, stänger vyn. Fältet döljs när du scrollar nedåt i sidlistan och visas igen när du scrollar uppåt.

![Sökning i dokumentationen i appen](../../assets/screenshots/docs-browser_search.png)

En sida öppen i visaren:

![En dokumentationssida återgiven i appen](../../assets/screenshots/docs-browser_page.png)

### Sidor på ditt språk

Med appen inställd på ett annat språk än engelska öppnas en sida som har en gemenskapsöversättning på det språket, märkt **Gemenskapsöversatt** under titeln. På Google-versionen av Android-appen öppnas en sida utan gemenskapsöversättning på engelska och översätts sedan automatiskt i telefonen, märkt **Automatiskt översatt**. FOSS- och skrivbordsbyggen visar sådana sidor på engelska.

## Chirpy — AI-assistenten

**Chirpy** svarar på frågor om MT_SW med vanligt språk och använder den inbyggda dokumentationen som källa. Tryck på Chirpy-knappen i dokumentationsvisaren, skriv en fråga, så svarar den med ett svar och länkar till relevanta sidor.

![Chirpy AI-assistenten svarar på en fråga med sidlänkar](../../assets/screenshots/docs-browser_chirpy.png)

Chirpy finns bara i Google-versionen av Android-appen. På FOSS- och skrivbordsbyggen visas assistentknappen inte alls — detsamma gäller på en telefon vars maskinvara inte kan köra den lokala modellen. Bläddring och dokumentationsvisarens egen sökning fungerar normalt på alla plattformar.

> 🔒 **Integritet:** På stödda telefoner med Google-versionen körs Chirpy **på enheten** med Gemini Nano — dina frågor lämnar aldrig telefonen. En liten modell laddas ner vid första användningen.

## Relaterade ämnen

- [Översätt appen](translate) — hur dessa sidor blir lokaliserade till andra språk
- [Appfunktioner](app-functions) — den separata integreringen med systemets AI (skild från Chirpy)
