---
title: Seaded — Seade ja kasutaja
parent: Kasutusjuhend
nav_order: 7
last_updated: 2026-12-18
description: Configure your node hardware, LoRa presets, user profile, position sharing, power management, and security.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Seaded — Seade ja kasutaja

Seadista oma sõlme kasutajatunnus, piirkond ja LoRa-parameetrid, asukoha- ja toitekäitumine, võrgu- ja Bluetooth-ühendus ning turvaseaded.

## Kuidas need ekraanid toimivad

Kõik siin on ekraanil **Seaded**. **Kasutaja**, **LoRa**, **Kanalid** ja **Turvalisus** on seal otse loetletud jaotises **Seadistus**. **Seade**, **Asukoht**, **Toide**, **Võrk**, **Ekraan** ja **Bluetooth** on ühe taseme võrra allpool, jaotises **Seaded → Seadme seadistus**. **Võrk** ilmub ainult sõlmedele, millel on WiFi või Ethernet, ja **Bluetooth** ainult sõlmedele, millel on Bluetooth.

Ekraani **Seaded** ülaosas olev väli **Otsi seadeid** leiab seade nime, kirjelduse või seotud termini järgi, näiteks *ttl* **Hüpete piirang** puhul. Tulemuse valimine avab ekraani, kus seade asub, kerib selle juurde ja tõstab selle hetkeks esile. Kui haldad kaugsõlme, jätab tulemustest välja selle telefoni enda rakenduse seaded.

Kui ükski sõlm pole ühendatud, avanevad ekraanid ikka ja näitavad viimati sinu sõlmest loetud seadeid rea *Ühenda seade, et neid seadeid muuta.* all. Juhtelemendid on keelatud, kuni sõlm ühendub.

Seadetes kasutatakse tavalisi juhtelemente — rippmenüüd, lülitid ja liugurid:

| Juhtelement | Ekraanipilt |
|---------|------------|
| Rippmenüü | ![Rippmenüü seade, laiendatud valikute loendiga](../../assets/screenshots/settings_dropdown.png) |
| Lüliti | ![Lüliti seade sisselülitatud asendis](../../assets/screenshots/settings_switch.png) |
| Liugur | ![Liugur seade praeguse numbrilise väärtusega](../../assets/screenshots/settings_slider.png) |

## Kasutaja seaded

### Kasutajaprofiil

