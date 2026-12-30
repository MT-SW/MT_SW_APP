---
title: Metrikat e nyjës
parent: Udhëzuesi i përdoruesit
nav_order: 5
last_updated: 2026-12-26
description: Panele telemetrie për çdo nyjë mesh — shëndeti i pajisjes, sensorët e mjedisit, cilësia e ajrit, cilësia e sinjalit, energjia, traceroute dhe historiku i pozicionit.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metrikat e nyjës

Ekrani i detajeve të nyjës ofron telemetri dhe metrika të plota për çdo nyjë të rrjetit tuaj mesh.

## Shikimi i metrikave

1. Shkoni te **Nyjat**.
2. Prekni nyjën që doni ta inspektoni.
3. Lëvizni te seksioni **Telemetria** dhe gjeni kategorinë që dëshironi — **Cilësia e sinjalit**, **Metrikat e pajisjes**, **Metrikat e mjedisit**, **Metrikat e cilësisë së ajrit**, **Metrikat e energjisë**, **Pozicioni**, dhe të tjerat.
4. Prekni butonin e rifreskimit në një rresht për t'i kërkuar nyjës një lexim të ri. Butoni i grafikut pranë tij hap historikun e asaj kategorie, dhe shfaqet pasi nyja të ketë raportuar atë lloj telemetrie.

![Detajet e nyjës — pajisja lokale](../../assets/screenshots/nodes_detail_local.png)

Rreshti **Pozicioni** zgjerohet për të shfaqur të dhënat e vendndodhjes për nyjat që ndajnë GPS:

![Përmbajtja e pozicionit në rresht](../../assets/screenshots/nodes_position.png)

> ℹ️ **Shënim:** Metrikat janë të disponueshme vetëm kur janë raportuar nga nyja e largët. Metrikat përditësohen në intervalet e caktuara te cilësimet e telemetrisë të çdo nyjeje.

## Metrikat e pajisjes

Informacion bazë operacional i raportuar nga çdo nyjë:

| Metrika | Përshkrimi |
|--------|-------------|
| Niveli i baterisë | Përqindja aktuale e baterisë |
| Tensioni | Leximi i tensionit të baterisë |
| ChUtil | Përqindja e kohës lokale në ajër që përdoret |
| AirUtil | Përqindja e orës së fundit që kjo nyjë e kaloi duke transmetuar |
| Koha e punës | Koha që nga rinisja e fundit |

Metrikat e pajisjes nuk kanë kartela te ekrani i detajeve të nyjës. Përdorni butonin e grafikut në rreshtin e tyre për të hapur ekranin e Metrikave të pajisjes, ku niveli i baterisë, tensioni, ChUtil dhe AirUtil vizatohen në kohë dhe çdo lexim — përfshirë kohën e punës — listohet me vulën e tij kohore poshtë. Zgjidhni një periudhë kohore në krye të ekranit, dhe përdorni ikonën e ruajtjes në shiritin e sipërm për të eksportuar historikun e dukshëm si CSV.

Grafikët, listat dhe eksportet e telemetrisë mbulojnë 10,000 leximet më të reja që regjistri i paketave mban për një nyjë. Përtej kësaj, **All** e thotë këtë nën periudhat kohore.

> 💡 **Tip:** Aty ku një kategori shfaq karta — Environment, Air Quality dhe Power — prekni dhe mbani një kartë për të kopjuar vlerën e saj në clipboard. Në një ekran grafiku, shtrëngoni me dy gishta për të zmadhuar boshtin kohor. Një ndërprerje në një vijë do të thotë që nyja heshti më gjatë se zakonisht, dhe një pikë është një lexim me ndërprerje nga të dyja anët.

## Metrikat e mjedisit

Të dhëna nga sensorët mjedisorë (kërkon harduer të përshtatshëm):

| Metrika | Shembuj sensorësh |
|--------|-----------------|
| Temperatura | BME280, BME680, SHT31 |
| Lagështia | BME280, BME680, SHT31 |
| Presioni atmosferik | BME280, BMP280 |
| Rezistenca e gazit | BME680 |
| IAQ (Cilësia e ajrit) | BME680 |

