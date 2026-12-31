---
title: TAK integracija
parent: Naudotojo vadovas
nav_order: 10
last_updated: 2026-11-15
description: Interoperate with ATAK and WinTAK — CoT position sharing, TAK roles, and plugin setup.
aliases:
  - tak
  - atak
  - team-awareness-kit
---

# TAK integracija

MT_SW integruojasi su Team Awareness Kit (TAK) ekosistema, leisdama mesh mazgams sąveikauti su TAK programomis, tokiomis kaip ATAK ir WinTAK.

## Apžvalga

TAK modulis leidžia mesh mazgams:
- Bendrinti pozicijos duomenis TAK suderinamu CoT (Cursor on Target) formatu
- Rodytis kaip komandos nariai TAK žemėlapio rodiniuose
- Gauti TAK PLI (pozicijos vietos informacijos) žinutes

## Paruošimas

### Reikalavimai

- Įdiegta ATAK (Android Team Awareness Kit), iTAK ar WinTAK
- Jūsų mazgo **Įrenginio vaidmuo** (Įrenginio konfigūracija) nustatytas į **TAK** arba **TAK sekiklis** — tik tada TAK modulis apskritai atsiranda Modulių konfigūracijoje
- Mazge programinė įranga 2.8.0 ar naujesnė. Senesnė programinė įranga priima TAK konfigūracijos įrašą, bet jo niekada neišsaugo, todėl programa žemiau tos versijos paslepia TAK modulio įrašą, net kai vaidmuo nustatytas teisingai. Žr. [Programinės įrangos atnaujinimai](firmware)

> ⚠️ **Įspėjimas:** **senasis ATAK įskiepis** nebėra šio kelio dalis ir veikti negali. Jis jungėsi per tarpprocesinę AIDL sąsają,
> kuri buvo pašalinta programos 2.8.0 versijoje; mesh tarnyba veikia tik viduje. Neįdiekite jo. Sąveika vyksta per programos
> pačios vietinį TAK serverį ir Mesh į CoT keitiklį, aprašytus toliau esančiuose skyriuose, su įprasta ATAK tame pačiame
> telefone arba WinTAK tame pačiame kompiuteryje.

### Konfigūravimas

Eikite į **Nustatymai → Modulių konfigūracija → TAK (ATAK)**. Modulio nustatymai yra jūsų TAK tapatybė — čia nėra atskiro įjungimo jungiklio, nes TAK įjungia nustatymas **Įrenginio vaidmuo** Įrenginio konfigūracijoje. Jūsų mazgas transliuoja šią tapatybę, ji rodoma TAK žemėlapiuose.

| Nustatymas | Aprašymas | Numatytasis |
|---------|-------------|---------|
| Vaidmuo | Jūsų operacinis vaidmuo komandoje: Komandos narys, Komandos vadovas, Štabas, Snaiperis, Medikas, Priekinis stebėtojas, RTO arba K9 | Numatytasis (Komandos narys) |
| Komanda | Jūsų komandos spalva TAK žemėlapyje — viena iš 14 standartinių TAK komandos spalvų, pavyzdžiui, Mėlyna, Raudona, Ciano ar Žalia | Numatytasis (Ciano) |

Jūsų TAK šaukinys atskiro nustatymo neturi. Programinė įranga naudoja jūsų mazgo ilgą pavadinimą.

Komandų spalvos yra standartinės TAK komandų spalvos, todėl koordinuokitės su savo TAK komanda, kad komandų priskyrimai būtų vienodi.

### Vietinis TAK serveris

Programa taip pat gali paleisti **vietinį TAK serverį**, kad ATAK tame pačiame **telefone**, WinTAK tame pačiame kompiuteryje, kuriame veikia darbalaukio programa, arba ATAK/iTAK tame pačiame iPhone ar iPad galėtų prisijungti tiesiogiai, be nuotolinio TAK serverio. Serveris susieja tik su localhost (`127.0.0.1:8089`) ir naudoja TLS su abipusiu sertifikatų autentifikavimu (mTLS), todėl jo nepasiekia kiti tinklo įrenginiai.

Atverkite **Nustatymai → Išplėstiniai → TAK serveris**. Tai programos nustatymai, saugomi šiame telefone, todėl jie yra šalia **Programinės įrangos atnaujinimo** ir **Derinimo skydelio**, o ne po TAK modulio konfigūracija — todėl jiems nereikia nei TAK vaidmens, nei programinės įrangos 2.8.0. Android 17 ir naujesnėse versijose įjungus serverį, prašoma vietinio tinklo leidimo, kurio reikia lizdui atverti, ir pirma paaiškinama, kodėl, jei jį kartą atmetėte. Jei Android daugiau neklausia, programa serverį vėl išjungia ir siūlo atverti programos nustatymus:

![Vietinio TAK serverio nustatymai su įjungimo jungikliu ir eksporto parinktimi](../../assets/screenshots/tak_server_enabled.png)

- **Įjungti vietinį TAK serverį** — paleidžia mTLS serverį, veikiantį tik per loopback, prievade **8089**, ATAK prisijungimams iš to paties įrenginio. **Mesh į CoT keitiklis**, **TAK mesh kanalas**, **Eksportuoti** ir **Atnaujinti sertifikatus** rodomi tik tada, kai jis įjungtas.
- **Būsena** — po jungikliu: *Išjungta*, *Paleidžiamas TAK serveris*, *Klausoma 127.0.0.1:8089 — laukiama ATAK*, vietinių klientų prisijungimų skaičius, *TAK serveris neveikia* arba *Nepavyko paleisti TAK serverio. Išjunkite ir įjunkite, kad bandytumėte dar kartą.* Jei klientas atmetamas, nes jo sertifikatas nepriklauso šiai diegimo versijai, po būsena rodomas įspėjimas; eksportuokite duomenų paketą iš naujo ir importuokite jį ATAK.
- **Mesh į CoT keitiklis** — pagal numatymą išjungtas. Kai serveris veikia, jis sukuria CoT kontaktą kiekvienam mazgui jūsų mazgų duomenų bazėje, todėl įprasti mesh mazgai ATAK žemėlapyje rodomi kaip kontaktai. **Tai pakeitė senojo įskiepio mazgų matomumą** — be jo rodomi tik TAK vaidmens mazgai. Kai prijungtas mazgas veikia su programine įranga senesne nei 2.8.0 ir jungiklis įjungtas, po juo rodomas pranešimas, kad į ATAK perduodami tik vietos ir pokalbių žinutės.
- **TAK mesh kanalas** — pasirenka, kuriuo mesh kanalu siunčiamas išeinantis TAK srautas (numatytasis: pagrindinis kanalas, indeksas 0). Gaunamas TAK srautas priimamas iš bet kurio kanalo. Atitinka atitinkamą nustatymą iOS versijoje ir senajame ATAK įskiepyje.
- **Eksportuoti TAK duomenų paketą** — sukuria `.zip` duomenų paketą, kurį ATAK gali importuoti, kad prisijungtų prie šio serverio. Viršutinės juostos bendrinimo piktograma atlieka tą patį. Sertifikatai pakete yra unikalūs šiai diegimo versijai.
- **Atnaujinti sertifikatus** — po patvirtinimo išduoda naują serverio ir kliento tapatybę. Visi anksčiau eksportuoti paketai nustoja veikti, todėl eksportuokite juos iš naujo ir importuokite į ATAK.
## TAK vaidmenys

Mazgai, sukonfigūruoti su TAK susijusiais vaidmenimis, elgiasi kitaip nei standartiniai klientai:

| Vaidmuo | Aprašymas |
|------|-------------|
| **TAK** | Mazgui, susietam su ATAK įrenginiu. Išjungia daug įprastų transliacijų, kad būtų teikiama pirmenybė CoT paketų srautui. |
| **TAK sekiklis** | Automatiškai transliuoja TAK PLI pagal pozicijos nustatymuose nurodytą intervalą ir išjungia daug įprastų transliacijų. Tinka be priežiūros veikiantiems pozicijos signalams, pavyzdžiui, transporto priemonėms ir įrangai. |

> 💡 **Patarimas:** naudokite **TAK sekiklį** įrenginiams, kuriems reikia tik pranešti poziciją (pvz., mazgui, įmontuotam transporto priemonėje). Naudokite **TAK** įrenginiams, kuriuose naudotojai aktyviai dalyvauja TAK operacijose.

### CoT (Cursor on Target) formatas

TAK žinutės naudoja Cursor on Target XML formatą — karinį standartą situacijos suvokimo duomenims bendrinti. MT_SW, kai sujungia su TAK sistemomis, savo vidines protobuf žinutes konvertuoja į CoT formatą, todėl rankinis formato keitimas nereikalingas.

## Perdavimo formatas (V1 / V2)

MT_SW palaiko du TAK perdavimo formatus, kuriuos automatiškai parenka prijungto mazgo programinė įranga — rankinio nustatymo nereikia:

| Formatas | Suderinamumas | Savybės |
|--------|--------------|----------|
| V1 (senasis) | Programinė įranga 2.7.x ir senesnė | Paprastas protobuf kodavimas 72 prievade. Palaiko tik pozicijos bendrinimą (PLI) ir pokalbius (GeoChat) — figūros, žymekliai, maršrutai ir kiti tipizuoti CoT įvykiai atmetami |
| V2 (dabartinis) | Programinė įranga 2.8.0+ | Kompaktiškas, zstd suspaustas kodavimas 78 prievade. Prie viso, ką palaiko V1, prideda figūras, žymeklius, maršrutus, orlaivius, casevac, avarinius ir užduočių CoT tipus |

Mazgas vis dar perduoda senuosius V1 paketus iš senesnių mazgų, net kai pats veikia V2, todėl mišrios programinės įrangos mesh tinklai veikia toliau.

## Naudojimas su ATAK

Kai viskas sukonfigūruota:
- mesh mazgai ATAK žemėlapyje rodomi kaip žymekliai su šaukinio etiketėmis
- Pokalbių žinutės gali būti perduodamos tarp mesh ir TAK tinklų
- Pozicijos atnaujinimai keliauja abiem kryptimis tarp MT_SW ir TAK
- TAK sekiklių mazgai automatiškai transliuoja PLI — jų pozicijos rodomos ATAK žemėlapiuose be jokio ATAK pusės nustatymo
- Android sistemoje maršrutai, gauti iš mesh tinklo, taip pat išsaugomi kaip duomenų paketas (`.zip`) aplanke **Downloads**; importuokite jį ATAK, kad pridėtumėte maršrutą. Maršrutas, kurį siuntėjas turėjo sutrumpinti, išsaugomas pavadinime su „(incomplete)“, o maršrutas su tašku už galiojančių koordinačių ribų arba su daugiau nei 64 taškais neišsaugomas. Atnaujinimas to paties maršruto perrašo jo failą, o ne prideda kopiją. Po programos iš naujo įdiegimo pirmas to maršruto atnaujinimas išsaugo vieną kopiją su pervadinimu, o vėlesni atnaujinimai ją perrašo. Android 9 ir senesnėse versijose failas vietoj to įrašomas į programos aplanką `Android/data`. Darbalaukio programa maršrutų failų neišsaugo

> ℹ️ **Pastaba:** TAK integracija reikalauja konkrečių mazgų vaidmenų. Standartiniai klientų mazgai automatiškai nedalyvauja TAK operacijose — nors įjungus **Mesh į CoT keitiklį**, jie vis tiek rodomi ATAK žemėlapyje kaip kontaktai.

## Trikčių šalinimas

| Problema | Priežastis | Sprendimas |
|---------|-------------|---------|
| Mazgas nerodomas ATAK žemėlapyje | Neteisingas Įrenginio vaidmens nustatymas arba išjungtas Mesh į CoT keitiklis | Nustatykite mazgo **Įrenginio vaidmuo** į TAK arba TAK sekiklis. Kad įprasti (ne TAK vaidmens) mazgai atsirastų, taip pat įjunkite **Mesh į CoT keitiklį** skiltyje **Nustatymai → Išplėstiniai → TAK serveris** |
| Pozicijos atnaujinimai pasenę | Prarastas GPS nustatymas arba per ilgas intervalas | Patikrinkite GPS būseną; sumažinkite pozicijos transliacijos intervalą Pozicijos konfigūracijoje |
| ATAK rodo „atjungta“ | Vietinis TAK serveris išjungtas arba ATAK nukreiptas kitur | Patikrinkite, ar **Įjungti vietinį TAK serverį** įjungtas ir ar ATAK jungiasi prie `127.0.0.1:8089` — jei nesate tikri, importuokite eksportuotą duomenų paketą iš naujo |
| Figūros, žymekliai ar maršrutai nesiunčiami | Siunčiantis mazgas naudoja senąjį V1 (programinė įranga 2.7.x ar senesnė) | Atnaujinkite siunčiančiojo mazgo programinę įrangą iki 2.8.0+, kad būtų naudojamas V2 perdavimo formatas |
| CoT duomenys neteka | Kanalų neatitikimas | Visi TAK mazgai turi būti tame pačiame kanale su tinkamu šifravimu |

## Saugumo aspektai

> 🔒 **Privatumas:** TAK duomenys bendrina jūsų poziciją ir šaukinio informaciją. TAK modulis laikosi tokio paties
> kanalo šifravimo kaip kitos mesh žinutės — jautriose aplinkose naudokite kanalą su ne numatytuoju raktu.
>

## Susijusios temos

- [Nustatymai — Moduliai ir administravimas](settings-module-admin) — TAK modulio konfigūracija
- [Mazgai](nodes) — TAK ir TAK sekiklio vaidmenys mazgų sąraše
- [Žemėlapis ir taškai](map-and-waypoints) — mazgų pozicijos žemėlapyje