Jaotises **Seaded → Kasutaja**. Ekraan näitab ka kirjutuskaitsega **Sõlme ID** ja **Riistvaramudel**.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Litsentsitud raadioamatöör (Ham) | Lülita sisse, kui sul on raadioamatööri luba. Sisselülitamine nõuab kinnitusdialoogi, sest litsentsitud režiim eemaldab kanalite krüpteerimisvõtmed ja saadab kogu liikluse lihtsa tekstina. Püsivaral, mis allkirjastab pakette, lisab kokkuvõte, et allkirjastatud sõlmeteave seob sinu kutsungi sõlme võtmega, kuid ei tõesta, et sul on luba, ning et allkirjastamine tuvastab muudatused, kuid ei muuda liiklust privaatseks ega peata taasesitust. Oma sõlmel muudab see seejärel nime **Pikk nimi** sildi **Kutsung** vastu (kuni 7 märki) ning lisab eraldi, valikulise välja **Pikk nimi**, mis lisatakse kutsungile. Kaugadministreerimisel jääb väli **Pikk nimi** | Väljas |
| Pikk nimi | Nimi, mida sinu sõlm edastab. Kuni 24 baiti püsivaral 2.8 või uuemal ja 39 vanemal püsivaral. Teise sõlme nime muutmiseks ainult sel seadmel vaata [Kuvanimed](nodes#kuvanimed) | Püsivara määrab |
| Lühinimi | Kuni neli märki | Püsivara määrab |
| Olekusõnum | Lühike avalik vabateksti olek, mida teised sõlmed näevad sinu sõlme kõrval; kuni 80 baiti, tühjendatakse väljal oleva **✕**-nupuga. Sõlm edastab selle kärgvõrku, kui muudad seda, ja uuesti iga 12 tunni järel. Vajab püsivara 2.7.20 või uuemat, muidu puudub | Tühi |
| Sõnumivastuvõtmatu | Märgib sõlme jälgimata või infrastruktuurina, kellele ei tohiks keegi sõnumit saata. Rakendus näitab seda sõlmede loendis ikooniga. Muutmiseks on vaja püsivara 2.6.9 või uuemat | Väljas |

### Muudatuste rakendamine

Muudatuse tegemisel ilmub allservas riba. **Loobu** viskab muudatuse minema ja teine nupp kirjutab selle sõlme: ekraanidel, mida püsivara rakendab taaskäivitusega — Asukoht, Võrk, Bluetooth, Turvalisus ja enamik moodulite ekraane — on nupu tekst **Salvesta ja taaskäivita**, kõigil teistel **Salvesta**.

Olekusõnum salvestatakse sama nupuga **Salvesta**, kuid see ei taaskäivita sõlme kunagi — ja nagu kogu see ekraan, saab seda muuta ka kaugsõlmel, mida haldad. Oma sõlme jaoks on ühendatud olekus otsetee: puuduta oma sõlme [sõlmede loendis](nodes.md) ja hoia all ning vali **Uuenda olekut**. Vanemal püsivaral ja ühenduseta sõlmel otseteed pole — väli ise on ikka tee sinna.

## Seadme seadistus

Jaotises **Seaded → Seadme seadistus → Seade**. Need seaded määravad sõlme rolli kärgvõrgus ja selle kohaliku riistvara käitumise.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Nupu GPIO / Summeri GPIO | Täpsemad: millistele kontaktidele on kasutajanupp ja PWM-summer ühendatud | 0 (plaadi vaikeväärtus) |
| Seadme roll | Sõlme käitumine: **Client**, **Client Mute**, **Client Hidden**, **Client Base**, **Router**, **Router Late**, **Tracker**, **Sensor**, **TAK**, **TAK Tracker** või **Lost and Found**. Valitud rolli kirjeldus ilmub välja alla. Kui valid **Router** või **Router Late**, avaneb dialoog, kus kinnitad, et oled lugenud seadmerolli juhised, enne kui **Nõustun** muutub aktiivseks | Client |
| Keela LED-i südamelöök | Juhib vilkuvat olek-LED-i. Vaatamata sildile on lüliti sees, kui LED vilgub | Sees (LED vilgub) |
| Topeltpuudutus nupuna | Käsitle kiirendusanduril topeltpuudutust nupuvajutusena | Väljas |
| Sõlme info edastamise intervall | Kui tihti sõlm end uuesti teatab. Rippmenüü fikseeritud intervallidega: **Määramata**, seejärel 3 kuni 72 tundi | 3 tundi |
| Edastusrežiim | Millised paketid sõlm edastab: **Kõik**, **Kõik ilma dekodeerimiseta**, **Ainult kohalik**, **Ainult tuntud**, **Mitte ükski** või **Ainult põhilised portnumbrid**. Valitud režiimi kirjeldus ilmub välja alla. **Mitte ükski** ei ole lubatud rollidega Router | Kõik |
| Ajavöönd | POSIX-i ajavööndi string kuupäevadeks sõlme ekraanil ja logis. **Kasuta selle seadme ajavööndit** täidab selle rakendust käivitava telefoni või arvuti järgi ja **✕** tühjendab selle | Tühi |
| Kolmikklõps kiirpinguks | Saada asukoht peamisel kanalil, kui kasutajanuppu vajutatakse kolm korda järjest | Sees |

## LoRa seadistus

Jaotises **Seaded → LoRa**. Need seaded määravad, kus ja kuidas sõlm edastab. Piirkond, eelseade ja käsitsi modemi seaded on kaardil **Valikud**. Ülejäänud on kaardil **Täpsemad**.

> ⚠️ **Oluline:** Töötamine ilma õige piirkonnata võib rikkuda kohalikke raadiosagedusnõudeid. Üksikasjad leiad meshtastic.org-i [piirkonna seadistamise juhendist](https://meshtastic.org/docs/getting-started/initial-config).

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Ribalaius (kHz) | Ainult käsitsi režiim: kanali ribalaius kHz-des, sisestatakse otse. 2,4 GHz piirkonnas pakub rakendus selle asemel loendit ribalaiustest, mida sinu sõlm toetab, ülal **Vaikimisi (812,5 kHz)**. Salvestatud väärtus, mis sellel loendil pole, kuvatakse kui *Toetamata* ja blokeerib salvestamise, kuni valid toetatud väärtuse | Eelseadest |
| Kodeerimismäär | Ainult käsitsi režiim: 5 kuni 8, murdu 4/n nimetaja. Rohkem liiasust maksab õhuaega | Eelseadest |
| Kodeerimismäära alistamine | Ainult eelseadete režiim, püsivara 2.7.18 või uuem: tõstab eelseadete kodeerimismäära veakindluse suurendamiseks, hoides ribalaiust ja hajutustegurit. Pakutakse ainult määrasid, mis on eelseadest kõrgemad; eelseadet, mis on juba 4/8, pole üldse. Sama eelseadet kasutavad sõlmed kuulevad ikka üksteist, kuid iga pakett kestab õhus kauem ja kasutab rohkem töötsüklit. Lülitumine eelseadele, mis juba vastab alistamisele, lähtestab selle eelseade vaikeväärtusele | Eelseade vaikimisi |
| Sageduse alistamine | Alistab arvutatud töösageduse otse, MHz-des. Ei nihuta arvutatud väärtust. Kui see on 0, näitab väli arvutatud sagedust ja selle kõrval **Automaatne** | 0 (kasuta arvutatud) |
| Sageduspesa | Milline pesa piirkonna ribast kasutada. Väärtusel 0 valib piirkond pesa, tavaliselt peamise kanali nime järgi, ja väli näitab seda pesa koos **Automaatne** märgiga | 0 (automaatne) |
| Hüpete piirang | Mitu korda võib sõnumit korrata, enne kui seda enam ei edastata, 0 kuni 7 | 3 |
| Ignoreeri MQTT-d | Hülga paketid, mis tulid MQTT kaudu, mitte õhu kaudu. Püsivara lülitab selle sinu eest sisse, kui seadistad piirkonna, millel on töötsükli piirang — EL-i sagedusalad, Tai ja Ukraina 433 | Väljas, kuni seadistad piirkonna töötsükli piiranguga |
| MQTT-le lubatud | Luba lüüsidel edastada sinu paketid MQTT-le | Väljas |
| Alista töötsükkel | Ignoreerib piirkonna töötsükli piirangu. Enamikus piirkondades on see keelatud; lülita sisse ainult seal, kus sinu luba seda lubab | Väljas |
| PA ventilaator keelatud | Lülita võimendi ventilaator välja. Näidatakse ainult riistvaral, millel see on | Väljas |
| Eelseaded | Kiiruse ja ulatuse kompromiss, loetletud täisnimega, näiteks **Long Range - Fast**. Vt [Modemi eelseaded](#modemi-eelseaded) | Long Fast. Kui püsivaral 2.8 või uuem sõlm seatakse esmakordselt piirkonnale Ameerika Ühendriigid, valib rakendus Long Turbo |
| Piirkond | Sagedusalade regulatiivne piirkond. Peab seadistama enne edastamist. Püsivaral 2.8 või uuemal loob esimene seatud piirkond ka sõlme identiteedivõtme ja annab sellele uue sõlme numbri | Määramata (tuleb seadistada) |
| RX võimendus | Lisavõimendus vastuvõtul SX126x raadiotel; maksab natuke voolu | Sees |
| Hajutustegur | Ainult käsitsi režiim: 5 kuni 12. Suurem hajutab kaugemale, kuid aeglasemalt. SX127x (RF95) raadiotel püsivara ei aktsepteeri 5 ega 6 ja kasutab selle asemel 11 | Eelseadest |
| Edastus lubatud | Selle väljalülitamine muudab sõlme ainult vastuvõtvaks | Sees |
| Edastusvõimsus | dBm-ides. 0 kasutab piirkonnale lubatud suurimat võimsust, mis sobib enamikule sõlmedele | 0 (piirkonna maksimum) |
| Läbipaistev režiim | Muudab sõlme teise programmi, näiteks meshtasticd, jaoks lihtsaks LoRa-modemiks. Rakendus palub enne sisselülitamist kinnitust, sest sõnumid, asukohad, sõlmede uuendused ja kaugadministreerimine rakendusest sel ajal ei tööta. Seda saab muuta ainult sõlmel, millega oled ühendatud; kaugsõlm, millel see on sees, näitab seda ainult lugemiseks, sest kaugadministreerimine ei jõua läbipaistvas režiimis olevale sõlmele. Püsivara, mis seda ei toeta, ignoreerib seadet ja salvestamine teatab sellest. Vt [Läbipaistev režiim](connections#läbipaistev-režiim) | Väljas |
| Kasuta eelseadet | Lülita välja, et seada **Hajutustegur**, **Kodeerimismäär** ja **Ribalaius** käsitsi, mitte võtta neid modemi eelseadest | Sees |

Eelseadete loend on filtreeritud ka vastavalt sellele, mida sinu piirkond seaduslikult lubab, nii et ühes piirkonnas lubatud eelseade ei ilmu teises. Piirkonna muutmine võib seetõttu muuta sinu praeguse eelseade lubamatuks — rakendus parandab selle sinu eest, lülitades piirkonna enda vaikeväärtusele, ega jäta kasutamatut seadet alles. Piirkondade loend ise on filtreeritud sellega, mida sinu püsivara toetab, seega piirkonnad, mis on lisatud versioonis 2.8, ilmuvad ainult versioonil 2.8 või uuemal koos piirkonnaga, mis sõlmel juba on.

Mõned piirkonnad on raadioamatööride eraldised, kus eelseadeid tohivad kasutada ainult litsentsitud operaatorid. Püsivaral 2.8 või uuemal teab rakendus, millised piirkonnad need on, ja muudab kogu loendi **Eelseaded** halliks, kuni **Litsentsitud raadioamatöör (Ham)** on seadistatava sõlme jaoks sisse lülitatud; väli all ütleb seda, kui loend on hallis.

### Modemi eelseaded

Eelseaded Lite, Narrow, Medium Turbo ja Tiny vajavad püsivara 2.8 või uuemat — rakendus peidab need vanemal sõlmel.

Selles tabelis on lühinimed. Rippmenüü **Eelseaded** kirjutab igaühe välja, näiteks **Long Range - Fast**, **Short Range - Turbo** ja **Lite - Slow**.

Väärtused **SNR-i piir** on tahtlikult negatiivsed. LoRa suudab dekodeerida signaale *alla* müratasemi, seega rangem (negatiivsem) piir tähendab, et eelseade talub nõrgemat ja mürarikkamat signaali (suurem ulatus). Täielik selgitus on lehel [Kuidas signaalimõõtja töötab](signal-meter).

| Eelseade | Ulatus | Kiirus | SNR-i piir | Sobib kõige paremini |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kbps | −7,5 dB | Tihe linn nähtava otseühendusega; andmemahukad rakendused |
| Short Fast | ~3 km | 10,9 kbps | −7,5 dB | Linnaosad; hooned mõne ploki ulatuses |
| Short Slow | ~5 km | 6,25 kbps | −10 dB | Eeslinna lühiulatus; mõõdukas hoonete tihedus |
| Medium Fast | ~5 km | 3,52 kbps | −12,5 dB | Eeslinnad; mõõdukas hoonete tihedus |
| Medium Slow | ~8 km | 1,95 kbps | −15 dB | Eeslinn/maa; mõõdukas ulatus aeglasema kiirusega |
| Long Turbo | ~10 km | 1,34 kbps | −17,5 dB | Sama ulatus kui Long Fast, kuid 500 kHz ribalaiusega; kiirem läbilaskevõime |
| Long Fast | ~10 km | 1,1 kbps | −17,5 dB | **Üldine kasutus (vaikimisi)** — tasakaalustatud ulatus ja kiirus |
| Long Moderate | ~20 km | 0,34 kbps | −17,5 dB | Maaelu mõne maastikuga; aeg-ajalt kasutamine |
| Lite Fast | ~5 km | 1,76 kbps | −12,5 dB | EL-i 866 MHz SRD-riba (125 kHz BW); võrreldav Medium Fastiga |
| Lite Slow | ~10 km | 0,98 kbps | −15 dB | EL-i 866 MHz SRD-riba (125 kHz BW); võrreldav Long Fastiga |
| Narrow Fast | ~5 km | 2,28 kbps | −7,5 dB | EL-i 868 MHz riba (62,5 kHz BW); väldib häireid teiste seadmetega |
| Narrow Slow | ~10 km | 1,30 kbps | −10 dB | EL-i 868 MHz riba (62,5 kHz BW); võrreldav Long Fastiga |
| Medium Turbo | ~5 km | 7,0 kbps | −12,5 dB | Nagu Medium Fast, kuid 500 kHz ribalaiusega; kõigis piirkondades ei ole lubatud. Vajab püsivara 2.8 või uuemat |
| Tiny Fast | ~10 km | 0,68 kbps | −7,5 dB | Amatöörribad, mis piiravad hõivatud ribalaiust; need eelseaded kasutavad 15,6 kHz. Vajab püsivara 2.8 või uuemat, SX126x või SX127x raadiot ja TCXO-d ±5 ppm või parem |
| Tiny Slow | ~20 km | 0,33 kbps | −10 dB | Samad ribapiirangud nagu Tiny Fastil, pikem ulatus. Sama püsivara, sõlme ja TCXO nõuded |
| Long Slow | ~30 km | 0,18 kbps | −20 dB | Aegunud. Veel valitav, kuid võidakse tulevases püsivaraväljaandes eemaldada |
| Very Long Slow | ~40+ km | 0,09 kbps | −20 dB | Aegunud. Püsivara 2.6.5 ja uuemad seda enam ei toeta |

#### Modemi eelseade valimine

Modemi eelseade juhib põhilist kompromissi **ulatuse** ja **andmekiiruse** vahel:

- **Aeglasemad eelseaded** kasutavad rohkem hajutust, mistõttu signaale saab dekodeerida nõrgemal signaali tasemel (madalam SNR-i piir). See tähendab pikemat ulatust, kuid vähem baite sekundis.
- **Kiiremad eelseaded** pakuvad rohkem andmeid igas edastuses, kuid vajavad dekodeerimiseks tugevamat signaali.

**Praktilised soovitused:**

- **Linna kärgvõrk (palju sõlmi, lühikesed vahemaad):** Kasuta **Long Fast** (vaikimisi) või **Short Fast**. Suurem kiirus tähendab vähem õhuaja ummikut, kui paljud sõlmed jagavad kanalit.
- **Maaelu/hõre kärgvõrk (vähe sõlmi, pikad vahemaad):** Kasuta **Long Moderate**. Kui sõlmed on kaugel, on ulatus olulisem kui kiirus.
- **EL-i 866/868 MHz regulatiivne vastavus:** Kasuta **Lite Fast**, **Lite Slow**, **Narrow Fast** või **Narrow Slow** — need on optimeeritud EL-i SRD/868 MHz sagedusaladele kitsamate ribalaiustega.
- **Püsivad infrastruktuurilingid:** Kasuta **Short Turbo** või **Long Turbo** kindlate punkt-punkti lingide jaoks hea antenni ja nähtava otseühendusega.
- **Segakeskkonnad:** Jää **Long Fast** juurde — see on kogukonna vaikeväärtus ja tagab ühilduvuse teistega sinu piirkonnas.

Kõik sama kanali sõlmed peavad kasutama sama modemi eelseadet. Erinevate eelseadetega sõlmed ei saa omavahel suhelda isegi siis, kui neil on sama sagedus ja krüpteerimisvõti.

Vahemiku hinnangud tabelis [Modemi eelseaded](#modemi-eelseaded) eeldavad tasast maastikku ja tagasihoidlikke antenne. Kõrgusest saadav eelis (mäetipp, katus) suurendab tõhusat ulatust oluliselt. Hästi paigutatud Router eelseadega Long Fast võib sageli ületada maapinnal oleva sõlme eelseadega Long Slow.

## Ekraani seadistus

Jaotises **Seaded → Seadme seadistus → Ekraan**. Need juhivad **sõlme enda ekraani**, mitte rakenduse ekraani.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| 12-tunnine kell | Näita sõlme kella 12-tunnisena, mitte 24-tunnisena | Väljas |
| Alati põhja poole | Näidatakse ainult vanemal kui 2.7.1 püsivaraga sõlmel või kui seade on veel sees. Püsivara 2.7.1 ja uuemad seda ignoreerivad: kompassi stiil valitakse sõlmel, selle menüüs **Kompass** | Väljas |
| Paks pealkiri | Joonista ekraani pealkiri paksus kirjas | Väljas |
| Karusselli intervall | Kui tihti sõlm liigub iseseisvalt järgmisele ekraanile: **Määramata** (mitte kunagi) või 15 sekundit kuni 15 minutit | Määramata |
| Kompassi suund | Pöördenihe kompassiroosile: **0°**, **90°**, **180°** või **270°**, igaühega variant **Ümber pööratud** | 0° |
| Ekraanirežiim | Ekraani paigutus: **Vaikepaigutus 128x64 ekraanile**, **Optimeeritud 2-värvilistele ekraanidele**, **Ümberpööratud ülariba 2-värvilistele ekraanidele** või **TFT täisvärvilised ekraanid** | Vaikimisi, või värviline sõlmedel, millel on värviekraan |
| Ekraani ühikud | **Meetriline** või **Inglise** ühikud sõlme ekraanil | Meetriline |
| Pööra ekraani | Pööra ekraan ümber pööratud paigalduse jaoks | Väljas |
| Pikad sõlmenimed | Näita sõlme ekraanil täisnimesid lühinimede asemel. Näidatakse alates püsivarast 2.7.13 | Väljas |
| Sõnumimullid | Joonista sõnumid sõlme ekraanile mullidena. Näidatakse alates püsivarast 2.7.19 | Sees värviekraanil, mis on 200 pikslit või suurem, muidu Väljas |
| OLED-i tüüp | Alistab automaatse OLED-i tuvastuse: **Tuvasta automaatselt**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** või **SH1107 pööratud** | Tuvasta automaatselt |
| Ekraan sees | Kui kaua ekraan põleb pärast nupuvajutust või vastuvõetud sõnumit: 15 sekundit kuni 1 tund või **Alati sees** | 10 minutit |
| Äratus puudutusel või liigutusel | Süüta ekraan, kui sõlme puudutatakse või liigutatakse. Vajab kiirendusandurit | Väljas |

## Asukoha seadistus

Jaotises **Seaded → Seadme seadistus → Asukoht**. Need seaded määravad, kust sõlme asukoht tuleb ja kui tihti seda jagatakse.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Edastuse intervall | Pikim aeg, mille sõlm läbib ilma oma asukohta edastamata: **Määramata** või 1 minut kuni 72 tundi | 1 tund |
| Fikseeritud asukoht | Edasta käsitsi sisestatud **Laiuskraad**, **Pikkuskraad** ja **Kõrgus** elava GPS-i asukoha asemel. **Määra selle seadme asukoha järgi** täidab need rakendust käivitavast telefonist või brauserist. Androidis, kui rakendusel puudub täpse asukoha luba, küsib see kõigepealt luba ja te valite täpse või ligikaudse. Nupp, mis määrab fikseeritud asukoha teie asukoha järgi, töötab nüüd ka arvutis. | Väljas |
| GPS-i lubamise GPIO / GPS-i vastuvõtu GPIO / GPS-i edastuse GPIO | Täpsemad: kontaktid, millele lisa-GPS-moodul on ühendatud. Peidetud plaatidel, mille tootja on GPS ise ühendanud, välja arvatud juhul, kui kontaktil on juba väärtus | 0 |
| GPS-i režiim | **Lubatud**, **Keelatud** või **Puudub**. Peidetud, kui **Fikseeritud asukoht** on sees | Sõltub riistvarast |
| Minimaalne vahemaa | Meetrites. Kui **Nutikas asukoht** on sees, siis kui palju pead liikuma, enne kui edastust arvestatakse | 100 m |
| Minimaalne intervall | Kui **Nutikas asukoht** on sees, siis lühim vahe edastuste vahel, kui vahemaa on täidetud | 5 minutit |
| Asukoha lipud | Rühm märkeruute, mis valivad, millised väljad asukohaga kaasa lähevad, näiteks kõrgus, selle viide ja täpsus, nähtavad satelliidid ja ajatempel | **Kõrgus**, **Kõrgus on merepinnast**, **Sõiduki kiirus**, **Sõiduki suund**, **DOP**, **Satelliitide arv** |
| Nutikas asukoht | Edasta liikumise, mitte ainult kella põhjal | Sees |
| Värskenduse intervall | Kui tihti sõlm küsib oma GPS-ilt asukohta. Peidetud, kui **Fikseeritud asukoht** on sees | 2 minutit |

## Toite seadistus

Jaotises **Seaded → Seadme seadistus → Toide**. Need seaded vahetavad aku kestvust kättesaadavuse vastu.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| ADC kordaja alistamine | Lülita sisse käsitsi parandus akupinge näitudele | Väljas |
| ADC alistamine | Parandustegur ise, näidatakse ainult siis, kui alistamine on sees | — |
| Aku INA_2XX I2C aadress | Välise INA-sarja toitesensori aadress, kui see on paigaldatud | 0 |
| Minimaalne ärkvelolek | Lühim aeg, mille sõlm pärast äratamist ärkvel püsib | 10 sekundit |
| Energiasäästurežiim | Maga nii palju, kui võimalik. Rollidel Tracker ja Sensor hõlmab see ka LoRa-raadio. Ei sobi sõlmele, mida kasutad rakendusega, ega sõlmele ilma kasutajanuputa | Väljas |
| Välja lülitamine toite kadumisel | Kui kaua pärast välise toite eemaldamist sõlm välja lülitub. **Määramata** keelab selle, ja alla 30 sekundi väärtused tõstetakse 30-ni | Määramata |
| Super sügava une kestus | Kui kaua kõige sügavam unerežiim kestab | — |
| Oota Bluetooth-i kestust | Kui kaua oodata, et telefon ühendaks, enne magama minekut | 1 minut |

## Võrgu seadistus

Jaotises **Seaded → Seadme seadistus → Võrk**, sõlmedel, millel on WiFi või Ethernet. Kui sõlm on võrgus, näitab ülaosas kaart **Praegused ühendused:** sinu **WiFi IP:** või **Ethernet IP:**.

> ⚠️ **Hoiatus:** Kui lülitad sisse **WiFi lubatud** või **Ethernet lubatud**, katkeb Bluetooth-ühendus telefoni ja sõlme vahel. Ühenda seejärel uuesti üle võrgu lehelt [Ühendused](connections) või lülita WiFi uuesti välja sõlme enda ekraanilt või USB kaudu. Selle ekraani salvestamine taaskäivitab alati ka sõlme.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Aadressirežiim | **DHCP** või **Staatiline** koos järgnevate nelja aadressiväljaga | DHCP |
| Ethernet lubatud | Kasuta juhtmega ühendust. Näidatakse ainult riistvaral, millel on Ethernet | Väljas |
| IP / Lüüs / Alamvõrk / DNS | Staatiline aadress, näidatakse ainult siis, kui **Aadressirežiim** on **Staatiline** | — |
| NTP-server | Ajasünkroonimise server | `meshtastic.pool.ntp.org` |
| Parool | Võrgu parool. Ilmub alles siis, kui **WiFi lubatud** on sees | — |
| Rsyslog-server | Kaugjuurdepääsuga logimise server | — |
| SSID | Võrgu nimi, millega ühendada. Ilmub alles siis, kui **WiFi lubatud** on sees. **Vali WiFi-võrk loendist** näitab telefoni või arvuti ümber olevaid 2,4 GHz võrke (praegune võrk on üleval, lukuikoon märgib parooliga võrke). Kui valid parooliga võrgu, küsib eraldi aken parooli, ja pärast **Ühenda** saab seade võrgu ja parooli kohe ning liitub (nagu **Saada**); paroolita võrk ühendatakse kohe. Rakendus ei loe telefoni salvestatud paroole kunagi. **Skaneeri WiFi QR-kood** täidab selle ja **Parooli** standardsest WiFi QR-koodist; Androidis täidab selle samamoodi, kui selle ekraani ollessa hoiad telefoni WiFi NFC-sildi vastu, ja rakendus pakub süsteemiseadete avamist, kui NFC on välja lülitatud | — |
| UDP-edastus | Jaga kärgvõrgu liiklust teiste sõlmedega kohtvõrgu kaudu | Väljas |
| WiFi lubatud | Ühenda sõlm WiFi-ga | Väljas |

![Võrgu seadistus staatilise IPv4 aadressiga](../../assets/screenshots/settings_ipv4_field.png)

## Bluetooth-i seadistus

Jaotises **Seaded → Seadme seadistus → Bluetooth**, sõlmedel, millel on Bluetooth.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Bluetooth lubatud | Lülita sõlme Bluetooth sisse või välja | Sees, välja arvatud mõned värviekraaniga sõlmed |
| Fikseeritud PIN | Sidumise PIN-kood, mida kasutatakse koos **Fikseeritud PIN**iga. Peab olema kuus numbrit vahemikus 100000 kuni 999999, seega alguses null ei ole lubatud. Väli muutub punaseks ja **Salvesta** jääb keelatuks, kui oled PIN-i muutnud kehtetuks või kui **Sidumisrežiim** on **Fikseeritud PIN** ja PIN on kehtetu | 123456 |
| Sidumisrežiim | **Juhuslik PIN**, **Fikseeritud PIN** või **PIN-i pole (Just Works)** | **Juhuslik PIN** sõlmedel, millel on ekraan, **Fikseeritud PIN** sõlmedel ilma ekraanita |

## Turvaseade

Jaotises **Seaded → Turvalisus**. Ekraan on jagatud kaartideks: **Paketi autentsus**, **Otsesõnumi võti** (sinu sõlme võtmepaar), **Administraatorivõtmed**, **Logid** ja **Administreerimine**.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Administraatorivõti | Avalikud võtmed, mil lubatakse seda sõlme kaugelt hallata, kuni kolm | Puudub |
| Varukoopia võtmed | Salvesta krüpteeritud varukoopia sõlme võtmetest sellesse telefoni. Ainult sinu oma sõlmele ja mitte töölauarakenduses | — |
| Silumislogid | Väljasta elav silumislogi jadaliidese kaudu ning vaata ja ekspordi Bluetooth-i kaudu asukohaga varjatud sõlmelogisid | Väljas |
| Kustuta võtmete varukoopia | Eemalda salvestatud võtmete varukoopia sellest telefonist | — |
| Hallatud seade | Lukustab kogu seadistuste loendi, mitte ainult kanalid — iga sõlme seade muutub ainult lugemiseks ja ainult administraator saab midagi muuta. Valitav alles siis, kui **Administraatorivõti** sisaldab 32-baidist võtit, ja salvestamine ilma ühegi 32-baidise administraatorivõtmeta lülitab selle välja. Rakendus kontrollib ainult pikkust, seega enne sisselülitamist veendu, et administraatori seade hoiab vastavat privaatvõtit. Kui kõik administraatorivõtmed kaovad, on ainus taastamisviis sõlme kustutamine [veebi-flasheriga](https://flasher.meshtastic.org) | Väljas |
| Privaatvõti | Sinu sõlme privaatvõti (hoia turvaliselt). Kui vaatad teist sõlme kaughalduse kaudu, on see varjatud — püsivara seda ei saada | Sõlm genereerib |
| Kaitsetase | Kuidas allkirjastamata paketid käsitletakse: **Range — nõua autentimist**, **Tasakaalustatud — eelista autentimist** või **Ühilduv — võta vastu allkirjastamata**. Vajab püsivara, mis toetab paketi allkirjastamist; **Range** nõuab kinnitust | Ühilduv |
| Avalik võti | Sinu sõlme avalik võti (ainult lugemiseks) | Tuletatud privaatvõtmest |
| Genereeri privaatvõti uuesti | Väljastab selle sõlme jaoks uue võtmepaari kinnitusdialoogi järel. Iga partner, kes tundis sinu vana võtit, peab õppima uue | — |
| Taasta võtmed | Kirjuta varukoopia võtmed tagasi sõlme (saadaval, kui varukoopia on olemas) | — |
| Jadakonsool | Jadakonsool Stream API kaudu | Sees |

### Lukustusrežiim

Lukustus krüpteerib seadme salvestusruumi ja nõuab iga ühenduse jaoks paroolilauset. See vajab toetavat püsivara; muidu seda rida ei ilmu.

> ⚠️ **Hoiatus:** Paroolilauset ei saa taastada. Kui see kaob, tuleb seade kustutada, et see tagasi saada,
> ja see hävitab selle võtmed, kanalid ja seaded.

Lubamisel palub see sul paroolilause seada ja kinnitada ning kinnitada, et **see lukustab silumispordi (SWD) riistvaral, kus lukustus jõustub**. Seda osa ei saa rakendusest tagasi pöörata. Lukustuse hiljem väljalülitamine dekrüpteerib sinu salvestusruumi ja taaskäivitab seadme, kuid port jääb lukustatuks. Selle uuesti avamiseks on vaja täielikku kiipi kustutamist silumissondiga, mis hävitab kõik seadmel.

Paroolilausega koos seadistad piirid, mis lõpetavad seansi automaatselt:

| Väli | Mida see teeb |
|---|---|
| Käivitusi järel | Mitu seadme käivitust avatud olek kestab. Algab 50-st |
| Tunde kuni aegumiseni | Avatud oleku eluiga kellaaja järgi |
| Seansi piir (minutit) | Käivituse kohta uptime-piir avatud olekule. 0, vaikeväärtus, tähendab piiranguta |

Kui lukustus on aktiivne, loeb rida *Aktiivne — salvestusruum krüpteeritud, see ühendus autenditud*, kui avatud, või *Aktiivne — sisesta paroolilause, et see ühendus avada*, kui mitte. Nupp **Lukusta kohe** lõpetab praeguse seansi kohe. Korduvad valed paroolilaused on kiirusega piiratud: enne uut katset tuleb oodata.

## Seotud teemad

- [Seaded — Moodulid ja admin](settings-module-admin) — valikulised funktsioonimoodulid ja seadme administreerimine
- [Signaalimõõtja](signal-meter) — kuidas modemi eelseaded mõjutavad signaali kvaliteedi piire
- [LoRa seadistus](https://meshtastic.org/docs/configuration/radio/lora) — üksikasjalik LoRa-seadete viide meshtastic.org-il
- [Esialgne seadistamine](https://meshtastic.org/docs/getting-started/initial-config) — piirkonna seadistuse juhend meshtastic.org-il
