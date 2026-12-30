---
title: MQTT
parent: Udhëzuesi i përdoruesit
nav_order: 11
last_updated: 2026-12-26
description: Lidhni rrjetin tuaj me internetin — konfigurimi i brokerit MQTT, shtresat e enkriptimit dhe raportimi në hartë.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT e lidh rrjetin tuaj mesh me internetin, duke mundësuar komunikim në distancë më të madhe se rrezja e radios.

## Përmbledhje

Moduli MQTT e lidh nyjën tuaj me një broker MQTT, duke lejuar:
- Mesazhet të arrijnë nyjat në rrjete të ndryshme fizike mesh përmes internetit
- Integrimin me sistemet e automatizimit të shtëpisë dhe të monitorimit
- Publikimin e pozicioneve të nyjave në hartën publike të rrjetit
- Rrjedha të personalizuara të të dhënave për regjistrim dhe alarme

## Si funksionon

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Një nyjë-portë me qasje në internet (Wi-Fi ose Ethernet) publikon mesazhet e rrjetit te një temë MQTT. Portat e largëta të abonuara në të njëjtën temë i fusin ato mesazhe në rrjetin e tyre lokal.

## Konfigurimi

### Aktivizimi i MQTT

1. Shkoni te **Cilësimet → Konfigurimi i moduleve → MQTT**.
2. Ndizni **MQTT Enabled**.
3. Konfiguroni lidhjen me brokerin:

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| **Adresa** | Emri i serverit të brokerit MQTT. Bosh do të thotë brokeri publik | mqtt.meshtastic.org |
| **Përdoruesi** | Vërtetimi në broker | meshdev |
| **Fjalëkalimi** | Vërtetimi në broker | large4cats |
| **Enkriptimi i aktivizuar** | Paketat e publikuara mbeten të enkriptuara me çelësin e kanalit | Aktivizuar |
| **Dalja JSON e aktivizuar** | Shfaqet vetëm për një nyjë me firmware më të vjetër se 2.8, ose kur cilësimi është ende i ndezur. Shih [Formatet e mesazheve](#formatet-e-mesazheve) | Çaktivizuar |
| **TLS Enabled** | Lidhje e sigurt me brokerin | Çaktivizuar |
| **Tema rrënjë** | Tema bazë për mesazhet. Shkronjat e çdo alfabeti pranohen. Fusha bosh përdor parazgjedhjen e firmware-it | `msh`, që nyja e shkruan si `msh/<REGION>` kur vendosni një rajon ndërsa përdor brokerin publik |
| **Përfaqësuesi MQTT i klientit** | Përcjell MQTT përmes aplikacionit të lidhur | Çaktivizuar |
| **Raportimi në hartë** | Raporton pozicionin në hartën publike | Çaktivizuar |

Një temë rrënjë që nyja do ta refuzonte e bën fushën të kuqe dhe e pengon **Ruaj**: hapësira ose karaktere kontrolli, `+` ose `#`, një vizë e pjerrët në fund, dy vizë të pjerrëta njëra pas tjetrës, ose një segment i fundit `2`. Fusha pranon deri në 31 bajt (æ, ø dhe å numërohen si dy) dhe e injoron shkrimin mbi atë kufi.

### Gjendja e lidhjes dhe Testi i lidhjes

Në krye të ekranit të cilësimeve MQTT shfaqet gjendja e përcjelljes që ekzekuton ky aplikacion:
**Connected**, **Connecting…**, **Reconnecting…**, **Disconnected**, ose **Inactive**. Shkruhet
**Inactive** sa herë që aplikacioni nuk përcjell, çka përfshin rastin normal kur një nyjë
arrin brokerin përmes Wi-Fi ose Ethernet të vet. Lidhja e vetë nyjës me brokerin
nuk raportohet këtu.

Kur brokeri e pranon lidhjen por refuzon një abonim, gjendja i emëron temat e refuzuara dhe arsyen e brokerit: *I lidhur, por brokeri refuzoi çdo temë* kur nuk u dha asnjëra, ose *I lidhur, por brokeri refuzoi* e më pas temat, kur u dhanë vetëm disa. Shkaku i zakonshëm është lista e kontrollit të aksesit të brokerit.

**Testo lidhjen** e provon brokerin përpara se të ruani cilësimet në nyjë, dhe dallon llojet e dështimit: emri i serverit nuk zgjidhet, lidhja TCP refuzohet, TLS dështon, përpjekja skadon, ose brokeri i refuzon kredencialet me një arsye.

Në kompjuter, një broker, certifikata e të cilit vjen nga një autoritet privat certifikimi, punon kur ai autoritet është i besuar nga sistemi operativ. Rinisni aplikacionin pasi të shtoni autoritetin.

Në aplikacionin web, shfletuesi e arrin një broker vetëm me WebSocket. Me një adresë të thjeshtë brokeri, përfshirë `mqtt.meshtastic.org` të parazgjedhur, **Testo lidhjen** dhe **Gjej temat afër teje** ndalen me mesazhin „Shfletuesi arrin MQTT vetëm përmes WebSocket. Vendosni adresën e brokerit te URL-ja e saj wss://.”, dhe po ashtu ndalet gjendja, sapo **Përfaqësuesi MQTT i klientit** e ka aplikacionin si përcjellës; pa të gjendja mbetet **Inactive**. Kjo mbulon vetëm atë që lidhet vetë aplikacioni; lidhja e një nyjeje me brokerin përmes Wi-Fi të vet nuk preket.

### Gjej temat afër teje

Tema e rajonit (`msh/US`) mban çdo portë të rajonit. **Gjej temat afër teje**, nën fushën e temës rrënjë, dëgjon brokerin për një minutë dhe liston temat rrënjë më të ngushta në përdorim rreth jush, me numrin e nyjave të dëgjuara në secilën.

- **Afër teje** liston rajonin, pastaj shtetin kur brokeri e tregon në përdorim (`msh/EU_868/DE`), pastaj provincën ose qytetin tuaj, të emërtuara nga pozicioni i nyjës ose, nëse ai mungon, nga vendndodhja e telefonit ose kompjuterit që përdorni. Emrat e vendeve vijnë nga gjeokoduesi i asaj pajisjeje, aty ku ka një (Android), dhe ai mund t'i kërkojë ato në internet; vetë vendndodhja nuk arrin kurrë te brokeri. Temat rrënjë të komunitetit, emrat e të cilave nuk thonë ku ndodhen (`msh/US/DMV`), vijnë pas kur shërbejnë zonën tuaj, nga një drejtori që aplikacioni e rifreskon nga API-ja e Meshtastic.
- **Tema aktive** liston çdo temë tjetër rrënjë të dëgjuar. Temat rrënjë të shtetit ose qytetit tuaj shfaqen të parat, pastaj ato në shtetet fqinje, pastaj pjesa tjetër.
- **Temë e personalizuar** pranon çdo temë rrënjë që pranon nyja: deri në 31 bajt (shkronjat si æ, ø dhe å numërohen si dy), pa vizë të pjerrët në fund, pa `+` ose `#`. Sugjerimet i ruajnë shkronjat e vetë vendit tuaj, kështu që një temë si `msh/EU_868/NO/Østlandet` ofrohet dhe ruhet ashtu siç është shkruar.

Gjetësi vetëm abonohet dhe nuk publikon asgjë. Zgjedhja e një teme e plotëson fushën e temës rrënjë, dhe asgjë nuk arrin te nyja derisa të ruani. Kërkon që rajoni LoRa të jetë i vendosur. Pa vendndodhje, ose në kompjuter, lista ende shfaq rajonin dhe çdo temë rrënjë që dëgjon.

### Përfaqësuesi MQTT në këtë aplikacion

Nëse nyja juaj nuk ka qasje të vetë në internet, mund ta përdorë aplikacionin si portën e saj MQTT. Ndizni **MQTT Enabled** dhe **Përfaqësuesi MQTT i klientit** te konfigurimi i modulit. Aplikacioni pastaj përcjell trafikun MQTT mes nyjës dhe brokerit, përmes lidhjes së internetit të telefonit ose kompjuterit tuaj.

Ndërrimi **Përfaqësuesi MQTT në këtë aplikacion** në krye të ekranit të cilësimeve MQTT tregon nëse ky përcjellës po punon dhe ju lejon ta ndaloni (ose rinisni) menjëherë, pa ndryshuar dhe riruajtur konfigurimin MQTT të nyjës. Një temë rrënjë që përmban `+` ose `#` e ndalon përcjellësin me mesazhin **MQTT u ndal: tema rrënjë përmban + ose #. Hiqeni te cilësimet MQTT.** Hiqni karakterin, ruani cilësimet MQTT, dhe ndizeni përsëri përcjellësin kur nyja të rilidhet.

Në Android, aplikacioni e mban telefonin zgjuar ndërsa releja është e lidhur me brokerin, kështu mesazhet vazhdojnë të kalojnë edhe me ekranin të fikur. Kjo përdor më shumë bateri. Fikeni çelësin kur nuk ju duhet releja.

### Broker publik i parazgjedhur

Komuniteti mban një broker publik në `mqtt.meshtastic.org`. Ai është për përdorim të përgjithshëm dhe për testime.

Kur ky aplikacion përcjell MQTT për nyjën, lidhjet me atë broker përdorin gjithmonë TLS në portën 8883, edhe kur **TLS Enabled** është i fikur. Ky përmirësim është i aplikacionit, dhe ndërruesi e thotë këtë. Një nyjë që arrin brokerin përmes Wi-Fi ose Ethernet të vet nuk detyron asgjë: përdor **TLS Enabled** siç është ruajtur, kështu që ndizeni vetë, ose nyja lidhet pa enkriptim në portën 1883. Për çdo broker tjetër, ndërruesi vendos në të dyja rastet. Një port i shkruar në adresë, si në `broker.example.com:8884`, ruhet; pa të, TLS përdor portën 8883 dhe lidhjet e thjeshta përdorin 1883.

> 🔒 **Privatësia:** Mesazhet në brokerin publik mund t'i lexojë kushdo që është i abonuar. Përdorni gjithmonë enkriptimin e kanalit për komunikime private.

### Broker privat

Për privatësi dhe kontroll më të mirë, mund të ngrini brokerin tuaj MQTT:
- Mosquitto (i lehtë, me burim të hapur)
- HiveMQ
- EMQX

Konfiguroni nyjën tuaj të tregojë te broker-i juaj privat me kredencialet e duhura.

## Raportimi në hartë

Kur **Raportimi në hartë** është i ndezur, nyja juaj publikon periodikisht një raport në hartë te brokeri. Raporti del i pa enkriptuar, me çfarëdo çelësash që përdorin kanalet tuaja, dhe mban ID-në e nyjës, emrin e gjatë dhe të shkurtër, vendndodhjen e përafërt, modelin e harduerit, rolin, versionin e firmware-it, rajonin LoRa, preset-in e modemit dhe emrin e kanalit kryesor.

Ndezja e tij hap një kartelë pëlqimi. Ndizni **Pranoj.** dhe zgjidhni një **Intervalin e publikimit në hartë** prej një ore ose më shumë — ekrani nuk ruan derisa ta bëni këtë. Një rrëshqitës, pa etiketën e vet, cakton saktësinë e pozicionit nga 12 deri në 15, dhe aplikacioni e tregon saktësinë që rezulton si distancë ±, kështu që mund të publikoni një vendndodhje të përafërt, jo një të saktë.

Raportet shfaqen te [meshmap.net](https://meshmap.net) dhe shërbime të ngjashme hartash të komunitetit.

> 🔒 **Privatësia:** Një raport në hartë mund ta lexojë kushdo që është i abonuar te brokeri. Mbajeni **Raportimin në hartë** të fikur nëse nuk doni që vendndodhja juaj e përafërt të publikohet.

## Lidhja lart kundrejt lidhjes poshtë

| Drejtimi | Përshkrimi |
|-----------|-------------|
| **Lidhja lart** | Mesazhet nga rrjeti → broker MQTT |
| **Lidhja poshtë** | Mesazhet nga broker MQTT → rrjeti |

Lidhja lart dhe poshtë janë cilësime për çdo kanal, jo cilësime të modulit MQTT. Hapni **Cilësimet → Kanalet**, prekni kanalin dhe përdorni **MQTT Uplink Enabled** dhe **MQTT Downlink Enabled**. Çdo kanal që doni ta lidhni jashtë duhet të ketë lidhjen lart të ndezur, dhe çdo kanal ku doni të fusni trafikun MQTT duhet të ketë lidhjen poshtë të ndezur.

## Formatet e mesazheve

Portat publikojnë paketat si protobuf binare të rrjetit te tema `/2/e/`, që është ajo që përdor lidhja mes nyjave të rrjetit.

Firmware 2.7 dhe më i vjetër mund të publikojë gjithashtu JSON të lexueshëm nga njeriu te tema `/2/json/`, për përdorues jashtë rrjetit, si panelet dhe automatizimi i shtëpisë, kur `json_enabled` është i ndezur. Firmware 2.8 e hoqi mbështetjen për JSON dhe e injoron fushën. Aplikacioni e shfaq **Dalja JSON e aktivizuar** vetëm për një nyjë me firmware më të vjetër, ose kur cilësimi është ende i ndezur; dhe ndërsa është i ndezur, përfaqësuesi MQTT i aplikacionit abonohet gjithashtu te tema `/2/json/` dhe i dekodon ato të dhëna.

## Enkriptimi dhe privatësia

Të kuptuarit e modelit të enkriptimit me shtresa:

1. **Enkriptimi i kanalit** ndodh në rrjet *para* MQTT. Nëse kanali juaj ka një PSK, ngarkesa MQTT është tashmë e enkriptuar — brokeri dhe çdo abonues shohin vetëm tekstin e shifruar.
2. **Enkriptimi i aktivizuar** (cilësimi i modulit) përcakton cilën kopje të paketës e publikon porta — nuk është një shtresë shtesë. Lëreni të ndezur dhe brokeri e merr paketën ende të enkriptuar me çelësin e kanalit tuaj. Fikeni dhe porta publikon paketën e dekriptuar, kështu që kushdo që është i abonuar te tema i lexon mesazhet tuaja në tekst të qartë. Fikeni vetëm kur e zotëroni brokerin dhe doni ngarkesa të thjeshta për një panel.
3. **TLS** e enkripton vetë lidhjen TCP me brokerin, duke parandaluar përgjimin në nivel rrjeti.

> 🔒 **Siguria:** Kanali publik i parazgjedhur ka një çelës të njohur. Mesazhet në kanalin e parazgjedhur të dërguara përmes MQTT janë në praktikë **të pa enkriptuara** — kushdo mund t'i dekodojë. Përdorni gjithmonë një PSK të personalizuar për komunikime private.

## Praktikat më të mira

- Përdorni enkriptimin në nivel kanali (PSK) te kanalet që lidhen me MQTT
- Mos e aktivizoni MQTT në një nyjë pa qasje të vetë në internet, përveç nëse **Përfaqësuesi MQTT i klientit** është i ndezur (nyja i vendos në radhë mesazhet që nuk mund t'i dërgojë dhe humbet memorie)
- Përdorni një broker privat për instalime delikate
- Kini kujdes me kohën në ajër kur lidhni poshtë mesazhe nga tema MQTT të zëna — çdo mesazh i lidhur poshtë harxhon kohë radioje në rrjetin tuaj lokal
- Mendoni të aktivizoni vetëm lidhjen lart nëse doni vetëm të monitoroni rrjetin tuaj nga larg, pa i futur mesazhet prapa

## Zgjidhja e problemeve

### MQTT nuk lidhet

- **Kontrolloni Wi-Fi** — nyja-portë duhet të ketë lidhje aktive interneti (Wi-Fi ose Ethernet). MQTT nuk punon përmes vetë lidhjes radio LoRa.
- **Verifikoni kredencialet** — me kredenciale të gabuara, shumica e brokerëve dështojnë pa asnjë njoftim — kontrolloni për hapësira në fund.
- **Firewall** — porta 1883 (MQTT) ose 8883 (MQTT mbi TLS) duhet të jetë e arritshme. Disa rrjete lejojnë vetëm trafik web (portat 80 dhe 443).
- **Zgjidhja e emrit të serverit (DNS)** — nëse përdorni emrin e serverit të një brokeri të personalizuar, verifikoni që nyja mund ta zgjidhë atë. Provoni drejtpërdrejt adresën IP të brokerit.

### Mesazhet nuk kalojnë

- **Kontrolloni cilësimet e lidhjes lart/poshtë** — nëse është i aktivizuar vetëm lidhja lart, mesazhet shkojnë nga rrjeti në MQTT, por jo prapa. Aktivizoni lidhjen poshtë te porta marrëse.
- **Mospërputhje kanali** — të dyja portat duhet të ndajnë të njëjtin kanal me të njëjtin PSK. Mospërputhja do të thotë që mesazhet janë enkriptuar me çelësa të ndryshëm dhe duken si rrugë e pakuptimtë.
- **Mospërputhje e temës** — të dyja portat duhet të përdorin saktësisht të njëjtën temë rrënjë. Te brokeri publik, vendosja e një rajoni e shkruan përsëri një temë rrënjë të parazgjedhur si `msh/<REGION>` (për shembull `msh/US`), kështu që portat në rajone të ndryshme nuk takohen derisa t'u jepni të dyjave të njëjtën temë rrënjë të qartë. Firmware 2.8.0 dhe më i vjetër e shkruajnë gjithashtu përsëri një temë rrënjë që fillon me `msh` te një broker privat.
- **Injoro MQTT është i ndezur** — në një rajon me kufi të ciklit të punës, nyja e ndez **Injoro MQTT** (konfigurimi LoRa, **Të avancuara**) kur vendosni rajonin, dhe pastaj i hedh çdo paketë që ka arritur përmes MQTT. Fikeni te nyjat marrëse, jo vetëm te porta.
- **OK për MQTT është i fikur** — te një broker publik, një portë e ngarkon lart paketat e nyjave të tjera vetëm kur nyja dërguese ka **OK për MQTT** (konfigurimi LoRa, **Të avancuara**) të ndezur. Trafiku juaj kalon në të dy rastet; ai i fqinjëve nuk kalon derisa të pranojnë vetë.

## Tema të lidhura

- [Cilësimet — Modulet dhe administrimi](settings-module-admin) — referenca e konfigurimit të modulit MQTT
- [Mesazhet dhe kanalet](messages-and-channels) — enkriptimi i kanalit dhe konfigurimi i PSK-së
- [Udhëzuesi i integrimit MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — dokumentacion i detajuar MQTT në meshtastic.org
