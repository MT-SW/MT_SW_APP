---
title: Metriky uzlu
parent: Průvodce uživatele
nav_order: 5
last_updated: 2026-12-26
description: Přehledy telemetrie pro každý uzel mesh — stav zařízení, senzory prostředí, kvalita vzduchu, kvalita signálu, napájení, trasování trasy a historie polohy.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Metriky uzlu

Obrazovka podrobností uzlu nabízí úplnou telemetrii a metriky pro každý uzel ve vaší mesh síti.

## Zobrazení metrik

1. Přejděte do **Uzly**.
2. Klepněte na uzel, který chcete prohlédnout.
3. Přejděte do sekce **Telemetrie** a najděte kategorii, kterou chcete — **Kvalita signálu**, **Metriky zařízení**, **Metriky prostředí**, **Metriky kvality vzduchu**, **Metriky napájení**, **Poloha** a další.
4. Klepnutím na tlačítko obnovení na řádku vyžádáte od uzlu čerstvé měření. Tlačítko grafu vedle něj otevře historii této kategorie a objeví se, jakmile uzel nahlásil tento typ telemetrie.

![Podrobnosti uzlu — místní zařízení](../../assets/screenshots/nodes_detail_local.png)

Řádek **Poloha** se rozbalí a ukáže údaje o poloze u uzlů, které sdílejí GPS:

![Obsah polohy v řádku](../../assets/screenshots/nodes_position.png)

> ℹ️ **Poznámka:** Metriky jsou dostupné jen tehdy, když je vzdálený uzel nahlásil. Metriky se aktualizují v intervalech nastavených v telemetrii každého uzlu.

## Metriky zařízení

Základní provozní údaje, které každý uzel hlásí:

| Metrika | Popis |
|--------|-------------|
| Úroveň baterie | Aktuální procento baterie |
| Napětí | Údaj o napětí baterie |
| ChUtil | Procento lokálního času vysílání v provozu |
| AirUtil | Procento poslední hodiny, kterou uzel strávil vysíláním |
| Doba provozu | Čas od posledního restartu |

Metriky zařízení nemají na obrazovce podrobností uzlu žádné karty. Tlačítkem grafu na jejich řádku otevřete obrazovku Metriky zařízení, kde se úroveň baterie, napětí, ChUtil a AirUtil vykreslují v čase a každé měření — včetně doby provozu — je vypsáno s časovým razítkem pod grafem. Nahoře obrazovky zvolte časový rámec a ikonou uložení v horní liště exportujte viditelnou historii jako CSV.

Grafy, seznamy a exporty telemetrie pokrývají nejnovějších 10 000 měření, která záznam paketů pro uzel drží. Dál **Vše** na to upozorní pod časovými rozsahy.

> 💡 **Tip:** Kde kategorie zobrazuje karty — Prostředí, Kvalita vzduchu a Napájení — podržte kartu, aby se hodnota zkopírovala do schránky. Na obrazovce grafu přiblížíte časovou osu stažením prstů. Přerušení čáry znamená, že uzel byl tišší, než je obvyklé, a bod je měření s přerušením na obou stranách.

## Metriky prostředí

Údaje ze senzorů prostředí (vyžaduje kompatibilní hardware):

| Metrika | Příklady senzorů |
|--------|-----------------|
| Teplota | BME280, BME680, SHT31 |
| Vlhkost | BME280, BME680, SHT31 |
| Atmosférický tlak | BME280, BMP280 |
| Odpor plynu | BME680 |
| IAQ (kvalita vnitřního vzduchu) | BME680 |

Metriky prostředí se zobrazují v grafech v čase, jeden graf na jednotku, pod sebou: teplota, vlhkost, tlak a každý další údaj, který uzel hlásí, mají vlastní graf s jednotkou na ose Y. Vlhkost a vlhkost půdy jdou od 0 do 100 %. Jednotka bez dat grafy nemá. Odpor plynu je v kΩ a je vypnutý, dokud uzel hlásí IAQ, který se z něj odvozuje. Klepnutím na jeho čip ho zobrazíte.

Index **IAQ (kvalita vnitřního vzduchu)** senzoru BME680 je jediná hodnota 0–500+ odvozená z odporu plynu, zobrazená na sedmipásmové stupnici. Každé pásmo má barvu a popisek:

| IAQ | Popisek |
|-----|-------|
| 0–50 | Výborná |
| 51–100 | Dobrá |
| 101–150 | Mírně znečištěná |
| 151–200 | Středně znečištěná |
| 201–250 | Silně znečištěná |
| 251–350 | Velmi silně znečištěná |
| 351 a výše | Extrémně znečištěná |

