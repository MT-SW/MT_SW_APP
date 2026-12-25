---
title: Nustatymai — Moduliai ir administravimas
parent: Naudotojo vadovas
nav_order: 8
last_updated: 2026-11-20
description: Configure optional feature modules (MQTT, telemetry, canned messages, TAK, and more) and perform device administration.
aliases:
  - modules
  - module-config
  - administration
---

# Nustatymai — Moduliai ir administravimas

Sukonfigūruokite pasirinktinius funkcijų modulius ir atlikite įrenginio administravimą. Moduliai praplečia MT_SW specializuotomis galimybėmis — kiekvienas gali būti įjungiamas ar išjungiamas atskirai.

Įjunkite tik tuos modulius, kuriuos naudojate. Nenaudojamų modulių išjungimas sumažina eterio laiko sąnaudas, taupo bateriją ir supaprastina konfigūraciją. Modulis, kurio tikitės, gali būti nerodomas dėl trijų priežasčių: jūsų mazgo vaidmuo jo neįjungia, jūsų programinė įranga senesnė už versiją, kurioje jis atsirado, arba programinės įrangos sudėtis šiai aparatinei įrangai jo neįtraukia.

Modulių nustatymai naudoja kortelių išdėstymą su jungikliais, išskleidžiamaisiais sąrašais, teksto laukais ir slankikliais:

![Jungiklio nustatymas įjungtoje padėtyje](../../assets/screenshots/settings_switch.png)

![Išskleidžiamasis nustatymas, išskleistas parodyti parinkčių sąrašą](../../assets/screenshots/settings_dropdown.png)

![Teksto lauko nustatymas su įvesta verte](../../assets/screenshots/settings_text_field.png)

![Modulio nustatymų kortelė su pavadinimu ir sugrupuotais valdikliais](../../assets/screenshots/settings_titled_card.png)

## Modulių konfigūracija

Visi moduliai yra po **Nustatymai → Modulių konfigūracija**.

Įrašius modulio ekraną, mazgas paleidžiamas iš naujo: mygtukas rodo **Įrašyti ir paleisti iš naujo**, o mazgas kelias sekundes po to nepasiekiamas. Išimtys — Išorinis pranešimas ir Mesh signalas: jų mygtukas rodo **Įrašyti**. Išorinis pranešimas kai kuriems pakeitimams vis tiek gali paleisti mazgą iš naujo, o Mesh signalo pakeitimas taikomas be paleidimo iš naujo.

### MQTT modulis

Perduoda mesh žinutes į MQTT brokerį ir iš jo interneto ryšiui. Taip galite išplėsti savo mesh tinklą už LoRa ryšio zonos ribų arba integruoti jį su namų automatikos sistemomis.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Adresas | MQTT brokerio adresas | `mqtt.meshtastic.org` |
| Šifravimas įjungtas | Siunčiami paketai vis dar šifruojami kanalo raktu | Įjungta |
| JSON išvestis įjungta | Skelbti ir gauti MQTT žinutes kaip JSON. Rodoma tik mazgui su programine įranga senesne nei 2.8 (kuri JSON palaikymą pašalino), arba kol nustatymas dar įjungtas | Išjungta |
| Pranešimas žemėlapiui | Skelbti poziciją viešajame žemėlapyje — žr. toliau einančią žemėlapio pranešimo kortelę | Išjungta |
| MQTT kliento tarpinis serveris | Leisti prijungtai programai perduoti mazgo MQTT srautą, o ne tam, kad mazgas pats pasiektų brokerį | Išjungta |
| MQTT įjungtas | Įjungti MQTT tiltą | Išjungta |
| MQTT tarpinis serveris šioje programoje | Programos pusė **MQTT kliento tarpinio serverio**: ar ši programa veikia kaip tas tarpinis serveris. Rodo, ar tarpinis serveris veikia, ir gali būti įjungtas tik tada, kai įjungti **MQTT įjungtas** ir **MQTT kliento tarpinis serveris**. Žr. [MQTT](mqtt) | — |
| Slaptažodis | Autentifikavimo slaptažodis | Viešojo brokerio |
| Šakninė tema | Pagrindinis MQTT temos kelias | `msh` |
| TLS įjungtas | Naudoti saugų ryšį | Išjungta |
| Naudotojo vardas | Autentifikavimo naudotojo vardas | Viešojo brokerio |

Įjungus **Pranešimas žemėlapiui**, atsiranda sutikimo kortelė, pavadinta *Sutikimas siųsti nešifruotus mazgo duomenis per MQTT*, o po ja — jungiklis **Sutinku.**. Likusi kortelės dalis ekrane neatsiranda, kol nesutinkate:

| Nustatymas | Aprašymas |
|---------|-------------|
| Sutinku. | Aiškus sutikimas siųsti savo mazgo duomenis, įskaitant apytikslę poziciją, nešifruotai. Be jo žemėlapio pranešimas nepradedamas |
| Žemėlapio skelbimo intervalas | Kaip dažnai pranešti. Išskleidžiamasis sąrašas su fiksuotais intervalais nuo 1 valandos iki 72 valandų — trumpesnių nesiūloma |
| Tikslumo slankiklis | Slankiklis neturi savo etiketės. Jis nustato, kiek šiurkščiai skelbiama jūsų pozicija, nuo 12 iki 15; eilutė apačioje rodo *±* gautą atstumą jūsų vienetais |

Išsamų naudojimo vadovą, įskaitant šifravimą, privatumą ir brokerio nustatymą, žr. [MQTT](mqtt).

### Serijinio ryšio modulis

Įjungia serijinio prievado ryšį išorinėms įrenginių integracijoms (GPS moduliai, jutikliai ar pasirinktinė aparatinė įranga). Įjungus, mazgo serijinis prievadas gali siųsti ir gauti protobuf ar tekstinius duomenis, todėl išoriniai mikrovaldikliai ar kompiuteriai gali sąveikauti su tinklu.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Greitis | Prievado greitis nuo **110 Baud** iki **921600 Baud** | Numatytasis |
| Aidas | Siųsti atgal per serijinį prievadą paketus, kuriuos siunčiate | Išjungta |
| Režimas | Kokį protokolą kalba prievadas: **Numatytasis**, **Paprastas**, **Protobufs**, **Tekstinė žinutė**, **NMEA pozicijos** arba **CalTopo**, taip pat `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` ir `LOGTEXT` pagal jų programinės įrangos pavadinimus | Numatytasis |
| Perrašyti konsolės serijinį prievadą | Perimti prievadą, kurį paprastai naudoja derinimo konsolė | Išjungta |
| Gavimo duomenų (rxd) GPIO kontaktas / Siuntimo duomenų (txd) GPIO kontaktas | GPIO kontaktai serijiniam ryšiui | 0 |
| Serijinis ryšys įjungtas | Įjungti serijinį ryšį | Išjungta |
| Laiko limitas | Kiek laukti prieš laikant gautus duomenis pilnu paketu. 0 naudoja 250 ms | 0 |

### Išorinio pranešimo modulis

Valdo signalus garsiakalbiu, LED ar vibracija jūsų mazgo aparatinėje įrangoje. Naudinga įrenginiams, kurie turi fiziškai signalizuoti, kai atvyksta žinutė — ypač priežiūros nereikalaujančioms ar lauko instaliacijoms.

Yra du nepriklausomi paleidikliai — gaunama **žinutė** ir gautas **varpelio** simbolis — ir kiekvienas gali atskirai valdyti LED, garsiakalbį ir vibracijos variklį, iš viso šeši jungikliai. Programinė įranga modulį įjungia ir parenka išėjimus aparatinėje įrangoje, kuri turi garsiakalbį, vibracijos variklį ar pranešimo LED; kitur viskas pradžioje išjungta.

| Nustatymas | Aprašymas |
|---------|-------------|
| Aktyvus | Ar LED kontaktas aktyvus aukštu, ar žemu lygiu. Rodoma, kai nustatytas **Išvesties kontaktas GPIO** |
| Įspėti gaunant varpelį / GPIO garsiakalbis įspėja gaunant varpelį / GPIO vibracijos variklis įspėja gaunant varpelį | Kurie išėjimai suveikia gavus varpelio simbolį |
| Įspėti gaunant žinutę / GPIO garsiakalbis įspėja gaunant žinutę / Vibracijos variklio įspėjimas | Kurie išėjimai suveikia gavus žinutę |
| Išorinis pranešimas įjungtas | Pagrindinis modulio jungiklis |
| GPIO išvesties trukmė | Kiek laiko trunka vienas įspėjimas |
| Priminimo laiko limitas | Kartoti įspėjimą tiek laiko, kol jis patvirtinamas. **Nenustatyta** išjungia priminimus |
| Išvesties kontaktas GPIO | Kontaktas, prie kurio prijungtas LED |
| Garsiakalbio išvesties kontaktas GPIO | Kontaktas, prie kurio prijungtas garsiakalbis |
| Vibracijos variklio išvesties kontaktas GPIO | Kontaktas, prie kurio prijungtas vibracijos variklis |
| Skambutis | PWM garsiakalbiu grojamas tonas RTTTL formatu. Galima importuoti iš failo |
| Naudoti I2S kaip garsiakalbį | Vietoj to įspėjimą siųsti per I2S garso išvestį |
| Naudoti PWM garsiakalbį | Valdyti garsiakalbį PWM, leidžiant tonus, o ne vieną aukštį. Rodoma, kai nustatytas **Garsiakalbio išvesties kontaktas GPIO** |

