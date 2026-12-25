---
title: Harta dhe pikat e referimit
parent: Udhëzuesi i përdoruesit
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Harta dhe pikat e referimit

Ekrani i Hartës shfaq pozicionet gjeografike të nyjeve në mesh-in tuaj, bashkë me pikat e referimit të ndara.

Në aplikacionin web harta, hartat e nyjeve, gjurmët, harta e traceroute dhe harta e zbulimit punojnë mbi MapLibre, dhe [Planifikuesi i vendit](#planifikuesi-i-vendit) dhe [shtresat e hartës](#shtresat-e-hartës) punojnë edhe ato atje. Skedarët e importuar dhe vlerësimet e mbulimit zgjasin deri sa të rifreskoni ose mbyllni skedën e shfletuesit, dhe skedarët `.kmz` nuk mund të importohen. Hartat jashtë linje dhe shkarkimet e terrenit janë vetëm në aplikacionet Android dhe për kompjuter.

## Pamja e hartës

Harta shfaq:
- **Pozicionet e nyjeve** — shenja me ngjyra për çdo nyje që raporton vendndodhje
- **Pikat e referimit** — pika interesi të ndara
- **Pozicioni juaj** — vendndodhja juaj aktuale GPS

### Shenjat e nyjeve

Çdo nyje që raporton një pozicion shfaqet si një shenjë **çipi i nyjes** që tregon emrin e shkurtër të nyjes. Çipi ka ngjyrën e identitetit të vet të nyjes (një ngjyrë e qëndrueshme e nxjerrë nga numri i nyjes) — i njëjti çip që përdoret në listën e nyjeve, kështu që një nyje duket njësoj kudo. Ngjyra e shenjës **nuk** tregon statusin në linjë/jashtë linje. Kur pozicioni i një nyjeje përditësohet drejtpërdrejt, shenja e saj pulson shkurtimisht. Prekja e një çipi hap detajet e asaj nyjeje.

### Kontrollet e hartës

- **Zmadhimi** — me shtypje me dy gishta ose me butonat +/-
- **Lëvizja** — tërhiqni për të eksploruar
- **Qendra** — prekni butonin e vendndodhjes për të ndjekur pozicionin tuaj
- **Prekja e nyjes** — prekni një shenjë nyjeje për të parë detajet

Shiriti lundrues i veglave ofron qasje të shpejtë te busulla, zgjedhësit e llojit dhe shtresave të hartës, filtrat e nyjeve, Planifikuesi i vendit dhe gjurmimi i vendndodhjes. Prekni busullën për ta orientuar sërish me veriun lart, ose prekni butonin e vendndodhjes për të ndjekur pozicionin tuaj aktual. Ndërsa harta ju ndjek, busulla në vend të kësaj e ndez dhe e fik kyçjen e drejtimit, kështu që harta rrotullohet me telefonin. Te versionet **Google Play** i bashkohet edhe një buton rifreskimi ndërsa shfaqet një shtresë rrjeti; te **FOSS** dhe **Kompjuteri**, rifreskoni një shtresë rrjeti nga rreshti i vet në fletën e shtresave.

![Shiriti lundrues i hartës me kontrollet e busullës, filtrit, rifreskimit dhe vendndodhjes](../../assets/screenshots/map_controls_overlay.png)

### Filtrimi i hartës

Prekni butonin e filtrit në shiritin lundrues për të hapur **Filtro hartën**. **Shfaqja** kontrollon çfarë vizatohet: **Vetëm të preferuarat**, **Shfaq pikat e referimit**, **Shfaq rrathët e saktësisë**, dhe një rrëshqitës që fsheh nyjet nga të cilat nuk është dëgjuar së fundmi. **Rolet e nyjeve** është një çip për çdo rol pajisjeje, plus **Të gjitha** për të shfaqur çdo rol; një çip i zgjedhur do të thotë se ai rol shfaqet. **Nyjet** e ngushton edhe më shumë me **Fshih nyjet jashtë linje**, **Shfaq vetëm nyjet e drejtpërdrejta**, **Vetëm të nënshkruara**, **Vetëm të enkriptuara**, **Përjashto MQTT**, **Shfaq nyjet e injoruara**, dhe **Përfshi të panjohura** — të njëjtat rregulla si [ndërruesit e filtrit](nodes) të listës së nyjeve.

Një pikë në butonin e filtrit do të thotë se të paktën një filtër po fsheh nyje — kontrolloni atë përpara se të konkludoni se mesh-i është i heshtur. Fikja e **Shfaq pikat e referimit** fsheh çdo pikë referimi, duke përfshirë edhe tuajat. **Shfaq nyjet e injoruara** i shton ato në hartë në vend që të shfaqë vetëm ato — ndryshe nga **Shfaq vetëm nyjet e injoruara** të listës së nyjeve.

## Pamja AR e mesh-it

Pamja e mesh-it vizaton nyjet dhe pikat e referimit mbi kamerën e telefonit, secila në drejtimin dhe lartësinë ku ndodhet, me largësinë e saj dhe moshën e pozicionit të saj. Ajo ka nevojë për kamerën e pasme dhe një sensor orientimi, prandaj shfaqet vetëm në telefonët Android që i kanë të dyja, si te versionet Google Play ashtu edhe FOSS. Nuk është e disponueshme në Kompjuter. Kur hapet, kërkon qasje në kamerë dhe pastaj në vendndodhje.

Prekni butonin e pamjes së mesh-it (**Hap pamjen e mesh-it**) mes butonave të hartës, pranë planifikuesit, për të parë të gjithë mesh-in. Pamja hapet fillimisht si **panorama e terrenit**: horizonti përreth, siç shihet nga vendi ku ndodhet nyja juaj (pozicioni dhe lartësia e saj), me nyjet e vendosura përballë tij. Vendin e ndryshoni me butonin "Nga": nyja juaj (parazgjedhja), ky telefon, çdo nyje tjetër me pozicion, ose një pozicion të shkruar me dorë. Lartësia e antenës llogaritet si parazgjedhje nga lartësia mbi nivelin e detit të nyjes ("Nga nyja") dhe mund të caktohet me dorë (2, 5, 10, 20, 30 m). Nyjet vizatohen si në hartë (një shenjë me ngjyrë me emrin e shkurtër), me një kontur **jeshil** kur qëndrojnë mbi kreshtën përballë tyre dhe **të kuq** kur një kreshtë i fsheh. Tërhiqni për të rrotulluar pamjen, zgjidhni gamën e terrenit (2, 5, 15, 25, 40, 80 ose 100 km; ajo vetëm ngarkon terrenin), dhe veç e veç "Nyjet deri në" (25, 50, 100, 200, 500 ose 1000 km; 100 km si parazgjedhje; nyjet përtej gamës së terrenit vizatohen akoma dhe fshihen vetëm nga kodrat brenda terrenit të ngarkuar), dhe prekni një nyje për të hapur detajet e saj. "Opsionet" cakton lartësinë e antenave të nyjeve të shfaqura, faktorin e horizontit radio (4/3, ose 1 për një faktor krejt gjeometrik), fushën e shikimit (60°–360°), dhe shfaqjen vetëm të nyjeve në shikim dhe të emrave. Te "Opsionet" mund të ndezni edhe **Ndërtesat** (fikur si parazgjedhje): horizonti ngrihet nga ndërtesat e OpenStreetMap. I shkarkoni një herë ("Shkarko ndërtesat", përreth pajisjes tuaj të lidhur: çdo ndërtesë deri në 15 km, vetëm ato të larta — tetë kate ose 20 m e lart — në 25, 50 ose 100 km), dhe lexohen nga pajisja, kështu që hapja e panoramës mbetet e shpejtë; "Fshi ndërtesat e ruajtura" i heq ato. Është vetëm gjeometri: një nyje në shikim mund të jetë akoma jashtë rrezes radio, çfarë vendos profili i lidhjes te planifikuesi. Terreni vjen nga i njëjti burim si planifikuesi (nevojitet interneti) dhe metoda nga pamja e Horizontit të MeshRF (GPL-3.0). Ikona e kamerës lart kalon te pamja e kamerës e përshkruar më poshtë, dhe nga kamera kthehet te panorama. Një gjurmë ose një traceroute hapet drejt e në pamjen e kamerës. Pamja filtrohet nga të njëjtat cilësime **Filtro hartën** si harta. Menuja e prekjes së gjatë të listës së nyjeve, faqja e detajeve të një nyjeje, fleta e busullës së saj, regjistri i pozicionit të saj dhe harta e traceroute gjithashtu e hapin pamjen. Të hapur nga një nyje, shfaq vetëm atë nyje, plus gjurmën ose rrugën nga e cila keni ardhur. Panorama rrotullohet me telefonin (butoni **Busulla**; prekja e pamjes e fik busullën që të shikoni me dorë). Butoni **Lëviz** shfaq të njëjtën hartë si ajo kryesore (harta bazë, zmadhimi, nyjet si shenja me ngjyra) me një kryq në mes: zhvendoseni dhe lëshoni, dhe panorama vizatohet sërish nga vendi i ri, kudo në zonë (**Kthehu te nyja ime** rikthen vendin e parazgjedhur). Ndërrimi **Vetëm të preferuarat** te "Opsionet" shfaq vetëm nyjet e preferuara. Nyjet që nuk raportojnë një pozicion të saktë marrin **rrathë saktësie**: një rreth në tokë në hartën e lëvizjes, një elips me madhësinë e pasigurisë në panoramë; fikini te "Opsionet". Gama, lartësitë e antenave, faktori i horizontit radio dhe gama e nyjeve mbahen mend. Pamja përdor të njëjtat ngjyra si pjesa tjetër e aplikacionit. "Opsionet" mbajnë edhe **Terrenin jashtë linje**: butoni "Ruaj terrenin" ruan në pajisje terrenin rreth vendit nga ku shikoni, për çdo gamë deri te ajo e zgjedhur te "Sa terren të ruhet" (2, 5, 15, 25, 40, 80 ose 100 km; 100 km si parazgjedhje) (zë nga rreth dhjetë deri në disa dhjetëra MB, dhe madhësia shfaqet). Terreni i ruajtur punon pa internet, dhe panorama dhe planifikuesi i lidhjes e përdorin të dy; "Fshi terrenin e ruajtur" e heq. Pamja e terrenit (kreshta të butësuara, mjegulla e luginave, tekstura e shkëmbit, pyjet, drita e ngrohtë e diellit të ulët) varet nga cilësimi **Cilësia e panoramës** te "Më shumë opsione": _Automatike_ (parazgjedhja: fillon me më të mirën dhe zbret vetë kur imazhi ngec), _Më e mira_, _Shumë e mirë_ ose _E mirë_ (e lehtë). Një zgjedhje manuale e fik modalitetin automatik. Kreshtat kanë një gradient xhami me kontur të lehtë; tekstura e shkëmbit dhe e pyjeve (kokrrizë dhe pyll i errët në shpatet) ndizet veç e veç me cilësimin **Tekstura e shkëmbit dhe e pyllit** (fikur si parazgjedhje).

- **Prekni** një nyje për të hapur faqen e saj të detajeve, ose një pikë referimi për të hapur informacionin e saj.
- **Prekja e gjatë** e një nyjeje ose pike referimi për ta gjetur. Pamja tregon sa të kthehet dhe të ngrihet, telefoni bën zë kur i afroheni më shumë, dhe pulson një herë kur jeni në objektiv.
- Një nyje, pozicioni i së cilës ka pasiguri që mbulon vendin tuaj, nuk ka drejtim të qartë, prandaj shkon në radarin në fund. Drejtoni telefonin poshtë për ta zmadhuar radarin.
- Gardhet gjeografike të pikave të referimit kanë kontur, dhe pamja thotë kur jeni brenda njërit.
- Sesionet e [matjes së sinjalit](#matja-e-sinjalit) që shfaqen në hartë vizatohen në tokë rreth jush, me të njëjtat ngjyra, deri në rreth 300 m. Ndërsa një matje regjistron, pamja e thotë këtë me numrin e leximeve, që të ecni një rrugë dhe të shihni mbulimin duke u mbushur.

Kur pozicioni i telefonit tuaj nuk ka lartësi mbi nivelin e detit, objektivat qëndrojnë në të njëjtin nivel me ju, dhe pamja thotë se lartësia është e përafërt. Pa qasje në kamerë, ose kur telefoni është tepër i nxehtë, pamja vazhdon si busull.

## Pikat e referimit

Pikat e referimit janë pika interesi të ndara, të dukshme për të gjithë në mesh-in tuaj.

### Krijimi i një pike referimi

Nyja juaj duhet të jetë e lidhur — harta injoron prekjen e gjatë kur nuk është, sepse ruajtja e një pike referimi do të thotë ta transmetosh atë.

1. Prekni gjatë hartën te vendndodhja e dëshiruar.
2. Shkruani një emër dhe një përshkrim opsional.
3. Zgjidhni një ikonë/emoji për pikën e referimit.
4. Prekni **Dërgo** për ta ndarë me mesh-in.

Pikat e referimit transmetohen gjithmonë te i gjithë mesh-i në kanalin kryesor. Ndryshe nga një mesazh, një pikë referimi nuk mund t'i drejtohet një kanali të vetëm, as të dërgohet si mesazh direkt.

### Vetitë e pikës së referimit

| Vetia | Përshkrimi |
|----------|-------------|
| Emri | Identifikues i shkurtër (maks. 29 karaktere) |
| Përshkrimi | Përshkrim opsional më i gjatë |
| Ikona | Emoji shenjë vizuale në hartë |
| I kyçur | Nëse është i kyçur, vetëm krijuesi mund ta ndryshojë ose fshijë |
| Skadimi | Datë dhe orë opsionale për heqje automatike |
| Gardhi gjeografik | Zonë opsionale alarmi për hyrje/dalje — shihni [Gardhet gjeografike të pikave](#gardhet-gjeografike-të-pikave-të-referimit) |

### Skadimi i pikës së referimit

Një pikë referimi mbetet deri sa të fshihet, përveç nëse ndezni **Skadon** te redaktuesi i pikës së referimit. Ndërrimi e fillon skadimin tetë orë më vonë; e ndryshoni me zgjedhësit **Data** dhe **Ora**. Kur kalon ai çast, pika e referimit hiqet, që i shkon shenjave të përkohshme si pikat e takimit, rreziqet ose vendet e takimit.

Pikat e referimit të skaduara fshihen automatikisht nga harta, që të mos e mbushin ekranin. Numërimi i skadimit bazohet në orën absolute që zgjodhët, jo në një kohëzgjatje nga çasti kur pika u krijua ose u mor.

### Gardhet gjeografike të pikave të referimit

Çdo pikë referimi mund të përcaktojë gjithashtu një **gardh gjeografik** — një zonë alarmi — që ju ose të tjerët të njoftoheni kur një nyje hyn ose del nga ai:

1. Caktoni një **rreze të gardhit gjeografik** nga çipat e gatshëm (ose **Fikur** për ta çaktivizuar), ose prekni **Cakto zonën në hartë** dhe më pas hartën në pikën deri ku duhet të arrijë rrethi rreth shenjuesit (rreze e vetme).
2. Pasi të jetë caktuar një zonë, ndizni **Njofto në hyrje** dhe/ose **Njofto në dalje**.
3. Opsionalisht aktivizoni **Vetëm të preferuarat** për ta kufizuar alarmin te nyjet tuaja të preferuara.

Meqenëse pikat e referimit (dhe gardhet e tyre gjeografike) transmetohen te i gjithë mesh-i, si parazgjedhje vetëm **krijuesi** njoftohet. Nëse dikush tjetër ju ndan një pikë referimi me gardh gjeografik, pamja e detajeve të saj ofron një zgjedhje **Më njofto për kalimet** që të merrni edhe ju alarme hyrjeje/daljeje për të.

### Menaxhimi i pikave të referimit

- Prekni një pikë referimi për të parë emrin, përshkrimin dhe rrezen e gardhit gjeografik. Te versionet **Google Play** prekja e parë hap flluskën e informacionit të shenjës — prekeni flluskën për të hapur vetë pikën e referimit
- **Pikat e kyçura** mund të ndryshohen në mesh vetëm nga nyja që i ka kyçur
- Pikat e pakyçura mund t'i redaktojë çdo anëtar i mesh-it ndërsa jeni të lidhur me një nyje — ruajtja e ricakton pikën e referimit
- Konfirmimi i fshirjes heq kopjen tuaj. Për ta hequr edhe nga harta e të tjerëve, zgjidhni **Fshi për të gjithë** te dialogu i fshirjes; ai kuadrat shfaqet vetëm për një pikë referimi që mund ta ndryshoni (e pakyçur, ose e kyçur nga ju) dhe vetëm ndërsa jeni të lidhur

## Shtresat e hartës

Prekni ikonën e shtresave në hartë për të hapur **Menaxho shtresat e hartës**. Ajo importon mbivendosjet tuaja në formatin `.kml`, `.kmz` ose GeoJSON, përfshirë mbivendosjet tokësore KMZ (imazhe me koordinata gjeografike, si pllaka topografike ose ajrore të eksportuara), që shtrihen sipas kufijve të deklaruar. Shtoni një shtresë duke zgjedhur një skedar me **Shto shtresë**, duke hapur një skedar me MT_SW, ose duke e ndarë me aplikacionin nga një aplikacion tjetër. Një skedar i hapur ose i ndarë kështu refuzohet nëse është mbi 50 MB (10 MB për GeoJSON). **Shto shtresë rrjeti** në vend të kësaj merr një emër dhe një URL `https://` që tregon një skedar KML ose GeoJSON (`http://` punon edhe në Kompjuter, por në Android vetëm për `localhost`); kjo shtresë atëherë ka butonin e vet të rifreskimit në fletë. Fleta lëviz si një faqe e vetme, kështu që lista e shtresave mbetet e arritshme nën një listë të gjatë rajonesh të shkarkuara. Te versionet **Google Play** butoni i rifreskimit të shiritit rifillon të gjitha shtresat e rrjetit të dukshme njëherësh.

Madhësia e një shtrese kufizohet për të mbrojtur memorien: një shtresë GeoJSON mbi 10 MB dhe një KML ose KMZ mbi 50 MB refuzohen në import dhe nuk vizatohen, dhe një skedar `.json` që nuk është GeoJSON refuzohet. Te versionet **Google Play**, një shtresë me më shumë detaje nga sa ka hartë vend për të vizatuar, lihet e pavizatuar, dhe një mesazh emëron shtresën.

Shtresat e importuara listohen me një ndërrues për të shfaqur/fshehur secilën dhe një opsion për ta hequr. Çdo shtresë — e importuar ose mbivendosje e integruar — ka rrëshqitësin e vet të opacitetit ndërsa është e ndezur, kështu që një mbivendosje mund të zbehet në vend që vetëm të fiket. Kjo punon te versioni Google Play, te versioni FOSS, dhe te **Kompjuteri**, që ndan të njëjtin depo shtresash dhe zgjedhësin e skedarëve.

### Planifikuesi i vendit

**Planifikuesi i vendit** vlerëson mbulimin RF për një transmetues dhe e vizaton në hartë si një mbivendosje me ngjyra. E hapni nga butoni i Planifikuesit të vendit në shiritin e hartës, ose nga faqja e detajeve të një nyjeje me **Vlerëso mbulimin** (shfaqet vetëm për nyjet me pozicion të njohur). Formulari ka katër seksione:

- **Vendi / Transmetuesi**: emri, gjerësia dhe gjatësia gjeografike, **Fuqia TX (W)**, **Frekuenca (MHz)**, **Lartësia e antenës (m)** dhe **Fitimi i antenës (dBi)**. Çipat si **Përdor vendndodhjen aktuale të nyjes** dhe **Përdor qendrën e hartës** i plotësojnë koordinatat.
- **Marrësi**: **Ndjeshmëria e marrësit (dBm)** dhe **Lartësia e marrësit (m)**.
- **Opsionet e simulimit**: **Rrezja maksimale (km)**, nga 1 deri në 150.
- **Shfaqja**: **Paleta e ngjyrave**.

Prekni **Vlerëso mbulimin** për ta nisur. Aplikacioni e llogarit vlerësimin vetë, duke përdorur modelin e përhapjes ITU-R P.1812 mbi terrenin e Mapterhorn, si në versionet Google Play, FOSS, Kompjuter dhe në aplikacionin web. Terreni shkarkohet herën e parë që vlerësohet një zonë, kështu që ky hap kërkon lidhje me rrjetin; nëse dështon, formulari kthehet me një shënim për të kontrolluar lidhjen tuaj. Vlerësimi i përfunduar shtohet nën **Menaxho shtresat e hartës** si një shtresë vlerësimi mbulimi, dhe harta lëviz te ajo.

### Matja e sinjalit

Planifikuesi i vendit parashikon mbulimin; **Matja e sinjalit** e mat atë. Ndizni **Regjistro** në fund të fletës së shtresave, pastaj ecni ose vozitni me pajisjen tuaj. Çdo paketë që pajisja dëgjon përmes LoRa regjistrohet me fuqinë e sinjalit (RSSI dhe SNR) dhe vendndodhjen e telefonit tuaj në atë çast. Matja vetëm dëgjon: nuk dërgon asgjë në mesh.

![Kontrollet e matjes së sinjalit që regjistrojnë një sesion, me legjendën e ngjyrave, ndërruesin e harta termike dhe dy sesione të listuara](../../assets/screenshots/map_signal_survey.png)

Çdo herë që ndizni **Regjistro** fillon një sesion të ri, dhe fikja e tij e mbyll. Sesioni vizatohet në hartë ndërsa regjistrohet: katrorë me ngjyra përgjatë rrugës tuaj, secili që përfaqëson leximin më të qartë të marrë brenda tij. Katrorët janë rreth 50 m të gjerë në nivelin e rrugës dhe rriten kur zmadhoni, prandaj një matje mbetet e dukshme në shkallë qyteti.

- **Ngjyrat** vlerësojnë SNR-in më të mirë të katrorit krahasuar me presetin e modemit ku u regjistrua sesioni, e njëjta vlerësim që përdor matësi i sinjalit: jeshile do të thotë e mirë, e verdhë e mesme, portokalli e dobët, dhe e kuqe shumë e dobët për t'u mbështetur. Shihni [Si punon matësi i sinjalit](signal-meter).
- **Prekni një katror** për SNR-in dhe RSSI-n e tij, sa lexime përmban, sa nyje janë dëgjuar aty, dhe kur mbërriti i fundit. Vija shkojnë nga katrori te çdo nyje e dëgjuar drejtpërdrejt aty, me ngjyrën e sinjalit të asaj nyjeje, që të shihni cila nyje mbulon cilën rrugë. Një vijë përfundon aty ku nyja raporton pozicionin e vet, me saktësinë që ndan; një nyje që nuk ndan pozicion nuk merr vijë.
- **Shfaq si hartë termike** i zëvendëson katrorët me një shkëlqim të butë në të njëjtat ngjyra. Çdo ngjyrë shkëlqen aty ku rruga kaloi nëpër katrorë me atë vlerësim, kështu që një vend ku qëndruat për një kohë nuk shkëlqen më fort se një ku kaluat me makinë. Katrorët nuk mund të preken ndërsa shfaqet harta termike.
- **Te [pamja AR e mesh-it](#pamja-ar-e-mesh-it)** sesionet e dukshme vizatohen në tokë rreth jush.
- **Sesionet** listohen nën ndërrues, më të rejat e para. Syri shfaq ose fsheh një sesion në hartë, butoni i shkarkimit eksporton leximet e tij si CSV në një skedar që zgjidhni, dhe koshi e fshin atë.

Regjistrimi është i fikur deri sa ta ndizni, dhe mbetet i ndezur deri sa ta fikni ose deri sa mbyllet aplikacioni, kështu që vazhdon të përdorë vendndodhjen ndërsa aplikacioni punon në sfond. Leximet mbahen për çdo pajisje. Ato mbeten në pajisjen tuaj përveç nëse i eksportoni, dhe përfshihen në kopjen rezervë të bazës së të dhënave. Një lexim vendoset aty ku është pajisja: nga GPS-i i vet pajisjes kur fiksimi i fundit i saj është më i ri se 15 sekonda, përndryshe nga fiksimi i telefonit tuaj nëse është më i ri se 15 sekonda dhe i saktë deri në 50 m, ose nuk raporton fare saktësi. Një pajisje me pozicion fiks, ose një GPS që raporton se është e palëvizur, vendoset te ai pozicion. Për një pajisje të lidhur përmes rrjetit, vendndodhja e telefonit përdoret vetëm kur pajisja nuk raporton pozicion të vet, sepse pajisja mund të jetë diku tjetër. Me asnjërin, asgjë nuk regjistrohet; rreshti nën **Regjistro** thotë çfarë mungon, me një buton për të dhënë qasje ose për të hapur cilësimet e vendndodhjes. Regjistrimi pauzohet edhe kur asnjë pajisje nuk është e lidhur dhe për 15 sekondat e para pas lidhjes. Matja e sinjalit punon në Android, iPhone/iPad dhe kompjuter. Një kompjuter nuk ka vendndodhje të vet, prandaj përdor vetëm pozicionin GPS të pajisjes së lidhur; deri sa pajisja të ketë raportuar një, rreshti nën **Regjistro** thotë se po pret.

## Ndarja e pozicionit

### Aktivizimi i ndarjes së pozicionit

Nyja juaj ndan pozicionin e vet GPS bazuar në:
- **Intervali i transmetimit** — ndan pozicionin me një kohëmatës fiks
- **Pozicioni i zgjuar** — ndan vetëm kur keni lëvizur mjaft larg; **Intervali minimal** cakton hapësirën më të shkurtër mes transmetimeve dhe **Distanca minimale** sa duhet të lëvizni
- **Pozicioni fiks** — publikon një gjerësi, gjatësi dhe lartësi që shkruani me dorë në vend të leximit GPS
- **Modaliteti GPS** — **Aktivizuar**, **Çaktivizuar**, ose **Nuk ekziston** në këtë harduer; ofrohet vetëm kur **Pozicioni fiks** është i fikur

Konfiguroni sjelljen e pozicionit te **Cilësimet → Konfigurimi i pajisjes → Pozicioni**, dhe ruajtja e tij rinis nyjen. Pa lidhje, ekrani hapet vetëm për lexim, me një kërkesë për t'u lidhur para se të ndryshoni çdo gjë. Për listën e plotë të fushave, shihni [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user).

### Konsiderata të privatësisë

> 🔒 **Privatësia:** Të dhënat e pozicionit transmetohen te të gjitha nyjet në kanalin tuaj. Nëse nuk doni që vendndodhja juaj të ndahet, vendosni **Modaliteti GPS** në **Çaktivizuar**, ose përdorni një **Pozicion fiks** diku tjetër. Për të vazhduar ndarjen e një pozicioni pa u gjetur saktësisht, redaktoni kanalin te **Cilësimet → Kanalet**, fikni **Vendndodhjen e saktë**, dhe caktoni rrëshqitësin nën të — atëherë kanali publikon një zonë të përafërt, shfaqur si ± një distancë, në vend të një pike të saktë. Një kanal që nuk është enkriptuar me siguri (një çelës një-bajtësh, çelësi i parazgjedhur, ose pa çelës në kanalin kryesor ose në një kanal dytësor kur kryesori është një nga këto) nuk mund të mbajë vendndodhje të saktë: ndërruesi çaktivizohet me "Nuk ofrohet në një kanal që nuk është enkriptuar me siguri", dhe rrëshqitësi ndalet te 15 bit.

## Burimet e hartës

Çdo version ofron një zgjedhës të hartës bazë nga shiriti i hartës. Versionet **Google Play** hapen me llojet e
vetë hartës së Google; versionet **FOSS** dhe **Kompjuteri** hapen me stilet vektoriale të MapLibre. Më poshtë në zgjedhësin e hartës
bazë, të tre ofrojnë të njëjtat harta bazë rastër:

| Harta bazë | Shënime |
| --- | --- |
| Normale / Satelitore / Terreni / Hibride | Vetëm Google Play — llojet e vetë hartës së Google |
| Liberty | Parazgjedhja në FOSS dhe Kompjuter. Hartë vektoriale rrugësh |
| Positron | Vetëm FOSS dhe Kompjuter. Hartë vektoriale me kontrast të ulët; i mban shenjat e nyjeve të lexueshme mbi të |
| Dark | Vetëm FOSS dhe Kompjuter. Hartë vektoriale e përshtatshme për tema të errëta |
| OpenStreetMap | Pllaka klasike rrugësh rastër |
| OpenTopoMap | Topografike rastër |
| USGS Topo / USGS Imagery | Vetëm mbulimi i SHBA-së |
| Esri Topo / Esri Imagery | Imazhe topografike dhe satelitore |

Mbivendosjet mund të ndizen mbi çdo hartë bazë, nga fleta e shtresave:

- **Radari i motit** — reflektiviteti NOAA NEXRAD (mbulimi i SHBA-së)
- **Hijëzimi i reliefit** — relievi i terrenit nga një burim pllakash në internet, vetëm në **FOSS** dhe **Kompjuter**; Google
  Play e vizaton hijëzimin nga terreni i shkarkuar jashtë linje në vend të kësaj. E dobishme për të kuptuar pse dështon një
  lidhje, sepse rrezja LoRa kufizohet nga terreni

### Shtimi i burimit tuaj të pllakave

Çdo pikë fundore pllakash XYZ mund të shtohet si hartë bazë, në çdo version dhe në kompjuter. Hapni **Menaxho
burimet e pllakave personale** në fund të zgjedhësit të hartës bazë dhe ngjitni një model URL duke përdorur `{z}`,
`{x}` dhe `{y}` — plus `{s}` nëse ofruesi përdor nënshtjellime rrotulluese. Për shembull, një shërbim kombëtar hartash:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Në **Android** modeli duhet të përdorë `https://`; `http://` i thjeshtë punon vetëm për `localhost`.

Pllakat ruhen në disk, kështu që lëvizja nuk shkarkon sërish atë që sapo keni shikuar.

Në **Android**, e njëjta faqe importon edhe një arkiv lokal `.mbtiles` për përdorim krejtësisht jashtë linje.

Te versionet **FOSS**, zgjidhni së pari një hartë bazë vektoriale — Liberty, Positron ose Dark — sepse një shkarkim përcaktohet
mbi një stil vektorial, dhe **Fillo shkarkimin** mbetet i çaktivizuar mbi një rastër. Përfshini në ekran zonën që doni, pastaj
prekni **Fillo shkarkimin** te seksioni **Menaxheri i fshehtinës** i fletës së shtresave: kjo krijon një paketë të pauzuar që mbulon
zmadhimin aktual plus dy nivele më të thella. Shtypni butonin e luajtjes te rreshti i paketës për ta shkarkuar. Ndërsa hapet baza e
të dhënave jashtë linje, seksioni shfaq një shirit progresi. Nëse nuk mund të hapet, seksioni thotë **Hartat jashtë linje nuk
janë të disponueshme në këtë pajisje** dhe **Fillo shkarkimin** mbetet i çaktivizuar. Nëse zona nuk mund të ruhet, seksioni thotë
**Nuk u ruajt kjo zonë për përdorim jashtë linje**.

Te **Google Play**, seksioni **Menaxheri jashtë linje** i fletës së shtresave shkarkon rajonet e veta jashtë linje — ujërat,
rrugët dhe kufijtë administrativë të nxjerrë nga grupi publik i hartës bazë Protomaps, të vizatuar drejtpërdrejt si forma
harte në vend të pllakave rastër. Përfshini zonën që doni, prekni **Fillo shkarkimin**, dhe kur të përfundojë ndizni **Shfaq
në hartë** për ta vizatuar. Ndërrimi është fikur si parazgjedhje, kështu që një shkarkim kurrë nuk e mbulon hartën e
drejtpërdrejtë pa leje. Pa rrjet, ai gjithashtu emëron vendet dhe trupat ujorë në pamje. **Kompjuteri** nuk ka shkarkime të hartës bazë jashtë linje, edhe pse terreni jashtë linje që përshkruhet më
poshtë punon atje.

### Terreni jashtë linje

Hijëzimi i reliefit dhe kurbat e lartësisë mund të shkarkohen edhe për përdorim jashtë linje, kështu që një zonë
e shkarkuar ende tregon pse dështon një lidhje kur nuk ka rrjet. Të dhënat e terrenit vijnë nga Mapterhorn
dhe jepen si burim në hartë. Te **Google Play**, çdo rajon i shkarkuar në listën **Menaxheri jashtë linje** ka një buton
**Shkarko terrenin**. Terreni i lidhet atij rajoni dhe ndan kufirin e tij të hapësirës, dhe një zonë shumë e
madhe për terrenin ju kërkon të zmadhoni ose të zgjidhni një rajon më të vogël. Pasi shkarkohet terreni, butoni zëvendësohet me
ndërrues **Hijëzimi i reliefit** dhe **Kurbat**, të dy të fikur deri sa t'i ndizni. Hijëzimi vizatohet me forcë të plotë deri
një nivel zmadhimi më larg se terreni më i thellë i shkarkuar për atë pikë, zbehet në gjysmë forcë dy nivele më larg dhe
zhduket në tre; kurbat vazhdojnë të vizatohen. Te **Google Play**, ndezja e **Hijëzimit të reliefit** ofron edhe **Hijëzo luginat**, e fikur si
parazgjedhje, që i errëson luginat dhe gjerat sipas sa pak qiell shohin, në cilëndo anë që drejtohen ndaj dritës. Te versionet **FOSS**
dhe **Kompjuteri**, fleta e shtresave ka një seksion të vet **Terreni jashtë linje**: përfshini zonën, prekni **Fillo shkarkimin**, dhe hijëzimi
dhe kurbat vizatohen automatikisht që nga atëherë, kurdo që zona e shkarkuar është në pamje.

### Kalimi jashtë linje

Një pilulë që thotë **Jashtë linje — po shfaq të dhëna të fshehura të hartës** shfaqet mbi hartë sa herë që pajisja nuk ka lidhje
me rrjetin. Te versionet **Google Play**, nëse keni importuar një arkiv lokal `.mbtiles`, harta kalon automatikisht te ai
në momentin që rrjeti bie — pa ndërrues për t'u kujtuar — dhe kthehet kur rilidheni, me kusht që
në mes të mos keni zgjedhur vetë një hartë tjetër bazë. Te versionet **FOSS**, një zonë jashtë linje e shkarkuar
vazhdon të vizatohet vetvetiu; pilula atje është vetëm informative. **Kompjuteri** shkarkon terren jashtë linje, por jo paketa hartash
bazë, prandaj edhe pilula atje është vetëm informative.

## Tema të lidhura

- [Nyjet](nodes) — shikoni dhe filtroni listën e nyjeve tuaja
- [Matjet e nyjes](node-metrics) — cilësia e sinjalit dhe historiku i pozicionit për nyje individuale
- [Zbulimi i mesh-it lokal](discovery) — traceroute dhe informacioni i fqinjëve për të kuptuar topologjinë e mesh-it
- [Njësitë dhe gjuha](units-and-locale) — formatet e shfaqjes së distancës dhe koordinatave

## Shtresa e përhapjes

Cilësimet e shtresave të hartës kanë një seksion **Përhapja (parashikimi i motit)**: një shtresë me ngjyra tregon ku moti zgjat rrezen e brezit tuaj radio. Ka një zgjedhje llojesh, një rrëshqitës tejdukshmërie, një rrëshqitës orësh (një parashikim 24-orësh) dhe rifreskim automatik. Përshkrimi: [Veçoritë MT_SW](mt-sw-features). Të dhënat: Open-Meteo.com (CC BY 4.0). Parashikimi shkarkohet për **zona**: mund të shtoni disa (deri në 8), më të vogla, më të mëdha, më të detajuara ose më pak të detajuara (**Shto zonë për këtë pamje**, me zgjedhjen e detajit: normal, i detajuar, shumë i detajuar). Zonat mund të mbivendosen; aty ku ndodh kjo, ajo me rrjetën më të imët vizatohet sipër. Secila zonë mund të emërtohet (një fushë emri kur shtoni; ato pa emër quhen "Zona 1, 2…"), dhe kur janë disa, kontureve të tyre vizatohen në hartë. Secila zonë hiqet veç e veç me butonin e koshit të saj, dhe **Përditëso të gjitha zonat** i shkarkon të gjitha njëherësh, secila brenda kufijve të vet. Zonat ruhen në pajisje; rifreskimi automatik i përditëson të gjitha bashkë sapo parashikimi më i vjetër të jetë disa orë i vjetër.
