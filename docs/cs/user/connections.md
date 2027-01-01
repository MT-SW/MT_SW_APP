---
title: Připojení
parent: Uživatelská příručka
nav_order: 2
last_updated: 2027-01-01
description: Připojte telefon, počítač nebo prohlížeč k uzlu sítě mesh přes Bluetooth, USB, TCP/IP nebo WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Připojení

MT_SW podporuje více přenosových způsobů pro komunikaci mezi vaším telefonem nebo počítačem a uzlem.

## Bluetooth (BLE)

Bluetooth Low Energy je výchozí a nejčastější způsob připojení na Androidu.

### Párování rádia

1. Zapněte uzel. Většina uzlů začne po startu vysílat přes Bluetooth, takže není třeba zapínat žádný párovací režim. Uzly s barevným dotykovým displejem se dodávají s vypnutým Bluetooth, takže ho nejdřív zapněte v nabídce na displeji uzlu.
2. Otevřete aplikaci a přejděte na kartu **Připojit**.
3. Klepněte na **Hledat Bluetooth zařízení**. V seznamu se objeví uzly sítě mesh v okolí.
4. Vyberte svůj uzel ze seznamu.
5. Android vás požádá o párování. Pokud má uzel displej, ukáže šestimístný PIN. Zadejte ho do dialogu Androidu. Pokud uzel displej nemá, PIN je `123456`.

![Hledání Bluetooth zařízení, v seznamu nalezený uzel](../../assets/screenshots/connections_bluetooth_scan.png)

### Připojení z QR kódu nebo NFC štítku

Některé uzly mají připojovací kód, který je vytištěný na štítku nebo zobrazený na displeji uzlu. Naskenujte ho fotoaparátem telefonu, nebo otevřete plovoucí tlačítko na kartě **Připojit**, klepněte na **Skenovat QR kód pro připojení** a namiřte ho na kód. Stejné tlačítko přijme také odkaz vložený jako URL. Kód může přijít i z NFC štítku: přiložte telefon ke štítku, na kterém je odkaz ve tvaru `meshtastic://meshtastic/connections`, nebo nejdřív z tlačítka vyberte **Skenovat NFC připojovací kód**. Aplikace se zeptá, zda se připojit, a ukáže adresu uzlu, a pokud kód obsahuje PIN pro párování, ukáže i ten. Klepněte na **Připojit** a aplikace PIN zkopíruje a spáruje. Až do Androidu 16 aplikace PIN zadá za vás, a pokud ho Android odmítne, místo toho se zeptá dialog párování; na Androidu 17 se dialog párování zeptá a PIN vložíte. Volba MT_SW: pokud jste v horní liště zapnuli nabídku importu (Nastavení, Funkce MT_SW), stejná nabídka je místo plovoucího tlačítka plusové tlačítko nahoře na kartě **Připojit**. Na iPhonu/iPadu nabídka skenuje fotoaparátem (iOS žádá o oprávnění k fotoaparátu) nebo přijímá odkaz jako URL; NFC štítky tam nejsou dostupné.

Naskenovaný kód, který není připojovacím kódem sítě mesh, nebo má adresu, kterou aplikace nedokáže použít, zobrazí hlášku „Tento kód není připojovací kód sítě mesh.“ a s ničím se nespojí. Síťová adresa potřebuje hostitele a adresa USB potřebuje název portu. PIN v kódu, který nemá šest číslic od 100000 do 999999 (takže bez nuly na začátku), se ignoruje a párování ho bude vyžadovat jako obvykle.

