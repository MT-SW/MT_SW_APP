---
title: Místní objevování mesh
parent: Průvodce uživatele
nav_order: 12
last_updated: 2026-11-20
description: Prozkoumejte svou mesh síť — skener Místní objevování mesh, cesty trasování trasy, mapy sousedů a nástroje pro objevování uzlů.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Místní objevování mesh

Nástroje objevování vám pomohou pochopit, **jak** je vaše mesh síť propojená — které uzly se navzájem slyší, jakými cestami putují zprávy a kde jsou úzká místa nebo slabé spoje.

Aplikace nabízí dva navzájem se doplňující přístupy:

- **Místní objevování mesh (skener)** — automatický režim, který připojený uzel střídá mezi různými předvolbami LoRa, na každé poslouchá a seřadí, která předvolba je na vaší lokalitě nejlepší.
- **Ruční průzkum** — trasování trasy, informace o sousedech a seznam uzlů, které můžete kdykoli použít k prozkoumání konkrétních cest a topologie.

## Místní objevování mesh (skener)

Místní objevování mesh je samostatný režim skenování, který vám pomůže najít nejlepší předvolbu modemu LoRa pro vaši lokalitu a zjistit, které uzly jsou aktivní na jednotlivých předvolbách. Připojený uzel střídá jednu nebo více předvoleb, které si zvolíte, na každé setrvá — poslouchá po nastavenou dobu — sbírá pakety a pak výsledky analyzuje a seřadí.

Připojte uzel a otevřete **Nastavení → Pokročilé → Místní objevování mesh**. Na Androidu se sekce **Pokročilé** objeví jen u lokálně připojeného uzlu, nikdy při vzdálené správě, a zůstává šedá, dokud aplikace nedokončí načítání konfigurace uzlu. Na spravovaném zařízení jsou její položky vypnuté, kromě **Panelu ladění**, který čte logy aplikace uložené lokálně a zůstává dostupný. Na počítači má místní objevování mesh vlastní položku na obrazovce Nastavení, bez takového omezení.

Objevování během skenování mění LoRa nastavení vašeho uzlu a po dokončení vrátí vaši původní konfiguraci.

Každá předvolba se skenuje na veřejné mesh síti: výchozí frekvenční slot pro danou předvolbu, dekódováno s výchozím veřejným kanálem. Pokud váš uzel používá vlastní frekvenční slot, sken použije výchozí slot a po dokončení vaše nastavení vrátí. Pokud má váš primární kanál vlastní název nebo klíč, sken přepne na výchozí veřejný kanál před první změnou předvolby a na konci skenování váš kanál obnoví — ať už skenování dokončí, zastavíte je, nebo selže. Změny kanálu uzel nerestartují, takže se to stane okamžitě na začátku a na konci skenování.

### Nastavení skenu

Před spuštěním nastavte tyto ovládací prvky:

| Ovládací prvek | Popis |
|---------|-------------|
| **Předvolby LoRa** | Vyberte jednu nebo více předvoleb ke skenování. Objevování postupně setrvá na každé vybrané předvolbě. |
| **Doba poslechu** | Doba poslechu na každé předvolbě. Vyberte z 1, 5, 15, 30, 45, 60, 90, 120 nebo 180 minut. Delší doba zachytí více paketů a poskytne jasnější obraz, ale trvá déle. |
| **Nechat obrazovku zapnutou** | Udrží displej zapnutý po dobu skenu. Sken sám drží probuzení procesoru po celou dobu běhu a zobrazuje oznámení **Skenování předvoleb LoRa…**, takže sbírá data i s vypnutou obrazovkou nebo na pozadí. |

Tlačítko **Spustit sken** zůstává neaktivní — s vysvětlením proč — dokud sken nemůže běžet. Obvyklé důvody neaktivity:

- Uzel **není připojen**.
- Nejsou vybrány **žádné předvolby** ke skenování.
- Vybraná předvolba používá **2,4 GHz**, které váš hardware nepodporuje.

### Průběh v reálném čase

Během skenování objevování ukazuje aktuální fázi:

| Fáze | Co se děje |
|-------|------------------|
| **Příprava skenu** | Ukládá vaše aktuální nastavení LoRa a primární kanál a připravuje sken. |
| **Přechod na \<předvolba\>** | Přepíná uzel na další předvolbu k testování. |
| **Opětovné připojení na \<předvolba\>** | Obnovuje spojení po změně předvolby. |
| **Poslech na \<předvolba\>** | Naslouchá na aktuální předvolbě a sbírá pakety, s odpočtem do dalšího kroku. |
| **Analýza výsledků** | Zpracovává nasbírané pakety a řadí předvolby. |
| **Obnovení domácí předvolby** | Vrací vaši původní konfiguraci LoRa. |
| **Rušení skenu** | Klepli jste na **Zastavit sken**; dílčí výsledky se uloží před obnovením původní předvolby. |
| **Sken selhal: \<důvod\>** | Sken nemohl pokračovat — nejčastěji proto, že se uzel po změně předvolby nevrátil do minuty. Dosud nasbíraná data se uloží a původní předvolba se obnoví automaticky. |

