---
title: Aktualizace firmwaru
parent: Průvodce uživatele
nav_order: 13
last_updated: 2026-12-18
description: Aktualizujte firmware svého uzlu přes Bluetooth, Wi-Fi nebo USB — proces OTA, verzní kanály, kontroly před aktualizací a obnova.
aliases:
  - firmware
  - update
  - ota
  - flash
---

# Aktualizace firmwaru

Udržujte svůj mesh uzel aktuální s nejnovějším firmwarem kvůli novým funkcím, opravám chyb a bezpečnostním vylepšením.

## Kontrola aktualizací

1. Otevřete **Nastavení** pro připojený uzel a v části **Pokročilé** klepněte na **Aktualizace firmwaru**. Položka se zobrazí jen u uzlů, které podporují OTA.
2. Obrazovka se otevře s kartou vašeho rádia: jeho obrázkem a názvem, firmwarem, který používá, a tím, jak se vybrané vydání srovnává: **Aktuální**, **Verze X je dostupná** nebo **Verze X je starší než tento firmware**, pokud by instalace znamenala downgrade rádia. Tlačítko **Pokročilé** na kartě ukazuje cíl PlatformIO a architekturu pro podporu.
3. Pod kartou vyberte verzní kanál. Poznámky k vybranému vydání jsou pod tlačítkem **Aktualizovat**. Novější verze je hned nahoře a vybraná jako výchozí, i u MT_SW_FIRMWARE, a nové desky z vydání se v seznamu objeví bez aktualizace aplikace.

![Karta rádia s dostupnou aktualizací](../../assets/screenshots/firmware_radio_card.png)

Aplikace vás také upozorní, pokud je připojený uzel za nejnovějším stabilním vydáním. Záložka **Připojení** zobrazí kartu **Je dostupná aktualizace firmwaru**, která uvádí nainstalovanou a stabilní verzi, a oznámení totéž jednou pro každý uzel a vydání. Tlačítko na kartě říká **Aktualizovat**, pokud aplikace může uzel aktualizovat přes aktuální připojení, a otevře obrazovku Aktualizace firmwaru s vybraným stabilním vydáním. Pokud to aplikace nezvládne, tlačítko říká **Otevřít MT_SW_APP Flasher**.

## Způsoby aktualizace

Obrazovka Aktualizace firmwaru vybere způsob podle toho, jak je uzel připojen. Její tlačítko **Aktualizovat** nese ikonu daného způsobu: Bluetooth, Wi-Fi nebo USB.

| Připojení | nRF52 | ESP32 | RP2040 |
|---|---|---|---|
| Bluetooth | BLE OTA | BLE OTA | — |
| Síť | — | Wi-Fi OTA | — |
| USB | Přenos souborů přes USB | — | Přenos souborů přes USB |

