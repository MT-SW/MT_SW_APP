---
title: Oppdatering av fastvare
parent: User Guide
nav_order: 13
last_updated: 2026-12-18
description: Oppdater fastvaren på noden din over Bluetooth, Wi-Fi eller USB — OTA-prosess, versjonskanaler, kontroll før oppdatering og gjenoppretting.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Oppdatering av fastvare

Hold mesh-noden din oppdatert med nyeste fastvare for nye funksjoner, feilrettinger og sikkerhetsforbedringer.

## Se etter oppdateringer

1. Åpne **Settings** for den tilkoblede noden, og trykk under **Advanced** på **Firmware Update**. Oppføringen vises bare for noder som støtter OTA.
2. Skjermen åpnes med et kort for radioen din: bildet og navnet, fastvaren den kjører, og hvordan valgt utgave står seg: **Up to date**, **Version X is available** eller **Version X is older than this firmware** når installasjon ville nedgradere radioen. **Advanced** på kortet viser PlatformIO-målet og arkitekturen, til støtte.
3. Under kortet velger du en utgivelseskanal. Notatene for valgt utgave ligger under knappen **Update**. En nyere versjon står straks øverst og er valgt som standard, også for MT_SW_FIRMWARE, og nye kort i en utgivelse vises i listen uten at appen oppdateres.

![The radio card with an update available](../../assets/screenshots/firmware_radio_card.png)

Appen sier også fra når den tilkoblede noden er bak den siste stabile utgaven. Fanen **Connect** viser et kort **Firmware update available** som nevner installert og stabil versjon, og et varsel sier det samme én gang per node og utgave. Knappen viser **Update** når appen kan oppdatere noden over den nåværende tilkoblingen, og åpner skjermen Firmware Update med stabil utgave valgt. Den viser **Open MT_SW_APP Flasher** når appen ikke kan det.

## Oppdateringsmetoder

Skjermen Firmware Update velger metode ut fra hvordan noden er tilkoblet. Knappen **Update** har metodens ikon: Bluetooth, Wi-Fi eller USB.

| Tilkobling | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Nettverk | — | Wi-Fi OTA | — |
| USB | USB File Transfer | — | USB File Transfer |

