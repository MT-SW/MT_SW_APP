---
title: Kohalik kärgvõrgu avastamine
parent: Kasutusjuhend
nav_order: 12
last_updated: 2026-11-20
description: Explore your mesh network — the Local Mesh Discovery scanner, traceroute paths, neighbor maps, and node discovery tools.
aliases:
  - discovery
  - local-mesh-discovery
  - mesh-discovery
  - local-discovery
  - network-scan
  - traceroute
  - neighbor-info
---

# Kohalik kärgvõrgu avastamine

Avastamise tööriistad aitavad mõista, **kuidas** sinu kärgvõrk on ühendatud — mis sõlmed kuulevad üksteist, millist teed sõnumid käivad ja kus on kitsaskohad või nõrgad lülid.

Rakendus pakub kahte täiendavat lähenemist:

- **Kohalik kärgvõrgu avastamine (skanner)** — automaatne režiim, mis vahetab ühendatud sõlme läbi erinevate LoRa eelseadete, kuulab igaühel ja järjestab, milline eelseade töötab sinu asukohas kõige paremini.
- **Käsitsi uurimine** — marsruudi jälgimine, naabriinfo ja sõlmede loend, mida saad kasutada igal ajal konkreetsete teede ja topoloogia uurimiseks.

## Kohalik kärgvõrgu avastamine (skanner)

Kohalik kärgvõrgu avastamine on eraldi skanneerimisrežiim, mis aitab leida sinu asukohale parima LoRa modemi eelseade ja näha, millised sõlmed on igal eelseadel aktiivsed. See vahetab ühendatud sõlme läbi ühe või mitme valitud eelseade, kuulab igaühel kindla aja (kuulamisaeg), et koguda paketid, ning seejärel analüüsib ja järjestab tulemused.

Ühenda sõlm ja ava **Seaded → Täpsemad → Kohalik kärgvõrgu avastamine**. Androidis ilmub jaotis **Täpsemad** ainult kohalikult ühendatud sõlmele, mitte kunagi kaugadministreerimisel, ja jääb hallina, kuni rakendus on lõpetanud sõlme seadistuse lugemise. Hallatud seadmel on selle kirjed keelatud, välja arvatud **Silumispaneel**, mis loeb rakenduse kohalikke logisid ja jääb saadavaks. Töölaual on kohalikul kärgvõrgu avastamisel oma kirje seadete ekraanil, ilma selle piiranguta.

Avastamine muudab skaneerimise ajal sinu sõlme LoRa seadeid ja taastab lõpus sinu algse seadistuse.

Iga eelseadet skaneeritakse avalikul kärgvõrgul: selle eelseade vaikimisi sagedusmõõt, dekodeeritud avaliku vaikekanaliga. Kui sinu sõlm kasutab kohandatud sagedusmõõtu, kasutab skaneerimine vaikimisi mõõtu ja taastab sinu mõõdu lõpus. Kui sinu peamisel kanalil on kohandatud nimi või võti, lülitab skaneerimine selle enne esimest eelseadevahetust avalikule vaikekanalile ja taastab sinu kanali skaneerimise lõppedes, olenemata sellest, kas see lõpeb edukalt, sa peatad selle või see ebaõnnestub. Kanalite muutmine ei taaskäivita sõlme, seega toimub see kohe skaneerimise alguses ja lõpus.

### Skaneerimise seadistamine

Enne alustamist seadista need juhtelemendid:

| Juhtelement | Kirjeldus |
|---------|-------------|
| **LoRa eelseaded** | Vali üks või mitu skaneeritavat eelseadet. Avastamine kuulab iga valitud eelseadet järjest. |
| **Kuulamisaeg** | Aeg, mille jooksul kuulata igal eelseadel. Vali 1, 5, 15, 30, 45, 60, 90, 120 või 180 minutit. Pikemad kuulamisajad kogevad rohkem pakette ja annavad selgema pildi, kuid kestavad kauem. |
| **Hoia ekraan ärkvel** | Hoiab skaneerimise ajal ekraani sees. Skaneerimine ise hoiab kogu oma töö ajal protsessori ärkvelolekut ja kuvab teavituse **Skaneerin LoRa eelseadeid…**, seega jätkab andmete kogumist ekraani ollessa väljas või rakenduse taustal. |

