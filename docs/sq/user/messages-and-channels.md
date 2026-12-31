---
title: Mesazhet dhe kanalet
parent: Udhëzuesi i përdoruesit
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Mesazhet dhe kanalet

MT_SW mbështet dy mënyra komunikimi: **transmetimet në kanal** dhe **mesazhet direkte**.

## Kanalet

Kanalet janë grupe të përbashkëta komunikimi. Të gjitha nyjet e konfiguruara me të njëjtin çelës kanali mund të lexojnë dhe dërgojnë mesazhe në atë kanal.

### Kanali i parazgjedhur

Çdo nyje mesh vjen me një kanal të parazgjedhur **LongFast**. Ai është i enkriptuar me një çelës të parazgjedhur të njohur, prandaj kushdo në të njëjtin preset mund ta lexojë.

### Siguria e kanalit

Çdo kanal ka një ikonë bllokimi që tregon sa mirë është i mbrojtur. Prekni ikonën për të parë të njëjtin shpjegim brenda aplikacionit.

| Ikona | Çfarë do të thotë |
|------|---------------|
| Bllokim i gjelbër i mbyllur | Kanali është i enkriptuar me siguri, me një çelës AES 128-bit ose 256-bit. |
| Bllokim i verdhë i hapur | Kanali nuk është i enkriptuar me siguri — nuk përdor fare çelës, ose përdor një çelës të njohur një-bajtësh — dhe nuk mban vendndodhje të saktë. |
| Bllokim i kuq i hapur | Nuk është i enkriptuar me siguri, dhe kanali mban të dhëna të sakta vendndodhjeje. |
| Bllokim i kuq i hapur me shenjë paralajmërimi | Nuk është i enkriptuar me siguri, mban të dhëna të sakta vendndodhjeje, dhe i dërgon ato të dhëna në internet përmes MQTT. |

Vetëm gjatësia e çelësit nuk e ndryshon ikonën: një çelës 128-bit dhe një 256-bit të dy shfaqin bllokimin e gjelbër.

> 🔒 **Siguria:** Konfiguroni gjithmonë një PSK unik për komunikimet private. Kanali i parazgjedhur është i hapur me qëllim, që përdoruesit e rinj të zbulojnë mesh-in — por për çdo gjë të ndjeshme duhet të krijoni një kanal të veçantë të enkriptuar.

### Shtimi i një kanali