### Saugoti ir perduoti toliau modulis

Buferizuoja žinutes mazgams, kurie laikinai buvo išjungti, o kai tie mazgai vėl prisijungia, jas pakartoja. Būtinas mesh tinklams, kuriuose mazgai reguliariai patenka į zoną ir iš jos išeina — užtikrina, kad žinutės neprarandamos trumpų atjungimų metu. Serveriui reikalingas ESP32 su PSRAM arba Linux `meshtasticd` mazgas. Mazgas su Maršrutuotojo ar Maršrutuotojo (vėlyvas) vaidmeniu veikia kaip serveris, net kai serverio nustatymas išjungtas.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Didžiausia istorijos grąžinimo riba | Daugiausia išsaugotų žinučių, grąžinamų vienai užklausai. 0 naudoja 25 | 0 |
| Istorijos grąžinimo langas | Kiek minučių atgal grąžinamos išsaugotos žinutės. 0 naudoja 240 | 0 |
| Įrašų skaičius | Daugiausia žinučių, kurias saugoti. 0 naudoja tris ketvirtadalius laisvo PSRAM | 0 |
| Siųsti gyvybės signalą | Periodiškai skelbti, kad šis mazgas yra saugojimo ir perdavimo serveris | Išjungta |
| Serveris | Veikti kaip saugojimo ir perdavimo serveris mesh tinklui | Išjungta |
| Saugojimas ir perdavimas įjungti | Įjungti saugojimą ir perdavimą | Išjungta |

### Nuotolio testo modulis

Automatinis nuotolio testavimo įrankis ryšio kokybei tarp mazgų įvertinti. Įjungus, mazgas reguliariai siunčia testines žinutes su didėjančiais skaitikliais. Imtuvo mazgas jas įrašo, todėl galite eiti ar važiuoti tolyn ir vėliau išanalizuoti, kokiu atstumu žinutės nebeatkeliavo.

Nuotolio testas veikia tik apsaugotame pagrindiniame kanale. Kol pagrindinis kanalas vis dar naudoja numatytąjį kanalo raktą, intervalo ir CSV valdikliai lieka neaktyvūs — jau įjungtą modulį vis tiek galite išjungti — o įrašant modulis priverstinai išjungiamas, jei kanalas grįžo prie viešo.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Nuotolio testas įjungtas | Įjungti nuotolio testavimą | Išjungta |
| Įrašyti | Įrašyti gautus testo duomenis kaip CSV mazgo failų sistemoje. Tik ESP32 mazgams | Išjungta |
| Siuntėjo intervalas | Laikas tarp testinių siuntimų, pasirenkamas iš fiksuotų intervalų išskleidžiamojo sąrašo. **Nenustatyta** sustabdo siuntimą | Nenustatyta |

### Telemetrijos modulis

Valdo, kokius telemetrijos duomenis jūsų mazgas bendrina su mesh tinklu. Telemetrija apima įrenginio būklę (baterija, veikimo laikas) ir aplinkos jutiklių duomenis (temperatūra, drėgmė, slėgis).

Kiekviena iš keturių rodiklių grupių turi savo įjungimo jungiklį ir savo intervalą, todėl baterijos būklę galite pranešti dažnai, o jutiklius — retai. Intervalai svyruoja nuo 30 minučių iki 72 valandų.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Oro kokybės rodikliai įjungti | Pranešti kietųjų dalelių ir CO₂ jutiklių duomenis | Išjungta |
| Oro kokybės rodiklių intervalas | Kaip dažnai juos pranešti | — |
| Transliuoti įrenginio rodiklius | Siųsti įrenginio rodiklius į mesh tinklą. Kai išjungta, jie siunčiami tik prijungtiems klientams. Rodoma tik programinėje įrangoje 2.7.13 ir naujesnėje | Išjungta |
| Įrenginio rodiklių intervalas | Kaip dažnai pranešti apie bateriją, veikimo laiką ir kanalo užimtumą | — |
| Rodyti Farenheitą | Naudoti °F mazgo ekrane. Tai tik mazgo ekranas — programa seka jūsų telefono vietovę, žr. [Vienetai ir vietovė](units-and-locale) | Išjungta |
| Aplinkos rodikliai įjungti | Pranešti prijungtų aplinkos jutiklių duomenis | Išjungta |
| Aplinkos rodiklių intervalas | Kaip dažnai juos pranešti | — |
| Galios matavimas įjungtas | Pranešti kiekvieno kanalo įtampos ir srovės rodmenis | Išjungta |
| Galios rodiklių intervalas | Kaip dažnai juos pranešti | — |
| Galios ekranas | Rodyti galios rodmenis ir įrenginio ekrane | Išjungta |
| Rodyti oro kokybę įrenginio ekrane | Rodyti oro kokybės rodmenis ir įrenginio ekrane. Rodoma programinėje įrangoje 2.7.18 ir naujesnėje | Išjungta |
| Rodyti aplinką įrenginio ekrane | Rodyti aplinkos rodmenis ir įrenginio ekrane | Išjungta |

