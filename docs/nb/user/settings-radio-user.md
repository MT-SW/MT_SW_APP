---
title: Innstillinger — Radio og bruker
parent: Brukerveiledning
nav_order: 7
last_updated: 2026-12-18
description: Konfigurer nodens maskinvare, LoRa-forhåndsinnstillinger, brukerprofil, posisjonsdeling, strømstyring og sikkerhet.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Innstillinger — Radio og bruker

Konfigurer nodens brukeridentitet, region og LoRa-parametere, posisjons- og strømatferd, nett- og Bluetooth-tilkobling og sikkerhetsinnstillinger.

## Slik fungerer disse skjermene

Alt dette finnes på skjermen **Innstillinger**. **Bruker**, **LoRa**, **Kanaler** og **Sikkerhet** vises der direkte, under **Konfigurasjon**. **Enhet**, **Posisjon**, **Strøm**, **Nett**, **Skjerm** og **Bluetooth** ligger ett nivå dypere, under **Innstillinger → Enhetskonfigurasjon**. **Nett** vises bare på noder med Wi-Fi eller Ethernet, og **Bluetooth** bare på noder med Bluetooth.

Feltet **Søk i innstillinger** øverst på skjermen **Innstillinger** finner en innstilling etter navn, beskrivelse eller et beslektet begrep, for eksempel *ttl* for **Hop Limit**. Når du velger et resultat, åpnes skjermen som inneholder innstillingen, ruller til den og markerer den en kort stund. Når du administrerer en fjernnode, utelates appens egne innstillinger for denne telefonen i resultatene.

Når ingen node er tilkoblet, åpnes skjermene likevel og viser de sist leste innstillingene fra din egen node, under linjen *Koble til en radio for å endre disse innstillingene.* Kontrollene er deaktivert til en node kobler til.

Innstillingene bruker vanlige kontroller: nedtrekkslister, brytere og glidere:

| Kontroll | Skjermbilde |
|---------|------------|
| Nedtrekksliste | ![En nedtrekksliste-innstilling, utvidet for å vise listen over valg](../../assets/screenshots/settings_dropdown.png) |
| Bryter | ![En bryter-innstilling i på-stilling](../../assets/screenshots/settings_switch.png) |
| Glider | ![En glider-innstilling med gjeldende numerisk verdi vist](../../assets/screenshots/settings_slider.png) |

## Brukerinnstillinger

### Brukerprofil

