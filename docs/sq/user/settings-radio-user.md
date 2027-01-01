---
title: Cilësimet — Pajisja dhe përdoruesi
parent: Udhëzuesi i përdoruesit
nav_order: 7
last_updated: 2026-12-18
description: Konfiguroni harduerin e nyjës, preset-et LoRa, profilin e përdoruesit, ndarjen e pozicionit, menaxhimin e energjisë dhe sigurinë.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Cilësimet — Pajisja dhe përdoruesi

Konfiguroni identitetin e përdoruesit të nyjës suaj, rajonin dhe parametrat LoRa, sjelljen e pozicionit dhe të energjisë, lidhjen e rrjetit dhe Bluetooth, dhe cilësimet e sigurisë.

## Si funksionojnë këto ekrane

Gjithçka këtu gjendet te ekrani **Cilësimet**. **Përdoruesi**, **LoRa**, **Kanalet** dhe **Siguria** listohen aty drejtpërdrejt, nën **Konfigurimin**. **Pajisja**, **Pozicioni**, **Energjia**, **Rrjeti**, **Ekrani** dhe **Bluetooth** janë një nivel më poshtë, nën **Cilësimet → Konfigurimi i pajisjes**. **Rrjeti** shfaqet vetëm te nyjat me Wi-Fi ose Ethernet, dhe **Bluetooth** vetëm te nyjat me Bluetooth.

Fusha **Kërko në cilësime** në krye të ekranit **Cilësimet** gjen një cilësim sipas emrit, përshkrimit, ose një termi të lidhur si *ttl* për **Kufirin e hop-eve**. Zgjedhja e një rezultati hap ekranin që e mban cilësimin, e lëviz te ai dhe e thekson për një çast. Ndërsa administroni një nyjë të largët, rezultatet nuk përfshijnë cilësimet e vetë aplikacionit në këtë telefon.

Pa asnjë nyjë të lidhur, ekranet hapen gjithsesi dhe shfaqin cilësimet e lexuara për herë të fundit nga nyja juaj, nën rreshtin *Lidheni një pajisje për të ndryshuar këto cilësime.* Kontrollet mbeten joaktive derisa të lidhet një nyjë.

Cilësimet përdorin kontrollet standarde të preferencave — lista zbritëse, ndërrues dhe rrëshqitës:

| Kontrolli | Pamja e ekranit |
|---------|------------|
| Listë zbritëse | ![Një cilësim me listë zbritëse, i hapur për të shfaqur listën e opsioneve](../../assets/screenshots/settings_dropdown.png) |
| Ndërrues | ![Një cilësim ndërrues në pozicionin e ndezur](../../assets/screenshots/settings_switch.png) |
| Rrëshqitës | ![Një cilësim me rrëshqitës, me vlerën e tij numerike të tanishme të shfaqur](../../assets/screenshots/settings_slider.png) |

## Cilësimet e përdoruesit

### Profili i përdoruesit

