---
title: Ryšiai
parent: Naudotojo vadovas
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

# Ryšiai

MT_SW palaiko kelis perdavimo būdus, skirtus susisiekti tarp jūsų telefono arba kompiuterio ir mazgo.

## Bluetooth (BLE)

Bluetooth Low Energy yra numatytasis ir dažniausiai naudojamas ryšio būdas Android sistemoje.

### Įrenginio susiejimas

1. Įjunkite savo mazgą. Dauguma mazgų skelbiasi per Bluetooth iš karto, kai įsijungia, todėl susiejimo režimo įjungti nereikia. Mazgai su spalvotu jutikliniu ekranu parduodami su išjungtu Bluetooth, todėl pirmiausia jį įjunkite pačio mazgo ekrano meniu.
2. Atverkite programą ir eikite į skirtuką **Prisijungti**.
3. Palieskite **Ieškoti Bluetooth įrenginių**. Netoliese esantys mesh mazgai pasirodys sąraše.
4. Sąraše pasirinkite savo mazgą.
5. Android paprašys susieti. Jei jūsų mazge yra ekranas, jame rodomas šešiaženklis PIN kodas. Įveskite jį Android lange. Jei mazge ekrano nėra, PIN kodas yra `123456`.

![Ieškant Bluetooth įrenginių, sąraše matomas rastas mazgas](../../assets/screenshots/connections_bluetooth_scan.png)

### Prisijungimas iš QR kodo arba NFC žymos

Kai kurie mazgai turi prijungimo kodą, atspausdintą ant etiketės arba rodomą mazgo ekrane. Nuskaitykite jį telefono kamera arba atverkite plaukiojantį mygtuką skirtuke **Prisijungti**, palieskite **Nuskaityti prijungimo kodo QR kodą** ir nukreipkite į kodą. Tas pats mygtukas priima ir nuorodą, įklijuotą kaip URL. Kodas taip pat gali ateiti iš NFC žymos: priglauskite telefoną prie žymos, kurioje yra nuorodos forma `meshtastic://meshtastic/connections`, arba pirmiausia mygtuke pasirinkite **Nuskaityti prijungimo kodą NFC**. Programa klausia, ar prisijungti, ir parodo mazgo adresą, o jei kode yra – ir susiejimo PIN kodą. Palieskite **Prisijungti**, programa nukopijuoja PIN kodą ir susieja. Iki Android 16 programa PIN kodą įveda už jus, o jei Android to neleidžia, susiejimo langas paprašo įvesti patiems; Android 17 susiejimo langas paprašo įvesti, o jūs jį įklijuojate. MT_SW parinktis: jei įjungėte importo meniu viršutinėje juostoje (Nustatymai, MT_SW funkcijos), tas pats meniu yra pliuso mygtukas viršuje skirtuke **Prisijungti**, o ne plaukiojantis mygtukas. iPhone/iPad įrenginiuose meniu nuskaito kamera (iOS paprašo kameros leidimo) arba priima nuorodą kaip URL; NFC žymos ten nepasiekiamos.

Nuskaitytas kodas, kuris nėra mesh prijungimo kodas, arba turi adresą, kurio programa negali naudoti, parodo „Tai nėra mesh prijungimo kodas.“ ir su niekuo nesijungia. Tinklo adresui reikia pagrindinio kompiuterio, o USB adresui – prievado pavadinimo. PIN kodas, kuris kode nėra šeši skaitmenys nuo 100000 iki 999999 (todėl be pirmojo nulio), ignoruojamas, o susiejimas jo prašo įprastai.