Nupp **Alusta skaneerimist** jääb keelatuks — koos selgitusega, miks — kuni skaneerimine saab käivituda. Levinud põhjused, miks see on keelatud:

- Sõlm **pole ühendatud**.
- Skaneerimiseks **pole eelseadeid** valitud.
- Valitud eelseade kasutab **2,4 GHz**, mida sinu riistvara ei toeta.

### Reaalajas edenemine

Skaneerimise ajal näitab avastamine praegust etappi:

| Etapp | Mis toimub |
|-------|------------------|
| **Skaneerimise ettevalmistamine** | Salvestab sinu praeguse LoRa seadistuse ja peamise kanali ning valmistub skaneerimiseks. |
| **Üleminek eelseadele \<preset\>** | Lülitab sõlme järgmisele testitavale eelseadele. |
| **Uuesti ühendamine eelseadel \<preset\>** | Loob ühenduse uuesti pärast eelseadevahetust. |
| **Kuulamine eelseadel \<preset\>** | Kuulab praegusel eelseadel pakettide kogumiseks, koos loendusega järgmise sammuni. |
| **Tulemuste analüüs** | Töötleb kogutud paketid ja järjestab eelseaded. |
| **Algse eelseade taastamine** | Taastab sinu algse LoRa seadistuse. |
| **Skaneerimise tühistamine** | Vajutasid **Peata skaneerimine**; osalised tulemused salvestatakse enne algse eelseade taastamist. |
| **Skaneerimine ebaõnnestus: \<põhjus\>** | Skaneerimist ei saanud jätkata — kõige sagedamini sõlm ei tulnud eelseadevahetuse järel ühe minuti jooksul tagasi. Seni kogutud tulemused salvestatakse ja algne eelseade taastatakse automaatselt. |

![Kuulamise loendur, mis näitab praegusel eelseadel jäänud aega](../../assets/screenshots/discovery_dwell_progress.png)

Kui skaneerimine katkeb — rakendus suletakse või sõlm kaob —, taastab rakendus sinu algse eelseade ja peamise kanali järgmisel korral, kui see sõlmega uuesti ühendub, ning teatab, et on seda teinud. Ühenda sama sõlm uuesti, et see juhtuks; kuni seda pole tehtud, jääb sõlm sinna eelseadele ja kanalile, kuhu skaneerimine selle jättis.

### Tulemuste lugemine

Kui skaneerimine on lõppenud, näitab avastamine iga testitud eelseadme kohta eelseadepõhist tulemuskaarti ja üldist kokkuvõtet.

![Eelseadepõhine tulemuskaart järjestuse ja kogutud mõõdikutega](../../assets/screenshots/discovery_preset_result.png)

Mõõdikud hõlmavad:

| Mõõdik | Mida see sulle ütleb |
|--------|-------------------|
| RF tervis | Raadiokeskkonna üldine kvaliteet sellel eelseadel. |
| Kanali kasutus | Kui hõivatud oli eetrilaine kuulamise ajal. |
| Õhuaeg | Täheldatud edastusaeg. |
| Otseselt vs edastatud sõlmed | Mitu kärgvõrgu sõlme kuuldi otse ja mitu edastaja kaudu. |
| Vigased / duplikaatpaketid | Vigaste ja korduvate pakettide arv, mis viitab ummikule või häirele. |

Tulemustest on saadaval täiendavad funktsioonid:

- **Skaneerimise ajalugu** — salvestatud seansid, mida saad uuesti vaadata; vaata või kustuta varasemaid skaneeringuid.
- **Avastamise kaart** — kaart skaneerimise käigus leitud sõlmedest.
- **Aruande eksport** — ekspordi aruanne PDF-ina Androidis või tekstina muudel platvormidel.

**Google Play** versioonidel saab avastamine koostada tulemustest seadmesisese AI kokkuvõtte (Gemini Nano). FOSS-versioonid kasutavad alati algoritmilist kokkuvõtet, sest see variant jätab välja proprietaarse ML Kiti sõltuvuse, seega iga versioon annab loetava tõlgenduse skaneeringust.

## Mesh Beacon

Mesh Beacon laseb sõlmedel kutsuda teisi oma kärgvõrku liituma. Signaali edastav sõlm saadab perioodiliselt kutse — valikuliselt koos kanali, piirkonna ja modemi eelseadega —, mida lähedased sõlmed kuulevad isegi enne, kui nad mingi seadistuse jagavad.

