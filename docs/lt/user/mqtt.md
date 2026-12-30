---
title: MQTT
parent: Naudotojo vadovas
nav_order: 11
last_updated: 2026-12-26
description: Bridge your mesh to the internet — MQTT broker setup, encryption layers, and map reporting.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT sujungia jūsų mesh tinklą su internetu, leisdamas ryšį dideliais atstumais, už radijo ryšio zonos ribų.

## Apžvalga

MQTT modulis prijungia jūsų mazgą prie MQTT brokerio, leisdamas:
- Žinutes pasiekti mazgus skirtinguose fiziniuose tinkluose per internetą
- Integraciją su namų automatika ir stebėjimo sistemomis
- Mazgų pozicijų skelbimą viešajame tinklo žemėlapyje
- Pasirinktinius duomenų srautus žurnalams ir įspėjimams

## Kaip tai veikia

```text
[Your Node] → Radio → [Gateway Node with Wi-Fi] → MQTT Broker → [Remote Gateway] → Radio → [Remote Node]
```

Šliuzo mazgas, turintis prieigą prie interneto (Wi-Fi ar Ethernet), skelbia tinklo žinutes MQTT temoje. Nuotoliniai šliuzai, prenumeruojantys tą pačią temą, tas žinutes įleidžia į savo vietinį tinklą.

## Konfigūravimas

### MQTT įjungimas