Palaikomus jutiklius ir konfigūravimo rekomendacijas žr. [Telemetrija ir jutikliai](telemetry-and-sensors).

### Paruoštų žinučių modulis

Iš anksto sukonfigūruotos žinutės, pasiekiamos iš mazgo fizinių mygtukų (mazgams su sukamaisiais enkoderiais, klaviatūromis ar panašia įvesties aparatine įranga). Apibrėžkite greito siuntimo žinučių sąrašą, kurį galima perduoti be prijungto telefono — idealu naudojimui lauke.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Sukimo įvykis pagal laikrodžio rodyklę / Sukimo įvykis prieš laikrodžio rodyklę / Enkoderio paspaudimo įvykis | Kokį klavišo įvykį sukuria kiekvienas enkoderio veiksmas: **Nėra**, **Aukštyn**, **Žemyn**, **Kairėn**, **Dešinėn**, **Pasirinkti**, **Atgal** arba **Atšaukti** | Nėra |
| Žinutės | Sąrašas žinučių, atskirtų naujomis eilutėmis | Tuščias |
| Kontaktas A / Kontaktas B / Paspaudimo kontaktas | Trys kontaktai, prie kurių prijungtas sukamasis enkoderis | 0 |
| Sukamasis enkoderis | Naudoti sukamąjį enkoderį kaip įvesties įrenginį | Išjungta |
| Siųsti varpelį | Siųsti varpelio simbolį kartu su žinute, kad gaunamo mazgo Išorinio pranešimo modulis galėtų suskambėti | Išjungta |
| Įvestis aukštyn/žemyn/pasirinkti | Atskira, paprastesnė įvesties schema naudojant aukštyn/žemyn/pasirinkimo mygtukus, o ne enkoderį | Išjungta |

Kai kurios plokštės su įmontuotais enkoderiais ar klavišais atsiunčiamos su jau užpildytais įvesties nustatymais. Du senesni laukai — **Paruoštos žinutės įjungtos** ir **Leisti įvesties šaltinį** — rodomi tik mazgui su programine įranga senesne nei 2.7 arba kol jie dar turi reikšmę.

### Garso modulis

Codec2 garso palaikymas mažo pralaidumo balso ryšiui per mesh tinklą. Tai **eksperimentinė** funkcija, kuri balsą koduoja į labai mažus duomenų paketus naudodama Codec2 kodeką. Reikia konkrečios aparatinės įrangos, I2S mikrofono ir garsiakalbio, o balso kokybė žema.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Bitų sparta | Codec2 bitų sparta nuo **450 bps** iki **3200 bps**. Žemesnės spartos naudoja mažiau pralaidumo ir duoda prastesnį garsą | Numatytasis |
| Codec2 įjungtas | Įjungti garso modulį | Išjungta |
| I2S taktinio signalo kontaktas | GPIO kontaktas I2S bitų taktiniam signalui | 0 |
| I2S duomenų įvesties kontaktas | GPIO kontaktas I2S duomenų įvesčiai | 0 |
| I2S duomenų išvesties kontaktas | GPIO kontaktas I2S duomenų išvesčiai | 0 |
| I2S žodžio pasirinkimo kontaktas | GPIO kontaktas I2S žodžio pasirinkimui | 0 |
| PTT kontaktas | GPIO kontaktas mygtukui „spausti kalbėti“. 0 naudoja GPIO 39 | 0 |

### Nuotolinės aparatinės įrangos modulis

GPIO valdymas per mesh tinklą. Leidžia nuotoliniam mazgui skaityti ar rašyti kito mazgo GPIO kontaktus — naudinga relėms įjungti, jungikliams skaityti ar išorinei aparatinei įrangai valdyti iš atstumo.

> ⚠️ **Įspėjimas:** įjungus **Leisti neapibrėžtų kontaktų prieigą**, nuotoliniai mazgai gauna prieigą prie visų GPIO kontaktų, o tai gali trukdyti paties mazgo aparatinei įrangai. Įjunkite tik specialiuose GPIO mazguose.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Leisti neapibrėžtų kontaktų prieigą | Leisti prieigą prie bet kurio GPIO kontakto (saugumo rizika) | Išjungta |
| Prieinami kontaktai | Iki 4 GPIO kontaktų, kuriuos šis mazgas atskleidžia nuotoliniam skaitymui ar rašymui | Nėra |
| Nuotolinė aparatinė įranga įjungta | Įjungti nuotolinę GPIO prieigą | Išjungta |

