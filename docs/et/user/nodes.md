---
title: Sõlmed
parent: Kasutusjuhend
nav_order: 4
last_updated: 2026-12-22
description: Browse, filter, and sort mesh nodes — view details, signal quality, roles, and quick actions.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Sõlmed

Sõlmede ekraan loetleb kõik sinu kärgvõrgus nähtavad sõlmed.

## Sõlmede loend

Sõlmede loend näitab kõiki sõlmi, mida sinu sõlm on kuulnud, sealhulgas:
- **Sõlme nimi** — sõlme pikk nimi või sinu antud kuvanimi (vt [Kuvanimed](#kuvanimed))
- **Lühinimi** — 4-tähemärgiline tunnus
- **Signaali kvaliteet** — SNR, RSSI ja kvaliteedisõna, näidatakse ainult sõlmede puhul, mida sinu sõlm kuulis otse. Täieliku paigutuse korral näitab edastaja kaudu jõudnud sõlm siin oma hüpete arvu; ainult MQTT kaudu kuuldud sõlm ei näita kumbagi
- **Viimati kuuldud** — aeg viimasest sidest
- **Kaugus** — hinnanguline kaugus (kui asukohti jagatakse)
- **Kõrgus** — kõrgus sõlme viimasest asukohast, näidatakse ainult siis, kui asukoht seda sisaldab
- **Aku** — kaugsõlme aku tase (kui telemeetria on sisse lülitatud)

### Loendi näidatava valimine

Loendil on kaks tihedust, mida seadistatakse **Seaded → Sõlme paigutus** all. **Täielik** näitab kõiki välju, mille sõlm on edastanud, ja peidab need, mida ta pole edastanud. **Kompaktne** mahutab ekraanile rohkem sõlmi ja laseb sul väljad ise valida — **Toide**, **Viimati kuuldud aeg**, **Suhteline viimati kuuldud aeg**, **Kaugus ja suund**, **Hüppeid eemal**, **Signaal (ainult otsene)**, **Kanal** ja **Seade ja roll**. Lüliti **Keskkonnanäitajad** kehtib mõlemale tihedusele. Lülitite kohal olev eelvaade näitab mõju enne, kui ekraanilt lahkud.

### Lisaandmed sõlme all

Iga sõlme all olev lisarida koosneb kolmest osast, mis lülitatakse sisse **Seaded → Sõlme paigutus** all:

- **Keskkonnanäitajad** — anduri pinge ja vool (keskkonna- või toitetelemeetria paketist; aku protsendi kõrval olevat pinget ei korrata) ülal ning kõik ilmaandurid nende all (temperatuur, õhuniiskus, rõhk, tuul, vihm, valgus, UV ja muud). Ridu on nii palju, kui vaja.
- **Lisastatistika → Eeter** — lühikeste siltidega (ilma siltideta, kui on sisse lülitatud „Ainult ikoonid"). Hüppeid näitava sõlme puhul kuvatakse need ainult ikoonidena „Hüppeid" rea paremast servast, ilma eraldi reata: kanali kasutus ja õhuaeg (teiste kui sinu sõlmede puhul, sest sinu oma on juba kõrgemal näidatud) ning müratase (LNA korrektsiooniga, kui see on seadistatud).
- **Lisastatistika → Paketid** — eraldi rida paremas servas: TX, RX, B (halb), D (duplikaadid) ja Edast. (edastatud).
- **Lisastatistika → Riistvara** — eraldi rida paremas servas: protsessor, kasutatud mälu (RAM), flash ja PSRAM ning sõlme WiFi-signaali tugevus.

Kõik kolm statistikavalikut on vaikimisi sisse lülitatud. Näidatakse ainult sõlme pakettidest pärinevaid uusimaid andmeid, ilma ajaloo ja reaalajas mõõtmisteta; kui viimases paketis väärtust polnud, võetakse see varasemast. Väljad, mida sõlm ei saada, on peidetud.

Kuvamine: **Lehed** (üks leht korraga; lehed vahetuvad iseenesest, vasakule või paremale pühkimine vahetab need käsitsi ja peatab automaatse vahetuse hetkeks) või **Kõik korraga**. Lüliti **Ainult ikoonid (ilma siltideta)** töötab paigutusest sõltumatult ning eemaldab ka sõlmekaardilt hüpete ja kanali sildid (täispaigutuses); selle kõrval olev (i) nupp selgitab ikoone. Seadete eelvaade kajastab kõiki lüliteid korraga.

### Sõlme oleku näidikud

| Näidik | Tähendus |
|-------|---------|
| Roheline viimati kuuldud aeg | Sõlme on kuuldud viimase 2 tunni jooksul |
| Tavaline viimati kuuldud aeg | Sõlme pole kuuldud üle 2 tunni |
| Oranž viimati kuuldud aeg läbikriipsutatud signaaliikooniga | Sinu sõlme LoRa-seadete muutmisest saati pole teda kuuldud, seetõttu ei saa siit ühendust |
| Läbikriipsutatud nimi | Sõlm, mille oled ignoreerinud |
| ⭐ Lemmik | Sõlm, mille oled lemmikuks märkinud. |

Eraldi „eemal" tase puudub, kuid oranž kättesaamatu olek on rohelisest tähtsam: sõlm võib olla võrgus, kuid sinu praeguste seadetega siiski kättesaamatu. MQTT kaudu teadaolevaid sõlmi ei näidata kunagi kättesaamatuna. Oranž olek nõuab, et sinu sõlm töötaks püsivaraga 2.8.1 või uuemaga — esimene väljaanne, mis teatab, milliseid sõlmi see on oma praeguste LoRa-seadetega kuulnud.

### Aku värvid loendis

Sõlmede loendis olev aku tase on värvitud, et toiteolukorda näeks ühe pilguga. Värvid on samad, mis kogu rakenduses:

| Värv | Aku tase | Tähendus |
|-------|---------------|---------|
| Kuldne | 50% ja rohkem (ja väline toide) | Hea |
| Punane | 20% kuni 49% | Rahuldav: aeg mõelda laadimisele |
| Lilla | alla 20% | Madal: sõlm võib peagi võrgust välja kukkuda |

Väliselt toidetud sõlm (adapter, päikesepaneel) näidatakse täis laetuna.

### Võrgu tervis ja värvid

Ekraan **Võrgu tervis** näitab kõigi sõlmede olekut korraga. Üleval on rõngas, mis näitab heas seisus sõlmede osakaalu, iga oleku sõlmede arvu ja seda, mitu on võrgus. Igal sakil (Toide, Signaal, Eeter, Keskkond, Ressursid, Liiklus, Naabrid) on ikoon selle sakil oleva halvima sõlme värvis.

| Värv | Tähendus |
|-------|---------|
| Kuldne | Hea |
| Punane | Rahuldav |
| Lilla | Halb |
| Valge (heledal teemal must) | Väga halb |
| Hall | Andmed puuduvad hindamiseks |

Piirid igal sakil:

- **Toide**: hea: 50% või rohkem või väline toide; rahuldav: 20–49%; halb: 5–19%; väga halb: alla 5%.
- **Signaal**: sõlme värv järgib selle müratasemet (noise floor) pärast LNA-korrektsiooni, kui see on seadistatud: hea alla -100 dBm; rahuldav -100 kuni -90 dBm; halb -90 kuni -80 dBm; väga halb -80 dBm ja üle selle. Nimekirjas olev suur number ongi see müratase. SNR (graafikutel, kokkuvõttes ja aruandes) hinnatakse nagu sõlmede loendis, raadio presetti ja seadistuste järgi, vt [Kuidas MT_SW signaalimõõtja töötab](signal-meter).
- **Eeter** (kanali kasutus): hea: alla 15%; rahuldav: 15–25%; halb: 25–40%; väga halb: 40% ja rohkem.
- **Naabrid**: hea: 3 või rohkem; rahuldav: 2; halb: 1; väga halb: 0.
- **Keskkond, ressursid, liiklus**: värvilist hinnangut ei anta; kaart näitab, mitu sõlme andmeid edastab.

Nupp **Ainult probleemid** jätab alles ainult halvaks või väga halvaks hinnatud sõlmed. Ülariba (i) nupp meenutab valitud sakil neid värve ja piire.

Sõlme puudutamine avab selle üksikasjad. Seal näed samu andmeid nelja viisil: **Joon** (värvitsoonidega), **Mõõdik**, **Ribad** ja **Soojuskaart** ning aku, SNR-i ja kanali kasutuse puhul ka riba **Aeg igas olekus**. Ülariba ikoon **Kokkuvõte** avab kogu võrgu kokkuvõtte graafikutega; seda saab jagada või salvestada PDF-ina, HTML-lehena, Markdownina, tekstina või CSV-na.

### Sõlme rollid

Sõlmi saab seadistada erinevate rollidega, mis mõjutavad nende käitumist kärgvõrgus:

| Roll | Kirjeldus |
|------|-------------|
| Client | Tavaline lõppkasutaja sõlm |
| Client Base | Lemmiksõlmede liiklust käsitletakse Router Late prioriteediga; kogu muud liiklust nagu Client |
| Client Mute | Võtab vastu, kuid ei edasta |
| Client Hidden | Nagu Client Mute, lisaks peidetud sõlmede loendist |
| Router | Eelistab sõnumite edastamist; jääb ärkvel, et edastada |
| Router Late | Infrastruktuuri sõlm, mis edastab korra uuesti, kuid alles pärast kõiki teisi režiime (annab täiendavat katvust) |
| ~~Router Client~~ | ⚠️ **Aegunud** (eemaldatud püsivaras 2.3.15) — ei ole enam valitav; kasuta selle asemel Routerit või Clienti |
| ~~Repeater~~ | ⚠️ **Aegunud** (eemaldatud püsivaras 2.7.11) — ei ole enam valitav; kasuta selle asemel Routerit |
| Tracker | Optimeeritud asukoha edastamiseks kindlate ajavahemike järel |
| Sensor | Optimeeritud telemeetria edastamiseks |
| TAK | Suhtleb TAK-süsteemidega (saadab ja võtab vastu CoT-sõnumeid) |
| TAK Tracker | Ainult TAK-asukoha edastamine |
| Lost and Found | Saadab oma asukoha vaikekanalile tekstisõnumina kindlate ajavahemike järel, et kadunud sõlme aidata leida |

### Rolli valimine

Enamik kasutajaid peaks jätma vaikerolli **Client**. Kaalu teist rolli, kui:

- **Router** — sul on sõlm kindlas kõrges kohas, kus on usaldusväärne toide (katusel, mäel). Routerid jäävad pidevalt ärkvele, et edastada teistele sõnumeid, ja on kärgvõrgu katvuse laiendamiseks hädavajalikud. Ära kasuta Routerit patareitoitel käsiseadmetes.
- **Router Late** — infrastruktuuri sõlm, mis edastab paketid alati korra, kuid alles pärast kõigi teiste marsruutimisrežiimide järjekorda. Annab kohalikele rühmadele täiendavat katvust, ilma et konkureeriks põhiroutereitega.
- **Client Base** — lemmiksõlmede saadetud ja neile saadetud liiklust käsitletakse Router Late prioriteediga (nii saavad need sõnumid lisakatvuse), kõike muud käsitletakse tavalise Clientina.
- **Client Mute** — tahad kärgvõrgu liiklust vastu võtta, kuid mitte edastamisse panustada. Kasulik ainult jälgimiseks mõeldud sõlmedele või tihedate alade ummikute vähendamiseks.
- **Tracker** — valvamata sõlm, mille ainus ülesanne on edastada oma GPS-asukohta (nt sõiduk, lemmikloom või vara). Magab edastuste vahel, et säästa akut.
- **Sensor** — valvamata sõlm, mis edastab keskkonnatelemeetriat (temperatuur, õhuniiskus, õhukvaliteet). Toiteprofiil on sarnane Trackeri omaga.
- **TAK / TAK Tracker** — vajalik ainult ATAK/WinTAK-süsteemidega suhtlemiseks. Üksikasjad: [TAK-integratsioon](tak).

> 💡 **Nipp:** Kärgvõrk toimib kõige paremini, kui enamik sõlmi on **Client** või **Router**. Liiga paljud Client Mute sõlmed vähendavad kärgvõrgu vastupidavust; liiga paljud Routerid tihedas piirkonnas võivad tekitada ummikuid. Heaks reegliks on üks Router iga 5–10 Clienti kohta sinu piirkonnas.

### Turvanäidikud

Igal sõlmel on sõlmede loendis nime kõrval üks turvaikoon. Puuduta seda, et lugeda, mida see tähendab, ja vali selles dialoogis **Näita kõiki tähendusi**, et näha täielikku selgitust. Üksikasjade ekraan näitab sama olekut sõnadega reas **Turvalisus**, mis avab sama dialoogi.

| Ikoon | Tähendus | Kuvatakse |
|------|-----------|-----------|
| Isik kilbiga (roheline) | **Kontrollitud kontakt** — oled selle sõlme võtme kontrollinud isiklikult, vahetades kontakti QR-koode, seega on identiteet kinnitatud. Loendis kõige tugevam usaldus. Ka sinu ühendatud sõlm kannab seda | Mis tahes püsivara versioon |
| Sõlmede ikoon kilbiga (roheline) | **Allkirjastatud sõlm** — see sõlm allkirjastab oma edastused identiteedivõtmega, seega on tema identiteet ajas järjepidev, kuid sa pole seda isiklikult kontrollinud. Püsivaral 2.8 ilmub ikoon pelgalt versiooni põhjal, enne kui ühtegi allkirjastatud edastust on kuuldud | Püsivara 2.8 või uuem ning iga sõlm, mille allkirjastatud edastuse sinu sõlm on kontrollinud |
| 🔒 Suletud lukk (roheline) | **Avaliku võtmega krüpteerimine**: avalik võti on olemas ja sobib, seega on otsesõnumid sellele sõlmele krüpteeritud, välja arvatud juhul, kui sinu sõlm on litsentsitud | Püsivara enne 2.8 või teadaolev versioon puudub |
| 🔓 Avatud lukk (kollane) | **Avalik võti puudub**: selle sõlme avalikku võtit pole saadud, seega ei saa talle otsesõnumit saata, välja arvatud juhul, kui sinu sõlm on litsentsitud. Võtme saamiseks kasuta sõlme üksikasjade lehel nuppu **Küsi kasutajateavet** | Püsivara enne 2.8 või teadaolev versioon puudub |
| Läbikriipsutatud võti (punane) | **Avaliku võtme vastuolu** — pärast võtme salvestamist saabus sellele sõlmele teistsugune võti. Enne usaldamist uuri | Mis tahes püsivara versioon |

Iga püsivara 2.8 või uuema sõlm allkirjastab oma edastused, seega sellel püsivaral on allkirjastatud olek lähtepunkt ja lukke ei näidata.

Otsesõnumid kasutavad avaliku võtmega krüpteerimist, seega vajab sinu sõlm enne saatmist teise sõlme avalikku võtit. Saatmisest keeldutakse, selle asemel et langeda tagasi kanali krüpteerimisele. Litsentsitud (Ham) sõlm ei vaja võtit: ta ei krüpteeri kunagi, seega tema otsesõnumid lähevad krüpteerimata ja need võtab vastu ainult litsentsitud sõlm. Võtmed saabuvad sõlme teabe sees, seetõttu avatud lukk tavaliselt kaob ise, kui sõlmelt on korralikult midagi kuuldud.

Vastuolu ei asenda kunagi võtit, mis sul juba on. Rakendus säilitab esimese salvestatud võtme ja keeldub uuest, nagu teeb ka püsivara, nii et juhuslik või vaenulik sõlmeteave ei saa vaikselt katkestada krüpteeritud sõnumsidet kontaktiga. Sõlme üksikasjade lehel näed mõlemat võtit, **Salvestatud avalik võti** ja **Uus avalik võti**; puuduta kumbagi ja hoia all, et see kopeerida.

Püsivaral 2.8 tuletatakse sõlme number avalikust võtmest, kuid võtit, mis annab valitud numbri, on lihtne genereerida, seega sobiv number ei tõesta midagi. Kui mõlemad võtmed annavad sõlme numbri, hoiatus seda ütleb.

Võrdle mõlemat võtit omanikuga enne kummagi usaldamist. Alles siis, kui omanik kinnitab uue võtme (näiteks pärast sõlme lähtestamist püsivaral vanemal kui 2.8), puuduta sõlme seadmega ühendatuna, vali **Eemalda** ja lase kahel sõlmel võtmed uuesti vahetada. Varasem eemaldamine tähendab, et sinu sõlm usaldab seda võtit, mida ta esimesena kuuleb, mis ei pruugi olla omaniku võti.

## Kiirtoimingud

Sõlmede loendist saad:
- **Puudutada** sõlme, et näha selle üksikasjade lehte
- **Puudutada ja hoida** kiirtoimingute jaoks:
  - **Sõnum**, et avada otsesõnum
  - **Määra kuvanimi**, et anda sõlmele [kohalik nimi](#kuvanimed)
  - **Lisa lemmikutesse** või **Eemalda lemmikutest**
  - **Vaigista teavitused** või **Tühista vaigistus**, mida näidatakse ainult siis, kui sinu oma sõlm on teatanud püsivara 2.7.18 või uuemast
  - **Marsruudi jälgimine**, mis kuvab **Marsruudi jälgimine N s pärast** ja jääb pärast iga marsruudipäringut 10 sekundiks keelatuks
  - **Ava kompass**, asukohaga sõlme puhul
  - **Ava kärgvõrgu vaade**, asukohaga sõlme puhul telefonil, mis toetab [AR-kärgvõrgu vaadet](map-and-waypoints#ar-mesh-vaade)
  - **Ignoreeri** või **Eemalda ignoreeritute hulgast**
  - **Eemalda**

Ignoreeritud sõlme puhul on lemmiku-, sõnumi-, marsruudi jälgimise ja eemaldamise toimingud keelatud.

Selle asemel puuduta **oma sõlme** ja hoia all, siis avaneb sellele oma menüü, kus on ainult need toimingud; igaüks neist näidatakse ainult siis, kui sõlm on ühendatud:

- **Uuenda olekut** avab kasutajaseadete ekraani, kus kursor on juba olekuteksti väljal. Vajab püsivara 2.7.20 või uuemat koos lisatud olekumooduliga. Väljale endale vaata [Seaded — Seade ja kasutaja](settings-radio-user).
- **Muuda nime** avab [Seaded — Seade ja kasutaja](settings-radio-user), kus muudad nime, mille sinu sõlm kõigile edastab.
- **Jaga kontakti** avab [kontaktidialoogi](#kontakti-jagamine), püsivaral 2.6.8 või uuemal.

## Kontakti jagamine

Sõlme üksikasjade ekraanil puuduta **Jaga kontakti**, et luua selle sõlme link ja QR-kood. Samast dialoogist avab **Jaga linki** Androidi jagamisvaliku, kus QR-kood on lisatud pildina, nii et inimene, kellele saadad, saab selle skannida teiselt ekraanilt (arvutis salvestab **Salvesta QR-kood** koodi PNG-na). **Kirjuta NFC-sildile** salvestab selle kirjutatavale NFC-sildile ja **Kopeeri** paneb selle lõikelauale. Kui see dialoog on lahti ja ees, pakub telefon sama linki ka igale NFC-lugejale, nii et keegi saab kontakti, puudutades oma telefoni sinu telefoniga, ilma sildita.

Oma kontakti sel viisil jagades märgitakse see isiklikult kontrollituks, nii et selle importija näeb ikooni **Kontrollitud kontakt**, mitte allkirjastatud ikooni. Teise inimese kontakti edastamisel antakse edasi ainult see, mida sinu rakendus on nende kohta juba salvestanud.

### Nimesildi printimine

Androidi telefonil Bluetoothiga prindib **Prindi silt** samas dialoogis kontakti nimesildina Niimbot D110 märgistusprinteril, mis on laetud 12 mm lõikelabelitega, või Niimbot B1-l, mis on laetud 50 mm laiuste lõikelabelitega. Silt sisaldab kontakti QR-koodi, lühi- ja pikka nime ning sõlme ID-d. D110 puhul asub üksainus emoji lühinimena paremal nagu nõel ja pikast nimest saab suur rida.

Printimislehel on silt kujul, nagu see prinditakse. Vali **Sildi pikkus**, et sobitada see rulliga: D110 puhul 30 mm või 40 mm (40 mm silt lisab päisepanni), B1 puhul 30 mm, 50 mm ümmargune või 80 mm. B1 prindib kaardi, mille ülaosas on päisepann, nimed ja sõlme ID vasakul ning QR-kood paremal; 80 mm kaart on sama, suurem. Ümmargusel sildil on päisepann ülaosas, lühinimi QR-koodi kohal ning pikk nimi ja sõlme ID selle all. Leht paigutab sildi D110 jaoks, kuni B1 on ühendatud, ja sellest alates viimati kasutatud printeri jaoks. Lülita printer sisse, sulge Niimboti rakendus, kui see on avatud, ja puuduta printerit, kui see ilmub jaotisse **Printer**, seejärel puuduta **Prindi**. Rakendus mäletab pikkust ja printerit ning ühendub sellega uuesti järgmisel korral, kui see on sisse lülitatud ja leht avatud. Printeril on oma Bluetooth-ühendus, seega sinu sõlm jääb ühendatuks.

Liiga pikk nimi, mis muudaks QR-koodi skannimiseks liiga tihedaks, lühendatakse ainult koodi sees, mitte sildil. Sildile mahtumatu nimi lõigatakse kolmikpunktiga (…). Kui printer seiskub, ütleb leht, miks, näiteks avatud kaas või puuduvad sildid.

Teise inimese kontakti lisamiseks kasuta sõlmede loendi importimisnuppu ja vali **Skanni jagatud kontakti QR-kood**, **Skanni jagatud kontakt NFC-ga** või **Sisesta jagatud kontakti URL**. Rakendus palub sul kinnitada nupuga **Importida jagatud kontakt?** ja hoiatab, kui kontakt on sul juba olemas.

## Kuvanimed

Igale sõlmele saad anda kohaliku kuvanime, mis asendab selle pika nime sõlmede loendis, sõlme üksikasjades, sõnumites, teavitustes, kaartidel ja sõlmede jälgija vidinas. Määra see sõlme pikal vajutusel menüüst (**Määra kuvanimi**) või kaardilt **Kuvanimi** sõlme üksikasjades. Tühja nime salvestamine tühjendab selle. Nimed on piiratud 36 baidiga UTF-8 kodeeringus, sama piiranguga nagu Apple'i rakenduses.

Avatar näitab alati sõlme edastatud lühinime. Kui kuvanimi on määratud, näitab sõlme üksikasjade vaade nime all reas **Pikk nimi** sõlme edastatud pika nime, nii et tegelik nimi jääb loetavaks.

Kuvanimed salvestatakse ainult sellele seadmele. Neid ei saadeta kärgvõrgus ega anta teisele rakendusele, seega QR-koodid, kontaktide jagamine, asukoha avamine kaardirakenduses ning sõnumite, sõlmede andmebaasi ja GPX-ekspordid kasutavad kõik sõlme tegelikku nime. Rakenduse varundustesse kuvanimed lähevad, samamoodi nagu märkmed. Sõlme eemaldamine eemaldab ka selle kuvanime.

Ka sinu oma sõlmel saab olla kuvanimi, kaardilt **Kuvanimi**. Kirje **Muuda nime** sinu oma sõlme pikal vajutusel menüüs teeb midagi muud: see muudab nime, mille sinu sõlm kõigile edastab.

## Filtreerimine ja sortimine

### Tekstiotsing

Sisesta väljale **Filter**, et filtreerida sõlmi pika nime, lühinime, sõlme ID (kuueteistkümnendsüsteemis või kümnendsüsteemis) või olekusõnumi järgi. Loend uueneb sisestamise ajal ning välja kohal olev rida loeb võrgus olevaid, näidatud ja kokku olevaid sõlmi.

### Filtrilülitid

Otsinguvälja lõpus olev sorteerimisnupp avab menüü, kus sorteerimisvalikud on jaotises **Sorteeri** ja need lülitid jaotises **Filtreeri**.

| Filter | Kirjeldus |
|--------|-------------|
| **Peida võrgust väljas olevad sõlmed** | Näita ainult sõlmi, mida on kuuldud viimase 2 tunni jooksul |
| **Näita ainult otseseid sõlmi** | Näita ainult sõlmi, mida sinu sõlm kuulis otse LoRa kaudu, ilma vahelüliti. MQTT kaudu kuuldud sõlmed jäetakse välja |
| **Kaasa tundmatud** | Näita sõlmi, mis pole veel kasutajateavet saatnud. **Vaikimisi sees**, nii et enne teabe saabumist kuuldud sõlm jääb nähtavaks; neil on märk, et teave on puudulik, ja neile ei saa otsesõnumit saata enne, kui nende kasutajateave toob avaliku võtme, välja arvatud juhul, kui sinu sõlm on litsentsitud — siis võtab sõnumi vastu ainult litsentsitud sõlm |
| **Välista infrastruktuur** | Peida infrastruktuuri rolliga sõlmed (Router, Router Late, Client Base ja vanad Repeater-sõlmed) ja iga sõlm, kellele ei saa sõnumit saata, olenemata rollist |
| **Välista MQTT** | Peida sõlmed, mida on kuuldud ainult MQTT interneti-sillast |
| **Peida kuulmata sõlmed** | Peida sõlmed, mida sinu sõlm pole kuulnud alates oma LoRa-seadete muutmisest. Vaikimisi väljas ja ei tee midagi, kui sinu sõlm ei tööta püsivaraga 2.8.1 või uuemaga |
| **Ainult allkirjastatud** | Näita ainult sõlmi, mille allkirjastatud edastusi sinu sõlm on tegelikult kuulnud ja kontrollinud. Rangem kui ikoon: sõlm versioonil 2.8 näib allkirjastatuna oma püsivara versiooni järgi, enne kui allkirjastatud edastus saabub, ja isiklikult kontrollitud kontakt vanemal püsivaral pole üldse allkirjastatud |
| **Ainult krüpteeritud** | Näita sõlmi, mille jaoks on salvestatud sobiv avalik võti, mida krüpteeritud otsesõnum vajab. Võtmevastuoluga sõlm jäetakse välja |
| **Näita ainult ignoreeritud sõlmi** | Asenda loend ignoreeritud sõlmedega. Kui see on sees, on kõik teised sõlmed peidetud ja loendi ülaosas ilmub riba, mis viib tagasi |

### Sõlmed, mida pole kuulnud sinu praeguste seadete järgi

Kui sinu sõlme LoRa-seaded muutuvad — teine eelseade, piirkond või sagedusjaotus —, on vanade seadete järgi kuulnud sõlmed loendis endiselt, kuid neid ei saa enam kätte. Püsivaral 2.8.1 või uuemal märgib rakendus need oranži viimati kuuldud ajaga ja läbikriipsutatud signaaliikooniga ning näitab loendi ülaosas riba: **N sõlme ei kuulda sinu praeguste LoRa-seadetega**. Arv ei arvesta sinu lemmikuid, sinu oma sõlme ega ainult MQTT kaudu kuuldud sõlmi.

Riba pakub kahte toimingut:

- **Jäta alles** sulgeb riba ja jätab iga sõlme paika. Rakendus mäletab valiku iga selle sõlme kohta, seega riba ilmub tagasi ainult sõlmede eest, mida pole alles jäetud. Alles jäetud sõlm, mille sinu sõlm jälle kuuleb, unustatakse ja loetakse uuesti pärast järgmist seadete muutust.
- **Eemalda** palub kinnitust ja kustutab seejärel kõik riba loetud sõlmed.

**Eemalda** on hulgikustutus ja seda ei saa tagasi võtta, seega kasuta **Jäta alles**, kui kavatsed naasta vanade seadete juurde. Eemaldatud sõlmed ilmuvad uuesti, kui sinu sõlm need uuesti kuuleb.

Filter **Peida kuulmata sõlmed** teeb sama peitmise, kustutamata midagi.

### Sortimisvalikud

| Sortimine | Kirjeldus |
|------|-------------|
| **Viimati kuuldud** | Viimati kuuldud sõlmed esimesena |
| **A-Z** | Järjestatud sõlme pika nime järgi |
| **Kaugus** | Lähimad sõlmed esimesena (nõuab asukoha jagamist) |
| **Hüpete kaugus** | Vähima edastushüppega sõlmed esimesena |
| **Kanal** | Rühmitatud kanali indeksi järgi |
| **MQTT kaudu** | Rühmitatud MQTT-ga kuuldud ja sõlme enda kuuldud järgi |
| **Lemmiku kaudu** (vaikimisi) | Lemmiksõlmed esimesena, seejärel ülejäänud |

## Sõlmed hüppe kohta

Puuduta sõlmede loendi ülariba hüpete histogrammi ikooni, et avada **Sõlmed hüppe kohta**, tulpdiagramm, mis näitab, mitu sõlme on igal hüppekaugusel (0 = otse, 1 = üks edastus kaugel jne). Filtreeri diagrammi viimase kuulmise ajavahemiku järgi — **Kõik**, **1 tund**, **8 tundi** või **24 h** —, et võrrelda viimast tundi pikema ajaga ja hinnata, kui hõivatud ja laiali on sinu kohalik kärgvõrk.

## Sõlme üksikasjad

Sõlme puudutamine avab üksikasjaliku vaate. Mõõdikute ja telemeetria täieliku teabe leiad [Sõlme mõõdikud](node-metrics).

Signaali kvaliteet hinnatakse sinu modemi eelseade järgi. Sama SNR võib olla hea pika ulatusega eelseadel ja halb kiiremal. Marsruudi jälgimise ja naabriinfo SNR-i värvid kasutavad samuti seda eelseadet. RSSI tekstil on oma tugevusvärvid; see mõjutab kvaliteedihinnangut ainult siis, kui on olemas ka müratasemi näit.

Kaardil Üksikasjad on sõlme lühinimi, roll, olekusõnum, ID-d, viimati kuuldud aeg, hüpete kaugus, tööaeg, SNR ja RSSI, viimane edastusviis, **Turvalisus** olek ja avalik võti:

![Sõlme üksikasjade jaotis](../../assets/screenshots/nodes_detail_section.png)

Reaalajas näidikud näitavad põhinäitajaid ühe pilguga:

| Näidik | Ekraanipilt |
|-----------|------------|
| Signaali kvaliteet | ![Signaal](../../assets/screenshots/nodes_signal_info.png) |
| Akutase | ![Aku](../../assets/screenshots/nodes_battery_info.png) |
| Hüpete arv | ![Hüpped](../../assets/screenshots/nodes_hops_info.png) |
| Viimati kuuldud | ![Viimati kuuldud](../../assets/screenshots/nodes_last_heard.png) |
| Kaugus | ![Kaugus](../../assets/screenshots/nodes_distance_info.png) |

### Riistvara toe olek

Kui sõlme riistvara on tuvastatud, nimetab üksikasjavaade seadme ja märgib selle toetuse oleku. See teave on võetud algse projekti seadmeregistrist, mitte rakendusest:

| Märk | Tähendus |
| --- | --- |
| Rosett (roheline) | **Toetatud** — riistvara, mida algne projekt aktiivselt toetab |
| Mutrivõti (taevassinine) | **Sõltumatu tootja riistvara** — sõltumatu tootja ehitatud ja testitud; näidatakse oma astmel, olenemata sellest, kas projekt on selle juba edutanud |
| Kontrollimata (punane) | **Kogukonna toetatud** — riistvara, mida projekt aktiivselt ei toeta, sealhulgas vanad plaadid |

Silt käib alati märgi kaasas, seega staatust ei edastata ainult värviga.

### 3D-seadme mudel

Kui MT_SW veebi-flasheril on sõlme riistvara 3D-mudel, kannab seadme pilt üksikasjade ekraanil 3D-märgist. Puuduta seda, et avada mudel täisekraanil, kus lohistamine seda pöörab. Google Play versioonidel paigutab **Vaata oma ruumis** mudeli ARCore abil tegelikule pinnale tegelikus suuruses, ja Androidi 10 ning uuemal avab päästiknupp vaate kaustas Pildid/MT_SW. FOSS- ja töölauaversioonid näitavad mudelit ilma AR-vaateta.

Mudelit saab pöörata ka brauseris ning iPhone’is ja iPadis, samuti ilma AR-vaateta.

Banaaninupp (**Banaan mõõtkavaks**) paigutab tegelikus suuruses banaani seadme kõrvale, nii mudelivaatajas kui AR-vaates. Banaan on 185 mm (7,3 tolli) kõrge, nii et näitab, kui suur seade on. See on iga kord mudeli avamisel välja lülitatud.

### Seadme lingid („Tahan ühte")

Kui sõlme riistvara on tuvastatud, näitab üksikasjade vaade kokkuklapitavat jaotist **„Tahan ühte"**, mis viitab kohtadele, kust seadet osta või millest rohkem teada saada: tootja tootelehele, tootevariantidele ja piirkondlikele turuplatsi kirjetele (nagu AliExpress, Amazon ja toetatud jaemüüjad), filtreeritud sinu riigi järgi. Iga link avaneb läbi ümbersuunamisteenuse `msh.to`. Seadmetel, millele vastavaid linke pole, jaotist ei kuvata.

Täielik sirvitav kataloog kõigist linkidest on samuti kättesaadav **Seaded → Seadme lingid** all. Kirje on peidetud, kui oled kaugsõlme seadistused avanud.

Osa neist on partnerlingid. Mõlemad kohad ütlevad seda linkide kohal: tootelingid võivad olla partnerlingid ning ostud võivad tuua projektile provisjoni.

### Kaugkäsurida

**Ava terminal** sõlme kaardil **Administreerimine** avab käsurea Linuxi sõlmel, mis töötab `meshtasticd` versiooniga 2.8.2 või uuemaga, edastatuna kärgvõrgu kaudu. Sõlm aktsepteerib seda ainult sõlmelt, mille avalik võti on tema nimekirjas **Security → Admin key**, sama nimekiri, mida kasutatakse kaughalduseks. Käsurida on välja lülitatud, kuni sõlme haldaja selle sisse lülitab, käsuga `DMShell: true` jaotises `Security` failis `config.yaml`. Rakendus alustab selleks esmalt administraatori seanssi, kui seda pole, ja kaardi pealkiri näitab, kas see on aktiivne. Rida võib ilmuda igal `meshtasticd` sõlmel enne, kui rakendus teab selle püsivara versiooni; vanem sõlm keeldub käsureast seansi avamisel. Terminal võtab kogu akna. Kui sõlm ei vasta kunagi, ütleb ekraan seda ühe minuti pärast; sõlm, millel käsurida on välja lülitatud, ei vasta üldse.

Kärgvõrk edastab paar sada baiti sekundis ja terminal on selle järgi ehitatud:

- Kui sõlm on kaja tagastanud rea esimese märgi, kuvatakse sinu sisestatu **allajoonituna** kursori juures, kuni sõlm selle tagasi kajastab. Kaja mittetagastava küsimuse puhul, näiteks parooli puhul, ei kuvata sisestatut üldse; reziimis „Rida" maskeerib käsurea kast oma teksti ja hoiab selle ajaloost eemal.
- Alapealkirjas on näidatud mõõdetud edasi-tagasi aeg. Kui sõlm lakkab vastamast, ütleb terminali ülaosas olev rida, kui kaua tagasi seda viimati kuuldi.
- Kahel lisaklahvirea real on **ESC**, **TAB**, nooled, **HOME**, **END**, **PGUP** ja **PGDN**. **CTRL** ja **ALT** on püsivad: puuduta üks kord, et rakendada järgmisele klahvile, kaks korda, et lukustada, kolmas kord, et vabastada. **CTRL** ja seejärel **c** katkestab käimasoleva käsu. Riistvaralise klaviatuuri Ctrl ja Alt töötavad tavapäraselt.
- **Reziim „Rida"** menüüs **⋮** annab sulle käsuväljaga kasti: iga käsk saadetakse ühe edastusena, **↑** ja **↓** kutsuvad varasemaid käske üles ilma sõlme küsimata ning nupud pakuvad levinud käske `meshtasticd` hosti jaoks. See on hõivatud kärgvõrgus kõige odavam viis käsurea kasutamiseks.
- Menüü **⋮** võimaldab ka lõikelaualt kleepida ja muuta teksti suurust.

Värvid, edenemisread ja `clear` kuvatakse nii, nagu lauaarvuti terminalis. Täisekraani programmid, nagu `vi` või `top`, joonistavad iga klahvi peale kogu ekraani uuesti, mida kärgvõrk kanda ei suuda, seega terminal näitab selle asemel teadet.

## Kui sõlmi ei ilmu

Loend jääb tühjaks, kuni sinu sõlm kuuleb mõnda teist sõlme.

- **Seade pole ühendatud** — rakendus pole sõlmega ühendatud. Vaata [Ühendused](connections).
- **Sõlmede otsimine** — sõlm on ühendatud ja kuulab, kuid midagi pole veel saabunud. Kontrolli, et selle piirkond ja modemi eelseade vastavad sinu ümber olevale kärgvõrgule, ning jäta **Kaasa tundmatud** sisse, et sõlm, mis pole veel oma nime saatnud, ilmuks siiski. Vaata [Seaded — Seade ja kasutaja](settings-radio-user).
- Oodatud sõlm puudub — kontrolli filtrilüliteid. **Näita ainult otseseid sõlmi**, **Välista MQTT** ja **Välista infrastruktuur** peidavad igaüks terve sõlmede kategooria.

## Seotud teemad

- [Sõlme mõõdikud](node-metrics) — üksikasjalikud telemeetria paneelid igale sõlmele
- [Sõnumid ja kanalid](messages-and-channels) — saada sõlmele otsesõnum
- [Kaart ja teekonnapunktid](map-and-waypoints) — vaata sõlmede asukohti kaardil
- [Kohalik kärgvõrgu avastamine](discovery) — marsruudi jälgimine ja naabriinfo topoloogia uurimiseks
- [Signaalimõõtja](signal-meter) — mida signaali ribad tähendavad
