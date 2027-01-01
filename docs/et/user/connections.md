---
title: Ühendus
parent: Kasutusjuhend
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

# Ühendus

MT_SW toetab mitut edastusviisi, et suhelda sinu telefoni või töölaua ja sõlme vahel.

## Bluetooth (BLE)

Bluetooth Low Energy on Androidi vaikimisi ja levinuim ühendusviis.

### Seadme sidumine

1. Lülita sõlm sisse. Enamik sõlmi kuulutab end Bluetoothi kaudu kohe pärast käivitumist, seega pole sidumisrežiimi vaja sisse lülitada. Värvilise puuteekraaniga sõlmed tarnitakse Bluetooth välja lülitatuna, seega lülita see kõigepealt sisse sõlme enda ekraanimenüüst.
2. Ava rakendus ja liigu vahekaardile **Ühendused**.
3. Puuduta **Otsi Bluetooth-seadmeid**. Lähedalasuvad MT_SW sõlmed ilmuvad loendisse.
4. Vali loendist oma sõlm.
5. Android palub sind siduda. Kui sinu sõlmel on ekraan, näitab see kuuekohalist PIN-koodi. Sisesta see Androidi dialoogi. Kui sinu sõlmel ekraani pole, on PIN-kood `123456`.

![Bluetooth-seadmete otsimine, loendis leitud sõlm](../../assets/screenshots/connections_bluetooth_scan.png)

### Ühendamine QR-koodi või NFC-sildi kaudu

Mõnel sõlmel on ühendamiskood, mis on trükitud sildile või kuvatud sõlme ekraanil. Skaneeri see oma telefoni kaameraga või ava vahekaardil **Ühendused** ujuv nupp, puuduta **Skaneeri ühendamiskoodi QR-kood** ja suuna kaamera koodile. Sama nupp võtab vastu ka URL-ina kleebitud lingi. Kood võib tulla ka NFC-sildilt: hoia telefon vastu sildit, millel on lingi kuju `meshtastic://meshtastic/connections`, või vali nupust enne **Skaneeri ühendamiskood NFC-ga**. Rakendus küsib, kas ühenduda, ja näitab sõlme aadressi ning koodi sidumis-PIN-i, kui see on koodis. Puuduta **Ühenda** ja rakendus kopeerib PIN-i ja seob. Kuni Androidi 16-ni sisestab rakendus PIN-i ise, ja kui Android selle keeldub vastu võtmast, küsib sidumisdialoog selle hoopis; Androidi 17-ga küsib sidumisdialoog ja sina kleepid PIN-i. MT_SW valik: kui oled lubanud ülaribal importimismenüü (Seaded, MT_SW funktsioonid), on sama menüü vahekaardi **Ühendused** ülaosas pluss-nupp ujuva nupu asemel. iPhone'is ja iPadis skaneerib menüü kaameraga (iOS küsib kaamera luba) või võtab lingi URL-ina; NFC-sildid seal ei ole saadaval.

Skaneeritud kood, mis ei ole mesh-i ühendamiskood, või kood, mille aadressi rakendus ei saa kasutada, näitab teadet "See kood ei ole mesh-i ühendamiskood." ega ühenda kuhugi. Võrguaadress vajab hosti ja USB-aadress vajab pordi nime. PIN-kood koodis, mis ei ole kuus numbrit vahemikus 100000 kuni 999999 (seega ilma alguse nullita), jäetakse arvestamata ja sidumine küsib seda nagu tavaliselt.

