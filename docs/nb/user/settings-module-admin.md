---
title: Innstillinger — moduler og admin
parent: User Guide
nav_order: 8
last_updated: 2026-12-27
description: Konfigurer valgfrie funksjonsmoduler (MQTT, telemetri, hurtigmeldinger, TAK og mer) og utfør administrasjon av enheten.
aliases:
  - modules
  - module-config
  - administration
---

# Innstillinger — moduler og admin

Konfigurer valgfrie funksjonsmoduler og utfør administrasjon av enheten. Moduler utvider MT_SW med spesialiserte funksjoner — hver kan slås av eller på uavhengig av de andre.

Aktiver bare modulene du bruker. Å slå av ubrukte moduler reduserer luftbruk, sparer batteri og gjør oppsettet enklere. En modul du forventer, kan mangle av tre grunner: nodens rolle slår den ikke på, fastvaren din er eldre enn utgaven som la til den, eller fastvarebygget utelater den for denne maskinvaren.

Modulinnstillinger bruker et kortbasert oppsett med bryterknapper, nedtrekkslister, tekstfelt og glidere:

![A toggle setting in the on position](../../assets/screenshots/settings_switch.png)

![A dropdown setting, expanded to show its list of options](../../assets/screenshots/settings_dropdown.png)

![A text field setting with a value entered](../../assets/screenshots/settings_text_field.png)

![A module settings card with its title and grouped controls](../../assets/screenshots/settings_titled_card.png)

## Modulkonfigurasjon

Alle moduler ligger under **Settings → Module configuration**.

Når du lagrer en modulskjerm, starter noden på nytt: knappen viser **Save & restart**, og noden er utilgjengelig i noen sekunder etterpå. External Notification og Mesh Beacon er unntakene: knappen deres viser **Save**. External Notification kan fortsatt starte noden på nytt ved noen endringer, mens en endring i Mesh Beacon gjelder uten omstart.

### MQTT-modul

Kobler mesh-meldinger til og fra en MQTT-megler for internettforbindelse. Slik utvider du mesh-nettet ditt utenfor LoRa-rekkevidde, eller kobler det til systemer for hjemmeautomasjon.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Address | MQTT-meglerens adresse | `mqtt.meshtastic.org` |
| Encryption Enabled | Publiser pakker som fortsatt er kryptert med kanalnøkkelen | På |
| JSON Output Enabled | Publiser og les MQTT-meldinger som JSON. Vises bare for en node med fastvare eldre enn 2.8, som fjernet JSON-støtte, eller mens innstillingen fortsatt er på | Av |
| Map Reporting | Publiser posisjon til det offentlige kartet — se kortet for kartrapportering som følger | Av |
| MQTT Client Proxy | La den tilkoblede appen bære nodens MQTT-trafikk, i stedet for at noden selv når megleren | Av |
| MQTT Enabled | Slå MQTT-broen på | Av |
| MQTT proxy in this app | Appens del av **MQTT Client Proxy**: om denne appen fungerer som den reléen. Viser om reléet kjører, og kan bare slås på mens **MQTT Enabled** og **MQTT Client Proxy** begge er på. Se [MQTT](mqtt) | — |
| Password | Passord for pålogging | Den offentlige meglerens |
| Root Topic | Grunnstien for MQTT-emner | `msh` |
| TLS Enabled | Bruk en sikker tilkobling | Av |
| Username | Brukernavn for pålogging | Den offentlige meglerens |

Når du slår på **Map Reporting**, vises et samtykkekort med overskriften *Consent to Share Unencrypted Node Data
via MQTT*, med en bryter **I agree.** under. Resten av kortet finnes ikke på skjermen
før du har samtykket:

| Innstilling | Beskrivelse |
|---------|-------------|
| I agree. | Uttrykkelig samtykke til å sende nodedataene dine, inkludert en omtrentlig posisjon, ukryptert. Kartrapportering starter ikke uten det |
| Map Publish Interval | Hvor ofte det rapporteres. En nedtrekksliste med faste intervaller fra 1 time til 72 timer — kortere tilbys ikke |
| Precision slider | Glideren har ingen egen etikett. Den bestemmer hvor grovt posisjonen din publiseres, fra 12 til 15; linjen under viser *±* den resulterende avstanden, i dine egne enheter |

