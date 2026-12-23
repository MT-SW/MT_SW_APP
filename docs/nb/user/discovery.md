---
title: Lokal meshoppdagelse
parent: Brukerveiledning
nav_order: 12
last_updated: 2026-11-20
description: Utforsk meshnettet ditt — skanneren for lokal meshoppdagelse, rutesporing, naboekart og verktøy for å oppdage noder.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Lokal meshoppdagelse

Oppdagelsesverktøyene hjelper deg å forstå **hvordan** meshnettet ditt er koblet sammen — hvilke noder som kan høre hverandre, hvilke veier meldinger tar, og hvor det finnes flaskehalser eller svake lenker.

Appen tilbyr to utfyllende måter:

- **Lokal meshoppdagelse (skanner)** — en automatisk modus som bytter den tilkoblede noden din gjennom ulike LoRa-forhåndsinnstillinger, lytter på hver av dem og rangerer hvilken som fungerer best der du er.
- **Manuell utforskning** — rutesporing, naboinfo og nodelisten, som du kan bruke når som helst for å undersøke bestemte veier og topologien.

## Lokal meshoppdagelse (skanner)

Lokal meshoppdagelse er en egen skannemodus som hjelper deg å finne den beste LoRa-modemforhåndsinnstillingen for stedet ditt og se hvilke noder som er aktive på hver forhåndsinnstilling. Den bytter den tilkoblede noden din gjennom én eller flere forhåndsinnstillinger du velger, blir på hver i en fastsatt tid — lytter i en bestemt tid — for å samle pakker, og analyserer og rangerer deretter resultatene.

Koble til noden din, og åpne deretter **Innstillinger → Avansert → Lokal meshoppdagelse**. På Android vises seksjonen **Avansert** bare for en lokalt tilkoblet node, aldri over fjernadministrasjon, og den er nedtonet inntil appen er ferdig med å lese konfigurasjonen til noden. På en administrert enhet er oppføringene deaktivert, unntatt **Feilsøkingspanel**, som leser logger lokalt i appen og alltid er tilgjengelig. På datamaskin har lokal meshoppdagelse en egen oppføring på innstillingsskjermen, uten slik sperre.

Oppdagelsen endrer LoRa-innstillingene til noden mens den skanner, og gjenoppretter deretter den opprinnelige konfigurasjonen når den er ferdig.

Hver forhåndsinnstilling skannes på det offentlige meshnettet: standard frekvensplass for den forhåndsinnstillingen, dekodet med den offentlige standardkanalen. Hvis noden din bruker en egendefinert frekvensplass, bruker skanningen standardplassen og setter din plass tilbake når den er ferdig. Hvis hovedkanalen din har et egendefinert navn eller nøkkel, bytter skanningen den til den offentlige standardkanalen før den første forhåndsinnstillingsendringen, og gjenoppretter kanalen din når skanningen avsluttes — enten den fullføres, du stopper den, eller den mislykkes. Kanalendringer starter ikke noden på nytt, så dette skjer med en gang ved start og slutt av skanningen.

### Sette opp en skanning

Før du starter, still inn disse kontrollene:

| Kontroll | Beskrivelse |
|---------|-------------|
| **LoRa-forhåndsinnstillinger** | Velg én eller flere forhåndsinnstillinger å skanne. Oppdagelsen lytter på hver valgte forhåndsinnstilling etter tur. |
| **Lyttetid** | Tid å lytte på hver forhåndsinnstilling. Velg mellom 1, 5, 15, 30, 45, 60, 90, 120 eller 180 minutter. Lengre lyttetid samler flere pakker og gir et tydeligere bilde, men tar lengre tid. |
| **Hold skjermen våken** | Holder skjermen på under skanningen. Selve skanningen holder en CPU-vekklås hele tiden og viser et varsel **Skanner LoRa-forhåndsinnstillinger…**, så den fortsetter å samle data med skjermen av eller appen i bakgrunnen. |

Knappen **Start skanning** er deaktivert — med en forklaring på hvorfor — inntil skanningen kan kjøres. Vanlige grunner til at den er deaktivert:

- Noden er **ikke tilkoblet**.
- **Ingen forhåndsinnstillinger** er valgt for skanning.
- Den valgte forhåndsinnstillingen bruker **2,4 GHz**, som maskinvaren din ikke støtter.

### Fremdrift i sanntid

Mens en skanning kjører, viser oppdagelsen gjeldende trinn:

