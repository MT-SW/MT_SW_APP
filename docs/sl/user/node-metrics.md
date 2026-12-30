---
title: Meritve vozlišč
parent: Uporabniški priročnik
nav_order: 5
last_updated: 2026-12-26
description: Telemetry dashboards for each mesh node — device health, environment sensors, air quality, signal quality, power, traceroute, and position history.
aliases:
  - metrics
  - telemetry
  - device-metrics
  - signal
---

# Meritve vozlišč

Zaslon s podrobnostmi vozlišča ponuja celovito telemetrijo in meritve za vsako vozlišče v vašem meshu.

## Ogled meritev

1. Pojdite na **Vozlišča**.
2. Tapnite vozlišče, ki ga želite pregledati.
3. Pomaknite se do razdelka **Telemetrija** in poiščite kategorijo, ki vas zanima — **Kakovost signala**, **Meritve naprave**, **Meritve okolja**, **Meritve kakovosti zraka**, **Meritve moči**, **Položaj** in ostale.
4. Tapnite gumb za osvežitev na vrstici, da vozlišče zaprosite za svežo meritev. Gumb z grafikonom poleg njega odpre zgodovino te kategorije in se prikaže, ko vozlišče pošlje tovrstno telemetrijo.

![Podrobnosti vozlišča — lokalna naprava](../../assets/screenshots/nodes_detail_local.png)

Vrstica **Položaj** se razširi in prikaže podatke o lokaciji za vozlišča, ki delijo GPS:

![Vsebina položaja v vrstici](../../assets/screenshots/nodes_position.png)

> ℹ️ **Opomba:** Meritve so na voljo samo, kadar jih je poslalo oddaljeno vozlišče. Meritve se osvežujejo v intervalih, nastavljenih v telemetrijskih nastavitvah posameznega vozlišča.

## Meritve naprave

Osnovni podatki o delovanju, ki jih poroča vsako vozlišče:

| Meritev | Opis |
|---------|------|
| Stopnja baterije | Trenutni odstotek baterije |
| Napetost | Odčitek napetosti baterije |
| ChUtil | Odstotek lokalnega časa v etru, ki je v uporabi |
| AirUtil | Odstotek zadnje ure, ki jo je vozlišče preživelo v oddajanju |
| Čas delovanja | Čas od zadnjega ponovnega zagona |

Meritve naprave nimajo kartic na zaslonu s podrobnostmi vozlišča. Za odprtje zaslona Meritve naprave uporabite gumb z grafikonom v njihovi vrstici; tam so stopnja baterije, napetost, ChUtil in AirUtil narisani skozi čas, vsak odčitek — tudi čas delovanja — pa je naveden z oznako časa pod njim. Na vrhu zaslona izberite časovno obdobje, v orodni vrstici pa ikona shranjevanja izvozi vidno zgodovino kot CSV.

Grafi, seznami in izvozi telemetrije zajemajo najnovejših 10.000 meritev, ki jih dnevnik paketov hrani za vozlišče. Preko tega **All** (Vse) to pove pod časovnimi obdobji.

> 💡 **Nasvet:** kjer kategorija prikazuje kartice — Environment, Air Quality in Power — kartico pridržite, da njeno vrednost kopirate v odložišče. Na zaslonu z grafom s stisom približajte časovno os. Prekinitev črte pomeni, da je bilo vozlišče tiho dlje kot ponavadi, pika pa je meritev s prekinitvijo na obeh straneh.

## Meritve okolja

Podatki okoljskih senzorjev (potrebna je združljiva strojna oprema):

| Meritev | Primeri senzorjev |
|---------|-------------------|
| Temperatura | BME280, BME680, SHT31 |
| Vlažnost | BME280, BME680, SHT31 |
| Zračni tlak | BME280, BMP280 |
| Uporovnost plina | BME680 |
| IAQ (kakovost notranjega zraka) | BME680 |

Okoljske meritve so prikazane v času, po en graf za vsako enoto, zloženi: temperatura, vlažnost, tlak in vsak drug podatek, ki ga vozlišče poroča, dobi svoj graf z enoto na osi Y. Vlažnost in vlažnost tal segata od 0 do 100 %. Enota brez podatkov nima grafa. Uporovnost plina je v kΩ in je izklopljena, medtem ko vozlišče poroča IAQ, ki se iz nje izračuna. Tapnite njen čip, da jo prikažete.

Indeks **IAQ (kakovost notranjega zraka)** senzorja BME680 je ena vrednost od 0 do 500+, izpeljana iz uporovnosti plina, prikazana na lestvici s sedmimi pasovi. Vsak pas ima barvo in oznako:

| IAQ | Oznaka |
|-----|--------|
| 0–50 | Odlično |
| 51–100 | Dobro |
| 101–150 | Rahlo onesnaženo |
| 151–200 | Zmerno onesnaženo |
| 201–250 | Močno onesnaženo |
| 251–350 | Zelo onesnaženo |
| 351 in več | Izredno onesnaženo |

