---
title: Žinutės ir kanalai
parent: Naudotojo vadovas
nav_order: 3
last_updated: 2026-12-30
description: Send and receive messages, manage channels, configure encryption, search conversations, and use quick chat, reactions, and message actions.
aliases:
  - channels
  - direct-messages
  - messaging
  - conversations
---

# Žinutės ir kanalai

MT_SW palaiko du bendravimo režimus: **kanalų transliacijas** ir **tiesiogines žinutes**.

## Kanalai

Kanalai yra bendros bendravimo grupės. Visi mazgai, sukonfigūruoti su tuo pačiu kanalo raktu, gali skaityti ir siųsti žinutes tame kanale.

### Numatytasis kanalas

Kiekvienas mesh mazgas turi numatytąjį **LongFast** kanalą. Jis šifruojamas gerai žinomu numatytuoju raktu, todėl jį gali skaityti bet kas tame pačiame nustatyme.

### Kanalo saugumas

Kiekvienas kanalas turi spynos piktogramą, rodančią, kaip gerai jis apsaugotas. Palieskite piktogramą, kad pamatytumėte tą patį paaiškinimą programoje.

| Piktograma | Ką reiškia |
|------|---------------|
| Žalia uždara spyna | Kanalas saugiai šifruojamas, naudojamas 128 bitų arba 256 bitų AES raktas. |
| Geltona atvira spyna | Kanalas nesaugiai šifruojamas – jis visai nenaudoja rakto arba naudoja gerai žinomą vieno baito raktą – ir jis neperduoda tikslios vietos. |
| Raudona atvira spyna | Nesaugiai šifruojamas, ir kanalas perduoda tikslios vietos duomenis. |
| Raudona atvira spyna su įspėjimo ženkleliu | Nesaugiai šifruojamas, perduoda tikslios vietos duomenis ir tuos duomenis per MQTT siunčia į internetą. |

Vien rakto ilgis piktogramos nekeičia: 128 bitų ir 256 bitų raktas abu rodo žalią spyną.

> 🔒 **Saugumas:** Privatiems pokalbiams visada sukonfigūruokite unikalų PSK. Numatytasis kanalas tyčia atviras, kad nauji naudotojai galėtų atrasti mesh tinklą, tačiau bet kam, kas yra jautru, sukurkite atskirą šifruotą kanalą.

### Kanalo pridėjimas

