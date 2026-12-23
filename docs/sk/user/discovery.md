---
title: Lokálne objavovanie mesh siete
parent: Používateľská príručka
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Lokálne objavovanie mesh siete

Nástroje objavovania vám pomôžu pochopiť, **ako** je vaša mesh sieť prepojená — ktoré uzly sa navzájom počujú, akými cestami idú správy a kde sú úzke miesta alebo slabé spoje.

Aplikácia ponúka dva doplnkové prístupy:

- **Lokálne objavovanie mesh siete (skener)** — automatický režim, ktorý prepína váš pripojený uzol medzi rôznymi LoRa predvoľbami, na každej počúva a zoradí, ktorá predvoľba si na vašom mieste vedie najlepšie.
- **Manuálne skúmanie** — traceroute, Informácie o susedoch a zoznam uzlov, ktoré môžete kedykoľvek použiť na preskúmanie konkrétnych ciest a topológie.

## Lokálne objavovanie mesh siete (skener)

Lokálne objavovanie mesh siete je samostatný režim skenovania, ktorý vám pomôže nájsť najlepšiu LoRa predvoľbu modemu pre vaše miesto a zistiť, ktoré uzly sú aktívne na každej predvoľbe. Prepína pripojený uzol medzi jednou alebo viacerými predvoľbami, ktoré si zvolíte, na každej zostáva určený čas — počúva — aby zbieral pakety, a potom výsledky analyzuje a zoradí.

Pripojte uzol a potom otvorte **Nastavenia → Pokročilé → Lokálne objavovanie mesh siete**. Na Androide sa sekcia **Pokročilé** zobrazí iba pre lokálne pripojený uzol, nikdy cez vzdialenú správu, a zostane sivá, kým aplikácia nedočíta konfiguráciu uzla. Na spravovanom zariadení sú jej položky vypnuté, okrem **Panelu ladenia**, ktorý číta logy aplikácie uložené lokálne a zostáva dostupný. Na počítači má Lokálne objavovanie mesh siete vlastnú položku na obrazovke Nastavenia, bez tohto obmedzenia.

Objavovanie počas skenovania mení LoRa nastavenia vášho uzla a po skončení obnoví vašu pôvodnú konfiguráciu.

Každá predvoľba sa skenuje na verejnej mesh sieti: predvolený frekvenčný slot pre danú predvoľbu, dekódovaný predvoleným verejným kanálom. Ak váš uzol používa vlastný frekvenčný slot, sken použije predvolený slot a po skončení vráti váš slot späť. Ak má váš primárny kanál vlastný názov alebo kľúč, sken pred prvou zmenou predvoľby prepne na predvolený verejný kanál a po skončení skenovania obnoví váš kanál — či už sa skenovanie dokončí, zastavíte ho alebo zlyhá. Zmena kanála uzol nereštartuje, takže sa to deje okamžite na začiatku a na konci skenovania.

### Nastavenie skenovania

Pred spustením nastavte tieto ovládacie prvky:

| Ovládací prvok | Popis |
|---------|-------------|
| **LoRa predvoľby** | Vyberte jednu alebo viac predvolieb na skenovanie. Objavovanie zostáva na každej vybranej predvoľbe postupne. |
| **Čas počúvania** | Čas počúvania na každej predvoľbe. Vyberte z 1, 5, 15, 30, 45, 60, 90, 120 alebo 180 minút. Dlhší čas zachytí viac paketov a poskytne jasnejší obraz, ale trvá dlhšie. |
| **Nechať obrazovku zapnutú** | Udrží displej zapnutý počas skenovania. Samotné skenovanie drží počas celého behu zámok procesora a zobrazuje upozornenie **Skenovanie LoRa predvolieb…**, takže zbiera ďalej aj pri vypnutej obrazovke alebo keď je aplikácia na pozadí. |

Tlačidlo **Spustiť skenovanie** zostane vypnuté — s vysvetlením, prečo — dovtedy, kým sa skenovanie nemôže spustiť. Najčastejšie dôvody, prečo je vypnuté:

- Uzol **nie je pripojený**.
- **Nie sú vybrané žiadne predvoľby** na skenovanie.
- Vybraná predvoľba používa **2,4 GHz**, ktoré váš hardvér nepodporuje.

