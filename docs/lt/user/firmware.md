---
title: Programinės įrangos atnaujinimai
parent: Naudotojo vadovas
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Programinės įrangos atnaujinimai

Atnaujinkite savo mesh mazgo programinę įrangą naujausia versija, kad gautumėte naujų funkcijų, klaidų pataisymų ir saugumo patobulinimų.

## Atnaujinimų tikrinimas

1. Atverkite prijungto mazgo **Nustatymus** ir skiltyje **Išplėstiniai** palieskite **Programinės įrangos atnaujinimas**. Ši eilutė rodoma tik mazgams, kurie palaiko atnaujinimą per orą (OTA).
2. Ekranas atsidaro su jūsų įrenginio kortele: jo paveikslėliu ir pavadinimu, programine įranga, kuri jame veikia, ir tuo, kaip pasirinkta versija lyginasi: **Atnaujinta**, **Versija X yra prieinama** arba **Versija X senesnė nei ši programinė įranga**, kai jos įdiegimas grąžintų įrenginį į senesnę versiją. **Išplėstiniai** kortelėje rodo PlatformIO tikslą ir architektūrą, pagalbai.
3. Po kortele pasirinkite leidimo kanalą. Pasirinktos versijos pastabos yra po mygtuku **Atnaujinti**. Naujesnė versija iškart yra viršuje ir pasirinkta pagal numatymą, taip pat ir MT_SW_FIRMWARE, o naujos leidimo plokštės sąraše atsiranda neatnaujinus programėlės.

![Įrenginio kortelė su prieinamu atnaujinimu](../../assets/screenshots/firmware_radio_card.png)

Programa taip pat praneša, kai prijungtas mazgas atsilieka nuo naujausios stabilios versijos. Skirtuke **Prisijungti** rodoma kortelė **Yra programinės įrangos atnaujinimas**, nurodanti įdiegtą ir stabilią versijas, o pranešimas nurodo tą patį vieną kartą kiekvienam mazgui ir leidimui. Jo mygtukas rodo **Atnaujinti**, kai programa gali atnaujinti mazgą dabartiniu ryšiu, ir atveria Programinės įrangos atnaujinimo ekraną su pasirinkta stabilia versija. Jis rodo **Atverti MT_SW_APP Flasher**, kai programa to negali.

## Atnaujinimo būdai

Programinės įrangos atnaujinimo ekranas parenka būdą pagal tai, kaip mazgas prijungtas. Jo mygtuke **Atnaujinti** yra būdo piktograma: Bluetooth, Wi-Fi arba USB.

| Ryšys | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Tinklas | — | Wi-Fi OTA | — |
| USB | USB failų perdavimas | — | USB failų perdavimas |