![Odpočet poslechu ukazující zbývající čas na aktuální předvolbě](../../assets/screenshots/discovery_dwell_progress.png)

Pokud je sken přerušen — aplikace se zavře nebo uzel zmizí — aplikace při dalším připojení k tomuto uzlu obnoví vaši původní předvolbu a primární kanál a dá vám vědět, že to udělala. Připojte stejný uzel, aby k tomu došlo; dokud to neuděláte, zůstane uzel na té předvolbě a kanálu, na kterých ho sken nechal.

### Čtení výsledků

Když sken dokončí, objevování zobrazí kartu výsledků pro každou testovanou předvolbu a celkové shrnutí.

![Karta výsledků pro předvolbu s pořadím a naměřenými metrikami](../../assets/screenshots/discovery_preset_result.png)

Metriky zahrnují:

| Metrika | Co vám říká |
|--------|-------------------|
| Zdraví RF | Celková kvalita rádiového prostředí na dané předvolbě. |
| Využití kanálu | Jak zaneprázdněný byl éter během poslechu. |
| Čas vysílání | Pozorovaný čas vysílání. |
| Přímé vs. přenesené uzly | Kolik mesh uzlů bylo slyšeno přímo a kolik přes převaděč. |
| Chybné / duplicitní pakety | Počty poškozených a opakovaných paketů, které ukazují na přetížení nebo rušení. |

Další funkce dostupné z výsledků:

- **Historie skenů** — uložené relace, ke kterým se můžete vrátit; prohlížejte nebo mažte minulé sken.
- **Mapa objevování** — mapa uzlů nalezených při skenu.
- **Export zprávy** — export zprávy jako PDF na Androidu, nebo jako text na ostatních platformách.

Na sestavách **Google Play** může objevování vytvořit shrnutí výsledků pomocí AI přímo v zařízení (Gemini Nano). Sestavy FOSS vždy používají algoritmické shrnutí, protože tato varianta nemá proprietární závislost ML Kit, takže každá sestava poskytne čitelný výklad skenu.

## Mesh maják

Mesh maják umožňuje uzlům zvát ostatní, aby se připojili k jejich mesh síti. Vysílající uzel pravidelně vysílá pozvánku — volitelně s uvedeným kanálem, oblastí a předvolbou modemu — kterou mohou slyšet i blízké uzly, které ještě nesdílejí žádnou konfiguraci.

Nastavte ho v **Nastavení → Konfigurace modulů → Mesh maják**. Položka se objeví jen na uzlech s firmwarem 2.8.0 nebo novějším. Řádek **Oblast** jen pro čtení nahoře obrazovky ukazuje oblast, kterou maják oznamuje: tato oblast a předvolba jsou vždy ty, které uzel sám používá, takže maják nemůže nikoho pozvat na nastavení, které váš uzel nepoužívá.

- **Poslouchat majáky** — přijímat pozvánky vysílané jinými uzly.
- **Vysílat maják** — pravidelně oznamovat tuto mesh síť blízkým uzlům, s volitelnou **zprávou** do 60 bajtů, **intervalem vysílání** vybraným z pevných intervalů mezi 1 a 72 hodinami a **nabízeným kanálem** zvoleným z kanálů vašeho uzlu. Nabízený kanál je povinný a výchozí je primární kanál. Při vzdálené správě výběr nabízí jen primární kanál.
- **Cíle vysílání** — kam maják skutečně vysílá. Seznam vždy obsahuje alespoň jeden řádek: první je vlastní vysílání majáku, není to žádný extra cíl. Každý řádek vybere **Kanál** a **Vysílací předvolbu**. **Přidat cíl** připojí řádek a **Odebrat cíl** ho smaže — odebráním posledního řádku se nahradí čerstvým výchozím, místo aby seznam zůstal prázdný.

Nastavení majáku blokují dvě podmínky:

- **Uzel nemá nastavenou oblast.** Obrazovka neukazuje nic než *Nastavte oblast rádia před nastavením majáku.* Nejdříve ji nastavte v **Nastavení → LoRa**.
- **Uzel používá vlastní nastavení LoRa.** Maják oznamuje předvolbu modemu, ke které se ostatní mohou připojit, takže uzel s vypnutým **Použít předvolbu** nemá žádnou standardní předvolbu k nabídnutí. V tom stavu lze **Vysílat maják** vypnout, ale ne zapnout, a nastavení vysílání je jen pro čtení. Poslouchání majáků tím není dotčeno.