### Priebeh v reálnom čase

Počas behu skenovania objavovanie zobrazuje aktuálnu fázu:

| Fáza | Čo sa deje |
|-------|------------------|
| **Príprava skenovania** | Ukladá sa vaša aktuálna LoRa konfigurácia a primárny kanál a pripravuje sa skenovanie. |
| **Prechod na \<predvoľba\>** | Uzol sa prepína na ďalšiu predvoľbu na otestovanie. |
| **Opätovné pripojenie na \<predvoľba\>** | Po zmene predvoľby sa znovu nadviazuje spojenie. |
| **Počúvanie na \<predvoľba\>** | Počúva sa na aktuálnej predvoľbe a zbierajú sa pakety, s odpočítavaním do ďalšieho kroku. |
| **Analýza výsledkov** | Spracúvajú sa zozbierané pakety a predvoľby sa zoraďujú. |
| **Obnovenie domácej predvoľby** | Vracia sa vaša pôvodná LoRa konfigurácia. |
| **Rušenie skenovania** | Klepli ste na **Zastaviť skenovanie**; čiastočné výsledky sa uložia skôr, ako sa obnoví pôvodná predvoľba. |
| **Skenovanie zlyhalo: \<dôvod\>** | Skenovanie nemohlo pokračovať — najčastejšie preto, že uzol sa po zmene predvoľby neobjavil do jednej minúty. Doteraz zozbierané výsledky sa uložia a pôvodná predvoľba sa obnoví automaticky. |

![Odpočítavanie počúvania ukazujúce zostávajúci čas na aktuálnej predvoľbe](../../assets/screenshots/discovery_dwell_progress.png)

Ak sa skenovanie preruší — aplikácia sa zavrie alebo uzol zmizne — aplikácia pri ďalšom pripojení na ten uzol obnoví vašu pôvodnú predvoľbu a primárny kanál a oznámi vám to. Pripojte ten istý uzol, aby sa to stalo; dovtedy zostane uzol na predvoľbe a kanáli, na ktorých ho skenovanie nechalo.

### Čítanie výsledkov

Keď sa skenovanie dokončí, objavovanie zobrazí kartu výsledkov pre každú otestovanú predvoľbu a celkový súhrn.

![Karta výsledkov predvoľby s poradím a zozbieranými metrikami](../../assets/screenshots/discovery_preset_result.png)

Metriky zahŕňajú:

| Metrika | Čo vám hovorí |
|--------|-------------------|
| RF stav | Celková kvalita rádiového prostredia na tej predvoľbe. |
| Využitie kanála | Ako veľmi bolo vysielanie vyťažené počas počúvania. |
| Čas vysielania | Pozorovaný čas vysielania. |
| Priame a preposlané uzly | Koľko mesh uzlov sa počulo priamo a koľko cez relé. |
| Chybné / duplicitné pakety | Počet poškodených a opakovaných paketov, ktoré naznačujú preťaženie alebo rušenie. |

Ďalšie funkcie dostupné z výsledkov:

- **História skenovaní** — uložené relácie, ku ktorým sa môžete vrátiť; minulé skenovania si môžete pozrieť alebo vymazať.
- **Mapa objavovania** — mapa uzlov nájdených počas skenovania.
- **Export správy** — správu exportujete ako PDF v Androide alebo ako text na ostatných platformách.

Vo verziách z **Google Play** môže objavovanie vytvoriť súhrn výsledkov pomocou AI priamo v zariadení (Gemini Nano). Verzie FOSS vždy používajú algoritmický súhrn, pretože táto verzia nemá proprietárnu závislosť ML Kit, takže každá verzia poskytuje zrozumiteľný výklad skenovania.

## Mesh maják

Mesh maják umožňuje uzlom pozývať ďalších do svojej mesh siete. Uzol s majákom pravidelne vysiela pozvánku — prípadne s ponukou kanála, oblasti a LoRa predvoľby — ktorú môžu zachytiť okolité uzly ešte predtým, než zdieľajú konfiguráciu.

