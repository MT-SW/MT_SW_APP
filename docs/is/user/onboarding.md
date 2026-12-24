---
title: Að byrja
parent: Notendahandbók
nav_order: 1
last_updated: 2026-12-18
description: First-launch setup — permissions, onboarding flow, and next steps after connecting your node.
aliases:
  - first-launch
  - setup
  - intro
---

# Að byrja

Þessi síða fjallar um fyrstu ræsingu Android-appsins MT_SW, til hvers hver heimild er, og hvernig hægt er að skoða þær aftur síðar.

## Fyrsta ræsing

Þegar þú opnar appið í fyrsta sinn leiðir það þig í gegnum kynningarferli sem stillir nauðsynlegar heimildir og stillingar. Ljúktu hverju skrefi í röð eða slepptu því — ekkert hér er einskiptis tilboð. Hverja heimild má skoða og veita síðar úr kaflanum **Permissions** á **Stillingar** inni í appinu.

### Velkomuskjár

Velkomuskjárinn kynnir MT_SW með þremur eiginleikalínum:

| | |
|---|---|
| **Vertu tengd(ur) hvar sem er** | Hafðu samskipti án farsímasambands við vini þína og samfélag. |
| **Búðu til þín eigin net** | Settu auðveldlega upp einkanet fyrir mesh fyrir örugg og áreiðanleg samskipti á afskekktum svæðum. |
| **Rekja og deila staðsetningum** | Deildu staðsetningu þinni í rauntíma og haltu hópnum samstilltum með innbyggðum GPS-eiginleikum. |

Ýttu á **Get started** til að halda áfram í gegnum uppsetninguna.

![Velkomuskjár](../../assets/screenshots/onboarding_welcome.png)

## Heimildir

Appið biður um nokkrar heimildir við uppsetningu. Hver þeirra þjónar ákveðnum tilgangi og sumar eru nauðsynlegar fyrir kjarnavirknina.

### Bluetooth-heimild

Bluetooth er aðal tengileiðin milli símans þíns og mesh-hnúts. Skjárinn **Bluetooth** sýnir hvað heimildin gefur þér:
- **Uppgötvun** — finndu og auðkenndu MT_SW-tæki nálægt þér.
- **Uppsetning** — stjórnaðu stillingum tækisins og rásum þráðlaust.

Á Android 12 og nýrri spyr Android einu sinni, um **Nearby devices**, og sú eina heimild nær bæði yfir leit og tengingu. Án hennar þarftu að nota USB eða TCP-tengingar í staðinn. Á vélbúnaði án Bluetooth LE sleppir uppsetningin þessum skjá.

### Staðsetningarheimild

