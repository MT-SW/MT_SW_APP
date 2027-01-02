---
title: Uppfærslur fastbúnaðar
parent: Notendahandbók
nav_order: 13
last_updated: 2026-12-18
description: Uppfærðu fastbúnað hnútsins um Bluetooth, Wi-Fi eða USB — OTA-ferlið, útgáfurásir, athuganir fyrir uppfærslu og endurheimt.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Uppfærslur fastbúnaðar

Haltu mesh-hnútnum þínum uppfærðum með nýjasta fastbúnaðinum fyrir nýja eiginleika, villuleiðréttingar og öryggisbætur.

## Athuga með uppfærslur

1. Opnaðu **Stillingar** fyrir tengda hnútinn og ýttu undir **Ítarlegt** á **Uppfærsla fastbúnaðar**. Atriðið birtist aðeins fyrir hnúta sem styðja OTA.
2. Skjárinn opnast með korti fyrir tækið þitt: mynd þess og heiti, fastbúnaðinn sem það keyrir, og hvernig valda útgáfan ber sig saman: **Uppfært**, **Útgáfa X er tiltæk**, eða **Útgáfa X er eldri en þessi fastbúnaður** þegar uppsetning myndi færa tækið aftur á eldri útgáfu. **Ítarlegt** á kortinu sýnir PlatformIO-markmiðið og arkitektúrinn, til stuðnings.
3. Fyrir neðan kortið velurðu útgáfurás. Útgáfuskýringar valinnar útgáfu eru undir hnappnum **Uppfæra**. Nýrri útgáfa er strax efst og valin sjálfkrafa, líka fyrir MT_SW_FIRMWARE, og ný borð í útgáfu birtast á listanum án þess að uppfæra forritið.

![Tækiskortið með uppfærslu tiltæka](../../assets/screenshots/firmware_radio_card.png)

Forritið segir þér líka þegar tengdi hnúturinn er á eftir nýjustu stöðugu útgáfunni. Flipinn **Tengjast** sýnir kortið **Uppfærsla fastbúnaðar tiltæk** sem nefnir uppsetta útgáfu og stöðuga útgáfu, og tilkynning segir það sama einu sinni fyrir hvern hnút og útgáfu. Hnappurinn þar segir **Uppfæra** þegar forritið getur uppfært hnútinn um núverandi tengingu, og opnar skjá Uppfærslu fastbúnaðar með stöðugu útgáfunni valinni. Hann segir **Opna MT_SW_APP flassara** þegar forritið getur það ekki.

## Uppfærsluaðferðir

Skjárinn Uppfærsla fastbúnaðar velur aðferðina eftir því hvernig hnúturinn er tengdur. Hnappurinn **Uppfæra** ber tákn aðferðarinnar: Bluetooth, Wi-Fi eða USB.

| Tenging | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Net | — | Wi-Fi OTA | — |
| USB | USB-skráaflutningur | — | USB-skráaflutningur |