| Trinn | Hva som skjer |
|-------|------------------|
| **Forbereder skanning** | Lagrer den gjeldende LoRa-konfigurasjonen og hovedkanalen din, og gjør klart til å skanne. |
| **Bytter til \<forhåndsinnstilling\>** | Bytter noden til neste forhåndsinnstilling som skal testes. |
| **Kobler til igjen på \<forhåndsinnstilling\>** | Gjenoppretter forbindelsen etter forhåndsinnstillingsendringen. |
| **Lytter på \<forhåndsinnstilling\>** | Lytter på gjeldende forhåndsinnstilling for å samle pakker, med en nedtelling til neste trinn. |
| **Analyserer resultater** | Behandler de innsamlede pakkene og rangerer forhåndsinnstillingene. |
| **Gjenoppretter hjemmeforhåndsinnstilling** | Setter den opprinnelige LoRa-konfigurasjonen din tilbake. |
| **Avbryter skanning** | Du trykket **Stopp skanning**; delresultater lagres før den opprinnelige forhåndsinnstillingen gjenopprettes. |
| **Skanning mislyktes: \<årsak\>** | Skanningen kunne ikke fortsette — oftest fordi noden ikke kom tilbake innen ett minutt etter en forhåndsinnstillingsendring. Resultatene som er samlet så langt lagres, og den opprinnelige forhåndsinnstillingen gjenopprettes automatisk. |

![Nedtelling som viser gjenstående tid på gjeldende forhåndsinnstilling](../../assets/screenshots/discovery_dwell_progress.png)

Hvis en skanning avbrytes — appen lukkes, eller noden forsvinner — gjenoppretter appen den opprinnelige forhåndsinnstillingen og hovedkanalen din neste gang den kobler til den noden igjen, og sier fra at den har gjort det. Koble til samme node igjen for at det skal skje; inntil du gjør det, blir noden stående på den forhåndsinnstillingen og kanalen skanningen etterlot den på.

### Lese resultatene

Når skanningen er ferdig, viser oppdagelsen et resultatkort per forhåndsinnstilling den testet, pluss et samlet sammendrag.

![Resultatkort per forhåndsinnstilling med rangering og innsamlede målinger](../../assets/screenshots/discovery_preset_result.png)

Målingene inkluderer:

| Måling | Hva den forteller deg |
|--------|-------------------|
| RF-helse | Samlet kvalitet på radiomiljøet på den forhåndsinnstillingen. |
| Kanalbruk | Hvor travle luftbølgene var under lyttetiden. |
| Luftetid | Observert sendetid. |
| Direkte vs. videresendte noder | Hvor mange meshnoder som ble hørt direkte, og hvor mange via en repeater. |
| Dårlige / dupliserte pakker | Antall ødelagte og gjentatte pakker, som tyder på overbelastning eller interferens. |

Ekstra funksjoner tilgjengelig fra resultatene:

- **Skannehistorikk** — lagrede økter du kan se igjen; vis eller slett tidligere skanninger.
- **Oppdagelseskart** — et kart over nodene som ble funnet under skanningen.
- **Eksport av rapport** — eksporter en rapport som PDF på Android, eller som tekst på andre plattformer.

På **Google Play**-versjoner kan oppdagelsen lage et AI-sammendrag på enheten (Gemini Nano) av resultatene dine. FOSS-versjoner bruker alltid det algoritmiske sammendraget, fordi den varianten utelater den proprietære ML Kit-avhengigheten, slik at alle versjoner gir en lesbar tolkning av skanningen.

## Mesh-fyr

Mesh-fyr lar noder invitere andre til å bli med i meshnettet sitt. En node som sender fyr, kringkaster med jevne mellomrom en invitasjon — eventuelt med en kanal, region og modemforhåndsinnstilling — som nærliggende noder kan høre, selv før de deler en konfigurasjon.

Sett det opp under **Innstillinger → Modulkonfigurasjon → Mesh-fyr**. Oppføringen vises bare på noder med fastvare 2.8.0 eller nyere. En skrivebeskyttet rad **Region** øverst på skjermen viser regionen fyret annonserer: den regionen, og forhåndsinnstillingen, er alltid de noden selv bruker, slik at et fyr ikke kan invitere noen til innstillinger din node ikke kjører.

- **Lytt etter fyr** — motta invitasjoner kringkastet av andre noder.
- **Kringkast et fyr** — annonser dette meshnettet til nærliggende noder med jevne mellomrom, med en valgfri **Melding** på opptil 60 byte, et **Kringkastingsintervall** valgt blant faste intervaller mellom 1 time og 72 timer, og en **Tilbudt kanal** valgt fra nodens egne kanaler. Den tilbudte kanalen er påkrevd, og står som standard på hovedkanalen din. Over fjernadministrasjon tilbyr velgeren bare hovedkanalen.
- **Kringkastingsmål** — hvor fyret faktisk sender. Listen har alltid minst én rad: den første er fyrets egen sending, ikke et ekstra. Hver rad velger en **Kanal** og en **Sendeforhåndsinnstilling**. **Legg til mål** legger til en rad, og **Fjern mål** sletter en — å fjerne den siste raden erstatter den med en ny standardrad i stedet for å tømme listen.