Metrikat e mjedisit paraqiten në grafik me kalimin e kohës, një grafik për njësi, të vendosura njëra mbi tjetrën: temperatura, lagështia, presioni dhe çdo lexim tjetër që nyja raporton marrin grafikun e tyre, me njësinë në boshtin Y. Lagështia dhe lagështia e tokës shkojnë nga 0 deri në 100%. Një njësi pa të dhëna nuk ka grafik. Rezistenca e gazit është në kΩ dhe fillon e fikur, ndërsa nyja raporton IAQ, i cili llogaritet prej saj. Prekni çipin e saj për ta shfaqur.

Indeksi **IAQ (Cilësia e ajrit në ambiente)** i BME680 është një vlerë e vetme 0–500+, e nxjerrë nga rezistenca e gazit, e shfaqur mbi një shkallë me shtatë brez. Çdo brez ka një ngjyrë dhe një etiketë:

| IAQ | Etiketa |
|-----|-------|
| 0–50 | Shkëlqyer |
| 51–100 | Mirë |
| 101–150 | Pak i ndotur |
| 151–200 | Mesatarisht i ndotur |
| 201–250 | Shumë i ndotur |
| 251–350 | Rëndë i ndotur |
| 351 e lart | Jashtëzakonisht i ndotur |

Grafiku i IAQ i hijezon këto brez prapa vijës.

Te ekrani i detajeve të nyjës, pllakëza **IAQ** udhëheq leximet e mjedisit. Ajo shfaq vlerën me etiketën e brezit, si **120 (Pak i ndotur)**, në ngjyrën e brezit, me një shirit gradient që tregon ku bie vlera në shkallë. Prekeni për të hapur legjendën.