Graf IAQ za črto zasenči ta pasova.

Na zaslonu s podrobnostmi vozlišča ploščica **IAQ** vodi odčitke okolja. Prikazuje vrednost z oznako pasu, npr. **120 (Rahlo onesnaženo)**, v barvi pasu, z gradientno vrstico, ki kaže, kje vrednost leži na lestvici. Tapnite jo, da odprete legendo.

![Legenda IAQ s sedmimi pasovi in njihovimi barvami](../../assets/screenshots/node-metrics_iaq_scale.png)

> 💡 **Nasvet:** Meritve okolja potrebujejo senzor, priključen na oddaljeno vozlišče. Ne poročajo vsa vozlišča okoljskih podatkov. Za celoten seznam podprtih senzorjev glejte [Telemetrija in senzorji](telemetry-and-sensors).

## Air Quality Metrics

Air Quality je namenski pogled meritev za vozlišča, opremljena s senzorjem delcev, indeksa plinov ali CO₂. Je **ločen od odčitka BME680 IAQ**, naštetega pod Meritve okolja — IAQ je en indeks, izpeljan iz uporovnosti plina, pogled Air Quality pa riše meritve delcev, VOC, NOx in CO₂.

Najprej so indeksi, nato CO₂, nato surovi odčitki delcev: AQI, VOC indeks, NOx indeks, CO₂, PM2.5, PM1.0, PM10.

| Meritev | Enota | Opis |
|---------|-------|------|
| AQI | indeks EPA | AQI EPA **NowCast**, izračunan iz nedavne zgodovine PM2.5 vozlišča, z barvno označeno stopnjo resnosti in gradientno vrstico. Odčitki se povprečijo po uri na uro, kot to počne EPA, AQI pa se prikaže, medtem ko sta 2 od zadnjih 3 ur na uri imela odčitek. |
| VOC indeks | 1–500 | Indeks VOC Sensirion (SGP40, SGP41, SEN5x): **Normalno** do 100, **Zmerno** do 250, **Visoko** do 400, **Zelo visoko** nad tem, z gradientno vrstico |
| NOx indeks | 1–500 | Indeks NOx Sensirion (SGP41, SEN5x): **Normalno** do 20, **Zmerno** do 150, **Visoko** do 300, **Zelo visoko** nad tem, z gradientno vrstico |
| CO₂ | ppm | Koncentracija ogljikovega dioksida |
| PM2.5 | µg/m³ | Delci do 2,5 mikrometra |
| PM1.0 | µg/m³ | Delci do 1,0 mikrometra |
| PM10 | µg/m³ | Delci do 10 mikrometrov |
| Temperatura CO₂ | °C / °F | Temperatura, ki jo poroča sam senzor CO₂ (npr. SCD4x) |
| Vlažnost CO₂ | % | Relativna vlažnost, ki jo poroča senzor CO₂ |

Meritve CO₂ so obarvane po resnosti, da lahko kakovost zraka preberete na prvi pogled. Temni način uporablja svetlejše odtenke istih barv:

| Pas | Območje CO₂ (ppm) | Barva |
|-----|-------------------|-------|
| Dobro | < 1000 | Zelena |
| Zatohlo | < 2000 | Jantarna |
| Slabo | < 5000 | Oranžna |
| Nevarno | < 30000 | Rdeča |
| Evakuiraj | ≥ 30000 | Temno rdeča |

![Odčitki kakovosti zraka z barvno označeno resnostjo CO₂](../../assets/screenshots/node-metrics_air_quality.png)

Vrstica **Meritve kakovosti zraka** je vedno navedena na zaslonu s podrobnostmi vozlišča; njen gumb z grafikonom se prikaže, ko vozlišče pošlje telemetrijo kakovosti zraka. Iz pogleda Air Quality lahko:

- Izberete **časovno obdobje** za grafikone. Odčitki delcev delijo eno os, skalirano tako, da ostanejo ničelni odčitki vidni, CO₂ pa ima svojo os na desni, da ne zgladi drugih.
- Filtrirajte s **čipi meritev** — prikazane so samo meritve, ki imajo podatke. Dokler ima dnevnik AQI, se graf začne pri indeksih in CO₂, meritve delcev pa ostanejo zunaj grafa in iz vnosov dnevnika, ki imajo AQI. Ko je v grafu samo AQI, VOC, NOx ali CO₂, njihovi pasovi resnosti zasenčijo ozadje. Čip, ki ga vklopite ali izklopite, ostane tak tudi ob naslednjem odprtju prikaza; čipi v legendi grafa Environment delujejo enako.
- Tapnite ploščico **AQI**, **VOC indeks** ali **NOx indeks** na zaslonu s podrobnostmi vozlišča, da odprete njeno legendo.
- **Osvežite / zahtevajte** zadnjo telemetrijo kakovosti zraka.
- **Izvozite v CSV** za analizo v preglednici.

