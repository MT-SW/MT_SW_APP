---
title: Tilkoblinger
parent: Brukerveiledning
nav_order: 2
last_updated: 2027-01-01
description: Koble telefonen, datamaskinen eller nettleseren til en mesh-node over Bluetooth, USB, TCP/IP eller WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Tilkoblinger

MT_SW støtter flere overføringsmetoder for å kommunisere mellom telefonen eller datamaskinen din og en node.

## Bluetooth (BLE)

Bluetooth Low Energy er standardmetoden og den vanligste tilkoblingsmetoden på Android.

### Koble til en radio

1. Slå på noden. De fleste noder annonserer seg over Bluetooth så snart de har startet, så det finnes ingen paringsmodus å gå inn i. Noder med fargetouchskjerm leveres med Bluetooth slått av, så slå det på fra nodens egen skjermmeny først.
2. Åpne appen og gå til fanen **Koble til**.
3. Trykk på **Søk etter Bluetooth-enheter**. Mesh-noder i nærheten vises i listen.
4. Velg noden din fra listen.
5. Android ber deg om å pare. Hvis noden har en skjerm, viser den en PIN-kode med seks siffer. Skriv den inn i Android-dialogen. Hvis noden ikke har skjerm, er PIN-koden `123456`.

![Søk etter Bluetooth-enheter, med en oppdaget node i listen](../../assets/screenshots/connections_bluetooth_scan.png)

### Koble til med en QR-kode eller NFC-brikke

Noen noder leveres med en tilkoblingskode, skrevet på en etikett eller vist på nodens skjerm. Skann den med telefonens kamera, eller åpne den flytende knappen på fanen **Koble til**, trykk på **Skann tilkoblingskode (QR)** og hold den mot koden. Den samme knappen tar også imot lenken limt inn som en URL. En kode kan også komme fra en NFC-brikke: Hold telefonen mot en brikke som inneholder `meshtastic://meshtastic/connections`-formen av lenken, eller velg **Skann tilkoblingskode (NFC)** fra knappen først. Appen spør om den skal koble til, og viser nodens adresse, pluss paringskoden hvis koden har en. Trykk på **Koble til**, så kopierer appen PIN-koden og parer. Til og med Android 16 skriver appen PIN-koden inn for deg, og hvis Android avviser det, spør paringsdialogen i stedet; på Android 17 spør paringsdialogen, og du limer inn koden. MT_SW-valg: Hvis du har slått på importmenyen i topplinjen (Innstillinger, MT_SW-funksjoner), er samme meny plusknappen øverst på fanen **Koble til** i stedet for den flytende knappen. På iPhone/iPad skanner menyen med kameraet (iOS ber om kameratillatelse) eller tar imot lenken som en URL; NFC-brikker er ikke tilgjengelige der.

En skannet kode som ikke er en mesh-tilkoblingskode, eller en kode med en adresse appen ikke kan bruke, viser «Den koden er ikke en mesh-tilkoblingskode.» og kobler til ingenting. En nettverksadresse må ha en vert, og en USB-adresse må ha et portnavn. En PIN-kode i koden som ikke er seks siffer fra 100000 til 999999 (så ingen ledende null), ignoreres, og paringen spør om den som vanlig.