> ℹ️ **Athugið:** Staðsetning er ekki nauðsynleg fyrir Bluetooth á Android 12 og nýrri. **Android 11 og eldri** sýna eitt staðsetningarskref, á Bluetooth-skjánum, í stað tveggja — þessar útgáfur líta á Bluetooth-leit sem staðsetningargetu, þannig að appið biður um Location í stað „Nearby devices“. Að spyrja tvisvar myndi ýta þér að því marki þar sem Android hættir alveg að bjóða valmyndina (önnur synjun á Android 11; gátreiturinn „Don't ask again“ á Android 10 og eldri). Á **Android 12 og nýrri** eru þessar tvær aðskildar: „Nearby devices“ er skilgreint sem `neverForLocation`, og ef þú hafnar Location kemur það ekki í veg fyrir að þú finnir eða tengist hnút.

MT_SW notar staðsetninguna þína einnig til að:
- Sýna staðsetningu þína á mesh-kortinu
- Reikna út vegalengdir að öðrum hnútum
- Deila GPS-hnitum þínum með öðrum meðlimum mesh-netsins (ef það er virkt)

Á Android 12 og nýrri skaltu velja **Precise** til að deila staðsetningu þinni á mesh-netinu: áætluð heimild sýnir þig enn á kortinu, en deiling staðsetningar krefst nákvæmrar staðsetningar.

Veittu **"While using the app"**. Appið biður ekki um staðsetningu í bakgrunni — `ACCESS_BACKGROUND_LOCATION` er ekki í manifest-skrá þess — þannig að Android býður ekki valkostinn „Always“, og staðsetningaruppfærslur gerast meðan appið er í forgrunni eða keyrir forgrunnsþjónustu sína.

Ef þú hafnar heimildinni virkar restin af appinu áfram: á Android 12 og nýrri hefur það engin áhrif á Bluetooth og aðeins staðsetning á korti og deiling staðsetningar eru óvirk. Á Android 11 og eldri hættir Bluetooth-leit líka, því það er heimildin sem Android skilyrðir hana við — og kerfisstillingin **Location Services** verður einnig að vera kveikt svo leit skili einhverju.

### Tilkynningaheimild

Tilkynningar vara þig við:
- Innkomnum skilaboðum frá rásum og beinum skilaboðum
- Nýjum hnútum sem ganga í mesh-netið
- Lágri rafhlöðu á fjarhnút

Stillingar tilkynninga er hægt að fínstilla síðar í kerfisstillingum Android — appið býr til sérstaka tilkynningarás fyrir hvern flokk (auk nokkurra innri, eins og bakgrunnsþjónustunnar), þannig að þú getur kveikt á þeim eða þagað þær hverri fyrir sig.

### Heimild fyrir mikilvægum viðvörunum

Mikilvægar viðvaranir eru tilkynningar með háum forgangi sem komast í gegnum Do Not Disturb — fyrir neyðarviðvaranir mesh-nets og áríðandi skilaboð.

Þetta skref er ekki hefðbundin heimildarbeiðni við keyrslu. Það er enginn glugginn til að samþykkja eða hafna: hnappurinn opnar kerfisstillingasíðu Android fyrir rás appsins **Alert notifications**, þar sem þú kveikir sjálf(ur) á því að viðvaranir komist í gegn. Ýttu á **Configure Critical Alerts** til að opna þá síðu, eða **Skip** til að halda áfram — þú getur náð í sömu síðu síðar úr tilkynningastillingum Android fyrir MT_SW. Þetta skref birtist aðeins ef þú veittir tilkynningar á fyrri skjánum — slepptu þeim eða hafnaðu og uppsetningunni lýkur þar.

### Að skoða heimildir síðar

Kaflinn **Permissions** á **Stillingar** tekur saman hvar hver keyrsluheimild stendur. Á Android 12 og nýrri eru fimm línur: **Nearby devices permission** (Bluetooth), **Location permission**, **App Notifications**, **Camera permission** (skönnun QR-kóða rása, tengiliða og tengikóða) og **Local network permission** (að finna og ná í hnúta á Wi-Fi-netinu þínu). Á vélbúnaði án Bluetooth LE er línan **Nearby devices permission** sleppt. Á Android 11 og eldri nær ein röð **Location permission** yfir bæði Bluetooth og staðsetningu, þannig að þær eru fjórar. Síðustu tvær er aldrei spurt um við uppsetningu, aðeins þegar eiginleiki þarf þær í fyrsta sinn.

Kaflinn sýnir *All allowed* þegar allar heimildir hafa verið veittar, *Nothing needs your attention* þegar sumar hefur aldrei verið spurt um, og nefnir fjölda þegar einni hefur verið hafnað — en þá opnast hann sjálfkrafa. Ýttu á línuna til að opna eða loka henni hvenær sem er:

| Staða | Það sem gerist þegar þú ýtir á línuna |
|---|---|
| **Allowed** | Opnar kerfissíðuna, svo þú getir skoðað eða afturkallað heimildina |
| **Not asked yet** | Biður um hana |
| **Denied — select to allow** | Útskýrir til hvers heimildin er, og spyr aftur ef þú samþykkir |
| **Blocked — select to open system settings** | Android sýnir ekki gluggann lengur, svo þetta opnar síðuna þar sem þú getur kveikt á henni aftur |
| **Not required on this version of Android** | Ekkert — heimildin er ekki til á tækinu þínu |
| **Approximate only** | Birtist á staðsetningarlínunni meðan deiling staðsetningar er kveikt og Android veitir aðeins áætlaða staðsetningu. Deiling krefst nákvæmrar staðsetningar |

Þetta skiptir mestu máli fyrir tilkynningar. Ef þú hafnar þeim við uppsetningu er þessi lína leiðin til baka: Android hættir að sýna gluggann þegar þú hefur hafnað þeim ákveðið (önnur synjun), og þá breytist þessi lína í **Blocked** og sendir þig á kerfisstillingasíðuna í staðinn. Tilkynningabeiðnin er aðeins til á Android 13 og nýrri — á eldri útgáfum eru tilkynningar sjálfgefið kveiktar og stýrðar úr stillingum Android sjálfs.

## Eftir uppsetningu

Eftir að þú veitir heimildir opnar appið aðalviðmótið. Fyrsta aðgerðin ætti að vera að tengjast mesh-hnúti — sjá [Tengingar](connections) til að fá nákvæmar leiðbeiningar. Hnútur sem hefur ekkert LoRa-svæði enn opnar leiðsagða uppsetningu í fyrsta skipti sem þú tengir hann — sjá [Eftir fyrstu tengingu](connections#eftir-fyrstu-tengingu).

> 💡 **Ábending:** Ef þú slepptir einhverjum heimildum við uppsetningu skaltu opna kaflann **Permissions** á **Stillingar** í appinu. Sérhver keyrsluheimild er skráð þar með núverandi stöðu og leið til baka — þar með talin tilkynningar, sem kerfið biður ekki aftur um af sjálfu sér.

Eiginleikar biðja einnig um heimildir í samhengi. Á flipanum **Connect** útskýrir kort fyrir ofan tækjalistann til hvers Bluetooth-heimildin er og býður upp á **Grant permission**; þegar Android hættir að spyrja verður þessi hnappur **Open settings**.

## Á Google TV

> Sjónvarpsútgáfan verður ekki gefin út að sinni.

Appið setur sig upp á Google TV og virkar með aðeins fjarstýringunni. Uppsetningin endar eftir Bluetooth-skrefið. Fókus sýnist sem hringur, og lista yfir hnúta og tengiliði opnast á fyrstu línu þeirra; **Back** úr efni skjás færir þig á virka flipann, og annað **Back** fer heim. Á kortinu byrjar **Select** að færa kortið með stýrikrossinum, **Select** aftur zoomar inn, að halda því inni zoomar út, og **Back** fer út. Í **Channels** er hjá hverri rás hnapparnir **Move up**, **Move down** og **Delete**.

Ný(ur) í mesh-netum? [Leiðbeiningarnar um byrjun](https://meshtastic.org/docs/getting-started) á meshtastic.org fjalla um val á vélbúnaði, upphafsstillingu hnúta og fyrstu mesh-uppsetninguna þína.

## Tengd efni

- [Tengingar](connections) — paraðu fyrsta hnútinn þinn
- [Skilaboð og rásir](messages-and-channels) — sendu fyrstu skilaboðin þín
- [Hnútar](nodes) — sjáðu hverjir aðrir eru á mesh-netinu þínu
- [Kort og vegpunktar](map-and-waypoints) — skoðaðu staðsetningar hnúta
- [Stillingar — Tæki og notandi](settings-radio-user) — stilltu hnútinn þinn og notandasniðið