1. Eikite į **Nustatymai → Modulių konfigūracija → MQTT**.
2. Įjunkite **MQTT įjungtas**.
3. Sukonfigūruokite brokerio ryšį:

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| **Adresas** | MQTT brokerio serverio vardas. Tuščias laukas reiškia viešąjį brokerį | mqtt.meshtastic.org |
| **Naudotojo vardas** | Brokerio autentifikavimas | meshdev |
| **Slaptažodis** | Brokerio autentifikavimas | large4cats |
| **Šifravimas įjungtas** | Siunčiami paketai vis dar šifruojami kanalo raktu | Įjungta |
| **JSON išvestis įjungta** | Rodoma tik mazgui su programine įranga senesne nei 2.8, arba kol nustatymas dar įjungtas. Žr. [Žinučių formatai](#žinučių-formatai) | Išjungta |
| **TLS įjungtas** | Saugus ryšys su brokeriu | Išjungta |
| **Šakninė tema** | Pagrindinė žinučių tema. Bet kurio rašto raidės priimamos. Tuščias laukas naudoja programinės įrangos numatytąją reikšmę | `msh`, kurią mazgas perrašo į `msh/<REGION>`, kai nustatote regioną naudodami viešąjį brokerį |
| **MQTT kliento tarpinis serveris** | Perduoti MQTT per prijungtą programą | Išjungta |
| **Pranešimas žemėlapiui** | Skelbti poziciją viešajame žemėlapyje | Išjungta |

Šakninė tema, kurios mazgas nepriimtų, paverčia lauką raudonu ir blokuoja **Įrašyti**: tarpai ar valdymo simboliai, `+` ar `#`, pabaigoje esantis brūkšnys /, du brūkšniai iš eilės arba paskutinė dalis `2`. Lauke telpa daugiausia 31 baitas (æ, ø ir å skaičiuojami kaip du), o rašant daugiau nei tai — ignoruojama.

### Ryšio būsena ir ryšio bandymas

Viršuje MQTT nustatymų ekrane rodoma šios programos vykdomo tarpinio serverio būsena:
**Prijungta**, **Jungiamasi…**, **Jungiamasi iš naujo…**, **Atjungta** arba **Neaktyvus**. Rodoma **Neaktyvus**, kai programa nieko netarpina, o tai įprasta, kai mazgas pasiekia brokerį per savo Wi-Fi ar Ethernet. Paties mazgo ryšys su brokeriu čia nerodomas.

Kai brokeris priima ryšį, bet atsisako prenumeratos, būsenoje nurodomos atmestos temos ir brokerio priežastis: *Prijungta, bet brokeris atmetė visas temas*, kai nieko nesuteikta, arba *Prijungta, bet brokeris atmetė* ir po to temos, kai tik kelios. Dažniausia priežastis — brokerio prieigos kontrolės sąrašas.

**Bandyti ryšį** patikrina brokerį prieš įrašant nustatymus mazge ir parodo gedimo tipą: pavadinimas neišsprendžiamas, TCP ryšys atmetamas, TLS nepavyksta, bandymas baigiasi pagal laiką arba brokeris atmeta jūsų prisijungimo duomenis, nurodydamas priežastį.

Darbalaukyje brokeris su privačios sertifikavimo institucijos sertifikatu veikia, kai operacinė sistema tą instituciją patiki. Pridėję instituciją, iš naujo paleiskite programą.

Žiniatinklio programoje naršyklė su brokeriu gali susisiekti tik per WebSocket. Naudojant paprastą brokerio adresą, įskaitant numatytąjį `mqtt.meshtastic.org`, **Bandyti ryšį** ir **Raskite temas netoli jūsų** sustoja su pranešimu „Naršyklė MQTT pasiekia tik per WebSocket. Nustatykite brokerio adresą į jo wss:// URL.“, ir taip pat būsena, kai **MQTT kliento tarpinis serveris** leidžia programai tarpinį ryšį; be jo būsena lieka **Neaktyvus**. Tai liečia tik tai, prie ko pati programa jungiasi; mazgas, pasiekiantis brokerį per savo Wi-Fi, nepakinta.

### Raskite temas netoli jūsų

Regiono tema (`msh/US`) perduoda kiekvieną šliuzą regione. **Raskite temas netoli jūsų**, po šakninės temos lauku, klausosi brokerio vieną minutę ir sąraše rodo siauresnes šakninės temas, naudojamas aplink jus, su mazgų, girdėtų kiekvienoje, skaičiumi.

- **Netoli jūsų** rodo regioną, tada šalį, kai brokeris rodo ją naudojamą (`msh/EU_868/DE`), tada jūsų valstiją ar provinciją ir miestą, pavadintus pagal mazgo poziciją arba, jei jos nėra, pagal telefono ar kompiuterio, kuriuo naudojatės, vietą. Vietovių pavadinimus pateikia to įrenginio geokoderis, kur jis yra (Android), o jis gali juos tikrinti internete; pati vieta niekada nepasiekia brokerio. Bendruomenės šakninės temos, kurių pavadinimai nesako, kur jos yra (`msh/US/DMV`), rodomos, kai aptarnauja jūsų vietovę, pagal katalogą, kurį programa atnaujina iš Meshtastic API.
- **Aktyvios temos** rodo kiekvieną kitą girdėtą šakninę temą. Pirmos rodomos šakninės temos jūsų valstijoje ar mieste, po jų — kaimyninių valstijų, o tada likusios.
- **Pasirinktinė tema** priima bet kokią šakninę temą, kurią mazgas priima: iki 31 baito (raidės kaip æ, ø ir å skaičiuojamos po du), be galinio brūkšnio /, be `+` ar `#`. Pasiūlymai išlaiko jūsų vietovės raides, todėl šakninė tema, pavyzdžiui, `msh/EU_868/NO/Østlandet`, pasiūloma ir įrašoma taip, kaip parašyta.

Ieškiklis tik prenumeruoja ir nieko neskelbia. Pasirinkus temą, užpildomas šakninės temos laukas, ir nieko nepasiekia mazgo, kol neįrašysite. Jam reikia nustatyto LoRa regiono. Be vietos arba darbalaukyje jis vis tiek parodo regioną ir kiekvieną girdimą šakninę temą.

### MQTT tarpinis serveris šioje programoje

Jei jūsų mazgas neturi savo prieigos prie interneto, jis gali naudoti programą kaip savo MQTT šliuzą. Modulio konfigūracijoje įjunkite **MQTT įjungtas** ir **MQTT kliento tarpinis serveris**. Tada programa perduoda MQTT srautą tarp mazgo ir brokerio per jūsų telefono ar kompiuterio interneto ryšį.

Perjungiklis **MQTT tarpinis serveris šioje programoje** viršuje MQTT nustatymų ekrane rodo, ar šis tarpinis serveris veikia, ir leidžia jį iš karto išjungti (ar vėl paleisti), nekeičiant ir neįrašant iš naujo mazgo MQTT konfigūracijos. Šakninė tema, kurioje yra `+` ar `#`, sustabdo tarpinį serverį su pranešimu **MQTT sustabdytas: šakninėje temoje yra + arba #. Pašalinkite jį MQTT nustatymuose.** Pašalinkite simbolį, įrašykite MQTT nustatymus ir, kai mazgas vėl prisijungs, vėl įjunkite tarpinį serverį.

Android sistemoje programa neleidžia telefonui užmigti, kol retransliatorius prijungtas prie brokerio, todėl žinutės toliau perduodamos išjungus ekraną. Tai naudoja daugiau baterijos. Išjunkite jungiklį, kai retransliatoriaus nereikia.

### Numatytasis viešasis brokeris

Bendruomenė palaiko viešąjį brokerį `mqtt.meshtastic.org`. Jis skirtas bendram naudojimui ir bandymams.

Kai ši programa tarpina MQTT mazgui, ryšiai su tuo brokeriu visada naudoja TLS per 8883 prievadą, net jei **TLS įjungtas** išjungta. Tą atnaujinimą atlieka pati programa, o perjungiklis tai nurodo. Mazgas, pasiekiantis brokerį per savo Wi-Fi ar Ethernet, nieko neprimeta: jis naudoja **TLS įjungtas** kaip įrašyta, todėl įjunkite jį patys, kitaip mazgas prisijungs be šifravimo per 1883 prievadą. Bet kuriam kitam brokeriui perjungiklis lemia abiem atvejais. Prievadas, įrašytas adrese, pavyzdžiui, `broker.example.com:8884`, išlaikomas; be jo TLS naudoja 8883, o paprasti ryšiai — 1883.

> 🔒 **Privatumas:** žinutes viešajame brokeryje gali perskaityti kiekvienas, kas prenumeruoja. Privačioms žinutėms visada naudokite kanalo šifravimą.

### Privatus brokeris

Norėdami geresnio privatumo ir kontrolės, galite paleisti savo MQTT brokerį:
- Mosquitto (lengvas, atviro kodo)
- HiveMQ
- EMQX

Sukonfigūruokite savo mazgą, kad jis nurodytų į jūsų privatų brokerį su tinkamais prisijungimo duomenimis.

## Pozicijų skelbimas žemėlapyje

Kai **Pranešimas žemėlapiui** įjungtas, jūsų mazgas reguliariai skelbia žemėlapio pranešimą brokeriui. Pranešimas siunčiamas neužšifruotas, kokius bebūtų jūsų kanalų raktai, ir turi jūsų mazgo ID, ilgą ir trumpą vardą, apytikslę vietą, aparatinės įrangos modelį, vaidmenį, programinės įrangos versiją, LoRa regioną, modemo profilį ir pagrindinio kanalo pavadinimą.

Įjungus atsiranda sutikimo kortelė. Įjunkite **Sutinku.** ir pasirinkite **Žemėlapio skelbimo intervalą** — bent valandą; ekranas neįrašys, kol to nepadarysite. Slankiklis be savo etiketės nustato pozicijos tikslumą nuo 12 iki 15, o programa parodo gautą tikslumą kaip ± atstumą, kad galėtumėte skelbti apytikslę, o ne tikslią vietą.

Pranešimai atsiranda [meshmap.net](https://meshmap.net) ir panašiose bendruomenės žemėlapių paslaugose.

> 🔒 **Privatumas:** žemėlapio pranešimą gali perskaityti kiekvienas, kas prenumeruoja brokerį. Jei nenorite skelbti savo apytikslės vietos, palikite **Pranešimas žemėlapiui** išjungtą.

## Siuntimas į MQTT ir gavimas iš MQTT

| Kryptis | Aprašymas |
|-----------|-------------|
| **Siuntimas į MQTT** | Žinutės iš tinklo → MQTT brokeris |
| **Gavimas iš MQTT** | Žinutės iš MQTT brokerio → tinklas |

Siuntimas ir gavimas yra kiekvieno kanalo nustatymai, o ne MQTT modulio nustatymai. Atverkite **Nustatymai → Kanalai**, palieskite kanalą ir naudokite **MQTT siuntimas įjungtas** ir **MQTT gavimas įjungtas**. Kiekvienam kanalui, kurį norite perduoti į išorę, reikia įjungto siuntimo, o kiekvienam kanalui, į kurį norite įleisti MQTT srautą, — įjungto gavimo.

## Žinučių formatai

Šliuzai paketus skelbia kaip dvejetainius tinklo protobuf duomenis temoje `/2/e/` — ją naudoja mazgas–mazgas tinklo sujungimas.

Programinė įranga 2.7 ir senesnė taip pat gali skelbti žmogui suprantamą JSON temoje `/2/json/` tinklo išorės naudotojams, pavyzdžiui, skydeliams ir namų automatikai, kai įjungtas `json_enabled`. Programinė įranga 2.8 JSON palaikymą pašalino ir šį lauką ignoruoja. Programa rodo **JSON išvestis įjungta** tik mazgui su senesne programine įranga arba kol nustatymas dar įjungtas; kol jis įjungtas, programos MQTT tarpinis serveris taip pat prenumeruoja `/2/json/` temą ir iššifruoja tas žinutes.

## Šifravimas ir privatumas

Supraskite sluoksniuotą šifravimo modelį:

1. **Kanalo šifravimas** vyksta tinkle *prieš* MQTT. Jei jūsų kanalas turi PSK, MQTT turinys jau užšifruotas — brokeris ir bet kurie prenumeratoriai mato tik šifruotą tekstą.
2. **Šifravimas įjungtas** (modulio nustatymas) lemia, kurią paketo kopiją šliuzas skelbia — tai ne papildomas sluoksnis. Palikus įjungtą, brokeris gauna paketą, vis dar užšifruotą jūsų kanalo raktu. Išjungus, šliuzas skelbia iššifruotą paketą, todėl kiekvienas, kas prenumeruoja temą, skaito jūsų žinutes be šifravimo. Išjunkite tik tada, kai brokeris yra jūsų ir norite paprastų turinių skydeliui.
3. **TLS** šifruoja TCP ryšį su pačiu brokeriu, apsaugodamas nuo tinklo lygio slaptos klausymosi.

> 🔒 **Saugumas:** numatytasis viešasis kanalas turi gerai žinomą raktą. Žinutės numatytajame kanale, siunčiamos per MQTT, iš esmės yra **neužšifruotos** — jas gali iššifruoti bet kas. Privačioms žinutėms visada naudokite savo PSK.

## Geriausia praktika

- Naudokite kanalo lygio šifravimą (PSK) kanaluose, kurie jungiasi prie MQTT
- Neįjunkite MQTT mazge be savo prieigos prie interneto, nebent įjungtas **MQTT kliento tarpinis serveris** (mazgas kaupia žinutes, kurių negali išsiųsti, ir eikvoja atmintį)
- Jautriems diegimams naudokite privatų brokerį
- Būkite atidūs eterio laikui, kai iš užimtų MQTT temų gavimo siunčiate žinutes — kiekviena gauta žinutė naudoja radijo eterio laiką jūsų vietiniame tinkle
- Apsvarstykite įjungti tik siuntimą, jei norite tik stebėti savo tinklą nuotoliniu būdu, be žinučių grąžinimo

## Trikčių šalinimas

### MQTT nesijungia

- **Patikrinkite Wi-Fi** — šliuzo mazgas turi turėti aktyvų interneto ryšį (Wi-Fi ar Ethernet). MQTT per pačią LoRa radijo jungtį neveikia.
- **Patikrinkite prisijungimo duomenis** — su neteisingais duomenimis dauguma brokerių tyliai nepavyksta — patikrinkite, ar nėra tarpų pabaigoje.
- **Ugniasienė** — 1883 prievadas (MQTT) arba 8883 (MQTT per TLS) turi būti pasiekiamas. Kai kuriuose tinkluose leidžiamas tik žiniatinklio srautas (prievadai 80 ir 443).
- **DNS išsprendimas** — jei naudojate savo brokerio serverio vardą, patikrinkite, ar mazgas jį gali išspręsti. Pabandykite tiesiogiai brokerio IP adresą.

### Žinutės netarpinamos

- **Patikrinkite siuntimo ir gavimo nustatymus** — jei įjungtas tik siuntimas, žinutės eina iš tinklo į MQTT, bet ne atgal. Įjunkite gavimą priimančiame šliuze.
- **Kanalų neatitikimas** — abu šliuzai turi naudoti tą patį kanalą su tuo pačiu PSK. Neatitikimas reiškia, kad žinutės užšifruotos skirtingais raktais ir atrodo kaip šiukšlės.
- **Temų neatitikimas** — abu šliuzai turi naudoti visiškai tą pačią šakninę temą. Viešajame brokeryje regiono nustatymas perrašo numatytąją šakninę temą į `msh/<REGION>` (pavyzdžiui, `msh/US`), todėl šliuzai skirtinguose regionuose nesusitinka, kol abiem nenurodysite tos pačios aiškios šakninės temos. Programinė įranga 2.8.0 ir senesnė taip pat perrašo šakninę temą, prasidedančią `msh`, privačiame brokeryje.
- **Ignoruoti MQTT įjungta** — regione su darbo ciklo riba mazgas, nustatant regioną, įjungia **Ignoruoti MQTT** (LoRa konfigūracija, **Išplėstiniai**) ir tada atmeta kiekvieną paketą, pasiekusį jį per MQTT. Išjunkite jį priimančiuose mazguose, o ne tik šliuze.
- **Leisti MQTT išjungta** — viešajame brokeryje šliuzas perduoda kitų mazgų paketus tik tada, kai siunčiantis mazgas turi įjungtą **Leisti MQTT** (LoRa konfigūracija, **Išplėstiniai**). Jūsų pačių srautas tarpinamas bet kuriuo atveju; jūsų kaimynų — ne, kol jie nepasirinks.

## Susijusios temos

- [Nustatymai — Moduliai ir administravimas](settings-module-admin) — MQTT modulio konfigūracijos nuoroda
- [Žinutės ir kanalai](messages-and-channels) — kanalų šifravimas ir PSK nustatymas
- [MQTT integracijos vadovas](https://meshtastic.org/docs/software/integrations/mqtt) — išsami MQTT dokumentacija svetainėje meshtastic.org