Podprto strojno opremo za kakovost zraka najdete v [Telemetrija in senzorji](telemetry-and-sensors).

## Kakovost signala

Podatki o kakovosti radijskega signala:

| Meritev | Opis |
|---------|------|
| SNR | Razmerje signal-šum (višje je boljše) |
| RSSI | Indikator jakosti prejetega signala (bližje 0 je boljše) |
| Raven šuma | Lokalni ozadni RF šum v dBm (bolj negativno je tiše) |

### Referenca kakovosti signala

Kakovost signala je ocenjena glede na **SNR v primerjavi s pragom demodulacije aktivne prednastavitve modema LoRa**, ne glede na fiksne pragove — določen SNR pomeni različne stvari na različnih prednastavitvah (npr. −16 dB je ocenjen kot Dobro pri Long Fast, a Brez pri Short Fast). Ko sta na voljo RSSI in odčitek ravni šuma, aplikacija oceni tudi njuno razliko glede na mejo prednastavitve in uporabi slabšo oceno. Sicer je RSSI samo prikaz. V tabeli je *meja* mejni SNR prednastavitve.

| Kakovost | Merila |
|----------|--------|
| Dobro | SNR nad mejo prednastavitve |
| Zadovoljivo | manj kot 5,5 dB pod mejo |
| Slabo | od 5,5 do 7,5 dB pod mejo |
| Brez | več kot 7,5 dB pod mejo |

Za celotno razlago glejte [Razumevanje merilnika signala](signal-meter).

Lokalna statistika s povezanega vozlišča se prikaže tudi v Signal Quality, kadar je na voljo. Ti dnevniki vključujejo raven šuma, števce prometa, števce relejev, število vozlišč na spletu in čas delovanja. Graf ravni šuma uporablja črtkano referenčno črto pri −85 dBm, ki pomaga prepoznati zaseden RF prostor. Kjer je prikazan SNR, označene črte kažejo, kje se za vašo predpostavko LoRa začnejo ocene Good, Fair in Bad.

- **Zahtevaj** — zaprosite povezano vozlišče za svežo telemetrijsko poročilo Lokalne statistike
- **Počisti** — odstranite dnevnike Lokalne statistike za to vozlišče
- **Shrani** — izvozite vidno zgodovino Lokalne statistike kot CSV

## Meritve moči

Telemetrija upravljanja moči (potreben senzor INA ali združljiva strojna oprema):

| Meritev | Opis |
|---------|------|
| Napetost | Odčitek napetosti po kanalu |
| Tok | Poraba po kanalu v miliamperih |

Zaslon s podrobnostmi vozlišča prikaže kartico za vsak kanal, ki je poročal podatke, do osem, pod imenom, ki ste ga dali kanalu, ali pod **Kanal** *N*. Kanal, ki je poročal samo napetost ali samo tok, prikaže samo ta odčitek. Gumb z grafikonom na vrstici **Meritve moči** odpre zaslon z grafikoni. Ta prikaže čip za vsak kanal, ki je poročal podatke, do osem, in riše tistega, ki ga izberete. Pod čipi uporabite polje za oznako, da kanalu date lastno ime, npr. Sončna ali Baterija. Aplikacija ne izpeljuje moči v vatih iz napetosti in toka.

## Traceroute

Traceroute prikaže pot, ki jo sporočilo prehodi skozi mesh:

1. V razdelku **Telemetrija** na zaslonu s podrobnostmi vozlišča tapnite gumb za osvežitev na vrstici **Traceroute**. Traceroute svojega vozlišča ne morete izvesti. Aplikacija pošlje največ en traceroute na vsakih 10 sekund, do katerega koli vozlišča, in **Traceroute** v meniju tapnjenja in držanja na seznamu vozlišč deli to pavzo.
2. Aplikacija pošlje zahtevek za traceroute ciljnemu vozlišču. Zahtevek v zgodovini kaže **Čakam na odgovor**, dokler se ne ustali.
3. Rezultati prikažejo vsak skok s svojim SNR.

Krog na gumbu traceroute prikazuje sekunde do naslednjega dovoljenega zahtevka, **Traceroute** na seznamu vozlišč pa kaže **Traceroute čez** *N* **s** v enakem čakanju.

### Branje rezultatov traceroute