Et luua sidumiskoodi sõlmele, millega olete ühendatud, puudutage ühenduskaardil **Prindi silt**. See prindib sidumissildi Niimbot D110 või B1 sildiprinteril samamoodi nagu [kontakt prinditakse nimesildina](nodes#printing-a-name-tag), koodi kõrval on sõlme nimed SCAN TO CONNECT riba all igas sildi pikkuses. Alumisel real öeldakse, kuidas skannimine ühendab (Bluetooth, Wi-Fi või Ethernet, koos sõnaga "PIN", kui kood seda sisaldab), ning lisatakse sõlme ID sinna, kus ruumi on; B1 kaardil on sõlme ID eraldi real ning B1 70 mm silt ütleb lühinime all, kuidas skannimine ühendab, sõlme ID on all ääres olevas ribas. Nupp ilmub Bluetoothiga Android-telefonile Bluetoothi või võrgu kaudu ühendatud sõlme jaoks; USB-ühendusel pole jagamiseks koodi.

> 🔒 **Turvalisus:** Kui sõlm on ühendatud Bluetoothi kaudu ja siduda püsiva PIN-iga vahemikus 100000 kuni 999999, sisaldab kood seda PIN-i ning igaüks, kes sildi skaneerib, saab sõlmega siduda. Lülita prinditavas lehes välja **Lisa sidumise PIN**, et printida ainult aadress. PIN-i ei prindita kunagi tekstina ning rakendus ei sea ega muuda seda kunagi. Võrgu kaudu ühendatud sõlm või sõlm, mis seob juhusliku PIN-iga või ilma PIN-ita, saab koodi ilma PIN-ita.

Sidumisviisi muutmiseks või Bluetooth'i sisselülitamiseks sõlmel, kus see on välja lülitatud, ava **Seaded → Seadme sätted → Bluetooth**. Vt [Seaded — seade ja kasutaja](settings-radio-user). Täpsemat teavet leiad lehelt [Bluetoothi seadistus](https://meshtastic.org/docs/configuration/radio/bluetooth) meshtastic.org-is.

Kasuta edastusvalijat — nupurida ühenduse kaardi all — et vahetada Bluetoothi, Võrgu ja USB edastuse vahel (korraga on aktiivne üks):

![Ühenduste ekraan, edastusvalijaga Bluetooth, Võrk ja USB](../../assets/screenshots/connections_transport_filters.png)

Riistvaras ilma Bluetooth LE-ta jätab valija välja **Bluetooth**, ja riistvaras ilma USB-hostita jätab välja **USB**. Kui **Võrk** on ainus järelejäänud edastus, valija peidetakse.

> 💡 **Nõuanne:** Kui sinu sõlm ei ilmu, kontrolli, kas see ei ole juba ühendatud mõne teise telefoniga või ei ole liiga kaugel.

Ekraan nimetab kõik rakenduse poolel, mis otsingut takistab, ja lisab parandusviisi:

| Mida näed | Mida see tähendab |
|---|---|
| Kaart, mis küsib **Lähedalasuvad seadmed** | Luba pole antud. **Anna luba** küsib seda; kui Android enam ei küsi, muutub nupp **Ava seaded**-ks. |
| **Bluetooth on välja lülitatud** | Adapter on keelatud — kaart avab Bluetoothi seaded. |
| **Bluetooth-skaneerimine vajab ka asukohateenuseid** | Ainult Androidi 11 ja vanemad: luba on antud, aga süsteemi asukohalüliti on väljas. |
| Kaarti pole ja päise all on **Bluetooth-seadmeid ei ole näha** | Selle poole pealt ei takista miski otsingut. Sõlm on kauged, välja lülitatud või juba ühendatud mujal. |

Selgitus on selles kaardis, mitte otsingunupus: kui oled ühe korra keeldunud, küsib puudutamine **Otsi Bluetooth-seadmeid** Androidilt uuesti otse.

### Ühenduse olek

Navigeerimisribal olev ikoon **Ühendused** näitab ühenduse olekut värviga:

| Ikoon | Olek | Kirjeldus |
|------|-------|-------------|
| 🟢 | Ühendatud | Aktiivne side sõlmega. Märgis näitab kasutatavat edastust: Bluetooth, Wi-Fi või USB |
| 🟠 | Ühendamine | Ühendamine, sõlme seadistuse ja sõlmede loendi laadimine või uuesti ühendamine pärast katkestust koos loendusega järgmise katseni |
| 🔴 | Ühendus katkestatud | Aktiivset ühendust pole või rakendus lõpetas pärast ebaõnnestumist proovimise. Puuduta **Ühenda**, et uuesti proovida |
| 🟡 | Seade magab | Energiasäästlik sõlm katkestas Bluetoothi ühenduse, et magada. Rakendus ootab, et see ärkaks ja ühenduks uuesti, ta ei ebaõnnestu |

Need on neli olekut, mida rakendus mudeldab. "Seade magab" on energiasäästlikel seadistustel tavaline ega vaja tegevust.

Ühendamise ajal näitab olekunäidik praegust ühenduse olekut — puuduta **Lõpeta ühendamine**, et katse katkestada:

![Ühendamise olek](../../assets/screenshots/connections_connecting.png)

Olekurida nimetab käimasoleva sammu: seadmega ühendamine, seejärel selle seadistuse ja sõlmede loendi laadimine. Samm, mis kestab alla poole sekundi, jäetakse vahele ega välgata. Pärast katkestust loeb see järgmise katseni. **Ootab ühendust** tähendab, et rakenduse mõni muu osa kasutab ühendust, näiteks püsivara uuendust USB kaudu; ühendus algab, kui see lõppeb. Kui katse ebaõnnestub, ütleb selle all olev rida põhjuse:

| Teade | Mida teha |
|---|---|
| Seadet ei leitud | Lülita sõlm sisse ja tule lähemale. |
| Ühendamine ebaõnnestus | Ühenda sõlm lahti mõnest teisest rakendusest või seadmest. Muidu tule lähemale või unusta sõlm Bluetoothi seadetes ja seo uuesti. |
| Seade vajab sidumist | Seo siis, kui süsteem küsib, PIN-iga sõlme ekraanilt või selle püsiva PIN-iga, kui see on seatud. |
| Seade katkestas ühenduse | Tavaliselt puudub sidumine: proovi uuesti ja sisesta PIN, kui seda küsitakse. |
| Sidumine ebaõnnestus | Kontrolli PIN-i ja seo uuesti. |
| Ühendus katkes | Tule lähemale. Rakendus proovib jätkuvalt uuesti. |
| Bluetooth on välja lülitatud | Lülita see sisse. Androidi 11 ja vanemal nimetab teade ka asukohateenused, mida skaneerimine seal vajab. |

Platvormi enda veatekst läheb rakenduse logisse, mitte kaardile.

Kui oled ühendatud, näitab ühenduse kaart sõlme nime ja püsivara versiooni, selle signaalitugevust Bluetoothi kaudu ning LoRa modemi eelseadistust ja piirkonda, näiteks "Pikk ulatus – kiire · Ameerika Ühendriigid". Sõlm kohandatud modemi seadetega näitab eelseadistuse asemel **Kohandatud**. Puuduta eelseadistuse rida, et avada LoRa ekraan.

Kui sõlme pole veel valitud, ütleb ühenduse kaart **Seadet pole valitud**. Paan, millel pole midagi loetleda, ütleb seda päise all vihjega:

| Paan | Mida see näitab |
|---|---|
| Bluetooth | **Bluetooth-seadmeid ei ole näha** ja "Veendu, et oled seadme ulatuses." Alusta otsingut päisest. |
| Võrk | **Võrguseadmeid ei ole näha** ja "Veendu, et oled ühendatud samasse võrku kui seade." Näidatakse ainult siis, kui midagi pole avastatud ja **Hiljutised võrguseadmed** on tühi. Allpool jääb **Lisa seade käsitsi…**. |
| USB | **USB-seadmeid ei tuvastatud** ja "Ühenda seade USB-andmekaabliga, et kasutada jadaühendust." Brauseris **Jadaseadmeid pole lisatud**, viidates nupule **Lisa jadaseade…**. |

### Bluetoothi tõrkeotsing

- **Sõlme ei leita:** Lülita Bluetooth välja ja uuesti sisse. Androidi 11 ja vanemal kontrolli ka, et süsteemi asukohateenused oleksid sisse lülitatud. Need versioonid ei anna ilma nendeta otsingutulemusi.
- **Bluetooth-otsing ei saanud alata:** Proovi uuesti ja kui see kordub, lülita Bluetooth välja ja uuesti sisse.
- **Ühendus katkeb:** Tule sõlme lähemale; kontrolli häireid.
- **Sidumine ebaõnnestus või ei lõppenud:** Kontrolli, et luba **Lähedalasuvad seadmed** on antud, ja seo siis uuesti.
- **Sidumine lükati tagasi:** Unusta seade Androidi Bluetoothi seadetes ja proovi uuesti.
- **Stabiilset ühendust ei saadud korduvate katsete järel:** Rakendus lõpetas uuesti proovimise pärast kolme ebaõnnestunud käepigistust. Sõlm, mis siin korduvalt ebaõnnestub, jookseb tavaliselt uuesti ühendudes kokku. Lülita sõlm välja ja uuesti sisse ning puuduta seda vahekaardil **Ühendused** uuesti, et alustada uut katset.

## USB-jadaühendus

USB-ühendus on juhtmega alternatiiv, kasulik töölauale või siis, kui Bluetooth pole saadaval.

### Seadistamine

1. Ühenda sõlm telefoniga USB-andmekaabliga. Ainult laadimiseks mõeldud kaablid andmejuhtmeid ei kanna ja sõlm sellel ei ilmu loendisse.
2. Rakendus küsib USB-luba. Puuduta **Luba**.
3. Ühendus luuakse automaatselt.

> ℹ️ **Märkus:** USB-ühendused nõuavad Androidi seadmetel OTG-toetust.

### USB tõrkeotsing

- **USB-luba keelati:** Eemalda sõlm ja ühenda uuesti. Android küsib uuesti, kui ühendus taastub.
- **Sõlme pole loendis:** Kontrolli, et kaabel kannab andmeid, mitte ainult toidet, ja et telefon toetab OTG-d.

## TCP/IP (võrk)

Mõned mesh-i sõlmed toetavad Wi-Fi/Ethernet ühendust, mis võimaldab TCP-põhiseid ühendusi üle sinu kohtvõrgu. Too sõlm esmalt oma võrku. Ühenda sellega Bluetoothi või USB kaudu, ava **Seaded → Seadme sätted → Võrk** ja jaotises **Wi-Fi valikud** lülita sisse **WiFi lubatud** ning sisesta **SSID** ja **Parool**. Ekraan Võrk ilmub ainult sõlmedele, mille riistvara toetab Wi-Fi-d või Ethernetit. Kui sõlmel on aadress, tule tagasi ja ühenda sellega võrgu kaudu.

### Ühendamine võrgu kaudu

1. Veendu, et sõlm on samas kohtvõrgus, kus sinu telefon või töölaud.
2. Vahekaardil **Ühendused** vali edastusvalijas **Võrk**.
3. Vali sõlm ühel kahest viisist:
   - **Otsi võrguseadmeid**: lülita see sisse, et leida automaatselt sõlmed, mis kuulutavad end kohtvõrgus (mDNS / `_meshtastic._tcp`). Avastatud seadmed ilmuvad loendisse; puuduta ühte, et ühenduda.
   - **Lisa seade käsitsi…**: sisesta sõlme IP-aadress (või hostinimi) ja port (vaikimisi: `4403`), või `ws://` või `wss://` URL, et jõuda sõlmeni WebSocketi kaudu (allpool).
4. Varem kasutatud võrguaadressid jäetakse meelde jaotises **Hiljutised võrguseadmed**, et uuesti ühenduda (puuduta ja hoia all, et ühe eemaldada).

### WebSocket

Sõlm, mille püsivara pakub WebSocketi telefoni API-t, vastab aadressil `/api/v1/ws`. Väljalastud püsivara seda veel ei paku. Sisesta selle aadress URL-ina, näiteks `ws://192.168.1.50` või `wss://meshtastic.local:9443`. Tee vaikimisi on `/api/v1/ws` ja port läheb URL-i sisse, seega porti väli ei kasutata. Sõlmed kasutavad isesertifitseeritud sertifikaati, mida rakendus ei usalda, seega Androidil ja töölaual ühenda `ws://`-iga.

Kui sõlmel pole midagi aadressil `/api/v1/ws`, ütleb rakendus, et selle püsivara ei toeta veel WebSocketi ühendusi, ja et uuenda püsivara või ühenda TCP kaudu. Kui see keeldub ühendusest muul põhjusel või aadressil on teine tee, ütleb rakendus kontrollida, et tee on `/api/v1/ws` ja et sõlme püsivaral on WebSocketi API. Rakendus keeldub WebSocketi aadressist pordil `4403`, sõlme TCP API-st, ja sellest, mille skeem ei sobi pordiga: `ws://` pordil `443` või `9443`, millel püsivara pakub TLS-i. Aadressid, mis erinevad ainult skeemi või hosti tähesuuruse poolest või vaikeporti poolest (`80` `ws://`-ile, `443` `wss://`-ile), on sama seade.

Võrgu avastamine kasutab mDNS-i, mis töötab ainult siis, kui nii sinu telefon kui sõlm on samas alamvõrgus. Kui telefon pole üldse Wi-Fi-s, hoiatab rakendus, et võrgu otsing ei pruugi midagi leida. Androidi 17 ja uuemal vajab rakendus **Kohtvõrgu luba**, et jõuda sõlmeni sinu enda Wi-Fi-s üldse, mitte ainult avastamiseks, seega aadressi käsitsi sisestamine ei aita keelatud loa ümber. Anna luba Võrgu paani kaardilt või jaotisest **Load** ekraanil **Seaded**. Sõlm avalikul aadressil või VPN-i kaudu ei vaja luba.

### Millal kasutada TCP-d

- Sõlm on samas kohtvõrgus
- Testimine simuleeritud sõlmega
- Keskkonnad, kus Bluetoothil on häiretega probleeme

### Wi-Fi seadistamine mPWRD-OS-ile

**Seaded → Wi-Fi seadistamine mPWRD-OS-ile** on eraldi ja kitsam tööriist. See saadab Wi-Fi andmed Bluetoothi kaudu ainult **mPWRD-OS** seadmetele, nende enda protokolliga. See ei seadista Wi-Fi-d tavalises mesh-i sõlmes. See on saadaval Androidil, töölaual ja veebis.

1. Ava ekraan ja oota, kuni rakendus otsib Bluetoothi kaudu, seejärel puuduta loendis oma seadet. Iga rida näitab seadme nime ja signaalitugevust ning selle Bluetoothi aadressi, kui platvorm seda esitab (Android ja Linuxi töölaud). macOS-is, iOS-is ja brauseris platvorm aadressi peidab, seega vali nime järgi. Puuduta **Otsi uuesti**, kui seadet loendis pole. Brauseris avab **Vali seade** brauseri enda loendi.
2. Link, mis nimetab seadet aadressi järgi, näitab kõigepealt seda aadressi ning nupud **Ühenda** ja **Tühista**. Võrdle aadressi seadmel olevaga ja puuduta seejärel **Ühenda**. Kui platvorm aadresse ei esita, ei saa linki kasutada: ekraan ütleb seda ja sa valid seadme ise.
3. Puuduta **Otsi võrke** ja vali võrk loendist **Saadaolevad võrgud** või lülita sisse **Peidetud võrk** ning sisesta nimi väljale **Võrgu nimi (SSID)**.
4. Sisesta **Parool** ja puuduta **Rakenda**.
Kui seade liitub võrguga, näitab ekraan **Seade on ühendatud** koos **IP-aadressiga** (**IP pole saadaval**, kui seade seda ei teatanud), ning kaarti **Lõpeta seadme seadistamine** vaikimisi sisselogimise ja nupuga **Ava SSH-klient**. Logi SSH kaudu sisse, et muuta vaikimisi kasutajanime ja parooli.

Kui skaneerimine teatab **Võrke ei leitud** või ebaõnnestub täielikult, too telefon seadmele lähemale ja skaneeri uuesti. Kui tuleb **Wi-Fi seadistuse rakendamine ebaõnnestus**, kontrolli parooli ja proovi uuesti.

## Pärast esimest ühendust

Ühendatud olemine ei tähenda, et saad edastada.

Sõlm tuleb tehasest ilma LoRa piirkonnata ja ei edasta enne, kui sa selle seaded. Kui ühendad sellise sõlme esimest korda, avab rakendus juhendatud seadistuse ning vahekaardil **Ühendused** näitab kaart **Sea oma piirkond**, mis selle uuesti avab. Seadistus algab tutvustusega (**Edasi** või **Mitte praegu**, et loobuda) ja viib sind läbi neli valikut enne kokkuvõtet:

1. **Piirkond.** Otsi loendist piirkond, kus oled. Rakendus pakub seda, mis vastab sinu keele ja piirkonna seadetele; kinnita see või vali mõni muu. **Edasi** jääb kättesaamatuks, kuni piirkond on valitud.
2. **Eelseadistus.** Modemi eelseadistus määrab mesh-i ulatuse ja kiiruse ning kõik mesh-is kasutavad sama. **Salvesta** kirjutab piirkonna ja eelseadistuse koos. Püsivaral vanem kui 2.8 taaskäivitub sõlm pärast salvestamist ja seadistus jätkub, kui see uuesti ühendub.
3. **Nimi.** Sisesta nimed, mida teised näevad oma sõlmede loendites ja kaartidel. Püsivaral, mis seda pakub, on lehel ka **Olekuteade**. **Salvesta** kirjutab nimed ja **Jäta vahele** liigub edasi salvestamata. Litsentseeritud operaatorid jätavad selle lehe vahele.
4. **Lähedased mesh-id.** Sõlmel, millel on [Mesh Beacon](discovery#mesh-beacon) moodul, lülita sisse **Kuula majakaid**, et hoida lähedastest mesh-idest saadud kutseid, seejärel puuduta **Liitu** või **Lisa kanal** ühel, mida oled kuulnud.

Seadistus kirjutab ainult sinuga ühendatud sõlme ja ainult siis, kui see ühendus kestab. Kui seadistuse sulged, ei ava rakendus seda selle sõlme jaoks enda algatusel uuesti. Kui piirkond on seatud, ei kuvata kaarti enam. Ekraanil **Seaded** on rida oma sõlme jaoks, mis ütleb **Seadista seade**, kuni piirkond on seatud, ja pärast seda **Muuda seadme seadeid**.

Kui piirkond on seatud, hoiatab vahekaart ka siis, kui sõlm on ainult vastuvõtja: kaart **Edastus on keelatud** teatab "See seade võib vastu võtta, kuid ei saada LoRa kaudu midagi." Puuduta seda, et avada LoRa ekraan ja lülitada sisse **Edastus lubatud**. Seadmata piirkond peatab sõlme edastuse juba, seega rakendus nimetab selle esimesena ja hoiab edastuskaarti tagasi, kuni oled piirkonna seadnud.

Need kaardid ilmuvad ainult sinuga ühendatud sõlmele, kui see ei ole hallatud režiimis ja selle seaded on muudetavad.

Täpsemat teavet leiad jaotisest [Seaded — seade ja kasutaja](settings-radio-user#lora-seadistus).

### Läbipaistev režiim

Läbipaistvas režiimis olev sõlm on teise programmi, näiteks meshtasticd, seade. See edastab toorelt LoRa kaadreid sellele programmile ega tee midagi muud, seega sõnumid, asukohad, sõlmede uuendused ja kaugadministreerimine rakendusest ei tööta.

Kui ühendud sõlmega, millel läbipaistev režiim on sisse lülitatud, näitab rakendus teadet kahe valikuga:

- **Lülita välja** tühjendab läbipaistva režiimi ja jätab kõik muud LoRa seaded nii, nagu need olid. See peatab iga hosti, mis kasutab sõlme oma seadmena. Rakendus teatab edust, kui sõlm kinnitab, et seade on väljas. Kui sõlm ütleb endiselt, et see on sees, või ei vasta, teade ütleb seda ja pakub **Proovi uuesti**.
- **Jäta sisse** sulgeb teate. Kaart **Läbipaistev režiim on sisse lülitatud** jääb vahekaardile **Ühendused** kogu ühenduse ajaks; puuduta seda, et teade uuesti avada. Teade ilmub ka järgmisel korral, kui sõlmega ühendud.

Kui läbipaistev režiim on sisse lülitatud, asendatakse sõnumikoostaja reaga, mis ütleb, et saatmine on väljas, ja uuesti saatmine või reaktsioon lükatakse tagasi sama põhjusega. Ka sõnumi teavitusse kirjutatud vastus lükatakse tagasi ning teavitus ütleb, miks.

Seda seadet saad muuta ka jaotises **Seaded → LoRa**, kaardil **Täpsemad**, sinuga ühendatud sõlme jaoks. Selle väljalülitamist kinnitatakse samamoodi: teade loeb seadet tagasi ja teatab tulemusest. Sisselülitamist kinnitatakse ka: salvestamine lõpeb, kui sõlm teatab, et läbipaistev režiim on sees. Püsivara, mis ei toeta läbipaistvat režiimi, ignoreerib seadet ja salvestamine seda ütleb.

Kanalite asendamine lingi või QR-koodi kaudu või konfiguratsioonifaili importimine jätab sõlmes läbipaistva režiimi samaks.

## Kohanduvad teavitused

Androidi 16 ja uuemal on jaotises **Seaded** rida **Kohanduvad teavitused** vahetult teabe-jaotise kohal (teavituste haldamise kõrval). See paneb olekuribale ja teenuseteavitusse ühe asja, mille valid:

- **Mesh-i olek:** kõik sinu sõlme kohta — ühendus, mitu sõlme on võrgus, lugemata sõnumid, aku, tööaeg, kanali koormus ja õhuaeg, liiklus (saadetud, vastu võetud, vigased, dubleeritud, edastatud), müratase ja riistvara koormus: protsessor (CPU), RAM, välk, PSRAM ja Wi-Fi signaalitugevus (mida iganes sõlm teatab). Olekuriba näitab võrgus olevaid sõlmi, näiteks `5/12`.
- **Jälgi sõlme:** valitud sõlme aku, signaal, roll, kanali koormus ja õhuaeg, liiklus ning protsessori ja mälu koormus (mida see sõlm viimati saatis), millal seda viimati kuuldi, selle hüpped ja kaugus sinu sõlmest. Olekuriba näitab selle akut või seda, kui kaua tagasi seda kuuldi, kui see akut ei teata. Vali sõlm loendist, kus lemmikud on esimesed, seejärel viimati kuulduna, või otsi nime järgi.

Puuduta rida, et alustada, teisele lülituda või peatada. Korraga töötab ainult üks ja see on väljas, kuni alustad. Sõlme üksikasjades alustab **Jälgi kohanduvates teavitustes** selle sõlme jälgimist otse.

Kui üks töötab, ütleb rida, mida see näitab, ja sellel on nupp **Peata**, ning teenuseteavitusel endal on tegevus **Peata kohanduvad teavitused**. Kumbki lõpetab selle ja jätab seadme ühendatuks; teavitus läheb tagasi oma tavapärasesse ühendusolekusse ja mesh-i statistikasse.

Katkenud link jätab selle töötama ja näitab ühenduse olekut, kuni sõlm on tagasi. Ühenduse katkestamine, sõlmede vahetamine või jälgitava sõlme kustutamine või ignoreerimine peatab selle. Kui rida ütleb, et kohanduvad teavitused on rakenduse jaoks välja lülitatud, näitab Android seda tavalise teavitusena, kuni lubad need süsteemi seadetes.

## Uuesti ühendamise käitumine

Rakendus ühendub käivitumisel uuesti viimati valitud sõlmega. Edastust saad vahetada vahekaardilt **Ühendused** igal ajal.

Sõlm teenindab korraga ühte WebSocketi ühendust. Kui mõni teine rakendus selle enda kätte võtab ("Teine rakendus võttis selle seadme WebSocketi ühenduse"), või sõlm sulgeb selle liiga suure sõnumi tõttu, ei ühenda rakendus end ise uuesti, isegi kui võrk taastub. Ühenda uuesti vahekaardilt **Ühendused**, et see tagasi võtta.

Ühenduse katkestamiseks puuduta vahekaardil **Ühendused** katkestamisnuppu:

![Sõlmest lahtiühendamine](../../assets/screenshots/connections_disconnect.png)

## Kiirseadete plaat

Androidil saad lisada kiirseadetesse plaadi **MT_SW_APP**: tõmba teavituspaneel alla, puuduta muutmisnuppu (pliiats) ja lohista plaat paika.

- **Ühendatud** - plaat on sees ja näitab sinu sõlme lühinime. Puuduta seda, et ühendus katkestada, sama nagu vahekaardi **Ühendused** katkestamisnupp.
- **Ühendamine** - plaat on sees ja ütleb "Ühendamine". Puuduta, et katkestada.
- **Ühendus katkestatud** või **Seade magab** - plaat on väljas. Puuduta seda, et uuesti ühenduda viimati valitud sõlmega.
- **Seadet pole valitud** - puuduta plaati, et avada vahekaart **Ühendused** ja valida sõlm.

Ühenduse katkestamine unustab valitud sõlme, seega pärast katkestamist avab plaat vahekaardi **Ühendused**. Kui Android ei lase rakendusel taustal uuesti ühenduda, avab plaat selle asemel rakenduse ja ühendus algab sealt. Lukustatud telefonis palub plaat enne avada.

## Töölaua ühendused

Töölaual (Linux/macOS/Windows) toetab rakendus:
- **Bluetooth (BLE)** — Kable teegi kaudu; töötab macOS-is, Linuxis ja Windowsis
- **USB-jadaühendus** — peamine juhtmega ühendusviis
- **TCP/IP** — võrku ühendatud sõlmedele või [WebSocket](#websocket) `ws://` URL-iga

Platvormipõhiste üksikasjade ja klaviatuurikäskude kohta vt [Töölaua rakendus](desktop).

## Veebiühendused

Veebirakendus pääseb seadmeni brauseri enda Bluetoothi ja jadaliideste kaudu ning [WebSocketi](#websocket) kaudu võrgus, seega sõltub pakutav brauserist:

| Edastus | Töötab |
|---|---|
| Bluetooth | Chrome, Edge ja Opera Windowsis, macOS-is, ChromeOS-is ja Androidis. Chrome Linuxis vajab `chrome://flags/#enable-experimental-web-platform-features`. |
| USB-jadaliides | Chrome, Edge ja Opera arvutis. |
| Võrk | Iga brauser sõlmeni, mis teenindab WebSocketi telefoni API-t. Brauser ei saa avada TCP-ühendust pordil `4403`. |

Valija näitab ainult selle brauseri edastusi ning kaart ütleb, mis puudub ja milline brauser seda omab. Firefoxil ja Safaril pole ei Bluetooth'i ega jadaliidest, seega pakuvad nad ainult **Võrku**.

- **Bluetooth:** **Otsi Bluetooth-seadmeid** avab brauseri seadmevalija. Sõlme valimine seal ongi valik ja rakendus ühendab kohe. Sõlm, mis vajab sidumist, paneb süsteemi küsima oma PIN-i, selle, mis on sõlme ekraanil, või püsiva PIN-i.
- **USB-jadaliides:** brauser loetleb ainult pordid, mida oled sellel saidil kasutada lubanud, seega sisse lülitatud sõlm ei ilmu iseenesest. **Lisa jadaseade…** avab brauseri pordivalija, filtreeritud USB-jadakiipide ja plaatide järgi, mida mesh-i sõlmed kasutavad, ning ühendab valitud pordiga. **Näita kõiki jadaporte…** avab selle filtrita. Tuntud plaat kuvatakse nime järgi, näiteks RAK4631, ja muud pordid oma kiibi või USB ID järgi.
- **Võrk:** **Lisa seade käsitsi…** võtab vastu `ws://` või `wss://` URL-i või lihtsa hosti. Lihtne host pordil `443` või `9443`, millel püsivara pakub TLS-i, ühendub `wss://`-iga ja pordil `80` `ws://`-iga; mistahes muul pordil kasutab see `wss://`-i, kui leht ise avati `https://`-i kaudu, ja muidu `ws://`-i. meshtasticd puhul kasuta porti `9443`: selle tavaline `HTTPPort` kuulab ainult sõlme endaga, kui `HTTPBindAll` pole seatud. IPv6 aadress läheb sulgudesse, näiteks `[fd00::1]`. Brauseris võrguskaneerimist pole. `wss://` aadress vajab kõigepealt sõlme sertifikaadi aktsepteerimist: ava vahelehel `https://` ja sõlme aadress ning port, näiteks `https://192.168.1.50:9443`, ja aktsepteeri hoiatus. Chrome küsib luba kohtvõrgu juurdepääsuks, kui `https://`-i kaudu avatud leht jõuab esimest korda sõlmeni; mõned brauserid blokeerivad sellisest lehest `ws://` aadressi, seega kasuta seal `wss://`. Brauser ei ütle lehele, miks WebSocket ebaõnnestus, seega rakenduse teade loetleb, mida kontrollida selle aadressi jaoks, mida ta proovis.

## Seotud teemad

- [Alustamine](onboarding) — esimese käivituse seadistus ja load
- [Seaded — seade ja kasutaja](settings-radio-user) — Bluetooth, piirkond ja võrgu seadistus
- [Sõnumid ja kanalid](messages-and-channels) — saada esimene sõnum, kui sõlm on ühendatud
- [Sõlmed](nodes) — vaata, kes veel on sinu mesh-is
- [Töölaua rakendus](desktop) — töölauale omased ühendusedetailid
- [Toetatud seadmed](https://meshtastic.org/docs/hardware/devices) — täielik ühilduvate sõlmede loend meshtastic.org-is