To forhold hindrer oppsett av fyr:

- **Noden har ingen region satt.** Skjermen viser bare *Angi radioens region før du setter opp et fyr.* Sett regionen under **Innstillinger → LoRa** først.
- **Noden bruker egendefinerte LoRa-innstillinger.** Et fyr annonserer en modemforhåndsinnstilling for andre å bli med på, så en node med **Bruk forhåndsinnstilling** slått av har ingen standardforhåndsinnstilling å tilby. I den tilstanden kan **Kringkast et fyr** slås av, men ikke på, og kringkastingsinnstillingene er skrivebeskyttet. Å lytte etter fyr påvirkes ikke.

Mottatte invitasjoner vises som kort **Mesh-invitasjoner** på skjermen Oppdagelse. Hvert kort viser avsenderens melding, pluss den tilbudte kanalen, regionen, forhåndsinnstillingen og signalkvaliteten, med disse handlingene:

- **Bli med** — bytt til den tilbudte kanalen og forhåndsinnstillingen (innstiller noden på nytt og starter den på nytt). Når tilbudet samsvarer med din nåværende frekvensplass, legger handlingen **Legg til kanal** den til uten omstart.
- **Oppdag** — start en oppdagelsesskanning med den tilbudte forhåndsinnstillingen, så du kan undersøke det meshnettet før du blir med (vises bare når fyret tilbyr en forhåndsinnstilling).
- **Avvis** — ignorer invitasjonen.

Kanaler annonsert av fyr dukker også opp i skannerens oppsett som **Fyrkanaler** — velg en for å ta den med som skannemål.

En invitasjon til et meshnett din node allerede er på, undertrykkes: ingen kort, ingen varsel og ingen oppføring under **Fyrkanaler**. En kanal regnes som en du allerede har bare når både navnet og nøkkelen stemmer med en kanal på noden din — samme navn med en annen nøkkel er et annet meshnett, så den invitasjonen når deg fortsatt.

## Manuell utforskning

Følgende verktøy er tilgjengelige når som helst fra skjermene Nodeliste og Nodedetaljer. Bruk dem til å undersøke bestemte veier og bygge et bilde av topologien, ved siden av eller i stedet for en full skanning.

### Rutesporing

Rutesporing viser den nøyaktige veien en melding tar fra noden din til en hvilken som helst annen node i meshnettet, og er derfor det første verktøyet du bør ta frem når du feilsøker tilkoblingsproblemer.

#### Kjøre en rutesporing

1. Gå til **Noder** og trykk på noden du vil spore.
2. På nodens detaljskjerm finner du **Rutesporing** i seksjonen **Telemetri** og trykker på forespørselsknappen. Når et resultat kommer, åpner en andre knapp på samme rad rutesporingsloggen, der hvert hopp vises med signalkvaliteten sin.

#### Lese resultatene

Et rutesporingsresultat ser slik ut:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Hver `⇊`-linje mellom to noder er ett videresendingshopp, og SNR på linjen er kvaliteten på bare det segmentet. Appen farger den mot demoduleringsgulvet til forhåndsinnstillingen i bruk, ikke et fast tall: grønn over gulvet, gul innenfor 5,5 dB under det, oransje innenfor 7,5 dB, og rød utover det. Gulvet er −7,5 dB på Short Fast og forbedres med 2,5 dB per spreading-factor-trinn, så det er −17,5 dB på Long Fast — den samme SNR leses ulikt på ulike forhåndsinnstillinger. Se [Signalmåler](signal-meter). En forespørsel som også får et svar, legger til en andre blokk under **Route traced back to us:**.

| Hva du skal se etter | Hva det betyr |
|------------------|---------------|
| Alle hopp viser god SNR (grønn) | Sunn vei — meldinger flyter pålitelig |
| Ett hopp viser dårlig SNR (oransje eller rød) | Svak lenke — dette videresendingssegmentet er skjørt |
| Mange hopp (4+) | Lang vei — vurder å flytte en node for å korte den ned |
| Annen vei ved nytt forsøk | Meshnettet tilpasser seg — flere ruter finnes, et tegn på redundans |

Kjør rutesporing flere ganger i løpet av noen minutter, og vent ut nedkjølingen på 10 sekunder mellom forespørslene. Hvis veien endrer seg, har meshnettet redundante ruter, et tegn på et godt forbundet nettverk. En repeater som ikke registrerte seg selv i ruten, vises som **Ukjent hopp**.

#### Feilsøking med rutesporing

