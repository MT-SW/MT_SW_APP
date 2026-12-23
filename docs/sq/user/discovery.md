---
title: Zbulimi lokal i rrjetit mesh
parent: Udhëzuesi i përdoruesit
nav_order: 12
last_updated: 2026-11-20
description: Eksploroni rrjetin tuaj mesh — skanuesi i Zbulimit lokal të rrjetit, rrugët e traceroute, hartat e fqinjëve dhe mjetet e zbulimit të nyjave.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Zbulimi lokal i rrjetit mesh

Mjetet e zbulimit ju ndihmojnë të kuptoni **si** është i lidhur rrjeti juaj mesh — cilat nyje mund të dëgjojnë njëra-tjetrën, çfarë rrugësh ndjekin mesazhet, dhe ku ekzistojnë ngushtësi ose lidhje të dobëta.

Aplikacioni ofron dy qasje plotësuese:

- **Zbulimi lokal i rrjetit mesh (Skaneri)** — një modalitet automatik që e kalon nyjën tuaj të lidhur nëpër preset-e të ndryshme LoRa, dëgjon në secilin dhe renditë cilin preset performon më mirë në vendin tuaj.
- **Eksplorimi manual** — traceroute, Informacioni i fqinjëve dhe lista e nyjave, që mund t'i përdorni në çdo kohë për të hetuar rrugë dhe topologji të caktuara.

## Zbulimi lokal i rrjetit mesh (Skaneri)

Zbulimi lokal i rrjetit mesh është një modalitet i veçantë skanimi që ju ndihmon të gjeni preset-in më të mirë të modemit LoRa për vendin tuaj dhe të shihni cilat nyje janë aktive në secilin preset. E kalon nyjën tuaj të lidhur nëpër një ose më shumë preset-e që zgjidhni, qëndron në secilin — dëgjon për një kohë të caktuar — për të mbledhur paketa, pastaj analizon dhe renditë rezultatet.

Lidheni nyjën tuaj, pastaj hapni **Cilësimet → Të avancuara → Zbulimi lokal i rrjetit mesh**. Në Android kartela **Të avancuara** shfaqet vetëm për një nyjë të lidhur lokalisht, kurrë përmes administrimit nga larg, dhe mbetet e zbehur derisa aplikacioni të ketë mbaruar leximin e konfigurimit të nyjës. Në një pajisje të menaxhuar, hyrjet e saj janë të çaktivizuara, përveç **Panelit të korrigjimit**, që lexon regjistrat lokalë të aplikacionit dhe mbetet i disponueshëm. Në kompjuter, Zbulimi lokal i rrjetit mesh ka hyrjen e vet te ekrani i Cilësimeve, pa atë kufizim.

Zbulimi ndryshon cilësimet LoRa të nyjës suaj ndërsa skanon, pastaj rikthen konfigurimin tuaj origjinal kur mbaron.

Çdo preset skanohet në rrjetin publik: vendi parazgjedhur i frekuencës për atë preset, i dekoduar me kanalin publik parazgjedhur. Nëse nyja juaj përdor një vend frekuence të personalizuar, skanimi përdor vendin parazgjedhur dhe e kthen vendin tuaj kur mbaron. Nëse kanali juaj kryesor ka një emër ose çelës të personalizuar, skanimi e kalon në kanalin publik parazgjedhur përpara ndryshimit të parë të preset-it dhe e rikthen kanalin tuaj kur skanimi përfundon — qoftë se mbaron, qoftë se e ndaloni, qoftë se dështon. Ndryshimet e kanalit nuk e rinisin nyjën, kështu që ndodh menjëherë në fillim dhe në fund të skanimit.

### Konfigurimi i një skanimi

Para se të nisni, konfiguroni këto kontrolle:

