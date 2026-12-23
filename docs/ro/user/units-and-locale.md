---
title: Unități, măsurare și regiune
parent: Ghidul utilizatorului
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

# Unități, măsurare și regiune

Aplicația MT_SW afișează automat temperaturile, distanțele, vitezele și orele în unitățile pe care dispozitivul dvs. este configurat să le folosească. Dacă setările dispozitivului nu pot exprima unitățile dorite, o setare **Unități** din aplicație le înlocuiește.

## Cum funcționează

Nodurile mesh transmit mereu datele în **unități metrice** (metri, °C, m/s, hPa etc.). Când aplicația primește aceste date, le convertește și afișează valorile în sistemul de unități specificat de regiunea dispozitivului dvs.

Pe Android, preferințele de măsurare sunt stabilite de setările de sistem **Limbă și regiune**. Pe calculator (JVM), aplicația folosește `Locale`-ul implicit al JVM-ului.

Unitățile urmează **regiunea** dispozitivului dvs., nu limba afișată. Limbile simple — precum **Engleză** din setarea de limbă a aplicației sau din limba pe aplicație a Android — păstrează regiunea setată pe dispozitiv. O alegere care numește o regiune proprie, precum **Engleză (Canada)**, o înlocuiește și aduce cu ea unitățile acelei regiuni. Pe Android 16+, preferința de sistem **Sistemul de măsurare** înlocuiește regiunea pentru distanță, viteză și celelalte măsurători — dar nu pentru temperatură, care continuă să urmeze regiunea.

> 💡 **Sfat:** Implicit nu trebuie configurat nimic — schimbați preferințele de măsurare ale sistemului și fiecare ecran din MT_SW se actualizează automat. Dacă dispozitivul nu oferă o setare de regiune sau de măsurare funcțională (unele versiuni ale producătorilor nu oferă), setați în schimb **Setări → Unități** în aplicație.

## Ecranul propriu al nodului este separat