Nastavte ho v **Nastavenia → Konfigurácia modulov → Mesh maják**. Položka sa zobrazí iba na uzloch s firmvérom 2.8.0 alebo novším. Len na čítanie zobrazený riadok **Oblasť** na vrchu obrazovky ukazuje oblasť, ktorú maják ponúka: táto oblasť a predvoľba sú vždy tie, ktoré používa samotný uzol, takže maják nemôže pozvať nikoho na nastavenia, aké váš uzol nepoužíva.

- **Počúvať majáky** — prijímať pozvánky, ktoré vysielajú iné uzly.
- **Vysielať maják** — pravidelne ponúkať túto mesh sieť okolitým uzlom, s voliteľnou **Správou** do 60 bajtov, **Intervalom vysielania** vybraným z pevných intervalov medzi 1 a 72 hodinami a **Ponúkaným kanálom** vybraným z kanálov vášho uzla. Ponúkaný kanál je povinný a predvolene je to váš primárny kanál. Pri vzdialenej správe ponúka výber iba primárny kanál.
- **Ciele vysielania** — kam maják skutočne vysiela. Zoznam má vždy aspoň jeden riadok: prvý je vysielanie samotného majáka, nie ďalší navyše. Každý riadok vyberá **Kanál** a **Vysielaciu predvoľbu**. **Pridať cieľ** pridá riadok a **Odstrániť cieľ** ho zmaže — odstránenie posledného riadku ho nahradí novým predvoleným, takže zoznam nikdy nezostane prázdny.

Dve podmienky blokujú nastavenie majáka:

- **Uzol nemá nastavenú oblasť.** Obrazovka zobrazuje iba text *Pred nastavením majáka nastavte oblasť svojho rádia.* Najprv nastavte oblasť v **Nastavenia → LoRa**.
- **Uzol používa vlastné LoRa nastavenia.** Maják ponúka LoRa predvoľbu, aby sa mohli ostatní pripojiť, takže uzol s vypnutým **Použiť predvoľbu** nemá štandardnú predvoľbu na ponuku. V tomto stave sa **Vysielať maják** dá vypnúť, ale nie zapnúť, a nastavenia vysielania sú len na čítanie. Počúvanie majákov tým nie je ovplyvnené.

Prijaté pozvánky sa na obrazovke Objavovanie zobrazia ako karty **Pozvánky do mesh siete**. Každá karta ukazuje správu odosielateľa spolu s ponúkaným kanálom, oblasťou, predvoľbou a kvalitou signálu, s týmito akciami:

- **Pripojiť sa** — prepnúť sa na ponúkaný kanál a predvoľbu (uzol sa preladí a reštartuje). Ak ponuka zodpovedá vášmu aktuálnemu frekvenčnému slotu, akcia **Pridať kanál** ho pridá bez reštartu.
- **Objaviť** — spustiť skenovanie objavovania s ponúkanou predvoľbou, aby ste si mohli pred pripojením prezrieť danú mesh sieť (zobrazí sa iba vtedy, keď maják ponúka predvoľbu).
- **Odmietnuť** — pozvánku ignorovať.

Kanály, ktoré majáky ponúkajú, sa tiež zobrazia pri nastavení skenovania ako **Kanály z majákov** — vyberte jeden, aby bol zaradený ako cieľ skenovania.

Pozvánka do mesh siete, v ktorej je váš uzol už zapojený, sa potlačí: žiadna karta, žiadne upozornenie a žiadna položka **Kanály z majákov**. Kanál sa považuje za kanál, ktorý už máte, iba ak sa zhoduje jeho názov aj kľúč s kanálom na vašom uzle — rovnaký názov s iným kľúčom znamená inú mesh sieť, takže vám táto pozvánka aj tak príde.

## Manuálne skúmanie

Tieto nástroje sú kedykoľvek dostupné zo zoznamu uzlov a obrazoviek podrobností uzla. Použite ich na preskúmanie konkrétnych ciest a zostavenie obrazu topológie, popri úplnom skenovaní alebo namiesto neho.

### Traceroute

Traceroute ukáže presnú cestu, ktorou správa ide z vášho uzla na ľubovoľný iný uzol v mesh sieti, a preto je to prvý nástroj, po ktorom siahnete pri hľadaní problémov s pripojením.