![Legjenda e IAQ që liston shtatë brezat me ngjyrat e tyre](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Këshillë:** Metrikat e mjedisit kërkojnë një sensor të lidhur me nyjën e largët. Jo çdo nyjë raporton të dhëna mjedisore. Shih [Telemetria dhe sensorët](telemetry-and-sensors) për listën e plotë të sensorëve të mbështetur.

## Metrikat e cilësisë së ajrit

Cilësia e ajrit është një pamje e veçantë metrikash për nyjat e pajisura me një sensor të lëndës grimcore, të indeksit të gazit ose CO₂. Është **e ndarë nga leximi IAQ i BME680** që listohet te Metrikat e mjedisit — IAQ është një indeks i vetëm i nxjerrë nga rezistenca e gazit, ndërsa pamja e Cilësisë së ajrit vizaton matjet e grimcave, VOC, NOx dhe CO₂.

Indekset vijnë të parat, pastaj CO₂, pastaj leximet e papërpunuara të grimcave: AQI, Indeksi VOC, Indeksi NOx, CO₂, PM2.5, PM1.0, PM10.

| Metrika | Njësia | Përshkrimi |
|--------|------|-------------|
| AQI | Indeksi EPA | AQI EPA **NowCast**, i llogaritur nga historiku i fundit PM2.5 i nyjës, me një etiketë ashpërsie me ngjyra dhe një shirit gradient. Leximet mesatarizohen për çdo orë të orës, siç bën EPA, dhe AQI shfaqet kur 2 nga 3 orët e fundit kanë një lexim. |
| Indeksi VOC | 1–500 | Indeksi VOC i Sensirion (SGP40, SGP41, SEN5x): **Normal** deri në 100, **Mesatar** deri në 250, **I lartë** deri në 400, **Shumë i lartë** mbi këtë, me një shirit gradient |
| Indeksi NOx | 1–500 | Indeksi NOx i Sensirion (SGP41, SEN5x): **Normal** deri në 20, **Mesatar** deri në 150, **I lartë** deri në 300, **Shumë i lartë** mbi këtë, me një shirit gradient |
| CO₂ | ppm | Përqendrimi i dioksidit të karbonit |
| PM2.5 | µg/m³ | Lëndë grimcore deri në 2.5 mikrometra |
| PM1.0 | µg/m³ | Lëndë grimcore deri në 1.0 mikrometër |
| PM10 | µg/m³ | Lëndë grimcore deri në 10 mikrometra |
| Temperatura e CO₂ | °C / °F | Temperatura e raportuar nga vetë sensori i CO₂ (p.sh. SCD4x) |
| Lagështia e CO₂ | % | Lagështia relative e raportuar nga sensori i CO₂ |

Leximet e CO₂ kanë ngjyra sipas shkallës së rrezikut, që të lexoni cilësinë e ajrit me një vështrim. Modaliteti i errët përdor nuanca më të hapura të të njëjtave ngjyra:

| Brezi | Diapazoni i CO₂ (ppm) | Ngjyra |
|------|-----------------|-------|
| Mirë | < 1000 | Jeshile |
| I mbyllur | < 2000 | Qelibari |
| I dobët | < 5000 | Portokalli |
| I pasigurt | < 30000 | E kuqe |
| Evakuo | ≥ 30000 | E kuqe e errët |

![Leximet e cilësisë së ajrit me ashpërsinë e CO₂ të shënuar me ngjyra](../../assets/screenshots/node-metrics_air_quality.png)

Rreshti **Metrikat e cilësisë së ajrit** listohet gjithmonë te ekrani i detajeve të nyjës; butoni i grafikut të tij shfaqet pasi nyja të ketë raportuar telemetri të cilësisë së ajrit. Nga pamja e Cilësisë së ajrit mund të:

- Zgjidhni një **periudhë kohore** për grafikët. Leximet e grimcave ndajnë një bosht të vetëm të shkallëzuar që leximet zero të mbeten të dukshme, dhe CO₂ ka boshtin e vet në të djathtë që të mos i shtypë ato.
- Filtroni me **metric chips** — shfaqen vetëm metrikat që kanë të dhëna. Kur regjistri ka një AQI, grafiku fillon me indekset dhe CO₂, ndërsa leximet e grimcave mbeten jashtë grafikut dhe jashtë hyrjeve të regjistrit që kanë AQI. Kur AQI, VOC, NOx ose CO₂ jepen vetëm në grafik, brezat e shkallës së tyre hijezojnë sfondin. Një çip që ndezni ose fikni mbetet kështu kur hapni përsëri pamjen; çipet e legjendës së grafikut Environment funksionojnë në të njëjtën mënyrë.
- Prekni pllakëzën **AQI**, **Indeksi VOC** ose **Indeksi NOx** në ekranin e detajeve të nyjës për të hapur legjendën e saj.
- **Rifreskoni / kërkoni** telemetrinë më të fundit të cilësisë së ajrit.
- **Eksportoni në CSV** për analizë në një fletëllogaritëse.

Shih [Telemetria dhe sensorët](telemetry-and-sensors) për harduerin e mbështetur të cilësisë së ajrit.

## Cilësia e sinjalit

Informacion mbi cilësinë e sinjalit radio:

| Metrika | Përshkrimi |
|--------|-------------|
| SNR | Raporti sinjal-zhurmë (më i lartë është më mirë) |
| RSSI | Indikatori i fuqisë së sinjalit të marrë (sa më afër 0, aq më mirë) |
| Niveli i zhurmës | Zhurma RF e sfondit lokal në dBm (sa më negative, aq më e qetë) |

### Referenca e cilësisë së sinjalit

Cilësia e sinjalit vlerësohet nga **SNR në raport me pragun e demodulimit të preset-it aktiv të modemit LoRa**, jo nga pragje fikse — një SNR i caktuar do të thotë gjëra të ndryshme në preset-e të ndryshme (për shembull, −16 dB vlerësohet Mirë në Long Fast, por Asnjë në Short Fast). Kur RSSI dhe një lexim i nivelit të zhurmës janë të dy të disponueshëm, aplikacioni vlerëson gjithashtu diferencën e tyre në raport me kufirin e preset-it dhe përdor vlerësimin më të dobët. Përndryshe, RSSI është vetëm për shfaqje. Në tabelë, *kufiri* është kufiri SNR i preset-it.

| Cilësia | Kriteri |
|---------|----------|
| Mirë | SNR mbi kufirin e preset-it |
| Mesatare | më pak se 5.5 dB nën kufirin |
| E dobët | 5.5 dB deri në 7.5 dB nën kufirin |
| Asnjë | më shumë se 7.5 dB nën kufirin |

Shih [Si funksionon matësi i sinjalit](signal-meter) për shpjegimin e plotë.

Statistikat lokale nga nyja juaj e lidhur shfaqen gjithashtu te Signal Quality, kur janë të disponueshme. Këto regjistra përfshijnë noise floor, numëruesit e trafikut, numëruesit e relesë, numrin e nyjeve në linjë dhe kohën e punës. Grafiku i noise floor përdor një vijë referimi me pika në −85 dBm për të dalluar një mjedis RF të ngarkuar. Aty ku paraqitet SNR, vijat e etiketuara shënojnë ku fillojnë vlerësimet Good, Fair dhe Bad për presetin tuaj LoRa.

- **Kërko** — kërko nga nyja e lidhur një raport të ri telemetrie të Statistikave lokale
- **Pastro** — hiq regjistrat e Statistikave lokale për atë nyjë
- **Ruaj** — eksporto historikun e dukshëm të Statistikave lokale si CSV

## Metrikat e energjisë

Telemetria e menaxhimit të energjisë (kërkon sensor INA ose harduer të përputhshëm):

| Metrika | Përshkrimi |
|--------|-------------|
| Tensioni | Leximi i tensionit për çdo kanal |
| Rryma | Konsumi për çdo kanal, në miliamper |

Ekrani i detajeve të nyjës shfaq një kartelë për çdo kanal që raportoi të dhëna, deri në tetë, nën emrin që i keni dhënë kanalit ose **Kanali** *N*. Një kanal që raportoi vetëm tensionin ose vetëm rrymën shfaq vetëm atë lexim. Butoni i grafikut te rreshti **Metrikat e energjisë** hap ekranin e grafikut. Ai liston një çip për çdo kanal që raportoi të dhëna, deri në tetë, dhe vizaton atë që zgjidhni. Përdorni fushën e etiketës nën çipa për t'i dhënë një kanali emrin tuaj, si Dielli ose Bateria. Aplikacioni nuk nxjerr një shifër vatësh nga tensioni dhe rryma.

## Traceroute

Traceroute tregon rrugën që ndjek një mesazh përmes rrjetit mesh:

1. Nga seksioni **Telemetria** i ekranit të detajeve të nyjës, prekni butonin e rifreskimit te rreshti **Traceroute**. Nuk mund të bëni traceroute për nyjën tuaj. Aplikacioni dërgon të shumtën një traceroute çdo 10 sekonda, për çdo nyjë, dhe **Gjurmo rrugën** te menuja e mbajtjes së shtypur e listës së nyjave e ndan të njëjtën pritje.
2. Aplikacioni dërgon një kërkesë traceroute te nyja e synuar. Kërkesa shkruan **Duke pritur përgjigjen** në historik derisa të stabilizohet.
3. Rezultatet tregojnë çdo hop me SNR-in e tij.

Unaza te butoni i traceroute tregon sekondat që mbeten deri në lejimin e kërkesës së radhës, dhe **Gjurmo rrugën** te lista e nyjave shkruan **Gjurmo rrugën pas** *N* **s** gjatë së njëjtës pritje.

### Leximi i rezultateve të Traceroute

Një traceroute është një udhëtim i plotë, kështu që çdo rezultat i ruajtur mban një numër hop-esh për secilin drejtim, **Hop-et përpara** dhe **Hop-et e kthimit**, plus kohën e **Udhëtimit të plotë** në sekonda. Një rezultat i shënuar **Direkt** arriti te synimi pa përcjellës në mes. Prekni një rezultat për të lexuar rrugën e gjurmuar drejt destinacionit dhe rrugën e gjurmuar që kthehet te ju, me SNR-in e çdo hop-i. Ai pamje ofron **Shiko në hartë**, që vizaton të njëjtën rrugë me rrugën drejt destinacionit të plotë dhe rrugën e kthimit te ju me vija të ndërprera, me kusht që nyjat e fillimit dhe të destinacionit të kenë ndarë një pozicion.

Një përcjellës që nuk e regjistroi veten në rrugë shfaqet si **Hop i panjohur**, dhe një përcjellës për të cilin nyja juaj nuk ka asnjë regjistrim shfaqet si ID-ja e tij e nyjës, si `!a1b2c3d4`. Një hop, nyja e të cilit u dëgjua për herë të fundit përmes MQTT, shënohet me `(MQTT)`.

Historiku mban edhe traceroute që këtë aplikacion nuk e kërkoi:

- **Vërejtur** shënon një përgjigje nga kjo nyjë ndaj një kërkese të bërë diku tjetër, si ajo e nisur nga ekrani i vetë nyjës suaj. Ka numër hop-esh, por pa kohë udhëtimi të plotë, dhe pikat e saj në grafik janë unaza të zbrazëta.
- **Gjurmuar nga** *nyja* shënon një traceroute që ajo nyjë e kreu drejt asaj tuajës. Shfaq rrugën hyrëse me SNR-in e çdo hop-i, por jo rrugën e kthimit, jo kohën e udhëtimit të plotë, dhe jo hartën, dhe qëndron jashtë grafikut.

Një rezultat i shënuar **Pa përgjigje** do të thotë që synimi nuk u përgjigj brenda dy minutash, ose që rrjeti raportoi se kërkesa nuk mund të dorëzohej. Synimi mund të jetë jashtë rrezes, në gjumë, ose i konfiguruar të mos përgjigjet. Prisni që pritja 10-sekondëshe të përfundojë dhe provoni përsëri; nëse vazhdon të dështojë, dërgoni së pari një mesazh të drejtpërdrejtë për të konfirmuar nëse nyja është e arritshme fare.

Një rezultat i shënuar **Kufizuar për shkak të kërkesave të shumta** do të thotë që nyja juaj e refuzoi kërkesën, sepse dërgon një traceroute çdo 10 sekonda. Prisni pritjen dhe provoni përsëri.

## Regjistri i pozicionit

Butoni i grafikut te rreshti **Pozicioni** hap historikun e pozicionit të nyjës: gjurmën e saj në hartë, dhe një listë të çdo raporti pozicioni me gjerësinë, gjatësinë, satelitët në shikim, lartësinë, shpejtësinë, drejtimin dhe vulën kohore. Nga shiriti i sipërm mund të:

- **Eksportoni GPX** për të ruajtur gjurmën si skedar GPX. Raportet pa fiksim GPS lihen jashtë.
- Ruani listën si CSV.
- **Pastroni** gjurmën e regjistruar, pas konfirmimit. Kjo nuk mund të zhbëhet.
- Kërkoni nga një nyjë e largët një pozicion të ri.

## Informacioni i fqinjëve

Tregon cilat nyje mund t'i dëgjojë drejtpërdrejt një nyjë e caktuar, gjë që është e dobishme për të kuptuar topologjinë e rrjetit mesh. Rreshti **Informacioni i fqinjëve** shfaqet pasi lista e fqinjëve të asaj nyjeje ka arritur te aplikacioni, ose ndërsa moduli është i ndezur për nyjën tuaj të lidhur. Regjistri i tij vizaton numrin e fqinjëve dhe SNR-in mesatar të çdo raporti, dhe liston çdo raport dhe çdo kërkesë që nuk mori përgjigje. Shih [Zbulimin lokal të rrjetit mesh](discovery#informacioni-i-fqinjëve) për ndezjen e modulit.

## Metrikat e hostit

Nyjet që e nxisin MT_SW në një host Linux, si Raspberry Pi, raportojnë gjendjen e vetë hostit — memorien e lirë, hapësirën e lirë në disk, mesataret e ngarkesës për një, pesë dhe pesëmbëdhjetë minuta, dhe sa kohë është ndezur hosti. Shiriti i ngarkesës është plot kur ngarkesa është 1.00. Rreshti **Host Metrics** shfaqet gjithmonë; butoni i grafikut të tij shfaqet pasi nyja t'i ketë raportuar.

## Metrikat PAX

Një nyjë që ekzekuton modulin e numëruesit PAX raporton sa pajisje Wi-Fi dhe Bluetooth pa afër, si vlerësim i madhësisë së turmës, dhe vizaton të dy numërimet bashkë me totalin e tyre. Rreshti **Metrikat PAX** listohet gjithmonë; butoni i grafikut të tij shfaqet pasi një nyjë t'i ketë raportuar. Numërimet janë të pajisjeve, jo të njerëzve.

## Tema të lidhura

- [Nyjat](nodes) — lista e nyjave, filtrimi dhe renditja
- [Telemetria dhe sensorët](telemetry-and-sensors) — sensorët e mbështetur dhe konfigurimi
- [Matësi i sinjalit](signal-meter) — si llogaritet cilësia e sinjalit nga SNR dhe RSSI
- [Zbulimi lokal i rrjetit mesh](discovery) — detajet e traceroute dhe informacioni i fqinjëve
- [Njësitë dhe gjuha](units-and-locale) — formatet e shfaqjes së temperaturës, distancës dhe shpejtësisë
