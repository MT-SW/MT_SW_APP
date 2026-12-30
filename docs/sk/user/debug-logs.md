---
title: Ladiace protokoly
parent: Používateľská príručka
nav_order: 22
last_updated: 2026-12-27
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Ladiace protokoly

Keď sa niečo správa chybne, ladiace protokoly aplikácie sú najužitočnejšia vec, akú môžete priložiť k hláseniu chyby. MT_SW ich dokáže zachytiť **za vás, priamo v aplikácii** — na ich zber nepotrebujete `adb` ani žiadne nástroje pre počítač.

Otvorte **Ladiaci panel** cez **Nastavenia → Rozšírené → Ladiaci panel**.

Ak zakladáte hlásenie, exportujte si protokoly (pozri [Export](#export)) a priložte súbor `.txt` k hláseniu: chyby MT_SW hláste cez **Nastavenia → Nahlásiť chybu alebo nápad** (náš Discord, skupiny a mesh); iba keď sa chyba vyskytne aj v pôvodnej aplikácii, môžete ju nahlásiť v [zozname problémov Meshtastic-Android](https://github.com/meshtastic/Meshtastic-Android/issues). Zachytený záznam, ktorý pokrýva moment, keď problém nastal, premení „nefunguje to“ na niečo, čo vývojár naozaj dokáže vysledovať.

## Tri karty

Ladiaci panel má štyri záložky (**Protokoly zariadenia** je doplnok MT_SW):

- **Pakety** — dekódovaná sieťová komunikácia mesh, ktorú váš uzol odoslal a prijal (správy na úrovni protokolu). Užitočné na diagnostiku správania mesh a smerovania.
- **Protokoly aplikácie** — diagnostický protokol samotnej aplikácie (Androidový _logcat_), vrátane varovaní, chýb a výpisov zásobníka z aplikácie. Zvyčajne to hlásenie chyby potrebuje.
- **Protokoly zariadenia** — živé protokoly, ktoré posiela samotné rádio (rovnaké ako na jeho sériovom porte), s hľadaním, farbami úrovní a exportom. Najprv zapnite „Ladiace protokoly“ v bezpečnostných nastaveniach zariadenia. Cez Bluetooth funguje s ľubovoľným firmvérom; cez Wi-Fi a USB iba s firmvérom MT_SW.
- **Zrkadlo** — živý pohľad na displej pripojeného uzla s diaľkovým ovládaním; pozri [Zrkadlo](#zrkadlo).

Záložky **Pakety** a **Protokoly aplikácie** majú každá vlastné tlačidlo **export** a vytvárajú vlastný súbor, takže si môžete vziať, ktorý je relevantný — alebo oba.

## Prezeranie paketov

Karta **Packets** (Pakety) zobrazuje každý zaznamenaný paket; klepnutím ho rozbalíte, vrátane dekódovaného obsahu, ak nejaký je. Pod jeho typom záznam ukazuje, ako bolo rádio pripojené (**Bluetooth**, **Network**, **Serial** alebo **Demo Mode**) a kedy sa spojenie začalo, a pri pakete, ktorý rádio prijalo skôr, než sa aplikácia pripojila, aj **Replayed by the radio**. Záznamy zaznamenané verziou pred 2.8.7 tieto údaje nezobrazujú.

- **Hľadanie** — napíšte do **Hľadať v protokoloch…** a zvýraznia sa zhody; šípkami medzi nimi prechádzate.
- **Filtre** — pridajte vlastné textové filtre, alebo vyberte z **Predvolených filtrov**: vaše vlastné ID uzla, všesmerovú adresu `!ffffffff`, `decoded`, dnešný dátum a názov každého portu. Prepínač zhody určuje, či sa zhoduje ktorýkoľvek filter, alebo všetky.
- **Settings** (Nastavenia) — ikona ozubeného kolieska zobrazuje **Packet log** (Záznam paketov): od jednej hodiny do roka, **Keep forever** (Uchovávať navždy) alebo **Don't store** (Neukladať). Posledná možnosť po potvrdení vymaže uložené pakety všetkých rádií a nové neukladá. Opätovný výber obdobia záznam znovu zapne. Z tohto záznamu sa tvoria grafy uzlov, trasy pozície a traceroute.
- **Clear Logs** (Vymazať záznamy) — ikona koša po potvrdení vymaže uložené pakety všetkých rádií. Nové pakety sa stále ukladajú.

V aplikáciách pre Android a počítač má každé rádio vlastný záznam paketov. **Clear Logs** a **Don't store** vymažú všetky. Kratšie obdobie sa okamžite uplatní na rádio, ktoré používate, a na záznam iného rádia do asi jednej hodiny od prepnutia naň.

## Prezeranie protokolov aplikácie

Záložka **Protokoly aplikácie** zobrazuje najnovšie riadky protokolu iba z **tejto aplikácie** — nikdy z iných aplikácií v telefóne.

- **Hľadanie** — napíšte do vyhľadávacieho poľa, aby ste filtrovali na zodpovedajúce riadky.
- **Filter úrovne** — čipy **V / D / I / W / E** prepínajú riadky Verbose, Debug, Info, Warn a Error. Ťuknutím na úroveň ju skryjete; ďalším ťuknutím ju vrátite. Riadky Fatal sa zobrazujú vždy.
- **Obnoviť** — ikona obnovenia znovu načíta najnovšie protokoly.

Riadky chýb a varovaní sú zafarbené, aby problémy vynikli.

## Zrkadlo

Záložka **Zrkadlo** zobrazuje displej pripojeného uzla. Bez pripojenia hovorí **Nie je pripojené k zariadeniu.**, a keď uzol nehlási displej, **Zrkadlenie obrazovky vyžaduje novší firmvér**; smerové tlačidlá v tom prípade stále posielajú klávesy.

- **Zrkadlo vypnuté / Zrkadlenie** — prepínač streamuje obrazovku nepretržite a **Obnoviť** načíta jeden snímok. Na e-ink displeji dávajte prednosť **Obnoviť**, lebo obrazovka sa aktualizuje pomaly.
- **Smerové tlačidlá** — šípky, **OK** a **Späť** stlačia tlačidlá uzla.
- **Klávesnica** — čip **Klávesnica** zachytáva klávesy: šípky navigujú, Enter je OK, Esc je späť a napísaný text sa dostane do uzla. Na uzle bez dotykového panela ťuknutie na zrkadlený obraz tiež prepína klávesnicu. Na uzle s dotykom ťuknutie alebo podržanie prstu na obraze pošle dotyk a potiahnutie pošle jeden smer.

Zrkadlenie sa zastaví, keď opustíte záložku, a ovládacie prvky sú na spravovanom uzle vypnuté.

Zrkadlenie vyžaduje firmvér novší ako 2.8.2 na uzle s BaseUI. Uzly InkHUD sa nedajú zrkadliť a uzly Meshtastic UI (MUI) iba s firmvérom zostaveným so zrkadlením MUI, ktoré žiadne vydanie nezapína, a iba na doskách, ktoré vedia bežať aj na BaseUI. Uzol MUI streamuje do jedného spojenia naraz, takže druhá aplikácia nedostane obraz, kým sa prvá nezastaví.

## Export

Ťuknutím na ikonu **sťahovania** uložíte aktuálne protokoly do súboru. Aplikácia najprv zobrazí varovanie o tom, čo súbor obsahuje — potvrďte ho a potom vyberte, kam súbor pôjde, cez systémový výber súborov. Súbor je pomenovaný časovou pečiatkou (napríklad `meshtastic_logcat_20260701_143312.txt`), takže opakované exporty si nikdy neprepíšu. Rovnaké varovanie chráni aj export záložky **Pakety**. Po varovaní aplikácia pýta formát: text alebo JSON (rovnaké údaje, bez kľúčov a hesiel, v štruktúrovanej podobe) pre protokoly paketov, protokoly zariadenia a logcat.

Veľký záznam paketov sa ukladá chvíľu. Ak sa export **Packets** zastaví uprostred, súbor končí riadkom **Export stopped early: older entries are missing** (Export zastavený predčasne: chýbajú staršie záznamy). Exportujte znova, aby ste získali celý záznam.

Priložte ten súbor k hláseniu (pozri vyššie, kam ho poslať).

> 🔒 **Ochrana súkromia:** Exporty automaticky **zakryjú** súkromné kľúče, kľúče správcu, relačné prístupové kódy a kanálové PSK a potláčajú surové bajty paketov. Všetko ostatné zostáva — súbor môže obsahovať text vašich správ, presné polohy a údaje o uzloch. Prečítajte si ho pred verejným zdieľaním a ak máte pochybnosti, zdieľajte ho súkromne.

## Počítač

Aplikácia pre počítač nemá systémový logcat, takže záložka **Protokoly aplikácie** zobrazuje namiesto toho zachytený výstup protokolu samotnej aplikácie. Hľadanie, filtrovanie a export fungujú rovnako. Vydané zostavy zachytávajú riadky Info, Warn a Error; riadky Verbose a Debug sa zobrazia iba vo vývojových zostavách.

## Súvisiace témy

- [Pomoc a dokumentácia v aplikácii](help-and-docs) — čítanie tejto dokumentácie offline v aplikácii
- [Pripojenia](connections) — ak je problém v tom, že sa vôbec pripojiť k uzlu