Se [MQTT](mqtt) for en detaljert brukerveiledning, med kryptering, personvern og oppsett av megler.

### Serial-modul

Slår på seriell portkommunikasjon for eksterne enhetstilkoblinger (GPS-moduler, sensorer eller egen maskinvare). Når den er på, kan nodens serielle port sende og motta protobuf- eller tekstdata, slik at eksterne mikrokontrollere eller datamaskiner kan kommunisere med mesh-nettet.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Baud | Portens hastighet, fra **110 Baud** til **921600 Baud** | Default |
| Echo | Send pakker du sender, tilbake over den serielle porten | Av |
| Mode | Hvilken protokoll porten bruker: **Default**, **Simple**, **Protobufs**, **Text Message**, **NMEA Positions** eller **CalTopo**, pluss `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` og `LOGTEXT` under deres navn i fastvaren | Default |
| Override Console Serial Port | Ta over porten feilsøkingskonsollen vanligvis bruker | Av |
| Receive data (rxd) GPIO pin / Transmit data (txd) GPIO pin | GPIO-pinner for den serielle forbindelsen | 0 |
| Serial Enabled | Slå på seriell kommunikasjon | Av |
| Timeout | Hvor lenge det skal ventes før mottatte data behandles som en komplett pakke. 0 bruker 250 ms | 0 |

### External Notification-modul

Styrer summer-, LED- eller vibrasjonsvarsler på nodemaskinvaren din. Nyttig for enheter som må signalere fysisk når en melding kommer — særlig nyttig for ubemannede eller utendørs installasjoner.

Det finnes to uavhengige utløsere — en innkommende **melding**, og et mottatt **bjelle**-tegn —
og hver kan styre LED-en, summeren og vibrasjonsmotoren hver for seg, noe som gir seks brytere. Fastvaren
slår på modulen og velger utgangene, på maskinvare med summer, vibrasjonsmotor eller varsel-LED;
ellers er alt av fra start.

| Innstilling | Beskrivelse |
|---------|-------------|
| Active | Om LED-pinnen er aktiv høy eller lav. Vises når **Output pin GPIO** er satt |
| Alert when receiving a bell / Alert GPIO buzzer when receiving a bell / Alert GPIO vibra motor when receiving a bell | Hvilke utganger som utløses ved et mottatt bjelle-tegn |
| Alert when receiving a message / Alert GPIO buzzer when receiving a message / Vibra Motor Alert | Hvilke utganger som utløses ved en innkommende melding |
| External Notification Enabled | Hovedbryter for modulen |
| GPIO Output Duration | Hvor lenge ett enkelt varsel varer |
| Nag Timeout | Gjenta varselet i så lang tid til det bekreftes. **Unset** slår av gjentakelsen |
| Output pin GPIO | Pinnen LED-en er koblet til |
| Output pin buzzer GPIO | Pinnen summeren er koblet til |
| Output pin vibra GPIO | Pinnen vibrasjonsmotoren er koblet til |
| Ringtone | Tonen som spilles på en PWM-summer, i RTTTL. Kan importeres fra en fil |
| Use I2S As Buzzer | Send varselet gjennom en I2S-lydutgang i stedet |
| Use PWM Buzzer | Driv summeren med PWM, som gir toner i stedet for én enkelt tonehøyde. Vises når **Output pin buzzer GPIO** er satt |

### Store & Forward-modul

Mellomlagrer meldinger for noder som var midlertidig frakoblet, og spiller dem av på nytt når disse nodene kobler seg til igjen. Viktig for mesh-nett der noder kommer og går i rekkevidde jevnlig — sikrer at meldinger ikke går tapt ved korte frakoblinger. En server trenger en ESP32 med PSRAM eller en Linux-node med `meshtasticd`. En node i rollen Router eller Router Late fungerer som server selv når serverinnstillingen er av.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| History Return Max | Flest lagrede meldinger som returneres per forespørsel. 0 bruker 25 | 0 |
| History Return Window | Hvor langt tilbake, i minutter, lagrede meldinger returneres fra. 0 bruker 240 | 0 |
| Number of records | Flest meldinger som lagres. 0 bruker tre fjerdedeler av ledig PSRAM | 0 |
| Send Heartbeat | Kunngjør jevnlig at denne noden er en store-and-forward-server | Av |
| Server | Fungere som store-and-forward-server for mesh-nettet | Av |
| Store and Forward Enabled | Slå på store and forward | Av |

