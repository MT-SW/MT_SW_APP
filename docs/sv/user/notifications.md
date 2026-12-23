---
title: Aviseringar
parent: Användarguide
nav_order: 18
last_updated: 2026-12-22
description: Vad varje MT_SW-avisering är till för, hur du tystar en sort utan de andra, och vad du kan göra från en meddelandeavisering eller en klocka.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Aviseringar

MT_SW visar en avisering när något i meshen behöver dig medan appen är utom synhåll: ett meddelande, en ny nod, låg batterinivå eller ett besked från din nod. Varje sort är en egen Android-aviseringskategori, så du kan tysta en och behålla resten.

## Aviseringskategorier

För att se kategorierna, tryck på **Appaviseringar** i avsnittet **Information** under **Inställningar**. Det öppnar Androids aviseringsinställningar för MT_SW, där kategorierna finns i tre grupper.

På iPhone/iPad heter raden **Aviseringar (i iPhone-inställningarna)** och öppnar appsidan i iPhone-inställningarna. Där finns systemets aviseringsinställningar (ljud, banderoller, märke, låsskärm) och omkopplarna för vilka händelser som visar en avisering: direktmeddelande, nya noder, låg batterinivå, reaktioner, waypoints och ljudet när appen är öppen. En ändring i iPhone-inställningarna verkar direkt, och ändringar som appen gör själv (till exempel den automatiska avstängningen av aviseringar för nya noder vid ett evenemang) syns där.

| Grupp | Kategori | Skapas för | Att trycka på öppnar |
|---|---|---|---|
| Meddelanden | Aviseringar för direktmeddelanden | Ett meddelande skickat direkt till dig | Konversationen |
| Meddelanden | Aviseringar för sändningsmeddelanden | Ett meddelande på en av dina kanaler | Kanalen |
| Meddelanden | Aviseringar för reaktioner | En emojireaktion på ett meddelande i en av dina konversationer | Konversationen |
| Meddelanden | Waypoint-aviseringar | En waypoint delad på meshen, eller en geofence-passage | Waypointen på kartan |
| Meddelanden | Larmaviseringar | Ett kritiskt larm från en nod | Konversationen |
| Mesh | Aviseringar för nya noder | En nod hörd för första gången | Nodens detaljer, eller nodlistan när flera är nya |
| Mesh | Nodövervakning | En nod tyst längre än vad som angetts för den i övervakningen | Nodens detaljer |
| Mesh | Aviseringar om meshinbjudan | En inbjudan att ansluta till ett närliggande mesh | Lokal meshupptäckt |
| Mesh | Aviseringar för låg batterinivå (favoritnoder) | En favoritnods batteri håller på att ta slut | Nodens detaljer |
| Enhet | Tjänsteaviseringar | Anslutningen till din nod medan appen körs i bakgrunden | Appen |
| Enhet | Aviseringar för låg batterinivå | Din nods batteri håller på att ta slut | Nodens detaljer |
| Enhet | Radioaviseringar | Besked från din nod, till exempel förfrågningar om nyckelverifiering och säkerhetsvarningar | Appen |
| Enhet | Uppdaterings- och anslutningsaviseringar | En firmwareuppdatering för din nod, eller ett problem vid återanslutning till den | Firmwareuppdatering, eller Anslutningar |

Som standard visas direktmeddelanden, larm och besked från din nod som popup på skärmen, meshinbjudningar och tjänsteaviseringen kommer utan ljud, och resten låter. Android behåller det du ändrar på en kategori, och appen kan inte ändra tillbaka det.

Larmaviseringar spelar upp ett alarmljud. För att de även ska släppas igenom Stör ej, öppna kategorin och tillåt den att åsidosätta Stör ej – steget som [Kom igång](onboarding#critical-alerts-permission) erbjuder under installationen.

Nya noder delar en avisering, som räknar dem och listar de fem senaste. Den larmar högst en gång var 15:e minut och uppdateras utan ljud mellan dessa.

Tjänsteaviseringen stannar i skuggan medan MT_SW är ansluten i bakgrunden. Den visar anslutningsstatus, och visar även framsteg medan en firmwareuppdatering eller en förinställningsskanning körs. På Android 16 och nyare kan du göra den till en [adaptiv avisering](connections#adaptive-notifications) som visar din mesh eller en nod i statusfältet.

På en TV kopplar appen från din nod när du lämnar den, när eventuell firmwareuppdatering eller förinställningsskanning är klar, och återansluter när du öppnar den igen.

> ℹ️ **Obs:** Skrivbordsappen har inga aviseringskategorier. Den slår av och på aviseringar från sina egna inställningar i stället, beskrivna i [Aviseringsinställningar](desktop#notification-preferences).

## När ett meddelande aviserar dig

En avisering samlar varje konversations senaste meddelanden. Om ett nytt meddelande läggs till i den beror på var du är:

- **Du läser den konversationen:** ingenting visas, eftersom meddelandet redan finns på skärmen.
- **I appen, på en annan skärm:** aviseringen uppdateras utan ljud.
- **Någon annanstans:** aviseringen uppdateras och larmar dig enligt inställningen för dess kategori.

Att tysta en konversation eller kanal stoppar dess aviseringar, förutom ett meddelande som nämner dig. Att tysta en nod stoppar dess aviseringar även när den nämner dig. Hur du tystar finns i [Meddelanden och kanaler](messages-and-channels). Ett kritiskt larm larmar dig fortfarande medan du läser dess konversation, och endast tystnad hindrar det. En kanal som är tystad på radion tystas även i telefonen, utom för ett kritiskt larm eller ett meddelande som nämner dig.

## Agera från en avisering

En meddelandeavisering har tre åtgärder:

- **Svara** skickar ett meddelande till den konversationen utan att öppna appen. Aviseringen uppdateras sedan för att visa ditt svar.
- **Markera som läst** rensar konversationens antal olästa och avfärdar aviseringen.
- **👍** reagerar på det senaste meddelandet med tumme upp.

På Android 11 och nyare kan en meddelandeavisering också öppnas som en flytande bubbla, beskriven i [Konversationsbubblor](messages-and-channels#conversation-bubbles).

## På en klocka

En Wear OS-klocka som är kopplad till din telefon visar alla MT_SW-aviseringar utom tjänsteaviseringen, som Android behåller på telefonen eftersom den aldrig försvinner. En meddelandeavisering behåller sina åtgärder på klockan, och **Svara** där kan erbjuda föreslagna svar. Klockans egna aviseringsinställningar avgör om MT_SW alls visas på den.

## Testaviseringar

I Inställningar (dator och telefon) finns tre testknappar: "Testlarm (SOS)", "Test av besked från radion" och "Testavisering för ny nod". De visar direkt hur dessa aviseringar ser ut och om de över huvud taget kommer fram, utan att du behöver vänta på en verklig händelse. En sort som är avstängd i inställningarna kommer inte heller som test. Testet för nodövervakningen finns i nodens detaljer.

## Relaterade ämnen

- [Meddelanden och kanaler](messages-and-channels) – tysta konversationer och noder, bubblor och meddelandestatus
- [Kom igång](onboarding) – steg för avisering och kritiska larm vid installationen
- [Firmwareuppdateringar](firmware) – skärmen som en uppdateringsavisering öppnar
- [Lokal meshupptäckt](discovery) – vad en meshinbjudan erbjuder