Seadista see jaotises **Seaded → Mooduli seadistus → Mesh Beacon**. Kirje ilmub ainult sõlmedele, kus töötab püsivara 2.8.0 või uuem. Ekraani ülaosas olev kirjutuskaitstud rida **Piirkond** näitab piirkonda, mida signaal kuulutab: see piirkond ja eelseade on alati need, mida sõlm ise kasutab, seega signaal ei saa kutsuda kedagi seadistusele, mida sinu sõlm ei kasuta.

- **Kuula signaale** — võta vastu teiste sõlmede edastatud kutsed.
- **Edasta signaal** — kuuluta perioodiliselt seda kärgvõrku lähedastele sõlmedele, valikulise **Sõnumi** pikkusega kuni 60 baiti, **Edastuse intervalliga**, mis valitakse fikseeritud intervallidest 1 tunnist 72 tunnini, ja **Pakutava kanaliga**, mis valitakse sinu sõlme enda kanalite hulgast. Pakutav kanal on kohustuslik ja vaikimisi on see sinu peamine kanal. Kaugadministreerimisel pakub valija ainult peamist kanalit.
- **Edastussihtmärgid** — kus signaal tegelikult edastab. Loend sisaldab alati vähemalt ühte rida: esimene on signaali enda edastus, mitte lisa. Iga rida valib **Kanali** ja **Edastuseelseade**. **Lisa sihtmärk** lisab rea ja **Eemalda sihtmärk** kustutab ühe — viimase rea eemaldamine asendab selle värske vaikeväärtusega, mitte ei tühjenda loendit.

Kaks tingimust blokeerivad signaali seadistamise:

- **Sõlmel pole piirkonda seatud.** Ekraan näitab ainult teadet *Sea oma seadme piirkond enne signaali seadistamist.* Seadista piirkond kõigepealt jaotises **Seaded → LoRa**.
- **Sõlm kasutab kohandatud LoRa seadeid.** Signaal kuulutab modemi eelseadet, millega teised saavad liituda, seega sõlm, millel **Kasuta eelseadet** on väljas, pole standardset eelseadet pakkumas. Sellises olekus saab **Edasta signaal** välja lülitada, aga mitte sisse, ja edastusseaded on ainult lugemiseks. Signaalide kuulamine ei muutu.

Vastuvõetud kutsed ilmuvad avastamise ekraanil kaartidena **Kärgvõrgu kutsed**. Iga kaart näitab saatja sõnumit koos pakutava kanali, piirkonna, eelseade ja signaali kvaliteediga, ning selle tegevused:

- **Liitu** — lülitu pakutavale kanalile ja eelseadele (häälestab sõlme ümber ja taaskäivitub). Kui pakkumine vastab sinu praegusele sagedusmõõdule, lisab tegevus **Lisa kanal** selle ilma taaskäivituseta.
- **Avasta** — alusta avastamise skaneerimist pakutava eelseadega, et saaksid selle kärgvõrgu üle vaadata enne liitumist (näidatakse ainult siis, kui signaal pakub eelseadet).
- **Lükka tagasi** — ignoreeri kutset.

Signaalide reklaamitud kanalid ilmuvad ka skaneerimise seadistuses kui **Beacon kanalid** — vali üks, et lisada see skaneerimissihtmärgiks.

Kutse kärgvõrku, millel su sõlm juba on, surutakse maha: ei kaarti, ei teavitust ega kirjet **Beacon kanalid**. Kanal loetakse olemasolevaks ainult siis, kui nii selle nimi kui võti vastavad kanalile sinu sõlmel — sama nimi erineva võtmega on teine kärgvõrk, seega see kutse jõuab sinuni ikka.

## Käsitsi uurimine

Järgmised tööriistad on igal ajal saadaval sõlmede loendist ja sõlme üksikasjade ekraanidelt. Kasuta neid konkreetsete teede uurimiseks ja topoloogia kujutluspildi loomiseks, koos täieliku skaneeringuga või selle asemel.

### Marsruudi jälgimine

Marsruudi jälgimine näitab täpset teed, mida sõnum käib sinu sõlmest mis tahes teise kärgvõrgu sõlmeni, mistõttu on see esimene tööriist ühenduvusprobleemide silumisel.

