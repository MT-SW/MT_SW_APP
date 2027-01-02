---
title: Përditësimet e firmware-it
parent: Udhëzuesi i përdoruesit
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Përditësimet e firmware-it

Mbajeni nyjen tuaj të mesh-it të përditësuar me firmware-in më të fundit për veçori të reja, rregullime gabimesh dhe përmirësime sigurie.

## Kontrollimi për përditësime

1. Hapni **Cilësimet** për nyjen e lidhur dhe, nën **Të avancuara**, prekni **Përditësimi i firmware-it**. Kjo hyrje shfaqet vetëm për nyjet që mbështesin përditësim OTA.
2. Ekrani hapet me një kartelë për pajisjen tuaj: fotografinë dhe emrin e saj, firmware-in që përdor, dhe si krahasohet versioni i zgjedhur: **Është e përditësuar**, **Versioni X është i disponueshëm**, ose **Versioni X është më i vjetër se ky firmware** kur instalimi i tij do ta kthente pajisjen mbrapsht. **Të avancuara** te kartela tregon objektivin PlatformIO dhe arkitekturën, për mbështetje.
3. Nën kartelën, zgjidhni një kanal publikimi. Shënimet e versionit të zgjedhur ndodhen nën butonin **Përditëso**. Versioni më i ri del menjëherë në krye dhe zgjidhet si parazgjedhje, edhe te MT_SW_FIRMWARE, dhe pllakat e reja të një botimi shfaqen në listë pa përditësuar aplikacionin.

![Kartela e pajisjes me një përditësim të disponueshëm](../../assets/screenshots/firmware_radio_card.png)

Aplikacioni ju tregon gjithashtu kur nyja e lidhur është prapa versionit më të fundit stabil. Skeda **Lidh** shfaq një kartelë **Përditësimi i firmware-it është i disponueshëm** që emëron versionin e instaluar dhe atë stabil, dhe një njoftim thotë të njëjtën gjë një herë për çdo nyje dhe publikim. Butoni i saj thotë **Përditëso** kur aplikacioni mund ta përditësojë nyjen përmes lidhjes aktuale, dhe hap ekranin e Përditësimit të firmware-it me versionin stabil të zgjedhur. Thotë **Hap MT_SW_Flasher** kur aplikacioni nuk mund ta bëjë këtë.

## Metodat e përditësimit

Ekrani i Përditësimit të firmware-it zgjedh metodën sipas mënyrës se si është lidhur nyja. Butoni i tij **Përditëso** e mban ikonën e metodës: Bluetooth, Wi-Fi ose USB.

| Lidhja | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Rrjeti | — | Wi-Fi OTA | — |
| USB | Transferimi i skedarëve USB | — | Transferimi i skedarëve USB |

