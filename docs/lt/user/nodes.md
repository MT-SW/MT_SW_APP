---
title: Mazgai
parent: Naudotojo vadovas
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Mazgai

Ekrane Mazgai rodomi visi mazgai, matomi jūsų tinkle.

## Mazgų sąrašas

Mazgų sąraše rodomi visi mazgai, kuriuos girdi jūsų mazgas, įskaitant:
- **Mazgo pavadinimas** — ilgas mazgo pavadinimas arba rodomas vardas, kurį jam suteikėte (žr. [Rodomi vardai](#rodomi-vardai))
- **Trumpas pavadinimas** — 4 simbolių identifikatorius
- **Signalo kokybė** — SNR, RSSI ir kokybės žodis, rodomi tik mazgams, kuriuos jūsų mazgas girdi tiesiogiai. Pilnajame išdėstyme mazgas, pasiekiamas per tarpinį mazgą, čia rodo savo šuolių skaičių; mazgas, girdimas tik per MQTT, nerodo nei vieno, nei kito
- **Paskutinį kartą girdėta** — laikas nuo paskutinio ryšio
- **Atstumas** — apytikslis atstumas (jei dalijamasi pozicijomis)
- **Aukštis** — aukštis pagal paskutinę mazgo poziciją, rodomas tik tada, kai ta pozicija jį turi
- **Baterija** — nuotolinio mazgo baterijos lygis (jei įjungta telemetrija)

### Ką rodo sąrašas

Sąrašas turi du tankumo režimus, nustatomus **Nustatymai → Mazgų išdėstymas**. **Pilnas** rodo visus laukus, kuriuos mazgas pateikė, o tų, kurių nepateikė, nerodo. **Kompaktiškas** telpa daugiau mazgų ekrane ir leidžia pasirinkti laukus pačiam: **Energija**, **Paskutinį kartą girdėta**, **Santykinis paskutinis girdėjimo laikas**, **Atstumas ir kryptis**, **Šuoliai iki mazgo**, **Signalas (tik tiesioginis)**, **Kanalas** ir **Įrenginys ir vaidmuo**. Jungiklis **Aplinkos rodikliai** veikia abiem tankumo režimais. Peržiūra virš jungiklių parodo efektą, prieš išeinant iš ekrano.

### Papildomi duomenys po mazgu

Papildoma eilutė po kiekvienu mazgu turi tris dalis, įjungiamas **Nustatymai → Mazgų išdėstymas**:

- **Aplinkos rodikliai** — įtampa ir srovė iš jutiklio (iš aplinkos arba energijos telemetrijos paketo; įtampa šalia baterijos procento nekartojama) viršuje, o žemiau visi orų jutikliai (temperatūra, drėgmė, slėgis, vėjas, lietus, šviesa, UV ir kiti). Eilučių skaičius priklauso nuo poreikio.
- **Papildoma statistika → Eteris** — su trumpomis etiketėmis (be jų, kai įjungta „Tik piktogramos“). Mazgas, turintis šuolių skaičių, rodo šiuos rodiklius tik piktogramomis, dešinėje eilutės „Šuoliai“ pusėje, be papildomos eilutės: kanalo užimtumą ir oro laiką (kitų mazgų; jūsų mazgo rodikliai jau matomi aukščiau) bei triukšmo lygį (su LNA korekcija, jei nustatyta).
- **Papildoma statistika → Paketai** — atskira eilutė dešiniajame krašte: TX, RX, B (blogi), D (dublikatai) ir Persiųst. (perduoti per tarpinį mazgą).
- **Papildoma statistika → Aparatinė įranga** — atskira eilutė dešiniajame krašte: CPU, naudojama atmintis (RAM), flash ir PSRAM bei mazgo Wi-Fi signalo stiprumas.

Visi trys statistikos nustatymai pagal numatymą įjungti. Rodomi tik naujausi mazgo paketų duomenys, be istorijos ir be gyvų matavimų; jei paskutiniame pakete vertės nebuvo, ji paimama iš ankstesnio. Laukai, kurių mazgas nesiunčia, paslepiami.

Rodymas: **Puslapiais** (po vieną puslapį; puslapiai keičiasi patys, o perbraukimas kairėn ar dešinėn keičia juos rankiniu būdu ir trumpam sustabdo automatinį keitimą) arba **Visi vienu metu**. Jungiklis **Tik piktogramos (be etikečių)** veikia nepriklausomai nuo išdėstymo ir taip pat pašalina šuolių ir kanalo etiketes iš mazgo kortelės (visame išdėstyme); mygtukas (i) šalia jo paaiškina piktogramas. Peržiūra nustatymuose vienu metu atspindi visus jungiklius.

### Mazgo būsenos rodikliai

| Rodiklis | Reikšmė |
|-------|---------|
| Žalias paskutinio girdėjimo laikas | Mazgas girdėtas per pastarąsias 2 valandas |
| Įprastas paskutinio girdėjimo laikas | Mazgo nebuvo girdėti ilgiau nei 2 valandas |
| Oranžinis paskutinio girdėjimo laikas su perbrauktos signalo piktograma | Nuo paskutinio jūsų mazgo LoRa nustatymų pakeitimo jo negirdėta, todėl iš čia negalima pasiekti |
| Perbrauktas pavadinimas | Mazgas, kurį ignoruojate |
| ⭐ Mėgstamas | Mazgas, pažymėtas kaip mėgstamas. |

Atskiros pakopos „nebuvo girdėtas“ nėra, bet oranžinė nepasiekiama būsena turi pirmenybę prieš žalią: mazgas gali būti prisijungęs ir vis tiek nepasiekiamas pagal dabartinius nustatymus. Mazgai, žinomi tik per MQTT, niekada nerodomi kaip nepasiekiami. Oranžinė būsena reikalauja, kad jūsų mazgas veiktų su programine įranga 2.8.1 ar naujesne — pirmąja versija, kuri praneša, kuriuos mazgus girdėjo esant dabartiniams LoRa nustatymams.

### Baterijos spalvos sąraše

Baterijos lygis mazgų sąraše nuspalvintas, kad energijos padėtį matytumėte iš karto. Spalvos tokios pat kaip visur kitur programoje:

| Spalva | Baterijos lygis | Reikšmė |
|-------|---------------|---------|
| Auksinė | 50% ir daugiau (arba išorinis maitinimas) | Gerai |
| Raudona | 20% iki 49% | Patenkinamai: laikas pagalvoti apie įkrovimą |
| Violetinė | mažiau nei 20% | Mažai: mazgas netrukus gali nukristi iš tinklo |

Mazgas, maitinamas iš išorinio šaltinio (adapteris, saulės baterija), rodomas kaip visiškai įkrautas.

### Tinklo sveikata ir spalvos

Ekranas **Tinklo sveikata** rodo, kaip visi mazgai veikia vienu metu. Viršuje yra žiedas su geros būklės mazgų dalimi, kiekvienoje būsenoje esančių mazgų skaičiumi ir tuo, kiek jų prisijungę. Kiekvienas skirtukas (Energija, Signalas, Eteris, Aplinka, Ištekliai, Srautas, Kaimynai) turi piktogramą, nuspalvintą pagal blogiausią to skirtuko mazgą.

| Spalva | Reikšmė |
|-------|---------|
| Auksinė | Gerai |
| Raudona | Patenkinamai |
| Violetinė | Blogai |
| Balta (šviesioje temoje juoda) | Labai blogai |
| Pilka | Nėra duomenų spręsti |

Ribos kiekviename skirtuke:

- **Energija**: gerai: 50% ar daugiau arba išorinis maitinimas; patenkinamai: 20–49%; blogai: 5–19%; labai blogai: mažiau nei 5%.
- **Signalas**: mazgo spalva seka jo triukšmo lygį (noise floor) po LNA korekcijos, jei ji nustatyta: gerai žemiau -100 dBm; patenkinamai nuo -100 iki -90 dBm; blogai nuo -90 iki -80 dBm; labai blogai nuo -80 dBm ir daugiau. Didysis skaičius sąraše ir yra šis triukšmo lygis. SNR (grafikuose, santraukoje ir ataskaitoje) įvertinamas kaip mazgų sąraše, pagal radijo preset'ą ir nustatymus, žr. [Kaip veikia MT_SW signalo matuoklis](signal-meter).
- **Eteris** (kanalo užimtumas): gerai: mažiau nei 15%; patenkinamai: 15–25%; blogai: 25–40%; labai blogai: 40% ir daugiau.
- **Kaimynai**: gerai: 3 ar daugiau; patenkinamai: 2; blogai: 1; labai blogai: 0.
- **Aplinka, Ištekliai, Srautas**: spalvos vertinimo nėra; kortelėje rodoma, kiek mazgų pateikia duomenis.

Mygtukas **Tik problemos** palieka tik blogai ar labai blogai įvertintus mazgus. Mygtukas (i) viršutinėje juostoje primena šias spalvas ir ribas pasirinktam skirtukui.

Palietus mazgą, atveriama jo informacija. Ten tuos pačius duomenis galite matyti keturiais būdais: **Linija** (su spalvotomis zonomis), **Matuoklis**, **Juostos** ir **Šilumos žemėlapis**, o baterijai, SNR ir kanalo užimtumui — dar juostą **Laikas kiekvienoje būsenoje**. Piktograma **Santrauka** viršutinėje juostoje atveria bendrą tinklo santrauką su diagramomis; ją galite bendrinti arba išsaugoti kaip PDF, HTML puslapį, Markdown, tekstą ar CSV.

### Mazgų vaidmenys

Mazgus galima sukonfigūruoti su skirtingais vaidmenimis, kurie veikia jų elgseną tinkle:

| Vaidmuo | Aprašymas |
|------|-------------|
| Klientas | Įprastas galutinio naudotojo mazgas |
| Klientas (bazinis) | Mėgstamų mazgų srautą traktuoja su Maršrutuotojas (vėlyvas) prioritetu; visą kitą srautą — kaip Klientą |
| Klientas (tylus) | Priima, bet neperduoda toliau |
| Klientas (paslėptas) | Kaip Klientas (tylus), be to, paslepiamas mazgų sąraše |
| Maršrutuotojas | Teikia pirmenybę pranešimų persiuntimui; lieka budintis, kad galėtų perduoti |
| Maršrutuotojas (vėlyvas) | Infrastruktūros mazgas, perskelbiantis vieną kartą, bet tik po visų kitų režimų (teikia papildomą aprėptį) |
| ~~Maršrutuotojas-klientas~~ | ⚠️ **Nebenaudojamas** (pašalintas programinėje įrangoje 2.3.15) — nebepasirenkamas; vietoj jo naudokite Maršrutuotoją arba Klientą |
| ~~Kartotuvas~~ | ⚠️ **Nebenaudojamas** (pašalintas programinėje įrangoje 2.7.11) — nebepasirenkamas; vietoj jo naudokite Maršrutuotoją |
| Sekiklis | Optimizuotas pozicijų siuntimui reguliariais intervalais |
| Jutiklis | Optimizuotas telemetrijos siuntimui |
| TAK | Veikia kartu su TAK sistemomis (siunčia ir priima CoT) |
| TAK sekiklis | Tik TAK pozicijų siuntimas |
| Pamestas ir surastas | Reguliariais intervalais siunčia savo poziciją į numatytąjį kanalą kaip tekstinę žinutę, kad padėtų surasti pamestą mazgą |

### Vaidmens pasirinkimas

Dauguma naudotojų turėtų palikti numatytąjį vaidmenį **Klientas**. Apsvarstykite kitą vaidmenį, kai:

- **Maršrutuotojas** — turite mazgą stabilioje, aukštoje vietoje su patikimu maitinimu (ant stogo, kalvos viršūnėje). Maršrutuotojai nuolat budi, kad perduotų kitų žinutes, ir yra būtini tinklo aprėpčiai plėsti. Nenaudokite Maršrutuotojo nešiojamuose mazguose su baterija.
- **Maršrutuotojas (vėlyvas)** — infrastruktūros mazgas, kuris visada perskelbia paketus vieną kartą, bet tik po to, kai visi kiti maršrutizavimo režimai jau turėjo savo eilę. Teikia papildomą aprėptį vietinėms grupėms, nekonkuruodamas su pagrindiniais maršrutuotojais.
- **Klientas (bazinis)** — srautą iš mėgstamų mazgų ir į juos traktuoja su Maršrutuotojas (vėlyvas) prioritetu (kad tos žinutės gautų papildomą perdavimo aprėptį), o viską kita tvarko kaip įprastas Klientas.
- **Klientas (tylus)** — norite gauti tinklo srautą, bet neprisidėti prie perdavimo. Naudinga mazgams, skirtiems tik stebėjimui, arba norint sumažinti perkrovą tankiose vietose.
- **Sekiklis** — be priežiūros veikiantis mazgas, kurio vienintelis tikslas — transliuoti savo GPS poziciją (pvz., transporto priemonė, augintinis ar turtas). Tarp transliacijų miega, kad taupytų bateriją.
- **Jutiklis** — be priežiūros veikiantis mazgas, teikiantis aplinkos telemetriją (temperatūrą, drėgmę, oro kokybę). Energijos profilis panašus į Sekiklio.
- **TAK / TAK sekiklis** — reikalinga tik veikiant kartu su ATAK/WinTAK sistemomis. Išsamiau žr. [TAK integracija](tak).

> 💡 **Patarimas:** tinklas veikia geriausiai, kai dauguma mazgų yra **Klientai** arba **Maršrutuotojai**. Per daug mazgų su Klientas (tylus) silpnina tinklo atsparumą; per daug Maršrutuotojų tankioje vietoje gali sukelti perkrovą. Gera praktinė taisyklė: vienas Maršrutuotojas kas 5–10 Klientų jūsų vietovėje.

### Saugumo rodikliai

Kiekvienas mazgas mazgų sąraše prie savo pavadinimo turi vieną saugumo piktogramą. Palieskite ją, kad perskaitytumėte, ką ji reiškia, o tame lange pasirinkite **Rodyti visas reikšmes**, kad pamatytumėte pilną legendą. Mazgo informacijos ekrane ta pati būsena parodoma žodžiais, kaip eilutė **Saugumas**, kuri atveria tą patį langą.

| Piktograma | Reikšmė | Rodoma |
|------|-----------|-----------|
| Žmogus su skydo varnele (žalia) | **Patikrintas kontaktas** — šio mazgo raktą patikrinote asmeniškai, apsikeitę kontaktų QR kodais, todėl jo tapatybė patvirtinta. Stipriausias pasitikėjimas, rodomas sąraše. Jūsų prijungtas mazgas taip pat jį turi | Bet kuri programinės įrangos versija |
| Mazgų piktograma su skydo varnele (žalia) | **Pasirašytas mazgas** — šis mazgas pasirašo savo transliacijas tapatybės raktu, todėl jo tapatybė laikui bėgant nuosekli, bet jūs jos asmeniškai nepatikrinote. Programinėje įrangoje 2.8 piktograma atsiranda vien pagal versiją, dar prieš bet kokią pasirašytą transliaciją | Programinė įranga 2.8 ar naujesnė ir bet kuris mazgas, kurio pasirašytą transliaciją jūsų mazgas patikrino |
| 🔒 Uždaras spynos (žalia) | **Viešojo rakto šifravimas**: viešasis raktas yra įrašytas ir sutampa, todėl tiesioginės žinutės šiam mazgui šifruojamos, nebent jūsų mazgas turi licenciją | Programinė įranga iki 2.8 arba nepateiktas versijos numeris |
| 🔓 Atidaryta spyna (geltona) | **Nėra viešojo rakto**: šiam mazgui viešasis raktas negautas, todėl tiesioginės žinutės negali būti siunčiamos, nebent jūsų mazgas turi licenciją. Norėdami jo paprašyti, mazgo informacijos puslapyje naudokite **Prašyti naudotojo informacijos** | Programinė įranga iki 2.8 arba nepateiktas versijos numeris |
| Perbrauktas raktas (raudona) | **Viešojo rakto neatitikimas** — po to, kai raktas jau buvo įrašytas, šiam mazgui atėjo kitas raktas. Prieš pasitikėdami patikrinkite | Bet kuri programinės įrangos versija |

Kiekvienas mazgas su programine įranga 2.8 ar naujesne pasirašo savo transliacijas, todėl toje programinėje įrangoje pagrindinė būsena yra pasirašytas, o spynos nerodomos.

Tiesioginės žinutės naudoja viešojo rakto šifravimą, todėl jūsų mazgui prieš siunčiant reikia kito mazgo viešojo rakto. Jis atsisako siuntimo, o ne pereina prie kanalo šifravimo. Licencijuotas (Ham) mazgas rakto nereikalauja: jis niekada nešifruoja, todėl jo tiesioginės žinutės išeina nešifruotos, ir jas priima tik licencijuotas mazgas. Raktai ateina su mazgo informacija, todėl atviros spynos paprastai pačios išnyksta, kai tas mazgas tinkamai pasirodo.

Neatitikimas niekada nepakeičia jau turimo rakto. Programa išlaiko pirmąjį įrašytą raktą ir atmeta naują, kaip daro programinė įranga, todėl atsitiktinė ar priešiška mazgo informacija negali tyliai sugadinti šifruotos žinučių siuntimo kontaktui. Mazgo informacijos puslapyje rodomi abu raktai, **Įrašytas viešasis raktas** ir **Naujas viešasis raktas**; palaikykite pirštą ant bet kurio, kad jį nukopijuotumėte.

Programinėje įrangoje 2.8 mazgo numeris gaunamas iš viešojo rakto, bet raktą, kuris sukuria pasirinktą numerį, lengva sugeneruoti, todėl sutapęs numeris nieko neįrodo. Kai abu raktai sukuria mazgo numerį, įspėjime tai pasakoma.

Prieš pasitikėdami bet kuriuo iš jų, palyginkite abu raktus su savininku. Tik kai savininkas patvirtina naują raktą, pavyzdžiui, po mazgo atstatymo programinėje įrangoje senesnėje nei 2.8, palieskite ir laikykite mazgą, būdami prisijungę prie savo įrenginio, pasirinkite **Pašalinti** ir leiskite dviem mazgams vėl apsikeisti raktais. Jei tai padarysite anksčiau, jūsų mazgas pasitikės tuo raktu, kurį pirmą išgirs, o tai gali nebūti savininko raktas.

## Greiti veiksmai

Mazgų sąraše galite:
- **Palieskite** mazgą, kad pamatytumėte jo informacijos puslapį
- **Palieskite ir laikykite** greitiems veiksmams:
  - **Žinutė**, kad atvertumėte tiesioginę žinutę
  - **Nustatyti rodomą vardą**, kad mazgui suteiktumėte [vietinį vardą](#rodomi-vardai)
  - **Pridėti į mėgstamus** arba **Pašalinti iš mėgstamų**
  - **Nutildyti pranešimus** arba **Įjungti pranešimus**, rodoma tik tada, kai jūsų mazgas pranešė apie programinę įrangą 2.7.18 ar naujesnę
  - **Maršruto sekimas**, rodo **Maršruto sekimas po** *N* **s** ir 10 sekundžių po bet kurios maršruto užklausos lieka neaktyvus
  - **Atidaryti kompasą**, mazgui su pozicija
  - **Atidaryti tinklo vaizdą**, mazgui su pozicija telefone, palaikančiame [AR tinklo vaizdą](map-and-waypoints#ar-tinklo-rodinys)
  - **Ignoruoti** arba **Pašalinti iš ignoruojamų**
  - **Pašalinti**

Kol mazgas ignoruojamas, jo mėgstamo, žinutės, maršruto sekimo ir pašalinimo veiksmai yra neaktyvūs.

Palietę ir laikydami **savo mazgą**, gausite atskirą meniu tik su šiais veiksmais; kiekvienas rodomas tik tada, kai mazgas prisijungęs:

- **Atnaujinti būseną** atveria naudotojo nustatymų ekraną su žymekliu jau Būsenos pranešimo lauke. Reikia programinės įrangos 2.7.20 ar naujesnės su įtrauktu Būsenos pranešimo moduliu. Patį lauką žr. [Nustatymai — Įrenginys ir naudotojas](settings-radio-user).
- **Redaguoti vardą** atveria [Nustatymai — Įrenginys ir naudotojas](settings-radio-user), kur keičiate vardą, kurį jūsų mazgas transliuoja visiems.
- **Bendrinti kontaktą** atveria [kontakto langą](#kontakto-bendrinimas), programinėje įrangoje 2.6.8 ar naujesnėje.

## Kontakto bendrinimas

Mazgo informacijos ekrane palieskite **Bendrinti kontaktą**, kad gautumėte nuorodą ir QR kodą tam mazgui. Tame pačiame lange **Bendrinti nuorodą** atveria Android bendrinimo langą su QR kodu kaip paveikslėliu, kad gavėjas galėtų jį nuskaityti iš kito ekrano (kompiuteryje **Įrašyti QR kodą** išsaugo kodą kaip PNG), **Įrašyti į NFC žymą** įrašo jį į įrašomą NFC žymą, o **Kopijuoti** deda į iškarpinę. Kol šis langas atidarytas ir yra priešais jus, telefonas tą pačią nuorodą siūlo ir bet kuriam NFC skaitytuvui, todėl kas nors gali gauti kontaktą tiesiog prisilietęs telefonu prie jūsų, be jokios žymos.

Taip bendrinant savo kontaktą jis pažymimas kaip asmeniškai patikrintas, todėl tas, kas jį importuoja, mato **Patikrintas kontaktas** piktogramą, o ne pasirašytą. Perduodant kito asmens kontaktą, perduodama tik tai, ką jūsų programa jau buvo įrašiusi apie jį.

### Vardo lipduko spausdinimas

Android telefone su Bluetooth tame pačiame lange **Spausdinti etiketę** spausdina kontaktą kaip vardo lipduką ant Niimbot D110 etikečių spausdintuvo, įdėjus 12 mm iškertamų etikečių, arba ant Niimbot B1, įdėjus 50 mm pločio iškertamų etikečių. Lipduke yra kontakto QR kodas, trumpas ir ilgas pavadinimai bei mazgo ID. D110 atveju, jei trumpas pavadinimas yra vienas emodži, jis dešinėje kaip smeigtukas, o ilgas pavadinimas tampa dideliu tekstu.

Spausdinimo lange matote etiketę tokią, kokia ji bus atspausdinta. Pasirinkite **Etiketės ilgis** pagal ritinį: 30 mm ar 40 mm D110 atveju, kur 40 mm etiketė prideda antraštės juostą, o B1 atveju — 30 mm, 50 mm apvalią ar 80 mm. B1 spausdina kortelę su antraštės juosta viršuje, vardus ir mazgo ID kairėje, o QR kodą dešinėje; 80 mm kortelė yra ta pati, tik didesnė. Apvali etiketė turi juostą viršuje, trumpą pavadinimą virš QR kodo, o ilgą pavadinimą ir mazgo ID po juo. Kol nebus prijungtas B1, lange etiketė išdėstoma D110 spausdintuvui, o vėliau — paskutiniam naudotam spausdintuvui. Įjunkite spausdintuvą, uždarykite Niimbot programėlę, jei ji atidaryta, ir palieskite spausdintuvą, kai jis pasirodys po **Spausdintuvas**, tada palieskite **Spausdinti**. Programa įsimena ilgį ir spausdintuvą, o kitą kartą, kai jis įjungtas ir langas atidarytas, vėl prisijungia prie to paties spausdintuvo. Spausdintuvas turi savo Bluetooth ryšį, todėl jūsų mazgas lieka prisijungęs.

Ilgas pavadinimas, dėl kurio QR kodas taptų per tankus nuskaitymui, sutrumpinamas tik kode, o ne etiketėje. Pavadinimas, per ilgas etiketei, nukertamas daugtaškiu (…). Kai spausdintuvas sustoja, lange nurodoma priežastis, pavyzdžiui, atidarytas dangtelis ar nėra etikečių.

Norėdami pridėti kito asmens kontaktą, naudokite importavimo mygtuką mazgų sąraše ir pasirinkite **Nuskaityti bendrinamo kontakto QR kodą**, **Nuskaityti bendrinamą kontaktą NFC** arba **Įvesti bendrinamo kontakto nuorodą**. Programa prašo patvirtinti klausimu **Importuoti bendrinamą kontaktą?** ir įspėja, kai kontaktas jau jūsų turimas.

## Rodomi vardai

Bet kuriam mazgui galite suteikti vietinį rodomą vardą, kuris mazgų sąraše, mazgo informacijoje, žinutėse, pranešimuose, žemėlapiuose ir mazgo sekiklio valdiklyje pakeičia jo ilgą pavadinimą. Nustatykite jį mazgo ilgo palietimo meniu (**Nustatyti rodomą vardą**) arba kortelėje **Rodomas vardas** mazgo informacijoje. Išsaugojus tuščią vardą, jis pašalinamas. Vardai ribojami iki 36 baitų UTF-8, tokia pati riba kaip Apple programėlėje.

Avatare visada rodomas mazgo transliuojamas trumpas pavadinimas. Kol nustatytas rodomas vardas, mazgo informacijoje po vardu eilutėje **Ilgas pavadinimas** rodomas tikras transliuojamas ilgas pavadinimas, kad jis liktų matomas.

Rodomi vardai saugomi tik šiame įrenginyje. Jie niekada nesiunčiami per tinklą ir neperduodami kitai programai, todėl QR kodai, kontaktų bendrinimas, pozicijos atidarymas žemėlapių programoje, žinučių, mazgų duomenų bazės ir GPX eksportai visada naudoja tikrą mazgo vardą. Programos atsarginėse kopijose rodomi vardai yra, kaip ir pastabos. Pašalinus mazgą, pašalinamas ir jo rodomas vardas.

Jūsų pačių mazgui taip pat galima nustatyti rodomą vardą kortelėje **Rodomas vardas**. Elementas **Redaguoti vardą** jūsų mazgo ilgo palietimo meniu veikia kitaip: pakeičia vardą, kurį jūsų mazgas transliuoja visiems.

## Filtravimas ir rūšiavimas

### Teksto paieška

Rašykite lauke **Filtras**, kad filtruotumėte mazgus pagal ilgą pavadinimą, trumpą pavadinimą, mazgo ID (šešioliktainiu ar dešimtainiu formatu) arba būsenos pranešimą. Sąrašas atnaujinamas rašant, o eilutė virš lauko parodo, kiek mazgų prisijungę, rodoma ir iš viso.

### Filtrų jungikliai

Rūšiavimo mygtukas paieškos lauko gale atveria meniu su rūšiavimo parinktimis skyrelyje **Rūšiuoti pagal** ir šiais jungikliais skyrelyje **Filtruoti pagal**.

| Filtras | Aprašymas |
|--------|-------------|
| **Slėpti neprisijungusius mazgus** | Rodyti tik mazgus, girdėtus per pastarąsias 2 valandas |
| **Rodyti tik tiesioginius mazgus** | Rodyti tik mazgus, kuriuos jūsų mazgas girdi tiesiogiai per LoRa, be tarpinio perdavimo. Mazgai, girdimi per MQTT, praleidžiami |
| **Įtraukti nežinomus** | Rodyti mazgus, kurie dar nesiuntė naudotojo informacijos. **Įjungta pagal numatymą**, todėl mazgas, girdėtas dar prieš atkeliaujant jo informacijai, lieka matomas; šie mazgai turi ženklelį, žymintį, kad informacija neišsami, ir negali gauti tiesioginių žinučių, kol jų naudotojo informacija neatneša viešojo rakto, nebent jūsų mazgas turi licenciją — tada žinutę priima tik licencijuotas mazgas |
| **Išskirti infrastruktūrą** | Slėpti infrastruktūros vaidmens mazgus (Maršrutuotojas, Maršrutuotojas (vėlyvas), Klientas (bazinis) ir seni Kartotuvo mazgai) bei bet kurį mazgą, kuriam negalima siųsti žinutės, nepriklausomai nuo jo vaidmens |
| **Išskirti MQTT** | Slėpti mazgus, girdėtus tik per MQTT interneto tiltą |
| **Slėpti negirdėtus mazgus** | Slėpti mazgus, kurių jūsų mazgas nebegirdėjo nuo LoRa nustatymų pakeitimo. Pagal numatymą išjungta, ir neveikia, kol jūsų mazgas nevykdo programinės įrangos 2.8.1 ar naujesnės |
| **Tik pasirašyti** | Rodyti tik mazgus, kurių pasirašytas transliacijas jūsų mazgas iš tikrųjų girdėjo ir patikrino. Griežčiau nei piktograma: mazgas su 2.8 rodomas kaip pasirašytas pagal programinės įrangos versiją, dar prieš atkeliaujant bet kokiai pasirašytai transliacijai, o asmeniškai senesnėje programinėje įrangoje patikrintas kontaktas visai nepasirašytas |
| **Tik šifruoti** | Rodyti mazgus, kurių viešasis raktas įrašytas ir atitinka, — jo reikia šifruotai tiesioginei žinutei. Mazgas su raktų neatitikimu išskiriamas |
| **Rodyti tik ignoruojamus mazgus** | Pakeisti sąrašą ignoruojamais mazgais. Kol įjungta, visi kiti mazgai paslepiami, o sąrašo viršuje atsiranda juosta, kuri grąžina į sąrašą |

### Mazgai, negirdėti pagal dabartinius nustatymus

Pasikeitus jūsų mazgo LoRa nustatymams — kitam profiliui, regionui ar dažnio kanalui — mazgai, girdėti pagal senus nustatymus, sąraše vis dar yra, bet jų nebegalima pasiekti. Programinėje įrangoje 2.8.1 ar naujesnėje programa juos pažymi oranžiniu paskutinio girdėjimo laiku ir perbrauktos signalo piktograma bei rodo juostą sąrašo viršuje: **N mazgų negirdėta pagal dabartinius jūsų LoRa nustatymus**. Skaičiuje nėra mėgstamų, jūsų mazgo ir tik per MQTT girdėtų mazgų.

Juostoje yra du veiksmai:

- **Palikti** paslepia juostą ir palieka kiekvieną mazgą vietoje. Programa įsimena pasirinkimą kiekvienam tokiam mazgui, todėl juosta grįžta tik mazgams, kurių nepalikote. Palaikytas mazgas, kurį jūsų mazgas vėl išgirsta, pamirštamas ir po vėlesnio nustatymų pakeitimo skaičiuojamas iš naujo.
- **Pašalinti** prašo patvirtinimo, tada ištrina kiekvieną juostos suskaičiuotą mazgą.

**Pašalinti** yra masinis trynimas ir atšaukti negalima, todėl naudokite **Palikti**, jei ketinate grįžti prie senų nustatymų. Pašalinti mazgai vėl atsiranda, jei jūsų mazgas juos vėl išgirs.

Filtras **Slėpti negirdėtus mazgus** atlieka tą patį slėpimą, bet nieko neištrina.

### Rūšiavimo parinktys

| Rūšiavimas | Aprašymas |
|------|-------------|
| **Paskutinį kartą girdėti** | Pirmiausia naujausiai girdėti mazgai |
| **A–Ž** | Rūšiuojama pagal ilgą mazgo pavadinimą |
| **Atstumas** | Pirmiausia artimiausi mazgai (reikia dalytis pozicija) |
| **Šuoliai iki mazgo** | Pirmiausia mažiausiai tarpinių šuolių |
| **Kanalas** | Grupuojama pagal kanalo indeksą |
| **per MQTT** | Grupuojama pagal MQTT ir tiesiogiai girdėtus mazgus |
| **per mėgstamą** (numatytasis) | Pirmiausia mėgstami mazgai, tada likę |

## Mazgai pagal šuolius

Palieskite šuolių histogramos piktogramą mazgų sąrašo viršuje, kad atvertumėte **Mazgai pagal šuolį** — stulpelinę diagramą, rodančią, kiek mazgų yra kiekvienu šuolių atstumu (0 = tiesiogiai, 1 = vienas tarpinis mazgas ir t. t.). Diagramą filtruokite pagal paskutinio girdėjimo laiką — **Visi**, **1 valanda**, **8 valandos** arba **24 val.** — kad palygintumėte paskutinę valandą su ilgesniu laikotarpiu ir įvertintumėte, kaip užimtas ir plačiai išsidėstęs jūsų vietinis tinklas.

## Mazgo informacija

Palietus mazgą, atveriamas išsamios informacijos vaizdas. Išsamią informaciją apie rodiklius ir telemetriją žr. [Mazgo rodikliai](node-metrics).

Signalo kokybė vertinama pagal jūsų modemo profilį. Tas pats SNR gali būti geras ilgojo nuotolio profilyje ir prastas greitesniame. SNR spalvos maršruto sekimo ir kaimynų informacijos rodiniuose taip pat naudoja tą profilį. RSSI tekstas turi savo stiprumo spalvas; jis veikia kokybės vertinimą tik tada, kai yra ir triukšmo lygio rodmuo.

Kortelėje **Išsami informacija** rodomi mazgo trumpas pavadinimas, vaidmuo, būsenos pranešimas, ID, paskutinio girdėjimo laikas, šuoliai iki mazgo, veikimo laikas, SNR ir RSSI, perdavimo kanalas, per kurį jis paskutinį kartą girdėtas, jo **Saugumo** būsena ir viešasis raktas:

![Mazgo informacijos skyrius](../../assets/screenshots/nodes_detail_section.png)

Eilutinės būsenos rodikliai leidžia vienu žvilgsniu matyti pagrindinius rodiklius:

| Rodiklis | Ekrano nuotrauka |
|-----------|------------|
| Signalo kokybė | ![Signalas](../../assets/screenshots/nodes_signal_info.png) |
| Baterijos lygis | ![Baterija](../../assets/screenshots/nodes_battery_info.png) |
| Šuolių skaičius | ![Šuoliai](../../assets/screenshots/nodes_hops_info.png) |
| Paskutinį kartą girdėta | ![Paskutinį kartą girdėta](../../assets/screenshots/nodes_last_heard.png) |
| Atstumas | ![Atstumas](../../assets/screenshots/nodes_distance_info.png) |

### Aparatinės įrangos palaikymo būsena

Kai mazgo aparatinė įranga atpažįstama, informacijos vaizde nurodomas įrenginys ir jo palaikymo būsena, paimta iš pradinio projekto įrenginių registro, o ne iš programos:

| Žymė | Reikšmė |
| --- | --- |
| Rozetė (žalia) | **Palaikoma** — aparatinė įranga, kurią pradinis projektas aktyviai palaiko |
| Veržliaraktis (dangaus mėlyna) | **Nepriklausoma gamintojo aparatinė įranga** — sukurta ir išbandyta nepriklausomo gamintojo; rodoma kaip atskira pakopa, nepriklausomai nuo to, ar projektas ją jau pakėlė |
| Nepatvirtinta (raudona) | **Palaikoma bendruomenės** — aparatinė įranga, kurios projektas aktyviai nepalaiko, įskaitant senas plokštes |

Žymė visada pridedama kartu su ženklu, todėl būsena niekada nereiškiama vien spalva.

### 3D įrenginio modelis

Kai Meshtastic žiniatinklio įrašymo įrankis turi mazgo aparatinės įrangos 3D modelį, įrenginio paveikslėlyje informacijos ekrane atsiranda 3D ženklelis. Palieskite jį, kad modelis atsidarytų per visą ekraną, kur jį galite pasukti vilkdami. Google Play versijose **Žiūrėti jūsų erdvėje** padeda modelį ant tikro paviršiaus tikru dydžiu per ARCore, o Android 10 ir naujesnėse versijose užrakto mygtukas išsaugo vaizdą į Pictures/MT_SW. FOSS ir kompiuterio versijose modelis rodomas be AR vaizdo.

Modelį taip pat galima sukti naršyklėje, „iPhone“ ir „iPad“, irgi be AR rodinio.

Bananos mygtukas (**Banana dėl mastelio**) pastato tikro dydžio bananą šalia įrenginio modelio peržiūros lange ir AR vaizde. Banana yra 185 mm (7,3 in) aukščio, todėl parodo, koks didelis įrenginys. Kiekvieną kartą atvėrus modelį, ji išjungta.

### Įrenginio nuorodos („Noriu vieno“)

Kai mazgo aparatinė įranga atpažįstama, informacijos vaizde rodomas išskleidžiamas skyrius **„Noriu vieno“**, su nuorodomis į vietas, kur galima nusipirkti ar sužinoti daugiau apie tą įrenginį: gamintojo produkto puslapis, produkto variantai ir regioninės prekybos vietos (pvz., AliExpress, Amazon ir palaikomi pardavėjai), filtruojamos pagal jūsų šalį. Kiekviena nuoroda atsidaro per `msh.to` peradresavimo paslaugą. Įrenginiai be atitinkamų nuorodų šio skyriaus nerodo.

Pilnas naršomas visų nuorodų katalogas taip pat pasiekiamas **Nustatymai → Įrenginių nuorodos**. Šis punktas paslėptas, kai nustatymai atidaryti nuotoliniam mazgui.

Kai kurios nuorodos yra partnerių nuorodos. Abi vietos tai nurodo virš nuorodų: produktų nuorodos gali būti partnerių nuorodos, o pirkimai gali atnešti Meshtastic komisinį atlyginimą.

### Nuotolinis apvalkalas

**Atidaryti terminalą**, mazgo kortelėje **Administravimas**, atveria apvalkalą Linux mazge, kuriame veikia `meshtasticd` 2.8.2 ar naujesnė versija, perduodamą per tinklą. Mazgas jį priima tik iš mazgo, kurio viešasis raktas yra jo sąraše **Saugumas → Administratoriaus raktas** — to paties sąrašo, kurį naudoja nuotolinis administravimas. Apvalkalas išjungtas, kol mazgo operatorius jo neįjungia nustatydamas `DMShell: true` skyriuje `Security` savo `config.yaml` faile. Programa pirmiausia pradeda administravimo sesiją, jei jos nėra, o kortelės antraštė rodo, ar ji aktyvi. Eilutė gali pasirodyti bet kuriame `meshtasticd` mazge, dar prieš tai, kai programa sužino jo programinės įrangos versiją; senesnis mazgas atmeta apvalkalą, kai jis atidaromas. Terminalas užima visą langą. Jei mazgas niekada neatsako, ekrane po minutės tai pasakoma; mazgas su išjungtu apvalkalu neatsako niekaip.

Tinklas perduoda kelis šimtus baitų per sekundę, todėl terminalas sukurtas atsižvelgiant į tai:

- Kai mazgas pakartoja pirmą eilutės simbolį, tai, ką įvedate, žymeklyje rodoma **pabraukta**, kol mazgas to nepakartoja. Užklausoje, kuri nekartoja, pavyzdžiui, slaptažodyje, nieko nerodoma; eilučių režime komandų laukas slepia tekstą ir jo neįrašo į istoriją.
- Poantraštėje rodomas išmatuotas kelionės laikas (round trip). Kai mazgas nustoja atsakinėti, viršuje esanti eilutė parodo, kiek laiko praėjo nuo paskutinio girdėjimo.
- Dvi papildomų klavišų eilutės turi **ESC**, **TAB**, rodykles, **HOME**, **END**, **PGUP** ir **PGDN**. **CTRL** ir **ALT** yra įsitvirtinantys: palieskite vieną kartą, kad galiotų kitam klavišui, du kartus, kad užsirakintų, trečią kartą, kad atsileistų. **CTRL**, o po to **c**, nutraukia vykdomą komandą. Fizinės klaviatūros Ctrl ir Alt veikia įprastai.
- **Eilučių režimas**, meniu **⋮**, suteikia komandų lauką: kiekviena komanda išsiunčiama viename perdavime, **↑** ir **↓** atgauna ankstesnes komandas be klausimo mazgui, o žymos siūlo dažnas `meshtasticd` serverio komandas. Tai pigiausias būdas naudotis apvalkalu užimtame tinkle.
- Meniu **⋮** taip pat įdeda tekstą iš iškarpinės ir keičia teksto dydį.

Spalvos, progreso eilutės ir `clear` rodomi taip, kaip darbalaukio terminale. Pilno ekrano programos, pavyzdžiui, `vi` ar `top`, kiekvienam klavišui perpiešia visą ekraną, ko tinklas nepajėgia perduoti, todėl terminalas vietoj to rodo pranešimą.

## Kai mazgų nematyti

Sąrašas lieka tuščias, kol jūsų mazgas negirdi kito mazgo.

- **Nėra prijungto įrenginio** — programa neprisijungusi prie mazgo. Žr. [Ryšiai](connections).
- **Ieškoma mazgų** — mazgas prijungtas ir klauso, bet dar nieko nėra atėję. Patikrinkite, ar jo regionas ir modemo profilis atitinka aplinkinį tinklą, ir palikite įjungtą **Įtraukti nežinomus**, kad mazgas, kuris dar nepateikė savo vardo, vis tiek būtų rodomas. Žr. [Nustatymai — Įrenginys ir naudotojas](settings-radio-user).
- Tikėtino mazgo nėra — patikrinkite filtrų jungiklius. **Rodyti tik tiesioginius mazgus**, **Išskirti MQTT** ir **Išskirti infrastruktūrą** kiekvienas paslepia visą mazgų kategoriją.

## Susijusios temos

- [Mazgo rodikliai](node-metrics) — išsamūs telemetrijos skydeliai kiekvienam mazgui
- [Žinutės ir kanalai](messages-and-channels) — siųskite tiesioginę žinutę mazgui
- [Žemėlapis ir taškai](map-and-waypoints) — mazgų pozicijos žemėlapyje
- [Vietinio tinklo atradimas](discovery) — maršruto sekimas ir kaimynų informacija tinklo topologijai tirti
- [Signalo matuoklis](signal-meter) — ką reiškia signalo juostos
