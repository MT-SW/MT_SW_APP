---
title: Nustatymai — Įrenginys ir naudotojas
parent: Naudotojo vadovas
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Nustatymai — Įrenginys ir naudotojas

Sukonfigūruokite savo mazgo naudotojo tapatybę, regioną ir LoRa parametrus, pozicijos ir maitinimo elgseną, tinklo ir Bluetooth ryšį bei saugumo nustatymus.

## Kaip veikia šie ekranai

Viskas čia yra ekrane **Nustatymai**. **Naudotojas**, **LoRa**, **Kanalai** ir **Saugumas** tiesiogiai išvardyti ten, skyriuje **Konfigūracija**. **Įrenginys**, **Pozicija**, **Maitinimas**, **Tinklas**, **Ekranas** ir **Bluetooth** yra vienu lygiu žemiau, skiltyje **Nustatymai → Įrenginio konfigūracija**. **Tinklas** rodomas tik mazguose su Wi-Fi ar Ethernet, o **Bluetooth** — tik mazguose su Bluetooth.

Lauke **Ieškoti nustatymų**, viršuje ekrane **Nustatymai**, galite rasti nustatymą pagal pavadinimą, aprašymą ar susijusį terminą, pavyzdžiui, *ttl* **Šuolių riba**. Pasirinkus rezultatą, atsiveria ekranas, kuriame yra nustatymas, jis perslenkamas iki jo ir trumpam paryškinamas. Kol administruojate nuotolinį mazgą, rezultatuose nerodomi šio telefono programos nustatymai.

Kai mazgas neprijungtas, ekranai vis tiek atsidaro ir rodo paskutinius nustatymus, nuskaitytus iš jūsų mazgo, po eilute *Prisijunkite prie įrenginio, kad pakeistumėte šiuos nustatymus.* Valdikliai lieka neaktyvūs, kol prisijungia mazgas.

Nustatymai naudoja įprastus parametrų valdiklius — išskleidžiamuosius sąrašus, jungiklius ir slankiklius:

| Valdiklis | Ekrano nuotrauka |
|---------|------------|
| Išskleidžiamasis sąrašas | ![Išskleidžiamasis nustatymas, išskleistas parodyti parinkčių sąrašą](../../assets/screenshots/settings_dropdown.png) |
| Jungiklis | ![Jungiklio nustatymas įjungtoje padėtyje](../../assets/screenshots/settings_switch.png) |
| Slankiklis | ![Slankiklio nustatymas su rodoma dabartine skaitine verte](../../assets/screenshots/settings_slider.png) |

## Naudotojo nustatymai

### Naudotojo profilis

