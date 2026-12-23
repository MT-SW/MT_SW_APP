---
title: Meldingen
parent: Gebruikershandleiding
nav_order: 18
last_updated: 2026-12-22
description: Waarvoor elke MT_SW-melding dient, hoe je het ene soort stil zet zonder de andere, en wat je kunt doen vanuit een berichtmelding of een horloge.
aliases:
  - notifications
  - notification-channels
  - wear-os
  - smartwatch
---

# Meldingen

MT_SW toont een melding wanneer er op het mesh iets is dat jouw aandacht vraagt terwijl de app buiten zicht is: een bericht, een nieuwe node, een lage batterij of een mededeling van je node. Elk soort is een eigen Android-meldingscategorie, zodat je het ene kunt dempen en de rest kunt houden.

## Meldingscategorieën

Om de categorieën te zien, tik je in **Instellingen** in de sectie **Informatie** op **App-meldingen**. Dat opent de meldingsinstellingen van Android voor MT_SW, waar de categorieën in drie groepen staan.

Op iPhone/iPad heet deze rij **Meldingen (in iPhone-instellingen)** en opent hij de app-pagina in de iPhone-instellingen. Die bevat de systeemmeldingsinstellingen (geluid, banners, badge, vergrendelscherm) en de schakelaars voor welke gebeurtenissen een melding tonen: direct bericht, nieuwe nodes, lage batterij, reacties, waypoints en het geluid terwijl de app open is. Een wijziging in de iPhone-instellingen werkt meteen, en wijzigingen die de app zelf doet (bijvoorbeeld het automatisch uitschakelen van meldingen voor nieuwe nodes bij een evenement) zijn daar zichtbaar.

| Groep | Categorie | Verstuurd voor | Tikken opent |
|---|---|---|---|
| Berichten | Meldingen voor directe berichten | Een bericht dat rechtstreeks naar jou is gestuurd | Het gesprek |
| Berichten | Meldingen voor uitzendberichten | Een bericht op een van je kanalen | Het kanaal |
| Berichten | Reactiemeldingen | Een emojireactie op een bericht in een van je gesprekken | Het gesprek |
| Berichten | Waypointmeldingen | Een waypoint dat op het mesh is gedeeld, of een geofence-overschrijding | Het waypoint op de kaart |
| Berichten | Alarmmeldingen | Een kritieke waarschuwing van een node | Het gesprek |
| Mesh | Meldingen voor nieuwe nodes | Een node die voor het eerst wordt gehoord | De details van de node, of de nodelijst als er meerdere nieuw zijn |
| Mesh | Nodebewaking | Een node die langer stil is dan ingesteld in de bewaking | De details van de node |
| Mesh | Meshuitnodigingen | Een uitnodiging om je bij een nabij mesh aan te sluiten | Lokale meshontdekking |
| Mesh | Meldingen voor lage batterij (favoriete nodes) | De batterij van een favoriete node raakt bijna leeg | De details van de node |
| Apparaat | Servicemeldingen | De verbinding met je node terwijl de app op de achtergrond draait | De app |
| Apparaat | Meldingen voor lage batterij | De batterij van je node raakt bijna leeg | De details van de node |
| Apparaat | Radiomeldingen | Mededelingen van je node, zoals verzoeken om sleutelverificatie en beveiligingswaarschuwingen | De app |
| Apparaat | Update- en verbindingsmeldingen | Een firmware-update voor je node, of een probleem bij het opnieuw verbinden ermee | Firmware-update, of Verbindingen |

Standaard verschijnen directe berichten, alarmen en mededelingen van je node in beeld, verschijnen meshuitnodigingen en de servicemelding zonder geluid, en maken de rest geluid. Android onthoudt wat je bij een categorie wijzigt, en de app kan dat niet terugzetten.

