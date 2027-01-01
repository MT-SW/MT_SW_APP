---
title: Lidhjet
parent: Udhëzuesi i përdoruesit
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Lidhjet

MT_SW mbështet disa mënyra transporti për të komunikuar mes telefonit ose kompjuterit tuaj dhe një nyjeje.

## Bluetooth (BLE)

Bluetooth Low Energy është mënyra e parazgjedhur dhe më e zakonshme e lidhjes në Android.

### Çiftimi i një pajisjeje

1. Ndizni nyjen tuaj. Shumica e nyjeve transmetojnë përmes Bluetooth sapo nisen, prandaj nuk ka modalitet çiftimi që duhet hyrë në të. Nyjet me ekran me ngjyra dalin nga fabrika me Bluetooth të fikur, prandaj së pari e ndizni nga menyja e vetë nyjes në ekran.
2. Hapni aplikacionin dhe shkoni te skeda **Lidh**.
3. Prekni **Kërko pajisje Bluetooth**. Nyjet e mesh afër shfaqen në listë.
4. Zgjidhni nyjen tuaj nga lista.
5. Android ju kërkon ta çiftoni. Nëse nyja juaj ka ekran, ai shfaq një PIN gjashtëshifror. Shkruajeni atë në dritaren e Android. Nëse nyja juaj nuk ka ekran, PIN-i është `123456`.

![Kërkimi i pajisjeve Bluetooth, me një nyje të gjetur në listë](../../assets/screenshots/connections_bluetooth_scan.png)

### Lidhja me kod QR ose etiketë NFC

Disa nyje vijnë me një kod lidhjeje, të shtypur në etiketë ose të shfaqur në ekranin e nyjes. Skanojeni me kamerën e telefonit, ose hapni butonin lundrues në skedën **Lidh**, prekni **Skano kodin QR të lidhjes** dhe drejtojeni nga kodi. I njëjti buton pranon edhe lidhjen e ngjitur si URL. Një kod mund të vijë edhe nga një etiketë NFC: afrojeni telefonin te një etiketë që e ka formën `meshtastic://meshtastic/connections` të lidhjes, ose zgjidhni së pari nga butoni **Skano kodin NFC të lidhjes**. Aplikacioni ju pyet nëse të lidhet dhe shfaq adresën e nyjes, si dhe PIN-in e çiftimit kur kodi e ka. Prekni **Lidhu** dhe aplikacioni kopjon PIN-in dhe çifton. Deri në Android 16 aplikacioni e fut vetë PIN-in, dhe nëse Android e refuzon këtë, dritarja e çiftimit ju e kërkon në vend të tij; në Android 17 dritarja e çiftimit ju e kërkon dhe e ngjitni ju. Opsion MT_SW: nëse keni ndezur menynë e importit në shiritin e sipërm (Cilësimet, veçoritë MT_SW), e njëjta meny është butoni plus në krye të skedës **Lidh**, në vend të butonit lundrues. Në iPhone/iPad, menyja skanon me kamerë (iOS kërkon leje për kamerën) ose e merr lidhjen si URL; etiketat NFC nuk janë të disponueshme atje.

Një kod i skanuar që nuk është kod lidhjeje mesh, ose që ka një adresë që aplikacioni nuk mund ta përdorë, shfaq "Ai kod nuk është kod lidhjeje mesh." dhe nuk lidh me asgjë. Një adresë rrjeti kërkon një strehues, ndërsa një adresë USB kërkon emrin e portës. Një PIN në kod që nuk është gjashtë shifra nga 100000 deri në 999999 (pra pa zero në fillim) injorohet, dhe çiftimi e kërkon atë si zakonisht.

