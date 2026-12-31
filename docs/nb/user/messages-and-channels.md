---
title: Meldinger og kanaler
parent: Brukerveiledning
nav_order: 3
last_updated: 2026-12-30
description: Send og motta meldinger, administrer kanaler, konfigurer kryptering, søk i samtaler, og bruk hurtigchat, reaksjoner og meldingshandlinger.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Meldinger og kanaler

MT_SW støtter to kommunikasjonsmodi: **kanalkringkastinger** og **direktemeldinger**.

## Kanaler

Kanaler er delte kommunikasjonsgrupper. Alle noder som er konfigurert med samme kanalnøkkel kan lese og sende meldinger på den kanalen.

### Standardkanal

Hver mesh-node kommer med en standardkanal, **LongFast**. Den er kryptert med en kjent standardnøkkel, så alle på samme preset kan lese den.

### Kanalsikkerhet

Hver kanal har et låsikon som viser hvor godt den er beskyttet. Trykk på ikonet for å se den samme forklaringen i appen.

| Ikon | Hva det betyr |
|------|---------------|
| Grønn lukket lås | Kanalen er trygt kryptert, med enten en 128-bits eller en 256-bits AES-nøkkel. |
| Gul åpen lås | Kanalen er ikke trygt kryptert — den bruker ingen nøkkel, eller en kjent énbyte-nøkkel — og den bærer ikke presis posisjon. |
| Rød åpen lås | Ikke trygt kryptert, og kanalen bærer presise posisjonsdata. |
| Rød åpen lås med varselmerke | Ikke trygt kryptert, bærer presise posisjonsdata, og sender disse dataene til internett over MQTT. |

Nøkkellengden alene endrer ikke ikonet: både en 128-bits og en 256-bits nøkkel viser det grønne låsikonet.

> 🔒 **Sikkerhet:** Konfigurer alltid en unik PSK for private samtaler. Standardkanalen er bevisst åpen, slik at nye brukere kan finne mesh-nettet — men du bør lage en egen kryptert kanal for alt som er sensitivt.

### Legge til en kanal