### Range Test-modul

Automatisk verktøy for rekkeviddetest, for å vurdere linkkvaliteten mellom noder. Når den er på, sender noden jevnlig testmeldinger med tellere som øker. En mottakernode logger disse meldingene, slik at du kan gå eller kjøre bort og senere analysere på hvilken avstand meldingene sluttet å komme frem.

Range Test fungerer bare på en sikret primærkanal. Så lenge primærkanalen fortsatt bruker standard kanalnøkkel,
er intervall- og CSV-kontrollene deaktivert — du kan likevel slå av en modul som allerede er på — og ved lagring
slås modulen av med makt hvis primærkanalen er gått tilbake til
offentlig.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Range Test Enabled | Slå rekkeviddetesting på | Av |
| Save | Logg mottatte testdata som en CSV-fil på nodens eget filsystem. Bare ESP32-noder | Av |
| Sender Interval | Tid mellom testsendingene, valgt fra en nedtrekksliste med faste intervaller. **Unset** stopper sending | Unset |

### Telemetri-modul

Styrer hvilke telemetridata noden deler med mesh-nettet. Telemetri omfatter enhetens helse (batteri, oppetid) og data fra miljøsensorer (temperatur, luftfuktighet, trykk).

Hver av de fire måle-gruppene har sin egen bryter og sitt eget intervall, slik at du kan rapportere batterihelse ofte og
sensorer sjelden. Intervallene går fra 30 minutter til 72 timer.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Air Quality Metrics Enabled | Rapporter data fra partikkel- og CO₂-sensorer | Av |
| Air Quality Metrics Interval | Hvor ofte de rapporteres | — |
| Broadcast Device Metrics | Send enhetsmålinger til mesh-nettet. Når den er av, sendes de bare til tilkoblede klienter. Vises bare på fastvare 2.7.13 og nyere | Av |
| Device Metrics Interval | Hvor ofte batteri, oppetid og kanalutnyttelse rapporteres | — |
| Display Fahrenheit | Bruk °F på enhetens skjerm. Dette gjelder bare nodens skjerm — appen følger telefonens språk- og regionsinnstilling, se [Units & Locale](units-and-locale) | Av |
| Environment Metrics Enabled | Rapporter de tilkoblede miljøsensorene | Av |
| Environment Metrics Interval | Hvor ofte de rapporteres | — |
| Power Measurement Enabled | Rapporter spenning og strøm per kanal | Av |
| Power Metrics Interval | Hvor ofte de rapporteres | — |
| Power Screen | Vis også strømmålinger på enhetens skjerm | Av |
| Show air quality on device screen | Vis også luftkvalitetsmålinger på enhetens skjerm. Vises for fastvare 2.7.18 og nyere | Av |
| Show environment on device screen | Vis også miljømålinger på enhetens skjerm | Av |

Se [Telemetry & Sensors](telemetry-and-sensors) for støttede sensorer og anbefalte innstillinger.

### Canned Message-modul

Forhåndsdefinerte meldinger som kan velges med nodens fysiske knapper (for noder med dreiekodere, tastaturer eller lignende inndatamaskinvare). Definer en liste med hurtigmeldinger som kan sendes uten tilkoblet telefon — ideelt for feltbruk.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Clockwise Rotary Event / Counterclockwise Rotary Event / Encoder Press Event | Hvilken tastehendelse hver dreiekoder-handling gir: **None**, **Up**, **Down**, **Left**, **Right**, **Select**, **Back** eller **Cancel** | None |
| Messages | Liste med meldinger, én per linje | Tom |
| Pin A / Pin B / Press Pin | De tre pinnene dreiekoderen er koblet til | 0 |
| Rotary Encoder | Bruk en dreiekoder som inndataenhet | Av |
| Send Bell | Send et bjelle-tegn sammen med meldingen, så den mottakende nodens External Notification-modul kan lyde | Av |
| Up/Down/Select Input | Et eget, enklere inndataoppsett med opp-/ned-/velg-knapper i stedet for en koder | Av |

