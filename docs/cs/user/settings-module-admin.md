---
title: Nastavení — Moduly a správa
parent: Průvodce uživatele
nav_order: 8
last_updated: 2026-12-27
description: Nastavte volitelné moduly funkcí (MQTT, telemetrie, předpřipravené zprávy, TAK a další) a provádějte správu zařízení.
aliases:
  - modules
  - module-config
  - administration
---

# Nastavení — Moduly a správa

Nastavte volitelné moduly funkcí a provádějte správu zařízení. Moduly rozšiřují MT_SW o specializované možnosti — každý lze zapnout nebo vypnout nezávisle.

Zapněte jen moduly, které používáte. Vypnutí nepoužívaných modulů snižuje vysílací čas, šetří baterii a zjednodušuje nastavení. Modul, který očekáváte, může chybět ze tří důvodů: role vašeho uzlu ho nezapíná, váš firmware je starší než vydání, které ho přidalo, nebo sestavení firmwaru pro tento hardware ho vynechává.

Nastavení modulů používá rozložení po kartách s přepínači, rozbalovacími seznamy, textovými poli a posuvníky:

![Nastavení typu přepínač v zapnuté poloze](../../assets/screenshots/settings_switch.png)

![Nastavení typu rozbalovací seznam, rozbalené na seznam možností](../../assets/screenshots/settings_dropdown.png)

![Nastavení typu textové pole s zadanou hodnotou](../../assets/screenshots/settings_text_field.png)

![Karta nastavení modulu s názvem a seskupenými ovládacími prvky](../../assets/screenshots/settings_titled_card.png)

## Konfigurace modulů

Každý modul je v části **Nastavení → Konfigurace modulů**.

Uložení obrazovky modulu restartuje uzel: tlačítko říká **Uložit a restartovat** a uzel je několik sekund nedostupný. Výjimkou jsou Externí upozornění a Mesh maják: jejich tlačítko říká **Uložit**. Externí upozornění může u některých změn uzel přesto restartovat, zatímco změna Mesh majáku se použije bez restartu.

### Modul MQTT

Propojuje zprávy mesh s brokerem MQTT pro připojení k internetu. Tak můžete rozšířit svůj mesh za dosah LoRa nebo jej propojit se systémy domácí automatizace.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Adresa | Adresa brokeru MQTT | `mqtt.meshtastic.org` |
| Šifrování zapnuto | Publikované pakety zůstávají šifrované klíčem kanálu | Zapnuto |
| Výstup JSON zapnut | Publikuje a přijímá zprávy MQTT jako JSON. Zobrazeno jen u uzlu s firmwarem staršího než 2.8, který podporu JSON odstranil, nebo dokud je toto nastavení stále zapnuté | Vypnuto |
| Hlášení na mapu | Publikuje polohu na veřejnou mapu — viz následující karta hlášení na mapu | Vypnuto |
| Proxy klienta MQTT | Nechá připojenou aplikaci přenášet provoz MQTT uzlu namísto toho, aby se uzel k brokeru připojoval sám | Vypnuto |
| MQTT zapnuto | Zapne most MQTT | Vypnuto |
| MQTT proxy v této aplikaci | Část **Proxy klienta MQTT** na straně aplikace: zda tato aplikace funguje jako toto předávací místo. Ukazuje, zda předávání běží, a lze jej zapnout jen tehdy, když jsou zapnuté **MQTT zapnuto** i **Proxy klienta MQTT**. Viz [MQTT](mqtt) | — |
| Heslo | Heslo pro ověření | Heslo veřejného brokeru |
| Kořenové téma | Základní cesta témat MQTT | `msh` |
| TLS zapnuto | Použít zabezpečené připojení | Vypnuto |
| Uživatelské jméno | Uživatelské jméno pro ověření | Uživatelské jméno veřejného brokeru |

Zapnutí **Hlášení na mapu** zobrazí souhlasovou kartu s nadpisem *Souhlas se sdílením nešifrovaných dat uzlu
přes MQTT*, pod ní je přepínač **Souhlasím.** Zbytek karty se na obrazovce
neobjeví, dokud nesouhlasíte:

