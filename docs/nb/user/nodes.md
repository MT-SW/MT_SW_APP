---
title: Noder
parent: Brukerveiledning
nav_order: 4
last_updated: 2026-12-22
description: Bla gjennom, filtrer og sorter mesh-noder — se detaljer, signalkvalitet, roller og hurtighandlinger.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Noder

Skjermbildet Noder viser alle noder som er synlige i meshnettet ditt.

## Nodeliste

Nodelisten viser alle noder som noden din har hørt, inkludert:
- **Nodenavn** — nodens lange navn, eller visningsnavnet du ga den (se [Visningsnavn](#visningsnavn))
- **Kortnavn** — 4-tegns identifikator
- **Signalkvalitet** — SNR, RSSI og et kvalitetsord, vises bare for noder som din node hørte direkte. I layouten Fullstendig vises i stedet antall hopp for en node som nås via en repeater; en node som bare er hørt over MQTT viser ingen av delene
- **Sist hørt** — tid siden siste kommunikasjon
- **Avstand** — anslått avstand (hvis posisjoner deles)
- **Høyde** — høyde fra nodens siste posisjon, vises bare når den posisjonen har en høyde
- **Batteri** — batterinivå for ekstern node (hvis telemetri er aktivert)

### Velge hva listen viser

Listen har to tettheter, som stilles inn under **Innstillinger → Nodelayout**. **Fullstendig** viser alle felt en node har rapportert, og skjuler de den ikke har. **Kompakt** får plass til flere noder på skjermen, og lar deg velge feltene selv — **Strøm**, **Sist hørt-tid**, **Relativ sist hørt-tid**, **Avstand og retning**, **Hopp unna**, **Signal (kun direkte)**, **Kanal** og **Enhet og rolle**. Bryteren **Miljømålinger** gjelder for begge tettheter. En forhåndsvisning over bryterne viser effekten før du forlater skjermen.

### Ekstra data under en node

Den ekstra linjen under hver node har tre deler, som slås på under **Innstillinger → Nodelayout**:

- **Miljømålinger** — spenning og strøm fra sensoren (fra miljø- eller strømtelemetripakken; spenningen ved siden av batteriprosenten gjentas ikke) øverst, og alle værsensorer under den (temperatur, luftfuktighet, trykk, vind, regn, lys, UV og andre). Den tar så mange linjer som trengs.
- **Ekstra statistikk → Eter** — med korte etiketter (uten dem når «Kun ikoner» er på). En node med antall hopp viser dem bare som ikoner, fra høyre side av linjen «Hopp», uten ekstra linje: kanalbruk og luftetid (for andre noder enn din, siden din allerede vises høyere oppe) og støygulvet (med LNA-korreksjon, hvis den er satt).
- **Ekstra statistikk → Pakker** — egen linje helt til høyre: TX, RX, B (dårlige), D (duplikater) og Vid. (videresendt).
- **Ekstra statistikk → Maskinvare** — egen linje helt til høyre: CPU, brukt minne (RAM), flash og PSRAM, og nodens Wi-Fi-signalstyrke.

Alle tre statistikkvalgene er på som standard. Bare de nyeste dataene fra nodens pakker vises, uten historikk og uten målinger i sanntid; hvis siste pakke manglet en verdi, hentes den fra en tidligere pakke. Felt som en node ikke sender, skjules.

Visning: **Sider** (én side om gangen; sidene bytter seg selv, og sveip til venstre eller høyre bytter dem manuelt og stopper den automatiske endringen en stund) eller **Alle samtidig**. Bryteren **Kun ikoner (uten etiketter)** virker uavhengig av layouten og fjerner også hopp- og kanaletikettene fra nodekortet (i hele layouten); knappen (i) ved siden av forklarer ikonene. Forhåndsvisningen i innstillingene viser alle bryterne samtidig.

### Statusindikatorer for noder

| Indikator | Betydning |
|-------|---------|
| Grønn sist-hørt-tid | Node hørt de siste 2 timene |
| Vanlig sist-hørt-tid | Node ikke hørt på over 2 timer |
| Oransje sist-hørt-tid med gjennomstreket signalikon | Ikke hørt siden LoRa-innstillingene på noden din ble endret, så den kan ikke nås herfra |
| Gjennomstreket navn | Node du har ignorert |
| ⭐ Favoritt | Node du har merket som favoritt. |

Det finnes ikke noe eget nivå for «borte», men den oransje tilstanden «ikke nåbar» går foran den grønne: en node kan være
på nett og likevel være utilgjengelig med dine nåværende innstillinger. Noder som bare er kjent via MQTT, vises aldri som
utilgjengelige. Den oransje tilstanden krever at noden din kjører fastvare 2.8.1 eller nyere, den første utgaven som
rapporterer hvilke noder den har hørt på sine nåværende LoRa-innstillinger.

### Batterifarger på listen

Batterinivået på nodelisten er farget, slik at du ser strømstatusen med en gang. Fargene er de samme som ellers i appen:

| Farge | Batterinivå | Betydning |
|-------|---------------|---------|
| Gull | 50 % og over (og ekstern strøm) | Bra |
| Rød | 20 % til 49 % | Greit: tid til å tenke på lading |
| Lilla | under 20 % | Lavt: noden kan snart falle av nettet |

En node på ekstern strøm (adapter, solcellepanel) vises som fulladet.

### Nettverkshelse og farger

Skjermbildet **Nettverkshelse** viser hvordan alle nodene har det samtidig. Øverst er en ring med andelen noder i god form, antall noder i hver tilstand og hvor mange som er på nett. Hver fane (Strøm, Signal, Eter, Miljø, Ressurser, Trafikk, Naboer) har et ikon i fargen til den verste noden på den fanen.

| Farge | Betydning |
|-------|---------|
| Gull | Bra |
| Rød | Greit |
| Lilla | Dårlig |
| Hvit (svart på lyst tema) | Svært dårlig |
| Grå | Ingen data å vurdere ut fra |

Grenser på hver fane:

- **Strøm**: bra: 50 % eller mer, eller ekstern strøm; greit: 20–49 %; dårlig: 5–19 %; svært dårlig: under 5 %.
- **Signal**: fargen på en node følger støygulvet (noise floor), etter LNA-korreksjon hvis den er satt: bra under -100 dBm; greit fra -100 til -90 dBm; dårlig fra -90 til -80 dBm; svært dårlig fra -80 dBm og oppover. Det store tallet på listen er nettopp dette støygulvet. SNR (i diagrammene, oppsummeringen og rapporten) vurderes som på nodelisten, etter radioens preset og innstillinger, se [Slik fungerer MT_SW-signalmåleren](signal-meter).
- **Eter** (kanalbruk): bra: under 15 %; greit: 15–25 %; dårlig: 25–40 %; svært dårlig: 40 % og mer.
- **Naboer**: bra: 3 eller flere; greit: 2; dårlig: 1; svært dårlig: 0.
- **Miljø, Ressurser, Trafikk**: ingen fargevurdering; kortet viser hvor mange noder som rapporterer data.

Knappen **Bare problemer** beholder bare nodene som er vurdert som dårlige eller svært dårlige. Knappen (i) i topplinjen minner deg om disse fargene og grensene for den valgte fanen.

Når du trykker på en node, åpnes detaljene. Der kan du se de samme dataene på fire måter: **Linje** (med fargede soner), **Måler**, **Stolper** og **Varmekart**, og for batteri, SNR og kanalbruk også en **Tid i hver tilstand**-stripe. Ikonet **Sammendrag** i topplinjen åpner et samlet sammendrag av nettverket med diagrammer; du kan dele det eller lagre det som PDF, HTML-side, Markdown, tekst eller CSV.

### Noderoller

Noder kan settes opp med ulike roller som påvirker hvordan de oppfører seg i meshnettet:

| Rolle | Beskrivelse |
|------|-------------|
| Klient | Vanlig sluttbrukernode |
| Klientbase | Behandler trafikk til favorittnoder med prioritet som Router Late; all annen trafikk som Klient |
| Klient stille | Mottar, men videresender ikke |
| Klient skjult | Som Klient stille, og skjules i nodelisten |
| Router | Prioriterer videresending av meldinger; holder seg våken for å videresende |
| Router Late | Infrastrukturnode som sender på nytt én gang, men først etter alle andre moduser (gir ekstra dekning) |
| ~~Routerklient~~ | ⚠️ **Utgått** (fjernet i fastvare 2.3.15) — kan ikke velges lenger; bruk Router eller Klient i stedet |
| ~~Repeater~~ | ⚠️ **Utgått** (fjernet i fastvare 2.7.11) — kan ikke velges lenger; bruk Router i stedet |
| Sporer | Optimalisert for posisjonsrapportering med faste mellomrom |
| Sensor | Optimalisert for telemetrirapportering |
| TAK | Samvirker med TAK-systemer (sender/mottar CoT) |
| TAK-sporer | Bare TAK-posisjonsrapportering |
| Lost and Found | Sender posisjonen sin til standardkanalen som tekstmelding med faste mellomrom, for å hjelpe med å finne en tapt node |

### Velge en rolle

De fleste bør beholde standardrollen **Klient**. Vurder en annen rolle når:

- **Router** — Du har en node på et fast, høyt sted med pålitelig strøm (tak, topp). Routere holder seg våkne hele tiden for å videresende meldinger for andre og er avgjørende for å utvide meshdekningen. Ikke bruk Router på batteridrevne håndholdte noder.
- **Router Late** — En infrastrukturnode som alltid sender pakker på nytt én gang, men bare etter at alle andre rutingmoduser har fått sin tur. Gir ekstra dekning for lokale grupper uten å konkurrere med de primære routerne.
- **Klientbase** — Behandler trafikk til og fra favorittnodene dine med prioritet som Router Late (slik at disse meldingene får ekstra videresending), mens alt annet håndteres som en vanlig Klient.
- **Klient stille** — Du vil motta meshtrafikk, men ikke bidra med videresending. Nyttig for noder som bare brukes til overvåking, eller for å redusere overbelastning i tette områder.
- **Sporer** — En ubemannet node som bare skal sende GPS-posisjonen sin (for eksempel et kjøretøy, et kjæledyr eller en eiendel). Sover mellom sendingene for å spare batteri.
- **Sensor** — En ubemannet node som rapporterer miljø-telemetri (temperatur, luftfuktighet, luftkvalitet). Har en lik strømprofil som Sporer.
- **TAK / TAK-sporer** — Bare nødvendig hvis du samvirker med ATAK/WinTAK-systemer. Se [TAK-integrasjon](tak) for detaljer.

> 💡 **Tips:** Meshnettet fungerer best når de fleste nodene er **Klient** eller **Router**. For mange Klient stille-noder svekker meshens motstandsdyktighet; for mange routere i et tett område kan gi overbelastning. En god tommelfingerregel er én router per 5–10 klienter i området ditt.

### Sikkerhetsindikatorer

Hver node har ett sikkerhetsikon ved siden av navnet i nodelisten. Trykk på det for å lese hva det betyr, og velg **Vis alle betydninger** i dialogen for hele forklaringen. Detaljskjermen viser den samme tilstanden med ord, som en rad **Sikkerhet** som åpner den samme dialogen.

| Ikon | Betydning | Vises for |
|------|-----------|-----------|
| Person med skjold med hake (grønn) | **Verifisert kontakt** — du har verifisert nodens nøkkel personlig ved å utveksle kontakt-QR-koder, så identiteten er bekreftet. Den sterkeste tilliten listen viser. Din egen tilkoblede node har den også | Alle fastvareversjoner |
| Noder-ikon med skjold med hake (grønn) | **Signert node** — denne noden signerer kringkastingene sine med identitetsnøkkelen sin, så identiteten er konsekvent over tid, men du har ikke verifisert den personlig. På fastvare 2.8 vises ikonet bare ut fra versjonen, før noen signert kringkasting er hørt | Fastvare 2.8 eller nyere, og alle noder der din node har verifisert en signert kringkasting |
| 🔒 Lukket lås (grønn) | **Offentlig nøkkelkryptering**: en offentlig nøkkel er lagret og stemmer, så direktemeldinger til denne noden er kryptert, med mindre din egen node er lisensiert | Fastvare før 2.8, eller ingen rapportert versjon |
| 🔓 Åpen lås (gul) | **Ingen offentlig nøkkel**: ingen offentlig nøkkel er mottatt for denne noden, så den kan ikke få direktemeldinger med mindre din egen node er lisensiert. Bruk **Be om brukerinfo** på nodens detaljside for å be om en | Fastvare før 2.8, eller ingen rapportert versjon |
| Gjennomstreket nøkkel (rød) | **Offentlig nøkkel stemmer ikke** — en annen nøkkel kom for denne noden etter at en var lagret. Undersøk før du stoler på den | Alle fastvareversjoner |

Alle noder på fastvare 2.8 eller nyere signerer kringkastingene sine, så på den fastvaren er den signerte tilstanden utgangspunktet, og låsene vises ikke.

Direktemeldinger bruker kryptering med offentlig nøkkel, så noden din trenger den andre nodens offentlige nøkkel før den kan sende en. Den nekter å sende i stedet for å falle tilbake til kanalkryptering. En lisensiert (ham-)node trenger ingen nøkkel: den krypterer aldri, så dens direktemeldinger sendes ukryptert, og bare en lisensiert node tar imot dem. Nøkler kommer inne i nodeinfo, og derfor forsvinner en åpen lås vanligvis av seg selv når noden er hørt på ordentlig.

En uoverensstemmelse erstatter aldri nøkkelen du allerede har. Appen beholder den første nøkkelen som ble registrert og avviser den nye, slik fastvaren gjør, så en tilfeldig eller fiendtlig nodeinfo ikke stille og rolig kan ødelegge krypterte meldinger til en kontakt. Nodens detaljside viser begge nøklene, **Offentlig nøkkel lagret** og **Ny offentlig nøkkel**; trykk og hold på en av dem for å kopiere den.

På fastvare 2.8 utledes nodenummeret fra den offentlige nøkkelen, men en nøkkel som gir et valgt nummer er lett å lage, så et samsvarende nummer beviser ingenting. Når begge nøklene gir nodenummeret, sier advarselen det.

Sammenlign begge nøklene med eieren før du stoler på noen av dem. Først når eieren bekrefter den nye nøkkelen, for eksempel etter å ha tilbakestilt en node på fastvare eldre enn 2.8, trykk og hold på noden mens du er tilkoblet radioen din, velg **Fjern** og la de to nodene utveksle nøkler på nytt. Å fjerne den tidligere betyr at noden din stoler på den nøkkelen den hører først, som kanskje ikke er eierens nøkkel.

## Hurtighandlinger

Fra nodelisten kan du:
- **Trykke** på en node for å se detaljsiden
- **Trykke og holde** for hurtighandlinger:
  - **Melding**, for å åpne en direktemelding
  - **Angi visningsnavn**, for å gi noden et [lokalt navn](#visningsnavn)
  - **Legg til i favoritter** eller **Fjern fra favoritter**
  - **Slå av varsler** eller **Slå på**, vises bare når noden din har rapportert fastvare 2.7.18 eller nyere
  - **Ruteporing**, som viser **Ruteporing om** *N* **s** og er deaktivert i 10 sekunder etter enhver forespørsel om ruteporing
  - **Åpne kompass**, for en node med posisjon
  - **Åpne mesh-visning**, for en node med posisjon på en telefon som støtter [AR-meshvisningen](map-and-waypoints#mesh-visning-i-ar)
  - **Ignorer** eller **Fjern fra ignorerte**
  - **Fjern**

Mens en node er ignorert, er handlingene for favoritt, melding, ruteporing og fjerning deaktivert.

Trykk og hold på **din egen node** i stedet, så får du en egen meny med bare disse handlingene, og hver vises bare mens noden er tilkoblet:

- **Oppdater status** åpner skjermbildet Brukerinnstillinger med markøren allerede i feltet Statusmelding. Det krever fastvare 2.7.20 eller nyere med statusmelding-modulen. Se [Innstillinger — Radio og bruker](settings-radio-user) for selve feltet.
- **Rediger navn** åpner [Innstillinger – Radio og bruker](settings-radio-user), der du endrer navnet noden din kringkaster til alle.
- **Del kontakt** åpner [kontaktdialogen](#dele-en-kontakt), på fastvare 2.6.8 eller nyere.

## Dele en kontakt

På en nodes detaljskjerm trykker du på **Del kontakt** for å lage en lenke og en QR-kode for den noden. Fra samme dialog åpner **Del lenke** Android-delingsarket med QR-koden vedlagt som bilde, slik at personen du sender den til kan skanne den fra en annen skjerm (på datamaskin lagrer **Lagre QR-kode** koden som PNG i stedet). **Skriv til NFC-brikke** lagrer den på en skrivbar NFC-brikke, og **Kopier** legger den på utklippstavlen. Mens dialogen er åpen og foran deg, tilbyr telefonen også den samme lenken til enhver NFC-leser, slik at noen kan ta kontakten ved å holde telefonen sin mot din, uten noen brikke.

Når du deler din egen kontakt på denne måten, merkes den som verifisert personlig, slik at den som importerer den ser ikonet **Verifisert kontakt** i stedet for det signerte. Videresending av en annen persons kontakt sender bare videre det appen allerede hadde registrert om dem.

### Skrive ut en navnelapp

På en Android-telefon med Bluetooth skriver **Skriv ut etikett** i samme dialog ut kontakten som en navnelapp på en Niimbot D110-etikettskriver med 12 mm stanset etikett, eller på en Niimbot B1 med 50 mm brede stansede etiketter. Lappen har kontaktens QR-kode, kort og langt navn, og nodeID. På en D110 står et kortnavn som bare er én emoji til høyre som en nål, og det lange navnet blir den store linjen.

Utskriftsarket viser etiketten slik den blir skrevet ut. Velg **Etikettlengde** så den passer til rullen: 30 mm eller 40 mm på en D110, der en 40 mm etikett får et toppbånd, og 30 mm, 50 mm rund eller 80 mm på en B1. En B1 skriver ut et kort med et toppbånd over hele toppen, navnene og nodeID til venstre og QR-koden til høyre; 80 mm-kortet er det samme, bare større. En rund etikett har båndet over toppen, kortnavnet over QR-koden, og det lange navnet og nodeID under den. Arket legger ut etiketten for D110 helt til en B1 er tilkoblet, og fra da av for skriveren som sist ble brukt. Slå på skriveren, lukk Niimbot-appen hvis den er åpen, og trykk på skriveren når den vises under **Skriver**, og trykk deretter på **Skriv ut**. Appen husker lengden og skriveren, og kobler til den skriveren igjen neste gang den er på og arket er åpent. Skriveren har sin egen Bluetooth-forbindelse, så noden din forblir tilkoblet.

Et langt navn som ville gjort QR-koden for tett til å skanne, forkortes bare inne i koden, ikke på etiketten. Et navn som er for langt til å få plass på etiketten, kuttes med en ellipse (…). Når skriveren stopper, sier arket hvorfor, for eksempel åpent deksel eller tomme etiketter.

For å legge til en annen persons kontakt bruker du importknappen i nodelisten og velger **Skann delt kontakt-QR-kode**, **Skann delt kontakt via NFC** eller **Skriv inn lenke til delt kontakt**. Appen ber deg bekrefte med **Importere delt kontakt?**, og varsler deg når kontakten er en du allerede har.

## Visningsnavn

Du kan gi en node et lokalt visningsnavn som erstatter det lange navnet i nodelisten, nodedetaljer, meldinger, varsler, kart og widgeten for nodesporing. Angi det fra nodens meny ved langt trykk (**Angi visningsnavn**) eller fra kortet **Visningsnavn** i nodedetaljene. Å lagre et tomt navn fjerner det. Navn er begrenset til 36 byte UTF-8, samme grense som i Apple-appen.

Avataren viser alltid nodens kringkastede kortnavn. Mens et visningsnavn er angitt, viser nodedetaljene nodens kringkastede lange navn på en rad **Langt navn** under navnet, slik at det virkelige navnet fortsatt er lesbart.

Visningsnavn lagres bare på denne enheten. De sendes aldri over meshnettet og gis aldri videre til en annen app, så QR-koder, kontaktdeling, åpning av en posisjon i en kartapp, og eksport av meldinger, nodedatabasen og GPX bruker alle nodens virkelige navn. Sikkerhetskopier av appen inkluderer visningsnavn, på samme måte som notater. Å fjerne en node fjerner også visningsnavnet hennes.

Din egen node kan også ha et visningsnavn, fra kortet **Visningsnavn**. Elementet **Rediger navn** i din egen nodes meny ved langt trykk gjør noe annet: det endrer navnet noden din kringkaster til alle.

## Filtrering og sortering

### Tekstsøk

Skriv i feltet **Filter** for å filtrere noder etter langt navn, kortnavn, nodeID (i heks eller desimal) eller statusmelding. Listen oppdateres mens du skriver, og linjen over feltet teller nodene på nett, vist og totalt.

### Filterbrytere

Sorteringsknappen på slutten av søkefeltet åpner en meny med sorteringsvalgene under **Sorter etter** og disse bryterne under **Filtrer etter**.

| Filter | Beskrivelse |
|--------|-------------|
| **Skjul frakoblede noder** | Vis bare noder hørt de siste 2 timene |
| **Vis bare direkte noder** | Vis bare noder din node hørte direkte over LoRa, uten noen repeater imellom. Noder hørt over MQTT utelates |
| **Inkluder ukjente** | Vis noder som ikke har sendt brukerinfo ennå. **På som standard**, så en node hørt før infoen kommer, fortsatt er synlig; disse har en merkelapp som markerer dem som ufullstendige, og kan ikke få direktemeldinger før brukerinfoen gir en offentlig nøkkel, med mindre din egen node er lisensiert, og da tar bare en lisensiert node imot meldingen |
| **Ekskluder infrastruktur** | Skjul noder med infrastrukturrolle (Router, Router Late, Klientbase og eldre Repeater-noder) og alle noder som ikke kan få meldinger, uansett rolle |
| **Ekskluder MQTT** | Skjul noder som bare er hørt via MQTT-internettbroen |
| **Skjul ikke-hørte noder** | Skjul noder din egen node ikke har hørt siden LoRa-innstillingene ble endret. Av som standard, og gjør ingenting med mindre noden din kjører fastvare 2.8.1 eller nyere |
| **Bare signerte** | Vis bare noder der din node faktisk har hørt og verifisert de signerte kringkastingene. Strengere enn ikonet: en node på 2.8 vises som signert ut fra fastvareversjonen før noen signert kringkasting kommer, og en kontakt verifisert personlig på eldre fastvare er ikke signert i det hele tatt |
| **Bare kryptert** | Vis noder med en samsvarende offentlig nøkkel lagret, nøkkelen en kryptert direktemelding trenger. En node med nøkkel som ikke stemmer, utelates |
| **Vis bare ignorerte noder** | Erstatt listen med nodene du har ignorert. Alle andre noder skjules mens dette er på, og en banner øverst i listen tar deg tilbake |

### Noder ikke hørt på dagens innstillinger

Når LoRa-innstillingene på noden din endres — en annen forhåndsinnstilling, region
eller frekvensplass — står noder som ble hørt under de gamle innstillingene fortsatt i listen,
men kan ikke lenger nås. På fastvare 2.8.1 eller nyere merker appen dem med en oransje
sist-hørt-tid og et gjennomstreket signalikon, og viser en banner øverst i listen:
**N noder ikke hørt på dine nåværende LoRa-innstillinger**. Antallet utelater favorittene dine, din egen node og noder som bare er hørt over MQTT.

Banneren tilbyr to handlinger:

- **Behold** lukker banneren og lar alle nodene stå. Appen husker valget for hver av disse nodene,
  så banneren kommer tilbake bare for noder du ikke har beholdt. En beholdt node som din node hører igjen,
  glemmes, og telles på nytt etter en senere endring av innstillingene.
- **Fjern** ber om bekreftelse, og sletter deretter alle nodene banneren telte.

**Fjern** er en massesletting, og det finnes ingen angre-funksjon, så bruk **Behold** hvis du forventer å bytte tilbake til de gamle innstillingene.
Fjernede noder dukker opp igjen hvis din node hører dem på nytt.

Filteret **Skjul ikke-hørte noder** skjuler på samme måte, uten å slette noe.

### Sorteringsvalg

| Sortering | Beskrivelse |
|------|-------------|
| **Sist hørt** | Sist hørte noder først |
| **A–Å** | Sortert etter nodens lange navn |
| **Avstand** | Nærmeste noder først (krever at posisjon deles) |
| **Hopp unna** | Færrest videresendingshopp først |
| **Kanal** | Gruppert etter kanalindeks |
| **via MQTT** | Gruppert etter MQTT mot noder hørt direkte |
| **via favoritt** (standard) | Favorittnoder først, deretter resten |

## Noder per hopp

Trykk på ikonet for hopphistogram i topplinjen på nodelisten for å åpne **Noder per hopp**, et søylediagram over hvor mange noder som ligger på hver hopp-avstand (0 = direkte, 1 = én repeater unna, og så videre). Filtrer diagrammet til et vindu for sist hørt — **Alle**, **1 time**, **8 timer** eller **24 t** — for å sammenligne siste time med en lengre periode og vurdere hvor travelt og spredt det lokale meshnettet ditt er.

## Nodedetaljer

Når du trykker på en node, åpnes detaljvisningen med omfattende informasjon. Se [Nodemålinger](node-metrics) for fullstendige detaljer om målinger og telemetri.

Signalkvaliteten vurderes mot modemforhåndsinnstillingen din. Den samme SNR kan være bra på en langdistanse-forhåndsinnstilling og dårlig på en raskere. Farger for SNR i ruteporing og naboinfo bruker den forhåndsinnstillingen også. RSSI-teksten har sine egne styrkefarger; den påvirker bare kvalitetsvurderingen når en avlesning av støygulvet også er tilgjengelig.

Kortet Detaljer viser nodens kortnavn, rolle, statusmelding, ID-er, tidspunkt for sist hørt, antall hopp unna, oppetid, SNR og RSSI, transporten den sist ble hørt over, tilstanden **Sikkerhet**, og den offentlige nøkkelen:

![Seksjon med nodedetaljer](../../assets/screenshots/nodes_detail_section.png)

Innebygde statusindikatorer viser nøkkelmålinger med et blikk:

| Indikator | Skjermbilde |
|-----------|------------|
| Signalkvalitet | ![Signal](../../assets/screenshots/nodes_signal_info.png) |
| Batterinivå | ![Batteri](../../assets/screenshots/nodes_battery_info.png) |
| Antall hopp | ![Hopp](../../assets/screenshots/nodes_hops_info.png) |
| Sist hørt | ![Sist hørt](../../assets/screenshots/nodes_last_heard.png) |
| Avstand | ![Avstand](../../assets/screenshots/nodes_distance_info.png) |

### Status for maskinvarestøtte

Når en nodes maskinvare er gjenkjent, viser detaljvisningen navnet på enheten og markerer støttestatusen, hentet fra det opprinnelige prosjektets enhetsregister og ikke fra appen:

| Merke | Betydning |
| --- | --- |
| Rosett (grønn) | **Støttet** — maskinvare det opprinnelige prosjektet aktivt støtter |
| Skiftenøkkel (himmelblå) | **Uavhengig produsentmaskinvare** — bygget og testet av en uavhengig produsent, vist som et eget trinn enten prosjektet har forfremmet den ennå eller ikke |
| Uverifisert (rød) | **Støttet av fellesskapet** — maskinvare prosjektet ikke aktivt støtter, inkludert eldre kort |

Merkelappen følger alltid merket, så status formidles aldri bare med farge.

### 3D-modell av enheten

Når Meshtastic-nettflasheren har en 3D-modell av nodens maskinvare, har enhetsbildet på detaljskjermen en 3D-merkelapp. Trykk på den for å åpne modellen på full skjerm, der du kan dreie den ved å dra. På Google Play-versjoner plasserer **Vis i rommet ditt** modellen på en ekte overflate i ekte størrelse via ARCore, og på Android 10 og nyere lagrer lukkerknappen visningen i Bilder/MT_SW. FOSS- og datamaskinversjoner viser modellen uten AR-visningen.

Modellen kan også dreies i nettleseren og på iPhone og iPad, også uten AR-visning.

Bananknappen (**Banan for skala**) stiller en banan i ekte størrelse ved siden av enheten, i modellvisningen og i AR-visningen. Bananen er 185 mm (7,3 tommer) høy, så den viser hvor stor enheten er. Den er av hver gang du åpner modellen.

### Enhetslenker («Jeg vil ha en»)

Når en nodes maskinvare er gjenkjent, viser detaljvisningen en sammenleggbar seksjon **«Jeg vil ha en»** med lenker til steder der du kan kjøpe eller lese mer om enheten: leverandørens produktside, produktvarianter og regionale markedsplassoppføringer (som AliExpress, Amazon og støttede forhandlere), filtrert til landet ditt. Hver lenke åpnes via omdirigeringstjenesten `msh.to`. Enheter uten tilhørende lenker viser ikke seksjonen.

En fullstendig, søkbar katalog over alle lenker finnes også under **Innstillinger → Enhetslenker**. Elementet er skjult mens du har Innstillinger åpne for en ekstern node.

Noen av disse er tilknyttede lenker. Begge stedene sier det over lenkene: produktlenker kan være tilknyttede lenker, og kjøp kan gi Meshtastic en provisjon.

### Fjernskall

**Åpne terminal**, i nodens kort **Administrasjon**, åpner et skall på en Linux-node som kjører `meshtasticd` 2.8.2 eller nyere, sendt over meshnettet. Noden godtar det bare fra en node hvis offentlige nøkkel står i listen **Sikkerhet → Admin-nøkkel**, den samme listen fjernadministrasjon bruker. Skallet er av med mindre nodens operatør slår det på, med `DMShell: true` under `Security` i `config.yaml`. Appen starter først den administrative økten hvis det ikke finnes en, og tittelen på kortet viser om den er aktiv. Raden kan vises på alle `meshtasticd`-noder før appen kjenner fastvareversjonen; en eldre node avviser skallet når det åpnes. Terminalen tar hele vinduet. Hvis noden aldri svarer, sier skjermen det etter ett minutt; en node med skallet av svarer ikke i det hele tatt.

Meshnettet bærer noen hundre byte per sekund, og terminalen er bygget rundt det:

- Når noden har ekkoet første tegn på en linje, vises det du skriver **understreket** ved markøren til noden ekkoer det tilbake. Ved en ledetekst som ikke ekkoer, som et passord, vises ingenting av det du skriver; i linjemodus skjuler kommandoboksen teksten og holder den unna historikken.
- Undertittelen viser den målte rundturstiden. Når noden slutter å svare, sier en linje øverst i terminalen hvor lenge siden den sist ble hørt.
- De to radene med ekstra taster gir **ESC**, **TAB**, piltaster, **HOME**, **END**, **PGUP** og **PGDN**. **CTRL** og **ALT** er klebrige: trykk én gang for å bruke dem på neste tast, to ganger for å låse, en tredje gang for å slippe. **CTRL** og så **c** avbryter en kjørende kommando. Ctrl og Alt på et fysisk tastatur fungerer som vanlig.
- **Linjemodus**, i **⋮**-menyen, gir deg en kommandoboks: hver kommando sendes i én overføring, **↑** og **↓** henter tidligere kommandoer uten å spørre noden, og brikker tilbyr vanlige kommandoer for en `meshtasticd`-vert. Det er den billigste måten å bruke skallet på et travelt meshnett.
- **⋮**-menyen limer også inn fra utklippstavlen og endrer tekststørrelsen.

Farger, fremdriftslinjer og `clear` vises som i en terminal på datamaskin. Fullskjermprogrammer som `vi` eller `top` tegner hele skjermen på nytt for hver tast, noe meshnettet ikke kan bære, så terminalen viser en melding i stedet.

## Når ingen noder vises

Listen er tom til noden din hører en annen node.

- **Ingen enhet tilkoblet** — appen er ikke koblet til en node. Se [Tilkoblinger](connections).
- **Søker etter noder** — noden er tilkoblet og lytter, men ingenting har kommet ennå. Sjekk at regionen og modemforhåndsinnstillingen stemmer med meshnettet rundt deg, og la **Inkluder ukjente** være på, så en node som ikke har sendt navnet sitt ennå fortsatt vises. Se [Innstillinger — Radio og bruker](settings-radio-user).
- En node du forventer mangler — sjekk filterbryterne. **Vis bare direkte noder**, **Ekskluder MQTT** og **Ekskluder infrastruktur** skjuler hver en hel kategori noder.

## Relaterte emner

- [Nodemålinger](node-metrics) — detaljerte telemetri-paneler for hver node
- [Meldinger og kanaler](messages-and-channels) — send en direktemelding til en node
- [Kart og veipunkter](map-and-waypoints) — se nodeposisjoner geografisk
- [Lokal meshoppdagelse](discovery) — ruteporing og naboinfo for å utforske topologien
- [Signalmåler](signal-meter) — forstå hva signalstolpene betyr
