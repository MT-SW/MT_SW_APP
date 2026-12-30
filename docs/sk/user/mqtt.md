---
title: MQTT
parent: Používateľská príručka
nav_order: 11
last_updated: 2026-12-26
description: Prepojenie siete s internetom – nastavenie brokera MQTT, vrstvy šifrovania a hlásenie na mapu.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT prepája vašu mesh sieť s internetom a umožňuje komunikáciu aj za dosahom rádia.

## Prehľad

Modul MQTT pripojí váš uzol k brokerovi MQTT, čo umožňuje:
- dosiahnutie správ uzlov na rôznych fyzických sieťach cez internet;
- prepojenie s domácou automatizáciou a monitorovacími systémami;
- zverejňovanie polôh uzlov na verejnú mapu siete;
- vlastné dátové kanály na zaznamenávanie a upozorňovanie.

## Ako to funguje

```text
[Váš uzol] → Rádio → [Brána s Wi-Fi] → Broker MQTT → [Vzdialená brána] → Rádio → [Vzdialený uzol]
```

Brána s prístupom na internet (Wi-Fi alebo Ethernet) zverejňuje správy siete do témy MQTT. Vzdialené brány prihlásené na tú istú tému vložia tie správy do svojej lokálnej siete.

## Nastavenie

### Zapnutie MQTT

1. Otvorte **Nastavenia → Konfigurácia modulov → MQTT**.
2. Zapnite **MQTT zapnuté**.
3. Nastavte pripojenie k brokerovi:

| Nastavenie | Popis | Predvolené |
|---------|-------------|---------|
| **Adresa** | Názov počítača brokera MQTT. Prázdne znamená verejného brokera | mqtt.meshtastic.org |
| **Používateľské meno** | Overenie u brokera | meshdev |
| **Heslo** | Overenie u brokera | large4cats |
| **Šifrovanie zapnuté** | Zverejnené pakety sú stále šifrované kľúčom kanála | Zapnuté |
| **Výstup JSON zapnutý** | Zobrazí sa iba pre uzol s firmvérom staršim ako 2.8 alebo keď je nastavenie ešte zapnuté. Pozri [Formáty správ](#formáty-správ) | Vypnuté |
| **TLS zapnuté** | Zabezpečené pripojenie k brokerovi | Vypnuté |
| **Koreňová téma** | Základná téma správ. Písmená v ľubovoľnom písme sú povolené. Prázdne pole použije predvolenú hodnotu firmvéru | `msh`, ktorú uzol prepíše na `msh/<REGION>`, keď nastavíte región a používa verejného brokera |
| **Proxy klienta MQTT** | Preposielanie MQTT cez pripojenú aplikáciu | Vypnuté |
| **Hlásenie na mapu** | Hlásenie polohy na verejnú mapu | Vypnuté |

Koreňová téma, ktorú by uzol odmietol, označí pole červenou farbou a zablokuje **Uložiť**: medzery alebo riadiace znaky, `+` alebo `#`, koncová lomka, dve lomky za sebou alebo posledný úsek `2`. Pole prijme najviac 31 bajtov (æ, ø a å sa počítajú ako dva) a písanie nad túto hranicu ignoruje.

### Stav pripojenia a skúška pripojenia

Na vrchu obrazovky nastavení MQTT je stav relé, ktoré táto aplikácia prevádzkuje:
**Pripojené**, **Pripája sa…**, **Znovu sa pripája…**, **Odpojené** alebo **Neaktívne**. Hodnota **Neaktívne** sa zobrazí vždy, keď aplikácia nepreposiela, čo je bežný prípad, keď sa uzol k brokerovi pripája cez vlastné Wi-Fi alebo Ethernet. Vlastné pripojenie uzla k brokerovi sa tu nezobrazuje.

Keď broker pripojenie prijme, ale odmietne odber, stav uvedie odmietnuté témy a dôvod brokera: *Pripojené, ale broker odmietol všetky témy*, keď nebolo povolené nič, alebo *Pripojené, ale broker odmietol* a za ním témy, keď bolo povolených len niektoré. Najčastejšou príčinou je zoznam prístupových práv brokera.

**Skúška pripojenia** otestuje brokera pred uložením nastavení do uzla a rozlíši spôsoby zlyhania: názov počítača sa nedá preložiť, TCP spojenie je odmietnuté, TLS zlyhá, pokus vyprší alebo broker odmietne vaše prihlasovacie údaje s uvedením dôvodu.

Na počítači funguje broker, ktorého certifikát pochádza od súkromnej certifikačnej autority, keď operačný systém tejto autorite dôveruje. Po pridaní autority aplikáciu reštartujte.

V webovej aplikácii prehliadač dosiahne brokera iba cez WebSocket. Pri holej adrese brokera, vrátane predvoleného `mqtt.meshtastic.org`, sa **Skúška pripojenia** a **Nájsť témy v mojom okolí** zastavia s hlásením: „Prehliadač dosiahne MQTT iba cez WebSocket. Nastavte adresu brokera na jeho URL wss://.“ Rovnako sa zastaví stav, keď **Proxy klienta MQTT** nechá aplikáciu preposielať. Bez neho zostáva stav **Neaktívne**. Týka sa to iba spojenia, ktoré samotná aplikácia vytvára; pripojenie uzla cez jeho vlastné Wi-Fi tým nie je dotknuté.

### Nájsť témy v mojom okolí

Regionálna téma (`msh/US`) prenáša každú bránu v regióne. **Nájsť témy v mojom okolí** pod poľom koreňovej témy počúva brokera jednu minútu a vypíše užšie koreňové témy, ktoré sa používajú vo vašom okolí, spolu s počtom uzlov zachytených na každej z nich.

- **V okolí** vypíše región, potom krajinu, keď ju broker ukazuje ako používanú (`msh/EU_868/DE`), potom váš štát alebo provinciu a mesto, pomenované podľa polohy uzla alebo, ak sa nedá, podľa polohy telefónu alebo počítača, ktorý používate. Názvy miest pochádzajú z geokodéra daného zariadenia, ak ho má (Android), a ten môže vyhľadávať online; samotná poloha sa k brokerovi nikdy nedostane. Komunitné koreňové témy, z ktorých názvu nie je zrejmé, kde sa nachádzajú (`msh/US/DMV`), sa zobrazia, keď obsluhujú vašu oblasť, zo zoznamu, ktorý aplikácia obnovuje z API Meshtastic.
- **Aktívne témy** vypíše každú ďalšiu zachytenú koreňovú tému. Koreňové témy vo vašom štáte alebo meste sú najprv, potom témy v susedných štátoch a potom ostatné.
- **Vlastná téma** prijme ľubovoľný koreň, ktorý uzol akceptuje: až 31 bajtov (písmená ako æ, ø a å zaberajú dva), bez koncovej lomky, bez `+` alebo `#`. Návrhy si zachovajú písmená vášho miesta, takže koreň ako `msh/EU_868/NO/Østlandet` sa ponúkne a uloží presne tak, ako je napísaný.

Hľadač iba odoberá a nič nezverejňuje. Výber témy vyplní pole koreňovej témy a nič sa nedostane do uzla, kým neuložíte. Vyžaduje, aby bol nastavený región LoRa. Bez polohy alebo na počítači vypíše región a každý koreň, ktorý počuje.

### Proxy MQTT v tejto aplikácii

Ak váš uzol nemá vlastný prístup na internet, môže ako svoju bránu MQTT použiť aplikáciu. Zapnite **MQTT zapnuté** a **Proxy klienta MQTT** v konfigurácii modulu. Aplikácia potom preposiela premávku MQTT medzi uzlom a brokerom cez internetové pripojenie vášho telefónu alebo počítača.

Prepínač **Proxy MQTT v tejto aplikácii** na vrchu obrazovky nastavení MQTT ukazuje, či toto relé beží, a umožňuje ho okamžite vypnúť alebo znovu spustiť bez úprav a opätovného uloženia konfigurácie MQTT uzla. Koreňová téma obsahujúca `+` alebo `#` zastaví relé s hlásením **MQTT zastavené: koreňová téma obsahuje + alebo #. Odstráňte ju v nastaveniach MQTT.** Odstráňte znak, uložte nastavenia MQTT a relé znovu zapnite, keď sa uzol opäť pripojí.

Na Androide aplikácia drží telefón v činnosti, kým je relé pripojené k brokeru, takže správy sa ďalej prenášajú so zhasnutým displejom. Spotrebuje to viac batérie. Vypnite prepínač, keď relé nepotrebujete.

### Verejný broker

Komunita prevádzkuje verejného brokera na `mqtt.meshtastic.org`. Je určený na všeobecné používanie a skúšanie.

Keď táto aplikácia preposiela MQTT pre uzol, pripojenia k tomuto brokerovi vždy používajú TLS na porte 8883, aj keď je **TLS zapnuté** vypnuté. Tento krok je vlastný krok aplikácie a prepínač to uvádza. Uzol, ktorý sa k brokerovi pripája cez vlastné Wi-Fi alebo Ethernet, nič nevynucuje: používa **TLS zapnuté** tak, ako je uložené, takže ho zapnite sami, inak sa uzol pripojí nešifrovane na porte 1883. Pri akomkoľvek inom brokerovi o všetkom rozhoduje prepínač v oboch prípadoch. Port zapísaný v adrese, ako v `broker.example.com:8884`, sa zachová; bez neho TLS používa port 8883 a nešifrované pripojenia 1883.

> 🔒 **Súkromie:** Správy na verejnom brokerovi môže čítať ktokoľvek, kto sa prihlási na odber. Pri súkromnej komunikácii vždy používajte šifrovanie kanála.

### Súkromný broker

Ak chcete väčšie súkromie a kontrolu, môžete prevádzkovať vlastného brokera MQTT:
- Mosquitto (ľahký, s otvoreným zdrojovým kódom)
- HiveMQ
- EMQX

Nastavte uzol tak, aby smeroval na vášho súkromného brokera, s vhodnými prihlasovacími údajmi.

## Hlásenie na mapu

Keď je **Hlásenie na mapu** zapnuté, váš uzol pravidelne zverejňuje hlásenie o mape na brokera. Hlásenie odchádza nešifrované bez ohľadu na kľúče vašich kanálov a obsahuje ID uzla, dlhý a krátky názov, približnú polohu, model hardvéru, rolu, verziu firmvéru, región LoRa, predvoľbu modemu a názov primárneho kanála.

Zapnutie otvorí súhlasnú kartu. Zapnite **Súhlasím.** a zvoľte **Interval zverejnenia na mapu** aspoň jednu hodinu – obrazovka sa neuloží, kým to neurobíte. Posúvač bez vlastného popisu nastaví presnosť polohy od 12 do 15 a aplikácia zobrazí výslednú presnosť ako vzdialenosť ±, takže môžete zverejniť približnú polohu namiesto presnej.

Hlásenia sa zobrazia na [meshmap.net](https://meshmap.net) a podobných komunitných mapových službách.

> 🔒 **Súkromie:** Hlásenie na mapu môže čítať ktokoľvek, kto sa prihlási na odber brokera. Ak nechcete zverejňovať svoju približnú polohu, nechajte **Hlásenie na mapu** vypnuté.

## Odosielanie a príjem

| Smer | Popis |
|-----------|-------------|
| **Odosielanie** | Správy zo siete → broker MQTT |
| **Príjem** | Správy z brokera MQTT → sieť |

Odosielanie a príjem sú nastavenia jednotlivých kanálov, nie nastavenia modulu MQTT. Otvorte **Nastavenia → Kanály**, klepnite na kanál a použite **MQTT odosielanie zapnuté** a **MQTT príjem zapnuté**. Každý kanál, ktorý chcete preniesť von, potrebuje zapnuté odosielanie, a každý kanál, do ktorého chcete vložiť správy MQTT, potrebuje zapnutý príjem.

## Formáty správ

Brány zverejňujú pakety ako binárne protobufy siete na téme `/2/e/`, a práve to používa prepojenie uzlov v sieti.

Firmvér 2.7 a staršie môže tiež zverejňovať čitateľný JSON na téme `/2/json/` pre spotrebiteľov mimo siete, napríklad pre panely a domácu automatizáciu, keď je zapnuté `json_enabled`. Firmvér 2.8 podporu JSON odstránil a pole ignoruje. Aplikácia zobrazí **Výstup JSON zapnutý** iba pre uzol so starším firmvérom alebo keď je nastavenie ešte zapnuté; pri zapnutom nastavení sa proxy MQTT aplikácie prihlási aj na tému `/2/json/` a dekóduje tieto údaje.

## Šifrovanie a súkromie

Vrstvený model šifrovania:

1. **Šifrovanie kanála** prebieha v sieti *pred* MQTT. Ak má váš kanál PSK, užitočné dáta MQTT sú už zašifrované – broker a odberatelia vidia iba šifrový text.
2. **Šifrovanie zapnuté** (nastavenie modulu) určuje, ktorú kópiu paketu brána zverejní – nie je to ďalšia vrstva. Ak je zapnuté, broker dostane paket stále zašifrovaný kľúčom vášho kanála. Ak ho vypnete, brána zverejní dešifrovaný paket a každý, kto odoberá tému, prečíta vaše správy nešifrovane. Vypínajte ho iba vtedy, keď vlastníte broker a chcete čisté dáta pre panel.
3. **TLS** šifruje TCP spojenie k samotnému brokerovi a chráni pred odpočúvaním na úrovni siete.

> 🔒 **Bezpečnosť:** Verejný kanál má známy kľúč. Správy na predvolenom kanáli odosielané cez MQTT sú prakticky **nešifrované** – ktokoľvek ich môže dekódovať. Pri súkromnej komunikácii vždy používajte vlastné PSK.

## Osvedčené postupy

- Používajte šifrovanie na úrovni kanála (PSK) na kanáloch, ktoré sa prepájajú s MQTT.
- Nezapínajte MQTT na uzle bez vlastného prístupu na internet, pokiaľ nie je zapnutá **Proxy klienta MQTT** (uzol by inak držal správy, ktoré nemôže odoslať, a plytvalo pamäťou).
- Na citlivé nasadenia používajte súkromného brokera.
- Pri prenose správ z rušných tém MQTT dávajte pozor na vysielací čas – každá správa prijatá z brokera spotrebuje vysielací čas vašej lokálnej siete.
- Zvážte zapnutie iba odosielania, ak chcete sieť len sledovať na diaľku bez vkladania správ späť.

## Riešenie problémov

### MQTT sa nepripája

- **Skontrolujte Wi-Fi** – brána musí mať aktívne pripojenie na internet (Wi-Fi alebo Ethernet). MQTT nefunguje cez samotné rádiové spojenie LoRa.
- **Overte prihlasovacie údaje** – pri nesprávnych údajoch väčšina brokerov zlyhá potichu. Skontrolujte, či nie sú na konci medzery.
- **Firewall** – port 1883 (MQTT) alebo 8883 (MQTT cez TLS) musí byť dostupný. Niektoré siete povoľujú iba webovú premávku (porty 80 a 443).
- **Preklad názvov** – ak používate vlastný názov brokera, overte, že uzol dokáže názov preložiť. Skúste IP adresu brokera priamo.

### Správy sa neprenášajú

- **Skontrolujte nastavenia odosielania a príjmu** – ak je zapnuté iba odosielanie, správy idú zo siete na MQTT, ale nie späť. Zapnite príjem na prijímajúcej bráne.
- **Nesúlad kanálov** – obe brány musia mať rovnaký kanál s rovnakým PSK. Nesúlad znamená, že správy sú zašifrované rôznymi kľúčmi a zobrazia sa ako nečitateľné znaky.
- **Nesúlad tém** – obe brány musia používať presne rovnakú koreňovú tému. Na verejnom brokerovi nastavenie regiónu prepíše predvolenú koreňovú tému na `msh/<REGION>` (napríklad `msh/US`), takže brány v rôznych regiónoch sa nestretnú, kým obom nedáte rovnaký výslovný koreň. Firmvér 2.8.0 a staršie tiež prepíšu koreň začínajúci na `msh` na súkromnom brokerovi.
- **Zapnuté Ignorovať MQTT** – v regióne s limitom vysielacieho cyklu uzol pri nastavení regiónu zapne **Ignorovať MQTT** (konfigurácia LoRa, **Rozšírené**) a potom zahodí každý paket, ktorý sa k nemu dostal cez MQTT. Vypnite ho na prijímajúcich uzloch, nielen na bráne.
- **Vypnuté OK pre MQTT** – na verejnom brokerovi brána odosiela pakety iných uzlov na MQTT iba vtedy, keď má odosielajúci uzol zapnuté **OK pre MQTT** (konfigurácia LoRa, **Rozšírené**). Vaša vlastná premávka sa prenáša vždy; premávka vašich susedov nie, kým sa sami nerozhodnú zapnúť.

## Súvisiace témy

- [Nastavenia – Moduly a správca](settings-module-admin) – referencia konfigurácie modulu MQTT
- [Správy a kanály](messages-and-channels) – šifrovanie kanálov a nastavenie PSK
- [Sprievodca integráciou MQTT](https://meshtastic.org/docs/software/integrations/mqtt) – podrobná dokumentácia MQTT na meshtastic.org
