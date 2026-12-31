---
title: Zprávy a kanály
parent: Uživatelská příručka
nav_order: 3
last_updated: 2026-12-30
description: Posílejte a přijímejte zprávy, spravujte kanály, nastavte šifrování, hledejte v konverzacích a používejte rychlý chat, reakce a akce se zprávami.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Zprávy a kanály

MT_SW podporuje dva způsoby komunikace: **vysílání do kanálu** a **přímé zprávy**.

## Kanály

Kanály jsou sdílené komunikační skupiny. Všechny uzly nastavené na stejný klíč kanálu mohou na tomto kanálu číst a odesílat zprávy.

### Výchozí kanál

Každý uzel mesh má výchozí kanál **LongFast**. Je šifrovaný dobře známým výchozím klíčem, takže jej může číst kdokoli na stejném presetu.

### Zabezpečení kanálu

Každý kanál má ikonu zámku, která ukazuje, jak dobře je chráněn. Klepnutím na ikonu zobrazíte stejné vysvětlení přímo v aplikaci.

| Ikona | Co znamená |
|------|---------------|
| Zelený zavřený zámek | Kanál je bezpečně zašifrován klíčem AES o délce 128 nebo 256 bitů. |
| Žlutý otevřený zámek | Kanál není bezpečně zašifrován — nepoužívá žádný klíč, nebo dobře známý jednobajtový klíč — a nenese přesnou polohu. |
| Červený otevřený zámek | Kanál není bezpečně zašifrován a nese přesná data o poloze. |
| Červený otevřený zámek s výstražným štítkem | Kanál není bezpečně zašifrován, nese přesnou polohu a tato data odesílá přes MQTT na internet. |

Samotná délka klíče ikonu nemění: klíč 128 bitů i klíč 256 bitů zobrazí zelený zámek.

> 🔒 **Bezpečnost:** Pro soukromou komunikaci vždy nastavte jedinečný PSK. Výchozí kanál je záměrně otevřený, aby se noví uživatelé mohli v mesh síti zorientovat — pro cokoli citlivého ale vytvořte samostatný šifrovaný kanál.

### Přidání kanálu

