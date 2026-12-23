---
title: Vietinio mesh tinklo atradimas
parent: Naudotojo vadovas
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Vietinio mesh tinklo atradimas

Atradimo įrankiai padeda suprasti, **kaip** jūsų mesh tinklas sujungtas — kurie mazgai girdi vienas kitą, kokiais keliais keliauja žinutės ir kur yra sąrašai ar silpnos grandys.

Programa siūlo du papildomus būdus:

- **Vietinio mesh tinklo atradimas (skeneris)** — automatinis režimas, kuris prijungtą mazgą perjungia per skirtingus LoRa profilius, klausosi kiekvieno ir surikiuoja, kuris profilis geriausiai veikia jūsų vietoje.
- **Rankinis tyrinėjimas** — maršruto sekimas, kaimynų informacija ir mazgų sąrašas, kuriuos galite naudoti bet kada, norėdami ištirti konkrečius kelius ir topologiją.

## Vietinis mesh tinklo atradimas (skeneris)

Vietinis mesh tinklo atradimas yra specialus skenavimo režimas, padedantis rasti geriausią LoRa modemo profilį jūsų vietai ir pamatyti, kurie mazgai aktyvūs kiekviename profilyje. Jis prijungtą mazgą perjungia per vieną ar daugiau jūsų pasirinktų profilių, kiekviename užsibuna — klausosi nustatytą laiką — kad surinktų paketus, tada analizuoja ir surikiuoja rezultatus.

Prijunkite savo mazgą, tada atverkite **Nustatymai → Išplėstiniai → Vietinio mesh tinklo atradimas**. Android sistemoje skiltis **Išplėstiniai** rodoma tik vietiniu būdu prijungtam mazgui, niekada nuotoliniu administravimu, ir lieka pilkai neaktyvi, kol programa baigia nuskaityti mazgo konfigūraciją. Valdomame įrenginyje jos įrašai išjungti, išskyrus **Derinimo skydelį**, kuris skaito vietinius programos žurnalus ir lieka prieinamas. Darbalaukyje vietinis mesh tinklo atradimas turi savo įrašą Nustatymų ekrane be tokio apribojimo.

Atradimas skenavimo metu keičia jūsų mazgo LoRa nustatymus, o baigęs atkuria pradinę konfigūraciją.

Kiekvienas profilis skenuojamas viešame mesh tinkle: numatytasis to profilio dažnio lizdas, dekoduojama numatytuoju viešuoju kanalu. Jei jūsų mazgas naudoja savo dažnio lizdą, skenavimas naudoja numatytąjį lizdą ir baigęs grąžina jūsų lizdą. Jei jūsų pagrindinis kanalas turi savo pavadinimą ar raktą, skenavimas prieš pirmą profilio keitimą perjungia jį į numatytąjį viešąjį kanalą ir grąžina jūsų kanalą, kai skenavimas baigiasi — ar jis užbaigtas, jūs jį sustabdėte, ar jis nepavyko. Kanalų keitimas mazgo neperkrauna, todėl tai įvyksta iš karto skenavimo pradžioje ir pabaigoje.

### Skenavimo paruošimas

Prieš pradėdami sukonfigūruokite šiuos valdiklius:

| Valdiklis | Aprašymas |
|---------|-------------|
| **LoRa profiliai** | Pasirinkite vieną ar daugiau profilių skenavimui. Atradimas po eilės užsibuna kiekviename pasirinktame profilyje. |
| **Klausymosi laikas** | Laikas klausytis kiekviename profilyje. Pasirinkite iš 1, 5, 15, 30, 45, 60, 90, 120 ar 180 minučių. Ilgesnis klausymosi laikas surenka daugiau paketų ir duoda aiškesnį vaizdą, bet trunka ilgiau. |
| **Laikyti ekraną budintį** | Ekranas lieka įjungtas skenavimui. Pats skenavimas visą laiką laiko CPU budėjimo užraktą ir rodo pranešimą **Skenuojami LoRa profiliai…**, todėl renka duomenis ir su išjungtu ekranu ar programai fone. |

Mygtukas **Pradėti skenavimą** lieka neaktyvus — su paaiškinimu, kodėl — kol skenavimas gali prasidėti. Dažniausios neaktyvumo priežastys:

- Mazgas **neprijungtas**.
- Skenavimui **nepasirinktas joks profilis**.
- Pasirinktas profilis naudoja **2,4 GHz**, kurios jūsų aparatinė įranga nepalaiko.

