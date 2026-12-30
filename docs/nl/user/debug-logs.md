---
title: Foutopsporingslogboeken
parent: Gebruikershandleiding
nav_order: 22
last_updated: 2026-12-27
description: Bekijk en exporteer de eigen foutopsporingslogboeken van de app binnen de app, en voeg een opname toe aan een foutmelding om fouten te onderzoeken — zonder adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Foutopsporingslogboeken

Wanneer iets niet goed werkt, zijn de foutopsporingslogboeken van de app het nuttigste wat je aan een foutmelding kunt toevoegen. MT_SW kan ze **voor je verzamelen, binnen de app** — je hebt geen `adb` of desktop-hulpmiddelen nodig om ze te verzamelen.

Open het **Foutopsporingspaneel** via **Instellingen → Geavanceerd → Foutopsporingspaneel**.

Meld je een probleem, exporteer dan je logboeken (zie [Exporteren](#exporteren)) en voeg het `.txt`-bestand toe aan je melding: meld MT_SW-fouten via **Instellingen → Fout of idee melden** (onze Discord, groepen en het mesh); alleen als de fout ook in de originele app voorkomt, kun je hem melden op de [issuetracker van Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Een logopname die het moment van het probleem omvat, maakt van "het werkt niet" iets waarmee een ontwikkelaar echt aan de slag kan.

## De drie tabbladen

Het foutopsporingspaneel heeft vier tabbladen (**Apparaatlogboeken** is een MT_SW-toevoeging):

- **Pakketten** — het gedecodeerde meshverkeer dat je node heeft verstuurd en ontvangen (berichten op protocolniveau). Nuttig om mesh- en routeringsgedrag te diagnosticeren.
- **App-logboeken** — het eigen diagnostische logboek van de app (Android *logcat*), inclusief waarschuwingen, fouten en stacktraces van de app zelf. Dit is meestal wat een foutmelding nodig heeft.
- **Apparaatlogboeken** — live logboeken die de radio zelf verstuurt (hetzelfde als op zijn seriële poort), met zoeken, kleuren per niveau en exporteren. Schakel eerst "Foutopsporingslogboeken" in bij de beveiligingsinstellingen van het apparaat. Via Bluetooth werkt het met elke firmware; via wifi en USB alleen met MT_SW-firmware.
- **Spiegel** — een live beeld van het scherm van de verbonden node met afstandsbediening; zie [Spiegel](#spiegel).

De tabbladen **Pakketten** en **App-logboeken** hebben elk hun eigen exportknop en maken elk een eigen bestand, zodat je pakt wat relevant is — of beide.

## Pakketten bekijken

Het tabblad **Packets** toont elk gelogd pakket; tik erop om het uit te klappen, inclusief de gedecodeerde inhoud als die er is. Onder het type toont een item hoe de radio verbonden was (**Bluetooth**, **Network**, **Serial** of **Demo Mode**) en wanneer die verbinding begon, en **Replayed by the radio** bij een pakket dat de radio hoorde voordat de app verbond. Items die door een versie vóór 2.8.7 zijn gelogd, tonen dit niet.

- **Zoeken** — typ in **Zoeken in logboeken…** om treffers te markeren, en wissel ertussen met de pijltjes.
- **Filters** — voeg je eigen tekstfilters toe, of kies uit **Vooraf ingestelde filters**: je eigen node-ID, het broadcastadres `!ffffffff`, `decoded`, de datum van vandaag, en elke poortnaam. De schakelaar voor overeenkomst wisselt tussen treffers op elk filter of op alle filters.
- **Settings** (Instellingen) — het tandwielpictogram toont **Packet log** (Pakketlogboek): van één uur tot een jaar, **Keep forever** (Altijd bewaren) of **Don't store** (Niet opslaan). Dat verwijdert, na bevestiging, de opgeslagen pakketten van elke radio en slaat geen nieuwe op. Een periode opnieuw kiezen zet het logboek weer aan. Nodegrafieken, positiesporen en traceroutes worden uit dit logboek gemaakt.
- **Clear Logs** (Logs wissen) — het prullenbakpictogram verwijdert, na bevestiging, de opgeslagen pakketten van elke radio. Nieuwe pakketten worden nog steeds opgeslagen.

In de Android- en desktopapp heeft elke radio een eigen pakketlogboek. **Clear Logs** en **Don't store** wissen ze allemaal. Een kortere periode geldt meteen voor de radio die je gebruikt, en voor het logboek van een andere radio binnen ongeveer een uur na het overschakelen ernaar.

## App-logboeken bekijken

Het tabblad **App-logboeken** toont de meest recente logregels van **alleen deze app** — nooit van andere apps op je telefoon.

- **Zoeken** — typ in het zoekveld om de regels te filteren op overeenkomst.
- **Niveaufilter** — de chips **V / D / I / W / E** schakelen de niveaus Verbose, Debug, Info, Waarschuwing en Fout aan en uit. Tik op een niveau om het te verbergen; tik opnieuw om het terug te zetten. Fatale regels worden altijd getoond.
- **Vernieuwen** — het vernieuwpictogram leest de nieuwste logboeken opnieuw in.

Fout- en waarschuwingsregels zijn gekleurd, zodat problemen opvallen.

## Spiegel

Het tabblad **Spiegel** toont het scherm van de verbonden node. Er staat **Niet verbonden met een apparaat.** zonder verbinding, en **Schermspiegeling vereist nieuwere firmware** wanneer de node geen scherm meldt; de D-pad stuurt dan nog steeds toetsen.

- **Spiegel uit / Spiegelen** — de schakelaar streamt het scherm voortdurend, en **Vernieuwen** haalt één beeld op. Gebruik bij een e-inktscherm liever **Vernieuwen**, omdat het scherm traag wordt bijgewerkt.
- **D-pad** — pijltjestoetsen, **OK** en **Terug** drukken op de knoppen van de node.
- **Toetsenbord** — de chip **Toetsenbord** vangt toetsen op: pijltjes navigeren, Enter is OK, Esc is terug, en getypte tekst komt bij de node aan. Op een node zonder touchpaneel schakelt tikken op het gespiegelde scherm dat ook om. Op een node met touch stuurt een tik of ingedrukt houden op het beeld een aanraking, en een veeg stuurt één richting.

Spiegelen stopt zodra je het tabblad verlaat, en de bediening is uit op een beheerde node.

Spiegelen vereist firmware nieuwer dan 2.8.2 op een node die BaseUI draait. InkHUD-nodes kunnen niet worden gespiegeld, en Meshtastic UI (MUI)-nodes alleen met firmware die met MUI-spiegeling is gebouwd, wat geen enkele release inschakelt, en alleen op boards die ook BaseUI kunnen draaien. Een MUI-node streamt naar één verbinding tegelijk, dus een tweede app krijgt geen beeld totdat de eerste stopt.

## Exporteren

Tik op het pictogram **downloaden** om de huidige logboeken naar een bestand op te slaan. De app toont eerst een waarschuwing over wat het bestand bevat — bevestig die, en kies daarna via de systeembestandskiezer waar het bestand heen gaat. Het bestand krijgt een tijdstempel in de naam (bijvoorbeeld `meshtastic_logcat_20260701_143312.txt`), zodat herhaalde exports elkaar nooit overschrijven. Dezelfde waarschuwing geldt voor de export van het tabblad **Pakketten**. Na de waarschuwing vraagt de app naar het formaat: tekst of JSON (dezelfde gegevens, zonder sleutels en wachtwoorden, in een gestructureerde vorm), voor de pakketlogboeken, de apparaatlogboeken en de logcat.

Een groot pakketlogboek duurt even om op te slaan. Als een export van **Packets** halverwege stopt, eindigt het bestand met **Export stopped early: older entries are missing** (Export vroeg gestopt: oudere items ontbreken). Exporteer opnieuw om het hele logboek te krijgen.

Voeg dat bestand toe aan je melding (zie hierboven waar je hem naartoe stuurt).

> 🔒 **Privacy:** Exports **maken automatisch onleesbaar** wat privé is: privésleutels, beheersleutels, sessiewachtwoorden en kanaal-PSK's, en ze onderdrukken ruwe pakketbytes. Al het andere blijft — het bestand kan je berichttekst, precieze locaties en nodegegevens bevatten. Lees het voordat je het openbaar deelt, en deel het privé als je twijfelt.

## Desktop

De desktopapp heeft geen systeem-logcat, dus het tabblad **App-logboeken** toont in plaats daarvan de eigen opgevangen loguitvoer van de app. Zoeken, filteren en exporteren werken hetzelfde. Releasebuilds leggen Info-, Waarschuwing- en Fout-regels vast; Verbose- en Debug-regels verschijnen alleen in ontwikkelbuilds.

## Gerelateerde onderwerpen

- [Hulp & documentatie in de app](help-and-docs) — deze documentatie offline lezen in de app
- [Verbindingen](connections) — als het probleem al bij het verbinden met je node begint
