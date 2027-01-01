---
title: Nastavenia — rádio a používateľ
parent: Používateľská príručka
nav_order: 7
last_updated: 2026-12-18
description: Nastavte hardvér uzla, predvoľby LoRa, profil používateľa, zdieľanie polohy, správu napájania a zabezpečenie.
aliases:
  - settings
  - radio-config
  - user-config
  - lora
---

# Nastavenia — rádio a používateľ

Nastavte identitu používateľa na uzle, región a parametre LoRa, správanie polohy a napájania, pripojenie cez sieť a Bluetooth a nastavenia zabezpečenia.

## Ako tieto obrazovky fungujú

Všetko je na obrazovke **Nastavenia**. **Používateľ**, **LoRa**, **Kanály** a **Zabezpečenie** sú tam uvedené priamo, pod **Konfigurácia**. **Zariadenie**, **Poloha**, **Napájanie**, **Sieť**, **Displej** a **Bluetooth** sú o úroveň nižšie, pod **Nastavenia → Konfigurácia zariadenia**.
**Sieť** sa zobrazí len na uzloch s Wi-Fi alebo Ethernetom a **Bluetooth** len na uzloch s Bluetooth.

Pole **Hľadať v nastaveniach** hore na obrazovke **Nastavenia** nájde nastavenie podľa jeho názvu, popisu alebo súvisiaceho pojmu, napríklad *ttl* pre **Hop Limit**. Keď vyberiete výsledok, otvorí sa obrazovka, na ktorej nastavenie je, posunie sa na ne a na chvíľu sa zvýrazní. Keď spravujete vzdialený uzol, výsledky nezahŕňajú nastavenia tejto aplikácie v telefóne.

Keď nie je pripojený žiadny uzol, obrazovky sa otvoria a ukážu nastavenia naposledy načítané z vášho uzla, pod riadkom *Pripojte sa k rádiu, aby ste mohli tieto nastavenia meniť.* Ovládacie prvky sú vypnuté, kým sa nepripojí uzol.

Nastavenia používajú štandardné ovládacie prvky — rozbaľovacie zoznamy, prepínače a posuvníky:

| Ovládací prvok | Snímka obrazovky |
|---------|------------|
| Rozbaľovací zoznam | ![Nastavenie s rozbaľovacím zoznamom, rozbalené na zobrazenie možností](../../assets/screenshots/settings_dropdown.png) |
| Prepínač | ![Nastavenie s prepínačom v zapnutej polohe](../../assets/screenshots/settings_switch.png) |
| Posuvník | ![Nastavenie s posuvníkom a zobrazenou aktuálnou číselnou hodnotou](../../assets/screenshots/settings_slider.png) |

## Nastavenia používateľa

### Profil používateľa