### Gyvas progresas

Skenavimui vykstant, atradimas rodo dabartinį etapą:

| Etapas | Kas vyksta |
|-------|------------------|
| **Ruošiamas skenavimas** | Išsaugoma dabartinė LoRa konfigūracija ir pagrindinis kanalas bei ruošiamasi skenavimui. |
| **Perjungiama į \<profilis\>** | Mazgas perjungiamas į kitą testuojamą profilį. |
| **Prisijungiama iš naujo su \<profilis\>** | Po profilio pakeitimo iš naujo užmezgamas ryšys. |
| **Klausomasi \<profilis\>** | Klausomasi dabartiniame profilyje, renkant paketus, su atgaline laiko skaitykle iki kito žingsnio. |
| **Analizuojami rezultatai** | Apdorojami surinkti paketai ir surikiuoti profiliai. |
| **Grąžinamas pagrindinis profilis** | Atkuriama pradinė LoRa konfigūracija. |
| **Nutraukiamas skenavimas** | Paspaudėte **Sustabdyti skenavimą**; dalinis rezultatas išsaugomas prieš atkuriant pradinį profilį. |
| **Skenavimas nepavyko: \<priežastis\>** | Skenavimas negalėjo tęstis — dažniausiai todėl, kad mazgas neatsigavo per minutę po profilio pakeitimo. Iki tol surinkti rezultatai išsaugomi, o pradinis profilis grąžinamas automatiškai. |

![Klausymosi atgalinė skaitiklis, rodantis likusį laiką dabartiniame profilyje](../../assets/screenshots/discovery_dwell_progress.png)

Jei skenavimas nutrūksta — programa uždaroma arba mazgas dingsta — programa kitą kartą prisijungus prie to mazgo atkuria jūsų pradinį profilį ir pagrindinį kanalą ir apie tai praneša. Prijunkite tą patį mazgą, kad taip atsitiktų; kol to nepadarysite, mazgas lieka ant to profilio ir kanalo, kuriuos paliko skenavimas.

### Rezultatų skaitymas

Baigus skenavimą, atradimas pateikia kiekvieno testuoto profilio rezultatų kortelę ir bendrą santrauką.

![Kiekvieno profilio rezultatų kortelė su reitingu ir surinktais rodikliais](../../assets/screenshots/discovery_preset_result.png)

Rodikliai apima:

| Rodiklis | Ką jis sako |
|--------|-------------------|
| RF sveikata | Bendra radijo aplinkos kokybė tame profilyje. |
| Kanalo užimtumas | Kiek užimtas buvo eteris klausymosi metu. |
| Oro laikas | Stebėtas perdavimo laikas. |
| Tiesioginiai ir persiųsti mazgai | Kiek mesh mazgų girdėta tiesiogiai, o kiek per tarpinį mazgą. |
| Blogi / dubliuoti paketai | Sugadintų ir pakartotų paketų skaičiai, rodantys perkrovą ar trikdžius. |

Papildomos funkcijos, pasiekiamos iš rezultatų:

- **Skenavimo istorija** — išsaugoti seansai, prie kurių galite grįžti; peržiūrėkite ar ištrinkite ankstesnius skenavimus.
- **Atradimo žemėlapis** — skenavimo metu rastų mazgų žemėlapis.
- **Ataskaitos eksportas** — eksportuokite ataskaitą kaip PDF Android sistemoje arba kaip tekstą kitose platformose.

**Google Play** versijose atradimas gali sugeneruoti santrauką dirbtiniu intelektu įrenginyje (Gemini Nano) pagal jūsų rezultatus. FOSS versijos visada naudoja algoritminę santrauką, nes ta versija neturi patentuotos ML Kit priklausomybės, todėl kiekviena versija pateikia suprantamą skenavimo interpretaciją.

## Mesh signalas

Mesh signalas leidžia mazgams kviesti kitus prisijungti prie jų mesh tinklo. Signalą skleidžiantis mazgas reguliariai transliuoja kvietimą — pasirinktinai nurodydamas kanalą, regioną ir modemo profilį — kurį netoliese esantys mazgai gali girdėti net prieš bendrindami konfigūraciją.

Konfigūruokite jį per **Nustatymai → Modulių konfigūracija → Mesh signalas**. Įrašas atsiranda tik mazguose su programine įranga 2.8.0 ar naujesne. Ekrano viršuje esanti tik skaitoma eilutė **Regionas** rodo regioną, kurį skelbia signalas: tas regionas ir profilis visada yra tie, kuriuos pats mazgas naudoja, todėl signalas negali pakviesti nieko į nustatymus, kurių jūsų mazgas neveikia.

