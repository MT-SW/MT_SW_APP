---
title: Komma igång
parent: Användarguide
nav_order: 1
last_updated: 2026-12-18
description: Första start — behörigheter, introduktionsflödet och nästa steg efter att du anslutit din nod.
aliases:
  - first-launch
  - setup
  - intro
---

# Komma igång

Den här sidan beskriver första startflödet i MT_SW Android-appen, vad varje behörighet används till och hur du kommer tillbaka till dem senare.

## Första start

När du öppnar appen för första gången leder den dig genom ett introduktionsflöde som konfigurerar nödvändiga behörigheter och inställningar. Slutför varje steg i ordning eller hoppa över det — ingenting här är ett engångserbjudande. Varje behörighet kan granskas och beviljas senare under avsnittet **Behörigheter** i **Inställningar** inne i appen.

### Välkomstskärmen

Välkomstskärmen presenterar MT_SW med tre funktionsrader:

| | |
|---|---|
| **Var uppkopplad överallt** | Kommunicera utanför nätet med dina vänner och ditt community utan mobiltäckning. |
| **Skapa egna nätverk** | Sätt enkelt upp privata mesh-nätverk för säker och pålitlig kommunikation i avlägsna områden. |
| **Spåra och dela platser** | Dela din plats i realtid och håll din grupp samordnad med integrerade GPS-funktioner. |

Tryck på **Kom igång** för att gå vidare genom installationen.

![Välkomstskärmen](../../assets/screenshots/onboarding_welcome.png)

## Behörigheter

Appen begär flera behörigheter under installationen. Varje har ett specifikt syfte, och vissa krävs för kärnfunktionaliteten.

### Bluetooth-behörighet

Bluetooth är den främsta anslutningsmetoden mellan din telefon och en mesh-nod. Skärmen **Bluetooth** visar vad behörigheten ger dig:
- **Upptäckt** — hitta och identifiera MT_SW-enheter nära dig.
- **Konfiguration** — hantera enhetens inställningar och kanaler trådlöst.

På Android 12 och nyare frågar Android en gång, efter **Enheter i närheten**, och det beviljandet täcker både sökning och anslutning. Utan det får du använda USB eller TCP-anslutningar i stället. På maskinvara utan Bluetooth LE hoppar installationen över den här skärmen.

### Platsbehörighet

> ℹ️ **Obs:** Plats krävs inte för Bluetooth på Android 12 och nyare. **Android 11 och äldre** visar ett platssteg, på Bluetooth-skärmen, i stället för två — de versionerna behandlar en Bluetooth-sökning som en platsfunktion, så appen frågar efter Plats i stället för "Enheter i närheten". Att fråga två gånger skulle föra dig närmare det läge där Android slutar visa dialogen helt (ett andra nekande på Android 11; kryssrutan "Fråga inte igen" på Android 10 och äldre). På **Android 12 och nyare** är de två åtskilda: "Enheter i närheten" är deklarerad som `neverForLocation`, och om du nekar Plats påverkas inte din möjlighet att hitta eller ansluta till en nod.

MT_SW använder också din plats för:
- Att visa din position på mesh-kartan
- Att räkna ut avstånd till andra noder
- Att dela dina GPS-koordinater med andra mesh-medlemmar (om det är aktiverat)

På Android 12 och nyare väljer du **Exakt** för att dela din position med meshet: en ungefärlig behörighet visar dig fortfarande på kartan, men positionsdelning kräver exakt plats.

Bevilja **"Medan appen används"**. Appen begär inte bakgrundsplats — `ACCESS_BACKGROUND_LOCATION` finns inte i dess manifest — så Android erbjuder inget "Alltid"-alternativ, och positionsuppdateringar sker medan appen är i förgrunden eller kör sin förgrundstjänst.

Om du nekar fungerar resten av appen: på Android 12 och nyare påverkas inte Bluetooth, och bara kartpositionen och positionsdelningen är avstängda. På Android 11 och äldre slutar också Bluetooth-sökningen, eftersom det är den behörighet Android kopplar den till — och systemets **Platstjänster** måste också vara påslagna för att en sökning ska ge något resultat.

### Aviseringsbehörighet

Aviseringar meddelar dig om:
- Inkommande meddelanden från kanaler och direktmeddelanden
- Nya noder som ansluter till meshet
- Låg batterinivå på en fjärrnod

Aviseringsinställningarna kan finjusteras senare i Androids systeminställningar — appen skapar en separat aviseringskanal per kategori (plus några interna, som bakgrundstjänsten), så du kan aktivera eller tysta dem var för sig.

### Behörighet för kritiska larm

Kritiska larm är aviseringar med hög prioritet som bryter igenom Stör ej — för nödlarm i meshet och brådskande meddelanden.