Der tabellen ikke har en metode, sier skjermen at fastvareoppdateringer ikke støttes over denne tilkoblingen. Koble til på en annen måte, eller bruk [Web Flasher](https://flasher.meshtastic.org).

### OTA (Over-The-Air) via Bluetooth

Den vanligste oppdateringsmetoden for Android-brukere:

> ⚠️ **Advarsel:** Hvis du avbryter en fastvareoppdatering, kan noden miste evnen til å starte. Hold telefonen eller datamaskinen i nærheten, og la begge enhetene være påslått til oppdateringen er ferdig.

1. Sørg for at noden er tilkoblet via Bluetooth.
2. Gå til skjermen Firmware Update.
3. Velg **Stable**, **Alpha**, **Nightly** eller **Local File**, og velg deretter ønsket fastvareversjon.
4. Kontroller listen **Before you update, make sure that:** over knappen: radioen er ladet eller tilkoblet strøm, telefonen eller datamaskinen står nær den, og appen forblir åpen til oppdateringen er ferdig. Over Wi-Fi står den andre linjen «telefonen eller datamaskinen og enheten er på samme nettverk», over USB «kabelen er koblet til».
5. Trykk **Update**. Oppdateringen starter med en gang. Med **Erase device during update** på spør **Erase and update?** først. For **Local File** står knappen **Select Local File** og åpner filvelgeren.
6. Vent til oppdateringen er ferdig. Skjermen viser hvilket steg den er på: **Getting your radio ready**, deretter **Sending firmware**, og til slutt **Restarting your radio**. Mens appen snakker med radioen, viser **Details** hva den gjør akkurat da.

![The checklist above the Update button](../../assets/screenshots/firmware_checklist.png)

![Sending firmware, with the transfer's progress](../../assets/screenshots/firmware_sending.png)

Mens oppdateringen laster ned, behandles, lastes opp eller verifiseres, forblir skjermen på. Under en oppdatering, også under gjennomgangen av bootloaderen, spør systemets tilbake-knapp eller -bevegelse, og pilen i toppfeltet, **Stop update?** med **Stop** og **Keep going**. En node som er midt i en oppdatering, forblir i oppdateringsmodus til du fullfører eller gjenoppretter den. Du kan også trykke **Play Chirpy Hop** for å spille et kort løpespill: trykk for å hoppe, sveip ned for å dukke. Oppdateringens fremdrift forblir synlig over spillet, og tilbake går til oppdateringsskjermen. Når oppdateringen er ferdig eller mislykkes, stopper spillet og tilbyr **Back to update**. Beste poengsum lagres på denne enheten.

![Firmware checking for updates](../../assets/screenshots/firmware_checking.png)

Noen kort leveres med en bootloader som ikke kan ta imot en Bluetooth-oppdatering. For disse viser skjermen et advarselskort før du starter, med et hint for kortet der det finnes ett. **Don't show again for this device** skjuler det for den noden. Når en standard nRF-bootloader begrenser hvor raskt opplastingen kan gå, sier skjermen det under opplastingen, og igjen på suksessskjermen, med en lenke til Meshtastic nRF52 Bootloader, som gjør Bluetooth-oppdateringer mye raskere.

#### Erase device during update

Der appen tilbyr det, vises en bryter **Erase device during update** over oppdateringsknappen. Det er et valg per oppdatering, og det huskes aldri.

| Metode | Hva sletting gjør |
|---|---|
| BLE / Wi-Fi OTA | Tilbakestiller enheten til fabrikkinnstillinger når oppdateringen er verifisert. Alle innstillinger og Bluetooth-paringer fjernes. |
| USB | Tømmer enhetens flash helt og installerer deretter valgt fastvare fra bunnen av. |

Det tilbys ikke for en lokal fastvarefil eller under en gjenopprettingsoppdatering; USB-slettingen kjører vedlikeholdssekvensen nedenfor (Android og desktop). Over USB tilbys det bare for nRF52- og RP2040-noder, og når appen ikke kan slette en trygt, vises bryteren deaktivert med årsaken. Etterpå må enheten settes opp — og pares — på nytt.

### Ukjent maskinvare: velg type

Når appen ikke kan avgjøre hva maskinvaren er (et hjemmelaget kort / PRIVATE_HW, eller en port eller enhet valgt uten tilkobling), viser oppdateringsskjermen knappene **ESP32**, **nRF52** og **RP2040**. Valget bestemmer hvilket installasjonsprogram som brukes; deretter velger du din egen fil. En type som ikke kan flashes over den nåværende tilkoblingen, er gråtonet. Alle versjoner (kabel der systemet støtter det). Uten tilkobling vises knappene bare når du har valgt **Not on the list (DIY or other)** nederst i modellisten. Spørsmålet og det alternativet vises bare med lokal fil, siden det ikke finnes noe å laste ned for et slikt kort.

### ESP32 over Bluetooth uten tilkobling til appen

En fungerende ESP32 som ikke er koblet til appen, kan velges i Bluetooth-enhetslisten (fanen «Other device»), oppgis med modell, og flashes med en fil. Appen sender deretter enheten OTA-modus-kommandoen direkte og skriver filen over Bluetooth.

Det fungerer bare hvis enheten allerede har en OTA-partisjon (dette avhenger av hvordan den ble installert; appen kan ikke endre det). Uten den nekter enheten, og ingenting endres. Det fungerer heller ikke på en enhet med administrert modus slått på. Hvis det ikke finnes OTA-partisjon, koble enheten med kabel og gjør en full installasjon i appen (fabrikk / full fil, også din egen fulle fil fra vår distribusjon). En full installasjon sletter innstillinger, kanaler og nøkler, så lag en sikkerhetskopi av dataene dine først. Etterpå finnes OTA-partisjonen.

### OTA via Wi-Fi (ESP32 tilkoblet via nettverk)

Når en ESP32-node er tilkoblet over nettverk i stedet for Bluetooth, tilbyr appen **Wi-Fi OTA**, som sender den samme oppdateringen over TCP:

1. Koble til noden over nettverket (se [Connections](connections)).
2. Åpne skjermen Firmware Update og velg en versjon.
3. Trykk **Update**. Hold noden og telefonen eller datamaskinen på samme nettverk under hele overføringen.

Wi-Fi OTA installerer ESP32-appbildet, en `.bin`-fil, i stedet for `.uf2` som brukes ved USB-oppdatering. Appen velger riktig fil fra utgaven for deg.

#### Første gang på en ESP32 med MT_SW-fastvare: den fulle filen (`-full.bin`)

Oppdatering over lufta (OTA) fra denne appen fungerer på en ESP32 først etter at du én gang har flashet en spesiell full fil (`-full.bin`).

- Flash den filen fra en nettside: den opprinnelige web-flasheren eller en annen. Å flashe den fra denne appen fungerer ikke.
- **Advarsel:** filen sletter alle innstillingene på enheten. Lag først en sikkerhetskopi av innstillingene, flash deretter filen, og gjenopprett innstillingene.
- Etter det fungerer hver neste oppdatering over Wi-Fi fra denne appen.
- Hvis du allerede har flashet den opprinnelige fastvaren med web-flasheren og brukt slettealternativet, er dette dekket, og du kan oppdatere med en gang.
- Trenger du en `-full.bin` til enheten din, spør MT_SW-teamet og fortell dem hvilken maskinvare du har.

Den samme informasjonen vises på skjermen Firmware Update når du velger **Local File** for en ESP32.

### ESP32 over USB (Android og desktop)

**Valg og verktøy:** «Software update» eller «Full install»; avanserte innstillinger ligger bak tannhjulet.

**ESP32-verktøy (Android og desktop).** Automatisk sikkerhetskopi av innstillinger før flashing (kan slås av), kontroll at filen passer i partisjonen, full minnesikkerhetskopi til en fil, chipinformasjon og en seriell monitor. Ikke testet på en enhet. Sikkerhetskopier inneholder enhetsnøklene, så del dem ikke.

**Flere ESP32 USB-valg.** Bak ESP32-tannhjulet: komprimert opplasting (på som standard), hastighet opptil 921600, klare adresser for ekstra filer og minnesletting med bekreftelse. Flash-størrelsen leses fra chipen. Ikke testet på en enhet.

**Ren installasjon fra en utgave over USB.** Med full install på laster appen selv ned enhetens .factory.bin. Ikke testet på en enhet.

Koble enheten til med kabel, og koble til over USB. En vanlig programfil skriver bare programmet. Fabrikk- og fulle filer krever «Full install». Avansert modus tillater adresse, flere filer, sletting av flashen (bare full install) og raskere skriving. iPhone/iPad tillater ikke dette.

### Oppdatering via USB i appen

Når nRF52- eller RP2040-noden din er tilkoblet over **USB/serial** (i stedet for Bluetooth), tilbyr skjermen Firmware Update **USB File Transfer**. Appen starter enheten på nytt i oppdateringsmodus og viser deretter **Update over USB** som nummererte steg: det første, å sette radioen i oppdateringsmodus, er allerede gjort, og **Choose drive** ber om enhetens disk, deretter skriver appen `.uf2`-filen til den. På desktop heter dette steget **Save firmware** og lagrer filen via en filvelger. Dette alternativet vises bare på en USB/serial-tilkobling. Det er ikke tilgjengelig over Bluetooth, og ESP32-noder har ingen USB-oppdateringsvei i appen.

![Update over USB as numbered steps, as desktop shows them](../../assets/screenshots/firmware_usb_steps.png)

Web-appen kjører samme oppdatering over Web Serial: den starter noden på nytt i DFU-modus og lagrer `.uf2` via nettleserens lagre-dialog; velg nodens DFU-disk der. Der nettleseren ikke har lagre-dialog, kommer filen i stedet som en nedlasting, og oppdateringen er først ferdig når du kopierer den til den disken. Det er den eneste oppdateringen web-appen tilbyr; Bluetooth-oppdateringer og ESP32-noder krever Android- eller desktop-appen, eller [Web Flasher](https://flasher.meshtastic.org). Utgavelisten lastes bare ned på nettsteder som fastvarevertens tillater, så en selvhostet kopi av web-appen oppdaterer fra en lokal fil.

En leverandørs nRF-bootloader levert som `.zip` (f.eks. RAK WisBlock RAK4631) kan ikke kopieres til disken. Bruk appens oppgradering av bootloaderen, eller flash `.zip`-filen med et seriell DFU-verktøy som `adafruit-nrfutil`. En bootloader levert som `update-....uf2` **kan** installeres ved å kopiere den til disken; slik fungerer appens egen oppgradering av bootloaderen. Appen viser et hint når ruten bare via serie gjelder.

### Fabrikktilbakestilling og oppgradering av bootloader

På en **USB/serial**-tilkobling kan nRF52- og RP2040-enheter tørkes som en del av en oppdatering — det er valget **Erase device during update** som beskrives tidligere på denne siden. nRF52-enheter tilbyr i tillegg **Upgrade bootloader** der en oppgradert bootloader er publisert for kortet; RP2040-enheter kjører ingen Adafruit-bootloader, så de ser den aldri. Oppgraderingen installerer [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader)-utgaven som er nevnt på kortet.

Begge fungerer på Android og desktop (på desktop velger du enhetsdiskens mappe). iPhone/iPad har dem ikke — bruk [Web Flasher](https://flasher.meshtastic.org) på en datamaskin.

Velg en fastvareversjon før en av dem: appen skjuler begge til en utgave er valgt, fordi fastvaren installeres på nytt etter at enheten er tørket, eller den nye bootloaderen er skrevet.

Både en USB-sletting og en oppgradering av bootloaderen skriver to filer etter hverandre, så du blir bedt om å velge enhetens oppdateringsdisk to ganger: først for slettingen eller bootloader-bildet, deretter igjen for fastvaren. Hver runde viser sine nummererte steg. En sletting starter så snart du trykker **Choose drive** og velger disken; en oppgradering av bootloaderen viser først installert og nyeste versjon, og ingenting skrives før du trykker **Install bootloader**. **Skip** installerer fastvaren på nytt uten den.

Appen leser `INFO_UF2.TXT` fra disken du velger, for å bekrefte at det virkelig er enhetens oppdateringsdisk og for å identifisere kortet før noe skrives.

For en oppgradering av bootloaderen leser appen også den installerte bootloader-versjonen fra `INFO_UF2.TXT` og viser den ved siden av nyeste utgave før noe skrives. Når den kjørende fastvaren ikke rapporterer bootloaderen sin, vises den installerte versjonen først når enheten har startet på nytt i oppdateringsmodus. Hvis de to stemmer, blir bootloaderen liggende som den er: trykk **Next** for å installere fastvaren på nytt. Ellers velger du **Install bootloader** for å skrive den, eller **Skip** for å installere fastvaren på nytt uten å endre den.

![The installed and latest bootloader before anything is written](../../assets/screenshots/firmware_bootloader_review.png)

På nRF52 må appen allerede vite hvilken Bluetooth-stack enheten bruker før den starter, fordi den ikke kan lese bootloaderen før enheten har startet på nytt. Hvis den ikke kan bekrefte stacken, nekter den å slette og sender deg til [Web Flasher](https://flasher.meshtastic.org) i stedet. I Web Flasher kan valg av feil Bluetooth-stack gjøre at noden bare kan gjenopprettes med en maskinvareprogrammerer.

Når disken kan leses, avhenger hvordan en nRF52-enhet slettes av bootloaderen:

- **Nyere bootloadere sletter seg selv.** En bootloader som annonserer støtte for fabrikksletting i `INFO_UF2.TXT` (OTAFIX 2.4 og nyere) tar imot én sletting-fil som ikke er knyttet til et bestemt kort. Bootloaderen tømmer innstillingene, kanalene, nøklene og den lagrede nodelisten selv, lar den installerte fastvaren ligge, og kommer tilbake som en oppdateringsdisk et sekund eller to senere for fastvarefilen. Det finnes ingen Bluetooth-stack-valg å gjøre feil på denne veien.
- **Eldre bootloadere trenger en sletting tilpasset Bluetooth-stacken.** På disse skriver appen et lite sletteprogram tilpasset enhetens Bluetooth-stack, og starter det deretter over den serielle porten. Hvis disken melder en annen stack enn forventet, nekter appen i stedet for å gjette.

Appen velger veien ut fra det disken melder; du velger den ikke selv.

Som over Bluetooth spør **Upgrade bootloader** hvilken bootloader som skal installeres (se under) og hva som skal legges tilbake: **din egen .uf2-fil** eller den offisielle utgaven, som bare skrives når du velger den, etter en advarsel.

### Bootloader-versjon og oppgradering over Bluetooth

En nRF52-node med fastvare som rapporterer bootloader-versjonen sin, viser den mens den kjører. Enhetskortet på fastvareskjermen viser da en rad **Bootloader** med nyeste utgave ved siden av, over alle tilkoblinger. Alle bootloadere før 2.6.0 rapporterer samme verdi, så de viser **Bootloader: older than 2.6.0**. En node som ikke rapporterer noen versjon, viser ingen rad.

Skjermen tilbyr **Upgrade bootloader** over Bluetooth når alle disse stemmer:

- noden er tilkoblet over Bluetooth

Etter at du har trykket på knappen, velger du **hvilken bootloader** som skal installeres:

- **Latest version** (standard). Hvis enheten allerede har den, skrives ingenting.
- **Other version**, også eldre, fra utgavelisten som leses fra internett; nedlastingen kontrolleres mot sjekksummen.
- **Own bootloader file**: `.zip` over Bluetooth, `.uf2` over USB.

Den sist nedlastede bootloader-pakken blir liggende i appen: den samme kan installeres igjen uten internett, og versjonslisten fra forrige nedlasting er fortsatt tilgjengelig. Den opprinnelige fastvaren lastes fortsatt ned fra internett.

På oppdateringsskjermen beholder **Saved bootloaders** pakker for opptil 5 modeller (én versjon per modell) for steder uten internett. En lagret pakke brukes automatisk. Når en nyere versjon kommer, laster **Update** den ned for de lagrede modellene, **Replace** bytter en modell med en annen, og **Delete** frigjør plass. Ta med din egen fastvarefil.

Når du lagrer, velger du **modell og versjon**. Når en nyere kommer, spør oppdateringsskjermen om den skal lastes ned for alle lagrede modeller, for én, eller ikke nå. **Bootloader by hand** (et hjemmelaget nRF52-kort eller et uten kjent modell) lar deg velge modell og versjon, laste ned én gang eller lagre den, og installere den med din egen fastvarefil. Modellnavnet kontrolleres da ikke: et feil valg kan gjøre enheten ubrukelig.

**nRF by cable** (Android og desktop): med en nRF52-enhet, tilkoblet eller valgt fra listen, tilbyr oppdateringsskjermen **Update bootloader** og **Erase** (bare sletting, eller sletting og installasjon av fastvaren). Appen starter enheten i oppdateringsmodus av seg selv (tilkoblet, eller valgt fra portlisten); hvis ingen disk dukker opp, trykk RESET to ganger. Velg deretter disken. Over Bluetooth kan en bootloader også installeres på en enhet valgt uten tilkobling (**Update bootloader**).

**nRF52-sletting over Bluetooth (alle versjoner).** Knappen **Erase** fungerer også over Bluetooth, også på iPhone/iPad og uten internett: appen sender sitt eget lille program, som tømmer innstillinger, kanaler, nøkler, nodelisten og paringer på en nRF52840, og installerer deretter fastvaren eller lar enheten stå i oppdateringsmodus. Bootloaderen røres ikke; eksternt minne slettes ikke. Før enhver sletting (også med kabel) spør appen en gang til, og du må krysse av en boks. Ikke testet på en enhet.

Oppdatering: en enhet som starter på nytt under en disk-skriving, rapporteres ikke lenger som feil; et hint om å koble fra USB under en oppdatering av bootloaderen. Luftkvalitet: VOC- og NOx-indekser.

Opptil 5 offisielle fastvareutgaver kan lagres for feltbruk under tannhjulet på oppdateringsskjermen; med kabel tilbyr appen å installere fastvaren etter bootloaderen.

Slettefiler lagres sammen med bootloaderne under tannhjulet.

Skjermen har én knapp, **Update bootloader**; å velge modell og versjon for hånd åpnes fra vinduet (med en gang over Bluetooth). **Erase** er gråtonet når den ikke kan brukes.

Over Bluetooth starter knappen **Update bootloader** enheten i oppdateringsmodus av seg selv (alle versjoner).

Lagrede bootloadere åpnes fra **tannhjulet** i toppfeltet på oppdateringsskjermen, med en hvilken som helst enhet (også ESP32) eller uten.

**Advarsel:** en feil, skadet eller eldre bootloader kan gjøre enheten permanent ubrukelig. En annen versjon eller en egen fil krever «I understand the risk». Appen kan ikke kontrollere at din egen fil passer kortet.

Appen spør også hva som skal installeres etter bootloaderen: **din egen OTA .zip-fil** eller den opprinnelige utgaven. Den opprinnelige installeres bare når du velger den, etter en advarsel om at annen fastvare (f.eks. MT_SW_FIRMWARE) mister noen funksjoner. Når enheten kjører fastvare nyere enn de offisielle, tilbys bare din egen fil.

Koble fra USB-kabelen før du starter. Med kabel tilkoblet kommer den nye bootloaderen opp som en oppdateringsdisk, ikke over Bluetooth, og appen kan ikke sende fastvaren.

Appen sender den nye bootloaderen over Bluetooth, og installerer deretter filen din eller den opprinnelige utgaven, fordi skriving av bootloaderen sletter den. Hele oppgraderingen tar omtrent 10 minutter. Deretter viser raden **Bootloader** nyeste utgave.

Før skriving kontrollerer appen nedlastingen og leser kortets navn fra bootloaderen. Hvis pakken ikke består kontrollen, skrives ingenting. Over Bluetooth fungerer oppgraderingen bare på en bootloader som bruker Legacy DFU. På alle andre stopper oppdateringen uten at noe skrives, og appen prøver å sette noden tilbake til fastvaren. Hvis den blir værende i oppdateringsmodus, se [Update Stuck](#update-stuck). Hvis bootloaderen nevner et annet kort eller ingen, skrives ingenting, og noden starter på nytt med sin fastvare.

En node som ikke kommer tilbake over Bluetooth etter at bootloaderen er skrevet, kan fullføres på en av to måter: installer fastvaren fra oppdateringsdisken over USB, eller koble den fra, tilbakestill den, og bruk **Resume firmware update** på fanen **Connect**.

### Hva nRF52-bootloaderen gjør

Versjon 2.6.0 og nyere av Meshtastic nRF52 Bootloader gjør følgende mens oppdateringsdisken er oppe.

- **Sikkerhetskopi.** `CURRENT.UF2` på disken er en kopi av den installerte fastvaren. Kopier den av for å ta sikkerhetskopi, eller tilbake på disken for å installere på nytt.
- **Skjerm.** På en node med skjerm viser tittelen BOOTLOADER, ERASE, WRONG FILE eller NO FIRMWARE, og en fremdriftslinje viser kopieringen.
- **Feilrapport.** Etter en feil registrerer bootloaderen den én gang, og appen viser **Bootloader reported a fault:** med verdiene `id`, `pc` og `info` første gang den leser disken under en USB-oppdatering.
- **Feil fil.** En fastvarefil kortet ikke kan ta imot, avvises som WRONG FILE.
- **Avbrutt kopiering.** Hvis kabelen trekkes midt i kopieringen, har noden ingen fastvare. Koble den til igjen og kopier fastvaren én gang til.
- **Inaktiv.** Etter 6 minutter uten oppdateringsaktivitet starter en node med fastvare den. En node uten fastvare venter videre.
- **Kort med én knapp.** T1000-E og MeshTracker X1 har ingen tilbakestillingsknapp. Hold knappen i omtrent 3 sekunder mens noden slås på, for å gå inn i oppdateringsmodus. Løs ut disken fra datamaskinen for å avslutte uten å kopiere en fil. Appens USB-oppdatering trenger ingen knapp.

### Andre flashalternativer

For gjenoppretting, eller når verken OTA eller USB i appen er tilgjengelig:
- Bruk [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Eller [Meshtastic CLI tool](https://meshtastic.org/docs/getting-started/flashing-firmware) på desktop

## Versjonskanaler

| Kanal | Beskrivelse |
|---------|-------------|
| Stable | Anbefalt for de fleste brukere; testede utgaver |
| Alpha | Forhåndsutgaver; kan inneholde feil |
| Local File | Flash en fastvarefil du velger selv, i stedet for en nedlastet utgave. Knappen viser **Select Local File**, og appen ber deg bekrefte filnavnet før flashing |

## Sjekkliste før oppdatering

Før du oppdaterer:
- [ ] Batteri over 50 %, anbefalt. Appen selv nekter å starte en oppdatering bare når noden melder 10 % eller mindre
- [ ] Stabil tilkobling over metoden du oppdaterer med: Bluetooth, Wi-Fi eller USB
- [ ] Noter gjeldende innstillinger (de kan tilbakestilles ved større versjonsskifter)
- [ ] Sjekk utgavenotatene for brytende endringer
- [ ] Oppdater selve MT_SW-appen, før eller samtidig med fastvareoppdateringer, for å sikre kompatibilitet

## Etter oppdateringen

Etter at fastvaren er skrevet, verifiserer appen oppdateringen og venter på at enheten kommer tilbake på nett:

![Restarting your radio while the app waits for it to reconnect](../../assets/screenshots/firmware_verifying.png)

Når oppdateringen lykkes:
- Noden starter seg selv på nytt
- Bluetooth-tilkoblingen etableres på nytt
- Kontroller at innstillingene dine er intakte
- Bekreft den nye versjonen på radiokortet øverst på skjermen Firmware Update — den vises også på nodens detaljside og på skjermen Connections

![Firmware update success](../../assets/screenshots/firmware_success.png)

## Feilsøking

### Update Stuck

Hvis oppdateringen virker frosset:
- Gi den et minutt. Etter at bildet er skrevet, venter appen i opptil **60 sekunder** på at noden skal komme tilbake og melde sin nye versjon, så en pause i verifiseringssteget er forventet.
- Hvis den fortsatt står fast etter det, slå av og på strømmen til noden.
- Prøv oppdateringen igjen.

Meldingen **Verification timed out. Device did not reconnect in time.** betyr at bildet ble skrevet, men noden ikke kom tilbake innen tidsvinduet. **Try again** venter på noden igjen uten å skrive noe, og **Done** lukker skjermen. Hvis noden fortsatt ikke kommer tilbake, slå av og på strømmen, åpne deretter skjermen Firmware Update på nytt og sjekk versjonen på radiokortet før du kjører oppdateringen på nytt.

### Oppdateringen ble ikke fullført

Når en oppdatering stopper, viser skjermen **The update didn't finish** med hva du skal gjøre neste. Der den eneste forklaringen er en teknisk feil, sier den at oppdateringen stoppet før den var ferdig, og **Details** viser feilen. **Try again** sjekker noden på nytt; når en Bluetooth-oppdatering lot den vente i oppdateringsmodus, tilbyr skjermen gjenopprettingsoppdateringen i stedet.

![Firmware update error](../../assets/screenshots/firmware_error.png)

### Radioen gikk ikke i oppdateringsmodus

En nRF52-radio med en bootloader eldre enn 2.6.0 starter ofte rett tilbake i fastvaren sin når en Bluetooth-oppdatering ber den vente i oppdateringsmodus. Skjermen sier det når alle disse stemmer: radioen tok imot Bluetooth-oppdateringens omstartforespørsel, ingen skanning fant den i oppdateringsmodus etterpå, bootloaderen er eldre enn 2.6.0 eller ikke rapportert, og appen har en nyere bootloader for kortet. Oppdater bootloaderen over USB, og prøv deretter Bluetooth-oppdateringen igjen: på Android kobler du radioen til appen med kabel og trykker **Upgrade bootloader** på **Firmware Updates**; fra en datamaskin følger du [Update the nRF52 bootloader](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), veiledningen som **Learn more** åpner. Hvis bootloaderen allerede er oppdatert, glem radioen i telefonens Bluetooth-innstillinger, par den på nytt og prøv igjen: en utdatert paring kan også hindre den i å gå i oppdateringsmodus.

### Radioen starter ikke etter oppdatering

En Bluetooth-oppdatering som stopper halvveis, kan la noden vente i bootloader-modus. Mens appen er frakoblet, viser fanen **Connect** da et kort **Finish updating** med navnet på noden. Trykk **Resume firmware update** og hold noden i nærheten, slik at appen kan flashe den på nytt, eller lukk kortet hvis oppdateringen ikke kan fullføres fra telefonen.

Hvis appen sa at Bluetooth-oppdateringen ikke kunne fullføres, følg instruksjonen den ga: koble noden til over USB og lagre fastvaren på oppdateringsdisken. Et seriell DFU-verktøy som `adafruit-nrfutil` fungerer også fra en datamaskin. En standard nRF-bootloader kan ikke pålitelig fullføre en avbrutt oppdatering over lufta.

På Meshtastic nRF52 Bootloader 2.6.0 og nyere kan en avbrutt Bluetooth-oppdatering starte på nytt, og hvor noden venter, avhenger av strømtilførselen:

- På batteri venter den på Bluetooth-oppdateringen, så **Resume firmware update** kan nå den.
- Koblet til en datamaskin viser den NO FIRMWARE og kommer opp som oppdateringsdisken sin, ikke over Bluetooth. Kopier kortets fastvare `.uf2` til disken, eller bruk [Web Flasher](https://flasher.meshtastic.org). Koble den fra for å fortsette over Bluetooth. Appens USB-oppdatering kan ikke starte her.

Ellers, hvis noden ikke starter:
1. Prøv å koble til via USB til en datamaskin
2. Bruk web-flasheren i gjenopprettings-/DFU-modus
3. Flash en kjent god fastvareversjon
4. Sjekk det opprinnelige prosjektets Discord for gjenopprettingstrinn for denne enheten

### Kompatibilitetsadvarsler

Ved tilkobling sammenligner appen nodens fastvare med to grenser og reagerer ulikt på hver:

| Fastvareversjon | Hva du ser | Hva skjer |
|---|---|---|
| Under **2.3.15** | **Firmware update required.** | Appen kobler fra noden. Den arbeider ikke mot fastvare så gammel. |
| **2.3.15** opp til, men ikke inkludert, **2.5.14** | **Firmware update required** | Noden forblir tilkoblet, men dialogen blokkerer resten av appen til fastvaren er oppdatert. Den nevner installert, minste og nyeste stabile versjon. **Update firmware** åpner skjermen Firmware Update; **Disconnect** kobler fra noden. |
| **2.5.14** eller nyere | Ingenting | — |

En versjonsstreng appen ikke kan tolke, ignoreres i stedet for å regnes som for gammel, så en forbigående lesing kobler aldri fra en fungerende node.

## Relaterte emner

- [Connections](connections) — gjenkobling etter en fastvareoppdatering
- [Flashing firmware guide](https://meshtastic.org/docs/getting-started/flashing-firmware) — full gjennomgang av fastvareflashing på meshtastic.org
- [Supported devices](https://meshtastic.org/docs/hardware/devices) — sjekk fastvarekompatibilitet per enhet
- [FAQ](https://meshtastic.org/docs/faq/) — vanlige spørsmål på meshtastic.org