- **Klausytis signalų** — gauti kitų mazgų transliuojamus kvietimus.
- **Skleisti signalą** — periodiškai skelbti šį mesh tinklą netoliese esantiems mazgams, su pasirinktine **Žinute** iki 60 baitų, **Transliacijos intervalu**, pasirenkamu iš fiksuotų intervalų nuo 1 valandos iki 72 valandų, ir **Siūlomu kanalu**, pasirenkamu iš jūsų mazgo kanalų. Siūlomas kanalas privalomas ir pagal numatymą yra jūsų pagrindinis kanalas. Nuotoliniu administravimu rinkiklis siūlo tik pagrindinį kanalą.
- **Transliacijos taikiniai** — kur signalas iš tikrųjų siunčiamas. Sąraše visada yra bent viena eilutė: pirmoji yra paties signalo perdavimas, o ne papildomas. Kiekviena eilutė pasirenka **Kanalą** ir **Siuntimo profilį**. **Pridėti taikinį** prideda eilutę, o **Pašalinti taikinį** ją ištrina — pašalinus paskutinę eilutę, ji pakeičiama nauja numatytąja, o ne sąrašas tuščiai ištuštinamas.

Signalo paruošimą blokuoja dvi sąlygos:

- **Mazgui nenustatytas regionas.** Ekrane rodoma tik *Prieš nustatydami signalą, nustatykite savo įrenginio regioną.* Pirmiausia nustatykite regioną **Nustatymai → LoRa**.
- **Mazgas naudoja pasirinktinius LoRa nustatymus.** Signalas skelbia modemo profilį, kad kiti galėtų prisijungti, todėl mazgas su išjungtu **Naudoti profilį** neturi standartinio profilio, kurį galėtų pasiūlyti. Tokioje būsenoje **Skleisti signalą** galima išjungti, bet ne įjungti, o transliacijos nustatymai rodomi tik skaitomi. Klausymasis signalų neveikia.

Gauti kvietimai atsiranda kaip kortelės **Mesh kvietimai** atradimo ekrane. Kiekvienoje kortelėje rodoma siuntėjo žinutė, siūlomas kanalas, regionas, profilis ir signalo kokybė, su šiais veiksmais:

- **Prisijungti** — perjungti į siūlomą kanalą ir profilį (mazgas perderinamas ir perkraunamas). Kai pasiūlymas atitinka jūsų dabartinį dažnio lizdą, veiksmas **Pridėti kanalą** jį prideda be perkrovimo.
- **Atrasti** — paleisti atradimo skenavimą su siūlomu profiliu, kad galėtumėte apžiūrėti tą mesh tinklą prieš prisijungdami (rodoma tik tada, kai signalas siūlo profilį).
- **Atmesti** — ignoruoti kvietimą.

Kanalai, kuriuos skelbia signalai, skenavimo paruošime taip pat rodomi kaip **Signalų kanalai** — pasirinkite vieną, kad jis būtų įtrauktas kaip skenavimo taikinys.

Kvietimas į mesh tinklą, kuriame jūsų mazgas jau yra, nerodomas: nėra kortelės, pranešimo ir įrašo **Signalų kanalai**. Kanalas laikomas jau turimu tik tada, kai sutampa ir jo pavadinimas, ir raktas su kanalu jūsų mazge — tas pats pavadinimas su kitu raktu yra kitas mesh tinklas, todėl tas kvietimas jus pasieks.

## Rankinis tyrinėjimas

Toliau išvardyti įrankiai visada prieinami iš mazgų sąrašo ir mazgo informacijos ekranų. Naudokite juos konkretiems keliams tirti ir topologijos vaizdui kurti, kartu su pilnu skenavimu arba vietoj jo.

### Maršruto sekimas

Maršruto sekimas parodo tikslų kelią, kuriuo žinutė keliauja nuo jūsų mazgo iki bet kurio kito mesh mazgo, todėl tai pirmasis įrankis, kurį verta pasiimti ryšio problemoms ieškoti.

#### Maršruto sekimo paleidimas

1. Eikite į **Mazgai** ir palieskite mazgą, kurį norite sekti.
2. Mazgo informacijos ekrane skiltyje **Telemetrija** raskite **Maršruto sekimas** ir paspauskite jo užklausos mygtuką. Gavus rezultatą, ta pati eilutė turi antrą mygtuką, kuris atveria maršruto sekimo žurnalą, kuriame kiekvienas šuolis išvardytas su savo signalo kokybe.