Kde tabulka žádný způsob neuvádí, obrazovka napíše, že aktualizace firmwaru přes toto připojení není podporována. Připojte se jiným způsobem, nebo použijte [webový flasher](https://flasher.meshtastic.org).

### OTA (bezdrátově) přes Bluetooth

Nejčastější způsob aktualizace u uživatelů Androidu:

> ⚠️ **Varování:** Přerušení aktualizace firmwaru může způsobit, že se uzel nespustí. Mějte telefon nebo počítač po ruce a obě zařízení napájená, dokud aktualizace neskončí.

1. Ujistěte se, že je uzel připojen přes Bluetooth.
2. Přejděte na obrazovku Aktualizace firmwaru.
3. Vyberte **Stabilní**, **Alfa**, **Nightly** nebo **Místní soubor** a potom požadovanou verzi firmwaru.
4. Zkontrolujte seznam **Před aktualizací zkontrolujte, že:** nad tlačítkem: rádio je nabité nebo připojené k napájení, váš telefon nebo počítač zůstává blízko něj a aplikace zůstává otevřená, dokud se aktualizace nedokončí. Přes Wi-Fi druhý řádek zní „váš telefon nebo počítač a zařízení zůstávají ve stejné síti“, přes USB „kabel zůstává zapojený“.
5. Klepněte na **Aktualizovat**. Aktualizace se spustí hned. Pokud je zapnuté **Vymazat zařízení při aktualizaci**, nejdříve se zeptá **Vymazat a aktualizovat?**. U **Místní soubor** tlačítko říká **Vybrat místní soubor** a otevře výběr souboru.
6. Počkejte, až se aktualizace dokončí. Obrazovka říká, v jakém je kroku: **Příprava rádia**, **Odesílání firmwaru**, potom **Restartování rádia**. Zatímco aplikace komunikuje s rádiem, **Podrobnosti** ukazují, co zrovna dělá.

![Seznam kontrol nad tlačítkem Aktualizovat](../../assets/screenshots/firmware_checklist.png)

![Odesílání firmwaru s průběhem přenosu](../../assets/screenshots/firmware_sending.png)

Zatímco se aktualizace stahuje, zpracovává, nahrává nebo ověřuje, obrazovka zůstává zapnutá. Během aktualizace, včetně kontroly bootloaderu, se systémové tlačítko zpět nebo gesto a šipka v horní liště zeptají **Zastavit aktualizaci?** s volbami **Zastavit** a **Pokračovat**. Uzel, který je uprostřed aktualizace, zůstane v režimu aktualizace, dokud ji nedokončíte nebo neobnovíte. Můžete také klepnout na **Spustit Chirpy Hop**, krátkou hru typu běhu: klepnutím skočíte, přejetím dolů se schováte. Průběh aktualizace zůstane vidět nad hrou a tlačítko zpět vás vrátí na obrazovku aktualizace. Když se aktualizace dokončí nebo selže, hra se zastaví a nabídne **Zpět k aktualizaci**. Vaše nejlepší skóre se uchovává v tomto zařízení.

![Firmware kontroluje aktualizace](../../assets/screenshots/firmware_checking.png)

Některé desky mají bootloader, který nezvládne aktualizaci přes Bluetooth. U těchto desek obrazovka před začátkem zobrazí varovnou kartu s tipem pro danou desku, pokud existuje. **Znovu nezobrazovat pro toto zařízení** ji skryje pro daný uzel. Pokud standardní nRF bootloader omezuje rychlost nahrávání, obrazovka to během nahrávání a znovu na úspěšné obrazovce uvede spolu s odkazem na Meshtastic nRF52 Bootloader, který výrazně zrychluje aktualizace přes Bluetooth.

#### Vymazat zařízení při aktualizaci

Tam, kde to aplikace nabízí, se nad tlačítkem aktualizace zobrazí přepínač **Vymazat zařízení při aktualizaci**. Je to volba pro každou aktualizaci zvlášť a nikdy se nepamatuje.

| Způsob | Co vymazání dělá |
|---|---|
| BLE / Wi-Fi OTA | Po ověření aktualizace obnoví zařízení do továrního nastavení. Všechna nastavení a párování Bluetooth se odstraní. |
| USB | Kompletně smaže flash paměť zařízení a potom nainstaluje vybraný firmware od začátku. |

Nenabízí se u místního souboru firmwaru ani při obnovovací aktualizaci; vymazání přes USB běží podle postupu údržby níže (Android a počítač). Přes USB se nabízí jen u uzlů nRF52 a RP2040 a pokud aplikace nedokáže zařízení bezpečně vymazat, přepínač je zobrazen jako nepřístupný s uvedeným důvodem. Poté je potřeba zařízení znovu nastavit — a znovu spárovat.

### Neznámý hardware: výběr druhu

Pokud aplikace nedokáže zjistit, jaký hardware máte (domácí deska / PRIVATE_HW, nebo port či zařízení vybrané bez připojení), obrazovka aktualizace zobrazí tlačítka **ESP32**, **nRF52** a **RP2040**. Volba určí, který instalátor se použije; poté vyberete vlastní soubor. Druh, který nelze nahrát přes aktuální připojení, je zešedlý. Všechny verze (kabelem, kde to systém umožňuje). Bez připojení se tlačítka zobrazí jen tehdy, když na konci seznamu modelů zvolíte **Není v seznamu (DIY nebo jiné)**. Otázka a tato položka se objeví jen u místního souboru, protože pro takovou desku není co stahovat.

### ESP32 přes Bluetooth bez připojení k aplikaci

Funkční ESP32, který není připojen k aplikaci, lze vybrat v seznamu Bluetooth zařízení (záložka „Jiné zařízení“), zadat jeho model a nahrát souborem. Aplikace pak zařízení přímo pošle příkaz pro režim OTA a soubor zapíše přes Bluetooth.

Funguje to jen tehdy, pokud zařízení už má oddíl OTA (to závisí na tom, jak bylo nainstalováno; aplikace to nemůže změnit). Bez něj zařízení odmítne a nic se nezmění. Nefunguje to ani na zařízení se zapnutým spravovaným režimem. Pokud oddíl OTA chybí, připojte zařízení kabelem a proveďte v aplikaci úplnou instalaci (továrním nebo úplným souborem, případně vlastním úplným souborem z naší distribuce). Úplná instalace smaže nastavení, kanály a klíče, takže nejdříve uložte zálohu svých dat. Po ní je oddíl OTA k dispozici.

### OTA přes Wi-Fi (ESP32 připojené sítí)

Když je uzel ESP32 připojen přes síť místo Bluetooth, aplikace nabídne **Wi-Fi OTA**, které posílá stejnou aktualizaci přes TCP:

1. Připojte se k uzlu přes síť (viz [Připojení](connections)).
2. Otevřete obrazovku Aktualizace firmwaru a vyberte verzi.
3. Klepněte na **Aktualizovat**. Uzel i váš telefon nebo počítač musí být po celou dobu přenosu ve stejné síti.

Wi-Fi OTA instaluje obraz aplikace ESP32, soubor `.bin`, místo `.uf2`, který používá aktualizace přes USB. Aplikace vybere správný soubor z vydání za vás.

#### Poprvé na ESP32 s firmwarem MT_SW: úplný soubor (`-full.bin`)

Aktualizace přes vzduch (OTA) z této aplikace na ESP32 funguje jen poté, co jednou nahrajete speciální úplný soubor (`-full.bin`).

- Nahrajte tento soubor z webové stránky: původním webovým flasherem nebo jiným. Nahrání z této aplikace nebude fungovat.
- **Varování:** soubor smaže všechna nastavení zařízení. Nejdříve si zálohujte nastavení, pak soubor nahrajte a potom nastavení obnovte.
- Poté každá další aktualizace přes Wi-Fi z této aplikace funguje.
- Pokud jste už původní firmware nahráli webovým flasherem a použili volbu vymazání, máte to vyřešeno a můžete hned aktualizovat.
- Potřebujete-li `-full.bin` pro své zařízení, napište týmu MT_SW a sdělte jim, jaký hardware máte.

Stejné informace se zobrazí na obrazovce Aktualizace firmwaru, když u ESP32 zvolíte **Místní soubor**.

### ESP32 přes USB (Android a počítač)

**Volba a nástroje:** „Aktualizace softwaru“ nebo „Úplná instalace“; pokročilé nastavení je za ozubeným kolečkem.

**Nástroje pro ESP32 (Android a počítač).** Automatická záloha nastavení před nahráním (lze vypnout), kontrola, že soubor se vejde do oddílu, úplná záloha paměti do souboru, informace o čipu a sériový monitor. Na zařízení nebylo vyzkoušeno. Zálohy obsahují klíče zařízení, nesdílejte je.

**Další možnosti USB pro ESP32.** Za ozubeným kolečkem pro ESP32: komprimované nahrávání (ve výchozím stavu zapnuto), rychlost až 921600, předvyplněné adresy pro další soubory a vymazání paměti s potvrzením. Velikost flash paměti se čte z čipu. Na zařízení nebylo vyzkoušeno.

**Čistá instalace z vydání přes USB.** Když je zapnutá úplná instalace, aplikace si sama stáhne soubor .factory.bin zařízení. Na zařízení nebylo vyzkoušeno.

Připojte zařízení kabelem a připojte se k němu přes USB. Běžný soubor aplikace zapíše jen aplikaci. Továrních a úplných souborů se týká volba „Úplná instalace“. Pokročilý režim umožňuje zadat adresu, další soubory, vymazání paměti (jen u úplné instalace) a rychlejší zápis. iPhone/iPad to neumožňují.

### Aktualizace USB v aplikaci

Když je uzel nRF52 nebo RP2040 připojen přes **USB/sériový port** (místo Bluetooth), obrazovka Aktualizace firmwaru nabídne **Přenos souborů přes USB**. Aplikace restartuje zařízení do režimu aktualizace a potom zobrazí **Aktualizace přes USB** jako očíslované kroky: první, uvedení rádia do režimu aktualizace, je už hotový, a **Vybrat jednotku** vyžádá jednotku zařízení, potom aplikace na ni zapíše soubor `.uf2`. Na počítači tento krok říká **Uložit firmware** a soubor uloží přes výběr souboru. Tato volba se objeví jen u připojení USB/sériovým portem. Přes Bluetooth nedostupná a uzly ESP32 v aplikaci nemají cestu aktualizace přes USB.

![Aktualizace přes USB jako očíslované kroky, tak jak je zobrazuje počítač](../../assets/screenshots/firmware_usb_steps.png)

Webová aplikace provádí stejnou aktualizaci přes Web Serial: restartuje uzel do režimu DFU a uloží `.uf2` přes uložovací dialog prohlížeče; tam vyberte jednotku DFU uzlu. Pokud prohlížeč uložovací dialog nemá, soubor se místo toho stáhne a aktualizace se dokončí až tehdy, když ho zkopírujete na tuto jednotku. Je to jediná aktualizace, kterou webová aplikace nabízí; aktualizace přes Bluetooth a uzly ESP32 vyžadují aplikaci pro Android nebo počítač, nebo [webový flasher](https://flasher.meshtastic.org). Seznam vydání se stahuje jen na webech, které hostitel firmwaru povoluje, takže vlastní kopie webové aplikace se aktualizuje z místního souboru.

Dodavatelský bootloader nRF dodaný jako `.zip` (např. RAK WisBlock RAK4631) se na jednotku nedá zkopírovat. Použijte aktualizaci bootloaderu v aplikaci, nebo soubor `.zip` nahrajte sériovým DFU nástrojem, například `adafruit-nrfutil`. Bootloader dodaný jako `update-....uf2` **lze** nainstalovat zkopírováním na jednotku; tak funguje samotná aktualizace bootloaderu v aplikaci. Aplikace zobrazí nápovědu, když platí cesta jen přes sériový port.

### Tovární vymazání a aktualizace bootloaderu

Na připojení **USB/sériovým portem** lze zařízení nRF52 a RP2040 vymazat jako součást aktualizace — to je volba **Vymazat zařízení při aktualizaci** popsaná výše na této stránce. Zařízení nRF52 navíc nabízejí **Aktualizovat bootloader**, pokud je pro desku zveřejněn novější bootloader; zařízení RP2040 žádný bootloader Adafruit nepoužívají, takže tuto volbu nikdy nevidí. Aktualizace nainstaluje [Meshtastic nRF52 Bootloader](https://github.com/meshtastic/nRF52_Bootloader) vydání uvedené na kartě.

Obojí funguje na Androidu i na počítači (na počítači vyberete složku jednotky zařízení). iPhone/iPad to nemají — na počítači použijte [webový flasher](https://flasher.meshtastic.org).

Před oběma zvolte verzi firmwaru: aplikace obě volby skryje, dokud se nevybere vydání, protože firmware se po vymazání zařízení nebo zápisu nového bootloaderu znovu nainstaluje.

Vymazání přes USB i aktualizace bootloaderu zapisují dva soubory po sobě, takže vás aplikace dvakrát požádá o výběr aktualizační jednotky zařízení: jednou pro obraz vymazání nebo bootloaderu, pak znovu pro firmware. Každý průchod zobrazuje své očíslované kroky. Vymazání začne hned, jakmile klepnete na **Vybrat jednotku** a jednotku vyberete; aktualizace bootloaderu nejdříve zobrazí nainstalovanou a nejnovější verzi a nic se nezapíše, dokud neklepnete na **Nainstalovat bootloader**. **Přeskočit** přeinstaluje firmware bez něj.

Aplikace z jednotky, kterou vyberete, přečte soubor `INFO_UF2.TXT`, aby potvrdila, že jde opravdu o aktualizační jednotku zařízení, a před zápisem rozpoznala desku.

U aktualizace bootloaderu aplikace z `INFO_UF2.TXT` také přečte nainstalovanou verzi bootloaderu a před zápisem ji zobrazí vedle nejnovějšího vydání. Pokud běžící firmware neuvádí svůj bootloader, nainstalovaná verze se objeví až poté, co se zařízení restartuje do režimu aktualizace. Pokud se obě verze shodují, bootloader zůstane beze změny: klepněte na **Další** a firmware se přeinstaluje. Jinak zvolte **Nainstalovat bootloader**, aby se zapsal, nebo **Přeskočit**, aby se firmware přeinstaloval bez změny bootloaderu.

![Nainstalovaný a nejnovější bootloader před jakýmkoli zápisem](../../assets/screenshots/firmware_bootloader_review.png)

U nRF52 musí aplikace ještě před startem znát, jaký zásobník Bluetooth vaše zařízení používá, protože bootloader nemůže přečíst, dokud se zařízení nerestartuje. Pokud zásobník nedokáže potvrdit, vymazání odmítne a odkáže vás na [webový flasher](https://flasher.meshtastic.org). Ve webovém flasheru může výběr špatného zásobníku Bluetooth způsobit, že uzel půjde obnovit jen hardwarovým programátorem.

Jakmile je jednotka čitelná, způsob vymazání zařízení nRF52 závisí na jeho bootloaderu:

- **Novější bootloadery se maží samy.** Bootloader, který v `INFO_UF2.TXT` oznamuje podporu továrního vymazání (OTAFIX 2.4 a novější), přijme jediný souborový vymazávací obraz nezávislý na desce. Bootloader smaže vaše nastavení, kanály, klíče a uložený seznam uzlů sám, ponechá nainstalovaný firmware na místě a za jednu či dvě sekundy se vrátí jako aktualizační jednotka pro soubor firmwaru. Na této cestě není žádná volba zásobníku Bluetooth, kterou by šlo zvolit špatně.
- **Starší bootloadery potřebují vymazání specifické pro zásobník Bluetooth.** U nich aplikace zapíše malý vymazávací program odpovídající zásobníku Bluetooth vašeho zařízení a potom jej spustí přes sériový port. Pokud jednotka hlásí jiný zásobník, než se očekávalo, aplikace odmítne a nebude hádat.

Aplikace vybere cestu podle toho, co jednotka hlásí; vy ji nevybíráte.

Stejně jako přes Bluetooth se u **Aktualizovat bootloader** zeptá, který bootloader nainstalovat (viz níže) a co vrátit zpět: **váš vlastní soubor .uf2** nebo oficiální vydání, které se zapíše jen tehdy, když ho zvolíte, a to až po varování.

### Verze bootloaderu a aktualizace přes Bluetooth

Uzel nRF52 s firmwarem, který hlásí verzi svého bootloaderu, ji zobrazuje při běhu. Karta zařízení na obrazovce firmwaru pak ukáže řádek **Bootloader** s nejnovějším vydáním vedle, a to na jakémkoli připojení. Každý bootloader před verzí 2.6.0 hlásí stejnou hodnotu, takže tyto ukazují **Bootloader: starší než 2.6.0**. Uzel, který žádnou verzi nehlásí, žádný řádek nezobrazí.

Obrazovka nabídne **Aktualizovat bootloader** přes Bluetooth, když platí všechny tyto podmínky:

- uzel je připojen přes Bluetooth

Po klepnutí na tlačítko vyberete, **který bootloader** nainstalovat:

- **Nejnovější verze** (výchozí). Pokud ji zařízení už má, nic se nezapíše.
- **Jiná verze**, včetně starších, ze seznamu vydání načteného z internetu; stažení se ověří kontrolním součtem.
- **Vlastní soubor bootloaderu**: `.zip` přes Bluetooth, `.uf2` přes USB.

Poslední stažený balíček bootloaderu zůstává v aplikaci: stejný lze nainstalovat znovu bez internetu a seznam verzí z posledního stahování zůstává k dispozici. Původní firmware se stále stahuje z internetu.

Na obrazovce aktualizace **Uložené bootloadery** uchovává balíčky pro až 5 modelů (jedna verze na model) pro místa bez internetu. Uložený balíček se použije automaticky. Když vyjde novější verze, **Aktualizovat** stáhne novou verzi pro uložené modely, **Nahradit** vymění model za jiný a **Smazat** uvolní místo. Vlastní soubor firmwaru přineste sami.

Při ukládání vyberete **model a verzi**. Když vyjde novější, obrazovka aktualizace se zeptá, zda ji stáhnout pro všechny uložené modely, pro jeden, nebo teď ne. **Bootloader ručně** (domácí deska nRF52 nebo deska bez známého modelu) vám umožní vybrat model a verzi, stáhnout je jednou nebo uložit a nainstalovat vlastním souborem firmwaru. Název modelu se pak nekontroluje: špatná volba může zařízení trvale zablokovat.

**nRF kabelem** (Android a počítač): u zařízení nRF52, připojeného nebo vybraného ze seznamu, obrazovka aktualizace nabídne **Aktualizovat bootloader** a **Vymazat** (jen vymazat, nebo vymazat a nainstalovat firmware). Aplikace sama restartuje zařízení do režimu aktualizace (připojeného, nebo vybraného ze seznamu portů); pokud se žádná jednotka neobjeví, dvakrát stiskněte RESET. Potom vyberte jednotku. Přes Bluetooth lze bootloader nainstalovat i na zařízení vybrané bez připojení (**Aktualizovat bootloader**).

**Vymazání nRF52 přes Bluetooth (všechny verze).** Tlačítko **Vymazat** funguje i přes Bluetooth, také na iPhone/iPad a bez internetu: aplikace pošle svůj malý program, který na nRF52840 smaže nastavení, kanály, klíče, seznam uzlů a párování, a potom nainstaluje firmware nebo nechá zařízení v režimu aktualizace. Bootloader se nemění; externí paměť se nemaže. Před každým vymazáním (i kabelem) se aplikace zeptá ještě jednou a musíte zaškrtnout políčko. Na zařízení nebylo vyzkoušeno.

Aktualizace: restart zařízení během zápisu na jednotku se už nehlásí jako chyba; nápověda žádá odpojit USB během aktualizace bootloaderu. Kvalita vzduchu: indexy VOC a NOx.

Až 5 oficiálních vydání firmwaru lze uložit pro terén pod ozubeným kolečkem na obrazovce aktualizace; kabelem aplikace nabídne instalaci firmwaru po bootloaderu.

Vymazávací soubory se ukládají spolu s bootloadery pod ozubeným kolečkem.

Obrazovka má jedno tlačítko **Aktualizovat bootloader**; výběr modelu a verze ručně se otevře z jeho okna (přes Bluetooth ihned). **Vymazat** je zešedlé, když ho nelze použít.

Přes Bluetooth tlačítko **Aktualizovat bootloader** restartuje zařízení do režimu aktualizace samo (všechny verze).

Uložené bootloadery se otevřou z **ozubeného kolečka** v horní liště obrazovky aktualizace, u libovolného zařízení (i ESP32) nebo bez něj.

**Varování:** špatný, poškozený nebo starší bootloader může zařízení natrvalo zablokovat. Jiná verze nebo vlastní soubor vyžaduje volbu „Rozumím riziku“. Aplikace nedokáže ověřit, že váš vlastní soubor sedí k desce.

Aplikace také po bootloaderu zeptá, co nainstalovat: **váš vlastní soubor OTA .zip** nebo původní vydání. Původní se nainstaluje jen tehdy, když ho zvolíte, a to až po varování, že jiný firmware (např. MT_SW_FIRMWARE) ztratí některé funkce. Pokud zařízení běží na firmwaru novějším než oficiální, nabízí se jen váš vlastní soubor.

Před zahájením odpojte kabel USB. Když je kabel připojen, nový bootloader se objeví jako jednotka pro aktualizaci, ne přes Bluetooth, a aplikace nemůže firmware odeslat.

Aplikace odešle nový bootloader přes Bluetooth a potom nainstaluje váš soubor nebo původní vydání, protože zápis bootloaderu ho smaže. Celá aktualizace trvá asi 10 minut. Poté řádek **Bootloader** ukáže nejnovější vydání.

Před zápisem aplikace ověří stažení a z bootloaderu přečte název desky. Pokud balíček neprojde ověřením, nic se nezapíše. Přes Bluetooth aktualizace funguje jen na bootloaderu, který používá Legacy DFU. U jakéhokoli jiného se aktualizace zastaví bez zápisu a aplikace se pokusí vrátit uzel k jeho firmwaru. Pokud zůstane v režimu aktualizace, viz [Aktualizace uvízla](#aktualizace-uvízla). Pokud bootloader uvádí jinou desku, nebo žádnou, nic se nezapíše a uzel se restartuje do svého firmwaru.

Uzel, který se po zápisu bootloaderu nevrátí přes Bluetooth, lze dokončit kterýmkoli způsobem: nainstalujte firmware z jeho aktualizační jednotky přes USB, nebo ho odpojte, resetujte a na záložce **Připojení** použijte **Pokračovat v aktualizaci firmwaru**.

### Co dělá bootloader nRF52

Meshtastic nRF52 Bootloader ve verzi 2.6.0 a novější dělá během běhu aktualizační jednotky následující.

- **Záloha.** `CURRENT.UF2` na jednotce je kopie nainstalovaného firmwaru. Zkopírujte ho pryč pro zálohu, nebo zpět na jednotku pro přeinstalaci.
- **Obrazovka.** U uzlu s obrazovkou se v názvu zobrazí BOOTLOADER, ERASE, WRONG FILE nebo NO FIRMWARE a průběh kopírování ukazuje ukazatel.
- **Hlášení chyby.** Po chybě bootloader ji zaznamená jednou a aplikace při prvním čtení jednotky během aktualizace přes USB zobrazí **Bootloader nahlásil chybu:** s hodnotami `id`, `pc` a `info`.
- **Špatný soubor.** Soubor firmwaru, který deska nemůže přijmout, je odmítnut jako WRONG FILE.
- **Přerušené kopírování.** Když se kabel během kopírování vytáhne, uzel nemá firmware. Znovu ho zapojte a firmware zkopírujte ještě jednou.
- **Nečinnost.** Po 6 minutách bez aktivity aktualizace uzel s firmwarem nastartuje tento firmware. Uzel bez firmwaru čeká dál.
- **Desky s jedním tlačítkem.** T1000-E a MeshTracker X1 nemají tlačítko reset. Při zapínání uzlu podržte tlačítko asi 3 sekundy, aby přešel do režimu aktualizace. Vysunutím jednotky z počítače odejdete bez kopírování souboru. Aktualizace USB v aplikaci žádné tlačítko nepotřebuje.

### Další možnosti nahrávání

Pro obnovu nebo když nejsou k dispozici OTA ani USB v aplikaci:
- Použijte [webový flasher Meshtastic](https://flasher.meshtastic.org)
- Nebo nástroj [Meshtastic CLI](https://meshtastic.org/docs/getting-started/flashing-firmware) na počítači

## Verzní kanály

| Kanál | Popis |
|---------|-------------|
| Stabilní | Doporučeno pro většinu uživatelů; otestovaná vydání |
| Alfa | Předběžná vydání; mohou obsahovat chyby |
| Místní soubor | Nahrajte firmwarový soubor, který vyberete sami, místo staženého vydání. Tlačítko říká **Vybrat místní soubor** a aplikace před nahráním požádá o potvrzení názvu souboru |

## Kontrolní seznam před aktualizací

Před aktualizací:
- [ ] Baterie nad 50 %, doporučeno. Aplikace sama odmítne aktualizaci spustit, jen když uzel hlásí 10 % nebo méně
- [ ] Stabilní připojení přes způsob, kterým aktualizujete: Bluetooth, Wi-Fi nebo USB
- [ ] Poznamenejte si aktuální nastavení (při větších změnách verze se mohou resetovat)
- [ ] Zkontrolujte poznámky k vydání kvůli nekompatibilním změnám
- [ ] Aktualizujte samotnou aplikaci MT_SW, před aktualizací firmwaru nebo spolu s ní, aby byla zajištěna kompatibilita

## Po aktualizaci

Poté, co se firmware zapíše, aplikace aktualizaci ověří a čeká, až se zařízení vrátí online:

![Restartování rádia, zatímco aplikace čeká na opětovné připojení](../../assets/screenshots/firmware_verifying.png)

Jakmile aktualizace uspěje:
- Uzel se sám restartuje
- Připojení přes Bluetooth se obnoví
- Ověřte, že vaše nastavení zůstala zachována
- Potvrďte novou verzi na kartě rádia nahoře na obrazovce Aktualizace firmwaru — zobrazí se také na detailu uzlu a na obrazovce Připojení

![Aktualizace firmwaru proběhla úspěšně](../../assets/screenshots/firmware_success.png)

## Řešení potíží

### Aktualizace uvízla

Pokud aktualizace vypadá zamrzle:
- Počkejte minutu. Po zápisu obrazu aplikace čeká až **60 sekund**, než se uzel vrátí a nahlásí novou verzi, takže pauza v kroku ověření je normální.
- Pokud je to stále uvízlé, vypněte uzel a znovu zapněte.
- Aktualizaci zkuste znovu.

Zpráva **Ověření vypršelo. Zařízení se včas znovu nepřipojilo.** znamená, že obraz byl zapsán, ale uzel se nevrátil v tomto časovém okně. **Zkusit znovu** počká na uzel znovu, aniž by cokoli zapsala, a **Hotovo** opustí obrazovku. Pokud se uzel stále nevrátí, vypněte jej a znovu zapněte, pak znovu otevřete obrazovku Aktualizace firmwaru a před opakováním aktualizace zkontrolujte verzi na kartě rádia.

### Aktualizace neskončila

Když se aktualizace zastaví, obrazovka zobrazí **Aktualizace neskončila** s tím, co dělat dál. Pokud je jediným vysvětlením technická chyba, napíše, že se aktualizace zastavila dříve, než se dokončila, a **Podrobnosti** zobrazí tuto chybu. **Zkusit znovu** zkontroluje uzel znovu; pokud aktualizace přes Bluetooth nechala uzel čekat v režimu aktualizace, obrazovka místo toho nabídne obnovovací aktualizaci.

![Chyba aktualizace firmwaru](../../assets/screenshots/firmware_error.png)

### Rádio nepřešlo do režimu aktualizace

Rádio nRF52 s bootloaderem starším než 2.6.0 se často po požadavku aktualizace přes Bluetooth na čekání v režimu aktualizace restartuje rovnou zpět do svého firmwaru. Obrazovka to uvede, když platí všechny tyto podmínky: rádio přijalo požadavek na restart od aktualizace přes Bluetooth, žádné skenování ho potom nenašlo v režimu aktualizace, jeho bootloader je starší než 2.6.0 nebo není hlášen, a aplikace má pro danou desku novější bootloader. Aktualizujte bootloader přes USB a potom zkuste aktualizaci přes Bluetooth znovu: na Androidu připojte rádio k aplikaci kabelem a na obrazovce **Aktualizace firmwaru** klepněte na **Aktualizovat bootloader**; z počítače postupujte podle [Aktualizace bootloaderu nRF52](https://meshtastic.org/docs/getting-started/flashing-firmware/nrf52/update-nrf52-bootloader/), kterého průvodce **Zjistit více** otevře. Pokud je bootloader už aktuální, v nastavení Bluetooth telefonu zapomeňte rádio, spárujte je znovu a zkuste to znovu: zastaralé párování jej také může zdržet v režimu aktualizace.

### Rádio se po aktualizaci nespustí

Aktualizace přes Bluetooth, která se zastaví uprostřed, může nechat uzel čekat v režimu bootloaderu. Když je aplikace odpojena, záložka **Připojení** pak zobrazí kartu **Dokončit aktualizaci** s názvem uzlu. Klepněte na **Pokračovat v aktualizaci firmwaru** a nechte uzel v dosahu, aby ho aplikace mohla znovu nahrát, nebo kartu zavřete, pokud aktualizaci z telefonu dokončit nejde.

Pokud vám aplikace řekla, že aktualizaci přes Bluetooth nelze dokončit, postupujte podle jejího pokynu: připojte uzel přes USB a uložte firmware na jeho aktualizační jednotku. Sériový DFU nástroj, například `adafruit-nrfutil`, funguje také z počítače. Standardní bootloader nRF nedokáže spolehlivě dokončit přerušenou aktualizaci přes vzduch.

U Meshtastic nRF52 Bootloader 2.6.0 a novějšího může přerušená aktualizace přes Bluetooth začít znovu a to, kde uzel čeká, závisí na jeho napájení:

- Na baterii čeká na aktualizaci přes Bluetooth, takže **Pokračovat v aktualizaci firmwaru** ho dosáhne.
- Připojený k počítači ukáže NO FIRMWARE a objeví se jako jeho aktualizační jednotka, ne přes Bluetooth. Zkopírujte soubor `.uf2` firmwaru pro vaši desku na jednotku, nebo použijte [webový flasher](https://flasher.meshtastic.org). Pro pokračování přes Bluetooth ho odpojte. Aktualizace přes USB v aplikaci zde nemůže začít.

Jinak, pokud se uzel nespustí:
1. Zkuste připojení přes USB k počítači
2. Použijte webový flasher v režimu obnovy/DFU
3. Nahrajte ověřenou funkční verzi firmwaru
4. Zkontrolujte Discord původního projektu, kde jsou postupy obnovy pro dané zařízení

### Varování o kompatibilitě

Při připojení aplikace porovná firmware uzlu se dvěma prahy a na každý reaguje jinak:

| Verze firmwaru | Co uvidíte | Co se stane |
|---|---|---|
| Nižší než **2.3.15** | **Vyžadována aktualizace firmwaru.** | Aplikace se od uzlu odpojí. S tak starým firmwarem nepracuje. |
| od **2.3.15** do, bez včetně, **2.5.14** | **Vyžadována aktualizace firmwaru** | Uzel zůstane připojen, ale dialog blokuje zbytek aplikace, dokud se firmware neaktualizuje. Uvádí nainstalovanou, minimální a nejnovější stabilní verzi. **Aktualizovat firmware** otevře obrazovku Aktualizace firmwaru; **Odpojit** uzel odpojí. |
| **2.5.14** nebo novější | Nic | — |

Řetězec verze, který aplikace nedokáže přečíst, se ignoruje a nebere se jako příliš stará, takže přechodné čtení nikdy neodpojí funkční uzel.

## Související témata

- [Připojení](connections) — opětovné připojení po aktualizaci firmwaru
- [Návod k nahrávání firmwaru](https://meshtastic.org/docs/getting-started/flashing-firmware) — kompletní postup nahrávání firmwaru na meshtastic.org
- [Podporovaná zařízení](https://meshtastic.org/docs/hardware/devices) — ověření kompatibility firmwaru podle zařízení
- [FAQ](https://meshtastic.org/docs/faq/) — časté otázky na meshtastic.org