| Nastavení | Popis |
|---------|-------------|
| Souhlasím. | Výslovný souhlas s přenosem dat vašeho uzlu, včetně přibližné polohy, nešifrovaně. Hlášení na mapu bez něj nezačne |
| Interval publikování na mapu | Jak často hlásit. Rozbalovací seznam pevných intervalů od 1 hodiny do 72 hodin — kratší se nenabízí |
| Posuvník přesnosti | Posuvník nemá vlastní popisek. Určuje, jak hrubě se vaše poloha publikuje, od 12 do 15; řádek pod ním ukazuje *±* výslednou vzdálenost ve vašich jednotkách |

Podrobný návod k použití včetně šifrování, soukromí a nastavení brokeru najdete v [MQTT](mqtt).

### Modul sériového portu

Zapíná komunikaci přes sériový port pro externí integrace zařízení (GPS moduly, senzory nebo vlastní hardware). Po zapnutí může port uzlu odesílat a přijímat data protobuf nebo text, takže externí mikrokontroléry nebo počítače mohou komunikovat s meshem.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Přenosová rychlost | Rychlost portu, od **110 Bd** do **921600 Bd** | Výchozí |
| Ozvěna | Posílá vaše odeslané pakety zpět přes sériový port | Vypnuto |
| Režim | Který protokol port používá: **Výchozí**, **Jednoduchý**, **Protobufy**, **Textová zpráva**, **Pozice NMEA** nebo **CalTopo**, plus `WS85`, `VE_DIRECT`, `MS_CONFIG`, `LOG` a `LOGTEXT` pod jejich názvy ve firmwaru | Výchozí |
| Přepsat sériový port konzole | Převezme port, který obvykle používá ladicí konzole | Vypnuto |
| Pin GPIO pro příjem dat (rxd) / Pin GPIO pro odesílání dat (txd) | Piny GPIO pro sériové připojení | 0 |
| Sériový port zapnut | Zapne sériovou komunikaci | Vypnuto |
| Časový limit | Jak dlouho čekat, než se přijatá data považují za úplný paket. 0 znamená 250 ms | 0 |

### Modul externích upozornění

Ovládá zvukový signál, LED nebo vibraci na hardwaru vašeho uzlu. Hodí se u zařízení, která fyzicky signalizují příchod zprávy — zvlášť u instalací bez obsluhy nebo venku.

Existují dva nezávislé spouštěče — příchozí **zpráva** a přijatý znak **zvonku** —
a každý může ovládat LED, bzučák i vibrační motor zvlášť, což dává šest přepínačů.
Firmware modul zapne a vybere výstupy
na hardwaru, který má bzučák, vibrační motor nebo LED upozornění; jinde je vše vypnuto.

| Nastavení | Popis |
|---------|-------------|
| Aktivní | Zda je pin LED aktivní v logické 1, nebo 0. Zobrazí se, jakmile je nastaven **Výstupní pin GPIO** |
| Upozornit při přijetí zvonku / Upozornit bzučákem GPIO při přijetí zvonku / Upozornit vibračním motorem GPIO při přijetí zvonku | Které výstupy se spustí při přijetí znaku zvonku |
| Upozornit při přijetí zprávy / Upozornit bzučákem GPIO při přijetí zprávy / Upozornění vibračním motorem | Které výstupy se spustí u příchozí zprávy |
| Externí upozornění zapnuto | Hlavní přepínač modulu |
| Délka výstupu GPIO | Jak dlouho trvá jedno upozornění |
| Časový limit opakování | Opakovat upozornění tak dlouho, dokud není potvrzeno. **Nenastaveno** opakování vypne |
| Výstupní pin GPIO | Pin, ke kterému je připojena LED |
| Výstupní pin bzučáku GPIO | Pin, ke kterému je připojen bzučák |
| Výstupní pin vibrací GPIO | Pin, ke kterému je připojen vibrační motor |
| Melodie | Tón přehrávaný na bzučáku PWM, ve formátu RTTTL. Lze importovat ze souboru |
| Použít I2S jako bzučák | Místo toho pošle upozornění přes výstup zvuku I2S |
| Použít bzučák PWM | Řídí bzučák pomocí PWM, což umožňuje tóny, nikoli jen jednu výšku. Zobrazeno, jakmile je nastaven **Výstupní pin bzučáku GPIO** |