| Kontrolli | Përshkrimi |
|---------|-------------|
| **Preset-et LoRa** | Zgjidhni një ose më shumë preset-e për t'i skanuar. Zbulimi qëndron në secilin preset të zgjedhur radhazi. |
| **Koha e dëgjimit** | Koha për të dëgjuar në çdo preset. Zgjidhni nga 1, 5, 15, 30, 45, 60, 90, 120, ose 180 minuta. Kohët më të gjata mbledhin më shumë paketa dhe japin një pamje më të qartë, por zgjasin më shumë. |
| **Mbaje ekranin zgjuar** | E mban ekranin të ndezur për skanimin. Vetë skanimi mban një bllokim zgjimi të CPU-së gjatë gjithë ekzekutimit dhe shfaq njoftimin **Skanimi i preset-eve LoRa…**, kështu që vazhdon të mbledhë të dhëna me ekranin të fikur ose aplikacionin në sfond. |

Butoni **Nis skanimin** mbetet joaktiv — me një shpjegim të arsyes — derisa skanimi të mund të punojë. Arsyet e zakonshme pse është joaktiv:

- Nyja **nuk është e lidhur**.
- **Nuk janë zgjedhur preset-e** për t'i skanuar.
- Preset-i i zgjedhur përdor **2.4 GHz**, që harduri juaj nuk e mbështet.

### Progresi i drejtpërdrejtë

Ndërsa skanimi punon, Zbulimi shfaq fazën e tanishme:

| Faza | Çfarë po ndodh |
|-------|------------------|
| **Përgatitja e skanimit** | Ruhen konfigurimi juaj i tanishëm LoRa dhe kanali kryesor, dhe përgatitet skanimi. |
| **Kalimi te \<preset\>** | Nyja kalon te preset-i i radhës për ta testuar. |
| **Rilidhja në \<preset\>** | Rikrijohet lidhja pas ndryshimit të preset-it. |
| **Qëndrimi në \<preset\>** | Dëgjon në preset-in e tanishëm për të mbledhur paketa, me një numërim mbrapsht deri te hapi i radhës. |
| **Analiza e rezultateve** | Përpunohen paketat e mbledhura dhe renditen preset-et. |
| **Rikthimi i preset-it bazë** | Konfigurimi juaj origjinal LoRa rikthehet. |
| **Anulimi i skanimit** | Shtypët **Ndal skanimin**; rezultatet e pjesshme ruhen përpara se të rikthehet preset-i origjinal. |
| **Skanimi dështoi: \<arsyeja\>** | Skanimi nuk mund të vazhdojë — më shpesh sepse nyja nuk u kthye brenda një minute pas një ndryshimi të preset-it. Rezultatet e mbledhura deri atëherë ruhen, dhe preset-i origjinal rikthehet automatikisht. |

![Numërimi mbrapsht i dëgjimit që tregon kohën e mbetur në preset-in e tanishëm](../../assets/screenshots/discovery_dwell_progress.png)

Nëse një skanim ndërpritet — aplikacioni mbyllet, ose nyja zhduket — aplikacioni rikthen preset-in tuaj origjinal dhe kanalin kryesor herën tjetër që rilidhet me atë nyje, dhe ju njofton që e ka bërë këtë. Rilidheni të njëjtën nyje që kjo të ndodhë; deri atëherë nyja mbetet në preset-in dhe kanalin ku e la skanimi.

### Leximi i rezultateve

Kur skanimi përfundon, Zbulimi paraqet një kartelë rezultatesh për çdo preset që testoi, plus një përmbledhje të përgjithshme.

![Kartela e rezultatit për preset, me renditjen dhe metrikat e mbledhura](../../assets/screenshots/discovery_preset_result.png)

Metrikat përfshijnë:

| Metrika | Çfarë ju tregon |
|--------|-------------------|
| Shëndeti RF | Cilësia e përgjithshme e mjedisit radio në atë preset. |
| Shfrytëzimi i kanalit | Sa të zëna ishin valët gjatë dëgjimit. |
| Koha në ajër | Koha e transmetimit e vëzhguar. |
| Nyjat e drejtpërdrejta kundrejt atyre të përcjella | Sa nyje mesh u dëgjuan drejtpërdrejt kundrejt përmes një përcjellësi. |
| Paketat e dëmtuara / dublikate | Numërimi i paketave të korruptuara dhe të përsëritura, që tregojnë ngarkesë ose ndërhyrje. |

Veçori shtesë të disponueshme nga rezultatet:

- **Historiku i skanimit** — seanca të ruajtura që mund t'i rishikoni; shikoni ose fshini skanimet e kaluara.
- **Harta e zbulimit** — një hartë e nyjave të gjetura gjatë skanimit.
- **Eksporti i raportit** — eksportoni një raport si PDF në Android, ose si tekst në platforma të tjera.

Te versionet **Google Play**, Zbulimi mund të gjenerojë një përmbledhje me AI në pajisje (Gemini Nano) të rezultateve tuaja. Versionet FOSS përdorin gjithmonë përmbledhjen algoritmike, sepse ai variant nuk e përfshin varësinë me burim të mbyllur ML Kit, kështu që çdo version jep një interpretim të lexueshëm të skanimit.

## Beacon-i i rrjetit mesh

Beacon-i i rrjetit mesh lejon nyjat të ftojnë të tjerë të bashkohen me rrjetin e tyre. Një nyjë beacon transmeton periodikisht një ftesë — opsionalisht duke reklamuar një kanal, rajon dhe preset modemi — që nyjat afër mund ta dëgjojnë edhe para se të ndajnë një konfigurim.

Konfigurojeni te **Cilësimet → Konfigurimi i moduleve → Beacon-i i rrjetit mesh**. Hyrja shfaqet vetëm te nyjat me firmware 2.8.0 ose më të ri. Një rresht **Rajoni** vetëm për lexim, në krye të ekranit, tregon rajonin që reklamon beacon-i: ai rajon dhe preset-i janë gjithmonë ata që përdor vetë nyja, kështu që një beacon nuk mund të ftojë askënd në cilësime që nyja juaj nuk i përdor.

- **Dëgjo beacon-et** — merr ftesat e transmetuara nga nyjat e tjera.
- **Transmeto një beacon** — reklamon periodikisht këtë rrjet mesh për nyjat afër, me një **Mesazh** opsional deri në 60 bajt, një **Intervalin e transmetimit** të zgjedhur nga intervale fikse midis 1 orë dhe 72 orësh, dhe një **Kanal të ofruar** të zgjedhur nga kanalet e vetë nyjës. Kanali i ofruar është i detyrueshëm dhe parazgjidhet te kanali juaj kryesor. Përmes administrimit nga larg zgjedhësi ofron vetëm kanalin kryesor.
- **Objektivat e transmetimit** — ku transmeton vërtet beacon-i. Lista mban gjithmonë të paktën një rresht: i pari është vetë transmetimi i beacon-it, jo një shtesë. Secili rresht zgjedh një **Kanal** dhe një **Preset transmetimi**. **Shto objektiv** shton një rresht, dhe **Hiq objektivin** fshin një — heqja e rreshtit të fundit e zëvendëson me një parazgjedhje të re, në vend që ta lërë listën bosh.

Dy kushte pengojnë konfigurimin e beacon-it:

- **Nyja nuk ka rajon të vendosur.** Ekrani nuk shfaq asgjë tjetër përveç *Vendosni rajonin e nyjës tuaj përpara se të konfiguroni një beacon.* Vendoseni rajonin te **Cilësimet → LoRa** së pari.
- **Nyja përdor cilësime LoRa të personalizuara.** Një beacon reklamon një preset modemi që të tjerët ta bashkojnë, kështu që një nyjë me **Përdor preset-in** të fikur nuk ka preset standard për të ofruar. Në atë gjendje **Transmeto një beacon** mund të fiket, por jo të ndizet, dhe cilësimet e transmetimit janë vetëm për lexim. Dëgjimi i beacon-eve nuk preket.

