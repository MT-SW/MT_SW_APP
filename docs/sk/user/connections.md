---
title: Pripojenia
parent: Používateľská príručka
nav_order: 2
last_updated: 2027-01-01
description: Connect your phone, desktop or browser to a mesh node over Bluetooth, USB, TCP/IP or WebSocket.
aliases:
  - bluetooth
  - usb
  - tcp
  - websocket
  - pairing
---

# Pripojenia

MT_SW podporuje viacero spôsobov prenosu, aby mohli váš telefón alebo počítač komunikovať s uzlom.

## Bluetooth (BLE)

Bluetooth Low Energy je predvolený a najbežnejší spôsob pripojenia na Androide.

### Párovanie rádia

1. Zapnite svoj uzol. Väčšina uzlov začne vysielať cez Bluetooth hneď po štarte, takže nie je potrebné prepínať do režimu párovania. Uzly s farebným dotykovým displejom sa dodávajú s vypnutým Bluetooth, preto ho najprv zapnite v ponuke uzla na displeji.
2. Otvorte aplikáciu a prejdite na záložku **Pripojiť**.
3. Ťuknite na **Vyhľadať zariadenia Bluetooth**. V zozname sa zobrazia uzly mesh v dosahu.
4. Vyberte svoj uzol zo zoznamu.
5. Android vás vyzve na párovanie. Ak má váš uzol displej, zobrazí sa šesťmiestny PIN. Zadajte ho do dialógu Androidu. Ak uzol nemá displej, PIN je `123456`.

![Vyhľadávanie zariadení Bluetooth, s nájdeným uzlom v zozname](../../assets/screenshots/connections_bluetooth_scan.png)

### Pripojenie cez QR kód alebo NFC štítok

Niektoré uzly prichádzajú s pripojovacím kódom, vytlačeným na štítku alebo zobrazeným na displeji uzla. Naskenujte ho fotoaparátom telefónu alebo otvorte plávajúce tlačidlo na záložke **Pripojiť**, ťuknite na **Skenovať QR kód pripojenia** a namierte ho na kód. Rovnaké tlačidlo prijme aj odkaz vložený ako URL. Kód môže prísť aj z NFC štítku: priložte telefón k štítku, ktorý obsahuje odkaz vo tvare `meshtastic://meshtastic/connections`, alebo najprv vyberte z tlačidla **Skenovať NFC kód pripojenia**. Aplikácia sa opýta, či sa má pripojiť, a zobrazí adresu uzla a jeho PIN na párovanie, ak ho kód obsahuje. Ťuknite na **Pripojiť**, aplikácia skopíruje PIN a spáruje sa. Až do Androidu 16 aplikácia zadá PIN za vás, a ak to Android odmietne, dialóg párovania sa spýta; na Androide 17 dialóg párovania sa spýta vždy a PIN vložíte vy. Možnosť MT_SW: ak ste v hornej lište zapli ponuku importu (Nastavenia, Funkcie MT_SW), rovnaká ponuka je namiesto plávajúceho tlačidla znamienko plus v hornej časti záložky **Pripojiť**. Na iPhone/iPad ponuka skenuje fotoaparátom (iOS si vyžiada povolenie na fotoaparát) alebo prijme odkaz ako URL; NFC štítky tam nie sú dostupné.

Naskenovaný kód, ktorý nie je pripojovacím kódom mesh, alebo kód s adresou, ktorú aplikácia nevie použiť, zobrazí hlásenie „Tento kód nie je pripojovací kód mesh.“ a nikam sa nepripojí. Sieťová adresa potrebuje hostiteľa a adresa USB potrebuje názov portu. PIN v kóde, ktorý nie je šesťmiestne číslo od 100000 do 999999 (teda bez úvodnej nuly), sa ignoruje a párovanie si ho vyžiada ako obvykle.