### Modul Uložit a přeposlat

Ukládá zprávy pro uzly, které byly dočasně offline, a po jejich opětovném připojení je znovu odešle. Nezbytné u meshů, kde uzly pravidelně vypadávají z dosahu — zajišťuje, že se zprávy neztratí při krátkém odpojení. Server potřebuje ESP32 s PSRAM nebo uzel `meshtasticd` na Linuxu. Uzel v roli Router nebo Router Late funguje jako server i tehdy, když je nastavení serveru vypnuté.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Maximum vrácených zpráv z historie | Nejvíce uložených zpráv vrácených na jeden požadavek. 0 znamená 25 | 0 |
| Okno historie vrácených zpráv | Jak daleko zpět, v minutách, se uložené zprávy vracejí. 0 znamená 240 | 0 |
| Počet záznamů | Nejvíce zpráv k uložení. 0 znamená tři čtvrtiny volné PSRAM | 0 |
| Odesílat srdeční tep | Pravidelně oznamuje, že tento uzel je server pro uložení a přeposlání | Vypnuto |
| Server | Působí jako server pro uložení a přeposlání pro mesh | Vypnuto |
| Uložit a přeposlat zapnuto | Zapne uložení a přeposlání | Vypnuto |

### Modul testu dosahu

Automatický nástroj pro testování dosahu, který hodnotí kvalitu spojení mezi uzly. Po zapnutí uzel pravidelně vysílá testovací zprávy s rostoucími počítadly. Přijímací uzel tyto zprávy zaznamenává, takže můžete odejít pěšky nebo autem a později analyzovat, na jaké vzdálenosti zprávy přestaly přicházet.

Test dosahu funguje jen na zabezpečeném primárním kanálu. Dokud primární kanál používá výchozí klíč kanálu,
ovládací prvky intervalu a CSV zůstávají nepřístupné —
už zapnutý modul můžete stále vypnout —
a uložení modul násilně vypne, pokud se kanál vrátil k veřejnému.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Test dosahu zapnut | Zapne testování dosahu | Vypnuto |
| Uložit | Ukládá přijatá testovací data jako CSV do vlastního souborového systému uzlu. Jen uzly ESP32 | Vypnuto |
| Interval odesílatele | Doba mezi testovacími vysíláními, vybraná z rozbalovacího seznamu pevných intervalů. **Nenastaveno** zastaví odesílání | Nenastaveno |

### Modul telemetrie

Ovládá, jaká telemetrická data váš uzel sdílí s meshem. Telemetrie zahrnuje stav zařízení (baterie, doba běhu) a data z environmentálních senzorů (teplota, vlhkost, tlak).

Každá ze čtyř skupin metrik má vlastní přepínač zapnutí a vlastní interval, takže baterii
můžete hlásit často a senzory vzácně. Intervaly se pohybují od 30 minut do 72 hodin.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Metriky kvality vzduchu zapnuty | Hlásí data senzoru částic a CO₂ | Vypnuto |
| Interval metrik kvality vzduchu | Jak často je hlásit | — |
| Vysílat metriky zařízení | Odešle metriky zařízení do meshe. Když je vypnuto, jdou jen připojeným klientům. Zobrazeno jen u firmwaru 2.7.13 a novějšího | Vypnuto |
| Interval metrik zařízení | Jak často hlásit baterii, dobu běhu a využití kanálu | — |
| Zobrazit ve Fahrenheitech | Používá °F na displeji zařízení. Týká se jen obrazovky uzlu — aplikace se řídí jazykovým nastavením vašeho telefonu, viz [Jednotky a místní nastavení](units-and-locale) | Vypnuto |
| Metriky prostředí zapnuty | Hlásí připojené environmentální senzory | Vypnuto |
| Interval metrik prostředí | Jak často je hlásit | — |
| Měření napájení zapnuto | Hlásí napětí a proud pro každý kanál | Vypnuto |
| Interval metrik napájení | Jak často je hlásit | — |
| Obrazovka napájení | Zobrazí údaje o napájení také na displeji zařízení | Vypnuto |
| Zobrazit kvalitu vzduchu na obrazovce zařízení | Zobrazí údaje o kvalitě vzduchu také na displeji zařízení. Zobrazeno pro firmware 2.7.18 a novější | Vypnuto |
| Zobrazit prostředí na obrazovce zařízení | Zobrazí údaje o prostředí také na displeji zařízení | Vypnuto |