Ftesat e marra shfaqen si kartela **Ftesat e rrjetit mesh** në ekranin e Zbulimit. Çdo kartelë shfaq mesazhin e dërguesit plus kanalin e ofruar, rajonin, preset-in dhe cilësinë e sinjalit, me këto veprime:

- **Bashkohu** — kalon te kanali dhe preset-i i ofruar (e ri-akordon nyjën dhe e rinis). Kur oferta përputhet me vendin tuaj aktual të frekuencës, një veprim **Shto kanalin** e shton pa rinisje.
- **Zbulo** — fut një skanim Zbulimi me preset-in e ofruar, që të mund ta hetoni atë rrjet mesh përpara se të bashkoheni (shfaqet vetëm kur beacon-i ofron një preset).
- **Hiq** — injoron ftesën.

Kanalet e reklamuara nga beacon-et shfaqen gjithashtu në konfigurimin e skanimit si **Kanalet e beacon-eve** — zgjidhni një për ta përfshirë si objektiv skanimi.

Një ftesë për një rrjet mesh ku nyja juaj është tashmë nuk shfaqet: as kartelë, as njoftim, as hyrje te **Kanalet e beacon-eve**. Një kanal konsiderohet si ai që keni tashmë vetëm kur emri dhe çelësi i tij përputhen me një kanal në nyjën tuaj — i njëjti emër me një çelës tjetër është një rrjet tjetër mesh, kështu që ftesa e tillë ju arrin.

## Eksplorimi manual

Mjetet e mëposhtme janë në dispozicion në çdo kohë nga ekranet e listës së nyjave dhe të detajeve të nyjës. Përdorini për të hetuar rrugë të caktuara dhe për të ndërtuar një pamje të topologjisë, përkrah ose në vend të një skanimi të plotë.

### Traceroute

Traceroute zbulon rrugën e saktë që ndjek një mesazh nga nyja juaj deri te çdo nyjë tjetër e rrjetit mesh, gjë që e bën mjetin e parë për t'u përdorur kur korrigjoni probleme lidhjeje.

#### Ekzekutimi i një Traceroute

1. Shkoni te **Nyjat** dhe prekni nyjën që doni ta gjurmoni.
2. Te ekrani i detajeve të nyjës, gjeni **Traceroute** te seksioni **Telemetria** dhe prekni butonin e tij të kërkesës. Sapo të mbërrijë një rezultat, një buton i dytë në të njëjtin rresht hap regjistrin e traceroute, ku çdo hop listohet me cilësinë e sinjalit të tij.

#### Leximi i rezultateve

Një rezultat traceroute duket kështu:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Çdo rresht `⇊` midis dy nyjave është një hop përcjelljeje, dhe SNR në atë rresht është cilësia e vetëm asaj segmenti. Aplikacioni e ngjyros sipas pragut të demodulimit të preset-it në përdorim, jo sipas një numri fiks: jeshile mbi prag, e verdhë brenda 5.5 dB nën të, portokalli brenda 7.5 dB, dhe e kuqe përtej kësaj. Pragu është −7.5 dB në Short Fast dhe përmirësohet me 2.5 dB për çdo hap të faktorit të shpërndarjes, kështu që është −17.5 dB në Long Fast — i njëjti SNR lexohet ndryshe në preset-e të ndryshme. Shih [Matësi i sinjalit](signal-meter). Një kërkesë që merr edhe një përgjigje shton një bllok të dytë nën **Route traced back to us:**.

