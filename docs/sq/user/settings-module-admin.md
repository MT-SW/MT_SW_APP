---
title: Cilësimet — Modulet dhe administrimi
parent: Udhëzuesi i përdoruesit
nav_order: 8
last_updated: 2026-11-20
description: Konfiguroni modulet opsionale të veçorive (MQTT, telemetria, mesazhet e gatshme, TAK dhe të tjera) dhe kryeni administrimin e pajisjes.
aliases:
  - modules
  - module-config
  - administration
---

# Cilësimet — Modulet dhe administrimi

Konfiguroni modulet opsionale të veçorive dhe kryeni administrimin e pajisjes. Modulet e zgjerojnë MT_SW me aftësi të specializuara — secili mund të aktivizohet ose çaktivizohet në mënyrë të pavarur.

Aktivizoni vetëm modulet që përdorni. Çaktivizimi i moduleve të pa përdorura zvogëlon kohën në ajër, kursen baterinë dhe e thjeshton konfigurimin. Një modul që prisni mund të mungojë për tri arsye: roli i nyjës suaj nuk e aktivizon, firmware-i juaj është më i vjetër se versioni që e shtoi, ose versioni i firmware-it e përjashton për këtë harduer.

Cilësimet e moduleve përdorin një paraqitje me kartela, me ndërrues, lista zbritëse, fusha teksti dhe rrëshqitës:

![Një cilësim ndërrues në pozicionin e ndezur](../../assets/screenshots/settings_switch.png)

![Një cilësim me listë zbritëse, i hapur për të shfaqur listën e opsioneve](../../assets/screenshots/settings_dropdown.png)

![Një cilësim me fushë teksti me një vlerë të futur](../../assets/screenshots/settings_text_field.png)

![Një kartelë cilësimesh moduli me titullin dhe kontrollet e grupuara](../../assets/screenshots/settings_titled_card.png)

## Konfigurimi i moduleve

Çdo modul gjendet te **Cilësimet → Konfigurimi i moduleve**.

Ruajtja e një ekrani moduli e rinis nyjën: butoni shkruhet **Ruaj dhe rinis**, dhe nyja nuk arrihet për disa sekonda pas kësaj. Njoftimi i jashtëm dhe Beacon-i i rrjetit mesh janë përjashtimet: butoni i tyre shkruhet **Ruaj**. Njoftimi i jashtëm mund ta rinisë ende nyjën për disa ndryshime, ndërsa një ndryshim i Beacon-it të rrjetit mesh zbatohet pa rinisje.

### Moduli MQTT

Lidh mesazhet e rrjetit me një broker MQTT, për lidhje me internetin. Kështu e zgjeroni rrjetin tuaj përtej rrezes LoRa ose e integroni me sistemet e automatizimit të shtëpisë.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Adresa | Adresa e brokerit MQTT | `mqtt.meshtastic.org` |
| Enkriptimi i aktivizuar | Paketat e publikuara mbeten të enkriptuara me çelësin e kanalit | Të ndezur |
| Dalja JSON e aktivizuar | Publikon dhe konsumon mesazhe MQTT si JSON. Shfaqet vetëm për një nyjë me firmware më të vjetër se 2.8, i cili e hoqi mbështetjen për JSON, ose kur cilësimi është ende i ndezur | Të fikur |
| Raportimi në hartë | Publikon pozicionin në hartën publike — shih kartelën e raportimit në hartë që vijon | Të fikur |
| Përfaqësuesi MQTT i klientit | Lejon aplikacionin e lidhur të mbajë trafikun MQTT të nyjës, në vend që nyja të arrijë vetë brokerin | Të fikur |
| MQTT Enabled | Ndez urën MQTT | Të fikur |
| Përfaqësuesi MQTT në këtë aplikacion | Pjesa e **Përfaqësuesit MQTT të klientit** që punon në aplikacion: nëse ky aplikacion vepron si ai përcjellës. Tregon nëse përcjellësi po punon, dhe mund të ndizet vetëm ndërsa **MQTT Enabled** dhe **Përfaqësuesi MQTT i klientit** janë të dy të ndezur. Shih [MQTT](mqtt) | — |
| Fjalëkalimi | Fjalëkalimi i vërtetimit | I brokerit publik |
| Tema rrënjë | Shtegu bazë i temës MQTT | `msh` |
| TLS Enabled | Përdor lidhje të sigurt | Të fikur |
| Përdoruesi | Emri i përdoruesit për vërtetim | I brokerit publik |

Ndezja e **Raportimit në hartë** shfaq një kartelë pëlqimi me titullin *Pëlqim për ndarjen e të dhënave të pa enkriptuara të nyjës përmes MQTT*, me një ndërrues **Pranoj.** poshtë. Pjesa tjetër e kartelës nuk shfaqet në ekran derisa të pranoni:

| Cilësimi | Përshkrimi |
|---------|-------------|
| Pranoj. | Pëlqim i qartë për të transmetuar të dhënat e nyjës suaj, përfshirë një pozicion të përafërt, të pa enkriptuara. Raportimi në hartë nuk nisët pa të |
| Intervali i publikimit në hartë | Sa shpesh raportohet. Listë zbritëse me intervale fikse nga 1 orë deri në 72 orë — asnjë më i shkurtër nuk ofrohet |
| Rrëshqitësi i saktësisë | Rrëshqitësi nuk ka etiketë të vet. Cakton sa imët publikohet pozicioni juaj, nga 12 deri në 15; rreshti poshtë tregon *±* distancën që rezulton, në njësitë tuaja |

Shih [MQTT](mqtt) për një udhëzues të detajuar përdorimi, duke përfshirë enkriptimin, privatësinë dhe konfigurimin e brokerit.

### Moduli Serial

Aktivizon komunikimin përmes portës serike për integrime me pajisje të jashtme (modulet GPS, sensorët ose harduer i personalizuar). Kur është i aktivizuar, porta serike e nyjës mund të dërgojë dhe të marrë të dhëna protobuf ose tekst, duke lejuar mikrokontrollerë ose kompjuterë të jashtëm të ndërveprojnë me rrjetin mesh.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Baud | Shpejtësia e portës, nga **110 Baud** deri në **921600 Baud** | Parazgjedhja |
| Jehona | Ktheni në portën serike paketat që dërgoni | Të fikur |
| Mënyra | Cilin protokoll flet porta: **Parazgjedhja**, **E thjeshtë**, **Protobufs**, **Mesazh teksti**, **Pozicionet NMEA**, ose **CalTopo**, plus `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` dhe `LOGTEXT` me emrat e tyre në firmware | Parazgjedhja |
| Mbivendos portën serike të konsolës | Merr përsipër portën që zakonisht përdor konsola e korrigjimit | Të fikur |
| Pin-i GPIO i marrjes së të dhënave (rxd) / Pin-i GPIO i dërgimit të të dhënave (txd) | Pin-et GPIO për lidhjen serike | 0 |
| Serial Enabled | Ndez komunikimin serial | Të fikur |
| Koha e pritjes | Sa pret para se të trajtojë të dhënat e marra si paketë të plotë. 0 përdor 250 ms | 0 |

### Moduli i njoftimit të jashtëm

Kontrollon alarmet me zumer, LED ose dridhje në harduerin e nyjës. I dobishëm për pajisje që duhet t'i sinjalizojnë fizikisht kur mbërrin një mesazh — veçanërisht i dobishëm për instalime pa mbikëqyrje ose jashtë.

Ka dy nxitës të pavarur — një **mesazh** që vjen, dhe një karakter **zile** i marrë — dhe secili mund të drejtojë veçmas LED-in, zumerin dhe motorin e dridhjes, duke dhënë gjashtë ndërrues. Firmware-i e ndez modulin, dhe zgjedh daljet, në harduer që ka zumer, motor dridhjeje ose LED njoftimi; kudo tjetër gjithçka fillon e fikur.

| Cilësimi | Përshkrimi |
|---------|-------------|
| Aktiv | Nëse pin-i i LED-it është aktiv i lartë ose i ulët. Shfaqet pasi të vendoset **Pin-i GPIO i daljes** |
| Alarm kur merr zile / Alarm GPIO zumer kur merr zile / Alarm GPIO motor dridhjeje kur merr zile | Cilat dalje ndizen kur merret një karakter zile |
| Alarm kur merr mesazh / Alarm GPIO zumer kur merr mesazh / Alarm i motorit të dridhjes | Cilat dalje ndizen kur vjen një mesazh |
| External Notification Enabled | Ndërruesi kryesor i modulit |
| Kohëzgjatja e daljes GPIO | Sa zgjat një alarm i vetëm |
| Koha e pritjes së përsëritjes | Vazhdon ta përsërisë alarmin për këtë kohë, derisa të pranohet. **Pa caktuar** e çaktivizon përsëritjen |
| Pin-i GPIO i daljes | Pin-i me të cilin është i lidhur LED-i |
| Pin-i GPIO i daljes së zumerit | Pin-i me të cilin është i lidhur zumeri |
| Pin-i GPIO i daljes së dridhjes | Pin-i me të cilin është i lidhur motori i dridhjes |
| Zilja | Tingulli që luhet në një zumer PWM, në RTTTL. Mund të importohet nga një skedar |
| Përdor I2S si zumer | Dërgon alarmin përmes një dalje audio I2S |
| Përdor zumer PWM | Drejton zumerin me PWM, që lejon tone në vend të një lartësie të vetme. Shfaqet pasi të vendoset **Pin-i GPIO i daljes së zumerit** |