Noen kort med innebygde dreiekodere eller taster leveres med inndatainnstillingene allerede fylt ut. To eldre felt,
**Canned message enabled** og **Allow input source**, vises bare for en node med fastvare eldre enn 2.7,
eller mens de fortsatt har en verdi.

### Audio-modul

Codec2-lydstøtte for talekommunikasjon med lav båndbredde over mesh-nettet. Dette er en **eksperimentell** funksjon som koder tale til svært små datapakker med Codec2-kodeken. Den krever spesifikk maskinvare, en I2S-mikrofon og høyttaler, og talekvaliteten er lav.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Bitrate | Codec2-bitrate, fra **450 bps** til **3200 bps**. Lavere hastigheter bruker mindre båndbredde og gir dårligere lyd | Default |
| Codec2 Enabled | Slå lydmodulen på | Av |
| I2S Clock Pin | GPIO-pinne for I2S-bitklokken | 0 |
| I2S Data In Pin | GPIO-pinne for I2S-data inn | 0 |
| I2S Data Out Pin | GPIO-pinne for I2S-data ut | 0 |
| I2S Word Select Pin | GPIO-pinne for I2S word select | 0 |
| PTT Pin | GPIO-pinne for push-to-talk-knappen. 0 bruker GPIO 39 | 0 |

### Remote Hardware-modul

GPIO-styring over mesh-nettet. Lar en fjernnode lese eller skrive GPIO-pinner på en annen node — nyttig for å aktivere releer, lese brytere eller styre ekstern maskinvare på avstand.

> ⚠️ **Advarsel:** Hvis du slår på **Allow undefined pin access**, får fjernnoder tilgang til alle GPIO-pinner, noe som kan forstyrre nodens egen maskinvare. Slå det bare på for dedikerte GPIO-noder.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Allow undefined pin access | Tillat tilgang til alle GPIO-pinner (sikkerhetsrisiko) | Av |
| Available pins | Opptil 4 GPIO-pinner denne noden eksponerer for fjernlesing og -skriving | Ingen |
| Remote Hardware enabled | Slå fjern-GPIO-tilgang på | Av |

### Neighbor Info-modul

Kringkaster informasjon om naboer som hører denne direkte, slik at mesh-topologien kan kartlegges. Hver aktiv node deler jevnlig en liste over de andre nodene den kan høre, og signalkvaliteten deres.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Neighbor Info Enabled | Slå på kringkasting av naboinformasjon | Av |
| Transmit over LoRa | Kringkast også naboinformasjon over LoRa, ikke bare via MQTT og den tilkoblede appen. Ikke tilgjengelig på en kanal som bruker standard nøkkel og navn | Av |
| Update Interval | Hvor ofte naboslisten kringkastes, i sekunder. Minimum 4 timer | 0 (fastvarens standard) |

Se [Local Mesh Discovery](discovery) for hvordan du bruker naboedata til å utforske mesh-topologien.

### Ambient Lighting-modul

Styrer innebygde NeoPixel- eller andre adresserbare RGB-LED-er på støttet maskinvare. Kan brukes som visuelle statusindikatorer, varsellys eller dekorative effekter.

Velg fargen med fargeprøvens rad **Preset colors** eller glidere for **Red**, **Green** og **Blue**.
**Advanced** åpner tallfelt for de samme tre verdiene.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Current | LED-ens strømstyrke, 0 til 31 | 10 |
| LED State | Slå LED-en på eller av | Av |
| Red / Green / Blue | Enkeltverdier for fargekanalene, 0 til 255 | Avledet fra nodenummeret |

### Detection Sensor-modul