| Çfarë të kërkoni | Çfarë do të thotë |
|------------------|---------------|
| Të gjitha hop-et tregojnë SNR të mirë (jeshil) | Rrugë e shëndetshme — mesazhet kalojnë me besueshmëri |
| Një hop tregon SNR të dobët (portokalli ose e kuqe) | Lidhje e dobët — ky segment përcjelljeje është i brishtë |
| Shumë hop-e (4+) | Rrugë e gjatë — konsideroni zhvendosjen e një nyjeje për ta shkurtuar |
| Rrugë tjetër në përpjekjen e dytë | Rrjeti po përshtatet — ekzistojnë rrugë të shumta, shenjë e redundancës |

Ekzekutoni traceroute disa herë gjatë disa minutash, duke pritur mbi 10-sekondëshin e ftohjes midis kërkesave. Nëse rruga ndryshon, rrjeti juaj mesh ka rrugë të zëvendësueshme, shenjë e një rrjeti të lidhur mirë. Një përcjellës që nuk e regjistroi veten në rrugë shfaqet si **Hop i panjohur**.

#### Zgjidhja e problemeve me Traceroute

- **Nuk ka përgjigje** — traceroute nuk mori asgjë. Nyja e synuar mund të jetë jashtë linje, jashtë rrezes ose në një kanal tjetër. Kontrolloni që të dy nyjat të ndajnë të paktën një kanal me të njëjtin çelës enkriptimi.
- **Kufizuar për shkak të kërkesave të shumta** — nyja juaj refuzoi kërkesën sepse dërgon një traceroute çdo 10 sekonda. Unaza te butoni i traceroute numëron mbrapsht deri te e radhës e lejuar.
- **Traceroute skadon** — rruga mund të jetë shumë e gjatë (tejkalon kufirin e hop-eve) ose një nyjë përcjellëse është e ngarkuar. Provoni të rrisni kufirin e hop-eve te **Cilësimet → LoRa**.
- **Nuk mund të shfaqet harta e traceroute sepse nyja e fillimit ose e destinacionit nuk ka informacion pozicioni** — rruga u gjurmua, por një skaj nuk ka ndarë kurrë një pozicion.
- **Rrugë asimetrike** — një traceroute nga A→B mund të ndjekë një rrugë tjetër nga B→A. Kjo është normale — përhapja e valëve radio nuk është gjithmonë simetrike.

### Informacioni i fqinjëve

Moduli i Informacionit të fqinjëve lejon çdo nyjë të transmetojë një listë të nyjave që mund t'i **dëgjojë drejtpërdrejt** (një hop). Kur disa nyje ndajnë listat e tyre të fqinjëve, mund të ndërtoni një hartë topologjie të gjithë rrjetit mesh.

#### Aktivizimi i Informacionit të fqinjëve

1. Shkoni te **Cilësimet → Konfigurimi i moduleve → Informacioni i fqinjëve**.
2. Aktivizoni modulin.
3. Vendosni **Intervalin e përditësimit**. Aplikacioni pranon çdo vlerë që shkruani; firmware-i zbaton minimumin e vet dhe rivendos një vlerë më të ulët se ai.
4. Ndizni **Transmeto përmes LoRa**. Pa të, lista juaj e fqinjëve shkon vetëm te MQTT dhe te ky aplikacion, kurrë nuk del në ajër.

Pasi të aktivizohet dhe të transmetojë përmes LoRa, nyja juaj transmeton periodikisht listën e fqinjëve të saj. Nyjat e tjera me Informacionin e fqinjëve të aktivizuar bëjnë të njëjtën gjë.

#### Shikimi i të dhënave të fqinjëve

