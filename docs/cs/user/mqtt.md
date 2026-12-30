---
title: MQTT
parent: Uživatelská příručka
nav_order: 11
last_updated: 2026-12-26
description: Propojte svou mesh síť s internetem — nastavení MQTT brokeru, vrstvy šifrování a hlášení na mapu.
aliases:
  - mqtt
  - internet-bridge
  - broker
---

# MQTT

MQTT propojuje vaši mesh síť s internetem a umožňuje komunikaci mimo dosah rádia.

## Přehled

Modul MQTT připojí váš uzel k MQTT brokeru a umožňuje:
- Doručování zpráv k uzlům na jiných fyzických sítích mesh přes internet
- Propojení s domácí automatizací a monitorovacími systémy
- Zveřejňování poloh uzlů na veřejné mapě mesh
- Vlastní datové toky pro logování a upozornění

## Jak to funguje

```text
[Váš uzel] → Rádio → [Brána s Wi-Fi] → MQTT broker → [Vzdálená brána] → Rádio → [Vzdálený uzel]
```

Brána s přístupem k internetu (Wi-Fi nebo Ethernet) publikuje zprávy mesh do tématu MQTT. Vzdálené brány přihlášené ke stejnému tématu tyto zprávy vloží do své místní sítě mesh.

## Nastavení

### Zapnutí MQTT