#### Spustenie Traceroute

1. Prejdite na **Uzly** a klepnite na uzol, ktorý chcete sledovať.
2. Na obrazovke podrobností uzla nájdite **Traceroute** v sekcii **Telemetria** a klepnite na jeho tlačidlo žiadosti. Keď príde výsledok, druhé tlačidlo na tom istom riadku otvorí záznam traceroute, v ktorom je každý skok uvedený spolu s kvalitou signálu.

#### Čítanie výsledkov

Výsledok traceroute vyzerá takto:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Každý riadok `⇊` medzi dvoma uzlami je jeden preposielací skok a SNR na tomto riadku je kvalita iba tohto úseku. Aplikácia ho farbí podľa demodulačnej hranice predvoľby, ktorá sa používa, nie podľa pevného čísla: zelená nad hranicou, žltá do 5,5 dB pod ňou, oranžová do 7,5 dB a červená za tým. Hranica je −7,5 dB pri Short Fast a zlepšuje sa o 2,5 dB na každý krok spreading factor, takže pri Long Fast je −17,5 dB — rovnaké SNR sa na rôznych predvoľbách číta inak. Pozrite [Merač signálu](signal-meter). Žiadosť, na ktorú príde aj odpoveď, pridá druhý blok pod **Trasa sledovaná späť k nám:**.

| Čo hľadať | Čo to znamená |
|------------------|---------------|
| Všetky skoky ukazujú dobré SNR (zelená) | Zdravá cesta — správy idú spoľahlivo |
| Jeden skok ukazuje slabé SNR (oranžová alebo červená) | Slabý spoj — tento úsek relé je krehký |
| Veľa skokov (4+) | Dlhá cesta — zvážte premiestnenie uzla, aby sa skrátila |
| Iná cesta pri opakovaní | Mesh sa prispôsobuje — existuje viac trás, čo svedčí o redundancii |

Spustite traceroute niekoľkokrát počas niekoľkých minút a počkajte 10-sekundovú pauzu medzi žiadosťami. Ak sa cesta mení, vaša mesh sieť má redundantné trasy, čo je znak dobre prepojenej siete. Relé, ktoré sa v trase nezaznamenalo, sa zobrazí ako **Neznámy skok**.

#### Riešenie problémov s Traceroute

- **Žiadna odpoveď** — traceroute nedostal nič späť. Cieľový uzol môže byť offline, mimo dosahu alebo na inom kanáli. Skontrolujte, či oba uzly zdieľajú aspoň jeden kanál s rovnakým šifrovacím kľúčom.
- **Obmedzená frekvencia** — váš uzol žiadosť odmietol, pretože posiela jeden traceroute každých 10 sekúnd. Kruh na tlačidle traceroute odpočítava, kedy bude ďalší povolený.
- **Traceroute vypršal** — cesta môže byť príliš dlhá (presiahne limit skokov) alebo je relé preťažené. Skúste zvýšiť limit skokov v **Nastavenia → LoRa**.
- **Mapu traceroute nie je možné zobraziť, pretože začiatočný alebo cieľový uzol nemá informáciu o polohe** — trasa bola sledovaná, ale jeden koniec nikdy nezdieľal svoju polohu.
- **Asymetrické cesty** — traceroute z A→B môže ísť inou cestou než B→A. To je normálne — šírenie rádiových vĺn nie je vždy symetrické.

### Informácie o susedoch

Modul Informácie o susedoch umožňuje každému uzlu vysielať zoznam uzlov, ktoré **priamo počuje** (jeden skok). Keď zoznamy susedov zdieľa viac uzlov, môžete zo všetkého dokopy zostaviť mapu topológie celej mesh siete.

#### Zapnutie Informácií o susedoch

1. Prejdite na **Nastavenia → Konfigurácia modulov → Informácie o susedoch**.
2. Zapnite modul.
3. Nastavte **Interval aktualizácie**. Aplikácia prijme čokoľvek, čo napíšete; firmvér vynucuje vlastné minimum a hodnotu pod ním resetuje.
4. Zapnite **Vysielať cez LoRa**. Bez toho sa váš zoznam susedov pošle iba na MQTT a do tejto aplikácie, nikdy nie cez éter.