Graf IAQ podbarvuje tyto pásy za čárou.

Na obrazovce podrobností uzlu dlaždice **IAQ** vede mezi údaji prostředí. Ukazuje hodnotu s popiskem pásma, například **120 (Mírně znečištěná)**, v barvě pásma, s přechodovým pruhem, který označuje, kde hodnota leží na stupnici. Klepnutím ji otevřete legendu.

![Legenda IAQ se sedmi pásmy a jejich barvami](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Tip:** Metriky prostředí vyžadují senzor připojený ke vzdálenému uzlu. Ne všechny uzly hlásí údaje o prostředí. Úplný seznam podporovaných senzorů najdete v [Telemetrie a senzory](telemetry-and-sensors).

## Metriky kvality vzduchu

Kvalita vzduchu je samostatný pohled na metriky pro uzly vybavené senzorem částic, plynového indexu nebo CO₂. Je **oddělený od čtení IAQ BME680** uvedeného v Metrikách prostředí — IAQ je jediný index odvozený z odporu plynu, kdežto pohled Kvalita vzduchu vykresluje měření částic, VOC, NOx a CO₂.

Nejdřív jsou indexy, potom CO₂, pak surová čtení částic: AQI, index VOC, index NOx, CO₂, PM2.5, PM1.0, PM10.

| Metrika | Jednotka | Popis |
|--------|------|-------------|
| AQI | index EPA | Index EPA **NowCast** AQI vypočtený z nedávné historie PM2.5 uzlu, s barevným štítkem závažnosti a přechodovým pruhem. Čtení se průměrují po hodinách, jak to dělá EPA, a AQI se zobrazí, když 2 z posledních 3 hodin mají čtení. |
| Index VOC | 1–500 | Index VOC Sensirion (SGP40, SGP41, SEN5x): **Normální** do 100, **Střední** do 250, **Vysoký** do 400, nad to **Velmi vysoký**, s přechodovým pruhem |
| Index NOx | 1–500 | Index NOx Sensirion (SGP41, SEN5x): **Normální** do 20, **Střední** do 150, **Vysoký** do 300, nad to **Velmi vysoký**, s přechodovým pruhem |
| CO₂ | ppm | Koncentrace oxidu uhličitého |
| PM2.5 | µg/m³ | Částice do 2,5 mikronu |
| PM1.0 | µg/m³ | Částice do 1,0 mikronu |
| PM10 | µg/m³ | Částice do 10 mikronů |
| Teplota CO₂ | °C / °F | Teplota, kterou hlásí samotný senzor CO₂ (např. SCD4x) |
| Vlhkost CO₂ | % | Relativní vlhkost, kterou hlásí senzor CO₂ |

Hodnoty CO₂ jsou barevně odlišeny podle závažnosti, abyste kvalitu vzduchu přečetli na první pohled. Tmavý režim používá světlejší odstíny stejných barev:

| Pásmo | Rozsah CO₂ (ppm) | Barva |
|------|-----------------|-------|
| Dobré | < 1000 | Zelená |
| Dusno | < 2000 | Jantarová |
| Špatné | < 5000 | Oranžová |
| Nebezpečné | < 30000 | Červená |
| Evakuovat | ≥ 30000 | Tmavě červená |

![Údaje o kvalitě vzduchu s barevně označenou závažností CO₂](../../assets/screenshots/node-metrics_air_quality.png)

Řádek **Metriky kvality vzduchu** je na obrazovce podrobností uzlu vždy; jeho tlačítko grafu se objeví, jakmile uzel nahlásil telemetrii kvality vzduchu. Z pohledu Kvalita vzduchu můžete:

- Zvolit **časový rámec** pro grafy. Čtení částic sdílí jednu osu škálovanou tak, aby nulová čtení zůstala vidět, a CO₂ má vlastní osu vpravo, aby nepřekryl částice.
- Filtrujte pomocí **čipů metrik** — zobrazují se jen metriky, které mají data. Dokud záznam obsahuje AQI, graf začíná indexy a CO₂ a hodnoty částic zůstávají mimo graf a mimo záznamy, které mají AQI. Pokud je v grafu jen AQI, VOC, NOx nebo CO₂, jejich pásy závažnosti podbarvují pozadí. Čip, který zapnete nebo vypnete, zůstane tak i při dalším otevření zobrazení; legendové čipy grafu Prostředí fungují stejně.
- Klepnout na dlaždici **AQI**, **Index VOC** nebo **Index NOx** na obrazovce podrobností uzlu a otevřít její legendu.
- **Obnovit / vyžádat** nejnovější telemetrii kvality vzduchu.
- **Exportovat do CSV** pro analýzu v tabulkovém procesoru.

Podporovaný hardware pro kvalitu vzduchu najdete v [Telemetrie a senzory](telemetry-and-sensors).

## Kvalita signálu

Informace o kvalitě rádiového signálu:

| Metrika | Popis |
|--------|-------------|
| SNR | Poměr signálu k šumu (vyšší je lepší) |
| RSSI | Indikátor síly přijatého signálu (blíž k 0 je lepší) |
| Šumová hladina | Místní pozaďový rádiový šum v dBm (zápornější je tišší) |

### Referenční tabulka kvality signálu

Kvalita signálu se hodnotí podle **SNR vzhledem k prahu demodulace aktivní předvolby modemu LoRa**, ne podle pevných hranic — daná SNR znamená na různých předvolbách něco jiného (například −16 dB se hodnotí jako Dobré na Long Fast, ale Žádné na Short Fast). Když jsou k dispozici RSSI i údaj o šumové hladině, aplikace hodnotí také jejich rozdíl vůči limitu předvolby a použije horší hodnocení. Jinak je RSSI jen zobrazovaná hodnota. V tabulce *limit* znamená SNR limit předvolby.

| Kvalita | Kritérium |
|---------|----------|
| Dobrá | SNR nad limitem předvolby |
| Slabá | méně než 5,5 dB pod limitem |
| Špatná | 5,5 dB až 7,5 dB pod limitem |
| Žádná | více než 7,5 dB pod limitem |

Podrobné vysvětlení najdete v [Pochopení měřiče signálu](signal-meter).

Místní statistiky z připojeného uzlu se zobrazují také v Kvalitě signálu, pokud jsou k dispozici. Tyto záznamy zahrnují šumovou hladinu, počítadla provozu, počítadla převaděče, počet uzlů online a dobu provozu. Graf šumové hladiny používá čárkovanou referenční čáru na −85 dBm, která pomáhá určit zatížené rádiové prostředí. Tam, kde je zobrazen SNR, popisky označují, kde pro vaše předvolby LoRa začínají hodnocení Dobré, Přijatelné a Špatné.

- **Vyžádat** — vyžádat od připojeného uzlu čerstvou telemetrickou zprávu Lokální statistiky
- **Vymazat** — odstranit záznamy Lokálních statistik pro tento uzel
- **Uložit** — exportovat viditelnou historii Lokálních statistik jako CSV

## Metriky napájení

Telemetrie správy napájení (vyžaduje senzor INA nebo kompatibilní hardware):

| Metrika | Popis |
|--------|-------------|
| Napětí | Čtení napětí pro jednotlivý kanál |
| Proud | Odběr jednotlivého kanálu v miliampérech |

Na obrazovce podrobností uzlu je karta pro každý kanál, který hlásil data, až osm, pod názvem, který jste kanálu dali, nebo pod **Kanál** *N*. Kanál, který hlásil jen napětí nebo jen proud, ukazuje jen to čtení. Tlačítko grafu na řádku **Metriky napájení** otevře obrazovku grafu. Ukazuje čip pro každý kanál, který hlásil data, až osm, a vykresluje ten, který vyberete. Pomocí pole popisku pod čipy můžete kanálu dát vlastní název, například Solár nebo Baterie. Aplikace z napětí a proudu nevypočítává výkon ve wattech.

## Trasování trasy

Trasování trasy ukazuje cestu, kterou zpráva prochází mesh sítí:

1. V sekci **Telemetrie** na obrazovce podrobností uzlu klepněte na tlačítko obnovení na řádku **Trasování trasy**. Trasovat vlastní uzel nelze. Aplikace odešle nejvýše jedno trasování každých 10 sekund, na jakýkoli uzel, a položka **Trasování trasy** v dlouhé nabídce seznamu uzlů sdílí stejnou prodlevu.
2. Aplikace odešle žádost o trasování cílovému uzlu. Žádost v historii zobrazuje **Čekání na odpověď**, dokud se nevyřeší.
3. Výsledky ukazují každý skok se svým SNR.

Prstenec na tlačítku trasování ukazuje sekundy zbývající do povolení další žádosti a položka **Trasování trasy** v seznamu uzlů zobrazuje **Trasování trasy za** *N* **s** po stejnou dobu čekání.

### Čtení výsledků trasování

Trasování je zpáteční cesta, takže každý uložený výsledek nese počet skoků v každém směru, **Skoky tam** a **Skoky zpět**, plus čas **Zpáteční cesty** v sekundách. Výsledek označený **Přímý** dosáhl cíle bez převaděče mezi nimi. Klepnutím na výsledek přečtete trasu vedoucí k cíli a trasu zpět k vám, se SNR každého skoku. Tento pohled nabízí **Zobrazit na mapě**, která nakreslí stejnou cestu: trasa k cíli plnou čárou a trasa zpět k vám přerušovanou, pokud počáteční i cílový uzel sdílely polohu.

Převaděč, který se do trasy nezapsal sám, se zobrazí jako **Neznámý skok**, a převaděč, o kterém vaše aplikace nemá záznam, se zobrazí jako jeho ID uzlu, například `!a1b2c3d4`. Skok, jehož uzel byl naposledy slyšen přes MQTT, je označen `(MQTT)`.

Historie uchovává i trasování, která tato aplikace nevyžádala:

- **Pozorováno** označuje odpověď tohoto uzlu na žádost odeslanou jinde, například spuštěnou z vlastní obrazovky vašeho uzlu. Má počty skoků, ale ne čas zpáteční cesty, a jeho body v grafu jsou dutá kolečka.
- **Trasováno uživatelem** *uzel* označuje trasování, které tento uzel provedl k vašemu. Ukazuje příchozí trasu se SNR každého skoku, ale ne zpáteční trasu, ne čas zpáteční cesty a ne mapu, a v grafu se nezobrazuje.

Výsledek označený **Bez odpovědi** znamená, že cíl neodpověděl do dvou minut, nebo mesh oznámila, že žádost nelze doručit. Cíl může být mimo dosah, spát, nebo nastavený tak, aby neodpovídal. Počkejte, až prodleva 10 sekund skončí, a zkuste to znovu; pokud to stále selhává, nejdřív pošlete přímou zprávu a ověřte, že je uzel vůbec dosažitelný.

Výsledek označený **Omezeno rychlostí** znamená, že váš uzel žádost odmítl, protože odesílá jedno trasování každých 10 sekund. Počkejte na konec prodlevy a zkuste to znovu.

## Záznam polohy

Tlačítko grafu na řádku **Poloha** otevře historii polohy uzlu: jeho stopu na mapě a seznam každého hlášení polohy se zeměpisnou šířkou, délkou, počtem viditelných družic, nadmořskou výškou, rychlostí, směrem a časovým razítkem. Z horní lišty můžete:

- **Exportovat GPX** a uložit stopu jako soubor GPX. Hlášení bez signálu GPS se vynechají.
- Uložit seznam jako CSV.
- **Vymazat** zaznamenanou stopu po potvrzení. Nelze to vrátit zpět.
- Vyžádat od vzdáleného uzlu čerstvou polohu.

## Informace o sousedech

Ukazuje, které uzly může daný uzel přímo slyšet, což je užitečné pro pochopení topologie mesh. Řádek **Informace o sousedech** se objeví, jakmile seznam sousedů tohoto uzlu dorazí do aplikace, nebo zatímco je modul zapnutý pro váš připojený uzel. Jeho záznam graficky ukazuje počet sousedů a průměrné SNR každého hlášení a vypisuje každé hlášení i každou žádost, na kterou nepřišla odpověď. Zapnutí modulu popisuje [Místní objevování mesh](discovery#informace-o-sousedech).

## Metriky hostitele

Uzly, na kterých běží MT_SW na hostiteli Linux, jako je Raspberry Pi, hlásí stav samotného hostitele: volnou paměť, volné místo na disku, průměrné zatížení za jednu, pět a patnáct minut a jak dlouho hostitel běží. Lišta zatížení je plná při zatížení 1,00. Řádek **Metriky hostitele** je vždy v seznamu; jeho tlačítko grafu se objeví, jakmile je uzel začne hlásit.

## Metriky PAX

Uzel, který běží s modulem počítání PAX, hlásí, kolik zařízení Wi-Fi a Bluetooth v okolí zachytil, jako odhad velikosti davu, a vykresluje oba počty spolu s jejich součtem. Řádek **Metriky PAX** je vždy uveden; jeho tlačítko grafu se objeví, jakmile je uzel hlásí. Počty jsou počty zařízení, ne lidí.

## Související témata

- [Uzly](nodes) — seznam uzlů, filtrování a řazení
- [Telemetrie a senzory](telemetry-and-sensors) — podporované senzory a nastavení
- [Měřič signálu](signal-meter) — jak se kvalita signálu počítá z SNR a RSSI
- [Místní objevování mesh](discovery) — podrobnosti trasování trasy a informace o sousedech
- [Jednotky a místní nastavení](units-and-locale) — formáty zobrazení teploty, vzdálenosti a rychlosti
