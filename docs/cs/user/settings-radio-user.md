---
title: Nastavení — rádio a uživatel
parent: Uživatelská příručka
nav_order: 7
last_updated: 2026-12-18
description: Nastavte hardware uzlu, předvolby LoRa, profil uživatele, sdílení polohy, správu napájení a zabezpečení.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Nastavení — rádio a uživatel

Nastavte identitu uživatele svého uzlu, oblast a parametry LoRa, chování polohy a napájení, síťové a Bluetooth připojení a nastavení zabezpečení.

## Jak tyto obrazovky fungují

Vše zde je na obrazovce **Nastavení**. **Uživatel**, **LoRa**, **Kanály** a **Zabezpečení** jsou
uvedeny přímo, pod **Konfigurace**. **Zařízení**, **Poloha**, **Napájení**, **Síť**,
**Displej** a **Bluetooth** jsou o úroveň níže, pod **Nastavení → Konfigurace zařízení**.
**Síť** se zobrazí jen u uzlů s Wi-Fi nebo Ethernetem a **Bluetooth** jen u uzlů s Bluetooth.

Pole **Hledat nastavení** nahoře na obrazovce **Nastavení** najde nastavení podle jeho názvu, popisu
nebo souvisejícího pojmu, například *ttl* pro **Hop Limit**. Když vyberete výsledek, otevře se obrazovka,
která nastavení obsahuje, posune se k němu a na chvíli ho zvýrazní. Když spravujete vzdálený uzel,
výsledky nezahrnují nastavení této vlastní aplikace v telefonu.

Když není připojen žádný uzel, obrazovky se přesto otevřou a ukážou nastavení naposledy načtená z vašeho
vlastního uzlu, pod řádkem *Pro změnu těchto nastavení se připojte k rádiu.* Ovládací prvky zůstanou
neaktivní, dokud se uzel nepřipojí.

Nastavení používají standardní ovládací prvky — rozbalovací seznamy, přepínače a posuvníky:

| Ovládací prvek | Snímek obrazovky |
|---------|------------|
| Rozbalovací seznam | ![Rozbalovací nastavení, rozbalené na seznam voleb](../../assets/screenshots/settings_dropdown.png) |
| Přepínač | ![Přepínací nastavení v zapnuté poloze](../../assets/screenshots/settings_switch.png) |
| Posuvník | ![Posuvník nastavení s uvedenou aktuální číselnou hodnotou](../../assets/screenshots/settings_slider.png) |

## Nastavení uživatele

### Profil uživatele