### Moduli Store & Forward

Ruan përkohësisht mesazhet për nyjat që ishin jashtë linje për pak, pastaj i ridërgon kur ato rilidhen. Thelbësor për rrjetet ku nyjat hyjnë dhe dalin nga rrezja rregullisht — siguron që mesazhet të mos humbin gjatë shkëputjeve të shkurtra. Një server ka nevojë për një ESP32 me PSRAM ose për një nyjë Linux `meshtasticd`. Një nyjë me rolin Router ose Router Late vepron si server edhe kur cilësimi i serverit është i fikur.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Kthimi maksimal i historikut | Numri më i madh i mesazheve të ruajtura që kthehen për çdo kërkesë. 0 përdor 25 | 0 |
| Dritarja e kthimit të historikut | Sa larg mbrapa, në minuta, kthehen mesazhet e ruajtura. 0 përdor 240 | 0 |
| Numri i regjistrimeve | Numri më i madh i mesazheve për t'u ruajtur. 0 përdor tre të katërtat e PSRAM-it të lirë | 0 |
| Dërgo rrahje zemre | Njofton periodikisht se kjo nyjë është server ruaj-dhe-përcill | Të fikur |
| Server | Vepron si server ruaj-dhe-përcill për rrjetin mesh | Të fikur |
| Store and Forward Enabled | Ndez ruajtjen dhe përcjelljen | Të fikur |

### Moduli i testit të rrezes

Mjet automatik për testimin e rrezes, për të vlerësuar cilësinë e lidhjes mes nyjave. Kur është i aktivizuar, nyja transmeton periodikisht mesazhe testi me numërues në rritje. Një nyjë marrëse i regjistron këto mesazhe, dhe ju lejon të ecni ose të udhëtoni larg dhe më vonë të analizoni në çfarë distance pushuan së arritur mesazhet.

Testi i rrezes punon vetëm në një kanal kryesor të siguruar. Për sa kohë kanali juaj kryesor përdor ende çelësin parazgjedhur të kanalit, kontrollet e intervalit dhe CSV mbeten joaktive — ende mund ta fikni modulin nëse është i aktivizuar — dhe ruajtja e detyron modulin të fiket nëse kanali është kthyer në publik.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Range Test Enabled | Ndez testimin e rrezes | Të fikur |
| Ruaj | Regjistron të dhënat e testit të marra si CSV në sistemin e skedarëve të vetë nyjës. Vetëm nyjat ESP32 | Të fikur |
| Intervali i dërguesit | Koha ndërmjet transmetimeve të testit, e zgjedhur nga një listë zbritëse me intervale fikse. **Pa caktuar** ndalon dërgimin | Pa caktuar |

### Moduli i telemetrisë

Kontrollon çfarë të dhënash telemetrie ndan nyja juaj me rrjetin. Telemetria përfshin shëndetin e pajisjes (bateria, koha e punës) dhe të dhënat e sensorëve mjedisorë (temperatura, lagështia, presioni).

Secila nga katër grupet e metrikave ka ndërruesin e vet të aktivizimit dhe intervalin e vet, kështu që mund të raportoni shëndetin e baterisë shpesh dhe sensorët rrallë. Intervalet shkojnë nga 30 minuta deri në 72 orë.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Metrikat e cilësisë së ajrit të aktivizuara | Raporton të dhënat e sensorit të grimcave dhe CO₂ | Të fikur |
| Intervali i metrikave të cilësisë së ajrit | Sa shpesh raportohen | — |
| Transmeto metrikat e pajisjes | Dërgon metrikat e pajisjes në rrjet. Kur është e fikur, shkojnë vetëm te klientët e lidhur. Shfaqet vetëm në firmware 2.7.13 dhe më të ri | Të fikur |
| Intervali i metrikave të pajisjes | Sa shpesh raportohen bateria, koha e punës dhe shfrytëzimi i kanalit | — |
| Shfaq Fahrenheit | Përdor °F në ekranin e pajisjes. Kjo është vetëm për ekranin e nyjës — aplikacioni ndjek gjuhën e telefonit tuaj, shih [Njësitë dhe gjuha](units-and-locale) | Të fikur |
| Metrikat e mjedisit të aktivizuara | Raporton sensorët e mjedisit të lidhur | Të fikur |
| Intervali i metrikave të mjedisit | Sa shpesh raportohen | — |
| Matja e energjisë e aktivizuar | Raporton leximet e tensionit dhe të rrymës për çdo kanal | Të fikur |
| Intervali i metrikave të energjisë | Sa shpesh raportohen | — |
| Ekrani i energjisë | Shfaq edhe leximet e energjisë në ekranin e pajisjes | Të fikur |
| Shfaq cilësinë e ajrit në ekranin e pajisjes | Shfaq edhe leximet e cilësisë së ajrit në ekranin e pajisjes. Shfaqet për firmware 2.7.18 dhe më të ri | Të fikur |
| Shfaq mjedisin në ekranin e pajisjes | Shfaq edhe leximet e mjedisit në ekranin e pajisjes | Të fikur |