Þar sem taflan hefur enga aðferð segir skjárinn að uppfærslur fastbúnaðar séu ekki studdar um þessa tengingu. Tengstu á annan hátt, eða notaðu [Vefflassarann](https://flasher.meshtastic.org).

### OTA (yfir loftið) um Bluetooth

Algengasta uppfærsluaðferðin fyrir Android-notendur:

> ⚠️ **Aðvörun:** Ef uppfærsla fastbúnaðar er rofin getur hnúturinn hætt að ræsast. Hafðu símann eða tölvuna nálægt og bæði tækin í rafmagni þar til uppfærslunni lýkur.

1. Gakktu úr skugga um að hnúturinn sé tengdur um Bluetooth.
2. Farðu á skjáinn Uppfærsla fastbúnaðar.
3. Veldu **Stöðug**, **Alfa**, **Næturútgáfa** eða **Staðbundin skrá**, og veldu síðan þá útgáfu fastbúnaðar sem þú vilt.
4. Athugaðu listann **Áður en þú uppfærir, gakktu úr skugga um að:** fyrir ofan hnappinn: tækið sé hlaðið eða í sambandi, síminn eða tölvan haldist nálægt því, og forritið haldist opið þar til það klárast. Um Wi-Fi segir önnur línan „síminn eða tölvan og tækið séu áfram á sama neti“, og um USB „kapallinn haldist í sambandi“.
5. Ýttu á **Uppfæra**. Uppfærslan hefst strax. Með **Eyða tæki við uppfærslu** kveikt spyr **Eyða og uppfæra?** fyrst. Fyrir **Staðbundin skrá** segir hnappurinn **Velja staðbundna skrá** og opnar skráarvalið.
6. Bíddu eftir að uppfærslunni ljúki. Skjárinn nefnir skrefið sem er í gangi: **Undirbý tækið**, **Sendi fastbúnað**, og síðan **Endurræsi tækið**. Meðan forritið talar við tækið sýnir **Nánar** hvað það gerir á þeirri stundu.

![Listinn fyrir ofan hnappinn Uppfæra](../../assets/screenshots/firmware_checklist.png)

![Sendi fastbúnað, með framvindu flutningsins](../../assets/screenshots/firmware_sending.png)

Meðan uppfærslan sækir, vinnur úr, hleður upp eða staðfestir helst skjárinn á. Meðan á uppfærslu stendur, þar með talin yfirferð ræsihleðslunnar, spyr bakhnappur kerfisins eða bendingin og örin á efri stikunni **Stöðva uppfærslu?** með **Stöðva** og **Halda áfram**. Hnútur sem er í miðri uppfærslu er áfram í uppfærsluham þar til þú klárar eða endurheimtir hann. Þú getur líka ýtt á **Spila Chirpy Hop** til að spila stuttan hlaupaleik: ýttu til að hoppa, strjúktu niður til að krjúpa. Framvinda uppfærslunnar sést áfram fyrir ofan leikinn, og til baka fer aftur á uppfærsluskjáinn. Þegar uppfærslan klárast eða mistekst stöðvast leikurinn og býður **Aftur í uppfærslu**. Besta skor þitt er geymt á þessu tæki.

![Fastbúnaður athugar uppfærslur](../../assets/screenshots/firmware_checking.png)

Sum borð koma með ræsihleðslu sem getur ekki tekið við Bluetooth-uppfærslu. Fyrir þau sýnir skjárinn viðvörunarkort áður en þú byrjar, með ábendingu fyrir borðið þar sem hún er til. **Ekki sýna aftur fyrir þetta tæki** felur það fyrir þann hnút. Þegar staðlaða nRF-ræsihleðslan takmarkar hversu hratt upphleðslan getur keyrt, segir skjárinn það meðan á upphleðslu stendur, og aftur á árangursskjánum, með tengli á Meshtastic nRF52 ræsihleðsluna, sem gerir Bluetooth-uppfærslur miklu hraðari.

#### Eyða tæki við uppfærslu

Þar sem forritið býður það birtist rofinn **Eyða tæki við uppfærslu** fyrir ofan uppfærsluhnappinn. Það er val fyrir hverja uppfærslu og er aldrei munað.

| Aðferð | Hvað eyðing gerir |
|---|---|
| BLE / Wi-Fi OTA | Endurstillir tækið í verksmiðjustillingar þegar uppfærslan er staðfest. Allar stillingar og Bluetooth-pörun eru fjarlægðar. |
| USB | Þurrkar flass tækisins alveg, og setur síðan upp valda fastbúnaðinn frá grunni. |

Það er ekki boðið fyrir staðbundna fastbúnaðarskrá eða meðan á endurheimtaruppfærslu stendur; USB-eyðingin keyrir viðhaldsröðina hér að neðan (Android og tölva). Um USB er það aðeins boðið fyrir nRF52- og RP2040-hnúta, og þegar forritið getur ekki eytt einum örugglega er rofinn sýndur óvirkur með ástæðunni. Eftir það þarf að setja tækið upp aftur — og para það — aftur.

### Óþekkur vélbúnaður: að velja tegund

Þegar forritið getur ekki séð hvað vélbúnaðurinn er (heimasmíðað borð / PRIVATE_HW, eða tengi eða tæki valið án tengingar), sýnir uppfærsluskjárinn hnappana **ESP32**, **nRF52** og **RP2040**. Valið ræður hvaða uppsetningarforrit er notað; síðan velurðu þína eigin skrá. Tegund sem ekki er hægt að flassa um núverandi tengingu er grá og óvirk. Allar útgáfur (kapall þar sem kerfið styður það). Án tengingar birtast hnapparnir aðeins eftir að þú velur **Ekki á listanum (heimasmíði eða annað)** neðst á listanum yfir gerðir. Spurningin og sá kostur birtast aðeins með staðbundnu skránni, þar sem ekkert er til að sækja fyrir slíkt borð.

### ESP32 um Bluetooth án tengingar við forritið

Virkur ESP32 sem er ekki tengdur forritinu má velja á lista Bluetooth-tækja (flipinn „Annað tæki“), gefa gerð hans, og flassa með skrá. Forritið sendir tækinu síðan OTA-stillingarskipunina beint og skrifar skrána yfir Bluetooth.

Það virkar aðeins ef tækið er nú þegar með OTA-skipting (þetta fer eftir því hvernig það var sett upp; forritið getur ekki breytt því). Án hans hafnar tækið og ekkert breytist. Það virkar heldur ekki á tæki þar sem stýrð stilling er kveikt. Ef enginn OTA-skipting er til, tengdu tækið með snúru og gerðu fulla uppsetningu í forritinu (verksmiðju- / heilskrá, einnig þína eigin heilskrá frá dreifingu okkar). Full uppsetning eyðir stillingum, rásum og lyklum, svo vistaðu öryggisafrit af gögnunum þínum fyrst. Eftir hana er OTA-skiptingin til staðar.

### OTA um Wi-Fi (ESP32 á neti)

Þegar ESP32-hnútur er tengdur um net frekar en Bluetooth, býður forritið **Wi-Fi OTA**, sem sendir sömu uppfærslu yfir TCP:

1. Tengstu við hnútinn um netið (sjá [Tengingar](connections)).
2. Opnaðu skjáinn Uppfærsla fastbúnaðar og veldu útgáfu.
3. Ýttu á **Uppfæra**. Hafðu hnútinn og símann eða tölvuna á sama neti allan flutninginn.

Wi-Fi OTA setur upp ESP32-forritsmyndina, `.bin`-skrá, frekar en `.uf2` sem USB-uppfærsla notar. Forritið velur réttu skrána úr útgáfunni fyrir þig.

#### Í fyrsta skipti á ESP32 með MT_SW-fastbúnaði: heilskráin (`-full.bin`)

Uppfærsla yfir loftið (OTA) úr þessu forriti virkar á ESP32 aðeins eftir að þú hefur flassað sérstaka heilskrá (`-full.bin`) einu sinni.

- Flassaðu þá skrá af vefsíðu: upprunalega vefflassaranum eða öðrum. Að flassa henni úr þessu forriti virkar ekki.
- **Aðvörun:** skráin eyðir öllum stillingum tækisins. Taktu fyrst öryggisafrit af stillingunum, flassaðu síðan skrána, og endurheimtu stillingarnar.
- Eftir það virkar hver næsta uppfærsla um Wi-Fi úr þessu forriti.
- Ef þú hefur þegar flassað upprunalega fastbúnaðinum með vefflassaranum og notaðir eyðingarvalkostinn, er þetta þegar í lagi og þú getur uppfært strax.
- Ef þú þarft `-full.bin` fyrir tækið þitt, spurðu MT_SW-teymið og segðu þeim hvaða vélbúnað þú átt.

Sömu upplýsingar birtast á skjánum Uppfærsla fastbúnaðar þegar þú velur **Staðbundin skrá** fyrir ESP32.

### ESP32 um USB (Android og tölva)

**Val og verkfæri:** „Hugbúnaðaruppfærsla“ eða „Full uppsetning“; ítarlegar stillingar eru á bak við tannhjólið.

**ESP32-verkfæri (Android og tölva).** Sjálfvirkt öryggisafrit af stillingum fyrir flass (hægt að slökkva á), athugun á að skráin passi í skiptinguna, fullt minnisafrit í skrá, upplýsingar um flöguna og raðskjár. Ekki prófað á tæki. Öryggisafrit innihalda lykla tækisins, ekki deila þeim.

**Fleiri ESP32 USB-valkostir.** Á bak við tannhjólið fyrir ESP32: þjappuð upphleðsla (sjálfgefið kveikt), allt að 921600 hraði, tilbúin vistföng fyrir aukaskrár og minniseyðing með staðfestingu. Flassstærðin er lesin úr flöguna. Ekki prófað á tæki.

**Hrein uppsetning úr útgáfu um USB.** Með full uppsetningu kveikta sækir forritið .factory.bin tækisins sjálft. Ekki prófað á tæki.

Tengdu tækið með snúru og tengstu við það um USB. Venjuleg forritsskrá skrifar aðeins forritið. Verksmiðju- og heilskrár þurfa „Full uppsetning“. Ítarlegur hamur leyfir vistfang, fleiri skrár, eyðingu flassins (aðeins full uppsetning) og hraðari skrift. iPhone/iPad leyfa þetta ekki.

### Uppfærsla um USB í forritinu

Þegar nRF52- eða RP2040-hnúturinn þinn er tengdur um **USB/raðtengingu** (frekar en Bluetooth), býður skjárinn Uppfærsla fastbúnaðar upp á **USB-skráaflutning**. Forritið endurræsir tækið í uppfærsluham, sýnir síðan **Uppfæra um USB** sem tölusett skref: það fyrsta, að setja tækið í uppfærsluham, er þegar lokið, og **Velja drif** biður um drif tækisins, og forritið skrifar síðan `.uf2`-skrána á það. Á tölvu heitir það skref **Vista fastbúnað** og vistar skrána í gegnum skráarval. Þessi valkostur birtist aðeins á USB/raðtengingu. Hann er ekki í boði um Bluetooth, og ESP32-hnútar hafa enga USB-uppfærsluleið í forritinu.

![Uppfærsla um USB sem tölusett skref, eins og tölvan sýnir þau](../../assets/screenshots/firmware_usb_steps.png)

Vefforritið keyrir sömu uppfærslu um Web Serial: það endurræsir hnútinn í DFU-ham og vistar `.uf2` í gegnum vistunarglugga vafrans; veldu DFU-drif hnútsins þar. Þar sem vafrinn hefur engan vistunarglugga kemur skráin í staðinn sem niðurhal, og uppfærslan klárast ekki fyrr en þú afritar hana á það drif. Það er eina uppfærslan sem vefforritið býður; Bluetooth-uppfærslur og ESP32-hnútar þurfa Android- eða tölvuforritið, eða [Vefflassarann](https://flasher.meshtastic.org). Útgáfulistinn sækir aðeins af vefsvæðum sem hýsing fastbúnaðarins leyfir, svo sjálfhýst afrit af vefforritinu uppfærist úr staðbundinni skrá.

Ræsihleðsla frá framleiðanda, afhent sem `.zip` (t.d. RAK WisBlock RAK4631), er ekki hægt að afrita á drifið. Notaðu uppfærslu ræsihleðslunnar í forritinu, eða flassaðu `.zip`-skrána með raðtengdu DFU-verkfæri eins og `adafruit-nrfutil`. Ræsihleðsla afhent sem `update-....uf2` **má** setja upp með því að afrita hana á drifið; þannig virkar eigin uppfærsla ræsihleðslunnar í forritinu. Forritið birtir ábendingu þegar leiðin með aðeins raðtengingu á við.

### Verksmiðjueyðing og uppfærsla ræsihleðslu

Um **USB/raðtengingu** má þurrka nRF52- og RP2040-tæki sem hluta af uppfærslu — það er valkosturinn **Eyða tæki við uppfærslu** sem lýst er fyrr á þessari síðu. nRF52-tæki bjóða að auki **Uppfæra ræsihleðslu** þar sem uppfærð ræsihleðsla er gefin út fyrir borðið; RP2040-tæki keyra enga Adafruit-ræsihleðslu, svo þau sjá hana aldrei. Uppfærslan setur upp [Meshtastic nRF52 ræsihleðsluna](https://github.com/meshtastic/nRF52_Bootloader) útgáfuna sem nefnd er á kortinu.

Hvort tveggja virkar á Android og tölvu (á tölvu velurðu möppu drifs tækisins). iPhone/iPad hafa þetta ekki — notaðu [Vefflassarann](https://flasher.meshtastic.org) á tölvu.

Veldu fastbúnaðarútgáfu áður en annað hvort er gert: forritið felur bæði þar til útgáfa hefur verið valin, því fastbúnaðurinn er settur upp aftur eftir að tækið er þurrkað eða nýja ræsihleðslan er skrifuð.

Bæði USB-eyðing og uppfærsla ræsihleðslu skrifa tvær skrár í röð, svo þú ert beðin/n um að velja uppfærsludrif tækisins tvisvar: einu sinni fyrir eyðingar- eða ræsihleðslumyndina, og aftur fyrir fastbúnaðinn. Hvor umferð sýnir tölusettu skrefin sín. Eyðing hefst um leið og þú ýtir á **Velja drif** og velur drifið; uppfærsla ræsihleðslu sýnir fyrst uppsettu og nýjustu útgáfuna, og ekkert er skrifað fyrr en þú ýtir á **Setja upp ræsihleðslu**. **Sleppa** setur upp fastbúnaðinn aftur án hennar.

Forritið les `INFO_UF2.TXT` af drifinu sem þú velur til að staðfesta að það sé raunverulega uppfærsludrif tækisins og til að kenna borðið áður en nokkuð er skrifað.

Fyrir uppfærslu ræsihleðslu les forritið líka uppsettu útgáfu ræsihleðslunnar úr `INFO_UF2.TXT` og sýnir hana við hlið nýjustu útgáfunnar áður en nokkuð er skrifað. Þegar fastbúnaðurinn sem er í gangi tilkynnir ekki ræsihleðsluna sína, birtist uppsetta útgáfan fyrst þegar tækið hefur endurræst sig í uppfærsluham. Ef þær tvær stemma er ræsihleðslan látin í friði: ýttu á **Næst** til að setja upp fastbúnaðinn aftur. Annars veldu **Setja upp ræsihleðslu** til að skrifa hana, eða **Sleppa** til að setja upp fastbúnaðinn aftur án þess að breyta honum.

![Uppsetta og nýjasta ræsihleðslan áður en nokkuð er skrifað](../../assets/screenshots/firmware_bootloader_review.png)

Á nRF52 verður forritið að vita fyrirfram hvaða Bluetooth-staflu tækið þitt notar áður en það byrjar, því það getur ekki lesið ræsihleðsluna fyrr en tækið hefur endurræst sig. Ef það getur ekki staðfest staflann neitar það að eyða og vísar þér í [Vefflassarann](https://flasher.meshtastic.org) í staðinn. Í Vefflassaranum getur það að velja ranga Bluetooth-staflu skilið hnútinn eftir sem aðeins er hægt að endurheimta með vélbúnaðarforritara.

Þegar drifið er læsilegt fer það eftir ræsihleðslu tækisins hvernig nRF52-tæki er eytt:

- **Nýrri ræsihleðslur eyða sjálfar sér.** Ræsihleðsla sem auglýsir stuðning við verksmiðjueyðingu í `INFO_UF2.TXT` (OTAFIX 2.4 og nýrri) tekur eina eyðingarskrá sem er óháð borðinu. Ræsihleðslan þurrkar stillingarnar þínar, rásir, lykla og geymdan hnútalistann sjálf, lætur uppsettan fastbúnaðinn vera, og kemur aftur sem uppfærsludrif einni eða tveimur sekúndum síðar fyrir fastbúnaðarskrána. Það er ekkert val á Bluetooth-stafla sem hægt er að gera rangt á þessari leið.
- **Eldri ræsihleðslur þurfa eyðingu sem er sérsniðin Bluetooth-staflanum.** Á þeim skrifar forritið lítið eyðingarforrit sem passar við Bluetooth-stafla tækisins og ræsir það síðan um raðtengið. Ef drifið tilkynnir annan stafla en búist var við neitar forritið frekar en að giska.

Forritið velur leiðina út frá því sem drifið tilkynnir; þú velur hana ekki.

Eins og um Bluetooth gildir, spyr **Uppfæra ræsihleðslu** hvaða ræsihleðslu eigi að setja upp (sjá hér að neðan) og hvað eigi að setja aftur: **þína eigin .uf2-skrá** eða opinberu útgáfuna, sem er aðeins skrifuð þegar þú velur hana, eftir aðvörun.

### Útgáfa ræsihleðslu og uppfærsla um Bluetooth

Nrf52-hnútur á fastbúnaði sem tilkynnir útgáfu ræsihleðslunnar sýnir hana meðan hann keyrir. Tækiskortið á fastbúnaðarskjánum sýnir þá línu **Ræsihleðsla** með nýjustu útgáfunni við hliðina, um hvaða tengingu sem er. Hver ræsihleðsla fyrir 2.6.0 tilkynnir sama gildi, svo þær sýna **Ræsihleðsla: eldri en 2.6.0**. Hnútur sem tilkynnir enga útgáfu sýnir enga línu.

Skjárinn býður **Uppfæra ræsihleðslu** um Bluetooth þegar allt þetta gildir:

- hnúturinn er tengdur um Bluetooth

Eftir að hafa ýtt á hnappinn velurðu **hvaða ræsihleðslu** á að setja upp:

- **Nýjasta útgáfa** (sjálfgefið). Ef tækið hefur hana nú þegar er ekkert skrifað.
- **Önnur útgáfa**, líka eldri, af útgáfulistanum sem er lesinn af netinu; niðurhalið er athugað með gátsummu sinni.
- **Eigin ræsihleðsluskrá**: `.zip` um Bluetooth, `.uf2` um USB.

Síðasti niðurhalaði ræsihleðslupakkinn er geymdur í forritinu: sami pakki má setja upp aftur án nets, og útgáfulistinn frá síðasta niðurhali er áfram tiltækur. Upprunalegi fastbúnaðurinn er enn sóttur af netinu.

Á uppfærsluskjánum geymir **Vistaðar ræsihleðslur** pakka fyrir allt að 5 gerðir (eina útgáfu á hverja gerð) fyrir staði án nets. Vistaður pakki er notaður sjálfkrafa. Þegar nýrri útgáfa kemur út sækir **Uppfæra** hana fyrir vistuðu gerðirnar, **Skipta út** setur eina gerð í stað annarrar og **Eyða** losar pláss. Komdu með þína eigin fastbúnaðarskrá.

Við vistun velurðu **gerð og útgáfu**. Þegar nýrri kemur út spyr uppfærsluskjárinn hvort sækja eigi hana fyrir allar vistuðu gerðirnar, fyrir eina, eða ekki núna. **Ræsihleðsla handvirkt** (heimasmíðað nRF52-borð eða borð án þekktrar gerðar) leyfir þér að velja gerð og útgáfu, sækja einu sinni eða vista hana, og setja hana upp með þinni eigin fastbúnaðarskrá. Heiti gerðarinnar er þá ekki athugað: rangt val getur gert tækið ónothæft.

**nRF með snúru** (Android og tölva): með nRF52-tæki, tengdu eða valið af listanum, býður uppfærsluskjárinn **Uppfæra ræsihleðslu** og **Eyða** (aðeins eyða, eða eyða og setja upp fastbúnaðinn). Forritið endurræsir tækið í uppfærsluham sjálft (tengt, eða valið af tengilistanum); ef ekkert drif birtist ýttu tvisvar á RESET. Veldu síðan drifið. Um Bluetooth er ræsihleðsla einnig hægt að setja upp á tæki sem var valið án tengingar (**Uppfæra ræsihleðslu**).

**nRF52-eyðing um Bluetooth (allar útgáfur).** Hnappurinn **Eyða** virkar líka um Bluetooth, einnig á iPhone/iPad og án nets: forritið sendir sitt eigið litla forrit, sem þurrkar stillingar, rásir, lykla, hnútalistann og pörun á nRF52840, og setur síðan upp fastbúnaðinn eða skilur tækið eftir í uppfærsluham. Ræsihleðslan er ekki snert; ytra minni er ekki eytt. Áður en nokkur eyðing fer fram (líka með snúru) spyr forritið aftur og þú þarft að haka í reit. Ekki prófað á tæki.

Uppfærsla: tæki sem endurræsir sig meðan skrifað er á drifið er ekki lengur skráð sem bilun; ábending um að taka USB úr sambandi meðan ræsihleðsla er uppfærð. Loftgæði: VOC- og NOx-vísar.

Allt að 5 opinberar fastbúnaðarútgáfur má vista fyrir vettvanginn undir tannhjólinu á uppfærsluskjánum; með snúru býður forritið að setja upp fastbúnaðinn eftir ræsihleðsluna.

Eyðingarskrár eru vistaðar með ræsihleðslunum undir tannhjólinu.

Skjárinn er með einn hnappinn **Uppfæra ræsihleðslu**; val á gerð og útgáfu handvirkt opnast úr glugganum hans (strax um Bluetooth). **Eyða** er grár þegar ekki er hægt að nota hann.

Um Bluetooth endurræsir hnappurinn **Uppfæra ræsihleðslu** tækið í uppfærsluham sjálfur (allar útgáfur).

Vistaðar ræsihleðslur opnast úr **tannhjólinu** í efri stiku uppfærsluskjásins, með hvaða tæki sem er (ESP32 líka) eða án tækis.

**Aðvörun:** röng, skemmd eða eldri ræsihleðsla getur gert tækið óvirkt til frambúðar. Önnur útgáfa eða eigin skrá krefst „Ég skil áhættuna“. Forritið getur ekki athugað að þín eigin skrá passi við borðið.

Forritið spyr líka hvað eigi að setja upp eftir ræsihleðsluna: **þína eigin OTA .zip-skrá** eða upprunalegu útgáfuna. Upprunalega er sett upp aðeins þegar þú velur hana, eftir aðvörun um að annar fastbúnaður (t.d. MT_SW_FIRMWARE) myndi missa einhverja virkni. Þegar tækið keyrir fastbúnað nýrri en þær opinberu er aðeins eigin skráin boðin.

Taktu USB-snúruna úr sambandi áður en þú byrjar. Með snúru í sambandi birtist nýja ræsihleðslan sem uppfærsludrif, ekki um Bluetooth, og forritið getur ekki sent fastbúnaðinn.

Forritið sendir nýju ræsihleðsluna um Bluetooth, og setur síðan upp skrána þína eða upprunalegu útgáfuna, því að skrifa ræsihleðsluna eyðir henni. Öll uppfærslan tekur um 10 mínútur. Eftir það sýnir línan **Ræsihleðsla** nýjustu útgáfuna.

Áður en skrifað er sannreynir forritið niðurhalið og les heiti borðsins úr ræsihleðslunni. Ef pakkinn stenst ekki sannprófun er ekkert skrifað. Um Bluetooth virkar uppfærslan aðeins á ræsihleðslu sem notar Legacy DFU. Á öðrum stöðvast uppfærslan án þess að nokkuð sé skrifað og forritið reynir að skila hnútnum í fastbúnaðinn sinn. Ef hann er áfram í uppfærsluham, sjá [Uppfærsla föst](#uppfærsla-föst). Ef ræsihleðslan nefnir annað borð eða ekkert, er ekkert skrifað og hnúturinn endurræsir sig í fastbúnaðinn sinn.

Hnútur sem kemur ekki aftur um Bluetooth eftir að ræsihleðslan er skrifuð má klára á hvorn veginn sem er: settu upp fastbúnaðinn af uppfærsludrifinu sínu um USB, eða taktu hann úr sambandi, endurstilltu hann, og notaðu **Halda áfram uppfærslu fastbúnaðar** á flipanum **Tengjast**.

### Hvað ræsihleðsla nRF52 gerir

Útgáfa 2.6.0 og nýrri af Meshtastic nRF52 ræsihleðslunni gerir eftirfarandi meðan uppfærsludrifið er uppi.

- **Öryggisafrit.** `CURRENT.UF2` á drifinu er afrit af uppsetta fastbúnaðinum. Afritaðu það af til að taka öryggisafrit, eða aftur á drifið til að setja upp aftur.
- **Skjár.** Á hnúti með skjá er titillinn BOOTLOADER, ERASE, WRONG FILE eða NO FIRMWARE, og framvindustika sýnir afritið.
- **Bilanaskýrsla.** Eftir bilun skráir ræsihleðslan hana einu sinni, og forritið sýnir **Ræsihleðslan tilkynnti bilun:** með gildunum `id`, `pc` og `info` í fyrsta skipti sem það les drifið meðan á USB-uppfærslu stendur.
- **Rangt skrá.** Fastbúnaðarskrá sem borðið getur ekki tekið við er hafnað sem WRONG FILE.
- **Rofið afrit.** Ef snúran er tekin úr sambandi meðan afritað er, hefur hnúturinn enginn fastbúnað. Stingdu honum í aftur og afritaðu fastbúnaðinn einu sinni enn.
- **Aðgerðalaust.** Eftir 6 mínútur án uppfærsluvirkni ræsir hnútur með fastbúnaði hann. Hnútur án fastbúnaðar bíður áfram.
- **Borð með einum hnappi.** T1000-E og MeshTracker X1 hafa engan endurstillingarhnapp. Haltu hnappinum inni í um 3 sekúndur meðan hnúturinn ræsist til að fara í uppfærsluham. Losaðu drifið úr tölvunni til að fara út án þess að afrita skrá. USB-uppfærsla forritsins þarf engan hnapp.

### Aðrir flassvalkostir

Til endurheimtar eða þegar hvorki OTA né USB í forritinu er í boði:
- Notaðu [Meshtastic-vefflassarann](https://flasher.meshtastic.org)
- Eða [Meshtastic CLI-verkfærið](https://meshtastic.org/docs/getting-started/flashing-firmware) á tölvu

## Útgáfurásir

| Rás | Lýsing |
|---------|-------------|
| Stöðug | Mælt með fyrir flesta notendur; prófaðar útgáfur |
| Alfa | Forskoðunarútgáfur; geta innihaldið villur |
| Staðbundin skrá | Flassaðu fastbúnaðarskrá sem þú velur sjálf/ur, í stað niðurhalaðrar útgáfu. Hnappurinn segir **Velja staðbundna skrá**, og forritið biður þig um að staðfesta skráarheitið áður en flassað er |

## Gátlisti fyrir uppfærslu

Áður en þú uppfærir:
- [ ] Rafhlaða yfir 50%, mælt er með því. Forritið sjálft neitar að byrja uppfærslu aðeins þegar hnúturinn tilkynnir 10% eða minna
- [ ] Stöðug tenging um aðferðina sem þú uppfærir með: Bluetooth, Wi-Fi eða USB
- [ ] Skráðu niður núverandi stillingar (þær geta endurstillst við stórar útgáfubreytingar)
- [ ] Athugaðu útgáfuskýringarnar fyrir breytingar sem brjóta samhæfi
- [ ] Uppfærðu MT_SW-forritið sjálft, fyrir eða með fastbúnaðaruppfærslum, til að tryggja samhæfi

## Eftir uppfærslu

Eftir að fastbúnaðurinn er skrifaður sannreynir forritið uppfærsluna og bíður eftir að tækið komi aftur á netið:

![Endurræsi tækið meðan forritið bíður eftir að það tengist aftur](../../assets/screenshots/firmware_verifying.png)

Þegar uppfærslan tekst:
- Hnúturinn endurræsir sig sjálfkrafa
- Bluetooth-tengingin kemst aftur á
- Athugaðu að stillingarnar séu óskemmdar
- Staðfestu nýju útgáfuna á tækiskortinu efst á skjánum Uppfærsla fastbúnaðar — hún birtist líka á síðu hnútsins og á skjánum Tengingar

![Uppfærsla fastbúnaðar tókst](../../assets/screenshots/firmware_success.png)

## Úrræðaleit

### Uppfærsla föst

Ef uppfærslan virðist frosin:
- Gefðu henni eina mínútu. Eftir að myndin er skrifuð bíður forritið í allt að **60 sekúndur** eftir að hnúturinn komi aftur og tilkynni nýju útgáfuna sína, svo hlé á staðfestingarskrefinu er eðlilegt.
- Ef hún er enn föst eftir það, slökktu og kveiktu á hnútnum.
- Reyndu uppfærsluna aftur.

Skilaboðin **Staðfesting rann út á tíma. Tækið tengdist ekki aftur í tæka tíð.** þýða að myndin var skrifuð en hnúturinn kom ekki aftur innan þess tímaglugga. **Reyna aftur** bíður eftir hnútnum aftur án þess að skrifa nokkuð, og **Lokið** fer af skjánum. Ef hnúturinn skilar sér ekki enn, slökktu og kveiktu á honum, opnaðu síðan skjáinn Uppfærsla fastbúnaðar aftur og athugaðu útgáfuna á tækiskortinu áður en uppfærslan er keyrð aftur.

### Uppfærslunni lauk ekki

Þegar uppfærsla stöðvast segir skjárinn **Uppfærslunni lauk ekki** ásamt því hvað gera skal næst. Þar sem eina skýringin er tæknileg villa segir hann að uppfærslan hafi stöðvast áður en henni lauk, og **Nánar** sýnir þá villu. **Reyna aftur** athugar hnútinn aftur; þegar Bluetooth-uppfærsla skildi hann eftir í bið í uppfærsluham, býður skjárinn endurheimtuuppfærsluna í staðinn.

![Villa við uppfærslu fastbúnaðar](../../assets/screenshots/firmware_error.png)

### Tækið fór ekki í uppfærsluham

Nrf52-tæki á ræsihleðslu eldri en 2.6.0 endurræsir sig oft beint aftur í fastbúnaðinn sinn þegar Bluetooth-uppfærsla biður það að bíða í uppfærsluham. Skjárinn segir það þegar allt þetta gildir: tækið tók við endurræsibeiðni Bluetooth-uppfærslunnar, engin leit fann það síðan í uppfærsluham, ræsihleðsla þess er eldri en 2.6.0 eða óskráð, og forritið er með nýrri ræsihleðslu fyrir það borð. Uppfærðu ræsihleðsluna um USB, reyndu síðan Bluetooth-uppfærsluna aftur: á Android, tengdu tækið við forritið með snúru og ýttu á **Uppfæra ræsihleðslu** undir **Uppfærslur fastbúnaðar**; af tölvu, fylgdu [Uppfærðu nRF52-ræsihleðsluna](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), leiðbeiningunni sem **Nánar** opnar. Ef ræsihleðslan er þegar nýjust, gleymdu tækinu í Bluetooth-stillingum símans, paraðu það aftur og reyndu aftur: úrelt pörun getur líka komið í veg fyrir að það fari í uppfærsluham.

### Tækið ræsist ekki eftir uppfærslu

Bluetooth-uppfærsla sem stöðvast á miðri leið getur skilið hnútinn eftir í bið í ræsihleðsluham. Meðan forritið er aftengt sýnir flipinn **Tengjast** þá kortið **Ljúka uppfærslu** sem nefnir hnútinn. Ýttu á **Halda áfram uppfærslu fastbúnaðar** og hafðu hnútinn nálægt svo forritið geti flassað hann aftur, eða lokaðu kortinu ef ekki er hægt að ljúka uppfærslunni úr símanum.

Ef forritið sagði þér að ekki væri hægt að ljúka Bluetooth-uppfærslunni, fylgdu leiðbeiningunni sem það gaf: tengdu hnútinn um USB og vistaðu fastbúnaðinn á uppfærsludrifið hans. Raðtengt DFU-verkfæri eins og `adafruit-nrfutil` virkar líka af tölvu. Staðlaða nRF-ræsihleðslan getur ekki áreiðanlega lokið rofinni uppfærslu yfir loftið.

Á Meshtastic nRF52 ræsihleðslunni 2.6.0 og nýrri getur rofin Bluetooth-uppfærsla byrjað upp á nýtt, og það fer eftir aflgjafanum hvar hnúturinn bíður:

- Á rafhlöðu bíður hann eftir Bluetooth-uppfærslunni, svo **Halda áfram uppfærslu fastbúnaðar** nær til hans.
- Tengdur við tölvu sýnir hann NO FIRMWARE og birtist sem uppfærsludrif sitt, ekki um Bluetooth. Afritaðu `.uf2`-fastbúnað borðsins þíns á drifið, eða notaðu [Vefflassarann](https://flasher.meshtastic.org). Taktu hann úr sambandi til að halda áfram um Bluetooth. USB-uppfærsla forritsins getur ekki byrjað hér.

Annars, ef hnúturinn þinn ræsist ekki:
1. Reyndu að tengjast um USB við tölvu
2. Notaðu vefflassarann í endurheimtar- / DFU-ham
3. Flassaðu þekkta góða fastbúnaðarútgáfu
4. Athugaðu Discord-rás upprunalega verkefnisins fyrir endurheimtarskref sem eiga við þetta tæki

### Samhæfisviðvaranir

Þegar tengst er ber forritið saman fastbúnað hnútsins við tvö þröskuldagildi og bregst mismunandi við hvoru:

| Útgáfa fastbúnaðar | Það sem þú sérð | Hvað gerist |
|---|---|---|
| Undir **2.3.15** | **Uppfærsla fastbúnaðar er nauðsynleg.** | Forritið aftengist hnútnum. Það vinnur ekki með fastbúnað svona gamlan. |
| **2.3.15** upp að, en ekki þar með talið, **2.5.14** | **Uppfærsla fastbúnaðar er nauðsynleg** | Hnúturinn helst tengdur, en glugginn lokar fyrir restina af forritinu þar til fastbúnaðurinn er uppfærður. Hann nefnir uppsettu, lágmarks- og nýjustu stöðugu útgáfurnar. **Uppfæra fastbúnað** opnar skjáinn Uppfærsla fastbúnaðar; **Aftengjast** aftengir hnútinn. |
| **2.5.14** eða nýrri | Ekkert | — |

Útgáfustrengur sem forritið getur ekki lesið er hunsaður frekar en talinn of gamall, svo tímabundin lesning aftengir aldrei virkan hnút.

## Tengd efni

- [Tengingar](connections) — endurtenging eftir uppfærslu fastbúnaðar
- [Leiðbeiningar um flassun fastbúnaðar](https://meshtastic.org/docs/getting-started/flashing-firmware) — full yfirferð um flassun fastbúnaðar á meshtastic.org
- [Studd tæki](https://meshtastic.org/docs/hardware/devices) — athugaðu samhæfi fastbúnaðar eftir tæki
- [Algengar spurningar](https://meshtastic.org/docs/faq/) — algengar spurningar á meshtastic.org
