---
title: Uzly
parent: Průvodce uživatele
nav_order: 4
last_updated: 2026-12-22
description: Procházejte, filtrujte a řaďte uzly mesh — zobrazte podrobnosti, kvalitu signálu, role a rychlé akce.
aliases:
  - node-list
  - mesh-nodes
  - peers
  - hop-histogram
  - remote-shell
  - terminal
---

# Uzly

Obrazovka Uzly zobrazuje každý uzel viditelný ve vaší mesh síti.

## Seznam uzlů

Seznam uzlů zobrazuje každý uzel, o kterém váš uzel něco zjistil, včetně:
- **Název uzlu** — dlouhý název uzlu nebo zobrazovaný název, který jste mu dali (viz [Zobrazované názvy](#zobrazované-názvy))
- **Krátký název** — 4znakový identifikátor
- **Kvalita signálu** — SNR, RSSI a slovní hodnocení, zobrazené jen u uzlů, které váš uzel slyšel přímo. V rozložení Úplné se u uzlu, do kterého se dostanete přes převaděč, místo toho ukazuje počet skoků; uzel slyšený jen přes MQTT neukazuje nic z toho
- **Naposledy slyšen** — čas od poslední komunikace
- **Vzdálenost** — odhadovaná vzdálenost (pokud se sdílí poloha)
- **Nadmořská výška** — výška z poslední polohy uzlu, zobrazuje se jen tehdy, když ji poloha obsahuje
- **Baterie** — úroveň baterie vzdáleného uzlu (pokud je telemetrie zapnutá)

### Co seznam zobrazuje

Seznam má dvě hustoty, nastavují se v **Nastavení → Rozložení uzlů**. **Úplné** zobrazí každé pole, které uzel nahlásil, a skryje ta, která nenahlásil. **Kompaktní** se vejde na obrazovku s více uzly a pole si vyberete sami — **Napájení**, **Čas posledního slyšení**, **Relativní čas posledního slyšení**, **Vzdálenost a směr**, **Skoky pryč**, **Signál (jen přímé)**, **Kanál** a **Zařízení a role**. Přepínač **Metriky prostředí** platí pro obě hustoty. Náhled nad přepínači ukazuje výsledek dřív, než z obrazovky odejdete.

### Doplňková data pod uzlem

Dodatečný řádek pod každým uzlem má tři části, zapínají se v **Nastavení → Rozložení uzlů**:

- **Metriky prostředí** — napětí a proud ze senzoru (z paketu telemetrie prostředí nebo napájení; napětí vedle procenta baterie se neopakuje) nahoře a pod nimi všechny meteorologické senzory (teplota, vlhkost, tlak, vítr, déšť, světlo, UV a další). Zabere tolik řádků, kolik je potřeba.
- **Další statistiky → Éter** — s krátkými popisky (bez nich, když je zapnuto „Jen ikony“). Uzel s počtem skoků je zobrazuje jen jako ikony, vpravo na řádku „Skoky“, bez extra řádku: využití kanálu a čas vysílání (u uzlů jiných než váš, protože ten ukazuje výš) a šumová hladina (s korekcí LNA, pokud je nastavena).
- **Další statistiky → Pakety** — samostatný řádek na pravém okraji: TX, RX, B (chybné), D (duplicitní) a Przek. (přeposláno).
- **Další statistiky → Hardware** — samostatný řádek na pravém okraji: CPU, využitá paměť (RAM), flash a PSRAM a síla Wi-Fi signálu uzlu.

Všechny tři možnosti statistik jsou ve výchozím nastavení zapnuté. Zobrazují se jen nejnovější data z paketů uzlu, bez historie a bez živých měření; pokud poslední paket hodnotu neobsahoval, vezme se z dřívějšího. Pole, která uzel neposílá, se skryjí.

Zobrazení: **Stránky** (vždy jedna stránka; stránky se mění samy a přejetí prstem doleva nebo doprava je změní ručně a na chvíli pozastaví automatickou změnu) nebo **Vše najednou**. Přepínač **Jen ikony (bez popisků)** funguje nezávisle na rozložení a také odstraňuje popisky skoků a kanálu z karty uzlu (v úplném rozložení); tlačítko (i) vedle něj vysvětluje ikony. Náhled v nastavení odráží všechny přepínače najednou.

### Indikátory stavu uzlu

| Indikátor | Význam |
|-------|---------|
| Zelený čas posledního slyšení | Uzel byl slyšen během posledních 2 hodin |
| Obyčejný čas posledního slyšení | Uzel nebyl slyšen déle než 2 hodiny |
| Oranžový čas posledního slyšení s přeškrtnutou ikonou signálu | Uzel nebyl slyšen od změny LoRa nastavení vašeho uzlu, takže odsud není dosažitelný |
| Přeškrtnutý název | Uzel, který jste ignorovali |
| ⭐ Oblíbený | Uzel, který jste označili jako oblíbený. |

Samostatná úroveň „pryč“ neexistuje, ale oranžový stav nedosažitelnosti má přednost před zeleným:
uzel může být online a přitom být s vaším aktuálním nastavením nedosažitelný. Uzly známé jen přes MQTT
se nikdy nezobrazují jako nedosažitelné. Oranžový stav vyžaduje, aby váš uzel běžel na firmwaru 2.8.1
nebo novějším, první verzi, která hlásí, které uzly slyšela na svém aktuálním LoRa nastavení.

### Barvy baterie v seznamu

Úroveň baterie v seznamu uzlů je obarvená, abyste na první pohled viděli stav napájení. Barvy jsou stejné jako všude jinde v aplikaci:

| Barva | Úroveň baterie | Význam |
|-------|---------------|---------|
| Zlatá | 50 % a výše (a externí napájení) | Dobré |
| Červená | 20 % až 49 % | Slabé: je čas myslet na nabíjení |
| Fialová | pod 20 % | Nízké: uzel může brzy vypadnout ze sítě |

Uzel na externím napájení (adaptér, solární panel) se zobrazuje jako plně nabitý.

### Stav sítě a barvy

Obrazovka **Stav sítě** ukazuje, jak si všechny uzly vedou najednou. Nahoře je kruh s podílem uzlů v dobrém stavu, počtem uzlů v každém stavu a počtem uzlů online. Každá záložka (Napájení, Signál, Éter, Prostředí, Zdroje, Provoz, Sousedé) má ikonu v barvě nejhoršího uzlu na této záložce.

| Barva | Význam |
|-------|---------|
| Zlatá | Dobré |
| Červená | Slabé |
| Fialová | Špatné |
| Bílá (na světlém motivu černá) | Velmi špatné |
| Šedá | Není dost dat k hodnocení |

Hranice na každé záložce:

- **Napájení**: dobré: 50 % nebo více, nebo externí napájení; slabé: 20–49 %; špatné: 5–19 %; velmi špatné: pod 5 %.
- **Signál**: barva uzlu vychází z jeho šumového prahu (noise floor), po korekci LNA, je-li nastavena: dobré pod -100 dBm; slabé od -100 do -90 dBm; špatné od -90 do -80 dBm; velmi špatné od -80 dBm výš. Velké číslo v seznamu je právě tento šumový práh. SNR (v grafech, v souhrnu a v přehledu) se hodnotí stejně jako v seznamu uzlů, podle presetu a nastavení rádia, viz [Jak funguje měřič signálu MT_SW](signal-meter).
- **Éter** (využití kanálu): dobré: pod 15 %; slabé: 15–25 %; špatné: 25–40 %; velmi špatné: 40 % a více.
- **Sousedé**: dobré: 3 nebo více; slabé: 2; špatné: 1; velmi špatné: 0.
- **Prostředí, Zdroje, Provoz**: bez barevného hodnocení; karta ukazuje, kolik uzlů hlásí data.

Tlačítko **Jen problémy** ponechá jen uzly hodnocené jako špatné nebo velmi špatné. Tlačítko (i) v horní liště připomene tyto barvy a hranice pro vybranou záložku.

Klepnutím na uzel otevřete jeho podrobnosti. Tam uvidíte stejná data čtyřmi způsoby: **Čára** (s barevnými pásmy), **Ukazatel**, **Sloupce** a **Teplotní mapa**; u baterie, SNR a využití kanálu navíc pásek **Čas v jednotlivých stavech**. Ikona **Souhrn** v horní liště otevře celkový přehled sítě s grafy; můžete ho sdílet nebo uložit jako PDF, HTML stránku, Markdown, text nebo CSV.

### Role uzlů

Uzly lze nastavit na různé role, které ovlivňují jejich chování v mesh síti:

| Role | Popis |
|------|-------------|
| Client | Běžný koncový uzel |
| Client Base | Provoz od oblíbených uzlů považuje za prioritu Router Late; veškerý ostatní provoz jako Client |
| Client Mute | Přijímá, ale nepřeposílá |
| Client Hidden | Jako Client Mute, navíc se skrývá v seznamu uzlů |
| Router | Upřednostňuje předávání zpráv; zůstává vzhůru, aby přeposílal |
| Router Late | Infrastrukturní uzel, který vysílá znovu jednou, ale až po všech ostatních režimech (poskytuje doplňkové pokrytí) |
| ~~Router Client~~ | ⚠️ **Zastaralé** (odstraněno ve firmwaru 2.3.15) — už nelze vybrat; použijte Router nebo Client |
| ~~Repeater~~ | ⚠️ **Zastaralé** (odstraněno ve firmwaru 2.7.11) — už nelze vybrat; použijte Router |
| Tracker | Optimalizovaný pro hlášení polohy v pravidelných intervalech |
| Sensor | Optimalizovaný pro hlášení telemetrie |
| TAK | Spolupracuje se systémy TAK (odesílá a přijímá CoT) |
| TAK Tracker | Jen hlášení polohy pro TAK |
| Lost and Found | Posílá svou polohu na výchozí kanál jako textovou zprávu v pravidelných intervalech, aby pomohl najít ztracený uzel |

### Výběr role

Většina uživatelů má ponechat výchozí roli **Client**. Zvažte jinou roli, když:

- **Router** — máte uzel na pevném, vyvýšeném místě se spolehlivým napájením (střecha, kopec). Routery zůstávají stále zapnuté, přeposílají zprávy ostatním a jsou zásadní pro rozšíření pokrytí mesh sítě. Router nepoužívejte na ručních uzlech na baterie.
- **Router Late** — infrastrukturní uzel, který vždy vysílá pakety znovu jednou, ale až poté, co dostanou šanci všechny ostatní směrovací režimy. Poskytuje doplňkové pokrytí místních skupin bez konkurence s hlavními routery.
- **Client Base** — provoz od oblíbených uzlů a k nim zpracovává s prioritou Router Late (aby tyto zprávy dostaly extra přeposlání), vše ostatní řeší jako běžný Client.
- **Client Mute** — chcete přijímat provoz mesh, ale nechcete na přeposílání přispívat. Hodí se pro uzly jen na sledování nebo ke snížení přetížení v hustých oblastech.
- **Tracker** — bezobslužný uzel, jehož jediným účelem je vysílat GPS polohu (například vozidlo, zvíře nebo majetek). Mezi vysíláním spí, aby šetřil baterii.
- **Sensor** — bezobslužný uzel hlásící údaje prostředí (teplota, vlhkost, kvalita vzduchu). Podobný profil napájení jako Tracker.
- **TAK / TAK Tracker** — potřebné jen při spolupráci s ATAK/WinTAK. Podrobnosti viz [Integrace TAK](tak).

> 💡 **Tip:** Mesh funguje nejlépe, když je většina uzlů **Client** nebo **Router**. Příliš mnoho uzlů Client Mute snižuje odolnost mesh sítě; příliš mnoho routerů v husté oblasti může způsobit přetížení. Praktické pravidlo: jeden Router na 5–10 Clientů ve vašem okolí.

### Bezpečnostní indikátory

Každý uzel má u svého jména v seznamu uzlů jednu bezpečnostní ikonu. Klepnutím na ni si přečtete, co znamená, a v tom dialogu zvolte **Zobrazit všechny významy** pro úplnou legendu. Obrazovka s podrobnostmi ukazuje stejný stav slovy, jako řádek **Zabezpečení**, který otevře stejný dialog.

| Ikona | Význam | Zobrazeno u |
|------|-----------|-----------|
| Osoba se štítem a fajfkou (zeleně) | **Ověřený kontakt** — ověřili jste klíč tohoto uzlu osobně výměnou QR kódů kontaktů, takže jeho identita je potvrzena. Nejsilnější důvěra v seznamu. Váš připojený uzel ji má také | Libovolná verze firmwaru |
| Ikona uzlů se štítem a fajfkou (zeleně) | **Podepsaný uzel** — uzel podepisuje svá vysílání svým identitním klíčem, takže jeho identita je v čase konzistentní, ale nejste ji ověřili osobně. Na firmwaru 2.8 se ikona zobrazí jen podle verze, ještě před slyšením jakéhokoli podepsaného vysílání | Firmware 2.8 nebo novější a každý uzel, jehož podepsané vysílání váš uzel ověřil |
| 🔒 Zavřený zámek (zeleně) | **Šifrování veřejným klíčem**: veřejný klíč je uložen a shoduje se, takže přímé zprávy tomuto uzlu jsou šifrované, pokud váš vlastní uzel není licencovaný | Firmware před 2.8 nebo bez nahlášené verze |
| 🔓 Otevřený zámek (žlutě) | **Žádný veřejný klíč**: pro tento uzel nebyl přijat žádný veřejný klíč, takže mu nelze posílat přímé zprávy, pokud váš vlastní uzel není licencovaný. Na stránce podrobností uzlu použijte **Vyžádat uživatelské info**, aby ho poslal | Firmware před 2.8 nebo bez nahlášené verze |
| Přeškrtnutý klíč (červeně) | **Neshoda veřejného klíče** — po uloženém klíči dorazil pro tento uzel jiný klíč. Před důvěrou prověřte | Libovolná verze firmwaru |

Každý uzel na firmwaru 2.8 nebo novějším podepisuje svá vysílání, takže na tom firmwaru je základem podepsaný stav a zámky se nezobrazují.

Přímé zprávy používají šifrování veřejným klíčem, takže váš uzel potřebuje veřejný klíč druhého uzlu, než jej může poslat. Odeslání odmítne a nepřejde na šifrování kanálem. Licencovaný (Ham) uzel klíč nepotřebuje: nešifruje nikdy, takže jeho přímé zprávy odcházejí nešifrované a přijímá je jen licencovaný uzel. Klíče přicházejí v informacích o uzlu, proto se otevřený zámek obvykle sám vyřeší, jakmile se od uzlu řádně něco přijme.

Neshoda nikdy nenahradí klíč, který již máte. Aplikace si ponechá první klíč, který zaznamenala, a nový odmítne, stejně jako firmware. Cizí nebo nepřátelské informace o uzlu tak nemohou tiše rozbít šifrované zprávy s kontaktem. Stránka uzlu ukazuje oba klíče, **Uložený veřejný klíč** a **Nový veřejný klíč**; dlouhým stiskem kteréhokoli z nich ho zkopírujete.

Na firmwaru 2.8 se číslo uzlu odvozuje z veřejného klíče, ale klíč, který dává zvolené číslo, je snadno vygenerovatelný, takže shodné číslo nic nedokazuje. Když oba klíče dávají číslo uzlu, varování to řekne.

Oba klíče porovnejte s vlastníkem, než komukoli z nich věříte. Teprve až vlastník potvrdí nový klíč, například po resetu uzlu na firmwaru starším než 2.8, stiskněte uzel dlouze, když jste připojeni k rádiu, zvolte **Odstranit** a nechte oba uzly znovu vyměnit klíče. Kdybyste to udělali dřív, váš uzel by důvěřoval tomu klíči, který uslyší jako první, a ten nemusí být klíč vlastníka.

## Rychlé akce

Ze seznamu uzlů můžete:
- **Klepnout** na uzel a zobrazit jeho stránku s podrobnostmi
- **Dlouze stisknout** pro rychlé akce:
  - **Zpráva**, otevře přímou zprávu
  - **Nastavit zobrazovaný název**, dá uzlu [místní název](#zobrazované-názvy)
  - **Přidat k oblíbeným** nebo **Odebrat z oblíbených**
  - **Ztlumit oznámení** nebo **Zrušit ztlumení**, zobrazí se jen tehdy, když váš uzel nahlásil firmware 2.7.18 nebo novější
  - **Trasování trasy**, zobrazí se jako **Trasování trasy za** *N* **s** a po každém požadavku na trasování zůstane 10 sekund neaktivní
  - **Otevřít kompas**, pro uzel s polohou
  - **Otevřít mesh pohled**, pro uzel s polohou v telefonu, který podporuje [AR mesh pohled](map-and-waypoints#zobrazení-ar-mesh)
  - **Ignorovat** nebo **Odebrat z ignorovaných**
  - **Odebrat**

Zatímco je uzel ignorován, jsou zablokované akce oblíbené, zpráva, trasování trasy a odebrání.

Dlouhý stisk **vlastního uzlu** místo toho nabídne jeho vlastní nabídku jen s těmito akcemi, každá se zobrazí jen tehdy, když je uzel připojen:

- **Aktualizovat stav** otevře obrazovku Nastavení uživatele s kurzorem už ve poli Stavová zpráva. Vyžaduje firmware 2.7.20 nebo novější se zahrnutým modulem Stavová zpráva. Samotné pole najdete v [Nastavení — Rádio a uživatel](settings-radio-user).
- **Upravit jméno** otevře [Nastavení — Rádio a uživatel](settings-radio-user), kde změníte jméno, které váš uzel vysílá všem.
- **Sdílet kontakt** otevře [dialog kontaktu](#sdílení-kontaktu), na firmwaru 2.6.8 nebo novějším.

## Sdílení kontaktu

Na obrazovce podrobností uzlu klepněte na **Sdílet kontakt**, čímž vytvoříte odkaz a QR kód pro tento uzel. Z téhož dialogu tlačítko **Sdílet odkaz** otevře sdílecí nabídku Androidu s QR kódem jako obrázkem, aby ho člověk, kterému ho pošlete, mohl naskenovat z jiné obrazovky (na počítači **Uložit QR kód** uloží kód jako PNG). **Zapsat na NFC štítek** ho uloží na zapisovatelný NFC štítek a **Kopírovat** ho vloží do schránky. Dokud je tento dialog otevřený a před vámi, telefon nabízí stejný odkaz i jakékoli NFC čtečce, takže si kontakt může někdo vzít tak, že přiloží svůj telefon k vašemu, bez jakéhokoli štítku.

Sdílení vlastního kontaktu tímto způsobem ho označí jako ověřený osobně, takže kdo ho naimportuje, uvidí ikonu **Ověřený kontakt** místo ikony podepsaného uzlu. Předávání cizího kontaktu předá jen to, co vaše aplikace o tomto uzlu už zaznamenala.

### Tisk jmenovky

V telefonu s Androidem a Bluetooth vytiskne **Tisk štítku** ve stejném dialogu kontakt jako jmenovku na štítkové tiskárně Niimbot D110 s 12mm vykrajovanými štítky nebo na Niimbot B1 s 50mm širokými vykrajovanými štítky. Jmenovka nese QR kód kontaktu, jeho krátký a dlouhý název a jeho ID uzlu. Na D110 sedí krátký název, který je jediným emoji, vpravo jako špendlík a dlouhý název se stane velkým řádkem.

Náhled tisku ukazuje štítek tak, jak se vytiskne. Zvolte **Délka štítku**, aby odpovídala roli: 30 mm nebo 40 mm na D110, kde 40mm štítek přidá záhlaví, a 30 mm, 50 mm kulatý nebo 80 mm na B1. B1 tiskne kartu s pásem záhlaví nahoře, vlevo jména a ID uzlu, vpravo QR kód; 80mm karta je stejná, jen větší. Kulatý štítek má pás nahoře, krátký název nad QR kódem a dlouhý název a ID uzlu pod ním. Náhled rozloží štítek pro D110, dokud není připojena B1, a od té doby pro tiskárnu použitou naposledy. Zapněte tiskárnu, zavřete aplikaci Niimbot, pokud je otevřená, a klepněte na tiskárnu, až se objeví pod **Tiskárna**, pak klepněte na **Tisk**. Aplikace si pamatuje délku a tiskárnu a při příštím zapnutí tiskárny a otevřeném náhledu se k ní znovu připojí. Tiskárna má vlastní Bluetooth spojení, takže váš uzel zůstane připojen.

Dlouhý název, který by QR kód udělal příliš hustý na to, aby šel naskenovat, se zkrátí jen uvnitř kódu, ne na štítku. Název, který se na štítek nevejde, se ukončí třemi tečkami (…). Když tiskárna přestane, náhled řekne proč, například otevřený kryt nebo žádné štítky.

Chcete-li přidat cizí kontakt, použijte tlačítko importu v seznamu uzlů a zvolte **Naskenovat QR kód sdíleného kontaktu**, **Načíst sdílený kontakt přes NFC** nebo **Zadat URL sdíleného kontaktu**. Aplikace vás požádá o potvrzení **Importovat sdílený kontakt?** a upozorní vás, pokud je kontakt už váš.

## Zobrazované názvy

Libovolnému uzlu můžete dát místní zobrazovaný název, který nahradí jeho dlouhý název v seznamu uzlů, v podrobnostech uzlu, ve zprávách, oznámeních, mapách a v widgetu sledování uzlů. Nastavíte ho v dlouhé nabídce uzlu (**Nastavit zobrazovaný název**) nebo na kartě **Zobrazovaný název** v podrobnostech uzlu. Uložení prázdného názvu ho zruší. Názvy jsou omezené na 36 bajtů UTF-8, stejně jako v aplikaci Apple.

Avatar vždy ukazuje krátký název, který uzel vysílá. Když je nastaven zobrazovaný název, podrobnosti uzlu ukazují dlouhý název vysílaný uzlem v řádku **Dlouhý název** pod jménem, takže skutečný název zůstává čitelný.

Zobrazované názvy se ukládají jen v tomto zařízení. Nikdy se neposílají přes mesh ani nepředávají jiné aplikaci, takže QR kódy, sdílení kontaktů, otevření polohy v mapové aplikaci i exporty zpráv, databáze uzlů a GPX používají skutečný název uzlu. Zálohy aplikace zobrazované názvy obsahují stejně jako poznámky. Odebráním uzlu se odstraní i jeho zobrazovaný název.

Také váš vlastní uzel může mít zobrazovaný název, z karty **Zobrazovaný název**. Položka **Upravit jméno** v dlouhé nabídce vlastního uzlu dělá něco jiného: mění název, který váš uzel vysílá všem.

## Filtrování a řazení

### Hledání textu

Do pole **Filtr** napište text a filtrujte uzly podle dlouhého názvu, krátkého názvu, ID uzlu (v hex nebo v desítkové soustavě) nebo stavové zprávy. Seznam se aktualizuje při psaní a řádek nad polem počítá uzly online, zobrazené a celkem.

### Přepínače filtrů

Tlačítko řazení na konci vyhledávacího pole otevře nabídku s možnostmi řazení pod **Seřadit podle** a těmito přepínači pod **Filtrovat podle**.

| Filtr | Popis |
|--------|-------------|
| **Skrýt offline uzly** | Zobrazí jen uzly slyšené během posledních 2 hodin |
| **Zobrazit jen přímé uzly** | Zobrazí jen uzly, které váš uzel slyšel přímo přes LoRa, bez převaděče mezi nimi. Uzly slyšené přes MQTT se vynechají |
| **Zahrnout neznámé** | Zobrazí uzly, které ještě neposlaly informace o uživateli. **Ve výchozím stavu zapnuto**, takže uzel slyšený dřív, než přišly jeho informace, zůstane vidět; tyto uzly mají štítek označující neúplnost a nelze jim posílat přímé zprávy, dokud jejich informace o uživateli nepřinesou veřejný klíč, pokud váš vlastní uzel není licencovaný. Pak zprávu přijme jen licencovaný uzel |
| **Vyloučit infrastrukturu** | Skryje uzly s rolí infrastruktury (Router, Router Late, Client Base a zastaralé uzly Repeater) a jakýkoli uzel, kterému nelze poslat zprávu, bez ohledu na roli |
| **Vyloučit MQTT** | Skryje uzly slyšené jen přes internetový most MQTT |
| **Skrýt neslyšené uzly** | Skryje uzly, které váš vlastní uzel neslyšel od změny LoRa nastavení. Ve výchozím stavu vypnuto a nedělá nic, pokud váš uzel nemá firmware 2.8.1 nebo novější |
| **Jen podepsané** | Zobrazí jen uzly, jejichž podepsaná vysílání váš uzel skutečně slyšel a ověřil. Přísnější než ikona: uzel na verzi 2.8 se ukazuje jako podepsaný podle verze firmwaru ještě před příchodem jakéhokoli podepsaného vysílání, a kontakt ověřený osobně na starším firmwaru podepsaný vůbec není |
| **Jen šifrované** | Zobrazí uzly s odpovídajícím veřejným klíčem v paměti, tedy klíčem, který potřebuje šifrovaná přímá zpráva. Uzel s neshodou klíče je vyřazen |
| **Zobrazit jen ignorované uzly** | Nahradí seznam uzly, které jste ignorovali. Zatímco je to zapnuté, každý jiný uzel je skrytý a nahoře v seznamu se objeví pruh, který vás vrátí zpět |

### Uzly neslyšené na vašem aktuálním nastavení

Když se změní LoRa nastavení vašeho uzlu — jiná předvolba, oblast nebo frekvenční slot — zůstanou uzly
slyšené za starého nastavení v seznamu, ale už je nelze dosáhnout. Na firmwaru 2.8.1 nebo novějším je
aplikace označí oranžovým časem posledního slyšení a přeškrtnutou ikonou signálu a nahoře v seznamu
zobrazí pruh: **N uzlů neslyšeno na vašem aktuálním LoRa nastavení**. Počet nezahrnuje vaše oblíbené,
váš vlastní uzel ani uzly slyšené jen přes MQTT.

Pruh nabízí dvě akce:

- **Ponechat** pruh zavře a nechá každý uzel na místě. Aplikace si volbu pamatuje u každého z těchto uzlů,
  takže pruh se vrátí jen pro uzly, které jste neponechali. Ponechaný uzel, který váš uzel znovu uslyší,
  se zapomene a po dalších změnách nastavení se počítá znovu.
- **Odebrat** požádá o potvrzení a pak smaže každý uzel, který pruh počítal.

**Odebrat** je hromadné smazání a nelze ho vrátit, takže použijte **Ponechat**, pokud počítáte
s návratem ke starému nastavení. Odebrané uzly se znovu objeví, pokud je váš uzel znovu uslyší.

Filtr **Skrýt neslyšené uzly** skryje stejné uzly, ale nic nesmaže.

### Možnosti řazení

| Řazení | Popis |
|------|-------------|
| **Naposledy slyšené** | Nejdříve uzly slyšené naposledy |
| **A–Z** | Podle dlouhého názvu uzlu |
| **Vzdálenost** | Nejbližší uzly první (vyžaduje sdílení polohy) |
| **Skoky pryč** | Nejdříve nejmenší počet přeposlání |
| **Kanál** | Seskupeno podle indexu kanálu |
| **přes MQTT** | Seskupeno podle MQTT a přímého slyšení |
| **přes oblíbené** (výchozí) | Nejdříve oblíbené uzly, potom zbytek |

## Počet uzlů podle skoků

Klepněte na ikonu sloupcového grafu skoků v horní liště seznamu uzlů a otevřete **Uzly podle skoků**, sloupcový graf toho, kolik uzlů je v jaké vzdálenosti přeposlání (0 = přímo, 1 = jeden převaděč daleko, a tak dál). Graf můžete filtrovat na okno posledního slyšení — **Vše**, **1 hodina**, **8 hodin** nebo **24 h** — a porovnat poslední hodinu s delším obdobím a zjistit, jak je vaše místní mesh zaneprázdněná a rozprostřená.

## Podrobnosti uzlu

Klepnutím na uzel otevřete podrobný náhled. Úplné údaje o metrikách a telemetrii najdete v [Metriky uzlu](node-metrics).

Kvalita signálu se hodnotí podle vašeho předvolby modemu. Stejné SNR může být na předvolbě dlouhého dosahu dobré a na rychlejší špatné. Barvy SNR v trasování trasy a v informacích o sousedech používají také tuto předvolbu. Text RSSI má vlastní barvy síly; ovlivní hodnocení kvality jen tehdy, když je k dispozici i údaj o šumové hladině.

Karta Podrobnosti obsahuje krátký název uzlu, roli, stavovou zprávu, ID, čas posledního slyšení, počet skoků, dobu provozu, SNR a RSSI, přenosový kanál, po kterém byl naposledy slyšen, jeho stav **Zabezpečení** a veřejný klíč:

![Sekce podrobností uzlu](../../assets/screenshots/nodes_detail_section.png)

Vložené indikátory stavu ukazují klíčové metriky na první pohled:

| Indikátor | Snímek obrazovky |
|-----------|------------|
| Kvalita signálu | ![Signál](../../assets/screenshots/nodes_signal_info.png) |
| Úroveň baterie | ![Baterie](../../assets/screenshots/nodes_battery_info.png) |
| Počet skoků | ![Skoky](../../assets/screenshots/nodes_hops_info.png) |
| Naposledy slyšen | ![Naposledy slyšen](../../assets/screenshots/nodes_last_heard.png) |
| Vzdálenost | ![Vzdálenost](../../assets/screenshots/nodes_distance_info.png) |

### Stav podpory hardwaru

Když je hardware uzlu rozpoznán, náhled podrobností pojmenuje zařízení a označí jeho stav podpory, převzatý z registru zařízení původního projektu, ne z aplikace:

| Značka | Význam |
| --- | --- |
| Rozeta (zeleně) | **Podporováno** — hardware, který původní projekt aktivně podporuje |
| Klíč (světle modře) | **Hardware nezávislého výrobce** — postaveno a otestováno nezávislým výrobcem, zobrazuje se jako vlastní stupeň, ať už ho projekt povýšil, nebo ne |
| Neověřeno (červeně) | **Podporováno komunitou** — hardware, který projekt aktivně nepodporuje, včetně starých desek |

Štítek vždy doprovází značku, takže stav není předáván jen barvou.

### 3D model zařízení

Když má webový flashovací nástroj Meshtastic 3D model hardwaru uzlu, obrázek zařízení na obrazovce podrobností nese odznak 3D. Klepnutím ho otevřete na celou obrazovku, kde tažením model otáčíte. V sestavách z Google Play je tlačítko **Zobrazit ve vašem prostoru** umístí na skutečný povrch ve skutečné velikosti přes ARCore, a na Androidu 10 a novějším uloží tlačítko spouště pohled do složky Pictures/MT_SW. Sestavy FOSS a pro počítač zobrazí model bez AR pohledu.

Modelem lze otáčet také v prohlížeči a na iPhonu a iPadu, rovněž bez AR zobrazení.

Tlačítko banánu (**Banán pro měřítko**) postaví banán ve skutečné velikosti vedle zařízení, v prohlížeči modelu i v AR pohledu. Banán je vysoký 185 mm (7,3 palce), takže ukazuje, jak velké zařízení je. Při každém otevření modelu je vypnutý.

### Odkazy na zařízení („Chci jedno“)

Když je hardware uzlu rozpoznán, náhled podrobností zobrazuje sbalitelnou sekci **„Chci jedno“** s odkazy, kde si zařízení koupit nebo se o něm dozvědět víc: stránka produktu u prodejce, varianty produktu a regionální nabídky na tržištích (například AliExpress, Amazon a podporovaní prodejci), filtrované podle vaší země. Každý odkaz se otevírá přes přesměrovací službu `msh.to`. Zařízení bez odpovídajících odkazů sekci nezobrazují.

Úplný prohledatelný adresář všech odkazů je také v **Nastavení → Odkazy na zařízení**. Položka je skrytá, když máte otevřené nastavení vzdáleného uzlu.

Některé z těchto odkazů jsou přidružené. Obě místa to říkají nad odkazy: produktové odkazy mohou být přidružené a nákupy mohou přinést Meshtastic provizi.

### Vzdálený shell

**Otevřít terminál** v kartě **Administrace** uzlu otevře shell na uzlu s Linuxem, na kterém běží `meshtasticd` 2.8.2 nebo novější, přenášený přes mesh. Uzel jej přijme jen od uzlu, jehož veřejný klíč je v jeho seznamu **Zabezpečení → Administrátorský klíč**, tedy stejném seznamu, který používá vzdálená správa. Shell je vypnutý, dokud ho provozovatel uzlu nezapne volbou `DMShell: true` v sekci `Security` v jeho `config.yaml`. Aplikace nejdřív spustí administrátorskou relaci, pokud žádná není, a nadpis karty ukazuje, zda je aktivní. Řádek se může objevit u libovolného uzlu `meshtasticd` dřív, než aplikace zná jeho verzi firmwaru; starší uzel shell při otevření odmítne. Terminál zabere celé okno. Pokud uzel nikdy neodpoví, obrazovka to řekne po minutě; uzel s vypnutým shellem neodpoví vůbec.

Mesh přenáší několik set bajtů za sekundu a terminál je na to postaven:

- Jakmile uzel ozvěnou vrátí první znak řádku, to, co napíšete, se zobrazí **podtrženě** u kurzoru, dokud to uzel nevrátí zpět. U výzvy, která neozvěnuje, jako je heslo, se nezobrazí nic z toho, co napíšete; v režimu řádku pole příkazu text maskuje a nedostane se do historie.
- Podtitul ukazuje změřený čas odezvy. Když uzel přestane odpovídat, řádek nahoře v terminálu řekne, jak dávno byl naposledy slyšen.
- Dva řádky dodatečných kláves nabízejí **ESC**, **TAB**, šipky, **HOME**, **END**, **PGUP** a **PGDN**. **CTRL** a **ALT** jsou přilepivé: jedním klepnutím se použijí na další klávesu, dvěma se zamknou, třetím se uvolní. **CTRL** a potom **c** přeruší běžící příkaz. Ctrl a Alt na fyzické klávesnici fungují jako obvykle.
- **Režim řádku**, v nabídce **⋮**, vám dá pole příkazu: každý příkaz odejde v jednom přenosu, **↑** a **↓** vyvolají dřívější příkazy, aniž by se uzlu cokoli ptaly, a čipy nabízejí běžné příkazy pro hostitele `meshtasticd`. Je to nejlevnější způsob, jak použít shell na zaneprázdněném meshi.
- Nabídka **⋮** také vkládá text ze schránky a mění velikost písma.

Barvy, řádky průběhu a příkaz `clear` se zobrazují tak, jak by v počítačovém terminálu. Celoobrazovkové programy jako `vi` nebo `top` překreslují celou obrazovku při každém stisku klávesy, což mesh nedokáže přenést, proto terminál místo toho ukáže upozornění.

## Když se neobjevují žádné uzly

Seznam zůstane prázdný, dokud váš uzel neuslyší jiný uzel.

- **Není připojeno žádné zařízení** — aplikace není připojena k uzlu. Viz [Připojení](connections).
- **Hledání uzlů** — uzel je připojen a poslouchá, ale zatím nic nedorazilo. Zkontrolujte, zda jeho oblast a předvolba modemu odpovídají okolní mesh síti, a nechte zapnuté **Zahrnout neznámé**, aby se uzel, který ještě neposlal své jméno, přesto objevil. Viz [Nastavení — Rádio a uživatel](settings-radio-user).
- Uzel, který očekáváte, chybí — zkontrolujte přepínače filtrů. **Zobrazit jen přímé uzly**, **Vyloučit MQTT** a **Vyloučit infrastrukturu** každý skryje celou kategorii uzlů.

## Související témata

- [Metriky uzlu](node-metrics) — podrobné přehledy telemetrie pro každý uzel
- [Zprávy a kanály](messages-and-channels) — pošlete přímou zprávu uzlu
- [Mapa a body trasy](map-and-waypoints) — zobrazte polohy uzlů na mapě
- [Objevování místní sítě](discovery) — trasování trasy a informace o sousedech pro průzkum topologie
- [Měřič signálu](signal-meter) — pochopte, co znamenají sloupky signálu
