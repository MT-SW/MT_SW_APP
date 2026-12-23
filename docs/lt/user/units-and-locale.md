---
title: Vienetai, matavimai ir vietovė
parent: Naudotojo vadovas
nav_order: 16
last_updated: 2026-10-21
description: How the app formats temperature, distance, speed, and other measurements based on your device locale.
aliases:
  - measurement
  - units
  - locale
  - metric
  - imperial
---

# Vienetai, matavimai ir vietovė

MT_SW programa automatiškai rodo temperatūras, atstumus, greičius ir laikus vienetais, kuriuos naudoja jūsų įrenginys. Jei įrenginio nustatymai negali išreikšti norimų vienetų, programos nustatymas **Vienetai** juos pakeičia.

## Kaip tai veikia

Mesh mazgai visada perduoda duomenis **metrinėmis vienetais** (metrai, °C, m/s, hPa ir t. t.). Kai programa gauna šiuos duomenis, ji juos konvertuoja ir rodo pagal tai, kokią vienetų sistemą nurodo jūsų įrenginio vietovė.

Android sistemoje matavimų nuostatas nustato sistemos nustatymai **Kalba ir regionas**. Darbalaukyje (JVM) programa naudoja JVM numatytąją `Locale` vietovę.

Vienetai seka jūsų įrenginio **regioną**, o ne rodymo kalbą. Paprastos kalbos — pavyzdžiui, **English** programos kalbos nustatyme ar Android kalbos nustatyme atskirai programai — išlaiko jūsų įrenginio nustatytą regioną. Pasirinkimas, nurodantis savo regioną, pavyzdžiui, **English (Canada)**, jį perrašo ir atneša to regiono vienetus. Android 16+ sistemos **Matavimo sistema** nuostata perrašo regioną atstumams, greičiams ir kitiems matavimams — bet ne temperatūrai, kuri ir toliau seka regioną.

> 💡 **Patarimas:** pagal numatymą nieko konfigūruoti nereikia — pakeiskite sistemos matavimo nuostatas, ir kiekvienas MT_SW ekranas atsinaujins automatiškai. Jei įrenginys nesiūlo veikiančio regiono ar matavimo nustatymo (kai kurios gamintojų versijos to neturi), vietoj to programoje nustatykite **Nustatymai → Vienetai**.

## Mazgo ekranas yra atskiras

**Nustatymai → Įrenginio konfigūracija → Ekranas → Ekrano vienetai** konfigūruoja ekraną mazge, o ne programą. Taip pat **12 valandų laikrodis** nustatymas, ir abu taikomi tik mazgo ekranui. Temperatūra tame ekrane turi savo nustatymą **Rodyti Farenheitą** mazgo Telemetrijos modulyje. Žr. [Telemetrijos modulio nuorodą](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) svetainėje meshtastic.org.