Alarmmeldingen spelen een alarmgeluid af. Wil je dat ze ook door Niet storen heen komen, open dan de categorie en sta toe dat ze Niet storen overschrijven; dat is de stap die [Aan de slag](onboarding#recht-voor-kritieke-waarschuwingen) tijdens de installatie aanbiedt.

Nieuwe nodes delen één melding, die ze telt en de vijf nieuwste toont. Die meldt zich hooguit één keer per 15 minuten en wordt daartussen zonder geluid bijgewerkt.

De servicemelding blijft in het meldingenpaneel staan zolang MT_SW op de achtergrond verbonden is. Ze toont de verbindingsstatus, en ook de voortgang terwijl een firmware-update of een presetscan draait. Op Android 16 en nieuwer kun je haar omzetten in een [adaptieve melding](connections#adaptieve-meldingen) die je mesh of één node in de statusbalk toont.

Op een tv koppelt de app zich los van je node zodra je hem verlaat, nadat een firmware-update of presetscan is afgerond, en maakt weer verbinding wanneer je de app opnieuw opent.

> ℹ️ **Opmerking:** De desktopapp heeft geen meldingscategorieën. Hij schakelt meldingen in via zijn eigen instellingen, beschreven in [Meldingsvoorkeuren](desktop#voorkeuren-voor-meldingen).

## Wanneer een bericht je meldt

Eén melding verzamelt de recente berichten van elk gesprek. Of een nieuw bericht eraan wordt toegevoegd, hangt af van waar je bent:

- **Je leest dat gesprek:** er wordt niets getoond, omdat het bericht al op het scherm staat.
- **In de app, op een ander scherm:** de melding wordt bijgewerkt zonder geluid.
- **Elders:** de melding wordt bijgewerkt en waarschuwt je zoals de categorie is ingesteld.

Een gesprek of kanaal dempen stopt de meldingen ervan, behalve voor een bericht dat je noemt. Een node dempen stopt de meldingen ervan, zelfs wanneer die je noemt. Hoe je dempt, staat in [Berichten & kanalen](messages-and-channels). Een kritieke waarschuwing waarschuwt je nog steeds terwijl je het gesprek ervan leest; alleen dempen zwijgt haar. Een kanaal dat op de radio is gedempt, is ook op de telefoon stil, behalve voor een kritieke waarschuwing of een bericht dat je noemt.

## Acties vanuit een melding

Een berichtmelding heeft drie acties:

- **Antwoorden** stuurt een bericht naar dat gesprek zonder de app te openen. De melding wordt daarna bijgewerkt en toont je antwoord.
- **Als gelezen markeren** wist het aantal ongelezen berichten van het gesprek en verwijdert de melding.
- **👍** reageert op het nieuwste bericht met een duim omhoog.

Op Android 11 en nieuwer kan een berichtmelding ook openen als een zwevende bubbel, beschreven in [Gespreksbubbels](messages-and-channels#gespreksbubbels).

## Op een horloge

Een Wear OS-horloge dat met je telefoon is gekoppeld, toont elke MT_SW-melding behalve de servicemelding, die Android op de telefoon houdt omdat die nooit verdwijnt. Een berichtmelding behoudt haar acties op het horloge, en **Antwoorden** daar kan voorgestelde antwoorden aanbieden. De eigen meldingsinstellingen van het horloge bepalen of MT_SW er op verschijnt.

## Testmeldingen

In de instellingen (desktop en telefoon) zijn drie testknoppen: "Testalarm (SOS)", "Testmededeling van de radio" en "Testmelding nieuwe node". Ze tonen meteen hoe die meldingen eruitzien en of ze wel aankomen, zonder op een echte gebeurtenis te wachten. Een soort dat in de instellingen is uitgeschakeld, komt ook niet als test aan. De testmelding van de nodebewaking staat in de details van de node.

## Gerelateerde onderwerpen

- [Berichten & kanalen](messages-and-channels) — gesprekken en nodes dempen, bubbels en berichtstatussen
- [Aan de slag](onboarding) — de stappen voor meldingen en alarmen tijdens de installatie
- [Firmware-updates](firmware) — het scherm dat een updatemelding opent
- [Lokale meshontdekking](discovery) — wat een meshuitnodiging aanbiedt