Ak chcete vytvoriť kód pripojenia pre uzol, ku ktorému ste pripojení, klepnite na **Print label** (Tlačiť štítok) na karte pripojenia. Tlačí sa štítok pripojenia na tlačiarni štítkov Niimbot D110 alebo B1, rovnako ako [kontakt sa tlačí ako menovka](nodes#printing-a-name-tag), s menami uzla vedľa kódu pod pásom SCAN TO CONNECT pri každej dĺžke štítka. Spodný riadok ukazuje, ako skenovanie pripája (Bluetooth, Wi-Fi alebo Ethernet, s "PIN", ak ho kód obsahuje), a pridáva ID uzla tam, kde sa zmestí; karta B1 má ID uzla na vlastnom riadku a štítok 70 mm ukazuje, ako skenovanie pripája pod krátkym názvom, s ID uzla v páse pri spodnom okraji. Tlačidlo sa zobrazí na telefóne Android s Bluetooth pre uzol pripojený cez Bluetooth alebo sieť; pripojenie USB nemá kód na zdieľanie.

> 🔒 **Bezpečnosť:** Ak je uzol pripojený cez Bluetooth a páruje sa pevným PIN od 100000 do 999999, kód obsahuje tento PIN a ktokoľvek, kto štítok naskenuje, sa môže s uzlom spárovať. Vypnite **Zahrnúť PIN na párovanie** v náhľade tlače, ak chcete vytlačiť iba adresu. PIN sa nikdy netlačí ako text a aplikácia ho nikdy nenastaví ani nezmení. Uzol pripojený cez sieť, alebo uzol, ktorý sa páruje náhodným PIN alebo bez PIN, dostane kód bez PIN.

Ak chcete zmeniť spôsob párovania alebo zapnúť Bluetooth pre uzol, ktorý ho má vypnutý, otvorte **Nastavenia → Konfigurácia zariadenia → Bluetooth**. Pozri [Nastavenia — Rádio a používateľ](settings-radio-user). Viac informácií nájdete v [Konfigurácia Bluetooth](https://meshtastic.org/docs/configuration/radio/bluetooth) na meshtastic.org.

Použite prepínač prenosu — riadok segmentových tlačidiel pod kartou pripojenia — na prepínanie medzi prenosmi Bluetooth, Sieť a USB (aktívny je vždy jeden):

![Obrazovka Pripojenia s prepínačom prenosu zobrazujúcim Bluetooth, Sieť a USB](../../assets/screenshots/connections_transport_filters.png)

Na hardvéri bez Bluetooth LE prepínač vynecháva **Bluetooth** a na hardvéri bez USB hostiteľa vynecháva **USB**. Ak zostane ako jediný prenos **Sieť**, prepínač sa skryje.

> 💡 **Tip:** Ak sa váš uzol nezobrazuje, skontrolujte, či nie je už pripojený k inému telefónu alebo mimo dosahu.

Obrazovka pomenuje všetko na strane aplikácie, čo bráni vyhľadávaniu, a pripojí k tomu riešenie:

| Čo vidíte | Čo to znamená |
|---|---|
| Karta s výzvou **Zariadenia v okolí** | Povolenie nebolo udelené. **Udeliť povolenie** ho vyžiada; keď Android prestane výzvu zobrazovať, tlačidlo sa zmení na **Otvoriť nastavenia**. |
| **Bluetooth je vypnuté** | Adaptér je vypnutý — karta otvorí nastavenia Bluetooth. |
| **Vyhľadávanie Bluetooth tiež potrebuje služby polohy** | Iba Android 11 a staršie: povolenie je udelené, ale systémový prepínač polohy je vypnutý. |
| Žiadna karta a pod nadpisom **Nenašli sa žiadne zariadenia Bluetooth** | Na tejto strane nič nebráni vyhľadávaniu. Uzol je mimo dosahu, vypnutý alebo je už pripojený inde. |

Vysvetlenie je na tejto karte, nie v ovládacom prvku vyhľadávania: ťuknutie na **Vyhľadať zariadenia Bluetooth** po tom, čo ste jednu výzvu odmietli, pýta Android znova priamo.

### Stav pripojenia

Ikona záložky **Pripojiť** na navigačnej lište ukazuje stav pripojenia farbou:

| Ikona | Stav | Popis |
|------|-------|-------|
| 🟢 | Pripojené | Aktívne spojenie s uzlom. Odznak ukazuje použitý prenos: Bluetooth, Wi-Fi alebo USB |
| 🟠 | Pripája sa | Pripája sa, načítava konfiguráciu uzla a zoznam uzlov, alebo sa znovu pripája po výpadku s odpočtom do ďalšieho pokusu |
| 🔴 | Odpojené | Žiadne aktívne spojenie, alebo aplikácia po chybe prestala pokúšať. Ťuknite na **Pripojiť** a skúste znova |
| 🟡 | Zariadenie spí | Uzol úspornému režimu prerušil spojenie Bluetooth, aby spal. Aplikácia čaká, kým sa prebudí a znovu pripojí, nie je to chyba |

Toto sú štyri stavy, ktoré aplikácia rozlišuje. „Zariadenie spí“ je bežné pri úsporných konfiguráciách a nevyžaduje žiadny zásah.

Pri pripájaní ukazuje indikátor stavu aktuálny stav spojenia — ťuknutím na **Zastaviť pripájanie** pokus zrušíte:

![Stav pripájania](../../assets/screenshots/connections_connecting.png)

Stavový riadok pomenuje krok, ktorý prebieha: pripojenie k rádiu, potom načítanie jeho konfigurácie a zoznamu uzlov. Krok, ktorý trvá menej než pol sekundy, sa preskočí a neblikne. Po výpadku odpočítava do ďalšieho pokusu. **Čaká na pripojenie** znamená, že iná časť aplikácie používa spojenie, napríklad aktualizáciu firmvéru cez USB; pripojenie sa začne, keď to skončí. Keď pokus zlyhá, riadok pod ním vysvetlí prečo:

| Hlásenie | Čo robiť |
|---|---|
| Rádio sa nenašlo | Zapnite uzol a priblížte sa. |
| Nepodarilo sa pripojiť | Odpojte uzol od inej aplikácie alebo zariadenia. Inak sa priblížte, alebo zabudnite uzol v nastaveniach Bluetooth a spárujte ho znova. |
| Rádio vyžaduje párovanie | Spárujte, keď to systém vyžiada, s PIN na displeji uzla, alebo s jeho pevným PIN, ak je nastavený. |
| Rádio ukončilo spojenie | Zvyčajne chýba párovanie: skúste znova a keď sa vyžiada, zadajte PIN. |
| Párovanie zlyhalo | Skontrolujte PIN a spárujte znova. |
| Spojenie sa prerušilo | Priblížte sa. Aplikácia pokusy opakuje. |
| Bluetooth je vypnuté | Zapnite ho. Na Androide 11 a staršom hlásenie tiež uvádza služby polohy, ktoré tam vyhľadávanie potrebuje. |

Platformová chybová správa ide do protokolu aplikácie, nie na kartu.

Po pripojení karta pripojenia ukazuje názov uzla a verziu firmvéru, jeho silu signálu cez Bluetooth a jeho predvoľbu modemu LoRa a región, napríklad „Long Range - Fast · United States“. Uzol s vlastnými nastaveniami modemu zobrazí namiesto predvoľby **Vlastné**. Ťuknutím na riadok predvoľby otvoríte obrazovku LoRa.

Ak ešte nie je vybraný žiadny uzol, karta pripojenia hovorí **Nie je vybrané žiadne zariadenie**. Panel bez položiek pod svojim nadpisom to povie, s nápovedou:

| Panel | Čo zobrazuje |
|---|---|
| Bluetooth | **Nenašli sa žiadne zariadenia Bluetooth** a „Uistite sa, že ste v dosahu zariadenia.“ Vyhľadávanie spustíte z hlavičky. |
| Sieť | **Nenašli sa žiadne sieťové zariadenia** a „Uistite sa, že ste pripojení k rovnakej sieti ako zariadenie.“ Zobrazí sa, iba kým nič nebolo nájdené a **Nedávne sieťové zariadenia** sú prázdne. **Pridať zariadenie ručne…** zostáva pod ním. |
| USB | **Nenašli sa žiadne zariadenia USB** a „Na použitie sériovej linky pripojte zariadenie káblom USB s dátami.“ V prehliadači **Nie sú pridané žiadne sériové zariadenia**, s odkazom na **Pridať sériové zariadenie…**. |

### Riešenie problémov s Bluetooth

- **Uzol sa nenašiel:** Vypnite a znova zapnite Bluetooth. Na Androide 11 a staršom skontrolujte aj zapnuté služby polohy systému. Tieto verzie bez nich nevracajú výsledky vyhľadávania.
- **Vyhľadávanie Bluetooth sa nespustilo:** Skúste znova a ak sa to opakuje, vypnite a zapnite Bluetooth.
- **Spojenie sa preruší:** Priblížte sa k uzlu; skontrolujte rušenie.
- **Párovanie zlyhalo alebo sa nedokončilo:** Skontrolujte, či je udelené povolenie **Zariadenia v okolí**, a spárujte znova.
- **Párovanie bolo odmietnuté:** Zabudnite zariadenie v nastaveniach Bluetooth Androidu a skúste znova.
- **Nepodarilo sa vytvoriť stabilné spojenie ani po opakovaných pokusoch:** Aplikácia prestala opakovať po troch neúspešných handshakoch. Uzol, ktorý tu opakovane zlyháva, zvyčajne padá pri opätovnom pripojení. Vypnite a znova zapnite napájanie uzla a potom ho na záložke **Pripojiť** znova ťuknite, aby sa spustil nový pokus.

## USB sériová linka

Pripojenia cez USB sú káblovou alternatívou, užitočnou pre počítač alebo keď Bluetooth nie je k dispozícii.

### Nastavenie

1. Pripojte uzol k telefónu káblom USB s dátami. Nabíjacie káble nemajú dátové vodiče a uzol na takom kábli sa v zozname nikdy neobjaví.
2. Aplikácia si vyžiada povolenie USB. Ťuknite na **Povoliť**.
3. Spojenie sa vytvorí automaticky.

> ℹ️ **Poznámka:** Pripojenia USB vyžadujú podporu OTG na zariadeniach s Androidom.

### Riešenie problémov s USB

- **Povolenie USB zamietnuté:** Odpojte uzol a znova ho zapojte. Android sa pri opätovnom pripojení opýta znova.
- **Uzol nie je v zozname:** Skontrolujte, či kábel prenáša dáta a nie iba napájanie, a či telefón podporuje OTG.

## TCP/IP (sieť)

Niektoré uzly mesh podporujú pripojenie cez Wi-Fi/Ethernet, čo umožňuje spojenia cez TCP vo vašej lokálnej sieti. Najprv dostaňte uzol do svojej siete. Pripojte sa k nemu cez Bluetooth alebo USB, otvorte **Nastavenia → Konfigurácia zariadenia → Sieť** a v časti **Možnosti Wi-Fi** zapnite **Wi-Fi povolené** a zadajte **SSID** a **Heslo**. Obrazovka Sieť sa zobrazí iba pri uzloch, ktorých hardvér podporuje Wi-Fi alebo Ethernet. Keď má uzol adresu, vráťte sa a pripojte sa k nemu cez sieť.

### Pripojenie cez sieť

1. Uistite sa, že uzol je v rovnakej lokálnej sieti ako váš telefón alebo počítač.
2. Na záložke **Pripojiť** vyberte v prepínači prenosu **Sieť**.
3. Uzol vyberte jedným z dvoch spôsobov:
   - **Vyhľadať sieťové zariadenia**: zapnite to, aby sa automaticky našli uzly, ktoré sa ohlasujú v lokálnej sieti (mDNS / `_meshtastic._tcp`). Nájdené zariadenia sa zobrazia v zozname; ťuknutím na jedno sa pripojíte.
   - **Pridať zariadenie ručne…**: zadajte IP adresu uzla (alebo názov hostiteľa) a port (predvolený: `4403`), alebo URL `ws://` či `wss://` na pripojenie cez WebSocket (nižšie).
4. Naposledy použité sieťové adresy sa pamätajú pod **Nedávne sieťové zariadenia** na opätovné pripojenie (podržte prst na položke, ak ju chcete odstrániť).

### WebSocket

Uzol, ktorého firmvér poskytuje WebSocket API pre telefón, odpovedá na `/api/v1/ws`. Vydaný firmvér ho zatiaľ neposkytuje. Zadajte jeho adresu ako URL, napríklad `ws://192.168.1.50` alebo `wss://meshtastic.local:9443`. Cesta predvolene je `/api/v1/ws` a port sa zadáva v URL, takže políčko portu sa nepoužíva. Uzly používajú self-signed certifikát, ktorému aplikácia nedôveruje, preto na Androide a počítači pripájajte cez `ws://`.

Ak uzol na `/api/v1/ws` nemá nič, aplikácia oznámi, že jeho firmvér zatiaľ nepodporuje pripojenia WebSocket, a odporučí aktualizovať firmvér alebo sa pripojiť cez TCP. Ak odmietne spojenie z iného dôvodu, alebo adresa má inú cestu, aplikácia odporučí skontrolovať, či je cesta `/api/v1/ws` a či firmvér uzla má WebSocket API. Aplikácia odmietne WebSocket adresu na porte `4403`, čo je TCP API uzla, a adresu, ktorej schéma nezodpovedá portu: `ws://` na `443` alebo `9443`, na portoch, kde firmvér obsluhuje TLS. Adresy, ktoré sa líšia iba veľkosťou písmen v schéme alebo hostiteľovi, alebo predvoleným portom (`80` pre `ws://`, `443` pre `wss://`), sú to isté zariadenie.

Vyhľadávanie v sieti používa mDNS, ktoré funguje iba vtedy, keď sú telefón aj uzol v tej istej podsieti. Ak telefón nie je vôbec na Wi-Fi, aplikácia upozorní, že sieťové vyhľadávanie nemusí nič nájsť. Na Androide 17 a novších aplikácia potrebuje **povolenie Lokálna sieť**, aby sa vôbec dostala k uzlu vo vašej Wi-Fi, nielen aby ho našla, takže zadanie adresy ručne neobíde odmietnuté povolenie. Udeľte ho z karty na paneli Sieť alebo v časti **Povolenia** v **Nastaveniach**. Uzol s verejnou adresou alebo dosiahnutý cez VPN povolenie nepotrebuje.

### Kedy použiť TCP

- Uzol je v rovnakej lokálnej sieti
- Testovanie so simulovaným uzlom
- Prostredie, kde má Bluetooth problémy s rušením

### Nastavenie Wi-Fi pre mPWRD-OS

**Nastavenia → Nastavenie Wi-Fi pre mPWRD-OS** je samostatný, užší nástroj. Posiela údaje o Wi-Fi cez Bluetooth iba zariadeniam **mPWRD-OS**, vlastným protokolom. Nekonfiguruje Wi-Fi na bežnom mesh uzle. Je dostupný na Androide, počítači a webe.

1. Otvorte obrazovku a počkajte, kým aplikácia hľadá cez Bluetooth, potom ťuknite na svoje zariadenie v zozname. Každý riadok ukazuje názov zariadenia, silu signálu a jeho adresu Bluetooth, ak ju platforma hlási (Android a počítač s Linuxom). Na macOS, iOS a v prehliadači platforma adresu skrýva, preto vyberte podľa názvu. Ak zariadenie v zozname nie je, ťuknite na **Vyhľadať znova**. V prehliadači **Vybrať zariadenie** otvorí vlastný zoznam prehliadača.
2. Odkaz, ktorý zariadenie označuje adresou, najprv zobrazí túto adresu a tlačidlá **Pripojiť** a **Zrušiť**. Porovnajte adresu s adresou na zariadení a potom ťuknite na **Pripojiť**. Ak platforma adresy nehlási, odkaz sa nedá použiť: obrazovka to povie a zariadenie vyberiete sami.
3. Ťuknite na **Vyhľadať siete**, potom vyberte sieť zo zoznamu **Dostupné siete**, alebo zapnite **Skrytá sieť** a zadajte názov do **Názov siete (SSID)**.
4. Zadajte **Heslo** a ťuknite na **Použiť**.
Keď sa zariadenie pripojí k sieti, obrazovka zobrazí **Zariadenie pripojené** s jeho **IP adresou** (**IP nedostupná**, ak ju nenahlásilo) a kartu **Dokončiť nastavenie zariadenia** s predvoleným prihlásením a tlačidlom **Otvoriť SSH klienta**. Prihláste sa cez SSH, aby ste zmenili predvolené používateľské meno a heslo.

Ak sken hlási **Nenašli sa žiadne siete** alebo úplne zlyhá, priblížte telefón k zariadeniu a skenujte znova. Ak sa zobrazí **Nepodarilo sa použiť konfiguráciu Wi-Fi**, skontrolujte heslo a skúste znova.

## Po prvom pripojení

Byť pripojený nie je to isté ako byť schopný vysielať.

Uzol opúšťa výrobu bez nastavenej oblasti LoRa a nevysiela, kým ju nenastavíte. Pri prvom pripojení takého uzla aplikácia otvorí sprievodcu nastavením a záložka **Pripojiť** zobrazí kartu **Nastavte región**, ktorá ho znova otvorí. Nastavenie sa otvorí úvodom (**Ďalej**, alebo **Teraz nie** na odchod) a prevedie vás štyrmi voľbami pred súhrnom:

1. **Región.** Vyhľadajte v zozname región, v ktorom sa nachádzate. Aplikácia navrhne ten, ktorý zodpovedá nastaveniam jazyka a regiónu; potvrďte ho alebo vyberte iný. **Ďalej** zostane nedostupné, kým nie je vybraný región.
2. **Predvoľba.** Predvoľba modemu nastavuje dosah a rýchlosť mesh a všetci v mesh používajú tú istú. **Uložiť** zapíše región a predvoľbu spolu. Na firmvéri staršom ako 2.8 sa uzol po uložení reštartuje a nastavenie pokračuje, keď sa znova pripojí.
3. **Názov.** Zadajte názvy, ktoré ostatní vidia v zoznamoch uzlov a na mapách. Na firmvéri, ktorý to ponúka, stránka má aj **Stavovú správu**. **Uložiť** zapíše názvy a **Preskočiť** pokračuje bez uloženia. Licencovaní operátori túto stránku preskočia.
4. **Blízke mesh siete.** Na uzle s modulom [Mesh Beacon](discovery#mesh-maják) zapnite **Počúvať majáky**, aby ste dostávali pozvánky z blízkych mesh sietí, potom ťuknite na **Pripojiť** alebo **Pridať kanál** pri tej, ktorú ste počuli.

Nastavenie zapisuje iba do uzla, ku ktorému ste pripojení, a iba kým toto spojenie trvá. Ak nastavenie zatvoríte, aplikácia ho pre tento uzol sama znova neotvorí. Keď je región nastavený, karta sa už nezobrazuje. Obrazovka **Nastavenia** má riadok pre váš vlastný uzol, ktorý hovorí **Nastaviť rádio**, kým nie je región nastavený, a **Upraviť nastavenia rádia** potom.

Keď je región nastavený, záložka tiež upozorní, ak je uzol iba na príjem: karta **Vysielanie je vypnuté** s textom „Toto zariadenie môže prijímať, ale nič nevysiela cez LoRa.“ Ťuknutím ju otvoríte obrazovku LoRa a znova zapnete **Vysielanie povolené**. Nenastavený región uzol už aj tak zastaví, preto aplikácia najprv pomenuje to a kartu vysielania zadrží, kým nenastavíte región.

Tieto karty sa zobrazia iba pre uzol, ku ktorému ste pripojení, keď nie je v spravovanom režime a jeho nastavenia sa dajú zapisovať.

Viac informácií nájdete v [Nastavenia — Rádio a používateľ](settings-radio-user#nastavenia-lora).

### Transparentný režim

Uzol v transparentnom režime je rádio pre iný program, napríklad meshtasticd. Preposiela surové rámce LoRa tomuto programu a nerobí nič iné, takže správy, polohy, aktualizácie uzlov a vzdialená správa z aplikácie nefungujú.

Keď sa pripojíte k uzlu, na ktorom je transparentný režim zapnutý, aplikácia zobrazí upozornenie s dvoma možnosťami:

- **Vypnúť** vypne transparentný režim a ostatné nastavenia LoRa nechá, ako boli. Tým sa zastaví každý hostiteľ, ktorý uzol používa ako rádio. Aplikácia oznámi úspech, keď uzol potvrdí, že nastavenie je vypnuté. Ak uzol stále hlási zapnuté, alebo neodpovedá, upozornenie to povie a ponúkne **Skúsiť znova**.
- **Nechať zapnuté** zavrie upozornenie. Karta **Transparentný režim je zapnutý** zostane na záložke **Pripojenia** po zvyšok spojenia; ťuknutím ju otvoríte znova. Upozornenie sa tiež zobrazí pri ďalšom pripojení k uzlu.

Kým je transparentný režim zapnutý, editor správ je nahradený riadkom, ktorý hovorí, že odosielanie je vypnuté, a opätovné odoslanie alebo reakcia sa odmietnu s rovnakým dôvodom. Odpoveď napísaná do upozornenia na správu sa tiež odmietne a upozornenie povie prečo.

Nastavenie môžete zmeniť aj v **Nastavenia → LoRa**, v karte **Rozšírené**, pre uzol, ku ktorému ste pripojení. Vypnutie tam sa potvrdí rovnako: upozornenie nastavenie znova načíta a oznámi výsledok. Zapnutie sa tiež potvrdí: uloženie sa dokončí, keď uzol nahlási transparentný režim zapnutý. Firmvér, ktorý transparentný režim nepodporuje, nastavenie ignoruje a uloženie to potom oznámi.

Nahradenie kanálov z odkazu alebo QR kódu či import konfiguračného súboru ponechá transparentný režim na uzle tak, ako je.

## Adaptívne upozornenia

Na Androide 16 a novších má **Nastavenia** riadok **Adaptívne upozornenia** tesne nad informačnou časťou (vedľa správy upozornení aplikácie). Dáva jednu vec, ktorú zvolíte, do stavového riadku a do upozornenia služby:

- **Stav mesh:** všetko o vašom uzle — pripojenie, koľko uzlov je online, neprečítané správy, batéria, čas od štartu, zaťaženie kanála a vysielací čas, prevádzka (odoslané, prijaté, chybné, duplicitné, preposlané), úroveň šumu a zaťaženie hardvéru: procesor (CPU), RAM, flash, PSRAM a sila signálu Wi-Fi (čokoľvek uzol hlási). Stavový riadok ukazuje uzly online, napríklad `5/12`.
- **Sledovať uzol:** batéria vybraného uzla, signál, rola, zaťaženie kanála a vysielací čas, prevádzka a zaťaženie procesora a pamäte (čo uzol naposledy odoslal), kedy bol naposledy počutý, jeho skoky a vzdialenosť od vášho uzla. Stavový riadok ukazuje jeho batériu, alebo ako dávno bol počutý, ak batériu nehlási. Uzol vyberte zo zoznamu, najprv obľúbené, potom naposledy počuté, alebo ho vyhľadajte podľa názvu.

Ťuknutím na riadok ho spustíte, prepnete na druhý, alebo zastavíte. Beží vždy iba jeden a je vypnutý, kým ho nespustíte. Na detailoch uzla **Sledovať v adaptívnych upozorneniach** spustí sledovanie priamo tohto uzla.

Kým beží, riadok hovorí, čo zobrazuje, a má tlačidlo **Zastaviť**; samotné upozornenie služby má akciu **Zastaviť adaptívne upozornenia**. Ktorákoľvek ukončí režim a rádio zostane pripojené; upozornenie sa vráti do obvyklého stavu pripojenia a štatistík mesh.

Prerušené spojenie ho nechá bežať a zobrazuje stav pripojenia, kým sa uzol nevráti. Odpojenie, prepnutie uzla, alebo vymazanie či ignorovanie sledovaného uzla ho zastaví. Ak riadok hovorí, že adaptívne upozornenia sú pre aplikáciu vypnuté, Android ho zobrazí ako bežné upozornenie, kým ich nepovolíte v systémových nastaveniach.

## Správanie pri opätovnom pripojení

Aplikácia sa pri štarte znova pripojí k naposledy vybranému uzlu. Prenos môžete kedykoľvek prepnúť na záložke **Pripojiť**.

Uzol obsluhuje naraz jedno spojenie WebSocket. Keď si ho vezme iná aplikácia („Iná aplikácia prevzala WebSocket spojenie tohto rádia“), alebo ho uzol zatvorí kvôli správe, ktorá bola príliš veľká, aplikácia sa sama znova nepripojí, ani keď sa sieť vráti. Pripojte sa znova z karty **Pripojiť**, aby ste ho znova získali.

Ak sa chcete odpojiť, ťuknite na tlačidlo odpojenia na záložke **Pripojiť**:

![Odpojenie od uzla](../../assets/screenshots/connections_disconnect.png)

## Dlaždica rýchlych nastavení

Na Androide môžete pridať do Rýchlych nastavení dlaždicu **MT_SW_APP**: stiahnite panel oznámení, ťuknite na tlačidlo úprav (ceruzka) a presuňte dlaždicu na miesto.

- **Pripojené** - dlaždica je zapnutá a ukazuje krátky názov vášho uzla. Ťuknutím sa odpojíte, rovnako ako tlačidlom odpojenia na záložke **Pripojiť**.
- **Pripája sa** - dlaždica je zapnutá a hovorí „Pripája sa“. Ťuknutím pokus zrušíte.
- **Odpojené** alebo **Zariadenie spí** - dlaždica je vypnutá. Ťuknutím sa pripojíte k uzlu, ktorý ste naposledy vybrali.
- **Nie je vybrané žiadne zariadenie** - ťuknutím na dlaždicu otvoríte záložku **Pripojiť** a vyberiete uzol.

Odpojenie zabudne vybraný uzol, takže po odpojení dlaždica otvorí záložku **Pripojiť**. Ak Android neumožní aplikácii pripojiť sa na pozadí, dlaždica namiesto toho otvorí aplikáciu a spojenie sa začne odtiaľ. Na zamknutom telefóne dlaždica najprv požiada o odomknutie.

## Pripojenia na počítači

Na počítači (Linux/macOS/Windows) aplikácia podporuje:
- **Bluetooth (BLE)** — cez knižnicu Kable; funguje na macOS, Linuxe a Windows
- **Sériová linka USB** — hlavný káblový spôsob pripojenia
- **TCP/IP** — pre uzly pripojené do siete, alebo [WebSocket](#websocket) s URL `ws://`

Pozri [Aplikácia pre počítač](desktop) pre podrobnosti o platforme a klávesové skratky.

## Pripojenia cez web

Webová aplikácia dosiahne rádio cez vlastné rozhrania Bluetooth a sériovej linky prehliadača a cez [WebSocket](#websocket) v sieti, takže ponuka závisí od prehliadača:

| Prenos | Funguje v |
|---|---|
| Bluetooth | Chrome, Edge a Opera na Windows, macOS, ChromeOS a Androide. Chrome na Linuxe potrebuje `chrome://flags/#enable-experimental-web-platform-features`. |
| Sériová linka USB | Chrome, Edge a Opera na počítači. |
| Sieť | Každý prehliadač, k uzlu, ktorý poskytuje WebSocket API pre telefón. Prehliadač nemôže otvoriť spojenie TCP na porte `4403`. |

Prepínač zobrazuje iba prenosy, ktoré tento prehliadač má, a karta pomenuje, čo chýba a ktoré prehliadače to majú. Firefox a Safari nemajú ani Bluetooth, ani sériovú linku, takže ponúkajú iba **Sieť**.

- **Bluetooth:** **Vyhľadať zariadenia Bluetooth** otvorí výber zariadení prehliadača. Výber uzla tam je zároveň výberom a aplikácia sa hneď pripojí. Uzol, ktorý vyžaduje párovanie, nechá systém vyžiadať jeho PIN, ten na displeji uzla alebo jeho pevný PIN.
- **Sériová linka USB:** prehliadač zobrazí iba porty, ktoré ste tejto stránke povolili, takže pripojený uzol sa sám neobjaví. **Pridať sériové zariadenie…** otvorí výber portov prehliadača, filtrovaný na čipy a dosky sériovej linky USB, ktoré uzly mesh používajú, a pripojí sa k portu, ktorý vyberiete. **Zobraziť všetky sériové porty…** ho otvorí bez filtra. Známa doska sa zobrazí podľa názvu, napríklad RAK4631, a ostatné porty podľa čipu alebo ID USB.
- **Sieť:** **Pridať zariadenie ručne…** prijme URL `ws://` alebo `wss://`, alebo samotný názov hostiteľa. Samotný hostiteľ na porte `443` alebo `9443`, na portoch, kde firmvér obsluhuje TLS, sa pripojí cez `wss://`, a na porte `80` cez `ws://`; na ktoromkoľvek inom porte použije `wss://`, keď bola stránka otvorená cez `https://`, a inak `ws://`. Na meshtasticd použite port `9443`: jeho obyčajný `HTTPPort` počúva iba na samotnom uzle, pokiaľ nie je nastavené `HTTPBindAll`. IPv6 adresa sa píše do hranatých zátvoriek, napríklad `[fd00::1]`. V prehliadači nie je sieťové vyhľadávanie. Adresa `wss://` najprv potrebuje certifikát uzla prijatý: otvorte v karte `https://` a adresu a port uzla, napríklad `https://192.168.1.50:9443`, a prijmite varovanie. Chrome pri prvom spojení stránky otvorenej cez `https://` s uzlom sa opýta na povolenie prístupu do lokálnej siete; niektoré prehliadače blokujú adresu `ws://` z takej stránky, preto tam použite `wss://`. Prehliadač nehlási stránke, prečo WebSocket zlyhal, takže správa aplikácie vypíše, čo skontrolovať pre adresu, ktorú skúsila.

## Súvisiace témy

- [Začíname](onboarding) — prvé spustenie a povolenia
- [Nastavenia — Rádio a používateľ](settings-radio-user) — Bluetooth, región a konfigurácia siete
- [Správy a kanály](messages-and-channels) — pošlite prvú správu, keď je uzol pripojený
- [Uzly](nodes) — pozrite, kto ďalší je vo vašom mesh
- [Aplikácia pre počítač](desktop) — podrobnosti pripojenia pre počítač
- [Podporované zariadenia](https://meshtastic.org/docs/hardware/devices) — úplný zoznam kompatibilných uzlov na meshtastic.org