#### Marsruudi jälgimise käivitamine

1. Ava **Sõlmed** ja puuduta sõlme, mida soovid jälgida.
2. Sõlme üksikasjade ekraanil leia jaotisest **Telemeetria** **Marsruudi jälgimine** ja puuduta selle päringunuppu. Kui tulemus saabub, avab sama rea teine nupp marsruudi logi, kus iga hüpe on loetletud koos oma signaali kvaliteediga.

#### Tulemuste lugemine

Marsruudi jälgimise tulemus näeb välja selline:

```text
Route traced toward destination:

■ Your Node (YOUR)
⇊ 8.5 dB
■ Relay Node (RLAY)
⇊ -8.75 dB
■ Target Node (TGT1)
```

Iga `⇊` rida kahe sõlme vahel on üks edastushüpe ja selle rea SNR on ainult selle lõigu kvaliteet. Rakendus värvib selle kasutatava eelseadme demodulatsioonipiiri järgi, mitte fikseeritud arvu järgi: roheline piirist kõrgemal, kollane kuni 5,5 dB allpool, oranž kuni 7,5 dB ja punane sellest allpool. Piir on Short Fast'il −7,5 dB ja paraneb 2,5 dB hajutustegurisammu kohta, seega Long Fast'il on see −17,5 dB — sama SNR loetakse eelseadeti erinevalt. Vt [Signaalimõõtja](signal-meter). Päring, mis saab ka vastuse, lisab teise ploki jaotisega **Marsruut jäljitud tagasi meieni:**.

| Mida otsida | Mida see tähendab |
|------------------|---------------|
| Kõik hüpped näitavad head SNR-i (roheline) | Terve tee — sõnumid liiguvad usaldusväärselt |
| Üks hüpe näitab halba SNR-i (oranž või punane) | Nõrk lüli — see edastuslõik on habras |
| Palju hüppeid (4+) | Pikk tee — kaalu sõlme ümberpaigutamist, et seda lühendada |
| Teine tee kordusel | Kärgvõrk kohandub — on mitu marsruuti, mis viitab reservatsioonile |

Jälgi marsruuti mitu korda mõne minuti jooksul, oodates päringute vahel 10-sekundilist jahtumisaega. Kui tee muutub, on sinu kärgvõrgul reserveeritud marsruudid, mis on hea ühendusega võrgu märk. Edastaja, mis ei salvestanud end marsruudile, ilmub kui **Tundmatu hüpe**.

#### Marsruudi jälgimise tõrkeotsing

- **Vastust pole** — marsruudi jälgimine ei saanud midagi tagasi. Sihtsõlm võib olla võrguühenduseta, ulatusest väljas või teisel kanalil. Kontrolli, et mõlemad sõlmed jagavad vähemalt ühte kanalit sama krüpteerimisvõtmega.
- **Päringute piirang** — sinu sõlm keeldus päringust, sest see saadab ühe marsruudi jälgimise iga 10 sekundi tagant. Marsruudi jälgimise nupu ümber olev rõngas loendab, kuni järgmine on lubatud.
- **Marsruudi jälgimine aegub** — tee võib olla liiga pikk (ületab hüpete piiri) või edastussõlm on ummikus. Proovi suurendada hüpete piiri jaotises **Seaded → LoRa**.
- **Marsruudi kaarti ei saa näidata, sest algus- või sihtsõlmel pole asukohateavet** — tee jälgiti, kuid üks ots pole kunagi asukohta jaganud.
- **Asümmeetrilised teed** — marsruut A→B võib minna teist teed kui B→A. See on normaalne — raadio levi ei ole alati sümmeetriline.

### Naabriinfo

Naabriinfo moodul laseb igal sõlmel edastada loendi sõlmedest, mida ta saab **otse kuulda** (üks hüpe). Kui mitu sõlme jagavad oma naabriloendeid, saad kokku panna kogu kärgvõrgu topoloogia kaardi.

#### Naabriinfo lubamine

1. Ava **Seaded → Mooduli seadistus → Naabriinfo**.
2. Lülita moodul sisse.
3. Määra **Värskenduse intervall**. Rakendus võtab vastu, mida sisestad; püsivara kehtestab oma miinimumi ja lähtestab sellest madalama väärtuse.
4. Lülita sisse **Edasta LoRa kaudu**. Ilma selleta läheb naabriloend ainult MQTT-le ja sellesse rakendusse, mitte kunagi õhu kaudu.