Norėdami sukurti ryšio kodą mazgui, prie kurio esate prisijungę, ryšio kortelėje paspauskite **Print label** (Spausdinti etiketę). Etiketė spausdinama etikečių spausdintuvu Niimbot D110 arba B1 taip pat, kaip [kontaktas spausdinamas kaip vardo lipdukas](nodes#printing-a-name-tag), o šalia kodo po juosta SCAN TO CONNECT rodomi mazgo vardai, visų ilgių etiketėse. Apatinėje eilutėje nurodoma, kaip nuskaitymas prisijungia (Bluetooth, Wi-Fi arba Ethernet, su „PIN“, jei kode jis yra), ir, kur telpa, pridedamas mazgo ID; B1 kortelėje mazgo ID rašomas atskiroje eilutėje, o 70 mm etiketėje trumpo vardo apačioje nurodomas nuskaitymo prisijungimo būdas, o mazgo ID – apatinėje juostoje. Mygtukas rodomas Android telefone su Bluetooth, mazgui prijungtam per Bluetooth ar tinklą; USB ryšys kodo neturi.

> 🔒 **Saugumas:** Kai mazgas prijungtas per Bluetooth ir susiejasi su fiksuotu PIN kodu nuo 100000 iki 999999, kode yra tas PIN kodas, todėl bet kas, nuskaitęs etiketę, gali susieti su mazgu. Išjunkite **Įtraukti susiejimo PIN kodą** spausdinimo lape, kad atspausdintumėte tik adresą. PIN kodas niekada nespausdinamas tekstu, o programa jo niekada nenustato ir nekeičia. Mazgas, prijungtas per tinklą, arba mazgas, kuris susiejasi su atsitiktiniu PIN kodu arba be jo, gauna kodą be PIN kodo.

Norėdami pakeisti susiejimo būdą arba įjungti Bluetooth mazgui, kuriame jis išjungtas, atverkite **Nustatymai → Įrenginio konfigūracija → Bluetooth**. Žr. [Nustatymai — įrenginys ir naudotojas](settings-radio-user). Daugiau informacijos rasite [Bluetooth konfigūracija](https://meshtastic.org/docs/configuration/radio/bluetooth) meshtastic.org svetainėje.

Naudokite perdavimo pasirinkiklį – mygtukų eilutę po ryšio kortele – norėdami perjungti tarp Bluetooth, Tinklo ir USB perdavimo (vienu metu aktyvus tik vienas):

![Ryšių ekranas su perdavimo pasirinkikliu, rodančiu Bluetooth, Tinklas ir USB](../../assets/screenshots/connections_transport_filters.png)

Įrenginyje be Bluetooth LE pasirinkiklyje nėra **Bluetooth**, o įrenginyje be USB šeimininko – **USB**. Jei lieka tik **Tinklas**, pasirinkiklis paslepiamas.

> 💡 **Patarimas:** Jei jūsų mazgas nerodomas, patikrinkite, ar jis jau nėra prijungtas prie kito telefono arba ar nėra už ryšio zonos.

Ekranas nurodo, kas programos pusėje blokuoja paiešką, ir kaip tai ištaisyti:

| Ką matote | Ką tai reiškia |
|---|---|
| Kortelė, prašanti **Netoliese esantys įrenginiai** | Leidimas nesuteiktas. **Suteikti leidimą** jį prašo; kai Android nebeklausia, mygtukas tampa **Atverti nustatymus**. |
| **Bluetooth išjungtas** | Adapteris išjungtas – kortelė atveria Bluetooth nustatymus. |
| **Bluetooth paieškai taip pat reikia vietos paslaugų** | Tik Android 11 ir senesnėms versijoms: leidimas suteiktas, bet sistemos vietos jungiklis išjungtas. |
| Kortelės nėra, o antraštės apačioje **Bluetooth įrenginių nerasta** | Šioje pusėje nieko nekliudo paieškai. Mazgas yra už ryšio zonos, išjungtas arba jau prijungtas kur nors kitur. |

Paaiškinimas yra toje kortelėje, o ne paieškos valdiklyje: jei atsisakėte vieną kartą, paspaudus **Ieškoti Bluetooth įrenginių**, Android bus paklaustas dar kartą tiesiogiai.

### Ryšio būsena

Skirtuko **Prisijungti** piktograma navigacijos juostoje rodo ryšio būseną spalva:

| Piktograma | Būsena | Aprašymas |
|------|-------|-----------|
| 🟢 | Prijungta | Aktyvus ryšys su mazgu. Ženklelis rodo naudojamą perdavimo būdą: Bluetooth, Wi-Fi arba USB |
| 🟠 | Jungiamasi | Jungiamasi, kraunama mazgo konfigūracija ir mazgų sąrašas arba jungiamasi iš naujo po nutrūkimo su atgaline skaičiavimo laikmačiu iki kito bandymo |
| 🔴 | Atjungta | Nėra aktyvaus ryšio arba programa nustojo bandyti po nesėkmės. Palieskite **Prisijungti**, kad bandytumėte dar kartą |
| 🟡 | Įrenginys miega | Mazgas, taupantis energiją, atjungė Bluetooth ryšį ir užmigo. Programa laukia, kol jis pabus ir prisijungs iš naujo, o ne klaidą |

Tai keturios būsenos, kurias programa išskiria. „Įrenginys miega“ yra įprasta taupymo nustatymuose ir nereikalauja jokių veiksmų.

Kai jungiatės, būsenos indikatorius rodo dabartinę ryšio būseną – palieskite **Nutraukti jungimąsi**, kad atsisakytumėte bandymo:

![Jungimosi būsena](../../assets/screenshots/connections_connecting.png)

Būsenos eilutėje nurodomas dabartinis žingsnis: jungimasis prie įrenginio, tada jo konfigūracijos ir mazgų sąrašo įkėlimas. Žingsnis, trunkantis trumpiau nei pusę sekundės, praleidžiamas, o ne mirksi. Po nutrūkimo rodoma atgalinė skaičiavimas iki kito bandymo. **Laukiama prisijungimo** reiškia, kad kita programos dalis naudoja ryšį, pavyzdžiui, programinės įrangos atnaujinimą per USB; ryšys prasideda, kai tai baigiasi. Kai bandymas nepavyksta, po juo rodoma eilutė, kuri paaiškina priežastį:

| Pranešimas | Ką daryti |
|---|---|
| Įrenginys nerastas | Įjunkite mazgą ir priartėkite. |
| Nepavyko prisijungti | Atjunkite mazgą nuo kitos programos ar įrenginio. Kitu atveju priartėkite arba pamirškite mazgą Bluetooth nustatymuose ir susiekite iš naujo. |
| Įrenginiui reikia susiejimo | Susiekite, kai sistema paklaus, su PIN kodu mazgo ekrane arba jo fiksuotu PIN kodu, jei toks nustatytas. |
| Įrenginys nutraukė ryšį | Dažniausiai trūksta susiejimo: bandykite dar kartą ir įveskite PIN kodą, kai bus paklausta. |
| Susiejimas nepavyko | Patikrinkite PIN kodą ir susiekite dar kartą. |
| Ryšys nutrūko | Priartėkite. Programa bando iš naujo. |
| Bluetooth išjungtas | Įjunkite jį. Android 11 ir senesnėse versijose pranešime taip pat minimos vietos paslaugos, kurių paieškai ten reikia. |

Platformos pačios klaidos tekstas rašomas į programos žurnalą, o ne į kortelę.

Prisijungus, ryšio kortelėje rodomas mazgo pavadinimas ir programinės įrangos versija, signalo stiprumas per Bluetooth ir LoRa modemo nustatymas bei regionas, pavyzdžiui, „Long Range - Fast · United States“. Mazgas su pasirinktiniais modemo nustatymais vietoj nustatymo rodo **Pasirinktinis**. Palieskite nustatymo eilutę, kad atvertumėte LoRa ekraną.

Jei mazgas dar nepasirinktas, ryšio kortelėje rašoma **Įrenginys nepasirinktas**. Sritis be ką rodyti nurodo tai po antraštės su patarimu:

| Sritis | Ką rodo |
|---|---|
| Bluetooth | **Bluetooth įrenginių nerasta** ir „Įsitikinkite, kad esate įrenginio ryšio zonoje.“ Paiešką pradėkite iš antraštės. |
| Tinklas | **Tinklo įrenginių nerasta** ir „Įsitikinkite, kad esate prisijungę prie to paties tinklo kaip įrenginys.“ Rodoma tik tada, kai nieko nerasta ir **Naujausi tinklo įrenginiai** sąrašas tuščias. Žemiau lieka **Pridėti įrenginį rankiniu būdu…**. |
| USB | **USB įrenginių nerasta** ir „Prijunkite įrenginį USB duomenų kabeliu, kad naudotumėte nuoseklųjį ryšį.“ Naršyklėje – **Nuoseklių įrenginių nepridėta**, nukreipiant į **Pridėti nuoseklų įrenginį…**. |

### Bluetooth trikčių šalinimas

- **Mazgas nerastas:** išjunkite Bluetooth ir vėl įjunkite. Android 11 ir senesnėse versijose patikrinkite, ar įjungtos sistemos vietos paslaugos. Be jų šios versijos nepateikia paieškos rezultatų.
- **Bluetooth paieškos pradėti nepavyko:** bandykite dar kartą, o jei kartojasi – išjunkite ir įjunkite Bluetooth.
- **Ryšys nutrūksta:** priartėkite prie mazgo; patikrinkite trukdžius.
- **Susiejimas nepavyko arba nebuvo baigtas:** patikrinkite, ar suteiktas leidimas **Netoliese esantys įrenginiai**, tada susiekite dar kartą.
- **Susiejimas atmestas:** Android Bluetooth nustatymuose pamirškite įrenginį ir bandykite iš naujo.
- **Nepavyko užmegzti stabilaus ryšio po kelių bandymų:** programa nustojo bandyti po trijų nepavykusių rankos paspaudimų. Mazgas, kuris čia nuolat nepavyksta, paprastai genda prisijungiant iš naujo. Išjunkite ir vėl įjunkite mazgo maitinimą, tada skirtuke **Prisijungti** jį palieskite, kad pradėtumėte naują bandymą.

## USB nuoseklusis ryšys

USB ryšys yra laidinė alternatyva, naudinga kompiuteriui arba kai Bluetooth nepasiekiamas.

### Nustatymas

1. Prijunkite mazgą prie telefono USB duomenų kabeliu. Kabeliai, skirti tik įkrovimui, neturi duomenų laidų, todėl mazgas su tokiu kabeliu sąraše niekada nepasirodo.
2. Programa paprašo USB leidimo. Palieskite **Leisti**.
3. Ryšys užmezgamas automatiškai.

> ℹ️ **Pastaba:** USB ryšiui Android įrenginiuose reikia OTG palaikymo.

### USB trikčių šalinimas

- **USB leidimas atmestas:** atjunkite mazgą ir vėl prijunkite. Prisijungiant iš naujo Android paklaus dar kartą.
- **Sąraše nėra mazgo:** patikrinkite, ar kabelis perduoda duomenis, o ne tik maitinimą, ir ar telefonas palaiko OTG.

## TCP/IP (tinklas)

Kai kurie mesh mazgai palaiko Wi-Fi/Ethernet ryšį, leidžiantį TCP pagrindu veikiančius ryšius per jūsų vietinį tinklą. Pirmiausia prijunkite mazgą prie tinklo. Prisijunkite prie jo per Bluetooth arba USB, atverkite **Nustatymai → Įrenginio konfigūracija → Tinklas**, o skiltyje **Wi-Fi parinktys** įjunkite **WiFi įjungtas** ir įveskite **SSID** bei **Slaptažodis**. Tinklo ekranas rodomas tik mazgams, kurių techninė įranga palaiko Wi-Fi arba Ethernet. Kai mazgas gauna adresą, grįžkite ir prisijunkite prie jo per tinklą.

### Prisijungimas per tinklą

1. Įsitikinkite, kad mazgas yra tame pačiame vietiniame tinkle kaip jūsų telefonas arba kompiuteris.
2. Skirtuke **Prisijungti** perdavimo pasirinkiklyje pasirinkite **Tinklas**.
3. Mazgą pasirinkite vienu iš dviejų būdų:
   - **Ieškoti tinklo įrenginių**: įjunkite, kad automatiškai rastumėte mazgus, skelbiančius save vietiniame tinkle (mDNS / `_meshtastic._tcp`). Rasti įrenginiai atsiranda sąraše; palieskite vieną, kad prisijungtumėte.
   - **Pridėti įrenginį rankiniu būdu…**: įveskite mazgo IP adresą (arba pagrindinį kompiuterį) ir prievadą (numatytasis: `4403`), arba `ws://` ar `wss://` URL, kad pasiektumėte per WebSocket (žr. žemiau).
4. Anksčiau naudoti tinklo adresai įsimenami skiltyje **Naujausi tinklo įrenginiai**, kad būtų galima prisijungti iš naujo (palaikykite, kad pašalintumėte vieną).

### WebSocket

Mazgas, kurio programinė įranga teikia WebSocket telefono API, atsako adresu `/api/v1/ws`. Išleista programinė įranga to dar nepalaiko. Įveskite jo adresą kaip URL, pavyzdžiui, `ws://192.168.1.50` arba `wss://meshtastic.local:9443`. Kelias pagal nutylėjimą yra `/api/v1/ws`, o prievadas įrašomas URL, todėl prievado laukas nenaudojamas. Mazgai naudoja savarankiškai pasirašytą sertifikatą, kuriuo programa nepasitiki, todėl Android ir kompiuteryje jungiekitės su `ws://`.

Jei mazgas `/api/v1/ws` nieko neteikia, programa praneša, kad jo programinė įranga dar nepalaiko WebSocket ryšių, ir kad reikia atnaujinti programinę įrangą arba prisijungti per TCP. Jei jis atmeta ryšį dėl kitos priežasties arba adresas turi kitą kelią, programa nurodo patikrinti, ar kelias yra `/api/v1/ws` ir ar mazgo programinėje įrangoje yra WebSocket API. Programa atsisako WebSocket adreso prievade `4403` – mazgo TCP API – ir adreso, kurio schema netinka prievadui: `ws://` prievaduose `443` arba `9443`, kuriuose programinė įranga teikia TLS. Adresai, kurie skiriasi tik schemos ar pagrindinio kompiuterio raidžių dydžiu arba numatytuoju prievadu (`80` `ws://` atveju, `443` `wss://` atveju), yra tas pats įrenginys.

Tinklo aptikimas naudoja mDNS, kuris veikia tik tada, kai telefonas ir mazgas yra tame pačiame tinklo segmente. Jei telefonas visai nėra prijungtas prie Wi-Fi, programa įspėja, kad tinklo paieška gali nieko nerasti. Android 17 ir naujesnėse versijose programai reikia **Vietinio tinklo leidimo**, kad pasiektų mazgą jūsų Wi-Fi tinkle – ne tik kad jį rastų, todėl adreso įvedimas rankiniu būdu neapeina atmesto leidimo. Suteikite jį iš kortelės Tinklo srityje arba iš skilties **Leidimai** **Nustatymuose**. Mazgui viešu adresu arba pasiekiamam per VPN leidimo nereikia.

### Kada naudoti TCP

- Mazgas yra tame pačiame vietiniame tinkle
- Bandymas su simuliuotu mazgu
- Aplinkos, kuriose Bluetooth turi trikdžių

### Wi-Fi paruošimas mPWRD-OS

**Nustatymai → Wi-Fi paruošimas mPWRD-OS** yra atskiras, siauresnis įrankis. Jis per Bluetooth siunčia Wi-Fi prisijungimo duomenis tik **mPWRD-OS** įrenginiams, naudodamas jų pačių protokolą. Jis nekonfigūruoja Wi-Fi įprastame mesh mazge. Jis pasiekiamas Android, darbalaukyje ir naršyklėje.

1. Atverkite ekraną ir palaukite, kol programa ieškos per Bluetooth, tada sąraše palieskite savo įrenginį. Kiekvienoje eilutėje rodomas įrenginio pavadinimas ir signalo stiprumas, o jei platforma jį pateikia – ir Bluetooth adresas (Android ir darbalaukyje Linux sistemoje). macOS, iOS ir naršyklėje platforma adresą slepia, todėl rinkitės pagal pavadinimą. Jei įrenginio sąraše nėra, palieskite **Ieškoti iš naujo**. Naršyklėje **Pasirinkti įrenginį** atveria naršyklės pačios sąrašą.
2. Nuoroda, kuri įrenginį nurodo adresu, pirmiausia parodo tą adresą ir mygtukus **Prisijungti** bei **Atšaukti**. Palyginkite adresą su įrenginio adresu, tada palieskite **Prisijungti**. Jei platforma adresų nepateikia, nuoroda negali būti naudojama: ekrane tai nurodoma, o įrenginį pasirenkate patys.
3. Palieskite **Ieškoti tinklų**, tada pasirinkite tinklą iš **Prieinami tinklai** arba įjunkite **Paslėptas tinklas** ir įrašykite pavadinimą į **Tinklo pavadinimas (SSID)**.
4. Įveskite **Slaptažodis** ir palieskite **Taikyti**.
Kai įrenginys prisijungia prie tinklo, ekrane rodoma **Įrenginys prisijungtas** su jo **IP adresu** (**IP nepasiekiamas**, jei jis jo nepateikė), ir kortelė **Baikite įrenginio sąranką** su numatytuoju prisijungimu bei mygtuku **Atverti SSH klientą**. Prisijunkite per SSH, kad pakeistumėte numatytąjį naudotojo vardą ir slaptažodį.

Jei paieška praneša **Tinklų nerasta** arba visai nepavyksta, priartinkite telefoną prie įrenginio ir ieškokite dar kartą. Jei pasirodo **Nepavyko pritaikyti Wi-Fi konfigūracijos**, patikrinkite slaptažodį ir bandykite dar kartą.

## Po pirmo prisijungimo

Būti prisijungus nereiškia, kad galite siųsti.

Mazgas iš gamyklos neturi nustatyto LoRa regiono ir neperduoda, kol jo nenustatysite. Kai pirmą kartą prisijungiate prie tokio mazgo, programa atveria vedamą sąranką, o skirtuke **Prisijungti** rodoma kortelė **Nustatykite savo regioną**, kuri ją vėl atveria. Sąranka prasideda įvadu (**Toliau** arba **Ne dabar**, kad išeitumėte), ir prieš santrauką jus veda per keturis pasirinkimus:

1. **Regionas.** Sąraše ieškokite regiono, kuriame esate. Programa siūlo tą, kuris atitinka jūsų kalbos ir regiono nustatymus; patvirtinkite arba pasirinkite kitą. **Toliau** lieka neaktyvus, kol nepasirenkamas regionas.
2. **Nustatymas (preset).** Modemo nustatymas lemia mesh nuotolį ir greitį, o visi tinkle naudoja tą patį. **Išsaugoti** įrašo regioną ir nustatymą kartu. Programinėje įrangoje senesnėje nei 2.8 mazgas po išsaugojimo paleidžiamas iš naujo, o sąranka tęsiasi, kai jis vėl prisijungia.
3. **Vardas.** Įveskite vardus, kuriuos kiti mato savo mazgų sąrašuose ir žemėlapiuose. Programinėje įrangoje, kuri tai siūlo, puslapyje taip pat yra **Būsenos pranešimas**. **Išsaugoti** įrašo vardus, o **Praleisti** eina toliau neišsaugojus. Licencijuoti operatoriai šį puslapį praleidžia.
4. **Netoliese esantys mesh tinklai.** Mazge su [Mesh signalo](discovery#mesh-signalas) moduliu įjunkite **Klausytis signalų**, kad gautumėte kvietimus iš netoliese esančių mesh tinklų, tada palieskite **Prisijungti** arba **Pridėti kanalą** pasirinktame, apie kurį girdėjote.

Sąranka rašo tik į mazgą, prie kurio esate prisijungę, ir tik tol, kol tas ryšys išlieka. Jei sąranką uždarote, programa jos tam mazgui savaime nebeatidaro. Kai regionas nustatytas, kortelė neberodoma. **Nustatymų** ekrane yra eilutė jūsų mazgui, kuri rodo **Nustatyti įrenginį**, kol regionas nenustatytas, ir **Redaguoti įrenginio nustatymus** po to.

Kai regionas nustatytas, skirtukas taip pat įspėja, jei mazgas tik priima: kortelė **Perdavimas išjungtas**, kurioje rašoma „Šis įrenginys gali priimti, bet nieko nesiųs per LoRa.“ Palieskite ją, kad atvertumėte LoRa ekraną ir vėl įjungtumėte **Perdavimas įjungtas**. Nenustatytas regionas jau stabdo mazgo perdavimą, todėl programa pirmiausia nurodo tai ir sulaiko perdavimo kortelę, kol nenustatysite regiono.

Šios kortelės rodomos tik mazgui, prie kurio esate prisijungę, kai jis nėra valdomame režime ir jo nustatymai gali būti keičiami.

Daugiau informacijos rasite [Nustatymai — įrenginys ir naudotojas](settings-radio-user#lora-konfigūracija).

### Skaidrusis režimas

Mazgas skaidriame režime yra įrenginys kitai programai, pavyzdžiui, meshtasticd. Jis perduoda neapdorotus LoRa kadrus tai programai ir nieko daugiau nedaro, todėl žinutės, pozicijos, mazgų atnaujinimai ir nuotolinis administravimas iš programos neveikia.

Kai prisijungiate prie mazgo, kuriame įjungtas skaidrusis režimas, programa parodo pranešimą su dviem pasirinkimais:

- **Išjungti** panaikina skaidrųjį režimą ir palieka visus kitus LoRa nustatymus kaip buvo. Tai sustabdo bet kurį šeimininką, kuris mazgą naudoja kaip savo įrenginį. Programa praneša apie sėkmę, kai mazgas patvirtina, kad nustatymas išjungtas. Jei mazgas vis dar praneša, kad jis įjungtas, arba neatsako, pranešime tai sakoma ir siūloma **Bandyti dar kartą**.
- **Palikti įjungtą** uždaro pranešimą. Kortelė **Skaidrusis režimas įjungtas** lieka skirtuke **Ryšiai** visam ryšiui; palieskite ją, kad pranešimas vėl atsidarytų. Pranešimas grįžta ir kitą kartą prisijungus prie mazgo.

Kol skaidrusis režimas įjungtas, žinučių rašymo laukas pakeičiamas eilute, kad siuntimas išjungtas, o pakartotinis siuntimas ar reakcija atmetami su ta pačia priežastimi. Atsakymas, įrašytas į žinutės pranešimą, taip pat atmetamas, ir pranešimas nurodo kodėl.

Nustatymą galite pakeisti ir **Nustatymai → LoRa** skiltyje **Išplėstiniai**, mazgui, prie kurio esate prisijungę. Išjungimas ten patvirtinamas taip pat: pranešimas perskaito nustatymą ir praneša rezultatą. Įjungimas taip pat patvirtinamas: įrašymas baigiasi, kai mazgas praneša, kad skaidrusis režimas įjungtas. Programinė įranga, kuri skaidraus režimo nepalaiko, nustatymą ignoruoja, ir įrašymas tai pasako.

Pakeitus kanalus iš nuorodos ar QR kodo arba importavus konfigūracijos failą, skaidrusis režimas mazge lieka toks pat.

## Adaptyvūs pranešimai

Android 16 ir naujesnėse versijose **Nustatymuose** yra eilutė **Adaptyvūs pranešimai** tiesiai virš informacijos skilties (šalia programos pranešimų valdymo). Ji įdeda vieną jūsų pasirinktą dalyką į būsenos juostą ir tarnybos pranešimą:

- **Mesh būsena:** viskas apie jūsų mazgą – ryšys, kiek mazgų prisijungę, neskaitytos žinutės, akumuliatorius, veikimo laikas, kanalo apkrova ir eterio laikas, srautas (išsiųsta, gauta, blogos, dublikatai, perduota), triukšmo lygis ir techninės įrangos apkrova: procesorius (CPU), RAM, flash, PSRAM ir Wi-Fi signalo stiprumas (ką tik mazgas praneša). Būsenos juostoje rodomi prisijungę mazgai, pavyzdžiui, `5/12`.
- **Sekti mazgą:** pasirinkto mazgo akumuliatorius, signalas, vaidmuo, kanalo apkrova ir eterio laikas, srautas ir procesoriaus bei atminties apkrova (ką tas mazgas paskutinį kartą siuntė), kada jis paskutinį kartą buvo girdimas, jo šuoliai ir atstumas nuo jūsų mazgo. Būsenos juostoje rodomas jo akumuliatorius arba tai, kiek laiko praėjo nuo paskutinio girdėjimo, jei jis akumuliatoriaus neteikia. Mazgą pasirinkite iš sąrašo: pirmiausia mėgstami, tada neseniai girdėti, arba ieškokite pagal vardą.

Palieskite eilutę, kad paleistumėte vieną, persijungtumėte į kitą arba sustabdytumėte. Vienu metu veikia tik vienas, o jis išjungtas, kol nepradėsite. Mazgo duomenyse **Sekti adaptyviuose pranešimuose** paleidžia to mazgo sekimą tiesiogiai.

Kol vienas veikia, eilutėje rašoma, ką jis rodo, ir yra mygtukas **Stabdyti**, o pats tarnybos pranešimas turi veiksmą **Stabdyti adaptyvius pranešimus**. Bet kuris iš jų sustabdo jį ir palieka įrenginį prijungtą; pranešimas grįžta prie įprastos ryšio būsenos ir mesh statistikos.

Nutrūkus ryšiui, jis veikia toliau ir rodo ryšio būseną, kol mazgas grįžta. Atsijungus, perjungus mazgus arba ištrynus ar ignoravus sekamą mazgą, jis sustoja. Jei eilutėje rašoma, kad programai adaptyvūs pranešimai išjungti, Android rodo jį kaip įprastą pranešimą, kol neleisite jų sistemos nustatymuose.

## Perjungimo elgsena

Programa prisijungia iš naujo prie paskutinio pasirinkto mazgo paleidimo metu. Perdavimo būdą galite keisti bet kada skirtuke **Prisijungti**.

Mazgas teikia vieną WebSocket ryšį vienu metu. Kai kita programa jį perima („Kita programa perėmė šio įrenginio WebSocket ryšį“), arba mazgas jį uždaro dėl per didelės žinutės, programa pati neprisijungia iš naujo, net kai tinklas grįžta. Norėdami jį atgauti, prisijunkite iš naujo skirtuke **Prisijungti**.

Norėdami atsijungti, skirtuke **Prisijungti** palieskite atjungimo mygtuką:

![Atsijungimas nuo mazgo](../../assets/screenshots/connections_disconnect.png)

## Greitųjų nustatymų plytelė

Android sistemoje galite pridėti **MT_SW_APP** plytelę prie greitųjų nustatymų: nutempkite pranešimų skydelį, palieskite redagavimo (pieštuko) mygtuką ir nutempkite plytelę į vietą.

- **Prijungta** – plytelė įjungta ir rodo jūsų mazgo trumpą pavadinimą. Palieskite ją, kad atsijungtumėte, kaip ir atjungimo mygtukas skirtuke **Prisijungti**.
- **Jungiamasi** – plytelė įjungta ir rodo „Jungiamasi“. Palieskite, kad atšauktumėte.
- **Atjungta** arba **Įrenginys miega** – plytelė išjungta. Palieskite, kad prisijungtumėte prie paskutinio pasirinkto mazgo.
- **Įrenginys nepasirinktas** – palieskite plytelę, kad atvertumėte skirtuką **Prisijungti** ir pasirinktumėte mazgą.

Atsijungus pamirštamas pasirinktas mazgas, todėl po atjungimo plytelė atveria skirtuką **Prisijungti**. Jei Android neleidžia programai prisijungti fone, plytelė vietoj to atveria programą, o ryšys prasideda nuo ten. Užrakintame telefone plytelė pirmiausia paprašo atrakinti.

## Ryšiai darbalaukyje

Darbalaukyje (Linux/macOS/Windows) programa palaiko:
- **Bluetooth (BLE)** – per Kable biblioteką; veikia macOS, Linux ir Windows sistemose
- **USB nuoseklusis** – pagrindinis laidinis ryšio būdas
- **TCP/IP** – tinklu prijungtiems mazgams arba [WebSocket](#websocket) su `ws://` URL

Platformai būdingą informaciją ir sparčiuosius klavišus rasite [Darbalaukio programa](desktop) puslapyje.

## Ryšiai naršyklėje

Žiniatinklio programa pasiekia įrenginį per naršyklės pačios Bluetooth ir nuoseklias sąsajas bei per [WebSocket](#websocket) tinkle, todėl tai, ką ji siūlo, priklauso nuo naršyklės:

| Perdavimas | Veikia |
|---|---|
| Bluetooth | Chrome, Edge ir Opera Windows, macOS, ChromeOS ir Android sistemose. Chrome Linux sistemoje reikia `chrome://flags/#enable-experimental-web-platform-features`. |
| USB nuoseklusis | Chrome, Edge ir Opera kompiuteryje. |
| Tinklas | Visose naršyklėse, mazgui, kuris teikia WebSocket telefono API. Naršyklė negali atidaryti TCP ryšio prievade `4403`. |

Pasirinkiklyje rodomi tik tie perdavimo būdai, kuriuos turi ši naršyklė, o kortelė nurodo, ko trūksta ir kurios naršyklės tai turi. Firefox ir Safari neturi nei Bluetooth, nei nuoseklaus ryšio, todėl siūlo tik **Tinklas**.

- **Bluetooth:** **Ieškoti Bluetooth įrenginių** atveria naršyklės įrenginių rinkiklį. Pasirinkus mazgą ten, tai ir yra pasirinkimas, o programa iš karto prisijungia. Mazgui, kuriam reikia susiejimo, sistema paklaus PIN kodo – to, kuris rodomas mazgo ekrane, arba jo fiksuoto PIN kodo.
- **USB nuoseklusis:** naršyklė rodo tik prievadus, kuriuos šiai svetainei leidote naudoti, todėl prijungtas mazgas pats nepasirodo. **Pridėti nuoseklų įrenginį…** atveria naršyklės prievadų rinkiklį, filtruotą pagal USB nuoseklaus ryšio lustus ir plokštes, kurias naudoja mesh mazgai, ir prisijungia prie jūsų pasirinkto prievado. **Rodyti visus nuoseklius prievadus…** atveria jį be filtro. Žinoma plokštė rodoma pagal pavadinimą, pavyzdžiui, RAK4631, o kiti prievadai – pagal lustą arba USB ID.
- **Tinklas:** **Pridėti įrenginį rankiniu būdu…** priima `ws://` arba `wss://` URL arba pliką pagrindinį kompiuterį. Pliko pagrindinio kompiuterio prievade `443` arba `9443`, kuriuose programinė įranga teikia TLS, jungiamasi su `wss://`, o prievade `80` – su `ws://`; bet kuriame kitame prievade naudojamas `wss://`, jei pats puslapis atidarytas per `https://`, o kitu atveju `ws://`. Mesh tinkle su meshtasticd naudokite prievadą `9443`: jo paprastas `HTTPPort` klauso tik pačiame mazge, nebent nustatytas `HTTPBindAll`. IPv6 adresas rašomas laužtiniuose skliaustuose, pavyzdžiui, `[fd00::1]`. Naršyklėje tinklo paieškos nėra. `wss://` adresui pirmiausia reikia priimti mazgo sertifikatą: atidarykite skirtuke `https://` ir mazgo adresą bei prievadą, pavyzdžiui, `https://192.168.1.50:9443`, ir priimkite įspėjimą. Chrome pirmą kartą, kai per `https://` atidarytas puslapis pasiekia mazgą, paklausia leidimo naudoti vietinį tinklą; kai kurios naršyklės blokuoja `ws://` adresą iš tokio puslapio, todėl ten naudokite `wss://`. Naršyklė nepraneša puslapiui, kodėl WebSocket nepavyko, todėl programos pranešime išvardijami dalykai, kuriuos reikia patikrinti tam adresui, kurį ji bandė.

## Susijusios temos

- [Pradžia](onboarding) – pirmo paleidimo sąranka ir leidimai
- [Nustatymai — įrenginys ir naudotojas](settings-radio-user) — Bluetooth, regiono ir tinklo konfigūracija
- [Žinutės ir kanalai](messages-and-channels) — išsiųskite pirmą žinutę, kai mazgas prijungtas
- [Mazgai](nodes) — pamatykite, kas dar yra jūsų mesh tinkle
- [Darbalaukio programa](desktop) — su darbalaukiu susijusios ryšio detalės
- [Palaikomi įrenginiai](https://meshtastic.org/docs/hardware/devices) — visų suderinamų mazgų sąrašas meshtastic.org svetainėje
