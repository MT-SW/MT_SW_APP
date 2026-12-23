---
title: Si funksionon matësi i sinjalit të MT_SW
parent: Udhëzuesi i përdoruesit
nav_order: 15
last_updated: 2026-10-21
description: Si e vlerëson matësi i sinjalit cilësinë nga SNR në raport me preset-in e modemit LoRa — spektri i shpërndarë, preset-et dhe çfarë do të thonë vërtet shiritat.
aliases:
  - signal
  - signal-meter
  - snr
  - rssi
---

# Si funksionon matësi i sinjalit të MT_SW

Matësi i sinjalit — shiritat ose ngjyra e statusit pranë një nyjeje — llogaritet ndryshe nga shiritat e një telefoni celular ose të një routeri Wi-Fi. Kjo faqe shpjegon çfarë mat ai dhe pse e njëjta lexim mund të thotë diçka tjetër në një preset tjetër.

## RSSI dhe SNR

Sa herë që nyja LoRa merr një mesazh, raporton dy matje:

- **RSSI (Received Signal Strength Indicator)** — fuqia e papërpunuar që arrin te antena.
- **SNR (Signal-to-Noise Ratio)** — sa qëndron sinjali mbi zhurmën e sfondit.

> 💡 **Këshillë:** Mendoni RSSI si sa lart po flet një mik dhe SNR si sa lehtë e dalloni zërin e tij nga zhurma e dhomës. Një mik që bërtet në një koncert rock mund të jetë i lartë (RSSI i lartë) por i pakuptueshëm (SNR i keq), ndërsa një pëshpëritje në një bibliotekë të qetë është e dobët (RSSI i ulët) por krejt e qartë (SNR i shkëlqyer).

## Dekodimi nën nivelin e zhurmës

Radiot standarde, si FM ose Wi-Fi, e humbasin sinjalin në zhurmë sapo zhurma e sfondit është më e fortë se ai (SNR negativ). Modulimi me spektër të shpërndarë i LoRa-s e lejon radion të nxjerrë një sinjal nga zhurma edhe kur zhurma është më e fortë, kështu që vlerat negative të SNR janë të zakonshme dhe të pritshme në LoRa — për shembull, −10 dB do të thotë që sinjali është 10 decibel më i dobët se zhurma e sfondit.

Çdo preset modemi ka një kufi SNR: SNR-in më të ulët me të cilin ai preset ende mund të dekodojë një mesazh. Preset-et më të ngadalta toleojnë një sinjal më të dobët dhe më të zhurmshëm (kufi më negativ, rreze më e gjatë); preset-et më të shpejta kërkojnë një sinjal më të fortë (kufi më pak negativ, rreze më e shkurtër).

## Vlerësimi i cilësisë së sinjalit

Aplikacioni e vlerëson cilësinë e sinjalit (None, Bad, Fair ose Good) nga SNR në raport me kufirin SNR të preset-it aktiv. Kur RSSI dhe një lexim i nivelit të zhurmës janë të dyja të disponueshme, ai vlerëson gjithashtu diferencën mes tyre në raport me atë kufi dhe përdor vlerësimin më të dobët. Përndryshe, përdor vetëm SNR.

Me konfigurim manual LoRa (pa preset), pragu vjen nga faktori i shpërndarjes (SF) të atij konfigurimi, njësoj si për preset-in me të njëjtin SF. Brezat e ngushtë dhe lite kanë kufijtë e vet (ngushtë nga -3/-7/-12 dB te SF7, lite nga -5/-10/-15 dB te SF9), të ulur me 2.5 dB për çdo SF më të lartë.

Meqenëse vlerësimi është në raport me preset-in, i njëjti SNR vlerësohet ndryshe në preset-e të ndryshme. Një SNR prej −16 dB vlerësohet Good në Long Fast (kufi SNR −17.5 dB), por None në Short Fast (kufi SNR −7.5 dB). Le të jetë `limit` kufiri SNR i preset-it aktiv:

| Niveli | Shiritat | Kriteri | Kuptimi |
|-------|------|----------|---------|
| Good | Plotësisht | SNR mbi `limit` | Qartësisht mbi pragun e demodulimit — një lidhje e shëndetshme. |
| Fair | 3 | më pak se 5.5 dB nën `limit` | E dekodueshme, por po i afrohet pragut. |
| Bad | 2 | 5.5 dB deri në 7.5 dB nën `limit` | Në kufirin e asaj që preset-i mund të rikuperojë. |
| None | 1 | më shumë se 7.5 dB nën `limit` | Shumë nën pragun e preset-it; paketat e mëtejshme nga kjo nyjë ka gjasa të humbin. |

Ikona nuk bëhet kurrë bosh, prandaj numëroni me kujdes shiritat: një shirit i vetëm do të thotë None, jo një lidhje e dobët por e përdorshme, dhe Good është një kunj i plotë, jo një grup shiritash. Një ikonë gri me tre shirita e etiketuar Unknown është një gjendje tjetër — paketa nuk mbante fare matje SNR, gjë që nuk është e njëjtë me matjen e tij dhe gjetjen se është shumë e dobët.

> ℹ️ **Shënim:** Ngjyrat e SNR të traceroute dhe të informacionit të fqinjëve përdorin po ashtu kufijtë e preset-it aktiv. Teksti RSSI ka ngjyra të veçanta fuqie: jeshile mbi −115 dBm, e verdhë mbi −120 dBm, portokalli mbi −126 dBm, dhe e kuqe në −126 dBm ose më poshtë.

## Diagnostikimi i ndërhyrjes lokale

Një RSSI shumë i lartë së bashku me një vlerësim me një ose dy shirita (None ose Bad) tregon ndërhyrje lokale, jo distancë. Një furnizues i lirë me energji, një kompjuter me zhurmë, ose një transmetues i afërt mund të krijojnë aq zhurmë sa të mbytin një sinjal që ndryshe do të ishte i fortë.

## Ku shfaqen të dhënat e sinjalit

Në aplikacion, të dhënat e sinjalit shfaqen në disa vende:

- **Lista e nyjave** — një ikonë me shirita sinjali, e shfaqur vetëm për nyjat që nyja juaj i ka dëgjuar drejtpërdrejt përmes LoRa. Një nyjë e arritur përmes një përcjellësi tregon në vend të kësaj numrin e hop-eve të saj, sepse SNR që mati nyja juaj përshkruan hop-in e fundit, jo të gjithë rrugën
- **Detajet e nyjës** — SNR, RSSI dhe fjala e cilësisë te kartela **Detajet** në krye të ekranit
- **Traceroute** — cilësia e sinjalit për çdo hop, për çdo nyjë përcjellëse
- **Cilësia e sinjalit** — të dhënat historike të SNR dhe RSSI në grafikët e metrikave

![Hyrja në listën e nyjave që tregon vlerësimin e sinjalit Good: 12.5 dB SNR, −42 dBm RSSI dhe ikona jeshile e fuqisë së sinjalit](../../assets/screenshots/nodes_signal_info.png)

## Tema të lidhura

- [Nyjat](nodes) — ku shfaqen shiritat e sinjalit te lista e nyjave
- [Metrikat e nyjës](node-metrics) — historiku i SNR/RSSI dhe referenca e cilësisë së sinjalit për çdo nyjë
- [Cilësimet — Pajisja dhe përdoruesi](settings-radio-user) — preset-et e modemit dhe kufijtë e tyre SNR
