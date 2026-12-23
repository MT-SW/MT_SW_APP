---
title: Hvernig merkismælir MT_SW virkar
parent: Notendahandbók
nav_order: 15
last_updated: 2026-10-21
description: How the Signal Meter rates quality from SNR relative to the LoRa modem preset — spread spectrum, presets, and what the bars really mean.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Hvernig merkismælir MT_SW virkar

Merkismælirinn — stikurnar eða stöðulitinn við hliðina á hnút — er reiknaður öðruvísi en stikurnar á farsíma eða Wi-Fi-beini. Þessi síða útskýrir hvað hann mælir og hvers vegna sama mæling getur þýtt eitthvað annað á annarri forstillingu.

## RSSI og SNR

Í hvert skipti sem LoRa-útvarpið tekur á móti skilaboðum skilar það tveimur mælingum:

- **RSSI (Received Signal Strength Indicator)** — hrátt afl sem berst að loftnetinu.
- **SNR (Signal-to-Noise Ratio)** — hversu langt merkið er yfir bakgrunnshávaðanum.

> 💡 **Ábending:** Hugsaðu um RSSI sem hversu hátt vinur þinn talar og um SNR sem hversu auðveldlega þú greinir rödd hans frá hávaðanum í herberginu. Vinur sem öskrar á rokktónleikum getur verið háróma (hátt RSSI) en óskiljanlegur (slæmt SNR), en hvísl í hljóðlátu bókasafni er lágt (lágt RSSI) en fullkomlega skýrt (framúrskarandi SNR).

## Afkóðun undir hávaðagólfinu

Venjuleg útvörp eins og FM eða Wi-Fi tapa merkinu í suði þegar bakgrunnshávaðinn er hærri en það (neikvætt SNR). Dreifiróf-mótun LoRa gerir útvarpinu kleift að draga merki út úr hávaðanum jafnvel þegar hann er hærri, þannig að neikvæð SNR-gildi eru algeng og eðlileg á LoRa — til dæmis þýðir −10 dB að merkið er 10 desíbelum veikara en bakgrunnshávaðinn.

Sérhver mótaldsforstilling hefur SNR-mörk: lægsta SNR þar sem forstillingin getur enn afkóðað skilaboð. Hægari forstillingar þola veikara og hávaðasamara merki (neikvæðari mörk, lengri drægni); hraðari forstillingar þurfa sterkara merki (minna neikvæð mörk, styttri drægni).

## Mat á gæðum merkis

Appið metur gæði merkis (None, Bad, Fair eða Good) út frá SNR miðað við SNR-mörk virku forstillingarinnar. Þegar bæði RSSI og mæling á hávaðagólfi eru til metur það líka mismuninn á þeim gegn þessum mörkum og notar það lakara matið. Annars notar það SNR eitt og sér.

Með handvirkri LoRa-uppsetningu (engin forstilling) kemur gólfið úr dreifistuðli (SF) þeirrar uppsetningar, eins og fyrir forstillingu með sama SF. Þröngu og léttu böndin hafa sín eigin mörk (þröng frá -3/-7/-12 dB við SF7, létt frá -5/-10/-15 dB við SF9), lækkuð um 2,5 dB fyrir hvern hærri SF.

Þar sem matið miðast við forstillinguna fær sama SNR mismunandi mat á mismunandi forstillingum. SNR upp á −16 dB fær Good á Long Fast (SNR-mörk −17,5 dB) en None á Short Fast (SNR-mörk −7,5 dB). Látum `limit` vera SNR-mörk virku forstillingarinnar:

| Stig | Stikur | Viðmið | Merking |
|-------|------|----------|---------|
| Good | Fullar | SNR yfir `limit` | Þægilega yfir afkóðunarmörkunum — heilbrigð tenging. |
| Fair | 3 | minna en 5,5 dB undir `limit` | Hægt að afkóða, en nálgast mörkin. |
| Bad | 2 | 5,5 dB til 7,5 dB undir `limit` | Á jaðri þess sem forstillingin getur náð til baka. |
| None | 1 | meira en 7,5 dB undir `limit` | Langt undir mörkum forstillingarinnar; frekari pakkar frá þessum hnúti munu líklega glatast. |

Táknið verður aldrei autt, svo teldu stikurnar vandlega: ein stika þýðir None, ekki veik en nothæf tenging, og Good er heill keilulaga kubbur frekar en sett af stikum. Grátt þriggja stika tákn merkt Unknown er enn annað ástand — pakkinn bar enga SNR-mælingu, sem er ekki það sama og að mæla og finna hana of veika.

> ℹ️ **Athugið:** Litir SNR fyrir rakningu leiðar og upplýsingar um nágranna nota líka mörk virku forstillingarinnar. RSSI-texti hefur sérstaka styrkliti: grænt yfir −115 dBm, gult yfir −120 dBm, appelsínugult yfir −126 dBm, og rautt við eða undir −126 dBm.

## Greining á staðbundnum truflunum

Frábært RSSI ásamt einnar eða tveggja stika mati (None eða Bad) bendir til staðbundinna truflana, ekki fjarlægðar. Ódýr aflgjafi, hávaðasöm tölva eða sendir í nágrenninu getur valdið nægu suði til að yfirgnæfa annars sterkt merki.

## Hvar merkjaupplýsingar birtast

Í appinu birtast merkjagögn á nokkrum stöðum:

- **Hnútalisti** — stikutákn fyrir merki, sýnt aðeins fyrir hnúta sem hnúturinn þinn heyrði beint yfir LoRa. Hnútur sem náðst er í gegnum endurvarpa sýnir þess í stað fjölda stökka, því SNR sem hnúturinn þinn mældi lýsir síðasta stökkinu, ekki allri leiðinni
- **Upplýsingar um hnút** — SNR, RSSI og gæðaorðið í kortinu **Details** efst á skjánum
- **Rakning leiðar** — gæði merkis fyrir hvert stökk fyrir hvern endurvarpahnút
- **Signal Quality** — söguleg SNR- og RSSI-gögn í mælikvarðalínuritunum

![Færsla á hnútalista sem sýnir gott merki: 12,5 dB SNR, −42 dBm RSSI og græna merkistyrkstáknið](../../assets/screenshots/nodes_signal_info.png)

## Tengd efni

- [Hnútar](nodes) — hvar merkistikurnar birtast á hnútalistanum
- [Mælikvarðar hnúta](node-metrics) — SNR/RSSI-saga og tilvísun í gæði merkis fyrir hvern hnút
- [Stillingar — Tæki og notandi](settings-radio-user) — mótaldsforstillingar og SNR-mörk þeirra
