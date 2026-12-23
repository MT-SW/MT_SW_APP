---
title: Telemetry og skynjarar
parent: Notendahandbók
nav_order: 9
last_updated: 2026-11-15
description: Sensor data on the mesh — supported environment, air quality, and power sensors, plus configuration and viewing guides.
aliases:
  - sensors
  - environment
  - weather
  - power-metrics
---

# Telemetry og skynjarar

Hnútar á mesh-netinu geta safnað og deilt gögnum frá skynjurum um allt netið. Telemetry gerir hnútum með skynjara kleift að senda út umhverfis-, afl- og heilsuupplýsingar um tækið, sem sjást á upplýsingaskjá hnútsins og eru skráðar yfir tíma.

## Telemetry tækis

Allir mesh-hnútar skila grunn-telemetry tækis:

| Mælikvarði | Lýsing | Dæmigert svið |
|--------|-------------|---------------|
| Battery Level | Hleðsluprósenta | 0–100% |
| Voltage | Spenna rafhlöðu | 3.0–4.2V (LiPo) |
| ChUtil | % af staðbundnum loftíma í notkun | 0–100% |
| AirUtil | % af síðustu klukkustund sem hnúturinn sendi | 0–100% |
| Uptime | Sekúndur frá síðustu ræsingu | Breytilegt |

## Umhverfisskynjarar

Studdir umhverfisskynjarar:

### Hitastig og raki

| Skynjari | Hitastig | Raki | Þrýstingur | Athugasemdir |
|--------|-------------|----------|----------|-------|
| BME280 | ✓ | ✓ | ✓ | Mælt með sem allt-í-einu |
| BME680 | ✓ | ✓ | ✓ | Bætir við gasviðnámi/IAQ |
| SHT31 | ✓ | ✓ | — | Mikil nákvæmni |
| MCP9808 | ✓ | — | — | Nákvæmt hitastig |
| LPS22 | — | — | ✓ | Aðeins þrýstingur |

### Loftgæði