Shih [Telemetria dhe sensorët](telemetry-and-sensors) për sensorët e mbështetur dhe rekomandimet e konfigurimit.

### Moduli i mesazheve të gatshme

Mesazhe të paracaktuara të arritshme nga butonat fizikë të nyjës (për nyjat me koduesa rrotullues, tastierë ose harduer të ngjashëm hyrjeje). Përcaktoni një listë mesazhesh të dërgimit të shpejtë që mund të transmetohen pa telefon të lidhur — ideale për përdorim në terren.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Ngjarja e rrotullimit në orën e akrepave / Ngjarja e rrotullimit kundër orës / Ngjarja e shtypjes së koduesit | Cilën ngjarje tastiere prodhon çdo veprim i koduesit: **Asnjë**, **Lart**, **Poshtë**, **Majtas**, **Djathtas**, **Zgjidh**, **Prapa**, ose **Anulo** | Asnjë |
| Mesazhet | Listë mesazhesh e ndarë me rresht të ri | Bosh |
| Pin A / Pin B / Pin i shtypjes | Tre pin-et me të cilët është i lidhur koduesi rrotullues | 0 |
| Kodues rrotullues | Përdor një koduesi rrotullues si pajisje hyrjeje | Të fikur |
| Dërgo zile | Dërgon një karakter zile bashkë me mesazhin, që moduli i njoftimit të jashtëm të nyjës marrëse të bjerë zilja | Të fikur |
| Hyrja lart/poshtë/zgjidh | Një skemë e veçantë, më e thjeshtë hyrjeje që përdor butona lart/poshtë/zgjidh në vend të një koduesi | Të fikur |

Disa pllaka me koduesa ose tasta të integruar vijnë me cilësimet e hyrjes të plotësuara. Dy fusha më të vjetra, **Mesazhet e gatshme të aktivizuara** dhe **Lejo burimin e hyrjes**, shfaqen vetëm për një nyjë me firmware më të vjetër se 2.7, ose kur ende mbajnë një vlerë.

### Moduli Audio

Mbështetje audio Codec2 për komunikim zanor me bandwidth të ulët përmes rrjetit mesh. Ky është një veçori **eksperimentale** që e koduar zërin në paketa shumë të vogla të dhënash duke përdorur kodekun Codec2. Kërkon harduer të caktuar, një mikrofon dhe altoparlant I2S, dhe cilësia e zërit është e ulët.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Shpejtësia e bitëve | Shpejtësia e bitëve Codec2, nga **450 bps** deri në **3200 bps**. Shpejtësitë më të ulëta përdorin më pak bandwidth dhe japin zë më të dobët | Parazgjedhja |
| Codec2 Enabled | Ndez modulin audio | Të fikur |
| Pin-i i orës I2S | Pin-i GPIO për orën e bitëve I2S | 0 |
| Pin-i i të dhënave hyrëse I2S | Pin-i GPIO për të dhënat hyrëse I2S | 0 |
| Pin-i i të dhënave dalëse I2S | Pin-i GPIO për të dhënat dalëse I2S | 0 |
| Pin-i i zgjedhjes së fjalës I2S | Pin-i GPIO për zgjedhjen e fjalës I2S | 0 |
| Pin-i PTT | Pin-i GPIO për butonin shtyp-për-të-folur. 0 përdor GPIO 39 | 0 |

### Moduli i harduerit në distancë

Kontroll GPIO përmes rrjetit mesh. Lejon një nyjë të largët të lexojë ose të shkruajë pin-e GPIO në një nyjë tjetër — e dobishme për aktivizimin e releve, leximin e çelësave ose kontrollin e harduerit të jashtëm nga larg.

> ⚠️ **Kujdes:** Ndezja e **Lejo qasjen te pin-et e papërcaktuar** u jep nyjave të largëta qasje te të gjitha pin-et GPIO, gjë që mund të ndërhyjë në harduerin e vetë nyjës. Ndezeni vetëm në nyje GPIO të dedikuara.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Lejo qasjen te pin-et e papërcaktuar | Lejon qasje te çdo pin GPIO (rrezik sigurie) | Të fikur |
| Pin-et e disponueshme | Deri në 4 pin-e GPIO që kjo nyjë i ekspozon për lexim/shkrim nga larg | Asnjë |
| Harduer në distancë i aktivizuar | Ndez qasjen GPIO nga larg | Të fikur |