1. Prisijunkite prie savo mazgo. Eilutė **Kanalai** lieka pilkinta, kol programa neprisijungusi – žr. [Ryšiai](connections).
2. Eikite į **Nustatymai**, tada palieskite **Kanalai** skiltyje **Konfigūracija**.
3. Palieskite mygtuką **+**, kad pridėtumėte kanalą. Redaktorius atsidaro su nauju įrašu.
4. Nustatykite kanalo pavadinimą ir **PSK**, o taip pat pasirinkite, ar kanalas naudoja MQTT siuntimą į internetą ir gavimą iš jo. Pavadinus naują kanalą, programa jums sugeneruoja naują 256 bitų raktą; atnaujinimo piktograma šalia **PSK** sugeneruoja dar vieną.
5. Palieskite **Išsaugoti**, kad uždarytumėte redaktorių. Pakeitimas kol kas yra tik jūsų telefone.
6. Palieskite **Siųsti** kanalų sąrašo apačioje, kad įrašytumėte pakeitimus į mazgą. **Atšaukti** arba išėjimas iš ekrano nepalietus **Siųsti** pakeitimus atmeta.
7. Neprivaloma: bendrinkite kanalus su žmonėmis, kuriems reikia prieigos – žr. [Kanalų bendrinimas ir importavimas](#kanalų-bendrinimas-ir-importavimas).

Palietus esamą kanalą atsidaro tas pats redaktorius, kuriame galite pakeisti pavadinimą, PSK, MQTT siuntimą ir gavimą bei pozicijos tikslumą. Kanale, kuris nesaugiai šifruojamas, **Tiksli vieta** išjungta, o tikslumo slankiklis sustoja ties 15 bitų. Nuo 2.7.13 programinės įrangos redaktoriuje taip pat yra **Nutildyti įrenginyje** – tiek savo mazgui, tiek nuotoliniam administravimui. Tai nutildo kanalo signalinį garsą, LED ir ekrano įspėjimus įrenginyje bei jo pranešimus visose prie jo prijungtose programose, išskyrus kritinį signalą ar žinutę, kurioje jus paminėjo. Žinutė su varpelio simboliu vis tiek įjungia įrenginio varpelio įspėjimus, jei jie įjungti. Skirtuke **Žinutės** toks kanalas rodo nutildymo piktogramą, o jo langas **Nutildyti pranešimus** sako, kad jis nutildytas įrenginyje. Bendrinamas kanalo kodas nutildymo niekada neperduoda, o importavimas palieka nutildymus, kuriuos programa paskutinį kartą nuskaitė iš jūsų mazgo. Kiekvienas šio ekrano pakeitimas – pridėjimas, redagavimas, trynimas ar kanalo perkėlimas į naują eilę – laukia **Siųsti** tuo pačiu būdu.

### Kanalų bendrinimas ir importavimas

Ekrane **Kanalai** palieskite **Bendrinti kanalus**, kad būtų parodytas QR kodas ir nuoroda į jūsų mazgo kanalus. Android sistemoje nuorodos bendrinimas prideda ir QR kodą kaip paveikslėlį. Darbalaukyje **Išsaugoti QR kodą** išsaugo kodą kaip PNG, kaip ir naršyklėje, kuri negali bendrinti teksto. Prieš duodami kodą, pasirinkite, ką jis padarys kito žmogaus mazge:

- **Pakeisti** perrašo visus kanalus jų mazge jūsų kanalais ir pritaiko jūsų LoRa nustatymus.
- **Pridėti** palieka jų kanalus ir LoRa nustatymus ir prideda jūsų kanalus prie jų.

Android telefone su Bluetooth tame lange **Spausdinti etiketę** atspausdina kodą kaip kanalo etiketę ant Niimbot D110 arba B1 etikečių spausdintuvo – tiesiog kaip [kontaktas spausdinamas kaip vardo ženklelis](nodes#vardo-lipduko-spausdinimas). Etiketėje nurodomas pirmasis kanalas, jo regionas ir nustatymas bei tai, ar nuskaitymas prideda kanalus, ar juos pakeičia. Kanalų rinkinys, kurio QR kodas etiketėje būtų per tankus nuskaityti, neatspausdinamas; norėdami atspausdinti, bendrinkite mažiau kanalų.

Norėdami priimti kito žmogaus kanalus, naudokite importavimo mygtuką tame pačiame ekrane: **Nuskaityti bendrinamų kanalų QR kodą**, **Įvesti bendrinamų kanalų URL** arba, telefone su NFC, **Nuskaityti bendrinamus kanalus NFC**. Langas **Importuoti kanalus** išvardija gaunamus kanalus. Kodas, sukurtas su **Pakeisti**, atsidaro su pažymėtu **Pakeisti**, kodas, sukurtas su **Pridėti**, siūlo tik **Pridėti**, o **Pakeisti** ir **Pridėti** valdiklis tik parenka režimą: jūsų mazge nieko nepasikeičia, kol nepalietę **Pakeisti kanalus** arba **Pridėti kanalus**. Kanalas, kuris perduoda žinutes į MQTT arba iš jo arba bendrina jūsų vietą, tai nurodo savo eilutėje.

- **Pakeisti** pašalina kanalus jūsų mazge, tada išvardija kiekvieną LoRa nustatymą, kuris pasikeis. Siuntimo ir gavimo pakeitimai, pavyzdžiui, perdavimo išjungimas, pirmi eina savo grupėje.
- **Pridėti** palieka jūsų mazgo kanalus ir LoRa nustatymus, leidžia pažymėti norimus gaunamus kanalus ir rodo, kiek kanalų vietų užimta. Jei pasirinkimas netelpa, eilutė nurodo, kiek naujų kanalų reikia nužymėti. Tik kai jūsų mazgas pilnas, galite nužymėti jau jame esantį kanalą, kad atlaisvintumėte vietos, o tada raudona eilutė nurodo, kiek jūsų kanalų bus pašalinta. Gaunamas kanalas, turintis tokį patį pavadinimą kaip vienas iš jūsų, bet kitokį raktą, pažymimas savo eilutėje.

Pavadinimas, **Atšaukti** ir patvirtinimo mygtukai lieka matomi slenkant sąrašą. Jei importavimas nepavyksta, pavyzdžiui, dėl to, kad mazgas atsijungė, pranešime tai sakoma ir rodomas mygtukas **Bandyti dar kartą**. Kol programa nenuskaitė jūsų mazgo kanalų, langas tai nurodo, ir nė vienas patvirtinimo mygtukas nepaspaudžiamas.

Kanalo nuoroda, bendrinama į MT_SW iš kitos programos, sava verte atveria tą patį langą **Importuoti kanalus**. Bet koks kitas bendrinamas tekstas atsidaro kaip žinutė, kurią galima išsiųsti.

### Archyvuoti kanalai

Pokalbis priklauso kanalui, kuriame jis vyko, o ne lizdui, kurį tas kanalas užėmė. Kai kanalas palieka jūsų mazgą – nuskaitote kitą kanalo QR kodą, pakeičiate kanalo raktą arba perjungiate modemo nustatymą – jo pokalbis yra **archyvuojamas**, o ne ištrinamas ar sujungiamas su tuo, kas užima lizdą.

Archyvuotas pokalbis:

- lieka sąraše **Kanalai** su tuo pavadinimu, kurį kanalas turėjo, žemiau kanalų jūsų mazge, pažymėtas istorijos piktograma;
- išsaugo visą žinučių istoriją, ieškoma kaip įprastai;
- yra tik skaitomas – negalite siųsti, atsakyti ar reaguoti, nes kanalo nebėra mazge, kuriuo galima siųsti, ir jis nesiūlomas kaip bendrinimo tikslas;
- automatiškai grįžta, jei vėl pridedate tą patį kanalą, ir jo žinutės grąžinamos į gyvą lizdą.

Modemo nustatymo keitimas taip pat archyvuoja kanalą: nustatymas yra numatytojo kanalo tapatybės dalis, todėl **LongFast** ir **MediumFast** yra skirtingi kanalai, nors nei pavadinimas, nei raktas nepasikeitė. Keičiant vien regioną, nieko neachyvuojama.

Norėdami visam laikui pašalinti archyvuotą pokalbį, braukite jį kairėn pokalbių sąraše arba palaikykite ir ištrinkite jį iš veiksmų juostos.

## Tiesioginės žinutės

Tiesioginės žinutės (DM) siunčiamos vienam konkrečiam mazgui. Kai abu mazgai turi vienas kito viešuosius raktus, jūsų mazgas žinutę užšifruoja kito mazgo viešuoju raktu, todėl jos negali perskaityti niekas kitas mesh tinkle – net mazgai, kurie naudoja jūsų kanalą. Licencijuotas (mėgėjų) mazgas niekada nešifruoja: jo tiesioginės žinutės išeina neužšifruotos ir jas gali perskaityti kiekvienas diapazone, o tokias žinutes priima tik licencijuotas mazgas.

Jei jūsų mazgas nėra licencijuotas, prieš siųsdamas tiesioginę žinutę, jis jau turi turėti kito mazgo viešąjį raktą. Raktai keliauja mazgo informacijoje, kurią mazgai periodiškai transliuoja, todėl raktas paprastai ateina pats, kai jau girdėjote tą mazgą. Kol jis neatėjo, mazgas, turintis savo raktų porą – numatytąją –, atsisako siųsti, o ne grįžta prie kanalo šifravimo, ir žinutė rodo **Gavėjo raktas nepasiekiamas**.

Pokalbis su viešuoju raktu savo viršutinėje juostoje turi šifravimo piktogramą. Žalia uždara spyna reiškia, kad tiesioginę žinutę saugo viešojo rakto šifravimas; raudonas perbrauktas raktas reiškia, kad mazgo viešasis raktas pasikeitė ir nebeatitinka to, ką jūsų mazgas įsiminė. Palieskite piktogramą, kad pamatytumėte išsamią informaciją. Ši piktograma rodo pokalbio šifravimą, todėl spynos rodomos kiekvienoje programinės įrangos versijoje, o ne pasirašytus ar patikrintus ženklelius iš mazgų sąrašo. Atsakymas, atkeliavęs užšifruotas kanalo raktu, o ne viešuoju raktu, lieka tame pačiame pokalbyje ir šalia jo signalo duomenų rodo geltoną atvirą spyną; bet kas su tuo kanalo raktu gali jį perskaityti. Norėdami pamatyti išsamią informaciją, palaikykite žinutę.

### Tiesiogines žinutės siuntimas

1. Atidarykite skirtuką **Žinutės** ir pasirinkite pokalbį arba palaikykite mazgą mazgų sąraše ir pasirinkite **Žinutė**.
2. Įveskite žinutę ir palieskite **Siųsti**.

Su fizine klaviatūra Enter išsiunčia žinutę, o Shift+Enter pradeda naują eilutę. Ekrano klaviatūros Enter visada pradeda naują eilutę.

### Pokalbių sąrašo tvarkymas

Skirtuke **Žinutės** išvardyti jūsų pokalbiai. Kiekvienoje eilutėje
matote, ko jums reikia vienu žvilgsniu, ir galite veikti tiesiogiai:

- **Neišsiųsti juodraščiai išlieka.** Rašykite pokalbyje ir išeikite neišsiuntę,
  tekstas vis dar bus, kai grįšite. Eilutėje jis rodomas kaip `Juodraštis: …` vietoj
  paskutinės žinutės – neišsiųstas juodraštis yra tai, ko eilutė laukia *iš jūsų*.
- **Neskaitytų žinučių ženklelis.** Skaičius eilutėje stovi tol, kol atidarote pokalbį.
- **Braukite dešinėn, kad nutildytumėte** (dar kartą braukite, kad įjungtumėte garsą) ir
  **braukite kairėn, kad ištrintumėte**. Braukimas nutildo tol, kol įjungiate garsą. Trynimas pirmiausia klausia; nutildymas
  rodo pranešimą su **Anuliuoti**. Šie nutildymai yra paties telefono; kanalas, nutildytas įrenginyje,
  lieka nutildytas, kol neišjungiate **Nutildyti įrenginyje** [kanalo redaktoriuje](#kanalo-pridėjimas).
- **Palaikykite, kad pažymėtumėte** vieną ar kelis pokalbius, tada veiksmų juostoje **Prisegti**,
  **Pažymėti kaip neskaitytą**, nutildyti arba ištrinti juos kartu. Veiksmų juostos nutildymas
  atveria **Nutildyti pranešimus**, kur pasirenkate **8 valandas**, **1 savaitę** arba
  **Visada**, arba **Įjungti garsą**. Kai visi pažymėti pokalbiai jau prisegti, **Prisegti** tampa
  **Atsegti**. Prisegti pokalbiai turi prisegimo žymą ir pakyla į viršų savo **skyriuje**.
- **Piktograma (i) viršuje sąrašo** atveria trumpą vadovą: ką daro palietimas, palaikymas ir braukimas, kaip nutildyti ir ką reiškia pristatymo žymos.
- **Nutildymo trukmės visur vienodos:** 1 valanda, 24 valandos, 2 dienos, 1 savaitė, 2 savaitės, 1 mėnuo arba visada (privatūs pokalbiai, kanalai ir įrenginys kanale). Senesni 8 valandų nutildymai veikia, kol pasibaigia. Nutildytos žinutės vis tiek išsaugomos; išjungti tik pranešimai ir garsas.
- **Sąrašas suskirstytas į Kanalus ir Tiesiogines žinutes**, kiekvienas su
  sutraukiama antraštė ir kiekvienas rūšiuojamas nepriklausomai – todėl prisegta
  tiesioginė žinutė pakyla tik savo skyriuje, o ne virš skyriaus Kanalai.

### Pokalbių burbulai

Android 11 ir naujesnėse versijose žinutės pranešimą galima atverti kaip plaukiojantį
**burbulą**, kuris lieka virš to, ką kita veikiate. Palieskite pranešimo
burbulo piktogramą, kad pokalbis taptų burbulu; Android prisimena pasirinkimą
kiekvienam pokalbiui, o sistemos burbulų nustatymai lemia, ar jie apskritai siūlomi.

### Žinučių būsenos

Būsenos žyma rodoma tik po **jūsų pačių** siunčiamomis žinutėmis (gaunamos iš kitų žinutės būsenos žymos neturi):

| Būsena | Reikšmė |
|-------|---------|
| Siunčiama... | Įdėta į eilę arba jau perduota jūsų mazgui, dar neišspręsta nei viena, nei kita kryptimi. Abi stadijos turi šį tekstą, bet piktograma ir spalva keičiasi pagal eigą – geltonas debesis su rodykle aukštyn, kol eilėje, mėlyna rodyklė, kai jūsų mazgas ją jau turi |
| Pristatyta gavėjui | Tiesioginei žinutei atėjo patvirtinimas |
| Pristatyta gavėjui · įrodyta | Stipriausias patvirtinimas. Patvirtinime buvo įrodymas, kurio galėjo sukurti tik gavėjas. Reikia 2.8.1 ar naujesnės programinės įrangos |
| Pristatymo įrodymas nepavyko | Kažkas patvirtino žinutę be rakto, kurį turi tik gavėjas, todėl patvirtinimas nerodo, kad gavėjas ją gavo |
| Pristatyta mesh tinklui | Kanalo transliacijai žinutė pasiekė mesh tinklą (transliacijos neturi patvirtinimo kiekvienam gavėjui) |
| Perduota, gavėjas nepatvirtino | Tiesioginei žinutei rodoma įspėjimo spalva – žinutė buvo perduota, bet patvirtinimo dar nėra |
| Maršrutizuojama per SF++ grandinę… | Maršrutizuojama arba buferizuojama Store & Forward Plus Plus grandinės |
| Patvirtinta SF++ grandinėje | Patvirtinta, kad pristatyta per SF++ grandinę |
| Klaida | Pristatyti nepavyko – palieskite būseną, kad pamatytumėte konkrečią priežastį (žr. [Siuntimo klaidos](#siuntimo-klaidos)) |

Palieskite būseną po bet kuria jūsų išsiųsta žinute, kad atvertumėte pristatymo išsamią informaciją. Nepavykusiai žinutei arba tiesioginei žinutei, pažymėtai **Perduota, gavėjas nepatvirtino**, pasirinkite **Siųsti iš naujo**, kad ją išsiųstumėte dar kartą. Žinutė išlieka savo vietoje pokalbyje, o jos būsena prasideda iš naujo. **Siųsti iš naujo** nesiūloma **Kanalo / rakto neatitikimui** ar **Žinutė per didelė siuntimui**, kurių antras bandymas neištaisys, arba archyvuotame pokalbyje.

Tas pats langas nurodo perduodantį mazgą: kanalo žinutei – mazgą, kuris ją perdavė, o tiesioginei žinutei – mazgą, kuris perdavė patvirtinimą atgal, pavyzdžiui, **Patvirtinimą perdavė Ridge (0x5A)**. Paketas nešioja tik paskutinį perdavėjo mazgo ID baitą, todėl pavadinimas yra geriausias programos atitikmuo tarp mazgų, kuriuos ji žino, ir gali būti klaidingas. Eilutė nerodoma, kai perdavėjas neužregistruotas, kai patvirtinimas grįžo tiesiai iš gavėjo arba kai jūsų mazgas gavo jį per MQTT. Patvirtinimas, kuris perėjo per MQTT tiltą ir paskui pasiekė jūsų mazgą per LoRa, nurodo paskutinį LoRa perdavėją, jei jūsų mazgas veikia 2.7.5 ar naujesne programine įranga.

### Siuntimo klaidos

Kai žinutė nepristatoma, klaidos rodiklis parodo, kas nutiko:

| Klaida | Reikšmė | Ką daryti |
|-------|---------|------------|
| Nėra maršruto | Į paskirties mazgą nėra kelio | Gavėjas gali būti neprisijungęs arba už mesh zonos ribų. Bandykite vėliau arba priartėkite. |
| Nėra įrenginio sąsajos | Siuntimui nėra įrenginio sąsajos | Patikrinkite, ar jūsų mazgas prijungtas ir pasiekiamas. |
| Nepavyko pristatyti į mesh tinklą | Bandymai išsekę. Ta pati žyma apima tris priežastis – perdavėjas atsisako (NAK), paprastas laiko limitas ir pakartotinių perdavimų pabaiga. Žinutė, kurią perdavėjas jau patvirtino, išlieka **Pristatyta mesh tinklui** arba **Perduota, gavėjas nepatvirtino**, kai pakartotiniai perdavimai baigiasi | Priartėkite, pagerinkite signalą arba palaukite, kol sąlygos pagerės. Palieskite klaidą, kad pamatytumėte konkrečią priežastį. |
| Ribojamas dažnis | Mesh tinklas riboja, nes siunčiate per greitai | Palaukite prieš siųsdami dar kartą. |
| Neturite teisės | Paskirties vieta atmetė užklausą | Patikrinkite, ar turite tam mazgui tinkamą kanalą ir raktus. |
| Gavėjui reikia jūsų rakto | Tiesiogines žinutės šifravimas negalėjo baigtis, nes kitas mazgas dar neturi jūsų viešojo rakto | Pasikeiskite mazgo informacija – raktas keliauja su ja. Dažna pirmoje tiesioginėje žinutėje naujam kontaktui. |
| Gavėjo raktas nepasiekiamas | Jūs neturite gavėjo viešojo rakto | Palaukite, kol atkeliaus jo mazgo informacija, arba paprašykite jo transliuoti ją. |
| Šifruotos žinutės nepavyko išsiųsti | Šiai tiesioginei žinutei šifravimas nepavyko | Patikrinkite, ar abu mazgai pasikeitė raktais ir veikia suderinama programine įranga. |
| Administravimo sesija baigėsi | Nuotolinio administravimo sesijos laikas baigėsi | Vėl atverkite nuotolinio mazgo nustatymus, kad pradėtumėte naują sesiją. |
| Administravimo raktas neleidžiamas | Tikslinis mazgas nepriima jūsų administravimo rakto | Patikrinkite, ar administravimo raktas sutampa abiejuose mazguose. |
| Kanalo / rakto neatitikimas | Paskirties kanalas / raktas nesutampa | Patikrinkite, ar abu mazgai naudoja tą patį kanalą ir PSK. |
| Žinutė per didelė siuntimui | Žinutė viršija didžiausią duomenų dydį | Sutrumpinkite žinutę ir bandykite dar kartą. |
| Nėra programos atsakymo | Programa arba įskiepis neatsakė į užklausą | Bandykite dar kartą arba patikrinkite paskirties programos ar modulio būseną. |
| Darbo ciklo riba | Pasiekta regiono eterio laiko riba | Palaukite, kol darbo ciklo langas atsistatys. |
| Neteisinga užklausa | Sugadinta arba neteisinga užklausa | Bandykite dar kartą atnaujinę arba paleidę programą iš naujo, jei tai kartojasi. |

> 💡 **Patarimas:** Dauguma siuntimo klaidų išsisprendžia pačios. Jei mazgas kartais pasiekiamas, mesh tinklas bandys dar kartą. Pastoviems klaidoms **Nėra maršruto** patikrinkite, ar tarpiniai maršrutizatoriaus mazgai veikia.

## Žinučių funkcijos

### Greitasis pokalbis

Iš anksto paruoštos žinutės greitam bendravimui, naudingos, kai rašyti nepatogu (pirštinės, mažas ekranas, skubu):

- Greitojo pokalbio eilutė paslėpta, kol jos neįjungiate. Atverkite pokalbį, viršutinėje juostoje palieskite papildomą meniu, tada palieskite **Rodyti greitojo pokalbio meniu**. **Slėpti greitojo pokalbio meniu** vėl paslepia eilutę.
- Eilutėje yra vienas įtaisytas elementas – 🔔 signalo varpelis. Jis prideda signalo žinutę su varpelio simboliu, kurį palaikantys klientai pažymi kaip signalą. Visi kiti eilutės mygtukai yra tie, kuriuos sukūrėte patys.
- Pridėkite, redaguokite, perrikiuokite ir ištrinkite savo įrašus tame pačiame papildomame meniu – palieskite **Greitojo pokalbio parinktys**.

![Greitojo pokalbio parinktis](../../assets/screenshots/messages_quick_chat.png)

Kiekvienas greitojo pokalbio įrašas turi **Pavadinimą** – mygtuko etiketę, ribojamą iki penkių simbolių, paverčiamą didžiosiomis raidėmis ir užpildomą už jus iš žinutės teksto – bei **Žinutę**, kurią jis neša. Jungiklis nusprendžia, ką daro mygtuko palietimas. Naujas įrašas pradeda nuo **Siųsti akimirksniu**, todėl palietimas iš karto išsiunčia žinutę; išjungus jungiklį, etiketė pasikeičia į **Pridėti prie žinutės**, o tekstas įdedamas į įvesties lauką, kad prieš siunčiant galėtumėte jį pataisyti.

![Naujo greitojo pokalbio langas su pavadinimu, žinute ir akimirksniu siuntimo jungikliu](../../assets/screenshots/messages_edit_quick_chat.png)

### Žinučių paieška

Paieška apima visą bet kurio pokalbio istoriją iš pokalbio ekrano:

1. Atverkite pokalbį (kanalą arba tiesioginę žinutę).
2. Viršutinėje juostoje palieskite **paieškos piktogramą**.
3. Įveskite į lauką **Ieškoti žinučių…**. Paieška vyksta rašant, visose to pokalbio išsaugotose žinutėse.
4. Naudokite rezultatų skaitiklį **N / M** ir **ankstesnio / kito rodykles**, kad peršoktumėte tarp atitikmenų, kurie paryškinami pokalbyje.

![Žinučių paieškos juosta su rezultatų skaitikliu ir ankstesnio / kito rodyklėmis](../../assets/screenshots/messages_search_bar.png)

Paieška lieka tame pokalbyje, iš kurio ją atvėrėte, ir nepasiekia kitų kanalų ar kontaktų. Ji ieško telefone išsaugotų žinučių, todėl veikia neprisijungus.

### Žinučių filtras

Pokalbio papildomas meniu taip pat pasiekia žinučių filtrą, kuris paslepia žinutes, turinčias jūsų išvardytus žodžius. **Žinučių filtras** atveria jo nustatymus, **Rodyti N išfiltruotų** parodo, ką jis paslėpė šiame pokalbyje, o **Išjungti filtrą čia** jį išjungia tik šiam pokalbiui. Žodžių sąrašo ieškokite [Nustatymai — moduliai ir administravimas](settings-module-admin).

### Žinučių burbulai

Žinutės rodomos kaip pokalbio burbulai – išsiųstos dešinėje, gautos kairėje. Kiekviename burbule rodomas siuntėjas, laiko žymė ir pristatymo būsena. Žinutės su atsakymais viršuje turi citatos peržiūrą iš pradinės žinutės.

### Teksto formatavimas

Žinutės palaiko paprastą įterptinį **Markdown**. Gautos žinutės rodo stilių be sintaksės simbolių:

| Tipas | Sintaksė | Atrodo kaip |
|------|--------|------------|
| Paryškintas | `**paryškintas**` | **paryškintas** |
| Kursyvas | `*kursyvas*` | *kursyvas* |
| Perbrauktas | `~~perbrauktas~~` | ~~perbrauktas~~ |
| Įterptinis kodas | `` `kodas` `` | monospace `kodas` |
| Nuoroda | `[pavadinimas](https://example.com)` | paspaudžiama **pavadinimas** |

Rašydami fokusuokite žinutės lauką ir įveskite bent tris simbolius, kad po įvesties atsirastų **formatavimo įrankių juosta**. Pažymėkite tekstą ir palieskite stilių, kad jį apgaubtumėte (palieskite dar kartą, kad pašalintumėte); be pažymėjimo stilius įterpia tuščią porą su žymekliu tarp žymų. Nuorodos mygtukas atveria langą URL įvesti. Rašydami laukas rodo stilizuotą tekstą, bet išsiunčiama žinutė vis tiek turi Markdown simbolius.

Formatavimas perduodamas mesh tinkle kaip tiesioginiai simboliai – tie patys baitai, kuriuos siunčia Apple klientas. Klientai, kurie Markdown nepalaiko (senesnės programos, paprasti programinės įrangos klientai), rodo neapdorotus `**`/`~~` simbolius. URL, el. pašto adresai ir telefono numeriai automatiškai tampa nuorodomis, nepriklausomai nuo to, ar naudojate Markdown.

### Paminėjimai

Rašydami įveskite `@`, kad paminėtumėte mazgą – rinkiklis siūlo atitinkančius kontaktus, kol rašote. Gautoje žinutėje paminėjimas rodomas kaip paryškintas žetonas su mazgo pavadinimu; palieskite jį, kad iš karto pereitumėte į to mazgo išsamų puslapį.

### Reakcijos

Reaguokite į žinutes emodzi:
- **Palaikykite** žinutę – arba dukart palieskite ją – kad virš burbulo iškeltumėte greitosios reakcijos juostą. Atvėrus juostą nieko neišsiunčiama.
- Juostoje iš kairės rašoma: **Daugiau žinutės veiksmų** (trys taškai), **Daugiau reakcijų** (pridėti), tada jūsų dažniausiai naudojami emodzi, dažniausiai naudojamas tiesiai šalia pridėjimo mygtuko.
- Palieskite emodzi juostoje, kad jį išsiųstumėte; palieskite **Daugiau reakcijų**, kad
  atvertumėte visą rinkiklį, arba bet kur už juostos, kad ją uždarytumėte neišsiuntę.
  Reakcija yra tikras mesh paketas, todėl ji išsiunčiama tik tada, kai pasirenkate emodzi.
- Reakcijos rodomos po žinutės burbulu
- Ta pačią žinutę gali pareikšti daugiau naudotojų
- Reaguokite į savo ar kitų žinutes
- Palieskite ir palaikykite reakcijos ženkliuką, kad atvertumėte tą pačią juostą
- Palieskite reakcijos ženkliuką, kad pamatytumėte, kas reagavo. Gauta reakcija nurodo mazgą, kuris ją perdavė, o jūsų reakcijos pristatymo išsami informacija nurodo perdavėją taip pat, kaip išsiųstos žinutės atveju

![Emodzi reakcijų ženkliukai po žinute](../../assets/screenshots/messages_reaction.png)

Reakcijos naudoja mažiau mesh pralaidumo nei pilnos tekstinės žinutės.

### Atsakymas

**Braukite žinutę dešinėn**, kad į ją atsakytumėte – rašymo laukas atsidaro su ta žinute, pacituota.
Perbraukus už atsakymo slenksčio, veiksmas suaktyvinamas; atleidus prieš tai, jis grįžta atgal ir nieko neišsiunčiama.
Atsakymas taip pat yra veiksmų lape, pasiekiamame palaikant ir tada palietus **Daugiau žinutės veiksmų**.

### Dienų skyrikliai

Žinutės grupuojamos pagal dieną. Skyriklis virš kiekvienos dienos pirmos žinutės rodo
**Šiandien** arba **Vakar** dviem naujausioms dienoms, o senesnėms – pačią datą.

### Peršokti į naujausią

Slinkdami atgal per pokalbį, atsiranda valdiklis peršokti į naujausią. Kai
žinutės ateina, kol esate paslinkę aukštyn, jis nurodo naujausią siuntėją
ir prideda kitų neskaitytų žinučių skaičių. Tas skaičius – žinučių, o ne
žmonių: penkios neskaitytos iš vieno žmogaus rodomos kaip jo vardas **+4**.

### Žinutės veiksmai

Palaikykite arba dukart palieskite žinutę, kad atvertumėte greitosios reakcijos juostą, tada
palieskite **Daugiau žinutės veiksmų** (tos juostos papildomos piktogramos), kad atvertumėte veiksmų
lapą. Emodzi eilutė eina per viršų – čia gyvena reakcijos. Po ja žinutėje, kurios parašas patikrintas
jūsų mazgo pagal siuntėjo raktą, rodomas **Pasirašyta · patikrinta**, o kai patvirtinime jūsų
žinutei buvo pristatymo įrodymas, rodomas **Pristatymas įrodytas**, **Pristatymo įrodymas nepavyko**
arba **Pristatymo įrodymas nepatikrintas**. Toliau rodomas žinutės laiko žymė ir pristatymo
būsena, o gautai žinutei – mazgas, kuris ją jums perdavė, pavyzdžiui, **Perdavė Ridge (0x5A)**. Jei
perdavėjo nėra, tai reiškia, kad žinutė girdėta tiesiai iš siuntėjo arba jūsų mazgas ją gavo per
MQTT. Žinutė, kuri perėjo per MQTT tiltą, o paskui pasiekė jūsų mazgą per LoRa, rodo paskutinį
LoRa perdavėją, jei jūsų mazgas veikia 2.7.5 ar naujesne programine įranga. Tada yra šie veiksmai:

- **Atsakyti** – pacituoti žinutę savo atsakyme
- **Kopijuoti** – nukopijuoti žinutės tekstą į iškarpinę
- **Versti** – išversti gautą žinutę į jūsų įrenginio kalbą ir perjungti tarp originalo ir išversto teksto (tik Google Play versijai; naudoja įrenginyje veikiantį vertimą). Pirmas vertimas į kalbą paprašo atsisiųsti vienkartinį kalbos modelį ir parodo jo dydį, o išvertimas įvyksta atsisiuntimui pasibaigus. Jei atsisiuntimas nepavyksta arba žinutė jau jūsų kalba, programa tai nurodo, o ne verčia
- **Pažymėti** – pradėti kelių pasirinkimą, kad vienu metu galėtumėte veikti su keliomis žinutėmis
- **Nutildyti šio įrenginio žinutes šiame kanale** – (tik kanaluose, ne jūsų pačių žinutėse) pasirinkite nutildymo trukmę iš sąrašo. Žinutės vis tiek išsaugomos ir matomos; išjungti tik pranešimai ir garsas, ir tik tame vienam kanale. Šalia nutildyto įrenginio pavadinimo atsiranda mažo garsiakalbio piktograma, o tas pats meniu punktas virsta **Įjungti šio įrenginio garsą šiame kanale**. Nutildymas išlieka po programos paleidimo iš naujo
- **Ištrinti** – pašalinti žinutę iš šio telefono. Veikia su bet kuria pokalbio žinute, jūsų ar ne, ir nepašalina jos iš kieno nors kito mazgo ar telefono

### Žinutės prioritetas

Programa kiekvieną jūsų rašomą žinutę siunčia tuo pačiu numatytuoju prioritetu – nėra skubos ar
signalo lygio, kurį galima pasirinkti, ir nieko programoje tiesioginės žinutės nekelia virš
kanalo transliacijos. Bet koks tarp jų prioritetų nustatymas vyksta programinėje įrangoje, ne
čia. (Programa kai kuriuos savo vidinius srautus, pavyzdžiui, administravimo ir maršruto žymėjimo
paketus, pažymi kaip patikimus arba fono, bet to neįmanoma valdyti iš žinučių rašymo lauko.)

### Žinučių apribojimai

- **Didžiausias ilgis:** 200 baitų (maždaug 200 simbolių ASCII tekstui)
- 200 baitų riba taikoma programos rašymo langui – pats mesh duomenų limitas yra 233 baitai, todėl kitų siuntėjų žinutės (pavyzdžiui, App Functions) gali atkeliauti šiek tiek ilgesnės
- **Dažnio ribojimas:** mesh tinklas užtikrina eterio laiko sąžiningumą; didelis žinučių kiekis gali būti ribojamas
- **Pristatymas:** žinutės automatiškai bandomos dar kartą, jei patvirtinimas negaunamas

## Geriausia praktika

- Grupiniam derinimui naudokite kanalus
- Privačiam asmeniniam bendravimui naudokite tiesiogines žinutes
- Rašykite trumpas žinutes – mesh pralaidumas ribotas
- Jautriems pranešimams sukonfigūruokite šifravimą

## Susijusios temos

- [Mazgai](nodes) – palieskite mazgą, kad pradėtumėte tiesioginę žinutę
- [Nustatymai — įrenginys ir naudotojas](settings-radio-user) – kanalų šifravimo ir nustatymų konfigūravimas
- [MQTT](mqtt) – kanalų žinučių tiltas į internetą
- [Kanalų konfigūracija](https://meshtastic.org/docs/configuration/radio/channels) – išsamūs kanalų nustatymai meshtastic.org svetainėje