| Skynjari | Mælikvarði | Athugasemdir |
|--------|--------|-------|
| BME680 | Gasviðnám / IAQ | Rokgjörn lífræn efni |
| PMSA003I | PM1.0, PM2.5, PM10 | Sjá [Air Quality Metrics](#air-quality-metrics) |
| SEN55 | PM, VOC, NOx, hitastig, raki | Fjölskynjari. VOC- og NOx-vísitölur hans birtast sem kort og línuritsraðir |
| SEN6x | PM, CO₂, hitastig, raki | Stöðuskrá hans er alltaf flutt út; þegar hann skilar bilun (vifta, RH&T, gas, CO₂, HCHO eða PM) birtast heiti bilananna sem Sensor Status-kort og á hverri færslu Air Quality-skrár |

### Jarðvegur

| Mælikvarði | Eining | Athugasemdir |
|--------|------|-------|
| Soil Temp | °C / °F | Skilað ásamt jarðvegsraka af jarðvegsnemum |
| Soil Moist | % | Rúmmálsvatnsinnihald |

Báðir birtast sem upplýsingakort á upplýsingaskjá hnútsins, við hliðina á hinum umhverfismælingunum.

Efnamælingar jarðvegsnema og vatnsgæðasonda (pH, leiðni, seltu, NPK, uppleyst súrefni, ORP, grugg, nítrat, ammóníum, súrefnisþörf, sólargeislun) birtast sem röð upplýsingakorta undir **Soil & Water** á upplýsingaskjá hnútsins um leið og hnútur skilar einhverju af þeim, og eru innifaldar í útflutningi gagnagrunns hnútanna. Þau hafa engan línurits- eða skráarskjá og röðin hefur enga beiðnihnapp.

### Ljós og UV

| Skynjari | Mælikvarði |
|--------|--------|
| OPT3001 | Umhverfisbirta (lux) |
| VEML7700 | Umhverfisbirta (lux) |
| LTR390 | UV-vísitala |

### Veður og aðrar mælingar

| Mælikvarði | Eining | Hvar hann birtist |
|--------|------|------------------|
| Vindhraði | km/h eða mph | Kort og línurit. Skynjarar skila metrum á sekúndu; appið breytir því þannig að það passi við einingastillinguna þína, og línuritið notar sömu einingu og kortið |
| Vindátt, vindhviða og logn | gráður, km/h eða mph | Skráð með hverri mælingu á skjá Environment Metrics; ekki á línuriti |
| Úrkoma, síðasta klukkustund og síðasta 24 klukkustundir | mm eða in | Skráð með hverri mælingu á skjá Environment Metrics; ekki á línuriti |
| Eldingar, skot á síðustu klukkustund og fjarlægð storms | fjöldi, km eða mi | Kort og skráð með hverri mælingu á skjá Environment Metrics; ekki á línuriti. Frá AS3935-skynjara. Fjarlægð storms er alltaf í km eða mi, því skynjarinn greinir heila kílómetra |
| Geislun | µR/h | Kort og línurit |
| Þyngd | kg eða lb | Aðeins kort — álskynjarar, svo sem býflugnavog |
| Fjarlægð | mm eða in | Aðeins kort — vatnsstaða, frá fjarlægðarskynjara |
| Daggarmark | °C eða °F | Aðeins kort — reiknað út frá hitastigi og raka |
| 1-Wire hitastig | °C eða °F | Kort og línurit, allt að átta DS18B20-líkir nemar |
| ADC-spenna | V | Kort og línurit, allt að átta hráar analog-rásir |

## Aflmælingar

Hnútar með INA-skynjara fyrir afl geta skilað:

| Mælikvarði | Lýsing |
|--------|-------------|
| Voltage | Spennumæling fyrir hverja rás |
| Current | Straumnotkun fyrir hverja rás, í mA |

Upplýsingaskjár hnútsins sýnir kort sem aðeins er hægt að lesa fyrir hverja rás sem skilaði gögnum, allt að átta. Notaðu línuritshnappinn á línunni **Power Metrics** til að opna línuritsskjáinn, sem listar flögu fyrir hverja rás sem skilaði gögnum — allt að átta — og teiknar þá sem þú velur. Endurnefndu rás þar, í reitnum fyrir merkimiða undir flísunum, í eitthvað eins og Solar eða Battery. Það er engin sérstök vattamæling; appið teiknar spennu og straum, og reiknar ekki afl út frá þeim.

Gagnlegt til að fylgjast með sólarhleðslu eða heilsu rafhlöðu á fjarhnútum.

## Uppsetning telemetry

1. Farðu í **Stillingar → Uppsetning einingar → Telemetry**.
2. Hver mælingahópur hefur sinn eigin kveikirofa og sitt eigið bil:
   - **Device Metrics** — rafhlaða, spenna, keyrslutími, ChUtil og AirUtil. Rofinn þess, **Broadcast Device Metrics**, birtist aðeins á fastbúnaði 2.7.13 og nýrri. Þegar hann er slökktur hættir hnúturinn að senda þessar mælingar út á mesh-netið en sendir þær enn til tengda appsins; á eldri fastbúnaði er hægt að breyta bilinu en ekki stöðva útsendinguna
   - **Environment Metrics** — hitastig, raki, þrýstingur og aðrar mælingar skynjara
   - **Air Quality Metrics** — svifryks- og CO₂-mælingar
   - **Power Metrics** — spennu- og straummælingar fyrir hverja rás

   Environment hefur aukarofann **Show on device screen** til að sýna mælingar sínar á eigin skjá hnútsins, og **Display Fahrenheit** til að sýna hitastig þar í Fahrenheit. Power hefur **Power Screen** í sama tilgangi.

### Að velja bil

Þetta eru viðmiðunargildi, ekki fastar áætlanir. Á þéttu mesh-neti dregur fastbúnaðurinn sjálfkrafa úr tíðninni og velur lengri bil út frá fjölda hnúta á netinu, þannig að þú þarft ekki að stilla þau sjálf(ur) eftir stærð netsins. Lengdu þau aðeins viljandi til að spara rafhlöðu.


## Air Quality Metrics

Hnútar með svifryks- eða CO₂-skynjara skila loftgæðagögnum:

| Mælikvarði | Eining | Lýsing |
|--------|------|-------------|
| PM1.0 | µg/m³ | Mjög fínt svifryk |
| PM2.5 | µg/m³ | Fínt svifryk |
| PM10 | µg/m³ | Gróft svifryk |
| VOC Index | 1–500 | Rokgjörn lífræn efni, frá Sensirion SGP40, SGP41 eða SEN5x |
| NOx Index | 1–500 | Köfnunarefnisoxíð, frá Sensirion SGP41 eða SEN5x |
| CO₂ | ppm | Styrkur koltvísýrings |

CO₂-skynjarar eins og SCD4x skila einnig eigin hitastigi og raka, sem birtast ásamt mælingunum hér að ofan. Út frá PM2.5-sögu reiknar appið einnig gildi **EPA NowCast AQI**.

CO₂-mælingin er litmerkt eftir alvarleika (Good → Stuffy → Poor → Unsafe → Evacuate). Sjá [Mælikvarðar hnúta — Air Quality](node-metrics#air-quality-metrics) fyrir nákvæm ppm-bil, liti og AQI-upplýsingar.

Hægt er að skoða loftgæðagögn sem upplýsingakort á upplýsingaskjá hnútsins, setja þau á línurit yfir tíma og flytja þau út sem CSV.

## Að skoða telemetry

1. Farðu í **Hnútar** og veldu hnút.
2. Hlutinn **Telemetry** sýnir línu fyrir hverja tegund mælinga — Device, Environment, Air Quality, Power, Host, PAX og hinar — hvort sem þessi hnútur hefur skilað þeim eða ekki. Lína fyllist af mælingum og fær línuritshnapp þegar hnúturinn hefur sent þá tegund telemetry. Tóm lína þýðir að ekkert hefur borist, ekki að skynjarinn vanti. **Soil & Water** er undantekningin: línan þess birtist aðeins eftir að hnúturinn skilar jarðvegs- eða vatnsmælingum.
3. Notaðu línuritshnappinn á línu til að opna sögu þess mælikvarða, þar sem þú getur valið tímabil. Skjáir Device, Environment, Air Quality, Power, Signal Quality og Position flytja einnig út mælingar sínar sem CSV.

![Upplýsingaskjár hnúts með valmynd aðgerða fyrir telemetry-línurit opna](../../assets/screenshots/node-metrics_telemetric_actions.png)

## Úrræðaleit

- **Sjást engin umhverfisgögn?** Fjarhnúturinn þarf líkamlegan skynjara tengdan (t.d. BME280 á I2C). Telemetry tækis (rafhlaða, keyrslutími) er alltaf aðgengileg, en umhverfismælingar krefjast vélbúnaðar.
- **Gömul gildi?** Athugaðu skilabilið — mjög löng bil (7200s+) þýða að gögn uppfærast sjaldan. Staðfestu líka að fjarhnúturinn sé enn á netinu.
- **Árekstur skynjara á I2C-rútunni?** Sumir skynjarar deila I2C-vistföngum. Ef þú ert með marga skynjara á sömu rútu skaltu athuga hvort vistföng rekist á í raðkembiúttaki hnútsins.

## Tengd efni

- [Mælikvarðar hnúta](node-metrics) — skoða telemetry-gögn á upplýsingaskjá hnútsins
- [Stillingar — Einingar og stjórnun](settings-module-admin) — uppsetning telemetry-einingar
- [Mælieiningar og staðstilling](units-and-locale) — einingar fyrir birtingu hitastigs og þrýstings