1. Připojte se ke svému uzlu. Položka **Kanály** zůstane šedá, dokud aplikace nemá připojení — viz [Připojení](connections).
2. Přejděte do **Nastavení** a v části **Konfigurace** klepněte na **Kanály**.
3. Klepnutím na tlačítko **+** přidáte kanál. Editor se otevře na novém záznamu.
4. Nastavte název kanálu a **PSK** a zvolte, zda kanál používá odesílání a příjem přes MQTT. Po zadání názvu nového kanálu se pro vás vygeneruje nový 256bitový klíč; ikona obnovení vedle **PSK** vygeneruje další.
5. Klepnutím na **Uložit** zavřete editor. Změna je zatím jen v telefonu.
6. Klepnutím na **Odeslat** dole v seznamu kanálů zapíšete změny do uzlu. **Zrušit** nebo odchod z obrazovky bez klepnutí na **Odeslat** změny zahodí.
7. Volitelně: sdílejte kanály s lidmi, kteří potřebují přístup — viz [Sdílení a import kanálů](#sdílení-a-import-kanálů).

Klepnutím na existující kanál otevřete stejný editor, kde můžete změnit název, PSK, odesílání a příjem přes MQTT a přesnost polohy. U kanálu, který není bezpečně zašifrován, je **Přesná poloha** vypnutá a posuvník přesnosti se zastaví na 15 bitech. Ve firmwaru 2.7.13 nebo novějším má editor také **Ztlumit na rádiu** — pro váš vlastní uzel a při vzdálené správě. Ztlumí zvuk bzučáku, LED a upozornění na obrazovce na rádiu a oznámení ve všech aplikacích připojených k němu, kromě kritického upozornění nebo zprávy, která vás zmiňuje. Zpráva se znakem zvonku stále spustí upozornění zvonkem na rádiu, pokud jsou zapnutá. Na záložce **Zprávy** takový kanál ukazuje ikonu ztlumení a dialog **Ztlumit oznámení** říká, že je ztlumen na rádiu. Sdílený kód kanálu ztlumení nenese a import si zachová ztlumení, která aplikace naposledy přečetla z vašeho uzlu. Každá úprava na této obrazovce — přidání, úprava, smazání nebo přetažení kanálu do nového pořadí — čeká na **Odeslat** stejným způsobem.

### Sdílení a import kanálů

Na obrazovce **Kanály** klepněte na **Sdílet kanály**, zobrazí se QR kód a odkaz pro kanály na vašem uzlu. Na Androidu přiloží sdílení odkazu také QR kód jako obrázek. Na počítači **Uložit QR kód** uloží kód jako PNG, stejně jako v prohlížeči, který text sdílet neumí. Před předáním kódu zvolte, co má udělat na uzlu druhé osoby:

- **Nahradit** přepíše na jejich uzlu všechny kanály vašimi a použije vaše nastavení LoRa.
- **Přidat** ponechá jejich kanály a nastavení LoRa a připojí vaše.

Na Androidu s Bluetooth **Tisk štítku** v tomto dialogu vytiskne kód jako štítek kanálu na štítkové tiskárně Niimbot D110 nebo B1, stejně jako [kontakt se tiskne jako jmenovka](nodes#tisk-jmenovky). Štítek uvádí první kanál, jeho region a preset a říká, zda naskenování kanály přidá, nebo nahradí. Sadu kanálů, jejíž QR kód by se z útržku nedal naskenovat, nelze vytisknout; pro tisk sdílejte méně kanálů.

Chcete-li převzít kanály někoho jiného, použijte tlačítko importu na stejné obrazovce: **Naskenovat QR kód sdílených kanálů**, **Zadat URL sdílených kanálů** nebo na telefonu s NFC **Naskenovat sdílené kanály přes NFC**. Dialog **Importovat kanály** vypíše příchozí kanály. Kód vytvořený s **Nahradit** se otevře s vybraným **Nahradit**, kód vytvořený s **Přidat** nabídne jen **Přidat**. Volba **Nahradit** a **Přidat** jen určuje režim: na vašem uzlu se nic nezmění, dokud neklepnete na **Nahradit kanály** nebo **Přidat kanály**. Kanál, který přeposílá zprávy do MQTT nebo z něj, nebo sdílí vaši polohu, to uvádí na svém řádku.

- **Nahradit** odstraní kanály na vašem uzlu a poté vypíše každé nastavení LoRa, které se změní. Změny odesílání a příjmu, například vypnutí vysílání, jsou první ve vlastní skupině.
- **Přidat** ponechá kanály a nastavení LoRa vašeho uzlu, nechá vás vybrat příchozí kanály, které chcete, a ukáže, kolik kanálových míst je obsazeno. Pokud výběr nesedí, řádek říká, kolik nových kanálů odškrtnout. Jen když je váš uzel plný, můžete odškrtnout kanál, který na něm už je, aby se uvolnilo místo; pak červený řádek říká, kolik vašich kanálů bude odstraněno. Příchozí kanál se stejným názvem jako některý váš, ale s jiným klíčem, je na svém řádku označen.

Název a tlačítka **Zrušit** a potvrzení zůstávají na obrazovce při posouvání seznamu. Pokud import selže, například protože se uzel odpojil, zpráva to řekne a nabídne tlačítko **Zkusit znovu**. Dokud aplikace nepřečte kanály vašeho uzlu, dialog to uvede a žádné z potvrzovacích tlačítek nelze stisknout.

Odkaz na kanál sdílený do MT_SW z jiné aplikace sám o sobě otevře stejný dialog **Importovat kanály**. Jakýkoli jiný sdílený text se otevře jako zpráva k odeslání.

### Archivované kanály

Konverzace patří kanálu, na kterém probíhala, ne místu, které kanál zabíral. Když kanál opustí váš uzel — naskenujete jiný QR kód kanálu, nahradíte klíč kanálu nebo přepnete preset modemu — konverzace se **archivuje**, nikoli smaže ani nesloučí s tím, co na místo přijde.

Archivovaná konverzace:

- zůstává v seznamu **Kanály** pod názvem, který kanál měl, pod kanály na vašem uzlu, označená ikonou historie;
- si zachová celou historii zpráv, která se dá prohledávat jako obvykle;
- je jen pro čtení — nelze odesílat, odpovídat ani reagovat, protože kanál už není na uzlu, přes který by se dalo odesílat, a nenabízí se jako cíl sdílení;
- se vrátí automaticky, když znovu přidáte tentýž kanál, a zprávy vrátí do živého místa.

Změna presetu modemu archivuje kanál také: preset je součástí identity výchozího kanálu, takže **LongFast** a **MediumFast** jsou různé kanály, i když se nezměnil ani název, ani klíč. Změna pouze regionu nic nearchivuje.

Chcete-li archivovanou konverzaci natrvalo odstranit, přejeďte po ní v seznamu konverzací doleva, nebo ji podržte a smažte z lišty akcí.

## Přímé zprávy

Přímé zprávy (DM) jdou jednomu konkrétnímu uzlu. Když oba uzly mají navzájem své veřejné klíče, váš uzel zprávu zašifruje veřejným klíčem druhého uzlu, takže ji nikdo jiný v mesh síti nepřečte — ani uzly, které sdílejí váš kanál. Licencovaný uzel (Ham) nešifruje nikdy: jeho přímé zprávy odcházejí nešifrované, čitelné komukoli v dosahu, a přijme je jen licencovaný uzel.

Pokud váš uzel není licencovaný, musí už mít veřejný klíč druhého uzlu, než může poslat přímou zprávu. Klíče cestují uvnitř informací o uzlu, které uzly pravidelně vysílají, takže klíč obvykle přijde sám, jakmile od toho uzlu něco uslyšíte. Dokud nepřijde, uzel, který má vlastní pár klíčů — výchozí stav — odesílání odmítne místo návratu k šifrování kanálem a zpráva ukáže **Klíč příjemce není dostupný**.

Konverzace se šifrováním veřejným klíčem nese v horní liště ikonu šifrování. Zelený zavřený zámek znamená, že přímá zpráva je chráněna šifrováním veřejným klíčem; červený přeškrtnutý klíč znamená, že se veřejný klíč uzlu změnil a již neodpovídá tomu, který váš uzel uložil. Klepnutím na ikonu zobrazíte podrobnosti. Tato ikona popisuje šifrování konverzace, takže zámky zachovává u každé verze firmwaru a neukazuje odznaky podepsáno nebo ověřeno ze seznamu uzlů. Odpověď, která dorazí zašifrovaná klíčem kanálu místo šifrováním veřejným klíčem, zůstane ve stejné konverzaci a vedle údajů o signálu nese žlutý otevřený zámek; kdokoli s tímto klíčem kanálu ji může přečíst. Podrželte zprávu pro podrobnosti.

### Odeslání přímé zprávy

1. Otevřete záložku **Zprávy** a vyberte konverzaci, nebo podržte uzel v seznamu uzlů a zvolte **Zpráva**.
2. Napište zprávu a klepněte na **Odeslat**.

Na fyzické klávesnici odešle Enter zprávu a Shift+Enter začne nový řádek. Klávesa Enter na virtuální klávesnici vždy začne nový řádek.

### Správa seznamu konverzací

Záložka **Zprávy** vypisuje vaše konverzace. Každý řádek ukazuje na první pohled, co potřebujete vědět, a můžete na něm
hned jednat:

- **Nezaslané koncepty se uchovají.** Napíšete-li do konverzace a odejdete bez odeslání,
  text tam zůstane, až se vrátíte. Řádek místo poslední zprávy ukazuje `Koncept: …` — nezaslaný
  koncept je to, na co řádek čeká od *vás*.
- **Odznak nepřečtených.** Na řádku zůstává počet, dokud konverzaci neotevřete.
- **Přejetí doprava ztlumí** (dalším přejetím ztlumení zrušíte) a **přejetí doleva smaže**. Ztlumení platí,
  dokud je nezrušíte. Smazání se nejprve zeptá; ztlumení ukáže krátkou lištu s **Vrátit**. Tato ztlumení
  jsou telefonní; kanál ztlumený na rádiu zůstane ztlumen, dokud v [editoru kanálu](#přidání-kanálu)
  nevypnete **Ztlumit na rádiu**.
- **Podržte pro výběr** jedné nebo více konverzací, pak v liště akcí použijte **Připnout**,
  **Označit jako nepřečtené**, ztlumit nebo smazat je najednou. Ztlumení v liště akcí otevře **Ztlumit oznámení**,
  kde vyberete **8 hodin**, **1 týden**, nebo **Vždy**, případně **Zrušit ztlumení**. Když jsou všechny vybrané konverzace
  už připnuté, změní se **Připnout** na **Odepnout**. Připnuté konverzace mají značku připnutí a stoupají nahoru
  v **své vlastní sekci**.
- **Ikona (i) nahoře v seznamu** otevře krátkého průvodce: co dělá klepnutí, podržení a přejetí, jak ztlumit a co znamenají štítky doručení.
- **Délky ztlumení jsou všude stejné:** 1 hodina, 24 hodin, 2 dny, 1 týden, 2 týdny, 1 měsíc nebo navždy (soukromé chaty, kanály a zařízení na kanálu). Starší ztlumení na 8 hodin fungují, dokud nevyprší. Ztlumené zprávy se ukládají dál; vypnuta jsou jen oznámení a zvuk.
- **Seznam je rozdělen na Kanály a Přímé zprávy**, každý s rozbalitelnou hlavičkou
  a každý řazen zvlášť — takže připnutá přímá zpráva stoupne jen ve své sekci,
  ne nad sekci Kanály.

### Bubliny konverzace

Na Androidu 11 a novějším lze oznámení o zprávě otevřít jako plovoucí **bublinu**, která
zůstane navrchu nad vaší ostatní činností. Klepněte na ikonu bubliny na oznámení, čímž
konverzaci povýšíte. Android si volbu pamatuje pro každou konverzaci
a systémová nastavení Bublin určují, zda se vůbec nabízejí.

### Stavy zpráv

Stavový štítek se zobrazí pod **vašimi vlastními** odchozími zprávami (příchozí zprávy od ostatních žádný stavový štítek nemají):

| Stav | Význam |
|-------|---------|
| Odesílá se... | Ve frontě nebo už předáno vašemu uzlu, ještě nevyřízeno ani jedním směrem. Obě fáze sdílejí tento text, ale ikona a barva se mění podle postupu — žlutý oblak nahrávání, když je ve frontě, modrá šipka, jakmile ji váš uzel přijme |
| Doručeno příjemci | Pro přímou zprávu přišlo potvrzení |
| Doručeno příjemci · ověřeno | Nejsilnější potvrzení. Potvrzení neslo důkaz, který mohl vytvořit jen příjemce. Vyžaduje firmware 2.8.1 nebo novější |
| Důkaz doručení selhal | Něco potvrdilo zprávu bez klíče, který má jen příjemce, takže potvrzení nedokazuje, že ji příjemce obdržel |
| Doručeno do mesh | U vysílání do kanálu zpráva dorazila do mesh sítě (vysílání nemá potvrzení pro každého příjemce) |
| Předáno, příjemce nepotvrdil | U přímé zprávy, zobrazeno ve varovné barvě — zpráva byla předána, ale potvrzení zatím nepřišlo |
| Směrování přes řetěz SF++… | Směrováno a ukládáno řetězcem Store & Forward Plus Plus |
| Potvrzeno na řetězci SF++ | Doručení potvrzeno přes řetěz SF++ |
| Chyba | Doručení selhalo — klepněte na stav a zjistíte konkrétní důvod (viz [Chyby doručení](#chyby-doručení)) |

Klepnutím na stav pod kteroukoli zprávou, kterou jste odeslali, otevřete podrobnosti doručení. U neúspěšné zprávy nebo u přímé zprávy označené **Předáno, příjemce nepotvrdil** zvolte **Odeslat znovu**, aby se odeslala znovu. Zpráva si zachová své místo v konverzaci a stav začne od začátku. **Odeslat znovu** se nenabízí u **Nesoulad kanálu/klíče** nebo **Zpráva je příliš velká na odeslání**, které druhý pokus neopraví, ani v archivované konverzaci.

Tentýž dialog uvádí předávající uzel: u zprávy z kanálu uzel, který ji předal, a u přímé zprávy uzel, který předal potvrzení zpět, například **Potvrzení předal Ridge (0x5A)**. Paket nese jen poslední bajt ID předávajícího uzlu, takže jméno je nejlepší odhad aplikace mezi uzly, které zná, a může být chybné. Řádek se neobjeví, když předávající uzel nebyl zaznamenán, když potvrzení přišlo přímo od příjemce, nebo když váš uzel přijal zprávu přes MQTT. Potvrzení, které prošlo mostem MQTT a pak se k vašemu uzlu dostalo přes LoRa, uvede svůj poslední předávající uzel LoRa, pokud váš uzel běží na firmwaru 2.7.5 nebo novějším.

### Chyby doručení

Když se zpráva nedoručí, indikátor chyby ukáže, co se stalo:

| Chyba | Význam | Co dělat |
|-------|---------|------------|
| Žádná trasa | K cílovému uzlu neexistuje cesta | Příjemce může být offline nebo mimo dosah mesh. Zkuste později nebo se přibližte. |
| Žádné rádiové rozhraní | Pro odeslání není k dispozici žádné rádiové rozhraní | Zkontrolujte, že je váš uzel připojen a dostupný. |
| Nepodařilo se doručit do mesh | Opakování vyčerpáno. Stejný štítek kryje tři příčiny — relé odmítá (NAK), prostý časový limit a vyčerpání opakovaných přenosů. Zpráva, kterou relé už potvrdilo, si ponechá **Doručeno do mesh** nebo **Předáno, příjemce nepotvrdil**, i když jí dojdou opakované přenosy | Přibližte se, zlepšete signál, nebo počkejte, až se podmínky zlepší. Klepnutím na chybu zjistíte konkrétní příčinu. |
| Omezená rychlost | Mesh vás omezuje, protože odesíláte příliš rychle | Před dalším odesláním počkejte. |
| Nepovoleno | Cíl žádost odmítl | Zkontrolujte, že máte pro tento uzel správný kanál a klíče. |
| Příjemce potřebuje váš klíč | Šifrování přímé zprávy nemohlo dokončit, protože druhý uzel ještě nemá váš veřejný klíč | Vyměňte si informace o uzlu — klíč s nimi cestuje. Běžné u první přímé zprávy novému kontaktu. |
| Klíč příjemce není dostupný | Nemáte veřejný klíč příjemce | Počkejte, až dorazí jeho informace o uzlu, nebo ho požádejte, aby je vyslal. |
| Zprávu se nepodařilo zašifrovat | Šifrování pro tuto přímou zprávu selhalo | Ověřte, že si oba uzly vyměnily klíče a běží na kompatibilním firmwaru. |
| Relace správce vypršela | Relace vzdálené správy vypršela | Znovu otevřete nastavení vzdáleného uzlu a spusťte novou relaci. |
| Klíč správce není oprávněn | Cílový uzel nepřijímá váš klíč správce | Ověřte, že klíč správce se shoduje na obou uzlech. |
| Nesoulad kanálu/klíče | Cílový kanál/klíč se neshoduje | Ověřte, že oba uzly sdílejí stejný kanál a PSK. |
| Zpráva je příliš velká na odeslání | Zpráva překračuje maximální velikost | Zkraťte zprávu a zkuste to znovu. |
| Žádná odpověď aplikace | Aplikace nebo plugin na požadavek neodpověděl | Zkuste znovu nebo zkontrolujte stav cílové aplikace nebo modulu. |
| Limit duty cycle | Dosažen regionální limit vysílacího času | Počkejte, až se okno duty cycle resetuje. |
| Neplatný požadavek | Poškozený nebo neplatný požadavek | Pokud problém přetrvává, zkuste to znovu po aktualizaci nebo restartu aplikace. |

> 💡 **Tip:** Většina chyb doručení se vyřeší sama. Pokud je uzel občas dosažitelný, mesh to zkusí znovu. U trvalých chyb **Žádná trasa** zkontrolujte, že jsou online mezilehlé uzly typu Router.

## Funkce zpráv

### Rychlý chat

Předem připravené zprávy pro rychlou komunikaci, užitečné, když psaní nejde (rukavice, malý displej, naléhavost):

- Řádek rychlého chatu je skrytý, dokud ho nezapnete. Otevřete konverzaci, klepněte na menu s třemi tečkami v horní liště a pak na **Zobrazit nabídku rychlého chatu**. **Skrýt nabídku rychlého chatu** řádek zase schová.
- Řádek obsahuje jednu vestavěnou položku, 🔔 zvonek upozornění. Připojí upozorňovací zprávu se znakem zvonku, který klienti podporující tuto funkci označí jako upozornění. Každé další tlačítko na řádku jste vytvořili vy.
- Své položky přidávejte, upravujte, řaďte a mažte ze stejné nabídky — klepněte na **Možnosti rychlého chatu**.

![Možnost rychlého chatu](../../assets/screenshots/messages_quick_chat.png)

Každá položka rychlého chatu má **Název** — popisek tlačítka, omezený na pět znaků, vždy velkými písmeny a doplněný automaticky z textu zprávy — a **Zprávu**, kterou nese. Přepínač určuje, co klepnutí na tlačítko udělá. Nová položka začíná na **Odeslat okamžitě**, takže klepnutí zprávu pošle hned; když přepínač vypnete, popisek se změní na **Připojit ke zprávě**, které vloží text do pole pro psaní, abyste jej mohli nejdřív upravit.

![Nový dialog rychlého chatu s názvem, zprávou a přepínačem odeslání okamžitě](../../assets/screenshots/messages_edit_quick_chat.png)

### Hledání ve zprávách

Hledání pokrývá celou historii libovolné konverzace z obrazovky chatu:

1. Otevřete konverzaci (kanál nebo přímou zprávu).
2. Klepněte na **ikonu hledání** v horní liště.
3. Napište do pole **Hledat zprávy…**. Hledání běží už během psaní, napříč všemi uloženými zprávami v této konverzaci.
4. Pomocí počítadla **N / M** a šipek **předchozí / další** přeskakujte mezi shodami, které jsou v konverzaci zvýrazněné.

![Lišta hledání zpráv s počítadlem výsledků a šipkami předchozí a další](../../assets/screenshots/messages_search_bar.png)

Hledání zůstává v konverzaci, ze které jste je otevřeli, a nedosáhne na jiné kanály ani kontakty. Prohledává zprávy uložené v telefonu, takže funguje i offline.

### Filtr zpráv

Menu s třemi tečkami v konverzaci také obsahuje filtr zpráv, který skryje zprávy obsahující slova, která zadáte. **Filtr zpráv** otevře jeho nastavení, **Zobrazit N filtrovaných** ukáže, co se v této konverzaci skrylo, a **Vypnout filtr zde** jej vypne jen pro tuto konverzaci. Seznam slov najdete v [Nastavení — Moduly a správce](settings-module-admin).

### Bubliny zpráv

Zprávy se zobrazují jako chatové bubliny — odeslané vpravo, přijaté vlevo. Každá bublina ukazuje odesílatele, časové razítko a stav doručení. Zprávy s odpověďmi mají nad odpovědí citovaný náhled původní zprávy.

### Formátování textu

Zprávy podporují lehký vložený **Markdown**. Přijaté zprávy zobrazují styl bez syntaktických znaků:

| Typ | Zápis | Zobrazí se jako |
|------|--------|------------|
| Tučně | `**bold**` | **tučně** |
| Kurzíva | `*italic*` | *kurzíva* |
| Přeškrtnutí | `~~strike~~` | ~~přeškrtnutí~~ |
| Vložený kód | `` `code` `` | jednotné písmo `code` |
| Odkaz | `[label](https://example.com)` | klikatelný **popisek** |

Při psaní zaměřte pole zprávy a napište aspoň tři znaky, aby se pod vstupem zobrazil **panel formátování**. Vyberte text a klepněte na styl, který jej obalí (opětovným klepnutím se odebere); bez výběru styl vloží prázdný pár se kurzorem mezi značkami. Tlačítko odkazu otevře dialog pro zadání URL. Jak píšete, pole zobrazuje stylovaný text, ale odeslaná zpráva stále obsahuje znaky Markdownu.

Formátování se přenáší jako doslovné znaky v mesh síti, stejné bajty, jaké posílá klient pro Apple. Klienti bez podpory Markdownu (starší aplikace, prosté klienty firmwaru) zobrazují surové znaky `**`/`~~`. URL, e-mailové adresy a telefonní čísla se automaticky propojí, ať už používáte Markdown, nebo ne.

### Zmínky

Při psaní napište `@`, abyste zmínili uzel — výběr nabídne odpovídající kontakty, jak píšete. V přijaté zprávě se zmínka zobrazí jako zvýrazněný štítek s názvem uzlu; klepnutím přejdete rovnou na detail tohoto uzlu.

### Reakce

Reagujte na zprávy emoji:
- **Podržte** zprávu — nebo na ni dvakrát klepněte — a nad bublinu se vysune lišta rychlých reakcí. Otevření lišty nic neodešle.
- Lišta ukazuje zleva: **Další akce se zprávou** (tři tečky), **Další reakce** (přidat), pak vaše nejpoužívanější emoji, nejpoužívanější hned vedle tlačítka přidat.
- Klepnutím na emoji na liště jej odešlete; klepnutím na **Další reakce** otevřete celý výběr, nebo klepnutím kamkoli
  mimo lištu ji zavřete bez odeslání. Reakce je skutečný paket mesh, takže se odešle jen tehdy,
  když vyberete emoji.
- Reakce se zobrazují pod bublinou zprávy
- Na stejnou zprávu může reagovat více uživatelů
- Reagovat můžete na své zprávy i na zprávy ostatních
- Podržením odznaku reakce otevřete stejnou lištu
- Klepnutím na odznak reakce zjistíte, kdo reagoval. U přijaté reakce je uveden uzel, který ji předal, a doručovací údaje vaší reakce uvádějí předávající uzel stejně jako u odeslané zprávy.

![Odznaky emoji reakcí pod zprávou](../../assets/screenshots/messages_reaction.png)

Reakce zabírají v mesh síti méně přenosové kapacity než plné textové zprávy.

### Odpovídání

**Přejeďte zprávu doprava**, abyste na ni odpověděli — editor se otevře s citovanou zprávou.
Přejetí přes práh odpovědi akci aktivuje; pustíte-li dříve, vrátí se zpět a nic se neodešle.
Odpověď je také v nabídce akcí, kterou otevřete podržením a pak klepnutím na **Další akce se zprávou**.

### Oddělovače dnů

Zprávy jsou seskupeny podle dne. Oddělovač nad první zprávou každého dne ukazuje **Dnes**
nebo **Včera** pro dva nejnovější dny a u starších datum.

### Přejít na nejnovější

Když procházíte konverzaci zpět, objeví se ovládání přechodu na nejnovější. Když přijdou zprávy, zatímco jste posunuti nahoru,
uvede poslední odesílatele a připojí počet ostatních nepřečtených zpráv. Počet udává zprávy, ne lidi — pět
nepřečtených od jedné osoby se zobrazí jako její jméno
**+4**.

### Akce se zprávou

Podržte nebo dvakrát klepněte na zprávu a otevřete lištu rychlých reakcí, pak klepněte na
**Další akce se zprávou** (ikona tří teček na liště), čímž otevřete seznam akcí. Řada emoji je nahoře
v seznamu — tam žijí reakce. Pod ní se u zprávy, jejíž podpis váš uzel ověřil proti klíči odesílatele,
objeví **Podepsáno · ověřeno**. Objeví se také **Doručení ověřeno**, **Důkaz doručení selhal** nebo
**Důkaz doručení nekontrolován**, pokud potvrzení vaší zprávy neslo důkaz doručení. Následuje časové
razítko zprávy a stav doručení a u přijaté zprávy uzel, který vám ji předal, například **Předal Ridge (0x5A)**.
Pokud zprávu přijal přímo od odesílatele nebo ji váš uzel dostal přes MQTT, žádný předávající uzel se
nezobrazí. Zpráva, která prošla mostem MQTT a pak se k vašemu uzlu dostala přes LoRa, ukáže svůj poslední
předávající uzel LoRa, pokud váš uzel běží na firmwaru 2.7.5 nebo
novějším. Pak následují tyto akce:

- **Odpovědět** — citovat zprávu ve vaší odpovědi
- **Kopírovat** — zkopírovat text zprávy do schránky
- **Přeložit** — přeložit přijatou zprávu do jazyka vašeho zařízení a přepínat mezi originálem a překladem (pouze sestavení z Google Play; používá překlad v zařízení). První překlad do jazyka vyžádá stažení jednorázového jazykového modelu a ukáže jeho velikost, pak přeloží po dokončení stažení. Pokud stažení selže, nebo je zpráva už ve vašem jazyce, aplikace to oznámí místo překladu
- **Vybrat** — spustí výběr více zpráv, abyste mohli s několika najednou pracovat
- **Ztlumit zprávy z tohoto zařízení na tomto kanálu** — (jen u kanálů, ne u vlastních zpráv) vyberte délku ztlumení ze seznamu. Zprávy se dál ukládají a jsou vidět; vypnuta jsou jen oznámení a zvuk, a jen na tom jednom kanálu. Vedle jména ztlumeného zařízení se objeví malá ikona reproduktoru a tatáž položka menu se změní na **Zrušit ztlumení tohoto zařízení na tomto kanálu**. Ztlumení přežije restart aplikace
- **Smazat** — odstraní zprávu z tohoto telefonu. Funguje u jakékoli zprávy v konverzaci, vaší i cizí, a neodstraní ji z uzlu ani telefonu nikoho jiného

### Priorita zpráv

Aplikace odesílá každou zprávu, kterou napíšete, se stejnou, výchozí prioritou — není tu žádná
úroveň nouze nebo upozornění k výběru a aplikace nikdy nepovýší přímou zprávu nad vysílání do kanálu.
Upřednostňování mezi nimi se děje ve firmwaru, ne tady. (Aplikace některý svůj vnitřní provoz,
například pakety správce a traceroute, označuje jako spolehlivý nebo na pozadí, ale to nelze ovládat
z editoru zpráv.)

### Limity zpráv

- **Maximální délka:** 200 bajtů (zhruba 200 znaků v ASCII textu)
- Limit 200 bajtů platí pro editor v aplikaci — samotný limit užitečného datového obsahu v mesh síti je 233 bajtů, takže zprávy od jiných odesílatelů (např. App Functions) mohou dorazit o něco delší
- **Omezení rychlosti:** Mesh vynucuje spravedlnost využití vysílacího času; velký objem zpráv může být omezen
- **Doručování:** Zprávy se automaticky opakují, pokud nedojde potvrzení

## Osvědčené postupy

- Kanály používejte pro koordinaci skupiny
- Přímé zprávy používejte pro soukromou komunikaci mezi lidmi
- Zprávy držte krátké — kapacita mesh sítě je omezená
- Nastavte šifrování pro citlivou komunikaci

## Související témata

- [Uzly](nodes) — klepnutím na uzel zahájíte přímou zprávu
- [Nastavení — Rádio a uživatel](settings-radio-user) — nastavte šifrování kanálů a presety
- [MQTT](mqtt) — přemostěte zprávy kanálů na internet
- [Konfigurace kanálů](https://meshtastic.org/docs/configuration/radio/channels) — podrobné nastavení kanálů na meshtastic.org
