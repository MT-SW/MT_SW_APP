---
title: Žemėlapis ir žymės
parent: Naudotojo vadovas
nav_order: 6
last_updated: 2026-12-22
description: View node positions on the map, create and share waypoints, manage map layers, Site Planner and signal surveys, and control position sharing and privacy.
aliases:
  - map
  - waypoints
  - gps
  - location
  - site-planner
  - signal-survey
  - map-layers
  - geojson
  - kml
---

# Žemėlapis ir žymės

Žemėlapio ekrane rodomos jūsų mesh tinklo mazgų geografinės pozicijos kartu su bendrinamomis žymėmis.

Žiniatinklio programoje žemėlapis, mazgų žemėlapiai, takai, maršruto žymėjimo žemėlapis ir aptikimo žemėlapis veikia MapLibre pagrindu, o [Vietos planuotojas](#vietos-planuotojas) ir [žemėlapio sluoksniai](#žemėlapio-sluoksniai) veikia ir čia. Importuoti failai ir padengimo įvertinimai išlieka tol, kol perkraunate arba uždarote naršyklės skirtuką, o `.kmz` failų importuoti negalima. Neprisijungus veikiantys žemėlapiai ir reljefo atsisiuntimai yra tik Android ir darbalaukio programose.

## Žemėlapio rodinys

Žemėlapyje rodoma:
- **Mazgų pozicijos** – spalvoti žymekliai kiekvienam mazgui, kuris praneša vietą
- **Žymės** – bendrinami įdomūs taškai
- **Jūsų pozicija** – jūsų dabartinė GPS vieta

### Mazgų žymekliai

Kiekvienas mazgas, kuris praneša poziciją, rodomas kaip **mazgo žetonas** su mazgo trumpuoju pavadinimu. Žetonas nudažytas pagal paties mazgo tapatybės spalvą (pastovią spalvą, gaunamą iš jo mazgo numerio) – tą patį žetoną naudoja mazgų sąrašas, todėl mazgas visur atrodo vienodai. Žymeklio spalva **nerodo** prisijungimo arba atsijungimo būsenos. Kai mazgo pozicija atnaujinama tiesiogiai, jo žymeklis trumpam pulsuoja. Palietus žetoną, atsiveria to mazgo duomenys.

### Žemėlapio valdymas

- **Didinimas** – suspauskite pirštais arba naudokite +/- mygtukus
- **Slinkimas** – tempkite, kad tyrinėtumėte
- **Centras** – palieskite vietos mygtuką, kad sektumėte savo poziciją
- **Mazgo palietimas** – palieskite mazgo žymeklį, kad pamatytumėte duomenis

Plaukiojanti įrankių juosta suteikia greitą prieigą prie kompaso, žemėlapio tipo ir sluoksnių rinkiklių, mazgų filtrų, Vietos planuotojo ir vietos sekimo. Palieskite kompasą, kad vėl orientuotumėte į šiaurę viršuje, arba palieskite vietos mygtuką, kad sektumėte savo dabartinę poziciją. Kol žemėlapis seka jus, kompaso mygtukas vietoj to įjungia ir išjungia krypties fiksavimą, todėl žemėlapis sukasi kartu su telefonu. **Google Play** versijose, kol rodomas tinklo sluoksnis, prie jų prisijungia atnaujinimo mygtukas; **FOSS** ir **Darbalaukio** versijose tinklo sluoksnį atnaujinkite iš jo paties eilutės sluoksnių lape.

![Žemėlapio plaukiojanti įrankių juosta su kompaso, filtro, atnaujinimo ir vietos valdikliais](../../assets/screenshots/map_controls_overlay.png)

### Žemėlapio filtravimas

Palieskite filtro mygtuką plaukiojančioje įrankių juostoje, kad atvertumėte **Filtruoti žemėlapį**. **Rodymas** valdo, kas piešiama: **Tik mėgstamiausi**, **Rodyti žymes**, **Rodyti tikslumo apskritimus** ir slankiklis, kuris paslepia mazgus, iš kurių seniai nebuvo girdėta. **Mazgų vaidmenys** – tai žetonas kiekvienam įrenginio vaidmeniui, o **Visi** rodo visus vaidmenis; pažymėtas žetonas reiškia, kad tas vaidmuo rodomas. **Mazgai** dar labiau susiaurina rinkinį su **Slėpti neprisijungusius mazgus**, **Rodyti tik tiesioginius mazgus**, **Tik pasirašyti**, **Tik šifruoti**, **Neįtraukti MQTT**, **Rodyti ignoruojamus mazgus** ir **Įtraukti nežinomus** – tomis pačiomis taisyklėmis kaip mazgų sąrašo [filtro jungikliai](nodes).

Taškas ant filtro mygtuko reiškia, kad bent vienas filtras slepia mazgus – patikrinkite jį prieš padarydami išvadą, kad mesh tinklas tylus. Išjungus **Rodyti žymes**, paslepiamos visos žymės, įskaitant jūsų pačių. **Rodyti ignoruojamus mazgus** prideda juos į žemėlapį, o ne rodo tik juos – skirtingai nei mazgų sąrašo **Rodyti tik ignoruojamus mazgus**.

## AR tinklo rodinys

Tinklo rodinys piešia mazgus ir žymes ant telefono kameros vaizdo, kiekvieną kryptimi ir aukštyje, kur jis yra, su atstumu ir jo pozicijos amžiumi. Jam reikia galinės kameros ir orientacijos jutiklio, todėl jis rodomas tik Android telefonuose, kuriuose yra abu, tiek Google Play, tiek FOSS versijose. Darbalaukyje jo nėra. Atsidarius jis pirmiausia paprašo leidimo naudoti kamerą, o paskui – vietos.

Palieskite tinklo rodinio mygtuką (**Atverti tinklo rodinį**) tarp žemėlapio mygtukų, šalia planuotojo, kad pamatytumėte visą tinklą. Rodinys pirmiausia atsidaro kaip **reljefo panorama**: horizontas visomis kryptimis, matomas iš vietos, kur stovi jūsų mazgas (jo pozicija ir aukštis), su ant jo pastatytais mazgais. Vietą keičiate mygtuku „Nuo“: jūsų mazgas (numatytasis), šis telefonas, bet kuris kitas mazgas su pozicija arba ranka įvesta pozicija. Antenos aukštis pagal numatytuosius nustatymus apskaičiuojamas iš mazgo aukščio („Nuo mazgo“), o rankiniu būdu gali būti nustatomas (2, 5, 10, 20, 30 m). Mazgai piešiami kaip žemėlapyje (spalvotas ženkliukas su trumpuoju pavadinimu), su **žaliu** kontūru, kai jie stovi virš kalagūbrio priekyje, ir **raudonu**, kai kalnagūbris juos slepia. Tempkite, kad pasuktumėte rodinį, pasirinkite reljefo intervalą (2, 5, 15, 25, 40, 80 arba 100 km; tik įkelia reljefą) ir atskirai „Mazgai iki“ (25, 50, 100, 200, 500 arba 1000 km; pagal numatytuosius 100 km; mazgai už reljefo intervalo vis tiek piešiami ir slepiami tik kalvų, esančių įkeltame reljefe, būtų). Palieskite mazgą, kad atvertumėte jo duomenis. „Parinktys“ nustato rodomų mazgų antenų aukštį, radijo horizonto koeficientą (4/3 arba 1 grynai geometriniam), matymo lauką (60°–360°) ir tik matomų mazgų bei vardų rodymą. „Parinktyse“ taip pat galite įjungti **Pastatus** (pagal numatytuosius išjungta): skaidrių linija pakeliama OpenStreetMap pastatais. Juos atsisiunčiate vieną kartą („Atsisiųsti pastatus“, aplink jūsų prijungtą įrenginį: visi pastatai iki 15 km, tik aukštieji – aštuoni aukštai arba 20 m ir daugiau – esant 25, 50 arba 100 km), ir jie nuskaitomi iš įrenginio, todėl panoramos atidarymas lieka greitas; „Ištrinti išsaugotus pastatus“ juos pašalina. Tai tik geometrija: mazgas matomas gali būti vis tiek už radijo zonos, ką nusprendžia planuotojo ryšio profilis. Reljefas gaunamas iš to paties šaltinio kaip planuotojo (reikia interneto), o metodas – iš MeshRF Horizon vaizdo (GPL-3.0). Viršuje esanti kameros piktograma perjungia į žemiau aprašytą kameros rodinį, o iš kameros grįžimas veda atgal į panoramą. Takas arba maršruto žymėjimas atsidaro tiesiai kameros rodinyje. Rodinys filtruojamas pagal tuos pačius **Filtruoti žemėlapį** nustatymus kaip žemėlapis. Mazgų sąrašo meniu (palaikyti) mazgo išsamaus puslapio, jo kompaso lapo, pozicijų žurnalo ir maršruto žymėjimo žemėlapio atveriamas taip pat rodinys. Atverus iš mazgo, rodomas tik tas mazgas ir takas arba maršrutas, iš kurio atėjote. Panorama sukasi kartu su telefonu (mygtukas **Kompasas**; palietus rodinį kompasas išjungiamas, kad galėtumėte žvalgytis ranka). Mygtukas **Perkelti** rodo tą patį žemėlapį kaip pagrindinis (pagrindinis sluoksnis, mastelis, mazgai spalvotais ženkliukais) su kryžiumi viduryje: perkelkite jį ir paleiskite, ir panorama perbraižoma iš naujos vietos, bet kurioje srityje (**Grįžti prie mano mazgo** atkuria numatytą vietą). Jungiklis **Tik mėgstamiausi** „Parinktyse“ rodo tik mėgstamus mazgus. Mazgams, kurie neperduoda tikslios pozicijos, rodomi **tikslumo apskritimai**: žemės apskritimas perkėlimo žemėlapyje, elipsė, atitinkanti neapibrėžtumo dydį, panoramoje; išjunkite juos „Parinktyse“. Intervalas, antenų aukščiai, radijo horizonto koeficientas ir mazgų intervalas įsimenami. Rodinys naudoja tas pačias spalvas kaip ir kita programa. „Parinktyse“ taip pat yra **Neprisijungus veikiantis reljefas**: mygtukas „Išsaugoti reljefą“ įrenginyje išsaugo reljefą aplink vietą, iš kurios žiūrite, kiekvienam intervalui iki pasirinkto „Kiek reljefo išsaugoti“ (2, 5, 15, 25, 40, 80 arba 100 km; pagal numatytuosius 100 km) (užima maždaug dešimt ar kelias dešimtis MB, dydis rodomas). Išsaugotas reljefas veikia be interneto, ir panorama bei ryšio planuotojas jį naudoja; „Ištrinti išsaugotą reljefą“ jį pašalina. Reljefo išvaizdą (sušvelnintus kalnagūbrius, slėnių rūką, uolų tekstūrą, miškus, šiltą žemos saulės šviesą) lemia nustatymas **Panoramos kokybė** skiltyje „Daugiau parinkčių“: _Automatinė_ (numatytoji: pradeda nuo geriausios ir pati žemėja, kai vaizdas trūkinėja), _Geriausia_, _Labai gera_ arba _Gera_ (lengva). Rankinis pasirinkimas išjungia automatinį režimą. Kalnagūbriai turi stiklinį gradientą su šviesiu kontūru; uolų ir miškų tekstūra (grūdėtumas ir tamsus miškas šlaituose) įjungiama atskirai nustatymu **Uolų ir miškų tekstūra** (pagal numatytuosius išjungta).

- **Palieskite** mazgą, kad atvertumėte jo išsamų puslapį, arba žymę, kad atvertumėte jos informaciją.
- **Palaikykite** mazgą arba žymę, kad ją surastumėte. Rodinys parodo, kiek pasukti ir pakreipti, telefonas spragteli artėjant, o pasiekus tikslą pulsuoja vieną kartą.
- Mazgas, kurio pozicijos neapibrėžtumas apima jūsų pačių vietą, neturi prasmingos krypties, todėl vietoj to patenka į radarą apačioje. Nukreipkite telefoną žemyn, kad padidintumėte radarą.
- Žymių geofences apibrėžtos kontūru, o rodinys praneša, kai esate viduje.
- [Signalo apklausos](#signalo-apklausa) sesijos, rodomos žemėlapyje, nudažomos ant žemės aplink jus tomis pačiomis spalvomis, iki maždaug 300 m. Kol apklausa įrašoma, rodinys tai nurodo įrašų skaičiumi, todėl galite eiti maršrutu ir stebėti, kaip užpildomas padengimas.

Kai jūsų telefono pozicija neturi aukščio, taikiniai rodomi lygiai su jumis ir rodinys praneša, kad kylis yra apytikslis. Jei nėra leidimo naudoti kamerą arba telefonas pernelyg karštas, rodinys tęsiasi kaip kompasas.

## Žymės

Žymės yra bendrinami įdomūs taškai, matomi visiems jūsų mesh tinkle.

### Žymės kūrimas

Jūsų mazgas turi būti prijungtas – žemėlapis ignoruoja palaikymą, kai jis neprijungtas, nes žymės išsaugojimas reiškia jos transliavimą.

1. Palaikykite žemėlapį norimoje vietoje.
2. Įveskite pavadinimą ir pasirenkamą aprašymą.
3. Pasirinkite žymei piktogramą / emodzi.
4. Palieskite **Siųsti**, kad bendrintumėte su mesh tinklu.

Žymės visada transliuojamos visam mesh tinklui pagrindiniame kanale. Skirtingai nei žinutė, žymės negalima nukreipti į vieną kanalą arba siųsti kaip tiesioginę žinutę.

### Žymės savybės

| Savybė | Aprašymas |
|----------|-------------|
| Pavadinimas | Trumpas identifikatorius (ne daugiau kaip 29 simboliai) |
| Aprašymas | Pasirenkamas ilgesnis aprašymas |
| Piktograma | Žemėlapio vaizdinis žymeklis emodzi |
| Užrakinta | Jei užrakinta, redaguoti arba ištrinti gali tik kūrėjas |
| Galiojimo pabaiga | Pasirenkama automatinio pašalinimo data ir laikas |
| Geofence | Pasirenkama įėjimo / išėjimo įspėjimo sritis – žr. [Žymių geofences](#žymių-geofences) |

### Žymės galiojimo pabaiga

Žymė išlieka, kol ją ištrinate, nebent žymių redaktoriuje įjungiate **Baigia galioti**. Jungiklis pradeda galiojimo pabaigą po aštuonių valandų; pakeiskite ją su **Data** ir **Laikas** rinkikliais. Kai tas laikas praeina, žymė pašalinama, o tai tinka laikinoms žymėms, pavyzdžiui, sąjūdžio taškams, pavojams ar susitikimo vietoms.

Pasibaigusios žymės automatiškai paslepiamos žemėlapyje, kad jos neužgožtų vaizdo. Galiojimo pabaigos skaičiavimas remiasi absoliučiu laiku, kurį pasirinkote, o ne trukme nuo to, kai žymė buvo sukurta ar gauta.

### Žymių geofences

Bet kuri žymė taip pat gali apibrėžti **geofence** – įspėjimo sritį – todėl jūs ar kiti gausite pranešimą, kai mazgas į ją įeina arba iš jos išeina:

1. Nustatykite **geofence spindulį** iš išankstinių nustatymų žetonų (arba **Išjungta**, kad išjungtumėte), arba palieskite **Nustatyti sritį žemėlapyje**, o tada žemėlapį vietoje, iki kurios turi siekti apskritimas aplink žymeklį (savo spindulys).
2. Kai sritis nustatyta, įjunkite **Pranešti apie įėjimą** ir (arba) **Pranešti apie išėjimą**.
3. Pasirinktinai įjunkite **Tik mėgstamiesiems**, kad įspėjimai būtų siunčiami tik jūsų mėgstamiems mazgams.

Kadangi žymės (ir jų geofences) transliuojamos visam mesh tinklui, pagal numatytuosius nustatymus įspėjamas tik **kūrėjas**. Jei kas nors kitas su jumis bendrina žymę su geofence, jos išsamus rodinys siūlo **Pranešti man apie kirtimus** pasirinkimą, kad galėtumėte gauti įėjimo ir išėjimo įspėjimus ir jai.

### Žymių tvarkymas

- Palieskite žymę, kad pamatytumėte jos pavadinimą, aprašymą ir geofence spindulį. **Google Play** versijose pirmas palietimas atveria žymeklio informacijos balionėlį – palieskite balionėlį, kad atvertumėte pačią žymę
- **Užrakintas žymes** mesh tinkle gali pakeisti tik mazgas, kuris jas užrakino
- Neužrakintas žymes gali redaguoti bet kuris mesh tinklo narys, kol esate prisijungę prie mazgo – išsaugojus žymė transliuojama iš naujo
- Patvirtinus trynimą pašalinama jūsų pačių kopija. Norėdami ją pašalinti ir iš visų kitų žemėlapių, trynimo lange pasirinkite **Ištrinti visiems**; šis langelis rodomas tik žymei, kurią galite keisti (neužrakintai arba jūsų užrakintai), ir tik kol esate prisijungę

## Žemėlapio sluoksniai

Palieskite žemėlapio sluoksnių piktogramą, kad atvertumėte **Tvarkyti žemėlapio sluoksnius**. Čia importuojami jūsų paties perdangos `.kml`, `.kmz` arba GeoJSON formatu, įskaitant KMZ žemės perdangas (pagal koordinates susietus vaizdus, pavyzdžiui, eksportuotus topografinius ar aerofotografinius plytelių vaizdus), kurios uždengia savo nurodytas ribas. Pridėkite vieną pasirinkdami failą su **Pridėti sluoksnį**, atverdami failą su MT_SW arba bendrindami jį į programą iš kitos programos. Failas, atvertas ar bendrintas šiuo būdu, atmetamas, jei jis didesnis nei 50 MB (GeoJSON – 10 MB). **Pridėti tinklo sluoksnį** vietoj to priima pavadinimą ir `https://` URL, nurodantį KML ar GeoJSON failą (`http://` veikia ir darbalaukyje, bet Android sistemoje tik `localhost`); tada tas sluoksnis turi savo atnaujinimo mygtuką lape. Lapas slenka kaip vienas puslapis, todėl sluoksnių sąrašas lieka pasiekiamas po ilgu atsisiųstų regionų sąrašu. **Google Play** versijose įrankių juostos atnaujinimo mygtukas vienu metu iš naujo gauna visus matomus tinklo sluoksnius.

Sluoksnio dydis ribojamas, kad būtų apsaugota atmintis: GeoJSON sluoksnis, didesnis nei 10 MB, ir KML arba KMZ, didesnis nei 50 MB, atmetami importuojant ir nepiešiami, o `.json` failas, kuris nėra GeoJSON, atmetamas. **Google Play** versijose sluoksnis, turintis daugiau detalių, nei žemėlapis gali nupiešti, nepiešiamas, o pranešime nurodomas sluoksnis.

Importuoti sluoksniai išvardijami su jungikliu kiekvienam rodyti / slėpti ir galimybe pašalinti. Kiekvienas sluoksnis – importuotas arba įtaisytas perdanga – turi savo nepermatomumo slankiklį, kol įjungtas, todėl perdangą galima išblukinti, o ne tik išjungti. Tai veikia **Google Play** versijoje, FOSS versijoje ir **Darbalaukyje**, kuris dalijasi ta pačia sluoksnių saugykla ir failų rinkikliu.

### Vietos planuotojas

**Vietos planuotojas** įvertina RF padengimą siųstuvui ir piešia jį žemėlapyje kaip spalvotą perdangą. Atverkite jį iš Vietos planuotojo mygtuko žemėlapio įrankių juostoje arba iš mazgo išsamaus puslapio su **Įvertinti padengimą** (rodoma tik mazgams su žinoma pozicija). Forma turi keturias dalis:

- **Vieta / siųstuvas**: pavadinimas, platuma ir ilguma, **TX galia (W)**, **Dažnis (MHz)**, **Antenos aukštis (m)** ir **Antenos stiprinimas (dBi)**. Žetonai, tokie kaip **Naudoti dabartinę mazgo vietą** ir **Naudoti žemėlapio centrą**, užpildo koordinates.
- **Imtuvas**: **Imtuvo jautrumas (dBm)** ir **Imtuvo aukštis (m)**.
- **Modeliavimo parinktys**: **Didžiausias nuotolis (km)**, nuo 1 iki 150.
- **Rodymas**: **Spalvų paletė**.

Palieskite **Įvertinti padengimą**, kad jį paleistumėte. Programa įvertinimą apskaičiuoja pati, naudodama ITU-R P.1812 sklidimo modelį per Mapterhorn reljefą, vienodai Google Play, FOSS, Darbalaukio ir žiniatinklio programose. Reljefas atsisiunčiamas pirmą kartą įvertinus sritį, todėl šiam žingsniui reikia interneto ryšio; jei nepavyksta, forma grįžta su pastaba patikrinti ryšį. Baigtas įvertinimas pridedamas prie **Tvarkyti žemėlapio sluoksnius** kaip padengimo įvertinimo sluoksnis, o žemėlapis į jį pereina.

### Signalo apklausa

Vietos planuotojas prognozuoja padengimą; **Signalo apklausa** jį matuoja. Įjunkite **Įrašyti** lapo apačioje, tada eikite ar važiuokite su savo įrenginiu. Kiekvienas paketas, kurį įrenginys girdi per LoRa, įrašomas su signalo stiprumu (RSSI ir SNR) ir jūsų telefono vieta tuo metu. Apklausa tik klauso: į mesh tinklą nieko nesiunčia.

![Signalo apklausos valdikliai, įrašantys sesiją, su spalvų legenda, šilumos žemėlapio jungikliu ir dviem sąrašuose esančiomis sesijomis](../../assets/screenshots/map_signal_survey.png)

Kiekvienas įjungimas **Įrašyti** pradeda naują sesiją, o išjungimas ją baigia. Sesija piešiama žemėlapyje, kol įrašoma: spalvoti kvadratai palei jūsų maršrutą, kiekvienas atstovauja geriausiam joje paimtam matavimui. Kvadratai gatvės lygyje yra maždaug 50 m pločio ir didėja, kai tolinate, todėl apklausa išlieka matoma miesto mastu.

- **Spalvos** įvertina kvadrato geriausią SNR pagal modemo nustatymą, kuriuo sesija įrašyta, – tą patį vertinimą naudoja signalo matuoklis: žalia – gera, geltona – patenkinama, oranžinė – bloga, o raudona – per silpna, kad į ją būtų galima remtis. Žr. [Kaip veikia signalo matuoklis](signal-meter).
- **Palieskite kvadratą**, kad pamatytumėte jo SNR ir RSSI, kiek matavimų jame yra, kiek mazgų ten buvo girdėta ir kada gautas paskutinis. Linijos eina nuo kvadrato iki kiekvieno ten tiesiogiai girdėto mazgo, nudažytos to mazgo signalo spalva, todėl matote, kuris mazgas padengia kurią gatvę. Linija baigiasi ten, kur mazgas praneša savo poziciją, su tiksluma, kokia ji bendrinama; mazgas, kuris nebendrina pozicijos, linijos negauna.
- **Rodyti kaip šilumos žemėlapį** pakeičia kvadratus švelniu švytėjimu tomis pačiomis spalvomis. Kiekviena spalva švyti ten, kur maršrutas ėjo per to įvertinimo kvadratus, todėl vieta, kurioje stovėjote ilgai, nešviečia ryškiau nei ta, pro kurią tik pravažiavote. Kol rodomas šilumos žemėlapis, kvadratų paspausti negalima.
- **[AR tinklo rodinyje](#ar-tinklo-rodinys)** matomos sesijos nudažomos ant žemės aplink jus.
- **Sesijos** išvardytos po jungikliu, naujausios pirmos. Akis parodo arba paslepia sesiją žemėlapyje, atsisiuntimo mygtukas eksportuoja jos matavimus kaip CSV į pasirinktą failą, o šiukšliadėžė ją ištrina.

Įrašymas išjungtas, kol jo neįjungiate, ir lieka įjungtas, kol jo neišjungiate arba kol programa neišsijungia, todėl vietą ji naudoja, kol programa veikia fone. Matavimai saugomi pagal įrenginį. Jie lieka jūsų įrenginyje, nebent juos eksportuojate, ir įtraukiami į duomenų bazės atsarginę kopiją. Matavimas įrašomas ten, kur yra įrenginys: pagal paties įrenginio GPS, kol jo paskutinis nustatymas yra senesnis nei 15 sekundžių, kitaip pagal jūsų telefono nustatymą, jei jis yra senesnis nei 15 sekundžių ir tikslus iki 50 m arba visai nepraneša tikslumo. Įrenginys su fiksuota pozicija arba GPS, kuris praneša, kad stovi vietoje, įrašomas toje pozicijoje. Įrenginiui, prijungtam per tinklą, telefono vieta naudojama tik tada, kai pats įrenginys nepraneša savo pozicijos, nes jis gali būti kitoje vietoje. Kai nėra nei vieno, nieko neįrašoma; eilutė po **Įrašyti** nurodo, kas trūksta, su mygtuku suteikti prieigą arba atverti vietos nustatymus. Įrašymas taip pat sustabdomas, kol nėra prijungto įrenginio, ir pirmas 15 sekundžių po prisijungimo. Signalo apklausa veikia Android, iPhone/iPad ir darbalaukyje. Kompiuteris neturi savo vietos, todėl naudoja tik prijungto įrenginio GPS poziciją; kol įrenginys jos nepraneša, eilutė po **Įrašyti** nurodo, kad laukiama.

## Pozicijos bendrinimas

### Pozicijos bendrinimo įjungimas

Jūsų mazgas bendrina savo GPS poziciją pagal:
- **Transliavimo intervalas** – bendrinti poziciją pagal fiksuotą laikmatį
- **Išmanioji pozicija** – bendrinti tik tada, kai nuvažiavote pakankamai toli; **Mažiausias intervalas** nustato trumpiausią tarpą tarp transliacijų, o **Mažiausias atstumas** – kiek turite nuvažiuoti
- **Fiksuota pozicija** – skelbti platumą, ilgumą ir aukštį, kuriuos įvedate ranka, o ne GPS rodmenis
- **GPS režimas** – **Įjungta**, **Išjungta** arba **Nėra šioje įrangoje**; siūloma tik tada, kai **Fiksuota pozicija** išjungta

Pozicijos elgseną konfigūruokite **Nustatymai → Įrenginio konfigūracija → Pozicija**; išsaugojus ją, mazgas paleidžiamas iš naujo. Be ryšio ekranas atsidaro tik skaitymui, su raginimu prisijungti prieš ką nors keičiant. Pilną laukų sąrašą rasite [Nustatymai — įrenginys ir naudotojas](settings-radio-user).

### Privatumo aspektai

> 🔒 **Privatumas:** Pozicijos duomenys transliuojami visiems jūsų kanalo mazgams. Jei nenorite, kad jūsų vieta būtų bendrinama, nustatykite **GPS režimas** į **Išjungta** arba naudokite **Fiksuotą poziciją** kitur. Norėdami toliau bendrinti poziciją nenurodydami tikslios vietos, redaguokite kanalą **Nustatymai → Kanalai**, išjunkite **Tiksli vieta** ir nustatykite slankiklį po ja – tada kanalas skelbia apytikslę sritį, rodomą kaip ± atstumas, o ne tikslų tašką. Kanalas, kuris nėra saugiai šifruotas (vieno baito raktas, numatytasis raktas arba jokio rakto pagrindiniame kanale arba antriniame kanale, kurio pagrindinis yra vienas iš šių), negali perduoti tikslios vietos: jungiklis išjungtas su užrašu „Nepasiekiama kanale, kuris nėra saugiai šifruotas“, o slankiklis sustoja ties 15 bitų.

## Žemėlapio šaltiniai

Kiekviena versija siūlo bazinio žemėlapio rinkiklį iš žemėlapio įrankių juostos. **Google Play** versijos
atsidaro su Google savo žemėlapio tipais; **FOSS** ir **Darbalaukio** versijos atsidaro su MapLibre vektorinėmis
temomis. Toliau bazinio žemėlapio rinkiklyje visos trys siūlo tuos pačius rastrinius bazinius žemėlapius:

| Bazinis žemėlapis | Pastabos |
| --- | --- |
| Įprastas / Palydovinis / Reljefas / Hibridinis | Tik Google Play – Google savo žemėlapio tipai |
| Liberty | Numatytasis FOSS ir Darbalaukyje. Vektorinis gatvių žemėlapis |
| Positron | Tik FOSS ir Darbalaukyje. Mažo kontrasto vektorinis žemėlapis; per jį mazgų žymekliai lieka įskaitomi |
| Dark | Tik FOSS ir Darbalaukyje. Vektorinis žemėlapis, tinkantis tamsioms temoms |
| OpenStreetMap | Klasikinės rastrinės gatvių plytelės |
| OpenTopoMap | Rastrinis topografinis |
| USGS Topo / USGS Imagery | Tik JAV |
| Esri Topo / Esri Imagery | Topografiniai ir palydoviniai vaizdai |

Perdangas galima įjungti virš bet kurio bazinio žemėlapio iš sluoksnių lapo:

- **Oro radaras** – NOAA NEXRAD atspindžio duomenys (JAV)
- **Šešėliuotas reljefas** – reljefas iš internetinio plytelių šaltinio, tik **FOSS** ir **Darbalaukyje**; Google
  Play šešėliuotą reljefą piešia iš atsisiųsto neprisijungus veikiančio reljefo. Naudinga suprasti, kodėl ryšys
  nepavyksta, nes LoRa nuotolį riboja reljefas

### Savo plytelių šaltinio pridėjimas

Bet kuris XYZ plytelių galutinis taškas gali būti pridėtas kaip bazinis žemėlapis, visose versijose ir darbalaukyje. Atverkite
**Tvarkyti pasirinktinius plytelių šaltinius** bazinio žemėlapio rinkiklio apačioje ir įklijuokite URL šabloną su `{z}`,
`{x}` ir `{y}` – ir `{s}`, jei teikėjas naudoja besisukančius subdomenus. Pavyzdžiui, nacionalinė kartografijos tarnyba:

```text
https://wmts.geo.admin.ch/1.0.0/ch.swisstopo.pixelkarte-farbe/default/current/3857/{z}/{x}/{y}.jpeg
```

**Android** sistemoje šablonas turi naudoti `https://`; paprastas `http://` veikia tik `localhost`.

Plytelės saugomos diske, todėl slenkant nebeatsisiunčiama tai, ką ką tik žiūrėjote.

**Android** sistemoje ta pati ekrano dalis taip pat importuoja vietinį `.mbtiles` archyvą, skirtą visiškai neprisijungus naudoti.

**FOSS** versijose pirmiausia pasirinkite vektorinį bazinį žemėlapį – Liberty, Positron arba Dark – nes atsisiuntimas
apibrėžtas pagal vektorinį stilių, o **Pradėti atsisiuntimą** rastriniame išjungtas. Sufokusuokite norimą sritį ekrane,
tada sluoksnių lapo skiltyje **Talpyklos tvarkyklė** paspauskite **Pradėti atsisiuntimą**: tai sukuria pristabdytą paketą,
apimantį dabartinį mastelį ir dar du lygius giliau. Paketo eilutėje paspauskite paleidimo mygtuką, kad atsisiųstumėte.
Kol atidaroma neprisijungus veikianti duomenų bazė, skiltyje rodoma eigos juosta. Jei jos atidaryti nepavyksta,
skiltyje rašoma **Neprisijungus veikiantys žemėlapiai šiame įrenginyje nepasiekiami** ir **Pradėti atsisiuntimą** lieka
išjungtas. Jei srities išsaugoti nepavyksta, skiltyje rašoma **Šios srities nepavyko išsaugoti neprisijungus naudoti**.

**Google Play** versijoje sluoksnių lapo skiltis **Neprisijungusio režimo tvarkyklė** vietoj to atsisiunčia savo neprisijungus veikiančius
regionus – vandenį, kelius ir administracines ribas, išgautus iš vieša Protomaps bazinio žemėlapio duomenų rinkinio ir piešiamus
tiesiogiai kaip žemėlapio formos, o ne rastrinės plytelės. Sufokusuokite norimą sritį, paspauskite **Pradėti atsisiuntimą** ir, kai jis
baigiasi, įjunkite **Rodyti žemėlapyje**, kad jį nupieštumėte. Jungiklis pagal numatytuosius nustatymus išjungtas, todėl atsisiuntimas niekada
nepridengia tiesioginio žemėlapio be jūsų leidimo. Be tinklo jis taip pat įvardija matomas vietoves ir vandens telkinius. **Darbalaukyje**
neprisijungus veikiančių bazinių žemėlapių atsisiuntimų nėra, nors toliau aprašytas neprisijungus veikiantis reljefas ten veikia.

### Neprisijungus veikiantis reljefas

Šešėliuotą reljefą ir aukščio horizontales taip pat galima atsisiųsti naudoti neprisijungus, todėl atsisiųsta sritis vis tiek rodo,
kodėl ryšys nepavyksta, kai nėra tinklo. Reljefo duomenis teikia Mapterhorn, o žemėlapyje nurodomas jo autorius. **Google Play**
versijoje kiekvienas atsisiųstas regionas **Neprisijungusio režimo tvarkyklės** sąraše turi mygtuką **Atsisiųsti reljefą**. Reljefas
priklauso tam regionui ir naudoja tą pačią saugyklos ribą, o per didelė sritis reljefui prašo priartinti arba pasirinkti mažesnį
regioną. Atsisiuntus reljefą, mygtukas virsta jungikliais **Šešėliuotas reljefas** ir **Horizontalės**, abu išjungti, kol juos įjungsite.
Šešėliuotas reljefas piešiamas visu stiprumu vienu mastelio lygiu giliau nei giliausias tai vietai atsisiųstas reljefas, iki
pusės stiprumo nukrenta dviem lygiais giliau ir dingsta trečiame; horizontalės ir toliau piešiamos. **Google Play** versijoje įjungus
**Šešėliuotas reljefas** taip pat siūloma **Šešeliuoti slėnius**, pagal numatytuosius išjungta, kuris paryškina slėnius ir tarpeklius
pagal tai, kiek dangaus jie mato, nepriklausomai nuo to, į kurią pusę jie nukreipti šviesos atžvilgiu. **FOSS** ir **Darbalaukio**
versijose sluoksnių lape yra atskira skiltis **Neprisijungus veikiantis reljefas**: sufokusuokite sritį, paspauskite
**Pradėti atsisiuntimą**, ir nuo to laiko šešėliuotas reljefas bei horizontalės piešiamos automatiškai, kai atsisiųsta sritis matoma ekrane.

### Veikimas neprisijungus

Ekrane virš žemėlapio rodoma piliulė **Neprisijungus – rodomi talpykloje saugomi žemėlapio duomenys**, kai įrenginys
neturi tinklo ryšio. **Google Play** versijose, jei importavote vietinį `.mbtiles` archyvą, žemėlapis į jį
persijungia automatiškai tą akimirką, kai tinklas nutrūksta – jokio jungiklio prisiminti nereikia – ir persijungia
atgal, kai vėl prisijungiate, jei tuo tarpu nepasirinkote kito bazinio žemėlapio. **FOSS** versijose atsisiųsta
neprisijungus veikianti sritis atvaizduojama savaime; piliulė ten tik informacinė. **Darbalaukis** atsisiunčia
neprisijungus veikiantį reljefą, bet ne bazinių žemėlapių paketus, todėl piliulė ten taip pat tik informacinė.

## Susijusios temos

- [Mazgai](nodes) – peržiūrėkite ir filtruokite savo mazgų sąrašą
- [Mazgų metrikos](node-metrics) – signalo kokybė ir pozicijos istorija atskiriems mazgams
- [Vietinis Mesh aptikimas](discovery) – maršruto žymėjimas ir kaimyno informacija mesh topologijai suprasti
- [Vienetai ir vietovė](units-and-locale) – atstumų ir koordinačių rodymo formatai

## Sklidimo sluoksnis

Žemėlapio sluoksnių nustatymuose yra skiltis **Sklidimas (orų prognozė)**: spalvotas sluoksnis rodo, kur oras išplečia jūsų įrenginio dažnių juostos nuotolį. Yra pasirinkimas, kokio tipo, permatomumo slankiklis, valandos slankiklis (24 valandų prognozė) ir automatinis atnaujinimas. Aprašymas: [MT_SW funkcijos](mt-sw-features). Duomenys: Open-Meteo.com (CC BY 4.0). Prognozė atsisiunčiama **sritims**: galite pridėti kelias (iki 8), mažesnes, didesnes, smulkesnio ar stambesnio detalumo (**Pridėti sritį šiam vaizdui**, su detalumo pasirinkimu: įprastas, detalus, labai detalus). Sritys gali persidengti; kur jos persidengia, viršuje piešiama ta, kurios tinklelis smulkesnis. Kiekvieną sritį galima pavadinti (vardo laukas pridedant; nepavadintos vadinasi „Sritis 1, 2…“), o kelioms sritims žemėlapyje piešiami jų kontūrai. Kiekviena sritis pašalinama atskirai savo šiukšliadėžės mygtuku, o **Atnaujinti visas sritis** atsisiunčia visas iš karto, kiekvieną savo ribose. Sritys išsaugomos įrenginyje; automatinis atnaujinimas atnaujina jas visas kartu, kai seniausia prognozė yra kelių valandų senumo.