Skiltyje **Nustatymai → Naudotojas**. Ekrane taip pat rodomi tik skaitomi **Mazgo ID** ir **Aparatinės įrangos modelis**.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Licencijuotas radijo mėgėjas (Ham) | Įjunkite, jei turite radijo mėgėjo licenciją. Įjungimas pirmiausia reikalauja patvirtinimo lange, nes licencijuotas režimas pašalina kanalo šifravimo raktus ir visą srautą siunčia kaip paprastą tekstą. Programinėje įrangoje, kuri pasirašo paketus, santraukoje pridedama, kad pasirašytas NodeInfo sieja jūsų šaukinį su mazgo raktu, bet neįrodo, kad turite licenciją, ir kad parašas aptinka pakeitimus, bet nepadaro srauto privataus ir nesustabdo pakartojimų. Savo mazge tada **Ilgas pavadinimas** pervadinamas į **Šaukinys** (iki 7 simbolių), o atsiranda atskiras, neprivalomas **Ilgas pavadinimas**, pridedamas prie šaukinio. Nuotoliniame administravime laukas lieka **Ilgas pavadinimas** | Išjungta |
| Ilgas pavadinimas | Vardas, kurį transliuoja jūsų mazgas. Iki 24 baitų programinėje įrangoje 2.8 ar naujesnėje, o senesnėje — 39. Kitam mazgui pervadinti tik šiame įrenginyje žr. [Rodomi vardai](nodes#rodomi-vardai) | Nustatė programinė įranga |
| Trumpas pavadinimas | Iki keturių simbolių | Nustatė programinė įranga |
| Būsenos pranešimas | Trumpas, viešas laisvo teksto būsenos pranešimas, kurį kiti mazgai rodo šalia jūsų mazgo, iki 80 baitų; išvalomas lauke esančiu **✕**. Mazgas transliuoja jį tinkle, kai jį pakeičiate, ir vėl kas 12 valandų. Reikia programinės įrangos 2.7.20 ar naujesnės, kitaip jo nėra | Tuščias |
| Nepasiekiamas žinutėms | Pažymi mazgą kaip nestebimą ar infrastruktūros mazgą, kuriam neturėtų būti siunčiamos žinutės. Ši programa jį rodo piktograma mazgų sąraše. Pakeisti reikia programinės įrangos 2.6.9 ar naujesnės | Išjungta |

### Pakeitimų taikymas

Poraštė atsiranda, kai tik ką nors pakeičiate. **Atmesti** išmeta pakeitimą, o kitas mygtukas įrašo jį mazge: jis rodo **Įrašyti ir paleisti iš naujo** ekranuose, kuriuos programinė įranga taiko perkraudama įrenginį — Pozicija, Tinklas, Bluetooth, Saugumas ir dauguma modulių ekranų — o visur kitur rodo **Įrašyti**.

Būsenos pranešimas įrašomas tuo pačiu **Įrašyti** mygtuku, bet jis niekada neperkrauna mazgo — ir, kaip visas šis ekranas, jį galima redaguoti nuotoliniame administruojamame mazge. Savo mazgui, kol jis prijungtas, yra trumpinys: [mazgų sąraše](nodes.md) palieskite ir laikykite savo mazgą ir pasirinkite **Atnaujinti būseną**. Senesnėje programinėje įrangoje ir atjungtam mazgui trumpinio nėra — įvesties laukas vis tiek yra kelias.

## Įrenginio konfigūracija

Skiltyje **Nustatymai → Įrenginio konfigūracija → Įrenginys**. Šie nustatymai nustato mazgo vaidmenį tinkle ir vietinę aparatinės įrangos elgseną.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Mygtuko GPIO / Garsiakalbio GPIO | Išplėstinė: prie kokių kontaktų prijungti naudotojo mygtukas ir PWM garsiakalbis | 0 (plokštės numatytasis) |
| Įrenginio vaidmuo | Mazgo elgsena: **Klientas**, **Klientas (tylus)**, **Klientas (paslėptas)**, **Klientas (bazinis)**, **Maršrutuotojas**, **Maršrutuotojas (vėlyvas)**, **Sekiklis**, **Jutiklis**, **TAK**, **TAK sekiklis** arba **Pamestas ir surastas**. Pasirinkto vaidmens aprašymas rodomas po lauku. Pasirinkus **Maršrutuotojas** arba **Maršrutuotojas (vėlyvas)**, atsidaro langas, kuriame patvirtinate, kad perskaitėte įrenginio vaidmens rekomendacijas, prieš tai, kai galima spausti **Sutinku** | Klientas |
| Išjungti LED širdies plakimą | Valdo mirksintį būsenos LED. Nepaisant pavadinimo, jungiklis įjungtas, kai LED mirksi | Įjungta (LED mirksi) |
| Dvigubas bakstelėjimas kaip mygtukas | Traktuoti dvigubą bakstelėjimą palaikomame akselerometre kaip mygtuko paspaudimą | Išjungta |
| Mazgo informacijos transliavimo intervalas | Kaip dažnai mazgas iš naujo praneša apie save. Fiksuotų intervalų išskleidžiamasis sąrašas: **Nenustatyta**, tada nuo 3 iki 72 valandų | 3 valandos |
| Perskelbimo režimas | Kuriuos paketus mazgas perduoda toliau: **Visi**, **Visi be dekodavimo**, **Tik vietiniai**, **Tik žinomi**, **Joks** arba **Tik pagrindiniai portnum**. Pasirinkto režimo aprašymas rodomas po lauku. **Joks** neleidžiamas su Maršrutuotojo vaidmenimis | Visi |
| Laiko juosta | POSIX laiko juostos eilutė datoms mazgo ekrane ir jo žurnale. **Naudoti šio įrenginio laiko juostą** įrašo ją iš telefono ar kompiuterio, kuriame veikia programa; **✕** ją išvalo | Tuščias |
| Trigubas bakstelėjimas — ad hoc ping | Siųsti poziciją pagrindiniame kanale, kai trigubai paspaudžiamas naudotojo mygtukas | Įjungta |

## LoRa konfigūracija

Skiltyje **Nustatymai → LoRa**. Šie nustatymai lemia, kur ir kaip mazgas perduoda. Regionas, profilis ir rankiniai modemo nustatymai yra kortelėje **Parinktys**. Likę — kortelėje **Išplėstiniai**.

> ⚠️ **Svarbu:** veikimas be teisingo regiono gali pažeisti vietines radijo ryšio taisykles. Išsamiau žr. [regiono konfigūravimo vadovą](https://meshtastic.org/docs/getting-started/initial-config) svetainėje meshtastic.org.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Juosta (kHz) | Tik rankinis režimas: kanalo juosta kHz, įvedama tiesiogiai. 2,4 GHz regione programa vietoj to siūlo jūsų mazgo palaikomų juostų sąrašą, kurio viršuje yra **Numatytoji (812,5 kHz)**. Išsaugota vertė, kuri į šį sąrašą nepatenka, rodoma kaip *Nepalaikoma* ir blokuoja įrašymą, kol nepasirinksite palaikomos | Pagal profilį |
| Kodavimo sparta | Tik rankinis režimas: 5–8, 4/n vardiklis. Didesnis perteklius kainuoja eteryje praleidžiamo laiko | Pagal profilį |
| Kodavimo spartos perrašymas | Tik profilio režimas, programinė įranga 2.7.18 ar naujesnė: padidina profilio kodavimo spartą, kad būtų daugiau klaidų taisymo, išlaikant jo juostą ir sklaidos koeficientą. Siūlomos tik spartos, didesnės už profilio, o profilis, jau 4/8, jų neturi. Mazgai su tuo pačiu profiliu vis dar girdi vienas kitą, bet kiekvienas paketas eteryje trunka ilgiau ir sunaudoja daugiau darbo ciklo. Perjungus į profilį, kuris jau atitinka perrašymą, jis grąžinamas į profilio numatytąjį | Profilio numatytasis |
| Dažnio perrašymas | Visiškai perrašo apskaičiuotą veikimo dažnį MHz. Jis neatstato apskaičiuotos vertės. Kol ji 0, lauke rodomas apskaičiuotas dažnis, o šalia jo **Auto** | 0 (naudoti apskaičiuotą) |
| Dažnio lizdas | Kuris lizdas regiono juostoje naudojamas. Esant 0, regionas parenka lizdą, paprastai pagal pagrindinio kanalo pavadinimą, o lauke rodomas tas lizdas su **Auto** šalia | 0 (automatinis) |
| Šuolių riba | Kiek kartų žinutė gali būti pakartota, kol nustoja būti persiunčiama, nuo 0 iki 7 | 3 |
| Ignoruoti MQTT | Atmesti paketus, atkeliavusius per MQTT, o ne per eterį. Programinė įranga tai įjungia automatiškai, kai nustatote regioną su darbo ciklo riba — ES juostas, Tailandą ir Ukrainos 433 | Išjungta, kol nenustatytas regionas su darbo ciklo riba |
| Leisti MQTT | Leisti šliuzams persiųsti jūsų paketus į MQTT | Išjungta |
| Perrašyti darbo ciklą | Ignoruoja regiono darbo ciklo ribą. Daugumoje regionų neteisėta; įjunkite tik ten, kur leidžia jūsų licencija | Išjungta |
| Išjungti PA ventiliatorių | Išjungti galios stiprintuvo ventiliatorių. Rodoma tik aparatinėje įrangoje, kurią jis turi | Išjungta |
| Profiliai | Greičio ir nuotolio kompromisas, išvardytas pilnais pavadinimais, pavyzdžiui, **Ilgas nuotolis – greitas**. Žr. [Modemo profiliai](#modemo-profiliai) | Long Fast. Kai mazgas su programine įranga 2.8 ar naujesne pirmą kartą nustatomas JAV regionui, programa parenka Long Turbo |
| Regionas | Reguliavimo regionas dažnių juostoms. Prieš siųsdami turite jį nustatyti. Programinėje įrangoje 2.8 ar naujesnėje pirmasis nustatytas regionas taip pat sukuria mazgo tapatybės raktą ir jam suteikia naują mazgo numerį | Nenustatyta (būtina sukonfigūruoti) |
| RX padidintas stiprinimas | Papildomas priėmimo stiprinimas SX126x radijuose; kainuoja šiek tiek srovės | Įjungta |
| Sklaidos koeficientas | Tik rankinis režimas: 5–12. Didesnis plinta toliau, bet lėčiau. SX127x (RF95) radijuose programinė įranga nepriima 5 ar 6 ir vietoj jų naudoja 11 | Pagal profilį |
| Perdavimas įjungtas | Išjungus, mazgas tik priima | Įjungta |
| Perdavimo galia | dBm. 0 naudoja didžiausią regione leistiną galią, kas tinka daugumai mazgų | 0 (regiono maksimumas) |
| Skaidrusis režimas | Paverčia mazgą neapdorotu LoRa modemu kitai programai, pavyzdžiui, meshtasticd. Prieš įjungiant programa prašo patvirtinimo, nes žinutės, pozicijos, mazgų atnaujinimai ir nuotolinis administravimas programoje, kol jis įjungtas, nebeveikia. Galite jį keisti tik mazge, prie kurio esate prijungti; nuotolinis mazgas, kuriame jis įjungtas, rodomas tik skaitymui, nes nuotolinis administravimas nepasiekia mazgo skaidriame režime. Programinė įranga, kuri to nepalaiko, nustatymą ignoruoja, o įrašymas apie tai praneša. Žr. [Skaidrusis režimas](connections#skaidrusis-režimas) | Išjungta |
| Naudoti profilį | Išjunkite, kad **Sklaidos koeficientą**, **Kodavimo spartą** ir **Juostą** nustatytumėte rankiniu būdu, o ne imtumėte iš modemo profilio | Įjungta |

Profilių sąrašas taip pat filtruojamas pagal tai, ką jūsų regionas teisėtai leidžia, todėl profilis, leidžiamas viename regione, kitame nepasirodo. Pakeitus regioną, dabartinis profilis gali tapti neteisėtu — programa jį pataiso, perjungdama į paties regiono numatytąjį, o ne palikdama nenaudojamą nustatymą. Regionų sąrašas taip pat filtruojamas pagal tai, ką palaiko jūsų programinė įranga, todėl 2.8 pridėti regionai rodomi tik nuo 2.8 versijos, kartu su bet kuriuo regionu, kuris jau nustatytas mazge.

Kai kurie regionai yra radijo mėgėjų skiriamos juostos, kurių profilius gali naudoti tik licencijuoti operatoriai. Programinėje įrangoje 2.8 ar naujesnėje programa žino, kurie tai regionai, ir kol jūsų konfigūruojamam mazgui neįjungtas **Licencijuotas radijo mėgėjas (Ham)**, visas sąrašas **Profiliai** pilkas; tai rodo tekstas po lauku, kol jis pilkas.

### Modemo profiliai

Profiliai Lite, Narrow, Medium Turbo ir Tiny reikalauja programinės įrangos 2.8 ar naujesnės — senesniuose mazguose programa jų nerodo.

Ši lentelė naudoja trumpus pavadinimus. Išskleidžiamajame sąraše **Profiliai** kiekvienas išrašomas pilnai, pavyzdžiui, **Ilgas nuotolis – greitas**, **Trumpas nuotolis – Turbo** ir **Lite – lėtas**.

Reikšmės **SNR riba** sąmoningai neigiamos. LoRa gali dekoduoti signalus *žemiau* triukšmo lygio, todėl kuo neigiamesnė riba, tuo profilis toleruoja silpnesnį, triukšmingesnį signalą (daugiau nuotolio). Pilną paaiškinimą žr. [Kaip veikia signalo matuoklis](signal-meter).

| Profilis | Nuotolis | Greitis | SNR riba | Geriausiai tinka |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Tankus miestas su matomumu; duomenų apimtys didelės |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Miesto kvartalai; pastatai per kelis kvartalus |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Priemiesčio trumpas nuotolis; vidutinis pastatų tankis |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Priemiesčių vietovės; vidutinis pastatų tankis |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Priemiestis / kaimas; vidutinis nuotolis, lėtesnis greitis |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Panašus nuotolis kaip Long Fast, bet 500 kHz juosta; didesnis pralaidumas |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Bendras naudojimas (numatytasis)** — subalansuotas nuotolis ir greitis |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Kaimas su tam tikru reljefu; retas naudojimas |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | ES 866 MHz SRD juosta (125 kHz BW); panašus į Medium Fast |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | ES 866 MHz SRD juosta (125 kHz BW); panašus į Long Fast |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | ES 868 MHz juosta (62,5 kHz BW); vengia trikdžių iš kitų įrenginių |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | ES 868 MHz juosta (62,5 kHz BW); panašus į Long Fast |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Kaip Medium Fast, bet su 500 kHz juosta; ne visuose regionuose teisėtas. Reikia programinės įrangos 2.8 ar naujesnės |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Mėgėjų juostos, ribojančios užimamą juostos plotį; šie profiliai naudoja 15,6 kHz. Reikia programinės įrangos 2.8 ar naujesnės, SX126x ar SX127x radijo ir TCXO ±5 ppm ar geresnio |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Tos pačios juostos apribojimai kaip Tiny Fast, didesnis nuotolis. Tie patys programinės įrangos, mazgo ir TCXO reikalavimai |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Nebenaudojamas. Dar pasirenkamas, bet gali būti pašalintas būsimoje programinės įrangos versijoje |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Nebenaudojamas. Programinė įranga 2.6.5 ir naujesnė jo nebepalaiko |

#### Modemo profilio pasirinkimas

Modemo profilis valdo pagrindinį kompromisą tarp **nuotolio** ir **duomenų spartos**:

- **Lėtesni profiliai** naudoja daugiau sklaidos, todėl signalus galima dekoduoti esant silpnesniam signalo lygiui (mažesnė SNR riba). Tai reiškia didesnį nuotolį, bet mažiau baitų per sekundę.
- **Greitesni profiliai** sutalpina daugiau duomenų vienam perdavimui, bet dekodavimui reikia stipresnio signalo.

**Praktinės rekomendacijos:**

- **Miesto tinklas (daug mazgų, trumpi atstumai):** naudokite **Long Fast** (numatytasis) arba **Short Fast**. Didesnis greitis reiškia mažiau eterio perkrovos, kai kanalą naudoja daug mazgų.
- **Kaimo / retas tinklas (keli mazgai, dideli atstumai):** naudokite **Long Moderate**. Kai mazgai toli vienas nuo kito, nuotolis svarbesnis už greitį.
- **ES 866/868 MHz reguliavimo atitiktis:** naudokite **Lite Fast**, **Lite Slow**, **Narrow Fast** arba **Narrow Slow** — jie optimizuoti ES SRD / 868 MHz juostoms su siauresniu juostos pločiu.
- **Stacionarios infrastruktūros ryšiai:** naudokite **Short Turbo** arba **Long Turbo** taškas-taškas ryšiams su geromis antenomis ir matomumu.
- **Mišrios aplinkos:** laikykitės **Long Fast** — tai bendruomenės numatytasis, užtikrinantis suderinamumą su kitais jūsų vietovėje.

Visi mazgai tame pačiame kanale turi naudoti tą patį modemo profilį. Mazgai su nesutampančiais profiliais negali bendrauti, net jei turi tą patį dažnį ir šifravimo raktą.

Nuotolio įverčiai lentelėje [Modemo profiliai](#modemo-profiliai) daro prielaidą, kad reljefas lygus, o antenos kuklios. Aukščio pranašumas (kalva, stogas) gerokai padidina veiksmingą nuotolį. Gerai išdėstytas Maršrutuotojas su Long Fast dažnai gali pranokti žemės lygio mazgą su Long Slow.

## Ekrano konfigūracija

Skiltyje **Nustatymai → Įrenginio konfigūracija → Ekranas**. Šie nustatymai valdo **mazgo paties ekraną**, o ne programos.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| 12 valandų laikrodis | Rodyti mazgo laikrodį 12 valandų, o ne 24 valandų formatu | Išjungta |
| Visada rodyti šiaurę | Rodoma tik mazgui su programine įranga, senesne nei 2.7.1, arba kol nustatymas dar įjungtas. Programinė įranga 2.7.1 ir naujesnė jį ignoruoja: kompaso stilius pasirenkamas mazge, jo meniu **Kompasas** | Išjungta |
| Paryškinta antraštė | Ekrano antraštės tekstą piešti paryškintai | Išjungta |
| Karuselės intervalas | Kaip dažnai mazgas savaime pereina į kitą ekraną: **Nenustatyta** (niekada) arba nuo 15 sekundžių iki 15 minučių | Nenustatyta |
| Kompaso orientacija | Kompaso rožės pasukimo poslinkis: **0°**, **90°**, **180°** arba **270°**, kiekvienas su **Apverstas** variantu | 0° |
| Ekrano režimas | Ekrano išdėstymas: **Numatytasis 128x64 ekrano išdėstymas**, **Optimizuota 2 spalvų ekranams**, **Apversta viršutinė juosta 2 spalvų ekranams** arba **TFT pilnaspalviai ekranai** | Numatytasis, arba spalvotas mazguose su spalvotu ekranu |
| Ekrano vienetai | **Metrinė** arba **Imperinė** mazgo ekrane | Metrinė |
| Apversti ekraną | Apversti ekraną apverstam montavimui | Išjungta |
| Ilgi mazgų pavadinimai | Rodyti pilnus mazgų pavadinimus mazgo ekrane vietoj trumpų. Rodoma programinei įrangai 2.7.13 ir naujesnei | Išjungta |
| Žinučių burbulai | Piešti žinutes mazgo ekrane kaip burbulus. Rodoma programinei įrangai 2.7.19 ir naujesnei | Įjungta spalvotam ekranui, kurio plotis 200 pikselių ar daugiau, kitu atveju išjungta |
| OLED tipas | Perrašo automatinį OLED aptikimą: **Aptikti automatiškai**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** arba **SH1107 pasuktas** | Aptikti automatiškai |
| Ekranas įjungtas | Kiek laiko ekranas lieka įjungtas po mygtuko paspaudimo ar gautos žinutės: nuo 15 sekundžių iki 1 valandos arba **Visada įjungtas** | 10 minučių |
| Pažadinti ekraną bakstelėjus ar judant | Įjungti ekraną, kai mazgas paliečiamas ar pajudinamas. Reikia akselerometro | Išjungta |

## Pozicijos konfigūracija

Skiltyje **Nustatymai → Įrenginio konfigūracija → Pozicija**. Šie nustatymai lemia, iš kur mazgo pozicija ateina ir kaip dažnai ji bendrinama.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Transliavimo intervalas | Ilgiausias laikas, kiek mazgas gali neskelbti savo pozicijos: **Nenustatyta** arba nuo 1 minutės iki 72 valandų | 1 valanda |
| Fiksuota pozicija | Transliuoti rankiniu būdu įvestą **platumą**, **ilgumą** ir **aukštį** vietoj gyvo GPS nustatymo. **Nustatyti iš šio įrenginio vietos** užpildo juos iš telefono ar naršyklės, kurioje veikia programa. „Android“ sistemoje, kai programa neturi prieigos prie tikslios vietos, ji pirmiausia jos paprašo, o jūs pasirenkate tikslią arba apytikslę. Mygtukas, nustatantis fiksuotą padėtį pagal jūsų vietą, dabar veikia ir kompiuteryje. | Išjungta |
| GPS įjungimo GPIO / GPS priėmimo GPIO / GPS perdavimo GPIO | Išplėstinė: prie kokių kontaktų prijungtas papildomas GPS modulis. Paslepiama plokštėse, kurių gamintojas prijungė GPS, nebent kontaktas jau turi reikšmę | 0 |
| GPS režimas | **Įjungtas**, **Išjungtas** arba **Nėra**. Paslepiamas, kol įjungta **Fiksuota pozicija** | Priklauso nuo aparatinės įrangos |
| Mažiausias atstumas | Metrais. Kai įjungta **Išmanioji pozicija**, nurodo, kiek reikia nukeliauti, kad transliacija būtų laikoma verta siuntimo | 100 m |
| Mažiausias intervalas | Kai įjungta **Išmanioji pozicija**, trumpiausias laikas tarp transliacijų, kai atstumas jau pasiektas | 5 minutės |
| Pozicijos žymos | Žymimųjų langelių grupė, pasirenkanti, kokie laukai keliauja kartu su pozicija, pavyzdžiui, aukštis, jo atskaitos taškas ir tikslumas, matomi palydovai ir laiko žyma | **Aukštis**, **Aukštis yra jūros lygis**, **Transporto priemonės greitis**, **Transporto priemonės kryptis**, **DOP**, **Palydovų skaičius** |
| Išmanioji pozicija | Transliuoti pagal judėjimą, o ne vien pagal laikrodį | Įjungta |
| Atnaujinimo intervalas | Kaip dažnai mazgas prašo GPS nustatymo. Paslepiamas, kol įjungta **Fiksuota pozicija** | 2 minutės |

## Maitinimo konfigūracija

Skiltyje **Nustatymai → Įrenginio konfigūracija → Maitinimas**. Šie nustatymai keičia baterijos veikimo laiką į pasiekiamumą.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| ADC daugiklio perrašymas | Įjungti rankinę baterijos įtampos rodmenų korekciją | Išjungta |
| ADC perrašymas | Pati korekcijos reikšmė, rodoma tik kol perrašymas įjungtas | — |
| Baterijos INA_2XX I2C adresas | Išorinio INA serijos maitinimo jutiklio adresas, jei įmontuotas | 0 |
| Mažiausias budėjimo laikas | Trumpiausias laikas, kiek mazgas lieka budintis, kai jį pažadinus | 10 sekundžių |
| Energijos taupymas | Miegoti kiek įmanoma. Sekiklio ir Jutiklio vaidmenims tai apima ir LoRa radiją. Netinka mazgui, kurį naudojate su programa, arba mazgui be naudotojo mygtuko | Išjungta |
| Išjungimas dingus maitinimui | Kiek laiko po išorinio maitinimo atjungimo mazgas išsijungia. **Nenustatyta** išjungia tai, o reikšmės žemesnės nei 30 sekundžių pakeliamos iki 30 | Nenustatyta |
| Itin gilaus miego trukmė | Kiek laiko trunka giliausia miego būsena | — |
| Laukti Bluetooth trukmę | Kiek laiko laukti, kol telefonas prisijungs, prieš einant miegoti | 1 minutė |

## Tinklo konfigūracija

Skiltyje **Nustatymai → Įrenginio konfigūracija → Tinklas**, mazguose su Wi-Fi ar Ethernet. Kai mazgas yra tinkle, viršuje esanti kortelė **Dabartiniai ryšiai:** rodo jo **Wi-Fi IP:** arba **Ethernet IP:**.

> ⚠️ **Įspėjimas:** įjungus **WiFi įjungtas** arba **Ethernet įjungtas**, nutrūksta Bluetooth ryšys tarp jūsų telefono ir mazgo. Vėliau vėl prisijunkite per tinklą ekrane [Ryšiai](connections) arba išjunkite Wi-Fi iš paties mazgo ekrano ar per USB. Įrašius šį ekraną, mazgas visada perkraunamas.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Adresų režimas | **DHCP** arba **Statinis** su keturiais toliau einančiais adreso laukais | DHCP |
| Ethernet įjungtas | Naudoti laidinį ryšį. Rodoma tik aparatinėje įrangoje, kurią turi Ethernet | Išjungta |
| IP / Šliuzas / Pokrytis / DNS | Statinis adresas, rodomas tik tada, kai **Adresų režimas** yra **Statinis** | — |
| NTP serveris | Laiko sinchronizacijos serveris | `meshtastic.pool.ntp.org` |
| Slaptažodis | Tinklo slaptažodis. Rodomas tik įjungus **WiFi įjungtas** | — |
| Rsyslog serveris | Nuotolinio žurnalo serveris | — |
| SSID | Tinklo pavadinimas, prie kurio jungtis. Rodomas tik įjungus **WiFi įjungtas**. **Pasirinkite Wi-Fi tinklą iš sąrašo** parodo 2,4 GHz tinklus aplink telefoną ar kompiuterį (dabartinis tinklas viršuje, spynele pažymėti tinklai su slaptažodžiu). Pasirinkus tinklą su slaptažodžiu, atskiras langas jo paprašo, o paspaudus **Prisijungti**, įrenginys iš karto gauna tinklą ir slaptažodį ir prisijungia (kaip **Siųsti**); tinklas be slaptažodžio prisijungia iš karto. Programa niekada neskaito telefone išsaugotų slaptažodžių. **Nuskaityti Wi-Fi QR kodą** užpildo jį ir **Slaptažodį** iš standartinio Wi-Fi QR kodo; Android telefone, laikant telefoną prie Wi-Fi NFC žymos, kol atidarytas šis ekranas, užpildoma taip pat, o jei NFC išjungtas, programa siūlo atverti sistemos nustatymus | — |
| UDP transliavimas | Bendrinti tinklo srautą su kitais mazgais vietiniame tinkle | Išjungta |
| WiFi įjungtas | Prijungti mazgą prie Wi-Fi | Išjungta |

![Tinklo konfigūracija su įvestu statiniu IPv4 adresu](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth konfigūracija

Skiltyje **Nustatymai → Įrenginio konfigūracija → Bluetooth**, mazguose su Bluetooth.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Bluetooth įjungtas | Įjungti arba išjungti mazgo Bluetooth | Įjungta, išskyrus kai kuriuose mazguose su spalvotu ekranu |
| Fiksuotas PIN | PIN kodas susiejimui, naudojamas su **Fiksuotas PIN**. Turi būti šešių skaitmenų nuo 100000 iki 999999, todėl pirmasis nulis neleidžiamas. Laukas paraudonuoja ir **Įrašyti** lieka neaktyvus, kai PIN redaguojate į neteisingą, arba kai **Susiejimo režimas** yra **Fiksuotas PIN** ir PIN neteisingas | 123456 |
| Susiejimo režimas | **Atsitiktinis PIN**, **Fiksuotas PIN** arba **Be PIN (tiesiog veikia)** | **Atsitiktinis PIN** mazguose su ekranu, **Fiksuotas PIN** mazguose be ekrano |

## Saugumo konfigūracija

Skiltyje **Nustatymai → Saugumas**. Ekranas suskirstytas į kortelės: **Paketų autentiškumas**, **Tiesioginių žinučių raktas** (jūsų mazgo raktų pora), **Administratoriaus raktai**, **Žurnalai** ir **Administravimas**.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Administratoriaus raktas | Viešieji raktai, leidžiami nuotoliniu būdu administruoti šį mazgą, iki trijų | Nėra |
| Atsarginiai raktai | Išsaugoti šifruotą mazgo raktų atsarginę kopiją šiame telefone. Tik jūsų mazgui, ir ne darbalaukio programoje | — |
| Derinimo žurnalai | Rodyti tiesioginius derinimo žurnalus per nuoseklųjį ryšį, o per Bluetooth žiūrėti ir eksportuoti mazgų žurnalus su paslėptomis pozicijomis | Išjungta |
| Ištrinti raktų atsarginę kopiją | Pašalinti išsaugotą raktų atsarginę kopiją iš šio telefono | — |
| Valdomas įrenginys | Užrakina visą konfigūracijos sąrašą, ne tik kanalus — kiekvienas mazgo nustatymas tampa tik skaitomas, o keisti gali tik administratorius. Pasirenkama tik tada, kai **Administratoriaus raktas** turi 32 baitų raktą, o įrašius be likusio 32 baitų administratoriaus rakto, jis išjungiamas. Programa tikrina tik ilgį, todėl prieš įjungdami patikrinkite, ar administratoriaus įrenginys turi atitinkamą privatų raktą. Jei visi administratoriaus raktai prarasti, vienintelis atkūrimo būdas — ištrinti mazgą per [Web Flasher](https://flasher.meshtastic.org) | Išjungta |
| Privatus raktas | Jūsų mazgo privatus raktas (saugokite). Rodomas paslėptas, kai žiūrite kitą mazgą per nuotolinį administravimą — programinė įranga jo neišsiunčia | Sugeneravo mazgas |
| Apsaugos lygis | Kaip traktuojami nepasirašyti paketai: **Griežtas — reikalauti autentifikavimo**, **Subalansuotas — pirmenybė autentifikuotiems** arba **Suderinamas — priimti nepasirašytus**. Reikia programinės įrangos, palaikančios paketų pasirašymą; **Griežtas** prašo patvirtinimo | Suderinamas |
| Viešasis raktas | Jūsų mazgo viešasis raktas (tik skaitomas) | Išvedamas iš privataus rakto |
| Sukurti privatų raktą iš naujo | Sukuria naują raktų porą šiam mazgui, po patvirtinimo. Kiekvienas bendraudamas, žinojęs jūsų senąjį raktą, turi sužinoti naują | — |
| Atkurti raktus | Įrašyti atsargines raktų kopijas atgal į mazgą (galima, kai atsarginė kopija yra) | — |
| Nuoseklioji konsolė | Nuoseklioji konsolė per Stream API | Įjungta |

### Užrakinimo režimas

Užrakinimas užšifruoja įrenginio saugyklą ir kiekvienam ryšiui reikalauja slaptafrazės. Jam reikia palaikančios programinės įrangos; kitaip eilutė nerodoma.

> ⚠️ **Įspėjimas:** slaptafrazės neįmanoma atkurti. Ją pamiršus, įrenginio grąžinimui reikia jį ištrinti,
> o tai sunaikina jo raktus, kanalus ir nustatymus.

Įjungiant reikia nustatyti ir patvirtinti slaptafrazę bei patvirtinti, kad **užraktas užrakina derinimo (SWD) prievadą aparatinėje įrangoje, kur užrakinimas įsigalioja**. Šios dalies iš programos atšaukti neįmanoma. Vėliau išjungus užrakinimą, saugykla iššifruojama ir įrenginys perkraunamas, bet prievadas lieka užrakintas. Jį atidaryti reikia pilno lusto ištrynimo derinimo zondu, o tai sunaikina visus įrenginio duomenis.

Kartu su slaptafraze nustatykite ribas, kurios automatiškai baigia sesiją:

| Laukas | Ką daro |
|---|---|
| Likę paleidimai | Kiek įrenginio paleidimų išgyvena atrakintas būsena. Pradžioje 50 |
| Valandų iki pabaigos | Atrakintos būsenos galiojimo laikas pagal laikrodį |
| Sesijos riba (minutės) | Atrakintos būsenos veikimo laiko riba kiekvienam paleidimui. 0, numatytoji reikšmė, reiškia be ribos |

Kai užrakinimas aktyvus, eilutėje rodoma *Aktyvus — saugykla užšifruota, šis ryšys patvirtintas*, kai atrakinta, arba *Aktyvus — įveskite slaptafrazę, kad atrakintumėte šį ryšį*, kai ne. **Užrakinti dabar** tuoj pat baigia dabartinę sesiją. Pakartotinai įvedus neteisingą slaptafrazę, prieš bandant dar kartą taikomas laikinas atidėjimas.

## Susijusios temos

- [Nustatymai — Moduliai ir administravimas](settings-module-admin) — pasirinktiniai funkcijų moduliai ir įrenginio administravimas
- [Signalo matuoklis](signal-meter) — kaip modemo profiliai veikia signalo kokybės ribas
- [LoRa konfigūracija](https://meshtastic.org/docs/configuration/radio/lora) — išsami LoRa nustatymų nuoroda svetainėje meshtastic.org
- [Pradinė konfigūracija](https://meshtastic.org/docs/getting-started/initial-config) — regiono nustatymo vadovas svetainėje meshtastic.org
