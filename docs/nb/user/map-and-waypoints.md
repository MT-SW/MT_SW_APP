---
title: Kart og veipunkter
parent: Brukerveiledning
nav_order: 6
last_updated: 2026-12-22
description: Vis nodeposisjoner på kartet, lag og del veipunkter, administrer kartlag, Site Planner og signalmålinger, og kontroller posisjonsdeling og personvern.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Kart og veipunkter

Kartskjermen viser de geografiske posisjonene til nodene i mesh-nettet ditt, sammen med delte veipunkter.

I nettappen kjører kartet, nodekartene, sporene, traceroute-kartet og oppdagelseskartet på MapLibre, og [Site Planner](#site-planner) og [kartlag](#kartlag) fungerer der også. Importerte filer og dekningsestimater varer til du laster inn siden på nytt eller lukker nettleserfanen, og `.kmz`-filer kan ikke importeres. Frakoblede kart og terrengnedlastinger finnes bare i Android- og skrivebordsappene.

## Kartvisning

Kartet viser:
- **Nodeposisjoner** — fargede markører for hver node som rapporterer posisjon
- **Veipunkter** — delte interessepunkter
- **Din posisjon** — din nåværende GPS-posisjon

### Nodemarkører

Hver node som rapporterer en posisjon vises som en **nodebrikke** med nodens korte navn. Brikken får nodens egen identitetsfarge (en stabil farge avledet fra nodenummeret) — den samme brikken som i nodelisten, så en node ser lik ut overalt. Markørfargen viser **ikke** om noden er på eller av nett. Når en nodes posisjon oppdateres live, pulserer markøren kort. Trykk på en brikke for å åpne nodens detaljer.

### Kartkontroller

- **Zoom** — klyp eller bruk knappene +/-
- **Panorering** — dra for å utforske
- **Midtstill** — trykk på posisjonsknappen for å følge din posisjon
- **Nodetrykk** — trykk på en nodemarkør for å se detaljene

Den flytende verktøylinjen gir raskt tilgang til kompasset, velgerne for karttype og lag, nodefiltre, Site Planner og posisjonssporing. Trykk på kompasset for å rette kartet mot nord, eller trykk på posisjonsknappen for å følge din nåværende posisjon. Mens kartet følger deg, slår kompasset i stedet retningslåsen av og på, slik at kartet roterer med telefonen. På **Google Play**-versjoner kommer en oppdateringsknapp med når et nettverkslag vises; på **FOSS** og **skrivebord** oppdaterer du et nettverkslag fra sin egen rad i lagarket i stedet.

![Flytende verktøylinje på kartet med kompass, filter, oppdatering og posisjonskontroller](../../assets/screenshots/map_controls_overlay.png)

### Filtrere kartet

Trykk på filterknappen i den flytende verktøylinjen for å åpne **Filtrer kart**. **Vis** styrer hva som tegnes: **Bare favoritter**, **Vis veipunkter**, **Vis presisjonssirkler**, og en glidebryter som skjuler noder du ikke har hørt fra på en stund. **Noderoller** er en brikke per enhetsrolle, pluss **Alle** for å vise hver rolle; en valgt brikke betyr at rollen vises. **Noder** snevrer utvalget ytterligere inn med **Skjul noder som er av nett**, **Vis bare direkte noder**, **Bare signerte**, **Bare kryptert**, **Ekskluder MQTT**, **Vis ignorerte noder** og **Inkluder ukjente** — de samme reglene som for nodelistens [filterbrytere](nodes).

En prikk på filterknappen betyr at minst ett filter skjuler noder — sjekk den før du konkluderer med at mesh-nettet er stille. Når du slår av **Vis veipunkter**, skjules alle veipunkter, også dine egne. **Vis ignorerte noder** legger dem til på kartet i stedet for å vise bare dem — i motsetning til **Vis bare ignorerte noder** i nodelisten.

## Mesh-visning i AR

Mesh-visningen tegner noder og veipunkter over telefonens kamera, hver i retningen og på høyden der de står, med avstand og alderen på posisjonen. Den krever et bakkamera og en retningssensor, så den vises bare på Android-telefoner som har begge deler, i både Google Play- og FOSS-versjonene. Den finnes ikke på skrivebord. Når du åpner den, spør den først om kameratilgang og deretter om posisjon.

Trykk på knappen for mesh-visning (**Åpne mesh-visning**) blant kartknappene, ved siden av planleggeren, for å se hele mesh-nettet. Visningen åpnes først som **terrengpanorama**: horisonten rundt, sett fra der noden din står (posisjon og høyde), med nodene plassert mot den. Du endrer stedet med knappen «Fra»: noden din (standard), denne telefonen, en hvilken som helst annen node med posisjon, eller en posisjon du skriver inn selv. Antennehøyden beregnes som standard ut fra nodens høyde over havet («Fra node») og kan settes manuelt (2, 5, 10, 20 eller 30 m). Nodene tegnes som på kartet (en farget merkelapp med det korte navnet), med en **grønn** kant når de står over ryggen foran dem, og en **rød** når en rygg skjuler dem. Dra for å dreie visningen, velg terrengområdet (2, 5, 15, 25, 40, 80 eller 100 km; det laster bare terreng) og separat «Noder opptil» (25, 50, 100, 200, 500 eller 1000 km; 100 km som standard; noder utenfor terrengområdet tegnes fortsatt, og skjules bare av åser innenfor det lastede terrenget). Trykk på en node for å åpne detaljene. «Valg» setter høyden på antennene til nodene som vises, radiohorisont-faktoren (4/3, eller 1 for en ren geometrisk), synsfeltet (60°–360°), og om bare noder i sikte og navnene vises. Under «Valg» kan du også slå på **Bygninger** (av som standard): horisonten heves av bygningene i OpenStreetMap. Du laster dem ned én gang («Last ned bygninger», rundt den tilkoblede radioen: alle bygninger opptil 15 km, bare de høye — åtte etasjer eller 20 m og oppover — ved 25, 50 eller 100 km), og de leses fra enheten, så det er raskt å åpne panoramaet; «Slett lagrede bygninger» fjerner dem. Det er bare geometri: en node i sikte kan fortsatt være utenfor radiorekkevidde, og det avgjør linjeprofilen i planleggeren. Terrenget kommer fra samme kilde som planleggeren (du trenger internett), og metoden fra horisontvisningen i MeshRF (GPL-3.0). Kameraikonet øverst bytter til kameravisningen beskrevet nedenfor, og fra kameraet går du tilbake til panoramaet. Et spor eller en traceroute åpnes rett i kameravisningen. Visningen filtreres av de samme innstillingene i **Filtrer kart** som kartet. Nodelistens meny for trykk og hold, en nodes detaljside, dens kompassark, posisjonsloggen og et traceroute-kart åpner også visningen. Åpnet fra en node viser den bare den noden, pluss sporet eller ruten du kom fra. Panoramaet dreier seg med telefonen (knappen **Kompass**; et trykk på visningen slår kompasset av, så du kan se deg rundt for hånd). Knappen **Flytt** viser det samme kartet som hovedkartet (bakgrunnskart, zoom, noder som fargede merkelapper) med et kryss i midten: flytt det og slipp, så tegnes panoramaet på nytt fra det nye stedet, hvor som helst i området (**Tilbake til min node** gjenoppretter standardstedet). Bryteren **Bare favoritter** under «Valg» viser bare favorittnoder. Noder som ikke rapporterer en eksakt posisjon får **nøyaktighetssirkler**: en bakkesirkel på flyttekartet, en oval på størrelse med usikkerheten i panoramaet; slå dem av under «Valg». Området, antennehøydene, radiohorisont-faktoren og nodeområdet huskes. Visningen bruker de samme fargene som resten av appen. Under «Valg» finnes også **Frakoblet terreng**: knappen «Lagre terreng» lagrer terrenget rundt stedet du ser fra, på enheten, for hvert område opp til det som er valgt under «Hvor mye terreng skal lagres» (2, 5, 15, 25, 40, 80 eller 100 km; 100 km som standard). Det tar omtrent ti til noen titalls MB, og størrelsen vises. Det lagrede terrenget fungerer uten internett, og både panoramaet og linjeplanleggeren bruker det; «Slett lagret terreng» fjerner det. Utseendet på terrenget (glatte rygger, dalytåke, bergstruktur, skog, varmt lavt sollys) avhenger av innstillingen **Panorama-kvalitet** under «Flere valg»: _Automatisk_ (standard: starter på det beste og går ned av seg selv når bildet hakker), _Best_, _Veldig god_ eller _God_ (lett). Et manuelt valg slår av den automatiske modusen. Ryggene har en glassgradient med en lys kant; bergs- og skogstrukturen (korn og mørk skog i skråningene) slås på separat med innstillingen **Bergs- og skogstruktur** (av som standard).

- **Trykk** på en node for å åpne detaljsiden, eller på et veipunkt for å åpne informasjonen om det.
- **Trykk og hold** på en node eller et veipunkt for å finne det. Visningen sier hvor mye du skal dreie og vippe, telefonen tikker etter hvert som du nærmer deg, og den pulserer en gang når du er på målet.
- En node hvis posisjonsusikkerhet dekker din egen plass har ingen meningsfull retning, så den havner på radaren nederst i stedet. Pek telefonen ned for å forstørre radaren.
- Geografiske gjerder rundt veipunkter tegnes opp, og visningen sier fra når du er innenfor ett.
- [Signalmålingsøkter](#signalmåling) som vises på kartet, tegnes på bakken rundt deg, i samme farger, ut til omtrent 300 m. Mens en måling tas opp, sier visningen det med antall målinger, så du kan gå en rute og se dekningen fylles inn.

Når telefonens posisjon ikke har høyde, står mål på linje med deg, og visningen sier at høyden er omtrentlig. Uten kameratilgang, eller når telefonen er for varm, fortsetter visningen som et kompass.

## Veipunkter

Veipunkter er delte interessepunkter, synlige for alle i mesh-nettet ditt.

### Lage et veipunkt

Noden din må være tilkoblet — kartet ignorerer et trykk og hold når den ikke er det, fordi lagring av et veipunkt betyr at det kringkastes.

1. Trykk og hold på kartet der du vil ha det.
2. Skriv inn et navn og eventuelt en beskrivelse.
3. Velg et ikon/en emoji for veipunktet.
4. Trykk **Send** for å dele det med mesh-nettet.

Veipunkter kringkastes alltid til hele mesh-nettet på hovedkanalen. Til forskjell fra en melding kan et veipunkt ikke rettes mot én kanal eller sendes som direktemelding.

### Egenskaper for veipunkter

| Egenskap | Beskrivelse |
|----------|-------------|
| Navn | Kort identifikator (maks 29 tegn) |
| Beskrivelse | Valgfri lengre beskrivelse |
| Ikon | Synlig markør-emoji på kartet |
| Låst | Hvis det er låst, kan bare skaperen redigere eller slette det |
| Utløp | Valgfri dato og klokkeslett for automatisk fjerning |
| Geografisk gjerde | Valgfritt område for varsel ved inn- og utgang — se [Geografiske gjerder for veipunkter](#geografiske-gjerder-for-veipunkter) |

### Utløp for veipunkter

Et veipunkt består til det slettes, med mindre du slår på **Utløper** i veipunktredigeringen. Bryteren setter utløpet åtte timer frem i tid; endre det med velgerne **Dato** og **Klokkeslett**. Når tidspunktet har passert, fjernes veipunktet. Det passer for midlertidige markører som samlingspunkter, faresoner eller møtesteder.

Utløpte veipunkter skjules automatisk fra kartet, så de ikke roter til bildet. Nedtellingen for utløp bygger på det absolutte tidspunktet du valgte, ikke på en varighet fra da veipunktet ble laget eller mottatt.

### Geografiske gjerder for veipunkter

Ethvert veipunkt kan også definere et **geografisk gjerde** — et varselområde — slik at du eller andre får beskjed når en node går inn i det eller ut av det:

1. Sett en **radius for det geografiske gjerdet** med forhåndsvalgbrikkene (eller **Av** for å slå det av), eller trykk **Sett område på kartet** og deretter kartet der sirkelen rundt nålen skal nå (en radius du selv velger).
2. Når et område er satt, slår du på **Varsle ved inngang** og/eller **Varsle ved utgang**.
3. Valgfritt: slå på **Bare favoritter** for å begrense varslene til dine favorittnoder.

Siden veipunkter (og deres geografiske gjerder) kringkastes til hele mesh-nettet, varsles bare **skaperen** som standard. Hvis noen andre deler et veipunkt med geografisk gjerde med deg, tilbyr detaljvisningen en **Varsle meg om kryssinger**-valg, slik at du også kan få inn- og utgangsvarsler for det.

### Administrere veipunkter

- Trykk på et veipunkt for å se navn, beskrivelse og radius for det geografiske gjerdet. På **Google Play**-versjoner åpner første trykk markørens informasjonsboble — trykk på boblen for å åpne selve veipunktet
- **Låste veipunkter** kan bare endres i mesh-nettet av noden som låste dem
- Ulåste veipunkter kan redigeres av alle i mesh-nettet mens du er tilkoblet en node — lagring kringkaster veipunktet på nytt
- Når du bekrefter en sletting, fjernes din egen kopi. For å fjerne det også fra alles andre kart, velg **Slett for alle** i slettedialogen; den boksen vises bare for et veipunkt du kan endre (ulåst, eller låst av deg), og bare mens du er tilkoblet

## Kartlag

Trykk på lagikonet på kartet for å åpne **Administrer kartlag**. Her importerer du egne overlegg i formatet `.kml`, `.kmz` eller GeoJSON, inkludert KMZ-bakkeoverlegg (georefererte bilder, for eksempel eksporterte topografiske eller flyfoto-fliser), som legges over kartet på de angitte grensene. Legg til et lag ved å velge en fil med **Legg til lag**, åpne en fil med MT_SW, eller dele den inn i appen fra en annen app. En fil som åpnes eller deles på denne måten avvises hvis den er over 50 MB (10 MB for GeoJSON). **Legg til nettverkslag** tar i stedet et navn og en `https://`-adresse som peker på en KML- eller GeoJSON-fil (`http://` fungerer også på skrivebord, men på Android bare for `localhost`); laget har da sin egen oppdateringsknapp i arket. Arket ruller som én side, slik at laglisten forblir synlig under en lang liste med nedlastede områder. På **Google Play**-versjoner oppdaterer verktøylinjens oppdateringsknapp alle synlige nettverkslag samtidig.

Størrelsen på et lag er begrenset for å beskytte minnet: et GeoJSON-lag over 10 MB og et KML- eller KMZ-lag over 50 MB avvises ved import og tegnes ikke, og en `.json`-fil som ikke er GeoJSON avvises. På **Google Play**-versjoner tegnes ikke et lag med mer detalj enn kartet har plass til, og en melding sier hvilket lag det gjelder.

Importerte lag står i en liste med en bryter for å vise/skjule hvert lag og et valg for å fjerne det. Hvert lag — importert eller innebygd overlegg — har sin egen glidebryter for gjennomsiktighet når det er slått på, slik at et overlegg kan dempes i stedet for bare slås av. Dette virker på Google Play-versjonen, FOSS-versjonen og **skrivebord**, som deler det samme lageret og filvelgeren.

### Site Planner

**Site Planner** anslår RF-dekning for en sender og tegner den på kartet som et fargekodet overlegg. Åpne den med Site Planner-knappen i kartverktøylinjen, eller fra en nodes detaljside med **Anslå dekning** (vises bare for noder med kjent posisjon). Skjemaet har fire seksjoner:

- **Sted / sender**: navn, breddegrad og lengdegrad, **Sendereffekt (W)**, **Frekvens (MHz)**, **Antennehøyde (m)** og **Antennegevinst (dBi)**. Brikker som **Bruk nodens nåværende posisjon** og **Bruk kartets midte** fyller inn koordinatene.
- **Mottaker**: **Mottakerfølsomhet (dBm)** og **Mottakerhøyde (m)**.
- **Simuleringsvalg**: **Maks rekkevidde (km)**, fra 1 til 150.
- **Visning**: **Fargepalett**.

Trykk **Anslå dekning** for å kjøre den. Appen beregner anslaget selv, med propagasjonsmodellen ITU-R P.1812 over Mapterhorn-terreng, på Google Play, FOSS, skrivebord og nettappen likt. Terrenget lastes ned første gang et område beregnes, så det trinnet krever nettforbindelse; hvis det mislykkes, kommer skjemaet tilbake med en beskjed om å sjekke forbindelsen. Det ferdige anslaget legges til under **Administrer kartlag** som et lag for dekningsanslag, og kartet flytter seg til det.

### Signalmåling

Site Planner forutsier dekning; **signalmåling** måler den. Slå på **Ta opp** nederst i lagarket, og gå eller kjør med radioen. Hver pakke radioen hører over LoRa logges med signalstyrke (RSSI og SNR) og telefonens posisjon på det øyeblikket. Målingen lytter bare: den sender ingenting inn i mesh-nettet.

![Kontroller for signalmåling som tar opp en økt, med fargeforklaring, bryter for varmekart og to økter i listen](../../assets/screenshots/map_signal_survey.png)

Hver gang du slår på **Ta opp** starter en ny økt, og når du slår den av, avsluttes økten. Økten tegnes på kartet mens den tas opp: fargede ruter langs ruten din, der hver rute står for den beste målingen som ble tatt innenfor den. Rutene er omtrent 50 m på gatenivå og blir større når du zoomer ut, så en måling forblir synlig i byskala.

- **Farger** vurderer rutens beste SNR mot modem-presetet økten ble tatt opp på, den samme vurderingen som signalmåleren bruker: grønn er god, gul er grei, oransje er dårlig, og rød er for svak til å stole på. Se [Slik fungerer signalmåleren](signal-meter).
- **Trykk på en rute** for å se SNR og RSSI, hvor mange målinger den har, hvor mange noder som ble hørt der, og når den siste kom. Linjer går fra ruten til hver node som ble hørt der direkte, i fargen til nodens signal, slik at du ser hvilken node som dekker hvilken gate. En linje ender der noden rapporterer sin posisjon, med den nøyaktigheten den deler; en node som ikke deler noen posisjon får ingen linje.
- **Vis som varmekart** bytter rutene ut med en jevn glød i de samme fargene. Hver farge gløder der ruten gikk gjennom ruter med den vurderingen, så et sted du sto lenge, gløder ikke sterkere enn et du kjørte forbi. Ruter kan ikke trykkes på mens varmekartet vises.
- **I [mesh-visningen i AR](#mesh-visning-i-ar)** tegnes de synlige øktene på bakken rundt deg.
- **Økter** listes under bryteren, nyeste først. Øyet viser eller skjuler en økt på kartet, nedlastingsknappen eksporterer målingene som CSV til en fil du velger, og søppelbøtta sletter den.

Opptak er av til du slår det på, og forblir på til du slår det av eller appen avsluttes, så det bruker posisjon mens appen kjører i bakgrunnen. Målinger lagres per radio. De blir på enheten din med mindre du eksporterer dem, og de er med i en databasesikkerhetskopi. En måling plasseres der radioen står: av radioens egen GPS så lenge dens siste posisjon er under 15 sekunder gammel, ellers av telefonens posisjon hvis den er under 15 sekunder gammel og nøyaktig innen 50 m, eller ikke oppgir nøyaktighet i det hele tatt. En radio med fast posisjon, eller en GPS som melder at den står stille, plasseres på den posisjonen. For en radio tilkoblet over nettverk brukes telefonens posisjon bare mens radioen ikke rapporterer en posisjon selv, siden radioen kan stå et annet sted. Uten noen av dem logges ingenting; linjen under **Ta opp** sier hva som mangler, med en knapp for å gi tilgang eller åpne posisjonsinnstillingene. Opptaket pauses også mens ingen radio er tilkoblet og de første 15 sekundene etter tilkobling. Signalmåling fungerer på Android, iPhone/iPad og skrivebord. En datamaskin har ingen egen posisjon, så den bruker bare GPS-posisjonen til den tilkoblede radioen; til radioen har rapportert en, sier linjen under **Ta opp** at den venter på den.

## Posisjonsdeling

### Slå på posisjonsdeling

Noden din deler sin GPS-posisjon basert på:
- **Kringkastingsintervall** — del posisjonen med en fast timer
- **Smart posisjon** — del bare når du har flyttet deg langt nok; **Minste intervall** setter kortest tid mellom kringkastinger, og **Minste avstand** hvor langt du må flytte deg
- **Fast posisjon** — publiser en breddegrad, lengdegrad og høyde du skriver inn selv, i stedet for GPS-avlesningen
- **GPS-modus** — **Aktivert**, **Deaktivert** eller **Ikke til stede** på denne maskinvaren; tilbys bare mens **Fast posisjon** er av

Still inn posisjonsoppførselen under **Innstillinger → Enhetskonfigurasjon → Posisjon**, og når du lagrer den, starter noden på nytt. Uten forbindelse åpnes skjermen skrivebeskyttet, med en melding om å koble til før noe endres. For hele listen over felt, se [Innstillinger — Radio og bruker](settings-radio-user).

### Personvern

> 🔒 **Personvern:** Posisjonsdata kringkastes til alle noder på kanalen din. Hvis du ikke vil at posisjonen din deles, sett **GPS-modus** til **Deaktivert**, eller bruk en **Fast posisjon** et annet sted. For å fortsette å dele en posisjon uten å peke ut deg nøyaktig, rediger kanalen under **Innstillinger → Kanaler**, slå av **Presis posisjon**, og sett glidebryteren under den — kanalen publiserer da et omtrentlig område, vist som ± en avstand, i stedet for et eksakt punkt. En kanal som ikke er trygt kryptert (en énbyte-nøkkel, standardnøkkelen, eller ingen nøkkel på hovedkanalen eller på en sekundær kanal der hovedkanalen er en av disse) kan ikke bære presis posisjon: bryteren er deaktivert med «Ikke tilgjengelig på en kanal som ikke er trygt kryptert», og glidebryteren stopper på 15 bit.

## Kartkilder

Alle versjoner tilbyr en velger for bakgrunnskart fra kartverktøylinjen.
**Google Play**-versjoner åpner med Googles egne karttyper; **FOSS**
og **skrivebord** åpner med MapLibres vektorstiler. Lenger ned i velgeren for bakgrunnskart tilbyr alle tre de samme rasterbakgrunnskartene:

| Bakgrunnskart | Merknader |
| --- | --- |
| Normal / Satellitt / Terreng / Hybrid | Bare Google Play — Googles egne karttyper |
| Liberty | Standard på FOSS og skrivebord. Vektorbasert gatekart |
| Positron | Bare FOSS og skrivebord. Vektorkart med lav kontrast; nodemarkørene forblir lesbare over det |
| Dark | Bare FOSS og skrivebord. Vektorkart tilpasset mørke temaer |
| OpenStreetMap | Klassiske rasterbaserte gateflisser |
| OpenTopoMap | Rasterbasert topografisk kart |
| USGS Topo / USGS Imagery | Bare USA |
| Esri Topo / Esri Imagery | Topografisk kart og satellittbilder |

Overlegg kan slås på over ethvert bakgrunnskart, fra lagarket:

- **Værradar** — NOAA NEXRAD-refleksjon (dekning i USA)
- **Skyggerelieff** — terrengrelieff fra en nettbasert flisekilde, bare
  på **FOSS** og **skrivebord**; Google Play tegner skyggerelieff fra
  nedlastet frakoblet terreng i stedet. Nyttig for å forstå hvorfor en forbindelse svikter, siden LoRa-rekkevidden begrenses av terrenget

### Legge til en egen flisekilde

Ethvert XYZ-flisendepunkt kan legges til som bakgrunnskart, på alle versjoner og på skrivebord. Åpne **Administrer egne flisekilder** nederst i velgeren for
bakgrunnskart, og lim inn en URL-mal med `{z}`, `{x}` og `{y}` — pluss `{s}` hvis
leverandøren bruker roterende underdomener. For eksempel en nasjonal kartjeneste:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

På **Android** må malen bruke `https://`; vanlig `http://` fungerer bare for `localhost`.

Fliser lagres i mellomlager på disken, så panorering laster ikke ned på nytt det du nettopp så på.

På **Android** importerer den samme skjermen også et lokalt `.mbtiles`-arkiv for fullt frakoblet bruk.

På **FOSS**-versjoner velger du først et vektorbakgrunnskart — Liberty, Positron eller Dark — siden en
nedlasting er definert mot en vektorstil, og **Start nedlasting** forblir deaktivert over et rasterkart.
Ramm inn området du vil ha på skjermen, og trykk deretter **Start nedlasting** i seksjonen **Hurtigbufferadministrator** i lagarket: det lager en pakke på pause som dekker det nåværende zoomnivået
pluss to nivåer dypere. Trykk play på pakkens rad for å laste den ned. Mens den frakoblede databasen
åpnes, viser seksjonen en fremdriftslinje. Hvis den ikke kan åpnes, står det **Frakoblede kart er
ikke tilgjengelige på denne enheten** i seksjonen, og **Start nedlasting** forblir deaktivert. Hvis
området ikke kan lagres, står det **Kunne ikke lagre dette området for frakoblet bruk** i seksjonen.

På **Google Play** laster seksjonen **Frakoblet-administrator** i lagarket i stedet ned
sine egne frakoblede områder — vann, veier og administrative grenser hentet fra det
offentlige Protomaps-grunnkartet, tegnet direkte som kartformer i stedet for rasterfliser. Ramm inn området du vil ha, trykk **Start nedlasting**, og når den er ferdig,
slå på **Vis på kartet** for å tegne den. Bryteren er av som standard, så en nedlasting aldri dekker det levende kartet uten at du har bedt om det. Uten nett nevner den
også stedene og vannene i synsfeltet. **Skrivebord** har ingen nedlasting av frakoblede
bakgrunnskart, selv om det frakoblede terrenget beskrevet neste gang fungerer der.

### Frakoblet terreng

Skyggerelieff og høydekurver kan også lastes ned for frakoblet bruk, slik at et nedlastet område fortsatt
viser hvorfor en forbindelse svikter når det ikke finnes nett. Terrengdataene kommer fra Mapterhorn og
krediteres på kartet. På **Google Play** har hver nedlastet region i listen **Frakoblet-administrator**
en knapp **Last ned terreng**. Terrenget knyttes til regionen og deler dens lagringsgrense, og et område
som er for stort for terreng ber deg zoome inn eller velge en mindre region. Når terrenget er lastet ned, erstattes knappen av bryterne **Skyggerelieff** og **Høydekurver**, begge av til du slår dem på.
Skyggerelieff tegnes med full styrke til ett zoomnivå forbi det dypeste terrenget som er lastet ned for
stedet, toner ut til halv styrke to nivåer forbi og er borte etter tre; høydekurver fortsetter å tegnes.
På **Google Play** tilbyr **Skyggerelieff**, når den er på, også **Skyggelegg daler**, av som standard, som
mørkelegger daler og kløfter etter hvor lite himmel de ser, uansett hvilken vei de vender mot lyset. På **FOSS**
og **skrivebord** har lagarket en egen seksjon **Frakoblet terreng**: ramm inn området, trykk **Start nedlasting**,
og skyggerelieff og høydekurver tegnes automatisk fra da av, når det nedlastede området er i synsfeltet.

### Gå frakoblet

En pille med teksten **Frakoblet — viser lagrede kartdata** vises over kartet når enheten ikke har nettforbindelse. På **Google Play**-versjoner, hvis du har
importert et lokalt `.mbtiles`-arkiv, bytter kartet automatisk til det i det øyeblikket
nettet forsvinner — ingen bryter å huske — og bytter tilbake når du er koblet
til igjen, så lenge du ikke har valgt et annet bakgrunnskart selv i mellomtiden. På **FOSS**-versjoner fortsetter et nedlastet frakoblet område å tegnes av seg
selv; pillen er der bare for informasjon. **Skrivebord** laster ned frakoblet
terreng, men ingen pakker med bakgrunnskart, så pillen er også bare informativ der.

## Relaterte emner

- [Noder](nodes) — vis og filtrer nodelisten din
- [Nodemålinger](node-metrics) — signalkvalitet og posisjonshistorikk for enkeltnoder
- [Lokal mesh-oppdagelse](discovery) — traceroute og naboinformasjon for å forstå mesh-topologien
- [Enheter og språk](units-and-locale) — visningsformater for avstand og koordinater

## Propagasjonslag

Innstillingene for kartlag har en seksjon **Propagasjon (værvarsel)**: et fargelagt lag viser hvor været utvider rekkevidden til radiobåndet ditt. Den har et valg av type, en gjennomsiktighetsglidebryter, en timeglidebryter (et 24-timers varsel) og automatisk oppdatering. Beskrivelse: [MT_SW-funksjoner](mt-sw-features). Data: Open-Meteo.com (CC BY 4.0). Varselet lastes ned for **områder**: du kan legge til flere (opptil 8), mindre, større, mer eller mindre detaljerte (**Legg til område for denne visningen**, med et valg av detaljnivå: normal, detaljert, svært detaljert). Områder kan overlappe; der de gjør det, tegnes det med det finere rutenettet øverst. Hvert område kan få et navn (et navnefelt når du legger til; uten navn heter de «Område 1, 2…»), og når det er flere av dem, tegnes konturene deres på kartet. Hvert område fjernes for seg med søppelbøtta, og **Oppdater alle områder** laster ned dem alle samtidig, hver innenfor sine egne grenser. Områdene lagres på enheten; automatisk oppdatering fornyer dem alle samtidig når det eldste varselet er noen timer gammelt.