**Setări → Configurația dispozitivului → Afișaj → Unități de afișare** configurează ecranul nodului, nu aplicația. Setarea **Ceas pe 12 ore** face același lucru, iar ambele se aplică doar afișajului nodului. Temperatura de pe acel ecran are propria setare, **Afișează în Fahrenheit**, din modulul Telemetrie al nodului. Vezi [referința modulului Telemetrie](https://meshtastic.org/docs/configuration/module/telemetry#display-fahrenheit) de pe meshtastic.org.

Dacă lista nodurilor dvs. arată mile, iar ecranul nodului arată kilometri, acesta este motivul: cele două sunt setate în locuri diferite. Schimbarea setării nodului nu modifică niciodată ce afișează aplicația. Vezi ghidul [Configurația afișajului](https://meshtastic.org/docs/configuration/radio/display) de pe meshtastic.org pentru opțiunile de pe dispozitiv.

## Temperatura

Valorile de temperatură de la senzorii de mediu sunt transmise în **°C** și afișate în funcție de preferința de unitate de temperatură a dispozitivului dvs.

![Indicatori de mediu cu temperatura](../../assets/screenshots/nodes_environment_metrics.png)

| Setarea dvs. | Vedeți |
|---|---|
| Celsius | 22°C |
| Fahrenheit | 72°F |

Aceasta afectează toate afișările de temperatură din aplicație: telemetria de mediu a nodului, temperatura solului, punctul de rouă și axele graficelor de telemetrie.

Temperatura urmează **preferința de temperatură** a regiunii dvs., independent de sistemul de distanțe. Regiunile care amestecă sisteme funcționează corect — un telefon din Regatul Unit arată mile pentru distanță, dar **°C** pentru temperatură. Pe Android 14+, preferința regională **Temperatura** (Setări → Sistem → Limbi → Preferințe regionale) înlocuiește implicitul regiunii.

## Distanța și altitudinea

Distanțele dintre noduri și altitudinile GPS sunt transmise în **metri** și sunt scalate și convertite automat.

![Afișarea informațiilor despre distanță](../../assets/screenshots/nodes_distance_info.png)

| Setarea dvs. | Distanță mică | Distanță mare | Altitudine |
|---|---|---|---|
| Metric | 350 m | 2,5 km | 1.200 m |
| Imperial (SUA) | 1.148 ft | 1,6 mi | 3.937 ft |

Aplicația folosește scalarea naturală — distanțele scurte rămân în metri sau picioare, iar distanțele mai mari trec automat la kilometri sau mile.

### Unde apar acestea

- **Lista nodurilor** — distanța și direcția până la fiecare nod
- **Detaliile nodului** — altitudinea, distanța față de poziția dvs.
- **Harta** — distanțele până la repere, distanțele hopurilor din traseul rutei
- **Busola** — distanța până la nodul selectat

## Viteza

Viteza GPS față de sol este afișată în unitatea de viteză preferată de regiunea dvs.

| Setarea dvs. | Vedeți |
|---|---|
| Metric | 12 km/h |
| Imperial (SUA) | 7 mph |

## Vântul

Viteza vântului, rafala și calmul sunt transmise de senzor în **m/s** și convertite pentru afișare — aplicația arată unitatea pe care o folosesc prognozele meteo în regiunea dvs., nu unitatea brută a senzorului.

| Setarea dvs. | Vedeți |
|---|---|
| Metric | 18,0 km/h |
| Imperial (SUA) | 11,2 mph |

Toate trei se citesc în aceeași unitate oriunde apar: secțiunea de mediu din Detaliile nodului, jurnalul de telemetrie de mediu și graficele.

## Greutatea

Citirile de la o cântar conectat sunt transmise în **kg** și convertite pentru afișare.

| Setarea dvs. | Vedeți |
|---|---|
| Metric | 1,50 kg |
| Imperial (SUA) | 3,31 lb |

## Precipitațiile

Măsurătorile de precipitații (totaluri pe 1 oră și pe 24 de ore) sunt transmise în **mm** și convertite pentru afișare.

| Setarea dvs. | Vedeți |
|---|---|
| Metric | 12,0 mm |
| Imperial (SUA) | 0,47 in |

## Unități care nu se schimbă niciodată

Unele unități sunt standarde internaționale și sunt afișate la fel, indiferent de regiunea dvs.:

| Măsurătoare | Unitate | De ce |
|---|---|---|
| Presiunea barometrică | hPa | Standard meteorologic internațional |
| Cap / direcție | ° (grade) | Convenție universală de navigație |
| Radiații | µR/h | Unitate standard de dozimetrie |
| Coordonate GPS | grade zecimale | Standard geografic universal |
| Umiditate, baterie, umiditatea solului | % | Universal |
| Dimensiuni de date și viteze de transfer | B, kB, MB, GB (zecimal: 1 MB înseamnă 1.000.000 de octeți) | Se potrivește cu cifrele de spațiu de stocare afișate de Android; numărul în sine urmează formatarea regiunii dvs. |

## Data și ora

Toate marcajele de timp din aplicație — ultima auzire, orele mesajelor, jurnalele de telemetrie, axele graficelor — urmează preferințele dvs. de dată și oră ale dispozitivului.

| Setare | Ce controlează | Exemplu |
|---|---|---|
| **Ora pe 24 de ore** | Formatul ceasului | 14:30 sau 2:30 PM |
| **Format dată** | Ordinea datei | 09/05/2026 sau 05/09/2026 |

Aplicația folosește și **ora relativă** acolo unde are sens — de exemplu „acum 5 min” sau „acum 2 ore” în lista nodurilor — care este tradusă automat în limba dispozitivului dvs.

## Schimbarea sistemului de măsurare

Implicit, aplicația urmează dispozitivul dvs., iar sistemul de măsurare (metric sau imperial) este legat de setarea regiunii:

1. Deschideți **Setările Android → Sistem → Limbă și regiune**
2. Schimbați **Regiunea**
3. Reveniți în MT_SW — valorile se actualizează imediat

Pe Android 16+, preferința de sistem **Sistemul de măsurare** înlocuiește regiunea pentru distanță, viteză și celelalte măsurători — dar nu pentru temperatură. Temperatura se stabilește separat, iar pe Android 14+ o înlocuiți singur, la **Preferințe regionale → Temperatura**.

Nu fiecare regiune engleză este complet metrică. **Engleză (Regatul Unit)** folosește mile și picioare pentru distanță, deci lista nodurilor arată mile, iar altitudinea în picioare. Pentru distanțe metrice, setați **Unități** din aplicație pe Metric (vezi [Înlocuirea unităților în aplicație](#înlocuirea-unităților-în-aplicație)), sau alegeți o regiune complet metrică, precum Engleză (Canada), Engleză (Irlanda) sau Engleză (Noua Zeelandă).

Unele telefoane nu oferă deloc meniul **Preferințe regionale** și listează doar Engleză (Statele Unite). Pe aceste dispozitive, folosiți setarea **Unități** a aplicației (vezi [Înlocuirea unităților în aplicație](#înlocuirea-unităților-în-aplicație)).

### Înlocuirea unităților în aplicație

Nu orice dispozitiv poate exprima orice preferință — unele versiuni ale producătorilor nu au deloc preferințe regionale, unele oferă o singură variantă de engleză, iar regiunile din Regatul Unit folosesc sistemul imperial pentru distanță, chiar dacă ați prefera să citiți altitudinea în metri. Pentru aceste cazuri, aplicația are propriul comutator:

1. În MT_SW, deschideți **Setări → Unități**
2. Alegeți **Implicit din sistem**, **Metric** sau **Imperial**
3. Fiecare ecran se actualizează imediat — nu este nevoie de repornire

**Implicit din sistem** urmează setările de regiune și de măsurare ale telefonului sau calculatorului dvs. Forțarea **Metric** sau **Imperial** se aplică tuturor, inclusiv temperaturii (metric → °C, imperial → °F), chiar și acolo unde preferințele regionale ale sistemului spun altceva. Setarea există atât pe Android, cât și pe calculator.

## Subiecte înrudite

- [Măsurătorile nodului](node-metrics) — unde sunt afișate temperatura, distanța și valorile senzorilor
- [Telemetrie și senzori](telemetry-and-sensors) — senzorii care produc aceste măsurători
- [Măsurare și formatare](../developer/measurement) — referința pentru dezvoltatori a utilitarelor de formatare
- [Setări — Dispozitiv și utilizator](settings-radio-user) — Configurația afișajului, care setează unitățile pe ecranul propriu al nodului
- [Configurația afișajului](https://meshtastic.org/docs/configuration/radio/display) — setările de unități, ceas și busolă pentru ecranul propriu al nodului, pe meshtastic.org
