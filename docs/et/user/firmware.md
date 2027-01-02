---
title: Püsivara uuendused
parent: Kasutusjuhend
nav_order: 13
last_updated: 2026-12-18
description: Update your node's firmware over Bluetooth, Wi-Fi, or USB — OTA process, version channels, pre-flight checks, and recovery.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Püsivara uuendused

Hoia oma mesh-i sõlm ajakohasena uusima püsivaraga, et saada uusi funktsioone, veaparandusi ja turvauuendusi.

## Uuenduste kontrollimine

1. Ava ühendatud sõlme **Seaded** ja puuduta jaotises **Täpsemad** nuppu **Püsivara uuendus**. Kirje ilmub ainult sõlmedele, mis toetavad õhu kaudu (OTA) uuendamist.
2. Ekraan avaneb kaardiga sinu seadme kohta: selle pilt ja nimi, püsivara, mida see käitab, ning kuidas valitud väljalase võrdleb: **Ajakohane**, **Versioon X on saadaval** või **Versioon X on vanem kui see püsivara**, kui selle paigaldamine seadme versiooni alandaks. Kaardi **Täpsemad** näitab toe jaoks PlatformIO sihtmärki ja arhitektuuri.
3. Kaardi all vali väljalaskekanal. Valitud väljalaske märkmed asuvad nupu **Uuenda** all. Uuem versioon on kohe üleval ja vaikimisi valitud, ka MT_SW_FIRMWARE puhul, ning väljalaske uued plaadid ilmuvad loendisse ilma rakendust uuendamata.

![Seade kaardiga, kus uuendus on saadaval](../../assets/screenshots/firmware_radio_card.png)

Rakendus teatab ka siis, kui ühendatud sõlm on jäänud uusimast stabiilsest väljalaskest maha. Vahekaart **Ühendused** näitab kaarti **Püsivara uuendus saadaval**, mis nimetab paigaldatud ja stabiilse versiooni, ning teavitus ütleb sama üks kord sõlme ja väljalaske kohta. Nupp loeb **Uuenda**, kui rakendus saab sõlme uuendada praeguse ühenduse kaudu, ja avab ekraani Püsivara uuendus, kus stabiilne väljalase on valitud. Kui ei saa, loeb ta **Ava MT_SW_APP kirjutaja**.

## Uuendusviisid

Ekraan Püsivara uuendus valib viisi sõlme ühenduse järgi. Nupul **Uuenda** on viisi ikoon: Bluetooth, Wi-Fi või USB.

| Ühendus | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Võrk | — | Wi-Fi OTA | — |
| USB | USB-failiedastus | — | USB-failiedastus |