Jei mazgų sąraše rodomos mylios, o mazgo ekrane — kilometrai, štai kodėl: abu nustatyti skirtingose vietose. Pakeitus mazgo nustatymą, programoje rodomas turinys niekada nepasikeičia. Įrenginio pusės parinktims žr. [Ekrano konfigūracijos](https://meshtastic.org/docs/configuration/radio/display) vadovą svetainėje meshtastic.org.

## Temperatūra

Aplinkos jutiklių temperatūros vertės perduodamos kaip **°C** ir rodomos pagal jūsų įrenginio temperatūros vieneto nuostatą.

![Aplinkos rodikliai su temperatūra](../../assets/screenshots/nodes_environment_metrics.png)

| Jūsų nustatymas | Ką matote |
|---|---|
| Celsijus | 22°C |
| Farenheitas | 72°F |

Tai veikia visus temperatūros rodinius programoje: mazgo aplinkos telemetriją, dirvos temperatūrą, rasos tašką ir telemetrijos diagramų ašis.

Temperatūra seka jūsų vietovės **temperatūros nuostatą**, nepriklausomai nuo atstumų sistemos. Vietovės, kuriose sistemos maišomos, veikia teisingai — Didžiosios Britanijos telefonas rodo mylias atstumui, bet **°C** temperatūrai. Android 14+ **Temperatūra** regiono nuostata (Nustatymai → Sistema → Kalbos → Regiono nuostatos) perrašo vietovės numatytąją reikšmę.

## Atstumas ir aukštis

Atstumai tarp mazgų ir GPS aukščiai perduodami kaip **metrai** ir automatiškai pritaikomi bei konvertuojami.

![Atstumo informacijos rodymas](../../assets/screenshots/nodes_distance_info.png)

| Jūsų nustatymas | Mažas atstumas | Didelis atstumas | Aukštis |
|---|---|---|---|
| Metrinė | 350 m | 2,5 km | 1 200 m |
| Imperinė (JAV) | 1 148 ft | 1,6 mi | 3 937 ft |

Programa naudoja natūralų mastelį — trumpi atstumai lieka metrais ar pėdomis, o ilgesni automatiškai persijungia į kilometrus ar mylias.

### Kur tai rodoma

- **Mazgų sąrašas** — atstumas ir kryptis iki kiekvieno mazgo
- **Mazgo informacija** — aukštis, atstumas nuo jūsų pozicijos
- **Žemėlapis** — tarpinių taškų atstumai, maršruto sekimo šuolių atstumai
- **Kompasas** — atstumas iki pasirinkto mazgo

## Greitis

GPS žemės greitis rodomas jūsų vietovės pageidaujamu greičio vienetu.

| Jūsų nustatymas | Ką matote |
|---|---|
| Metrinė | 12 km/h |
| Imperinė (JAV) | 7 mph |

## Vėjas

Vėjo greitis, gūsis ir rimtis jutiklio perduodami kaip **m/s** ir konvertuojami rodymui — programa rodo vienetą, kurį jūsų regione naudoja orų prognozės, o ne neapdorotą jutiklio vienetą.

| Jūsų nustatymas | Ką matote |
|---|---|
| Metrinė | 18,0 km/h |
| Imperinė (JAV) | 11,2 mph |

Visi trys rodomi tuo pačiu vienetu, kur bebūtų: mazgo informacijos aplinkos skyriuje, aplinkos telemetrijos žurnale ir diagramose.

## Svoris

Prijungtų svarstyklių rodmenys perduodami kaip **kg** ir konvertuojami rodymui.

| Jūsų nustatymas | Ką matote |
|---|---|
| Metrinė | 1,50 kg |
| Imperinė (JAV) | 3,31 lb |

## Kritulių kiekis

Kritulių matavimai (1 valandos ir 24 valandų sumos) perduodami kaip **mm** ir konvertuojami rodymui.

| Jūsų nustatymas | Ką matote |
|---|---|
| Metrinė | 12,0 mm |
| Imperinė (JAV) | 0,47 in |

## Vienetai, kurie niekada nesikeičia

Kai kurie vienetai yra tarptautiniai standartai ir rodomi vienodai, nepriklausomai nuo jūsų vietovės:

| Matavimas | Vienetas | Kodėl |
|---|---|---|
| Atmosferos slėgis | hPa | Tarptautinis meteorologijos standartas |
| Kryptis / pelengas | ° (laipsniai) | Universali navigacijos konvencija |
| Spinduliuotė | µR/h | Standartinis dozimetrijos vienetas |
| GPS koordinatės | dešimtainiai laipsniai | Universalus geografinis standartas |
| Drėgmė, baterija, dirvos drėgmė | % | Universalu |
| Duomenų dydžiai ir perdavimo greičiai | B, kB, MB, GB (dešimtainiai: 1 MB yra 1 000 000 baitų) | Atitinka saugyklos skaičius, kuriuos rodo Android; pats skaičius formatuojamas pagal jūsų vietovės formatą |

## Data ir laikas

Visi laiko žymekliai programoje — paskutinį kartą girdėta, žinučių laikai, telemetrijos žurnalai, diagramų ašys — seka jūsų įrenginio datos ir laiko nuostatas.

| Nustatymas | Ką valdo | Pavyzdys |
|---|---|---|
| **24 valandų laikas** | Laikrodžio formatas | 14:30 ar 2:30 PM |
| **Datos formatas** | Datos tvarka | 09/05/2026 ar 05/09/2026 |

Programa taip pat naudoja **santykinį laiką**, kai tai prasminga — pavyzdžiui, „prieš 5 min.“ ar „prieš 2 val.“ mazgų sąraše — kuris automatiškai lokalizuojamas į jūsų įrenginio kalbą.

## Matavimo sistemos keitimas

Pagal numatymą programa seka jūsų įrenginį, o matavimo sistema (metrinė ar imperinė) susieta su regiono nustatymu:

1. Atverkite **Android nustatymai → Sistema → Kalba ir regionas**
2. Pakeiskite **Regioną**
3. Grįžkite į MT_SW — vertės atsinaujina iš karto

Android 16+ sistemos **Matavimo sistema** nuostata perrašo regioną atstumams, greičiams ir kitiems matavimams — bet ne temperatūrai. Temperatūra nustatoma atskirai, o Android 14+ ją galima perrašyti atskirai skiltyje **Regiono nuostatos → Temperatūra**.

Ne kiekvienas anglų regionas yra visiškai metrinis. **English (United Kingdom)** atstumui naudoja mylias ir pėdas, todėl mazgų sąraše rodomos mylios, o aukštis — pėdomis. Metriniams atstumams nustatykite programos **Vienetai** nuostatą į Metrinė (žr. [Vienetų perrašymas programoje](#overriding-the-units-in-the-app)) arba pasirinkite visiškai metrinį regioną, pavyzdžiui, English (Canada), English (Ireland) ar English (New Zealand).

Kai kurie telefonai visai nesiūlo meniu **Regiono nuostatos** ir išvardija tik English (United States). Tokiuose įrenginiuose naudokite programos nustatymą **Vienetai** (žr. [Vienetų perrašymas programoje](#overriding-the-units-in-the-app)).

### Vienetų perrašymas programoje

Ne kiekvienas įrenginys gali išreikšti kiekvieną nuostatą — kai kurios gamintojų versijos regiono nuostatų visai neturi, kai kurios siūlo tik vieną anglų kalbos variantą, o Didžiosios Britanijos regionai atstumui naudoja imperines vienetus, net jei norėtumėte aukštį skaityti metrais. Tokiems atvejams programa turi savo jungiklį:

1. MT_SW programoje atverkite **Nustatymai → Vienetai**
2. Pasirinkite **Sistemos numatytasis**, **Metrinė** arba **Imperinė**
3. Kiekvienas ekranas atsinaujina iš karto — paleisti iš naujo nereikia

**Sistemos numatytasis** seka jūsų telefono ar kompiuterio regiono ir matavimo nustatymus. Priverstinai pasirinkus **Metrinė** ar **Imperinė**, tai taikoma viskam, įskaitant temperatūrą (metrinė → °C, imperinė → °F), net jei sistemos regiono nuostatos sako ką kita. Nustatymas yra tiek Android, tiek darbalaukio versijose.

## Susijusios temos

- [Mazgo rodikliai](node-metrics) — kur rodomos temperatūros, atstumo ir jutiklių vertės
- [Telemetrija ir jutikliai](telemetry-and-sensors) — jutikliai, kurie pateikia šiuos matavimus
- [Matavimai ir formatavimas](../developer/measurement) — kūrėjų nuoroda apie formatavimo įrankius
- [Nustatymai — Įrenginys ir naudotojas](settings-radio-user) — ekrano konfigūracija, kuri nustato vienetus mazgo ekrane
- [Ekrano konfigūracija](https://meshtastic.org/docs/configuration/radio/display) — vienetų, laikrodžio ir kompaso nustatymai mazgo ekranui, svetainėje meshtastic.org