Aty ku tabela nuk ka metodë, ekrani thotë se përditësimet e firmware-it nuk mbështeten në këtë lidhje. Lidhuni në një mënyrë tjetër, ose përdorni [Flasher-in në web](https://flasher.meshtastic.org).

### OTA (Over-The-Air) përmes Bluetooth

Metoda më e zakonshme e përditësimit për përdoruesit Android:

> ⚠️ **Kujdes:** Ndërprerja e një përditësimi të firmware-it mund ta lërë nyjen pa mundësi të niset. Mbajeni telefonin ose kompjuterin afër dhe të dyja pajisjet me energji deri sa të përfundojë përditësimi.

1. Sigurohuni që nyja juaj të jetë e lidhur përmes Bluetooth.
2. Shkoni te ekrani i Përditësimit të firmware-it.
3. Zgjidhni **Stabil**, **Alfa**, **Natën** ose **Skedar lokal**, pastaj zgjidhni versionin e dëshiruar të firmware-it.
4. Kontrolloni listën **Përpara se të përditësoni, sigurohuni që:** mbi butonin: pajisja është e karikuar ose e lidhur me rrymë, telefoni ose kompjuteri juaj mbetet afër saj, dhe aplikacioni mbetet i hapur deri sa të përfundojë. Përmes Wi-Fi-t rreshti i dytë thotë "telefoni ose kompjuteri juaj dhe pajisja mbeten në të njëjtin rrjet", përmes USB "kablli mbetet i lidhur".
5. Prekni **Përditëso**. Përditësimi fillon menjëherë. Me **Fshi pajisjen gjatë përditësimit** të ndezur, **Fshi dhe përditëso?** pyet më parë. Për **Skedar lokal** butoni thotë **Zgjidh skedarin lokal** dhe hap zgjedhësin e skedarëve.
6. Prisni që përditësimi të përfundojë. Ekrani emëron hapin ku ndodhet: **Përgatitja e pajisjes suaj**, pastaj **Dërgimi i firmware-it**, pastaj **Rinisja e pajisjes suaj**. Ndërsa aplikacioni po flet me pajisjen, **Detajet** tregon çfarë po bën në atë moment.

![Lista kontrolluese mbi butonin Përditëso](../../assets/screenshots/firmware_checklist.png)

![Dërgimi i firmware-it, me progresin e transferimit](../../assets/screenshots/firmware_sending.png)

Ndërsa përditësimi shkarkohet, përpunohet, ngarkohet ose verifikohet, ekrani mbetet i ndezur. Gjatë një përditësimi, përfshirë shqyrtimin e bootloader-it, butoni i kthimit të sistemit ose gjesti dhe shigjeta në shiritin e sipërm pyesin **Ndalo përditësimin?** me **Ndalo** dhe **Vazhdo**. Një nyje që është në mes të përditësimit mbetet në modalitetin e përditësimit deri sa ta përfundoni ose rikuperoni. Mund të prekni edhe **Luaj Chirpy Hop** për të luajtur një lojë të shkurtër vrapimi: prekni për të kërcyer, lëvizni me gisht poshtë për t'u përkulur. Progresi i përditësimit mbetet i dukshëm mbi lojë, dhe kthimi të çon te ekrani i përditësimit. Kur përditësimi përfundon ose dështon, loja ndalet dhe ofron **Kthehu te përditësimi**. Rezultati juaj më i mirë ruhet në këtë pajisje.

![Firmware-i duke kërkuar për përditësime](../../assets/screenshots/firmware_checking.png)

Disa pllaka dalin nga fabrika me një bootloader që nuk mund të marrë një përditësim Bluetooth. Për to, ekrani shfaq një kartelë paralajmërimi përpara se të nisni, me një ndihmës për pllakën aty ku ekziston. **Mos e shfaq përsëri për këtë pajisje** e fsheh për atë nyje. Kur një bootloader i nRF që del nga fabrika kufizon shpejtësinë me të cilën mund të ngarkohet, ekrani e thotë këtë gjatë ngarkimit, dhe përsëri te ekrani i suksesit, me një lidhje te Bootloader-i nRF52 i Meshtastic, që e bën përditësimin Bluetooth shumë më të shpejtë.

#### Fshi pajisjen gjatë përditësimit

Aty ku aplikacioni e ofron, një ndërrues **Fshi pajisjen gjatë përditësimit** shfaqet mbi butonin e përditësimit. Është një zgjedhje për çdo përditësim veç e veç dhe nuk mbahet mend kurrë.

| Metoda | Çfarë bën fshirja |
|---|---|
| BLE / Wi-Fi OTA | Rivendos pajisjen në gjendjen e fabrikës pasi përditësimi të verifikohet. Të gjitha cilësimet dhe çiftimi Bluetooth hiqen. |
| USB | Fshin plotësisht memorien flash të pajisjes, pastaj instalon firmware-in e zgjedhur nga e para. |

Nuk ofrohet për një skedar lokal firmware-i ose gjatë një përditësimi rikuperimi; fshirja USB ekzekuton sekuencën e mirëmbajtjes më poshtë (Android dhe kompjuter). Përmes USB ofrohet vetëm për nyjet nRF52 dhe RP2040, dhe kur aplikacioni nuk mund ta fshijë një nyje në mënyrë të sigurt, ndërruesi shfaqet i çaktivizuar me arsyen. Më pas pajisja duhet konfiguruar sërish, dhe të çiftohet sërish.

### Harduer i panjohur: zgjedhja e llojit

Kur aplikacioni nuk mund të dallojë çfarë është harduerë (një pllakë e bërë në shtëpi / PRIVATE_HW, ose një port ose pajisje e zgjedhur pa lidhje), ekrani i përditësimit shfaq butonat **ESP32**, **nRF52** dhe **RP2040**. Zgjedhja cakton cilin instalues përdoret; pastaj zgjidhni skedarin tuaj. Një lloj që nuk mund të ngarkohet mbi lidhjen aktuale del i zbehtë. Të gjitha versionet (me kabllo aty ku sistemi e mbështet). Pa lidhje, butonat shfaqen vetëm pasi zgjidhet **Jo në listë (DIY ose tjetër)** në fund të listës së modeleve. Pyetja dhe ai zgjedhje shfaqen vetëm me skedarin lokal, sepse për një pllakë të tillë nuk ka asgjë për të shkarkuar.

### ESP32 përmes Bluetooth pa lidhje me aplikacionin

Një ESP32 që funksionon e që nuk është e lidhur me aplikacionin mund të zgjidhet në listën e pajisjeve Bluetooth (skeda "Pajisje tjetër"), t'i jepet modeli i saj, dhe të ngarkohet me një skedar. Aplikacioni atëherë i dërgon pajisjes komandën e modalitetit OTA drejtpërdrejt dhe e shkruan skedarin përmes Bluetooth.

Punon vetëm nëse pajisja ka tashmë një particion OTA (kjo varet nga mënyra si është instaluar; aplikacioni nuk mund ta ndryshojë). Pa të, pajisja e refuzon dhe asgjë nuk ndryshohet. Gjithashtu nuk punon te një pajisje me modalitetin e menaxhuar të ndezur. Nëse nuk ka particion OTA, lidheni pajisjen me kabllo dhe bëni një instalim të plotë në aplikacion (fabrike / skedar i plotë, edhe skedarin tuaj të plotë nga shpërndarja jonë). Një instalim i plotë fshin cilësimet, kanalet dhe çelësat, prandaj ruani më parë një kopje rezervë të të dhënave tuaja. Pas tij particioni OTA është aty.

### OTA përmes Wi-Fi (ESP32 i lidhur me rrjetin)

Kur një nyje ESP32 është e lidhur me rrjetin dhe jo me Bluetooth, aplikacioni ofron **Wi-Fi OTA**, që dërgon të njëjtin përditësim përmes TCP:

1. Lidhuni me nyjen përmes rrjetit (shihni [Lidhjet](connections)).
2. Hapni ekranin e Përditësimit të firmware-it dhe zgjidhni një version.
3. Prekni **Përditëso**. Mbani nyjen dhe telefonin ose kompjuterin tuaj në të njëjtin rrjet gjatë gjithë transferimit.

Wi-Fi OTA instalon imazhin e aplikacionit ESP32, një skedar `.bin`, në vend të `.uf2` që përdor një përditësim USB. Aplikacioni zgjedh skedarin e duhur nga publikimi për ju.

#### Herën e parë në një ESP32 me firmware të MT_SW: skedari i plotë (`-full.bin`)

Përditësimi në ajër (OTA) nga ky aplikacion punon në një ESP32 vetëm pasi të keni ngarkuar një herë një skedar të veçantë të plotë (`-full.bin`).

- Ngarkojeni atë skedar nga një faqe web: flasher-i origjinal në web ose një tjetër. Ngarkimi i tij nga ky aplikacion nuk do të punojë.
- **Kujdes:** skedari fshin të gjitha cilësimet e pajisjes. Së pari bëni një kopje rezervë të cilësimeve, pastaj ngarkoni skedarin, pastaj rikthejeni cilësimet.
- Pas kësaj, çdo përditësim i radhës përmes Wi-Fi punon nga ky aplikacion.
- Nëse e keni ngarkuar tashmë firmware-in origjinal me flasher-in në web dhe keni përdorur opsionin e fshirjes, kjo është e mbuluar dhe mund të përditësoni menjëherë.
- Nëse ju duhet një `-full.bin` për pajisjen tuaj, kërkoni ekipin e MT_SW dhe thoni cilin harduer keni.

Të njëjtat informacione shfaqen te ekrani i Përditësimit të firmware-it kur zgjidhni **Skedar lokal** për një ESP32.

### ESP32 përmes USB (Android dhe kompjuter)

**Zgjedhja dhe mjetet:** "Përditësim softueri" ose "Instalim i plotë"; cilësimet e avancuara janë pas ingranazhit.

**Mjetet ESP32 (Android dhe kompjuter).** Kopjim rezervë automatik i cilësimeve para ngarkimit (mund të fikej), kontroll që skedari përshtatet në particion, kopjim i plotë i memories në një skedar, informacion për çipin dhe një monitor serik. Nuk është provuar në një pajisje. Kopjet e rezervës përmbajnë çelësat e pajisjes, mos i ndani.

**Opsione të tjera USB për ESP32.** Pas ingranazhit të ESP32: ngarkim i ngjeshur (i ndezur si parazgjedhje), shpejtësi deri në 921600, adresa gati për skedarë shtesë dhe fshirje memorie me konfirmim. Madhësia e flash-it lexohet nga çipi. Nuk është provuar në një pajisje.

**Instalim i pastër nga një publikim përmes USB.** Me instalimin e plotë të ndezur, aplikacioni shkarkon vetë .factory.bin të pajisjes. Nuk është provuar në një pajisje.

Lidheni pajisjen me kabllo dhe lidhuni me të përmes USB. Një skedar i thjeshtë aplikacioni shkruan vetëm aplikacionin. Skedarët e fabrikës dhe të plotë kërkojnë "Instalim i plotë". Modaliteti i avancuar lejon një adresë, më shumë skedarë, fshirjen e flash-it (vetëm instalim i plotë) dhe shkrim më të shpejtë. iPhone/iPad nuk e lejojnë këtë.

### Përditësimi USB brenda aplikacionit

Kur nyja juaj nRF52 ose RP2040 është e lidhur përmes **USB/serik** (jo përmes Bluetooth), ekrani i Përditësimit të firmware-it ofron **Transferimi i skedarëve USB**. Aplikacioni e rinis pajisjen në modalitetin e përditësimit, pastaj shfaq **Përditëso përmes USB** si hapa të numëruar: i pari, vendosja e pajisjes në modalitetin e përditësimit, është tashmë i kryer, dhe **Zgjidh diskun** kërkon diskun e pajisjes, pastaj aplikacioni shkruan skedarin `.uf2` mbi të. Në kompjuter ai hap **Ruaj firmware-in** dhe e ruan skedarin përmes një zgjedhësi skedarësh. Kjo mundësi shfaqet vetëm në një lidhje USB/serike. Nuk është e disponueshme përmes Bluetooth, dhe nyjet ESP32 nuk kanë rrugë përditësimi USB në aplikacion.

![Përditësimi përmes USB si hapa të numëruar, ashtu si i shfaq kompjuteri](../../assets/screenshots/firmware_usb_steps.png)

Aplikacioni web e kryen të njëjtin përditësim përmes Web Serial: e rinis nyjen në modalitetin DFU dhe e ruan `.uf2` përmes dialogut të ruajtjes të shfletuesit; zgjidhni aty diskun DFU të nyjes. Aty ku shfletuesi nuk ka dialog ruajtjeje, skedari vjen si shkarkim, dhe përditësimi përfundon vetëm kur ta kopjoni në atë disk. Është i vetmi përditësim që ofron aplikacioni web; përditësimet Bluetooth dhe nyjet ESP32 kërkojnë aplikacionin për Android ose kompjuter, ose [Flasher-in në web](https://flasher.meshtastic.org). Lista e publikimeve shkarkohet vetëm në faqet që serveri i firmware-it i lejon, prandaj një kopje e vetë-strehuar e aplikacionit web përditësohet nga një skedar lokal.

Një bootloader nRF i prodhuesit i dhënë si `.zip` (p.sh. RAK WisBlock RAK4631) nuk mund të kopjohet në disk. Përdorni përmirësimin e bootloader-it të aplikacionit, ose ngarkoni `.zip`-in me një mjet serik DFU si `adafruit-nrfutil`. Një bootloader i dhënë si `update-....uf2` **mund** të instalohet duke e kopjuar në disk; kështu punon vetë përmirësimi i bootloader-it të aplikacionit. Aplikacioni shfaq një këshillë kur zbatohet rruga vetëm serike.

### Fshirja e fabrikës dhe përmirësimi i bootloader-it

Në një lidhje **USB/serike**, pajisjet nRF52 dhe RP2040 mund të pastrohen si pjesë e një përditësimi — ky është zgjedhja **Fshi pajisjen gjatë përditësimit** e përshkruar më parë në këtë faqe. Pajisjet nRF52 ofrojnë edhe **Përmirëso bootloader-in** aty ku për pllakën është publikuar një bootloader i përmirësuar; pajisjet RP2040 nuk përdorin bootloader Adafruit, prandaj kurrë nuk e shohin. Përmirësimi instalon publikimin [Bootloader-i nRF52 i Meshtastic](https://github.com/meshtastic/nRF52_Bootloader) të emëruar në kartelë.

Të dyja punojnë në Android dhe në kompjuter (në kompjuter zgjidhni dosjen e diskut të pajisjes). Nuk i kanë iPhone/iPad — përdorni [Flasher-in në web](https://flasher.meshtastic.org) në kompjuter.

Zgjidhni një version firmware-i para secilës prej tyre: aplikacioni i fsheh të dyja derisa të zgjidhet një publikim, sepse firmware-i ri-instalohet pasi pajisja pastrohet ose kur shkruhet bootloader-i i ri.

Si fshirja USB, ashtu edhe përmirësimi i bootloader-it shkruajnë dy skedarë njëri pas tjetrit, prandaj ju kërkohet të zgjidhni diskun e përditësimit të pajisjes dy herë: një herë për imazhin e fshirjes ose të bootloader-it, pastaj sërish për firmware-in. Çdo kalim shfaq hapat e tij të numëruar. Një fshirje fillon sapo prekni **Zgjidh diskun** dhe zgjidhni diskun; një përmirësim bootloader-i fillimisht shfaq versionet e instaluara dhe më të fundit, dhe asgjë nuk shkruhet derisa të prekni **Instalo bootloader-in**. **Kalo** ri-instalon firmware-in pa të.

Aplikacioni lexon `INFO_UF2.TXT` nga disku që zgjidhni për të konfirmuar që është me të vërtetë disku i përditësimit të pajisjes dhe për të identifikuar pllakën para se të shkruajë diçka.

Për një përmirësim bootloader-i, aplikacioni lexon edhe versionin e instaluar të bootloader-it nga `INFO_UF2.TXT` dhe e shfaq pranë publikimit më të fundit para se të shkruajë diçka. Kur firmware-i që punon nuk e raporton bootloader-in e vet, versioni i instaluar shfaqet vetëm pasi pajisja është rinisur në modalitetin e përditësimit. Nëse të dy përputhen, bootloader-i lihet ashtu siç është: prekni **Tjetër** për të ri-instaluar firmware-in. Përndryshe zgjidhni **Instalo bootloader-in** për ta shkruajtur, ose **Kalo** për ta ri-instaluar firmware-in pa e ndryshuar.

![Bootloader-i i instaluar dhe më i fundit para se të shkruhet diçka](../../assets/screenshots/firmware_bootloader_review.png)

Në nRF52 aplikacioni duhet të dijë që në fillim cilin stack Bluetooth përdor pajisja juaj, sepse nuk mund ta lexojë bootloader-in derisa pajisja të jetë rindezur. Nëse nuk mund ta konfirmojë stack-un, refuzon të fshijë dhe ju drejton te [Flasher-i në web](https://flasher.meshtastic.org). Te Flasher-i në web, zgjedhja e stack-ut të gabuar Bluetooth mund ta lërë nyjen të rikuperueshme vetëm me një programues harduerik.

Kur disku është i lexueshëm, mënyra si fshihet një pajisje nRF52 varet nga bootloader-i i saj:

- **Bootloader-at më të rinj fshihen vetë.** Një bootloader që shpall mbështetje për fshirjen e fabrikës në `INFO_UF2.TXT` (OTAFIX 2.4 e më të reja) merr një skedar të vetëm fshirjeje, i pavarur nga pllaka. Bootloader-i pastron cilësimet, kanalet, çelësat dhe listën e ruajtur të nyjeve vetë, lë firmware-in e instaluar në vend, dhe kthehet si disk përditësimi një ose dy sekonda më vonë për skedarin e firmware-it. Në këtë rrugë nuk ka zgjedhje të stack-ut Bluetooth që mund të gabohet.
- **Bootloader-at më të vjetër kërkojnë fshirje specifike për stack-un Bluetooth.** Në këto, aplikacioni shkruan një program të vogël fshirjeje që përshtatet me stack-un Bluetooth të pajisjes suaj, pastaj e nis përmes portës serike. Nëse disku raporton një stack tjetër nga ai që pritej, aplikacioni refuzon në vend që të supozojë.

Aplikacioni zgjedh rrugën nga ajo që raporton disku; ju nuk e zgjidhni.

Si përmes Bluetooth, **Përmirëso bootloader-in** pyet cilin bootloader të instalohet (shihni më poshtë) dhe çfarë të vendoset pas: **skedarin tuaj .uf2** ose publikimin zyrtar, që shkruhet vetëm kur ta zgjidhni, pasi shfaqet një paralajmërim.

### Versioni i bootloader-it dhe përmirësimi përmes Bluetooth

Një nyje nRF52 me firmware që raporton versionin e bootloader-it e shfaq atë ndërsa punon. Kartela e pajisjes te ekrani i firmware-it shfaq atëherë një rresht **Bootloader** me publikimin më të fundit pranë, në çdo lidhje. Çdo bootloader para 2.6.0 raporton të njëjtën vlerë, prandaj këta shfaqen si **Bootloader: më i vjetër se 2.6.0**. Një nyje që nuk raporton version nuk shfaq rresht.

Ekrani ofron **Përmirëso bootloader-in** përmes Bluetooth kur plotësohen të gjitha këto:

- nyja është e lidhur përmes Bluetooth

Pasi prekni butonin, zgjidhni **cilin bootloader** të instaloni:

- **Versioni më i fundit** (parazgjedhur). Nëse pajisja e ka tashmë, asgjë nuk shkruhet.
- **Version tjetër**, përfshirë ata më të vjetër, nga lista e publikimeve e lexuar nga interneti; shkarkimi kontrollohet me shumën e tij kontrolluese.
- **Skedari im i bootloader-it**: `.zip` përmes Bluetooth, `.uf2` përmes USB.

Paketa e fundit e shkarkuar e bootloader-it mbetet në aplikacion: e njëjta mund të instalohet sërish pa internet, dhe lista e versioneve nga shkarkimi i fundit mbetet e disponueshme. Firmware-i origjinal shkarkohet akoma nga interneti.

Në ekranin e përditësimit, **Bootloader-at e ruajtur** mban paketa për deri në 5 modele (një version për model) për vende pa internet. Një paketë e ruajtur përdoret automatikisht. Kur del një version më i ri, **Përditëso** e shkarkon për modelet e ruajtura, **Zëvendëso** ndërron një model me një tjetër dhe **Fshi** liron vend. Sillni firmware-in tuaj.

Kur ruani, zgjidhni **modelin dhe versionin**. Kur del një më i ri, ekrani i përditësimit pyet nëse ta shkarkojë për të gjitha modelet e ruajtura, për një, ose jo tani. **Bootloader me dorë** (një pllakë nRF52 e bërë në shtëpi ose pa model të njohur) ju lejon të zgjidhni një model dhe version, ta shkarkoni një herë ose ta ruani, dhe ta instaloni me firmware-in tuaj. Emri i modelit nuk kontrollohet atëherë: një zgjedhje e gabuar mund ta bëjë pajisjen të papërdorshme.

**nRF me kabllo** (Android dhe kompjuter): me një pajisje nRF52, të lidhur ose të zgjedhur nga lista, ekrani i përditësimit ofron **Përditëso bootloader-in** dhe **Fshi** (vetëm fshirje, ose fshirje dhe instalim i firmware-it). Aplikacioni e rinis vetë pajisjen në modalitetin e përditësimit (e lidhur, ose e zgjedhur nga lista e porteve); nëse nuk shfaqet disk, shtypni RESET dy herë. Pastaj zgjidhni diskun. Përmes Bluetooth një bootloader mund të instalohet edhe te një pajisje e zgjedhur pa lidhje (**Përditëso bootloader-in**).

**Fshirja nRF52 përmes Bluetooth (të gjitha versionet).** Butoni **Fshi** punon edhe përmes Bluetooth, gjithashtu në iPhone/iPad dhe pa internet: aplikacioni dërgon programin e vet të vogël, që pastron cilësimet, kanalet, çelësat, listën e nyjeve dhe çiftimet në një nRF52840, pastaj instalon firmware-in ose e lë pajisjen në modalitetin e përditësimit. Bootloader-i nuk preket; memoria e jashtme nuk fshihet. Para çdo fshirjeje (edhe me kabllo) aplikacioni pyet edhe një herë dhe ju duhet të shënoni një kutizë. Nuk është provuar në një pajisje.

Përditësimi: një pajisje që rinisët gjatë shkrimit në disk nuk raportohet më si dështim; një këshillë për të hequr USB gjatë një përditësimi bootloader-i. Cilësia e ajrit: indekset VOC dhe NOx.

Deri në 5 publikime zyrtare të firmware-it mund të ruhen për terren nën ingranazhin e ekranit të përditësimit; me kabllo aplikacioni ofron të instalojë firmware-in pas bootloader-it.

Skedarët e fshirjes ruhen bashkë me bootloader-at nën ingranazh.

Ekrani ka një buton të vetëm **Përditëso bootloader-in**; zgjedhja e modelit dhe versionit me dorë hapet nga dritarja e tij (menjëherë përmes Bluetooth). **Fshi** është gri kur nuk mund të përdoret.

Përmes Bluetooth butoni **Përditëso bootloader-in** e rinis vetë pajisjen në modalitetin e përditësimit (të gjitha versionet).

Bootloader-at e ruajtur hapen nga **ingranazhi** në shiritin e sipërm të ekranit të përditësimit, me çdo pajisje (edhe ESP32) ose pa asnjë.

**Kujdes:** një bootloader i gabuar, i dëmtuar ose më i vjetër mund ta bëjë pajisjen të papërdorshme përgjithmonë. Një version tjetër ose skedari juaj kërkon "E kuptoj rrezikun". Aplikacioni nuk mund të kontrollojë që skedari juaj i përshtatet pllakës.

Aplikacioni pyet gjithashtu çfarë të instalohet pas bootloader-it: **skedarin tuaj OTA .zip** ose publikimin origjinal. Origjinali instalohet vetëm kur e zgjidhni, pas një paralajmërimi që firmware-i tjetër (p.sh. MT_SW_FIRMWARE) do të humbiste disa funksione. Kur pajisja punon me firmware më të ri se ai zyrtar, ofrohet vetëm skedari juaj.

Hiqeni kablloin USB para se të nisni. Me kabllon të lidhur, bootloader-i i ri del si disk përditësimi, jo përmes Bluetooth, dhe aplikacioni nuk mund ta dërgojë firmware-in.

Aplikacioni e dërgon bootloader-in e ri përmes Bluetooth, pastaj instalon skedarin tuaj ose publikimin origjinal, sepse shkrimi i bootloader-it e fshin atë. E gjithë përmirësimi zgjat rreth 10 minuta. Më pas rreshti **Bootloader** tregon publikimin më të fundit.

Para shkrimit, aplikacioni verifikon shkarkimin dhe lexon emrin e pllakës nga bootloader-i. Nëse paketa dështon verifikimin, asgjë nuk shkruhet. Përmes Bluetooth përmirësimi punon vetëm në një bootloader që përdor DFU të Trashëgimisë. Në çdo tjetër përditësimi ndalet pa shkruar asgjë, dhe aplikacioni tenton ta kthejë nyjen te firmware-i i saj. Nëse qëndron në modalitetin e përditësimit, shihni [Përditësimi u ngec](#përditësimi-u-ngec). Nëse bootloader-i emëron një pllakë tjetër ose asnjë, asgjë nuk shkruhet dhe nyja rinisët në firmware-in e vet.

Një nyje që nuk kthehet përmes Bluetooth pasi shkruhet bootloader-i mund të përfundohet në njërën nga dy mënyrat: instaloni firmware-in nga disku i saj i përditësimit përmes USB, ose hiqeni, rivendoseni, dhe përdorni **Vazhdo përditësimin e firmware-it** te skeda **Lidh**.

### Çfarë bën bootloader-i nRF52

Versioni 2.6.0 dhe ai më i ri i Bootloader-it nRF52 të Meshtastic bën sa vijon ndërsa disku i përditësimit është i ngritur.

- **Kopja rezervë.** `CURRENT.UF2` në disk është një kopje e firmware-it të instaluar. Kopjojeni jashtë për ta ruajtur, ose mbrapsht në disk për ta ri-instaluar.
- **Ekrani.** Te një nyje me ekran, titulli shkruan BOOTLOADER, ERASE, WRONG FILE ose NO FIRMWARE, dhe një shirit progresi tregon kopjimin.
- **Raporti i defektit.** Pas një defekti bootloader-i e regjistron një herë, dhe aplikacioni shfaq **Bootloader-i raportoi një defekt:** me vlerat `id`, `pc` dhe `info` herën e parë që lexon diskun gjatë një përditësimi USB.
- **Skedar i gabuar.** Një skedar firmware-i që pllaka nuk mund ta marrë refuzohet si WRONG FILE.
- **Kopjim i ndërprerë.** Nëse kablli hiqet gjatë kopjimit, nyja nuk ka firmware. Lidheni sërish dhe kopjoni firmware-in edhe një herë.
- **Pritje.** Pas 6 minutash pa aktivitet përditësimi, një nyje me firmware e nis atë. Një nyje pa firmware vazhdon të presë.
- **Pllaka me një buton.** T1000-E dhe MeshTracker X1 nuk kanë buton rivendosjeje. Mbajeni butonin rreth 3 sekonda ndërsa nyja ndizet për të hyrë në modalitetin e përditësimit. Nxirreni diskun nga kompjuteri për të dalë pa kopjuar një skedar. Përditësimi USB i aplikacionit nuk ka nevojë për buton.

### Opsione të tjera ngarkimi

Për rikuperim ose kur as OTA as USB brenda aplikacionit nuk janë të disponueshme:
- Përdorni [Flasher-in web të Meshtastic](https://flasher.meshtastic.org)
- Ose [mjetin CLI të Meshtastic](https://meshtastic.org/docs/getting-started/flashing-firmware) në kompjuter

## Kanalet e versioneve

| Kanali | Përshkrimi |
|---------|-------------|
| Stabil | I rekomanduar për shumicën e përdoruesve; publikime të testuara |
| Alfa | Publikime paraprake; mund të përmbajnë gabime |
| Skedar lokal | Ngarko një skedar firmware-i që zgjidhni vetë, në vend të një publikimi të shkarkuar. Butoni thotë **Zgjidh skedarin lokal**, dhe aplikacioni ju kërkon të konfirmoni emrin e skedarit para ngarkimit |

## Lista para përditësimit

Para se të përditësoni:
- [ ] Bateria mbi 50%, e rekomanduar. Aplikacioni vetë refuzon të nisë një përditësim vetëm kur nyja raporton 10% ose më pak
- [ ] Një lidhje e qëndrueshme me metodën me të cilën po përditësoni: Bluetooth, Wi-Fi ose USB
- [ ] Shënoni cilësimet tuaja aktuale (mund të rivendosen te ndryshimet e mëdha të versionit)
- [ ] Kontrolloni shënimet e versionit për ndryshime që prishin përputhshmërinë
- [ ] Përditësoni vetë aplikacionin MT_SW, para ose së bashku me përditësimet e firmware-it, për përputhshmëri

## Pas përditësimit

Pasi firmware-i shkruhet, aplikacioni verifikon përditësimin dhe pret që pajisja të kthehet në linjë:

![Rinisja e pajisjes suaj ndërsa aplikacioni pret që të rilidhet](../../assets/screenshots/firmware_verifying.png)

Kur përditësimi të ketë sukses:
- Nyja rinisët automatikisht
- Lidhja Bluetooth rivendoset
- Kontrolloni që cilësimet tuaja të jenë të paprekura
- Konfirmoni versionin e ri te kartela e pajisjes në krye të ekranit të Përditësimit të firmware-it — shfaqet edhe në faqen e detajeve të nyjes dhe në ekranin e Lidhjeve

![Përditësimi i firmware-it u krye me sukses](../../assets/screenshots/firmware_success.png)

## Zgjidhja e problemeve

### Përditësimi u ngec

Nëse përditësimi duket i ngrirë:
- Jepini një minutë. Pasi shkruan imazhin, aplikacioni pret deri në **60 sekonda** që nyja të kthehet dhe të raportojë versionin e ri, prandaj një pauzë në hapin e verifikimit është e pritshme.
- Nëse është ende i ngecur pas kësaj, fikeni dhe ndizeni nyjen.
- Provoni përsëri përditësimin.

Mesazhi **Verifikimi skadoi. Pajisja nuk u rilidh në kohë.** do të thotë se imazhi u shkrua, por nyja nuk u kthye brenda këtij intervali. **Provo përsëri** pret sërish nyjen pa shkruar asgjë, dhe **U krye** mbyll ekranin. Nëse nyja akoma nuk kthehet, fikeni dhe ndizeni, pastaj hapni sërish ekranin e Përditësimit të firmware-it dhe kontrolloni versionin te kartela e pajisjes përpara se të ri-ekzekutoni përditësimin.

### Përditësimi nuk u përfundua

Kur një përditësim ndalet, ekrani shkruan **Përditësimi nuk u përfundua** me atë që duhet të bëni më pas. Kur e vetmja shpjegim është një gabim teknik, thotë se përditësimi u ndal para se të përfundonte, dhe **Detajet** tregon atë gabim. **Provo përsëri** kontrollon sërish nyjen; kur një përditësim Bluetooth e ka lënë atë duke pritur në modalitetin e përditësimit, ekrani ofron përditësimin e rikuperimit.

![Gabimi i përditësimit të firmware-it](../../assets/screenshots/firmware_error.png)

### Pajisja juaj nuk hyri në modalitetin e përditësimit

Një pajisje nRF52 me bootloader më të vjetër se 2.6.0 shpesh rinisët direkt te firmware-i i saj kur një përditësim Bluetooth i kërkon të presë në modalitetin e përditësimit. Ekrani e thotë këtë kur plotësohen të gjitha këto: pajisja e pranoi kërkesën e rinisjes nga përditësimi Bluetooth, asnjë skanim nuk e gjeti pastaj në modalitetin e përditësimit, bootloader-i i saj është më i vjetër se 2.6.0 ose nuk raportohet, dhe aplikacioni ka një bootloader më të ri për atë pllakë. Përmirësoni bootloader-in përmes USB, pastaj provoni sërish përditësimin Bluetooth: në Android, lidhni pajisjen me aplikacionin me kabllo dhe prekni **Përmirëso bootloader-in** te **Përditësimet e firmware-it**; nga një kompjuter, ndiqni [Përditësoni bootloader-in nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), udhëzuesi që hapet me **Mëso më shumë**. Nëse bootloader-i është tashmë i fundit, harroni pajisjen te cilësimet Bluetooth të telefonit, çiftoni sërish dhe provoni: një çiftim i vjetër mund ta mbajë gjithashtu pajisjen jashtë modalitetit të përditësimit.

### Pajisja nuk nisët pas përditësimit

Një përditësim Bluetooth që ndalet në mes mund ta lërë nyjen duke pritur në modalitetin e bootloader-it. Ndërsa aplikacioni është i shkëputur, skeda **Lidh** shfaq atëherë një kartelë **Përfundo përditësimin** me emrin e nyjes. Prekni **Vazhdo përditësimin e firmware-it** dhe mbajeni nyjen afër që aplikacioni ta ri-ngarkojë, ose mbylleni kartelën nëse përditësimi nuk mund të përfundohet nga telefoni.

Nëse aplikacioni ju tha se përditësimi Bluetooth nuk mund të përfundohej, ndiqeni udhëzimin që dha: lidheni nyjen përmes USB dhe ruajeni firmware-in në diskun e saj të përditësimit. Një mjet serik DFU si `adafruit-nrfutil` funksionon edhe nga një kompjuter. Një bootloader nRF që del nga fabrika nuk mund ta përfundojë me siguri një përditësim në ajër të ndërprerë.

Te Bootloader-i nRF52 i Meshtastic 2.6.0 dhe ai më i ri, një përditësim Bluetooth i ndërprerë mund të nisë nga e para, dhe vendi ku pret nyja varet nga energjia e saj:

- Me bateri, pret përditësimin Bluetooth, kështu që **Vazhdo përditësimin e firmware-it** mund ta arrijë.
- E lidhur me një kompjuter, shfaq NO FIRMWARE dhe del si disku i përditësimit, jo përmes Bluetooth. Kopjoni `.uf2` të firmware-it të pllakës suaj në disk, ose përdorni [Flasher-in në web](https://flasher.meshtastic.org). Hiqeni për të vazhduar përmes Bluetooth. Përditësimi USB i aplikacionit nuk mund të nisë këtu.

Përndryshe, nëse nyja juaj nuk niset:
1. Provoni lidhjen përmes USB me një kompjuter
2. Përdorni flasher-in në web në modalitetin rikuperim/DFU
3. Ngarkoni një version firmware-i që dihet se punon
4. Kontrolloni kanalin Discord të projektit origjinal për hapa rikuperimi specifikë të pajisjes

### Paralajmërimet e përputhshmërisë

Kur lidhet, aplikacioni krahason firmware-in e nyjes me dy pragje dhe reagon ndryshe ndaj secilit:

| Versioni i firmware-it | Çfarë shihni | Çfarë ndodh |
|---|---|---|
| Nën **2.3.15** | **Nevojitet përditësim i firmware-it.** | Aplikacioni shkëputet nga nyja. Nuk punon me firmware kaq të vjetër. |
| Nga **2.3.15** deri, pa përfshirë, **2.5.14** | **Nevojitet përditësim i firmware-it** | Nyja mbetet e lidhur, por dialogu bllokon pjesën tjetër të aplikacionit deri sa të përditësohet firmware-i. Emëron versionet e instaluar, minimale dhe më të fundit stabile. **Përditëso firmware-in** hap ekranin e Përditësimit të firmware-it; **Shkëput** e shkëput nyjen. |
| **2.5.14** ose më i ri | Asgjë | — |

Një tekst versioni që aplikacioni nuk mund ta lexojë injorohet, në vend që të trajtohet si i vjetër, kështu që një lexim kalimtar nuk shkëput kurrë një nyje që punon.

## Tema të lidhura

- [Lidhjet](connections) — rilidhja pas një përditësimi të firmware-it
- [Udhëzuesi për ngarkimin e firmware-it](https://meshtastic.org/docs/getting-started/flashing-firmware) — udhëzuesi i plotë i ngarkimit të firmware-it në meshtastic.org
- [Pajisjet e mbështetura](https://meshtastic.org/docs/hardware/devices) — kontrolloni përputhshmërinë e firmware-it sipas pajisjes
- [FAQ](https://meshtastic.org/docs/faq/) — pyetjet e shpeshta në meshtastic.org