Gjør noden din til et bevegelses- eller dørvarslingssystem. Når en GPIO-pinne registrerer en endring i tilstand (bevegelse oppdaget, døren åpnet), sender noden en varselmelding over mesh-nettet.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Detection Sensor Enabled | Slå detekteringssensoren på. Den må også være på for noder som skal motta varslene dens eller vise loggen i diagram | Av |
| GPIO Pin to monitor | GPIO-pinnen sensoren er koblet til. 0 slår av modulen | 0 |
| Minimum time between detection broadcasts | Minste tid mellom varselkringkastinger | 0, som fastvaren behandler som 1 time (12 timer for Router-roller) |
| Name | Eget navn på denne sensoren, brukt i meldingene | Tom |
| Send Bell | Ta med et bjelle-tegn i varslene | Av |
| State Broadcast Interval | Hvor ofte sensorens tilstand sendes, enten noe ble oppdaget eller ikke. **Unset** sender bare ved deteksjon | Unset |
| Trigger Type | Hvordan pinnens tilstand blir til en detekteringshendelse: **High**, **Low**, **Rising Edge**, **Falling Edge**, **Either Edge High** eller **Either Edge Low** | High |
| Use Internal Pull-up | Slå på pinnens interne pull-up-motstand | Av |

### Paxcounter-modul

Personteller som bruker Wi-Fi- og BLE-probeforespørsler. Teller enheter i nærheten ved å lytte passivt etter probeforespørsler som telefoner og bærbare datamaskiner sender når de søker etter nettverk. Finnes bare på ESP32-enheter. Tallene er omtrentlige, siden én person kan ha flere enheter, så modulen passer til å anslå fottrafikk ved turstart eller arrangementssteder.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| BLE Threshold (dBm) | Samme grense for BLE-annonser | 0, som fastvaren behandler som −80 dBm |
| PAX Counter Enabled | Slå personteller på. Wi-Fi og Bluetooth må begge være av på noden for at den skal fungere | Av |
| Update Interval | Hvor ofte tellingene rapporteres | — |
| WiFi Threshold (dBm) | Ignorer Wi-Fi-probeer svakere enn dette, så fjerne enheter ikke telles | 0, som fastvaren behandler som −80 dBm |

### Status Message-modul

