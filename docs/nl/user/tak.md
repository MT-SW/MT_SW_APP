---
title: TAK-integratie
parent: Gebruikershandleiding
nav_order: 10
last_updated: 2026-11-15
description: Werk samen met ATAK en WinTAK — delen van CoT-positie, TAK-rollen en plugininstelling.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-integratie

MT_SW integreert met het Team Awareness Kit (TAK)-ecosysteem, zodat mesh-nodes kunnen samenwerken met TAK-apps zoals ATAK en WinTAK.

## Overzicht

De TAK-module laat mesh-nodes:
- Positiegegevens delen in het TAK-compatibele CoT-formaat (Cursor on Target)
- Verschijnen als teamleden op TAK-kaartweergaven
- Berichten voor PLI (Position Location Information) van TAK ontvangen

## Instellen

### Vereisten

- ATAK (Android Team Awareness Kit), iTAK of WinTAK geïnstalleerd

- De **apparaatrol** van je node (Apparaatconfiguratie) ingesteld op **TAK** of **TAK-tracker** — dit
is wat de TAK-module uberhaupt in de moduleconfiguratie laat verschijnen
- Firmware
2.8.0 of nieuwer op de node. Oudere firmware accepteert een TAK-configuratieschrijfactie
maar slaat die nooit op, dus de app verbergt het TAK-moduleonderdeel hieronder
onder die versie, zelfs als de rol goed is ingesteld. Zie [Firmware-updates](firmware)

> ⚠️ **Waarschuwing:** De **oude ATAK-plugin** maakt geen deel meer uit van dit pad en kan niet werken. Hij
> koppelde via de cross-process AIDL-API, die in app 2.8.0 is verwijderd; de meshservice draait alleen binnen het
> proces zelf. Installeer hem niet. Interoperabiliteit loopt via de eigen lokale TAK-server van de app plus de
> Mesh-naar-CoT-converter, beide beschreven in de volgende secties, met standaard ATAK op dezelfde telefoon of WinTAK op dezelfde computer.

### Configuratie

Ga naar **Instellingen → Moduleconfiguratie → TAK (ATAK)**. De eigen instellingen van de module zijn
je TAK-identiteit — er is hier geen aparte aanzetschakelaar, omdat de instelling **Apparaatrol** in
Apparaatconfiguratie is wat TAK aanzet. Je node zendt deze identiteit uit, die op TAK-kaarten verschijnt.

| Instelling | Beschrijving | Standaard |
|---------|-------------|---------|
| Rol | Je operationele rol binnen het team: Teamlid, Teamleider, HQ, Sluipschutter, Medic, Forward Observer, RTO of K9 | Standaard (Teamlid) |
| Team | Je teamkleur op de TAK-kaart, een van de 14 standaard TAK-teamkleuren zoals Blauw, Rood, Cyaan of Groen | Standaard (Cyaan) |

Je TAK-roepnaam is geen aparte instelling. De firmware gebruikt de lange naam van je node.

Teamkleuren zijn de standaard TAK-teamkleuren, dus stem met je TAK-team af om consistente teamindelingen te gebruiken.

### Lokale TAK-server

De app kan ook een **lokale TAK-server** draaien, zodat ATAK op **dezelfde telefoon**, WinTAK op dezelfde computer waarop de desktop-app draait, of ATAK/iTAK op dezelfde iPhone of iPad rechtstreeks kan verbinden zonder een externe TAK-server. De server bindt alleen aan localhost (`127.0.0.1:8089`) en gebruikt TLS met wederzijdse certificaatauthenticatie (mTLS), dus hij is niet bereikbaar vanaf andere apparaten op het netwerk.

Open **Instellingen → Geavanceerd → TAK-server**. Dit zijn app-instellingen die op deze telefoon worden opgeslagen, en daarom staan ze naast **Firmware-update** en **Foutopsporingspaneel** in plaats van onder de TAK-moduleconfiguratie — en daarom hebben ze geen TAK-rol nodig en ook geen firmware 2.8.0. Op Android 17 en nieuwer vraagt het aanzetten van de server om de toestemming voor het lokale netwerk die hij nodig heeft om zijn socket te openen, en legt eerst uit waarom als je die één keer hebt geweigerd. Als Android niet meer vraagt, zet de app de server weer uit en biedt aan de app-instellingen te openen:

![Instellingen van de lokale TAK-server met schakelaar en exportoptie](../../assets/screenshots/tak_server_enabled.png)

- **Lokale TAK-server inschakelen** — start de alleen-loopback mTLS-server op poort **8089** voor ATAK-verbindingen vanaf hetzelfde apparaat. **Mesh-naar-CoT-converter**, **TAK-meshkanaal**, **Exporteren** en **Certificaten opnieuw genereren** verschijnen
alleen zolang hij aan staat.
- **Status** — onder de schakelaar: *Uit*, *TAK-server wordt gestart*, *Luistert op 127.0.0.1:8089 — wacht op ATAK*, het aantal lokale clientverbindingen,
*TAK-server draait niet*, of *TAK-server kan niet starten. Zet hem uit en weer aan om opnieuw te proberen.* Als een client wordt geweigerd omdat zijn
certificaat niet bij deze installatie hoort, verschijnt er een waarschuwing onder de status; exporteer het datapakket opnieuw en importeer het in ATAK.
- **Mesh-naar-CoT-converter** —
standaard uit. Met de server   draaiend maakt dit voor elke node in je nodedatabase een CoT-contact aan, zodat gewone mesh-nodes als contacten op de
ATAK-kaart verschijnen. **Dit verving de node-zichtbaarheid van de oude plugin** — zonder dit zie je alleen TAK-rolnodes. Wanneer de verbonden node firmware ouder dan 2.8.0
draait en de schakelaar aan staat, staat er onder de schakelaar een melding dat alleen locatie- en chatberichten naar ATAK worden overgebracht.
- **TAK-meshkanaal** — kiest
op welk meshkanaal uitgaand TAK-verkeer wordt verstuurd (standaard: het primaire kanaal, index 0). Inkomend TAK-verkeer wordt van elk kanaal geaccepteerd. Komt overeen met de gelijkwaardige
instelling op iOS en in de oude ATAK-plugin.
- **TAK-datapakket exporteren** — maakt een `.zip`-datapakket dat ATAK kan importeren om met deze server te verbinden.
Het deelpictogram in de bovenbalk doet hetzelfde. De certificaten in het pakket zijn uniek voor deze installatie.
- **Certificaten opnieuw genereren** — geeft na bevestiging een
nieuwe server- en clientidentiteit uit. Elk pakket dat je eerder hebt geëxporteerd, werkt niet meer, dus exporteer het opnieuw en importeer het opnieuw in ATAK.
## TAK-rollen

Nodes met TAK-gerelateerde rollen gedragen zich anders dan standaardclients:

| Rol | Beschrijving |
|------|-------------|
| **TAK** | Voor een node die gekoppeld is aan een ATAK-apparaat. Schakelt veel routine-uitzendingen uit ten gunste van de CoT-pakketstroom. |
| **TAK-tracker** | Zendt TAK-PLI automatisch uit, met het interval dat is ingesteld in de positieconfiguratie, en schakelt veel routine-uitzendingen uit. Geschikt voor onbemande positiezenders zoals voertuigen en apparatuur. |

> 💡 **Tip:** Gebruik **TAK-tracker** voor apparaten die alleen hun positie hoeven te melden (bijvoorbeeld een node in een voertuig). Gebruik **TAK** voor apparaten waarop gebruikers actief meedoen aan TAK-operaties.

### CoT (Cursor on Target)-formaat

TAK-berichten gebruiken het Cursor on Target XML-formaat — een militaire standaard voor het delen van situatiebewustzijnsgegevens. MT_SW zet zijn interne protobuf-berichten om naar CoT-formaat wanneer het naar TAK-systemen overbrugt, dus er is geen handmatige formaatconversie nodig.

## Wire-formaat (V1 / V2)

MT_SW ondersteunt twee TAK-wire-formaten, die automatisch worden gekozen op basis van de firmware van de verbonden node — geen handmatige configuratie nodig:

| Formaat | Compatibiliteit | Functies |
|--------|--------------|----------|
| V1 (oud) | Firmware 2.7.x en ouder | Kale protobuf-codering op poort 72. Ondersteunt alleen positiedeling (PLI) en chat (GeoChat) — vormen, markeringen, routes en andere getypte CoT-gebeurtenissen worden weggelaten |
| V2 (huidig) | Firmware 2.8.0+ | Compacte, zstd-gecomprimeerde codering op poort 78. Voegt vormen, markeringen, routes, vliegtuigen, casevac-, noodgeval- en taak-CoT-typen toe bovenop alles wat V1 ondersteunt |

Een node stuurt oude V1-pakketten van oudere nodes nog steeds door, zelfs terwijl hij zelf V2 draait, dus meshes met gemengde firmware blijven werken.

## Gebruik met ATAK

Zodra het is ingesteld:
- verschijnen mesh-nodes als markeringen op de ATAK-kaart met roepnaamlabels
- kunnen chatberichten tussen mesh- en TAK-netwerken worden overgebracht
- stromen positie-updates in beide richtingen tussen MT_SW en TAK
- zenden TAK-tracker-nodes PLI automatisch uit — hun posities verschijnen op ATAK-kaarten zonder configuratie aan de ATAK-kant
- Op Android worden routes die uit het mesh zijn ontvangen ook opgeslagen als datapakket (`.zip`) in **Downloads**; importeer het in ATAK om de route toe te voegen. Een route die de afzender moest inkorten, wordt opgeslagen met „(incomplete)” in de naam, en een route met een waypoint buiten geldige coördinaten of met meer dan 64 waypoints wordt niet opgeslagen. Een update van dezelfde route overschrijft zijn bestand in plaats van een kopie toe te voegen. Nadat de app opnieuw is geïnstalleerd, slaat de eerste update van een route één hernoemde kopie op, en daarna overschrijven latere updates die. Op Android 9 en ouder komt het bestand in plaats daarvan in de eigen map van de app onder `Android/data`. De desktop-app slaat geen routebestanden op

> ℹ️ **Opmerking:** TAK-integratie vereist specifieke noderollen. Standaard clientnodes doen niet automatisch mee aan TAK-operaties — hoewel ze met de **Mesh-naar-CoT-converter** ingeschakeld toch als contacten op de ATAK-kaart verschijnen.

## Problemen oplossen

| Probleem | Oorzaak | Oplossing |
|---------|---------|-----------|
| Node verschijnt niet op de ATAK-kaart | Verkeerde apparaatrolinstelling, of Mesh-naar-CoT-converter uit | Zet de **apparaatrol** van de node op TAK of TAK-tracker. Om gewone (niet-TAK-rol) nodes te laten verschijnen, zet je ook **Mesh-naar-CoT-converter** aan onder **Instellingen → Geavanceerd → TAK-server** |
| Positie-updates zijn verouderd | GPS-fix verloren of interval te lang | Controleer de GPS-status; verlaag het uitzendinterval van de positie in de positieconfiguratie |
| ATAK toont "verbroken" | De lokale TAK-server staat uit, of ATAK wijst ergens anders naar | Controleer of **Lokale TAK-server inschakelen** aan staat, en of ATAK verbindt met `127.0.0.1:8089` — importeer het geëxporteerde datapakket opnieuw als je het niet zeker weet |
| Vormen, markeringen of routes worden niet overgebracht | Verzendende node draait op oud V1 (firmware 2.7.x of ouder) | Werk de firmware van de verzendende node bij naar 2.8.0+ voor het V2-wire-formaat |
| CoT-gegevens stromen niet | Kanaal komt niet overeen | Alle TAK-nodes moeten op hetzelfde kanaal zitten met dezelfde versleuteling |

## Beveiligingsoverwegingen

> 🔒 **Privacy:** TAK-gegevens delen je positie en roepnaaminformatie. De TAK-module respecteert
> dezelfde kanaalversleuteling als andere mesh-berichten — gebruik in gevoelige omgevingen een
> kanaal met een niet-standaardsleutel.

## Gerelateerde onderwerpen

- [Instellingen — Modules & beheer](settings-module-admin) — TAK-moduleconfiguratie
- [Nodes](nodes) — TAK- en TAK-tracker-rollen in de nodelijst
- [Kaart & waypoints](map-and-waypoints) — nodeposities op de kaart