Te **Cilësimet → Përdoruesi**. Ekrani shfaq edhe **ID-në e nyjës** dhe **Modelin e harduerit**, vetëm për lexim.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Radioamator i licencuar (Ham) | Ndezeni nëse keni licencë radioamatoriale. Ndezja kalon përmes një dritareje konfirmimi, sepse mënyra e licencuar heq çelësat e enkriptimit të kanalit dhe i dërgon të gjithë trafikun si tekst të pa enkriptuar. Në firmware që nënshkruan paketat, përmbledhja shton që një NodeInfo i nënshkruar lidh thirrjen tuaj me çelësin e nyjës, pa vërtetuar se e keni licencën, dhe që nënshkrimi zbulon ndryshimet, por nuk e bën trafikun privat dhe nuk ndalon riprodhimin. Në nyjën tuaj, pastaj e ri-emërton **Emrin e gjatë** si **Thirrja** (deri në 7 karaktere) dhe shton një **Emër të gjatë** të veçantë, opsional, që i bashkëngjitet thirrjes. Përmes administrimit nga larg fusha mbetet **Emri i gjatë** | Të fikur |
| Emri i gjatë | Emri që transmeton nyja juaj. Deri në 24 bajt në firmware 2.8 ose më të ri, dhe 39 në firmware më të vjetër. Për të riemëruar një nyjë tjetër vetëm në këtë pajisje, shih [Emrat e shfaqjes](nodes#emrat-e-shfaqjes) | Vendoset nga firmware-i |
| Emri i shkurtër | Deri në katër karaktere | Vendoset nga firmware-i |
| Mesazhi i statusit | Një status i shkurtër, publik, me tekst të lirë që nyjat e tjera e shfaqin së bashku me nyjën tuaj, deri në 80 bajt, pastrohet me **✕** në fushë. Nyja e transmeton në rrjet kur e ndryshoni dhe përsëri çdo 12 orë. Kërkon firmware 2.7.20 ose më të ri, dhe mungon ndryshe | Bosh |
| Jo i dërgueshëm | E shënon nyjën si të pamonitoruar ose infrastrukturë, një që askush nuk duhet të provojë t'i dërgojë mesazh. Ky aplikacion e shfaq me një ikonë në listën e nyjave. Për ta ndryshuar nevojitet firmware 2.6.9 ose më i ri | Të fikur |

### Zbatimi i ndryshimeve

Footer-i shfaqet sapo ndryshoni diçka. **Hiq ndryshimin** e hedh poshtë ndryshimin, dhe butoni tjetër e shkruan në nyjë: shkruhet **Ruaj dhe rinis** në ekranet që firmware-i i zbaton me rinisje — Pozicioni, Rrjeti, Bluetooth, Siguria dhe shumica e ekraneve të moduleve — dhe **Ruaj** kudo tjetër.

Mesazhi i statusit ruhet me të njëjtin **Ruaj**, por nuk e rinis kurrë nyjën — dhe, si gjithë ky ekran, mund të ndryshohet edhe në një nyjë të largët që administroni. Për nyjën tuaj ekziston një shkurtore, ndërsa është e lidhur: mbajeni shtypur nyjën tuaj në [listën e nyjave](nodes.md) dhe zgjidhni **Përditëso statusin**. Firmware-i më i vjetër dhe një nyjë e shkëputur nuk kanë shkurtore — fusha vetë është ende rruga për të hyrë.

## Konfigurimi i pajisjes

Te **Cilësimet → Konfigurimi i pajisjes → Pajisja**. Këto cilësime caktojnë rolin e nyjës në rrjet dhe sjelljen e saj lokale të harduerit.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| GPIO i butonit / GPIO i zummerit | Të avancuara: cilave pin-e janë të lidhura butoni i përdoruesit dhe zummeri PWM | 0 (parazgjedhja e pllakës) |
| Roli i pajisjes | Sjellja e nyjës: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker**, ose **Lost and Found**. Përshkrimi i rolit të zgjedhur shfaqet nën fushë. Zgjedhja e **Router** ose **Router Late** hap një dritare ku konfirmoni që keni lexuar udhëzimet për rolin e pajisjes, përpara se të aktivizohet **Prano** | Client |
| Çaktivizo pulsimin e LED-it | Kontrollon LED-in e statusit që pulson. Pavarësisht nga etiketa, ndërruesi është i ndezur kur LED-i pulson | Të ndezur (LED pulson) |
| Prekja e dyfishtë si buton | Trajton një prekje të dyfishtë në një akcelerometër të mbështetur si shtypje butoni | Të fikur |
| Intervali i transmetimit të informacionit të nyjës | Sa shpesh nyja e njofton veten përsëri. Listë zbritëse me intervale fikse: **Pa caktuar**, pastaj 3 deri në 72 orë | 3 orë |
| Mënyra e ritransmetimit | Cilat paketa i përcjell nyja: **Të gjitha**, **Të gjitha pa dekodim**, **Vetëm lokale**, **Vetëm të njohurat**, **Asnjë**, ose **Vetëm portnum-et bazë**. Përshkrimi i mënyrës së zgjedhur shfaqet nën fushë. **Asnjë** nuk lejohet me rolet Router | Të gjitha |
| Zona kohore | Vargu POSIX i zonës kohore për datat në ekranin e nyjës dhe në regjistrin e saj. **Përdor zonën kohore të kësaj pajisjeje** e plotëson nga telefoni ose kompjuteri ku po punon aplikacioni, dhe **✕** e pastron | Bosh |
| Ping ad hoc me tre klikime në butonin e përdoruesit | Dërgon një pozicion në kanalin kryesor kur butoni i përdoruesit shtypet tri herë | Të ndezur |

## Konfigurimi LoRa

Te **Cilësimet → LoRa**. Këto cilësime vendosin ku dhe si e transmeton nyja. Rajoni, preset-i dhe cilësimet manuale të modemit gjenden te kartela **Opsionet**. Pjesa tjetër gjendet te **Të avancuara**.

> ⚠️ **E rëndësishme:** Funksionimi pa rajonin e saktë mund të shkelë rregulloret lokale të radios. Për detaje shih [udhëzuesin e konfigurimit të rajonit](https://meshtastic.org/docs/getting-started/initial-config) në meshtastic.org.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Gjerësia e brezit (kHz) | Vetëm mënyra manuale: gjerësia e brezit të kanalit në kHz, e shkruar drejtpërdrejt. Në rajonin 2.4 GHz aplikacioni ofron në vend të kësaj një listë të gjerësive të brezit që mbështet nyja juaj, me krye **Parazgjedhja (812.5 kHz)**. Një vlerë e ruajtur që nuk është në atë listë shfaqet si *Nuk mbështetet* dhe e pengon ruajtjen derisa të zgjidhni një të mbështetur | Nga preset-i |
| Norma e kodimit | Vetëm mënyra manuale: 5 deri në 8, emëruesi i 4/n. Më shumë redundancë kushton kohë në ajër | Nga preset-i |
| Mbivendosja e normës së kodimit | Vetëm mënyra preset, firmware 2.7.18 ose më i ri: e ngre normën e kodimit të preset-it për më shumë korrigjim gabimesh, duke e mbajtur gjerësinë e brezit dhe faktorin e shpërndarjes. Ofrohen vetëm norma më të larta se ajo e vetë preset-it, dhe një preset që është tashmë në 4/8 nuk ka asnjë. Nyjat në të njëjtin preset ende dëgjojnë njëra-tjetrën, por çdo paketë zgjat më shumë në ajër dhe përdor më shumë nga cikli i punës. Kalimi në një preset që e plotëson tashmë mbivendosjen e rivendos atë në parazgjedhjen e preset-it | Parazgjedhja e preset-it |
| Mbivendosja e frekuencës | E zëvendëson plotësisht frekuencën e llogaritur të punës, në MHz. Nuk e zhvendos vlerën e llogaritur. Ndërsa është 0, fusha shfaq frekuencën e llogaritur me **Auto** pranë saj | 0 (përdor të llogaritur) |
| Vendi i frekuencës | Cilin vend të brezit të rajonit të përdorni. Në 0 rajoni e zgjedh vendin, zakonisht nga emri i kanalit kryesor, dhe fusha e shfaq atë vend me **Auto** pranë | 0 (automatik) |
| Kufiri i hop-eve | Sa herë mund të përsëritet një mesazh përpara se të ndalet përcjellja, 0 deri në 7 | 3 |
| Injoro MQTT | Hedh paketat që kanë ardhur nga MQTT, jo përmes ajrit. Firmware-i e ndez këtë vetvetiu sa herë vendosni një rajon me kufi të ciklit të punës — brezat e BE-së, Tajlandën dhe Ukrainën 433 | Të fikur, deri sa të vendosni një rajon me kufi të ciklit të punës |
| OK për MQTT | Lejon që paketat tuaja të përcillen në MQTT nga portat | Të fikur |
| Mbivendos ciklin e punës | Injoron kufirin e ciklit të punës të rajonit. I paligjshëm në shumicën e rajoneve; ndezeni vetëm aty ku licenca juaj e lejon | Të fikur |
| Ventilatori i PA është i çaktivizuar | Fik ventilatorin e amplifikuesit të fuqisë. Shfaqet vetëm në harduer që e ka një | Të fikur |
| Preset-et | Kompromisi midis shpejtësisë dhe rrezes, të listuara me emrin e plotë, si **Long Range - Fast**. Shih [Preset-et e modemit](#preset-et-e-modemit) | Long Fast. Kur një nyjë me firmware 2.8 ose më të ri vendoset për herë të parë në rajonin e Shteteve të Bashkuara, aplikacioni zgjedh Long Turbo |
| Rajoni | Rajoni rregullator për brezat e frekuencës. Duhet ta vendosni përpara transmetimit. Në firmware 2.8 ose më të ri, rajoni i parë i vendosur krijon gjithashtu çelësin e identitetit të nyjës dhe i jep një numër të ri nyjeje | I pavendosur (duhet konfiguruar) |
| Fitimi i përforcuar i RX | Fitim shtesë marrjeje në radiot SX126x; kushton pak rrymë | Të ndezur |
| Faktori i shpërndarjes | Vetëm mënyra manuale: 5 deri në 12. Më i lartë shpërndahet më larg, por më ngadalë. Në radiot SX127x (RF95) firmware-i nuk pranon 5 ose 6 dhe përdor 11 në vend të tyre | Nga preset-i |
| Transmetimi i aktivizuar | Kur e fikni, nyja bëhet vetëm marrëse | Të ndezur |
| Fuqia e transmetimit | Në dBm. 0 përdor fuqinë më të lartë të lejuar në rajon, që i përshtatet shumicës së nyjave | 0 (maksimumi i rajonit) |
| Mënyra transparente | E bën nyjën një modem LoRa të thjeshtë për një program tjetër, si meshtasticd. Aplikacioni kërkon konfirmim para ndezjes, sepse dërgimi i mesazheve, pozicionet, përditësimet e nyjave dhe administrimi nga larg pushojnë së punuari nga aplikacioni ndërsa është e ndezur. Mund ta ndryshoni vetëm në nyjën me të cilën jeni të lidhur; një nyjë e largët që e ka të ndezur e shfaq vetëm për lexim, sepse administrimi nga larg nuk arrin një nyjë në mënyrë transparente. Firmware-i që nuk e mbështet e injoron cilësimin, dhe ruajtja e thotë këtë. Shih [Mënyra transparente](connections#modaliteti-transparent) | Të fikur |
| Përdor preset-in | Fikeni për të vendosur **Faktorin e shpërndarjes**, **Normën e kodimit** dhe **Gjerësinë e brezit** me dorë, në vend që t'i merrni nga preset-i i modemit | Të ndezur |

Lista e preset-eve filtrohet gjithashtu sipas asaj që lejon ligjërisht rajoni juaj, kështu që një preset i lejuar në një rajon nuk shfaqet në një tjetër. Ndryshimi i rajonit mund të bëjë që preset-i juaj aktual të jetë i paligjshëm — aplikacioni e riparon vetë, duke kaluar te parazgjedhja e rajonit, në vend që të lërë një cilësim të pa përdorshëm. Lista e rajoneve vetë filtrohet sipas asaj që mbështet firmware-i juaj, kështu që rajonet e shtuara në 2.8 shfaqen vetëm në 2.8 ose më të ri, së bashku me rajonin që nyja ka tashmë të vendosur.

Disa rajone janë alokime të radioamatorëve, preset-et e të cilëve mund t'i përdorin vetëm operatorë të licencuar. Në firmware 2.8 ose më të ri aplikacioni i njeh këto rajone dhe e bën gjithë listën **Preset-et** gri, deri sa të ndizet **Radioamatori i licencuar (Ham)** për nyjën që po konfiguroni; teksti nën fushë e thotë këtë ndërsa është gri.

### Preset-et e modemit

Preset-et Lite, Narrow, Medium Turbo dhe Tiny kërkojnë firmware 2.8 ose më të ri — aplikacioni i fsheh në nyjat më të vjetra.

Kjo tabelë përdor emrat e shkurtër. Lista **Preset-et** e shkruan të plotë secilin, si **Long Range - Fast**, **Short Range - Turbo** dhe **Lite - Slow**.

Vlerat e **Kufirit SNR** janë me qëllim negative. LoRa mund të dekodojë sinjale *nën* nivelin e zhurmës, kështu që një kufi më negativ do të thotë që preset-i toleron një sinjal më të dobët, më të zhurmshëm (më shumë rreze). Shih [Si funksionon matësi i sinjalit](signal-meter) për shpjegimin e plotë.

| Preset-i | Rrezja | Shpejtësia | Kufiri SNR | Më i miri për |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21.9 kbps | −7.5 dB | Qytet i dendur me shikim të drejtpërdrejtë; aplikacione me shumë të dhëna |
| Short Fast | ~3 km | 10.9 kbps | −7.5 dB | Lagje urbane; ndërtesa brenda disa blloqeve |
| Short Slow | ~5 km | 6.25 kbps | −10 dB | Rreze e shkurtër periferike; dendësi e mesme ndërtesash |
| Medium Fast | ~5 km | 3.52 kbps | −12.5 dB | Zona periferike; dendësi e mesme ndërtesash |
| Medium Slow | ~8 km | 1.95 kbps | −15 dB | Periferi/fshat; rreze e mesme me shpejtësi më të ngadaltë |
| Long Turbo | ~10 km | 1.34 kbps | −17.5 dB | Rreze e ngjashme me Long Fast, por me brez 500 kHz; kalim më i shpejtë |
| Long Fast | ~10 km | 1.1 kbps | −17.5 dB | **Përdorim i përgjithshëm (parazgjedhur)** — rreze dhe shpejtësi të ekuilibruara |
| Long Moderate | ~20 km | 0.34 kbps | −17.5 dB | Fshat me terren të caktuar; përdorim i rastësishëm |
| Lite Fast | ~5 km | 1.76 kbps | −12.5 dB | Brezi SRD 866 MHz i BE-së (125 kHz BW); e krahasueshme me Medium Fast |
| Lite Slow | ~10 km | 0.98 kbps | −15 dB | Brezi SRD 866 MHz i BE-së (125 kHz BW); e krahasueshme me Long Fast |
| Narrow Fast | ~5 km | 2.28 kbps | −7.5 dB | Brezi 868 MHz i BE-së (62.5 kHz BW); shmang ndërhyrjen me pajisje të tjera |
| Narrow Slow | ~10 km | 1.30 kbps | −10 dB | Brezi 868 MHz i BE-së (62.5 kHz BW); e krahasueshme me Long Fast |
| Medium Turbo | ~5 km | 7.0 kbps | −12.5 dB | Si Medium Fast, por me brez 500 kHz; jo e lejuar në çdo rajon. Kërkon firmware 2.8 ose më të ri |
| Tiny Fast | ~10 km | 0.68 kbps | −7.5 dB | Brezat e radioamatorëve që kufizojnë gjerësinë e zënë; këto preset-e përdorin 15.6 kHz. Kërkon firmware 2.8 ose më të ri, një radio SX126x ose SX127x, dhe një TCXO prej ±5 ppm ose më mirë |
| Tiny Slow | ~20 km | 0.33 kbps | −10 dB | Të njëjtat kufizime brezi si Tiny Fast, rreze më e gjatë. Të njëjtat kërkesa firmware-i, nyjeje dhe TCXO-je |
| Long Slow | ~30 km | 0.18 kbps | −20 dB | E braktisur. Ende e zgjidhshme, por mund të hiqet në një version të ardhshëm të firmware-it |
| Very Long Slow | ~40+ km | 0.09 kbps | −20 dB | E braktisur. Firmware 2.6.5 dhe më i ri nuk e mbështet më |

#### Zgjedhja e preset-it të modemit

Preset-i i modemit kontrollon kompromisin themelor midis **rrezes** dhe **shpejtësisë së të dhënave**:

- **Preset-et më të ngadalta** përdorin më shumë shpërndarje, duke i bërë sinjalet të dekodueshme në nivele më të dobëta sinjali (kufi SNR më të ulët). Kjo do të thotë rreze më e gjatë, por më pak bajt në sekondë.
- **Preset-et më të shpejta** nxjerrin më shumë të dhëna në çdo transmetim, por kërkojnë një sinjal më të fortë për t'u dekoduar.

**Udhëzime praktike:**

- **Rrjet urban (shumë nyje, distanca të shkurtra):** Përdorni **Long Fast** (parazgjedhur) ose **Short Fast**. Shpejtësia më e lartë do të thotë më pak ngarkesë kohe në ajër kur shumë nyje ndajnë kanalin.
- **Rrjet fshatar/i rrallë (pak nyje, distanca të gjata):** Përdorni **Long Moderate**. Rrezja ka më shumë rëndësi se shpejtësia kur nyjat janë larg njëra-tjetrës.
- **Pajtueshmëria rregullatore për 866/868 MHz në BE:** Përdorni **Lite Fast**, **Lite Slow**, **Narrow Fast** ose **Narrow Slow** — këto janë optimizuar për brezat SRD/868 MHz të BE-së me gjerësi brezi më të ngushta.
- **Lidhje infrastrukture fikse:** Përdorni **Short Turbo** ose **Long Turbo** për lidhje pikë-më-pikë të dedikuara, me antena të mira dhe shikim të drejtpërdrejtë.
- **Mjedise të përziera:** Qëndroni te **Long Fast** — është parazgjedhja e komunitetit dhe siguron përputhshmëri me të tjerët në zonën tuaj.

Të gjitha nyjat në të njëjtin kanal duhet të përdorin të njëjtin preset modemi. Nyjat me preset-e të papërputhura nuk mund të komunikojnë edhe nëse ndajnë të njëjtën frekuencë dhe çelës enkriptimi.

Vlerësimet e rrezes në tabelën e [Preset-eve të modemit](#preset-et-e-modemit) supozojnë terren të sheshtë dhe antena modeste. Avantazhi i lartësisë (kodër, çati) rrit ndjeshëm rrezen efektive. Një Router i vendosur mirë me Long Fast shpesh mund të dalë më mirë se një nyjë në nivel toke me Long Slow.

## Konfigurimi i ekranit

Te **Cilësimet → Konfigurimi i pajisjes → Ekrani**. Këto kontrollojnë **ekranin e vetë nyjës**, jo të aplikacionit.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Orë 12-orëshe | Shfaq orën e nyjës si 12-orëshe, jo 24-orëshe | Të fikur |
| Gjithmonë drejt veriut | Shfaqet vetëm për një nyjë me firmware më të vjetër se 2.7.1, ose kur cilësimi është ende i ndezur. Firmware 2.7.1 dhe më i ri e injorojnë: stili i busullës zgjidhet në nyjë, në menunë e vet **Busulla** | Të fikur |
| Titull i trashë | Vizaton tekstin e titullit të ekranit me shkronja të trasha | Të fikur |
| Intervali i karusellit | Sa shpesh e kalon nyja vetvetiu te ekrani tjetër: **Pa caktuar** (kurrë), ose 15 sekonda deri në 15 minuta | Pa caktuar |
| Orientimi i busullës | Zhvendosja e rrotullimit për rozën e busullës: **0°**, **90°**, **180°** ose **270°**, secila me një variant **Të kthyer** | 0° |
| Mënyra e ekranit | Paraqitja e ekranit: **Paraqitja e parazgjedhur 128x64**, **E optimizuar për ekrane me 2 ngjyra**, **Shiriti i sipërm i kthyer për ekrane me 2 ngjyra**, ose **Ekrane TFT me ngjyra të plota** | Parazgjedhja, ose ngjyra te nyjat me ekran me ngjyra |
| Njësitë e ekranit | **Metrike** ose **Imperiale** në ekranin e nyjës | Metrike |
| Përmbys ekranin | Përmbys ekranin për montim të kthyer | Të fikur |
| Emrat e gjatë të nyjave | Shfaq emrat e plotë të nyjave në ekranin e nyjës në vend të emrave të shkurtër. Shfaqet për firmware 2.7.13 dhe më të vonshëm | Të fikur |
| Flluskat e mesazheve | Vizaton mesazhet në ekranin e nyjës si flluska. Shfaqet për firmware 2.7.19 dhe më të vonshëm | Të ndezura për një ekran me ngjyra 200 piksele ose më të madh, përndryshe të fikura |
| Lloji i OLED | E mbivendos zbulimin automatik të OLED: **Zbulo automatikisht**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128**, ose **SH1107 i rrotulluar** | Zbulo automatikisht |
| Ekrani ndezur për | Sa kohë mbetet i ndezur ekrani pas shtypjes së butonit ose një mesazhi të marrë: 15 sekonda deri në 1 orë, ose **Gjithmonë i ndezur** | 10 minuta |
| Zgjo ekranin me prekje ose lëvizje | E ndez ekranin kur nyja prekët ose lëvizet. Kërkon akcelerometër | Të fikur |

## Konfigurimi i pozicionit

Te **Cilësimet → Konfigurimi i pajisjes → Pozicioni**. Këto cilësime caktojnë se nga vjen pozicioni i nyjës dhe sa shpesh ndahet.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Intervali i transmetimit | Koha më e gjatë që nyja kalon pa e transmetuar pozicionin e vet: **Pa caktuar**, ose 1 minutë deri në 72 orë | 1 orë |
| Pozicion i fiksuar | Transmeton një **Gjerësi**, **Gjatësi** dhe **Lartësi** të futura me dorë, në vend të një pozicioni GPS të drejtpërdrejtë. **Cakto nga vendndodhja e kësaj pajisjeje** i plotëson nga telefoni ose shfletuesi ku po punon aplikacioni. Në Android, kur aplikacioni nuk ka qasje në vendndodhjen e saktë, së pari e kërkon atë dhe ju zgjidhni të saktë ose të përafërt. Butoni që cakton pozicionin fiks nga vendndodhja juaj tani punon edhe në kompjuter. | Të fikur |
| GPIO-ja e aktivizimit të GPS / GPIO-ja e marrjes së GPS / GPIO-ja e dërgimit të GPS | Të avancuara: pin-et me të cilat është i lidhur një modul GPS shtesë. Fshihen në pllakat me GPS të lidhur nga prodhuesi, përveç nëse një pin ka tashmë vlerë | 0 |
| Modaliteti i GPS | **Aktiv**, **Joaktiv**, ose **Nuk është i pranishëm**. Fshihet ndërsa **Pozicioni i fiksuar** është i ndezur | Varet nga harduer |
| Distanca minimale | Në metra. Me **Pozicionin e zgjuar** të ndezur, sa duhet të lëvizni që një transmetim të konsiderohet | 100 m |
| Intervali minimal | Me **Pozicionin e zgjuar** të ndezur, boshllëku më i shkurtër midis transmetimeve pasi të arrihet distanca | 5 minuta |
| Shenjat e pozicionit | Një grup kutizash zgjedhjeje që përcaktojnë cilat fusha udhëtojnë bashkë me një pozicion, si lartësia, referenca dhe saktësia e saj, satelitët në shikim dhe vula kohore | **Lartësia**, **Lartësia është mbi nivelin e detit**, **Shpejtësia e mjetit**, **Drejtimi i mjetit**, **DOP**, **Numri i satelitëve** |
| Pozicioni i zgjuar | Transmeton sipas lëvizjes, jo vetëm sipas orës | Të ndezur |
| Intervali i përditësimit | Sa shpesh e kërkon nyja fiksimin nga GPS-i i saj. Fshihet ndërsa **Pozicioni i fiksuar** është i ndezur | 2 minuta |

## Konfigurimi i energjisë

Te **Cilësimet → Konfigurimi i pajisjes → Energjia**. Këto cilësime shkëmbejnë jetëgjatësinë e baterisë me disponueshmërinë.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Mbivendosja e ADC-së shumëfishuese | Ndez një korrigjim manual për leximet e tensionit të baterisë | Të fikur |
| Mbivendosja e ADC-së | Vetë faktori i korrigjimit, i shfaqur vetëm ndërsa mbivendosja është e ndezur | — |
| Adresa I2C e INA_2XX të baterisë | Adresa e një sensori të jashtëm energjie të serisë INA, nëse është montuar | 0 |
| Koha minimale e zgjimit | Koha më e shkurtër që nyja qëndron zgjuar pasi të zgjohet | 10 sekonda |
| Kursimi i energjisë | Fle sa më shumë që të jetë e mundur. Te rolet Tracker dhe Sensor kjo përfshin edhe radion LoRa. Jo për një nyjë që e përdorni me aplikacionin, ose për një pa buton përdoruesi | Të fikur |
| Fikja në humbje të energjisë | Sa kohë pasi hiqet energjia e jashtme, para se nyja të fiket. **Pa caktuar** e çaktivizon, dhe vlerat nën 30 sekonda ngrihen në 30 | Pa caktuar |
| Kohëzgjatja e gjumit shumë të thellë | Sa zgjat gjendja më e thellë e gjumit | — |
| Pritja për kohëzgjatjen e Bluetooth | Sa pret për një telefon që të lidhet para se të flejë | 1 minutë |

## Konfigurimi i rrjetit

Te **Cilësimet → Konfigurimi i pajisjes → Rrjeti**, te nyjat me Wi-Fi ose Ethernet. Kur nyja është në një rrjet, një kartelë **Lidhjet aktuale:** në krye tregon **IP-në e Wi-Fi:** ose **IP-në e Ethernet:**.

> ⚠️ **Kujdes:** Ndezja e **WiFi Enabled** ose **Ethernet Enabled** e ndërpret lidhjen Bluetooth mes telefonit tuaj dhe nyjës. Më pas rilidheni përmes rrjetit nga ekrani [Lidhjet](connections), ose e fikni përsëri Wi-Fi nga ekrani i vetë nyjës ose përmes USB. Ruajtja e këtij ekrani gjithmonë e rinis edhe nyjën.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Mënyra e adresës | **DHCP**, ose **Statike** me katër fushat e adresës që vijnë pas | DHCP |
| Ethernet Enabled | Përdor lidhje me tel. Shfaqet vetëm në harduer që ka Ethernet | Të fikur |
| IP / Porta e daljes / Nën-rrjeti / DNS | Adresa statike, e shfaqur vetëm kur **Mënyra e adresës** është **Statike** | — |
| Serveri NTP | Serveri i sinkronizimit të kohës | `meshtastic.pool.ntp.org` |
| Fjalëkalimi | Fjalëkalimi i rrjetit. Shfaqet vetëm kur **WiFi Enabled** është i ndezur | — |
| Serveri Rsyslog | Serveri i regjistrimit në distancë | — |
| SSID | Emri i rrjetit me të cilin lidhet. Shfaqet vetëm kur **WiFi Enabled** është i ndezur. **Zgjidh një rrjet Wi-Fi nga lista** shfaq rrjetet 2.4 GHz rreth telefonit ose kompjuterit (rrjeti aktual është në krye, një bravë shënon rrjetet me fjalëkalim). Pasi zgjidhni një rrjet me fjalëkalim, një dritare veçantë e kërkon atë, dhe pas **Lidhu** nyja e merr menjëherë rrjetin dhe fjalëkalimin dhe bashkohet me të (ashtu si **Dërgo**); një rrjet pa fjalëkalim lidhet menjëherë. Aplikacioni nuk i lexon kurrë fjalëkalimet e ruajtura të telefonit. **Skano kodin QR të Wi-Fi** i plotëson ato dhe **Fjalëkalimin** nga një kod QR standard Wi-Fi; në Android, mbajtja e telefonit pranë një etikete NFC Wi-Fi ndërsa kjo faqe është e hapur i plotëson në të njëjtën mënyrë, dhe aplikacioni ofron të hapë cilësimet e sistemit nëse NFC është i fikur | — |
| Transmetimi UDP | Ndan trafikun e rrjetit me nyjat e tjera përmes rrjetit lokal | Të fikur |
| WiFi Enabled | Lidh nyjën me Wi-Fi | Të fikur |

![Konfigurimi i rrjetit me një adresë IPv4 statike të futur](../../assets/screenshots/settings_ipv4_field.png)

## Konfigurimi i Bluetooth

Te **Cilësimet → Konfigurimi i pajisjes → Bluetooth**, te nyjat me Bluetooth.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Bluetooth Enabled | Ndez ose fik Bluetooth të nyjës | Të ndezur, përveç në disa nyje me ekran me ngjyra |
| PIN-i i fiksuar | Kodi PIN për çiftimin, i përdorur me **PIN i fiksuar**. Duhet të jetë gjashtë shifra nga 100000 deri në 999999, kështu që zero në fillim nuk lejohet. Fusha bëhet e kuqe dhe **Ruaj** mbetet joaktive kur e keni ndryshuar PIN-in në një vlerë të pavlefshme, ose kur **Mënyra e çiftimit** është **PIN i fiksuar** dhe PIN-i është i pavlefshëm | 123456 |
| Mënyra e çiftimit | **PIN i rastësishëm**, **PIN i fiksuar**, ose **Pa PIN (Funksionon vetë)** | **PIN i rastësishëm** te nyjat me ekran, **PIN i fiksuar** te nyjat pa ekran |

## Konfigurimi i sigurisë

Te **Cilësimet → Siguria**. Ekrani është i grupuar në kartela: **Autenticiteti i paketave**, **Çelësi për mesazhe të drejtpërdrejta** (çifti i çelësave i nyjës suaj), **Çelësat e administratorit**, **Regjistrat**, dhe **Administrimi**.

| Cilësimi | Përshkrimi | Parazgjedhja |
|---------|-------------|---------|
| Çelësi i administratorit | Çelësat publikë të lejuar të administrojnë nga larg këtë nyjë, deri në tre | Asnjë |
| Kopjet rezervë të çelësave | Ruan në këtë telefon një kopje të enkriptuar të çelësave të nyjës. Vetëm për nyjën tuaj, dhe jo në aplikacionin për kompjuter | — |
| Regjistrat e korrigjimit | Nxjerr regjistrimin e drejtpërdrejtë të korrigjimit përmes serialit, dhe shikon e eksporton regjistrat e nyjave me pozicionin e fshehur përmes Bluetooth | Të fikur |
| Fshi kopjen rezervë të çelësave | Heq nga ky telefon kopjen e ruajtur të çelësave | — |
| Pajisja e menaxhuar | Kyç të gjithë listën e Konfigurimit, jo vetëm kanalet — çdo cilësim i nyjës bëhet vetëm për lexim dhe vetëm një administrator mund të ndryshojë diçka. Zgjidhet vetëm kur një **Çelës administratori** mban një çelës 32-bajtësh, dhe ruajtja pa asnjë çelës administratori 32-bajtësh e fik atë. Aplikacioni e kontrollon vetëm gjatësinë, kështu që konfirmoni se një pajisje administratori e ka çelësin privat përkatës përpara se ta ndizni këtë. Nëse humbasin të gjithë çelësat e administratorit, e vetmja rikuperim është të fshihet nyja me [Web Flasher](https://flasher.meshtastic.org) | Të fikur |
| Çelësi privat | Çelësi privat i nyjës suaj (ruajeni me kujdes). Shfaqet i fshehur kur shikoni një nyjë tjetër përmes administrimit nga larg — firmware-i nuk e dërgon | Gjeneruar nga nyja |
| Niveli i mbrojtjes | Si trajtohen paketat e pa nënshkruara: **Strikt — Kërko vërtetim**, **Ekuilibruar — Prefero të vërtetuarat**, ose **I pajtueshëm — Prano të pa nënshkruarat**. Kërkon firmware që mbështet nënshkrimin e paketave; **Strikt** kërkon konfirmim | I pajtueshëm |
| Çelësi publik | Çelësi publik i nyjës suaj (vetëm për lexim) | Nxjerrë nga çelësi privat |
| Rigjenero çelësin privat | Nxjerr një çift të ri çelësash për këtë nyjë, pas një konfirmimi. Çdo pjesëmarrës që e njihte çelësin tuaj të vjetër duhet ta mësojë të riun | — |
| Rikthe çelësat | Shkruan përsëri në nyjë çelësat e ruajtur (e disponueshme pasi të ekzistojë një kopje rezervë) | — |
| Konsola seriale | Konsolë seriale përmes API-t Stream | Të ndezur |

### Modaliteti i izolimit

Izolimi e enkripton depozitën e pajisjes dhe kërkon një frazë kalimi për çdo lidhje. Kërkon firmware që e mbështet; rreshti nuk shfaqet ndryshe.

> ⚠️ **Kujdes:** Nuk ka rikuperim të frazës së kalimit. Humbja e saj do të thotë fshirje e pajisjes për ta marrë përsëri,
> gjë që shkatërron çelësat, kanalet dhe cilësimet e saj.

Aktivizimi ju kërkon të vendosni dhe konfirmoni një frazë kalimi, dhe të pranoni që **e kyç portën e korrigjimit (SWD) në harduerin ku izolimi hyn në fuqi**. Kjo pjesë nuk kthehet nga aplikacioni. Fikja e izolimit më vonë e dekripton depozitën tuaj dhe rinis pajisjen, por porta mbetet e kyçur. Ta hapni përsëri kërkon një fshirje të plotë të çipit me një sondë korrigjimi, gjë që shkatërron gjithçka në pajisje.

Së bashku me frazën e kalimit caktoni kufijtë që e mbyllin automatikisht një seancë:

| Fusha | Çfarë bën |
|---|---|
| Nisjet e mbetura | Sa nisje të pajisjes përballon gjendja e zhbllokuar. Fillon nga 50 |
| Orët deri në skadim | Jetëgjatësia e gjendjes së zhbllokuar sipas orës së murit |
| Kufiri i seancës (minuta) | Kufi i kohës së punës për çdo nisje, mbi gjendjen e zhbllokuar. 0, parazgjedhja, do të thotë pa kufi |

Kur është aktiv, rreshti shkruhet *Aktiv — depozita e enkriptuar, kjo lidhje e vërtetuar* kur është zhbllokuar, ose *Aktiv — shkruani frazën tuaj të kalimit për të zhbllokuar këtë lidhje* kur nuk është. **Kyçe tani** e mbyll menjëherë seancën e tanishme. Frazat e gabuara të përsëritura kufizohen në shpeshtësi me një pritje përpara se të mund të provoni përsëri.

## Tema të lidhura

- [Cilësimet — Modulet dhe administrimi](settings-module-admin) — module të opsionale të veçorive dhe administrimi i pajisjes
- [Matësi i sinjalit](signal-meter) — si ndikojnë preset-et e modemit te pragjet e cilësisë së sinjalit
- [Konfigurimi LoRa](https://meshtastic.org/docs/configuration/radio/lora) — referenca e detajuar e cilësimeve LoRa në meshtastic.org
- [Konfigurimi fillestar](https://meshtastic.org/docs/getting-started/initial-config) — udhëzuesi i konfigurimit të rajonit në meshtastic.org