### Moduli i informacionit të fqinjëve

Transmeton informacion për fqinjët e dëgjuar drejtpërdrejt, duke mundësuar hartëzimin e topologjisë së rrjetit mesh. Çdo nyjë e aktivizuar ndan periodikisht një listë me nyjat e tjera që mund t'i dëgjojë dhe cilësinë e sinjalit të tyre.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Informacioni i fqinjëve i aktivizuar | Ndez transmetimin e fqinjëve | Të fikur |
| Transmeto përmes LoRa | Transmeton informacionin e fqinjëve edhe përmes LoRa, jo vetëm MQTT dhe aplikacionit të lidhur. E padisponueshme në një kanal që përdor çelësin dhe emrin parazgjedhur | Të fikur |
| Intervali i përditësimit | Sa shpesh transmetohet lista e fqinjëve, në sekonda. Minimumi 4 orë | 0 (parazgjedhja e firmware-it) |

Shih [Zbulimi lokal i rrjetit mesh](discovery) për mënyrën e përdorimit të të dhënave të fqinjëve për eksplorimin e topologjisë së rrjetit mesh.

### Moduli i ndriçimit të ambientit

Kontrollon LED-et RGB të adresueshme NeoPixel ose të tjera në harduer të mbështetur. Mund të përdoret për tregues vizualë statusi, drita njoftimi ose efekte dekorative.

Zgjidhni ngjyrën me rreshtin **Ngjyrat e gatshme** të mostrës ose me rrëshqitësit **E kuqe**, **E gjelbër** dhe **Blu**. **Të avancuara** hap fusha numerike për të njëjtat tre vlera.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Rrjedha | Rrymë e drejtimit të LED-it, 0 deri në 31 | 10 |
| Gjendja e LED-it | Ndez ose fik LED-in | Të fikur |
| E kuqe / E gjelbër / Blu | Vlerat individuale të kanaleve të ngjyrës, 0 deri në 255 | Nxjerrë nga numri i nyjës |

### Moduli i sensorit të zbulimit

E kthen nyjën tuaj në një sistem alarmi për sensor lëvizjeje ose dere. Kur një pin GPIO zbulon një ndryshim gjendjeje (lëvizje e zbuluar, derë e hapur), nyja transmeton një mesazh alarmi në rrjetin mesh.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Sensori i zbulimit i aktivizuar | Ndez sensorin e zbulimit. Duhet të jetë i ndezur edhe për nyjat që marrin alarmet e tij ose grafikojnë regjistrin e tij | Të fikur |
| Pin-i GPIO për monitorim | Pin-i GPIO i lidhur me sensorin. 0 e çaktivizon modulin | 0 |
| Koha minimale ndërmjet transmetimeve të zbulimit | Koha minimale ndërmjet transmetimeve të alarmit | 0, që firmware-i e trajton si 1 orë (12 orë te rolet Router) |
| Emri | Emër i personalizuar për këtë sensor, i përdorur në mesazhet e tij | Bosh |
| Dërgo zile | Përfshin një karakter zile në alarme | Të fikur |
| Intervali i transmetimit të gjendjes | Sa shpesh dërgohet gjendja e sensorit, qoftë ose jo zbuluar diçka. **Pa caktuar** dërgon vetëm në zbulim | Pa caktuar |
| Lloji i nxitjes | Si lidhet gjendja e pin-it me një ngjarje zbulimi: **E lartë**, **E ulët**, **Buzë rritëse**, **Buzë rënëse**, **Të dyja buzët e lartë**, ose **Të dyja buzët e ulët** | E lartë |
| Përdor rezistencën e brendshme pull-up | Ndez rezistencën e brendshme pull-up të pin-it | Të fikur |

### Moduli Paxcounter

Numërues njerëzish me kërkesa probe Wi-Fi dhe BLE. Numëron pajisjet afër duke dëgjuar në mënyrë pasive kërkesat probe që telefonat dhe laptopët dërgojnë kur kërkojnë rrjete. Ofrohet vetëm në pajisjet ESP32. Numrat janë të përafërt, sepse një person mund të mbajë disa pajisje, kështu që moduli përshtatet për vlerësimin e trafikut të këmbësorëve në fillim të shtigjeve ose në vende ngjarjesh.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Pragu BLE (dBm) | I njëjti kufi për reklamat BLE | 0, që firmware-i e trajton si −80 dBm |
| PAX Counter Enabled | Ndez numërimin e njerëzve. Wi-Fi dhe Bluetooth duhet të jenë të dy të fikur në nyjë që të punojë | Të fikur |
| Intervali i përditësimit | Sa shpesh raportohen numërimet | — |
| Pragu WiFi (dBm) | Injoro kërkesat probe Wi-Fi më të dobëta se kjo, që pajisjet e largëta të mos numërohen | 0, që firmware-i e trajton si −80 dBm |