Podporované senzory a doporučení pro nastavení najdete v [Telemetrie a senzory](telemetry-and-sensors).

### Modul předpřipravených zpráv

Předem připravené zprávy dostupné z fyzických tlačítek uzlu (pro uzly s otočnými enkodéry, klávesnicemi nebo podobným vstupním hardwarem). Nadefinujte seznam rychle odesílaných zpráv, které lze poslat bez připojeného telefonu — ideální pro terénní použití.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Událost otočení po směru hodinových ručiček / Událost otočení proti směru hodinových ručiček / Událost stisku enkodéru | Která klávesová událost vznikne při každé akci enkodéru: **Žádná**, **Nahoru**, **Dolů**, **Doleva**, **Doprava**, **Výběr**, **Zpět**, nebo **Zrušit** | Žádná |
| Zprávy | Seznam zpráv oddělených novým řádkem | Prázdné |
| Pin A / Pin B / Pin stisku | Tři piny, ke kterým je připojen otočný enkodér | 0 |
| Otočný enkodér | Použije otočný enkodér jako vstupní zařízení | Vypnuto |
| Odeslat zvonek | Pošle spolu se zprávou znak zvonku, aby mohl zaznít modul externích upozornění přijímajícího uzlu | Vypnuto |
| Vstup nahoru/dolů/výběr | Jednodušší vstupní schéma, které místo enkodéru používá tlačítka nahoru/dolů/výběr | Vypnuto |

Některé desky s vestavěnými enkodéry nebo klávesami mají vstupní nastavení předvyplněné. Dvě starší pole,
**Předpřipravená zpráva zapnuta** a **Povolit zdroj vstupu**, se zobrazují jen u uzlu s firmwarem staršího než 2.7,
nebo dokud v nich je nějaká hodnota.

### Modul zvuku

Podpora zvuku Codec2 pro hlasovou komunikaci s nízkou přenosovou rychlostí přes mesh. Jde o **experimentální** funkci, která kóduje hlas do velmi malých datových paketů pomocí kodeku Codec2. Vyžaduje specifický hardware, mikrofon a reproduktor I2S, a kvalita hlasu je nízká.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Přenosová rychlost | Přenosová rychlost Codec2, od **450 bps** do **3200 bps**. Nižší rychlosti šetří šířku pásma, ale zvuk je horší | Výchozí |
| Codec2 zapnut | Zapne modul zvuku | Vypnuto |
| Pin hodin I2S | Pin GPIO pro bitové hodiny I2S | 0 |
| Pin dat vstupu I2S | Pin GPIO pro vstupní data I2S | 0 |
| Pin dat výstupu I2S | Pin GPIO pro výstupní data I2S | 0 |
| Pin výběru slova I2S | Pin GPIO pro výběr slova I2S | 0 |
| Pin PTT | Pin GPIO pro tlačítko mluvení (push-to-talk). 0 použije GPIO 39 | 0 |

### Modul vzdáleného hardwaru

Ovládání GPIO přes mesh. Umožňuje vzdálenému uzlu číst nebo zapisovat piny GPIO na jiném uzlu — hodí se k ovládání relé, čtení spínačů nebo řízení externího hardwaru na dálku.

> ⚠️ **Varování:** Zapnutí **Povolit přístup k nedefinovaným pinům** dá vzdáleným uzlům přístup ke všem pinům GPIO, což může zasahovat do vlastního hardwaru uzlu. Zapínejte jen na vyhrazených uzlech GPIO.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Povolit přístup k nedefinovaným pinům | Povolí přístup k libovolnému pinu GPIO (bezpečnostní riziko) | Vypnuto |
| Dostupné piny | Až 4 piny GPIO, které tento uzel vystavuje pro vzdálené čtení/zápis | Žádné |
| Vzdálený hardware zapnut | Zapne vzdálený přístup ke GPIO | Vypnuto |