Na **Nastavení → Uživatel**. Obrazovka také ukazuje jen pro čtení **ID uzlu** a **Model hardwaru**.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Licencovaná radioamatérská stanice (Ham) | Zapněte, pokud máte radioamatérskou licenci. Zapnutí se potvrzuje v dialogu, protože licencovaný režim odstraní šifrovací klíče kanálů a všechen provoz odešle jako čitelný text. Na firmwaru, který podepisuje pakety, shrnutí uvádí, že podepsané NodeInfo spojuje vaši volací značku s klíčem uzlu, ale nedokazuje, že licenci máte, a že podpis zjistí změny, ale provoz nezašifruje ani neochrání před opakováním. Na vlastním uzlu pak přejmenuje **Dlouhý název** na **Volací značka** (až 7 znaků) a přidá samostatný, nepovinný **Dlouhý název**, který se připojí k volací značce. Při vzdálené správě pole zůstane **Dlouhý název** | Vypnuto |
| Dlouhý název | Název, který váš uzel vysílá. Až 24 bajtů na firmwaru 2.8 nebo novějším a 39 na starším firmwaru. Chcete-li jiný uzel přejmenovat jen na tomto zařízení, viz [Zobrazované názvy](nodes#zobrazované-názvy) | Nastaveno firmwarem |
| Krátký název | Až čtyři znaky | Nastaveno firmwarem |
| Stavová zpráva | Krátký veřejný textový stav, který ostatní uzly zobrazují vedle vašeho uzlu, až 80 bajtů, vymažete ho tlačítkem **✕** v poli. Uzel ho vysílá do sítě, když ho změníte, a pak znovu každých 12 hodin. Vyžaduje firmware 2.7.20 nebo novější, jinak se nezobrazuje | Prázdné |
| Nelze oslovit | Označí uzel jako nesledovaný nebo infrastrukturní, takový, kterému by nikdo neměl psát. Tato aplikace ho v seznamu uzlů zobrazí ikonou. Ke změně je potřeba firmware 2.6.9 nebo novější | Vypnuto |

### Použití změn

Zápatí se objeví hned, jak něco změníte. **Zahodit** změnu odstraní a druhé tlačítko ji zapíše do uzlu: na obrazovkách, které firmware uplatní restartem — Poloha, Síť, Bluetooth, Zabezpečení a většina obrazovek modulů — se jmenuje **Uložit a restartovat**, jinde **Uložit**.

Stavová zpráva se ukládá stejným tlačítkem **Uložit**, ale uzel kvůli ní nikdy nerestartuje. Jako zbytek
této obrazovky ji lze upravit i na vzdáleném uzlu, který spravujete. Pro váš vlastní uzel je při připojení
zkratka: podržte svůj uzel v [seznamu uzlů](nodes.md) a vyberte **Aktualizovat stav**. Starší firmware
a odpojený uzel zkratku nemají — a pak je pole samotné jediný způsob, jak stav změnit.
Zkratka ani pole neuplatní restart uzlu.

## Konfigurace zařízení

Na **Nastavení → Konfigurace zařízení → Zařízení**. Tato nastavení určují roli uzlu v síti a chování jeho hardwaru.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Button GPIO / Buzzer GPIO | Pokročilé: na které piny jsou zapojena uživatelské tlačítko a PWM bzučák | 0 (výchozí deska) |
| Role zařízení | Chování uzlu: **Klient**, **Klient tichý**, **Klient skrytý**, **Klientská základna**, **Směrovač**, **Směrovač pozdní**, **Sledovač**, **Senzor**, **TAK**, **TAK sledovač** nebo **Ztraceno a nalezeno**. Popis zvolené role se zobrazí pod polem. Když vyberete **Směrovač** nebo **Směrovač pozdní**, otevře se dialog, ve kterém potvrdíte, že jste si přečetli pokyny k roli zařízení, a teprve pak se aktivuje **Přijmout** | Klient |
| Vypnout blikání LED | Řídí blikající stavovou LED. Přepínač je navzdory názvu zapnutý ve chvíli, kdy LED bliká | Zapnuto (LED bliká) |
| Dvojklik jako tlačítko | Dvojklik na podporovaném akcelerometru bere jako stisk tlačítka | Vypnuto |
| Interval vysílání informací o uzlu | Jak často se uzel znovu ohlašuje. Rozbalovací seznam pevných intervalů: **Nenastaveno**, pak 3 až 72 hodin | 3 hodiny |
| Režim přeposílání | Které pakety uzel předává dál: **Vše**, **Vše bez dekódování**, **Pouze místní**, **Pouze známé**, **Žádné** nebo **Pouze základní porty**. Popis zvoleného režimu se zobrazí pod polem. **Žádné** není u rolí Směrovač povoleno | Vše |
| Časové pásmo | Řetězec časového pásma POSIX pro data na obrazovce uzlu a v jeho protokolu. **Použít časové pásmo tohoto zařízení** jej vyplní podle telefonu nebo počítače, na kterém aplikace běží, a **✕** pole vymaže | Prázdné |
| Trojklik pro ad hoc ping | Při trojitém kliknutí na uživatelské tlačítko odešle polohu na primárním kanálu | Zapnuto |

## Nastavení LoRa

Na **Nastavení → LoRa**. Tato nastavení určují, kde a jak uzel vysílá. Oblast, předvolba a ruční nastavení modemu jsou na kartě **Možnosti**. Ostatní jsou v části **Pokročilé**.

> ⚠️ **Důležité:** Provoz bez správné oblasti může porušovat místní předpisy pro rádiový provoz. Podrobnosti najdete v [průvodci nastavením oblasti](https://meshtastic.org/docs/getting-started/initial-config) na meshtastic.org.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Šířka pásma (kHz) | Jen ruční režim: šířka kanálu v kHz, zadává se přímo. V oblasti 2,4 GHz aplikace místo toho nabídne seznam šířek, které uzel podporuje, v čele s **Výchozí (812,5 kHz)**. Uložená hodnota, která na seznamu není, se zobrazí jako *Nepodporováno* a ukládání je zablokováno, dokud nevyberete podporovanou | Podle předvolby |
| Kódovací poměr | Jen ruční režim: 5 až 8, jmenovatel zlomku 4/n. Větší redundance stojí více času ve vzduchu | Podle předvolby |
| Přepsání kódovacího poměru | Jen režim předvolby, firmware 2.7.18 nebo novější: zvýší kódovací poměr předvolby pro větší opravu chyb a zachová její šířku pásma a rozprostírací faktor. Nabízejí se jen poměry vyšší než předvolba sama, a předvolba už na 4/8 žádné nemá. Uzly se stejnou předvolbou se stále slyší, ale každý paket trvá na vzduchu déle a zabírá víc z duty cyclu. Přepnutí na předvolbu, která už přepsání splňuje, ho vrátí na výchozí hodnotu předvolby | Výchozí hodnota předvolby |
| Přepsání frekvence | Přímo přepíše vypočtenou provozní frekvenci v MHz. Nepřičítá se k vypočtené hodnotě. Dokud je 0, pole ukáže vypočtenou frekvenci s **Auto** vedle ní | 0 (použít vypočtenou) |
| Frekvenční slot | Který slot v pásmu oblasti použít. Při 0 oblast vybere slot sama, obvykle podle názvu primárního kanálu, a pole ukáže tento slot s **Auto** vedle něj | 0 (automaticky) |
| Hop Limit | Kolikrát smí být zpráva zopakována, než se přestane přeposílat, 0 až 7 | 3 |
| Ignorovat MQTT | Zahodí pakety, které přišly přes MQTT místo po vzduchu. Firmware to zapne automaticky, kdykoli nastavíte oblast s omezením duty cycle — pásma EU, Thajsko a Ukrajina 433 | Vypnuto, dokud nenastavíte oblast s omezením duty cycle |
| OK k MQTT | Povolí, aby brány přeposílaly vaše pakety na MQTT | Vypnuto |
| Přepsat duty cycle | Ignoruje omezení duty cycle oblasti. Ve většině oblastí je nezákonné; zapněte ho jen tam, kde to dovoluje vaše licence | Vypnuto |
| Ventilátor PA vypnut | Vypne ventilátor výkonového zesilovače. Zobrazí se jen na hardwaru, který ho má | Vypnuto |
| Předvolby | Kompromis mezi rychlostí a dosahem, uvedený celým názvem, například **Long Range - Fast**. Viz [Předvolby modemu](#předvolby-modemu) | Long Fast. Když se uzel s firmwarem 2.8 nebo novějším poprvé nastaví na oblast Spojené státy, aplikace zvolí Long Turbo |
| Oblast | Regulační oblast pro frekvenční pásma. Musíte ji nastavit před vysíláním. Na firmwaru 2.8 nebo novějším první nastavená oblast také vytvoří identifikační klíč uzlu a přidělí mu nové číslo uzlu | Nenastaveno (je nutné nastavit) |
| Zesílení příjmu (RX Boosted Gain) | Dodatečné zesílení příjmu na rádiích SX126x; stojí trochu proudu | Zapnuto |
| Rozprostírací faktor | Jen ruční režim: 5 až 12. Vyšší dosáhne dál, ale pomaleji. Na rádiích SX127x (RF95) firmware nepřijme 5 ani 6 a místo nich použije 11 | Podle předvolby |
| Vysílání povoleno | Vypnutím se uzel změní jen na přijímání | Zapnuto |
| Výkon vysílání | V dBm. 0 použije nejvyšší výkon povolený v oblasti, což vyhovuje většině uzlů | 0 (maximum oblasti) |
| Transparentní režim | Změní uzel na surový LoRa modem pro jiný program, například meshtasticd. Aplikace před zapnutím žádá o potvrzení, protože zprávy, polohy, aktualizace uzlů a vzdálená správa z aplikace přestanou fungovat, dokud je zapnuto. Změnit ho lze jen na uzlu, ke kterému jste připojeni; vzdálený uzel, který ho má zapnutý, se zobrazí jen pro čtení, protože vzdálená správa do uzlu v transparentním režimu nedosáhne. Firmware, který ho nepodporuje, nastavení ignoruje a uložení to oznámí. Viz [Transparentní režim](connections#transparentní-režim) | Vypnuto |
| Použít předvolbu | Vypnutím nastavíte **Rozprostírací faktor**, **Kódovací poměr** a **Šířku pásma** ručně, místo aby se převzaly z předvolby modemu | Zapnuto |

Seznam předvoleb se také filtruje podle toho, co vaše oblast legálně dovoluje, takže předvolba povolená v jedné
oblasti se v jiné nezobrazí. Změna oblasti proto může vaši současnou předvolbu zneplatnit — aplikace ji opraví
a přepne na výchozí předvolbu dané oblasti, místo aby nechala nepoužitelné nastavení. Samotný seznam oblastí
filtruje podle toho, co firmware podporuje, takže oblasti přidané ve verzi 2.8 se zobrazí jen na firmwaru 2.8
nebo novějším, spolu s tou oblastí, která už je u uzlu nastavena.

Některé oblasti jsou přidělené radioamatérská pásma, jejichž předvolby smí používat jen licencovaní operátoři. Na firmwaru 2.8 nebo novějším aplikace tyto oblasti pozná a celý seznam **Předvolby** zešedne, dokud u konfigurovaného uzlu nezapnete **Licencovaná radioamatérská stanice (Ham)**; text pod polem to říká, dokud je seznam šedý.

### Předvolby modemu

Předvolby Lite, Narrow, Medium Turbo a Tiny vyžadují firmware 2.8 nebo novější — na starších uzlech je aplikace skryje.

Tato tabulka používá krátké názvy. Rozbalovací seznam **Předvolby** každou uvádí celým názvem, například **Long Range - Fast**, **Short Range - Turbo** a **Lite - Slow**.

Hodnoty **Limit SNR** jsou záměrně záporné. LoRa dokáže dekódovat signály *pod* úrovní šumu, takže záporněji limit znamená, že předvolba snese slabší, hlučnější signál (větší dosah). Úplné vysvětlení najdete v [Jak funguje měřič signálu](signal-meter).

| Předvolba | Dosah | Rychlost | Limit SNR | Nejvhodnější pro |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kb/s | −7,5 dB | Hustá městská zástavba s přímou viditelností; datově náročné aplikace |
| Short Fast | ~3 km | 10,9 kb/s | −7,5 dB | Městské čtvrti; budovy v několika blocích |
| Short Slow | ~5 km | 6,25 kb/s | −10 dB | Předměstí, krátký dosah; střední hustota zástavby |
| Medium Fast | ~5 km | 3,52 kb/s | −12,5 dB | Předměstí; střední hustota zástavby |
| Medium Slow | ~8 km | 1,95 kb/s | −15 dB | Předměstí/venkov; střední dosah s nižší rychlostí |
| Long Turbo | ~10 km | 1,34 kb/s | −17,5 dB | Podobný dosah jako Long Fast, ale s šířkou pásma 500 kHz; vyšší propustnost |
| Long Fast | ~10 km | 1,1 kb/s | −17,5 dB | **Běžné použití (výchozí)** — vyvážený dosah a rychlost |
| Long Moderate | ~20 km | 0,34 kb/s | −17,5 dB | Venkov s některým terénem; občasné použití |
| Lite Fast | ~5 km | 1,76 kb/s | −12,5 dB | Pásmo SRD 866 MHz v EU (šířka 125 kHz); srovnatelné s Medium Fast |
| Lite Slow | ~10 km | 0,98 kb/s | −15 dB | Pásmo SRD 866 MHz v EU (šířka 125 kHz); srovnatelné s Long Fast |
| Narrow Fast | ~5 km | 2,28 kb/s | −7,5 dB | Pásmo 868 MHz v EU (šířka 62,5 kHz); vyhýbá se rušení jiných zařízení |
| Narrow Slow | ~10 km | 1,30 kb/s | −10 dB | Pásmo 868 MHz v EU (šířka 62,5 kHz); srovnatelné s Long Fast |
| Medium Turbo | ~5 km | 7,0 kb/s | −12,5 dB | Jako Medium Fast, ale se šířkou pásma 500 kHz; není legální ve všech oblastech. Vyžaduje firmware 2.8 nebo novější |
| Tiny Fast | ~10 km | 0,68 kb/s | −7,5 dB | Amatérská pásma, která omezují obsazenou šířku; tyto předvolby používají 15,6 kHz. Vyžadují firmware 2.8 nebo novější, rádio SX126x nebo SX127x a TCXO s přesností ±5 ppm nebo lepší |
| Tiny Slow | ~20 km | 0,33 kb/s | −10 dB | Stejná omezení pásem jako Tiny Fast, větší dosah. Stejné požadavky na firmware, uzel a TCXO |
| Long Slow | ~30 km | 0,18 kb/s | −20 dB | Zastaralé. Stále lze vybrat, ale může být odebráno v budoucí verzi firmwaru |
| Very Long Slow | ~40+ km | 0,09 kb/s | −20 dB | Zastaralé. Firmware 2.6.5 a novější ji už nepodporuje |

#### Výběr předvolby modemu

Předvolba modemu řídí základní kompromis mezi **dosahem** a **rychlostí přenosu**:

- **Pomalejší předvolby** používají větší rozprostření, takže signál lze dekódovat i při slabší úrovni (nižší limit SNR). To znamená větší dosah, ale méně bajtů za sekundu.
- **Rychlejší předvolby** přenášejí v každém vysílání více dat, ale vyžadují silnější signál k dekódování.

**Praktické rady:**

- **Městská síť (mnoho uzlů, krátké vzdálenosti):** použijte **Long Fast** (výchozí) nebo **Short Fast**. Vyšší rychlost znamená menší zahlcení vzduchu, když uzly sdílejí kanál.
- **Venkovská nebo řídká síť (málo uzlů, velké vzdálenosti):** použijte **Long Moderate**. Při velké vzdálenosti mezi uzly je důležitější dosah než rychlost.
- **Soulad s regulací EU 866/868 MHz:** použijte **Lite Fast**, **Lite Slow**, **Narrow Fast** nebo **Narrow Slow** — jsou optimalizované pro pásma SRD/868 MHz v EU s užšími šířkami pásma.
- **Pevné infrastrukturní spoje:** použijte **Short Turbo** nebo **Long Turbo** pro vyhrazené spoje bod-bod s dobrými anténami a přímou viditelností.
- **Smíšené prostředí:** zůstaňte u **Long Fast** — je to komunitní výchozí volba a zajišťuje kompatibilitu s ostatními ve vašem okolí.

Všechny uzly na stejném kanálu musí používat stejnou předvolbu modemu. Uzly s nesouhlasícími předvolbami spolu nemohou komunikovat, i když sdílejí stejnou frekvenci a šifrovací klíč.

Odhady dosahu v tabulce [Předvolby modemu](#předvolby-modemu) počítají s rovinatým terénem a skromnými anténami. Výhoda výšky (kopec, střecha) efektivní dosah výrazně zvyšuje. Dobře umístěný Směrovač s Long Fast může často překonat uzel na zemi s Long Slow.

## Nastavení displeje

Na **Nastavení → Konfigurace zařízení → Displej**. Ovládají **displej uzlu**, ne aplikace.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| 12hodinový čas | Zobrazí hodiny uzlu ve 12hodinovém formátu místo 24hodinového | Vypnuto |
| Vždy ukazovat na sever | Zobrazí se jen u uzlu s firmwarem starším než 2.7.1 nebo když je nastavení ještě zapnuté. Firmware 2.7.1 a novější ho ignoruje: styl kompasu se volí na uzlu, v jeho nabídce **Kompas** | Vypnuto |
| Tučný nadpis | Vykreslí text nadpisu obrazovky tučně | Vypnuto |
| Interval karuselu | Jak často uzel sám přejde na další obrazovku: **Nenastaveno** (nikdy), nebo 15 sekund až 15 minut | Nenastaveno |
| Orientace kompasu | Posun otočení kompasové růžice: **0°**, **90°**, **180°** nebo **270°**, každá s variantou **Obráceně** | 0° |
| Režim displeje | Rozložení obrazovky: **Výchozí rozložení pro displej 128x64**, **Optimalizováno pro dvoubarevné displeje**, **Obrácený horní pruh pro dvoubarevné displeje** nebo **Barevné displeje TFT** | Výchozí, nebo barevný u uzlů s barevným displejem |
| Jednotky na displeji | **Metrické** nebo **Imperiální** na displeji uzlu | Metrické |
| Otočit displej | Otočí displej pro obrácenou montáž | Vypnuto |
| Dlouhé názvy uzlů | Zobrazí na displeji uzlu celé názvy uzlů místo krátkých. Zobrazeno pro firmware 2.7.13 a novější | Vypnuto |
| Bubliny zpráv | Vykreslí zprávy na displeji uzlu jako bubliny. Zobrazeno pro firmware 2.7.19 a novější | Zapnuto u barevného displeje s šířkou 200 pixelů nebo více, jinak vypnuto |
| Typ OLED | Přepíše automatické rozpoznání OLED: **Rozpoznat automaticky**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** nebo **SH1107 otočený** | Rozpoznat automaticky |
| Displej zapnutý na | Jak dlouho displej svítí po stisku tlačítka nebo přijaté zprávě: 15 sekund až 1 hodina, nebo **Vždy zapnuto** | 10 minut |
| Probudit displej klepnutím nebo pohybem | Rozsvítí displej, když se uzel klepne nebo pohne. Vyžaduje akcelerometr | Vypnuto |

## Nastavení polohy

Na **Nastavení → Konfigurace zařízení → Poloha**. Tato nastavení určují, odkud uzel bere svou polohu, a jak často ji sdílí.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Interval vysílání | Nejdelší doba, po kterou uzel nevysílá svou polohu: **Nenastaveno**, nebo 1 minuta až 72 hodin | 1 hodina |
| Pevná poloha | Vysílá ručně zadané **zeměpisnou šířku**, **délku** a **nadmořskou výšku** místo živého GPS určení. **Nastavit z polohy tohoto zařízení** je vyplní podle telefonu nebo prohlížeče, ve kterém aplikace běží. Na Androidu, když aplikace nemá přístup k přesné poloze, o něj nejprve požádá a vy zvolíte přesnou nebo přibližnou. Tlačítko pro nastavení pevné polohy podle vaší polohy nyní funguje i na počítači. | Vypnuto |
| GPS Enable GPIO / GPS Receive GPIO / GPS Transmit GPIO | Pokročilé: piny, ke kterým je připojen doplňkový GPS modul. Skryto na deskách, jejichž výrobce GPS zapojil, pokud pin už nemá hodnotu | 0 |
| Režim GPS | **Zapnuto**, **Vypnuto** nebo **Není přítomno**. Skryto, dokud je zapnuta **Pevná poloha** | Závisí na hardwaru |
| Minimální vzdálenost | V metrech. Při zapnutém **Chytré určení polohy** je to, o kolik se musíte pohnout, než se vysílání uváží | 100 m |
| Minimální interval | Při zapnutém **Chytré určení polohy** nejkratší odstup mezi vysíláními, jakmile je splněna vzdálenost | 5 minut |
| Příznaky polohy | Skupina zaškrtávacích políček, které určují, jaká pole jedou spolu s polohou, například nadmořská výška, její vztažný bod a přesnost, počet viditelných satelitů a časová značka | **Nadmořská výška**, **Nadmořská výška je od hladiny moře**, **Rychlost vozidla**, **Směr vozidla**, **DOP**, **Počet satelitů** |
| Chytré určení polohy | Vysílání podle pohybu, nikoli jen podle času | Zapnuto |
| Interval aktualizace | Jak často uzel žádá své GPS o určení polohy. Skryto, dokud je zapnuta **Pevná poloha** | 2 minuty |

## Nastavení napájení

Na **Nastavení → Konfigurace zařízení → Napájení**. Tato nastavení vyvažují výdrž baterie a dostupnost.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Korekce ADC | Zapne ruční korekci měření napětí baterie | Vypnuto |
| Přepsání ADC | Samotný korekční faktor, zobrazený jen při zapnutém přepsání | — |
| Adresa I2C pro INA_2XX baterie | Adresa externího senzoru napájení řady INA, pokud je osazen | 0 |
| Minimální doba bdění | Nejkratší doba, po kterou uzel zůstane vzhůru po probuzení | 10 sekund |
| Úspora energie | Spí co nejvíce. U rolí Sledovač a Senzor to zahrnuje i rádio LoRa. Nehodí se pro uzel, který používáte s aplikací, ani pro uzel bez uživatelského tlačítka | Vypnuto |
| Vypnutí při výpadku napájení | Jak dlouho po odpojení externího napájení se uzel vypne. **Nenastaveno** to vypne a hodnoty pod 30 sekund se zvednou na 30 | Nenastaveno |
| Trvání hlubokého spánku | Jak dlouho trvá nejhlubší stav spánku | — |
| Doba čekání na Bluetooth | Jak dlouho čekat, než se k uzlu připojí telefon, než uzel usne | 1 minuta |

## Nastavení sítě

Na **Nastavení → Konfigurace zařízení → Síť**, u uzlů s Wi-Fi nebo Ethernetem. Když je uzel
připojen k síti, karta **Aktuální připojení:** nahoře ukazuje jeho **IP Wi-Fi:** nebo **IP Ethernetu:**.

> ⚠️ **Varování:** Zapnutí **WiFi povoleno** nebo **Ethernet povoleno** ukončí Bluetooth spojení mezi telefonem a uzlem. Poté se znovu připojte přes síť na obrazovce [Připojení](connections), nebo Wi-Fi vypněte znovu na displeji uzlu nebo přes USB. Uložení této obrazovky také vždy restartuje uzel.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Režim adresy | **DHCP**, nebo **Statická** s následujícími čtyřmi poli adresy | DHCP |
| Ethernet povoleno | Použít kabelové připojení. Zobrazí se jen u hardwaru, který má Ethernet | Vypnuto |
| IP / Brána / Maska podsítě / DNS | Statická adresa, zobrazená jen když je **Režim adresy** **Statická** | — |
| Server NTP | Server pro synchronizaci času | `meshtastic.pool.ntp.org` |
| Heslo | Heslo k síti. Objeví se, až když je zapnuto **WiFi povoleno** | — |
| Server Rsyslog | Vzdálený server pro logování | — |
| SSID | Název sítě, ke které se připojit. Objeví se, až když je zapnuto **WiFi povoleno**. **Vybrat Wi-Fi síť ze seznamu** ukáže sítě 2,4 GHz kolem telefonu nebo počítače (aktuální síť je nahoře, zámek označuje sítě s heslem). Po výběru sítě s heslem se otevře samostatné okno, které ho požádá, a po **Připojit** rádio dostane síť a heslo najednou a připojí se (stejně jako **Odeslat**); síť bez hesla se připojí hned. Aplikace nikdy nečte uložená hesla z telefonu. **Skenovat QR kód Wi-Fi** vyplní **SSID** i **Heslo** ze standardního QR kódu Wi-Fi; na Androidu totéž udělá přiložení telefonu k NFC štítku Wi-Fi, když je tato obrazovka otevřená, a aplikace nabídne otevření systémového nastavení, pokud je NFC vypnuté | — |
| Vysílání UDP | Sdílí provoz sítě mesh s ostatními uzly v místní síti | Vypnuto |
| WiFi povoleno | Připojí uzel k Wi-Fi | Vypnuto |

![Nastavení sítě se zadanou statickou adresou IPv4](../../assets/screenshots/settings_ipv4_field.png)

## Nastavení Bluetooth

Na **Nastavení → Konfigurace zařízení → Bluetooth**, u uzlů s Bluetooth.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Bluetooth povoleno | Zapne nebo vypne Bluetooth uzlu | Zapnuto, kromě některých uzlů s barevným displejem |
| Pevný PIN | PIN kód pro párování, používá se s **Pevný PIN**. Musí mít šest číslic od 100000 do 999999, takže nula na začátku není povolena. Pole zčervená a **Uložit** zůstane neaktivní, když jste PIN upravili na neplatný, nebo když je **Režim párování** **Pevný PIN** a PIN je neplatný | 123456 |
| Režim párování | **Náhodný PIN**, **Pevný PIN** nebo **Bez PINu (stačí spárovat)** | **Náhodný PIN** u uzlů s displejem, **Pevný PIN** u uzlů bez něj |

## Nastavení zabezpečení

Na **Nastavení → Zabezpečení**. Obrazovka je rozdělena do karet: **Pravost paketů**, **Klíč pro přímé zprávy** (pár klíčů vašeho uzlu), **Klíče správce**, **Protokoly** a **Správa**.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Klíč správce | Veřejné klíče, které smějí tento uzel vzdáleně spravovat, až tři | Žádný |
| Záložní klíče | Uloží na tomto telefonu šifrovanou zálohu klíčů uzlu. Jen pro váš vlastní uzel a ne v desktopové aplikaci | — |
| Ladicí protokoly | Vypisuje živé ladicí protokoly po sériové lince a umožňuje zobrazit a exportovat protokoly uzlu s odstraněnou polohou přes Bluetooth | Vypnuto |
| Smazat zálohu klíčů | Odstraní uloženou zálohu klíčů z tohoto telefonu | — |
| Spravované zařízení | Zamkne celý seznam Konfigurace, nejen kanály — každé nastavení uzlu se stane jen pro čtení a cokoli změnit může jen správce. Lze zvolit, až když **Klíč správce** obsahuje 32bajtový klíč, a uložení bez 32bajtového klíče správce ho vypne. Aplikace kontroluje jen délku, takže před zapnutím ověřte, že správcovské zařízení má odpovídající soukromý klíč. Pokud přijdete o všechny klíče správce, jediná obnova je smazat uzel pomocí [Web Flasheru](https://flasher.meshtastic.org) | Vypnuto |
| Soukromý klíč | Soukromý klíč vašeho uzlu (zacházejte s ním opatrně). Při prohlížení jiného uzlu přes vzdálenou správu je zakryt, protože ho firmware neposílá | Vygenerováno uzlem |
| Úroveň ochrany | Jak se zachází s nepodepsanými pakety: **Přísná — vyžadovat ověření**, **Vyvážená — dávat přednost ověřeným**, nebo **Kompatibilní — přijímat nepodepsané**. Vyžaduje firmware, který podporuje podepisování paketů; **Přísná** žádá o potvrzení | Kompatibilní |
| Veřejný klíč | Veřejný klíč vašeho uzlu (jen pro čtení) | Odvozeno od soukromého klíče |
| Znovu vygenerovat soukromý klíč | Vytvoří nový pár klíčů pro tento uzel, po potvrzení. Každý partner, který znal váš starý klíč, se musí naučit nový | — |
| Obnovit klíče | Zapíše zálohované klíče zpět do uzlu (dostupné, až když existuje záloha) | — |
| Sériová konzole | Sériová konzole přes Stream API | Zapnuto |

### Režim uzamčení

Uzamčení zašifruje úložiště zařízení a pro každé připojení vyžaduje heslo. Potřebuje firmware, který ho
podporuje; jinak se řádek nezobrazí.

> ⚠️ **Varování:** Heslo nejde obnovit. Jeho ztráta znamená smazat zařízení, aby ho bylo možné znovu použít,
> a tím se zničí jeho klíče, kanály a nastavení.

Při zapnutí se nastavuje a potvrzuje heslo a potvrzuje se, že **zamyká ladicí port (SWD) na hardwaru,
kde se uzamčení projeví**. Tuto část nelze z aplikace vrátit zpět. Pozdější vypnutí uzamčení
dešifruje úložiště a restartuje zařízení, ale port zůstane zamčený. Jeho znovuotevření vyžaduje úplné
smazání čipu pomocí ladicí sondy, což zničí vše na zařízení.

Kromě hesla nastavíte limity, které relaci ukončí automaticky:

| Pole | Co dělá |
|---|---|
| Zbývající starty | Kolik startů zařízení odolá odemčený stav. Začíná na 50 |
| Hodin do vypršení | Doba platnosti odemčeného stavu podle hodin |
| Limit relace (minuty) | Limit odemčeného stavu na jeden start podle doby běhu. 0, výchozí, znamená bez limitu |

Jakmile je režim aktivní, řádek ukazuje *Aktivní — úložiště zašifrováno, toto připojení ověřeno*, když je
odemčeno, nebo *Aktivní — zadejte heslo pro odemčení tohoto připojení*, když není. **Zamknout nyní**
ukončí aktuální relaci okamžitě. Opakovaná špatná hesla jsou omezena s prodlevou, než je můžete
zkusit znovu.

## Související témata

- [Nastavení — moduly a správa](settings-module-admin) — volitelné moduly funkcí a správa zařízení
- [Měřič signálu](signal-meter) — jak předvolby modemu ovlivňují prahy kvality signálu
- [Nastavení LoRa](https://meshtastic.org/docs/configuration/radio/lora) — podrobný přehled nastavení LoRa na meshtastic.org
- [Počáteční nastavení](https://meshtastic.org/docs/getting-started/initial-config) — průvodce nastavením oblasti na meshtastic.org
