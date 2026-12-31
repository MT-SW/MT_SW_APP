---
title: TAK-integratsioon
parent: Kasutusjuhend
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK-integratsioon

MT_SW ühildub Team Awareness Kit (TAK) ökosüsteemiga, võimaldades kärgvõrgu sõlmede koostalitlust TAK-rakendustega nagu ATAK ja WinTAK.

## Ülevaade

TAK moodul võimaldab kärgvõrgu sõlmedel:
- jagada asukohaandmeid TAK-ga ühilduvas CoT (Cursor on Target) vormingus
- ilmuda meeskonnaliikmetena TAK-kaardivaadetes
- võtta vastu TAK PLI (Position Location Information) sõnumeid

## Seadistus

### Eeltingimused

- ATAK (Android Team Awareness Kit), iTAK või WinTAK on paigaldatud
- Sinu sõlme **Seadme roll** (seadme seadistus) on seatud väärtusele **TAK** või **TAK Tracker** — just see paneb TAK mooduli üldse mooduli seadistuses ilmuma
- Sõlmel on püsivara 2.8.0 või uuem. Varasem püsivara aktsepteerib TAK-seadistuse kirjutamise, kuid ei salvesta seda kunagi, seega rakendus peidab TAK mooduli kirje sellest versioonist madalamal, isegi kui roll on õigesti seatud. Vt [Püsivara uuendused](firmware)

> ⚠️ **Hoiatus:** Vana **ATAK plugin** ei kuulu enam sellesse teesse ja ei saa töötada. See ühendas
> protsessideülese AIDL API kaudu, mis eemaldati rakenduses 2.8.0; kärgvõrgu teenus töötab ainult
> protsessis. Ära paigalda seda. Koostalitlus toimub rakenduse enda kohaliku TAK serveri ja
> Kärgvõrgu → CoT teisendaja kaudu, mõlemad on kirjeldatud järgmistes jaotistes, tavalise ATAK-iga samal telefonil või WinTAK-iga samal arvutil.

### Seadistus

Ava **Seaded → Mooduli seadistus → TAK (ATAK)**. Mooduli enda seaded on sinu TAK identiteet — eraldi sisselülitamise lülitit siin pole, sest TAK lülitatakse sisse seadme seadistuse **Seadme roll** abil. Sinu sõlm edastab seda identiteeti, mis ilmub TAK kaartidel.

| Seade | Kirjeldus | Vaikimisi |
|---------|-------------|---------|
| Roll | Sinu operatiivne roll meeskonnas: Tiimiliige, Tiimijuht, Peakorter, Snaiper, Meedik, Ees-vaatleja, RTO või K9 | Vaikimisi (Tiimiliige) |
| Meeskond | Sinu meeskonnavärv TAK kaardil, üks 14 standardsest TAK meeskonnavärvist, näiteks Sinine, Punane, Tsüaan või Roheline | Vaikimisi (tsüaan) |

Sinu TAK-kutsung ei ole eraldi seade. Püsivara kasutab sinu sõlme pikka nime.

Meeskonnavärvid on standardsed TAK meeskonnavärvid, seega kooskõlasta oma TAK-meeskonnaga, et meeskonnajaotus oleks ühtne.

### Kohalik TAK server

Rakendus saab käitada ka **kohalikku TAK serverit**, nii et ATAK samal **telefonil**, WinTAK samal arvutil, kus töötab töölauarakendus, või ATAK/iTAK samal iPhone'il või iPadil saab ühenduda otse, ilma kaugtaaskeserverita. Server seondub ainult localhost'iga (`127.0.0.1:8089`) ja kasutab TLS-i vastastikuse sertifikaadi autentimisega (mTLS), seega ei ole see kättesaadav teistest võrguseadmetest.

Ava **Seaded → Täpsemad → TAK server**. Need on rakenduse seaded, mis salvestatakse sellesse telefoni, ja seetõttu asuvad need **Püsivara värskenduse** ja **Silumispaneeli** kõrval, mitte TAK mooduli seadistuse all — ning seepärast ei vaja need ei TAK-rolli ega püsivara 2.8.0. Androidis 17 ja uuemal küsib serveri sisselülitamine kohaliku võrgu loa, mida see vajab oma pistiku avamiseks, ja selgitab kõigepealt, miks, kui oled selle kord keeldunud. Kui Android ei küsi enam, lülitab rakendus serveri uuesti välja ja pakub rakenduse seadete avamist:

