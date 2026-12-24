---
title: Alustamine
parent: Kasutusjuhend
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Alustamine

See leht käsitleb MT_SW Androidi rakenduse esmakäivitamise voogu, seda, milleks iga luba on, ja seda, kuidas neid hiljem uuesti vaadata.

## Esmakäivitus

Kui avad rakenduse esimest korda, juhendab see sind tutvustava voo kaudu, mis seadistab olulised load ja seaded. Täida iga samm järjekorras või jäta see vahele — ükski siinne samm ei ole ainult ühekordne pakkumine. Iga luba saab hiljem üle vaadata ja anda rakenduse sees jaotisest **Seaded → Load**.

### Tervitusekraan

Tervitusekraan tutvustab MT_SW-d kolme funktsiooniga reaga:

| | |
|---|---|
| **Püsi ühenduses kõikjal** | Suhtle ilma mobiilivõrguta sõprade ja kogukonnaga kaugemates paikades. |
| **Loo oma võrgud** | Seadista lihtsalt privaatsed kärgvõrgud turvaliseks ja usaldusväärseks suhtluseks kaugetes piirkondades. |
| **Jälgi ja jaga asukohti** | Jaga oma asukohta reaalajas ja hoia oma rühm koos integreeritud GPS-funktsioonide abil. |

Seadistusvooga edasi liikumiseks puuduta **Alusta**.

![Tervitusekraan](../../assets/screenshots/onboarding_welcome.png)

## Load

Rakendus küsib seadistamise ajal mitut luba. Igaühel on oma konkreetne eesmärk ja mõned on põhifunktsioonide jaoks vajalikud.

### Bluetooth-i luba

Bluetooth on sinu telefoni ja kärgvõrgu sõlme peamine ühendusviis. Ekraan **Bluetooth** näitab, mida luba sulle annab:
- **Avastamine** — leia ja tuvasta lähedal olevad MT_SW seadmed.
- **Seadistamine** — halda juhtmevabalt oma seadme seadeid ja kanaleid.

Androidis 12 ja uuemal küsib Android ühe korra loa **Lähedalasuvad seadmed** eest ja see üks luba katab nii otsingu kui ühendamise. Ilma selleta tuleb kasutada USB- või TCP-ühendust. Riistvaral ilma Bluetooth LE-ta jäetakse see ekraan seadistusest välja.

### Asukohaluba

> ℹ️ **Märkus:** Androidis 12 ja uuemal asukohta Bluetooth-i jaoks ei nõuta. **Androidis 11 ja vanemal** näidatakse üks asukohasamm Bluetooth-i ekraanil, mitte kaks — need versioonid käsitlevad Bluetooth-i otsingut asukohafunktsioonina, seega rakendus küsib asukohta, mitte „Lähedalasuvaid seadmeid". Kahekordne küsimine viiks sind punkti, kus Android ei pakuta dialoogi enam üldse (teine keeldumine Androidis 11; märkeruut „Ära küsi uuesti" Androidis 10 ja vanemal). **Androidis 12 ja uuemal** on need kaks eraldi: „Lähedalasuvad seadmed" on deklareeritud `neverForLocation`, ja asukoha keeldumine ei takista sul sõlme leidmast ega sellega ühendumast.

MT_SW kasutab sinu asukohta ka:
- sinu positsiooni näitamiseks kärgvõrgu kaardil
- kauguste arvutamiseks teiste sõlmedeni
- sinu GPS-koordinaatide jagamiseks teiste kärgvõrgu liikmetega (kui see on sisse lülitatud)

Androidis 12 ja uuemal vali oma asukoha jagamiseks kärgvõrguga **Täpne**: ligikaudne luba näitab sind küll kaardil, kuid asukoha jagamine vajab täpset asukohta.

Anna luba **„Kui rakendust kasutatakse"**. Rakendus ei küsi taustal asukohta — `ACCESS_BACKGROUND_LOCATION` pole tema manifestis —, seega Android ei paku valikut „Alati", ja asukohauuendused toimuvad siis, kui rakendus on esiplaanil või töötab oma esiplaani teenusena.

Keeldumine jätab ülejäänud rakenduse toimima: Androidis 12 ja uuemal ei mõjuta see Bluetooth-i ning ainult kaardi asukoht ja asukoha jagamine lähevad välja. Androidis 11 ja vanemal peatub ka Bluetooth-i otsing, sest selle taha Android selle loa paneb — ja skaneerimine ei tagasta midagi enne, kui süsteemi **Asukohateenused** on samuti sisse lülitatud.

### Teadistuste luba

Teavitused hoiatavad sind:
- sõnumite eest kanalitelt ja otsesõnumitest
- uute sõlmede eest, mis kärgvõrku liituvad
- kaugsõlme madala aku eest

Teavituste eelistusi saab hiljem Androidi süsteemiseadetes peenhäälestada — rakendus loob iga kategooria jaoks eraldi teavituskanali (ja mõned sisemised, näiteks taustateenuse oma), nii et saad need eraldi lubada või vaigistada.

### Kriitiliste hoiatuste luba

Kriitilised hoiatused on kõrge prioriteediga teavitused, mis läbivad režiimi Mitte segada — hädaolukordade kärgvõrgu hoiatuste ja kiireloomuliste sõnumite jaoks.