#### Rezultatų skaitymas

Maršruto sekimo rezultatas atrodo taip:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Kiekviena eilutė `⇊` tarp dviejų mazgų yra vienas tarpinis šuolis, o joje nurodytas SNR rodo tik tos atkarpos kokybę. Programa ją nuspalvina pagal naudojamo profilio demoduliavimo ribą, o ne pagal fiksuotą skaičių: žalia virš ribos, geltona per 5,5 dB žemiau jos, oranžinė per 7,5 dB, o toliau — raudona. Riba yra −7,5 dB Short Fast profilyje ir pagerėja 2,5 dB kiekvienam sklaidos koeficiento žingsniui, todėl Long Fast profilyje ji yra −17,5 dB — tas pats SNR skirtinguose profiliuose rodomas skirtingai. Žr. [Signalo matuoklis](signal-meter). Užklausa, į kurią taip pat gaunamas atsakymas, prideda antrą bloką su antrašte **Maršrutas sekamas atgal iki mūsų:**.

| Ką tikrinti | Ką tai reiškia |
|------------------|---------------|
| Visi šuoliai rodo gerą SNR (žalia) | Sveikas kelias — žinutės keliauja patikimai |
| Vienas šuolis rodo prastą SNR (oranžinė ar raudona) | Silpna grandis — ši tarpinio mazgo atkarpa trapi |
| Daug šuolių (4+) | Ilgas kelias — apsvarstykite mazgo perkėlimą, kad jį sutrumpintumėte |
| Kitas kelias kartojant | Mesh tinklas prisitaiko — yra kelios trasos, tai rodo atsarginį ryšį |

Maršrutą sekite kelis kartus per kelias minutes, palaukdami 10 sekundžių atšilimo laiko tarp užklausų. Jei kelias keičiasi, jūsų mesh tinklas turi atsarginių trasų — tai gerai sujungto tinklo požymis. Tarpinis mazgas, kuris maršrute neįrašė savęs, rodomas kaip **Nežinomas šuolis**.

#### Maršruto sekimo trikčių šalinimas

- **Nėra atsakymo** — maršruto sekimas negavo nieko atgal. Tikslinis mazgas gali būti neprisijungęs, už ryšio ribų ar kitame kanale. Patikrinkite, ar abu mazgai turi bent vieną kanalą su tuo pačiu šifravimo raktu.
- **Užklausų riba** — jūsų mazgas atsisakė užklausos, nes siunčia vieną maršruto sekimą kas 10 sekundžių. Žiedas aplink maršruto sekimo mygtuką skaičiuoja atgal iki kito leidimo.
- **Maršruto sekimas baigiasi pagal laiką** — kelias gali būti per ilgas (viršija šuolių ribą) arba tarpinis mazgas perkrautas. Pabandykite padidinti šuolių ribą **Nustatymai → LoRa**.
- **Maršruto sekimo žemėlapio rodyti negalima, nes pradžios ar paskirties mazgas neturi pozicijos informacijos** — kelias buvo sekamas, bet vienas galas niekada nebendrino pozicijos.
- **Nesimetriniai keliai** — maršrutas A→B gali eiti kitu keliu nei B→A. Tai normalu — radijo sklidimas ne visada simetriškas.

### Kaimynų informacija

Kaimynų informacijos modulis leidžia kiekvienam mazgui transliuoti sąrašą mazgų, kuriuos jis gali **tiesiogiai girdėti** (vienas šuolis). Kai keli mazgai dalijasi savo kaimynų sąrašais, galite surinkti viso mesh tinklo topologijos žemėlapį.

#### Kaimynų informacijos įjungimas

1. Eikite į **Nustatymai → Modulių konfigūracija → Kaimynų informacija**.
2. Įjunkite modulį.
3. Nustatykite **Atnaujinimo intervalas**. Programa priima tai, ką įvedate; programinė įranga taiko savo mažiausią reikšmę ir reikšmę, mažesnę už ją, pakeičia.
4. Įjunkite **Siųsti per LoRa**. Be to, jūsų kaimynų sąrašas keliauja tik į MQTT ir į šią programą, niekada eteriu.

Įjungtas ir siunčiantis per LoRa, jūsų mazgas reguliariai transliuoja savo kaimynų sąrašą. Kiti mazgai su įjungta Kaimynų informacija daro tą patį.

