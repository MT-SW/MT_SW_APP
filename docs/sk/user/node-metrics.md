---
title: Metriky uzla
parent: Používateľská príručka
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metriky uzla

Obrazovka podrobností uzla poskytuje komplexnú telemetriu a metriky pre každý uzol vo vašej mesh sieti.

## Zobrazenie metrík

1. Prejdite na **Uzly**.
2. Klepnite na uzol, ktorý chcete skontrolovať.
3. Posuňte sa do sekcie **Telemetria** a nájdite kategóriu, ktorú chcete — **Kvalita signálu**, **Metriky zariadenia**, **Metriky prostredia**, **Metriky kvality vzduchu**, **Metriky napájania**, **Poloha** a ďalšie.
4. Klepnutím na tlačidlo obnovenia na riadku si vyžiadate od uzla nové meranie. Vedľajšie tlačidlo grafu otvorí históriu danej kategórie a zobrazí sa, keď uzol odošle tento typ telemetrie.

![Podrobnosti uzla — lokálne zariadenie](../../assets/screenshots/nodes_detail_local.png)

Riadok **Poloha** sa rozbalí a zobrazí údaje o polohe pre uzly, ktoré zdieľajú GPS:

![Obsah polohy priamo v riadku](../../assets/screenshots/nodes_position.png)

> ℹ️ **Poznámka:** Metriky sú dostupné iba vtedy, keď ich odošle vzdialený uzol. Metriky sa aktualizujú v intervaloch nastavených v telemetrii každého uzla.

## Metriky zariadenia

Základné prevádzkové informácie, ktoré posiela každý uzol:

| Metrika | Popis |
|--------|-------------|
| Úroveň batérie | Aktuálne percento batérie |
| Napätie | Hodnota napätia batérie |
| ChUtil | Percento lokálneho času vysielania, ktorý je využitý |
| AirUtil | Percento poslednej hodiny, počas ktorej uzol vysielal |
| Doba behu | Čas od posledného reštartu |

Metriky zariadenia nemajú karty na obrazovke podrobností uzla. Na otvorenie obrazovky Metriky zariadenia použite tlačidlo grafu na jeho riadku. Tam sa úroveň batérie, napätie, ChUtil a AirUtil vykresľujú v čase a pod nimi je s časovou značkou uvedené každé meranie — vrátane doby behu. Hore na obrazovke vyberte časový rozsah a ikonou uloženia na lište aplikácie exportujte zobrazenú históriu ako CSV.

Grafy, zoznamy a exporty telemetrie pokrývajú najnovších 10 000 meraní, ktoré záznam paketov drží pre uzol. Nad tento počet **All** (Všetko) to uvedie pod časovými obdobiami.

> 💡 **Tip:** Tam, kde kategória zobrazuje karty — Environment, Air Quality a Power — podržte kartu, aby sa jej hodnota skopírovala do schránky. Na obrazovke grafu priblížte štipnutím časovú os. Prerušenie čiary znamená, že uzol bol ticho dlhšie než obvykle, a bodka je meranie s prerušením z oboch strán.

## Metriky prostredia

Údaje z environmentálnych senzorov (vyžaduje kompatibilný hardvér):

| Metrika | Príklady senzorov |
|--------|-----------------|
| Teplota | BME280, BME680, SHT31 |
| Vlhkosť | BME280, BME680, SHT31 |
| Barometrický tlak | BME280, BMP280 |
| Odpor plynu | BME680 |
| IAQ (kvalita vzduchu) | BME680 |

Environmentálne merania sa zobrazujú v čase, jeden graf na jednotku, pod sebou: teplota, vlhkosť, tlak a každý ďalší údaj, ktorý uzol hlási, má vlastný graf s jednotkou na osi Y. Vlhkosť a vlhkosť pôdy idú od 0 do 100 %. Jednotka bez údajov graf nemá. Odpor plynu je v kΩ a je vypnutý, kým uzol hlási IAQ, ktorý sa z neho počíta. Klepnutím na jeho čip ho zobrazíte.