Chcete-li vytvořit připojovací kód pro uzel, ke kterému jste připojeni, klepněte na kartě připojení na **Vytisknout štítek**. Vytiskne připojovací štítek na tiskárně štítků Niimbot D110 nebo B1, stejně jako [se kontakt tiskne jako jmenovka](nodes#printing-a-name-tag), s názvy uzlu vedle kódu pod pásem SCAN TO CONNECT na každé délce štítku. Spodní řádek říká, jak skenování připojí (Bluetooth, Wi-Fi nebo Ethernet, s údajem "PIN", pokud kód obsahuje PIN), a tam, kde je místo, přidá ID uzlu; karta B1 má ID uzlu na vlastním řádku a štítek B1 o šířce 70 mm říká, jak skenování připojí, pod krátkým názvem, s ID uzlu v pruhu podél spodku. Tlačítko se zobrazí na telefonu Android s Bluetooth, pro uzel připojený přes Bluetooth nebo síť; připojení USB nemá žádný kód ke sdílení.

> 🔒 **Zabezpečení:** Když je uzel připojen přes Bluetooth a páruje se pevným PINem od 100000 do 999999, kód ten PIN nese a kdokoli štítek naskenuje, se může s uzlem spárovat. Vypněte **Přidat PIN pro párování** v tiskovém listu, pokud chcete vytisknout jen adresu. PIN se nikdy netiskne jako text a aplikace ho nikdy nenastavuje ani nemění. Uzel připojený přes síť, nebo uzel, který páruje náhodným PINem či vůbec, dostane kód bez PINu.

Chcete-li změnit způsob párování, nebo zapnout Bluetooth u uzlu, který ho má vypnuté, otevřete **Nastavení → Konfigurace zařízení → Bluetooth**. Viz [Nastavení — rádio a uživatel](settings-radio-user). Více informací najdete v [nastavení Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) na meshtastic.org.

Přepínačem přenosu — řádkem tlačítek pod kartou připojení — přepínáte mezi přenosy Bluetooth, Síť a USB (vždy je aktivní jen jeden):

![Obrazovka připojení s přepínačem přenosu zobrazujícím Bluetooth, Síť a USB](../../assets/screenshots/connections_transport_filters.png)

Na hardwaru bez Bluetooth LE přepínač vynechá **Bluetooth** a na hardwaru bez USB hostitele vynechá **USB**. Pokud zůstane jen **Síť**, přepínač se skryje.

> 💡 **Tip:** Pokud se váš uzel neobjevuje, zkontrolujte, zda není již připojen k jinému telefonu nebo mimo dosah.

Obrazovka pojmenuje cokoli na straně aplikace, co brání hledání, a připojí k tomu nápravu:

| Co vidíte | Co to znamená |
|---|---|
| Karta žádající o **Zařízení v okolí** | Oprávnění nebylo uděleno. **Udělit oprávnění** ho vyžádá; jakmile Android přestane zobrazovat výzvu, tlačítko se změní na **Otevřít nastavení**. |
| **Bluetooth je vypnuto** | Adaptér je vypnutý — karta otevře nastavení Bluetooth. |
| **Hledání Bluetooth také potřebuje služby určování polohy** | Jen Android 11 a starší: oprávnění je uděleno, ale systémový přepínač polohy je vypnutý. |
| Žádná karta a pod nadpisem **Nebyla vidět žádná Bluetooth zařízení** | Na této straně nic hledání nebrání. Uzel je mimo dosah, vypnutý, nebo už je připojen jinde. |

Vysvětlení je na této kartě, ne u ovládacího prvku hledání: když jste jednou odmítli, klepnutí na **Hledat Bluetooth zařízení** zeptá Android znovu přímo.

### Stav připojení

Ikona karty **Připojit** na navigační liště ukazuje stav připojení barvou:

| Ikona | Stav | Popis |
|------|-------------|-------------|
| 🟢 | Připojeno | Aktivní spojení s uzlem. Štítek ukazuje použitý přenos: Bluetooth, Wi-Fi nebo USB |
| 🟠 | Připojování | Připojování, načítání konfigurace uzlu a seznamu uzlů, nebo opětovné připojení po výpadku s odpočtem do dalšího pokusu |
| 🔴 | Odpojeno | Žádné aktivní připojení, nebo aplikace po selhání přestala zkoušet. Klepněte na **Připojit** a zkuste to znovu |
| 🟡 | Zařízení spí | Uzel s úsporou energie uspal své spojení Bluetooth. Aplikace čeká, až se probudí a znovu připojí, a nic nenastalo jako chyba |

Aplikace modeluje tyto čtyři stavy. „Zařízení spí“ je u úsporných nastavení normální a nevyžaduje žádný zásah.

Při připojování ukazuje indikátor stavu aktuální stav připojení — klepnutím na **Zastavit připojování** pokus zrušíte:

![Stav připojování](../../assets/screenshots/connections_connecting.png)

Řádek stavu říká, který krok právě probíhá: připojení k rádiu, pak načítání jeho konfigurace a seznamu uzlů. Krok, který trvá méně než půl sekundy, se přeskočí, aby nebliknul. Po výpadku odpočítává do dalšího pokusu. **Čeká na připojení** znamená, že jiná část aplikace právě používá spojení, například aktualizaci firmwaru přes USB; připojení začne, až to skončí. Když pokus selže, pod ním je řádek, který říká proč:

| Hlášení | Co dělat |
|---|---|
| Rádio nenalezeno | Zapněte uzel a přibližte se. |
| Nepodařilo se připojit | Odpojte uzel od jiné aplikace nebo zařízení. Jinak se přibližte, nebo zapomeňte uzel v nastavení Bluetooth a spárujte ho znovu. |
| Rádio potřebuje párování | Spárujte, když se systém zeptá, s PINem z displeje uzlu, nebo s jeho pevným PINem, pokud je nastaven. |
| Rádio spojení odmítlo | Obvykle chybí párování: zkuste to znovu a zadejte PIN, až se zeptá. |
| Párování selhalo | Zkontrolujte PIN a spárujte znovu. |
| Spojení se přerušilo | Přibližte se. Aplikace pokusy opakuje. |
| Bluetooth je vypnuto | Zapněte ho. Na Androidu 11 a starším zpráva také uvádí služby určování polohy, které je tam pro hledání potřeba. |

Chybový text platformy jde do protokolu aplikace, ne na kartu.

Po připojení karta připojení ukazuje název uzlu a verzi firmwaru, jeho sílu signálu přes Bluetooth a jeho předvolbu modemu LoRa a oblast, například „Long Range - Fast · Spojené státy“. Uzel s vlastním nastavením modemu ukazuje místo předvolby **Vlastní**. Klepnutím na řádek předvolby otevřete obrazovku LoRa.

Pokud ještě není vybrán žádný uzel, karta připojení zobrazuje **Není vybráno žádné zařízení**. Panel, který nemá co vypsat, to napíše pod svůj nadpis s nápovědou:

| Panel | Co zobrazuje |
|---|---|
| Bluetooth | **Nebyla vidět žádná Bluetooth zařízení** a „Ujistěte se, že jste v dosahu zařízení.“ Hledání spustíte z hlavičky. |
| Síť | **Nebyla vidět žádná síťová zařízení** a „Ujistěte se, že jste připojeni ke stejné síti jako zařízení.“ Zobrazí se jen tehdy, když zatím nic nebylo nalezeno a seznam **Nedávná síťová zařízení** je prázdný. **Přidat zařízení ručně…** je pod ním vždy. |
| USB | **Nebyla zjištěna žádná USB zařízení** a „Připojte zařízení USB datovým kabelem a použijte sériovou linku.“ V prohlížeči **Nejsou přidána žádná sériová zařízení** s odkazem na **Přidat sériové zařízení…**. |

### Řešení potíží s Bluetooth

- **Uzel nenalezen:** Vypněte Bluetooth a zase zapněte. Na Androidu 11 a starším zkontrolujte, že jsou zapnuté služby určování polohy. Bez nich tyto verze nevrátí výsledky hledání.
- **Hledání Bluetooth nešlo spustit:** Zkuste to znovu, a pokud se to opakuje, vypněte a zapněte Bluetooth.
- **Spojení se přerušuje:** Přibližte se k uzlu; zkontrolujte rušení.
- **Párování selhalo, nebo nebylo dokončeno:** Zkontrolujte, zda je uděleno oprávnění **Zařízení v okolí**, a pak spárujte znovu.
- **Párování odmítnuto:** Zapomeňte zařízení v nastavení Bluetooth Androidu a zkuste to znovu.
- **Stabilní spojení se nepodařilo navázat ani po opakovaných pokusech:** Aplikace přestala opakovat po třech neúspěšných navázáních. Uzel, který tu stále selhává, se obvykle při opětovném připojení zhroutí. Vypněte uzel a pak na kartě **Připojit** na něj znovu klepněte, aby začal nový pokus.

## USB sériové připojení

Připojení přes USB je kabelová alternativa, užitečná na počítači nebo když Bluetooth není k dispozici.

### Nastavení

1. Připojte uzel k telefonu datovým USB kabelem. Kabely pouze pro nabíjení nemají datové vodiče a uzel na nich se v seznamu nikdy neobjeví.
2. Aplikace žádá o oprávnění USB. Klepněte na **Povolit**.
3. Připojení se nanaváže automaticky.

> ℹ️ **Poznámka:** Připojení USB vyžaduje na zařízeních Android podporu OTG.

### Řešení potíží s USB

- **Oprávnění USB zamítnuto:** Odpojte uzel a znovu ho zapojte. Android se při novém připojení zeptá znovu.
- **Uzel není v seznamu:** Zkontrolujte, že kabel přenáší data, a ne jen napájení, a že telefon podporuje OTG.

## TCP/IP (síť)

Některé uzly sítě mesh podporují připojení přes Wi-Fi/Ethernet, což umožňuje spojení přes TCP v místní síti. Nejdřív dostaňte uzel do své sítě. Připojte se k němu přes Bluetooth nebo USB, otevřete **Nastavení → Konfigurace zařízení → Síť** a v části **Možnosti Wi-Fi** zapněte **WiFi povoleno** a zadejte **SSID** a **Heslo**. Obrazovka Síť se zobrazí jen u uzlů, jejichž hardware podporuje Wi-Fi nebo Ethernet. Jakmile uzel dostane adresu, vraťte se a připojte se k němu přes síť.

### Připojení přes síť

1. Zajistěte, aby byl uzel ve stejné místní síti jako váš telefon nebo počítač.
2. Na kartě **Připojit** vyberte v přepínači přenosu **Síť**.
3. Uzel vyberte jedním ze dvou způsobů:
   - **Hledat síťová zařízení**: zapněte to a automaticky se najdou uzly, které se ohlašují v místní síti (mDNS / `_meshtastic._tcp`). Nalezená zařízení se objeví v seznamu; klepnutím na jedno se připojíte.
   - **Přidat zařízení ručně…**: zadejte IP adresu (nebo název hostitele) uzlu a port (výchozí: `4403`), nebo URL `ws://` či `wss://` pro připojení přes WebSocket (níže).
4. Dříve použité síťové adresy se pamatují v seznamu **Nedávná síťová zařízení** pro opětovné připojení (podržte a odstraníte jednu).

### WebSocket

Uzel, jehož firmware poskytuje API pro telefon přes WebSocket, odpovídá na `/api/v1/ws`. Vydaný firmware ho zatím neposkytuje. Zadejte jeho adresu jako URL, například `ws://192.168.1.50` nebo `wss://meshtastic.local:9443`. Cesta je ve výchozím stavu `/api/v1/ws` a port se píše do URL, takže pole portu se nepoužívá. Uzly používají vlastní podepsaný certifikát, kterému aplikace nevěří, proto na Androidu a počítači připojujte přes `ws://`.

Pokud uzel na `/api/v1/ws` nic nemá, aplikace oznámí, že jeho firmware zatím nepodporuje připojení přes WebSocket, a řekne, abyste firmware aktualizovali nebo se připojili přes TCP. Pokud připojení odmítne z jiného důvodu, nebo má adresa jinou cestu, aplikace napíše, abyste zkontrolovali, že cesta je `/api/v1/ws` a že firmware uzlu má API WebSocket. Aplikace odmítne adresu WebSocket na portu `4403`, což je TCP API uzlu, a také adresu, jejíž schéma nesedí k portu: `ws://` na `443` nebo `9443`, na kterých firmware běží na TLS. Adresy, které se liší jen velikostí písmen ve schématu nebo hostiteli, nebo výchozím portem (`80` pro `ws://`, `443` pro `wss://`), jsou stejné zařízení.

Hledání v síti používá mDNS, které funguje jen tehdy, když jsou telefon i uzel ve stejné podsíti. Když telefon není vůbec na Wi-Fi, aplikace varuje, že síťové hledání nemusí nic najít. Na Androidu 17 a novějším potřebuje aplikace oprávnění **Oprávnění místní sítě**, aby se vůbec dostala k uzlu na vaší vlastní Wi-Fi, nejen aby ho našla, takže ruční zadání adresy neobejde odepřené oprávnění. Udělte ho z karty na panelu Síť nebo v sekci **Oprávnění** v **Nastavení**. Uzel s veřejnou adresou nebo připojený přes VPN oprávnění nepotřebuje.

### Kdy použít TCP

- Uzel je ve stejné místní síti
- Testování se simulovaným uzlem
- Prostředí, kde má Bluetooth rušení

### Nastavení Wi-Fi pro mPWRD-OS

**Nastavení → Nastavení Wi-Fi pro mPWRD-OS** je samostatný, užší nástroj. Odesílá přihlašovací údaje Wi-Fi přes Bluetooth jen zařízením **mPWRD-OS**, pomocí jejich vlastního protokolu. Neupravuje Wi-Fi na běžném uzlu sítě mesh. Je dostupný na Androidu, počítači a webu.

1. Otevřete obrazovku a počkejte, než aplikace hledá přes Bluetooth, pak klepněte na své zařízení v seznamu. Každý řádek ukazuje název zařízení a sílu signálu a jeho adresu Bluetooth tam, kde ji platforma uvádí (Android a počítač s Linuxem). Na macOS, iOS a v prohlížeči platforma adresu skrývá, takže vybírejte podle názvu. Pokud zařízení v seznamu není, klepněte na **Hledat znovu**. V prohlížeči **Vybrat zařízení** otevře seznam samotného prohlížeče.
2. Odkaz, který zařízení označuje adresou, nejdřív ukáže tu adresu a tlačítka **Připojit** a **Zrušit**. Porovnejte adresu s tou na zařízení a klepněte na **Připojit**. Pokud platforma adresy neuvádí, odkaz nejde použít: obrazovka to řekne a zařízení vyberete sami.
3. Klepněte na **Hledat sítě**, pak vyberte síť ze seznamu **Dostupné sítě**, nebo zapněte **Skrytá síť** a název napište do pole **Název sítě (SSID)**.
4. Zadejte **Heslo** a klepněte na **Použít**.
Až se zařízení připojí k síti, obrazovka ukáže **Zařízení připojeno** s jeho **IP adresou** (**IP nedostupná**, když ji nenahlásilo) a kartu **Dokončit nastavení zařízení** s výchozím přihlášením a tlačítkem **Otevřít SSH klienta**. Přihlaste se přes SSH a změňte výchozí uživatelské jméno a heslo.

Pokud hledání hlásí **Nebyly nalezeny žádné sítě** nebo úplně selže, přibližte telefon k zařízení a hledejte znovu. Pokud se objeví **Nepodařilo se použít nastavení Wi-Fi**, zkontrolujte heslo a zkuste to znovu.

## Po prvním připojení

Být připojen neznamená, že můžete vysílat.

Uzel z výroby nemá nastavenou oblast LoRa a dokud ji nenastavíte, nevysílá. Když takový uzel poprvé připojíte, aplikace otevře průvodce nastavením a karta **Připojit** ukáže kartu **Nastavte oblast**, která průvodce znovu otevře. Nastavení začíná úvodem (**Další**, nebo **Teď ne** pro odchod) a provede vás čtyřmi volbami před souhrnem:

1. **Oblast.** Vyhledejte v seznamu oblast, ve které jste. Aplikace navrhne tu, která odpovídá nastavení jazyka a regionu; potvrďte ji, nebo vyberte jinou. **Další** zůstane nedostupné, dokud není vybrána oblast.
2. **Předvolba.** Předvolba modemu určuje dosah a rychlost sítě mesh a všichni v síti mesh používají tu samou. **Uložit** zapíše oblast a předvolbu najednou. Na firmwaru starším než 2.8 se uzel po uložení restartuje a nastavení pokračuje, jakmile se znovu připojí.
3. **Název.** Zadejte názvy, které ostatní vidí v seznamech uzlů a na mapách. Na firmwaru, který to nabízí, stránka má také **Stavovou zprávu**. **Uložit** zapíše názvy a **Přeskočit** pokračuje bez uložení. Licencovaní operátoři tuto stránku přeskočí.
4. **Sítě v okolí.** Na uzlu s modulem [Maják sítě](discovery#mesh-maják) zapněte **Poslouchat majáky**, aby se k vám dostávala pozvání z okolních sítí, a pak klepněte na **Připojit** nebo **Přidat kanál** u sítě, kterou jste zaslechli.

Nastavení zapisuje jen do uzlu, ke kterému jste připojeni, a jen dokud toto připojení trvá. Když nastavení zavřete, aplikace ho pro tento uzel sama znovu neotevře. Jakmile je oblast nastavena, karta se už nezobrazuje. Obrazovka **Nastavení** má řádek pro váš vlastní uzel, který zobrazuje **Nastavit rádio**, dokud není oblast nastavena, a potom **Upravit nastavení rádia**.

Jakmile je oblast nastavena, karta připojení vás také upozorní, pokud uzel jen přijímá: karta **Vysílání je vypnuto** s textem „Toto zařízení umí přijímat, ale nic nepošle přes LoRa.“ Klepnutím otevřete obrazovku LoRa a znovu zapnete **Vysílání povoleno**. Nenastavená oblast už uzel stejně vypíná z vysílání, takže aplikace nejdřív pojmenuje tuto příčinu a kartu o vysílání zdrží, dokud nenastavíte oblast.

Tyto karty se zobrazují jen pro uzel, ke kterému jste připojeni, když není ve spravovaném režimu a jeho nastavení jsou zapisovatelná.

Více informací najdete v [Nastavení — rádio a uživatel](settings-radio-user#nastavení-lora).

### Transparentní režim

Uzel v transparentním režimu je rádiem pro jiný program, například meshtasticd. Předává surové rámce LoRa tomuto programu a nedělá nic jiného, takže zprávy, polohy, aktualizace uzlů a vzdálená správa z aplikace nefungují.

Když se připojíte k uzlu s zapnutým transparentním režimem, aplikace zobrazí upozornění se dvěma volbami:

- **Vypnout** transparentní režim zruší a všechna ostatní nastavení LoRa nechá, jak byla. Tím se zastaví každý hostitel, který uzel používá jako své rádio. Aplikace oznámí úspěch, jakmile uzel potvrdí, že je nastavení vypnuto. Pokud uzel stále hlásí, že je zapnuto, nebo neodpoví, upozornění to řekne a nabídne **Zkusit znovu**.
- **Ponechat zapnuté** upozornění zavře. Karta **Transparentní režim je zapnutý** zůstane na záložce **Připojení** po celou dobu spojení; klepnutím upozornění znovu otevřete. Upozornění se také znovu zobrazí při příštím připojení k tomuto uzlu.

Když je transparentní režim zapnutý, místo editoru zpráv se zobrazí řádek, že odesílání je vypnuto, a opětovné odeslání nebo reakce se odmítne se stejným důvodem. Odpověď napsaná do oznámení o zprávě se také odmítne a oznámení řekne proč.

Nastavení můžete změnit také v **Nastavení → LoRa**, na kartě **Pokročilé**, pro uzel, ke kterému jste připojeni. Vypnutí se tam potvrzuje stejně: upozornění nastavení přečte zpět a oznámí výsledek. Zapnutí se také potvrzuje: uložení se dokončí, až uzel oznámí, že transparentní režim je zapnutý. Firmware, který transparentní režim nepodporuje, nastavení ignoruje a uložení to pak oznámí.

Nahrazení kanálů odkazem nebo QR kódem či import konfiguračního souboru ponechá průhledný režim na uzlu tak, jak je.

## Adaptivní oznámení

Na Androidu 16 a novějším má **Nastavení** řádek **Adaptivní oznámení** těsně nad informační sekcí (vedle správy oznámení aplikace). Dává do stavového řádku a oznámení služby jednu věc, kterou si vyberete:

- **Stav sítě mesh:** vše o vašem uzlu — připojení, kolik uzlů je online, nepřečtené zprávy, baterie, doba běhu, zatížení kanálu a vysílací čas, provoz (odeslané, přijaté, chybné, duplicity, přeposlané), úroveň šumu a zatížení hardwaru: procesor (CPU), RAM, flash, PSRAM a síla signálu Wi-Fi (cokoli uzel nahlásí). Stavový řádek ukazuje online uzly, například `5/12`.
- **Sledovat uzel:** baterii, signál, roli, zatížení kanálu a vysílací čas, provoz a zatížení procesoru a paměti vybraného uzlu (co uzel naposledy odeslal), kdy byl naposledy slyšen, jeho skoky a vzdálenost od vašeho uzlu. Stavový řádek ukazuje jeho baterii, nebo jak dávno byl slyšen, když baterii nehlásí. Uzel vyberete ze seznamu, kde jsou nejdřív oblíbené, pak naposledy slyšené, nebo ho můžete vyhledat podle názvu.

Klepnutím na řádek ho spustíte, přepnete na druhý režim, nebo zastavíte. Běží vždy jen jeden a je vypnutý, dokud ho nespustíte. V detailu uzlu **Sledovat v adaptivních oznámeních** spustí sledování toho uzlu přímo.

Když běží, řádek říká, co ukazuje, a má tlačítko **Zastavit**; samotné oznámení služby má akci **Zastavit adaptivní oznámení**. Obojí jej ukončí a rádio nechá připojené; oznámení se vrátí ke svému obvyklému stavu připojení a statistikám sítě.

Přerušené spojení ho nechá běžet a ukazuje stav připojení, dokud se uzel nevrátí. Odpojení, přepnutí uzlu, nebo smazání či ignorování sledovaného uzlu ho zastaví. Pokud řádek říká, že adaptivní oznámení jsou pro aplikaci vypnutá, Android je zobrazí jako obyčejné oznámení, dokud je v systémovém nastavení nepovolíte.

## Chování při opětovném připojení

Aplikace se po spuštění znovu připojí k poslednímu vybranému uzlu. Přenos můžete kdykoli přepnout na kartě **Připojit**.

Uzel obsluhuje najednou jen jedno spojení WebSocket. Když ho převezme jiná aplikace („Jiná aplikace převzala spojení WebSocket tohoto rádia“), nebo uzel spojení ukončí kvůli zprávě, která byla příliš velká, aplikace se sama znovu nepřipojí, ani když se síť vrátí. Připojte se znovu z karty **Připojit**, abyste ho získali zpět.

Odpojení provedete tlačítkem odpojení na kartě **Připojit**:

![Odpojení od uzlu](../../assets/screenshots/connections_disconnect.png)

## Dlaždice v rychlém nastavení

Na Androidu můžete do rychlého nastavení přidat dlaždici **MT_SW_APP**: stáhněte stínítko oznámení, klepněte na tlačítko úpravy (tužka) a přetáhněte dlaždici na místo.

- **Připojeno** — dlaždice svítí a ukazuje krátký název vašeho uzlu. Klepnutím ji odpojíte, stejně jako tlačítkem odpojení na kartě **Připojit**.
- **Připojování** — dlaždice svítí a je na ní „Připojování“. Klepnutím připojení zrušíte.
- **Odpojeno** nebo **Zařízení spí** — dlaždice je vypnutá. Klepnutím se připojíte k uzlu, který jste naposledy vybrali.
- **Není vybráno žádné zařízení** — klepnutím na dlaždici otevřete kartu **Připojit** a vyberete uzel.

Odpojení zapomene vybraný uzel, takže po odpojení dlaždice otevře kartu **Připojit**. Když Android aplikaci v pozadí nenechá znovu se připojit, dlaždice místo toho otevře aplikaci a připojení začne odtud. Na uzamčeném telefonu dlaždice nejdřív žádá o odemknutí.

## Připojení na počítači

Na počítači (Linux/macOS/Windows) aplikace podporuje:
- **Bluetooth (BLE)** — přes knihovnu Kable; funguje na macOS, Linuxu a Windows
- **USB sériové** — hlavní kabelový způsob připojení
- **TCP/IP** — pro uzly připojené do sítě, nebo [WebSocket](#websocket) s URL `ws://`

Podrobnosti pro jednotlivé platformy a klávesové zkratky najdete v [Desktopové aplikaci](desktop).

## Připojení v prohlížeči

Webová aplikace se k rádiu dostává přes vlastní rozhraní prohlížeče pro Bluetooth a sériovou linku a přes [WebSocket](#websocket) na síti, takže nabídka závisí na prohlížeči:

| Přenos | Funguje v |
|---|---|
| Bluetooth | Chrome, Edge a Opera na Windows, macOS, ChromeOS a Androidu. Chrome na Linuxu potřebuje `chrome://flags/#enable-experimental-web-platform-features`. |
| USB sériové | Chrome, Edge a Opera na počítači. |
| Síť | Každý prohlížeč, k uzlu, který poskytuje API pro telefon přes WebSocket. Prohlížeč neumí otevřít TCP spojení na portu `4403`. |

Přepínač ukazuje jen přenosy, které tento prohlížeč má, a karta pojmenuje, co chybí, a které prohlížeče to mají. Firefox a Safari nemají ani Bluetooth, ani sériovou linku, takže nabízejí jen **Síť**.

- **Bluetooth:** **Hledat Bluetooth zařízení** otevře výběr zařízení prohlížeče. Výběr uzlu tam je rovnou volbou a aplikace se okamžitě připojí. Uzel, který vyžaduje párování, nechá systém požádat o PIN, ten na displeji uzlu, nebo jeho pevný PIN.
- **USB sériové:** prohlížeč vypisuje jen porty, které tomuto webu povolíte, takže zapojený uzel se sám neobjeví. **Přidat sériové zařízení…** otevře výběr portů prohlížeče, filtrovaný na sériové čipy a desky USB, které uzly sítě mesh používají, a připojí se k portu, který vyberete. **Zobrazit všechny sériové porty…** ho otevře bez filtru. Známá deska se ukáže podle názvu, například RAK4631, a ostatní porty podle čipu nebo ID USB.
- **Síť:** **Přidat zařízení ručně…** přijme URL `ws://` nebo `wss://`, nebo holý hostitel. Holý hostitel na portu `443` nebo `9443`, na kterých firmware běží na TLS, se připojí přes `wss://`, a na portu `80` přes `ws://`; na jiném portu použije `wss://`, když byla stránka otevřena přes `https://`, a jinak `ws://`. Na meshtasticd používejte port `9443`: jeho prostý `HTTPPort` naslouchá jen na samotném uzlu, pokud není nastaveno `HTTPBindAll`. IPv6 adresa se píše do hranatých závorek, například `[fd00::1]`. V prohlížeči hledání sítě není. Adresa `wss://` nejdřív potřebuje, aby byl certifikát uzlu přijat: otevřete v záložce `https://` a adresu a port uzlu, například `https://192.168.1.50:9443`, a potvrďte varování. Chrome při prvním spojení stránky otevřené přes `https://` s uzlem požádá o povolení přístupu k místní síti; některé prohlížeče blokují adresu `ws://` z takové stránky, proto tam používejte `wss://`. Prohlížeč stránce neřekne, proč WebSocket selhal, takže zpráva aplikace vypíše, co zkontrolovat u adresy, kterou zkusila.

## Související témata

- [Začínáme](onboarding) — první spuštění a oprávnění
- [Nastavení — rádio a uživatel](settings-radio-user) — Bluetooth, oblast a nastavení sítě
- [Zprávy a kanály](messages-and-channels) — odešlete první zprávu, jakmile je uzel připojen
- [Uzly](nodes) — kdo dalšího je ve vaší síti
- [Desktopová aplikace](desktop) — podrobnosti připojení pro počítač
- [Podporovaná zařízení](https://meshtastic.org/docs/hardware/devices) — úplný seznam kompatibilních uzlů na meshtastic.org