#### Kaimynų duomenų peržiūra

- Atverkite mazgo informacijos ekraną ir skiltyje **Telemetrija** raskite **Kaimynų informacija**. Eilutė atsiranda, kai programa gavo to mazgo kaimynų sąrašą, arba kol Kaimynų informacijos modulis įjungtas jūsų prijungtam mazgui. Jos užklausos mygtukas prašo mazgo naujo sąrašo ir rodomas tik tada, kai jūsų prijungtas mazgas turi įjungtą modulį, nes programinė įranga išmeta kaimynų informaciją iš mazgo, kuriame modulis išjungtas. Jos žurnalo mygtukas atveria mazgo [Kaimynų informacijos žurnalą](node-metrics#kaimynų-informacija).
- Kiekvienas kaimynų įrašas rodo tiesiogiai girdėtą mazgą ir jo signalo kokybę.
- Sujunkite kelių mazgų kaimynų duomenis, kad suprastumėte visą mesh tinklo topologiją.

> ℹ️ **Pastaba:** kaimynų informacija padidina eterio naudojimą, nes kiekvienas įjungtas mazgas reguliariai transliuoja savo kaimynų sąrašą. Dėl to programinė įranga nepriima trumpesnio intervalo nei 14400 sekundžių (4 valandos); užimtuose mesh tinkluose palikite numatytąsias 21600 sekundžių arba padidinkite dar labiau.

### Mazgų sąrašas kaip atradimo įrankis

Mazgų sąrašo filtravimas ir rūšiavimas leidžia jį naudoti kaip atskirą atradimo įrankį.

#### Naujų mazgų paieška

- Rūšiuokite pagal **Paskutinį kartą girdėti**, kad naujausiai aktyvūs mazgai būtų viršuje.
- Įjunkite **Įtraukti nežinomus**, kad matytumėte mazgus, kurie pasirodė mesh tinkle, bet dar nesiuntė naudotojo informacijos — tai dažnai naujai įjungti mazgai.

#### Ryšio įvertinimas

- Rūšiuokite pagal **Šuoliai iki mazgo**, kad matytumėte, kurie mazgai pasiekiami tiesiogiai (0 šuolių), o kurie per tarpinį mazgą.
- Rūšiuokite pagal **Atstumas**, kad rastumėte artimus mazgus ir patikrintumėte, ar jie pasiekiami.
- Naudokite **Išskirti MQTT**, kad sutelktumėte dėmesį į mazgus, pasiekiamus per LoRa (ne per interneto tiltą).

#### Infrastruktūros auditas

- Išjunkite **Išskirti infrastruktūrą**, kad matytumėte Maršrutuotojo, Maršrutuotojo (vėlyvas) ir Kliento (bazinio) mazgus.
- Patikrinkite jų signalo kokybę ir paskutinio girdėjimo laikus, kad įsitikintumėte, jog infrastruktūros mazgai sveiki.

Išsamiau apie filtravimo ir rūšiavimo parinktis žr. [Mazgai](nodes).

## Patarimai mesh tinklui tyrinėti

- **Pradėkite nuo maršruto sekimo** — jis duoda tuoj pat naudingos informacijos apie konkretų kelią.
- **Įjunkite kaimynų informaciją pagrindiniuose mazguose** — ypač maršrutuotojuose, kad suprastumėte pagrindinę magistralę.
- **Žiūrėkite žemėlapį** — mazgų pozicijos [Žemėlapyje](map-and-waypoints) kartu su signalo duomenimis padeda suprasti, kodėl vieni ryšiai stiprūs, kiti silpni.
- **Lyginkite signalą laikui bėgant** — naudokite [Signalo matuoklio](signal-meter) vadovą, kad teisingai interpretuotumėte SNR ir RSSI reikšmes.

## Susijusios temos

- [Mazgai](nodes) — mazgų sąrašas, kurį užpildo šie skenavimai
- [Žemėlapis ir taškai](map-and-waypoints) — atrasti mazgai geografiškai
- [Signalo matuoklis](signal-meter) — SNR ir RSSI, kuriuos pateikia skenavimas, interpretacija
- [Nustatymai — Moduliai ir administravimas](settings-module-admin) — Mesh signalo ir Kaimynų informacijos modulių konfigūravimas
- [Žinutės ir kanalai](messages-and-channels) — prisijunkite prie rasto mesh tinklo ir pradėkite kalbėtis
