---
title: Silumislogid
parent: Kasutusjuhend
nav_order: 22
last_updated: 2026-11-16
description: View and export the app's own debug logs from inside the app, and attach a capture to a bug report to help diagnose bugs — no adb required.
aliases:
  - debug-logs
  - logcat
  - app-logs
  - bug-report
---

# Silumislogid

Kui midagi tõrgub, on rakenduse silumislogid kõige kasulikum asi, mille saad veateatele lisada. MT_SW suudab need **sinu eest rakendusest endast salvestada** — logide kogumiseks ei vaja sa `adb`-d ega ühtegi arvutitarkvara.

Ava **Silumispaneel** menüüst **Seaded → Täpsemad → Silumispaneel**.

Kui esitad probleemiteate, ekspordi oma logid (vt [Eksportimine](#eksportimine)) ja lisa `.txt`-fail oma teatele: MT_SW vigadest teata läbi **Seaded → Teata veast või ideest** (meie Discordi, gruppide ja mesh-i kaudu); Meshtastic-Android probleemide jälgijale [Meshtastic-Android probleemide jälgija](https://github.com/meshtastic/Meshtastic-Android/issues) saab teatada ainult siis, kui viga esineb ka algses rakenduses. Logi, mis katab hetke, mil probleem tekkis, muudab "ei tööta" millekski, mida arendaja tegelikult jälgida saab.

## Kaks vahelehte

Silumispaneelil on neli vahelehte (**Seadme logid** on MT_SW lisand):

- **Paketid** — dekodeeritud mesh-liiklus, mille sinu sõlm on saatnud ja vastu võtnud (protokollitaseme sõnumid). Kasulik mesh-i ja marsruutimise käitumise uurimiseks.
- **Rakenduse logid** — rakenduse enda diagnostikalogi (Androidi *logcat*), sealhulgas hoiatused, vead ja rakenduse enda veateated. Tavaliselt on just see, mida veateade vajab.
- **Seadme logid** — seadme enda saadetud otseloogid (samad, mis tema jadaportil), koos otsingu, taseme värvide ja eksportimisega. Luba kõigepealt "Silumislogid" seadme turvaseadetes. Bluetoothi kaudu töötab see igal püsivaral; Wi-Fi ja USB kaudu ainult MT_SW püsivaraga.
- **Peegel** — ühendatud sõlme ekraani otsevaade kaugjuhtimisnuppudega; vt [Peegel](#peegel).

Vahelehtedel **Paketid** ja **Rakenduse logid** on igaühel oma **ekspordi** nupp ja oma fail, nii et võid võtta kumb vajad — või mõlemad.

## Pakettide vaatamine

Vahelehel **Paketid** on loetletud iga logitud pakett; puuduta ühte, et see laieneks, sealhulgas dekodeeritud sisu, kui seda on.

- **Otsing** — kirjuta **Otsi logidest…**, et vasted esile tõsta, ja liigu nende vahel nooltega.
- **Filtrid** — lisa oma tekstifiltrid või vali **Valmisfiltrid**: oma sõlme ID, üldkasutatava aadressi `!ffffffff`, `decoded`, tänane kuupäev ja iga pordi nimi. Vastavuse lüliti vahetab filtrite vahel "vastab mõnele" ja "vastab kõigile".
- **Seaded** — hammasrattaikoon näitab **Salvesta mesh-logid**, mis lülitab paketi kirjutamise logisse sisse või välja, ning **MeshLogi säilitusaeg** ühest tunnist aastani või **Ära kunagi kustuta logisid**.
- **Tühjenda logid** — prügikastiikoon kustutab kõik salvestatud paketid pärast kinnitamist.

## Rakenduse logide vaatamine

Vahelehel **Rakenduse logid** näed viimaseid logiridu **ainult sellest rakendusest** — mitte teistest telefoni rakendustest.

- **Otsing** — kirjuta otsingukasti, et filtreerida vastavad read.
- **Taseme filter** — kiibid **V / D / I / W / E** lülitavad Verbose, Debug, Info, Warn ja Error read. Puuduta taset, et see peita; puuduta uuesti, et see tagasi tuua. Fatal-read on alati nähtavad.
- **Värskenda** — värskendusikoon loeb viimased logid uuesti.

Vea- ja hoiatusread on värvitud, et probleemid silma jääksid.

## Peegel

Vahelehel **Peegel** näed ühendatud sõlme ekraani. Ilma ühenduseta kuvatakse **Seade pole ühendatud.**, ja kui sõlm ei teata ekraani olemasolust, kuvatakse **Ekraani peegeldamiseks on vaja uuemat püsivara** — sel juhul saadavad suunanupud klahvivajutused siiski.

- **Peegel väljas / Peegeldan** — lüliti voogedastab ekraani pidevalt, **Värskenda** toob ühe kaadri. E-tindi ekraani puhul eelista **Värskenda**, sest ekraan uueneb aeglaselt.
- **Suunanupud** — nooleklahvid, **OK** ja **Tagasi** vajutavad sõlme nuppe.
- **Klaviatuur** — kiip **Klaviatuur** püüab klahvid: nooled liigutavad, Enter on OK, Esc on tagasi ning sisestatud tekst jõuab sõlme. Sõlmes, millel pole puuteekraani, lülitab peegeldatud ekraani puudutamine ka klaviatuuri sisse või välja. Puuteekraaniga sõlmes saadab puudutus või pikk puudutus pildil puuteklõpsu ning libistus saadab ühe suuna.

Peegeldamine lõpeb, kui lahkud vahelehelt, ja juhtnupud on hallatud sõlmel välja lülitatud.

Peegeldamiseks on vaja BaseUI-ga sõlmes püsivara uuemat kui 2.8.2. InkHUD-sõlmi ei saa peegeldada ning Meshtastic UI (MUI) sõlmi ainult püsivaras, mis on ehitatud MUI peegeldamisega (ühtegi väljalaset seda ei luba), ja ainult plaatidel, mis suudavad käitada ka BaseUI-d. MUI-sõlm voogedastab korraga ühele ühendusele, seega teine rakendus pilti ei saa enne, kui esimene peatub.

## Eksportimine

Puuduta **allalaadimise** ikooni, et salvestada praegused logid faili. Rakendus näitab enne hoiatust, mida fail sisaldab — kinnita see ning vali süsteemse failivalija kaudu, kuhu fail läheb. Failile pannakse ajatempli järgi nimi (näiteks `meshtastic_logcat_20260701_143312.txt`), nii et korduvad eksportid ei kirjuta üksteist üle. Sama hoiatus kaitseb ka vahelehe **Paketid** eksporti. Pärast hoiatust küsib rakendus vormingut: tekst või JSON (samad andmed, ilma võtmete ja paroolideta, struktureeritud kujul) paketilogide, seadme logide ja logcat'i jaoks.

Lisa see fail oma teatele (vt ülalt, kuhu see saata).

> 🔒 **Privaatsus:** Eksport **eemaldab automaatselt** privaatvõtmed, administraatori võtmed, seansi pääsukoodid ja kanalite PSK-d ning ei näita toorpakettide baite. Kõik muu jääb alles — fail võib sisaldada sinu sõnumite teksti, täpseid asukohti ja sõlmede üksikasju. Loe see enne avalikku jagamist läbi ja jaga privaatselt, kui kahtled.

## Töölaud

Töölaua rakendusel pole süsteemset logcat'i, seega vahelehel **Rakenduse logid** kuvatakse rakenduse enda püütud logiväljund. Otsing, filtreerimine ja eksport töötavad samamoodi. Väljaandeversioonid püüavad Info-, Warn- ja Error-read; Verbose- ja Debug-read ilmuvad ainult arendusversioonides.

## Seotud teemad

- [Abi ja rakendusesisesed dokumendid](help-and-docs) — selle dokumentatsiooni lugemine rakenduses võrguühenduseta
- [Ühendus](connections) — kui probleem on juba sõlmega ühenduse saamises