![Kohaliku TAK serveri seaded sisselülitamise lüliti ja ekspordi valikuga](../../assets/screenshots/tak_server_enabled.png)

- **Luba kohalik TAK server** — käivitab ainult loopback-i mTLS serveri pordil **8089** ATAK-ühendusteks samast seadmest. **Kärgvõrgu → CoT teisendaja**, **TAK kärgvõrgu kanal**, **Ekspordi** ja **Genereeri sertifikaadid uuesti** ilmuvad ainult siis, kui see on sees.
- **Olek** — lüliti all: *Väljas*, *TAK server käivitub*, *Kuulan 127.0.0.1:8089 — ootan ATAK-i*, kohalike klientide ühenduste arv, *TAK server ei tööta* või *TAK serveri käivitamine ei õnnestunud. Lülita välja ja sisse, et uuesti proovida.* Kui klient lükatakse tagasi, sest tema sertifikaat ei kuulu sellesse paigaldusse, ilmub olekust allapoole hoiatus; ekspordi andmepakett uuesti ja impordi see ATAK-is.
- **Kärgvõrgu → CoT teisendaja** — vaikimisi väljas. Kui server töötab, loob see CoT kontakti igale sinu sõlmede andmebaasi sõlmele, nii et tavalised kärgvõrgu sõlmed ilmuvad ATAK kaardil kontaktidena. **See asendas vana plugina sõlmede nähtavuse** — ilma selleta ilmuvad ainult TAK-rolliga sõlmed. Kui ühendatud sõlm töötab püsivaraga vanem kui 2.8.0 ja lüliti on sees, ütleb selle all olev teade, et ATAK-i ületavad ainult asukoha- ja vestlussõnumid.
- **TAK kärgvõrgu kanal** — valib, millisel kärgvõrgu kanalil väljuv TAK-liiklus saadetakse (vaikimisi peamine kanal, indeks 0). Sissetulevat TAK-liiklust võetakse vastu igalt kanalilt. Vastab samale seadele iOS-is ja vanas ATAK pluginas.
- **Ekspordi TAK andmepakett** — loob `.zip` andmepaketi, mille ATAK saab importida, et ühenduda selle serveriga. Sama teeb tegevusriba jagamisikoon. Paketi sertifikaadid on selle paigalduse jaoks ainulaadsed.
- **Genereeri sertifikaadid uuesti** — väljastab pärast kinnitust uue serveri ja kliendi identiteedi. Kõik enne eksporditud paketid lakkavad toimimast, seega ekspordi need uuesti ja impordi ATAK-is.
## TAK rollid

TAK-ga seotud rollidega seadistatud sõlmed käituvad standardsetest klientidest erinevalt:

| Roll | Kirjeldus |
|------|-------------|
| **TAK** | Sõlmele, mis on seotud ATAK-seadmega. Lülitab välja paljud tavapärased edastused, et eelistada CoT pakettide voogu. |
| **TAK Tracker** | Edastab TAK PLI automaatselt asukohaseadistuse määratud intervalliga ja lülitab välja paljud tavapärased edastused. Sobib valveta asukohasignaalideks, näiteks sõidukitele ja varustusele. |

> 💡 **Nipp:** Kasuta **TAK Tracker** seadmetele, mis peavad ainult asukohta edastama (nt sõidukisse paigaldatud sõlm). Kasuta **TAK** seadmetele, mille kasutajad osalevad TAK-tegevuses aktiivselt.

### CoT (Cursor on Target) vorming

TAK sõnumid kasutavad Cursor on Target XML-vormingut — sõjalist standardit olukorrateadlikkuse andmete jagamiseks. MT_SW teisendab oma sisemised protobuf-sõnumid CoT-vormingusse TAK-süsteemidega sildumisel, seega käsitsi vormingu teisendamine pole vajalik.

## Edastusvorming (V1 / V2)

MT_SW toetab kahte TAK edastusvormingut, mis valitakse automaatselt ühendatud sõlme püsivara järgi — käsitsi seadistust pole vaja:

| Vorming | Ühilduvus | Funktsioonid |
|--------|--------------|----------|
| V1 (pärand) | Püsivara 2.7.x ja vanem | Lihtne protobuf-kodeering pordil 72. Toetab ainult asukohajagamist (PLI) ja vestlust (GeoChat) — kujundid, markerid, marsruudid ja muud tüüpi CoT sündmused jäetakse välja |
| V2 (praegune) | Püsivara 2.8.0+ | Kompaktne zstd-tihendatud kodeering pordil 78. Lisab kujundid, markerid, marsruudid, lennukid, casevac, hädaolukorra ja ülesande CoT tüübid kõige peale, mida V1 toetab |

Sõlm edastab endiselt vanu V1 pakette vanematelt sõlmedelt, isegi kui ta ise töötab V2-ga, seega segapüsivaraga kärgvõrgud töötavad edasi.

## Kasutamine ATAK-iga

Kui seadistus on tehtud:
- kärgvõrgu sõlmed ilmuvad ATAK kaardil markeritena koos kutsungi siltidega
- vestlussõnumid võivad sildude kärgvõrgu ja TAK-võrkude vahel
- asukohauuendused liiguvad kahesuunaliselt MT_SW ja TAK vahel
- TAK Tracker sõlmed edastavad PLI automaatselt — nende asukohad ilmuvad ATAK kaartidel ilma ATAK-poolse seadistuseta
- Androidis salvestatakse kärgvõrgust saadud marsruudid ka andmepaketina (`.zip`) kausta **Allalaadimised**; impordi see ATAK-is, et marsruut lisada. Marsruut, mille saatja pidi lühendama, salvestatakse nimes „(incomplete)“, ning marsruut, mille punkt on kehtivate koordinaatide vahemikust väljas või millel on rohkem kui 64 punkti, ei salvestata. Sama marsruudi uuendus kirjutab faili üle, mitte ei lisa koopiat. Pärast rakenduse uuesti paigaldamist salvestab marsruudi esimene uuendus ühe ümbernimetatud koopia ja hilisemad uuendused kirjutavad selle üle. Androidis 9 ja vanemal läheb fail selle asemel rakenduse enda kausta kataloogis `Android/data`. Töölauarakendus marsruudifaile ei salvesta

> ℹ️ **Märkus:** TAK-integratsioon nõuab kindlaid sõlmerolle. Tavalised kliendisõlmed ei osale TAK-tegevuses automaatselt — kuigi kui **Kärgvõrgu → CoT teisendaja** on sisse lülitatud, ilmuvad nad ATAK kaardil ikka kontaktidena.

## Tõrkeotsing

| Probleem | Põhjus | Lahendus |
|---------|-------|----------|
| Sõlm ei ilmu ATAK kaardile | Vale seadme roll või Kärgvõrgu → CoT teisendaja on väljas | Sea sõlme **Seadme roll** väärtuseks TAK või TAK Tracker. Tavaliste (mitte TAK-rolliga) sõlmede ilmumiseks lülita sisse ka **Kärgvõrgu → CoT teisendaja** jaotises **Seaded → Täpsemad → TAK server** |
| Asukohauuendused on vanad | GPS-i fiks kadus või intervall on liiga pikk | Kontrolli GPS-i olekut; vähenda asukoha edastamise intervalli jaotises Asukoha seadistus |
| ATAK näitab „ühendus katkes" | Kohalik TAK server on väljas või ATAK on suunatud mujale | Kontrolli, et **Luba kohalik TAK server** on sees ja et ATAK ühendub aadressiga `127.0.0.1:8089` — kui pole kindel, impordi eksporditud andmepakett uuesti |
| Kujundid, markerid või marsruudid ei sildu | Saatev sõlm on pärand-V1-l (püsivara 2.7.x või vanem) | Uuenda saatva sõlme püsivara versioonile 2.8.0+, et V2 edastusvorming toimiks |
| CoT andmed ei liigu | Kanali ebakõla | Kõik TAK sõlmed peavad olema samal kanalil sobiva krüpteerimisega |

## Turvakaalutlused

> 🔒 **Privaatsus:** TAK andmed jagavad sinu asukohta ja kutsungi teavet. TAK moodul järgib
> samu kanali krüpteerimist nagu teised kärgvõrgu sõnumid — tundlikes keskkondades kasuta
> kanalit, mille võti ei ole vaikimisi.

## Seotud teemad

- [Seaded — Moodulid ja admin](settings-module-admin) — TAK mooduli seadistus
- [Sõlmed](nodes) — TAK ja TAK Tracker rollid sõlmede loendis
- [Kaart ja teekonnapunktid](map-and-waypoints) — sõlmede asukohad kaardil