Index **IAQ (kvalita vzduchu v interiéri)** senzora BME680 je jediná hodnota 0–500+ odvodená z odporu plynu, zobrazená na sedemstupňovej stupnici. Každý stupeň má farbu a popis:

| IAQ | Popis |
|-----|-------|
| 0–50 | Výborná |
| 51–100 | Dobrá |
| 101–150 | Mierne znečistená |
| 151–200 | Stredne znečistená |
| 201–250 | Silno znečistená |
| 251–350 | Veľmi silno znečistená |
| 351 a viac | Extrémne znečistená |

Graf IAQ tieni tieto pásma za čiarou.

Na obrazovke podrobností uzla dlaždica **IAQ** vedie medzi údajmi prostredia. Zobrazuje hodnotu s popisom stupňa, napríklad **120 (Mierne znečistená)**, vo farbe stupňa, s farebným pruhom, ktorý ukazuje, kde hodnota leží na stupnici. Klepnutím na ňu otvoríte legendu.

![Legenda IAQ so siedmimi stupňami a ich farbami](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tip:** Metriky prostredia vyžadujú senzor pripojený k vzdialenému uzlu. Nie všetky uzly odosielajú environmentálne údaje. Úplný zoznam podporovaných senzorov nájdete v časti [Telemetria a senzory](telemetry-and-sensors).

## Metriky kvality vzduchu

Kvalita vzduchu je samostatný prehľad metrík pre uzly vybavené senzorom prachových častíc, plynového indexu alebo CO₂. Je **oddelený od hodnoty IAQ senzora BME680**, uvedenej v časti Metriky prostredia — IAQ je jediný index odvodený z odporu plynu, zatiaľ čo prehľad kvality vzduchu zobrazuje v grafoch merania prachových častíc, VOC, NOx a CO₂.

Indexy sú na prvom mieste, potom CO₂ a na záver surové údaje o prachových časticiach: AQI, VOC Index, NOx Index, CO₂, PM2.5, PM1.0, PM10.

| Metrika | Jednotka | Popis |
|--------|------|-------------|
| AQI | index EPA | AQI EPA **NowCast** vypočítané z nedávnej histórie PM2.5 uzla, s popisom závažnosti podľa farby a farebným pruhom. Údaje sa priemerujú za každú hodinu, ako to robí EPA, a AQI sa zobrazuje, kým má údaj 2 z posledných 3 hodín. |
| VOC Index | 1–500 | Index VOC od Sensirion (SGP40, SGP41, SEN5x): **Normálny** do 100, **Stredný** do 250, **Vysoký** do 400, **Veľmi vysoký** nad tým, s farebným pruhom |
| NOx Index | 1–500 | Index NOx od Sensirion (SGP41, SEN5x): **Normálny** do 20, **Stredný** do 150, **Vysoký** do 300, **Veľmi vysoký** nad tým, s farebným pruhom |
| CO₂ | ppm | Koncentrácia oxidu uhličitého |
| PM2.5 | µg/m³ | Prachové častice do veľkosti 2,5 mikrometra |
| PM1.0 | µg/m³ | Prachové častice do veľkosti 1,0 mikrometra |
| PM10 | µg/m³ | Prachové častice do veľkosti 10 mikrometrov |
| Teplota CO₂ | °C / °F | Teplota, ktorú odosiela samotný senzor CO₂ (napr. SCD4x) |
| Vlhkosť CO₂ | % | Relatívna vlhkosť, ktorú odosiela senzor CO₂ |

Merania CO₂ sú farebne odlíšené podľa závažnosti, aby ste mohli kvalitu vzduchu čítať na prvý pohľad. Tmavý režim používa svetlejšie odtiene tých istých farieb:

| Stupeň | Rozsah CO₂ (ppm) | Farba |
|------|-----------------|-------|
| Dobrá | < 1000 | Zelená |
| Dusná | < 2000 | Jantárová |
| Zlá | < 5000 | Oranžová |
| Nebezpečná | < 30000 | Červená |
| Evakuovať | ≥ 30000 | Tmavočervená |

![Údaje o kvalite vzduchu s farebne označenou závažnosťou CO₂](../../assets/screenshots/node-metrics_air_quality.png)

Riadok **Metriky kvality vzduchu** je na obrazovke podrobností uzla vždy uvedený; jeho tlačidlo grafu sa zobrazí, keď uzol odošle telemetriu kvality vzduchu. V prehľade Kvalita vzduchu môžete:

- Vyberte **časový rozsah** pre grafy. Údaje o prachových časticiach zdieľajú jednu os upravenú tak, aby nulové hodnoty zostali viditeľné, a CO₂ má vlastnú os vpravo, aby ich nemohla zploštiť.
- Filtrujte pomocou **čipov metrík** — zobrazujú sa iba metriky, ktoré majú údaje. Kým má záznam AQI, graf začína indexmi a CO₂, a údaje o časticiach zostávajú mimo grafu a mimo záznamov, ktoré majú AQI. Keď je v grafe samotné AQI, VOC, NOx alebo CO₂, ich pásma závažnosti tieňujú pozadie. Čip, ktorý zapnete alebo vypnete, ostane taký aj pri ďalšom otvorení zobrazenia; čipy v legende grafu Environment fungujú rovnako.
- Klepnutím na dlaždicu **AQI**, **VOC Index** alebo **NOx Index** na obrazovke podrobností uzla otvoríte jej legendu.
- **Obnoviť / vyžiadať** najnovšiu telemetriu kvality vzduchu.
- **Export do CSV** na analýzu v tabuľkovom editore.

Podporovaný hardvér pre kvalitu vzduchu nájdete v časti [Telemetria a senzory](telemetry-and-sensors).

## Kvalita signálu

Informácie o kvalite rádiového signálu:

| Metrika | Popis |
|--------|-------------|
| SNR | Pomer signálu k šumu (vyššie je lepšie) |
| RSSI | Indikátor sily prijatého signálu (čím bližšie k 0, tým lepšie) |
| Hladina šumu | Lokálny rádiový šum na pozadí v dBm (čím zápornejšie, tým tichšie) |

### Referencia kvality signálu

Kvalita signálu sa hodnotí podľa **SNR vzhľadom na dolnú hranicu demodulácie aktívnej predvoľby LoRa modemu**, nie podľa pevných prahov — rovnaká hodnota SNR znamená na rôznych predvoľbách niečo iné (napríklad −16 dB je hodnotené ako Dobré pri Long Fast, ale ako Žiadne pri Short Fast). Ak sú k dispozícii RSSI aj údaj o hladine šumu, aplikácia hodnotí aj ich rozdiel voči limitu predvoľby a použije horšie hodnotenie. Inak je RSSI iba zobrazované. V tabuľke je *limit* SNR limit predvoľby.

| Kvalita | Kritérium |
|---------|---------|
| Dobrá | SNR nad limitom predvoľby |
| Priemerná | menej ako 5,5 dB pod limitom |
| Slabá | 5,5 dB až 7,5 dB pod limitom |
| Žiadna | viac ako 7,5 dB pod limitom |

Úplné vysvetlenie nájdete v časti [Merač signálu](signal-meter).

Lokálne štatistiky z pripojeného uzla sa zobrazia aj v Signal Quality, ak sú k dispozícii. Tieto záznamy zahŕňajú úroveň šumu, počítadlá prenosu, počítadlá relé, počet online uzlov a čas od spustenia. Graf úrovne šumu používa prerušovanú referenčnú čiaru pri −85 dBm, ktorá pomáha určiť zaťažené RF prostredie. Tam, kde sa kreslí SNR, označené čiary ukazujú, kde pre váš LoRa preset začínajú hodnotenia Good, Fair a Bad.

- **Vyžiadať** — požiadajte pripojený uzol o nový telemetrický záznam Lokálnych štatistík
- **Vymazať** — odstráni záznamy Lokálnych štatistík pre daný uzol
- **Uložiť** — exportuje zobrazenú históriu Lokálnych štatistík do CSV

## Metriky napájania

Telemetria správy napájania (vyžaduje senzor INA alebo kompatibilný hardvér):

| Metrika | Popis |
|--------|-------------|
| Napätie | Hodnota napätia pre každý kanál |
| Prúd | Odber pre každý kanál v miliampéroch |

Na obrazovke podrobností uzla sa zobrazí karta pre každý kanál, ktorý odoslal údaje, najviac osem, pod názvom, ktorý ste kanálu dali, alebo **Kanál** *N*. Kanál, ktorý odoslal iba napätie alebo iba prúd, zobrazuje iba tento údaj. Tlačidlo grafu na riadku **Metriky napájania** otvorí obrazovku grafu. Zobrazí štítok pre každý kanál, ktorý odoslal údaje, najviac osem, a graf vykreslí ten, ktorý vyberiete. Pomocou poľa s popisom pod štítkami dajte kanálu vlastný názov, napríklad Solár alebo Batéria. Aplikácia nepočíta výkon vo wattoch z napätia a prúdu.

## Traceroute

Traceroute zobrazuje cestu, ktorou správa prechádza sieťou mesh:

1. V sekcii **Telemetria** na obrazovke podrobností uzla klepnite na tlačidlo obnovenia na riadku **Traceroute**. Traceroute nemôžete spustiť pre svoj vlastný uzol. Aplikácia odošle najviac jeden traceroute každých 10 sekúnd, na ktorýkoľvek uzol, a **Sledovať trasu** v podržaní ponuke zoznamu uzlov zdieľa túto čakaciu dobu.
2. Aplikácia odošle žiadosť o traceroute cieľovému uzlu. Žiadosť má v histórii stav **Čaká sa na odpoveď**, kým sa neukončí.
3. Výsledky zobrazujú každý skok spolu s jeho SNR.

Kruh na tlačidle Traceroute ukazuje, koľko sekúnd zostáva do ďalšej povolenej žiadosti, a v zozname uzlov text **Sledovať trasu** počas tej istej čakacej doby zobrazuje **Sledovať trasu o** *N* **s**.

### Čítanie výsledkov traceroute

Traceroute je cesta tam a späť, preto každý uložený výsledok obsahuje počet skokov v každom smere, **Skoky tam** a **Skoky späť**, a čas **Cesta tam a späť** v sekundách. Výsledok označený **Priamo** dosiahol cieľ bez prostredníka. Klepnutím na výsledok si prečítate trasu smerom k cieľu a trasu späť k vám, spolu s SNR každého skoku. Tento pohľad ponúka **Zobraziť na mape**, ktorá vykreslí rovnakú cestu: trasa smerom k cieľu plnou čiarou a trasa späť k vám prerušovanou čiarou, ak uzly začiatku aj cieľa zdieľali polohu.

Prostredník, ktorý sa na trase nezaznamenal, sa zobrazí ako **Neznámy skok**, a prostredník, o ktorom váš uzol nemá záznam, sa zobrazí ako jeho ID uzla, napríklad `!a1b2c3d4`. Skok, ktorého uzol bol naposledy počutý cez MQTT, je označený `(MQTT)`.

História uchováva aj traceroute, ktoré táto aplikácia nevyžiadala:

- **Zistené** označuje odpoveď tohto uzla na žiadosť odoslanú inde, napríklad spustenú zo samotného uzla. Má počty skokov, ale nie čas cesty tam a späť, a jeho body v grafe sú duté krúžky.
- **Sledoval** *uzol* označuje traceroute, ktorý tento uzol spustil k vášmu. Zobrazuje prichádzajúcu trasu s SNR každého skoku, ale bez trasy späť, bez času cesty tam a späť a bez mapy, a v grafe sa nezobrazuje.

Výsledok označený **Bez odpovede** znamená, že cieľ neodpovedal do dvoch minút alebo mesh hlásil, že žiadosť sa nedala doručiť. Cieľ môže byť mimo dosahu, spať alebo nastavený tak, aby neodpovedal. Počkajte, kým uplynie 10-sekundová čakacia doba, a skúste znova; ak zlyháva aj potom, najprv odošlite priamu správu, aby ste potvrdili, že uzol je vôbec dostupný.

Výsledok označený **Obmedzené počtom žiadostí** znamená, že váš uzol žiadosť odmietol, pretože odosiela jeden traceroute každých 10 sekúnd. Počkajte na uplynutie čakacej doby a skúste znova.

## Záznam polohy

Tlačidlo grafu na riadku **Poloha** otvorí históriu polohy uzla: jeho trasu na mape a zoznam každej správy o polohe so zemepisnou šírkou, dĺžkou, počtom viditeľných satelitov, nadmorskou výškou, rýchlosťou, smerom a časovou značkou. Na lište aplikácie môžete:

- **Export GPX** — uloží trasu ako súbor GPX. Správy bez GPS signálu sa vynechajú.
- Uložiť zoznam ako CSV.
- **Vymazať** zaznamenanú trasu po potvrdení. Túto akciu nie je možné vrátiť späť.
- Požiadať vzdialený uzol o novú polohu.

## Informácie o susedoch

Ukazuje, ktoré uzly môže daný uzol priamo počuť, čo pomáha pochopiť topológiu mesh siete. Riadok **Informácie o susedoch** sa zobrazí vtedy, keď zoznam susedov daného uzla dorazil do aplikácie, alebo keď je modul zapnutý pre váš pripojený uzol. Jeho záznam zobrazuje v grafe počet susedov a priemerné SNR každej správy a uvádza každú správu a každú žiadosť, na ktorú nepribudla odpoveď. Zapnutie modulu nájdete v časti [Lokálne objavovanie mesh](discovery#informácie-o-susedoch).

## Metriky hostiteľa

Uzly, ktoré na hostiteľovi Linux, napríklad na Raspberry Pi, spúšťajú MT_SW, hlásia stav samotného hostiteľa — voľnú pamäť, voľné miesto na disku, priemerné zaťaženie za jednu, päť a pätnásť minút a ako dlho hostiteľ beží. Pruh zaťaženia je plný pri zaťažení 1,00. Riadok **Host Metrics** je vždy v zozname; jeho tlačidlo grafu sa objaví, keď uzol tieto údaje nahlási.

## Metriky PAX

Uzol s modulom počítadla PAX odosiela, koľko zariadení Wi-Fi a Bluetooth zachytil v okolí, ako odhad veľkosti davu, a v grafe zobrazuje oba počty spolu s ich súčtom. Riadok **Metriky PAX** je vždy uvedený; jeho tlačidlo grafu sa zobrazí, keď uzol tieto údaje odošle. Počty sa týkajú zariadení, nie ľudí.

## Súvisiace témy

- [Uzly](nodes) — zoznam uzlov, filtrovanie a triedenie
- [Telemetria a senzory](telemetry-and-sensors) — podporované senzory a nastavenie
- [Merač signálu](signal-meter) — ako sa kvalita signálu počíta zo SNR a RSSI
- [Lokálne objavovanie mesh](discovery) — podrobnosti o traceroute a informácie o susedoch
- [Jednotky a lokalizácia](units-and-locale) — formáty zobrazenia teploty, vzdialenosti a rýchlosti