1. Lidhuni me nyjen tuaj. Rreshti **Kanalet** mbetet gri derisa aplikacioni të ketë lidhje — shihni [Lidhjet](connections).
2. Shkoni te **Cilësimet**, pastaj prekni **Kanalet** nën **Konfigurimi**.
3. Prekni butonin **+** për të shtuar një kanal. Redaktuesi hapet te hyrja e re.
4. Caktoni emrin e kanalit dhe **PSK**-në, dhe zgjidhni nëse kanali përdor transmetim MQTT lart dhe poshtë. Emërtimi i një kanali të ri krijon për ju një çelës të ri 256-bit; ikona e rifreskimit pranë **PSK** krijon një tjetër.
5. Prekni **Ruaj** për ta mbyllur redaktuesin. Ndryshimi është akoma vetëm në telefonin tuaj.
6. Prekni **Dërgo** në fund të listës së kanaleve për t'i shkruar ndryshimet te nyja. **Anulo**, ose largimi nga ekrani pa prekur **Dërgo**, i hedh ato.
7. Opsionale: ndani kanalet me njerëzit që kanë nevojë për qasje — shihni [Ndarja dhe importimi i kanaleve](#ndarja-dhe-importimi-i-kanaleve).

Prekja e një kanali ekzistues hap të njëjtin redaktues, ku mund të ndryshoni emrin, PSK-në, transmetimin MQTT lart dhe poshtë, dhe saktësinë e pozicionit. Te një kanal që nuk është i enkriptuar me siguri, **Vendndodhja e saktë** është e çaktivizuar dhe rrëshqitësi i saktësisë ndalet te 15 bit. Në firmware 2.7.13 ose më të ri, redaktuesi ka edhe **Hesht te pajisja**, për nyjen tuaj dhe përmes administrimit nga larg. Ai heshton zilen, LED-in dhe alarmet në ekran të kanalit te pajisja, dhe njoftimet e tij në çdo aplikacion të lidhur me të, me përjashtim të një alarmi kritik ose një mesazhi që ju përmend. Një mesazh me karakterin e zilës akoma aktivizon alarmet me zile të pajisjes, nëse ato janë të ndezura. Te skeda **Mesazhet** një kanal i tillë shfaq ikonën e heshtjes, dhe dialogu i tij **Hesht njoftimet** thotë se është i heshtur te pajisja. Një kod kanali i ndarë nuk mban kurrë heshtje, dhe një importim i mban heshtjet që aplikacioni lexoi për herë të fundit nga nyja juaj. Çdo ndryshim në këtë ekran — shtimi, redaktimi, fshirja, ose tërheqja e një kanali në një renditje të re — pret **Dërgo** në të njëjtën mënyrë.

### Ndarja dhe importimi i kanaleve

Te ekrani **Kanalet**, prekni **Ndaj kanalet** për të shfaqur një kod QR dhe një lidhje për kanalet në nyjen tuaj. Në Android, ndarja e lidhjes bashkëngjit edhe kodin QR si imazh. Në kompjuter, **Ruaj kodin QR** e ruan kodin si PNG, njëlloj si në një shfletues që nuk mund ta ndajë tekstin. Zgjidhni çfarë bën kodi në nyjen e personit tjetër përpara se ta jepni:

- **Zëvendëso** shkruan mbi çdo kanal në nyjen e tyre me tuajat dhe aplikon cilësimet tuaja LoRa.
- **Shto** i mban kanalet dhe cilësimet LoRa të tyre dhe shton tuajat.

Te një telefon Android me Bluetooth, **Shtyp etiketën** në atë dialog e shtyp kodin si etiketë kanali në printerin e etiketave Niimbot D110 ose B1, në të njëjtën mënyrë si [kontakti shtypet si etiketë emri](nodes#shtypja-e-një-etikete-emri). Etiketa emëron kanalin e parë, rajonin dhe presetin e tij, dhe thotë nëse skanimi i saj shton kanale ose i zëvendëson ato. Një grup kanalesh kodi QR i të cilit do të ishte shumë i dendur për t'u skanuar nga etiketa nuk shtypet; ndani më pak kanale për të shtypur një të tillë.

Për të pranuar kanalet e dikujt tjetër, përdorni butonin e importimit në të njëjtin ekran: **Skano kodin QR të kanaleve të ndara**, **Fut URL-në e kanaleve të ndara**, ose, në një telefon me NFC, **Skano kanalet e ndara me NFC**. Dialogu **Importo kanalet** liston kanalet që vijnë. Një kod i bërë me **Zëvendëso** hapet me **Zëvendëso** të zgjedhur, një kod i bërë me **Shto** ofron vetëm **Shto**, dhe kontrolli **Zëvendëso** dhe **Shto** vetëm zgjedh mënyrën: asgjë nuk ndryshon te nyja juaj derisa të prekni **Zëvendëso kanalet** ose **Shto kanalet**. Një kanal që përcjell mesazhe nga ose për te MQTT, ose ndan vendndodhjen tuaj, e thotë këtë në rreshtin e vet.

- **Zëvendëso** heq kanalet në nyjen tuaj, pastaj liston çdo cilësim LoRa që do të ndryshojë. Ndryshimet e dërgimit dhe të marrjes, si fikja e transmetimit, vijnë të parat në grupin e vet.
- **Shto** i mban kanalet dhe cilësimet LoRa të nyjes tuaj, ju lë të zgjidhni kanalet që vijnë që dëshironi, dhe shfaq sa vende kanalesh janë në përdorim. Nëse zgjedhja nuk përshtatet, një rresht thotë sa kanale të reja të hiqni nga zgjedhja. Vetëm kur nyja juaj është plot mund të hiqni nga zgjedhja një kanal që është tashmë në të për të bërë vend, dhe një rresht i kuq atëherë thotë sa nga kanalet tuaja do të hiqen. Një kanal që vjen me të njëjtin emër si një nga tuajat, por me çelës tjetër, shënohet në rreshtin e vet.

Titulli dhe butonat **Anulo** dhe konfirmimi qëndrojnë të dukshëm ndërsa lista lëviz. Nëse importimi dështon, p.sh. sepse nyja u shkëput, një mesazh e thotë këtë me një buton **Provo përsëri**. Derisa aplikacioni të ketë lexuar kanalet e nyjes suaj, dialogu e thotë këtë dhe asnjë buton konfirmimi nuk mund të preken.

Një lidhje kanali e ndarë te MT_SW nga një aplikacion tjetër, vetëm, hap të njëjtin dialog **Importo kanalet**. Çdo tekst tjetër i ndarë hapet si mesazh për t'u dërguar.

### Kanalet e arkivuara

Një bisedë i takon kanalit në të cilin u zhvillua, jo vendit që zinte ai kanal. Kur një kanal del nga nyja juaj — skanoni një kod QR tjetër të kanalit, zëvendësoni çelësin e një kanali, ose ndryshoni presetin e modemit — biseda e tij **arkivohet** në vend që të fshihet ose të bashkohet me çfarëdo që zë vendin.

Një bisedë e arkivuar:

- qëndron në listën **Kanalet** me emrin që kishte kanali, nën kanalet në nyjen tuaj, e shënuar me një ikonë historiku;
- mban historinë e plotë të mesazheve, e kërkueshme si zakonisht;
- është vetëm për lexim — nuk mund të dërgoni, të përgjigjeni, ose të reagoni, sepse kanali nuk është më në nyje për të dërguar përmes tij, dhe nuk ofrohet si objektiv ndarjeje;
- kthehet automatikisht nëse e shtoni sërish saktësisht atë kanal, duke i kthyer mesazhet e tij te vendi aktiv.

Ndryshimi i presetit të modemit arkivon kanalin gjithashtu: preseti është pjesë e identitetit të një kanali të parazgjedhur, prandaj **LongFast** dhe **MediumFast** janë kanale të ndryshme edhe pse as emri as çelësi nuk ndryshuan. Ndryshimi vetëm i rajonit nuk arkivon asgjë.

Për të hequr përgjithmonë një bisedë të arkivuar, rrëshqitni majtas në listën e bisedave, ose prekni gjatë dhe fshijeni nga shiriti i veprimeve.

## Mesazhet direkte

Mesazhet direkte (DM) shkojnë te një nyje e caktuar. Kur të dy nyjet mbajnë çelësat publikë të njëra-tjetrës, nyja juaj e enkripton mesazhin me çelësin publik të nyjes tjetër, kështu që askush tjetër në mesh nuk mund ta lexojë — as nyjet që ndajnë kanalin tuaj. Një nyje e licencuar (Ham) nuk enkripton kurrë: mesazhet e saj direkte dalin të pa enkriptuara, të lexueshme nga kushdo në rreze, dhe vetëm një nyje e licencuar i pranon ato.

Përveç nëse nyja juaj është e licencuar, ajo duhet të ketë tashmë çelësin publik të nyjes tjetër para se të dërgojë një DM. Çelësat udhëtojnë brenda informacionit të nyjes, që nyjet e transmetojnë periodikisht, prandaj çelësi zakonisht arrin vetë sapo të keni dëgjuar nga ajo nyje. Deri atëherë, një nyje që ka çift çelësash të vet — parazgjedhja — e refuzon dërgimin në vend që të kthehet te enkriptimi i kanalit, dhe mesazhi shfaq **Çelësi i marrësit nuk është i disponueshëm**.

Një bisedë me çelës publik mban një ikonë enkriptimi në shiritin e sipërm. Një bllokim i gjelbër i mbyllur do të thotë se mesazhi direkt mbrohet nga enkriptimi me çelës publik; një çelës i kryqëzuar i kuq do të thotë se çelësi publik i nyjes ndryshoi dhe nuk përputhet më me atë që ruajti nyja juaj. Prekni ikonën për detajet. Kjo ikonë përshkruan enkriptimin e bisedës, prandaj i mban bllokimet në çdo version firmware në vend që të shfaqë shenjat e nënshkruara ose të verifikuara nga lista e nyjeve. Një përgjigje që vjen e enkriptuar me një çelës kanali në vend të enkriptimit me çelës publik qëndron në të njëjtën bisedë dhe mban një bllokim të verdhë të hapur pranë detajeve të sinjalit të saj; kushdo me atë çelës kanali mund ta lexojë. Mbajeni shtypur mesazhin për detajet.

### Dërgimi i një mesazhi direkt

1. Hapni skedën **Mesazhet** dhe zgjidhni një bisedë, ose prekni gjatë një nyje në listën e nyjeve dhe zgjidhni **Mesazh**.
2. Shkruani mesazhin tuaj dhe prekni **Dërgo**.

Në një tastierë fizike, Enter e dërgon mesazhin dhe Shift+Enter nis një rresht të ri. Tasti Enter i tastierës në ekran nis gjithmonë një rresht të ri.

### Menaxhimi i listës së bisedave

Skeda **Mesazhet** liston bisedat tuaja. Çdo rresht tregon me një vështrim atë që ju duhet, dhe mund të
veproni drejtpërdrejt mbi të:

- **Draftet e pa dërguara mbeten.** Shkruani në një bisedë dhe largohuni pa dërguar, dhe teksti është akoma aty kur ktheheni. Rreshti e shfaq atë si `Draft: …` në vend të mesazhit të fundit — një draft i pa dërguar është ajo për të cilën rreshti pret *ju*.
- **Shenja e palexuarve.** Një numër qëndron në rresht deri sa ta hapni bisedën.
- **Rrëshqitni djathtas për të heshtur** (rrëshqitni sërish për ta çheshtur) dhe **rrëshqitni majtas për të fshirë**. Një rrëshqitje heshton deri sa ta çheshtni. Fshirja pyet më parë; heshtimi shfaq një shirit me **Zhbëj**. Këto heshtje janë të telefonit tuaj; një kanal i heshtur te pajisja mbetet i heshtur deri sa ta fikni **Hesht te pajisja** te [redaktuesi i kanalit](#shtimi-i-një-kanali).
- **Prekja e gjatë për të zgjedhur** një ose më shumë biseda, pastaj përdorni shiritin e veprimeve për t'i **Fiksuar**, **Shënuar si të palexuar**, heshtuar ose fshirë bashkë. Heshtimi i shiritit të veprimeve hap **Hesht njoftimet**, ku zgjidhni **8 orë**, **1 javë**, ose **Përherë**, ose **Çheshto**. Kur çdo bisedë e zgjedhur është tashmë e fiksuar, **Fiksoje** bëhet **Hiqe fiksimin**. Bisedat e fiksuara mbajnë një shenjë fiksimi dhe ngrihen në krye të **seksionit të tyre**.
- **Ikona (i) në krye të listës** hap një udhëzues të shkurtër: çfarë bëjnë prekja, prekja e gjatë dhe rrëshqitja, si të heshtni, dhe çfarë do të thonë etiketat e dorëzimit.
- **Gjatësitë e heshtjes janë të njëjta kudo:** 1 orë, 24 orë, 2 ditë, 1 javë, 2 javë, 1 muaj ose përherë (bisedat private, kanalet dhe një pajisje në një kanal). Heshtjet e vjetra 8-orëshe vazhdojnë të punojnë deri sa të skadojnë. Mesazhet e heshtura ruhen akoma; vetëm njoftimet dhe tingulli janë fikur.
- **Lista ndahet në Kanalet dhe Mesazhet direkte**, secila me një titull që palosët dhe renditet veç e veç — kështu që një mesazh direkt i fiksuar ngrihet brenda seksionit të vet, jo mbi atë të Kanaleve.

### Flluskat e bisedave

Në Android 11 dhe më të reja, një njoftim mesazhi mund të hapet si një **flluskë**
lundruese që qëndron mbi çfarëdo tjetër që po bëni. Prekni ikonën e flluskës te njoftimi për
të promovuar një bisedë; Android e mban mend zgjedhjen për çdo bisedë, dhe cilësimet e sistemit
për Flluskat përcaktojnë nëse ato ofrohen fare.

### Gjendjet e mesazhit

Një etiketë statusi shfaqet vetëm nën mesazhet **tuaja** dalëse (mesazhet e të tjerëve nuk shfaqin etiketë statusi):

| Gjendja | Çfarë do të thotë |
|-------|---------|
| Po dërgohet... | Në radhë, ose tashmë i dorëzuar nyjes suaj, pa u zgjidhur ende në asnjë drejtim. Të dy fazat e kanë këtë tekst, por ikona dhe ngjyra ndryshojnë ndërsa përparon — një re e verdhë ngarkimi kur është në radhë, një shigjetë blu sapo nyja juaj e ka |
| U dorëzua te marrësi | Erdhi një konfirmim për një mesazh direkt |
| U dorëzua te marrësi · e vërtetuar | Konfirmimi më i fortë. Konfirmimi mbante një provë që vetëm marrësi mund ta prodhonte. Kërkon firmware 2.8.1 ose më të ri |
| Prova e dorëzimit dështoi | Diçka e konfirmoi mesazhin pa çelësin që mban vetëm marrësi, kështu që konfirmimi nuk tregon se marrësi e mori |
| U dorëzua në mesh | Për një transmetim kanali, mesazhi arriti në mesh (transmetimet nuk kanë konfirmim për çdo marrës) |
| Përcjellë, jo konfirmuar nga marrësi | Për një mesazh direkt, shfaqet me ngjyrë paralajmërimi — mesazhi u përcoll, por ende nuk ka ardhur konfirmim |
| Po dërgohet nëpër zinxhirin SF++... | Po dërgohet/ruhet përkohësisht nga zinxhiri Store & Forward Plus Plus |
| Konfirmuar në zinxhirin SF++ | U konfirmua i dorëzuar nëpërmjet zinxhirit SF++ |
| Gabim | Dorëzimi dështoi — prekni statusin për arsyen e saktë (shihni [Gabimet e dorëzimit](#gabimet-e-dorëzimit)) |

Prekni statusin nën çdo mesazh që keni dërguar për të hapur detajet e dorëzimit. Për një mesazh të dështuar, ose një mesazh direkt të shënuar **Përcjellë, jo konfirmuar nga marrësi**, zgjidhni **Dërgo sërish** për ta dërguar përsëri. Mesazhi mban vendin e vet në bisedë dhe statusi nis nga e para. **Dërgo sërish** nuk ofrohet për **Mospërputhje kanali/çelësi** ose **Mesazhi është shumë i madh për t'u dërguar**, gjëra që një tentativë e dytë nuk i zgjidh, ose në një bisedë të arkivuar.

I njëjti dialog emëron nyjen që e ka përcjellë: për një mesazh kanali nyjen që e përcolli, dhe për një mesazh direkt nyjen që e përcolli konfirmimin prapa, si **Konfirmimi u përcoll nga Ridge (0x5A)**. Një paketë mbart vetëm bajtin e fundit të ID-së së nyjes përcjellëse, prandaj emri është përputhja më e mirë e aplikacionit mes nyjeve që njeh dhe mund të jetë i gabuar. Nuk shfaqet asnjë rresht kur nuk është regjistruar asnjë përcjellës, kur konfirmimi erdhi drejtpërdrejt nga marrësi, ose kur nyja juaj e mori përmes MQTT. Një konfirmim që kaloi një urë MQTT dhe pastaj arriti te nyja juaj përmes LoRa emëron përcjellësin e tij të fundit LoRa, nëse nyja juaj ka firmware 2.7.5 ose më të ri.

### Gabimet e dorëzimit

Kur një mesazh nuk dorëzohet, treguesi i gabimit thotë çfarë shkoi keq:

| Gabimi | Çfarë do të thotë | Çfarë të bëni |
|-------|------------|------------|
| Pa rrugë | Nuk ekziston shteg për te nyja e destinacionit | Marrësi mund të jetë jashtë linje ose jashtë rrezes së mesh-it. Provoni më vonë ose afrohuni. |
| Nuk ka ndërfaqe radio | Nuk ka ndërfaqe radio të disponueshme për dërgim | Kontrolloni që nyja juaj të jetë e lidhur dhe e gatshme. |
| Nuk u dorëzua në mesh | Tentativat u shteruan. E njëjta etiketë mbulon tri shkaqe themelore — një përcjellës që refuzon (NAK), një kohë e tepërt e thjeshtë, dhe mbarimi i ritransmetimeve. Një mesazh që një përcjellës e ka konfirmuar tashmë mban **U dorëzua në mesh** ose **Përcjellë, jo konfirmuar nga marrësi** kur ritransmetimet e tij mbarojnë | Afrohuni, përmirësoni sinjalin, ose prisni që kushtet të përmirësohen. Prekni gabimin për shkakun e saktë. |
| Kufizuar për shpejtësinë | Mesh-i po ju kufizon sepse dërgoni shumë shpejt | Prisni para se të dërgoni sërish. |
| Nuk është i autorizuar | Destinacioni e refuzoi kërkesën | Kontrolloni që keni kanalin dhe çelësat e duhur për atë nyje. |
| Marrësi ka nevojë për çelësin tuaj | Enkriptimi i mesazhit direkt nuk mund të përfundonte sepse nyja tjetër nuk e ka ende çelësin tuaj publik | Shkëmbeni informacionin e nyjes — çelësi udhëton me të. Zakonisht në DM-në e parë me një kontakt të ri. |
| Çelësi i marrësit nuk është i disponueshëm | Ju nuk e keni çelësin publik të marrësit | Prisni që informacioni i nyjes së tyre të arrijë, ose kërkojini ta transmetojnë atë. |
| Mesazhi i enkriptuar nuk mund të dërgohej | Enkriptimi dështoi për këtë mesazh direkt | Verifikoni që të dy nyjet kanë shkëmbyer çelësat dhe janë në firmware të përputhshëm. |
| Sesioni i administratorit skadoi | Një sesion administrimi nga larg mbaroi kohën | Hapni sërish cilësimet e nyjes nga larg për të nisur një sesion të ri. |
| Çelësi i administratorit nuk është i autorizuar | Nyja e synuar nuk e pranon çelësin tuaj të administratorit | Verifikoni që çelësi i administratorit përputhet në të dy nyjet. |
| Mospërputhje kanali/çelësi | Kanali/çelësi i destinacionit nuk përputhet | Verifikoni që të dy nyjet e ndajnë të njëjtin kanal dhe PSK. |
| Mesazhi është shumë i madh për t'u dërguar | Mesazhi kalon madhësinë maksimale të ngarkesës | Shkurtoni mesazhin dhe provoni përsëri. |
| Nuk ka përgjigje nga aplikacioni | Aplikacioni ose shtojca nuk iu përgjigj kërkesës | Provoni përsëri ose kontrolloni gjendjen e aplikacionit ose modulit të destinacionit. |
| Kufiri i ciklit të punës | U arrit kufiri rajonal i kohës së transmetimit | Prisni që dritarja e ciklit të punës të rifillojë. |
| Kërkesë e pavlefshme | Kërkesë e prishur ose e pavlefshme | Provoni përsëri pasi të përditësoni ose rinisni aplikacionin, nëse vazhdon. |

> 💡 **Këshillë:** Shumica e gabimeve të dorëzimit zgjidhen vetë. Nëse një nyje është e arritshme herë pas here, mesh-i do të provojë përsëri. Për gabime **Pa rrugë** të vazhdueshme, kontrolloni që nyjet ndërmjetëse të Router-it të jenë në linjë.

## Veçoritë e mesazheve

### Bisedë e shpejtë

Mesazhe të para-konfiguruara për komunikim të shpejtë, të dobishme kur shkrimi nuk është praktik (dorashka, ekran i vogël, urgjencë):

- Rreshti i bisedës së shpejtë fshihet deri sa ta ndizni. Hapni një bisedë, prekni menynë e mbivendosur në shiritin e sipërm, pastaj prekni **Shfaq menynë e bisedës së shpejtë**. **Fshih menynë e bisedës së shpejtë** e fsheh sërish rreshtin.
- Rreshti mban një hyrje të integruar, zilen e alarmit 🔔. Ajo shton një mesazh alarmi që përmban karakterin e zilës, që klientët që e mbështesin e shënojnë si alarm. Çdo buton tjetër në rresht është një që e keni krijuar ju.
- Shtoni, redaktoni, renditni dhe fshini hyrjet tuaja nga e njëjta meny e mbivendosur — prekni **Opsionet e bisedës së shpejtë**.

![Opsioni i bisedës së shpejtë](../../assets/screenshots/messages_quick_chat.png)

Çdo hyrje e bisedës së shpejtë ka një **Emër** — etiketa e butonit, e kufizuar në pesë karaktere, e detyruar në shkronja të mëdha, dhe e plotësuar për ju nga teksti i mesazhit — dhe **Mesazhin** që mban. Një ndërrues vendos çfarë bën prekja e butonit. Një hyrje e re nis me **Dërgo menjëherë**, kështu që një prekje e dërgon mesazhin menjëherë; fikeni ndërruesin dhe etiketa ndryshon në **Shto në mesazh**, që e vendos tekstin në fushën e shkrimit për ta redaktuar më parë.

![Dialogu i ri i bisedës së shpejtë me emrin, mesazhin dhe ndërruesin e dërgimit të menjëhershëm](../../assets/screenshots/messages_edit_quick_chat.png)

### Kërkimi i mesazheve

Kërkimi mbulon historinë e plotë të çdo bisede, nga ekrani i bisedës:

1. Hapni një bisedë (një kanal ose një mesazh direkt).
2. Prekni **ikonën e kërkimit** në shiritin e sipërm.
3. Shkruani në fushën **Kërko mesazhet…**. Kërkimi nis ndërsa shkruani, në të gjitha mesazhet e ruajtura në atë bisedë.
4. Përdorni numëruesin e rezultateve **N / M** dhe **shigjetat para / pas** për të kaluar mes përputhjeve, që theksohen në bisedë.

![Shiriti i kërkimit të mesazheve me numëruesin e rezultateve dhe shigjetat para/pas](../../assets/screenshots/messages_search_bar.png)

Kërkimi qëndron brenda bisedës nga e hapët dhe nuk shkon te kanalet ose kontaktet e tjera. Kërkon mesazhet e ruajtura në telefonin tuaj, prandaj punon jashtë linje.

### Filtri i mesazheve

Menyja e mbivendosur e bisedës arrin edhe filtrin e mesazheve, që fsheh mesazhet që përmbajnë fjalë që listoni. **Filtri i mesazheve** hap cilësimet e tij, **Shfaq N të filtruara** zbulon çfarë fshehu në këtë bisedë, dhe **Çaktivizo filtrin këtu** e fik vetëm për këtë bisedë. Shihni [Cilësimet — Modulet dhe administrimi](settings-module-admin) për listën e fjalëve.

### Flluskat e mesazheve

Mesazhet shfaqen si flluska bisede — mesazhet e dërguara në të djathtë, ato të marra në të majtë. Çdo flluskë tregon dërguesin, kohën dhe statusin e dorëzimit. Mesazhet me përgjigje përfshijnë një pamje paraprake të citueshme të mesazhit origjinal mbi përgjigjen.

### Formatimi i tekstit

Mesazhet mbështesin **Markdown** të lehtë brenda rreshtit. Mesazhet e marra shfaqin stilin me karakteret e sintaksës të hequra:

| Lloji | Sintaksa | Shfaqet si |
|------|--------|------------|
| Të trasha | `**bold**` | **e trashë** |
| Të pjerrëta | `*italic*` | *e pjerrët* |
| Të prera | `~~strike~~` | ~~e prerë~~ |
| Kod brenda rreshtit | `` `code` `` | `code` me shkronja të njëtrajtshme |
| Lidhje | `[label](https://example.com)` | një **etiketë** e prekshme |

Gjatë shkrimit, fokusoni fushën e mesazhit dhe shkruani të paktën tre karaktere për të shfaqur një **shiriti të formatimit** nën fushën e shkrimit. Zgjidhni tekstin dhe prekni një stil për ta mbështjellë (prekeni sërish për ta hequr); pa zgjedhje, një stil fut një çift bosh me kursorin mes shenjave. Butoni i lidhjes hap një dialog për të futur një URL. Ndërsa shkruani, fusha shfaq tekstin e stilizuar, por mesazhi që dërgoni përmban akoma karakteret e Markdown-it.

Formatimi mbartet si karaktere të thjeshta në mesh, të njëjtat bajt që dërgon klienti Apple. Klientët që nuk e mbështesin Markdown-in (aplikacionet e vjetra, klientët e firmware-it të thjeshtë) shfaqin karakteret e papërpunuara `**`/`~~`. URL-të, adresat e email-it dhe numrat e telefonit lidhen automatikisht, me ose pa Markdown.

### Përmendjet

Shkruani `@` gjatë shkrimit për të përmendur një nyje — një zgjedhës sugjeron kontaktet që përputhen ndërsa shkruani. Në një mesazh të marrë, një përmendje shfaqet si një çip i theksuar me emrin e nyjes; prekeni për të kaluar drejt faqes së detajeve të asaj nyjeje.

### Reagimet

Reagoni ndaj mesazheve me emoji:
- **Prekja e gjatë** e një mesazhi — ose prekja dy herë — ngre një shirit të shpejtë reagimi mbi flluskë. Hapja e shiritit nuk dërgon asgjë.
- Shiriti lexohet, nga e majta: **Më shumë veprime të mesazhit** (tre pikat), **Më shumë reagime** (shto), pastaj emoji-t tuaj më të përdorura, më e përdorura pranë butonit të shtimit.
- Prekni një emoji në shirit për ta dërguar; prekni **Më shumë reagime** për të hapur zgjedhësin e plotë, ose çfarëdo vendi jashtë
  shiritit për ta mbyllur pa dërguar. Një reagim është një paketë e vërtetë mesh, prandaj del vetëm kur zgjidhni një emoji.
- Reagimet shfaqen nën flluskën e mesazhit
- Disa përdorues mund të reagojnë ndaj të njëjtit mesazh
- Reagoni ndaj mesazheve tuaja ose të të tjerëve
- Prekni dhe mbaj një shenjë reagimi për të hapur të njëjtin shirit
- Prekni një shenjë reagimi për të parë kush reagoi. Një reagim i marrë emëron nyjen që e përcolli, dhe detajet e dorëzimit të reagimit tuaj emërojnë përcjellësin në të njëjtën mënyrë si një mesazh i dërguar

![Shenjat e reagimeve me emoji të shfaqura nën një mesazh](../../assets/screenshots/messages_reaction.png)

Reagimet përdorin më pak gjerësi bandë mesh-i se mesazhet e plota tekst.

### Përgjigjia

**Rrëshqitni një mesazh djathtas** për t'iu përgjigjur — redaktuesi hapet me atë mesazh të citueshëm.
Kalimi i pragut të përgjigjes e aktivizon veprimin; lëshimi përpara tij kthehet prapa pa dërguar asgjë.
Përgjigjia është edhe te fleta e veprimeve, e arritshme duke prekur gjatë dhe pastaj duke prekur **Më shumë veprime të mesazhit**.

### Ndarësit e ditëve

Mesazhet grupohen sipas ditës. Ndarësi mbi mesazhin e parë të çdo dite lexon **Sot** ose **Dje**
për dy ditët më të fundit, dhe vetë datën për ditët më të vjetra.

### Kalo te më e fundit

Lëvizja mbrapa përmes një bisede ngre një kontroll kalo-te-më-të-fundit. Kur mesazhet arrijnë ndërsa keni lëvizur lart,
ai emëron dërguesin më të fundit dhe shton një numërim të mesazheve të tjera të palexuara.
Ky numërim janë mesazhe, jo persona: pesë të palexuara nga një person shfaqen si emri i personit
**+4**.

### Veprimet e mesazhit

Prekni gjatë ose prekni dy herë një mesazh për të hapur shiritin e shpejtë të reagimeve, pastaj prekni **Më
shumë veprime të mesazhit** (ikona e menusë në atë shirit) për të hapur fletën e veprimeve. Rreshti i emoji-ve
shtrihet në krye të fletës — aty janë reagimet. Poshtë tij, **Nënshkruar · verifikuar** shfaqet te një mesazh,
nënshkrimin e të cilit nyja juaj e kontrolloi me çelësin e dërguesit, dhe **Dorëzimi i vërtetuar**, **Prova e
dorëzimit dështoi**, ose **Prova e dorëzimit e pakontrolluar** shfaqet kur konfirmimi për mesazhin tuaj mbante një provë dorëzimi. Pasojnë
koha e mesazhit dhe statusi i dorëzimit, dhe për një mesazh të marrë nyja që ua përcolli, si
**Përcjellë nga Ridge (0x5A)**. Nuk shfaqet përcjellës për një mesazh të dëgjuar drejtpërdrejt nga dërguesi i tij ose që
nyja juaj e mori përmes MQTT. Një mesazh që kaloi një urë MQTT dhe pastaj arriti te nyja
juaj përmes LoRa tregon përcjellësin e tij të fundit LoRa, nëse nyja juaj ka firmware 2.7.5 ose më të
ri. Pastaj vijnë këto veprime:

- **Përgjigju** — citoni mesazhin në përgjigjen tuaj
- **Kopjo** — kopjoni tekstin e mesazhit në kujtesën e fragmenteve
- **Përkthe** — përktheni një mesazh të marrë në gjuhën e pajisjes tuaj, dhe kaloni mes tekstit origjinal dhe të përkthyer (vetëm versioni Google Play; përdor përkthimin në pajisje). Përkthimi i parë në një gjuhë pyet për shkarkimin e një modeli gjuhe një herë dhe ju tregon madhësinë e tij, pastaj përkthen një herë kur shkarkimi përfundon. Nëse shkarkimi dështon, ose mesazhi është tashmë në gjuhën tuaj, aplikacioni e thotë këtë në vend që të përkthejë
- **Zgjidh** — nis zgjedhjen e shumëfishtë, që të veproni mbi disa mesazhe njëherësh
- **Hesht mesazhet nga kjo pajisje në këtë kanal** — (vetëm kanale, jo te mesazhet tuaja) zgjidhni një gjatësi heshtjeje nga lista. Mesazhet akoma ruhen dhe shihen; vetëm njoftimet dhe tingulli janë fikur, dhe vetëm në atë kanal. Një ikonë e vogël altoparlanti shfaqet pranë emrit të pajisjes së heshtur, dhe i njëjti hyrje e menysë bëhet **Çheshto këtë pajisje në këtë kanal**. Heshtja mbijeton rinisjen e aplikacionit
- **Fshi** — hiqni mesazhin nga ky telefon. Funksionon në çdo mesazh të bisedës, tuajin ose jo, dhe nuk e heq nga nyja ose telefoni i askujt tjetër

### Prioriteti i mesazhit

Aplikacioni dërgon çdo mesazh që shkruani me të njëjtin prioritet të parazgjedhur — nuk ka
një nivel emergjence ose alarmi për të zgjedhur, dhe asgjë në aplikacion nuk e ngre një
mesazh direkt mbi një transmetim kanali. Çdo renditje ndërmjet tyre ndodh në firmware, jo këtu. (Aplikacioni
shënon disa nga trafiku i vet i brendshëm, si paketat e administrimit dhe traceroute, si
të besueshme ose në sfond, por kjo nuk është diçka që kontrolloni nga shkruesi i mesazheve.)

### Kufijtë e mesazheve

- **Gjatësia maksimale:** 200 bajt (rreth 200 karaktere për tekst ASCII)
- Kufiri 200-bajtësh zbatohet për redaktuesin brenda aplikacionit — kufiri i ngarkesës së mesh-it vetë është 233 bajt, prandaj mesazhet nga dërguesit e tjerë (p.sh. Funksionet e aplikacionit) mund të arrijnë pak më të gjata
- **Kufizimi i shpejtësisë:** Mesh-i zbaton drejtësinë e kohës së transmetimit; një vëllim i madh mesazhesh mund të kufizohet
- **Dorëzimi:** Mesazhet riprovohen automatikisht nëse nuk merret konfirmim

## Praktika të mira

- Përdorni kanalet për koordinim në grup
- Përdorni mesazhet direkte për komunikim privat person-me-person
- Mbajini mesazhet të shkurtra — gjerësia e bandës së mesh-it është e kufizuar
- Konfiguroni enkriptimin për komunikime të ndjeshme

## Tema të lidhura

- [Nyjet](nodes) — prekni një nyje për të nisur një mesazh direkt
- [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) — konfiguroni enkriptimin e kanalit dhe presetet
- [MQTT](mqtt) — lidhni mesazhet e kanalit me internetin
- [Konfigurimi i kanalit](https://meshtastic.org/docs/configuration/radio/channels) — cilësimet e detajuara të kanalit në meshtastic.org