Přijaté pozvánky se zobrazují jako karty **Pozvánky do mesh** na obrazovce Objevování. Každá karta ukazuje zprávu odesílatele a nabízený kanál, oblast, předvolbu a kvalitu signálu, s těmito akcemi:

- **Připojit se** — přepne na nabízený kanál a předvolbu (přeladí uzel a restartuje ho). Když nabídka odpovídá vašemu aktuálnímu frekvenčnímu slotu, akce **Přidat kanál** ho přidá bez restartu.
- **Objevit** — naseje sken objevování s nabízenou předvolbou, abyste mohli tu mesh síť prozkoumat dřív, než se připojíte (zobrazí se jen tehdy, když maják nabízí předvolbu).
- **Zavřít** — pozvánku ignorovat.

Kanály oznamované majáky se také objeví v nastavení skenu pod názvem **Kanály majáků** — vyberte jeden, aby se zahrnul jako cíl skenu.

Pozvánka do mesh, ve které je váš uzel už je, se potlačí: žádná karta, žádné oznámení a žádná položka **Kanály majáků**. Kanál se počítá jako ten, který už máte, jen když se shoduje jak jeho název, tak klíč s kanálem vašeho uzlu — stejný název s jiným klíčem je jiná mesh síť, takže vás ta pozvánka dosáhne.

## Ruční průzkum

Následující nástroje jsou kdykoli dostupné z obrazovek seznamu uzlů a podrobností uzlu. Používejte je k prozkoumání konkrétních cest a k sestavení obrazu topologie, buď doplňkově k úplnému skenu, nebo místo něj.

### Trasování trasy

Trasování trasy ukáže přesnou cestu, kterou zpráva urazí od vašeho uzlu k libovolnému jinému uzlu v mesh síti, takže je to první nástroj, po kterém sáhnete při hledání problémů s připojením.

#### Spuštění trasování trasy

1. Přejděte do **Uzly** a klepněte na uzel, který chcete trasovat.
2. Na obrazovce podrobností uzlu najděte v sekci **Telemetrie** položku **Trasování trasy** a klepněte na její tlačítko žádosti. Jakmile dorazí výsledek, druhé tlačítko na stejném řádku otevře záznam trasování, kde je každý skok uveden se svou kvalitou signálu.

#### Čtení výsledků

Výsledek trasování trasy vypadá takto:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Každý řádek `⇊` mezi dvěma uzly je jeden přeskok přes převaděč a SNR na tomto řádku je kvalita jen tohoto úseku. Aplikace ho obarví podle prahu demodulace předvolby, která se používá, ne podle pevného čísla: zeleně nad prahem, žlutě do 5,5 dB pod ním, oranžově do 7,5 dB a červeně dál. Práh je −7,5 dB na předvolbě Short Fast a zlepšuje se o 2,5 dB na každý krok rozprostření, takže na Long Fast je −17,5 dB — stejné SNR se na různých předvolbách čte jinak. Viz [Měřič signálu](signal-meter). Požadavek, na který přijde i odpověď, přidá druhý blok pod nadpisem **Route traced back to us:**.

| Na co se dívat | Co to znamená |
|------------------|---------------|
| Všechny skoky ukazují dobré SNR (zeleně) | Zdravá cesta — zprávy proudí spolehlivě |
| Jeden skok ukazuje špatné SNR (oranžově nebo červeně) | Slabý spoj — tento úsek převaděče je křehký |
| Mnoho skoků (4+) | Dlouhá cesta — zvažte přemístění uzlu, aby se zkrátila |
| Při opakování jiná cesta | Mesh se přizpůsobuje — existuje více tras, což je známka redundance |

Spusťte trasování trasy několikrát během několika minut a počkejte na 10sekundovou prodlevu mezi žádostmi. Pokud se cesta změní, vaše mesh má záložní trasy, což je známka dobře propojené sítě. Převaděč, který se do trasy nezapsal sám, se zobrazí jako **Neznámý skok**.

#### Řešení potíží s trasováním trasy

- **Bez odpovědi** — trasování nic nedostalo. Cílový uzel může být offline, mimo dosah nebo na jiném kanálu. Zkontrolujte, zda oba uzly sdílejí aspoň jeden kanál se stejným šifrovacím klíčem.
- **Omezeno rychlostí** — váš uzel žádost odmítl, protože odesílá jedno trasování každých 10 sekund. Prstenec na tlačítku trasování odpočítává, dokud další nebude povoleno.
- **Trasování vypršelo** — cesta může být příliš dlouhá (překračuje limit skoků) nebo je převaděč přetížený. Zkuste zvýšit limit skoků v **Nastavení → LoRa**.
- **Mapu trasování nelze zobrazit, protože počáteční nebo cílový uzel nemá údaj o poloze** — cesta byla trasována, ale jeden konec nikdy nesdílel polohu.
- **Asymetrické cesty** — trasování z A→B může jít jinou cestou než z B→A. To je normální — šíření rádiových vln není vždy symetrické.

