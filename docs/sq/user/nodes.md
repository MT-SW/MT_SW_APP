---
title: Nyjat
parent: Udhëzuesi i përdoruesit
nav_order: 4
last_updated: 2026-12-22
description: Shfletoni, filtroni dhe renditni nyjat e rrjetit — shihni detajet, cilësinë e sinjalit, rolet dhe veprimet e shpejta.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Nyjat

Ekrani Nyjat liston çdo nyjë që është e dukshme në rrjetin tuaj.

## Lista e nyjave

Lista e nyjave shfaq çdo nyjë që nyja juaj ka dëgjuar, përfshirë:
- **Emri i nyjës** — emri i gjatë i nyjës, ose emri i shfaqjes që i keni vënë (shih [Emrat e shfaqjes](#emrat-e-shfaqjes))
- **Emri i shkurtër** — identifikues me 4 karaktere
- **Cilësia e sinjalit** — SNR, RSSI dhe një fjalë për cilësinë, shfaqet vetëm për nyjat që nyja juaj i ka dëgjuar drejtpërdrejt. Në paraqitjen e plotë, një nyjë e arritur përmes një përcjellësi tregon këtu numrin e saj të hop-eve; një nyjë e dëgjuar vetëm përmes MQTT nuk tregon asnjërin
- **Dëgjuar për herë të fundit** — koha që ka kaluar nga komunikimi i fundit
- **Distanca** — distanca e vlerësuar (nëse pozicionet ndahen)
- **Lartësia** — lartësia nga pozicioni i fundit i nyjës, shfaqet vetëm kur ai pozicion e përmban
- **Bateria** — niveli i baterisë së nyjës së largët (nëse telemetria është e aktivizuar)

### Zgjedhja e asaj që tregon lista

Lista ka dy dendësi, të vendosura te **Cilësimet → Paraqitja e nyjave**. **E plotë** shfaq çdo fushë që nyja ka raportuar dhe fsheh ato që nuk ka raportuar. **Kompakte** nxjerr më shumë nyje në ekran dhe ju lë të zgjidhni vetë fushat — **Fuqia**, **Koha e fundit e dëgjimit**, **Koha relative e fundit e dëgjimit**, **Distanca dhe drejtimi**, **Hop-et larg**, **Sinjali (vetëm të drejtpërdrejtë)**, **Kanali** dhe **Pajisja dhe roli**. Ndërrimi **Metrikat e mjedisit** vlen për të dy dendësitë. Një pamje paraprake mbi ndërrimet tregon efektin para se të dilni nga ekrani.

### Të dhëna shtesë nën një nyjë

Rreshti shtesë nën çdo nyjë ka tri pjesë, të ndezura te **Cilësimet → Paraqitja e nyjave**:

- **Metrikat e mjedisit** — tensioni dhe rryma nga sensori (nga paketa e telemetrisë së mjedisit ose të energjisë; tensioni pranë përqindjes së baterisë nuk përsëritet) në krye, dhe nën to të gjithë sensorët e motit (temperatura, lagështia, presioni, era, shiu, drita, UV dhe të tjerë). Zë aq rreshta sa nevojiten.
- **Statistika shtesë → Eteri** — me etiketa të shkurtra (pa to kur është ndezur «Vetëm ikonat»). Një nyjë me numër hop-esh i shfaq këto vetëm si ikona, nga ana e djathtë e rreshtit «Hop-et», pa rresht shtesë: shfrytëzimi i kanalit dhe koha në ajër (për nyjat e tjera nga e juaja, sepse e juaja i shfaq më lart) dhe niveli i zhurmës (me korrigjimin LNA, nëse është caktuar).
- **Statistika shtesë → Paketat** — rresht i veçantë në skajin e djathtë: TX, RX, B (të dëmtuara), D (dublikatat) dhe Przek. (të përcjella).
- **Statistika shtesë → Harduer** — rresht i veçantë në skajin e djathtë: CPU, memoria e përdorur (RAM), flash dhe PSRAM, dhe fuqia e sinjalit Wi-Fi të nyjës.

Të tre opsionet e statistikave janë të ndezura si parazgjedhje. Shfaqen vetëm të dhënat më të reja nga paketat e nyjës, pa histori dhe pa matje të drejtpërdrejta; nëse paketa e fundit nuk kishte një vlerë, ajo merret nga një e mëparshme. Fushat që një nyjë nuk i dërgon fshihen.

Shfaqja: **Faqe** (një faqe në një kohë; faqet ndryshojnë vetë, dhe rrëshqitja majtas ose djathtas i ndryshon me dorë dhe e pezullon për pak çastin ndryshimin automatik) ose **Të gjitha njëherësh**. Ndërrimi **Vetëm ikonat (pa etiketa)** funksionon pavarësisht nga paraqitja dhe heq gjithashtu etiketat e kërcimeve dhe të kanalit nga karta e nyjës (në paraqitjen e plotë); butoni (i) pranë tij shpjegon ikonat. Pamja paraprake në cilësime pasqyron të gjitha ndërrimet njëherësh.

### Treguesit e statusit të nyjës

| Treguesi | Kuptimi |
|-------|---------|
| Koha e fundit e dëgjimit me ngjyrë jeshile | Nyja është dëgjuar brenda 2 orëve të fundit |
| Koha e zakonshme e fundit e dëgjimit | Nyja nuk është dëgjuar prej më shumë se 2 orësh |
| Koha e fundit portokalli me ikonë sinjali të kryqëzuar | Nuk është dëgjuar që kur u ndryshuan cilësimet LoRa të nyjës sonë, ndaj nuk mund të arrihet nga këtu |
| Emri i kryqëzuar | Nyjë që keni injoruar |
| ⭐ I preferuar | Nyjë që keni shënuar si të preferuar. |

Nuk ka një nivel të veçantë «larg», por gjendja portokalli e paarritshme ka përparësi ndaj asaj jeshile: një nyjë mund të jetë në linjë dhe prapëseprapë të mos jetë e arritshme me cilësimet tuaja aktuale. Nyjat e njohura vetëm përmes MQTT nuk shfaqen kurrë si të paarritshme. Gjendja portokalli
kërkon që nyja juaj të ketë firmware 2.8.1 ose më të ri, versionin e parë që raporton cilat nyje ka dëgjuar me cilësimet e tanishme LoRa.

### Ngjyrat e baterisë në listë

Niveli i baterisë në listën e nyjave ka ngjyrë, që të shihni gjendjen e energjisë me një shikim. Ngjyrat janë të njëjta si kudo tjetër në aplikacion:

| Ngjyra | Niveli i baterisë | Kuptimi |
|-------|---------------|---------|
| E artë | 50% e lart (dhe energji e jashtme) | Mirë |
| E kuqe | 20% deri 49% | Mesatare: është koha të mendoni për karikimin |
| Vjollcë | nën 20% | E ulët: nyja mund të largohet së shpejti nga rrjeti |

Një nyjë me energji të jashtme (adaptor, panel diellor) shfaqet si e karikuar plotësisht.

### Shëndeti i rrjetit dhe ngjyrat

Ekrani **Shëndeti i rrjetit** tregon se si po shkojnë të gjitha nyjat njëherësh. Në krye ka një unazë me pjesën e nyjave në gjendje të mirë, numrin e nyjave në çdo gjendje dhe sa prej tyre janë në linjë. Çdo skedë (Energjia, Sinjali, Eteri, Mjedisi, Burimet, Trafiku, Fqinjët) ka një ikonë me ngjyrën e nyjës më të keqe në atë skedë.

| Ngjyra | Kuptimi |
|-------|---------|
| E artë | Mirë |
| E kuqe | Mesatare |
| Vjollcë | E dobët |
| E bardhë (e zezë në temë të çelët) | Shumë e dobët |
| Gri | Nuk ka të dhëna për të gjykuar |

Kufijtë në secilën skedë:

- **Energjia**: mirë: 50% ose më shumë, ose energji e jashtme; mesatare: 20-49%; e dobët: 5-19%; shumë e dobët: nën 5%.
- **Sinjali**: ngjyra e nyjes ndjek nivelin e zhurmës së saj (noise floor), pas korrigjimit LNA nëse është caktuar: mirë nën -100 dBm; mesatare nga -100 deri në -90 dBm; e dobët nga -90 deri në -80 dBm; shumë e dobët nga -80 dBm e lart. Numri i madh në listë është pikërisht ky nivel zhurme. SNR (në grafikë, përmbledhje dhe raport) vlerësohet si në listën e nyjeve, sipas preset-it dhe cilësimeve të radios, shih [Si funksionon matësi i sinjalit të MT_SW](signal-meter).
- **Eteri** (shfrytëzimi i kanalit): mirë: nën 15%; mesatare: 15-25%; e dobët: 25-40%; shumë e dobët: 40% e më shumë.
- **Fqinjët**: mirë: 3 ose më shumë; mesatare: 2; e dobët: 1; shumë e dobët: 0.
- **Mjedisi, Burimet, Trafiku**: nuk ka gjykim me ngjyrë; kartela tregon sa nyje raportojnë të dhëna.

Butoni **Vetëm problemet** mban vetëm nyjat e gjykuara si të dobëta ose shumë të dobëta. Butoni (i) në shiritin e sipërm ju kujton këto ngjyra dhe kufijtë për skedën e zgjedhur.

Prekja e një nyjeje hap detajet e saj. Aty mund t'i shihni të njëjtat të dhëna në katër mënyra: **Vijë** (me zona me ngjyra), **Matës**, **Shirita** dhe **Harta e nxehtësisë**, dhe për baterinë, SNR dhe shfrytëzimin e kanalit edhe një shirit **Koha në çdo gjendje**. Ikona **Përmbledhja** në shiritin e sipërm hap një përmbledhje të përgjithshme të rrjetit me grafikë; mund ta ndani ose ta ruani si PDF, faqe HTML, Markdown, tekst ose CSV.

### Rolet e nyjave

Nyjat mund të konfigurohen me role të ndryshme që ndikojnë në sjelljen e tyre në rrjet:

| Roli | Përshkrimi |
|------|-------------|
| Client | Nyjë standarde e përdoruesit fundor |
| Client Base | Trafikun nga/për nyjat e preferuara e trajton me përparësinë Router Late; gjithë trafikun tjetër si Client |
| Client Mute | Pranon, por nuk ritransmeton |
| Client Hidden | Si Client Mute, plus fshihet nga lista e nyjave |
| Router | Jep përparësi përcjelljes së mesazheve; qëndron zgjuar për të përcjellë |
| Router Late | Nyjë infrastrukture që ritransmeton një herë, por vetëm pasi kanë kaluar të gjitha mënyrat e tjera (siguron mbulim plotësues) |
| ~~Router Client~~ | ⚠️ **E braktisur** (hequr në firmware 2.3.15) — nuk zgjidhet më; përdorni Router ose Client në vend të saj |
| ~~Repeater~~ | ⚠️ **E braktisur** (hequr në firmware 2.7.11) — nuk zgjidhet më; përdorni Router në vend të saj |
| Tracker | I optimizuar për raportimin e pozicionit në intervale të rregullta |
| Sensor | I optimizuar për raportimin e telemetrisë |
| TAK | Punon me sistemet TAK (dërgon/pranon CoT) |
| TAK Tracker | Vetëm raportim i pozicionit TAK |
| Lost and Found | Dërgon pozicionin e vet në kanalin parazgjedhur si mesazh teksti, në intervale të rregullta, për të ndihmuar në gjetjen e një nyjeje të humbur |

### Zgjedhja e rolit

Shumica e përdoruesve duhet ta mbajnë rolin parazgjedhur **Client**. Mendoni për një rol tjetër kur:

- **Router** — keni një nyjë në një vend fiks, të lartë, me energji të besueshme (çati, kodër). Routerët qëndrojnë zgjuar vazhdimisht për të përcjellë mesazhet e të tjerëve dhe janë thelbësorë për zgjerimin e mbulimit të rrjetit. Mos e përdorni Router në nyje dore me bateri.
- **Router Late** — një nyjë infrastrukture që gjithmonë ritransmeton paketat një herë, por vetëm pasi kanë pasur radhën të gjitha mënyrat e tjera të dërgimit. Siguron mbulim plotësues për grupet lokale pa konkurruar me routerët kryesorë.
- **Client Base** — trafikun nga/për nyjat tuaja të preferuara e trajton me përparësinë Router Late (që ato mesazhe të marrin mbulim shtesë përcjelljeje), ndërsa çdo gjë tjetër e trajton si Client normal.
- **Client Mute** — dëshironi të merrni trafikun e rrjetit, por pa kontribuar në përcjellje. I dobishëm për nyje vetëm për monitorim, ose për të zvogëluar ngarkesën në zona të dendura.
- **Tracker** — një nyjë pa mbikëqyrje, qëllimi i vetëm i së cilës është të transmetojë pozicionin GPS (p.sh. një automjet, kafshë shtëpiake ose pajisje). Fle midis transmetimeve për të kursyer baterinë.
- **Sensor** — një nyjë pa mbikëqyrje që raporton telemetrinë e mjedisit (temperaturë, lagështi, cilësi ajri). Profil energjie i ngjashëm me Tracker.
- **TAK / TAK Tracker** — nevojiten vetëm nëse punoni me sistemet ATAK/WinTAK. Shih [Integrimi TAK](tak) për detaje.

> 💡 **Këshillë:** Rrjeti punon më mirë kur shumica e nyjave janë **Client** ose **Router**. Shumë nyje Client Mute e dobësojnë qëndrueshmërinë e rrjetit; shumë Router në një zonë të dendur mund të shkaktojnë ngarkesë. Një rregull i mirë: një Router për 5–10 Client në zonën tuaj.

### Treguesit e sigurisë

Çdo nyjë ka një ikonë sigurie pranë emrit të saj në listën e nyjave. Prekeni për të lexuar kuptimin e saj, dhe zgjidhni **Shfaq të gjitha kuptimet** në atë dritare për legjendën e plotë. Ekrani i detajeve tregon të njëjtën gjendje me fjalë, si rresht **Siguria** që hap të njëjtën dritare.

| Ikona | Kuptimi | Shfaqet për |
|------|---------|-----------|
| Person me mbrojtje të kontrolluar (jeshile) | **Kontakt i verifikuar** — e keni verifikuar çelësin e kësaj nyjeje personalisht, duke shkëmbyer kodet QR të kontaktit, kështu që identiteti i saj është konfirmuar. Besimi më i fortë që tregon lista. Nyja juaj e lidhur e ka gjithashtu | Çdo version firmware |
| Ikona e nyjave me mbrojtje të kontrolluar (jeshile) | **Nyjë e nënshkruar** — kjo nyjë i nënshkruan transmetimet me çelësin e saj të identitetit, ndaj identiteti i saj është i qëndrueshëm në kohë, por nuk e keni verifikuar personalisht. Në firmware 2.8 ikona shfaqet vetëm nga versioni, para se të jetë dëgjuar ndonjë transmetim i nënshkruar | Firmware 2.8 ose më i ri, dhe çdo nyjë transmetimi i nënshkruar i së cilës është verifikuar nga nyja juaj |
| 🔒 Bravë e mbyllur (jeshile) | **Enkriptimi me çelës publik**: një çelës publik është i regjistruar dhe përputhet, kështu që mesazhet e drejtpërdrejta për këtë nyjë enkriptohen, përveç nëse nyja juaj është e licencuar | Firmware para 2.8, ose pa version të raportuar |
| 🔓 Bravë e hapur (e verdhë) | **Pa çelës publik**: për këtë nyjë nuk është marrë asnjë çelës publik, prandaj nuk mund t'i dërgoni mesazh të drejtpërdrejtë, përveç nëse nyja juaj është e licencuar. Përdorni **Kërko informacionin e përdoruesit** në faqen e detajeve të nyjës për të kërkuar një | Firmware para 2.8, ose pa version të raportuar |
| Çelës i kryqëzuar (e kuqe) | **Mospërputhje e çelësit publik** — pas ruajtjes së një çelësi për këtë nyjë, mbërriti një tjetër. Hetoni para se t'i besoni | Çdo version firmware |

Çdo nyjë me firmware 2.8 ose më të ri i nënshkruan transmetimet e veta, ndaj në atë firmware gjendja e nënshkruar është baza dhe bravat nuk shfaqen.

Mesazhet e drejtpërdrejta përdorin enkriptimin me çelës publik, ndaj nyja juaj ka nevojë për çelësin publik të nyjës tjetër përpara se të mund të dërgojë një mesazh. Ajo e refuzon dërgimin në vend që të kthehet te enkriptimi i kanalit. Një nyjë e licencuar (Ham) nuk ka nevojë për çelës: nuk enkriptohet kurrë, prandaj mesazhet e saj të drejtpërdrejta dalin të pa enkriptuara, dhe vetëm një nyjë e licencuar i pranon ato. Çelësat vijnë brenda informacionit të nyjës, prandaj bravë e hapur zakonisht pastrohet vetvetiu, kur nyja të dëgjohet siç duhet.

Një mospërputhje nuk e zëvendëson kurrë çelësin që keni tashmë. Aplikacioni e mban çelësin e parë të regjistruar dhe e refuzon të riun, ashtu si firmware, që një informacion i rastësishëm ose keqdashës i nyjës të mos prishë pa zë enkriptimin e mesazheve me një kontakt. Faqja e detajeve të nyjës tregon të dy çelësat, **Çelësi publik në ruajtje** dhe **Çelësi i ri publik**; mbajeni shtypur secilin prej tyre për ta kopjuar.

Në firmware 2.8 numri i nyjës rrjedh nga çelësi publik, por një çelës që prodhon një numër të zgjedhur është i lehtë për t'u krijuar, kështu që një numër që përputhet nuk vërteton asgjë. Kur të dy çelësat prodhojnë numrin e nyjës, paralajmërimi e thotë këtë.

Krahasoni të dy çelësat me pronarin para se t'i besoni ndonjërit. Vetëm kur pronari konfirmon çelësin e ri, për shembull pas rivendosjes së një nyjeje me firmware më të vjetër se 2.8, mbajeni shtypur nyjën ndërsa jeni të lidhur me pajisjen tuaj, zgjidhni **Hiq** dhe lejoni dy nyjat të shkëmbejnë përsëri çelësat. Ta hiqni më herët do të thotë që nyja juaj i beson çelësit që dëgjon i pari, i cili mund të mos jetë çelësi i pronarit.

## Veprimet e shpejta

Nga lista e nyjave, mund të:
- **Prekni** një nyjë për të parë faqen e saj të detajeve
- **Mbajeni shtypur** për veprime të shpejta:
  - **Mesazh**, për të hapur një mesazh të drejtpërdrejtë
  - **Vendos emrin e shfaqjes**, për t'i dhënë nyjës një [emër lokal](#emrat-e-shfaqjes)
  - **Shto te të preferuarat** ose **Hiq nga të preferuarat**
  - **Ndal njoftimet** ose **Lejo njoftimet**, që shfaqen vetëm kur nyja juaj ka raportuar firmware 2.7.18 ose më të ri
  - **Gjurmo rrugën**, që lexon **Gjurmo rrugën pas** *N* **s** dhe mbetet joaktive për 10 sekonda pas çdo kërkese traceroute
  - **Hap busullën**, për një nyjë me pozicion
  - **Hap pamjen e rrjetit**, për një nyjë me pozicion në një telefon që mbështet [pamjen AR të rrjetit](map-and-waypoints#pamja-ar-e-mesh-it)
  - **Injoro** ose **Hiq nga të injoruarat**
  - **Hiq**

Ndërsa një nyjë është e injoruar, veprimet për të si të preferuar, mesazh, gjurmimi i rrugës dhe heqja janë joaktive.

Mbajeni shtypur **nyjën tuaj** në vend të kësaj dhe do të merrni një menu të vetin, me vetëm këto veprime, secila e shfaqur vetëm kur nyja është e lidhur:

- **Përditëso statusin** hap ekranin e cilësimeve të Përdoruesit me kursorin tashmë në fushën e Mesazhit të statusit. Kërkon firmware 2.7.20 ose më të ri me modulin e Statusit të mesazhit të përfshirë. Shih [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) për vetë fushën.
- **Ndrysho emrin** hap [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user), ku ndryshoni emrin që nyja juaj transmeton për të gjithë.
- **Ndaj kontaktin** hap [dritaren e kontaktit](#ndarja-e-një-kontakti), në firmware 2.6.8 ose më të ri.

## Ndarja e një kontakti

Te ekrani i detajeve të një nyjeje, prekni **Ndaj kontaktin** për të krijuar një lidhje dhe një kod QR për atë nyjë. Nga e njëjta dritare, **Ndaj lidhjen** hap menunë e ndarjes të Android me kodin QR bashkëngjitur si imazh, që personi ta skanojë nga një ekran tjetër (në kompjuter, **Ruaj kodin QR** e ruan kodin si PNG), **Shkruaj në etiketën NFC** e ruan atë në një etiketë NFC të shkrueshme, dhe **Kopjo** e vendos në kujtesën e fragmenteve. Ndërsa kjo dritare është e hapur përpara jush, telefoni i ofron të njëjtën lidhje edhe çdo lexuesi NFC, kështu që dikush mund ta marrë kontaktin duke e prekur telefonin e vet me tuajin, pa asnjë etiketë.

Ndarja e kontaktit tuaj në këtë mënyrë e shënon si të verifikuar personalisht, kështu që kushdo që e importon e sheh ikonën **Kontakt i verifikuar** dhe jo atë të nënshkruar. Ndarja e kontaktit të dikujt tjetër përcjell vetëm atë që aplikacioni juaj kishte regjistruar tashmë për të.

### Shtypja e një etikete emri

Në një telefon Android me Bluetooth, **Shtyp etiketën** në të njëjtën dritare e shtyp kontaktin si etiketë emri në një printer etiketash Niimbot D110 me etiketa të prera me kallëp 12 mm, ose në një Niimbot B1 me etiketa të prera me kallëp 50 mm të gjera. Etiketa mban kodin QR të kontaktit, emrin e shkurtër dhe të gjatë dhe ID-në e nyjës. Në D110, një emër i shkurtër që është një emotikon i vetëm qëndron në të djathtë si një pin, dhe emri i gjatë bëhet rreshti i madh.

Fleta e shtypjes tregon etiketën ashtu si do të shtypet. Zgjidhni **Gjatësia e etiketës** për t'u përshtatur me rrotullën: 30 mm ose 40 mm në D110, ku një etiketë 40 mm shton një brez kokë, dhe 30 mm, 50 mm të rrumbullakët ose 80 mm në B1. Një B1 shtyp një kartelë me një brez kokë përgjatë krye, emrat dhe ID-në e nyjës në të majtë dhe kodin QR në të djathtë; kartela 80 mm është e njëjta, më e madhe. Një etiketë e rrumbullakët ka brezin përgjatë krye, emrin e shkurtër mbi kodin QR, dhe emrin e gjatë dhe ID-në e nyjës nën të. Fleta e vendos etiketën për D110 derisa të lidhet një B1, dhe që atëherë për printerin e përdorur së fundmi. Ndizni printerin, mbyllni aplikacionin Niimbot nëse është i hapur, dhe prekni printerin kur shfaqet nën **Printeri**, pastaj prekni **Shtyp**. Aplikacioni mban mend gjatësinë dhe printerin, dhe lidhet përsëri me atë printer herën tjetër kur është i ndezur dhe fleta është e hapur. Printeri ka lidhjen e vet Bluetooth, kështu që nyja juaj mbetet e lidhur.

Një emër i gjatë që do ta bënte kodin QR shumë të dendur për t'u skanuar shkurtohet vetëm brenda kodit, jo në etiketë. Një emër shumë i gjatë për t'u futur në etiketë këputet me elips (…). Kur printeri ndalet, fleta thotë arsyen, si kapaku i hapur ose mungesa e etiketave.

Për të shtuar kontaktin e dikujt tjetër, përdorni butonin e importit në listën e nyjave dhe zgjidhni **Skano kodin QR të kontaktit të ndarë**, **Skano kontaktin e ndarë me NFC**, ose **Fut URL-në e kontaktit të ndarë**. Aplikacioni ju kërkon të konfirmoni me **Importo kontaktin e ndarë?**, dhe ju paralajmëron kur kontakti është një që keni tashmë.

## Emrat e shfaqjes

Mund t'i jepni çdo nyjeje një emër lokal shfaqjeje që zëvendëson emrin e gjatë në listën e nyjave, në detajet e nyjës, te mesazhet, njoftimet, hartat dhe widget-i i gjurmuesit të nyjës. Vendoseni nga menuja e mbajtjes së shtypur (**Vendos emrin e shfaqjes**) ose nga kartela **Emri i shfaqjes** në detajet e nyjës. Ruajtja e një emri bosh e pastron atë. Emrat kufizohen në 36 bajt UTF-8, i njëjti kufi si te aplikacioni Apple.

Avatari tregon gjithmonë emrin e shkurtër të transmetuar nga nyja. Ndërsa është caktuar një emër shfaqjeje, detajet e nyjës tregojnë emrin e gjatë të transmetuar të nyjës në një rresht **Emri i gjatë** nën emër, që emri i vërtetë të mbetet i lexueshëm.

Emrat e shfaqjes ruhen vetëm në këtë pajisje. Nuk dërgohen kurrë përmes rrjetit dhe nuk i jepen aplikacionit tjetër, kështu që kodet QR, ndarja e kontakteve, hapja e një pozicioni në një aplikacion hartash, dhe eksportet e mesazheve, të bazës së nyjave dhe GPX përdorin emrin e vërtetë të nyjës. Kopjet rezervë të aplikacionit i përfshijnë emrat e shfaqjes, si shënimet. Heqja e një nyjeje heq edhe emrin e saj të shfaqjes.

Edhe nyja juaj mund të ketë një emër shfaqjeje, nga kartela **Emri i shfaqjes**. Zgjedhja **Ndrysho emrin** në menunë e mbajtjes së shtypur të nyjës suaj bën diçka tjetër: ndryshon emrin që nyja juaj transmeton për të gjithë.

## Filtrimi dhe renditja

### Kërkimi me tekst

Shkruani në fushën **Filtro** për të filtruar nyjat sipas emrit të gjatë, emrit të shkurtër, ID-së së nyjës (në heks ose dhjetor) ose mesazhit të statusit. Lista përditësohet ndërsa shkruani, dhe rreshti mbi fushën numëron nyjat në linjë, të shfaqura dhe gjithsej.

### Ndërrimet e filtrit

Butoni i renditjes në fund të fushës së kërkimit hap një menu me opsionet e renditjes nën **Rendit sipas** dhe këto ndërrime nën **Filtro sipas**.

| Filtri | Përshkrimi |
|--------|-------------|
| **Fshih nyjat jashtë linje** | Shfaq vetëm nyjat e dëgjuara brenda 2 orëve të fundit |
| **Shfaq vetëm nyjat e drejtpërdrejta** | Shfaq vetëm nyjat që nyja juaj i ka dëgjuar drejtpërdrejt përmes LoRa, pa asnjë përcjellës në mes. Nyjat e dëgjuara përmes MQTT lihen jashtë |
| **Përfshi të panjohurat** | Shfaq nyjat që nuk kanë dërguar ende informacion përdoruesi. **Ndezur si parazgjedhje**, që një nyjë e dëgjuar përpara se të arrijë informacioni i saj të mbetet e dukshme; këto mbajnë një shenjë që tregon se janë të paplota, dhe nuk mund t'u dërgohet mesazh i drejtpërdrejtë derisa informacioni i përdoruesit të sjellë një çelës publik, përveç nëse nyja juaj është e licencuar, e atëherë mesazhin e pranon vetëm një nyjë e licencuar |
| **Përjashto infrastrukturën** | Fsheh nyjat me rol infrastrukture (Router, Router Late, Client Base dhe nyjat e vjetra Repeater) dhe çdo nyjë që nuk mund t'i dërgohet mesazh, pavarësisht rolit të saj |
| **Përjashto MQTT** | Fsheh nyjat e dëgjuara vetëm përmes urës MQTT të internetit |
| **Fshih nyjat e pa dëgjuara** | Fsheh nyjat që nyja juaj nuk i ka dëgjuar që kur ndryshuan cilësimet e saj LoRa. Joaktive si parazgjedhje, dhe nuk bën asgjë përveç nëse nyja juaj ka firmware 2.8.1 ose më të ri |
| **Vetëm të nënshkruara** | Shfaq vetëm nyjat transmetimet e nënshkruara të të cilave nyja juaj i ka dëgjuar dhe verifikuar me të vërtetë. Më e rreptë se ikona: një nyjë në 2.8 shfaqet e nënshkruar sipas versionit të firmware-it, para se të arrijë ndonjë transmetim i nënshkruar, dhe një kontakt i verifikuar personalisht në firmware të vjetër nuk është fare i nënshkruar |
| **Vetëm të enkriptuara** | Shfaq nyjat me një çelës publik të përputhshëm të regjistruar, çelësin që i nevojitet një mesazhi të enkriptuar të drejtpërdrejtë. Një nyjë me mospërputhje çelësi përjashtohet |
| **Shfaq vetëm nyjat e injoruara** | Zëvendëson listën me nyjat që keni injoruar. Çdo nyjë tjetër fshihet ndërsa kjo është e ndezur, dhe një banderolë shfaqet në krye të listës për t'ju kthyer |

### Nyjat që nuk janë dëgjuar me cilësimet tuaja aktuale

Kur cilësimet LoRa të nyjës suaj ndryshojnë — një preset, rajon ose vend tjetër frekuence — nyjat e dëgjuara sipas cilësimeve të vjetra janë ende në listë, por nuk mund të arrihen më. Në firmware 2.8.1 ose më të ri, aplikacioni i shënon me një kohë portokalli dhe një ikonë sinjali të kryqëzuar, dhe shfaq një banderolë në krye të listës: **N nyje nuk janë dëgjuar me cilësimet tuaja aktuale LoRa**. Numërimi i përjashton nyjat tuaja të preferuara, nyjën tuaj dhe nyjat e dëgjuara vetëm përmes MQTT.

Banderola ofron dy veprime:

- **Mbaj** e mbyll banderolën dhe e lë çdo nyjë në vend. Aplikacioni e mban mend zgjedhjen për secilën nga ato nyje, kështu që banderola kthehet vetëm për nyjat që nuk i keni mbajtur. Një nyjë e mbajtur që nyja juaj e dëgjon përsëri harrohet, dhe numërohet përsëri pas një ndryshimi të mëvonshëm cilësimesh.
- **Hiq** kërkon konfirmim, pastaj fshin çdo nyjë që numëron banderola.

**Hiq** është fshirje masive dhe nuk ka anulim, ndaj përdorni **Mbaj** nëse prisni të ktheheni te cilësimet e vjetra. Nyjat e hequra shfaqen sërish nëse nyja juaj i dëgjon përsëri.

Filtri **Fshih nyjat e pa dëgjuara** bën të njëjtën fshehje pa fshirë asgjë.

### Opsionet e renditjes

| Renditja | Përshkrimi |
|------|-------------|
| **Dëgjuar për herë të fundit** | Fillimisht nyjat e dëgjuara më së fundmi |
| **A-Z** | Renditur sipas emrit të gjatë të nyjës |
| **Distanca** | Fillimisht nyjat më të afërta (kërkon ndarjen e pozicionit) |
| **Hop-et larg** | Fillimisht më pak hop-e përcjelljeje |
| **Kanali** | Grupuar sipas indeksit të kanalit |
| **Përmes MQTT** | Grupuar sipas MQTT kundrejt asaj të dëgjuar nga nyja |
| **Përmes të preferuarave** (parazgjedhur) | Fillimisht nyjat e preferuara, pastaj pjesa tjetër |

## Nyjat sipas hop-it

Prekni ikonën e histogramit të hop-eve në shiritin e sipërm të listës së nyjave për të hapur **Nyjat sipas hop-it**, një grafik shtyllor me sa nyje ka në çdo distancë hop-i (0 = e drejtpërdrejtë, 1 = një përcjellës larg, e kështu me radhë). Filtroni grafikun sipas dritares së dëgjimit të fundit — **Të gjitha**, **1 orë**, **8 orë** ose **24 orë** — për të krahasuar orën e fundit me një periudhë më të gjatë, dhe për të vlerësuar sa e zënë dhe e shpërndarë është rrjeti juaj lokal.

## Detajet e nyjës

Prekja e një nyjeje hap pamjen e detajeve me informacion të plotë. Shih [Metrikat e nyjës](node-metrics) për detaje të plota mbi metrikat dhe telemetrinë.

Cilësia e sinjalit vlerësohet sipas preset-it tuaj të modemit. I njëjti SNR mund të jetë i mirë në një preset me rreze të gjatë dhe i dobët në një më të shpejtë. Ngjyrat e SNR të traceroute dhe të informacionit të fqinjëve përdorin po ashtu atë preset. Teksti RSSI ka ngjyrat e veta të fuqisë; ai ndikon në vlerësimin e cilësisë vetëm kur është e disponueshme edhe një lexim i nivelit të zhurmës.

Kartela e Detajeve mban emrin e shkurtër të nyjës, rolin, mesazhin e statusit, ID-të, kohën e fundit të dëgjimit, hop-et larg, kohën e punës, SNR dhe RSSI, transportin me të cilin u dëgjua për herë të fundit, gjendjen e tij të **Sigurisë**, dhe çelësin e tij publik:

![Seksioni i detajeve të nyjës](../../assets/screenshots/nodes_detail_section.png)

Treguesit e brendshëm të statusit tregojnë metrikat kryesore në një shikim:

| Treguesi | Pamja e ekranit |
|-----------|------------|
| Cilësia e sinjalit | ![Sinjali](../../assets/screenshots/nodes_signal_info.png) |
| Niveli i baterisë | ![Bateria](../../assets/screenshots/nodes_battery_info.png) |
| Numri i hop-eve | ![Hop-et](../../assets/screenshots/nodes_hops_info.png) |
| Dëgjuar për herë të fundit | ![Dëgjuar për herë të fundit](../../assets/screenshots/nodes_last_heard.png) |
| Distanca | ![Distanca](../../assets/screenshots/nodes_distance_info.png) |

### Gjendja e mbështetjes së harduerit

Kur harduer i një nyjeje njihet, detajet emërtojnë pajisjen dhe shënojnë gjendjen e mbështetjes së saj, e marrë nga regjistri i pajisjeve të projektit origjinal, jo nga aplikacioni:

| Shenja | Kuptimi |
| --- | --- |
| Rozetë (jeshile) | **E mbështetur** — harduer që projekti origjinal e mbështet aktivisht |
| Çelës (blu qielli) | **Harduer i prodhuesit të pavarur** — ndërtuar dhe testuar nga një prodhues i pavarur, i shfaqur si shkallë e veçantë, edhe nëse projekti e ka promovuar apo jo ende |
| I paverifikuar (e kuqe) | **E mbështetur nga komuniteti** — harduer që projekti nuk e mbështet aktivisht, përfshi pllakat e vjetra |

Etiketa shoqëron gjithmonë shenjën, kështu që gjendja nuk përcillet kurrë vetëm me ngjyrë.

### Modeli 3D i pajisjes

Kur programi i flashimit në web të Meshtastic ka një model 3D të harduerit të nyjës, imazhi i pajisjes te ekrani i detajeve mban një shenjë 3D. Prekeni për ta hapur modelin në ekran të plotë, ku një tërheqje e rrotullon. Në versionet Google Play, **Shiko në hapësirën tënde** e vendos modelin mbi një sipërfaqe reale, me madhësi reale, përmes ARCore, dhe në Android 10 e më lart butoni i shutër-it e ruan pamjen në Pictures/MT_SW. Versionet FOSS dhe ato për kompjuter e shfaqin modelin pa pamjen AR.

Modeli mund të rrotullohet edhe në shfletues dhe në iPhone e iPad, po ashtu pa pamjen AR.

Butoni me banane (**Banane për shkallë**) vendos një banane me madhësi reale pranë pajisjes, në shfaqësin e modelit dhe në pamjen AR. Banania është 185 mm (7.3 in) e lartë, kështu që tregon sa e madhe është pajisja. Është i fikur sa herë hapni modelin.

### Lidhjet e pajisjes («Dua një»)

Kur harduer i një nyjeje njihet, pamja e detajeve tregon një seksion të palosshëm **«Dua një»** me lidhje për vende ku mund ta blini ose të mësoni më shumë për atë pajisje: faqen e produktit të prodhuesit, variantet e produktit dhe shitjet në tregje rajonale (si AliExpress, Amazon dhe shitës të mbështetur), të filtruara sipas vendit tuaj. Çdo lidhje hapet përmes shërbimit të ridrejtimit `msh.to`. Pajisjet pa lidhje përkatëse nuk e shfaqin seksionin.

Një drejtori e plotë, e shfletueshme, e të gjitha lidhjeve gjendet gjithashtu te **Cilësimet → Lidhjet e pajisjes**. Ky zë fshihet ndërsa keni hapur cilësimet për një nyjë të largët.

Disa nga këto janë lidhje afiliimi. Të dy vendet e thonë këtë mbi lidhjet: lidhjet e produkteve mund të jenë lidhje afiliimi, dhe blerjet mund t'i sjellin Meshtastic një komision.

### Shell i largët

**Hap terminalin**, në kartelën **Administrimi** të nyjës, hap një shell në një nyjë Linux që përdor `meshtasticd` 2.8.2 ose më të ri, e transportuar përmes rrjetit. Nyja e pranon vetëm nga një nyjë, çelësi publik i së cilës është në listën e saj **Siguria → Çelësi admin**, e njëjta listë që përdor administrimi nga larg. Shell-i është i fikur përveç nëse operatori i nyjës e ndez, me `DMShell: true` nën `Security` në `config.yaml`-in e saj. Aplikacioni e nis fillimisht atë seancë admin nëse nuk ka një, dhe titulli i kartelës tregon nëse është aktive. Rreshti mund të shfaqet në çdo nyjë `meshtasticd` përpara se aplikacioni të njohë versionin e firmware-it; një nyjë më e vjetër e refuzon shell-in kur hapet. Terminali zë të gjithë dritaren. Nëse nyja nuk përgjigjet kurrë, ekrani e thotë këtë pas një minute; një nyjë me shell-in të fikur nuk përgjigjet fare.

Rrjeti përcjell disa qindra bajt në sekondë, dhe terminali është ndërtuar rreth kësaj:

- Pasi nyja ka eko-n e karakterit të parë të një rreshti, ajo që shkruani shfaqet **e nënvizuar** te kursori, derisa nyja ta kthejë me eko. Te një kërkesë që nuk bën eko, si një fjalëkalim, asgjë që shkruani nuk shfaqet; në modalitetin e rreshtit, kutia e komandës e fsheh tekstin e vet dhe e mban jashtë historikut.
- Nën-titulli tregon kohën e matur të udhëtimit në të dy drejtimet. Kur nyja ndalon së përgjigjuri, një rresht në krye të terminalit thotë sa kohë ka kaluar që kur është dëgjuar për herë të fundit.
- Dy rreshtat e tasteve shtesë japin **ESC**, **TAB**, shigjetat, **HOME**, **END**, **PGUP** dhe **PGDN**. **CTRL** dhe **ALT** janë të ngulitur: prekeni një herë për ta aplikuar te tasti tjetër, dy herë për t'i kyçur, një herë të tretë për t'i lëshuar. **CTRL** e pastaj **c** ndërpret një komandë që po ekzekutohet. Ctrl dhe Alt e një tastiere fizike funksionojnë si zakonisht.
- **Modaliteti i rreshtit**, te menuja **⋮**, ju jep një kuti komande: çdo komandë dërgohet në një transmetim të vetëm, **↑** dhe **↓** rikthejnë komandat e mëparshme pa pyetur nyjën, dhe çipat ofrojnë komanda të zakonshme për një host `meshtasticd`. Është mënyra më e lirë për të përdorur shell-in në një rrjet të zënë.
- Menuja **⋮** gjithashtu ngjit nga kujtesa e fragmenteve dhe ndryshon madhësinë e tekstit.

Ngjyrat, rreshtat e progresit dhe `clear` shfaqen si në një terminal kompjuteri. Programet me ekran të plotë si `vi` ose `top` e rivizatojnë të gjithë ekranin për çdo tast, gjë që rrjeti nuk e mbart, kështu që terminali shfaq një njoftim në vend të kësaj.

## Kur nuk shfaqen nyje

Lista mbetet bosh derisa nyja juaj të dëgjojë një nyje tjetër.

- **Nuk është e lidhur asnjë pajisje** — aplikacioni nuk është i lidhur me një nyjë. Shih [Lidhjet](connections).
- **Po kërkohen nyje** — nyja është e lidhur dhe duke dëgjuar, por ende nuk ka mbërritur asgjë. Kontrolloni që rajoni dhe preset-i i modemit të përputhen me rrjetin përreth jush, dhe lëreni të ndezur **Përfshi të panjohurat**, që një nyjë që ende nuk ka dërguar emrin e vet të shfaqet. Shih [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user).
- Një nyjë që prisni mungon — kontrolloni ndërrimet e filtrit. **Shfaq vetëm nyjat e drejtpërdrejta**, **Përjashto MQTT** dhe **Përjashto infrastrukturën** secila fsheh një kategori të tërë nyjash.

## Tema të lidhura

- [Metrikat e nyjës](node-metrics) — panele të detajuara telemetrie për çdo nyjë
- [Mesazhet dhe kanalet](messages-and-channels) — dërgoni një mesazh të drejtpërdrejtë te një nyjë
- [Harta dhe pikat e referimit](map-and-waypoints) — shihni pozicionet e nyjave gjeografikisht
- [Zbulimi lokal i rrjetit](discovery) — traceroute dhe informacioni i fqinjëve për eksplorimin e topologjisë
- [Matësi i sinjalit](signal-meter) — kuptoni çfarë do të thonë shiritat e sinjalit