### Kaimynų informacijos modulis

Skelbia informaciją apie tiesiogiai girdimus kaimynus, leisdamas kurti mesh topologijos žemėlapį. Kiekvienas įjungtas mazgas reguliariai dalijasi savo girdimų kitų mazgų sąrašu ir jų signalo kokybe.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Kaimynų informacija įjungta | Įjungti kaimynų skelbimą | Išjungta |
| Siųsti per LoRa | Skelbti kaimynų informaciją ir per LoRa, ne tik per MQTT ir prijungtą programą. Neprieinama kanale, kuris naudoja numatytąjį raktą ir pavadinimą | Išjungta |
| Atnaujinimo intervalas | Kaip dažnai skelbti kaimynų sąrašą, sekundėmis. Mažiausiai 4 valandos | 0 (programinės įrangos numatytasis) |

Kaip naudoti kaimynų duomenis mesh topologijai tirti, žr. [Vietinio mesh tinklo atradimas](discovery).

### Aplinkos apšvietimo modulis

Valdo įmontuotus NeoPixel ar kitus adresuojamus RGB LED palaikomoje aparatinėje įrangoje. Gali būti naudojama vizualiems būsenos rodikliams, pranešimų šviesoms ar dekoratyviniams efektams.

Spalvą pasirinkite per pavyzdžio **Iš anksto nustatytos spalvos** eilutę arba slankikliais **Raudona**, **Žalia** ir **Mėlyna**. **Išplėstiniai** atveria skaitinius laukus toms pačioms trims vertėms.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Srovė | LED valdymo srovė, nuo 0 iki 31 | 10 |
| LED būsena | Įjungti arba išjungti LED | Išjungta |
| Raudona / Žalia / Mėlyna | Atskiros spalvos kanalų vertės, nuo 0 iki 255 | Išvedama iš mazgo numerio |

### Aptikimo jutiklio modulis

Paverčia jūsų mazgą judesio ar durų jutiklio įspėjimų sistema. Kai GPIO kontaktas aptinka būsenos pasikeitimą (aptiktas judesys, atidarytos durys), mazgas per mesh tinklą paskelbia įspėjimo žinutę.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Aptikimo jutiklis įjungtas | Įjungti aptikimo jutiklį. Jis taip pat turi būti įjungtas mazgams, kurie gauna jo įspėjimus ar braižo jo žurnalą | Išjungta |
| Stebimas GPIO kontaktas | GPIO kontaktas, prijungtas prie jutiklio. 0 išjungia modulį | 0 |
| Mažiausias laikas tarp aptikimo transliacijų | Mažiausias laikas tarp įspėjimų transliacijų | 0, kurį programinė įranga laiko kaip 1 valandą (Maršrutuotojo vaidmenims — 12 valandų) |
| Pavadinimas | Individualus šio jutiklio pavadinimas, naudojamas jo žinutėse | Tuščias |
| Siųsti varpelį | Įtraukti varpelio simbolį į įspėjimus | Išjungta |
| Būsenos transliacijos intervalas | Kaip dažnai siųsti jutiklio būseną, nepriklausomai nuo to, ar kas nors aptikta. **Nenustatyta** siunčia tik aptikus | Nenustatyta |
| Paleidimo tipas | Kaip kontakto būsena atitinka aptikimo įvykį: **Aukštas**, **Žemas**, **Kylantis frontas**, **Krintantis frontas**, **Abu frontai aukštas** arba **Abu frontai žemas** | Aukštas |
| Naudoti vidinį pakėlimo rezistorių | Įjungti vidinį kontakto pakėlimo rezistorių | Išjungta |

### Žmonių skaitiklio modulis

Žmonių skaitiklis, naudojantis Wi-Fi ir BLE zondavimo užklausas. Skaičiuoja netoliese esančius įrenginius pasyviai klausydamasis zondavimo užklausų, kurias telefonai ir nešiojamieji kompiuteriai skleidžia ieškodami tinklų. Prieinamas tik ESP32 įrenginiams. Skaičiai apytiksliai, nes vienas žmogus gali nešiotis kelis įrenginius, todėl modulis tinka pėsčiųjų srautui įvertinti takų pradžioje ar renginių vietose.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| BLE riba (dBm) | Ta pati riba BLE skelbimams | 0, kurį programinė įranga laiko kaip −80 dBm |
| PAX skaitiklis įjungtas | Įjungti žmonių skaičiavimą. Kad jis veiktų, mazge turi būti išjungti ir Wi-Fi, ir Bluetooth | Išjungta |
| Atnaujinimo intervalas | Kaip dažnai pranešti skaičius | — |
| WiFi riba (dBm) | Ignoruoti Wi-Fi zondus, silpnesnius nei tai, kad tolimi įrenginiai nebūtų skaičiuojami | 0, kurį programinė įranga laiko kaip −80 dBm |