Kui tabelis viisi pole, ütleb ekraan, et selle ühenduse kaudu püsivara uuendusi ei toetata. Ühenda mõnel muul viisil või kasuta [veebikirjutajat](https://flasher.meshtastic.org).

### OTA (õhu kaudu) Bluetoothi kaudu

Androidi kasutajate kõige levinum uuendusviis:

> ⚠️ **Hoiatus:** Püsivara uuenduse katkestamine võib jätta sõlme käivitumisvõimetuks. Hoia telefon või arvuti läheduses ja mõlemad seadmed sisselülitatuna, kuni uuendus on lõppenud.

1. Veendu, et sõlm on ühendatud Bluetoothi kaudu.
2. Liigu ekraanile Püsivara uuendus.
3. Vali **Stabiilne**, **Alpha**, **Igaööne** või **Kohalik fail** ja seejärel soovitud püsivara versioon.
4. Kontrolli nupu kohal olevat loendit **Enne uuendamist veendu, et:** seade on laetud või vooluvõrgus, sinu telefon või arvuti jääb selle lähedale ja rakendus jääb lahti, kuni see lõpeb. Wi-Fi kaudu loeb teine rida "sinu telefon või arvuti ja seade jäävad samasse võrku", USB kaudu "kaabel jääb ühendatuks".
5. Puuduta **Uuenda**. Uuendus algab kohe. Kui **Kustuta seade uuenduse ajal** on sisse lülitatud, küsib **Kustutada ja uuendada?** enne. Valiku **Kohalik fail** korral loeb nupp **Vali kohalik fail** ja avab failivalija.
6. Oota, kuni uuendus lõpeb. Ekraan nimetab sammu, millel ta on: **Valmistan seadet ette**, **Saadan püsivara**, seejärel **Taaskäivitan seadet**. Kui rakendus suhtleb seadmega, näitab **Üksikasjad**, mida ta sel hetkel teeb.

![Kontrollloend nupu Uuenda kohal](../../assets/screenshots/firmware_checklist.png)

![Püsivara saatmine, ülekande edenemisega](../../assets/screenshots/firmware_sending.png)

Kui uuendus laadib alla, töötleb, laeb üles või kontrollib, jääb ekraan sisselülitatuks. Uuenduse ajal, sealhulgas käivituslaaduri ülevaatuse ajal, küsivad süsteemne tagasinupp või žest ja ülariba nool küsimust **Peatada uuendus?** nuppudega **Peata** ja **Jätka**. Uuendusega keskel olev sõlm jääb uuenduse režiimi, kuni lõpetad või taastad selle. Võid puudutada ka **Mängi Chirpy Hopi**, et mängida lühikest jooksumängu: puuduta hüppamiseks, libista alla kükitamiseks. Uuenduse edenemine jääb mängu kohal nähtavaks ja tagasinupp viib tagasi uuenduse ekraanile. Kui uuendus lõpeb või ebaõnnestub, mäng peatub ja pakub **Tagasi uuenduse juurde**. Sinu parim tulemus jääb sellesse seadmesse.

![Püsivara kontrollib uuendusi](../../assets/screenshots/firmware_checking.png)

Mõned plaadid tarnitakse käivituslaaduriga, mis ei saa Bluetoothi uuendust vastu võtta. Nende jaoks näitab ekraan enne alustamist hoiatuskaarti, kus on vihje plaadi kohta, kui see on olemas. **Ära näita seadme jaoks uuesti** peidab selle selle sõlme jaoks. Kui standardne nRF-käivituslaadur piirab üleslaadimise kiirust, ütleb ekraan seda üleslaadimise ajal ja uuesti edukuse ekraanil, koos lingiga Meshtastic nRF52 käivituslaaduri juurde, mis teeb Bluetoothi uuendused palju kiiremaks.

#### Kustuta seade uuenduse ajal

Kus rakendus seda pakub, ilmub nupu Uuenda kohale lüliti **Kustuta seade uuenduse ajal**. See on iga uuenduse jaoks eraldi valik ja seda ei jäeta meelde.

| Viis | Mida kustutamine teeb |
|---|---|
| BLE / Wi-Fi OTA | Lähtestab seadme tehase seadetele, kui uuendus on kontrollitud. Kõik seaded ja Bluetoothi sidumine eemaldatakse. |
| USB | Puhastab seadme välgumälu täielikult ja paigaldab seejärel valitud püsivara algusest peale. |

Kohaliku püsivarafaili või taastamisuuenduse ajal seda ei pakuta; USB-kustutus käivitab allpool oleva hooldusjada (Android ja töölaud). USB kaudu pakutakse seda ainult nRF52 ja RP2040 sõlmedele ning kui rakendus ei saa seadet ohutult kustutada, kuvatakse lüliti keelatuna koos põhjusega. Pärast seda tuleb seade uuesti seadistada ja siduda.

### Tundmatu riistvara: tüübi valimine

Kui rakendus ei saa aru, mis riistvara see on (kodutehtud plaat / PRIVATE_HW või port või seade, mis valiti ilma ühenduseta), näitab uuenduse ekraan nuppe **ESP32**, **nRF52** ja **RP2040**. Valik määrab, millist paigaldajat kasutatakse; seejärel valid oma faili. Tüüp, mida praeguse ühenduse kaudu ei saa kirjutada, on hallina. Kõik versioonid (kaabel seal, kus süsteem seda toetab). Ilma ühenduseta ilmuvad nupud alles pärast valiku **Pole loendis (DIY või muu)** tegemist mudelite loendi lõpus. Küsimus ja see kirje ilmuvad ainult kohaliku failiga, sest sellise plaadi jaoks pole allalaadimiseks midagi.

### ESP32 Bluetoothi kaudu ilma ühenduseta rakendusega

Töötav ESP32, mis pole rakendusega ühendatud, saab valida Bluetooth-seadmete loendist (vahekaart "Muu seade"), määrata mudeli ja kirjutada faili. Rakendus saadab seadmele seejärel OTA-režiimi käsu otse ja kirjutab faili Bluetoothi kaudu.

See töötab ainult siis, kui seadmel on juba OTA partitsioon (see sõltub sellest, kuidas see paigaldati; rakendus ei saa seda muuta). Ilma selleta seade keeldub ja midagi ei muutu. See ei tööta ka seadmel, kus on sisse lülitatud hallatud režiim. Kui OTA partitsiooni pole, ühenda seade kaabliga ja tee rakenduses täielik paigaldus (tehase- / täisfail, samuti oma täisfail meie levitusest). Täielik paigaldus kustutab seaded, kanalid ja võtmed, seega salvesta esmalt andmete varukoopia. Pärast seda OTA partitsioon on olemas.

### OTA Wi-Fi kaudu (võrku ühendatud ESP32)

Kui ESP32 sõlm on ühendatud võrgu kaudu, mitte Bluetoothi kaudu, pakub rakendus **Wi-Fi OTA**, mis saadab sama uuenduse TCP kaudu:

1. Ühenda sõlmega võrgu kaudu (vt [Ühendus](connections)).
2. Ava ekraan Püsivara uuendus ja vali versioon.
3. Puuduta **Uuenda**. Hoia sõlm ja oma telefon või arvuti kogu ülekande ajal samas võrgus.

Wi-Fi OTA paigaldab ESP32 rakenduse pildi, `.bin`-faili, mitte `.uf2`, mida USB-uuendus kasutab. Rakendus valib väljalaskest sinu eest õige faili.

#### Esimene kord ESP32-l MT_SW püsivaraga: täisfail (`-full.bin`)

Õhu kaudu (OTA) uuendamine sellest rakendusest töötab ESP32-l alles pärast seda, kui oled ühe korra kirjutanud spetsiaalse täisfaili (`-full.bin`).

- Kirjuta see fail veebilehelt: algne veebikirjutaja või mõni muu. Selle kirjutamine sellest rakendusest ei tööta.
- **Hoiatus:** fail kustutab seadme kõik seaded. Tee esmalt seadete varukoopia, kirjuta fail, seejärel taasta seaded.
- Pärast seda töötab iga järgmine uuendus Wi-Fi kaudu sellest rakendusest.
- Kui oled juba algse püsivara kirjutanud veebikirjutajaga ja kasutanud kustutusvalikut, on see juba tehtud ja saad kohe uuendada.
- Kui vajad oma seadme jaoks `-full.bin`-i, küsi MT_SW meeskonnalt ja ütle, milline riistvara sul on.

Sama teave kuvatakse ekraanil Püsivara uuendus, kui valid ESP32 jaoks **Kohalik fail**.

### ESP32 USB kaudu (Android ja töölaud)

**Valik ja tööriistad:** "Tarkvara uuendus" või "Täielik paigaldus"; täpsemad seaded on hammasratta taga.

**ESP32 tööriistad (Android ja töölaud).** Automaatne seadete varukoopia enne kirjutamist (saab välja lülitada), kontroll, et fail mahub partitsiooni, täielik mälu varukoopia failina, kiibi teave ja jadamonitor. Seadmel pole proovitud. Varukoopiad sisaldavad seadme võtmeid, ära jaga neid.

**Rohkem ESP32 USB valikuid.** Hammasratta taga ESP32 jaoks: tihendatud üleslaadimine (vaikimisi sees), kiirus kuni 921600, valmis aadressid lisafailide jaoks ja mälu kustutamine kinnitusega. Välgumälu suurus loetakse kiibilt. Seadmel pole proovitud.

**Puhas paigaldus väljalaskest USB kaudu.** Kui täielik paigaldus on sees, laeb rakendus seadme .factory.bin-faili ise alla. Seadmel pole proovitud.

Ühenda seade kaabliga ja ühendu sellega USB kaudu. Tavaline rakendusefail kirjutab ainult rakenduse. Tehase- ja täisfailid vajavad valikut "Täielik paigaldus". Täpsemas režiimis saab määrata aadressi, rohkem faile, välgumälu kustutada (ainult täielik paigaldus) ja kirjutada kiiremini. iPhone ja iPad seda ei luba.

### Rakendusesisene USB uuendus

Kui sinu nRF52 või RP2040 sõlm on ühendatud **USB/jadaliidese** kaudu (mitte Bluetoothi kaudu), pakub ekraan Püsivara uuendus valikut **USB-failiedastus**. Rakendus taaskäivitab seadme uuenduse režiimis ja näitab **Uuenda USB kaudu** nummerdatud sammudena: esimene, seadme viimine uuenduse režiimi, on juba tehtud, ning **Vali draiv** küsib seadme draivi, seejärel kirjutab rakendus sinna `.uf2`-faili. Töölaual loeb see samm **Salvesta püsivara** ja salvestab faili failivalija kaudu. See valik ilmub ainult USB/jadaliidese ühenduse korral. Bluetoothi kaudu seda ei ole ja ESP32 sõlmedel pole rakenduses USB-uuenduse teed.

![USB kaudu uuendus nummerdatud sammudena, nii nagu töölaud neid näitab](../../assets/screenshots/firmware_usb_steps.png)

Veebirakendus teeb sama uuenduse Web Serial kaudu: see taaskäivitab sõlme DFU režiimi ja salvestab `.uf2`-faili brauseri salvestusdialoogi kaudu; vali seal sõlme DFU draiv. Kus brauseril salvestusdialoogi pole, saabub fail allalaadimisena ja uuendus lõpeb alles siis, kui kopeerid selle sellele draivile. See on ainus uuendus, mida veebirakendus pakub; Bluetoothi uuendused ja ESP32 sõlmed vajavad Androidi või töölaua rakendust või [veebikirjutajat](https://flasher.meshtastic.org). Väljalasete loend laaditakse alla ainult saitidelt, mida püsivara server lubab, seega veebirakenduse isehostitud koopia uuendab kohalikust failist.

Tarnija nRF-käivituslaadurit, mis on antud `.zip`-failina (näiteks RAK WisBlock RAK4631), ei saa draivile kopeerida. Kasuta rakenduse käivituslaaduri uuendust või kirjuta `.zip` jadaliidese DFU tööriistaga, näiteks `adafruit-nrfutil`. Käivituslaadurit, mis on antud failina `update-....uf2`, **saab** paigaldada, kopeerides selle draivile; nii töötab ka rakenduse enda käivituslaaduri uuendus. Rakendus näitab vihjet, kui kehtib ainult jadaliidese tee.

### Tehase kustutamine ja käivituslaaduri uuendus

USB/jadaliidese ühenduse korral saab nRF52 ja RP2040 seadmed uuenduse osana tühjendada — see on eespool selles lehes kirjeldatud valik **Kustuta seade uuenduse ajal**. nRF52 seadmetel pakutakse lisaks **Uuenda käivituslaadurit**, kui plaadi jaoks on avaldatud uuendatud käivituslaadur; RP2040 seadmed ei käita Adafruiti käivituslaadurit, seega nad seda ei näe. Uuendus paigaldab kaardil nimetatud [Meshtastic nRF52 käivituslaaduri](https://github.com/meshtastic/nRF52_Bootloader) väljalaske.

Mõlemad töötavad Androidis ja töölaual (töölaual valid seadme draivi kausta). iPhone ja iPad neid ei ole — kasuta arvutis [veebikirjutajat](https://flasher.meshtastic.org).

Vali enne kumbagi püsivara versioon: rakendus peidab mõlemad, kuni väljalase on valitud, sest püsivara paigaldatakse uuesti pärast seadme tühjendamist või uue käivituslaaduri kirjutamist.

USB-kustutus ja käivituslaaduri uuendus kirjutavad järjest kaks faili, seetõttu palutakse sul valida seadme uuenduse draiv kaks korda: kord kustutamise või käivituslaaduri pildi jaoks ja siis veel kord püsivara jaoks. Iga käik näitab oma nummerdatud samme. Kustutus algab kohe, kui puudutad **Vali draiv** ja valid draivi; käivituslaaduri uuendus näitab esmalt paigaldatud ja uusimat versiooni ning midagi ei kirjutata enne, kui puudutad **Paigalda käivituslaadur**. **Jäta vahele** paigaldab püsivara uuesti ilma selleta.

Rakendus loeb valitud draivilt faili `INFO_UF2.TXT`, et kinnitada, et see on tõesti seadme uuenduse draiv, ja tuvastada plaat enne kirjutamist.

Käivituslaaduri uuenduse korral loeb rakendus paigaldatud käivituslaaduri versiooni ka failist `INFO_UF2.TXT` ja näitab seda uusima väljalaske kõrval enne kirjutamist. Kui töötav püsivara ei teata oma käivituslaaduri versiooni, ilmub paigaldatud versioon alles siis, kui seade on uuenduse režiimis taaskäivitunud. Kui need kaks ühtivad, jäetakse käivituslaadur nii, nagu on: puuduta **Järgmine**, et püsivara uuesti paigaldada. Muidu vali **Paigalda käivituslaadur**, et see kirjutada, või **Jäta vahele**, et paigaldada püsivara uuesti ilma seda muutmata.

![Paigaldatud ja uusim käivituslaadur enne kui midagi kirjutatakse](../../assets/screenshots/firmware_bootloader_review.png)

nRF52 puhul peab rakendus enne alustamist juba teadma, millist Bluetooth-virna sinu seade kasutab, sest käivituslaadurit ei saa lugeda enne, kui seade on taaskäivitunud. Kui ta ei saa virna kinnitada, keeldub ta kustutamast ja suunab sind [veebikirjutajale](https://flasher.meshtastic.org). Veebikirjutajas võib vale Bluetooth-virna valimine jätta sõlme taastatavaks ainult riistvaralise programmeerijaga.

Kui draiv on loetav, sõltub nRF52 seadme kustutamise viis selle käivituslaadurist:

- **Uuemad käivituslaadurid kustutavad end ise.** Käivituslaadur, mis kuulutab `INFO_UF2.TXT`-s tehase kustutuse toetust (OTAFIX 2.4 ja uuemad), võtab ühe plaadist sõltumatu kustutusfaili. Käivituslaadur puhastab seaded, kanalid, võtmed ja salvestatud sõlmede loendi ise, jätab paigaldatud püsivara alles ja tuleb sekund või paar hiljem tagasi uuenduse draivina püsivara faili jaoks. Sellel teel pole Bluetooth-virna valikut, mida võiks valesti teha.
- **Vanemad käivituslaadurid vajavad Bluetooth-virnaspetsiifilist kustutust.** Nendel kirjutab rakendus väikese kustutusprogrammi, mis sobib sinu seadme Bluetooth-virnaga, ja käivitab selle jadaporti kaudu. Kui draiv teatab teistsugusest virnast kui oodatud, keeldub rakendus oletamast.

Tee valib rakendus selle järgi, mida draiv teatab; sina seda ei vali.

Nagu Bluetoothi kaudu, küsib **Uuenda käivituslaadurit**, mida käivituslaadurit paigaldada (vt allpool), ja mida tagasi panna: **sinu oma .uf2-fail** või ametlik väljalase, mis kirjutatakse ainult siis, kui valid selle, pärast hoiatust.

### Käivituslaaduri versioon ja uuendus Bluetoothi kaudu

nRF52 sõlm püsivaral, mis teatab oma käivituslaaduri versiooni, näitab seda töötamise ajal. Püsivara ekraani seadmekaart näitab seejärel rida **Käivituslaadur** koos uusima väljalasdega kõrvuti, igal ühendusel. Kõik käivituslaadurid enne 2.6.0 teatavad sama väärtuse, seega need loevad **Käivituslaadur: vanem kui 2.6.0**. Sõlm, mis ei teata versiooni, ei näita rida.

Ekraan pakub **Uuenda käivituslaadurit** Bluetoothi kaudu, kui kõik need kehtivad:

- sõlm on ühendatud Bluetoothi kaudu

Pärast nupu puudutamist valid, **milline käivituslaadur** paigaldada:

- **Uusim versioon** (vaikimisi). Kui seadmel see juba on, ei kirjutata midagi.
- **Muu versioon**, ka vanemad, väljalaskete loendist, mis loetakse internetist; allalaadimine kontrollitakse kontrollsumma järgi.
- **Oma käivituslaaduri fail**: `.zip` Bluetoothi kaudu, `.uf2` USB kaudu.

Viimane allalaaditud käivituslaaduri pakett jääb rakendusse: sama saab uuesti paigaldada ilma internetita ja versioonide loend viimasest allalaadimisest jääb saadavaks. Algne püsivara laaditakse endiselt internetist alla.

Uuenduse ekraanil hoiab **Salvestatud käivituslaadurid** pakette kuni 5 mudeli jaoks (üks versioon mudeli kohta) kohtades, kus internetti pole. Salvestatud paketti kasutatakse automaatselt. Kui ilmub uuem versioon, laeb **Uuenda** selle salvestatud mudelite jaoks alla, **Asenda** vahetab mudeli teise vastu ja **Kustuta** vabastab koha. Too oma püsivarafail.

Salvestades valid **mudeli ja versiooni**. Kui ilmub uuem, küsib uuenduse ekraan, kas laadida see alla kõigi salvestatud mudelite jaoks, ühe jaoks või mitte praegu. **Käivituslaadur käsitsi** (kodutehtud nRF52 plaat või plaat ilma tuntud mudelita) lubab valida mudeli ja versiooni, laadida alla ühe korra või salvestada ja paigaldada oma püsivarafailiga. Mudeli nime ei kontrollita siis: vale valik võib seadme kasutuskõlbmatuks muuta.

**nRF kaabliga** (Android ja töölaud): nRF52 seadme puhul, kas ühendatud või loendist valitud, pakub uuenduse ekraan **Uuenda käivituslaadurit** ja **Kustuta** (ainult kustuta või kustuta ja paigalda püsivara). Rakendus taaskäivitab seadme ise uuenduse režiimi (ühendatud või portide loendist valitud); kui draiv ei ilmu, vajuta RESET kaks korda. Seejärel vali draiv. Bluetoothi kaudu saab käivituslaadurit paigaldada ka seadmele, mis on valitud ilma ühenduseta (**Uuenda käivituslaadurit**).

**nRF52 kustutus Bluetoothi kaudu (kõik versioonid).** Nupp **Kustuta** töötab ka Bluetoothi kaudu, samuti iPhone'is ja iPadis ning ilma internetita: rakendus saadab oma väikese programmi, mis puhastab nRF52840 seaded, kanalid, võtmed, sõlmede loendi ja sidumised, seejärel paigaldab püsivara või jätab seadme uuenduse režiimi. Käivituslaadurit ei puudutata; välismälu ei kustutata. Enne mis tahes kustutust (ka kaabliga) küsib rakendus teist korda ja pead linnukese ära märkima. Seadmel pole proovitud.

Uuendus: seadme taaskäivitumist draivi kirjutamise ajal ei loeta enam veana; vihje ütleb, et käivituslaaduri uuenduse ajal tuleb USB lahti ühendada. Õhukvaliteet: VOC ja NOx indeksid.

Kuni 5 ametlikku püsivara väljalaset saab väljas kasutamiseks salvestada uuenduse ekraani hammasratta all; kaabliga pakub rakendus püsivara paigaldamist pärast käivituslaadurit.

Kustutusfailid salvestatakse käivituslaaduritega koos hammasratta all.

Ekraanil on üks nupp **Uuenda käivituslaadurit**; mudeli ja versiooni käsitsi valimine avaneb selle aknast (Bluetoothi kaudu kohe). **Kustuta** on hallina, kui seda ei saa kasutada.

Bluetoothi kaudu taaskäivitab nupp **Uuenda käivituslaadurit** seadme ise uuenduse režiimi (kõik versioonid).

Salvestatud käivituslaadurid avanevad uuenduse ekraani ülaribal oleva **hammasratta** alt, mis tahes seadmega (ka ESP32) või ilma.

**Hoiatus:** vale, vigane või vanem käivituslaadur võib seadme püsivalt kasutuskõlbmatuks muuta. Muu versioon või oma fail nõuab kinnitust "Ma mõistan riski". Rakendus ei saa kontrollida, kas sinu fail sobib plaadile.

Rakendus küsib ka, mida paigaldada pärast käivituslaadurit: **sinu oma OTA .zip-fail** või algne väljalase. Algset paigaldatakse ainult siis, kui valid selle, pärast hoiatust, et teine püsivara (nt MT_SW_FIRMWARE) kaotaks osa funktsioone. Kui seade töötab uuemat püsivara kui ametlikud, pakutakse ainult sinu oma faili.

Ühenda USB-kaabel enne alustamist lahti. Kui kaabel on ühendatud, ilmub uus käivituslaadur uuenduse draivina, mitte Bluetoothi kaudu, ja rakendus ei saa püsivara saata.

Rakendus saadab uue käivituslaaduri Bluetoothi kaudu, seejärel paigaldab sinu faili või algse väljalaske, sest käivituslaaduri kirjutamine kustutab selle. Kogu uuendus võtab umbes 10 minutit. Pärast seda näitab rida **Käivituslaadur** uusimat väljalaset.

Enne kirjutamist kontrollib rakendus allalaadimist ja loeb käivituslaaduri järgi plaadi nime. Kui pakett kontrollimisest läbi ei kuku, ei kirjutata midagi. Bluetoothi kaudu töötab uuendus ainult käivituslaaduril, mis kasutab Legacy DFU-d. Igal muul katkeb uuendus, midagi ei kirjutata ja rakendus proovib seadme püsivarasse tagasi viia. Kui see jääb uuenduse režiimi, vaata [Uuendus on kinni jäänud](#uuendus-on-kinni-jäänud). Kui käivituslaadur nimetab teise plaadi või ei nimeta ühtegi, ei kirjutata midagi ja sõlm taaskäivitub oma püsivarasse.

Sõlm, mis ei tule Bluetoothi kaudu tagasi pärast käivituslaaduri kirjutamist, saab lõpetada kummagi viisiga: paigalda püsivara selle uuenduse draivilt USB kaudu või ühenda lahti, lähtesta ja kasuta vahekaardil **Ühendus** nuppu **Jätka püsivara uuendust**.

### Mida nRF52 käivituslaadur teeb

Meshtastic nRF52 käivituslaadur versioon 2.6.0 ja uuemad teevad järgmist, kui uuenduse draiv on üleval.

- **Varukoopia.** Draivil olev `CURRENT.UF2` on paigaldatud püsivara koopia. Kopeeri see varukoopiaks ära või tagasi draivile, et uuesti paigaldada.
- **Ekraan.** Sõlmel, millel on ekraan, on pealkiri BOOTLOADER, ERASE, WRONG FILE või NO FIRMWARE ja edenemisriba näitab kopeerimist.
- **Vearaport.** Pärast tõrget salvestab käivituslaadur selle ühe korra ning rakendus näitab **Käivituslaadur teatas veast:** koos väärtustega `id`, `pc` ja `info`, kui ta esimest korda USB-uuenduse ajal draivi loeb.
- **Vale fail.** Püsivarafail, mida plaat ei saa vastu võtta, lükatakse tagasi kui WRONG FILE.
- **Katkestatud kopeerimine.** Kui kaabel tõmmatakse kopeerimise keskel välja, pole sõlmel püsivara. Ühenda uuesti ja kopeeri püsivara veel kord.
- **Ootamine.** Pärast 6 minutit ilma uuenduse tegevuseta käivitab sõlm, millel on püsivara, selle. Sõlm ilma püsivarata ootab edasi.
- **Ühe nupuga plaadid.** T1000-E ja MeshTracker X1 pole lähtestusnuppu. Hoia nuppu umbes 3 sekundit all, kui sõlm sisse lülitub, et siseneda uuenduse režiimi. Väljumiseks ilma faili kopeerimata eemalda draiv arvutist. Rakenduse USB-uuendus nuppu ei vaja.

### Muud kirjutamisvõimalused

Taastamiseks või kui pole saadaval ei OTA ega rakendusesisene USB:
- Kasuta [Meshtastic veebikirjutajat](https://flasher.meshtastic.org)
- Või [Meshtastic CLI tööriista](https://meshtastic.org/docs/getting-started/flashing-firmware) töölaual

## Väljalaskekanalid

| Kanal | Kirjeldus |
|---------|-------------|
| Stabiilne | Soovitatav enamikule kasutajatele; testitud väljalasked |
| Alpha | Eelvaate väljalasked; võivad sisaldada vigu |
| Kohalik fail | Kirjuta sinu enda valitud püsivarafail allalaaditud väljalaske asemel. Nupp loeb **Vali kohalik fail** ja rakendus palub enne kirjutamist kinnitada faili nime |

## Uuendusele eelnev kontrollloend

Enne uuendamist:
- [ ] Aku üle 50%, soovitatav. Rakendus ise keeldub uuenduse alustamisest ainult siis, kui sõlm teatab 10% või vähem
- [ ] Stabiilne ühendus viisiga, mida uuendad: Bluetooth, Wi-Fi või USB
- [ ] Märgi üles praegused seaded (need võivad suurte versioonimuutuste korral lähtestuda)
- [ ] Vaata väljalaske märkmeid katkestavate muudatuste suhtes
- [ ] Uuenda MT_SW rakendust ise enne püsivara uuendusi või nendega koos, et tagada ühilduvus

## Pärast uuendust

Pärast püsivara kirjutamist kontrollib rakendus uuenduse ja ootab, kuni seade tuleb tagasi võrku:

![Seade taaskäivitub, rakendus ootab, et see uuesti ühenduks](../../assets/screenshots/firmware_verifying.png)

Kui uuendus õnnestub:
- Sõlm taaskäivitub automaatselt
- Bluetoothi ühendus luuakse uuesti
- Kontrolli, et seaded on alles
- Kinnita uus versioon seadmekaardil ekraani Püsivara uuendus ülaosas — see on näha ka sõlme üksikasjade lehel ja ekraanil Ühendused

![Püsivara uuendus õnnestus](../../assets/screenshots/firmware_success.png)

## Tõrkeotsing

### Uuendus on kinni jäänud

Kui uuendus näib külmunud:
- Anna sellele minut aega. Pärast pildi kirjutamist ootab rakendus kuni **60 sekundit**, et sõlm tuleb tagasi ja teataks oma uuest versioonist, seega kontrollimise sammu paus on oodatav.
- Kui see on pärast seda ikka kinni, lülita sõlm välja ja uuesti sisse.
- Proovi uuendust uuesti.

Teade **Kontrollimise aegumine. Seade ei ühendunud õigeks ajaks uuesti.** tähendab, et pilt kirjutati, kuid sõlm ei tulnud selle aja jooksul tagasi. **Proovi uuesti** ootab sõlme uuesti ilma midagi kirjutamata ja **Valmis** lahkub ekraanilt. Kui sõlm ikka ei tule tagasi, lülita see välja ja uuesti sisse, seejärel ava ekraan Püsivara uuendus ja kontrolli versiooni seadmekaardil enne uuenduse uuesti käivitamist.

### Uuendus ei lõppenud

Kui uuendus peatub, ütleb ekraan **Uuendus ei lõppenud** koos sellega, mida järgmiseks teha. Kui ainus selgitus on tehniline viga, ütleb ta, et uuendus peatus enne lõppu, ja **Üksikasjad** näitab seda viga. **Proovi uuesti** kontrollib sõlme uuesti; kui Bluetoothi uuendus jättis sõlme ootama uuenduse režiimis, pakub ekraan selle asemel taastamisuuendust.

![Püsivara uuenduse viga](../../assets/screenshots/firmware_error.png)

### Sinu seade ei läinud uuenduse režiimi

nRF52 seade vanema kui 2.6.0 käivituslaaduriga taaskäivitub sageli kohe tagasi oma püsivarasse, kui Bluetoothi uuendus palub tal oodata uuenduse režiimis. Ekraan ütleb seda, kui kõik need kehtivad: seade võttis vastu Bluetoothi uuenduse taaskäivitamise päringu, ühtegi skaneerimist ei leidnud seda uuenduse režiimis, selle käivituslaadur on vanem kui 2.6.0 või teatamata, ja rakendusel on selle plaadi jaoks uuem käivituslaadur. Uuenda käivituslaadurit USB kaudu ja proovi Bluetoothi uuendust uuesti: Androidis ühenda seade rakendusega kaabliga ja puuduta **Püsivara uuendused** all nuppu **Uuenda käivituslaadurit**; arvutist järgi juhendit [Uuenda nRF52 käivituslaadurit](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), mille **Vaata lähemalt** avab. Kui käivituslaadur on juba ajakohane, unusta seade telefoni Bluetoothi seadetes, seo uuesti ja proovi uuesti: vananenud sidumine võib samuti takistada uuenduse režiimi minekut.

### Seade ei käivitu pärast uuendust

Bluetoothi uuendus, mis peatub pooleli, võib jätta sõlme ootama käivituslaaduri režiimis. Kui rakendus on lahti ühendatud, näitab vahekaart **Ühendus** siis kaarti **Lõpeta uuendamine**, mis nimetab sõlme. Puuduta **Jätka püsivara uuendust** ja hoia sõlm läheduses, et rakendus saaks selle uuesti kirjutada, või sulge kaart, kui uuendust ei saa telefonist lõpetada.

Kui rakendus ütles, et Bluetoothi uuendust ei saanud lõpetada, järgi antud juhist: ühenda sõlm USB kaudu ja salvesta püsivara selle uuenduse draivile. Ka jadaliidese DFU tööriist, nagu `adafruit-nrfutil`, töötab arvutist. Standardne nRF käivituslaadur ei suuda katkenud õhu kaudu uuendust usaldusväärselt lõpetada.

Meshtastic nRF52 käivituslaadur 2.6.0 ja uuemad suudavad katkenud Bluetoothi uuendust alustada uuesti, ja see, kus sõlm ootab, sõltub selle toitest:

- Akutoitel ootab see Bluetoothi uuendust, nii et **Jätka püsivara uuendust** saab sinna jõuda.
- Arvutiga ühendatuna näitab see NO FIRMWARE ja tuleb üles oma uuenduse draivina, mitte Bluetoothi kaudu. Kopeeri oma plaadi püsivara `.uf2` draivile või kasuta [veebikirjutajat](https://flasher.meshtastic.org). Jätkamiseks Bluetoothi kaudu eemalda see vooluvõrgust. Rakenduse USB-uuendus ei saa siin alata.

Muidu, kui sinu sõlm ei käivitu:
1. Proovi ühendada USB kaudu arvutiga
2. Kasuta veebikirjutajat taastamise/DFU režiimis
3. Kirjuta teadaolevalt töötav püsivara versioon
4. Vaata algse projekti Discordist seadmepõhiseid taastamisjuhiseid

### Ühilduvuse hoiatused

Ühendamisel võrdleb rakendus sõlme püsivara kahe piiriga ja reageerib kummalegi erinevalt:

| Püsivara versioon | Mida näed | Mis juhtub |
|---|---|---|
| Alla **2.3.15** | **Vajalik püsivara uuendus.** | Rakendus katkestab ühenduse sõlmega. See ei tööta selle vana püsivaraga. |
| **2.3.15** kuni, kuid mitte kaasa arvatud **2.5.14** | **Vajalik püsivara uuendus** | Sõlm jääb ühendatuks, kuid dialoog blokeerib ülejäänud rakenduse, kuni püsivara on uuendatud. See nimetab paigaldatud, minimaalse ja uusima stabiilse versiooni. **Uuenda püsivara** avab ekraani Püsivara uuendus; **Katkesta ühendus** lahutab sõlme. |
| **2.5.14** või uuem | Mitte midagi | — |

Versiooni stringi, mida rakendus ei oska lugeda, ei käsitleta liiga vanana, nii et ajutine lugemisviga ei katkesta töötava sõlme ühendust.

## Seotud teemad

- [Ühendus](connections) — uuesti ühendamine pärast püsivara uuendust
- [Püsivara kirjutamise juhend](https://meshtastic.org/docs/getting-started/flashing-firmware) — täielik püsivara kirjutamise juhend meshtastic.org-is
- [Toetatud seadmed](https://meshtastic.org/docs/hardware/devices) — kontrolli püsivara ühilduvust seadmete kaupa
- [KKK](https://meshtastic.org/docs/faq/) — levinud küsimused meshtastic.org-is