Kur lentelėje nėra būdo, ekrane rašoma, kad šiuo ryšiu programinės įrangos atnaujinti negalima. Prisijunkite kitu būdu arba naudokite [Web Flasher](https://flasher.meshtastic.org).

### OTA (per orą) per Bluetooth

Dažniausias atnaujinimo būdas Android naudotojams:

> ⚠️ **Įspėjimas:** nutraukus programinės įrangos atnaujinimą, mazgas gali nebepasileisti. Laikykite telefoną ar kompiuterį šalia ir abu įrenginius įjungtus, kol atnaujinimas baigsis.

1. Įsitikinkite, kad mazgas prijungtas per Bluetooth.
2. Eikite į Programinės įrangos atnaujinimo ekraną.
3. Pasirinkite **Stabili**, **Alpha**, **Naktinė** arba **Vietinis failas**, tada pasirinkite norimą programinės įrangos versiją.
4. Patikrinkite sąrašą **Prieš atnaujindami įsitikinkite, kad:** virš mygtuko: įrenginys įkrautas arba prijungtas prie maitinimo, jūsų telefonas ar kompiuteris lieka šalia jo, o programa lieka atidaryta, kol atnaujinimas baigsis. Per Wi-Fi antroji eilutė sako „jūsų telefonas ar kompiuteris ir įrenginys lieka tame pačiame tinkle“, o per USB – „kabelis lieka prijungtas“.
5. Palieskite **Atnaujinti**. Atnaujinimas prasideda iš karto. Įjungus **Trinti įrenginį atnaujinant**, pirmiausia klausiama **Trinti ir atnaujinti?**. Pasirinkus **Vietinis failas**, mygtukas rodo **Pasirinkti vietinį failą** ir atveria failų naršyklę.
6. Palaukite, kol atnaujinimas baigsis. Ekrane nurodomas dabartinis žingsnis: **Ruošiamas jūsų įrenginys**, tada **Siunčiama programinė įranga**, o paskui **Paleidžiamas jūsų įrenginys iš naujo**. Kol programa bendrauja su įrenginiu, **Išsamiau** rodo, ką ji daro tuo metu.

![Kontrolinis sąrašas virš mygtuko Atnaujinti](../../assets/screenshots/firmware_checklist.png)

![Programinės įrangos siuntimas su perdavimo eiga](../../assets/screenshots/firmware_sending.png)

Kol atnaujinimas atsisiunčia, apdoroja, įkelia arba tikrina, ekranas lieka įjungtas. Atnaujinimo metu, įskaitant bootloader peržiūrą, Android atgal mygtukas arba gestas ir rodyklė viršutinėje juostoje klausia **Sustabdyti atnaujinimą?** su **Sustabdyti** ir **Tęsti**. Mazgas, kuris atnaujinimo viduryje, lieka atnaujinimo režime, kol jį baigsite arba atkursite. Taip pat galite paliesti **Žaisti Chirpy Hop**, kad paleistumėte trumpą bėgimo žaidimą: palieskite, kad šoktumėte, perbraukite žemyn, kad tupėtumėte. Atnaujinimo eiga lieka matoma virš žaidimo, o grįžimas mygtuku atgal vėl atveria atnaujinimo ekraną. Kai atnaujinimas baigiasi arba nepavyksta, žaidimas sustoja ir siūlo **Grįžti prie atnaujinimo**. Jūsų geriausias rezultatas išsaugomas šiame įrenginyje.

![Programinė įranga tikrina, ar yra atnaujinimų](../../assets/screenshots/firmware_checking.png)

Kai kurios plokštės parduodamos su bootloader, kuris negali priimti atnaujinimo per Bluetooth. Tokioms plokštėms ekranas prieš pradedant rodo įspėjimo kortelę, o kur yra, – užuominą apie plokštę. **Daugiau nerodyti šiam įrenginiui** paslepia ją tam mazgui. Kai standartinis nRF bootloader riboja įkėlimo greitį, ekranas tai nurodo įkėlimo metu ir dar kartą sėkmės ekrane, su nuoroda į Meshtastic nRF52 Bootloader, kuris Bluetooth atnaujinimus padaro kur kas greitesnius.

#### Trinti įrenginį atnaujinant

Kai programa tai siūlo, virš atnaujinimo mygtuko rodomas jungiklis **Trinti įrenginį atnaujinant**. Tai pasirinkimas kiekvienam atnaujinimui atskirai ir jis niekada neįsimenamas.

| Būdas | Ką daro trynimas |
|---|---|
| BLE / Wi-Fi OTA | Atstato įrenginį į gamyklinius nustatymus, kai atnaujinimas patvirtinamas. Pašalinami visi nustatymai ir Bluetooth susiejimas. |
| USB | Visiškai išvalo įrenginio flash atmintį, tada įdiegia pasirinktą programinę įrangą iš naujo. |

Jis nesiūlomas vietiniam programinės įrangos failui arba atkūrimo atnaujinimo metu; USB trynimas vykdo toliau nurodytą priežiūros seką (Android ir darbalaukyje). Per USB jis siūlomas tik nRF52 ir RP2040 mazgams, o kai programa negali vieno saugiai ištrinti, jungiklis rodomas išjungtas su priežastimi. Po to įrenginį reikia vėl sukonfigūruoti – ir susieti.

### Nežinoma įranga: rūšies pasirinkimas

Kai programa negali nustatyti, kokia yra įranga (pagaminta pačių plokštė / PRIVATE_HW, arba prievadas ar įrenginys pasirinktas be ryšio), atnaujinimo ekrane rodomi mygtukai **ESP32**, **nRF52** ir **RP2040**. Pasirinkimas nulemia, kuris diegimo įrankis naudojamas; tada pasirenkate savo failą. Rūšis, kurios negalima įkelti esamu ryšiu, yra pilkinama. Visos versijos (kabeliu, kur sistema tai palaiko). Be ryšio mygtukai rodomi tik pasirinkus **Nėra sąraše (pačių kurtas arba kitas)** modelių sąrašo pabaigoje. Klausimas ir šis įrašas rodomi tik su vietiniu failu, nes tokiai plokštei nėra ko atsisiųsti.

### ESP32 per Bluetooth be ryšio su programa

Veikiantį ESP32, kuris nėra prijungtas prie programos, galima pasirinkti Bluetooth įrenginių sąraše (skirtukas „Kitas įrenginys“), nurodyti jo modelį ir įrašyti su failu. Programa tada tiesiogiai siunčia įrenginiui OTA režimo komandą ir failą įrašo per Bluetooth.

Tai veikia tik tada, jei įrenginys jau turi OTA skaidinį (tai priklauso nuo to, kaip jis buvo įdiegtas; programa to pakeisti negali). Be jo įrenginys atsisako, ir nieko nepakeičiama. Tai taip pat neveikia įrenginyje, kuriame įjungtas valdomas režimas. Jei OTA skaidinio nėra, prijunkite įrenginį kabeliu ir atlikite pilną diegimą programoje (gamyklinis / pilnas failas, taip pat jūsų paties pilnas failas iš mūsų platinimo). Pilnas diegimas ištrina nustatymus, kanalus ir raktus, todėl pirmiausia išsaugokite duomenų atsarginę kopiją. Po jo OTA skaidinys atsiranda.

### OTA per Wi-Fi (tinklu prijungtas ESP32)

Kai ESP32 mazgas prijungtas per tinklą, o ne per Bluetooth, programa siūlo **Wi-Fi OTA**, kuris tą patį atnaujinimą perduoda per TCP:

1. Prisijunkite prie mazgo per tinklą (žr. [Ryšiai](connections)).
2. Atverkite Programinės įrangos atnaujinimo ekraną ir pasirinkite versiją.
3. Palieskite **Atnaujinti**. Per visą perdavimą laikykite mazgą ir savo telefoną ar kompiuterį tame pačiame tinkle.

Wi-Fi OTA įdiegia ESP32 programos vaizdą – `.bin` failą, o ne `.uf2`, kurį naudoja USB atnaujinimas. Programa jums parenka tinkamą failą iš leidimo.

#### Pirmą kartą ESP32 su MT_SW programine įranga: pilnas failas (`-full.bin`)

Atnaujinimas per orą (OTA) iš šios programos ESP32 veikia tik tada, kai vieną kartą įrašėte specialų pilną failą (`-full.bin`).

- Įrašykite tą failą iš tinklalapio: originaliu žiniatinklio įrašymo įrankiu arba kitu. Įrašyti iš šios programos nepavyks.
- **Įspėjimas:** failas ištrina visus įrenginio nustatymus. Pirmiausia padarykite nustatymų atsarginę kopiją, tada įrašykite failą, tada atkurkite nustatymus.
- Po to kiekvienas kitas atnaujinimas per Wi-Fi iš šios programos veikia.
- Jei jau įrašėte originalią programinę įrangą žiniatinklio įrašymo įrankiu ir naudojote trynimo parinktį, tai jau padengta ir galite atnaujinti iš karto.
- Jei jūsų įrenginiui reikia `-full.bin`, paklauskite MT_SW komandos ir pasakykite, kokią įrangą turite.

Ta pati informacija rodoma Programinės įrangos atnaujinimo ekrane, kai ESP32 pasirenkate **Vietinis failas**.

### ESP32 per USB (Android ir darbalaukis)

**Pasirinkimas ir įrankiai:** „Programinės įrangos atnaujinimas“ arba „Pilnas diegimas“; išplėstiniai nustatymai slepiasi po krumpliaračiu.

**ESP32 įrankiai (Android ir darbalaukis).** Automatinė nustatymų atsarginė kopija prieš įrašant (galima išjungti), patikrinimas, ar failas telpa skaidinyje, pilna atminties atsarginė kopija į failą, lusto informacija ir nuoseklusis monitorius. Ant įrenginio neišbandyta. Atsarginėse kopijose yra įrenginio raktai, jų neplatinkite.

**Papildomos ESP32 USB parinktys.** Po ESP32 krumpliaračiu: suspaustas įkėlimas (pagal numatytuosius įjungtas), greitis iki 921600, paruošti adresai papildomiems failams ir atminties trynimas su patvirtinimu. Flash dydis nuskaitomas iš lusto. Ant įrenginio neišbandyta.

**Švarus diegimas iš leidimo per USB.** Įjungus pilną diegimą, programa pati atsisiunčia įrenginio .factory.bin. Ant įrenginio neišbandyta.

Prijunkite įrenginį kabeliu ir prisijunkite prie jo per USB. Paprastas programos failas įrašo tik programą. Gamykliniams ir pilniems failams reikia „Pilno diegimo“. Išplėstiniame režime galima nurodyti adresą, daugiau failų, atminties trynimą (tik pilnam diegimui) ir greitesnį įrašymą. iPhone/iPad to neleidžia.

### Atnaujinimas per USB programoje

Kai nRF52 arba RP2040 mazgas prijungtas per **USB/nuoseklųjį** ryšį (o ne per Bluetooth), Programinės įrangos atnaujinimo ekranas siūlo **USB failų perdavimas**. Programa paleidžia įrenginį atnaujinimo režimu, tada rodo **Atnaujinti per USB** kaip sunumeruotus žingsnius: pirmasis, įrenginio perjungimas į atnaujinimo režimą, jau atliktas, o **Pasirinkti diską** prašo įrenginio disko, tada programa įrašo į jį `.uf2` failą. Darbalaukyje šis žingsnis vadinasi **Įrašyti programinę įrangą** ir failą išsaugo per failų naršyklę. Ši parinktis rodoma tik USB/nuoseklaus ryšio atveju. Per Bluetooth jos nėra, o ESP32 mazgams programoje USB atnaujinimo kelio nėra.

![Atnaujinimas per USB kaip sunumeruoti žingsniai, kaip juos rodo darbalaukis](../../assets/screenshots/firmware_usb_steps.png)

Žiniatinklio programa tą patį atnaujinimą atlieka per Web Serial: ji perkrauna mazgą DFU režimu ir išsaugo `.uf2` per naršyklės išsaugojimo langą; ten pasirinkite mazgo DFU diską. Kai naršyklė neturi išsaugojimo lango, failas atsisiunčiamas, o atnaujinimas baigiasi tik tada, kai nukopijuojate jį į tą diską. Tai vienintelis atnaujinimas, kurį siūlo žiniatinklio programa; Bluetooth atnaujinimams ir ESP32 mazgams reikia Android arba darbalaukio programos, arba [Web Flasher](https://flasher.meshtastic.org). Leidimų sąrašas atsisiunčiamas tik svetainėse, kurias leidžia programinės įrangos serveris, todėl savo talpinamą žiniatinklio programos kopiją atnaujinate iš vietinio failo.

Tiekėjo nRF bootloader, pateiktas kaip `.zip` (pvz., RAK WisBlock RAK4631), negalima nukopijuoti į diską. Naudokite programos bootloader atnaujinimą arba įrašykite `.zip` nuosekliu DFU įrankiu, pavyzdžiui, `adafruit-nrfutil`. Bootloader, pateiktas kaip `update-....uf2`, **galima** įdiegti nukopijuojant į diską – būtent taip veikia programos bootloader atnaujinimas. Programa parodo užuominą, kai taikomas tik nuoseklusis kelias.

### Gamyklinis trynimas ir bootloader atnaujinimas

Esant **USB/nuosekliam** ryšiui, nRF52 ir RP2040 įrenginius galima išvalyti kaip atnaujinimo dalį – tai ta pati **Trinti įrenginį atnaujinant** parinktis, aprašyta anksčiau šiame puslapyje. nRF52 įrenginiams papildomai siūloma **Atnaujinti bootloader**, kai plokštei paskelbtas atnaujintas bootloader; RP2040 įrenginiai Adafruit bootloader nenaudoja, todėl jo niekada nemato. Atnaujinimas įdiegia [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) leidimą, nurodytą kortelėje.

Abu veikia Android ir darbalaukyje (darbalaukyje pasirenkate įrenginio disko aplanką). iPhone/iPad jų neturi – kompiuteryje naudokite [Web Flasher](https://flasher.meshtastic.org).

Prieš bet kurį iš jų pasirinkite programinės įrangos versiją: programa paslepia abu, kol neparinkta versija, nes programinė įranga įdiegiama iš naujo, kai įrenginys išvalomas arba įrašomas naujas bootloader.

Ir USB trynimas, ir bootloader atnaujinimas iš eilės įrašo du failus, todėl jūsų prašoma du kartus pasirinkti įrenginio atnaujinimo diską: pirmą kartą trynimo arba bootloader vaizdui, o paskui – programinei įrangai. Kiekvienas etapas rodo savo sunumeruotus žingsnius. Trynimas prasideda, kai tik palieskite **Pasirinkti diską** ir pasirenkate diską; bootloader atnaujinimas pirmiausia rodo įdiegtą ir naujausią versijas, o kol nepaliesite **Įdiegti bootloader**, nieko neįrašoma. **Praleisti** įdiegia programinę įrangą be jo.

Programa perskaito `INFO_UF2.TXT` iš jūsų pasirinkto disko, kad patvirtintų, jog tai tikrai įrenginio atnaujinimo diskas, ir prieš bet ką įrašydama nustatytų plokštę.

Bootloader atnaujinimui programa taip pat perskaito įdiegtą bootloader versiją iš `INFO_UF2.TXT` ir prieš įrašydama parodo ją šalia naujausio leidimo. Kai veikianti programinė įranga nepraneša savo bootloader, įdiegta versija rodoma tik tada, kai įrenginys perkraunamas atnaujinimo režimu. Jei abi sutampa, bootloader paliekamas kaip yra: palieskite **Toliau**, kad programinę įrangą įdiegtumėte iš naujo. Kitu atveju pasirinkite **Įdiegti bootloader**, kad jį įrašytumėte, arba **Praleisti**, kad programinę įrangą įdiegtumėte iš naujo nekeisdami.

![Įdiegtas ir naujausias bootloader prieš įrašant bet ką](../../assets/screenshots/firmware_bootloader_review.png)

nRF52 programa prieš pradėdama turi jau žinoti, kokį Bluetooth steką naudoja jūsų įrenginys, nes bootloader negali perskaityti, kol įrenginys neperkrautas. Jei ji negali patvirtinti steko, ji atsisako trinti ir nukreipia jus į [Web Flasher](https://flasher.meshtastic.org). Web Flasher pasirinkus neteisingą Bluetooth stekas, mazgas gali būti atkuriamas tik su aparatinės įrangos programatoriumi.

Kai diskas jau skaitomas, tai, kaip nRF52 įrenginys išvalomas, priklauso nuo jo bootloader:

- **Naujesni bootloader išvalo patys.** Bootloader, kuris `INFO_UF2.TXT` skelbia gamyklinio trynimo palaikymą (OTAFIX 2.4 ir naujesni), priima vieną, nuo plokštės nepriklausantį trynimo failą. Bootloader pats ištrina jūsų nustatymus, kanalus, raktus ir saugomą mazgų sąrašą, palieka įdiegtą programinę įrangą ir po sekundės ar dviejų grįžta kaip atnaujinimo diskas programinės įrangos failui. Šiame kelyje nėra Bluetooth steko pasirinkimo, kurį galima padaryti neteisingai.
- **Senesniems bootloader reikia trynimo, pritaikyto Bluetooth stekui.** Tokiais atvejais programa įrašo mažą trynimo programą, suderintą su įrenginio Bluetooth stekui, tada ją paleidžia per nuoseklųjį prievadą. Jei diskas praneša kitą nei tikėtasi steką, programa atsisako, o ne spėja.

Kelią pasirenka programa pagal tai, ką praneša diskas; jūs jo nepasirenkate.

Kaip ir per Bluetooth, **Atnaujinti bootloader** klausia, kurį bootloader įdiegti (žr. žemiau), ir ką grąžinti: **jūsų paties .uf2 failą** arba oficialų leidimą, kuris įrašomas tik tada, kai jį pasirenkate, po įspėjimo.

### Bootloader versija ir atnaujinimas per Bluetooth

nRF52 mazgas su programine įranga, kuri praneša savo bootloader versiją, ją rodo veikdamas. Įrenginio kortelėje programinės įrangos ekrane tada rodoma eilutė **Bootloader** su šalia nurodytu naujausiu leidimu, bet kuriuo ryšiu. Kiekvienas bootloader iki 2.6.0 praneša tą pačią reikšmę, todėl jos rodomos kaip **Bootloader: senesnis nei 2.6.0**. Mazgas, kuris versijos nepraneša, eilutės nerodo.

Ekrane **Atnaujinti bootloader** per Bluetooth siūlomas, kai teisingos visos šios sąlygos:

- mazgas prijungtas per Bluetooth

Paspaudus mygtuką pasirenkate, **kurį bootloader** įdiegti:

- **Naujausia versija** (numatytoji). Jei įrenginys jau ją turi, nieko neįrašoma.
- **Kita versija**, įskaitant senesnes, iš leidimų sąrašo, nuskaityto iš interneto; atsisiuntimas tikrinamas pagal kontrolinę sumą.
- **Savas bootloader failas**: `.zip` per Bluetooth, `.uf2` per USB.

Paskutinis atsisiųstas bootloader paketas lieka programoje: tą patį galima įdiegti dar kartą be interneto, o paskutinio atsisiuntimo versijų sąrašas lieka pasiekiamas. Originali programinė įranga vis dar atsisiunčiama iš interneto.

Atnaujinimo ekrane **Išsaugoti bootloader** saugo paketus iki 5 modelių (po vieną versiją kiekvienam modeliui) vietoms be interneto. Išsaugotas paketas naudojamas automatiškai. Kai pasirodo naujesnė versija, **Atnaujinti** ją atsisiunčia išsaugotiems modeliams, **Pakeisti** pakeičia modelį kitu, o **Ištrinti** atlaisvina vietą. Naudokite savo programinės įrangos failą.

Išsaugodami pasirenkate **modelį ir versiją**. Kai pasirodo naujesnė, atnaujinimo ekranas klausia, ar atsisiųsti ją visiems išsaugotiems modeliams, vienam, ar ne dabar. **Bootloader rankiniu būdu** (pačių kurta nRF52 plokštė arba plokštė be žinomo modelio) leidžia pasirinkti modelį ir versiją, atsisiųsti vieną kartą arba išsaugoti ir įdiegti su savo programinės įrangos failu. Tada modelio pavadinimas netikrinamas: neteisingas pasirinkimas gali sugadinti įrenginį.

**nRF kabeliu** (Android ir darbalaukis): su nRF52 įrenginiu, prijungtu arba pasirinktu sąraše, atnaujinimo ekrane siūloma **Atnaujinti bootloader** ir **Trinti** (tik trynimas arba trynimas ir programinės įrangos diegimas). Programa pati paleidžia įrenginį atnaujinimo režimu (prijungtą arba pasirinktą prievadų sąraše); jei diskas nepasirodo, dukart paspauskite RESET. Tada pasirinkite diską. Per Bluetooth bootloader galima įdiegti ir įrenginyje, pasirinktame be ryšio (**Atnaujinti bootloader**).

**nRF52 trynimas per Bluetooth (visos versijos).** Mygtukas **Trinti** veikia ir per Bluetooth, taip pat iPhone/iPad ir be interneto: programa siunčia savo mažą programą, kuri nRF52840 išvalo nustatymus, kanalus, raktus, mazgų sąrašą ir susiejimus, tada įdiegia programinę įrangą arba palieka įrenginį atnaujinimo režime. Bootloader neliečiamas; išorinė atmintis neištrinama. Prieš bet kokį trynimą (ir kabeliu) programa klausia antrą kartą, o jūs turite pažymėti langelį. Ant įrenginio neišbandyta.

Atnaujinimas: įrenginys, kuris perkraunamas diską įrašant, nebepranešamas kaip klaida; užuomina – atjungti USB bootloader atnaujinimo metu. Oro kokybė: VOC ir NOx indeksai.

Iki 5 oficialių programinės įrangos leidimų galima išsaugoti lauko darbui po krumpliaračiu atnaujinimo ekrane; kabeliu programa siūlo įdiegti programinę įrangą po bootloader.

Trynimo failai išsaugomi kartu su bootloader po krumpliaračiu.

Ekrane yra vienas mygtukas **Atnaujinti bootloader**; modelį ir versiją rankiniu būdu pasirinkus, jis atveriamas iš savo lango (iš karto per Bluetooth). **Trinti** pilkinamas, kai jo negalima naudoti.

Per Bluetooth mygtukas **Atnaujinti bootloader** pats perkrauna įrenginį atnaujinimo režimu (visos versijos).

Išsaugoti bootloader atsidaro iš **krumpliaračio** atnaujinimo ekrano viršutinėje juostoje, su bet kuriuo įrenginiu (ir ESP32) arba be jo.

**Įspėjimas:** neteisingas, sugadintas arba senesnis bootloader gali visam laikui sugadinti įrenginį. Kita versija arba savas failas reikalauja „Suprantu riziką“. Programa negali patikrinti, ar jūsų failas tinka plokštei.

Programa taip pat klausia, ką įdiegti po bootloader: **jūsų savo OTA .zip failą** arba originalų leidimą. Originalus įdiegiamas tik tada, kai jį pasirenkate, po įspėjimo, kad kita programinė įranga (pvz., MT_SW_FIRMWARE) praras kai kurias funkcijas. Kai įrenginyje veikia naujesnė programinė įranga nei oficialios, siūlomas tik jūsų failas.

Prieš pradėdami atjunkite USB kabelį. Kai kabelis prijungtas, naujasis bootloader pasirodo kaip atnaujinimo diskas, o ne per Bluetooth, todėl programa negali išsiųsti programinės įrangos.

Programa naujausią bootloader siunčia per Bluetooth, tada įdiegia jūsų failą arba originalų leidimą, nes bootloader įrašymas jį ištrina. Visas atnaujinimas trunka apie 10 minučių. Po to eilutėje **Bootloader** rodomas naujausias leidimas.

Prieš įrašydama programa patikrina atsisiuntimą ir perskaito plokštės pavadinimą iš bootloader. Jei paketas nepraeina patikrinimo, nieko neįrašoma. Per Bluetooth atnaujinimas veikia tik su bootloader, kuris naudoja Legacy DFU. Bet kuriuo kitu atveju atnaujinimas sustoja, nieko neįrašius, o programa bando grąžinti mazgą į jo programinę įrangą. Jei jis lieka atnaujinimo režime, žr. [Atnaujinimas įstrigo](#atnaujinimas-įstrigo). Jei bootloader nurodo kitą plokštę arba jokios, nieko neįrašoma, o mazgas perkraunamas į savo programinę įrangą.

Mazgas, kuris po bootloader įrašymo negrįžta per Bluetooth, gali būti baigtas bet kuriuo būdu: įdiekite programinę įrangą iš jo atnaujinimo disko per USB arba atjunkite, perkraukite ir naudokite **Tęsti programinės įrangos atnaujinimą** skirtuke **Prisijungti**.

### Ką daro nRF52 bootloader

Meshtastic nRF52 Bootloader 2.6.0 ir naujesnė versija, kai atnaujinimo diskas veikia, daro šiuos dalykus.

- **Atsarginė kopija.** `CURRENT.UF2` diske yra įdiegtos programinės įrangos kopija. Nukopijuokite ją atsarginei kopijai arba įrašykite atgal į diską, kad įdiegtumėte iš naujo.
- **Ekranas.** Mazge su ekranu pavadinime rodoma BOOTLOADER, ERASE, WRONG FILE arba NO FIRMWARE, o eigos juosta rodo kopijavimą.
- **Gedimo ataskaita.** Po gedimo bootloader jį įrašo vieną kartą, o programa rodo **Bootloader pranešė apie gedimą:** su `id`, `pc` ir `info` reikšmėmis, kai pirmą kartą per USB atnaujinimą perskaito diską.
- **Neteisingas failas.** Programinės įrangos failas, kurio plokštė negali priimti, atmetamas kaip WRONG FILE.
- **Nutrauktas kopijavimas.** Jei kabelis ištraukiamas kopijavimo metu, mazgas neturi programinės įrangos. Prijunkite jį iš naujo ir nukopijuokite programinę įrangą dar kartą.
- **Laukimas.** Po 6 minučių be atnaujinimo veiklos mazgas su programine įranga ją paleidžia. Mazgas be programinės įrangos ir toliau laukia.
- **Plokštės su vienu mygtuku.** T1000-E ir MeshTracker X1 neturi perkrovimo mygtuko. Laikykite mygtuką apie 3 sekundes, kol mazgas įsijungia, kad įeitumėte į atnaujinimo režimą. Ištraukite diską iš kompiuterio, kad išeitumėte nekopijuodami failo. Programos USB atnaujinimui mygtukas nereikalingas.

### Kiti įrašymo būdai

Atkūrimui arba kai nei OTA, nei USB programoje nėra:
- Naudokite [Meshtastic Web Flasher](https://flasher.meshtastic.org)
- Arba [Meshtastic CLI įrankį](https://meshtastic.org/docs/getting-started/flashing-firmware) darbalaukyje

## Versijų kanalai

| Kanalas | Aprašymas |
|---------|-------------|
| Stabilus | Rekomenduojamas daugumai naudotojų; išbandyti leidimai |
| Alpha | Peržiūros leidimai; gali turėti klaidų |
| Vietinis failas | Įrašyti jūsų pasirinktą programinės įrangos failą, o ne atsisiųstą leidimą. Mygtukas rodo **Pasirinkti vietinį failą**, o programa prieš įrašydama prašo patvirtinti failo pavadinimą |

## Kontrolinis sąrašas prieš atnaujinimą

Prieš atnaujindami:
- [ ] Baterija virš 50 %, rekomenduojama. Pati programa atsisako pradėti atnaujinimą tik tada, kai mazgas praneša 10 % ar mažiau
- [ ] Stabilus ryšys būdu, kuriuo atnaujinate: Bluetooth, Wi-Fi arba USB
- [ ] Užsirašykite dabartinius nustatymus (jie gali atsistatyti keičiantis pagrindinėms versijoms)
- [ ] Patikrinkite leidimo pastabas dėl nesuderinamų pakeitimų
- [ ] Atnaujinkite pačią MT_SW programą prieš programinės įrangos atnaujinimus arba kartu su jais, kad būtų suderinamumas

## Po atnaujinimo

Kai programinė įranga įrašyta, programa patikrina atnaujinimą ir laukia, kol įrenginys vėl prisijungs:

![Paleidžiamas jūsų įrenginys iš naujo, o programa laukia, kol jis prisijungs iš naujo](../../assets/screenshots/firmware_verifying.png)

Kai atnaujinimas pavyksta:
- Mazgas automatiškai paleidžiamas iš naujo
- Bluetooth ryšys atkuriamas
- Patikrinkite, ar nustatymai nepakito
- Patvirtinkite naują versiją įrenginio kortelėje Programinės įrangos atnaujinimo ekrano viršuje – ji taip pat rodoma mazgo informacijos puslapyje ir Ryšių ekrane

![Programinės įrangos atnaujinimas sėkmingas](../../assets/screenshots/firmware_success.png)

## Trikčių šalinimas

### Atnaujinimas įstrigo

Jei atrodo, kad atnaujinimas sustojo:
- Palaukite minutę. Įrašius vaizdą programa palaukia iki **60 sekundžių**, kol mazgas grįš ir praneš naują versiją, todėl pauzė tikrinimo žingsnyje yra normali.
- Jei po to vis dar įstrigo, išjunkite ir vėl įjunkite mazgo maitinimą.
- Bandykite atnaujinti dar kartą.

Pranešimas **Patikrinimo laikas baigėsi. Įrenginys per nustatytą laiką neprisijungė iš naujo.** reiškia, kad vaizdas įrašytas, bet mazgas per tą laiką negrįžo. **Bandyti dar kartą** vėl laukia mazgo, nieko neįrašydamas, o **Atlikta** uždaro ekraną. Jei mazgas vis dar negrįžta, išjunkite ir įjunkite jo maitinimą, tada iš naujo atverkite Programinės įrangos atnaujinimo ekraną ir prieš kartodami atnaujinimą patikrinkite versiją įrenginio kortelėje.

### Atnaujinimas nebaigtas

Kai atnaujinimas sustoja, ekrane rodoma **Atnaujinimas nebaigtas** su tuo, ką daryti toliau. Kai vienintelis paaiškinimas yra techninė klaida, rašoma, kad atnaujinimas sustojo prieš pabaigą, o **Išsamiau** parodo tą klaidą. **Bandyti dar kartą** dar kartą patikrina mazgą; kai Bluetooth atnaujinimas paliko jį laukiantį atnaujinimo režime, ekranas siūlo atkūrimo atnaujinimą.

![Programinės įrangos atnaujinimo klaida](../../assets/screenshots/firmware_error.png)

### Įrenginys neįjungė atnaujinimo režimo

nRF52 įrenginys su bootloader senesniu nei 2.6.0 dažnai iš karto grįžta į savo programinę įrangą, kai Bluetooth atnaujinimas paprašo jo laukti atnaujinimo režime. Ekranas tai nurodo, kai teisingos visos šios sąlygos: įrenginys priėmė Bluetooth atnaujinimo perkrovimo užklausą, joks paieška jo po to nerado atnaujinimo režime, jo bootloader senesnis nei 2.6.0 arba nepraneštas, o programa turi naujesnį bootloader tai plokštei. Atnaujinkite bootloader per USB, tada bandykite Bluetooth atnaujinimą dar kartą: Android sistemoje prijunkite įrenginį prie programos kabeliu ir palieskite **Atnaujinti bootloader** skiltyje **Programinės įrangos atnaujinimai**; kompiuteryje vadovaukitės [Atnaujinkite nRF52 bootloader](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/) – atveriamas vadovas **Sužinoti daugiau**. Jei bootloader jau naujausias, pamirškite įrenginį telefono Bluetooth nustatymuose, susiekite jį iš naujo ir bandykite dar kartą: pasenęs susiejimas taip pat gali neleisti jam įeiti į atnaujinimo režimą.

### Įrenginys nepasileidžia po atnaujinimo

Bluetooth atnaujinimas, sustojęs pusiaukelėje, gali palikti mazgą laukiantį bootloader režime. Kai programa atjungta, skirtuke **Prisijungti** tada rodoma kortelė **Baikite atnaujinimą**, nurodanti mazgą. Palieskite **Tęsti programinės įrangos atnaujinimą** ir laikykite mazgą šalia, kad programa galėtų jį vėl įrašyti, arba uždarykite kortelę, jei atnaujinimo iš telefono baigti negalima.

Jei programa pranešė, kad Bluetooth atnaujinimo baigti nepavyko, vykdykite jos nurodymą: prijunkite mazgą per USB ir įrašykite programinę įrangą į jo atnaujinimo diską. Nuoseklaus DFU įrankis, pavyzdžiui, `adafruit-nrfutil`, veikia ir iš kompiuterio. Standartinis nRF bootloader patikimai nebaigia nutraukto atnaujinimo per orą.

Meshtastic nRF52 Bootloader 2.6.0 ir naujesnėje versijoje nutrauktas Bluetooth atnaujinimas gali prasidėti iš naujo, o tai, kur mazgas laukia, priklauso nuo jo maitinimo:

- Su baterija jis laukia Bluetooth atnaujinimo, todėl **Tęsti programinės įrangos atnaujinimą** gali jį pasiekti.
- Prijungtas prie kompiuterio, jis rodo NO FIRMWARE ir pasirodo kaip savo atnaujinimo diskas, o ne per Bluetooth. Nukopijuokite savo plokštės programinės įrangos `.uf2` į diską arba naudokite [Web Flasher](https://flasher.meshtastic.org). Ištraukite kabelį, kad tęstumėte per Bluetooth. Programos USB atnaujinimas čia negali prasidėti.

Kitu atveju, jei mazgas nepasileidžia:
1. Pabandykite prisijungti per USB prie kompiuterio
2. Naudokite žiniatinklio įrašymo įrankį atkūrimo/DFU režime
3. Įdiekite žinomai veikiančią programinės įrangos versiją
4. Pasitikrinkite originalaus projekto Discord dėl įrenginiui skirtų atkūrimo žingsnių

### Suderinamumo įspėjimai

Prisijungiant programa palygina mazgo programinę įrangą su dviem ribomis ir į kiekvieną reaguoja skirtingai:

| Programinės įrangos versija | Ką matote | Kas vyksta |
|---|---|---|
| Žemiau **2.3.15** | **Reikia atnaujinti programinę įrangą.** | Programa atsijungia nuo mazgo. Ji nedirba su tokia sena programine įranga. |
| Nuo **2.3.15** iki, bet neįskaitant, **2.5.14** | **Reikia atnaujinti programinę įrangą** | Mazgas lieka prijungtas, bet dialogas blokuoja likusią programos dalį, kol programinė įranga neatnaujinta. Jame nurodomos įdiegta, minimali ir naujausia stabili versijos. **Atnaujinti programinę įrangą** atveria Programinės įrangos atnaujinimo ekraną; **Atjungti** atjungia mazgą. |
| **2.5.14** ar naujesnė | Nieko | — |

Versijos eilutė, kurios programa neperskaito, ignoruojama, o ne laikoma per sena, todėl laikinas nuskaitymas niekada neatjungia veikiančio mazgo.

## Susijusios temos

- [Ryšiai](connections) – prisijungimas iš naujo po programinės įrangos atnaujinimo
- [Programinės įrangos įrašymo vadovas](https://meshtastic.org/docs/getting-started/flashing-firmware) – pilnas programinės įrangos įrašymo vadovas meshtastic.org svetainėje
- [Palaikomi įrenginiai](https://meshtastic.org/docs/hardware/devices) – tikrinkite programinės įrangos suderinamumą pagal įrenginį
- [DUK](https://meshtastic.org/docs/faq/) – dažniausi klausimai meshtastic.org svetainėje
