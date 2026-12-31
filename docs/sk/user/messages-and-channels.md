---
title: Správy a kanály
parent: Používateľská príručka
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Správy a kanály

MT_SW podporuje dva režimy komunikácie: **vysielanie na kanáli** a **priame správy**.

## Kanály

Kanály sú zdieľané komunikačné skupiny. Všetky uzly nastavené na rovnaký kľúč kanála môžu na tomto kanáli čítať a posielať správy.

### Predvolený kanál

Každý uzol meshu prichádza s predvoleným kanálom **LongFast**. Je šifrovaný dobre známym predvoleným kľúčom, takže ho môže čítať ktokoľvek na rovnakej predvoľbe.

### Zabezpečenie kanála

Každý kanál má ikonu zámku, ktorá ukazuje, ako dobre je chránený. Klepnite na ikonu a uvidíte rovnaké vysvetlenie v aplikácii.

| Ikona | Čo to znamená |
|------|---------------|
| Zelený zatvorený zámok | Kanál je bezpečne šifrovaný kľúčom AES s 128 alebo 256 bitmi. |
| Žltý otvorený zámok | Kanál nie je bezpečne šifrovaný — nepoužíva žiadny kľúč alebo dobre známy jednobajtový kľúč — a nenesie presnú polohu. |
| Červený otvorený zámok | Nie je bezpečne šifrovaný a kanál nesie presné údaje o polohe. |
| Červený otvorený zámok s výstražným odznakom | Nie je bezpečne šifrovaný, nesie presné údaje o polohe a posiela tieto údaje na internet cez MQTT. |

Samotná dĺžka kľúča ikonu nemení: kľúč s 128 bitmi aj kľúč s 256 bitmi zobrazia zelený zámok.

> 🔒 **Zabezpečenie:** Pre súkromnú komunikáciu vždy nastavte jedinečný PSK. Predvolený kanál je úmyselne otvorený, aby sa noví používatelia mohli k meshu pripojiť — ale pre všetko citlivé vytvorte samostatný šifrovaný kanál.

### Pridanie kanála