### Moduli i mesazhit të statusit

Mesazhi i statusit nuk ka ekran moduli. Redaktohet së bashku me pjesën tjetër të identitetit të nyjës, te [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user#profili-i-përdoruesit).

### Moduli i Beacon-it të rrjetit mesh

Transmeton një ftesë për rrjetin tuaj mesh, dhe merr ftesa nga të tjerët. Hyrja shfaqet vetëm te nyjat me firmware 2.8.0 ose më të ri. Shih [Zbulimin lokal të rrjetit mesh](discovery) për udhëzuesin e plotë.

### Moduli TAK

Integrim i Team Awareness Kit për ndërveprim me ATAK dhe WinTAK. Hyrja shënohet **TAK (ATAK)**. Duhet të jenë të vërteta dy gjëra përpara se të shfaqet te lista e moduleve: nyja të ketë firmware 2.8.0 ose më të ri, dhe **Roli i pajisjes** te **Cilësimet → Konfigurimi i pajisjes → Pajisja** të jetë vendosur në **TAK** ose **TAK Tracker**. Shih [Integrimi TAK](tak) për konfigurimin dhe përdorimin e detajuar.

## Administrimi

### Administrimi nga larg

Administrimi nga larg ndryshon cilësimet e një nyjeje tjetër përmes rrjetit mesh. Nyja e synuar duhet ta listojë çelësin publik të nyjës suaj si një nga hyrjet e saj **Çelësi i administratorit**, të vendosur te ekrani i saj **Cilësimet → Siguria**.

1. Prekni nyjën e synuar në listën e nyjave për të hapur ekranin e saj të detajeve.
2. Te kartela **Administrimi**, prekni **Administrimi nga larg**. Aplikacioni vendos së pari një seancë me nyjën, duke shfaqur *Duke krijuar seancën nga larg…*, pastaj hap **Cilësimet** e saj.
3. Ndryshoni konfigurimin.
4. Prekni **Ruaj** ose **Ruaj dhe rinis**. Ndryshimet dërgohen përmes rrjetit mesh.

### Veprimet e pajisjes

**Cilësimet → Administrimi** mban veprime të njëhershme, secila pas një dritareje konfirmimi:

| Veprimi | Çfarë bën |
|---|---|
| Vendos kohën | Dërgon orën e telefonit tuaj në nyjë |
| Rinis | Rinis nyjën |
| Rinis në modalitetin DFU | Rinis një nyjë nRF52 në ngarkuesin e saj të nisjes, ku qëndron jashtë rrjetit mesh derisa të flashohet firmware i ri ose të rivendoset. Te ngarkuesi 2.6.0 dhe më i ri nis firmware-in e instaluar pas 6 minutash pa asnjë aktivitet përditësimi. Shfaqet vetëm për nyjat nRF52 |
| Fik | Fik nyjën |
| Rivendosja e fabrikës | Kthen çdo cilësim në parazgjedhjen e fabrikës |
| Rivendosja e NodeDB | Pastron bazën e të dhënave të nyjave. Ky dialog ka një ndërrues **Ruaj të preferuarat?** |

> ⚠️ **Kujdes:** Rivendosja e fabrikës fshin të gjitha cilësimet, kanalet dhe çelësat, dhe nuk mund të zhbëhet. Përpara se të rivendosni, përdorni **Eksporto konfigurimin** për të ruajtur cilësimet e nyjës dhe **Kopjet rezervë të çelësave** te ekrani i Sigurisë për të ruajtur çelësat e saj, që t'i rikthehen të dyja më pas.

### Kopjimi rezervë dhe rikthimi

**Cilësimet → Kopjimi rezervë dhe rikthimi** shkruan të gjithë konfigurimin e nyjës së lidhur në një skedar me **Eksporto konfigurimin**, dhe lexon përsëri një skedar të ruajtur me **Importo konfigurimin**. Cilësimet e Menaxhimit të trafikut eksportohen, por nuk zbatohen gjatë importit. Eksportoni para një rivendosjeje të fabrikës, ose për të kopjuar konfigurimin e një nyjeje në një tjetër. Seksioni shfaqet vetëm për nyjën tuaj, jo përmes administrimit nga larg.

I njëjti seksion ruan kopjet rezervë të të dhënave të vetë aplikacionit për një nyjë: mesazhet dhe nyjat e tij siç janë ruajtur në aplikacion, jo cilësimet e nyjës.

- **Ruaj të dhënat e aplikacionit** ruan ato të dhëna në një skedar me emrin e nyjës dhe datën. Përmban edhe shëtitjet me fotot, rezultatet e ruajtura të planifikuesit, historikun e pajisjeve, zonat e ruajtura të përhapjes, shtresat e importuara të hartës, bisedat dhe kujtesën e asistentit. Rikthimi i shton dhe nuk fshin të tjerat (lista e rezultateve të planifikuesit dhe historiku i së njëjtës pajisje merren nga kopja). Hartat e shkarkuara, terreni, ndërtesat dhe modelet nuk përfshihen.
- **Rikthe të dhënat e aplikacionit** zëvendëson mesazhet dhe nyjat e aplikacionit për atë nyjë me një kopje rezervë, pas konfirmimit. Pranon vetëm një kopje rezervë të paprekur, të bërë nga një aplikacion me të njëjtën version të bazës së të dhënave. Rikthimi hyn në fuqi pasi të rinisni aplikacionin dhe të rilidheni me atë nyjë.

Të dyja e shkëpusin fillimisht nyjën, pasi pyesin, dhe veprojnë mbi të dhënat e nyjës që ishte e lidhur. Pa asnjë nyjë të lidhur veprojnë mbi nyjën e lidhur së fundmi. Mbeten joaktive, me rreshtin *Lidheni fillimisht një pajisje. Ende nuk ka të dhëna të aplikacionit për të ruajtur ose rikthyer.*, derisa aplikacioni të ketë ruajtur të dhëna për ndonjë nyjë.

### Të avancuara

**Cilësimet → Të avancuara** mban mjetet që lexojnë ose rishkruajnë gjendjen lokale, dhe shfaqet gjithashtu vetëm për nyjën tuaj: **Përditësimi i firmware-it** në harduer që mbështet OTA, **Pastro bazën e të dhënave të nyjave**, **Serveri TAK**, **Zbulimi lokal i rrjetit mesh**, dhe **Paneli i korrigjimit**.

#### Pastro bazën e të dhënave të nyjave

Heq nyjat nga baza juaj e të dhënave të nyjave — nga kopja e aplikacionit *dhe* nga ajo e vetë nyjës, kështu që nuk është pastrim vetëm për shfaqje. Të dy filtrat kombinohen, në vend që të veprojnë veçmas; ekrani e thotë këtë si *Zgjedhjet janë shtuese*.

- **Pastro nyjat e parë të paktën N ditë më parë** — zbatohet gjithmonë. Rrëshqitësi shkon nga 7 ditë deri në 365 dhe fillon nga 30; me **Pastro vetëm nyjat e panjohura** të ndezur, minimumi i tij bie në 0.
- **Pastro vetëm nyjat e panjohura** — e ngushton të njëjtin pastrim te nyjat që nuk kanë dërguar kurrë informacionin e përdoruesit. Kufiri i moshës zbatohet edhe mbi të.

Ekrani liston nyjat e vendosura në radhë për fshirje ndërsa lëvizni filtrat. **Pastro tani** e kryen pastrimin, pas edhe një konfirmimi, dhe nuk mund të zhbëhet. Nyjat e preferuara, nyjat e injoruara, dhe nyjat me një çelës publik të dëgjuar gjatë shtatë ditëve të fundit nuk hiqen kurrë, çfarëdo që thonë filtrat — kjo është arsyeja pse lista në radhë mund të jetë më e shkurtër nga sa prisni.

#### Paneli i korrigjimit

Hap skedat **Paketat** dhe **Regjistrat e aplikacionit** për shikimin, filtrimin dhe eksportimin e daljes diagnostikuese. Shih [Regjistrat e korrigjimit](debug-logs) për udhëzuesin e plotë.

### Cilësimet e aplikacionit

Seksioni **Aplikacioni** i ekranit **Cilësimet** konfiguron aplikacionin, jo nyjën, dhe shfaqet vetëm kur është zgjedhur nyja juaj. Përmban, sipas radhës:

- **Lejo analitikën dhe raportimin e rrëzimeve.** — zgjidhni të përfshiheni ose jo në diagnostikim. Vetëm version Google Play.
- **Ofro vendndodhjen e telefonit në rrjet** — ndaj pozicionin e këtij telefoni kur nyja nuk ka fiksim GPS. Kërkon vendndodhje të saktë: me vendndodhje të përafërt të lejuar, ndezja kërkon atë të saktë. Ndërsa telefoni është i palëvizur, GPS-i i tij pushon: pas tre fiksimesh radhazi në të njëjtën zonë, me saktësinë me të cilën nyja juaj ndan pozicionin, aplikacioni pushon së kërkuari vendndodhjen derisa telefoni të lëvizë, dhe nyja vazhdon të transmetojë pozicionin e fundit. GPS-i mbetet i ndezur kur asnjë kanal nuk ndan një pozicion, me saktësi të plotë, te roli Lost and Found, ose në një telefon pa sensor lëvizjeje.
- **Kodimi kompakt për cirilikën** — si trajtohen karakteret që duken të ngjashme në emra.
- **Gjuha**, **Tema** dhe **Njësitë**. Përveç temave të çelëta, të errëta dhe dinamike, **Tema** ka dy tema **të zeza dhe të bardha** (të çelëta: sfond i bardhë dhe tekst i errët, të errëta: sfond i zi dhe tekst i çelët). Në to i gjithë brendësi i aplikacionit është në nuanca gri, përfshi sinjalin, grafikët, ngjyrat e nyjave dhe hartën. Dialogët dhe menutë mund të tregojnë ende disa ngjyra. **Njësitë** janë metrike, imperiale, ose ndjekin sistemin, dhe është hyrja ku të dërgon [Njësitë dhe gjuha](units-and-locale).
- **Shfaq kohën e plotë të mesazheve**.
- **Kufiri i memories së cache-it të bazës së pajisjes**, që cakton sa histori mbahet.
- **Eksporto paketat e rangetest**, **Eksporto të gjitha paketat** dhe **Eksporto bazën e të dhënave të nyjave**.
- **Paraqitja e nyjave** — sa detaj tregon çdo rresht i listës së nyjave.
- **Konfigurimi Wi-Fi për mPWRD-OS** — shih [Lidhjet](connections).
- **Filtri i mesazheve** — fsheh mesazhet e ardhura që përmbajnë fjalë që listoni. Pa fjalë të konfiguruara nuk bën asgjë.
- **AI e sistemit** — shfaqet vetëm aty ku ofrohen funksionet e aplikacionit; shih [Funksionet e aplikacionit](app-functions).

Seksioni **Lejet** ndodhet mbi **Aplikacionin**, që një përdorues që e kaloi një leje gjatë fillimit të mund të kthehet te ajo. **Informacioni** ndodhet poshtë tij, me **Shfaq prezantimin**, **Njoftimet e aplikacionit**, **Cilësimet e sistemit**, **Rreth**, versionin e aplikacionit, dhe **Chirpy Hop**, lojën me vrap. **Ndihma dhe dokumentacioni** e mbyll ekranin.

### Rreth

**Cilësimet → Rreth** mban identitetin e vetë aplikacionit, jo të nyjës, në tre seksione:

- **Çfarë është MT_SW?** — një përshkrim i shkurtër i projektit.
- **Aplikacionet** — hapet me **Keni nevojë për harduer?**, një karusel rrotullues i pajisjeve të njohura që lidhet me vendin ku blihen. Gjithashtu liston depon e GitHub-it, versionin e aplikacionit që po punon, dhe **Falënderimet** (shih seksionin pasardhës).
- **Informacioni i projektit** — lidhje me faqen e internetit, me këtë dokumentacion, dhe me licencën GNU GPL v3 me të cilën lëshohet aplikacioni.

Footer-i shpall të drejtat e autorit dhe që aplikacioni është softuer i lirë pa garanci, që mund ta ripërhapni sipas së njëjtës licencë.

### Falënderimet

Arrihet nga **Rreth**, dhe liston çdo bibliotekë me burim të hapur që përfshin aplikacioni, me licencën e saj, e gjeneruar gjatë ndërtimit nga AboutLibraries.

### Zgjidhja e problemeve të administrimit nga larg

- **"Nuk u arrit nyja — provoni përsëri ose afrohuni."** Nyja e synuar mund të jetë jashtë rrezes ose jashtë linje, ose nuk e liston çelësin publik të nyjës suaj si çelës administratori. Kontrolloni hyrjet **Çelësi i administratorit** te nyja e synuar.
- **"Lidheni një pajisje për të administruar nyjat e largëta."** Nyja juaj nuk është e lidhur. Rilidheni nga ekrani [Lidhjet](connections).
- **Ndryshimet nuk zbatohen** — disa cilësime kërkojnë rinisje për të hyrë në fuqi. Provoni veprimin Rinis pas ruajtjes.

## Tema të lidhura

- [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) — cilësimet bazë të nyjës dhe profili i përdoruesit
- [Referenca e konfigurimit të moduleve](https://meshtastic.org/docs/configuration/module) — dokumentacion i detajuar i moduleve në meshtastic.org
- [Pyetjet e shpeshta](https://meshtastic.org/docs/faq/) — pyetje të shpeshta në meshtastic.org
