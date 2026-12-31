---
title: Sõnumid ja kanalid
parent: Kasutusjuhend
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Sõnumid ja kanalid

MT_SW toetab kahte suhtlusviisi: **kanalite üldsõnumid** ja **otsesõnumid**.

## Kanalid

Kanalid on jagatud suhtlusrühmad. Kõik sõlmed, mis on seadistatud sama kanali võtmega, saavad sellel kanalil sõnumeid lugeda ja saata.

### Vaikekanal

Igal mesh-i sõlmel on vaikimisi kanal **LongFast**. See on krüpteeritud tuntud vaikevõtmega, seega igaüks sama eelseadistusega mesh-is saab seda lugeda.

### Kanali turvalisus

Igal kanalil on lukuikoon, mis näitab, kui hästi see on kaitstud. Puuduta ikooni, et näha sama selgitust rakenduses.

| Ikoon | Mida see tähendab |
|------|---------------|
| Roheline suletud lukk | Kanal on kindlalt krüpteeritud, kas 128-bitise või 256-bitise AES-võtmega. |
| Kollane avatud lukk | Kanal pole kindlalt krüpteeritud — see ei kasuta üldse võtit või kasutab tuntud ühebaidist võtit — ega kanna täpset asukohta. |
| Punane avatud lukk | Pole kindlalt krüpteeritud ning kanal kannab täpseid asukohaandmeid. |
| Punane avatud lukk hoiatusmärgiga | Pole kindlalt krüpteeritud, kannab täpseid asukohaandmeid ja saadab need MQTT kaudu internetti. |

Ainuüksi võtme pikkus ikooni ei muuda: 128-bitine ja 256-bitine võti näitavad mõlemad rohelist lukku.

> 🔒 **Turvalisus:** Privaatse suhtluse jaoks seadista alati unikaalne PSK. Vaikekanal on tahtlikult avatud, et uued kasutajad saaksid mesh-i leida — aga kõige tundlikuma jaoks loo eraldi krüpteeritud kanal.

### Kanali lisamine

