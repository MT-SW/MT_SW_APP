---
title: App-funktioner
parent: Användarguide
nav_order: 19
last_updated: 2026-10-21
description: Exponera meshfunktioner för Android-systemet och AI-assistenter på enheten, som Gemini, så att de kan köra mesharbetsflöden utan att öppna appen.
aliases:
  - app-functions
  - system-ai
  - gemini
  - assistant
---

# App-funktioner

App-funktioner exponerar MT_SW-funktioner för Android-systemet och för AI-assistenter på enheten (som Gemini) via Androids App Functions-API. När de är aktiverade kan en assistent hitta och utlösa mesharbetsflöden åt dig – till exempel skicka ett meddelande eller kontrollera din meshstatus – utan att du öppnar appen. App-funktioner finns endast i **Android-versionerna för Google**.

> ℹ️ **Obs:** Detta är skilt från den inbyggda assistenten **Chirpy** i appen. App-funktioner låter *system*-AI:n agera på din mesh; Chirpy är en konversationsassistent inne i MT_SW-appen själv.

## Aktivera app-funktioner

Styr app-funktionerna från **Inställningar → System-AI**. Skärmen har:

- En **huvudomkopplare** märkt **"Tillåt AI-åtkomst"**, med underrubriken *"Låt system-AI-assistenter (t.ex. Gemini) hitta och använda meshfunktioner"*. När den är av exponeras inga funktioner för systemet.
- En **enskild omkopplare för varje funktion**, så att du bara kan exponera de funktioner du vill.

> ⚠️ **Viktigt:** App-funktioner är påslagna från start. I en version för Google är huvudomkopplaren och varje enskild funktion, **Skicka meddelande** inräknad, aktiverade från början – så en assistent kan läsa din meshdata och skicka meddelanden till din mesh tills du stänger av **Tillåt AI-åtkomst**.

Funktionerna är grupperade i avsnittet **Skrivfunktioner** (funktioner som ändrar något eller skickar data till din mesh) och avsnittet **Läsfunktioner** (funktioner som bara returnerar information).

![App-funktionsskärmen med huvud- och enskilda omkopplare](../../assets/screenshots/app-functions_settings.png)

Skärmbilden har **Skicka meddelande** och **Hämta senaste meddelanden** avstängda för att illustrera styrning per funktion; en ny installation visar alla omkopplare på.

### Skrivfunktioner

| Funktion | Vad den gör |
|----------|-------------|
| **Skicka meddelande** | Skickar ett textmeddelande till en kontakt (direktmeddelande) eller till en kanal. Den vägrar text över 228 byte, och skickar högst fem meddelanden per minut, så håll meddelanden som assistenten skriver korta. |

### Läsfunktioner

| Funktion | Vad den returnerar |
|----------|--------------------|
| **Hämta meshstatus** | Om du är ansluten till en nod, och hur många noder som är online. |
| **Hämta nodlista** | Listan över noder i din mesh. |
| **Hämta kanalinformation** | Information om dina kanaler. |
| **Hämta enhetsstatus** | Status för din anslutna nod. |
| **Hämta nodinformation** | Detaljerad information om en specifik nod. |
| **Hämta meshmätvärden** | Telemetri och mätvärden från din mesh. |
| **Hämta senaste meddelanden** | Senaste meddelandena från dina konversationer. |
| **Hämta sammanfattning av olästa** | En sammanfattning av olästa meddelanden. |

## Integritet

> 🔒 **Integritet:** Funktionen **Skicka meddelande** låter en assistent skicka meddelanden till din mesh på ditt uppdrag, och läsfunktionerna exponerar nod-, meddelande- och mätdata för den. Eftersom alla startar påslagna är valet du gör här vad du ska stänga av snarare än vad du ska slå på. Varje funktion har sin egen omkopplare, och **Tillåt AI-åtkomst** stänger av alla samtidigt.

## Relaterade ämnen

- [Meddelanden och kanaler](messages-and-channels) – skicka meddelanden direkt i appen
- [Noder](nodes) – nodlistan som läsfunktionerna hämtar från
- [Nodmätvärden](node-metrics) – telemetrin bakom Hämta meshmätvärden