Traceroute je krožno potovanje, zato vsak shranjen rezultat vsebuje število skokov v vsaki smeri, **Skoki naprej** in **Skoki nazaj**, ter čas **Krožni čas** v sekundah. Rezultat, označen z **Neposredno**, je dosegel cilj brez posrednika vmes. Tapnite rezultat, da preberete pot, sledeno proti cilju, in pot, sledeno nazaj do vas, s SNR vsakega skoka. Ta pogled ponuja **Prikaži na zemljevidu**, ki nariše isto pot z neprekinjeno črto za pot proti cilju in črtkano za pot nazaj do vas, če sta začetno in ciljno vozlišče delila položaj.

Posrednik, ki sam sebe ni zabeležil v poti, je prikazan kot **Neznan skok**, posrednik, o katerem vaše vozlišče nima zapisa, pa kot ID vozlišča, npr. `!a1b2c3d4`. Skok, katerega vozlišče je bilo zadnjič slišano prek MQTT, je označen z `(MQTT)`.

Zgodovina hrani tudi traceroute-e, ki jih ta aplikacija ni zahtevala:

- **Opaženo** označuje odgovor tega vozlišča na zahtevek, poslan drugje, na primer zahtevek, ki je bil začet na zaslonu vašega vozlišča. Ima števila skokov, vendar ne čas krožne poti, njene točke na grafikonu pa so prazni krogi.
- **Sledil** *vozlišče* označuje traceroute, ki ga je to vozlišče izvedlo do vašega. Prikazuje dohodno pot s SNR vsakega skoka, vendar ne povratne poti, ne časa krožne poti in ne zemljevida, ter ni na grafikonu.

Rezultat, označen z **Ni odziva**, pomeni, da cilj ni odgovoril v dveh minutah ali da je mesh poročal, da zahtevka ni bilo mogoče dostaviti. Cilj je morda izven dosega, spi ali je nastavljen, da ne odgovarja. Počakajte, da poteče 10-sekundna pavza, in poskusite znova; če še naprej ne uspeva, najprej pošljite neposredno sporočilo, da potrdite, da je vozlišče sploh dosegljivo.

Rezultat, označen z **Omejeno s hitrostjo**, pomeni, da je vaše vozlišče zavrnilo zahtevek, ker pošlje en traceroute na vsakih 10 sekund. Počakajte pavzo in poskusite znova.

## Dnevnik položaja

Gumb z grafikonom na vrstici **Položaj** odpre zgodovino položaja vozlišča: njeno sled na zemljevidu in seznam vsakega poročila o položaju z zemljepisno širino, dolžino, številom satelitov v vidu, nadmorsko višino, hitrostjo, smerjo in časovno oznako. Iz orodne vrstice lahko:

- **Izvozite GPX**, da sled shranite kot datoteko GPX. Poročila brez GPS določitve so izpuščena.
- Seznam shranite kot CSV.
- **Počistite** zabeleženo sled po potrditvi. Tega ni mogoče razveljaviti.
- Zahtevate svež položaj od oddaljenega vozlišča.

## Neighbor Info

Prikaže, katera vozlišča lahko dano vozlišče neposredno sliši, kar je uporabno za razumevanje topologije mesha. Vrstica **Neighbor Info** se prikaže, ko je seznam sosedov tega vozlišča prispel do aplikacije, ali medtem ko je modul vklopljen za vaše povezano vozlišče. Njen dnevnik riše število sosedov in povprečni SNR vsakega poročila ter navaja vsako poročilo in vsak zahtevek, na katerega ni bilo odgovora. Za vklop modula glejte [Lokalno odkrivanje mesha](discovery#neighbor-info).

## Meritve gostitelja

Vozlišča, ki na gostitelju Linux, na primer Raspberry Pi, poganjajo MT_SW, poročajo o stanju gostitelja — prostem pomnilniku, prostem prostoru na disku, povprečni obremenitvi v eni, petih in petnajstih minutah ter o tem, kako dolgo gostitelj že deluje. Vrstica obremenitve je polna pri obremenitvi 1,00. Vrstica **Host Metrics** je vedno na seznamu; njen gumb za graf se pojavi, ko vozlišče te podatke poroči.

## PAX meritve

Vozlišče, ki poganja modul števca PAX, poroča, koliko naprav Wi-Fi in Bluetooth je videlo v bližini, kot oceno velikosti množice, in riše obe števili skupaj z njuno vsoto. Vrstica **PAX meritve** je vedno navedena; njen gumb z grafikonom se prikaže, ko vozlišče poroča te podatke. Števila so števila naprav, ne ljudi.

## Sorodne teme

- [Vozlišča](nodes) — seznam vozlišč, filtriranje in razvrščanje
- [Telemetrija in senzorji](telemetry-and-sensors) — podprti senzorji in nastavitev
- [Merilnik signala](signal-meter) — kako se kakovost signala izračuna iz SNR in RSSI
- [Lokalno odkrivanje mesha](discovery) — podrobnosti o traceroute in podatkih o sosedih
- [Enote in jezik](units-and-locale) — oblike prikaza temperature, razdalje in hitrosti