### Informace o sousedech

Modul Informace o sousedech umožňuje každému uzlu vysílat seznam uzlů, které **přímo slyší** (jeden skok). Když seznamy sousedů sdílí více uzlů, můžete poskládat mapu topologie celé mesh sítě.

#### Zapnutí informací o sousedech

1. Přejděte do **Nastavení → Konfigurace modulů → Informace o sousedech**.
2. Zapněte modul.
3. Nastavte **Interval aktualizace**. Aplikace přijme cokoli zadáte; firmware vynutí své vlastní minimum a hodnotu pod ním resetuje.
4. Zapněte **Vysílat přes LoRa**. Bez toho se váš seznam sousedů dostane jen na MQTT a do této aplikace, nikdy ne do éteru.

Jakmile je modul zapnutý a vysílá přes LoRa, váš uzel pravidelně vysílá svůj seznam sousedů. Ostatní uzly s informacemi o sousedech zapnutými dělají totéž.

#### Zobrazení dat sousedů

- Otevřete obrazovku podrobností uzlu a v sekci **Telemetrie** najděte **Informace o sousedech**. Řádek se objeví, když aplikace dostane seznam sousedů tohoto uzlu, nebo zatímco je modul zapnutý pro váš připojený uzel. Jeho tlačítko žádosti požádá uzel o čerstvý seznam a objeví se jen tehdy, když má váš připojený uzel modul zapnutý, protože firmware zahazuje informace o sousedech na uzlu, který je má vypnuté. Jeho tlačítko záznamu otevře [záznam informací o sousedech](node-metrics#informace-o-sousedech) uzlu.
- Každá položka souseda ukazuje uzel, který byl přímo slyšen, a jeho kvalitu signálu.
- Kombinujte data sousedů z více uzlů, abyste pochopili celou topologii mesh sítě.

> ℹ️ **Poznámka:** Informace o sousedech zvyšují využití času vysílání, protože každý zapnutý uzel pravidelně vysílá svůj seznam sousedů. Firmware nepřijme interval kratší než 14400 sekund (4 hodiny) právě z tohoto důvodu; na zaneprázdněných mesh sítích ho ponechte na výchozích 21600 sekundách nebo ho ještě zvyšte.

### Seznam uzlů jako nástroj objevování

Filtrování a řazení seznamu uzlů z něj dělají samostatný nástroj objevování.

#### Hledání nových uzlů

- Seřaďte podle **Naposledy slyšené**, abyste měli nejaktivnější uzly nahoře.
- Zapněte **Zahrnout neznámé**, abyste viděli uzly, které se objevily v mesh síti, ale ještě neposlaly informace o uživateli — často jde o čerstvě zapnuté uzly.

#### Posouzení připojení

- Seřaďte podle **Skoky pryč**, abyste viděli, které uzly jsou dosažitelné přímo (0 skoků), a které přes převaděč.
- Seřaďte podle **Vzdálenost**, abyste našli blízké uzly a ověřili, že jsou dosažitelné.
- Použijte **Vyloučit MQTT**, abyste se soustředili na uzly dosažitelné přes LoRa (ne přes internetový most).

#### Audit infrastruktury

- Vypněte **Vyloučit infrastrukturu**, abyste viděli uzly Router, Router Late a Client Base.
- Zkontrolujte jejich kvalitu signálu a časy posledního slyšení, abyste ověřili, že jsou vaše infrastrukturní uzly v pořádku.

Úplné podrobnosti o možnostech filtrování a řazení najdete v [Uzly](nodes).

## Tipy pro průzkum mesh

- **Začněte trasováním trasy** — okamžitě vám dá konkrétní informaci o jedné cestě.
- **Zapněte informace o sousedech na klíčových uzlech** — zejména na routerech, abyste sestavili obraz páteřní sítě.
- **Podívejte se na mapu** — polohy uzlů na [mapě](map-and-waypoints) spolu s údaji o signálu pomohou pochopit, proč jsou některé spoje silné a jiné slabé.
- **Porovnávejte signál v čase** — použijte průvodce [Měřič signálu](signal-meter), abyste správně interpretovali hodnoty SNR a RSSI.

## Související témata

- [Uzly](nodes) — seznam uzlů, který tato skenování plní
- [Mapa a body trasy](map-and-waypoints) — zobrazení objevených uzlů na mapě
- [Měřič signálu](signal-meter) — interpretace SNR a RSSI, které skenování hlásí
- [Nastavení — moduly a správa](settings-module-admin) — konfigurace modulů Mesh maják a Informace o sousedech
- [Zprávy a kanály](messages-and-channels) — připojte se k nalezené mesh síti a začněte komunikovat