På **Innstillinger → Bruker**. Skjermen viser også den skrivebeskyttede **Node-ID** og **Maskinvaremodell**.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Lisensiert radioamatør (Ham) | Slå på hvis du har en lisens for amatørradio. Å slå den på vises først i en bekreftelsesdialog, fordi lisensiert modus fjerner krypteringsnøklene for kanalene og sender all trafikk som klartekst. På fastvare som signerer pakker, oppsummeringen at en signert NodeInfo kobler kallesignalet ditt til nodens nøkkel uten å bevise at du har lisensen, og at signering oppdager endringer, men ikke gjør trafikken privat og heller ikke stopper gjentakelse. På din egen node endrer den deretter **Langt navn** til **Kallesignal** (opptil 7 tegn), og legger til et eget, valgfritt **Langt navn** som settes etter kallesignalet. Via fjernadministrasjon forblir feltet **Langt navn** | Av |
| Langt navn | Navnet noden sender ut. Opptil 24 byte på fastvare 2.8 eller nyere, og 39 på eldre fastvare. For å gi en annen node nytt navn bare på denne enheten, se [Visningsnavn](nodes#visningsnavn) | Satt av fastvaren |
| Kort navn | Opptil fire tegn | Satt av fastvaren |
| Statusmelding | En kort, offentlig fritekst-status som andre noder viser sammen med din node, opptil 80 byte. Tøm den med **✕** i feltet. Noden sender den ut på mesh når du endrer den, og igjen hver 12. time. Krever fastvare 2.7.20 eller nyere, og finnes ikke på eldre fastvare | Tom |
| Ikke kan få meldinger | Markerer noden som ikke overvåket eller som infrastruktur, en node ingen bør prøve å sende melding til. Appen viser dette med et ikon i nodelisten. Fastvare 2.6.9 eller nyere kreves for å endre det | Av |

### Bruke endringer

Bunnlinjen vises så snart du endrer noe. **Forkast** kaster endringen, og den andre knappen skriver den til noden. Den heter **Lagre og start på nytt** på skjermene der fastvaren bruker en omstart — Posisjon, Nett, Bluetooth, Sikkerhet og de fleste modulskjermene — og **Lagre** alle andre steder.

Statusmeldingen lagres med samme **Lagre**, men den starter aldri noden på nytt. Som resten av denne skjermen kan den også endres på en fjernnode du administrerer. For din egen node finnes det en snarvei når den er tilkoblet: Trykk og hold på noden din i [nodelisten](nodes.md), og velg **Oppdater status**. Eldre fastvare og en frakoblet node har ingen snarvei — feltet selv er fortsatt veien inn.

## Enhetskonfigurasjon

På **Innstillinger → Enhetskonfigurasjon → Enhet**. Disse innstillingene setter nodens rolle på mesh og hvordan maskinvaren oppfører seg lokalt.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Knapp-GPIO / Summer-GPIO | Avansert: hvilke pinner brukerknappen og PWM-summeren er koblet til | 0 (kortets standard) |
| Enhetsrolle | Nodens oppførsel: **Klient**, **Klient (stille)**, **Klient (skjult)**, **Klientbase**, **Ruter**, **Ruter (sen)**, **Sporer**, **Sensor**, **TAK**, **TAK-sporer** eller **Savnet og funnet**. Beskrivelsen av valgt rolle vises under feltet. Når du velger **Ruter** eller **Ruter (sen)**, åpnes en dialog der du bekrefter at du har lest veiledningen om enhetsroller, før **Godta** blir aktiv | Klient |
| Slå av LED-hjerteslag | Styrer den blinkende statuslampen. Til tross for navnet er bryteren på mens lampen blinker | På (lampen blinker) |
| Dobbeltrykk som knapp | Behandle et dobbelttrykk på et støttet akselerometer som et knappetrykk | Av |
| Intervall for nodeinfo-utsending | Hvor ofte noden kunngjør seg selv på nytt. En nedtrekksliste med faste intervaller: **Ikke satt**, deretter 3 til 72 timer | 3 timer |
| Videresendingsmodus | Hvilke pakker noden videresender: **Alle**, **Alle uten dekoding**, **Bare lokalt**, **Bare kjente**, **Ingen** eller **Bare kjerne-portnumre**. Beskrivelsen av valgt modus vises under feltet. **Ingen** er ikke tillatt sammen med ruterrollene | Alle |
| Tidssone | POSIX-tidssonestreng for datoer på nodens skjerm og i loggen. **Bruk denne enhetens tidssone** fyller den inn fra telefonen eller datamaskinen som kjører appen, og **✕** tømmer den | Tom |
| Trippelklikk for ad hoc-ping | Send en posisjon på hovedkanalen når brukerknappen trykkes tre ganger raskt | På |

## LoRa-konfigurasjon

På **Innstillinger → LoRa**. Disse innstillingene avgjør hvor og hvordan noden sender. Region, forhåndsinnstilling og manuelle modem-innstillinger finnes på kortet **Alternativer**. Resten ligger under **Avansert**.

> ⚠️ **Viktig:** Å bruke feil region kan bryte lokale regler for radio. Se [veiledningen for region](https://meshtastic.org/docs/getting-started/initial-config) på meshtastic.org for detaljer.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Båndbredde (kHz) | Bare manuell modus: kanalens båndbredde i kHz, skrevet inn direkte. I 2,4 GHz-regionen viser appen i stedet en liste over båndbredder noden støtter, med **Standard (812,5 kHz)** øverst. En lagret verdi som ikke står på listen vises som *Ikke støttet* og hindrer lagring til du velger en støttet verdi | Fra forhåndsinnstilling |
| Kodingsrate | Bare manuell modus: 5 til 8, nevneren i 4/n. Mer redundans koster sendetid | Fra forhåndsinnstilling |
| Overstyring av kodingsrate | Bare forhåndsinnstillingsmodus, fastvare 2.7.18 eller nyere: hever forhåndsinnstillingens kodingsrate for mer feilretting, samtidig som båndbredde og spredningsfaktor beholdes. Bare rater over forhåndsinnstillingens egen tilbys, og en forhåndsinnstilling som allerede er på 4/8 har ingen. Noder på samme forhåndsinnstilling hører fortsatt hverandre, men hver pakke tar lengre tid i luften og bruker mer av driftssyklusen. Når du bytter til en forhåndsinnstilling som allerede oppfyller overstyringen, nullstilles den til forhåndsinnstillingens standard | Forhåndsinnstillingens standard |
| Frekvensoverstyring | Overstyrer den beregnede driftsfrekvensen fullstendig, i MHz. Den justerer ikke den beregnede verdien. Mens den er 0, viser feltet den beregnede frekvensen med **Auto** ved siden av | 0 (bruk beregnet) |
| Frekvensplass | Hvilken plass innenfor regionens bånd som skal brukes. Ved 0 velger regionen plassen, vanligvis ut fra navnet på hovedkanalen, og feltet viser den plassen med **Auto** ved siden av | 0 (automatisk) |
| Hopp-grense | Hvor mange ganger en melding kan gjentas før den slutter å bli videresendt, 0 til 7 | 3 |
| Ignorer MQTT | Forkast pakker som kom via MQTT i stedet for over luften. Fastvaren slår dette på for deg når du velger en region med driftssyklusgrense — EU-båndene, Thailand og Ukraina 433 | Av, til du velger en region med driftssyklusgrense |
| OK for MQTT | Tillat at pakkene dine videresendes til MQTT av gatewayer | Av |
| Overstyr driftssyklus | Ignorerer regionens grense for driftssyklus. Ulovlig i de fleste regioner; slå den bare på der lisensen din tillater det | Av |
| PA-vifte av | Slå av effektforsterkerens vifte. Vises bare på maskinvare som har en | Av |
| Forhåndsinnstillinger | Fart og rekkevidde, listet med fullt navn, for eksempel **Long Range - Fast**. Se [Modem-forhåndsinnstillinger](#modem-forhåndsinnstillinger) | Long Fast. Når en node på fastvare 2.8 eller nyere først settes til regionen USA, velger appen Long Turbo |
| Region | Regulatorisk region for frekvensbånd. Du må sette denne før du kan sende. På fastvare 2.8 eller nyere lager den første regionen som settes også nodens identitetsnøkkel og gir den et nytt nodenummer | Ikke satt (må konfigureres) |
| RX-forsterkning | Ekstra mottaksforsterkning på SX126x-radioer; koster litt strøm | På |
| Spredningsfaktor | Bare manuell modus: 5 til 12. Høyere sprer seg lenger, men er tregere. På SX127x (RF95)-radioer godtar ikke fastvaren 5 eller 6 og bruker 11 i stedet | Fra forhåndsinnstilling |
| Sending aktivert | Slår du dette av, blir noden bare mottakende | På |
| Sendeeffekt | I dBm. 0 bruker høyeste lovlige effekt for regionen, noe som passer de fleste noder | 0 (regionens maks) |
| Transparent modus | Gjør noden til et rent LoRa-modem for et annet program, for eksempel meshtasticd. Appen ber deg bekrefte før du slår den på, fordi meldinger, posisjoner, nodeoppdateringer og fjernadministrasjon slutter å virke fra appen mens den er på. Du kan bare endre den på noden du er tilkoblet; en fjernnode som har den på vises som skrivebeskyttet, fordi fjernadministrasjon ikke når en node i transparent modus. Fastvare som ikke støtter den ignorerer innstillingen, og lagringen sier fra om det. Se [Transparent modus](connections#transparent-modus) | Av |
| Bruk forhåndsinnstilling | Slå av for å sette **Spredningsfaktor**, **Kodingsrate** og **Båndbredde** for hånd i stedet for å hente dem fra modem-forhåndsinnstillingen | På |

Listen over forhåndsinnstillinger er også filtrert etter det regionen din lovlig tillater, så en forhåndsinnstilling som er tillatt i én region vises ikke i en annen. Å bytte region kan derfor gjøre den gjeldende forhåndsinnstillingen ulovlig — appen retter det for deg ved å bytte til regionens egen standard, i stedet for å la en ubrukelig innstilling stå. Listen over regioner filtreres etter hva fastvaren støtter, så regionene som er lagt til i 2.8 vises bare på 2.8 eller nyere, sammen med den regionen noden allerede har satt.

Noen regioner er tildelinger for amatørradio, der forhåndsinnstillinger bare lisensierte operatører har lov til å bruke. På fastvare 2.8 eller nyere vet appen hvilke regioner dette gjelder, og den gråtoner hele listen **Forhåndsinnstillinger** til **Lisensiert radioamatør (Ham)** er slått på for noden du konfigurerer. Teksten under feltet sier det mens listen er gråtonet.

### Modem-forhåndsinnstillinger

Forhåndsinnstillingene Lite, Narrow, Medium Turbo og Tiny krever fastvare 2.8 eller nyere — appen skjuler dem på eldre noder.

Denne tabellen bruker de korte navnene. Nedtrekkslisten **Forhåndsinnstillinger** skriver hvert navn ut i fullt, for eksempel **Long Range - Fast**, **Short Range - Turbo** og **Lite - Slow**.

Verdiene for **SNR-grense** er med vilje negative. LoRa kan dekode signaler *under* støygulvet, så en mer negativ grense betyr at forhåndsinnstillingen tåler et svakere, støyigere signal (større rekkevidde). Se [Slik fungerer signalmåleren](signal-meter) for hele forklaringen.

| Forhåndsinnstilling | Rekkevidde | Hastighet | SNR-grense | Best for |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Tett bebygd område med fri sikt; datatunge programmer |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Byområder; bygninger få kvartaler unna |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Kort rekkevidde i forsteder; middels bebyggelse |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Forsteder; middels bebyggelse |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Forsteder/landlig; middels rekkevidde med lavere hastighet |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Omtrent samme rekkevidde som Long Fast, men med 500 kHz båndbredde; raskere gjennomstrømning |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Generell bruk (standard)** — god balanse mellom rekkevidde og hastighet |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Landlig med noe terreng; sporadisk bruk |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EU 866 MHz SRD-bånd (125 kHz BW); sammenlignbar med Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EU 866 MHz SRD-bånd (125 kHz BW); sammenlignbar med Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EU 868 MHz-bånd (62,5 kHz BW); unngår forstyrrelser fra andre enheter |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EU 868 MHz-bånd (62,5 kHz BW); sammenlignbar med Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Som Medium Fast, men med 500 kHz båndbredde; ikke lovlig i alle regioner. Krever fastvare 2.8 eller nyere |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amatørbånd som begrenser okkupert båndbredde; disse forhåndsinnstillingene bruker 15,6 kHz. Krever fastvare 2.8 eller nyere, en SX126x- eller SX127x-radio og en TCXO på ±5 ppm eller bedre |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Samme båndbegrensninger som Tiny Fast, lengre rekkevidde. Samme krav til fastvare, node og TCXO |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Utfaset. Kan fortsatt velges, men kan fjernes i en fremtidig fastvareutgivelse |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Utfaset. Fastvare 2.6.5 og nyere støtter den ikke lenger |

#### Velge en modem-forhåndsinnstilling

Modem-forhåndsinnstillingen styrer den grunnleggende avveiningen mellom **rekkevidde** og **datahastighet**:

- **Tregere forhåndsinnstillinger** bruker mer spredning, slik at signaler kan dekodes ved svakere signalnivåer (lavere SNR-grense). Det gir lengre rekkevidde, men færre byte per sekund.
- **Raskere forhåndsinnstillinger** pakker mer data i hver sending, men krever et sterkere signal for å dekodes.

**Praktiske råd:**

- **Byens mesh (mange noder, korte avstander):** Bruk **Long Fast** (standard) eller **Short Fast**. Høyere hastighet gir mindre kø i luften når mange noder deler kanalen.
- **Landlig/spredt mesh (få noder, lange avstander):** Bruk **Long Moderate**. Rekkevidde betyr mer enn hastighet når nodene er langt fra hverandre.
- **Regulatorisk samsvar for EU 866/868 MHz:** Bruk **Lite Fast**, **Lite Slow**, **Narrow Fast** eller **Narrow Slow** — disse er optimalisert for EU-båndene for SRD/868 MHz med smalere båndbredder.
- **Faste infrastrukturlenker:** Bruk **Short Turbo** eller **Long Turbo** for dedikerte punkt-til-punkt-lenker med gode antenner og fri sikt.
- **Blandede miljøer:** Hold deg til **Long Fast** — det er fellesskapets standard og sikrer kompatibilitet med andre i området ditt.

Alle noder på samme kanal må bruke samme modem-forhåndsinnstilling. Noder med ulike forhåndsinnstillinger kan ikke kommunisere, selv om de deler samme frekvens og krypteringsnøkkel.

Rekkeviddeanslagene i tabellen [Modem-forhåndsinnstillinger](#modem-forhåndsinnstillinger) forutsetter flatt terreng og moderate antenner. Høydefordel (åsetopp, tak) øker den effektive rekkevidden kraftig. En godt plassert ruter med Long Fast kan ofte prestere bedre enn en node på bakkenivå med Long Slow.

## Skjermkonfigurasjon

På **Innstillinger → Enhetskonfigurasjon → Skjerm**. Disse styrer **nodens egen skjerm**, ikke appens.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| 12-timers klokke | Vis nodens klokke som 12-timers i stedet for 24-timers | Av |
| Peker alltid mot nord | Vises bare for en node på fastvare eldre enn 2.7.1, eller mens innstillingen fortsatt er på. Fastvare 2.7.1 og nyere ignorerer den: kompassstilen velges på noden, i menyen **Kompass** | Av |
| Fet overskrift | Tegn overskriften på skjermen med fet skrift | Av |
| Intervall for karusell | Hvor ofte noden går til neste skjerm av seg selv: **Ikke satt** (aldri), eller 15 sekunder til 15 minutter | Ikke satt |
| Kompassorientering | Rotasjonsforskyvning for kompassrosen: **0°**, **90°**, **180°** eller **270°**, hver med en **Invertert**-variant | 0° |
| Skjermmodus | Skjermoppsett: **Standardoppsett for 128x64-skjerm**, **Optimalisert for 2-fargeskjermer**, **Invertert topplinje for 2-fargeskjermer** eller **TFT-skjermer i full farge** | Standard, eller farge på noder med fargeskjerm |
| Skjermenheter | **Metrisk** eller **Imperisk** på nodens skjerm | Metrisk |
| Snu skjerm | Snu skjermen for en invertert montering | Av |
| Lange nodenavn | Vis hele nodenavn på nodens skjerm i stedet for korte navn. Vises for fastvare 2.7.13 og nyere | Av |
| Meldingsbobler | Tegn meldinger på nodens skjerm som bobler. Vises for fastvare 2.7.19 og nyere | På for fargeskjerm på 200 piksler eller større, ellers av |
| OLED-type | Overstyrer automatisk OLED-gjenkjenning: **Finn automatisk**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** eller **SH1107 Rotert** | Finn automatisk |
| Skjermen på i | Hvor lenge skjermen forblir lys etter et knappetrykk eller en mottatt melding: 15 sekunder til 1 time, eller **Alltid på** | 10 minutter |
| Vekk skjerm ved trykk eller bevegelse | Tenn skjermen når noden trykkes på eller flyttes. Krever et akselerometer | Av |

## Posisjonskonfigurasjon

På **Innstillinger → Enhetskonfigurasjon → Posisjon**. Disse innstillingene avgjør hvor nodens posisjon kommer fra, og hvor ofte den deles.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Utsendingsintervall | Lengst tid noden går uten å sende ut posisjonen sin: **Ikke satt**, eller 1 minutt til 72 timer | 1 time |
| Fast posisjon | Send ut manuelt angitt **Breddegrad**, **Lengdegrad** og **Høyde** i stedet for en levende GPS-posisjon. **Sett fra denne enhetens posisjon** fyller dem inn fra telefonen eller nettleseren som kjører appen. På Android, når appen ikke har tilgang til nøyaktig posisjon, ber den først om det, og du velger nøyaktig eller omtrentlig. Knappen som setter fast posisjon fra der du er, virker nå også på datamaskin. | Av |
| GPS-aktivering GPIO / GPS-mottak GPIO / GPS-sending GPIO | Avansert: pinnene en GPS-modul som tilleggsutstyr er koblet til. Skjult på kort der produsenten har koblet inn GPS-en, med mindre en pinne allerede har en verdi | 0 |
| GPS-modus | **Aktivert**, **Deaktivert** eller **Ikke til stede**. Skjult mens **Fast posisjon** er på | Avhenger av maskinvaren |
| Minsteavstand | I meter. Når **Smart posisjon** er på: hvor langt du må flytte deg før en utsending vurderes | 100 m |
| Minsteintervall | Når **Smart posisjon** er på: kortest tid mellom utsendinger når avstandskravet er oppfylt | 5 minutter |
| Posisjonsflagg | En gruppe avkrysningsbokser som velger hvilke felt som følger med en posisjon, for eksempel høyde, referanse og presisjon, synlige satellitter og tidsstempel | **Høyde**, **Høyde er havnivå**, **Kjøretøyfart**, **Kjøretøyretning**, **DOP** og **Antall satellitter** |
| Smart posisjon | Send ut basert på bevegelse i stedet for bare på klokka | På |
| Oppdateringsintervall | Hvor ofte noden ber GPS-en om en posisjon. Skjult mens **Fast posisjon** er på | 2 minutter |

## Strømkonfigurasjon

På **Innstillinger → Enhetskonfigurasjon → Strøm**. Disse innstillingene veier batterilevetid mot tilgjengelighet.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Overstyring av ADC-multiplikator | Slå på en manuell korreksjon for batterispenningsmålinger | Av |
| ADC-overstyring | Selve korreksjonsfaktoren, vist bare mens overstyringen er på | — |
| Batteri INA_2XX I2C-adresse | Adressen til en ekstern INA-serie strømsensor, hvis den er montert | 0 |
| Minste våketid | Kortest tid noden forblir våken når den er vekket | 10 sekunder |
| Strømsparing | Sov så mye som mulig. For sporer- og sensorrollene inkluderer dette LoRa-radioen. Ikke for en node du bruker med appen, eller en node uten brukerknapp | Av |
| Slå av ved strømbrudd | Hvor lenge etter at ekstern strøm er fjernet før noden slås av. **Ikke satt** deaktiverer det, og verdier under 30 sekunder settes opp til 30 | Ikke satt |
| Varighet for dyp dvale | Hvor lenge den dypeste dvaletilstanden varer | — |
| Vent på Bluetooth i | Hvor lenge den venter på at en telefon skal koble til før den sover | 1 minutt |

## Nettkonfigurasjon

På **Innstillinger → Enhetskonfigurasjon → Nett**, på noder med Wi-Fi eller Ethernet. Når noden er på et nettverk, viser et kort øverst **Gjeldende tilkoblinger:** nodens **Wi-Fi-IP:** eller **Ethernet-IP:**.

> ⚠️ **Advarsel:** Å slå på **WiFi aktivert** eller **Ethernet aktivert** avbryter Bluetooth-forbindelsen mellom telefonen og noden. Koble til igjen over nettverket etterpå fra skjermen [Tilkoblinger](connections), eller slå Wi-Fi av igjen fra nodens egen skjerm eller over USB. Å lagre denne skjermen starter alltid noden på nytt.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Adressemodus | **DHCP**, eller **Statisk** med de fire adressefeltene som følger | DHCP |
| Ethernet aktivert | Bruk en kablet tilkobling. Vises bare på maskinvare som har Ethernet | Av |
| IP / Gateway / Nettmaske / DNS | Den statiske adressen, vist bare når **Adressemodus** er **Statisk** | — |
| NTP-server | Server for tidssynkronisering | `meshtastic.pool.ntp.org` |
| Passord | Nettverkspassord. Vises først når **WiFi aktivert** er på | — |
| Rsyslog-server | Server for ekstern logging | — |
| SSID | Nettverksnavnet å koble til. Vises først når **WiFi aktivert** er på. **Velg et Wi-Fi-nettverk fra listen** viser 2,4 GHz-nettverkene rundt telefonen eller datamaskinen (det gjeldende nettverket står øverst, og et hengelås-ikon markerer nettverk med passord). Etter at du har valgt et nettverk med passord, ber et eget vindu om det, og etter **Koble til** får radioen nettverket og passordet med en gang og blir med (som **Send**). Et nettverk uten passord kobler til med en gang. Appen leser aldri telefonens lagrede passord. **Skann Wi-Fi-QR-kode** fyller inn den og **Passord** fra en vanlig Wi-Fi-QR-kode; på Android fyller det samme å holde telefonen mot en Wi-Fi-NFC-brikke mens denne skjermen er åpen, og appen tilbyr å åpne systeminnstillingene hvis NFC er slått av | — |
| UDP-kringkasting | Del mesh-trafikk med andre noder på det lokale nettverket | Av |
| WiFi aktivert | Koble noden til Wi-Fi | Av |

![Nettkonfigurasjon med en statisk IPv4-adresse skrevet inn](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-konfigurasjon

På **Innstillinger → Enhetskonfigurasjon → Bluetooth**, på noder med Bluetooth.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Bluetooth aktivert | Slå nodens Bluetooth av eller på | På, unntatt på noen noder med fargeskjerm |
| Fast PIN | PIN-kode for paring, brukt sammen med **Fast PIN**. Må være seks siffer fra 100000 til 999999, så en ledende null er ikke tillatt. Feltet blir rødt og **Lagre** er deaktivert når du har endret PIN-koden til en ugyldig, eller når **Paringsmodus** er **Fast PIN** og PIN-koden er ugyldig | 123456 |
| Paringsmodus | **Tilfeldig PIN**, **Fast PIN** eller **Ingen PIN (bare koble til)** | **Tilfeldig PIN** på noder med skjerm, **Fast PIN** på noder uten |

## Sikkerhetskonfigurasjon

På **Innstillinger → Sikkerhet**. Skjermen er delt inn i kort: **Pakkeekthet**, **Direktemeldingsnøkkel** (nodens nøkkelpar), **Administratornøkler**, **Logger** og **Administrasjon**.

| Innstilling | Beskrivelse | Standard |
|---------|-------------|---------|
| Administratornøkkel | Offentlige nøkler som har lov til å administrere denne noden eksternt, opptil tre | Ingen |
| Sikkerhetskopi av nøkler | Lagre en kryptert sikkerhetskopi av nodens nøkler på denne telefonen. Bare for din egen node, og ikke i skrivebordsappen | — |
| Feilsøkingslogger | Skriv ut direkte feilsøkingslogging over seriell, og vis og eksporter nodelogger med posisjon fjernet over Bluetooth | Av |
| Slett nøkkelsikkerhetskopi | Fjern den lagrede nøkkelsikkerhetskopien fra denne telefonen | — |
| Administrert enhet | Låser hele listen over konfigurasjon, ikke bare kanaler — hver innstilling på noden blir skrivebeskyttet, og bare en administrator kan endre noe. Kan bare velges når en **Administratornøkkel** har en 32-byte nøkkel, og lagring uten noen 32-byte administratornøkkel igjen slår den av. Appen sjekker bare lengden, så bekreft at en administratorenhet har den tilhørende private nøkkelen før du slår på dette. Hvis alle administratornøkler går tapt, er den eneste gjenopprettingen å slette noden med [Web Flasher](https://flasher.meshtastic.org) | Av |
| Privat nøkkel | Nodens private nøkkel (håndteres forsiktig). Vises sladdet når du ser på en annen node via fjernadministrasjon — fastvaren sender den ikke | Generert av noden |
| Beskyttelsesnivå | Hvordan usignerte pakker behandles: **Streng — krev autentisering**, **Balansert — foretrekk autentiserte** eller **Kompatibel — godta usignerte**. Krever fastvare som støtter pakkesignering; **Streng** ber om bekreftelse | Kompatibel |
| Offentlig nøkkel | Nodens offentlige nøkkel (skrivebeskyttet) | Utledet fra den private nøkkelen |
| Generer privat nøkkel på nytt | Lager et nytt nøkkelpar for denne noden, etter en bekreftelse. Alle som kjente den gamle nøkkelen din må lære den nye | — |
| Gjenopprett nøkler | Skriv de sikkerhetskopierte nøklene tilbake til noden (tilgjengelig når en sikkerhetskopi finnes) | — |
| Seriell konsoll | Seriell konsoll over Stream API | På |

### Låsemodus

Låsemodus krypterer enhetens lagring og krever en passfrase for hver tilkobling. Den krever fastvare som støtter det; raden vises ikke ellers.

> ⚠️ **Advarsel:** Det finnes ingen gjenoppretting av passfrasen. Hvis du mister den, må enheten slettes for å få tilgang igjen, og det ødelegger nøklene, kanalene og innstillingene.

Når du slår det på, må du angi og bekrefte en passfrase, og bekrefte at **det låser feilsøkingsporten (SWD) på maskinvare der låsingen trer i kraft**. Den delen kan ikke reverseres fra appen. Hvis du slår av låsemodus senere, dekrypteres lagringen og enheten starter på nytt, men porten forblir låst. Å åpne den igjen krever en full chip-sletting med en feilsøkingsprobe, og det ødelegger alt på enheten.

Sammen med passfrasen angir du grensene som avslutter en økt automatisk:

| Felt | Hva det gjør |
|---|---|
| Gjenværende oppstarter | Hvor mange oppstarter av enheten den opplåste tilstanden overlever. Starter på 50 |
| Timer til utløp | Veggklokkens levetid for den opplåste tilstanden |
| Øktgrense (minutter) | En oppetidsgrense per oppstart for den opplåste tilstanden. 0, standarden, betyr ingen grense |

Når den er aktiv, viser raden *Aktiv — lagring kryptert, denne tilkoblingen godkjent* når den er låst opp, eller *Aktiv — skriv inn passfrasen din for å låse opp denne tilkoblingen* når den ikke er det. **Lås nå** avslutter den gjeldende økten med en gang. Gjentatte feil passfraser begrenses med en forsinkelse før du kan prøve igjen.

## Relaterte emner

- [Innstillinger — Moduler og administrasjon](settings-module-admin) — valgfrie funksjonsmoduler og administrasjon av enheten
- [Signalmåler](signal-meter) — hvordan modem-forhåndsinnstillinger påvirker terskler for signalkvalitet
- [LoRa-konfigurasjon](https://meshtastic.org/docs/configuration/radio/lora) — detaljert referanse for LoRa-innstillinger på meshtastic.org
- [Første konfigurasjon](https://meshtastic.org/docs/getting-started/initial-config) — veiledning for oppsett av region på meshtastic.org