### Būsenos pranešimo modulis

Būsenos pranešimas neturi modulio ekrano. Jis redaguojamas kartu su kitu mazgo tapatybės nustatymu, [Nustatymai — Įrenginys ir naudotojas](settings-radio-user#naudotojo-profilis).

### Mesh signalo modulis

Skelbia kvietimą į jūsų mesh tinklą ir priima kvietimus iš kitų. Įrašas atsiranda tik mazguose su programine įranga 2.8.0 ar naujesne. Visą aprašymą žr. [Vietinio mesh tinklo atradimas](discovery).

### TAK modulis

Team Awareness Kit integracija, skirta sąveikai su ATAK ir WinTAK. Įrašas pavadintas **TAK (ATAK)**. Prieš jam atsirandant modulių sąraše, turi būti įvykdytos dvi sąlygos: mazgas veikia su programine įranga 2.8.0 ar naujesne, o jo **Įrenginio vaidmuo** skiltyje **Nustatymai → Įrenginio konfigūracija → Įrenginys** nustatytas į **TAK** arba **TAK sekiklis**. Išsamų paruošimą ir naudojimą žr. [TAK integracija](tak).

## Administravimas

### Nuotolinis administravimas

Nuotolinis administravimas keičia kito mazgo nustatymus per mesh tinklą. Tikslinis mazgas turi įtraukti jūsų mazgo viešąjį raktą kaip vieną iš savo **Administratoriaus rakto** įrašų, nustatytų jo ekrane **Nustatymai → Saugumas**.

1. Palieskite tikslinį mazgą mazgų sąraše, kad atvertumėte jo informacijos ekraną.
2. Kortelėje **Administravimas** palieskite **Nuotolinis administravimas**. Programa pirmiausia užmezga sesiją su mazgu, rodydama *Kuriama nuotolinė sesija…*, tada atveria jo **Nustatymus**.
3. Pakeiskite konfigūraciją.
4. Palieskite **Įrašyti** arba **Įrašyti ir paleisti iš naujo**. Pakeitimai išsiunčiami per mesh tinklą.

### Įrenginio veiksmai

**Nustatymai → Administravimas** turi vienkartinius veiksmus, kiekvienas už patvirtinimo lango:

| Veiksmas | Ką daro |
|---|---|
| Nustatyti laiką | Išsiunčia jūsų telefono laikrodį į mazgą |
| Paleisti iš naujo | Paleidžia mazgą iš naujo |
| Paleisti iš naujo DFU režimu | Paleidžia nRF52 mazgą iš naujo į jo įkrovos įkėlėją, kur jis lieka neprisijungęs prie mesh tinklo, kol neįrašoma nauja programinė įranga arba jis nėra atstatomas. Įkrovos įkėlėjo 2.6.0 ir naujesnėje versijoje po 6 minučių be atnaujinimo veiklos paleidžiama įdiegta programinė įranga. Rodoma tik nRF52 mazgams |
| Išjungti | Išjungia mazgą |
| Gamyklinis atstatymas | Visus nustatymus grąžina į gamyklinę reikšmę |
| Mazgų duomenų bazės atstatymas | Išvalo mazgų duomenų bazę. Šiame lange yra jungiklis **Išsaugoti mėgstamus?** |

> ⚠️ **Įspėjimas:** gamyklinis atstatymas ištrina visus nustatymus, kanalus ir raktus, ir to negalima atšaukti. Prieš atstatydami naudokite **Eksportuoti konfigūraciją**, kad išsaugotumėte mazgo nustatymus, ir Saugumo ekrane **Atsarginiai raktai**, kad išsaugotumėte jo raktus — tada galėsite juos abu atkurti.

### Atsarginė kopija ir atkūrimas

**Nustatymai → Atsarginė kopija ir atkūrimas** prijungto mazgo visą konfigūraciją įrašo į failą su **Eksportuoti konfigūraciją**, o išsaugotą failą nuskaito su **Importuoti konfigūraciją**. Eismo valdymo nustatymai eksportuojami, bet importuojant neįgyvendinami. Eksportuokite prieš gamyklinį atstatymą arba norėdami perkelti vieno mazgo nustatymus į kitą. Skiltis rodoma tik jūsų pačių mazgui, o ne nuotoliniu administravimu.

Ta pati skiltis atsarginėmis kopijomis saugo ir programos pačios duomenis apie mazgą: jos žinutes ir mazgus, kaip jie saugomi programoje, o ne mazgo nustatymus.

- **Kurti programos duomenų atsarginę kopiją** išsaugo tuos duomenis faile, pavadintame pagal mazgą ir datą. Joje taip pat yra žygiai su nuotraukomis, įsiminti planuotojo rezultatai, įrenginių istorija, išsaugotos sklidimo sritys, importuoti žemėlapio sluoksniai ir asistento pokalbiai bei atmintis. Atkūrimas juos prideda ir neištrina kitų (planuotojo rezultatų sąrašas ir to paties įrenginio istorija imami iš atsarginės kopijos). Atsisiųsti žemėlapiai, reljefas, pastatai ir modeliai į kopiją nepatenka.
- **Atkurti programos duomenis** pakeičia tam mazgui programos žinutes ir mazgus atsarginės kopijos duomenimis, po patvirtinimo. Priimama tik nepažeista atsarginė kopija, sukurta programa su ta pačia duomenų bazės versija. Atkūrimas įsigalioja po to, kai iš naujo paleidžiate programą ir vėl prisijungiate prie to mazgo.

Abu veiksmai pirmiausia atjungia mazgą, po paklausimo, ir veikia su prijungto mazgo duomenimis. Jei mazgas neprijungtas, jie veikia su paskutiniu prijungtu mazgu. Jie lieka neaktyvūs su eilute *Pirmiausia prisijunkite prie įrenginio. Programos duomenų atsarginei kopijai kurti ar atkurti dar nėra.*, kol programa nėra išsaugojusi kokio nors mazgo duomenų.

### Išplėstiniai

**Nustatymai → Išplėstiniai** surenka įrankius, kurie skaito ar perrašo vietinę būseną, ir taip pat rodomi tik jūsų pačių mazgui: **Programinės įrangos atnaujinimas** OTA palaikančioje aparatinėje įrangoje, **Išvalyti mazgų duomenų bazę**, **TAK serveris**, **Vietinio mesh tinklo atradimas** ir **Derinimo skydelis**.

#### Išvalyti mazgų duomenų bazę

Pašalina mazgus iš jūsų mazgų duomenų bazės — tiek iš programos kopijos, tiek iš paties mazgo, todėl tai nėra tik rodymo valymas. Du filtrai veikia kartu, o ne atskirai; ekrane tai nurodyta kaip *Pasirinkimai papildo vienas kitą*.

- **Valyti mazgus, paskutinį kartą matytus senesnius nei N dienų** — taikoma visada. Slankiklis veikia nuo 7 iki 365 dienų ir prasideda nuo 30; įjungus **Valyti tik nežinomus mazgus**, jo apatinė riba nukrenta iki 0.
- **Valyti tik nežinomus mazgus** — susiaurina tą patį valymą iki mazgų, kurie niekada neatsiuntė savo naudotojo informacijos. Amžiaus riba vis tiek taikoma virš jo.

Ekranas rodo mazgus, paruoštus ištrynimui, kai keičiate filtrus. **Valyti dabar** atlieka valymą po dar vieno patvirtinimo, ir to negalima atšaukti. Mėgstamų mazgų, ignoruojamų mazgų ir mazgų, kurių viešasis raktas girdėtas per pastarąsias septynias dienas, niekada nepašalinama, kad ir kokie būtų filtrai — todėl eilėje esantis sąrašas gali būti trumpesnis, nei tikėtasi.

#### Derinimo skydelis

Atveria skirtukus **Paketai** ir **Programos žurnalai** diagnostinei išvesčiai peržiūrėti, filtruoti ir eksportuoti. Visą vadovą žr. [Derinimo žurnalai](debug-logs).

### Programos nustatymai

Skiltis **Programa** ekrane **Nustatymai** konfigūruoja programą, o ne mazgą, ir rodoma tik tada, kai pasirinktas jūsų pačių mazgas. Joje, eilės tvarka:

- **Leisti analitiką ir avarijų ataskaitas.** — sutikti ar nesutikti su diagnostika. Tik Google Play versijai.
- **Teikti telefono vietą mesh tinklui** — bendrinti šio telefono poziciją, kai mazgas neturi GPS nustatymo. Reikia tikslios vietos: kai leidžiama apytikslė vieta, jį įjungiant prašoma tikslios. Kol telefonas stovi, jo GPS ilsisi: po trijų nustatymų iš eilės tame pačiame rajone, tiksliu lygiu, kuriuo jūsų mazgas bendrina poziciją, programa nebeprašo vietos, kol telefonas nepajuda, o mazgas toliau transliuoja paskutinę poziciją. GPS lieka įjungtas, kai nė vienas kanalas nebendrina pozicijos, visu tikslumu, Pamesto ir surasto vaidmeniu arba telefone be judesio jutiklio.
- **Kompaktiškas kirilicos kodavimas** — kaip tvarkomi panašūs į kitus simboliai vardų tekste.
- **Kalba**, **Tema** ir **Vienetai**. Be šviesios, tamsios ir dinaminės, **Tema** turi dvi **juodos ir baltos** temas (šviesi: baltas fonas ir tamsus tekstas, tamsi: juodas fonas ir šviesus tekstas). Jose visa programos vidus nudažytas pilkų atspalvių, įskaitant signalą, diagramas, mazgų spalvas ir žemėlapį. Dialoguose ir meniu vis tiek gali būti keletas spalvų. **Vienetai** yra metriniai, imperiniai arba seka sistemą, ir yra įrašas, į kurį nukreipia [Vienetai ir vietovė](units-and-locale).
- **Rodyti pilnus žinučių laiko žymes**.
- **Įrenginio DB talpyklos riba**, nustatanti, kiek istorijos išsaugoma.
- **Eksportuoti diapazono testo paketus**, **Eksportuoti visus paketus** ir **Eksportuoti mazgų duomenų bazę**.
- **Mazgų išdėstymas** — kiek detalių rodo kiekviena mazgų sąrašo eilutė.
- **Wi-Fi paruošimas mPWRD-OS** — žr. [Ryšiai](connections).
- **Žinučių filtras** — slepia gaunamas žinutes, kuriose yra jūsų nurodytų žodžių. Be sukonfigūruotų žodžių nieko nedaro.
- **Sistemos DI** — rodoma tik ten, kur pasiekiamos programos funkcijos; žr. [Programos funkcijos](app-functions).

Virš **Programa** yra skiltis **Leidimai**, kad naudotojas, praleidęs leidimą pradinės konfigūracijos metu, galėtų į jį grįžti. Po ja yra **Informacija** su **Rodyti įvadą**, **Programos pranešimai**, **Sistemos nustatymai**, **Apie**, programos versija ir **Chirpy Hop** — bėgimo žaidimas. Ekraną baigia **Pagalba ir dokumentacija**.

### Apie

**Nustatymai → Apie** rodo pačios programos tapatybę, o ne mazgo, trijose skiltyse:

- **Kas yra MT_SW?** — trumpas projekto aprašymas.
- **Programos** — atsidaro su **Reikia aparatinės įrangos?**, besisukančia populiarių įrenginių karuselė, kuri nuveda į vietas, kur juos įsigyti. Taip pat išvardytas GitHub saugykla, veikianti programos versija ir **Padėkos** (žr. kitą skyrių).
- **Projekto informacija** — nuorodos į svetainę, į šią dokumentaciją ir į GNU GPL v3 licenciją, pagal kurią programa platinama.

Poraštėje nurodoma autorių teisių informacija ir tai, kad programa yra laisva programinė įranga be garantijos, kurią galite platinti pagal tą pačią licenciją.

### Padėkos

Pasiekiama iš **Apie**; čia išvardytos visos atvirojo kodo bibliotekos, kurias programa naudoja, su jų licencija, sugeneruotos kuriant pagal AboutLibraries.

### Nuotolinio administravimo trikčių šalinimas

- **„Nepavyko pasiekti mazgo — bandykite dar kartą arba prisiartinkite.“** Tikslinis mazgas gali būti už ryšio ribų arba neprisijungęs, arba jis neįtraukia jūsų mazgo viešojo rakto kaip administratoriaus rakto. Patikrinkite **Administratoriaus rakto** įrašus tiksliniame mazge.
- **„Prijunkite įrenginį, kad administruotumėte nuotolinius mazgus.“** Jūsų pačių mazgas neprijungtas. Prijunkite jį iš naujo ekrane [Ryšiai](connections).
- **Pakeitimai nepritaikomi** — kai kuriems nustatymams reikia paleisti iš naujo. Išsaugoję pabandykite veiksmą **Paleisti iš naujo**.

## Susijusios temos

- [Nustatymai — Įrenginys ir naudotojas](settings-radio-user) — pagrindiniai mazgo ir naudotojo profilio nustatymai
- [Modulių konfigūracijos nuoroda](https://meshtastic.org/docs/configuration/module) — išsami modulių dokumentacija svetainėje meshtastic.org
- [DUK](https://meshtastic.org/docs/faq/) — dažniausi klausimai svetainėje meshtastic.org