- Hapni ekranin e detajeve të një nyjeje dhe gjeni **Informacioni i fqinjëve** te seksioni **Telemetria**. Rreshti shfaqet pasi aplikacioni të ketë marrë listën e fqinjëve të asaj nyjeje, ose ndërsa moduli i Informacionit të fqinjëve është i ndezur për nyjën tuaj të lidhur. Butoni i tij i kërkesës i kërkon nyjës një listë të re, dhe shfaqet vetëm ndërsa nyja juaj e lidhur e ka modulin të ndezur, sepse firmware-i e heq informacionin e fqinjëve te një nyjë që e ka të fikur. Butoni i regjistrit hap [regjistrin e Informacionit të fqinjëve](node-metrics#informacioni-i-fqinjëve) të nyjës.
- Çdo hyrje fqinji tregon nyjën që u dëgjua drejtpërdrejt dhe cilësinë e sinjalit të saj.
- Kombinoni të dhënat e fqinjëve nga disa nyje për të kuptuar topologjinë e plotë të rrjetit mesh.

> ℹ️ **Shënim:** Informacioni i fqinjëve rrit përdorimin e kohës në ajër, sepse çdo nyjë e aktivizuar transmeton periodikisht listën e fqinjëve të saj. Firmware-i nuk pranon një interval më të shkurtër se 14400 sekonda (4 orë) për këtë arsye; në rrjete të zëna, lëreni te parazgjedhja 21600 sekonda ose rriteni edhe më shumë.

### Lista e nyjave si mjet zbulimi

Filtrimi dhe renditja e listës së nyjave e bëjnë atë një mjet zbulimi në vetvete.

#### Gjetja e nyjave të reja

- Renditni sipas **Dëgjuar për herë të fundit** për të parë në krye nyjat më të fundit aktive.
- Aktivizoni **Përfshi të panjohurat** për të parë nyjat që janë shfaqur në rrjetin mesh por nuk kanë dërguar ende informacion përdoruesi — shpesh këto janë nyje të sapoaktivizuara.

#### Vlerësimi i lidhjes

- Renditni sipas **Hop-et larg** për të parë cilat nyje janë të arritshme drejtpërdrejt (0 hop-e) kundrejt atyre të përcjella.
- Renditni sipas **Distancës** për të gjetur nyje afër dhe për të verifikuar që janë të arritshme.
- Përdorni **Përjashto MQTT** për t'u përqendruar te nyjat e arritshme përmes LoRa (jo përmes urës së internetit).

#### Auditimi i infrastrukturës

- Çaktivizoni **Përjashto infrastrukturën** për të parë nyjat Router, Router Late dhe Client Base.
- Kontrolloni cilësinë e sinjalit dhe kohët e fundit të dëgjimit për të verifikuar që nyjat e infrastrukturës janë të shëndetshme.

Shih [Nyjat](nodes) për detaje të plota mbi opsionet e filtrimit dhe renditjes.

## Këshilla për eksplorimin e rrjetit mesh

- **Filloni me traceroute** — jep informacion të menjëhershëm dhe të përdorshëm për një rrugë të caktuar.
- **Aktivizoni Informacionin e fqinjëve te nyjat kryesore** — sidomos te routerët, për të ndërtuar një pamje të shtyllës kurrizore.
- **Shikoni hartën** — pozicionet e nyjave në [Hartë](map-and-waypoints) së bashku me të dhënat e sinjalit ju ndihmojnë të kuptoni pse disa lidhje janë të forta dhe të tjera të dobëta.
- **Krahasoni sinjalin me kalimin e kohës** — përdorni udhëzuesin e [Matësit të sinjalit](signal-meter) për të interpretuar saktë vlerat e SNR dhe RSSI.

## Tema të lidhura

- [Nyjat](nodes) — lista e nyjave që plotësohet nga këto skanime
- [Harta dhe pikat referuese](map-and-waypoints) — shihni nyjat e zbuluara sipas vendndodhjes
- [Matësi i sinjalit](signal-meter) — interpretoni SNR dhe RSSI që raporton një skanim
- [Cilësimet — Modulet dhe administrimi](settings-module-admin) — konfiguroni modulet e Beacon-it të rrjetit mesh dhe të Informacionit të fqinjëve
- [Mesazhet dhe kanalet](messages-and-channels) — bashkohuni me një rrjet mesh që gjetët dhe filloni të komunikoni
