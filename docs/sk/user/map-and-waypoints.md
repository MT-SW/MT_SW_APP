---
title: Mapa a waypointy
parent: Používateľská príručka
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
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

# Mapa a waypointy

Obrazovka Mapa zobrazuje geografické polohy uzlov vo vašom meshi spolu so zdieľanými waypointmi.

V webovej aplikácii mapa, mapy uzlov, trasy, mapa traceroute a mapa objavovania fungujú na MapLibre a [Plánovač lokalít](#plánovač-lokalít) aj [vrstvy mapy](#vrstvy-mapy) fungujú tam tiež. Importované súbory a odhady pokrytia vydržia, kým obnovíte stránku alebo zatvoríte kartu prehliadača, a súbory `.kmz` sa nedajú importovať. Offline mapy a sťahovanie terénu sú len v aplikáciách pre Android a počítač.

## Zobrazenie mapy

Mapa zobrazuje:
- **Polohy uzlov** — farebné značky pre každý uzol, ktorý hlási polohu
- **Waypointy** — zdieľané body záujmu
- **Vaša poloha** — vaša aktuálna GPS poloha

### Značky uzlov

Každý uzol, ktorý hlási polohu, sa zobrazuje ako značka **čip uzla** s krátkym názvom uzla. Čip má farbu vlastnej identity uzla (stálu farbu odvodenú z jeho čísla uzla) — je to ten istý čip ako v zozname uzlov, takže uzol vyzerá všade rovnako. Farba značky **nekóduje** stav online/offline. Keď sa poloha uzla aktualizuje živo, jeho značka na chvíľu pulzuje. Klepnutím na čip sa otvoria podrobnosti o uzle.

### Ovládanie mapy

- **Priblíženie** — štipnutím alebo tlačidlami +/-
- **Posúvanie** — potiahnite a preskúmajte
- **Stred** — klepnite na tlačidlo polohy a mapa bude sledovať vašu polohu
- **Klepnutie na uzol** — klepnite na značku uzla a zobrazíte podrobnosti

Plávajúci panel nástrojov poskytuje rýchly prístup ku kompasu, výberu typu mapy a vrstiev, filtrom uzlov, Plánovaču lokalít a sledovaniu polohy. Klepnutím na kompas obnovíte orientáciu na sever, alebo klepnutím na tlačidlo polohy budete sledovať svoju aktuálnu polohu. Keď mapa sleduje vás, kompas namiesto toho zapína a vypína zámok smeru, takže sa mapa otáča spolu s telefónom. V zostavách **Google Play** sa k nim pridá tlačidlo obnovenia, kým sa zobrazuje sieťová vrstva; v zostavách **FOSS** a **Desktop** obnovte sieťovú vrstvu z jej vlastného riadku v paneli vrstiev.

![Plávajúci panel nástrojov mapy s ovládaním kompasu, filtra, obnovenia a polohy](../../assets/screenshots/map_controls_overlay.png)

### Filtrovanie mapy

Klepnite na tlačidlo filtra v plávajúcom paneli nástrojov a otvorte **Filtrovať mapu**. **Zobrazenie** určuje, čo sa kreslí: **Iba obľúbené**, **Zobraziť waypointy**, **Zobraziť kruhy presnosti** a posuvník, ktorý skryje uzly, o ktorých sa dlho nič nepočulo. **Roly uzlov** je čip pre každú rolu zariadenia plus **Všetky**, aby sa zobrazili všetky roly; vybraný čip znamená, že sa rola zobrazuje. **Uzly** ďalej zužujú výber pomocou **Skryť offline uzly**, **Zobraziť iba priame uzly**, **Iba podpísané**, **Iba šifrované**, **Vylúčiť MQTT**, **Zobraziť ignorované uzly** a **Zahrnúť neznáme** — rovnaké pravidlá ako [prepínače filtrov](nodes) v zozname uzlov.

Bodka na tlačidle filtra znamená, že aspoň jeden filter skrýva uzly — skontrolujte ju, skôr než usúdite, že mesh je ticho. Vypnutie **Zobraziť waypointy** skryje všetky waypointy vrátane vašich vlastných. **Zobraziť ignorované uzly** ich pridá na mapu namiesto toho, aby zobrazil iba ich — na rozdiel od **Zobraziť iba ignorované uzly** v zozname uzlov.

## Zobrazenie AR siete

Zobrazenie siete kreslí uzly a waypointy cez kameru telefónu, každý v smere a vo výške, kde sa nachádza, s jeho vzdialenosťou a vekom jeho polohy. Potrebuje zadnú kameru a senzor orientácie, preto sa zobrazuje iba na telefónoch Android, ktoré majú oboje, v zostavách Google Play aj FOSS. Na počítači nie je dostupné. Pri otvorení sa najprv pýta na prístup ku kamere a potom na polohu.

Klepnite na tlačidlo zobrazenia siete (**Otvoriť zobrazenie siete**) medzi tlačidlami mapy, vedľa plánovača, aby ste videli celú mesh sieť. Zobrazenie sa najprv otvorí ako **panoráma terénu**: horizont do všetkých strán, tak ako ho vidno z miesta, kde stojí váš uzol (jeho poloha a výška), s uzlami umiestnenými na ňom. Miesto zmeníte tlačidlom „Z“: váš uzol (predvolene), tento telefón, akýkoľvek iný uzol s polohou alebo ručne zadaná poloha. Výška antény sa predvolene odvodí z nadmorskej výšky uzla („Z uzla“) a dá sa nastaviť ručne (2, 5, 10, 20, 30 m). Uzly sa kreslia ako na mape (farebný štítok s krátkym názvom) s **zeleným** obrysom, keď stoja nad hrebeňom pred nimi, a **červeným**, keď ich hrebeň zakrýva. Potiahnutím otáčate pohľad, vyberiete rozsah terénu (2, 5, 15, 25, 40, 80 alebo 100 km; načíta iba terén) a samostatne „Uzly do“ (25, 50, 100, 200, 500 alebo 1000 km; predvolene 100 km; uzly za rozsahom terénu sa stále kreslia a skrývajú ich len kopce v načítanom teréne), a klepnutím na uzol otvoríte jeho podrobnosti. „Možnosti“ nastavujú výšku antén zobrazených uzlov, faktor rádiového horizontu (4/3, alebo 1 pre čisto geometrický), zorné pole (60°–360°) a zobrazenie len uzlov v dohľade a názvov. V „Možnostiach“ môžete tiež zapnúť **Budovy** (predvolene vypnuté): horizont sa zdvihne o budovy z OpenStreetMap. Stiahnete ich raz („Stiahnuť budovy“, okolo pripojeného rádia: všetky budovy do 15 km, len vysoké — osem poschodí alebo 20 m a viac — pri 25, 50 alebo 100 km) a čítajú sa zo zariadenia, takže otvorenie panorámy zostáva rýchle; „Vymazať uložené budovy“ ich odstráni. Je to len geometria: uzol v dohľade môže byť stále mimo dosahu rádia, o čom rozhoduje profil spoja v plánovači. Terén pochádza z rovnakého zdroja ako plánovač (potrebný je internet) a metóda z zobrazenia Horizon v MeshRF (GPL-3.0). Ikona kamery hore prepína na zobrazenie kamery opísané nižšie a späť z kamery sa vrátite na panorámu. Trasa alebo traceroute sa otvorí rovno v zobrazení kamery. Zobrazenie je filtrované rovnakými nastaveniami **Filtrovať mapu** ako mapa. Ponuka podržania v zozname uzlov, stránka podrobností uzla, jeho list kompasu, jeho záznam polohy a mapa traceroute tiež otvárajú zobrazenie. Otvorené z uzla zobrazuje iba ten uzol, plus trasu alebo cestu, odkiaľ ste prišli. Panoráma sa otáča s telefónom (tlačidlo **Kompas**; dotyk zobrazenia kompas vypne, aby ste sa mohli rozhliadať rukou). Tlačidlo **Presunúť** zobrazuje tú istú mapu ako hlavná (podklad, priblíženie, uzly ako farebné štítky) s krížom v strede: presuňte ju a pustite, a panoráma sa prekreslí z nového miesta, kdekoľvek v oblasti (**Späť na môj uzol** obnoví predvolené miesto). Prepínač **Iba obľúbené** v „Možnostiach“ zobrazí len obľúbené uzly. Uzly, ktoré nehlásia presnú polohu, dostanú **kruhy presnosti**: pozemný kruh na mape presunu, elipsu s veľkosťou neistoty v panoráme; vypnete ich v „Možnostiach“. Rozsah, výšky antén, faktor rádiového horizontu a rozsah uzlov sa pamätajú. Zobrazenie používa rovnaké farby ako zvyšok aplikácie. „Možnosti“ obsahujú aj **Offline terén**: tlačidlo „Uložiť terén“ uloží do zariadenia terén okolo miesta, odkiaľ sa díva, pre každý rozsah až po ten zvolený v „Koľko terénu uložiť“ (2, 5, 15, 25, 40, 80 alebo 100 km; predvolene 100 km) (zaberie približne desiatky až niekoľko desiatok MB a veľkosť sa zobrazí). Uložený terén funguje bez internetu a panoráma aj plánovač spojov ho používajú; „Vymazať uložený terén“ ho odstráni. Vzhľad terénu (vyhladené hrebene, údolná hmla, textúra skál, lesy, teplé nízke slnečné svetlo) závisí od nastavenia **Kvalita panorámy** v „Ďalších možnostiach“: _Automaticky_ (predvolene: začne na najlepšej a sama sa stupňuje nadol, keď obraz trhá), _Najlepšia_, _Veľmi dobrá_ alebo _Dobrá_ (ľahká). Ručný výber vypne automatický režim. Hrebene majú sklenený prechod s jemným obrysom; textúru skál a lesa (zrnitosť a tmavý les na svahoch) zapína samostatne nastavenie **Textúra skál a lesa** (predvolene vypnuté).

- **Klepnutie** na uzol otvorí jeho stránku podrobností, alebo na waypoint otvorí jeho info.
- **Podržte dotykom** uzol alebo waypoint a nájdite ho. Zobrazenie ukáže, o koľko sa otočiť a naklonit, telefón cvakne, ako sa približujete, a jednorazovo pulzuje, keď ste na cieli.
- Uzol, ktorého neistota polohy pokrýva vaše vlastné miesto, nemá zmysluplný smer, preto ide namiesto toho na radar dole. Namierte telefón nadol, aby sa radar zväčšil.
- Geofencie waypointov sú vyznačené obrysom a zobrazenie oznámi, keď ste vnútri jedného.
- [Prieskum signálu](#prieskum-signálu) zobrazené na mape sa kreslia na zemi okolo vás, rovnakými farbami, až do asi 300 m. Keď prieskum zaznamenáva, zobrazenie to oznámi počtom odčítaní, takže môžete prejsť trasu a sledovať, ako sa pokrytie dopĺňa.

Keď poloha vášho telefónu nemá nadmorskú výšku, ciele sú v rovnej úrovni s vami a zobrazenie uvádza, že výška je približná. Bez prístupu ku kamere alebo keď je telefón príliš horúci, zobrazenie pokračuje ako kompas.

## Waypointy

Waypointy sú zdieľané body záujmu, viditeľné pre všetkých vo vašom meshi.

### Vytvorenie waypointu

Váš uzol musí byť pripojený — mapa ignoruje podržanie dotykom, keď nie je, lebo uloženie waypointu znamená jeho vysielanie.

1. Podržte prst na mape na požadovanom mieste.
2. Zadajte názov a voliteľný popis.
3. Vyberte ikonu/emodži pre waypoint.
4. Klepnite na **Odoslať**, aby ste ho zdieľali s meshom.

Waypointy sa vždy vysielajú celému meshu na primárnom kanáli. Na rozdiel od správy nemôže byť waypoint adresovaný jednému kanálu ani poslaný ako priama správa.

### Vlastnosti waypointu

| Vlastnosť | Popis |
|----------|-------------|
| Názov | Krátky identifikátor (najviac 29 znakov) |
| Popis | Voliteľný dlhší popis |
| Ikona | Emodži ako vizuálna značka na mape |
| Uzamknutý | Ak je uzamknutý, upraviť alebo zmazať ho môže iba tvorca |
| Expirácia | Voliteľný dátum a čas automatického odstránenia |
| Geofencie | Voliteľná oblasť upozornenia na vstup/výstup — pozri [Geofencie waypointov](#geofencie-waypointov) |

### Expirácia waypointu

Waypoint zostáva, kým ho nezmažete, pokiaľ v editore waypointu nezapnete **Vyprší**. Prepínač nastaví expiráciu na osem hodín vopred; zmeňte ju pomocou výberov **Dátum** a **Čas**. Keď čas uplynie, waypoint sa odstráni, čo vyhovuje dočasným značkám, ako sú zborové body, nebezpečenstvá alebo miesta stretnutia.

Expirované waypointy sa automaticky skryjú z mapy, aby nezahlcovali zobrazenie. Odpočet expirácie vychádza z absolútneho času, ktorý ste zvolili, a nie z trvania od vytvorenia alebo prijatia waypointu.

### Geofencie waypointov

Ľubovoľný waypoint môže tiež definovať **geofenciu** — oblasť upozornenia —, aby ste vy alebo iní dostali oznámenie, keď uzol do nej vstúpi alebo z nej odíde:

1. Nastavte **polomer geofencie** z predvolieb (alebo **Vypnúť**, aby ste ju zakázali), alebo klepnite na **Nastaviť oblasť na mape** a potom na mapu v mieste, kam má siahať kruh okolo špendlíka (vlastný polomer).
2. Keď je oblasť nastavená, zapnite **Oznámiť pri vstupe** a/alebo **Oznámiť pri výstupe**.
3. Voliteľne zapnite **Iba obľúbené**, aby sa upozornenia týkali len vašich obľúbených uzlov.

Keďže waypointy (a ich geofencie) sa vysielajú celému meshu, predvolene upozorňuje iba **tvorca**. Ak vám niekto iný zdieľa waypoint s geofenciou, jeho podrobnosti ponúknu voľbu **Oznámiť mi prechody**, aby ste aj vy mohli dostávať upozornenia na vstup a výstup.

### Správa waypointov

- Klepnutím na waypoint zobrazíte jeho názov, popis a polomer geofencie. V zostavách **Google Play** prvé klepnutie otvorí informačnú bublinu značky — klepnite na bublinu, aby ste otvorili samotný waypoint
- **Uzamknuté waypointy** môže na mesh zmeniť iba uzol, ktorý ich uzamkol
- Odomknuté waypointy môže upraviť ktorýkoľvek člen meshu, keď je pripojený k uzlu — uloženie waypoint znovu vysiela
- Potvrdením zmazania sa odstráni vaša vlastná kópia. Ak ho chcete odstrániť aj z máp všetkých ostatných, v dialógu zmazania vyberte **Zmazať pre všetkých**; toto políčko sa objaví iba pri waypointe, ktorý smiete meniť (odomknutý alebo uzamknutý vami), a len keď ste pripojení

## Vrstvy mapy

Klepnite na ikonu vrstiev na mape a otvorte **Spravovať vrstvy mapy**. Importuje vaše vlastné prekrytia vo formáte `.kml`, `.kmz` alebo GeoJSON, vrátane prekrytí KMZ na zemi (georeferencované obrázky, napríklad exportované topografické alebo letecké dlaždice), ktoré sa prekrývajú na ich uvedených hraniciach. Pridajte ju výberom súboru cez **Pridať vrstvu**, otvorením súboru v MT_SW alebo zdieľaním do aplikácie z inej aplikácie. Súbor otvorený alebo zdieľaný týmto spôsobom sa odmietne, ak má viac ako 50 MB (10 MB pre GeoJSON). **Pridať sieťovú vrstvu** namiesto toho vezme názov a URL `https://` smerujúcu na súbor KML alebo GeoJSON (`http://` funguje aj na počítači, ale na Androide len pre `localhost`); táto vrstva potom má vlastné tlačidlo obnovenia v paneli. Panel sa posúva ako jedna stránka, takže zoznam vrstiev zostane dostupný aj pod dlhým zoznamom stiahnutých oblastí. V zostavách **Google Play** tlačidlo obnovenia na paneli nástrojov znovu načíta naraz všetky viditeľné sieťové vrstvy.

Veľkosť vrstvy je obmedzená kvôli pamäti: vrstva GeoJSON nad 10 MB a KML alebo KMZ nad 50 MB sa pri importe odmietne a nekreslí sa a súbor `.json`, ktorý nie je GeoJSON, sa odmietne. V zostavách **Google Play** vrstva s väčším množstvom detailov, než mapa dokáže nakresliť, sa nevykreslí a správa uvedie jej názov.

Importované vrstvy sú v zozname s prepínačom na zobrazenie/skrytie každej a možnosťou odstrániť ju. Každá vrstva — importovaná alebo vstavané prekrytie — má vlastný posuvník nepriehľadnosti, kým je zapnutá, takže prekrytie možno stlmiť, nielen vypnúť. Funguje to v zostave Google Play, zostave FOSS a na **Desktop**, ktorý zdieľa rovnaké úložisko vrstiev a výber súborov.

### Plánovač lokalít

**Plánovač lokalít** odhaduje pokrytie RF pre vysielač a kreslí ho na mapu ako farebne odlíšené prekrytie. Otvorte ho tlačidlom Plánovač lokalít na paneli nástrojov mapy alebo z podrobností uzla tlačidlom **Odhadnúť pokrytie** (zobrazené len pre uzly so známou polohou). Formulár má štyri časti:

- **Lokalita / vysielač**: názov, zemepisná šírka a dĺžka, **Výkon TX (W)**, **Frekvencia (MHz)**, **Výška antény (m)** a **Zisk antény (dBi)**. Čipy ako **Použiť polohu aktuálneho uzla** a **Použiť stred mapy** vyplnia súradnice.
- **Prijímač**: **Citlivosť prijímača (dBm)** a **Výška prijímača (m)**.
- **Možnosti simulácie**: **Maximálny dosah (km)**, od 1 do 150.
- **Zobrazenie**: **Farebná paleta**.

Klepnite na **Odhadnúť pokrytie**, aby sa spustil. Aplikácia odhad počíta sama podľa modelu šírenia ITU-R P.1812 nad terénom Mapterhorn, rovnako v zostavách Google Play, FOSS, Desktop aj webovej aplikácii. Terén sa stiahne pri prvom odhade oblasti, takže tento krok potrebuje sieťové pripojenie; ak zlyhá, formulár sa vráti s poznámkou, aby ste skontrolovali pripojenie. Hotový odhad sa pridá pod **Spravovať vrstvy mapy** ako vrstva odhadu pokrytia a mapa sa presunie na ňu.

### Prieskum signálu

Plánovač lokalít predpovedá pokrytie; **Prieskum signálu** ho meria. Zapnite **Zaznamenávať** dole v paneli vrstiev a potom choďte alebo jedzte so svojím rádiom. Každý paket, ktorý rádio počuje cez LoRa, sa zaznamená so silou signálu (RSSI a SNR) a polohou vášho telefónu v tom okamihu. Prieskum iba počúva: nič neposiela do meshu.

![Ovládanie prieskumu signálu zaznamenávajúce reláciu, s farebnou legendou, prepínačom teplotnej mapy a dvoma zoznamami relácií](../../assets/screenshots/map_signal_survey.png)

Každé zapnutie **Zaznamenávať** spustí novú reláciu a vypnutie ju ukončí. Relácia sa kreslí na mapu počas záznamu: farebné štvorce pozdĺž vašej trasy, každý predstavuje najjasnejšie odčítanie vnútri neho. Štvorce majú na úrovni ulíc asi 50 m a pri oddialení sa zväčšujú, takže prieskum zostane viditeľný v mierke mesta.

- **Farby** hodnotia najlepší SNR štvorca voči predvoľbe modemu, na ktorej sa relácia zaznamenala, rovnakým hodnotením ako merač signálu: zelená je dobrá, žltá prijateľná, oranžová zlá a červená príliš slabá na spoľahnutie. Pozri [Ako funguje merač signálu](signal-meter).
- **Klepnite na štvorec** pre jeho SNR a RSSI, koľko odčítaní obsahuje, koľko uzlov tam bolo počutých a kedy prišiel posledný. Čiary vedú od štvorca ku každému uzlu počutému priamo tam, farbou signálu toho uzla, takže vidíte, ktorý uzol pokrýva ktorú ulicu. Čiara končí tam, kde uzol hlási svoju polohu, s presnosťou, ktorú zdieľa; uzol, ktorý nezdieľa polohu, čiaru nedostane.
- **Zobraziť ako teplotnú mapu** nahradí štvorce hladkou žiarou v rovnakých farbách. Každá farba žiari tam, kde trasa prešla štvorcami s daným hodnotením, takže miesto, kde ste stáli dlhšie, nežiari jasnejšie ako to, okolo ktorého ste len prešli. Štvorce sa nedajú klepnúť, kým je zobrazená teplotná mapa.
- **V [zobrazení AR siete](#zobrazenie-ar-siete)** sa viditeľné relácie kreslia na zem okolo vás.
- **Relácie** sú vypísané pod prepínačom, najnovšie prvé. Oko zobrazí alebo skryje reláciu na mape, tlačidlo sťahovania exportuje jej odčítania ako CSV do súboru, ktorý zvolíte, a kôš ju zmaže.

Záznam je vypnutý, kým ho nezapnete, a zostáva zapnutý, kým ho nevypnete alebo sa aplikácia neukončí, takže používa polohu aj keď aplikácia beží na pozadí. Odčítania sa ukladajú pre každé rádio. Zostávajú v zariadení, pokiaľ ich nevyexportujete, a sú zahrnuté v zálohe databázy. Odčítanie sa umiestni tam, kde je rádio: podľa vlastnej GPS rádia, kým jeho posledné určenie polohy nemá menej ako 15 sekúnd, inak podľa polohy vášho telefónu, ak má menej ako 15 sekúnd a je presná na 50 m, alebo nehlási žiadnu presnosť. Rádio s pevnou polohou alebo GPS, ktorá hlási, že stojí, sa umiestni na túto polohu. Pri rádiu pripojenom cez sieť sa poloha telefónu používa iba vtedy, keď rádio nehlási vlastnú polohu, lebo rádio môže byť inde. Ak nie je k dispozícii ani jedno, nič sa nezaznamená; riadok pod **Zaznamenávať** uvedie, čo chýba, s tlačidlom na udelenie prístupu alebo otvorenie nastavení polohy. Záznam sa tiež pozastaví, kým nie je pripojené žiadne rádio, a prvých 15 sekúnd po pripojení. Prieskum signálu funguje na Androide, iPhone/iPad a počítači. Počítač nemá vlastnú polohu, takže používa iba GPS polohu pripojeného rádia; kým rádio nehlási polohu, riadok pod **Zaznamenávať** uvádza, že na ňu čaká.

## Zdieľanie polohy

### Zapnutie zdieľania polohy

Váš uzol zdieľa svoju GPS polohu podľa:
- **Interval vysielania** — zdieľa polohu v pevnom časovači
- **Inteligentná poloha** — zdieľa len vtedy, keď sa dostatočne posuniete; **Minimálny interval** nastavuje najkratší odstup medzi vysielaniami a **Minimálna vzdialenosť**, ako ďaleko sa musíte posunúť
- **Pevná poloha** — zverejní zemepisnú šírku, dĺžku a nadmorskú výšku, ktoré zadáte ručne, namiesto údaja GPS
- **Režim GPS** — **Zapnuté**, **Vypnuté** alebo **Nie je prítomné** na tomto hardvéri; ponúka sa len vtedy, keď je **Pevná poloha** vypnutá

Správanie polohy nastavíte v **Nastavenia → Konfigurácia zariadenia → Poloha**; uloženie reštartuje uzol. Bez pripojenia sa obrazovka otvorí len na čítanie s výzvou na pripojenie pred zmenami. Úplný zoznam polí nájdete v [Nastavenia — Rádio a používateľ](settings-radio-user).

### Ohľady na súkromie

> 🔒 **Súkromie:** Údaje o polohe sa vysielajú všetkým uzlom na vašom kanáli. Ak nechcete zdieľať svoju polohu, nastavte **Režim GPS** na **Vypnuté**, alebo použite **Pevnú polohu** niekde inde. Ak chcete zdieľať polohu bez presného určenia, upravte kanál v **Nastavenia → Kanály**, vypnite **Presná poloha** a nastavte posuvník pod ňou — kanál potom zverejní približnú oblasť, zobrazenú ako ± vzdialenosť, namiesto presného bodu. Kanál, ktorý nie je bezpečne šifrovaný (kľúč s jedným bajtom, predvolený kľúč alebo žiadny kľúč na primárnom kanáli alebo na sekundárnom, ktorého primárny je jeden z týchto), nemôže niesť presnú polohu: prepínač je vypnutý s hlásením „Nie je dostupné na kanáli, ktorý nie je bezpečne šifrovaný“ a posuvník sa zastaví na 15 bitoch.

## Zdroje máp

Každá zostava ponúka výber podkladovej mapy z panela nástrojov mapy. Zostavy **Google Play** sa otvoria na vlastných typoch máp Google; zostavy **FOSS** a **Desktop** sa otvoria na vektorových štýloch MapLibre. Ďalej vo výbere podkladovej mapy ponúkajú všetky tri rovnaké rastrové podkladové mapy:

| Podkladová mapa | Poznámky |
| --- | --- |
| Normálna / Satelit / Terén / Hybridná | Len Google Play — vlastné typy máp Google |
| Liberty | Predvolená na FOSS a Desktop. Vektorová uličná mapa |
| Positron | Len FOSS a Desktop. Vektorová mapa s nízkym kontrastom; uzlové značky na nej zostávajú čitateľné |
| Dark | Len FOSS a Desktop. Vektorová mapa vhodná pre tmavé témy |
| OpenStreetMap | Klasické rastrové uličné dlaždice |
| OpenTopoMap | Rastrová topografická |
| USGS Topo / USGS Imagery | Len pokrytie USA |
| Esri Topo / Esri Imagery | Topografické a satelitné snímky |

Ďalšie prekrytia možno zapnúť nad ľubovoľnou podkladovou mapou z panela vrstiev:

- **Radar počasia** — odrazivosť NOAA NEXRAD (pokrytie USA)
- **Tieňovanie reliéfu** — reliéf terénu z online zdroja dlaždíc, len na **FOSS** a **Desktop**; Google
  Play kreslí tieňovanie z stiahnutého offline terénu. Je užitočné na pochopenie, prečo spoj zlyhá, lebo dosah LoRa obmedzuje terén

### Pridanie vlastného zdroja dlaždíc

Ľubovoľný koncový bod dlaždíc XYZ možno pridať ako podkladovú mapu, na každej verzii aj na počítači. Otvorte **Spravovať vlastné zdroje dlaždíc** na päte výberu podkladovej mapy a vložte šablónu URL s `{z}`, `{x}` a `{y}` — a `{s}`, ak poskytovateľ používa rotujúce subdomény. Napríklad národná mapová služba:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

Na **Androide** šablóna musí používať `https://`; obyčajné `http://` funguje len pre `localhost`.

Dlaždice sa ukladajú do vyrovnávacej pamäte na disku, takže posúvanie nesťahuje znova to, čo ste práve videli.

Na **Androide** rovnaká obrazovka importuje aj lokálny archív `.mbtiles` pre úplne offline použitie.

V zostavách **FOSS** najprv vyberte vektorovú podkladovú mapu — Liberty, Positron alebo Dark —, keďže sťahovanie je definované voči vektorovému štýlu a **Spustiť sťahovanie** zostáva vypnuté nad rastrovou. Nastavte na obrazovke oblasť, ktorú chcete, a potom klepnite na **Spustiť sťahovanie** v sekcii **Správca vyrovnávacej pamäte** v paneli vrstiev: vytvorí sa pozastavený balík pokrývajúci aktuálne priblíženie plus dve úrovne hlbšie. Stlačte prehrať na riadku balíka a stiahne sa. Kým sa offline databáza otvára, sekcia zobrazuje ukazovateľ priebehu. Ak sa nedá otvoriť, sekcia zobrazuje **Offline mapy na tomto zariadení nie sú dostupné** a **Spustiť sťahovanie** zostáva vypnuté. Ak oblasť nemožno uložiť, sekcia zobrazí **Túto oblasť sa nepodarilo uložiť na offline použitie**.

V zostave **Google Play** sekcia **Správca offline** v paneli vrstiev sťahuje vlastné offline oblasti — vodu, cesty a administratívne hranice extrahované z verejného dátového súboru podkladovej mapy Protomaps, kreslené priamo ako tvary mapy namiesto rastrových dlaždíc. Nastavte oblasť, klepnite na **Spustiť sťahovanie** a keď skončí, zapnite **Zobraziť na mape**, aby sa nakreslila. Prepínač je predvolene vypnutý, takže sťahovanie nikdy nezakryje živú mapu bez vašej žiadosti. Bez siete pomenúva aj miesta a vodné plochy v zábere. **Desktop** nemá sťahovanie offline podkladových máp, hoci offline terén opísaný ďalej tam funguje.

### Offline terén

Tieňovanie reliéfu a vrstevnice výšok možno tiež stiahnuť na offline použitie, takže stiahnutá oblasť stále ukáže, prečo spoj zlyhá, keď nie je sieť. Údaje o teréne pochádzajú z Mapterhorn a sú uvedené na mape. V zostave **Google Play** každý stiahnutý región v zozname **Správca offline** má tlačidlo **Stiahnuť terén**. Terén patrí k tomuto regiónu a zdieľa jeho limit úložiska; oblasť, ktorá je pre terén príliš veľká, vás vyzve na priblíženie alebo výber menšieho regiónu. Keď je terén stiahnutý, tlačidlo ustúpi prepínačom **Tieňovanie reliéfu** a **Vrstevnice**, obidva vypnuté, kým ich nezapnete. Tieňovanie reliéfu sa kreslí v plnej sile až o jednu úroveň priblíženia za najhlbším stiahnutým terénom pre dané miesto, na polovičnú silu sa stlmí o dve úrovne a o tri zmizne; vrstevnice sa kreslia ďalej. V zostave **Google Play** zapnutie **Tieňovanie reliéfu** tiež ponúka **Stieňovať doliny**, predvolene vypnuté, ktoré stmavuje doliny a rokliny podľa toho, koľko oblohy vidia, bez ohľadu na to, ktorým smerom sú obrátené voči svetlu. V zostavách **FOSS** a **Desktop** má panel vrstiev vlastnú sekciu **Offline terén**: nastavte oblasť, klepnite na **Spustiť sťahovanie** a tieňovanie reliéfu a vrstevnice sa odvtedy kreslia automaticky, kedykoľvek je stiahnutá oblasť vo výhľade.

### Práca offline

Pilulka s nápisom **Offline — zobrazujú sa uložené údaje mapy** sa objaví nad mapou vždy, keď zariadenie nemá sieťové pripojenie. V zostavách **Google Play**, ak ste importovali lokálny archív `.mbtiles`, mapa sa naň automaticky prepne v okamihu, keď sa sieť preruší — nie je potrebný žiadny prepínač — a prepne sa späť po opätovnom pripojení, pokiaľ ste medzitým nevybrali inú podkladovú mapu. V zostavách **FOSS** stiahnutá offline oblasť sa vykresľuje sama; pilulka je tam len informatívna. **Desktop** sťahuje offline terén, ale žiadne balíky podkladových máp, takže aj tam je pilulka len informatívna.

## Súvisiace témy

- [Uzly](nodes) — prezerajte a filtrujte zoznam uzlov
- [Metriky uzla](node-metrics) — kvalita signálu a história polohy jednotlivých uzlov
- [Lokálne objavovanie meshu](discovery) — traceroute a informácie o susedoch na pochopenie topológie meshu
- [Jednotky a jazyk](units-and-locale) — formáty zobrazenia vzdialenosti a súradníc

## Vrstva šírenia

Nastavenia vrstiev mapy majú sekciu **Šírenie (predpoveď počasia)**: farebná vrstva ukazuje, kde počasie rozširuje dosah vášho rádiového pásma. Má výber druhu, posuvník priehľadnosti, posuvník hodín (24-hodinová predpoveď) a automatické obnovenie. Popis: [Funkcie MT_SW](mt-sw-features). Údaje: Open-Meteo.com (CC BY 4.0). Predpoveď sa sťahuje pre **oblasti**: môžete pridať viacero (až 8), menších, väčších, viac alebo menej podrobných (**Pridať oblasť pre toto zobrazenie**, s výberom podrobnosti: normálna, podrobná, veľmi podrobná). Oblasti sa môžu prekrývať; kde sa prekrývajú, na vrchu sa kreslí tá s jemnejšou mriežkou. Každá oblasť môže mať názov (pole na názov pri pridávaní; nepomenované sú „Oblasť 1, 2…“) a pri viacerých sa ich obrysy kreslia na mapu. Každá oblasť sa odstraňuje osobitne svojím tlačidlom koša a **Aktualizovať všetky oblasti** stiahne všetky naraz, každú v jej vlastných hraniciach. Oblasti sa ukladajú do zariadenia; automatické obnovenie ich aktualizuje všetky naraz, keď je najstaršia predpoveď staršia ako niekoľko hodín.