1. Pripojte sa k svojmu uzlu. Riadok **Kanály** zostáva šedý, kým aplikácia nemá spojenie — pozri [Pripojenia](connections).
2. Prejdite do **Nastavenia** a klepnite na **Kanály** v časti **Konfigurácia**.
3. Klepnite na tlačidlo **+**, aby ste pridali kanál. Editor sa otvorí na novom zázname.
4. Nastavte názov kanála a **PSK** a vyberte, či kanál používa uplink a downlink cez MQTT. Pri pomenovaní nového kanála sa za vás vygeneruje čerstvý 256-bitový kľúč; ikona obnovenia vedľa **PSK** vygeneruje ďalší.
5. Klepnite na **Uložiť**, aby sa editor zavrel. Zmena je zatiaľ len vo vašom telefóne.
6. Klepnite na **Odoslať** na spodku zoznamu kanálov, aby sa zmeny zapísali do uzla. **Zrušiť** alebo odchod z obrazovky bez klepnutia na **Odoslať** zmeny zahodí.
7. Voliteľné: zdieľajte kanály s ľuďmi, ktorí potrebujú prístup — pozri [Zdieľanie a import kanálov](#zdieľanie-a-import-kanálov).

Klepnutie na existujúci kanál otvorí rovnaký editor, kde môžete zmeniť názov, PSK, uplink a downlink MQTT a presnosť polohy. Na kanáli, ktorý nie je bezpečne šifrovaný, je **Presná poloha** vypnutá a posuvník presnosti sa zastaví na 15 bitoch. Vo firmvéri 2.7.13 alebo novšom editor obsahuje aj **Stlmiť v rádiu** pre váš vlastný uzol a cez vzdialenú správu. Umlčí bzučiak, LED a upozornenia obrazovky kanála na rádiu a jeho oznámenia vo všetkých aplikáciách pripojených k nemu, okrem kritického upozornenia alebo správy, ktorá sa týka vás. Správa so zvončekovým znakom stále spustí zvonkové upozornenia rádia, ak sú zapnuté. Na karte **Správy** takýto kanál zobrazí ikonu stlmenia a jeho dialóg **Stlmiť oznámenia** uvedie, že je stlmený v rádiu. Zdieľaný kód kanála nikdy nenesie stlmenie a import ponechá stlmenia, ktoré aplikácia naposledy načítala z vášho uzla. Každá úprava na tejto obrazovke — pridanie, úprava, mazanie alebo presúvanie kanála do nového poradia — čaká na **Odoslať** rovnako.

### Zdieľanie a import kanálov

Na obrazovke **Kanály** klepnite na **Zdieľať kanály**, aby sa zobrazil QR kód a odkaz na kanály vášho uzla. Na Androide zdieľanie odkazu pripojí aj QR kód ako obrázok. Na počítači **Uložiť QR kód** uloží kód ako PNG, rovnako ako v prehliadači, ktorý nedokáže zdieľať text. Pred odovzdaním vyberte, čo kód urobí na uzle druhej osoby:

- **Nahradiť** prepíše každý kanál na ich uzle vašimi a použije vaše nastavenia LoRa.
- **Pridať** ponechá ich kanály a nastavenia LoRa a pripojí k nim vaše.

Na telefóne Android s Bluetooth **Tlačiť štítok** v tomto dialógu vytlačí kód ako štítok kanála na tlačiarni štítkov Niimbot D110 alebo B1, rovnako ako sa [kontakt tlačí ako menovka](nodes#tlač-menovky). Štítok uvádza prvý kanál, jeho región a predvoľbu a hovorí, či skenovanie pridá kanály alebo ich nahradí. Sada kanálov, ktorej QR kód by bol zo štítka príliš hustý na skenovanie, sa netlačí; na vytlačenie zdieľajte menej kanálov.

Na prevzatie cudzích kanálov použite tlačidlo importu na tej istej obrazovke: **Skenovať QR kód zdieľaných kanálov**, **Zadať URL zdieľaných kanálov** alebo na telefóne s NFC **Skenovať zdieľané kanály cez NFC**. Dialóg **Importovať kanály** vypíše prichádzajúce kanály. Kód vytvorený s **Nahradiť** sa otvorí s vybraným **Nahradiť**, kód vytvorený s **Pridať** ponúka len **Pridať**, a ovládanie **Nahradiť** a **Pridať** iba vyberá režim: na vašom uzle sa nič nezmení, kým neklepnete na **Nahradiť kanály** alebo **Pridať kanály**. Kanál, ktorý preposiela správy do alebo z MQTT alebo zdieľa vašu polohu, to uvedie na svojom riadku.

- **Nahradiť** odstráni kanály na vašom uzle a potom vypíše každé nastavenie LoRa, ktoré sa zmení. Zmeny odosielania a prijímania, napríklad vypnutie vysielania, idú prvé vo vlastnej skupine.
- **Pridať** ponechá kanály a nastavenia LoRa vášho uzla, umožní vybrať prichádzajúce kanály, ktoré chcete, a ukáže, koľko kanálových miest je obsadených. Ak výber nevojde, riadok povie, koľko nových kanálov odznačiť. Len keď je váš uzol plný, môžete odznačiť kanál, ktorý už na ňom je, aby sa uvoľnilo miesto, a červený riadok potom povie, koľko vašich kanálov sa odstráni. Prichádzajúci kanál s rovnakým názvom ako jeden z vašich, ale iným kľúčom, je na svojom riadku označený.

Nadpis a tlačidlá **Zrušiť** a potvrdenia zostávajú vidieť, kým sa zoznam posúva. Ak import zlyhá, napríklad preto, že sa uzol odpojil, správa to povie s tlačidlom **Skúsiť znova**. Kým aplikácia neprečíta kanály vášho uzla, dialóg to uvádza a žiadne z tlačidiel potvrdenia sa nedá klepnúť.

Odkaz na kanál zdieľaný do MT_SW z inej aplikácie sa sám osebe otvorí v rovnakom dialógu **Importovať kanály**. Akýkoľvek iný zdieľaný text sa otvorí ako správa na odoslanie.

### Archivované kanály

Konverzácia patrí kanálu, na ktorom prebehla, nie miestu, ktoré tento kanál zaberal. Keď kanál opustí váš uzol — naskenujete iný QR kód kanála, nahradíte kľúč kanála alebo prepnete predvoľbu modemu —, jeho konverzácia sa **archivuje**, nie zmaže ani nezlúči s tým, čo zaberie miesto.

Archivovaná konverzácia:

- zostane v zozname **Kanály** pod názvom, ktorý kanál mal, pod kanálmi na vašom uzle, označená ikonou histórie;
- si zachová celú históriu správ, prehľadateľnú ako obvykle;
- je len na čítanie — nemôžete posielať, odpovedať ani reagovať, pretože kanál už nie je na uzle, na ktorom by sa dalo vysielať, a nie je ponúkaný ako cieľ zdieľania;
- sa automaticky vráti, ak znovu pridáte presne ten istý kanál, a jeho správy vrátite do aktívneho miesta.

Zmena predvoľby modemu tiež archivuje kanál: predvoľba je súčasťou identity predvoleného kanála, takže **LongFast** a **MediumFast** sú rôzne kanály, hoci sa nezmenil ani názov, ani kľúč. Zmena iba regiónu nič nearchivuje.

Na trvalé odstránenie archivovanej konverzácie ju potiahnite doľava v zozname konverzácií, alebo ju podržte dotykom a zmažte ju z panela akcií.

## Priame správy

Priame správy (DM) idú na jeden konkrétny uzol. Keď obidva uzly majú verejné kľúče toho druhého, váš uzol zašifruje správu verejným kľúčom druhého uzla, takže ju nikto iný na meshi nemôže prečítať — ani uzly, ktoré zdieľajú váš kanál. Licencovaný (Ham) uzol nikdy nešifruje: jeho priame správy odchádzajú nešifrované, čitateľné pre každého v dosahu, a prijíma ich len licencovaný uzol.

Pokiaľ váš uzol nie je licencovaný, musí už mať verejný kľúč druhého uzla, kým môže poslať DM. Kľúče putujú v informáciách o uzle, ktoré uzly pravidelne vysielajú, takže kľúč zvyčajne príde sám, keď ste už od toho uzla niečo počuli. Kým nepríde, uzol, ktorý má vlastný pár kľúčov — predvolene —, odmietne odoslanie namiesto návratu na šifrovanie kanála, a správa ukáže **Kľúč príjemcu nie je dostupný**.

Konverzácia s verejným kľúčom má v hornom paneli ikonu šifrovania. Zelený zatvorený zámok znamená, že priama správa je chránená šifrovaním verejným kľúčom; červený prečiarknutý kľúč znamená, že sa verejný kľúč uzla zmenil a už sa nezhoduje s tým, ktorý si váš uzol uložil. Klepnutím na ikonu zobrazíte podrobnosti. Táto ikona popisuje šifrovanie konverzácie, takže zámky zobrazuje pri každej verzii firmvéru a neukazuje odznaky podpísané alebo overené zo zoznamu uzlov. Odpoveď, ktorá dorazí zašifrovaná kľúčom kanála namiesto šifrovania verejným kľúčom, zostane v tej istej konverzácii a pri podrobnostiach signálu nesie žltý otvorený zámok; ktokoľvek s týmto kľúčom kanála ju môže prečítať. Podržte správu dlho pre podrobnosti.

### Odoslanie priamej správy

1. Otvorte kartu **Správy** a vyberte konverzáciu, alebo podržte uzol v zozname uzlov dotykom a vyberte **Správa**.
2. Napíšte správu a klepnite na **Odoslať**.

Na fyzickej klávesnici Enter odošle správu a Shift+Enter začne nový riadok. Enter na klávesnici na obrazovke vždy začne nový riadok.

### Správa zoznamu konverzácií

Karta **Správy** vypisuje vaše konverzácie. Každý riadok ukazuje, čo potrebujete vidieť na prvý pohľad, a môžete s ním hneď pracovať:

- **Neodoslané koncepty ostávajú.** Napíšte niečo do konverzácie a odídite bez odoslania; text tam bude, keď sa vrátite. Riadok ho zobrazí ako `Koncept: …` namiesto poslednej správy — neodoslaný koncept je to, na čo riadok čaká *od vás*.
- **Odznak neprečítaného.** Počet sa zobrazí na riadku, kým konverzáciu neotvoríte.
- **Potiahnite doprava pre stlmenie** (znovu potiahnite pre zrušenie) a **potiahnite doľava pre zmazanie**. Potiahnutie stlmí, kým ho nezrušíte. Zmazanie sa najprv opýta; stlmenie zobrazí lištu s **Späť**. Tieto stlmenia sú telefónu; kanál stlmený v rádiu zostane stlmený, kým nevypnete **Stlmiť v rádiu** v [editore kanála](#pridanie-kanála).
- **Podržte dotykom, aby ste vybrali** jednu alebo viac konverzácií a potom v paneli akcií ich **pripnete**, **označíte ako neprečítané**, stlmíte alebo zmažete naraz. Stlmenie v paneli akcií otvorí **Stlmiť oznámenia**, kde vyberiete **8 hodín**, **1 týždeň** alebo **Navždy**, alebo **Zrušiť stlmenie**. Keď sú všetky vybrané konverzácie už pripnuté, **Pripnúť** sa zmení na **Odopnúť**. Pripnuté konverzácie majú značku špendlíka a stúpajú na vrch **svojej vlastnej sekcie**.
- **Ikona (i) na vrchu zoznamu** otvorí krátky návod: čo robí klepnutie, podržanie dotykom a potiahnutie, ako stlmiť a čo znamenajú štítky doručenia.
- **Dĺžky stlmenia sú všade rovnaké:** 1 hodina, 24 hodín, 2 dni, 1 týždeň, 2 týždne, 1 mesiac alebo navždy (súkromné chaty, kanály a zariadenie na kanáli). Staršie 8-hodinové stlmenia fungujú, kým nevypršia. Stlmené správy sa aj tak ukladajú; vypnuté sú len oznámenia a zvuk.
- **Zoznam je rozdelený na Kanály a Priame správy**, každý s zbaliteľnou hlavičkou a každý zoradený samostatne — takže pripnutá priama správa stúpa iba v rámci svojej sekcie, nie nad sekciou Kanály.

### Bubliny konverzácií

Na Androide 11 a novšom sa oznámenie o správe dá otvoriť ako plávajúca **bublina**, ktorá zostáva navrchu nad tým, čo ešte robíte. Klepnite na ikonu bubliny na oznámení a povýšite konverzáciu; Android si voľbu pamätá pre každú konverzáciu a nastavenia Bubliny v systéme určujú, či sa vôbec ponúkajú.

### Stavy správ

Stavový štítok sa zobrazí pod **vašimi vlastnými** odchádzajúcimi správami iba (prichádzajúce správy od ostatných stavový štítok nemajú):

| Stav | Význam |
|-------|---------|
| Odosiela sa... | Zaradená alebo už odovzdaná vášmu uzlu, zatiaľ nevyriešená žiadnym spôsobom. Obidve fázy zdieľajú tento text, ale ikona a farba sa menia podľa priebehu — žltý oblak nahrávania pri zaradení, modrá šípka, keď ju váš uzol má |
| Doručené príjemcovi | Prišlo potvrdenie pre priamu správu |
| Doručené príjemcovi · overené | Najsilnejšie potvrdenie. Potvrdenie nieslo dôkaz, ktorý mohol vytvoriť iba príjemca. Vyžaduje firmvér 2.8.1 alebo novší |
| Dôkaz doručenia zlyhal | Niečo potvrdilo správu bez kľúča, ktorý drží len príjemca, takže potvrdenie nedokazuje, že ju príjemca dostal |
| Doručené do meshu | Pri vysielaní na kanál správa dosiahla mesh (vysielania nemajú potvrdenie pre každého príjemcu) |
| Preposlané, príjemcom nepotvrdené | Pri priamej správe, zobrazené vo výstražnej farbe — správa bola preposlaná, ale ešte neprišlo žiadne potvrdenie |
| Smerovanie cez reťaz SF++… | Smerovaná alebo ukladaná reťazcom Store & Forward Plus Plus |
| Potvrdené na reťazi SF++ | Doručenie potvrdené cez reťaz SF++ |
| Chyba | Doručenie zlyhalo — klepnite na stav a zistíte konkrétny dôvod (pozri [Chyby doručenia](#chyby-doručenia)) |

Klepnite na stav pod ľubovoľnou správou, ktorú ste odoslali, a otvorte jej podrobnosti doručenia. Pri neúspešnej správe alebo pri priamej správe označenej **Preposlané, príjemcom nepotvrdené** vyberte **Odoslať znova**, aby sa poslala znova. Správa si zachová svoje miesto v konverzácii a jej stav začne odznova. **Odoslať znova** sa neponúka pri **Nesúlad kanála/kľúča** alebo **Správa je príliš veľká na odoslanie**, ktoré druhý pokus nevyrieši, ani v archivovanej konverzácii.

Ten istý dialóg pomenuje uzol, ktorý správu preposlal: pri správe na kanál uzol, ktorý ju preposlal, a pri priamej správe uzol, ktorý preposlal potvrdenie späť, napríklad **Potvrdenie preposlal Ridge (0x5A)**. Paket nesie len posledný bajt ID uzla preposielača, takže názov je najlepšia zhoda aplikácie medzi uzlami, ktoré pozná, a môže byť nesprávny. Riadok sa nezobrazí, ak sa preposielač nezaznamenal, ak potvrdenie prišlo priamo od príjemcu alebo ak ho váš uzol dostal cez MQTT. Potvrdenie, ktoré prešlo mostom MQTT a potom sa k vášmu uzlu dostalo cez LoRa, pomenuje svoj posledný preposielač LoRa, ak váš uzol beží na firmvéri 2.7.5 alebo novšom.

### Chyby doručenia

Keď správa nedoručí, indikátor chyby ukáže, čo sa pokazilo:

| Chyba | Význam | Čo robiť |
|-------|---------|------------|
| Žiadna trasa | K cieľovému uzlu neexistuje cesta | Príjemca môže byť offline alebo mimo dosahu meshu. Skúste neskôr alebo sa priblížte. |
| Žiadne rádiové rozhranie | Nie je dostupné rádiové rozhranie na odoslanie | Skontrolujte, či je váš uzol pripojený a dostupný. |
| Nepodarilo sa doručiť do meshu | Pokusy sa vyčerpali. Rovnaký štítok pokrýva tri príčiny — preposielač odmietol (NAK), prostý časový limit a vyčerpanie opakovaní. Správa, ktorú preposielač už potvrdil, si ponechá **Doručené do meshu** alebo **Preposlané, príjemcom nepotvrdené**, keď sa jej opakovania vyčerpajú | Priblížte sa, zlepšite signál alebo počkajte, kým sa podmienky zlepšia. Klepnutím na chybu zistíte konkrétnu príčinu. |
| Obmedzená rýchlosť | Mesh vás spomaľuje, lebo posielate príliš rýchlo | Pred ďalším odoslaním počkajte. |
| Nie je oprávnenie | Cieľ žiadosť odmietol | Skontrolujte, či máte správny kanál a kľúče pre daný uzol. |
| Príjemca potrebuje váš kľúč | Šifrovanie priamej správy sa nedokončilo, lebo druhý uzol ešte nemá váš verejný kľúč | Vymeňte si informácie o uzle — kľúč putuje s nimi. Bežné pri prvej DM novému kontaktu. |
| Kľúč príjemcu nie je dostupný | Nemáte verejný kľúč príjemcu | Počkajte, kým príde jeho informácia o uzle, alebo ho požiadajte, aby ju vysielal. |
| Šifrovanú správu nebolo možné odoslať | Šifrovanie tejto priamej správy zlyhalo | Overte, či si obidva uzly vymenili kľúče a bežia na kompatibilnom firmvéri. |
| Relácia správcu vypršala | Relácia vzdialenej správy vypršala | Znovu otvorte nastavenia vzdialeného uzla, aby ste začali novú reláciu. |
| Kľúč správcu nie je oprávnený | Cieľový uzol neprijíma váš kľúč správcu | Overte, že kľúč správcu sa zhoduje na obidvoch uzloch. |
| Nesúlad kanála/kľúča | Cieľový kanál alebo kľúč sa nezhoduje | Overte, že obidva uzly zdieľajú rovnaký kanál a PSK. |
| Správa je príliš veľká na odoslanie | Správa presahuje maximálnu veľkosť dát | Skráťte správu a skúste znova. |
| Žiadna odpoveď aplikácie | Aplikácia alebo modul na žiadosť neodpovedal | Skúste znova alebo skontrolujte stav aplikácie alebo modulu na cieli. |
| Limit duty cycle | Dosiahnutý regionálny limit vysielacieho času | Počkajte, kým sa okno duty cycle resetuje. |
| Neplatná žiadosť | Poškodená alebo neplatná žiadosť | Skúste znova po aktualizácii alebo reštarte aplikácie, ak problém pretrváva. |

> 💡 **Tip:** Väčšina chýb doručenia sa vyrieši sama. Ak je uzol občas dosiahnuteľný, mesh to zopakuje. Pri pretrvávajúcej chybe **Žiadna trasa** skontrolujte, či sú dostupné medziľahlé uzly typu Router.

## Funkcie správ

### Rýchly chat

Vopred nastavené správy pre rýchlu komunikáciu, užitočné, keď písanie nie je praktické (rukavice, malá obrazovka, naliehavosť):

- Riadok rýchleho chatu je skrytý, kým ho nezapnete. Otvorte konverzáciu, klepnite na ponuku s tromi bodkami na hornom paneli a potom klepnite na **Zobraziť ponuku rýchleho chatu**. **Skryť ponuku rýchleho chatu** riadok zase schová.
- Riadok nesie jednu vstavanú položku, zvonček 🔔 upozornenia. Pripojí správu s upozornením, ktorá obsahuje znak zvončeka; klienti, ktorí to podporujú, ju označia ako upozornenie. Každé ďalšie tlačidlo na riadku je také, ktoré ste vytvorili vy.
- Pridávajte, upravujte, preraďujte a mažte vlastné položky z tej istej ponuky s tromi bodkami — klepnite na **Možnosti rýchleho chatu**.

![Voľba rýchleho chatu](../../assets/screenshots/messages_quick_chat.png)

Každá položka rýchleho chatu má **Názov** — popis tlačidla, najviac päť znakov, vždy veľkými písmenami, a doplní sa za vás z textu správy — a **Správu**, ktorú prenáša. Prepínač určí, čo urobí klepnutie na tlačidlo. Nová položka začína na **Okamžite odoslať**, takže klepnutie pošle správu hneď; vypnite prepínač a štítok sa zmení na **Pripojiť k správe**, čo vloží text do vstupného poľa, aby ste ho mohli najprv upraviť.

![Nový dialóg rýchleho chatu s názvom, správou a prepínačom okamžitého odoslania](../../assets/screenshots/messages_edit_quick_chat.png)

### Vyhľadávanie správ

Hľadanie pokrýva celú históriu ľubovoľnej konverzácie z obrazovky chatu:

1. Otvorte konverzáciu (kanál alebo priamu správu).
2. Klepnite na **ikonu hľadania** na hornom paneli.
3. Píšte do poľa **Hľadať správy…**. Hľadanie beží, ako píšete, cez všetky uložené správy v tej konverzácii.
4. Použite počítadlo výsledkov **N / M** a šípky **predchádzajúci / nasledujúci**, aby ste skočili medzi zhodami, ktoré sa zvýraznia v konverzácii.

![Lišta hľadania správ s počítadlom výsledkov a šípkami predchádzajúci/nasledujúci](../../assets/screenshots/messages_search_bar.png)

Hľadanie zostáva v konverzácii, z ktorej ste ho otvorili, a nedosiahne na iné kanály ani kontakty. Prehľadáva správy uložené v telefóne, takže funguje aj offline.

### Filter správ

Ponuka s tromi bodkami konverzácie tiež vedie k filtru správ, ktorý skrýva správy obsahujúce slová, ktoré uvediete. **Filter správ** otvorí jeho nastavenia, **Zobraziť N filtrovaných** odhalí, čo skryl v tejto konverzácii, a **Vypnúť filter tu** ho vypne len pre túto konverzáciu. Zoznam slov nájdete v [Nastavenia — Moduly a správca](settings-module-admin).

### Bubliny správ

Správy sa zobrazujú ako bubliny chatu — odoslané vpravo, prijaté vľavo. Každá bublina ukazuje odosielateľa, čas a stav doručenia. Správy s odpoveďami obsahujú citovaný náhľad pôvodnej správy nad odpoveďou.

### Formátovanie textu

Správy podporujú ľahký inline **Markdown**. Prijaté správy zobrazia štýl bez syntaktických znakov:

| Typ | Syntax | Zobrazí sa ako |
|------|--------|------------|
| Tučné | `**tučné**` | **tučné** |
| Kurzíva | `*kurzíva*` | *kurzíva* |
| Prečiarknutie | `~~prečiarknuté~~` | ~~prečiarknuté~~ |
| Inline kód | `` `kód` `` | monospace `kód` |
| Odkaz | `[popis](https://example.com)` | klikateľný **popis** |

Pri písaní sa zamerajte do poľa správy a napíšte aspoň tri znaky, aby sa pod vstupom zobrazil **panel formátovania**. Označte text a klepnite na štýl, aby sa obalil (klepnutím znova sa odstráni); bez označenia štýl vloží prázdny pár s kurzorom medzi značkami. Tlačidlo odkazu otvorí dialóg na zadanie URL. Pole počas písania zobrazuje naformátovaný text, ale odoslaná správa stále obsahuje znaky Markdown.

Formátovanie sa prenáša ako doslovné znaky na mesh, rovnaké bajty, aké posiela klient Apple. Klienti bez podpory Markdown (staršie aplikácie, čistí klienti firmvéru) zobrazia surové znaky `**`/`~~`. URL adresy, e-mailové adresy a telefónne čísla sa automaticky odkazujú, či používate Markdown alebo nie.

### Zmienky

Napíšte `@` pri písaní, aby ste spomenuli uzol — výber navrhne zodpovedajúce kontakty, ako píšete. V prijatej správe sa zmienka zobrazí ako zvýraznený čip s menom uzla; klepnutím naň prejdete priamo na jeho stránku podrobností.

### Reakcie

Reagujte na správy emodži:
- **Podržte dotykom** správu — alebo na ňu dvakrát klepnite — a nad bublinou sa zobrazí lišta rýchlych reakcií. Otvorenie lišty nič neodošle.
- Lišta sa číta zľava: **Ďalšie akcie správy** (tri bodky), **Ďalšie reakcie** (pridať), potom vaše najpoužívanejšie emodži, najpoužívanejšie hneď vedľa tlačidla pridania.
- Klepnutím na emodži na lište ho odošlete; klepnite na **Ďalšie reakcie**, aby ste otvorili celý výber, alebo kdekoľvek mimo lišty, aby ste ju zavreli bez odoslania. Reakcia je skutočný paket meshu, takže sa odošle, až keď vyberiete emodži.
- Reakcie sa zobrazia pod bublinou správy
- Na tú istú správu môže reagovať viacero používateľov
- Reagovať môžete na vlastné aj na cudzie správy
- Podržaním odznaku reakcie otvoríte rovnakú lištu
- Klepnutím na odznak reakcie zistíte, kto reagoval. Prijatá reakcia pomenuje uzol, ktorý ju preposlal, a podrobnosti doručenia vašej reakcie pomenujú preposielač rovnako ako odoslaná správa

![Odznaky emodži reakcií zobrazené pod správou](../../assets/screenshots/messages_reaction.png)

Reakcie využívajú menej šírky pásma meshu ako plné textové správy.

### Odpovedanie

**Potiahnite správu doprava**, aby ste na ňu odpovedali — písací panel sa otvorí s citovanou správou.
Potiahnutie za prah odpovede aktivuje akciu; pustenie pred ním sa vráti späť bez odoslania.
Odpoveď je tiež v paneli akcií, ktorý sa otvára podržaním dotykom a potom klepnutím na **Ďalšie akcie správy**.

### Oddeľovače dní

Správy sú zoskupené podľa dňa. Oddeľovač nad prvou správou každého dňa hovorí **Dnes** alebo **Včera** pre dva najnovšie dni a pre staršie dátum.

### Prejsť na najnovšie

Keď sa prechádza späť v konverzácii, objaví sa ovládanie prechodu na najnovšie. Keď prídu správy, kým ste posunutí hore, pomenuje posledného odosielateľa a pripočíta počet ďalších neprečítaných správ. Ten počet sú správy, nie osoby: päť neprečítaných od jednej osoby sa zobrazí ako jej meno **+4**.

### Akcie so správou

Podržte správu dotykom alebo na ňu dvakrát klepnite, aby sa otvorila lišta rýchlych reakcií, potom klepnite na **Ďalšie akcie správy** (ikona s tromi bodkami na tejto lište), aby sa otvoril panel akcií. Riadok emodži vedie navrchu panela — tam sú reakcie. Pod ním sa na správe, ktorej podpis váš uzol overil voči kľúču odosielateľa, zobrazí **Podpísané · overené**, a **Doručenie overené**, **Dôkaz doručenia zlyhal** alebo **Dôkaz doručenia nekontrolovaný** sa zobrazí, keď potvrdenie vašej správy nieslo dôkaz doručenia. Nasleduje čas správy a stav doručenia a pri prijatej správe uzol, ktorý vám ju preposlal, napríklad **Preposlal Ridge (0x5A)**. Žiadny preposielač sa nezobrazí pri správe priamo od odosielateľa alebo pri správe, ktorú váš uzol dostal cez MQTT. Správa, ktorá prešla mostom MQTT a potom sa k vášmu uzlu dostala cez LoRa, ukáže svoj posledný preposielač LoRa, ak váš uzol beží na firmvéri 2.7.5 alebo novšom. Potom sú tu tieto akcie:

- **Odpovedať** — citovať správu vo vašej odpovedi
- **Kopírovať** — skopírovať text správy do schránky
- **Preložiť** — preložiť prijatú správu do jazyka vášho zariadenia a prepínať medzi originálom a prekladom (len zostava Google Play; používa preklad v zariadení). Prvý preklad do jazyka vyzve na stiahnutie jednorazového jazykového modelu a povie jeho veľkosť, potom preloží, keď sťahovanie skončí. Ak sťahovanie zlyhá alebo je správa už vo vašom jazyku, aplikácia to povie namiesto prekladu
- **Vybrať** — spustiť výber viacerých, aby ste mohli naraz pracovať s viacerými správami
- **Stlmiť správy z tohto zariadenia na tomto kanáli** — (len kanály, nie vaše vlastné správy) vyberte dĺžku stlmenia zo zoznamu. Správy sa aj tak ukladajú a zostávajú viditeľné; vypnuté sú len oznámenia a zvuk, a iba na tomto jednom kanáli. Vedľa názvu stlmeného zariadenia sa zobrazí malá ikona reproduktora a tá istá položka ponuky sa zmení na **Zrušiť stlmenie tohto zariadenia na tomto kanáli**. Stlmenie prežije reštart aplikácie
- **Zmazať** — odstrániť správu z tohto telefónu. Funguje pri ľubovoľnej správe v konverzácii, vašej alebo cudzej, a neodstráni ju z uzla ani telefónu nikoho iného

### Priorita správ

Aplikácia posiela každú správu, ktorú napíšete, s rovnakou predvolenou prioritou — neexistuje žiadna núdzová ani výstražná úroveň na výber a nič v aplikácii nepovýši priamu správu nad vysielanie na kanál. Akékoľvek uprednostňovanie medzi nimi sa deje vo firmvéri, nie tu. (Aplikácia označuje niektoré svoje interné dáta, napríklad pakety správcu a traceroute, ako spoľahlivé alebo na pozadí, ale to nie je niečo, čo ovládate z písacieho panela správ.)

### Limity správ

- **Maximálna dĺžka:** 200 bajtov (zhruba 200 znakov pre ASCII text)
- Limit 200 bajtov platí pre písací panel v aplikácii — samotný limit dát meshu je 233 bajtov, takže správy od iných odosielateľov (napr. App Functions) môžu prísť o niečo dlhšie
- **Obmedzenie rýchlosti:** Mesh vynucuje spravodlivosť vysielacieho času; vysoký objem správ môže byť spomalený
- **Doručenie:** Správy sa automaticky opakujú, ak sa neprijme potvrdenie

## Osvedčené postupy

- Kanály používajte na skupinovú koordináciu
- Priame správy používajte na súkromnú komunikáciu medzi dvoma osobami
- Správy držte krátke — šírka pásma meshu je obmedzená
- Nastavte šifrovanie pre citlivú komunikáciu

## Súvisiace témy

- [Uzly](nodes) — klepnutím na uzol začnete priamu správu
- [Nastavenia — Rádio a používateľ](settings-radio-user) — nastavte šifrovanie kanálov a predvoľby
- [MQTT](mqtt) — premostite správy kanálov na internet
- [Konfigurácia kanálov](https://meshtastic.org/docs/configuration/radio/channels) — podrobné nastavenia kanálov na meshtastic.org