Për të bërë një kod lidhjeje për nyjen me të cilën jeni të lidhur, prekni **Print label** te karta e lidhjes. Ai shtyp një etiketë lidhjeje në printerin e etiketave Niimbot D110 ose B1, në të njëjtën mënyrë si [kontakti shtypet si etiketë emri](nodes#printing-a-name-tag), me emrat e nyjes pranë kodit nën një brez SCAN TO CONNECT në çdo gjatësi etikete. Rreshti i fundit tregon si lidhet skanimi (Bluetooth, Wi-Fi ose Ethernet, me "PIN" kur kodi e mban) dhe shton ID-në e nyjes aty ku përshtatet; karta e një B1 ka ID-në e nyjes në një rresht të veçantë, dhe etiketa e saj 70 mm tregon si lidhet skanimi nën emrin e shkurtër, me ID-në e nyjes në shiritin përgjatë fundit. Butoni shfaqet në një telefon Android me Bluetooth, për një nyjë të lidhur me Bluetooth ose me rrjetin; një lidhje USB nuk ka kod për ta ndarë.

> 🔒 **Siguria:** Kur nyja është e lidhur përmes Bluetooth dhe çiftohet me një PIN fiks nga 100000 deri në 999999, kodi e mban atë PIN, dhe kushdo që skanon etiketën mund të çiftohet me nyjen. Fikni **Përfshi PIN-in e çiftimit** në fletën e shtypjes për të shtypur vetëm adresën. PIN-i nuk shtypet kurrë si tekst, dhe aplikacioni nuk e cakton apo ndryshon kurrë atë. Një nyje e lidhur përmes rrjetit, ose një që çiftohet me PIN të rastësishëm ose pa PIN, merr kod pa PIN.

Për të ndryshuar mënyrën e çiftimit, ose për të ndezur Bluetooth për një nyje që del nga fabrika me të fikur, hapni **Cilësimet → Konfigurimi i pajisjes → Bluetooth**. Shihni [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user). Për më shumë informacion, shihni [Konfigurimi i Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) në meshtastic.org.

Përdorni përzgjedhësin e transportit — një rresht butonash të ndarë nën kartelën e lidhjes — për të kaluar mes transporteve Bluetooth, Rrjet dhe USB (njëri është aktiv në një kohë):

![Ekrani i lidhjeve me përzgjedhësin e transportit që shfaq Bluetooth, Rrjet dhe USB](../../assets/screenshots/connections_transport_filters.png)

Në harduer pa Bluetooth LE, përzgjedhësi e heq **Bluetooth**, dhe në harduer pa pritës USB e heq **USB**. Kur **Rrjeti** është i vetmi transport që mbetet, përzgjedhësi fshihet.

> 💡 **Këshillë:** Nëse nyja juaj nuk shfaqet, kontrolloni që të mos jetë e lidhur tashmë me një telefon tjetër, ose që të mos jetë jashtë rrezes.

Ekrani emëron çdo gjë në anën e aplikacionit që po e pengon skanimin, dhe bashkë me të zgjidhjen:

| Çfarë shihni | Çfarë do të thotë |
|---|---|
| Një kartelë që kërkon **Pajisjet pranë** | Leja nuk është dhënë. **Jep lejen** e kërkon; kur Android pushon së kërkuari, butoni bëhet **Hap cilësimet**. |
| **Bluetooth është i fikur** | Përshtatësi është i çaktivizuar — kartela hap cilësimet e Bluetooth. |
| **Skanimi Bluetooth kërkon edhe shërbimet e vendndodhjes** | Vetëm Android 11 dhe më i vjetër: leja është e dhënë, por çelësi i vendndodhjes së sistemit është i fikur. |
| Nuk ka kartelë, dhe **Nuk janë parë pajisje Bluetooth** nën titull | Asgjë në këtë anë nuk e pengon skanimin. Nyja është jashtë rrezes, e fikur, ose e lidhur diku tjetër. |

Shpjegimi gjendet në atë kartelë, jo te kontrolli i skanimit: prekja e **Kërko pajisje Bluetooth** pasi e keni refuzuar një herë, e pyet Android përsëri drejtpërdrejt.

### Gjendja e lidhjes

Ikona e skedës **Lidh** në shiritin e navigimit tregon gjendjen e lidhjes me ngjyrë:

| Ikona | Gjendja | Përshkrimi |
|------|-------|-------------|
| 🟢 | I lidhur | Lidhje aktive me nyjen. Etiketa tregon transportin në përdorim: Bluetooth, Wi-Fi ose USB |
| 🟠 | Duke u lidhur | Lidhje në vazhdim, ngarkim i konfigurimit dhe i listës së nyjeve të nyjes, ose rilidhje pas një ndërprerjeje me numërim mbrapsht deri te tentativa e radhës |
| 🔴 | I shkëputur | Pa lidhje aktive, ose aplikacioni ndaloi së provuari pas një dështimi. Prekni **Lidh** për të provuar përsëri |
| 🟡 | Pajisja fle | Një nyje me kursim energjie e ka ndërprerë lidhjen Bluetooth për të fjetur. Aplikacioni po pret që të zgjohet dhe të rilidhet, nuk dështon |

Këto janë katër gjendjet që aplikacioni i modelon. "Pajisja fle" është normale në konfigurime me kursim energjie dhe nuk kërkon veprim.

Gjatë lidhjes, një tregues shfaq gjendjen e tanishme të lidhjes — prekni **Ndalo lidhjen** për të braktisur tentativën:

![Gjendja e lidhjes](../../assets/screenshots/connections_connecting.png)

Rreshti i gjendjes emëron hapin që po zhvillohet: lidhja me pajisjen, pastaj ngarkimi i konfigurimit dhe i listës së nyjeve të saj. Një hap që zgjat më pak se gjysmë sekondë kalohet e nuk shfaqet. Pas një ndërprerjeje, numërohet mbrapsht deri te tentativa e radhës. **Në pritje për lidhje** do të thotë se një pjesë tjetër e aplikacionit po e përdor lidhjen, si një përditësim i firmuerit përmes USB; lidhja fillon kur ai të mbarojë. Kur një tentativë dështon, një rresht nën të thotë pse:

| Mesazhi | Çfarë të bëni |
|---|---|
| Pajisja nuk u gjet | Ndizni nyjen dhe afrohuni. |
| Nuk u arrit lidhja | Shkëputeni nyjen nga çdo aplikacion ose pajisje tjetër. Përndryshe, afrohuni, ose harroni nyjen te cilësimet e Bluetooth dhe çiftojeni përsëri. |
| Pajisja kërkon çiftim | Çiftoni kur pyet sistemi, me PIN-in në ekranin e nyjes, ose me PIN-in e saj fiks nëse është caktuar. |
| Pajisja e ktheu lidhjen mbrapsht | Zakonisht mungon çiftimi: provoni përsëri dhe shkruani PIN-in kur kërkohet. |
| Çiftimi dështoi | Kontrolloni PIN-in dhe çiftoni përsëri. |
| Lidhja u ndërpre | Afrohuni. Aplikacioni vazhdon të provojë. |
| Bluetooth është i fikur | Ndizeni. Në Android 11 dhe më të vjetër, mesazhi përmend edhe shërbimet e vendndodhjes, të cilat skanimi i kërkon atje. |

Teksti i gabimit të platformës shkon te regjistri i aplikacionit, jo te kartela.

Pasi të lidheni, kartela e lidhjes shfaq emrin e nyjes dhe versionin e firmware-it, fuqinë e sinjalit përmes Bluetooth, dhe presetin e modemit LoRa dhe rajonin, për shembull "Rreze e gjatë - e shpejtë · Shtetet e Bashkuara". Një nyje me cilësime modemi të personalizuara shfaq **Personalizuar** në vend të presetit. Prekni rreshtin e presetit për të hapur ekranin LoRa.

Kur nuk është zgjedhur ende asnjë nyje, kartela e lidhjes thotë **Nuk është zgjedhur pajisje**. Një panel pa asgjë për të listuar e thotë këtë nën titullin e tij, me një ndihmës:

| Paneli | Çfarë shfaq |
|---|---|
| Bluetooth | **Nuk janë parë pajisje Bluetooth**, dhe "Sigurohuni që jeni brenda rrezes së pajisjes." Nisni një skanim nga titulli. |
| Rrjeti | **Nuk janë parë pajisje rrjeti**, dhe "Sigurohuni që jeni lidhur me të njëjtin rrjet si pajisja." Shfaqet vetëm kur asgjë nuk është gjetur ende dhe **Pajisjet e fundit të rrjetit** është bosh. **Shto pajisje me dorë…** mbetet poshtë tij. |
| USB | **Nuk u zbuluan pajisje USB**, dhe "Lidhni një pajisje me kabllo USB për të dhëna për të përdorur serialin." Në shfletues, **Nuk është shtuar asnjë pajisje serike**, duke treguar te **Shto pajisje serike…**. |

### Zgjidhja e problemeve të Bluetooth

- **Nyja nuk u gjet:** Fikeni Bluetooth dhe ndizeni përsëri. Në Android 11 dhe më të vjetër, kontrolloni edhe që shërbimet e vendndodhjes të jenë të ndezura. Ato versione nuk kthejnë rezultate skanimi pa to.
- **Skanimi Bluetooth nuk mund të nisej:** Provoni përsëri, dhe nëse përsëritet, fikeni dhe ndizeni Bluetooth.
- **Lidhja ndërpritet:** Afrohuni nyjes; kontrolloni për ndërhyrje.
- **Çiftimi dështoi, ose çiftimi nuk u përfundua:** Kontrolloni që leja **Pajisjet pranë** të jetë e dhënë, pastaj çiftoni përsëri.
- **Çiftimi u refuzua:** Harroni pajisjen te cilësimet Bluetooth të Android dhe provoni përsëri.
- **Nuk u krijua një lidhje e qëndrueshme pas tentativave të përsëritura:** Aplikacioni ndaloi së provuari pas tri dorëzimeve të dështuara. Një nyje që vazhdon të dështojë këtu zakonisht përplaset gjatë rilidhjes. Fikeni dhe ndizeni nyjen, pastaj prekeni përsëri te skeda **Lidh** për të nisur një tentativë të re.

## USB serial

Lidhjet USB janë një alternativë me kabllo, e dobishme për kompjuter ose kur Bluetooth nuk është në dispozicion.

### Konfigurimi

1. Lidhni nyjen me telefonin me një kabllo USB për të dhëna. Kabllot vetëm për karikim nuk kanë kanale të dhënash, dhe një nyje me një kabllo të tillë nuk shfaqet kurrë në listë.
2. Aplikacioni kërkon leje për USB. Prekni **Lejo**.
3. Lidhja krijohet automatikisht.

> ℹ️ **Shënim:** Lidhjet USB kërkojnë mbështetje OTG në pajisjet Android.

### Zgjidhja e problemeve të USB

- **Leja USB u refuzua:** Shkëputeni nyjen dhe lidheni përsëri. Android pyet përsëri kur rilidheni.
- **Nuk ka nyje në listë:** Kontrolloni që kablloja të mbajë të dhëna, jo vetëm energji, dhe që telefoni të mbështesë OTG.

## TCP/IP (Rrjeti)

Disa nyje mesh mbështesin lidhshmëri Wi-Fi/Ethernet, duke lejuar lidhje me bazë TCP përmes rrjetit tuaj lokal. Më parë vendoseni nyjen në rrjetin tuaj. Lidhuni me të përmes Bluetooth ose USB, hapni **Cilësimet → Konfigurimi i pajisjes → Rrjeti**, dhe te **Opsionet e Wi-Fi** ndizni **WiFi aktivizuar** dhe shkruani **SSID** dhe **Fjalëkalimin**. Ekrani i Rrjetit shfaqet vetëm për nyjet me harduer që mbështet Wi-Fi ose Ethernet. Kur nyja të ketë një adresë, kthehuni dhe lidhuni me të përmes rrjetit.

### Lidhja përmes rrjetit

1. Sigurohuni që nyja të jetë në të njëjtin rrjet lokal me telefonin ose kompjuterin tuaj.
2. Te skeda **Lidh**, zgjidhni **Rrjeti** te përzgjedhësi i transportit.
3. Zgjidhni nyjen në një nga dy mënyrat:
   - **Kërko pajisje rrjeti**: ndizeni për të zbuluar automatikisht nyjet që njoftojnë veten në rrjetin lokal (mDNS / `_meshtastic._tcp`). Pajisjet e gjetura shfaqen në listë; prekni një për t'u lidhur.
   - **Shto pajisje me dorë…**: shkruani adresën IP (ose emrin e strehuesit) të nyjes dhe portën (parazgjedhur: `4403`), ose një URL `ws://` ose `wss://` për t'u arritur përmes WebSocket (më poshtë).
4. Adresat e përdorura më parë të rrjetit mbahen mend nën **Pajisjet e fundit të rrjetit** për rilidhje (prekni dhe mbani për të hequr një).

### WebSocket

Një nyje me firmware që shërben API-n e telefonit WebSocket përgjigjet te `/api/v1/ws`. Firmware-i i publikuar nuk e shërben ende. Shkruani adresën e saj si URL, për shembull `ws://192.168.1.50` ose `wss://meshtastic.local:9443`. Shtegu parazgjidhet `/api/v1/ws`, dhe porta shkruhet te URL-ja, prandaj fusha e portës nuk përdoret. Nyjet përdorin një certifikatë të vetënënshkruar që aplikacioni nuk e beson, prandaj në Android dhe kompjuter lidhuni me `ws://`.

Nëse nyja nuk ka asgjë te `/api/v1/ws`, aplikacioni thotë se firmware-i i saj nuk mbështet ende lidhjet WebSocket dhe të përditësoni firmware-in ose të lidheni përmes TCP. Nëse e refuzon lidhjen për një arsye tjetër, ose adresa ka një shteg tjetër, aplikacioni thotë të kontrolloni që shtegu të jetë `/api/v1/ws` dhe që firmware-i i nyjes ta ketë API-n WebSocket. Aplikacioni refuzon një adresë WebSocket në portën `4403`, që është API-ja TCP e nyjes, dhe atë ku skema nuk i përshtatet portës: `ws://` në `443` ose `9443`, portat ku firmware-i shërben TLS. Adresat që ndryshojnë vetëm në shkronjat e skemës ose të strehuesit, ose në një port parazgjedhur (`80` për `ws://`, `443` për `wss://`), janë e njëjta pajisje.

Zbulimi i rrjetit përdor mDNS, që funksionon vetëm kur telefoni dhe nyja janë në të njëjtën nënrrjet. Nëse telefoni nuk është fare në Wi-Fi, aplikacioni paralajmëron që një skanim rrjeti mund të mos gjejë asgjë. Në Android 17 dhe më të reja, aplikacioni ka nevojë për **lejen e rrjetit lokal** për të arritur një nyje në Wi-Fi-n tuaj, jo vetëm për ta zbuluar, prandaj shkrimi i adresës me dorë nuk e anashkalon një leje të refuzuar. Jepeni nga kartela te paneli i Rrjetit, ose nga seksioni **Lejet** i **Cilësimeve**. Një nyje me adresë publike, ose e arritur përmes VPN, nuk ka nevojë për leje.

### Kur të përdoret TCP

- Nyja është në të njëjtin rrjet lokal
- Testimi me një nyje të simuluar
- Mjedise ku Bluetooth ka probleme ndërhyrjesh

### Konfigurimi Wi-Fi për mPWRD-OS

**Cilësimet → Konfigurimi Wi-Fi për mPWRD-OS** është një mjet i veçantë dhe më i ngushtë. Ai dërgon kredencialet Wi-Fi përmes Bluetooth vetëm te pajisjet **mPWRD-OS**, duke përdorur protokollin e tyre. Nuk konfiguron Wi-Fi në një nyje të zakonshme mesh. Është i disponueshëm në Android, kompjuter dhe web.

1. Hapni ekranin dhe prisni derisa aplikacioni të kërkojë përmes Bluetooth, pastaj prekni pajisjen tuaj në listë. Çdo rresht shfaq emrin e pajisjes dhe fuqinë e sinjalit, dhe adresën e saj Bluetooth aty ku platforma e raporton një (Android, dhe kompjuteri në Linux). Në macOS, iOS dhe në shfletues platforma e fsheh adresën, prandaj zgjidhni sipas emrit. Prekni **Kërko përsëri** nëse pajisja nuk është në listë. Në shfletues, **Zgjidh pajisjen** hap listën e vetë shfletuesit.
2. Një lidhje që emëron një pajisje me adresë shfaq fillimisht atë adresë dhe butonat **Lidhu** dhe **Anulo**. Krahasoni adresën me atë në pajisje, pastaj prekni **Lidhu**. Aty ku platforma nuk raporton adresa, lidhja nuk mund të përdoret: ekrani e thotë këtë dhe ju zgjidhni vetë pajisjen.
3. Prekni **Kërko rrjete**, pastaj zgjidhni një rrjet nga **Rrjetet e disponueshme**, ose ndizni **Rrjet i fshehur** dhe shkruani emrin te **Emri i rrjetit (SSID)**.
4. Shkruani **Fjalëkalimin** dhe prekni **Zbato**.
Kur pajisja hyn në rrjet, ekrani shfaq **Pajisja u lidh** me **Adresën IP** të saj (**IP nuk është e disponueshme** kur nuk e ka raportuar), dhe një kartelë **Plotëso konfigurimin e pajisjes** me hyrjen e parazgjedhur dhe butonin **Hap klientin SSH**. Hyni përmes SSH për të ndryshuar emrin dhe fjalëkalimin e parazgjedhur.

Nëse skanimi raporton **Nuk u gjetën rrjete** ose dështon krejtësisht, afrojeni telefonin pajisjes dhe skanoni përsëri. Nëse del **Konfigurimi Wi-Fi nuk u zbatua**, kontrolloni fjalëkalimin dhe provoni përsëri.

## Pas lidhjes së parë

Të jesh i lidhur nuk do të thotë të jesh në gjendje të transmetosh.

Një nyje del nga fabrika pa rajon LoRa të caktuar, dhe nuk transmeton derisa ta caktoni një. Herën e parë që lidhni një nyje të tillë, aplikacioni hap një konfigurim të udhëzuar, dhe skeda **Lidh** shfaq një kartelë **Caktoni rajonin tuaj** që e hap sërish. Konfigurimi hapet me një hyrje (**Tjetër**, ose **Jo tani** për të dalë) dhe ju çon përmes katër zgjedhjeve para një përmbledhjeje:

1. **Rajoni.** Kërkoni në listë rajonin ku jeni. Aplikacioni sugjeron atë që përputhet me cilësimet tuaja të gjuhës dhe rajonit; konfirmojeni ose zgjidhni një tjetër. **Tjetër** mbetet e padisponueshme derisa të zgjidhet një rajon.
2. **Preseti.** Presetit i modemit cakton rrezen dhe shpejtësinë e mesh-it, dhe të gjithë në një mesh përdorin të njëjtin. **Ruaj** shkruan rajonin dhe presetin së bashku. Në firmware më të vjetër se 2.8, nyja rinisët pas ruajtjes, dhe konfigurimi vazhdon kur rilidhet.
3. **Emri.** Shkruani emrat që të tjerët i shohin në listat e nyjeve dhe në hartat e tyre. Në firmware që e ofron, faqja ka edhe një **Mesazh statusi**. **Ruaj** shkruan emrat, dhe **Kalo** kalon tutje pa ruajtur. Operatorët e licencuar e kalojnë këtë faqe.
4. **Mesh-et afër.** Te një nyje me modulin [Mesh Beacon](discovery#beacon-i-i-rrjetit-mesh), ndizni **Dëgjo sinjalet** për të mbajtur ftesat nga mesh-et afër, pastaj prekni **Bashkohu** ose **Shto kanal** te një prej atyre që keni dëgjuar.

Konfigurimi shkruan vetëm te nyja me të cilën jeni lidhur, dhe vetëm për aq sa lidhja mbahet. Nëse e mbyllni konfigurimin, aplikacioni nuk e hap sërish për atë nyje vetë. Pasi të caktohet rajoni, kartela nuk shfaqet më. Ekrani i **Cilësimeve** ka një rresht për nyjen tuaj që thotë **Konfiguro pajisjen** derisa të caktohet rajoni, dhe **Ndrysho cilësimet e pajisjes** pas tij.

Pasi të caktohet rajoni, skeda gjithashtu ju paralajmëron nëse nyja është vetëm për marrje: një kartelë **Transmetimi është çaktivizuar**, me tekstin "Kjo pajisje mund të marrë, por nuk do të dërgojë asgjë përmes LoRa." Prekeni për të hapur ekranin LoRa dhe për të ndezur sërish **Transmetimi aktivizuar**. Një rajon i paarritur e ndalon tashmë nyjen që të transmetojë, prandaj aplikacioni e emëron atë të parën dhe e mban kartelën e transmetimit mbrapa derisa të caktoni një rajon.

Këto kartela shfaqen vetëm për nyjen me të cilën jeni lidhur kur ajo nuk është në modalitetin e menaxhuar dhe cilësimet e saj janë të shkrueshme.

Për më shumë informacion, shihni [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user#konfigurimi-lora).

### Modaliteti transparent

Një nyje në modalitet transparent shërben si radio për një program tjetër, si meshtasticd. Ajo i kalon kornizat e papërpunuara LoRa atij programi dhe nuk bën asgjë tjetër, prandaj mesazhet, pozicionet, përditësimet e nyjeve dhe administrimi nga largësia nuk funksionojnë nga aplikacioni.

Kur lidheni me një nyje që ka modalitetin transparent të ndezur, aplikacioni shfaq një njoftim me dy zgjedhje:

- **Fike** e çaktivizon modalitetin transparent dhe lë çdo cilësim tjetër LoRa siç ishte. Kjo ndalon çdo host që e përdor nyjen si radion e vet. Aplikacioni raporton sukses kur nyja konfirmon se cilësimi është çaktivizuar. Nëse nyja akoma raporton se është i ndezur, ose nuk përgjigjet, njoftimi e thotë këtë dhe ofron **Provo përsëri**.
- **Lëre të ndezur** e mbyll njoftimin. Një kartelë **Modaliteti transparent është i ndezur** qëndron në skedën **Lidhjet** gjatë gjithë lidhjes; prekeni për ta hapur sërish njoftimin. Njoftimi kthehet edhe herën tjetër që lidheni me nyjen.

Ndërsa modaliteti transparent është i ndezur, redaktuesi i mesazheve zëvendësohet nga një rresht që thotë se dërgimi është i çaktivizuar, dhe ri-dërgimi ose një reagim refuzohet me të njëjtën arsye. Një përgjigje e shkruar në një njoftim mesazhi refuzohet gjithashtu, dhe një njoftim thotë pse.

Mund ta ndryshoni cilësimin edhe te **Cilësimet → LoRa**, në kartelën **Të avancuara**, për nyjen me të cilën jeni lidhur. Fikja e tij atje konfirmohet në të njëjtën mënyrë: njoftimi e lexon cilësimin përsëri dhe raporton rezultatin. Ndezja gjithashtu konfirmohet: ruajtja përfundon kur nyja raporton se modaliteti transparent është i ndezur. Firmware-i që nuk e mbështet modalitetin transparent e injoron cilësimin, dhe ruajtja atëherë e thotë këtë.

Zëvendësimi i kanaleve nga një lidhje ose kod QR, ose importimi i një skedari konfigurimi, e lë modalitetin transparent ashtu siç është në nyjë.

## Njoftimet adaptive

Në Android 16 dhe më të reja, **Cilësimet** kanë një rresht **Njoftimet adaptive** menjëherë mbi seksionin e informacionit (pranë menaxhimit të njoftimeve të aplikacionit). Ai vendos një gjë që zgjidhni në shiritin e statusit dhe në njoftimin e shërbimit:

- **Statusi i mesh-it:** çdo gjë për nyjen tuaj — lidhjen, sa nyje janë në linjë, mesazhet e palexuara, baterinë, kohën e punës, ngarkesën e kanalit dhe kohën e transmetimit, trafikun (të dërguara, të marra, të dëmtuara, të dyfishta, të përcjella), nivelin e zhurmës dhe ngarkesën e harduerit: procesorin (CPU), RAM, flash, PSRAM dhe fuqinë e sinjalit Wi-Fi (çfarëdo që raporton nyja). Shiriti i statusit shfaq nyjet në linjë, si `5/12`.
- **Ndiq një nyje:** baterinë, sinjalin, rolin, ngarkesën dhe kohën e transmetimit të nyjes së zgjedhur, trafikun dhe ngarkesën e procesorit dhe të memories (çfarë dërgoi për herë të fundit ajo nyje), kur u dëgjua për herë të fundit, kërcimet e saj dhe largësinë nga nyja juaj. Shiriti i statusit shfaq baterinë e saj, ose sa kohë më parë u dëgjua kur nuk raporton baterinë. Zgjidhni nyjen nga një listë me të preferuarat e para, pastaj ajo që u dëgjua më së fundi, ose kërkojeni me emër.

Prekni rreshtin për të nisur një mënyrë, për të kaluar tek tjetra, ose për ta ndalur. Vetëm një mënyrë punon në një kohë, dhe është e çaktivizuar derisa ta nisni ju. Te detajet e një nyjeje, **Ndiq në njoftimet adaptive** e fillon ndjekjen e asaj nyjeje drejtpërdrejt.

Ndërsa një mënyrë punon, rreshti thotë çfarë shfaq dhe ka një buton **Ndalo**, ndërsa vetë njoftimi i shërbimit ka një veprim **Ndalo njoftimet adaptive**. Secili prej tyre e mbyll dhe e lë pajisjen të lidhur; njoftimi kthehet te gjendja e tij e zakonshme e lidhjes dhe statistikat e mesh-it.

Një lidhje e ndërprerë e mban mënyrën në punë dhe shfaq gjendjen e lidhjes deri sa nyja të kthehet. Shkëputja, ndërrimi i nyjeve, ose fshirja ose injorimi i nyjes së ndjekur e ndalon atë. Nëse rreshti thotë se njoftimet adaptive janë çaktivizuar për aplikacionin, Android e shfaq si njoftim të zakonshëm derisa t'i lejoni në cilësimet e sistemit.

## Sjellja e rilidhjes

Aplikacioni rilidhet me nyjen e fundit të zgjedhur në nisje. Mund të ndërroni transportet nga skeda **Lidh** në çdo kohë.

Një nyje shërben një lidhje WebSocket në një kohë. Kur një aplikacion tjetër e merr ("Një aplikacion tjetër mori lidhjen WebSocket të kësaj pajisjeje"), ose nyja e mbyll përmes një mesazhi shumë të madh, aplikacioni nuk rilidhet vetë, edhe kur rrjeti kthehet. Lidhuni sërish nga skeda **Lidh** për ta marrë përsëri.

Për t'u shkëputur, prekni butonin e shkëputjes te skeda **Lidh**:

![Shkëputja nga nyja](../../assets/screenshots/connections_disconnect.png)

## Kartela e cilësimeve të shpejta

Në Android mund të shtoni një kartelë **MT_SW_APP** te Cilësimet e shpejta: tërhiqni poshtë kartelën e njoftimeve, prekni butonin e redaktimit (laps), dhe tërhiqeni kartelën në vend.

- **I lidhur** - kartela është e ndezur dhe shfaq emrin e shkurtër të nyjes tuaj. Prekeni për t'u shkëputur, njëlloj si butoni i shkëputjes te skeda **Lidh**.
- **Duke u lidhur** - kartela është e ndezur dhe thotë "Duke u lidhur". Prekeni për ta anuluar.
- **I shkëputur** ose **Pajisja fle** - kartela është e fikur. Prekeni për t'u rilidhur me nyjen që zgjodhët së fundi.
- **Nuk është zgjedhur pajisje** - prekni kartelën për të hapur skedën **Lidh** dhe zgjidhni një nyje.

Shkëputja harron nyjen e zgjedhur, prandaj pas një shkëputjeje kartela hap skedën **Lidh**. Nëse Android nuk e lejon aplikacionin të rilidhet në sfond, kartela hap aplikacionin, dhe lidhja nis që andej. Në një telefon të kyçur, kartela ju kërkon të zhbllokoni më parë.

## Lidhjet në kompjuter

Në kompjuter (Linux/macOS/Windows), aplikacioni mbështet:
- **Bluetooth (BLE)** — përmes bibliotekës Kable; punon në macOS, Linux dhe Windows
- **USB Serial** — lidhja kryesore me kabllo
- **TCP/IP** — për nyje të lidhura me rrjetin, ose [WebSocket](#websocket) me një URL `ws://`

Shihni [Aplikacioni për kompjuter](desktop) për detajet e secilës platformë dhe shkurtoret e tastierës.

## Lidhjet në web

Aplikacioni web arrin një pajisje përmes API-ve të vetë shfletuesit për Bluetooth dhe serial, dhe përmes [WebSocket](#websocket) në rrjet, prandaj ajo që ofron varet nga shfletuesi:

| Transporti | Punon në |
|---|---|
| Bluetooth | Chrome, Edge dhe Opera në Windows, macOS, ChromeOS dhe Android. Chrome në Linux ka nevojë për `chrome://flags/#enable-experimental-web-platform-features`. |
| USB serial | Chrome, Edge dhe Opera në kompjuter. |
| Rrjeti | Çdo shfletues, te një nyje që shërben API-n e telefonit WebSocket. Një shfletues nuk mund ta hapë lidhjen TCP në portën `4403`. |

Përzgjedhësi shfaq vetëm transportet që ka ky shfletues, dhe një kartelë thotë çfarë mungon dhe cilët shfletues e kanë. Firefox dhe Safari nuk kanë as Bluetooth as serial, prandaj ofrojnë vetëm **Rrjetin**.

- **Bluetooth:** **Kërko pajisje Bluetooth** hap zgjedhësin e pajisjeve të shfletuesit. Zgjedhja e një nyje atje është përzgjedhja, dhe aplikacioni lidhet menjëherë. Një nyje që ka nevojë për çiftim e bën sistemin të kërkojë PIN-in e saj, atë në ekranin e nyjes ose PIN-in e saj fiks.
- **USB serial:** shfletuesi liston vetëm portat që i keni lejuar këtij sajti të përdorë, prandaj një nyje e lidhur nuk shfaqet vetë. **Shto pajisje serike…** hap zgjedhësin e portave të shfletuesit, të filtruar në çipat dhe pllakat serike USB që përdorin nyjet mesh, dhe lidhet me portën që zgjidhni. **Shfaq të gjitha portat serike…** e hap pa filtër. Një pllakë e njohur shfaqet me emër, si RAK4631, dhe portat e tjera me çipin ose ID-në USB.
- **Rrjeti:** **Shto pajisje me dorë…** merr një URL `ws://` ose `wss://`, ose vetëm një strehues. Një strehues i thjeshtë në portën `443` ose `9443`, portat ku firmware-i shërben TLS, lidhet me `wss://`, dhe në portën `80` me `ws://`; në çdo port tjetër përdor `wss://` kur faqja vetë është hapur me `https://`, dhe `ws://` përndryshe. Në meshtasticd përdorni portën `9443`: `HTTPPort` i tij i thjeshtë dëgjon vetëm te vetë nyja, përveç nëse është caktuar `HTTPBindAll`. Një adresë IPv6 vendoset në kllapa, si `[fd00::1]`. Në shfletues nuk ka skanim rrjeti. Një adresë `wss://` kërkon që certifikata e nyjes të pranohet më parë: hapni te një skedë `https://` dhe adresën e nyjes me portën, si `https://192.168.1.50:9443`, dhe pranoni paralajmërimin. Chrome kërkon leje për qasje në rrjetin lokal herën e parë që një faqe e hapur me `https://` arrin një nyje; disa shfletues bllokojnë një adresë `ws://` nga një faqe e tillë, prandaj përdorni `wss://` atje. Shfletuesi nuk i thotë faqes pse dështoi një WebSocket, prandaj mesazhi i aplikacionit liston çfarë të kontrolloni për adresën që provoi.

## Tema të lidhura

- [Fillimi](onboarding) — konfigurimi i parë dhe lejet
- [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) — Bluetooth, rajoni dhe konfigurimi i rrjetit
- [Mesazhet dhe kanalet](messages-and-channels) — dërgoni mesazhin tuaj të parë sapo nyja të jetë e lidhur
- [Nyjet](nodes) — shihni kush tjetër është në mesh-in tuaj
- [Aplikacioni për kompjuter](desktop) — detajet e lidhjes specifike për kompjuter
- [Pajisjet e mbështetura](https://meshtastic.org/docs/hardware/devices) — lista e plotë e nyjeve të përputhshme në meshtastic.org
