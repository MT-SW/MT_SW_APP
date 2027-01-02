---
title: Aip Deisce
parent: Treoir Úsáideora
nav_order: 14
last_updated: 2026-12-27
description: Install and use the MT_SW Desktop app on Linux, macOS, and Windows — connections, feature parity, and keyboard shortcuts.
aliases:
  - desktop
  - linux
  - macos
  - windows
  - jvm
---

# Aip Deisce

Clúdaíonn an leathanach seo suiteáil aip deisce MT_SW, nód a nascadh, agus conas a dhifríonn sí ó Android. Roinneann an aip deisce a bunchód le Android tríd Kotlin Multiplatform, mar sin oibríonn an chuid is mó gnéithe mar an gcéanna ar Linux, macOS agus Windows.

## Suiteáil

### Linux

- Íoslódáil an pacáiste `.deb`, `.rpm` nó `.AppImage` ón [leathanach scaoileadh](https://github.com/meshtastic/Meshtastic-Android/releases). Tagann gach ceann i dtógáil x86_64 agus arm64 (aarch64).
- Molann an `.deb` an pacáiste `fonts-noto-color-emoji`. Tarraingítear emoji ó chlónna an chórais, mar sin ar dheasc íosta gan clónna emoji datha, mar Raspberry Pi OS, suiteáil é nó taispeánfar emoji mar bhosca. Molann sé `libnotify4` freisin, a theastaíonn ó fhógraí deisce. Níl na moltaí sin ag an `.rpm` ná ag an `.AppImage`.
- Nó suiteáil ó Flathub: `flatpak install flathub org.meshtastic.MeshtasticDesktop`
- Nó tóg ón mbunchód le `./kotlin run -m desktopApp`

### macOS

- Íoslódáil an pacáiste `.dmg` ón [leathanach scaoileadh](https://github.com/meshtastic/Meshtastic-Android/releases). Tógtar é do silicon Apple amháin.
- Nó tóg ón mbunchód

### Windows

- Íoslódáil an suiteálaí `.msi` nó `.exe` ón [leathanach scaoileadh](https://github.com/meshtastic/Meshtastic-Android/releases). Is tógálacha x64 iad araon.
- Nó tóg ón mbunchód

## Do nód a nascadh

Tá an trí iompar ar an dtab **Ceangail**, mar a bhíonn ar Android. Roghnaigh ceann ag an roghnóir iompair. Féach [Nascanna](connections) don treoir iomlán.

### USB sraitheach (príomhúil)

An modh nasctha is iontaofa ar dheasc:

Ceangail do nód trí USB, roghnaigh **USB** sa roghnóir iompair, agus cliceáil calafort sraitheach an nóid sa liosta. Nuashonraítear an liosta go huathoibríoch de réir mar a thagann calafoirt chun cinn agus mar a imíonn siad.

### TCP/IP

Le haghaidh nód atá nasctha leis an líonra, roghnaigh **Líonra** sa roghnóir iompair, agus ansin:

1. Cas ar **Scan le haghaidh gléasanna líonra** agus cliceáil nód a aimsíonn an scanadh, nó
2. Cliceáil **Cuir gléas leis de láimh…** agus iontráil seoladh IP nó óstainm an nóid agus an calafort (réamhshocrú: `4403`).

### Bluetooth (BLE)

Tacaítear le Bluetooth Low Energy ar dheasc tríd an leabharlann [Kable](https://github.com/JuulLabs/kable):

1. Cinntigh go bhfuil adapter Bluetooth ag do chóras, agus roghnaigh **Bluetooth** sa roghnóir iompair.
2. Cliceáil **Scan le haghaidh gléasanna Bluetooth**, agus roghnaigh do nód ón liosta.

## Comhionannas Gnéithe

| Gné | Android | Deisc | Nótaí |
|---------|---------|---------|-------|
| Teachtaireacht | ✓ | ✓ | Comhionannas iomlán |
| Liosta nód | ✓ | ✓ | Comhionannas iomlán |
| Léarscáil | ✓ | ✓ | Léarscáil MapLibre idirghníomhach, le roghnóirí bunléarscáile agus forléiritheach agus foinsí tíleanna saincheaptha. Is féidir fearann as líne (hillshade agus contúir) a íoslódáil; ní féidir pacáistí bunléarscáile as líne agus cartlanna `.mbtiles` áitiúla |
| Sraitheanna léarscáile (`.kml`/`.kmz`/GeoJSON) | ✓ | ✓ | An stór sraitheanna céanna agus an scáileog céanna le Android; taispeántar comhaid allmhairithe ar léarscáil an deisce |
| Pleanálaí Láithreach | ✓ | ✓ | Ríomhann sé an meastachán clúdaigh san aip agus cuireann sé ar an léarscáil mar shraith é, mar a dhéantar ar Android |
| Socruithe | ✓ | ✓ | Comhionannas iomlán |
| Bluetooth (BLE) | ✓ | ✓ | Trí Kable ar dheasc |
| Nuashonrú Firmware | ✓ | ✓ | Oibríonn nuashonrú USB, BLE agus Wi-Fi (ESP32) san aip mar a oibríonn Android. Is é an sreafa cothabhála USB — athshocrú monarchana nRF52/RP2040 agus uasghrádú bootloader — ar Android amháin |
| Fógraí | ✓ | ✓ | Fógraí dúchasacha an OS |
| Giuirléidí | ✓ | ✗ | Android amháin |
| Cúntóir AI (Chirpy) | ✓* | ✗ | Android Google amháin |
| Feidhmeanna na Aipe (AI córais) | ✓† | ✗ | Android Google amháin |

*Teastaíonn Android 14+ ar Chirpy AI ar thógálacha Android Google le crua-earraí tacaithe.

†Nochtann Feidhmeanna na Aipe gníomhartha aipe do AI córais Android ar thógálacha Android Google. Féach [Feidhmeanna na Aipe](app-functions).

## Difríochtaí Comhéadain

Úsáideann an aip deisce an comhéadan Compose Multiplatform céanna le hoiriúnuithe do scáileáin níos mó agus do idirghníomhú deisce.

### Gearrbhealaí méarchláir

Úsáideann gearrbhealaí **⌘** (Command) ar macOS agus **Ctrl** ar Windows agus Linux. (Níl an eochair Super / Windows nasctha.)

| Gearrbhealach | Gníomh |
|----------|--------|
| **⌘/Ctrl+Q** | Scoir den aip |
| **⌘/Ctrl+,** | Oscail Socruithe |
| **⌘/Ctrl+1** | Athraigh go dtab Teachtaireachtaí |
| **⌘/Ctrl+2** | Athraigh go dtab Nóid |
| **⌘/Ctrl+3** | Athraigh go dtab Léarscáil |
| **⌘/Ctrl+4** | Athraigh go dtab Ceangail |
| **⌘/Ctrl+/** | Oscail Maidir le |

### Fuinneog & Tráidire Córais

- **Athrú méide fuinneoige** — oiriúnaíonn an leagan freagrach do mhéideanna na fuinneoige
- **Tráidire córais** — dúnadh na fuinneoige íoslaghdaíonn sí go dtráidire an chórais chun oibríochtaí mesh sa chúlra, ar choinníoll gur féidir cliceáil ar dheilbhín an tráidire chun an fhuinneog a thabhairt ar ais. Ar Linux teastaíonn deasc a bhfuil tráidire StatusNotifierItem aige sin. Nuair nach bhfuil a leithéid de thráidire ann, scoireann an aip dúnadh na fuinneoige ina ionad
- **Roghchlár an tráidire** — cliceáil go deas ar dheilbhín an tráidire le haghaidh **Taispeáin MT_SW** nó **Scoir**. Agus nód nasctha, taispeánann an roghchlár a ainm, teachtaireachtaí neamhléite agus leibhéal ceallraí freisin
- **Líon neamhléite** — ar macOS taispeánann deilbhín an Dock cé mhéad teachtaireacht nach léadh
- **Tuilleadh fuinneog** — osclaíonn **Fuinneog → Oscail Léarscáil i bhFuinneog Nua** an léarscáil i bhfuinneog ina haonar, agus déanann **Oscail sa phainéal** ag barr comhrá nó mionsonraí nóid an rud céanna don scáileán sin
- **Painéil phionnáilte** — pionnálann **Fuinneog → Pionnáil painéal** **Telemetry**, **Node Tracker** nó **Trace Route** mar fhuinneog bheag a fhanann os cionn aipeanna eile. Cuireann cnaipí ar a barr **Bí ar barr i gcónaí** as, laghdaíonn siad an trédhearcacht go 40%, agus dúnann siad é
- **Leagan cuimhnithe** — tagann fuinneoga agus painéil a bhí oscailte nuair a scoir tú ar ais san áit a raibh siad ag an gcéad tosú eile
- **Codladh** — fanann an ríomhaire ar dhúiseacht le linn nuashonraithe firmware, agus le linn scanadh fionnachtana mesh atá socraithe chun an gléas a choinneáil ar dhúiseacht, chomh fada agus a fhanann scáileán an scanadh oscailte
- **Idirghníomhú luiche** — stáit hover agus nascleanúint chaighdeánach deisce

### Sainroghanna Fógraí

Soláthraíonn an aip deisce lasca sa aip chun a rialú cé na fógraí a thaispeántar. Faigh iad sa chuid **Fógraí aipe** de scáileán na Socruithe: **Fógraí teachtaireachta dírí**, **Fógraí nód nua**, **Fógraí ceallraí íseal**, **Fógraí imoibrithe**, **Fógraí pointí bealaigh**, **Faire nóid (tá nód ciúin)**, **Fógraí foláirimh** (teachtaireachtaí leis an gclog), **Fógraí ón ngléas** agus **Fógraí nuashonraithe**.

Ar Windows agus macOS déantar fógraí teachtaireachtaí a ghrúpáil, grúpa amháin do gach comhrá.

## Taifeadán Doiciméadaithe Ionsuite

Tá taifeadán doiciméadaithe ionsuite ag an aip deisce chun cabhair a fháil go tapa gan an aip a fhágáil.

![Brabhsálaí doiciméad le clár ábhar](../../assets/screenshots/docs-browser_toc.png)

Cuardaíonn an brabhsálaí teidil leathanaigh agus eochairfhocail ar fud an doiciméadaithe go léir:

![Cuardach sa bhrabhsálaí doiciméad](../../assets/screenshots/docs-browser_search.png)

Taispeántar leathanaigh doiciméid aonair le formáidiú iomlán:

![Leathanach doiciméid](../../assets/screenshots/docs-browser_page.png)

## Tógáil ón Mbunchód

```shell
git clone https://github.com/meshtastic/Meshtastic-Android.git
cd Meshtastic-Android
./kotlin run -m desktopApp
```

Riachtanais:
- Níl aon rud le suiteáil don JDK: íoslódálann an paicéad `./kotlin` an Kotlin Toolchain agus soláthraíonn sé a JDK féin
- Níl gá le SDK Android do thógálacha deisce amháin

## Teorainneacha Eolais

- Níl íoslódálacha bunléarscáile as líne agus cartlanna `.mbtiles` áitiúla ar fáil ar dheasc. Tá fearann as líne ar fáil — féach [Léarscáil & Pointí Bealaigh](map-and-waypoints).
- Oibríonn allmhairiú sraitheanna `.kml`/`.kmz`/GeoJSON — féach
  [Léarscáil & Pointí Bealaigh](map-and-waypoints#sraitheanna-léarscáile). Oibríonn foinsí tíleanna líonra saincheaptha
  freisin — féach [Léarscáil & Pointí Bealaigh](map-and-waypoints#foinse-tíle-saincheaptha-a-chur-leat)
- Is é an sreafa cothabhála USB — athshocrú monarchana nRF52/RP2040 agus uasghrádú bootloader — ar Android amháin, agus
  ní thairgeann an aip deisce é. Úsáid an [Web Flasher](https://flasher.meshtastic.org) ina ionad
- Níl roinnt gnéithe ar leith d'Android ar fáil (giuirléidí, cainéil fógraí áirithe)
- Féadfaidh feidhmíocht athrú ar chrua-earraí ar ghearrshonraí a ritheann Compose Desktop. Féadfaidh an aip suas le 90% de RAM an ríomhaire a úsáid mar a heap (teastaíonn spás ó mhodheil an chúntóra agus ó na léarscáileanna); ní thógann an JVM ach an méid a úsáideann sé i ndáiríre
- Ní thacaítear le ceangal BLE ar dheasc (oibríonn péireáil gan ceangal)

## Mura dtosaíonn an aip

Scríobhtar `startup.log` nua i bhfolder sonraí MT_SW (an ceann a choinníonn an aip a cuid sonraí ann) ag gach tosú. Liostaítear leagan na haipe, an córas oibriúcháin, agus na céimeanna tosaithe a bhain an aip amach. Má stopann earráid an aip, ainmníonn teachtaireacht an chúis agus an comhad.

Ceangail `startup.log` le do thuairisc ar an [rianaire saincheisteanna](https://github.com/MT-SW/MT_SW_APP/issues). Cóipeáil é sula dtosaíonn tú an aip arís, mar cuireann an chéad tosú eile ina áit é.

## Ábhair Ghaolmhara

- [Nascanna](connections) — forbhreathnú ar mhodhanna nasctha
- [Nuashonruithe Firmware](firmware) — nuashonrú USB, BLE agus Wi-Fi san aip, mar a oibríonn siad go léir ar Android
- [Léarscáil & Pointí Bealaigh](map-and-waypoints) — bunléarscáileanna, sraitheanna, foinsí tíleanna saincheaptha, agus cad nach ndéanann léarscáil an deisce