### Modul informací o sousedech

Vysílá informace o přímo slyšených sousedech, což umožňuje mapovat topologii meshe. Každý zapnutý uzel pravidelně sdílí seznam ostatních uzlů, které slyší, a kvalitu jejich signálu.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Informace o sousedech zapnuty | Zapne vysílání informací o sousedech | Vypnuto |
| Vysílat přes LoRa | Vysílá informace o sousedech také přes LoRa, ne jen přes MQTT a připojenou aplikaci. Nedostupné na kanálu s výchozím klíčem a názvem | Vypnuto |
| Interval aktualizace | Jak často vysílat seznam sousedů, v sekundách. Minimum 4 hodiny | 0 (výchozí firmwaru) |

Jak využít data o sousedech k průzkumu topologie meshe, viz [Místní objevování meshe](discovery).

### Modul ambientního osvětlení

Ovládá vestavěné LED NeoPixel nebo jiné adresovatelné RGB LED na podporovaném hardwaru. Lze je použít jako vizuální indikátory stavu, světla upozornění nebo dekorativní efekty.

Barvu vyberte pomocí řádku **Přednastavené barvy** u vzorníku nebo posuvníky **Červená**, **Zelená** a **Modrá**.
**Pokročilé** otevře číselná pole pro tytéž tři hodnoty.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Proud | Proud pro řízení LED, 0 až 31 | 10 |
| Stav LED | Zapne nebo vypne LED | Vypnuto |
| Červená / Zelená / Modrá | Jednotlivé hodnoty barevných kanálů, 0 až 255 | Odvozeno z čísla uzlu |

### Modul senzoru detekce

Mění váš uzel na systém upozornění na pohyb nebo otevření dveří. Když pin GPIO zaznamená změnu stavu (zjištěn pohyb, otevřeny dveře), uzel přes mesh vyšle upozornění.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Senzor detekce zapnut | Zapne senzor detekce. Musí být zapnutý také pro uzly, které přijímají jeho upozornění nebo kreslí jeho záznam | Vypnuto |
| Pin GPIO ke sledování | Pin GPIO připojený k senzoru. 0 modul vypne | 0 |
| Nejmenší čas mezi vysíláním detekcí | Nejmenší čas mezi vysíláním upozornění | 0, které firmware bere jako 1 hodinu (12 hodin u rolí Router) |
| Název | Vlastní název tohoto senzoru, použitý v jeho zprávách | Prázdné |
| Odeslat zvonek | Zahrnuje do upozornění znak zvonku | Vypnuto |
| Interval vysílání stavu | Jak často odeslat stav senzoru, ať už něco zjistil, nebo ne. **Nenastaveno** posílá jen při detekci | Nenastaveno |
| Typ spouštění | Jak stav pinu odpovídá události detekce: **Vysoký**, **Nízký**, **Náběžná hrana**, **Sestupná hrana**, **Obě hrany vysoké** nebo **Obě hrany nízké** | Vysoký |
| Použít interní pull-up | Zapne interní pull-up rezistor pinu | Vypnuto |

### Modul počítadla osob

Počítadlo lidí pomocí sond Wi-Fi a BLE. Počítá okolní zařízení pasivním poslechem sond, které telefony a notebooky vysílají při hledání sítí. Dostupné jen na zařízeních ESP32. Počty jsou přibližné, protože jeden člověk může nést více zařízení, takže modul se hodí k odhadu pohybu lidí na výchozích místech turistických tras nebo na akcích.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Práh BLE (dBm) | Stejná hranice pro reklamy BLE | 0, které firmware bere jako −80 dBm |
| Počítadlo PAX zapnuto | Zapne počítání lidí. Aby fungovalo, musí být na uzlu vypnuté Wi-Fi i Bluetooth | Vypnuto |
| Interval aktualizace | Jak často hlásit počty | — |
| Práh Wi-Fi (dBm) | Ignoruje sondy Wi-Fi slabší než tato hodnota, aby se vzdálená zařízení nepočítala | 0, které firmware bere jako −80 dBm |