Na **Nastavenia → Používateľ**. Obrazovka tiež zobrazuje len na čítanie **ID uzla** a **Model hardvéru**.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Licencovaný rádioamatér (Ham) | Zapnite, ak máte licenciu rádioamatéra. Zapnutie sa potvrdzuje v dialógu, pretože licencovaný režim odstráni šifrovacie kľúče kanálov a všetku komunikáciu posiela ako nešifrovanú. Na firmvéri, ktorý podpisuje pakety, súhrn doplní, že podpísaný NodeInfo spája vašu volaciu značku s kľúčom uzla, ale nedokazuje, že máte licenciu, a že podpis zistí zmeny, no neurobí komunikáciu súkromnou ani nezabráni opakovaniu. Na vašom uzle potom premenuje **Dlhý názov** na **Volacia značka** (až 7 znakov) a pridá samostatný, voliteľný **Dlhý názov**, ktorý sa pripojí k volacej značke. Pri vzdialenej správe pole ostane **Dlhý názov** | Vypnuté |
| Dlhý názov | Názov, ktorý váš uzol vysiela. Až 24 bajtov na firmvéri 2.8 alebo novšom a 39 na starších. Ak chcete iný uzol premenovať len na tomto zariadení, pozrite [Zobrazované názvy](nodes#zobrazované-názvy) | Nastaví firmvér |
| Krátky názov | Až štyri znaky | Nastaví firmvér |
| Stavová správa | Krátky verejný voľný text o stave, ktorý iné uzly zobrazia pri vašom uzle, až 80 bajtov. Vymaže sa tlačidlom **✕** v poli. Uzol ju vysiela do siete, keď ju zmeníte, a potom znova každých 12 hodín. Potrebuje firmvér 2.7.20 alebo novší, inak sa nezobrazí | Prázdne |
| Nedá sa osloviť | Označí uzol ako nemonitorovaný alebo infraštruktúrny, ktorému by nikto nemal posielať správy. Táto aplikácia ho v zozname uzlov zobrazuje ikonou. Na zmenu treba firmvér 2.6.9 alebo novší | Vypnuté |

### Uplatnenie zmien

Pätička sa zobrazí hneď, ako niečo zmeníte. **Zahodiť** zruší zmenu a druhé tlačidlo ju zapíše do uzla: na obrazovkách, ktoré firmvér uplatní reštartom — Poloha, Sieť, Bluetooth, Zabezpečenie a väčšina obrazoviek modulov — sa volá **Uložiť a reštartovať**, inde **Uložiť**.

Stavová správa sa ukladá tým istým **Uložiť**, ale uzol kvôli nej nikdy nereštartuje — a rovnako ako zvyšok tejto obrazovky sa dá upraviť aj na vzdialenom uzle, ktorý spravujete. Pre váš vlastný uzol je pri pripojení skratka: podržte prst na svojom uzle v [zozname uzlov](nodes.md) a vyberte **Aktualizovať stav**. Staršie firmvéry a odpojený uzol skratku nemajú — pole samotné je stále cesta.

## Nastavenia zariadenia

Na **Nastavenia → Konfigurácia zariadenia → Zariadenie**. Tieto nastavenia určujú úlohu uzla v sieti a jeho lokálne správanie hardvéru.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| GPIO tlačidla / GPIO bzučiaka | Pokročilé: na ktoré piny sú pripojené používateľské tlačidlo a PWM bzučiak | 0 (predvolené podľa dosky) |
| Úloha zariadenia | Správanie uzla: **Klient**, **Klient bez hlasu**, **Skrytý klient**, **Základňa klienta**, **Smerovač**, **Smerovač s oneskorením**, **Sledovač**, **Senzor**, **TAK**, **TAK sledovač** alebo **Nájdi a odnes**. Popis vybranej úlohy sa zobrazí pod poľom. Pri výbere **Smerovač** alebo **Smerovač s oneskorením** sa otvorí dialóg, v ktorom potvrdíte, že ste si prečítali pokyny k úlohe zariadenia, a až potom sa aktivuje **Súhlasím** | Klient |
| Vypnúť LED signalizáciu | Riadi blikajúcu stavovú LED. Napriek názvu je prepínač zapnutý, keď LED bliká | Zapnuté (LED bliká) |
| Dvojité ťuknutie ako tlačidlo | Dvojité ťuknutie na podporovanom akcelerometri považovať za stlačenie tlačidla | Vypnuté |
| Interval vysielania informácií o uzle | Ako často sa uzol znova ohlási. Rozbaľovací zoznam pevných intervalov: **Nenastavené**, potom 3 až 72 hodín | 3 hodiny |
| Režim preposielania | Ktoré pakety uzol prenáša ďalej: **Všetky**, **Všetky bez dekódovania**, **Iba lokálne**, **Iba známe**, **Žiadne** alebo **Iba základné portnumy**. Popis vybraného režimu sa zobrazí pod poľom. **Žiadne** nie je povolené pri úlohách smerovača | Všetky |
| Časové pásmo | Reťazec časového pásma POSIX pre dátumy na displeji uzla a v jeho denníku. **Použiť časové pásmo tohto zariadenia** ho vyplní podľa telefónu alebo počítača, na ktorom beží aplikácia, a **✕** ho vymaže | Prázdne |
| Trojité kliknutie na ad hoc ping | Pri trojitom kliknutí na používateľské tlačidlo odošle polohu na primárnom kanáli | Zapnuté |

## Nastavenia LoRa

Na **Nastavenia → LoRa**. Tieto nastavenia určujú, kde a ako uzol vysiela. Región, predvoľba a ručné nastavenia modemu sú na karte **Možnosti**. Ostatné sú na karte **Rozšírené**.

> ⚠️ **Dôležité:** Prevádzka bez správneho regiónu môže porušovať miestne predpisy pre rádiové vysielanie. Podrobnosti nájdete v [návode na nastavenie regiónu](https://meshtastic.org/docs/getting-started/initial-config) na meshtastic.org.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Šírka pásma (kHz) | Len ručný režim: šírka kanála v kHz, zadáva sa priamo. V regióne 2,4 GHz aplikácia namiesto toho ponúkne zoznam šírok pásma, ktoré uzol podporuje, a na jeho čele je **Predvolené (812,5 kHz)**. Uložená hodnota, ktorá nie je v tomto zozname, sa zobrazí ako *Nepodporované* a bráni uloženiu, kým nevyberiete podporovanú | Podľa predvoľby |
| Kódovací pomer | Len ručný režim: 5 až 8, menovateľ zlomku 4/n. Väčšia redundancia stojí viac času na vysielanie | Podľa predvoľby |
| Prepísanie kódovacieho pomeru | Len režim predvoľby, firmvér 2.7.18 alebo novší: zvýši kódovací pomer predvoľby pre väčšiu opravu chýb, pričom ponechá jej šírku pásma a rozprestieracie číslo. Ponúkajú sa len pomery vyššie ako pomer predvoľby a predvoľba už na 4/8 nemá žiadne. Uzly na rovnakej predvoľbe sa stále počujú, no každý paket trvá vo vzduchu dlhšie a zaberá viac z cyklu vysielania. Prepnutie na predvoľbu, ktorá prepísanie už spĺňa, ho vráti na predvolené nastavenie predvoľby | Predvolené predvoľby |
| Prepísanie frekvencie | Úplne prepíše vypočítanú pracovnú frekvenciu v MHz. Nepridáva sa k vypočítanej hodnote. Kým je 0, pole zobrazuje vypočítanú frekvenciu a vedľa nej **Automaticky** | 0 (použiť vypočítanú) |
| Frekvenčný slot | Ktorý slot v pásme regiónu použiť. Pri 0 región vyberie slot, zvyčajne podľa názvu primárneho kanála, a pole zobrazuje tento slot a vedľa neho **Automaticky** | 0 (automaticky) |
| Limit skokov | Koľkokrát sa správa môže zopakovať, kým sa prestane preposielať, 0 až 7 | 3 |
| Ignorovať MQTT | Zahodiť pakety, ktoré prišli z MQTT namiesto vzduchom. Firmvér to zapne automaticky, kedykoľvek nastavíte región s obmedzením cyklu vysielania — pásma EÚ, Thajsko a Ukrajina 433 | Vypnuté, kým nenastavíte región s obmedzeným cyklom |
| Môže ísť na MQTT | Povoliť, aby brány preposielali vaše pakety na MQTT | Vypnuté |
| Prepísať cyklus vysielania | Ignoruje obmedzenie cyklu vysielania regiónu. V väčšine regiónov je to nezákonné; zapnite to len vtedy, ak to dovoľuje vaša licencia | Vypnuté |
| Ventilátor zosilňovača vypnutý | Vypne ventilátor výkonového zosilňovača. Zobrazí sa len na hardvéri, ktorý ho má | Vypnuté |
| Predvoľby | Kompromis medzi rýchlosťou a dosahom, uvedený celým názvom, napríklad **Long Range - Fast**. Pozri [Modemové predvoľby](#modemové-predvoľby) | Long Fast. Keď sa uzlu s firmvérom 2.8 alebo novším prvýkrát nastaví región Spojené štáty, aplikácia vyberie Long Turbo |
| Región | Regulačný región pre frekvenčné pásma. Musíte ho nastaviť pred vysielaním. Na firmvéri 2.8 alebo novšom prvý nastavený región vytvorí aj identifikačný kľúč uzla a dá mu nové číslo uzla | Nenastavené (treba nakonfigurovať) |
| Zosilnenie príjmu (RX Boosted) | Dodatočné zosilnenie príjmu na rádiách SX126x; mierne zvýši spotrebu prúdu | Zapnuté |
| Rozprestieracie číslo | Len ručný režim: 5 až 12. Vyššie číslo dosiahne ďalej, ale pomalšie. Na rádiách SX127x (RF95) firmvér nepríjme 5 ani 6 a namiesto nich použije 11 | Podľa predvoľby |
| Vysielanie povolené | Keď to vypnete, uzol bude len prijímať | Zapnuté |
| Výkon vysielania | V dBm. 0 použije najvyšší výkon povolený v regióne, čo vyhovuje väčšine uzlov | 0 (maximum regiónu) |
| Transparentný režim | Urobí z uzla surový LoRa modem pre iný program, napríklad meshtasticd. Pred zapnutím aplikácia žiada potvrdenie, pretože kým je zapnutý, z aplikácie prestanú fungovať správy, polohy, aktualizácie uzlov a vzdialená správa. Môžete ho meniť len na uzle, ku ktorému ste pripojení; vzdialený uzol, ktorý ho má zapnutý, ho zobrazuje len na čítanie, lebo vzdialená správa k uzlu v transparentnom režime nedosiahne. Firmvér, ktorý ho nepodporuje, nastavenie ignoruje a uloženie to oznámi. Pozri [Transparentný režim](connections#transparentný-režim) | Vypnuté |
| Použiť predvoľbu | Vypnite, ak chcete **Rozprestieracie číslo**, **Kódovací pomer** a **Šírku pásma** nastaviť ručne namiesto prevzatia z predvoľby modemu | Zapnuté |

Zoznam predvolieb je tiež filtrovaný podľa toho, čo váš región legálne dovoľuje, takže predvoľba povolená v jednom regióne sa v inom nezobrazí. Zmena regiónu preto môže urobiť vašu aktuálnu predvoľbu nelegálnou — aplikácia ju opraví a prepne na predvolenú predvoľbu regiónu, namiesto aby nechala nepoužiteľné nastavenie. Samotný zoznam regiónov filtruje podľa toho, čo podporuje váš firmvér, takže regióny pridané vo verzii 2.8 sa zobrazia len na verzii 2.8 alebo novšej, spolu s tým regiónom, ktorý už uzol má nastavený.

Niektoré regióny sú pridelené rádioamatérom a ich predvoľby môžu používať len licencovaní operátori. Na firmvéri 2.8 alebo novšom aplikácia tieto regióny pozná a celý zoznam **Predvoľby** zašedí, kým nezapnete **Licencovaný rádioamatér (Ham)** pre uzol, ktorý konfigurujete; text pod poľom to pri zašedení hovorí.

### Modemové predvoľby

Predvoľby Lite, Narrow, Medium Turbo a Tiny potrebujú firmvér 2.8 alebo novší — na starších uzloch ich aplikácia skrýva.

Táto tabuľka používa krátke názvy. Rozbaľovací zoznam **Predvoľby** ich napíše celé, napríklad **Long Range - Fast**, **Short Range - Turbo** a **Lite - Slow**.

Hodnoty **Limit SNR** sú záporné úmyselne. LoRa dokáže dekódovať signály *pod* úrovňou šumu, takže zápornejší limit znamená, že predvoľba toleruje slabší a hlučnejší signál (väčší dosah). Úplné vysvetlenie nájdete v [Ako funguje merač signálu](signal-meter).

| Predvoľba | Dosah | Rýchlosť | Limit SNR | Najlepšie pre |
|--------|-------|-------|-----------|----------|
| Short Turbo | ~1 km | 21,9 kb/s | −7,5 dB | Hustá mestská zástavba s priamou viditeľnosťou; náročné na dáta |
| Short Fast | ~3 km | 10,9 kb/s | −7,5 dB | Mestské štvrte; budovy vzdialené pár blokov |
| Short Slow | ~5 km | 6,25 kb/s | −10 dB | Prímestský krátky dosah; stredná hustota budov |
| Medium Fast | ~5 km | 3,52 kb/s | −12,5 dB | Prímestské oblasti; stredná hustota budov |
| Medium Slow | ~8 km | 1,95 kb/s | −15 dB | Prímestské/vidiecke; stredný dosah pri nižšej rýchlosti |
| Long Turbo | ~10 km | 1,34 kb/s | −17,5 dB | Podobný dosah ako Long Fast, ale s šírkou pásma 500 kHz; vyššia priepustnosť |
| Long Fast | ~10 km | 1,1 kb/s | −17,5 dB | **Všeobecné použitie (predvolené)** — vyvážený dosah a rýchlosť |
| Long Moderate | ~20 km | 0,34 kb/s | −17,5 dB | Vidiek s určitým terénom; občasné použitie |
| Lite Fast | ~5 km | 1,76 kb/s | −12,5 dB | Pásmo SRD 866 MHz v EÚ (šírka 125 kHz); porovnateľné s Medium Fast |
| Lite Slow | ~10 km | 0,98 kb/s | −15 dB | Pásmo SRD 866 MHz v EÚ (šírka 125 kHz); porovnateľné s Long Fast |
| Narrow Fast | ~5 km | 2,28 kb/s | −7,5 dB | Pásmo 868 MHz v EÚ (šírka 62,5 kHz); vyhýba sa rušeniu iných zariadení |
| Narrow Slow | ~10 km | 1,30 kb/s | −10 dB | Pásmo 868 MHz v EÚ (šírka 62,5 kHz); porovnateľné s Long Fast |
| Medium Turbo | ~5 km | 7,0 kb/s | −12,5 dB | Ako Medium Fast, ale so šírkou pásma 500 kHz; nie je legálne v každom regióne. Potrebuje firmvér 2.8 alebo novší |
| Tiny Fast | ~10 km | 0,68 kb/s | −7,5 dB | Amatérske pásma, ktoré obmedzujú obsadenú šírku pásma; tieto predvoľby používajú 15,6 kHz. Potrebuje firmvér 2.8 alebo novší, rádio SX126x alebo SX127x a TCXO s presnosťou ±5 ppm alebo lepšou |
| Tiny Slow | ~20 km | 0,33 kb/s | −10 dB | Rovnaké obmedzenia pásma ako Tiny Fast, väčší dosah. Rovnaké požiadavky na firmvér, uzol a TCXO |
| Long Slow | ~30 km | 0,18 kb/s | −20 dB | Zastarané. Stále sa dá vybrať, ale môže byť odstránené v budúcom firmvéri |
| Very Long Slow | ~40+ km | 0,09 kb/s | −20 dB | Zastarané. Firmvér 2.6.5 a novší ju už nepodporuje |

#### Výber modemovej predvoľby

Modemová predvoľba riadi základný kompromis medzi **dosahom** a **prenosovou rýchlosťou**:

- **Pomalšie predvoľby** používajú viac rozprestretia, takže signály sa dajú dekódovať pri slabších úrovniach signálu (nižší limit SNR). To znamená väčší dosah, ale menej bajtov za sekundu.
- **Rýchlejšie predvoľby** prenesú viac dát v jednom vysielaní, ale potrebujú silnejší signál na dekódovanie.

**Praktické odporúčania:**

- **Mestská sieť (veľa uzlov, krátke vzdialenosti):** použite **Long Fast** (predvolené) alebo **Short Fast**. Vyššia rýchlosť znamená menej preťaženia vzduchu, keď kanál zdieľa veľa uzlov.
- **Vidiecka/riedka sieť (málo uzlov, veľké vzdialenosti):** použite **Long Moderate**. Keď sú uzly ďaleko, dosah je dôležitejší ako rýchlosť.
- **Súlad s reguláciou 866/868 MHz v EÚ:** použite **Lite Fast**, **Lite Slow**, **Narrow Fast** alebo **Narrow Slow** — sú optimalizované pre pásma SRD/868 MHz v EÚ s užšou šírkou pásma.
- **Pevné infraštruktúrne spoje:** použite **Short Turbo** alebo **Long Turbo** pre vyhradené spoje bod-bod s dobrými anténami a priamou viditeľnosťou.
- **Zmiešané prostredie:** držte sa **Long Fast** — je to komunitná predvolená voľba a zaručuje kompatibilitu s ostatnými vo vašom okolí.

Všetky uzly na rovnakom kanáli musia používať rovnakú modemovú predvoľbu. Uzly s nesúladnými predvoľbami sa nemôžu navzájom dorozumieť, aj keď majú rovnakú frekvenciu a šifrovací kľúč.

Odhady dosahu v tabuľke [Modemové predvoľby](#modemové-predvoľby) predpokladajú rovinatý terén a skromné antény. Výhoda nadmorskej výšky (kopec, strecha) dosah výrazne zvyšuje. Dobre umiestnený Smerovač s Long Fast môže často prekonať uzol pri zemi s Long Slow.

## Nastavenia displeja

Na **Nastavenia → Konfigurácia zariadenia → Displej**. Tieto nastavenia riadia **displej samotného uzla**, nie aplikácie.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| 12-hodinový čas | Zobrazuje hodiny uzla v 12-hodinovom formáte namiesto 24-hodinového | Vypnuté |
| Vždy ukazovať na sever | Zobrazí sa len pri uzle s firmvérom staršim ako 2.7.1 alebo ak je nastavenie ešte zapnuté. Firmvér 2.7.1 a novší ho ignoruje: štýl kompasu sa volí na uzle, v jeho ponuke **Kompas** | Vypnuté |
| Tučný nadpis | Vykreslí nadpis obrazovky tučne | Vypnuté |
| Interval prepínania obrazoviek | Ako často uzol sám prejde na ďalšiu obrazovku: **Nenastavené** (nikdy), alebo 15 sekúnd až 15 minút | Nenastavené |
| Orientácia kompasu | Posun otočenia kompasovej ružice: **0°**, **90°**, **180°** alebo **270°**, každé s variantom **Obrátené** | 0° |
| Režim displeja | Rozloženie obrazovky: **Predvolené rozloženie pre obrazovku 128x64**, **Optimalizované pre 2-farebné displeje**, **Obrátená horná lišta pre 2-farebné displeje** alebo **Farebné TFT displeje** | Predvolené, alebo farebné pri uzloch s farebným displejom |
| Jednotky displeja | **Metrické** alebo **Imperiálne** na displeji uzla | Metrické |
| Otočiť displej | Otočí displej pri inverznej montáži | Vypnuté |
| Dlhé názvy uzlov | Zobrazí na displeji uzla celé názvy uzlov namiesto krátkych. Zobrazí sa pre firmvér 2.7.13 a novší | Vypnuté |
| Bubliny správ | Kreslí správy na displeji uzla ako bubliny. Zobrazí sa pre firmvér 2.7.19 a novší | Zapnuté pri farebnom displeji s šírkou 200 pixelov alebo viac, inak vypnuté |
| Typ OLED | Prepíše automatickú detekciu OLED: **Zistiť automaticky**, **SSD1306**, **SH1106**, **SH1107**, **SH1107 128x128** alebo **SH1107 otočený** | Zistiť automaticky |
| Zapnutie obrazovky na | Ako dlho zostane displej svietiť po stlačení tlačidla alebo prijatí správy: 15 sekúnd až 1 hodina, alebo **Vždy zapnuté** | 10 minút |
| Zobudiť obrazovku ťuknutím alebo pohybom | Rozsvieti obrazovku, keď sa uzol ťukne alebo pohne. Potrebuje akcelerometer | Vypnuté |

## Nastavenia polohy

Na **Nastavenia → Konfigurácia zariadenia → Poloha**. Tieto nastavenia určujú, odkiaľ uzol získa polohu, a ako často sa zdieľa.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Interval vysielania | Najdlhší čas, počas ktorého uzol nevysiela svoju polohu: **Nenastavené**, alebo 1 minúta až 72 hodín | 1 hodina |
| Pevná poloha | Vysiela ručne zadanú **zemepisnú šírku**, **zemepisnú dĺžku** a **nadmorskú výšku** namiesto živého GPS určenia. **Nastaviť z polohy tohto zariadenia** ich vyplní podľa telefónu alebo prehliadača, v ktorom aplikácia beží. V Androide, keď aplikácia nemá prístup k presnej polohe, najprv oň požiada a vy vyberiete presnú alebo približnú. Tlačidlo na nastavenie pevnej polohy podľa vašej polohy už funguje aj na počítači. | Vypnuté |
| GPIO povolenia GPS / GPIO príjmu GPS / GPIO vysielania GPS | Pokročilé: piny, na ktoré je pripojený doplnkový GPS modul. Skryté na doskách, kde výrobca GPS zapojil, pokiaľ niektorý pin už nemá hodnotu | 0 |
| Režim GPS | **Zapnuté**, **Vypnuté** alebo **Nie je prítomné**. Skryté, kým je zapnutá **Pevná poloha** | Závisí od hardvéru |
| Minimálna vzdialenosť | V metroch. Keď je zapnutá **Inteligentná poloha**, koľko sa musíte pohnúť, aby sa vysielanie považovalo za potrebné | 100 m |
| Minimálny interval | Keď je zapnutá **Inteligentná poloha**, najkratší odstup medzi vysielaniami po splnení vzdialenosti | 5 minút |
| Príznaky polohy | Skupina zaškrtávacích políčok, ktoré určujú, ktoré polia sa posielajú spolu s polohou, napríklad nadmorská výška, jej vzťažný bod a presnosť, viditeľné satelity a časová pečiatka | **Nadmorská výška**, **Nadmorská výška je nad morom**, **Rýchlosť vozidla**, **Smer vozidla**, **DOP**, **Počet satelitov** |
| Inteligentná poloha | Vysiela podľa pohybu, nie len podľa hodín | Zapnuté |
| Interval aktualizácie | Ako často uzol žiada GPS o určenie polohy. Skryté, kým je zapnutá **Pevná poloha** | 2 minúty |

## Nastavenia napájania

Na **Nastavenia → Konfigurácia zariadenia → Napájanie**. Tieto nastavenia vymieňajú výdrž batérie za dostupnosť.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Prepísanie multiplikátora ADC | Zapne ručnú korekciu údajov o napätí batérie | Vypnuté |
| Prepísanie ADC | Samotný korekčný faktor, zobrazí sa len keď je prepísanie zapnuté | — |
| Adresa I2C senzora INA_2XX batérie | Adresa externého napájacieho senzora rady INA, ak je osadený | 0 |
| Minimálny čas prebudenia | Najkratší čas, počas ktorého uzol zostane hore po prebudení | 10 sekúnd |
| Úsporný režim | Spí, koľko sa dá. Pri úlohách Sledovač a Senzor to zahŕňa aj rádio LoRa. Nie je určené pre uzol, s ktorým používate aplikáciu, ani pre uzol bez používateľského tlačidla | Vypnuté |
| Vypnutie pri výpadku napájania | Ako dlho po odpojení vonkajšieho napájania sa uzol vypne. **Nenastavené** to vypne a hodnoty pod 30 sekúnd sa zvýšia na 30 | Nenastavené |
| Trvanie hlbokého spánku | Ako dlho trvá najhlbší stav spánku | — |
| Čakanie na Bluetooth | Ako dlho čakať, kým sa telefón pripojí, pred spánkom | 1 minúta |

## Nastavenia siete

Na **Nastavenia → Konfigurácia zariadenia → Sieť**, na uzloch s Wi-Fi alebo Ethernetom. Keď je uzol v sieti, na vrchu sa zobrazí karta **Aktuálne pripojenia:** s jeho **IP adresou Wi-Fi:** alebo **IP adresou Ethernetu:**.

> ⚠️ **Upozornenie:** Zapnutie **Wi-Fi povolené** alebo **Ethernet povolený** ukončí Bluetooth spojenie medzi vaším telefónom a uzlom. Potom sa znova pripojte cez sieť z obrazovky [Pripojenia](connections), alebo vypnite Wi-Fi znova na displeji uzla alebo cez USB. Uloženie tejto obrazovky vždy tiež reštartuje uzol.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Režim adresy | **DHCP**, alebo **Statická** so štyrmi poľami adresy, ktoré nasledujú | DHCP |
| Ethernet povolený | Použije káblové pripojenie. Zobrazí sa len na hardvéri s Ethernetom | Vypnuté |
| IP / brána / maska / DNS | Statická adresa, zobrazí sa len keď je **Režim adresy** **Statická** | — |
| Server NTP | Server na synchronizáciu času | `meshtastic.pool.ntp.org` |
| Heslo | Heslo siete. Zobrazí sa až po zapnutí **Wi-Fi povolené** | — |
| Server Rsyslog | Server na vzdialené zapisovanie denníka | — |
| SSID | Názov siete, ku ktorej sa pripojiť. Zobrazí sa až po zapnutí **Wi-Fi povolené**. **Vybrať Wi-Fi sieť zo zoznamu** zobrazí siete 2,4 GHz okolo telefónu alebo počítača (aktuálna sieť je hore, zámok označuje siete s heslom). Po výbere siete s heslom sa otvorí samostatné okno, ktoré ho vyžiada, a po **Pripojiť** rádio dostane sieť aj heslo okamžite a pripojí sa (ako **Odoslať**); sieť bez hesla sa pripojí hneď. Aplikácia nikdy nečíta uložené heslá telefónu. **Skenovať QR kód Wi-Fi** ich vyplní, aj **Heslo**, zo štandardného QR kódu Wi-Fi; na Androide ich rovnako vyplní priložením telefónu k NFC štítku Wi-Fi, kým je táto obrazovka otvorená, a ak je NFC vypnuté, aplikácia ponúkne otvoriť systémové nastavenia | — |
| Vysielanie UDP | Zdieľa sieťovú komunikáciu s ostatnými uzlami cez miestnu sieť | Vypnuté |
| Wi-Fi povolené | Pripojí uzol k Wi-Fi | Vypnuté |

![Nastavenie siete so zadanou statickou adresou IPv4](../../assets/screenshots/settings_ipv4_field.png)

## Nastavenia Bluetooth

Na **Nastavenia → Konfigurácia zariadenia → Bluetooth**, na uzloch s Bluetooth.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Bluetooth povolené | Zapne alebo vypne Bluetooth uzla | Zapnuté, okrem niektorých uzlov s farebným displejom |
| Pevný PIN | PIN na párovanie, použitý s **Pevný PIN**. Musí mať šesť číslic od 100000 do 999999, takže úvodná nula nie je povolená. Pole sčervenie a **Uložiť** zostane vypnuté, keď upravíte PIN na neplatný, alebo keď je **Režim párovania** **Pevný PIN** a PIN je neplatný | 123456 |
| Režim párovania | **Náhodný PIN**, **Pevný PIN** alebo **Bez PIN (stačí spárovať)** | **Náhodný PIN** na uzloch s displejom, **Pevný PIN** na uzloch bez neho |

## Nastavenia zabezpečenia

Na **Nastavenia → Zabezpečenie**. Obrazovka je rozdelená do kariet: **Pravosť paketov**, **Kľúč priamych správ** (pár kľúčov vášho uzla), **Administrátorské kľúče**, **Denníky** a **Správa**.

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| Administrátorský kľúč | Verejné kľúče, ktorým je dovolené spravovať tento uzol na diaľku, najviac tri | Žiadny |
| Záložné kľúče | Uloží zašifrovanú zálohu kľúčov uzla do tohto telefónu. Len pre váš vlastný uzol a nie v aplikácii pre počítač | — |
| Ladiace denníky | Vypisuje živé ladiace hlásenia cez sériovú linku a cez Bluetooth zobrazuje a exportuje denníky uzla bez polôh | Vypnuté |
| Vymazať zálohu kľúčov | Odstráni uloženú zálohu kľúčov z tohto telefónu | — |
| Spravované zariadenie | Zamkne celý zoznam Konfigurácia, nie len kanály — každé nastavenie uzla sa stane len na čítanie a meniť môže iba administrátor. Dá sa vybrať až vtedy, keď **Administrátorský kľúč** obsahuje 32-bajtový kľúč, a uloženie bez 32-bajtového administrátorského kľúča to vypne. Aplikácia kontroluje len dĺžku, takže pred zapnutím sa uistite, že administrátorské zariadenie má zodpovedajúci súkromný kľúč. Ak sa stratia všetky administrátorské kľúče, jediné riešenie je vymazať uzol cez [Web Flasher](https://flasher.meshtastic.org) | Vypnuté |
| Súkromný kľúč | Súkromný kľúč vášho uzla (chráňte ho). Pri prezeraní iného uzla cez vzdialenú správu sa zobrazuje zakryté — firmvér ho neposiela | Vygeneruje uzol |
| Úroveň ochrany | Ako sa spracovávajú nepodpísané pakety: **Prísne — vyžadovať overenie**, **Vyvážené — uprednostniť overené** alebo **Kompatibilné — prijať nepodpísané**. Potrebuje firmvér, ktorý podporuje podpisovanie paketov; **Prísne** vyžaduje potvrdenie | Kompatibilné |
| Verejný kľúč | Verejný kľúč vášho uzla (len na čítanie) | Odvodený zo súkromného kľúča |
| Obnoviť súkromný kľúč | Vydá nový pár kľúčov pre tento uzol, až po potvrdení. Každý partner, ktorý poznal váš starý kľúč, musí získať nový | — |
| Obnoviť kľúče | Zapíše zálohované kľúče späť do uzla (dostupné, keď existuje záloha) | — |
| Sériová konzola | Sériová konzola cez Stream API | Zapnuté |

### Režim uzamknutia

Uzamknutie zašifruje úložisko zariadenia a pri každom pripojení vyžiada prístupovú frázu. Potrebuje firmvér, ktorý ho podporuje; inak sa tento riadok nezobrazí.

> ⚠️ **Upozornenie:** Prístupovú frázu nie je možné obnoviť. Ak ju stratíte, zariadenie treba vymazať, čím sa zničia jeho kľúče, kanály a nastavenia.

Pri zapnutí sa zobrazí výzva na nastavenie a potvrdenie prístupovej frázy a na potvrdenie, že **uzamkne ladiaci port (SWD) na hardvéri, kde sa uzamknutie prejaví**. Táto časť sa z aplikácie nedá vrátiť späť. Ak neskôr uzamknutie vypnete, úložisko sa dešifruje a zariadenie sa reštartuje, ale port zostane zamknutý. Jeho znovuotvorenie vyžaduje úplné vymazanie čipu cez ladiacu sondu, čo zničí všetko v zariadení.

Spolu s prístupovou frázou nastavíte limity, ktoré relácia automaticky ukončia:

| Pole | Čo robí |
|---|---|
| Zostávajúce štarty | Koľko štartov zariadenia odolá odomknutý stav. Začína na 50 |
| Hodiny do vypršania | Časová dĺžka platnosti odomknutého stavu |
| Limit relácie (minúty) | Limit času behu odomknutého stavu pre každý štart. 0, predvolená hodnota, znamená bez limitu |

Po aktivovaní riadok zobrazí *Aktívne — úložisko zašifrované, toto pripojenie overené*, keď je odomknuté, alebo *Aktívne — na odomknutie tohto pripojenia zadajte prístupovú frázu*, keď nie je. **Zamknúť teraz** okamžite ukončí aktuálnu reláciu. Opakované zlé prístupové frázy sú obmedzené oneskorením, kým to znova skúsite.

## Súvisiace témy

- [Nastavenia — moduly a správa](settings-module-admin) — voliteľné moduly a správa zariadenia
- [Merač signálu](signal-meter) — ako modemové predvoľby ovplyvňujú prahy kvality signálu
- [Konfigurácia LoRa](https://meshtastic.org/docs/configuration/radio/lora) — podrobný prehľad nastavení LoRa na meshtastic.org
- [Počiatočná konfigurácia](https://meshtastic.org/docs/getting-started/initial-config) — návod na nastavenie regiónu na meshtastic.org