1. Koble til noden din. Raden **Kanaler** er nedtonet til appen har en forbindelse — se [Tilkoblinger](connections).
2. Gå til **Innstillinger**, og trykk deretter **Kanaler** under **Konfigurasjon**.
3. Trykk på **+**-knappen for å legge til en kanal. Redigeringen åpnes på den nye oppføringen.
4. Angi kanalnavnet og **PSK**, og velg om kanalen skal bruke MQTT-uplink og -downlink. Når du gir en ny kanal navn, lages det automatisk en ny 256-bits nøkkel; oppdateringsikonet ved siden av **PSK** lager en ny.
5. Trykk **Lagre** for å lukke redigeringen. Endringen ligger fortsatt bare på telefonen din.
6. Trykk **Send** nederst i kanallisten for å skrive endringene til noden. **Avbryt**, eller å forlate skjermen uten å trykke **Send**, kaster dem bort.
7. Valgfritt: del kanalene med de som trenger tilgang — se [Dele og importere kanaler](#dele-og-importere-kanaler).

Å trykke på en eksisterende kanal åpner samme redigering, der du kan endre navnet, PSK, MQTT-uplink og -downlink, og posisjonsnøyaktigheten. På en kanal som ikke er trygt kryptert, er **Presis posisjon** deaktivert, og glidebryteren for nøyaktighet stopper på 15 bit. Fra fastvare 2.7.13 har redigeringen også **Demp på radioen**, for din egen node og via ekstern admin. Den demper kanalens summer, LED og skjermvarsler på radioen, og varslene i alle apper som er koblet til den, unntatt et kritisk varsel eller en melding som nevner deg. En melding med et bjelletegn utløser fortsatt radioens bjellevarsler, hvis de er på. På fanen **Meldinger** viser en slik kanal demp-ikonet, og dialogen **Demp varsler** sier at den er dempet på radioen. En delt kanalkode inneholder aldri en demping, og ved import beholdes dempingene appen sist leste fra noden din. Alle endringer på denne skjermen — legge til, redigere, slette eller dra en kanal i ny rekkefølge — venter på **Send** på samme måte.

### Dele og importere kanaler

På skjermen **Kanaler** trykker du **Del kanaler** for å vise en QR-kode og en lenke til kanalene på noden din. På Android legges QR-koden også ved som bilde når du deler lenken. På datamaskin lagrer **Lagre QR-kode** koden som PNG, slik det gjøres i en nettleser som ikke kan dele tekst. Velg hva koden gjør på den andre personens node før du deler den:

- **Erstatt** overskriver alle kanaler på deres node med dine og bruker dine LoRa-innstillinger.
- **Legg til** beholder deres kanaler og LoRa-innstillinger og legger til dine.

På en Android-telefon med Bluetooth skriver **Skriv ut etikett** i denne dialogen koden ut som en kanaletikett på en Niimbot D110- eller B1-etikettskriver, på samme måte som en [kontakt skrives ut som navneskilt](nodes#skrive-ut-en-navnelapp). Etiketten viser første kanal, dens region og preset, og sier om skanning legger til kanaler eller erstatter dem. Et sett kanaler der QR-koden er for tett til å skannes fra etiketten, skrives ikke ut; del færre kanaler for å skrive ut en.

For å ta imot andres kanaler bruker du importknappen på samme skjerm: **Skann QR-kode for delte kanaler**, **Skriv inn lenke til delte kanaler**, eller, på en telefon med NFC, **Skann delte kanaler via NFC**. Dialogen **Importer kanaler** viser de innkommende kanalene. En kode laget med **Erstatt** åpnes med **Erstatt** valgt, en kode laget med **Legg til** tilbyr bare **Legg til**, og knappene **Erstatt** og **Legg til** velger bare modus: ingenting endres på noden din før du trykker **Erstatt kanaler** eller **Legg til kanaler**. En kanal som videresender meldinger til eller fra MQTT, eller deler posisjonen din, sier det på sin rad.

- **Erstatt** fjerner kanalene på noden din, og lister deretter alle LoRa-innstillinger som endres. Endringer i sending og mottak, for eksempel å slå av sending, kommer først i sin egen gruppe.
- **Legg til** beholder kanalene og LoRa-innstillingene på noden din, lar deg velge hvilke innkommende kanaler du vil ha, og viser hvor mange kanalplasser som er i bruk. Hvis utvalget ikke får plass, står det hvor mange nye kanaler du må fjerne haken fra. Bare når noden din er full kan du fjerne haken fra en kanal som allerede finnes der, for å gjøre plass, og en rød linje sier da hvor mange av kanalene dine som fjernes. En innkommende kanal med samme navn som en av dine, men en annen nøkkel, merkes på raden.

Tittelen og knappene **Avbryt** og bekreft holdes synlige mens listen ruller. Hvis importen mislykkes, for eksempel fordi noden koblet fra, sier en melding det med en knapp **Prøv igjen**. Helt til appen har lest kanalene på noden din, sier dialogen det, og ingen av bekreftelsesknappene kan trykkes.

En kanallenke som deles inn i MT_SW fra en annen app, åpner alene den samme dialogen **Importer kanaler**. Annen delt tekst åpnes som en melding som kan sendes.

### Arkiverte kanaler

En samtale hører til kanalen den ble ført på, ikke til plassen kanalen hadde. Når en kanal forlater noden din — du skanner en annen kanal-QR, bytter nøkkelen til en kanal, eller bytter modem-preset — blir samtalen **arkivert** i stedet for slettet eller slått sammen med det som tar plassen.

En arkivert samtale:

- ligger i listen **Kanaler** under navnet kanalen hadde, under kanalene på noden din, merket med et historikkikon;
- beholder hele meldingshistorikken sin, og kan søkes i som vanlig;
- er skrivebeskyttet — du kan ikke sende, svare eller reagere, fordi kanalen ikke lenger finnes på noden å sende på, og den tilbys ikke som delingsmål;
- kommer tilbake automatisk hvis du legger til nøyaktig den samme kanalen igjen, og flytter meldingene tilbake til den aktive plassen.

Å bytte modem-preset arkiverer også kanalen: presetet er en del av identiteten til en standardkanal, så **LongFast** og **MediumFast** er ulike kanaler, selv om verken navn eller nøkkel er endret. Å bare endre region arkiverer ingenting.

For å fjerne en arkivert samtale for godt, sveip den til venstre i samtalelisten, eller trykk og hold den og slett den fra handlingslinjen.

## Direktemeldinger

Direktemeldinger (DM) går til én bestemt node. Når begge nodene har hverandres offentlige nøkler, krypterer noden din meldingen med den andre nodens offentlige nøkkel, slik at ingen andre i mesh-nettet kan lese den — heller ikke noder som deler kanalen din. En lisensiert (ham-)node krypterer aldri: direktemeldingene går ukryptert ut, kan leses av alle innen rekkevidde, og bare en lisensiert node tar imot dem.

Hvis ikke noden din er lisensiert, må den allerede ha den andre nodens offentlige nøkkel før den kan sende en DM. Nøkler sendes i nodeinfo, som noder kringkaster med jevne mellomrom, så nøkkelen kommer vanligvis av seg selv når du har hørt fra noden. Inntil det skjer, nekter en node som har sitt eget nøkkelpar — standard — å sende i stedet for å falle tilbake til kanalkryptering, og meldingen viser **Mottakernøkkel utilgjengelig**.

En samtale med offentlig nøkkel har et krypteringsikon i toppraden. Et grønt lukket lås-ikon betyr at direktemeldingen er beskyttet med offentlig nøkkelkryptering; en rød, gjennomstreket nøkkel betyr at nodens offentlige nøkkel har endret seg og ikke lenger stemmer med den som noden din lagret. Trykk på ikonet for detaljer. Dette ikonet beskriver samtalens kryptering, så det beholder låsene på alle fastvareversjoner i stedet for å vise de signerte eller verifiserte merkene fra nodelisten. Et svar som kommer kryptert med en kanalnøkkel i stedet for offentlig nøkkelkryptering, blir i samme samtale og får et gult åpent lås-ikon ved siden av signaldetaljene; alle med den kanalnøkkelen kan lese det. Hold inne meldingen for detaljer.

### Sende en direktemelding

1. Åpne fanen **Meldinger** og velg en samtale, eller trykk og hold en node i nodelisten og velg **Melding**.
2. Skriv meldingen og trykk **Send**.

På et fysisk tastatur sender Enter meldingen og Shift+Enter starter en ny linje. Enter-tasten på skjermtastaturet starter alltid en ny linje.

### Administrere samtalelisten

Fanen **Meldinger** lister samtalene dine. Hver rad viser det du
trenger å vite med et blikk, og du kan handle på den direkte:

- **Usendte utkast overlever.** Skriv i en samtale og gå uten å sende, og teksten er der når du kommer tilbake.
  Raden viser den som `Utkast: …` i stedet for siste melding — et usendt utkast er det raden venter på *deg* for.
- **Ulest-merke.** Et tall ligger på raden til du åpner samtalen.
- **Sveip til høyre for å dempe** (sveip igjen for å slå på lyden) og **sveip til venstre for
  å slette**. Et sveip demper til du slår på lyden igjen. Sletting spør først; demping viser
  en melding med **Angre**. Disse dempingene er telefonens egne; en kanal dempet på radioen
forblir dempet til du slår av **Demp på radioen** i [kanalredigeringen](#legge-til-en-kanal).
- **Trykk og hold for å velge** en eller flere samtaler, og bruk handlingslinjen til å **Fest**, **Merk som
  ulest**, dempe eller slette dem samlet. Dempeknappen på handlingslinjen åpner **Demp varsler**, der du velger
  **8 timer**, **1 uke** eller **Alltid**, eller **Slå på lyd**. Når alle valgte samtaler allerede er festet,
blir **Fest** til **Løsne**. Festede samtaler har et festemerke og flyttes øverst i **sin egen seksjon**.
- **(i)-ikonet øverst i listen** åpner en kort veiledning: hva trykk, trykk
  og hold og sveip gjør, hvordan du demper, og hva leveringsmerkene betyr.
- **Dempetidene er like overalt:** 1 time, 24 timer, 2 dager, 1 uke, 2 uker, 1 måned eller alltid (private samtaler, kanaler og en
  enhet på en kanal). Eldre 8-timers demping virker til den utløper.
Dempede meldinger lagres fortsatt; bare varsler og lyd er av.
- **Listen er delt i Kanaler og Direktemeldinger**, hver med en sammenleggbar overskrift og hver sortert
  for seg — slik at en festet direktemelding stiger innen sin egen seksjon, ikke over kanalseksjonen.

### Samtalebobler

På Android 11 og nyere kan et meldingsvarsel åpnes som en flytende **boble**
som ligger over alt annet du gjør. Trykk på boble-ikonet på varselet for å gjøre
en samtale til boble; Android husker valget per samtale, og systemets
innstillinger for bobler styrer om de tilbys i det hele tatt.

### Meldingsstatus

En statusetikett vises bare under **dine egne** utgående meldinger (innkommende meldinger fra andre viser ingen statusetikett):

| Status | Betydning |
|--------|-----------|
| Sender... | I kø eller allerede overlevert til noden din, ennå ikke avgjort i den ene eller andre retningen. Begge stadiene har samme tekst, men ikonet og fargen endrer seg etter hvert — en gul opplastingssky mens den står i kø, en blå pil når noden din har den |
| Levert til mottaker | En bekreftelse kom tilbake for en direktemelding |
| Levert til mottaker · bevist | Den sterkeste bekreftelsen. Bekreftelsen hadde et bevis som bare mottakeren kunne ha laget. Krever fastvare 2.8.1 eller nyere |
| Leveringsbevis mislyktes | Noe bekreftet meldingen uten nøkkelen som bare mottakeren har, så bekreftelsen viser ikke at mottakeren fikk den |
| Levert til mesh | For en kanalkringkasting nådde meldingen mesh-nettet (kringkastinger har ingen bekreftelse per mottaker) |
| Videresendt, ikke bekreftet av mottaker | For en direktemelding, vist i advarselsfarge — meldingen ble videresendt, men ingen bekreftelse har kommet tilbake ennå |
| Ruter via SF++-kjede… | Ruting og buffring via Store & Forward Plus Plus-kjeden |
| Bekreftet på SF++-kjede | Bekreftet levert via SF++-kjeden |
| Feil | Levering mislyktes — trykk på statusen for den konkrete årsaken (se [Leveringsfeil](#leveringsfeil)) |

Trykk på statusen under en melding du sendte for å åpne leveringsdetaljene. For en mislykket melding, eller en direktemelding merket **Videresendt, ikke bekreftet av mottaker**, velg **Send på nytt** for å sende den igjen. Meldingen beholder plassen sin i samtalen, og statusen starter på nytt. **Send på nytt** tilbys ikke for **Kanal/nøkkel-mismatch** eller **Meldingen er for stor til å sendes**, som et nytt forsøk ikke løser, eller i en arkivert samtale.

Samme dialog viser hvilken node som videresendte: for en kanalmelding noden som videresendte den, og for en direktemelding noden som videresendte bekreftelsen tilbake, for eksempel **Bekreftelse videresendt av Ridge (0x5A)**. En pakke bærer bare siste byte av videresenderens node-ID, så navnet er appens beste treff blant nodene den kjenner, og kan være feil. Ingen linje vises når ingen videresending ble registrert, når bekreftelsen kom direkte fra mottakeren, eller når noden din fikk den via MQTT. En bekreftelse som gikk over en MQTT-bro og deretter nådde noden din via LoRa, navngir sin siste LoRa-videresender, hvis noden din kjører fastvare 2.7.5 eller nyere.

### Leveringsfeil

Når en melding ikke leveres, viser feilindikatoren hva som gikk galt:

| Feil | Betydning | Hva du gjør |
|------|-----------|-------------|
| Ingen rute | Det finnes ingen vei til målnoden | Mottakeren kan være frakoblet eller utenfor mesh-rekkevidde. Prøv senere eller flytt nærmere. |
| Ingen radiogrensesnitt | Ingen radiogrensesnitt tilgjengelig for sending | Kontroller at noden din er koblet til og tilgjengelig. |
| Kunne ikke levere til mesh | Forsøkene er brukt opp. Samme etikett dekker tre underliggende årsaker — en videresender som avviser (NAK), en vanlig tidsavbrudd, og tomme retransmisjoner. En melding en videresender allerede har bekreftet, beholder **Levert til mesh** eller **Videresendt, ikke bekreftet av mottaker** når retransmisjonene går tomme | Flytt nærmere, forbedre signalet, eller vent til forholdene blir bedre. Trykk på feilen for den konkrete årsaken. |
| Hastighetsbegrenset | Mesh-nettet strupper deg fordi du sender for raskt | Vent før du sender igjen. |
| Ikke autorisert | Mottakeren avslo forespørselen | Kontroller at du har riktig kanal og riktige nøkler for den noden. |
| Mottaker trenger nøkkelen din | Direktemeldingskryptering kunne ikke fullføres fordi den andre noden ikke har din offentlige nøkkel ennå | Utveksle nodeinfo — nøkkelen følger med. Vanlig ved første DM til en ny kontakt. |
| Mottakernøkkel utilgjengelig | Du har ikke mottakerens offentlige nøkkel | Vent på at nodeinfoen deres kommer, eller be dem kringkaste den. |
| Kunne ikke sende kryptert melding | Kryptering mislyktes for denne direktemeldingen | Kontroller at begge nodene har utvekslet nøkler og er på kompatibel fastvare. |
| Admin-økten utløpt | En ekstern admin-økt fikk tidsavbrudd | Åpne innstillingene til den eksterne noden på nytt for å starte en ny økt. |
| Admin-nøkkel ikke autorisert | Målnoden godtar ikke admin-nøkkelen din | Kontroller at admin-nøkkelen stemmer på begge nodene. |
| Kanal/nøkkel-mismatch | Målkanalen/nøkkelen stemmer ikke | Kontroller at begge nodene deler samme kanal og PSK. |
| Meldingen er for stor til å sendes | Meldingen overskrider maksimal nyttelaststørrelse | Forkort meldingen og prøv igjen. |
| Ingen respons fra appen | App eller plugin svarte ikke på forespørselen | Prøv igjen, eller kontroller tilstanden til målappen eller modulen. |
| Duty cycle-grense | Regional grense for sendetid er nådd | Vent til duty cycle-vinduet er tilbakestilt. |
| Ugyldig forespørsel | Feilformatert eller ugyldig forespørsel | Prøv igjen etter å ha oppdatert eller startet appen på nytt, hvis dette vedvarer. |

> 💡 **Tips:** De fleste leveringsfeil løser seg selv. Hvis en node av og til er nåbar, prøver mesh-nettet på nytt. Ved vedvarende **Ingen rute**-feil, kontroller at mellomliggende ruternoder er på nett.

## Meldingsfunksjoner

### Hurtigchat

Forhåndsdefinerte meldinger for rask kommunikasjon, nyttig når det er upraktisk å skrive (hansker, liten skjerm, hastesituasjoner):

- Hurtigchat-raden er skjult til du slår den på. Åpne en samtale, trykk på menyen med tre prikker i toppraden, og trykk deretter **Vis hurtigchat-meny**. **Skjul hurtigchat-meny** legger raden bort igjen.
- Raden har ett innebygd element, 🔔-varselbjellen. Den legger til en varselmelding med et bjelletegn, som klienter som støtter det markerer som varsel. Alle andre knapper på raden er laget av deg.
- Legg til, rediger, flytt og slett dine egne elementer fra samme meny med tre prikker — trykk **Hurtigchat-valg**.

![Hurtigchat-valg](../../assets/screenshots/messages_quick_chat.png)

Hvert hurtigchat-element har et **Navn** — knappens tekst, maks fem tegn, alltid med store bokstaver, og fylt ut automatisk fra meldingsteksten — og **Melding** den bærer. En bryter avgjør hva trykk på knappen gjør. Et nytt element starter på **Send med én gang**, så et trykk sender meldingen med en gang; slår du av bryteren, endres etiketten til **Legg til i melding**, som setter teksten i inndatafeltet slik at du kan redigere den først.

![Ny hurtigchat-dialog med navn, melding og bryter for send med én gang](../../assets/screenshots/messages_edit_quick_chat.png)

### Søke i meldinger

Søk dekker hele historikken i en samtale, fra chatskjermen:

1. Åpne en samtale (en kanal eller en direktemelding).
2. Trykk på **søkeikonet** i toppraden.
3. Skriv i feltet **Søk i meldinger…**. Søket kjører mens du skriver, på tvers av alle lagrede meldinger i samtalen.
4. Bruk telleren **N / M** og **forrige/neste-pilene** for å hoppe mellom treffene, som er markert i samtalen.

![Søkefelt for meldinger med teller for treff og piler forrige/neste](../../assets/screenshots/messages_search_bar.png)

Søket holder seg innenfor samtalen du åpnet det fra, og når ikke andre kanaler eller kontakter. Det søker i meldingene som er lagret på telefonen din, så det fungerer uten nett.

### Meldingsfilter

Samtalens meny med tre prikker har også meldingsfilteret, som skjuler meldinger som inneholder ord du oppgir. **Meldingsfilter** åpner innstillingene, **Vis N filtrerte** viser det som er skjult i denne samtalen, og **Slå av filter her** slår det av for denne samtalen alene. Se [Innstillinger — Moduler og admin](settings-module-admin) for ordlisten.

### Meldingsbobler

Meldinger vises som chatbobler — sendte meldinger til høyre, mottatte til venstre. Hver boble viser avsender, tidspunkt og leveringsstatus. Meldinger med svar har en sitatforhåndsvisning av originalmeldingen over svaret.

### Tekstformatering

Meldinger støtter lett innebygd **Markdown**. Mottatte meldinger viser stilen med syntakstegnene fjernet:

| Type | Syntaks | Vises som |
|------|---------|-----------|
| Fet | `**bold**` | **fet** |
| Kursiv | `*italic*` | *kursiv* |
| Gjennomstreking | `~~strike~~` | ~~gjennomstreket~~ |
| Innebygd kode | `` `code` `` | monospace `code` |
| Lenke | `[label](https://example.com)` | en klikkbar **etikett** |

Når du skriver, sett fokus i meldingsfeltet og skriv minst tre tegn for å vise en **formateringslinje** under feltet. Marker tekst og trykk en stil for å pakke den inn (trykk igjen for å fjerne den); uten markering setter en stil inn et tomt par med markøren mellom tegnene. Lenkeknappen åpner en dialog for å skrive inn en nettadresse. Mens du skriver, viser feltet den formaterte teksten, men meldingen du sender inneholder fortsatt Markdown-tegnene.

Formatering sendes som bokstavelige tegn på mesh-nettet, de samme bytene som Apple-klienten sender. Klienter som ikke støtter Markdown (eldre apper, enkle fastvareklienter) viser de rå `**`/`~~`-tegnene. Nettadresser, e-postadresser og telefonnumre lenkes automatisk, enten du bruker Markdown eller ikke.

### Omtaler

Skriv `@` mens du skriver for å nevne en node — en velger foreslår passende kontakter mens du skriver. I en mottatt melding vises en omtale som en uthevet brikke med nodens navn; trykk på den for å hoppe rett til nodens detaljside.

### Reaksjoner

Reager på meldinger med emoji:
- **Trykk og hold** en melding — eller dobbelttrykk den — for å vise en hurtigreaksjonslinje over boblen. Å åpne linjen sender ingenting.
- Linjen leser fra venstre: **Flere meldingshandlinger** (tre prikker), **Flere reaksjoner** (legg til), deretter dine mest brukte emojier, den mest brukte rett ved siden av legg til-knappen.
- Trykk på en emoji i linjen for å sende den; trykk **Flere reaksjoner** for å åpne hele velgeren, eller hvor som helst
  utenfor linjen for å lukke den uten å sende. En reaksjon er en ekte mesh-pakke, så den sendes bare når du velger en emoji.
- Reaksjoner vises under meldingsboblen
- Flere brukere kan reagere på samme melding
- Du kan reagere på dine egne meldinger eller andres
- Trykk og hold på en reaksjonsbrikke for å åpne den samme linjen
- Trykk på en reaksjonsbrikke for å se hvem som reagerte. En mottatt reaksjon nevner noden som videresendte
  den, og leveringsdetaljene for din egen reaksjon nevner videresenderen på samme måte som for en sendt melding

![Emoji-reaksjonsmerker under en melding](../../assets/screenshots/messages_reaction.png)

Reaksjoner bruker mindre mesh-båndbredde enn fulle tekstmeldinger.

### Svare

**Sveip en melding mot høyre** for å svare på den — skriveboksen åpnes med den meldingen sitert.
Når du sveiper forbi svar-terskelen, aktiveres handlingen; slipper du før den, spretter den tilbake uten at noe sendes.
Svar finnes også i handlingsarket, som åpnes ved å trykke og holde og deretter trykke **Flere meldingshandlinger**.

### Dagsskillere

Meldinger grupperes etter dag. Skilleren over første melding hver dag viser **I dag**
eller **I går** for de to siste dagene, og selve datoen for eldre.

### Hopp til siste

Å scrolle tilbake i en samtale viser en hopp-til-siste-knapp. Når meldinger kommer mens du er scrollet opp,
viser den den siste avsenderen og legger til et antall andre uleste
meldinger. Tallet er meldinger, ikke personer — fem uleste fra én person
vises som navnet hans eller hennes **+4**.

### Meldingshandlinger

Trykk og hold eller dobbelttrykk en melding for å åpne hurtigreaksjonslinjen, og trykk deretter **Flere meldingshandlinger**
(overløpsikonet på linjen) for å åpne handlingsarket. Emoji-raden går over toppen av arket — der reaksjonene ligger. Under den vises
**Signert · verifisert** på en melding hvis signatur noden din sjekket mot avsenderens nøkkel, og **Leveringsbevis**, **Leveringsbevis mislyktes**
eller **Leveringsbevis ikke sjekket** vises når bekreftelsen for meldingen din
hadde et leveringsbevis. Meldingens tidspunkt og leveringsstatus kommer etter det,
og for en mottatt melding noden som videresendte den til deg, for eksempel
**Videresendt av Ridge (0x5A)**. Ingen videresender vises for en melding
som ble hørt direkte fra avsenderen, eller en som noden din fikk via MQTT.
En melding som gikk over en MQTT-bro og deretter nådde noden din via LoRa,
viser sin siste LoRa-videresender, hvis noden din kjører fastvare 2.7.5 eller nyere. Deretter disse handlingene:

- **Svar** — siter meldingen i svaret ditt
- **Kopier** — kopier meldingsteksten til utklippstavlen
- **Oversett** — oversett en mottatt melding til enhetens språk, og bytt mellom original og oversatt tekst (kun Google Play-versjonen; bruker oversettelse på enheten). Den første oversettelsen til et språk ber om å laste ned en engangs språkmodell og viser størrelsen, og oversetter etter at nedlastingen er ferdig. Hvis nedlastingen mislykkes, eller meldingen allerede er på ditt språk, sier appen det i stedet for å oversette
- **Velg** — start flervalg, slik at du kan handle på flere meldinger samtidig
- **Demp meldinger fra denne enheten på denne kanalen** — (kun kanaler, ikke på dine egne meldinger) velg en dempetid fra listen. Meldingene lagres og er fortsatt synlige; bare varsler og lyd er av, og bare på den ene kanalen. Et lite høyttalerikon vises ved siden av den dempede enhetens navn, og samme menyvalg blir til **Slå på lyd for denne enheten på denne kanalen**. Dempingen overlever en omstart av appen
- **Slett** — fjern meldingen fra denne telefonen. Det virker på enhver melding i samtalen, din eller ikke, og fjerner den ikke fra noens andre node eller telefon

### Meldingsprioritet

Appen sender alle meldinger du skriver med samme, standard prioritet — det finnes ingen nød- eller
varselklasse å velge, og ingenting i appen løfter en direktemelding over en kanalkringkasting.
Eventuell prioritering mellom dem skjer i fastvaren, ikke her. (Appen merker noen av sine egne
interne pakker, for eksempel admin- og traceroute-pakker, som pålitelige eller bakgrunnstrafikk,
men det kan du ikke styre fra meldingsskriveren.)

### Meldingsgrenser

- **Maks lengde:** 200 byte (omtrent 200 tegn for ASCII-tekst)
- Grensen på 200 byte gjelder skriveren i appen — selve mesh-nyttelasten er 233 byte, så meldinger fra andre avsendere (f.eks. App Functions) kan komme litt lengre
- **Hastighetsbegrensning:** Mesh-nettet fordeler sendetid rettferdig; stor meldingsmengde kan bli strupet
- **Levering:** Meldinger sendes automatisk på nytt hvis ingen bekreftelse kommer

## Beste praksis

- Bruk kanaler til gruppekoordinering
- Bruk direktemeldinger til private samtaler person til person
- Hold meldingene korte — båndbredden i mesh-nettet er begrenset
- Konfigurer kryptering for sensitive samtaler

## Relaterte emner

- [Noder](nodes) — trykk på en node for å starte en direktemelding
- [Innstillinger — Radio og bruker](settings-radio-user) — konfigurer kanalkryptering og presets
- [MQTT](mqtt) — bro kanalmeldinger til internett
- [Kanalkonfigurasjon](https://meshtastic.org/docs/configuration/radio/channels) — detaljerte kanalinnstillinger på meshtastic.org