For å lage en tilkoblingskode for noden du er koblet til, trykk **Print label** (Skriv ut etikett) på tilkoblingskortet. Den skriver ut en tilkoblingsetikett på en Niimbot D110 eller B1 etikettskriver, på samme måte som [en kontakt skrives ut som navneskilt](nodes#printing-a-name-tag), med nodens navn ved siden av koden under et SCAN TO CONNECT-bånd på alle etikettlengder. Nederste linje viser hvordan skanning kobler til (Bluetooth, Wi-Fi eller Ethernet, med «PIN» når koden har en), og legger til node-ID der det får plass. Kortet til en B1 har node-ID på en egen linje, og 70 mm-etiketten viser hvordan skanning kobler til under kortnavnet, med node-ID i stripen nederst. Knappen vises på en Android-telefon med Bluetooth, for en node tilkoblet via Bluetooth eller nettverket; en USB-tilkobling har ingen kode å dele.

> 🔒 **Sikkerhet:** Når noden er tilkoblet over Bluetooth og parer med en fast PIN fra 100000 til 999999, bærer koden den PIN-koden, og alle som skanner etiketten kan pare med noden. Slå av **Ta med paringskoden** i utskriftsarket for å skrive ut bare adressen. PIN-koden skrives aldri ut som tekst, og appen setter eller endrer den aldri. En node tilkoblet over nettverket, eller en som parer med en tilfeldig PIN eller ingen PIN, får en kode uten PIN.

For å endre paringsmetoden, eller slå på Bluetooth for en node som leveres med det av, åpne **Innstillinger → Enhetskonfigurasjon → Bluetooth**. Se [Innstillinger — Radio og bruker](settings-radio-user). For mer informasjon, se [Bluetooth-konfigurasjon](https://meshtastic.org/docs/configuration/radio/bluetooth) på meshtastic.org.

Bruk transportvelgeren — en rad med segmentknapper under tilkoblingskortet — for å bytte mellom Bluetooth-, Nettverk- og USB-transport (bare én er aktiv om gangen):

![Tilkoblingsskjermen med transportvelgeren som viser Bluetooth, Nettverk og USB](../../assets/screenshots/connections_transport_filters.png)

På maskinvare uten Bluetooth LE utelater velgeren **Bluetooth**, og på maskinvare uten USB-vert utelater den **USB**. Når **Nettverk** er den eneste transporten som er igjen, skjules velgeren.

> 💡 **Tips:** Hvis noden ikke vises, sjekk at den ikke allerede er koblet til en annen telefon, eller at den er utenfor rekkevidde.

Skjermen forklarer alt på appens side som hindrer et søk, med løsningen ved siden av:

| Det du ser | Hva det betyr |
|---|---|
| Et kort som ber om **Enheter i nærheten** | Tillatelsen er ikke gitt. **Gi tillatelse** ber om den; når Android slutter å spørre, blir knappen **Åpne innstillinger**. |
| **Bluetooth er av** | Adapteren er deaktivert — kortet åpner Bluetooth-innstillingene. |
| **Bluetooth-søk krever også posisjonstjenester** | Bare Android 11 og eldre: tillatelsen er gitt, men systemets posisjonsbryter er av. |
| Ingen kort, og **Ingen Bluetooth-enheter sett** under overskriften | Ingenting på denne siden hindrer søket. Noden er utenfor rekkevidde, av, eller allerede koblet til et annet sted. |

Forklaringen står i kortet, ikke i søkeknappen: Å trykke på **Søk etter Bluetooth-enheter** etter at du har sagt nei én gang, spør Android igjen direkte.

### Tilkoblingsstatus

Ikonet for **Koble til**-fanen i navigasjonsfeltet viser tilkoblingstilstanden med farge:

| Ikon | Tilstand | Beskrivelse |
|------|-------|-------------|
| 🟢 | Tilkoblet | Aktiv forbindelse til noden. Merket viser transporten i bruk: Bluetooth, Wi-Fi eller USB |
| 🟠 | Kobler til | Kobler til, laster nodens konfigurasjon og nodeliste, eller kobler til igjen etter et brudd med en nedtelling til neste forsøk |
| 🔴 | Frakoblet | Ingen aktiv tilkobling, eller appen sluttet å prøve etter en feil. Trykk på **Koble til** for å prøve igjen |
| 🟡 | Enheten sover | En node med strømsparing kuttet Bluetooth-forbindelsen for å sove. Appen venter på at den skal våkne og koble til igjen, og feiler ikke |

Dette er de fire tilstandene appen modellerer. «Enheten sover» er normalt med strømsparende innstillinger og krever ingen handling.

Når den kobler til, viser en statusindikator gjeldende tilkoblingstilstand — trykk på **Stopp tilkobling** for å avbryte forsøket:

![Tilkoblingsstatus](../../assets/screenshots/connections_connecting.png)

Statuslinjen viser hvilket trinn som pågår: å koble til radioen, deretter laste konfigurasjonen og nodelisten. Et trinn som varer under et halvt sekund hoppes over i stedet for å blinke. Etter et brudd teller den ned til neste forsøk. **Venter på å koble til** betyr at noe annet i appen bruker forbindelsen, for eksempel en fastvareoppdatering over USB; tilkoblingen starter når det er ferdig. Når et forsøk mislykkes, forklarer en linje under det hvorfor:

| Melding | Hva du bør gjøre |
|---|---|
| Fant ikke radioen | Slå på noden og flytt deg nærmere. |
| Kunne ikke koble til | Koble noden fra andre apper eller enheter. Ellers: flytt deg nærmere, eller glem noden i Bluetooth-innstillingene og par på nytt. |
| Radioen må pares | Par når systemet spør, med PIN-koden på nodens skjerm, eller dens faste PIN-kode hvis en er satt. |
| Radioen avsluttet tilkoblingen | Vanligvis en manglende paring: prøv igjen og skriv inn PIN-koden når du blir bedt om det. |
| Paringen mislyktes | Sjekk PIN-koden og par på nytt. |
| Tilkoblingen brøt | Flytt deg nærmere. Appen fortsetter å prøve. |
| Bluetooth er av | Slå det på. På Android 11 og eldre nevner meldingen også posisjonstjenester, som søk krever der. |

Plattformens egen feiltekst går til applogg, ikke til kortet.

Når du er tilkoblet, viser tilkoblingskortet nodens navn og fastvareversjon, signalstyrken over Bluetooth, og LoRa-modemets forhåndsinnstilling og region, for eksempel «Long Range - Fast · USA». En node med egne modeminnstillinger viser **Egendefinert** i stedet for forhåndsinnstillingen. Trykk på forhåndsinnstillingsraden for å åpne LoRa-skjermen.

Når ingen node er valgt ennå, står det **Ingen enhet valgt** på tilkoblingskortet. Et panel uten noe å vise sier det under overskriften, med et hint:

| Panel | Hva det viser |
|---|---|
| Bluetooth | **Ingen Bluetooth-enheter sett**, og «Sørg for at du er innenfor rekkevidde av enheten.» Start et søk fra overskriften. |
| Nettverk | **Ingen nettverksenheter sett**, og «Sørg for at du er koblet til samme nettverk som enheten.» Vises bare mens ingenting er oppdaget og **Nylig brukte nettverksenheter** er tom. **Legg til enhet manuelt…** står under den. |
| USB | **Ingen USB-enheter oppdaget**, og «Koble til en enhet med en USB-datakabel for å bruke seriell.» I en nettleser: **Ingen seriell enhet lagt til**, med en henvisning til **Legg til seriell enhet…**. |

### Feilsøking av Bluetooth

- **Fant ikke noden:** Slå Bluetooth av og på igjen. På Android 11 og eldre, sjekk også at systemets posisjonstjenester er på. Disse versjonene gir ikke søkeresultater uten dem.
- **Bluetooth-søket kunne ikke starte:** Prøv igjen, og slå Bluetooth av og på hvis det gjentar seg.
- **Tilkoblingen brytes:** Flytt deg nærmere noden; se etter interferens.
- **Paring mislyktes, eller paringen ble ikke fullført:** Sjekk at tillatelsen **Enheter i nærheten** er gitt, og par deretter på nytt.
- **Paring ble avvist:** Glem enheten i Android-innstillingene for Bluetooth og prøv igjen.
- **Kunne ikke etablere en stabil tilkobling etter gjentatte forsøk:** Appen sluttet å prøve etter tre mislykkede håndtrykk. En node som stadig feiler her krasjer vanligvis ved gjenoppkobling. Slå av strømmen til noden, og trykk deretter på den igjen på fanen **Koble til** for å starte et nytt forsøk.

## USB-seriell

USB-tilkoblinger gir et kablet alternativ, nyttig for skrivebord eller når Bluetooth ikke er tilgjengelig.

### Oppsett

1. Koble noden til telefonen med en USB-datakabel. Kabler som bare lader har ingen datalinjer, og en node på en slik kabel vises aldri i listen.
2. Appen ber om USB-tillatelse. Trykk på **Tillat**.
3. Tilkoblingen opprettes automatisk.

> ℹ️ **Merk:** USB-tilkoblinger krever OTG-støtte på Android-enheter.

### Feilsøking av USB

- **USB-tillatelse nektet:** Koble noden fra og til igjen. Android spør igjen ved ny tilkobling.
- **Ingen node i listen:** Sjekk at kabelen overfører data og ikke bare strøm, og at telefonen støtter OTG.

## TCP/IP (nettverk)

Noen mesh-noder støtter Wi-Fi/Ethernet-tilkobling, som gjør det mulig med TCP-baserte tilkoblinger over ditt lokale nettverk. Kom først med noden på nettverket ditt. Koble til den over Bluetooth eller USB, åpne **Innstillinger → Enhetskonfigurasjon → Nett**, og under **Wi-Fi-valg** slå på **WiFi aktivert** og skriv inn **SSID** og **Passord**. Nett-skjermen vises bare for noder der maskinvaren støtter Wi-Fi eller Ethernet. Når noden har en adresse, kom tilbake og koble til den over nettverket.

### Koble til over nettverket

1. Sørg for at noden er på samme lokale nettverk som telefonen eller datamaskinen din.
2. På fanen **Koble til**, velg **Nettverk** i transportvelgeren.
3. Velg noden på en av to måter:
   - **Søk etter nettverksenheter**: slå dette på for å finne noder som annonserer seg selv på det lokale nettverket automatisk (mDNS / `_meshtastic._tcp`). Oppdagede enheter vises i listen; trykk på en for å koble til.
   - **Legg til enhet manuelt…**: skriv inn nodens IP-adresse (eller vertsnavn) og port (standard: `4403`), eller en `ws://`- eller `wss://`-URL for å nå den over WebSocket (se under).
4. Tidligere brukte nettverksadresser huskes under **Nylig brukte nettverksenheter** for gjenoppkobling (trykk og hold for å fjerne en).

### WebSocket

En node der fastvaren serverer WebSocket-API for telefonen svarer på `/api/v1/ws`. Utgitt fastvare serverer det ikke ennå. Skriv inn adressen som en URL, for eksempel `ws://192.168.1.50` eller `wss://meshtastic.local:9443`. Stien er `/api/v1/ws` som standard, og porten står i URL-en, så portfeltet brukes ikke. Noder bruker et selvsignert sertifikat som appen ikke stoler på, så på Android og skrivebord kobler du til med `ws://`.

Hvis noden ikke har noe på `/api/v1/ws`, sier appen at fastvaren ikke støtter WebSocket-tilkoblinger ennå, og at du bør oppdatere fastvaren eller koble til over TCP. Hvis den nekter tilkoblingen av en annen grunn, eller adressen har en annen sti, sier appen at du bør sjekke at stien er `/api/v1/ws` og at nodens fastvare har WebSocket-API-et. Appen avviser en WebSocket-adresse på port `4403`, nodens TCP-API, og en adresse der skjemaet ikke passer til porten: `ws://` på `443` eller `9443`, portene fastvaren bruker for TLS. Adresser som bare skiller seg i store/små bokstaver i skjemaet eller verten, eller i en standardport (`80` for `ws://`, `443` for `wss://`), er samme enhet.

Nettverksoppdagelse bruker mDNS, som bare fungerer når både telefonen og noden er på samme undernett. Hvis telefonen ikke er på Wi-Fi i det hele tatt, advarer appen om at et nettverkssøk kanskje ikke finner noe. På Android 17 og nyere trenger appen **tillatelsen for lokalt nettverk** for å nå en node på ditt eget Wi-Fi i det hele tatt, ikke bare for å oppdage den, så å skrive inn adressen for hånd omgår ikke en avslått tillatelse. Gi den fra kortet på Nett-panelet, eller fra delen **Tillatelser** i **Innstillinger**. En node på en offentlig adresse, eller nådd over et VPN, trenger ingen tillatelse.

### Når du bør bruke TCP

- Noden er på samme lokale nettverk
- Testing med en simulert node
- Miljøer der Bluetooth har interferensproblemer

### Wi-Fi-klargjøring for mPWRD-OS

**Innstillinger → Wi-Fi-klargjøring for mPWRD-OS** er et eget, smalere verktøy. Det sender Wi-Fi-innloggingsdata over Bluetooth til **mPWRD-OS**-enheter bare, ved hjelp av deres egen protokoll. Det konfigurerer ikke Wi-Fi på en vanlig mesh-node. Det er tilgjengelig på Android, skrivebord og nett.

1. Åpne skjermen og vent mens appen søker over Bluetooth, og trykk deretter på enheten din i listen. Hver rad viser enhetens navn og signalstyrke, og Bluetooth-adressen der plattformen rapporterer en (Android, og skrivebord på Linux). På macOS, iOS og i nettleseren skjuler plattformen adressen, så velg etter navn. Trykk på **Søk på nytt** hvis enheten ikke står i listen. I en nettleser åpner **Velg enhet** nettleserens egen liste.
2. En lenke som angir en enhet etter adresse viser den adressen og knappene **Koble til** og **Avbryt** først. Sammenlign adressen med den på enheten, og trykk deretter på **Koble til**. Der plattformen ikke rapporterer adresser, kan ikke lenken brukes: skjermen sier det, og du velger enheten selv.
3. Trykk på **Søk etter nettverk**, og velg deretter et nettverk fra **Tilgjengelige nettverk**, eller slå på **Skjult nettverk** og skriv inn navnet i **Nettverksnavn (SSID)**.
4. Skriv inn **Passord** og trykk på **Bruk**.
Når enheten blir med på nettverket, viser skjermen **Enhet tilkoblet** med dens **IP-adresse** (**IP utilgjengelig** når den ikke rapporterte en), og et kort **Fullfør oppsett av enhet** med standardinnlogging og en knapp **Åpne SSH-klient**. Logg inn over SSH for å endre standard brukernavn og passord.

Hvis søket melder **Fant ingen nettverk** eller mislykkes helt, flytt telefonen nærmere enheten og søk på nytt. Hvis **Kunne ikke bruke Wi-Fi-konfigurasjonen** kommer tilbake, sjekk passordet og prøv igjen.

## Etter den første tilkoblingen

Å være tilkoblet er ikke det samme som å kunne sende.

En node forlater fabrikken uten LoRa-region satt, og den sender ikke før du setter en. Første gang du kobler til en slik node, åpner appen et veiledet oppsett, og fanen **Koble til** viser et kort **Velg region** som åpner det igjen. Oppsettet åpner med en introduksjon (**Neste**, eller **Ikke nå** for å avslutte) og tar deg gjennom fire valg før et sammendrag:

1. **Region.** Søk i listen etter regionen du er i. Appen foreslår den som passer til språk- og regioninnstillingene dine; bekreft den eller velg en annen. **Neste** er utilgjengelig til en region er valgt.
2. **Forhåndsinnstilling.** Modem-forhåndsinnstillingen setter rekkevidde og hastighet på mesh, og alle på et mesh bruker samme. **Lagre** skriver region og forhåndsinnstilling sammen. På fastvare eldre enn 2.8 starter noden på nytt etter lagring, og oppsettet fortsetter når den kobler til igjen.
3. **Navn.** Skriv inn navnene andre ser i nodelistene og på kartene sine. På fastvare som tilbyr det, har siden også en **Statusmelding**. **Lagre** skriver navnene, og **Hopp over** går videre uten å lagre. Lisensierte operatører hopper over denne siden.
4. **Mesh i nærheten.** På en node med [Mesh-fyr](discovery#mesh-fyr)-modulen, slå på **Lytt etter fyr** for å holde invitasjoner fra mesh i nærheten, og trykk deretter på **Bli med** eller **Legg til kanal** på en du har hørt.

Oppsettet skriver bare til noden du er tilkoblet, og bare mens den tilkoblingen holder. Hvis du lukker oppsettet, åpner appen det ikke igjen for den noden av seg selv. Når regionen er satt, vises ikke kortet lenger. Innstillingsskjermen har en rad for din egen node som sier **Klargjør radio** til regionen er satt, og **Rediger radioinnstillinger** etterpå.

Når regionen er satt, varsler fanen også hvis noden bare kan motta: et kort **Sending er deaktivert**, med teksten «Denne enheten kan motta, men sender ikke noe over LoRa.» Trykk på det for å åpne LoRa-skjermen og slå **Sending aktivert** på igjen. En usatt region stopper allerede noden fra å sende, så appen nevner det først og holder sendekortet tilbake til du har satt en region.

Disse kortene vises bare for noden du er tilkoblet til, når den ikke er i administrert modus og innstillingene kan endres.

For mer informasjon, se [Innstillinger — Radio og bruker](settings-radio-user#lora-konfigurasjon).

### Transparent modus

En node i transparent modus er radioen for et annet program, for eksempel meshtasticd. Den sender rå LoRa-rammer videre til det programmet og gjør ikke noe annet, så meldinger, posisjoner, nodeoppdateringer og fjernadministrasjon fungerer ikke fra appen.

Når du kobler til en node som har transparent modus på, viser appen et varsel med to valg:

- **Slå av** fjerner transparent modus og lar alle andre LoRa-innstillinger være som de var. Dette stopper enhver vert som bruker noden som sin radio. Appen melder suksess når noden bekrefter at innstillingen er av. Hvis noden fortsatt melder at den er på, eller ikke svarer, sier varselet det og tilbyr **Prøv igjen**.
- **La stå på** lukker varselet. Et kort **Transparent modus er på** blir stående på fanen **Tilkoblinger** resten av tilkoblingen; trykk på det for å åpne varselet igjen. Varselet kommer også tilbake neste gang du kobler til noden.

Mens transparent modus er på, erstattes meldingsskriveren av en linje om at sending er av, og et nytt sendeforsøk eller en reaksjon avvises med samme begrunnelse. Et svar skrevet i et meldingsvarsel avvises også, og et varsel sier hvorfor.

Du kan også endre innstillingen under **Innstillinger → LoRa**, i kortet **Avansert**, for noden du er tilkoblet. Å slå den av der bekreftes på samme måte: varselet leser innstillingen tilbake og melder resultatet. Å slå den på bekreftes også: lagringen er ferdig når noden melder transparent modus på. Fastvare som ikke støtter transparent modus ignorerer innstillingen, og lagringen sier det.

Når du erstatter kanalene dine fra en lenke eller QR-kode, eller importerer en konfigurasjonsfil, forblir transparentmodus som den er på noden.

## Adaptive varsler

På Android 16 og nyere har **Innstillinger** en rad for **Adaptive varsler** rett over infoseksjonen (ved siden av appens varselhåndtering). Den legger én ting du velger i statuslinjen og tjenestevarselet:

- **Mesh-status:** alt om noden din — tilkoblingen, hvor mange noder som er på nett, uleste meldinger, batteri, oppetid, kanalbelastning og luftetid, trafikk (sendt, mottatt, feil, duplikater, videresendt), støynivå og maskinvarebelastningen: prosessor (CPU), RAM, flash, PSRAM og Wi-Fi-signalstyrke (alt det noden rapporterer). Statuslinjen viser nodene på nett, for eksempel `5/12`.
- **Følg en node:** den valgte nodens batteri, signal, rolle, kanalbelastning og luftetid, trafikk og belastning på prosessor og minne (det noden sist sendte), når den sist ble hørt, dens hopp og avstanden fra noden din. Statuslinjen viser batteriet, eller hvor lenge siden den ble hørt når den ikke rapporterer batteri. Velg noden fra en liste med favoritter først, deretter den sist hørte, eller søk etter den med navn.

Trykk på raden for å starte en, bytte til den andre, eller stoppe den. Bare én kjører om gangen, og den er av til du starter den. På en nodes detaljer starter **Følg i adaptive varsler** rett og slett å følge den noden.

Mens en kjører, sier raden hva den viser og har en knapp **Stopp**, og tjenestevarselet selv har en handling **Stopp adaptive varsler**. Begge avslutter den og lar radioen være tilkoblet; varselet går tilbake til vanlig tilkoblingstilstand og mesh-statistikk.

Et brudd i forbindelsen holder den i gang og viser tilkoblingstilstanden til noden er tilbake. Å koble fra, bytte node, eller slette eller ignorere den fulgte noden stopper den. Hvis raden sier at adaptive varsler er slått av for appen, viser Android det som et vanlig varsel til du tillater dem i systeminnstillingene.

## Oppførsel ved gjenoppkobling

Appen kobler til den sist valgte noden ved oppstart. Du kan bytte transport fra fanen **Koble til** når som helst.

En node betjener bare én WebSocket-tilkobling om gangen. Når en annen app tar den («En annen app tok WebSocket-tilkoblingen til denne radioen»), eller noden lukker den på grunn av en melding som var for stor, kobler ikke appen til igjen av seg selv, selv når nettverket kommer tilbake. Koble til igjen fra fanen **Koble til** for å ta den tilbake.

For å koble fra, trykk på frakoblingsknappen på fanen **Koble til**:

![Koble fra noden](../../assets/screenshots/connections_disconnect.png)

## Hurtiginnstillingsflis

På Android kan du legge til en flis **MT_SW_APP** i hurtiginnstillingene: dra ned varselpanelet, trykk på redigeringsknappen (blyant), og dra flisen på plass.

- **Tilkoblet** — flisen er på og viser nodens korte navn. Trykk for å koble fra, det samme som frakoblingsknappen på fanen **Koble til**.
- **Kobler til** — flisen er på og står «Kobler til». Trykk for å avbryte.
- **Frakoblet** eller **Enheten sover** — flisen er av. Trykk for å koble til den noden du valgte sist.
- **Ingen enhet valgt** — trykk på flisen for å åpne fanen **Koble til** og velge en node.

Å koble fra glemmer den valgte noden, så etter en frakobling åpner flisen fanen **Koble til**. Hvis Android ikke lar appen koble til i bakgrunnen, åpner flisen appen i stedet, og tilkoblingen starter derfra. På en låst telefon ber flisen deg låse opp først.

## Skrivebordstilkoblinger

På skrivebord (Linux/macOS/Windows) støtter appen:
- **Bluetooth (BLE)** — via Kable-biblioteket; fungerer på macOS, Linux og Windows
- **USB-seriell** — primær kablet tilkoblingsmetode
- **TCP/IP** — for noder tilkoblet nettverket, eller [WebSocket](#websocket) med en `ws://`-URL

Se [Skrivebordsappen](desktop) for plattformspesifikke detaljer og tastatursnarveier.

## Nettleser-tilkoblinger

Nettappen når en radio gjennom nettleserens egne Bluetooth- og seriell-API-er, og over [WebSocket](#websocket) på nettverket, så det den tilbyr avhenger av nettleseren:

| Transport | Fungerer i |
|---|---|
| Bluetooth | Chrome, Edge og Opera på Windows, macOS, ChromeOS og Android. Chrome på Linux krever `chrome://flags/#enable-experimental-web-platform-features`. |
| USB-seriell | Chrome, Edge og Opera på en datamaskin. |
| Nettverk | Alle nettlesere, til en node som serverer WebSocket-API-et for telefonen. En nettleser kan ikke åpne TCP-tilkoblingen på port `4403`. |

Velgeren viser bare transportene denne nettleseren har, og et kort sier hva som mangler og hvilke nettlesere som har det. Firefox og Safari har verken Bluetooth eller seriell, så de tilbyr bare **Nettverk**.

- **Bluetooth:** **Søk etter Bluetooth-enheter** åpner nettleserens enhetsvelger. Å velge en node der er valget, og appen kobler til med en gang. En node som må pares får systemet til å spørre etter PIN-koden, den på nodens skjerm eller dens faste PIN.
- **USB-seriell:** nettleseren viser bare portene du har tillatt dette nettstedet å bruke, så en tilkoblet node vises ikke av seg selv. **Legg til seriell enhet…** åpner nettleserens portvelger, filtrert til USB-seriell-brikkene og kortene mesh-noder bruker, og kobler til porten du velger. **Vis alle serielle porter…** åpner den ufiltrert. Et kjent kort vises med navn, for eksempel RAK4631, og andre porter med brikke- eller USB-ID.
- **Nettverk:** **Legg til enhet manuelt…** tar en `ws://`- eller `wss://`-URL, eller bare en vert. En ren vert på port `443` eller `9443`, portene fastvaren bruker for TLS, kobler til med `wss://`, og på port `80` med `ws://`; på en annen port bruker den `wss://` når siden selv ble åpnet over `https://`, og ellers `ws://`. På meshtasticd bruk port `9443`: dens vanlige `HTTPPort` lytter bare på selve noden med mindre `HTTPBindAll` er satt. En IPv6-adresse skrives i hakeparenteser, for eksempel `[fd00::1]`. Det finnes ikke noe nettverkssøk i en nettleser. En `wss://`-adresse krever at nodens sertifikat er godkjent først: åpne `https://` og nodens adresse og port i en fane, for eksempel `https://192.168.1.50:9443`, og godta advarselen. Chrome spør om tillatelse til lokalt nettverk første gang en side åpnet over `https://` når en node; noen nettlesere blokkerer en `ws://`-adresse fra en slik side, så bruk `wss://` der. En nettleser forteller ikke siden hvorfor en WebSocket mislyktes, så appens melding lister opp hva du bør sjekke for adressen den prøvde.

## Relaterte emner

- [Komme i gang](onboarding) — førstegangsoppsett og tillatelser
- [Innstillinger — Radio og bruker](settings-radio-user) — Bluetooth-, region- og nettverkskonfigurasjon
- [Meldinger og kanaler](messages-and-channels) — send din første melding når noden er tilkoblet
- [Noder](nodes) — se hvem andre som er på mesh-nettet ditt
- [Skrivebordsappen](desktop) — tilkoblingsdetaljer for skrivebord
- [Støttede enheter](https://meshtastic.org/docs/hardware/devices) — full liste over kompatible noder på meshtastic.org