1. Přejděte do **Nastavení → Konfigurace modulů → MQTT**.
2. Zapněte **MQTT povoleno**.
3. Nastavte připojení k brokeru:

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| **Adresa** | Název hostitele MQTT brokeru. Prázdné pole znamená veřejný broker | mqtt.meshtastic.org |
| **Uživatelské jméno** | Ověření u brokeru | meshdev |
| **Heslo** | Ověření u brokeru | large4cats |
| **Šifrování povoleno** | Odesílané pakety jsou stále šifrované klíčem kanálu | Povoleno |
| **JSON výstup povolen** | Zobrazí se jen u uzlu s firmwarem starším než 2.8, nebo dokud je nastavení zapnuté. Viz [Formáty zpráv](#formáty-zpráv) | Zakázáno |
| **TLS povoleno** | Zabezpečené připojení k brokeru | Zakázáno |
| **Kořenové téma** | Základní téma zpráv. Písmena v libovolném písmu jsou přijímána. Prázdné pole použije výchozí hodnotu firmwaru | `msh`, který uzel přepíše na `msh/<REGION>`, když nastavíte region a používáte veřejný broker |
| **Proxy klienta MQTT** | Přeposílat MQTT přes připojenou aplikaci | Zakázáno |
| **Hlášení na mapu** | Hlásit polohu na veřejnou mapu | Zakázáno |

Kořen, který by uzel odmítl, obarví pole načerveno a zablokuje **Uložit**: mezery nebo řídicí znaky, `+` nebo `#`, koncové lomítko, dvě lomítka za sebou nebo poslední segment `2`. Pole přijme nejvýše 31 bajtů (æ, ø a å se počítají jako dva) a psaní za tímto limitem ignoruje.

### Stav připojení a test připojení

Nahoře na obrazovce nastavení MQTT je zobrazen stav relé, které tato aplikace provozuje:
**Připojeno**, **Připojování…**, **Znovu připojování…**, **Odpojeno**, nebo **Neaktivní**. Zobrazí **Neaktivní**
vždy, když aplikace nic nepřeposílá — což je běžný případ, kdy se uzel
k brokeru dostane přes vlastní Wi-Fi nebo Ethernet. Vlastní připojení uzlu
k brokeru se zde neukazuje.

Když broker připojení přijme, ale odmítne odběr tématu, stav uvede odmítnutá témata a důvod brokeru: *Připojeno, ale broker odmítl všechna témata*, pokud nebylo povoleno nic,
nebo *Připojeno, ale broker odmítl* a za tím témata, pokud jen některá.
Obvyklou příčinou je
seznam řízení přístupu brokeru.

**Test připojení** ověří broker dřív, než nastavení uložíte do uzlu, a rozliší způsoby selhání: název hostitele se nepřeloží,
TCP připojení je odmítnuto, selže TLS, vyprší časový limit pokusu, nebo broker
odmítne vaše přihlašovací údaje s uvedeným důvodem.

Na počítači funguje broker, jehož certifikát vydala soukromá certifikační autorita,
jakmile ji operační systém důvěřuje. Po přidání autority restartujte aplikaci.

Ve webové aplikaci se prohlížeč k brokeru dostane jen přes WebSocket. S holou adresou brokeru,
včetně výchozí `mqtt.meshtastic.org`,
se **Test připojení** a **Najít témata poblíž vás** zastaví hlášením „Prohlížeč se k MQTT dostane jen přes WebSocket. Nastavte adresu brokeru na jeho URL wss://.“,
a stejně skončí i stav, jakmile **Proxy klienta MQTT** nechá aplikaci přeposílat; bez něj zůstane stav **Neaktivní**.
Týká se to jen toho, co se připojuje samotná aplikace;
uzel, který se k brokeru dostane přes vlastní Wi-Fi, je nedotčen.

### Najít témata poblíž vás

Téma regionu (`msh/US`) nese všechny brány v regionu. **Najít témata poblíž vás** pod polem kořenového tématu
poslouchá broker jednu minutu a vypíše užší kořeny používané kolem vás
s počtem uzlů, které se na každém ozvaly.

- **Poblíž vás** vypíše region, pak stát, pokud jej broker ukazuje jako používaný (`msh/EU_868/DE`),
  pak váš kraj nebo provincii a město, pojmenované podle polohy uzlu nebo, když ta chybí,
  podle polohy telefonu nebo počítače, který používáte. Názvy míst pocházejí z geokodéru daného zařízení, pokud jej má (Android), který je může vyhledat online; samotná poloha se k brokeru nedostane.
  Komunitní kořeny, jejichž názvy neříkají, kde jsou (`msh/US/DMV`), následují,
  pokud obsluhují vaši oblast, z adresáře, který aplikace obnovuje z API Meshtastic.
- **Aktivní témata** vypíše každý další kořen, který se ozval. Kořeny ve vašem státě nebo městě jsou první,
  potom kořeny v sousedních státech, a pak zbytek.
- **Vlastní téma** přijme jakýkoli kořen, který uzel akceptuje: až 31 bajtů
  (písmena jako æ, ø a å se počítají dvakrát), bez koncového lomítka, bez `+` nebo `#`.
  Návrhy zachovávají písmena vašeho místa, takže kořen jako `msh/EU_868/NO/Østlandet` se nabídne a uloží tak, jak je napsán.

Hledač jen odebírá a nic nepublikuje. Vybrané téma doplní pole kořenového tématu
a k uzlu se nic nedostane, dokud nenastavení neuložíte. Vyžaduje, aby byl nastaven region LoRa.
Bez polohy nebo na počítači vypíše region a každý kořen, který slyší.

### Proxy MQTT v této aplikaci

Pokud váš uzel nemá vlastní přístup k internetu, může jako svou bránu MQTT použít aplikaci. Zapněte v nastavení modulu **MQTT povoleno** a **Proxy klienta MQTT**. Aplikace pak přeposílá provoz MQTT mezi uzlem a brokerem přes internetové připojení vašeho telefonu nebo počítače.

Přepínač **Proxy MQTT v této aplikaci** nahoře na obrazovce nastavení MQTT ukazuje, zda relé běží, a umožňuje je okamžitě vypnout (nebo znovu spustit), aniž byste upravovali a znovu ukládali nastavení MQTT uzlu. Kořenové téma obsahující `+` nebo `#` relé zastaví s hlášením **MQTT zastaveno: kořenové téma obsahuje + nebo #. Odeberte jej v nastavení MQTT.** Odeberte znak, uložte nastavení MQTT a jakmile se uzel znovu připojí, relé zapněte.

Na Androidu aplikace udržuje telefon vzhůru, dokud je převaděč připojen k brokeru, takže zprávy se předávají dál i s vypnutou obrazovkou. To spotřebovává více baterie. Když převaděč nepotřebujete, přepínač vypněte.

### Výchozí veřejný broker

Komunita provozuje veřejný broker na `mqtt.meshtastic.org`. Je určen pro běžné použití a testování.

Když tato aplikace přeposílá MQTT pro uzel, připojení k tomuto brokeru vždy používá TLS na portu 8883, i když je **TLS povoleno** vypnuto. Toto zvýšení zabezpečení je zásluhou samotné aplikace a přepínač to říká. Uzel, který se k brokeru dostane přes vlastní Wi-Fi nebo Ethernet, nic nevynucuje: používá **TLS povoleno** tak, jak je uloženo, takže jej zapněte sami, jinak se uzel připojí nešifrovaně na port 1883. Pro jakýkoli jiný broker v obou případech rozhoduje přepínač. Port zapsaný v adrese, jako v `broker.example.com:8884`, se zachová; bez něj TLS používá port 8883 a prosté připojení 1883.

> 🔒 **Soukromí:** Zprávy na veřejném brokeru si může přečíst každý, kdo je odebírá. U soukromé komunikace vždy používejte šifrování kanálu.

### Soukromý broker

Pro větší soukromí a kontrolu můžete provozovat vlastní MQTT broker:
- Mosquitto (lehký, s otevřeným zdrojovým kódem)
- HiveMQ
- EMQX

Nastavte uzel tak, aby ukazoval na váš soukromý broker s odpovídajícími přihlašovacími údaji.

## Hlášení na mapu

Když je **Hlášení na mapu** zapnuté, uzel pravidelně posílá na broker hlášení pro mapu. Hlášení odchází nešifrované, ať už klíče vašich kanálů jsou jakékoli, a nese ID uzlu, dlouhé a krátké jméno, přibližnou polohu, model hardwaru, roli, verzi firmwaru, region LoRa, preset modemu a jméno primárního kanálu.

Po zapnutí se otevře souhlasová karta. Zapněte **Souhlasím.** a zvolte **Interval zveřejnění na mapu** jednu hodinu nebo více — obrazovka se neuloží, dokud to neuděláte. Posuvník bez vlastního popisku nastavuje přesnost polohy od 12 do 15 a aplikace výslednou přesnost ukáže jako vzdálenost ±, takže můžete zveřejnit přibližnou polohu místo přesné.

Hlášení se objeví na [meshmap.net](https://meshmap.net) a podobných komunitních mapových službách.

> 🔒 **Soukromí:** Hlášení na mapu si může přečíst každý, kdo odebírá broker. Nechte **Hlášení na mapu** vypnuté, pokud nechcete zveřejňovat svou přibližnou polohu.

## Odesílání vs příjem

| Směr | Popis |
|-----------|-------------|
| **Odesílání** | Zprávy z mesh → MQTT broker |
| **Příjem** | Zprávy z MQTT brokeru → mesh |

Odesílání a příjem jsou nastavení jednotlivých kanálů, nejsou to nastavení modulu MQTT. Otevřete **Nastavení → Kanály**, klepněte na kanál a použijte **MQTT odesílání povoleno** a **MQTT příjem povolen**. Každý kanál, který chcete přemostit ven, potřebuje zapnuté odesílání, a každý kanál, do kterého chcete vkládat provoz MQTT, potřebuje zapnutý příjem.

## Formáty zpráv

Brány publikují pakety jako binární protobuffery mesh na tématu `/2/e/`, což je to, co používá přemostění uzlů mesh mezi sebou.

Firmware 2.7 a starší může také publikovat čitelný JSON na tématu `/2/json/` pro spotřebitele mimo mesh, například panely a domácí automatizaci, pokud je zapnuto `json_enabled`. Firmware 2.8 podporu JSON odstranil a pole ignoruje. Aplikace ukazuje **JSON výstup povolen** jen u uzlu se starším firmwarem nebo dokud je nastavení zapnuté; a dokud je zapnuté, odebírá také proxy MQTT aplikace téma `/2/json/` a dekóduje tyto datové části.

## Šifrování a soukromí

Vrstvený model šifrování:

1. **Šifrování kanálu** probíhá v mesh *před* MQTT. Pokud má váš kanál PSK, datová část MQTT je už zašifrovaná — broker a každý odběratel vidí jen šifrový text.
2. **Šifrování povoleno** (nastavení modulu) rozhoduje, která kopie paketu brána publikuje — nejde o další vrstvu. Pokud je zapnuto, broker dostane paket stále zašifrovaný vaším klíčem kanálu. Pokud je vypnuto, brána publikuje dešifrovaný paket, takže každý, kdo téma odebírá, čte vaše zprávy nešifrovaně. Vypínejte jen tehdy, když broker vlastníte a chcete prosté datové části pro panel.
3. **TLS** šifruje TCP připojení k samotnému brokeru a brání odposlechu na úrovni sítě.

> 🔒 **Zabezpečení:** Výchozí veřejný kanál má dobře známý klíč. Zprávy na výchozím kanálu odeslané přes MQTT jsou prakticky **nešifrované** — může je dekódovat kdokoli. U soukromé komunikace vždy používejte vlastní PSK.

## Osvědčené postupy

- Používejte šifrování na úrovni kanálu (PSK) na kanálech, které přemosťují do MQTT
- Nezapínejte MQTT na uzlu bez vlastního přístupu k internetu, pokud není zapnuta **Proxy klienta MQTT** (uzel řadí zprávy, které nemůže odeslat, a plýtvá pamětí)
- U citlivých nasazení používejte soukromý broker
- Dbejte na vysílací čas, když z rušných témat MQTT přijímáte zprávy — každá přijatá zpráva spotřebuje vysílací čas vaší místní sítě mesh
- Zvažte zapnutí pouze odesílání, pokud chcete svou síť jen sledovat na dálku a zpět do ní nevkládat zprávy

## Řešení problémů

### MQTT se nepřipojuje

- **Zkontrolujte Wi-Fi** — brána musí mít aktivní připojení k internetu (Wi-Fi nebo Ethernet). MQTT nefunguje přes samotné rádiové spojení LoRa.
- **Ověřte přihlašovací údaje** — s chybnými údaji většina brokerů selhává tiše — zkontrolujte, zda nejsou mezery na konci.
- **Firewall** — port 1883 (MQTT) nebo 8883 (MQTT přes TLS) musí být dostupný. Některé sítě povolují jen webový provoz (porty 80 a 443).
- **Překlad DNS** — pokud používáte vlastní název hostitele brokeru, ověřte, že jej uzel umí přeložit. Zkuste adresu IP brokeru přímo.

### Zprávy se nepřemosťují

- **Zkontrolujte nastavení odesílání a příjmu** — pokud je zapnuté jen odesílání, zprávy tečou z mesh do MQTT, ale zpět ne. Zapněte příjem na přijímací bráně.
- **Nesoulad kanálu** — obě brány musí sdílet stejný kanál se stejným PSK. Nesoulad znamená, že zprávy jsou zašifrované různými klíči a jsou nečitelné.
- **Nesoulad tématu** — obě brány musí používat přesně stejné kořenové téma. Na veřejném brokeru nastavení regionu přepíše výchozí kořen na `msh/<REGION>` (například `msh/US`), takže brány v různých regionech se nepotkají, dokud oběma nedáte stejný výslovný kořen. Firmware 2.8.0 a starší také přepisují kořen začínající na `msh` na soukromém brokeru.
- **Zapnuté Ignorovat MQTT** — v regionu s limitem duty cycle uzel při nastavení regionu zapne **Ignorovat MQTT** (konfigurace LoRa, **Pokročilé**) a pak zahodí každý paket, který k němu dorazil přes MQTT. Vypněte jej na přijímajících uzlech, ne jen na bráně.
- **Vypnuté OK pro MQTT** — na veřejném brokeru brána odesílá pakety ostatních uzlů do MQTT jen tehdy, když má odesílající uzel zapnuté **OK pro MQTT** (konfigurace LoRa, **Pokročilé**). Vaše vlastní zprávy se přemosťují tak či onak; zprávy vašich sousedů ne, dokud se sami nerozhodnou.

## Související témata

- [Nastavení — Moduly a správce](settings-module-admin) — referenční přehled konfigurace modulu MQTT
- [Zprávy a kanály](messages-and-channels) — šifrování kanálů a nastavení PSK
- [Průvodce integrací MQTT](https://meshtastic.org/docs/software/integrations/mqtt) — podrobná dokumentace MQTT na meshtastic.org
