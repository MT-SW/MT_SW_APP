---
title: Mapa a body trasy
parent: Uživatelská příručka
nav_order: 6
last_updated: 2026-12-22
description: Zobrazujte polohy uzlů na mapě, vytvářejte a sdílejte body trasy, spravujte vrstvy mapy, Site Planner a průzkumy signálu a řiďte sdílení polohy a soukromí.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Mapa a body trasy

Obrazovka Mapa zobrazuje zeměpisné polohy uzlů ve vaší mesh síti spolu se sdílenými body trasy.

Ve webové aplikaci fungují mapa, mapy uzlů, stopy, mapa traceroute a mapa objevování na MapLibre a také [Site Planner](#site-planner) a [vrstvy mapy](#vrstvy-mapy). Importované soubory a odhady pokrytí vydrží, dokud neobnovíte stránku nebo nezavřete kartu prohlížeče, a soubory `.kmz` nejde importovat. Offline mapy a stahování terénu jsou jen v aplikacích pro Android a počítač.

## Zobrazení mapy

Mapa zobrazuje:
- **Polohy uzlů** — barevné značky pro každý uzel, který hlásí polohu
- **Body trasy** — sdílené body zájmu
- **Vaše poloha** — vaše aktuální poloha GPS

### Značky uzlů

Každý uzel, který hlásí polohu, se zobrazí jako značka **čip uzlu** s krátkým jménem uzlu. Čip má barvu vlastní identity uzlu (stálou barvu odvozenou z jeho čísla) — stejný čip jako v seznamu uzlů, takže uzel vypadá všude stejně. Barva značky **neudává** stav online nebo offline. Když se poloha uzlu aktualizuje živě, značka krátce pulzuje. Klepnutím na čip otevřete podrobnosti uzlu.

### Ovládání mapy

- **Přiblížení** — roztáhněte prsty nebo použijte tlačítka +/-
- **Posun** — přetažením prozkoumejte
- **Na střed** — klepněte na tlačítko polohy a sledujte svou polohu
- **Klepnutí na uzel** — klepněte na značku uzlu a zobrazte podrobnosti

Plovoucí panel nástrojů nabízí rychlý přístup ke kompasu, výběru typu mapy a vrstev, filtrům uzlů, Site Planner a sledování polohy. Klepnutím na kompas nastavíte sever nahoru, nebo klepnutím na tlačítko polohy budete sledovat svou aktuální polohu. Dokud mapa sleduje vás, kompas místo toho zapíná a vypíná zámek směru, takže se mapa otáčí s telefonem. Na verzích **Google Play** se k nim přidá tlačítko obnovení, když je zobrazena síťová vrstva; na **FOSS** a **počítači** obnovte síťovou vrstvu z jejího vlastního řádku v panelu vrstev.

![Plovoucí panel mapy s kompasem, filtrem, obnovením a ovládáním polohy](../../assets/screenshots/map_controls_overlay.png)

### Filtrování mapy

Klepněte na tlačítko filtru v plovoucím panelu a otevřete **Filtrovat mapu**. **Zobrazení** řídí, co se kreslí: **Jen oblíbené**, **Zobrazit body trasy**, **Zobrazit kruhy přesnosti** a posuvník, který skryje uzly, o kterých se delší dobu nic neozvalo. **Role uzlů** je čip pro každou roli zařízení, plus **Vše**, aby se zobrazily všechny role; vybraný čip znamená, že se ta role zobrazuje. **Uzly** množinu dále zužují pomocí **Skrýt uzly offline**, **Jen přímé uzly**, **Jen podepsané**, **Jen šifrované**, **Bez MQTT**, **Zobrazit ignorované uzly** a **Zahrnout neznámé** — stejná pravidla jako [přepínače filtru](nodes) v seznamu uzlů.

Tečka na tlačítku filtru znamená, že alespoň jeden filtr skrývá uzly — zkontrolujte ji, než usoudíte, že je mesh tichá. Vypnutí **Zobrazit body trasy** skryje každý bod trasy, včetně vašich vlastních. **Zobrazit ignorované uzly** je přidá na mapu, místo aby zobrazovala jen je — na rozdíl od **Zobrazit jen ignorované uzly** v seznamu uzlů.

## Zobrazení AR mesh

Zobrazení mesh kreslí uzly a body trasy nad kamerou telefonu, každý ve směru a ve výšce, kde se nachází, s jeho vzdáleností a stářím jeho polohy. Potřebuje zadní kameru a senzor orientace, takže se objeví jen na telefonech Android, které mají obojí, a to ve verzích Google Play i FOSS. Na počítači není k dispozici. Při otevření se zeptá na přístup ke kameře a pak na polohu.

Klepněte na tlačítko zobrazení mesh (**Otevřít zobrazení mesh**) mezi tlačítky mapy vedle plánovače a uvidíte celou mesh síť. Zobrazení se nejprve otevře jako **panorama terénu**: obzor do všech stran, tak jak jej vidí váš uzel z místa, kde stojí (jeho poloha a výška), s uzly umístěnými na něm. Místo změníte tlačítkem „Od“: váš uzel (výchozí), tento telefon, jakýkoli jiný uzel s polohou, nebo ručně zadanou polohu. Výška antény se ve výchozím nastavení vypočítá z nadmořské výšky uzlu („Od uzlu“) a lze ji nastavit ručně (2, 5, 10, 20, 30 m). Uzly se kreslí jako na mapě (barevný štítek s krátkým jménem) se **zeleným** obrysem, když stojí nad hřbetem před nimi, a **červeným**, když je hřbet schovává. Tažením otáčíte pohled, vyberete rozsah terénu (2, 5, 15, 25, 40, 80 nebo 100 km; načítá jen terén) a odděleně „Uzly do“ (25, 50, 100, 200, 500 nebo 1000 km; výchozí 100 km; uzly za rozsahem terénu se kreslí dál a skrývají je jen kopce uvnitř načteného terénu), a klepnutím na uzel otevřete jeho podrobnosti. „Možnosti“ nastaví výšku antén zobrazených uzlů, faktor radiového horizontu (4/3, nebo 1 pro čistě geometrický), zorné pole (60°–360°), zobrazení jen uzlů v dohledu a názvy. V „Možnostech“ můžete také zapnout **Budovy** (ve výchozím nastavení vypnuto): obzor se zvýší o budovy z OpenStreetMap. Stáhnete je jednou („Stáhnout budovy“, kolem připojeného rádia: každá budova do 15 km, jen vysoké — osm podlaží nebo 20 m a více — při 25, 50 nebo 100 km) a čtou se ze zařízení, takže otevření panoramatu zůstane rychlé; „Smazat uložené budovy“ je odstraní. Jde jen o geometrii: uzel v dohledu může být stále mimo dosah rádia, což rozhodne profil spoje v plánovači. Terén pochází ze stejného zdroje jako plánovač (potřebný je internet) a metoda z pohledu Horizon v MeshRF (GPL-3.0). Ikona fotoaparátu nahoře přepne na zobrazení kamery popsané níže a zpět z kamery vede na panorama. Stopa nebo traceroute se otevře rovnou v zobrazení kamery. Zobrazení se řídí stejným nastavením **Filtrovat mapu** jako mapa. Nabídka podržení v seznamu uzlů, stránka podrobností uzlu, jeho kompasový list, jeho záznam polohy a mapa traceroute také otevřou toto zobrazení. Otevřené z uzlu ukáže jen ten uzel, plus stopu nebo trasu, ze které jste přišli. Panorama se otáčí s telefonem (tlačítko **Kompas**; dotek zobrazení kompas vypne, takže se můžete rozhlížet rukou). Tlačítko **Posunout** ukazuje stejnou mapu jako hlavní (podkladová mapa, přiblížení, uzly jako barevné štítky) s křížkem uprostřed: posuňte jej, pusťte, a panorama se překreslí z nového místa, kdekoli v oblasti (**Zpět k mému uzlu** obnoví výchozí místo). Přepínač **Jen oblíbené** v „Možnostech“ zobrazí jen oblíbené uzly. Uzly, které neudávají přesnou polohu, dostanou **kruhy přesnosti**: na mapě kruh na zemi, v panoramatu elipsu o velikosti nejistoty; vypněte je v „Možnostech“. Rozsah, výšky antén, faktor radiového horizontu a rozsah uzlů se pamatují. Zobrazení používá stejné barvy jako zbytek aplikace. V „Možnostech“ je také **Offline terén**: tlačítko „Uložit terén“ uloží do zařízení terén kolem místa, odkud se díváte, pro každý rozsah až do toho zvoleného v „Kolik terénu uložit“ (2, 5, 15, 25, 40, 80 nebo 100 km; výchozí 100 km) (zabere zhruba deset až několik desítek MB a velikost je zobrazena). Uložený terén funguje bez internetu a panorama i plánovač spoje ho využívají; „Smazat uložený terén“ jej odstraní. Vzhled terénu (vyhlazené hřbety, údolní mlha, struktura skály, lesy, teplé světlo nízkého slunce) závisí na nastavení **Kvalita panoramatu** v „Další možnosti“: _Automaticky_ (výchozí: začne nejlepší a sám klesá, když obraz zadrhává), _Nejlepší_, _Velmi dobrá_ nebo _Dobrá_ (lehká). Ruční volba vypne automatický režim. Hřbety mají skleněný přechod se světlým obrysem; textura skály a lesa (zrnitost a tmavý les na svazích) se zapíná odděleně nastavením **Textura skály a lesa** (ve výchozím nastavení vypnuto).

- **Klepnutí** na uzel otevře jeho stránku podrobností, nebo na bod trasy jeho informace.
- **Podržení** uzlu nebo bodu trasy jej najde. Zobrazení říká, o kolik se otočit a naklonit, telefon cvakne, jak se blížíte k cíli, a jednou pulzuje, když jste na něm.
- Uzel, jehož nejistota polohy pokrývá vaše místo, nemá smysluplný směr, proto se místo toho zobrazí na radaru dole. Namiřte telefon dolů, abyste radar zvětšili.
- Geofence bodů trasy jsou obrysovány a zobrazení oznámí, když jste uvnitř.
- Relace [průzkumu signálu](#průzkum-signálu) zobrazené na mapě jsou vykresleny na zemi kolem vás ve stejných barvách, až zhruba na 300 m. Když průzkum nahrává, zobrazení to oznámí počtem měření, takže můžete projít trasu a sledovat, jak se pokrytí zaplňuje.

Když poloha vašeho telefonu nemá nadmořskou výšku, cíle jsou ve stejné výšce jako vy a zobrazení uvede, že výška je přibližná. Bez přístupu ke kameře nebo když je telefon příliš horký, zobrazení pokračuje jako kompas.

## Body trasy

Body trasy jsou sdílené body zájmu viditelné pro každého ve vaší mesh síti.

### Vytvoření bodu trasy

Váš uzel musí být připojen — mapa ignoruje podržení, když připojen není, protože uložení bodu trasy znamená jeho vysílání.

1. Podržte prst na mapě na požadovaném místě.
2. Zadejte název a volitelný popis.
3. Zvolte ikonu nebo emoji pro bod trasy.
4. Klepněte na **Odeslat**, aby se sdílel s mesh.

Body trasy se vždy vysílají celé mesh síti na primárním kanálu. Na rozdíl od zprávy nelze bod trasy adresovat jednomu kanálu ani poslat jako přímou zprávu.

### Vlastnosti bodu trasy

| Vlastnost | Popis |
|----------|-------------|
| Název | Krátký identifikátor (nejvýše 29 znaků) |
| Popis | Volitelný delší popis |
| Ikona | Značka emoji na mapě |
| Zamčeno | Je-li zamčeno, upravit nebo smazat může jen tvůrce |
| Vypršení | Volitelné datum a čas automatického odstranění |
| Geofence | Volitelná oblast upozornění na vstup a opuštění — viz [Geofence bodů trasy](#geofence-bodů-trasy) |

### Vypršení bodu trasy

Bod trasy zůstává, dokud jej nesmažete, pokud v editoru bodů trasy nezapnete **Vyprší**. Přepínač nastaví vypršení na osm hodin od teď; změňte je výběrem **Datum** a **Čas**. Jakmile tento čas uplyne, bod trasy se odstraní, což se hodí pro dočasné značky, jako jsou místa srazu, nebezpečí nebo místa setkání.

Vypršelé body trasy se z mapy automaticky skryjí, aby nezahlcovaly obraz. Odpočet vypršení vychází z absolutního času, který jste zvolili, ne z délky od chvíle, kdy byl bod trasy vytvořen nebo přijat.

### Geofence bodů trasy

Každý bod trasy může také určovat **geofence** — oblast upozornění — takže vy nebo ostatní dostanete oznámení, když uzel do ní vstoupí nebo ji opustí:

1. Nastavte **poloměr geofence** z předvolených čipů (nebo **Vypnuto**, aby se zakázal), případně klepněte na **Nastavit oblast na mapě** a potom na mapu v místě, kam má sahat kruh kolem špendlíku (vlastní poloměr).
2. Jakmile je oblast nastavena, zapněte **Oznámit při vstupu** a/nebo **Oznámit při opuštění**.
3. Volitelně zapněte **Jen oblíbené**, aby se upozornění omezila na vaše oblíbené uzly.

Protože se body trasy (a jejich geofence) vysílají celé mesh síti, o překročení je ve výchozím nastavení upozorněn jen **tvůrce**. Pokud vám někdo jiný sdílí bod trasy s geofence, jeho podrobnosti nabízejí volbu **Oznamovat mi překročení**, abyste mohli dostávat upozornění na vstup a opuštění i vy.

### Správa bodů trasy

- Klepnutím na bod trasy zobrazíte jeho název, popis a poloměr geofence. V sestavení **Google Play** první klepnutí otevře informační bublinu značky — klepnutím na bublinu otevřete samotný bod trasy
- **Zamčené body trasy** může na mesh změnit jen uzel, který je zamkl
- Odemčené body trasy může upravit kterýkoli člen mesh, když jste připojeni k uzlu — uložení body trasy znovu vysílá
- Potvrzení smazání odstraní vaši vlastní kopii. Chcete-li jej odstranit i z map všech ostatních, v dialogu smazání zvolte **Smazat pro všechny**; tato volba se objeví jen u bodu trasy, který smíte změnit (odemčený, nebo zamčený vámi), a jen když jste připojeni

## Vrstvy mapy

Klepněte na ikonu vrstev na mapě a otevřete **Spravovat vrstvy mapy**. Importuje vaše vlastní překryvy ve formátu `.kml`, `.kmz` nebo GeoJSON, včetně překryvů pozemních KMZ (georeferencované obrázky, například exportované topografické nebo letecké dlaždice), které se zobrazí v jejich uvedených hranicích. Přidejte jeden výběrem souboru tlačítkem **Přidat vrstvu**, otevřením souboru v MT_SW, nebo jeho sdílením do aplikace z jiné aplikace. Soubor otevřený nebo sdílený tímto způsobem se odmítne, pokud je větší než 50 MB (10 MB u GeoJSON). **Přidat síťovou vrstvu** naopak vezme název a adresu `https://` ukazující na soubor KML nebo GeoJSON (`http://` funguje také na počítači, ale na Androidu jen pro `localhost`); tato vrstva pak má v panelu vlastní tlačítko obnovení. Panel se posouvá jako jedna stránka, takže seznam vrstev zůstane dostupný i pod dlouhým seznamem stažených oblastí. Na verzích **Google Play** tlačítko obnovení na panelu nástrojů znovu načte všechny viditelné síťové vrstvy najednou.

Velikost vrstvy je omezena, aby se chránila paměť: vrstva GeoJSON nad 10 MB a KML nebo KMZ nad 50 MB se při importu odmítnou a nevykreslí se, a soubor `.json`, který není GeoJSON, se odmítne. Na verzích **Google Play** vrstva s více podrobnostmi, než se mapa vejde vykreslit, zůstane nevykreslena a zpráva uvede její název.

Importované vrstvy jsou vypsány s přepínačem pro zobrazení a skrytí každé z nich a možností ji odstranit. Každá vrstva — importovaná i vestavěný překryv — má při zapnutí vlastní posuvník průhlednosti, takže překryv lze zeslabit místo pouhého vypnutí. Funguje to ve verzi Google Play, ve verzi FOSS a na **počítači**, který sdílí stejné úložiště vrstev a stejný výběr souborů.

### Site Planner

**Site Planner** odhaduje pokrytí RF pro vysílač a kreslí je na mapu jako barevně označený překryv. Otevřete jej tlačítkem Site Planner v panelu nástrojů mapy, nebo z podrobností uzlu tlačítkem **Odhadnout pokrytí** (zobrazuje se jen u uzlů se známou polohou). Formulář má čtyři části:

- **Lokalita / Vysílač**: název, zeměpisná šířka a délka, **Výkon TX (W)**, **Frekvence (MHz)**, **Výška antény (m)** a **Zisk antény (dBi)**. Čipy jako **Použít aktuální polohu uzlu** a **Použít střed mapy** doplní souřadnice.
- **Přijímač**: **Citlivost přijímače (dBm)** a **Výška přijímače (m)**.
- **Možnosti simulace**: **Maximální dosah (km)**, od 1 do 150.
- **Zobrazení**: **Barevná paleta**.

Klepnutím na **Odhadnout pokrytí** jej spustíte. Aplikace odhad počítá sama, pomocí šíření ITU-R P.1812 nad terénem Mapterhorn, a to stejně na Google Play, FOSS, počítači i webové aplikaci. Terén se stáhne poprvé, když se odhaduje oblast, takže tento krok potřebuje síťové připojení; pokud selže, formulář se vrátí s poznámkou, ať zkontrolujete připojení. Hotový odhad se přidá pod **Spravovat vrstvy mapy** jako vrstva odhadu pokrytí a mapa se na něj přesune.

### Průzkum signálu

Site Planner pokrytí předpovídá; **Průzkum signálu** je měří. Zapněte **Nahrávat** dole v panelu vrstev, pak jděte nebo jeďte se svým rádiem. Každý paket, který rádio zachytí přes LoRa, se zaznamená se sílou signálu (RSSI a SNR) a polohou vašeho telefonu v tu chvíli. Průzkum jen naslouchá: na mesh nic neodesílá.

![Ovládání průzkumu signálu nahrávající relaci, s barevnou legendou, přepínačem tepelné mapy a dvěma seznamovými relacemi](../../assets/screenshots/map_signal_survey.png)

Pokaždé, když zapnete **Nahrávat**, začne nová relace, a vypnutí ji ukončí. Relace se kreslí na mapu během nahrávání: barevné čtverce podél vaší trasy, z nichž každý představuje nejčistší měření uvnitř něj. Čtverce mají na úrovni ulice zhruba 50 m a s oddalováním rostou, takže průzkum zůstává vidět i v měřítku města.

- **Barvy** hodnotí nejlepší SNR čtverce vůči presetu modemu, na kterém byla relace nahrána; je to stejné hodnocení jako u měřiče signálu: zelená je dobrá, žlutá přijatelná, oranžová špatná a červená příliš slabá, aby se na ni dalo spolehnout. Viz [Jak funguje měřič signálu](signal-meter).
- **Klepněte na čtverec** pro jeho SNR a RSSI, kolik měření obsahuje, kolik uzlů tam bylo slyšet a kdy dorazilo poslední. Z čtverce vedou čáry ke každému uzlu, který tam byl slyšet přímo, v barvě signálu daného uzlu, takže vidíte, který uzel pokrývá kterou ulici. Čára končí tam, kde uzel hlásí svou polohu, s přesností, kterou sdílí; uzel, který žádnou polohu nesdílí, čáru nedostane.
- **Zobrazit jako tepelnou mapu** nahradí čtverce hladkou září ve stejných barvách. Každá barva září tam, kde trasa prošla čtverci s tímto hodnocením, takže místo, kde jste stáli dlouho, nesvítí jasněji než místo, kolem něhož jste jen projeli. Čtverce nelze klepnutím vybrat, dokud je zobrazena tepelná mapa.
- **V [zobrazení AR mesh](#zobrazení-ar-mesh)** se viditelné relace malují na zem kolem vás.
- **Relace** jsou vypsány pod přepínačem, nejnovější nahoře. Oko zobrazí nebo skryje relaci na mapě, tlačítko stažení vyexportuje její měření jako CSV do souboru, který vyberete, a koš ji smaže.

Nahrávání je vypnuté, dokud je nezapnete, a zůstává zapnuté, dokud jej nevypnete nebo se aplikace neukončí, takže dál používá polohu, i když aplikace běží na pozadí. Měření se uchovávají pro každé rádio. Zůstávají v zařízení, pokud je nevyexportujete, a jsou zahrnuta do zálohy databáze. Měření se umístí tam, kde je rádio: podle vlastního GPS rádia, pokud je jeho poslední zaměření mladší než 15 sekund, jinak podle polohy telefonu, pokud je mladší než 15 sekund a přesná na 50 m, nebo pokud neudává žádnou přesnost. Rádio s pevnou polohou, nebo GPS hlásící, že stojí na místě, se umístí na tuto polohu. U rádia připojeného přes síť se poloha telefonu použije jen tehdy, když rádio nehlásí vlastní polohu, protože rádio může být jinde. Bez obojího se nezaznamená nic; řádek pod **Nahrávat** říká, co chybí, a má tlačítko k udělení přístupu nebo otevření nastavení polohy. Nahrávání je také pozastaveno, když není připojeno žádné rádio, a prvních 15 sekund po připojení. Průzkum signálu funguje na Androidu, iPhonu/iPadu i na počítači. Počítač nemá vlastní polohu, takže používá jen GPS polohu připojeného rádia; dokud ji rádio nenahlásí, řádek pod **Nahrávat** říká, že na ni čeká.

## Sdílení polohy

### Zapnutí sdílení polohy

Váš uzel sdílí svou polohu GPS podle těchto nastavení:
- **Interval vysílání** — sdílí polohu podle pevného časovače
- **Chytrá poloha** — sdílí ji, až se dostatečně přesunete; **Minimální interval** nastavuje nejkratší rozestup vysílání a **Minimální vzdálenost**, jak daleko se musíte pohnout
- **Pevná poloha** — zveřejní zeměpisnou šířku, délku a nadmořskou výšku, které zadáte ručně, místo údaje GPS
- **Režim GPS** — **Zapnuto**, **Vypnuto**, nebo **Není přítomno** u tohoto hardwaru; nabízí se jen tehdy, když je **Pevná poloha** vypnutá

Chování polohy nastavíte v **Nastavení → Konfigurace zařízení → Poloha**; uložení jej restartuje uzel. Bez připojení se obrazovka otevře jen pro čtení s výzvou k připojení před jakoukoli změnou. Úplný seznam polí najdete v [Nastavení — Rádio a uživatel](settings-radio-user).

### Ochrana soukromí

> 🔒 **Soukromí:** Údaje o poloze se vysílají všem uzlům na vašem kanálu. Pokud nechcete sdílet svou polohu, nastavte **Režim GPS** na **Vypnuto**, nebo použijte **Pevnou polohu** jinde. Chcete-li dál sdílet polohu bez přesného určení, upravte kanál v **Nastavení → Kanály**, vypněte **Přesná poloha** a nastavte posuvník pod ním — kanál pak zveřejní přibližnou oblast, zobrazenou jako ± vzdálenost, místo přesného bodu. Kanál, který není bezpečně zašifrován (klíč o jednom bajtu, výchozí klíč, nebo žádný klíč na primárním kanálu nebo na sekundárním, jehož primární je jedním z nich), nemůže nést přesnou polohu: přepínač je vypnutý s hlášením „Není k dispozici na kanálu, který není bezpečně zašifrovaný“ a posuvník se zastaví na 15 bitech.

## Zdroje map

Každé sestavení nabízí výběr podkladové mapy z panelu nástrojů mapy. Sestavení **Google Play** se otevírají na typech map Google;
sestavení **FOSS** a **počítač** se otevírají na vektorových stylech MapLibre. Dál ve výběru podkladových map
nabízejí všechna tři stejné rastrové podkladové mapy:

| Podkladová mapa | Poznámky |
| --- | --- |
| Normal / Satellite / Terrain / Hybrid | Jen Google Play — typy map Google |
| Liberty | Výchozí na FOSS a počítači. Vektorová uliční mapa |
| Positron | Jen FOSS a počítač. Vektorová mapa s nízkým kontrastem; značky uzlů na ní zůstávají čitelné |
| Dark | Jen FOSS a počítač. Vektorová mapa vhodná pro tmavé motivy |
| OpenStreetMap | Klasické rastrové uliční dlaždice |
| OpenTopoMap | Rastrová topografická mapa |
| USGS Topo / USGS Imagery | Jen pokrytí USA |
| Esri Topo / Esri Imagery | Topografické a satelitní snímky |

Překryvy lze zapnout nad libovolnou podkladovou mapou v panelu vrstev:

- **Srážkový radar** — odrazivost NOAA NEXRAD (pokrytí USA)
- **Stínování terénu** — reliéf terénu z online zdroje dlaždic, jen na **FOSS** a **počítači**; Google
  Play kreslí stínování ze staženého offline terénu. Je užitečné pro pochopení, proč spoj selhává,
  protože dosah LoRa je omezen terénem

### Přidání vlastního zdroje dlaždic

Jakýkoli koncový bod dlaždic XYZ lze přidat jako podkladovou mapu na každé verzi i na počítači. Otevřete **Spravovat vlastní zdroje dlaždic**
na úpatí výběru podkladových map a vložte šablonu URL s `{z}`, `{x}` a `{y}`
— případně `{s}`, pokud poskytovatel používá rotující subdomény. Například národní mapová služba:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Na **Androidu** musí šablona používat `https://`; prosté `http://` funguje jen pro `localhost`.

Dlaždice se ukládají na disk, takže posouvání nestahuje znovu to, co jste právě prohlíželi.

Na **Androidu** stejná obrazovka také importuje místní archiv `.mbtiles` pro plně offline použití.

Na verzích **FOSS** nejprve vyberte vektorovou podkladovou mapu — Liberty, Positron nebo Dark —, protože stažení je definováno
vůči vektorovému stylu a tlačítko **Spustit stahování** nad rastrovou mapou zůstává vypnuté. Zaměřte oblast na obrazovce, pak
klepněte na **Spustit stahování** v sekci **Správce mezipaměti** v panelu vrstev:
vytvoří se pozastavený balík pokrývající aktuální přiblížení plus dvě úrovně hlouběji. Stažení spustíte
tlačítkem přehrávání na řádku balíku. Zatímco se offline databáze otevírá, sekce ukazuje ukazatel průběhu.
Pokud ji nelze otevřít, sekce ukáže **Offline mapy nejsou na tomto zařízení dostupné** a **Spustit stahování** zůstane vypnuté.
Pokud oblast nelze uložit, sekce ukáže **Tuto oblast se nepodařilo uložit pro použití offline**.

Na **Google Play** sekce **Správce offline** v panelu vrstev stahuje vlastní offline oblasti — vodstvo, silnice a správní hranice
vyňaté z veřejného datasetu podkladové mapy Protomaps — kreslené přímo jako tvary mapy místo rastrových dlaždic.
Zaměřte oblast, klepněte na **Spustit stahování** a až dokončí, zapněte **Zobrazit na mapě**, aby se nakreslila.
Přepínač je ve výchozím nastavení vypnutý, takže stahování nikdy nezakryje živou mapu bez vašeho vědomí.
Bez sítě také pojmenuje místa a vodní plochy v zobrazené oblasti.
**Počítač** nemá stahování offline podkladových map, ačkoli offline terén popsaný dál tam funguje.

### Offline terén

Stínování terénu a výškové vrstevnice lze také stáhnout pro offline použití, takže stažená oblast ukáže, proč spoj selhává,
i bez sítě. Data terénu pocházejí z Mapterhorn a jsou uvedena na mapě.
Na **Google Play** má každá stažená oblast v seznamu **Správce offline** tlačítko **Stáhnout terén**.
Terén se připojí k dané oblasti a sdílí její limit úložiště; oblast, která je pro terén
příliš velká, vás požádá o přiblížení nebo výběr menší oblasti. Jakmile je terén stažen, tlačítko ustoupí přepínačům **Stínování terénu**
a **Vrstevnice**, oba vypnuté, dokud je nezapnete. Stínování se kreslí naplno do jedné úrovně přiblížení za nejhlubším staženým terénem
pro dané místo, do poloviny síly při dvou úrovních za ním a je pryč při třech; vrstevnice se kreslí dál.
Na **Google Play** zapnutí **Stínování terénu** nabídne také **Stínovat údolí**, ve výchozím nastavení vypnuté, které ztmaví údolí
a rokle podle toho, jak málo oblohy vidí, bez ohledu na to, kam jsou obrácené vůči světlu. Na sestaveních **FOSS** a **Počítač**
má panel vrstev vlastní sekci **Offline terén**: zaměřte oblast, klepněte na **Spustit stahování** a stínování a vrstevnice se pak
kreslí automaticky, kdykoli je stažená oblast na obrazovce.

### Práce offline

Pilulka s nápisem **Offline — zobrazena uložená mapová data** se objeví nad mapou, kdykoli zařízení nemá síťové připojení.
Na sestaveních **Google Play**, pokud jste importovali místní archiv `.mbtiles`, se mapa na něj přepne automaticky
ve chvíli, kdy síť vypadne — není třeba žádný přepínač — a po znovupřipojení se vrátí, pokud jste mezitím nevybrali jinou podkladovou mapu.
Na sestaveních **FOSS** se stažená offline oblast vykresluje sama;
pilulka je tam jen informativní.
**Počítač** stahuje offline terén, ale ne balíky podkladových map, takže i pilulka je tam jen informativní.

## Související témata

- [Uzly](nodes) — zobrazení a filtrování seznamu uzlů
- [Metriky uzlu](node-metrics) — kvalita signálu a historie polohy jednotlivých uzlů
- [Místní objevování mesh](discovery) — traceroute a informace o sousedech pro pochopení topologie mesh
- [Jednotky a místní nastavení](units-and-locale) — formáty zobrazení vzdáleností a souřadnic

## Vrstva šíření

Nastavení vrstev mapy má oddíl **Šíření (předpověď počasí)**: barevná vrstva ukazuje, kde počasí rozšiřuje dosah vašeho rádiového pásma. Má volbu druhu, posuvník průhlednosti, posuvník hodin (24hodinová předpověď) a automatické obnovování. Popis: [Funkce MT_SW](mt-sw-features). Data: Open-Meteo.com (CC BY 4.0). Předpověď se stahuje pro **oblasti**: můžete jich přidat několik (až 8), menších, větších, podrobnějších nebo méně podrobných (**Přidat oblast pro tento pohled**, s volbou podrobnosti: normální, podrobná, velmi podrobná). Oblasti se mohou překrývat; kde se to stane, kreslí se nahoře ta s jemnější mřížkou. Každou oblast lze pojmenovat (pole pro název při přidání; nepojmenované se nazývají „Oblast 1, 2…“), a když jich je více, jejich obrysy se kreslí na mapu. Každá oblast se odstraňuje zvlášť svým tlačítkem koše a **Aktualizovat všechny oblasti** stáhne všechny najednou, každou v jejích vlastních hranicích. Oblasti se ukládají v zařízení; automatické obnovování je aktualizuje všechny společně, jakmile je nejstarší předpověď několik hodin stará.