- **Ingen svar** — rutesporingen fikk ingenting tilbake. Målnoden kan være frakoblet, utenfor rekkevidde eller på en annen kanal. Sjekk at begge nodene deler minst én kanal med samme krypteringsnøkkel.
- **Begrenset (rate limited)** — noden din avslo forespørselen, fordi den sender én rutesporing hvert 10. sekund. Ringen på rutesporingsknappen teller ned til neste er tillatt.
- **Rutesporing avbrytes etter tidsfrist** — veien kan være for lang (overskrider hoppgrensen), eller en repeater er overbelastet. Prøv å øke hoppgrensen under **Innstillinger → LoRa**.
- **Kan ikke vise rutesporingskart fordi start- eller målnoden ikke har posisjonsinformasjon** — veien ble sporet, men én ende har aldri delt en posisjon.
- **Asymmetriske veier** — en rutesporing fra A→B kan ta en annen vei enn B→A. Dette er normalt — radiospredning er ikke alltid symmetrisk.

### Naboinfo

Naboinfo-modulen lar hver node kringkaste en liste over nodene den **kan høre direkte** (ett hopp). Når flere noder deler nabolistene sine, kan du sette sammen et topologikart over hele meshnettet.

#### Aktivere naboinfo

1. Gå til **Innstillinger → Modulkonfigurasjon → Naboinfo**.
2. Slå på modulen.
3. Still inn **Oppdateringsintervall**. Appen godtar det du skriver; fastvaren håndhever sitt eget minimum og tilbakestiller en verdi under det.
4. Slå på **Send over LoRa**. Uten den går nabolisten din bare til MQTT og til denne appen, aldri over luften.

Når den er aktivert og sender over LoRa, kringkaster noden din nabolisten sin med jevne mellomrom. Andre noder med naboinfo aktivert gjør det samme.

#### Se nabodata

- Åpne en nodes detaljskjerm og finn **Naboinfo** i seksjonen **Telemetri**. Raden vises når appen har mottatt den nodens nabolisten, eller mens naboinfo-modulen er på for din tilkoblede node. Forespørselsknappen ber noden om en fersk liste, og vises bare mens din tilkoblede node har modulen på, fordi fastvaren kaster naboinfo på en node som har den av. Loggknappen åpner nodens [naboinfologg](node-metrics#neighbor-info).
- Hver naboopføring viser noden som ble hørt direkte, og signalkvaliteten.
- Kombiner nabodata fra flere noder for å forstå hele meshtopologien.

> ℹ️ **Merk:** Naboinfo øker bruken av luftetid, fordi hver aktiverte node med jevne mellomrom kringkaster nabolisten sin. Fastvaren godtar ikke et kortere intervall enn 14400 sekunder (4 timer) av den grunn; på travle meshnett bør du la det stå på standardverdien 21600 sekunder eller øke den ytterligere.

### Nodelisten som oppdagelsesverktøy

Filtrering og sortering på nodelisten gjør den til et oppdagelsesverktøy i seg selv.

#### Finne nye noder

- Sorter etter **Sist hørt** for å se de nylig aktive nodene øverst.
- Slå på **Inkluder ukjente** for å se noder som har dukket opp i meshnettet, men ikke har sendt brukerinfo ennå — dette er ofte nystartede noder.

#### Vurdere tilkobling

- Sorter etter **Hopp unna** for å se hvilke noder som er direkte nåbare (0 hopp) kontra videresendt.
- Sorter etter **Avstand** for å finne nærliggende noder og bekrefte at de er nåbare.
- Bruk **Ekskluder MQTT** for å fokusere på noder som nås over LoRa (ikke via internettbroen).

#### Infrastrukturrevisjon

- Slå av **Ekskluder infrastruktur** for å se Router-, Router Late- og Klientbase-noder.
- Sjekk signalkvaliteten og tidspunktene for sist hørt for å bekrefte at infrastrukturnodene dine er friske.

Se [Noder](nodes) for fullstendige detaljer om filtrering og sortering.

## Tips for utforsking av meshnettet

- **Start med rutesporing** — den gir deg øyeblikkelig, handlingsrettet informasjon om en bestemt vei.
- **Aktiver naboinfo på nøkkelnoder** — spesielt routere, for å bygge et bilde av ryggraden.
- **Sjekk kartet** — nodeposisjoner på [Kartet](map-and-waypoints) sammen med signaldata hjelper deg å forstå hvorfor noen lenker er sterke og andre svake.
- **Sammenlign signal over tid** — bruk [Signalmåler](signal-meter)-veiledningen for å tolke SNR- og RSSI-verdier riktig.

## Relaterte emner

- [Noder](nodes) — nodelisten disse skanningene fyller
- [Kart og veipunkter](map-and-waypoints) — se oppdagede noder geografisk
- [Signalmåler](signal-meter) — tolk SNR og RSSI en skanning rapporterer
- [Innstillinger — moduler og admin](settings-module-admin) — konfigurer mesh-fyr- og naboinfo-modulene
- [Meldinger og kanaler](messages-and-channels) — bli med i et meshnett du fant og begynn å snakke sammen