Statusmeldingen har ingen modulskjerm. Den redigeres sammen med resten av nodens identitet, på
[Settings — Radio & User](settings-radio-user#brukerprofil).

### Mesh Beacon-modul

Kringkaster en invitasjon til mesh-nettet ditt, og mottar invitasjoner fra andre. Oppføringen vises bare
på noder med fastvare 2.8.0 eller nyere. Se [Local Mesh Discovery](discovery) for hele
gjennomgangen.

### TAK-modul

Integrasjon med Team Awareness Kit for samvirke med ATAK og WinTAK. Oppføringen heter
**TAK (ATAK)**. To ting må stemme før den vises i modullisten: noden kjører
fastvare 2.8.0 eller nyere, og **Device Role** under **Settings → Device configuration → Device** er
satt til **TAK** eller **TAK Tracker**. Se [TAK Integration](tak) for detaljert oppsett og bruk.

## Administrasjon

### Fjernadministrasjon

Fjernadministrasjon endrer en annen nodes innstillinger over mesh-nettet. Målnoden må liste den offentlige nøkkelen til din node som en av sine **Admin Key**-oppføringer, satt på skjermen **Settings → Security** til noden.

1. Trykk på målnoden i nodelisten for å åpne detaljskjermen.
2. I kortet **Administration** trykker du på **Remote Administration**. Appen oppretter først en økt med noden og viser *Establishing remote session…*, og åpner deretter **Settings**.
3. Endre konfigurasjonen.
4. Trykk **Save** eller **Save & restart**. Endringene sendes over mesh-nettet.

### Enhetshandlinger

**Innstillinger → Administrasjon** har engangshandlinger, hver bak en bekreftelsesdialog som navngir noden den skal nå:

| Handling | Hva den gjør |
|---|---|
| Set time | Sender telefonens klokkeslett til noden |
| Reboot | Starter noden på nytt |
| Reboot into DFU mode | Starter en nRF52-node i bootloaderen, der den holder seg utenfor mesh-nettet til ny fastvare er flashet eller den tilbakestilles. På bootloader 2.6.0 og nyere starter den den installerte fastvaren etter 6 minutter uten oppdateringsaktivitet. Vises bare for nRF52-noder |
| Shutdown | Slår av noden |
| Factory reset | Setter alle innstillinger tilbake til fabrikkstandard |
| NodeDB reset | Tømmer nodedatabasen. Denne dialogen har en bryter **Preserve Favorites?** |

> ⚠️ **Advarsel:** Fabrikkinnstilling sletter alle innstillinger, kanaler og nøkler, og kan ikke angres. Før du tilbakestiller, bruk **Export configuration** for å lagre nodens innstillinger, og **Backup Keys** på skjermen Security for å lagre nøklene, så du kan legge begge tilbake etterpå.

### Sikkerhetskopi og gjenoppretting

**Settings → Backup & Restore** skriver hele konfigurasjonen til den tilkoblede noden til en fil med
**Export configuration**, og leser en lagret fil inn igjen med **Import configuration**.
Innstillinger for Traffic Management eksporteres, men brukes ikke ved import. Eksporter før en fabrikkinnstilling,
eller for å kopiere ett nodeoppsett over på en annen. Seksjonen vises bare for din egen node,
ikke ved fjernadministrasjon.

Den samme seksjonen sikkerhetskopierer appens egne data for en node: meldingene og nodene slik de er lagret i appen,
ikke nodens innstillinger.

- **Back up app data** lagrer disse dataene i en fil som er oppkalt etter noden og datoen. Den inneholder også turer med bilder, lagrede resultater fra planleggeren, enhetshistorikken, lagrede utbredelsesområder, importerte kartlag og assistentens samtaler og minne. Gjenoppretting legger dem til og sletter ikke de andre (listen over resultater fra planleggeren og historikken til samme enhet hentes fra kopien). Nedlastede kart, terreng, bygninger og modeller er ikke med i kopien.
- **Restore app data** erstatter appens meldinger og noder for den noden med en sikkerhetskopi, etter en bekreftelse. Den godtar bare
  bekreftelse. Den godtar en uskadet sikkerhetskopi fra denne versjonen av appen eller en eldre, men ikke
  fra en versjon med en nyere database.
  etter at du har startet appen på nytt og koblet til den noden igjen.

Begge kobler først fra noden, etter å ha spurt, og virker på dataene til noden som var tilkoblet.
Uten tilkoblet node virker de på noden som sist var tilkoblet.
De er deaktivert, med linjen
*Connect to a radio first. There is no app data to back up or restore yet.*, til appen har lagret data for en eller annen node.

### Avansert

**Settings → Advanced** samler verktøyene som leser eller skriver om lokal tilstand, og vises også
bare for din egen node: **Firmware Update** på maskinvare som støtter OTA, **Clean Node Database**,
**TAK Server**, **Local Mesh Discovery** og **Debug Panel**.

#### Clean Node Database

Rydder noder ut av nodedatabasen din — fra appens kopi *og* fra nodens egen, så dette er ikke bare en opprydding i
visningen. De to filtrene kombineres i stedet for å virke hver for seg; skjermen sier det som
*Selections are additive*.

- **Clean up nodes last seen older than N days** — brukes alltid. Glideren går fra 7 dager til 365 og starter på 30;
  med **Clean up only unknown nodes** på synker minimumsverdien til 0.
- **Clean up only unknown nodes** — begrenser den samme rydding til noder som aldri har sendt brukerinformasjonen sin.
  Aldersgrensen gjelder fortsatt i tillegg.

Skjermen viser nodene som står i kø for sletting når du endrer filtrene. **Clean Now** utfører rydding, etter en ny
bekreftelse, og det kan ikke angres. Favorittnoder, ignorerte noder og noder med en offentlig nøkkel
hørt de siste sju dagene fjernes aldri, uansett filtrene —
derfor kan køen være kortere enn du forventer.

#### Debug Panel

Åpner fanene **Packets** og **App logs** for visning, filtrering og eksport av diagnoseutdata. Se [Debug Logs](debug-logs) for hele gjennomgangen.

### App-innstillinger

Seksjonen **App** på skjermen **Settings** konfigurerer appen i stedet for noden, og vises
bare når din egen node er valgt. Den inneholder, i rekkefølge:

- **Allow analytics and crash reporting.** — velg å delta eller la være i diagnostikk. Bare Google Play-versjonen.
- **Provide phone location to mesh** — del denne telefonens posisjon når noden ikke har GPS-fiks.
  Det krever presis posisjon: med omtrentlig posisjon tillatt spør appen om presis når du slår det på.
  Når telefonen ligger stille, hviler GPS-en: etter tre fiks på rad i samme område, med den presisjonen noden deler sin posisjon med, slutter appen å be om posisjon til telefonen beveger seg, og noden fortsetter å kringkaste siste posisjon. GPS-en forblir på når ingen kanal deler posisjon, med full presisjon, i rollen Lost and Found, eller på en telefon uten bevegelsessensor.
- **Compact encoding for Cyrillic** — hvordan lignende tegn i navn håndteres.
- **Language**, **Theme** og **Units**. Foruten lys, mørk og dynamisk har **Theme** to **black and white**-temaer (lys: hvit bakgrunn og mørk tekst, mørk: svart bakgrunn og lys tekst). I dem er hele appen i gråtoner, inkludert signal, diagrammer, nodefarger og kartet. Dialoger og menyer kan fortsatt vise noen farger. **Units** er metrisk, imperisk eller følger systemet, og er
  innstillingen [Units & Locale](units-and-locale) sender deg til.
- **Show full message timestamps**.
- **Device DB cache limit** (Grense for enhetens DB-mellomlager), som setter hvor mange radioers databaser som blir liggende på denne enheten. Over grensen slettes databasen til radioen som er brukt sist, meldinger inkludert.
- **Export rangetest packets** (Eksporter rekkeviddetestpakker), **Export all packets** (Eksporter alle pakker) og **Export node database** (Eksporter nodedatabase). De to pakkefilene slutter med kolonnene **link**, **connected** og **replay**: hvordan radioen var tilkoblet, når tilkoblingen startet, og om radioen hørte pakken før appen koblet til. De er tomme på rader loggført av en versjon før 2.8.7.
- **Node Layout** — hvor mye detalj hver rad i nodelisten viser.
- **Wi-Fi Provisioning for mPWRD-OS** — se [Connections](connections).
- **Message Filter** — skjuler innkommende meldinger som inneholder ord du lister opp. Uten konfigurerte ord
  gjør den ingenting.
- **System AI** — vises bare der appfunksjoner er tilgjengelig; se
  [App Functions](app-functions).

En seksjon **Permissions** ligger over **App**, slik at en bruker som hoppet over en tillatelse under oppstarten
kan gå tilbake til den. **Information** ligger under den, med **Show Introduction**, **App Notifications**,
**System Settings**, **About**, appversjonen og **Chirpy Hop**, løpespillet. **Help & Documentation**
avslutter skjermen.

### Om

**Settings → About** viser appens egen identitet i stedet for nodens, i tre seksjoner:

- **What is MT_SW?** — en kort beskrivelse av prosjektet.
- **Apps** — åpnes med **Need Hardware?**, et roterende karusell med populære enheter som lenker til der du kan kjøpe en.
  Den viser også GitHub-depotet, den kjørende appversjonen og
  **Acknowledgements** (se neste avsnitt).
- **Project information** — lenker til nettsiden, til denne dokumentasjonen og til GNU GPL v3-lisensen
  appen er utgitt under.

Bunnteksten oppgir opphavsretten og at appen er fri programvare uten garanti, som du kan
videredistribuere under samme lisens.

### Acknowledgements

Åpnes fra **About**, og lister opp alle åpen kildekode-biblioteker appen inneholder, med lisensen deres,
generert ved bygging med AboutLibraries.

### Feilsøking av fjernadministrasjon

- **«Could not reach node — try again or move closer.»** Målet er kanskje utenfor rekkevidde eller frakoblet, eller det lister ikke den offentlige nøkkelen til din node som administratornøkkel. Sjekk **Admin Key**-oppføringene på målnoden.
- **«Connect to a radio to administer remote nodes.»** Din egen node er ikke tilkoblet. Koble den til igjen fra skjermen [Connections](connections).
- **Endringer virker ikke** — noen innstillinger krever omstart for å tre i kraft. Prøv handlingen Reboot etter lagring.

## Relaterte emner

- [Settings — Radio & User](settings-radio-user) — kjerneinnstillinger for node og brukerprofil
- [Module configuration reference](https://meshtastic.org/docs/configuration/module) — detaljert modulsdokumentasjon på meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — vanlige spørsmål på meshtastic.org