### Modul stavové zprávy

Stavová zpráva nemá obrazovku modulu. Upravuje se spolu se zbytkem identity uzlu v části
[Nastavení — Rádio a uživatel](settings-radio-user#profil-uživatele).

### Modul Mesh maják

Vysílá pozvánku do vašeho meshe a přijímá pozvánky od ostatních. Položka se zobrazí jen na uzlech
s firmwarem 2.8.0 nebo novějším. Kompletní postup najdete
v [Místním objevování meshe](discovery).

### Modul TAK

Integrace Team Awareness Kit pro spolupráci s ATAK a WinTAK. Položka se jmenuje **TAK (ATAK)**. Aby se objevila v seznamu modulů, musí platit dvě věci:
uzel běží na firmwaru 2.8.0 nebo novějším a jeho **Roli zařízení** v **Nastavení → Konfigurace zařízení → Zařízení**
je nastavena na **TAK** nebo **TAK Tracker**.
Podrobné nastavení a použití najdete v [Integrace TAK](tak).

## Správa

### Vzdálená správa

Vzdálená správa mění nastavení jiného uzlu přes mesh. Cílový uzel musí mít váš veřejný klíč uvedený jako jednu z položek **Klíč správce**, nastavených na obrazovce **Nastavení → Zabezpečení** daného uzlu.

1. Klepněte na cílový uzel v seznamu uzlů a otevřete jeho detail.
2. V kartě **Správa** klepněte na **Vzdálená správa**. Aplikace nejdříve naváže relaci s uzlem, zobrazí *Navazuji vzdálenou relaci…*, a potom otevře jeho **Nastavení**.
3. Upravte konfiguraci.
4. Klepněte na **Uložit** nebo **Uložit a restartovat**. Změny se odešlou přes mesh.

### Akce zařízení

**Nastavení → Správa** obsahuje jednorázové akce, každou za potvrzovacím dialogem, který uvádí uzel, na který bude působit:

| Akce | Co dělá |
|---|---|
| Nastavit čas | Odešle hodiny vašeho telefonu do uzlu |
| Restartovat | Restartuje uzel |
| Restartovat do režimu DFU | Restartuje uzel nRF52 do jeho bootloaderu, kde zůstane mimo mesh, dokud se nenahraje nový firmware nebo se neresetuje. Na bootloaderu 2.6.0 a novějším po 6 minutách bez aktivity aktualizace nastartuje nainstalovaný firmware. Zobrazeno jen u uzlů nRF52 |
| Vypnout | Vypne uzel |
| Obnovení továrního nastavení | Vrátí každé nastavení do výchozího továrního stavu |
| Resetovat databázi uzlů | Vymaže databázi uzlů. Tento dialog obsahuje přepínač **Zachovat oblíbené?** |

> ⚠️ **Varování:** Obnovení továrního nastavení smaže všechna nastavení, kanály a klíče a nelze je vrátit zpět. Před resetem použijte **Exportovat konfiguraci**, aby se uložilo nastavení uzlu, a **Zálohovat klíče** na obrazovce Zabezpečení, aby se uložily jeho klíče, abyste je mohli potom vrátit.

### Záloha a obnovení

**Nastavení → Záloha a obnovení** zapíše celou konfiguraci připojeného uzlu do souboru pomocí
**Exportovat konfiguraci** a načte uložený soubor zpět pomocí **Importovat konfiguraci**.
Nastavení řízení provozu se exportuje, ale při importu se neuplatní. Exportujte před továrním resetem,
nebo abyste zkopírovali nastavení jednoho uzlu na jiný. Sekce se zobrazuje jen pro váš vlastní uzel,
ne přes vzdálenou správu.

Stejná sekce zálohuje data samotné aplikace pro daný uzel: jeho zprávy a uzly tak, jak jsou uložené v aplikaci,
ne nastavení uzlu.

- **Zálohovat data aplikace** uloží tato data do souboru pojmenovaného podle uzlu a data. Obsahuje také výlety s fotkami, zapamatované výsledky plánovače, historii zařízení, uložené oblasti šíření, importované vrstvy mapy a konverzace a paměť asistenta. Obnovení je přidá zpět a ostatní nesmaže (seznam výsledků plánovače a historie stejného zařízení se berou ze zálohy). Stažené mapy, terén, budovy a modely do ní nepatří.
- **Obnovit data aplikace** nahradí zprávy a uzly aplikace pro daný uzel zálohou, po potvrzení.
  potvrzení. Přijme nepoškozenou zálohu z této verze aplikace nebo starší, ale ne
  z verze s novější databází.
  Obnovení se projeví, až aplikaci restartujete a znovu se připojíte k danému uzlu.

Obě akce nejdříve po dotazu odpojí uzel a pracují s daty uzlu, ke kterému bylo připojeno.
Pokud není připojen žádný uzel, pracují s nejnedávněji připojeným uzlem. Zůstávají vypnuté,
s řádkem *Nejdříve se připojte k rádiu. Zatím nejsou žádná data aplikace k zálohování nebo obnovení.*,
dokud aplikace neuloží data pro nějaký uzel.

### Pokročilé

**Nastavení → Pokročilé** shromažďuje nástroje, které čtou nebo přepisují místní stav,
a také se zobrazuje jen pro váš vlastní uzel:
**Aktualizace firmwaru** u hardwaru s podporou OTA, **Vyčistit databázi uzlů**, **Server TAK**, **Místní objevování meshe** a **Ladicí panel**.

#### Vyčistit databázi uzlů

Odebírá uzly z vaší databáze uzlů — z kopie v aplikaci *i* z uzlu samotného, takže nejde jen o úklid
zobrazení. Oba filtry se kombinují a neuplatňují se odděleně; obrazovka to uvádí jako
*Výběry se sčítají*.

- **Vyčistit uzly, které byly naposledy viděny před více než N dny** — vždy se uplatní. Posuvník jde od 7 dnů do 365
  a začíná na 30; při zapnutém **Vyčistit jen neznámé uzly** klesne jeho spodní hranice na 0.
- **Vyčistit jen neznámé uzly** — zúží stejné čištění na uzly, které nikdy neodeslaly své informace o uživateli.
  Limit stáří se uplatní i nad tím.

Obrazovka vypisuje uzly zařazené ke smazání, jak posouváte filtry.
**Vyčistit nyní** čištění provede po ještě jednom potvrzení a nelze jej vrátit zpět.
Oblíbené uzly, ignorované uzly a uzly s veřejným klíčem slyšené za posledních sedm dní se nikdy neodstraní,
ať říkají filtry cokoli — proto může být seznam zařazených kratší, než čekáte.

#### Ladicí panel

Otevře karty **Pakety** a **Záznamy aplikace** pro prohlížení, filtrování a export diagnostického výstupu. Kompletní postup najdete v [Ladicí záznamy](debug-logs).

### Nastavení aplikace

Sekce **Aplikace** na obrazovce **Nastavení** nastavuje aplikaci, ne uzel, a zobrazí se jen tehdy, když je vybrán váš vlastní uzel.
Obsahuje v tomto pořadí:

- **Povolit analytiku a hlášení pádů.** — souhlas nebo odmítnutí diagnostiky. Jen verze z Google Play.
- **Poskytnout polohu telefonu meshi** — sdílí polohu tohoto telefonu, když uzel nemá fixaci GPS.
  Vyžaduje přesnou polohu: pokud je povolena přibližná poloha, zapnutí vyžádá přesnou.
  Když telefon leží v klidu, GPS odpočívá: po třech po sobě jdoucích fixacích ve stejné oblasti, na přesnosti, se kterou uzel sdílí svou polohu, aplikace přestane polohu vyžadovat, dokud se telefon nepohne, a uzel dál vysílá poslední známou polohu. GPS zůstává zapnuté, když žádný kanál nesdílí polohu, na plné přesnosti, u role Nalezené a ztracené, nebo u telefonu bez senzoru pohybu.
- **Kompaktní kódování pro cyrilici** — jak se zacházet se záměnnými znaky v názvech.
- **Jazyk**, **Motiv** a **Jednotky**. Kromě světlého, tmavého a dynamického má **Motiv** dva **černobílé motivy** (světlý: bílé pozadí a tmavý text, tmavý: černé pozadí a světlý text). V nich je celé vnitřní rozhraní aplikace ve stupních šedé, včetně síly signálu, grafů, barev uzlů a mapy. Dialogy a nabídky mohou stále zobrazovat několik barev. **Jednotky** jsou metrické, imperiální, nebo podle systému, a
  je to položka, na kterou vás odkazuje [Jednotky a místní nastavení](units-and-locale).
- **Zobrazit úplná časová razítka zpráv**.
- **Limit mezipaměti databáze zařízení**, který určuje, kolik databází rádií zůstane na tomto zařízení. Po překročení limitu se smaže databáze rádia, které se nejdéle nepoužívalo, včetně zpráv.
- **Exportovat pakety testu dosahu**, **Exportovat všechny pakety** a **Exportovat databázi uzlů**. Oba soubory paketů končí sloupci **link**, **connected** a **replay**: jak bylo rádio připojeno, kdy to připojení začalo a zda rádio paket zachytilo dříve, než se k němu aplikace připojila. U řádků zapsaných verzí před 2.8.7 jsou prázdné.
- **Rozložení uzlů** — kolik podrobností ukazuje každý řádek seznamu uzlů.
- **Zřízení Wi-Fi pro mPWRD-OS** — viz [Připojení](connections).
- **Filtr zpráv** — skryje příchozí zprávy, které obsahují slova, jež zadáte.
  Bez nastavených slov nedělá nic.
- **Systémová AI** — zobrazí se jen tam, kde jsou dostupné funkce aplikace; viz
  [Funkce aplikace](app-functions).

Sekce **Oprávnění** je nad částí **Aplikace**, aby se uživatel, který oprávnění přeskočil při úvodním nastavení,
mohl k němu vrátit.
Pod ní je **Informace** s položkami **Zobrazit úvod**, **Oznámení aplikace**, **Nastavení systému**, **O aplikaci**, verzí aplikace a **Chirpy Hop**, hrou běhu.
Na konci obrazovky je **Nápověda a dokumentace**.

### O aplikaci

**Nastavení → O aplikaci** nese identitu samotné aplikace, ne uzlu, ve třech sekcích:

- **Co je MT_SW?** — krátký popis projektu.
- **Aplikace** — začíná položkou **Potřebujete hardware?**, otáčejícím se kolotočem oblíbených zařízení,
  které odkazuje na místo, kde si je koupit.
  Dále uvádí repozitář na GitHubu, běžící verzi aplikace a **Poděkování** (viz další sekce).
- **Informace o projektu** — odkazy na web, na tuto dokumentaci a na licenci GNU GPL v3,
  pod kterou je aplikace vydána.

Zápatí uvádí autorská práva a to, že aplikace je svobodný software bez záruky,
který smíte šířit za stejné licence.

### Poděkování

Otevírá se z **O aplikaci** a vypisuje každou open-source knihovnu, kterou aplikace obsahuje, s její licencí;
vygenerováno při sestavení pomocí AboutLibraries.

### Řešení potíží se vzdálenou správou

- **„Nelze se spojit s uzlem — zkuste to znovu nebo se přibližte.“** Cílový uzel může být mimo dosah nebo offline, nebo neuvádí váš veřejný klíč jako klíč správce. Zkontrolujte položky **Klíč správce** na cílovém uzlu.
- **„Pro správu vzdálených uzlů se připojte k rádiu.“** Váš vlastní uzel není připojen. Znovu jej připojte na obrazovce [Připojení](connections).
- **Změny se neuplatňují** — některá nastavení vyžadují restart, aby se projevila. Po uložení zkuste akci Restartovat.

## Související témata

- [Nastavení — Rádio a uživatel](settings-radio-user) — hlavní nastavení uzlu a profilu uživatele
- [Referenční příručka konfigurace modulů](https://meshtastic.org/docs/configuration/module) — podrobná dokumentace modulů na meshtastic.org
- [FAQ](https://meshtastic.org/docs/faq/) — časté otázky na meshtastic.org