Det här steget är ingen körtidsbehörighet. Det finns ingen dialog med bevilja/neka: knappen öppnar Androids systeminställningar för appens kanal **Larmaviseringar**, där du själv slår på genombrottsbeteendet. Tryck på **Konfigurera kritiska larm** för att öppna sidan, eller **Hoppa över** för att gå vidare — du kan nå samma sida senare från Androids aviseringsinställningar för MT_SW. Det här steget visas bara om du beviljade aviseringar på föregående skärm — hoppar du över dem eller nekar dem slutar installationen där.

### Granska behörigheter senare

Avsnittet **Behörigheter** i **Inställningar** sammanfattar var varje körtidsbehörighet står. På Android 12 och nyare listar det fem: **Behörighet för enheter i närheten** (Bluetooth), **Platsbehörighet**, **Appaviseringar**, **Kamerabehörighet** (för att skanna QR-koder för kanaler, kontakter och anslutning) och **Behörighet för lokalt nätverk** (för att hitta och nå noder på ditt Wi-Fi-nätverk). På maskinvara utan Bluetooth LE utelämnas raden **Behörighet för enheter i närheten**. På Android 11 och äldre täcker en enda rad **Platsbehörighet** både Bluetooth och plats, så det blir fyra. De två sista begärs aldrig under installationen, bara när en funktion först behöver dem.

Avsnittet står på *Allt tillåtet* när varje behörighet är beviljad, *Inget kräver din uppmärksamhet* när vissa aldrig har efterfrågats, och anger ett antal när en är nekad — då expanderar det sig självt. Tryck på raden för att expandera eller fälla ihop den när som helst:

| Tillstånd | Vad som händer när du trycker på raden |
|---|---|
| **Tillåten** | Öppnar systemsidan, så att du kan granska eller återkalla den |
| **Inte frågad än** | Begär den |
| **Nekad — tryck för att tillåta** | Förklarar vad behörigheten är till för och frågar igen om du går med |
| **Blockerad — tryck för att öppna systeminställningar** | Android visar inte längre sin dialog, så detta öppnar sidan där du kan slå på den igen |
| **Krävs inte på denna version av Android** | Inget — behörigheten finns inte på din enhet |
| **Bara ungefärlig** | Visas på platsraden när positionsdelning är på och Android bara ger ungefärlig plats. Delning kräver exakt plats |

Detta spelar störst roll för aviseringar. Om du nekar dem under installationen är den här raden vägen tillbaka: Android slutar visa dialogen när du har nekat bestämt (ett andra nekande), och då byter den här raden till **Blockerad** och skickar dig till systeminställningarna i stället. Aviseringsfrågan finns bara på Android 13 och nyare — på äldre versioner är aviseringar på som standard och hanteras i Androids egna inställningar.

## Efter installationen

När du har beviljat behörigheter öppnar appen huvudgränssnittet. Din första åtgärd bör vara att ansluta till en mesh-nod — se [Anslutningar](connections) för detaljerade instruktioner. En nod som ännu inte har en LoRa-region öppnar en guidad installation första gången du ansluter den — se [Efter din första anslutning](connections#efter-din-första-anslutning).

> 💡 **Tips:** Om du hoppade över några behörigheter under installationen, öppna avsnittet **Behörigheter** i **Inställningar** i appen. Varje körtidsbehörighet listas där med sitt aktuella tillstånd och en väg tillbaka — inklusive aviseringar, som systemet inte frågar om en andra gång av sig självt.

Funktionerna frågar också i sitt sammanhang. På fliken **Anslut** visar ett kort ovanför enhetslistan vad Bluetooth-behörigheten är till för och erbjuder **Ge behörighet**; när Android slutar fråga blir knappen **Öppna inställningar**.

## På Google TV

> Vi släpper inte TV-versionen tills vidare.

Appen installeras på Google TV och fungerar med bara fjärrkontrollen. Installationen slutar efter Bluetooth-steget. Fokus visas som en ring, och nod- och kontaktlistorna öppnas på sin första rad. **Tillbaka** från ett skärminnehåll flyttar till den aktiva fliken, och ett andra **Tillbaka** går hem. På kartan startar **Välj** panorering med styrkorset, **Välj** igen zoomar in, att hålla den inne zoomar ut, och **Tillbaka** lämnar. Under **Kanaler** har varje kanal **Flytta upp**, **Flytta ner** och **Ta bort** bredvid sig.

Ny i mesh-nätverk? [Komma igång-guiden](https://meshtastic.org/docs/getting-started) på meshtastic.org täcker val av maskinvara, första konfiguration av noden och ditt första mesh.

## Relaterade ämnen

- [Anslutningar](connections) — koppla din första nod
- [Meddelanden och kanaler](messages-and-channels) — skicka ditt första meddelande
- [Noder](nodes) — se vem mer som finns i ditt mesh
- [Karta och vägpunkter](map-and-waypoints) — visa nodpositioner
- [Inställningar — Radio och användare](settings-radio-user) — konfigurera din nod och användarprofil
