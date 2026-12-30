---
title: Ladicí logy
parent: Průvodce uživatele
nav_order: 22
last_updated: 2026-12-27
description: Zobrazte a exportujte vlastní ladicí logy aplikace přímo v ní a připojte záznam k hlášení chyby, které pomůže najít příčinu — bez adb.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Ladicí logy

Když se něco chová špatně, jsou ladicí logy aplikace tím nejužitečnějším, co můžete připojit k hlášení chyby. MT_SW je dokáže zaznamenat **za vás, přímo v aplikaci** — k jejich sběru nepotřebujete `adb` ani žádné nástroje pro počítač.

Otevřete **Panel ladění** v **Nastavení → Pokročilé → Panel ladění**.

Pokud zakládáte hlášení problému, exportujte své logy (viz [Export](#export)) a soubor `.txt` připojte ke svému hlášení: chyby MT_SW hlaste přes **Nastavení → Nahlásit chybu nebo nápad** (náš Discord, skupiny a mesh); na [sledovači problémů Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues) můžete nahlásit jen případy, kdy se chyba vyskytuje i v původní aplikaci. Záznam logu, který pokrývá okamžik, kdy problém nastal, změní „nefunguje to“ na něco, co vývojář může skutečně dohledat.

## Tři záložky

Panel ladění má čtyři záložky (**Logy zařízení** je přídavek MT_SW):

- **Pakety** — dekódovaný provoz mesh, který váš uzel odeslal a přijal (zprávy na úrovni protokolu). Užitečné při diagnostice chování mesh a směrování.
- **Logy aplikace** — vlastní diagnostický log aplikace (Android *logcat*), včetně varování, chyb a výpisů zásobníku z aplikace samotné. Obvykle to je to, co hlášení chyby potřebuje.
- **Logy zařízení** — živé logy, které posílá samotné rádio (stejné jako na jeho sériovém portu), s hledáním, barvami úrovní a exportem. Nejdřív zapněte „Ladicí logy“ v nastavení zabezpečení zařízení. Přes Bluetooth funguje s jakýmkoli firmwarem; přes Wi-Fi a USB jen s firmwarem MT_SW.
- **Zrcadlo** — živý pohled na obrazovku připojeného uzlu s dálkovým ovládáním; viz [Zrcadlo](#zrcadlo).

Záložky **Pakety** a **Logy aplikace** mají každá vlastní tlačítko **exportu** a vytváří vlastní soubor, takže můžete vzít tu, která je relevantní, nebo obě.

## Zobrazení paketů

Záložka **Pakety** vypisuje každý zaznamenaný paket; klepnutím na něj ho rozbalíte, včetně jeho dekódovaného obsahu, je-li k dispozici. Pod jeho typem záznam ukazuje, jak bylo rádio připojeno (**Bluetooth**, **Network**, **Serial** nebo **Demo Mode**) a kdy to připojení začalo, a u paketu, který rádio zachytilo dříve, než se k němu aplikace připojila, **Přehráno rádiem**. Záznamy zapsané verzí před 2.8.7 tyto údaje nezobrazují.

- **Hledání** — napište do **Hledat v logech…** a zvýrazní se shody; mezi nimi přecházejte šipkami.
- **Filtry** — přidejte vlastní textové filtry, nebo vyberte z **Předvolených filtrů**: ID vašeho uzlu, vysílací adresu `!ffffffff`, `decoded`, dnešní datum a každý název portu. Přepínač shody přepíná mezi shodou s libovolným filtrem a shodou se všemi.
- **Nastavení** — ikona ozubeného kola ukazuje **Záznam paketů**: od jedné hodiny po rok, **Uchovat navždy**, nebo **Neukládat**, což po potvrzení smaže uložené pakety všech rádií a žádné nové neukládá. Opětovné zvolení období log znovu zapne. Podle tohoto záznamu se sestavují grafy uzlů, trasy poloh a traceroute.
- **Vymazat záznamy** — ikona koše po potvrzení odstraní uložené pakety všech rádií. Nové pakety se nadále ukládají.

V aplikacích pro Android a počítač má každé rádio vlastní záznam paketů. **Vymazat záznamy** a **Neukládat** je vymažou všechny. Kratší období se okamžitě použije na rádio, které právě používáte, a na záznam jiného rádia zhruba do hodiny po přepnutí na něj.

## Zobrazení logů aplikace

Záložka **Logy aplikace** ukazuje nejnovější řádky logu jen z **této aplikace** — nikdy z jiných aplikací v telefonu.

- **Hledání** — do pole hledání napište text a vyfiltrujete odpovídající řádky.
- **Filtr úrovně** — čipy **V / D / I / W / E** přepínají řádky Verbose, Debug, Info, Warn a Error. Klepnutím na úroveň ji skryjete; dalším klepnutím ji vrátíte. Řádky Fatal se zobrazují vždy.
- **Obnovit** — ikona obnovení znovu načte nejnovější logy.

Řádky chyb a varování jsou obarveny, aby problémy vynikly.

## Zrcadlo

Záložka **Zrcadlo** ukazuje obrazovku připojeného uzlu. Bez připojení se zobrazí **Není připojeno k zařízení.** a když uzel nehlásí displej, zobrazí se **Zrcadlení obrazovky vyžaduje novější firmware**; D-pad i v tom případě posílá klávesy.

- **Zrcadlo vypnuto / Zrcadlení** — přepínač vysílá obrazovku průběžně a **Obnovit** načte jeden snímek. Na e-ink displeji dávejte přednost **Obnovit**, protože se obrazovka aktualizuje pomalu.
- **D-pad** — šipky, **OK** a **Zpět** stisknou tlačítka uzlu.
- **Klávesnice** — čip **Klávesnice** zachytává klávesy: šipky naviguji, Enter je OK, Esc je zpět a napsaný text se dostane do uzlu. U uzlu bez dotykového panelu klepnutí na zrcadlenou obrazovku také přepíná; u uzlu s dotykem klepnutí nebo dlouhý stisk na obraz odešle dotyk a tažení odešle jeden směr.

Zrcadlení se zastaví, když opustíte záložku, a ovládací prvky jsou u spravovaného uzlu vypnuté.

Zrcadlení vyžaduje firmware novější než 2.8.2 na uzlu s BaseUI. Uzly InkHUD zrcadlit nelze a uzly Meshtastic UI (MUI) jen s firmwarem sestaveným s podporou zrcadlení MUI, které žádné vydání nezapíná, a jen na deskách, které umějí běžet i s BaseUI. Uzel MUI streamuje jen na jedno připojení najednou, takže druhá aplikace nedostane obraz, dokud první nepřestane.

## Export

Klepnutím na ikonu **stažení** uložíte aktuální logy do souboru. Aplikace nejdřív ukáže varování o tom, co soubor obsahuje — potvrďte ho a potom vyberte, kam soubor půjde, v systémovém výběru souborů. Soubor je pojmenován časovým razítkem (například `meshtastic_logcat_20260701_143312.txt`), takže se opakované exporty nikdy nepřepíšou. Stejné varování chrání i export záložky **Pakety**. Po varování aplikace požádá o formát: text nebo JSON (stejná data, bez klíčů a hesel, ve strukturované podobě) pro logy paketů, logy zařízení a logcat.

Velký záznam paketů se ukládá chvíli. Pokud se export **Paketů** zastaví uprostřed, soubor končí řádkem **Export byl předčasně zastaven: starší záznamy chybí**. Exportujte znovu, abyste získali celý záznam.

Připojte ten soubor ke svému hlášení (viz výše, kam ho poslat).

> 🔒 **Soukromí:** Exporty automaticky **zakryjí** soukromé klíče, administrátorské klíče, relační přístupové kódy a klíče PSK kanálů a potlačí surové bajty paketů. Vše ostatní zůstává — soubor může obsahovat text vašich zpráv, přesné polohy a údaje o uzlech. Před veřejným sdílením si ho přečtěte a při jakýchkoli pochybnostech sdílejte jen soukromě.

## Počítač

Aplikace pro počítač nemá systémový logcat, takže záložka **Logy aplikace** ukazuje místo toho výstup logu, který aplikace sama zachytila. Hledání, filtrování a export fungují stejně. Vydané sestavy zachycují řádky Info, Warn a Error; řádky Verbose a Debug se objeví jen ve vývojových sestavách.

## Související témata

- [Nápověda a dokumentace v aplikaci](help-and-docs) — čtení této dokumentace offline přímo v aplikaci
- [Připojení](connections) — pokud je problém v tom, že se vůbec nedaří připojit k uzlu
