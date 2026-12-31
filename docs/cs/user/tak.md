---
title: Integrace TAK
parent: Uživatelská příručka
nav_order: 10
last_updated: 2026-11-15
description: Spolupráce s ATAK a WinTAK — sdílení polohy v CoT, role TAK a nastavení pluginu.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# Integrace TAK

MT_SW se integruje do ekosystému Team Awareness Kit (TAK) a umožňuje spolupráci mezi uzly sítě mesh a aplikacemi TAK, jako jsou ATAK a WinTAK.

## Přehled

Modul TAK umožňuje uzlům sítě mesh:
- Sdílet data o poloze ve formátu CoT (Cursor on Target) kompatibilním s TAK
- Objevovat se jako členové týmu na mapách TAK
- Přijímat zprávy TAK PLI (Position Location Information)

## Nastavení

### Předpoklady

- Nainstalovaný ATAK (Android Team Awareness Kit), iTAK nebo WinTAK
- Vaše **Role zařízení** (Konfigurace zařízení) nastavená na **TAK** nebo **TAK sledovač** — to je to, co
  zpřístupní modul TAK v Konfiguraci modulů
- Firmware 2.8.0 nebo novější na uzlu. Starší firmware přijme zápis konfigurace TAK a nikdy ji
  neuloží, takže aplikace skryje položku modulu TAK níže pod touto verzí, i když je role nastavena správně.
  Viz [Aktualizace firmwaru](firmware)

> ⚠️ **Varování:** Starý **plugin ATAK** už do této cesty nepatří a nemůže fungovat. Propojoval se
> přes meziprocesové rozhraní AIDL, které bylo v aplikaci 2.8.0 odstraněno; servis sítě mesh běží jen
> v rámci procesu. Neinstalujte ho. Spolupráce běží přes vlastní místní server TAK aplikace
> a Převodník sítě mesh na CoT, popsané v následujících částech, se standardním ATAKem na stejném telefonu nebo WinTAKem na stejném počítači.

### Konfigurace

Přejděte na **Nastavení → Konfigurace modulů → TAK (ATAK)**. Vlastní nastavení modulu je vaše identita v TAK —
zde není žádný samostatný přepínač zapnutí, protože nastavení **Role zařízení** v Konfiguraci zařízení je to,
co TAK zapíná. Váš uzel tuto identitu vysílá a objeví se na mapách TAK.

| Nastavení | Popis | Výchozí |
|---------|-------------|---------|
| Role | Vaše provozní role v týmu: Člen týmu, Vedoucí týmu, Velitelství, Ostřelovač, Zdravotník, Předsunutý pozorovatel, RTO nebo K9 | Výchozí (Člen týmu) |
| Tým | Barva vašeho týmu na mapě TAK, jedna ze 14 standardních barev týmů TAK, například Modrá, Červená, Azurová nebo Zelená | Výchozí (Azurová) |

Vaše volací značka v TAK není samostatné nastavení. Firmware použije dlouhý název vašeho uzlu.

Barvy týmů jsou standardní barvy TAK, takže sladěte přiřazení týmů se svým týmem TAK.

### Místní server TAK

Aplikace může také provozovat **místní server TAK**, takže se ATAK na **stejném telefonu**, WinTAK na stejném počítači s desktopovou aplikací, nebo ATAK/iTAK na stejném iPhonu či iPadu mohou připojit přímo, bez vzdáleného serveru TAK. Server se váže jen na localhost (`127.0.0.1:8089`) a používá TLS se vzájemným ověřením certifikáty (mTLS), takže není dostupný z jiných zařízení v síti.

Otevřete **Nastavení → Pokročilé → Server TAK**. Jsou to nastavení aplikace uložená v tomto telefonu, proto stojí vedle **Aktualizace firmwaru** a **Panelu ladění**, a ne pod konfigurací modulu TAK — a proto nepotřebují roli TAK ani firmware 2.8.0. Na Androidu 17 a novějším zapnutí serveru vyžaduje oprávnění místní sítě, které potřebuje k otevření svého soketu, a pokud jste ho jednou odmítli, nejdřív vysvětlí proč. Pokud Android znovu nebude žádat, aplikace server zase vypne a nabídne otevření nastavení aplikace:

![Nastavení místního serveru TAK s přepínačem zapnutí a volbou exportu](../../assets/screenshots/tak_server_enabled.png)

- **Zapnout místní server TAK** — spustí mTLS server dostupný jen přes smyčku na portu **8089** pro připojení ATAKu z téhož zařízení. **Převodník sítě mesh na CoT**, **Kanál sítě mesh pro TAK**, **Exportovat** a **Znovu vygenerovat certifikáty** se zobrazí jen tehdy, když je zapnutý.
- **Stav** — pod přepínačem: *Vypnuto*, *Spouštění serveru TAK*, *Naslouchá na 127.0.0.1:8089 — čeká na ATAK*, počet místních připojených klientů, *Server TAK neběží*, nebo *Server TAK se nepodařilo spustit. Vypněte a zapněte ho pro nový pokus.* Pokud je klient odmítnut, protože jeho certifikát nepatří k této instalaci, pod stavem se objeví varování; exportujte datový balíček znovu a naimportujte ho do ATAKu.
- **Převodník sítě mesh na CoT** — ve výchozím stavu vypnutý. Když server běží, vytvoří CoT kontakt pro každý uzel
  v databázi uzlů, takže se běžné uzly sítě mesh objeví na mapě ATAK jako kontakty. **Tím se nahradila
  viditelnost uzlů ze starého pluginu**, bez toho se zobrazí jen uzly s rolí TAK. Když připojený uzel
  má firmware starší než 2.8.0 a přepínač je zapnutý, pod ním je upozornění,
  že do ATAKu se přenášejí jen poloha
  a chatové zprávy.
- **Kanál sítě mesh pro TAK** — vybere, na kterém kanálu sítě mesh se odchozí provoz TAK posílá (výchozí: primární kanál, index 0). Příchozí provoz TAK se přijímá z kteréhokoli kanálu. Odpovídá stejnému nastavení na iOS a ve starém pluginu ATAK.
- **Exportovat datový balíček TAK** — vytvoří `.zip` datový balíček, který ATAK umí naimportovat a připojit se k tomuto serveru. Ikona sdílení v horní liště dělá totéž. Certifikáty v balíčku jsou jedinečné pro tuto instalaci.
- **Znovu vygenerovat certifikáty** — po potvrzení vydá novou identitu serveru a klienta. Každý dříve exportovaný balíček přestane fungovat, takže ho exportujte znovu a naimportujte do ATAKu.
## Role TAK

Uzly nastavené na role související s TAK se chovají jinak než standardní klienti:

| Role | Popis |
|------|------|
| **TAK** | Pro uzel spárovaný se zařízením ATAK. Vypne mnoho pravidelných vysílání, aby upřednostnil proud paketů CoT. |
| **TAK sledovač** | Vysílá TAK PLI automaticky, v intervalu nastaveném v konfiguraci polohy, a vypne mnoho pravidelných vysílání. Hodí se pro bezobslužné majáky polohy, jako jsou vozidla a vybavení. |

> 💡 **Tip:** Použijte **TAK sledovač** pro zařízení, která jen potřebují hlásit polohu (např. uzel namontovaný ve vozidle). Použijte **TAK** pro zařízení, kde uživatelé aktivně pracují v operacích TAK.

### Formát CoT (Cursor on Target)

Zprávy TAK používají formát XML Cursor on Target — vojenský standard pro sdílení situačních dat. MT_SW převádí své interní zprávy protobuf do formátu CoT, když propojuje systémy TAK, takže žádný ruční převod formátu není potřeba.

## Drátový formát (V1 / V2)

MT_SW podporuje dva drátové formáty TAK, které se volí automaticky podle firmwaru připojeného uzlu — není třeba žádné ruční nastavení:

| Formát | Kompatibilita | Funkce |
|--------|--------------|----------|
| V1 (starší) | Firmware 2.7.x a starší | Prosté kódování protobuf na portu 72. Podporuje jen sdílení polohy (PLI) a chat (GeoChat) — tvary, značky, trasy a další typované události CoT se zahazují |
| V2 (aktuální) | Firmware 2.8.0 a novější | Kompaktní kódování komprimované zstd na portu 78. Přidává tvary, značky, trasy, letadla, casevac, nouzové situace a typy úkolů CoT k tomu, co umí V1 |

Uzel stále přeposílá starší pakety V1 od starších uzlů, i když sám běží na V2, takže smíšené sítě s různým firmwarem dál fungují.

## Použití s ATAK

Po nastavení:
- uzly sítě mesh se na mapě ATAK objeví jako značky s popisky volacích značek
- chatové zprávy mohou přecházet mezi sítí mesh a sítěmi TAK
- aktualizace polohy plynou obousměrně mezi MT_SW a TAK
- uzly TAK sledovač vysílají PLI automaticky — jejich polohy se objeví na mapách ATAK bez jakéhokoli nastavení na straně ATAKu
- Na Androidu se trasy přijaté ze sítě mesh ukládají také jako datový balíček (`.zip`) do složky **Stažené soubory**; naimportujte ho do ATAKu a trasa se přidá. Trasa, kterou odesílatel musel zkrátit, se uloží s „(incomplete)“ v názvu a trasa s bodem mimo platné souřadnice nebo s více než 64 body se neuloží. Aktualizace stejné trasy přepíše její soubor a nevytvoří kopii. Po přeinstalaci aplikace první aktualizace trasy uloží jednu kopii s novým názvem a další aktualizace ji přepisují. Na Androidu 9 a starším soubor jde místo toho do vlastní složky aplikace v `Android/data`. Desktopová aplikace soubory tras neukládá

> ℹ️ **Poznámka:** Integrace TAK vyžaduje konkrétní role uzlů. Standardní klientské uzly se automaticky nezúčastňují operací TAK — i když je zapnutý **Převodník sítě mesh na CoT**, pořád se na mapě ATAK objevují jako kontakty.

## Řešení potíží

| Problém | Příčina | Řešení |
|---------|-------|----------|
| Uzel se neobjevuje na mapě ATAK | Špatné nastavení **Role zařízení**, nebo vypnutý Převodník sítě mesh na CoT | Nastavte **Roli zařízení** uzlu na TAK nebo TAK sledovač. Aby se běžné uzly (bez role TAK) objevily, zapněte také **Převodník sítě mesh na CoT** v **Nastavení → Pokročilé → Server TAK** |
| Aktualizace polohy jsou zastaralé | Ztracený signál GPS nebo příliš dlouhý interval | Zkontrolujte stav GPS; zkraťte interval vysílání polohy v Konfiguraci polohy |
| ATAK ukazuje „odpojeno“ | Místní server TAK je vypnutý, nebo ATAK míří jinam | Zkontrolujte, že je zapnutý **Zapnout místní server TAK**, a že se ATAK připojuje na `127.0.0.1:8089` — když si nejste jisti, znovu naimportujte exportovaný datový balíček |
| Tvary, značky nebo trasy se nepřenášejí | Odesílající uzel používá starší V1 (firmware 2.7.x nebo starší) | Aktualizujte firmware odesílajícího uzlu na 2.8.0 nebo novější pro formát V2 |
| Data CoT neprotékají | Nesoulad kanálů | Všechny uzly TAK musí být na stejném kanálu se stejným šifrováním |

## Zabezpečení

> 🔒 **Soukromí:** Data TAK sdílejí vaši polohu a volací značku. Modul TAK respektuje
> stejné šifrování kanálu jako ostatní zprávy sítě mesh — v citlivém prostředí používejte
> kanál s vlastním klíčem, ne s výchozím.

## Související témata

- [Nastavení — moduly a správa](settings-module-admin) — konfigurace modulu TAK
- [Uzly](nodes) — role TAK a TAK sledovač v seznamu uzlů
- [Mapa a body zájmu](map-and-waypoints) — polohy uzlů na mapě