See samm ei ole käitusaegne loakküsimus. Ei ole nuppu lubamiseks ega keeldumiseks: nupp avab rakenduse **Hoiatusteavitused** kanali Androidi süsteemiseadete lehe, kus sa ise lülitad läbimurde-režiimi sisse. Puuduta **Seadista kriitilised hoiatused**, et avada see leht, või **Jäta vahele**, et edasi liikuda — sama lehe leiad hiljem MT_SW Androidi teavitusseadetest. See samm ilmub ainult siis, kui lubasid teavitused eelmisel ekraanil; jäta need vahele või keeldu neist ja seadistus lõpeb seal.

### Lubade hilisem ülevaatamine

Jaotis **Load** jaotises **Seaded** näitab kokkuvõtet, kus iga käitusaegne luba seisab. Androidis 12 ja uuemal on seal viis rida: **Lähedalasuvate seadmete luba** (Bluetooth), **Asukohaluba**, **Rakenduse teavitused**, **Kaamera luba** (kanalite, kontaktide ja ühendamiskoodide QR-koodide skannimiseks) ning **Kohaliku võrgu luba** (sõlmede leidmiseks ja nendeni jõudmiseks sinu WiFi-võrgus). Riistvaral ilma Bluetooth LE-ta jäetakse rida **Lähedalasuvate seadmete luba** välja. Androidis 11 ja vanemal katab üks rida **Asukohaluba** nii Bluetooth-i kui asukoha, seega on neid neli. Viimased kaks ei küsita seadistamise ajal kunagi — ainult siis, kui funktsioon neid esmakordselt vajab.

Jaotis ütleb *Kõik lubatud*, kui iga luba on antud, *Miski ei vaja sinu tähelepanu*, kui mõnda ei ole kunagi küsitud, ja nimetab arvu, kui mõni on keelatud — sel juhul laieneb jaotis ise. Puuduta rida, et seda igal ajal laiendada või kokku voltida:

| Olek | Mis juhtub rea puudutamisel |
|---|---|
| **Lubatud** | Avab süsteemilehe, kus saad seda üle vaadata või tühistada |
| **Pole veel küsitud** | Küsib seda |
| **Keelatud — vali lubamiseks** | Selgitab, milleks luba on, ja küsib uuesti, kui nõustud |
| **Blokeeritud — vali süsteemiseadete avamiseks** | Android ei näita oma dialoogi enam, seega see avab lehe, kus saad luba tagasi sisse lülitada |
| **Pole sellel Androidi versioonil vajalik** | Ei midagi — luba seadmel ei eksisteeri |
| **Ainult ligikaudne** | Näidatakse asukohareal, kui asukoha jagamine on sees ja Android annab ainult ligikaudse asukoha. Jagamine vajab täpset asukohta |

See on kõige olulisem teavituste puhul. Kui keeldud neist seadistamise ajal, on see rida tagasitee: Android lõpetab dialoogi näitamise, kui oled kindlalt keeldunud (teine keeldumine), ja siis muutub see rida olekuks **Blokeeritud** ning saadab sind süsteemiseadete lehele. Teavituste küsimise dialoog on olemas ainult Androidis 13 ja uuemal — vanemates versioonides on teavitused vaikimisi sees ja neid haldab Androidi oma seadete kaudu.

## Pärast seadistamist

Kui oled load andnud, avab rakendus põhiliidese. Sinu esimene tegevus peaks olema ühendumine kärgvõrgu sõlmega — täpsed juhised leiad lehelt [Ühendused](connections). Sõlm, millel pole veel LoRa piirkonda, avab esimesel ühendamisel juhendatud seadistuse — vt [Pärast esimest ühendust](connections#pärast-esimest-ühendust).

> 💡 **Nipp:** Kui jätsid seadistamise ajal mõned load vahele, ava rakenduses jaotis **Load** jaotisest **Seaded**. Iga käitusaegne luba on seal loetletud oma praeguse olekuga ja teega tagasi — sealhulgas teavitused, mille süsteem ei küsi uuesti omal algatusel.

Funktsioonid küsivad luba ka kontekstis. Vahelehel **Ühenda** näitab seadmete loendi kohal kaart, mis selgitab, milleks Bluetooth-i luba on, ja pakub nuppu **Anna luba**; kui Android ei küsi enam, muutub see nupp **Ava seaded**-ks.

## Google TV-l

> Teleriversiooni me praegu ei väljasta.

Rakendus paigaldub Google TV-le ja töötab ainult pultiga. Seadistus lõpeb pärast Bluetooth-i sammu. Fookus näitatakse rõngana ning sõlmede ja kontaktide loendid avanevad oma esimesel real; **Tagasi** sisu seest viib aktiivsesse vahelehte ja teine **Tagasi** viib avalehele. Kaardil alustab **Vali** suunapuldiga liigutamist, teine **Vali** suumib sisse, hoides all suumib välja ja **Tagasi** lahkub. Jaotises **Kanalid** on igaühe kõrval **Liiguta üles**, **Liiguta alla** ja **Kustuta**.

Uus kärgvõrkudega? Juhend [alustamiseks](https://meshtastic.org/docs/getting-started) meshtastic.org-il käsitleb riistvara valikut, sõlme esialgset seadistamist ja sinu esimest kärgvõrgu seadistust.

## Seotud teemad

- [Ühendused](connections) — seo oma esimene sõlm
- [Sõnumid ja kanalid](messages-and-channels) — saada oma esimene sõnum
- [Sõlmed](nodes) — vaata, kes veel sinu kärgvõrgus on
- [Kaart ja teekonnapunktid](map-and-waypoints) — vaata sõlmede asukohti
- [Seaded — Seade ja kasutaja](settings-radio-user) — seadista oma sõlm ja kasutajaprofiil