Keď je modul zapnutý a vysiela cez LoRa, váš uzol pravidelne vysiela svoj zoznam susedov. Ostatné uzly s Informáciami o susedoch zapnutými robia to isté.

#### Zobrazenie údajov o susedoch

- Otvorte obrazovku podrobností uzla a v sekcii **Telemetria** nájdite **Informácie o susedoch**. Riadok sa zobrazí, keď aplikácia dostane zoznam susedov tohto uzla, alebo keď je modul Informácie o susedoch zapnutý na vašom pripojenom uzle. Jeho tlačidlo žiadosti požiada uzol o čerstvý zoznam a zobrazí sa iba vtedy, keď má váš pripojený uzol modul zapnutý, pretože firmvér zahodí informácie o susedoch na uzle, ktorý ho má vypnutý. Jeho tlačidlo záznamu otvorí [záznam Informácií o susedoch](node-metrics#informácie-o-susedoch) daného uzla.
- Každá položka suseda ukazuje uzol, ktorý bol priamo počutý, a jeho kvalitu signálu.
- Spojte údaje o susedoch z viacerých uzlov, aby ste pochopili celú topológiu mesh siete.

> ℹ️ **Poznámka:** Informácie o susedoch zvyšujú využitie vysielacieho času, pretože každý zapnutý uzol pravidelne vysiela svoj zoznam susedov. Firmvér z tohto dôvodu neprijme interval kratší ako 14400 sekúnd (4 hodiny); na vyťažených sieťach ho nechajte na predvolenej hodnote 21600 sekúnd alebo ju ešte zvýšte.

### Zoznam uzlov ako nástroj objavovania

Filtrovanie a triedenie zoznamu uzlov z neho robí samostatný nástroj objavovania.

#### Hľadanie nových uzlov

- Triedením podľa **Naposledy počutý** zobrazíte na vrchu najnedávnejšie aktívne uzly.
- Zapnutím **Zahrnúť neznáme** uvidíte uzly, ktoré sa objavili v mesh sieti, ale ešte neposlali svoje používateľské údaje — sú to často čerstvo zapnuté uzly.

#### Posúdenie pripojenia

- Triedením podľa **Počet skokov** zistíte, ktoré uzly sú dosiahnuteľné priamo (0 skokov) a ktoré cez relé.
- Triedením podľa **Vzdialenosť** nájdete blízke uzly a overíte, že sú dosiahnuteľné.
- Použite **Vylúčiť MQTT**, aby ste sa sústredili na uzly dosiahnuteľné cez LoRa (nie cez internetový most).

#### Audit infraštruktúry

- Vypnite **Vylúčiť infraštruktúru**, aby ste videli uzly Router, Router Late a Client Base.
- Skontrolujte ich kvalitu signálu a čas posledného počutia, aby ste overili, že vaše infraštruktúrne uzly sú v poriadku.

Úplné podrobnosti o možnostiach filtrovania a triedenia nájdete v [Uzly](nodes).

## Tipy na prieskum mesh siete

- **Začnite s traceroute** — dá vám okamžitú a použiteľnú informáciu o konkrétnej ceste.
- **Zapnite Informácie o susedoch na kľúčových uzloch** — najmä na routeroch, aby ste si vytvorili obraz chrbtice siete.
- **Pozrite si mapu** — polohy uzlov na [Mape](map-and-waypoints) spolu s údajmi o signáli vám pomôžu pochopiť, prečo sú niektoré spoje silné a iné slabé.
- **Porovnávajte signál v čase** — použite návod [Merač signálu](signal-meter) na správny výklad hodnôt SNR a RSSI.

## Súvisiace témy

- [Uzly](nodes) — zoznam uzlov, ktorý sa týmito skenmi plní
- [Mapa a body záujmu](map-and-waypoints) — zobrazenie objavených uzlov geograficky
- [Merač signálu](signal-meter) — výklad SNR a RSSI, ktoré hlási sken
- [Nastavenia — moduly a správa](settings-module-admin) — nastavenie modulov Mesh maják a Informácie o susedoch
- [Správy a kanály](messages-and-channels) — pripojte sa k nájdenej mesh sieti a začnite komunikovať
