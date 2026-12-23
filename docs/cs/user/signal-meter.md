---
title: Jak funguje měřič signálu MT_SW
parent: Uživatelská příručka
nav_order: 15
last_updated: 2026-10-21
description: Jak měřič signálu hodnotí kvalitu podle SNR vzhledem k předvolbě modemu LoRa — rozprostřené spektrum, předvolby a co ukazují sloupečky.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Jak funguje měřič signálu MT_SW

Měřič signálu — sloupečky nebo barva stavu vedle uzlu — se počítá jinak než sloupečky na mobilním telefonu nebo Wi-Fi routeru. Tato stránka vysvětluje, co měří, a proč může stejná hodnota na jiné předvolbě znamenat něco jiného.

## RSSI a SNR

Pokaždé, když rádio LoRa přijme zprávu, nahlásí dvě měření:

- **RSSI (Received Signal Strength Indicator)** — surový výkon, který dopadá na anténu.
- **SNR (Signal-to-Noise Ratio)** — jak moc signál převyšuje pozadí šumu.

> 💡 **Tip:** Představte si RSSI jako to, jak hlasitě kamarád mluví, a SNR jako to, jak snadno v místnosti rozeznáte jeho hlas od šumu. Kamarád křičící na rockovém koncertu může být hlasitý (vysoké RSSI), ale nesrozumitelný (špatné SNR), zatímco šepot v tiché knihovně je slabý (nízké RSSI), ale naprosto čistý (výborné SNR).

## Dekódování pod úrovní šumu

Běžná rádia jako FM nebo Wi-Fi ztratí signál kvůli šumu, jakmile je pozadí hlasitější než signál (záporné SNR). Rozprostřená modulace LoRa umožňuje rádiu vytáhnout signál ze šumu i tehdy, když je šum hlasitější, takže záporné hodnoty SNR jsou u LoRa běžné a očekávané — například −10 dB znamená, že signál je o 10 decibelů slabší než pozadí šumu.

Každá předvolba modemu má limit SNR: nejnižší SNR, při kterém ještě tato předvolba dokáže zprávu dekódovat. Pomalejší předvolby snesou slabší, hlučnější signál (záporněji limit, větší dosah); rychlejší předvolby potřebují silnější signál (méně záporný limit, kratší dosah).

## Hodnocení kvality signálu

Aplikace hodnotí kvalitu signálu (Žádný, Špatný, Slušný nebo Dobrý) podle SNR vzhledem k limitu SNR aktivní předvolby. Když jsou k dispozici RSSI i údaj o úrovni šumu, porovná také jejich rozdíl s limitem a použije horší hodnocení. Jinak použije jen SNR.

Při ručním nastavení LoRa (bez předvolby) je základ dán rozprostíracím faktorem (SF) této konfigurace, stejně jako u předvolby se stejným SF. Úzké a lite pásma mají vlastní limity (úzké od −3/−7/−12 dB při SF7, lite od −5/−10/−15 dB při SF9), které se pro každý vyšší SF snižují o 2,5 dB.

Protože hodnocení je vzhledem k předvolbě, stejné SNR se hodnotí jinak na různých předvolbách. SNR −16 dB je hodnoceno jako Dobrý na Long Fast (limit SNR −17,5 dB), ale jako Žádný na Short Fast (limit SNR −7,5 dB). Nechť `limit` je limit SNR aktivní předvolby:

| Úroveň | Sloupečky | Kritérium | Význam |
|-------|------|---------|---------|
| Dobrý | Plné | SNR nad `limit` | Pohodlně nad hranicí dekódování — zdravé spojení. |
| Slušný | 3 | méně než 5,5 dB pod `limit` | Lze dekódovat, ale blíží se hranici. |
| Špatný | 2 | 5,5 dB až 7,5 dB pod `limit` | Na hraně toho, co předvolba dokáže zachránit. |
| Žádný | 1 | více než 7,5 dB pod `limit` | Daleko pod hranicí předvolby; další pakety z tohoto uzlu se pravděpodobně ztratí. |

Ikona nikdy nezůstane prázdná, takže počítejte sloupečky pozorně: jeden sloupec znamená Žádný, ne slabé, ale použitelné spojení, a Dobrý je plný klín, ne sada sloupců. Šedá ikona se třemi sloupci s popiskem Neznámé je zase jiný stav — paket nenesl žádné měření SNR, což není totéž jako měření, které vyšlo příliš slabé.

> ℹ️ **Poznámka:** Barvy SNR u traceroute a informací o sousedech používají také limity aktivní předvolby. Text RSSI má vlastní barvy síly: zelená nad −115 dBm, žlutá nad −120 dBm, oranžová nad −126 dBm a červená při −126 dBm nebo méně.

## Diagnostika místního rušení

Výborné RSSI spojené s hodnocením jedna nebo dva sloupce (Žádný nebo Špatný) ukazuje na místní rušení, ne na vzdálenost. Levný napájecí zdroj, hlučný počítač nebo blízký vysílač mohou vytvořit dost šumu, aby přehlušil jinak silný signál.

## Kde se zobrazují údaje o signálu

V aplikaci se údaje o signálu objevují na několika místech:

- **Seznam uzlů** — ikona sloupečků signálu, zobrazená jen u uzlů, které váš uzel slyšel přímo přes LoRa. Uzel dosažený přes převaděč místo toho ukazuje počet skoků, protože SNR, které váš uzel změřil, popisuje poslední skok, ne celou trasu.
- **Detail uzlu** — SNR, RSSI a slovo kvality v kartě **Podrobnosti** nahoře na obrazovce
- **Traceroute** — kvalita signálu pro každý skok u každého převaděče
- **Kvalita signálu** — historická data SNR a RSSI v grafech metrik

![Záznam uzlu v seznamu uzlů s hodnocením signálu Dobrý: SNR 12,5 dB, RSSI −42 dBm a zelená ikona síly signálu](../../assets/screenshots/nodes_signal_info.png)

## Související témata

- [Uzly](nodes) — kde se sloupečky signálu zobrazují v seznamu uzlů
- [Metriky uzlu](node-metrics) — historie SNR/RSSI a referenční přehled kvality signálu u uzlu
- [Nastavení — rádio a uživatel](settings-radio-user) — předvolby modemu a jejich limity SNR
