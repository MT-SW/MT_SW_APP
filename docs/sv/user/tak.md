---
title: TAK-integration
parent: User Guide
nav_order: 10
last_updated: 2026-11-15
description: Samverka med ATAK och WinTAK — delning av CoT-position, TAK-roller och installation av plugin.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-integration

MT_SW är integrerat med ekosystemet Team Awareness Kit (TAK), vilket gör det möjligt för mesh-noder och TAK-appar som ATAK och WinTAK att samverka.

## Översikt

TAK-modulen gör det möjligt för mesh-noder att:
- Dela positionsdata i CoT-format (Cursor on Target) som är kompatibelt med TAK
- Visas som gruppmedlemmar på TAK-kartor
- Ta emot TAK PLI-meddelanden (Position Location Information)

## Installation

### Förutsättningar

- ATAK (Android Team Awareness Kit), iTAK eller WinTAK installerat
- Din nods **Enhetsroll** (under Enhetskonfiguration) satt till **TAK** eller **TAK Tracker** — det är detta som gör att TAK-modulen
  överhuvudtaget visas under Modulkonfiguration
- Firmware 2.8.0 eller nyare på noden. Äldre firmware accepterar en skrivning av TAK-konfigurationen och sparar den aldrig, så
  appen döljer TAK-modulen nedan för den versionen, även när
  rollen är rätt satt. Se [Firmwareuppdateringar](firmware)

> ⚠️ **Varning:** Den gamla **ATAK-pluginen** ingår inte längre i den här vägen och kan inte fungera. Den kopplade sig via det
> processöverskridande AIDL-API:et, som togs bort i appen 2.8.0. Mesh-tjänsten körs nu bara inuti appen. Installera den inte.
> Samverkan sker via appens egen lokala TAK-server och Mesh till CoT-konverteraren, som båda beskrivs i avsnitten nedan,
> tillsammans med vanlig ATAK på samma telefon eller WinTAK på samma dator.

### Konfiguration

Gå till **Inställningar → Modulkonfiguration → TAK (ATAK)**. Modulens egna inställningar är din TAK-identitet — det finns
ingen separat på/av-omkopplare här, eftersom inställningen **Enhetsroll** under Enhetskonfiguration är det som slår på TAK.
Din nod sänder ut den här identiteten, och den visas på TAK-kartor.

| Inställning | Beskrivning | Standard |
|---------|-------------|---------|
| Roll | Din operativa roll i gruppen: Gruppmedlem, Gruppledare, HQ, Krypskytt, Sjukvårdare, Framskjuten observatör, RTO eller K9 | Standard (Gruppmedlem) |
| Grupp | Din gruppfärg på TAK-kartan, en av de 14 vanliga TAK-gruppfärgerna, till exempel Blå, Röd, Cyan eller Grön | Standard (Cyan) |

Ditt TAK-anropsnamn är inte en separat inställning. Firmware använder nodens långa namn.

Gruppfärgerna är de vanliga TAK-gruppfärgerna, så samordna med ditt TAK-lag för att använda samma gruppindelning.

### Lokal TAK-server

Appen kan också köra en **lokal TAK-server**, så att ATAK på **samma telefon**, WinTAK på samma dator som kör skrivbordsappen, eller ATAK/iTAK på samma iPhone eller iPad kan ansluta direkt utan en fjärrserver för TAK. Servern binds endast till localhost (`127.0.0.1:8089`) och använder TLS med ömsesidig certifikatautentisering (mTLS), så den går inte att nå från andra enheter i nätverket.

Öppna **Inställningar → Avancerat → TAK-server**. Det här är appinställningar som sparas på den här telefonen, vilket är därför de ligger bredvid **Firmwareuppdatering** och **Felsökningspanel** i stället för under TAK-modulens konfiguration — och därför behöver de varken en TAK-roll eller firmware 2.8.0. På Android 17 och nyare frågar påslagningen av servern efter den lokala nätverksbehörighet som den behöver för att öppna sin socket, och förklarar det först om du har nekat en gång. Om Android inte vill fråga igen stänger appen av servern igen och erbjuder att öppna appinställningarna:

![Inställningar för lokal TAK-server med omkopplare för aktivering och exportalternativ](../../assets/screenshots/tak_server_enabled.png)

- **Aktivera lokal TAK-server** — startar den mTLS-server som bara lyssnar på loopback på port **8089** för ATAK-anslutningar från samma enhet. **Mesh till CoT-konverterare**, **TAK-meshkanal**, **Exportera** och **Skapa nya certifikat** visas bara när servern är på.
- **Status** — under omkopplaren: *Av*, *Startar TAK-server*, *Lyssnar på 127.0.0.1:8089 — väntar på ATAK*, antalet lokala klientanslutningar, *TAK-servern körs inte* eller *Kunde inte starta TAK-servern. Stäng av och slå på igen för att försöka igen.* Om en klient nekas för att dess certifikat inte hör till den här installationen visas en varning under statusen. Exportera datapaketet igen och importera det i ATAK.
- **Mesh till CoT-konverterare** — av som standard. När servern körs skapar den en CoT-kontakt för varje nod i din
  noddatabas, så att vanliga mesh-noder visas som kontakter på ATAK-kartan. **Det är detta som ersatte den gamla
  pluginens synlighet för noder** — utan det visas bara noder med TAK-roll. När den anslutna
  noden kör firmware äldre än 2.8.0 och omkopplaren är på, visas en notis under den
  som säger att endast position och
  chattmeddelanden överförs till ATAK.
- **TAK-meshkanal** — väljer vilken mesh-kanal utgående TAK-trafik skickas på (standard: primärkanalen, index 0). Inkommande TAK-trafik tas emot från alla kanaler. Motsvarar inställningen på iOS och i den gamla ATAK-pluginen.
- **Exportera TAK-datapaket** — skapar ett `.zip`-datapaket som ATAK kan importera för att ansluta till den här servern. Delningsikonen i det övre fältet gör samma sak. Certifikaten i paketet är unika för den här installationen.
- **Skapa nya certifikat** — utfärdar en ny identitet för server och klient efter bekräftelse. Alla paket du exporterat tidigare slutar fungera, så exportera dem igen och importera dem på nytt i ATAK.
## TAK-roller

Noder som är konfigurerade med TAK-relaterade roller beter sig annorlunda än vanliga klienter:

| Roll | Beskrivning |
|------|-------------|
| **TAK** | För en nod som är parkopplad med en ATAK-enhet. Stänger av många rutinmässiga sändningar för att gynna strömmen av CoT-paket. |
| **TAK Tracker** | Sänder TAK PLI automatiskt, med det intervall som är inställt i positionskonfigurationen, och stänger av många rutinmässiga sändningar. Passar för obevakade positionsfyrar, till exempel fordon och utrustning. |

> 💡 **Tips:** Använd **TAK Tracker** för enheter som bara behöver rapportera position (till exempel en nod monterad i ett fordon). Använd **TAK** för enheter där användarna aktivt deltar i TAK-verksamhet.

### CoT (Cursor on Target)-format

TAK-meddelanden använder XML-formatet Cursor on Target — en militär standard för delning av situationsmedvetenhet. MT_SW omvandlar sina interna protobuf-meddelanden till CoT-format när de överförs till TAK-system, så ingen manuell formatomvandling behövs.

## Wire-format (V1 / V2)

MT_SW stöder två TAK-wire-format. Vilket som används väljs automatiskt utifrån den anslutna nodens firmware — ingen manuell konfiguration behövs:

| Format | Kompatibilitet | Funktioner |
|--------|--------------|----------|
| V1 (äldre) | Firmware 2.7.x och äldre | Ren protobuf-kodning på port 72. Stöder positionsdelning (PLI) och chatt (GeoChat) endast — former, markeringar, rutter och andra typade CoT-händelser släpps |
| V2 (nuvarande) | Firmware 2.8.0+ | Kompakt, zstd-komprimerad kodning på port 78. Lägger till former, markeringar, rutter, flygplan, casevac, nödsituation och uppgifts-CoT-typer ovanpå allt som V1 stöder |

En nod vidarebefordrar fortfarande äldre V1-paket från äldre noder även när den själv kör V2, så att mesh-nät med blandad firmware fortsätter att fungera.

## Användning med ATAK

När det är konfigurerat:
- visas mesh-noder som markeringar på ATAK-kartan med anropsnamn
- chattmeddelanden kan överföras mellan mesh- och TAK-nätverk
- positionsuppdateringar flödar åt båda hållen mellan MT_SW och TAK
- TAK Tracker-noder sänder PLI automatiskt — deras positioner visas på ATAK-kartor utan någon konfiguration på ATAK-sidan
- På Android sparas även rutter som tas emot från mesh som ett datapaket (`.zip`) i **Hämtade filer**. Du importerar det i ATAK för att lägga till rutten. En rutt som avsändaren behövde förkorta sparas med ”(incomplete)” i namnet, och en rutt med en punkt utanför giltiga koordinater eller med fler än 64 punkter sparas inte. En uppdatering av samma rutt skriver över dess fil i stället för att skapa en kopia. Efter att appen har installerats om sparar första uppdateringen av en rutt en kopia med nytt namn, och senare uppdateringar skriver över den. På Android 9 och äldre hamnar filen i appens egen mapp under `Android/data` i stället. Skrivbordsappen sparar inga ruttfiler

> ℹ️ **Obs:** TAK-integrationen kräver särskilda nodroller. Vanliga klientnoder deltar inte automatiskt i TAK-verksamhet, men med **Mesh till CoT-konverterare** påslagen visas de ändå på ATAK-kartan som kontakter.

## Felsökning

| Problem | Orsak | Lösning |
|---------|-------|---------|
| Noden visas inte på ATAK-kartan | Fel inställning för Enhetsroll, eller Mesh till CoT-konverterare av | Sätt nodens **Enhetsroll** till TAK eller TAK Tracker. För att vanliga noder (utan TAK-roll) ska visas, slå även på **Mesh till CoT-konverterare** under **Inställningar → Avancerat → TAK-server** |
| Positionsuppdateringarna är gamla | GPS-fixen har gått förlorad eller intervallet är för långt | Kontrollera GPS-status. Minska intervallet för positionssändning i positionskonfigurationen |
| ATAK visar "frånkopplad" | Den lokala TAK-servern är av, eller ATAK pekar någon annanstans | Kontrollera att **Aktivera lokal TAK-server** är på och att ATAK ansluter till `127.0.0.1:8089`. Importera det exporterade datapaketet igen om du är osäker |
| Former, markeringar eller rutter överförs inte | Den sändande noden kör äldre V1 (firmware 2.7.x eller äldre) | Uppdatera den sändande nodens firmware till 2.8.0+ för V2-wire-formatet |
| CoT-data flödar inte | Fel kanal | Alla TAK-noder måste vara på samma kanal med matchande kryptering |

## Säkerhetsaspekter

> 🔒 **Integritet:** TAK-data delar din position och ditt anropsnamn. TAK-modulen följer samma kanalkryptering
> som andra mesh-meddelanden. I känsliga miljöer
> ska du använda en kanal med en icke-standardnyckel.

## Relaterade ämnen

- [Inställningar — moduler och administration](settings-module-admin) — konfiguration av TAK-modulen
- [Noder](nodes) — TAK- och TAK Tracker-roller i nodlistan
- [Karta och vägpunkter](map-and-waypoints) — nodernas positioner på kartan