Kui see on lubatud ja edastatakse LoRa kaudu, edastab sinu sõlm perioodiliselt oma naabriloendi. Teised naabriinfo lubanud sõlmed teevad sama.

#### Naabriandmete vaatamine

- Ava sõlme üksikasjade ekraan ja leia jaotisest **Telemeetria** **Naabriinfo**. Rida ilmub, kui rakendus on sellelt sõlmelt naabriloendi saanud või kui naabriinfo moodul on sinu ühendatud sõlmel sees. Selle päringunupp palub sõlmelt värsket loendit ja ilmub ainult siis, kui sinu ühendatud sõlmel on moodul sees, sest püsivara eemaldab naabriinfo sõlmelt, millel see on väljas. Selle logi nupp avab sõlme [naabriinfo logi](node-metrics#neighbor-info).
- Iga naabri kirjes on näidatud otse kuuldud sõlm ja selle signaali kvaliteet.
- Ühenda mitme sõlme naabriandmed, et mõista kogu kärgvõrgu topoloogiat.

> ℹ️ **Märkus:** Naabriinfo suurendab õhuaja kasutust, sest iga lubatud sõlm edastab perioodiliselt oma naabriloendi. Püsivara ei aktsepteeri selle jaoks intervalli, mis on lühem kui 14400 sekundit (4 tundi); tihedates kärgvõrkudes jäta see vaikimisi 21600 sekundile või suurenda veelgi.

### Sõlmede loend avastamise tööriistana

Sõlmede loendi filtreerimine ja sortimine teevad sellest eraldi avastamise tööriista.

#### Uute sõlmede leidmine

- Sorteeri **Viimati kuuldud** järgi, et näha viimati aktiivseid sõlmi üleval.
- Lülita sisse **Kaasa tundmatud**, et näha sõlmi, mis on kärgvõrku ilmunud, kuid pole veel kasutajateavet saatnud — need on sageli hiljuti sisse lülitatud sõlmed.

#### Ühenduvuse hindamine

- Sorteeri **Hüpete kaugus** järgi, et näha, millised sõlmed on otse kättesaadavad (0 hüpet) versus edastatud.
- Sorteeri **Kaugus** järgi, et leida lähedal asuvad sõlmed ja kontrollida, kas need on kättesaadavad.
- Kasuta **Välista MQTT**, et keskenduda LoRa kaudu kättesaadavatele sõlmedele (mitte interneti-silla kaudu).

#### Infrastruktuuri audit

- Lülita **Välista infrastruktuur** välja, et näha Router, Router Late ja Client Base sõlmi.
- Kontrolli nende signaali kvaliteeti ja viimati kuuldud aegu, et veenduda, kas sinu infrastruktuuri sõlmed on terved.

Vaata [Sõlmed](nodes) filtreerimise ja sortimise täielikke üksikasju.

## Näpunäiteid kärgvõrgu uurimiseks

- **Alusta marsruudi jälgimisega** — see annab kohe kasutatavat teavet konkreetse tee kohta.
- **Lülita naabriinfo sisse peamistel sõlmedel** — eriti routeritel, et luua pilt selgroost.
- **Vaata kaarti** — sõlmede asukohad [kaardil](map-and-waypoints) koos signaali andmetega aitavad mõista, miks mõned lingid on tugevad ja teised nõrgad.
- **Võrdle signaali aja jooksul** — kasuta [Signaalimõõtja](signal-meter) juhendit, et SNR- ja RSSI-väärtusi õigesti tõlgendada.

## Seotud teemad

- [Sõlmed](nodes) — sõlmede loend, mida need skaneeringud täidavad
- [Kaart ja teekonnapunktid](map-and-waypoints) — avastatud sõlmede asukohad kaardil
- [Signaalimõõtja](signal-meter) — tõlgenda skaneeringu teatatud SNR-i ja RSSI-d
- [Seaded — Moodulid ja admin](settings-module-admin) — seadista Mesh Beacon ja Naabriinfo moodulid
- [Sõnumid ja kanalid](messages-and-channels) — liitu leitud kärgvõrguga ja alusta suhtlust