1. Ühenda oma sõlmega. Rida **Kanalid** jääb hallina, kuni rakendusel on ühendus — vt [Ühendus](connections).
2. Ava **Seaded** ja puuduta jaotises **Seadistus** nuppu **Kanalid**.
3. Puuduta nuppu **+**, et lisada kanal. Redaktor avaneb uuel kirjel.
4. Määra kanali nimi ja **PSK** ning vali, kas kanal kasutab MQTT üles- ja allsidet. Uue kanali nimetamine loob sulle uue 256-bitise võtme; nupp värskenda **PSK** kõrval loob veel ühe.
5. Puuduta **Salvesta**, et redaktor sulgeda. Muudatus on veel ainult sinu telefonis.
6. Puuduta kanalite loendi allosas **Saada**, et muudatused sõlme kirjutada. **Tühista** või ekraanilt lahkumine ilma nuppu **Saada** puudutamata viskab need minema.
7. Valikuline: jaga kanaleid nendega, kes vajavad ligipääsu — vt [Kanalite jagamine ja importimine](#kanalite-jagamine-ja-importimine).

Olemasoleval kanalil puudutamine avab sama redaktori, kus saad muuta nime, PSK-d, MQTT üles- ja allsidet ning asukoha täpsust. Kanalil, mis pole kindlalt krüpteeritud, on **Täpne asukoht** keelatud ja täpsuse liugur peatub 15 bitis. Püsivara 2.7.13 või uuemal on redaktoril ka **Vaigista seadmes**, sinu enda sõlme ja kaugadministreerimise jaoks. See vaigistab kanali summeri, LED-tuled ja ekraanihoiatused seadmes ning selle teavitused kõigis sellega ühendatud rakendustes, välja arvatud kriitiline hoiatus või sõnum, mis sind mainib. Sõnum kellamärgiga käivitab ikka seadme kellahoiatused, kui need on sisse lülitatud. Vahekaardil **Sõnumid** näitab selline kanal vaigistuse ikooni ja selle dialoog **Vaigista teavitused** ütleb, et see on seadmes vaigistatud. Jagatud kanalikood ei kanna kunagi vaigistust ja import säilitab vaigistused, mida rakendus viimati sinu sõlmest luges. Iga muudatus sellel ekraanil — lisamine, muutmine, kustutamine või kanali lohistamine uude järjekorda — ootab nuppu **Saada** samamoodi.

### Kanalite jagamine ja importimine

Ekraanil **Kanalid** puuduta **Jaga kanaleid**, et näha QR-koodi ja linki sinu sõlme kanalite jaoks. Androidis lisab lingi jagamine ka QR-koodi pildina. Töölaual salvestab **Salvesta QR-kood** koodi PNG-na, nagu ka brauseris, mis ei oska teksti jagada. Enne koodi jagamist vali, mida see teeb teise inimese sõlmes:

- **Asenda** kirjutab tema sõlmes kõik kanalid üle sinu omadega ja rakendab sinu LoRa seaded.
- **Lisa** jätab tema kanalid ja LoRa seaded alles ning lisab sinu omad juurde.

Bluetoothiga Androidi telefonis prindib dialoogi **Prindi silt** koodi kanalisildina Niimbot D110 või B1 sildiprinteril samamoodi, nagu [kontakt prinditakse nimesildina](nodes#nimesildi-printimine). Silt nimetab esimese kanali, selle piirkonna ja eelseadistuse ning ütleb, kas skaneerimine lisab kanaleid või asendab need. Kanalite kogumit, mille QR-kood oleks sildilt skannimiseks liiga tihe, ei prindita; jaga vähem kanaleid, et seda printida.

Teiste kanalite vastuvõtmiseks kasuta sama ekraani importimisnuppu: **Skanni jagatud kanalite QR-koodi**, **Sisesta jagatud kanalite URL** või NFC-ga telefonis **Skanni jagatud kanalid NFC-ga**. Dialoog **Impordi kanalid** loetleb saabuvad kanalid. Kood, mis on tehtud valikuga **Asenda**, avaneb valituna **Asenda**, kood, mis on tehtud **Lisa**-ga, pakub ainult **Lisa**, ja valik **Asenda** või **Lisa** määrab ainult režiimi: sinu sõlmes ei muutu midagi enne, kui puudutad **Asenda kanalid** või **Lisa kanalid**. Kanal, mis edastab sõnumeid MQTT-st või MQTT-sse või jagab sinu asukohta, ütleb seda oma real.

- **Asenda** eemaldab sinu sõlme kanalid ja loetleb seejärel kõik LoRa seaded, mis muutuvad. Saatmise ja vastuvõtu muudatused, näiteks edastuse väljalülitamine, tulevad esimesena omas rühmas.
- **Lisa** jätab sinu sõlme kanalid ja LoRa seaded alles, laseb valida soovitud saabuvad kanalid ja näitab, mitu kanali kohta on kasutusel. Kui valik ei mahu, ütleb rida, mitu uut kanalit tuleb maha märkida. Alles siis, kui sinu sõlm on täis, saad ruumi tegemiseks maha märkida kanali, mis on juba sõlmes, ja punane rida ütleb, mitu sinu kanalit eemaldatakse. Saabuv kanal, mille nimi on sama kui sinu kanalil, aga võti on teine, on oma real märgitud.

Pealkiri ning nupud **Tühista** ja kinnitus jäävad nähtavale, kui loend kerib. Kui import ebaõnnestub, näiteks sõlm ühenduse katkestas, ütleb teade seda ja pakub nuppu **Proovi uuesti**. Kuni rakendus pole sinu sõlme kanaleid lugenud, ütleb dialoog seda ja kumbagi kinnitusnuppu ei saa puudutada.

Kanalilink, mis jagatakse MT_SW-sse teisest rakendusest, avab iseseisvalt sama dialoogi **Impordi kanalid**. Mis tahes muu jagatud tekst avaneb sõnumina saatmiseks.

### Arhiveeritud kanalid

Vestlus kuulub kanalile, millel seda peeti, mitte pesale, mille see kanal hõivas. Kui kanal lahkub sinu sõlmest — skaneerid teise kanali QR-koodi, asendad kanali võtme või vahetad modemi eelseadistust —, siis selle vestlus **arhiveeritakse**, mitte ei kustutata ega ühendata sellega, mis pesa hõivab.

Arhiveeritud vestlus:

- jääb kanalite loendisse sellise nimega, mis kanalil oli, sõlmede kanalite all, ajaloo ikooniga märgituna;
- säilitab kogu sõnumiajaloo, mida saab tavapäraselt otsida;
- on ainult lugemiseks — sa ei saa saata, vastata ega reageerida, sest kanal pole enam sõlmes, millel saata, ega seda pakuta jagamise sihtmärgina;
- tuleb automaatselt tagasi, kui lisad selle täpse kanali uuesti, viies sõnumid tagasi aktiivsesse pesasse.

Ka eelseadistuse muutmine arhiveerib kanali: eelseadistus on vaikekanali identiteedi osa, seega **LongFast** ja **MediumFast** on eri kanalid, kuigi ei nimi ega võti pole muutunud. Ainult piirkonna muutmine ei arhiveeri midagi.

Arhiveeritud vestluse lõplikuks eemaldamiseks libista seda vestluste loendis vasakule või puuduta ja hoia all ning kustuta tegevusribalt.

## Otsesõnumid

Otsesõnumid (DM) lähevad ühele kindlale sõlmele. Kui mõlemad sõlmed omavad teineteise avalikke võtmeid, krüpteerib sinu sõlm sõnumi teise sõlme avaliku võtmega, nii et keegi teine mesh-is ei saa seda lugeda — isegi mitte sõlmed, kes jagavad sinu kanalit. Litsentseeritud (Ham) sõlm ei krüpteeri kunagi: selle otsesõnumid lähevad krüpteerimata ja kuuldavad igaühele raadiuses ning neid võtab vastu ainult litsentseeritud sõlm.

Kui sinu sõlm pole litsentseeritud, peab tal enne DM-i saatmist juba olema teise sõlme avalik võti. Võtmed liiguvad sõlme teabe sees, mida sõlmed perioodiliselt edastavad, seega võti tuleb tavaliselt ise kohale, kui oled sellelt sõlmelt midagi kuulnud. Kuni see on kohal, keeldub sõlm, millel on oma võtmepaar — vaikimisi —, saatmisest ega lange kanali krüpteerimisele, ja sõnum näitab **Adressaadi võti pole saadaval**.

Avaliku võtmega vestlusel on ülariba krüptoikoon. Roheline suletud lukk tähendab, et otsesõnum on kaitstud avaliku võtmega krüpteerimisega; punane läbikriipsutatud võti tähendab, et sõlme avalik võti on muutunud ega vasta enam sinu sõlme salvestatud võtmele. Puuduta ikooni üksikasjade jaoks. See ikoon kirjeldab vestluse krüpteerimist, seega näitab see lukke igal püsivara versioonil, mitte sõlmede loendi allkirjastatud või kontrollitud märke. Vastus, mis tuleb krüpteeritult kanaliga võtmega avaliku võtme asemel, jääb samasse vestlusse ja kannab oma signaali üksikasjade kõrval kollast avatud lukku; igaüks, kellel on see kanali võti, saab selle lugeda. Üksikasjade nägemiseks vajuta sõnumit pikalt.

### Otsesõnumi saatmine

1. Ava vahekaart **Sõnumid** ja vali vestlus või puuduta ja hoia sõlme sõlmede loendis all ning vali **Sõnum**.
2. Kirjuta sõnum ja puuduta **Saada**.

Riistvaralise klaviatuuriga saadab Enter sõnumi ja Shift+Enter alustab uut rida. Ekraaniklaviatuuri Enter-klahv alustab alati uut rida.

### Vestluste loendi haldamine

Vahekaart **Sõnumid** loetleb sinu vestlused. Iga rida näitab sulle kohe vajalikku ja selle saab kohe ka käsitleda:

- **Saatmata mustandid säilivad.** Kirjuta vestlusesse ja lahku saatmata, siis tekst on alles, kui tagasi tuled. Rida näitab seda kui `Mustand: …` eelmise sõnumi asemel — saatmata mustand on see, mida rida *sinult* ootab.
- **Lugemata märgis.** Arv on real seni, kuni vestluse avad.
- **Libista paremale vaigistamiseks** (libista uuesti, et vaigistus tühistada) ja **libista vasakule kustutamiseks**. Libistamine vaigistab, kuni vaigistuse tühistad. Kustutamine küsib enne; vaigistamine näitab teadet **Tühista**-nupuga. Need vaigistused on telefoni enda; kanal, mis on seadmes vaigistatud, jääb vaigistatuks, kuni lülitad välja **Vaigista seadmes** [kanali redaktoris](#kanali-lisamine).
- **Puuduta ja hoia all, et valida** üks või mitu vestlust, seejärel kasuta tegevusriba, et neid koos **Kinnitada**, **Märkida lugemata**, vaigistada või kustutada. Tegevusriba vaigistus avab **Vaigista teavitused**, kus valid **8 tundi**, **1 nädal** või **Alati**, või **Tühista vaigistus**. Kui kõik valitud vestlused on juba kinnitatud, muutub **Kinnita** nupuks **Eemalda kinnitus**. Kinnitatud vestlustel on kinnitusmärk ja nad tõusevad oma **enda jaotise** tippu.
- **Ikoon (i) loendi ülaosas** avab lühikese juhendi: mida teevad puudutus, puudutamine ja hoidmine ning libistamine, kuidas vaigistada ja mida tähendavad kohaletoimetamise sildid.
- **Vaigistuse pikkused on kõikjal samad:** 1 tund, 24 tundi, 2 päeva, 1 nädal, 2 nädalat, 1 kuu või alati (privaatvestlused, kanalid ja seade kanalil). Vanemad 8-tunnised vaigistused töötavad, kuni need aeguvad. Vaigistatud sõnumid salvestatakse ikka; väljas on ainult teavitused ja heli.
- **Loend on jagatud kanalite ja otsesõnumite vahel**, kumbki koos kokkuvarisemisega päisega ja kumbki sorteeritud iseseisvalt — nii et kinnitatud otsesõnum tõuseb ainult oma jaotises, mitte kanalite jaotise kohale.

### Vestluse mullid

Androidi 11 ja uuemal saab sõnumi teavituse avada ujuva **mullina**, mis jääb nähtavale kõigi muude tegevuste peale. Puuduta teavituse mullikooni, et vestlus mulliks tõsta; Android mäletab valikut vestluse kohta ja süsteemi mullide seaded määravad, kas neid üldse pakutakse.

### Sõnumi olekud

Olekusilt ilmub ainult **sinu enda** väljuvate sõnumite alla (teistelt saabuvatel sõnumitel olekusilti pole):

| Olek | Tähendus |
|-------|---------|
| Saadan... | Järjekorras või juba antud sinu sõlmele, pole veel kumbagi pidi lahendatud. Mõlemad etapid kasutavad seda teksti, kuid ikoon ja värv muutuvad edenedes — kollane üleslaadimispilv järjekorras, sinine nool, kui sinu sõlm on selle saanud |
| Adressaat sai kätte | Otsesõnumi kohta tuli kinnitus |
| Adressaat sai kätte · tõestatud | Tugevaim kinnitus. Kinnitus kandis tõendit, mille võis luua ainult adressaat. Vajab püsivara 2.8.1 või uuemat |
| Kohaletoimetamise tõestus ebaõnnestus | Miski kinnitas sõnumi ilma võtmeta, mida hoiab ainult adressaat, seega kinnitus ei näita, et adressaat selle kätte sai |
| Toimetatud mesh-i | Kanali üldsõnumi puhul jõudis sõnum mesh-i (üldsõnumitel pole adressaadipõhist kinnitust) |
| Edastatud, adressaat pole kinnitanud | Otsesõnumi puhul, näidatud hoiatusvärvis — sõnum edastati, aga kinnitust pole veel tulnud |
| Marsruut läbi SF++ ahela… | Marsruutimine/puhverdamine Store & Forward Plus Plus ahela kaudu |
| Kinnitatud SF++ ahelal | Kinnitatud kättesaamine SF++ ahela kaudu |
| Viga | Kohaletoimetamine ebaõnnestus — puuduta olekut täpse põhjuse nägemiseks (vt [Kohaletoimetamise vead](#kohaletoimetamise-vead)) |

Puuduta mis tahes saadetud sõnumi all olekut, et avada selle kohaletoimetamise üksikasjad. Ebaõnnestunud sõnumi või otsesõnumi puhul, mis on märgitud **Edastatud, adressaat pole kinnitanud**, vali uuesti saatmiseks **Saada uuesti**. Sõnum jääb oma kohale vestluses ja selle olek algab otsast. **Saada uuesti** ei pakuta valikutele **Kanali/võtme ebasobivus** või **Sõnum on saatmiseks liiga suur**, mida teine katse ei paranda, ega arhiveeritud vestluses.

Sama dialoog nimetab edastava sõlme: kanali sõnumi puhul selle sõlme, mis selle edastas, ja otsesõnumi puhul selle sõlme, mis kinnituse tagasi edastas, näiteks **Kinnituse edastas Ridge (0x5A)**. Pakett kannab ainult edastaja sõlme ID viimast baiti, seega nimi on rakenduse parim vaste tuntud sõlmede hulgas ja võib olla vale. Rida ei ilmu, kui edastajat ei salvestatud, kui kinnitus tuli otse adressaadilt või kui sinu sõlm sai selle MQTT kaudu. Kinnitus, mis läbis MQTT silla ja jõudis seejärel sinu sõlme LoRa kaudu, nimetab oma viimase LoRa edastaja, kui sinu sõlm kasutab püsivara 2.7.5 või uuemat.

### Kohaletoimetamise vead

Kui sõnum ei jõua kohale, näitab veanäidik, mis läks valesti:

| Viga | Tähendus | Mida teha |
|-------|---------|------------|
| Marsruuti pole | Sihtsõlmeni pole teed | Adressaat võib olla võrguvaline või mesh-i ulatusest väljas. Proovi hiljem või tule lähemale. |
| Raadioliides puudub | Saatmiseks pole raadioliidest saadaval | Kontrolli, et sinu sõlm on ühendatud ja saadaval. |
| Mesh-i saatmine ebaõnnestus | Kordused on otsas. Sama silt katab kolme erinevat põhjust — edastaja keeldumist (NAK), tavalist ajalõppu ja uuesti saatmiste lõppemist. Sõnum, mille edastaja on juba kinnitanud, jääb **Toimetatud mesh-i** või **Edastatud, adressaat pole kinnitanud** olekusse, kui selle kordused lõppevad | Tule lähemale, paranda signaali või oota, kuni tingimused paranevad. Puuduta viga täpse põhjuse nägemiseks. |
| Kiirus piiratud | Mesh piirab sind, sest saadad liiga kiiresti | Oota enne uut saatmist. |
| Pole volitatud | Sihtkoht keeldus päringust | Kontrolli, et sul on selle sõlme jaoks õige kanal ja võtmed. |
| Adressaat vajab sinu võtit | Otsesõnumi krüpteerimine ei saanud valmis, sest teisel sõlmel pole veel sinu avalikku võtit | Vaheta sõlmede teavet — võti tuleb selle kaasas. Tavaline esimese DM-i puhul uuele kontaktile. |
| Adressaadi võti pole saadaval | Sul pole adressaadi avalikku võtit | Oota, kuni tema sõlme teave saabub, või palu tal see edastada. |
| Krüpteeritud sõnumit ei saanud saata | Selle otsesõnumi krüpteerimine ebaõnnestus | Kontrolli, et mõlemad sõlmed on võtmed vahetanud ja ühilduvatel püsivaradel. |
| Administraatori sessioon aegus | Kaugadministreerimise sessioon aegus | Ava kaugsõlme seaded uuesti, et alustada uut sessiooni. |
| Administraatori võti pole volitatud | Sihtsõlm ei aktsepteeri sinu administraatori võtit | Kontrolli, et administraatori võti klapib mõlemas sõlmes. |
| Kanali/võtme ebasobivus | Sihtkanal/-võti ei ühti | Kontrolli, et mõlemad sõlmed jagavad sama kanalit ja PSK-d. |
| Sõnum on saatmiseks liiga suur | Sõnum ületab maksimaalse koormuse suuruse | Lühenda sõnumit ja proovi uuesti. |
| Rakenduse vastust pole | Rakendus või plugin ei vastanud päringule | Proovi uuesti või kontrolli sihtrakenduse või mooduli olekut. |
| Töötsükli piir | Piirkondlik eetriaja piir on saavutatud | Oota, kuni töötsükli aken lähtestub. |
| Vigane päring | Vigane või kehtetu päring | Kui see jääb, proovi uuesti pärast rakenduse uuendamist või taaskäivitamist. |

> 💡 **Nõuanne:** Enamik kohaletoimetamise vigu lahenevad ise. Kui sõlm on vahelduvalt kättesaadav, proovib mesh uuesti. Püsivate **Marsruuti pole** vigade korral kontrolli, et vahepealsed Routeri sõlmed on võrgus.

## Sõnumi funktsioonid

### Kiirvestlus

Eelseadistatud sõnumid kiireks suhtluseks, kasulikud siis, kui kirjutamine on ebamugav (kindad, väike ekraan, kiireloomuline):

- Kiirvestluse rida on peidetud, kuni selle sisse lülitad. Ava vestlus, puuduta ülaribal ülevoolumenüüd ja seejärel **Näita kiirvestluse menüüd**. **Peida kiirvestluse menüü** paneb rea uuesti kokku.
- Real on üks sisseehitatud kirje, 🔔 häirekell. See lisab häiresõnumi, mis sisaldab kellamärki, mida seda toetavad kliendid märgivad häirena. Kõik muud nupud real on need, mille ise lood.
- Lisa, muuda, järjesta ja kustuta oma kirjeid samast ülevoolumenüüst — puuduta **Kiirvestluse valikud**.

![Kiirvestluse valik](../../assets/screenshots/messages_quick_chat.png)

Igal kiirvestluse kirjel on **Nimi** — nupu silt, piiratud viie tähemärgiga, muudetud suurtähtedeks ja täidetud sinu eest sõnumi tekstist — ning **Sõnum**, mida see kannab. Lüliti otsustab, mis nupu puudutamine teeb. Uus kirje algab valikuga **Saada kohe**, nii et puudutus saadab sõnumi kohe; lülita lüliti välja ja silt muutub **Lisa sõnumile**, mis paneb teksti sisestusväljale, et saaksid enne muuta.

![Uus kiirvestluse dialoog nime, sõnumi ja kohe saatmise lülitiga](../../assets/screenshots/messages_edit_quick_chat.png)

### Sõnumite otsing

Otsing katab mis tahes vestluse kogu ajaloo vestlusekraanilt:

1. Ava vestlus (kanal või otsesõnum).
2. Puuduta ülaribal **otsinguikooni**.
3. Kirjuta väljale **Otsi sõnumeid…**. Otsing töötab kirjutamise ajal kõigi selle vestluse salvestatud sõnumite seas.
4. Kasuta **N / M** tulemuste loendurit ja **eelmise / järgmise nooli**, et hüpata vasteid pidi, mis on vestluses esile tõstetud.

![Sõnumite otsinguriba tulemuste loenduri ja eelmise/järgmise noolega](../../assets/screenshots/messages_search_bar.png)

Otsing jääb vestlusse, kust selle avasid, ega ulatu teistele kanalitele ega kontaktidele. See otsib telefoni salvestatud sõnumeid, seega töötab ka võrguvabalt.

### Sõnumifilter

Vestluse ülevoolumenüüst pääsed ka sõnumifiltrini, mis peidab sõnumid, mis sisaldavad sinu loetletud sõnu. **Sõnumifilter** avab selle seaded, **Näita N filtreeritud** näitab, mida ta selles vestluses peitis, ja **Keela filter siin** lülitab selle välja ainult sellest vestlusest. Sõnade loendi leiad lehelt [Seaded — moodulid ja administraator](settings-module-admin).

### Sõnumimullid

Sõnumid ilmuvad vestlusmullidena — saadetud sõnumid paremal, saadud sõnumid vasakul. Iga mull näitab saatjat, kellaaega ja kohaletoimetamise olekut. Vastustega sõnumitel on enne vastust originaalsõnumi tsiteeritud eelvaade.

### Teksti vormindamine

Sõnumid toetavad kerget reavaheks **Markdown**-vormingut. Saadud sõnumid kuvavad vormindust ilma süntaksimärkideta:

| Tüüp | Süntaks | Kuvatakse |
|------|--------|------------|
| Paks | `**paks**` | **paks** |
| Kursiiv | `*kursiiv*` | *kursiiv* |
| Läbikriipsutus | `~~läbi~~` | ~~läbi~~ |
| Reavaheline kood | `` `kood` `` | ühtlase laiusega `kood` |
| Link | `[silt](https://example.com)` | puudutatav **silt** |

Kirjutamisel fokusseeri sõnumiväli ja kirjuta vähemalt kolm tähemärki, et sisestusvälja alla ilmuks **vormindustööriistariba**. Vali tekst ja puuduta stiili, et see ümber mähkida (puuduta uuesti, et eemaldada); ilma valikuta lisab stiil tühja paari, kursor on märkide vahel. Lingi nupp avab dialoogi URL-i sisestamiseks. Kui kirjutad, näitab väli vormindatud teksti, aga saadetav sõnum sisaldab ikka Markdown-märke.

Vormindus kandub mesh-is sõna-sõnalt märkidena, samade baitidena, mida Apple'i klient saadab. Kliendid, mis Markdown'i ei toeta (vanemad rakendused, lihtsad püsivara kliendid), näitavad toorelt `**`/`~~` märke. URL-id, e-posti aadressid ja telefoninumbrid lingitakse automaatselt, sõltumata sellest, kas kasutad Markdown'i.

### Mainimised

Kirjutades kirjuta `@`, et sõlme mainida — valija pakub sobivaid kontakte, kui kirjutad. Saadud sõnumis ilmub mainimine esile tõstetud sildina, mis näitab sõlme nime; puuduta seda, et hüpata otse selle sõlme üksikasjade lehele.

### Reaktsioonid

Reageeri sõnumitele emojiga:
- **Puuduta ja hoia all** sõnumit — või topeltpuuduta seda —, et tõsta mulli kohale kiirreaktsiooniriba. Riba avamine ei saada midagi.
- Riba loeb vasakult: **Rohkem sõnumi tegevusi** (kolm punkti), **Rohkem reaktsioone** (lisamine), seejärel sinu enim kasutatud emoji, enim kasutatu otse lisamisnupu kõrval.
- Puuduta emojit ribal, et see saata; puuduta **Rohkem reaktsioone**, et avada täielik valija, või mis tahes kohta väljaspool riba, et see sulgeda ilma saatmata. Reaktsioon on päris mesh-i pakett, seega see saadetakse ainult siis, kui valid emoji.
- Reaktsioonid ilmuvad sõnumimulli alla
- Sama sõnumi kohta võivad reageerida mitu kasutajat
- Reageeri nii oma kui teiste sõnumitele
- Puuduta reaktsioonimärki pikalt, et avada sama riba
- Puuduta reaktsioonimärki, et näha, kes reageeris. Saadud reaktsioon nimetab sõlme, mis selle edastas, ja sinu enda reaktsiooni kohaletoimetamise üksikasjad nimetavad edastaja samamoodi nagu saadetud sõnumi puhul

![Emoji reaktsioonimärgid sõnumi all](../../assets/screenshots/messages_reaction.png)

Reaktsioonid kasutavad mesh-i ribalaiust vähem kui täistekstilised sõnumid.

### Vastamine

**Libista sõnum paremale**, et sellele vastata — koostaja avaneb selle sõnumi tsiteeritult.
Kui libistad üle vastuse künnise, aktiveerub tegevus; kui vabastad enne, veereb tagasi ega saadeta midagi.
Vastamine on ka tegevuste lehel, mis avaneb puudutamise ja hoidmisega ning seejärel puudutades **Rohkem sõnumi tegevusi**.

### Päevade eraldajad

Sõnumid on rühmitatud päevade kaupa. Eraldaja iga päeva esimese sõnumi kohal loeb kahe viimase päeva puhul **Täna** või **Eile** ja vanemate puhul kuupäeva ise.

### Hüppa viimaste juurde

Vestluses tagasi kerimine kuvab hüppenupu viimaste juurde. Kui sõnumid tulevad, kui oled üles kerinud, nimetab see viimase saatja ja lisab teiste lugemata sõnumite arvu. See arv on sõnumid, mitte inimesed — viis lugemata ühelt inimeselt loeb kui tema nimi **+4**.

### Sõnumi tegevused

Puuduta ja hoia all või topelpuuduta sõnumit, et avada kiirreaktsiooniriba, seejärel puuduta **Rohkem sõnumi tegevusi** (ribal olev kolme punktiga ikoon), et avada tegevuste leht. Emoji rida jookseb lehe ülaosas — seal elavad reaktsioonid. Selle all ilmub **Allkirjastatud · kontrollitud** sõnumile, mille allkirja sinu sõlm kontrollis saatja võtme vastu, ja **Kohaletoimetamine tõestatud**, **Kohaletoimetamise tõestus ebaõnnestus** või **Kohaletoimetamise tõestust ei kontrollitud** ilmub, kui sinu sõnumi kinnitus kandis kohaletoimetamise tõendit. Järgnevad sõnumi ajatempel ja kohaletoimetamise olek ning saadud sõnumi puhul sõlm, mis selle sinuni edastas, näiteks **Edastas Ridge (0x5A)**. Edastajat ei näidata sõnumi puhul, mis tuli otse saatjalt või mille sinu sõlm sai MQTT kaudu. Sõnum, mis läbis MQTT silla ja jõudis seejärel sinu sõlme LoRa kaudu, näitab oma viimast LoRa edastajat, kui sinu sõlm kasutab püsivara 2.7.5 või uuemat. Seejärel on need tegevused:

- **Vasta** — tsiteeri sõnum oma vastuses
- **Kopeeri** — kopeeri sõnumi tekst lõikelauale
- **Tõlgi** — tõlgi saadud sõnum oma seadme keelde ja lülitu originaali ning tõlke vahel (ainult Google Play versioon; kasutab seadmesisest tõlget). Esimene tõlge keelde küsib ühekordset keelemudelit ja ütleb selle suuruse, seejärel tõlgib kohe, kui allalaadimine lõpeb. Kui allalaadimine ebaõnnestub või sõnum on juba sinu keeles, ütleb rakendus seda, selle asemel et tõlkida
- **Vali** — alusta mitme valimist, et saaksid korraga mitme sõnumiga tegutseda
- **Vaigista selle seadme sõnumid sellel kanalil** — (ainult kanalid, mitte sinu enda sõnumid) vali vaigistuse pikkus loendist. Sõnumid salvestatakse ja on nähtavad; välja on lülitatud ainult teavitused ja heli, ja ainult sellel ühel kanalil. Vaigistatud seadme nime kõrval ilmub väike kõlariikoon ja sama menüükirje muutub **Taasta selle seadme heli sellel kanalil**-ks. Vaigistus jääb alles ka pärast rakenduse taaskäivitamist
- **Kustuta** — eemalda sõnum sellelt telefonilt. See töötab mis tahes vestluse sõnumil, nii sinu kui teiste oma, ega eemalda seda kellegi teise sõlmest ega telefonist

### Sõnumi prioriteet

Rakendus saadab iga sõnumi, mille koostad, samal vaikeprioriteedil — valida pole hädaolukorra ega häire taset ning miski rakenduses ei tõsta otsesõnumit kanali üldsõnumi kohale. Nende vaheline prioritiseerimine toimub püsivaras, mitte siin. (Rakendus märgib mõned oma sisemised liiklused, näiteks administraatori ja marsruudikaardi paketid, usaldusväärseks või taustaks, kuid seda sa sõnumi koostajast ei juhi.)

### Sõnumi piirangud

- **Maksimaalne pikkus:** 200 baiti (ASCII teksti puhul umbes 200 tähemärki)
- 200-baidine piir kehtib rakenduse sisesele koostajale — mesh-i koormuse piir on ise 233 baiti, seega teistelt saatjatelt (nt Rakenduse funktsioonid) saabuvad sõnumid võivad olla veidi pikemad
- **Kiiruse piiramine:** Mesh tagab eetriaja õigluse; suur sõnumite hulk võib olla piiratud
- **Kohaletoimetamine:** Sõnumid proovitakse automaatselt uuesti, kui kinnitust ei tule

## Parimad tavad

- Kasuta kanaleid rühmatööks
- Kasuta otsesõnumeid privaatseks suhtluseks inimeste vahel
- Hoia sõnumid lühikesed — mesh-i ribalaius on piiratud
- Seadista krüpteerimine tundlike sõnumite jaoks

## Seotud teemad

- [Sõlmed](nodes) — puuduta sõlme, et alustada otsesõnumit
- [Seaded — seade ja kasutaja](settings-radio-user) — kanali krüpteerimise ja eelseadistuste seadistamine
- [MQTT](mqtt) — kanali sõnumite sildistamine internetti
- [Kanali seadistus](https://meshtastic.org/docs/configuration/radio/channels) — üksikasjalikud kanali seaded meshtastic.org-is
