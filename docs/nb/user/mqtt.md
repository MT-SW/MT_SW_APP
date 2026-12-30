---
title: MQTT
parent: Brukerveiledning
nav_order: 11
last_updated: 2026-12-26
description: Bro mesh-nettet ditt til internett — oppsett av MQTT-megler, krypteringslag og kartrapportering.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT kobler mesh-nettet ditt til internett, og gjør langdistansekommunikasjon mulig utenfor radiorekkevidde.

## Oversikt

MQTT-modulen kobler noden din til en MQTT-megler, slik at:
- Meldinger kan nå noder på andre fysiske mesh-nett via internett
- Integrasjon med hjemmeautomasjon og overvåkingssystemer blir mulig
- Nodeposisjoner kan publiseres på det offentlige mesh-kartet
- Egne datakjeder for logging og varsling kan bygges

## Slik fungerer det

```text
[Din node] → Radio → [Gateway-node med Wi-Fi] → MQTT-megler → [Ekstern gateway] → Radio → [Ekstern node]
```

En gateway-node med internettforbindelse (Wi-Fi eller Ethernet) publiserer mesh-meldinger til et MQTT-emne. Eksterne gatewayer som abonnerer på samme emne, sender disse meldingene inn i sitt lokale mesh-nett.

## Konfigurasjon

### Slå på MQTT

1. Gå til **Innstillinger → Modulkonfigurasjon → MQTT**.
2. Slå på **MQTT aktivert**.
3. Konfigurer forbindelsen til megleren:

| Innstilling | Beskrivelse | Standard |
|-------------|-------------|----------|
| **Adresse** | Vertsnavnet til MQTT-megleren. Tomt felt betyr den offentlige megleren | mqtt.meshtastic.org |
| **Brukernavn** | Autentisering mot megleren | meshdev |
| **Passord** | Autentisering mot megleren | large4cats |
| **Kryptering aktivert** | Publiserte pakker er fortsatt kryptert med kanalnøkkelen | Aktivert |
| **JSON-utdata aktivert** | Vises bare for en node med fastvare eldre enn 2.8, eller mens innstillingen fortsatt er på. Se [Meldingsformater](#meldingsformater) | Deaktivert |
| **TLS aktivert** | Sikker forbindelse til megleren | Deaktivert |
| **Rotemne** | Grunnemne for meldinger. Bokstaver fra alle skriftsystemer godtas. Et tomt felt bruker fastvarens standard | `msh`, som noden skriver om til `msh/<REGION>` når du setter en region mens den bruker den offentlige megleren |
| **MQTT-klientproxy** | Videresend MQTT gjennom den tilkoblede appen | Deaktivert |
| **Kartrapportering** | Rapporter posisjon til offentlig kart | Deaktivert |

Et rotemne som noden ville avvist, gjør feltet rødt og blokkerer **Lagre**: mellomrom eller kontrolltegn, `+` eller `#`, en avsluttende skråstrek, to skråstreker etter hverandre, eller et siste segment som er `2`. Feltet tar maks 31 byte (æ, ø og å teller som to), og tegn som skrives etter det ignoreres.

### Tilkoblingsstatus og testtilkobling

Øverst på MQTT-innstillingsskjermen vises statusen til videreformidleren denne appen kjører:
**Tilkoblet**, **Kobler til …**, **Kobler til på nytt …**, **Frakoblet**,
eller **Inaktiv**. Den står på **Inaktiv** når appen ikke videreformidler, noe
som inkluderer det vanlige tilfellet der noden når megleren over sitt eget
Wi-Fi eller Ethernet. Nodens egen forbindelse til megleren vises ikke her.

Når megleren godtar forbindelsen, men avviser et abonnement, nevner statusen de
avviste emnene og megleren begrunnelse: *Tilkoblet, men megleren avviste alle emner*
når ingenting ble godkjent, eller *Tilkoblet, men megleren avviste* etterfulgt av
emnene når bare noen ble avvist. En tilgangsliste i megleren er vanligvis årsaken.

**Test tilkobling** sjekker megleren før du lagrer innstillingene i noden, og skiller mellom feiltypene: at vertsnavnet ikke kan slås opp,
at TCP-forbindelsen nektes, at TLS mislykkes, at forsøket får tidsavbrudd,
eller at megleren avviser legitimasjonen din med en begrunnelse.

På skrivebord fungerer en megler hvis sertifikat kommer fra en privat sertifikatutsteder, når
operativsystemet stoler på den utstederen. Start appen på nytt etter at du har lagt den til.

I nettappen kan nettleseren bare nå en megler via WebSocket. Med en vanlig megleradresse, også `mqtt.meshtastic.org`, stopper
**Test tilkobling** og **Finn emner i nærheten** med meldingen
«En nettleser når MQTT bare via WebSocket. Sett meglerens adresse
til dens wss://-URL.», og det samme gjør statusen når **MQTT-klientproxy**
får appen til å videreformidle; uten den står statusen
på **Inaktiv**. Dette gjelder bare det appen selv kobler til; en node som når megleren via sitt eget Wi-Fi, påvirkes ikke.

### Finn emner i nærheten

Regionsemnet (`msh/US`) bærer alle gatewayer i regionen.
**Finn emner i nærheten**, under feltet for rotemne, lytter
til megleren i ett minutt og lister de smalere rotene som er i bruk rundt deg, med antall noder hørt på hver.

- **I nærheten** lister regionen, deretter landet når megleren viser at det er i bruk (`msh/EU_868/DE`), deretter din delstat eller provins
  og by, hentet fra nodens posisjon eller, hvis den mangler, fra posisjonen til telefonen eller datamaskinen du bruker. Stedsnavn kommer
  fra enhetens stedskoder der den finnes (Android), som kan slå dem opp på nettet; selve posisjonen når aldri megleren. Fellesskapsrøtter
hvis navn ikke sier hvor de er (`msh/US/DMV`) kommer etter når de dekker området ditt, fra en katalog appen oppdaterer fra Meshtastic-API-et.
- **Aktive emner** lister alle andre rotemner som er hørt. Røtter i din
  delstat eller by kommer først, deretter røtter i nabodelstater, og så resten.
- **Eget emne** tar hvilken som helst rot noden godtar: opptil 31 byte
  (bokstaver som æ, ø og å teller to), ingen avsluttende skråstrek, ingen
  `+` eller `#`. Forslagene beholder bokstavene fra stedet ditt, så en
rot som `msh/EU_868/NO/Østlandet` tilbys og lagres slik den er skrevet.

Finneren abonnerer bare og publiserer ingenting. Når du velger et emne,
fylles feltet for rotemne ut, og ingenting sendes til noden før du
lagrer. Den krever at LoRa-regionen er satt. Uten posisjon, eller på skrivebord, lister den fortsatt regionen og alle rotene den hører.

### MQTT-proxy i denne appen

Hvis noden din ikke har internett selv, kan den bruke appen som sin MQTT-gateway. Slå på **MQTT aktivert** og **MQTT-klientproxy** i modulkonfigurasjonen. Appen videreformidler da MQTT-trafikk mellom noden og megleren over telefonens eller datamaskinens internettforbindelse.

Bryteren **MQTT-proxy i denne appen** øverst på MQTT-innstillingsskjermen viser om denne videreformidleren kjører, og lar deg stanse den (eller starte den på nytt) med en gang, uten å redigere og lagre MQTT-konfigurasjonen til noden på nytt. Et rotemne som inneholder `+` eller `#`, stopper videreformidleren med **MQTT stoppet: rotemnet inneholder + eller #. Fjern det i MQTT-innstillingene.** Fjern tegnet, lagre MQTT-innstillingene, og slå videreformidleren på igjen når noden har koblet til på nytt.

På Android holder appen telefonen våken mens reléet er koblet til brokeren, slik at meldinger fortsatt videreformidles med skjermen av. Dette bruker mer batteri. Slå av bryteren når du ikke trenger reléet.

### Standard offentlig megler

Fellesskapet drifter en offentlig megler på `mqtt.meshtastic.org`. Den er ment for alminnelig bruk og testing.

Når denne appen videreformidler MQTT for noden, bruker forbindelser til den megleren alltid TLS på port 8883, selv om **TLS aktivert** er av. Denne oppgraderingen gjøres av appen selv, og bryteren sier det. En node som når megleren over sitt eget Wi-Fi eller Ethernet, tvinger ingenting: den bruker **TLS aktivert** slik den er lagret, så slå den på selv, ellers kobler noden til ukryptert på port 1883. For andre meglere avgjør bryteren i begge tilfeller. En port skrevet i adressen, som i `broker.example.com:8884`, beholdes; uten en port bruker TLS port 8883, og vanlige forbindelser bruker 1883.

> 🔒 **Personvern:** Meldinger på den offentlige megleren kan leses av alle som abonnerer. Bruk alltid kanalkryptering til private samtaler.

### Privat megler

For bedre personvern og kontroll kan du kjøre din egen MQTT-megler:
- Mosquitto (lettvektig, åpen kildekode)
- HiveMQ
- EMQX

Konfigurer noden til å peke på din private megler, med riktig legitimasjon.

## Kartrapportering

Når **Kartrapportering** er på, publiserer noden din jevnlig en kartrapport til megleren. Rapporten sendes ukryptert, uansett hvilke nøkler kanalene bruker, og inneholder node-ID, langt og kort navn, omtrentlig posisjon, maskinvaremodell, rolle, fastvareversjon, LoRa-region, modem-preset og navnet på hovedkanalen.

Når du slår det på, åpnes et samtykkekort. Slå på **Jeg godtar.** og velg et **Kartpubliseringsintervall** på én time eller mer — skjermen lagrer ikke før du har gjort det. En glidebryter uten egen etikett setter posisjonsnøyaktigheten fra 12 til 15, og appen viser resultatet som en ±-avstand, slik at du kan publisere en omtrentlig posisjon i stedet for en eksakt en.

Rapporter vises på [meshmap.net](https://meshmap.net) og lignende kartjenester i fellesskapet.

> 🔒 **Personvern:** En kartrapport kan leses av alle som abonnerer på megleren. La **Kartrapportering** være av hvis du ikke vil at din omtrentlige posisjon publiseres.

## Uplink vs. downlink

| Retning | Beskrivelse |
|---------|-------------|
| **Uplink** | Meldinger fra mesh-nettet → MQTT-megler |
| **Downlink** | Meldinger fra MQTT-megler → mesh-nettet |

Uplink og downlink er innstillinger per kanal, ikke innstillinger for MQTT-modulen. Åpne **Innstillinger → Kanaler**, trykk på kanalen, og bruk **MQTT-uplink aktivert** og **MQTT-downlink aktivert**. Hver kanal du vil bro ut, trenger uplink på, og hver kanal du vil at MQTT-trafikk skal injiseres i, trenger downlink på.

## Meldingsformater

Gatewayer publiserer pakker som binære mesh-protobufs på emnet `/2/e/`, som er det node-til-node-mesh-bridging bruker.

Fastvare 2.7 og eldre kan også publisere lesbar JSON på emnet `/2/json/` for mottakere utenfor mesh-nettet, for eksempel dashbord og hjemmeautomasjon, når `json_enabled` er på. Fastvare 2.8 fjernet JSON-støtten og ignorerer feltet. Appen viser **JSON-utdata aktivert** bare for en node med eldre fastvare, eller mens innstillingen fortsatt er på; og mens den er på, abonnerer appens egen MQTT-proxy også på emnet `/2/json/` og dekoder payloadene.

## Kryptering og personvern

Slik fungerer den lagdelte krypteringen:

1. **Kanalkryptering** skjer i mesh-nettet *før* MQTT. Har kanalen din en PSK, er MQTT-payloaden allerede kryptert — megleren og alle abonnenter ser bare chiffertekst.
2. **Kryptering aktivert** (modulinnstillingen) avgjør hvilken kopi av pakken gatewayen publiserer — det er ikke et ekstra lag. Lar du den stå på, mottar megleren pakken fortsatt kryptert med kanalnøkkelen din. Slår du den av, publiserer gatewayen den dekrypterte pakken, og alle som abonnerer på emnet kan lese meldingene dine i klartekst. Slå den bare av når du eier megleren og vil ha ukrypterte payloader til et dashbord.
3. **TLS** krypterer TCP-forbindelsen til megleren, og hindrer avlytting på nettverksnivå.

> 🔒 **Sikkerhet:** Den offentlige standardkanalen har en kjent nøkkel. Meldinger på standardkanalen som sendes via MQTT, er i praksis **ukryptert** — hvem som helst kan dekode dem. Bruk alltid en egen PSK til private samtaler.

## Beste praksis

- Bruk kanalkryptering (PSK) på kanaler som brobygger til MQTT
- Ikke aktiver MQTT på en node uten egen internettforbindelse med mindre **MQTT-klientproxy** er på (noden køer meldinger den ikke kan sende, og sløser med minne)
- Bruk en privat megler til sensitive installasjoner
- Vær oppmerksom på sendetid når du sender ned meldinger fra travle MQTT-emner — hver nedsendt melding bruker radioens sendetid på ditt lokale mesh-nett
- Vurder å bare bruke uplink hvis du bare vil overvåke mesh-nettet eksternt uten å sende meldinger tilbake

## Feilsøking

### MQTT kobler ikke til

- **Sjekk Wi-Fi** — gateway-noden må ha en aktiv internettforbindelse (Wi-Fi eller Ethernet). MQTT fungerer ikke over selve LoRa-radioforbindelsen.
- **Kontroller legitimasjonen** — med feil legitimasjon feiler de fleste meglere stille — sjekk for mellomrom på slutten.
- **Brannmur** — port 1883 (MQTT) eller 8883 (MQTT over TLS) må være åpne. Noen nettverk tillater bare nettrafikk (portene 80 og 443).
- **DNS-oppslag** — hvis du bruker et eget vertsnavn for megleren, kontroller at noden kan slå det opp. Prøv meglerens IP-adresse direkte.

### Meldinger blir ikke brobygget

- **Sjekk uplink/downlink-innstillingene** — hvis bare uplink er på, flyter meldinger fra mesh-nettet til MQTT, men ikke tilbake. Slå på downlink på den mottakende gatewayen.
- **Kanalmismatch** — begge gatewayene må dele samme kanal med samme PSK. En mismatch betyr at meldingene er kryptert med ulike nøkler og blir til søppel.
- **Emnemismatch** — begge gatewayene må bruke nøyaktig samme rotemne. På den offentlige megleren skriver en region om et standardrotemne til `msh/<REGION>` (for eksempel `msh/US`), så gatewayer i ulike regioner møtes ikke før du gir dem samme eksplisitte rot. Fastvare 2.8.0 og eldre skriver også om en rot som starter med `msh` på en privat megler.
- **Ignorer MQTT er på** — i en region med en grense for sendetid slår noden på **Ignorer MQTT** (LoRa-konfigurasjon, **Avansert**) når du setter regionen, og da dropper den alle pakker som kom til den via MQTT. Slå det av på de mottakende nodene, ikke bare på gatewayen.
- **OK til MQTT er av** — på en offentlig megler sender en gateway bare andre nodes pakker videre opp til megleren når avsendernoden har **OK til MQTT** (LoRa-konfigurasjon, **Avansert**) på. Din egen trafikk bygges alltid bro for; naboenes gjør det ikke før de har valgt det.

## Relaterte emner

- [Innstillinger — Moduler og admin](settings-module-admin) — referanse for MQTT-modulkonfigurasjon
- [Meldinger og kanaler](messages-and-channels) — kanalkryptering og oppsett av PSK
- [MQTT-integrasjonsguide](https://meshtastic.org/docs/software/integrations/mqtt) — detaljert MQTT-dokumentasjon på meshtastic.org
